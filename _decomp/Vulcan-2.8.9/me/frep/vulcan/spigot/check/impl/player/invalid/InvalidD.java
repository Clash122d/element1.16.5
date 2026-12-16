// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'D', complexType = "Acceleration", description = "Large yaw changes without decelerating.")
public class InvalidD extends AbstractCheck
{
    private static final String[] b;
    
    public InvalidD(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          134524518576306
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          13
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
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_Z:([Ljava/lang/Object;)Z
        //    75: ifeq            531
        //    78: aload_0        
        //    79: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //    96: dstore          14
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)D
        //   116: dstore          16
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   136: fstore          18
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_J:([Ljava/lang/Object;)F
        //   156: fstore          19
        //   158: dload           16
        //   160: ldc2_w          1.0E-5
        //   163: dcmpg          
        //   164: aload           13
        //   166: lload_2        
        //   167: lconst_0       
        //   168: lcmp           
        //   169: ifle            199
        //   172: ifnonnull       197
        //   175: ifge            283
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: fload           18
        //   187: ldc             15.0
        //   189: fcmpl          
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: aload           13
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: iflt            232
        //   205: ifnonnull       230
        //   208: ifle            283
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: fload           19
        //   220: ldc             15.0
        //   222: fcmpl          
        //   223: goto            230
        //   226: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: aload           13
        //   232: lload_2        
        //   233: lconst_0       
        //   234: lcmp           
        //   235: ifle            266
        //   238: ifnonnull       264
        //   241: ifle            283
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   250: athrow         
        //   251: dload           14
        //   253: ldc2_w          0.2
        //   256: dcmpl          
        //   257: goto            264
        //   260: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: aload           13
        //   266: ifnonnull       280
        //   269: ifle            283
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: iconst_1       
        //   280: goto            284
        //   283: iconst_0       
        //   284: istore          20
        //   286: aload_0        
        //   287: bipush          6
        //   289: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   292: dup            
        //   293: iconst_0       
        //   294: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   297: aastore        
        //   298: dup            
        //   299: iconst_1       
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   303: aastore        
        //   304: dup            
        //   305: iconst_2       
        //   306: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   309: aastore        
        //   310: dup            
        //   311: iconst_3       
        //   312: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   315: aastore        
        //   316: dup            
        //   317: iconst_4       
        //   318: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   321: aastore        
        //   322: dup            
        //   323: iconst_5       
        //   324: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   327: aastore        
        //   328: lload           9
        //   330: iconst_2       
        //   331: anewarray       Ljava/lang/Object;
        //   334: dup_x2         
        //   335: dup_x2         
        //   336: pop            
        //   337: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   340: iconst_1       
        //   341: swap           
        //   342: aastore        
        //   343: dup_x1         
        //   344: swap           
        //   345: iconst_0       
        //   346: swap           
        //   347: aastore        
        //   348: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_H:([Ljava/lang/Object;)Z
        //   351: istore          21
        //   353: iload           20
        //   355: aload           13
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: iflt            380
        //   363: ifnonnull       378
        //   366: ifeq            516
        //   369: goto            376
        //   372: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   375: athrow         
        //   376: iload           21
        //   378: aload           13
        //   380: ifnonnull       442
        //   383: ifne            516
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: aload_0        
        //   394: aload           13
        //   396: lload_2        
        //   397: lconst_0       
        //   398: lcmp           
        //   399: iflt            502
        //   402: ifnonnull       446
        //   405: goto            412
        //   408: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: lload           11
        //   414: iconst_1       
        //   415: anewarray       Ljava/lang/Object;
        //   418: dup_x2         
        //   419: dup_x2         
        //   420: pop            
        //   421: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   424: iconst_0       
        //   425: swap           
        //   426: aastore        
        //   427: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_p:([Ljava/lang/Object;)D
        //   430: aload_0        
        //   431: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_A:D
        //   434: dcmpl          
        //   435: goto            442
        //   438: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   441: athrow         
        //   442: ifle            531
        //   445: aload_0        
        //   446: new             Ljava/lang/StringBuilder;
        //   449: dup            
        //   450: invokespecial   java/lang/StringBuilder.<init>:()V
        //   453: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.b:[Ljava/lang/String;
        //   456: iconst_0       
        //   457: aaload         
        //   458: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   461: fload           18
        //   463: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   466: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.b:[Ljava/lang/String;
        //   469: iconst_1       
        //   470: aaload         
        //   471: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   474: dload           16
        //   476: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   479: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   482: lload           5
        //   484: iconst_2       
        //   485: anewarray       Ljava/lang/Object;
        //   488: dup_x2         
        //   489: dup_x2         
        //   490: pop            
        //   491: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   494: iconst_1       
        //   495: swap           
        //   496: aastore        
        //   497: dup_x1         
        //   498: swap           
        //   499: iconst_0       
        //   500: swap           
        //   501: aastore        
        //   502: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_s:([Ljava/lang/Object;)V
        //   505: lload_2        
        //   506: lconst_0       
        //   507: lcmp           
        //   508: iflt            524
        //   511: aload           13
        //   513: ifnull          531
        //   516: aload_0        
        //   517: iconst_0       
        //   518: anewarray       Ljava/lang/Object;
        //   521: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.Vulcan_f:([Ljava/lang/Object;)V
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: return         
        //    StackMapTable: 00 24 FF 00 B5 00 0D 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 00 02 01 07 00 5C 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 00 02 01 07 00 5C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 00 02 01 07 00 5C 48 07 00 18 03 40 01 02 40 01 FF 00 57 00 0F 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 01 01 00 02 01 07 00 5C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 37 00 0F 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 03 03 02 02 01 01 00 02 07 00 02 07 00 5A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 5A 04 07 00 20 04 04 04 04 07 00 5C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  158    178    181    185    Ljava/lang/RuntimeException;
        //  175    190    193    197    Ljava/lang/RuntimeException;
        //  197    211    214    218    Ljava/lang/RuntimeException;
        //  208    223    226    230    Ljava/lang/RuntimeException;
        //  230    244    247    251    Ljava/lang/RuntimeException;
        //  241    257    260    264    Ljava/lang/RuntimeException;
        //  264    272    275    279    Ljava/lang/RuntimeException;
        //  353    369    372    376    Ljava/lang/RuntimeException;
        //  378    386    389    393    Ljava/lang/RuntimeException;
        //  383    405    408    412    Ljava/lang/RuntimeException;
        //  393    435    438    442    Ljava/lang/RuntimeException;
        //  446    524    527    531    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0393:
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
        final int length = (s = "\u000eU\u001d\u000eWzC\u001d\r\u000eJQ\u0012\u0019SOG\u0018Q\u0005\u0013YM\u001f").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 22);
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
                                case 0 -> 124;
                                case 1 -> 38;
                                case 2 -> 103;
                                case 3 -> 108;
                                case 4 -> 32;
                                case 5 -> 53;
                                default -> 52;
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
