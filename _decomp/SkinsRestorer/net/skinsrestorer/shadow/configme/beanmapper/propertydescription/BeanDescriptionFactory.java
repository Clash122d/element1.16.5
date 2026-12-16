// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.propertydescription;

import java.util.Collection;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface BeanDescriptionFactory
{
    @NotNull
    Collection<BeanPropertyDescription> getAllProperties(@NotNull final Class<?> p0);
}
