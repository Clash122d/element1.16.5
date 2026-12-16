// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import java.util.List;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.LoadCommands;
import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import net.md_5.bungee.api.chat.BaseComponent;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import it.emmerrei.mycommand.Main;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.logging.Logger;

public class Book
{
    static Logger log;
    
    static {
        Book.log = Logger.getLogger("Minecraft");
    }
    
    public static void MakeBook(final MyCommand command, final Player player, final String CommandTypedinChat, final int lunghezza, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE) {
        final ItemStack libro = new ItemStack(Material.WRITTEN_BOOK, 1);
        final BookMeta bm = (BookMeta)libro.getItemMeta();
        boolean givebook = false;
        String book_title = "MyCommand";
        String book_author = "emmerrei";
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".book_title")) {
            book_title = Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".book_title");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".book_author")) {
            book_author = Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".book_author");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".book_add_to_inventory")) {
            givebook = Main.instance.commands_Configuration.get(command.getFileName()).getBoolean(String.valueOf(command.getName()) + ".book_add_to_inventory");
        }
        try {
            book_author = ReplaceVariables.Replace(player, book_author, CommandTypedinChat, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            book_title = ReplaceVariables.Replace(player, book_title, CommandTypedinChat, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            bm.setAuthor(book_author);
            bm.setTitle(book_title);
            for (String page : command.getText()) {
                if (command.getTypes().contains(CommandsType.RAW_BOOK)) {
                    page = ReplaceVariables.Replace(player, page, CommandTypedinChat, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    page = page.replaceAll("<br>", "\n");
                    final BaseComponent[] bc = RawText.sendRaw(player, page, PLACEHOLDERS_REPLACE_MODE, false, false);
                    bm.spigot().addPage(new BaseComponent[][] { bc });
                }
                else {
                    page = ReplaceVariables.Replace(player, page, CommandTypedinChat, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
                    bm.addPage(new String[] { page });
                }
            }
            libro.setItemMeta((ItemMeta)bm);
            player.openBook(libro);
            if (givebook) {
                player.getInventory().addItem(new ItemStack[] { libro });
            }
        }
        catch (final Exception e) {
            Book.log.info("[MyCmd] An error occurred while generating the book at command " + command.getName());
            try {
                bm.setAuthor("emmerrei");
                bm.setTitle("MyCommand");
                bm.addPage(new String[] { "Check your config file!" });
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void CreateABookFromACommand(final Player player, final String cmd_name, final String type) {
        int numerocomando = 0;
        String CommandNamebyID = "MyCommand Book";
        List<String> CommandText = new ArrayList<String>();
        List<String> CommandRunCMD = new ArrayList<String>();
        try {
            numerocomando = Integer.valueOf(cmd_name);
        }
        catch (final NumberFormatException e) {
            player.sendMessage("§cPut an Integer! §dExample : /mycmd-book make 1 text/runcmd");
            return;
        }
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getPosition() == numerocomando) {
                CommandNamebyID = mycmd.getName();
                CommandText = mycmd.getText();
                CommandRunCMD = mycmd.getCommandsToRun();
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aFound §2" + mycmd.getName() + "§a by §2" + numerocomando + "§a ID.");
                break;
            }
        }
        if (CommandNamebyID == null) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo command found with this ID!");
            return;
        }
        if (type.equalsIgnoreCase("text") || type.equalsIgnoreCase("runcmd")) {
            final ItemStack libro = new ItemStack(Material.WRITTEN_BOOK, 1);
            final BookMeta bm = (BookMeta)libro.getItemMeta();
            bm.setAuthor("MyCommand");
            bm.setTitle(CommandNamebyID);
            if (type.equalsIgnoreCase("text")) {
                bm.setPages((List)CommandText);
            }
            else {
                bm.setPages((List)CommandRunCMD);
            }
            libro.setItemMeta((ItemMeta)bm);
            player.getInventory().addItem(new ItemStack[] { libro });
        }
        else {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cUse text or runcmd.");
        }
    }
    
    public static void RunBookInHandTextAsCommands(final Player player) {
        if (player.getInventory().getItemInMainHand().getType() == Material.WRITTEN_BOOK) {
            final BookMeta bm = (BookMeta)player.getInventory().getItemInMainHand().getItemMeta();
            final List<String> righelibro = bm.getPages();
            player.sendMessage("§b* §6MyCommand §b*");
            player.sendMessage("§6Author : §e" + bm.getAuthor() + " §6Title : §e" + bm.getTitle());
            for (final String comando : righelibro) {
                String[] split;
                for (int length = (split = comando.split("\n")).length, i = 0; i < length; ++i) {
                    String s = split[i];
                    s = ReplaceVariables.Replace(player, s, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.chat(s);
                }
            }
        }
    }
}
