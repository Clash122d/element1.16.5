// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "2.0.0")
public final class BukkitCommandMeta
{
    public static final CloudKey<String> BUKKIT_DESCRIPTION;
    
    private BukkitCommandMeta() {
    }
    
    static {
        BUKKIT_DESCRIPTION = CloudKey.of("bukkit_description", String.class);
    }
}
