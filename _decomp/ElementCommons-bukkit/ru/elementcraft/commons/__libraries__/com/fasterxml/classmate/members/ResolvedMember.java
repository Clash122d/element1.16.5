// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Modifier;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Member;

public abstract class ResolvedMember<T extends Member>
{
    protected final ResolvedType _declaringType;
    protected final Annotations _annotations;
    protected final T _member;
    protected final ResolvedType _type;
    protected final int _hashCode;
    
    protected ResolvedMember(final ResolvedType context, final Annotations ann, final T member, final ResolvedType type) {
        this._declaringType = context;
        this._annotations = ann;
        this._member = member;
        this._type = type;
        this._hashCode = ((this._member == null) ? 0 : this._member.hashCode());
    }
    
    public void applyOverride(final Annotation override) {
        this._annotations.add(override);
    }
    
    public void applyOverrides(final Annotations overrides) {
        this._annotations.addAll(overrides);
    }
    
    public void applyDefault(final Annotation override) {
        this._annotations.addAsDefault(override);
    }
    
    public <A extends Annotation> A get(final Class<A> cls) {
        return this._annotations.get(cls);
    }
    
    public Annotations getAnnotations() {
        return this._annotations;
    }
    
    public final ResolvedType getDeclaringType() {
        return this._declaringType;
    }
    
    public ResolvedType getType() {
        return this._type;
    }
    
    public T getRawMember() {
        return this._member;
    }
    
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
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    protected final int getModifiers() {
        return this.getRawMember().getModifiers();
    }
    
    @Override
    public int hashCode() {
        return this._hashCode;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final ResolvedMember<?> other = (ResolvedMember<?>)o;
        return other._member == this._member;
    }
}
