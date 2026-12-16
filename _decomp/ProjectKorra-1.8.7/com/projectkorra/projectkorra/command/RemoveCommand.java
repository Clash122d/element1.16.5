// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.ArrayList;
import com.projectkorra.projectkorra.event.PlayerChangeSubElementEvent;
import org.bukkit.entity.Player;
import com.projectkorra.rpg.RPGMethods;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class RemoveCommand extends PKCommand
{
    private final String succesfullyRemovedElementSelf;
    private final String wrongElementSelf;
    private final String invalidElement;
    private final String playerOffline;
    private final String wrongElementTarget;
    private final String succesfullyRemovedElementTarget;
    private final String succesfullyRemovedElementTargetConfirm;
    private final String succesfullyRemovedAllElementsTarget;
    private final String succesfullyRemovedAllElementsTargetConfirm;
    
    public RemoveCommand() {
        super("remove", "/bending remove <Player> [Element]", ConfigManager.languageConfig.get().getString("Commands.Remove.Description"), new String[] { "remove", "rm" });
        this.succesfullyRemovedElementSelf = ConfigManager.languageConfig.get().getString("Commands.Remove.RemovedElement");
        this.succesfullyRemovedAllElementsTarget = ConfigManager.languageConfig.get().getString("Commands.Remove.Other.RemovedAllElements");
        this.succesfullyRemovedAllElementsTargetConfirm = ConfigManager.languageConfig.get().getString("Commands.Remove.Other.RemovedAllElementsConfirm");
        this.succesfullyRemovedElementTarget = ConfigManager.languageConfig.get().getString("Commands.Remove.Other.RemovedElement");
        this.succesfullyRemovedElementTargetConfirm = ConfigManager.languageConfig.get().getString("Commands.Remove.Other.RemovedElementConfirm");
        this.invalidElement = ConfigManager.languageConfig.get().getString("Commands.Remove.InvalidElement");
        this.wrongElementSelf = ConfigManager.languageConfig.get().getString("Commands.Remove.WrongElement");
        this.wrongElementTarget = ConfigManager.languageConfig.get().getString("Commands.Remove.Other.WrongElement");
        this.playerOffline = ConfigManager.languageConfig.get().getString("Commands.Remove.PlayerOffline");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 1, 2)) {
            return;
        }
        final Player player = Bukkit.getPlayer((String)args.get(0));
        if (player != null) {
            BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                GeneralMethods.createBendingPlayer(player, player.getName());
                bPlayer = BendingPlayer.getBendingPlayer(player);
            }
            if (args.size() == 2) {
                final Element e = Element.fromString(args.get(1));
                if (e != null) {
                    if (!bPlayer.hasElement(e)) {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.DARK_RED) + this.wrongElementTarget.replace("{target}", player.getName()));
                        return;
                    }
                    if (e instanceof final Element.SubElement subElement) {
                        bPlayer.removeSubElement(subElement);
                        GeneralMethods.saveSubElements(bPlayer);
                    }
                    else {
                        bPlayer.removeElement(e);
                        for (final Element.SubElement sub : Element.getSubElements(e)) {
                            bPlayer.removeSubElement(sub);
                        }
                        GeneralMethods.saveElements(bPlayer);
                        GeneralMethods.saveSubElements(bPlayer);
                    }
                    GeneralMethods.removeUnusableAbilities(player.getName());
                    GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(e.getColor()) + this.succesfullyRemovedElementTarget.replace((CharSequence)"{element}", e.getName() + e.getType().getBending()).replace((CharSequence)"{sender}", String.valueOf(ChatColor.DARK_AQUA) + sender.getName() + String.valueOf(e.getColor())));
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(e.getColor()) + this.succesfullyRemovedElementTargetConfirm.replace((CharSequence)"{element}", e.getName() + e.getType().getBending()).replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + player.getName() + String.valueOf(e.getColor())));
                    Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, player, e, PlayerChangeElementEvent.Result.REMOVE));
                }
            }
            else if (args.size() == 1) {
                bPlayer.clearAllElement();
                bPlayer.clearAllSubElements();
                GeneralMethods.saveElements(bPlayer);
                GeneralMethods.saveSubElements(bPlayer);
                GeneralMethods.removeUnusableAbilities(player.getName());
                if (GeneralMethods.hasRPG()) {
                    RPGMethods.revokeAvatar(bPlayer.getUUID());
                }
                if (!player.getName().equalsIgnoreCase(sender.getName())) {
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.YELLOW) + this.succesfullyRemovedAllElementsTargetConfirm.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + player.getName() + String.valueOf(ChatColor.YELLOW)));
                }
                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.YELLOW) + this.succesfullyRemovedAllElementsTarget.replace((CharSequence)"{sender}", String.valueOf(ChatColor.DARK_AQUA) + sender.getName() + String.valueOf(ChatColor.YELLOW)));
                Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, player, null, PlayerChangeElementEvent.Result.REMOVE));
            }
            return;
        }
        if (args.size() != 1) {
            this.help(sender, false);
            return;
        }
        final Element e2 = Element.fromString(args.get(0));
        final BendingPlayer senderBPlayer = BendingPlayer.getBendingPlayer(sender.getName());
        if (senderBPlayer != null && sender instanceof Player) {
            if (e2 != null) {
                if (e2 instanceof final Element.SubElement subElement) {
                    if (senderBPlayer.hasElement(e2, false)) {
                        senderBPlayer.removeSubElement(subElement);
                        GeneralMethods.saveSubElements(senderBPlayer);
                        GeneralMethods.removeUnusableAbilities(sender.getName());
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(e2.getColor()) + this.succesfullyRemovedElementSelf.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBending()).replace((CharSequence)"{sender}", String.valueOf(ChatColor.DARK_AQUA) + sender.getName() + String.valueOf(e2.getColor())));
                        Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeSubElementEvent(sender, player, (Element.SubElement)e2, PlayerChangeSubElementEvent.Result.REMOVE));
                    }
                    else {
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.wrongElementSelf);
                    }
                    return;
                }
                if (e2 instanceof Element) {
                    if (senderBPlayer.hasElement(e2, false)) {
                        senderBPlayer.removeElement(e2);
                        for (final Element.SubElement sub : Element.getSubElements(e2)) {
                            senderBPlayer.removeSubElement(sub);
                        }
                        GeneralMethods.saveElements(senderBPlayer);
                        GeneralMethods.saveSubElements(senderBPlayer);
                        GeneralMethods.removeUnusableAbilities(sender.getName());
                        GeneralMethods.sendBrandingMessage(sender, String.valueOf(e2.getColor()) + this.succesfullyRemovedElementSelf.replace((CharSequence)"{element}", e2.getName() + e2.getType().getBending()));
                        Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, (Player)sender, e2, PlayerChangeElementEvent.Result.REMOVE));
                        return;
                    }
                    GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.wrongElementSelf);
                }
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.invalidElement);
            }
            return;
        }
        GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerOffline);
    }
    
    public boolean hasPermission(final CommandSender sender) {
        if (sender.hasPermission("bending.admin." + this.getName())) {
            return true;
        }
        GeneralMethods.sendBrandingMessage(sender, super.noPermissionMessage);
        return false;
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 2 || !sender.hasPermission("bending.command.remove")) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        if (args.size() == 0) {
            for (final Player p : Bukkit.getOnlinePlayers()) {
                l.add(p.getName());
            }
        }
        else {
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
        return l;
    }
}
