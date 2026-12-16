// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import de.Keyle.MyPet.api.util.chat.parts.ItemTooltip;
import de.Keyle.MyPet.api.util.Colorizer;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.chat.FancyMessage;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.skills.Backpack;
import de.Keyle.MyPet.api.util.service.types.EntityConverterService;
import org.bukkit.entity.EntityType;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.event.MyPetRemoveEvent;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandRelease implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return false;
        }
        final Player petOwner = (Player)sender;
        if (WorldGroup.getGroupByWorld(petOwner.getWorld()).isDisabled()) {
            petOwner.sendMessage(Translation.getString("Message.No.AllowedHere", petOwner));
            return true;
        }
        if (!MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            sender.sendMessage(Translation.getString("Message.No.HasPet", petOwner));
            return true;
        }
        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
        if (!Permissions.has(petOwner, "MyPet.command.release")) {
            return true;
        }
        if (myPet.getStatus() == MyPet.PetState.Despawned) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", petOwner), myPet.getPetName()));
            return true;
        }
        if (myPet.getStatus() == MyPet.PetState.Dead) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Respawn.In", petOwner), myPet.getPetName(), myPet.getRespawnTime()));
            return true;
        }
        String name = "";
        if (args.length > 0) {
            for (final String arg : args) {
                if (!name.equals("")) {
                    name += " ";
                }
                name += arg;
            }
        }
        if (ChatColor.stripColor(myPet.getPetName()).trim().equalsIgnoreCase(name.trim())) {
            final MyPetRemoveEvent removeEvent = new MyPetRemoveEvent(myPet, MyPetRemoveEvent.Source.Release);
            Bukkit.getServer().getPluginManager().callEvent((Event)removeEvent);
            if (!MyPetApi.getMyPetInfo().getRemoveAfterRelease(myPet.getPetType())) {
                final LivingEntity normalEntity = (LivingEntity)myPet.getLocation().get().getWorld().spawnEntity((Location)myPet.getLocation().get(), EntityType.valueOf(myPet.getPetType().getBukkitName()));
                final Optional<EntityConverterService> converter = MyPetApi.getServiceManager().getService((Class<? extends EntityConverterService>)EntityConverterService.class);
                try {
                    converter.ifPresent(entityConverterService -> entityConverterService.convertEntity(myPet, normalEntity));
                }
                catch (final Exception e) {
                    normalEntity.remove();
                    return true;
                }
            }
            if (myPet.getSkills().isActive(Backpack.class)) {
                myPet.getSkills().get(Backpack.class).getInventory().dropContentAt(myPet.getLocation().get());
            }
            if (myPet instanceof MyPetEquipment) {
                ((MyPetEquipment)myPet).dropEquipment();
            }
            myPet.removePet();
            myPet.getOwner().setMyPetForWorldGroup(WorldGroup.getGroupByWorld(petOwner.getWorld().getName()), null);
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Release.Success", petOwner), myPet.getPetName()));
            MyPetApi.getMyPetManager().deactivateMyPet(myPet.getOwner(), false);
            MyPetApi.getRepository().removeMyPet(myPet.getUUID(), null);
            return true;
        }
        final FancyMessage message = new FancyMessage(Translation.getString("Message.Command.Release.Confirm", petOwner) + " ");
        final List<String> lore = new ArrayList<String>();
        lore.add(ChatColor.RESET + Translation.getString("Name.Hunger", petOwner) + ": " + ChatColor.GOLD + Math.round(myPet.getSaturation()));
        if (myPet.getRespawnTime() > 0) {
            lore.add(ChatColor.RESET + Translation.getString("Name.Respawntime", petOwner) + ": " + ChatColor.GOLD + myPet.getRespawnTime() + "sec");
        }
        else {
            lore.add(ChatColor.RESET + Translation.getString("Name.HP", petOwner) + ": " + ChatColor.GOLD + String.format("%1.2f", myPet.getHealth()));
        }
        lore.add(ChatColor.RESET + Translation.getString("Name.Exp", petOwner) + ": " + ChatColor.GOLD + String.format("%1.2f", myPet.getExp()));
        lore.add(ChatColor.RESET + Translation.getString("Name.Type", petOwner) + ": " + ChatColor.GOLD + Translation.getString("Name." + myPet.getPetType().name(), petOwner));
        lore.add(ChatColor.RESET + Translation.getString("Name.Skilltree", petOwner) + ": " + ChatColor.GOLD + ((myPet.getSkilltree() != null) ? Colorizer.setColors(myPet.getSkilltree().getDisplayName()) : "-"));
        message.then(myPet.getPetName()).color(ChatColor.AQUA).command("/petrelease " + ChatColor.stripColor(myPet.getPetName())).itemTooltip(new ItemTooltip().addLore(lore).setTitle(myPet.getPetName()));
        MyPetApi.getPlatformHelper().sendMessageRaw((Player)sender, message.toJSONString());
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && MyPetApi.getMyPetManager().hasActiveMyPet((Player)sender)) {
            final List<String> petnameList = new ArrayList<String>();
            petnameList.add(Colorizer.stripColors(MyPetApi.getMyPetManager().getMyPet((Player)sender).getPetName()));
            return petnameList;
        }
        return Collections.emptyList();
    }
}
