// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Camel;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("cameltrait")
public class CamelTrait extends Trait
{
    @Persist
    private CamelPose pose;
    
    public CamelTrait() {
        super("cameltrait");
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Camel) {
            final Camel camel = (Camel)this.npc.getEntity();
            if (this.pose != null) {
                NMS.setCamelPose(this.npc.getEntity(), this.pose);
            }
        }
    }
    
    public void setPose(final CamelPose pose) {
        this.pose = pose;
    }
    
    @Command(aliases = { "npc" }, usage = "camel (--pose pose)", desc = "Sets camel modifiers", modifiers = { "camel" }, min = 1, max = 1, permission = "citizens.npc.camel")
    @Requirements(selected = true, ownership = true, types = { EntityType.CAMEL })
    public static void camel(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "pose" }) final CamelPose pose) throws CommandException {
        final CamelTrait trait = npc.getOrAddTrait(CamelTrait.class);
        String output = "";
        if (pose != null) {
            trait.setPose(pose);
            output += Messaging.tr("citizens.commands.npc.camel.pose-set", pose);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
    
    public enum CamelPose
    {
        PANIC, 
        SITTING, 
        STANDING;
    }
}
