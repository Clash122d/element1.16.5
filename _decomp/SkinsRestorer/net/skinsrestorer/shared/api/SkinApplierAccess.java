// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api;

import net.skinsrestorer.api.property.SkinProperty;

public interface SkinApplierAccess<P>
{
    void applySkin(final P player, final SkinProperty property);
}
