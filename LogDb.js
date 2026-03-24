import express from 'express';
import mysql from 'mysql2/promise';
import dotenv from 'dotenv';

dotenv.config(); 

const app = express();
app.use(express.json()); 

const pool = mysql.createPool({
    host: process.env.DB_HOST || 'localhost',
    user: process.env.DB_USER || 'root',
    password: process.env.DB_PASSWORD || 'Atpadi*415301#123',
    database: process.env.DB_NAME || 'project1',
    waitForConnections: true,
    connectionLimit: 10,
    queueLimit: 0,
});

(async () => {
    try {
        const connection = await pool.getConnection();
        console.log('Connected to the MySQL database.'); 
        connection.release(); 
    } catch (error) {
        console.error('Failed to connect to the MySQL database:', error.message);
        process.exit(1); 
    }
})();

app.get('/health', (req, res) => {
    res.status(200).send('Server is up and running!');
});


const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
    console.log(`Server is running on http://localhost:${PORT}`); 
});
