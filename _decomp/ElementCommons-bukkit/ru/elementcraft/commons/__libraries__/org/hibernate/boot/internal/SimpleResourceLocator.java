// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceLocator;

public class SimpleResourceLocator implements ResourceLocator
{
    public static final SimpleResourceLocator INSTANCE;
    
    @Override
    public URL locateResource(final String resourceName) {
        return this.getClass().getClassLoader().getResource(resourceName);
    }
    
    static {
        INSTANCE = new SimpleResourceLocator();
    }
}
