// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.api;

import net.ess3.api.InvalidNameException;
import java.io.File;
import java.util.UUID;
import com.earth2me.essentials.IUser;
import java.util.Collection;
import com.earth2me.essentials.commands.WarpNotFoundException;
import org.bukkit.Location;
import com.earth2me.essentials.IConf;

@Deprecated
public interface IWarps extends IConf
{
    Location getWarp(final String warp) throws WarpNotFoundException;
    
    boolean isWarp(final String name);
    
    Collection<String> getList();
    
    int getCount();
    
    void removeWarp(final String name) throws Exception;
    
    void setWarp(final String name, final Location loc) throws Exception;
    
    void setWarp(final IUser user, final String name, final Location loc) throws Exception;
    
    UUID getLastOwner(final String warp) throws WarpNotFoundException;
    
    boolean isEmpty();
    
    @Deprecated
    File getWarpFile(final String name) throws InvalidNameException;
}
