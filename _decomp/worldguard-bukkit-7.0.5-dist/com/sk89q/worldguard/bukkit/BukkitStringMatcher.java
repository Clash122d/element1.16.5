// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.command.CommandSender;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldguard.WorldGuard;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.platform.StringMatcher;

public class BukkitStringMatcher implements StringMatcher
{
    @Override
    public World matchWorld(final Actor sender, final String filter) throws CommandException {
        final List<? extends World> worlds = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds();
        if (filter.charAt(0) != '#') {
            for (final World world : worlds) {
                if (world.getName().equals(filter)) {
                    return world;
                }
            }
            throw new CommandException("No world by that exact name found.");
        }
        if (filter.equalsIgnoreCase("#main")) {
            return (World)worlds.get(0);
        }
        if (filter.equalsIgnoreCase("#normal")) {
            for (final World world : worlds) {
                if (BukkitAdapter.adapt(world).getEnvironment() == org.bukkit.World.Environment.NORMAL) {
                    return world;
                }
            }
            throw new CommandException("No normal world found.");
        }
        if (filter.equalsIgnoreCase("#nether")) {
            for (final World world : worlds) {
                if (BukkitAdapter.adapt(world).getEnvironment() == org.bukkit.World.Environment.NETHER) {
                    return world;
                }
            }
            throw new CommandException("No nether world found.");
        }
        if (filter.equalsIgnoreCase("#end")) {
            for (final World world : worlds) {
                if (BukkitAdapter.adapt(world).getEnvironment() == org.bukkit.World.Environment.THE_END) {
                    return world;
                }
            }
            throw new CommandException("No end world found.");
        }
        if (!filter.matches("^#player$")) {
            throw new CommandException("Invalid identifier '" + filter + "'.");
        }
        final String[] parts = filter.split(":", 2);
        if (parts.length == 1) {
            throw new CommandException("Argument expected for #player.");
        }
        return ((LocalPlayer)this.matchPlayers(sender, parts[1]).iterator().next()).getWorld();
    }
    
    @Override
    public List<LocalPlayer> matchPlayerNames(String filter) {
        LocalPlayer player = null;
        final List<LocalPlayer> wgPlayers = Bukkit.getServer().getOnlinePlayers().stream().map(player -> WorldGuardPlugin.inst().wrapPlayer(player)).collect((Collector<? super Object, ?, List<LocalPlayer>>)Collectors.toList());
        filter = filter.toLowerCase();
        if (filter.charAt(0) == '@' && filter.length() >= 2) {
            filter = filter.substring(1);
            final Iterator<LocalPlayer> iterator = wgPlayers.iterator();
            while (iterator.hasNext()) {
                player = iterator.next();
                if (player.getName().equalsIgnoreCase(filter)) {
                    final List<LocalPlayer> list = new ArrayList<LocalPlayer>();
                    list.add(player);
                    return list;
                }
            }
            return new ArrayList<LocalPlayer>();
        }
        if (filter.charAt(0) == '*' && filter.length() >= 2) {
            filter = filter.substring(1);
            final List<LocalPlayer> list2 = new ArrayList<LocalPlayer>();
            for (final LocalPlayer player2 : wgPlayers) {
                if (player2.getName().toLowerCase().contains(filter)) {
                    list2.add(player2);
                }
            }
            return list2;
        }
        final List<LocalPlayer> list2 = new ArrayList<LocalPlayer>();
        for (final LocalPlayer player2 : wgPlayers) {
            if (player2.getName().toLowerCase().startsWith(filter)) {
                list2.add(player2);
            }
        }
        return list2;
    }
    
    @Override
    public Iterable<? extends LocalPlayer> matchPlayers(final Actor source, final String filter) throws CommandException {
        if (Bukkit.getServer().getOnlinePlayers().isEmpty()) {
            throw new CommandException("No players matched query.");
        }
        LocalPlayer player = null;
        final List<LocalPlayer> wgPlayers = Bukkit.getServer().getOnlinePlayers().stream().map(player -> WorldGuardPlugin.inst().wrapPlayer(player)).collect((Collector<? super Object, ?, List<LocalPlayer>>)Collectors.toList());
        if (filter.equals("*")) {
            return this.checkPlayerMatch(wgPlayers);
        }
        if (filter.charAt(0) != '#') {
            final List<LocalPlayer> players = this.matchPlayerNames(filter);
            return this.checkPlayerMatch(players);
        }
        if (filter.equalsIgnoreCase("#world")) {
            final List<LocalPlayer> players = new ArrayList<LocalPlayer>();
            final LocalPlayer sourcePlayer = WorldGuard.getInstance().checkPlayer(source);
            final World sourceWorld = sourcePlayer.getWorld();
            final Iterator<LocalPlayer> iterator = wgPlayers.iterator();
            while (iterator.hasNext()) {
                player = iterator.next();
                if (player.getWorld().equals((Object)sourceWorld)) {
                    players.add(player);
                }
            }
            return this.checkPlayerMatch(players);
        }
        if (filter.equalsIgnoreCase("#near")) {
            final List<LocalPlayer> players = new ArrayList<LocalPlayer>();
            final LocalPlayer sourcePlayer = WorldGuard.getInstance().checkPlayer(source);
            final World sourceWorld = sourcePlayer.getWorld();
            final Vector3 sourceVector = sourcePlayer.getLocation().toVector();
            for (final LocalPlayer player2 : wgPlayers) {
                if (player2.getWorld().equals((Object)sourceWorld) && player2.getLocation().toVector().distanceSq(sourceVector) < 900.0) {
                    players.add(player2);
                }
            }
            return this.checkPlayerMatch(players);
        }
        throw new CommandException("Invalid group '" + filter + "'.");
    }
    
    @Override
    public Actor matchPlayerOrConsole(final Actor sender, final String filter) throws CommandException {
        if (filter.equalsIgnoreCase("#console") || filter.equalsIgnoreCase("*console*") || filter.equalsIgnoreCase("!")) {
            return WorldGuardPlugin.inst().wrapCommandSender((CommandSender)Bukkit.getServer().getConsoleSender());
        }
        return (Actor)this.matchSinglePlayer(sender, filter);
    }
    
    @Override
    public World getWorldByName(final String worldName) {
        final org.bukkit.World bukkitW = Bukkit.getServer().getWorld(worldName);
        if (bukkitW == null) {
            return null;
        }
        return BukkitAdapter.adapt(bukkitW);
    }
    
    @Override
    public String replaceMacros(final Actor sender, String message) {
        final Collection<? extends Player> online = Bukkit.getServer().getOnlinePlayers();
        message = message.replace("%name%", sender.getName());
        message = message.replace("%id%", sender.getUniqueId().toString());
        message = message.replace("%online%", String.valueOf(online.size()));
        if (sender instanceof LocalPlayer) {
            final LocalPlayer player = (LocalPlayer)sender;
            final World world = (World)player.getExtent();
            message = message.replace("%world%", world.getName());
            message = message.replace("%health%", String.valueOf(player.getHealth()));
        }
        return message;
    }
}
