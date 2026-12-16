// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.util.function.Supplier;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;

public interface RoseSetting<T>
{
    String getKey();
    
    RoseSettingSerializer<T> getSerializer();
    
    T getDefaultValue();
    
    String[] getComments();
    
    default T get() {
        throw new UnsupportedOperationException("get() is not supported for this setting, missing backing config");
    }
    
    default boolean isBacked() {
        return false;
    }
    
    default void writeDefault(final CommentedConfigurationSection config, final boolean writeDefaultValueComment) {
        if (!writeDefaultValueComment) {
            this.getSerializer().write(config, this, this.getDefaultValue());
            return;
        }
        final T defaultValue = this.getDefaultValue();
        final List<String> comments = new ArrayList<String>(Arrays.asList(this.getComments()));
        if (defaultValue != null && !(defaultValue instanceof Collection)) {
            final String defaultValueString = defaultValue.toString();
            String defaultComment = "Default: ";
            if (RoseGardenUtils.containsConfigSpecialCharacters(defaultValueString)) {
                defaultComment = defaultComment + "'" + defaultValueString + "'";
            }
            else {
                defaultComment += defaultValueString;
            }
            comments.add(defaultComment);
        }
        final String[] commentsArray = comments.toArray(new String[0]);
        this.getSerializer().write(config, this.getKey(), this.getDefaultValue(), commentsArray);
    }
    
    default <T> RoseSetting<T> of(final String key, final RoseSettingSerializer<T> serializer, final T defaultValue, final String... comments) {
        return of(key, serializer, () -> defaultValue, comments);
    }
    
    default <T> RoseSetting<T> of(final String key, final RoseSettingSerializer<T> serializer, final Supplier<T> defaultValueSupplier, final String... comments) {
        return new BasicRoseSetting<T>(key, serializer, defaultValueSupplier, comments);
    }
    
    default RoseSetting<CommentedConfigurationSection> ofSection(final String key, final String... comments) {
        return new BasicRoseSetting<CommentedConfigurationSection>(key, RoseSettingSerializers.SECTION, (CommentedConfigurationSection)null, comments);
    }
    
    default <T> RoseSetting<T> backed(final RosePlugin rosePlugin, final String key, final RoseSettingSerializer<T> serializer, final T defaultValue, final String... comments) {
        return backed(rosePlugin, key, serializer, () -> defaultValue, comments);
    }
    
    default <T> RoseSetting<T> backed(final RosePlugin rosePlugin, final String key, final RoseSettingSerializer<T> serializer, final Supplier<T> defaultValueSupplier, final String... comments) {
        return new BackedRoseSetting<T>(rosePlugin, key, serializer, defaultValueSupplier, comments);
    }
    
    default RoseSetting<CommentedConfigurationSection> backedSection(final RosePlugin rosePlugin, final String key, final String... comments) {
        return new BackedRoseSetting<CommentedConfigurationSection>(rosePlugin, key, RoseSettingSerializers.SECTION, (CommentedConfigurationSection)null, comments);
    }
}
