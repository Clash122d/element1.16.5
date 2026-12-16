// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import it.emmerrei.mycommand.commands.mycmd.MiscFeatures;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.logging.Logger;

public class TeleportCommand
{
    static Logger log;
    
    static {
        TeleportCommand.log = Logger.getLogger("Minecraft");
    }
    
    public static void Teleport(final MyCommand command, final Player player) {
        if (player == null) {
            TeleportCommand.log.info(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return;
        }
        String location_name = "";
        if (command.getExtraFieldsString().containsKey("location_name")) {
            location_name = command.getExtraFieldsString().get("location_name");
        }
        if (Main.instance.othersdb.isSet("locations." + location_name)) {
            final String sloc = Main.instance.othersdb.getString("locations." + location_name);
            if (Bukkit.getWorld(sloc.split(";")[0]) != null) {
                final Location loc = new Location(Bukkit.getWorld(sloc.split(";")[0]), (double)Double.valueOf(sloc.split(";")[1]), (double)Double.valueOf(sloc.split(";")[2]), (double)Double.valueOf(sloc.split(";")[3]), (float)Float.valueOf(sloc.split(";")[4]), (float)Float.valueOf(sloc.split(";")[5]));
                MiscFeatures.PlayerPreviousLocation.put(player.getName(), player.getLocation());
                player.teleport(loc);
            }
            else {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cLocation not available.. Is world loaded?");
            }
        }
        else {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis location doesn't exist");
        }
    }
}
