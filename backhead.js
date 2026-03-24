const express = require('express');
const sql = require('mssql'); // Use 'mssql' for SQL Server
const bcrypt = require('bcrypt');
const app = express();

app.use(express.json());

const config = {
    user: 'root',
    password: 'Atpadi*415301#123', // Add a proper password here for security
    server: 'localhost',
    database: 'image',
    options: {
        encrypt: true, // For Azure connections
        trustServerCertificate: true // Set to false in production for security
    }
};

// Endpoint for user login
app.post('/login', async (req, res) => {
    const { Username, Password } = req.body;

    try {
        // Create SQL connection pool
        const pool = await sql.connect(config);

        // Query database for user
        const result = await pool.request()
            .input('Username', sql.VarChar, Username)
            .query('SELECT Password FROM Users WHERE Username = @Username');

        if (result.recordset.length > 0) {
            const hashedPassword = result.recordset[0].Password;

            // Compare provided password with hashed password
            const isMatch = await bcrypt.compare(Password, hashedPassword);

            if (isMatch) {
                return res.status(200).json({ success: true, message: 'Login successful' });
            } else {
                return res.status(401).json({ success: false, message: 'Invalid username or password' });
            }
        } else {
            return res.status(404).json({ success: false, message: 'User not found' });
        }
    } catch (err) {
        console.error('SQL error:', err);
        return res.status(500).json({ success: false, message: 'Internal server error' });
    }
});

// Start the server
const PORT = 3000;
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
