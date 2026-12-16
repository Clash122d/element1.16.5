// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public final class ArrayType extends Type
{
    private final Type constituent;
    private final int dimensions;
    private int hash;
    
    public static ArrayType create(final Type constituent, final int dimensions) {
        return new ArrayType(constituent, dimensions);
    }
    
    public static Builder builder(final Type constituent, final int dimensions) {
        return new Builder(constituent, dimensions);
    }
    
    ArrayType(final Type constituent, final int dimensions) {
        this(constituent, dimensions, null);
    }
    
    ArrayType(final Type constituent, final int dimensions, final AnnotationInstance[] annotations) {
        super(DotName.OBJECT_NAME, annotations);
        this.dimensions = dimensions;
        this.constituent = constituent;
        if (dimensions < 1) {
            throw new IllegalArgumentException("Number of dimensions of an array type must be >= 1");
        }
    }
    
    @Deprecated
    public Type component() {
        return this.constituent;
    }
    
    public Type constituent() {
        return this.constituent;
    }
    
    public Type elementType() {
        Type element;
        for (element = this.constituent; element.kind() == Kind.ARRAY; element = element.asArrayType().constituent) {}
        return element;
    }
    
    public Type componentType() {
        if (this.dimensions == 1) {
            return this.constituent;
        }
        return new ArrayType(this.constituent, this.dimensions - 1);
    }
    
    public int dimensions() {
        return this.dimensions;
    }
    
    public int deepDimensions() {
        int result = this.dimensions;
        for (Type constituent = this.constituent; constituent.kind() == Kind.ARRAY; constituent = constituent.asArrayType().constituent) {
            result += constituent.asArrayType().dimensions;
        }
        return result;
    }
    
    @Override
    public DotName name() {
        final StringBuilder builder = new StringBuilder();
        Type type;
        for (type = this; type.kind() == Kind.ARRAY; type = type.asArrayType().constituent) {
            int dimensions = type.asArrayType().dimensions;
            while (dimensions-- > 0) {
                builder.append('[');
            }
        }
        if (type.kind() == Kind.PRIMITIVE) {
            builder.append(type.asPrimitiveType().toCode());
        }
        else {
            builder.append('L').append(type.name().toString()).append(';');
        }
        return DotName.createSimple(builder.toString());
    }
    
    @Override
    public Kind kind() {
        return Kind.ARRAY;
    }
    
    @Override
    public ArrayType asArrayType() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new ArrayType(this.constituent, this.dimensions, newAnnotations);
    }
    
    Type copyType(final Type component, final int dimensions) {
        return new ArrayType(component, dimensions, this.annotationArray());
    }
    
    @Override
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        this.appendRootComponent(builder, true);
        this.appendArraySyntax(builder);
        return builder.toString();
    }
    
    private void appendRootComponent(final StringBuilder builder, final boolean simple) {
        if (this.constituent.kind() == Kind.ARRAY) {
            this.constituent.asArrayType().appendRootComponent(builder, simple);
        }
        else {
            builder.append(this.constituent.toString(simple));
        }
    }
    
    private void appendArraySyntax(final StringBuilder builder) {
        if (this.annotationArray().length > 0) {
            builder.append(' ');
            this.appendAnnotations(builder);
        }
        for (int i = 0; i < this.dimensions; ++i) {
            builder.append("[]");
        }
        if (this.constituent.kind() == Kind.ARRAY) {
            this.constituent.asArrayType().appendArraySyntax(builder);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArrayType)) {
            return false;
        }
        final ArrayType arrayType = (ArrayType)o;
        return super.equals(o) && this.dimensions == arrayType.dimensions && this.constituent.equals(arrayType.constituent);
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash;
        if (hash != 0) {
            return hash;
        }
        hash = super.hashCode();
        hash = 31 * hash + this.constituent.hashCode();
        hash = 31 * hash + this.dimensions;
        return this.hash = hash;
    }
    
    @Override
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArrayType)) {
            return false;
        }
        final ArrayType arrayType = (ArrayType)o;
        return super.internEquals(o) && this.dimensions == arrayType.dimensions && this.constituent.internEquals(arrayType.constituent);
    }
    
    @Override
    int internHashCode() {
        int hash = super.internHashCode();
        hash = 31 * hash + this.constituent.internHashCode();
        hash = 31 * hash + this.dimensions;
        return hash;
    }
    
    public static final class Builder extends Type.Builder<Builder>
    {
        private final Type constituent;
        private final int dimensions;
        
        Builder(final Type constituent, final int dimensions) {
            super(DotName.OBJECT_NAME);
            this.constituent = constituent;
            this.dimensions = dimensions;
        }
        
        public ArrayType build() {
            return new ArrayType(this.constituent, this.dimensions, this.annotationsArray());
        }
    }
}
