// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface MappingContext
{
    @NotNull
    MappingContext createChild(@NotNull final String p0, @NotNull final TypeInformation p1);
    
    @NotNull
    TypeInformation getTypeInformation();
    
    @Nullable
    default TypeInformation getGenericTypeInfoOrFail(final int index) {
        final TypeInformation genericType = this.getTypeInformation().getGenericType(index);
        if (genericType == null || genericType.getSafeToWriteClass() == null) {
            throw new ConfigMeMapperException(this, "The generic type " + index + " is not well defined");
        }
        return this.getTypeInformation().getGenericType(index);
    }
    
    @NotNull
    String createDescription();
    
    void registerError(@NotNull final String p0);
}
