// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.reflect.Modifier;
import me.frep.vulcan.spigot.Vulcan_u;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Method;

public class Vulcan_N
{
    private static String[] Vulcan_k;
    private static final long a;
    private static final String[] b;
    
    public static Object Vulcan_K(final Object[] array) {
        return Vulcan_Y(new Object[] { new Long(Vulcan_N.a ^ (long)array[1] ^ 0x36C948B37A20L), array[0], array[2], { array[3] } });
    }
    
    public static Object Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final String s = (String)array[2];
        Object[] vulcan_m = (Object[])array[3];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x2116EF6584F5L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array2 = null;
        Label_0077: {
            try {
                array2 = vulcan_m;
                if (vulcan_B == null) {
                    break Label_0077;
                }
                if (array2 != null) {
                    break Label_0077;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            vulcan_m = Vulcan_B.Vulcan_m;
        }
        final int length = array2.length;
        final Class[] array3 = new Class[length];
        int i = 0;
    Label_0092:
        while (i < length) {
            try {
                do {
                    if (n >= 0L) {
                        final Object vulcan_f;
                        final Class[] array4 = (Class[])(vulcan_f = array3);
                        if (vulcan_B == null) {
                            return vulcan_f;
                        }
                        array4[i] = vulcan_m[i].getClass();
                        ++i;
                    }
                    if (vulcan_B == null) {
                        continue;
                    }
                    continue Label_0092;
                } while (n <= 0L);
            }
            catch (final NoSuchMethodException ex2) {
                throw a(ex2);
            }
            break;
        }
        return Vulcan_f(new Object[] { o, s, new Long(value), vulcan_m, array3 });
    }
    
    public static Object Vulcan_f(final Object[] array) {
        final Object o = array[0];
        final String str = (String)array[1];
        final long longValue = (long)array[2];
        Object[] vulcan_m = (Object[])array[3];
        Class[] vulcan_z = (Class[])array[4];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x543CDF529C87L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array3 = null;
        Label_0157: {
            Object o3 = null;
            Label_0114: {
                Label_0113: {
                    Label_0087: {
                        Label_0085: {
                            try {
                                final Object[] array2;
                                final Object o2 = array2 = (Object[])(o3 = (array3 = vulcan_z));
                                if (vulcan_B == null) {
                                    break Label_0087;
                                }
                                if (o2 != null) {
                                    break Label_0085;
                                }
                            }
                            catch (final NoSuchMethodException ex) {
                                throw a(ex);
                            }
                            vulcan_z = Vulcan_B.Vulcan_z;
                        }
                        Object[] array2;
                        o3 = (array2 = (array3 = vulcan_m));
                        try {
                            if (n < 0L) {
                                break Label_0157;
                            }
                            if (vulcan_B == null) {
                                break Label_0114;
                            }
                            if (array2 != null) {
                                break Label_0113;
                            }
                        }
                        catch (final NoSuchMethodException ex2) {
                            throw a(ex2);
                        }
                    }
                    vulcan_m = Vulcan_B.Vulcan_m;
                }
                o3 = o;
            }
            final Class<?> class1 = o3.getClass();
            final String s = str;
            final Class[] array4 = vulcan_z;
            final Object[] array5 = array3 = new Object[] { null, null, null, new Long(value) };
            array5[2] = array4;
            array5[1] = s;
            array5[0] = class1;
        }
        final Method vulcan_l = Vulcan_l(array3);
        Label_0179: {
            Method method;
            try {
                final Object invoke;
                method = (Method)(invoke = vulcan_l);
                if (vulcan_B == null) {
                    return invoke;
                }
                if (method == null) {
                    break Label_0179;
                }
                return vulcan_l.invoke(o, vulcan_m);
            }
            catch (final NoSuchMethodException ex3) {
                throw a(ex3);
            }
            try {
                if (method == null) {
                    throw new NoSuchMethodException(Vulcan_N.b[2] + str + Vulcan_N.b[0] + o.getClass().getName());
                }
            }
            catch (final NoSuchMethodException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_l.invoke(o, vulcan_m);
    }
    
    public static Object Vulcan_I(final Object[] array) {
        return Vulcan_R(new Object[] { array[1], array[2], new Long(Vulcan_N.a ^ (long)array[0] ^ 0x45854BAD33D4L), { array[3] } });
    }
    
    public static Object Vulcan_R(final Object[] array) {
        final Object o = array[0];
        final String s = (String)array[1];
        final long longValue = (long)array[2];
        Object[] vulcan_m = (Object[])array[3];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x3E3AC08594C8L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array2 = null;
        Label_0077: {
            try {
                array2 = vulcan_m;
                if (vulcan_B == null) {
                    break Label_0077;
                }
                if (array2 != null) {
                    break Label_0077;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            vulcan_m = Vulcan_B.Vulcan_m;
        }
        final int length = array2.length;
        final Class[] array3 = new Class[length];
        int i = 0;
    Label_0091:
        while (i < length) {
            try {
                do {
                    if (n >= 0L) {
                        final Object vulcan_W;
                        final Class[] array4 = (Class[])(vulcan_W = array3);
                        if (vulcan_B == null) {
                            return vulcan_W;
                        }
                        array4[i] = vulcan_m[i].getClass();
                        ++i;
                    }
                    if (vulcan_B == null) {
                        continue;
                    }
                    continue Label_0091;
                } while (n <= 0L);
            }
            catch (final NoSuchMethodException ex2) {
                throw a(ex2);
            }
            break;
        }
        return Vulcan_W(new Object[] { o, s, new Long(value), vulcan_m, array3 });
    }
    
    public static Object Vulcan_W(final Object[] array) {
        final Object o = array[0];
        final String str = (String)array[1];
        final long longValue = (long)array[2];
        Object[] array2 = (Object[])array[3];
        Class[] vulcan_z = (Class[])array[4];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x7B2BED03CAD9L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array4 = null;
        Label_0157: {
            Object o3 = null;
            Label_0115: {
                Label_0113: {
                    Label_0085: {
                        Object[] array3 = null;
                        Label_0083: {
                            try {
                                array3 = array2;
                                if (vulcan_B == null) {
                                    break Label_0083;
                                }
                                if (array3 != null) {
                                    break Label_0085;
                                }
                            }
                            catch (final NoSuchMethodException ex) {
                                throw a(ex);
                            }
                            final Object[] vulcan_m = Vulcan_B.Vulcan_m;
                        }
                        array2 = array3;
                        try {
                            final Object o2 = o3 = (array4 = vulcan_z);
                            if (n <= 0L) {
                                break Label_0157;
                            }
                            if (vulcan_B == null) {
                                break Label_0115;
                            }
                            if (o2 != null) {
                                break Label_0113;
                            }
                        }
                        catch (final NoSuchMethodException ex2) {
                            throw a(ex2);
                        }
                    }
                    vulcan_z = Vulcan_B.Vulcan_z;
                }
                o3 = o;
            }
            final Class<?> class1 = o3.getClass();
            final String s = str;
            final Class[] array5 = vulcan_z;
            final Object[] array6 = array4 = new Object[] { null, null, null, new Long(value) };
            array6[2] = array5;
            array6[1] = s;
            array6[0] = class1;
        }
        final Method vulcan_j = Vulcan_j(array4);
        Label_0179: {
            Method method;
            try {
                final Object invoke;
                method = (Method)(invoke = vulcan_j);
                if (vulcan_B == null) {
                    return invoke;
                }
                if (method == null) {
                    break Label_0179;
                }
                return vulcan_j.invoke(o, array2);
            }
            catch (final NoSuchMethodException ex3) {
                throw a(ex3);
            }
            try {
                if (method == null) {
                    throw new NoSuchMethodException(Vulcan_N.b[2] + str + Vulcan_N.b[3] + o.getClass().getName());
                }
            }
            catch (final NoSuchMethodException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_j.invoke(o, array2);
    }
    
    public static Object Vulcan_x(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String str = (String)array[1];
        Object[] array2 = (Object[])array[2];
        final long longValue = (long)array[3];
        Class[] array3 = (Class[])array[4];
        final long value = Vulcan_N.a ^ longValue ^ 0x7D5F995E1F6DL;
        final String[] vulcan_B = Vulcan_B();
        Label_0105: {
            Class[] array5 = null;
            Label_0104: {
                Label_0085: {
                    Object[] array4 = null;
                    Label_0084: {
                        try {
                            array4 = array2;
                            if (vulcan_B == null) {
                                break Label_0084;
                            }
                            if (array4 != null) {
                                break Label_0085;
                            }
                        }
                        catch (final NoSuchMethodException ex) {
                            throw a(ex);
                        }
                        final Object[] vulcan_m = Vulcan_B.Vulcan_m;
                    }
                    array2 = array4;
                    try {
                        array5 = array3;
                        if (vulcan_B == null) {
                            break Label_0104;
                        }
                        if (array5 != null) {
                            break Label_0105;
                        }
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                final Class[] vulcan_z = Vulcan_B.Vulcan_z;
            }
            array3 = array5;
        }
        final Method vulcan_j = Vulcan_j(new Object[] { clazz, str, array3, new Long(value) });
        Label_0167: {
            Method method;
            try {
                final Object invoke;
                method = (Method)(invoke = vulcan_j);
                if (vulcan_B == null) {
                    return invoke;
                }
                if (method == null) {
                    break Label_0167;
                }
                return vulcan_j.invoke(null, array2);
            }
            catch (final NoSuchMethodException ex3) {
                throw a(ex3);
            }
            try {
                if (method == null) {
                    throw new NoSuchMethodException(Vulcan_N.b[2] + str + Vulcan_N.b[4] + clazz.getName());
                }
            }
            catch (final NoSuchMethodException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_j.invoke(null, array2);
    }
    
    public static Object Vulcan_D(final Object[] array) {
        return Vulcan_H(new Object[] { array[0], array[2], new Long(Vulcan_N.a ^ (long)array[1] ^ 0x7FA518B4CAC1L), { array[3] } });
    }
    
    public static Object Vulcan_H(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String s = (String)array[1];
        final long longValue = (long)array[2];
        Object[] vulcan_m = (Object[])array[3];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x5ED23E9D02B2L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array2 = null;
        Label_0076: {
            try {
                array2 = vulcan_m;
                if (vulcan_B == null) {
                    break Label_0076;
                }
                if (array2 != null) {
                    break Label_0076;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            vulcan_m = Vulcan_B.Vulcan_m;
        }
        final int length = array2.length;
        final Class[] array3 = new Class[length];
        int i = 0;
    Label_0091:
        while (i < length) {
            try {
                do {
                    if (n >= 0L) {
                        final Object vulcan_U;
                        final Class[] array4 = (Class[])(vulcan_U = array3);
                        if (vulcan_B == null) {
                            return vulcan_U;
                        }
                        array4[i] = vulcan_m[i].getClass();
                        ++i;
                    }
                    if (vulcan_B == null) {
                        continue;
                    }
                    continue Label_0091;
                } while (n <= 0L);
            }
            catch (final NoSuchMethodException ex2) {
                throw a(ex2);
            }
            break;
        }
        return Vulcan_U(new Object[] { new Long(value), clazz, s, vulcan_m, array3 });
    }
    
    public static Object Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final String str = (String)array[2];
        Object[] array2 = (Object[])array[3];
        Class[] vulcan_z = (Class[])array[4];
        final long value = Vulcan_N.a ^ longValue ^ 0x56BBB13DE909L;
        final String[] vulcan_B = Vulcan_B();
        Label_0105: {
            Object[] vulcan_m = null;
            Label_0103: {
                Label_0085: {
                    Label_0083: {
                        try {
                            final Object[] array4;
                            final Object[] array3 = array4 = (vulcan_m = vulcan_z);
                            if (vulcan_B == null) {
                                break Label_0085;
                            }
                            if (array3 != null) {
                                break Label_0083;
                            }
                        }
                        catch (final NoSuchMethodException ex) {
                            throw a(ex);
                        }
                        vulcan_z = Vulcan_B.Vulcan_z;
                    }
                    Object[] array4;
                    vulcan_m = (array4 = array2);
                    try {
                        if (vulcan_B == null) {
                            break Label_0103;
                        }
                        if (array4 != null) {
                            break Label_0105;
                        }
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                vulcan_m = Vulcan_B.Vulcan_m;
            }
            array2 = vulcan_m;
        }
        final Method vulcan_l = Vulcan_l(new Object[] { clazz, str, vulcan_z, new Long(value) });
        Label_0168: {
            Method method;
            try {
                final Object invoke;
                method = (Method)(invoke = vulcan_l);
                if (vulcan_B == null) {
                    return invoke;
                }
                if (method == null) {
                    break Label_0168;
                }
                return vulcan_l.invoke(null, array2);
            }
            catch (final NoSuchMethodException ex3) {
                throw a(ex3);
            }
            try {
                if (method == null) {
                    throw new NoSuchMethodException(Vulcan_N.b[5] + str + Vulcan_N.b[1] + clazz.getName());
                }
            }
            catch (final NoSuchMethodException ex4) {
                throw a(ex4);
            }
        }
        return vulcan_l.invoke(null, array2);
    }
    
    public static Object Vulcan_g(final Object[] array) {
        return Vulcan_z(new Object[] { array[1], array[2], new Long(Vulcan_N.a ^ (long)array[0] ^ 0x29311024D23CL), { array[3] } });
    }
    
    public static Object Vulcan_z(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String s = (String)array[1];
        final long longValue = (long)array[2];
        Object[] vulcan_m = (Object[])array[3];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x3F6862C4B863L;
        final String[] vulcan_B = Vulcan_B();
        Object[] array2 = null;
        Label_0077: {
            try {
                array2 = vulcan_m;
                if (vulcan_B == null) {
                    break Label_0077;
                }
                if (array2 != null) {
                    break Label_0077;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            vulcan_m = Vulcan_B.Vulcan_m;
        }
        final int length = array2.length;
        final Class[] array3 = new Class[length];
        int i = 0;
    Label_0091:
        while (true) {
            while (i < length) {
                Object vulcan_x = null;
                Label_0193: {
                    try {
                        do {
                            final Class[] array4 = (Class[])(vulcan_x = array3);
                            if (n < 0L || vulcan_B == null) {
                                break Label_0193;
                            }
                            array4[i] = vulcan_m[i].getClass();
                            ++i;
                            if (vulcan_B == null) {
                                continue;
                            }
                            continue Label_0091;
                        } while (n < 0L);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                    break;
                    try {
                        final int vulcan_K = AbstractCheck.Vulcan_K();
                        if (n < 0L || vulcan_K != 0) {
                            Vulcan_p(new String[vulcan_K]);
                        }
                    }
                    catch (final NoSuchMethodException ex3) {
                        throw a(ex3);
                    }
                }
                return vulcan_x;
            }
            Object vulcan_x = Vulcan_x(new Object[] { clazz, s, vulcan_m, new Long(value), array3 });
            continue;
        }
    }
    
    public static Method Vulcan__(final Object[] array) {
        return Vulcan_j(new Object[] { array[0], array[1], { (Class)array[2] }, new Long(Vulcan_N.a ^ (long)array[3] ^ 0x6DEF92C4C362L) });
    }
    
    public static Method Vulcan_j(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String s = (String)array[1];
        final Class[] array2 = (Class[])array[2];
        final long value = Vulcan_N.a ^ (long)array[3] ^ 0x76E418D5C51BL;
        try {
            final Class clazz2 = clazz;
            final String s2 = s;
            final Class[] parameterTypes = array2;
            return Vulcan_S(new Object[] { clazz2.getMethod(Vulcan_u.b(s2, clazz2, parameterTypes), (Class[])parameterTypes), new Long(value) });
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
    }
    
    public static Method Vulcan_S(final Object[] array) {
        final Method method = (Method)array[0];
        final long n = Vulcan_N.a ^ (long)array[1];
        final long n2 = n ^ 0x5A0DDC352E3AL;
        final long value = n ^ 0x410CB839045AL;
        final long value2 = n ^ 0x691AD37624D3L;
        final String[] vulcan_B = Vulcan_B();
        Method method3 = null;
        Label_0105: {
            Label_0098: {
                Method method2;
                try {
                    method2 = (method3 = method);
                    if (vulcan_B == null) {
                        break Label_0105;
                    }
                    final long n3 = n2;
                    final int n4 = 2;
                    final Object[] array2 = new Object[n4];
                    final Long n5 = new Long(n3);
                    final int n6 = 1;
                    array2[n6] = n5;
                    final int n7 = 0;
                    array2[n7] = method2;
                    final boolean b = Vulcan__r.Vulcan_b(array2);
                    if (!b) {
                        break Label_0098;
                    }
                    break Label_0098;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final long n3 = n2;
                    final int n4 = 2;
                    final Object[] array2 = new Object[n4];
                    final Long n5 = new Long(n3);
                    final int n6 = 1;
                    array2[n6] = n5;
                    final int n7 = 0;
                    array2[n7] = method2;
                    final boolean b = Vulcan__r.Vulcan_b(array2);
                    if (!b) {
                        return null;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            method3 = method;
        }
        final Class<?> declaringClass = method3.getDeclaringClass();
        try {
            if (Modifier.isPublic(declaringClass.getModifiers())) {
                return method;
            }
        }
        catch (final RuntimeException ex3) {
            throw a(ex3);
        }
        final String name = method.getName();
        final Class<?>[] parameterTypes = method.getParameterTypes();
        Method method4 = Vulcan_L(new Object[] { declaringClass, new Long(value), name, parameterTypes });
        Method method5 = null;
        Label_0247: {
            try {
                method5 = method4;
                if (vulcan_B == null) {
                    return method5;
                }
                if (method5 != null) {
                    break Label_0247;
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
            method4 = Vulcan_k(new Object[] { declaringClass, name, parameterTypes, new Long(value2) });
        }
        return method5;
    }
    
    private static Method Vulcan_k(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       [Ljava/lang/Class;
        //    22: astore          5
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore_1       
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_N.a:J
        //    38: lload_1        
        //    39: lxor           
        //    40: lstore_1       
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    44: aload_3        
        //    45: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //    48: astore          7
        //    50: astore          6
        //    52: aload           7
        //    54: ifnull          124
        //    57: lload_1        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifle            119
        //    63: aload           7
        //    65: aload           6
        //    67: ifnull          117
        //    70: invokevirtual   java/lang/Class.getModifiers:()I
        //    73: invokestatic    java/lang/reflect/Modifier.isPublic:(I)Z
        //    76: ifeq            112
        //    79: goto            86
        //    82: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: aload           7
        //    88: aload           4
        //    90: aload           5
        //    92: swap           
        //    93: dup_x2         
        //    94: pop            
        //    95: dup2_x1        
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //    99: swap           
        //   100: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   103: areturn        
        //   104: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: astore          8
        //   110: aconst_null    
        //   111: areturn        
        //   112: aload           7
        //   114: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   117: astore          7
        //   119: aload           6
        //   121: ifnonnull       52
        //   124: lload_1        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: iflt            57
        //   130: aconst_null    
        //   131: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  57     79     82     86     Ljava/lang/NoSuchMethodException;
        //  86     103    108    112    Ljava/lang/NoSuchMethodException;
        //  70     104    104    108    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0086:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static Method Vulcan_L(final Object[] array) {
        Class superclass = (Class)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final Class[] array2 = (Class[])array[3];
        final long n = Vulcan_N.a ^ longValue;
        final long value = n ^ 0x2580FE9684BCL;
        final String[] vulcan_B = Vulcan_B();
        Method method = null;
        final String[] array3 = vulcan_B;
    Label_0069_Outer:
        while (superclass != null) {
            final Class[] interfaces = superclass.getInterfaces();
            String[] array4 = null;
        Label_0069:
            while (true) {
                while (true) {
                    int n3 = 0;
                    int n2 = n3;
                Label_0071:
                    while (true) {
                        int i = n2;
                    Label_0305:
                        while (true) {
                            while (i < interfaces.length) {
                                String[] array5 = null;
                                Label_0293: {
                                    Label_0139: {
                                        Class clazz;
                                        try {
                                            if (n <= 0L) {
                                                break Label_0139;
                                            }
                                            final Class clazz2;
                                            clazz = (clazz2 = interfaces[n2]);
                                            if (array3 == null) {
                                                break Label_0139;
                                            }
                                            n3 = (i = (Modifier.isPublic(clazz.getModifiers()) ? 1 : 0));
                                            if (array3 == null) {
                                                continue Label_0069;
                                            }
                                            if (n <= 0L) {
                                                continue Label_0069_Outer;
                                            }
                                        }
                                        catch (final NoSuchMethodException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (n3 == 0) {
                                                if (array3 != null) {
                                                    break Label_0293;
                                                }
                                            }
                                        }
                                        catch (final NoSuchMethodException ex2) {
                                            throw a(ex2);
                                        }
                                        try {
                                            final Class clazz3 = interfaces[n2];
                                            final String s2 = s;
                                            final Class[] parameterTypes = array2;
                                            method = clazz3.getDeclaredMethod(Vulcan_u.b(s2, clazz, parameterTypes), (Class[])parameterTypes);
                                        }
                                        catch (final NoSuchMethodException ex3) {}
                                    }
                                    Label_0272: {
                                        Label_0184: {
                                            Method method2;
                                            try {
                                                final Method method3;
                                                method2 = (method3 = method);
                                                if (n < 0L || array3 == null) {
                                                    break Label_0272;
                                                }
                                                if (method2 != null) {
                                                    break Label_0184;
                                                }
                                                break Label_0184;
                                            }
                                            catch (final NoSuchMethodException ex4) {
                                                throw a(ex4);
                                            }
                                            try {
                                                if (method2 != null) {
                                                    array4 = array3;
                                                    if (n < 0L) {
                                                        break Label_0069;
                                                    }
                                                    if (array4 != null) {
                                                        break;
                                                    }
                                                }
                                            }
                                            catch (final NoSuchMethodException ex5) {
                                                throw a(ex5);
                                            }
                                        }
                                        method = Vulcan_L(new Object[] { interfaces[n2], new Long(value), s, array2 });
                                        Method method3;
                                        try {
                                            array5 = array3;
                                            if (n <= 0L) {
                                                break Label_0305;
                                            }
                                            if (array5 == null) {
                                                break Label_0293;
                                            }
                                            method3 = method;
                                        }
                                        catch (final NoSuchMethodException ex6) {
                                            throw a(ex6);
                                        }
                                        try {
                                            if (method3 == null) {
                                                break Label_0293;
                                            }
                                            final String[] array6 = array3;
                                            final long n4 = n;
                                            final long n5 = 0L;
                                            final long n6 = lcmp(n4, n5);
                                            if (n6 <= 0) {
                                                break Label_0069;
                                            }
                                            if (array6 == null) {
                                                break Label_0293;
                                            }
                                            break;
                                        }
                                        catch (final NoSuchMethodException ex7) {
                                            throw a(ex7);
                                        }
                                    }
                                    try {
                                        final String[] array6 = array3;
                                        final long n4 = n;
                                        final long n5 = 0L;
                                        final long n6 = lcmp(n4, n5);
                                        if (n6 <= 0) {
                                            break Label_0069;
                                        }
                                        if (array6 != null) {
                                            break;
                                        }
                                        ++n2;
                                    }
                                    catch (final NoSuchMethodException ex8) {
                                        throw a(ex8);
                                    }
                                }
                                if (array5 == null) {
                                    break;
                                }
                                continue Label_0071;
                            }
                            superclass = superclass.getSuperclass();
                            if (n > 0L) {
                                break Label_0069;
                            }
                            continue Label_0305;
                        }
                    }
                }
                break;
            }
            if (array4 == null) {
                break;
            }
        }
        return method;
    }
    
    public static Method Vulcan_l(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       [Ljava/lang/Class;
        //    22: astore          4
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore_1       
        //    34: pop            
        //    35: getstatic       ac/vulcan/anticheat/Vulcan_N.a:J
        //    38: lload_1        
        //    39: lxor           
        //    40: lstore_1       
        //    41: lload_1        
        //    42: dup2           
        //    43: ldc2_w          68542159510032
        //    46: lxor           
        //    47: lstore          6
        //    49: dup2           
        //    50: ldc2_w          43754462053587
        //    53: lxor           
        //    54: lstore          8
        //    56: dup2           
        //    57: ldc2_w          30447985608762
        //    60: lxor           
        //    61: lstore          10
        //    63: dup2           
        //    64: ldc2_w          5403169359419
        //    67: lxor           
        //    68: lstore          12
        //    70: pop2           
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    74: astore          14
        //    76: aload_3        
        //    77: aload           5
        //    79: aload           4
        //    81: swap           
        //    82: dup_x2         
        //    83: pop            
        //    84: dup2_x1        
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //    88: swap           
        //    89: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //    92: astore          15
        //    94: lload           8
        //    96: aload           15
        //    98: iconst_2       
        //    99: anewarray       Ljava/lang/Object;
        //   102: dup_x1         
        //   103: swap           
        //   104: iconst_1       
        //   105: swap           
        //   106: aastore        
        //   107: dup_x2         
        //   108: dup_x2         
        //   109: pop            
        //   110: new             Ljava/lang/Long;
        //   113: dup_x2         
        //   114: dup_x2         
        //   115: pop            
        //   116: invokespecial   java/lang/Long.<init>:(J)V
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_u:([Ljava/lang/Object;)V
        //   125: aload           15
        //   127: areturn        
        //   128: astore          15
        //   130: aconst_null    
        //   131: astore          15
        //   133: aload_3        
        //   134: invokevirtual   java/lang/Class.getMethods:()[Ljava/lang/reflect/Method;
        //   137: astore          16
        //   139: iconst_0       
        //   140: istore          17
        //   142: aload           16
        //   144: arraylength    
        //   145: istore          18
        //   147: iload           17
        //   149: iload           18
        //   151: if_icmpge       451
        //   154: aload           16
        //   156: iload           17
        //   158: aaload         
        //   159: aload           14
        //   161: lload_1        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: iflt            461
        //   167: ifnull          459
        //   170: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   173: aload           5
        //   175: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   178: aload           14
        //   180: ifnull          265
        //   183: goto            190
        //   186: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   189: athrow         
        //   190: ifeq            443
        //   193: goto            200
        //   196: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   199: athrow         
        //   200: lload           10
        //   202: aload           4
        //   204: aload           16
        //   206: iload           17
        //   208: aaload         
        //   209: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   212: iconst_1       
        //   213: iconst_4       
        //   214: anewarray       Ljava/lang/Object;
        //   217: dup_x1         
        //   218: swap           
        //   219: new             Ljava/lang/Boolean;
        //   222: dup_x1         
        //   223: swap           
        //   224: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   227: iconst_3       
        //   228: swap           
        //   229: aastore        
        //   230: dup_x1         
        //   231: swap           
        //   232: iconst_2       
        //   233: swap           
        //   234: aastore        
        //   235: dup_x1         
        //   236: swap           
        //   237: iconst_1       
        //   238: swap           
        //   239: aastore        
        //   240: dup_x2         
        //   241: dup_x2         
        //   242: pop            
        //   243: new             Ljava/lang/Long;
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: invokespecial   java/lang/Long.<init>:(J)V
        //   252: iconst_0       
        //   253: swap           
        //   254: aastore        
        //   255: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_d:([Ljava/lang/Object;)Z
        //   258: goto            265
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: ifeq            443
        //   268: aload           16
        //   270: iload           17
        //   272: aaload         
        //   273: lload           12
        //   275: iconst_2       
        //   276: anewarray       Ljava/lang/Object;
        //   279: dup_x2         
        //   280: dup_x2         
        //   281: pop            
        //   282: new             Ljava/lang/Long;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokespecial   java/lang/Long.<init>:(J)V
        //   291: iconst_1       
        //   292: swap           
        //   293: aastore        
        //   294: dup_x1         
        //   295: swap           
        //   296: iconst_0       
        //   297: swap           
        //   298: aastore        
        //   299: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   302: astore          19
        //   304: aload           14
        //   306: lload_1        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: iflt            448
        //   312: ifnull          446
        //   315: aload           19
        //   317: ifnull          443
        //   320: goto            327
        //   323: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   326: athrow         
        //   327: aload           15
        //   329: aload           14
        //   331: ifnull          441
        //   334: goto            341
        //   337: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   340: athrow         
        //   341: lload_1        
        //   342: lconst_0       
        //   343: lcmp           
        //   344: ifle            434
        //   347: ifnull          432
        //   350: goto            357
        //   353: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   356: athrow         
        //   357: aload           19
        //   359: aload           14
        //   361: ifnull          441
        //   364: goto            371
        //   367: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   370: athrow         
        //   371: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   374: lload           6
        //   376: dup2_x1        
        //   377: pop2           
        //   378: aload           15
        //   380: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   383: aload           4
        //   385: iconst_4       
        //   386: anewarray       Ljava/lang/Object;
        //   389: dup_x1         
        //   390: swap           
        //   391: iconst_3       
        //   392: swap           
        //   393: aastore        
        //   394: dup_x1         
        //   395: swap           
        //   396: iconst_2       
        //   397: swap           
        //   398: aastore        
        //   399: dup_x1         
        //   400: swap           
        //   401: iconst_1       
        //   402: swap           
        //   403: aastore        
        //   404: dup_x2         
        //   405: dup_x2         
        //   406: pop            
        //   407: new             Ljava/lang/Long;
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokespecial   java/lang/Long.<init>:(J)V
        //   416: iconst_0       
        //   417: swap           
        //   418: aastore        
        //   419: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan__:([Ljava/lang/Object;)I
        //   422: ifge            443
        //   425: goto            432
        //   428: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   431: athrow         
        //   432: aload           19
        //   434: goto            441
        //   437: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   440: athrow         
        //   441: astore          15
        //   443: iinc            17, 1
        //   446: aload           14
        //   448: ifnonnull       147
        //   451: lload_1        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: iflt            154
        //   457: aload           15
        //   459: aload           14
        //   461: ifnull          514
        //   464: ifnull          512
        //   467: goto            474
        //   470: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   473: athrow         
        //   474: lload           8
        //   476: aload           15
        //   478: iconst_2       
        //   479: anewarray       Ljava/lang/Object;
        //   482: dup_x1         
        //   483: swap           
        //   484: iconst_1       
        //   485: swap           
        //   486: aastore        
        //   487: dup_x2         
        //   488: dup_x2         
        //   489: pop            
        //   490: new             Ljava/lang/Long;
        //   493: dup_x2         
        //   494: dup_x2         
        //   495: pop            
        //   496: invokespecial   java/lang/Long.<init>:(J)V
        //   499: iconst_0       
        //   500: swap           
        //   501: aastore        
        //   502: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_u:([Ljava/lang/Object;)V
        //   505: goto            512
        //   508: invokestatic    ac/vulcan/anticheat/Vulcan_N.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   511: athrow         
        //   512: aload           15
        //   514: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  76     127    128    515    Ljava/lang/NoSuchMethodException;
        //  154    183    186    190    Ljava/lang/NoSuchMethodException;
        //  170    193    196    200    Ljava/lang/NoSuchMethodException;
        //  190    258    261    265    Ljava/lang/NoSuchMethodException;
        //  304    320    323    327    Ljava/lang/NoSuchMethodException;
        //  315    334    337    341    Ljava/lang/NoSuchMethodException;
        //  327    350    353    357    Ljava/lang/NoSuchMethodException;
        //  341    364    367    371    Ljava/lang/NoSuchMethodException;
        //  357    425    428    432    Ljava/lang/NoSuchMethodException;
        //  371    434    437    441    Ljava/lang/NoSuchMethodException;
        //  459    467    470    474    Ljava/lang/NoSuchMethodException;
        //  464    505    508    512    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0190:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static void Vulcan_p(final String[] vulcan_k) {
        Vulcan_N.Vulcan_k = vulcan_k;
    }
    
    public static String[] Vulcan_B() {
        return Vulcan_N.Vulcan_k;
    }
    
    static {
        a = Vulcan_a.a(-845117926246761753L, -8543144995271790992L, null).a(115505696524132L);
        final String[] b2 = new String[6];
        int n = 0;
        final String[] array = new String[2];
        final String s;
        final int length = (s = "\u001dLoa5,yW\u000f*m/66\r\u001dLoa5,uY\u0004<}a,\u001b{\no}.o~\u0015\u0004,m>\u007fe\\\u0007#k{asA\r ja,\u000e\u001dLoa5,yW\u000f*m/66").length();
        int char1 = 14;
        Vulcan_p(array);
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 95);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0179: {
                    if (length2 > 1) {
                        break Label_0179;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 106;
                            case 1 -> 58;
                            case 2 -> 16;
                            case 3 -> 81;
                            case 4 -> 4;
                            case 5 -> 83;
                            default -> 73;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "?nMC\u0017\u000eW{&\u001e_C\u000e\u001bY(M_\fM\\7&\u000eO\u001c]G~%\u0001IYCQc/\u0002HC\u000e").length();
        int char2 = 13;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 125);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0375: {
                    if (length4 > 1) {
                        break Label_0375;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 106;
                            case 1 -> 58;
                            case 2 -> 16;
                            case 3 -> 81;
                            case 4 -> 4;
                            case 5 -> 83;
                            default -> 73;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
