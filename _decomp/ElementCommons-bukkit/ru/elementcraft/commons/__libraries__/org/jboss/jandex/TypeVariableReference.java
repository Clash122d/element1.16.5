// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Objects;

public final class TypeVariableReference extends Type
{
    private final String name;
    private TypeVariable target;
    private final DotName internalClassName;
    
    TypeVariableReference(final String name, final DotName internalClassName) {
        this(name, null, null, internalClassName);
    }
    
    TypeVariableReference(final String name, final TypeVariable target, final AnnotationInstance[] annotations, final DotName internalClassName) {
        super(DotName.OBJECT_NAME, annotations);
        this.name = name;
        this.target = target;
        this.internalClassName = internalClassName;
    }
    
    @Override
    public DotName name() {
        if (this.target == null) {
            throw new IllegalStateException("Type variable reference " + this.name + " was not patched correctly");
        }
        return this.target.name();
    }
    
    public String identifier() {
        return this.name;
    }
    
    public TypeVariable follow() {
        if (this.target == null) {
            throw new IllegalStateException("Type variable reference " + this.name + " was not patched correctly");
        }
        return this.target;
    }
    
    DotName internalClassName() {
        return this.internalClassName;
    }
    
    @Override
    public Kind kind() {
        return Kind.TYPE_VARIABLE_REFERENCE;
    }
    
    @Override
    public TypeVariableReference asTypeVariableReference() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new TypeVariableReference(this.name, this.target, newAnnotations, this.internalClassName);
    }
    
    void setTarget(final TypeVariable target) {
        if (target == null) {
            throw new IllegalArgumentException("Type variable reference target must not be null");
        }
        this.target = target;
    }
    
    @Override
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        this.appendAnnotations(builder);
        builder.append(this.name);
        return builder.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this.target == null) {
            throw new IllegalStateException("Type variable reference " + this.name + " was not patched correctly");
        }
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        final TypeVariableReference that = (TypeVariableReference)o;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        if (this.target == null) {
            throw new IllegalStateException("Type variable reference " + this.name + " was not patched correctly");
        }
        int hash = super.hashCode();
        hash = 31 * hash + this.name.hashCode();
        return hash;
    }
    
    @Override
    boolean internEquals(final Object o) {
        return this == o;
    }
    
    @Override
    int internHashCode() {
        return Objects.hash(this.name, this.internalClassName);
    }
}
