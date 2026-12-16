// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'B', complexType = "Acceleration", description = "Invalid Y-Axis change.")
public class ElytraB extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraB(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          73208193498323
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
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
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnull          104
        //    80: ifeq            703
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: iconst_0       
        //    91: anewarray       Ljava/lang/Object;
        //    94: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload           13
        //   106: lload_2        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: ifle            152
        //   112: ifnull          150
        //   115: ifne            165
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: aload           13
        //   152: ifnull          184
        //   155: ifne            166
        //   158: goto            165
        //   161: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: return         
        //   166: aload_0        
        //   167: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   170: iconst_0       
        //   171: anewarray       Ljava/lang/Object;
        //   174: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   177: iconst_0       
        //   178: anewarray       Ljava/lang/Object;
        //   181: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:([Ljava/lang/Object;)I
        //   184: istore          14
        //   186: aload_0        
        //   187: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   204: dstore          15
        //   206: aload_0        
        //   207: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   210: iconst_0       
        //   211: anewarray       Ljava/lang/Object;
        //   214: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   224: dstore          17
        //   226: dload           15
        //   228: dload           17
        //   230: dsub           
        //   231: invokestatic    java/lang/Math.abs:(D)D
        //   234: dstore          19
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   254: dstore          21
        //   256: aload_0        
        //   257: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   260: iconst_0       
        //   261: anewarray       Ljava/lang/Object;
        //   264: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   267: iconst_0       
        //   268: anewarray       Ljava/lang/Object;
        //   271: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   274: dstore          23
        //   276: dload           21
        //   278: dload           23
        //   280: dsub           
        //   281: invokestatic    java/lang/Math.abs:(D)D
        //   284: dstore          25
        //   286: aload_0        
        //   287: iconst_2       
        //   288: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   291: dup            
        //   292: iconst_0       
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: dup            
        //   298: iconst_1       
        //   299: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   302: aastore        
        //   303: lload           9
        //   305: iconst_2       
        //   306: anewarray       Ljava/lang/Object;
        //   309: dup_x2         
        //   310: dup_x2         
        //   311: pop            
        //   312: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   315: iconst_1       
        //   316: swap           
        //   317: aastore        
        //   318: dup_x1         
        //   319: swap           
        //   320: iconst_0       
        //   321: swap           
        //   322: aastore        
        //   323: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_H:([Ljava/lang/Object;)Z
        //   326: istore          27
        //   328: iload           14
        //   330: iconst_5       
        //   331: lload_2        
        //   332: lconst_0       
        //   333: lcmp           
        //   334: ifle            382
        //   337: aload           13
        //   339: ifnull          382
        //   342: if_icmple       483
        //   345: goto            352
        //   348: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   351: athrow         
        //   352: iload           14
        //   354: aload           13
        //   356: lload_2        
        //   357: lconst_0       
        //   358: lcmp           
        //   359: iflt            400
        //   362: ifnull          398
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: sipush          400
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: if_icmpge       483
        //   385: dload           19
        //   387: ldc2_w          1.0E-10
        //   390: dcmpg          
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: aload           13
        //   400: lload_2        
        //   401: lconst_0       
        //   402: lcmp           
        //   403: iflt            434
        //   406: ifnull          432
        //   409: ifge            483
        //   412: goto            419
        //   415: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   418: athrow         
        //   419: dload           25
        //   421: ldc2_w          1.0E-10
        //   424: dcmpg          
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: aload           13
        //   434: lload_2        
        //   435: lconst_0       
        //   436: lcmp           
        //   437: iflt            466
        //   440: ifnull          464
        //   443: ifge            483
        //   446: goto            453
        //   449: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: dload           15
        //   455: dconst_1       
        //   456: dcmpl          
        //   457: goto            464
        //   460: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: aload           13
        //   466: ifnull          480
        //   469: ifle            483
        //   472: goto            479
        //   475: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   478: athrow         
        //   479: iconst_1       
        //   480: goto            484
        //   483: iconst_0       
        //   484: istore          28
        //   486: iload           28
        //   488: aload           13
        //   490: lload_2        
        //   491: lconst_0       
        //   492: lcmp           
        //   493: iflt            513
        //   496: ifnull          511
        //   499: ifeq            688
        //   502: goto            509
        //   505: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   508: athrow         
        //   509: iload           27
        //   511: aload           13
        //   513: ifnull          575
        //   516: ifne            688
        //   519: goto            526
        //   522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   525: athrow         
        //   526: aload_0        
        //   527: aload           13
        //   529: lload_2        
        //   530: lconst_0       
        //   531: lcmp           
        //   532: ifle            654
        //   535: ifnull          579
        //   538: goto            545
        //   541: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   544: athrow         
        //   545: lload           11
        //   547: iconst_1       
        //   548: anewarray       Ljava/lang/Object;
        //   551: dup_x2         
        //   552: dup_x2         
        //   553: pop            
        //   554: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   557: iconst_0       
        //   558: swap           
        //   559: aastore        
        //   560: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_p:([Ljava/lang/Object;)D
        //   563: aload_0        
        //   564: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_A:D
        //   567: dcmpl          
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: ifle            703
        //   578: aload_0        
        //   579: new             Ljava/lang/StringBuilder;
        //   582: dup            
        //   583: invokespecial   java/lang/StringBuilder.<init>:()V
        //   586: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.b:[Ljava/lang/String;
        //   589: iconst_2       
        //   590: aaload         
        //   591: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   594: iload           14
        //   596: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   599: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.b:[Ljava/lang/String;
        //   602: iconst_1       
        //   603: aaload         
        //   604: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   607: dload           15
        //   609: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   612: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.b:[Ljava/lang/String;
        //   615: iconst_4       
        //   616: aaload         
        //   617: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   620: dload           21
        //   622: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   625: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.b:[Ljava/lang/String;
        //   628: iconst_3       
        //   629: aaload         
        //   630: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   633: dload           19
        //   635: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   638: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.b:[Ljava/lang/String;
        //   641: iconst_0       
        //   642: aaload         
        //   643: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   646: dload           25
        //   648: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   651: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   654: lload           5
        //   656: iconst_2       
        //   657: anewarray       Ljava/lang/Object;
        //   660: dup_x2         
        //   661: dup_x2         
        //   662: pop            
        //   663: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   666: iconst_1       
        //   667: swap           
        //   668: aastore        
        //   669: dup_x1         
        //   670: swap           
        //   671: iconst_0       
        //   672: swap           
        //   673: aastore        
        //   674: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_s:([Ljava/lang/Object;)V
        //   677: lload_2        
        //   678: lconst_0       
        //   679: lcmp           
        //   680: ifle            696
        //   683: aload           13
        //   685: ifnonnull       703
        //   688: aload_0        
        //   689: iconst_0       
        //   690: anewarray       Ljava/lang/Object;
        //   693: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.Vulcan_f:([Ljava/lang/Object;)V
        //   696: goto            703
        //   699: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   702: athrow         
        //   703: return         
        //    StackMapTable: 00 35 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 49 07 00 18 43 01 50 07 00 18 03 54 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 18 03 00 51 01 FF 00 A3 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 00 01 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 FF 00 03 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 00 02 01 01 4B 07 00 18 43 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 00 02 01 07 00 3C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 00 02 01 07 00 3C 4E 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 4A 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 01 03 03 03 03 03 03 01 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     97     100    104    Ljava/lang/RuntimeException;
        //  104    118    121    125    Ljava/lang/RuntimeException;
        //  115    143    146    150    Ljava/lang/RuntimeException;
        //  150    158    161    165    Ljava/lang/RuntimeException;
        //  328    345    348    352    Ljava/lang/RuntimeException;
        //  342    365    368    372    Ljava/lang/RuntimeException;
        //  352    375    378    382    Ljava/lang/RuntimeException;
        //  382    391    394    398    Ljava/lang/RuntimeException;
        //  398    412    415    419    Ljava/lang/RuntimeException;
        //  409    425    428    432    Ljava/lang/RuntimeException;
        //  432    446    449    453    Ljava/lang/RuntimeException;
        //  443    457    460    464    Ljava/lang/RuntimeException;
        //  464    472    475    479    Ljava/lang/RuntimeException;
        //  486    502    505    509    Ljava/lang/RuntimeException;
        //  511    519    522    526    Ljava/lang/RuntimeException;
        //  516    538    541    545    Ljava/lang/RuntimeException;
        //  526    568    571    575    Ljava/lang/RuntimeException;
        //  579    696    699    703    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0352:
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
        final String[] b2 = new String[5];
        int n = 0;
        String s;
        int n2 = (s = "%\u0010}h?X|8\t%\u0015{g.U}_L\u0006q\u0018}`)\t").length();
        int n3 = 8;
        int n4 = -1;
    Label_0022:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 27));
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
                                    case 0 -> 30;
                                    case 1 -> 106;
                                    case 2 -> 5;
                                    case 3 -> 16;
                                    case 4 -> 65;
                                    case 5 -> 47;
                                    default -> 62;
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
                            n2 = (s = "N{\u0016\u0003T3\u00164'\bN~\u0010\fE>\u0017S").length();
                            n3 = 9;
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
                    n5 = (n6 = (n7 = (n8 = 112)));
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
