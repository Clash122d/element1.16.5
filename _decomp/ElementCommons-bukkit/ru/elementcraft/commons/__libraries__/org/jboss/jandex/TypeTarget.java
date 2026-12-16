// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class TypeTarget implements AnnotationTarget
{
    private final AnnotationTarget enclosingTarget;
    private Type target;
    
    TypeTarget(final AnnotationTarget enclosingTarget, final Type target) {
        this.enclosingTarget = enclosingTarget;
        this.target = target;
    }
    
    TypeTarget(final AnnotationTarget enclosingTarget) {
        this(enclosingTarget, null);
    }
    
    void setTarget(final Type target) {
        this.target = target;
    }
    
    @Override
    public final Kind kind() {
        return Kind.TYPE;
    }
    
    @Override
    public boolean isDeclaration() {
        return false;
    }
    
    @Override
    public Declaration asDeclaration() {
        throw new IllegalArgumentException("Not a declaration");
    }
    
    public AnnotationTarget enclosingTarget() {
        return this.enclosingTarget;
    }
    
    public Type target() {
        return this.target;
    }
    
    public abstract Usage usage();
    
    public EmptyTypeTarget asEmpty() {
        throw new IllegalArgumentException("Not an empty type target");
    }
    
    public ClassExtendsTypeTarget asClassExtends() {
        throw new IllegalArgumentException("Not a class extends type target");
    }
    
    public MethodParameterTypeTarget asMethodParameterType() {
        throw new IllegalArgumentException("Not a method parameter type target");
    }
    
    public TypeParameterTypeTarget asTypeParameter() {
        throw new IllegalArgumentException("Not a type parameter target");
    }
    
    public TypeParameterBoundTypeTarget asTypeParameterBound() {
        throw new IllegalArgumentException("Not a type parameter bound target");
    }
    
    public ThrowsTypeTarget asThrows() {
        throw new IllegalArgumentException("Not a throws type target");
    }
    
    @Override
    public final ClassInfo asClass() {
        throw new IllegalArgumentException("Not a class");
    }
    
    @Override
    public final FieldInfo asField() {
        throw new IllegalArgumentException("Not a field");
    }
    
    @Override
    public final MethodInfo asMethod() {
        throw new IllegalArgumentException("Not a method");
    }
    
    @Override
    public final MethodParameterInfo asMethodParameter() {
        throw new IllegalArgumentException("Not a method parameter");
    }
    
    @Override
    public final TypeTarget asType() {
        return this;
    }
    
    @Override
    public final RecordComponentInfo asRecordComponent() {
        throw new IllegalArgumentException("Not a record component");
    }
    
    @Override
    public boolean hasAnnotation(final DotName name) {
        return this.target != null && this.target.hasAnnotation(name);
    }
    
    @Override
    public AnnotationInstance annotation(final DotName name) {
        if (this.target == null) {
            return null;
        }
        return this.target.annotation(name);
    }
    
    @Override
    public List<AnnotationInstance> annotations(final DotName name) {
        if (this.target == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.target.annotation(name));
    }
    
    @Override
    public List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
        if (this.target == null) {
            return Collections.emptyList();
        }
        return this.target.annotationsWithRepeatable(name, index);
    }
    
    @Override
    public List<AnnotationInstance> annotations() {
        if (this.target == null) {
            return Collections.emptyList();
        }
        return this.target.annotations();
    }
    
    @Override
    public boolean hasDeclaredAnnotation(final DotName name) {
        return this.hasAnnotation(name);
    }
    
    @Override
    public AnnotationInstance declaredAnnotation(final DotName name) {
        return this.annotation(name);
    }
    
    @Override
    public List<AnnotationInstance> declaredAnnotationsWithRepeatable(final DotName name, final IndexView index) {
        return this.annotationsWithRepeatable(name, index);
    }
    
    @Override
    public List<AnnotationInstance> declaredAnnotations() {
        return this.annotations();
    }
    
    public enum Usage
    {
        EMPTY, 
        CLASS_EXTENDS, 
        METHOD_PARAMETER, 
        TYPE_PARAMETER, 
        TYPE_PARAMETER_BOUND, 
        THROWS;
    }
}
