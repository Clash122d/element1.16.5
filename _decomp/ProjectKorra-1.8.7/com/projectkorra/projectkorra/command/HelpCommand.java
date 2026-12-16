// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Collection;
import org.bukkit.entity.Player;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Arrays;
import org.bukkit.ChatColor;
import java.util.Collections;
import com.projectkorra.rpg.commands.RPGCommand;
import com.projectkorra.items.command.PKICommand;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class HelpCommand extends PKCommand
{
    private final String required;
    private final String optional;
    private final String properUsage;
    private final String learnMore;
    private final String air;
    private final String water;
    private final String earth;
    private final String fire;
    private final String chi;
    private final String avatar;
    private final String invalidTopic;
    private final String usage;
    
    public HelpCommand() {
        super("help", "/bending help <Page/Topic>", ConfigManager.languageConfig.get().getString("Commands.Help.Description"), new String[] { "help", "h" });
        this.required = ConfigManager.languageConfig.get().getString("Commands.Help.Required");
        this.optional = ConfigManager.languageConfig.get().getString("Commands.Help.Optional");
        this.properUsage = ConfigManager.languageConfig.get().getString("Commands.Help.ProperUsage");
        this.learnMore = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.LearnMore");
        this.air = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Air");
        this.water = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Water");
        this.earth = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Earth");
        this.fire = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Fire");
        this.chi = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Chi");
        this.avatar = ConfigManager.languageConfig.get().getString("Commands.Help.Elements.Avatar");
        this.invalidTopic = ConfigManager.languageConfig.get().getString("Commands.Help.InvalidTopic");
        this.usage = ConfigManager.languageConfig.get().getString("Commands.Help.Usage");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        boolean firstMessage = true;
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (args.size() == 0) {
            final List<String> strings = new ArrayList<String>();
            for (PKCommand command : HelpCommand.instances.values()) {
                if (!command.getName().equalsIgnoreCase("help") && sender.hasPermission("bending.command." + command.getName())) {
                    strings.add(command.getProperUse());
                }
            }
            if (GeneralMethods.hasItems()) {
                for (PKICommand command2 : PKICommand.instances.values()) {
                    if (sender.hasPermission("bendingitems.command." + command2.getName())) {
                        strings.add(command2.getProperUse());
                    }
                }
            }
            if (GeneralMethods.hasRPG()) {
                for (RPGCommand command3 : RPGCommand.instances.values()) {
                    if (sender.hasPermission("bending.command.rpg." + command3.getName())) {
                        strings.add(command3.getProperUse());
                    }
                }
            }
            if (GeneralMethods.hasSpirits()) {}
            Collections.sort(strings);
            Collections.reverse(strings);
            strings.add(HelpCommand.instances.get("help").getProperUse());
            Collections.reverse(strings);
            for (String s : this.getPage(strings, String.valueOf(ChatColor.GOLD) + "Commands: <" + this.required + "> [" + this.optional, 1, false)) {
                if (firstMessage) {
                    GeneralMethods.sendBrandingMessage(sender, s);
                    firstMessage = false;
                }
                else {
                    sender.sendMessage(String.valueOf(ChatColor.YELLOW) + s);
                }
            }
            return;
        }
        final String arg = args.get(0).toLowerCase();
        if (this.isNumeric(arg)) {
            final List<String> strings2 = new ArrayList<String>();
            for (final PKCommand command4 : HelpCommand.instances.values()) {
                strings2.add(command4.getProperUse());
            }
            if (GeneralMethods.hasItems()) {
                for (PKICommand command5 : PKICommand.instances.values()) {
                    if (sender.hasPermission("bendingitems.command." + command5.getName())) {
                        strings2.add(command5.getProperUse());
                    }
                }
            }
            if (GeneralMethods.hasRPG()) {
                for (RPGCommand command6 : RPGCommand.instances.values()) {
                    if (sender.hasPermission("bending.command.rpg." + command6.getName())) {
                        strings2.add(command6.getProperUse());
                    }
                }
            }
            if (GeneralMethods.hasSpirits()) {}
            for (String s2 : this.getPage(strings2, String.valueOf(ChatColor.GOLD) + "Commands: <" + this.required + "> [" + this.optional, (int)Integer.valueOf(arg), true)) {
                if (firstMessage) {
                    GeneralMethods.sendBrandingMessage(sender, s2);
                    firstMessage = false;
                }
                else {
                    sender.sendMessage(String.valueOf(ChatColor.YELLOW) + s2);
                }
            }
        }
        else if (HelpCommand.instances.containsKey(arg)) {
            HelpCommand.instances.get(arg).help(sender, true);
        }
        else if (Arrays.asList(Commands.comboaliases).contains(arg)) {
            sender.sendMessage(String.valueOf(ChatColor.GOLD) + this.properUsage.replace((CharSequence)"{command1}", String.valueOf(ChatColor.RED) + "/bending display " + arg + String.valueOf(ChatColor.GOLD)).replace((CharSequence)"{command2}", String.valueOf(ChatColor.RED) + "/bending help <Combo Name>" + String.valueOf(ChatColor.GOLD)));
        }
        else if (Arrays.asList(Commands.passivealiases).contains(arg)) {
            sender.sendMessage(String.valueOf(ChatColor.GOLD) + this.properUsage.replace((CharSequence)"{command1}", String.valueOf(ChatColor.RED) + "/bending display " + arg + String.valueOf(ChatColor.GOLD)).replace((CharSequence)"{command2}", String.valueOf(ChatColor.RED) + "/bending help <Passive Name>" + String.valueOf(ChatColor.RED)));
        }
        else if ((CoreAbility.getAbility(arg) != null && !(CoreAbility.getAbility(arg) instanceof ComboAbility) && CoreAbility.getAbility(arg).isEnabled() && !CoreAbility.getAbility(arg).isHiddenAbility()) || CoreAbility.getAbility(arg) instanceof PassiveAbility) {
            final CoreAbility ability = CoreAbility.getAbility(arg);
            final ChatColor color = ability.getElement().getColor();
            if (ability instanceof AddonAbility) {
                if (ability instanceof PassiveAbility) {
                    sender.sendMessage(String.valueOf(color) + String.valueOf(ChatColor.BOLD) + ability.getName() + String.valueOf(ChatColor.WHITE) + " (Addon Passive)");
                }
                else {
                    sender.sendMessage(String.valueOf(color) + String.valueOf(ChatColor.BOLD) + ability.getName() + String.valueOf(ChatColor.WHITE) + " (Addon)");
                }
                sender.sendMessage(String.valueOf(color) + ability.getDescription());
                if (!ability.getInstructions().isEmpty()) {
                    sender.sendMessage(String.valueOf(ChatColor.WHITE) + this.usage + ability.getInstructions());
                }
                final AddonAbility abil = (AddonAbility)CoreAbility.getAbility(arg);
                sender.sendMessage(String.valueOf(color) + "- By: " + String.valueOf(ChatColor.WHITE) + abil.getAuthor());
                sender.sendMessage(String.valueOf(color) + "- Version: " + String.valueOf(ChatColor.WHITE) + abil.getVersion());
            }
            else {
                if (ability instanceof PassiveAbility) {
                    sender.sendMessage(String.valueOf(color) + String.valueOf(ChatColor.BOLD) + ability.getName() + String.valueOf(ChatColor.WHITE) + " (Passive)");
                }
                else {
                    sender.sendMessage(String.valueOf(color) + String.valueOf(ChatColor.BOLD) + ability.getName());
                }
                sender.sendMessage(String.valueOf(color) + ability.getDescription());
                if (!ability.getInstructions().isEmpty()) {
                    sender.sendMessage(String.valueOf(ChatColor.WHITE) + this.usage + ability.getInstructions());
                }
            }
        }
        else if (Arrays.asList(Commands.airaliases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.AIR.getColor()) + this.air.replace((CharSequence)"/b display Air", String.valueOf(Element.AIR.getSubColor()) + "/b display Air" + String.valueOf(Element.AIR.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else if (Arrays.asList(Commands.wateraliases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.WATER.getColor()) + this.water.replace((CharSequence)"/b display Water", String.valueOf(Element.WATER.getSubColor()) + "/b display Water" + String.valueOf(Element.WATER.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else if (Arrays.asList(Commands.earthaliases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.EARTH.getColor()) + this.earth.replace((CharSequence)"/b display Earth", String.valueOf(Element.EARTH.getSubColor()) + "/b display Earth" + String.valueOf(Element.EARTH.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else if (Arrays.asList(Commands.firealiases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.FIRE.getColor()) + this.fire.replace((CharSequence)"/b display Fire", String.valueOf(Element.FIRE.getSubColor()) + "/b display Fire" + String.valueOf(Element.FIRE.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else if (Arrays.asList(Commands.chialiases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.CHI.getColor()) + this.chi.replace((CharSequence)"/b display Chi", String.valueOf(Element.CHI.getSubColor()) + "/b display Chi" + String.valueOf(Element.CHI.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else if (Arrays.asList(Commands.avataraliases).contains(arg)) {
            sender.sendMessage(String.valueOf(Element.AVATAR.getColor()) + this.avatar.replace((CharSequence)"/b display Avatar", String.valueOf(Element.AVATAR.getSubColor()) + "/b display Avatar" + String.valueOf(Element.AVATAR.getColor())));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.learnMore + String.valueOf(ChatColor.DARK_AQUA) + "http://projectkorra.com/");
        }
        else {
            for (String combo : ComboManager.getDescriptions().keySet()) {
                if (combo.equalsIgnoreCase(arg)) {
                    final CoreAbility ability2 = CoreAbility.getAbility(combo);
                    final ChatColor color2 = (ability2 != null) ? ability2.getElement().getColor() : null;
                    if (ability2 instanceof AddonAbility) {
                        sender.sendMessage(String.valueOf(color2) + String.valueOf(ChatColor.BOLD) + ability2.getName() + String.valueOf(ChatColor.WHITE) + " (Addon Combo)");
                        sender.sendMessage(String.valueOf(color2) + ability2.getDescription());
                        if (!ability2.getInstructions().isEmpty()) {
                            sender.sendMessage(String.valueOf(ChatColor.WHITE) + this.usage + ability2.getInstructions());
                        }
                        final AddonAbility abil2 = (AddonAbility)CoreAbility.getAbility(arg);
                        sender.sendMessage(String.valueOf(color2) + "- By: " + String.valueOf(ChatColor.WHITE) + abil2.getAuthor());
                        sender.sendMessage(String.valueOf(color2) + "- Version: " + String.valueOf(ChatColor.WHITE) + abil2.getVersion());
                    }
                    else {
                        sender.sendMessage(String.valueOf(color2) + String.valueOf(ChatColor.BOLD) + ability2.getName() + String.valueOf(ChatColor.WHITE) + " (Combo)");
                        sender.sendMessage(String.valueOf(color2) + (String)ComboManager.getDescriptions().get(combo));
                        sender.sendMessage(String.valueOf(ChatColor.WHITE) + this.usage + (String)ComboManager.getInstructions().get(combo));
                    }
                    return;
                }
            }
            sender.sendMessage(String.valueOf(ChatColor.RED) + this.invalidTopic);
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 1 || !sender.hasPermission("bending.command.help")) {
            return new ArrayList<String>();
        }
        final List<String> list = new ArrayList<String>();
        for (final Element e : Element.getAllElements()) {
            list.add(e.getName());
        }
        final List<String> abils = new ArrayList<String>();
        for (final CoreAbility coreAbil : CoreAbility.getAbilities()) {
            if (!(sender instanceof Player) && !coreAbil.isHiddenAbility() && coreAbil.isEnabled() && !abils.contains(coreAbil.getName())) {
                abils.add(coreAbil.getName());
            }
            else {
                if (!(sender instanceof Player) || coreAbil.isHiddenAbility() || !coreAbil.isEnabled() || abils.contains(coreAbil.getName())) {
                    continue;
                }
                abils.add(coreAbil.getName());
            }
        }
        Collections.sort(abils);
        list.addAll(abils);
        return list;
    }
}
