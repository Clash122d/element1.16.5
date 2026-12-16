// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.propertydescription;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface BeanPropertyDescription
{
    @NotNull
    String getName();
    
    @NotNull
    TypeInformation getTypeInformation();
    
    void setValue(@NotNull final Object p0, @NotNull final Object p1);
    
    @Nullable
    Object getValue(@NotNull final Object p0);
}
