package cityblox.render;

import javax.microedition.lcdui.Graphics;

/**
 * Small MIDP-only software triangle renderer.
 *
 * Input vertices are packed XYZ triples. Indices are packed triangle triples.
 * The renderer applies view and projection matrices, then draws with MIDP
 * Graphics. It intentionally uses no M3G, Nokia APIs, collections or generics.
 *
 * Limitations of this first version:
 * - A triangle is skipped if any vertex is behind the camera or outside the
 *   near/far clip depth range. Polygon clipping is not implemented.
 * - Filled triangles are drawn in index-buffer order; there is no Z-buffer or
 *   depth sorting yet. Callers should supply back-to-front triangle order.
 * - No texture mapping or lighting is implemented yet.
 */
public final class Software3DRenderer {
    public static final int MODE_WIREFRAME = 0;
    public static final int MODE_FLAT = 1;

    private float[] screenX = new float[0];
    private float[] screenY = new float[0];
    private float[] depth = new float[0];
    private boolean[] valid = new boolean[0];
    private final float[] camera = new float[4];
    private final float[] clip = new float[4];

    public Software3DRenderer() {
    }

    /**
     * Draws all indexed triangles in wireframe mode.
     */
    public void drawWireframe(Graphics graphics, float[] vertices,
                              int[] triangles, float[] view,
                              float[] projection, int viewportX,
                              int viewportY, int viewportWidth,
                              int viewportHeight, int color) {
        draw(graphics, vertices, triangles, view, projection,
             viewportX, viewportY, viewportWidth, viewportHeight,
             color, MODE_WIREFRAME);
    }

    /**
     * Draws flat-filled triangles in supplied index order.
     * Supply triangles back-to-front to reduce visible overdraw errors.
     */
    public void drawFlat(Graphics graphics, float[] vertices,
                         int[] triangles, float[] view,
                         float[] projection, int viewportX,
                         int viewportY, int viewportWidth,
                         int viewportHeight, int color) {
        draw(graphics, vertices, triangles, view, projection,
             viewportX, viewportY, viewportWidth, viewportHeight,
             color, MODE_FLAT);
    }

    /**
     * Generic entry point. MODE_WIREFRAME or MODE_FLAT only.
     */
    public void draw(Graphics graphics, float[] vertices, int[] triangles,
                     float[] view, float[] projection, int viewportX,
                     int viewportY, int viewportWidth, int viewportHeight,
                     int color, int mode) {
        if (graphics == null || vertices == null || triangles == null
                || view == null || view.length < 16
                || projection == null || projection.length < 16
                || vertices.length % 3 != 0 || triangles.length % 3 != 0
                || viewportWidth <= 0 || viewportHeight <= 0
                || (mode != MODE_WIREFRAME && mode != MODE_FLAT)) {
            throw new IllegalArgumentException("Invalid renderer input");
        }

        int vertexCount = vertices.length / 3;
        ensureCapacity(vertexCount);
        projectVertices(vertices, vertexCount, view, projection,
                        viewportX, viewportY, viewportWidth, viewportHeight);

        int oldColor = graphics.getColor();
        graphics.setColor(color);
        int i;
        for (i = 0; i < triangles.length; i += 3) {
            int ia = triangles[i];
            int ib = triangles[i + 1];
            int ic = triangles[i + 2];
            if (ia < 0 || ib < 0 || ic < 0
                    || ia >= vertexCount || ib >= vertexCount
                    || ic >= vertexCount) {
                continue;
            }
            if (!valid[ia] || !valid[ib] || !valid[ic]) {
                continue;
            }

            int ax = (int)(screenX[ia] + 0.5f);
            int ay = (int)(screenY[ia] + 0.5f);
            int bx = (int)(screenX[ib] + 0.5f);
            int by = (int)(screenY[ib] + 0.5f);
            int cx = (int)(screenX[ic] + 0.5f);
            int cy = (int)(screenY[ic] + 0.5f);

            if (mode == MODE_FLAT) {
                graphics.fillTriangle(ax, ay, bx, by, cx, cy);
            } else {
                graphics.drawLine(ax, ay, bx, by);
                graphics.drawLine(bx, by, cx, cy);
                graphics.drawLine(cx, cy, ax, ay);
            }
        }
        graphics.setColor(oldColor);
    }

    private void ensureCapacity(int count) {
        if (screenX.length >= count) {
            return;
        }
        screenX = new float[count];
        screenY = new float[count];
        depth = new float[count];
        valid = new boolean[count];
    }

    private void projectVertices(float[] vertices, int count,
                                 float[] view, float[] projection,
                                 int vx, int vy, int vw, int vh) {
        int i;
        for (i = 0; i < count; i++) {
            int p = i * 3;
            float x = vertices[p];
            float y = vertices[p + 1];
            float z = vertices[p + 2];

            camera[0] = view[0] * x + view[1] * y
                      + view[2] * z + view[3];
            camera[1] = view[4] * x + view[5] * y
                      + view[6] * z + view[7];
            camera[2] = view[8] * x + view[9] * y
                      + view[10] * z + view[11];
            camera[3] = view[12] * x + view[13] * y
                      + view[14] * z + view[15];

            float cx = projection[0] * camera[0]
                     + projection[1] * camera[1]
                     + projection[2] * camera[2]
                     + projection[3] * camera[3];
            float cy = projection[4] * camera[0]
                     + projection[5] * camera[1]
                     + projection[6] * camera[2]
                     + projection[7] * camera[3];
            float cz = projection[8] * camera[0]
                     + projection[9] * camera[1]
                     + projection[10] * camera[2]
                     + projection[11] * camera[3];
            float cw = projection[12] * camera[0]
                     + projection[13] * camera[1]
                     + projection[14] * camera[2]
                     + projection[15] * camera[3];

            if (cw <= 0.000001f) {
                valid[i] = false;
                continue;
            }

            float invW = 1.0f / cw;
            float nx = cx * invW;
            float ny = cy * invW;
            float nz = cz * invW;

            /* OpenGL-style normalized depth is in [-1, 1]. */
            if (nz < -1.0f || nz > 1.0f) {
                valid[i] = false;
                continue;
            }

            screenX[i] = vx + (nx + 1.0f) * 0.5f * vw;
            screenY[i] = vy + (1.0f - ny) * 0.5f * vh;
            depth[i] = nz;
            valid[i] = true;
        }
    }
}
