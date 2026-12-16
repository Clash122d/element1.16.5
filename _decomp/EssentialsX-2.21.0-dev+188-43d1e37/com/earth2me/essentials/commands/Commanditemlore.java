// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Locale;
import com.google.common.collect.Lists;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.List;
import java.util.ArrayList;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.MaterialUtil;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commanditemlore extends EssentialsCommand
{
    public Commanditemlore() {
        super("itemlore");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack item = Inventories.getItemInHand(user.getBase());
        if (item == null || MaterialUtil.isAir(item.getType())) {
            throw new TranslatableException("itemloreInvalidItem", new Object[0]);
        }
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final ItemMeta im = item.getItemMeta();
        final int loreSize = im.hasLore() ? im.getLore().size() : 0;
        if (args[0].equalsIgnoreCase("add") && args.length > 1) {
            if (loreSize >= this.ess.getSettings().getMaxItemLore() && !user.isAuthorized("essentials.itemlore.bypass")) {
                throw new TranslatableException("itemloreMaxLore", new Object[0]);
            }
            final String line = FormatUtil.formatString(user, "essentials.itemlore", EssentialsCommand.getFinalArg(args, 1)).trim();
            final List<String> lore = im.hasLore() ? im.getLore() : new ArrayList<String>();
            lore.add(line);
            im.setLore((List)lore);
            item.setItemMeta(im);
            user.sendTl("itemloreSuccess", line);
        }
        else if (args[0].equalsIgnoreCase("clear")) {
            im.setLore((List)new ArrayList());
            item.setItemMeta(im);
            user.sendTl("itemloreClear", new Object[0]);
        }
        else {
            if (!args[0].equalsIgnoreCase("set") || args.length <= 2 || !NumberUtil.isInt(args[1])) {
                throw new NotEnoughArgumentsException();
            }
            if (!im.hasLore()) {
                throw new TranslatableException("itemloreNoLore", new Object[0]);
            }
            final int line2 = Integer.parseInt(args[1]);
            final String newLine = FormatUtil.formatString(user, "essentials.itemlore", EssentialsCommand.getFinalArg(args, 2)).trim();
            final List<String> lore2 = im.getLore();
            try {
                lore2.set(line2 - 1, newLine);
            }
            catch (final Exception e) {
                throw new TranslatableException(e, "itemloreNoLine", new Object[] { line2 });
            }
            im.setLore((List)lore2);
            item.setItemMeta(im);
            user.sendTl("itemloreSuccessLore", line2, newLine);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "add", "set", "clear" });
        }
        if (args.length == 2) {
            final String lowerCase = args[0].toLowerCase(Locale.ENGLISH);
            switch (lowerCase) {
                case "set": {
                    final ItemStack item = Inventories.getItemInHand(user.getBase());
                    if (item != null && !MaterialUtil.isAir(item.getType()) && item.hasItemMeta() && item.getItemMeta().hasLore()) {
                        final List<String> lineNumbers = new ArrayList<String>();
                        for (int i = 1; i <= item.getItemMeta().getLore().size(); ++i) {
                            lineNumbers.add(String.valueOf(i));
                        }
                        return lineNumbers;
                    }
                    return Collections.emptyList();
                }
                default: {
                    return Collections.emptyList();
                }
            }
        }
        else {
            if (args.length == 3) {
                if (args[0].equalsIgnoreCase("set") && NumberUtil.isInt(args[1])) {
                    final int j = Integer.parseInt(args[1]);
                    final ItemStack item2 = Inventories.getItemInHand(user.getBase());
                    if (item2 != null && !MaterialUtil.isAir(item2.getType()) && item2.hasItemMeta() && item2.getItemMeta().hasLore() && item2.getItemMeta().getLore().size() >= j) {
                        return Lists.newArrayList((Object[])new String[] { FormatUtil.unformatString(user, "essentials.itemlore", item2.getItemMeta().getLore().get(j - 1)) });
                    }
                }
                return Collections.emptyList();
            }
            return Collections.emptyList();
        }
    }
}
