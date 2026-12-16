// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import net.skinsrestorer.shadow.configme.properties.types.BeanPropertyType;
import net.skinsrestorer.shadow.configme.beanmapper.Mapper;
import net.skinsrestorer.shadow.configme.beanmapper.DefaultMapper;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class BeanProperty<T> extends TypeBasedProperty<T>
{
    public BeanProperty(@NotNull final Class<T> beanType, @NotNull final String path, @NotNull final T defaultValue) {
        this((Class<Object>)beanType, path, defaultValue, DefaultMapper.getInstance());
    }
    
    public BeanProperty(@NotNull final Class<T> beanType, @NotNull final String path, @NotNull final T defaultValue, @NotNull final Mapper mapper) {
        super(path, defaultValue, BeanPropertyType.of(beanType, mapper));
    }
    
    protected BeanProperty(@NotNull final TypeInformation beanType, @NotNull final String path, @NotNull final T defaultValue, @NotNull final Mapper mapper) {
        super(path, defaultValue, new BeanPropertyType<T>(beanType, mapper));
        if (!beanType.getSafeToWriteClass().isInstance(defaultValue)) {
            throw new ConfigMeException("Default value for path '" + path + "' does not match bean type '" + beanType + "'");
        }
    }
}
