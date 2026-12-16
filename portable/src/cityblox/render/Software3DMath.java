package cityblox.render;

/**
 * Small floating-point 3D math helpers for the MIDP software-renderer path.
 *
 * Matrices are 4x4 row-major arrays and points are column vectors.
 * This class deliberately avoids M3G, MMAPI, Nokia APIs, generics and
 * newer Java language/library features so it can be compiled for CLDC 1.0.
 *
 * This is a new renderer utility; it is not a drop-in replacement for M3G.
 */
public final class Software3DMath {
    private Software3DMath() {
    }

    public static void identity(float[] m) {
        checkMatrix(m);
        int i;
        for (i = 0; i < 16; i++) {
            m[i] = 0.0f;
        }
        m[0] = 1.0f;
        m[5] = 1.0f;
        m[10] = 1.0f;
        m[15] = 1.0f;
    }

    public static void multiply(float[] out, float[] a, float[] b) {
        checkMatrix(out);
        checkMatrix(a);
        checkMatrix(b);
        float[] tmp = new float[16];
        int r;
        int c;
        int k;
        for (r = 0; r < 4; r++) {
            for (c = 0; c < 4; c++) {
                float value = 0.0f;
                for (k = 0; k < 4; k++) {
                    value += a[r * 4 + k] * b[k * 4 + c];
                }
                tmp[r * 4 + c] = value;
            }
        }
        System.arraycopy(tmp, 0, out, 0, 16);
    }

    /** out = matrix * (x,y,z,1). */
    public static void transformPoint(float[] matrix, float x, float y,
                                       float z, float[] out) {
        checkMatrix(matrix);
        if (out == null || out.length < 4) {
            throw new IllegalArgumentException("out must contain 4 floats");
        }
        out[0] = matrix[0] * x + matrix[1] * y
               + matrix[2] * z + matrix[3];
        out[1] = matrix[4] * x + matrix[5] * y
               + matrix[6] * z + matrix[7];
        out[2] = matrix[8] * x + matrix[9] * y
               + matrix[10] * z + matrix[11];
        out[3] = matrix[12] * x + matrix[13] * y
               + matrix[14] * z + matrix[15];
    }

    public static void translation(float[] out, float x, float y, float z) {
        identity(out);
        out[3] = x;
        out[7] = y;
        out[11] = z;
    }

    public static void rotationX(float[] out, float radians) {
        identity(out);
        float c = (float)Math.cos(radians);
        float s = (float)Math.sin(radians);
        out[5] = c;
        out[6] = -s;
        out[9] = s;
        out[10] = c;
    }

    public static void rotationY(float[] out, float radians) {
        identity(out);
        float c = (float)Math.cos(radians);
        float s = (float)Math.sin(radians);
        out[0] = c;
        out[2] = s;
        out[8] = -s;
        out[10] = c;
    }

    public static void rotationZ(float[] out, float radians) {
        identity(out);
        float c = (float)Math.cos(radians);
        float s = (float)Math.sin(radians);
        out[0] = c;
        out[1] = -s;
        out[4] = s;
        out[5] = c;
    }

    /**
     * Builds a right-handed look-at view matrix.
     * The supplied up vector is corrected to be perpendicular to the view.
     */
    public static boolean lookAt(float[] out,
                                 float eyeX, float eyeY, float eyeZ,
                                 float targetX, float targetY, float targetZ,
                                 float upX, float upY, float upZ) {
        checkMatrix(out);
        float fx = targetX - eyeX;
        float fy = targetY - eyeY;
        float fz = targetZ - eyeZ;
        float fl = length(fx, fy, fz);
        if (fl < 0.000001f) {
            return false;
        }
        fx /= fl;
        fy /= fl;
        fz /= fl;

        float sx = fy * upZ - fz * upY;
        float sy = fz * upX - fx * upZ;
        float sz = fx * upY - fy * upX;
        float sl = length(sx, sy, sz);
        if (sl < 0.000001f) {
            return false;
        }
        sx /= sl;
        sy /= sl;
        sz /= sl;

        float ux = sy * fz - sz * fy;
        float uy = sz * fx - sx * fz;
        float uz = sx * fy - sy * fx;

        out[0] = sx;
        out[1] = sy;
        out[2] = sz;
        out[3] = -(sx * eyeX + sy * eyeY + sz * eyeZ);
        out[4] = ux;
        out[5] = uy;
        out[6] = uz;
        out[7] = -(ux * eyeX + uy * eyeY + uz * eyeZ);
        out[8] = -fx;
        out[9] = -fy;
        out[10] = -fz;
        out[11] = fx * eyeX + fy * eyeY + fz * eyeZ;
        out[12] = 0.0f;
        out[13] = 0.0f;
        out[14] = 0.0f;
        out[15] = 1.0f;
        return true;
    }

    /** Creates a perspective projection matrix. FOV is in degrees. */
    public static boolean perspective(float[] out, float fovDegrees,
                                      float aspect, float near, float far) {
        checkMatrix(out);
        if (fovDegrees <= 0.0f || fovDegrees >= 180.0f
                || aspect <= 0.0f || near <= 0.0f || far <= near) {
            return false;
        }
        int i;
        for (i = 0; i < 16; i++) {
            out[i] = 0.0f;
        }
        float halfRadians = fovDegrees * 0.008726646259971648f;
        float f = 1.0f / (float)Math.tan(halfRadians);
        out[0] = f / aspect;
        out[5] = f;
        out[10] = (far + near) / (near - far);
        out[11] = (2.0f * far * near) / (near - far);
        out[14] = -1.0f;
        return true;
    }

    /**
     * Projects a world-space point to screen coordinates.
     * Returns false for points behind the camera or invalid clip W.
     * out[0]=screen X, out[1]=screen Y, out[2]=NDC depth.
     */
    public static boolean project(float[] view, float[] projection,
                                  float x, float y, float z,
                                  int viewportX, int viewportY,
                                  int viewportWidth, int viewportHeight,
                                  float[] out) {
        checkMatrix(view);
        checkMatrix(projection);
        if (out == null || out.length < 3
                || viewportWidth <= 0 || viewportHeight <= 0) {
            return false;
        }
        float[] camera = new float[4];
        float[] clip = new float[4];
        transformPoint(view, x, y, z, camera);
        transformPoint(projection, camera[0], camera[1], camera[2], clip);
        if (clip[3] <= 0.000001f) {
            return false;
        }
        float invW = 1.0f / clip[3];
        float nx = clip[0] * invW;
        float ny = clip[1] * invW;
        float nz = clip[2] * invW;
        out[0] = viewportX + (nx + 1.0f) * 0.5f * viewportWidth;
        out[1] = viewportY + (1.0f - ny) * 0.5f * viewportHeight;
        out[2] = nz;
        return true;
    }

    public static float length(float x, float y, float z) {
        return (float)Math.sqrt(x * x + y * y + z * z);
    }

    private static void checkMatrix(float[] m) {
        if (m == null || m.length < 16) {
            throw new IllegalArgumentException("matrix must contain 16 floats");
        }
    }
}
