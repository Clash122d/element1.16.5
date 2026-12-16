// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import de.Keyle.MyPet.api.skill.skilltree.SkilltreeIcon;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.HumanEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.api.gui.IconMenu;
import java.util.HashMap;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandChooseSkilltree implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player player = (Player)sender;
        if (WorldGroup.getGroupByWorld(player.getWorld()).isDisabled()) {
            player.sendMessage(Translation.getString("Message.No.AllowedHere", player));
            return true;
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
            final MyPetPlayer myPetOwner = myPet.getOwner();
            if (Configuration.Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT && !myPet.getOwner().isMyPetAdmin()) {
                myPet.autoAssignSkilltree();
                sender.sendMessage(Translation.getString("Message.Command.ChooseSkilltree.AutomaticSkilltreeAssignment", myPet.getOwner()));
            }
            else if (args.length >= 1) {
                if (Configuration.Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT && !myPet.getOwner().isMyPetAdmin()) {
                    myPet.autoAssignSkilltree();
                    sender.sendMessage(Translation.getString("Message.Command.ChooseSkilltree.AutomaticSkilltreeAssignment", myPet.getOwner()));
                }
                else if (myPet.getSkilltree() != null && Configuration.Skilltree.CHOOSE_SKILLTREE_ONLY_ONCE && !myPet.getOwner().isMyPetAdmin()) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.ChooseSkilltree.OnlyOnce", myPet.getOwner()), myPet.getPetName()));
                }
                else {
                    String skilltreeName = "";
                    for (final String arg : args) {
                        skilltreeName = skilltreeName + arg + " ";
                    }
                    skilltreeName = skilltreeName.substring(0, skilltreeName.length() - 1);
                    if (MyPetApi.getSkilltreeManager().hasSkilltree(skilltreeName)) {
                        final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skilltreeName);
                        if (skilltree.getMobTypes().contains(myPet.getPetType()) && skilltree.checkRequirements(myPet)) {
                            final int requiredLevel = skilltree.getRequiredLevel();
                            if (requiredLevel > 1 && myPet.getExperience().getLevel() < requiredLevel) {
                                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skilltree.RequiresLevel.Message", player), myPet.getPetName(), requiredLevel));
                            }
                            else if (myPet.setSkilltree(skilltree, MyPetSelectSkilltreeEvent.Source.PlayerCommand)) {
                                sender.sendMessage(Util.formatText(Translation.getString("Message.Skilltree.SwitchedTo", player), Colorizer.setColors(skilltree.getDisplayName())));
                                if (!myPet.getOwner().isMyPetAdmin() || Configuration.Skilltree.SWITCH_FEE_ADMIN) {
                                    double switchPenalty = Configuration.Skilltree.SWITCH_FEE_FIXED;
                                    switchPenalty += myPet.getExperience().getExp() * Configuration.Skilltree.SWITCH_FEE_PERCENT / 100.0;
                                    if (requiredLevel > 1) {
                                        final double minExp = myPet.getExperience().getExpByLevel(requiredLevel);
                                        switchPenalty = ((myPet.getExp() - switchPenalty < minExp) ? (myPet.getExp() - minExp) : switchPenalty);
                                    }
                                    if (Configuration.LevelSystem.Experience.ALLOW_LEVEL_DOWNGRADE) {
                                        myPet.getExperience().removeExp(switchPenalty);
                                    }
                                    else {
                                        myPet.getExperience().removeCurrentExp(switchPenalty);
                                    }
                                }
                            }
                            else {
                                sender.sendMessage(Translation.getString("Message.Skilltree.NotSwitched", player));
                            }
                        }
                        else {
                            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Skilltree.CantFindSkilltree", player), skilltreeName));
                        }
                    }
                    else {
                        sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Skilltree.CantFindSkilltree", player), skilltreeName));
                    }
                }
            }
            else {
                final List<Skilltree> availableSkilltrees = new ArrayList<Skilltree>();
                for (final Skilltree skilltree2 : MyPetApi.getSkilltreeManager().getOrderedSkilltrees()) {
                    if (skilltree2.getMobTypes().contains(myPet.getPetType()) && skilltree2.checkRequirements(myPet)) {
                        availableSkilltrees.add(skilltree2);
                    }
                }
                if (availableSkilltrees.size() == 0) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.ChooseSkilltree.NoneAvailable", player), myPet.getPetName()));
                    return true;
                }
                final Map<Integer, Skilltree> skilltreeSlotMap = new HashMap<Integer, Skilltree>();
                final IconMenu menu = new IconMenu(Util.cutString(Util.formatText(Translation.getString("Message.Skilltree.Available", myPetOwner), myPet.getPetName()), 32), event -> {
                    if (myPet != myPetOwner.getMyPet()) {
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                        return;
                    }
                    else {
                        if (myPet.getSkilltree() != null && Configuration.Skilltree.CHOOSE_SKILLTREE_ONLY_ONCE && !myPet.getOwner().isMyPetAdmin()) {
                            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.ChooseSkilltree.OnlyOnce", myPet.getOwner()), myPet.getPetName()));
                        }
                        else if (skilltreeSlotMap.containsKey(event.getPosition())) {
                            final Skilltree selecedSkilltree = skilltreeSlotMap.get(event.getPosition());
                            if (selecedSkilltree != null) {
                                final int requiredLevel3 = selecedSkilltree.getRequiredLevel();
                                if (requiredLevel3 > 1 && myPet.getExperience().getLevel() < requiredLevel3) {
                                    myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skilltree.RequiresLevel.Message", myPetOwner), myPet.getPetName(), requiredLevel3));
                                }
                                else if (myPet.setSkilltree(selecedSkilltree, MyPetSelectSkilltreeEvent.Source.PlayerCommand)) {
                                    myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skilltree.SwitchedTo", myPetOwner), Colorizer.setColors(selecedSkilltree.getDisplayName())));
                                    if (!myPet.getOwner().isMyPetAdmin() || Configuration.Skilltree.SWITCH_FEE_ADMIN) {
                                        final double switchPenalty2 = Configuration.Skilltree.SWITCH_FEE_FIXED;
                                        double switchPenalty3 = switchPenalty2 + myPet.getExperience().getExp() * Configuration.Skilltree.SWITCH_FEE_PERCENT / 100.0;
                                        if (requiredLevel3 > 1) {
                                            final double minExp2 = myPet.getExperience().getExpByLevel(requiredLevel3);
                                            switchPenalty3 = ((myPet.getExp() - switchPenalty3 < minExp2) ? (myPet.getExp() - minExp2) : switchPenalty3);
                                        }
                                        if (Configuration.LevelSystem.Experience.ALLOW_LEVEL_DOWNGRADE) {
                                            myPet.getExperience().removeExp(switchPenalty3);
                                        }
                                        else {
                                            myPet.getExperience().removeCurrentExp(switchPenalty3);
                                        }
                                    }
                                }
                                else {
                                    myPet.getOwner().sendMessage(Translation.getString("Message.Skilltree.NotSwitched", myPetOwner));
                                }
                            }
                        }
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                        return;
                    }
                }, (Plugin)MyPetApi.getPlugin());
                final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
                for (int i = 0; i < availableSkilltrees.size(); ++i) {
                    final Skilltree addedSkilltree = availableSkilltrees.get(i);
                    final SkilltreeIcon icon = addedSkilltree.getIcon();
                    MaterialHolder material = itemDatabase.getByID(icon.getMaterial());
                    if (material == null) {
                        material = itemDatabase.getByID("oak_sapling");
                    }
                    final IconMenuItem option = new IconMenuItem().setMaterial(material.getMaterial()).setGlowing(icon.isGlowing()).setTitle(ChatColor.RESET + "\u2771\u2771\u2771  " + ChatColor.DARK_GREEN + Colorizer.setColors(addedSkilltree.getDisplayName()) + ChatColor.RESET + "  \u2770\u2770\u2770");
                    if (material.isLegacy()) {
                        option.setData(material.getLegacyId().getData());
                    }
                    boolean selectable = false;
                    final int requiredLevel2 = addedSkilltree.getRequiredLevel();
                    if (requiredLevel2 > 1) {
                        selectable = (myPet.getExperience().getLevel() >= addedSkilltree.getRequiredLevel());
                    }
                    final List<String> description = new ArrayList<String>();
                    if (requiredLevel2 > 1) {
                        String reqLevelMessage = ChatColor.RESET + "\u25b6\u25b6\u25b6  ";
                        if (selectable) {
                            reqLevelMessage += ChatColor.GREEN;
                        }
                        else {
                            reqLevelMessage += ChatColor.DARK_RED;
                        }
                        reqLevelMessage = reqLevelMessage + Util.formatText(Translation.getString("Message.Skilltree.RequiresLevel.Item", myPetOwner), requiredLevel2) + ChatColor.RESET + "  \u25c0\u25c0\u25c0";
                        description.add(reqLevelMessage);
                    }
                    for (final String line : addedSkilltree.getDescription()) {
                        description.add(ChatColor.RESET + Colorizer.setColors(line));
                    }
                    option.addLore(description);
                    menu.setOption(i, option);
                    skilltreeSlotMap.put(i, addedSkilltree);
                }
                menu.open((HumanEntity)player);
            }
        }
        else {
            sender.sendMessage(Translation.getString("Message.No.HasPet", player));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            if (Permissions.has(player, "MyPet.admin", false) && MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
                final List<String> skilltreeList = new ArrayList<String>();
                for (final Skilltree skilltree : MyPetApi.getSkilltreeManager().getOrderedSkilltrees()) {
                    if (skilltree.getMobTypes().contains(myPet.getPetType()) && skilltree.checkRequirements(myPet)) {
                        skilltreeList.add(skilltree.getName());
                    }
                }
                return this.filterTabCompletionResults(skilltreeList, strings[0]);
            }
        }
        return Collections.emptyList();
    }
}
