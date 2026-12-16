// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.Trade;
import net.ess3.api.IUser;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignHeal extends EssentialsSign
{
    public SignHeal() {
        super("Heal");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 1, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        if (player.getBase().getHealth() == 0.0) {
            throw new SignException("healDead", new Object[0]);
        }
        final double amount = player.getBase().getMaxHealth();
        final Trade charge = this.getTrade(sign, 1, ess);
        charge.isAffordableFor(player);
        player.getBase().setHealth(amount);
        player.getBase().setFoodLevel(20);
        player.getBase().setFireTicks(0);
        player.sendTl("youAreHealed", new Object[0]);
        charge.charge(player);
        Trade.log("Sign", "Heal", "Interact", username, null, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
