// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.reflection;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class SubclassUtil
{
    private static final long a;
    
    public static Class Vulcan_e(final Object[] array) {
        return Vulcan_J(new Object[] { SubclassUtil.a ^ (long)array[0] ^ 0x4ACB79FE4D10L, array[1], array[2] });
    }
    
    public static Class Vulcan_i(final Object[] array) {
        return Vulcan_c(new Object[] { array[1], (int)array[2], SubclassUtil.a ^ (long)array[0] ^ 0x3BA24DF20B89L });
    }
    
    public static Class Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final Class clazz = (Class)array[1];
        final String s = (String)array[2];
        final long n = SubclassUtil.a ^ longValue;
        final AbstractCheck[] vulcan_A = Reflection.Vulcan_A();
        Class clazz3 = null;
        Label_0063: {
            Label_0055: {
                Class clazz2;
                try {
                    clazz2 = (clazz3 = clazz);
                    if (vulcan_A != null) {
                        break Label_0063;
                    }
                    if (clazz2 == null) {
                        break Label_0055;
                    }
                    break Label_0055;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (clazz2 == null) {
                        return null;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            clazz3 = clazz;
        }
        final Class[] declaredClasses = clazz3.getDeclaredClasses();
        final int length = declaredClasses.length;
        int i = 0;
        while (i < length) {
            final Class clazz4 = declaredClasses[i];
            AbstractCheck[] array2 = null;
            Label_0130: {
                Label_0127: {
                    try {
                        array2 = vulcan_A;
                        if (n < 0L) {
                            break Label_0130;
                        }
                        if (array2 != null) {
                            break Label_0130;
                        }
                        final Class clazz5 = clazz4;
                        final String s2 = clazz5.getSimpleName();
                        final String s3 = s;
                        final boolean b = s2.equals(s3);
                        if (b) {
                            return clazz4;
                        }
                        break Label_0127;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    try {
                        final Class clazz5 = clazz4;
                        final String s2 = clazz5.getSimpleName();
                        final String s3 = s;
                        final boolean b = s2.equals(s3);
                        if (b) {
                            return clazz4;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                ++i;
            }
            if (array2 != null) {
                break;
            }
        }
        return null;
    }
    
    public static Class Vulcan_c(final Object[] array) {
        final Class clazz = (Class)array[0];
        final int intValue = (int)array[1];
        final long n = SubclassUtil.a ^ (long)array[2];
        final AbstractCheck[] vulcan_A = Reflection.Vulcan_A();
        try {
            if (clazz == null) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        int n2 = 0;
        final Class[] declaredClasses = clazz.getDeclaredClasses();
        final int length = declaredClasses.length;
        int i = 0;
        while (i < length) {
            final Class clazz2 = declaredClasses[i];
            AbstractCheck[] array2 = null;
            Label_0118: {
                Label_0115: {
                    try {
                        array2 = vulcan_A;
                        if (n <= 0L) {
                            break Label_0118;
                        }
                        if (array2 != null) {
                            break Label_0118;
                        }
                        final int n3 = intValue;
                        final int n4 = n2++;
                        if (n3 == n4) {
                            return clazz2;
                        }
                        break Label_0115;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    try {
                        final int n3 = intValue;
                        final int n4 = n2++;
                        if (n3 == n4) {
                            return clazz2;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                ++i;
            }
            if (array2 != null) {
                break;
            }
        }
        return null;
    }
    
    public static Class Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Class;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/annotation/Annotation;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore          5
        //    37: pop            
        //    38: getstatic       io/github/repooper/packetevents/utils/reflection/SubclassUtil.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    47: iconst_0       
        //    48: istore          7
        //    50: aload           4
        //    52: invokevirtual   java/lang/Class.getDeclaredClasses:()[Ljava/lang/Class;
        //    55: astore          8
        //    57: aload           8
        //    59: arraylength    
        //    60: istore          9
        //    62: astore          6
        //    64: iconst_0       
        //    65: istore          10
        //    67: iload           10
        //    69: iload           9
        //    71: if_icmpge       143
        //    74: aload           8
        //    76: iload           10
        //    78: aaload         
        //    79: astore          11
        //    81: aload           6
        //    83: lload_1        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: ifle            140
        //    89: ifnonnull       138
        //    92: aload           11
        //    94: aload_3        
        //    95: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    98: invokevirtual   java/lang/Class.isAnnotationPresent:(Ljava/lang/Class;)Z
        //   101: ifeq            135
        //   104: goto            111
        //   107: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: iload           5
        //   113: iload           7
        //   115: iinc            7, 1
        //   118: if_icmpne       135
        //   121: goto            128
        //   124: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: aload           11
        //   130: areturn        
        //   131: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: iinc            10, 1
        //   138: aload           6
        //   140: ifnull          67
        //   143: aconst_null    
        //   144: areturn        
        //    StackMapTable: 00 0A FF 00 43 00 0A 07 00 3B 04 07 00 51 07 00 15 01 07 00 3D 01 07 00 46 01 01 00 00 FF 00 27 00 0B 07 00 3B 04 07 00 51 07 00 15 01 07 00 3D 01 07 00 46 01 01 07 00 15 00 01 07 00 33 03 4C 07 00 33 03 42 07 00 33 03 02 41 07 00 3D FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  81     104    107    111    Ljava/lang/RuntimeException;
        //  92     121    124    128    Ljava/lang/RuntimeException;
        //  111    131    131    135    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0111:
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
    
    static {
        a = Vulcan_a.a(-7737080946160669569L, -360425288051628722L, MethodHandles.lookup().lookupClass()).a(42626485725858L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
