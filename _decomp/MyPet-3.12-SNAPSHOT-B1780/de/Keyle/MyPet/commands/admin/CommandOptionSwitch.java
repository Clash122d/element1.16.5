// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.Collections;
import java.util.Optional;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.WorldGroup;
import java.util.Iterator;
import de.Keyle.MyPet.api.util.chat.FancyMessage;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.util.UUID;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionSwitch implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] parameter) {
        boolean show = true;
        MyPetPlayer o = null;
        UUID petUUID = null;
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        if (parameter.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("You can't use this command from server console!");
                return true;
            }
            final Player petOwner = (Player)sender;
            if (MyPetApi.getPlayerManager().isMyPetPlayer(petOwner)) {
                o = MyPetApi.getPlayerManager().getMyPetPlayer(petOwner);
            }
        }
        else if (parameter.length == 1) {
            final Player player = Bukkit.getPlayer(parameter[0]);
            if (player == null || !player.isOnline()) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
                return true;
            }
            if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                o = MyPetApi.getPlayerManager().getMyPetPlayer(player);
            }
            if (o == null) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.No.UserHavePet", lang), player.getName()));
            }
        }
        else if (parameter.length == 2) {
            show = false;
            try {
                o = MyPetApi.getPlayerManager().getMyPetPlayer(UUID.fromString(parameter[0]));
                petUUID = UUID.fromString(parameter[1]);
            }
            catch (final IllegalArgumentException ex) {}
        }
        final MyPetPlayer owner = o;
        if (show && owner != null) {
            MyPetApi.getRepository().getMyPets(owner, new RepositoryCallback<List<StoredMyPet>>() {
                @Override
                public void callback(final List<StoredMyPet> value) {
                    sender.sendMessage("Select the MyPet you want the player to switch to:");
                    if (sender instanceof Player) {
                        boolean doComma = false;
                        final FancyMessage message = new FancyMessage("");
                        for (final StoredMyPet mypet : value) {
                            if (doComma) {
                                message.then(", ");
                            }
                            message.then(mypet.getPetName()).color(ChatColor.AQUA).command("/petadmin switch " + owner.getInternalUUID() + " " + mypet.getUUID()).itemTooltip(Util.myPetToItemTooltip(mypet, lang));
                            if (!doComma) {
                                doComma = true;
                            }
                        }
                        MyPetApi.getPlatformHelper().sendMessageRaw((Player)sender, message.toJSONString());
                    }
                    else {
                        for (final StoredMyPet mypet2 : value) {
                            sender.sendMessage(mypet2.getPetName() + "(" + mypet2.getPetType().name() + ") -> /petadmin switch " + owner.getInternalUUID() + " " + mypet2.getUUID());
                        }
                    }
                }
            });
        }
        else if (!show && owner != null && petUUID != null) {
            MyPetApi.getRepository().getMyPet(petUUID, new RepositoryCallback<StoredMyPet>() {
                @Override
                public void callback(final StoredMyPet newPet) {
                    if (newPet != null) {
                        if (owner.hasMyPet()) {
                            MyPetApi.getMyPetManager().deactivateMyPet(owner, true);
                        }
                        final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(newPet);
                        sender.sendMessage(Translation.getString("Message.Command.Success", sender));
                        if (myPet.isPresent()) {
                            final WorldGroup worldGroup = WorldGroup.getGroupByWorld(owner.getPlayer().getWorld().getName());
                            newPet.setWorldGroup(worldGroup.getName());
                            newPet.getOwner().setMyPetForWorldGroup(worldGroup, newPet.getUUID());
                            owner.sendMessage(Util.formatText(Translation.getString("Message.MultiWorld.NowActivePet", owner), myPet.get().getPetName()));
                            switch (myPet.get().createEntity()) {
                                case Success: {
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Call.Success", owner), myPet.get().getPetName()));
                                    break;
                                }
                                case Canceled: {
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", owner), myPet.get().getPetName()));
                                    break;
                                }
                                case NoSpace: {
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", owner), myPet.get().getPetName()));
                                    break;
                                }
                                case NotAllowed: {
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", owner), myPet.get().getPetName()));
                                    break;
                                }
                                case Dead: {
                                    if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                        sender.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", owner), myPet.get().getPetName()));
                                        break;
                                    }
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead.Respawn", owner), myPet.get().getPetName(), myPet.get().getRespawnTime()));
                                    break;
                                }
                                case Flying: {
                                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Flying", owner), myPet.get().getPetName()));
                                    break;
                                }
                            }
                        }
                    }
                }
            });
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        return Collections.emptyList();
    }
}
