// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import java.util.Iterator;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.editor.Editor;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;
import net.citizensnpcs.api.hpastar.HPAGraph;
import net.citizensnpcs.api.astar.pathfinder.ChunkBlockSource;
import net.citizensnpcs.api.ai.TeleportStuckAction;
import net.citizensnpcs.api.ai.StuckAction;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.command.Command;
import org.bukkit.World;
import net.citizensnpcs.trait.waypoint.WaypointProvider;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.trait.waypoint.Waypoint;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import java.util.List;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.trait.waypoint.LinearWaypointProvider;
import net.citizensnpcs.trait.waypoint.Waypoints;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.command.Requirements;

@Requirements(ownership = true, selected = true)
public class WaypointCommands
{
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "add [x] [y] [z] (world) (--index idx)", desc = "Adds a waypoint at a point", modifiers = { "add" }, min = 4, max = 5, permission = "citizens.waypoints.add")
    public void add(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "index" }) Integer index) throws CommandException {
        final WaypointProvider provider = npc.getOrAddTrait(Waypoints.class).getCurrentProvider();
        if (!(provider instanceof LinearWaypointProvider)) {
            throw new CommandException();
        }
        final List<Waypoint> waypoints = (List)((LinearWaypointProvider)provider).waypoints();
        final World world = (args.argsLength() > 4) ? Bukkit.getWorld(args.getString(4)) : npc.getStoredLocation().getWorld();
        if (world == null) {
            throw new CommandException("citizens.commands.errors.missing-world");
        }
        final Location loc = new Location(world, (double)args.getInteger(1), (double)args.getInteger(2), (double)args.getInteger(3));
        if (index == null) {
            index = waypoints.size();
        }
        waypoints.add(index, new Waypoint(loc));
        Messaging.sendTr(sender, "citizens.commands.waypoints.add.waypoint-added", Util.prettyPrintLocation(loc), index);
    }
    
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "disableteleport", desc = "Disables teleportation when stuck", modifiers = { "disableteleport", "dt" }, min = 1, max = 1, permission = "citizens.waypoints.disableteleport")
    public void disableTeleporting(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        npc.data().setPersistent(NPC.Metadata.DISABLE_DEFAULT_STUCK_ACTION, !npc.data().get(NPC.Metadata.DISABLE_DEFAULT_STUCK_ACTION, !Settings.Setting.DEFAULT_STUCK_ACTION.asString().contains("teleport")));
        if (npc.data().get(NPC.Metadata.DISABLE_DEFAULT_STUCK_ACTION, !Settings.Setting.DEFAULT_STUCK_ACTION.asString().contains("teleport"))) {
            npc.getNavigator().getDefaultParameters().stuckAction(null);
            Messaging.sendTr(sender, "citizens.commands.waypoints.disableteleporting.disabled", npc.getName());
        }
        else {
            npc.getNavigator().getDefaultParameters().stuckAction(TeleportStuckAction.INSTANCE);
            Messaging.sendTr(sender, "citizens.commands.waypoints.disableteleporting.enabled", npc.getName());
        }
    }
    
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "hpa", desc = "Debugging command", modifiers = { "hpa" }, min = 1, max = 1, permission = "citizens.waypoints.hpa")
    public void hpa(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if (Messaging.isDebugging() && sender.isOp()) {
            final HPAGraph graph = new HPAGraph(new ChunkBlockSource(npc.getStoredLocation(), 16.0f), npc.getStoredLocation().getBlockX(), npc.getStoredLocation().getBlockY(), npc.getStoredLocation().getBlockZ());
            graph.addClusters(npc.getStoredLocation().getBlockX(), npc.getStoredLocation().getBlockZ());
            System.out.println(graph.findPath(new Location(npc.getStoredLocation().getWorld(), 8.0, 68.0, -134.0), new Location(npc.getStoredLocation().getWorld(), 11.0, 68.0, -131.0)));
        }
    }
    
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "opendoors", desc = "Enables opening doors when pathfinding", modifiers = { "opendoors", "od" }, min = 1, max = 1, permission = "citizens.waypoints.opendoors")
    public void openDoors(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final boolean opensDoors = !npc.data().get(NPC.Metadata.PATHFINDER_OPEN_DOORS, false);
        npc.data().setPersistent(NPC.Metadata.PATHFINDER_OPEN_DOORS, opensDoors);
        Messaging.sendTr(sender, opensDoors ? "citizens.commands.waypoints.opendoors.enabled" : "citizens.commands.waypoints.opendoors.disabled", npc.getName());
    }
    
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "provider [provider name]", desc = "Sets the current waypoint provider", modifiers = { "provider" }, min = 1, max = 2, permission = "citizens.waypoints.provider")
    public void provider(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final Waypoints waypoints = npc.getOrAddTrait(Waypoints.class);
        if (args.argsLength() == 1) {
            Messaging.sendTr(sender, "citizens.waypoints.current-provider", waypoints.getCurrentProviderName());
            waypoints.describeProviders(sender);
            return;
        }
        if (sender instanceof Player && Editor.hasEditor((Player)sender)) {
            Editor.leave((Player)sender);
        }
        final boolean success = waypoints.setWaypointProvider(args.getString(1));
        if (!success) {
            throw new CommandException("Provider not found.");
        }
        Messaging.sendTr(sender, "citizens.waypoints.set-provider", args.getString(1));
    }
    
    @Command(aliases = { "waypoints", "waypoint", "wp" }, usage = "remove (x y z world) (--index idx)", desc = "Adds a waypoint at a point", modifiers = { "remove" }, min = 1, max = 5, permission = "citizens.waypoints.remove")
    public void remove(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "index" }) final Integer index) throws CommandException {
        final WaypointProvider provider = npc.getOrAddTrait(Waypoints.class).getCurrentProvider();
        if (!(provider instanceof LinearWaypointProvider)) {
            throw new CommandException();
        }
        final List<Waypoint> waypoints = (List)((LinearWaypointProvider)provider).waypoints();
        if (index != null && index >= 0 && index < waypoints.size()) {
            waypoints.remove((int)index);
            Messaging.sendTr(sender, "citizens.commands.waypoints.waypoint-removed", index);
        }
        else {
            if (args.argsLength() < 4) {
                throw new CommandUsageException();
            }
            final World world = (args.argsLength() > 4) ? Bukkit.getWorld(args.getString(4)) : npc.getStoredLocation().getWorld();
            if (world == null) {
                throw new CommandException("citizens.commands.errors.missing-world");
            }
            final Location loc = new Location(world, (double)args.getInteger(1), (double)args.getInteger(2), (double)args.getInteger(3));
            final Iterator<Waypoint> iterator = waypoints.iterator();
            while (iterator.hasNext()) {
                final Waypoint wp = iterator.next();
                if (wp.getLocation().equals((Object)loc)) {
                    iterator.remove();
                }
            }
            Messaging.sendTr(sender, "citizens.commands.waypoints.waypoint-removed", Util.prettyPrintLocation(loc));
        }
    }
}
