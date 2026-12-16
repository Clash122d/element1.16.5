// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import java.lang.reflect.Type;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public interface Mapper
{
    @Nullable
    Object convertToBean(@Nullable final Object p0, @NotNull final TypeInformation p1, @NotNull final ConvertErrorRecorder p2);
    
    @Nullable
    default <T> T convertToBean(@Nullable final Object value, @NotNull final Class<T> clazz, @NotNull final ConvertErrorRecorder errorRecorder) {
        return (T)this.convertToBean(value, new TypeInformation(clazz), errorRecorder);
    }
    
    @Nullable
    Object toExportValue(@Nullable final Object p0);
}
