// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

import java.io.InputStream;
import org.apache.xmlbeans.ResourceLoader;

public class ClassLoaderResourceLoader implements ResourceLoader
{
    ClassLoader _classLoader;
    
    public ClassLoaderResourceLoader(final ClassLoader classLoader) {
        this._classLoader = classLoader;
    }
    
    @Override
    public InputStream getResourceAsStream(final String resourceName) {
        return this._classLoader.getResourceAsStream(resourceName);
    }
    
    @Override
    public void close() {
    }
}
