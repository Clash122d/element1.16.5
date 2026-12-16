// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.postconstruct;

import net.skinsrestorer.shadow.javax.annotation.Nullable;
import java.lang.reflect.Modifier;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import net.skinsrestorer.shadow.injector.utils.ReflectionUtils;
import java.lang.reflect.Method;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public class PostConstructMethodInvoker implements Handler
{
    @Override
    public <T> T postProcess(final T object, final ResolutionContext context, final Resolution<?> resolution) {
        final Class<?> clazz = object.getClass();
        final List<Method> postConstructMethods = getPostConstructMethods(clazz);
        for (int i = postConstructMethods.size() - 1; i >= 0; --i) {
            ReflectionUtils.invokeMethod(postConstructMethods.get(i), object, new Object[0]);
        }
        return null;
    }
    
    private static List<Method> getPostConstructMethods(final Class<?> clazz) {
        final List<Method> postConstructMethods = new ArrayList<Method>();
        for (Class<?> currentClass = clazz; currentClass != null; currentClass = currentClass.getSuperclass()) {
            final Method postConstruct = getAndValidatePostConstructMethod(currentClass);
            if (postConstruct != null) {
                postConstructMethods.add(postConstruct);
            }
        }
        return postConstructMethods;
    }
    
    @Nullable
    private static Method getAndValidatePostConstructMethod(final Class<?> clazz) {
        Method postConstructMethod = null;
        for (final Method method : ReflectionUtils.safeGetDeclaredMethods(clazz)) {
            if (method.isAnnotationPresent(PostConstruct.class)) {
                if (postConstructMethod != null) {
                    throw new InjectorException("Multiple methods with @PostConstruct in " + clazz);
                }
                if (method.getParameterTypes().length > 0 || Modifier.isStatic(method.getModifiers())) {
                    throw new InjectorException("@PostConstruct method may not be static or have any parameters. Invalid method in " + clazz);
                }
                if (method.getReturnType() != Void.TYPE) {
                    throw new InjectorException("@PostConstruct method must have return type void. Offending class: " + clazz);
                }
                postConstructMethod = method;
            }
        }
        return postConstructMethod;
    }
}
