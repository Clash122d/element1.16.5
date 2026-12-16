// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network;

import me.lucko.helper.network.event.NetworkEvent;
import me.lucko.helper.eventbus.EventBus;
import me.lucko.helper.network.metadata.ServerMetadataProvider;
import me.lucko.helper.profiles.Profile;
import java.util.UUID;
import java.util.Map;
import me.lucko.helper.Services;
import java.util.function.Supplier;
import me.lucko.helper.messaging.InstanceData;
import me.lucko.helper.messaging.Messenger;
import me.lucko.helper.terminable.Terminable;

public interface Network extends Terminable
{
    default Network create(final Messenger messenger, final InstanceData instanceData) {
        return new AbstractNetwork(messenger, instanceData);
    }
    
    default Network obtain(final Supplier<Network> ifElse) {
        Network network = Services.get(Network.class).orElse(null);
        if (network == null) {
            network = ifElse.get();
            Services.provide(Network.class, network);
        }
        return network;
    }
    
    Map<String, Server> getServers();
    
    Map<UUID, Profile> getOnlinePlayers();
    
    int getOverallPlayerCount();
    
    void registerMetadataProvider(final ServerMetadataProvider p0);
    
    EventBus<NetworkEvent> getEventBus();
    
    void close();
}
