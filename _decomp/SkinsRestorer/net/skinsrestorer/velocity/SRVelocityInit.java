// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.velocity.listener.ProxyMessageListener;
import com.velocitypowered.api.event.EventHandler;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import net.skinsrestorer.velocity.listener.AdminInfoListener;
import net.skinsrestorer.velocity.listener.GameProfileRequest;
import java.util.Objects;
import com.velocitypowered.api.proxy.Player;
import net.skinsrestorer.shared.api.SkinApplierAccess;
import net.skinsrestorer.velocity.wrapper.WrapperVelocity;
import com.velocitypowered.api.proxy.ProxyServer;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRProxyPlatformInit;

public class SRVelocityInit implements SRProxyPlatformInit
{
    private final Injector injector;
    private final SRVelocityAdapter adapter;
    private final SRPlugin plugin;
    private final ProxyServer proxy;
    private final WrapperVelocity wrapper;
    
    @Override
    public void initSkinApplier() {
        final SRPlugin plugin = this.plugin;
        final SkinApplierAccess skinApplier = this.injector.getSingleton(SkinApplierVelocity.class);
        final Class<Player> playerClass = Player.class;
        final WrapperVelocity wrapper = this.wrapper;
        Objects.requireNonNull(wrapper);
        plugin.registerSkinApplier(skinApplier, playerClass, wrapper::player);
    }
    
    @Override
    public void initLoginProfileListener() {
        this.proxy.getEventManager().register((Object)this.adapter.pluginInstance(), (Object)this.injector.newInstance(GameProfileRequest.class));
    }
    
    @Override
    public void initAdminInfoListener() {
        this.proxy.getEventManager().register((Object)this.adapter.pluginInstance(), (Object)this.injector.newInstance(AdminInfoListener.class));
    }
    
    @Override
    public void initMessageChannel() {
        this.proxy.getChannelRegistrar().register(new ChannelIdentifier[] { (ChannelIdentifier)MinecraftChannelIdentifier.from("sr:messagechannel") });
        this.proxy.getEventManager().register((Object)this.adapter.pluginInstance(), (Class)PluginMessageEvent.class, (EventHandler)this.injector.getSingleton((Class<EventHandler>)ProxyMessageListener.class));
    }
    
    @Inject
    public SRVelocityInit(final Injector injector, final SRVelocityAdapter adapter, final SRPlugin plugin, final ProxyServer proxy, final WrapperVelocity wrapper) {
        this.injector = injector;
        this.adapter = adapter;
        this.plugin = plugin;
        this.proxy = proxy;
        this.wrapper = wrapper;
    }
}
