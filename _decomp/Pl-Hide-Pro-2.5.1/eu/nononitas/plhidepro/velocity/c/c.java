// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.c;

import java.util.Optional;
import net.luckperms.api.context.ContextSet;
import net.luckperms.api.query.QueryOptions;
import net.luckperms.api.context.ImmutableContextSet;
import net.luckperms.api.LuckPermsProvider;
import com.velocitypowered.api.proxy.ServerConnection;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import com.velocitypowered.api.proxy.Player;

public class c
{
    private final Player a;
    
    public c(final Player a) {
        this.a = a;
    }
    
    public boolean a(final String s) {
        final Optional currentServer = this.a.getCurrentServer();
        String name;
        if (!currentServer.isPresent()) {
            name = PlHideProVelocity.h().m().get(this.a.getUniqueId());
        }
        else {
            name = currentServer.get().getServerInfo().getName();
        }
        return LuckPermsProvider.get().getUserManager().getUser(this.a.getUniqueId()).getCachedData().getPermissionData(QueryOptions.contextual((ContextSet)ImmutableContextSet.of("world", name))).checkPermission(s).asBoolean();
    }
}
