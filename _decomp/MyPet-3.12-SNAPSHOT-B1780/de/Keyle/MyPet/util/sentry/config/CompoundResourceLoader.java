// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.util.Iterator;
import java.io.InputStream;
import java.util.Collection;

public class CompoundResourceLoader implements ResourceLoader
{
    private final Collection<ResourceLoader> loaders;
    
    public CompoundResourceLoader(final Collection<ResourceLoader> loaders) {
        this.loaders = loaders;
    }
    
    @Nullable
    @Override
    public InputStream getInputStream(final String filepath) {
        for (final ResourceLoader l : this.loaders) {
            final InputStream is = l.getInputStream(filepath);
            if (is != null) {
                return is;
            }
        }
        return null;
    }
}
