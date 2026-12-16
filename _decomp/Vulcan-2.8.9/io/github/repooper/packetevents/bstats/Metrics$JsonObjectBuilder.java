// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.function.IntFunction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;

public class Metrics$JsonObjectBuilder
{
    private StringBuilder builder;
    private boolean hasAtLeastOneField;
    private static final long a;
    
    public Metrics$JsonObjectBuilder() {
        this.builder = new StringBuilder();
        this.hasAtLeastOneField = false;
        this.builder.append("{");
    }
    
    private static String Vulcan_A(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    28: new             Ljava/lang/StringBuilder;
        //    31: dup            
        //    32: invokespecial   java/lang/StringBuilder.<init>:()V
        //    35: astore          5
        //    37: astore          4
        //    39: iconst_0       
        //    40: istore          6
        //    42: iload           6
        //    44: aload_3        
        //    45: invokevirtual   java/lang/String.length:()I
        //    48: if_icmpge       310
        //    51: aload_3        
        //    52: aload           4
        //    54: ifnonnull       315
        //    57: iload           6
        //    59: invokevirtual   java/lang/String.charAt:(I)C
        //    62: istore          7
        //    64: iload           7
        //    66: bipush          34
        //    68: aload           4
        //    70: lload_1        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: iflt            128
        //    76: ifnonnull       126
        //    79: if_icmpne       115
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    88: athrow         
        //    89: aload           5
        //    91: ldc             "\\\""
        //    93: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    96: pop            
        //    97: aload           4
        //    99: lload_1        
        //   100: lconst_0       
        //   101: lcmp           
        //   102: iflt            307
        //   105: ifnull          302
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   114: athrow         
        //   115: iload           7
        //   117: bipush          92
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   125: athrow         
        //   126: aload           4
        //   128: lload_1        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            192
        //   134: ifnonnull       184
        //   137: if_icmpne       173
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   146: athrow         
        //   147: aload           5
        //   149: ldc             "\\\\"
        //   151: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   154: pop            
        //   155: aload           4
        //   157: lload_1        
        //   158: lconst_0       
        //   159: lcmp           
        //   160: iflt            307
        //   163: ifnull          302
        //   166: goto            173
        //   169: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   172: athrow         
        //   173: iload           7
        //   175: bipush          15
        //   177: goto            184
        //   180: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: lload_1        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            250
        //   190: aload           4
        //   192: ifnonnull       250
        //   195: if_icmpgt       239
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   204: athrow         
        //   205: aload           5
        //   207: ldc             "\\u000"
        //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   212: iload           7
        //   214: invokestatic    java/lang/Integer.toHexString:(I)Ljava/lang/String;
        //   217: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   220: pop            
        //   221: aload           4
        //   223: lload_1        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            307
        //   229: ifnull          302
        //   232: goto            239
        //   235: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   238: athrow         
        //   239: iload           7
        //   241: bipush          31
        //   243: goto            250
        //   246: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   249: athrow         
        //   250: if_icmpgt       287
        //   253: aload           5
        //   255: ldc             "\\u00"
        //   257: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   260: iload           7
        //   262: invokestatic    java/lang/Integer.toHexString:(I)Ljava/lang/String;
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: pop            
        //   269: aload           4
        //   271: lload_1        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            307
        //   277: ifnull          302
        //   280: goto            287
        //   283: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   286: athrow         
        //   287: aload           5
        //   289: iload           7
        //   291: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   294: pop            
        //   295: goto            302
        //   298: invokestatic    io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   301: athrow         
        //   302: iinc            6, 1
        //   305: aload           4
        //   307: ifnull          42
        //   310: aload           5
        //   312: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   315: areturn        
        //    StackMapTable: 00 1C FF 00 2A 00 06 07 00 32 04 07 00 22 07 00 34 07 00 11 01 00 00 FF 00 2A 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 01 07 00 20 03 55 07 00 20 03 46 07 00 20 FF 00 03 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 02 01 01 FF 00 01 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 03 01 01 07 00 34 4E 07 00 20 03 55 07 00 20 03 46 07 00 20 FF 00 03 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 02 01 01 FF 00 07 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 03 01 01 07 00 34 48 07 00 20 03 5D 07 00 20 03 46 07 00 20 FF 00 03 00 07 07 00 32 04 07 00 22 07 00 34 07 00 11 01 01 00 02 01 01 60 07 00 20 03 4A 07 00 20 03 44 07 00 34 FA 00 02 44 07 00 22
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  64     82     85     89     Ljava/lang/IllegalArgumentException;
        //  79     108    111    115    Ljava/lang/IllegalArgumentException;
        //  89     119    122    126    Ljava/lang/IllegalArgumentException;
        //  126    140    143    147    Ljava/lang/IllegalArgumentException;
        //  137    166    169    173    Ljava/lang/IllegalArgumentException;
        //  147    177    180    184    Ljava/lang/IllegalArgumentException;
        //  184    198    201    205    Ljava/lang/IllegalArgumentException;
        //  195    232    235    239    Ljava/lang/IllegalArgumentException;
        //  205    243    246    250    Ljava/lang/IllegalArgumentException;
        //  250    280    283    287    Ljava/lang/IllegalArgumentException;
        //  253    295    298    302    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0089:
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
    
    public Metrics$JsonObjectBuilder Vulcan_g(final Object[] array) {
        this.Vulcan_B(new Object[] { Metrics$JsonObjectBuilder.a ^ (long)array[0] ^ 0x5116210DDFB5L, array[1], "null" });
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_K(final Object[] array) {
        final String s = (String)array[0];
        final String s2 = (String)array[1];
        final long n = Metrics$JsonObjectBuilder.a ^ (long)array[2];
        final long l = n ^ 0x6071940AABB4L;
        final long i = n ^ 0x32EC5D72EDC1L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        Label_0071: {
            try {
                if (vulcan_N != null) {
                    return this;
                }
                final String s3 = s2;
                if (s3 == null) {
                    break Label_0071;
                }
                break Label_0071;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final String s3 = s2;
                if (s3 == null) {
                    throw new IllegalArgumentException("JSON value must not be null");
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_B(new Object[] { l, s, "\"" + Vulcan_A(new Object[] { s2, i }) + "\"" });
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_N(final Object[] array) {
        this.Vulcan_B(new Object[] { Metrics$JsonObjectBuilder.a ^ (long)array[2] ^ 0x4EEB2ED2C8F4L, array[0], String.valueOf((int)array[1]) });
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_w(final Object[] array) {
        final String s = (String)array[0];
        final Metrics$JsonObjectBuilder$JsonObject metrics$JsonObjectBuilder$JsonObject = (Metrics$JsonObjectBuilder$JsonObject)array[1];
        final long l = Metrics$JsonObjectBuilder.a ^ (long)array[2] ^ 0x29BBABE6B8E8L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        Label_0064: {
            try {
                if (vulcan_N != null) {
                    return this;
                }
                final Metrics$JsonObjectBuilder$JsonObject metrics$JsonObjectBuilder$JsonObject2 = metrics$JsonObjectBuilder$JsonObject;
                if (metrics$JsonObjectBuilder$JsonObject2 == null) {
                    break Label_0064;
                }
                break Label_0064;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                final Metrics$JsonObjectBuilder$JsonObject metrics$JsonObjectBuilder$JsonObject2 = metrics$JsonObjectBuilder$JsonObject;
                if (metrics$JsonObjectBuilder$JsonObject2 == null) {
                    throw new IllegalArgumentException("JSON object must not be null");
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_B(new Object[] { l, s, metrics$JsonObjectBuilder$JsonObject.toString() });
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_o(final Object[] array) {
        final String s = (String)array[0];
        final long longValue = (long)array[1];
        final String[] array2 = (String[])array[2];
        final long n = Metrics$JsonObjectBuilder.a ^ longValue;
        final long l = n ^ 0x3BABE1B6170FL;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        Object collect = null;
        Label_0104: {
            Label_0066: {
                String[] array3;
                try {
                    array3 = (String[])(collect = array2);
                    if (vulcan_N != null) {
                        break Label_0104;
                    }
                    if (array3 == null) {
                        break Label_0066;
                    }
                    break Label_0066;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (array3 == null) {
                        throw new IllegalArgumentException("JSON values must not be null");
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            collect = Arrays.stream(array2).map((Function<? super String, ?>)Metrics$JsonObjectBuilder::lambda$appendField$0).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        }
        final String str = (String)collect;
        try {
            this.Vulcan_B(new Object[] { l, s, "[" + str + "]" });
            final int vulcan_K = AbstractCheck.Vulcan_K();
            if (n <= 0L || vulcan_K != 0) {
                Metrics$CustomChart.Vulcan_n(new int[vulcan_K]);
            }
        }
        catch (final IllegalArgumentException ex3) {
            throw a(ex3);
        }
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_A(final Object[] array) {
        final String s = (String)array[0];
        final int[] array2 = (int[])array[1];
        final long l = Metrics$JsonObjectBuilder.a ^ (long)array[2] ^ 0x4DE6B2BC4C3BL;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        Object collect = null;
        Label_0104: {
            Label_0066: {
                int[] array3;
                try {
                    array3 = (int[])(collect = array2);
                    if (vulcan_N != null) {
                        break Label_0104;
                    }
                    if (array3 == null) {
                        break Label_0066;
                    }
                    break Label_0066;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (array3 == null) {
                        throw new IllegalArgumentException("JSON values must not be null");
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            collect = Arrays.stream(array2).mapToObj((IntFunction<?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        }
        this.Vulcan_B(new Object[] { l, s, "[" + (String)collect + "]" });
        return this;
    }
    
    public Metrics$JsonObjectBuilder Vulcan_u(final Object[] array) {
        final String s = (String)array[0];
        final Metrics$JsonObjectBuilder$JsonObject[] array2 = (Metrics$JsonObjectBuilder$JsonObject[])array[1];
        final long l = Metrics$JsonObjectBuilder.a ^ (long)array[2] ^ 0x65AA73DE0C28L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        Object collect = null;
        Label_0101: {
            Label_0063: {
                Metrics$JsonObjectBuilder$JsonObject[] array3;
                try {
                    array3 = (Metrics$JsonObjectBuilder$JsonObject[])(collect = array2);
                    if (vulcan_N != null) {
                        break Label_0101;
                    }
                    if (array3 == null) {
                        break Label_0063;
                    }
                    break Label_0063;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (array3 == null) {
                        throw new IllegalArgumentException("JSON values must not be null");
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
            }
            collect = Arrays.stream(array2).map((Function<? super Metrics$JsonObjectBuilder$JsonObject, ?>)Metrics$JsonObjectBuilder$JsonObject::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        }
        this.Vulcan_B(new Object[] { l, s, "[" + (String)collect + "]" });
        return this;
    }
    
    private void Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final String str = (String)array[2];
        final long n = Metrics$JsonObjectBuilder.a ^ longValue;
        final long l = n ^ 0x6E3B6381AA89L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        try {
            if (this.builder == null) {
                throw new IllegalStateException("JSON has already been built");
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        try {
            if (n > 0L && s == null) {
                throw new IllegalArgumentException("JSON key must not be null");
            }
        }
        catch (final IllegalArgumentException ex2) {
            throw a(ex2);
        }
        Metrics$JsonObjectBuilder metrics$JsonObjectBuilder = null;
        Label_0186: {
            Label_0122: {
                try {
                    if (n <= 0L) {
                        return;
                    }
                    metrics$JsonObjectBuilder = this;
                    if (vulcan_N != null) {
                        break Label_0186;
                    }
                    final boolean b = this.hasAtLeastOneField;
                    if (b) {
                        break Label_0122;
                    }
                    break Label_0122;
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
                try {
                    final boolean b = this.hasAtLeastOneField;
                    if (b) {
                        this.builder.append(",");
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            this.builder.append("\"").append(Vulcan_A(new Object[] { s, l })).append("\":").append(str);
            metrics$JsonObjectBuilder = this;
        }
        metrics$JsonObjectBuilder.hasAtLeastOneField = true;
    }
    
    public Metrics$JsonObjectBuilder$JsonObject Vulcan_j(final Object[] array) {
        final long n = Metrics$JsonObjectBuilder.a ^ (long)array[0];
        try {
            if (this.builder == null) {
                throw new IllegalStateException("JSON has already been built");
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final Metrics$JsonObjectBuilder$JsonObject metrics$JsonObjectBuilder$JsonObject = new Metrics$JsonObjectBuilder$JsonObject(this.builder.append("}").toString(), null);
        this.builder = null;
        return metrics$JsonObjectBuilder$JsonObject;
    }
    
    private static String lambda$appendField$0(final String s) {
        return "\"" + Vulcan_A(new Object[] { s, Metrics$JsonObjectBuilder.a ^ 0x549E7AB17041L ^ 0x195CC6E839CAL }) + "\"";
    }
    
    static {
        a = Vulcan_a.a(936681293959429320L, 4319513616981728004L, MethodHandles.lookup().lookupClass()).a(245626165901953L);
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
