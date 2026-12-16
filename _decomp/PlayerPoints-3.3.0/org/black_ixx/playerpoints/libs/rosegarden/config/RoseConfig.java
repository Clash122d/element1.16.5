// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.io.File;
import java.util.List;

public interface RoseConfig
{
    List<RoseSetting<?>> getSettings();
    
     <T> T get(final RoseSetting<T> p0);
    
    default <T> T get(final String key, final RoseSettingSerializer<T> serializer) {
        return this.get(key, serializer, (T)null);
    }
    
    default <T> T get(final String key, final RoseSettingSerializer<T> serializer, final T defaultValue) {
        return this.get((RoseSetting<T>)RoseSetting.of(key, (RoseSettingSerializer<T>)serializer, (T)defaultValue, new String[0]));
    }
    
     <T> void set(final RoseSetting<T> p0, final T p1);
    
    default <T> void set(final String key, final T value, final RoseSettingSerializer<T> serializer) {
        this.set((RoseSetting<T>)RoseSetting.of(key, (RoseSettingSerializer<T>)serializer, (T)value, new String[0]), value);
    }
    
    File getFile();
    
    CommentedFileConfiguration getBaseConfig();
    
    void reload();
    
    default void save() {
        this.getBaseConfig().save(this.getFile());
    }
    
    default Builder builder(final File file) {
        return new BasicRoseConfig.Builder(file);
    }
    
    public interface Builder
    {
        Builder header(final String... p0);
        
        Builder settings(final List<RoseSetting<?>> p0);
        
        Builder writeDefaultValueComments();
        
        RoseConfig build();
    }
}
