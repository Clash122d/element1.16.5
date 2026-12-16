// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.api;

import java.util.concurrent.CompletableFuture;
import net.ess3.api.IUser;
import java.util.Collection;
import org.bukkit.Location;
import com.earth2me.essentials.IConf;

@Deprecated
public interface IJails extends IConf
{
    Location getJail(final String jailName) throws Exception;
    
    Collection<String> getList() throws Exception;
    
    int getCount();
    
    void removeJail(final String jail) throws Exception;
    
    void sendToJail(final IUser user, final String jail, final CompletableFuture<Boolean> future) throws Exception;
    
    void setJail(final String jailName, final Location loc) throws Exception;
    
    void startTransaction();
    
    void stopTransaction(final boolean blocking);
}
