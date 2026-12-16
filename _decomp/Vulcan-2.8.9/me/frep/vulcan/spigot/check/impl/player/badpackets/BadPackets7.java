// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = '7', complexType = "Transaction", description = "Replied to Transaction packets wrongly.", experimental = true)
public class BadPackets7 extends AbstractCheck
{
    private static final String[] b;
    
    public BadPackets7(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          38415638806639
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          127598532482992
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    46: astore          11
        //    48: aload           4
        //    50: lload           5
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    68: ifeq            529
        //    71: invokestatic    java/lang/System.currentTimeMillis:()J
        //    74: aload_0        
        //    75: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    78: iconst_0       
        //    79: anewarray       Ljava/lang/Object;
        //    82: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_M:([Ljava/lang/Object;)J
        //    92: lsub           
        //    93: lstore          12
        //    95: invokestatic    java/lang/System.currentTimeMillis:()J
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_n:([Ljava/lang/Object;)J
        //   116: lsub           
        //   117: lstore          14
        //   119: invokestatic    java/lang/System.currentTimeMillis:()J
        //   122: aload_0        
        //   123: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_X:([Ljava/lang/Object;)J
        //   140: lsub           
        //   141: lstore          16
        //   143: aload_0        
        //   144: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_u:([Ljava/lang/Object;)Ljava/util/Map;
        //   161: invokeinterface java/util/Map.size:()I
        //   166: istore          18
        //   168: invokestatic    java/lang/System.currentTimeMillis:()J
        //   171: aload_0        
        //   172: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //   178: lsub           
        //   179: ldc2_w          10000
        //   182: lcmp           
        //   183: aload           11
        //   185: ifnonnull       199
        //   188: ifge            202
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: iconst_1       
        //   199: goto            203
        //   202: iconst_0       
        //   203: istore          19
        //   205: lload           16
        //   207: ldc2_w          2000
        //   210: lcmp           
        //   211: aload           11
        //   213: lload_2        
        //   214: lconst_0       
        //   215: lcmp           
        //   216: ifle            236
        //   219: ifnonnull       234
        //   222: ifge            322
        //   225: goto            232
        //   228: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: iload           18
        //   234: aload           11
        //   236: lload_2        
        //   237: lconst_0       
        //   238: lcmp           
        //   239: iflt            271
        //   242: ifnonnull       269
        //   245: iconst_3       
        //   246: if_icmple       322
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: lload           12
        //   258: ldc2_w          5000
        //   261: lcmp           
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: aload           11
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            305
        //   277: ifnonnull       303
        //   280: ifle            322
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: lload           14
        //   292: ldc2_w          1000
        //   295: lcmp           
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: aload           11
        //   305: ifnonnull       319
        //   308: ifge            322
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: iconst_1       
        //   319: goto            323
        //   322: iconst_0       
        //   323: istore          20
        //   325: iload           20
        //   327: aload           11
        //   329: lload_2        
        //   330: lconst_0       
        //   331: lcmp           
        //   332: iflt            352
        //   335: ifnonnull       350
        //   338: ifeq            514
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: iload           19
        //   350: aload           11
        //   352: ifnonnull       414
        //   355: ifne            514
        //   358: goto            365
        //   361: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: aload_0        
        //   366: aload           11
        //   368: lload_2        
        //   369: lconst_0       
        //   370: lcmp           
        //   371: ifle            480
        //   374: ifnonnull       418
        //   377: goto            384
        //   380: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   383: athrow         
        //   384: lload           9
        //   386: iconst_1       
        //   387: anewarray       Ljava/lang/Object;
        //   390: dup_x2         
        //   391: dup_x2         
        //   392: pop            
        //   393: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   396: iconst_0       
        //   397: swap           
        //   398: aastore        
        //   399: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_p:([Ljava/lang/Object;)D
        //   402: aload_0        
        //   403: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_A:D
        //   406: dcmpl          
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: ifle            529
        //   417: aload_0        
        //   418: new             Ljava/lang/StringBuilder;
        //   421: dup            
        //   422: invokespecial   java/lang/StringBuilder.<init>:()V
        //   425: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.b:[Ljava/lang/String;
        //   428: iconst_1       
        //   429: aaload         
        //   430: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   433: lload           16
        //   435: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   438: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.b:[Ljava/lang/String;
        //   441: iconst_0       
        //   442: aaload         
        //   443: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   446: iload           18
        //   448: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   451: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.b:[Ljava/lang/String;
        //   454: iconst_2       
        //   455: aaload         
        //   456: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   459: lload           12
        //   461: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   464: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.b:[Ljava/lang/String;
        //   467: iconst_3       
        //   468: aaload         
        //   469: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   472: lload           14
        //   474: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   477: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   480: lload           7
        //   482: iconst_2       
        //   483: anewarray       Ljava/lang/Object;
        //   486: dup_x2         
        //   487: dup_x2         
        //   488: pop            
        //   489: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   492: iconst_1       
        //   493: swap           
        //   494: aastore        
        //   495: dup_x1         
        //   496: swap           
        //   497: iconst_0       
        //   498: swap           
        //   499: aastore        
        //   500: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_s:([Ljava/lang/Object;)V
        //   503: lload_2        
        //   504: lconst_0       
        //   505: lcmp           
        //   506: iflt            522
        //   509: aload           11
        //   511: ifnull          529
        //   514: aload_0        
        //   515: iconst_0       
        //   516: anewarray       Ljava/lang/Object;
        //   519: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.Vulcan_f:([Ljava/lang/Object;)V
        //   522: goto            529
        //   525: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPackets7.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: return         
        //    StackMapTable: 00 28 FF 00 C2 00 0C 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 00 01 07 00 1A 03 40 01 02 40 01 FF 00 18 00 0D 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0D 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 00 02 01 07 00 6C 4F 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 00 02 01 07 00 6C 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 00 02 01 07 00 6C 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 0E 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 01 00 02 01 07 00 6C 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 3D 00 0E 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 04 04 04 01 01 01 00 02 07 00 02 07 00 6C 21 07 42 07 00 1A FF 00 03 00 08 07 00 02 07 00 6A 04 07 00 22 04 04 04 07 00 6C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  168    191    194    198    Ljava/lang/RuntimeException;
        //  205    225    228    232    Ljava/lang/RuntimeException;
        //  234    249    252    256    Ljava/lang/RuntimeException;
        //  245    262    265    269    Ljava/lang/RuntimeException;
        //  269    283    286    290    Ljava/lang/RuntimeException;
        //  280    296    299    303    Ljava/lang/RuntimeException;
        //  303    311    314    318    Ljava/lang/RuntimeException;
        //  325    341    344    348    Ljava/lang/RuntimeException;
        //  350    358    361    365    Ljava/lang/RuntimeException;
        //  355    377    380    384    Ljava/lang/RuntimeException;
        //  365    407    410    414    Ljava/lang/RuntimeException;
        //  418    522    525    529    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0365:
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
        final String[] b2 = new String[4];
        int n = 0;
        String s;
        int n2 = (s = "u\u0004.\u0019+)\f\b9\u0014(\b\b)]h").length();
        int n3 = 7;
        int n4 = -1;
    Label_0022:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 72));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0251: {
                            if (length > 1) {
                                break Label_0251;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 29;
                                    case 1 -> 61;
                                    case 2 -> 19;
                                    case 3 -> 52;
                                    case 4 -> 22;
                                    case 5 -> 4;
                                    default -> 121;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0022;
                            }
                            n2 = (s = "5C~PZi\u001dtL&\b5A_Yrm\b(").length();
                            n3 = 10;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0022;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 8)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
