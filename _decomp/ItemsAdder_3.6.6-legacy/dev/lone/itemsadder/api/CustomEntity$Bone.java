// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.Location;
import ia.m.aA;

public class CustomEntity$Bone
{
    int ordinal;
    int id;
    aA internal;
    
    static CustomEntity$Bone wrap(final aA aa, final int n) {
        if (aa.cu() != null) {
            return new CustomEntity$MountBone(n, aa);
        }
        return new CustomEntity$Bone(n, aa);
    }
    
    CustomEntity$Bone(final int ordinal, final aA internal) {
        this.ordinal = ordinal;
        this.internal = internal;
        this.id = internal.jn.IK;
    }
    
    public String getName() {
        return this.internal.jo.getId();
    }
    
    public int getOrdinal() {
        return this.ordinal;
    }
    
    public int getId() {
        return this.id;
    }
    
    public Location getLocation() {
        return this.internal.ct();
    }
    
    public int getColor() {
        if (this.internal.jn == null) {
            throw new RuntimeException("Client entity is null! Something failed to load.");
        }
        return this.internal.jn.getColor();
    }
    
    public void setColor(final int color) {
        if (this.internal.jn == null) {
            throw new RuntimeException("Client entity is null! Something failed to load.");
        }
        this.internal.setColor(color);
    }
    
    public boolean getEnchanted() {
        if (this.internal.jn == null) {
            throw new RuntimeException("Client entity is null! Something failed to load.");
        }
        return this.internal.jn.getEnchanted();
    }
    
    public void setEnchanted(final boolean enchanted) {
        if (this.internal.jn == null) {
            throw new RuntimeException("Client entity is null! Something failed to load.");
        }
        this.internal.setEnchanted(enchanted);
    }
}
