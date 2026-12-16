// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Member;

public abstract class ResolvedParameterizedMember<T extends Member> extends ResolvedMember<T>
{
    protected final ResolvedType[] _paramTypes;
    protected final Annotations[] _paramAnnotations;
    
    protected ResolvedParameterizedMember(final ResolvedType context, final Annotations ann, final T member, final ResolvedType type, final ResolvedType[] argumentTypes) {
        super(context, ann, member, type);
        this._paramTypes = ((argumentTypes == null) ? ResolvedType.NO_TYPES : argumentTypes);
        this._paramAnnotations = new Annotations[this._paramTypes.length];
    }
    
    public Annotations getParameterAnnotations(final int index) {
        if (index >= this._paramTypes.length) {
            throw new IndexOutOfBoundsException("No parameter at index " + index + ", this is greater than the total number of parameters");
        }
        if (this._paramAnnotations[index] == null) {
            this._paramAnnotations[index] = new Annotations();
        }
        return this._paramAnnotations[index];
    }
    
    public void applyParamOverride(final int index, final Annotation override) {
        if (index >= this._paramAnnotations.length) {
            return;
        }
        this.getParameterAnnotations(index).add(override);
    }
    
    public void applyParamOverrides(final int index, final Annotations overrides) {
        if (index >= this._paramAnnotations.length) {
            return;
        }
        this.getParameterAnnotations(index).addAll(overrides);
    }
    
    public void applyParamDefault(final int index, final Annotation defaultValue) {
        if (index >= this._paramAnnotations.length) {
            return;
        }
        this.getParameterAnnotations(index).addAsDefault(defaultValue);
    }
    
    public <A extends Annotation> A getParam(final int index, final Class<A> cls) {
        if (index >= this._paramAnnotations.length) {
            return null;
        }
        return this._paramAnnotations[index].get(cls);
    }
    
    public int getArgumentCount() {
        return this._paramTypes.length;
    }
    
    public ResolvedType getArgumentType(final int index) {
        if (index < 0 || index >= this._paramTypes.length) {
            return null;
        }
        return this._paramTypes[index];
    }
}
