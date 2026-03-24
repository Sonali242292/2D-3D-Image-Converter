import express from 'express';
import bcrypt from 'bcrypt';
import rateLimit from 'express-rate-limit'; 
import jwt from 'jsonwebtoken';
import dotenv from 'dotenv'; 

dotenv.config();

const app = express();
app.use(express.json());

const limiter = rateLimit({
    windowMs: 15 * 60 * 1000, 
    max: 100, 
    message: 'Too many requests, please try again later.',
});
app.use(limiter);
const users = {};
const validateInput = (req, res, next) => {
    const { username, password } = req.body;
    if (!username || !password) {
        return res.status(400).json({
            success: false,
            message: 'Username and password are required.',
        });
    }
    next();
};

app.post('/register', validateInput, async (req, res) => {
    const { username, password } = req.body;

    if (users[username]) {
        return res.status(409).json({
            success: false,
            message: 'Username already exists.',
        });
    }

    try {
        if (password.length < 8) {
            return res.status(400).json({
                success: false,
                message: 'Password must be at least 8 characters long.',
            });
        }
        const hashedPassword = await bcrypt.hash(password, 10);
        users[username] = { password: hashedPassword }; // Store hashed password
        res.status(201).json({
            success: true,
            message: 'User registered successfully!',
        });
    } catch (error) {
        console.error('Error during registration:', error);
        res.status(500).json({
            success: false,
            message: 'Internal server error.',
        });
    }
});

app.post('/login', validateInput, async (req, res) => {
    const { username, password } = req.body;

    const user = users[username]; // Retrieve the user
    if (!user) {
        return res.status(401).json({
            success: false,
            message: 'Invalid username or password.',
        });
    }

    try {
        const isMatch = await bcrypt.compare(password, user.password);
        if (isMatch) {
            // Generate JWT token
            const token = jwt.sign({ username }, process.env.JWT_SECRET, { expiresIn: '1h' });
            res.status(200).json({
                success: true,
                message: 'Login successful!',
                token, // Send the token to the client
            });
        } else {
            res.status(401).json({
                success: false,
                message: 'Invalid username or password.',
            });
        }
    } catch (error) {
        console.error('Error during login:', error);
        res.status(500).json({
            success: false,
            message: 'Internal server error.',
        });
    }
});

app.use((err, req, res, next) => {
    console.error(err.stack);
    res.status(500).json({
        success: false,
        message: 'Something went wrong!',
    });
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Server is running on http://localhost:${PORT}`));
