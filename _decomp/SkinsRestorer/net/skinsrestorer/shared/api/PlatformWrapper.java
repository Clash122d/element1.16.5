// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api;

import net.skinsrestorer.shared.subjects.SRPlayer;

public interface PlatformWrapper<P>
{
    SRPlayer convert(final P player);
}
