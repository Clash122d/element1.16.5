// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Method;

public final class ResolvedMethod extends ResolvedParameterizedMember<Method> implements Comparable<ResolvedMethod>
{
    public ResolvedMethod(final ResolvedType context, final Annotations ann, final Method method, final ResolvedType returnType, final ResolvedType[] argumentTypes) {
        super(context, ann, method, returnType, argumentTypes);
    }
    
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }
    
    public boolean isStrict() {
        return Modifier.isStrict(this.getModifiers());
    }
    
    public boolean isNative() {
        return Modifier.isNative(this.getModifiers());
    }
    
    public boolean isSynchronized() {
        return Modifier.isSynchronized(this.getModifiers());
    }
    
    public ResolvedType getReturnType() {
        return this.getType();
    }
    
    @Override
    public int compareTo(final ResolvedMethod other) {
        int diff = this.getName().compareTo(other.getName());
        if (diff == 0) {
            diff = this.getArgumentCount() - other.getArgumentCount();
        }
        return diff;
    }
}
