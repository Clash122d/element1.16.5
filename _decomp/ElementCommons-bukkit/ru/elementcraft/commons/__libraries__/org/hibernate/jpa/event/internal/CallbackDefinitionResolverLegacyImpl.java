// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.lang.reflect.Method;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityListeners;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ExcludeDefaultListeners;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ExcludeSuperclassListeners;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMethod;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public final class CallbackDefinitionResolverLegacyImpl
{
    private static final Logger log;
    private static boolean useAnnotationAnnotatedByListener;
    
    public static List<CallbackDefinition> resolveEntityCallbacks(final ReflectionManager reflectionManager, final XClass entityClass, final CallbackType callbackType) {
        final List<CallbackDefinition> callbackDefinitions = new ArrayList<CallbackDefinition>();
        List<String> callbacksMethodNames = new ArrayList<String>();
        final List<Class<?>> orderedListeners = new ArrayList<Class<?>>();
        XClass currentClazz = entityClass;
        boolean stopListeners = false;
        boolean stopDefaultListeners = false;
        do {
            CallbackDefinition callbackDefinition = null;
            final List<XMethod> methods = currentClazz.getDeclaredMethods();
            for (final XMethod xMethod : methods) {
                if (xMethod.isAnnotationPresent(callbackType.getCallbackAnnotation())) {
                    final Method method = reflectionManager.toMethod(xMethod);
                    final String methodName = method.getName();
                    if (callbacksMethodNames.contains(methodName)) {
                        continue;
                    }
                    if (callbackDefinition != null) {
                        throw new PersistenceException("You can only annotate one callback method with " + callbackType.getCallbackAnnotation().getName() + " in bean class: " + entityClass.getName());
                    }
                    callbackDefinition = new EntityCallback.Definition(method, callbackType);
                    final Class<?> returnType = method.getReturnType();
                    final Class<?>[] args = method.getParameterTypes();
                    if (returnType != Void.TYPE || args.length != 0) {
                        throw new RuntimeException("Callback methods annotated on the bean class must return void and take no arguments: " + callbackType.getCallbackAnnotation().getName() + " - " + xMethod);
                    }
                    ReflectHelper.ensureAccessibility(method);
                    if (CallbackDefinitionResolverLegacyImpl.log.isDebugEnabled()) {
                        CallbackDefinitionResolverLegacyImpl.log.debugf("Adding %s as %s callback for entity %s", methodName, callbackType.getCallbackAnnotation().getSimpleName(), entityClass.getName());
                    }
                    callbackDefinitions.add(0, callbackDefinition);
                    callbacksMethodNames.add(0, methodName);
                }
            }
            if (!stopListeners) {
                getListeners(currentClazz, orderedListeners);
                stopListeners = currentClazz.isAnnotationPresent(ExcludeSuperclassListeners.class);
                stopDefaultListeners = currentClazz.isAnnotationPresent(ExcludeDefaultListeners.class);
            }
            do {
                currentClazz = currentClazz.getSuperclass();
            } while (currentClazz != null && !currentClazz.isAnnotationPresent(Entity.class) && !currentClazz.isAnnotationPresent(MappedSuperclass.class));
        } while (currentClazz != null);
        if (!stopDefaultListeners) {
            final List<Class<?>> defaultListeners = reflectionManager.getDefaults().get(EntityListeners.class);
            if (defaultListeners != null) {
                final int defaultListenerSize = defaultListeners.size();
                for (int i = defaultListenerSize - 1; i >= 0; --i) {
                    orderedListeners.add(defaultListeners.get(i));
                }
            }
        }
        for (final Class<?> listener : orderedListeners) {
            CallbackDefinition callbackDefinition2 = null;
            if (listener != null) {
                final XClass xListener = reflectionManager.toXClass(listener);
                callbacksMethodNames = new ArrayList<String>();
                final List<XMethod> methods2 = xListener.getDeclaredMethods();
                for (final XMethod xMethod2 : methods2) {
                    if (xMethod2.isAnnotationPresent(callbackType.getCallbackAnnotation())) {
                        final Method method2 = reflectionManager.toMethod(xMethod2);
                        final String methodName2 = method2.getName();
                        if (callbacksMethodNames.contains(methodName2)) {
                            continue;
                        }
                        if (callbackDefinition2 != null) {
                            throw new PersistenceException("You can only annotate one callback method with " + callbackType.getCallbackAnnotation().getName() + " in bean class: " + entityClass.getName() + " and callback listener: " + listener.getName());
                        }
                        callbackDefinition2 = new ListenerCallback.Definition(listener, method2, callbackType);
                        final Class<?> returnType2 = method2.getReturnType();
                        final Class<?>[] args2 = method2.getParameterTypes();
                        if (returnType2 != Void.TYPE || args2.length != 1) {
                            throw new PersistenceException("Callback methods annotated in a listener bean class must return void and take one argument: " + callbackType.getCallbackAnnotation().getName() + " - " + method2);
                        }
                        ReflectHelper.ensureAccessibility(method2);
                        if (CallbackDefinitionResolverLegacyImpl.log.isDebugEnabled()) {
                            CallbackDefinitionResolverLegacyImpl.log.debugf("Adding %s as %s callback for entity %s", methodName2, callbackType.getCallbackAnnotation().getSimpleName(), entityClass.getName());
                        }
                        callbackDefinitions.add(0, callbackDefinition2);
                    }
                }
            }
        }
        return callbackDefinitions;
    }
    
    public static List<CallbackDefinition> resolveEmbeddableCallbacks(final ReflectionManager reflectionManager, final Class<?> entityClass, final Property embeddableProperty, final CallbackType callbackType) {
        final Class<?> embeddableClass = embeddableProperty.getType().getReturnedClass();
        final XClass embeddableXClass = reflectionManager.toXClass(embeddableClass);
        final Getter embeddableGetter = embeddableProperty.getGetter(entityClass);
        final List<CallbackDefinition> callbackDefinitions = new ArrayList<CallbackDefinition>();
        final List<String> callbacksMethodNames = new ArrayList<String>();
        XClass currentClazz = embeddableXClass;
        do {
            CallbackDefinition callbackDefinition = null;
            final List<XMethod> methods = currentClazz.getDeclaredMethods();
            for (final XMethod xMethod : methods) {
                if (xMethod.isAnnotationPresent(callbackType.getCallbackAnnotation())) {
                    final Method method = reflectionManager.toMethod(xMethod);
                    final String methodName = method.getName();
                    if (callbacksMethodNames.contains(methodName)) {
                        continue;
                    }
                    if (callbackDefinition != null) {
                        throw new PersistenceException("You can only annotate one callback method with " + callbackType.getCallbackAnnotation().getName() + " in bean class: " + embeddableXClass.getName());
                    }
                    callbackDefinition = new EmbeddableCallback.Definition(embeddableGetter, method, callbackType);
                    final Class<?> returnType = method.getReturnType();
                    final Class<?>[] args = method.getParameterTypes();
                    if (returnType != Void.TYPE || args.length != 0) {
                        throw new RuntimeException("Callback methods annotated on the bean class must return void and take no arguments: " + callbackType.getCallbackAnnotation().getName() + " - " + xMethod);
                    }
                    ReflectHelper.ensureAccessibility(method);
                    if (CallbackDefinitionResolverLegacyImpl.log.isDebugEnabled()) {
                        CallbackDefinitionResolverLegacyImpl.log.debugf("Adding %s as %s callback for entity %s", methodName, callbackType.getCallbackAnnotation().getSimpleName(), embeddableXClass.getName());
                    }
                    callbackDefinitions.add(0, callbackDefinition);
                    callbacksMethodNames.add(0, methodName);
                }
            }
            do {
                currentClazz = currentClazz.getSuperclass();
            } while (currentClazz != null && !currentClazz.isAnnotationPresent(MappedSuperclass.class));
        } while (currentClazz != null);
        return callbackDefinitions;
    }
    
    private static void getListeners(final XClass currentClazz, final List<Class<?>> orderedListeners) {
        EntityListeners entityListeners = currentClazz.getAnnotation(EntityListeners.class);
        if (entityListeners != null) {
            final Class<?>[] classes = entityListeners.value();
            final int size = classes.length;
            for (int index = size - 1; index >= 0; --index) {
                orderedListeners.add(classes[index]);
            }
        }
        if (CallbackDefinitionResolverLegacyImpl.useAnnotationAnnotatedByListener) {
            final Annotation[] annotations2;
            final Annotation[] annotations = annotations2 = currentClazz.getAnnotations();
            for (final Annotation annot : annotations2) {
                entityListeners = annot.getClass().getAnnotation(EntityListeners.class);
                if (entityListeners != null) {
                    final Class<?>[] classes2 = entityListeners.value();
                    final int size2 = classes2.length;
                    for (int index2 = size2 - 1; index2 >= 0; --index2) {
                        orderedListeners.add(classes2[index2]);
                    }
                }
            }
        }
    }
    
    static {
        log = Logger.getLogger(CallbackDefinitionResolverLegacyImpl.class);
        CallbackDefinitionResolverLegacyImpl.useAnnotationAnnotatedByListener = false;
        final Target target = EntityListeners.class.getAnnotation(Target.class);
        if (target != null) {
            for (final ElementType type : target.value()) {
                if (type.equals(ElementType.ANNOTATION_TYPE)) {
                    CallbackDefinitionResolverLegacyImpl.useAnnotationAnnotatedByListener = true;
                    break;
                }
            }
        }
    }
}
