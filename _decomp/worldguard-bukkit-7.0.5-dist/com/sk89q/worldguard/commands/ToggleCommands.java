// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands;

import java.util.Iterator;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.util.Entities;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.util.formatting.component.CodeFormat;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.component.ErrorFormat;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.minecraft.util.commands.CommandPermissions;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.formatting.component.LabelFormat;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandContext;
import com.sk89q.worldguard.WorldGuard;

public class ToggleCommands
{
    private final WorldGuard worldGuard;
    
    public ToggleCommands(final WorldGuard worldGuard) {
        this.worldGuard = worldGuard;
    }
    
    @Command(aliases = { "stopfire" }, usage = "[<world>]", desc = "Disables all fire spread temporarily", max = 1)
    @CommandPermissions({ "worldguard.fire-toggle.stop" })
    public void stopFire(final CommandContext args, final Actor sender) throws CommandException {
        World world;
        if (args.argsLength() == 0) {
            world = this.worldGuard.checkPlayer(sender).getWorld();
        }
        else {
            world = this.worldGuard.getPlatform().getMatcher().matchWorld(sender, args.getString(0));
        }
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
        if (!wcfg.fireSpreadDisableToggle) {
            this.worldGuard.getPlatform().broadcastNotification(LabelFormat.wrap(new String[] { "Fire spread has been globally disabled for '" + world.getName() + "' by " + sender.getDisplayName() + "." }));
        }
        else {
            sender.print("Fire spread was already globally disabled.");
        }
        wcfg.fireSpreadDisableToggle = true;
    }
    
    @Command(aliases = { "allowfire" }, usage = "[<world>]", desc = "Allows all fire spread temporarily", max = 1)
    @CommandPermissions({ "worldguard.fire-toggle.stop" })
    public void allowFire(final CommandContext args, final Actor sender) throws CommandException {
        World world;
        if (args.argsLength() == 0) {
            world = this.worldGuard.checkPlayer(sender).getWorld();
        }
        else {
            world = this.worldGuard.getPlatform().getMatcher().matchWorld(sender, args.getString(0));
        }
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
        if (wcfg.fireSpreadDisableToggle) {
            this.worldGuard.getPlatform().broadcastNotification(LabelFormat.wrap(new String[] { "Fire spread has been globally for '" + world.getName() + "' re-enabled by " + sender.getDisplayName() + "." }));
        }
        else {
            sender.print("Fire spread was already globally enabled.");
        }
        wcfg.fireSpreadDisableToggle = false;
    }
    
    @Command(aliases = { "halt-activity", "stoplag", "haltactivity" }, usage = "[confirm]", desc = "Attempts to cease as much activity in order to stop lag", flags = "cis", max = 1)
    @CommandPermissions({ "worldguard.halt-activity" })
    public void stopLag(final CommandContext args, final Actor sender) throws CommandException {
        final ConfigurationManager configManager = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        if (args.hasFlag('i')) {
            if (configManager.activityHaltToggle) {
                sender.print("ALL intensive server activity is not allowed.");
            }
            else {
                sender.print("ALL intensive server activity is allowed.");
            }
        }
        else {
            final boolean activityHaltToggle = !args.hasFlag('c');
            if (activityHaltToggle && (args.argsLength() == 0 || !args.getString(0).equalsIgnoreCase("confirm"))) {
                final String confirmCommand = "/" + args.getCommand() + " confirm";
                final TextComponent message = (TextComponent)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)TextComponent.builder("").append((Component)ErrorFormat.wrap(new String[] { "This command will " }))).append(ErrorFormat.wrap(new String[] { "PERMANENTLY" }).decoration(TextDecoration.BOLD, TextDecoration.State.TRUE))).append((Component)ErrorFormat.wrap(new String[] { " erase ALL animals in ALL loaded chunks in ALL loaded worlds. " }))).append((Component)TextComponent.newline())).append(((TextComponent)TextComponent.of("[Click]", TextColor.GREEN).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, confirmCommand))).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f /" + args.getCommand()))))).append((Component)ErrorFormat.wrap(new String[] { " or type " }))).append(CodeFormat.wrap(new String[] { confirmCommand }).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, confirmCommand)))).append((Component)ErrorFormat.wrap(new String[] { " to confirm." }))).build();
                sender.print((Component)message);
                return;
            }
            configManager.activityHaltToggle = activityHaltToggle;
            if (activityHaltToggle) {
                if (!(sender instanceof LocalPlayer)) {
                    sender.print("ALL intensive server activity halted.");
                }
                if (!args.hasFlag('s')) {
                    this.worldGuard.getPlatform().broadcastNotification(LabelFormat.wrap(new String[] { "ALL intensive server activity halted by " + sender.getDisplayName() + "." }));
                }
                else {
                    sender.print("(Silent) ALL intensive server activity halted by " + sender.getDisplayName() + ".");
                }
                for (final World world : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
                    int removed = 0;
                    for (final Entity entity : world.getEntities()) {
                        if (Entities.isIntensiveEntity(entity)) {
                            entity.remove();
                            ++removed;
                        }
                    }
                    if (removed > 10) {
                        sender.printRaw("" + removed + " entities (>10) auto-removed from " + world.getName());
                    }
                }
            }
            else if (!args.hasFlag('s')) {
                this.worldGuard.getPlatform().broadcastNotification(LabelFormat.wrap(new String[] { "ALL intensive server activity is now allowed." }));
                if (!(sender instanceof LocalPlayer)) {
                    sender.print("ALL intensive server activity is now allowed.");
                }
            }
            else {
                sender.print("(Silent) ALL intensive server activity is now allowed.");
            }
        }
    }
}
