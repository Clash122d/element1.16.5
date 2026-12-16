// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.types;

import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.beanmapper.DefaultMapper;
import java.lang.reflect.Type;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.beanmapper.Mapper;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;

public class BeanPropertyType<B> implements PropertyType<B>
{
    private final TypeInformation beanType;
    private final Mapper mapper;
    
    public BeanPropertyType(@NotNull final TypeInformation beanType, @NotNull final Mapper mapper) {
        this.beanType = beanType;
        this.mapper = mapper;
    }
    
    @NotNull
    public static <B> BeanPropertyType<B> of(@NotNull final Class<B> type, @NotNull final Mapper mapper) {
        return new BeanPropertyType<B>(new TypeInformation(type), mapper);
    }
    
    @NotNull
    public static <B> BeanPropertyType<B> of(@NotNull final Class<B> type) {
        return of(type, DefaultMapper.getInstance());
    }
    
    @Override
    public B convert(@Nullable final Object object, @NotNull final ConvertErrorRecorder errorRecorder) {
        return (B)this.mapper.convertToBean(object, this.beanType, errorRecorder);
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final B value) {
        return this.mapper.toExportValue(value);
    }
}
