// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Bee;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("beetrait")
public class BeeTrait extends Trait
{
    @Persist
    private int anger;
    @Persist
    private boolean nectar;
    @Persist
    private boolean stung;
    
    public BeeTrait() {
        super("beetrait");
        this.nectar = false;
        this.stung = false;
    }
    
    public boolean hasNectar() {
        return this.nectar;
    }
    
    public boolean hasStung() {
        return this.stung;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Bee) {
            final Bee bee = (Bee)this.npc.getEntity();
            bee.setHasStung(this.stung);
            bee.setAnger(this.anger);
            bee.setHasNectar(this.nectar);
        }
    }
    
    public void setAnger(final int anger) {
        this.anger = anger;
    }
    
    public void setNectar(final boolean nectar) {
        this.nectar = nectar;
    }
    
    public void setStung(final boolean stung) {
        this.stung = stung;
    }
    
    @Command(aliases = { "npc" }, usage = "bee (-s/-n) --anger anger", desc = "Sets bee modifiers", modifiers = { "bee" }, min = 1, max = 1, flags = "sn", permission = "citizens.npc.bee")
    @Requirements(selected = true, ownership = true, types = { EntityType.BEE })
    public static void bee(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "anger" }) final Integer anger) throws CommandException {
        final BeeTrait trait = npc.getOrAddTrait(BeeTrait.class);
        String output = "";
        if (anger != null) {
            if (anger < 0) {
                throw new CommandException("citizens.commands.npc.bee.invalid-anger");
            }
            trait.setAnger(anger);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.bee.anger-set", args.getFlag("anger"));
        }
        if (args.hasFlag('s')) {
            trait.setStung(!trait.hasStung());
            output = output + ' ' + (trait.hasStung() ? Messaging.tr("citizens.commands.npc.bee.bee-stung", npc.getName()) : Messaging.tr("citizens.commands.npc.bee.not-stung", npc.getName()));
        }
        if (args.hasFlag('n')) {
            trait.setNectar(!trait.hasNectar());
            output = output + ' ' + (trait.hasNectar() ? Messaging.tr("citizens.commands.npc.bee.has-nectar", npc.getName()) : Messaging.tr("citizens.commands.npc.bee.no-nectar", npc.getName()));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
