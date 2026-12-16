// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.TriState;
import com.earth2me.essentials.utils.MaterialUtil;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commanditemname extends EssentialsCommand
{
    public static final String PERM_PREFIX = "essentials.itemname.prevent-type.";
    
    public Commanditemname() {
        super("itemname");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack item = Inventories.getItemInHand(user.getBase());
        if (item == null || MaterialUtil.isAir(item.getType())) {
            user.sendTl("itemnameInvalidItem", new Object[0]);
            return;
        }
        final TriState wildcard = user.isAuthorizedExact("essentials.itemname.prevent-type.*");
        final TriState material = user.isAuthorizedExact("essentials.itemname.prevent-type." + item.getType().name().toLowerCase());
        if ((wildcard == TriState.TRUE && material != TriState.FALSE) || (wildcard != TriState.TRUE && material == TriState.TRUE)) {
            user.sendTl("itemnameInvalidItem", new Object[0]);
            return;
        }
        String name = FormatUtil.formatString(user, "essentials.itemname", EssentialsCommand.getFinalArg(args, 0)).trim();
        if (name.isEmpty()) {
            name = null;
        }
        final ItemMeta im = item.getItemMeta();
        im.setDisplayName(name);
        item.setItemMeta(im);
        user.sendTl((name == null) ? "itemnameClear" : "itemnameSuccess", name);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final ItemStack item = Inventories.getItemInHand(user.getBase());
            if (item != null && !MaterialUtil.isAir(item.getType()) && item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                return Lists.newArrayList((Object[])new String[] { FormatUtil.unformatString(user, "essentials.itemname", item.getItemMeta().getDisplayName()) });
            }
        }
        return Collections.emptyList();
    }
}
