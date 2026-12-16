// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOption;

public class CommandOptionTest implements CommandOption
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
                if (myPet.getEntity().isPresent()) {
                    final MyPetBukkitEntity myPetBukkitEntity = myPet.getEntity().get();
                }
            }
        }
        return true;
    }
}
