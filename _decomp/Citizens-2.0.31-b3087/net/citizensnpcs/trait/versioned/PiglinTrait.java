// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Piglin;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("piglintrait")
public class PiglinTrait extends Trait
{
    @Persist
    private boolean dancing;
    
    public PiglinTrait() {
        super("piglintrait");
    }
    
    public boolean isDancing() {
        return this.dancing;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Piglin) {
            NMS.setPiglinDancing(this.npc.getEntity(), this.dancing);
        }
    }
    
    public void setDancing(final boolean dancing) {
        this.dancing = dancing;
    }
    
    @Command(aliases = { "npc" }, usage = "piglin (--dancing [true|false])", desc = "Sets piglin modifiers.", modifiers = { "piglin" }, min = 1, max = 1, permission = "citizens.npc.piglin")
    @Requirements(selected = true, ownership = true, types = { EntityType.PIGLIN })
    public static void piglin(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "dancing" }) final Boolean dancing) throws CommandException {
        final PiglinTrait trait = npc.getOrAddTrait(PiglinTrait.class);
        boolean hasArg = false;
        if (dancing != null) {
            trait.setDancing(dancing);
            Messaging.sendTr(sender, ((boolean)dancing) ? "citizens.commands.npc.piglin.dancing-set" : "citizens.commands.npc.piglin.dancing-unset", npc.getName());
            hasArg = true;
        }
        if (!hasArg) {
            throw new CommandUsageException();
        }
    }
}
