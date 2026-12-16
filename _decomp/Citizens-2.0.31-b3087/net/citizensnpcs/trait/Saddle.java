// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Pig;
import org.bukkit.entity.Steerable;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("saddle")
public class Saddle extends Trait implements Toggleable
{
    @Persist("")
    private boolean saddle;
    private boolean steerable;
    private static boolean SUPPORT_STEERABLE;
    
    public Saddle() {
        super("saddle");
    }
    
    @Override
    public void onSpawn() {
        if (Util.optionalEntitySet("PIG", "STRIDER").contains(this.npc.getEntity().getType())) {
            this.steerable = true;
            this.updateSaddleState();
        }
        else {
            this.steerable = false;
        }
    }
    
    @Override
    public boolean toggle() {
        this.saddle = !this.saddle;
        if (this.steerable) {
            this.updateSaddleState();
        }
        return this.saddle;
    }
    
    @Override
    public String toString() {
        return "Saddle{" + this.saddle + "}";
    }
    
    private void updateSaddleState() {
        if (Saddle.SUPPORT_STEERABLE) {
            try {
                ((Steerable)this.npc.getEntity()).setSaddle(this.saddle);
            }
            catch (final Throwable t) {
                Saddle.SUPPORT_STEERABLE = false;
                ((Pig)this.npc.getEntity()).setSaddle(this.saddle);
            }
        }
        else {
            ((Pig)this.npc.getEntity()).setSaddle(this.saddle);
        }
    }
    
    public boolean useSaddle() {
        return this.saddle;
    }
    
    static {
        Saddle.SUPPORT_STEERABLE = true;
    }
}
