// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteArrayDataOutput;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.PlayerChangeSubElementEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteStreams;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.TimeUtil;
import java.util.Arrays;
import com.projectkorra.projectkorra.Element;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class ChooseCommand extends PKCommand
{
    private final String invalidElement;
    private final String playerNotFound;
    private final String onCooldown;
    private final String chosenCFW;
    private final String chosenAE;
    private final String chosenOtherCFW;
    private final String chosenOtherAE;
    private final String chooseAlready;
    private final String chooseElementAir;
    private final String chooseElementEarth;
    private final String chooseElementWater;
    private final String chooseElementFire;
    private final long cooldown;
    
    public ChooseCommand() {
        super("choose", "/bending choose <Element> [Player]", ConfigManager.languageConfig.get().getString("Commands.Choose.Description"), new String[] { "choose", "ch" });
        this.playerNotFound = ConfigManager.languageConfig.get().getString("Commands.Choose.PlayerNotFound");
        this.invalidElement = ConfigManager.languageConfig.get().getString("Commands.Choose.InvalidElement");
        this.onCooldown = ConfigManager.languageConfig.get().getString("Commands.Choose.OnCooldown");
        this.chosenCFW = ConfigManager.languageConfig.get().getString("Commands.Choose.SuccessfullyChosenCFW");
        this.chosenAE = ConfigManager.languageConfig.get().getString("Commands.Choose.SuccessfullyChosenAE");
        this.chosenOtherCFW = ConfigManager.languageConfig.get().getString("Commands.Choose.Other.SuccessfullyChosenCFW");
        this.chosenOtherAE = ConfigManager.languageConfig.get().getString("Commands.Choose.Other.SuccessfullyChosenAE");
        this.chooseAlready = ConfigManager.languageConfig.get().getString("Commands.Choose.Already");
        this.chooseElementAir = ConfigManager.languageConfig.get().getString("Commands.Choose.Element.Air");
        this.chooseElementEarth = ConfigManager.languageConfig.get().getString("Commands.Choose.Element.Earth");
        this.chooseElementWater = ConfigManager.languageConfig.get().getString("Commands.Choose.Element.Water");
        this.chooseElementFire = ConfigManager.languageConfig.get().getString("Commands.Choose.Element.Fire");
        this.cooldown = ConfigManager.defaultConfig.get().getLong("Properties.ChooseCooldown");
    }
    
    public static boolean isVowel(final char c) {
        return "AEIOUaeiou".indexOf(c) != -1;
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.correctLength(sender, args.size(), 1, 2)) {
            return;
        }
        if (args.size() == 1) {
            if (!this.hasPermission(sender) || !this.isPlayer(sender)) {
                return;
            }
            BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
            if (bPlayer == null) {
                GeneralMethods.createBendingPlayer((Player)sender, sender.getName());
                bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
            }
            if (bPlayer.isPermaRemoved()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.BendingPermanentlyRemoved"));
                return;
            }
            if (!bPlayer.getElements().isEmpty() && !sender.hasPermission("bending.command.rechoose")) {
                final List<Element> elements = bPlayer.getElements();
                String elementName = this.chooseElementAir;
                if (elements.contains(Element.EARTH)) {
                    elementName = this.chooseElementEarth;
                }
                else if (elements.contains(Element.WATER)) {
                    elementName = this.chooseElementWater;
                }
                else if (elements.contains(Element.FIRE)) {
                    elementName = this.chooseElementFire;
                }
                GeneralMethods.sendBrandingMessage(sender, this.chooseAlready.replace("{ELEMENT}", elementName));
                return;
            }
            final String element = getElement(args);
            final Element targetElement = Element.getElement(element);
            if (Arrays.asList(Element.getAllElements()).contains(targetElement)) {
                if (!this.hasPermission(sender, element)) {
                    return;
                }
                if (bPlayer.isOnCooldown("ChooseElement")) {
                    if (!sender.hasPermission("bending.choose.ignorecooldown") && !sender.hasPermission("bending.admin.choose")) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.onCooldown.replace("%cooldown%", TimeUtil.formatTime(bPlayer.getCooldown("ChooseElement"))));
                        return;
                    }
                    bPlayer.removeCooldown("ChooseElement");
                }
                this.add(sender, (Player)sender, targetElement);
                if (sender.hasPermission("bending.choose.ignorecooldown") || sender.hasPermission("bending.admin.choose")) {
                    return;
                }
                bPlayer.addCooldown("ChooseElement", this.cooldown);
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.invalidElement);
            }
        }
        else if (args.size() == 2) {
            if (!sender.hasPermission("bending.admin.choose")) {
                GeneralMethods.sendBrandingMessage(sender, super.noPermissionMessage);
                return;
            }
            final Player target = ProjectKorra.plugin.getServer().getPlayer((String)args.get(1));
            if (target == null || !target.isOnline()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerNotFound);
                return;
            }
            final String element = getElement(args);
            final Element targetElement = Element.getElement(element);
            if (Arrays.asList(Element.getAllElements()).contains(targetElement) && targetElement != Element.AVATAR) {
                this.add(sender, target, targetElement);
                if (target.hasPermission("bending.choose.ignorecooldown") || target.hasPermission("bending.admin.choose")) {
                    return;
                }
                final BendingPlayer bPlayer2 = BendingPlayer.getBendingPlayer(target);
                if (bPlayer2 != null) {
                    bPlayer2.addCooldown("ChooseElement", this.cooldown);
                }
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.invalidElement);
            }
        }
    }
    
    private static String getElement(final List<String> args) {
        String element = args.get(0).toLowerCase();
        if (element.equalsIgnoreCase("a")) {
            element = "air";
        }
        else if (element.equalsIgnoreCase("e")) {
            element = "earth";
        }
        else if (element.equalsIgnoreCase("f")) {
            element = "fire";
        }
        else if (element.equalsIgnoreCase("w")) {
            element = "water";
        }
        else if (element.equalsIgnoreCase("c")) {
            element = "chi";
        }
        return element;
    }
    
    private void add(final CommandSender sender, final Player target, final Element element) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(target);
        if (bPlayer == null) {
            return;
        }
        if (element == Element.WATER || element == Element.EARTH || element == Element.FIRE || element == Element.AIR) {
            final ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF("pkskinset");
            out.writeUTF(target.getName());
            out.writeUTF(element.getName());
            target.sendPluginMessage((Plugin)ProjectKorra.plugin, "BungeeCord", out.toByteArray());
        }
        if (element instanceof final Element.SubElement sub) {
            bPlayer.addSubElement(sub);
            final ChatColor color = sub.getColor();
            if (!(sender instanceof Player) || !sender.equals(target)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.chosenOtherCFW.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color)).replace((CharSequence)"{element}", sub.getName() + sub.getType().getBender()));
            }
            else {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.chosenCFW.replace((CharSequence)"{element}", sub.getName() + sub.getType().getBender()));
            }
            GeneralMethods.saveSubElements(bPlayer);
            Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeSubElementEvent(sender, target, sub, PlayerChangeSubElementEvent.Result.CHOOSE));
        }
        else {
            bPlayer.setElement(element);
            bPlayer.clearAllSubElements();
            for (final Element.SubElement sub2 : Element.getAllSubElements()) {
                if (bPlayer.hasElement(sub2.getParentElement(target)) && sub2.isDefaultElement()) {
                    bPlayer.addSubElement(sub2);
                }
            }
            final ChatColor color = (element != null) ? element.getColor() : ChatColor.WHITE;
            if (!(sender instanceof Player) || !sender.equals(target)) {
                if (element != Element.AIR && element != Element.EARTH) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.chosenOtherCFW.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color)).replace((CharSequence)"{element}", element.getName() + element.getType().getBender()));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.chosenOtherAE.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color)).replace((CharSequence)"{element}", element.getName() + element.getType().getBender()));
                }
            }
            else if (element != Element.AIR && element != Element.EARTH) {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.chosenCFW.replace((CharSequence)"{element}", element.getName() + element.getType().getBender()));
            }
            else {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.chosenAE.replace((CharSequence)"{element}", element.getName() + element.getType().getBender()));
            }
            GeneralMethods.saveElements(bPlayer);
            GeneralMethods.saveSubElements(bPlayer);
            Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, target, element, PlayerChangeElementEvent.Result.CHOOSE));
        }
        GeneralMethods.removeUnusableAbilities(target.getName());
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 2 || !sender.hasPermission("bending.command.choose")) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        if (args.isEmpty()) {
            l.add("Air");
            l.add("Earth");
            l.add("Fire");
            l.add("Water");
            l.add("Chi");
            for (final Element e : Element.getAddonElements()) {
                l.add(e.getName());
            }
        }
        else {
            for (final Player p : Bukkit.getOnlinePlayers()) {
                l.add(p.getName());
            }
        }
        return l;
    }
}
