// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.Trade;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.commands.NotEnoughArgumentsException;
import com.earth2me.essentials.commands.Commandrepair;
import net.ess3.api.IUser;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignRepair extends EssentialsSign
{
    public SignRepair() {
        super("Repair");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        final String repairTarget = sign.getLine(1);
        if (repairTarget.isEmpty()) {
            sign.setLine(1, "Hand");
        }
        else if (!repairTarget.equalsIgnoreCase("all") && !repairTarget.equalsIgnoreCase("hand")) {
            sign.setLine(1, "§c<hand|all>");
            throw new SignException("invalidSignLine", new Object[] { 2 });
        }
        this.validateTrade(sign, 2, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final Trade charge = this.getTrade(sign, 2, ess);
        charge.isAffordableFor(player);
        final Commandrepair command = new Commandrepair();
        command.setEssentials(ess);
        try {
            if (sign.getLine(1).equalsIgnoreCase("hand")) {
                command.repairHand(player);
            }
            else {
                if (!sign.getLine(1).equalsIgnoreCase("all")) {
                    throw new NotEnoughArgumentsException();
                }
                command.repairAll(player);
            }
        }
        catch (final TranslatableException ex) {
            throw new SignException(ex.getTlKey(), ex.getArgs());
        }
        catch (final Exception ex2) {
            throw new SignException(ex2, "errorWithMessage", new Object[] { ex2.getMessage() });
        }
        charge.charge(player);
        Trade.log("Sign", "Repair", "Interact", username, null, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
