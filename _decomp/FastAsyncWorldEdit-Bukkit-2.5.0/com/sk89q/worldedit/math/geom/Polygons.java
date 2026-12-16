// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.geom;

import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.BlockVector2;

public final class Polygons
{
    private Polygons() {
    }
    
    public static List<BlockVector2> polygonizeCylinder(final BlockVector2 center, final Vector2 radius, final int maxPoints) {
        int nPoints = (int)Math.ceil(3.141592653589793 * radius.length());
        if (maxPoints >= 0 && nPoints >= maxPoints) {
            nPoints = maxPoints - 1;
        }
        final List<BlockVector2> points = new ArrayList<BlockVector2>(nPoints);
        for (int i = 0; i < nPoints; ++i) {
            final double angle = i * 6.283185307179586 / nPoints;
            final Vector2 pos = Vector2.at(Math.cos(angle), Math.sin(angle));
            final BlockVector2 blockVector2D = pos.multiply(radius).toBlockPoint().add(center);
            points.add(blockVector2D);
        }
        return points;
    }
}
