// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.util.sentry.util.Nullable;

public interface ConfigurationProvider
{
    @Nullable
    String getProperty(final String p0);
}
