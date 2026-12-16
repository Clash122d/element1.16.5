// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.listener;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.listeners.event.SRServerMessageEvent;
import org.bukkit.entity.Player;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import net.skinsrestorer.shared.listeners.SRServerMessageAdapter;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class ServerMessageListener implements PluginMessageListener
{
    final SRServerMessageAdapter adapter;
    final WrapperBukkit wrapper;
    
    public void onPluginMessageReceived(@NotNull final String channel, @NotNull final Player player, final byte[] message) {
        this.adapter.handlePluginMessage(this.wrap(channel, player, message));
    }
    
    SRServerMessageEvent wrap(final String channel, final Player player, final byte[] message) {
        return new SRServerMessageEvent() {
            @Override
            public SRPlayer getPlayer() {
                return ServerMessageListener.this.wrapper.player(player);
            }
            
            @Override
            public byte[] getData() {
                return message;
            }
            
            @Override
            public String getChannel() {
                return channel;
            }
        };
    }
    
    @Inject
    public ServerMessageListener(final SRServerMessageAdapter adapter, final WrapperBukkit wrapper) {
        this.adapter = adapter;
        this.wrapper = wrapper;
    }
}
