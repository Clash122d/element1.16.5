// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Sheep;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.event.player.PlayerShearEntityEvent;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("sheeptrait")
public class SheepTrait extends Trait
{
    @Persist("color")
    private DyeColor color;
    @Persist("sheared")
    private boolean sheared;
    
    public SheepTrait() {
        super("sheeptrait");
        this.color = DyeColor.WHITE;
        this.sheared = false;
    }
    
    public DyeColor getColor() {
        return this.color;
    }
    
    public boolean isSheared() {
        return this.sheared;
    }
    
    @EventHandler
    private void onPlayerShearEntityEvent(final PlayerShearEntityEvent event) {
        if (this.npc != null && this.npc.equals(CitizensAPI.getNPCRegistry().getNPC(event.getEntity()))) {
            event.setCancelled(true);
        }
    }
    
    @Override
    public void run() {
        if (this.npc.getEntity() instanceof Sheep) {
            final Sheep sheep = (Sheep)this.npc.getEntity();
            sheep.setSheared(this.sheared);
            sheep.setColor(this.color);
        }
    }
    
    public void setColor(final DyeColor color) {
        this.color = color;
    }
    
    public void setSheared(final boolean sheared) {
        this.sheared = sheared;
    }
    
    public boolean toggleSheared() {
        return this.sheared = !this.sheared;
    }
}
