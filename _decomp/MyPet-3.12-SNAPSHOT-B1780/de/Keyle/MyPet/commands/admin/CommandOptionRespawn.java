// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Util;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionRespawn implements CommandOptionTabCompleter
{
    private static List<String> showList;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin respawn " + ChatColor.RED + "<a player name>");
            return false;
        }
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        final Player petOwner = Bukkit.getServer().getPlayer(args[0]);
        if (petOwner == null || !petOwner.isOnline()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        if (!MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.No.UserHavePet", lang), petOwner.getName()));
            return true;
        }
        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
        if (args.length >= 2 && args[1].equalsIgnoreCase("show")) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] respawn time: " + myPet.getRespawnTime() + "sec.");
        }
        else if (myPet.getStatus() == MyPet.PetState.Dead) {
            if (args.length >= 2 && Util.isInt(args[1])) {
                final int respawnTime = Integer.parseInt(args[1]);
                if (respawnTime >= 0) {
                    myPet.setRespawnTime(respawnTime);
                }
            }
            else {
                myPet.setRespawnTime(0);
            }
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] set respawn time to: " + myPet.getRespawnTime() + "sec.");
        }
        else {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] pet is not dead!");
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        if (strings.length == 3) {
            return this.filterTabCompletionResults(CommandOptionRespawn.showList, strings[2]);
        }
        return Collections.emptyList();
    }
    
    static {
        (CommandOptionRespawn.showList = new ArrayList<String>()).add("show");
        CommandOptionRespawn.showList.add("<number>");
    }
}
