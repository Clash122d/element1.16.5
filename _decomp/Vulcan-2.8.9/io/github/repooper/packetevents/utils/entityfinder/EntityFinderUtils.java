// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.entityfinder;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import ac.vulcan.anticheat.Vulcan_Qh;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.ConcurrentModificationException;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import me.frep.vulcan.spigot.Vulcan_u;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.lang.reflect.Method;
import io.github.repooper.packetevents.utils.server.ServerVersion;

public final class EntityFinderUtils
{
    public static ServerVersion version;
    private static Class worldServerClass;
    private static Method getEntityByIdMethod;
    private static Method craftWorldGetHandle;
    private static boolean Vulcan_U;
    private static final long a;
    
    public static void Vulcan_B(final Object[] array) {
        final long n = EntityFinderUtils.a ^ (long)array[0];
        final boolean vulcan_d = Vulcan_d();
        EntityFinderUtils.worldServerClass = NMSUtils.Vulcan_o(new Object[] { "WorldServer" });
        final boolean b = vulcan_d;
        Label_0080: {
            Label_0056: {
                Class clazz;
                try {
                    final Class worldServerClass2;
                    final Class worldServerClass;
                    clazz = (worldServerClass = (worldServerClass2 = EntityFinderUtils.worldServerClass));
                    if (!b) {
                        break Label_0080;
                    }
                    if (clazz == null) {
                        break Label_0056;
                    }
                    break Label_0080;
                }
                catch (final NoSuchMethodException ex) {
                    throw a(ex);
                }
                try {
                    if (clazz == null) {
                        EntityFinderUtils.worldServerClass = NMSUtils.Vulcan_R(new Object[] { "server.level.WorldServer" });
                    }
                }
                catch (final NoSuchMethodException ex2) {
                    throw a(ex2);
                }
            }
            try {
                final Class craftWorldClass = NMSUtils.craftWorldClass;
                final String s = "getHandle";
                final Class[] parameterTypes = new Class[0];
                EntityFinderUtils.craftWorldGetHandle = craftWorldClass.getMethod(Vulcan_u.b(s, craftWorldClass, parameterTypes), (Class[])parameterTypes);
                final Class worldServerClass;
                final Class worldServerClass2 = worldServerClass = EntityFinderUtils.worldServerClass;
                final String s2 = "a";
                final Class[] parameterTypes2 = { Integer.TYPE };
                EntityFinderUtils.getEntityByIdMethod = worldServerClass2.getMethod(Vulcan_u.b(s2, worldServerClass, parameterTypes2), (Class[])parameterTypes2);
            }
            catch (final NoSuchMethodException ex3) {
                try {
                    final Class worldServerClass3 = EntityFinderUtils.worldServerClass;
                    final String s3 = "getEntity";
                    final Class[] parameterTypes3 = { Integer.TYPE };
                    EntityFinderUtils.getEntityByIdMethod = worldServerClass3.getMethod(Vulcan_u.b(s3, worldServerClass3, parameterTypes3), (Class[])parameterTypes3);
                }
                catch (final NoSuchMethodException ex4) {
                    ex4.printStackTrace();
                }
            }
        }
    }
    
    @Vulcan_Qh
    public static Entity Vulcan_D(final Object[] array) {
        final long longValue = (long)array[0];
        final World world = (World)array[1];
        final int intValue = (int)array[2];
        final long n = EntityFinderUtils.a ^ longValue;
        final long n2 = n ^ 0x555448AAA0CAL;
        final boolean vulcan_d = Vulcan_d();
        final Entity vulcan_c = Vulcan_c(new Object[] { n2, world, intValue });
        final int n3 = vulcan_d ? 1 : 0;
        Label_0104: {
            Entity entity;
            try {
                entity = vulcan_c;
                if (n3 == 0) {
                    return entity;
                }
                if (entity == null) {
                    break Label_0104;
                }
            }
            catch (final ConcurrentModificationException ex) {
                throw a(ex);
            }
            return entity;
        }
        Iterator iterator = Bukkit.getWorlds().iterator();
        Object o;
        World world2;
        Entity vulcan_c2;
        Object next = null;
        Entity entity2 = null;
        int n4;
        Iterator iterator2;
        int n5;
        Iterator iterator3;
        int i;
        int j;
        Entity entity3;
        Entity entity4;
        Label_0231:Label_0238_Outer:
        while (true) {
        Label_0238:
            while (true) {
                Label_0248: {
                Label_0131_Outer:
                    while (true) {
                        while (true) {
                            Label_0215: {
                                if (!iterator.hasNext()) {
                                    break Label_0215;
                                }
                                o = iterator.next();
                                world2 = (World)o;
                                vulcan_c2 = Vulcan_c(new Object[] { n2, world2, intValue });
                                Label_0207: {
                                    Label_0210: {
                                        Label_0197: {
                                            try {
                                                if (n <= 0L) {
                                                    break Label_0238;
                                                }
                                                entity2 = (Entity)(next = vulcan_c2);
                                                if (n3 == 0) {
                                                    break Label_0248;
                                                }
                                                n4 = n3;
                                                if (n4 != 0) {
                                                    break Label_0197;
                                                }
                                                break;
                                            }
                                            catch (final ConcurrentModificationException ex2) {
                                                throw a(ex2);
                                            }
                                            try {
                                                n4 = n3;
                                                if (n4 == 0) {
                                                    break;
                                                }
                                                if (entity2 == null) {
                                                    break Label_0210;
                                                }
                                            }
                                            catch (final ConcurrentModificationException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        break Label_0207;
                                    }
                                    if (n3 == 0) {
                                        break Label_0215;
                                    }
                                    continue Label_0131_Outer;
                                }
                                break;
                            }
                            iterator2 = (Iterator)(o = Bukkit.getWorlds().iterator());
                            if (n > 0L) {
                                iterator = iterator2;
                                break Label_0231;
                            }
                            continue Label_0238_Outer;
                        }
                    }
                    return entity2;
                    iterator.hasNext();
                    if (n5 == 0) {
                        return null;
                    }
                    next = iterator.next();
                }
                world2 = (World)next;
                try {
                    iterator3 = world2.getEntities().iterator();
                Label_0341:
                    do {
                        j = (iterator3.hasNext() ? 1 : 0);
                        while (j != 0) {
                            entity3 = (Entity)iterator3.next();
                            try {
                                entity4 = entity3;
                                if (n3 == 0) {
                                    return entity4;
                                }
                                n5 = (j = (i = entity4.getEntityId()));
                                if (n3 == 0) {
                                    continue Label_0238;
                                }
                                if (n <= 0L) {
                                    continue Label_0238_Outer;
                                }
                            }
                            catch (final ConcurrentModificationException ex4) {
                                throw a(ex4);
                            }
                            Label_0339: {
                                try {
                                    if (n < 0L) {
                                        continue Label_0341;
                                    }
                                    if (n5 != intValue) {
                                        break Label_0339;
                                    }
                                }
                                catch (final ConcurrentModificationException ex5) {
                                    throw a(ex5);
                                }
                                return entity4;
                            }
                            i = n3;
                            continue Label_0341;
                        }
                        break;
                    } while (i != 0);
                    if (n < 0L) {
                        return null;
                    }
                }
                catch (final ConcurrentModificationException ex6) {
                    return null;
                }
                break;
            }
            if (n3 != 0) {
                continue Label_0231;
            }
            break;
        }
        return null;
    }
    
    public static Entity Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final World obj = (World)array[1];
        final int intValue = (int)array[2];
        final long n = EntityFinderUtils.a ^ longValue;
        final int vulcan_d = Vulcan_d() ? 1 : 0;
        try {
            if (obj == null) {
                return null;
            }
        }
        catch (final IllegalAccessException ex) {
            throw a(ex);
        }
        Object o = null;
        Label_0092: {
            Label_0070: {
                Class clazz;
                try {
                    clazz = (Class)(o = NMSUtils.craftWorldClass);
                    if (vulcan_d == 0) {
                        break Label_0092;
                    }
                    if (clazz == null) {
                        break Label_0070;
                    }
                    break Label_0070;
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
                try {
                    if (clazz == null) {
                        throw new IllegalStateException("PacketEvents failed to locate the CraftWorld class.");
                    }
                }
                catch (final IllegalAccessException ex3) {
                    throw a(ex3);
                }
            }
            o = NMSUtils.craftWorldClass.cast(obj);
        }
        final Object obj2 = o;
        try {
            final Object invoke = EntityFinderUtils.getEntityByIdMethod.invoke(EntityFinderUtils.craftWorldGetHandle.invoke(obj2, new Object[0]), intValue);
            Object o2 = null;
            int n2 = 0;
            Label_0154: {
                try {
                    o2 = invoke;
                    n2 = vulcan_d;
                    if (n <= 0L) {
                        break Label_0154;
                    }
                    if (n2 == 0) {
                        break Label_0154;
                    }
                    if (o2 != null) {
                        break Label_0154;
                    }
                }
                catch (final IllegalAccessException ex4) {
                    throw a(ex4);
                }
                return null;
            }
            final Object[] array2 = new Object[n2];
            array2[0] = o2;
            return NMSUtils.Vulcan_R(array2);
        }
        catch (final IllegalAccessException | InvocationTargetException ex5) {
            ((Throwable)ex5).printStackTrace();
            return null;
        }
    }
    
    public static void Vulcan_T(final boolean vulcan_U) {
        EntityFinderUtils.Vulcan_U = vulcan_U;
    }
    
    public static boolean Vulcan_d() {
        return EntityFinderUtils.Vulcan_U;
    }
    
    public static boolean Vulcan_D() {
        final boolean vulcan_d = Vulcan_d();
        try {
            if (!vulcan_d) {
                return true;
            }
        }
        catch (final ConcurrentModificationException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(8986085823871897697L, 2023167655164822344L, MethodHandles.lookup().lookupClass()).a(96226085505436L);
        if (!Vulcan_d()) {
            Vulcan_T(true);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
