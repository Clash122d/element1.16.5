// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandBehavior implements CommandTabCompleter
{
    private static List<String> behaviorList;
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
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
        if (myPet.getStatus() == MyPet.PetState.Despawned) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", petOwner), myPet.getPetName()));
            return true;
        }
        if (myPet.getStatus() == MyPet.PetState.Dead) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.No.CanUse", petOwner), myPet.getPetName()));
            return true;
        }
        if (myPet.getSkills().has(BehaviorImpl.class)) {
            final BehaviorImpl behaviorSkill = myPet.getSkills().get(BehaviorImpl.class);
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("friendly") || args[0].equalsIgnoreCase("friend")) {
                    if (!Permissions.hasExtended(petOwner, "MyPet.extended.behavior.friendly") || !behaviorSkill.isModeUsable(Behavior.BehaviorMode.Friendly)) {
                        myPet.getOwner().sendMessage(Translation.getString("Message.No.Allowed", petOwner));
                        return true;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Friendly);
                }
                else if (args[0].equalsIgnoreCase("aggressive") || args[0].equalsIgnoreCase("Aggro")) {
                    if (!Permissions.hasExtended(petOwner, "MyPet.extended.behavior.aggressive") || !behaviorSkill.isModeUsable(Behavior.BehaviorMode.Aggressive)) {
                        myPet.getOwner().sendMessage(Translation.getString("Message.No.Allowed", petOwner));
                        return true;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Aggressive);
                }
                else if (args[0].equalsIgnoreCase("farm")) {
                    if (!Permissions.hasExtended(petOwner, "MyPet.extended.behavior.farm") || !behaviorSkill.isModeUsable(Behavior.BehaviorMode.Farm)) {
                        myPet.getOwner().sendMessage(Translation.getString("Message.No.Allowed", petOwner));
                        return true;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Farm);
                }
                else if (args[0].equalsIgnoreCase("raid")) {
                    if (!Permissions.hasExtended(petOwner, "MyPet.extended.behavior.raid") || !behaviorSkill.isModeUsable(Behavior.BehaviorMode.Raid)) {
                        myPet.getOwner().sendMessage(Translation.getString("Message.No.Allowed", petOwner));
                        return true;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Raid);
                }
                else if (args[0].equalsIgnoreCase("duel")) {
                    if (!Permissions.hasExtended(petOwner, "MyPet.extended.behavior.duel") || !behaviorSkill.isModeUsable(Behavior.BehaviorMode.Duel)) {
                        myPet.getOwner().sendMessage(Translation.getString("Message.No.Allowed", petOwner));
                        return true;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Duel);
                }
                else {
                    if (!args[0].equalsIgnoreCase("normal")) {
                        behaviorSkill.activate();
                        return false;
                    }
                    behaviorSkill.setBehavior(Behavior.BehaviorMode.Normal);
                }
                myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skill.Behavior.NewMode", myPet.getOwner()), myPet.getPetName(), Translation.getString("Name." + behaviorSkill.getBehavior().name(), myPet.getOwner().getPlayer())));
            }
            else {
                behaviorSkill.activate();
            }
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1) {
            return this.filterTabCompletionResults(CommandBehavior.behaviorList, strings[0]);
        }
        return Collections.emptyList();
    }
    
    static {
        CommandBehavior.behaviorList = new ArrayList<String>();
        for (final Behavior.BehaviorMode mode : Behavior.BehaviorMode.values()) {
            CommandBehavior.behaviorList.add(mode.name());
        }
    }
}
