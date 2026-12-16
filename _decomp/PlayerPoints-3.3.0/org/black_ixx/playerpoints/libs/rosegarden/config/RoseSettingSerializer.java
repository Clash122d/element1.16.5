// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

@FunctionalInterface
public interface RoseSettingSerializer<T>
{
    T read(final CommentedConfigurationSection p0, final String p1);
    
    default T read(final CommentedConfigurationSection config, final RoseSetting<T> setting) {
        return this.read(config, setting.getKey());
    }
    
    default void write(final CommentedConfigurationSection config, final RoseSetting<T> setting, final T value) {
        this.write(config, setting.getKey(), value, setting.getComments());
    }
    
    default void write(final CommentedConfigurationSection config, final String key, final T value, final String... comments) {
        config.set(key, value, comments);
    }
}
