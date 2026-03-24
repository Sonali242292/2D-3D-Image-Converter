from PIL import Image
import numpy as np
from stl import mesh

# Load image
image = Image.open('path_to_your_image.png').convert('L')
image_data = np.array(image)

# Create 3D model
height, width = image_data.shape
vertices = []
faces = []

for y in range(height - 1):
    for x in range(width - 1):
        z1 = image_data[y][x]
        z2 = image_data[y][x + 1]
        z3 = image_data[y + 1][x]
        z4 = image_data[y + 1][x + 1]

        # Vertices
        v1 = [x, y, z1]
        v2 = [x + 1, y, z2]
        v3 = [x, y + 1, z3]
        v4 = [x + 1, y + 1, z4]

        vertices.extend([v1, v2, v3, v4])

        # Faces
        faces.append([v1, v2, v3])
        faces.append([v2, v4, v3])

vertices = np.array(vertices)
faces = np.array(faces)

# Save as STL
your_mesh = mesh.Mesh(np.zeros(faces.shape[0], dtype=mesh.Mesh.dtype))
for i, f in enumerate(faces):
    for j in range(3):
        your_mesh.vectors[i][j] = vertices[f[j]]

your_mesh.save('output.stl')
