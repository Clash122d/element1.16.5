// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.listener;

import net.skinsrestorer.shadow.javax.inject.Inject;
import com.velocitypowered.api.proxy.ServerConnection;
import net.skinsrestorer.shared.listeners.event.SRProxyMessageEvent;
import net.skinsrestorer.shared.listeners.SRProxyMessageAdapter;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.event.EventHandler;

public class ProxyMessageListener implements EventHandler<PluginMessageEvent>
{
    final SRProxyMessageAdapter adapter;
    
    public void execute(final PluginMessageEvent event) {
        this.adapter.handlePluginMessage(this.wrap(event));
    }
    
    SRProxyMessageEvent wrap(final PluginMessageEvent event) {
        return new SRProxyMessageEvent() {
            @Override
            public boolean isCancelled() {
                return !event.getResult().isAllowed();
            }
            
            @Override
            public void setCancelled(final boolean cancelled) {
                event.setResult(PluginMessageEvent.ForwardResult.handled());
            }
            
            @Override
            public byte[] getData() {
                return event.getData();
            }
            
            @Override
            public boolean isServerConnection() {
                return event.getSource() instanceof ServerConnection;
            }
            
            @Override
            public String getChannel() {
                return event.getIdentifier().getId();
            }
        };
    }
    
    @Inject
    public ProxyMessageListener(final SRProxyMessageAdapter adapter) {
        this.adapter = adapter;
    }
}
