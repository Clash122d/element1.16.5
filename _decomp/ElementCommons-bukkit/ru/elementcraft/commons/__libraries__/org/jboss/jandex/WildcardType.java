// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class WildcardType extends Type
{
    public static final WildcardType UNBOUNDED;
    private final boolean isExtends;
    private final Type bound;
    private int hash;
    
    @Deprecated
    public static WildcardType create(final Type bound, final boolean isExtends) {
        return new WildcardType(bound, isExtends);
    }
    
    public static WildcardType createUpperBound(final Type upperBound) {
        return new WildcardType(upperBound, true);
    }
    
    public static WildcardType createUpperBound(final Class<?> upperBound) {
        return createUpperBound(ClassType.create(upperBound));
    }
    
    public static WildcardType createLowerBound(final Type lowerBound) {
        return new WildcardType(lowerBound, false);
    }
    
    public static WildcardType createLowerBound(final Class<?> lowerBound) {
        return createLowerBound(ClassType.create(lowerBound));
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    WildcardType(final Type bound, final boolean isExtends) {
        this(bound, isExtends, null);
    }
    
    WildcardType(final Type bound, final boolean isExtends, final AnnotationInstance[] annotations) {
        super(DotName.OBJECT_NAME, annotations);
        this.bound = ((isExtends && bound == null) ? ClassType.OBJECT_TYPE : bound);
        this.isExtends = isExtends;
    }
    
    @Override
    public DotName name() {
        if (this.isExtends && this.bound != null) {
            return this.bound.name();
        }
        return DotName.OBJECT_NAME;
    }
    
    public Type extendsBound() {
        return this.isExtends ? this.bound : ClassType.OBJECT_TYPE;
    }
    
    public Type superBound() {
        return this.isExtends ? null : this.bound;
    }
    
    Type bound() {
        return this.bound;
    }
    
    boolean isExtends() {
        return this.isExtends;
    }
    
    boolean hasImplicitObjectBound() {
        return this.isExtends && this.bound == ClassType.OBJECT_TYPE;
    }
    
    @Override
    public Kind kind() {
        return Kind.WILDCARD_TYPE;
    }
    
    @Override
    public WildcardType asWildcardType() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new WildcardType(this.bound, this.isExtends, newAnnotations);
    }
    
    Type copyType(final Type bound) {
        return new WildcardType(bound, this.isExtends, this.annotationArray());
    }
    
    @Override
    String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder();
        this.appendAnnotations(builder);
        builder.append('?');
        if (this.isExtends && this.bound != ClassType.OBJECT_TYPE) {
            builder.append(" extends ").append(this.bound.toString(true));
        }
        if (!this.isExtends && this.bound != null) {
            builder.append(" super ").append(this.bound.toString(true));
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
        final WildcardType other = (WildcardType)o;
        return this.isExtends == other.isExtends && this.bound.equals(other.bound);
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash;
        if (hash != 0) {
            return hash;
        }
        hash = super.hashCode();
        hash = 31 * hash + (this.isExtends ? 1 : 0);
        hash = 31 * hash + this.bound.hashCode();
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
        final WildcardType other = (WildcardType)o;
        return this.isExtends == other.isExtends && this.bound.internEquals(other.bound);
    }
    
    @Override
    int internHashCode() {
        int hash = super.internHashCode();
        hash = 31 * hash + (this.isExtends ? 1 : 0);
        hash = 31 * hash + this.bound.internHashCode();
        return hash;
    }
    
    static {
        UNBOUNDED = new WildcardType(null, true);
    }
    
    public static final class Builder extends Type.Builder<Builder>
    {
        private boolean isExtends;
        private Type bound;
        
        Builder() {
            super(DotName.OBJECT_NAME);
            this.isExtends = true;
        }
        
        public Builder setUpperBound(final Class<?> upperBound) {
            return this.setUpperBound(ClassType.create(upperBound));
        }
        
        public Builder setUpperBound(final Type upperBound) {
            this.bound = upperBound;
            this.isExtends = true;
            return this;
        }
        
        public Builder setLowerBound(final Class<?> lowerBound) {
            return this.setLowerBound(ClassType.create(lowerBound));
        }
        
        public Builder setLowerBound(final Type lowerBound) {
            this.bound = lowerBound;
            this.isExtends = false;
            return this;
        }
        
        public WildcardType build() {
            return new WildcardType(this.bound, this.isExtends, this.annotationsArray());
        }
    }
}
