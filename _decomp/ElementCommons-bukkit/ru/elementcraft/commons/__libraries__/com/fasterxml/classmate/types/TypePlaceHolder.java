// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types;

import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.TypeBindings;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;

public class TypePlaceHolder extends ResolvedType
{
    protected final int _ordinal;
    protected ResolvedType _actualType;
    
    public TypePlaceHolder(final int ordinal) {
        super(Object.class, TypeBindings.emptyBindings());
        this._ordinal = ordinal;
    }
    
    @Override
    public boolean canCreateSubtypes() {
        return false;
    }
    
    public ResolvedType actualType() {
        return this._actualType;
    }
    
    public void actualType(final ResolvedType t) {
        this._actualType = t;
    }
    
    @Override
    public ResolvedType getParentClass() {
        return null;
    }
    
    @Override
    public ResolvedType getSelfReferencedType() {
        return null;
    }
    
    @Override
    public List<ResolvedType> getImplementedInterfaces() {
        return Collections.emptyList();
    }
    
    @Override
    public ResolvedType getArrayElementType() {
        return null;
    }
    
    @Override
    public boolean isInterface() {
        return false;
    }
    
    @Override
    public boolean isAbstract() {
        return true;
    }
    
    @Override
    public boolean isArray() {
        return false;
    }
    
    @Override
    public boolean isPrimitive() {
        return false;
    }
    
    @Override
    public StringBuilder appendSignature(final StringBuilder sb) {
        return this._appendClassSignature(sb);
    }
    
    @Override
    public StringBuilder appendErasedSignature(final StringBuilder sb) {
        return this._appendErasedClassSignature(sb);
    }
    
    @Override
    public StringBuilder appendBriefDescription(final StringBuilder sb) {
        sb.append('<').append(this._ordinal).append('>');
        return sb;
    }
    
    @Override
    public StringBuilder appendFullDescription(final StringBuilder sb) {
        return this.appendBriefDescription(sb);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this;
    }
}
