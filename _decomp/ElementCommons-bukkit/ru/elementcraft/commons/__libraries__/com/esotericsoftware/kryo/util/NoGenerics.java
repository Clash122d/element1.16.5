// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.lang.reflect.TypeVariable;

public final class NoGenerics implements Generics
{
    public static final Generics INSTANCE;
    
    private NoGenerics() {
    }
    
    @Override
    public GenericsHierarchy buildHierarchy(final Class type) {
        return GenericsHierarchy.EMPTY;
    }
    
    @Override
    public void pushGenericType(final GenericType fieldType) {
    }
    
    @Override
    public void popGenericType() {
    }
    
    @Override
    public GenericType[] nextGenericTypes() {
        return null;
    }
    
    @Override
    public Class nextGenericClass() {
        return null;
    }
    
    @Override
    public int pushTypeVariables(final GenericsHierarchy hierarchy, final GenericType[] args) {
        return 0;
    }
    
    @Override
    public void popTypeVariables(final int count) {
    }
    
    @Override
    public Class resolveTypeVariable(final TypeVariable typeVariable) {
        return null;
    }
    
    @Override
    public int getGenericTypesSize() {
        return 0;
    }
    
    static {
        INSTANCE = new NoGenerics();
    }
}
