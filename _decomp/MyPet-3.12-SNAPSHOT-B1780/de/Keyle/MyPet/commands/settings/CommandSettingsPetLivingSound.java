// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.settings;

import java.util.Collection;
import java.util.Collections;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandSettingsPetLivingSound implements CommandOptionTabCompleter
{
    private List<String> presetVolumes;
    
    public CommandSettingsPetLivingSound() {
        (this.presetVolumes = new ArrayList<String>()).add("100");
        this.presetVolumes.add("75");
        this.presetVolumes.add("50");
        this.presetVolumes.add("25");
        this.presetVolumes.add("0");
    }
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (sender instanceof Player && MyPetApi.getPlayerManager().isMyPetPlayer((Player)sender)) {
            if (args.length < 1) {
                sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
                sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petsettings idle-volume " + ChatColor.RED + "<amount>");
                return false;
            }
            if (Util.isInt(args[0])) {
                final float volume = Math.min(Math.max((float)Integer.parseInt(args[0]), 0.0f), 100.0f) / 100.0f;
                final MyPetPlayer myPetPlayer = MyPetApi.getPlayerManager().getMyPetPlayer((Player)sender);
                myPetPlayer.setPetLivingSoundVolume(volume);
                sender.sendMessage(Translation.getString("Message.Command.Success", sender));
                return true;
            }
        }
        sender.sendMessage(Translation.getString("Message.Command.Fail", sender));
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length > 2) {
            return Collections.emptyList();
        }
        return this.filterTabCompletionResults(this.presetVolumes, strings[1]);
    }
}
