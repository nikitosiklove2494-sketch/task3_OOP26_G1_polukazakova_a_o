package com.cgvsu.transform;

import com.cgvsu.math.Matrix4f;
import com.cgvsu.model.Model;

public class TranslationOperation implements ModelOperation {

    private final float x;
    private final float y;
    private final float z;

    public TranslationOperation(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public void apply(Model model) {
        Matrix4f translation = Matrix4f.translation(x, y, z);
        ModelTransformer.apply(model, translation);
    }
}