// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Phantom;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("phantomtrait")
public class PhantomTrait extends Trait
{
    @Persist
    private int size;
    
    public PhantomTrait() {
        super("phantomtrait");
        this.size = 1;
    }
    
    public int getSize() {
        return this.size;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Phantom) {
            final Phantom phantom = (Phantom)this.npc.getEntity();
            phantom.setSize(this.size);
        }
    }
    
    public void setSize(final int size) {
        this.size = size;
    }
    
    @Command(aliases = { "npc" }, usage = "phantom (--size size)", desc = "Sets phantom modifiers", modifiers = { "phantom" }, min = 1, max = 1, permission = "citizens.npc.phantom")
    @Requirements(selected = true, ownership = true, types = { EntityType.PHANTOM })
    public static void phantom(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "size" }) final Integer size) throws CommandException {
        final PhantomTrait trait = npc.getOrAddTrait(PhantomTrait.class);
        String output = "";
        if (size != null) {
            if (size <= 0) {
                throw new CommandUsageException();
            }
            trait.setSize(size);
            output += Messaging.tr("citizens.commands.npc.phantom.phantom-set", size);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
            return;
        }
        throw new CommandUsageException();
    }
}
