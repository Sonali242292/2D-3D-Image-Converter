import express from 'express';
import mysql from 'mysql2';

const app = express();

app.use(express.urlencoded({ extended: true }));

const connection = mysql.createConnection({
    host: 'localhost',          
    user: 'root',               
    password: 'Atpadi*415301#123',           
    database: 'project1'        
});


connection.connect((err) => {
    if (err) {
        console.error('Error connecting to the database:', err.message);
        return;
    }
    console.log('Connected to the MySQL database.');
});

app.post('/submit_registration', (req, res) => {
    const { name, email, password, gender, phone, dob } = req.body;


    const sql = `
        INSERT INTO registrations (name, email, password, gender, phone, dob)
        VALUES (?, ?, ?, ?, ?, ?)
    `;

    connection.query(sql, [name, email, password, gender, phone, dob], (err, result) => {
        if (err) {
            console.error('Error inserting data into the database:', err.message);
            res.status(500).send('Error occurred while processing your registration.');
            return;
        }
    

        console.log('Data successfully inserted:', result);
        res.send(`<h1>Registration Successful!</h1>
                  <p>Thank you, ${name}, for registering.</p>`);
    });
});

const PORT = 3000;
app.listen(PORT, () => {
    console.log(`Server is running on http://localhost:${PORT}`);
});
