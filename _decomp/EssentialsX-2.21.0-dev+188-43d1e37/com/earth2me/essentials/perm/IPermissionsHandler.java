// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm;

import com.earth2me.essentials.Essentials;
import java.util.function.Supplier;
import com.earth2me.essentials.User;
import java.util.function.Function;
import com.earth2me.essentials.utils.TriState;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.OfflinePlayer;

public interface IPermissionsHandler
{
    boolean addToGroup(final OfflinePlayer base, final String group);
    
    boolean removeFromGroup(final OfflinePlayer base, final String group);
    
    String getGroup(final OfflinePlayer base);
    
    List<String> getGroups(final OfflinePlayer base);
    
    List<String> getGroups();
    
    boolean canBuild(final Player base, final String group);
    
    boolean inGroup(final Player base, final String group);
    
    boolean hasPermission(final Player base, final String node);
    
    boolean isPermissionSet(final Player base, final String node);
    
    TriState isPermissionSetExact(final Player base, final String node);
    
    String getPrefix(final Player base);
    
    String getSuffix(final Player base);
    
    void registerContext(final String context, final Function<User, Iterable<String>> calculator, final Supplier<Iterable<String>> suggestions);
    
    void unregisterContexts();
    
    String getBackendName();
    
    boolean tryProvider(final Essentials ess);
}
