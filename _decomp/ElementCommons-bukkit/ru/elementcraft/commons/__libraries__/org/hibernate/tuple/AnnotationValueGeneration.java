// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.AnnotationBasedGenerator;
import java.lang.annotation.Annotation;

@Deprecated(since = "6.2", forRemoval = true)
public interface AnnotationValueGeneration<A extends Annotation> extends ValueGeneration, AnnotationBasedGenerator<A>
{
    void initialize(final A p0, final Class<?> p1);
    
    default void initialize(final A annotation, final Member member, final GeneratorCreationContext context) {
        this.initialize(annotation, getPropertyType(member));
    }
    
    default Class<?> getPropertyType(final Member member) {
        if (member instanceof Field) {
            return ((Field)member).getType();
        }
        if (member instanceof Method) {
            return ((Method)member).getReturnType();
        }
        throw new AssertionFailure("member should have been a method or field");
    }
}
