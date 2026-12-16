// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.reflection;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;
import me.frep.vulcan.spigot.Vulcan_u;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Field;
import me.frep.vulcan.spigot.check.AbstractCheck;

public final class Reflection
{
    private static AbstractCheck[] Vulcan_M;
    private static final long a;
    
    public static Field[] Vulcan_K(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Reflection.a ^ (long)array[1];
        final Field[] declaredFields = clazz.getDeclaredFields();
        final AbstractCheck[] vulcan_A = Vulcan_A();
        final Field[] array2 = declaredFields;
        final AbstractCheck[] array3 = vulcan_A;
        final int length = array2.length;
        int i = 0;
        Field[] array4 = null;
        while (i < length) {
            array4 = array2;
            if (array3 != null) {
                return array4;
            }
            array4[i].setAccessible(true);
            ++i;
            if (array3 != null) {
                break;
            }
        }
        return array4;
    }
    
    public static Field Vulcan_I(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          114221959698915
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          35323097183112
        //    45: lxor           
        //    46: lstore          7
        //    48: pop2           
        //    49: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    52: aload           4
        //    54: lload           7
        //    56: iconst_2       
        //    57: anewarray       Ljava/lang/Object;
        //    60: dup_x2         
        //    61: dup_x2         
        //    62: pop            
        //    63: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    66: iconst_1       
        //    67: swap           
        //    68: aastore        
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_0       
        //    72: swap           
        //    73: aastore        
        //    74: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)[Ljava/lang/reflect/Field;
        //    77: astore          10
        //    79: astore          9
        //    81: aload           10
        //    83: arraylength    
        //    84: istore          11
        //    86: iconst_0       
        //    87: istore          12
        //    89: iload           12
        //    91: iload           11
        //    93: if_icmpge       160
        //    96: aload           10
        //    98: iload           12
        //   100: aaload         
        //   101: astore          13
        //   103: aload           9
        //   105: lload_1        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            157
        //   111: ifnonnull       155
        //   114: aload           13
        //   116: aload           9
        //   118: ifnonnull       227
        //   121: goto            128
        //   124: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   131: aload_3        
        //   132: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   135: ifeq            152
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: aload           13
        //   147: areturn        
        //   148: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: iinc            12, 1
        //   155: aload           9
        //   157: ifnull          89
        //   160: aload           4
        //   162: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   165: aload           9
        //   167: lload_1        
        //   168: lconst_0       
        //   169: lcmp           
        //   170: iflt            219
        //   173: ifnonnull       198
        //   176: ifnull          228
        //   179: goto            186
        //   182: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   185: athrow         
        //   186: aload           4
        //   188: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   191: goto            198
        //   194: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   197: athrow         
        //   198: lload           5
        //   200: aload_3        
        //   201: iconst_3       
        //   202: anewarray       Ljava/lang/Object;
        //   205: dup_x1         
        //   206: swap           
        //   207: iconst_2       
        //   208: swap           
        //   209: aastore        
        //   210: dup_x2         
        //   211: dup_x2         
        //   212: pop            
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: iconst_1       
        //   217: swap           
        //   218: aastore        
        //   219: dup_x1         
        //   220: swap           
        //   221: iconst_0       
        //   222: swap           
        //   223: aastore        
        //   224: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_I:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   227: areturn        
        //   228: aconst_null    
        //   229: areturn        
        //    StackMapTable: 00 11 FF 00 59 00 0A 07 00 23 04 07 00 32 07 00 11 04 04 07 00 24 07 00 26 01 01 00 00 FF 00 22 00 0B 07 00 23 04 07 00 32 07 00 11 04 04 07 00 24 07 00 26 01 01 07 00 28 00 01 07 00 30 43 07 00 28 4C 07 00 30 03 42 07 00 30 03 02 41 07 00 24 FA 00 02 55 07 00 30 03 47 07 00 30 43 07 00 11 FF 00 14 00 0A 07 00 23 04 07 00 32 07 00 11 04 04 07 00 24 07 00 26 01 01 00 02 07 00 11 07 00 23 47 07 00 28 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  103    121    124    128    Ljava/lang/RuntimeException;
        //  114    138    141    145    Ljava/lang/RuntimeException;
        //  128    148    148    152    Ljava/lang/RuntimeException;
        //  160    179    182    186    Ljava/lang/RuntimeException;
        //  176    191    194    198    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0128:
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
    
    public static Field Vulcan_Y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Class;
        //    15: astore_3       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Integer;
        //    22: invokevirtual   java/lang/Integer.intValue:()I
        //    25: istore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_1       
        //    37: pop            
        //    38: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: lload_1        
        //    45: dup2           
        //    46: ldc2_w          114221959698915
        //    49: lxor           
        //    50: lstore          6
        //    52: dup2           
        //    53: ldc2_w          10496265045435
        //    56: lxor           
        //    57: lstore          8
        //    59: pop2           
        //    60: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    63: astore          10
        //    65: aload_3        
        //    66: aload           10
        //    68: ifnonnull       83
        //    71: ifnull          86
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: aload           4
        //    83: ifnonnull       92
        //    86: aconst_null    
        //    87: areturn        
        //    88: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: iconst_0       
        //    93: istore          11
        //    95: aload           4
        //    97: lload           8
        //    99: iconst_2       
        //   100: anewarray       Ljava/lang/Object;
        //   103: dup_x2         
        //   104: dup_x2         
        //   105: pop            
        //   106: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   109: iconst_1       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x1         
        //   113: swap           
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)[Ljava/lang/reflect/Field;
        //   120: astore          12
        //   122: aload           12
        //   124: arraylength    
        //   125: istore          13
        //   127: iconst_0       
        //   128: istore          14
        //   130: iload           14
        //   132: iload           13
        //   134: if_icmpge       224
        //   137: aload           12
        //   139: iload           14
        //   141: aaload         
        //   142: astore          15
        //   144: aload           10
        //   146: lload_1        
        //   147: lconst_0       
        //   148: lcmp           
        //   149: iflt            221
        //   152: ifnonnull       219
        //   155: aload_3        
        //   156: aload           15
        //   158: invokevirtual   java/lang/reflect/Field.getType:()Ljava/lang/Class;
        //   161: aload           10
        //   163: lload_1        
        //   164: lconst_0       
        //   165: lcmp           
        //   166: iflt            288
        //   169: ifnonnull       263
        //   172: goto            179
        //   175: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   178: athrow         
        //   179: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //   182: ifeq            216
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: iload           11
        //   194: iinc            11, 1
        //   197: iload           5
        //   199: if_icmpne       216
        //   202: goto            209
        //   205: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   208: athrow         
        //   209: aload           15
        //   211: areturn        
        //   212: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   215: athrow         
        //   216: iinc            14, 1
        //   219: aload           10
        //   221: ifnull          130
        //   224: aload           4
        //   226: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   229: aload           10
        //   231: lload_1        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: iflt            293
        //   237: ifnonnull       262
        //   240: ifnull          302
        //   243: goto            250
        //   246: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   249: athrow         
        //   250: aload           4
        //   252: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   255: goto            262
        //   258: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   261: athrow         
        //   262: aload_3        
        //   263: iload           5
        //   265: lload           6
        //   267: iconst_4       
        //   268: anewarray       Ljava/lang/Object;
        //   271: dup_x2         
        //   272: dup_x2         
        //   273: pop            
        //   274: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   277: iconst_3       
        //   278: swap           
        //   279: aastore        
        //   280: dup_x1         
        //   281: swap           
        //   282: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   285: iconst_2       
        //   286: swap           
        //   287: aastore        
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_1       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   301: areturn        
        //   302: aconst_null    
        //   303: areturn        
        //    StackMapTable: 00 1A FF 00 4D 00 08 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 00 01 07 00 30 03 41 07 00 11 02 41 07 00 30 03 FF 00 25 00 0C 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 00 00 FF 00 2C 00 0D 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 07 00 28 00 01 07 00 30 FF 00 03 00 0D 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 07 00 28 00 02 07 00 11 07 00 11 48 07 00 30 03 4C 07 00 30 03 42 07 00 30 03 02 41 07 00 24 FA 00 02 55 07 00 30 03 47 07 00 30 43 07 00 11 FF 00 00 00 0C 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 00 02 07 00 11 07 00 11 FF 00 18 00 0C 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 00 03 07 00 11 07 00 11 07 00 23 FF 00 04 00 0C 07 00 23 04 07 00 11 07 00 11 01 04 04 07 00 24 01 07 00 26 01 01 00 02 07 00 11 07 00 23 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  65     74     77     81     Ljava/lang/RuntimeException;
        //  83     88     88     92     Ljava/lang/RuntimeException;
        //  144    172    175    179    Ljava/lang/RuntimeException;
        //  155    185    188    192    Ljava/lang/RuntimeException;
        //  179    202    205    209    Ljava/lang/RuntimeException;
        //  192    212    212    216    Ljava/lang/RuntimeException;
        //  224    243    246    250    Ljava/lang/RuntimeException;
        //  240    255    258    262    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0179:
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
    
    public static Field Vulcan_l(final Object[] p0) {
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
        //    10: lstore          5
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Class;
        //    18: astore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Class;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore_2       
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Boolean;
        //    43: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    46: istore_3       
        //    47: pop            
        //    48: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    51: lload           5
        //    53: lxor           
        //    54: lstore          5
        //    56: lload           5
        //    58: dup2           
        //    59: ldc2_w          74055633070211
        //    62: lxor           
        //    63: lstore          7
        //    65: dup2           
        //    66: ldc2_w          49701072205019
        //    69: lxor           
        //    70: lstore          9
        //    72: pop2           
        //    73: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    76: astore          11
        //    78: aload           4
        //    80: aload           11
        //    82: ifnonnull       96
        //    85: ifnull          99
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: aload_1        
        //    96: ifnonnull       105
        //    99: aconst_null    
        //   100: areturn        
        //   101: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: iconst_0       
        //   106: istore          12
        //   108: aload_1        
        //   109: lload           9
        //   111: iconst_2       
        //   112: anewarray       Ljava/lang/Object;
        //   115: dup_x2         
        //   116: dup_x2         
        //   117: pop            
        //   118: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   121: iconst_1       
        //   122: swap           
        //   123: aastore        
        //   124: dup_x1         
        //   125: swap           
        //   126: iconst_0       
        //   127: swap           
        //   128: aastore        
        //   129: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)[Ljava/lang/reflect/Field;
        //   132: astore          13
        //   134: aload           13
        //   136: arraylength    
        //   137: istore          14
        //   139: iconst_0       
        //   140: istore          15
        //   142: iload           15
        //   144: iload           14
        //   146: if_icmpge       305
        //   149: aload           13
        //   151: iload           15
        //   153: aaload         
        //   154: astore          16
        //   156: aload           11
        //   158: lload           5
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            302
        //   165: ifnonnull       300
        //   168: aload           4
        //   170: aload           16
        //   172: invokevirtual   java/lang/reflect/Field.getType:()Ljava/lang/Class;
        //   175: aload           11
        //   177: lload           5
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            368
        //   184: ifnonnull       344
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //   197: ifeq            297
        //   200: goto            207
        //   203: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   206: athrow         
        //   207: iload_3        
        //   208: aload           11
        //   210: ifnonnull       286
        //   213: goto            220
        //   216: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   219: athrow         
        //   220: lload           5
        //   222: lconst_0       
        //   223: lcmp           
        //   224: ifle            279
        //   227: ifeq            274
        //   230: goto            237
        //   233: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   236: athrow         
        //   237: aload           16
        //   239: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   242: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   245: lload           5
        //   247: lconst_0       
        //   248: lcmp           
        //   249: iflt            286
        //   252: aload           11
        //   254: ifnonnull       286
        //   257: goto            264
        //   260: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   263: athrow         
        //   264: ifne            297
        //   267: goto            274
        //   270: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   273: athrow         
        //   274: iload           12
        //   276: iinc            12, 1
        //   279: goto            286
        //   282: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   285: athrow         
        //   286: iload_2        
        //   287: if_icmpne       297
        //   290: aload           16
        //   292: areturn        
        //   293: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   296: athrow         
        //   297: iinc            15, 1
        //   300: aload           11
        //   302: ifnull          142
        //   305: aload_1        
        //   306: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   309: aload           11
        //   311: lload           5
        //   313: lconst_0       
        //   314: lcmp           
        //   315: iflt            373
        //   318: ifnonnull       342
        //   321: ifnull          382
        //   324: goto            331
        //   327: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   330: athrow         
        //   331: aload_1        
        //   332: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   335: goto            342
        //   338: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   341: athrow         
        //   342: aload           4
        //   344: iload_2        
        //   345: lload           7
        //   347: iconst_4       
        //   348: anewarray       Ljava/lang/Object;
        //   351: dup_x2         
        //   352: dup_x2         
        //   353: pop            
        //   354: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   357: iconst_3       
        //   358: swap           
        //   359: aastore        
        //   360: dup_x1         
        //   361: swap           
        //   362: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   365: iconst_2       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x1         
        //   369: swap           
        //   370: iconst_1       
        //   371: swap           
        //   372: aastore        
        //   373: dup_x1         
        //   374: swap           
        //   375: iconst_0       
        //   376: swap           
        //   377: aastore        
        //   378: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   381: areturn        
        //   382: aconst_null    
        //   383: areturn        
        //    StackMapTable: 00 23 FF 00 5B 00 09 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 00 01 07 00 30 03 40 07 00 11 02 41 07 00 30 03 FF 00 24 00 0D 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 00 00 FF 00 2F 00 0E 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 07 00 28 00 01 07 00 30 FF 00 03 00 0E 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 07 00 28 00 02 07 00 11 07 00 11 48 07 00 30 03 48 07 00 30 43 01 4C 07 00 30 03 56 07 00 30 43 01 45 07 00 30 03 44 01 42 07 00 30 43 01 46 07 00 30 03 02 41 07 00 24 FA 00 02 55 07 00 30 03 46 07 00 30 43 07 00 11 FF 00 01 00 0D 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 00 02 07 00 11 07 00 11 FF 00 17 00 0D 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 00 03 07 00 11 07 00 11 07 00 23 FF 00 04 00 0D 07 00 23 07 00 11 01 01 07 00 11 04 04 04 07 00 24 01 07 00 26 01 01 00 02 07 00 11 07 00 23 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  78     88     91     95     Ljava/lang/RuntimeException;
        //  96     101    101    105    Ljava/lang/RuntimeException;
        //  156    187    190    194    Ljava/lang/RuntimeException;
        //  168    200    203    207    Ljava/lang/RuntimeException;
        //  194    213    216    220    Ljava/lang/RuntimeException;
        //  207    230    233    237    Ljava/lang/RuntimeException;
        //  220    257    260    264    Ljava/lang/RuntimeException;
        //  237    267    270    274    Ljava/lang/RuntimeException;
        //  264    279    282    286    Ljava/lang/RuntimeException;
        //  286    293    293    297    Ljava/lang/RuntimeException;
        //  305    324    327    331    Ljava/lang/RuntimeException;
        //  321    335    338    342    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0194:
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
    
    public static Field Vulcan_O(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = Reflection.a ^ longValue;
        final long n2 = n ^ 0x6E5550A36F9CL;
        final AbstractCheck[] vulcan_A = Vulcan_A();
        try {
            return Vulcan_K(new Object[] { clazz, n2 })[intValue];
        }
        catch (final Exception ex) {
            Class clazz3 = null;
            AbstractCheck[] array4 = null;
            AbstractCheck[] array3 = null;
            Label_0131: {
                Label_0105: {
                    Class clazz2;
                    try {
                        clazz2 = (clazz3 = clazz.getSuperclass());
                        final AbstractCheck[] array2 = array3 = (array4 = vulcan_A);
                        if (n <= 0L) {
                            break Label_0131;
                        }
                        if (array2 != null) {
                            break Label_0105;
                        }
                        if (clazz2 != null) {
                            break Label_0105;
                        }
                        return null;
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                    try {
                        if (clazz2 == null) {
                            return null;
                        }
                        clazz3 = clazz.getSuperclass();
                    }
                    catch (final Exception ex3) {
                        throw a(ex3);
                    }
                }
                (array3 = (array4 = (AbstractCheck[])new Object[2]))[1] = (AbstractCheck)Long.valueOf(n2);
            }
            array3[0] = (AbstractCheck)clazz3;
            return Vulcan_K((Object[])array4)[intValue];
        }
    }
    
    public static List Vulcan_S(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String s = (String)array[1];
        final long longValue = (long)array[2];
        final Class[] a2 = (Class[])array[3];
        final long n = Reflection.a ^ longValue;
        final ArrayList list = new ArrayList();
        final AbstractCheck[] vulcan_A = Vulcan_A();
        final Method[] declaredMethods = clazz.getDeclaredMethods();
        final AbstractCheck[] array2 = vulcan_A;
        final int length = declaredMethods.length;
        int i = 0;
        while (i < length) {
            final Method method = declaredMethods[i];
            Label_0176: {
                boolean b2 = false;
                Label_0161: {
                    AbstractCheck[] array4 = null;
                    Label_0144: {
                        boolean b = false;
                        Label_0118: {
                            Class<?>[] parameterTypes = null;
                            Label_0106: {
                                Class[] array3;
                                try {
                                    array3 = (parameterTypes = a2);
                                    if (n < 0L || array2 != null) {
                                        break Label_0118;
                                    }
                                    if (array3 != null) {
                                        break Label_0106;
                                    }
                                    break Label_0144;
                                }
                                catch (final RuntimeException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (array3 == null) {
                                        break Label_0144;
                                    }
                                    parameterTypes = method.getParameterTypes();
                                }
                                catch (final RuntimeException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = Arrays.equals(parameterTypes, a2));
                                array4 = array2;
                                if (n <= 0L) {
                                    break Label_0161;
                                }
                                if (array4 != null) {
                                    break Label_0161;
                                }
                                if (b) {
                                    break Label_0144;
                                }
                                break Label_0176;
                            }
                            catch (final RuntimeException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (!b) {
                                break Label_0176;
                            }
                            b2 = s.equals(method.getName());
                        }
                        catch (final RuntimeException ex4) {
                            throw a(ex4);
                        }
                    }
                    try {
                        if (array4 != null) {
                            break Label_0176;
                        }
                        if (b2) {
                            break Label_0176;
                        }
                        break Label_0176;
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (b2) {
                        method.setAccessible(true);
                        list.add(method);
                    }
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
            }
            ++i;
            if (array2 != null) {
                break;
            }
        }
        return list;
    }
    
    public static Method Vulcan_k(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       [Ljava/lang/Class;
        //    35: astore_2       
        //    36: pop            
        //    37: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    40: lload_3        
        //    41: lxor           
        //    42: lstore_3       
        //    43: lload_3        
        //    44: dup2           
        //    45: ldc2_w          114221959698915
        //    48: lxor           
        //    49: lstore          6
        //    51: pop2           
        //    52: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    55: iconst_0       
        //    56: istore          9
        //    58: aload_1        
        //    59: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    62: astore          10
        //    64: astore          8
        //    66: aload           10
        //    68: arraylength    
        //    69: istore          11
        //    71: iconst_0       
        //    72: istore          12
        //    74: iload           12
        //    76: iload           11
        //    78: if_icmpge       190
        //    81: aload           10
        //    83: iload           12
        //    85: aaload         
        //    86: astore          13
        //    88: aload           8
        //    90: ifnonnull       272
        //    93: aload_2        
        //    94: lload_3        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: iflt            134
        //   100: aload           8
        //   102: ifnonnull       134
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: ifnull          159
        //   115: goto            122
        //   118: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: aload           13
        //   124: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: aload_2        
        //   135: invokestatic    java/util/Arrays.equals:([Ljava/lang/Object;[Ljava/lang/Object;)Z
        //   138: lload_3        
        //   139: lconst_0       
        //   140: lcmp           
        //   141: iflt            161
        //   144: aload           8
        //   146: ifnonnull       161
        //   149: ifeq            182
        //   152: goto            159
        //   155: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: iload           5
        //   161: iload           9
        //   163: iinc            9, 1
        //   166: if_icmpne       182
        //   169: aload           13
        //   171: iconst_1       
        //   172: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   175: aload           13
        //   177: areturn        
        //   178: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: iinc            12, 1
        //   185: aload           8
        //   187: ifnull          74
        //   190: lload_3        
        //   191: lconst_0       
        //   192: lcmp           
        //   193: iflt            272
        //   196: aload_1        
        //   197: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   200: aload           8
        //   202: lload_3        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: iflt            263
        //   208: ifnonnull       232
        //   211: ifnull          272
        //   214: goto            221
        //   217: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   220: athrow         
        //   221: aload_1        
        //   222: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: iload           5
        //   234: lload           6
        //   236: aload_2        
        //   237: iconst_4       
        //   238: anewarray       Ljava/lang/Object;
        //   241: dup_x1         
        //   242: swap           
        //   243: iconst_3       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   252: iconst_2       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x1         
        //   256: swap           
        //   257: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   260: iconst_1       
        //   261: swap           
        //   262: aastore        
        //   263: dup_x1         
        //   264: swap           
        //   265: iconst_0       
        //   266: swap           
        //   267: aastore        
        //   268: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   271: areturn        
        //   272: aconst_null    
        //   273: areturn        
        //    StackMapTable: 00 13 FF 00 4A 00 0B 07 00 23 07 00 11 07 00 7F 04 01 04 07 00 24 01 07 00 88 01 01 00 00 FF 00 21 00 0C 07 00 23 07 00 11 07 00 7F 04 01 04 07 00 24 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 7F 45 07 00 30 03 47 07 00 30 43 07 00 7F 54 07 00 30 03 41 01 50 07 00 30 03 FA 00 07 5A 07 00 30 03 46 07 00 30 43 07 00 11 FF 00 1E 00 0B 07 00 23 07 00 11 07 00 7F 04 01 04 07 00 24 01 07 00 88 01 01 00 02 07 00 11 07 00 23 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  88     105    108    112    Ljava/lang/RuntimeException;
        //  93     115    118    122    Ljava/lang/RuntimeException;
        //  112    127    130    134    Ljava/lang/RuntimeException;
        //  134    152    155    159    Ljava/lang/RuntimeException;
        //  161    178    178    182    Ljava/lang/RuntimeException;
        //  190    214    217    221    Ljava/lang/RuntimeException;
        //  211    225    228    232    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0112:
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
    
    public static Method Vulcan_u(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Class;
        //    15: astore          6
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Integer;
        //    23: invokevirtual   java/lang/Integer.intValue:()I
        //    26: istore          5
        //    28: dup            
        //    29: iconst_3       
        //    30: aaload         
        //    31: checkcast       Ljava/lang/Long;
        //    34: invokevirtual   java/lang/Long.longValue:()J
        //    37: lstore_1       
        //    38: dup            
        //    39: iconst_4       
        //    40: aaload         
        //    41: checkcast       [Ljava/lang/Class;
        //    44: astore_3       
        //    45: pop            
        //    46: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    49: lload_1        
        //    50: lxor           
        //    51: lstore_1       
        //    52: lload_1        
        //    53: dup2           
        //    54: ldc2_w          114221959698915
        //    57: lxor           
        //    58: lstore          7
        //    60: pop2           
        //    61: iconst_0       
        //    62: istore          10
        //    64: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    67: aload           4
        //    69: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    72: astore          11
        //    74: aload           11
        //    76: arraylength    
        //    77: istore          12
        //    79: astore          9
        //    81: iconst_0       
        //    82: istore          13
        //    84: iload           13
        //    86: iload           12
        //    88: if_icmpge       239
        //    91: aload           11
        //    93: iload           13
        //    95: aaload         
        //    96: astore          14
        //    98: aload           9
        //   100: lload_1        
        //   101: lconst_0       
        //   102: lcmp           
        //   103: iflt            236
        //   106: ifnonnull       234
        //   109: aload           14
        //   111: aload           9
        //   113: ifnonnull       322
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   122: athrow         
        //   123: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   126: aload_3        
        //   127: invokestatic    java/util/Arrays.equals:([Ljava/lang/Object;[Ljava/lang/Object;)Z
        //   130: ifeq            231
        //   133: goto            140
        //   136: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   139: athrow         
        //   140: aload           6
        //   142: lload_1        
        //   143: lconst_0       
        //   144: lcmp           
        //   145: iflt            182
        //   148: aload           9
        //   150: ifnonnull       182
        //   153: goto            160
        //   156: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: ifnull          208
        //   163: goto            170
        //   166: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: aload           14
        //   172: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   175: goto            182
        //   178: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: aload           6
        //   184: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   187: lload_1        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: ifle            210
        //   193: aload           9
        //   195: ifnonnull       210
        //   198: ifeq            231
        //   201: goto            208
        //   204: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: iload           5
        //   210: iload           10
        //   212: iinc            10, 1
        //   215: if_icmpne       231
        //   218: aload           14
        //   220: iconst_1       
        //   221: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   224: aload           14
        //   226: areturn        
        //   227: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   230: athrow         
        //   231: iinc            13, 1
        //   234: aload           9
        //   236: ifnull          84
        //   239: aload           4
        //   241: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   244: aload           9
        //   246: lload_1        
        //   247: lconst_0       
        //   248: lcmp           
        //   249: ifle            314
        //   252: ifnonnull       277
        //   255: ifnull          323
        //   258: goto            265
        //   261: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: aload           4
        //   267: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   270: goto            277
        //   273: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   276: athrow         
        //   277: aconst_null    
        //   278: iload           5
        //   280: lload           7
        //   282: aload_3        
        //   283: iconst_5       
        //   284: anewarray       Ljava/lang/Object;
        //   287: dup_x1         
        //   288: swap           
        //   289: iconst_4       
        //   290: swap           
        //   291: aastore        
        //   292: dup_x2         
        //   293: dup_x2         
        //   294: pop            
        //   295: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   298: iconst_3       
        //   299: swap           
        //   300: aastore        
        //   301: dup_x1         
        //   302: swap           
        //   303: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   306: iconst_2       
        //   307: swap           
        //   308: aastore        
        //   309: dup_x1         
        //   310: swap           
        //   311: iconst_1       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_u:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   322: areturn        
        //   323: aconst_null    
        //   324: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   327: lload_1        
        //   328: lconst_0       
        //   329: lcmp           
        //   330: iflt            337
        //   333: ifne            350
        //   336: iconst_3       
        //   337: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //   340: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_E:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //   343: goto            350
        //   346: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   349: athrow         
        //   350: areturn        
        //    StackMapTable: 00 1D FF 00 54 00 0C 07 00 23 04 07 00 7F 07 00 11 01 07 00 11 04 07 00 24 01 07 00 88 01 01 00 00 FF 00 22 00 0D 07 00 23 04 07 00 7F 07 00 11 01 07 00 11 04 07 00 24 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 8A 4C 07 00 30 03 4F 07 00 30 43 07 00 11 45 07 00 30 03 47 07 00 30 43 07 00 11 55 07 00 30 03 41 01 50 07 00 30 03 02 41 07 00 24 FA 00 02 55 07 00 30 03 47 07 00 30 43 07 00 11 FF 00 24 00 0C 07 00 23 04 07 00 7F 07 00 11 01 07 00 11 04 07 00 24 01 07 00 88 01 01 00 02 07 00 11 07 00 23 47 07 00 8A 00 FF 00 0D 00 0C 07 00 23 04 07 00 7F 07 00 11 01 07 00 11 04 07 00 24 01 07 00 88 01 01 00 02 05 01 48 07 00 30 43 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  98     116    119    123    Ljava/lang/RuntimeException;
        //  109    133    136    140    Ljava/lang/RuntimeException;
        //  123    153    156    160    Ljava/lang/RuntimeException;
        //  140    163    166    170    Ljava/lang/RuntimeException;
        //  160    175    178    182    Ljava/lang/RuntimeException;
        //  182    201    204    208    Ljava/lang/RuntimeException;
        //  210    227    227    231    Ljava/lang/RuntimeException;
        //  239    258    261    265    Ljava/lang/RuntimeException;
        //  255    270    273    277    Ljava/lang/RuntimeException;
        //  323    343    346    350    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0123:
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
    
    public static Method Vulcan_y(final Object[] p0) {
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
        //    22: checkcast       Ljava/lang/Class;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore          6
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Integer;
        //    43: invokevirtual   java/lang/Integer.intValue:()I
        //    46: istore          7
        //    48: dup            
        //    49: iconst_5       
        //    50: aaload         
        //    51: checkcast       [Ljava/lang/Class;
        //    54: astore          5
        //    56: pop            
        //    57: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    60: lload_1        
        //    61: lxor           
        //    62: lstore_1       
        //    63: lload_1        
        //    64: dup2           
        //    65: ldc2_w          43370343262039
        //    68: lxor           
        //    69: lstore          8
        //    71: pop2           
        //    72: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    75: iconst_0       
        //    76: istore          12
        //    78: aload           4
        //    80: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    83: astore          13
        //    85: aload           13
        //    87: arraylength    
        //    88: istore          14
        //    90: iconst_0       
        //    91: istore          15
        //    93: astore          10
        //    95: iload           15
        //    97: iload           14
        //    99: if_icmpge       334
        //   102: aload           13
        //   104: iload           15
        //   106: aaload         
        //   107: astore          16
        //   109: aload_3        
        //   110: aload           10
        //   112: lload_1        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            341
        //   118: ifnonnull       339
        //   121: aload           10
        //   123: ifnonnull       155
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: ifnull          174
        //   136: goto            143
        //   139: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   142: athrow         
        //   143: aload           16
        //   145: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   148: goto            155
        //   151: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   154: athrow         
        //   155: aload_3        
        //   156: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   159: aload           10
        //   161: ifnonnull       175
        //   164: ifeq            178
        //   167: goto            174
        //   170: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   173: athrow         
        //   174: iconst_1       
        //   175: goto            179
        //   178: iconst_0       
        //   179: istore          17
        //   181: aload           10
        //   183: lload_1        
        //   184: lconst_0       
        //   185: lcmp           
        //   186: iflt            312
        //   189: ifnonnull       310
        //   192: aload           16
        //   194: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   197: aload           5
        //   199: invokestatic    java/util/Arrays.equals:([Ljava/lang/Object;[Ljava/lang/Object;)Z
        //   202: ifeq            307
        //   205: goto            212
        //   208: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   211: athrow         
        //   212: iload           6
        //   214: aload           10
        //   216: lload_1        
        //   217: lconst_0       
        //   218: lcmp           
        //   219: ifle            271
        //   222: ifnonnull       263
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: ifeq            261
        //   235: goto            242
        //   238: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   241: athrow         
        //   242: iload           17
        //   244: ifne            307
        //   247: goto            254
        //   250: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   253: athrow         
        //   254: goto            284
        //   257: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: iload           17
        //   263: lload_1        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: iflt            286
        //   269: aload           10
        //   271: ifnonnull       286
        //   274: ifeq            307
        //   277: goto            284
        //   280: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: iload           7
        //   286: iload           12
        //   288: iinc            12, 1
        //   291: if_icmpne       307
        //   294: aload           16
        //   296: iconst_1       
        //   297: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   300: aload           16
        //   302: areturn        
        //   303: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   306: athrow         
        //   307: iinc            15, 1
        //   310: aload           10
        //   312: ifnull          95
        //   315: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   318: istore          11
        //   320: iinc            11, 1
        //   323: iload           11
        //   325: lload_1        
        //   326: lconst_0       
        //   327: lcmp           
        //   328: iflt            159
        //   331: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   334: aload           4
        //   336: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   339: aload           10
        //   341: lload_1        
        //   342: lconst_0       
        //   343: lcmp           
        //   344: iflt            410
        //   347: ifnonnull       372
        //   350: ifnull          419
        //   353: goto            360
        //   356: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   359: athrow         
        //   360: aload           4
        //   362: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   365: goto            372
        //   368: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   371: athrow         
        //   372: aconst_null    
        //   373: iload           7
        //   375: lload           8
        //   377: aload           5
        //   379: iconst_5       
        //   380: anewarray       Ljava/lang/Object;
        //   383: dup_x1         
        //   384: swap           
        //   385: iconst_4       
        //   386: swap           
        //   387: aastore        
        //   388: dup_x2         
        //   389: dup_x2         
        //   390: pop            
        //   391: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   394: iconst_3       
        //   395: swap           
        //   396: aastore        
        //   397: dup_x1         
        //   398: swap           
        //   399: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   402: iconst_2       
        //   403: swap           
        //   404: aastore        
        //   405: dup_x1         
        //   406: swap           
        //   407: iconst_1       
        //   408: swap           
        //   409: aastore        
        //   410: dup_x1         
        //   411: swap           
        //   412: iconst_0       
        //   413: swap           
        //   414: aastore        
        //   415: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_u:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   418: areturn        
        //   419: aconst_null    
        //   420: areturn        
        //    StackMapTable: 00 29 FF 00 5F 00 0E 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 00 00 FF 00 21 00 0F 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 11 45 07 00 30 03 47 07 00 30 43 07 00 11 43 01 4A 07 00 30 03 40 01 02 40 01 FF 00 1C 00 10 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 07 00 8A 01 00 01 07 00 30 03 4F 07 00 30 43 01 45 07 00 30 03 47 07 00 30 03 42 07 00 30 03 41 01 FF 00 07 00 10 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 07 00 8A 01 00 02 01 07 00 24 48 07 00 30 03 41 01 50 07 00 30 03 02 41 07 00 24 F9 00 15 44 07 00 11 FF 00 01 00 0E 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 00 02 07 00 11 07 00 24 4E 07 00 30 03 47 07 00 30 43 07 00 11 FF 00 25 00 0E 07 00 23 04 07 00 11 07 00 11 07 00 7F 01 01 04 07 00 24 00 01 07 00 88 01 01 00 02 07 00 11 07 00 23 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  109    126    129    133    Ljava/lang/RuntimeException;
        //  121    136    139    143    Ljava/lang/RuntimeException;
        //  133    148    151    155    Ljava/lang/RuntimeException;
        //  155    167    170    174    Ljava/lang/RuntimeException;
        //  181    205    208    212    Ljava/lang/RuntimeException;
        //  192    225    228    232    Ljava/lang/RuntimeException;
        //  212    235    238    242    Ljava/lang/RuntimeException;
        //  232    247    250    254    Ljava/lang/RuntimeException;
        //  242    257    257    261    Ljava/lang/RuntimeException;
        //  263    277    280    284    Ljava/lang/RuntimeException;
        //  286    303    303    307    Ljava/lang/RuntimeException;
        //  339    353    356    360    Ljava/lang/RuntimeException;
        //  350    365    368    372    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0133:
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
    
    public static Method Vulcan_j(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_2       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Class;
        //    32: astore          4
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       [Ljava/lang/Class;
        //    40: astore_1       
        //    41: pop            
        //    42: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    45: lload           5
        //    47: lxor           
        //    48: lstore          5
        //    50: lload           5
        //    52: dup2           
        //    53: ldc2_w          114221959698915
        //    56: lxor           
        //    57: lstore          7
        //    59: pop2           
        //    60: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    63: aload_3        
        //    64: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    67: astore          10
        //    69: astore          9
        //    71: aload           10
        //    73: arraylength    
        //    74: istore          11
        //    76: iconst_0       
        //    77: istore          12
        //    79: iload           12
        //    81: iload           11
        //    83: if_icmpge       242
        //    86: aload           10
        //    88: iload           12
        //    90: aaload         
        //    91: astore          13
        //    93: aload           9
        //    95: lload           5
        //    97: lconst_0       
        //    98: lcmp           
        //    99: ifle            239
        //   102: ifnonnull       237
        //   105: aload           13
        //   107: aload           9
        //   109: ifnonnull       320
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   122: aload_2        
        //   123: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   126: ifeq            234
        //   129: goto            136
        //   132: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: aload           13
        //   138: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   141: aload_1        
        //   142: invokestatic    java/util/Arrays.equals:([Ljava/lang/Object;[Ljava/lang/Object;)Z
        //   145: ifeq            234
        //   148: goto            155
        //   151: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   154: athrow         
        //   155: aload           4
        //   157: lload           5
        //   159: lconst_0       
        //   160: lcmp           
        //   161: ifle            210
        //   164: aload           9
        //   166: ifnonnull       210
        //   169: goto            176
        //   172: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: ifnull          218
        //   179: goto            186
        //   182: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   185: athrow         
        //   186: aload           13
        //   188: aload           9
        //   190: ifnonnull       233
        //   193: goto            200
        //   196: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   199: athrow         
        //   200: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   203: goto            210
        //   206: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   209: athrow         
        //   210: aload           4
        //   212: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   215: ifeq            234
        //   218: aload           13
        //   220: iconst_1       
        //   221: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   224: aload           13
        //   226: goto            233
        //   229: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   232: athrow         
        //   233: areturn        
        //   234: iinc            12, 1
        //   237: aload           9
        //   239: ifnull          79
        //   242: aload_3        
        //   243: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   246: aload           9
        //   248: lload           5
        //   250: lconst_0       
        //   251: lcmp           
        //   252: ifle            312
        //   255: ifnonnull       279
        //   258: ifnull          321
        //   261: goto            268
        //   264: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   267: athrow         
        //   268: aload_3        
        //   269: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   272: goto            279
        //   275: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: lload           7
        //   281: aload_2        
        //   282: aconst_null    
        //   283: aload_1        
        //   284: iconst_5       
        //   285: anewarray       Ljava/lang/Object;
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_4       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_3       
        //   296: swap           
        //   297: aastore        
        //   298: dup_x1         
        //   299: swap           
        //   300: iconst_2       
        //   301: swap           
        //   302: aastore        
        //   303: dup_x2         
        //   304: dup_x2         
        //   305: pop            
        //   306: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   309: iconst_1       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_j:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   320: areturn        
        //   321: aconst_null    
        //   322: areturn        
        //    StackMapTable: 00 1D FF 00 4F 00 0B 07 00 23 07 00 7F 07 00 32 07 00 11 07 00 11 04 04 07 00 24 07 00 88 01 01 00 00 FF 00 23 00 0C 07 00 23 07 00 7F 07 00 32 07 00 11 07 00 11 04 04 07 00 24 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 8A 4C 07 00 30 03 4E 07 00 30 03 50 07 00 30 43 07 00 11 45 07 00 30 03 49 07 00 30 43 07 00 8A 45 07 00 30 43 07 00 11 07 4A 07 00 30 43 07 00 8A 00 02 41 07 00 24 FA 00 02 55 07 00 30 03 46 07 00 30 43 07 00 11 FF 00 20 00 0B 07 00 23 07 00 7F 07 00 32 07 00 11 07 00 11 04 04 07 00 24 07 00 88 01 01 00 02 07 00 11 07 00 23 47 07 00 8A 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  93     112    115    119    Ljava/lang/RuntimeException;
        //  105    129    132    136    Ljava/lang/RuntimeException;
        //  119    148    151    155    Ljava/lang/RuntimeException;
        //  136    169    172    176    Ljava/lang/RuntimeException;
        //  155    179    182    186    Ljava/lang/RuntimeException;
        //  176    193    196    200    Ljava/lang/RuntimeException;
        //  186    203    206    210    Ljava/lang/RuntimeException;
        //  210    226    229    233    Ljava/lang/RuntimeException;
        //  242    261    264    268    Ljava/lang/RuntimeException;
        //  258    272    275    279    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0119:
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
    
    public static Method Vulcan_N(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Integer;
        //    22: invokevirtual   java/lang/Integer.intValue:()I
        //    25: istore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_2       
        //    37: pop            
        //    38: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: lload_2        
        //    45: dup2           
        //    46: ldc2_w          114221959698915
        //    49: lxor           
        //    50: lstore          6
        //    52: pop2           
        //    53: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    56: astore          8
        //    58: aload_1        
        //    59: ifnonnull       68
        //    62: aconst_null    
        //    63: areturn        
        //    64: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: iconst_0       
        //    69: istore          9
        //    71: aload_1        
        //    72: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    75: astore          10
        //    77: aload           10
        //    79: arraylength    
        //    80: istore          11
        //    82: iconst_0       
        //    83: istore          12
        //    85: iload           12
        //    87: iload           11
        //    89: if_icmpge       180
        //    92: aload           10
        //    94: iload           12
        //    96: aaload         
        //    97: astore          13
        //    99: aload           8
        //   101: lload_2        
        //   102: lconst_0       
        //   103: lcmp           
        //   104: iflt            177
        //   107: ifnonnull       175
        //   110: aload           13
        //   112: aload           8
        //   114: ifnonnull       256
        //   117: goto            124
        //   120: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   127: aload           4
        //   129: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   132: ifeq            172
        //   135: goto            142
        //   138: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   141: athrow         
        //   142: iload           5
        //   144: iload           9
        //   146: iinc            9, 1
        //   149: if_icmpne       172
        //   152: goto            159
        //   155: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: aload           13
        //   161: iconst_1       
        //   162: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   165: aload           13
        //   167: areturn        
        //   168: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: iinc            12, 1
        //   175: aload           8
        //   177: ifnull          85
        //   180: aload_1        
        //   181: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   184: aload           8
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            248
        //   192: ifnonnull       216
        //   195: ifnull          257
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   204: athrow         
        //   205: aload_1        
        //   206: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   209: goto            216
        //   212: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   215: athrow         
        //   216: aload           4
        //   218: iload           5
        //   220: lload           6
        //   222: iconst_4       
        //   223: anewarray       Ljava/lang/Object;
        //   226: dup_x2         
        //   227: dup_x2         
        //   228: pop            
        //   229: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   232: iconst_3       
        //   233: swap           
        //   234: aastore        
        //   235: dup_x1         
        //   236: swap           
        //   237: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   240: iconst_2       
        //   241: swap           
        //   242: aastore        
        //   243: dup_x1         
        //   244: swap           
        //   245: iconst_1       
        //   246: swap           
        //   247: aastore        
        //   248: dup_x1         
        //   249: swap           
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   256: areturn        
        //   257: aconst_null    
        //   258: areturn        
        //    StackMapTable: 00 15 FF 00 40 00 07 07 00 23 07 00 11 04 07 00 32 01 04 07 00 24 00 01 07 00 30 03 FF 00 10 00 0B 07 00 23 07 00 11 04 07 00 32 01 04 07 00 24 01 07 00 88 01 01 00 00 FF 00 22 00 0C 07 00 23 07 00 11 04 07 00 32 01 04 07 00 24 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 8A 4D 07 00 30 03 4C 07 00 30 03 48 07 00 30 03 02 41 07 00 24 FA 00 02 54 07 00 30 03 46 07 00 30 43 07 00 11 FF 00 1F 00 0B 07 00 23 07 00 11 04 07 00 32 01 04 07 00 24 01 07 00 88 01 01 00 02 07 00 11 07 00 23 47 07 00 8A 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  58     64     64     68     Ljava/lang/RuntimeException;
        //  99     117    120    124    Ljava/lang/RuntimeException;
        //  110    135    138    142    Ljava/lang/RuntimeException;
        //  124    152    155    159    Ljava/lang/RuntimeException;
        //  142    168    168    172    Ljava/lang/RuntimeException;
        //  180    198    201    205    Ljava/lang/RuntimeException;
        //  195    209    212    216    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0124:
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
    
    public static Method Vulcan_M(final Object[] p0) {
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Class;
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Class;
        //    25: astore          4
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore_1       
        //    37: pop            
        //    38: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: lload_2        
        //    45: dup2           
        //    46: ldc2_w          114221959698915
        //    49: lxor           
        //    50: lstore          6
        //    52: pop2           
        //    53: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    56: astore          11
        //    58: aload           5
        //    60: ifnonnull       69
        //    63: aconst_null    
        //    64: areturn        
        //    65: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: iconst_0       
        //    70: istore          12
        //    72: aload           5
        //    74: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    77: astore          13
        //    79: aload           13
        //    81: arraylength    
        //    82: istore          14
        //    84: iconst_0       
        //    85: istore          15
        //    87: iload           15
        //    89: iload           14
        //    91: if_icmpge       204
        //    94: aload           13
        //    96: iload           15
        //    98: aaload         
        //    99: astore          16
        //   101: aload           4
        //   103: aload           11
        //   105: lload_2        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            217
        //   111: ifnonnull       215
        //   114: aload           11
        //   116: ifnonnull       148
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: ifnull          174
        //   129: goto            136
        //   132: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: aload           16
        //   138: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: aload           4
        //   150: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   153: lload_2        
        //   154: lconst_0       
        //   155: lcmp           
        //   156: iflt            175
        //   159: aload           11
        //   161: ifnonnull       175
        //   164: ifeq            196
        //   167: goto            174
        //   170: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   173: athrow         
        //   174: iload_1        
        //   175: iload           12
        //   177: iinc            12, 1
        //   180: if_icmpne       196
        //   183: aload           16
        //   185: iconst_1       
        //   186: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   189: aload           16
        //   191: areturn        
        //   192: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   195: athrow         
        //   196: iinc            15, 1
        //   199: aload           11
        //   201: ifnull          87
        //   204: aload           5
        //   206: lload_2        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            215
        //   212: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   215: aload           11
        //   217: ifnonnull       242
        //   220: ifnull          294
        //   223: goto            230
        //   226: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   229: athrow         
        //   230: aload           5
        //   232: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   235: goto            242
        //   238: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   241: athrow         
        //   242: aload           4
        //   244: iload_1        
        //   245: istore          8
        //   247: astore          9
        //   249: astore          10
        //   251: lload           6
        //   253: aload           10
        //   255: aload           9
        //   257: iload           8
        //   259: iconst_4       
        //   260: anewarray       Ljava/lang/Object;
        //   263: dup_x1         
        //   264: swap           
        //   265: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   268: iconst_3       
        //   269: swap           
        //   270: aastore        
        //   271: dup_x1         
        //   272: swap           
        //   273: iconst_2       
        //   274: swap           
        //   275: aastore        
        //   276: dup_x1         
        //   277: swap           
        //   278: iconst_1       
        //   279: swap           
        //   280: aastore        
        //   281: dup_x2         
        //   282: dup_x2         
        //   283: pop            
        //   284: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   287: iconst_0       
        //   288: swap           
        //   289: aastore        
        //   290: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   293: areturn        
        //   294: aconst_null    
        //   295: areturn        
        //    StackMapTable: 00 16 FF 00 41 00 0A 07 00 23 01 04 07 00 11 07 00 11 04 00 00 00 07 00 24 00 01 07 00 30 03 FF 00 11 00 0E 07 00 23 01 04 07 00 11 07 00 11 04 00 00 00 07 00 24 01 07 00 88 01 01 00 00 FF 00 22 00 0F 07 00 23 01 04 07 00 11 07 00 11 04 00 00 00 07 00 24 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 11 45 07 00 30 03 47 07 00 30 43 07 00 11 55 07 00 30 03 40 01 50 07 00 30 03 FA 00 07 4A 07 00 11 FF 00 01 00 0E 07 00 23 01 04 07 00 11 07 00 11 04 00 00 00 07 00 24 01 07 00 88 01 01 00 02 07 00 11 07 00 24 48 07 00 30 03 47 07 00 30 43 07 00 11 33
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  58     65     65     69     Ljava/lang/RuntimeException;
        //  101    119    122    126    Ljava/lang/RuntimeException;
        //  114    129    132    136    Ljava/lang/RuntimeException;
        //  126    141    144    148    Ljava/lang/RuntimeException;
        //  148    167    170    174    Ljava/lang/RuntimeException;
        //  175    192    192    196    Ljava/lang/RuntimeException;
        //  215    223    226    230    Ljava/lang/RuntimeException;
        //  220    235    238    242    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0126:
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
    
    public static Method Vulcan_n(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Class;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Integer;
        //    32: invokevirtual   java/lang/Integer.intValue:()I
        //    35: istore_2       
        //    36: dup            
        //    37: iconst_4       
        //    38: aaload         
        //    39: checkcast       Ljava/lang/Integer;
        //    42: invokevirtual   java/lang/Integer.intValue:()I
        //    45: istore          4
        //    47: pop            
        //    48: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    51: lload           5
        //    53: lxor           
        //    54: lstore          5
        //    56: lload           5
        //    58: dup2           
        //    59: ldc2_w          102113340638482
        //    62: lxor           
        //    63: lstore          7
        //    65: pop2           
        //    66: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    69: astore          12
        //    71: aload_1        
        //    72: ifnonnull       81
        //    75: aconst_null    
        //    76: areturn        
        //    77: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: iconst_0       
        //    82: istore          13
        //    84: aload_1        
        //    85: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    88: astore          14
        //    90: aload           14
        //    92: arraylength    
        //    93: istore          15
        //    95: iconst_0       
        //    96: istore          16
        //    98: iload           16
        //   100: iload           15
        //   102: if_icmpge       259
        //   105: aload           14
        //   107: iload           16
        //   109: aaload         
        //   110: astore          17
        //   112: aload_3        
        //   113: aload           12
        //   115: lload           5
        //   117: lconst_0       
        //   118: lcmp           
        //   119: iflt            272
        //   122: ifnonnull       270
        //   125: aload           12
        //   127: ifnonnull       159
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: ifnull          185
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: aload           17
        //   149: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   152: goto            159
        //   155: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: aload_3        
        //   160: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   163: lload           5
        //   165: lconst_0       
        //   166: lcmp           
        //   167: iflt            198
        //   170: aload           12
        //   172: ifnonnull       198
        //   175: ifeq            251
        //   178: goto            185
        //   181: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   184: athrow         
        //   185: aload           17
        //   187: invokevirtual   java/lang/reflect/Method.getParameterTypes:()[Ljava/lang/Class;
        //   190: arraylength    
        //   191: goto            198
        //   194: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   197: athrow         
        //   198: iload           4
        //   200: lload           5
        //   202: lconst_0       
        //   203: lcmp           
        //   204: iflt            235
        //   207: aload           12
        //   209: ifnonnull       235
        //   212: if_icmpne       251
        //   215: goto            222
        //   218: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   221: athrow         
        //   222: iload_2        
        //   223: iload           13
        //   225: iinc            13, 1
        //   228: goto            235
        //   231: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   234: athrow         
        //   235: if_icmpne       251
        //   238: aload           17
        //   240: iconst_1       
        //   241: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   244: aload           17
        //   246: areturn        
        //   247: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   250: athrow         
        //   251: iinc            16, 1
        //   254: aload           12
        //   256: ifnull          98
        //   259: aload_1        
        //   260: lload           5
        //   262: lconst_0       
        //   263: lcmp           
        //   264: ifle            270
        //   267: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   270: aload           12
        //   272: ifnonnull       296
        //   275: ifnull          347
        //   278: goto            285
        //   281: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   284: athrow         
        //   285: aload_1        
        //   286: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   289: goto            296
        //   292: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   295: athrow         
        //   296: aload_3        
        //   297: iload_2        
        //   298: istore          9
        //   300: astore          10
        //   302: astore          11
        //   304: lload           7
        //   306: aload           11
        //   308: aload           10
        //   310: iload           9
        //   312: iconst_4       
        //   313: anewarray       Ljava/lang/Object;
        //   316: dup_x1         
        //   317: swap           
        //   318: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   321: iconst_3       
        //   322: swap           
        //   323: aastore        
        //   324: dup_x1         
        //   325: swap           
        //   326: iconst_2       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x1         
        //   330: swap           
        //   331: iconst_1       
        //   332: swap           
        //   333: aastore        
        //   334: dup_x2         
        //   335: dup_x2         
        //   336: pop            
        //   337: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   346: areturn        
        //   347: aconst_null    
        //   348: areturn        
        //    StackMapTable: 00 1B FF 00 4D 00 0B 07 00 23 07 00 11 01 07 00 11 01 04 04 00 00 00 07 00 24 00 01 07 00 30 03 FF 00 10 00 0F 07 00 23 07 00 11 01 07 00 11 01 04 04 00 00 00 07 00 24 01 07 00 88 01 01 00 00 FF 00 22 00 10 07 00 23 07 00 11 01 07 00 11 01 04 04 00 00 00 07 00 24 01 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 11 45 07 00 30 03 47 07 00 30 43 07 00 11 55 07 00 30 03 48 07 00 30 43 01 53 07 00 30 03 48 07 00 30 FF 00 03 00 10 07 00 23 07 00 11 01 07 00 11 01 04 04 00 00 00 07 00 24 01 07 00 88 01 01 07 00 8A 00 02 01 01 4B 07 00 30 03 FA 00 07 4A 07 00 11 FF 00 01 00 0F 07 00 23 07 00 11 01 07 00 11 01 04 04 00 00 00 07 00 24 01 07 00 88 01 01 00 02 07 00 11 07 00 24 48 07 00 30 03 46 07 00 30 43 07 00 11 32
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  71     77     77     81     Ljava/lang/RuntimeException;
        //  112    130    133    137    Ljava/lang/RuntimeException;
        //  125    140    143    147    Ljava/lang/RuntimeException;
        //  137    152    155    159    Ljava/lang/RuntimeException;
        //  159    178    181    185    Ljava/lang/RuntimeException;
        //  175    191    194    198    Ljava/lang/RuntimeException;
        //  198    215    218    222    Ljava/lang/RuntimeException;
        //  212    228    231    235    Ljava/lang/RuntimeException;
        //  235    247    247    251    Ljava/lang/RuntimeException;
        //  270    278    281    285    Ljava/lang/RuntimeException;
        //  275    289    292    296    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0137:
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
    
    public static Method Vulcan_R(final Object[] p0) {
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
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Class;
        //    21: astore_2       
        //    22: dup            
        //    23: iconst_3       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore          4
        //    33: pop            
        //    34: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    37: lload           4
        //    39: lxor           
        //    40: lstore          4
        //    42: lload           4
        //    44: dup2           
        //    45: ldc2_w          114221959698915
        //    48: lxor           
        //    49: lstore          6
        //    51: pop2           
        //    52: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    55: astore          8
        //    57: aload_3        
        //    58: aload           8
        //    60: ifnonnull       80
        //    63: ifnonnull       79
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aconst_null    
        //    74: areturn        
        //    75: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload_3        
        //    80: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    83: astore          9
        //    85: aload           9
        //    87: arraylength    
        //    88: istore          10
        //    90: iconst_0       
        //    91: istore          11
        //    93: iload           11
        //    95: iload           10
        //    97: if_icmpge       235
        //   100: aload           9
        //   102: iload           11
        //   104: aaload         
        //   105: astore          12
        //   107: aload           8
        //   109: lload           4
        //   111: lconst_0       
        //   112: lcmp           
        //   113: iflt            232
        //   116: ifnonnull       230
        //   119: aload           12
        //   121: aload           8
        //   123: ifnonnull       307
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   136: aload_1        
        //   137: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   140: ifeq            227
        //   143: goto            150
        //   146: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_2        
        //   151: lload           4
        //   153: lconst_0       
        //   154: lcmp           
        //   155: iflt            204
        //   158: aload           8
        //   160: ifnonnull       204
        //   163: goto            170
        //   166: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: ifnull          211
        //   173: goto            180
        //   176: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   179: athrow         
        //   180: aload           12
        //   182: aload           8
        //   184: ifnonnull       226
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   197: goto            204
        //   200: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: aload_2        
        //   205: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   208: ifeq            227
        //   211: aload           12
        //   213: iconst_1       
        //   214: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   217: aload           12
        //   219: goto            226
        //   222: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   225: athrow         
        //   226: areturn        
        //   227: iinc            11, 1
        //   230: aload           8
        //   232: ifnull          93
        //   235: aload_3        
        //   236: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   239: aload           8
        //   241: lload           4
        //   243: lconst_0       
        //   244: lcmp           
        //   245: iflt            299
        //   248: ifnonnull       272
        //   251: ifnull          308
        //   254: goto            261
        //   257: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: aload_3        
        //   262: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   265: goto            272
        //   268: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   271: athrow         
        //   272: aload_1        
        //   273: aload_2        
        //   274: lload           6
        //   276: iconst_4       
        //   277: anewarray       Ljava/lang/Object;
        //   280: dup_x2         
        //   281: dup_x2         
        //   282: pop            
        //   283: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   286: iconst_3       
        //   287: swap           
        //   288: aastore        
        //   289: dup_x1         
        //   290: swap           
        //   291: iconst_2       
        //   292: swap           
        //   293: aastore        
        //   294: dup_x1         
        //   295: swap           
        //   296: iconst_1       
        //   297: swap           
        //   298: aastore        
        //   299: dup_x1         
        //   300: swap           
        //   301: iconst_0       
        //   302: swap           
        //   303: aastore        
        //   304: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   307: areturn        
        //   308: aconst_null    
        //   309: areturn        
        //    StackMapTable: 00 20 FF 00 45 00 07 07 00 23 07 00 32 07 00 11 07 00 11 04 04 07 00 24 00 01 07 00 30 03 41 07 00 30 03 40 07 00 11 FE 00 0C 07 00 88 01 01 FF 00 23 00 0B 07 00 23 07 00 32 07 00 11 07 00 11 04 04 07 00 24 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 8A 4C 07 00 30 03 4F 07 00 30 43 07 00 11 45 07 00 30 03 49 07 00 30 43 07 00 8A 45 07 00 30 43 07 00 11 06 4A 07 00 30 43 07 00 8A 00 02 41 07 00 24 FA 00 02 55 07 00 30 03 46 07 00 30 43 07 00 11 FF 00 1A 00 0A 07 00 23 07 00 32 07 00 11 07 00 11 04 04 07 00 24 07 00 88 01 01 00 02 07 00 11 07 00 23 47 07 00 8A 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  57     66     69     73     Ljava/lang/RuntimeException;
        //  63     75     75     79     Ljava/lang/RuntimeException;
        //  107    126    129    133    Ljava/lang/RuntimeException;
        //  119    143    146    150    Ljava/lang/RuntimeException;
        //  133    163    166    170    Ljava/lang/RuntimeException;
        //  150    173    176    180    Ljava/lang/RuntimeException;
        //  170    187    190    194    Ljava/lang/RuntimeException;
        //  180    197    200    204    Ljava/lang/RuntimeException;
        //  204    219    222    226    Ljava/lang/RuntimeException;
        //  235    254    257    261    Ljava/lang/RuntimeException;
        //  251    265    268    272    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0133:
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
    
    public static Method Vulcan_o(final Object[] p0) {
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Class;
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Class;
        //    32: astore          4
        //    34: pop            
        //    35: getstatic       io/github/repooper/packetevents/utils/reflection/Reflection.a:J
        //    38: lload_2        
        //    39: lxor           
        //    40: lstore_2       
        //    41: lload_2        
        //    42: dup2           
        //    43: ldc2_w          114221959698915
        //    46: lxor           
        //    47: lstore          6
        //    49: pop2           
        //    50: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_A:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          11
        //    55: aload           5
        //    57: aload           11
        //    59: ifnonnull       80
        //    62: ifnonnull       78
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aconst_null    
        //    73: areturn        
        //    74: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload           5
        //    80: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    83: astore          12
        //    85: aload           12
        //    87: arraylength    
        //    88: istore          13
        //    90: iconst_0       
        //    91: istore          14
        //    93: iload           14
        //    95: iload           13
        //    97: if_icmpge       235
        //   100: aload           12
        //   102: iload           14
        //   104: aaload         
        //   105: astore          15
        //   107: aload           11
        //   109: lload_2        
        //   110: lconst_0       
        //   111: lcmp           
        //   112: ifle            232
        //   115: ifnonnull       230
        //   118: aload           15
        //   120: aload           11
        //   122: ifnonnull       315
        //   125: goto            132
        //   128: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   131: athrow         
        //   132: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   135: aload_1        
        //   136: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   139: ifeq            227
        //   142: goto            149
        //   145: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   148: athrow         
        //   149: aload           4
        //   151: lload_2        
        //   152: lconst_0       
        //   153: lcmp           
        //   154: ifle            203
        //   157: aload           11
        //   159: ifnonnull       203
        //   162: goto            169
        //   165: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   168: athrow         
        //   169: ifnull          211
        //   172: goto            179
        //   175: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   178: athrow         
        //   179: aload           15
        //   181: aload           11
        //   183: ifnonnull       226
        //   186: goto            193
        //   189: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   192: athrow         
        //   193: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   196: goto            203
        //   199: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   202: athrow         
        //   203: aload           4
        //   205: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   208: ifeq            227
        //   211: aload           15
        //   213: iconst_1       
        //   214: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   217: aload           15
        //   219: goto            226
        //   222: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   225: athrow         
        //   226: areturn        
        //   227: iinc            14, 1
        //   230: aload           11
        //   232: ifnull          93
        //   235: aload           5
        //   237: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   240: aload           11
        //   242: ifnonnull       267
        //   245: ifnull          316
        //   248: goto            255
        //   251: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   254: athrow         
        //   255: aload           5
        //   257: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   260: goto            267
        //   263: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: aload_1        
        //   268: aload           4
        //   270: astore          8
        //   272: astore          9
        //   274: astore          10
        //   276: lload           6
        //   278: aload           10
        //   280: aload           9
        //   282: aload           8
        //   284: iconst_4       
        //   285: anewarray       Ljava/lang/Object;
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_3       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_2       
        //   296: swap           
        //   297: aastore        
        //   298: dup_x1         
        //   299: swap           
        //   300: iconst_1       
        //   301: swap           
        //   302: aastore        
        //   303: dup_x2         
        //   304: dup_x2         
        //   305: pop            
        //   306: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   309: iconst_0       
        //   310: swap           
        //   311: aastore        
        //   312: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   315: areturn        
        //   316: aconst_null    
        //   317: areturn        
        //    StackMapTable: 00 1F FF 00 44 00 0A 07 00 23 07 00 32 04 07 00 11 07 00 11 04 00 00 00 07 00 24 00 01 07 00 30 03 41 07 00 30 03 41 07 00 11 FE 00 0C 07 00 88 01 01 FF 00 22 00 0E 07 00 23 07 00 32 04 07 00 11 07 00 11 04 00 00 00 07 00 24 07 00 88 01 01 07 00 8A 00 01 07 00 30 43 07 00 8A 4C 07 00 30 03 4F 07 00 30 43 07 00 11 45 07 00 30 03 49 07 00 30 43 07 00 8A 45 07 00 30 43 07 00 11 07 4A 07 00 30 43 07 00 8A 00 02 41 07 00 24 FA 00 02 4F 07 00 30 03 47 07 00 30 43 07 00 11 6F 07 00 8A 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     65     68     72     Ljava/lang/RuntimeException;
        //  62     74     74     78     Ljava/lang/RuntimeException;
        //  107    125    128    132    Ljava/lang/RuntimeException;
        //  118    142    145    149    Ljava/lang/RuntimeException;
        //  132    162    165    169    Ljava/lang/RuntimeException;
        //  149    172    175    179    Ljava/lang/RuntimeException;
        //  169    186    189    193    Ljava/lang/RuntimeException;
        //  179    196    199    203    Ljava/lang/RuntimeException;
        //  203    219    222    226    Ljava/lang/RuntimeException;
        //  235    248    251    255    Ljava/lang/RuntimeException;
        //  245    260    263    267    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0132:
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
    
    @Vulcan_Qh
    public static Class Vulcan_K(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a(s));
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static void Vulcan_E(final AbstractCheck[] vulcan_M) {
        Reflection.Vulcan_M = vulcan_M;
    }
    
    public static AbstractCheck[] Vulcan_A() {
        return Reflection.Vulcan_M;
    }
    
    static {
        a = Vulcan_a.a(-6601502817938272782L, 6551094739689757710L, MethodHandles.lookup().lookupClass()).a(179421014524213L);
        if (Vulcan_A() != null) {
            Vulcan_E(new AbstractCheck[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
