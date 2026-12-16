// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;

@Deprecated(forRemoval = true)
public interface MetadataContributor
{
    void contribute(final InFlightMetadataCollector p0, final IndexView p1);
}
