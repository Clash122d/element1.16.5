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
import org.bukkit.entity.Parrot;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("parrottrait")
public class ParrotTrait extends Trait
{
    @Persist
    private Parrot.Variant variant;
    
    public ParrotTrait() {
        super("parrottrait");
        this.variant = Parrot.Variant.BLUE;
    }
    
    public Parrot.Variant getVariant() {
        return this.variant;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Parrot) {
            final Parrot parrot = (Parrot)this.npc.getEntity();
            parrot.setVariant(this.variant);
        }
    }
    
    public void setVariant(final Parrot.Variant variant) {
        this.variant = variant;
    }
    
    @Command(aliases = { "npc" }, usage = "parrot (--variant variant)", desc = "Sets parrot modifiers", modifiers = { "parrot" }, min = 1, max = 1, permission = "citizens.npc.parrot")
    @Requirements(selected = true, ownership = true, types = { EntityType.PARROT })
    public static void parrot(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "variant" }) final Parrot.Variant variant) throws CommandException {
        final ParrotTrait trait = npc.getOrAddTrait(ParrotTrait.class);
        String output = "";
        if (args.hasValueFlag("variant")) {
            if (variant == null) {
                throw new CommandException("citizens.commands.npc.parrot.invalid-variant", new Object[] { Util.listValuesPretty((Enum<?>[])Parrot.Variant.values()) });
            }
            trait.setVariant(variant);
            output += Messaging.tr("citizens.commands.npc.parrot.variant-set", Util.prettyEnum((Enum<?>)variant));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
}
