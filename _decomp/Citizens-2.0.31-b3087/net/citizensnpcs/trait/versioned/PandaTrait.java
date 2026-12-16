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
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Panda;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("pandatrait")
public class PandaTrait extends Trait
{
    @Persist
    private boolean eating;
    @Persist
    private Panda.Gene hiddenGene;
    @Persist
    private Panda.Gene mainGene;
    @Persist
    private boolean rolling;
    @Persist
    private boolean sitting;
    @Persist
    private boolean sneezing;
    private static boolean SUPPORT_ROLLING_SNEEZING;
    
    public PandaTrait() {
        super("pandatrait");
        this.mainGene = Panda.Gene.NORMAL;
    }
    
    public Panda.Gene getHiddenGene() {
        return this.hiddenGene;
    }
    
    public Panda.Gene getMainGene() {
        return this.mainGene;
    }
    
    public boolean isEating() {
        return this.eating;
    }
    
    public boolean isRolling() {
        return this.rolling;
    }
    
    public boolean isSitting() {
        return this.sitting;
    }
    
    public boolean isSneezing() {
        return this.sneezing;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Panda) {
            final Panda panda = (Panda)this.npc.getEntity();
            panda.setMainGene(this.mainGene);
            NMS.setPandaSitting(this.npc.getEntity(), this.sitting);
            if (PandaTrait.SUPPORT_ROLLING_SNEEZING) {
                try {
                    panda.setRolling(this.rolling);
                    panda.setSneezing(this.sneezing);
                    panda.setEating(this.eating);
                }
                catch (final Throwable t) {
                    PandaTrait.SUPPORT_ROLLING_SNEEZING = false;
                }
            }
            if (this.hiddenGene != null) {
                panda.setHiddenGene(this.hiddenGene);
            }
        }
    }
    
    public void setEating(final boolean eating) {
        this.eating = eating;
    }
    
    public void setHiddenGene(final Panda.Gene gene) {
        this.hiddenGene = gene;
    }
    
    public void setMainGene(final Panda.Gene gene) {
        this.mainGene = gene;
    }
    
    public void setRolling(final boolean rolling) {
        this.rolling = rolling;
    }
    
    public void setSitting(final boolean sitting) {
        this.sitting = sitting;
    }
    
    public void setSneezing(final boolean sneezing) {
        this.sneezing = sneezing;
    }
    
    public boolean toggleEating() {
        return this.eating = !this.eating;
    }
    
    public boolean toggleRolling() {
        return this.rolling = !this.rolling;
    }
    
    public boolean toggleSitting() {
        return this.sitting = !this.sitting;
    }
    
    public boolean toggleSneezing() {
        return this.sneezing = !this.sneezing;
    }
    
    @Command(aliases = { "npc" }, usage = "panda --gene (main gene) --hiddengene (hidden gene) -e(ating) -s(itting) -n (sneezing) -r(olling)", desc = "Sets panda modifiers", modifiers = { "panda" }, flags = "srne", min = 1, max = 1, permission = "citizens.npc.panda")
    @Requirements(selected = true, ownership = true, types = { EntityType.PANDA })
    public static void panda(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "gene" }) final Panda.Gene gene, @Flag({ "hiddengene" }) final Panda.Gene hiddengene) throws CommandException {
        final PandaTrait trait = npc.getOrAddTrait(PandaTrait.class);
        String output = "";
        if (args.hasValueFlag("gene")) {
            if (gene == null) {
                throw new CommandUsageException("citizens.commands.npc.panda.invalid-gene", Util.listValuesPretty((Enum<?>[])Panda.Gene.values()));
            }
            trait.setMainGene(gene);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.panda.main-gene-set", args.getFlag("gene"));
        }
        if (args.hasValueFlag("hiddengene")) {
            if (hiddengene == null) {
                throw new CommandUsageException("citizens.commands.npc.panda.invalid-gene", Util.listValuesPretty((Enum<?>[])Panda.Gene.values()));
            }
            trait.setHiddenGene(hiddengene);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.panda.hidden-gene-set", hiddengene);
        }
        if (args.hasFlag('e')) {
            final boolean isEating = trait.toggleEating();
            output = output + ' ' + Messaging.tr(isEating ? "citizens.commands.npc.panda.eating-set" : "citizens.commands.npc.panda.eating-unset", npc.getName());
        }
        if (args.hasFlag('s')) {
            final boolean isSitting = trait.toggleSitting();
            output = output + ' ' + Messaging.tr(isSitting ? "citizens.commands.npc.panda.sitting" : "citizens.commands.npc.panda.stopped-sitting", npc.getName());
        }
        if (args.hasFlag('r')) {
            final boolean isRolling = trait.toggleRolling();
            output = output + ' ' + Messaging.tr(isRolling ? "citizens.commands.npc.panda.rolling" : "citizens.commands.npc.panda.rolling-stopped", npc.getName());
        }
        if (args.hasFlag('n')) {
            final boolean isSneezing = trait.toggleSneezing();
            output = output + ' ' + Messaging.tr(isSneezing ? "citizens.commands.npc.panda.sneezing" : "citizens.commands.npc.panda.sneezing-stopped", npc.getName());
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
    
    static {
        PandaTrait.SUPPORT_ROLLING_SNEEZING = true;
    }
}
