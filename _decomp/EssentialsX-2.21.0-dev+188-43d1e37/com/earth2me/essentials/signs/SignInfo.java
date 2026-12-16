// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.textreader.IText;
import com.earth2me.essentials.Trade;
import java.io.IOException;
import com.earth2me.essentials.textreader.TextPager;
import com.earth2me.essentials.textreader.KeywordReplacer;
import com.earth2me.essentials.textreader.TextInput;
import net.ess3.api.IUser;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignInfo extends EssentialsSign
{
    public SignInfo() {
        super("Info");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        this.validateTrade(sign, 3, ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        final Trade charge = this.getTrade(sign, 3, ess);
        charge.isAffordableFor(player);
        final String chapter = sign.getLine(1);
        final String page = sign.getLine(2);
        try {
            player.setDisplayNick();
            final IText input = new TextInput(player.getSource(), "info", true, ess);
            final IText output = new KeywordReplacer(input, player.getSource(), ess);
            final TextPager pager = new TextPager(output);
            pager.showPage(chapter, page, null, player.getSource());
        }
        catch (final IOException ex) {
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
        charge.charge(player);
        Trade.log("Sign", "Info", "Interact", username, null, username, charge, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
}
