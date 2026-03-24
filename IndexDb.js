import express from 'express';
import multer from 'multer';
import mysql from 'mysql2/promise';

const app = express();
const storage = multer.memoryStorage();
const upload = multer({ storage });

const dbPool = mysql.createPool({
    host: 'localhost',
    user: 'root',
    password: 'Atpadi*415301#123', 
    database: 'project1', 
    waitForConnections: true,
    connectionLimit: 10,
    queueLimit: 0
});

(async () => {
    try {
        const connection = await dbPool.getConnection();
        console.log('Connected to the MySQL database.'); 
        connection.release(); 
    } catch (error) {
        console.error('Failed to connect to the MySQL database:', error.message);
        process.exit(1); 
    }
})();

app.post('/upload', upload.single('image'), async (req, res) => {
    try {
        
        if (!req.file) {
            return res.status(400).send('No file uploaded!');
        }

        const imageName = req.file.originalname; 
        const imageData = req.file.buffer; 

        
        console.log('Image Name:', imageName);
        console.log('Image Data Length:', imageData.length);

        
        const query = 'INSERT INTO Imagept (image_name, image_data) VALUES (?, ?)';
        const [result] = await dbPool.execute(query, [imageName, imageData]);

        res.status(200).send(`Image uploaded and saved with ID: ${result.insertId}`);
    } catch (error) {
        console.error('Error saving image:', error.message);
        res.status(500).send('Error saving image: ' + error.message);
    }
});

const PORT = 3000;