// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.trait.HorseModifiers;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.trait.trait.MobType;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.Llama;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("llamatrait")
public class LlamaTrait extends Trait
{
    @Persist
    private Llama.Color color;
    @Persist
    private int strength;
    
    public LlamaTrait() {
        super("llamatrait");
        this.color = Llama.Color.BROWN;
        this.strength = 3;
    }
    
    public Llama.Color getColor() {
        return this.color;
    }
    
    public int getStrength() {
        return this.strength;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Llama) {
            final Llama llama = (Llama)this.npc.getEntity();
            llama.setColor(this.color);
            llama.setStrength(this.strength);
        }
    }
    
    public void setColor(final Llama.Color color) {
        this.color = color;
    }
    
    public void setStrength(final int strength) {
        this.strength = strength;
    }
    
    @Command(aliases = { "npc" }, usage = "llama (--color color) (--strength strength)", desc = "Sets llama modifiers", modifiers = { "llama" }, min = 1, max = 1, permission = "citizens.npc.llama")
    @Requirements(selected = true, ownership = true)
    public static void llama(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "color", "colour" }) final Llama.Color color, @Flag({ "strength" }) final Integer strength) throws CommandException {
        if (!npc.getOrAddTrait(MobType.class).getType().name().contains("LLAMA")) {
            throw new CommandException("citizens.commands.requirements.disallowed-mobtype");
        }
        final LlamaTrait trait = npc.getOrAddTrait(LlamaTrait.class);
        String output = "";
        if (args.hasAnyValueFlag("color", "colour")) {
            if (color == null) {
                final String valid = Util.listValuesPretty((Enum<?>[])Llama.Color.values());
                throw new CommandException("citizens.commands.npc.llama.invalid-color", new Object[] { valid });
            }
            trait.setColor(color);
            output += Messaging.tr("citizens.commands.npc.llama.color-set", Util.prettyEnum((Enum<?>)color));
        }
        if (strength != null) {
            trait.setStrength(Math.max(1, Math.min(5, strength)));
            output += Messaging.tr("citizens.commands.npc.llama.strength-set", trait.getStrength());
        }
        if (args.hasFlag('c')) {
            npc.getOrAddTrait(HorseModifiers.class).setCarryingChest(true);
            output = output + Messaging.tr("citizens.commands.npc.horse.chest-set", new Object[0]) + " ";
        }
        else if (args.hasFlag('b')) {
            npc.getOrAddTrait(HorseModifiers.class).setCarryingChest(false);
            output = output + Messaging.tr("citizens.commands.npc.horse.chest-unset", new Object[0]) + " ";
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output);
        }
    }
}
