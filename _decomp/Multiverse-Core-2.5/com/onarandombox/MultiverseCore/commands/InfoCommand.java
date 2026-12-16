// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.Iterator;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.utils.FancyMessage;
import com.onarandombox.MultiverseCore.utils.FancyHeader;
import com.onarandombox.MultiverseCore.utils.FancyColorScheme;
import java.util.ArrayList;
import com.onarandombox.MultiverseCore.api.FancyText;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVWorldManager;

public class InfoCommand extends MultiverseCommand
{
    private MVWorldManager worldManager;
    
    public InfoCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("World Information");
        this.setCommandUsage("/mv info" + ChatColor.GOLD + " [WORLD] [PAGE]");
        this.setArgRange(0, 2);
        this.addKey("mvinfo");
        this.addKey("mvi");
        this.addKey("mv info");
        this.addCommandExample("/mv info " + ChatColor.GOLD + "1");
        this.addCommandExample("/mv info " + ChatColor.GOLD + "3");
        this.setPermission("multiverse.core.info", "Returns detailed information on the world.", PermissionDefault.OP);
        this.worldManager = this.plugin.getMVWorldManager();
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        String worldName = "";
        int pageNum = 0;
        Label_0339: {
            if (args.size() == 0) {
                if (!(sender instanceof Player)) {
                    sender.sendMessage("You must enter a" + ChatColor.LIGHT_PURPLE + " world" + ChatColor.WHITE + " from the console!");
                    return;
                }
                final Player p = (Player)sender;
                worldName = p.getWorld().getName();
            }
            else if (args.size() == 1) {
                if (this.worldManager.isMVWorld(args.get(0))) {
                    worldName = args.get(0);
                }
                else {
                    if (this.worldManager.getUnloadedWorlds().contains(args.get(0))) {
                        sender.sendMessage("That world exists, but it is unloaded!");
                        sender.sendMessage(String.format("You can load it with: %s/mv load %s", ChatColor.AQUA, args.get(0)));
                        return;
                    }
                    if (sender instanceof Player) {
                        final Player p = (Player)sender;
                        worldName = p.getWorld().getName();
                        try {
                            pageNum = Integer.parseInt(args.get(0)) - 1;
                            break Label_0339;
                        }
                        catch (final NumberFormatException e) {
                            sender.sendMessage("That world does not exist.");
                            return;
                        }
                    }
                    sender.sendMessage("You must enter a" + ChatColor.LIGHT_PURPLE + " world" + ChatColor.WHITE + " from the console!");
                    return;
                }
            }
            else if (args.size() == 2) {
                worldName = args.get(0);
                try {
                    pageNum = Integer.parseInt(args.get(1)) - 1;
                }
                catch (final NumberFormatException e2) {
                    pageNum = 0;
                }
            }
        }
        if (this.worldManager.isMVWorld(worldName)) {
            Player p = null;
            if (sender instanceof Player) {
                p = (Player)sender;
            }
            showPage(pageNum, sender, this.buildEntireCommand(this.worldManager.getMVWorld(worldName), p));
        }
        else if (this.worldManager.getUnloadedWorlds().contains(worldName)) {
            sender.sendMessage("That world exists, but it is unloaded!");
            sender.sendMessage(String.format("You can load it with: %s/mv load %s", ChatColor.AQUA, worldName));
        }
        else if (this.plugin.getServer().getWorld(worldName) != null) {
            sender.sendMessage("That world exists, but Multiverse does not know about it!");
            sender.sendMessage("You can import it with" + ChatColor.AQUA + "/mv import " + ChatColor.GREEN + worldName + ChatColor.LIGHT_PURPLE + "{ENV}");
            sender.sendMessage("For available environments type " + ChatColor.GREEN + "/mv env");
        }
    }
    
    private List<List<FancyText>> buildEntireCommand(final MultiverseWorld world, final Player p) {
        List<FancyText> message = new ArrayList<FancyText>();
        final List<List<FancyText>> worldInfo = new ArrayList<List<FancyText>>();
        final FancyColorScheme colors = new FancyColorScheme(ChatColor.AQUA, ChatColor.AQUA, ChatColor.GOLD, ChatColor.WHITE);
        message.add(new FancyHeader("General Info", colors));
        message.add(new FancyMessage("World Name: ", world.getName(), colors));
        message.add(new FancyMessage("World Alias: ", world.getColoredWorldString(), colors));
        message.add(new FancyMessage("Game Mode: ", world.getGameMode().toString(), colors));
        message.add(new FancyMessage("Difficulty: ", world.getDifficulty().toString(), colors));
        final Location spawn = world.getSpawnLocation();
        message.add(new FancyMessage("Spawn Location: ", this.plugin.getLocationManipulation().strCoords(spawn), colors));
        message.add(new FancyMessage("World Scale: ", String.valueOf(world.getScaling()), colors));
        message.add(new FancyMessage("World Seed: ", String.valueOf(world.getSeed()), colors));
        if (world.getPrice() > 0.0) {
            message.add(new FancyMessage("Price to enter this world: ", this.plugin.getEconomist().formatPrice(world.getPrice(), world.getCurrency()), colors));
        }
        else if (world.getPrice() < 0.0) {
            message.add(new FancyMessage("Reward for entering this world: ", this.plugin.getEconomist().formatPrice(-world.getPrice(), world.getCurrency()), colors));
        }
        else {
            message.add(new FancyMessage("Price to enter this world: ", ChatColor.GREEN + "FREE!", colors));
        }
        if (world.getRespawnToWorld() != null) {
            final MultiverseWorld respawn = this.worldManager.getMVWorld(world.getRespawnToWorld());
            if (respawn != null) {
                message.add(new FancyMessage("Players will respawn in: ", respawn.getColoredWorldString(), colors));
            }
            else {
                message.add(new FancyMessage("Players will respawn in: ", ChatColor.RED + "!!INVALID!!", colors));
            }
        }
        worldInfo.add(message);
        message = new ArrayList<FancyText>();
        message.add(new FancyHeader("More World Settings", colors));
        message.add(new FancyMessage("World Type: ", world.getWorldType().toString(), colors));
        message.add(new FancyMessage("Structures: ", new StringBuilder(String.valueOf(world.getCBWorld().canGenerateStructures())).toString(), colors));
        message.add(new FancyMessage("Weather: ", new StringBuilder(String.valueOf(world.isWeatherEnabled())).toString(), colors));
        message.add(new FancyMessage("Players will get hungry: ", new StringBuilder(String.valueOf(world.getHunger())).toString(), colors));
        message.add(new FancyMessage("Keep spawn in memory: ", new StringBuilder(String.valueOf(world.isKeepingSpawnInMemory())).toString(), colors));
        message.add(new FancyHeader("PVP Settings", colors));
        message.add(new FancyMessage("Multiverse Setting: ", new StringBuilder(String.valueOf(world.isPVPEnabled())).toString(), colors));
        message.add(new FancyMessage("Bukkit Setting: ", new StringBuilder(String.valueOf(world.getCBWorld().getPVP())).toString(), colors));
        worldInfo.add(message);
        message = new ArrayList<FancyText>();
        message.add(new FancyHeader("Monster Settings", colors));
        message.add(new FancyMessage("Multiverse Setting: ", new StringBuilder(String.valueOf(world.canMonstersSpawn())).toString(), colors));
        message.add(new FancyMessage("Bukkit Setting: ", new StringBuilder(String.valueOf(world.getCBWorld().getAllowMonsters())).toString(), colors));
        if (world.getMonsterList().size() > 0) {
            if (world.canMonstersSpawn()) {
                message.add(new FancyMessage("Monsters that" + ChatColor.RED + " CAN NOT " + ChatColor.GREEN + "spawn: ", toCommaSeperated(world.getMonsterList()), colors));
            }
            else {
                message.add(new FancyMessage("Monsters that" + ChatColor.GREEN + " CAN SPAWN: ", toCommaSeperated(world.getMonsterList()), colors));
            }
        }
        else {
            message.add(new FancyMessage("Monsters that CAN spawn: ", world.canMonstersSpawn() ? "ALL" : "NONE", colors));
        }
        worldInfo.add(message);
        message = new ArrayList<FancyText>();
        message.add(new FancyHeader("Animal Settings", colors));
        message.add(new FancyMessage("Multiverse Setting: ", new StringBuilder(String.valueOf(world.canAnimalsSpawn())).toString(), colors));
        message.add(new FancyMessage("Bukkit Setting: ", new StringBuilder(String.valueOf(world.getCBWorld().getAllowAnimals())).toString(), colors));
        if (world.getAnimalList().size() > 0) {
            if (world.canAnimalsSpawn()) {
                message.add(new FancyMessage("Animals that" + ChatColor.RED + " CAN NOT " + ChatColor.GREEN + "spawn: ", toCommaSeperated(world.getAnimalList()), colors));
            }
            else {
                message.add(new FancyMessage("Animals that" + ChatColor.GREEN + " CAN SPAWN: ", toCommaSeperated(world.getAnimalList()), colors));
            }
        }
        else {
            message.add(new FancyMessage("Animals that CAN spawn: ", world.canAnimalsSpawn() ? "ALL" : "NONE", colors));
        }
        worldInfo.add(message);
        return worldInfo;
    }
    
    private static String toCommaSeperated(final List<String> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        String result = list.get(0);
        for (int i = 1; i < list.size() - 1; ++i) {
            result = String.valueOf(result) + ", " + list.get(i);
        }
        result = String.valueOf(result) + " and " + list.get(list.size() - 1);
        return result;
    }
    
    protected ChatColor getChatColor(final boolean positive) {
        return positive ? ChatColor.GREEN : ChatColor.RED;
    }
    
    private static void showPage(int page, final CommandSender sender, final List<List<FancyText>> doc) {
        page = ((page < 0) ? 0 : page);
        page = ((page > doc.size() - 1) ? (doc.size() - 1) : page);
        boolean altColor = false;
        boolean appendedPageNum = false;
        if (sender instanceof Player) {
            final List<FancyText> list = doc.get(page);
            for (final FancyText fancyT : list) {
                if (fancyT instanceof FancyMessage) {
                    final FancyMessage text = (FancyMessage)fancyT;
                    text.setAltColor(altColor);
                    altColor = !altColor;
                    sender.sendMessage(text.getFancyText());
                }
                else {
                    if (!(fancyT instanceof FancyHeader)) {
                        continue;
                    }
                    final FancyHeader text2 = (FancyHeader)fancyT;
                    if (!appendedPageNum) {
                        text2.appendText(ChatColor.DARK_PURPLE + " [ Page " + (page + 1) + " of " + doc.size() + " ]");
                        appendedPageNum = true;
                    }
                    sender.sendMessage(text2.getFancyText());
                    altColor = false;
                }
            }
        }
        else {
            for (final List<FancyText> list : doc) {
                for (final FancyText fancyT2 : list) {
                    if (fancyT2 instanceof FancyMessage) {
                        final FancyMessage text3 = (FancyMessage)fancyT2;
                        text3.setAltColor(altColor);
                        altColor = !altColor;
                        sender.sendMessage(text3.getFancyText());
                    }
                    else {
                        final FancyText text4 = fancyT2;
                        if (appendedPageNum) {
                            sender.sendMessage(" ");
                        }
                        else {
                            appendedPageNum = true;
                        }
                        sender.sendMessage(text4.getFancyText());
                        altColor = false;
                    }
                }
            }
        }
    }
}
