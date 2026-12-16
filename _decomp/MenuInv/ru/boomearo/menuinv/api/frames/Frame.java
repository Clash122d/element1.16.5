// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InventoryLocation;

public abstract class Frame
{
    protected final String name;
    protected final InventoryLocation first;
    protected final InventoryLocation second;
    protected final int width;
    protected final int height;
    
    public Frame(final String name, final InventoryLocation first, final InventoryLocation second) {
        this.name = name;
        final int xMin = Math.min(first.getX(), second.getX());
        final int zMin = Math.min(first.getZ(), second.getZ());
        this.first = InventoryLocation.of(xMin, zMin);
        final int xMax = Math.max(first.getX(), second.getX());
        final int zMax = Math.max(first.getZ(), second.getZ());
        this.second = InventoryLocation.of(xMax, zMax);
        this.width = Math.abs(second.getX() - first.getX());
        this.height = Math.abs(second.getZ() - first.getZ());
    }
    
    public Frame(final String name, final InventoryLocation loc, final int width, final int height) {
        this(name, InventoryLocation.of(loc.getX(), loc.getZ()), InventoryLocation.of(loc.getX() + width, loc.getZ() + height));
    }
    
    public boolean isInsideFrame(final int slot) {
        final int y = slot / this.width;
        final int x = slot - y * this.width;
        return this.isInsideFrame(x, y);
    }
    
    public boolean isInsideFrame(final int x, final int z) {
        return x >= this.first.getX() && z >= this.first.getZ() && x <= this.second.getX() && z <= this.second.getZ();
    }
    
    public String getName() {
        return this.name;
    }
    
    public InventoryLocation getFirst() {
        return this.first;
    }
    
    public InventoryLocation getSecond() {
        return this.second;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
}
