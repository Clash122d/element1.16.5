// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Sheep;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.event.entity.SheepDyeWoolEvent;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("woolcolor")
public class WoolColor extends Trait
{
    private DyeColor color;
    boolean sheep;
    
    public WoolColor() {
        super("woolcolor");
        this.color = DyeColor.WHITE;
        this.sheep = false;
    }
    
    public DyeColor getColor() {
        return this.color;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        try {
            this.color = DyeColor.valueOf(key.getString(""));
        }
        catch (final Exception ex) {
            this.color = DyeColor.WHITE;
        }
    }
    
    @EventHandler
    private void onSheepDyeWool(final SheepDyeWoolEvent event) {
        if (this.npc.equals(CitizensAPI.getNPCRegistry().getNPC((Entity)event.getEntity()))) {
            event.setCancelled(true);
        }
    }
    
    @Override
    public void onSpawn() {
        if (this.npc.getEntity() instanceof Sheep) {
            ((Sheep)this.npc.getEntity()).setColor(this.color);
            this.sheep = true;
        }
        else {
            this.sheep = false;
        }
    }
    
    @Override
    public void save(final DataKey key) {
        key.setString("", this.color.name());
    }
    
    public void setColor(final DyeColor color) {
        this.color = color;
        if (this.sheep) {
            ((Sheep)this.npc.getEntity()).setColor(color);
        }
    }
    
    @Override
    public String toString() {
        return "WoolColor{" + this.color.name() + "}";
    }
}
