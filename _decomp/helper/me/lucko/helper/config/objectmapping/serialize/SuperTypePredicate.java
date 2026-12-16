// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import com.google.common.reflect.TypeToken;
import java.util.function.Predicate;

final class SuperTypePredicate implements Predicate<TypeToken<?>>
{
    private static final MethodHandle SUPERTYPE_TEST;
    private final TypeToken<?> type;
    
    SuperTypePredicate(final TypeToken<?> type) {
        this.type = type;
    }
    
    @Override
    public boolean test(final TypeToken<?> t) {
        try {
            return SuperTypePredicate.SUPERTYPE_TEST.invokeExact((TypeToken)this.type, (TypeToken)t);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    static {
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        final MethodType type = MethodType.methodType(Boolean.TYPE, TypeToken.class);
        MethodHandle supertypeTest;
        try {
            try {
                supertypeTest = lookup.findVirtual(TypeToken.class, "isSupertypeOf", type);
            }
            catch (final NoSuchMethodException e1) {
                try {
                    supertypeTest = lookup.findVirtual(TypeToken.class, "isAssignableFrom", type);
                }
                catch (final NoSuchMethodException e2) {
                    throw new RuntimeException("Unable to get TypeToken#isSupertypeOf or TypeToken#isAssignableFrom method");
                }
            }
        }
        catch (final IllegalAccessException e3) {
            throw new ExceptionInInitializerError("Could not access isSupertypeOf/isAssignableFrom method in TypeToken");
        }
        SUPERTYPE_TEST = supertypeTest;
    }
}
