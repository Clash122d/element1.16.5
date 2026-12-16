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
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Axolotl;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("axolotltrait")
public class AxolotlTrait extends Trait
{
    @Persist
    private boolean playingDead;
    @Persist
    private Axolotl.Variant variant;
    
    public AxolotlTrait() {
        super("axolotltrait");
        this.playingDead = false;
        this.variant = null;
    }
    
    public Axolotl.Variant getVariant() {
        return this.variant;
    }
    
    public boolean isPlayingDead() {
        return this.playingDead;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Axolotl) {
            final Axolotl axolotl = (Axolotl)this.npc.getEntity();
            if (this.variant != null) {
                axolotl.setVariant(this.variant);
            }
            axolotl.setPlayingDead(this.playingDead);
        }
    }
    
    public void setPlayingDead(final boolean playingDead) {
        this.playingDead = playingDead;
    }
    
    public void setVariant(final Axolotl.Variant variant) {
        this.variant = variant;
    }
    
    @Command(aliases = { "npc" }, usage = "axolotl (-d) (--variant variant)", desc = "Sets axolotl modifiers", modifiers = { "axolotl" }, min = 1, max = 1, flags = "d", permission = "citizens.npc.axolotl")
    @Requirements(selected = true, ownership = true, types = { EntityType.AXOLOTL })
    public static void axolotl(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "variant" }) final Axolotl.Variant variant) throws CommandException {
        final AxolotlTrait trait = npc.getOrAddTrait(AxolotlTrait.class);
        String output = "";
        if (args.hasValueFlag("variant")) {
            if (variant == null) {
                throw new CommandException("citizens.commands.npc.axolotl.invalid-variant", new Object[] { Util.listValuesPretty((Enum<?>[])Axolotl.Variant.values()) });
            }
            trait.setVariant(variant);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.axolotl.variant-set", args.getFlag("variant"));
        }
        if (args.hasFlag('d')) {
            trait.setPlayingDead(!trait.isPlayingDead());
            output = output + ' ' + (trait.isPlayingDead() ? Messaging.tr("citizens.commands.npc.axolotl.playing-dead", npc.getName()) : Messaging.tr("citizens.commands.npc.axolotl.playing-dead-stopped", npc.getName()));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
