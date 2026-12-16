// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

public final class InventoryLocation
{
    private final int x;
    private final int z;
    
    public static InventoryLocation of(final int x, final int z) {
        return new InventoryLocation(x, z);
    }
    
    public InventoryLocation(final int x, final int z) {
        this.x = x;
        this.z = z;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getZ() {
        return this.z;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof InventoryLocation)) {
            return false;
        }
        final InventoryLocation other = (InventoryLocation)o;
        return this.getX() == other.getX() && this.getZ() == other.getZ();
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getX();
        result = result * 59 + this.getZ();
        return result;
    }
    
    @Override
    public String toString() {
        return "InventoryLocation(x=" + this.getX() + ", z=" + this.getZ() + ")";
    }
}
