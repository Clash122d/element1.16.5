// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.annotation.ServiceImplementation;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import java.util.Map;

enum AnnotatedMethodServiceFactory
{
    INSTANCE;
    
    Map<? extends Service<?, ?>, TypeToken<? extends Service<?, ?>>> lookupServices(final Object instance) throws Exception {
        final Map<Service<?, ?>, TypeToken<? extends Service<?, ?>>> map = new HashMap<Service<?, ?>, TypeToken<? extends Service<?, ?>>>();
        final Class<?> clazz = instance.getClass();
        for (final Method method : clazz.getDeclaredMethods()) {
            final ServiceImplementation serviceImplementation = method.getAnnotation(ServiceImplementation.class);
            if (serviceImplementation != null) {
                if (method.getParameterCount() != 1) {
                    throw new IllegalArgumentException(String.format("Method '%s' in class '%s' has wrong parameter count. Expected 1, got %d", method.getName(), instance.getClass().getCanonicalName(), method.getParameterCount()));
                }
                map.put(new AnnotatedMethodService<Object, Object>(instance, method), TypeToken.get(serviceImplementation.value()));
            }
        }
        return map;
    }
}
