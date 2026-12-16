// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import net.ess3.provider.ContainerProvider;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignCartography extends EssentialsSign
{
    public SignCartography() {
        super("Cartography");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) {
        if (ess.provider(ContainerProvider.class) == null) {
            player.sendTl("unsupportedBrand", new Object[0]);
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) {
        ess.provider(ContainerProvider.class).openCartographyTable(player.getBase());
        return true;
    }
}
