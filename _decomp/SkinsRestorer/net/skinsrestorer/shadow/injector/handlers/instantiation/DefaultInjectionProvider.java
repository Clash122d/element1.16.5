// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import java.util.Iterator;
import java.lang.reflect.Modifier;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.javax.inject.Inject;
import java.lang.reflect.Field;
import java.util.List;
import java.lang.reflect.Constructor;

public class DefaultInjectionProvider extends StandardInjectionProvider
{
    private final String rootPackage;
    
    public DefaultInjectionProvider(final String rootPackage) {
        this.rootPackage = rootPackage;
    }
    
    @Override
    public <T> Resolution<T> safeGet(final Class<T> clazz) {
        this.verifyIsClassPackageAllowed(clazz);
        return super.safeGet(clazz);
    }
    
    @Override
    protected void validateInjection(final Class<?> clazz, final Constructor<?> constructor, final List<Field> fields) {
        super.validateInjection(clazz, constructor, fields);
        this.verifyIsClassPackageAllowed(clazz);
        final boolean hasConstructionInjection = constructor.isAnnotationPresent(Inject.class);
        for (final Field field : fields) {
            if (hasConstructionInjection && field.getDeclaringClass() == clazz) {
                throw new InjectorException(clazz + " may not have @Inject constructor and @Inject fields. Pass the fields via the constructor as well, remove the @Inject constructor, or use " + StandardInjectionProvider.class.getSimpleName() + " instead");
            }
            if (Modifier.isStatic(field.getModifiers())) {
                throw new InjectorException("@Inject may not be placed on static fields (found violation: '" + field + "')");
            }
        }
    }
    
    protected void verifyIsClassPackageAllowed(final Class<?> clazz) {
        final String packageName = clazz.getPackage().getName();
        if (!packageName.startsWith(this.rootPackage)) {
            throw new InjectorException("Class '" + clazz + "' with package '" + packageName + "' is outside of the allowed packages. It must be provided explicitly or the package must be passed to the constructor.");
        }
    }
}
