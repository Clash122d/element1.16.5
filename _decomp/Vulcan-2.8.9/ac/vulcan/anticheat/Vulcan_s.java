// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_s
{
    private static final long a;
    
    public static String Vulcan_n(final Object[] array) {
        return Vulcan_Z(new Object[] { array[0], new Integer((int)array[2]), null, new Long(Vulcan_s.a ^ (long)array[1] ^ 0x2B518DAA6172L), new Boolean(false) });
    }
    
    public static String Vulcan_Z(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/String;
        //    24: astore          4
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/Long;
        //    32: invokevirtual   java/lang/Long.longValue:()J
        //    35: lstore          5
        //    37: dup            
        //    38: iconst_4       
        //    39: aaload         
        //    40: checkcast       Ljava/lang/Boolean;
        //    43: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    46: istore_2       
        //    47: pop            
        //    48: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    51: lload           5
        //    53: lxor           
        //    54: lstore          5
        //    56: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    59: istore          7
        //    61: aload_3        
        //    62: iload           7
        //    64: ifeq            85
        //    67: ifnonnull       83
        //    70: goto            77
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aconst_null    
        //    78: areturn        
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload           4
        //    85: iload           7
        //    87: ifeq            103
        //    90: ifnonnull       105
        //    93: goto            100
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: getstatic       ac/vulcan/anticheat/Vulcan_u.Vulcan_o:Ljava/lang/String;
        //   103: astore          4
        //   105: iload_1        
        //   106: iload           7
        //   108: lload           5
        //   110: lconst_0       
        //   111: lcmp           
        //   112: ifle            119
        //   115: ifeq            135
        //   118: iconst_1       
        //   119: if_icmpge       131
        //   122: goto            129
        //   125: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: iconst_1       
        //   130: istore_1       
        //   131: aload_3        
        //   132: invokevirtual   java/lang/String.length:()I
        //   135: istore          8
        //   137: iconst_0       
        //   138: istore          9
        //   140: new             Ljava/lang/StringBuffer;
        //   143: dup            
        //   144: iload           8
        //   146: bipush          32
        //   148: iadd           
        //   149: invokespecial   java/lang/StringBuffer.<init>:(I)V
        //   152: astore          10
        //   154: iload           8
        //   156: iload           9
        //   158: isub           
        //   159: iload_1        
        //   160: if_icmple       474
        //   163: aload_3        
        //   164: iload           7
        //   166: lload           5
        //   168: lconst_0       
        //   169: lcmp           
        //   170: ifle            178
        //   173: ifeq            498
        //   176: iload           9
        //   178: invokevirtual   java/lang/String.charAt:(I)C
        //   181: iload           7
        //   183: ifeq            237
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: bipush          32
        //   195: if_icmpne       227
        //   198: goto            205
        //   201: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iinc            9, 1
        //   208: iload           7
        //   210: lload           5
        //   212: lconst_0       
        //   213: lcmp           
        //   214: iflt            159
        //   217: ifne            154
        //   220: goto            227
        //   223: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: aload_3        
        //   228: bipush          32
        //   230: iload_1        
        //   231: iload           9
        //   233: iadd           
        //   234: invokevirtual   java/lang/String.lastIndexOf:(II)I
        //   237: istore          11
        //   239: iload           11
        //   241: iload           7
        //   243: lload           5
        //   245: lconst_0       
        //   246: lcmp           
        //   247: ifle            315
        //   250: ifeq            313
        //   253: iload           9
        //   255: if_icmplt       305
        //   258: goto            265
        //   261: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: aload           10
        //   267: aload_3        
        //   268: iload           9
        //   270: iload           11
        //   272: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   275: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   278: pop            
        //   279: aload           10
        //   281: aload           4
        //   283: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   286: pop            
        //   287: iload           11
        //   289: iconst_1       
        //   290: iadd           
        //   291: istore          9
        //   293: iload           7
        //   295: lload           5
        //   297: lconst_0       
        //   298: lcmp           
        //   299: ifle            471
        //   302: ifne            469
        //   305: iload_2        
        //   306: goto            313
        //   309: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: iload           7
        //   315: lload           5
        //   317: lconst_0       
        //   318: lcmp           
        //   319: ifle            393
        //   322: ifeq            391
        //   325: ifeq            377
        //   328: goto            335
        //   331: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: aload           10
        //   337: aload_3        
        //   338: iload           9
        //   340: iload_1        
        //   341: iload           9
        //   343: iadd           
        //   344: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   347: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   350: pop            
        //   351: aload           10
        //   353: aload           4
        //   355: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   358: pop            
        //   359: iload           9
        //   361: iload_1        
        //   362: iadd           
        //   363: istore          9
        //   365: iload           7
        //   367: lload           5
        //   369: lconst_0       
        //   370: lcmp           
        //   371: iflt            471
        //   374: ifne            469
        //   377: aload_3        
        //   378: bipush          32
        //   380: iload_1        
        //   381: iload           9
        //   383: iadd           
        //   384: invokevirtual   java/lang/String.indexOf:(II)I
        //   387: istore          11
        //   389: iload           11
        //   391: iload           7
        //   393: ifeq            467
        //   396: iflt            446
        //   399: goto            406
        //   402: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   405: athrow         
        //   406: aload           10
        //   408: aload_3        
        //   409: iload           9
        //   411: iload           11
        //   413: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   416: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   419: pop            
        //   420: aload           10
        //   422: aload           4
        //   424: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   427: pop            
        //   428: iload           11
        //   430: iconst_1       
        //   431: iadd           
        //   432: istore          9
        //   434: iload           7
        //   436: lload           5
        //   438: lconst_0       
        //   439: lcmp           
        //   440: iflt            471
        //   443: ifne            469
        //   446: aload           10
        //   448: aload_3        
        //   449: iload           9
        //   451: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   454: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   457: pop            
        //   458: iload           8
        //   460: goto            467
        //   463: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: istore          9
        //   469: iload           7
        //   471: ifne            154
        //   474: aload           10
        //   476: aload_3        
        //   477: iload           9
        //   479: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   482: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   485: pop            
        //   486: lload           5
        //   488: lconst_0       
        //   489: lcmp           
        //   490: iflt            163
        //   493: aload           10
        //   495: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   498: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     70     73     77     Ljava/lang/RuntimeException;
        //  67     79     79     83     Ljava/lang/RuntimeException;
        //  85     93     96     100    Ljava/lang/RuntimeException;
        //  105    122    125    129    Ljava/lang/RuntimeException;
        //  163    186    189    193    Ljava/lang/RuntimeException;
        //  176    198    201    205    Ljava/lang/RuntimeException;
        //  193    220    223    227    Ljava/lang/RuntimeException;
        //  239    258    261    265    Ljava/lang/RuntimeException;
        //  293    306    309    313    Ljava/lang/RuntimeException;
        //  313    328    331    335    Ljava/lang/RuntimeException;
        //  391    399    402    406    Ljava/lang/RuntimeException;
        //  434    460    463    467    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0178:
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
    
    public static String Vulcan_N(final Object[] array) {
        return Vulcan_l(new Object[] { array[1], new Long(Vulcan_s.a ^ (long)array[0] ^ 0x26AFF4408778L), null });
    }
    
    public static String Vulcan_l(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore_2       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          119635029394999
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_2        
        //    47: iload           7
        //    49: ifne            71
        //    52: ifnonnull       70
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iconst_m1      
        //    63: goto            72
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_2        
        //    71: arraylength    
        //    72: istore          8
        //    74: aload_1        
        //    75: iload           7
        //    77: ifne            141
        //    80: ifnull          140
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_1        
        //    91: iload           7
        //    93: ifne            141
        //    96: goto            103
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: invokevirtual   java/lang/String.length:()I
        //   106: ifeq            140
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iload           8
        //   118: iload           7
        //   120: ifne            146
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: ifne            142
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_1        
        //   141: areturn        
        //   142: aload_1        
        //   143: invokevirtual   java/lang/String.length:()I
        //   146: istore          9
        //   148: new             Ljava/lang/StringBuffer;
        //   151: dup            
        //   152: iload           9
        //   154: invokespecial   java/lang/StringBuffer.<init>:(I)V
        //   157: astore          10
        //   159: iconst_1       
        //   160: istore          11
        //   162: iconst_0       
        //   163: istore          12
        //   165: iload           12
        //   167: iload           9
        //   169: if_icmpge       364
        //   172: aload_1        
        //   173: iload           7
        //   175: lload_3        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            186
        //   181: ifne            369
        //   184: iload           12
        //   186: invokevirtual   java/lang/String.charAt:(I)C
        //   189: istore          13
        //   191: lload           5
        //   193: iload           13
        //   195: aload_2        
        //   196: iconst_3       
        //   197: anewarray       Ljava/lang/Object;
        //   200: dup_x1         
        //   201: swap           
        //   202: iconst_2       
        //   203: swap           
        //   204: aastore        
        //   205: dup_x1         
        //   206: swap           
        //   207: new             Ljava/lang/Integer;
        //   210: dup_x1         
        //   211: swap           
        //   212: invokespecial   java/lang/Integer.<init>:(I)V
        //   215: iconst_1       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: new             Ljava/lang/Long;
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: invokespecial   java/lang/Long.<init>:(J)V
        //   230: iconst_0       
        //   231: swap           
        //   232: aastore        
        //   233: invokestatic    ac/vulcan/anticheat/Vulcan_s.Vulcan_H:([Ljava/lang/Object;)Z
        //   236: iload           7
        //   238: lload_3        
        //   239: lconst_0       
        //   240: lcmp           
        //   241: ifle            296
        //   244: ifne            288
        //   247: ifeq            279
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: aload           10
        //   259: iload           13
        //   261: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   264: pop            
        //   265: iconst_1       
        //   266: istore          11
        //   268: iload           7
        //   270: lload_3        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: ifle            361
        //   276: ifeq            356
        //   279: iload           11
        //   281: goto            288
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: lload_3        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: iflt            332
        //   294: iload           7
        //   296: ifne            328
        //   299: ifeq            341
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: aload           10
        //   311: iload           13
        //   313: invokestatic    java/lang/Character.toTitleCase:(C)C
        //   316: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   319: pop            
        //   320: iconst_0       
        //   321: goto            328
        //   324: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: istore          11
        //   330: iload           7
        //   332: lload_3        
        //   333: lconst_0       
        //   334: lcmp           
        //   335: ifle            361
        //   338: ifeq            356
        //   341: aload           10
        //   343: iload           13
        //   345: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   348: pop            
        //   349: goto            356
        //   352: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: iinc            12, 1
        //   359: iload           7
        //   361: ifeq            165
        //   364: aload           10
        //   366: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   369: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     55     58     62     Ljava/lang/RuntimeException;
        //  52     66     66     70     Ljava/lang/RuntimeException;
        //  74     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     109    112    116    Ljava/lang/RuntimeException;
        //  103    123    126    130    Ljava/lang/RuntimeException;
        //  116    133    136    140    Ljava/lang/RuntimeException;
        //  191    250    253    257    Ljava/lang/RuntimeException;
        //  268    281    284    288    Ljava/lang/RuntimeException;
        //  288    302    305    309    Ljava/lang/RuntimeException;
        //  299    321    324    328    Ljava/lang/RuntimeException;
        //  330    349    352    356    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static String Vulcan_K(final Object[] array) {
        return Vulcan_V(new Object[] { array[0], new Long(Vulcan_s.a ^ (long)array[1] ^ 0x1AAF485CF2E5L), null });
    }
    
    public static String Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore_2       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          50680488739495
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    44: istore          7
        //    46: aload_2        
        //    47: iload           7
        //    49: ifeq            71
        //    52: ifnonnull       70
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iconst_m1      
        //    63: goto            72
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_2        
        //    71: arraylength    
        //    72: istore          8
        //    74: aload_1        
        //    75: iload           7
        //    77: ifeq            148
        //    80: ifnull          140
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_1        
        //    91: iload           7
        //    93: ifeq            148
        //    96: goto            103
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: lload_3        
        //   104: lconst_0       
        //   105: lcmp           
        //   106: iflt            141
        //   109: invokevirtual   java/lang/String.length:()I
        //   112: ifeq            140
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: lload_3        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: iflt            154
        //   128: iload           8
        //   130: ifne            149
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_1        
        //   141: goto            148
        //   144: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: areturn        
        //   149: aload_1        
        //   150: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   153: astore_1       
        //   154: aload_1        
        //   155: lload           5
        //   157: aload_2        
        //   158: iconst_3       
        //   159: anewarray       Ljava/lang/Object;
        //   162: dup_x1         
        //   163: swap           
        //   164: iconst_2       
        //   165: swap           
        //   166: aastore        
        //   167: dup_x2         
        //   168: dup_x2         
        //   169: pop            
        //   170: new             Ljava/lang/Long;
        //   173: dup_x2         
        //   174: dup_x2         
        //   175: pop            
        //   176: invokespecial   java/lang/Long.<init>:(J)V
        //   179: iconst_1       
        //   180: swap           
        //   181: aastore        
        //   182: dup_x1         
        //   183: swap           
        //   184: iconst_0       
        //   185: swap           
        //   186: aastore        
        //   187: invokestatic    ac/vulcan/anticheat/Vulcan_s.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/String;
        //   190: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     55     58     62     Ljava/lang/RuntimeException;
        //  52     66     66     70     Ljava/lang/RuntimeException;
        //  74     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     115    118    122    Ljava/lang/RuntimeException;
        //  103    133    136    140    Ljava/lang/RuntimeException;
        //  122    141    144    148    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static String Vulcan_R(final Object[] array) {
        return Vulcan_e(new Object[] { array[0], new Long(Vulcan_s.a ^ (long)array[1] ^ 0xD45C877471L), null });
    }
    
    public static String Vulcan_e(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore_1       
        //    25: pop            
        //    26: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    29: lload_3        
        //    30: lxor           
        //    31: lstore_3       
        //    32: lload_3        
        //    33: dup2           
        //    34: ldc2_w          100506468321670
        //    37: lxor           
        //    38: lstore          5
        //    40: pop2           
        //    41: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    44: istore          7
        //    46: aload_1        
        //    47: iload           7
        //    49: ifne            71
        //    52: ifnonnull       70
        //    55: goto            62
        //    58: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iconst_m1      
        //    63: goto            72
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_1        
        //    71: arraylength    
        //    72: istore          8
        //    74: aload_2        
        //    75: iload           7
        //    77: ifne            141
        //    80: ifnull          140
        //    83: goto            90
        //    86: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_2        
        //    91: iload           7
        //    93: ifne            141
        //    96: goto            103
        //    99: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: invokevirtual   java/lang/String.length:()I
        //   106: ifeq            140
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iload           8
        //   118: iload           7
        //   120: ifne            146
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: ifne            142
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload_2        
        //   141: areturn        
        //   142: aload_2        
        //   143: invokevirtual   java/lang/String.length:()I
        //   146: istore          9
        //   148: new             Ljava/lang/StringBuffer;
        //   151: dup            
        //   152: iload           9
        //   154: invokespecial   java/lang/StringBuffer.<init>:(I)V
        //   157: astore          10
        //   159: iconst_1       
        //   160: istore          11
        //   162: iconst_0       
        //   163: istore          12
        //   165: iload           12
        //   167: iload           9
        //   169: if_icmpge       364
        //   172: aload_2        
        //   173: iload           7
        //   175: lload_3        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            186
        //   181: ifne            369
        //   184: iload           12
        //   186: invokevirtual   java/lang/String.charAt:(I)C
        //   189: istore          13
        //   191: lload           5
        //   193: iload           13
        //   195: aload_1        
        //   196: iconst_3       
        //   197: anewarray       Ljava/lang/Object;
        //   200: dup_x1         
        //   201: swap           
        //   202: iconst_2       
        //   203: swap           
        //   204: aastore        
        //   205: dup_x1         
        //   206: swap           
        //   207: new             Ljava/lang/Integer;
        //   210: dup_x1         
        //   211: swap           
        //   212: invokespecial   java/lang/Integer.<init>:(I)V
        //   215: iconst_1       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: new             Ljava/lang/Long;
        //   224: dup_x2         
        //   225: dup_x2         
        //   226: pop            
        //   227: invokespecial   java/lang/Long.<init>:(J)V
        //   230: iconst_0       
        //   231: swap           
        //   232: aastore        
        //   233: invokestatic    ac/vulcan/anticheat/Vulcan_s.Vulcan_H:([Ljava/lang/Object;)Z
        //   236: iload           7
        //   238: lload_3        
        //   239: lconst_0       
        //   240: lcmp           
        //   241: iflt            296
        //   244: ifne            288
        //   247: ifeq            279
        //   250: goto            257
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: aload           10
        //   259: iload           13
        //   261: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   264: pop            
        //   265: iconst_1       
        //   266: istore          11
        //   268: iload           7
        //   270: lload_3        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: iflt            361
        //   276: ifeq            356
        //   279: iload           11
        //   281: goto            288
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: lload_3        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: ifle            332
        //   294: iload           7
        //   296: ifne            328
        //   299: ifeq            341
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: aload           10
        //   311: iload           13
        //   313: invokestatic    java/lang/Character.toLowerCase:(C)C
        //   316: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   319: pop            
        //   320: iconst_0       
        //   321: goto            328
        //   324: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: istore          11
        //   330: iload           7
        //   332: lload_3        
        //   333: lconst_0       
        //   334: lcmp           
        //   335: ifle            361
        //   338: ifeq            356
        //   341: aload           10
        //   343: iload           13
        //   345: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   348: pop            
        //   349: goto            356
        //   352: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: iinc            12, 1
        //   359: iload           7
        //   361: ifeq            165
        //   364: aload           10
        //   366: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   369: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     55     58     62     Ljava/lang/RuntimeException;
        //  52     66     66     70     Ljava/lang/RuntimeException;
        //  74     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     109    112    116    Ljava/lang/RuntimeException;
        //  103    123    126    130    Ljava/lang/RuntimeException;
        //  116    133    136    140    Ljava/lang/RuntimeException;
        //  191    250    253    257    Ljava/lang/RuntimeException;
        //  268    281    284    288    Ljava/lang/RuntimeException;
        //  288    302    305    309    Ljava/lang/RuntimeException;
        //  299    321    324    328    Ljava/lang/RuntimeException;
        //  330    349    352    356    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static String Vulcan_u(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            69
        //    36: ifnull          68
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_1        
        //    47: iload           4
        //    49: ifeq            69
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: invokevirtual   java/lang/String.length:()I
        //    62: dup            
        //    63: istore          5
        //    65: ifne            70
        //    68: aload_1        
        //    69: areturn        
        //    70: new             Ljava/lang/StringBuffer;
        //    73: dup            
        //    74: iload           5
        //    76: invokespecial   java/lang/StringBuffer.<init>:(I)V
        //    79: astore          6
        //    81: iconst_1       
        //    82: istore          7
        //    84: iconst_0       
        //    85: istore          8
        //    87: iconst_0       
        //    88: istore          9
        //    90: iconst_0       
        //    91: istore          10
        //    93: iload           10
        //    95: iload           5
        //    97: if_icmpge       348
        //   100: aload_1        
        //   101: iload           4
        //   103: lload_2        
        //   104: lconst_0       
        //   105: lcmp           
        //   106: iflt            114
        //   109: ifeq            359
        //   112: iload           10
        //   114: invokevirtual   java/lang/String.charAt:(I)C
        //   117: istore          8
        //   119: iload           8
        //   121: invokestatic    java/lang/Character.isUpperCase:(C)Z
        //   124: iload           4
        //   126: lload_2        
        //   127: lconst_0       
        //   128: lcmp           
        //   129: ifle            177
        //   132: ifeq            175
        //   135: ifeq            163
        //   138: goto            145
        //   141: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: iload           8
        //   147: invokestatic    java/lang/Character.toLowerCase:(C)C
        //   150: istore          9
        //   152: iload           4
        //   154: lload_2        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: ifle            345
        //   160: ifne            325
        //   163: iload           8
        //   165: invokestatic    java/lang/Character.isTitleCase:(C)Z
        //   168: goto            175
        //   171: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: iload           4
        //   177: lload_2        
        //   178: lconst_0       
        //   179: lcmp           
        //   180: iflt            228
        //   183: ifeq            226
        //   186: ifeq            214
        //   189: goto            196
        //   192: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   195: athrow         
        //   196: iload           8
        //   198: invokestatic    java/lang/Character.toLowerCase:(C)C
        //   201: istore          9
        //   203: iload           4
        //   205: lload_2        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: iflt            345
        //   211: ifne            325
        //   214: iload           8
        //   216: invokestatic    java/lang/Character.isLowerCase:(C)Z
        //   219: goto            226
        //   222: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: iload           4
        //   228: ifeq            323
        //   231: ifeq            314
        //   234: goto            241
        //   237: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: iload           7
        //   243: lload_2        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: ifle            305
        //   249: iload           4
        //   251: ifeq            301
        //   254: goto            261
        //   257: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: ifeq            289
        //   264: goto            271
        //   267: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: iload           8
        //   273: invokestatic    java/lang/Character.toTitleCase:(C)C
        //   276: istore          9
        //   278: iload           4
        //   280: lload_2        
        //   281: lconst_0       
        //   282: lcmp           
        //   283: ifle            345
        //   286: ifne            325
        //   289: iload           8
        //   291: invokestatic    java/lang/Character.toUpperCase:(C)C
        //   294: goto            301
        //   297: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: istore          9
        //   303: iload           4
        //   305: lload_2        
        //   306: lconst_0       
        //   307: lcmp           
        //   308: ifle            345
        //   311: ifne            325
        //   314: iload           8
        //   316: goto            323
        //   319: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: istore          9
        //   325: aload           6
        //   327: iload           9
        //   329: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   332: pop            
        //   333: iload           8
        //   335: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //   338: istore          7
        //   340: iinc            10, 1
        //   343: iload           4
        //   345: ifne            93
        //   348: aload           6
        //   350: lload_2        
        //   351: lconst_0       
        //   352: lcmp           
        //   353: iflt            332
        //   356: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   359: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     39     42     46     Ljava/lang/RuntimeException;
        //  36     52     55     59     Ljava/lang/RuntimeException;
        //  119    138    141    145    Ljava/lang/RuntimeException;
        //  152    168    171    175    Ljava/lang/RuntimeException;
        //  175    189    192    196    Ljava/lang/RuntimeException;
        //  203    219    222    226    Ljava/lang/RuntimeException;
        //  226    234    237    241    Ljava/lang/RuntimeException;
        //  231    254    257    261    Ljava/lang/RuntimeException;
        //  241    264    267    271    Ljava/lang/RuntimeException;
        //  278    294    297    301    Ljava/lang/RuntimeException;
        //  303    316    319    323    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0241:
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
    
    public static String Vulcan_T(final Object[] array) {
        return Vulcan_P(new Object[] { array[1], new Long(Vulcan_s.a ^ (long)array[0] ^ 0x694AF80B813L), null });
    }
    
    public static String Vulcan_P(final Object[] p0) {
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
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       [C
        //    24: astore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          117255546543862
        //    38: lxor           
        //    39: lstore          5
        //    41: pop2           
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    45: istore          7
        //    47: aload_3        
        //    48: iload           7
        //    50: ifne            97
        //    53: ifnull          89
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_3        
        //    64: iload           7
        //    66: ifne            97
        //    69: goto            76
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: invokevirtual   java/lang/String.length:()I
        //    79: ifne            98
        //    82: goto            89
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: aload_3        
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: areturn        
        //    98: aload           4
        //   100: lload_1        
        //   101: lconst_0       
        //   102: lcmp           
        //   103: ifle            123
        //   106: iload           7
        //   108: ifne            123
        //   111: ifnull          146
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload           4
        //   123: arraylength    
        //   124: iload           7
        //   126: ifne            150
        //   129: ifne            146
        //   132: goto            139
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ldc             ""
        //   141: areturn        
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: aload_3        
        //   147: invokevirtual   java/lang/String.length:()I
        //   150: istore          8
        //   152: iload           8
        //   154: iconst_2       
        //   155: idiv           
        //   156: iconst_1       
        //   157: iadd           
        //   158: newarray        C
        //   160: astore          9
        //   162: iconst_0       
        //   163: istore          10
        //   165: iconst_1       
        //   166: istore          11
        //   168: iconst_0       
        //   169: istore          12
        //   171: iload           12
        //   173: iload           8
        //   175: if_icmpge       330
        //   178: aload_3        
        //   179: iload           7
        //   181: lload_1        
        //   182: lconst_0       
        //   183: lcmp           
        //   184: ifle            192
        //   187: ifne            342
        //   190: iload           12
        //   192: invokevirtual   java/lang/String.charAt:(I)C
        //   195: istore          13
        //   197: lload           5
        //   199: iload           13
        //   201: aload           4
        //   203: iconst_3       
        //   204: anewarray       Ljava/lang/Object;
        //   207: dup_x1         
        //   208: swap           
        //   209: iconst_2       
        //   210: swap           
        //   211: aastore        
        //   212: dup_x1         
        //   213: swap           
        //   214: new             Ljava/lang/Integer;
        //   217: dup_x1         
        //   218: swap           
        //   219: invokespecial   java/lang/Integer.<init>:(I)V
        //   222: iconst_1       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x2         
        //   226: dup_x2         
        //   227: pop            
        //   228: new             Ljava/lang/Long;
        //   231: dup_x2         
        //   232: dup_x2         
        //   233: pop            
        //   234: invokespecial   java/lang/Long.<init>:(J)V
        //   237: iconst_0       
        //   238: swap           
        //   239: aastore        
        //   240: invokestatic    ac/vulcan/anticheat/Vulcan_s.Vulcan_H:([Ljava/lang/Object;)Z
        //   243: iload           7
        //   245: lload_1        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            289
        //   251: ifne            287
        //   254: ifeq            278
        //   257: goto            264
        //   260: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: iconst_1       
        //   265: istore          11
        //   267: iload           7
        //   269: lload_1        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: iflt            327
        //   275: ifeq            322
        //   278: iload           11
        //   280: goto            287
        //   283: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: iload           7
        //   289: ifne            320
        //   292: ifeq            322
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: aload           9
        //   304: iload           10
        //   306: iinc            10, 1
        //   309: iload           13
        //   311: castore        
        //   312: iconst_0       
        //   313: goto            320
        //   316: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: istore          11
        //   322: iinc            12, 1
        //   325: iload           7
        //   327: ifeq            171
        //   330: new             Ljava/lang/String;
        //   333: dup            
        //   334: aload           9
        //   336: iconst_0       
        //   337: iload           10
        //   339: invokespecial   java/lang/String.<init>:([CII)V
        //   342: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     56     59     63     Ljava/lang/RuntimeException;
        //  53     69     72     76     Ljava/lang/RuntimeException;
        //  63     82     85     89     Ljava/lang/RuntimeException;
        //  76     90     93     97     Ljava/lang/RuntimeException;
        //  98     114    117    121    Ljava/lang/RuntimeException;
        //  123    132    135    139    Ljava/lang/RuntimeException;
        //  129    142    142    146    Ljava/lang/RuntimeException;
        //  197    257    260    264    Ljava/lang/RuntimeException;
        //  267    280    283    287    Ljava/lang/RuntimeException;
        //  287    295    298    302    Ljava/lang/RuntimeException;
        //  292    313    316    320    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    private static boolean Vulcan_H(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       [C
        //    28: astore_1       
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    33: lload_2        
        //    34: lxor           
        //    35: lstore_2       
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    39: istore          5
        //    41: aload_1        
        //    42: ifnonnull       55
        //    45: iload           4
        //    47: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //    50: ireturn        
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: istore          6
        //    58: aload_1        
        //    59: arraylength    
        //    60: istore          7
        //    62: iload           6
        //    64: iload           7
        //    66: if_icmpge       131
        //    69: iload           4
        //    71: iload           5
        //    73: lload_2        
        //    74: lconst_0       
        //    75: lcmp           
        //    76: iflt            84
        //    79: ifeq            138
        //    82: iload           5
        //    84: ifeq            122
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: lload_2        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            128
        //   100: aload_1        
        //   101: iload           6
        //   103: caload         
        //   104: if_icmpne       123
        //   107: goto            114
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: iconst_1       
        //   115: goto            122
        //   118: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: ireturn        
        //   123: iinc            6, 1
        //   126: iload           5
        //   128: ifne            62
        //   131: lload_2        
        //   132: lconst_0       
        //   133: lcmp           
        //   134: ifle            69
        //   137: iconst_0       
        //   138: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  41     51     51     55     Ljava/lang/RuntimeException;
        //  69     87     90     94     Ljava/lang/RuntimeException;
        //  82     107    110    114    Ljava/lang/RuntimeException;
        //  94     115    118    122    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0084:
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
    
    public static String Vulcan_t(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_2       
        //    28: dup            
        //    29: iconst_3       
        //    30: aaload         
        //    31: checkcast       Ljava/lang/String;
        //    34: astore          6
        //    36: dup            
        //    37: iconst_4       
        //    38: aaload         
        //    39: checkcast       Ljava/lang/Long;
        //    42: invokevirtual   java/lang/Long.longValue:()J
        //    45: lstore          4
        //    47: pop            
        //    48: getstatic       ac/vulcan/anticheat/Vulcan_s.a:J
        //    51: lload           4
        //    53: lxor           
        //    54: lstore          4
        //    56: lload           4
        //    58: dup2           
        //    59: ldc2_w          91036688277709
        //    62: lxor           
        //    63: lstore          7
        //    65: dup2           
        //    66: ldc2_w          127375019616601
        //    69: lxor           
        //    70: lstore          9
        //    72: pop2           
        //    73: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    76: istore          11
        //    78: aload_3        
        //    79: iload           11
        //    81: ifne            101
        //    84: ifnonnull       100
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: aconst_null    
        //    95: areturn        
        //    96: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_3        
        //   101: invokevirtual   java/lang/String.length:()I
        //   104: iload           11
        //   106: lload           4
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            138
        //   113: ifne            134
        //   116: ifne            133
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: ldc             ""
        //   128: areturn        
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iload_1        
        //   134: aload_3        
        //   135: invokevirtual   java/lang/String.length:()I
        //   138: lload           4
        //   140: lconst_0       
        //   141: lcmp           
        //   142: ifle            186
        //   145: iload           11
        //   147: ifne            186
        //   150: if_icmple       165
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_3        
        //   161: invokevirtual   java/lang/String.length:()I
        //   164: istore_1       
        //   165: iload_2        
        //   166: iload           11
        //   168: lload           4
        //   170: lconst_0       
        //   171: lcmp           
        //   172: ifle            179
        //   175: ifne            241
        //   178: iconst_m1      
        //   179: goto            186
        //   182: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: lload           4
        //   188: lconst_0       
        //   189: lcmp           
        //   190: iflt            201
        //   193: if_icmpeq       230
        //   196: iload_2        
        //   197: aload_3        
        //   198: invokevirtual   java/lang/String.length:()I
        //   201: iload           11
        //   203: ifne            263
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: lload           4
        //   215: lconst_0       
        //   216: lcmp           
        //   217: iflt            245
        //   220: if_icmple       242
        //   223: goto            230
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload_3        
        //   231: invokevirtual   java/lang/String.length:()I
        //   234: goto            241
        //   237: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: istore_2       
        //   242: iload_2        
        //   243: iload           11
        //   245: lload           4
        //   247: lconst_0       
        //   248: lcmp           
        //   249: iflt            256
        //   252: ifne            267
        //   255: iload_1        
        //   256: goto            263
        //   259: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: if_icmpge       268
        //   266: iload_1        
        //   267: istore_2       
        //   268: new             Ljava/lang/StringBuffer;
        //   271: dup            
        //   272: invokespecial   java/lang/StringBuffer.<init>:()V
        //   275: astore          12
        //   277: aload_3        
        //   278: ldc             " "
        //   280: lload           7
        //   282: iload_1        
        //   283: iconst_4       
        //   284: anewarray       Ljava/lang/Object;
        //   287: dup_x1         
        //   288: swap           
        //   289: new             Ljava/lang/Integer;
        //   292: dup_x1         
        //   293: swap           
        //   294: invokespecial   java/lang/Integer.<init>:(I)V
        //   297: iconst_3       
        //   298: swap           
        //   299: aastore        
        //   300: dup_x2         
        //   301: dup_x2         
        //   302: pop            
        //   303: new             Ljava/lang/Long;
        //   306: dup_x2         
        //   307: dup_x2         
        //   308: pop            
        //   309: invokespecial   java/lang/Long.<init>:(J)V
        //   312: iconst_2       
        //   313: swap           
        //   314: aastore        
        //   315: dup_x1         
        //   316: swap           
        //   317: iconst_1       
        //   318: swap           
        //   319: aastore        
        //   320: dup_x1         
        //   321: swap           
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_j:([Ljava/lang/Object;)I
        //   328: istore          13
        //   330: iload           13
        //   332: iconst_m1      
        //   333: lload           4
        //   335: lconst_0       
        //   336: lcmp           
        //   337: iflt            453
        //   340: iload           11
        //   342: ifne            453
        //   345: if_icmpne       443
        //   348: goto            355
        //   351: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: aload           12
        //   357: aload_3        
        //   358: iconst_0       
        //   359: iload_2        
        //   360: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   363: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   366: iload           11
        //   368: ifne            576
        //   371: goto            378
        //   374: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: pop            
        //   379: iload_2        
        //   380: aload_3        
        //   381: invokevirtual   java/lang/String.length:()I
        //   384: if_icmpeq       574
        //   387: goto            394
        //   390: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload           12
        //   396: aload           6
        //   398: lload           9
        //   400: iconst_2       
        //   401: anewarray       Ljava/lang/Object;
        //   404: dup_x2         
        //   405: dup_x2         
        //   406: pop            
        //   407: new             Ljava/lang/Long;
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokespecial   java/lang/Long.<init>:(J)V
        //   416: iconst_1       
        //   417: swap           
        //   418: aastore        
        //   419: dup_x1         
        //   420: swap           
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_g:([Ljava/lang/Object;)Ljava/lang/String;
        //   427: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   430: pop            
        //   431: iload           11
        //   433: ifeq            574
        //   436: goto            443
        //   439: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: iload           13
        //   445: iload_2        
        //   446: goto            453
        //   449: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: if_icmple       517
        //   456: aload           12
        //   458: aload_3        
        //   459: iconst_0       
        //   460: iload_2        
        //   461: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   464: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   467: pop            
        //   468: aload           12
        //   470: aload           6
        //   472: lload           9
        //   474: iconst_2       
        //   475: anewarray       Ljava/lang/Object;
        //   478: dup_x2         
        //   479: dup_x2         
        //   480: pop            
        //   481: new             Ljava/lang/Long;
        //   484: dup_x2         
        //   485: dup_x2         
        //   486: pop            
        //   487: invokespecial   java/lang/Long.<init>:(J)V
        //   490: iconst_1       
        //   491: swap           
        //   492: aastore        
        //   493: dup_x1         
        //   494: swap           
        //   495: iconst_0       
        //   496: swap           
        //   497: aastore        
        //   498: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_g:([Ljava/lang/Object;)Ljava/lang/String;
        //   501: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   504: pop            
        //   505: iload           11
        //   507: ifeq            574
        //   510: goto            517
        //   513: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   516: athrow         
        //   517: aload           12
        //   519: aload_3        
        //   520: iconst_0       
        //   521: iload           13
        //   523: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   526: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   529: pop            
        //   530: aload           12
        //   532: aload           6
        //   534: lload           9
        //   536: iconst_2       
        //   537: anewarray       Ljava/lang/Object;
        //   540: dup_x2         
        //   541: dup_x2         
        //   542: pop            
        //   543: new             Ljava/lang/Long;
        //   546: dup_x2         
        //   547: dup_x2         
        //   548: pop            
        //   549: invokespecial   java/lang/Long.<init>:(J)V
        //   552: iconst_1       
        //   553: swap           
        //   554: aastore        
        //   555: dup_x1         
        //   556: swap           
        //   557: iconst_0       
        //   558: swap           
        //   559: aastore        
        //   560: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_g:([Ljava/lang/Object;)Ljava/lang/String;
        //   563: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   566: pop            
        //   567: goto            574
        //   570: invokestatic    ac/vulcan/anticheat/Vulcan_s.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: aload           12
        //   576: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   579: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  78     87     90     94     Ljava/lang/RuntimeException;
        //  84     96     96     100    Ljava/lang/RuntimeException;
        //  101    119    122    126    Ljava/lang/RuntimeException;
        //  116    129    129    133    Ljava/lang/RuntimeException;
        //  134    153    156    160    Ljava/lang/RuntimeException;
        //  165    179    182    186    Ljava/lang/RuntimeException;
        //  186    206    209    213    Ljava/lang/RuntimeException;
        //  196    223    226    230    Ljava/lang/RuntimeException;
        //  213    234    237    241    Ljava/lang/RuntimeException;
        //  242    256    259    263    Ljava/lang/RuntimeException;
        //  330    348    351    355    Ljava/lang/RuntimeException;
        //  345    371    374    378    Ljava/lang/RuntimeException;
        //  355    387    390    394    Ljava/lang/RuntimeException;
        //  378    436    439    443    Ljava/lang/RuntimeException;
        //  394    446    449    453    Ljava/lang/RuntimeException;
        //  453    510    513    517    Ljava/lang/RuntimeException;
        //  456    567    570    574    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0201:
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
        a = Vulcan_a.a(-2429043329146741120L, 3492924310557699035L, null).a(163168397207135L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
