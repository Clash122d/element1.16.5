// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.MyPetApi;
import java.util.Date;
import de.Keyle.MyPet.api.Util;
import java.util.Calendar;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOption;

public class CommandOptionCleanup implements CommandOption
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] cleaning up MyPet database...");
        long timestamp;
        if (args.length == 0) {
            timestamp = -1L;
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] delete unused MyPets...");
        }
        else {
            final Calendar cal = Calendar.getInstance();
            for (final String arg : args) {
                if ((arg.endsWith("y") || arg.endsWith("Y")) && Util.isInt(arg.replaceAll("[yY]", ""))) {
                    final int years = Integer.parseInt(arg.replaceAll("[yY]", ""));
                    cal.add(1, -years);
                }
                if ((arg.endsWith("d") || arg.endsWith("D")) && Util.isInt(arg.replaceAll("[dD]", ""))) {
                    final int days = Integer.parseInt(arg.replaceAll("[dD]", ""));
                    cal.add(6, -days);
                }
                if ((arg.endsWith("h") || arg.endsWith("H")) && Util.isInt(arg.replaceAll("[hH]", ""))) {
                    final int hours = Integer.parseInt(arg.replaceAll("[hH]", ""));
                    cal.add(10, -hours);
                }
                if ((arg.endsWith("m") || arg.endsWith("M")) && Util.isInt(arg.replaceAll("[mM]", ""))) {
                    final int minutes = Integer.parseInt(arg.replaceAll("[mM]", ""));
                    cal.add(12, -minutes);
                }
            }
            timestamp = cal.getTimeInMillis();
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] delete MyPets older than " + new Date(cal.getTimeInMillis()) + "...");
        }
        MyPetApi.getRepository().cleanup(timestamp, new RepositoryCallback<Integer>() {
            @Override
            public void callback(final Integer value) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] removed " + value + " MyPets.");
            }
        });
        return true;
    }
}
