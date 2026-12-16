// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter;

import net.skinsrestorer.api.property.SkinType;
import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.shared.storage.model.cache.MojangCacheData;
import java.util.Map;
import net.skinsrestorer.shared.storage.model.player.LegacyPlayerData;
import net.skinsrestorer.shared.storage.model.skin.LegacySkinData;
import net.skinsrestorer.shared.storage.model.skin.CustomSkinData;
import net.skinsrestorer.shared.storage.model.skin.URLIndexData;
import net.skinsrestorer.shared.storage.model.skin.URLSkinData;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shared.storage.model.skin.PlayerSkinData;
import net.skinsrestorer.shared.storage.model.player.PlayerData;
import java.util.Optional;
import java.util.UUID;

public interface StorageAdapter
{
    void init();
    
    Optional<PlayerData> getPlayerData(final UUID uuid) throws StorageException;
    
    void setPlayerData(final UUID uuid, final PlayerData data);
    
    Optional<PlayerSkinData> getPlayerSkinData(final UUID uuid) throws StorageException;
    
    void removePlayerSkinData(final UUID uuid);
    
    void setPlayerSkinData(final UUID uuid, final PlayerSkinData skinData);
    
    Optional<URLSkinData> getURLSkinData(final String url, final SkinVariant skinVariant) throws StorageException;
    
    void removeURLSkinData(final String url, final SkinVariant skinVariant);
    
    void setURLSkinData(final String url, final URLSkinData skinData);
    
    Optional<URLIndexData> getURLSkinIndex(final String url) throws StorageException;
    
    void removeURLSkinIndex(final String url);
    
    void setURLSkinIndex(final String url, final URLIndexData skinData);
    
    Optional<CustomSkinData> getCustomSkinData(final String skinName) throws StorageException;
    
    void removeCustomSkinData(final String skinName);
    
    void setCustomSkinData(final String skinName, final CustomSkinData skinData);
    
    Optional<LegacySkinData> getLegacySkinData(final String skinName) throws StorageException;
    
    void removeLegacySkinData(final String skinName);
    
    Optional<LegacyPlayerData> getLegacyPlayerData(final String playerName) throws StorageException;
    
    void removeLegacyPlayerData(final String playerName);
    
    Map<String, String> getStoredGUISkins(final int offset);
    
    void purgeStoredOldSkins(final long targetPurgeTimestamp) throws StorageException;
    
    Optional<MojangCacheData> getCachedUUID(final String playerName) throws StorageException;
    
    void setCachedUUID(final String playerName, final MojangCacheData mojangCacheData);
    
    default void migrateLegacyPlayer(final String playerName, final UUID uuid) throws StorageException {
        final Optional<LegacyPlayerData> legacyPlayerData = this.getLegacyPlayerData(playerName);
        if (legacyPlayerData.isPresent() ^ true) {
            return;
        }
        final Optional<CustomSkinData> customSkinData = this.getCustomSkinData(legacyPlayerData.get().getSkinName());
        this.setPlayerData(uuid, customSkinData.map(skinData -> PlayerData.of(uuid, SkinIdentifier.ofCustom(skinData.getSkinName()))).orElseGet(() -> PlayerData.of(uuid, SkinIdentifier.of(legacyPlayerData.get().getSkinName(), null, SkinType.LEGACY))));
        this.removeLegacyPlayerData(playerName);
    }
    
    default boolean isLegacyCustomSkinTimestamp(final long timestamp) {
        return timestamp == 0L || timestamp == -1L || timestamp >= 4102444800000L;
    }
    
    public static class StorageException extends Exception
    {
        public StorageException(final Throwable cause) {
            super(cause);
        }
    }
}
