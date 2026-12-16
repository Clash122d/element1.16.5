// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.storage;

import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.api.property.InputDataResult;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import java.util.UUID;

public interface SkinStorage
{
    Optional<SkinProperty> updatePlayerSkinData(final UUID uuid) throws DataRequestException;
    
    Optional<MojangSkinDataResult> getPlayerSkin(final String nameOrUniqueId, final boolean allowExpired) throws DataRequestException;
    
    void setPlayerSkinData(final UUID uuid, final String lastKnownName, final SkinProperty textures, final long timestamp);
    
    void setURLSkinData(final String url, final String mineSkinId, final SkinProperty textures, final SkinVariant skinVariant);
    
    void setURLSkinIndex(final String url, final SkinVariant skinVariant);
    
    default void setURLSkinByResponse(final String url, final MineSkinResponse response) {
        if (response.getRequestedVariant() == null) {
            this.setURLSkinIndex(url, response.getGeneratedVariant());
        }
        this.setURLSkinData(url, response.getMineSkinId(), response.getProperty(), response.getGeneratedVariant());
    }
    
    void setCustomSkinData(final String skinName, final SkinProperty textures);
    
    Optional<InputDataResult> findSkinData(final String input);
    
    Optional<InputDataResult> findOrCreateSkinData(final String input) throws DataRequestException, MineSkinException;
    
    Optional<SkinProperty> getSkinDataByIdentifier(final SkinIdentifier identifier);
    
    void removeSkinData(final SkinIdentifier identifier);
}
