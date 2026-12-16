// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import com.projectkorra.projectkorra.object.Preset;
import java.util.Arrays;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class PresetCommand extends PKCommand
{
    private static final String[] createaliases;
    private static final String[] deletealiases;
    private static final String[] listaliases;
    private static final String[] bindaliases;
    private final String noPresets;
    private final String noPresetName;
    private final String deletePreset;
    private final String noPresetNameExternal;
    private final String bendingRemoved;
    private final String bound;
    private final String failedToBindAll;
    private final String bendingRemovedOther;
    private final String boundOtherConfirm;
    private final String succesfullyCopied;
    private final String reachedMax;
    private final String alreadyExists;
    private final String createdNewPreset;
    private final String cantEditBinds;
    
    public PresetCommand() {
        super("preset", "/bending preset <Bind/Create/Delete/List> [Preset]", ConfigManager.languageConfig.get().getString("Commands.Preset.Description"), new String[] { "preset", "presets", "pre", "set", "p" });
        this.noPresets = ConfigManager.languageConfig.get().getString("Commands.Preset.NoPresets");
        this.noPresetName = ConfigManager.languageConfig.get().getString("Commands.Preset.NoPresetName");
        this.deletePreset = ConfigManager.languageConfig.get().getString("Commands.Preset.Delete");
        this.noPresetNameExternal = ConfigManager.languageConfig.get().getString("Commands.Preset.External.NoPresetName");
        this.bendingRemoved = ConfigManager.languageConfig.get().getString("Commands.Preset.BendingPermanentlyRemoved");
        this.bound = ConfigManager.languageConfig.get().getString("Commands.Preset.SuccesfullyBound");
        this.failedToBindAll = ConfigManager.languageConfig.get().getString("Commands.Preset.FailedToBindAll");
        this.bendingRemovedOther = ConfigManager.languageConfig.get().getString("Commands.Preset.Other.BendingPermanentlyRemoved");
        this.boundOtherConfirm = ConfigManager.languageConfig.get().getString("Commands.Preset.Other.SuccesfullyBoundConfirm");
        this.succesfullyCopied = ConfigManager.languageConfig.get().getString("Commands.Preset.SuccesfullyCopied");
        this.reachedMax = ConfigManager.languageConfig.get().getString("Commands.Preset.MaxPresets");
        this.alreadyExists = ConfigManager.languageConfig.get().getString("Commands.Preset.AlreadyExists");
        this.createdNewPreset = ConfigManager.languageConfig.get().getString("Commands.Preset.Created");
        this.cantEditBinds = ConfigManager.languageConfig.get().getString("Commands.Preset.CantEditBinds");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.isPlayer(sender) || !this.correctLength(sender, args.size(), 1, 3)) {
            return;
        }
        if (MultiAbilityManager.hasMultiAbilityBound((Player)sender)) {
            GeneralMethods.sendBrandingMessage(sender, this.cantEditBinds);
            return;
        }
        final Player player = (Player)sender;
        BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            GeneralMethods.createBendingPlayer(player, player.getName());
            bPlayer = BendingPlayer.getBendingPlayer(player);
        }
        if (args.size() == 1) {
            if (!Arrays.asList(PresetCommand.listaliases).contains(args.get(0)) || !this.hasPermission(sender, "list")) {
                this.help(sender, false);
                return;
            }
            boolean firstMessage = true;
            final List<Preset> presets = Preset.presets.get(player.getUniqueId());
            final List<String> presetNames = new ArrayList<String>();
            if (presets == null || presets.isEmpty()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresets);
                return;
            }
            for (final Preset preset : presets) {
                presetNames.add(preset.getName());
            }
            for (String s : this.getPage(presetNames, String.valueOf(ChatColor.GOLD) + "Presets: ", 1, false)) {
                if (firstMessage) {
                    GeneralMethods.sendBrandingMessage(sender, s);
                    firstMessage = false;
                }
                else {
                    sender.sendMessage(String.valueOf(ChatColor.YELLOW) + s);
                }
            }
        }
        else {
            final String name = args.get(1);
            if (!Arrays.asList(PresetCommand.deletealiases).contains(args.get(0)) || !this.hasPermission(sender, "delete")) {
                if (Arrays.asList(PresetCommand.bindaliases).contains(args.get(0)) && this.hasPermission(sender, "bind")) {
                    if (args.size() < 3) {
                        boolean boundAll = false;
                        if (Preset.presetExists(player, name)) {
                            final Preset preset2 = Preset.getPreset(player, name);
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.bound.replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + preset2.getName() + String.valueOf(ChatColor.GREEN)));
                            boundAll = Preset.bindPreset(player, preset2);
                            if (!boundAll) {
                                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.failedToBindAll);
                            }
                        }
                        else if (Preset.externalPresetExists(name) && this.hasPermission(sender, "bind.external")) {
                            boundAll = Preset.bindExternalPreset(player, name);
                        }
                        else {
                            if (!Preset.externalPresetExists(name) && this.hasPermission(sender, "bind.external")) {
                                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresetNameExternal);
                                return;
                            }
                            if (bPlayer.isPermaRemoved()) {
                                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.bendingRemoved);
                                return;
                            }
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresetName);
                        }
                    }
                    else if (this.hasPermission(sender, "bind.external.assign") && Preset.externalPresetExists(name)) {
                        if (!Preset.externalPresetExists(name)) {
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresetNameExternal);
                            return;
                        }
                        final Player player2 = Bukkit.getPlayer((String)args.get(2));
                        if (player2 != null && player2.isOnline()) {
                            BendingPlayer bPlayer2 = BendingPlayer.getBendingPlayer(player2);
                            if (bPlayer2 == null) {
                                GeneralMethods.createBendingPlayer(player2, player2.getName());
                                bPlayer2 = BendingPlayer.getBendingPlayer(player2);
                            }
                            if (bPlayer2.isPermaRemoved()) {
                                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.bendingRemovedOther);
                                return;
                            }
                            final boolean boundAll2 = Preset.bindExternalPreset(player2, name);
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.boundOtherConfirm.replace((CharSequence)"{target}", String.valueOf(ChatColor.YELLOW) + player2.getName() + String.valueOf(ChatColor.GREEN)).replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + name + String.valueOf(ChatColor.GREEN) + String.valueOf(ChatColor.YELLOW)));
                            GeneralMethods.sendBrandingMessage((CommandSender)player2, String.valueOf(ChatColor.GREEN) + this.bound.replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + name + String.valueOf(ChatColor.GREEN)));
                            if (!boundAll2) {
                                GeneralMethods.sendBrandingMessage((CommandSender)player2, String.valueOf(ChatColor.RED) + this.failedToBindAll);
                            }
                        }
                        else {
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.PlayerNotFound"));
                        }
                    }
                    else if (this.hasPermission(sender, "bind.assign") && Preset.presetExists(player, name)) {
                        if (!Preset.presetExists(player, name)) {
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresetName);
                            return;
                        }
                        final Player player2 = Bukkit.getPlayer((String)args.get(2));
                        if (player2 != null && player2.isOnline()) {
                            BendingPlayer bPlayer2 = BendingPlayer.getBendingPlayer(player2);
                            if (bPlayer2 == null) {
                                GeneralMethods.createBendingPlayer(player2, player2.getName());
                                bPlayer2 = BendingPlayer.getBendingPlayer(player2);
                            }
                            if (bPlayer2.isPermaRemoved()) {
                                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.bendingRemovedOther);
                                return;
                            }
                            final Preset preset3 = Preset.getPreset(player, name);
                            final boolean boundAll3 = Preset.bindPreset(player2, preset3);
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.boundOtherConfirm.replace((CharSequence)"{target}", String.valueOf(ChatColor.YELLOW) + player2.getName() + String.valueOf(ChatColor.GREEN)).replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + name + String.valueOf(ChatColor.GREEN) + String.valueOf(ChatColor.YELLOW)));
                            GeneralMethods.sendBrandingMessage((CommandSender)player2, String.valueOf(ChatColor.GREEN) + this.succesfullyCopied.replace((CharSequence)"{target}", String.valueOf(ChatColor.YELLOW) + player.getName() + String.valueOf(ChatColor.GREEN)));
                            if (!boundAll3) {
                                GeneralMethods.sendBrandingMessage((CommandSender)player2, String.valueOf(ChatColor.RED) + this.failedToBindAll);
                            }
                        }
                        else {
                            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.PlayerNotFound"));
                        }
                    }
                }
                else if (Arrays.asList(PresetCommand.createaliases).contains(args.get(0)) && this.hasPermission(sender, "create")) {
                    final int limit = GeneralMethods.getMaxPresets(player);
                    if (Preset.presets.get(player.getUniqueId()) != null && Preset.presets.get(player.getUniqueId()).size() >= limit) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.reachedMax);
                        return;
                    }
                    if (Preset.presetExists(player, name)) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyExists);
                        return;
                    }
                    if (bPlayer == null) {
                        return;
                    }
                    final Map<Integer, String> abilities = new HashMap<Integer, String>(bPlayer.getActualAbilities());
                    final Preset preset3 = new Preset(player.getUniqueId(), name, abilities);
                    preset3.save(player);
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.createdNewPreset.replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + name + String.valueOf(ChatColor.GREEN)));
                }
                else {
                    this.help(sender, false);
                }
                return;
            }
            if (!Preset.presetExists(player, name)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPresetName);
                return;
            }
            final Preset preset4 = Preset.getPreset(player, name);
            preset4.delete();
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.deletePreset.replace((CharSequence)"{name}", String.valueOf(ChatColor.YELLOW) + preset4.getName() + String.valueOf(ChatColor.GREEN)));
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 3 || !sender.hasPermission("bending.command.preset") || !(sender instanceof Player)) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        if (args.size() == 0) {
            l.add("create");
            l.add("delete");
            l.add("list");
            l.add("bind");
            return l;
        }
        if (args.size() == 2 && Arrays.asList("delete", "d", "del", "bind", "b").contains(args.get(0).toLowerCase())) {
            final List<Preset> presets = Preset.presets.get(((Player)sender).getUniqueId());
            final List<String> presetNames = new ArrayList<String>();
            if (presets != null && presets.size() != 0) {
                for (final Preset preset : presets) {
                    presetNames.add(preset.getName());
                }
            }
            if (sender.hasPermission("bending.command.preset.bind.external") && Preset.externalPresets.keySet().size() > 0) {
                for (final String externalPreset : Preset.externalPresets.keySet()) {
                    presetNames.add(externalPreset);
                }
            }
            if (presetNames.size() == 0) {
                return new ArrayList<String>();
            }
        }
        return l;
    }
    
    static {
        createaliases = new String[] { "create", "c", "save" };
        deletealiases = new String[] { "delete", "d", "del" };
        listaliases = new String[] { "list", "l" };
        bindaliases = new String[] { "bind", "b" };
    }
}
