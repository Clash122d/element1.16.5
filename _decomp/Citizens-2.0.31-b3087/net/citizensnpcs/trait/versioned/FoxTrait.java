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
import org.bukkit.entity.Fox;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("foxtrait")
public class FoxTrait extends Trait
{
    @Persist
    private boolean crouching;
    @Persist
    private boolean sitting;
    @Persist
    private boolean sleeping;
    @Persist
    private Fox.Type type;
    
    public FoxTrait() {
        super("foxtrait");
        this.crouching = false;
        this.sitting = false;
        this.sleeping = false;
        this.type = Fox.Type.RED;
    }
    
    public Fox.Type getType() {
        return this.type;
    }
    
    public boolean isCrouching() {
        return this.crouching;
    }
    
    public boolean isSitting() {
        return this.sitting;
    }
    
    public boolean isSleeping() {
        return this.sleeping;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Fox) {
            final Fox fox = (Fox)this.npc.getEntity();
            fox.setSitting(this.sitting);
            fox.setCrouching(this.crouching);
            fox.setSleeping(this.sleeping);
            fox.setFoxType(this.type);
        }
    }
    
    public void setCrouching(final boolean crouching) {
        this.crouching = crouching;
    }
    
    public void setSitting(final boolean sitting) {
        this.sitting = sitting;
    }
    
    public void setSleeping(final boolean sleeping) {
        this.sleeping = sleeping;
    }
    
    public void setType(final Fox.Type type) {
        this.type = type;
    }
    
    @Command(aliases = { "npc" }, usage = "fox --type type --sleeping [true|false] --sitting [true|false] --crouching [true|false]", desc = "Sets fox modifiers", modifiers = { "fox" }, min = 1, max = 1, permission = "citizens.npc.fox")
    @Requirements(selected = true, ownership = true, types = { EntityType.FOX })
    public static void fox(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "sleeping" }) final Boolean sleeping, @Flag({ "sitting" }) final Boolean sitting, @Flag({ "crouching" }) final Boolean crouching, @Flag(value = { "type" }, completions = { "RED", "SNOW" }) final String rawtype) throws CommandException {
        final FoxTrait trait = npc.getOrAddTrait(FoxTrait.class);
        String output = "";
        if (rawtype != null) {
            final Fox.Type type = Util.matchEnum(Fox.Type.values(), args.getFlag("type"));
            if (type == null) {
                throw new CommandUsageException(Messaging.tr("citizens.commands.npc.fox.invalid-fox-type", Util.listValuesPretty((Enum<?>[])Fox.Type.values())), (String)null);
            }
            trait.setType(type);
            output = output + ' ' + Messaging.tr("citizens.commands.npc.fox.fox-type-set", args.getFlag("type"), npc.getName());
        }
        if (sleeping != null) {
            trait.setSleeping(sleeping);
            output = output + ' ' + Messaging.tr(((boolean)sleeping) ? "citizens.commands.npc.fox.sleeping-set" : "citizens.commands.npc.fox.sleeping-unset", npc.getName());
        }
        if (sitting != null) {
            trait.setSitting(sitting);
            output = output + ' ' + Messaging.tr(((boolean)sitting) ? "citizens.commands.npc.fox.sitting-set" : "citizens.commands.npc.fox.sitting-unset", npc.getName());
        }
        if (crouching != null) {
            trait.setCrouching(crouching);
            output = output + ' ' + Messaging.tr(((boolean)crouching) ? "citizens.commands.npc.fox.crouching-set" : "citizens.commands.npc.fox.crouching-unset", npc.getName());
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
