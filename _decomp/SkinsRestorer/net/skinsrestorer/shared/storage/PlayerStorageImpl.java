// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage;

import net.skinsrestorer.api.property.InputDataResult;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.utils.SRHelpers;
import java.util.List;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import net.skinsrestorer.shared.config.StorageConfig;
import net.skinsrestorer.shared.config.LoginConfig;
import net.skinsrestorer.shared.floodgate.FloodgateUtil;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.function.Function;
import java.util.Objects;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import net.skinsrestorer.shared.storage.model.player.PlayerData;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.Optional;
import java.util.UUID;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.api.storage.PlayerStorage;

public class PlayerStorageImpl implements PlayerStorage
{
    final SettingsManager settings;
    final SkinStorageImpl skinStorage;
    final SRLogger logger;
    final AdapterReference adapterReference;
    
    @Override
    public Optional<SkinIdentifier> getSkinIdOfPlayer(final UUID uuid) {
        try {
            final Optional<PlayerData> optional = this.adapterReference.get().getPlayerData(uuid);
            if (optional.isPresent()) {
                final PlayerData playerData = optional.get();
                return Optional.ofNullable(playerData.getSkinIdentifier());
            }
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.severe("Failed to get skin data of player " + uuid, e);
        }
        return Optional.empty();
    }
    
    @Override
    public void setSkinIdOfPlayer(final UUID uuid, final SkinIdentifier identifier) {
        try {
            final Optional<PlayerData> optional = this.adapterReference.get().getPlayerData(uuid);
            if (optional.isPresent()) {
                final PlayerData playerData = optional.get();
                playerData.setSkinIdentifier(identifier);
                this.adapterReference.get().setPlayerData(uuid, playerData);
            }
            else {
                this.adapterReference.get().setPlayerData(uuid, PlayerData.of(uuid, identifier));
            }
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.severe("Failed to set skin data of player " + uuid, e);
        }
    }
    
    @Override
    public void removeSkinIdOfPlayer(final UUID uuid) {
        try {
            final Optional<PlayerData> optional = this.adapterReference.get().getPlayerData(uuid);
            if (optional.isPresent()) {
                final PlayerData playerData = optional.get();
                playerData.setSkinIdentifier(null);
                this.adapterReference.get().setPlayerData(uuid, playerData);
            }
        }
        catch (final StorageAdapter.StorageException e) {
            this.logger.severe("Failed to remove skin data of player " + uuid, e);
        }
    }
    
    @Override
    public Optional<SkinProperty> getSkinOfPlayer(final UUID uuid) {
        final Optional<SkinIdentifier> skinIdOfPlayer = this.getSkinIdOfPlayer(uuid);
        final SkinStorageImpl skinStorage = this.skinStorage;
        Objects.requireNonNull(skinStorage);
        return (Optional<SkinProperty>)skinIdOfPlayer.flatMap((Function<? super SkinIdentifier, ? extends Optional<?>>)skinStorage::getSkinDataByIdentifier);
    }
    
    @Override
    public Optional<SkinIdentifier> getSkinIdForPlayer(final UUID uuid, final String playerName, final boolean isOnlineMode) throws DataRequestException {
        return this.getSkinForPlayerResult(uuid, playerName, isOnlineMode, false).map((Function<? super SkinForResult, ? extends SkinIdentifier>)SkinForResult::identifier);
    }
    
    @Override
    public Optional<SkinProperty> getSkinForPlayer(final UUID uuid, final String playerName, final boolean isOnlineMode) throws DataRequestException {
        return this.getSkinForPlayerResult(uuid, playerName, isOnlineMode, true).map((Function<? super SkinForResult, ? extends SkinProperty>)SkinForResult::property);
    }
    
    Optional<SkinForResult> getSkinForPlayerResult(final UUID uuid, final String playerName, final boolean isOnlineMode, final boolean requireProperty) throws DataRequestException {
        final Optional<SkinIdentifier> setSkin = this.getSkinIdOfPlayer(uuid);
        if (setSkin.isPresent()) {
            if (requireProperty) {
                final Optional<SkinIdentifier> optional = setSkin;
                final SkinStorageImpl skinStorage = this.skinStorage;
                Objects.requireNonNull(skinStorage);
                return (Optional<SkinForResult>)optional.flatMap((Function<? super SkinIdentifier, ? extends Optional<?>>)skinStorage::getSkinDataByIdentifier).map(property -> new SkinForResult(setSkin.get(), property));
            }
            return Optional.of(new SkinForResult(setSkin.get(), null));
        }
        else {
            if (FloodgateUtil.isFloodgateBedrockPlayer(uuid)) {
                this.logger.debug("Player " + (Object)playerName + " is a Floodgate player, not searching for java skin.");
                return Optional.empty();
            }
            if (isOnlineMode && !this.settings.getProperty(LoginConfig.ALWAYS_APPLY_PREMIUM)) {
                return Optional.empty();
            }
            final boolean defaultSkinsEnabled = this.settings.getProperty(StorageConfig.DEFAULT_SKINS_ENABLED);
            if (defaultSkinsEnabled && this.settings.getProperty(StorageConfig.DEFAULT_SKINS_PREMIUM)) {
                return this.getDefaultSkin();
            }
            final Optional<MojangSkinDataResult> premiumSkin = this.skinStorage.getPlayerSkin(playerName, false);
            if (premiumSkin.isPresent()) {
                return premiumSkin.map(result -> new SkinForResult(SkinIdentifier.ofPlayer(result.getUniqueId()), result.getSkinProperty()));
            }
            if (defaultSkinsEnabled) {
                return this.getDefaultSkin();
            }
            return Optional.empty();
        }
    }
    
    Optional<SkinForResult> getDefaultSkin() {
        final List<String> skins = this.settings.getProperty(StorageConfig.DEFAULT_SKINS);
        if (skins.isEmpty()) {
            return Optional.empty();
        }
        final String selectedSkin = (skins.size() == 1) ? skins.get(0) : SRHelpers.getRandomEntry(skins);
        return this.skinStorage.findSkinData(selectedSkin).map(result -> new SkinForResult(result.getIdentifier(), result.getProperty()));
    }
    
    @Inject
    public PlayerStorageImpl(final SettingsManager settings, final SkinStorageImpl skinStorage, final SRLogger logger, final AdapterReference adapterReference) {
        this.settings = settings;
        this.skinStorage = skinStorage;
        this.logger = logger;
        this.adapterReference = adapterReference;
    }
    
    private static final class SkinForResult
    {
        final SkinIdentifier identifier;
        final SkinProperty property;
        
        SkinForResult(final SkinIdentifier identifier, final SkinProperty property) {
            this.identifier = identifier;
            this.property = property;
        }
        
        public SkinIdentifier identifier() {
            return this.identifier;
        }
        
        public SkinProperty property() {
            return this.property;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof SkinForResult)) {
                return false;
            }
            final SkinForResult skinForResult = (SkinForResult)o;
            return Objects.equals(this.identifier, skinForResult.identifier) && Objects.equals(this.property, skinForResult.property);
        }
        
        @Override
        public int hashCode() {
            return (0 * 31 + Objects.hashCode(this.identifier)) * 31 + Objects.hashCode(this.property);
        }
        
        @Override
        public String toString() {
            return String.format("%s[identifier=%s, property=%s]", this.getClass().getSimpleName(), Objects.toString(this.identifier), Objects.toString(this.property));
        }
    }
}
