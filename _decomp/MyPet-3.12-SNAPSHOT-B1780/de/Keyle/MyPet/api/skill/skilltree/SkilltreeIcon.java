// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree;

import lombok.NonNull;

public class SkilltreeIcon
{
    @NonNull
    protected String material;
    protected boolean glowing;
    
    public SkilltreeIcon() {
        this.material = "Sapling";
        this.glowing = false;
    }
    
    @NonNull
    public String getMaterial() {
        return this.material;
    }
    
    public SkilltreeIcon setMaterial(@NonNull final String material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        this.material = material;
        return this;
    }
    
    public boolean isGlowing() {
        return this.glowing;
    }
    
    public SkilltreeIcon setGlowing(final boolean glowing) {
        this.glowing = glowing;
        return this;
    }
}
