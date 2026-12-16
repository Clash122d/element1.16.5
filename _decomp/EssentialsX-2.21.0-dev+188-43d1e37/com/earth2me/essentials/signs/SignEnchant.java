// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.Trade;
import java.util.Locale;
import net.ess3.api.IUser;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.ChargeException;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.Enchantments;
import net.ess3.provider.MaterialTagProvider;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignEnchant extends EssentialsSign
{
    public SignEnchant() {
        super("Enchant");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final String itemName = sign.getLine(1);
        final MaterialTagProvider tagProvider = ess.provider(MaterialTagProvider.class);
        ItemStack stack;
        try {
            stack = ((itemName.equals("*") || itemName.equalsIgnoreCase("any") || (tagProvider != null && tagProvider.tagExists(itemName))) ? null : this.getItemStack(sign.getLine(1), 1, ess));
        }
        catch (final SignException e) {
            sign.setLine(1, "§c<item|any>");
            throw e;
        }
        final String[] enchantLevel = sign.getLine(2).split(":");
        int level = 1;
        final Enchantment enchantment = Enchantments.getByName(enchantLevel[0]);
        if (enchantment == null) {
            sign.setLine(2, "§c<enchant>");
            throw new SignException("enchantmentNotFound", new Object[0]);
        }
        if (enchantLevel.length > 1) {
            try {
                level = Integer.parseInt(enchantLevel[1]);
            }
            catch (final NumberFormatException ex) {
                sign.setLine(2, "§c<enchant>");
                throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
            }
        }
        final boolean allowUnsafe = ess.getSettings().allowUnsafeEnchantments() && player.isAuthorized("essentials.enchantments.allowunsafe") && player.isAuthorized("essentials.signs.enchant.allowunsafe");
        if (level < 0 || (!allowUnsafe && level > enchantment.getMaxLevel())) {
            level = enchantment.getMaxLevel();
            sign.setLine(2, enchantLevel[0] + ":" + level);
        }
        try {
            if (stack != null) {
                if (allowUnsafe) {
                    stack.addUnsafeEnchantment(enchantment, level);
                }
                else {
                    stack.addEnchantment(enchantment, level);
                }
            }
        }
        catch (final Throwable ex2) {
            throw new SignException(ex2, "errorWithMessage", new Object[] { ex2.getMessage() });
        }
        this.getTrade(sign, 3, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final ItemStack playerHand = Inventories.getItemInHand(player.getBase());
        final MaterialTagProvider tagProvider = ess.provider(MaterialTagProvider.class);
        final String itemName = sign.getLine(1);
        final ItemStack search = (itemName.equals("*") || itemName.equalsIgnoreCase("any") || (tagProvider != null && tagProvider.tagExists(itemName) && tagProvider.isTagged(itemName, playerHand.getType()))) ? null : this.getItemStack(itemName, 1, ess);
        final Trade charge = this.getTrade(sign, 3, ess);
        charge.isAffordableFor(player);
        final String[] enchantLevel = sign.getLine(2).split(":");
        final Enchantment enchantment = Enchantments.getByName(enchantLevel[0]);
        if (enchantment == null) {
            throw new SignException("enchantmentNotFound", new Object[0]);
        }
        int level = 1;
        if (enchantLevel.length > 1) {
            try {
                level = Integer.parseInt(enchantLevel[1]);
            }
            catch (final NumberFormatException ex) {
                throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
            }
        }
        if (playerHand == null || playerHand.getAmount() != 1 || (playerHand.containsEnchantment(enchantment) && playerHand.getEnchantmentLevel(enchantment) == level)) {
            throw new SignException("missingItems", new Object[] { 1, sign.getLine(1) });
        }
        if (search != null && playerHand.getType() != search.getType()) {
            throw new SignException("missingItems", new Object[] { 1, search.getType().toString().toLowerCase(Locale.ENGLISH).replace('_', ' ') });
        }
        try {
            if (level == 0) {
                playerHand.removeEnchantment(enchantment);
            }
            else if (ess.getSettings().allowUnsafeEnchantments() && player.isAuthorized("essentials.signs.enchant.allowunsafe")) {
                playerHand.addUnsafeEnchantment(enchantment, level);
            }
            else {
                playerHand.addEnchantment(enchantment, level);
            }
        }
        catch (final Exception ex2) {
            throw new SignException(ex2, "errorWithMessage", new Object[] { ex2.getMessage() });
        }
        final String enchantmentName = Enchantments.getRealName(enchantment);
        if (level == 0) {
            player.sendTl("enchantmentRemoved", enchantmentName.replace('_', ' '));
        }
        else {
            player.sendTl("enchantmentApplied", enchantmentName.replace('_', ' '));
        }
        charge.charge(player);
        Trade.log("Sign", "Enchant", "Interact", username, charge, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
        player.getBase().updateInventory();
        return true;
    }
}
