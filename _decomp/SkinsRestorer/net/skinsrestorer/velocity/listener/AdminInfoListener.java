// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.listener;

import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.listeners.event.SRServerConnectedEvent;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import net.skinsrestorer.shared.listeners.AdminInfoListenerAdapter;
import net.skinsrestorer.velocity.wrapper.WrapperVelocity;

public class AdminInfoListener
{
    private final WrapperVelocity wrapper;
    private final AdminInfoListenerAdapter adapter;
    
    @Subscribe(order = PostOrder.LAST)
    public void onServerConnected(final ServerConnectedEvent event) {
        this.adapter.handleConnect(this.wrap(event));
    }
    
    private SRServerConnectedEvent wrap(final ServerConnectedEvent event) {
        return () -> this.wrapper.player(event.getPlayer());
    }
    
    @Inject
    public AdminInfoListener(final WrapperVelocity wrapper, final AdminInfoListenerAdapter adapter) {
        this.wrapper = wrapper;
        this.adapter = adapter;
    }
}
