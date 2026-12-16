// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.location;

public class StaticFileLocator implements ConfigurationResourceLocator
{
    public static final String DEFAULT_FILE_PATH = "sentry.properties";
    private final String path;
    
    public StaticFileLocator() {
        this("sentry.properties");
    }
    
    public StaticFileLocator(final String filePath) {
        this.path = filePath;
    }
    
    @Override
    public String getConfigurationResourcePath() {
        return this.path;
    }
}
