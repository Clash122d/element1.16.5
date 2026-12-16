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
import org.bukkit.entity.PolarBear;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("polarbeartrait")
public class PolarBearTrait extends Trait
{
    @Persist
    private boolean rearing;
    
    public PolarBearTrait() {
        super("polarbeartrait");
    }
    
    public boolean isRearing() {
        return this.rearing;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof PolarBear) {
            NMS.setPolarBearRearing(this.npc.getEntity(), this.rearing);
        }
    }
    
    public void setRearing(final boolean rearing) {
        this.rearing = rearing;
    }
    
    @Command(aliases = { "npc" }, usage = "polarbear (-r)", desc = "Sets polarbear modifiers.", modifiers = { "polarbear" }, min = 1, max = 1, flags = "r", permission = "citizens.npc.polarbear")
    @Requirements(selected = true, ownership = true, types = { EntityType.POLAR_BEAR })
    public static void polarbear(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final PolarBearTrait trait = npc.getOrAddTrait(PolarBearTrait.class);
        String output = "";
        if (args.hasFlag('r')) {
            trait.setRearing(!trait.isRearing());
            output += Messaging.tr(trait.isRearing() ? "citizens.commands.npc.polarbear.rearing-set" : "citizens.commands.npc.polarbear.rearing-unset", npc.getName());
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
            return;
        }
        throw new CommandUsageException();
    }
}
