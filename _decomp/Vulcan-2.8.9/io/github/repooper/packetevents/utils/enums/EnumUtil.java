// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.enums;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class EnumUtil
{
    private static int Vulcan_z;
    private static final long a;
    
    public static Enum Vulcan_V(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = EnumUtil.a ^ longValue;
        final int vulcan_a = Vulcan_a();
        final Enum[] array2 = clazz.getEnumConstants();
        final int n2 = vulcan_a;
        final int length = array2.length;
        int i = 0;
    Label_0054:
        while (i < length) {
            int n4 = 0;
            while (true) {
                final Enum enum1 = array2[i];
                while (true) {
                    int n3 = 0;
                    Label_0108: {
                        Label_0105: {
                            try {
                                n3 = n2;
                                if (n < 0L) {
                                    break Label_0108;
                                }
                                if (n4 != 0) {
                                    break Label_0108;
                                }
                                final Enum enum2 = enum1;
                                final String s2 = enum2.name();
                                final String s3 = s;
                                final boolean b = s2.equals(s3);
                                if (b) {
                                    return enum1;
                                }
                                break Label_0105;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                final Enum enum2 = enum1;
                                final String s2 = enum2.name();
                                final String s3 = s;
                                final boolean b = s2.equals(s3);
                                if (b) {
                                    return enum1;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        ++i;
                    }
                    if (n3 == 0) {
                        continue Label_0054;
                    }
                    int vulcan_U = AbstractCheck.Vulcan_U();
                    final int n5;
                    n4 = (n5 = ++vulcan_U);
                    if (n >= 0L) {
                        break;
                    }
                    continue;
                }
            }
            AbstractCheck.Vulcan_y(n4);
            break;
        }
        return null;
    }
    
    public static Enum Vulcan_d(final Object[] array) {
        return ((Enum[])((Class)array[0]).getEnumConstants())[(int)array[1]];
    }
    
    public static void Vulcan_G(final int vulcan_z) {
        EnumUtil.Vulcan_z = vulcan_z;
    }
    
    public static int Vulcan_K() {
        return EnumUtil.Vulcan_z;
    }
    
    public static int Vulcan_a() {
        final int vulcan_K = Vulcan_K();
        try {
            if (vulcan_K == 0) {
                return 84;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-4296621719723633641L, 6794952230665228182L, MethodHandles.lookup().lookupClass()).a(119772424142563L);
        if (Vulcan_K() == 0) {
            Vulcan_G(61);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
