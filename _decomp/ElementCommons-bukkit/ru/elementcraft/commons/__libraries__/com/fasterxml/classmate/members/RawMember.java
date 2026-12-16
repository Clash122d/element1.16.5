// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.AnnotatedElement;
import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;

public abstract class RawMember
{
    protected final ResolvedType _declaringType;
    
    protected RawMember(final ResolvedType context) {
        this._declaringType = context;
    }
    
    public final ResolvedType getDeclaringType() {
        return this._declaringType;
    }
    
    public abstract Member getRawMember();
    
    public String getName() {
        return this.getRawMember().getName();
    }
    
    public boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }
    
    public boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }
    
    public boolean isPrivate() {
        return Modifier.isPrivate(this.getModifiers());
    }
    
    public boolean isProtected() {
        return Modifier.isProtected(this.getModifiers());
    }
    
    public boolean isPublic() {
        return Modifier.isPublic(this.getModifiers());
    }
    
    public Annotation[] getAnnotations() {
        return ((AnnotatedElement)this.getRawMember()).getAnnotations();
    }
    
    @Override
    public abstract boolean equals(final Object p0);
    
    @Override
    public abstract int hashCode();
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    protected final int getModifiers() {
        return this.getRawMember().getModifiers();
    }
}
