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
import org.bukkit.entity.Sniffer;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("sniffertrait")
public class SnifferTrait extends Trait
{
    @Persist
    private SnifferState state;
    
    public SnifferTrait() {
        super("sniffertrait");
        this.state = null;
    }
    
    public SnifferState getState() {
        return this.state;
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !(this.npc.getEntity() instanceof Sniffer)) {
            return;
        }
        NMS.setSnifferState(this.npc.getEntity(), this.state);
    }
    
    public void setState(final SnifferState state) {
        this.state = state;
    }
    
    @Command(aliases = { "npc" }, usage = "sniffer (--state [state])", desc = "Sets sniffer modifiers", modifiers = { "sniffer" }, min = 1, max = 1, permission = "citizens.npc.sniffer")
    @Requirements(selected = true, ownership = true, types = { EntityType.SNIFFER })
    public static void sniffer(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "state" }) final SnifferState state) throws CommandException {
        final SnifferTrait trait = npc.getOrAddTrait(SnifferTrait.class);
        String output = "";
        if (state != null) {
            trait.setState(state);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.sniffer.state-set", npc.getName(), state);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
    
    public enum SnifferState
    {
        DIGGING, 
        FEELING_HAPPY, 
        IDLING, 
        RISING, 
        SCENTING, 
        SEARCHING, 
        SNIFFING;
    }
}
