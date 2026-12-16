// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.sprint;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Sprint", type = 'A', complexType = "Angle", description = "Invalid sprint direction.")
public class SprintA extends AbstractCheck
{
    private static int[] Vulcan_X;
    private static final String[] b;
    
    public SprintA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          73208193498323
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_c:()[I
        //    52: astore          13
        //    54: aload_2        
        //    55: lload           7
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    73: aload           13
        //    75: ifnonnull       115
        //    78: ifeq            591
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: aload           13
        //    91: ifnonnull       119
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_i:([Ljava/lang/Object;)Z
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: ifne            591
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_r:([Ljava/lang/Object;)F
        //   136: fstore          14
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HH:([Ljava/lang/Object;)I
        //   156: istore          15
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_x:([Ljava/lang/Object;)I
        //   176: istore          16
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   196: dstore          17
        //   198: iload           16
        //   200: aload           13
        //   202: lload_3        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: ifle            239
        //   208: ifnonnull       237
        //   211: bipush          10
        //   213: if_icmple       315
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: fload           14
        //   225: f2d            
        //   226: ldc2_w          1.5
        //   229: dcmpl          
        //   230: goto            237
        //   233: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   236: athrow         
        //   237: aload           13
        //   239: lload_3        
        //   240: lconst_0       
        //   241: lcmp           
        //   242: iflt            262
        //   245: ifnonnull       260
        //   248: ifle            315
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: iload           15
        //   260: aload           13
        //   262: lload_3        
        //   263: lconst_0       
        //   264: lcmp           
        //   265: ifle            298
        //   268: ifnonnull       296
        //   271: bipush          6
        //   273: if_icmple       315
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: dload           17
        //   285: ldc2_w          0.25
        //   288: dcmpl          
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: aload           13
        //   298: ifnonnull       312
        //   301: ifle            315
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: iconst_1       
        //   312: goto            316
        //   315: iconst_0       
        //   316: istore          19
        //   318: aload_0        
        //   319: bipush          10
        //   321: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   324: dup            
        //   325: iconst_0       
        //   326: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   329: aastore        
        //   330: dup            
        //   331: iconst_1       
        //   332: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   335: aastore        
        //   336: dup            
        //   337: iconst_2       
        //   338: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   341: aastore        
        //   342: dup            
        //   343: iconst_3       
        //   344: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   347: aastore        
        //   348: dup            
        //   349: iconst_4       
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: aastore        
        //   354: dup            
        //   355: iconst_5       
        //   356: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   359: aastore        
        //   360: dup            
        //   361: bipush          6
        //   363: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   366: aastore        
        //   367: dup            
        //   368: bipush          7
        //   370: getstatic       me/frep/vulcan/spigot/Vulcan_D.ICE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   373: aastore        
        //   374: dup            
        //   375: bipush          8
        //   377: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   380: aastore        
        //   381: dup            
        //   382: bipush          9
        //   384: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   387: aastore        
        //   388: lload           9
        //   390: iconst_2       
        //   391: anewarray       Ljava/lang/Object;
        //   394: dup_x2         
        //   395: dup_x2         
        //   396: pop            
        //   397: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   400: iconst_1       
        //   401: swap           
        //   402: aastore        
        //   403: dup_x1         
        //   404: swap           
        //   405: iconst_0       
        //   406: swap           
        //   407: aastore        
        //   408: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_H:([Ljava/lang/Object;)Z
        //   411: istore          20
        //   413: iload           19
        //   415: aload           13
        //   417: lload_3        
        //   418: lconst_0       
        //   419: lcmp           
        //   420: iflt            440
        //   423: ifnonnull       438
        //   426: ifeq            576
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: iload           20
        //   438: aload           13
        //   440: ifnonnull       502
        //   443: ifne            576
        //   446: goto            453
        //   449: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: aload_0        
        //   454: lload_3        
        //   455: lconst_0       
        //   456: lcmp           
        //   457: ifle            506
        //   460: aload           13
        //   462: ifnonnull       506
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: lload           11
        //   474: iconst_1       
        //   475: anewarray       Ljava/lang/Object;
        //   478: dup_x2         
        //   479: dup_x2         
        //   480: pop            
        //   481: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   484: iconst_0       
        //   485: swap           
        //   486: aastore        
        //   487: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_p:([Ljava/lang/Object;)D
        //   490: aload_0        
        //   491: getfield        me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_A:D
        //   494: dcmpl          
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: ifle            591
        //   505: aload_0        
        //   506: new             Ljava/lang/StringBuilder;
        //   509: dup            
        //   510: invokespecial   java/lang/StringBuilder.<init>:()V
        //   513: getstatic       me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.b:[Ljava/lang/String;
        //   516: iconst_1       
        //   517: aaload         
        //   518: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   521: fload           14
        //   523: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   526: getstatic       me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.b:[Ljava/lang/String;
        //   529: iconst_0       
        //   530: aaload         
        //   531: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   534: iload           16
        //   536: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   539: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   542: lload           5
        //   544: iconst_2       
        //   545: anewarray       Ljava/lang/Object;
        //   548: dup_x2         
        //   549: dup_x2         
        //   550: pop            
        //   551: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   554: iconst_1       
        //   555: swap           
        //   556: aastore        
        //   557: dup_x1         
        //   558: swap           
        //   559: iconst_0       
        //   560: swap           
        //   561: aastore        
        //   562: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_s:([Ljava/lang/Object;)V
        //   565: lload_3        
        //   566: lconst_0       
        //   567: lcmp           
        //   568: iflt            584
        //   571: aload           13
        //   573: ifnull          591
        //   576: aload_0        
        //   577: iconst_0       
        //   578: anewarray       Ljava/lang/Object;
        //   581: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.Vulcan_f:([Ljava/lang/Object;)V
        //   584: goto            591
        //   587: invokestatic    me/frep/vulcan/spigot/check/impl/movement/sprint/SprintA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   590: athrow         
        //   591: return         
        //    StackMapTable: 00 29 FF 00 54 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 43 07 00 02 FF 00 63 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 00 01 07 00 1A 03 49 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 00 02 01 07 00 3B 4E 07 00 1A 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 00 02 01 07 00 3B 50 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 00 02 01 07 00 3B 48 07 00 1A 03 40 01 02 40 01 FF 00 73 00 0F 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 02 01 01 03 01 01 00 02 01 07 00 3B 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     108    111    115    Ljava/lang/RuntimeException;
        //  198    216    219    223    Ljava/lang/RuntimeException;
        //  211    230    233    237    Ljava/lang/RuntimeException;
        //  237    251    254    258    Ljava/lang/RuntimeException;
        //  260    276    279    283    Ljava/lang/RuntimeException;
        //  271    289    292    296    Ljava/lang/RuntimeException;
        //  296    304    307    311    Ljava/lang/RuntimeException;
        //  413    429    432    436    Ljava/lang/RuntimeException;
        //  438    446    449    453    Ljava/lang/RuntimeException;
        //  443    465    468    472    Ljava/lang/RuntimeException;
        //  453    495    498    502    Ljava/lang/RuntimeException;
        //  506    584    587    591    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0088:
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
    
    public static void Vulcan_W(final int[] vulcan_X) {
        SprintA.Vulcan_X = vulcan_X;
    }
    
    public static int[] Vulcan_c() {
        return SprintA.Vulcan_X;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final int[] array = null;
        final String s;
        final int length = (s = "\u001aBWC\u0006jt\u0006[XYL\b$").length();
        int char1 = 7;
        int index = -1;
        Vulcan_W(array);
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 115);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 73;
                                case 1 -> 69;
                                case 2 -> 77;
                                case 3 -> 83;
                                case 4 -> 30;
                                case 5 -> 106;
                                default -> 58;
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
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
