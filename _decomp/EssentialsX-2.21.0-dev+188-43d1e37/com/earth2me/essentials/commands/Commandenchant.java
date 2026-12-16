// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.MetaItemStack;
import com.earth2me.essentials.utils.StringUtil;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import com.earth2me.essentials.Enchantments;
import java.util.TreeSet;
import net.ess3.api.TranslatableException;
import org.bukkit.Material;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandenchant extends EssentialsCommand
{
    public Commandenchant() {
        super("enchant");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack stack = user.getItemInHand();
        if (stack == null || stack.getType() == Material.AIR) {
            throw new TranslatableException("nothingInHand", new Object[0]);
        }
        if (args.length == 0) {
            final Set<String> usableEnchants = new TreeSet<String>();
            for (final Map.Entry<String, Enchantment> entry : Enchantments.entrySet()) {
                final String name = Enchantments.getRealName(entry.getValue());
                if (usableEnchants.contains(name) || (user.isAuthorized("essentials.enchantments." + name) && entry.getValue().canEnchantItem(stack))) {
                    usableEnchants.add(entry.getKey());
                }
            }
            throw new NotEnoughArgumentsException(user.playerTl("enchantments", StringUtil.joinList(usableEnchants.toArray())));
        }
        int level = 1;
        if (args.length > 1) {
            try {
                level = Integer.parseInt(args[1]);
            }
            catch (final NumberFormatException ex) {
                throw new NotEnoughArgumentsException();
            }
        }
        final MetaItemStack metaStack = new MetaItemStack(stack);
        final Enchantment enchantment = metaStack.getEnchantment(user, args[0]);
        metaStack.addEnchantment(user.getSource(), this.ess.getSettings().allowUnsafeEnchantments() && user.isAuthorized("essentials.enchantments.allowunsafe"), enchantment, level);
        stack.setItemMeta(metaStack.getItemStack().getItemMeta());
        user.getBase().updateInventory();
        final String enchantName = Enchantments.getRealName(enchantment).replace('_', ' ');
        if (level == 0) {
            user.sendTl("enchantmentRemoved", enchantName);
        }
        else {
            user.sendTl("enchantmentApplied", enchantName);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(Enchantments.keySet());
        }
        if (args.length != 2) {
            return Collections.emptyList();
        }
        final Enchantment enchantment = Enchantments.getByName(args[0]);
        if (enchantment == null) {
            return Collections.emptyList();
        }
        final int min = enchantment.getStartLevel();
        final int max = enchantment.getMaxLevel();
        final List<String> options = Lists.newArrayList();
        for (int i = min; i <= max; ++i) {
            options.add(Integer.toString(i));
        }
        return options;
    }
}
