// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import net.skinsrestorer.shared.config.LoginConfig;
import net.skinsrestorer.shared.config.AdvancedConfig;
import java.util.Optional;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shared.listeners.event.SRLoginProfileEvent;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.shadow.configme.SettingsManager;

public final class LoginProfileListenerAdapter<R>
{
    private final SettingsManager settings;
    private final PlayerStorage playerStorage;
    private final SRLogger logger;
    private final AdapterReference adapterReference;
    
    public R handleLogin(final SRLoginProfileEvent<R> event) {
        this.logger.debug("Handling login for " + (Object)event.getPlayerName() + " (" + event.getPlayerUniqueId() + ")");
        if (this.handleSync(event)) {
            return null;
        }
        return event.runAsync(() -> {
            try {
                this.handleAsync(event);
                Objects.requireNonNull(event);
                final Optional<SkinProperty> optional;
                optional.ifPresent(event::setResultProperty);
            }
            catch (final DataRequestException e) {
                this.logger.debug(e);
            }
        });
    }
    
    private boolean handleSync(final SRLoginProfileEvent<R> event) {
        return this.settings.getProperty(AdvancedConfig.DISABLE_ON_JOIN_SKINS) || (this.settings.getProperty(LoginConfig.NO_SKIN_IF_LOGIN_CANCELED) && event.isCancelled());
    }
    
    private Optional<SkinProperty> handleAsync(final SRLoginProfileEvent<R> event) throws DataRequestException {
        try {
            this.adapterReference.get().migrateLegacyPlayer(event.getPlayerName(), event.getPlayerUniqueId());
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.severe("There was a bug while migrating a legacy player to the new format, contact us on discord and provide this error message:", e);
        }
        return this.playerStorage.getSkinForPlayer(event.getPlayerUniqueId(), event.getPlayerName(), event.hasOnlineProperties());
    }
    
    @Inject
    public LoginProfileListenerAdapter(final SettingsManager settings, final PlayerStorage playerStorage, final SRLogger logger, final AdapterReference adapterReference) {
        this.settings = settings;
        this.playerStorage = playerStorage;
        this.logger = logger;
        this.adapterReference = adapterReference;
    }
}
