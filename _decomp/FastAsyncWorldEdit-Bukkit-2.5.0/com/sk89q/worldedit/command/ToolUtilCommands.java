// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.fastasyncworldedit.core.extent.ResettableExtent;
import java.util.Locale;
import com.fastasyncworldedit.core.command.tool.scroll.Scroll;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.command.tool.TargetMode;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.platform.CommandEvent;
import java.util.Collection;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.command.tool.Tool;
import java.util.List;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.fastasyncworldedit.core.command.tool.brush.BrushSettings;
import com.google.common.collect.Iterables;
import com.sk89q.worldedit.internal.command.CommandArgParser;
import com.sk89q.worldedit.internal.util.Substring;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.command.argument.Arguments;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class ToolUtilCommands
{
    private final WorldEdit we;
    
    public ToolUtilCommands(final WorldEdit we) {
        this.we = we;
    }
    
    @Command(name = "mask", aliases = { "/mask" }, desc = "Set the brush destination mask")
    @CommandPermissions({ "worldedit.brush.options.mask", "worldedit.mask.brush" })
    public void mask(final Player player, final LocalSession session, @Switch(name = 'h', desc = "Whether the offhand should be considered or not") final boolean offHand, @Arg(desc = "The destination mask", def = { "" }) final Mask maskOpt, final Arguments arguments) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        if (maskOpt == null) {
            player.print(Caption.of("worldedit.tool.mask.disabled", new Object[0]));
            tool.setMask(null);
        }
        else {
            final BrushSettings settings = offHand ? tool.getOffHand() : tool.getContext();
            final String lastArg = ((Substring)Iterables.getLast((Iterable)CommandArgParser.spaceSplit(arguments.get()))).getSubstring();
            settings.addSetting(BrushSettings.SettingType.MASK, lastArg);
            settings.setMask(maskOpt);
            tool.update();
            player.print(Caption.of("worldedit.tool.mask.set", new Object[0]));
        }
    }
    
    @Command(name = "material", aliases = { "mat", "/material", "pattern" }, desc = "Set the brush material")
    @CommandPermissions({ "worldedit.brush.options.material" })
    public void material(final Player player, final LocalSession session, @Arg(desc = "The pattern of blocks to use") final Pattern pattern, @Switch(name = 'h', desc = "Whether the offhand should be considered or not") final boolean offHand, final Arguments arguments) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        if (pattern == null) {
            tool.setFill(null);
        }
        else {
            final BrushSettings settings = offHand ? tool.getOffHand() : tool.getContext();
            settings.setFill(pattern);
            final String lastArg = ((Substring)Iterables.getLast((Iterable)CommandArgParser.spaceSplit(arguments.get()))).getSubstring();
            settings.addSetting(BrushSettings.SettingType.FILL, lastArg);
            tool.update();
        }
        player.print(Caption.of("worldedit.tool.material.set", new Object[0]));
    }
    
    @Command(name = "range", aliases = { "/range" }, desc = "Set the brush range")
    @CommandPermissions({ "worldedit.brush.options.range" })
    public void range(final Player player, final LocalSession session, @Arg(desc = "The range of the brush") final int range) throws WorldEditException {
        session.getBrushTool(player.getItemInHand(HandSide.MAIN_HAND).getType()).setRange(range);
        player.print(Caption.of("worldedit.tool.range.set", new Object[0]));
    }
    
    @Command(name = "size", desc = "Set the brush size")
    @CommandPermissions({ "worldedit.brush.options.size" })
    public void size(final Player player, final LocalSession session, @Arg(desc = "The size of the brush") final int size) throws WorldEditException {
        this.we.checkMaxBrushRadius(size);
        session.getBrushTool(player.getItemInHand(HandSide.MAIN_HAND).getType()).setSize(size);
        player.print(Caption.of("worldedit.tool.size.set", new Object[0]));
    }
    
    @Command(name = "tracemask", aliases = { "tarmask", "tm", "targetmask" }, desc = "Set the mask used to stop tool traces")
    @CommandPermissions({ "worldedit.brush.options.tracemask" })
    public void traceMask(final Player player, final LocalSession session, @Arg(desc = "The trace mask to set", def = { "" }) final Mask maskOpt) throws WorldEditException {
        session.getBrushTool(player, false).setTraceMask(maskOpt);
        if (maskOpt == null) {
            player.print(Caption.of("worldedit.tool.tracemask.disabled", new Object[0]));
        }
        else {
            player.print(Caption.of("worldedit.tool.tracemask.set", new Object[0]));
        }
    }
    
    @Command(name = "/", aliases = { "," }, desc = "Toggle the super pickaxe function")
    @CommandPermissions({ "worldedit.superpickaxe" })
    public void togglePickaxe(final Player player, final LocalSession session, @Arg(desc = "The new super pickaxe state", def = { "" }) final Boolean superPickaxe) {
        final boolean hasSuperPickAxe = session.hasSuperPickAxe();
        if (superPickaxe != null && superPickaxe == hasSuperPickAxe) {
            player.print(Caption.of(((boolean)superPickaxe) ? "worldedit.tool.superpickaxe.enabled.already" : "worldedit.tool.superpickaxe.disabled.already", new Object[0]));
            return;
        }
        if (hasSuperPickAxe) {
            session.disableSuperPickAxe();
            player.print(Caption.of("worldedit.tool.superpickaxe.disabled", new Object[0]));
        }
        else {
            session.enableSuperPickAxe();
            player.print(Caption.of("worldedit.tool.superpickaxe.enabled", new Object[0]));
        }
    }
    
    @Command(name = "primary", aliases = { "/primary" }, desc = "Set the right click brush", descFooter = "Set the right click brush")
    @CommandPermissions({ "worldedit.brush.primary" })
    public void primary(final Player player, final LocalSession session, @Arg(desc = "The brush command", variable = true) final List<String> commandStr) throws WorldEditException {
        final BaseItem item = player.getItemInHand(HandSide.MAIN_HAND);
        final BrushTool tool = session.getBrushTool(player, false);
        session.setTool(item, null, player);
        final String cmd = "brush " + StringMan.join(commandStr, " ");
        final CommandEvent event = new CommandEvent(player, cmd);
        PlatformCommandManager.getInstance().handleCommandOnCurrentThread(event);
        final BrushTool newTool = session.getBrushTool(item, player, false);
        if (newTool != null && tool != null) {
            newTool.setSecondary(tool.getSecondary());
        }
    }
    
    @Command(name = "secondary", aliases = { "/secondary" }, desc = "Set the left click brush", descFooter = "Set the left click brush")
    @CommandPermissions({ "worldedit.brush.secondary" })
    public void secondary(final Player player, final LocalSession session, @Arg(desc = "The brush command", variable = true) final List<String> commandStr) throws WorldEditException {
        final BaseItem item = player.getItemInHand(HandSide.MAIN_HAND);
        final BrushTool tool = session.getBrushTool(player, false);
        session.setTool(item, null, player);
        final String cmd = "brush " + StringMan.join(commandStr, " ");
        final CommandEvent event = new CommandEvent(player, cmd);
        PlatformCommandManager.getInstance().handleCommandOnCurrentThread(event);
        final BrushTool newTool = session.getBrushTool(item, player, false);
        if (newTool != null && tool != null) {
            newTool.setPrimary(tool.getPrimary());
        }
    }
    
    @Command(name = "target", aliases = { "tar", "/target", "/tar" }, desc = "Toggle between different target modes")
    @CommandPermissions({ "worldedit.brush.target" })
    public void target(final Player player, final LocalSession session, @Arg(name = "mode", desc = "int", def = { "0" }) final int mode) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        final TargetMode[] modes = TargetMode.values();
        final TargetMode newMode = modes[MathMan.wrap(mode, 0, modes.length - 1)];
        tool.setTargetMode(newMode);
        player.print(Caption.of("fawe.worldedit.brush.brush.target.mode.set", newMode));
    }
    
    @Command(name = "targetoffset", aliases = { "to" }, desc = "Set the targeting mask")
    @CommandPermissions({ "worldedit.brush.targetoffset" })
    public void targetOffset(final Player player, final EditSession editSession, final LocalSession session, @Arg(name = "offset", desc = "offset", def = { "0" }) final int offset) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        tool.setTargetOffset(offset);
        player.print(Caption.of("fawe.worldedit.brush.brush.target.offset.set", offset));
    }
    
    @Command(name = "scroll", desc = "Toggle between different target modes")
    @CommandPermissions({ "worldedit.brush.scroll" })
    public void scroll(final Player player, final EditSession editSession, final LocalSession session, @Switch(name = 'h', desc = "Whether the offhand should be considered or not") final boolean offHand, @Arg(desc = "Target Modes", def = { "none" }) final Scroll.Action mode, @Arg(desc = "The scroll action", variable = true) final List<String> commandStr) throws WorldEditException {
        final BrushTool bt = session.getBrushTool(player, false);
        if (bt == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        final BrushSettings settings = offHand ? bt.getOffHand() : bt.getContext();
        final Scroll action = Scroll.fromArguments(bt, player, session, mode, commandStr, true);
        settings.setScrollAction(action);
        if (mode == Scroll.Action.NONE) {
            player.print(Caption.of("fawe.worldedit.brush.brush.scroll.action.unset", new Object[0]));
        }
        else if (action != null) {
            final String full = (mode.name().toLowerCase(Locale.ROOT) + " " + StringMan.join(commandStr, " ")).trim();
            settings.addSetting(BrushSettings.SettingType.SCROLL_ACTION, full);
            player.print(Caption.of("fawe.worldedit.brush.brush.scroll.action.set", mode));
        }
        bt.update();
    }
    
    @Command(name = "smask", aliases = { "/smask", "/sourcemask", "sourcemask" }, desc = "Set the brush source mask", descFooter = "Set the brush source mask")
    @CommandPermissions({ "worldedit.brush.options.mask", "worldedit.mask.brush" })
    public void smask(final Player player, final LocalSession session, final EditSession editSession, @Arg(desc = "The destination mask", def = { "" }) final Mask maskArg, @Switch(name = 'h', desc = "Whether the offhand should be considered or not") final boolean offHand, final Arguments arguments) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        if (maskArg == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.source.mask.disabled", new Object[0]));
            tool.setSourceMask(null);
            return;
        }
        final BrushSettings settings = offHand ? tool.getOffHand() : tool.getContext();
        final String lastArg = ((Substring)Iterables.getLast((Iterable)CommandArgParser.spaceSplit(arguments.get()))).getSubstring();
        settings.addSetting(BrushSettings.SettingType.SOURCE_MASK, lastArg);
        settings.setSourceMask(maskArg);
        tool.update();
        player.print(Caption.of("fawe.worldedit.brush.brush.source.mask", new Object[0]));
    }
    
    @Command(name = "transform", aliases = { "/transform" }, desc = "Set the brush transform")
    @CommandPermissions({ "worldedit.brush.options.transform", "worldedit.transform.brush" })
    public void transform(final Player player, final LocalSession session, final EditSession editSession, @Arg(desc = "The transform", def = { "" }) final ResettableExtent transform, @Switch(name = 'h', desc = "Whether the offhand should be considered or not") final boolean offHand, final Arguments arguments) throws WorldEditException {
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
            return;
        }
        if (transform == null) {
            player.print(Caption.of("fawe.worldedit.brush.brush.transform.disabled", new Object[0]));
            tool.setTransform(null);
            return;
        }
        final BrushSettings settings = offHand ? tool.getOffHand() : tool.getContext();
        final String lastArg = ((Substring)Iterables.getLast((Iterable)CommandArgParser.spaceSplit(arguments.get()))).getSubstring();
        settings.addSetting(BrushSettings.SettingType.TRANSFORM, lastArg);
        settings.setTransform(transform);
        tool.update();
        player.print(Caption.of("fawe.worldedit.brush.brush.transform", new Object[0]));
    }
}
