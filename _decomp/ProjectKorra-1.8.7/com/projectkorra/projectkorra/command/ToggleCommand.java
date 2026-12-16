// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import com.projectkorra.projectkorra.Element;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.ChatColor;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class ToggleCommand extends PKCommand
{
    private final String toggledOffForAll;
    private final String toggleOffSelf;
    private final String toggleOnSelf;
    private final String toggleOffAll;
    private final String toggleOnAll;
    private final String toggledOffSingleElement;
    private final String toggledOnSingleElement;
    private final String wrongElementOther;
    private final String toggledOnOtherElementConfirm;
    private final String toggledOffOtherElementConfirm;
    private final String toggledOnOtherElement;
    private final String toggledOffOtherElement;
    private final String wrongElement;
    private final String notFound;
    
    public ToggleCommand() {
        super("toggle", "/bending toggle <All/Element/Player> [Player]", ConfigManager.languageConfig.get().getString("Commands.Toggle.Description"), new String[] { "toggle", "t" });
        final FileConfiguration c = ConfigManager.languageConfig.get();
        this.toggledOffForAll = c.getString("Commands.Toggle.All.ToggledOffForAll");
        this.toggleOffSelf = c.getString("Commands.Toggle.ToggledOff");
        this.toggleOnSelf = c.getString("Commands.Toggle.ToggledOn");
        this.toggleOffAll = c.getString("Commands.Toggle.All.ToggleOff");
        this.toggleOnAll = c.getString("Commands.Toggle.All.ToggleOn");
        this.toggledOffSingleElement = c.getString("Commands.Toggle.ToggleOffSingleElement");
        this.toggledOnSingleElement = c.getString("Commands.Toggle.ToggleOnSingleElement");
        this.wrongElementOther = c.getString("Commands.Toggle.Other.WrongElement");
        this.toggledOnOtherElementConfirm = c.getString("Commands.Toggle.Other.ToggledOnElementConfirm");
        this.toggledOffOtherElementConfirm = c.getString("Commands.Toggle.Other.ToggledOffElementConfirm");
        this.toggledOnOtherElement = c.getString("Commands.Toggle.Other.ToggledOnElementByOther");
        this.toggledOffOtherElement = c.getString("Commands.Toggle.Other.ToggledOffElementByOther");
        this.wrongElement = c.getString("Commands.Toggle.WrongElement");
        this.notFound = c.getString("Commands.Toggle.Other.PlayerNotFound");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.correctLength(sender, args.size(), 0, 2)) {
            return;
        }
        if (args.size() == 0) {
            if (!this.hasPermission(sender) || !this.isPlayer(sender)) {
                return;
            }
            if (Commands.isToggledForAll) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.toggledOffForAll);
                return;
            }
            BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
            if (bPlayer == null) {
                GeneralMethods.createBendingPlayer((Player)sender, sender.getName());
                bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
            }
            if (bPlayer.isToggled()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.toggleOffSelf);
                bPlayer.toggleBending();
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.toggleOnSelf);
                bPlayer.toggleBending();
            }
        }
        else if (args.size() == 1) {
            if (args.get(0).equalsIgnoreCase("all") && this.hasPermission(sender, "all")) {
                if (Commands.isToggledForAll) {
                    Commands.isToggledForAll = false;
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.GREEN) + this.toggleOnAll);
                    }
                    if (!(sender instanceof Player)) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.toggleOnAll);
                    }
                }
                else {
                    Commands.isToggledForAll = true;
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.toggleOffAll);
                    }
                    if (!(sender instanceof Player)) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.toggleOffAll);
                    }
                }
            }
            else if (sender instanceof Player && args.size() == 1 && Element.fromString(args.get(0)) != null && !(Element.fromString(args.get(0)) instanceof Element.SubElement)) {
                if (!BendingPlayer.getBendingPlayer(sender.getName()).hasElement(Element.fromString(args.get(0)))) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.wrongElement);
                    return;
                }
                final Element e = Element.fromString(args.get(0));
                final ChatColor color = (e != null) ? e.getColor() : null;
                final BendingPlayer bPlayer2 = BendingPlayer.getBendingPlayer(sender.getName());
                bPlayer2.toggleElement(e);
                if (bPlayer2.isElementToggled(e)) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.toggledOnSingleElement.replace((CharSequence)"{element}", e.getName() + ((e.getType() != null) ? e.getType().getBending() : "")));
                }
                else {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(color) + this.toggledOffSingleElement.replace((CharSequence)"{element}", e.getName() + ((e.getType() != null) ? e.getType().getBending() : "")));
                }
            }
            else {
                this.help(sender, false);
            }
        }
        else if (sender instanceof Player && args.size() == 2 && Element.fromString(args.get(0)) != null && !(Element.fromString(args.get(0)) instanceof Element.SubElement)) {
            final Player target = Bukkit.getPlayer((String)args.get(1));
            if (!this.hasAdminPermission(sender)) {
                return;
            }
            if (target == null) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.notFound);
                return;
            }
            if (!BendingPlayer.getBendingPlayer(target.getName()).hasElement(Element.fromString(args.get(0)))) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.wrongElementOther.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + target.getName() + String.valueOf(ChatColor.RED)));
                return;
            }
            final Element e2 = Element.fromString(args.get(0));
            final BendingPlayer bPlayer2 = BendingPlayer.getBendingPlayer(target.getName());
            final ChatColor color2 = (e2 != null) ? e2.getColor() : null;
            if (bPlayer2.isElementToggled(e2)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.toggledOffOtherElementConfirm.replace("{target}", target.getName()).replace((CharSequence)"{element}", e2.getName() + ((e2.getType() != null) ? e2.getType().getBending() : "")));
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color2) + this.toggledOffOtherElement.replace((CharSequence)"{element}", e2.getName() + ((e2.getType() != null) ? e2.getType().getBending() : "")).replace((CharSequence)"{sender}", String.valueOf(ChatColor.DARK_AQUA) + sender.getName()));
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(color2) + this.toggledOnOtherElementConfirm.replace("{target}", target.getName()).replace((CharSequence)"{element}", e2.getName() + ((e2.getType() != null) ? e2.getType().getBending() : "")));
                GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(color2) + this.toggledOnOtherElement.replace((CharSequence)"{element}", e2.getName() + ((e2.getType() != null) ? e2.getType().getBending() : "")).replace((CharSequence)"{sender}", String.valueOf(ChatColor.DARK_AQUA) + sender.getName()));
            }
            bPlayer2.toggleElement(e2);
        }
        else {
            this.help(sender, false);
        }
    }
    
    public boolean hasAdminPermission(final CommandSender sender) {
        if (!sender.hasPermission("bending.admin.toggle")) {
            GeneralMethods.sendBrandingMessage(sender, super.noPermissionMessage);
            return false;
        }
        return true;
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 2 || !sender.hasPermission("bending.command.toggle.others")) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        if (args.isEmpty()) {
            final List<String> elements = new ArrayList<String>();
            for (final Element e : Element.getAllElements()) {
                elements.add(e.getName());
            }
            Collections.sort(elements);
            l.add("All");
            l.addAll(elements);
        }
        else {
            for (final Player p : Bukkit.getOnlinePlayers()) {
                l.add(p.getName());
            }
        }
        return l;
    }
}
