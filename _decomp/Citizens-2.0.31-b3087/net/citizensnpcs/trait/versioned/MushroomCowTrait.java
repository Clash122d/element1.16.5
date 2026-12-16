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
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.MushroomCow;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("mushroomcowtrait")
public class MushroomCowTrait extends Trait
{
    @Persist("variant")
    private MushroomCow.Variant variant;
    
    public MushroomCowTrait() {
        super("mushroomcowtrait");
    }
    
    public MushroomCow.Variant getVariant() {
        return this.variant;
    }
    
    @Override
    public void onSpawn() {
        this.setVariant(this.variant);
    }
    
    @Override
    public void run() {
        if (this.variant != null && this.npc.getEntity() instanceof MushroomCow) {
            ((MushroomCow)this.npc.getEntity()).setVariant(this.variant);
        }
    }
    
    public void setVariant(final MushroomCow.Variant variant) {
        this.variant = variant;
    }
    
    @Command(aliases = { "npc" }, usage = "mcow (--variant [variant])", desc = "Sets mushroom cow modifiers.", modifiers = { "mcow", "mushroomcow" }, min = 1, max = 1, permission = "citizens.npc.mushroomcow")
    @Requirements(selected = true, ownership = true, types = { EntityType.MUSHROOM_COW })
    public static void mushroomcow(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "variant" }) final MushroomCow.Variant variant) throws CommandException {
        final MushroomCowTrait trait = npc.getOrAddTrait(MushroomCowTrait.class);
        boolean hasArg = false;
        if (args.hasValueFlag("variant")) {
            if (variant == null) {
                Messaging.sendErrorTr(sender, "citizens.commands.npc.mushroomcow.invalid-variant", Util.listValuesPretty((Enum<?>[])MushroomCow.Variant.values()));
                return;
            }
            trait.setVariant(variant);
            Messaging.sendTr(sender, "citizens.commands.npc.mushroomcow.variant-set", npc.getName(), variant);
            hasArg = true;
        }
        if (!hasArg) {
            throw new CommandUsageException();
        }
    }
}
