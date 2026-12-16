// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.config.AdvancedConfig;
import net.skinsrestorer.api.event.SkinsRestorerEvent;
import net.skinsrestorer.shared.api.event.SkinApplyEventImpl;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.md_5.bungee.connection.InitialHandler;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.api.event.EventBusImpl;
import net.skinsrestorer.shared.plugin.SRProxyPlugin;
import net.skinsrestorer.bungee.wrapper.WrapperBungee;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.shared.api.SkinApplierAccess;

public class SkinApplierBungee implements SkinApplierAccess<ProxiedPlayer>
{
    public static final boolean IS_NEW_PROPERTY_CLASS;
    private static final SkinApplyBungeeAdapter applyAdapter;
    private final SettingsManager settings;
    private final WrapperBungee wrapper;
    private final SRProxyPlugin proxyPlugin;
    private final EventBusImpl eventBus;
    private final SRLogger logger;
    
    private static SkinApplyBungeeAdapter selectSkinApplyAdapter() {
        if (SkinApplierBungee.IS_NEW_PROPERTY_CLASS) {
            return new SkinApplierBungeeNew();
        }
        return new SkinApplierBungeeOld();
    }
    
    @Override
    public void applySkin(final ProxiedPlayer player, final SkinProperty property) {
        try {
            this.applyEvent(player, property, (InitialHandler)player.getPendingConnection());
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Failed to apply skin to player " + (Object)player.getName(), e);
        }
    }
    
    public void applySkin(final SkinProperty property, final InitialHandler handler) {
        try {
            this.applyEvent(null, property, handler);
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Failed to apply skin to player", e);
        }
    }
    
    private void applyEvent(@Nullable final ProxiedPlayer player, final SkinProperty property, final InitialHandler handler) throws ReflectiveOperationException {
        final SkinApplyEventImpl event = new SkinApplyEventImpl(player, property);
        this.eventBus.callEvent(event);
        if (event.isCancelled()) {
            return;
        }
        this.applyWithProperty(player, handler, event.getProperty());
    }
    
    private void applyWithProperty(@Nullable final ProxiedPlayer player, final InitialHandler handler, final SkinProperty textures) throws ReflectiveOperationException {
        SkinApplierBungee.applyAdapter.applyToHandler(handler, textures);
        if (player == null) {
            return;
        }
        this.wrapper.player(player).sendUpdateRequest(((boolean)this.settings.getProperty(AdvancedConfig.FORWARD_TEXTURES)) ? textures : null);
    }
    
    @Inject
    public SkinApplierBungee(final SettingsManager settings, final WrapperBungee wrapper, final SRProxyPlugin proxyPlugin, final EventBusImpl eventBus, final SRLogger logger) {
        this.settings = settings;
        this.wrapper = wrapper;
        this.proxyPlugin = proxyPlugin;
        this.eventBus = eventBus;
        this.logger = logger;
    }
    
    public static SkinApplyBungeeAdapter getApplyAdapter() {
        return SkinApplierBungee.applyAdapter;
    }
    
    static {
        IS_NEW_PROPERTY_CLASS = ReflectionUtil.classExists("net.md_5.bungee.protocol.Property");
        applyAdapter = selectSkinApplyAdapter();
    }
}
