// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.utilities.IconMenuEffects;
import org.bukkit.Color;
import org.bukkit.inventory.meta.PotionMeta;
import it.emmerrei.mycommand.utilities.GetCustomHead;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import org.bukkit.inventory.meta.ItemMeta;
import it.emmerrei.mycommand.utilities.IconMenuDefClass;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.Main;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.inventory.InventoryType;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import java.util.logging.Logger;
import it.emmerrei.mycommand.utilities.IconMenu;
import java.util.HashMap;

public class MakeIconMenu
{
    public static HashMap<String, IconMenu> menulist;
    static Logger log;
    private static HashMap<String, SkullMeta> cachedheads;
    public static HashMap<String, ItemStack> cachedOffHand;
    
    static {
        MakeIconMenu.menulist = new HashMap<String, IconMenu>();
        MakeIconMenu.log = Logger.getLogger("Minecraft");
        MakeIconMenu.cachedheads = new HashMap<String, SkullMeta>();
        MakeIconMenu.cachedOffHand = new HashMap<String, ItemStack>();
    }
    
    public static void SendMenu(final String CommandName, final Player player, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza, final Long delaytimer) {
        if (MakeIconMenu.menulist.containsKey(player.getName())) {
            MakeIconMenu.menulist.get(player.getName()).destroy();
            MakeIconMenu.menulist.remove(player.getName());
        }
        List<String> commands = new ArrayList<String>();
        String title = "MyCommand IconMenu";
        InventoryType inventory_type = InventoryType.CHEST;
        int size = 9;
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_title")) {
            title = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".iconmenu_title");
            title = ReplaceVariables.Replace(player, title, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
            if (title.length() > 32) {
                title = title.substring(0, 32);
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_size")) {
            try {
                size = Main.instance.commands_Configuration.get(Command_FileName).getInt(String.valueOf(CommandName) + ".iconmenu_size");
            }
            catch (final Exception e) {
                MakeIconMenu.log.info("[Mycmd] iconmenu_size must be an number! Fix it on command : " + CommandName + " (" + Command_FileName + ")");
                size = 45;
            }
            if (size != 9 && size != 18 && size != 27 && size != 36 && size != 45 && size != 54 && size != 63 && size != 72 && size != 81 && size != 90) {
                MakeIconMenu.log.info("[Mycmd] The size must be a multiple of 9 (9-18-27-36-45-54... (63-90 works also, but the gui is broken.))");
                size = 45;
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_commands")) {
            commands = Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CommandName) + ".iconmenu_commands");
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_type")) {
            inventory_type = InventoryType.valueOf(Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".iconmenu_type"));
            if (inventory_type.equals((Object)InventoryType.WORKBENCH)) {
                size = 10;
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_mode")) {
            final String preset_type = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".iconmenu_mode");
            if (preset_type.equalsIgnoreCase("PLAYER_LIST")) {
                final int oc = Bukkit.getOnlinePlayers().size();
                int s = 9;
                if (oc > 9) {
                    s = 18;
                }
                if (oc > 18) {
                    s = 27;
                }
                if (oc > 27) {
                    s = 36;
                }
                if (oc > 36) {
                    s = 45;
                }
                if (oc > 45) {
                    s = 54;
                }
                if (oc > 54) {
                    s = 63;
                }
                if (oc > 63) {
                    s = 72;
                }
                if (oc > 72) {
                    s = 81;
                }
                if (oc > 81) {
                    s = 90;
                }
                if (oc > 90) {
                    s = 99;
                }
                if (oc > 99) {
                    s = 108;
                }
                if (oc > 108) {
                    s = 135;
                }
                if (oc > 135) {
                    s = 162;
                }
                if (oc > 162) {
                    s = 180;
                }
                if (oc > 180) {
                    s = 207;
                }
                size = s;
            }
        }
        List<String> item_flags = new ArrayList<String>();
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_itemflags")) {
            item_flags = Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CommandName) + ".iconmenu_itemflags");
        }
        boolean allowRightClick = false;
        List<String> iconmenu_options = new ArrayList<String>();
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_options")) {
            iconmenu_options = Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CommandName) + ".iconmenu_options");
            if (iconmenu_options.contains("ALLOW_RIGHT_CLICK")) {
                allowRightClick = true;
            }
        }
        final Player fp = player;
        final String fPlayerTypedCommand = PlayerTypedCommand;
        final int flunghezza = lunghezza;
        final IconMenu tempmenu = new IconMenu(title, fp.getName(), size, inventory_type, allowRightClick, new IconMenu.OptionClickEventHandler() {
            @Override
            public void onOptionClick(final IconMenu.OptionClickEvent event) {
                if (!event.getClickType().equals((Object)ClickType.SWAP_OFFHAND)) {
                    if (event.getName().startsWith("%openiconmenu%")) {
                        final String CommandToExecute = ReplaceVariables.Replace(event.getPlayer(), event.getName(), fPlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, flunghezza, true);
                        MakeIconMenu.OpenAnotherIconMenu(fp, CommandToExecute);
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                    }
                    else if (event.getName().startsWith("$text$")) {
                        String Text = event.getName().replace("$text$", "");
                        Text = ReplaceVariables.Replace(event.getPlayer(), Text, fPlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, flunghezza, true);
                        fp.sendMessage(Text);
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                    }
                    else if (event.getName().equalsIgnoreCase("%stayopen%")) {
                        event.setWillClose(false);
                    }
                    else if (event.getName().equalsIgnoreCase("%close%")) {
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                    }
                    else if (event.getName().startsWith("%stayopen%")) {
                        String CommandToExecute = event.getName().replace("%stayopen%", "");
                        CommandToExecute = ReplaceVariables.Replace(event.getPlayer(), CommandToExecute, fPlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, flunghezza, true);
                        if (!CheckExecutionMode.isRunningAnCommand.contains(fp.getName())) {
                            CheckExecutionMode.isRunningAnCommand.add(fp.getName());
                        }
                        if (CommandToExecute.split(";").length > 1) {
                            String[] split;
                            for (int length = (split = CommandToExecute.split(";")).length, i = 0; i < length; ++i) {
                                final String command = split[i];
                                fp.chat(command);
                            }
                        }
                        else if (CommandToExecute.contains("<rightclick>")) {
                            if (event.getClickType().equals((Object)ClickType.RIGHT)) {
                                fp.chat(CommandToExecute.split("<rightclick>")[1]);
                            }
                            else {
                                fp.chat(CommandToExecute.split("<rightclick>")[0]);
                            }
                        }
                        else {
                            fp.chat(CommandToExecute);
                        }
                        if (CheckExecutionMode.isRunningAnCommand.contains(fp.getName())) {
                            CheckExecutionMode.isRunningAnCommand.remove(fp.getName());
                        }
                        event.setWillClose(false);
                    }
                    else {
                        if (!CheckExecutionMode.isRunningAnCommand.contains(fp.getName())) {
                            CheckExecutionMode.isRunningAnCommand.add(fp.getName());
                        }
                        String CommandToExecute = ReplaceVariables.Replace(event.getPlayer(), event.getName(), fPlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, flunghezza, true);
                        if (CommandToExecute.split(";").length > 1) {
                            String[] split2;
                            for (int length2 = (split2 = CommandToExecute.split(";")).length, j = 0; j < length2; ++j) {
                                String command = split2[j];
                                if (command.startsWith("$RUN_CONSOLE$")) {
                                    command = command.replace("$RUN_CONSOLE$", "");
                                    if (command.startsWith("/")) {
                                        command = command.replaceFirst("/", "");
                                    }
                                    Main.instance.RunCommandsAsConsoleSender(command);
                                }
                                else {
                                    fp.chat(command);
                                }
                            }
                        }
                        else if (CommandToExecute.startsWith("$RUN_CONSOLE$")) {
                            CommandToExecute = CommandToExecute.replace("$RUN_CONSOLE$", "");
                            if (CommandToExecute.startsWith("/")) {
                                CommandToExecute = CommandToExecute.replaceFirst("/", "");
                            }
                            Main.instance.RunCommandsAsConsoleSender(CommandToExecute);
                        }
                        else if (CommandToExecute.contains("<rightclick>")) {
                            if (event.getClickType().equals((Object)ClickType.RIGHT)) {
                                fp.chat(CommandToExecute.split("<rightclick>")[1]);
                            }
                            else {
                                fp.chat(CommandToExecute.split("<rightclick>")[0]);
                            }
                        }
                        else {
                            fp.chat(CommandToExecute);
                        }
                        if (CheckExecutionMode.isRunningAnCommand.contains(fp.getName())) {
                            CheckExecutionMode.isRunningAnCommand.remove(fp.getName());
                        }
                        event.setWillClose(true);
                        event.setWillDestroy(true);
                    }
                }
            }
        }, (Plugin)Main.instance);
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_autofill")) {
            if (inventory_type.equals((Object)InventoryType.CHEST)) {
                final String ItemName = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".iconmenu_autofill");
                ItemStack AutoFill_ITEM = null;
                String Item_Title = " ";
                String[] lore = null;
                try {
                    if (ItemName.contains(":") && ItemName.split(":").length > 0) {
                        final String s_ItemName = ItemName.split(":")[0];
                        final short itemdata = Short.valueOf(ItemName.split(":")[1]);
                        if (itemdata == 0) {
                            AutoFill_ITEM = new ItemStack(Material.getMaterial(s_ItemName), 1);
                        }
                        else {
                            AutoFill_ITEM = new ItemStack(Material.getMaterial(s_ItemName), 1, itemdata);
                        }
                        if (ItemName.split(":").length > 1) {
                            final String enchanted = ItemName.split(":")[2];
                            if (enchanted.equalsIgnoreCase("true")) {
                                final ItemMeta im = AutoFill_ITEM.getItemMeta();
                                im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                                im.addEnchant(Enchantment.FIRE_ASPECT, 1, true);
                                AutoFill_ITEM.setItemMeta(im);
                            }
                        }
                        if (ItemName.split(":").length > 2) {
                            Item_Title = ItemName.split(":")[3];
                            Item_Title = ReplaceVariables.Replace(player, Item_Title, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                        }
                        if (ItemName.split(":").length > 3) {
                            String Item_Description = ItemName.split(":")[4];
                            Item_Description = ReplaceVariables.Replace(player, Item_Description, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                            lore = new String[Item_Description.split(";").length];
                            int index = 0;
                            String[] split;
                            for (int length = (split = Item_Description.split(";")).length, k = 0; k < length; ++k) {
                                final String line = split[k];
                                lore[index] = line;
                                ++index;
                            }
                        }
                    }
                    else {
                        AutoFill_ITEM = new ItemStack(Material.getMaterial(ItemName));
                    }
                }
                catch (final Exception ex) {}
                if (AutoFill_ITEM == null) {
                    if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                        AutoFill_ITEM = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"));
                    }
                    else {
                        AutoFill_ITEM = new ItemStack(Material.WHITE_STAINED_GLASS_PANE);
                    }
                }
                for (int i = 0; i < size; ++i) {
                    if (lore != null) {
                        tempmenu.setOption(i, AutoFill_ITEM, "%stayopen%", Item_Title, lore);
                    }
                    else {
                        tempmenu.setOption(i, AutoFill_ITEM, "%stayopen%", Item_Title, new String[0]);
                    }
                }
            }
            else {
                MakeIconMenu.log.info("[Mycmd] IconMenu : You can use the autofill function only with the CHEST inventory type ");
            }
        }
        boolean using_dynamic_mode = false;
        final List<IconMenuDefClass> iconmenu_item = new ArrayList<IconMenuDefClass>();
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".iconmenu_mode")) {
            final String preset_type2 = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".iconmenu_mode");
            if (preset_type2.equalsIgnoreCase("PLAYER_LIST")) {
                String command_to_execute = "";
                if (!commands.isEmpty()) {
                    command_to_execute = commands.get(0);
                }
                int id = 0;
                for (final Player online_player : Bukkit.getOnlinePlayers()) {
                    ItemStack ITEM = new ItemStack(Material.AIR, 1);
                    if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                        ITEM = new ItemStack(Material.getMaterial("SKULL_ITEM"), 1);
                    }
                    else {
                        ITEM = new ItemStack(Material.PLAYER_HEAD, 1);
                    }
                    final SkullMeta Meta_Skull = (SkullMeta)ITEM.getItemMeta();
                    final String playername = online_player.getName();
                    if (MakeIconMenu.cachedheads.containsKey(playername)) {
                        ITEM.setItemMeta((ItemMeta)MakeIconMenu.cachedheads.get(playername));
                    }
                    else {
                        Meta_Skull.setOwner(playername);
                        ITEM.setItemMeta((ItemMeta)Meta_Skull);
                        MakeIconMenu.cachedheads.put(playername, Meta_Skull);
                    }
                    final ItemMeta im2 = ITEM.getItemMeta();
                    im2.setDisplayName(playername);
                    ITEM.setItemMeta(im2);
                    String replaced_command_to_execute = command_to_execute.replace("$playerhead", playername);
                    replaced_command_to_execute = ReplaceVariables.Replace(player, replaced_command_to_execute, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    if (id >= 204) {
                        tempmenu.setOption(id, new ItemStack(Material.BARRIER, 1), "%stayopen%", "End", " Too many players to show ");
                    }
                    else if (replaced_command_to_execute.split(":").length > 2) {
                        final String pl_command_to_execute = replaced_command_to_execute.split(":")[0];
                        final String pl_title = replaced_command_to_execute.split(":")[1];
                        final String pl_description = replaced_command_to_execute.split(":")[2];
                        final String[] pl_description_array = new String[pl_description.split(";").length];
                        int x = 0;
                        String[] split2;
                        for (int length2 = (split2 = pl_description.split(";")).length, l = 0; l < length2; ++l) {
                            final String s2 = split2[l];
                            pl_description_array[x] = s2;
                            ++x;
                        }
                        tempmenu.setOption(id, ITEM, pl_command_to_execute, pl_title, pl_description_array);
                        ++id;
                    }
                    else {
                        final String cmdtoshow = replaced_command_to_execute.replace("%openiconmenu%", "");
                        tempmenu.setOption(id, ITEM, replaced_command_to_execute, playername, "§bCommand to execute : ", " - " + cmdtoshow);
                        ++id;
                    }
                }
                MakeIconMenu.menulist.put(fp.getName(), tempmenu);
                tempmenu.open(player);
                return;
            }
            if (preset_type2.equalsIgnoreCase("DYNAMIC")) {
                using_dynamic_mode = true;
            }
        }
        boolean give_ok_for_dynamic = false;
        boolean script_skip = false;
        boolean if_returned_true = false;
        for (final String data : commands) {
            if (data.startsWith("$Script$")) {
                if (data.startsWith("$Script$%if%") || data.startsWith("$Script$%elseif%")) {
                    if (ScriptSystem.CheckScript(data, player, PlayerTypedCommand, lunghezza)) {
                        script_skip = false;
                        if_returned_true = true;
                        continue;
                    }
                    script_skip = true;
                    if_returned_true = false;
                    continue;
                }
                else {
                    if (data.startsWith("$Script$%else%")) {
                        script_skip = if_returned_true;
                        continue;
                    }
                    if (data.startsWith("$Script$%showall%")) {
                        script_skip = false;
                        continue;
                    }
                }
            }
            if (script_skip) {
                continue;
            }
            give_ok_for_dynamic = false;
            final ArrayList<ItemStack> iconmenu_itemstack = new ArrayList<ItemStack>();
            try {
                if (data.split(":").length > 4) {
                    int position = Integer.valueOf(data.split(":")[0]);
                    if (position < 0 || position > size - 1) {
                        MakeIconMenu.log.info("[MyCmd] The Item " + data.split(":")[1] + " at position " + position + " is OutOfBounds. Allowed pos: 0 to " + size);
                        position = 0;
                    }
                    String[] split3;
                    for (int length3 = (split3 = data.split(":")[1].split("<next>")).length, n = 0; n < length3; ++n) {
                        String ITEM2 = split3[n];
                        String itemname = "";
                        String SkullItemName_orPotionRGB = "Notch";
                        final HashMap<String, Integer> enchants_and_level = new HashMap<String, Integer>();
                        int level = 0;
                        int item_amount = 1;
                        try {
                            if (ITEM2.split(",").length > 1) {
                                try {
                                    item_amount = Integer.valueOf(ITEM2.split(",")[0]);
                                }
                                catch (final Exception e2) {
                                    item_amount = 1;
                                }
                                ITEM2 = ITEM2.split(",")[1];
                            }
                            int j = 0;
                            boolean addenchant = true;
                            String latest_enchant_added = "";
                            String[] split4;
                            for (int length4 = (split4 = ITEM2.split(";")).length, n2 = 0; n2 < length4; ++n2) {
                                final String s3 = split4[n2];
                                if (j == 0) {
                                    itemname = s3;
                                }
                                else if (addenchant) {
                                    enchants_and_level.put(s3, 0);
                                    latest_enchant_added = s3;
                                    addenchant = false;
                                }
                                else {
                                    level = Integer.valueOf(s3);
                                    enchants_and_level.put(latest_enchant_added, level);
                                    addenchant = true;
                                }
                                ++j;
                            }
                            if (itemname.equalsIgnoreCase("AIR")) {
                                give_ok_for_dynamic = true;
                                iconmenu_itemstack.add(new ItemStack(Material.AIR, 0));
                                continue;
                            }
                        }
                        catch (final Exception ex2) {}
                        int itemdata2 = 0;
                        int custom_model_data = 0;
                        try {
                            if (data.split(":")[2].split(";").length > 0) {
                                itemdata2 = Integer.valueOf(data.split(":")[2].split(";")[0]);
                                custom_model_data = Integer.valueOf(data.split(":")[2].split(";")[1]);
                            }
                            else {
                                itemdata2 = Integer.valueOf(data.split(":")[2]);
                            }
                        }
                        catch (final Exception ex3) {}
                        ItemStack Item_Stack = new ItemStack(Material.AIR, 0);
                        Label_3181: {
                            try {
                                if (itemname.contains("%")) {
                                    SkullItemName_orPotionRGB = itemname.split("%")[1];
                                    itemname = itemname.split("%")[0];
                                    if (itemname.equals("SKULL_ITEM")) {
                                        itemdata2 = 3;
                                    }
                                }
                                try {
                                    if (custom_model_data != 0) {
                                        if (itemdata2 == 0) {
                                            Item_Stack = new ItemStack(Material.getMaterial(itemname), item_amount);
                                        }
                                        else {
                                            Item_Stack = new ItemStack(Material.getMaterial(itemname), item_amount, (short)itemdata2);
                                        }
                                        final ItemMeta im3 = Item_Stack.getItemMeta();
                                        im3.setCustomModelData(Integer.valueOf(custom_model_data));
                                        Item_Stack.setItemMeta(im3);
                                        break Label_3181;
                                    }
                                    if (itemdata2 == 0) {
                                        Item_Stack = new ItemStack(Material.getMaterial(itemname), item_amount);
                                        break Label_3181;
                                    }
                                    Item_Stack = new ItemStack(Material.getMaterial(itemname), item_amount, (short)itemdata2);
                                }
                                catch (final Exception e3) {
                                    try {
                                        final String edit_itemname = "LEGACY_" + itemname;
                                        if (itemdata2 == 0) {
                                            Item_Stack = new ItemStack(Material.getMaterial(edit_itemname), item_amount);
                                            break Label_3181;
                                        }
                                        Item_Stack = new ItemStack(Material.getMaterial(edit_itemname), item_amount, (short)itemdata2);
                                    }
                                    catch (final Exception e4) {
                                        MakeIconMenu.log.info("[MyCmd] Err2 Impossible create this ItemStack : " + itemname + " ( " + e4 + " )");
                                    }
                                }
                            }
                            catch (final Exception e3) {
                                MakeIconMenu.log.info("[MyCmd] Err1 Impossible create this ItemStack : " + itemname + " ( " + e3 + " )");
                            }
                        }
                        if (!enchants_and_level.isEmpty()) {
                            for (final String e5 : enchants_and_level.keySet()) {
                                try {
                                    Item_Stack.addUnsafeEnchantment(Enchantment.getByName(e5), (int)enchants_and_level.get(e5));
                                }
                                catch (final Exception err) {
                                    MakeIconMenu.log.info("[MyCmd] Impossible add this enchant : " + e5 + " on this item :" + itemname);
                                }
                            }
                        }
                        String command = "Default";
                        try {
                            command = data.split(":")[3];
                        }
                        catch (final Exception e6) {
                            MakeIconMenu.log.info("[Mycmd] Fix your Itemmenu command : " + CommandName + " on command field.");
                        }
                        String displayedname = "Default";
                        try {
                            displayedname = data.split(":")[4];
                            displayedname = displayedname.split("<next>")[0];
                            displayedname = ReplaceVariables.Replace(player, displayedname, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                        }
                        catch (final Exception e7) {
                            MakeIconMenu.log.info("[Mycmd] Fix your itemmenu command : " + CommandName + " on dispayed_name field");
                        }
                        Material player_head = Material.AIR;
                        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                            player_head = Material.getMaterial("SKULL_ITEM");
                        }
                        else {
                            player_head = Material.PLAYER_HEAD;
                        }
                        if (!item_flags.isEmpty()) {
                            final ItemMeta im4 = Item_Stack.getItemMeta();
                            for (final String flag : item_flags) {
                                try {
                                    im4.addItemFlags(new ItemFlag[] { ItemFlag.valueOf(flag) });
                                }
                                catch (final Exception e8) {
                                    MakeIconMenu.log.info("[Mycmd] Can't apply this ItemFlag: " + flag + " in The IconMenu: " + CommandName);
                                }
                            }
                            Item_Stack.setItemMeta(im4);
                        }
                        final ArrayList<String> Potion_item_names_compatibility = new ArrayList<String>();
                        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                            Potion_item_names_compatibility.add("POTION");
                        }
                        else {
                            Potion_item_names_compatibility.add("POTION");
                            Potion_item_names_compatibility.add("SPLASH_POTION");
                            Potion_item_names_compatibility.add("LINGERING_POTION");
                        }
                        if (data.split(":").length > 5) {
                            String description = "Default";
                            try {
                                description = data.split(":")[5];
                                description = description.split("<next>")[0];
                            }
                            catch (final Exception e9) {
                                MakeIconMenu.log.info("[Mycmd] Fix your itemmenu command :" + CommandName + " on description field");
                            }
                            final String[] descriptionarray = new String[description.split(";").length];
                            int x2 = 0;
                            String[] split5;
                            for (int length5 = (split5 = description.split(";")).length, n3 = 0; n3 < length5; ++n3) {
                                final String s4 = split5[n3];
                                descriptionarray[x2] = s4;
                                descriptionarray[x2] = ReplaceVariables.Replace(player, descriptionarray[x2], PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                                ++x2;
                            }
                            if (Item_Stack.getType().equals((Object)player_head)) {
                                if (SkullItemName_orPotionRGB.equalsIgnoreCase("")) {
                                    SkullItemName_orPotionRGB = "Ivanpro";
                                }
                                if (SkullItemName_orPotionRGB.length() > 179) {
                                    Item_Stack = new ItemStack(GetCustomHead.createSkull(Item_Stack, SkullItemName_orPotionRGB));
                                }
                                else {
                                    final SkullMeta Meta_Skull2 = (SkullMeta)Item_Stack.getItemMeta();
                                    SkullItemName_orPotionRGB = ReplaceVariables.Replace(player, SkullItemName_orPotionRGB, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                                    if (MakeIconMenu.cachedheads.containsKey(SkullItemName_orPotionRGB)) {
                                        Item_Stack.setItemMeta((ItemMeta)MakeIconMenu.cachedheads.get(SkullItemName_orPotionRGB));
                                    }
                                    else {
                                        Meta_Skull2.setOwner(SkullItemName_orPotionRGB);
                                        Item_Stack.setItemMeta((ItemMeta)Meta_Skull2);
                                        MakeIconMenu.cachedheads.put(SkullItemName_orPotionRGB, Meta_Skull2);
                                    }
                                }
                            }
                            else if (Potion_item_names_compatibility.contains(Item_Stack.getType().name()) && !Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                                final PotionMeta pm = (PotionMeta)Item_Stack.getItemMeta();
                                int r = 255;
                                int g = 255;
                                int b = 255;
                                if (SkullItemName_orPotionRGB.split("<rgb>").length > 2) {
                                    try {
                                        r = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[0]);
                                        g = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[1]);
                                        b = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[2]);
                                    }
                                    catch (final Exception e10) {
                                        MakeIconMenu.log.info("[MyCmd] RGB Colors of the Potion ItemMenu item is invalid. Command name: " + CommandName);
                                    }
                                }
                                pm.setColor(Color.fromRGB(r, g, b));
                                Item_Stack.setItemMeta((ItemMeta)pm);
                            }
                            tempmenu.setOption(position, new ItemStack(Item_Stack), command, displayedname, descriptionarray);
                            give_ok_for_dynamic = true;
                            iconmenu_itemstack.add(new ItemStack(Item_Stack));
                        }
                        else {
                            if (Item_Stack.getType().equals((Object)player_head)) {
                                if (SkullItemName_orPotionRGB.equalsIgnoreCase("")) {
                                    SkullItemName_orPotionRGB = "Ivanpro";
                                }
                                if (SkullItemName_orPotionRGB.length() > 179) {
                                    Item_Stack = new ItemStack(GetCustomHead.createSkull(Item_Stack, SkullItemName_orPotionRGB));
                                }
                                else {
                                    final SkullMeta Meta_Skull3 = (SkullMeta)Item_Stack.getItemMeta();
                                    SkullItemName_orPotionRGB = ReplaceVariables.Replace(player, SkullItemName_orPotionRGB, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                                    if (MakeIconMenu.cachedheads.containsKey(SkullItemName_orPotionRGB)) {
                                        Item_Stack.setItemMeta((ItemMeta)MakeIconMenu.cachedheads.get(SkullItemName_orPotionRGB));
                                    }
                                    else {
                                        Meta_Skull3.setOwner(SkullItemName_orPotionRGB);
                                        Item_Stack.setItemMeta((ItemMeta)Meta_Skull3);
                                        MakeIconMenu.cachedheads.put(SkullItemName_orPotionRGB, Meta_Skull3);
                                    }
                                }
                            }
                            else if (Potion_item_names_compatibility.contains(Item_Stack.getType().name()) && !Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                                final PotionMeta pm2 = (PotionMeta)Item_Stack.getItemMeta();
                                int r2 = 255;
                                int g2 = 255;
                                int b2 = 255;
                                if (SkullItemName_orPotionRGB.split("<rgb>").length > 2) {
                                    try {
                                        r2 = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[0]);
                                        g2 = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[1]);
                                        b2 = Integer.valueOf(SkullItemName_orPotionRGB.split("<rgb>")[2]);
                                    }
                                    catch (final Exception e11) {
                                        MakeIconMenu.log.info("[MyCmd] RGB Colors of the Potion ItemMenu item is invalid. Command name: " + CommandName);
                                    }
                                }
                                pm2.setColor(Color.fromRGB(r2, g2, b2));
                                Item_Stack.setItemMeta((ItemMeta)pm2);
                            }
                            tempmenu.setOption(position, new ItemStack(Item_Stack), command, displayedname, new String[0]);
                            give_ok_for_dynamic = true;
                            iconmenu_itemstack.add(new ItemStack(Item_Stack));
                        }
                    }
                    if (!using_dynamic_mode || !give_ok_for_dynamic) {
                        continue;
                    }
                    String description2 = "";
                    try {
                        description2 = data.split(":")[5];
                    }
                    catch (final Exception ex4) {}
                    iconmenu_item.add(new IconMenuDefClass(position, iconmenu_itemstack, data.split(":")[3], data.split(":")[4], description2));
                }
                else {
                    MakeIconMenu.log.info("[Mycmd] Error while trying to parse the iconmenu at the command named : " + CommandName + " (" + Command_FileName + ")");
                }
            }
            catch (final NumberFormatException e12) {
                MakeIconMenu.log.info("[Mycmd] Error while trying to parse the iconmenu at the command named  " + CommandName + " (" + Command_FileName + ")");
            }
        }
        MakeIconMenu.cachedOffHand.put(player.getName(), player.getInventory().getItemInOffHand());
        MakeIconMenu.menulist.put(fp.getName(), tempmenu);
        tempmenu.open(player);
        if (using_dynamic_mode) {
            IconMenuEffects.RefreshGUI(iconmenu_item, player.getName(), tempmenu.getTitle(), fPlayerTypedCommand, flunghezza, delaytimer);
        }
    }
    
    public static void OpenAnotherIconMenu(final Player player, String command) {
        final String replacedcommand;
        command = (replacedcommand = command.replaceFirst("%openiconmenu%", ""));
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    if (replacedcommand.split(";").length > 1) {
                        String[] split;
                        for (int length = (split = replacedcommand.split(";")).length, i = 0; i < length; ++i) {
                            final String command = split[i];
                            player.chat(command);
                        }
                    }
                    else {
                        player.chat(replacedcommand);
                    }
                    if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                    }
                }
                catch (final Exception e) {
                    MakeIconMenu.log.severe(e.toString());
                }
            }
        }, 2L);
    }
}
