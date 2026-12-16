// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.flight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Flight", type = 'A', complexType = "Prediction [S]", description = "Invalid Y-Axis movement.")
public class FlightA extends AbstractCheck
{
    private static final String[] b;
    
    public FlightA(final Vulcan_eR vulcan_eR) {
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
        //    78: ifeq            2075
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            141
        //   111: ifnull          139
        //   114: ifne            2075
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_n:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           13
        //   141: lload_3        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            165
        //   147: ifnull          163
        //   150: ifne            2075
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r2:Z
        //   163: aload           13
        //   165: ifnull          317
        //   168: ifeq            299
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   196: aload           13
        //   198: ifnull          317
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: ifeq            299
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   236: aload           13
        //   238: ifnull          317
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: ifeq            299
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   276: aload           13
        //   278: ifnull          317
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: ifeq            299
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: return         
        //   299: aload_0        
        //   300: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   310: iconst_0       
        //   311: anewarray       Ljava/lang/Object;
        //   314: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_He:([Ljava/lang/Object;)I
        //   317: istore          14
        //   319: aload_0        
        //   320: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   323: iconst_0       
        //   324: anewarray       Ljava/lang/Object;
        //   327: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   330: iconst_0       
        //   331: anewarray       Ljava/lang/Object;
        //   334: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   337: dstore          15
        //   339: dload           15
        //   341: ldc2_w          0.11760000228882461
        //   344: dsub           
        //   345: invokestatic    java/lang/Math.abs:(D)D
        //   348: ldc2_w          0.001
        //   351: dcmpg          
        //   352: aload           13
        //   354: ifnull          368
        //   357: ifgt            371
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: iconst_1       
        //   368: goto            372
        //   371: iconst_0       
        //   372: istore          17
        //   374: iload           17
        //   376: aload           13
        //   378: ifnull          476
        //   381: ifeq            448
        //   384: goto            391
        //   387: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   390: athrow         
        //   391: aload_0        
        //   392: iconst_1       
        //   393: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   396: dup            
        //   397: iconst_0       
        //   398: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   401: aastore        
        //   402: lload           9
        //   404: iconst_2       
        //   405: anewarray       Ljava/lang/Object;
        //   408: dup_x2         
        //   409: dup_x2         
        //   410: pop            
        //   411: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   414: iconst_1       
        //   415: swap           
        //   416: aastore        
        //   417: dup_x1         
        //   418: swap           
        //   419: iconst_0       
        //   420: swap           
        //   421: aastore        
        //   422: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_H:([Ljava/lang/Object;)Z
        //   425: aload           13
        //   427: ifnull          476
        //   430: goto            437
        //   433: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   436: athrow         
        //   437: ifeq            448
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: return         
        //   448: dload           15
        //   450: ldc2_w          0.09800000190734881
        //   453: lload_3        
        //   454: lconst_0       
        //   455: lcmp           
        //   456: iflt            468
        //   459: dadd           
        //   460: aload           13
        //   462: ifnull          498
        //   465: ldc2_w          0.001
        //   468: dcmpg          
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: ifgt            480
        //   479: return         
        //   480: aload_0        
        //   481: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   484: iconst_0       
        //   485: anewarray       Ljava/lang/Object;
        //   488: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   491: iconst_0       
        //   492: anewarray       Ljava/lang/Object;
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   498: dstore          18
        //   500: dload           18
        //   502: ldc2_w          0.08
        //   505: dsub           
        //   506: ldc2_w          0.9800000190734863
        //   509: dmul           
        //   510: dstore          20
        //   512: dload           15
        //   514: dload           20
        //   516: dsub           
        //   517: invokestatic    java/lang/Math.abs:(D)D
        //   520: dstore          22
        //   522: aload_0        
        //   523: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   526: iconst_0       
        //   527: anewarray       Ljava/lang/Object;
        //   530: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   533: iconst_0       
        //   534: anewarray       Ljava/lang/Object;
        //   537: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   540: aload           13
        //   542: ifnull          565
        //   545: bipush          40
        //   547: if_icmpge       568
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: iconst_1       
        //   558: goto            565
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: goto            569
        //   568: iconst_0       
        //   569: istore          24
        //   571: iload           14
        //   573: aload           13
        //   575: ifnull          643
        //   578: bipush          30
        //   580: if_icmpge       647
        //   583: goto            590
        //   586: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   589: athrow         
        //   590: aload_0        
        //   591: aload           13
        //   593: ifnull          648
        //   596: goto            603
        //   599: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   602: athrow         
        //   603: iconst_1       
        //   604: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   607: dup            
        //   608: iconst_0       
        //   609: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   612: aastore        
        //   613: lload           9
        //   615: iconst_2       
        //   616: anewarray       Ljava/lang/Object;
        //   619: dup_x2         
        //   620: dup_x2         
        //   621: pop            
        //   622: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   625: iconst_1       
        //   626: swap           
        //   627: aastore        
        //   628: dup_x1         
        //   629: swap           
        //   630: iconst_0       
        //   631: swap           
        //   632: aastore        
        //   633: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_H:([Ljava/lang/Object;)Z
        //   636: goto            643
        //   639: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   642: athrow         
        //   643: ifeq            647
        //   646: return         
        //   647: aload_0        
        //   648: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   651: iconst_0       
        //   652: anewarray       Ljava/lang/Object;
        //   655: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   658: iconst_0       
        //   659: anewarray       Ljava/lang/Object;
        //   662: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //   665: lstore          25
        //   667: bipush          6
        //   669: istore          27
        //   671: aload_0        
        //   672: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   675: iconst_0       
        //   676: anewarray       Ljava/lang/Object;
        //   679: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   682: iconst_0       
        //   683: anewarray       Ljava/lang/Object;
        //   686: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //   689: aload           13
        //   691: lload_3        
        //   692: lconst_0       
        //   693: lcmp           
        //   694: ifle            753
        //   697: ifnull          751
        //   700: ifeq            733
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: iload           27
        //   712: aload_0        
        //   713: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   716: iconst_0       
        //   717: anewarray       Ljava/lang/Object;
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   723: iconst_0       
        //   724: anewarray       Ljava/lang/Object;
        //   727: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   730: iadd           
        //   731: istore          27
        //   733: aload_0        
        //   734: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   737: iconst_0       
        //   738: anewarray       Ljava/lang/Object;
        //   741: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   744: iconst_0       
        //   745: anewarray       Ljava/lang/Object;
        //   748: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //   751: aload           13
        //   753: lload_3        
        //   754: lconst_0       
        //   755: lcmp           
        //   756: iflt            799
        //   759: ifnull          797
        //   762: ifeq            795
        //   765: goto            772
        //   768: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   771: athrow         
        //   772: iload           27
        //   774: aload_0        
        //   775: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   778: iconst_0       
        //   779: anewarray       Ljava/lang/Object;
        //   782: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   785: iconst_0       
        //   786: anewarray       Ljava/lang/Object;
        //   789: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   792: iadd           
        //   793: istore          27
        //   795: iload           14
        //   797: aload           13
        //   799: lload_3        
        //   800: lconst_0       
        //   801: lcmp           
        //   802: ifle            835
        //   805: ifnull          833
        //   808: iload           27
        //   810: if_icmple       884
        //   813: goto            820
        //   816: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   819: athrow         
        //   820: dload           22
        //   822: ldc2_w          1.0E-8
        //   825: dcmpl          
        //   826: goto            833
        //   829: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   832: athrow         
        //   833: aload           13
        //   835: lload_3        
        //   836: lconst_0       
        //   837: lcmp           
        //   838: iflt            858
        //   841: ifnull          856
        //   844: ifle            884
        //   847: goto            854
        //   850: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   853: athrow         
        //   854: iload           14
        //   856: aload           13
        //   858: ifnull          881
        //   861: bipush          6
        //   863: if_icmple       884
        //   866: goto            873
        //   869: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   872: athrow         
        //   873: iconst_1       
        //   874: goto            881
        //   877: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   880: athrow         
        //   881: goto            885
        //   884: iconst_0       
        //   885: istore          28
        //   887: aload_0        
        //   888: bipush          29
        //   890: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   893: dup            
        //   894: iconst_0       
        //   895: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   898: aastore        
        //   899: dup            
        //   900: iconst_1       
        //   901: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   904: aastore        
        //   905: dup            
        //   906: iconst_2       
        //   907: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   910: aastore        
        //   911: dup            
        //   912: iconst_3       
        //   913: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   916: aastore        
        //   917: dup            
        //   918: iconst_4       
        //   919: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   922: aastore        
        //   923: dup            
        //   924: iconst_5       
        //   925: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   928: aastore        
        //   929: dup            
        //   930: bipush          6
        //   932: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   935: aastore        
        //   936: dup            
        //   937: bipush          7
        //   939: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   942: aastore        
        //   943: dup            
        //   944: bipush          8
        //   946: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   949: aastore        
        //   950: dup            
        //   951: bipush          9
        //   953: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   956: aastore        
        //   957: dup            
        //   958: bipush          10
        //   960: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   963: aastore        
        //   964: dup            
        //   965: bipush          11
        //   967: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   970: aastore        
        //   971: dup            
        //   972: bipush          12
        //   974: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   977: aastore        
        //   978: dup            
        //   979: bipush          13
        //   981: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   984: aastore        
        //   985: dup            
        //   986: bipush          14
        //   988: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   991: aastore        
        //   992: dup            
        //   993: bipush          15
        //   995: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   998: aastore        
        //   999: dup            
        //  1000: bipush          16
        //  1002: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1005: aastore        
        //  1006: dup            
        //  1007: bipush          17
        //  1009: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1012: aastore        
        //  1013: dup            
        //  1014: bipush          18
        //  1016: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1019: aastore        
        //  1020: dup            
        //  1021: bipush          19
        //  1023: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1026: aastore        
        //  1027: dup            
        //  1028: bipush          20
        //  1030: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND_MODERN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1033: aastore        
        //  1034: dup            
        //  1035: bipush          21
        //  1037: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1040: aastore        
        //  1041: dup            
        //  1042: bipush          22
        //  1044: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1047: aastore        
        //  1048: dup            
        //  1049: bipush          23
        //  1051: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1054: aastore        
        //  1055: dup            
        //  1056: bipush          24
        //  1058: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1061: aastore        
        //  1062: dup            
        //  1063: bipush          25
        //  1065: getstatic       me/frep/vulcan/spigot/Vulcan_D.LAGGED_NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1068: aastore        
        //  1069: dup            
        //  1070: bipush          26
        //  1072: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1075: aastore        
        //  1076: dup            
        //  1077: bipush          27
        //  1079: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLASS_PANE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1082: aastore        
        //  1083: dup            
        //  1084: bipush          28
        //  1086: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1089: aastore        
        //  1090: lload           9
        //  1092: iconst_2       
        //  1093: anewarray       Ljava/lang/Object;
        //  1096: dup_x2         
        //  1097: dup_x2         
        //  1098: pop            
        //  1099: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1102: iconst_1       
        //  1103: swap           
        //  1104: aastore        
        //  1105: dup_x1         
        //  1106: swap           
        //  1107: iconst_0       
        //  1108: swap           
        //  1109: aastore        
        //  1110: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1113: aload           13
        //  1115: ifnull          1809
        //  1118: ifne            1808
        //  1121: goto            1128
        //  1124: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1127: athrow         
        //  1128: aload_0        
        //  1129: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1132: iconst_0       
        //  1133: anewarray       Ljava/lang/Object;
        //  1136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1139: iconst_0       
        //  1140: anewarray       Ljava/lang/Object;
        //  1143: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //  1146: aload           13
        //  1148: ifnull          1809
        //  1151: goto            1158
        //  1154: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1157: athrow         
        //  1158: ifne            1808
        //  1161: goto            1168
        //  1164: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1167: athrow         
        //  1168: aload_0        
        //  1169: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1172: iconst_0       
        //  1173: anewarray       Ljava/lang/Object;
        //  1176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1179: iconst_0       
        //  1180: anewarray       Ljava/lang/Object;
        //  1183: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //  1186: aload           13
        //  1188: ifnull          1809
        //  1191: goto            1198
        //  1194: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1197: athrow         
        //  1198: ifne            1808
        //  1201: goto            1208
        //  1204: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1207: athrow         
        //  1208: aload_0        
        //  1209: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1212: iconst_0       
        //  1213: anewarray       Ljava/lang/Object;
        //  1216: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1219: iconst_0       
        //  1220: anewarray       Ljava/lang/Object;
        //  1223: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yM:([Ljava/lang/Object;)Z
        //  1226: aload           13
        //  1228: ifnull          1809
        //  1231: goto            1238
        //  1234: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1237: athrow         
        //  1238: ifne            1808
        //  1241: goto            1248
        //  1244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: aload_0        
        //  1249: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1252: iconst_0       
        //  1253: anewarray       Ljava/lang/Object;
        //  1256: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1259: iconst_0       
        //  1260: anewarray       Ljava/lang/Object;
        //  1263: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //  1266: aload           13
        //  1268: ifnull          1809
        //  1271: goto            1278
        //  1274: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1277: athrow         
        //  1278: ifne            1808
        //  1281: goto            1288
        //  1284: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1287: athrow         
        //  1288: aload_0        
        //  1289: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1292: iconst_0       
        //  1293: anewarray       Ljava/lang/Object;
        //  1296: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1299: iconst_0       
        //  1300: anewarray       Ljava/lang/Object;
        //  1303: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //  1306: aload           13
        //  1308: ifnull          1809
        //  1311: goto            1318
        //  1314: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1317: athrow         
        //  1318: ifne            1808
        //  1321: goto            1328
        //  1324: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1327: athrow         
        //  1328: aload_0        
        //  1329: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1332: iconst_0       
        //  1333: anewarray       Ljava/lang/Object;
        //  1336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1339: iconst_0       
        //  1340: anewarray       Ljava/lang/Object;
        //  1343: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yi:([Ljava/lang/Object;)Z
        //  1346: aload           13
        //  1348: ifnull          1809
        //  1351: goto            1358
        //  1354: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1357: athrow         
        //  1358: ifne            1808
        //  1361: goto            1368
        //  1364: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1367: athrow         
        //  1368: aload_0        
        //  1369: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1372: iconst_0       
        //  1373: anewarray       Ljava/lang/Object;
        //  1376: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1379: iconst_0       
        //  1380: anewarray       Ljava/lang/Object;
        //  1383: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //  1386: aload           13
        //  1388: ifnull          1809
        //  1391: goto            1398
        //  1394: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1397: athrow         
        //  1398: ifne            1808
        //  1401: goto            1408
        //  1404: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1407: athrow         
        //  1408: aload_0        
        //  1409: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1412: iconst_0       
        //  1413: anewarray       Ljava/lang/Object;
        //  1416: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1419: iconst_0       
        //  1420: anewarray       Ljava/lang/Object;
        //  1423: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //  1426: aload           13
        //  1428: ifnull          1809
        //  1431: goto            1438
        //  1434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1437: athrow         
        //  1438: ifne            1808
        //  1441: goto            1448
        //  1444: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1447: athrow         
        //  1448: aload_0        
        //  1449: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1452: iconst_0       
        //  1453: anewarray       Ljava/lang/Object;
        //  1456: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1459: iconst_0       
        //  1460: anewarray       Ljava/lang/Object;
        //  1463: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)Z
        //  1466: aload           13
        //  1468: ifnull          1809
        //  1471: goto            1478
        //  1474: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1477: athrow         
        //  1478: ifne            1808
        //  1481: goto            1488
        //  1484: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1487: athrow         
        //  1488: aload_0        
        //  1489: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1492: iconst_0       
        //  1493: anewarray       Ljava/lang/Object;
        //  1496: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1499: iconst_0       
        //  1500: anewarray       Ljava/lang/Object;
        //  1503: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)Z
        //  1506: aload           13
        //  1508: ifnull          1809
        //  1511: goto            1518
        //  1514: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1517: athrow         
        //  1518: ifne            1808
        //  1521: goto            1528
        //  1524: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1527: athrow         
        //  1528: aload_0        
        //  1529: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1532: iconst_0       
        //  1533: anewarray       Ljava/lang/Object;
        //  1536: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1539: iconst_0       
        //  1540: anewarray       Ljava/lang/Object;
        //  1543: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //  1546: aload           13
        //  1548: ifnull          1809
        //  1551: goto            1558
        //  1554: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1557: athrow         
        //  1558: ifne            1808
        //  1561: goto            1568
        //  1564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1567: athrow         
        //  1568: aload_0        
        //  1569: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1572: iconst_0       
        //  1573: anewarray       Ljava/lang/Object;
        //  1576: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1579: iconst_0       
        //  1580: anewarray       Ljava/lang/Object;
        //  1583: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //  1586: aload           13
        //  1588: ifnull          1809
        //  1591: goto            1598
        //  1594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1597: athrow         
        //  1598: ifne            1808
        //  1601: goto            1608
        //  1604: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1607: athrow         
        //  1608: aload_0        
        //  1609: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1612: iconst_0       
        //  1613: anewarray       Ljava/lang/Object;
        //  1616: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1619: iconst_0       
        //  1620: anewarray       Ljava/lang/Object;
        //  1623: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yP:([Ljava/lang/Object;)Z
        //  1626: aload           13
        //  1628: ifnull          1809
        //  1631: goto            1638
        //  1634: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1637: athrow         
        //  1638: ifne            1808
        //  1641: goto            1648
        //  1644: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1647: athrow         
        //  1648: aload_0        
        //  1649: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1652: iconst_0       
        //  1653: anewarray       Ljava/lang/Object;
        //  1656: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1659: iconst_0       
        //  1660: anewarray       Ljava/lang/Object;
        //  1663: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y3:([Ljava/lang/Object;)Z
        //  1666: aload           13
        //  1668: ifnull          1809
        //  1671: goto            1678
        //  1674: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1677: athrow         
        //  1678: ifne            1808
        //  1681: goto            1688
        //  1684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1687: athrow         
        //  1688: aload_0        
        //  1689: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1692: iconst_0       
        //  1693: anewarray       Ljava/lang/Object;
        //  1696: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1699: iconst_0       
        //  1700: anewarray       Ljava/lang/Object;
        //  1703: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yr:([Ljava/lang/Object;)Z
        //  1706: aload           13
        //  1708: ifnull          1809
        //  1711: goto            1718
        //  1714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1717: athrow         
        //  1718: ifne            1808
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: aload_0        
        //  1729: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1732: iconst_0       
        //  1733: anewarray       Ljava/lang/Object;
        //  1736: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1739: iconst_0       
        //  1740: anewarray       Ljava/lang/Object;
        //  1743: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //  1746: aload           13
        //  1748: ifnull          1809
        //  1751: goto            1758
        //  1754: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1757: athrow         
        //  1758: ifne            1808
        //  1761: goto            1768
        //  1764: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1767: athrow         
        //  1768: aload_0        
        //  1769: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1772: iconst_0       
        //  1773: anewarray       Ljava/lang/Object;
        //  1776: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1779: iconst_0       
        //  1780: anewarray       Ljava/lang/Object;
        //  1783: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y1:([Ljava/lang/Object;)Z
        //  1786: aload           13
        //  1788: ifnull          1809
        //  1791: goto            1798
        //  1794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1797: athrow         
        //  1798: ifeq            1812
        //  1801: goto            1808
        //  1804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1807: athrow         
        //  1808: iconst_1       
        //  1809: goto            1813
        //  1812: iconst_0       
        //  1813: istore          29
        //  1815: aload_0        
        //  1816: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1819: iconst_0       
        //  1820: anewarray       Ljava/lang/Object;
        //  1823: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1826: iconst_0       
        //  1827: anewarray       Ljava/lang/Object;
        //  1830: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1833: istore          30
        //  1835: iload           28
        //  1837: aload           13
        //  1839: lload_3        
        //  1840: lconst_0       
        //  1841: lcmp           
        //  1842: ifle            1862
        //  1845: ifnull          1860
        //  1848: ifeq            2060
        //  1851: goto            1858
        //  1854: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1857: athrow         
        //  1858: iload           29
        //  1860: aload           13
        //  1862: lload_3        
        //  1863: lconst_0       
        //  1864: lcmp           
        //  1865: iflt            1885
        //  1868: ifnull          1883
        //  1871: ifne            2060
        //  1874: goto            1881
        //  1877: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1880: athrow         
        //  1881: iload           24
        //  1883: aload           13
        //  1885: ifnull          1947
        //  1888: ifne            2060
        //  1891: goto            1898
        //  1894: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1897: athrow         
        //  1898: aload_0        
        //  1899: aload           13
        //  1901: lload_3        
        //  1902: lconst_0       
        //  1903: lcmp           
        //  1904: ifle            2046
        //  1907: ifnull          1951
        //  1910: goto            1917
        //  1913: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1916: athrow         
        //  1917: lload           11
        //  1919: iconst_1       
        //  1920: anewarray       Ljava/lang/Object;
        //  1923: dup_x2         
        //  1924: dup_x2         
        //  1925: pop            
        //  1926: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1929: iconst_0       
        //  1930: swap           
        //  1931: aastore        
        //  1932: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  1935: aload_0        
        //  1936: getfield        me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_A:D
        //  1939: dcmpl          
        //  1940: goto            1947
        //  1943: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1946: athrow         
        //  1947: ifle            2075
        //  1950: aload_0        
        //  1951: new             Ljava/lang/StringBuilder;
        //  1954: dup            
        //  1955: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1958: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.b:[Ljava/lang/String;
        //  1961: iconst_3       
        //  1962: aaload         
        //  1963: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1966: dload           15
        //  1968: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1971: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.b:[Ljava/lang/String;
        //  1974: iconst_4       
        //  1975: aaload         
        //  1976: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1979: dload           22
        //  1981: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1984: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.b:[Ljava/lang/String;
        //  1987: iconst_0       
        //  1988: aaload         
        //  1989: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1992: iload           14
        //  1994: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1997: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.b:[Ljava/lang/String;
        //  2000: iconst_1       
        //  2001: aaload         
        //  2002: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2005: lload           25
        //  2007: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  2010: getstatic       me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.b:[Ljava/lang/String;
        //  2013: iconst_2       
        //  2014: aaload         
        //  2015: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2018: iload           30
        //  2020: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2023: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2026: lload           5
        //  2028: iconst_2       
        //  2029: anewarray       Ljava/lang/Object;
        //  2032: dup_x2         
        //  2033: dup_x2         
        //  2034: pop            
        //  2035: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2038: iconst_1       
        //  2039: swap           
        //  2040: aastore        
        //  2041: dup_x1         
        //  2042: swap           
        //  2043: iconst_0       
        //  2044: swap           
        //  2045: aastore        
        //  2046: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  2049: lload_3        
        //  2050: lconst_0       
        //  2051: lcmp           
        //  2052: ifle            2068
        //  2055: aload           13
        //  2057: ifnonnull       2075
        //  2060: aload_0        
        //  2061: iconst_0       
        //  2062: anewarray       Ljava/lang/Object;
        //  2065: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  2068: goto            2075
        //  2071: invokestatic    me/frep/vulcan/spigot/check/impl/movement/flight/FlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2074: athrow         
        //  2075: return         
        //    StackMapTable: 00 B2 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 4E 07 00 18 03 42 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 00 51 01 FF 00 2D 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 00 01 07 00 18 03 40 01 02 40 01 FF 00 0E 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 01 07 00 18 03 69 07 00 18 43 01 45 07 00 18 03 00 FF 00 13 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 00 02 03 03 43 07 00 18 43 01 03 51 03 FF 00 36 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 10 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 63 07 00 18 43 01 03 40 07 00 02 FF 00 39 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 00 01 07 00 18 03 16 51 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 00 02 01 07 00 3B 4E 07 00 18 03 16 41 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 00 02 01 07 00 3B 50 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 00 02 01 07 00 3B 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 EE 00 13 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 28 00 15 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 15 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 01 01 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 5E 00 15 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 03 01 03 03 03 01 04 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 00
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
        //  339    360    363    367    Ljava/lang/RuntimeException;
        //  374    384    387    391    Ljava/lang/RuntimeException;
        //  381    430    433    437    Ljava/lang/RuntimeException;
        //  391    440    443    447    Ljava/lang/RuntimeException;
        //  448    469    472    476    Ljava/lang/RuntimeException;
        //  522    550    553    557    Ljava/lang/RuntimeException;
        //  545    558    561    565    Ljava/lang/RuntimeException;
        //  571    583    586    590    Ljava/lang/RuntimeException;
        //  578    596    599    603    Ljava/lang/RuntimeException;
        //  590    636    639    643    Ljava/lang/RuntimeException;
        //  671    703    706    710    Ljava/lang/RuntimeException;
        //  751    765    768    772    Ljava/lang/RuntimeException;
        //  797    813    816    820    Ljava/lang/RuntimeException;
        //  808    826    829    833    Ljava/lang/RuntimeException;
        //  833    847    850    854    Ljava/lang/RuntimeException;
        //  856    866    869    873    Ljava/lang/RuntimeException;
        //  861    874    877    881    Ljava/lang/RuntimeException;
        //  887    1121   1124   1128   Ljava/lang/RuntimeException;
        //  1118   1151   1154   1158   Ljava/lang/RuntimeException;
        //  1128   1161   1164   1168   Ljava/lang/RuntimeException;
        //  1158   1191   1194   1198   Ljava/lang/RuntimeException;
        //  1168   1201   1204   1208   Ljava/lang/RuntimeException;
        //  1198   1231   1234   1238   Ljava/lang/RuntimeException;
        //  1208   1241   1244   1248   Ljava/lang/RuntimeException;
        //  1238   1271   1274   1278   Ljava/lang/RuntimeException;
        //  1248   1281   1284   1288   Ljava/lang/RuntimeException;
        //  1278   1311   1314   1318   Ljava/lang/RuntimeException;
        //  1288   1321   1324   1328   Ljava/lang/RuntimeException;
        //  1318   1351   1354   1358   Ljava/lang/RuntimeException;
        //  1328   1361   1364   1368   Ljava/lang/RuntimeException;
        //  1358   1391   1394   1398   Ljava/lang/RuntimeException;
        //  1368   1401   1404   1408   Ljava/lang/RuntimeException;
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
        //  1835   1851   1854   1858   Ljava/lang/RuntimeException;
        //  1860   1874   1877   1881   Ljava/lang/RuntimeException;
        //  1883   1891   1894   1898   Ljava/lang/RuntimeException;
        //  1888   1910   1913   1917   Ljava/lang/RuntimeException;
        //  1898   1940   1943   1947   Ljava/lang/RuntimeException;
        //  1951   2068   2071   2075   Ljava/lang/RuntimeException;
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
        final String[] b2 = new String[5];
        int n = 0;
        String s;
        int n2 = (s = "kgH\u0019\f\u0011T\u0007kwD\u0016\u0006\u001bT\u0004kgQG").length();
        int n3 = 7;
        int n4 = -1;
    Label_0023:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 50));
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
                                    case 0 -> 121;
                                    case 1 -> 33;
                                    case 2 -> 19;
                                    case 3 -> 72;
                                    case 4 -> 85;
                                    case 5 -> 80;
                                    default -> 91;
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
                            n2 = (s = "2kP\u0013\u001b&I\fvjU\u0001\u001c\u001a\u00063`_\u0002G").length();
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
                    n5 = (n6 = (n7 = (n8 = 47)));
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
