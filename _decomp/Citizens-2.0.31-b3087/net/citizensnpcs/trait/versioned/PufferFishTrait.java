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
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("pufferfishtrait")
public class PufferFishTrait extends Trait
{
    @Persist
    private int puffState;
    
    public PufferFishTrait() {
        super("pufferfishtrait");
        this.puffState = 0;
    }
    
    public int getPuffState() {
        return this.puffState;
    }
    
    public void setPuffState(final int state) {
        this.puffState = state;
    }
    
    @Command(aliases = { "npc" }, usage = "pufferfish (--state state)", desc = "Sets pufferfish modifiers", modifiers = { "pufferfish" }, min = 1, max = 1, permission = "citizens.npc.pufferfish")
    @Requirements(selected = true, ownership = true, types = { EntityType.PUFFERFISH })
    public static void pufferfish(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "state" }) Integer state) throws CommandException {
        final PufferFishTrait trait = npc.getOrAddTrait(PufferFishTrait.class);
        String output = "";
        if (state != null) {
            state = Math.min(Math.max(state, 0), 3);
            trait.setPuffState(state);
            output += Messaging.tr("citizens.commands.npc.pufferfish.state-set", state);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
}
