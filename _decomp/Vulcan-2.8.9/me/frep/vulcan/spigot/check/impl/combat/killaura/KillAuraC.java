// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'C', complexType = "Head Snap", experimental = false, description = "Invalid acceleration.")
public class KillAuraC extends AbstractCheck
{
    private static final String[] b;
    
    public KillAuraC(final Vulcan_eR vulcan_eR) {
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
        //    35: ldc2_w          127598532482992
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    45: astore          11
        //    47: aload_2        
        //    48: lload           7
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    66: aload           11
        //    68: ifnonnull       108
        //    71: ifeq            528
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: aload           11
        //    84: ifnonnull       120
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: iconst_0       
        //    95: anewarray       Ljava/lang/Object;
        //    98: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_j:([Ljava/lang/Object;)I
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_3       
        //   109: if_icmpge       528
        //   112: aload_0        
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   123: iconst_0       
        //   124: anewarray       Ljava/lang/Object;
        //   127: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)D
        //   137: dstore          12
        //   139: aload_0        
        //   140: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   157: dstore          14
        //   159: aload_0        
        //   160: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   170: iconst_0       
        //   171: anewarray       Ljava/lang/Object;
        //   174: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   177: fstore          16
        //   179: aload_0        
        //   180: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   197: fstore          17
        //   199: aload_0        
        //   200: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   203: iconst_0       
        //   204: anewarray       Ljava/lang/Object;
        //   207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   210: iconst_0       
        //   211: anewarray       Ljava/lang/Object;
        //   214: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_d:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   217: instanceof      Lorg/bukkit/entity/Player;
        //   220: istore          18
        //   222: dload           12
        //   224: ldc2_w          0.001
        //   227: dcmpg          
        //   228: aload           11
        //   230: lload_3        
        //   231: lconst_0       
        //   232: lcmp           
        //   233: iflt            263
        //   236: ifnonnull       261
        //   239: ifge            370
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: fload           16
        //   251: ldc             10.0
        //   253: fcmpl          
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload           11
        //   263: lload_3        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: iflt            298
        //   269: ifnonnull       296
        //   272: ifle            370
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: fload           17
        //   284: f2d            
        //   285: ldc2_w          26.5
        //   288: dcmpl          
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: aload           11
        //   298: lload_3        
        //   299: lconst_0       
        //   300: lcmp           
        //   301: iflt            321
        //   304: ifnonnull       319
        //   307: ifle            370
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: iload           18
        //   319: aload           11
        //   321: lload_3        
        //   322: lconst_0       
        //   323: lcmp           
        //   324: ifle            353
        //   327: ifnonnull       351
        //   330: ifeq            370
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: dload           14
        //   342: dconst_0       
        //   343: dcmpl          
        //   344: goto            351
        //   347: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   350: athrow         
        //   351: aload           11
        //   353: ifnonnull       367
        //   356: ifle            370
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: iconst_1       
        //   367: goto            371
        //   370: iconst_0       
        //   371: istore          19
        //   373: iload           19
        //   375: aload           11
        //   377: ifnonnull       439
        //   380: ifeq            513
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: aload_0        
        //   391: aload           11
        //   393: lload_3        
        //   394: lconst_0       
        //   395: lcmp           
        //   396: ifle            499
        //   399: ifnonnull       443
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: lload           9
        //   411: iconst_1       
        //   412: anewarray       Ljava/lang/Object;
        //   415: dup_x2         
        //   416: dup_x2         
        //   417: pop            
        //   418: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_p:([Ljava/lang/Object;)D
        //   427: aload_0        
        //   428: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_A:D
        //   431: dcmpl          
        //   432: goto            439
        //   435: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   438: athrow         
        //   439: ifle            528
        //   442: aload_0        
        //   443: new             Ljava/lang/StringBuilder;
        //   446: dup            
        //   447: invokespecial   java/lang/StringBuilder.<init>:()V
        //   450: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.b:[Ljava/lang/String;
        //   453: iconst_1       
        //   454: aaload         
        //   455: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   458: dload           12
        //   460: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   463: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.b:[Ljava/lang/String;
        //   466: iconst_0       
        //   467: aaload         
        //   468: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   471: fload           16
        //   473: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   476: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   479: lload           5
        //   481: iconst_2       
        //   482: anewarray       Ljava/lang/Object;
        //   485: dup_x2         
        //   486: dup_x2         
        //   487: pop            
        //   488: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   491: iconst_1       
        //   492: swap           
        //   493: aastore        
        //   494: dup_x1         
        //   495: swap           
        //   496: iconst_0       
        //   497: swap           
        //   498: aastore        
        //   499: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_s:([Ljava/lang/Object;)V
        //   502: lload_3        
        //   503: lconst_0       
        //   504: lcmp           
        //   505: ifle            521
        //   508: aload           11
        //   510: ifnull          528
        //   513: aload_0        
        //   514: iconst_0       
        //   515: anewarray       Ljava/lang/Object;
        //   518: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.Vulcan_f:([Ljava/lang/Object;)V
        //   521: goto            528
        //   524: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   527: athrow         
        //   528: return         
        //    StackMapTable: 00 2C FF 00 4D 00 08 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 7C 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 00 01 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 00 02 01 07 00 3C 4E 07 00 1A 03 49 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 00 02 01 07 00 3C 4E 07 00 1A 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 00 02 01 07 00 3C 4E 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 00 02 01 07 00 3C 48 07 00 1A 03 40 01 02 40 01 FF 00 0E 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 01 00 01 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 37 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 03 03 02 02 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 1A FF 00 03 00 08 07 00 02 07 00 3A 07 00 22 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     87     90     94     Ljava/lang/RuntimeException;
        //  81     101    104    108    Ljava/lang/RuntimeException;
        //  108    113    116    120    Ljava/lang/RuntimeException;
        //  222    242    245    249    Ljava/lang/RuntimeException;
        //  239    254    257    261    Ljava/lang/RuntimeException;
        //  261    275    278    282    Ljava/lang/RuntimeException;
        //  272    289    292    296    Ljava/lang/RuntimeException;
        //  296    310    313    317    Ljava/lang/RuntimeException;
        //  319    333    336    340    Ljava/lang/RuntimeException;
        //  330    344    347    351    Ljava/lang/RuntimeException;
        //  351    359    362    366    Ljava/lang/RuntimeException;
        //  373    383    386    390    Ljava/lang/RuntimeException;
        //  380    402    405    409    Ljava/lang/RuntimeException;
        //  390    432    435    439    Ljava/lang/RuntimeException;
        //  443    521    524    528    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0081:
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
        final int length = (s = "fH\u0011xb\u0011\u0019'[I\u0006'O\u0017qzM").length();
        int char1 = 10;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 48);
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
                                case 0 -> 118;
                                case 1 -> 28;
                                case 2 -> 68;
                                case 3 -> 36;
                                case 4 -> 38;
                                case 5 -> 64;
                                default -> 112;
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
