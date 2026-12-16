// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.lang.annotation.Annotation;

public class Annotations<A extends Annotation>
{
    private final Class<A> annotationClass;
    private final List<A> annotations;
    
    public Annotations(final Class<A> annotationClass) {
        this.annotations = new ArrayList<A>();
        this.annotationClass = annotationClass;
    }
    
    public static <T extends Annotation> Annotations<T> of(final Class<T> annotationClass) {
        return new Annotations<T>(annotationClass);
    }
    
    public Annotations onMethod(final Method method) {
        final A a = method.getAnnotation(this.annotationClass);
        if (a != null) {
            this.annotations.add(a);
        }
        return this;
    }
    
    public Annotations<A> onClass(final Class type) {
        final A a = type.getAnnotation(this.annotationClass);
        if (a != null) {
            this.annotations.add(a);
        }
        return this;
    }
    
    public Annotations<A> onPackageHierarchyOf(final Class type) {
        Package pck = type.getPackage();
        String packageName = pck.getName();
        while (true) {
            if (pck != null) {
                final A a = pck.getAnnotation(this.annotationClass);
                if (a != null) {
                    this.annotations.add(a);
                }
            }
            final int ndx = packageName.lastIndexOf(46);
            if (ndx == -1) {
                break;
            }
            packageName = packageName.substring(0, ndx);
            type.getClassLoader();
            pck = Package.getPackage(packageName);
        }
        return this;
    }
    
    public List<A> collect() {
        return this.annotations;
    }
}
