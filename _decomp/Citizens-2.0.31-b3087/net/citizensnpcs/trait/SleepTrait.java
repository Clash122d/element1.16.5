// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Villager;
import org.bukkit.block.Bed;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.Location;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("sleeptrait")
public class SleepTrait extends Trait
{
    @Persist
    private Location at;
    private boolean sleeping;
    private static Boolean SUPPORT_BLOCKDATA;
    private static boolean SUPPORT_BLOCKSTATE;
    
    public SleepTrait() {
        super("sleeptrait");
    }
    
    @Override
    public void onDespawn() {
        this.sleeping = false;
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            return;
        }
        if (this.at == null) {
            if (this.sleeping) {
                this.wakeup();
            }
            return;
        }
        if (SleepTrait.SUPPORT_BLOCKDATA == null) {
            try {
                SleepTrait.SUPPORT_BLOCKDATA = true;
                this.at.getBlock().getBlockData();
            }
            catch (final NoSuchMethodError e) {
                SleepTrait.SUPPORT_BLOCKDATA = false;
            }
        }
        if (this.npc.getEntity() instanceof Player) {
            final Player player = (Player)this.npc.getEntity();
            if (!SleepTrait.SUPPORT_BLOCKSTATE) {
                NMS.sleep(player, true);
            }
            else {
                try {
                    if ((SleepTrait.SUPPORT_BLOCKDATA && this.at.getBlock().getBlockData() instanceof Bed) || this.at.getBlock().getState() instanceof Bed) {
                        player.sleep(this.at, true);
                    }
                    else {
                        NMS.sleep(player, true);
                    }
                }
                catch (final Throwable t) {
                    SleepTrait.SUPPORT_BLOCKSTATE = false;
                    NMS.sleep(player, true);
                }
            }
            this.sleeping = true;
        }
        else if (this.npc.getEntity() instanceof Villager) {
            this.sleeping = ((Villager)this.npc.getEntity()).sleep(this.at);
        }
    }
    
    public void setSleeping(final Location at) {
        this.at = ((at != null) ? at.clone() : null);
        this.wakeup();
    }
    
    private void wakeup() {
        if (this.npc.getEntity() instanceof Player) {
            NMS.sleep((Player)this.npc.getEntity(), false);
        }
        else if (this.npc.getEntity() instanceof Villager) {
            ((Villager)this.npc.getEntity()).wakeup();
        }
        this.sleeping = false;
    }
    
    static {
        SleepTrait.SUPPORT_BLOCKDATA = null;
        SleepTrait.SUPPORT_BLOCKSTATE = true;
    }
}
