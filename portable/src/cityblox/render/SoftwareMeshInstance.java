package cityblox.render;

import javax.microedition.lcdui.Graphics;

/**
 * A renderable instance of immutable mesh geometry.
 *
 * Each instance owns a world-space vertex cache and a 4x4 model matrix.
 * Multiple instances can share one SoftwareMeshData while keeping separate
 * transforms, matching the original game's pattern of reusing mesh resources
 * with per-instance transforms.
 */
public final class SoftwareMeshInstance {
    private final SoftwareMeshData mesh;
    private final float[] model = new float[16];
    private float[] worldVertices;
    private final Software3DRenderer renderer;

    public SoftwareMeshInstance(SoftwareMeshData mesh,
                                Software3DRenderer renderer) {
        if (mesh == null || renderer == null) {
            throw new IllegalArgumentException("Mesh and renderer required");
        }
        this.mesh = mesh;
        this.renderer = renderer;
        this.worldVertices = new float[mesh.getVertexCount() * 3];
        Software3DMath.identity(model);
    }

    /**
     * Copies a row-major model matrix. The matrix uses column-vector points,
     * matching Software3DMath. The caller controls transform composition order.
     */
    public void setTransform(float[] matrix) {
        if (matrix == null || matrix.length < 16) {
            throw new IllegalArgumentException("Model matrix must have 16 values");
        }
        System.arraycopy(matrix, 0, model, 0, 16);
    }

    public void resetTransform() {
        Software3DMath.identity(model);
    }

    public float[] getTransform() {
        return model;
    }

    public void drawWireframe(Graphics graphics, float[] view,
                              float[] projection, int viewportX,
                              int viewportY, int viewportWidth,
                              int viewportHeight, int color) {
        updateWorldVertices();
        renderer.drawWireframe(graphics, worldVertices, mesh.getTriangles(),
                view, projection, viewportX, viewportY,
                viewportWidth, viewportHeight, color);
    }

    public void drawFlat(Graphics graphics, float[] view,
                         float[] projection, int viewportX, int viewportY,
                         int viewportWidth, int viewportHeight, int color) {
        updateWorldVertices();
        renderer.drawFlat(graphics, worldVertices, mesh.getTriangles(),
                view, projection, viewportX, viewportY,
                viewportWidth, viewportHeight, color);
    }

    private void updateWorldVertices() {
        float[] source = mesh.getVertices();
        int count = source.length / 3;
        int i;
        for (i = 0; i < count; i++) {
            int p = i * 3;
            float x = source[p];
            float y = source[p + 1];
            float z = source[p + 2];
            worldVertices[p] = model[0] * x + model[1] * y
                             + model[2] * z + model[3];
            worldVertices[p + 1] = model[4] * x + model[5] * y
                                 + model[6] * z + model[7];
            worldVertices[p + 2] = model[8] * x + model[9] * y
                                 + model[10] * z + model[11];
        }
    }
}
