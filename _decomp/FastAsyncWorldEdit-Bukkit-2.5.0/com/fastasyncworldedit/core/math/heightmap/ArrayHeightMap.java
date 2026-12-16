// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

public class ArrayHeightMap extends ScalableHeightMap
{
    private final char[][] height;
    private final int width;
    private final int length;
    private final double scale;
    private double rx;
    private double rz;
    
    public ArrayHeightMap(final char[][] height, final double scale) {
        this.setSize(5);
        this.height = height;
        this.width = height.length;
        this.length = height[0].length;
        this.scale = scale;
    }
    
    @Override
    public void setSize(final int size) {
        super.setSize(size);
        this.rx = this.width / (double)(size << 1);
        this.rz = this.length / (double)(size << 1);
    }
    
    @Override
    public double getHeight(int x, int z) {
        x = (int)Math.max(0.0, Math.min(this.width - 1, (x + this.size) * this.rx));
        z = (int)Math.max(0.0, Math.min(this.length - 1, (z + this.size) * this.rz));
        return this.height[x][z] * this.size / this.scale;
    }
}
