// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

import java.net.URL;
import me.lucko.helper.external.hocon.impl.ConfigImpl;

public final class ConfigOriginFactory
{
    private ConfigOriginFactory() {
    }
    
    public static ConfigOrigin newSimple() {
        return newSimple(null);
    }
    
    public static ConfigOrigin newSimple(final String description) {
        return ConfigImpl.newSimpleOrigin(description);
    }
    
    public static ConfigOrigin newFile(final String filename) {
        return ConfigImpl.newFileOrigin(filename);
    }
    
    public static ConfigOrigin newURL(final URL url) {
        return ConfigImpl.newURLOrigin(url);
    }
}
