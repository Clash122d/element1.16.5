// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Slime;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("slimesize")
public class SlimeSize extends Trait
{
    @Persist
    private int size;
    private boolean slime;
    
    public SlimeSize() {
        super("slimesize");
        this.size = 3;
    }
    
    public void describe(final CommandSender sender) {
        Messaging.sendTr(sender, "citizens.commands.npc.size.description", this.npc.getName(), this.size);
    }
    
    public int getSize() {
        return this.size;
    }
    
    @Override
    public void onSpawn() {
        if (!(this.npc.getEntity() instanceof Slime)) {
            this.slime = false;
            return;
        }
        ((Slime)this.npc.getEntity()).setSize(this.size);
        this.slime = true;
    }
    
    public void setSize(final int size) {
        this.size = size;
        if (this.slime) {
            ((Slime)this.npc.getEntity()).setSize(size);
        }
    }
}
