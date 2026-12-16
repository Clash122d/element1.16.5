// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.codec;

import java.io.InputStream;

public class Resources
{
    public static InputStream getInputStream(final String name) {
        final InputStream inputStream = Resources.class.getClassLoader().getResourceAsStream(name);
        if (inputStream == null) {
            throw new IllegalArgumentException("Unable to resolve required resource: " + name);
        }
        return inputStream;
    }
}
