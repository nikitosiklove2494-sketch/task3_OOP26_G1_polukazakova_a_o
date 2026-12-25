package com.cgvsu.math;

public class Matrix4f {
    private final float[][] m;

    public Matrix4f() {
        this.m = new float[4][4];
    }

    public Matrix4f(float[][] values) {
        this.m = new float[4][4];
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                this.m[i][j] = values[i][j];
    }

    public float get(int row, int col) { return m[row][col]; }

    public static Matrix4f identity() {
        Matrix4f r = new Matrix4f();
        for (int i = 0; i < 4; i++) r.m[i][i] = 1f;
        return r;
    }

    // Матрица переноса на вектор (tx, ty, tz)
    public static Matrix4f translation(float tx, float ty, float tz) {
        Matrix4f r = identity();
        r.m[0][3] = tx;
        r.m[1][3] = ty;
        r.m[2][3] = tz;
        return r;
    }

    // Матрица масштабирования по осям X, Y, Z
    public static Matrix4f scale(float sx, float sy, float sz) {
        Matrix4f r = new Matrix4f();
        r.m[0][0] = sx;
        r.m[1][1] = sy;
        r.m[2][2] = sz;
        r.m[3][3] = 1f;
        return r;
    }

    // Поворот вокруг оси X
    public static Matrix4f rotationX(float angleRadians) {
        Matrix4f r = identity();
        float c = (float) Math.cos(angleRadians);
        float s = (float) Math.sin(angleRadians);
        r.m[1][1] =  c; r.m[1][2] = -s;
        r.m[2][1] =  s; r.m[2][2] =  c;
        return r;
    }

    // Поворот вокруг оси Y
    public static Matrix4f rotationY(float angleRadians) {
        Matrix4f r = identity();
        float c = (float) Math.cos(angleRadians);
        float s = (float) Math.sin(angleRadians);
        r.m[0][0] =  c; r.m[0][2] =  s;
        r.m[2][0] = -s; r.m[2][2] =  c;
        return r;
    }

    // Поворот вокруг оси Z
    public static Matrix4f rotationZ(float angleRadians) {
        Matrix4f r = identity();
        float c = (float) Math.cos(angleRadians);
        float s = (float) Math.sin(angleRadians);
        r.m[0][0] =  c; r.m[0][1] = -s;
        r.m[1][0] =  s; r.m[1][1] =  c;
        return r;
    }

    // Умножение этой матрицы на other: this * other
    public Matrix4f multiply(Matrix4f other) {
        Matrix4f result = new Matrix4f();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float sum = 0;
                for (int k = 0; k < 4; k++) {
                    sum += this.m[i][k] * other.m[k][j];
                }
                result.m[i][j] = sum;
            }
        }
        return result;
    }

    // Преобразование точки (w=1) с перспективным делением
    public Vector3f transform(Vector3f v) {
        float x = m[0][0]*v.getX() + m[0][1]*v.getY() + m[0][2]*v.getZ() + m[0][3];
        float y = m[1][0]*v.getX() + m[1][1]*v.getY() + m[1][2]*v.getZ() + m[1][3];
        float z = m[2][0]*v.getX() + m[2][1]*v.getY() + m[2][2]*v.getZ() + m[2][3];
        float w = m[3][0]*v.getX() + m[3][1]*v.getY() + m[3][2]*v.getZ() + m[3][3];
        if (Math.abs(w) > 1e-9f && Math.abs(w - 1f) > 1e-9f) {
            x /= w; y /= w; z /= w;
        }
        return new Vector3f(x, y, z);
    }

    // Преобразование направления (без переноса, w=0)
    public Vector3f transformDirection(Vector3f v) {
        float x = m[0][0]*v.getX() + m[0][1]*v.getY() + m[0][2]*v.getZ();
        float y = m[1][0]*v.getX() + m[1][1]*v.getY() + m[1][2]*v.getZ();
        float z = m[2][0]*v.getX() + m[2][1]*v.getY() + m[2][2]*v.getZ();
        return new Vector3f(x, y, z);
    }

    public Matrix4f normalMatrix() {
        float[][] a = new float[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                a[i][j] = m[i][j];

        float det = a[0][0]*(a[1][1]*a[2][2] - a[1][2]*a[2][1])
                - a[0][1]*(a[1][0]*a[2][2] - a[1][2]*a[2][0])
                + a[0][2]*(a[1][0]*a[2][1] - a[1][1]*a[2][0]);

        if (Math.abs(det) < 1e-9f) {
            return identity();
        }

        float invDet = 1f / det;
        float[][] inv = new float[3][3];
        inv[0][0] =  (a[1][1]*a[2][2] - a[1][2]*a[2][1]) * invDet;
        inv[0][1] = -(a[0][1]*a[2][2] - a[0][2]*a[2][1]) * invDet;
        inv[0][2] =  (a[0][1]*a[1][2] - a[0][2]*a[1][1]) * invDet;
        inv[1][0] = -(a[1][0]*a[2][2] - a[1][2]*a[2][0]) * invDet;
        inv[1][1] =  (a[0][0]*a[2][2] - a[0][2]*a[2][0]) * invDet;
        inv[1][2] = -(a[0][0]*a[1][2] - a[0][2]*a[1][0]) * invDet;
        inv[2][0] =  (a[1][0]*a[2][1] - a[1][1]*a[2][0]) * invDet;
        inv[2][1] = -(a[0][0]*a[2][1] - a[0][1]*a[2][0]) * invDet;
        inv[2][2] =  (a[0][0]*a[1][1] - a[0][1]*a[1][0]) * invDet;

        Matrix4f result = identity();
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                result.m[i][j] = inv[j][i];
        return result;
    }
}
