// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'L', complexType = "Ascending", description = "Moving up wrongly.")
public class ElytraL extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraL(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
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
        //    78: ifeq            915
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: ifnull          155
        //   108: ifne            915
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: aload           13
        //   124: ifnull          163
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   141: iconst_0       
        //   142: anewarray       Ljava/lang/Object;
        //   145: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ifne            159
        //   158: return         
        //   159: aload_0        
        //   160: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   170: iconst_0       
        //   171: anewarray       Ljava/lang/Object;
        //   174: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   177: dstore          14
        //   179: aload_0        
        //   180: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   197: fstore          16
        //   199: aload_0        
        //   200: bipush          16
        //   202: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   205: dup            
        //   206: iconst_0       
        //   207: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   210: aastore        
        //   211: dup            
        //   212: iconst_1       
        //   213: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   216: aastore        
        //   217: dup            
        //   218: iconst_2       
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   222: aastore        
        //   223: dup            
        //   224: iconst_3       
        //   225: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   228: aastore        
        //   229: dup            
        //   230: iconst_4       
        //   231: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   234: aastore        
        //   235: dup            
        //   236: iconst_5       
        //   237: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   240: aastore        
        //   241: dup            
        //   242: bipush          6
        //   244: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   247: aastore        
        //   248: dup            
        //   249: bipush          7
        //   251: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   254: aastore        
        //   255: dup            
        //   256: bipush          8
        //   258: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   261: aastore        
        //   262: dup            
        //   263: bipush          9
        //   265: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   268: aastore        
        //   269: dup            
        //   270: bipush          10
        //   272: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   275: aastore        
        //   276: dup            
        //   277: bipush          11
        //   279: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   282: aastore        
        //   283: dup            
        //   284: bipush          12
        //   286: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   289: aastore        
        //   290: dup            
        //   291: bipush          13
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: dup            
        //   298: bipush          14
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   303: aastore        
        //   304: dup            
        //   305: bipush          15
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   310: aastore        
        //   311: lload           9
        //   313: iconst_2       
        //   314: anewarray       Ljava/lang/Object;
        //   317: dup_x2         
        //   318: dup_x2         
        //   319: pop            
        //   320: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   323: iconst_1       
        //   324: swap           
        //   325: aastore        
        //   326: dup_x1         
        //   327: swap           
        //   328: iconst_0       
        //   329: swap           
        //   330: aastore        
        //   331: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_H:([Ljava/lang/Object;)Z
        //   334: aload           13
        //   336: ifnull          448
        //   339: ifne            440
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: aload_0        
        //   350: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   353: iconst_0       
        //   354: anewarray       Ljava/lang/Object;
        //   357: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   360: iconst_0       
        //   361: anewarray       Ljava/lang/Object;
        //   364: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)I
        //   367: aload           13
        //   369: ifnull          448
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: lload_3        
        //   380: lconst_0       
        //   381: lcmp           
        //   382: ifle            441
        //   385: sipush          200
        //   388: if_icmplt       440
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: aload_0        
        //   399: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   402: iconst_0       
        //   403: anewarray       Ljava/lang/Object;
        //   406: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   409: iconst_0       
        //   410: anewarray       Ljava/lang/Object;
        //   413: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_V:([Ljava/lang/Object;)I
        //   416: aload           13
        //   418: ifnull          448
        //   421: goto            428
        //   424: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: bipush          50
        //   430: if_icmpge       451
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: iconst_1       
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: goto            452
        //   451: iconst_0       
        //   452: istore          17
        //   454: ldc2_w          1.45
        //   457: dstore          18
        //   459: aload_0        
        //   460: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   463: iconst_0       
        //   464: anewarray       Ljava/lang/Object;
        //   467: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   470: iconst_0       
        //   471: anewarray       Ljava/lang/Object;
        //   474: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   477: aload           13
        //   479: lload_3        
        //   480: lconst_0       
        //   481: lcmp           
        //   482: ifle            546
        //   485: ifnull          544
        //   488: ifle            526
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: dload           18
        //   500: aload_0        
        //   501: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   504: iconst_0       
        //   505: anewarray       Ljava/lang/Object;
        //   508: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   518: i2d            
        //   519: ldc2_w          0.125
        //   522: dmul           
        //   523: dadd           
        //   524: dstore          18
        //   526: aload_0        
        //   527: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   530: iconst_0       
        //   531: anewarray       Ljava/lang/Object;
        //   534: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   537: iconst_0       
        //   538: anewarray       Ljava/lang/Object;
        //   541: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   544: aload           13
        //   546: ifnull          605
        //   549: ifle            587
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: dload           18
        //   561: aload_0        
        //   562: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   565: iconst_0       
        //   566: anewarray       Ljava/lang/Object;
        //   569: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   572: iconst_0       
        //   573: anewarray       Ljava/lang/Object;
        //   576: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   579: i2d            
        //   580: ldc2_w          0.125
        //   583: dmul           
        //   584: dadd           
        //   585: dstore          18
        //   587: aload_0        
        //   588: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   591: iconst_0       
        //   592: anewarray       Ljava/lang/Object;
        //   595: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)I
        //   605: istore          20
        //   607: iload           20
        //   609: aload           13
        //   611: ifnull          635
        //   614: sipush          400
        //   617: if_icmpge       638
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: iconst_1       
        //   628: goto            635
        //   631: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   634: athrow         
        //   635: goto            639
        //   638: iconst_0       
        //   639: istore          21
        //   641: dload           14
        //   643: dload           18
        //   645: dcmpl          
        //   646: aload           13
        //   648: lload_3        
        //   649: lconst_0       
        //   650: lcmp           
        //   651: ifle            681
        //   654: ifnull          679
        //   657: ifle            698
        //   660: goto            667
        //   663: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   666: athrow         
        //   667: fload           16
        //   669: ldc             -20.0
        //   671: fcmpl          
        //   672: goto            679
        //   675: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   678: athrow         
        //   679: aload           13
        //   681: ifnull          695
        //   684: ifle            698
        //   687: goto            694
        //   690: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   693: athrow         
        //   694: iconst_1       
        //   695: goto            699
        //   698: iconst_0       
        //   699: istore          22
        //   701: iload           22
        //   703: aload           13
        //   705: lload_3        
        //   706: lconst_0       
        //   707: lcmp           
        //   708: ifle            728
        //   711: ifnull          726
        //   714: ifeq            900
        //   717: goto            724
        //   720: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   723: athrow         
        //   724: iload           17
        //   726: aload           13
        //   728: lload_3        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: ifle            751
        //   734: ifnull          749
        //   737: ifne            900
        //   740: goto            747
        //   743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: iload           21
        //   749: aload           13
        //   751: ifnull          813
        //   754: ifne            900
        //   757: goto            764
        //   760: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   763: athrow         
        //   764: aload_0        
        //   765: aload           13
        //   767: lload_3        
        //   768: lconst_0       
        //   769: lcmp           
        //   770: iflt            866
        //   773: ifnull          817
        //   776: goto            783
        //   779: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   782: athrow         
        //   783: lload           11
        //   785: iconst_1       
        //   786: anewarray       Ljava/lang/Object;
        //   789: dup_x2         
        //   790: dup_x2         
        //   791: pop            
        //   792: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   795: iconst_0       
        //   796: swap           
        //   797: aastore        
        //   798: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_p:([Ljava/lang/Object;)D
        //   801: aload_0        
        //   802: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_A:D
        //   805: dcmpl          
        //   806: goto            813
        //   809: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   812: athrow         
        //   813: ifle            915
        //   816: aload_0        
        //   817: new             Ljava/lang/StringBuilder;
        //   820: dup            
        //   821: invokespecial   java/lang/StringBuilder.<init>:()V
        //   824: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.b:[Ljava/lang/String;
        //   827: iconst_0       
        //   828: aaload         
        //   829: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   832: dload           14
        //   834: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   837: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.b:[Ljava/lang/String;
        //   840: iconst_1       
        //   841: aaload         
        //   842: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   845: fload           16
        //   847: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   850: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.b:[Ljava/lang/String;
        //   853: iconst_2       
        //   854: aaload         
        //   855: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   858: iload           20
        //   860: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   863: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   866: lload           5
        //   868: iconst_2       
        //   869: anewarray       Ljava/lang/Object;
        //   872: dup_x2         
        //   873: dup_x2         
        //   874: pop            
        //   875: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   878: iconst_1       
        //   879: swap           
        //   880: aastore        
        //   881: dup_x1         
        //   882: swap           
        //   883: iconst_0       
        //   884: swap           
        //   885: aastore        
        //   886: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_s:([Ljava/lang/Object;)V
        //   889: lload_3        
        //   890: lconst_0       
        //   891: lcmp           
        //   892: ifle            908
        //   895: aload           13
        //   897: ifnonnull       915
        //   900: aload_0        
        //   901: iconst_0       
        //   902: anewarray       Ljava/lang/Object;
        //   905: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.Vulcan_f:([Ljava/lang/Object;)V
        //   908: goto            915
        //   911: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   914: athrow         
        //   915: return         
        //    StackMapTable: 00 48 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 4B 07 00 18 43 07 00 48 50 07 00 18 43 01 03 43 07 00 48 FF 00 B5 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 00 01 07 00 18 03 59 07 00 18 43 01 4E 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 40 01 42 07 00 18 43 01 02 40 01 FF 00 29 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 00 01 07 00 18 03 1B 51 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 00 02 01 07 00 3C 48 07 00 18 03 1B 51 01 FF 00 11 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 17 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 30 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 02 01 03 01 01 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    111    114    118    Ljava/lang/RuntimeException;
        //  108    127    130    134    Ljava/lang/RuntimeException;
        //  118    148    151    155    Ljava/lang/RuntimeException;
        //  199    342    345    349    Ljava/lang/RuntimeException;
        //  339    372    375    379    Ljava/lang/RuntimeException;
        //  349    391    394    398    Ljava/lang/RuntimeException;
        //  379    421    424    428    Ljava/lang/RuntimeException;
        //  398    433    436    440    Ljava/lang/RuntimeException;
        //  428    441    444    448    Ljava/lang/RuntimeException;
        //  459    491    494    498    Ljava/lang/RuntimeException;
        //  544    552    555    559    Ljava/lang/RuntimeException;
        //  607    620    623    627    Ljava/lang/RuntimeException;
        //  614    628    631    635    Ljava/lang/RuntimeException;
        //  641    660    663    667    Ljava/lang/RuntimeException;
        //  657    672    675    679    Ljava/lang/RuntimeException;
        //  679    687    690    694    Ljava/lang/RuntimeException;
        //  701    717    720    724    Ljava/lang/RuntimeException;
        //  726    740    743    747    Ljava/lang/RuntimeException;
        //  749    757    760    764    Ljava/lang/RuntimeException;
        //  754    776    779    783    Ljava/lang/RuntimeException;
        //  764    806    809    813    Ljava/lang/RuntimeException;
        //  817    908    911    915    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0118:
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
        final int length = (s = "\u001a\u0010&\n%u#\u0007^\u0005#\n'D#\u0004^\u0007>C").length();
        int char1 = 7;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 123);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0190: {
                        if (length2 > 1) {
                            break Label_0190;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 5;
                                case 1 -> 14;
                                case 2 -> 49;
                                case 3 -> 5;
                                case 4 -> 63;
                                case 5 -> 87;
                                default -> 101;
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
