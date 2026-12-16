// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.util.Iterator;
import org.bukkit.inventory.Merchant;
import org.bukkit.Material;
import it.emmerrei.mycommand.Main;
import java.util.List;
import org.bukkit.inventory.MerchantRecipe;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.HashMap;
import java.util.logging.Logger;

public class MerchantShop
{
    static Logger log;
    public static HashMap<String, HashMap<ItemStack, String>> menu_content_and_commands;
    
    static {
        MerchantShop.log = Logger.getLogger("Minecraft");
        MerchantShop.menu_content_and_commands = new HashMap<String, HashMap<ItemStack, String>>();
    }
    
    public static void OpenMerchant(final Player player, final MyCommand command, final String PlayerTypedCommand, final int lunghezza) {
        String title = "§eMyCommand";
        if (command.getExtraFieldsString().containsKey("merchant_title")) {
            title = command.getExtraFieldsString().get("merchant_title");
            title = ReplaceVariables.Replace(player, title, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        final Merchant merchant = Bukkit.createMerchant(title);
        final List<MerchantRecipe> merchantRecipes = new ArrayList<MerchantRecipe>();
        final HashMap<ItemStack, String> ItemStack_and_Commands = new HashMap<ItemStack, String>();
        if (command.getExtraFieldsStringList().containsKey("merchant_items")) {
            for (String s : command.getExtraFieldsStringList().get("merchant_items")) {
                String commands_to_run = null;
                if (s.contains("<commands>") && Main.INVENTORY_LISTENER) {
                    commands_to_run = s.split("<commands>")[1];
                    s = s.replace("<commands>" + commands_to_run, "");
                }
                String arguments = "";
                int max_uses = 10000;
                if (s.contains("<max_uses>")) {
                    if (s.contains("<cost>")) {
                        arguments = "addItem: " + s.split("<max_uses>")[0].split("<cost>")[0];
                    }
                    else {
                        arguments = "addItem: " + s.split("<max_uses>")[0];
                    }
                    try {
                        max_uses = Integer.valueOf(s.split("<max_uses>")[1]);
                    }
                    catch (final NumberFormatException e) {
                        MerchantShop.log.info("[MyCmd] Cannot retrieve the <max_uses> value for the MERCHANT command type : " + command.getName());
                    }
                }
                else if (s.contains("<cost>")) {
                    arguments = "addItem: " + s.split("<cost>")[0];
                }
                else {
                    arguments = "addItem: " + s;
                }
                String Item_Name = "";
                if (arguments.split(":").length > 1) {
                    Item_Name = arguments.split(":")[1];
                    if (Item_Name.startsWith(" ")) {
                        Item_Name = Item_Name.replaceFirst(" ", "");
                    }
                }
                final ItemStack Item = CreateItemStack.Create(player, Item_Name, arguments);
                final MerchantRecipe recipe = new MerchantRecipe(Item, max_uses);
                recipe.setExperienceReward(false);
                if (commands_to_run != null) {
                    ItemStack_and_Commands.put(Item, commands_to_run);
                }
                if (s.contains("<cost>")) {
                    boolean skip_first = false;
                    String[] split;
                    for (int length = (split = s.split("<cost>")).length, i = 0; i < length; ++i) {
                        final String cost = split[i];
                        if (!skip_first) {
                            skip_first = true;
                        }
                        else {
                            String item_cost = cost;
                            if (cost.contains("<max_uses>")) {
                                item_cost = cost.split("<max_uses>")[0];
                            }
                            String Item_Name_cost = "";
                            if (item_cost.split(":").length > 1) {
                                Item_Name_cost = item_cost.split(":")[0];
                                if (Item_Name_cost.startsWith(" ")) {
                                    Item_Name_cost = Item_Name_cost.replaceFirst(" ", "");
                                }
                            }
                            final String args_1 = "addItem: " + item_cost;
                            final ItemStack Item_cost_1 = CreateItemStack.Create(player, Item_Name_cost, args_1);
                            try {
                                recipe.addIngredient(Item_cost_1);
                            }
                            catch (final Exception e2) {
                                MerchantShop.log.info("[MyCmd] Error on command id " + command.getName() + " Cause : " + e2.getMessage());
                            }
                        }
                    }
                }
                else {
                    recipe.addIngredient(new ItemStack(Material.EMERALD, 1));
                }
                merchantRecipes.add(recipe);
            }
            MerchantShop.menu_content_and_commands.put(player.getName(), ItemStack_and_Commands);
        }
        else {
            final MerchantRecipe recipe2 = new MerchantRecipe(new ItemStack(Material.EMERALD, 1), 10000);
            recipe2.setExperienceReward(false);
            recipe2.addIngredient(new ItemStack(Material.EMERALD, 1));
            merchantRecipes.add(recipe2);
        }
        merchant.setRecipes((List)merchantRecipes);
        player.openMerchant(merchant, true);
    }
}
