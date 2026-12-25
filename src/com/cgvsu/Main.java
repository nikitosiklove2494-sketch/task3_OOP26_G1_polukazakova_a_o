package com.cgvsu;

import com.cgvsu.math.Matrix4f;
import com.cgvsu.model.Model;
import com.cgvsu.obgwriter.ObjWriter;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.transform.*;

import java.util.List;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {

        Path inputPath = args.length > 0
                ? Path.of(args[0])
                : Path.of("src/com/cgvsu/3DModels/Faceform/WrapHead.obj");

        String fileContent = Files.readString(inputPath);

        System.out.println("Loading model ...");
        Model model = ObjReader.read(fileContent);
        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Texture vertices: " + model.textureVertices.size());
        System.out.println("Normals: " + model.normals.size());
        System.out.println("Polygons: " + model.polygons.size());

        //Matrix4f transform = Matrix4f.identity();

        //transform = Matrix4f.rotationY((float) Math.toRadians(90)).multiply(transform);
        //transform = Matrix4f.scale(6f, -2f, 4f).multiply(transform);
        //transform = Matrix4f.translation(100f, 0f, 0f).multiply(transform);

        List<ModelOperation> operations = List.of(
                new RotationOperation((float) Math.toRadians(90)),
                new ScaleOperation(6, -2, 4),
                new TranslationOperation(100, 0, 0)
        );

        for (ModelOperation operation : operations) {
            operation.apply(model);
        }

        Path outputPath = args.length > 1 ? Path.of(args[1]) : Path.of("output.obj");
        Files.writeString(outputPath, ObjWriter.write(model));
        System.out.println("Transformed model saved to: " + outputPath.toAbsolutePath());
    }
}
