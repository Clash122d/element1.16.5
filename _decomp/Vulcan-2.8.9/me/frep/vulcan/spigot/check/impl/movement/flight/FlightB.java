// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.flight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Flight", type = 'B', complexType = "Prediction [C]", description = "Invalid Y-Axis movement.")
public class FlightB extends AbstractCheck
{
    private static final String[] b;
    
    public FlightB(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          78848167488982
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightE.Vulcan_I:()[Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnull          110
        //    85: ifeq            2303
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            154
        //   118: ifnull          146
        //   121: ifne            2303
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_n:([Ljava/lang/Object;)Z
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: lload_3        
        //   147: lconst_0       
        //   148: lcmp           
        //   149: ifle            192
        //   152: aload           15
        //   154: ifnull          192
        //   157: ifne            2303
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: bipush          50
        //   194: aload           15
        //   196: ifnull          248
        //   199: if_icmpgt       251
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: aload_0        
        //   210: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   213: iconst_0       
        //   214: anewarray       Ljava/lang/Object;
        //   217: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   227: aload           15
        //   229: ifnull          270
        //   232: goto            239
        //   235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: bipush          50
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: if_icmple       252
        //   251: return         
        //   252: aload_0        
        //   253: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   256: iconst_0       
        //   257: anewarray       Ljava/lang/Object;
        //   260: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   263: iconst_0       
        //   264: anewarray       Ljava/lang/Object;
        //   267: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   270: istore          16
        //   272: aload_0        
        //   273: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   276: iconst_0       
        //   277: anewarray       Ljava/lang/Object;
        //   280: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   283: iconst_0       
        //   284: anewarray       Ljava/lang/Object;
        //   287: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   290: dstore          17
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   296: iconst_0       
        //   297: anewarray       Ljava/lang/Object;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   310: dstore          19
        //   312: dload           17
        //   314: ldc2_w          0.11760000228882461
        //   317: dsub           
        //   318: invokestatic    java/lang/Math.abs:(D)D
        //   321: ldc2_w          0.001
        //   324: dcmpg          
        //   325: aload           15
        //   327: ifnull          341
        //   330: ifgt            344
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: iconst_1       
        //   341: goto            345
        //   344: iconst_0       
        //   345: istore          21
        //   347: iload           21
        //   349: ifeq            357
        //   352: return         
        //   353: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: dload           19
        //   359: ldc2_w          0.08
        //   362: dsub           
        //   363: ldc2_w          0.9800000190734863
        //   366: dmul           
        //   367: dstore          22
        //   369: dload           17
        //   371: dload           22
        //   373: dsub           
        //   374: invokestatic    java/lang/Math.abs:(D)D
        //   377: dstore          24
        //   379: dload           17
        //   381: ldc2_w          0.09800000190734881
        //   384: dadd           
        //   385: ldc2_w          0.005
        //   388: dcmpg          
        //   389: aload           15
        //   391: lload_3        
        //   392: lconst_0       
        //   393: lcmp           
        //   394: ifle            431
        //   397: ifnull          429
        //   400: ifgt            411
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: return         
        //   411: aload_0        
        //   412: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   415: iconst_0       
        //   416: anewarray       Ljava/lang/Object;
        //   419: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   422: iconst_0       
        //   423: anewarray       Ljava/lang/Object;
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   429: aload           15
        //   431: ifnull          454
        //   434: bipush          40
        //   436: if_icmpge       457
        //   439: goto            446
        //   442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: iconst_1       
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: goto            458
        //   457: iconst_0       
        //   458: istore          26
        //   460: aload_0        
        //   461: bipush          43
        //   463: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   466: dup            
        //   467: iconst_0       
        //   468: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   471: aastore        
        //   472: dup            
        //   473: iconst_1       
        //   474: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   477: aastore        
        //   478: dup            
        //   479: iconst_2       
        //   480: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   483: aastore        
        //   484: dup            
        //   485: iconst_3       
        //   486: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   489: aastore        
        //   490: dup            
        //   491: iconst_4       
        //   492: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   495: aastore        
        //   496: dup            
        //   497: iconst_5       
        //   498: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   501: aastore        
        //   502: dup            
        //   503: bipush          6
        //   505: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   508: aastore        
        //   509: dup            
        //   510: bipush          7
        //   512: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   515: aastore        
        //   516: dup            
        //   517: bipush          8
        //   519: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   522: aastore        
        //   523: dup            
        //   524: bipush          9
        //   526: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   529: aastore        
        //   530: dup            
        //   531: bipush          10
        //   533: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   536: aastore        
        //   537: dup            
        //   538: bipush          11
        //   540: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   543: aastore        
        //   544: dup            
        //   545: bipush          12
        //   547: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   550: aastore        
        //   551: dup            
        //   552: bipush          13
        //   554: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   557: aastore        
        //   558: dup            
        //   559: bipush          14
        //   561: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   564: aastore        
        //   565: dup            
        //   566: bipush          15
        //   568: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   571: aastore        
        //   572: dup            
        //   573: bipush          16
        //   575: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEAGRASS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   578: aastore        
        //   579: dup            
        //   580: bipush          17
        //   582: getstatic       me/frep/vulcan/spigot/Vulcan_D.SIGN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   585: aastore        
        //   586: dup            
        //   587: bipush          18
        //   589: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   592: aastore        
        //   593: dup            
        //   594: bipush          19
        //   596: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   599: aastore        
        //   600: dup            
        //   601: bipush          20
        //   603: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   606: aastore        
        //   607: dup            
        //   608: bipush          21
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   613: aastore        
        //   614: dup            
        //   615: bipush          22
        //   617: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   620: aastore        
        //   621: dup            
        //   622: bipush          23
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   627: aastore        
        //   628: dup            
        //   629: bipush          24
        //   631: getstatic       me/frep/vulcan/spigot/Vulcan_D.KELP:Lme/frep/vulcan/spigot/Vulcan_D;
        //   634: aastore        
        //   635: dup            
        //   636: bipush          25
        //   638: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   641: aastore        
        //   642: dup            
        //   643: bipush          26
        //   645: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE_GATE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   648: aastore        
        //   649: dup            
        //   650: bipush          27
        //   652: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED_CHUNK_LOAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   655: aastore        
        //   656: dup            
        //   657: bipush          28
        //   659: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   662: aastore        
        //   663: dup            
        //   664: bipush          29
        //   666: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   669: aastore        
        //   670: dup            
        //   671: bipush          30
        //   673: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEAGRASS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   676: aastore        
        //   677: dup            
        //   678: bipush          31
        //   680: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   683: aastore        
        //   684: dup            
        //   685: bipush          32
        //   687: getstatic       me/frep/vulcan/spigot/Vulcan_D.SEA_PICKLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   690: aastore        
        //   691: dup            
        //   692: bipush          33
        //   694: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHEST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   697: aastore        
        //   698: dup            
        //   699: bipush          34
        //   701: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRIPSTONE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   704: aastore        
        //   705: dup            
        //   706: bipush          35
        //   708: getstatic       me/frep/vulcan/spigot/Vulcan_D.POWDER_SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   711: aastore        
        //   712: dup            
        //   713: bipush          36
        //   715: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   718: aastore        
        //   719: dup            
        //   720: bipush          37
        //   722: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   725: aastore        
        //   726: dup            
        //   727: bipush          38
        //   729: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   732: aastore        
        //   733: dup            
        //   734: bipush          39
        //   736: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   739: aastore        
        //   740: dup            
        //   741: bipush          40
        //   743: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   746: aastore        
        //   747: dup            
        //   748: bipush          41
        //   750: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   753: aastore        
        //   754: dup            
        //   755: bipush          42
        //   757: getstatic       me/frep/vulcan/spigot/Vulcan_D.SIGN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   760: aastore        
        //   761: lload           11
        //   763: iconst_2       
        //   764: anewarray       Ljava/lang/Object;
        //   767: dup_x2         
        //   768: dup_x2         
        //   769: pop            
        //   770: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   773: iconst_1       
        //   774: swap           
        //   775: aastore        
        //   776: dup_x1         
        //   777: swap           
        //   778: iconst_0       
        //   779: swap           
        //   780: aastore        
        //   781: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_H:([Ljava/lang/Object;)Z
        //   784: aload           15
        //   786: ifnull          1520
        //   789: ifne            1519
        //   792: goto            799
        //   795: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   798: athrow         
        //   799: aload_0        
        //   800: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   803: iconst_0       
        //   804: anewarray       Ljava/lang/Object;
        //   807: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   810: iconst_0       
        //   811: anewarray       Ljava/lang/Object;
        //   814: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   817: aload           15
        //   819: ifnull          1520
        //   822: goto            829
        //   825: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   828: athrow         
        //   829: ifne            1519
        //   832: goto            839
        //   835: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   838: athrow         
        //   839: aload_0        
        //   840: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   843: iconst_0       
        //   844: anewarray       Ljava/lang/Object;
        //   847: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   850: iconst_0       
        //   851: anewarray       Ljava/lang/Object;
        //   854: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   857: aload           15
        //   859: ifnull          1520
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: ifne            1519
        //   872: goto            879
        //   875: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   878: athrow         
        //   879: aload_0        
        //   880: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   883: iconst_0       
        //   884: anewarray       Ljava/lang/Object;
        //   887: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   890: iconst_0       
        //   891: anewarray       Ljava/lang/Object;
        //   894: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //   897: aload           15
        //   899: ifnull          1520
        //   902: goto            909
        //   905: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   908: athrow         
        //   909: ifne            1519
        //   912: goto            919
        //   915: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   918: athrow         
        //   919: aload_0        
        //   920: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   923: iconst_0       
        //   924: anewarray       Ljava/lang/Object;
        //   927: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   930: iconst_0       
        //   931: anewarray       Ljava/lang/Object;
        //   934: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //   937: aload           15
        //   939: ifnull          1520
        //   942: goto            949
        //   945: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   948: athrow         
        //   949: ifne            1519
        //   952: goto            959
        //   955: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   958: athrow         
        //   959: aload_0        
        //   960: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   963: iconst_0       
        //   964: anewarray       Ljava/lang/Object;
        //   967: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   970: iconst_0       
        //   971: anewarray       Ljava/lang/Object;
        //   974: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   977: aload           15
        //   979: ifnull          1520
        //   982: goto            989
        //   985: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   988: athrow         
        //   989: ifne            1519
        //   992: goto            999
        //   995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   998: athrow         
        //   999: aload_0        
        //  1000: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1003: iconst_0       
        //  1004: anewarray       Ljava/lang/Object;
        //  1007: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1010: iconst_0       
        //  1011: anewarray       Ljava/lang/Object;
        //  1014: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yi:([Ljava/lang/Object;)Z
        //  1017: aload           15
        //  1019: ifnull          1520
        //  1022: goto            1029
        //  1025: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1028: athrow         
        //  1029: ifne            1519
        //  1032: goto            1039
        //  1035: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1038: athrow         
        //  1039: aload_0        
        //  1040: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1043: iconst_0       
        //  1044: anewarray       Ljava/lang/Object;
        //  1047: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1050: iconst_0       
        //  1051: anewarray       Ljava/lang/Object;
        //  1054: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1057: aload           15
        //  1059: ifnull          1520
        //  1062: goto            1069
        //  1065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1068: athrow         
        //  1069: ifne            1519
        //  1072: goto            1079
        //  1075: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1078: athrow         
        //  1079: aload_0        
        //  1080: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1083: iconst_0       
        //  1084: anewarray       Ljava/lang/Object;
        //  1087: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1090: iconst_0       
        //  1091: anewarray       Ljava/lang/Object;
        //  1094: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //  1097: aload           15
        //  1099: ifnull          1520
        //  1102: goto            1109
        //  1105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1108: athrow         
        //  1109: ifne            1519
        //  1112: goto            1119
        //  1115: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1118: athrow         
        //  1119: aload_0        
        //  1120: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1123: iconst_0       
        //  1124: anewarray       Ljava/lang/Object;
        //  1127: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1130: iconst_0       
        //  1131: anewarray       Ljava/lang/Object;
        //  1134: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1137: aload           15
        //  1139: ifnull          1520
        //  1142: goto            1149
        //  1145: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1148: athrow         
        //  1149: ifne            1519
        //  1152: goto            1159
        //  1155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1158: athrow         
        //  1159: aload_0        
        //  1160: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1163: iconst_0       
        //  1164: anewarray       Ljava/lang/Object;
        //  1167: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1170: iconst_0       
        //  1171: anewarray       Ljava/lang/Object;
        //  1174: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)Z
        //  1177: aload           15
        //  1179: ifnull          1520
        //  1182: goto            1189
        //  1185: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1188: athrow         
        //  1189: ifne            1519
        //  1192: goto            1199
        //  1195: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1198: athrow         
        //  1199: aload_0        
        //  1200: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1203: iconst_0       
        //  1204: anewarray       Ljava/lang/Object;
        //  1207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1210: iconst_0       
        //  1211: anewarray       Ljava/lang/Object;
        //  1214: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1217: aload           15
        //  1219: ifnull          1520
        //  1222: goto            1229
        //  1225: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1228: athrow         
        //  1229: ifne            1519
        //  1232: goto            1239
        //  1235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1238: athrow         
        //  1239: aload_0        
        //  1240: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1243: iconst_0       
        //  1244: anewarray       Ljava/lang/Object;
        //  1247: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1250: iconst_0       
        //  1251: anewarray       Ljava/lang/Object;
        //  1254: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1257: aload           15
        //  1259: ifnull          1520
        //  1262: goto            1269
        //  1265: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1268: athrow         
        //  1269: ifne            1519
        //  1272: goto            1279
        //  1275: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1278: athrow         
        //  1279: aload_0        
        //  1280: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1283: iconst_0       
        //  1284: anewarray       Ljava/lang/Object;
        //  1287: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1290: iconst_0       
        //  1291: anewarray       Ljava/lang/Object;
        //  1294: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //  1297: aload           15
        //  1299: ifnull          1520
        //  1302: goto            1309
        //  1305: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1308: athrow         
        //  1309: ifne            1519
        //  1312: goto            1319
        //  1315: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1318: athrow         
        //  1319: aload_0        
        //  1320: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1323: iconst_0       
        //  1324: anewarray       Ljava/lang/Object;
        //  1327: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1330: iconst_0       
        //  1331: anewarray       Ljava/lang/Object;
        //  1334: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yP:([Ljava/lang/Object;)Z
        //  1337: aload           15
        //  1339: ifnull          1520
        //  1342: goto            1349
        //  1345: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1348: athrow         
        //  1349: ifne            1519
        //  1352: goto            1359
        //  1355: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1358: athrow         
        //  1359: aload_0        
        //  1360: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1363: iconst_0       
        //  1364: anewarray       Ljava/lang/Object;
        //  1367: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1370: iconst_0       
        //  1371: anewarray       Ljava/lang/Object;
        //  1374: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y3:([Ljava/lang/Object;)Z
        //  1377: aload           15
        //  1379: ifnull          1520
        //  1382: goto            1389
        //  1385: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1388: athrow         
        //  1389: ifne            1519
        //  1392: goto            1399
        //  1395: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1398: athrow         
        //  1399: aload_0        
        //  1400: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1403: iconst_0       
        //  1404: anewarray       Ljava/lang/Object;
        //  1407: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1410: iconst_0       
        //  1411: anewarray       Ljava/lang/Object;
        //  1414: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1417: aload           15
        //  1419: ifnull          1520
        //  1422: goto            1429
        //  1425: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1428: athrow         
        //  1429: ifne            1519
        //  1432: goto            1439
        //  1435: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1438: athrow         
        //  1439: aload_0        
        //  1440: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1443: iconst_0       
        //  1444: anewarray       Ljava/lang/Object;
        //  1447: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1450: iconst_0       
        //  1451: anewarray       Ljava/lang/Object;
        //  1454: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yN:([Ljava/lang/Object;)Z
        //  1457: aload           15
        //  1459: ifnull          1520
        //  1462: goto            1469
        //  1465: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1468: athrow         
        //  1469: ifne            1519
        //  1472: goto            1479
        //  1475: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1478: athrow         
        //  1479: aload_0        
        //  1480: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1483: iconst_0       
        //  1484: anewarray       Ljava/lang/Object;
        //  1487: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1490: iconst_0       
        //  1491: anewarray       Ljava/lang/Object;
        //  1494: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y1:([Ljava/lang/Object;)Z
        //  1497: aload           15
        //  1499: ifnull          1520
        //  1502: goto            1509
        //  1505: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1508: athrow         
        //  1509: ifeq            1523
        //  1512: goto            1519
        //  1515: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1518: athrow         
        //  1519: iconst_1       
        //  1520: goto            1524
        //  1523: iconst_0       
        //  1524: istore          27
        //  1526: aload_0        
        //  1527: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1530: iconst_0       
        //  1531: anewarray       Ljava/lang/Object;
        //  1534: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1537: iconst_0       
        //  1538: anewarray       Ljava/lang/Object;
        //  1541: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //  1544: dstore          28
        //  1546: aload_0        
        //  1547: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1550: iconst_0       
        //  1551: anewarray       Ljava/lang/Object;
        //  1554: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1557: lload           5
        //  1559: iconst_1       
        //  1560: anewarray       Ljava/lang/Object;
        //  1563: dup_x2         
        //  1564: dup_x2         
        //  1565: pop            
        //  1566: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1569: iconst_0       
        //  1570: swap           
        //  1571: aastore        
        //  1572: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Z
        //  1575: istore          30
        //  1577: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_A:Z
        //  1580: aload           15
        //  1582: ifnull          1780
        //  1585: ifeq            1756
        //  1588: goto            1595
        //  1591: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1594: athrow         
        //  1595: dload           28
        //  1597: ldc2_w          0.15
        //  1600: dcmpg          
        //  1601: aload           15
        //  1603: ifnull          1780
        //  1606: goto            1613
        //  1609: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1612: athrow         
        //  1613: ifge            1756
        //  1616: goto            1623
        //  1619: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1622: athrow         
        //  1623: iload           30
        //  1625: lload_3        
        //  1626: lconst_0       
        //  1627: lcmp           
        //  1628: iflt            1780
        //  1631: aload           15
        //  1633: ifnull          1780
        //  1636: goto            1643
        //  1639: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1642: athrow         
        //  1643: ifeq            1756
        //  1646: goto            1653
        //  1649: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1652: athrow         
        //  1653: getstatic       me/frep/vulcan/spigot/Vulcan__C.Vulcan_H:Ljava/util/List;
        //  1656: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  1661: astore          31
        //  1663: aload           31
        //  1665: invokeinterface java/util/Iterator.hasNext:()Z
        //  1670: ifeq            1756
        //  1673: aload           31
        //  1675: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1680: checkcast       Ljava/lang/Double;
        //  1683: invokevirtual   java/lang/Double.doubleValue:()D
        //  1686: dstore          32
        //  1688: dload           17
        //  1690: invokestatic    java/lang/Math.abs:(D)D
        //  1693: dconst_0       
        //  1694: dcmpl          
        //  1695: aload           15
        //  1697: lload_3        
        //  1698: lconst_0       
        //  1699: lcmp           
        //  1700: iflt            1708
        //  1703: ifnull          1780
        //  1706: aload           15
        //  1708: ifnull          1747
        //  1711: goto            1718
        //  1714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1717: athrow         
        //  1718: ifle            1751
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: dload           17
        //  1730: dload           32
        //  1732: dsub           
        //  1733: invokestatic    java/lang/Math.abs:(D)D
        //  1736: ldc2_w          0.01
        //  1739: dcmpg          
        //  1740: goto            1747
        //  1743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1746: athrow         
        //  1747: ifge            1751
        //  1750: return         
        //  1751: aload           15
        //  1753: ifnonnull       1663
        //  1756: lload_3        
        //  1757: lconst_0       
        //  1758: lcmp           
        //  1759: ifle            1827
        //  1762: aload_0        
        //  1763: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1766: iconst_0       
        //  1767: anewarray       Ljava/lang/Object;
        //  1770: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1773: iconst_0       
        //  1774: anewarray       Ljava/lang/Object;
        //  1777: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //  1780: bipush          20
        //  1782: aload           15
        //  1784: ifnull          1820
        //  1787: if_icmpge       1827
        //  1790: goto            1797
        //  1793: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1796: athrow         
        //  1797: iload           16
        //  1799: aload           15
        //  1801: ifnull          1824
        //  1804: goto            1811
        //  1807: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1810: athrow         
        //  1811: bipush          20
        //  1813: goto            1820
        //  1816: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1819: athrow         
        //  1820: if_icmpge       1827
        //  1823: iconst_1       
        //  1824: goto            1828
        //  1827: iconst_0       
        //  1828: istore          31
        //  1830: bipush          7
        //  1832: istore          32
        //  1834: aload_0        
        //  1835: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1838: iconst_0       
        //  1839: anewarray       Ljava/lang/Object;
        //  1842: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1845: iconst_0       
        //  1846: anewarray       Ljava/lang/Object;
        //  1849: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //  1852: lload_3        
        //  1853: lconst_0       
        //  1854: lcmp           
        //  1855: iflt            1914
        //  1858: aload           15
        //  1860: ifnull          1914
        //  1863: ifeq            1896
        //  1866: goto            1873
        //  1869: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1872: athrow         
        //  1873: iload           32
        //  1875: aload_0        
        //  1876: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1879: iconst_0       
        //  1880: anewarray       Ljava/lang/Object;
        //  1883: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1886: iconst_0       
        //  1887: anewarray       Ljava/lang/Object;
        //  1890: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //  1893: iadd           
        //  1894: istore          32
        //  1896: aload_0        
        //  1897: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1900: iconst_0       
        //  1901: anewarray       Ljava/lang/Object;
        //  1904: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1907: iconst_0       
        //  1908: anewarray       Ljava/lang/Object;
        //  1911: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_R:([Ljava/lang/Object;)I
        //  1914: bipush          15
        //  1916: lload_3        
        //  1917: lconst_0       
        //  1918: lcmp           
        //  1919: iflt            1962
        //  1922: aload           15
        //  1924: ifnull          1962
        //  1927: if_icmpge       1940
        //  1930: goto            1937
        //  1933: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1936: athrow         
        //  1937: iinc            32, 7
        //  1940: iload           16
        //  1942: aload           15
        //  1944: lload_3        
        //  1945: lconst_0       
        //  1946: lcmp           
        //  1947: ifle            1980
        //  1950: ifnull          1978
        //  1953: iload           32
        //  1955: goto            1962
        //  1958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1961: athrow         
        //  1962: if_icmple       1997
        //  1965: dload           24
        //  1967: ldc2_w          1.0E-8
        //  1970: dcmpl          
        //  1971: goto            1978
        //  1974: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1977: athrow         
        //  1978: aload           15
        //  1980: ifnull          1994
        //  1983: ifle            1997
        //  1986: goto            1993
        //  1989: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1992: athrow         
        //  1993: iconst_1       
        //  1994: goto            1998
        //  1997: iconst_0       
        //  1998: istore          33
        //  2000: aload_0        
        //  2001: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2004: iconst_0       
        //  2005: anewarray       Ljava/lang/Object;
        //  2008: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2011: iconst_0       
        //  2012: anewarray       Ljava/lang/Object;
        //  2015: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  2018: istore          34
        //  2020: aload_0        
        //  2021: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2024: iconst_0       
        //  2025: anewarray       Ljava/lang/Object;
        //  2028: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  2031: iconst_0       
        //  2032: anewarray       Ljava/lang/Object;
        //  2035: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //  2038: lstore          35
        //  2040: iload           33
        //  2042: aload           15
        //  2044: lload_3        
        //  2045: lconst_0       
        //  2046: lcmp           
        //  2047: ifle            2067
        //  2050: ifnull          2065
        //  2053: ifeq            2288
        //  2056: goto            2063
        //  2059: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2062: athrow         
        //  2063: iload           27
        //  2065: aload           15
        //  2067: lload_3        
        //  2068: lconst_0       
        //  2069: lcmp           
        //  2070: iflt            2090
        //  2073: ifnull          2088
        //  2076: ifne            2288
        //  2079: goto            2086
        //  2082: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2085: athrow         
        //  2086: iload           31
        //  2088: aload           15
        //  2090: lload_3        
        //  2091: lconst_0       
        //  2092: lcmp           
        //  2093: ifle            2113
        //  2096: ifnull          2111
        //  2099: ifne            2288
        //  2102: goto            2109
        //  2105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2108: athrow         
        //  2109: iload           26
        //  2111: aload           15
        //  2113: ifnull          2175
        //  2116: ifne            2288
        //  2119: goto            2126
        //  2122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2125: athrow         
        //  2126: aload_0        
        //  2127: aload           15
        //  2129: lload_3        
        //  2130: lconst_0       
        //  2131: lcmp           
        //  2132: iflt            2274
        //  2135: ifnull          2179
        //  2138: goto            2145
        //  2141: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2144: athrow         
        //  2145: lload           13
        //  2147: iconst_1       
        //  2148: anewarray       Ljava/lang/Object;
        //  2151: dup_x2         
        //  2152: dup_x2         
        //  2153: pop            
        //  2154: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2157: iconst_0       
        //  2158: swap           
        //  2159: aastore        
        //  2160: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  2163: aload_0        
        //  2164: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_A:D
        //  2167: dcmpl          
        //  2168: goto            2175
        //  2171: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2174: athrow         
        //  2175: ifle            2303
        //  2178: aload_0        
        //  2179: new             Ljava/lang/StringBuilder;
        //  2182: dup            
        //  2183: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2186: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.b:[Ljava/lang/String;
        //  2189: iconst_4       
        //  2190: aaload         
        //  2191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2194: dload           17
        //  2196: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2199: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.b:[Ljava/lang/String;
        //  2202: iconst_1       
        //  2203: aaload         
        //  2204: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2207: dload           24
        //  2209: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2212: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.b:[Ljava/lang/String;
        //  2215: iconst_3       
        //  2216: aaload         
        //  2217: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2220: iload           16
        //  2222: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2225: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.b:[Ljava/lang/String;
        //  2228: iconst_0       
        //  2229: aaload         
        //  2230: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2233: lload           35
        //  2235: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  2238: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.b:[Ljava/lang/String;
        //  2241: iconst_2       
        //  2242: aaload         
        //  2243: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2246: iload           34
        //  2248: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2251: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2254: lload           7
        //  2256: iconst_2       
        //  2257: anewarray       Ljava/lang/Object;
        //  2260: dup_x2         
        //  2261: dup_x2         
        //  2262: pop            
        //  2263: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2266: iconst_1       
        //  2267: swap           
        //  2268: aastore        
        //  2269: dup_x1         
        //  2270: swap           
        //  2271: iconst_0       
        //  2272: swap           
        //  2273: aastore        
        //  2274: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  2277: lload_3        
        //  2278: lconst_0       
        //  2279: lcmp           
        //  2280: ifle            2296
        //  2283: aload           15
        //  2285: ifnonnull       2303
        //  2288: aload_0        
        //  2289: iconst_0       
        //  2290: anewarray       Ljava/lang/Object;
        //  2293: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  2296: goto            2303
        //  2299: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2302: athrow         
        //  2303: return         
        //    StackMapTable: 00 BC FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 07 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 00 02 01 07 00 3D 48 07 00 18 03 54 07 00 18 43 01 4C 07 00 18 03 59 07 00 18 43 01 44 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 00 02 01 01 02 00 51 01 FF 00 41 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 00 01 07 00 18 03 40 01 02 40 01 FF 00 07 00 0E 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 00 01 07 00 18 03 FF 00 30 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 00 01 07 00 18 03 00 51 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 00 02 01 07 00 3D 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 01 50 00 11 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 42 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 00 01 07 00 18 03 4D 07 00 18 43 01 45 07 00 18 03 4F 07 00 18 43 01 45 07 00 18 03 FC 00 09 07 01 4D FF 00 2C 00 16 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 07 01 4D 03 00 02 01 07 00 3D 45 07 00 18 43 01 45 07 00 18 03 4E 07 00 18 43 01 03 F9 00 04 57 01 4C 07 00 18 03 49 07 00 18 43 01 44 07 00 18 FF 00 03 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 00 02 01 01 43 01 02 40 01 FF 00 28 00 16 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 00 01 07 00 18 03 16 51 01 52 07 00 18 03 02 51 07 00 18 FF 00 03 00 16 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 00 02 01 01 4B 07 00 18 43 01 FF 00 01 00 16 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 00 02 01 07 00 3D 48 07 00 18 03 40 01 02 40 01 FF 00 3C 00 19 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 01 01 04 00 01 07 00 18 03 41 01 FF 00 01 00 19 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 01 01 04 00 02 01 07 00 3D 4E 07 00 18 03 41 01 FF 00 01 00 19 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 01 01 04 00 02 01 07 00 3D 4E 07 00 18 03 41 01 FF 00 01 00 19 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 01 01 04 00 02 01 07 00 3D 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 5E 00 19 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 01 03 03 01 03 03 01 01 03 01 01 01 01 01 04 00 02 07 00 02 07 00 3C 0D 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    124    127    131    Ljava/lang/RuntimeException;
        //  121    139    142    146    Ljava/lang/RuntimeException;
        //  146    160    163    167    Ljava/lang/RuntimeException;
        //  157    185    188    192    Ljava/lang/RuntimeException;
        //  192    202    205    209    Ljava/lang/RuntimeException;
        //  199    232    235    239    Ljava/lang/RuntimeException;
        //  209    241    244    248    Ljava/lang/RuntimeException;
        //  312    333    336    340    Ljava/lang/RuntimeException;
        //  347    353    353    357    Ljava/lang/RuntimeException;
        //  379    403    406    410    Ljava/lang/RuntimeException;
        //  429    439    442    446    Ljava/lang/RuntimeException;
        //  434    447    450    454    Ljava/lang/RuntimeException;
        //  460    792    795    799    Ljava/lang/RuntimeException;
        //  789    822    825    829    Ljava/lang/RuntimeException;
        //  799    832    835    839    Ljava/lang/RuntimeException;
        //  829    862    865    869    Ljava/lang/RuntimeException;
        //  839    872    875    879    Ljava/lang/RuntimeException;
        //  869    902    905    909    Ljava/lang/RuntimeException;
        //  879    912    915    919    Ljava/lang/RuntimeException;
        //  909    942    945    949    Ljava/lang/RuntimeException;
        //  919    952    955    959    Ljava/lang/RuntimeException;
        //  949    982    985    989    Ljava/lang/RuntimeException;
        //  959    992    995    999    Ljava/lang/RuntimeException;
        //  989    1022   1025   1029   Ljava/lang/RuntimeException;
        //  999    1032   1035   1039   Ljava/lang/RuntimeException;
        //  1029   1062   1065   1069   Ljava/lang/RuntimeException;
        //  1039   1072   1075   1079   Ljava/lang/RuntimeException;
        //  1069   1102   1105   1109   Ljava/lang/RuntimeException;
        //  1079   1112   1115   1119   Ljava/lang/RuntimeException;
        //  1109   1142   1145   1149   Ljava/lang/RuntimeException;
        //  1119   1152   1155   1159   Ljava/lang/RuntimeException;
        //  1149   1182   1185   1189   Ljava/lang/RuntimeException;
        //  1159   1192   1195   1199   Ljava/lang/RuntimeException;
        //  1189   1222   1225   1229   Ljava/lang/RuntimeException;
        //  1199   1232   1235   1239   Ljava/lang/RuntimeException;
        //  1229   1262   1265   1269   Ljava/lang/RuntimeException;
        //  1239   1272   1275   1279   Ljava/lang/RuntimeException;
        //  1269   1302   1305   1309   Ljava/lang/RuntimeException;
        //  1279   1312   1315   1319   Ljava/lang/RuntimeException;
        //  1309   1342   1345   1349   Ljava/lang/RuntimeException;
        //  1319   1352   1355   1359   Ljava/lang/RuntimeException;
        //  1349   1382   1385   1389   Ljava/lang/RuntimeException;
        //  1359   1392   1395   1399   Ljava/lang/RuntimeException;
        //  1389   1422   1425   1429   Ljava/lang/RuntimeException;
        //  1399   1432   1435   1439   Ljava/lang/RuntimeException;
        //  1429   1462   1465   1469   Ljava/lang/RuntimeException;
        //  1439   1472   1475   1479   Ljava/lang/RuntimeException;
        //  1469   1502   1505   1509   Ljava/lang/RuntimeException;
        //  1479   1512   1515   1519   Ljava/lang/RuntimeException;
        //  1577   1588   1591   1595   Ljava/lang/RuntimeException;
        //  1585   1606   1609   1613   Ljava/lang/RuntimeException;
        //  1595   1616   1619   1623   Ljava/lang/RuntimeException;
        //  1613   1636   1639   1643   Ljava/lang/RuntimeException;
        //  1623   1646   1649   1653   Ljava/lang/RuntimeException;
        //  1688   1711   1714   1718   Ljava/lang/RuntimeException;
        //  1706   1721   1724   1728   Ljava/lang/RuntimeException;
        //  1718   1740   1743   1747   Ljava/lang/RuntimeException;
        //  1780   1790   1793   1797   Ljava/lang/RuntimeException;
        //  1787   1804   1807   1811   Ljava/lang/RuntimeException;
        //  1797   1813   1816   1820   Ljava/lang/RuntimeException;
        //  1834   1866   1869   1873   Ljava/lang/RuntimeException;
        //  1914   1930   1933   1937   Ljava/lang/RuntimeException;
        //  1940   1955   1958   1962   Ljava/lang/RuntimeException;
        //  1962   1971   1974   1978   Ljava/lang/RuntimeException;
        //  1978   1986   1989   1993   Ljava/lang/RuntimeException;
        //  2040   2056   2059   2063   Ljava/lang/RuntimeException;
        //  2065   2079   2082   2086   Ljava/lang/RuntimeException;
        //  2088   2102   2105   2109   Ljava/lang/RuntimeException;
        //  2111   2119   2122   2126   Ljava/lang/RuntimeException;
        //  2116   2138   2141   2145   Ljava/lang/RuntimeException;
        //  2126   2168   2171   2175   Ljava/lang/RuntimeException;
        //  2179   2296   2299   2303   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0209:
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
        int n2 = (s = "\u0010s\\:)\fW\f\u0010sP0.\u0010\u0018UyZ3u\u0004\u0010cIk").length();
        int n3 = 7;
        int n4 = -1;
    Label_0023:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 93));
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
                                    case 0 -> 109;
                                    case 1 -> 74;
                                    case 2 -> 100;
                                    case 3 -> 11;
                                    case 4 -> 21;
                                    case 5 -> 40;
                                    default -> 55;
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
                                continue Label_0023;
                            }
                            n2 = (s = "c\u0010#FPu$\u0007'\u0001&QZ_$").length();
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
                            break Label_0023;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 46)));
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
