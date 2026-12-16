// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.property;

import net.skinsrestorer.api.exception.DataRequestException;

public interface SkinApplier<P>
{
    void applySkin(final P player) throws DataRequestException;
    
    void applySkin(final P player, final SkinIdentifier identifier);
    
    void applySkin(final P player, final SkinProperty property);
}
