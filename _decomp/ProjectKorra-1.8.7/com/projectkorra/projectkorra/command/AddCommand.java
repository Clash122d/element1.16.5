// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.ArrayList;
import com.projectkorra.projectkorra.event.PlayerChangeSubElementEvent;
import java.util.Arrays;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class AddCommand extends PKCommand
{
    private final String playerNotFound;
    private final String invalidElement;
    private final String addedOtherCFW;
    private final String addedOtherAE;
    private final String addedCFW;
    private final String addedAE;
    private final String alreadyHasElementOther;
    private final String alreadyHasElement;
    private final String alreadyHasSubElementOther;
    private final String alreadyHasSubElement;
    private final String addedOtherAll;
    private final String addedAll;
    private final String alreadyHasAllElementsOther;
    private final String alreadyHasAllElements;
    
    public AddCommand() {
        super("add", "/bending add <Element/SubElement> [Player]", ConfigManager.languageConfig.get().getString("Commands.Add.Description"), new String[] { "add", "a" });
        this.playerNotFound = ConfigManager.languageConfig.get().getString("Commands.Add.PlayerNotFound");
        this.invalidElement = ConfigManager.languageConfig.get().getString("Commands.Add.InvalidElement");
        this.addedOtherCFW = ConfigManager.languageConfig.get().getString("Commands.Add.Other.SuccessfullyAddedCFW");
        this.addedOtherAE = ConfigManager.languageConfig.get().getString("Commands.Add.Other.SuccessfullyAddedAE");
        this.addedCFW = ConfigManager.languageConfig.get().getString("Commands.Add.SuccessfullyAddedCFW");
        this.addedAE = ConfigManager.languageConfig.get().getString("Commands.Add.SuccessfullyAddedAE");
        this.addedOtherAll = ConfigManager.languageConfig.get().getString("Commands.Add.Other.SuccessfullyAddedAll");
        this.addedAll = ConfigManager.languageConfig.get().getString("Commands.Add.SuccessfullyAddedAll");
        this.alreadyHasElementOther = ConfigManager.languageConfig.get().getString("Commands.Add.Other.AlreadyHasElement");
        this.alreadyHasElement = ConfigManager.languageConfig.get().getString("Commands.Add.AlreadyHasElement");
        this.alreadyHasSubElementOther = ConfigManager.languageConfig.get().getString("Commands.Add.Other.AlreadyHasSubElement");
        this.alreadyHasSubElement = ConfigManager.languageConfig.get().getString("Commands.Add.AlreadyHasSubElement");
        this.alreadyHasAllElementsOther = ConfigManager.languageConfig.get().getString("Commands.Add.Other.AlreadyHasAllElements");
        this.alreadyHasAllElements = ConfigManager.languageConfig.get().getString("Commands.Add.AlreadyHasAllElements");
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
            this.add(sender, (Player)sender, args.get(0).toLowerCase());
        }
        else if (args.size() == 2) {
            if (!this.hasPermission(sender, "others")) {
                return;
            }
            final Player player = Bukkit.getPlayer((String)args.get(1));
            if (player == null) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerNotFound);
                return;
            }
            this.add(sender, player, args.get(0).toLowerCase());
        }
    }
    
    private void add(final CommandSender sender, final Player target, final String element) {
        BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(target);
        if (bPlayer == null) {
            GeneralMethods.createBendingPlayer(target, target.getName());
            bPlayer = BendingPlayer.getBendingPlayer(target);
        }
        else if (bPlayer.isPermaRemoved()) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.Other.BendingPermanentlyRemoved"));
            return;
        }
        if (bPlayer == null) {
            return;
        }
        if (element.equalsIgnoreCase("all")) {
            final StringBuilder elements = new StringBuilder();
            boolean elementFound = false;
            final Element[] allElements = Element.getAllElements();
            for (int length = allElements.length, i = 0; i < length; ++i) {
                final Element e = allElements[i];
                if (!bPlayer.hasElement(e, false) && e != Element.AVATAR) {
                    elementFound = true;
                    bPlayer.addElement(e);
                    if (elements.length() > 1) {
                        elements.append(String.valueOf(ChatColor.YELLOW) + ", ");
                    }
                    elements.append(e.getColor()).append(e.getName());
                    bPlayer.clearAllSubElements();
                    for (final Element.SubElement sub : Element.getAllSubElements()) {
                        if (bPlayer.hasElement(sub.getParentElement(target)) && bPlayer.hasSubElementPermission(sub)) {
                            bPlayer.addSubElement(sub);
                        }
                    }
                    GeneralMethods.saveElements(bPlayer);
                    GeneralMethods.saveSubElements(bPlayer);
                    Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, target, e, PlayerChangeElementEvent.Result.ADD));
                }
            }
            if (elementFound) {
                if (!(sender instanceof Player) || !sender.equals(target)) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.YELLOW) + this.addedOtherAll.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(ChatColor.YELLOW)) + String.valueOf(elements));
                    GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(ChatColor.YELLOW) + this.addedAll + String.valueOf(elements));
                }
                else {
                    GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(ChatColor.YELLOW) + this.addedAll + String.valueOf(elements));
                }
            }
            else if (!(sender instanceof Player) || !sender.equals(target)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasAllElementsOther.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(ChatColor.RED)));
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasAllElements);
            }
            return;
        }
        Element e2 = Element.fromString(element);
        if (e2 == null) {
            e2 = Element.fromString(element);
        }
        if (e2 == Element.AVATAR) {
            this.add(sender, target, Element.AIR.getName());
            this.add(sender, target, Element.EARTH.getName());
            this.add(sender, target, Element.FIRE.getName());
            this.add(sender, target, Element.WATER.getName());
            return;
        }
        if (Arrays.asList(Element.getAllElements()).contains(e2)) {
            if (bPlayer.hasElement(e2, false)) {
                if (!(sender instanceof Player) || !sender.equals(target)) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasElementOther.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(ChatColor.RED)));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasElement);
                }
                return;
            }
            bPlayer.addElement(e2);
            bPlayer.clearAllSubElements();
            for (final Element.SubElement sub2 : Element.getAllSubElements()) {
                if (bPlayer.hasElement(sub2.getParentElement(target)) && bPlayer.hasSubElementPermission(sub2)) {
                    bPlayer.addSubElement(sub2);
                }
            }
            final ChatColor color = e2.getColor();
            if (!(sender instanceof Player) || !sender.equals(target)) {
                if (e2 != Element.AIR && e2 != Element.EARTH) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.addedOtherCFW.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color)).replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
                    GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.addedCFW.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.addedOtherAE.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color)).replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
                    GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.addedAE.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
                }
            }
            else if (e2 != Element.AIR && e2 != Element.EARTH) {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.addedCFW.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
            }
            else {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color) + this.addedAE.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBender()));
            }
            GeneralMethods.saveElements(bPlayer);
            GeneralMethods.saveSubElements(bPlayer);
            Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, target, e2, PlayerChangeElementEvent.Result.ADD));
        }
        else {
            if (!Arrays.asList(Element.getAllSubElements()).contains(e2)) {
                sender.sendMessage(String.valueOf(ChatColor.RED) + this.invalidElement);
                return;
            }
            final Element.SubElement sub3 = (Element.SubElement)e2;
            if (bPlayer.hasSubElement(sub3)) {
                if (!(sender instanceof Player) || !sender.equals(target)) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasSubElementOther.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(ChatColor.RED)));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.alreadyHasSubElement);
                }
                return;
            }
            bPlayer.addSubElement(sub3);
            final ChatColor color2 = e2.getColor();
            if (!(sender instanceof Player) || !sender.equals(target)) {
                if (e2 != Element.AIR && e2 != Element.EARTH) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.addedOtherCFW.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color2)).replace((CharSequence)"{element}", sub3.getName() + sub3.getType().getBender()));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.addedOtherAE.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(color2)).replace((CharSequence)"{element}", sub3.getName() + sub3.getType().getBender()));
                }
            }
            else if (e2 != Element.AIR && e2 != Element.EARTH) {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color2) + this.addedCFW.replace((CharSequence)"{element}", sub3.getName() + sub3.getType().getBender()));
            }
            else {
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color2) + this.addedAE.replace((CharSequence)"{element}", sub3.getName() + sub3.getType().getBender()));
            }
            GeneralMethods.saveSubElements(bPlayer);
            Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeSubElementEvent(sender, target, sub3, PlayerChangeSubElementEvent.Result.ADD));
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 2 || !sender.hasPermission("bending.command.add")) {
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
            l.add("Blood");
            l.add("Combustion");
            l.add("Flight");
            l.add("Healing");
            l.add("Ice");
            l.add("Lava");
            l.add("Lightning");
            l.add("Metal");
            l.add("Plant");
            l.add("Sand");
            l.add("Spiritual");
            for (final Element.SubElement e2 : Element.getAddonSubElements()) {
                l.add(e2.getName());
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
