// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.ChargeException;
import org.bukkit.Material;
import java.util.List;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.craftbukkit.Inventories;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.MaterialUtil;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandrepair extends EssentialsCommand
{
    public Commandrepair() {
        super("repair");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0 || args[0].equalsIgnoreCase("hand") || !user.isAuthorized("essentials.repair.all")) {
            this.repairHand(user);
        }
        else {
            if (!args[0].equalsIgnoreCase("all")) {
                throw new NotEnoughArgumentsException();
            }
            final Trade charge = new Trade("repair-all", this.ess);
            charge.isAffordableFor(user);
            this.repairAll(user);
            charge.charge(user);
        }
    }
    
    public void repairHand(final User user) throws Exception {
        final ItemStack item = user.getItemInHand();
        if (item == null || item.getType().isBlock() || MaterialUtil.getDamage(item) == 0) {
            throw new TranslatableException("repairInvalidType", new Object[0]);
        }
        if (!item.getEnchantments().isEmpty() && !this.ess.getSettings().getRepairEnchanted() && !user.isAuthorized("essentials.repair.enchanted")) {
            throw new TranslatableException("repairEnchanted", new Object[0]);
        }
        final String itemName = item.getType().toString().toLowerCase(Locale.ENGLISH);
        final Trade charge = this.getCharge(item.getType());
        charge.isAffordableFor(user);
        this.repairItem(item);
        charge.charge(user);
        user.getBase().updateInventory();
        user.sendTl("repair", itemName.replace('_', ' '));
    }
    
    public void repairAll(final User user) throws Exception {
        final List<String> repaired = new ArrayList<String>();
        this.repairItems(Inventories.getInventory(user.getBase(), false), user, repaired);
        if (user.isAuthorized("essentials.repair.armor")) {
            this.repairItems(user.getBase().getInventory().getArmorContents(), user, repaired);
        }
        user.getBase().updateInventory();
        if (repaired.isEmpty()) {
            throw new TranslatableException("repairNone", new Object[0]);
        }
        user.sendTl("repair", StringUtil.joinList(repaired));
    }
    
    private void repairItem(final ItemStack item) throws Exception {
        final Material material = item.getType();
        if (material.isBlock() || material.getMaxDurability() < 1) {
            throw new TranslatableException("repairInvalidType", new Object[0]);
        }
        if (MaterialUtil.getDamage(item) == 0) {
            throw new TranslatableException("repairAlreadyFixed", new Object[0]);
        }
        MaterialUtil.setDamage(item, 0);
    }
    
    private void repairItems(final ItemStack[] items, final IUser user, final List<String> repaired) {
        for (final ItemStack item : items) {
            Label_0200: {
                if (item != null && !item.getType().isBlock()) {
                    if (MaterialUtil.getDamage(item) != 0) {
                        final String itemName = item.getType().toString().toLowerCase(Locale.ENGLISH);
                        final Trade charge = this.getCharge(item.getType());
                        try {
                            charge.isAffordableFor(user);
                        }
                        catch (final ChargeException ex) {
                            user.sendMessage(ex.getMessage());
                            break Label_0200;
                        }
                        if (item.getEnchantments().isEmpty() || this.ess.getSettings().getRepairEnchanted() || user.isAuthorized("essentials.repair.enchanted")) {
                            try {
                                this.repairItem(item);
                            }
                            catch (final Exception e) {
                                break Label_0200;
                            }
                            try {
                                charge.charge(user);
                            }
                            catch (final ChargeException ex) {
                                user.sendMessage(ex.getMessage());
                            }
                            repaired.add(itemName.replace('_', ' '));
                        }
                    }
                }
            }
        }
    }
    
    private Trade getCharge(final Material material) {
        final String itemName = material.toString().toLowerCase(Locale.ENGLISH);
        if (VersionUtil.PRE_FLATTENING) {
            final int itemId = material.getId();
            return new Trade("repair-" + itemName.replace('_', '-'), new Trade("repair-" + itemId, new Trade("repair-item", this.ess), this.ess), this.ess);
        }
        return new Trade("repair-" + itemName.replace('_', '-'), new Trade("repair-item", this.ess), this.ess);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "hand" });
            if (user.isAuthorized("essentials.repair.all")) {
                options.add("all");
            }
            return options;
        }
        return Collections.emptyList();
    }
}
