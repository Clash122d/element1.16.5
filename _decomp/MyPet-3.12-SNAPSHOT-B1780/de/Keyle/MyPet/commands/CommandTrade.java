// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import de.Keyle.MyPet.api.util.chat.FancyMessage;
import java.util.Optional;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.event.MyPetSaveEvent;
import de.Keyle.MyPet.api.repository.Repository;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.OfflinePlayer;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandTrade implements CommandTabCompleter
{
    protected HashMap<UUID, Offer> offers;
    private List<String> tradeList;
    
    public CommandTrade() {
        this.offers = new HashMap<UUID, Offer>();
        (this.tradeList = new ArrayList<String>()).add("accept");
        this.tradeList.add("reject");
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player player = (Player)sender;
        if (WorldGroup.getGroupByWorld(player.getWorld()).isDisabled()) {
            player.sendMessage(Translation.getString("Message.No.AllowedHere", player));
            return true;
        }
        if (args.length == 0) {
            return false;
        }
        if (args[0].equalsIgnoreCase("accept")) {
            if (this.offers.containsKey(player.getUniqueId())) {
                final Offer offer = this.offers.get(player.getUniqueId());
                final Player owner = Bukkit.getServer().getPlayer(offer.getOwner());
                if (owner == null || !owner.isOnline()) {
                    sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.PetUnavailable", player));
                    this.offers.remove(player.getUniqueId());
                    return true;
                }
                if (!Permissions.has(player, "MyPet.command.trade.receive." + offer.getPet().getPetType().name())) {
                    sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.NoPermission", player));
                    owner.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Reject", owner), player.getName(), offer.getPet().getPetName()));
                    this.offers.remove(player.getUniqueId());
                    return true;
                }
                if (!MyPetApi.getPlayerManager().isMyPetPlayer(owner)) {
                    sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.PetUnavailable", player));
                    this.offers.remove(player.getUniqueId());
                    return true;
                }
                final MyPetPlayer oldOwner = MyPetApi.getPlayerManager().getMyPetPlayer(owner);
                if (!oldOwner.hasMyPet() || oldOwner.getMyPet() != offer.getPet()) {
                    sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.PetUnavailable", player));
                    this.offers.remove(player.getUniqueId());
                    return true;
                }
                if (MyPetApi.getPlayerManager().isMyPetPlayer(player) && MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                    sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.HasPet", player));
                    return true;
                }
                if (!player.getWorld().equals((Object)owner.getWorld()) || MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), owner.getLocation()) > 100.0) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.Distance", player), owner.getName()));
                    return true;
                }
                if (offer.getPrice() > 0.0) {
                    if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
                        player.sendMessage(Translation.getString("Message.No.Economy", player));
                        return true;
                    }
                    if (!MyPetApi.getHookHelper().getEconomy().transfer((OfflinePlayer)player, (OfflinePlayer)owner, offer.getPrice())) {
                        sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.NotEnoughMoney", player), MyPetApi.getHookHelper().getEconomy().format(offer.getPrice())));
                        return true;
                    }
                }
                this.offers.remove(player.getUniqueId());
                final MyPetPlayer newOwner = MyPetApi.getPlayerManager().isMyPetPlayer(player) ? MyPetApi.getPlayerManager().getMyPetPlayer(player) : MyPetApi.getPlayerManager().registerMyPetPlayer(player);
                final String worldGroup = offer.getPet().getWorldGroup();
                MyPetApi.getMyPetManager().deactivateMyPet(oldOwner, false);
                final StoredMyPet pet = MyPetApi.getMyPetManager().getInactiveMyPetFromMyPet(offer.getPet());
                final Repository repo = MyPetApi.getRepository();
                repo.removeMyPet(pet, new RepositoryCallback<Boolean>() {
                    @Override
                    public void callback(final Boolean value) {
                        pet.setOwner(newOwner);
                        final MyPetSaveEvent event = new MyPetSaveEvent(pet);
                        Bukkit.getServer().getPluginManager().callEvent((Event)event);
                        repo.addMyPet(pet, null);
                        final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(pet);
                        oldOwner.setMyPetForWorldGroup(worldGroup, null);
                        newOwner.setMyPetForWorldGroup(worldGroup, pet.getUUID());
                        repo.updateMyPetPlayer(oldOwner, null);
                        repo.updateMyPetPlayer(newOwner, null);
                        if (myPet.isPresent()) {
                            newOwner.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.Success", newOwner), oldOwner.getName(), myPet.get().getPetName()));
                            oldOwner.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Success", oldOwner), newOwner.getName(), myPet.get().getPetName()));
                            switch (myPet.get().createEntity()) {
                                case Canceled: {
                                    newOwner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", newOwner), myPet.get().getPetName()));
                                    break;
                                }
                                case NoSpace: {
                                    newOwner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", newOwner), myPet.get().getPetName()));
                                    break;
                                }
                                case NotAllowed: {
                                    newOwner.sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", newOwner), myPet.get().getPetName()));
                                    break;
                                }
                                case Dead: {
                                    if (!Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                        newOwner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Respawn.In", newOwner), myPet.get().getPetName(), myPet.get().getRespawnTime()));
                                        break;
                                    }
                                    break;
                                }
                                case Spectator: {
                                    newOwner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Spectator", newOwner), myPet.get().getPetName()));
                                    break;
                                }
                            }
                        }
                        else {
                            newOwner.sendMessage(Translation.getString("Message.Command.Trade.Receiver.Error", newOwner));
                        }
                    }
                });
            }
            else {
                sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.NoOffer", player));
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("reject")) {
            if (this.offers.containsKey(player.getUniqueId())) {
                final Offer offer = this.offers.get(player.getUniqueId());
                final Player owner = Bukkit.getServer().getPlayer(offer.getOwner());
                if (owner != null && owner.isOnline()) {
                    owner.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Reject", owner), player.getName(), offer.getPet().getPetName()));
                }
                sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.Reject", player), offer.getOwnerName()));
                this.offers.remove(player.getUniqueId());
            }
            else {
                sender.sendMessage(Translation.getString("Message.Command.Trade.Receiver.NoOffer", player));
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("cancel")) {
            final UUID ownerUUID = player.getUniqueId();
            for (final Offer offer2 : this.offers.values()) {
                if (offer2.getOwner().equals(ownerUUID)) {
                    this.offers.remove(offer2.getReceiver());
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Cancel", player), offer2.getReceiverName()));
                    final Player receiver = Bukkit.getPlayer(offer2.getReceiver());
                    if (receiver != null && receiver.isOnline()) {
                        receiver.sendMessage(Translation.getString("Message.Command.Trade.Receiver.PetUnavailable", player));
                    }
                    return true;
                }
            }
            sender.sendMessage(Translation.getString("Message.Command.Trade.Owner.NoOffer", player));
            return true;
        }
        if (!MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
            sender.sendMessage(Translation.getString("Message.No.HasPet", player));
            return true;
        }
        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
        if (!Permissions.has((Player)sender, "MyPet.command.trade.offer." + myPet.getPetType().name())) {
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
            return true;
        }
        final Player receiver2 = Bukkit.getPlayer(args[0]);
        if (receiver2 == null) {
            sender.sendMessage(Translation.getString("Message.No.PlayerOnline", player));
            return true;
        }
        if (this.offers.containsKey(receiver2.getUniqueId())) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.OpenOffer", player), receiver2.getName()));
            return true;
        }
        if (receiver2.equals((Object)player)) {
            sender.sendMessage(Translation.getString("Message.Command.Trade.Owner.Yourself", player));
            return true;
        }
        double price = 0.0;
        if (args.length >= 2) {
            if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
                sender.sendMessage(Translation.getString("Message.No.Economy", player));
                return true;
            }
            if (!Util.isDouble(args[1])) {
                receiver2.sendMessage(Translation.getString("Message.Command.Trade.Owner.InvalidPrice", player));
                return true;
            }
            price = Double.parseDouble(args[1]);
        }
        final Offer offer3 = new Offer(price, myPet, player.getUniqueId(), receiver2.getUniqueId(), receiver2.getName(), player.getName());
        this.offers.put(receiver2.getUniqueId(), offer3);
        if (price > 0.0) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Offer.Price", player), myPet.getPetName(), receiver2.getName(), MyPetApi.getHookHelper().getEconomy().format(price)));
            receiver2.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.Offer.Price", receiver2), player.getName(), MyPetApi.getHookHelper().getEconomy().format(price)));
        }
        else {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Owner.Offer", player), myPet.getPetName(), receiver2.getName()));
            receiver2.sendMessage(Util.formatText(Translation.getString("Message.Command.Trade.Receiver.Offer", receiver2), player.getName()));
        }
        final FancyMessage petMessage = new FancyMessage(" »» ").then(myPet.getPetName()).itemTooltip(Util.myPetToItemTooltip(myPet, MyPetApi.getPlatformHelper().getPlayerLanguage(receiver2))).command("/pettrade accept");
        MyPetApi.getPlatformHelper().sendMessageRaw(receiver2, petMessage.toJSONString());
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1 && this.offers.containsKey(((Player)sender).getUniqueId())) {
            return this.filterTabCompletionResults(this.tradeList, strings[0]);
        }
        return Collections.emptyList();
    }
    
    private class Offer
    {
        double price;
        MyPet pet;
        UUID owner;
        UUID receiver;
        String receiverName;
        String ownerName;
        
        public Offer(final double price, final MyPet pet, final UUID owner, final UUID receiver, final String receiverName, final String ownerName) {
            this.price = price;
            this.pet = pet;
            this.owner = owner;
            this.receiver = receiver;
            this.receiverName = receiverName;
            this.ownerName = ownerName;
        }
        
        public double getPrice() {
            return this.price;
        }
        
        public MyPet getPet() {
            return this.pet;
        }
        
        public UUID getOwner() {
            return this.owner;
        }
        
        public UUID getReceiver() {
            return this.receiver;
        }
        
        public String getReceiverName() {
            return this.receiverName;
        }
        
        public String getOwnerName() {
            return this.ownerName;
        }
    }
}
