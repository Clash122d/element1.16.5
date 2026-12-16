// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.earth2me.essentials.MetaItemStack;
import net.ess3.api.TranslatableException;
import java.util.Locale;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commanditem extends EssentialsCommand
{
    public Commanditem() {
        super("item");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        ItemStack stack = this.ess.getItemDb().get(args[0]);
        final String itemname = stack.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (!user.canSpawnItem(stack.getType())) {
            throw new TranslatableException("cantSpawnItem", new Object[] { itemname });
        }
        try {
            if (args.length > 1 && Integer.parseInt(args[1]) > 0) {
                stack.setAmount(Integer.parseInt(args[1]));
            }
            else if (this.ess.getSettings().getDefaultStackSize() > 0) {
                stack.setAmount(this.ess.getSettings().getDefaultStackSize());
            }
            else if (this.ess.getSettings().getOversizedStackSize() > 0 && user.isAuthorized("essentials.oversizedstacks")) {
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
        if (args.length > 2) {
            final boolean allowUnsafe = this.ess.getSettings().allowUnsafeEnchantments() && user.isAuthorized("essentials.enchantments.allowunsafe");
            metaStack.parseStringMeta(user.getSource(), allowUnsafe, args, 2, this.ess);
            stack = metaStack.getItemStack();
        }
        if (stack.getType() == Material.AIR) {
            throw new TranslatableException("cantSpawnItem", new Object[] { "Air" });
        }
        final String displayName = stack.getType().toString().toLowerCase(Locale.ENGLISH).replace('_', ' ');
        user.sendTl("itemSpawn", stack.getAmount(), displayName);
        Inventories.addItem(user.getBase(), user.isAuthorized("essentials.oversizedstacks") ? this.ess.getSettings().getOversizedStackSize() : 0, stack);
        user.getBase().updateInventory();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getItems();
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "1", "64" });
        }
        if (args.length == 3) {
            return Lists.newArrayList((Object[])new String[] { "0" });
        }
        return Collections.emptyList();
    }
}
