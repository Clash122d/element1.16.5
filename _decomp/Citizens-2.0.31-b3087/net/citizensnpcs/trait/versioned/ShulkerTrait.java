// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Shulker;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("shulkertrait")
public class ShulkerTrait extends Trait
{
    @Persist("color")
    private DyeColor color;
    private int lastPeekSet;
    @Persist("peek")
    private int peek;
    
    public ShulkerTrait() {
        super("shulkertrait");
        this.color = DyeColor.PURPLE;
        this.lastPeekSet = 0;
        this.peek = 0;
    }
    
    public DyeColor getColor() {
        return this.color;
    }
    
    public int getPeek() {
        return this.peek;
    }
    
    @Override
    public void onSpawn() {
        this.setPeek(this.peek);
    }
    
    @Override
    public void run() {
        if (this.color == null) {
            this.color = DyeColor.PURPLE;
        }
        if (this.npc.getEntity() instanceof Shulker) {
            if (this.peek != this.lastPeekSet) {
                NMS.setPeekShulker(this.npc.getEntity(), this.peek);
                this.lastPeekSet = this.peek;
            }
            ((Shulker)this.npc.getEntity()).setColor(this.color);
        }
    }
    
    public void setColor(final DyeColor color) {
        this.color = color;
    }
    
    public void setPeek(final int peek) {
        this.peek = peek;
        this.lastPeekSet = -1;
    }
    
    @Command(aliases = { "npc" }, usage = "shulker (--peek [peek] --color [color])", desc = "Sets shulker modifiers.", modifiers = { "shulker" }, min = 1, max = 1, permission = "citizens.npc.shulker")
    @Requirements(selected = true, ownership = true, types = { EntityType.SHULKER })
    public static void shulker(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "peek" }) final Integer peek, @Flag({ "color" }) final DyeColor color) throws CommandException {
        final ShulkerTrait trait = npc.getOrAddTrait(ShulkerTrait.class);
        boolean hasArg = false;
        if (peek != null) {
            trait.setPeek((byte)(int)peek);
            Messaging.sendTr(sender, "citizens.commands.npc.shulker.peek-set", npc.getName(), peek);
            hasArg = true;
        }
        if (args.hasValueFlag("color")) {
            if (color == null) {
                Messaging.sendErrorTr(sender, "citizens.commands.npc.shulker.invalid-color", Util.listValuesPretty((Enum<?>[])DyeColor.values()));
                return;
            }
            trait.setColor(color);
            Messaging.sendTr(sender, "citizens.commands.npc.shulker.color-set", npc.getName(), Util.prettyEnum((Enum<?>)color));
            hasArg = true;
        }
        if (!hasArg) {
            throw new CommandUsageException();
        }
    }
}
