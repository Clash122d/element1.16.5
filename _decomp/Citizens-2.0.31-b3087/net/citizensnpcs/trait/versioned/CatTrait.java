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
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Cat;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("cattrait")
public class CatTrait extends Trait
{
    @Persist
    private DyeColor collarColor;
    @Persist
    private boolean lying;
    @Persist
    private boolean sitting;
    @Persist
    private Cat.Type type;
    
    public CatTrait() {
        super("cattrait");
        this.collarColor = null;
        this.lying = false;
        this.sitting = false;
        this.type = Cat.Type.BLACK;
    }
    
    public boolean isLyingDown() {
        return this.lying;
    }
    
    @Override
    public void run() {
        if (!(this.npc.getEntity() instanceof Cat)) {
            return;
        }
        final Cat cat = (Cat)this.npc.getEntity();
        cat.setSitting(this.sitting);
        cat.setCatType(this.type);
        if (this.collarColor != null) {
            cat.setCollarColor(this.collarColor);
        }
        NMS.setLyingDown((Entity)cat, this.lying);
    }
    
    public void setCollarColor(final DyeColor color) {
        this.collarColor = color;
    }
    
    public void setLyingDown(final boolean lying) {
        this.lying = lying;
    }
    
    public void setSitting(final boolean sitting) {
        this.sitting = sitting;
    }
    
    public void setType(final Cat.Type type) {
        this.type = type;
    }
    
    public void setType(final Ocelot.Type type2) {
        switch (type2) {
            case WILD_OCELOT: {
                this.type = Cat.Type.CALICO;
                break;
            }
            case BLACK_CAT: {
                this.type = Cat.Type.BLACK;
                break;
            }
            case RED_CAT: {
                this.type = Cat.Type.RED;
                break;
            }
            case SIAMESE_CAT: {
                this.type = Cat.Type.SIAMESE;
                break;
            }
        }
    }
    
    @Command(aliases = { "npc" }, usage = "cat (-s/-n/-l) --type type --ccolor collar color", desc = "Sets cat modifiers", modifiers = { "cat" }, min = 1, max = 1, flags = "snl", permission = "citizens.npc.cat")
    @Requirements(selected = true, ownership = true, types = { EntityType.CAT })
    public static void cat(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "ccolor" }) final DyeColor ccolor, @Flag({ "type" }) final Cat.Type type) throws CommandException {
        final CatTrait trait = npc.getOrAddTrait(CatTrait.class);
        String output = "";
        if (args.hasValueFlag("type")) {
            if (type == null) {
                throw new CommandUsageException("citizens.commands.npc.cat.invalid-type", Util.listValuesPretty((Enum<?>[])Cat.Type.values()));
            }
            trait.setType(type);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.cat.type-set", args.getFlag("type"));
        }
        if (args.hasValueFlag("ccolor")) {
            if (ccolor == null) {
                throw new CommandUsageException("citizens.commands.npc.cat.invalid-collar-color", Util.listValuesPretty((Enum<?>[])DyeColor.values()));
            }
            trait.setCollarColor(ccolor);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.cat.collar-color-set", args.getFlag("ccolor"));
        }
        if (args.hasFlag('s')) {
            trait.setSitting(true);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.cat.sitting-start", npc.getName());
        }
        else if (args.hasFlag('n')) {
            trait.setSitting(false);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.cat.sitting-stop", npc.getName());
        }
        if (args.hasFlag('l')) {
            trait.setLyingDown(!trait.isLyingDown());
            output = output + ' ' + Messaging.tr(trait.isLyingDown() ? "citizens.commands.npc.cat.lying-start" : "citizens.commands.npc.cat.lying-stop", npc.getName());
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
