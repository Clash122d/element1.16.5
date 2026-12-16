// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import de.Keyle.MyPet.api.util.ConfigItem;
import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.Material;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionInfo implements CommandOptionTabCompleter
{
    public static final List<String> COMMAND_OPTIONS;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin info " + ChatColor.RED + "<what info you want to see>");
            return false;
        }
        final String lowerCase = args[0].toLowerCase();
        switch (lowerCase) {
            case "item": {
                if (sender instanceof Player) {
                    ItemStack itemStack;
                    if (MyPetApi.getCompatUtil().isCompatible("1.9")) {
                        itemStack = ((Player)sender).getInventory().getItemInMainHand();
                    }
                    else {
                        itemStack = ((Player)sender).getInventory().getItemInHand();
                    }
                    sender.sendMessage("See server logs for the result.");
                    if (itemStack != null && itemStack.getType() != Material.AIR) {
                        final String itemString = MyPetApi.getPlatformHelper().itemstackToString(itemStack);
                        System.out.println("MyPet Info Item: " + itemString);
                    }
                    else {
                        System.out.println("MyPet Info Item: air");
                    }
                    break;
                }
                sender.sendMessage("You can't use this command from server console!");
                break;
            }
            case "leashitem": {
                if (args.length >= 2) {
                    try {
                        final MyPetType type = MyPetType.byName(args[1], true);
                        final ConfigItem configItem = MyPetApi.getMyPetInfo().getLeashItem(type);
                        final ItemStack configItemStack = configItem.getItem();
                        String itemString2 = "air";
                        if (configItemStack != null) {
                            itemString2 = MyPetApi.getPlatformHelper().itemstackToString(configItemStack);
                        }
                        System.out.println("MyPet Leash Item (" + type + "): " + itemString2);
                        if (sender instanceof Player) {
                            ((Player)sender).getInventory().addItem(new ItemStack[] { configItemStack });
                        }
                    }
                    catch (final MyPetTypeNotFoundException e) {
                        sender.sendMessage(Translation.getString("Message.Command.PetType.Unknown", sender));
                    }
                    break;
                }
                sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
                sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin info leashitem " + ChatColor.RED + "<pet type>");
                break;
            }
            default: {
                sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin info " + ChatColor.RED + "<what info you want to see>");
                break;
            }
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length > 2) {
            return Collections.emptyList();
        }
        return this.filterTabCompletionResults(CommandOptionInfo.COMMAND_OPTIONS, strings[1]);
    }
    
    static {
        (COMMAND_OPTIONS = new ArrayList<String>()).add("item");
        CommandOptionInfo.COMMAND_OPTIONS.add("leashitem");
    }
}
