import express from 'express';
import multer from 'multer';
import sharp from 'sharp';
import * as Jimp from 'jimp';
import { createCanvas, loadImage } from 'canvas';
import {
    Scene,
    PerspectiveCamera,
    WebGLRenderer,
    Texture,
    PlaneGeometry,
    SphereGeometry,
    MeshPhongMaterial,
    Mesh,
    DirectionalLight
} from 'three';
import { GLTFExporter } from 'three/examples/jsm/exporters/GLTFExporter.js';

const app = express();
const upload = multer({ dest: 'uploads/' });

app.use(express.static('public'));

app.post('/upload', upload.single('image'), async (req, res) => {
    const filePath = req.file.path;
    const { filter, shape, displacementScale } = req.body;

    try {
    
        if (filter) {
            await applyFilter(filePath, filter);
        }

    
        const image = await loadImage(filePath);
        const depthMap = await createDepthMap(image);

    
        const threeDImage = await convertTo3D(image, depthMap, shape, displacementScale);

        res.json({ success: true, threeDImage });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

async function applyFilter(filePath, filterType) {
    const image = await Jimp.read(filePath);

    switch (filterType) {
        case 'sepia':
            image.sepia();
            break;
        case 'grayscale':
            image.grayscale();
            break;
        case 'invert':
            image.invert();
            break;
        case 'brightness':
            image.brightness(0.3); 
            break;
        case 'contrast':
            image.contrast(0.5);
            break;
        case 'blur':
            image.blur(5); 
            break;
        case 'pixelate':
            image.pixelate(10); 
            break;
        case 'posterize':
            image.posterize(3); 
            break;
        default:
            throw new Error('Unsupported filter type');
    }

    await image.writeAsync(filePath);
    return filePath;
}

async function createDepthMap(image) {
    const canvas = createCanvas(image.width, image.height);
    const context = canvas.getContext('2d');
    context.drawImage(image, 0, 0);

    const imageData = context.getImageData(0, 0, image.width, image.height);
    const data = imageData.data;

    for (let i = 0; i < data.length; i += 4) {
        const avg = (data[i] + data[i + 1] + data[i + 2]) / 3; // Grayscale conversion
        data[i] = avg;
        data[i + 1] = avg;
        data[i + 2] = avg;
    }

    context.putImageData(imageData, 0, 0);

    return new Texture(canvas);
}

async function convertTo3D(image, depthMap, shape, displacementScale = 0.5) {
    const width = 500;
    const height = 500;

    const scene = new Scene();
    const camera = new PerspectiveCamera(60, width / height, 0.1, 1000);
    const renderer = new WebGLRenderer();
    renderer.setSize(width, height);

    const texture = new Texture(image);
    texture.needsUpdate = true;

    let geometry;
    if (shape === 'sphere') {
        geometry = new SphereGeometry(5, 32, 32);
    } else {
        geometry = new PlaneGeometry(5, 5, 256, 256);
    }

    const material = new MeshPhongMaterial({
        map: texture,
        displacementMap: depthMap,
        displacementScale: parseFloat(displacementScale)
    });

    const mesh = new Mesh(geometry, material);
    scene.add(mesh);

    const light = new DirectionalLight(0xffffff, 2);
    light.position.set(0, 1, 5).normalize();
    scene.add(light);

    camera.position.z = 5;

    renderer.render(scene, camera);

    return renderer.domElement.toDataURL(); // Return as base64
}

app.post('/export', async (req, res) => {
    try {
        const exporter = new GLTFExporter();
        const scene = new Scene();

        exporter.parse(scene, (result) => {
            res.json({ success: true, gltf: JSON.stringify(result) });
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

app.listen(3000, () => {
    console.log('Server is running on port 3000');
});
