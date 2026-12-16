// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.objectmapping.meta;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import com.earth2me.essentials.libs.configurate.util.Types;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.lang.annotation.Annotation;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;

public interface PostProcessor
{
    void postProcess(final Object instance) throws SerializationException;
    
    default Factory methodsAnnotated(final Class<? extends Annotation> annotation) {
        return type -> {
            List<Method> methods = null;
            Types.allDeclaredMethods(GenericTypeReflector.erase(type)).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Method method = iterator.next();
                if (method.isAnnotationPresent(annotation)) {
                    final int modifiers = method.getModifiers();
                    if (Modifier.isAbstract(modifiers)) {
                        continue;
                    }
                    else if (Modifier.isStatic(modifiers)) {
                        new SerializationException(type, "Post-processor method " + method.getName() + "() annotated @" + annotation.getSimpleName() + " must not be static.");
                        throw;
                    }
                    else if (method.getParameterCount() != 0) {
                        new SerializationException(type, "Post-processor method " + method.getName() + "() annotated @" + annotation.getSimpleName() + " must not take any parameters.");
                        throw;
                    }
                    else {
                        method.getExceptionTypes();
                        final Class[] array;
                        final int length = array.length;
                        int i = 0;
                        while (i < length) {
                            final Class<?> exception = array[i];
                            if (!SerializationException.class.isAssignableFrom(exception)) {
                                new SerializationException(type, "Post-processor method " + method.getName() + "() annotated @" + annotation.getSimpleName() + " must only throw SerializationException or its subtypes, but is declared to throw " + exception.getSimpleName() + ".");
                                throw;
                            }
                            else {
                                ++i;
                            }
                        }
                        method.setAccessible(true);
                        if (methods == null) {
                            methods = new ArrayList<Method>();
                        }
                        methods.add(method);
                    }
                }
            }
            if (methods != null) {
                final List<Method> finalMethods = methods;
                return instance -> {
                    SerializationException aggregateException = null;
                    finalMethods.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Method postProcessorMethod = iterator2.next();
                        SerializationException exc = null;
                        try {
                            postProcessorMethod.invoke(instance, new Object[0]);
                        }
                        catch (final InvocationTargetException ex4) {
                            if (ex4.getCause() instanceof SerializationException) {
                                exc = (SerializationException)ex4.getCause();
                                exc.initType(type);
                            }
                            else if (ex4.getCause() != null) {
                                new SerializationException(type, "Failure occurred in post-processor method " + postProcessorMethod.getName() + "()", ex4.getCause());
                                final SerializationException ex6;
                                exc = ex6;
                            }
                            else {
                                new SerializationException(type, "Unknown error occurred attempting to invoke post-processor method " + postProcessorMethod.getName() + "()", ex4);
                                final SerializationException ex7;
                                exc = ex7;
                            }
                        }
                        catch (final IllegalAccessException | IllegalArgumentException ex5) {
                            new SerializationException(type, "Failed to invoke post-processor method " + postProcessorMethod.getName() + "()", ex5);
                            final SerializationException ex8;
                            exc = ex8;
                        }
                        if (exc != null) {
                            if (aggregateException == null) {
                                aggregateException = exc;
                            }
                            else {
                                aggregateException.addSuppressed(exc);
                            }
                        }
                    }
                    if (aggregateException != null) {
                        throw aggregateException;
                    }
                };
            }
            else {
                return null;
            }
        };
    }
    
    default Factory methodsAnnotatedPostProcess() {
        return methodsAnnotated(PostProcess.class);
    }
    
    public interface Factory
    {
        PostProcessor createProcessor(final Type type) throws SerializationException;
    }
}
