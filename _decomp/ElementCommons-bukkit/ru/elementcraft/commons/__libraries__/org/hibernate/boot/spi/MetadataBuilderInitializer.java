// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface MetadataBuilderInitializer
{
    void contribute(final MetadataBuilder p0, final StandardServiceRegistry p1);
}
