// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import net.citizensnpcs.api.event.NPCTraitCommandDetachEvent;
import net.citizensnpcs.api.command.CommandConfigurable;
import net.citizensnpcs.api.command.exception.NoPermissionsException;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCTraitCommandAttachEvent;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.trait.Trait;
import java.util.Iterator;
import java.util.List;
import net.citizensnpcs.api.util.Messaging;
import com.google.common.base.Joiner;
import net.citizensnpcs.util.StringHelper;
import net.citizensnpcs.api.CitizensAPI;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.command.Requirements;

@Requirements(selected = true, ownership = true)
public class TraitCommands
{
    @Command(aliases = { "trait" }, usage = "add [trait name]...", desc = "Adds traits to the NPC", modifiers = { "add", "a" }, min = 2, permission = "citizens.npc.trait")
    public void add(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final List<String> added = Lists.newArrayList();
        final List<String> failed = Lists.newArrayList();
        for (final String traitName : Splitter.on(',').split((CharSequence)args.getJoinedStrings(1))) {
            if (!sender.hasPermission("citizens.npc.trait." + traitName) && !sender.hasPermission("citizens.npc.trait.*")) {
                failed.add(String.format("%s: No permission", traitName));
            }
            else {
                final Class<? extends Trait> clazz = CitizensAPI.getTraitFactory().getTraitClass(traitName);
                if (clazz == null) {
                    failed.add(String.format("%s: Trait not found", traitName));
                }
                else if (npc.hasTrait(clazz)) {
                    failed.add(String.format("%s: Already added", traitName));
                }
                else {
                    this.addTrait(npc, clazz, sender);
                    added.add(StringHelper.wrap(traitName));
                }
            }
        }
        if (added.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.added", Joiner.on(", ").join((Iterable)added));
        }
        if (failed.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.failed-to-add", Joiner.on(", ").join((Iterable)failed));
        }
    }
    
    private void addTrait(final NPC npc, final Class<? extends Trait> clazz, final CommandSender sender) {
        npc.addTrait(clazz);
        Bukkit.getPluginManager().callEvent((Event)new NPCTraitCommandAttachEvent(npc, clazz, sender));
    }
    
    @Command(aliases = { "traitc", "trc" }, usage = "[trait name] (flags)", desc = "Configures a trait", modifiers = { "*" }, min = 1, flags = "*", permission = "citizens.npc.trait-configure")
    public void configure(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final String traitName = args.getString(0);
        if (!sender.hasPermission("citizens.npc.trait-configure." + traitName) && !sender.hasPermission("citizens.npc.trait-configure.*")) {
            throw new NoPermissionsException();
        }
        final Class<? extends Trait> clazz = CitizensAPI.getTraitFactory().getTraitClass(args.getString(0));
        if (clazz == null) {
            throw new CommandException("citizens.commands.traitc.missing");
        }
        if (!CommandConfigurable.class.isAssignableFrom(clazz)) {
            throw new CommandException("citizens.commands.traitc.not-configurable");
        }
        if (!npc.hasTrait(clazz)) {
            throw new CommandException("citizens.commands.traitc.not-on-npc");
        }
        final CommandConfigurable trait = npc.getOrAddTrait((Class<CommandConfigurable>)clazz);
        trait.configure(args);
    }
    
    @Command(aliases = { "trait" }, usage = "remove [trait names]...", desc = "Removes traits on the NPC", modifiers = { "remove", "rem", "r" }, min = 2, permission = "citizens.npc.trait")
    public void remove(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final List<String> removed = Lists.newArrayList();
        final List<String> failed = Lists.newArrayList();
        for (final String traitName : Splitter.on(',').split((CharSequence)args.getJoinedStrings(1))) {
            if (!sender.hasPermission("citizens.npc.trait." + traitName) && !sender.hasPermission("citizens.npc.trait.*")) {
                failed.add(String.format("%s: No permission", traitName));
            }
            else {
                final Class<? extends Trait> clazz = CitizensAPI.getTraitFactory().getTraitClass(traitName);
                if (clazz == null) {
                    failed.add(String.format("%s: Trait not found", traitName));
                }
                else {
                    final boolean hasTrait = npc.hasTrait(clazz);
                    if (!hasTrait) {
                        failed.add(String.format("%s: Trait not attached", traitName));
                    }
                    else {
                        this.removeTrait(npc, clazz, sender);
                        removed.add(StringHelper.wrap(traitName));
                    }
                }
            }
        }
        if (removed.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.removed", Joiner.on(", ").join((Iterable)removed));
        }
        if (failed.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.failed-to-remove", Joiner.on(", ").join((Iterable)failed));
        }
    }
    
    private void removeTrait(final NPC npc, final Class<? extends Trait> clazz, final CommandSender sender) {
        Bukkit.getPluginManager().callEvent((Event)new NPCTraitCommandDetachEvent(npc, clazz, sender));
        npc.removeTrait(clazz);
    }
    
    @Command(aliases = { "trait" }, usage = "[trait name], [trait name]...", desc = "Toggles traits on the NPC", modifiers = { "*" }, min = 1, permission = "citizens.npc.trait")
    public void toggle(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final List<String> added = Lists.newArrayList();
        final List<String> removed = Lists.newArrayList();
        final List<String> failed = Lists.newArrayList();
        for (final String traitName : Splitter.on(',').split((CharSequence)args.getJoinedStrings(0))) {
            if (!sender.hasPermission("citizens.npc.trait." + traitName) && !sender.hasPermission("citizens.npc.trait.*")) {
                failed.add(String.format("%s: No permission", traitName));
            }
            else {
                final Class<? extends Trait> clazz = CitizensAPI.getTraitFactory().getTraitClass(traitName);
                if (clazz == null) {
                    failed.add(String.format("%s: Trait not found", traitName));
                }
                else {
                    final boolean remove = npc.hasTrait(clazz);
                    if (remove) {
                        this.removeTrait(npc, clazz, sender);
                        removed.add(StringHelper.wrap(traitName));
                    }
                    else {
                        this.addTrait(npc, clazz, sender);
                        added.add(StringHelper.wrap(traitName));
                    }
                }
            }
        }
        if (added.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.added", Joiner.on(", ").join((Iterable)added));
        }
        if (removed.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.removed", Joiner.on(", ").join((Iterable)removed));
        }
        if (failed.size() > 0) {
            Messaging.sendTr(sender, "citizens.commands.trait.failed-to-change", Joiner.on(", ").join((Iterable)failed));
        }
    }
}
