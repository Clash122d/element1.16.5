// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities.anvilgui;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.util.ArrayList;
import it.emmerrei.mycommand.commands.mycmd.MyCmdGUI;
import it.emmerrei.mycommand.utilities.IconMenu;
import it.emmerrei.mycommand.execute.types.MakeIconMenu;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.HashMap;
import java.util.logging.Logger;

public class CreateAndOpen
{
    static Logger log;
    static HashMap<String, List<String>> player_commands;
    
    static {
        CreateAndOpen.log = Logger.getLogger("Minecraft");
        CreateAndOpen.player_commands = new HashMap<String, List<String>>();
    }
    
    public static void CreateGUI(final Player Senderplayer, final MyCommand command, final String PlayerTypedCommand, final int lunghezza) {
        if (MakeIconMenu.menulist.containsKey(Senderplayer.getName())) {
            MakeIconMenu.menulist.get(Senderplayer.getName()).destroy();
        }
        if (MyCmdGUI.menulist.containsKey(Senderplayer.getName())) {
            MyCmdGUI.menulist.get(Senderplayer.getName()).destroy();
        }
        if (CreateAndOpen.player_commands.containsKey(Senderplayer.getName())) {
            CreateAndOpen.player_commands.remove(Senderplayer.getName());
        }
        String title = "MyCommand";
        String slot_text = "Insert your text here";
        String left_item = "PAPER";
        String right_item = "AIR";
        List<String> commands = new ArrayList<String>();
        if (command.getExtraFieldsString().containsKey("anvil_title")) {
            title = command.getExtraFieldsString().get("anvil_title");
            title = ReplaceVariables.Replace(Senderplayer, title, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        if (command.getExtraFieldsString().containsKey("anvil_slot_text")) {
            slot_text = command.getExtraFieldsString().get("anvil_slot_text");
            slot_text = ReplaceVariables.Replace(Senderplayer, slot_text, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        if (command.getExtraFieldsString().containsKey("anvil_left_item")) {
            left_item = command.getExtraFieldsString().get("anvil_left_item");
            left_item = ReplaceVariables.Replace(Senderplayer, left_item, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        if (command.getExtraFieldsString().containsKey("anvil_right_item")) {
            right_item = command.getExtraFieldsString().get("anvil_right_item");
            right_item = ReplaceVariables.Replace(Senderplayer, right_item, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        if (command.getExtraFieldsStringList().containsKey("anvil_commands")) {
            commands = command.getExtraFieldsStringList().get("anvil_commands");
        }
        else {
            commands.add("$text$There is not command set-up to run.");
        }
        CreateAndOpen.player_commands.put(Senderplayer.getName(), commands);
        new AnvilGUI.Builder().onClick((slot, stateSnapshot) -> {
            final Player player = stateSnapshot.getPlayer();
            final String text = stateSnapshot.getText();
            CreateAndOpen.player_commands.get(player.getName()).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String anvil_commands = iterator.next();
                final String message = anvil_commands.replace("$output", text);
                if (anvil_commands.startsWith("%openiconmenu%")) {
                    final String message2 = ReplaceVariables.Replace(player, message, commandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza_comando, true);
                    MakeIconMenu.OpenAnotherIconMenu(player, message2);
                }
                else if (anvil_commands.startsWith("$text$")) {
                    final String message3 = message.replace("$text$", "");
                    final String message4 = ReplaceVariables.Replace(player, message3, commandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza_comando, true);
                    player.sendMessage(message4);
                }
                else {
                    final String message5 = ReplaceVariables.Replace(player, message, commandTypedinChat, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza_comando, true);
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    player.chat(message5);
                    if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                    }
                    else {
                        continue;
                    }
                }
            }
            return AnvilGUI.Response.close();
        }).preventClose().text(slot_text).itemLeft(new ItemStack(Material.IRON_SWORD)).itemRight(new ItemStack(Material.IRON_SWORD)).title(title).plugin((Plugin)Main.instance).open(Senderplayer);
    }
    
    public static ItemStack CreateIS(final String item_name) {
        ItemStack is = new ItemStack(Material.PAPER);
        try {
            final String material_name = item_name.split(":")[0];
            int amount = 1;
            if (item_name.split(":").length > 0) {
                amount = Integer.valueOf(item_name.split(":")[1]);
            }
            if (amount < 1) {
                amount = 1;
            }
            boolean enchanted = false;
            if (item_name.split(":").length > 1 && item_name.split(":")[2].equalsIgnoreCase("true")) {
                enchanted = true;
            }
            is = new ItemStack(Material.getMaterial(material_name), amount);
            if (enchanted) {
                is.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
                final ItemMeta im = is.getItemMeta();
                im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
                is.setItemMeta(im);
            }
            final List<String> lore = new ArrayList<String>();
            if (item_name.split(":").length > 2) {
                final ItemMeta im2 = is.getItemMeta();
                String[] split;
                for (int length = (split = item_name.split(":")[3].split(";")).length, i = 0; i < length; ++i) {
                    final String s = split[i];
                    lore.add(s);
                }
                im2.setLore((List)lore);
                is.setItemMeta(im2);
            }
        }
        catch (final Exception e) {
            System.out.print("[MyCmd] Error occurred " + e.getCause());
            is = new ItemStack(Material.PAPER);
        }
        return is;
    }
}
