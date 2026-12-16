// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.propertydescription;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.lang.reflect.InvocationTargetException;
import net.skinsrestorer.shadow.configme.beanmapper.ConfigMeMapperException;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.lang.reflect.Method;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;

public class BeanPropertyDescriptionImpl implements BeanPropertyDescription
{
    private final String name;
    private final TypeInformation typeInformation;
    private final Method getter;
    private final Method setter;
    
    public BeanPropertyDescriptionImpl(@NotNull final String name, @NotNull final TypeInformation typeInformation, @NotNull final Method getter, @NotNull final Method setter) {
        this.name = name;
        this.typeInformation = typeInformation;
        this.getter = getter;
        this.setter = setter;
    }
    
    @NotNull
    @Override
    public String getName() {
        return this.name;
    }
    
    @NotNull
    @Override
    public TypeInformation getTypeInformation() {
        return this.typeInformation;
    }
    
    @Nullable
    @Override
    public Object getValue(@NotNull final Object bean) {
        try {
            return this.getter.invoke(bean, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new ConfigMeMapperException("Could not get property '" + this.name + "' from instance '" + bean + "'", e);
        }
    }
    
    @Override
    public void setValue(@NotNull final Object bean, @NotNull final Object value) {
        try {
            this.setter.invoke(bean, value);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new ConfigMeMapperException("Could not set property '" + this.name + "' to value '" + value + "' on instance '" + bean + "'", e);
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Bean property '" + this.name + "' with getter '" + this.getter + "'";
    }
}
