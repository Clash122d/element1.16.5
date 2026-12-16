// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.lang.annotation.Annotation;

public final class AnnotationFactory
{
    public static <T extends Annotation> T create(final AnnotationDescriptor descriptor) {
        return create(descriptor, descriptor.type().getClassLoader());
    }
    
    public static <T extends Annotation> T createUsingTccl(final AnnotationDescriptor descriptor) {
        return create(descriptor, Thread.currentThread().getContextClassLoader());
    }
    
    public static <T extends Annotation> T create(final AnnotationDescriptor descriptor, final ClassLoader classLoader) {
        return (T)Proxy.newProxyInstance(classLoader, new Class[] { descriptor.type() }, new AnnotationProxy(descriptor));
    }
}
