package com.cgvsu.transform;

import com.cgvsu.math.Matrix4f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;

public class ModelTransformer {
    public static void apply(Model model, Matrix4f matrix) {
        for (int i = 0; i < model.vertices.size(); i++) {
            model.vertices.set(i, matrix.transform(model.vertices.get(i)));
        }

        Matrix4f nm = matrix.normalMatrix();
        for (int i = 0; i < model.normals.size(); i++) {
            Vector3f n = nm.transformDirection(model.normals.get(i));
            model.normals.set(i, normalize(n));
        }
    }

    private static Vector3f normalize(Vector3f v) {
        float len = (float) Math.sqrt(
                v.getX()*v.getX() + v.getY()*v.getY() + v.getZ()*v.getZ());
        if (len < 1e-9f) return v;
        return new Vector3f(v.getX()/len, v.getY()/len, v.getZ()/len);
    }
}