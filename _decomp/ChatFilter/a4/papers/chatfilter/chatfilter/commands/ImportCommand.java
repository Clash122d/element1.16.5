// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import org.bukkit.ChatColor;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class ImportCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public ImportCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (!sender.hasPermission("chatfilter.import")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
            return true;
        }
        if (sender.hasPermission("chatfilter.import")) {
            this.load(sender);
        }
        return false;
    }
    
    public void load(final CommandSender sender) {
        try {
            final File fileObj = new File(this.chatFilter.getDataFolder(), "data.txt");
            final BufferedReader reader = new BufferedReader(new FileReader(fileObj));
            String l;
            while ((l = reader.readLine()) != null) {
                final String word = l.replace(" ", "");
                this.chatFilter.getFilters().createWordFilter(word, "Imported by " + sender.getName());
                sender.sendMessage(word + ChatColor.GOLD + " Added to filter.");
            }
            reader.close();
        }
        catch (final Throwable t) {
            sender.sendMessage(ChatColor.RED + "data.txt file is not found");
        }
    }
}
