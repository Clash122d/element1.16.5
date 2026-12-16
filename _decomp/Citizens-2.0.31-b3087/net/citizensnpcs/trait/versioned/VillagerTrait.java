// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.trait.VillagerProfession;
import com.google.common.base.Joiner;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Villager;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("villagertrait")
public class VillagerTrait extends Trait
{
    @Persist
    private int level;
    @Persist
    private Villager.Type type;
    
    public VillagerTrait() {
        super("villagertrait");
        this.level = 1;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public Villager.Type getType() {
        return this.type;
    }
    
    @Override
    public void run() {
        if (!(this.npc.getEntity() instanceof Villager)) {
            return;
        }
        if (this.type != null) {
            ((Villager)this.npc.getEntity()).setVillagerType(this.type);
        }
        this.level = Math.min(5, Math.max(1, this.level));
        ((Villager)this.npc.getEntity()).setVillagerLevel(this.level);
    }
    
    public void setLevel(final int level) {
        this.level = level;
    }
    
    public void setType(final Villager.Type type) {
        this.type = type;
    }
    
    @Command(aliases = { "npc" }, usage = "villager (--level level) (--type type) (--profession profession) -s(hake head)", desc = "Sets villager modifiers", modifiers = { "villager" }, min = 1, max = 1, flags = "s", permission = "citizens.npc.villager")
    @Requirements(selected = true, ownership = true, types = { EntityType.VILLAGER })
    public static void villager(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "profession" }) final Villager.Profession profession, @Flag({ "type" }) final Villager.Type type, @Flag({ "level" }) final Integer level) throws CommandException {
        final VillagerTrait trait = npc.getOrAddTrait(VillagerTrait.class);
        String output = "";
        if (level != null) {
            if (level < 0) {
                throw new CommandUsageException();
            }
            trait.setLevel(level);
            output = output + " " + Messaging.tr("citizens.commands.npc.villager.level-set", level);
        }
        if (args.hasValueFlag("type")) {
            if (type == null) {
                throw new CommandException("citizens.commands.npc.villager.invalid-type", new Object[] { Util.listValuesPretty((Enum<?>[])Villager.Type.values()) });
            }
            trait.setType(type);
            output = output + " " + Messaging.tr("citizens.commands.npc.villager.type-set", args.getFlag("type"));
        }
        if (args.hasValueFlag("profession")) {
            if (profession == null) {
                throw new CommandException("citizens.commands.npc.profession.invalid-profession", new Object[] { args.getFlag("profession"), Joiner.on(',').join((Object[])Villager.Profession.values()) });
            }
            npc.getOrAddTrait(VillagerProfession.class).setProfession(profession);
            output = output + " " + Messaging.tr("citizens.commands.npc.profession.set", npc.getName(), args.getFlag("profession"));
        }
        if (args.hasFlag('s')) {
            ((Villager)npc.getEntity()).shakeHead();
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
