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
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Allay;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("allaytrait")
public class AllayTrait extends Trait
{
    @Persist
    private boolean dancing;
    
    public AllayTrait() {
        super("allaytrait");
        this.dancing = false;
    }
    
    public boolean isDancing() {
        return this.dancing;
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !(this.npc.getEntity() instanceof Allay)) {
            return;
        }
        NMS.setAllayDancing(this.npc.getEntity(), this.dancing);
    }
    
    public void setDancing(final boolean dance) {
        this.dancing = dance;
    }
    
    @Command(aliases = { "npc" }, usage = "allay (-d(ancing))", desc = "Sets allay modifiers", modifiers = { "allay" }, min = 1, max = 1, flags = "d", permission = "citizens.npc.allay")
    @Requirements(selected = true, ownership = true, types = { EntityType.ALLAY })
    public static void allay(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final AllayTrait trait = npc.getOrAddTrait(AllayTrait.class);
        String output = "";
        if (args.hasFlag('d')) {
            trait.setDancing(!trait.isDancing());
            output = output + ' ' + (trait.isDancing() ? Messaging.tr("citizens.commands.npc.allay.dancing-set", npc.getName()) : Messaging.tr("citizens.commands.npc.allay.dancing-unset", npc.getName()));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
