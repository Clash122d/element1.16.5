// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.bukkit.event.debug.LoggingEntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import com.sk89q.worldguard.bukkit.event.debug.LoggingPlayerInteractEvent;
import org.bukkit.event.block.Action;
import com.sk89q.worldguard.bukkit.event.debug.LoggingBlockPlaceEvent;
import org.bukkit.block.BlockFace;
import com.sk89q.worldguard.bukkit.event.debug.LoggingBlockBreakEvent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.extension.platform.Actor;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.BlockIterator;
import org.bukkit.block.Block;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.minecraft.util.commands.CommandPermissionsException;
import com.sk89q.worldedit.util.paste.ActorCallbackPaste;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.util.report.CancelReport;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.ConsoleCommandSender;
import com.sk89q.worldguard.bukkit.event.debug.CancelLogging;
import org.bukkit.event.Event;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import com.sk89q.worldguard.internal.platform.DebugHandler;

public class BukkitDebugHandler implements DebugHandler
{
    private static final Logger log;
    private static final int MAX_TRACE_DISTANCE = 20;
    private final WorldGuardPlugin plugin;
    
    BukkitDebugHandler(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    private <T extends Event & CancelLogging> void testEvent(final CommandSender receiver, final Player target, final T event, final boolean stacktraceMode) throws CommandPermissionsException {
        final boolean isConsole = receiver instanceof ConsoleCommandSender;
        if (!receiver.equals(target)) {
            if (!isConsole) {
                BukkitDebugHandler.log.info(receiver.getName() + " is simulating an event on " + target.getName());
            }
            target.sendMessage(ChatColor.RED + "(Please ignore any messages that may immediately follow.)");
        }
        Bukkit.getPluginManager().callEvent((Event)event);
        final int start = new Exception().getStackTrace().length;
        final CancelReport report = new CancelReport((T)event, event.getCancels(), start);
        report.setDetectingPlugin(!stacktraceMode);
        final String result = report.toString();
        if (stacktraceMode) {
            receiver.sendMessage(ChatColor.GRAY + "The report was printed to console.");
            BukkitDebugHandler.log.info("Event report for " + receiver.getName() + ":\n\n" + result);
            this.plugin.checkPermission(receiver, "worldguard.debug.pastebin");
            ActorCallbackPaste.pastebin(WorldGuard.getInstance().getSupervisor(), this.plugin.wrapCommandSender(receiver), result, "Event debugging report: %s.txt");
        }
        else {
            receiver.sendMessage(result.replaceAll("(?m)^", ChatColor.AQUA.toString()));
            if (result.length() >= 500 && !isConsole) {
                receiver.sendMessage(ChatColor.GRAY + "\u041e\u0442\u0447\u0435\u0442 \u0442\u0430\u043a\u0436\u0435 \u0431\u044b\u043b \u0432\u044b\u0432\u0435\u0434\u0435\u043d \u043d\u0430 \u043a\u043e\u043d\u0441\u043e\u043b\u044c.");
                BukkitDebugHandler.log.info("Event report for " + receiver.getName() + ":\n\n" + result);
            }
        }
    }
    
    private Player getSource(final CommandSender sender, final Player target, final boolean fromTarget) throws CommandException {
        if (fromTarget) {
            return target;
        }
        if (sender instanceof Player) {
            return (Player)sender;
        }
        throw new CommandException("If this command is not to be used in-game, use -t to run the test from the viewpoint of the given player rather than yourself.");
    }
    
    private Block traceBlock(final CommandSender sender, final Player target, final boolean fromTarget) throws CommandException {
        final Player source = this.getSource(sender, target, fromTarget);
        final BlockIterator it = new BlockIterator((LivingEntity)source);
        for (int i = 0; it.hasNext() && i < 20; ++i) {
            final Block block = it.next();
            if (block.getType() != Material.AIR) {
                return block;
            }
        }
        throw new CommandException("Not currently looking at a block that is close enough.");
    }
    
    private Entity traceEntity(final CommandSender sender, final Player target, final boolean fromTarget) throws CommandException {
        final Player source = this.getSource(sender, target, fromTarget);
        final BlockIterator it = new BlockIterator((LivingEntity)source);
        for (int i = 0; it.hasNext() && i < 20; ++i) {
            final Block block = it.next();
            final Entity[] entities2;
            final Entity[] entities = entities2 = block.getChunk().getEntities();
            for (final Entity entity : entities2) {
                if (!entity.equals(target) && entity.getLocation().distanceSquared(block.getLocation()) < 10.0) {
                    return entity;
                }
            }
        }
        throw new CommandException("Not currently looking at an entity that is close enough.");
    }
    
    @Override
    public void testBreak(final Actor sender, final LocalPlayer target, final boolean fromTarget, final boolean stackTraceMode) throws CommandException {
        final CommandSender bukkitSender = this.plugin.unwrapActor(sender);
        final Player bukkitTarget = BukkitAdapter.adapt((com.sk89q.worldedit.entity.Player)target);
        final Block block = this.traceBlock(bukkitSender, bukkitTarget, fromTarget);
        sender.print(TextComponent.of("Testing BLOCK BREAK at ", TextColor.AQUA).append((Component)TextComponent.of(block.toString(), TextColor.DARK_AQUA)));
        final LoggingBlockBreakEvent event = new LoggingBlockBreakEvent(block, bukkitTarget);
        this.testEvent(bukkitSender, bukkitTarget, event, stackTraceMode);
    }
    
    @Override
    public void testPlace(final Actor sender, final LocalPlayer target, final boolean fromTarget, final boolean stackTraceMode) throws CommandException {
        final CommandSender bukkitSender = this.plugin.unwrapActor(sender);
        final Player bukkitTarget = BukkitAdapter.adapt((com.sk89q.worldedit.entity.Player)target);
        final Block block = this.traceBlock(bukkitSender, bukkitTarget, fromTarget);
        sender.print(TextComponent.of("Testing BLOCK PLACE at ", TextColor.AQUA).append((Component)TextComponent.of(block.toString(), TextColor.DARK_AQUA)));
        final LoggingBlockPlaceEvent event = new LoggingBlockPlaceEvent(block, block.getState(), block.getRelative(BlockFace.DOWN), bukkitTarget.getItemInHand(), bukkitTarget, true);
        this.testEvent(bukkitSender, bukkitTarget, event, stackTraceMode);
    }
    
    @Override
    public void testInteract(final Actor sender, final LocalPlayer target, final boolean fromTarget, final boolean stackTraceMode) throws CommandException {
        final CommandSender bukkitSender = this.plugin.unwrapActor(sender);
        final Player bukkitTarget = BukkitAdapter.adapt((com.sk89q.worldedit.entity.Player)target);
        final Block block = this.traceBlock(bukkitSender, bukkitTarget, fromTarget);
        sender.print(TextComponent.of("Testing BLOCK INTERACT at ", TextColor.AQUA).append((Component)TextComponent.of(block.toString(), TextColor.DARK_AQUA)));
        final LoggingPlayerInteractEvent event = new LoggingPlayerInteractEvent(bukkitTarget, Action.RIGHT_CLICK_BLOCK, bukkitTarget.getItemInHand(), block, BlockFace.SOUTH);
        this.testEvent(bukkitSender, bukkitTarget, event, stackTraceMode);
    }
    
    @Override
    public void testDamage(final Actor sender, final LocalPlayer target, final boolean fromTarget, final boolean stackTraceMode) throws CommandException {
        final CommandSender bukkitSender = this.plugin.unwrapActor(sender);
        final Player bukkitTarget = BukkitAdapter.adapt((com.sk89q.worldedit.entity.Player)target);
        final Entity entity = this.traceEntity(bukkitSender, bukkitTarget, fromTarget);
        sender.print(TextComponent.of("Testing ENTITY DAMAGE at ", TextColor.AQUA).append((Component)TextComponent.of(entity.toString(), TextColor.DARK_AQUA)));
        final LoggingEntityDamageByEntityEvent event = new LoggingEntityDamageByEntityEvent((Entity)bukkitTarget, entity, EntityDamageEvent.DamageCause.ENTITY_ATTACK, 1.0);
        this.testEvent(bukkitSender, bukkitTarget, event, stackTraceMode);
    }
    
    static {
        log = Logger.getLogger(BukkitDebugHandler.class.getCanonicalName());
    }
}
