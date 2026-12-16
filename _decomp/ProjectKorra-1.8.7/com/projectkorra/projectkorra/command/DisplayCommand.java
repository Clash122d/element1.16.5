// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.ArrayList;
import java.util.Map;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.SubAbility;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.Element;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class DisplayCommand extends PKCommand
{
    private final String noCombosAvailable;
    private final String noPassivesAvailable;
    private final String invalidArgument;
    private final String playersOnly;
    private final String noAbilitiesAvailable;
    private final String noBinds;
    
    public DisplayCommand() {
        super("display", "/bending display <Element>", ConfigManager.languageConfig.get().getString("Commands.Display.Description"), new String[] { "display", "dis", "d" });
        this.noCombosAvailable = ConfigManager.languageConfig.get().getString("Commands.Display.NoCombosAvailable");
        this.noPassivesAvailable = ConfigManager.languageConfig.get().getString("Commands.Display.NoPassivesAvailable");
        this.noAbilitiesAvailable = ConfigManager.languageConfig.get().getString("Commands.Display.NoAbilitiesAvailable");
        this.invalidArgument = ConfigManager.languageConfig.get().getString("Commands.Display.InvalidArgument");
        this.playersOnly = ConfigManager.languageConfig.get().getString("Commands.Display.PlayersOnly");
        this.noBinds = ConfigManager.languageConfig.get().getString("Commands.Display.NoBinds");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (args.size() == 1) {
            String elementName = args.get(0).toLowerCase().replace("bending", "");
            if (elementName.equalsIgnoreCase("wc")) {
                elementName = "watercombo";
            }
            else if (elementName.equalsIgnoreCase("ac")) {
                elementName = "aircombo";
            }
            else if (elementName.equalsIgnoreCase("ec")) {
                elementName = "earthcombo";
            }
            else if (elementName.equalsIgnoreCase("fc")) {
                elementName = "firecombo";
            }
            else if (elementName.equalsIgnoreCase("cc")) {
                elementName = "chicombo";
            }
            else if (elementName.equalsIgnoreCase("avc")) {
                elementName = "avatarcombo";
            }
            else if (elementName.equalsIgnoreCase("wp")) {
                elementName = "waterpassive";
            }
            else if (elementName.equalsIgnoreCase("ap")) {
                elementName = "airpassive";
            }
            else if (elementName.equalsIgnoreCase("ep")) {
                elementName = "earthpassive";
            }
            else if (elementName.equalsIgnoreCase("fp")) {
                elementName = "firepassive";
            }
            else if (elementName.equalsIgnoreCase("cp")) {
                elementName = "chipassive";
            }
            else if (elementName.equalsIgnoreCase("avp")) {
                elementName = "avatarpassive";
            }
            final Element element = Element.fromString(elementName.replace("combos", "").replace("combo", "").replace("passives", "").replace("passive", ""));
            if (elementName.contains("combo")) {
                if (element == null) {
                    sender.sendMessage(String.valueOf(ChatColor.BOLD) + "Combos");
                    final Element[] allElements = Element.getAllElements();
                    for (int length = allElements.length, i = 0; i < length; ++i) {
                        final Element e = allElements[i];
                        final ChatColor color = (e != null) ? e.getColor() : null;
                        final List<String> combos = ComboManager.getCombosForElement(e);
                        for (String comboAbil : combos) {
                            ChatColor comboColor = color;
                            if (!sender.hasPermission("bending.ability." + comboAbil)) {
                                continue;
                            }
                            final CoreAbility coreAbil = CoreAbility.getAbility(comboAbil);
                            if (coreAbil != null) {
                                comboColor = coreAbil.getElement().getColor();
                            }
                            String message = String.valueOf(comboColor) + comboAbil;
                            if (coreAbil instanceof AddonAbility) {
                                message = message + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                            }
                            sender.sendMessage(message);
                        }
                    }
                    return;
                }
                final ChatColor color2 = (element != null) ? element.getColor() : null;
                final List<String> combos2 = ComboManager.getCombosForElement(element);
                if (combos2.isEmpty()) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.noCombosAvailable.replace("{element}", element.getName()));
                    return;
                }
                sender.sendMessage(String.valueOf(element.getColor()) + String.valueOf(ChatColor.BOLD) + element.getName() + element.getType().getBending() + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD) + " Combos");
                for (String comboMove : combos2) {
                    ChatColor comboColor2 = color2;
                    if (!sender.hasPermission("bending.ability." + comboMove)) {
                        continue;
                    }
                    final CoreAbility coreAbil2 = CoreAbility.getAbility(comboMove);
                    if (coreAbil2 != null) {
                        comboColor2 = coreAbil2.getElement().getColor();
                    }
                    String message2 = String.valueOf(comboColor2) + comboMove;
                    if (coreAbil2 instanceof AddonAbility) {
                        message2 = message2 + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                    }
                    sender.sendMessage(message2);
                }
                return;
            }
            else if (elementName.contains("passive")) {
                if (element == null) {
                    sender.sendMessage(String.valueOf(ChatColor.BOLD) + "Passives");
                    final Element[] allElements2 = Element.getAllElements();
                    for (int length2 = allElements2.length, j = 0; j < length2; ++j) {
                        final Element e = allElements2[j];
                        final ChatColor color = (e != null) ? e.getColor() : null;
                        final Set<String> passives = PassiveManager.getPassivesForElement(e);
                        for (String passiveAbil : passives) {
                            ChatColor passiveColor = color;
                            if (!sender.hasPermission("bending.ability." + passiveAbil)) {
                                continue;
                            }
                            final CoreAbility coreAbil = CoreAbility.getAbility(passiveAbil);
                            if (coreAbil != null) {
                                passiveColor = coreAbil.getElement().getColor();
                            }
                            String message = String.valueOf(passiveColor) + passiveAbil;
                            if (coreAbil instanceof AddonAbility) {
                                message = message + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                            }
                            sender.sendMessage(message);
                        }
                    }
                    return;
                }
                final ChatColor color2 = (element != null) ? element.getColor() : null;
                final Set<String> passives2 = PassiveManager.getPassivesForElement(element);
                if (passives2.isEmpty()) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.noPassivesAvailable.replace("{element}", element.getName()));
                    return;
                }
                sender.sendMessage(String.valueOf(element.getColor()) + String.valueOf(ChatColor.BOLD) + element.getName() + element.getType().getBending() + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD) + " Passives");
                for (String passiveAbil2 : passives2) {
                    ChatColor passiveColor2 = color2;
                    if (!sender.hasPermission("bending.ability." + passiveAbil2)) {
                        continue;
                    }
                    final CoreAbility coreAbil2 = CoreAbility.getAbility(passiveAbil2);
                    if (coreAbil2 != null) {
                        passiveColor2 = coreAbil2.getElement().getColor();
                    }
                    sender.sendMessage(String.valueOf(passiveColor2) + passiveAbil2);
                }
                return;
            }
            else if (element != null) {
                if (!(element instanceof Element.SubElement)) {
                    this.displayElement(sender, element);
                }
                else {
                    this.displaySubElement(sender, (Element.SubElement)element);
                }
            }
            else {
                final StringBuilder elements = new StringBuilder(String.valueOf(ChatColor.RED) + this.invalidArgument);
                elements.append(String.valueOf(ChatColor.WHITE) + "\nElements: ");
                final Element[] allElements3 = Element.getAllElements();
                for (int length3 = allElements3.length, k = 0; k < length3; ++k) {
                    final Element e2 = allElements3[k];
                    if (!(e2 instanceof Element.SubElement)) {
                        elements.append(String.valueOf(e2.getColor()) + e2.getName() + String.valueOf(ChatColor.WHITE) + " | ");
                    }
                }
                sender.sendMessage(elements.toString());
                final StringBuilder subelements = new StringBuilder(String.valueOf(ChatColor.WHITE) + "SubElements: ");
                final Element.SubElement[] allSubElements = Element.getAllSubElements();
                for (int length4 = allSubElements.length, l = 0; l < length4; ++l) {
                    final Element.SubElement e3 = allSubElements[l];
                    subelements.append(String.valueOf(ChatColor.WHITE) + "\n- " + String.valueOf(e3.getColor()) + e3.getName());
                }
                sender.sendMessage(subelements.toString());
            }
        }
        if (args.size() == 0) {
            if (!(sender instanceof Player)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playersOnly);
                return;
            }
            this.displayBinds(sender);
        }
    }
    
    private void displayElement(final CommandSender sender, final Element element) {
        final List<CoreAbility> abilities = CoreAbility.getAbilitiesByElement(element);
        if (abilities.isEmpty()) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.noAbilitiesAvailable.replace((CharSequence)"{element}", String.valueOf(element.getColor()) + element.getName() + String.valueOf(ChatColor.YELLOW)));
            return;
        }
        sender.sendMessage(String.valueOf(element.getColor()) + String.valueOf(ChatColor.BOLD) + element.getName() + element.getType().getBending());
        final HashSet<String> abilitiesSent = new HashSet<String>();
        for (CoreAbility ability : abilities) {
            if (!(ability instanceof SubAbility) && !(ability instanceof ComboAbility) && !ability.isHiddenAbility()) {
                if (abilitiesSent.contains(ability.getName())) {
                    continue;
                }
                if (sender instanceof Player && !GeneralMethods.canView((Player)sender, ability.getName())) {
                    continue;
                }
                String message = String.valueOf(ability.getElement().getColor()) + ability.getName();
                if (ability instanceof AddonAbility) {
                    message = message + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                }
                sender.sendMessage(message);
                abilitiesSent.add(ability.getName());
            }
        }
        if (element.equals(Element.CHI)) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + "Combos: " + String.valueOf(ChatColor.GOLD) + "/bending display ChiCombos");
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + "Passives: " + String.valueOf(ChatColor.GOLD) + "/bending display ChiPassives");
        }
        else {
            sender.sendMessage(String.valueOf(element.getSubColor()) + "Combos: " + String.valueOf(element.getColor()) + "/bending display " + element.getName() + "Combos");
            sender.sendMessage(String.valueOf(element.getSubColor()) + "Passives: " + String.valueOf(element.getColor()) + "/bending display " + element.getName() + "Passives");
            final Element.SubElement[] subElements = Element.getSubElements(element);
            for (int length = subElements.length, i = 0; i < length; ++i) {
                final Element.SubElement sub = subElements[i];
                if (sender.hasPermission("bending." + element.getName().toLowerCase() + "." + sub.getName().toLowerCase())) {
                    sender.sendMessage(String.valueOf(sub.getColor()) + sub.getName() + " abilities: " + String.valueOf(element.getColor()) + "/bending display " + sub.getName());
                }
            }
        }
    }
    
    private void displaySubElement(final CommandSender sender, final Element.SubElement element) {
        final List<CoreAbility> abilities = CoreAbility.getAbilitiesByElement(element);
        if (abilities.isEmpty() && element != null) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.noAbilitiesAvailable.replace((CharSequence)"{element}", String.valueOf(element.getColor()) + element.getName() + String.valueOf(ChatColor.YELLOW)));
            return;
        }
        sender.sendMessage(String.valueOf(element.getColor()) + String.valueOf(ChatColor.BOLD) + element.getName() + element.getType().getBending());
        final HashSet<String> abilitiesSent = new HashSet<String>();
        for (CoreAbility ability : abilities) {
            if (!ability.isHiddenAbility()) {
                if (abilitiesSent.contains(ability.getName())) {
                    continue;
                }
                if (sender instanceof Player && !GeneralMethods.canView((Player)sender, ability.getName())) {
                    continue;
                }
                String message = String.valueOf(element.getColor()) + ability.getName();
                if (ability instanceof AddonAbility) {
                    message = message + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                }
                sender.sendMessage(message);
                abilitiesSent.add(ability.getName());
            }
        }
        sender.sendMessage(String.valueOf(element.getParentElement().getColor()) + "Passives: " + String.valueOf(element.getColor()) + "/bending display " + element.getName() + "Passives");
    }
    
    private void displayBinds(final CommandSender sender) {
        BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
        if (bPlayer == null) {
            GeneralMethods.createBendingPlayer((Player)sender, sender.getName());
            bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
        }
        final Map<Integer, String> abilities = bPlayer.getAbilities();
        if (abilities.isEmpty()) {
            sender.sendMessage(String.valueOf(ChatColor.RED) + this.noBinds);
            return;
        }
        sender.sendMessage(String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD) + "Abilities");
        for (int i = 1; i <= 9; ++i) {
            final String ability = abilities.get(i);
            final CoreAbility coreAbil = CoreAbility.getAbility(ability);
            if (coreAbil != null && !ability.equalsIgnoreCase("null")) {
                String message = i + ". " + String.valueOf(coreAbil.getElement().getColor()) + ability;
                if (coreAbil instanceof AddonAbility) {
                    message = message + String.valueOf(ChatColor.WHITE) + String.valueOf(ChatColor.BOLD);
                }
                sender.sendMessage(message);
            }
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 1 || !sender.hasPermission("bending.command.display")) {
            return new ArrayList<String>();
        }
        final List<String> list = new ArrayList<String>();
        list.add("Air");
        list.add("Earth");
        list.add("Fire");
        list.add("Water");
        list.add("Chi");
        for (final Element e : Element.getAddonElements()) {
            list.add(e.getName());
        }
        list.add("Bloodbending");
        list.add("Combustion");
        list.add("Flight");
        list.add("Healing");
        list.add("Ice");
        list.add("Lava");
        list.add("Lightning");
        list.add("Metal");
        list.add("Plantbending");
        list.add("Sand");
        list.add("Spiritual");
        for (final Element.SubElement se : Element.getAddonSubElements()) {
            list.add(se.getName());
        }
        list.add("AirCombos");
        list.add("EarthCombos");
        list.add("FireCombos");
        list.add("WaterCombos");
        list.add("ChiCombos");
        list.add("Avatar");
        list.add("AirPassives");
        list.add("EarthPassives");
        list.add("FirePassives");
        list.add("WaterPassives");
        list.add("ChiPassives");
        return list;
    }
}
