// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.metadata;

import java.util.Collections;
import me.lucko.helper.utils.Tps;

public final class TpsMetadataProvider implements ServerMetadataProvider
{
    public static final ServerMetadataProvider INSTANCE;
    
    private TpsMetadataProvider() {
    }
    
    @Override
    public Iterable<ServerMetadata> provide() {
        if (!Tps.isReadSupported()) {
            return (Iterable<ServerMetadata>)Collections.emptyList();
        }
        final Tps tps = Tps.read();
        return Collections.singleton(ServerMetadata.of("tps", tps, Tps.class));
    }
    
    static {
        INSTANCE = new TpsMetadataProvider();
    }
}
