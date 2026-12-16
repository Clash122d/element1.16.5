// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import net.md_5.bungee.api.config.ServerInfo;
import java.util.Map;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import de.myzelyam.api.vanish.BungeeVanishAPI;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import net.md_5.bungee.api.ProxyServer;
import java.util.ArrayList;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.List;
import me.neznamy.tab.shared.placeholders.PlaceholderRegistry;

public class BungeePlaceholderRegistry implements PlaceholderRegistry
{
    @Override
    public List<Placeholder> registerPlaceholders() {
        final List<Placeholder> placeholders = new ArrayList<Placeholder>();
        if (ProxyServer.getInstance().getPluginManager().getPlugin("PremiumVanish") != null) {
            placeholders.add(new ServerPlaceholder("%canseeonline%", 1000) {
                @Override
                public String get() {
                    return TAB.getInstance().getPlayers().size() - BungeeVanishAPI.getInvisiblePlayers().size() + "";
                }
            });
            placeholders.add(new ServerPlaceholder("%canseestaffonline%", 1000) {
                @Override
                public String get() {
                    int count = 0;
                    for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                        if (!((BungeeTabPlayer)all).isVanished() && all.isStaff()) {
                            ++count;
                        }
                    }
                    return count + "";
                }
            });
        }
        placeholders.add(new PlayerPlaceholder("%displayname%", 500) {
            @Override
            public String get(final TabPlayer p) {
                return ((ProxiedPlayer)p.getPlayer()).getDisplayName();
            }
        });
        for (final Map.Entry<String, ServerInfo> server : ProxyServer.getInstance().getServers().entrySet()) {
            placeholders.add(new ServerPlaceholder("%online_" + server.getKey() + "%", 1000) {
                @Override
                public String get() {
                    return server.getValue().getPlayers().size() + "";
                }
            });
            placeholders.add(new ServerPlaceholder("%canseeonline_" + server.getKey() + "%", 1000) {
                @Override
                public String get() {
                    int count = server.getValue().getPlayers().size();
                    for (final ProxiedPlayer p : server.getValue().getPlayers()) {
                        if (((BungeeTabPlayer)TAB.getInstance().getPlayer(p.getUniqueId())).isVanished()) {
                            --count;
                        }
                    }
                    return count + "";
                }
            });
        }
        return placeholders;
    }
}
