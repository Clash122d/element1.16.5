// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import java.net.URL;

public interface ClassLoaderAccess
{
     <T> Class<T> classForName(final String p0);
    
    URL locateResource(final String p0);
}
