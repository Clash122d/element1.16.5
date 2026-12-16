// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.md_5.bungee.ServerConnection;
import net.skinsrestorer.shared.listeners.event.SRProxyMessageEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.skinsrestorer.shared.listeners.SRProxyMessageAdapter;
import net.md_5.bungee.api.plugin.Listener;

public class ProxyMessageListener implements Listener
{
    final SRProxyMessageAdapter adapter;
    
    @EventHandler
    public void onPluginMessage(final PluginMessageEvent event) {
        this.adapter.handlePluginMessage(this.wrap(event));
    }
    
    SRProxyMessageEvent wrap(final PluginMessageEvent event) {
        return new SRProxyMessageEvent() {
            @Override
            public boolean isCancelled() {
                return event.isCancelled();
            }
            
            @Override
            public void setCancelled(final boolean cancelled) {
                event.setCancelled(cancelled);
            }
            
            @Override
            public byte[] getData() {
                return event.getData();
            }
            
            @Override
            public boolean isServerConnection() {
                return event.getSender() instanceof ServerConnection;
            }
            
            @Override
            public String getChannel() {
                return event.getTag();
            }
        };
    }
    
    @Inject
    public ProxyMessageListener(final SRProxyMessageAdapter adapter) {
        this.adapter = adapter;
    }
}
