// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import java.util.List;
import org.bukkit.Material;
import java.util.ArrayList;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.OfflinePlayer;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.logging.Logger;

public class CheckCommandCost
{
    static Logger log;
    public static boolean ALLOW_DEBT;
    
    static {
        CheckCommandCost.log = Logger.getLogger("Minecraft");
        CheckCommandCost.ALLOW_DEBT = false;
    }
    
    public static boolean CheckCost(final MyCommand command, final Player player) {
        if (command.getCost() <= 0.0) {
            return true;
        }
        if (player.hasPermission("mycommand.cost.bypass." + command.getName())) {
            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + "§aYou have bypassed the command cost for this command.", new Object[0]));
            return true;
        }
        if (!CheckCommandCost.ALLOW_DEBT && Main.instance.economy.getBalance((OfflinePlayer)player) < command.getCost()) {
            if (command.getErrorMessage() != null) {
                final String errormessage = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(String.format(errormessage, command.getCost()));
            }
            else {
                player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.ECONOMY_NO_MONEY, command.getCost()));
            }
            return false;
        }
        final EconomyResponse r = Main.instance.economy.withdrawPlayer((OfflinePlayer)player, command.getCost());
        if (r.transactionSuccess()) {
            if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".success-message")) {
                final String successmessage = ReplaceVariables.Replace(player, Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".success-message"), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(String.format(successmessage, Main.instance.economy.format(r.amount), Main.instance.economy.format(r.balance)));
            }
            else {
                player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.ECONOMY_COST, Main.instance.economy.format(r.amount), Main.instance.economy.format(r.balance)));
            }
            return true;
        }
        player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + "§6An error occured: %s", r.errorMessage));
        return false;
    }
    
    public static boolean Deposit(final Player player, final Double Amount) {
        final EconomyResponse r = Main.instance.economy.depositPlayer((OfflinePlayer)player, (double)Amount);
        if (r.transactionSuccess()) {
            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + "§eThe command has been charged back. %s re-added in your account.", Main.instance.economy.format(r.amount)));
            return true;
        }
        player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + "§6An error occured: %s", r.errorMessage));
        return false;
    }
    
    public static boolean CheckItemCost(final MyCommand command, final Player player) {
        final String itemcost_items = command.getItemCost();
        String idname = "";
        final List<String> item_list = new ArrayList<String>();
        int allow = 0;
        String[] split;
        for (int length = (split = itemcost_items.split(";")).length, k = 0; k < length; ++k) {
            final String item = split[k];
            item_list.add(item);
            try {
                idname = item.split(":")[0];
            }
            catch (final NumberFormatException e) {
                CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the material name of the 'itemcost' at " + command.getName());
                return false;
            }
            int amount = 0;
            try {
                amount = Integer.valueOf(item.split(":")[1]);
            }
            catch (final NumberFormatException e2) {
                CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the amount cost of the 'itemcost' at " + command.getName());
                return false;
            }
            String item_displayed_name = "";
            try {
                if (item.split(":").length > 2) {
                    item_displayed_name = item.split(":")[2];
                }
            }
            catch (final Exception e3) {
                CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the item displayed name of the 'itemcost' at " + command.getName());
                return false;
            }
            if (player.getInventory().contains(Material.getMaterial(idname))) {
                for (int i = 0; i <= 35; ++i) {
                    if (player.getInventory().getItem(i) != null && player.getInventory().getItem(i).getType().name().equalsIgnoreCase(idname) && player.getInventory().getItem(i).getAmount() >= amount) {
                        if (item_displayed_name == "") {
                            ++allow;
                            break;
                        }
                        if (player.getInventory().getItem(i).hasItemMeta() && player.getInventory().getItem(i).getItemMeta().getDisplayName().equalsIgnoreCase(item_displayed_name.replaceAll("&", "§"))) {
                            ++allow;
                            break;
                        }
                    }
                }
            }
        }
        if (allow >= item_list.size()) {
            int allow2 = 0;
            String[] split2;
            for (int length2 = (split2 = itemcost_items.split(";")).length, l = 0; l < length2; ++l) {
                final String item2 = split2[l];
                try {
                    idname = item2.split(":")[0];
                }
                catch (final NumberFormatException e2) {
                    CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the material name of the 'itemcost' at " + command.getName());
                    return false;
                }
                int amount2 = 0;
                try {
                    amount2 = Integer.valueOf(item2.split(":")[1]);
                }
                catch (final NumberFormatException e4) {
                    CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the amount cost of the 'itemcost' at " + command.getName());
                    return false;
                }
                String item_displayed_name2 = "";
                try {
                    if (item2.split(":").length > 2) {
                        item_displayed_name2 = item2.split(":")[2];
                    }
                }
                catch (final Exception e5) {
                    CheckCommandCost.log.info("[MYCMD] An error occurred trying to get the item displayed name of the 'itemcost' at " + command.getName());
                    return false;
                }
                if (player.getInventory().contains(Material.getMaterial(idname))) {
                    for (int j = 0; j <= 35; ++j) {
                        if (player.getInventory().getItem(j) != null && player.getInventory().getItem(j).getType().name().equalsIgnoreCase(idname) && player.getInventory().getItem(j).getAmount() >= amount2) {
                            if (item_displayed_name2 != "") {
                                if (player.getInventory().getItem(j).getItemMeta().getDisplayName().equalsIgnoreCase(item_displayed_name2.replaceAll("&", "§"))) {
                                    if (player.getInventory().getItem(j).getAmount() == amount2) {
                                        player.getInventory().clear(j);
                                        ++allow2;
                                        break;
                                    }
                                    player.getInventory().getItem(j).setAmount(player.getInventory().getItem(j).getAmount() - amount2);
                                    ++allow2;
                                    break;
                                }
                            }
                            else {
                                if (player.getInventory().getItem(j).getAmount() == amount2) {
                                    player.getInventory().clear(j);
                                    ++allow2;
                                    break;
                                }
                                player.getInventory().getItem(j).setAmount(player.getInventory().getItem(j).getAmount() - amount2);
                                ++allow2;
                                break;
                            }
                        }
                    }
                }
            }
            if (allow2++ >= item_list.size()) {
                String SuccessMessageToSend = "";
                if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".success-message")) {
                    SuccessMessageToSend = ReplaceVariables.Replace(player, Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".success-message"), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                }
                else {
                    SuccessMessageToSend = String.valueOf(Language.CHAT_PREFIX) + "§aYou have paid this command §d" + itemcost_items.toString();
                }
                player.sendMessage(SuccessMessageToSend);
                return true;
            }
        }
        String ErrorMessage = "";
        if (command.getErrorMessage() != null) {
            ErrorMessage = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        }
        else {
            ErrorMessage = String.valueOf(Language.CHAT_PREFIX) + "§cYou need §d" + itemcost_items.toString() + " §cfor use this command.";
        }
        player.sendMessage(ErrorMessage);
        return false;
    }
}
