// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'O', complexType = "Small Yaw", description = "Too small pitch change.")
public class AimO extends AbstractCheck
{
    private static final String[] b;
    
    public AimO(final Vulcan_eR vulcan_eR) {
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          53825466244348
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          22394429842471
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
        //    53: istore          13
        //    55: aload           4
        //    57: lload           9
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifeq            137
        //    80: ifeq            591
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifeq            141
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: lload           7
        //   105: iconst_2       
        //   106: iconst_2       
        //   107: anewarray       Ljava/lang/Object;
        //   110: dup_x1         
        //   111: swap           
        //   112: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   115: iconst_1       
        //   116: swap           
        //   117: aastore        
        //   118: dup_x2         
        //   119: dup_x2         
        //   120: pop            
        //   121: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_l:([Ljava/lang/Object;)Z
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifeq            591
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   158: fstore          14
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   178: fstore          15
        //   180: fload           15
        //   182: f2d            
        //   183: ldc2_w          0.05
        //   186: dcmpg          
        //   187: iload           13
        //   189: lload_2        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            221
        //   195: ifeq            219
        //   198: ifge            270
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: fload           15
        //   210: fconst_0       
        //   211: fcmpl          
        //   212: goto            219
        //   215: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: iload           13
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: ifle            253
        //   227: ifeq            251
        //   230: ifle            270
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: fload           14
        //   242: fconst_0       
        //   243: fcmpl          
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: iload           13
        //   253: ifeq            267
        //   256: ifne            270
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: iconst_1       
        //   267: goto            271
        //   270: iconst_0       
        //   271: istore          16
        //   273: aload_0        
        //   274: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   277: iconst_0       
        //   278: anewarray       Ljava/lang/Object;
        //   281: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   284: iconst_0       
        //   285: anewarray       Ljava/lang/Object;
        //   288: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   291: astore          17
        //   293: aload           17
        //   295: iload           13
        //   297: lload_2        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: iflt            320
        //   303: ifeq            318
        //   306: ifnull          336
        //   309: goto            316
        //   312: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   315: athrow         
        //   316: aload           17
        //   318: iload           13
        //   320: ifeq            343
        //   323: instanceof      Lorg/bukkit/entity/Player;
        //   326: ifne            341
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: return         
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: aload           17
        //   343: checkcast       Lorg/bukkit/entity/Player;
        //   346: astore          18
        //   348: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   351: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   354: aload           18
        //   356: iconst_1       
        //   357: anewarray       Ljava/lang/Object;
        //   360: dup_x1         
        //   361: swap           
        //   362: iconst_0       
        //   363: swap           
        //   364: aastore        
        //   365: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   368: astore          19
        //   370: aload           19
        //   372: iload           13
        //   374: lload_2        
        //   375: lconst_0       
        //   376: lcmp           
        //   377: ifle            397
        //   380: ifeq            396
        //   383: ifnonnull       394
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: return         
        //   394: aload           19
        //   396: iconst_0       
        //   397: anewarray       Ljava/lang/Object;
        //   400: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   403: iconst_0       
        //   404: anewarray       Ljava/lang/Object;
        //   407: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   410: ldc2_w          0.03
        //   413: dcmpg          
        //   414: iload           13
        //   416: lload_2        
        //   417: lconst_0       
        //   418: lcmp           
        //   419: ifle            440
        //   422: ifeq            438
        //   425: ifge            436
        //   428: goto            435
        //   431: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   434: athrow         
        //   435: return         
        //   436: iload           16
        //   438: iload           13
        //   440: ifeq            502
        //   443: ifeq            576
        //   446: goto            453
        //   449: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: aload_0        
        //   454: lload_2        
        //   455: lconst_0       
        //   456: lcmp           
        //   457: iflt            506
        //   460: iload           13
        //   462: ifeq            506
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   487: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_p:([Ljava/lang/Object;)D
        //   490: aload_0        
        //   491: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_A:D
        //   494: dcmpl          
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: ifle            591
        //   505: aload_0        
        //   506: new             Ljava/lang/StringBuilder;
        //   509: dup            
        //   510: invokespecial   java/lang/StringBuilder.<init>:()V
        //   513: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimO.b:[Ljava/lang/String;
        //   516: iconst_0       
        //   517: aaload         
        //   518: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   521: fload           15
        //   523: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   526: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimO.b:[Ljava/lang/String;
        //   529: iconst_1       
        //   530: aaload         
        //   531: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   534: fload           14
        //   536: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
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
        //   562: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_s:([Ljava/lang/Object;)V
        //   565: lload_2        
        //   566: lconst_0       
        //   567: lcmp           
        //   568: ifle            584
        //   571: iload           13
        //   573: ifne            591
        //   576: aload_0        
        //   577: iconst_0       
        //   578: anewarray       Ljava/lang/Object;
        //   581: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimO.Vulcan_f:([Ljava/lang/Object;)V
        //   584: goto            591
        //   587: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimO.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   590: athrow         
        //   591: return         
        //    StackMapTable: 00 34 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 5D 07 00 18 43 01 43 07 00 02 FF 00 3E 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 01 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 02 01 01 4E 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 28 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 07 00 67 00 01 07 00 18 03 41 07 00 67 FF 00 01 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 07 00 67 00 02 07 00 67 01 4B 07 00 18 03 40 07 00 18 03 41 07 00 67 FF 00 2D 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 07 00 67 07 00 69 07 00 4C 00 01 07 00 18 03 00 41 07 00 4C FF 00 00 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 07 00 67 07 00 69 07 00 4C 00 02 07 00 4C 01 61 07 00 18 03 00 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 07 00 67 07 00 69 07 00 4C 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 45 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     130    133    137    Ljava/lang/RuntimeException;
        //  180    201    204    208    Ljava/lang/RuntimeException;
        //  198    212    215    219    Ljava/lang/RuntimeException;
        //  219    233    236    240    Ljava/lang/RuntimeException;
        //  230    244    247    251    Ljava/lang/RuntimeException;
        //  251    259    262    266    Ljava/lang/RuntimeException;
        //  293    309    312    316    Ljava/lang/RuntimeException;
        //  318    329    332    336    Ljava/lang/RuntimeException;
        //  323    337    337    341    Ljava/lang/RuntimeException;
        //  370    386    389    393    Ljava/lang/RuntimeException;
        //  396    428    431    435    Ljava/lang/RuntimeException;
        //  438    446    449    453    Ljava/lang/RuntimeException;
        //  443    465    468    472    Ljava/lang/RuntimeException;
        //  453    495    498    502    Ljava/lang/RuntimeException;
        //  506    584    587    591    Ljava/lang/RuntimeException;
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\u0007k[\u0004E\u0011j\u0017m_M\nCjR\u001cP Z\u0002y\n").length();
        int char1 = 11;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 117);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 22;
                                case 1 -> 123;
                                case 2 -> 66;
                                case 3 -> 5;
                                case 4 -> 81;
                                case 5 -> 52;
                                default -> 118;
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
