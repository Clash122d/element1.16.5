// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataSources;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface MetadataBuilderFactory
{
    MetadataBuilderImplementor getMetadataBuilder(final MetadataSources p0, final MetadataBuilderImplementor p1);
}
