// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members;

import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.lang.reflect.Field;

public final class ResolvedField extends ResolvedMember<Field> implements Comparable<ResolvedField>
{
    public ResolvedField(final ResolvedType context, final Annotations ann, final Field field, final ResolvedType type) {
        super(context, ann, field, type);
    }
    
    public boolean isTransient() {
        return Modifier.isTransient(this.getModifiers());
    }
    
    public boolean isVolatile() {
        return Modifier.isVolatile(this.getModifiers());
    }
    
    @Override
    public int compareTo(final ResolvedField other) {
        return this.getName().compareTo(other.getName());
    }
}
