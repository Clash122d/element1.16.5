// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.World;
import java.util.Iterator;
import java.util.Map;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.earth2me.essentials.MetaItemStack;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.VersionUtil;
import net.ess3.api.TranslatableException;
import java.util.Locale;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandgive extends EssentialsLoopCommand
{
    public Commandgive() {
        super("give");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        ItemStack stack = this.ess.getItemDb().get(args[1]);
        final String itemname = stack.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).canSpawnItem(stack.getType())) {
            throw new TranslatableException("cantSpawnItem", new Object[] { itemname });
        }
        try {
            if (args.length > 3 && VersionUtil.PRE_FLATTENING && NumberUtil.isInt(args[2]) && NumberUtil.isInt(args[3])) {
                stack.setAmount(Integer.parseInt(args[2]));
                stack.setDurability(Short.parseShort(args[3]));
            }
            else if (args.length > 2 && Integer.parseInt(args[2]) > 0) {
                stack.setAmount(Integer.parseInt(args[2]));
            }
            else if (this.ess.getSettings().getDefaultStackSize() > 0) {
                stack.setAmount(this.ess.getSettings().getDefaultStackSize());
            }
            else if (this.ess.getSettings().getOversizedStackSize() > 0 && sender.isAuthorized("essentials.oversizedstacks")) {
                stack.setAmount(this.ess.getSettings().getOversizedStackSize());
            }
        }
        catch (final NumberFormatException e) {
            throw new NotEnoughArgumentsException();
        }
        final MetaItemStack metaStack = new MetaItemStack(stack);
        if (!metaStack.canSpawn(this.ess)) {
            throw new TranslatableException("unableToSpawnItem", new Object[] { itemname });
        }
        if (args.length > 3) {
            boolean allowUnsafe = this.ess.getSettings().allowUnsafeEnchantments();
            if (allowUnsafe && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.enchantments.allowunsafe")) {
                allowUnsafe = false;
            }
            final int metaStart = NumberUtil.isInt(args[3]) ? 4 : 3;
            if (args.length > metaStart) {
                metaStack.parseStringMeta(sender, allowUnsafe, args, metaStart, this.ess);
            }
            stack = metaStack.getItemStack();
        }
        if (stack.getType() == Material.AIR) {
            throw new TranslatableException("cantSpawnItem", new Object[] { "Air" });
        }
        final String itemName = stack.getType().toString().toLowerCase(Locale.ENGLISH).replace('_', ' ');
        final boolean isDropItemsIfFull = this.ess.getSettings().isDropItemsIfFull();
        final ItemStack finalStack = stack;
        this.loopOnlinePlayersConsumer(server, sender, false, true, args[0], player -> {
            sender.sendTl("giveSpawn", finalStack.getAmount(), itemName, player.getDisplayName());
            final Map<Integer, ItemStack> leftovers = Inventories.addItem(player.getBase(), player.isAuthorized("essentials.oversizedstacks") ? this.ess.getSettings().getOversizedStackSize() : 0, finalStack);
            leftovers.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ItemStack item = iterator.next();
                if (isDropItemsIfFull) {
                    final World w = player.getWorld();
                    w.dropItemNaturally(player.getLocation(), item);
                }
                else {
                    sender.sendTl("giveSpawnFailure", item.getAmount(), itemName, player.getDisplayName());
                }
            }
            player.getBase().updateInventory();
        });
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
            return Lists.newArrayList((Object[])new String[] { "1", "64" });
        }
        if (args.length == 4) {
            return Lists.newArrayList((Object[])new String[] { "0" });
        }
        return Collections.emptyList();
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) {
    }
}
