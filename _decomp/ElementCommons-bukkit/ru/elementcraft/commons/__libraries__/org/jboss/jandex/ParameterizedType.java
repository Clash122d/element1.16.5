// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ParameterizedType extends Type
{
    private final Type[] arguments;
    private final Type owner;
    private int hash;
    
    public static ParameterizedType create(final DotName name, final Type... arguments) {
        return new ParameterizedType(name, arguments, null);
    }
    
    public static ParameterizedType create(final String name, final Type... arguments) {
        return create(DotName.createSimple(name), arguments);
    }
    
    public static ParameterizedType create(final Class<?> clazz, final Type... arguments) {
        return create(DotName.createSimple(clazz.getName()), arguments);
    }
    
    public static ParameterizedType create(final DotName name, final Type[] arguments, final Type owner) {
        return new ParameterizedType(name, arguments, owner);
    }
    
    public static ParameterizedType create(final String name, final Type[] arguments, final Type owner) {
        return create(DotName.createSimple(name), arguments, owner);
    }
    
    public static ParameterizedType create(final Class<?> clazz, final Type[] arguments, final Type owner) {
        return create(DotName.createSimple(clazz.getName()), arguments, owner);
    }
    
    public static Builder builder(final DotName name) {
        return new Builder(name);
    }
    
    public static Builder builder(final Class<?> clazz) {
        return builder(DotName.createSimple(clazz.getName()));
    }
    
    ParameterizedType(final DotName name, final Type[] arguments, final Type owner) {
        this(name, arguments, owner, null);
    }
    
    ParameterizedType(final DotName name, final Type[] arguments, final Type owner, final AnnotationInstance[] annotations) {
        super(name, annotations);
        this.arguments = ((arguments == null) ? ParameterizedType.EMPTY_ARRAY : arguments);
        this.owner = owner;
    }
    
    public List<Type> arguments() {
        return new ImmutableArrayList<Type>(this.arguments);
    }
    
    Type[] argumentsArray() {
        return this.arguments;
    }
    
    public Type owner() {
        return this.owner;
    }
    
    @Override
    public Kind kind() {
        return Kind.PARAMETERIZED_TYPE;
    }
    
    @Override
    public ParameterizedType asParameterizedType() {
        return this;
    }
    
    @Override
    ParameterizedType copyType(final AnnotationInstance[] newAnnotations) {
        return new ParameterizedType(this.name(), this.arguments, this.owner, newAnnotations);
    }
    
    ParameterizedType copyType(final Type[] arguments) {
        return new ParameterizedType(this.name(), arguments, this.owner, this.annotationArray());
    }
    
    ParameterizedType copyType(final int argumentIndex, final Type argument) {
        if (argumentIndex > this.arguments.length) {
            throw new IllegalArgumentException("Type argument index outside of bounds");
        }
        final Type[] arguments = this.arguments.clone();
        arguments[argumentIndex] = argument;
        return new ParameterizedType(this.name(), arguments, this.owner, this.annotationArray());
    }
    
    ParameterizedType copyType(final Type owner) {
        return new ParameterizedType(this.name(), this.arguments, owner, this.annotationArray());
    }
    
    @Override
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        if (this.owner != null) {
            builder.append(this.owner);
            builder.append('.');
            this.appendAnnotations(builder);
            builder.append(this.name().local());
        }
        else {
            final String packagePrefix = this.name().packagePrefix();
            if (packagePrefix != null) {
                builder.append(packagePrefix).append('.');
            }
            this.appendAnnotations(builder);
            builder.append(this.name().withoutPackagePrefix());
        }
        if (this.arguments.length > 0) {
            builder.append('<');
            builder.append(this.arguments[0].toString(true));
            for (int i = 1; i < this.arguments.length; ++i) {
                builder.append(", ").append(this.arguments[i].toString(true));
            }
            builder.append('>');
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
        final ParameterizedType other = (ParameterizedType)o;
        return (this.owner == other.owner || (this.owner != null && this.owner.equals(other.owner))) && Arrays.equals(this.arguments, other.arguments);
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash;
        if (hash != 0) {
            return hash;
        }
        hash = super.hashCode();
        hash = 31 * hash + Arrays.hashCode(this.arguments);
        hash = 31 * hash + ((this.owner != null) ? this.owner.hashCode() : 0);
        return this.hash = hash;
    }
    
    @Override
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!super.internEquals(o)) {
            return false;
        }
        final ParameterizedType other = (ParameterizedType)o;
        return (this.owner == other.owner || (this.owner != null && this.owner.internEquals(other.owner))) && TypeInterning.arrayEquals(this.arguments, other.arguments);
    }
    
    @Override
    int internHashCode() {
        int hash = super.internHashCode();
        hash = 31 * hash + TypeInterning.arrayHashCode(this.arguments);
        hash = 31 * hash + ((this.owner != null) ? this.owner.internHashCode() : 0);
        return hash;
    }
    
    public static final class Builder extends Type.Builder<Builder>
    {
        private List<Type> arguments;
        private Type owner;
        
        Builder(final DotName name) {
            super(name);
            this.arguments = new ArrayList<Type>();
        }
        
        public Builder addArgument(final Type argument) {
            this.arguments.add(Objects.requireNonNull(argument));
            return this;
        }
        
        public Builder addArgument(final Class<?> clazz) {
            return this.addArgument(ClassType.create(clazz));
        }
        
        public Builder setOwner(final Type owner) {
            this.owner = Objects.requireNonNull(owner);
            return this;
        }
        
        public ParameterizedType build() {
            return new ParameterizedType(this.name, this.arguments.isEmpty() ? Type.EMPTY_ARRAY : this.arguments.toArray(Type.EMPTY_ARRAY), this.owner, this.annotationsArray());
        }
    }
}
