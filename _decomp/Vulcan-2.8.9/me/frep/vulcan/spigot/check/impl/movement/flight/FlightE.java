// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.flight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Flight", type = 'E', complexType = "Hover", description = "Invalid Y-Axis movement.")
public class FlightE extends AbstractCheck
{
    private static String[] Vulcan_E;
    private static final String[] d;
    
    public FlightE(final Vulcan_eR vulcan_eR) {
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
        //    78: ifeq            1674
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            141
        //   111: ifnull          139
        //   114: ifne            1674
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_n:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           13
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            171
        //   147: ifnull          163
        //   150: ifne            1674
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MI:Z
        //   163: lload_3        
        //   164: lconst_0       
        //   165: lcmp           
        //   166: iflt            221
        //   169: aload           13
        //   171: ifnull          221
        //   174: ifeq            315
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: aload_0        
        //   185: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   188: iconst_0       
        //   189: anewarray       Ljava/lang/Object;
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   195: aload           13
        //   197: ifnull          326
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: iconst_0       
        //   208: anewarray       Ljava/lang/Object;
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: ifeq            315
        //   224: aload_0        
        //   225: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   228: iconst_0       
        //   229: anewarray       Ljava/lang/Object;
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   235: aload           13
        //   237: ifnull          326
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   254: ifeq            315
        //   257: goto            264
        //   260: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: aload_0        
        //   265: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   268: iconst_0       
        //   269: anewarray       Ljava/lang/Object;
        //   272: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   275: aload           13
        //   277: lload_3        
        //   278: lconst_0       
        //   279: lcmp           
        //   280: ifle            330
        //   283: ifnull          326
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   300: ifeq            315
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: return         
        //   311: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: aload_0        
        //   316: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   319: iconst_0       
        //   320: anewarray       Ljava/lang/Object;
        //   323: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   326: iconst_0       
        //   327: anewarray       Ljava/lang/Object;
        //   330: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   333: dstore          14
        //   335: aload_0        
        //   336: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   346: iconst_0       
        //   347: anewarray       Ljava/lang/Object;
        //   350: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   353: dstore          16
        //   355: dload           14
        //   357: dload           16
        //   359: dsub           
        //   360: invokestatic    java/lang/Math.abs:(D)D
        //   363: dstore          18
        //   365: aload_0        
        //   366: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   376: iconst_0       
        //   377: anewarray       Ljava/lang/Object;
        //   380: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   383: istore          20
        //   385: aload_0        
        //   386: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   389: iconst_0       
        //   390: anewarray       Ljava/lang/Object;
        //   393: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   396: iconst_0       
        //   397: anewarray       Ljava/lang/Object;
        //   400: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_He:([Ljava/lang/Object;)I
        //   403: istore          21
        //   405: aload_0        
        //   406: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   409: iconst_0       
        //   410: anewarray       Ljava/lang/Object;
        //   413: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   416: iconst_0       
        //   417: anewarray       Ljava/lang/Object;
        //   420: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //   423: lstore          22
        //   425: iload           21
        //   427: aload           13
        //   429: lload_3        
        //   430: lconst_0       
        //   431: lcmp           
        //   432: ifle            467
        //   435: ifnull          465
        //   438: iconst_3       
        //   439: if_icmple       541
        //   442: goto            449
        //   445: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   448: athrow         
        //   449: dload           14
        //   451: invokestatic    java/lang/Math.abs:(D)D
        //   454: ldc2_w          0.5
        //   457: dcmpg          
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: aload           13
        //   467: lload_3        
        //   468: lconst_0       
        //   469: lcmp           
        //   470: ifle            501
        //   473: ifnull          499
        //   476: ifge            541
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: dload           18
        //   488: ldc2_w          0.05
        //   491: dcmpg          
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   498: athrow         
        //   499: aload           13
        //   501: lload_3        
        //   502: lconst_0       
        //   503: lcmp           
        //   504: iflt            524
        //   507: ifnull          522
        //   510: ifge            541
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: iload           20
        //   522: aload           13
        //   524: ifnull          538
        //   527: ifeq            541
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: iconst_1       
        //   538: goto            542
        //   541: iconst_0       
        //   542: istore          24
        //   544: aload_0        
        //   545: bipush          24
        //   547: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   550: dup            
        //   551: iconst_0       
        //   552: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   555: aastore        
        //   556: dup            
        //   557: iconst_1       
        //   558: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   561: aastore        
        //   562: dup            
        //   563: iconst_2       
        //   564: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   567: aastore        
        //   568: dup            
        //   569: iconst_3       
        //   570: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   573: aastore        
        //   574: dup            
        //   575: iconst_4       
        //   576: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   579: aastore        
        //   580: dup            
        //   581: iconst_5       
        //   582: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED_CHUNK_LOAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   585: aastore        
        //   586: dup            
        //   587: bipush          6
        //   589: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   592: aastore        
        //   593: dup            
        //   594: bipush          7
        //   596: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   599: aastore        
        //   600: dup            
        //   601: bipush          8
        //   603: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   606: aastore        
        //   607: dup            
        //   608: bipush          9
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   613: aastore        
        //   614: dup            
        //   615: bipush          10
        //   617: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND_MODERN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   620: aastore        
        //   621: dup            
        //   622: bipush          11
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   627: aastore        
        //   628: dup            
        //   629: bipush          12
        //   631: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   634: aastore        
        //   635: dup            
        //   636: bipush          13
        //   638: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   641: aastore        
        //   642: dup            
        //   643: bipush          14
        //   645: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   648: aastore        
        //   649: dup            
        //   650: bipush          15
        //   652: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   655: aastore        
        //   656: dup            
        //   657: bipush          16
        //   659: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   662: aastore        
        //   663: dup            
        //   664: bipush          17
        //   666: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   669: aastore        
        //   670: dup            
        //   671: bipush          18
        //   673: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   676: aastore        
        //   677: dup            
        //   678: bipush          19
        //   680: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   683: aastore        
        //   684: dup            
        //   685: bipush          20
        //   687: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   690: aastore        
        //   691: dup            
        //   692: bipush          21
        //   694: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   697: aastore        
        //   698: dup            
        //   699: bipush          22
        //   701: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   704: aastore        
        //   705: dup            
        //   706: bipush          23
        //   708: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   711: aastore        
        //   712: lload           9
        //   714: iconst_2       
        //   715: anewarray       Ljava/lang/Object;
        //   718: dup_x2         
        //   719: dup_x2         
        //   720: pop            
        //   721: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   724: iconst_1       
        //   725: swap           
        //   726: aastore        
        //   727: dup_x1         
        //   728: swap           
        //   729: iconst_0       
        //   730: swap           
        //   731: aastore        
        //   732: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_H:([Ljava/lang/Object;)Z
        //   735: aload           13
        //   737: ifnull          1431
        //   740: ifne            1430
        //   743: goto            750
        //   746: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   749: athrow         
        //   750: aload_0        
        //   751: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   754: iconst_0       
        //   755: anewarray       Ljava/lang/Object;
        //   758: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   761: iconst_0       
        //   762: anewarray       Ljava/lang/Object;
        //   765: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   768: aload           13
        //   770: ifnull          1431
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: ifne            1430
        //   783: goto            790
        //   786: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   789: athrow         
        //   790: aload_0        
        //   791: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   794: iconst_0       
        //   795: anewarray       Ljava/lang/Object;
        //   798: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   801: iconst_0       
        //   802: anewarray       Ljava/lang/Object;
        //   805: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   808: aload           13
        //   810: ifnull          1431
        //   813: goto            820
        //   816: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   819: athrow         
        //   820: ifne            1430
        //   823: goto            830
        //   826: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   829: athrow         
        //   830: aload_0        
        //   831: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   834: iconst_0       
        //   835: anewarray       Ljava/lang/Object;
        //   838: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   841: iconst_0       
        //   842: anewarray       Ljava/lang/Object;
        //   845: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //   848: aload           13
        //   850: ifnull          1431
        //   853: goto            860
        //   856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   859: athrow         
        //   860: ifne            1430
        //   863: goto            870
        //   866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   869: athrow         
        //   870: aload_0        
        //   871: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   874: iconst_0       
        //   875: anewarray       Ljava/lang/Object;
        //   878: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   881: iconst_0       
        //   882: anewarray       Ljava/lang/Object;
        //   885: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //   888: aload           13
        //   890: ifnull          1431
        //   893: goto            900
        //   896: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   899: athrow         
        //   900: ifne            1430
        //   903: goto            910
        //   906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: aload_0        
        //   911: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   914: iconst_0       
        //   915: anewarray       Ljava/lang/Object;
        //   918: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   921: iconst_0       
        //   922: anewarray       Ljava/lang/Object;
        //   925: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   928: aload           13
        //   930: ifnull          1431
        //   933: goto            940
        //   936: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   939: athrow         
        //   940: ifne            1430
        //   943: goto            950
        //   946: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   949: athrow         
        //   950: aload_0        
        //   951: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   954: iconst_0       
        //   955: anewarray       Ljava/lang/Object;
        //   958: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   961: iconst_0       
        //   962: anewarray       Ljava/lang/Object;
        //   965: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yi:([Ljava/lang/Object;)Z
        //   968: aload           13
        //   970: ifnull          1431
        //   973: goto            980
        //   976: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   979: athrow         
        //   980: ifne            1430
        //   983: goto            990
        //   986: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   989: athrow         
        //   990: aload_0        
        //   991: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   994: iconst_0       
        //   995: anewarray       Ljava/lang/Object;
        //   998: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1001: iconst_0       
        //  1002: anewarray       Ljava/lang/Object;
        //  1005: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1008: aload           13
        //  1010: ifnull          1431
        //  1013: goto            1020
        //  1016: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1019: athrow         
        //  1020: ifne            1430
        //  1023: goto            1030
        //  1026: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1029: athrow         
        //  1030: aload_0        
        //  1031: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1034: iconst_0       
        //  1035: anewarray       Ljava/lang/Object;
        //  1038: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1041: iconst_0       
        //  1042: anewarray       Ljava/lang/Object;
        //  1045: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //  1048: aload           13
        //  1050: ifnull          1431
        //  1053: goto            1060
        //  1056: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1059: athrow         
        //  1060: ifne            1430
        //  1063: goto            1070
        //  1066: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1069: athrow         
        //  1070: aload_0        
        //  1071: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1074: iconst_0       
        //  1075: anewarray       Ljava/lang/Object;
        //  1078: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1081: iconst_0       
        //  1082: anewarray       Ljava/lang/Object;
        //  1085: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1088: aload           13
        //  1090: ifnull          1431
        //  1093: goto            1100
        //  1096: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1099: athrow         
        //  1100: ifne            1430
        //  1103: goto            1110
        //  1106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1109: athrow         
        //  1110: aload_0        
        //  1111: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1114: iconst_0       
        //  1115: anewarray       Ljava/lang/Object;
        //  1118: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1121: iconst_0       
        //  1122: anewarray       Ljava/lang/Object;
        //  1125: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)Z
        //  1128: aload           13
        //  1130: ifnull          1431
        //  1133: goto            1140
        //  1136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1139: athrow         
        //  1140: ifne            1430
        //  1143: goto            1150
        //  1146: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1149: athrow         
        //  1150: aload_0        
        //  1151: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1154: iconst_0       
        //  1155: anewarray       Ljava/lang/Object;
        //  1158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1161: iconst_0       
        //  1162: anewarray       Ljava/lang/Object;
        //  1165: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1168: aload           13
        //  1170: ifnull          1431
        //  1173: goto            1180
        //  1176: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1179: athrow         
        //  1180: ifne            1430
        //  1183: goto            1190
        //  1186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1189: athrow         
        //  1190: aload_0        
        //  1191: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1194: iconst_0       
        //  1195: anewarray       Ljava/lang/Object;
        //  1198: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1201: iconst_0       
        //  1202: anewarray       Ljava/lang/Object;
        //  1205: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1208: aload           13
        //  1210: ifnull          1431
        //  1213: goto            1220
        //  1216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1219: athrow         
        //  1220: ifne            1430
        //  1223: goto            1230
        //  1226: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1229: athrow         
        //  1230: aload_0        
        //  1231: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1234: iconst_0       
        //  1235: anewarray       Ljava/lang/Object;
        //  1238: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1241: iconst_0       
        //  1242: anewarray       Ljava/lang/Object;
        //  1245: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //  1248: aload           13
        //  1250: ifnull          1431
        //  1253: goto            1260
        //  1256: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1259: athrow         
        //  1260: ifne            1430
        //  1263: goto            1270
        //  1266: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1269: athrow         
        //  1270: aload_0        
        //  1271: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1274: iconst_0       
        //  1275: anewarray       Ljava/lang/Object;
        //  1278: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1281: iconst_0       
        //  1282: anewarray       Ljava/lang/Object;
        //  1285: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yP:([Ljava/lang/Object;)Z
        //  1288: aload           13
        //  1290: ifnull          1431
        //  1293: goto            1300
        //  1296: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1299: athrow         
        //  1300: ifne            1430
        //  1303: goto            1310
        //  1306: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1309: athrow         
        //  1310: aload_0        
        //  1311: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1314: iconst_0       
        //  1315: anewarray       Ljava/lang/Object;
        //  1318: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1321: iconst_0       
        //  1322: anewarray       Ljava/lang/Object;
        //  1325: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y3:([Ljava/lang/Object;)Z
        //  1328: aload           13
        //  1330: ifnull          1431
        //  1333: goto            1340
        //  1336: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1339: athrow         
        //  1340: ifne            1430
        //  1343: goto            1350
        //  1346: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1349: athrow         
        //  1350: aload_0        
        //  1351: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1354: iconst_0       
        //  1355: anewarray       Ljava/lang/Object;
        //  1358: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1361: iconst_0       
        //  1362: anewarray       Ljava/lang/Object;
        //  1365: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1368: aload           13
        //  1370: ifnull          1431
        //  1373: goto            1380
        //  1376: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1379: athrow         
        //  1380: ifne            1430
        //  1383: goto            1390
        //  1386: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1389: athrow         
        //  1390: aload_0        
        //  1391: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1394: iconst_0       
        //  1395: anewarray       Ljava/lang/Object;
        //  1398: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1401: iconst_0       
        //  1402: anewarray       Ljava/lang/Object;
        //  1405: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y1:([Ljava/lang/Object;)Z
        //  1408: aload           13
        //  1410: ifnull          1431
        //  1413: goto            1420
        //  1416: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1419: athrow         
        //  1420: ifeq            1434
        //  1423: goto            1430
        //  1426: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1429: athrow         
        //  1430: iconst_1       
        //  1431: goto            1435
        //  1434: iconst_0       
        //  1435: istore          25
        //  1437: aload_0        
        //  1438: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1441: iconst_0       
        //  1442: anewarray       Ljava/lang/Object;
        //  1445: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1448: iconst_0       
        //  1449: anewarray       Ljava/lang/Object;
        //  1452: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1455: istore          26
        //  1457: iload           24
        //  1459: aload           13
        //  1461: lload_3        
        //  1462: lconst_0       
        //  1463: lcmp           
        //  1464: ifle            1484
        //  1467: ifnull          1482
        //  1470: ifeq            1659
        //  1473: goto            1480
        //  1476: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1479: athrow         
        //  1480: iload           25
        //  1482: aload           13
        //  1484: ifnull          1546
        //  1487: ifne            1659
        //  1490: goto            1497
        //  1493: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1496: athrow         
        //  1497: aload_0        
        //  1498: aload           13
        //  1500: lload_3        
        //  1501: lconst_0       
        //  1502: lcmp           
        //  1503: ifle            1645
        //  1506: ifnull          1550
        //  1509: goto            1516
        //  1512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1515: athrow         
        //  1516: lload           11
        //  1518: iconst_1       
        //  1519: anewarray       Ljava/lang/Object;
        //  1522: dup_x2         
        //  1523: dup_x2         
        //  1524: pop            
        //  1525: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1528: iconst_0       
        //  1529: swap           
        //  1530: aastore        
        //  1531: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_p:([Ljava/lang/Object;)D
        //  1534: aload_0        
        //  1535: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_A:D
        //  1538: dcmpl          
        //  1539: goto            1546
        //  1542: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1545: athrow         
        //  1546: ifle            1674
        //  1549: aload_0        
        //  1550: new             Ljava/lang/StringBuilder;
        //  1553: dup            
        //  1554: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1557: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.d:[Ljava/lang/String;
        //  1560: iconst_3       
        //  1561: aaload         
        //  1562: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1565: iload           21
        //  1567: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1570: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.d:[Ljava/lang/String;
        //  1573: iconst_4       
        //  1574: aaload         
        //  1575: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1578: dload           18
        //  1580: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1583: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.d:[Ljava/lang/String;
        //  1586: iconst_1       
        //  1587: aaload         
        //  1588: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1591: dload           14
        //  1593: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1596: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.d:[Ljava/lang/String;
        //  1599: iconst_2       
        //  1600: aaload         
        //  1601: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1604: lload           22
        //  1606: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1609: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.d:[Ljava/lang/String;
        //  1612: iconst_0       
        //  1613: aaload         
        //  1614: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1617: iload           26
        //  1619: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1622: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1625: lload           5
        //  1627: iconst_2       
        //  1628: anewarray       Ljava/lang/Object;
        //  1631: dup_x2         
        //  1632: dup_x2         
        //  1633: pop            
        //  1634: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1637: iconst_1       
        //  1638: swap           
        //  1639: aastore        
        //  1640: dup_x1         
        //  1641: swap           
        //  1642: iconst_0       
        //  1643: swap           
        //  1644: aastore        
        //  1645: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_s:([Ljava/lang/Object;)V
        //  1648: lload_3        
        //  1649: lconst_0       
        //  1650: lcmp           
        //  1651: iflt            1667
        //  1654: aload           13
        //  1656: ifnonnull       1674
        //  1659: aload_0        
        //  1660: iconst_0       
        //  1661: anewarray       Ljava/lang/Object;
        //  1664: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_f:([Ljava/lang/Object;)V
        //  1667: goto            1674
        //  1670: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1673: athrow         
        //  1674: return         
        //    StackMapTable: 00 8B FF 00 54 00 09 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 00 01 07 00 19 03 4A 07 00 19 43 01 50 07 00 19 03 4A 07 00 19 43 01 FF 00 01 00 09 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 00 02 01 07 00 3A 4E 07 00 19 03 42 01 FF 00 07 00 09 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 00 02 01 07 00 3A 48 07 00 19 03 52 07 00 19 43 07 00 56 49 07 00 19 43 01 55 07 00 19 43 07 00 56 4C 07 00 19 03 58 07 00 19 43 07 00 56 4C 07 00 19 03 40 07 00 19 03 4A 07 00 56 FF 00 03 00 09 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 00 02 07 00 56 07 00 39 FF 00 72 00 0F 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 00 01 07 00 19 03 4B 07 00 19 43 01 FF 00 01 00 0F 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 00 02 01 07 00 3A 4E 07 00 19 03 48 07 00 19 43 01 FF 00 01 00 0F 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 00 02 01 07 00 3A 4E 07 00 19 03 41 01 FF 00 01 00 0F 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 00 02 01 07 00 3A 48 07 00 19 03 40 01 02 40 01 FF 00 CB 00 10 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 01 00 01 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 59 07 00 19 43 01 45 07 00 19 03 40 01 02 40 01 FF 00 28 00 12 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 01 01 01 00 01 07 00 19 03 41 01 FF 00 01 00 12 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 01 01 01 00 02 01 07 00 3A 48 07 00 19 03 4E 07 00 19 43 07 00 02 59 07 00 19 43 01 43 07 00 02 FF 00 5E 00 12 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 03 03 03 01 01 04 01 01 01 00 02 07 00 02 07 00 39 0D 07 42 07 00 19 FF 00 03 00 09 07 00 02 07 00 39 07 00 21 04 04 04 04 04 07 00 3A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    117    120    124    Ljava/lang/RuntimeException;
        //  114    132    135    139    Ljava/lang/RuntimeException;
        //  139    153    156    160    Ljava/lang/RuntimeException;
        //  163    177    180    184    Ljava/lang/RuntimeException;
        //  174    200    203    207    Ljava/lang/RuntimeException;
        //  184    214    217    221    Ljava/lang/RuntimeException;
        //  221    240    243    247    Ljava/lang/RuntimeException;
        //  224    257    260    264    Ljava/lang/RuntimeException;
        //  247    286    289    293    Ljava/lang/RuntimeException;
        //  264    303    306    310    Ljava/lang/RuntimeException;
        //  293    311    311    315    Ljava/lang/RuntimeException;
        //  425    442    445    449    Ljava/lang/RuntimeException;
        //  438    458    461    465    Ljava/lang/RuntimeException;
        //  465    479    482    486    Ljava/lang/RuntimeException;
        //  476    492    495    499    Ljava/lang/RuntimeException;
        //  499    513    516    520    Ljava/lang/RuntimeException;
        //  522    530    533    537    Ljava/lang/RuntimeException;
        //  544    743    746    750    Ljava/lang/RuntimeException;
        //  740    773    776    780    Ljava/lang/RuntimeException;
        //  750    783    786    790    Ljava/lang/RuntimeException;
        //  780    813    816    820    Ljava/lang/RuntimeException;
        //  790    823    826    830    Ljava/lang/RuntimeException;
        //  820    853    856    860    Ljava/lang/RuntimeException;
        //  830    863    866    870    Ljava/lang/RuntimeException;
        //  860    893    896    900    Ljava/lang/RuntimeException;
        //  870    903    906    910    Ljava/lang/RuntimeException;
        //  900    933    936    940    Ljava/lang/RuntimeException;
        //  910    943    946    950    Ljava/lang/RuntimeException;
        //  940    973    976    980    Ljava/lang/RuntimeException;
        //  950    983    986    990    Ljava/lang/RuntimeException;
        //  980    1013   1016   1020   Ljava/lang/RuntimeException;
        //  990    1023   1026   1030   Ljava/lang/RuntimeException;
        //  1020   1053   1056   1060   Ljava/lang/RuntimeException;
        //  1030   1063   1066   1070   Ljava/lang/RuntimeException;
        //  1060   1093   1096   1100   Ljava/lang/RuntimeException;
        //  1070   1103   1106   1110   Ljava/lang/RuntimeException;
        //  1100   1133   1136   1140   Ljava/lang/RuntimeException;
        //  1110   1143   1146   1150   Ljava/lang/RuntimeException;
        //  1140   1173   1176   1180   Ljava/lang/RuntimeException;
        //  1150   1183   1186   1190   Ljava/lang/RuntimeException;
        //  1180   1213   1216   1220   Ljava/lang/RuntimeException;
        //  1190   1223   1226   1230   Ljava/lang/RuntimeException;
        //  1220   1253   1256   1260   Ljava/lang/RuntimeException;
        //  1230   1263   1266   1270   Ljava/lang/RuntimeException;
        //  1260   1293   1296   1300   Ljava/lang/RuntimeException;
        //  1270   1303   1306   1310   Ljava/lang/RuntimeException;
        //  1300   1333   1336   1340   Ljava/lang/RuntimeException;
        //  1310   1343   1346   1350   Ljava/lang/RuntimeException;
        //  1340   1373   1376   1380   Ljava/lang/RuntimeException;
        //  1350   1383   1386   1390   Ljava/lang/RuntimeException;
        //  1380   1413   1416   1420   Ljava/lang/RuntimeException;
        //  1390   1423   1426   1430   Ljava/lang/RuntimeException;
        //  1457   1473   1476   1480   Ljava/lang/RuntimeException;
        //  1482   1490   1493   1497   Ljava/lang/RuntimeException;
        //  1487   1509   1512   1516   Ljava/lang/RuntimeException;
        //  1497   1539   1542   1546   Ljava/lang/RuntimeException;
        //  1550   1667   1670   1674   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0184:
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
    
    public static void Vulcan_b(final String[] vulcan_E) {
        FlightE.Vulcan_E = vulcan_E;
    }
    
    public static String[] Vulcan_I() {
        return FlightE.Vulcan_E;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] d2 = new String[5];
        final String[] array = new String[2];
        int n = 0;
        Vulcan_b(array);
        String s;
        int n2 = (s = "\u0018!+d\b\u00181>5\u0001\u0014\u001a\u0005\u0007\u00181>5\u0014\f~").length();
        int n3 = 4;
        int n4 = -1;
    Label_0029:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 43));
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
                        Label_0260: {
                            if (length > 1) {
                                break Label_0260;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 19;
                                    case 1 -> 126;
                                    case 2 -> 112;
                                    case 3 -> 114;
                                    case 4 -> 94;
                                    case 5 -> 94;
                                    default -> 104;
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
                            d2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0029;
                            }
                            n2 = (s = "'WSYm#\u000es_SQ{rM!_D[qp\u0015").length();
                            n3 = 6;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            d2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0029;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 64)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        d = d2;
    }
}
