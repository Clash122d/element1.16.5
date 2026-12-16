// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.JavaXMember;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class HCANNHelper
{
    public static boolean hasAnnotation(final AnnotatedElement element, final Class<? extends Annotation> annotationToCheck) {
        return element != null && element.isAnnotationPresent(annotationToCheck);
    }
    
    public static boolean hasAnnotation(final AnnotatedElement element, final Class<? extends Annotation> annotationToCheck, final Class<? extends Annotation> annotationToCheck2) {
        return element != null && (element.isAnnotationPresent(annotationToCheck) || element.isAnnotationPresent(annotationToCheck2));
    }
    
    public static boolean hasAnnotation(final XAnnotatedElement element, final Class<? extends Annotation> annotationToCheck) {
        return element != null && element.isAnnotationPresent(annotationToCheck);
    }
    
    public static boolean hasAnnotation(final XAnnotatedElement element, final Class<? extends Annotation> annotationToCheck, final Class<? extends Annotation> annotationToCheck2) {
        return element != null && (element.isAnnotationPresent(annotationToCheck) || element.isAnnotationPresent(annotationToCheck2));
    }
    
    public static boolean hasAnnotation(final XAnnotatedElement element, final Class<? extends Annotation>... annotationsToCheck) {
        assert annotationsToCheck != null && annotationsToCheck.length > 0;
        if (element == null) {
            return false;
        }
        for (int i = 0; i < annotationsToCheck.length; ++i) {
            if (element.isAnnotationPresent(annotationsToCheck[i])) {
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public static String annotatedElementSignature(final XProperty property) {
        return getUnderlyingMember(property).toString();
    }
    
    public static String annotatedElementSignature(final JavaXMember member) {
        return getUnderlyingMember(member).toString();
    }
    
    @Deprecated
    public static Member getUnderlyingMember(final XProperty property) {
        if (property instanceof JavaXMember) {
            final JavaXMember member = (JavaXMember)property;
            return member.getMember();
        }
        throw new HibernateException("Can only extract Member from a XProperty which is a JavaXMember");
    }
    
    public static Member getUnderlyingMember(final JavaXMember member) {
        return member.getMember();
    }
    
    public static <T extends Annotation> T findAnnotation(final XAnnotatedElement annotatedElement, final Class<T> annotationType) {
        final T direct = annotatedElement.getAnnotation(annotationType);
        if (direct != null) {
            return direct;
        }
        final Annotation[] annotations2;
        final Annotation[] annotations = annotations2 = annotatedElement.getAnnotations();
        for (final Annotation annotation : annotations2) {
            if (!annotationType.equals(annotation.getClass())) {
                final T metaAnnotation = annotation.annotationType().getAnnotation(annotationType);
                if (metaAnnotation != null) {
                    return metaAnnotation;
                }
            }
        }
        return null;
    }
    
    public static List<Annotation> findContainingAnnotations(final XAnnotatedElement annotatedElement, final Class<? extends Annotation> annotationType) {
        final List<Annotation> result = new ArrayList<Annotation>();
        final Annotation[] annotations2;
        final Annotation[] annotations = annotations2 = annotatedElement.getAnnotations();
        for (final Annotation annotation : annotations2) {
            final Annotation metaAnn = annotation.annotationType().getAnnotation(annotationType);
            if (metaAnn != null) {
                result.add(annotation);
            }
        }
        return result;
    }
}
