// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.io.Writer;
import java.io.StringWriter;
import java.io.IOException;

class Vulcan_e9
{
    private static final String[][] Vulcan_X;
    private static final String[][] Vulcan_v;
    static final String[][] Vulcan_g;
    static final String[][] Vulcan_Q;
    public static final Vulcan_e9 Vulcan_B;
    public static final Vulcan_e9 Vulcan_n;
    public static final Vulcan_e9 Vulcan_S;
    private final Vulcan__K Vulcan_y;
    private static final long a;
    private static final String[] b;
    
    static void Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_e9 vulcan_e9 = (Vulcan_e9)array[1];
        final long value = Vulcan_e9.a ^ longValue ^ 0x389DFEE44F6CL;
        vulcan_e9.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_X, new Long(value) });
        vulcan_e9.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_g, new Long(value) });
        vulcan_e9.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_Q, new Long(value) });
    }
    
    public Vulcan_e9() {
        this.Vulcan_y = new Vulcan_ei();
    }
    
    Vulcan_e9(final Vulcan__K vulcan_y) {
        this.Vulcan_y = vulcan_y;
    }
    
    public void Vulcan_V(final Object[] array) {
        final String[][] array2 = (String[][])array[0];
        final long value = Vulcan_e9.a ^ (long)array[1] ^ 0x316A074CCF26L;
        int i = 0;
        try {
            while (i < array2.length) {
                this.Vulcan_K(new Object[] { array2[i][0], new Long(value), new Integer(Integer.parseInt(array2[i][1])) });
                ++i;
            }
        }
        catch (final Vulcan_Qd vulcan_Qd) {
            throw a(vulcan_Qd);
        }
    }
    
    public void Vulcan_K(final Object[] array) {
        this.Vulcan_y.Vulcan_y(new Object[] { new Long(Vulcan_e9.a ^ (long)array[1] ^ 0x7DD26D9993E0L), array[0], new Integer((int)array[2]) });
    }
    
    public String Vulcan_K(final Object[] array) {
        return this.Vulcan_y.Vulcan_L(new Object[] { new Long(Vulcan_e9.a ^ (long)array[1] ^ 0xEA38FF0B490L), new Integer((int)array[0]) });
    }
    
    public int Vulcan_D(final Object[] array) {
        return this.Vulcan_y.Vulcan_v(new Object[] { new Long(Vulcan_e9.a ^ (long)array[0] ^ 0x5090F3A8371FL), array[1] });
    }
    
    public String Vulcan_d(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan_e9.a ^ (long)array[1] ^ 0x2E13B004B842L;
        final StringWriter vulcan_t = this.Vulcan_t(new Object[] { s });
        try {
            this.Vulcan_L(new Object[] { vulcan_t, s, new Long(value) });
        }
        catch (final IOException ex) {
            throw new Vulcan_Qd(ex);
        }
        return vulcan_t.toString();
    }
    
    public void Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_e9.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: lload_3        
        //    34: dup2           
        //    35: ldc2_w          37649754037168
        //    38: lxor           
        //    39: lstore          6
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    45: aload           5
        //    47: invokevirtual   java/lang/String.length:()I
        //    50: istore          9
        //    52: istore          8
        //    54: iconst_0       
        //    55: istore          10
        //    57: iload           10
        //    59: iload           9
        //    61: if_icmpge       255
        //    64: aload           5
        //    66: iload           10
        //    68: invokevirtual   java/lang/String.charAt:(I)C
        //    71: istore          11
        //    73: aload_0        
        //    74: iload           11
        //    76: lload           6
        //    78: iconst_2       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: new             Ljava/lang/Long;
        //    88: dup_x2         
        //    89: dup_x2         
        //    90: pop            
        //    91: invokespecial   java/lang/Long.<init>:(J)V
        //    94: iconst_1       
        //    95: swap           
        //    96: aastore        
        //    97: dup_x1         
        //    98: swap           
        //    99: new             Ljava/lang/Integer;
        //   102: dup_x1         
        //   103: swap           
        //   104: invokespecial   java/lang/Integer.<init>:(I)V
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokevirtual   ac/vulcan/anticheat/Vulcan_e9.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/String;
        //   113: astore          12
        //   115: iload           8
        //   117: ifeq            241
        //   120: aload           12
        //   122: ifnonnull       222
        //   125: goto            132
        //   128: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   131: athrow         
        //   132: iload           11
        //   134: lload_3        
        //   135: lconst_0       
        //   136: lcmp           
        //   137: iflt            206
        //   140: bipush          127
        //   142: if_icmple       198
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: aload_2        
        //   153: getstatic       ac/vulcan/anticheat/Vulcan_e9.b:[Ljava/lang/String;
        //   156: sipush          192
        //   159: aaload         
        //   160: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   163: aload_2        
        //   164: iload           11
        //   166: bipush          10
        //   168: invokestatic    java/lang/Integer.toString:(II)Ljava/lang/String;
        //   171: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   174: aload_2        
        //   175: bipush          59
        //   177: invokevirtual   java/io/Writer.write:(I)V
        //   180: iload           8
        //   182: lload_3        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            252
        //   188: ifne            247
        //   191: goto            198
        //   194: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   197: athrow         
        //   198: aload_2        
        //   199: iload           11
        //   201: invokevirtual   java/io/Writer.write:(I)V
        //   204: iload           8
        //   206: lload_3        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: iflt            252
        //   212: ifne            247
        //   215: goto            222
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   221: athrow         
        //   222: aload_2        
        //   223: bipush          38
        //   225: invokevirtual   java/io/Writer.write:(I)V
        //   228: aload_2        
        //   229: aload           12
        //   231: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   234: goto            241
        //   237: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   240: athrow         
        //   241: aload_2        
        //   242: bipush          59
        //   244: invokevirtual   java/io/Writer.write:(I)V
        //   247: iinc            10, 1
        //   250: iload           8
        //   252: ifne            57
        //   255: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  115    125    128    132    Ljava/io/IOException;
        //  120    145    148    152    Ljava/io/IOException;
        //  132    191    194    198    Ljava/io/IOException;
        //  152    215    218    222    Ljava/io/IOException;
        //  198    234    237    241    Ljava/io/IOException;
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
    
    public String Vulcan_M(final Object[] array) {
        final String s = (String)array[0];
        final long value = Vulcan_e9.a ^ (long)array[1] ^ 0x351DF139FCB4L;
        final int index = s.indexOf(38);
        try {
            if (index < 0) {
                return s;
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        final StringWriter vulcan_t = this.Vulcan_t(new Object[] { s });
        try {
            this.Vulcan_Z(new Object[] { vulcan_t, new Long(value), s, new Integer(index) });
        }
        catch (final IOException ex2) {
            throw new Vulcan_Qd(ex2);
        }
        return vulcan_t.toString();
    }
    
    private StringWriter Vulcan_t(final Object[] array) {
        final String s = (String)array[0];
        return new StringWriter((int)(s.length() + s.length() * 0.1));
    }
    
    public void Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final Writer writer = (Writer)array[1];
        final String str = (String)array[2];
        final long value = Vulcan_e9.a ^ longValue ^ 0x77772CCCCC6CL;
        final boolean vulcan_t = ac.vulcan.anticheat.Vulcan_B.Vulcan_t();
        final int index = str.indexOf(38);
        final boolean b = vulcan_t;
        Label_0075: {
            try {
                if (!b) {
                    return;
                }
                final int n = index;
                if (n < 0) {
                    break Label_0075;
                }
                break Label_0075;
            }
            catch (final IOException ex) {
                throw a(ex);
            }
            try {
                final int n = index;
                if (n < 0) {
                    writer.write(str);
                    return;
                }
            }
            catch (final IOException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_Z(new Object[] { writer, new Long(value), str, new Integer(index) });
    }
    
    private void Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/io/Writer;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          6
        //    27: dup            
        //    28: iconst_3       
        //    29: aaload         
        //    30: checkcast       Ljava/lang/Integer;
        //    33: invokevirtual   java/lang/Integer.intValue:()I
        //    36: istore_2       
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_e9.a:J
        //    41: lload           4
        //    43: lxor           
        //    44: lstore          4
        //    46: lload           4
        //    48: dup2           
        //    49: ldc2_w          123819944880235
        //    52: lxor           
        //    53: lstore          7
        //    55: pop2           
        //    56: aload_3        
        //    57: aload           6
        //    59: iconst_0       
        //    60: iload_2        
        //    61: invokevirtual   java/io/Writer.write:(Ljava/lang/String;II)V
        //    64: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    67: aload           6
        //    69: invokevirtual   java/lang/String.length:()I
        //    72: istore          10
        //    74: istore          9
        //    76: iload_2        
        //    77: istore          11
        //    79: iload           11
        //    81: iload           10
        //    83: if_icmpge       667
        //    86: aload           6
        //    88: iload           11
        //    90: invokevirtual   java/lang/String.charAt:(I)C
        //    93: istore          12
        //    95: iload           12
        //    97: lload           4
        //    99: lconst_0       
        //   100: lcmp           
        //   101: iflt            132
        //   104: bipush          38
        //   106: iload           9
        //   108: ifeq            131
        //   111: if_icmpne       646
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   120: athrow         
        //   121: iload           11
        //   123: iconst_1       
        //   124: goto            131
        //   127: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: iadd           
        //   132: istore          13
        //   134: aload           6
        //   136: bipush          59
        //   138: iload           13
        //   140: invokevirtual   java/lang/String.indexOf:(II)I
        //   143: istore          14
        //   145: iload           14
        //   147: iload           9
        //   149: lload           4
        //   151: lconst_0       
        //   152: lcmp           
        //   153: iflt            160
        //   156: ifeq            213
        //   159: iconst_m1      
        //   160: if_icmpne       195
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: aload_3        
        //   171: iload           12
        //   173: invokevirtual   java/io/Writer.write:(I)V
        //   176: iload           9
        //   178: lload           4
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            664
        //   185: ifne            659
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: aload           6
        //   197: bipush          38
        //   199: iload           11
        //   201: iconst_1       
        //   202: iadd           
        //   203: invokevirtual   java/lang/String.indexOf:(II)I
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   212: athrow         
        //   213: istore          15
        //   215: iload           15
        //   217: iconst_m1      
        //   218: lload           4
        //   220: lconst_0       
        //   221: lcmp           
        //   222: ifle            251
        //   225: iload           9
        //   227: ifeq            251
        //   230: if_icmpeq       279
        //   233: goto            240
        //   236: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   239: athrow         
        //   240: iload           15
        //   242: iload           14
        //   244: goto            251
        //   247: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   250: athrow         
        //   251: if_icmpge       279
        //   254: aload_3        
        //   255: iload           12
        //   257: invokevirtual   java/io/Writer.write:(I)V
        //   260: iload           9
        //   262: lload           4
        //   264: lconst_0       
        //   265: lcmp           
        //   266: ifle            664
        //   269: ifne            659
        //   272: goto            279
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: aload           6
        //   281: iload           13
        //   283: iload           14
        //   285: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   288: astore          16
        //   290: iconst_m1      
        //   291: istore          17
        //   293: aload           16
        //   295: invokevirtual   java/lang/String.length:()I
        //   298: istore          18
        //   300: iload           18
        //   302: iload           9
        //   304: ifeq            576
        //   307: ifle            574
        //   310: goto            317
        //   313: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   316: athrow         
        //   317: aload           16
        //   319: iconst_0       
        //   320: invokevirtual   java/lang/String.charAt:(I)C
        //   323: iload           9
        //   325: ifeq            572
        //   328: goto            335
        //   331: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   334: athrow         
        //   335: lload           4
        //   337: lconst_0       
        //   338: lcmp           
        //   339: ifle            565
        //   342: bipush          35
        //   344: if_icmpne       533
        //   347: goto            354
        //   350: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   353: athrow         
        //   354: iload           18
        //   356: iconst_1       
        //   357: lload           4
        //   359: lconst_0       
        //   360: lcmp           
        //   361: iflt            577
        //   364: iload           9
        //   366: ifeq            577
        //   369: goto            376
        //   372: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   375: athrow         
        //   376: if_icmple       574
        //   379: goto            386
        //   382: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   385: athrow         
        //   386: aload           16
        //   388: iconst_1       
        //   389: invokevirtual   java/lang/String.charAt:(I)C
        //   392: istore          19
        //   394: iload           19
        //   396: iload           9
        //   398: ifeq            475
        //   401: lookupswitch {
        //               88: 432
        //              120: 432
        //          default: 457
        //        }
        //   428: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   431: athrow         
        //   432: aload           16
        //   434: iconst_2       
        //   435: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   438: bipush          16
        //   440: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;I)I
        //   443: istore          17
        //   445: iload           9
        //   447: lload           4
        //   449: lconst_0       
        //   450: lcmp           
        //   451: ifle            479
        //   454: ifne            477
        //   457: aload           16
        //   459: iconst_1       
        //   460: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   463: bipush          10
        //   465: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;I)I
        //   468: goto            475
        //   471: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   474: athrow         
        //   475: istore          17
        //   477: iload           17
        //   479: iload           9
        //   481: lload           4
        //   483: lconst_0       
        //   484: lcmp           
        //   485: ifle            493
        //   488: ifeq            511
        //   491: ldc             65535
        //   493: if_icmple       513
        //   496: goto            503
        //   499: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   502: athrow         
        //   503: iconst_m1      
        //   504: goto            511
        //   507: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   510: athrow         
        //   511: istore          17
        //   513: goto            521
        //   516: astore          20
        //   518: iconst_m1      
        //   519: istore          17
        //   521: iload           9
        //   523: lload           4
        //   525: lconst_0       
        //   526: lcmp           
        //   527: iflt            565
        //   530: ifne            574
        //   533: aload_0        
        //   534: lload           7
        //   536: aload           16
        //   538: iconst_2       
        //   539: anewarray       Ljava/lang/Object;
        //   542: dup_x1         
        //   543: swap           
        //   544: iconst_1       
        //   545: swap           
        //   546: aastore        
        //   547: dup_x2         
        //   548: dup_x2         
        //   549: pop            
        //   550: new             Ljava/lang/Long;
        //   553: dup_x2         
        //   554: dup_x2         
        //   555: pop            
        //   556: invokespecial   java/lang/Long.<init>:(J)V
        //   559: iconst_0       
        //   560: swap           
        //   561: aastore        
        //   562: invokevirtual   ac/vulcan/anticheat/Vulcan_e9.Vulcan_D:([Ljava/lang/Object;)I
        //   565: goto            572
        //   568: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   571: athrow         
        //   572: istore          17
        //   574: iload           17
        //   576: iconst_m1      
        //   577: if_icmpne       617
        //   580: aload_3        
        //   581: bipush          38
        //   583: invokevirtual   java/io/Writer.write:(I)V
        //   586: aload_3        
        //   587: aload           16
        //   589: invokevirtual   java/io/Writer.write:(Ljava/lang/String;)V
        //   592: aload_3        
        //   593: bipush          59
        //   595: invokevirtual   java/io/Writer.write:(I)V
        //   598: iload           9
        //   600: lload           4
        //   602: lconst_0       
        //   603: lcmp           
        //   604: iflt            636
        //   607: ifne            630
        //   610: goto            617
        //   613: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   616: athrow         
        //   617: aload_3        
        //   618: iload           17
        //   620: invokevirtual   java/io/Writer.write:(I)V
        //   623: goto            630
        //   626: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   629: athrow         
        //   630: iload           14
        //   632: istore          11
        //   634: iload           9
        //   636: lload           4
        //   638: lconst_0       
        //   639: lcmp           
        //   640: iflt            664
        //   643: ifne            659
        //   646: aload_3        
        //   647: iload           12
        //   649: invokevirtual   java/io/Writer.write:(I)V
        //   652: goto            659
        //   655: invokestatic    ac/vulcan/anticheat/Vulcan_e9.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   658: athrow         
        //   659: iinc            11, 1
        //   662: iload           9
        //   664: ifne            79
        //   667: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  491    504    507    511    Ljava/lang/NumberFormatException;
        //  477    496    499    503    Ljava/lang/NumberFormatException;
        //  445    468    471    475    Ljava/lang/NumberFormatException;
        //  394    428    428    432    Ljava/lang/NumberFormatException;
        //  354    379    382    386    Ljava/lang/NumberFormatException;
        //  335    369    372    376    Ljava/lang/NumberFormatException;
        //  317    347    350    354    Ljava/lang/NumberFormatException;
        //  307    328    331    335    Ljava/lang/NumberFormatException;
        //  300    310    313    317    Ljava/lang/NumberFormatException;
        //  251    272    275    279    Ljava/lang/NumberFormatException;
        //  230    244    247    251    Ljava/lang/NumberFormatException;
        //  215    233    236    240    Ljava/lang/NumberFormatException;
        //  170    206    209    213    Ljava/lang/NumberFormatException;
        //  159    188    191    195    Ljava/lang/NumberFormatException;
        //  145    163    166    170    Ljava/lang/NumberFormatException;
        //  111    124    127    131    Ljava/lang/NumberFormatException;
        //  95     114    117    121    Ljava/lang/NumberFormatException;
        //  394    513    516    521    Ljava/lang/NumberFormatException;
        //  521    565    568    572    Ljava/lang/NumberFormatException;
        //  577    610    613    617    Ljava/lang/NumberFormatException;
        //  580    623    626    630    Ljava/lang/NumberFormatException;
        //  634    652    655    659    Ljava/lang/NumberFormatException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0160:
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
        a = Vulcan_a.a(2579226804477522112L, 7531986016458026663L, null).a(92235146282216L);
        final long n = Vulcan_e9.a ^ 0x793194903EFDL;
        final long n2 = n ^ 0x2D9D488E6BCL;
        final long value = n ^ 0x52DC50C159EL;
        final String[] b2 = new String[505];
        int n3 = 0;
        final String s;
        final int length = (s = "9'g\u0003?/c\u00031(`\u0005jz\"e\u000b\u0004l_!b\u0006nq!q\bd\u00040)d#\u00040+c!\u00040)`$\u0004]k>|\u0002ek\u0002>.\u0006gj:|\u0000m\u0005z\u007f7y\u0007\u00039)a\u00039&c\u0004f| `\u0004d_!b\u0004r{'q\u0007Mn y\bgE\u0003MJ\u001b\u0005Xl:}\u0001\u00040+j\"\u00031,g\u00031,b\u0002;*\u0005|l2t\u0001\u0004Aq'q\u0006x{!}\rd\u00039)`\u0004kw!s\u0003{k1\u0003:/d\u00031+`\u00039)d\u00040*d&\u00039'`\u0006kk!b\u0001f\u0004xl<t\u0005xl:}\u0001\u00040)c'\u0005}}:b\u0007\u0005z\u007f\"e\u000b\u0003:,f\u0006dq$q\u0017|\u0005fz2c\f\u00040,a\"\u0005i{?y\u0003\u0005gn?e\u0017\u0005mf:c\u0010\u0002xw\u00039)c\u0004Gk>|\u0006gm?q\u0017`\u0006ay!q\u0012m\u0003:*g\u0006g\u007f0e\u0010m\u0005\\v6d\u0005\u00040&e)\u00031,a\u00040'c!\u00040,c&\u0005ew0b\u000b\u00040(f(\u00040(f&\u00040/j%\u0003:,d\u0006Ij:|\u0000m\u0003:*k\u0006L\u007f4w\u0001z\u00040,b\"\u00031(f\u0006i\u007f0e\u0010m\u0003ri9\u0006{w4}\u0005n\u0002>,\u00040,c%\u0004z{2|\u0003:*a\u0003:*j\u00040&c \u00031+k\u0003:,k\u0005|v<b\n\u0003:+b\u0003|\u007f&\u0005o\u007f>}\u0005\u0004k{=d\u0003:*f\u0006`{?|\rx\u00039(`\u0004d\u007f!b\u00040)c$\u00040)a\"\u00039'f\u00031+b\u00031(b\u0002Ek\u0003kk#\u00039'e\u0003:*d\u0004qk>|\u0006gy!q\u0012m\u0003xw%\u00031,e\u00039(e\u0007ir6v\u0017qF\u00031+j\u00040,a$\u0003:.f\u0005G[?y\u0003\u00040*e%\u0004mp `\u0004mk!\u007f\u00031-f\u0003:,g\u0003k\u007f#\u0003Xv:\u0006[}2b\u000bf\u0005I[?y\u0003\u00039(a\u00031/f\u0006q\u007f0e\u0010m\u0003fq'\u0005Il:~\u0003\u0005]}:b\u0007\u0006my!q\u0012m\u0004gl7v\u0005Ir#x\u0005\u00040,g#\u0003:-k\u00040&c%\u0004jk?|\u00031*e\u0003:.c\u0003:-j\u0005ez2c\f\u0005d}6y\b\u00031(d\u00040-e$\u0003:.j\u0005l{?d\u0005\u0004R{'q\u0004z\u007f=w\u0004d\u007f=w\u0004{z<d\u0007Gs:s\u0016gE\u0005lw2}\u0017\u0003:/b\u0003:/e\u00040)`&\u0006M\u007f0e\u0010m\u0003:-`\u0004{k1u\u00040/j$\u0002dj\u00040&c$\u00031,f\u00041&` \u0003<.a\u00040)g'\u0003{k#\u0003:.k\u0003:-g\u0003:*b\u00031-g\u0005M}:b\u0007\u0004mk>|\u0003:.a\u0007mn y\bgE\u0005i}:b\u0007\u00040&`)\u0003}s?\u0006Fj:|\u0000m\u0006G\u007f0e\u0010m\b|v6d\u0005{Re\u0005il:~\u0003\u0002gl\u0002oj\u0004}k>|\u0005Gs6w\u0005\u0005a{+s\b\u00040(a)\u0002Xw\u0006dm2a\u0011g\u0004x\u007f!q\u0003Mj2\u0004{k#!\u0003;+a\u0003mj2\u0003:*`\u00040,b&\u0002.=\u0006nl2sU<\u0006zx?\u007f\u000bz\u00039(d\u00040)b)\u0003:*c\u00031(e\u0003:-b\u00039)j\u00031/e\u00031-a\u00031,k\u0003:,c\u0006]\u007f0e\u0010m\u0005gr:~\u0001\u0003mj;\u0004ms `\u0004Ik>|\u0003:/f\u00040+j#\u00039(f\u0005im*}\u0014\u00040,b!\u0006d\u007f>r\u0000i\u00040*k\"\u0003ip4\u0003:.`\u0006{}2b\u000bf\u0006K}6t\rd\u0006\u007f{:u\u0016x\u0003:,`\u0003:-f\u0002Pw\u0003:,j\u0006jl%r\u0005z\u00031+g\u0005kr&r\u0017\u0006k}6t\rd\u0005fq'y\n\u00040)`#\u00040(f'\u0005I}:b\u0007\u0006ao&u\u0017|\u0005f\u007f1|\u0005\u00040)b\"\u0003:.g\u0005as2w\u0001\u0005mo&y\u0012\u0003:+f\u00039&f\u0004yk<d\u0004x\u007f!d\u0005|w?t\u0001\u00041.c!\u0003q{=\u0005nl2c\b\u0002d{\u0002o{\u0003Xm:\u00041&a)\u00039&`\u0004`_!b\u0003{w>\u00039)g\u00039(g\u0006iy!q\u0012m\u00031(j\u0004Qk>|\u0003:/j\u0004j{'q\u00031/d\u0004z\u007f!b\u0003:/g\u00040+j$\u00039&a\u0005\\V\u001cB*\u00040)a!\u00031*k\u00040)g&\u0006`{2b\u0010{\u00031/`\u00040,b(\u0004aq'q\u00040&f#\u00040,c!\u00039)b\u0006Ay!q\u0012m\u00031+d\u0006}y!q\u0012m\u0003:.b\u00040(f)\u0002fw\u0003:-a\u00040*d\"\u0003:,e\u0003\\\u007f&\u00040)b%\u0006dx?\u007f\u000bz\u00039(c\u0003:+a\u0004ri=z\u0006|v6b\u0001<\u0005|w>u\u0017\u0005O\u007f>}\u0005\u0003:.d\u0005d\u007f\"e\u000b\u00039(j\u0002;'\u00031*j\u00040)g#\u0003;+`\u0005g}:b\u0007\u0003Zv<\u0004gl7}\u0005C\u007f#`\u0005\u0005ap5y\n\u00039'c\u00040(e \u00039&d\u0005c\u007f#`\u0005\u0003;-j\u0006Iy!q\u0012m\u0006A\u007f0e\u0010m\u00040)b!\u00040'e(\u0006fj:|\u0000m\u00031,`\u00031*f\u0005dm\"e\u000b\u0006Q\u007f0e\u0010m\u00031,d\u0003zr>\u00040,f \u0006ij:|\u0000m\u00031-e\u00039'k\u0006nl2sU:\u00040,g \u0004}_!b\u0003ap'\u0003{k>\u00040,c'\u0003:,b\u0006m\u007f0e\u0010m\u00040)b#\u00040)c&\u00039&b\u00040&`(\u00040&f%\u00041(d$\u00040+j&\u0004xl<`\u00031+c\u00040,c$\u00040,a%\u00040)e$\u0003:/k\u0004z_!b\u00040'd!\u0004ik>|\u00031(g\u00040,g\"\u00039&k\u00040'd \u00040&`%\u00031+e\u0006xr&c\tf\u0006l\u007f4w\u0001z\u0007gs:s\u0016gE\u0007}n y\bgE\u0005ms#d\u001d\u00041&a$\u00040,a \u0004am:~\u00031/g\u00031/k\u00040+j%\u0006ew7t\u000b|\u0003z{4\u00039)f\u00039'b\u0006Gm?q\u0017`\u0004Ak>|\u0003dq)\u0004J{'q\u00040)f&\u0005A}:b\u0007\u0003zv<\u0004kq=w\u0003?-a\u0005L{?d\u0005\u0004{k#u\u0004x{!`\u0003:.e\u0002pw\u00040)g%\u00039(k\u0002Fk\u0003xm:\u0004l\u007f!b\u00039'j\u00031)d\u00040)d&\u0005m}:b\u0007\u00040)` \u0006a\u007f0e\u0010m\u00040,a!\u0003l{4\u0003:*e\u0004}\u007f!b\u0003:/c\u0006lw%y\u0000m\u0006gj:}\u0001{\u00040)c)\u0005G}:b\u0007\u00040,e \u00040,g)\u0003:-d\u0003:-c\u0005a}:b\u0007\u0005z}6y\b\u00040,b'\u0002f{\u00041.c\"\u0003kv:\u00031&a\u00040'e)\u0004in<c\u00040&c!\u0005|v6d\u0005\u00040,f$\u00039&j\u0004np<v\u0005{d?y\u0003\u0005dz\"e\u000b\u00039&g\u0005kl2b\u0016\u00039(b\u0006Gy!q\u0012m\u0003Kv:\u00031-b\u0003;)e\u0005zz\"e\u000b\u0006D\u007f>r\u0000i\u0005ew=e\u0017\u0002;&\u0003:-e\u00031-`\u00031,c\u0005gs6w\u0005\u0003ip7\u0002fk\u00031(k\u0006nl2sW<\u0003:,a\u0003:+c\u0004`\u007f!b\u0005{w4}\u0005\u0005ir#x\u0005\u0004Mk>|\u0003:/`\u0006zm2a\u0011g\u0005i}&d\u0001\u00031+f\u00040&`$\u0006{n2t\u0001{\u0004{k##\u0006I\u007f0e\u0010m\u0005}n y\f\u0004e\u007f0b\u0005g{?y\u0003\u00039)e\u0003;-k\u0003:/a\u00031(a\u0006}\u007f0e\u0010m\u0006My!q\u0012m\u0003:+`\u0004{k#\"\u00041&a'\u00040)g$\u0003xv:\u0006|v:~\u0017x\u0004{{0d\u0003is#\u0004kq#i\u00040)a'\u0003{v*\u00040,a&\u0003:+g\u0004ak>|\u00031+a\u0005zm\"e\u000b\u0005k{7y\b\u00031)k\u0006]y!q\u0012m\u00039'a\u00039'd\u00031-d\u00031(c\u00039&e\u00031/j\u0005xq&~\u0000\u00040,` \u0005{|\"e\u000b\u0003dl>\u0006Gj:|\u0000m\u00031,j\u0004gk>|\u0005[w4}\u0005\u0007]n y\bgE").length();
        int char1 = 3;
        int index = -1;
        while (true) {
            int n6;
            int n5;
            final int n4 = n5 = (n6 = 74);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n7 = 0;
            while (true) {
                Label_0200: {
                    if (length2 > 1) {
                        break Label_0200;
                    }
                    n6 = (n5 = n7);
                    do {
                        final char c = charArray[n5];
                        charArray[n6] = (char)(c ^ (n4 ^ switch (n7 % 7) {
                            case 0 -> 66;
                            case 1 -> 84;
                            case 2 -> 25;
                            case 3 -> 90;
                            case 4 -> 46;
                            case 5 -> 66;
                            default -> 97;
                        }));
                        ++n7;
                    } while (n4 == 0);
                }
                if (length2 > n7) {
                    continue;
                }
                break;
            }
            b2[n3++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "'<r\u0003/?}").length();
        int char2 = 3;
        int index2 = -1;
        while (true) {
            int n11;
            int n10;
            final int n9 = n10 = (n11 = 92);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n12 = 0;
            while (true) {
                Label_0396: {
                    if (length4 > 1) {
                        break Label_0396;
                    }
                    n11 = (n10 = n12);
                    do {
                        final char c2 = charArray2[n10];
                        charArray2[n11] = (char)(c2 ^ (n9 ^ switch (n12 % 7) {
                            case 0 -> 66;
                            case 1 -> 84;
                            case 2 -> 25;
                            case 3 -> 90;
                            case 4 -> 46;
                            case 5 -> 66;
                            default -> 97;
                        }));
                        ++n12;
                    } while (n9 == 0);
                }
                if (length4 > n12) {
                    continue;
                }
                break;
            }
            b2[n3++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
        final String[][] vulcan_X = new String[4][];
        final int n14 = 0;
        final String[] array = new String[2];
        final int n15 = 0;
        final String[] b3 = Vulcan_e9.b;
        array[n15] = b3[242];
        array[1] = b3[25];
        vulcan_X[n14] = array;
        vulcan_X[1] = new String[] { b3[476], b3[437] };
        vulcan_X[2] = new String[] { b3[155], b3[11] };
        vulcan_X[3] = new String[] { b3[178], b3[75] };
        Vulcan_X = vulcan_X;
        Vulcan_v = new String[][] { { b3[419], b3[299] } };
        Vulcan_g = new String[][] { { b3[16], b3[290] }, { b3[181], b3[429] }, { b3[87], b3[120] }, { b3[494], b3[90] }, { b3[37], b3[256] }, { b3[246], b3[212] }, { b3[226], b3[105] }, { b3[475], b3[195] }, { b3[172], b3[388] }, { b3[477], b3[298] }, { b3[127], b3[51] }, { b3[297], b3[277] }, { b3[123], b3[14] }, { b3[479], b3[29] }, { b3[370], b3[255] }, { b3[461], b3[371] }, { b3[399], b3[463] }, { b3[358], b3[34] }, { b3[470], b3[504] }, { b3[458], b3[200] }, { b3[454], b3[15] }, { b3[62], b3[338] }, { b3[185], b3[266] }, { b3[369], b3[252] }, { b3[485], b3[427] }, { b3[187], b3[241] }, { b3[305], b3[492] }, { b3[42], b3[310] }, { b3[193], b3[354] }, { b3[328], b3[423] }, { b3[445], b3[308] }, { b3[234], b3[372] }, { b3[313], b3[488] }, { b3[459], b3[36] }, { b3[233], b3[0] }, { b3[67], b3[94] }, { b3[209], b3[99] }, { b3[124], b3[489] }, { b3[119], b3[327] }, { b3[220], b3[392] }, { b3[468], b3[134] }, { b3[151], b3[281] }, { b3[166], b3[168] }, { b3[451], b3[218] }, { b3[278], b3[237] }, { b3[314], b3[109] }, { b3[378], b3[385] }, { b3[374], b3[296] }, { b3[20], b3[162] }, { b3[173], b3[140] }, { b3[430], b3[402] }, { b3[174], b3[148] }, { b3[406], b3[465] }, { b3[498], b3[452] }, { b3[52], b3[264] }, { b3[294], b3[210] }, { b3[373], b3[149] }, { b3[487], b3[32] }, { b3[205], b3[348] }, { b3[125], b3[260] }, { b3[9], b3[204] }, { b3[321], b3[334] }, { b3[267], b3[446] }, { b3[425], b3[222] }, { b3[257], b3[115] }, { b3[72], b3[43] }, { b3[170], b3[286] }, { b3[325], b3[66] }, { b3[351], b3[82] }, { b3[176], b3[225] }, { b3[47], b3[410] }, { b3[229], b3[199] }, { b3[126], b3[284] }, { b3[335], b3[152] }, { b3[395], b3[163] }, { b3[167], b3[223] }, { b3[54], b3[438] }, { b3[397], b3[409] }, { b3[411], b3[130] }, { b3[482], b3[135] }, { b3[207], b3[197] }, { b3[317], b3[164] }, { b3[102], b3[78] }, { b3[56], b3[190] }, { b3[303], b3[55] }, { b3[12], b3[88] }, { b3[500], b3[400] }, { b3[403], b3[100] }, { b3[53], b3[68] }, { b3[280], b3[79] }, { b3[467], b3[447] }, { b3[41], b3[84] }, { b3[179], b3[291] }, { b3[122], b3[469] }, { b3[83], b3[481] }, { b3[101], b3[240] } };
        Vulcan_Q = new String[][] { { b3[424], b3[159] }, { b3[128], b3[272] }, { b3[376], b3[366] }, { b3[295], b3[121] }, { b3[382], b3[201] }, { b3[19], b3[262] }, { b3[142], b3[367] }, { b3[186], b3[493] }, { b3[57], b3[440] }, { b3[27], b3[24] }, { b3[306], b3[59] }, { b3[435], b3[318] }, { b3[97], b3[23] }, { b3[389], b3[157] }, { b3[224], b3[104] }, { b3[146], b3[322] }, { b3[183], b3[203] }, { b3[304], b3[499] }, { b3[501], b3[432] }, { b3[287], b3[202] }, { b3[502], b3[439] }, { b3[117], b3[165] }, { b3[431], b3[114] }, { b3[250], b3[326] }, { b3[180], b3[490] }, { b3[450], b3[319] }, { b3[261], b3[133] }, { b3[86], b3[503] }, { b3[141], b3[269] }, { b3[169], b3[300] }, { b3[18], b3[344] }, { b3[189], b3[95] }, { b3[421], b3[483] }, { b3[274], b3[33] }, { b3[311], b3[227] }, { b3[215], b3[455] }, { b3[10], b3[357] }, { b3[443], b3[279] }, { b3[386], b3[81] }, { b3[360], b3[107] }, { b3[50], b3[491] }, { b3[379], b3[96] }, { b3[74], b3[466] }, { b3[449], b3[2] }, { b3[85], b3[352] }, { b3[361], b3[71] }, { b3[473], b3[198] }, { b3[416], b3[138] }, { b3[390], b3[444] }, { b3[441], b3[258] }, { b3[175], b3[393] }, { b3[460], b3[486] }, { b3[103], b3[417] }, { b3[132], b3[480] }, { b3[89], b3[495] }, { b3[39], b3[353] }, { b3[21], b3[129] }, { b3[206], b3[422] }, { b3[247], b3[407] }, { b3[221], b3[285] }, { b3[238], b3[111] }, { b3[77], b3[35] }, { b3[26], b3[216] }, { b3[106], b3[7] }, { b3[91], b3[22] }, { b3[401], b3[211] }, { b3[263], b3[265] }, { b3[391], b3[368] }, { b3[448], b3[342] }, { b3[428], b3[182] }, { b3[17], b3[64] }, { b3[330], b3[232] }, { b3[349], b3[63] }, { b3[4], b3[282] }, { b3[253], b3[309] }, { b3[5], b3[92] }, { b3[243], b3[337] }, { b3[49], b3[40] }, { b3[362], b3[405] }, { b3[235], b3[315] }, { b3[365], b3[236] }, { b3[230], b3[336] }, { b3[283], b3[288] }, { b3[38], b3[196] }, { b3[332], b3[268] }, { b3[436], b3[93] }, { b3[44], b3[478] }, { b3[13], b3[396] }, { b3[343], b3[231] }, { b3[307], b3[8] }, { b3[217], b3[150] }, { b3[442], b3[301] }, { b3[177], b3[472] }, { b3[116], b3[387] }, { b3[98], b3[270] }, { b3[331], b3[160] }, { b3[293], b3[377] }, { b3[254], b3[347] }, { b3[380], b3[6] }, { b3[213], b3[394] }, { b3[414], b3[80] }, { b3[239], b3[420] }, { b3[248], b3[156] }, { b3[249], b3[131] }, { b3[31], b3[456] }, { b3[161], b3[356] }, { b3[153], b3[339] }, { b3[383], b3[171] }, { b3[48], b3[275] }, { b3[404], b3[340] }, { b3[384], b3[58] }, { b3[145], b3[60] }, { b3[137], b3[316] }, { b3[412], b3[418] }, { b3[289], b3[355] }, { b3[194], b3[350] }, { b3[144], b3[245] }, { b3[143], b3[415] }, { b3[375], b3[341] }, { b3[457], b3[363] }, { b3[228], b3[471] }, { b3[271], b3[251] }, { b3[147], b3[158] }, { b3[110], b3[464] }, { b3[462], b3[312] }, { b3[118], b3[188] }, { b3[219], b3[302] }, { b3[259], b3[433] }, { b3[30], b3[1] }, { b3[244], b3[381] }, { b3[112], b3[154] }, { b3[208], b3[65] }, { b3[474], b3[276] }, { b3[292], b3[345] }, { b3[73], b3[76] }, { b3[497], b3[61] }, { b3[323], b3[333] }, { b3[45], b3[214] }, { b3[136], b3[70] }, { b3[320], b3[191] }, { b3[484], b3[413] }, { b3[496], b3[273] }, { b3[426], b3[364] }, { b3[434], b3[398] }, { b3[3], b3[46] }, { b3[359], b3[108] }, { b3[69], b3[346] }, { b3[28], b3[329] }, { b3[184], b3[408] }, { b3[453], b3[324] }, { b3[113], b3[139] } };
        final Vulcan_e9 vulcan_B = new Vulcan_e9();
        vulcan_B.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_X, new Long(n2) });
        vulcan_B.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_v, new Long(n2) });
        Vulcan_B = vulcan_B;
        final Vulcan_e9 vulcan_n = new Vulcan_e9();
        vulcan_n.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_X, new Long(n2) });
        vulcan_n.Vulcan_V(new Object[] { Vulcan_e9.Vulcan_g, new Long(n2) });
        Vulcan_n = vulcan_n;
        final Vulcan_e9 vulcan_S = new Vulcan_e9();
        Vulcan_J(new Object[] { new Long(value), vulcan_S });
        Vulcan_S = vulcan_S;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
