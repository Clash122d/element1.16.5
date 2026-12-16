// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;

public final class InlineDirtyCheckerEqualsHelper
{
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final Object a, final Object b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && Objects.deepEquals(a, b);
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final boolean a, final boolean b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final byte a, final byte b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final short a, final short b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final char a, final char b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final int a, final int b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final long a, final long b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final float a, final float b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
    
    public static boolean areEquals(final PersistentAttributeInterceptable persistentAttributeInterceptable, final String fieldName, final double a, final double b) {
        final PersistentAttributeInterceptor persistentAttributeInterceptor = persistentAttributeInterceptable.$$_hibernate_getInterceptor();
        return (persistentAttributeInterceptor == null || persistentAttributeInterceptor.isAttributeLoaded(fieldName)) && a == b;
    }
}
