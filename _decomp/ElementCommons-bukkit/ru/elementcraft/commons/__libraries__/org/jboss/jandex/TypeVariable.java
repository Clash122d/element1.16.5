// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class TypeVariable extends Type
{
    private static final int HASH_MASK = Integer.MAX_VALUE;
    private static final int IMPLICIT_MASK = Integer.MIN_VALUE;
    private final String identifier;
    private final Type[] bounds;
    private int hash;
    
    public static TypeVariable create(final String identifier) {
        return new TypeVariable(identifier, new Type[] { ClassType.OBJECT_TYPE });
    }
    
    public static Builder builder(final String identifier) {
        return new Builder(identifier);
    }
    
    TypeVariable(final String name) {
        this(name, TypeVariable.EMPTY_ARRAY);
    }
    
    TypeVariable(final String name, final Type[] bounds) {
        this(name, bounds, null);
    }
    
    TypeVariable(final String name, final Type[] bounds, final AnnotationInstance[] annotations) {
        this(name, bounds, annotations, false);
    }
    
    TypeVariable(final String name, final Type[] bounds, final AnnotationInstance[] annotations, final boolean implicitObjectBound) {
        super(DotName.OBJECT_NAME, annotations);
        this.identifier = name;
        this.bounds = bounds;
        this.hash = (implicitObjectBound ? Integer.MIN_VALUE : 0);
    }
    
    @Override
    public DotName name() {
        if (this.bounds.length > 0) {
            return this.bounds[0].name();
        }
        return DotName.OBJECT_NAME;
    }
    
    public String identifier() {
        return this.identifier;
    }
    
    public List<Type> bounds() {
        return new ImmutableArrayList<Type>(this.bounds);
    }
    
    Type[] boundArray() {
        return this.bounds;
    }
    
    boolean hasImplicitObjectBound() {
        return (this.hash & Integer.MIN_VALUE) != 0x0;
    }
    
    @Override
    public Kind kind() {
        return Kind.TYPE_VARIABLE;
    }
    
    @Override
    public TypeVariable asTypeVariable() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new TypeVariable(this.identifier, this.bounds, newAnnotations, this.hasImplicitObjectBound());
    }
    
    TypeVariable copyType(final int boundIndex, final Type bound) {
        if (boundIndex > this.bounds.length) {
            throw new IllegalArgumentException("Bound index outside of bounds");
        }
        final Type[] bounds = this.bounds.clone();
        bounds[boundIndex] = bound;
        return new TypeVariable(this.identifier, bounds, this.annotationArray(), this.hasImplicitObjectBound());
    }
    
    @Override
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        this.appendAnnotations(builder);
        builder.append(this.identifier);
        if (!simple && this.bounds.length > 0 && (this.bounds.length != 1 || !ClassType.OBJECT_TYPE.equals(this.bounds[0]))) {
            builder.append(" extends ").append(this.bounds[0].toString(true));
            for (int i = 1; i < this.bounds.length; ++i) {
                builder.append(" & ").append(this.bounds[i].toString(true));
            }
        }
        return builder.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        final TypeVariable that = (TypeVariable)o;
        return this.identifier.equals(that.identifier) && Arrays.equals(this.bounds, that.bounds) && this.hasImplicitObjectBound() == that.hasImplicitObjectBound();
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash & Integer.MAX_VALUE;
        if (hash != 0) {
            return hash;
        }
        hash = super.hashCode();
        hash = 31 * hash + this.identifier.hashCode();
        hash = 31 * hash + Arrays.hashCode(this.bounds);
        hash &= Integer.MAX_VALUE;
        this.hash |= hash;
        return hash;
    }
    
    @Override
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!super.internEquals(o)) {
            return false;
        }
        final TypeVariable that = (TypeVariable)o;
        return this.identifier.equals(that.identifier) && TypeInterning.arrayEquals(this.bounds, that.bounds) && this.hasImplicitObjectBound() == that.hasImplicitObjectBound();
    }
    
    @Override
    int internHashCode() {
        int hash = super.internHashCode();
        hash = 31 * hash + this.identifier.hashCode();
        hash = 31 * hash + TypeInterning.arrayHashCode(this.bounds);
        return hash;
    }
    
    public static final class Builder extends Type.Builder<Builder>
    {
        private final String identifier;
        private final List<Type> bounds;
        
        Builder(final String identifier) {
            super(DotName.OBJECT_NAME);
            this.identifier = identifier;
            this.bounds = new ArrayList<Type>();
        }
        
        public Builder addBound(final Type bound) {
            this.bounds.add(Objects.requireNonNull(bound));
            return this;
        }
        
        public Builder addBound(final Class<?> clazz) {
            return this.addBound(ClassType.create(clazz));
        }
        
        public TypeVariable build() {
            return new TypeVariable(this.identifier, this.bounds.isEmpty() ? new Type[] { ClassType.OBJECT_TYPE } : this.bounds.toArray(Type.EMPTY_ARRAY), this.annotationsArray());
        }
    }
}
