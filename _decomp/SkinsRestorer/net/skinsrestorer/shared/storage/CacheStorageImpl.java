// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.config.StorageConfig;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import net.skinsrestorer.shared.exception.DataRequestExceptionShared;
import net.skinsrestorer.shared.utils.SRHelpers;
import net.skinsrestorer.shared.storage.model.cache.MojangCacheData;
import net.skinsrestorer.shared.utils.ValidationUtil;
import java.util.UUID;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.storage.SkinStorage;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import java.util.Optional;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.connections.MojangAPIImpl;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.api.storage.CacheStorage;

public class CacheStorageImpl implements CacheStorage
{
    private final SRLogger logger;
    private final MojangAPIImpl mojangAPI;
    private final SettingsManager settings;
    private final AdapterReference adapterReference;
    private final Injector injector;
    
    @Deprecated
    @Override
    public Optional<MojangSkinDataResult> getSkin(final String playerName, final boolean allowExpired) throws DataRequestException {
        return this.injector.getSingleton(SkinStorage.class).getPlayerSkin(playerName, allowExpired);
    }
    
    @Override
    public Optional<UUID> getUUID(final String playerName, final boolean allowExpired) throws DataRequestException {
        if (ValidationUtil.invalidMinecraftUsername(playerName)) {
            return Optional.empty();
        }
        try {
            final Optional<MojangCacheData> stored = this.getCachedData(playerName, allowExpired);
            if (stored.isPresent()) {
                return stored.get().getUniqueId();
            }
            try {
                final Optional<UUID> uuid = this.mojangAPI.getUUID(playerName);
                this.adapterReference.get().setCachedUUID(playerName, MojangCacheData.of(uuid.orElse(null), SRHelpers.getEpochSecond()));
                return uuid;
            }
            catch (final DataRequestException e) {
                this.logger.debug("Failed to get UUID from Mojang for " + (Object)playerName, e);
                throw new DataRequestExceptionShared(e);
            }
        }
        catch (final StorageAdapter.StorageException e2) {
            this.logger.warning("Failed to get UUID from cache for " + (Object)playerName, e2);
            return Optional.empty();
        }
    }
    
    public Optional<MojangCacheData> getCachedData(final String playerName, final boolean allowExpired) throws StorageAdapter.StorageException {
        final Optional<MojangCacheData> optional = this.adapterReference.get().getCachedUUID(playerName);
        if (optional.isPresent() && (allowExpired || this.isValidUUIDTimestamp(optional.get().getTimestamp()))) {
            return optional;
        }
        return Optional.empty();
    }
    
    private boolean isValidUUIDTimestamp(final long epochSecond) {
        final int expiresAfter = this.settings.getProperty(StorageConfig.UUID_EXPIRES_AFTER);
        return expiresAfter <= 0 || SRHelpers.getEpochSecond() - epochSecond <= expiresAfter;
    }
    
    @Inject
    public CacheStorageImpl(final SRLogger logger, final MojangAPIImpl mojangAPI, final SettingsManager settings, final AdapterReference adapterReference, final Injector injector) {
        this.logger = logger;
        this.mojangAPI = mojangAPI;
        this.settings = settings;
        this.adapterReference = adapterReference;
        this.injector = injector;
    }
}
