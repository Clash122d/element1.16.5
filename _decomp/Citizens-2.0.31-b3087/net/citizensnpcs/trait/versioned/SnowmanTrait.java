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
import org.bukkit.entity.Snowman;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("snowmantrait")
public class SnowmanTrait extends Trait
{
    @Persist("derp")
    private boolean derp;
    
    public SnowmanTrait() {
        super("snowmantrait");
    }
    
    public boolean isDerp() {
        return this.derp;
    }
    
    @Override
    public void run() {
        if (this.npc.getEntity() instanceof Snowman) {
            ((Snowman)this.npc.getEntity()).setDerp(this.derp);
        }
    }
    
    public void setDerp(final boolean derp) {
        this.derp = derp;
    }
    
    public boolean toggleDerp() {
        return this.derp = !this.derp;
    }
    
    @Command(aliases = { "npc" }, usage = "snowman (-d[erp])", desc = "Sets snowman modifiers.", modifiers = { "snowman" }, min = 1, max = 1, flags = "d", permission = "citizens.npc.snowman")
    @Requirements(selected = true, ownership = true, types = { EntityType.SNOWMAN })
    public static void snowman(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final SnowmanTrait trait = npc.getOrAddTrait(SnowmanTrait.class);
        boolean hasArg = false;
        if (args.hasFlag('d')) {
            final boolean isDerp = trait.toggleDerp();
            Messaging.sendTr(sender, isDerp ? "citizens.commands.npc.snowman.derp-set" : "citizens.commands.npc.snowman.derp-stopped", npc.getName());
            hasArg = true;
        }
        if (!hasArg) {
            throw new CommandUsageException();
        }
    }
}
