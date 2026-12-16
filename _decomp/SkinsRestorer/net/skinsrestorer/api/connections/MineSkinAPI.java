// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.connections;

import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.api.property.SkinVariant;

public interface MineSkinAPI
{
    MineSkinResponse genSkin(final String url, @Nullable final SkinVariant skinVariant) throws DataRequestException, MineSkinException;
}
