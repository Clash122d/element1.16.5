// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.flight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Flight", type = 'D', complexType = "Glide", description = "Invalid Y-Axis movement.")
public class FlightD extends AbstractCheck
{
    private static final String[] b;
    
    public FlightD(final Vulcan_eR vulcan_eR) {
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
        //    78: ifeq            1981
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            141
        //   111: ifnull          139
        //   114: ifne            1981
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_n:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           13
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            165
        //   147: ifnull          163
        //   150: ifne            1981
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qd:Z
        //   163: aload           13
        //   165: ifnull          317
        //   168: ifeq            299
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   196: aload           13
        //   198: ifnull          317
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: ifeq            299
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   236: aload           13
        //   238: ifnull          317
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: ifeq            299
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   276: aload           13
        //   278: ifnull          317
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: ifeq            299
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: return         
        //   299: aload_0        
        //   300: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   310: iconst_0       
        //   311: anewarray       Ljava/lang/Object;
        //   314: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_He:([Ljava/lang/Object;)I
        //   317: istore          14
        //   319: aload_0        
        //   320: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   323: iconst_0       
        //   324: anewarray       Ljava/lang/Object;
        //   327: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   330: iconst_0       
        //   331: anewarray       Ljava/lang/Object;
        //   334: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   337: dstore          15
        //   339: aload_0        
        //   340: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   343: iconst_0       
        //   344: anewarray       Ljava/lang/Object;
        //   347: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_td:([Ljava/lang/Object;)I
        //   357: aload           13
        //   359: lload_3        
        //   360: lconst_0       
        //   361: lcmp           
        //   362: ifle            398
        //   365: ifnull          396
        //   368: sipush          200
        //   371: if_icmpge       386
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: return         
        //   382: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   385: athrow         
        //   386: dload           15
        //   388: ldc2_w          0.09800000190734881
        //   391: dadd           
        //   392: ldc2_w          0.001
        //   395: dcmpg          
        //   396: aload           13
        //   398: lload_3        
        //   399: lconst_0       
        //   400: lcmp           
        //   401: ifle            438
        //   404: ifnull          436
        //   407: ifgt            418
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: return         
        //   418: aload_0        
        //   419: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   422: iconst_0       
        //   423: anewarray       Ljava/lang/Object;
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   429: iconst_0       
        //   430: anewarray       Ljava/lang/Object;
        //   433: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   436: aload           13
        //   438: ifnull          461
        //   441: bipush          100
        //   443: if_icmpge       464
        //   446: goto            453
        //   449: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: iconst_1       
        //   454: goto            461
        //   457: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   460: athrow         
        //   461: goto            465
        //   464: iconst_0       
        //   465: istore          17
        //   467: aload_0        
        //   468: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   471: iconst_0       
        //   472: anewarray       Ljava/lang/Object;
        //   475: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   478: iconst_0       
        //   479: anewarray       Ljava/lang/Object;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)I
        //   485: bipush          40
        //   487: aload           13
        //   489: ifnull          525
        //   492: if_icmpge       532
        //   495: goto            502
        //   498: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   501: athrow         
        //   502: iload           14
        //   504: aload           13
        //   506: ifnull          529
        //   509: goto            516
        //   512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   515: athrow         
        //   516: bipush          30
        //   518: goto            525
        //   521: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   524: athrow         
        //   525: if_icmpge       532
        //   528: iconst_1       
        //   529: goto            533
        //   532: iconst_0       
        //   533: istore          18
        //   535: aload_0        
        //   536: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   539: iconst_0       
        //   540: anewarray       Ljava/lang/Object;
        //   543: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   546: iconst_0       
        //   547: anewarray       Ljava/lang/Object;
        //   550: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   553: aload           13
        //   555: ifnull          578
        //   558: bipush          30
        //   560: if_icmpge       581
        //   563: goto            570
        //   566: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   569: athrow         
        //   570: iconst_1       
        //   571: goto            578
        //   574: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   577: athrow         
        //   578: goto            582
        //   581: iconst_0       
        //   582: istore          19
        //   584: aload_0        
        //   585: bipush          32
        //   587: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   590: dup            
        //   591: iconst_0       
        //   592: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   595: aastore        
        //   596: dup            
        //   597: iconst_1       
        //   598: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   601: aastore        
        //   602: dup            
        //   603: iconst_2       
        //   604: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   607: aastore        
        //   608: dup            
        //   609: iconst_3       
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   613: aastore        
        //   614: dup            
        //   615: iconst_4       
        //   616: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   619: aastore        
        //   620: dup            
        //   621: iconst_5       
        //   622: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   625: aastore        
        //   626: dup            
        //   627: bipush          6
        //   629: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   632: aastore        
        //   633: dup            
        //   634: bipush          7
        //   636: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   639: aastore        
        //   640: dup            
        //   641: bipush          8
        //   643: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   646: aastore        
        //   647: dup            
        //   648: bipush          9
        //   650: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   653: aastore        
        //   654: dup            
        //   655: bipush          10
        //   657: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   660: aastore        
        //   661: dup            
        //   662: bipush          11
        //   664: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   667: aastore        
        //   668: dup            
        //   669: bipush          12
        //   671: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   674: aastore        
        //   675: dup            
        //   676: bipush          13
        //   678: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   681: aastore        
        //   682: dup            
        //   683: bipush          14
        //   685: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING_TEST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   688: aastore        
        //   689: dup            
        //   690: bipush          15
        //   692: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   695: aastore        
        //   696: dup            
        //   697: bipush          16
        //   699: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   702: aastore        
        //   703: dup            
        //   704: bipush          17
        //   706: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND_MODERN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   709: aastore        
        //   710: dup            
        //   711: bipush          18
        //   713: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   716: aastore        
        //   717: dup            
        //   718: bipush          19
        //   720: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   723: aastore        
        //   724: dup            
        //   725: bipush          20
        //   727: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   730: aastore        
        //   731: dup            
        //   732: bipush          21
        //   734: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   737: aastore        
        //   738: dup            
        //   739: bipush          22
        //   741: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   744: aastore        
        //   745: dup            
        //   746: bipush          23
        //   748: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   751: aastore        
        //   752: dup            
        //   753: bipush          24
        //   755: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   758: aastore        
        //   759: dup            
        //   760: bipush          25
        //   762: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   765: aastore        
        //   766: dup            
        //   767: bipush          26
        //   769: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   772: aastore        
        //   773: dup            
        //   774: bipush          27
        //   776: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   779: aastore        
        //   780: dup            
        //   781: bipush          28
        //   783: getstatic       me/frep/vulcan/spigot/Vulcan_D.RESPAWN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   786: aastore        
        //   787: dup            
        //   788: bipush          29
        //   790: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   793: aastore        
        //   794: dup            
        //   795: bipush          30
        //   797: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   800: aastore        
        //   801: dup            
        //   802: bipush          31
        //   804: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   807: aastore        
        //   808: lload           9
        //   810: iconst_2       
        //   811: anewarray       Ljava/lang/Object;
        //   814: dup_x2         
        //   815: dup_x2         
        //   816: pop            
        //   817: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   820: iconst_1       
        //   821: swap           
        //   822: aastore        
        //   823: dup_x1         
        //   824: swap           
        //   825: iconst_0       
        //   826: swap           
        //   827: aastore        
        //   828: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_H:([Ljava/lang/Object;)Z
        //   831: aload           13
        //   833: ifnull          1527
        //   836: ifne            1526
        //   839: goto            846
        //   842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   845: athrow         
        //   846: aload_0        
        //   847: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   850: iconst_0       
        //   851: anewarray       Ljava/lang/Object;
        //   854: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   857: iconst_0       
        //   858: anewarray       Ljava/lang/Object;
        //   861: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   864: aload           13
        //   866: ifnull          1527
        //   869: goto            876
        //   872: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   875: athrow         
        //   876: ifne            1526
        //   879: goto            886
        //   882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: aload_0        
        //   887: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   890: iconst_0       
        //   891: anewarray       Ljava/lang/Object;
        //   894: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   897: iconst_0       
        //   898: anewarray       Ljava/lang/Object;
        //   901: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   904: aload           13
        //   906: ifnull          1527
        //   909: goto            916
        //   912: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   915: athrow         
        //   916: ifne            1526
        //   919: goto            926
        //   922: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: aload_0        
        //   927: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   930: iconst_0       
        //   931: anewarray       Ljava/lang/Object;
        //   934: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   937: iconst_0       
        //   938: anewarray       Ljava/lang/Object;
        //   941: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //   944: aload           13
        //   946: ifnull          1527
        //   949: goto            956
        //   952: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   955: athrow         
        //   956: ifne            1526
        //   959: goto            966
        //   962: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   965: athrow         
        //   966: aload_0        
        //   967: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   970: iconst_0       
        //   971: anewarray       Ljava/lang/Object;
        //   974: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   977: iconst_0       
        //   978: anewarray       Ljava/lang/Object;
        //   981: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //   984: aload           13
        //   986: ifnull          1527
        //   989: goto            996
        //   992: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   995: athrow         
        //   996: ifne            1526
        //   999: goto            1006
        //  1002: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1005: athrow         
        //  1006: aload_0        
        //  1007: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1010: iconst_0       
        //  1011: anewarray       Ljava/lang/Object;
        //  1014: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1017: iconst_0       
        //  1018: anewarray       Ljava/lang/Object;
        //  1021: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //  1024: aload           13
        //  1026: ifnull          1527
        //  1029: goto            1036
        //  1032: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1035: athrow         
        //  1036: ifne            1526
        //  1039: goto            1046
        //  1042: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1045: athrow         
        //  1046: aload_0        
        //  1047: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1050: iconst_0       
        //  1051: anewarray       Ljava/lang/Object;
        //  1054: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1057: iconst_0       
        //  1058: anewarray       Ljava/lang/Object;
        //  1061: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yi:([Ljava/lang/Object;)Z
        //  1064: aload           13
        //  1066: ifnull          1527
        //  1069: goto            1076
        //  1072: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1075: athrow         
        //  1076: ifne            1526
        //  1079: goto            1086
        //  1082: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1085: athrow         
        //  1086: aload_0        
        //  1087: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1090: iconst_0       
        //  1091: anewarray       Ljava/lang/Object;
        //  1094: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1097: iconst_0       
        //  1098: anewarray       Ljava/lang/Object;
        //  1101: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1104: aload           13
        //  1106: ifnull          1527
        //  1109: goto            1116
        //  1112: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1115: athrow         
        //  1116: ifne            1526
        //  1119: goto            1126
        //  1122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1125: athrow         
        //  1126: aload_0        
        //  1127: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1130: iconst_0       
        //  1131: anewarray       Ljava/lang/Object;
        //  1134: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1137: iconst_0       
        //  1138: anewarray       Ljava/lang/Object;
        //  1141: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //  1144: aload           13
        //  1146: ifnull          1527
        //  1149: goto            1156
        //  1152: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1155: athrow         
        //  1156: ifne            1526
        //  1159: goto            1166
        //  1162: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1165: athrow         
        //  1166: aload_0        
        //  1167: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1170: iconst_0       
        //  1171: anewarray       Ljava/lang/Object;
        //  1174: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1177: iconst_0       
        //  1178: anewarray       Ljava/lang/Object;
        //  1181: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1184: aload           13
        //  1186: ifnull          1527
        //  1189: goto            1196
        //  1192: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1195: athrow         
        //  1196: ifne            1526
        //  1199: goto            1206
        //  1202: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1205: athrow         
        //  1206: aload_0        
        //  1207: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1210: iconst_0       
        //  1211: anewarray       Ljava/lang/Object;
        //  1214: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1217: iconst_0       
        //  1218: anewarray       Ljava/lang/Object;
        //  1221: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)Z
        //  1224: aload           13
        //  1226: ifnull          1527
        //  1229: goto            1236
        //  1232: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1235: athrow         
        //  1236: ifne            1526
        //  1239: goto            1246
        //  1242: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1245: athrow         
        //  1246: aload_0        
        //  1247: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1250: iconst_0       
        //  1251: anewarray       Ljava/lang/Object;
        //  1254: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1257: iconst_0       
        //  1258: anewarray       Ljava/lang/Object;
        //  1261: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1264: aload           13
        //  1266: ifnull          1527
        //  1269: goto            1276
        //  1272: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1275: athrow         
        //  1276: ifne            1526
        //  1279: goto            1286
        //  1282: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1285: athrow         
        //  1286: aload_0        
        //  1287: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1290: iconst_0       
        //  1291: anewarray       Ljava/lang/Object;
        //  1294: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1297: iconst_0       
        //  1298: anewarray       Ljava/lang/Object;
        //  1301: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1304: aload           13
        //  1306: ifnull          1527
        //  1309: goto            1316
        //  1312: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1315: athrow         
        //  1316: ifne            1526
        //  1319: goto            1326
        //  1322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1325: athrow         
        //  1326: aload_0        
        //  1327: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1330: iconst_0       
        //  1331: anewarray       Ljava/lang/Object;
        //  1334: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1337: iconst_0       
        //  1338: anewarray       Ljava/lang/Object;
        //  1341: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //  1344: aload           13
        //  1346: ifnull          1527
        //  1349: goto            1356
        //  1352: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1355: athrow         
        //  1356: ifne            1526
        //  1359: goto            1366
        //  1362: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1365: athrow         
        //  1366: aload_0        
        //  1367: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1370: iconst_0       
        //  1371: anewarray       Ljava/lang/Object;
        //  1374: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1377: iconst_0       
        //  1378: anewarray       Ljava/lang/Object;
        //  1381: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yP:([Ljava/lang/Object;)Z
        //  1384: aload           13
        //  1386: ifnull          1527
        //  1389: goto            1396
        //  1392: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1395: athrow         
        //  1396: ifne            1526
        //  1399: goto            1406
        //  1402: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1405: athrow         
        //  1406: aload_0        
        //  1407: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1410: iconst_0       
        //  1411: anewarray       Ljava/lang/Object;
        //  1414: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1417: iconst_0       
        //  1418: anewarray       Ljava/lang/Object;
        //  1421: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y3:([Ljava/lang/Object;)Z
        //  1424: aload           13
        //  1426: ifnull          1527
        //  1429: goto            1436
        //  1432: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1435: athrow         
        //  1436: ifne            1526
        //  1439: goto            1446
        //  1442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1445: athrow         
        //  1446: aload_0        
        //  1447: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1450: iconst_0       
        //  1451: anewarray       Ljava/lang/Object;
        //  1454: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1457: iconst_0       
        //  1458: anewarray       Ljava/lang/Object;
        //  1461: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1464: aload           13
        //  1466: ifnull          1527
        //  1469: goto            1476
        //  1472: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1475: athrow         
        //  1476: ifne            1526
        //  1479: goto            1486
        //  1482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1485: athrow         
        //  1486: aload_0        
        //  1487: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1490: iconst_0       
        //  1491: anewarray       Ljava/lang/Object;
        //  1494: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1497: iconst_0       
        //  1498: anewarray       Ljava/lang/Object;
        //  1501: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y1:([Ljava/lang/Object;)Z
        //  1504: aload           13
        //  1506: ifnull          1527
        //  1509: goto            1516
        //  1512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1515: athrow         
        //  1516: ifeq            1530
        //  1519: goto            1526
        //  1522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1525: athrow         
        //  1526: iconst_1       
        //  1527: goto            1531
        //  1530: iconst_0       
        //  1531: istore          20
        //  1533: bipush          18
        //  1535: istore          21
        //  1537: aload_0        
        //  1538: aload           13
        //  1540: lload_3        
        //  1541: lconst_0       
        //  1542: lcmp           
        //  1543: ifle            1585
        //  1546: ifnull          1609
        //  1549: iconst_2       
        //  1550: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1553: dup            
        //  1554: iconst_0       
        //  1555: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1558: aastore        
        //  1559: dup            
        //  1560: iconst_1       
        //  1561: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1564: aastore        
        //  1565: lload           9
        //  1567: iconst_2       
        //  1568: anewarray       Ljava/lang/Object;
        //  1571: dup_x2         
        //  1572: dup_x2         
        //  1573: pop            
        //  1574: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1577: iconst_1       
        //  1578: swap           
        //  1579: aastore        
        //  1580: dup_x1         
        //  1581: swap           
        //  1582: iconst_0       
        //  1583: swap           
        //  1584: aastore        
        //  1585: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_H:([Ljava/lang/Object;)Z
        //  1588: ifeq            1608
        //  1591: goto            1598
        //  1594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1597: athrow         
        //  1598: iinc            21, 30
        //  1601: goto            1608
        //  1604: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1607: athrow         
        //  1608: aload_0        
        //  1609: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1612: iconst_0       
        //  1613: anewarray       Ljava/lang/Object;
        //  1616: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1619: iconst_0       
        //  1620: anewarray       Ljava/lang/Object;
        //  1623: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //  1626: lstore          22
        //  1628: iload           14
        //  1630: aload           13
        //  1632: lload_3        
        //  1633: lconst_0       
        //  1634: lcmp           
        //  1635: ifle            1668
        //  1638: ifnull          1666
        //  1641: iload           21
        //  1643: if_icmple       1685
        //  1646: goto            1653
        //  1649: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1652: athrow         
        //  1653: dload           15
        //  1655: ldc2_w          -0.5
        //  1658: dcmpl          
        //  1659: goto            1666
        //  1662: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1665: athrow         
        //  1666: aload           13
        //  1668: ifnull          1682
        //  1671: ifle            1685
        //  1674: goto            1681
        //  1677: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1680: athrow         
        //  1681: iconst_1       
        //  1682: goto            1686
        //  1685: iconst_0       
        //  1686: istore          24
        //  1688: aload_0        
        //  1689: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1692: iconst_0       
        //  1693: anewarray       Ljava/lang/Object;
        //  1696: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1699: iconst_0       
        //  1700: anewarray       Ljava/lang/Object;
        //  1703: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1706: istore          25
        //  1708: iload           24
        //  1710: aload           13
        //  1712: lload_3        
        //  1713: lconst_0       
        //  1714: lcmp           
        //  1715: ifle            1735
        //  1718: ifnull          1733
        //  1721: ifeq            1966
        //  1724: goto            1731
        //  1727: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1730: athrow         
        //  1731: iload           20
        //  1733: aload           13
        //  1735: lload_3        
        //  1736: lconst_0       
        //  1737: lcmp           
        //  1738: ifle            1758
        //  1741: ifnull          1756
        //  1744: ifne            1966
        //  1747: goto            1754
        //  1750: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1753: athrow         
        //  1754: iload           18
        //  1756: aload           13
        //  1758: lload_3        
        //  1759: lconst_0       
        //  1760: lcmp           
        //  1761: ifle            1781
        //  1764: ifnull          1779
        //  1767: ifne            1966
        //  1770: goto            1777
        //  1773: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1776: athrow         
        //  1777: iload           17
        //  1779: aload           13
        //  1781: lload_3        
        //  1782: lconst_0       
        //  1783: lcmp           
        //  1784: iflt            1804
        //  1787: ifnull          1802
        //  1790: ifne            1966
        //  1793: goto            1800
        //  1796: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1799: athrow         
        //  1800: iload           19
        //  1802: aload           13
        //  1804: ifnull          1866
        //  1807: ifne            1966
        //  1810: goto            1817
        //  1813: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1816: athrow         
        //  1817: aload_0        
        //  1818: aload           13
        //  1820: lload_3        
        //  1821: lconst_0       
        //  1822: lcmp           
        //  1823: ifle            1952
        //  1826: ifnull          1870
        //  1829: goto            1836
        //  1832: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1835: athrow         
        //  1836: lload           11
        //  1838: iconst_1       
        //  1839: anewarray       Ljava/lang/Object;
        //  1842: dup_x2         
        //  1843: dup_x2         
        //  1844: pop            
        //  1845: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1848: iconst_0       
        //  1849: swap           
        //  1850: aastore        
        //  1851: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_p:([Ljava/lang/Object;)D
        //  1854: aload_0        
        //  1855: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_A:D
        //  1858: dcmpl          
        //  1859: goto            1866
        //  1862: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1865: athrow         
        //  1866: ifle            1981
        //  1869: aload_0        
        //  1870: new             Ljava/lang/StringBuilder;
        //  1873: dup            
        //  1874: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1877: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.b:[Ljava/lang/String;
        //  1880: iconst_3       
        //  1881: aaload         
        //  1882: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1885: dload           15
        //  1887: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1890: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.b:[Ljava/lang/String;
        //  1893: iconst_0       
        //  1894: aaload         
        //  1895: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1898: iload           14
        //  1900: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1903: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.b:[Ljava/lang/String;
        //  1906: iconst_1       
        //  1907: aaload         
        //  1908: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1911: lload           22
        //  1913: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1916: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.b:[Ljava/lang/String;
        //  1919: iconst_2       
        //  1920: aaload         
        //  1921: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1924: iload           25
        //  1926: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1929: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1932: lload           5
        //  1934: iconst_2       
        //  1935: anewarray       Ljava/lang/Object;
        //  1938: dup_x2         
        //  1939: dup_x2         
        //  1940: pop            
        //  1941: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1944: iconst_1       
        //  1945: swap           
        //  1946: aastore        
        //  1947: dup_x1         
        //  1948: swap           
        //  1949: iconst_0       
        //  1950: swap           
        //  1951: aastore        
        //  1952: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_s:([Ljava/lang/Object;)V
        //  1955: lload_3        
        //  1956: lconst_0       
        //  1957: lcmp           
        //  1958: ifle            1974
        //  1961: aload           13
        //  1963: ifnonnull       1981
        //  1966: aload_0        
        //  1967: iconst_0       
        //  1968: anewarray       Ljava/lang/Object;
        //  1971: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.Vulcan_f:([Ljava/lang/Object;)V
        //  1974: goto            1981
        //  1977: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1980: athrow         
        //  1981: return         
        //    StackMapTable: 00 B2 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 4E 07 00 18 03 42 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 00 51 01 FF 00 3B 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 00 01 07 00 18 03 40 07 00 18 03 49 01 FF 00 01 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 00 02 01 07 00 3B 4E 07 00 18 03 00 51 01 FF 00 01 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 00 02 01 07 00 3B 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 01 07 00 18 03 49 07 00 18 43 01 44 07 00 18 FF 00 03 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 02 01 01 43 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 01 03 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 35 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 00 02 07 00 02 07 00 3A 48 07 00 18 03 45 07 00 18 03 40 07 00 02 FF 00 27 00 11 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 11 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 00 02 01 07 00 3B 48 07 00 18 03 40 01 02 40 01 FF 00 28 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 51 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 01 01 01 01 04 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 00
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
        //  248    281    284    288    Ljava/lang/RuntimeException;
        //  258    291    294    298    Ljava/lang/RuntimeException;
        //  339    374    377    381    Ljava/lang/RuntimeException;
        //  368    382    382    386    Ljava/lang/RuntimeException;
        //  396    410    413    417    Ljava/lang/RuntimeException;
        //  436    446    449    453    Ljava/lang/RuntimeException;
        //  441    454    457    461    Ljava/lang/RuntimeException;
        //  467    495    498    502    Ljava/lang/RuntimeException;
        //  492    509    512    516    Ljava/lang/RuntimeException;
        //  502    518    521    525    Ljava/lang/RuntimeException;
        //  535    563    566    570    Ljava/lang/RuntimeException;
        //  558    571    574    578    Ljava/lang/RuntimeException;
        //  584    839    842    846    Ljava/lang/RuntimeException;
        //  836    869    872    876    Ljava/lang/RuntimeException;
        //  846    879    882    886    Ljava/lang/RuntimeException;
        //  876    909    912    916    Ljava/lang/RuntimeException;
        //  886    919    922    926    Ljava/lang/RuntimeException;
        //  916    949    952    956    Ljava/lang/RuntimeException;
        //  926    959    962    966    Ljava/lang/RuntimeException;
        //  956    989    992    996    Ljava/lang/RuntimeException;
        //  966    999    1002   1006   Ljava/lang/RuntimeException;
        //  996    1029   1032   1036   Ljava/lang/RuntimeException;
        //  1006   1039   1042   1046   Ljava/lang/RuntimeException;
        //  1036   1069   1072   1076   Ljava/lang/RuntimeException;
        //  1046   1079   1082   1086   Ljava/lang/RuntimeException;
        //  1076   1109   1112   1116   Ljava/lang/RuntimeException;
        //  1086   1119   1122   1126   Ljava/lang/RuntimeException;
        //  1116   1149   1152   1156   Ljava/lang/RuntimeException;
        //  1126   1159   1162   1166   Ljava/lang/RuntimeException;
        //  1156   1189   1192   1196   Ljava/lang/RuntimeException;
        //  1166   1199   1202   1206   Ljava/lang/RuntimeException;
        //  1196   1229   1232   1236   Ljava/lang/RuntimeException;
        //  1206   1239   1242   1246   Ljava/lang/RuntimeException;
        //  1236   1269   1272   1276   Ljava/lang/RuntimeException;
        //  1246   1279   1282   1286   Ljava/lang/RuntimeException;
        //  1276   1309   1312   1316   Ljava/lang/RuntimeException;
        //  1286   1319   1322   1326   Ljava/lang/RuntimeException;
        //  1316   1349   1352   1356   Ljava/lang/RuntimeException;
        //  1326   1359   1362   1366   Ljava/lang/RuntimeException;
        //  1356   1389   1392   1396   Ljava/lang/RuntimeException;
        //  1366   1399   1402   1406   Ljava/lang/RuntimeException;
        //  1396   1429   1432   1436   Ljava/lang/RuntimeException;
        //  1406   1439   1442   1446   Ljava/lang/RuntimeException;
        //  1436   1469   1472   1476   Ljava/lang/RuntimeException;
        //  1446   1479   1482   1486   Ljava/lang/RuntimeException;
        //  1476   1509   1512   1516   Ljava/lang/RuntimeException;
        //  1486   1519   1522   1526   Ljava/lang/RuntimeException;
        //  1537   1591   1594   1598   Ljava/lang/RuntimeException;
        //  1549   1601   1604   1608   Ljava/lang/RuntimeException;
        //  1628   1646   1649   1653   Ljava/lang/RuntimeException;
        //  1641   1659   1662   1666   Ljava/lang/RuntimeException;
        //  1666   1674   1677   1681   Ljava/lang/RuntimeException;
        //  1708   1724   1727   1731   Ljava/lang/RuntimeException;
        //  1733   1747   1750   1754   Ljava/lang/RuntimeException;
        //  1756   1770   1773   1777   Ljava/lang/RuntimeException;
        //  1779   1793   1796   1800   Ljava/lang/RuntimeException;
        //  1802   1810   1813   1817   Ljava/lang/RuntimeException;
        //  1807   1829   1832   1836   Ljava/lang/RuntimeException;
        //  1817   1859   1862   1866   Ljava/lang/RuntimeException;
        //  1870   1974   1977   1981   Ljava/lang/RuntimeException;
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
        int n2 = (s = "D\u001c\u0005\u000euHK\u0007D\f\t\u0001\u007fBK").length();
        int n3 = 7;
        int n4 = -1;
    Label_0023:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 23));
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
                                    case 0 -> 115;
                                    case 1 -> 127;
                                    case 2 -> 123;
                                    case 3 -> 122;
                                    case 4 -> 9;
                                    case 5 -> 44;
                                    default -> 97;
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
                            n2 = (s = "q))e\u0007585,JW~").length();
                            n3 = 4;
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
                    n5 = (n6 = (n7 = (n8 = 34)));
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
