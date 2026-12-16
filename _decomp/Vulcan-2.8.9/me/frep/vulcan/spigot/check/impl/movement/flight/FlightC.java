// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.flight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Flight", type = 'C', complexType = "Ascension", description = "Invalid Y-Axis movement.")
public class FlightC extends AbstractCheck
{
    private static final String[] b;
    
    public FlightC(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_I:()[Ljava/lang/String;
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
        //    75: ifnull          103
        //    78: ifeq            2026
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            141
        //   111: ifnull          139
        //   114: ifne            2026
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_n:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           13
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            165
        //   147: ifnull          163
        //   150: ifne            2026
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qW:Z
        //   163: aload           13
        //   165: ifnull          323
        //   168: ifeq            305
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   196: aload           13
        //   198: ifnull          323
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: ifeq            305
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   236: aload           13
        //   238: ifnull          323
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: ifeq            305
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   276: aload           13
        //   278: lload_3        
        //   279: lconst_0       
        //   280: lcmp           
        //   281: ifle            325
        //   284: ifnull          323
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: ifeq            305
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: return         
        //   305: aload_0        
        //   306: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   309: iconst_0       
        //   310: anewarray       Ljava/lang/Object;
        //   313: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   316: iconst_0       
        //   317: anewarray       Ljava/lang/Object;
        //   320: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_td:([Ljava/lang/Object;)I
        //   323: aload           13
        //   325: ifnull          364
        //   328: sipush          200
        //   331: if_icmpge       346
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: return         
        //   342: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: aload_0        
        //   347: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   357: iconst_0       
        //   358: anewarray       Ljava/lang/Object;
        //   361: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_He:([Ljava/lang/Object;)I
        //   364: istore          14
        //   366: aload_0        
        //   367: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   370: iconst_0       
        //   371: anewarray       Ljava/lang/Object;
        //   374: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   377: iconst_0       
        //   378: anewarray       Ljava/lang/Object;
        //   381: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   384: dstore          15
        //   386: bipush          7
        //   388: istore          17
        //   390: aload_0        
        //   391: iconst_2       
        //   392: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   395: dup            
        //   396: iconst_0       
        //   397: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   400: aastore        
        //   401: dup            
        //   402: iconst_1       
        //   403: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   406: aastore        
        //   407: lload           9
        //   409: iconst_2       
        //   410: anewarray       Ljava/lang/Object;
        //   413: dup_x2         
        //   414: dup_x2         
        //   415: pop            
        //   416: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   419: iconst_1       
        //   420: swap           
        //   421: aastore        
        //   422: dup_x1         
        //   423: swap           
        //   424: iconst_0       
        //   425: swap           
        //   426: aastore        
        //   427: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_H:([Ljava/lang/Object;)Z
        //   430: aload           13
        //   432: lload_3        
        //   433: lconst_0       
        //   434: lcmp           
        //   435: ifle            469
        //   438: ifnull          467
        //   441: ifeq            454
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: iinc            17, 15
        //   454: dload           15
        //   456: invokestatic    java/lang/Math.abs:(D)D
        //   459: ldc2_w          0.08307781780646728
        //   462: dsub           
        //   463: ldc2_w          0.001
        //   466: dcmpg          
        //   467: aload           13
        //   469: lload_3        
        //   470: lconst_0       
        //   471: lcmp           
        //   472: ifle            493
        //   475: ifnull          491
        //   478: ifge            489
        //   481: goto            488
        //   484: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   487: athrow         
        //   488: return         
        //   489: iload           14
        //   491: aload           13
        //   493: lload_3        
        //   494: lconst_0       
        //   495: lcmp           
        //   496: ifle            527
        //   499: ifnull          525
        //   502: iload           17
        //   504: if_icmple       544
        //   507: goto            514
        //   510: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   513: athrow         
        //   514: dload           15
        //   516: dconst_0       
        //   517: dcmpl          
        //   518: goto            525
        //   521: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   524: athrow         
        //   525: aload           13
        //   527: ifnull          541
        //   530: ifle            544
        //   533: goto            540
        //   536: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   539: athrow         
        //   540: iconst_1       
        //   541: goto            545
        //   544: iconst_0       
        //   545: istore          18
        //   547: aload_0        
        //   548: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   551: iconst_0       
        //   552: anewarray       Ljava/lang/Object;
        //   555: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   558: iconst_0       
        //   559: anewarray       Ljava/lang/Object;
        //   562: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   565: aload           13
        //   567: ifnull          590
        //   570: bipush          30
        //   572: if_icmpge       593
        //   575: goto            582
        //   578: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   581: athrow         
        //   582: iconst_1       
        //   583: goto            590
        //   586: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   589: athrow         
        //   590: goto            594
        //   593: iconst_0       
        //   594: istore          19
        //   596: aload_0        
        //   597: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   600: iconst_0       
        //   601: anewarray       Ljava/lang/Object;
        //   604: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   607: iconst_0       
        //   608: anewarray       Ljava/lang/Object;
        //   611: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   614: aload           13
        //   616: ifnull          639
        //   619: bipush          100
        //   621: if_icmpge       642
        //   624: goto            631
        //   627: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   630: athrow         
        //   631: iconst_1       
        //   632: goto            639
        //   635: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   638: athrow         
        //   639: goto            643
        //   642: iconst_0       
        //   643: istore          20
        //   645: aload_0        
        //   646: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   649: iconst_0       
        //   650: anewarray       Ljava/lang/Object;
        //   653: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   656: iconst_0       
        //   657: anewarray       Ljava/lang/Object;
        //   660: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   663: aload           13
        //   665: ifnull          730
        //   668: bipush          80
        //   670: if_icmplt       722
        //   673: goto            680
        //   676: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   679: athrow         
        //   680: aload_0        
        //   681: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   684: iconst_0       
        //   685: anewarray       Ljava/lang/Object;
        //   688: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   691: iconst_0       
        //   692: anewarray       Ljava/lang/Object;
        //   695: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_s:([Ljava/lang/Object;)I
        //   698: aload           13
        //   700: ifnull          730
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: bipush          80
        //   712: if_icmpge       733
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: iconst_1       
        //   723: goto            730
        //   726: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   729: athrow         
        //   730: goto            734
        //   733: iconst_0       
        //   734: istore          21
        //   736: aload_0        
        //   737: bipush          23
        //   739: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   742: dup            
        //   743: iconst_0       
        //   744: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   747: aastore        
        //   748: dup            
        //   749: iconst_1       
        //   750: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   753: aastore        
        //   754: dup            
        //   755: iconst_2       
        //   756: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   759: aastore        
        //   760: dup            
        //   761: iconst_3       
        //   762: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   765: aastore        
        //   766: dup            
        //   767: iconst_4       
        //   768: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   771: aastore        
        //   772: dup            
        //   773: iconst_5       
        //   774: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   777: aastore        
        //   778: dup            
        //   779: bipush          6
        //   781: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   784: aastore        
        //   785: dup            
        //   786: bipush          7
        //   788: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   791: aastore        
        //   792: dup            
        //   793: bipush          8
        //   795: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   798: aastore        
        //   799: dup            
        //   800: bipush          9
        //   802: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   805: aastore        
        //   806: dup            
        //   807: bipush          10
        //   809: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   812: aastore        
        //   813: dup            
        //   814: bipush          11
        //   816: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   819: aastore        
        //   820: dup            
        //   821: bipush          12
        //   823: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   826: aastore        
        //   827: dup            
        //   828: bipush          13
        //   830: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   833: aastore        
        //   834: dup            
        //   835: bipush          14
        //   837: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   840: aastore        
        //   841: dup            
        //   842: bipush          15
        //   844: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   847: aastore        
        //   848: dup            
        //   849: bipush          16
        //   851: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND_MODERN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   854: aastore        
        //   855: dup            
        //   856: bipush          17
        //   858: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   861: aastore        
        //   862: dup            
        //   863: bipush          18
        //   865: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   868: aastore        
        //   869: dup            
        //   870: bipush          19
        //   872: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   875: aastore        
        //   876: dup            
        //   877: bipush          20
        //   879: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   882: aastore        
        //   883: dup            
        //   884: bipush          21
        //   886: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   889: aastore        
        //   890: dup            
        //   891: bipush          22
        //   893: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   896: aastore        
        //   897: lload           9
        //   899: iconst_2       
        //   900: anewarray       Ljava/lang/Object;
        //   903: dup_x2         
        //   904: dup_x2         
        //   905: pop            
        //   906: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   909: iconst_1       
        //   910: swap           
        //   911: aastore        
        //   912: dup_x1         
        //   913: swap           
        //   914: iconst_0       
        //   915: swap           
        //   916: aastore        
        //   917: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_H:([Ljava/lang/Object;)Z
        //   920: aload           13
        //   922: ifnull          1616
        //   925: ifne            1615
        //   928: goto            935
        //   931: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   934: athrow         
        //   935: aload_0        
        //   936: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   939: iconst_0       
        //   940: anewarray       Ljava/lang/Object;
        //   943: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   946: iconst_0       
        //   947: anewarray       Ljava/lang/Object;
        //   950: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   953: aload           13
        //   955: ifnull          1616
        //   958: goto            965
        //   961: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   964: athrow         
        //   965: ifne            1615
        //   968: goto            975
        //   971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: aload_0        
        //   976: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   979: iconst_0       
        //   980: anewarray       Ljava/lang/Object;
        //   983: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   986: iconst_0       
        //   987: anewarray       Ljava/lang/Object;
        //   990: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   993: aload           13
        //   995: ifnull          1616
        //   998: goto            1005
        //  1001: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1004: athrow         
        //  1005: ifne            1615
        //  1008: goto            1015
        //  1011: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1014: athrow         
        //  1015: aload_0        
        //  1016: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1019: iconst_0       
        //  1020: anewarray       Ljava/lang/Object;
        //  1023: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1026: iconst_0       
        //  1027: anewarray       Ljava/lang/Object;
        //  1030: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //  1033: aload           13
        //  1035: ifnull          1616
        //  1038: goto            1045
        //  1041: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1044: athrow         
        //  1045: ifne            1615
        //  1048: goto            1055
        //  1051: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1054: athrow         
        //  1055: aload_0        
        //  1056: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1059: iconst_0       
        //  1060: anewarray       Ljava/lang/Object;
        //  1063: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1066: iconst_0       
        //  1067: anewarray       Ljava/lang/Object;
        //  1070: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //  1073: aload           13
        //  1075: ifnull          1616
        //  1078: goto            1085
        //  1081: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1084: athrow         
        //  1085: ifne            1615
        //  1088: goto            1095
        //  1091: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1094: athrow         
        //  1095: aload_0        
        //  1096: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1099: iconst_0       
        //  1100: anewarray       Ljava/lang/Object;
        //  1103: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1106: iconst_0       
        //  1107: anewarray       Ljava/lang/Object;
        //  1110: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //  1113: aload           13
        //  1115: ifnull          1616
        //  1118: goto            1125
        //  1121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1124: athrow         
        //  1125: ifne            1615
        //  1128: goto            1135
        //  1131: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1134: athrow         
        //  1135: aload_0        
        //  1136: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1139: iconst_0       
        //  1140: anewarray       Ljava/lang/Object;
        //  1143: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1146: iconst_0       
        //  1147: anewarray       Ljava/lang/Object;
        //  1150: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yi:([Ljava/lang/Object;)Z
        //  1153: aload           13
        //  1155: ifnull          1616
        //  1158: goto            1165
        //  1161: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1164: athrow         
        //  1165: ifne            1615
        //  1168: goto            1175
        //  1171: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1174: athrow         
        //  1175: aload_0        
        //  1176: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1179: iconst_0       
        //  1180: anewarray       Ljava/lang/Object;
        //  1183: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1186: iconst_0       
        //  1187: anewarray       Ljava/lang/Object;
        //  1190: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1193: aload           13
        //  1195: ifnull          1616
        //  1198: goto            1205
        //  1201: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1204: athrow         
        //  1205: ifne            1615
        //  1208: goto            1215
        //  1211: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1214: athrow         
        //  1215: aload_0        
        //  1216: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1219: iconst_0       
        //  1220: anewarray       Ljava/lang/Object;
        //  1223: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1226: iconst_0       
        //  1227: anewarray       Ljava/lang/Object;
        //  1230: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //  1233: aload           13
        //  1235: ifnull          1616
        //  1238: goto            1245
        //  1241: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1244: athrow         
        //  1245: ifne            1615
        //  1248: goto            1255
        //  1251: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1254: athrow         
        //  1255: aload_0        
        //  1256: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1259: iconst_0       
        //  1260: anewarray       Ljava/lang/Object;
        //  1263: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1266: iconst_0       
        //  1267: anewarray       Ljava/lang/Object;
        //  1270: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1273: aload           13
        //  1275: ifnull          1616
        //  1278: goto            1285
        //  1281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1284: athrow         
        //  1285: ifne            1615
        //  1288: goto            1295
        //  1291: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1294: athrow         
        //  1295: aload_0        
        //  1296: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1299: iconst_0       
        //  1300: anewarray       Ljava/lang/Object;
        //  1303: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1306: iconst_0       
        //  1307: anewarray       Ljava/lang/Object;
        //  1310: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)Z
        //  1313: aload           13
        //  1315: ifnull          1616
        //  1318: goto            1325
        //  1321: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1324: athrow         
        //  1325: ifne            1615
        //  1328: goto            1335
        //  1331: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1334: athrow         
        //  1335: aload_0        
        //  1336: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1339: iconst_0       
        //  1340: anewarray       Ljava/lang/Object;
        //  1343: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1346: iconst_0       
        //  1347: anewarray       Ljava/lang/Object;
        //  1350: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1353: aload           13
        //  1355: ifnull          1616
        //  1358: goto            1365
        //  1361: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1364: athrow         
        //  1365: ifne            1615
        //  1368: goto            1375
        //  1371: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1374: athrow         
        //  1375: aload_0        
        //  1376: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1379: iconst_0       
        //  1380: anewarray       Ljava/lang/Object;
        //  1383: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1386: iconst_0       
        //  1387: anewarray       Ljava/lang/Object;
        //  1390: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1393: aload           13
        //  1395: ifnull          1616
        //  1398: goto            1405
        //  1401: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1404: athrow         
        //  1405: ifne            1615
        //  1408: goto            1415
        //  1411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1414: athrow         
        //  1415: aload_0        
        //  1416: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1419: iconst_0       
        //  1420: anewarray       Ljava/lang/Object;
        //  1423: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1426: iconst_0       
        //  1427: anewarray       Ljava/lang/Object;
        //  1430: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //  1433: aload           13
        //  1435: ifnull          1616
        //  1438: goto            1445
        //  1441: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1444: athrow         
        //  1445: ifne            1615
        //  1448: goto            1455
        //  1451: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1454: athrow         
        //  1455: aload_0        
        //  1456: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1459: iconst_0       
        //  1460: anewarray       Ljava/lang/Object;
        //  1463: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1466: iconst_0       
        //  1467: anewarray       Ljava/lang/Object;
        //  1470: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yP:([Ljava/lang/Object;)Z
        //  1473: aload           13
        //  1475: ifnull          1616
        //  1478: goto            1485
        //  1481: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1484: athrow         
        //  1485: ifne            1615
        //  1488: goto            1495
        //  1491: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1494: athrow         
        //  1495: aload_0        
        //  1496: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1499: iconst_0       
        //  1500: anewarray       Ljava/lang/Object;
        //  1503: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1506: iconst_0       
        //  1507: anewarray       Ljava/lang/Object;
        //  1510: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y3:([Ljava/lang/Object;)Z
        //  1513: aload           13
        //  1515: ifnull          1616
        //  1518: goto            1525
        //  1521: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1524: athrow         
        //  1525: ifne            1615
        //  1528: goto            1535
        //  1531: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1534: athrow         
        //  1535: aload_0        
        //  1536: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1539: iconst_0       
        //  1540: anewarray       Ljava/lang/Object;
        //  1543: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1546: iconst_0       
        //  1547: anewarray       Ljava/lang/Object;
        //  1550: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1553: aload           13
        //  1555: ifnull          1616
        //  1558: goto            1565
        //  1561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1564: athrow         
        //  1565: ifne            1615
        //  1568: goto            1575
        //  1571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1574: athrow         
        //  1575: aload_0        
        //  1576: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1579: iconst_0       
        //  1580: anewarray       Ljava/lang/Object;
        //  1583: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1586: iconst_0       
        //  1587: anewarray       Ljava/lang/Object;
        //  1590: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y1:([Ljava/lang/Object;)Z
        //  1593: aload           13
        //  1595: ifnull          1616
        //  1598: goto            1605
        //  1601: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1604: athrow         
        //  1605: ifeq            1619
        //  1608: goto            1615
        //  1611: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1614: athrow         
        //  1615: iconst_1       
        //  1616: goto            1620
        //  1619: iconst_0       
        //  1620: istore          22
        //  1622: aload_0        
        //  1623: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1626: iconst_0       
        //  1627: anewarray       Ljava/lang/Object;
        //  1630: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1633: iconst_0       
        //  1634: anewarray       Ljava/lang/Object;
        //  1637: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //  1640: lstore          23
        //  1642: aload_0        
        //  1643: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1646: iconst_0       
        //  1647: anewarray       Ljava/lang/Object;
        //  1650: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1653: iconst_0       
        //  1654: anewarray       Ljava/lang/Object;
        //  1657: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)I
        //  1660: bipush          40
        //  1662: aload           13
        //  1664: ifnull          1700
        //  1667: if_icmpge       1707
        //  1670: goto            1677
        //  1673: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1676: athrow         
        //  1677: iload           14
        //  1679: aload           13
        //  1681: ifnull          1704
        //  1684: goto            1691
        //  1687: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1690: athrow         
        //  1691: bipush          30
        //  1693: goto            1700
        //  1696: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1699: athrow         
        //  1700: if_icmpge       1707
        //  1703: iconst_1       
        //  1704: goto            1708
        //  1707: iconst_0       
        //  1708: istore          25
        //  1710: aload_0        
        //  1711: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1714: iconst_0       
        //  1715: anewarray       Ljava/lang/Object;
        //  1718: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1721: iconst_0       
        //  1722: anewarray       Ljava/lang/Object;
        //  1725: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1728: istore          26
        //  1730: iload           18
        //  1732: aload           13
        //  1734: lload_3        
        //  1735: lconst_0       
        //  1736: lcmp           
        //  1737: ifle            1757
        //  1740: ifnull          1755
        //  1743: ifeq            2011
        //  1746: goto            1753
        //  1749: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1752: athrow         
        //  1753: iload           22
        //  1755: aload           13
        //  1757: lload_3        
        //  1758: lconst_0       
        //  1759: lcmp           
        //  1760: iflt            1780
        //  1763: ifnull          1778
        //  1766: ifne            2011
        //  1769: goto            1776
        //  1772: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1775: athrow         
        //  1776: iload           21
        //  1778: aload           13
        //  1780: lload_3        
        //  1781: lconst_0       
        //  1782: lcmp           
        //  1783: ifle            1803
        //  1786: ifnull          1801
        //  1789: ifne            2011
        //  1792: goto            1799
        //  1795: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1798: athrow         
        //  1799: iload           25
        //  1801: aload           13
        //  1803: lload_3        
        //  1804: lconst_0       
        //  1805: lcmp           
        //  1806: ifle            1826
        //  1809: ifnull          1824
        //  1812: ifne            2011
        //  1815: goto            1822
        //  1818: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1821: athrow         
        //  1822: iload           19
        //  1824: aload           13
        //  1826: lload_3        
        //  1827: lconst_0       
        //  1828: lcmp           
        //  1829: iflt            1849
        //  1832: ifnull          1847
        //  1835: ifne            2011
        //  1838: goto            1845
        //  1841: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1844: athrow         
        //  1845: iload           20
        //  1847: aload           13
        //  1849: ifnull          1911
        //  1852: ifne            2011
        //  1855: goto            1862
        //  1858: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1861: athrow         
        //  1862: aload_0        
        //  1863: aload           13
        //  1865: lload_3        
        //  1866: lconst_0       
        //  1867: lcmp           
        //  1868: iflt            1997
        //  1871: ifnull          1915
        //  1874: goto            1881
        //  1877: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1880: athrow         
        //  1881: lload           11
        //  1883: iconst_1       
        //  1884: anewarray       Ljava/lang/Object;
        //  1887: dup_x2         
        //  1888: dup_x2         
        //  1889: pop            
        //  1890: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1893: iconst_0       
        //  1894: swap           
        //  1895: aastore        
        //  1896: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_p:([Ljava/lang/Object;)D
        //  1899: aload_0        
        //  1900: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_A:D
        //  1903: dcmpl          
        //  1904: goto            1911
        //  1907: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1910: athrow         
        //  1911: ifle            2026
        //  1914: aload_0        
        //  1915: new             Ljava/lang/StringBuilder;
        //  1918: dup            
        //  1919: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1922: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.b:[Ljava/lang/String;
        //  1925: iconst_2       
        //  1926: aaload         
        //  1927: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1930: dload           15
        //  1932: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1935: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.b:[Ljava/lang/String;
        //  1938: iconst_1       
        //  1939: aaload         
        //  1940: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1943: iload           14
        //  1945: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1948: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.b:[Ljava/lang/String;
        //  1951: iconst_3       
        //  1952: aaload         
        //  1953: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1956: lload           23
        //  1958: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1961: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.b:[Ljava/lang/String;
        //  1964: iconst_0       
        //  1965: aaload         
        //  1966: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1969: iload           26
        //  1971: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1974: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1977: lload           5
        //  1979: iconst_2       
        //  1980: anewarray       Ljava/lang/Object;
        //  1983: dup_x2         
        //  1984: dup_x2         
        //  1985: pop            
        //  1986: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1989: iconst_1       
        //  1990: swap           
        //  1991: aastore        
        //  1992: dup_x1         
        //  1993: swap           
        //  1994: iconst_0       
        //  1995: swap           
        //  1996: aastore        
        //  1997: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_s:([Ljava/lang/Object;)V
        //  2000: lload_3        
        //  2001: lconst_0       
        //  2002: lcmp           
        //  2003: ifle            2019
        //  2006: aload           13
        //  2008: ifnonnull       2026
        //  2011: aload_0        
        //  2012: iconst_0       
        //  2013: anewarray       Ljava/lang/Object;
        //  2016: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.Vulcan_f:([Ljava/lang/Object;)V
        //  2019: goto            2026
        //  2022: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2025: athrow         
        //  2026: return         
        //    StackMapTable: 00 BF FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 4E 07 00 18 03 42 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 5F 07 00 18 43 01 45 07 00 18 03 00 51 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 4B 07 00 18 03 40 07 00 18 03 51 01 FF 00 52 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 01 07 00 18 03 02 4C 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 02 01 07 00 3B 4E 07 00 18 03 00 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 02 01 07 00 3B 50 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 02 01 07 00 3B 48 07 00 18 03 40 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 00 01 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 C4 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 34 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 00 01 07 00 18 03 49 07 00 18 43 01 44 07 00 18 FF 00 03 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 00 02 01 01 43 01 02 40 01 FF 00 28 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 51 00 14 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 01 04 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    117    120    124    Ljava/lang/RuntimeException;
        //  114    132    135    139    Ljava/lang/RuntimeException;
        //  139    153    156    160    Ljava/lang/RuntimeException;
        //  163    171    174    178    Ljava/lang/RuntimeException;
        //  168    201    204    208    Ljava/lang/RuntimeException;
        //  178    211    214    218    Ljava/lang/RuntimeException;
        //  208    241    244    248    Ljava/lang/RuntimeException;
        //  218    251    254    258    Ljava/lang/RuntimeException;
        //  248    287    290    294    Ljava/lang/RuntimeException;
        //  258    297    300    304    Ljava/lang/RuntimeException;
        //  323    334    337    341    Ljava/lang/RuntimeException;
        //  328    342    342    346    Ljava/lang/RuntimeException;
        //  390    444    447    451    Ljava/lang/RuntimeException;
        //  467    481    484    488    Ljava/lang/RuntimeException;
        //  491    507    510    514    Ljava/lang/RuntimeException;
        //  502    518    521    525    Ljava/lang/RuntimeException;
        //  525    533    536    540    Ljava/lang/RuntimeException;
        //  547    575    578    582    Ljava/lang/RuntimeException;
        //  570    583    586    590    Ljava/lang/RuntimeException;
        //  596    624    627    631    Ljava/lang/RuntimeException;
        //  619    632    635    639    Ljava/lang/RuntimeException;
        //  645    673    676    680    Ljava/lang/RuntimeException;
        //  668    703    706    710    Ljava/lang/RuntimeException;
        //  680    715    718    722    Ljava/lang/RuntimeException;
        //  710    723    726    730    Ljava/lang/RuntimeException;
        //  736    928    931    935    Ljava/lang/RuntimeException;
        //  925    958    961    965    Ljava/lang/RuntimeException;
        //  935    968    971    975    Ljava/lang/RuntimeException;
        //  965    998    1001   1005   Ljava/lang/RuntimeException;
        //  975    1008   1011   1015   Ljava/lang/RuntimeException;
        //  1005   1038   1041   1045   Ljava/lang/RuntimeException;
        //  1015   1048   1051   1055   Ljava/lang/RuntimeException;
        //  1045   1078   1081   1085   Ljava/lang/RuntimeException;
        //  1055   1088   1091   1095   Ljava/lang/RuntimeException;
        //  1085   1118   1121   1125   Ljava/lang/RuntimeException;
        //  1095   1128   1131   1135   Ljava/lang/RuntimeException;
        //  1125   1158   1161   1165   Ljava/lang/RuntimeException;
        //  1135   1168   1171   1175   Ljava/lang/RuntimeException;
        //  1165   1198   1201   1205   Ljava/lang/RuntimeException;
        //  1175   1208   1211   1215   Ljava/lang/RuntimeException;
        //  1205   1238   1241   1245   Ljava/lang/RuntimeException;
        //  1215   1248   1251   1255   Ljava/lang/RuntimeException;
        //  1245   1278   1281   1285   Ljava/lang/RuntimeException;
        //  1255   1288   1291   1295   Ljava/lang/RuntimeException;
        //  1285   1318   1321   1325   Ljava/lang/RuntimeException;
        //  1295   1328   1331   1335   Ljava/lang/RuntimeException;
        //  1325   1358   1361   1365   Ljava/lang/RuntimeException;
        //  1335   1368   1371   1375   Ljava/lang/RuntimeException;
        //  1365   1398   1401   1405   Ljava/lang/RuntimeException;
        //  1375   1408   1411   1415   Ljava/lang/RuntimeException;
        //  1405   1438   1441   1445   Ljava/lang/RuntimeException;
        //  1415   1448   1451   1455   Ljava/lang/RuntimeException;
        //  1445   1478   1481   1485   Ljava/lang/RuntimeException;
        //  1455   1488   1491   1495   Ljava/lang/RuntimeException;
        //  1485   1518   1521   1525   Ljava/lang/RuntimeException;
        //  1495   1528   1531   1535   Ljava/lang/RuntimeException;
        //  1525   1558   1561   1565   Ljava/lang/RuntimeException;
        //  1535   1568   1571   1575   Ljava/lang/RuntimeException;
        //  1565   1598   1601   1605   Ljava/lang/RuntimeException;
        //  1575   1608   1611   1615   Ljava/lang/RuntimeException;
        //  1642   1670   1673   1677   Ljava/lang/RuntimeException;
        //  1667   1684   1687   1691   Ljava/lang/RuntimeException;
        //  1677   1693   1696   1700   Ljava/lang/RuntimeException;
        //  1730   1746   1749   1753   Ljava/lang/RuntimeException;
        //  1755   1769   1772   1776   Ljava/lang/RuntimeException;
        //  1778   1792   1795   1799   Ljava/lang/RuntimeException;
        //  1801   1815   1818   1822   Ljava/lang/RuntimeException;
        //  1824   1838   1841   1845   Ljava/lang/RuntimeException;
        //  1847   1855   1858   1862   Ljava/lang/RuntimeException;
        //  1852   1874   1877   1881   Ljava/lang/RuntimeException;
        //  1862   1904   1907   1911   Ljava/lang/RuntimeException;
        //  1915   2019   2022   2026   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0178:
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
        int n2 = (s = ";\u000e%\"\u0007;\u000e<|\u00198\u0007").length();
        int n3 = 4;
        int n4 = -1;
    Label_0022:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 53));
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
                        Label_0252: {
                            if (length > 1) {
                                break Label_0252;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 46;
                                    case 1 -> 79;
                                    case 2 -> 96;
                                    case 3 -> 42;
                                    case 4 -> 71;
                                    case 5 -> 126;
                                    default -> 15;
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
                            n2 = (s = "9Y\u007f-UTA\u0007}Xv5UtA").length();
                            n3 = 7;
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
                    n5 = (n6 = (n7 = (n8 = 115)));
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
