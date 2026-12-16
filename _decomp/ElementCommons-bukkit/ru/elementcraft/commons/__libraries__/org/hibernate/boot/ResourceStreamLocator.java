// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import java.io.InputStream;

@FunctionalInterface
public interface ResourceStreamLocator
{
    InputStream locateResourceStream(final String p0);
}
