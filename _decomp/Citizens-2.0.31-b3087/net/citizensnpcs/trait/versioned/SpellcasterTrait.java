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
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.Spellcaster;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("spellcastertrait")
public class SpellcasterTrait extends Trait
{
    @Persist
    private Spellcaster.Spell spell;
    
    public SpellcasterTrait() {
        super("spellcastertrait");
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !(this.npc.getEntity() instanceof Spellcaster)) {
            return;
        }
        if (this.spell != null) {
            ((Spellcaster)this.npc.getEntity()).setSpell(this.spell);
        }
    }
    
    public void setSpell(final Spellcaster.Spell spell) {
        this.spell = spell;
    }
    
    @Command(aliases = { "npc" }, usage = "spellcaster (--spell spell)", desc = "Sets spellcaster modifiers", modifiers = { "spellcaster" }, min = 1, max = 1, flags = "d", permission = "citizens.npc.spellcaster")
    @Requirements(selected = true, ownership = true, types = { EntityType.EVOKER, EntityType.ILLUSIONER })
    public static void Spellcaster(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "spell" }) final Spellcaster.Spell spell) throws CommandException {
        final SpellcasterTrait trait = npc.getOrAddTrait(SpellcasterTrait.class);
        String output = "";
        if (spell != null) {
            trait.setSpell(spell);
            output += Messaging.tr("citizens.commands.npc.spellcaster.spell-set", spell);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
