package com.cgvsu.transform;

import com.cgvsu.math.Matrix4f;
import com.cgvsu.model.Model;

public class RotationOperation implements ModelOperation {

    private final float angle;

    public RotationOperation(float angle) {
        this.angle = angle;
    }

    @Override
    public void apply(Model model) {
        Matrix4f rotation = Matrix4f.rotationY(angle);
        ModelTransformer.apply(model, rotation);
    }
}