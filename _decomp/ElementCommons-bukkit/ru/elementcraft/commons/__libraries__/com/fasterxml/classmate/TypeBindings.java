// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.util.Collections;
import java.util.Arrays;
import java.lang.reflect.TypeVariable;
import java.util.List;

public final class TypeBindings
{
    private static final String[] NO_STRINGS;
    private static final ResolvedType[] NO_TYPES;
    private static final TypeBindings EMPTY;
    private final String[] _names;
    private final ResolvedType[] _types;
    private final String[] _unboundVariables;
    private final int _hashCode;
    
    private TypeBindings(final String[] names, final ResolvedType[] types, final String[] uvars) {
        this._names = ((names == null) ? TypeBindings.NO_STRINGS : names);
        this._types = ((types == null) ? TypeBindings.NO_TYPES : types);
        if (this._names.length != this._types.length) {
            throw new IllegalArgumentException("Mismatching names (" + this._names.length + "), types (" + this._types.length + ")");
        }
        int h = 1;
        for (int i = 0, len = this._types.length; i < len; ++i) {
            h += this._types[i].hashCode();
        }
        this._unboundVariables = uvars;
        this._hashCode = h;
    }
    
    public static TypeBindings emptyBindings() {
        return TypeBindings.EMPTY;
    }
    
    public static TypeBindings create(final Class<?> erasedType, final List<ResolvedType> typeList) {
        final ResolvedType[] types = (typeList == null || typeList.isEmpty()) ? TypeBindings.NO_TYPES : typeList.toArray(new ResolvedType[0]);
        return create(erasedType, types);
    }
    
    public static TypeBindings create(final Class<?> erasedType, ResolvedType[] types) {
        if (types == null) {
            types = TypeBindings.NO_TYPES;
        }
        final TypeVariable<?>[] vars = erasedType.getTypeParameters();
        String[] names;
        if (vars == null || vars.length == 0) {
            names = TypeBindings.NO_STRINGS;
        }
        else {
            final int len = vars.length;
            names = new String[len];
            for (int i = 0; i < len; ++i) {
                names[i] = vars[i].getName();
            }
        }
        if (names.length != types.length) {
            throw new IllegalArgumentException("Can not create TypeBinding for class " + erasedType.getName() + " with " + types.length + " type parameter" + ((types.length == 1) ? "" : "s") + ": class expects " + names.length);
        }
        return new TypeBindings(names, types, null);
    }
    
    public TypeBindings withUnboundVariable(final String name) {
        final int len = (this._unboundVariables == null) ? 0 : this._unboundVariables.length;
        final String[] names = (len == 0) ? new String[1] : Arrays.copyOf(this._unboundVariables, len + 1);
        names[len] = name;
        return new TypeBindings(this._names, this._types, names);
    }
    
    public ResolvedType findBoundType(final String name) {
        for (int i = 0, len = this._names.length; i < len; ++i) {
            if (name.equals(this._names[i])) {
                return this._types[i];
            }
        }
        return null;
    }
    
    public boolean isEmpty() {
        return this._types.length == 0;
    }
    
    public int size() {
        return this._types.length;
    }
    
    public String getBoundName(final int index) {
        if (index < 0 || index >= this._names.length) {
            return null;
        }
        return this._names[index];
    }
    
    public ResolvedType getBoundType(final int index) {
        if (index < 0 || index >= this._types.length) {
            return null;
        }
        return this._types[index];
    }
    
    public List<ResolvedType> getTypeParameters() {
        if (this._types.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(this._types);
    }
    
    public boolean hasUnbound(final String name) {
        if (this._unboundVariables != null) {
            int i = this._unboundVariables.length;
            while (--i >= 0) {
                if (name.equals(this._unboundVariables[i])) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        if (this._types.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('<');
        for (int i = 0, len = this._types.length; i < len; ++i) {
            if (i > 0) {
                sb.append(',');
            }
            sb = this._types[i].appendBriefDescription(sb);
        }
        sb.append('>');
        return sb.toString();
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
        final TypeBindings other = (TypeBindings)o;
        final int len = this._types.length;
        if (len != other.size()) {
            return false;
        }
        final ResolvedType[] otherTypes = other._types;
        for (int i = 0; i < len; ++i) {
            if (!otherTypes[i].equals(this._types[i])) {
                return false;
            }
        }
        return true;
    }
    
    protected ResolvedType[] typeParameterArray() {
        return this._types;
    }
    
    static {
        NO_STRINGS = new String[0];
        NO_TYPES = new ResolvedType[0];
        EMPTY = new TypeBindings(TypeBindings.NO_STRINGS, TypeBindings.NO_TYPES, null);
    }
}
