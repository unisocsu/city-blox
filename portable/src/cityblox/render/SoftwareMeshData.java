package cityblox.render;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Compact, MIDP-friendly container for converted static mesh data.
 *
 * Binary format (big-endian):
 *   int   magic 0x43424D31 ("CBM1")
 *   short version (1)
 *   short flags (reserved; must be zero)
 *   int   vertexCount
 *   int   triangleCount
 *   vertexCount * (float x, float y, float z)
 *   triangleCount * (int a, int b, int c)
 *
 * The loader owns the arrays it reads. It does not close the supplied stream.
 * This format intentionally stores geometry only; material and texture data
 * will be added as a separately versioned extension once the M3G appearance
 * mapping is converted.
 */
public final class SoftwareMeshData {
    public static final int MAGIC = 0x43424D31;
    public static final int VERSION = 1;

    /* Conservative limits for small Java ME devices. */
    public static final int MAX_VERTICES = 8192;
    public static final int MAX_TRIANGLES = 16384;

    private final float[] vertices;
    private final int[] triangles;

    private SoftwareMeshData(float[] vertices, int[] triangles) {
        this.vertices = vertices;
        this.triangles = triangles;
    }

    public static SoftwareMeshData read(InputStream input)
            throws IOException {
        if (input == null) {
            throw new IOException("Missing mesh input");
        }

        DataInputStream data = new DataInputStream(input);
        int magic = data.readInt();
        int version = data.readUnsignedShort();
        int flags = data.readUnsignedShort();
        int vertexCount = data.readInt();
        int triangleCount = data.readInt();

        if (magic != MAGIC) {
            throw new IOException("Not a CBM mesh file");
        }
        if (version != VERSION || flags != 0) {
            throw new IOException("Unsupported CBM version or flags");
        }
        if (vertexCount < 1 || vertexCount > MAX_VERTICES
                || triangleCount < 1 || triangleCount > MAX_TRIANGLES) {
            throw new IOException("Mesh size outside supported limits");
        }

        float[] vertices = new float[vertexCount * 3];
        int i;
        for (i = 0; i < vertices.length; i++) {
            float value = data.readFloat();
            if (value != value || value > 100000000.0f
                    || value < -100000000.0f) {
                throw new IOException("Invalid vertex coordinate");
            }
            vertices[i] = value;
        }

        int[] triangles = new int[triangleCount * 3];
        for (i = 0; i < triangles.length; i++) {
            int index = data.readInt();
            if (index < 0 || index >= vertexCount) {
                throw new IOException("Triangle index outside vertex array");
            }
            triangles[i] = index;
        }

        return new SoftwareMeshData(vertices, triangles);
    }

    public int getVertexCount() {
        return vertices.length / 3;
    }

    public int getTriangleCount() {
        return triangles.length / 3;
    }

    /**
     * Returns the packed XYZ array. Treat it as read-only.
     */
    public float[] getVertices() {
        return vertices;
    }

    /**
     * Returns the packed triangle-index array. Treat it as read-only.
     */
    public int[] getTriangles() {
        return triangles;
    }
}
