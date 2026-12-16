// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.craftbukkit;

import java.util.Iterator;
import java.util.Set;
import org.bukkit.BanList;
import org.bukkit.BanEntry;
import com.earth2me.essentials.User;
import net.ess3.api.IEssentials;

public final class BanLookup
{
    private BanLookup() {
    }
    
    public static Boolean isBanned(final IEssentials ess, final User user) {
        return isBanned(ess, user.getName());
    }
    
    public static Boolean isBanned(final IEssentials ess, final String name) {
        return getBanEntry(ess, name) != null;
    }
    
    public static BanEntry getBanEntry(final IEssentials ess, final String name) {
        final Set benteries = ess.getServer().getBanList(BanList.Type.NAME).getBanEntries();
        for (final Object ob : benteries) {
            final BanEntry banEnt = (BanEntry)ob;
            if (banEnt.getTarget().equals(name)) {
                return banEnt;
            }
        }
        return null;
    }
}
