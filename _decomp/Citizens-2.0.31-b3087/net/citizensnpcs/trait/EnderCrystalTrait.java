// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.EnderCrystal;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("endercrystaltrait")
public class EnderCrystalTrait extends Trait
{
    @Persist
    private boolean showBase;
    private static boolean SUPPORT_SHOW_BOTTOM;
    
    public EnderCrystalTrait() {
        super("endercrystaltrait");
    }
    
    public boolean isShowBase() {
        return this.showBase;
    }
    
    @Override
    public void onSpawn() {
        this.updateModifiers();
    }
    
    public void setShowBase(final boolean showBase) {
        this.showBase = showBase;
        this.updateModifiers();
    }
    
    private void updateModifiers() {
        if (!(this.npc.getEntity() instanceof EnderCrystal) || !EnderCrystalTrait.SUPPORT_SHOW_BOTTOM) {
            return;
        }
        final EnderCrystal crystal = (EnderCrystal)this.npc.getEntity();
        try {
            crystal.setShowingBottom(this.showBase);
        }
        catch (final NoSuchMethodError err) {
            EnderCrystalTrait.SUPPORT_SHOW_BOTTOM = false;
        }
    }
    
    static {
        EnderCrystalTrait.SUPPORT_SHOW_BOTTOM = true;
    }
}
