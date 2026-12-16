// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public final class UnresolvedTypeVariable extends Type
{
    private final String name;
    
    UnresolvedTypeVariable(final String name) {
        this(name, null);
    }
    
    UnresolvedTypeVariable(final String name, final AnnotationInstance[] annotations) {
        super(DotName.OBJECT_NAME, annotations);
        this.name = name;
    }
    
    public String identifier() {
        return this.name;
    }
    
    @Override
    public Kind kind() {
        return Kind.UNRESOLVED_TYPE_VARIABLE;
    }
    
    @Override
    public UnresolvedTypeVariable asUnresolvedTypeVariable() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new UnresolvedTypeVariable(this.name, newAnnotations);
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
        if (this == o) {
            return true;
        }
        if (!(o instanceof UnresolvedTypeVariable)) {
            return false;
        }
        final UnresolvedTypeVariable other = (UnresolvedTypeVariable)o;
        return super.equals(other) && this.name.equals(other.name);
    }
    
    @Override
    public int hashCode() {
        int hash = super.hashCode();
        hash = 31 * hash + this.name.hashCode();
        return hash;
    }
    
    @Override
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UnresolvedTypeVariable)) {
            return false;
        }
        final UnresolvedTypeVariable other = (UnresolvedTypeVariable)o;
        return super.internEquals(other) && this.name.equals(other.name);
    }
    
    @Override
    int internHashCode() {
        int hash = super.internHashCode();
        hash = 31 * hash + this.name.hashCode();
        return hash;
    }
}
