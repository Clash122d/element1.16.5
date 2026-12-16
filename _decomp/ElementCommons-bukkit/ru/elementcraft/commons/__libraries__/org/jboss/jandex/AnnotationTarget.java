// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Collection;
import java.lang.annotation.Annotation;

public interface AnnotationTarget
{
    Kind kind();
    
    boolean isDeclaration();
    
    Declaration asDeclaration();
    
    ClassInfo asClass();
    
    FieldInfo asField();
    
    MethodInfo asMethod();
    
    MethodParameterInfo asMethodParameter();
    
    TypeTarget asType();
    
    RecordComponentInfo asRecordComponent();
    
    boolean hasAnnotation(final DotName p0);
    
    default boolean hasAnnotation(final String name) {
        return this.hasAnnotation(DotName.createSimple(name));
    }
    
    default boolean hasAnnotation(final Class<? extends Annotation> clazz) {
        return this.hasAnnotation(DotName.createSimple(clazz.getName()));
    }
    
    AnnotationInstance annotation(final DotName p0);
    
    default AnnotationInstance annotation(final String name) {
        return this.annotation(DotName.createSimple(name));
    }
    
    default AnnotationInstance annotation(final Class<? extends Annotation> clazz) {
        return this.annotation(DotName.createSimple(clazz.getName()));
    }
    
    Collection<AnnotationInstance> annotations(final DotName p0);
    
    default Collection<AnnotationInstance> annotations(final String name) {
        return this.annotations(DotName.createSimple(name));
    }
    
    default Collection<AnnotationInstance> annotations(final Class<? extends Annotation> clazz) {
        return this.annotations(DotName.createSimple(clazz.getName()));
    }
    
    Collection<AnnotationInstance> annotationsWithRepeatable(final DotName p0, final IndexView p1);
    
    default Collection<AnnotationInstance> annotationsWithRepeatable(final String name, final IndexView index) {
        return this.annotationsWithRepeatable(DotName.createSimple(name), index);
    }
    
    default Collection<AnnotationInstance> annotationsWithRepeatable(final Class<? extends Annotation> clazz, final IndexView index) {
        return this.annotationsWithRepeatable(DotName.createSimple(clazz.getName()), index);
    }
    
    Collection<AnnotationInstance> annotations();
    
    boolean hasDeclaredAnnotation(final DotName p0);
    
    default boolean hasDeclaredAnnotation(final String name) {
        return this.hasDeclaredAnnotation(DotName.createSimple(name));
    }
    
    default boolean hasDeclaredAnnotation(final Class<? extends Annotation> clazz) {
        return this.hasDeclaredAnnotation(DotName.createSimple(clazz.getName()));
    }
    
    AnnotationInstance declaredAnnotation(final DotName p0);
    
    default AnnotationInstance declaredAnnotation(final String name) {
        return this.declaredAnnotation(DotName.createSimple(name));
    }
    
    default AnnotationInstance declaredAnnotation(final Class<? extends Annotation> clazz) {
        return this.declaredAnnotation(DotName.createSimple(clazz.getName()));
    }
    
    Collection<AnnotationInstance> declaredAnnotationsWithRepeatable(final DotName p0, final IndexView p1);
    
    default Collection<AnnotationInstance> declaredAnnotationsWithRepeatable(final String name, final IndexView index) {
        return this.declaredAnnotationsWithRepeatable(DotName.createSimple(name), index);
    }
    
    default Collection<AnnotationInstance> declaredAnnotationsWithRepeatable(final Class<? extends Annotation> clazz, final IndexView index) {
        return this.declaredAnnotationsWithRepeatable(DotName.createSimple(clazz.getName()), index);
    }
    
    Collection<AnnotationInstance> declaredAnnotations();
    
    public enum Kind
    {
        CLASS, 
        FIELD, 
        METHOD, 
        METHOD_PARAMETER, 
        TYPE, 
        RECORD_COMPONENT;
    }
}
