// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;

public class Vulcan_e3
{
    public final double Vulcan_I;
    public final double Vulcan_a;
    public final double Vulcan_i;
    public final double Vulcan_z;
    public final double Vulcan_E;
    public final double Vulcan_e;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_e3(final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        this.Vulcan_I = Math.min(n, n4);
        this.Vulcan_a = Math.min(n2, n5);
        this.Vulcan_i = Math.min(n3, n6);
        this.Vulcan_z = Math.max(n, n4);
        this.Vulcan_E = Math.max(n2, n5);
        this.Vulcan_e = Math.max(n3, n6);
    }
    
    public Vulcan_e3(final Vulcan__u vulcan__u, final Vulcan__u vulcan__u2) {
        this.Vulcan_I = vulcan__u.Vulcan_O(new Object[0]);
        this.Vulcan_a = vulcan__u.Vulcan_A(new Object[0]);
        this.Vulcan_i = vulcan__u.Vulcan_m(new Object[0]);
        this.Vulcan_z = vulcan__u2.Vulcan_O(new Object[0]);
        this.Vulcan_E = vulcan__u2.Vulcan_A(new Object[0]);
        this.Vulcan_e = vulcan__u2.Vulcan_m(new Object[0]);
    }
    
    public Vulcan_e3 Vulcan_g(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Double;
        //    17: invokevirtual   java/lang/Double.doubleValue:()D
        //    20: dstore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore          6
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Double;
        //    39: invokevirtual   java/lang/Double.doubleValue:()D
        //    42: dstore          8
        //    44: pop            
        //    45: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    48: lload           6
        //    50: lxor           
        //    51: lstore          6
        //    53: aload_0        
        //    54: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    57: dstore          11
        //    59: aload_0        
        //    60: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    63: dstore          13
        //    65: aload_0        
        //    66: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //    69: dstore          15
        //    71: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    74: aload_0        
        //    75: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    78: dstore          17
        //    80: aload_0        
        //    81: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //    84: dstore          19
        //    86: aload_0        
        //    87: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //    90: dstore          21
        //    92: astore          10
        //    94: dload_2        
        //    95: dconst_0       
        //    96: dcmpg          
        //    97: aload           10
        //    99: ifnull          140
        //   102: ifge            130
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: dload           11
        //   114: dload_2        
        //   115: dadd           
        //   116: lload           6
        //   118: lconst_0       
        //   119: lcmp           
        //   120: iflt            170
        //   123: dstore          11
        //   125: aload           10
        //   127: ifnonnull       168
        //   130: dload_2        
        //   131: dconst_0       
        //   132: dcmpl          
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           10
        //   142: lload           6
        //   144: lconst_0       
        //   145: lcmp           
        //   146: ifle            174
        //   149: ifnull          172
        //   152: ifle            168
        //   155: goto            162
        //   158: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: dload           17
        //   164: dload_2        
        //   165: dadd           
        //   166: dstore          17
        //   168: dload           4
        //   170: dconst_0       
        //   171: dcmpg          
        //   172: aload           10
        //   174: lload           6
        //   176: lconst_0       
        //   177: lcmp           
        //   178: ifle            226
        //   181: ifnull          224
        //   184: ifge            213
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: dload           13
        //   196: dload           4
        //   198: dadd           
        //   199: lload           6
        //   201: lconst_0       
        //   202: lcmp           
        //   203: ifle            255
        //   206: dstore          13
        //   208: aload           10
        //   210: ifnonnull       253
        //   213: dload           4
        //   215: dconst_0       
        //   216: dcmpl          
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: aload           10
        //   226: lload           6
        //   228: lconst_0       
        //   229: lcmp           
        //   230: ifle            266
        //   233: ifnull          257
        //   236: ifle            253
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: dload           19
        //   248: dload           4
        //   250: dadd           
        //   251: dstore          19
        //   253: dload           8
        //   255: dconst_0       
        //   256: dcmpg          
        //   257: lload           6
        //   259: lconst_0       
        //   260: lcmp           
        //   261: iflt            328
        //   264: aload           10
        //   266: ifnull          328
        //   269: ifge            298
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: dload           15
        //   281: dload           8
        //   283: dadd           
        //   284: dstore          15
        //   286: lload           6
        //   288: lconst_0       
        //   289: lcmp           
        //   290: iflt            298
        //   293: aload           10
        //   295: ifnonnull       345
        //   298: dload           8
        //   300: lload           6
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            343
        //   307: dconst_0       
        //   308: aload           10
        //   310: ifnull          342
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: dcmpl          
        //   321: goto            328
        //   324: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: ifle            345
        //   331: dload           21
        //   333: dload           8
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: dadd           
        //   343: dstore          21
        //   345: new             Lme/frep/vulcan/spigot/Vulcan_e3;
        //   348: dup            
        //   349: dload           11
        //   351: dload           13
        //   353: dload           15
        //   355: dload           17
        //   357: dload           19
        //   359: dload           21
        //   361: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.<init>:(DDDDDD)V
        //   364: areturn        
        //    StackMapTable: 00 22 FF 00 6C 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 01 07 00 3B 03 11 45 07 00 3B 43 01 51 07 00 3B 03 05 41 03 41 01 FF 00 01 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 02 01 07 00 53 4F 07 00 3B 03 12 46 07 00 3B 43 01 FF 00 01 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 02 01 07 00 53 4F 07 00 3B 03 06 41 03 41 01 FF 00 08 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 02 01 07 00 53 48 07 00 3B 03 12 51 07 00 3B FF 00 03 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 02 03 03 43 07 00 3B 43 01 49 07 00 3B FF 00 03 00 0D 07 00 02 07 00 51 03 03 04 03 07 00 53 03 03 03 03 03 03 00 02 03 03 40 03 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  94     105    108    112    Ljava/lang/RuntimeException;
        //  125    133    136    140    Ljava/lang/RuntimeException;
        //  140    155    158    162    Ljava/lang/RuntimeException;
        //  172    187    190    194    Ljava/lang/RuntimeException;
        //  208    217    220    224    Ljava/lang/RuntimeException;
        //  224    239    242    246    Ljava/lang/RuntimeException;
        //  257    272    275    279    Ljava/lang/RuntimeException;
        //  286    313    316    320    Ljava/lang/RuntimeException;
        //  298    321    324    328    Ljava/lang/RuntimeException;
        //  328    335    338    342    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0298:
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
    
    public Vulcan_e3 Vulcan_z(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        return new Vulcan_e3(this.Vulcan_I - doubleValue, this.Vulcan_a - doubleValue2, this.Vulcan_i - doubleValue3, this.Vulcan_z + doubleValue, this.Vulcan_E + doubleValue2, this.Vulcan_e + doubleValue3);
    }
    
    public static String spigot() {
        return Vulcan_e3.b[5];
    }
    
    public static String nonce() {
        return Vulcan_e3.b[1];
    }
    
    public static String resource() {
        return Vulcan_e3.b[3];
    }
    
    public Vulcan_e3 Vulcan_W(final Object[] array) {
        final Vulcan_e3 vulcan_e3 = (Vulcan_e3)array[0];
        return new Vulcan_e3(Math.min(this.Vulcan_I, vulcan_e3.Vulcan_I), Math.min(this.Vulcan_a, vulcan_e3.Vulcan_a), Math.min(this.Vulcan_i, vulcan_e3.Vulcan_i), Math.max(this.Vulcan_z, vulcan_e3.Vulcan_z), Math.max(this.Vulcan_E, vulcan_e3.Vulcan_E), Math.max(this.Vulcan_e, vulcan_e3.Vulcan_e));
    }
    
    public static Vulcan_e3 Vulcan_L(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final double doubleValue4 = (double)array[3];
        final double doubleValue5 = (double)array[4];
        final double doubleValue6 = (double)array[5];
        return new Vulcan_e3(Math.min(doubleValue, doubleValue4), Math.min(doubleValue2, doubleValue5), Math.min(doubleValue3, doubleValue6), Math.max(doubleValue, doubleValue4), Math.max(doubleValue2, doubleValue5), Math.max(doubleValue3, doubleValue6));
    }
    
    public Vulcan_e3 Vulcan_y(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        return new Vulcan_e3(this.Vulcan_I + doubleValue, this.Vulcan_a + doubleValue2, this.Vulcan_i + doubleValue3, this.Vulcan_z + doubleValue, this.Vulcan_E + doubleValue2, this.Vulcan_e + doubleValue3);
    }
    
    public double Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_e3;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Double;
        //    25: invokevirtual   java/lang/Double.doubleValue:()D
        //    28: dstore          4
        //    30: pop            
        //    31: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    34: lload_2        
        //    35: lxor           
        //    36: lstore_2       
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    40: astore          7
        //    42: aload           6
        //    44: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //    47: aload           7
        //    49: ifnull          380
        //    52: aload_0        
        //    53: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    56: dcmpl          
        //    57: ifle            378
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: aload           6
        //    69: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    72: aload           7
        //    74: ifnull          380
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_0        
        //    85: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //    88: dcmpg          
        //    89: ifge            378
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload           6
        //   101: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   104: aload           7
        //   106: ifnull          380
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   120: dcmpl          
        //   121: ifle            378
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload           6
        //   133: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   136: aload           7
        //   138: ifnull          380
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   152: dcmpg          
        //   153: ifge            378
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: dload           4
        //   165: dconst_0       
        //   166: dcmpl          
        //   167: aload           7
        //   169: ifnull          304
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifle            281
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload           6
        //   191: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   194: aload_0        
        //   195: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //   198: dcmpg          
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: ifle            304
        //   205: aload           7
        //   207: ifnull          304
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: ifgt            281
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: aload_0        
        //   228: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //   231: aload           6
        //   233: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   236: dsub           
        //   237: dstore          8
        //   239: dload           8
        //   241: aload           7
        //   243: ifnull          268
        //   246: dload           4
        //   248: dcmpg          
        //   249: ifge            270
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: dload           8
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: dstore          4
        //   270: lload_2        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: iflt            281
        //   276: aload           7
        //   278: ifnonnull       375
        //   281: dload           4
        //   283: aload           7
        //   285: ifnull          377
        //   288: goto            295
        //   291: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: dconst_0       
        //   296: dcmpg          
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: ifge            375
        //   307: aload           6
        //   309: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //   312: aload           7
        //   314: ifnull          377
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   328: dcmpl          
        //   329: iflt            375
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: aload_0        
        //   340: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   343: aload           6
        //   345: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //   348: dsub           
        //   349: dstore          8
        //   351: dload           8
        //   353: aload           7
        //   355: ifnull          377
        //   358: dload           4
        //   360: dcmpl          
        //   361: ifle            375
        //   364: goto            371
        //   367: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: dload           8
        //   373: dstore          4
        //   375: dload           4
        //   377: dreturn        
        //   378: dload           4
        //   380: dreturn        
        //    StackMapTable: 00 2A FF 00 3F 00 06 07 00 02 07 00 51 04 03 07 00 02 07 00 53 00 01 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4B 07 00 3B 43 01 45 07 00 3B 03 57 07 00 3B 43 01 45 07 00 3B 03 FF 00 1B 00 07 07 00 02 07 00 51 04 03 07 00 02 07 00 53 03 00 01 07 00 3B 03 44 07 00 3B 43 03 01 FA 00 0A 49 07 00 3B 43 03 44 07 00 3B 43 01 4F 07 00 3B 43 03 4A 07 00 3B 03 FF 00 1B 00 07 07 00 02 07 00 51 04 03 07 00 02 07 00 53 03 00 01 07 00 3B 03 FA 00 03 41 03 00 41 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  52     77     80     84     Ljava/lang/RuntimeException;
        //  67     92     95     99     Ljava/lang/RuntimeException;
        //  84     109    112    116    Ljava/lang/RuntimeException;
        //  99     124    127    131    Ljava/lang/RuntimeException;
        //  116    141    144    148    Ljava/lang/RuntimeException;
        //  131    156    159    163    Ljava/lang/RuntimeException;
        //  148    172    175    179    Ljava/lang/RuntimeException;
        //  163    182    185    189    Ljava/lang/RuntimeException;
        //  179    210    213    217    Ljava/lang/RuntimeException;
        //  189    220    223    227    Ljava/lang/RuntimeException;
        //  239    252    255    259    Ljava/lang/RuntimeException;
        //  246    261    264    268    Ljava/lang/RuntimeException;
        //  270    288    291    295    Ljava/lang/RuntimeException;
        //  281    297    300    304    Ljava/lang/RuntimeException;
        //  304    317    320    324    Ljava/lang/RuntimeException;
        //  307    332    335    339    Ljava/lang/RuntimeException;
        //  351    364    367    371    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0067:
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
    
    public double Vulcan_g(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_e3;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Double;
        //    15: invokevirtual   java/lang/Double.doubleValue:()D
        //    18: dstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore          4
        //    30: pop            
        //    31: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    34: lload           4
        //    36: lxor           
        //    37: lstore          4
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    42: astore          7
        //    44: aload           6
        //    46: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    49: aload           7
        //    51: ifnull          376
        //    54: aload_0        
        //    55: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    58: dcmpl          
        //    59: ifle            375
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload           6
        //    71: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    74: aload           7
        //    76: ifnull          376
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload_0        
        //    87: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    90: dcmpg          
        //    91: ifge            375
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: aload           6
        //   103: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   106: aload           7
        //   108: ifnull          376
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   122: dcmpl          
        //   123: ifle            375
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload           6
        //   135: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   138: aload           7
        //   140: ifnull          376
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   154: dcmpg          
        //   155: ifge            375
        //   158: goto            165
        //   161: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: dload_2        
        //   166: dconst_0       
        //   167: dcmpl          
        //   168: aload           7
        //   170: ifnull          304
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: ifle            282
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: aload           6
        //   192: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   195: aload_0        
        //   196: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   199: dcmpg          
        //   200: lload           4
        //   202: lconst_0       
        //   203: lcmp           
        //   204: ifle            304
        //   207: aload           7
        //   209: ifnull          304
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: ifgt            282
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: aload_0        
        //   230: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   233: aload           6
        //   235: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   238: dsub           
        //   239: dstore          8
        //   241: dload           8
        //   243: aload           7
        //   245: ifnull          269
        //   248: dload_2        
        //   249: dcmpg          
        //   250: ifge            270
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: dload           8
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: dstore_2       
        //   270: lload           4
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            282
        //   277: aload           7
        //   279: ifnonnull       373
        //   282: dload_2        
        //   283: aload           7
        //   285: ifnull          374
        //   288: goto            295
        //   291: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: dconst_0       
        //   296: dcmpg          
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: ifge            373
        //   307: aload           6
        //   309: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   312: aload           7
        //   314: ifnull          374
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   328: dcmpl          
        //   329: iflt            373
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: aload_0        
        //   340: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   343: aload           6
        //   345: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   348: dsub           
        //   349: dstore          8
        //   351: dload           8
        //   353: aload           7
        //   355: ifnull          374
        //   358: dload_2        
        //   359: dcmpl          
        //   360: ifle            373
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: dload           8
        //   372: dstore_2       
        //   373: dload_2        
        //   374: dreturn        
        //   375: dload_2        
        //   376: dreturn        
        //    StackMapTable: 00 2A FF 00 41 00 06 07 00 02 07 00 51 03 04 07 00 02 07 00 53 00 01 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4A 07 00 3B 43 01 45 07 00 3B 03 58 07 00 3B 43 01 45 07 00 3B 03 FF 00 1A 00 07 07 00 02 07 00 51 03 04 07 00 02 07 00 53 03 00 01 07 00 3B 03 44 07 00 3B 43 03 00 FA 00 0B 48 07 00 3B 43 03 44 07 00 3B 43 01 4F 07 00 3B 43 03 4A 07 00 3B 03 FF 00 1A 00 07 07 00 02 07 00 51 03 04 07 00 02 07 00 53 03 00 01 07 00 3B 03 FA 00 02 40 03 00 40 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  44     62     65     69     Ljava/lang/RuntimeException;
        //  54     79     82     86     Ljava/lang/RuntimeException;
        //  69     94     97     101    Ljava/lang/RuntimeException;
        //  86     111    114    118    Ljava/lang/RuntimeException;
        //  101    126    129    133    Ljava/lang/RuntimeException;
        //  118    143    146    150    Ljava/lang/RuntimeException;
        //  133    158    161    165    Ljava/lang/RuntimeException;
        //  150    173    176    180    Ljava/lang/RuntimeException;
        //  165    183    186    190    Ljava/lang/RuntimeException;
        //  180    212    215    219    Ljava/lang/RuntimeException;
        //  190    222    225    229    Ljava/lang/RuntimeException;
        //  241    253    256    260    Ljava/lang/RuntimeException;
        //  248    262    265    269    Ljava/lang/RuntimeException;
        //  270    288    291    295    Ljava/lang/RuntimeException;
        //  282    297    300    304    Ljava/lang/RuntimeException;
        //  304    317    320    324    Ljava/lang/RuntimeException;
        //  307    332    335    339    Ljava/lang/RuntimeException;
        //  351    363    366    370    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    public double Vulcan_a(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_e3;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Double;
        //    25: invokevirtual   java/lang/Double.doubleValue:()D
        //    28: dstore          4
        //    30: pop            
        //    31: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    34: lload_2        
        //    35: lxor           
        //    36: lstore_2       
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    40: astore          7
        //    42: aload           6
        //    44: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    47: aload           7
        //    49: ifnull          380
        //    52: aload_0        
        //    53: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    56: dcmpl          
        //    57: ifle            378
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: aload           6
        //    69: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    72: aload           7
        //    74: ifnull          380
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_0        
        //    85: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    88: dcmpg          
        //    89: ifge            378
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: aload           6
        //   101: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   104: aload           7
        //   106: ifnull          380
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   120: dcmpl          
        //   121: ifle            378
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload           6
        //   133: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   136: aload           7
        //   138: ifnull          380
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   152: dcmpg          
        //   153: ifge            378
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: dload           4
        //   165: dconst_0       
        //   166: dcmpl          
        //   167: aload           7
        //   169: ifnull          304
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: ifle            281
        //   182: goto            189
        //   185: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   188: athrow         
        //   189: aload           6
        //   191: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   194: aload_0        
        //   195: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   198: dcmpg          
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: iflt            304
        //   205: aload           7
        //   207: ifnull          304
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: ifgt            281
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: aload_0        
        //   228: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   231: aload           6
        //   233: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   236: dsub           
        //   237: dstore          8
        //   239: dload           8
        //   241: aload           7
        //   243: ifnull          268
        //   246: dload           4
        //   248: dcmpg          
        //   249: ifge            270
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: dload           8
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: dstore          4
        //   270: lload_2        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: ifle            281
        //   276: aload           7
        //   278: ifnonnull       375
        //   281: dload           4
        //   283: aload           7
        //   285: ifnull          377
        //   288: goto            295
        //   291: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   294: athrow         
        //   295: dconst_0       
        //   296: dcmpg          
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: ifge            375
        //   307: aload           6
        //   309: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   312: aload           7
        //   314: ifnull          377
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   328: dcmpl          
        //   329: iflt            375
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: aload_0        
        //   340: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   343: aload           6
        //   345: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   348: dsub           
        //   349: dstore          8
        //   351: dload           8
        //   353: aload           7
        //   355: ifnull          377
        //   358: dload           4
        //   360: dcmpl          
        //   361: ifle            375
        //   364: goto            371
        //   367: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: dload           8
        //   373: dstore          4
        //   375: dload           4
        //   377: dreturn        
        //   378: dload           4
        //   380: dreturn        
        //    StackMapTable: 00 2A FF 00 3F 00 06 07 00 02 07 00 51 04 03 07 00 02 07 00 53 00 01 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4C 07 00 3B 43 03 4A 07 00 3B 03 4B 07 00 3B 43 01 45 07 00 3B 03 57 07 00 3B 43 01 45 07 00 3B 03 FF 00 1B 00 07 07 00 02 07 00 51 04 03 07 00 02 07 00 53 03 00 01 07 00 3B 03 44 07 00 3B 43 03 01 FA 00 0A 49 07 00 3B 43 03 44 07 00 3B 43 01 4F 07 00 3B 43 03 4A 07 00 3B 03 FF 00 1B 00 07 07 00 02 07 00 51 04 03 07 00 02 07 00 53 03 00 01 07 00 3B 03 FA 00 03 41 03 00 41 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  52     77     80     84     Ljava/lang/RuntimeException;
        //  67     92     95     99     Ljava/lang/RuntimeException;
        //  84     109    112    116    Ljava/lang/RuntimeException;
        //  99     124    127    131    Ljava/lang/RuntimeException;
        //  116    141    144    148    Ljava/lang/RuntimeException;
        //  131    156    159    163    Ljava/lang/RuntimeException;
        //  148    172    175    179    Ljava/lang/RuntimeException;
        //  163    182    185    189    Ljava/lang/RuntimeException;
        //  179    210    213    217    Ljava/lang/RuntimeException;
        //  189    220    223    227    Ljava/lang/RuntimeException;
        //  239    252    255    259    Ljava/lang/RuntimeException;
        //  246    261    264    268    Ljava/lang/RuntimeException;
        //  270    288    291    295    Ljava/lang/RuntimeException;
        //  281    297    300    304    Ljava/lang/RuntimeException;
        //  304    317    320    324    Ljava/lang/RuntimeException;
        //  307    332    335    339    Ljava/lang/RuntimeException;
        //  351    364    367    371    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0067:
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
    
    public boolean Vulcan_k(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_e3;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    28: astore          5
        //    30: aload_2        
        //    31: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    34: aload_0        
        //    35: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    38: dcmpl          
        //    39: aload           5
        //    41: ifnull          70
        //    44: ifle            231
        //    47: goto            54
        //    50: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload_2        
        //    55: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    58: aload_0        
        //    59: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    62: dcmpg          
        //    63: goto            70
        //    66: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload           5
        //    72: lload_3        
        //    73: lconst_0       
        //    74: lcmp           
        //    75: iflt            109
        //    78: ifnull          107
        //    81: ifge            231
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload_2        
        //    92: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    99: dcmpl          
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload           5
        //   109: ifnull          228
        //   112: ifle            227
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_2        
        //   123: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   126: aload_0        
        //   127: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   130: dcmpg          
        //   131: aload           5
        //   133: ifnull          228
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ifge            227
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_2        
        //   154: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   161: dcmpl          
        //   162: aload           5
        //   164: ifnull          224
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: ifle            223
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: aload_2        
        //   185: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   188: aload_0        
        //   189: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   192: dcmpg          
        //   193: aload           5
        //   195: ifnull          224
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: ifge            223
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: iconst_1       
        //   216: goto            232
        //   219: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: iconst_0       
        //   224: goto            232
        //   227: iconst_0       
        //   228: goto            232
        //   231: iconst_0       
        //   232: ireturn        
        //    StackMapTable: 00 1E FF 00 32 00 05 07 00 02 07 00 51 07 00 02 04 07 00 53 00 01 07 00 3B 03 4B 07 00 3B 43 01 50 07 00 3B 03 4B 07 00 3B 43 01 FF 00 01 00 05 07 00 02 07 00 51 07 00 02 04 07 00 53 00 02 01 07 00 53 48 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 43 07 00 3B 03 40 01 02 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     47     50     54     Ljava/lang/RuntimeException;
        //  44     63     66     70     Ljava/lang/RuntimeException;
        //  70     84     87     91     Ljava/lang/RuntimeException;
        //  81     100    103    107    Ljava/lang/RuntimeException;
        //  107    115    118    122    Ljava/lang/RuntimeException;
        //  112    136    139    143    Ljava/lang/RuntimeException;
        //  122    146    149    153    Ljava/lang/RuntimeException;
        //  143    167    170    174    Ljava/lang/RuntimeException;
        //  153    177    180    184    Ljava/lang/RuntimeException;
        //  174    198    201    205    Ljava/lang/RuntimeException;
        //  184    208    211    215    Ljava/lang/RuntimeException;
        //  205    219    219    223    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0122:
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
    
    public boolean Vulcan_l(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan__7;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    28: astore          5
        //    30: aload_2        
        //    31: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_N:D
        //    34: aload_0        
        //    35: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    38: dcmpl          
        //    39: aload           5
        //    41: ifnull          70
        //    44: ifle            231
        //    47: goto            54
        //    50: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload_2        
        //    55: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_N:D
        //    58: aload_0        
        //    59: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //    62: dcmpg          
        //    63: goto            70
        //    66: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload           5
        //    72: lload_3        
        //    73: lconst_0       
        //    74: lcmp           
        //    75: ifle            109
        //    78: ifnull          107
        //    81: ifge            231
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload_2        
        //    92: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_h:D
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    99: dcmpl          
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: aload           5
        //   109: ifnull          228
        //   112: ifle            227
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: aload_2        
        //   123: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_h:D
        //   126: aload_0        
        //   127: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   130: dcmpg          
        //   131: aload           5
        //   133: ifnull          228
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ifge            227
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_2        
        //   154: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_L:D
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   161: dcmpl          
        //   162: aload           5
        //   164: ifnull          224
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: ifle            223
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: aload_2        
        //   185: getfield        me/frep/vulcan/spigot/Vulcan__7.Vulcan_L:D
        //   188: aload_0        
        //   189: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   192: dcmpg          
        //   193: aload           5
        //   195: ifnull          224
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: ifge            223
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: iconst_1       
        //   216: goto            232
        //   219: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: iconst_0       
        //   224: goto            232
        //   227: iconst_0       
        //   228: goto            232
        //   231: iconst_0       
        //   232: ireturn        
        //    StackMapTable: 00 1E FF 00 32 00 05 07 00 02 07 00 51 07 00 67 04 07 00 53 00 01 07 00 3B 03 4B 07 00 3B 43 01 50 07 00 3B 03 4B 07 00 3B 43 01 FF 00 01 00 05 07 00 02 07 00 51 07 00 67 04 07 00 53 00 02 01 07 00 53 48 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 50 07 00 3B 43 01 45 07 00 3B 03 43 07 00 3B 03 40 01 02 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     47     50     54     Ljava/lang/RuntimeException;
        //  44     63     66     70     Ljava/lang/RuntimeException;
        //  70     84     87     91     Ljava/lang/RuntimeException;
        //  81     100    103    107    Ljava/lang/RuntimeException;
        //  107    115    118    122    Ljava/lang/RuntimeException;
        //  112    136    139    143    Ljava/lang/RuntimeException;
        //  122    146    149    153    Ljava/lang/RuntimeException;
        //  143    167    170    174    Ljava/lang/RuntimeException;
        //  153    177    180    184    Ljava/lang/RuntimeException;
        //  174    198    201    205    Ljava/lang/RuntimeException;
        //  184    208    211    215    Ljava/lang/RuntimeException;
        //  205    219    219    223    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0122:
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
    
    public double Vulcan_r(final Object[] array) {
        return (this.Vulcan_z - this.Vulcan_I + (this.Vulcan_E - this.Vulcan_a) + (this.Vulcan_e - this.Vulcan_i)) / 3.0;
    }
    
    public Vulcan_e3 Vulcan_s(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        return new Vulcan_e3(this.Vulcan_I + doubleValue, this.Vulcan_a + doubleValue2, this.Vulcan_i + doubleValue3, this.Vulcan_z - doubleValue, this.Vulcan_E - doubleValue2, this.Vulcan_e - doubleValue3);
    }
    
    public Vulcan_Ns Vulcan_p(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan__7;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Lme/frep/vulcan/spigot/Vulcan__7;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: lload_2        
        //    35: dup2           
        //    36: ldc2_w          77748674264719
        //    39: lxor           
        //    40: lstore          6
        //    42: dup2           
        //    43: ldc2_w          37904117625306
        //    46: lxor           
        //    47: lstore          8
        //    49: dup2           
        //    50: ldc2_w          72311748079888
        //    53: lxor           
        //    54: lstore          10
        //    56: dup2           
        //    57: ldc2_w          124734414493967
        //    60: lxor           
        //    61: lstore          12
        //    63: dup2           
        //    64: ldc2_w          101564995064146
        //    67: lxor           
        //    68: dup2           
        //    69: bipush          48
        //    71: lushr          
        //    72: l2i            
        //    73: istore          14
        //    75: dup2           
        //    76: bipush          16
        //    78: lshl           
        //    79: bipush          32
        //    81: lushr          
        //    82: l2i            
        //    83: istore          15
        //    85: dup2           
        //    86: bipush          48
        //    88: lshl           
        //    89: bipush          48
        //    91: lushr          
        //    92: l2i            
        //    93: istore          16
        //    95: pop2           
        //    96: dup2           
        //    97: ldc2_w          38806160080029
        //   100: lxor           
        //   101: lstore          17
        //   103: pop2           
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //   107: aload           5
        //   109: aload           4
        //   111: aload_0        
        //   112: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //   115: lload           6
        //   117: dup2_x2        
        //   118: pop2           
        //   119: iconst_3       
        //   120: anewarray       Ljava/lang/Object;
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   129: iconst_2       
        //   130: swap           
        //   131: aastore        
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   138: iconst_1       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_0       
        //   144: swap           
        //   145: aastore        
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   149: astore          21
        //   151: astore          19
        //   153: aload           5
        //   155: aload           4
        //   157: aload_0        
        //   158: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   161: lload           6
        //   163: dup2_x2        
        //   164: pop2           
        //   165: iconst_3       
        //   166: anewarray       Ljava/lang/Object;
        //   169: dup_x2         
        //   170: dup_x2         
        //   171: pop            
        //   172: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   175: iconst_2       
        //   176: swap           
        //   177: aastore        
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   184: iconst_1       
        //   185: swap           
        //   186: aastore        
        //   187: dup_x1         
        //   188: swap           
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   195: astore          22
        //   197: aload           5
        //   199: aload           4
        //   201: aload_0        
        //   202: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //   205: lload           12
        //   207: iconst_3       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x2         
        //   212: dup_x2         
        //   213: pop            
        //   214: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   217: iconst_2       
        //   218: swap           
        //   219: aastore        
        //   220: dup_x2         
        //   221: dup_x2         
        //   222: pop            
        //   223: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   226: iconst_1       
        //   227: swap           
        //   228: aastore        
        //   229: dup_x1         
        //   230: swap           
        //   231: iconst_0       
        //   232: swap           
        //   233: aastore        
        //   234: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_f:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   237: astore          23
        //   239: aload           5
        //   241: aload           4
        //   243: aload_0        
        //   244: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   247: lload           12
        //   249: iconst_3       
        //   250: anewarray       Ljava/lang/Object;
        //   253: dup_x2         
        //   254: dup_x2         
        //   255: pop            
        //   256: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   259: iconst_2       
        //   260: swap           
        //   261: aastore        
        //   262: dup_x2         
        //   263: dup_x2         
        //   264: pop            
        //   265: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   268: iconst_1       
        //   269: swap           
        //   270: aastore        
        //   271: dup_x1         
        //   272: swap           
        //   273: iconst_0       
        //   274: swap           
        //   275: aastore        
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_f:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   279: astore          24
        //   281: aload           5
        //   283: aload           4
        //   285: aload_0        
        //   286: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //   289: iload           14
        //   291: i2c            
        //   292: dup_x2         
        //   293: pop            
        //   294: iload           15
        //   296: iload           16
        //   298: i2c            
        //   299: iconst_5       
        //   300: anewarray       Ljava/lang/Object;
        //   303: dup_x1         
        //   304: swap           
        //   305: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   308: iconst_4       
        //   309: swap           
        //   310: aastore        
        //   311: dup_x1         
        //   312: swap           
        //   313: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   316: iconst_3       
        //   317: swap           
        //   318: aastore        
        //   319: dup_x2         
        //   320: dup_x2         
        //   321: pop            
        //   322: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   325: iconst_2       
        //   326: swap           
        //   327: aastore        
        //   328: dup_x1         
        //   329: swap           
        //   330: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   333: iconst_1       
        //   334: swap           
        //   335: aastore        
        //   336: dup_x1         
        //   337: swap           
        //   338: iconst_0       
        //   339: swap           
        //   340: aastore        
        //   341: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_m:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   344: astore          25
        //   346: aload           5
        //   348: aload           4
        //   350: aload_0        
        //   351: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   354: iload           14
        //   356: i2c            
        //   357: dup_x2         
        //   358: pop            
        //   359: iload           15
        //   361: iload           16
        //   363: i2c            
        //   364: iconst_5       
        //   365: anewarray       Ljava/lang/Object;
        //   368: dup_x1         
        //   369: swap           
        //   370: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   373: iconst_4       
        //   374: swap           
        //   375: aastore        
        //   376: dup_x1         
        //   377: swap           
        //   378: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   381: iconst_3       
        //   382: swap           
        //   383: aastore        
        //   384: dup_x2         
        //   385: dup_x2         
        //   386: pop            
        //   387: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   390: iconst_2       
        //   391: swap           
        //   392: aastore        
        //   393: dup_x1         
        //   394: swap           
        //   395: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   398: iconst_1       
        //   399: swap           
        //   400: aastore        
        //   401: dup_x1         
        //   402: swap           
        //   403: iconst_0       
        //   404: swap           
        //   405: aastore        
        //   406: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_m:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__7;
        //   409: astore          26
        //   411: aload_0        
        //   412: aload           21
        //   414: lload           10
        //   416: iconst_2       
        //   417: anewarray       Ljava/lang/Object;
        //   420: dup_x2         
        //   421: dup_x2         
        //   422: pop            
        //   423: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   426: iconst_1       
        //   427: swap           
        //   428: aastore        
        //   429: dup_x1         
        //   430: swap           
        //   431: iconst_0       
        //   432: swap           
        //   433: aastore        
        //   434: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:([Ljava/lang/Object;)Z
        //   437: aload           19
        //   439: ifnull          481
        //   442: ifne            455
        //   445: goto            452
        //   448: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   451: athrow         
        //   452: aconst_null    
        //   453: astore          21
        //   455: aload_0        
        //   456: aload           22
        //   458: lload           10
        //   460: iconst_2       
        //   461: anewarray       Ljava/lang/Object;
        //   464: dup_x2         
        //   465: dup_x2         
        //   466: pop            
        //   467: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   470: iconst_1       
        //   471: swap           
        //   472: aastore        
        //   473: dup_x1         
        //   474: swap           
        //   475: iconst_0       
        //   476: swap           
        //   477: aastore        
        //   478: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:([Ljava/lang/Object;)Z
        //   481: aload           19
        //   483: lload_2        
        //   484: lconst_0       
        //   485: lcmp           
        //   486: iflt            533
        //   489: ifnull          531
        //   492: ifne            505
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: aconst_null    
        //   503: astore          22
        //   505: aload_0        
        //   506: aload           23
        //   508: lload           17
        //   510: iconst_2       
        //   511: anewarray       Ljava/lang/Object;
        //   514: dup_x2         
        //   515: dup_x2         
        //   516: pop            
        //   517: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   520: iconst_1       
        //   521: swap           
        //   522: aastore        
        //   523: dup_x1         
        //   524: swap           
        //   525: iconst_0       
        //   526: swap           
        //   527: aastore        
        //   528: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_F:([Ljava/lang/Object;)Z
        //   531: aload           19
        //   533: lload_2        
        //   534: lconst_0       
        //   535: lcmp           
        //   536: iflt            583
        //   539: ifnull          581
        //   542: ifne            555
        //   545: goto            552
        //   548: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   551: athrow         
        //   552: aconst_null    
        //   553: astore          23
        //   555: aload_0        
        //   556: aload           24
        //   558: lload           17
        //   560: iconst_2       
        //   561: anewarray       Ljava/lang/Object;
        //   564: dup_x2         
        //   565: dup_x2         
        //   566: pop            
        //   567: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   570: iconst_1       
        //   571: swap           
        //   572: aastore        
        //   573: dup_x1         
        //   574: swap           
        //   575: iconst_0       
        //   576: swap           
        //   577: aastore        
        //   578: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_F:([Ljava/lang/Object;)Z
        //   581: aload           19
        //   583: lload_2        
        //   584: lconst_0       
        //   585: lcmp           
        //   586: ifle            633
        //   589: ifnull          631
        //   592: ifne            605
        //   595: goto            602
        //   598: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   601: athrow         
        //   602: aconst_null    
        //   603: astore          24
        //   605: aload_0        
        //   606: lload           8
        //   608: aload           25
        //   610: iconst_2       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x1         
        //   615: swap           
        //   616: iconst_1       
        //   617: swap           
        //   618: aastore        
        //   619: dup_x2         
        //   620: dup_x2         
        //   621: pop            
        //   622: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   625: iconst_0       
        //   626: swap           
        //   627: aastore        
        //   628: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_J:([Ljava/lang/Object;)Z
        //   631: aload           19
        //   633: ifnull          675
        //   636: ifne            649
        //   639: goto            646
        //   642: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   645: athrow         
        //   646: aconst_null    
        //   647: astore          25
        //   649: aload_0        
        //   650: lload           8
        //   652: aload           26
        //   654: iconst_2       
        //   655: anewarray       Ljava/lang/Object;
        //   658: dup_x1         
        //   659: swap           
        //   660: iconst_1       
        //   661: swap           
        //   662: aastore        
        //   663: dup_x2         
        //   664: dup_x2         
        //   665: pop            
        //   666: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   669: iconst_0       
        //   670: swap           
        //   671: aastore        
        //   672: invokespecial   me/frep/vulcan/spigot/Vulcan_e3.Vulcan_J:([Ljava/lang/Object;)Z
        //   675: ifne            681
        //   678: aconst_null    
        //   679: astore          26
        //   681: aconst_null    
        //   682: astore          27
        //   684: aload           21
        //   686: aload           19
        //   688: ifnull          703
        //   691: ifnull          705
        //   694: goto            701
        //   697: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   700: athrow         
        //   701: aload           21
        //   703: astore          27
        //   705: aload           22
        //   707: aload           19
        //   709: ifnull          826
        //   712: ifnull          824
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: aload           27
        //   724: aload           19
        //   726: ifnull          822
        //   729: goto            736
        //   732: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   735: athrow         
        //   736: lload_2        
        //   737: lconst_0       
        //   738: lcmp           
        //   739: iflt            815
        //   742: ifnull          813
        //   745: goto            752
        //   748: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   751: athrow         
        //   752: aload           5
        //   754: aload           19
        //   756: lload_2        
        //   757: lconst_0       
        //   758: lcmp           
        //   759: ifle            828
        //   762: ifnull          826
        //   765: goto            772
        //   768: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   771: athrow         
        //   772: aload           22
        //   774: iconst_1       
        //   775: anewarray       Ljava/lang/Object;
        //   778: dup_x1         
        //   779: swap           
        //   780: iconst_0       
        //   781: swap           
        //   782: aastore        
        //   783: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //   786: aload           5
        //   788: aload           27
        //   790: iconst_1       
        //   791: anewarray       Ljava/lang/Object;
        //   794: dup_x1         
        //   795: swap           
        //   796: iconst_0       
        //   797: swap           
        //   798: aastore        
        //   799: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //   802: dcmpg          
        //   803: ifge            824
        //   806: goto            813
        //   809: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   812: athrow         
        //   813: aload           22
        //   815: goto            822
        //   818: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   821: athrow         
        //   822: astore          27
        //   824: aload           23
        //   826: aload           19
        //   828: ifnull          945
        //   831: ifnull          943
        //   834: goto            841
        //   837: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   840: athrow         
        //   841: aload           27
        //   843: aload           19
        //   845: ifnull          941
        //   848: goto            855
        //   851: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: lload_2        
        //   856: lconst_0       
        //   857: lcmp           
        //   858: iflt            934
        //   861: ifnull          932
        //   864: goto            871
        //   867: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   870: athrow         
        //   871: aload           5
        //   873: aload           19
        //   875: lload_2        
        //   876: lconst_0       
        //   877: lcmp           
        //   878: iflt            947
        //   881: ifnull          945
        //   884: goto            891
        //   887: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   890: athrow         
        //   891: aload           23
        //   893: iconst_1       
        //   894: anewarray       Ljava/lang/Object;
        //   897: dup_x1         
        //   898: swap           
        //   899: iconst_0       
        //   900: swap           
        //   901: aastore        
        //   902: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //   905: aload           5
        //   907: aload           27
        //   909: iconst_1       
        //   910: anewarray       Ljava/lang/Object;
        //   913: dup_x1         
        //   914: swap           
        //   915: iconst_0       
        //   916: swap           
        //   917: aastore        
        //   918: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //   921: dcmpg          
        //   922: ifge            943
        //   925: goto            932
        //   928: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   931: athrow         
        //   932: aload           23
        //   934: goto            941
        //   937: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   940: athrow         
        //   941: astore          27
        //   943: aload           24
        //   945: aload           19
        //   947: ifnull          1064
        //   950: ifnull          1062
        //   953: goto            960
        //   956: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   959: athrow         
        //   960: aload           27
        //   962: aload           19
        //   964: ifnull          1060
        //   967: goto            974
        //   970: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   973: athrow         
        //   974: lload_2        
        //   975: lconst_0       
        //   976: lcmp           
        //   977: iflt            1053
        //   980: ifnull          1051
        //   983: goto            990
        //   986: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   989: athrow         
        //   990: aload           5
        //   992: aload           19
        //   994: lload_2        
        //   995: lconst_0       
        //   996: lcmp           
        //   997: iflt            1066
        //  1000: ifnull          1064
        //  1003: goto            1010
        //  1006: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1009: athrow         
        //  1010: aload           24
        //  1012: iconst_1       
        //  1013: anewarray       Ljava/lang/Object;
        //  1016: dup_x1         
        //  1017: swap           
        //  1018: iconst_0       
        //  1019: swap           
        //  1020: aastore        
        //  1021: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1024: aload           5
        //  1026: aload           27
        //  1028: iconst_1       
        //  1029: anewarray       Ljava/lang/Object;
        //  1032: dup_x1         
        //  1033: swap           
        //  1034: iconst_0       
        //  1035: swap           
        //  1036: aastore        
        //  1037: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1040: dcmpg          
        //  1041: ifge            1062
        //  1044: goto            1051
        //  1047: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1050: athrow         
        //  1051: aload           24
        //  1053: goto            1060
        //  1056: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1059: athrow         
        //  1060: astore          27
        //  1062: aload           25
        //  1064: aload           19
        //  1066: ifnull          1183
        //  1069: ifnull          1181
        //  1072: goto            1079
        //  1075: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1078: athrow         
        //  1079: aload           27
        //  1081: aload           19
        //  1083: ifnull          1179
        //  1086: goto            1093
        //  1089: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1092: athrow         
        //  1093: lload_2        
        //  1094: lconst_0       
        //  1095: lcmp           
        //  1096: iflt            1172
        //  1099: ifnull          1170
        //  1102: goto            1109
        //  1105: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1108: athrow         
        //  1109: aload           5
        //  1111: aload           19
        //  1113: lload_2        
        //  1114: lconst_0       
        //  1115: lcmp           
        //  1116: iflt            1185
        //  1119: ifnull          1183
        //  1122: goto            1129
        //  1125: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1128: athrow         
        //  1129: aload           25
        //  1131: iconst_1       
        //  1132: anewarray       Ljava/lang/Object;
        //  1135: dup_x1         
        //  1136: swap           
        //  1137: iconst_0       
        //  1138: swap           
        //  1139: aastore        
        //  1140: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1143: aload           5
        //  1145: aload           27
        //  1147: iconst_1       
        //  1148: anewarray       Ljava/lang/Object;
        //  1151: dup_x1         
        //  1152: swap           
        //  1153: iconst_0       
        //  1154: swap           
        //  1155: aastore        
        //  1156: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1159: dcmpg          
        //  1160: ifge            1181
        //  1163: goto            1170
        //  1166: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1169: athrow         
        //  1170: aload           25
        //  1172: goto            1179
        //  1175: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1178: athrow         
        //  1179: astore          27
        //  1181: aload           26
        //  1183: aload           19
        //  1185: ifnull          1302
        //  1188: ifnull          1300
        //  1191: goto            1198
        //  1194: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1197: athrow         
        //  1198: aload           27
        //  1200: aload           19
        //  1202: ifnull          1298
        //  1205: goto            1212
        //  1208: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1211: athrow         
        //  1212: lload_2        
        //  1213: lconst_0       
        //  1214: lcmp           
        //  1215: ifle            1291
        //  1218: ifnull          1289
        //  1221: goto            1228
        //  1224: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1227: athrow         
        //  1228: aload           5
        //  1230: lload_2        
        //  1231: lconst_0       
        //  1232: lcmp           
        //  1233: iflt            1302
        //  1236: aload           19
        //  1238: ifnull          1302
        //  1241: goto            1248
        //  1244: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: aload           26
        //  1250: iconst_1       
        //  1251: anewarray       Ljava/lang/Object;
        //  1254: dup_x1         
        //  1255: swap           
        //  1256: iconst_0       
        //  1257: swap           
        //  1258: aastore        
        //  1259: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1262: aload           5
        //  1264: aload           27
        //  1266: iconst_1       
        //  1267: anewarray       Ljava/lang/Object;
        //  1270: dup_x1         
        //  1271: swap           
        //  1272: iconst_0       
        //  1273: swap           
        //  1274: aastore        
        //  1275: invokevirtual   me/frep/vulcan/spigot/Vulcan__7.Vulcan_R:([Ljava/lang/Object;)D
        //  1278: dcmpg          
        //  1279: ifge            1300
        //  1282: goto            1289
        //  1285: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1288: athrow         
        //  1289: aload           26
        //  1291: goto            1298
        //  1294: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1297: athrow         
        //  1298: astore          27
        //  1300: aload           27
        //  1302: ifnonnull       1311
        //  1305: aconst_null    
        //  1306: areturn        
        //  1307: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1310: athrow         
        //  1311: aconst_null    
        //  1312: astore          28
        //  1314: aload           27
        //  1316: aload           21
        //  1318: aload           19
        //  1320: lload_2        
        //  1321: lconst_0       
        //  1322: lcmp           
        //  1323: ifle            1353
        //  1326: ifnull          1351
        //  1329: if_acmpne       1347
        //  1332: goto            1339
        //  1335: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1338: athrow         
        //  1339: getstatic       me/frep/vulcan/spigot/Vulcan_L.WEST:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1342: astore          28
        //  1344: goto            1460
        //  1347: aload           27
        //  1349: aload           22
        //  1351: aload           19
        //  1353: lload_2        
        //  1354: lconst_0       
        //  1355: lcmp           
        //  1356: ifle            1386
        //  1359: ifnull          1384
        //  1362: if_acmpne       1380
        //  1365: goto            1372
        //  1368: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1371: athrow         
        //  1372: getstatic       me/frep/vulcan/spigot/Vulcan_L.EAST:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1375: astore          28
        //  1377: goto            1460
        //  1380: aload           27
        //  1382: aload           23
        //  1384: aload           19
        //  1386: lload_2        
        //  1387: lconst_0       
        //  1388: lcmp           
        //  1389: ifle            1419
        //  1392: ifnull          1417
        //  1395: if_acmpne       1413
        //  1398: goto            1405
        //  1401: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1404: athrow         
        //  1405: getstatic       me/frep/vulcan/spigot/Vulcan_L.DOWN:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1408: astore          28
        //  1410: goto            1460
        //  1413: aload           27
        //  1415: aload           24
        //  1417: aload           19
        //  1419: ifnull          1444
        //  1422: if_acmpne       1440
        //  1425: goto            1432
        //  1428: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1431: athrow         
        //  1432: getstatic       me/frep/vulcan/spigot/Vulcan_L.UP:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1435: astore          28
        //  1437: goto            1460
        //  1440: aload           27
        //  1442: aload           25
        //  1444: if_acmpne       1455
        //  1447: getstatic       me/frep/vulcan/spigot/Vulcan_L.NORTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1450: astore          28
        //  1452: goto            1460
        //  1455: getstatic       me/frep/vulcan/spigot/Vulcan_L.SOUTH:Lme/frep/vulcan/spigot/Vulcan_L;
        //  1458: astore          28
        //  1460: new             Lme/frep/vulcan/spigot/Vulcan_Ns;
        //  1463: dup            
        //  1464: aload           27
        //  1466: aload           28
        //  1468: invokespecial   me/frep/vulcan/spigot/Vulcan_Ns.<init>:(Lme/frep/vulcan/spigot/Vulcan__7;Lme/frep/vulcan/spigot/Vulcan_L;)V
        //  1471: aload           19
        //  1473: ifnonnull       1489
        //  1476: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //  1479: istore          20
        //  1481: iinc            20, 1
        //  1484: iload           20
        //  1486: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  1489: areturn        
        //    StackMapTable: 00 83 FF 01 C0 00 15 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 01 07 00 3B 03 02 59 01 50 07 00 3B 03 02 59 01 FF 00 01 00 15 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 01 07 00 53 4E 07 00 3B 03 02 59 01 FF 00 01 00 15 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 01 07 00 53 4E 07 00 3B 03 02 59 01 FF 00 01 00 15 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 01 07 00 53 48 07 00 3B 03 02 59 01 05 FF 00 0F 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 01 07 00 3B 03 41 07 00 67 FF 00 01 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 00 4C 07 00 3B 03 49 07 00 3B 43 07 00 67 4B 07 00 3B 03 4F 07 00 3B 43 07 00 67 64 07 00 3B 03 41 07 00 67 42 07 00 3B 43 07 00 67 01 41 07 00 67 FF 00 01 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 07 00 67 07 00 53 48 07 00 3B 03 49 07 00 3B 43 07 00 67 4B 07 00 3B 03 4F 07 00 3B 43 07 00 67 64 07 00 3B 03 41 07 00 67 42 07 00 3B 43 07 00 67 01 41 07 00 67 FF 00 01 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 07 00 67 07 00 53 48 07 00 3B 03 49 07 00 3B 43 07 00 67 4B 07 00 3B 03 4F 07 00 3B 43 07 00 67 64 07 00 3B 03 41 07 00 67 42 07 00 3B 43 07 00 67 01 41 07 00 67 FF 00 01 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 07 00 67 07 00 53 48 07 00 3B 03 49 07 00 3B 43 07 00 67 4B 07 00 3B 03 4F 07 00 3B 43 07 00 67 64 07 00 3B 03 41 07 00 67 42 07 00 3B 43 07 00 67 01 41 07 00 67 FF 00 01 00 16 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 00 02 07 00 67 07 00 53 48 07 00 3B 03 49 07 00 3B 43 07 00 67 4B 07 00 3B 03 4F 07 00 3B 43 07 00 67 64 07 00 3B 03 41 07 00 67 42 07 00 3B 43 07 00 67 01 41 07 00 67 44 07 00 3B 03 FF 00 17 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 01 07 00 3B 03 07 FF 00 03 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 02 07 00 67 07 00 67 FF 00 01 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 03 07 00 67 07 00 67 07 00 53 4E 07 00 3B 03 07 FF 00 03 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 02 07 00 67 07 00 67 FF 00 01 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 03 07 00 67 07 00 67 07 00 53 4E 07 00 3B 03 07 FF 00 03 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 02 07 00 67 07 00 67 FF 00 01 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 03 07 00 67 07 00 67 07 00 53 48 07 00 3B 03 07 FF 00 03 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 05 00 02 07 00 67 07 00 67 0A FF 00 04 00 17 07 00 02 07 00 51 04 07 00 67 07 00 67 04 04 04 04 01 01 01 04 07 00 53 00 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 67 07 00 A2 00 00 5C 07 00 B7
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  411    445    448    452    Ljava/lang/RuntimeException;
        //  481    495    498    502    Ljava/lang/RuntimeException;
        //  531    545    548    552    Ljava/lang/RuntimeException;
        //  581    595    598    602    Ljava/lang/RuntimeException;
        //  631    639    642    646    Ljava/lang/RuntimeException;
        //  684    694    697    701    Ljava/lang/RuntimeException;
        //  705    715    718    722    Ljava/lang/RuntimeException;
        //  712    729    732    736    Ljava/lang/RuntimeException;
        //  722    745    748    752    Ljava/lang/RuntimeException;
        //  736    765    768    772    Ljava/lang/RuntimeException;
        //  752    806    809    813    Ljava/lang/RuntimeException;
        //  772    815    818    822    Ljava/lang/RuntimeException;
        //  826    834    837    841    Ljava/lang/RuntimeException;
        //  831    848    851    855    Ljava/lang/RuntimeException;
        //  841    864    867    871    Ljava/lang/RuntimeException;
        //  855    884    887    891    Ljava/lang/RuntimeException;
        //  871    925    928    932    Ljava/lang/RuntimeException;
        //  891    934    937    941    Ljava/lang/RuntimeException;
        //  945    953    956    960    Ljava/lang/RuntimeException;
        //  950    967    970    974    Ljava/lang/RuntimeException;
        //  960    983    986    990    Ljava/lang/RuntimeException;
        //  974    1003   1006   1010   Ljava/lang/RuntimeException;
        //  990    1044   1047   1051   Ljava/lang/RuntimeException;
        //  1010   1053   1056   1060   Ljava/lang/RuntimeException;
        //  1064   1072   1075   1079   Ljava/lang/RuntimeException;
        //  1069   1086   1089   1093   Ljava/lang/RuntimeException;
        //  1079   1102   1105   1109   Ljava/lang/RuntimeException;
        //  1093   1122   1125   1129   Ljava/lang/RuntimeException;
        //  1109   1163   1166   1170   Ljava/lang/RuntimeException;
        //  1129   1172   1175   1179   Ljava/lang/RuntimeException;
        //  1183   1191   1194   1198   Ljava/lang/RuntimeException;
        //  1188   1205   1208   1212   Ljava/lang/RuntimeException;
        //  1198   1221   1224   1228   Ljava/lang/RuntimeException;
        //  1212   1241   1244   1248   Ljava/lang/RuntimeException;
        //  1228   1282   1285   1289   Ljava/lang/RuntimeException;
        //  1248   1291   1294   1298   Ljava/lang/RuntimeException;
        //  1302   1307   1307   1311   Ljava/lang/RuntimeException;
        //  1314   1332   1335   1339   Ljava/lang/RuntimeException;
        //  1351   1365   1368   1372   Ljava/lang/RuntimeException;
        //  1384   1398   1401   1405   Ljava/lang/RuntimeException;
        //  1417   1425   1428   1432   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0722:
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
    
    private boolean Vulcan_i(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final long n = Vulcan_e3.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0174: {
            double n2 = 0.0;
            double n6 = 0.0;
            Label_0158: {
                double n5 = 0.0;
                Label_0137: {
                    Label_0121: {
                        int n4 = 0;
                        Label_0100: {
                            String s = null;
                            Label_0084: {
                                int n3 = 0;
                                Label_0055: {
                                    Label_0046: {
                                        Vulcan__7 vulcan__8;
                                        try {
                                            final Vulcan__7 vulcan__9;
                                            vulcan__8 = (vulcan__9 = vulcan__7);
                                            if (vulcan_b == null) {
                                                break Label_0055;
                                            }
                                            if (vulcan__8 == null) {
                                                break Label_0046;
                                            }
                                            break Label_0046;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (vulcan__8 == null) {
                                                n2 = 0;
                                                return n2 != 0.0;
                                            }
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    Vulcan__7 vulcan__9 = vulcan__7;
                                    try {
                                        n3 = (n4 = (int)(n5 = (n6 = (n2 = dcmpl(vulcan__9.Vulcan_h, this.Vulcan_a)))));
                                        final String s3;
                                        final String s2;
                                        s = (s2 = (s3 = vulcan_b));
                                        if (n <= 0L) {
                                            break Label_0100;
                                        }
                                        if (s == null) {
                                            break Label_0100;
                                        }
                                        if (n3 >= 0) {
                                            break Label_0084;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (n3 < 0) {
                                        return false;
                                    }
                                    n5 = (n4 = (int)(n6 = (n2 = dcmpg(vulcan__7.Vulcan_h, this.Vulcan_E))));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                final String s2;
                                final String s3 = s2 = vulcan_b;
                                if (n < 0L) {
                                    break Label_0137;
                                }
                                if (s == null) {
                                    break Label_0137;
                                }
                                if (n4 <= 0) {
                                    break Label_0121;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (n4 > 0) {
                                return false;
                            }
                            n6 = (n5 = (n2 = dcmpl(vulcan__7.Vulcan_L, this.Vulcan_i)));
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        final String s2;
                        final String s3 = s2 = vulcan_b;
                        if (n <= 0L) {
                            break Label_0174;
                        }
                        if (s2 == null) {
                            break Label_0174;
                        }
                        if (n5 >= 0) {
                            break Label_0158;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (n5 < 0) {
                        return false;
                    }
                    n2 = (n6 = dcmpg(vulcan__7.Vulcan_L, this.Vulcan_e));
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                final String s3 = vulcan_b;
                if (s3 == null) {
                    return n2 != 0.0;
                }
                if (n6 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        double n2 = true ? 1 : 0;
        return n2 != 0.0;
        n2 = 0;
        return n2 != 0.0;
    }
    
    private boolean Vulcan_F(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final long n = Vulcan_e3.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0174: {
            double n2 = 0.0;
            double n6 = 0.0;
            Label_0158: {
                double n5 = 0.0;
                Label_0137: {
                    Label_0121: {
                        int n4 = 0;
                        Label_0100: {
                            String s = null;
                            Label_0084: {
                                int n3 = 0;
                                Label_0055: {
                                    Label_0046: {
                                        Vulcan__7 vulcan__8;
                                        try {
                                            final Vulcan__7 vulcan__9;
                                            vulcan__8 = (vulcan__9 = vulcan__7);
                                            if (vulcan_b == null) {
                                                break Label_0055;
                                            }
                                            if (vulcan__8 == null) {
                                                break Label_0046;
                                            }
                                            break Label_0046;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (vulcan__8 == null) {
                                                n2 = 0;
                                                return n2 != 0.0;
                                            }
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    Vulcan__7 vulcan__9 = vulcan__7;
                                    try {
                                        n3 = (n4 = (int)(n5 = (n6 = (n2 = dcmpl(vulcan__9.Vulcan_N, this.Vulcan_I)))));
                                        final String s3;
                                        final String s2;
                                        s = (s2 = (s3 = vulcan_b));
                                        if (n <= 0L) {
                                            break Label_0100;
                                        }
                                        if (s == null) {
                                            break Label_0100;
                                        }
                                        if (n3 >= 0) {
                                            break Label_0084;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (n3 < 0) {
                                        return false;
                                    }
                                    n5 = (n4 = (int)(n6 = (n2 = dcmpg(vulcan__7.Vulcan_N, this.Vulcan_z))));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                final String s2;
                                final String s3 = s2 = vulcan_b;
                                if (n <= 0L) {
                                    break Label_0137;
                                }
                                if (s == null) {
                                    break Label_0137;
                                }
                                if (n4 <= 0) {
                                    break Label_0121;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (n4 > 0) {
                                return false;
                            }
                            n6 = (n5 = (n2 = dcmpl(vulcan__7.Vulcan_L, this.Vulcan_i)));
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        final String s2;
                        final String s3 = s2 = vulcan_b;
                        if (n < 0L) {
                            break Label_0174;
                        }
                        if (s2 == null) {
                            break Label_0174;
                        }
                        if (n5 >= 0) {
                            break Label_0158;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (n5 < 0) {
                        return false;
                    }
                    n2 = (n6 = dcmpg(vulcan__7.Vulcan_L, this.Vulcan_e));
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                final String s3 = vulcan_b;
                if (s3 == null) {
                    return n2 != 0.0;
                }
                if (n6 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        double n2 = true ? 1 : 0;
        return n2 != 0.0;
        n2 = 0;
        return n2 != 0.0;
    }
    
    private boolean Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[1];
        final long n = Vulcan_e3.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0180: {
            double n2 = 0.0;
            double n6 = 0.0;
            Label_0163: {
                double n5 = 0.0;
                Label_0142: {
                    Label_0125: {
                        int n4 = 0;
                        Label_0104: {
                            String s = null;
                            Label_0087: {
                                int n3 = 0;
                                Label_0058: {
                                    Label_0048: {
                                        Vulcan__7 vulcan__8;
                                        try {
                                            final Vulcan__7 vulcan__9;
                                            vulcan__8 = (vulcan__9 = vulcan__7);
                                            if (vulcan_b == null) {
                                                break Label_0058;
                                            }
                                            if (vulcan__8 == null) {
                                                break Label_0048;
                                            }
                                            break Label_0048;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (vulcan__8 == null) {
                                                n2 = 0;
                                                return n2 != 0.0;
                                            }
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    Vulcan__7 vulcan__9 = vulcan__7;
                                    try {
                                        n3 = (n4 = (int)(n5 = (n6 = (n2 = dcmpl(vulcan__9.Vulcan_N, this.Vulcan_I)))));
                                        final String s3;
                                        final String s2;
                                        s = (s2 = (s3 = vulcan_b));
                                        if (n < 0L) {
                                            break Label_0104;
                                        }
                                        if (s == null) {
                                            break Label_0104;
                                        }
                                        if (n3 >= 0) {
                                            break Label_0087;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (n3 < 0) {
                                        return false;
                                    }
                                    n5 = (n4 = (int)(n6 = (n2 = dcmpg(vulcan__7.Vulcan_N, this.Vulcan_z))));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                final String s2;
                                final String s3 = s2 = vulcan_b;
                                if (n <= 0L) {
                                    break Label_0142;
                                }
                                if (s == null) {
                                    break Label_0142;
                                }
                                if (n4 <= 0) {
                                    break Label_0125;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (n4 > 0) {
                                return false;
                            }
                            n6 = (n5 = (n2 = dcmpl(vulcan__7.Vulcan_h, this.Vulcan_a)));
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        final String s2;
                        final String s3 = s2 = vulcan_b;
                        if (n <= 0L) {
                            break Label_0180;
                        }
                        if (s2 == null) {
                            break Label_0180;
                        }
                        if (n5 >= 0) {
                            break Label_0163;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (n5 < 0) {
                        return false;
                    }
                    n2 = (n6 = dcmpg(vulcan__7.Vulcan_h, this.Vulcan_E));
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                final String s3 = vulcan_b;
                if (s3 == null) {
                    return n2 != 0.0;
                }
                if (n6 > 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        double n2 = true ? 1 : 0;
        return n2 != 0.0;
        n2 = 0;
        return n2 != 0.0;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String[] b = Vulcan_e3.b;
        return sb.append(b[4]).append(this.Vulcan_I).append(b[2]).append(this.Vulcan_a).append(b[0]).append(this.Vulcan_i).append(b[6]).append(this.Vulcan_z).append(b[0]).append(this.Vulcan_E).append(b[0]).append(this.Vulcan_e).append("]").toString();
    }
    
    public boolean Vulcan_E(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_e3.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_I:D
        //    27: invokestatic    java/lang/Double.isNaN:(D)Z
        //    30: aload           4
        //    32: ifnull          191
        //    35: ifne            190
        //    38: goto            45
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    44: athrow         
        //    45: aload_0        
        //    46: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_a:D
        //    49: invokestatic    java/lang/Double.isNaN:(D)Z
        //    52: aload           4
        //    54: ifnull          191
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: ifne            190
        //    67: goto            74
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: aload_0        
        //    75: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_i:D
        //    78: invokestatic    java/lang/Double.isNaN:(D)Z
        //    81: aload           4
        //    83: ifnull          191
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: ifne            190
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload_0        
        //   104: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_z:D
        //   107: invokestatic    java/lang/Double.isNaN:(D)Z
        //   110: aload           4
        //   112: ifnull          191
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: ifne            190
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: aload_0        
        //   133: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_E:D
        //   136: invokestatic    java/lang/Double.isNaN:(D)Z
        //   139: aload           4
        //   141: ifnull          191
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: ifne            190
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: aload_0        
        //   162: getfield        me/frep/vulcan/spigot/Vulcan_e3.Vulcan_e:D
        //   165: invokestatic    java/lang/Double.isNaN:(D)Z
        //   168: aload           4
        //   170: ifnull          191
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: ifeq            194
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/Vulcan_e3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: iconst_1       
        //   191: goto            195
        //   194: iconst_0       
        //   195: ireturn        
        //    StackMapTable: 00 19 FF 00 29 00 04 07 00 02 07 00 51 04 07 00 53 00 01 07 00 3B 03 4E 07 00 3B 43 01 45 07 00 3B 03 4E 07 00 3B 43 01 45 07 00 3B 03 4E 07 00 3B 43 01 45 07 00 3B 03 4E 07 00 3B 43 01 45 07 00 3B 03 4E 07 00 3B 43 01 45 07 00 3B 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     38     41     45     Ljava/lang/RuntimeException;
        //  35     57     60     64     Ljava/lang/RuntimeException;
        //  45     67     70     74     Ljava/lang/RuntimeException;
        //  64     86     89     93     Ljava/lang/RuntimeException;
        //  74     96     99     103    Ljava/lang/RuntimeException;
        //  93     115    118    122    Ljava/lang/RuntimeException;
        //  103    125    128    132    Ljava/lang/RuntimeException;
        //  122    144    147    151    Ljava/lang/RuntimeException;
        //  132    154    157    161    Ljava/lang/RuntimeException;
        //  151    173    176    180    Ljava/lang/RuntimeException;
        //  161    183    186    190    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0045:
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
        a = Vulcan_a.a(1661765327080671868L, 3427350703775347520L, MethodHandles.lookup().lookupClass()).a(57276915796067L);
        final long n = Vulcan_e3.a ^ 0x66FEE70A2980L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[7];
        int n2 = 0;
        String s;
        int n3 = (s = " iu\u0085mO\u00de$\u0010»ap\u0092²\u009chµ\u00d6\u001a\u0016\u00e6½´\u00e8\u00e4\b iu\u0085mO\u00de$\u0018\u0093\u008a\u0083®H6©¢\u00cf\u00ee\u0000&\u00fe\u00f5\u0092a4µjr8\u0081W7\b\u00f0o®\u00c05\u00e3\u007f\u001f").length();
        int n4 = 8;
        int n5 = -1;
    Label_0141:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0141;
                            }
                            n3 = (s = "\u00c5\u008c\u00f4\u001f\u0006\u00deDg?\u00f0\u000f\u00ec\u0018\u00c0\u00d7\u00e1\b*+\u00e7\u00d6<\u0000©³").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0141;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
