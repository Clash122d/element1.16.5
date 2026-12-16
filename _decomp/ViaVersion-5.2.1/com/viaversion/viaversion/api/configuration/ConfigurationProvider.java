// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.configuration;

import java.util.Collection;

public interface ConfigurationProvider
{
    void register(final Config p0);
    
    Collection<Config> configs();
    
    void reloadConfigs();
}
