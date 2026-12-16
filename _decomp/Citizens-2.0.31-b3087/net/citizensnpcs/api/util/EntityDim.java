// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import org.bukkit.entity.Entity;

public class EntityDim
{
    public final float height;
    public final float width;
    
    public EntityDim(final double width, final double height) {
        this((float)width, (float)height);
    }
    
    public EntityDim(final float width, final float height) {
        this.width = width;
        this.height = height;
    }
    
    public EntityDim clone() {
        return new EntityDim(this.width, this.height);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final EntityDim other = (EntityDim)obj;
        return Double.doubleToLongBits(this.height) == Double.doubleToLongBits(other.height) && Double.doubleToLongBits(this.width) == Double.doubleToLongBits(other.width);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp = Double.doubleToLongBits(this.height);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.width);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
    
    public EntityDim mul(final float scale) {
        return new EntityDim(this.width * scale, this.height * scale);
    }
    
    @Override
    public String toString() {
        return "EntityDim [height=" + this.height + ", width=" + this.width + "]";
    }
    
    public static EntityDim from(final Entity entity) {
        return new EntityDim(entity.getWidth(), entity.getHeight());
    }
}
