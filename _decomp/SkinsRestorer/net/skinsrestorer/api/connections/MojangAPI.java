// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.connections;

import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import java.util.Optional;

public interface MojangAPI
{
    Optional<MojangSkinDataResult> getSkin(final String nameOrUniqueId) throws DataRequestException;
    
    Optional<UUID> getUUID(final String playerName) throws DataRequestException;
    
    Optional<SkinProperty> getProfile(final UUID uuid) throws DataRequestException;
}
