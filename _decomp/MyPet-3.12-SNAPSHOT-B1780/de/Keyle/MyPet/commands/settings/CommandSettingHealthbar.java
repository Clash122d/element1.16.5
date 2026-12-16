// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.settings;

import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOption;

public class CommandSettingHealthbar implements CommandOption
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (sender instanceof Player && MyPetApi.getPlayerManager().isMyPetPlayer((Player)sender)) {
            final MyPetPlayer myPetPlayer = MyPetApi.getPlayerManager().getMyPetPlayer((Player)sender);
            myPetPlayer.setHealthBarActive(!myPetPlayer.isHealthBarActive());
            sender.sendMessage(Translation.getString("Message.Command.Success", sender));
            return true;
        }
        sender.sendMessage(Translation.getString("Message.Command.Fail", sender));
        return true;
    }
}
