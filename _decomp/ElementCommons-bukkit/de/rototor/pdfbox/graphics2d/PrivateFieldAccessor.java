// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;

class PrivateFieldAccessor
{
    private static IAccessableSetter performSetAccessible;
    
    private static void setAccessible(final AccessibleObject object) {
        PrivateFieldAccessor.performSetAccessible.setAccessible(object);
    }
    
    public static <T> T getPrivateField(final Object object, final String property) {
        for (Class<?> cls = object.getClass(); cls != null; cls = cls.getSuperclass()) {
            for (final Field f : cls.getDeclaredFields()) {
                if (f.getName().equals(property)) {
                    setAccessible(f);
                    try {
                        return (T)f.get(object);
                    }
                    catch (final RuntimeException e) {
                        throw e;
                    }
                    catch (final Exception e2) {
                        throw new RuntimeException("Error while accessing field " + property + " of " + cls, e2);
                    }
                }
            }
        }
        throw new NoSuchFieldError(property);
    }
    
    static {
        PrivateFieldAccessor.performSetAccessible = new IAccessableSetter() {
            @Override
            public void setAccessible(final AccessibleObject obj) {
                obj.setAccessible(true);
            }
        };
        try {
            final Method setAccessible = AccessibleObject.class.getDeclaredMethod("setAccessible0", Boolean.TYPE);
            final Field methodModifiers = Method.class.getDeclaredField("modifiers");
            final Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            final Constructor<?> unsafeConstructor = unsafeClass.getDeclaredConstructor((Class<?>[])new Class[0]);
            unsafeConstructor.setAccessible(true);
            final Object unsafe = unsafeConstructor.newInstance(new Object[0]);
            final Method objectFieldOffsetMethod = unsafeClass.getMethod("objectFieldOffset", Field.class);
            final long methodModifiersOffset = (long)objectFieldOffsetMethod.invoke(unsafe, methodModifiers);
            final Method getAndSetInt = unsafeClass.getMethod("getAndSetInt", Object.class, Long.TYPE, Integer.TYPE);
            getAndSetInt.invoke(unsafe, setAccessible, methodModifiersOffset, 1);
            PrivateFieldAccessor.performSetAccessible = new IAccessableSetter() {
                final /* synthetic */ Method val$setAccessible;
                
                @Override
                public void setAccessible(final AccessibleObject obj) {
                    try {
                        this.val$setAccessible.invoke(obj, true);
                    }
                    catch (final Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        }
        catch (final Exception ex) {}
    }
    
    private interface IAccessableSetter
    {
        void setAccessible(final AccessibleObject p0);
    }
}
