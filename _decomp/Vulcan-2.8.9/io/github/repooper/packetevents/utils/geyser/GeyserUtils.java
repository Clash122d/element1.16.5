// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.geyser;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import java.util.UUID;
import java.lang.reflect.Method;

public class GeyserUtils
{
    private static Class GEYSER_CLASS;
    private static Class GEYSER_API_CLASS;
    private static Method GEYSER_API_METHOD;
    private static Method CONNECTION_BY_UUID_METHOD;
    private static int[] Vulcan_o;
    private static final long a;
    
    public static boolean Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final long n2;
        final long n = n2 = (GeyserUtils.a ^ longValue);
        final long l = n2 ^ 0x4373B3498B17L;
        final long i = n2 ^ 0x11B7E23BA44EL;
        final int[] vulcan_t = Vulcan_t();
        Label_0312: {
            Method connection_BY_UUID_METHOD2 = null;
            Label_0260: {
                Method connection_BY_UUID_METHOD = null;
                Label_0245: {
                    int[] array3 = null;
                    Label_0184: {
                        Method method = null;
                        Label_0160: {
                            Class geyser_API_CLASS2 = null;
                            Label_0136: {
                                Class geyser_API_CLASS = null;
                                Label_0121: {
                                    int[] array2 = null;
                                    Label_0118: {
                                        Class clazz2 = null;
                                        Label_0091: {
                                            Label_0064: {
                                                Class clazz;
                                                try {
                                                    clazz = (clazz2 = (geyser_API_CLASS = (geyser_API_CLASS2 = GeyserUtils.GEYSER_CLASS)));
                                                    if (vulcan_t != null) {
                                                        break Label_0091;
                                                    }
                                                    if (clazz == null) {
                                                        break Label_0064;
                                                    }
                                                    break Label_0064;
                                                }
                                                catch (final IllegalAccessException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (clazz == null) {
                                                        GeyserUtils.GEYSER_CLASS = Reflection.Vulcan_K(new Object[] { "org.geysermc.api.Geyser" });
                                                    }
                                                }
                                                catch (final IllegalAccessException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            geyser_API_CLASS = (clazz2 = (geyser_API_CLASS2 = GeyserUtils.GEYSER_CLASS));
                                            try {
                                                array2 = vulcan_t;
                                                if (n < 0L) {
                                                    break Label_0121;
                                                }
                                                if (array2 != null) {
                                                    break Label_0121;
                                                }
                                                if (clazz2 == null) {
                                                    return false;
                                                }
                                                break Label_0118;
                                            }
                                            catch (final IllegalAccessException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (clazz2 == null) {
                                                return false;
                                            }
                                        }
                                        catch (final IllegalAccessException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    geyser_API_CLASS2 = (geyser_API_CLASS = GeyserUtils.GEYSER_API_CLASS);
                                    try {
                                        if (array2 != null) {
                                            break Label_0136;
                                        }
                                        if (geyser_API_CLASS == null) {
                                            break Label_0136;
                                        }
                                        break Label_0160;
                                    }
                                    catch (final IllegalAccessException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (geyser_API_CLASS != null) {
                                        break Label_0160;
                                    }
                                    geyser_API_CLASS2 = Reflection.Vulcan_K(new Object[] { "org.geysermc.api.GeyserApiBase" });
                                }
                                catch (final IllegalAccessException ex6) {
                                    throw a(ex6);
                                }
                            }
                            GeyserUtils.GEYSER_API_CLASS = geyser_API_CLASS2;
                            try {
                                method = (connection_BY_UUID_METHOD = (connection_BY_UUID_METHOD2 = GeyserUtils.GEYSER_API_METHOD));
                                array3 = vulcan_t;
                                if (n < 0L) {
                                    break Label_0245;
                                }
                                if (array3 != null) {
                                    break Label_0245;
                                }
                                if (method == null) {
                                    break Label_0184;
                                }
                                break Label_0184;
                            }
                            catch (final IllegalAccessException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            if (method == null) {
                                GeyserUtils.GEYSER_API_METHOD = Reflection.Vulcan_j(new Object[] { GeyserUtils.GEYSER_CLASS, l, "api", null, new Class[0] });
                            }
                        }
                        catch (final IllegalAccessException ex8) {
                            throw a(ex8);
                        }
                    }
                    connection_BY_UUID_METHOD2 = (connection_BY_UUID_METHOD = GeyserUtils.CONNECTION_BY_UUID_METHOD);
                    try {
                        if (array3 != null) {
                            break Label_0260;
                        }
                        if (connection_BY_UUID_METHOD == null) {
                            break Label_0260;
                        }
                        break Label_0312;
                    }
                    catch (final IllegalAccessException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (connection_BY_UUID_METHOD != null) {
                        break Label_0312;
                    }
                    connection_BY_UUID_METHOD2 = Reflection.Vulcan_N(new Object[] { GeyserUtils.GEYSER_API_CLASS, "connectionByUuid", 0, i });
                }
                catch (final IllegalAccessException ex10) {
                    throw a(ex10);
                }
            }
            GeyserUtils.CONNECTION_BY_UUID_METHOD = connection_BY_UUID_METHOD2;
        }
        Object invoke = null;
        try {
            invoke = GeyserUtils.GEYSER_API_METHOD.invoke(null, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex11) {
            ((Throwable)ex11).printStackTrace();
        }
        Object o = null;
        try {
            Label_0383: {
                Object invoke2 = null;
                Label_0358: {
                    Object o2;
                    try {
                        o2 = (invoke2 = invoke);
                        if (vulcan_t != null) {
                            break Label_0358;
                        }
                        if (o2 != null) {
                            break Label_0358;
                        }
                        break Label_0383;
                    }
                    catch (final IllegalAccessException ex12) {
                        throw a(ex12);
                    }
                    try {
                        if (o2 == null) {
                            break Label_0383;
                        }
                        invoke2 = GeyserUtils.CONNECTION_BY_UUID_METHOD.invoke(invoke, uuid);
                    }
                    catch (final IllegalAccessException ex13) {
                        throw a(ex13);
                    }
                }
                o = invoke2;
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex14) {
            ((Throwable)ex14).printStackTrace();
        }
        boolean b = false;
        Label_0407: {
            try {
                if (o != null) {
                    b = true;
                    break Label_0407;
                }
            }
            catch (final IllegalAccessException ex15) {
                throw a(ex15);
            }
            b = false;
        }
        if (vulcan_t != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return b;
    }
    
    public static void Vulcan_L(final int[] vulcan_o) {
        GeyserUtils.Vulcan_o = vulcan_o;
    }
    
    public static int[] Vulcan_t() {
        return GeyserUtils.Vulcan_o;
    }
    
    static {
        a = Vulcan_a.a(-7939431701996581332L, -3888523489155353034L, MethodHandles.lookup().lookupClass()).a(113859684089L);
        if (Vulcan_t() != null) {
            Vulcan_L(new int[3]);
        }
    }
    
    private static IllegalAccessException a(final IllegalAccessException ex) {
        return ex;
    }
}
