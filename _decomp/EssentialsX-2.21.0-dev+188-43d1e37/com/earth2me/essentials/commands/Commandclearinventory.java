// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Material;
import com.earth2me.essentials.utils.StringUtil;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandclearinventory extends EssentialsCommand
{
    private static final int EXTENDED_CAP = 8;
    
    public Commandclearinventory() {
        super("clearinventory");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        this.parseCommand(server, user.getSource(), commandLabel, args, user.isAuthorized("essentials.clearinventory.others"), user.isAuthorized("essentials.clearinventory.all") || user.isAuthorized("essentials.clearinventory.multiple"));
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.parseCommand(server, sender, commandLabel, args, true, true);
    }
    
    private void parseCommand(final Server server, final CommandSource sender, final String commandLabel, final String[] args, final boolean allowOthers, final boolean allowAll) throws Exception {
        Collection<Player> players = new ArrayList<Player>();
        final User senderUser = this.ess.getUser(sender.getPlayer());
        String previousClearCommand = "";
        int offset = 0;
        if (sender.isPlayer()) {
            players.add(sender.getPlayer());
            previousClearCommand = senderUser.getConfirmingClearCommand();
            senderUser.setConfirmingClearCommand(null);
        }
        if (allowAll && args.length > 0 && args[0].contentEquals("*")) {
            sender.sendTl("inventoryClearingFromAll", new Object[0]);
            offset = 1;
            players = this.ess.getOnlinePlayers();
        }
        else if (allowOthers && args.length > 0 && args[0].trim().length() > 2) {
            offset = 1;
            players = server.matchPlayer(args[0].trim());
        }
        if (players.size() < 1) {
            throw new PlayerNotFoundException();
        }
        final String formattedCommand = this.formatCommand(commandLabel, args);
        if (senderUser != null && senderUser.isPromptingClearConfirm() && !formattedCommand.equals(previousClearCommand)) {
            senderUser.setConfirmingClearCommand(formattedCommand);
            senderUser.sendTl("confirmClear", formattedCommand);
            return;
        }
        for (final Player player : players) {
            this.clearHandler(sender, player, args, offset, players.size() < 8);
        }
    }
    
    protected void clearHandler(final CommandSource sender, final Player player, final String[] args, final int offset, final boolean showExtended) throws TranslatableException {
        ClearHandlerType type = ClearHandlerType.ALL_EXCEPT_ARMOR;
        final Set<Item> items = new HashSet<Item>();
        int amount = -1;
        if (args.length > offset + 1 && NumberUtil.isInt(args[offset + 1])) {
            amount = Integer.parseInt(args[offset + 1]);
        }
        if (args.length > offset) {
            if (args[offset].equalsIgnoreCase("**")) {
                type = ClearHandlerType.ALL_INCLUDING_ARMOR;
            }
            else if (!args[offset].equalsIgnoreCase("*")) {
                final String[] split2;
                final String[] split = split2 = args[offset].split(",");
                for (final String item : split2) {
                    final String[] itemParts = item.split(":");
                    short data;
                    try {
                        data = Short.parseShort(itemParts[1]);
                    }
                    catch (final Exception e) {
                        data = 0;
                    }
                    try {
                        items.add(new Item(this.ess.getItemDb().get(itemParts[0]).getType(), data));
                    }
                    catch (final Exception ex) {}
                }
                type = ClearHandlerType.SPECIFIC_ITEM;
            }
        }
        if (type != ClearHandlerType.SPECIFIC_ITEM) {
            final boolean armor = type == ClearHandlerType.ALL_INCLUDING_ARMOR;
            if (showExtended) {
                sender.sendTl(armor ? "inventoryClearingAllArmor" : "inventoryClearingAllItems", player.getDisplayName());
            }
            Inventories.removeItems(player, item -> true, armor);
        }
        else {
            for (final Item item2 : items) {
                final ItemStack stack = new ItemStack(item2.getMaterial());
                if (VersionUtil.PRE_FLATTENING) {
                    stack.setDurability(item2.getData());
                }
                if (amount < -1) {
                    throw new TranslatableException("cannotRemoveNegativeItems", new Object[0]);
                }
                if (amount == -1) {
                    final int removedAmount = Inventories.removeItemSimilar(player, stack, true);
                    if (removedAmount <= 0 && !showExtended) {
                        continue;
                    }
                    sender.sendTl("inventoryClearingStack", removedAmount, stack.getType().toString().toLowerCase(Locale.ENGLISH), player.getDisplayName());
                }
                else if (Inventories.removeItemAmount(player, stack, amount)) {
                    sender.sendTl("inventoryClearingStack", amount, stack.getType().toString().toLowerCase(Locale.ENGLISH), player.getDisplayName());
                }
                else {
                    if (!showExtended) {
                        continue;
                    }
                    sender.sendTl("inventoryClearFail", player.getDisplayName(), amount, stack.getType().toString().toLowerCase(Locale.ENGLISH));
                }
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (user.isAuthorized("essentials.clearinventory.others")) {
            if (args.length == 1) {
                final List<String> options = this.getPlayers(server, user);
                if (user.isAuthorized("essentials.clearinventory.all") || user.isAuthorized("essentials.clearinventory.multiple")) {
                    options.add("*");
                }
                return options;
            }
            if (args.length == 2) {
                final List<String> items = new ArrayList<String>(this.getItems());
                items.add("*");
                items.add("**");
                return items;
            }
            return Collections.emptyList();
        }
        else {
            if (args.length == 1) {
                final List<String> items = new ArrayList<String>(this.getItems());
                items.add("*");
                items.add("**");
                return items;
            }
            return Collections.emptyList();
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = this.getPlayers(server, sender);
            options.add("*");
            return options;
        }
        if (args.length == 2) {
            final List<String> items = new ArrayList<String>(this.getItems());
            items.add("*");
            items.add("**");
            return items;
        }
        return Collections.emptyList();
    }
    
    private String formatCommand(final String commandLabel, final String[] args) {
        return "/" + commandLabel + " " + StringUtil.joinList(" ", (Object[])args);
    }
    
    private enum ClearHandlerType
    {
        ALL_EXCEPT_ARMOR, 
        ALL_INCLUDING_ARMOR, 
        SPECIFIC_ITEM;
    }
    
    private static class Item
    {
        private final Material material;
        private final short data;
        
        Item(final Material material, final short data) {
            this.material = material;
            this.data = data;
        }
        
        public Material getMaterial() {
            return this.material;
        }
        
        public short getData() {
            return this.data;
        }
    }
}
