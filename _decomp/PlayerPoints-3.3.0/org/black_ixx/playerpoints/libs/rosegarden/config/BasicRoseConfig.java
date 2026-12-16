// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.io.File;

class BasicRoseConfig implements RoseConfig
{
    private final File file;
    private final List<RoseSetting<?>> settings;
    private final Map<RoseSetting<?>, Object> settingsValueCache;
    private final String[] header;
    private final boolean writeDefaultValueComments;
    private CommentedFileConfiguration fileConfiguration;
    
    private BasicRoseConfig(final File file, final List<RoseSetting<?>> settings, final String[] header, final boolean writeDefaultValueComments) {
        this.file = file;
        this.settings = settings;
        this.settingsValueCache = new HashMap<RoseSetting<?>, Object>(Math.min(16, this.settings.size()));
        this.header = header;
        this.writeDefaultValueComments = writeDefaultValueComments;
        this.reload();
    }
    
    @Override
    public <T> T get(final RoseSetting<T> setting) {
        if (this.settingsValueCache.containsKey(setting)) {
            return (T)this.settingsValueCache.get(setting);
        }
        try {
            final T value = setting.getSerializer().read(this.getBaseConfig(), setting);
            this.settingsValueCache.put(setting, value);
            return value;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return setting.getDefaultValue();
        }
    }
    
    @Override
    public <T> void set(final RoseSetting<T> setting, final T value) {
        setting.getSerializer().write(this.getBaseConfig(), setting, value);
        this.settingsValueCache.put(setting, value);
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public CommentedFileConfiguration getBaseConfig() {
        if (this.fileConfiguration == null) {
            this.fileConfiguration = CommentedFileConfiguration.loadConfiguration(this.file);
        }
        return this.fileConfiguration;
    }
    
    @Override
    public void reload() {
        this.fileConfiguration = null;
        this.settingsValueCache.clear();
        if (this.settings.isEmpty() && this.header.length == 0) {
            return;
        }
        boolean changed;
        final boolean appendHeader = changed = !this.file.exists();
        final CommentedFileConfiguration config = this.getBaseConfig();
        if (appendHeader) {
            config.addComments(this.header);
        }
        for (final RoseSetting<?> setting : this.settings) {
            if (config.contains(setting.getKey())) {
                continue;
            }
            setting.writeDefault(config, this.writeDefaultValueComments);
            changed = true;
        }
        if (changed) {
            this.save();
        }
    }
    
    @Override
    public List<RoseSetting<?>> getSettings() {
        return Collections.unmodifiableList((List<? extends RoseSetting<?>>)this.settings);
    }
    
    public static class Builder implements RoseConfig.Builder
    {
        private final File file;
        private String[] header;
        private List<RoseSetting<?>> settings;
        private boolean writeDefaultValueComments;
        
        public Builder(final File file) {
            this.file = file;
            this.header = new String[0];
            this.settings = Collections.emptyList();
            this.writeDefaultValueComments = false;
        }
        
        @Override
        public RoseConfig.Builder header(final String... header) {
            this.header = header;
            return this;
        }
        
        @Override
        public RoseConfig.Builder settings(final List<RoseSetting<?>> settings) {
            this.settings = new ArrayList<RoseSetting<?>>(settings);
            return this;
        }
        
        @Override
        public RoseConfig.Builder writeDefaultValueComments() {
            this.writeDefaultValueComments = true;
            return this;
        }
        
        @Override
        public RoseConfig build() {
            return new BasicRoseConfig(this.file, this.settings, this.header, this.writeDefaultValueComments, null);
        }
    }
}
