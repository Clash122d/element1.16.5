// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.Type;

public final class IdentityTypeEnvironment implements TypeEnvironment
{
    public static final TypeEnvironment INSTANCE;
    
    private IdentityTypeEnvironment() {
    }
    
    @Override
    public Type bind(final Type type) {
        return type;
    }
    
    @Override
    public String toString() {
        return "{}";
    }
    
    static {
        INSTANCE = new IdentityTypeEnvironment();
    }
}
