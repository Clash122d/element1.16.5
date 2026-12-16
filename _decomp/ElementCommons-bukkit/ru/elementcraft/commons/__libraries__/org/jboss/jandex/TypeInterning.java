// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

class TypeInterning
{
    static boolean arrayEquals(final Type[] a, final Type[] b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; ++i) {
            if (!a[i].internEquals(b[i])) {
                return false;
            }
        }
        return true;
    }
    
    static int arrayHashCode(final Type[] array) {
        if (array == null) {
            return 0;
        }
        int result = 1;
        for (int i = 0; i < array.length; ++i) {
            final Type item = array[i];
            result = 31 * result + ((item == null) ? 0 : item.internHashCode());
        }
        return result;
    }
}
