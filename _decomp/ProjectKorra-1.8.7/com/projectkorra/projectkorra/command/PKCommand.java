// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.HashMap;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.text.ParsePosition;
import java.text.NumberFormat;
import java.util.Arrays;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.ChatColor;
import java.util.Map;

public abstract class PKCommand implements SubCommand
{
    public static Map<String, PKCommand> instances;
    private final String name;
    private final String properUse;
    private final String description;
    private final String[] aliases;
    protected String noPermissionMessage;
    protected String mustBePlayerMessage;
    
    public PKCommand(final String name, final String properUse, final String description, final String[] aliases) {
        this.name = name;
        this.properUse = properUse;
        this.description = description;
        this.aliases = aliases;
        this.noPermissionMessage = String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.NoPermission");
        this.mustBePlayerMessage = String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.MustBePlayer");
        PKCommand.instances.put(name, this);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getProperUse() {
        return this.properUse;
    }
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public String[] getAliases() {
        return this.aliases;
    }
    
    @Override
    public void help(final CommandSender sender, final boolean description) {
        sender.sendMessage(String.valueOf(ChatColor.GOLD) + "\u041f\u0440\u0430\u0432\u0438\u043b\u044c\u043d\u043e\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: " + String.valueOf(ChatColor.DARK_AQUA) + this.properUse);
        if (description) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.description);
        }
    }
    
    protected boolean hasPermission(final CommandSender sender) {
        if (sender.hasPermission("bending.command." + this.name)) {
            return true;
        }
        sender.sendMessage(this.noPermissionMessage);
        return false;
    }
    
    protected boolean hasPermission(final CommandSender sender, final String extra) {
        if (sender.hasPermission("bending.command." + this.name + "." + extra)) {
            return true;
        }
        GeneralMethods.sendBrandingMessage(sender, this.noPermissionMessage);
        return false;
    }
    
    protected boolean correctLength(final CommandSender sender, final int size, final int min, final int max) {
        if (size < min || size > max) {
            this.help(sender, false);
            return false;
        }
        return true;
    }
    
    protected boolean isPlayer(final CommandSender sender) {
        if (sender instanceof Player) {
            return true;
        }
        GeneralMethods.sendBrandingMessage(sender, this.mustBePlayerMessage);
        return false;
    }
    
    public String getElement(final String element) {
        if (Arrays.asList(Commands.firealiases).contains(element) || Arrays.asList(Commands.firecomboaliases).contains(element)) {
            return "fire";
        }
        if (Arrays.asList(Commands.combustionaliases).contains(element)) {
            return "combustion";
        }
        if (Arrays.asList(Commands.lightningaliases).contains(element)) {
            return "lightning";
        }
        if (Arrays.asList(Commands.earthaliases).contains(element) || Arrays.asList(Commands.earthcomboaliases).contains(element)) {
            return "earth";
        }
        if (Arrays.asList(Commands.metalbendingaliases).contains(element)) {
            return "metal";
        }
        if (Arrays.asList(Commands.sandbendingaliases).contains(element)) {
            return "sand";
        }
        if (Arrays.asList(Commands.lavabendingaliases).contains(element)) {
            return "lava";
        }
        if (Arrays.asList(Commands.airaliases).contains(element) || Arrays.asList(Commands.aircomboaliases).contains(element)) {
            return "air";
        }
        if (Arrays.asList(Commands.spiritualprojectionaliases).contains(element)) {
            return "spiritual";
        }
        if (Arrays.asList(Commands.flightaliases).contains(element)) {
            return "flight";
        }
        if (Arrays.asList(Commands.wateraliases).contains(element) || Arrays.asList(Commands.watercomboaliases).contains(element)) {
            return "water";
        }
        if (Arrays.asList(Commands.healingaliases).contains(element)) {
            return "healing";
        }
        if (Arrays.asList(Commands.bloodaliases).contains(element)) {
            return "blood";
        }
        if (Arrays.asList(Commands.icealiases).contains(element)) {
            return "ice";
        }
        if (Arrays.asList(Commands.plantaliases).contains(element)) {
            return "plant";
        }
        if (Arrays.asList(Commands.chialiases).contains(element) || Arrays.asList(Commands.chicomboaliases).contains(element)) {
            return "chi";
        }
        return null;
    }
    
    protected boolean isNumeric(final String id) {
        final NumberFormat formatter = NumberFormat.getInstance();
        final ParsePosition pos = new ParsePosition(0);
        formatter.parse(id, pos);
        return id.length() == pos.getIndex();
    }
    
    protected List<String> getPage(final List<String> entries, final String title, int page, final boolean sort) {
        final List<String> strings = new ArrayList<String>();
        if (sort) {
            Collections.sort(entries);
        }
        if (page < 1) {
            page = 1;
        }
        if (page * 8 - 8 >= entries.size()) {
            page = Math.round((float)(entries.size() / 8)) + 1;
            if (page < 1) {
                page = 1;
            }
        }
        strings.add(String.valueOf(ChatColor.DARK_GRAY) + "- [" + String.valueOf(ChatColor.GRAY) + page + "/" + (int)Math.ceil((entries.size() + 0.0) / 8.0) + String.valueOf(ChatColor.DARK_GRAY));
        strings.add(title);
        if (entries.size() > page * 8 - 8) {
            for (int i = page * 8 - 8; i < entries.size(); ++i) {
                if (entries.get(i) != null) {
                    strings.add(entries.get(i));
                }
                if (i >= page * 8 - 1) {
                    break;
                }
            }
        }
        return strings;
    }
    
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        return new ArrayList<String>();
    }
    
    static {
        PKCommand.instances = new HashMap<String, PKCommand>();
    }
}
