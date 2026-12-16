// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.Location;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignWorkbench extends EssentialsSign
{
    public SignWorkbench() {
        super("Workbench");
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) {
        player.getBase().openWorkbench((Location)null, true);
        return true;
    }
}
