// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.inventory.InventoryHolder;
import com.earth2me.essentials.ChargeException;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignDisposal extends EssentialsSign
{
    public SignDisposal() {
        super("Disposal");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        if (!player.isAuthorized("essentials.signs.disposal.name")) {
            sign.setLine(1, "");
            sign.setLine(2, "");
            sign.setLine(3, "");
        }
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) {
        String title = (sign.getLine(1) + " " + sign.getLine(2) + " " + sign.getLine(3)).trim();
        if (title.isEmpty()) {
            title = player.playerTl("disposal", new Object[0]);
        }
        player.getBase().openInventory(ess.getServer().createInventory((InventoryHolder)player.getBase(), 36, title));
        return true;
    }
}
