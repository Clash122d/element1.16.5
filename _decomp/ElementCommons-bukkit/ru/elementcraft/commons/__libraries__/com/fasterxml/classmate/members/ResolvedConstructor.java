// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Constructor;

public final class ResolvedConstructor extends ResolvedParameterizedMember<Constructor<?>>
{
    public ResolvedConstructor(final ResolvedType context, final Annotations ann, final Constructor<?> constructor, final ResolvedType[] argumentTypes) {
        super(context, ann, constructor, null, argumentTypes);
    }
}
