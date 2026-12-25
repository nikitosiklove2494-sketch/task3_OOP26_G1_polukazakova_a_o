package com.cgvsu.obgwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;

public class ObjWriter {

    public static String write(Model model) {
        StringBuilder sb = new StringBuilder();

        for (Vector3f v : model.vertices) {
            sb.append("v ")
                    .append(v.getX()).append(' ')
                    .append(v.getY()).append(' ')
                    .append(v.getZ()).append('\n');
        }

        for (Vector2f vt : model.textureVertices) {
            sb.append("vt ")
                    .append(vt.getX()).append(' ')
                    .append(vt.getY()).append('\n');
        }

        for (Vector3f n : model.normals) {
            sb.append("vn ")
                    .append(n.getX()).append(' ')
                    .append(n.getY()).append(' ')
                    .append(n.getZ()).append('\n');
        }

        for (Polygon p : model.polygons) {
            ArrayList<Integer> vi = p.getVertexIndices();
            ArrayList<Integer> ti = p.getTextureVertexIndices();
            ArrayList<Integer> ni = p.getNormalIndices();

            sb.append('f');
            for (int i = 0; i < vi.size(); i++) {
                sb.append(' ').append(vi.get(i) + 1);

                boolean hasTi = i < ti.size();
                boolean hasNi = i < ni.size();

                if (hasTi && hasNi) {
                    sb.append('/').append(ti.get(i) + 1).append('/').append(ni.get(i) + 1);
                } else if (hasTi) {
                    sb.append('/').append(ti.get(i) + 1);
                } else if (hasNi) {
                    sb.append("//").append(ni.get(i) + 1);
                }
            }
            sb.append('\n');
        }

        return sb.toString();
    }
}