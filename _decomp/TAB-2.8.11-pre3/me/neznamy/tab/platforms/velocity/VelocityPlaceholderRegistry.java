// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import java.util.Iterator;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import java.util.Map;
import java.util.ArrayList;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.List;
import com.velocitypowered.api.proxy.ProxyServer;
import me.neznamy.tab.shared.placeholders.PlaceholderRegistry;

public class VelocityPlaceholderRegistry implements PlaceholderRegistry
{
    private ProxyServer server;
    
    public VelocityPlaceholderRegistry(final ProxyServer server) {
        this.server = server;
    }
    
    @Override
    public List<Placeholder> registerPlaceholders() {
        final List<Placeholder> placeholders = new ArrayList<Placeholder>();
        for (final Map.Entry<String, String> servers : this.server.getConfiguration().getServers().entrySet()) {
            placeholders.add(new ServerPlaceholder("%online_" + servers.getKey() + "%", 1000) {
                @Override
                public String get() {
                    return VelocityPlaceholderRegistry.this.server.getServer((String)servers.getKey()).get().getPlayersConnected().size() + "";
                }
            });
        }
        return placeholders;
    }
}
