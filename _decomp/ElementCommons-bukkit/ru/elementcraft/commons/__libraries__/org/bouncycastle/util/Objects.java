// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util;

public class Objects
{
    public static boolean areEqual(final Object o, final Object obj) {
        return o == obj || (null != o && null != obj && o.equals(obj));
    }
    
    public static int hashCode(final Object o) {
        return (null == o) ? 0 : o.hashCode();
    }
}
