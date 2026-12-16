// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.storage;

import java.util.UUID;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import java.util.Optional;

public interface CacheStorage
{
    @Deprecated
    Optional<MojangSkinDataResult> getSkin(final String playerName, final boolean allowExpired) throws DataRequestException;
    
    Optional<UUID> getUUID(final String playerName, final boolean allowExpired) throws DataRequestException;
}
