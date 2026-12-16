// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawConstructor;
import java.lang.reflect.Type;

public abstract class ResolvedType implements Type
{
    public static final ResolvedType[] NO_TYPES;
    protected static final RawConstructor[] NO_CONSTRUCTORS;
    protected static final RawField[] NO_FIELDS;
    protected static final RawMethod[] NO_METHODS;
    protected final Class<?> _erasedType;
    protected final TypeBindings _typeBindings;
    
    protected ResolvedType(final Class<?> cls, final TypeBindings bindings) {
        this._erasedType = cls;
        this._typeBindings = ((bindings == null) ? TypeBindings.emptyBindings() : bindings);
    }
    
    public abstract boolean canCreateSubtypes();
    
    public final boolean canCreateSubtype(final Class<?> subtype) {
        return this.canCreateSubtypes() && this._erasedType.isAssignableFrom(subtype);
    }
    
    public Class<?> getErasedType() {
        return this._erasedType;
    }
    
    public abstract ResolvedType getParentClass();
    
    public abstract ResolvedType getSelfReferencedType();
    
    public abstract ResolvedType getArrayElementType();
    
    public abstract List<ResolvedType> getImplementedInterfaces();
    
    public List<ResolvedType> getTypeParameters() {
        return this._typeBindings.getTypeParameters();
    }
    
    public TypeBindings getTypeBindings() {
        return this._typeBindings;
    }
    
    public List<ResolvedType> typeParametersFor(final Class<?> erasedSupertype) {
        final ResolvedType type = this.findSupertype(erasedSupertype);
        if (type != null) {
            return type.getTypeParameters();
        }
        return null;
    }
    
    public ResolvedType findSupertype(final Class<?> erasedSupertype) {
        if (erasedSupertype == this._erasedType) {
            return this;
        }
        if (erasedSupertype.isInterface()) {
            for (final ResolvedType it : this.getImplementedInterfaces()) {
                final ResolvedType type = it.findSupertype(erasedSupertype);
                if (type != null) {
                    return type;
                }
            }
        }
        final ResolvedType pc = this.getParentClass();
        if (pc != null) {
            final ResolvedType type2 = pc.findSupertype(erasedSupertype);
            if (type2 != null) {
                return type2;
            }
        }
        return null;
    }
    
    public abstract boolean isInterface();
    
    public final boolean isConcrete() {
        return !this.isAbstract();
    }
    
    public abstract boolean isAbstract();
    
    public abstract boolean isArray();
    
    public abstract boolean isPrimitive();
    
    public final boolean isInstanceOf(final Class<?> type) {
        return type.isAssignableFrom(this._erasedType);
    }
    
    public List<RawConstructor> getConstructors() {
        return Collections.emptyList();
    }
    
    public List<RawField> getMemberFields() {
        return Collections.emptyList();
    }
    
    public List<RawMethod> getMemberMethods() {
        return Collections.emptyList();
    }
    
    public List<RawField> getStaticFields() {
        return Collections.emptyList();
    }
    
    public List<RawMethod> getStaticMethods() {
        return Collections.emptyList();
    }
    
    public String getSignature() {
        final StringBuilder sb = new StringBuilder();
        return this.appendSignature(sb).toString();
    }
    
    public String getErasedSignature() {
        final StringBuilder sb = new StringBuilder();
        return this.appendErasedSignature(sb).toString();
    }
    
    public String getFullDescription() {
        final StringBuilder sb = new StringBuilder();
        return this.appendFullDescription(sb).toString();
    }
    
    public String getBriefDescription() {
        final StringBuilder sb = new StringBuilder();
        return this.appendBriefDescription(sb).toString();
    }
    
    public abstract StringBuilder appendBriefDescription(final StringBuilder p0);
    
    public abstract StringBuilder appendFullDescription(final StringBuilder p0);
    
    public abstract StringBuilder appendSignature(final StringBuilder p0);
    
    public abstract StringBuilder appendErasedSignature(final StringBuilder p0);
    
    @Override
    public String toString() {
        return this.getBriefDescription();
    }
    
    @Override
    public int hashCode() {
        return this._erasedType.getName().hashCode() + this._typeBindings.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        final ResolvedType other = (ResolvedType)o;
        return other._erasedType == this._erasedType && this._typeBindings.equals(other._typeBindings);
    }
    
    protected StringBuilder _appendClassSignature(StringBuilder sb) {
        sb.append('L');
        sb = this._appendClassName(sb);
        final int count = this._typeBindings.size();
        if (count > 0) {
            sb.append('<');
            for (int i = 0; i < count; ++i) {
                sb = this._typeBindings.getBoundType(i).appendErasedSignature(sb);
            }
            sb.append('>');
        }
        sb.append(';');
        return sb;
    }
    
    protected StringBuilder _appendErasedClassSignature(StringBuilder sb) {
        sb.append('L');
        sb = this._appendClassName(sb);
        sb.append(';');
        return sb;
    }
    
    protected StringBuilder _appendClassDescription(StringBuilder sb) {
        sb.append(this._erasedType.getName());
        final int count = this._typeBindings.size();
        if (count > 0) {
            sb.append('<');
            for (int i = 0; i < count; ++i) {
                if (i > 0) {
                    sb.append(',');
                }
                sb = this._typeBindings.getBoundType(i).appendBriefDescription(sb);
            }
            sb.append('>');
        }
        return sb;
    }
    
    protected StringBuilder _appendClassName(final StringBuilder sb) {
        final String name = this._erasedType.getName();
        for (int i = 0, len = name.length(); i < len; ++i) {
            char c = name.charAt(i);
            if (c == '.') {
                c = '/';
            }
            sb.append(c);
        }
        return sb;
    }
    
    protected RawField[] _getFields(final boolean statics) {
        final ArrayList<RawField> fields = new ArrayList<RawField>();
        for (final Field f : this._erasedType.getDeclaredFields()) {
            if (!f.isSynthetic() && Modifier.isStatic(f.getModifiers()) == statics) {
                fields.add(new RawField(this, f));
            }
        }
        if (fields.isEmpty()) {
            return ResolvedType.NO_FIELDS;
        }
        return fields.toArray(new RawField[0]);
    }
    
    protected RawMethod[] _getMethods(final boolean statics) {
        final ArrayList<RawMethod> methods = new ArrayList<RawMethod>();
        for (final Method m : this._erasedType.getDeclaredMethods()) {
            if (!m.isSynthetic() && Modifier.isStatic(m.getModifiers()) == statics) {
                methods.add(new RawMethod(this, m));
            }
        }
        if (methods.isEmpty()) {
            return ResolvedType.NO_METHODS;
        }
        return methods.toArray(new RawMethod[0]);
    }
    
    protected RawConstructor[] _getConstructors() {
        final ArrayList<RawConstructor> ctors = new ArrayList<RawConstructor>();
        for (final Constructor<?> c : this._erasedType.getDeclaredConstructors()) {
            if (!c.isSynthetic()) {
                ctors.add(new RawConstructor(this, c));
            }
        }
        if (ctors.isEmpty()) {
            return ResolvedType.NO_CONSTRUCTORS;
        }
        return ctors.toArray(new RawConstructor[0]);
    }
    
    static {
        NO_TYPES = new ResolvedType[0];
        NO_CONSTRUCTORS = new RawConstructor[0];
        NO_FIELDS = new RawField[0];
        NO_METHODS = new RawMethod[0];
    }
}
