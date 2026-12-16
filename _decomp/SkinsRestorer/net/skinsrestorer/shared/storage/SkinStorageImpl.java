// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.shared.storage.model.skin.LegacySkinData;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.api.property.InputDataResult;
import java.util.Map;
import net.skinsrestorer.shared.storage.model.skin.CustomSkinData;
import net.skinsrestorer.shared.storage.model.skin.URLIndexData;
import net.skinsrestorer.shared.storage.model.skin.URLSkinData;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shared.storage.model.cache.MojangCacheData;
import net.skinsrestorer.shared.utils.ValidationUtil;
import net.skinsrestorer.shared.utils.UUIDUtils;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import net.skinsrestorer.api.model.MojangProfileResponse;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import net.skinsrestorer.shared.utils.SRHelpers;
import net.skinsrestorer.api.PropertyUtils;
import java.util.function.Function;
import net.skinsrestorer.shared.storage.model.skin.PlayerSkinData;
import java.util.Objects;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import java.util.UUID;
import java.util.List;
import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.Collection;
import java.util.ArrayList;
import net.skinsrestorer.shared.config.StorageConfig;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.connections.MineSkinAPIImpl;
import net.skinsrestorer.shared.connections.MojangAPIImpl;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.api.storage.SkinStorage;

public class SkinStorageImpl implements SkinStorage
{
    final SRLogger logger;
    final CacheStorageImpl cacheStorage;
    final MojangAPIImpl mojangAPI;
    final MineSkinAPIImpl mineSkinAPI;
    final SettingsManager settings;
    final AdapterReference adapterReference;
    
    public void preloadDefaultSkins() {
        if (!this.settings.getProperty(StorageConfig.DEFAULT_SKINS_ENABLED)) {
            return;
        }
        final List<String> toRemove = new ArrayList<String>();
        final List<String> defaultSkins = new ArrayList<String>(this.settings.getProperty(StorageConfig.DEFAULT_SKINS));
        defaultSkins.forEach(skin -> {
            try {
                this.findOrCreateSkinData(skin);
            }
            catch (final DataRequestException | MineSkinException e) {
                this.logger.debug(String.format("DefaultSkin '%s' could not be found or requested! Removing from list..", skin), e);
                toRemove.add(skin);
            }
            return;
        });
        if (!toRemove.isEmpty()) {
            defaultSkins.removeAll(toRemove);
            this.settings.setProperty(StorageConfig.DEFAULT_SKINS, defaultSkins);
        }
        if (defaultSkins.isEmpty()) {
            this.logger.warning("[WARNING] No more working DefaultSkin left... disabling feature");
            this.settings.setProperty(StorageConfig.DEFAULT_SKINS_ENABLED, false);
        }
    }
    
    @Override
    public Optional<SkinProperty> updatePlayerSkinData(final UUID uuid) throws DataRequestException {
        final MojangAPIImpl mojangAPI = this.mojangAPI;
        Objects.requireNonNull(mojangAPI);
        return this.updatePlayerSkinData(uuid, mojangAPI::getProfileMojang, false, true);
    }
    
    Optional<SkinProperty> updatePlayerSkinData(final UUID uuid, final ProfileGetter profileGetter, final boolean skipDbLookup, final boolean ignoreExpiry) throws DataRequestException {
        try {
            final Optional<PlayerSkinData> optionalData = skipDbLookup ? Optional.empty() : this.adapterReference.get().getPlayerSkinData(uuid);
            final Optional<SkinProperty> currentSkin = optionalData.map((Function<? super PlayerSkinData, ? extends SkinProperty>)PlayerSkinData::getProperty);
            long timestamp = -1L;
            if (optionalData.isPresent()) {
                final PlayerSkinData currentSkinData = optionalData.get();
                if (!ignoreExpiry && !this.isPlayerSkinExpired(currentSkinData.getTimestamp())) {
                    return currentSkin;
                }
                timestamp = PropertyUtils.getSkinProfileData(currentSkinData.getProperty()).getTimestamp();
            }
            final Optional<SkinProperty> skinProperty = profileGetter.getProfile(uuid);
            if (skinProperty.isPresent() ^ true) {
                return currentSkin;
            }
            final MojangProfileResponse response = PropertyUtils.getSkinProfileData(skinProperty.get());
            if (response.getTimestamp() <= timestamp) {
                return currentSkin;
            }
            this.setPlayerSkinData(uuid, response.getProfileName(), skinProperty.get(), SRHelpers.getEpochSecond());
            return skinProperty;
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.warning("Failed to update skin data for " + uuid, e);
            return Optional.empty();
        }
    }
    
    @Override
    public Optional<MojangSkinDataResult> getPlayerSkin(final String nameOrUniqueId, final boolean allowExpired) throws DataRequestException {
        return this.getPlayerSkin(nameOrUniqueId, allowExpired, false);
    }
    
    Optional<MojangSkinDataResult> getPlayerSkin(final String nameOrUniqueId, final boolean allowExpired, final boolean skipDbLookup) throws DataRequestException {
        final Optional<UUID> uuidParseResult = UUIDUtils.tryParseUniqueId(nameOrUniqueId);
        if (ValidationUtil.invalidMinecraftUsername(nameOrUniqueId) && (uuidParseResult.isPresent() ^ true)) {
            return Optional.empty();
        }
        try {
            if (uuidParseResult.isPresent() ^ true) {
                final Optional<MojangCacheData> cached = this.cacheStorage.getCachedData(nameOrUniqueId, allowExpired);
                if (cached.isPresent()) {
                    final Optional<UUID> optionalUUID = cached.get().getUniqueId();
                    if (optionalUUID.isPresent() ^ true) {
                        return Optional.empty();
                    }
                    final UUID uuid2;
                    final UUID uuid = uuid2 = optionalUUID.get();
                    final MojangAPIImpl mojangAPI = this.mojangAPI;
                    Objects.requireNonNull(mojangAPI);
                    return (Optional<MojangSkinDataResult>)this.updatePlayerSkinData(uuid2, mojangAPI::getProfile, skipDbLookup, false).map(skinProperty -> MojangSkinDataResult.of(uuid, skinProperty));
                }
            }
            final Optional<MojangSkinDataResult> optional = this.mojangAPI.getSkin(nameOrUniqueId);
            if (uuidParseResult.isPresent() ^ true) {
                this.adapterReference.get().setCachedUUID(nameOrUniqueId, MojangCacheData.of(optional.map((Function<? super MojangSkinDataResult, ? extends UUID>)MojangSkinDataResult::getUniqueId).orElse(null), SRHelpers.getEpochSecond()));
            }
            if (optional.isPresent()) {
                final MojangSkinDataResult result = optional.get();
                return this.updatePlayerSkinData(result.getUniqueId(), uuid -> Optional.of(result.getSkinProperty()), skipDbLookup, false).map(skinProperty -> MojangSkinDataResult.of(result.getUniqueId(), skinProperty));
            }
            return optional;
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.warning("Failed to get skin from cache for " + (Object)nameOrUniqueId, e);
            return Optional.empty();
        }
    }
    
    @Override
    public void setPlayerSkinData(final UUID uuid, final String lastKnownName, final SkinProperty textures, final long timestamp) {
        this.adapterReference.get().setPlayerSkinData(uuid, PlayerSkinData.of(uuid, lastKnownName, textures, timestamp));
    }
    
    @Override
    public void setURLSkinData(final String url, final String mineSkinId, final SkinProperty textures, final SkinVariant skinVariant) {
        this.adapterReference.get().setURLSkinData(url, URLSkinData.of(url, mineSkinId, textures, skinVariant));
    }
    
    @Override
    public void setURLSkinIndex(final String url, final SkinVariant skinVariant) {
        this.adapterReference.get().setURLSkinIndex(url, URLIndexData.of(url, skinVariant));
    }
    
    @Override
    public void setCustomSkinData(final String skinName, final SkinProperty textures) {
        this.adapterReference.get().setCustomSkinData(skinName, CustomSkinData.of(skinName, textures));
    }
    
    public Map<String, String> getGUISkins(final int offset) {
        return this.adapterReference.get().getStoredGUISkins(offset);
    }
    
    @Override
    public Optional<InputDataResult> findSkinData(final String input) {
        try {
            if (ValidationUtil.validSkinUrl(input)) {
                final Optional<URLIndexData> urlSkinIndex = this.adapterReference.get().getURLSkinIndex(input);
                if (urlSkinIndex.isPresent() ^ true) {
                    return Optional.empty();
                }
                return this.adapterReference.get().getURLSkinData(input, urlSkinIndex.get().getSkinVariant()).map(data -> InputDataResult.of(SkinIdentifier.ofURL(data.getUrl(), urlSkinIndex.get().getSkinVariant()), data.getProperty()));
            }
            else {
                final Optional<InputDataResult> result = HardcodedSkins.getHardcodedSkin(input);
                if (result.isPresent()) {
                    return result;
                }
                final Optional<CustomSkinData> customSkinData = this.adapterReference.get().getCustomSkinData(input);
                if (customSkinData.isPresent()) {
                    return customSkinData.map(data -> InputDataResult.of(SkinIdentifier.ofCustom(data.getSkinName()), data.getProperty()));
                }
                final Optional<UUID> uuid = this.cacheStorage.getUUID(input, false);
                if (uuid.isPresent() ^ true) {
                    return Optional.empty();
                }
                final Optional<PlayerSkinData> playerSkinData = this.adapterReference.get().getPlayerSkinData(uuid.get());
                if (playerSkinData.isPresent()) {
                    return playerSkinData.map(data -> InputDataResult.of(SkinIdentifier.ofPlayer(uuid.get()), data.getProperty()));
                }
            }
        }
        catch (final StorageAdapter.StorageException | DataRequestException e) {
            this.logger.warning("Failed to find skin data for " + (Object)input, e);
        }
        return Optional.empty();
    }
    
    @Override
    public Optional<InputDataResult> findOrCreateSkinData(final String input) throws DataRequestException, MineSkinException {
        final Optional<InputDataResult> skinData = this.findSkinData(input);
        if (skinData.isPresent()) {
            return skinData;
        }
        if (ValidationUtil.validSkinUrl(input)) {
            final MineSkinResponse response = this.mineSkinAPI.genSkin(input, null);
            this.setURLSkinByResponse(input, response);
            return Optional.of(InputDataResult.of(SkinIdentifier.ofURL(input, response.getGeneratedVariant()), response.getProperty()));
        }
        return this.getPlayerSkin(input, false, true).map(result -> InputDataResult.of(SkinIdentifier.ofPlayer(result.getUniqueId()), result.getSkinProperty()));
    }
    
    @Override
    public Optional<SkinProperty> getSkinDataByIdentifier(final SkinIdentifier identifier) {
        try {
            return switch (identifier.getSkinType()) {
                default -> throw new IncompatibleClassChangeError();
                case PLAYER -> this.adapterReference.get().getPlayerSkinData(UUID.fromString(identifier.getIdentifier())).map((Function<? super PlayerSkinData, ? extends SkinProperty>)PlayerSkinData::getProperty);
                case URL -> this.adapterReference.get().getURLSkinData(identifier.getIdentifier(), identifier.getSkinVariant()).map((Function<? super URLSkinData, ? extends SkinProperty>)URLSkinData::getProperty);
                case CUSTOM -> {
                    final Optional<SkinProperty> skinProperty = this.adapterReference.get().getCustomSkinData(identifier.getIdentifier()).map((Function<? super CustomSkinData, ? extends SkinProperty>)CustomSkinData::getProperty);
                    yield skinProperty.isPresent() ? skinProperty : HardcodedSkins.getHardcodedSkin(identifier.getIdentifier()).map((Function<? super InputDataResult, ? extends SkinProperty>)InputDataResult::getProperty);
                }
                case LEGACY -> this.adapterReference.get().getLegacySkinData(identifier.getIdentifier()).map((Function<? super LegacySkinData, ? extends SkinProperty>)LegacySkinData::getProperty);
            };
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.warning("Failed to get skin data for " + identifier, e);
            return Optional.empty();
        }
    }
    
    @Override
    public void removeSkinData(final SkinIdentifier identifier) {
        switch (identifier.getSkinType()) {
            case PLAYER: {
                this.adapterReference.get().removePlayerSkinData(UUID.fromString(identifier.getIdentifier()));
                break;
            }
            case URL: {
                this.adapterReference.get().removeURLSkinData(identifier.getIdentifier(), identifier.getSkinVariant());
                break;
            }
            case CUSTOM: {
                this.adapterReference.get().removeCustomSkinData(identifier.getIdentifier());
                break;
            }
            case LEGACY: {
                this.adapterReference.get().removeLegacySkinData(identifier.getIdentifier());
                break;
            }
        }
    }
    
    boolean isPlayerSkinExpired(final long timestamp) {
        if (timestamp == -1L || this.settings.getProperty(StorageConfig.DISALLOW_AUTO_UPDATE_SKIN)) {
            return false;
        }
        final long now = SRHelpers.getEpochSecond();
        final long expiryDate = timestamp + TimeUnit.MINUTES.toSeconds(this.settings.getProperty(StorageConfig.SKIN_EXPIRES_AFTER));
        return expiryDate <= now;
    }
    
    public boolean purgeOldSkins(final int days) {
        final long targetPurgeTimestamp = Instant.now().minus((long)days, (TemporalUnit)ChronoUnit.DAYS).getEpochSecond();
        try {
            this.adapterReference.get().purgeStoredOldSkins(targetPurgeTimestamp);
            return true;
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.severe("Failed to purge old skins", e);
            return false;
        }
    }
    
    @Inject
    public SkinStorageImpl(final SRLogger logger, final CacheStorageImpl cacheStorage, final MojangAPIImpl mojangAPI, final MineSkinAPIImpl mineSkinAPI, final SettingsManager settings, final AdapterReference adapterReference) {
        this.logger = logger;
        this.cacheStorage = cacheStorage;
        this.mojangAPI = mojangAPI;
        this.mineSkinAPI = mineSkinAPI;
        this.settings = settings;
        this.adapterReference = adapterReference;
    }
    
    private interface ProfileGetter
    {
        Optional<SkinProperty> getProfile(final UUID uuid) throws DataRequestException;
    }
}
