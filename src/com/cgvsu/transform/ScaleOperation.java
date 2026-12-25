package com.cgvsu.transform;

import com.cgvsu.math.Matrix4f;
import com.cgvsu.model.Model;

public class ScaleOperation implements ModelOperation {

    private final float x;
    private final float y;
    private final float z;

    public ScaleOperation(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public void apply(Model model) {
        Matrix4f scale = Matrix4f.scale(x, y, z);
        ModelTransformer.apply(model, scale);
    }
}