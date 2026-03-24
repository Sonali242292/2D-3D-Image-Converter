import express from 'express';
import multer from 'multer';
import { createCanvas, loadImage } from 'canvas';
import {
    PlaneGeometry,
    MeshPhongMaterial,
    Mesh,
    Scene,
    PerspectiveCamera,
    WebGLRenderer,
    Texture,
    DirectionalLight,
} from 'three';

const app = express();
const upload = multer({ dest: 'uploads/' });

app.use(express.static('public'));

app.post('/upload', upload.single('image'), async (req, res) => {
    const filePath = req.file.path;

    try {
        const image = await loadImage(filePath);
        const depthMap = await createDepthMap(image);
        const threeDImage = await convertTo3D(image, depthMap);

        res.json({ success: true, threeDImage });
    } catch (error) {
        console.error('Error processing image:', error);
        res.status(500).json({ success: false, error: error.message });
    }
});

async function createDepthMap(image) {
    const canvas = createCanvas(image.width, image.height);
    const context = canvas.getContext('2d');
    context.drawImage(image, 0, 0);

    const imageData = context.getImageData(0, 0, image.width, image.height);
    const data = imageData.data;

    for (let i = 0; i < data.length; i += 4) {
        const avg = (data[i] + data[i + 1] + data[i + 2]) / 3;
        data[i] = avg;
        data[i + 1] = avg;
        data[i + 2] = avg;
    }

    context.putImageData(imageData, 0, 0);

    const texture = new Texture(canvas);
    texture.needsUpdate = true; 
    return texture;
}

async function convertTo3D(image, depthMap) {
    const width = 500;
    const height = 500;

    const scene = new Scene();
    const camera = new PerspectiveCamera(60, width / height, 0.1, 1000);
    const renderer = new WebGLRenderer();
    renderer.setSize(width, height);

    const texture = new Texture(image);
    texture.needsUpdate = true;

    const geometry = new PlaneGeometry(5, 5, 256, 256);
    const material = new MeshPhongMaterial({
        map: texture,
        displacementMap: depthMap,
        displacementScale: 0.5,
    });

    const plane = new Mesh(geometry, material);
    scene.add(plane);

    const light = new DirectionalLight(0xffffff, 2);
    light.position.set(0, 1, 5).normalize();
    scene.add(light);

    camera.position.z = 5;

    renderer.render(scene, camera);

   
    return renderer.domElement.toDataURL();
}

app.listen(3000, () => {
    console.log('Server is running on port 3000');
});
