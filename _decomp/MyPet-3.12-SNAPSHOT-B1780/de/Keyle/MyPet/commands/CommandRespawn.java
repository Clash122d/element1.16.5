// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandRespawn implements CommandTabCompleter
{
    private static List<String> optionsList;
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player petOwner = (Player)sender;
        if (WorldGroup.getGroupByWorld(petOwner.getWorld()).isDisabled()) {
            petOwner.sendMessage(Translation.getString("Message.No.AllowedHere", petOwner));
            return true;
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
            if (!MyPetApi.getHookHelper().isEconomyEnabled() || !Permissions.has(petOwner, "MyPet.command.respawn")) {
                myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", petOwner));
                return true;
            }
            final double costs = myPet.getRespawnTime() * Configuration.Respawn.COSTS_FACTOR + Configuration.Respawn.COSTS_FIXED;
            if (args.length == 0) {
                String costsString;
                if (myPet.getStatus() != MyPet.PetState.Dead) {
                    costsString = "-";
                }
                else {
                    costsString = costs + " " + MyPetApi.getHookHelper().getEconomy().currencyNameSingular();
                }
                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.Show", petOwner), myPet.getPetName(), costsString, (myPet.getOwner().hasAutoRespawnEnabled() ? ChatColor.GREEN : ChatColor.RED).toString()));
                myPet.getOwner().sendMessage(Translation.getString("Message.Command.Respawn.Show.Pay", petOwner));
                return true;
            }
            if (args[0].equalsIgnoreCase("AUTO")) {
                if (args.length >= 2) {
                    if (Util.isInt(args[1])) {
                        myPet.getOwner().setAutoRespawnMin(Integer.parseInt(args[1]));
                        myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.AutoMin", petOwner), args[1]));
                    }
                }
                else {
                    myPet.getOwner().setAutoRespawnEnabled(!myPet.getOwner().hasAutoRespawnEnabled());
                    myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.Auto", petOwner), Translation.getString("Name." + (myPet.getOwner().hasAutoRespawnEnabled() ? "Enabled" : "Disabled"), petOwner)));
                }
            }
            else if (args[0].equalsIgnoreCase("pay")) {
                if (myPet.getStatus() == MyPet.PetState.Dead) {
                    if (MyPetApi.getHookHelper().getEconomy().canPay(myPet.getOwner(), costs)) {
                        MyPetApi.getHookHelper().getEconomy().pay(myPet.getOwner(), costs);
                        myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.Paid", petOwner), myPet.getPetName(), costs + " " + MyPetApi.getHookHelper().getEconomy().currencyNameSingular()));
                        myPet.setRespawnTime(0);
                    }
                    else {
                        myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.NoMoney", petOwner), myPet.getPetName(), costs + " " + MyPetApi.getHookHelper().getEconomy().currencyNameSingular()));
                    }
                }
                else {
                    myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", petOwner));
                }
            }
            else if (args[0].equalsIgnoreCase("show")) {
                String costsString;
                if (myPet.getStatus() != MyPet.PetState.Dead) {
                    costsString = "-";
                }
                else {
                    costsString = costs + " " + MyPetApi.getHookHelper().getEconomy().currencyNameSingular();
                }
                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.Show", petOwner), myPet.getPetName(), costsString, (myPet.getOwner().hasAutoRespawnEnabled() ? ChatColor.GREEN : ChatColor.RED).toString()));
                myPet.getOwner().sendMessage(Translation.getString("Message.Command.Respawn.Show.Pay", petOwner));
            }
        }
        else {
            sender.sendMessage(Translation.getString("Message.No.HasPet", petOwner));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1) {
            return this.filterTabCompletionResults(CommandRespawn.optionsList, strings[0]);
        }
        return Collections.emptyList();
    }
    
    static {
        (CommandRespawn.optionsList = new ArrayList<String>()).add("show");
        CommandRespawn.optionsList.add("pay");
        CommandRespawn.optionsList.add("auto");
    }
}
