// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;

public class Vulcan_Nv
{
    private static final long a;
    private static final String[] b;
    
    public static Field Vulcan_N(final Object[] array) {
        final Class clazz = (Class)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_Nv.a ^ (long)array[2];
        final long value = n ^ 0x5F2BE81AA2L;
        final Field vulcan_B = Vulcan_B(new Object[] { clazz, new Long(n ^ 0x66D02C7E6BEBL), s, new Boolean(false) });
        Vulcan__r.Vulcan_u(new Object[] { new Long(value), vulcan_B });
        return vulcan_B;
    }
    
    public static Field Vulcan_B(final Object[] p0) {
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
        //    18: lstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore_1       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore          5
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_Nv.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: lload_2        
        //    45: dup2           
        //    46: ldc2_w          105553830380930
        //    49: lxor           
        //    50: lstore          6
        //    52: pop2           
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    56: astore          8
        //    58: aload           4
        //    60: ifnonnull       80
        //    63: new             Ljava/lang/IllegalArgumentException;
        //    66: dup            
        //    67: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    70: iconst_0       
        //    71: aaload         
        //    72: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    75: athrow         
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    79: athrow         
        //    80: aload_1        
        //    81: ifnonnull       101
        //    84: new             Ljava/lang/IllegalArgumentException;
        //    87: dup            
        //    88: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    91: iconst_3       
        //    92: aaload         
        //    93: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    96: athrow         
        //    97: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   100: athrow         
        //   101: aload           4
        //   103: astore          9
        //   105: aload           9
        //   107: ifnull          211
        //   110: aload           9
        //   112: aload_1        
        //   113: dup2           
        //   114: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   117: swap           
        //   118: pop            
        //   119: invokevirtual   java/lang/Class.getDeclaredField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   122: astore          10
        //   124: aload           10
        //   126: aload           8
        //   128: ifnull          196
        //   131: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   134: invokestatic    java/lang/reflect/Modifier.isPublic:(I)Z
        //   137: ifne            194
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   146: athrow         
        //   147: iload           5
        //   149: ifeq            183
        //   152: goto            159
        //   155: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   158: athrow         
        //   159: aload           10
        //   161: lload_2        
        //   162: lconst_0       
        //   163: lcmp           
        //   164: iflt            196
        //   167: iconst_1       
        //   168: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   171: aload           8
        //   173: ifnonnull       194
        //   176: goto            183
        //   179: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   182: athrow         
        //   183: aload           8
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: ifle            208
        //   191: ifnonnull       199
        //   194: aload           10
        //   196: areturn        
        //   197: astore          10
        //   199: aload           9
        //   201: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   204: astore          9
        //   206: aload           8
        //   208: ifnonnull       105
        //   211: aconst_null    
        //   212: astore          9
        //   214: lload           6
        //   216: aload           4
        //   218: iconst_2       
        //   219: anewarray       Ljava/lang/Object;
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_1       
        //   225: swap           
        //   226: aastore        
        //   227: dup_x2         
        //   228: dup_x2         
        //   229: pop            
        //   230: new             Ljava/lang/Long;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokespecial   java/lang/Long.<init>:(J)V
        //   239: iconst_0       
        //   240: swap           
        //   241: aastore        
        //   242: invokestatic    ac/vulcan/anticheat/Vulcan_H.Vulcan_z:([Ljava/lang/Object;)Ljava/util/List;
        //   245: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   250: astore          10
        //   252: aload           10
        //   254: invokeinterface java/util/Iterator.hasNext:()Z
        //   259: ifeq            396
        //   262: aload           10
        //   264: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   269: checkcast       Ljava/lang/Class;
        //   272: aload_1        
        //   273: dup2           
        //   274: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   277: swap           
        //   278: pop            
        //   279: invokevirtual   java/lang/Class.getField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   282: astore          11
        //   284: aload           9
        //   286: lload_2        
        //   287: lconst_0       
        //   288: lcmp           
        //   289: ifle            398
        //   292: aload           8
        //   294: lload_2        
        //   295: lconst_0       
        //   296: lcmp           
        //   297: iflt            305
        //   300: ifnull          398
        //   303: aload           8
        //   305: ifnull          384
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   314: athrow         
        //   315: ifnull          382
        //   318: goto            325
        //   321: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   324: athrow         
        //   325: new             Ljava/lang/IllegalArgumentException;
        //   328: dup            
        //   329: new             Ljava/lang/StringBuffer;
        //   332: dup            
        //   333: invokespecial   java/lang/StringBuffer.<init>:()V
        //   336: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //   339: bipush          7
        //   341: aaload         
        //   342: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   345: aload_1        
        //   346: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   349: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //   352: iconst_2       
        //   353: aaload         
        //   354: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   357: aload           4
        //   359: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   362: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //   365: bipush          20
        //   367: aaload         
        //   368: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   371: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   374: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   377: athrow         
        //   378: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   381: athrow         
        //   382: aload           11
        //   384: astore          9
        //   386: goto            252
        //   389: astore          11
        //   391: aload           8
        //   393: ifnonnull       252
        //   396: aload           9
        //   398: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  147    176    179    183    Ljava/lang/NoSuchFieldException;
        //  131    152    155    159    Ljava/lang/NoSuchFieldException;
        //  124    140    143    147    Ljava/lang/NoSuchFieldException;
        //  80     97     97     101    Ljava/lang/NoSuchFieldException;
        //  58     76     76     80     Ljava/lang/NoSuchFieldException;
        //  110    183    197    199    Ljava/lang/NoSuchFieldException;
        //  194    196    197    199    Ljava/lang/NoSuchFieldException;
        //  315    378    378    382    Ljava/lang/NoSuchFieldException;
        //  303    318    321    325    Ljava/lang/NoSuchFieldException;
        //  284    308    311    315    Ljava/lang/NoSuchFieldException;
        //  262    386    389    396    Ljava/lang/NoSuchFieldException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0147:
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
    
    public static Field Vulcan__(final Object[] array) {
        return Vulcan_P(new Object[] { array[0], array[1], new Long(Vulcan_Nv.a ^ (long)array[2] ^ 0x2B5F79F2BECDL), new Boolean(false) });
    }
    
    public static Field Vulcan_P(final Object[] p0) {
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
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Boolean;
        //    32: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    35: istore_3       
        //    36: pop            
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_Nv.a:J
        //    40: lload           4
        //    42: lxor           
        //    43: lstore          4
        //    45: lload           4
        //    47: dup2           
        //    48: ldc2_w          112005306557444
        //    51: lxor           
        //    52: lstore          6
        //    54: pop2           
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    58: astore          8
        //    60: aload_1        
        //    61: ifnonnull       82
        //    64: new             Ljava/lang/IllegalArgumentException;
        //    67: dup            
        //    68: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    71: bipush          6
        //    73: aaload         
        //    74: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    77: athrow         
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    81: athrow         
        //    82: aload_2        
        //    83: ifnonnull       104
        //    86: new             Ljava/lang/IllegalArgumentException;
        //    89: dup            
        //    90: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    93: bipush          11
        //    95: aaload         
        //    96: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    99: athrow         
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   103: athrow         
        //   104: aload_1        
        //   105: aload_2        
        //   106: dup2           
        //   107: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   110: swap           
        //   111: pop            
        //   112: invokevirtual   java/lang/Class.getDeclaredField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   115: astore          9
        //   117: aload           9
        //   119: aload           8
        //   121: lload           4
        //   123: lconst_0       
        //   124: lcmp           
        //   125: iflt            152
        //   128: ifnull          210
        //   131: lload           6
        //   133: iconst_2       
        //   134: anewarray       Ljava/lang/Object;
        //   137: dup_x2         
        //   138: dup_x2         
        //   139: pop            
        //   140: new             Ljava/lang/Long;
        //   143: dup_x2         
        //   144: dup_x2         
        //   145: pop            
        //   146: invokespecial   java/lang/Long.<init>:(J)V
        //   149: iconst_1       
        //   150: swap           
        //   151: aastore        
        //   152: dup_x1         
        //   153: swap           
        //   154: iconst_0       
        //   155: swap           
        //   156: aastore        
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_b:([Ljava/lang/Object;)Z
        //   160: ifne            208
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   169: athrow         
        //   170: iload_3        
        //   171: ifeq            206
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   180: athrow         
        //   181: aload           9
        //   183: lload           4
        //   185: lconst_0       
        //   186: lcmp           
        //   187: iflt            210
        //   190: iconst_1       
        //   191: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   194: aload           8
        //   196: ifnonnull       208
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   205: athrow         
        //   206: aconst_null    
        //   207: areturn        
        //   208: aload           9
        //   210: areturn        
        //   211: astore          9
        //   213: aconst_null    
        //   214: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  170    199    202    206    Ljava/lang/NoSuchFieldException;
        //  131    174    177    181    Ljava/lang/NoSuchFieldException;
        //  117    163    166    170    Ljava/lang/NoSuchFieldException;
        //  82     100    100    104    Ljava/lang/NoSuchFieldException;
        //  60     78     78     82     Ljava/lang/NoSuchFieldException;
        //  104    207    211    215    Ljava/lang/NoSuchFieldException;
        //  208    210    211    215    Ljava/lang/NoSuchFieldException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0152:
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
    
    public static Object Vulcan_R(final Object[] array) {
        return Vulcan_z(new Object[] { array[1], new Boolean(false), new Long(Vulcan_Nv.a ^ (long)array[0] ^ 0x788DC617A51L) });
    }
    
    public static Object Vulcan_z(final Object[] array) {
        final Field field = (Field)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = Vulcan_Nv.a ^ (long)array[2] ^ 0x3F4A56CA4416L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Label_0106: {
            Object o = null;
            Label_0085: {
                Label_0066: {
                    Field field2;
                    try {
                        final Object vulcan_X;
                        field2 = (Field)(o = (vulcan_X = field));
                        if (vulcan_B == null) {
                            break Label_0085;
                        }
                        if (field2 == null) {
                            break Label_0066;
                        }
                        break Label_0066;
                    }
                    catch (final IllegalAccessException ex) {
                        throw a(ex);
                    }
                    try {
                        if (field2 == null) {
                            throw new IllegalArgumentException(Vulcan_Nv.b[18]);
                        }
                    }
                    catch (final IllegalAccessException ex2) {
                        throw a(ex2);
                    }
                }
                Object vulcan_X = o = field;
                try {
                    if (vulcan_B == null) {
                        return vulcan_X;
                    }
                    final int n2 = ((Field)o).getModifiers();
                    final boolean b = Modifier.isStatic(n2);
                    if (!b) {
                        break Label_0106;
                    }
                    return Vulcan_X(new Object[] { field, null, new Boolean(booleanValue), new Long(n) });
                }
                catch (final IllegalAccessException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final int n2 = ((Field)o).getModifiers();
                final boolean b = Modifier.isStatic(n2);
                if (!b) {
                    throw new IllegalArgumentException(Vulcan_Nv.b[15] + field.getName() + Vulcan_Nv.b[1]);
                }
            }
            catch (final IllegalAccessException ex4) {
                throw a(ex4);
            }
        }
        return Vulcan_X(new Object[] { field, null, new Boolean(booleanValue), new Long(n) });
    }
    
    public static Object Vulcan_K(final Object[] array) {
        return Vulcan_S(new Object[] { new Long(Vulcan_Nv.a ^ (long)array[2] ^ 0x562ECBFD4D08L), array[0], array[1], new Boolean(false) });
    }
    
    public static Object Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final Class obj = (Class)array[1];
        final String str = (String)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan_Nv.a ^ longValue;
        final long n2 = n ^ 0x3A1BEF762B5FL;
        final long value = n ^ 0x23B2DC9BD884L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        final Field vulcan_B2 = Vulcan_B(new Object[] { obj, new Long(value), str, new Boolean(booleanValue) });
        final String[] array2 = vulcan_B;
        Label_0136: {
            Field field;
            try {
                final Object vulcan_z;
                field = (Field)(vulcan_z = vulcan_B2);
                if (array2 == null) {
                    return vulcan_z;
                }
                if (field == null) {
                    break Label_0136;
                }
                return Vulcan_z(new Object[] { vulcan_B2, new Boolean(false), new Long(n2) });
            }
            catch (final IllegalAccessException ex) {
                throw a(ex);
            }
            try {
                if (field == null) {
                    throw new IllegalArgumentException(Vulcan_Nv.b[12] + str + Vulcan_Nv.b[4] + obj);
                }
            }
            catch (final IllegalAccessException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_z(new Object[] { vulcan_B2, new Boolean(false), new Long(n2) });
    }
    
    public static Object Vulcan_F(final Object[] array) {
        return Vulcan_s(new Object[] { array[0], new Long(Vulcan_Nv.a ^ (long)array[2] ^ 0x25A1C928FB33L), array[1], new Boolean(false) });
    }
    
    public static Object Vulcan_s(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan_Nv.a ^ longValue;
        final long n2 = n ^ 0x6E4F8A0BF7FCL;
        final long value = n ^ 0x23101BCED8C4L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        final Field vulcan_P = Vulcan_P(new Object[] { clazz, str, new Long(value), new Boolean(booleanValue) });
        final String[] array2 = vulcan_B;
        Label_0134: {
            Field field;
            try {
                final Object vulcan_z;
                field = (Field)(vulcan_z = vulcan_P);
                if (array2 == null) {
                    return vulcan_z;
                }
                if (field == null) {
                    break Label_0134;
                }
                return Vulcan_z(new Object[] { vulcan_P, new Boolean(false), new Long(n2) });
            }
            catch (final IllegalAccessException ex) {
                throw a(ex);
            }
            try {
                if (field == null) {
                    throw new IllegalArgumentException(Vulcan_Nv.b[5] + clazz.getName() + "." + str);
                }
            }
            catch (final IllegalAccessException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_z(new Object[] { vulcan_P, new Boolean(false), new Long(n2) });
    }
    
    public static Object Vulcan_O(final Object[] array) {
        return Vulcan_X(new Object[] { array[1], array[2], new Boolean(false), new Long(Vulcan_Nv.a ^ (long)array[0] ^ 0x3935F967F4ADL) });
    }
    
    public static Object Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/reflect/Field;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore_3       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Boolean;
        //    22: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    25: istore          5
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Long;
        //    33: invokevirtual   java/lang/Long.longValue:()J
        //    36: lstore_1       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_Nv.a:J
        //    41: lload_1        
        //    42: lxor           
        //    43: lstore_1       
        //    44: lload_1        
        //    45: dup2           
        //    46: ldc2_w          70834256463492
        //    49: lxor           
        //    50: lstore          6
        //    52: pop2           
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    56: astore          8
        //    58: aload           4
        //    60: ifnonnull       81
        //    63: new             Ljava/lang/IllegalArgumentException;
        //    66: dup            
        //    67: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    70: bipush          18
        //    72: aaload         
        //    73: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    76: athrow         
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    80: athrow         
        //    81: iload           5
        //    83: lload_1        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: ifle            128
        //    89: aload           8
        //    91: ifnull          128
        //    94: ifeq            155
        //    97: goto            104
        //   100: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   103: athrow         
        //   104: aload           4
        //   106: aload           8
        //   108: ifnull          164
        //   111: goto            118
        //   114: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   117: athrow         
        //   118: invokevirtual   java/lang/reflect/Field.isAccessible:()Z
        //   121: goto            128
        //   124: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   127: athrow         
        //   128: ifne            155
        //   131: aload           4
        //   133: iconst_1       
        //   134: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   137: aload           8
        //   139: lload_1        
        //   140: lconst_0       
        //   141: lcmp           
        //   142: iflt            201
        //   145: ifnonnull       195
        //   148: goto            155
        //   151: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   154: athrow         
        //   155: aload           4
        //   157: goto            164
        //   160: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   163: athrow         
        //   164: lload           6
        //   166: dup2_x1        
        //   167: pop2           
        //   168: iconst_2       
        //   169: anewarray       Ljava/lang/Object;
        //   172: dup_x1         
        //   173: swap           
        //   174: iconst_1       
        //   175: swap           
        //   176: aastore        
        //   177: dup_x2         
        //   178: dup_x2         
        //   179: pop            
        //   180: new             Ljava/lang/Long;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: invokespecial   java/lang/Long.<init>:(J)V
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_u:([Ljava/lang/Object;)V
        //   195: aload           4
        //   197: aload_3        
        //   198: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   201: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  58     77     77     81     Ljava/lang/IllegalAccessException;
        //  81     97     100    104    Ljava/lang/IllegalAccessException;
        //  94     111    114    118    Ljava/lang/IllegalAccessException;
        //  104    121    124    128    Ljava/lang/IllegalAccessException;
        //  128    148    151    155    Ljava/lang/IllegalAccessException;
        //  131    157    160    164    Ljava/lang/IllegalAccessException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0104:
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
    
    public static Object Vulcan_e(final Object[] array) {
        return Vulcan_V(new Object[] { array[1], new Long(Vulcan_Nv.a ^ (long)array[0] ^ 0x206F4E903798L), array[2], new Boolean(false) });
    }
    
    public static Object Vulcan_V(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan_Nv.a ^ longValue;
        final long value = n ^ 0x2828E98BF20L;
        final long n2 = n ^ 0x1D5412D8FC40L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Object o3 = null;
        Label_0099: {
            Label_0080: {
                Object o2;
                try {
                    o2 = (o3 = o);
                    if (vulcan_B == null) {
                        break Label_0099;
                    }
                    if (o2 == null) {
                        break Label_0080;
                    }
                    break Label_0080;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (o2 == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[9]);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            o3 = o;
        }
        final Class<?> class1 = o3.getClass();
        final Field vulcan_B2 = Vulcan_B(new Object[] { class1, new Long(value), str, new Boolean(booleanValue) });
        Label_0175: {
            Field field;
            try {
                final Object vulcan_O;
                field = (Field)(vulcan_O = vulcan_B2);
                if (vulcan_B == null) {
                    return vulcan_O;
                }
                if (field == null) {
                    break Label_0175;
                }
                return Vulcan_O(new Object[] { new Long(n2), vulcan_B2, o });
            }
            catch (final IllegalAccessException ex3) {
                throw a(ex3);
            }
            try {
                if (field == null) {
                    throw new IllegalArgumentException(Vulcan_Nv.b[17] + str + Vulcan_Nv.b[14] + class1);
                }
            }
            catch (final IllegalAccessException ex4) {
                throw a(ex4);
            }
        }
        return Vulcan_O(new Object[] { new Long(n2), vulcan_B2, o });
    }
    
    public static Object Vulcan_g(final Object[] array) {
        return Vulcan_i(new Object[] { array[1], new Long(Vulcan_Nv.a ^ (long)array[0] ^ 0x756F487537E2L), array[2], new Boolean(false) });
    }
    
    public static Object Vulcan_i(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan_Nv.a ^ longValue;
        final long value = n ^ 0x5D475DCF8020L;
        final long n2 = n ^ 0x166763A71FA3L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Object o3 = null;
        Label_0102: {
            Label_0082: {
                Object o2;
                try {
                    o2 = (o3 = o);
                    if (vulcan_B == null) {
                        break Label_0102;
                    }
                    if (o2 == null) {
                        break Label_0082;
                    }
                    break Label_0082;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (o2 == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[19]);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            o3 = o;
        }
        final Class<?> class1 = o3.getClass();
        final Field vulcan_P = Vulcan_P(new Object[] { class1, str, new Long(value), new Boolean(booleanValue) });
        Label_0178: {
            Field field;
            try {
                final Object vulcan_O;
                field = (Field)(vulcan_O = vulcan_P);
                if (vulcan_B == null) {
                    return vulcan_O;
                }
                if (field == null) {
                    break Label_0178;
                }
                return Vulcan_O(new Object[] { new Long(n2), vulcan_P, o });
            }
            catch (final IllegalAccessException ex3) {
                throw a(ex3);
            }
            try {
                if (field == null) {
                    throw new IllegalArgumentException(Vulcan_Nv.b[5] + class1.getName() + "." + str);
                }
            }
            catch (final IllegalAccessException ex4) {
                throw a(ex4);
            }
        }
        return Vulcan_O(new Object[] { new Long(n2), vulcan_P, o });
    }
    
    public static void Vulcan_U(final Object[] array) {
        Vulcan_T(new Object[] { array[0], new Long(Vulcan_Nv.a ^ (long)array[2] ^ 0x54F3818B0A3EL), array[1], new Boolean(false) });
    }
    
    public static void Vulcan_T(final Object[] array) {
        final Field field = (Field)array[0];
        final long longValue = (long)array[1];
        final Object o = array[2];
        final boolean booleanValue = (boolean)array[3];
        final long n = Vulcan_Nv.a ^ longValue;
        final long n2 = n ^ 0x78E26BD68B3L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Field field4 = null;
        Object[] array4 = null;
        Object[] array3 = null;
        Label_0223: {
            Label_0172: {
                Label_0122: {
                    Field field3 = null;
                    Label_0095: {
                        Label_0075: {
                            Field field2;
                            try {
                                field2 = (field3 = (field4 = field));
                                if (vulcan_B == null) {
                                    break Label_0095;
                                }
                                if (field2 == null) {
                                    break Label_0075;
                                }
                                break Label_0075;
                            }
                            catch (final IllegalAccessException ex) {
                                throw a(ex);
                            }
                            try {
                                if (field2 == null) {
                                    throw new IllegalArgumentException(Vulcan_Nv.b[8]);
                                }
                            }
                            catch (final IllegalAccessException ex2) {
                                throw a(ex2);
                            }
                        }
                        field4 = (field3 = field);
                        try {
                            final Object[] array2 = array3 = (array4 = vulcan_B);
                            if (n <= 0L) {
                                break Label_0223;
                            }
                            if (array2 == null) {
                                break Label_0172;
                            }
                            final int n3 = field3.getModifiers();
                            final boolean b = Modifier.isStatic(n3);
                            if (!b) {
                                break Label_0122;
                            }
                            break Label_0122;
                        }
                        catch (final IllegalAccessException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        final int n3 = field3.getModifiers();
                        final boolean b = Modifier.isStatic(n3);
                        if (!b) {
                            throw new IllegalArgumentException(Vulcan_Nv.b[13] + field.getName() + Vulcan_Nv.b[10]);
                        }
                    }
                    catch (final IllegalAccessException ex4) {
                        throw a(ex4);
                    }
                }
                field4 = field;
            }
            final long value = n2;
            final Object o2 = null;
            final Object o3 = o;
            final boolean value2 = booleanValue;
            final Object[] array5 = array3 = (array4 = new Object[5]);
            array5[4] = new Boolean(value2);
            array5[3] = o3;
            array5[2] = o2;
            array5[1] = new Long(value);
        }
        array3[0] = field4;
        Vulcan_b(array4);
    }
    
    public static void Vulcan_Z(final Object[] array) {
        Vulcan_i(new Object[] { array[0], array[1], array[2], new Long(Vulcan_Nv.a ^ (long)array[3] ^ 0x5AEB14DEC813L), new Boolean(false) });
    }
    
    public static void Vulcan_i(final Object[] array) {
        final Class obj = (Class)array[0];
        final String str = (String)array[1];
        final Object o = array[2];
        final long longValue = (long)array[3];
        final boolean booleanValue = (boolean)array[4];
        final long n = Vulcan_Nv.a ^ longValue;
        final long value = n ^ 0x59DBAEFCBFCAL;
        final long value2 = n ^ 0x174D51482D35L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        final Field vulcan_B2 = Vulcan_B(new Object[] { obj, new Long(value), str, new Boolean(booleanValue) });
        final String[] array2 = vulcan_B;
        Field field2 = null;
        Label_0193: {
            Label_0142: {
                Field field;
                try {
                    field = (field2 = vulcan_B2);
                    if (array2 == null) {
                        break Label_0193;
                    }
                    if (field == null) {
                        break Label_0142;
                    }
                    break Label_0142;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (field == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[17] + str + Vulcan_Nv.b[14] + obj);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            field2 = vulcan_B2;
        }
        Vulcan_U(new Object[] { field2, o, new Long(value2) });
    }
    
    public static void Vulcan_h(final Object[] array) {
        Vulcan_e(new Object[] { array[0], new Long(Vulcan_Nv.a ^ (long)array[1] ^ 0xF23AC8ED7D9L), array[2], array[3], new Boolean(false) });
    }
    
    public static void Vulcan_e(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final Object o = array[3];
        final boolean booleanValue = (boolean)array[4];
        final long n = Vulcan_Nv.a ^ longValue;
        final long value = n ^ 0x391533AC966CL;
        final long value2 = n ^ 0x19366D6B4B9L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        final Field vulcan_P = Vulcan_P(new Object[] { clazz, str, new Long(value2), new Boolean(booleanValue) });
        final String[] array2 = vulcan_B;
        Field field2 = null;
        Label_0194: {
            Label_0144: {
                Field field;
                try {
                    field = (field2 = vulcan_P);
                    if (array2 == null) {
                        break Label_0194;
                    }
                    if (field == null) {
                        break Label_0144;
                    }
                    break Label_0144;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (field == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[5] + clazz.getName() + "." + str);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            field2 = vulcan_P;
        }
        Vulcan_V(new Object[] { field2, new Long(value), null, o });
    }
    
    public static void Vulcan_V(final Object[] array) {
        Vulcan_b(new Object[] { array[0], new Long(Vulcan_Nv.a ^ (long)array[1] ^ 0x7A9008992F84L), array[2], array[3], new Boolean(false) });
    }
    
    public static void Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/reflect/Field;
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
        //    22: checkcast       Ljava/lang/Object;
        //    25: astore_3       
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Object;
        //    32: astore          5
        //    34: dup            
        //    35: iconst_4       
        //    36: aaload         
        //    37: checkcast       Ljava/lang/Boolean;
        //    40: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    43: istore          6
        //    45: pop            
        //    46: getstatic       ac/vulcan/anticheat/Vulcan_Nv.a:J
        //    49: lload_1        
        //    50: lxor           
        //    51: lstore_1       
        //    52: lload_1        
        //    53: dup2           
        //    54: ldc2_w          123626210566395
        //    57: lxor           
        //    58: lstore          7
        //    60: pop2           
        //    61: invokestatic    ac/vulcan/anticheat/Vulcan_N.Vulcan_B:()[Ljava/lang/String;
        //    64: astore          9
        //    66: aload           4
        //    68: ifnonnull       89
        //    71: new             Ljava/lang/IllegalArgumentException;
        //    74: dup            
        //    75: getstatic       ac/vulcan/anticheat/Vulcan_Nv.b:[Ljava/lang/String;
        //    78: bipush          18
        //    80: aaload         
        //    81: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    84: athrow         
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //    88: athrow         
        //    89: iload           6
        //    91: lload_1        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: ifle            136
        //    97: aload           9
        //    99: ifnull          136
        //   102: ifeq            163
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   111: athrow         
        //   112: aload           4
        //   114: aload           9
        //   116: ifnull          172
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   125: athrow         
        //   126: invokevirtual   java/lang/reflect/Field.isAccessible:()Z
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   135: athrow         
        //   136: ifne            163
        //   139: aload           4
        //   141: iconst_1       
        //   142: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   145: lload_1        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: ifle            211
        //   151: aload           9
        //   153: ifnonnull       203
        //   156: goto            163
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   162: athrow         
        //   163: aload           4
        //   165: goto            172
        //   168: invokestatic    ac/vulcan/anticheat/Vulcan_Nv.a:(Ljava/lang/ReflectiveOperationException;)Ljava/lang/ReflectiveOperationException;
        //   171: athrow         
        //   172: lload           7
        //   174: dup2_x1        
        //   175: pop2           
        //   176: iconst_2       
        //   177: anewarray       Ljava/lang/Object;
        //   180: dup_x1         
        //   181: swap           
        //   182: iconst_1       
        //   183: swap           
        //   184: aastore        
        //   185: dup_x2         
        //   186: dup_x2         
        //   187: pop            
        //   188: new             Ljava/lang/Long;
        //   191: dup_x2         
        //   192: dup_x2         
        //   193: pop            
        //   194: invokespecial   java/lang/Long.<init>:(J)V
        //   197: iconst_0       
        //   198: swap           
        //   199: aastore        
        //   200: invokestatic    ac/vulcan/anticheat/Vulcan__r.Vulcan_u:([Ljava/lang/Object;)V
        //   203: aload           4
        //   205: aload_3        
        //   206: aload           5
        //   208: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   211: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  66     85     85     89     Ljava/lang/IllegalAccessException;
        //  89     105    108    112    Ljava/lang/IllegalAccessException;
        //  102    119    122    126    Ljava/lang/IllegalAccessException;
        //  112    129    132    136    Ljava/lang/IllegalAccessException;
        //  136    156    159    163    Ljava/lang/IllegalAccessException;
        //  139    165    168    172    Ljava/lang/IllegalAccessException;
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
    
    public static void Vulcan_F(final Object[] array) {
        Vulcan_J(new Object[] { array[0], array[2], array[3], new Long(Vulcan_Nv.a ^ (long)array[1] ^ 0x5B0E41A8C397L), new Boolean(false) });
    }
    
    public static void Vulcan_J(final Object[] array) {
        final Object o = array[0];
        final String str = (String)array[1];
        final Object o2 = array[2];
        final long longValue = (long)array[3];
        final boolean booleanValue = (boolean)array[4];
        final long n2;
        final long n = n2 = (Vulcan_Nv.a ^ longValue);
        final long n3 = n2 ^ 0x70CE76C63511L;
        final long value = n2 ^ 0x1CBE8194CB27L;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Object o4 = null;
        Label_0110: {
            Label_0091: {
                Object o3;
                try {
                    o3 = (o4 = o);
                    if (vulcan_B == null) {
                        break Label_0110;
                    }
                    if (o3 == null) {
                        break Label_0091;
                    }
                    break Label_0091;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (o3 == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[19]);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            o4 = o;
        }
        final Class<?> class1 = o4.getClass();
        final Field vulcan_B2 = Vulcan_B(new Object[] { class1, new Long(value), str, new Boolean(booleanValue) });
        Field field2 = null;
        Object[] array4 = null;
        Object[] array3 = null;
        Label_0276: {
            Label_0243: {
                Label_0193: {
                    Field field;
                    try {
                        field = (field2 = vulcan_B2);
                        final Object[] array2 = array3 = (array4 = vulcan_B);
                        if (n <= 0L) {
                            break Label_0276;
                        }
                        if (array2 == null) {
                            break Label_0243;
                        }
                        if (field == null) {
                            break Label_0193;
                        }
                        break Label_0193;
                    }
                    catch (final IllegalAccessException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (field == null) {
                            throw new IllegalArgumentException(Vulcan_Nv.b[5] + class1.getName() + "." + str);
                        }
                    }
                    catch (final IllegalAccessException ex4) {
                        throw a(ex4);
                    }
                }
                field2 = vulcan_B2;
            }
            final long value2 = n3;
            final Object o5 = o;
            final Object o6 = o2;
            final Object[] array5 = array3 = (array4 = new Object[4]);
            array5[3] = o6;
            array5[2] = o5;
            array5[1] = new Long(value2);
        }
        array3[0] = field2;
        Vulcan_V(array4);
    }
    
    public static void Vulcan__(final Object[] array) {
        Vulcan_O(new Object[] { array[0], new Long(Vulcan_Nv.a ^ (long)array[2] ^ 0x35B9648517DAL), array[1], array[3], new Boolean(false) });
    }
    
    public static void Vulcan_O(final Object[] array) {
        final Object o = array[0];
        final long longValue = (long)array[1];
        final String str = (String)array[2];
        final Object o2 = array[3];
        final boolean booleanValue = (boolean)array[4];
        final long n2;
        final long n = n2 = (Vulcan_Nv.a ^ longValue);
        final long n3 = n2 ^ 0xAF1D2527CCBL;
        final long value = n2 ^ 0x327787285E1EL;
        final String[] vulcan_B = Vulcan_N.Vulcan_B();
        Object o4 = null;
        Label_0110: {
            Label_0091: {
                Object o3;
                try {
                    o3 = (o4 = o);
                    if (vulcan_B == null) {
                        break Label_0110;
                    }
                    if (o3 == null) {
                        break Label_0091;
                    }
                    break Label_0091;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (o3 == null) {
                        throw new IllegalArgumentException(Vulcan_Nv.b[19]);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            o4 = o;
        }
        final Class<?> class1 = o4.getClass();
        final Field vulcan_P = Vulcan_P(new Object[] { class1, str, new Long(value), new Boolean(booleanValue) });
        Field field2 = null;
        Object[] array4 = null;
        Object[] array3 = null;
        Label_0276: {
            Label_0243: {
                Label_0193: {
                    Field field;
                    try {
                        field = (field2 = vulcan_P);
                        final Object[] array2 = array3 = (array4 = vulcan_B);
                        if (n <= 0L) {
                            break Label_0276;
                        }
                        if (array2 == null) {
                            break Label_0243;
                        }
                        if (field == null) {
                            break Label_0193;
                        }
                        break Label_0193;
                    }
                    catch (final IllegalAccessException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (field == null) {
                            throw new IllegalArgumentException(Vulcan_Nv.b[16] + class1.getName() + "." + str);
                        }
                    }
                    catch (final IllegalAccessException ex4) {
                        throw a(ex4);
                    }
                }
                field2 = vulcan_P;
            }
            final long value2 = n3;
            final Object o5 = o;
            final Object o6 = o2;
            final Object[] array5 = array3 = (array4 = new Object[4]);
            array5[3] = o6;
            array5[2] = o5;
            array5[1] = new Long(value2);
        }
        array3[0] = field2;
        Vulcan_V(array4);
    }
    
    static {
        a = Vulcan_a.a(-1196466311177129295L, -3364851661218064520L, null).a(185012740257774L);
        final String[] b2 = new String[21];
        int n = 0;
        final String s;
        final int length = (s = "cDtJaSTD_1\u0007wLA\u0017B~\u001e\"]P\u0017Bd\u0006n\u000f\u0010\fx\u0019\"QZC\fb\u001ecK\\T\u001a\u0017EbJcRW^Kd\u0005wL\u0015EI}\u000bvVCR\fe\u0005\"\u001fcDtJdVP[H1\u0004cRP\u0017Ad\u0019v\u001f[XX1\bg\u001f[B@}\u0004\u0017C\u007fJ\u001dtM\u007f\u0004mK\u0015[Cr\u000bvZ\u0015SIr\u0006cMPS\fw\u0003gSQ\u0017\u001acDtJaSTD_1\u0007wLA\u0017B~\u001e\"]P\u0017Bd\u0006n\u0013eIw\u000fpZ[TI1\u001em\u001fS^I}\u000e\"\u001acDtJdVP[H1\u0007wLA\u0017B~\u001e\"]P\u0017Bd\u0006n\u001eCMc\rgK\u0015XN{\u000faK\u0015ZYb\u001e\"QZC\fs\u000f\"Q@[@\u000f\u0010\fx\u0019\"QZC\fb\u001ecK\\T\u001fcDtJdVP[H1\u0004cRP\u0017Ad\u0019v\u001f[XX1\bg\u001f[B@}\u0014tM\u007f\u0004mK\u0015[Cr\u000bvZ\u0015QEt\u0006f\u001f\u000bcDtJdVP[H1M\u0004\u0017C\u007fJ\u000bcDtJdVP[H1M\u001dtM\u007f\u0004mK\u0015[Cr\u000bvZ\u0015SIr\u0006cMPS\fw\u0003gSQ\u0017\u0014tM\u007f\u0004mK\u0015[Cr\u000bvZ\u0015QEt\u0006f\u001f\u001acDtJdVP[H1\u0007wLA\u0017B~\u001e\"]P\u0017Bd\u0006n").length();
        int char1 = 26;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 49);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0175: {
                    if (length2 > 1) {
                        break Label_0175;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 6;
                            case 1 -> 29;
                            case 2 -> 32;
                            case 3 -> 91;
                            case 4 -> 51;
                            case 5 -> 14;
                            default -> 4;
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
        final int length3 = (s3 = "\u0012\u001c2\\6\u001aD\t\u001f*^0\u001aD\u000b\b3Os\u0000\u000b\u0012]\"^s\u0000\u0011\n\u0011@]]!\u001b>\u000f\u0010\u0005\u0015)U4N\u0002\u000f\u0018,_s\u000b\u001c\u000f\u000e4Hs\u0001\nF\t7Ts\u0001\u0016F\u0010/I6N\r\u000b\r,^>\u000b\n\u0012\u0018$\u001b:\u0000\u0010\u0003\u000f&Z0\u000b\u0017H").length();
        int char2 = 30;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 96);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0371: {
                    if (length4 > 1) {
                        break Label_0371;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 6;
                            case 1 -> 29;
                            case 2 -> 32;
                            case 3 -> 91;
                            case 4 -> 51;
                            case 5 -> 14;
                            default -> 4;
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
    
    private static ReflectiveOperationException a(final ReflectiveOperationException ex) {
        return ex;
    }
}
