// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("gravity")
public class Gravity extends Trait implements Toggleable
{
    @Persist("enabled")
    private boolean nogravity;
    
    public Gravity() {
        super("gravity");
    }
    
    private void applyImmediately() {
        if (this.nogravity && this.npc.getEntity() != null) {
            this.npc.getEntity().setVelocity(this.npc.getEntity().getVelocity().setY(0));
            NMS.setNoGravity(this.npc.getEntity(), this.nogravity);
        }
    }
    
    public void gravitate(final boolean gravitate) {
        this.nogravity = gravitate;
    }
    
    public boolean hasGravity() {
        return !this.nogravity;
    }
    
    @Override
    public void onSpawn() {
        this.applyImmediately();
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            return;
        }
        NMS.setNoGravity(this.npc.getEntity(), this.nogravity);
    }
    
    public void setEnabled(final boolean enabled) {
        this.nogravity = enabled;
    }
    
    @Override
    public boolean toggle() {
        this.nogravity = !this.nogravity;
        this.applyImmediately();
        return this.nogravity;
    }
}
