// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

import java.io.IOException;
import java.awt.image.BufferedImage;
import com.fastasyncworldedit.core.util.MainUtil;
import java.io.InputStream;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.math.IntPair;
import java.util.HashSet;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.util.MathMan;

public class ScalableHeightMap implements HeightMap
{
    public int size2;
    public int size;
    
    public ScalableHeightMap() {
        this.setSize(5);
    }
    
    @Override
    public void setSize(final int size) {
        this.size = size;
        this.size2 = size * size;
    }
    
    @Override
    public double getHeight(final int x, final int z) {
        final int dx = Math.abs(x);
        final int dz = Math.abs(z);
        final int d2 = dx * dx + dz * dz;
        if (d2 > this.size2) {
            return 0.0;
        }
        return Math.max(0.0f, this.size - MathMan.sqrtApprox((float)d2));
    }
    
    public static ScalableHeightMap fromShape(final Shape shape) {
        return switch (shape) {
            default -> throw new IncompatibleClassChangeError();
            case CONE -> new ScalableHeightMap();
            case CYLINDER -> new FlatScalableHeightMap();
        };
    }
    
    public static ScalableHeightMap fromClipboard(final Clipboard clipboard, final int minY, final int maxY) {
        final BlockVector3 dim = clipboard.getDimensions();
        final char[][] heightArray = new char[dim.getBlockX()][dim.getBlockZ()];
        final int clipMinX = clipboard.getMinimumPoint().getBlockX();
        final int clipMinZ = clipboard.getMinimumPoint().getBlockZ();
        final int clipMinY = clipboard.getMinimumPoint().getBlockY();
        final int clipMaxY = clipboard.getMaximumPoint().getBlockY();
        final int clipHeight = clipMaxY - clipMinY + 1;
        final HashSet<IntPair> visited = new HashSet<IntPair>();
        final MutableBlockVector3 bv = new MutableBlockVector3();
        for (final BlockVector3 pos : clipboard.getRegion()) {
            final IntPair pair = new IntPair(pos.getBlockX(), pos.getBlockZ());
            if (visited.contains(pair)) {
                continue;
            }
            visited.add(pair);
            final int xx = pos.getBlockX();
            final int zz = pos.getBlockZ();
            int highestY = clipMinY;
            bv.setComponents(pos);
            for (int y = clipMinY; y <= clipMaxY; ++y) {
                bv.mutY(y);
                final BlockState block = clipboard.getBlock(bv);
                if (!block.getBlockType().getMaterial().isAir()) {
                    highestY = y + 1;
                }
            }
            final int x = xx - clipMinX;
            final int z = zz - clipMinZ;
            heightArray[x][z] = (char)Math.min(clipMaxY, (maxY - minY + 1) * (highestY - clipMinY) / clipHeight);
        }
        return new ArrayHeightMap(heightArray, maxY - minY + 1);
    }
    
    public static ScalableHeightMap fromPNG(final InputStream stream) throws IOException {
        final BufferedImage heightFile = MainUtil.readImage(stream);
        final int width = heightFile.getWidth();
        final int length = heightFile.getHeight();
        final char[][] array = new char[width][length];
        final double third = 0.3333333333333333;
        final double alphaInverse = 0.00392156862745098;
        for (int x = 0; x < width; ++x) {
            for (int z = 0; z < length; ++z) {
                final int pixel = heightFile.getRGB(x, z);
                final int red = pixel >> 16 & 0xFF;
                final int green = pixel >> 8 & 0xFF;
                final int blue = pixel & 0xFF;
                final int alpha = pixel >> 24 & 0xFF;
                array[x][z] = (char)(alpha * ((red + green + blue) * third) * alphaInverse);
            }
        }
        return new ArrayHeightMap(array, 256.0);
    }
    
    public enum Shape
    {
        CONE, 
        CYLINDER;
    }
}
