// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.utils.StringUtil;
import com.google.common.collect.Lists;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import org.bukkit.Material;
import com.earth2me.essentials.CommandSource;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandpowertool extends EssentialsCommand
{
    public Commandpowertool() {
        super("powertool");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final String command = EssentialsCommand.getFinalArg(args, 0);
        final ItemStack itemStack = Inventories.getItemInHand(user.getBase());
        this.powertool(user.getSource(), user, itemStack, command);
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 3) {
            throw new Exception("When running from console, usage is: /" + commandLabel + " <player> <itemid> <command>");
        }
        final User user = this.getPlayer(server, args, 0, true, true);
        final ItemStack itemStack = this.ess.getItemDb().get(args[1]);
        final String command = EssentialsCommand.getFinalArg(args, 2);
        this.powertool(sender, user, itemStack, command);
    }
    
    protected void powertool(final CommandSource sender, final User user, final ItemStack itemStack, String command) throws Exception {
        if (command != null && command.equalsIgnoreCase("d:")) {
            user.clearAllPowertools();
            sender.sendTl("powerToolClearAll", new Object[0]);
            return;
        }
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            throw new TranslatableException("powerToolAir", new Object[0]);
        }
        final String itemName = itemStack.getType().toString().toLowerCase(Locale.ENGLISH).replaceAll("_", " ");
        final List<String> powertools = (user.getPowertool(itemStack) != null) ? user.getPowertool(itemStack) : Lists.newArrayList();
        if (command != null && !command.isEmpty()) {
            if (command.equalsIgnoreCase("l:")) {
                if (powertools.isEmpty()) {
                    throw new TranslatableException("powerToolListEmpty", new Object[] { itemName });
                }
                sender.sendTl("powerToolList", StringUtil.joinList(powertools), itemName);
                throw new NoChargeException();
            }
            else if (command.startsWith("r:")) {
                command = command.substring(2);
                if (!powertools.contains(command)) {
                    throw new TranslatableException("powerToolNoSuchCommandAssigned", new Object[] { command, itemName });
                }
                powertools.remove(command);
                sender.sendTl("powerToolRemove", command, itemName);
            }
            else {
                if (command.startsWith("a:")) {
                    if (sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.powertool.append")) {
                        throw new TranslatableException("noPerm", new Object[] { "essentials.powertool.append" });
                    }
                    command = command.substring(2);
                    if (powertools.contains(command)) {
                        throw new TranslatableException("powerToolAlreadySet", new Object[] { command, itemName });
                    }
                }
                else if (!powertools.isEmpty()) {
                    powertools.clear();
                }
                powertools.add(command);
                sender.sendTl("powerToolAttach", StringUtil.joinList(powertools), itemName);
            }
        }
        else {
            powertools.clear();
            sender.sendTl("powerToolRemoveAll", itemName);
        }
        if (!user.arePowerToolsEnabled()) {
            user.setPowerToolsEnabled(true);
            user.sendTl("powerToolsEnabled", new Object[0]);
        }
        user.setPowertool(itemStack, powertools);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "d:", "c:", "l:" });
            if (user.isAuthorized("essentials.powertool.append")) {
                for (final String command : this.getCommands(server)) {
                    options.add("a:" + command);
                }
            }
            try {
                final ItemStack itemStack = Inventories.getItemInHand(user.getBase());
                final List<String> powertools = user.getPowertool(itemStack);
                for (final String tool : powertools) {
                    options.add("r:" + tool);
                }
            }
            catch (final Exception ex) {}
            return options;
        }
        if (args[0].startsWith("a:")) {
            return this.tabCompleteCommand(user.getSource(), server, args[0].substring(2), args, 1);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        if (args.length == 2) {
            return this.getItems();
        }
        if (args.length == 3) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "d:", "c:", "l:" });
            for (final String command : this.getCommands(server)) {
                options.add("a:" + command);
            }
            try {
                final User user = this.getPlayer(server, args, 0, true, true);
                final ItemStack itemStack = this.ess.getItemDb().get(args[1]);
                final List<String> powertools = user.getPowertool(itemStack);
                for (final String tool : powertools) {
                    options.add("r:" + tool);
                }
            }
            catch (final Exception ex) {}
            return options;
        }
        if (args[2].startsWith("a:")) {
            return this.tabCompleteCommand(sender, server, args[2].substring(2), args, 3);
        }
        return Collections.emptyList();
    }
}
