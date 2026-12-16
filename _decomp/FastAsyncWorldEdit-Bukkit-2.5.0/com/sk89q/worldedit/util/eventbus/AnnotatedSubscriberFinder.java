// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

class AnnotatedSubscriberFinder implements SubscriberFindingStrategy
{
    @Override
    public Multimap<Class<?>, EventHandler> findAllSubscribers(final Object listener) {
        final Multimap<Class<?>, EventHandler> methodsInListener = (Multimap<Class<?>, EventHandler>)HashMultimap.create();
        for (Class<?> clazz = listener.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            for (final Method method : clazz.getMethods()) {
                final Subscribe annotation = method.getAnnotation(Subscribe.class);
                method.setAccessible(true);
                if (annotation != null) {
                    final Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation, but requires " + parameterTypes.length + " arguments. Event handler methods must require a single argument.");
                    }
                    final Class<?> eventType = parameterTypes[0];
                    MethodHandle handle;
                    try {
                        handle = MethodHandles.publicLookup().unreflect(method);
                    }
                    catch (final IllegalAccessException e) {
                        throw new IllegalArgumentException("Method " + method + " failed to unreflect.", (Throwable)e);
                    }
                    final EventHandler handler = new MethodHandleEventHandler(annotation.priority(), listener, handle, method.getName());
                    methodsInListener.put((Object)eventType, (Object)handler);
                }
            }
        }
        return methodsInListener;
    }
}
