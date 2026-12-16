// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandCaptureHelper implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender commandSender, final org.bukkit.command.Command command, final String s, final String[] args) {
        if (commandSender instanceof Player) {
            final Player player = (Player)commandSender;
            if (WorldGroup.getGroupByWorld(player.getWorld()).isDisabled()) {
                player.sendMessage(Translation.getString("Message.No.AllowedHere", player));
                return true;
            }
            if (Permissions.has(player, "MyPet.command.capturehelper")) {
                MyPetPlayer myPetPlayer;
                if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                    myPetPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                    if (myPetPlayer.hasMyPet()) {
                        player.sendMessage(Translation.getString("Message.Command.CaptureHelper.HasPet", player));
                        return true;
                    }
                }
                else {
                    myPetPlayer = MyPetApi.getPlayerManager().registerMyPetPlayer(player);
                }
                myPetPlayer.setCaptureHelperActive(!myPetPlayer.isCaptureHelperActive());
                final String mode = myPetPlayer.isCaptureHelperActive() ? Translation.getString("Name.Enabled", player) : Translation.getString("Name.Disabled", player);
                player.sendMessage(Util.formatText(Translation.getString("Message.Command.CaptureHelper.Mode", player), mode));
                return true;
            }
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
