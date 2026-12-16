// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'X', complexType = "Analysis", description = "Generic rotation analysis heuristic.")
public class AimX extends AbstractCheck
{
    private static final String[] b;
    
    public AimX(final Vulcan_eR vulcan_eR) {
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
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
        //    77: ifne            117
        //    80: ifeq            514
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifne            129
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_j:([Ljava/lang/Object;)I
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_3       
        //   118: if_icmpge       514
        //   121: aload_0        
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   146: fstore          14
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   152: iconst_0       
        //   153: anewarray       Ljava/lang/Object;
        //   156: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   166: fstore          15
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        //   186: istore          16
        //   188: aload_0        
        //   189: iconst_2       
        //   190: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   193: dup            
        //   194: iconst_0       
        //   195: getstatic       me/frep/vulcan/spigot/Vulcan_D.CINEMATIC:Lme/frep/vulcan/spigot/Vulcan_D;
        //   198: aastore        
        //   199: dup            
        //   200: iconst_1       
        //   201: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   204: aastore        
        //   205: lload           9
        //   207: iconst_2       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x2         
        //   212: dup_x2         
        //   213: pop            
        //   214: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   217: iconst_1       
        //   218: swap           
        //   219: aastore        
        //   220: dup_x1         
        //   221: swap           
        //   222: iconst_0       
        //   223: swap           
        //   224: aastore        
        //   225: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_H:([Ljava/lang/Object;)Z
        //   228: istore          17
        //   230: iload           16
        //   232: iload           13
        //   234: lload_2        
        //   235: lconst_0       
        //   236: lcmp           
        //   237: iflt            270
        //   240: ifne            268
        //   243: sipush          205
        //   246: if_icmple       320
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: fload           14
        //   258: ldc             1.25
        //   260: fcmpl          
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iload           13
        //   270: lload_2        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: ifle            303
        //   276: ifne            301
        //   279: ifle            320
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: fload           15
        //   291: ldc             1.25
        //   293: fcmpl          
        //   294: goto            301
        //   297: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: iload           13
        //   303: ifne            317
        //   306: ifle            320
        //   309: goto            316
        //   312: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   315: athrow         
        //   316: iconst_1       
        //   317: goto            321
        //   320: iconst_0       
        //   321: istore          18
        //   323: iload           18
        //   325: iload           13
        //   327: lload_2        
        //   328: lconst_0       
        //   329: lcmp           
        //   330: iflt            350
        //   333: ifne            348
        //   336: ifeq            499
        //   339: goto            346
        //   342: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: iload           17
        //   348: iload           13
        //   350: ifne            412
        //   353: ifne            499
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: aload_0        
        //   364: lload_2        
        //   365: lconst_0       
        //   366: lcmp           
        //   367: iflt            416
        //   370: iload           13
        //   372: ifne            416
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: lload           11
        //   384: iconst_1       
        //   385: anewarray       Ljava/lang/Object;
        //   388: dup_x2         
        //   389: dup_x2         
        //   390: pop            
        //   391: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   394: iconst_0       
        //   395: swap           
        //   396: aastore        
        //   397: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_p:([Ljava/lang/Object;)D
        //   400: aload_0        
        //   401: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_A:D
        //   404: dcmpl          
        //   405: goto            412
        //   408: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: ifle            514
        //   415: aload_0        
        //   416: new             Ljava/lang/StringBuilder;
        //   419: dup            
        //   420: invokespecial   java/lang/StringBuilder.<init>:()V
        //   423: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimX.b:[Ljava/lang/String;
        //   426: iconst_2       
        //   427: aaload         
        //   428: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   431: iload           16
        //   433: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   436: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimX.b:[Ljava/lang/String;
        //   439: iconst_0       
        //   440: aaload         
        //   441: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   444: fload           14
        //   446: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   449: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimX.b:[Ljava/lang/String;
        //   452: iconst_1       
        //   453: aaload         
        //   454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   457: fload           15
        //   459: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   462: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   465: lload           5
        //   467: iconst_2       
        //   468: anewarray       Ljava/lang/Object;
        //   471: dup_x2         
        //   472: dup_x2         
        //   473: pop            
        //   474: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   477: iconst_1       
        //   478: swap           
        //   479: aastore        
        //   480: dup_x1         
        //   481: swap           
        //   482: iconst_0       
        //   483: swap           
        //   484: aastore        
        //   485: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_s:([Ljava/lang/Object;)V
        //   488: lload_2        
        //   489: lconst_0       
        //   490: lcmp           
        //   491: iflt            507
        //   494: iload           13
        //   496: ifeq            514
        //   499: aload_0        
        //   500: iconst_0       
        //   501: anewarray       Ljava/lang/Object;
        //   504: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimX.Vulcan_f:([Ljava/lang/Object;)V
        //   507: goto            514
        //   510: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimX.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   513: athrow         
        //   514: return         
        //    StackMapTable: 00 26 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 47 07 00 18 43 07 00 02 FF 00 7A 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 02 01 01 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 02 02 01 01 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 52 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     110    113    117    Ljava/lang/RuntimeException;
        //  117    122    125    129    Ljava/lang/RuntimeException;
        //  230    249    252    256    Ljava/lang/RuntimeException;
        //  243    261    264    268    Ljava/lang/RuntimeException;
        //  268    282    285    289    Ljava/lang/RuntimeException;
        //  279    294    297    301    Ljava/lang/RuntimeException;
        //  301    309    312    316    Ljava/lang/RuntimeException;
        //  323    339    342    346    Ljava/lang/RuntimeException;
        //  348    356    359    363    Ljava/lang/RuntimeException;
        //  353    375    378    382    Ljava/lang/RuntimeException;
        //  363    405    408    412    Ljava/lang/RuntimeException;
        //  416    507    510    514    Ljava/lang/RuntimeException;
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
        final int length = (s = "@=|h(L\u0004\u0001.$\f@=|h(L\r\t-zla\u0005\u0013<wwa").length();
        int char1 = 10;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 116);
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
                                case 0 -> 20;
                                case 1 -> 45;
                                case 2 -> 109;
                                case 3 -> 112;
                                case 4 -> 40;
                                case 5 -> 89;
                                default -> 41;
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
