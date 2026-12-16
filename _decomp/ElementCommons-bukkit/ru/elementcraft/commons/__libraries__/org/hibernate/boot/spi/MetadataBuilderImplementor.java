// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataBuilder;

public interface MetadataBuilderImplementor extends MetadataBuilder
{
    BootstrapContext getBootstrapContext();
    
    MetadataBuildingOptions getMetadataBuildingOptions();
}
