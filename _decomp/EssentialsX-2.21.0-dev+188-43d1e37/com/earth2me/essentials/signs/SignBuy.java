// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import net.ess3.api.MaxMoneyException;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.ChargeException;
import net.ess3.api.IUser;
import java.math.BigDecimal;
import com.earth2me.essentials.Trade;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignBuy extends EssentialsSign
{
    public SignBuy() {
        super("Buy");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 1, 2, player, ess);
        this.validateTrade(sign, 3, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException, MaxMoneyException {
        Trade items = this.getTrade(sign, 1, 2, player, ess);
        Trade charge = this.getTrade(sign, 3, ess);
        if (ess.getSettings().isAllowBulkBuySell() && player.getBase().isSneaking()) {
            final ItemStack heldItem = player.getItemInHand();
            if (items.getItemStack().isSimilar(heldItem)) {
                final int initialItemAmount = items.getItemStack().getAmount();
                final int newItemAmount = heldItem.getAmount();
                final ItemStack item = items.getItemStack();
                item.setAmount(newItemAmount);
                items = new Trade(item, ess);
                final BigDecimal chargeAmount = charge.getMoney();
                BigDecimal pricePerSingleItem = chargeAmount.divide(new BigDecimal(initialItemAmount));
                pricePerSingleItem = pricePerSingleItem.multiply(new BigDecimal(newItemAmount));
                charge = new Trade(pricePerSingleItem, ess);
            }
        }
        charge.isAffordableFor(player);
        if (!items.pay(player)) {
            throw new ChargeException("inventoryFull", new Object[0]);
        }
        charge.charge(player);
        Trade.log("Sign", "Buy", "Interact", username, charge, username, items, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
