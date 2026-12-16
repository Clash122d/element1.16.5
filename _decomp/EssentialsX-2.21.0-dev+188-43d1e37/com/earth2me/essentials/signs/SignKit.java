// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.commands.NoChargeException;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.Kit;
import net.ess3.api.IUser;
import java.util.Locale;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignKit extends EssentialsSign
{
    public SignKit() {
        super("Kit");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 3, ess);
        final String kitName = sign.getLine(1).toLowerCase(Locale.ENGLISH).trim();
        if (kitName.isEmpty()) {
            sign.setLine(1, "§dKit name!");
            return false;
        }
        try {
            ess.getKits().getKit(kitName);
        }
        catch (final Exception ex) {
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
        final String group = sign.getLine(2);
        if ("Everyone".equalsIgnoreCase(group) || "Everybody".equalsIgnoreCase(group)) {
            sign.setLine(2, "§2Everyone");
        }
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final String kitName = sign.getLine(1).toLowerCase(Locale.ENGLISH).trim();
        final String group = sign.getLine(2).trim();
        if ((!group.isEmpty() && ("§2Everyone".equals(group) || player.inGroup(group))) || (group.isEmpty() && player.isAuthorized("essentials.kits." + kitName))) {
            final Trade charge = this.getTrade(sign, 3, ess);
            charge.isAffordableFor(player);
            try {
                final Kit kit = new Kit(kitName, ess);
                kit.checkDelay(player);
                kit.setTime(player);
                kit.expandItems(player);
                charge.charge(player);
                Trade.log("Sign", "Kit", "Interact", username, null, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
            }
            catch (final NoChargeException ex) {
                return false;
            }
            catch (final Exception ex2) {
                throw new SignException(ex2, "errorWithMessage", new Object[] { ex2.getMessage() });
            }
            return true;
        }
        if (group.isEmpty()) {
            throw new SignException("noKitPermission", new Object[] { "essentials.kits." + kitName });
        }
        throw new SignException("noKitGroup", new Object[] { group });
    }
}
