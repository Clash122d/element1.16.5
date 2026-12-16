// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.storage;

import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.Optional;
import java.util.UUID;

public interface PlayerStorage
{
    Optional<SkinIdentifier> getSkinIdOfPlayer(final UUID uuid);
    
    void setSkinIdOfPlayer(final UUID uuid, final SkinIdentifier identifier);
    
    void removeSkinIdOfPlayer(final UUID uuid);
    
    Optional<SkinProperty> getSkinOfPlayer(final UUID uuid);
    
    Optional<SkinIdentifier> getSkinIdForPlayer(final UUID uuid, final String playerName, final boolean isOnlineMode) throws DataRequestException;
    
    default Optional<SkinIdentifier> getSkinIdForPlayer(final UUID uuid, final String playerName) throws DataRequestException {
        return this.getSkinIdForPlayer(uuid, playerName, false);
    }
    
    Optional<SkinProperty> getSkinForPlayer(final UUID uuid, final String playerName, final boolean isOnlineMode) throws DataRequestException;
    
    default Optional<SkinProperty> getSkinForPlayer(final UUID uuid, final String playerName) throws DataRequestException {
        return this.getSkinForPlayer(uuid, playerName, false);
    }
}
