// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.common;

import us.ajg0702.leaderboards.libs.configurate.CommentedConfigurationNode;
import java.util.List;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.logging.Logger;
import java.io.File;

public class Config implements ConfigInterface
{
    ConfigFile cf;
    
    public Config(final File dataFolder, final Logger logger) throws ConfigurateException {
        this(dataFolder, logger, null);
    }
    
    public Config(final File dataFolder, final Logger logger, final Class<?> getDefaultFrom) throws ConfigurateException {
        this.cf = new ConfigFile(dataFolder, logger, "config.yml", getDefaultFrom);
    }
    
    @Override
    public Object get(final String key) {
        return this.cf.get(key);
    }
    
    @Override
    public Integer getInt(final String key) {
        return this.cf.getInt(key);
    }
    
    @Override
    public String getString(final String key) {
        return this.cf.getString(key);
    }
    
    @Override
    public List<String> getStringList(final String key) {
        return this.cf.getStringList(key);
    }
    
    @Override
    public boolean getBoolean(final String key) {
        return this.cf.getBoolean(key);
    }
    
    @Override
    public double getDouble(final String key) {
        return this.cf.getDouble(key);
    }
    
    public ConfigFile getConfigFile() {
        return this.cf;
    }
    
    public CommentedConfigurationNode getNode() {
        return this.cf.getConfig();
    }
    
    public boolean hasEntry(final String key) {
        return this.cf.hasEntry(key);
    }
    
    @Override
    public void reload() throws ConfigurateException {
        this.cf.reload();
    }
}
