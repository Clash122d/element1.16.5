// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.Frog;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("frogtrait")
public class FrogTrait extends Trait
{
    @Persist
    private Frog.Variant variant;
    
    public FrogTrait() {
        super("frogtrait");
    }
    
    public Frog.Variant getVariant() {
        return this.variant;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Frog && this.variant != null) {
            final Frog frog = (Frog)this.npc.getEntity();
            frog.setVariant(this.variant);
        }
    }
    
    public void setVariant(final Frog.Variant variant) {
        this.variant = variant;
    }
    
    @Command(aliases = { "npc" }, usage = "frog (--variant variant)", desc = "Sets frog modifiers", modifiers = { "frog" }, min = 1, max = 1, permission = "citizens.npc.frog")
    @Requirements(selected = true, ownership = true, types = { EntityType.FROG })
    public static void frog(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "variant" }) final Frog.Variant variant) throws CommandException {
        final FrogTrait trait = npc.getOrAddTrait(FrogTrait.class);
        String output = "";
        if (args.hasValueFlag("variant")) {
            if (variant == null) {
                throw new CommandException("citizens.commands.npc.frog.invalid-variant", new Object[] { Util.listValuesPretty((Enum<?>[])Frog.Variant.values()) });
            }
            trait.setVariant(variant);
            output += Messaging.tr("citizens.commands.npc.frog.variant-set", Util.prettyEnum((Enum<?>)variant));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
}
