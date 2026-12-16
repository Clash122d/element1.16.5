// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jump;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jump", type = 'C', complexType = "Motion", description = "Invalid jump motion.", experimental = true)
public class JumpC extends AbstractCheck
{
    private static AbstractCheck[] Vulcan_a;
    private static final String[] b;
    
    public JumpC(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          78848167488982
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          73208193498323
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_I:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           9
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnull          112
        //    87: ifeq            2293
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iconst_0       
        //    99: anewarray       Ljava/lang/Object;
        //   102: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_i:([Ljava/lang/Object;)Z
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload           15
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            160
        //   120: ifnull          158
        //   123: ifne            2293
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_0        
        //   134: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:([Ljava/lang/Object;)Z
        //   151: goto            158
        //   154: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: aload           15
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            206
        //   166: ifnull          204
        //   169: ifne            221
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload_0        
        //   180: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   197: goto            204
        //   200: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   203: athrow         
        //   204: aload           15
        //   206: ifnull          244
        //   209: bipush          30
        //   211: if_icmpge       226
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: return         
        //   222: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: aload_0        
        //   227: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   230: iconst_0       
        //   231: anewarray       Ljava/lang/Object;
        //   234: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   237: iconst_0       
        //   238: anewarray       Ljava/lang/Object;
        //   241: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   244: istore          16
        //   246: aload_0        
        //   247: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   250: iconst_0       
        //   251: anewarray       Ljava/lang/Object;
        //   254: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   257: iconst_0       
        //   258: anewarray       Ljava/lang/Object;
        //   261: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   264: dstore          17
        //   266: iload           16
        //   268: bipush          6
        //   270: aload           15
        //   272: lload_2        
        //   273: lconst_0       
        //   274: lcmp           
        //   275: ifle            325
        //   278: ifnull          323
        //   281: if_icmpne       319
        //   284: goto            291
        //   287: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: dload           17
        //   293: ldc2_w          0.033
        //   296: dcmpg          
        //   297: aload           15
        //   299: ifnull          321
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: iflt            372
        //   312: goto            319
        //   315: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   318: athrow         
        //   319: iload           16
        //   321: bipush          7
        //   323: aload           15
        //   325: ifnull          389
        //   328: if_icmpne       373
        //   331: goto            338
        //   334: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: dload           17
        //   340: ldc2_w          0.033
        //   343: dcmpg          
        //   344: aload           15
        //   346: lload_2        
        //   347: lconst_0       
        //   348: lcmp           
        //   349: iflt            377
        //   352: ifnull          375
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: ifge            373
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: return         
        //   373: iload           16
        //   375: aload           15
        //   377: ifnull          394
        //   380: bipush          9
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: if_icmpge       2293
        //   392: iload           16
        //   394: ifle            2293
        //   397: aload_0        
        //   398: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   401: iconst_0       
        //   402: anewarray       Ljava/lang/Object;
        //   405: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   408: iconst_0       
        //   409: anewarray       Ljava/lang/Object;
        //   412: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   415: dstore          19
        //   417: aload_0        
        //   418: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   421: iconst_0       
        //   422: anewarray       Ljava/lang/Object;
        //   425: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   428: lload           5
        //   430: iconst_1       
        //   431: anewarray       Ljava/lang/Object;
        //   434: dup_x2         
        //   435: dup_x2         
        //   436: pop            
        //   437: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   440: iconst_0       
        //   441: swap           
        //   442: aastore        
        //   443: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Z
        //   446: istore          21
        //   448: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_A:Z
        //   451: lload_2        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: iflt            503
        //   457: aload           15
        //   459: ifnull          503
        //   462: ifeq            621
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: dload           19
        //   474: lload_2        
        //   475: lconst_0       
        //   476: lcmp           
        //   477: iflt            670
        //   480: ldc2_w          0.15
        //   483: aload           15
        //   485: ifnull          669
        //   488: goto            495
        //   491: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   494: athrow         
        //   495: dcmpg          
        //   496: goto            503
        //   499: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   502: athrow         
        //   503: lload_2        
        //   504: lconst_0       
        //   505: lcmp           
        //   506: ifle            514
        //   509: ifge            621
        //   512: iload           21
        //   514: ifeq            621
        //   517: goto            524
        //   520: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   523: athrow         
        //   524: getstatic       me/frep/vulcan/spigot/Vulcan__C.Vulcan_H:Ljava/util/List;
        //   527: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   532: astore          22
        //   534: aload           22
        //   536: invokeinterface java/util/Iterator.hasNext:()Z
        //   541: ifeq            621
        //   544: aload           22
        //   546: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   551: checkcast       Ljava/lang/Double;
        //   554: invokevirtual   java/lang/Double.doubleValue:()D
        //   557: dstore          23
        //   559: dload           17
        //   561: invokestatic    java/lang/Math.abs:(D)D
        //   564: dconst_0       
        //   565: aload           15
        //   567: ifnull          669
        //   570: dcmpl          
        //   571: aload           15
        //   573: ifnull          612
        //   576: goto            583
        //   579: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: ifle            616
        //   586: goto            593
        //   589: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: dload           17
        //   595: dload           23
        //   597: dsub           
        //   598: invokestatic    java/lang/Math.abs:(D)D
        //   601: ldc2_w          0.01
        //   604: dcmpg          
        //   605: goto            612
        //   608: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: ifge            616
        //   615: return         
        //   616: aload           15
        //   618: ifnonnull       534
        //   621: getstatic       me/frep/vulcan/spigot/Vulcan__C.Vulcan_p:Ljava/util/Map;
        //   624: iload           16
        //   626: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   629: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   634: checkcast       Ljava/lang/Double;
        //   637: invokevirtual   java/lang/Double.doubleValue:()D
        //   640: lload_2        
        //   641: lconst_0       
        //   642: lcmp           
        //   643: ifle            670
        //   646: aload_0        
        //   647: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   650: iconst_0       
        //   651: anewarray       Ljava/lang/Object;
        //   654: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   657: iconst_0       
        //   658: anewarray       Ljava/lang/Object;
        //   661: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   664: i2f            
        //   665: ldc             0.1
        //   667: fmul           
        //   668: f2d            
        //   669: dadd           
        //   670: dstore          22
        //   672: dload           17
        //   674: dload           22
        //   676: dsub           
        //   677: invokestatic    java/lang/Math.abs:(D)D
        //   680: dstore          24
        //   682: invokestatic    java/lang/System.currentTimeMillis:()J
        //   685: aload_0        
        //   686: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   689: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //   692: lsub           
        //   693: ldc2_w          30000
        //   696: lcmp           
        //   697: aload           15
        //   699: ifnull          905
        //   702: ifge            887
        //   705: goto            712
        //   708: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   711: athrow         
        //   712: aload_0        
        //   713: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   716: iconst_0       
        //   717: anewarray       Ljava/lang/Object;
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   723: iconst_0       
        //   724: anewarray       Ljava/lang/Object;
        //   727: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   730: aload_0        
        //   731: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   734: iconst_0       
        //   735: anewarray       Ljava/lang/Object;
        //   738: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   741: iconst_0       
        //   742: anewarray       Ljava/lang/Object;
        //   745: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:([Ljava/lang/Object;)D
        //   748: dsub           
        //   749: aload_0        
        //   750: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   753: iconst_0       
        //   754: anewarray       Ljava/lang/Object;
        //   757: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   760: iconst_0       
        //   761: anewarray       Ljava/lang/Object;
        //   764: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   767: aload_0        
        //   768: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   771: iconst_0       
        //   772: anewarray       Ljava/lang/Object;
        //   775: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   778: iconst_0       
        //   779: anewarray       Ljava/lang/Object;
        //   782: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:([Ljava/lang/Object;)D
        //   785: dsub           
        //   786: aload_0        
        //   787: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   790: iconst_0       
        //   791: anewarray       Ljava/lang/Object;
        //   794: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   797: iconst_0       
        //   798: anewarray       Ljava/lang/Object;
        //   801: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   804: aload_0        
        //   805: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   808: iconst_0       
        //   809: anewarray       Ljava/lang/Object;
        //   812: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   815: iconst_0       
        //   816: anewarray       Ljava/lang/Object;
        //   819: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)D
        //   822: dsub           
        //   823: iconst_3       
        //   824: anewarray       Ljava/lang/Object;
        //   827: dup_x2         
        //   828: dup_x2         
        //   829: pop            
        //   830: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   833: iconst_2       
        //   834: swap           
        //   835: aastore        
        //   836: dup_x2         
        //   837: dup_x2         
        //   838: pop            
        //   839: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   842: iconst_1       
        //   843: swap           
        //   844: aastore        
        //   845: dup_x2         
        //   846: dup_x2         
        //   847: pop            
        //   848: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   851: iconst_0       
        //   852: swap           
        //   853: aastore        
        //   854: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan__:([Ljava/lang/Object;)D
        //   857: dstore          26
        //   859: dload           26
        //   861: ldc2_w          4.0
        //   864: dcmpg          
        //   865: aload           15
        //   867: lload_2        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: iflt            907
        //   873: ifnull          905
        //   876: ifge            887
        //   879: goto            886
        //   882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: return         
        //   887: aload_0        
        //   888: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   891: iconst_0       
        //   892: anewarray       Ljava/lang/Object;
        //   895: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   898: iconst_0       
        //   899: anewarray       Ljava/lang/Object;
        //   902: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   905: aload           15
        //   907: ifnull          930
        //   910: bipush          80
        //   912: if_icmpge       933
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: iconst_1       
        //   923: goto            930
        //   926: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   929: athrow         
        //   930: goto            934
        //   933: iconst_0       
        //   934: istore          26
        //   936: aload_0        
        //   937: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   940: iconst_0       
        //   941: anewarray       Ljava/lang/Object;
        //   944: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   947: iconst_0       
        //   948: anewarray       Ljava/lang/Object;
        //   951: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tR:([Ljava/lang/Object;)I
        //   954: aload           15
        //   956: ifnull          979
        //   959: bipush          20
        //   961: if_icmpge       982
        //   964: goto            971
        //   967: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   970: athrow         
        //   971: iconst_1       
        //   972: goto            979
        //   975: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   978: athrow         
        //   979: goto            983
        //   982: iconst_0       
        //   983: istore          27
        //   985: aload_0        
        //   986: bipush          55
        //   988: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   991: dup            
        //   992: iconst_0       
        //   993: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   996: aastore        
        //   997: dup            
        //   998: iconst_1       
        //   999: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1002: aastore        
        //  1003: dup            
        //  1004: iconst_2       
        //  1005: getstatic       me/frep/vulcan/spigot/Vulcan_D.HOPPER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1008: aastore        
        //  1009: dup            
        //  1010: iconst_3       
        //  1011: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1014: aastore        
        //  1015: dup            
        //  1016: iconst_4       
        //  1017: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1020: aastore        
        //  1021: dup            
        //  1022: iconst_5       
        //  1023: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1026: aastore        
        //  1027: dup            
        //  1028: bipush          6
        //  1030: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1033: aastore        
        //  1034: dup            
        //  1035: bipush          7
        //  1037: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1040: aastore        
        //  1041: dup            
        //  1042: bipush          8
        //  1044: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1047: aastore        
        //  1048: dup            
        //  1049: bipush          9
        //  1051: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1054: aastore        
        //  1055: dup            
        //  1056: bipush          10
        //  1058: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1061: aastore        
        //  1062: dup            
        //  1063: bipush          11
        //  1065: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1068: aastore        
        //  1069: dup            
        //  1070: bipush          12
        //  1072: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1075: aastore        
        //  1076: dup            
        //  1077: bipush          13
        //  1079: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1082: aastore        
        //  1083: dup            
        //  1084: bipush          14
        //  1086: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1089: aastore        
        //  1090: dup            
        //  1091: bipush          15
        //  1093: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1096: aastore        
        //  1097: dup            
        //  1098: bipush          16
        //  1100: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1103: aastore        
        //  1104: dup            
        //  1105: bipush          17
        //  1107: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1110: aastore        
        //  1111: dup            
        //  1112: bipush          18
        //  1114: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1117: aastore        
        //  1118: dup            
        //  1119: bipush          19
        //  1121: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1124: aastore        
        //  1125: dup            
        //  1126: bipush          20
        //  1128: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1131: aastore        
        //  1132: dup            
        //  1133: bipush          21
        //  1135: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1138: aastore        
        //  1139: dup            
        //  1140: bipush          22
        //  1142: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1145: aastore        
        //  1146: dup            
        //  1147: bipush          23
        //  1149: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEA_PICKLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1152: aastore        
        //  1153: dup            
        //  1154: bipush          24
        //  1156: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1159: aastore        
        //  1160: dup            
        //  1161: bipush          25
        //  1163: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1166: aastore        
        //  1167: dup            
        //  1168: bipush          26
        //  1170: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1173: aastore        
        //  1174: dup            
        //  1175: bipush          27
        //  1177: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1180: aastore        
        //  1181: dup            
        //  1182: bipush          28
        //  1184: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1187: aastore        
        //  1188: dup            
        //  1189: bipush          29
        //  1191: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1194: aastore        
        //  1195: dup            
        //  1196: bipush          30
        //  1198: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1201: aastore        
        //  1202: dup            
        //  1203: bipush          31
        //  1205: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1208: aastore        
        //  1209: dup            
        //  1210: bipush          32
        //  1212: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1215: aastore        
        //  1216: dup            
        //  1217: bipush          33
        //  1219: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1222: aastore        
        //  1223: dup            
        //  1224: bipush          34
        //  1226: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1229: aastore        
        //  1230: dup            
        //  1231: bipush          35
        //  1233: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1236: aastore        
        //  1237: dup            
        //  1238: bipush          36
        //  1240: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1243: aastore        
        //  1244: dup            
        //  1245: bipush          37
        //  1247: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1250: aastore        
        //  1251: dup            
        //  1252: bipush          38
        //  1254: getstatic       me/frep/vulcan/spigot/Vulcan_D.KELP:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1257: aastore        
        //  1258: dup            
        //  1259: bipush          39
        //  1261: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1264: aastore        
        //  1265: dup            
        //  1266: bipush          40
        //  1268: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1271: aastore        
        //  1272: dup            
        //  1273: bipush          41
        //  1275: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1278: aastore        
        //  1279: dup            
        //  1280: bipush          42
        //  1282: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1285: aastore        
        //  1286: dup            
        //  1287: bipush          43
        //  1289: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1292: aastore        
        //  1293: dup            
        //  1294: bipush          44
        //  1296: getstatic       me/frep/vulcan/spigot/Vulcan_D.LENIENT_SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1299: aastore        
        //  1300: dup            
        //  1301: bipush          45
        //  1303: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTACK_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1306: aastore        
        //  1307: dup            
        //  1308: bipush          46
        //  1310: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEAGRASS:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1313: aastore        
        //  1314: dup            
        //  1315: bipush          47
        //  1317: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRIPSTONE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1320: aastore        
        //  1321: dup            
        //  1322: bipush          48
        //  1324: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1327: aastore        
        //  1328: dup            
        //  1329: bipush          49
        //  1331: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHEST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1334: aastore        
        //  1335: dup            
        //  1336: bipush          50
        //  1338: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1341: aastore        
        //  1342: dup            
        //  1343: bipush          51
        //  1345: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLITCHED_BLOCKS_ABOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1348: aastore        
        //  1349: dup            
        //  1350: bipush          52
        //  1352: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1355: aastore        
        //  1356: dup            
        //  1357: bipush          53
        //  1359: getstatic       me/frep/vulcan/spigot/Vulcan_D.SIGN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1362: aastore        
        //  1363: dup            
        //  1364: bipush          54
        //  1366: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEA_PICKLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1369: aastore        
        //  1370: lload           11
        //  1372: iconst_2       
        //  1373: anewarray       Ljava/lang/Object;
        //  1376: dup_x2         
        //  1377: dup_x2         
        //  1378: pop            
        //  1379: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1382: iconst_1       
        //  1383: swap           
        //  1384: aastore        
        //  1385: dup_x1         
        //  1386: swap           
        //  1387: iconst_0       
        //  1388: swap           
        //  1389: aastore        
        //  1390: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1393: aload           15
        //  1395: ifnull          1809
        //  1398: ifne            1808
        //  1401: goto            1408
        //  1404: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1407: athrow         
        //  1408: aload_0        
        //  1409: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1412: iconst_0       
        //  1413: anewarray       Ljava/lang/Object;
        //  1416: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1419: iconst_0       
        //  1420: anewarray       Ljava/lang/Object;
        //  1423: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //  1426: aload           15
        //  1428: ifnull          1809
        //  1431: goto            1438
        //  1434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1437: athrow         
        //  1438: ifne            1808
        //  1441: goto            1448
        //  1444: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1447: athrow         
        //  1448: aload_0        
        //  1449: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1452: iconst_0       
        //  1453: anewarray       Ljava/lang/Object;
        //  1456: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1459: iconst_0       
        //  1460: anewarray       Ljava/lang/Object;
        //  1463: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1466: aload           15
        //  1468: ifnull          1809
        //  1471: goto            1478
        //  1474: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1477: athrow         
        //  1478: ifne            1808
        //  1481: goto            1488
        //  1484: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1487: athrow         
        //  1488: aload_0        
        //  1489: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1492: iconst_0       
        //  1493: anewarray       Ljava/lang/Object;
        //  1496: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1499: iconst_0       
        //  1500: anewarray       Ljava/lang/Object;
        //  1503: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //  1506: aload           15
        //  1508: ifnull          1809
        //  1511: goto            1518
        //  1514: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1517: athrow         
        //  1518: ifne            1808
        //  1521: goto            1528
        //  1524: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1527: athrow         
        //  1528: aload_0        
        //  1529: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1532: iconst_0       
        //  1533: anewarray       Ljava/lang/Object;
        //  1536: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1539: iconst_0       
        //  1540: anewarray       Ljava/lang/Object;
        //  1543: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1546: aload           15
        //  1548: ifnull          1809
        //  1551: goto            1558
        //  1554: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1557: athrow         
        //  1558: ifne            1808
        //  1561: goto            1568
        //  1564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1567: athrow         
        //  1568: aload_0        
        //  1569: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1572: iconst_0       
        //  1573: anewarray       Ljava/lang/Object;
        //  1576: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1579: iconst_0       
        //  1580: anewarray       Ljava/lang/Object;
        //  1583: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //  1586: aload           15
        //  1588: ifnull          1809
        //  1591: goto            1598
        //  1594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1597: athrow         
        //  1598: ifne            1808
        //  1601: goto            1608
        //  1604: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1607: athrow         
        //  1608: aload_0        
        //  1609: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1612: iconst_0       
        //  1613: anewarray       Ljava/lang/Object;
        //  1616: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1619: iconst_0       
        //  1620: anewarray       Ljava/lang/Object;
        //  1623: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1626: aload           15
        //  1628: ifnull          1809
        //  1631: goto            1638
        //  1634: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1637: athrow         
        //  1638: ifne            1808
        //  1641: goto            1648
        //  1644: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1647: athrow         
        //  1648: aload_0        
        //  1649: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1652: iconst_0       
        //  1653: anewarray       Ljava/lang/Object;
        //  1656: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1659: iconst_0       
        //  1660: anewarray       Ljava/lang/Object;
        //  1663: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //  1666: aload           15
        //  1668: ifnull          1809
        //  1671: goto            1678
        //  1674: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1677: athrow         
        //  1678: ifne            1808
        //  1681: goto            1688
        //  1684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1687: athrow         
        //  1688: aload_0        
        //  1689: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1692: iconst_0       
        //  1693: anewarray       Ljava/lang/Object;
        //  1696: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1699: iconst_0       
        //  1700: anewarray       Ljava/lang/Object;
        //  1703: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1706: aload           15
        //  1708: ifnull          1809
        //  1711: goto            1718
        //  1714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1717: athrow         
        //  1718: ifne            1808
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: aload_0        
        //  1729: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1732: iconst_0       
        //  1733: anewarray       Ljava/lang/Object;
        //  1736: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1739: iconst_0       
        //  1740: anewarray       Ljava/lang/Object;
        //  1743: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //  1746: aload           15
        //  1748: ifnull          1809
        //  1751: goto            1758
        //  1754: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1757: athrow         
        //  1758: ifne            1808
        //  1761: goto            1768
        //  1764: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1767: athrow         
        //  1768: aload_0        
        //  1769: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1772: iconst_0       
        //  1773: anewarray       Ljava/lang/Object;
        //  1776: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1779: iconst_0       
        //  1780: anewarray       Ljava/lang/Object;
        //  1783: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yN:([Ljava/lang/Object;)Z
        //  1786: aload           15
        //  1788: ifnull          1809
        //  1791: goto            1798
        //  1794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1797: athrow         
        //  1798: ifeq            1812
        //  1801: goto            1808
        //  1804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1807: athrow         
        //  1808: iconst_1       
        //  1809: goto            1813
        //  1812: iconst_0       
        //  1813: istore          28
        //  1815: aload_0        
        //  1816: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1819: iconst_0       
        //  1820: anewarray       Ljava/lang/Object;
        //  1823: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1826: iconst_0       
        //  1827: anewarray       Ljava/lang/Object;
        //  1830: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_b:([Ljava/lang/Object;)Z
        //  1833: aload           15
        //  1835: lload_2        
        //  1836: lconst_0       
        //  1837: lcmp           
        //  1838: ifle            1897
        //  1841: ifnull          1895
        //  1844: ifne            1914
        //  1847: goto            1854
        //  1850: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1853: athrow         
        //  1854: aload_0        
        //  1855: iconst_1       
        //  1856: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1859: dup            
        //  1860: iconst_0       
        //  1861: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1864: aastore        
        //  1865: lload           11
        //  1867: iconst_2       
        //  1868: anewarray       Ljava/lang/Object;
        //  1871: dup_x2         
        //  1872: dup_x2         
        //  1873: pop            
        //  1874: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1877: iconst_1       
        //  1878: swap           
        //  1879: aastore        
        //  1880: dup_x1         
        //  1881: swap           
        //  1882: iconst_0       
        //  1883: swap           
        //  1884: aastore        
        //  1885: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1888: goto            1895
        //  1891: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1894: athrow         
        //  1895: aload           15
        //  1897: ifnull          1911
        //  1900: ifeq            1914
        //  1903: goto            1910
        //  1906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1909: athrow         
        //  1910: iconst_1       
        //  1911: goto            1915
        //  1914: iconst_0       
        //  1915: istore          29
        //  1917: dload           17
        //  1919: dconst_0       
        //  1920: dcmpl          
        //  1921: aload           15
        //  1923: lload_2        
        //  1924: lconst_0       
        //  1925: lcmp           
        //  1926: iflt            1957
        //  1929: ifnull          1955
        //  1932: ifne            1974
        //  1935: goto            1942
        //  1938: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1941: athrow         
        //  1942: dload           24
        //  1944: ldc2_w          1.0E-10
        //  1947: dcmpl          
        //  1948: goto            1955
        //  1951: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1954: athrow         
        //  1955: aload           15
        //  1957: ifnull          1971
        //  1960: ifle            1974
        //  1963: goto            1970
        //  1966: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1969: athrow         
        //  1970: iconst_1       
        //  1971: goto            1975
        //  1974: iconst_0       
        //  1975: istore          30
        //  1977: iload           30
        //  1979: aload           15
        //  1981: lload_2        
        //  1982: lconst_0       
        //  1983: lcmp           
        //  1984: iflt            2004
        //  1987: ifnull          2002
        //  1990: ifeq            2278
        //  1993: goto            2000
        //  1996: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1999: athrow         
        //  2000: iload           28
        //  2002: aload           15
        //  2004: lload_2        
        //  2005: lconst_0       
        //  2006: lcmp           
        //  2007: iflt            2027
        //  2010: ifnull          2025
        //  2013: ifne            2278
        //  2016: goto            2023
        //  2019: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2022: athrow         
        //  2023: iload           26
        //  2025: aload           15
        //  2027: lload_2        
        //  2028: lconst_0       
        //  2029: lcmp           
        //  2030: iflt            2050
        //  2033: ifnull          2048
        //  2036: ifne            2278
        //  2039: goto            2046
        //  2042: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2045: athrow         
        //  2046: iload           27
        //  2048: aload           15
        //  2050: lload_2        
        //  2051: lconst_0       
        //  2052: lcmp           
        //  2053: ifle            2079
        //  2056: ifnull          2071
        //  2059: ifne            2278
        //  2062: goto            2069
        //  2065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2068: athrow         
        //  2069: iload           29
        //  2071: lload_2        
        //  2072: lconst_0       
        //  2073: lcmp           
        //  2074: iflt            2141
        //  2077: aload           15
        //  2079: ifnull          2141
        //  2082: ifne            2278
        //  2085: goto            2092
        //  2088: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2091: athrow         
        //  2092: aload_0        
        //  2093: aload           15
        //  2095: lload_2        
        //  2096: lconst_0       
        //  2097: lcmp           
        //  2098: iflt            2264
        //  2101: ifnull          2195
        //  2104: goto            2111
        //  2107: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2110: athrow         
        //  2111: lload           13
        //  2113: iconst_1       
        //  2114: anewarray       Ljava/lang/Object;
        //  2117: dup_x2         
        //  2118: dup_x2         
        //  2119: pop            
        //  2120: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2123: iconst_0       
        //  2124: swap           
        //  2125: aastore        
        //  2126: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_p:([Ljava/lang/Object;)D
        //  2129: aload_0        
        //  2130: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_A:D
        //  2133: dcmpl          
        //  2134: goto            2141
        //  2137: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2140: athrow         
        //  2141: lload_2        
        //  2142: lconst_0       
        //  2143: lcmp           
        //  2144: ifle            2156
        //  2147: ifgt            2194
        //  2150: dload           24
        //  2152: ldc2_w          0.5
        //  2155: dcmpl          
        //  2156: aload           15
        //  2158: ifnull          2191
        //  2161: goto            2168
        //  2164: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2167: athrow         
        //  2168: ifle            2293
        //  2171: goto            2178
        //  2174: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2177: athrow         
        //  2178: dload           24
        //  2180: ldc2_w          10.0
        //  2183: dcmpg          
        //  2184: goto            2191
        //  2187: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2190: athrow         
        //  2191: ifge            2293
        //  2194: aload_0        
        //  2195: new             Ljava/lang/StringBuilder;
        //  2198: dup            
        //  2199: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2202: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.b:[Ljava/lang/String;
        //  2205: iconst_1       
        //  2206: aaload         
        //  2207: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2210: dload           17
        //  2212: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2215: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.b:[Ljava/lang/String;
        //  2218: iconst_2       
        //  2219: aaload         
        //  2220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2223: iload           16
        //  2225: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2228: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.b:[Ljava/lang/String;
        //  2231: iconst_0       
        //  2232: aaload         
        //  2233: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2236: dload           24
        //  2238: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2241: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2244: lload           7
        //  2246: iconst_2       
        //  2247: anewarray       Ljava/lang/Object;
        //  2250: dup_x2         
        //  2251: dup_x2         
        //  2252: pop            
        //  2253: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2256: iconst_1       
        //  2257: swap           
        //  2258: aastore        
        //  2259: dup_x1         
        //  2260: swap           
        //  2261: iconst_0       
        //  2262: swap           
        //  2263: aastore        
        //  2264: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_s:([Ljava/lang/Object;)V
        //  2267: lload_2        
        //  2268: lconst_0       
        //  2269: lcmp           
        //  2270: iflt            2286
        //  2273: aload           15
        //  2275: ifnonnull       2293
        //  2278: aload_0        
        //  2279: iconst_0       
        //  2280: anewarray       Ljava/lang/Object;
        //  2283: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_f:([Ljava/lang/Object;)V
        //  2286: goto            2293
        //  2289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2292: athrow         
        //  2293: return         
        //    StackMapTable: 00 B4 FF 00 5D 00 0A 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 00 01 07 00 1C 03 4A 07 00 1C 43 01 50 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0A 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 00 02 01 07 00 3F 4E 07 00 1C 03 54 07 00 1C 43 01 FF 00 01 00 0A 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 00 02 01 07 00 3F 4A 07 00 1C 03 40 07 00 1C 03 51 01 FF 00 2A 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 00 01 07 00 1C 03 4D 07 00 1C 43 01 45 07 00 1C 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 00 02 01 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 00 03 01 01 07 00 3F 48 07 00 1C 03 53 07 00 1C 43 01 45 07 00 1C 03 00 41 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 00 02 01 07 00 3F 47 07 00 1C FF 00 03 00 0C 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 00 02 01 01 44 01 FF 00 49 00 0E 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 00 01 07 00 1C 03 52 07 00 1C FF 00 03 00 0E 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 00 02 03 03 43 07 00 1C 43 01 4A 01 45 07 00 1C 03 FC 00 09 07 00 82 FF 00 2C 00 10 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 07 00 82 03 00 01 07 00 1C 43 01 45 07 00 1C 03 4E 07 00 1C 43 01 03 F9 00 04 FF 00 2F 00 0E 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 00 02 03 03 40 03 FF 00 25 00 10 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 00 01 07 00 1C 03 FF 00 A9 00 11 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 03 00 01 07 00 1C 03 FA 00 00 51 01 FF 00 01 00 10 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 00 02 01 07 00 3F 4A 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 20 00 11 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 00 01 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 01 A4 00 12 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 00 01 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 59 07 00 1C 43 01 45 07 00 1C 03 40 01 02 40 01 FF 00 24 00 13 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 00 01 07 00 1C 03 64 07 00 1C 43 01 FF 00 01 00 13 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 00 02 01 07 00 3F 48 07 00 1C 03 40 01 02 40 01 FF 00 16 00 14 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 00 01 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 14 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 00 02 01 07 00 3F 48 07 00 1C 03 40 01 02 40 01 FF 00 14 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 01 07 00 1C 03 41 01 FF 00 01 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3F 4E 07 00 1C 03 41 01 FF 00 01 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3F 4E 07 00 1C 03 41 01 FF 00 01 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3F 4E 07 00 1C 03 41 01 FF 00 07 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3F 48 07 00 1C 03 4E 07 00 1C 43 07 00 02 59 07 00 1C 43 01 4E 01 47 07 00 1C 43 01 45 07 00 1C 03 48 07 00 1C 43 01 02 40 07 00 02 FF 00 44 00 15 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 01 03 03 01 03 03 01 01 01 01 01 00 02 07 00 02 07 00 3E 0D 07 42 07 00 1C FF 00 03 00 0A 07 00 02 07 00 3E 04 07 00 24 04 04 04 04 04 07 00 3F 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     105    108    112    Ljava/lang/RuntimeException;
        //  112    126    129    133    Ljava/lang/RuntimeException;
        //  123    151    154    158    Ljava/lang/RuntimeException;
        //  158    172    175    179    Ljava/lang/RuntimeException;
        //  169    197    200    204    Ljava/lang/RuntimeException;
        //  204    214    217    221    Ljava/lang/RuntimeException;
        //  209    222    222    226    Ljava/lang/RuntimeException;
        //  266    284    287    291    Ljava/lang/RuntimeException;
        //  281    302    305    309    Ljava/lang/RuntimeException;
        //  291    312    315    319    Ljava/lang/RuntimeException;
        //  323    331    334    338    Ljava/lang/RuntimeException;
        //  328    355    358    362    Ljava/lang/RuntimeException;
        //  338    365    368    372    Ljava/lang/RuntimeException;
        //  375    382    385    389    Ljava/lang/RuntimeException;
        //  448    465    468    472    Ljava/lang/RuntimeException;
        //  462    488    491    495    Ljava/lang/RuntimeException;
        //  472    496    499    503    Ljava/lang/RuntimeException;
        //  503    517    520    524    Ljava/lang/RuntimeException;
        //  559    576    579    583    Ljava/lang/RuntimeException;
        //  570    586    589    593    Ljava/lang/RuntimeException;
        //  583    605    608    612    Ljava/lang/RuntimeException;
        //  682    705    708    712    Ljava/lang/RuntimeException;
        //  859    879    882    886    Ljava/lang/RuntimeException;
        //  905    915    918    922    Ljava/lang/RuntimeException;
        //  910    923    926    930    Ljava/lang/RuntimeException;
        //  936    964    967    971    Ljava/lang/RuntimeException;
        //  959    972    975    979    Ljava/lang/RuntimeException;
        //  985    1401   1404   1408   Ljava/lang/RuntimeException;
        //  1398   1431   1434   1438   Ljava/lang/RuntimeException;
        //  1408   1441   1444   1448   Ljava/lang/RuntimeException;
        //  1438   1471   1474   1478   Ljava/lang/RuntimeException;
        //  1448   1481   1484   1488   Ljava/lang/RuntimeException;
        //  1478   1511   1514   1518   Ljava/lang/RuntimeException;
        //  1488   1521   1524   1528   Ljava/lang/RuntimeException;
        //  1518   1551   1554   1558   Ljava/lang/RuntimeException;
        //  1528   1561   1564   1568   Ljava/lang/RuntimeException;
        //  1558   1591   1594   1598   Ljava/lang/RuntimeException;
        //  1568   1601   1604   1608   Ljava/lang/RuntimeException;
        //  1598   1631   1634   1638   Ljava/lang/RuntimeException;
        //  1608   1641   1644   1648   Ljava/lang/RuntimeException;
        //  1638   1671   1674   1678   Ljava/lang/RuntimeException;
        //  1648   1681   1684   1688   Ljava/lang/RuntimeException;
        //  1678   1711   1714   1718   Ljava/lang/RuntimeException;
        //  1688   1721   1724   1728   Ljava/lang/RuntimeException;
        //  1718   1751   1754   1758   Ljava/lang/RuntimeException;
        //  1728   1761   1764   1768   Ljava/lang/RuntimeException;
        //  1758   1791   1794   1798   Ljava/lang/RuntimeException;
        //  1768   1801   1804   1808   Ljava/lang/RuntimeException;
        //  1815   1847   1850   1854   Ljava/lang/RuntimeException;
        //  1844   1888   1891   1895   Ljava/lang/RuntimeException;
        //  1895   1903   1906   1910   Ljava/lang/RuntimeException;
        //  1917   1935   1938   1942   Ljava/lang/RuntimeException;
        //  1932   1948   1951   1955   Ljava/lang/RuntimeException;
        //  1955   1963   1966   1970   Ljava/lang/RuntimeException;
        //  1977   1993   1996   2000   Ljava/lang/RuntimeException;
        //  2002   2016   2019   2023   Ljava/lang/RuntimeException;
        //  2025   2039   2042   2046   Ljava/lang/RuntimeException;
        //  2048   2062   2065   2069   Ljava/lang/RuntimeException;
        //  2071   2085   2088   2092   Ljava/lang/RuntimeException;
        //  2082   2104   2107   2111   Ljava/lang/RuntimeException;
        //  2092   2134   2137   2141   Ljava/lang/RuntimeException;
        //  2141   2161   2164   2168   Ljava/lang/RuntimeException;
        //  2150   2171   2174   2178   Ljava/lang/RuntimeException;
        //  2168   2184   2187   2191   Ljava/lang/RuntimeException;
        //  2195   2286   2289   2293   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0291:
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
    
    public static void Vulcan_n(final AbstractCheck[] vulcan_a) {
        JumpC.Vulcan_a = vulcan_a;
    }
    
    public static AbstractCheck[] Vulcan_I() {
        return JumpC.Vulcan_a;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[3];
        int n = 0;
        final AbstractCheck[] array = new AbstractCheck[3];
        final String s;
        final int length = (s = "9\fb\u0017 \u0016<|\u0006h\u0014{\u0007}\rg\u0005'*s\u00079\u001cb\u0012-\u0000s").length();
        int char1 = 12;
        int index = -1;
        Vulcan_n(array);
        Label_0030: {
            break Label_0030;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 87);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0200: {
                        if (length2 > 1) {
                            break Label_0200;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 78;
                                case 1 -> 63;
                                case 2 -> 92;
                                case 3 -> 38;
                                case 4 -> 17;
                                case 5 -> 36;
                                default -> 25;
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
