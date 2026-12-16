// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import org.bukkit.inventory.ItemStack;
import net.ess3.api.IUser;
import java.math.BigDecimal;
import com.earth2me.essentials.Trade;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignSell extends EssentialsSign
{
    public SignSell() {
        super("Sell");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 1, 2, player, ess);
        this.validateTrade(sign, 3, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException, MaxMoneyException {
        Trade charge = this.getTrade(sign, 1, 2, player, ess);
        Trade money = this.getTrade(sign, 3, ess);
        if (ess.getSettings().isAllowBulkBuySell() && player.getBase().isSneaking()) {
            final ItemStack heldItem = player.getItemInHand();
            if (charge.getItemStack().isSimilar(heldItem)) {
                final int initialItemAmount = charge.getItemStack().getAmount();
                final int newItemAmount = heldItem.getAmount();
                final ItemStack item = charge.getItemStack();
                item.setAmount(newItemAmount);
                charge = new Trade(item, ess);
                final BigDecimal chargeAmount = money.getMoney();
                BigDecimal pricePerSingleItem = chargeAmount.divide(new BigDecimal(initialItemAmount));
                pricePerSingleItem = pricePerSingleItem.multiply(new BigDecimal(newItemAmount));
                pricePerSingleItem = pricePerSingleItem.multiply(ess.getSettings().getMultiplier(player));
                money = new Trade(pricePerSingleItem, ess);
            }
        }
        charge.isAffordableFor(player);
        money.pay(player, Trade.OverflowType.DROP);
        charge.charge(player);
        Trade.log("Sign", "Sell", "Interact", username, charge, username, money, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
