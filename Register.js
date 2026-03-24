import express from 'express';

const app = express();


app.use(express.urlencoded({ extended: true }));

app.use(express.json());
app.post('/submit_registration', (req, res) => {
    const { name, email, password, gender, phone, dob } = req.body;

    console.log('New Registration:');
    console.log(`Name: ${name}`);
    console.log(`Email: ${email}`);                                                                                 
    console.log(`Password: ${password}`);
    console.log(`Gender: ${gender}`);
    console.log(`Phone: ${phone}`);
    console.log(`Date of Birth: ${dob}`);
     
   


    res.send(`<h1>Registration Successful!</h1>
              <p>Thank you, ${name}, for registering.</p>`);
              
});


const PORT = 3000;
app.listen(PORT, () => {
    console.log(`Server is running on http://localhost:${PORT}`);
});
