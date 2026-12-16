// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.velocity;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Velocity", type = 'B', complexType = "Horizontal", description = "Horizontal velocity modifications.")
public class VelocityB extends AbstractCheck
{
    private static final String[] b;
    
    public VelocityB(final Vulcan_eR vulcan_eR) {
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
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_k:()I
        //    53: istore          13
        //    55: aload           4
        //    57: lload           5
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifeq            115
        //    80: ifeq            867
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    94: iconst_0       
        //    95: anewarray       Ljava/lang/Object;
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Y:([Ljava/lang/Object;)I
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iload           13
        //   117: lload_2        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: iflt            128
        //   123: ifeq            146
        //   126: bipush          20
        //   128: if_icmpge       149
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: iconst_1       
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: goto            150
        //   149: iconst_0       
        //   150: istore          14
        //   152: iload           14
        //   154: iload           13
        //   156: lload_2        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            202
        //   162: ifeq            200
        //   165: ifne            215
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yC:([Ljava/lang/Object;)Z
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iload           13
        //   202: ifeq            234
        //   205: ifeq            216
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: return         
        //   216: aload_0        
        //   217: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)Z
        //   234: istore          15
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yn:([Ljava/lang/Object;)Z
        //   254: istore          16
        //   256: iload           15
        //   258: iload           13
        //   260: lload_2        
        //   261: lconst_0       
        //   262: lcmp           
        //   263: iflt            283
        //   266: ifeq            281
        //   269: ifne            867
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: iload           16
        //   281: iload           13
        //   283: ifeq            320
        //   286: ifeq            302
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: lload_2        
        //   297: lconst_0       
        //   298: lcmp           
        //   299: ifgt            867
        //   302: aload_0        
        //   303: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   306: iconst_0       
        //   307: anewarray       Ljava/lang/Object;
        //   310: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   313: iconst_0       
        //   314: anewarray       Ljava/lang/Object;
        //   317: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   320: istore          17
        //   322: iload           17
        //   324: iconst_1       
        //   325: if_icmpne       867
        //   328: aload_0        
        //   329: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //   346: astore          18
        //   348: aload           18
        //   350: ifnonnull       358
        //   353: return         
        //   354: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   357: athrow         
        //   358: aload_0        
        //   359: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   362: iconst_0       
        //   363: anewarray       Ljava/lang/Object;
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   376: dstore          19
        //   378: aload           18
        //   380: iconst_0       
        //   381: anewarray       Ljava/lang/Object;
        //   384: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   387: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   390: aload           18
        //   392: iconst_0       
        //   393: anewarray       Ljava/lang/Object;
        //   396: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   399: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   402: iconst_2       
        //   403: anewarray       Ljava/lang/Object;
        //   406: dup_x2         
        //   407: dup_x2         
        //   408: pop            
        //   409: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   412: iconst_1       
        //   413: swap           
        //   414: aastore        
        //   415: dup_x2         
        //   416: dup_x2         
        //   417: pop            
        //   418: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   427: dstore          21
        //   429: dload           21
        //   431: lload_2        
        //   432: lconst_0       
        //   433: lcmp           
        //   434: iflt            466
        //   437: ldc2_w          0.01
        //   440: iload           13
        //   442: ifeq            465
        //   445: dcmpg          
        //   446: ifge            461
        //   449: goto            456
        //   452: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   455: athrow         
        //   456: return         
        //   457: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   460: athrow         
        //   461: dload           19
        //   463: dload           21
        //   465: ddiv           
        //   466: dstore          23
        //   468: aload_0        
        //   469: bipush          25
        //   471: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   474: dup            
        //   475: iconst_0       
        //   476: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   479: aastore        
        //   480: dup            
        //   481: iconst_1       
        //   482: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   485: aastore        
        //   486: dup            
        //   487: iconst_2       
        //   488: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   491: aastore        
        //   492: dup            
        //   493: iconst_3       
        //   494: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   497: aastore        
        //   498: dup            
        //   499: iconst_4       
        //   500: getstatic       me/frep/vulcan/spigot/Vulcan_D.FALL_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   503: aastore        
        //   504: dup            
        //   505: iconst_5       
        //   506: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   509: aastore        
        //   510: dup            
        //   511: bipush          6
        //   513: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   516: aastore        
        //   517: dup            
        //   518: bipush          7
        //   520: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   523: aastore        
        //   524: dup            
        //   525: bipush          8
        //   527: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   530: aastore        
        //   531: dup            
        //   532: bipush          9
        //   534: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   537: aastore        
        //   538: dup            
        //   539: bipush          10
        //   541: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   544: aastore        
        //   545: dup            
        //   546: bipush          11
        //   548: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   551: aastore        
        //   552: dup            
        //   553: bipush          12
        //   555: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   558: aastore        
        //   559: dup            
        //   560: bipush          13
        //   562: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   565: aastore        
        //   566: dup            
        //   567: bipush          14
        //   569: getstatic       me/frep/vulcan/spigot/Vulcan_D.COMBO_MODE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   572: aastore        
        //   573: dup            
        //   574: bipush          15
        //   576: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   579: aastore        
        //   580: dup            
        //   581: bipush          16
        //   583: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   586: aastore        
        //   587: dup            
        //   588: bipush          17
        //   590: getstatic       me/frep/vulcan/spigot/Vulcan_D.NETHERITE_ARMOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   593: aastore        
        //   594: dup            
        //   595: bipush          18
        //   597: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   600: aastore        
        //   601: dup            
        //   602: bipush          19
        //   604: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   607: aastore        
        //   608: dup            
        //   609: bipush          20
        //   611: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   614: aastore        
        //   615: dup            
        //   616: bipush          21
        //   618: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   621: aastore        
        //   622: dup            
        //   623: bipush          22
        //   625: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   628: aastore        
        //   629: dup            
        //   630: bipush          23
        //   632: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   635: aastore        
        //   636: dup            
        //   637: bipush          24
        //   639: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   642: aastore        
        //   643: lload           9
        //   645: iconst_2       
        //   646: anewarray       Ljava/lang/Object;
        //   649: dup_x2         
        //   650: dup_x2         
        //   651: pop            
        //   652: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   655: iconst_1       
        //   656: swap           
        //   657: aastore        
        //   658: dup_x1         
        //   659: swap           
        //   660: iconst_0       
        //   661: swap           
        //   662: aastore        
        //   663: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_H:([Ljava/lang/Object;)Z
        //   666: istore          25
        //   668: dload           23
        //   670: ldc2_w          0.21
        //   673: dcmpg          
        //   674: iload           13
        //   676: lload_2        
        //   677: lconst_0       
        //   678: lcmp           
        //   679: ifle            699
        //   682: ifeq            697
        //   685: ifge            852
        //   688: goto            695
        //   691: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   694: athrow         
        //   695: iload           25
        //   697: iload           13
        //   699: ifeq            761
        //   702: ifne            852
        //   705: goto            712
        //   708: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   711: athrow         
        //   712: aload_0        
        //   713: lload_2        
        //   714: lconst_0       
        //   715: lcmp           
        //   716: iflt            765
        //   719: iload           13
        //   721: ifeq            765
        //   724: goto            731
        //   727: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   730: athrow         
        //   731: lload           11
        //   733: iconst_1       
        //   734: anewarray       Ljava/lang/Object;
        //   737: dup_x2         
        //   738: dup_x2         
        //   739: pop            
        //   740: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   743: iconst_0       
        //   744: swap           
        //   745: aastore        
        //   746: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_p:([Ljava/lang/Object;)D
        //   749: aload_0        
        //   750: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_A:D
        //   753: dcmpl          
        //   754: goto            761
        //   757: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   760: athrow         
        //   761: ifle            867
        //   764: aload_0        
        //   765: new             Ljava/lang/StringBuilder;
        //   768: dup            
        //   769: invokespecial   java/lang/StringBuilder.<init>:()V
        //   772: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.b:[Ljava/lang/String;
        //   775: iconst_2       
        //   776: aaload         
        //   777: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   780: dload           23
        //   782: ldc2_w          100.0
        //   785: dmul           
        //   786: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   789: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.b:[Ljava/lang/String;
        //   792: iconst_1       
        //   793: aaload         
        //   794: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   797: dload           19
        //   799: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   802: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.b:[Ljava/lang/String;
        //   805: iconst_0       
        //   806: aaload         
        //   807: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   810: dload           21
        //   812: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   815: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   818: lload           7
        //   820: iconst_2       
        //   821: anewarray       Ljava/lang/Object;
        //   824: dup_x2         
        //   825: dup_x2         
        //   826: pop            
        //   827: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   830: iconst_1       
        //   831: swap           
        //   832: aastore        
        //   833: dup_x1         
        //   834: swap           
        //   835: iconst_0       
        //   836: swap           
        //   837: aastore        
        //   838: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_s:([Ljava/lang/Object;)V
        //   841: lload_2        
        //   842: lconst_0       
        //   843: lcmp           
        //   844: iflt            860
        //   847: iload           13
        //   849: ifne            867
        //   852: aload_0        
        //   853: iconst_0       
        //   854: anewarray       Ljava/lang/Object;
        //   857: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.Vulcan_f:([Ljava/lang/Object;)V
        //   860: goto            867
        //   863: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   866: athrow         
        //   867: return         
        //    StackMapTable: 00 33 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 0C 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 02 01 01 45 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 14 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 01 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 00 02 01 01 48 07 00 18 03 00 51 01 FF 00 28 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 00 02 01 01 48 07 00 18 03 05 51 01 FF 00 21 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 01 07 00 6C 00 01 07 00 18 03 FF 00 5D 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 01 07 00 6C 03 03 00 01 07 00 18 03 40 07 00 18 03 FF 00 03 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 01 07 00 6C 03 03 00 02 03 03 40 03 FF 00 E0 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 01 07 00 6C 03 03 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 01 01 01 01 07 00 6C 03 03 03 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 56 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     108    111    115    Ljava/lang/RuntimeException;
        //  115    131    134    138    Ljava/lang/RuntimeException;
        //  126    139    142    146    Ljava/lang/RuntimeException;
        //  152    168    171    175    Ljava/lang/RuntimeException;
        //  165    193    196    200    Ljava/lang/RuntimeException;
        //  200    208    211    215    Ljava/lang/RuntimeException;
        //  256    272    275    279    Ljava/lang/RuntimeException;
        //  281    289    292    296    Ljava/lang/RuntimeException;
        //  348    354    354    358    Ljava/lang/RuntimeException;
        //  429    449    452    456    Ljava/lang/RuntimeException;
        //  445    457    457    461    Ljava/lang/RuntimeException;
        //  668    688    691    695    Ljava/lang/RuntimeException;
        //  697    705    708    712    Ljava/lang/RuntimeException;
        //  702    724    727    731    Ljava/lang/RuntimeException;
        //  712    754    757    761    Ljava/lang/RuntimeException;
        //  765    860    863    867    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0128:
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
        final int length = (s = "3k\u00029 \u000fwgd?\u000fr\n6=\u00030#\u0018\u007fKGZ\bcx\u00156*\u0002j.").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 107);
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
                                case 0 -> 120;
                                case 1 -> 118;
                                case 2 -> 12;
                                case 3 -> 62;
                                case 4 -> 36;
                                case 5 -> 7;
                                default -> 117;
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
