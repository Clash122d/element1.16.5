// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceLocator;

public class StandardResourceLocator implements ResourceLocator
{
    private final ClassLoaderService classLoaderService;
    
    public StandardResourceLocator(final ClassLoaderService classLoaderService) {
        this.classLoaderService = classLoaderService;
    }
    
    @Override
    public URL locateResource(final String resourceName) {
        return this.classLoaderService.locateResource(resourceName);
    }
}
