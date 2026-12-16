// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'W', complexType = "Analysis", description = "Generic rotation analysis heuristic.")
public class AimW extends AbstractCheck
{
    private static final String[] b;
    
    public AimW(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          22394429842471
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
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
        //    57: lload           7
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
        //    77: ifeq            117
        //    80: ifeq            507
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifeq            129
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_j:([Ljava/lang/Object;)I
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_3       
        //   118: if_icmpge       507
        //   121: aload_0        
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   146: fstore          14
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   152: iconst_0       
        //   153: anewarray       Ljava/lang/Object;
        //   156: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   166: fstore          15
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        //   186: istore          16
        //   188: aload_0        
        //   189: iconst_1       
        //   190: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   193: dup            
        //   194: iconst_0       
        //   195: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   198: aastore        
        //   199: lload           9
        //   201: iconst_2       
        //   202: anewarray       Ljava/lang/Object;
        //   205: dup_x2         
        //   206: dup_x2         
        //   207: pop            
        //   208: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   211: iconst_1       
        //   212: swap           
        //   213: aastore        
        //   214: dup_x1         
        //   215: swap           
        //   216: iconst_0       
        //   217: swap           
        //   218: aastore        
        //   219: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_H:([Ljava/lang/Object;)Z
        //   222: istore          17
        //   224: iload           16
        //   226: iload           13
        //   228: lload_2        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: iflt            263
        //   234: ifeq            261
        //   237: bipush          -10
        //   239: if_icmpge       313
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: fload           14
        //   251: ldc             1.25
        //   253: fcmpl          
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: iload           13
        //   263: lload_2        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: ifle            296
        //   269: ifeq            294
        //   272: ifle            313
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: fload           15
        //   284: ldc             1.25
        //   286: fcmpl          
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: iload           13
        //   296: ifeq            310
        //   299: ifle            313
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: iconst_1       
        //   310: goto            314
        //   313: iconst_0       
        //   314: istore          18
        //   316: iload           18
        //   318: iload           13
        //   320: lload_2        
        //   321: lconst_0       
        //   322: lcmp           
        //   323: iflt            343
        //   326: ifeq            341
        //   329: ifeq            492
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: iload           17
        //   341: iload           13
        //   343: ifeq            405
        //   346: ifne            492
        //   349: goto            356
        //   352: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: aload_0        
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: ifle            409
        //   363: iload           13
        //   365: ifeq            409
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: lload           11
        //   377: iconst_1       
        //   378: anewarray       Ljava/lang/Object;
        //   381: dup_x2         
        //   382: dup_x2         
        //   383: pop            
        //   384: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   387: iconst_0       
        //   388: swap           
        //   389: aastore        
        //   390: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_p:([Ljava/lang/Object;)D
        //   393: aload_0        
        //   394: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_A:D
        //   397: dcmpl          
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: ifle            507
        //   408: aload_0        
        //   409: new             Ljava/lang/StringBuilder;
        //   412: dup            
        //   413: invokespecial   java/lang/StringBuilder.<init>:()V
        //   416: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimW.b:[Ljava/lang/String;
        //   419: iconst_2       
        //   420: aaload         
        //   421: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   424: iload           16
        //   426: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   429: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimW.b:[Ljava/lang/String;
        //   432: iconst_1       
        //   433: aaload         
        //   434: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   437: fload           14
        //   439: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   442: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimW.b:[Ljava/lang/String;
        //   445: iconst_0       
        //   446: aaload         
        //   447: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   450: fload           15
        //   452: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   455: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   458: lload           5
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
        //   478: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_s:([Ljava/lang/Object;)V
        //   481: lload_2        
        //   482: lconst_0       
        //   483: lcmp           
        //   484: ifle            500
        //   487: iload           13
        //   489: ifne            507
        //   492: aload_0        
        //   493: iconst_0       
        //   494: anewarray       Ljava/lang/Object;
        //   497: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimW.Vulcan_f:([Ljava/lang/Object;)V
        //   500: goto            507
        //   503: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   506: athrow         
        //   507: return         
        //    StackMapTable: 00 26 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 47 07 00 18 43 07 00 02 FF 00 73 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 02 01 01 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 52 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     110    113    117    Ljava/lang/RuntimeException;
        //  117    122    125    129    Ljava/lang/RuntimeException;
        //  224    242    245    249    Ljava/lang/RuntimeException;
        //  237    254    257    261    Ljava/lang/RuntimeException;
        //  261    275    278    282    Ljava/lang/RuntimeException;
        //  272    287    290    294    Ljava/lang/RuntimeException;
        //  294    302    305    309    Ljava/lang/RuntimeException;
        //  316    332    335    339    Ljava/lang/RuntimeException;
        //  341    349    352    356    Ljava/lang/RuntimeException;
        //  346    368    371    375    Ljava/lang/RuntimeException;
        //  356    398    401    405    Ljava/lang/RuntimeException;
        //  409    500    503    507    Ljava/lang/RuntimeException;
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
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "\u0004|\\\u001f(xrMlZ\u001ba\n\u0004|\\\u001f(x{Eo\u0004\u0005W}W\u0000a").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 111);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 75;
                                case 1 -> 119;
                                case 2 -> 86;
                                case 3 -> 28;
                                case 4 -> 51;
                                case 5 -> 118;
                                default -> 77;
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
