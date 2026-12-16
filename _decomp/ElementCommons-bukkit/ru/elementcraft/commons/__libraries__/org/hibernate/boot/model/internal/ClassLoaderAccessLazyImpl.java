// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;

public class ClassLoaderAccessLazyImpl implements ClassLoaderAccess
{
    private final MetadataBuildingOptions metadataBuildingOptions;
    
    public ClassLoaderAccessLazyImpl(final MetadataBuildingOptions metadataBuildingOptions) {
        this.metadataBuildingOptions = metadataBuildingOptions;
    }
    
    @Override
    public <T> Class<T> classForName(final String name) {
        return null;
    }
    
    @Override
    public URL locateResource(final String resourceName) {
        return null;
    }
}
