// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.io.InputStream;

public interface ResourceLoader
{
    @Nullable
    InputStream getInputStream(final String p0);
}
