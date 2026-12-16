// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.speed;

import org.bukkit.attribute.AttributeModifier;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.UUID;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Speed", type = 'D', complexType = "Ground", description = "Moving too quickly on the ground.")
public class SpeedD extends AbstractCheck
{
    public final UUID Vulcan_U;
    private static final String[] b;
    
    public SpeedD(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_U = UUID.fromString(SpeedD.b[1]);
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
        //    36: ldc2_w          64664985577688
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
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_Y:()[Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           7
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
        //    84: ifnonnull       112
        //    87: ifeq            7615
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iconst_0       
        //    99: anewarray       Ljava/lang/Object;
        //   102: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_i:([Ljava/lang/Object;)Z
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload           15
        //   114: lload_2        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: iflt            156
        //   120: ifnonnull       148
        //   123: ifne            7615
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_0        
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_n:([Ljava/lang/Object;)Z
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            194
        //   154: aload           15
        //   156: ifnonnull       194
        //   159: ifne            7615
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: aload_0        
        //   170: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   173: iconst_0       
        //   174: anewarray       Ljava/lang/Object;
        //   177: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: bipush          50
        //   196: aload           15
        //   198: ifnonnull       256
        //   201: if_icmpgt       259
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: aload_0        
        //   212: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   215: aload           15
        //   217: lload_2        
        //   218: lconst_0       
        //   219: lcmp           
        //   220: iflt            268
        //   223: ifnonnull       264
        //   226: goto            233
        //   229: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   232: athrow         
        //   233: iconst_0       
        //   234: anewarray       Ljava/lang/Object;
        //   237: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   247: bipush          50
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: if_icmple       260
        //   259: return         
        //   260: aload_0        
        //   261: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   264: iconst_0       
        //   265: anewarray       Ljava/lang/Object;
        //   268: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   271: iconst_0       
        //   272: anewarray       Ljava/lang/Object;
        //   275: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   278: dstore          16
        //   280: aload_0        
        //   281: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   284: iconst_0       
        //   285: anewarray       Ljava/lang/Object;
        //   288: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   291: iconst_0       
        //   292: anewarray       Ljava/lang/Object;
        //   295: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   298: dstore          18
        //   300: aload_0        
        //   301: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   304: iconst_0       
        //   305: anewarray       Ljava/lang/Object;
        //   308: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yZ:([Ljava/lang/Object;)Z
        //   318: aload           15
        //   320: ifnonnull       374
        //   323: ifne            373
        //   326: goto            333
        //   329: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload_0        
        //   334: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   337: iconst_0       
        //   338: anewarray       Ljava/lang/Object;
        //   341: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   344: iconst_0       
        //   345: anewarray       Ljava/lang/Object;
        //   348: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:([Ljava/lang/Object;)Z
        //   351: aload           15
        //   353: ifnonnull       374
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: ifeq            377
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: iconst_1       
        //   374: goto            378
        //   377: iconst_0       
        //   378: istore          20
        //   380: aload_0        
        //   381: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   384: iconst_0       
        //   385: anewarray       Ljava/lang/Object;
        //   388: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HI:([Ljava/lang/Object;)I
        //   398: istore          21
        //   400: aload_0        
        //   401: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   404: iconst_0       
        //   405: anewarray       Ljava/lang/Object;
        //   408: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   411: iconst_0       
        //   412: anewarray       Ljava/lang/Object;
        //   415: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   418: istore          22
        //   420: aload_0        
        //   421: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   424: iconst_0       
        //   425: anewarray       Ljava/lang/Object;
        //   428: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   431: iconst_0       
        //   432: anewarray       Ljava/lang/Object;
        //   435: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //   438: istore          23
        //   440: aload_0        
        //   441: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   444: iconst_0       
        //   445: anewarray       Ljava/lang/Object;
        //   448: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   451: iconst_0       
        //   452: anewarray       Ljava/lang/Object;
        //   455: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   458: istore          24
        //   460: aload_0        
        //   461: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   464: iconst_0       
        //   465: anewarray       Ljava/lang/Object;
        //   468: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   471: iconst_0       
        //   472: anewarray       Ljava/lang/Object;
        //   475: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   478: istore          25
        //   480: aload_0        
        //   481: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   484: iconst_0       
        //   485: anewarray       Ljava/lang/Object;
        //   488: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   491: iconst_0       
        //   492: anewarray       Ljava/lang/Object;
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HV:([Ljava/lang/Object;)I
        //   498: istore          26
        //   500: aload_0        
        //   501: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   504: iconst_0       
        //   505: anewarray       Ljava/lang/Object;
        //   508: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)I
        //   518: istore          27
        //   520: aload_0        
        //   521: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   524: iconst_0       
        //   525: anewarray       Ljava/lang/Object;
        //   528: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   531: iconst_0       
        //   532: anewarray       Ljava/lang/Object;
        //   535: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   538: istore          28
        //   540: iload           22
        //   542: aload           15
        //   544: ifnonnull       567
        //   547: bipush          45
        //   549: if_icmpge       570
        //   552: goto            559
        //   555: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   558: athrow         
        //   559: iconst_1       
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: goto            571
        //   570: iconst_0       
        //   571: istore          29
        //   573: iload           23
        //   575: aload           15
        //   577: ifnonnull       600
        //   580: bipush          60
        //   582: if_icmpge       603
        //   585: goto            592
        //   588: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   591: athrow         
        //   592: iconst_1       
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: goto            604
        //   603: iconst_0       
        //   604: istore          30
        //   606: iload           28
        //   608: aload           15
        //   610: ifnonnull       633
        //   613: bipush          30
        //   615: if_icmpge       636
        //   618: goto            625
        //   621: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   624: athrow         
        //   625: iconst_1       
        //   626: goto            633
        //   629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   632: athrow         
        //   633: goto            637
        //   636: iconst_0       
        //   637: istore          31
        //   639: aload_0        
        //   640: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   643: iconst_0       
        //   644: anewarray       Ljava/lang/Object;
        //   647: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   650: iconst_0       
        //   651: anewarray       Ljava/lang/Object;
        //   654: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Z
        //   657: aload           15
        //   659: ifnonnull       722
        //   662: ifne            714
        //   665: goto            672
        //   668: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   671: athrow         
        //   672: aload_0        
        //   673: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   676: iconst_0       
        //   677: anewarray       Ljava/lang/Object;
        //   680: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   683: iconst_0       
        //   684: anewarray       Ljava/lang/Object;
        //   687: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ho:([Ljava/lang/Object;)I
        //   690: aload           15
        //   692: ifnonnull       722
        //   695: goto            702
        //   698: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   701: athrow         
        //   702: bipush          20
        //   704: if_icmpge       725
        //   707: goto            714
        //   710: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   713: athrow         
        //   714: iconst_1       
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: goto            726
        //   725: iconst_0       
        //   726: istore          32
        //   728: iload           24
        //   730: aload           15
        //   732: ifnonnull       755
        //   735: bipush          30
        //   737: if_icmpge       758
        //   740: goto            747
        //   743: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: iconst_1       
        //   748: goto            755
        //   751: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   754: athrow         
        //   755: goto            759
        //   758: iconst_0       
        //   759: istore          33
        //   761: iload           26
        //   763: aload           15
        //   765: ifnonnull       788
        //   768: bipush          40
        //   770: if_icmpge       791
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: iconst_1       
        //   781: goto            788
        //   784: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   787: athrow         
        //   788: goto            792
        //   791: iconst_0       
        //   792: istore          34
        //   794: aload_0        
        //   795: iconst_1       
        //   796: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   799: dup            
        //   800: iconst_0       
        //   801: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   804: aastore        
        //   805: lload           11
        //   807: iconst_2       
        //   808: anewarray       Ljava/lang/Object;
        //   811: dup_x2         
        //   812: dup_x2         
        //   813: pop            
        //   814: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   817: iconst_1       
        //   818: swap           
        //   819: aastore        
        //   820: dup_x1         
        //   821: swap           
        //   822: iconst_0       
        //   823: swap           
        //   824: aastore        
        //   825: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //   828: istore          35
        //   830: aload_0        
        //   831: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   834: iconst_0       
        //   835: anewarray       Ljava/lang/Object;
        //   838: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   841: iconst_0       
        //   842: anewarray       Ljava/lang/Object;
        //   845: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yy:([Ljava/lang/Object;)Z
        //   848: istore          36
        //   850: iload           27
        //   852: aload           15
        //   854: ifnonnull       877
        //   857: bipush          20
        //   859: if_icmpge       880
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: iconst_1       
        //   870: goto            877
        //   873: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   876: athrow         
        //   877: goto            881
        //   880: iconst_0       
        //   881: istore          37
        //   883: aload_0        
        //   884: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   887: iconst_0       
        //   888: anewarray       Ljava/lang/Object;
        //   891: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   894: iconst_0       
        //   895: anewarray       Ljava/lang/Object;
        //   898: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HF:([Ljava/lang/Object;)I
        //   901: aload           15
        //   903: ifnonnull       926
        //   906: bipush          30
        //   908: if_icmpge       929
        //   911: goto            918
        //   914: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   917: athrow         
        //   918: iconst_1       
        //   919: goto            926
        //   922: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: goto            930
        //   929: iconst_0       
        //   930: istore          38
        //   932: aload_0        
        //   933: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   936: iconst_0       
        //   937: anewarray       Ljava/lang/Object;
        //   940: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   943: iconst_0       
        //   944: anewarray       Ljava/lang/Object;
        //   947: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   950: aload           15
        //   952: ifnonnull       975
        //   955: bipush          30
        //   957: if_icmpge       978
        //   960: goto            967
        //   963: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   966: athrow         
        //   967: iconst_1       
        //   968: goto            975
        //   971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: goto            979
        //   978: iconst_0       
        //   979: istore          39
        //   981: aload_0        
        //   982: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   985: lload           9
        //   987: iconst_2       
        //   988: anewarray       Ljava/lang/Object;
        //   991: dup_x2         
        //   992: dup_x2         
        //   993: pop            
        //   994: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   997: iconst_1       
        //   998: swap           
        //   999: aastore        
        //  1000: dup_x1         
        //  1001: swap           
        //  1002: iconst_0       
        //  1003: swap           
        //  1004: aastore        
        //  1005: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)D
        //  1008: dstore          40
        //  1010: iload           21
        //  1012: aload           15
        //  1014: ifnonnull       3619
        //  1017: tableswitch {
        //                0: 1076
        //                1: 1530
        //                2: 1894
        //                3: 2313
        //                4: 2677
        //                5: 2979
        //                6: 3195
        //                7: 3380
        //                8: 3479
        //                9: 3578
        //          default: 3617
        //        }
        //  1072: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1075: athrow         
        //  1076: dload           40
        //  1078: ldc2_w          0.323
        //  1081: dadd           
        //  1082: dstore          40
        //  1084: iload           29
        //  1086: aload           15
        //  1088: ifnonnull       1141
        //  1091: ifeq            1139
        //  1094: goto            1101
        //  1097: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1100: athrow         
        //  1101: iload           20
        //  1103: aload           15
        //  1105: lload_2        
        //  1106: lconst_0       
        //  1107: lcmp           
        //  1108: ifle            1143
        //  1111: ifnonnull       1141
        //  1114: goto            1121
        //  1117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1120: athrow         
        //  1121: ifne            1139
        //  1124: goto            1131
        //  1127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1130: athrow         
        //  1131: dload           40
        //  1133: ldc2_w          0.076
        //  1136: dadd           
        //  1137: dstore          40
        //  1139: iload           30
        //  1141: aload           15
        //  1143: lload_2        
        //  1144: lconst_0       
        //  1145: lcmp           
        //  1146: ifle            1174
        //  1149: ifnonnull       1172
        //  1152: ifeq            1170
        //  1155: goto            1162
        //  1158: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1161: athrow         
        //  1162: dload           40
        //  1164: ldc2_w          0.08
        //  1167: dadd           
        //  1168: dstore          40
        //  1170: iload           32
        //  1172: aload           15
        //  1174: lload_2        
        //  1175: lconst_0       
        //  1176: lcmp           
        //  1177: ifle            1205
        //  1180: ifnonnull       1203
        //  1183: ifeq            1201
        //  1186: goto            1193
        //  1189: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1192: athrow         
        //  1193: dload           40
        //  1195: ldc2_w          0.35
        //  1198: dadd           
        //  1199: dstore          40
        //  1201: iload           29
        //  1203: aload           15
        //  1205: ifnonnull       1258
        //  1208: ifeq            1256
        //  1211: goto            1218
        //  1214: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1217: athrow         
        //  1218: iload           30
        //  1220: aload           15
        //  1222: lload_2        
        //  1223: lconst_0       
        //  1224: lcmp           
        //  1225: ifle            1260
        //  1228: ifnonnull       1258
        //  1231: goto            1238
        //  1234: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1237: athrow         
        //  1238: ifeq            1256
        //  1241: goto            1248
        //  1244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: dload           40
        //  1250: ldc2_w          0.35
        //  1253: dadd           
        //  1254: dstore          40
        //  1256: iload           33
        //  1258: aload           15
        //  1260: lload_2        
        //  1261: lconst_0       
        //  1262: lcmp           
        //  1263: iflt            1291
        //  1266: ifnonnull       1289
        //  1269: ifeq            1287
        //  1272: goto            1279
        //  1275: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1278: athrow         
        //  1279: dload           40
        //  1281: ldc2_w          0.05
        //  1284: dadd           
        //  1285: dstore          40
        //  1287: iload           34
        //  1289: aload           15
        //  1291: ifnonnull       1344
        //  1294: ifeq            1342
        //  1297: goto            1304
        //  1300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1303: athrow         
        //  1304: iload           30
        //  1306: aload           15
        //  1308: lload_2        
        //  1309: lconst_0       
        //  1310: lcmp           
        //  1311: ifle            1346
        //  1314: ifnonnull       1344
        //  1317: goto            1324
        //  1320: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1323: athrow         
        //  1324: ifeq            1342
        //  1327: goto            1334
        //  1330: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1333: athrow         
        //  1334: dload           40
        //  1336: ldc2_w          0.6
        //  1339: dadd           
        //  1340: dstore          40
        //  1342: iload           36
        //  1344: aload           15
        //  1346: lload_2        
        //  1347: lconst_0       
        //  1348: lcmp           
        //  1349: iflt            1377
        //  1352: ifnonnull       1375
        //  1355: ifeq            1373
        //  1358: goto            1365
        //  1361: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1364: athrow         
        //  1365: dload           40
        //  1367: ldc2_w          0.04
        //  1370: dadd           
        //  1371: dstore          40
        //  1373: iload           23
        //  1375: aload           15
        //  1377: ifnonnull       1430
        //  1380: ifne            1428
        //  1383: goto            1390
        //  1386: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1389: athrow         
        //  1390: iload           36
        //  1392: aload           15
        //  1394: lload_2        
        //  1395: lconst_0       
        //  1396: lcmp           
        //  1397: ifle            1432
        //  1400: ifnonnull       1430
        //  1403: goto            1410
        //  1406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1409: athrow         
        //  1410: ifeq            1428
        //  1413: goto            1420
        //  1416: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1419: athrow         
        //  1420: dload           40
        //  1422: ldc2_w          0.1
        //  1425: dadd           
        //  1426: dstore          40
        //  1428: iload           34
        //  1430: aload           15
        //  1432: lload_2        
        //  1433: lconst_0       
        //  1434: lcmp           
        //  1435: iflt            1463
        //  1438: ifnonnull       1461
        //  1441: ifeq            1459
        //  1444: goto            1451
        //  1447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1450: athrow         
        //  1451: dload           40
        //  1453: ldc2_w          0.1
        //  1456: dadd           
        //  1457: dstore          40
        //  1459: iload           37
        //  1461: aload           15
        //  1463: lload_2        
        //  1464: lconst_0       
        //  1465: lcmp           
        //  1466: ifle            1498
        //  1469: ifnonnull       1496
        //  1472: ifeq            1490
        //  1475: goto            1482
        //  1478: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1481: athrow         
        //  1482: dload           40
        //  1484: ldc2_w          0.1
        //  1487: dadd           
        //  1488: dstore          40
        //  1490: dload           18
        //  1492: ldc2_w          0.41999998688697815
        //  1495: dcmpl          
        //  1496: aload           15
        //  1498: ifnonnull       3619
        //  1501: ifne            3617
        //  1504: goto            1511
        //  1507: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1510: athrow         
        //  1511: dload           40
        //  1513: ldc2_w          0.03
        //  1516: dadd           
        //  1517: dstore          40
        //  1519: lload_2        
        //  1520: lconst_0       
        //  1521: lcmp           
        //  1522: ifle            1538
        //  1525: aload           15
        //  1527: ifnull          3617
        //  1530: dload           40
        //  1532: ldc2_w          0.025
        //  1535: dadd           
        //  1536: dstore          40
        //  1538: iload           29
        //  1540: aload           15
        //  1542: ifnonnull       1595
        //  1545: ifeq            1593
        //  1548: goto            1555
        //  1551: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1554: athrow         
        //  1555: iload           20
        //  1557: aload           15
        //  1559: lload_2        
        //  1560: lconst_0       
        //  1561: lcmp           
        //  1562: ifle            1597
        //  1565: ifnonnull       1595
        //  1568: goto            1575
        //  1571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1574: athrow         
        //  1575: ifne            1593
        //  1578: goto            1585
        //  1581: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1584: athrow         
        //  1585: dload           40
        //  1587: ldc2_w          0.0728
        //  1590: dadd           
        //  1591: dstore          40
        //  1593: iload           30
        //  1595: aload           15
        //  1597: lload_2        
        //  1598: lconst_0       
        //  1599: lcmp           
        //  1600: iflt            1628
        //  1603: ifnonnull       1626
        //  1606: ifeq            1624
        //  1609: goto            1616
        //  1612: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1615: athrow         
        //  1616: dload           40
        //  1618: ldc2_w          0.1
        //  1621: dadd           
        //  1622: dstore          40
        //  1624: iload           32
        //  1626: aload           15
        //  1628: lload_2        
        //  1629: lconst_0       
        //  1630: lcmp           
        //  1631: ifle            1659
        //  1634: ifnonnull       1657
        //  1637: ifeq            1655
        //  1640: goto            1647
        //  1643: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1646: athrow         
        //  1647: dload           40
        //  1649: ldc2_w          0.35
        //  1652: dadd           
        //  1653: dstore          40
        //  1655: iload           29
        //  1657: aload           15
        //  1659: ifnonnull       1712
        //  1662: ifeq            1710
        //  1665: goto            1672
        //  1668: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1671: athrow         
        //  1672: iload           30
        //  1674: aload           15
        //  1676: lload_2        
        //  1677: lconst_0       
        //  1678: lcmp           
        //  1679: ifle            1714
        //  1682: ifnonnull       1712
        //  1685: goto            1692
        //  1688: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1691: athrow         
        //  1692: ifeq            1710
        //  1695: goto            1702
        //  1698: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1701: athrow         
        //  1702: dload           40
        //  1704: ldc2_w          0.45
        //  1707: dadd           
        //  1708: dstore          40
        //  1710: iload           33
        //  1712: aload           15
        //  1714: lload_2        
        //  1715: lconst_0       
        //  1716: lcmp           
        //  1717: ifle            1745
        //  1720: ifnonnull       1743
        //  1723: ifeq            1741
        //  1726: goto            1733
        //  1729: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1732: athrow         
        //  1733: dload           40
        //  1735: ldc2_w          0.05
        //  1738: dadd           
        //  1739: dstore          40
        //  1741: iload           34
        //  1743: aload           15
        //  1745: ifnonnull       1798
        //  1748: ifeq            1796
        //  1751: goto            1758
        //  1754: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1757: athrow         
        //  1758: iload           30
        //  1760: aload           15
        //  1762: lload_2        
        //  1763: lconst_0       
        //  1764: lcmp           
        //  1765: ifle            1800
        //  1768: ifnonnull       1798
        //  1771: goto            1778
        //  1774: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1777: athrow         
        //  1778: ifeq            1796
        //  1781: goto            1788
        //  1784: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1787: athrow         
        //  1788: dload           40
        //  1790: ldc2_w          0.55
        //  1793: dadd           
        //  1794: dstore          40
        //  1796: iload           36
        //  1798: aload           15
        //  1800: lload_2        
        //  1801: lconst_0       
        //  1802: lcmp           
        //  1803: iflt            1831
        //  1806: ifnonnull       1829
        //  1809: ifeq            1827
        //  1812: goto            1819
        //  1815: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1818: athrow         
        //  1819: dload           40
        //  1821: ldc2_w          0.15
        //  1824: dadd           
        //  1825: dstore          40
        //  1827: iload           34
        //  1829: aload           15
        //  1831: lload_2        
        //  1832: lconst_0       
        //  1833: lcmp           
        //  1834: ifle            1862
        //  1837: ifnonnull       1860
        //  1840: ifeq            1858
        //  1843: goto            1850
        //  1846: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1849: athrow         
        //  1850: dload           40
        //  1852: ldc2_w          0.1
        //  1855: dadd           
        //  1856: dstore          40
        //  1858: iload           37
        //  1860: aload           15
        //  1862: ifnonnull       3619
        //  1865: ifeq            3617
        //  1868: goto            1875
        //  1871: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1874: athrow         
        //  1875: dload           40
        //  1877: ldc2_w          0.1
        //  1880: dadd           
        //  1881: dstore          40
        //  1883: lload_2        
        //  1884: lconst_0       
        //  1885: lcmp           
        //  1886: iflt            1902
        //  1889: aload           15
        //  1891: ifnull          3617
        //  1894: dload           40
        //  1896: ldc2_w          0.134
        //  1899: dadd           
        //  1900: dstore          40
        //  1902: iload           29
        //  1904: aload           15
        //  1906: ifnonnull       1959
        //  1909: ifeq            1957
        //  1912: goto            1919
        //  1915: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1918: athrow         
        //  1919: iload           20
        //  1921: aload           15
        //  1923: lload_2        
        //  1924: lconst_0       
        //  1925: lcmp           
        //  1926: ifle            1961
        //  1929: ifnonnull       1959
        //  1932: goto            1939
        //  1935: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1938: athrow         
        //  1939: ifne            1957
        //  1942: goto            1949
        //  1945: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1948: athrow         
        //  1949: dload           40
        //  1951: ldc2_w          0.06694
        //  1954: dadd           
        //  1955: dstore          40
        //  1957: iload           30
        //  1959: aload           15
        //  1961: lload_2        
        //  1962: lconst_0       
        //  1963: lcmp           
        //  1964: iflt            1992
        //  1967: ifnonnull       1990
        //  1970: ifeq            1988
        //  1973: goto            1980
        //  1976: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1979: athrow         
        //  1980: dload           40
        //  1982: ldc2_w          0.08
        //  1985: dadd           
        //  1986: dstore          40
        //  1988: iload           31
        //  1990: aload           15
        //  1992: lload_2        
        //  1993: lconst_0       
        //  1994: lcmp           
        //  1995: iflt            2023
        //  1998: ifnonnull       2021
        //  2001: ifeq            2019
        //  2004: goto            2011
        //  2007: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2010: athrow         
        //  2011: dload           40
        //  2013: ldc2_w          0.04
        //  2016: dadd           
        //  2017: dstore          40
        //  2019: iload           32
        //  2021: aload           15
        //  2023: lload_2        
        //  2024: lconst_0       
        //  2025: lcmp           
        //  2026: iflt            2054
        //  2029: ifnonnull       2052
        //  2032: ifeq            2050
        //  2035: goto            2042
        //  2038: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2041: athrow         
        //  2042: dload           40
        //  2044: ldc2_w          0.35
        //  2047: dadd           
        //  2048: dstore          40
        //  2050: iload           29
        //  2052: aload           15
        //  2054: ifnonnull       2107
        //  2057: ifeq            2105
        //  2060: goto            2067
        //  2063: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2066: athrow         
        //  2067: iload           30
        //  2069: aload           15
        //  2071: lload_2        
        //  2072: lconst_0       
        //  2073: lcmp           
        //  2074: ifle            2109
        //  2077: ifnonnull       2107
        //  2080: goto            2087
        //  2083: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2086: athrow         
        //  2087: ifeq            2105
        //  2090: goto            2097
        //  2093: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2096: athrow         
        //  2097: dload           40
        //  2099: ldc2_w          0.4
        //  2102: dadd           
        //  2103: dstore          40
        //  2105: iload           34
        //  2107: aload           15
        //  2109: ifnonnull       2162
        //  2112: ifeq            2160
        //  2115: goto            2122
        //  2118: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2121: athrow         
        //  2122: iload           30
        //  2124: aload           15
        //  2126: lload_2        
        //  2127: lconst_0       
        //  2128: lcmp           
        //  2129: ifle            2164
        //  2132: ifnonnull       2162
        //  2135: goto            2142
        //  2138: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2141: athrow         
        //  2142: ifeq            2160
        //  2145: goto            2152
        //  2148: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2151: athrow         
        //  2152: dload           40
        //  2154: ldc2_w          0.55
        //  2157: dadd           
        //  2158: dstore          40
        //  2160: iload           36
        //  2162: aload           15
        //  2164: lload_2        
        //  2165: lconst_0       
        //  2166: lcmp           
        //  2167: iflt            2195
        //  2170: ifnonnull       2193
        //  2173: ifeq            2191
        //  2176: goto            2183
        //  2179: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2182: athrow         
        //  2183: dload           40
        //  2185: ldc2_w          0.05
        //  2188: dadd           
        //  2189: dstore          40
        //  2191: iload           34
        //  2193: aload           15
        //  2195: lload_2        
        //  2196: lconst_0       
        //  2197: lcmp           
        //  2198: iflt            2226
        //  2201: ifnonnull       2224
        //  2204: ifeq            2222
        //  2207: goto            2214
        //  2210: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2213: athrow         
        //  2214: dload           40
        //  2216: ldc2_w          0.1
        //  2219: dadd           
        //  2220: dstore          40
        //  2222: iload           23
        //  2224: aload           15
        //  2226: ifnonnull       2279
        //  2229: ifne            2277
        //  2232: goto            2239
        //  2235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2238: athrow         
        //  2239: iload           36
        //  2241: aload           15
        //  2243: lload_2        
        //  2244: lconst_0       
        //  2245: lcmp           
        //  2246: ifle            2281
        //  2249: ifnonnull       2279
        //  2252: goto            2259
        //  2255: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2258: athrow         
        //  2259: ifeq            2277
        //  2262: goto            2269
        //  2265: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2268: athrow         
        //  2269: dload           40
        //  2271: ldc2_w          0.005
        //  2274: dadd           
        //  2275: dstore          40
        //  2277: iload           37
        //  2279: aload           15
        //  2281: ifnonnull       3619
        //  2284: ifeq            3617
        //  2287: goto            2294
        //  2290: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2293: athrow         
        //  2294: dload           40
        //  2296: ldc2_w          0.1
        //  2299: dadd           
        //  2300: dstore          40
        //  2302: lload_2        
        //  2303: lconst_0       
        //  2304: lcmp           
        //  2305: ifle            2321
        //  2308: aload           15
        //  2310: ifnull          3617
        //  2313: dload           40
        //  2315: ldc2_w          0.0693
        //  2318: dadd           
        //  2319: dstore          40
        //  2321: iload           29
        //  2323: aload           15
        //  2325: ifnonnull       2378
        //  2328: ifeq            2376
        //  2331: goto            2338
        //  2334: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2337: athrow         
        //  2338: iload           20
        //  2340: aload           15
        //  2342: lload_2        
        //  2343: lconst_0       
        //  2344: lcmp           
        //  2345: ifle            2380
        //  2348: ifnonnull       2378
        //  2351: goto            2358
        //  2354: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2357: athrow         
        //  2358: ifne            2376
        //  2361: goto            2368
        //  2364: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2367: athrow         
        //  2368: dload           40
        //  2370: ldc2_w          0.036
        //  2373: dadd           
        //  2374: dstore          40
        //  2376: iload           30
        //  2378: aload           15
        //  2380: lload_2        
        //  2381: lconst_0       
        //  2382: lcmp           
        //  2383: iflt            2411
        //  2386: ifnonnull       2409
        //  2389: ifeq            2407
        //  2392: goto            2399
        //  2395: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2398: athrow         
        //  2399: dload           40
        //  2401: ldc2_w          0.045
        //  2404: dadd           
        //  2405: dstore          40
        //  2407: iload           32
        //  2409: aload           15
        //  2411: lload_2        
        //  2412: lconst_0       
        //  2413: lcmp           
        //  2414: iflt            2442
        //  2417: ifnonnull       2440
        //  2420: ifeq            2438
        //  2423: goto            2430
        //  2426: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2429: athrow         
        //  2430: dload           40
        //  2432: ldc2_w          0.35
        //  2435: dadd           
        //  2436: dstore          40
        //  2438: iload           34
        //  2440: aload           15
        //  2442: ifnonnull       2495
        //  2445: ifeq            2493
        //  2448: goto            2455
        //  2451: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2454: athrow         
        //  2455: iload           30
        //  2457: aload           15
        //  2459: lload_2        
        //  2460: lconst_0       
        //  2461: lcmp           
        //  2462: ifle            2497
        //  2465: ifnonnull       2495
        //  2468: goto            2475
        //  2471: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2474: athrow         
        //  2475: ifeq            2493
        //  2478: goto            2485
        //  2481: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2484: athrow         
        //  2485: dload           40
        //  2487: ldc2_w          0.35
        //  2490: dadd           
        //  2491: dstore          40
        //  2493: iload           29
        //  2495: aload           15
        //  2497: ifnonnull       2550
        //  2500: ifeq            2548
        //  2503: goto            2510
        //  2506: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2509: athrow         
        //  2510: iload           30
        //  2512: aload           15
        //  2514: lload_2        
        //  2515: lconst_0       
        //  2516: lcmp           
        //  2517: iflt            2552
        //  2520: ifnonnull       2550
        //  2523: goto            2530
        //  2526: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2529: athrow         
        //  2530: ifeq            2548
        //  2533: goto            2540
        //  2536: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2539: athrow         
        //  2540: dload           40
        //  2542: ldc2_w          0.35
        //  2545: dadd           
        //  2546: dstore          40
        //  2548: iload           36
        //  2550: aload           15
        //  2552: lload_2        
        //  2553: lconst_0       
        //  2554: lcmp           
        //  2555: iflt            2583
        //  2558: ifnonnull       2581
        //  2561: ifeq            2579
        //  2564: goto            2571
        //  2567: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2570: athrow         
        //  2571: dload           40
        //  2573: ldc2_w          0.04
        //  2576: dadd           
        //  2577: dstore          40
        //  2579: iload           31
        //  2581: aload           15
        //  2583: lload_2        
        //  2584: lconst_0       
        //  2585: lcmp           
        //  2586: iflt            2614
        //  2589: ifnonnull       2612
        //  2592: ifeq            2610
        //  2595: goto            2602
        //  2598: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2601: athrow         
        //  2602: dload           40
        //  2604: ldc2_w          0.04
        //  2607: dadd           
        //  2608: dstore          40
        //  2610: iload           37
        //  2612: aload           15
        //  2614: lload_2        
        //  2615: lconst_0       
        //  2616: lcmp           
        //  2617: iflt            2645
        //  2620: ifnonnull       2643
        //  2623: ifeq            2641
        //  2626: goto            2633
        //  2629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2632: athrow         
        //  2633: dload           40
        //  2635: ldc2_w          0.1
        //  2638: dadd           
        //  2639: dstore          40
        //  2641: iload           34
        //  2643: aload           15
        //  2645: ifnonnull       3619
        //  2648: ifeq            3617
        //  2651: goto            2658
        //  2654: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2657: athrow         
        //  2658: dload           40
        //  2660: ldc2_w          0.1
        //  2663: dadd           
        //  2664: dstore          40
        //  2666: lload_2        
        //  2667: lconst_0       
        //  2668: lcmp           
        //  2669: ifle            2685
        //  2672: aload           15
        //  2674: ifnull          3617
        //  2677: dload           40
        //  2679: ldc2_w          0.035
        //  2682: dadd           
        //  2683: dstore          40
        //  2685: iload           29
        //  2687: aload           15
        //  2689: ifnonnull       2742
        //  2692: ifeq            2740
        //  2695: goto            2702
        //  2698: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2701: athrow         
        //  2702: iload           20
        //  2704: aload           15
        //  2706: lload_2        
        //  2707: lconst_0       
        //  2708: lcmp           
        //  2709: ifle            2744
        //  2712: ifnonnull       2742
        //  2715: goto            2722
        //  2718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2721: athrow         
        //  2722: ifne            2740
        //  2725: goto            2732
        //  2728: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2731: athrow         
        //  2732: dload           40
        //  2734: ldc2_w          0.0411
        //  2737: dadd           
        //  2738: dstore          40
        //  2740: iload           30
        //  2742: aload           15
        //  2744: lload_2        
        //  2745: lconst_0       
        //  2746: lcmp           
        //  2747: ifle            2775
        //  2750: ifnonnull       2773
        //  2753: ifeq            2771
        //  2756: goto            2763
        //  2759: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2762: athrow         
        //  2763: dload           40
        //  2765: ldc2_w          0.03
        //  2768: dadd           
        //  2769: dstore          40
        //  2771: iload           32
        //  2773: aload           15
        //  2775: lload_2        
        //  2776: lconst_0       
        //  2777: lcmp           
        //  2778: iflt            2806
        //  2781: ifnonnull       2804
        //  2784: ifeq            2802
        //  2787: goto            2794
        //  2790: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2793: athrow         
        //  2794: dload           40
        //  2796: ldc2_w          0.35
        //  2799: dadd           
        //  2800: dstore          40
        //  2802: iload           34
        //  2804: aload           15
        //  2806: lload_2        
        //  2807: lconst_0       
        //  2808: lcmp           
        //  2809: ifle            2837
        //  2812: ifnonnull       2835
        //  2815: ifeq            2833
        //  2818: goto            2825
        //  2821: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2824: athrow         
        //  2825: dload           40
        //  2827: ldc2_w          0.1
        //  2830: dadd           
        //  2831: dstore          40
        //  2833: iload           34
        //  2835: aload           15
        //  2837: ifnonnull       2890
        //  2840: ifeq            2888
        //  2843: goto            2850
        //  2846: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2849: athrow         
        //  2850: iload           30
        //  2852: aload           15
        //  2854: lload_2        
        //  2855: lconst_0       
        //  2856: lcmp           
        //  2857: iflt            2892
        //  2860: ifnonnull       2890
        //  2863: goto            2870
        //  2866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2869: athrow         
        //  2870: ifeq            2888
        //  2873: goto            2880
        //  2876: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2879: athrow         
        //  2880: dload           40
        //  2882: ldc2_w          0.35
        //  2885: dadd           
        //  2886: dstore          40
        //  2888: iload           29
        //  2890: aload           15
        //  2892: ifnonnull       2945
        //  2895: ifeq            2943
        //  2898: goto            2905
        //  2901: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2904: athrow         
        //  2905: iload           30
        //  2907: aload           15
        //  2909: lload_2        
        //  2910: lconst_0       
        //  2911: lcmp           
        //  2912: iflt            2947
        //  2915: ifnonnull       2945
        //  2918: goto            2925
        //  2921: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2924: athrow         
        //  2925: ifeq            2943
        //  2928: goto            2935
        //  2931: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2934: athrow         
        //  2935: dload           40
        //  2937: ldc2_w          0.35
        //  2940: dadd           
        //  2941: dstore          40
        //  2943: iload           36
        //  2945: aload           15
        //  2947: ifnonnull       3619
        //  2950: ifeq            3617
        //  2953: goto            2960
        //  2956: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2959: athrow         
        //  2960: dload           40
        //  2962: ldc2_w          0.04
        //  2965: dadd           
        //  2966: dstore          40
        //  2968: lload_2        
        //  2969: lconst_0       
        //  2970: lcmp           
        //  2971: ifle            2987
        //  2974: aload           15
        //  2976: ifnull          3617
        //  2979: dload           40
        //  2981: ldc2_w          0.0205
        //  2984: dadd           
        //  2985: dstore          40
        //  2987: iload           29
        //  2989: aload           15
        //  2991: ifnonnull       3044
        //  2994: ifeq            3042
        //  2997: goto            3004
        //  3000: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3003: athrow         
        //  3004: iload           20
        //  3006: aload           15
        //  3008: lload_2        
        //  3009: lconst_0       
        //  3010: lcmp           
        //  3011: ifle            3046
        //  3014: ifnonnull       3044
        //  3017: goto            3024
        //  3020: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3023: athrow         
        //  3024: ifne            3042
        //  3027: goto            3034
        //  3030: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3033: athrow         
        //  3034: dload           40
        //  3036: ldc2_w          0.0431
        //  3039: dadd           
        //  3040: dstore          40
        //  3042: iload           30
        //  3044: aload           15
        //  3046: lload_2        
        //  3047: lconst_0       
        //  3048: lcmp           
        //  3049: iflt            3077
        //  3052: ifnonnull       3075
        //  3055: ifeq            3073
        //  3058: goto            3065
        //  3061: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3064: athrow         
        //  3065: dload           40
        //  3067: ldc2_w          0.03
        //  3070: dadd           
        //  3071: dstore          40
        //  3073: iload           32
        //  3075: aload           15
        //  3077: lload_2        
        //  3078: lconst_0       
        //  3079: lcmp           
        //  3080: ifle            3108
        //  3083: ifnonnull       3106
        //  3086: ifeq            3104
        //  3089: goto            3096
        //  3092: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3095: athrow         
        //  3096: dload           40
        //  3098: ldc2_w          0.35
        //  3101: dadd           
        //  3102: dstore          40
        //  3104: iload           34
        //  3106: aload           15
        //  3108: ifnonnull       3161
        //  3111: ifeq            3159
        //  3114: goto            3121
        //  3117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3120: athrow         
        //  3121: iload           30
        //  3123: aload           15
        //  3125: lload_2        
        //  3126: lconst_0       
        //  3127: lcmp           
        //  3128: iflt            3163
        //  3131: ifnonnull       3161
        //  3134: goto            3141
        //  3137: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3140: athrow         
        //  3141: ifeq            3159
        //  3144: goto            3151
        //  3147: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3150: athrow         
        //  3151: dload           40
        //  3153: ldc2_w          0.35
        //  3156: dadd           
        //  3157: dstore          40
        //  3159: iload           36
        //  3161: aload           15
        //  3163: ifnonnull       3619
        //  3166: ifeq            3617
        //  3169: goto            3176
        //  3172: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3175: athrow         
        //  3176: dload           40
        //  3178: ldc2_w          0.04
        //  3181: dadd           
        //  3182: dstore          40
        //  3184: lload_2        
        //  3185: lconst_0       
        //  3186: lcmp           
        //  3187: ifle            3203
        //  3190: aload           15
        //  3192: ifnull          3617
        //  3195: dload           40
        //  3197: ldc2_w          0.009
        //  3200: dadd           
        //  3201: dstore          40
        //  3203: iload           29
        //  3205: aload           15
        //  3207: ifnonnull       3260
        //  3210: ifeq            3258
        //  3213: goto            3220
        //  3216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3219: athrow         
        //  3220: iload           20
        //  3222: aload           15
        //  3224: lload_2        
        //  3225: lconst_0       
        //  3226: lcmp           
        //  3227: ifle            3262
        //  3230: ifnonnull       3260
        //  3233: goto            3240
        //  3236: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3239: athrow         
        //  3240: ifne            3258
        //  3243: goto            3250
        //  3246: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3249: athrow         
        //  3250: dload           40
        //  3252: ldc2_w          0.0527
        //  3255: dadd           
        //  3256: dstore          40
        //  3258: iload           30
        //  3260: aload           15
        //  3262: lload_2        
        //  3263: lconst_0       
        //  3264: lcmp           
        //  3265: iflt            3293
        //  3268: ifnonnull       3291
        //  3271: ifeq            3289
        //  3274: goto            3281
        //  3277: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3280: athrow         
        //  3281: dload           40
        //  3283: ldc2_w          0.02
        //  3286: dadd           
        //  3287: dstore          40
        //  3289: iload           34
        //  3291: aload           15
        //  3293: ifnonnull       3346
        //  3296: ifeq            3344
        //  3299: goto            3306
        //  3302: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3305: athrow         
        //  3306: iload           30
        //  3308: aload           15
        //  3310: lload_2        
        //  3311: lconst_0       
        //  3312: lcmp           
        //  3313: ifle            3348
        //  3316: ifnonnull       3346
        //  3319: goto            3326
        //  3322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3325: athrow         
        //  3326: ifeq            3344
        //  3329: goto            3336
        //  3332: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3335: athrow         
        //  3336: dload           40
        //  3338: ldc2_w          0.35
        //  3341: dadd           
        //  3342: dstore          40
        //  3344: iload           36
        //  3346: aload           15
        //  3348: ifnonnull       3619
        //  3351: ifeq            3617
        //  3354: goto            3361
        //  3357: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3360: athrow         
        //  3361: dload           40
        //  3363: ldc2_w          0.04
        //  3366: dadd           
        //  3367: dstore          40
        //  3369: lload_2        
        //  3370: lconst_0       
        //  3371: lcmp           
        //  3372: ifle            3388
        //  3375: aload           15
        //  3377: ifnull          3617
        //  3380: dload           40
        //  3382: ldc2_w          0.005
        //  3385: dadd           
        //  3386: dstore          40
        //  3388: iload           30
        //  3390: aload           15
        //  3392: lload_2        
        //  3393: lconst_0       
        //  3394: lcmp           
        //  3395: ifle            3423
        //  3398: ifnonnull       3421
        //  3401: ifeq            3419
        //  3404: goto            3411
        //  3407: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3410: athrow         
        //  3411: dload           40
        //  3413: ldc2_w          0.02
        //  3416: dadd           
        //  3417: dstore          40
        //  3419: iload           34
        //  3421: aload           15
        //  3423: ifnonnull       3619
        //  3426: ifeq            3617
        //  3429: goto            3436
        //  3432: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3435: athrow         
        //  3436: iload           30
        //  3438: aload           15
        //  3440: ifnonnull       3619
        //  3443: goto            3450
        //  3446: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3449: athrow         
        //  3450: ifeq            3617
        //  3453: goto            3460
        //  3456: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3459: athrow         
        //  3460: dload           40
        //  3462: ldc2_w          0.1
        //  3465: dadd           
        //  3466: dstore          40
        //  3468: lload_2        
        //  3469: lconst_0       
        //  3470: lcmp           
        //  3471: ifle            3487
        //  3474: aload           15
        //  3476: ifnull          3617
        //  3479: dload           40
        //  3481: ldc2_w          0.003
        //  3484: dadd           
        //  3485: dstore          40
        //  3487: iload           30
        //  3489: aload           15
        //  3491: lload_2        
        //  3492: lconst_0       
        //  3493: lcmp           
        //  3494: iflt            3522
        //  3497: ifnonnull       3520
        //  3500: ifeq            3518
        //  3503: goto            3510
        //  3506: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3509: athrow         
        //  3510: dload           40
        //  3512: ldc2_w          0.02
        //  3515: dadd           
        //  3516: dstore          40
        //  3518: iload           23
        //  3520: aload           15
        //  3522: ifnonnull       3619
        //  3525: ifne            3617
        //  3528: goto            3535
        //  3531: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3534: athrow         
        //  3535: iload           36
        //  3537: aload           15
        //  3539: ifnonnull       3619
        //  3542: goto            3549
        //  3545: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3548: athrow         
        //  3549: ifeq            3617
        //  3552: goto            3559
        //  3555: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3558: athrow         
        //  3559: dload           40
        //  3561: ldc2_w          0.02
        //  3564: dadd           
        //  3565: dstore          40
        //  3567: lload_2        
        //  3568: lconst_0       
        //  3569: lcmp           
        //  3570: ifle            3586
        //  3573: aload           15
        //  3575: ifnull          3617
        //  3578: dload           40
        //  3580: ldc2_w          0.0025
        //  3583: dadd           
        //  3584: dstore          40
        //  3586: iload           30
        //  3588: aload           15
        //  3590: lload_2        
        //  3591: lconst_0       
        //  3592: lcmp           
        //  3593: iflt            3621
        //  3596: ifnonnull       3619
        //  3599: ifeq            3617
        //  3602: goto            3609
        //  3605: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3608: athrow         
        //  3609: dload           40
        //  3611: ldc2_w          0.02
        //  3614: dadd           
        //  3615: dstore          40
        //  3617: iload           23
        //  3619: aload           15
        //  3621: lload_2        
        //  3622: lconst_0       
        //  3623: lcmp           
        //  3624: iflt            3831
        //  3627: ifnonnull       3829
        //  3630: ifne            3827
        //  3633: goto            3640
        //  3636: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3639: athrow         
        //  3640: iload           21
        //  3642: iconst_2       
        //  3643: aload           15
        //  3645: ifnonnull       3727
        //  3648: goto            3655
        //  3651: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3654: athrow         
        //  3655: lload_2        
        //  3656: lconst_0       
        //  3657: lcmp           
        //  3658: iflt            3720
        //  3661: if_icmple       3716
        //  3664: goto            3671
        //  3667: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3670: athrow         
        //  3671: iload           21
        //  3673: bipush          9
        //  3675: aload           15
        //  3677: lload_2        
        //  3678: lconst_0       
        //  3679: lcmp           
        //  3680: iflt            3729
        //  3683: ifnonnull       3727
        //  3686: goto            3693
        //  3689: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3692: athrow         
        //  3693: if_icmpge       3716
        //  3696: goto            3703
        //  3699: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3702: athrow         
        //  3703: dload           40
        //  3705: ldc2_w          0.09
        //  3708: dadd           
        //  3709: dstore          40
        //  3711: aload           15
        //  3713: ifnull          3827
        //  3716: iload           21
        //  3718: bipush          9
        //  3720: goto            3727
        //  3723: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3726: athrow         
        //  3727: aload           15
        //  3729: ifnonnull       3798
        //  3732: if_icmplt       3787
        //  3735: goto            3742
        //  3738: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3741: athrow         
        //  3742: iload           21
        //  3744: bipush          15
        //  3746: aload           15
        //  3748: lload_2        
        //  3749: lconst_0       
        //  3750: lcmp           
        //  3751: ifle            3806
        //  3754: ifnonnull       3798
        //  3757: goto            3764
        //  3760: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3763: athrow         
        //  3764: if_icmpge       3787
        //  3767: goto            3774
        //  3770: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3773: athrow         
        //  3774: dload           40
        //  3776: ldc2_w          0.09
        //  3779: dadd           
        //  3780: dstore          40
        //  3782: aload           15
        //  3784: ifnull          3827
        //  3787: iload           21
        //  3789: bipush          15
        //  3791: goto            3798
        //  3794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3797: athrow         
        //  3798: lload_2        
        //  3799: lconst_0       
        //  3800: lcmp           
        //  3801: ifle            3843
        //  3804: aload           15
        //  3806: ifnonnull       3843
        //  3809: if_icmplt       3827
        //  3812: goto            3819
        //  3815: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3818: athrow         
        //  3819: dload           40
        //  3821: ldc2_w          0.09
        //  3824: dadd           
        //  3825: dstore          40
        //  3827: iload           22
        //  3829: aload           15
        //  3831: ifnonnull       3912
        //  3834: bipush          20
        //  3836: goto            3843
        //  3839: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3842: athrow         
        //  3843: if_icmpge       3910
        //  3846: iload           21
        //  3848: aload           15
        //  3850: ifnonnull       3912
        //  3853: goto            3860
        //  3856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3859: athrow         
        //  3860: bipush          15
        //  3862: if_icmpge       3910
        //  3865: goto            3872
        //  3868: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3871: athrow         
        //  3872: iload           20
        //  3874: aload           15
        //  3876: lload_2        
        //  3877: lconst_0       
        //  3878: lcmp           
        //  3879: ifle            3914
        //  3882: ifnonnull       3912
        //  3885: goto            3892
        //  3888: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3891: athrow         
        //  3892: ifne            3910
        //  3895: goto            3902
        //  3898: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3901: athrow         
        //  3902: dload           40
        //  3904: ldc2_w          0.1
        //  3907: dadd           
        //  3908: dstore          40
        //  3910: iload           36
        //  3912: aload           15
        //  3914: lload_2        
        //  3915: lconst_0       
        //  3916: lcmp           
        //  3917: ifle            3945
        //  3920: ifnonnull       3943
        //  3923: ifeq            3941
        //  3926: goto            3933
        //  3929: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3932: athrow         
        //  3933: dload           40
        //  3935: ldc2_w          0.1
        //  3938: dadd           
        //  3939: dstore          40
        //  3941: iload           23
        //  3943: aload           15
        //  3945: ifnonnull       4083
        //  3948: bipush          30
        //  3950: if_icmpge       4049
        //  3953: goto            3960
        //  3956: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3959: athrow         
        //  3960: iload           21
        //  3962: aload           15
        //  3964: ifnonnull       4083
        //  3967: goto            3974
        //  3970: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3973: athrow         
        //  3974: iconst_5       
        //  3975: if_icmplt       4049
        //  3978: goto            3985
        //  3981: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3984: athrow         
        //  3985: iload           21
        //  3987: aload           15
        //  3989: ifnonnull       4083
        //  3992: goto            3999
        //  3995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3998: athrow         
        //  3999: bipush          25
        //  4001: if_icmpgt       4049
        //  4004: goto            4011
        //  4007: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4010: athrow         
        //  4011: iload           29
        //  4013: aload           15
        //  4015: lload_2        
        //  4016: lconst_0       
        //  4017: lcmp           
        //  4018: ifle            4085
        //  4021: ifnonnull       4083
        //  4024: goto            4031
        //  4027: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4030: athrow         
        //  4031: ifeq            4049
        //  4034: goto            4041
        //  4037: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4040: athrow         
        //  4041: dload           40
        //  4043: ldc2_w          0.15
        //  4046: dadd           
        //  4047: dstore          40
        //  4049: aload_0        
        //  4050: iconst_1       
        //  4051: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  4054: dup            
        //  4055: iconst_0       
        //  4056: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  4059: aastore        
        //  4060: lload           11
        //  4062: iconst_2       
        //  4063: anewarray       Ljava/lang/Object;
        //  4066: dup_x2         
        //  4067: dup_x2         
        //  4068: pop            
        //  4069: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4072: iconst_1       
        //  4073: swap           
        //  4074: aastore        
        //  4075: dup_x1         
        //  4076: swap           
        //  4077: iconst_0       
        //  4078: swap           
        //  4079: aastore        
        //  4080: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  4083: aload           15
        //  4085: ifnonnull       4124
        //  4088: ifeq            4106
        //  4091: goto            4098
        //  4094: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4097: athrow         
        //  4098: dload           40
        //  4100: ldc2_w          0.08
        //  4103: dadd           
        //  4104: dstore          40
        //  4106: aload_0        
        //  4107: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4110: iconst_0       
        //  4111: anewarray       Ljava/lang/Object;
        //  4114: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  4117: iconst_0       
        //  4118: anewarray       Ljava/lang/Object;
        //  4121: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)I
        //  4124: istore          42
        //  4126: iload           42
        //  4128: bipush          20
        //  4130: lload_2        
        //  4131: lconst_0       
        //  4132: lcmp           
        //  4133: ifle            4175
        //  4136: aload           15
        //  4138: ifnonnull       4175
        //  4141: if_icmpge       4159
        //  4144: goto            4151
        //  4147: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4150: athrow         
        //  4151: dload           40
        //  4153: ldc2_w          0.075
        //  4156: dadd           
        //  4157: dstore          40
        //  4159: iload           23
        //  4161: aload           15
        //  4163: ifnonnull       4220
        //  4166: bipush          30
        //  4168: goto            4175
        //  4171: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4174: athrow         
        //  4175: if_icmpge       4218
        //  4178: iload           21
        //  4180: aload           15
        //  4182: lload_2        
        //  4183: lconst_0       
        //  4184: lcmp           
        //  4185: ifle            4222
        //  4188: ifnonnull       4220
        //  4191: goto            4198
        //  4194: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4197: athrow         
        //  4198: bipush          8
        //  4200: if_icmple       4218
        //  4203: goto            4210
        //  4206: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4209: athrow         
        //  4210: dload           40
        //  4212: ldc2_w          0.15
        //  4215: dadd           
        //  4216: dstore          40
        //  4218: iload           35
        //  4220: aload           15
        //  4222: lload_2        
        //  4223: lconst_0       
        //  4224: lcmp           
        //  4225: ifle            4285
        //  4228: ifnonnull       4283
        //  4231: ifeq            4249
        //  4234: goto            4241
        //  4237: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4240: athrow         
        //  4241: dload           40
        //  4243: ldc2_w          0.1
        //  4246: dadd           
        //  4247: dstore          40
        //  4249: aload_0        
        //  4250: iconst_1       
        //  4251: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  4254: dup            
        //  4255: iconst_0       
        //  4256: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  4259: aastore        
        //  4260: lload           11
        //  4262: iconst_2       
        //  4263: anewarray       Ljava/lang/Object;
        //  4266: dup_x2         
        //  4267: dup_x2         
        //  4268: pop            
        //  4269: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4272: iconst_1       
        //  4273: swap           
        //  4274: aastore        
        //  4275: dup_x1         
        //  4276: swap           
        //  4277: iconst_0       
        //  4278: swap           
        //  4279: aastore        
        //  4280: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  4283: aload           15
        //  4285: lload_2        
        //  4286: lconst_0       
        //  4287: lcmp           
        //  4288: iflt            4321
        //  4291: ifnonnull       4319
        //  4294: ifeq            4312
        //  4297: goto            4304
        //  4300: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4303: athrow         
        //  4304: dload           40
        //  4306: ldc2_w          0.05
        //  4309: dadd           
        //  4310: dstore          40
        //  4312: iconst_0       
        //  4313: anewarray       Ljava/lang/Object;
        //  4316: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4319: aload           15
        //  4321: ifnonnull       4426
        //  4324: ifeq            4419
        //  4327: goto            4334
        //  4330: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4333: athrow         
        //  4334: iload           38
        //  4336: aload           15
        //  4338: ifnonnull       4426
        //  4341: goto            4348
        //  4344: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4347: athrow         
        //  4348: lload_2        
        //  4349: lconst_0       
        //  4350: lcmp           
        //  4351: iflt            4420
        //  4354: ifeq            4419
        //  4357: goto            4364
        //  4360: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4363: athrow         
        //  4364: aload_0        
        //  4365: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4368: iconst_0       
        //  4369: anewarray       Ljava/lang/Object;
        //  4372: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4375: iconst_0       
        //  4376: anewarray       Ljava/lang/Object;
        //  4379: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  4382: aload           15
        //  4384: lload_2        
        //  4385: lconst_0       
        //  4386: lcmp           
        //  4387: ifle            4428
        //  4390: ifnonnull       4426
        //  4393: goto            4400
        //  4396: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4399: athrow         
        //  4400: iconst_3       
        //  4401: if_icmple       4419
        //  4404: goto            4411
        //  4407: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4410: athrow         
        //  4411: dload           40
        //  4413: ldc2_w          1.25
        //  4416: dadd           
        //  4417: dstore          40
        //  4419: iconst_0       
        //  4420: anewarray       Ljava/lang/Object;
        //  4423: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  4426: aload           15
        //  4428: ifnonnull       4481
        //  4431: ifeq            4479
        //  4434: goto            4441
        //  4437: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4440: athrow         
        //  4441: iload           38
        //  4443: aload           15
        //  4445: lload_2        
        //  4446: lconst_0       
        //  4447: lcmp           
        //  4448: iflt            4483
        //  4451: ifnonnull       4481
        //  4454: goto            4461
        //  4457: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4460: athrow         
        //  4461: ifeq            4479
        //  4464: goto            4471
        //  4467: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4470: athrow         
        //  4471: dload           40
        //  4473: ldc2_w          0.5
        //  4476: dadd           
        //  4477: dstore          40
        //  4479: iload           30
        //  4481: aload           15
        //  4483: ifnonnull       4536
        //  4486: ifeq            4534
        //  4489: goto            4496
        //  4492: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4495: athrow         
        //  4496: iload           39
        //  4498: aload           15
        //  4500: lload_2        
        //  4501: lconst_0       
        //  4502: lcmp           
        //  4503: iflt            4538
        //  4506: ifnonnull       4536
        //  4509: goto            4516
        //  4512: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4515: athrow         
        //  4516: ifeq            4534
        //  4519: goto            4526
        //  4522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4525: athrow         
        //  4526: dload           40
        //  4528: ldc2_w          0.35
        //  4531: dadd           
        //  4532: dstore          40
        //  4534: iload           39
        //  4536: aload           15
        //  4538: ifnonnull       4553
        //  4541: ifeq            4564
        //  4544: goto            4551
        //  4547: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4550: athrow         
        //  4551: iload           29
        //  4553: ifeq            4564
        //  4556: dload           40
        //  4558: ldc2_w          0.1
        //  4561: dadd           
        //  4562: dstore          40
        //  4564: aload_0        
        //  4565: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4568: iconst_0       
        //  4569: anewarray       Ljava/lang/Object;
        //  4572: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4575: iconst_0       
        //  4576: anewarray       Ljava/lang/Object;
        //  4579: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //  4582: astore          43
        //  4584: aload_0        
        //  4585: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4588: iconst_0       
        //  4589: anewarray       Ljava/lang/Object;
        //  4592: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  4595: iconst_0       
        //  4596: anewarray       Ljava/lang/Object;
        //  4599: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //  4602: dstore          44
        //  4604: aload           43
        //  4606: aload           15
        //  4608: lload_2        
        //  4609: lconst_0       
        //  4610: lcmp           
        //  4611: iflt            4633
        //  4614: ifnonnull       4629
        //  4617: ifnull          4686
        //  4620: goto            4627
        //  4623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4626: athrow         
        //  4627: aload           43
        //  4629: iconst_0       
        //  4630: anewarray       Ljava/lang/Object;
        //  4633: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4636: invokevirtual   org/bukkit/util/Vector.getX:()D
        //  4639: dstore          46
        //  4641: aload           43
        //  4643: iconst_0       
        //  4644: anewarray       Ljava/lang/Object;
        //  4647: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  4650: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //  4653: dstore          48
        //  4655: dload           46
        //  4657: dload           48
        //  4659: iconst_2       
        //  4660: anewarray       Ljava/lang/Object;
        //  4663: dup_x2         
        //  4664: dup_x2         
        //  4665: pop            
        //  4666: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4669: iconst_1       
        //  4670: swap           
        //  4671: aastore        
        //  4672: dup_x2         
        //  4673: dup_x2         
        //  4674: pop            
        //  4675: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  4678: iconst_0       
        //  4679: swap           
        //  4680: aastore        
        //  4681: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //  4684: dstore          44
        //  4686: iload           25
        //  4688: aload           15
        //  4690: lload_2        
        //  4691: lconst_0       
        //  4692: lcmp           
        //  4693: iflt            5043
        //  4696: ifnonnull       5041
        //  4699: tableswitch {
        //                0: 4880
        //                1: 4880
        //                2: 4880
        //                3: 4880
        //                4: 4880
        //                5: 4880
        //                6: 4880
        //                7: 4880
        //                8: 4902
        //                9: 4902
        //               10: 4902
        //               11: 4902
        //               12: 4902
        //               13: 4902
        //               14: 4902
        //               15: 4902
        //               16: 4924
        //               17: 4924
        //               18: 4924
        //               19: 4924
        //               20: 4924
        //               21: 4946
        //               22: 4946
        //               23: 4946
        //               24: 4946
        //               25: 4946
        //               26: 4968
        //               27: 4968
        //               28: 4968
        //               29: 4968
        //               30: 4968
        //               31: 4990
        //               32: 4990
        //               33: 4990
        //               34: 4990
        //               35: 4990
        //               36: 5012
        //               37: 5012
        //               38: 5012
        //               39: 5012
        //               40: 5012
        //          default: 5023
        //        }
        //  4876: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4879: athrow         
        //  4880: dload           40
        //  4882: dload           44
        //  4884: ldc2_w          0.05
        //  4887: dadd           
        //  4888: dadd           
        //  4889: dstore          40
        //  4891: aload           15
        //  4893: lload_2        
        //  4894: lconst_0       
        //  4895: lcmp           
        //  4896: ifle            4915
        //  4899: ifnull          5023
        //  4902: dload           40
        //  4904: dload           44
        //  4906: ldc2_w          0.75
        //  4909: dmul           
        //  4910: dadd           
        //  4911: dstore          40
        //  4913: aload           15
        //  4915: lload_2        
        //  4916: lconst_0       
        //  4917: lcmp           
        //  4918: ifle            4937
        //  4921: ifnull          5023
        //  4924: dload           40
        //  4926: dload           44
        //  4928: ldc2_w          0.6
        //  4931: dmul           
        //  4932: dadd           
        //  4933: dstore          40
        //  4935: aload           15
        //  4937: lload_2        
        //  4938: lconst_0       
        //  4939: lcmp           
        //  4940: ifle            4959
        //  4943: ifnull          5023
        //  4946: dload           40
        //  4948: dload           44
        //  4950: ldc2_w          0.5
        //  4953: dmul           
        //  4954: dadd           
        //  4955: dstore          40
        //  4957: aload           15
        //  4959: lload_2        
        //  4960: lconst_0       
        //  4961: lcmp           
        //  4962: iflt            4981
        //  4965: ifnull          5023
        //  4968: dload           40
        //  4970: dload           44
        //  4972: ldc2_w          0.35
        //  4975: dmul           
        //  4976: dadd           
        //  4977: dstore          40
        //  4979: aload           15
        //  4981: lload_2        
        //  4982: lconst_0       
        //  4983: lcmp           
        //  4984: ifle            5009
        //  4987: ifnull          5023
        //  4990: dload           40
        //  4992: dload           44
        //  4994: ldc2_w          0.25
        //  4997: dmul           
        //  4998: dadd           
        //  4999: lload_2        
        //  5000: lconst_0       
        //  5001: lcmp           
        //  5002: iflt            5021
        //  5005: dstore          40
        //  5007: aload           15
        //  5009: ifnull          5023
        //  5012: dload           40
        //  5014: dload           44
        //  5016: ldc2_w          0.1
        //  5019: dmul           
        //  5020: dadd           
        //  5021: dstore          40
        //  5023: aload_0        
        //  5024: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5027: iconst_0       
        //  5028: anewarray       Ljava/lang/Object;
        //  5031: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5034: iconst_0       
        //  5035: anewarray       Ljava/lang/Object;
        //  5038: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H9:([Ljava/lang/Object;)I
        //  5041: aload           15
        //  5043: lload_2        
        //  5044: lconst_0       
        //  5045: lcmp           
        //  5046: ifle            5092
        //  5049: ifnonnull       5090
        //  5052: bipush          40
        //  5054: if_icmpge       5072
        //  5057: goto            5064
        //  5060: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5063: athrow         
        //  5064: dload           40
        //  5066: ldc2_w          0.125
        //  5069: dadd           
        //  5070: dstore          40
        //  5072: aload_0        
        //  5073: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5076: iconst_0       
        //  5077: anewarray       Ljava/lang/Object;
        //  5080: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5083: iconst_0       
        //  5084: anewarray       Ljava/lang/Object;
        //  5087: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:([Ljava/lang/Object;)Z
        //  5090: aload           15
        //  5092: lload_2        
        //  5093: lconst_0       
        //  5094: lcmp           
        //  5095: ifle            5139
        //  5098: ifnonnull       5137
        //  5101: ifeq            5119
        //  5104: goto            5111
        //  5107: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5110: athrow         
        //  5111: dload           40
        //  5113: ldc2_w          0.125
        //  5116: dadd           
        //  5117: dstore          40
        //  5119: aload_0        
        //  5120: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5123: iconst_0       
        //  5124: anewarray       Ljava/lang/Object;
        //  5127: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5130: iconst_0       
        //  5131: anewarray       Ljava/lang/Object;
        //  5134: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)I
        //  5137: aload           15
        //  5139: lload_2        
        //  5140: lconst_0       
        //  5141: lcmp           
        //  5142: ifle            5177
        //  5145: ifnonnull       5175
        //  5148: bipush          15
        //  5150: if_icmpge       5168
        //  5153: goto            5160
        //  5156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5159: athrow         
        //  5160: dload           40
        //  5162: ldc2_w          0.6
        //  5165: dadd           
        //  5166: dstore          40
        //  5168: iconst_0       
        //  5169: anewarray       Ljava/lang/Object;
        //  5172: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  5175: aload           15
        //  5177: ifnonnull       5289
        //  5180: ifeq            5271
        //  5183: goto            5190
        //  5186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5189: athrow         
        //  5190: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Z:Z
        //  5193: aload           15
        //  5195: lload_2        
        //  5196: lconst_0       
        //  5197: lcmp           
        //  5198: iflt            5291
        //  5201: ifnonnull       5289
        //  5204: goto            5211
        //  5207: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5210: athrow         
        //  5211: ifeq            5271
        //  5214: goto            5221
        //  5217: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5220: athrow         
        //  5221: aload_0        
        //  5222: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5225: iconst_0       
        //  5226: anewarray       Ljava/lang/Object;
        //  5229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  5232: iconst_0       
        //  5233: anewarray       Ljava/lang/Object;
        //  5236: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)I
        //  5239: bipush          20
        //  5241: aload           15
        //  5243: ifnonnull       5309
        //  5246: goto            5253
        //  5249: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5252: athrow         
        //  5253: if_icmpge       5271
        //  5256: goto            5263
        //  5259: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5262: athrow         
        //  5263: dload           40
        //  5265: ldc2_w          0.1
        //  5268: dadd           
        //  5269: dstore          40
        //  5271: aload_0        
        //  5272: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5275: iconst_0       
        //  5276: anewarray       Ljava/lang/Object;
        //  5279: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5282: iconst_0       
        //  5283: anewarray       Ljava/lang/Object;
        //  5286: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tx:([Ljava/lang/Object;)I
        //  5289: aload           15
        //  5291: lload_2        
        //  5292: lconst_0       
        //  5293: lcmp           
        //  5294: iflt            5356
        //  5297: ifnonnull       5354
        //  5300: bipush          40
        //  5302: goto            5309
        //  5305: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5308: athrow         
        //  5309: if_icmpge       5320
        //  5312: dload           40
        //  5314: ldc2_w          0.2
        //  5317: dadd           
        //  5318: dstore          40
        //  5320: aload_0        
        //  5321: iconst_1       
        //  5322: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5325: dup            
        //  5326: iconst_0       
        //  5327: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5330: aastore        
        //  5331: lload           11
        //  5333: iconst_2       
        //  5334: anewarray       Ljava/lang/Object;
        //  5337: dup_x2         
        //  5338: dup_x2         
        //  5339: pop            
        //  5340: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5343: iconst_1       
        //  5344: swap           
        //  5345: aastore        
        //  5346: dup_x1         
        //  5347: swap           
        //  5348: iconst_0       
        //  5349: swap           
        //  5350: aastore        
        //  5351: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5354: aload           15
        //  5356: lload_2        
        //  5357: lconst_0       
        //  5358: lcmp           
        //  5359: iflt            5419
        //  5362: ifnonnull       5417
        //  5365: ifeq            5383
        //  5368: goto            5375
        //  5371: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5374: athrow         
        //  5375: dload           40
        //  5377: ldc2_w          0.325
        //  5380: dadd           
        //  5381: dstore          40
        //  5383: aload_0        
        //  5384: iconst_1       
        //  5385: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5388: dup            
        //  5389: iconst_0       
        //  5390: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAKE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5393: aastore        
        //  5394: lload           11
        //  5396: iconst_2       
        //  5397: anewarray       Ljava/lang/Object;
        //  5400: dup_x2         
        //  5401: dup_x2         
        //  5402: pop            
        //  5403: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5406: iconst_1       
        //  5407: swap           
        //  5408: aastore        
        //  5409: dup_x1         
        //  5410: swap           
        //  5411: iconst_0       
        //  5412: swap           
        //  5413: aastore        
        //  5414: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5417: aload           15
        //  5419: lload_2        
        //  5420: lconst_0       
        //  5421: lcmp           
        //  5422: iflt            5488
        //  5425: ifnonnull       5486
        //  5428: ifeq            5446
        //  5431: goto            5438
        //  5434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5437: athrow         
        //  5438: dload           40
        //  5440: ldc2_w          0.1
        //  5443: dadd           
        //  5444: dstore          40
        //  5446: aload_0        
        //  5447: iconst_2       
        //  5448: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5451: dup            
        //  5452: iconst_0       
        //  5453: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5456: aastore        
        //  5457: dup            
        //  5458: iconst_1       
        //  5459: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5462: aastore        
        //  5463: lload           11
        //  5465: iconst_2       
        //  5466: anewarray       Ljava/lang/Object;
        //  5469: dup_x2         
        //  5470: dup_x2         
        //  5471: pop            
        //  5472: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5475: iconst_1       
        //  5476: swap           
        //  5477: aastore        
        //  5478: dup_x1         
        //  5479: swap           
        //  5480: iconst_0       
        //  5481: swap           
        //  5482: aastore        
        //  5483: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5486: aload           15
        //  5488: lload_2        
        //  5489: lconst_0       
        //  5490: lcmp           
        //  5491: ifle            5551
        //  5494: ifnonnull       5549
        //  5497: ifeq            5515
        //  5500: goto            5507
        //  5503: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5506: athrow         
        //  5507: dload           40
        //  5509: ldc2_w          0.45
        //  5512: dadd           
        //  5513: dstore          40
        //  5515: aload_0        
        //  5516: iconst_1       
        //  5517: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5520: dup            
        //  5521: iconst_0       
        //  5522: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5525: aastore        
        //  5526: lload           11
        //  5528: iconst_2       
        //  5529: anewarray       Ljava/lang/Object;
        //  5532: dup_x2         
        //  5533: dup_x2         
        //  5534: pop            
        //  5535: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5538: iconst_1       
        //  5539: swap           
        //  5540: aastore        
        //  5541: dup_x1         
        //  5542: swap           
        //  5543: iconst_0       
        //  5544: swap           
        //  5545: aastore        
        //  5546: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5549: aload           15
        //  5551: lload_2        
        //  5552: lconst_0       
        //  5553: lcmp           
        //  5554: ifle            5614
        //  5557: ifnonnull       5612
        //  5560: ifeq            5578
        //  5563: goto            5570
        //  5566: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5569: athrow         
        //  5570: dload           40
        //  5572: ldc2_w          0.25
        //  5575: dadd           
        //  5576: dstore          40
        //  5578: aload_0        
        //  5579: iconst_1       
        //  5580: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5583: dup            
        //  5584: iconst_0       
        //  5585: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5588: aastore        
        //  5589: lload           11
        //  5591: iconst_2       
        //  5592: anewarray       Ljava/lang/Object;
        //  5595: dup_x2         
        //  5596: dup_x2         
        //  5597: pop            
        //  5598: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5601: iconst_1       
        //  5602: swap           
        //  5603: aastore        
        //  5604: dup_x1         
        //  5605: swap           
        //  5606: iconst_0       
        //  5607: swap           
        //  5608: aastore        
        //  5609: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5612: aload           15
        //  5614: lload_2        
        //  5615: lconst_0       
        //  5616: lcmp           
        //  5617: ifle            5677
        //  5620: ifnonnull       5675
        //  5623: ifeq            5641
        //  5626: goto            5633
        //  5629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5632: athrow         
        //  5633: dload           40
        //  5635: ldc2_w          0.225
        //  5638: dadd           
        //  5639: dstore          40
        //  5641: aload_0        
        //  5642: iconst_1       
        //  5643: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5646: dup            
        //  5647: iconst_0       
        //  5648: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5651: aastore        
        //  5652: lload           11
        //  5654: iconst_2       
        //  5655: anewarray       Ljava/lang/Object;
        //  5658: dup_x2         
        //  5659: dup_x2         
        //  5660: pop            
        //  5661: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5664: iconst_1       
        //  5665: swap           
        //  5666: aastore        
        //  5667: dup_x1         
        //  5668: swap           
        //  5669: iconst_0       
        //  5670: swap           
        //  5671: aastore        
        //  5672: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5675: aload           15
        //  5677: lload_2        
        //  5678: lconst_0       
        //  5679: lcmp           
        //  5680: iflt            5743
        //  5683: ifnonnull       5741
        //  5686: ifeq            5707
        //  5689: goto            5696
        //  5692: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5695: athrow         
        //  5696: dload           40
        //  5698: dload           44
        //  5700: ldc2_w          2.0
        //  5703: dmul           
        //  5704: dadd           
        //  5705: dstore          40
        //  5707: aload_0        
        //  5708: iconst_1       
        //  5709: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5712: dup            
        //  5713: iconst_0       
        //  5714: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPEED_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5717: aastore        
        //  5718: lload           11
        //  5720: iconst_2       
        //  5721: anewarray       Ljava/lang/Object;
        //  5724: dup_x2         
        //  5725: dup_x2         
        //  5726: pop            
        //  5727: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5730: iconst_1       
        //  5731: swap           
        //  5732: aastore        
        //  5733: dup_x1         
        //  5734: swap           
        //  5735: iconst_0       
        //  5736: swap           
        //  5737: aastore        
        //  5738: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5741: aload           15
        //  5743: lload_2        
        //  5744: lconst_0       
        //  5745: lcmp           
        //  5746: ifle            5810
        //  5749: ifnonnull       5802
        //  5752: ifeq            5768
        //  5755: goto            5762
        //  5758: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5761: athrow         
        //  5762: dload           40
        //  5764: dconst_1       
        //  5765: dadd           
        //  5766: dstore          40
        //  5768: aload_0        
        //  5769: iconst_1       
        //  5770: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  5773: dup            
        //  5774: iconst_0       
        //  5775: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  5778: aastore        
        //  5779: lload           11
        //  5781: iconst_2       
        //  5782: anewarray       Ljava/lang/Object;
        //  5785: dup_x2         
        //  5786: dup_x2         
        //  5787: pop            
        //  5788: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5791: iconst_1       
        //  5792: swap           
        //  5793: aastore        
        //  5794: dup_x1         
        //  5795: swap           
        //  5796: iconst_0       
        //  5797: swap           
        //  5798: aastore        
        //  5799: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  5802: lload_2        
        //  5803: lconst_0       
        //  5804: lcmp           
        //  5805: ifle            5849
        //  5808: aload           15
        //  5810: ifnonnull       5849
        //  5813: ifeq            5831
        //  5816: goto            5823
        //  5819: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5822: athrow         
        //  5823: dload           40
        //  5825: ldc2_w          0.05
        //  5828: dadd           
        //  5829: dstore          40
        //  5831: aload_0        
        //  5832: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5835: iconst_0       
        //  5836: anewarray       Ljava/lang/Object;
        //  5839: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5842: iconst_0       
        //  5843: anewarray       Ljava/lang/Object;
        //  5846: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t_:([Ljava/lang/Object;)I
        //  5849: bipush          30
        //  5851: aload           15
        //  5853: lload_2        
        //  5854: lconst_0       
        //  5855: lcmp           
        //  5856: iflt            5907
        //  5859: ifnonnull       5899
        //  5862: if_icmpge       5880
        //  5865: goto            5872
        //  5868: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5871: athrow         
        //  5872: dload           40
        //  5874: ldc2_w          2.0
        //  5877: dadd           
        //  5878: dstore          40
        //  5880: aload_0        
        //  5881: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5884: iconst_0       
        //  5885: anewarray       Ljava/lang/Object;
        //  5888: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5891: iconst_0       
        //  5892: anewarray       Ljava/lang/Object;
        //  5895: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5898: iconst_5       
        //  5899: lload_2        
        //  5900: lconst_0       
        //  5901: lcmp           
        //  5902: iflt            5975
        //  5905: aload           15
        //  5907: ifnonnull       5975
        //  5910: if_icmpge       5937
        //  5913: goto            5920
        //  5916: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5919: athrow         
        //  5920: dload           40
        //  5922: dconst_1       
        //  5923: dadd           
        //  5924: dstore          40
        //  5926: lload_2        
        //  5927: lconst_0       
        //  5928: lcmp           
        //  5929: ifle            5937
        //  5932: aload           15
        //  5934: ifnull          6034
        //  5937: aload_0        
        //  5938: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5941: iconst_0       
        //  5942: anewarray       Ljava/lang/Object;
        //  5945: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5948: iconst_0       
        //  5949: anewarray       Ljava/lang/Object;
        //  5952: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5955: aload           15
        //  5957: ifnonnull       6052
        //  5960: goto            5967
        //  5963: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5966: athrow         
        //  5967: iconst_5       
        //  5968: goto            5975
        //  5971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5974: athrow         
        //  5975: if_icmple       6034
        //  5978: aload_0        
        //  5979: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5982: iconst_0       
        //  5983: anewarray       Ljava/lang/Object;
        //  5986: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5989: iconst_0       
        //  5990: anewarray       Ljava/lang/Object;
        //  5993: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  5996: aload           15
        //  5998: lload_2        
        //  5999: lconst_0       
        //  6000: lcmp           
        //  6001: iflt            6054
        //  6004: ifnonnull       6052
        //  6007: goto            6014
        //  6010: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6013: athrow         
        //  6014: bipush          25
        //  6016: if_icmpge       6034
        //  6019: goto            6026
        //  6022: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6025: athrow         
        //  6026: dload           40
        //  6028: ldc2_w          0.5
        //  6031: dadd           
        //  6032: dstore          40
        //  6034: aload_0        
        //  6035: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6038: iconst_0       
        //  6039: anewarray       Ljava/lang/Object;
        //  6042: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6045: iconst_0       
        //  6046: anewarray       Ljava/lang/Object;
        //  6049: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_X:([Ljava/lang/Object;)Z
        //  6052: aload           15
        //  6054: lload_2        
        //  6055: lconst_0       
        //  6056: lcmp           
        //  6057: iflt            6101
        //  6060: ifnonnull       6099
        //  6063: ifeq            6081
        //  6066: goto            6073
        //  6069: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6072: athrow         
        //  6073: dload           40
        //  6075: ldc2_w          0.08
        //  6078: dadd           
        //  6079: dstore          40
        //  6081: aload_0        
        //  6082: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6085: iconst_0       
        //  6086: anewarray       Ljava/lang/Object;
        //  6089: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6092: iconst_0       
        //  6093: anewarray       Ljava/lang/Object;
        //  6096: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yK:([Ljava/lang/Object;)Z
        //  6099: aload           15
        //  6101: lload_2        
        //  6102: lconst_0       
        //  6103: lcmp           
        //  6104: ifle            6148
        //  6107: ifnonnull       6146
        //  6110: ifeq            6128
        //  6113: goto            6120
        //  6116: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6119: athrow         
        //  6120: dload           40
        //  6122: ldc2_w          0.125
        //  6125: dadd           
        //  6126: dstore          40
        //  6128: aload_0        
        //  6129: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6132: iconst_0       
        //  6133: anewarray       Ljava/lang/Object;
        //  6136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6139: iconst_0       
        //  6140: anewarray       Ljava/lang/Object;
        //  6143: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yA:([Ljava/lang/Object;)Z
        //  6146: aload           15
        //  6148: ifnonnull       6224
        //  6151: ifeq            6217
        //  6154: goto            6161
        //  6157: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6160: athrow         
        //  6161: aload_0        
        //  6162: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6165: iconst_0       
        //  6166: anewarray       Ljava/lang/Object;
        //  6169: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6172: iconst_0       
        //  6173: anewarray       Ljava/lang/Object;
        //  6176: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //  6179: aload           15
        //  6181: lload_2        
        //  6182: lconst_0       
        //  6183: lcmp           
        //  6184: ifle            6226
        //  6187: ifnonnull       6224
        //  6190: goto            6197
        //  6193: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6196: athrow         
        //  6197: bipush          10
        //  6199: if_icmpge       6217
        //  6202: goto            6209
        //  6205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6208: athrow         
        //  6209: dload           40
        //  6211: ldc2_w          0.1
        //  6214: dadd           
        //  6215: dstore          40
        //  6217: iconst_0       
        //  6218: anewarray       Ljava/lang/Object;
        //  6221: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  6224: aload           15
        //  6226: ifnonnull       6762
        //  6229: ifeq            6744
        //  6232: goto            6239
        //  6235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6238: athrow         
        //  6239: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qt:Z
        //  6242: aload           15
        //  6244: lload_2        
        //  6245: lconst_0       
        //  6246: lcmp           
        //  6247: iflt            6764
        //  6250: ifnonnull       6762
        //  6253: goto            6260
        //  6256: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6259: athrow         
        //  6260: ifeq            6744
        //  6263: goto            6270
        //  6266: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6269: athrow         
        //  6270: aload_0        
        //  6271: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6274: iconst_0       
        //  6275: anewarray       Ljava/lang/Object;
        //  6278: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  6281: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  6284: invokeinterface org/bukkit/entity/Player.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  6289: astore          46
        //  6291: aload           46
        //  6293: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  6298: aload           15
        //  6300: ifnonnull       6327
        //  6303: ifnull          6713
        //  6306: goto            6313
        //  6309: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6312: athrow         
        //  6313: aload           46
        //  6315: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  6320: goto            6327
        //  6323: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6326: athrow         
        //  6327: invokeinterface java/util/Collection.isEmpty:()Z
        //  6332: ifne            6713
        //  6335: new             Ljava/util/ArrayList;
        //  6338: dup            
        //  6339: aload           46
        //  6341: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  6346: invokespecial   java/util/ArrayList.<init>:(Ljava/util/Collection;)V
        //  6349: astore          47
        //  6351: iconst_0       
        //  6352: anewarray       Ljava/lang/Object;
        //  6355: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_a:([Ljava/lang/Object;)Z
        //  6358: aload           15
        //  6360: ifnonnull       6393
        //  6363: ifeq            6394
        //  6366: goto            6373
        //  6369: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6372: athrow         
        //  6373: aload           47
        //  6375: aload_0        
        //  6376: invokedynamic   BootstrapMethod #0, test:(Lme/frep/vulcan/spigot/check/impl/movement/speed/SpeedD;)Ljava/util/function/Predicate;
        //  6381: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //  6386: goto            6393
        //  6389: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6392: athrow         
        //  6393: pop            
        //  6394: aload           47
        //  6396: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  6401: astore          48
        //  6403: aload           48
        //  6405: invokeinterface java/util/Iterator.hasNext:()Z
        //  6410: ifeq            6713
        //  6413: aload           48
        //  6415: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  6420: checkcast       Lorg/bukkit/attribute/AttributeModifier;
        //  6423: astore          49
        //  6425: lload_2        
        //  6426: lconst_0       
        //  6427: lcmp           
        //  6428: iflt            6744
        //  6431: aload           49
        //  6433: lload_2        
        //  6434: lconst_0       
        //  6435: lcmp           
        //  6436: ifle            6486
        //  6439: aload           15
        //  6441: ifnonnull       6486
        //  6444: invokevirtual   org/bukkit/attribute/AttributeModifier.getName:()Ljava/lang/String;
        //  6447: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  6450: bipush          6
        //  6452: aaload         
        //  6453: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  6456: aload           15
        //  6458: ifnonnull       6762
        //  6461: goto            6468
        //  6464: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6467: athrow         
        //  6468: ifeq            6484
        //  6471: goto            6478
        //  6474: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6477: athrow         
        //  6478: lload_2        
        //  6479: lconst_0       
        //  6480: lcmp           
        //  6481: ifge            6403
        //  6484: aload           49
        //  6486: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6489: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_SCALAR:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6492: aload           15
        //  6494: lload_2        
        //  6495: lconst_0       
        //  6496: lcmp           
        //  6497: iflt            6566
        //  6500: ifnonnull       6564
        //  6503: if_acmpne       6556
        //  6506: goto            6513
        //  6509: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6512: athrow         
        //  6513: aload           49
        //  6515: aload           15
        //  6517: ifnonnull       6558
        //  6520: goto            6527
        //  6523: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6526: athrow         
        //  6527: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6530: dconst_0       
        //  6531: dcmpl          
        //  6532: ifle            6556
        //  6535: goto            6542
        //  6538: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6541: athrow         
        //  6542: dload           40
        //  6544: aload           49
        //  6546: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6549: ldc2_w          0.4
        //  6552: dmul           
        //  6553: dadd           
        //  6554: dstore          40
        //  6556: aload           49
        //  6558: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6561: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_NUMBER:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6564: aload           15
        //  6566: ifnonnull       6654
        //  6569: if_acmpne       6628
        //  6572: goto            6579
        //  6575: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6578: athrow         
        //  6579: aload           49
        //  6581: aload           15
        //  6583: lload_2        
        //  6584: lconst_0       
        //  6585: lcmp           
        //  6586: iflt            6638
        //  6589: ifnonnull       6630
        //  6592: goto            6599
        //  6595: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6598: athrow         
        //  6599: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6602: dconst_0       
        //  6603: dcmpl          
        //  6604: ifle            6628
        //  6607: goto            6614
        //  6610: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6613: athrow         
        //  6614: dload           40
        //  6616: aload           49
        //  6618: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6621: ldc2_w          3.5
        //  6624: dmul           
        //  6625: dadd           
        //  6626: dstore          40
        //  6628: aload           49
        //  6630: lload_2        
        //  6631: lconst_0       
        //  6632: lcmp           
        //  6633: ifle            6659
        //  6636: aload           15
        //  6638: ifnonnull       6659
        //  6641: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6644: getstatic       org/bukkit/attribute/AttributeModifier$Operation.MULTIPLY_SCALAR_1:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  6647: goto            6654
        //  6650: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6653: athrow         
        //  6654: if_acmpne       6708
        //  6657: aload           49
        //  6659: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6662: lload_2        
        //  6663: lconst_0       
        //  6664: lcmp           
        //  6665: ifle            6706
        //  6668: dconst_0       
        //  6669: aload           15
        //  6671: ifnonnull       6705
        //  6674: dcmpl          
        //  6675: ifle            6708
        //  6678: goto            6685
        //  6681: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6684: athrow         
        //  6685: dload           40
        //  6687: dconst_1       
        //  6688: aload           49
        //  6690: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  6693: ldc2_w          0.05
        //  6696: dadd           
        //  6697: dadd           
        //  6698: goto            6705
        //  6701: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6704: athrow         
        //  6705: dmul           
        //  6706: dstore          40
        //  6708: aload           15
        //  6710: ifnull          6403
        //  6713: ldc2_w          0.10000000149011612
        //  6716: dstore          47
        //  6718: aload           46
        //  6720: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  6725: ldc2_w          0.10000000149011612
        //  6728: ddiv           
        //  6729: dconst_1       
        //  6730: dsub           
        //  6731: dstore          49
        //  6733: dload           40
        //  6735: dload           49
        //  6737: ldc2_w          0.3
        //  6740: dmul           
        //  6741: dadd           
        //  6742: dstore          40
        //  6744: aload_0        
        //  6745: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6748: iconst_0       
        //  6749: anewarray       Ljava/lang/Object;
        //  6752: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6755: iconst_0       
        //  6756: anewarray       Ljava/lang/Object;
        //  6759: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  6762: aload           15
        //  6764: ifnonnull       6870
        //  6767: ifeq            6852
        //  6770: goto            6777
        //  6773: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6776: athrow         
        //  6777: aload_0        
        //  6778: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6781: iconst_0       
        //  6782: anewarray       Ljava/lang/Object;
        //  6785: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6788: iconst_0       
        //  6789: anewarray       Ljava/lang/Object;
        //  6792: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6795: aload           15
        //  6797: lload_2        
        //  6798: lconst_0       
        //  6799: lcmp           
        //  6800: iflt            6872
        //  6803: ifnonnull       6870
        //  6806: goto            6813
        //  6809: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6812: athrow         
        //  6813: ifle            6852
        //  6816: goto            6823
        //  6819: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6822: athrow         
        //  6823: dload           40
        //  6825: aload_0        
        //  6826: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6829: iconst_0       
        //  6830: anewarray       Ljava/lang/Object;
        //  6833: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6836: iconst_0       
        //  6837: anewarray       Ljava/lang/Object;
        //  6840: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6843: i2f            
        //  6844: ldc_w           0.075
        //  6847: fmul           
        //  6848: f2d            
        //  6849: dadd           
        //  6850: dstore          40
        //  6852: aload_0        
        //  6853: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6856: iconst_0       
        //  6857: anewarray       Ljava/lang/Object;
        //  6860: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6863: iconst_0       
        //  6864: anewarray       Ljava/lang/Object;
        //  6867: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //  6870: aload           15
        //  6872: ifnonnull       6961
        //  6875: bipush          10
        //  6877: if_icmpge       6937
        //  6880: goto            6887
        //  6883: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6886: athrow         
        //  6887: aload_0        
        //  6888: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6891: iconst_0       
        //  6892: anewarray       Ljava/lang/Object;
        //  6895: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  6898: iconst_0       
        //  6899: anewarray       Ljava/lang/Object;
        //  6902: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //  6905: aload           15
        //  6907: ifnonnull       6961
        //  6910: goto            6917
        //  6913: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6916: athrow         
        //  6917: bipush          10
        //  6919: if_icmpge       6937
        //  6922: goto            6929
        //  6925: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6928: athrow         
        //  6929: dload           40
        //  6931: ldc2_w          0.55
        //  6934: dadd           
        //  6935: dstore          40
        //  6937: dload           40
        //  6939: lload_2        
        //  6940: lconst_0       
        //  6941: lcmp           
        //  6942: ifle            6974
        //  6945: ldc2_w          0.295
        //  6948: aload           15
        //  6950: ifnonnull       6973
        //  6953: dcmpg          
        //  6954: goto            6961
        //  6957: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6960: athrow         
        //  6961: ifge            6969
        //  6964: ldc2_w          0.295
        //  6967: dstore          40
        //  6969: dload           16
        //  6971: dload           40
        //  6973: dsub           
        //  6974: dstore          46
        //  6976: aload_0        
        //  6977: bipush          26
        //  6979: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  6982: dup            
        //  6983: iconst_0       
        //  6984: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6987: aastore        
        //  6988: dup            
        //  6989: iconst_1       
        //  6990: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6993: aastore        
        //  6994: dup            
        //  6995: iconst_2       
        //  6996: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  6999: aastore        
        //  7000: dup            
        //  7001: iconst_3       
        //  7002: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7005: aastore        
        //  7006: dup            
        //  7007: iconst_4       
        //  7008: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7011: aastore        
        //  7012: dup            
        //  7013: iconst_5       
        //  7014: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7017: aastore        
        //  7018: dup            
        //  7019: bipush          6
        //  7021: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7024: aastore        
        //  7025: dup            
        //  7026: bipush          7
        //  7028: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7031: aastore        
        //  7032: dup            
        //  7033: bipush          8
        //  7035: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7038: aastore        
        //  7039: dup            
        //  7040: bipush          9
        //  7042: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7045: aastore        
        //  7046: dup            
        //  7047: bipush          10
        //  7049: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7052: aastore        
        //  7053: dup            
        //  7054: bipush          11
        //  7056: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7059: aastore        
        //  7060: dup            
        //  7061: bipush          12
        //  7063: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7066: aastore        
        //  7067: dup            
        //  7068: bipush          13
        //  7070: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7073: aastore        
        //  7074: dup            
        //  7075: bipush          14
        //  7077: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7080: aastore        
        //  7081: dup            
        //  7082: bipush          15
        //  7084: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7087: aastore        
        //  7088: dup            
        //  7089: bipush          16
        //  7091: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7094: aastore        
        //  7095: dup            
        //  7096: bipush          17
        //  7098: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7101: aastore        
        //  7102: dup            
        //  7103: bipush          18
        //  7105: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7108: aastore        
        //  7109: dup            
        //  7110: bipush          19
        //  7112: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7115: aastore        
        //  7116: dup            
        //  7117: bipush          20
        //  7119: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7122: aastore        
        //  7123: dup            
        //  7124: bipush          21
        //  7126: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_CRAM_FIX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7129: aastore        
        //  7130: dup            
        //  7131: bipush          22
        //  7133: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7136: aastore        
        //  7137: dup            
        //  7138: bipush          23
        //  7140: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7143: aastore        
        //  7144: dup            
        //  7145: bipush          24
        //  7147: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7150: aastore        
        //  7151: dup            
        //  7152: bipush          25
        //  7154: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7157: aastore        
        //  7158: lload           11
        //  7160: iconst_2       
        //  7161: anewarray       Ljava/lang/Object;
        //  7164: dup_x2         
        //  7165: dup_x2         
        //  7166: pop            
        //  7167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7170: iconst_1       
        //  7171: swap           
        //  7172: aastore        
        //  7173: dup_x1         
        //  7174: swap           
        //  7175: iconst_0       
        //  7176: swap           
        //  7177: aastore        
        //  7178: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  7181: istore          48
        //  7183: dload           46
        //  7185: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ix:D
        //  7188: dcmpl          
        //  7189: aload           15
        //  7191: lload_2        
        //  7192: lconst_0       
        //  7193: lcmp           
        //  7194: ifle            7214
        //  7197: ifnonnull       7212
        //  7200: ifle            7231
        //  7203: goto            7210
        //  7206: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7209: athrow         
        //  7210: iload           21
        //  7212: aload           15
        //  7214: ifnonnull       7228
        //  7217: iflt            7231
        //  7220: goto            7227
        //  7223: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7226: athrow         
        //  7227: iconst_1       
        //  7228: goto            7232
        //  7231: iconst_0       
        //  7232: istore          49
        //  7234: aload_0        
        //  7235: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7238: iconst_0       
        //  7239: anewarray       Ljava/lang/Object;
        //  7242: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7245: iconst_0       
        //  7246: anewarray       Ljava/lang/Object;
        //  7249: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  7252: istore          50
        //  7254: iload           49
        //  7256: aload           15
        //  7258: lload_2        
        //  7259: lconst_0       
        //  7260: lcmp           
        //  7261: iflt            7287
        //  7264: ifnonnull       7279
        //  7267: ifeq            7600
        //  7270: goto            7277
        //  7273: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7276: athrow         
        //  7277: iload           48
        //  7279: lload_2        
        //  7280: lconst_0       
        //  7281: lcmp           
        //  7282: iflt            7343
        //  7285: aload           15
        //  7287: ifnonnull       7343
        //  7290: ifne            7600
        //  7293: goto            7300
        //  7296: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7299: athrow         
        //  7300: aload_0        
        //  7301: aload           15
        //  7303: ifnonnull       7477
        //  7306: goto            7313
        //  7309: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7312: athrow         
        //  7313: lload           13
        //  7315: iconst_1       
        //  7316: anewarray       Ljava/lang/Object;
        //  7319: dup_x2         
        //  7320: dup_x2         
        //  7321: pop            
        //  7322: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7325: iconst_0       
        //  7326: swap           
        //  7327: aastore        
        //  7328: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_p:([Ljava/lang/Object;)D
        //  7331: aload_0        
        //  7332: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_A:D
        //  7335: dcmpl          
        //  7336: goto            7343
        //  7339: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7342: athrow         
        //  7343: lload_2        
        //  7344: lconst_0       
        //  7345: lcmp           
        //  7346: iflt            7358
        //  7349: ifgt            7476
        //  7352: dload           46
        //  7354: ldc2_w          0.5
        //  7357: dcmpl          
        //  7358: aload           15
        //  7360: lload_2        
        //  7361: lconst_0       
        //  7362: lcmp           
        //  7363: ifle            7401
        //  7366: ifnonnull       7399
        //  7369: goto            7376
        //  7372: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7375: athrow         
        //  7376: ifle            7615
        //  7379: goto            7386
        //  7382: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7385: athrow         
        //  7386: dload           46
        //  7388: ldc2_w          100.0
        //  7391: dcmpg          
        //  7392: goto            7399
        //  7395: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7398: athrow         
        //  7399: aload           15
        //  7401: ifnonnull       7473
        //  7404: ifge            7615
        //  7407: goto            7414
        //  7410: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7413: athrow         
        //  7414: aload_0        
        //  7415: aload           15
        //  7417: lload_2        
        //  7418: lconst_0       
        //  7419: lcmp           
        //  7420: iflt            7586
        //  7423: ifnonnull       7477
        //  7426: goto            7433
        //  7429: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7432: athrow         
        //  7433: iconst_1       
        //  7434: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  7437: dup            
        //  7438: iconst_0       
        //  7439: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //  7442: aastore        
        //  7443: lload           11
        //  7445: iconst_2       
        //  7446: anewarray       Ljava/lang/Object;
        //  7449: dup_x2         
        //  7450: dup_x2         
        //  7451: pop            
        //  7452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7455: iconst_1       
        //  7456: swap           
        //  7457: aastore        
        //  7458: dup_x1         
        //  7459: swap           
        //  7460: iconst_0       
        //  7461: swap           
        //  7462: aastore        
        //  7463: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_H:([Ljava/lang/Object;)Z
        //  7466: goto            7473
        //  7469: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7472: athrow         
        //  7473: ifne            7615
        //  7476: aload_0        
        //  7477: new             Ljava/lang/StringBuilder;
        //  7480: dup            
        //  7481: invokespecial   java/lang/StringBuilder.<init>:()V
        //  7484: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7487: iconst_2       
        //  7488: aaload         
        //  7489: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7492: dload           16
        //  7494: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7497: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7500: bipush          7
        //  7502: aaload         
        //  7503: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7506: dload           40
        //  7508: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7511: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7514: iconst_5       
        //  7515: aaload         
        //  7516: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7519: dload           46
        //  7521: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7524: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7527: iconst_0       
        //  7528: aaload         
        //  7529: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7532: iload           21
        //  7534: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  7537: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7540: iconst_4       
        //  7541: aaload         
        //  7542: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7545: dload           18
        //  7547: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7550: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.b:[Ljava/lang/String;
        //  7553: iconst_3       
        //  7554: aaload         
        //  7555: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7558: iload           50
        //  7560: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  7563: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  7566: lload           5
        //  7568: iconst_2       
        //  7569: anewarray       Ljava/lang/Object;
        //  7572: dup_x2         
        //  7573: dup_x2         
        //  7574: pop            
        //  7575: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7578: iconst_1       
        //  7579: swap           
        //  7580: aastore        
        //  7581: dup_x1         
        //  7582: swap           
        //  7583: iconst_0       
        //  7584: swap           
        //  7585: aastore        
        //  7586: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_s:([Ljava/lang/Object;)V
        //  7589: lload_2        
        //  7590: lconst_0       
        //  7591: lcmp           
        //  7592: iflt            7608
        //  7595: aload           15
        //  7597: ifnull          7615
        //  7600: aload_0        
        //  7601: iconst_0       
        //  7602: anewarray       Ljava/lang/Object;
        //  7605: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.Vulcan_f:([Ljava/lang/Object;)V
        //  7608: goto            7615
        //  7611: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7614: athrow         
        //  7615: return         
        //    StackMapTable: 03 51 FF 00 5D 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 00 01 07 00 24 03 4A 07 00 24 43 01 50 07 00 24 03 4A 07 00 24 43 01 FF 00 07 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 00 02 01 07 00 49 48 07 00 24 03 54 07 00 24 43 01 4C 07 00 24 03 51 07 00 24 43 07 00 59 52 07 00 24 FF 00 03 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 00 02 01 01 02 00 43 07 00 59 FF 00 03 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 00 02 07 00 59 07 00 48 FF 00 3C 00 0C 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 00 01 07 00 24 03 59 07 00 24 43 01 45 07 00 24 03 40 01 02 40 01 FF 00 B0 00 15 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 10 00 16 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 10 00 17 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 1E 00 18 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 59 07 00 24 43 01 47 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 10 00 19 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 10 00 1A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 48 00 1D 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 20 00 1E 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 20 00 1F 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 5C 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 01 07 00 24 03 54 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 45 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 4C 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 12 07 52 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 49 07 00 24 43 01 45 07 00 24 03 12 07 52 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 49 07 00 24 43 01 45 07 00 24 03 12 07 52 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 4A 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 4B 07 00 24 03 51 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 24 03 0C FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 42 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 03 01 01 07 00 49 48 07 00 24 03 51 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 45 07 00 24 03 0C 46 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 FF 00 07 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 03 01 01 07 00 49 48 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 47 07 00 24 FF 00 03 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 01 4C 07 00 24 43 01 47 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 4A 07 00 24 03 49 07 00 24 43 01 46 07 00 24 03 49 07 00 24 43 01 47 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 61 01 FF 00 01 00 21 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 07 51 01 FF 00 16 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 01 07 00 24 03 07 4B 07 00 24 FF 00 03 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 52 07 00 24 43 01 47 07 00 24 03 07 41 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 4E 07 00 24 03 07 46 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 48 07 00 24 03 49 07 00 24 43 01 4B 07 00 24 03 5F 07 00 24 43 01 46 07 00 24 03 07 40 01 45 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 22 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 49 48 07 00 24 03 41 01 0A FF 00 3A 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 01 07 00 24 03 41 07 01 0B FF 00 03 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 07 01 0B 07 00 48 34 F7 00 BD 07 00 24 03 15 4C 07 00 49 08 4C 07 00 49 08 4C 07 00 49 08 4C 07 00 49 08 52 07 00 49 02 48 03 01 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 50 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 50 07 00 24 03 07 46 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 48 07 00 24 03 50 07 00 24 43 01 45 07 00 24 03 5B 07 00 24 FF 00 03 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 45 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4D 07 00 24 FF 00 03 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 0A 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 67 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 0A 61 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 05 61 01 FF 00 07 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 48 07 00 24 03 07 51 01 52 07 00 24 03 07 FF 00 12 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 FF 00 07 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 03 01 01 07 00 49 48 07 00 24 03 10 59 07 00 24 43 01 43 07 00 24 FF 00 03 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 62 07 00 24 43 01 47 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4E 07 00 24 03 07 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 48 07 00 24 03 5F 07 00 24 43 01 47 07 00 24 03 07 46 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 48 07 00 24 03 50 07 00 24 43 01 45 07 00 24 03 FF 00 26 00 25 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 00 01 07 00 24 03 49 07 00 24 43 07 01 86 FF 00 29 00 26 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 00 01 07 00 24 03 4F 07 00 24 43 01 00 FC 00 08 07 01 B1 FF 00 3C 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 01 07 00 24 43 01 45 07 00 24 03 05 41 07 01 BA 56 07 00 24 03 49 07 00 24 43 07 01 BA 4A 07 00 24 03 0D 41 07 01 BA FF 00 05 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 02 07 01 C9 07 01 C9 FF 00 01 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 03 07 01 C9 07 01 C9 07 00 49 48 07 00 24 03 4F 07 00 24 43 07 01 BA 4A 07 00 24 03 0D 41 07 01 BA FF 00 07 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 02 07 01 BA 07 00 49 4B 07 00 24 FF 00 03 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 02 07 01 C9 07 01 C9 44 07 01 BA 55 07 00 24 03 4F 07 00 24 FF 00 03 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 07 01 80 07 01 8C 07 01 B1 07 01 BA 00 02 03 03 40 03 01 F8 00 04 FA 00 1E 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 48 07 00 24 03 5F 07 00 24 43 01 45 07 00 24 03 1C 51 01 FF 00 01 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 07 00 49 4A 07 00 24 03 59 07 00 24 43 01 47 07 00 24 03 07 53 07 00 24 43 01 07 FF 00 03 00 24 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 03 03 40 03 FF 00 E7 00 26 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 01 07 00 24 03 41 01 FF 00 01 00 26 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 02 01 07 00 49 48 07 00 24 03 40 01 02 40 01 FF 00 28 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 01 01 00 01 07 00 24 03 41 01 FF 00 07 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 01 01 00 02 01 07 00 49 48 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 4E 01 4D 07 00 24 43 01 45 07 00 24 03 48 07 00 24 43 01 FF 00 01 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 01 01 00 02 01 07 00 49 48 07 00 24 03 4E 07 00 24 43 07 00 02 63 07 00 24 43 01 02 40 07 00 02 FF 00 6C 00 28 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 01 01 00 02 07 00 02 07 00 48 0D 07 42 07 00 24 FF 00 03 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 07 00 49 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     105    108    112    Ljava/lang/RuntimeException;
        //  112    126    129    133    Ljava/lang/RuntimeException;
        //  123    141    144    148    Ljava/lang/RuntimeException;
        //  148    162    165    169    Ljava/lang/RuntimeException;
        //  159    187    190    194    Ljava/lang/RuntimeException;
        //  194    204    207    211    Ljava/lang/RuntimeException;
        //  201    226    229    233    Ljava/lang/RuntimeException;
        //  211    249    252    256    Ljava/lang/RuntimeException;
        //  300    326    329    333    Ljava/lang/RuntimeException;
        //  323    356    359    363    Ljava/lang/RuntimeException;
        //  333    366    369    373    Ljava/lang/RuntimeException;
        //  540    552    555    559    Ljava/lang/RuntimeException;
        //  547    560    563    567    Ljava/lang/RuntimeException;
        //  573    585    588    592    Ljava/lang/RuntimeException;
        //  580    593    596    600    Ljava/lang/RuntimeException;
        //  606    618    621    625    Ljava/lang/RuntimeException;
        //  613    626    629    633    Ljava/lang/RuntimeException;
        //  639    665    668    672    Ljava/lang/RuntimeException;
        //  662    695    698    702    Ljava/lang/RuntimeException;
        //  672    707    710    714    Ljava/lang/RuntimeException;
        //  702    715    718    722    Ljava/lang/RuntimeException;
        //  728    740    743    747    Ljava/lang/RuntimeException;
        //  735    748    751    755    Ljava/lang/RuntimeException;
        //  761    773    776    780    Ljava/lang/RuntimeException;
        //  768    781    784    788    Ljava/lang/RuntimeException;
        //  850    862    865    869    Ljava/lang/RuntimeException;
        //  857    870    873    877    Ljava/lang/RuntimeException;
        //  883    911    914    918    Ljava/lang/RuntimeException;
        //  906    919    922    926    Ljava/lang/RuntimeException;
        //  932    960    963    967    Ljava/lang/RuntimeException;
        //  955    968    971    975    Ljava/lang/RuntimeException;
        //  1010   1072   1072   1076   Ljava/lang/RuntimeException;
        //  1084   1094   1097   1101   Ljava/lang/RuntimeException;
        //  1091   1114   1117   1121   Ljava/lang/RuntimeException;
        //  1101   1124   1127   1131   Ljava/lang/RuntimeException;
        //  1141   1155   1158   1162   Ljava/lang/RuntimeException;
        //  1172   1186   1189   1193   Ljava/lang/RuntimeException;
        //  1203   1211   1214   1218   Ljava/lang/RuntimeException;
        //  1208   1231   1234   1238   Ljava/lang/RuntimeException;
        //  1218   1241   1244   1248   Ljava/lang/RuntimeException;
        //  1258   1272   1275   1279   Ljava/lang/RuntimeException;
        //  1289   1297   1300   1304   Ljava/lang/RuntimeException;
        //  1294   1317   1320   1324   Ljava/lang/RuntimeException;
        //  1304   1327   1330   1334   Ljava/lang/RuntimeException;
        //  1344   1358   1361   1365   Ljava/lang/RuntimeException;
        //  1375   1383   1386   1390   Ljava/lang/RuntimeException;
        //  1380   1403   1406   1410   Ljava/lang/RuntimeException;
        //  1390   1413   1416   1420   Ljava/lang/RuntimeException;
        //  1430   1444   1447   1451   Ljava/lang/RuntimeException;
        //  1461   1475   1478   1482   Ljava/lang/RuntimeException;
        //  1496   1504   1507   1511   Ljava/lang/RuntimeException;
        //  1538   1548   1551   1555   Ljava/lang/RuntimeException;
        //  1545   1568   1571   1575   Ljava/lang/RuntimeException;
        //  1555   1578   1581   1585   Ljava/lang/RuntimeException;
        //  1595   1609   1612   1616   Ljava/lang/RuntimeException;
        //  1626   1640   1643   1647   Ljava/lang/RuntimeException;
        //  1657   1665   1668   1672   Ljava/lang/RuntimeException;
        //  1662   1685   1688   1692   Ljava/lang/RuntimeException;
        //  1672   1695   1698   1702   Ljava/lang/RuntimeException;
        //  1712   1726   1729   1733   Ljava/lang/RuntimeException;
        //  1743   1751   1754   1758   Ljava/lang/RuntimeException;
        //  1748   1771   1774   1778   Ljava/lang/RuntimeException;
        //  1758   1781   1784   1788   Ljava/lang/RuntimeException;
        //  1798   1812   1815   1819   Ljava/lang/RuntimeException;
        //  1829   1843   1846   1850   Ljava/lang/RuntimeException;
        //  1860   1868   1871   1875   Ljava/lang/RuntimeException;
        //  1902   1912   1915   1919   Ljava/lang/RuntimeException;
        //  1909   1932   1935   1939   Ljava/lang/RuntimeException;
        //  1919   1942   1945   1949   Ljava/lang/RuntimeException;
        //  1959   1973   1976   1980   Ljava/lang/RuntimeException;
        //  1990   2004   2007   2011   Ljava/lang/RuntimeException;
        //  2021   2035   2038   2042   Ljava/lang/RuntimeException;
        //  2052   2060   2063   2067   Ljava/lang/RuntimeException;
        //  2057   2080   2083   2087   Ljava/lang/RuntimeException;
        //  2067   2090   2093   2097   Ljava/lang/RuntimeException;
        //  2107   2115   2118   2122   Ljava/lang/RuntimeException;
        //  2112   2135   2138   2142   Ljava/lang/RuntimeException;
        //  2122   2145   2148   2152   Ljava/lang/RuntimeException;
        //  2162   2176   2179   2183   Ljava/lang/RuntimeException;
        //  2193   2207   2210   2214   Ljava/lang/RuntimeException;
        //  2224   2232   2235   2239   Ljava/lang/RuntimeException;
        //  2229   2252   2255   2259   Ljava/lang/RuntimeException;
        //  2239   2262   2265   2269   Ljava/lang/RuntimeException;
        //  2279   2287   2290   2294   Ljava/lang/RuntimeException;
        //  2321   2331   2334   2338   Ljava/lang/RuntimeException;
        //  2328   2351   2354   2358   Ljava/lang/RuntimeException;
        //  2338   2361   2364   2368   Ljava/lang/RuntimeException;
        //  2378   2392   2395   2399   Ljava/lang/RuntimeException;
        //  2409   2423   2426   2430   Ljava/lang/RuntimeException;
        //  2440   2448   2451   2455   Ljava/lang/RuntimeException;
        //  2445   2468   2471   2475   Ljava/lang/RuntimeException;
        //  2455   2478   2481   2485   Ljava/lang/RuntimeException;
        //  2495   2503   2506   2510   Ljava/lang/RuntimeException;
        //  2500   2523   2526   2530   Ljava/lang/RuntimeException;
        //  2510   2533   2536   2540   Ljava/lang/RuntimeException;
        //  2550   2564   2567   2571   Ljava/lang/RuntimeException;
        //  2581   2595   2598   2602   Ljava/lang/RuntimeException;
        //  2612   2626   2629   2633   Ljava/lang/RuntimeException;
        //  2643   2651   2654   2658   Ljava/lang/RuntimeException;
        //  2685   2695   2698   2702   Ljava/lang/RuntimeException;
        //  2692   2715   2718   2722   Ljava/lang/RuntimeException;
        //  2702   2725   2728   2732   Ljava/lang/RuntimeException;
        //  2742   2756   2759   2763   Ljava/lang/RuntimeException;
        //  2773   2787   2790   2794   Ljava/lang/RuntimeException;
        //  2804   2818   2821   2825   Ljava/lang/RuntimeException;
        //  2835   2843   2846   2850   Ljava/lang/RuntimeException;
        //  2840   2863   2866   2870   Ljava/lang/RuntimeException;
        //  2850   2873   2876   2880   Ljava/lang/RuntimeException;
        //  2890   2898   2901   2905   Ljava/lang/RuntimeException;
        //  2895   2918   2921   2925   Ljava/lang/RuntimeException;
        //  2905   2928   2931   2935   Ljava/lang/RuntimeException;
        //  2945   2953   2956   2960   Ljava/lang/RuntimeException;
        //  2987   2997   3000   3004   Ljava/lang/RuntimeException;
        //  2994   3017   3020   3024   Ljava/lang/RuntimeException;
        //  3004   3027   3030   3034   Ljava/lang/RuntimeException;
        //  3044   3058   3061   3065   Ljava/lang/RuntimeException;
        //  3075   3089   3092   3096   Ljava/lang/RuntimeException;
        //  3106   3114   3117   3121   Ljava/lang/RuntimeException;
        //  3111   3134   3137   3141   Ljava/lang/RuntimeException;
        //  3121   3144   3147   3151   Ljava/lang/RuntimeException;
        //  3161   3169   3172   3176   Ljava/lang/RuntimeException;
        //  3203   3213   3216   3220   Ljava/lang/RuntimeException;
        //  3210   3233   3236   3240   Ljava/lang/RuntimeException;
        //  3220   3243   3246   3250   Ljava/lang/RuntimeException;
        //  3260   3274   3277   3281   Ljava/lang/RuntimeException;
        //  3291   3299   3302   3306   Ljava/lang/RuntimeException;
        //  3296   3319   3322   3326   Ljava/lang/RuntimeException;
        //  3306   3329   3332   3336   Ljava/lang/RuntimeException;
        //  3346   3354   3357   3361   Ljava/lang/RuntimeException;
        //  3388   3404   3407   3411   Ljava/lang/RuntimeException;
        //  3421   3429   3432   3436   Ljava/lang/RuntimeException;
        //  3426   3443   3446   3450   Ljava/lang/RuntimeException;
        //  3436   3453   3456   3460   Ljava/lang/RuntimeException;
        //  3487   3503   3506   3510   Ljava/lang/RuntimeException;
        //  3520   3528   3531   3535   Ljava/lang/RuntimeException;
        //  3525   3542   3545   3549   Ljava/lang/RuntimeException;
        //  3535   3552   3555   3559   Ljava/lang/RuntimeException;
        //  3586   3602   3605   3609   Ljava/lang/RuntimeException;
        //  3619   3633   3636   3640   Ljava/lang/RuntimeException;
        //  3630   3648   3651   3655   Ljava/lang/RuntimeException;
        //  3640   3664   3667   3671   Ljava/lang/RuntimeException;
        //  3655   3686   3689   3693   Ljava/lang/RuntimeException;
        //  3671   3696   3699   3703   Ljava/lang/RuntimeException;
        //  3711   3720   3723   3727   Ljava/lang/RuntimeException;
        //  3727   3735   3738   3742   Ljava/lang/RuntimeException;
        //  3732   3757   3760   3764   Ljava/lang/RuntimeException;
        //  3742   3767   3770   3774   Ljava/lang/RuntimeException;
        //  3782   3791   3794   3798   Ljava/lang/RuntimeException;
        //  3798   3812   3815   3819   Ljava/lang/RuntimeException;
        //  3829   3836   3839   3843   Ljava/lang/RuntimeException;
        //  3843   3853   3856   3860   Ljava/lang/RuntimeException;
        //  3846   3865   3868   3872   Ljava/lang/RuntimeException;
        //  3860   3885   3888   3892   Ljava/lang/RuntimeException;
        //  3872   3895   3898   3902   Ljava/lang/RuntimeException;
        //  3912   3926   3929   3933   Ljava/lang/RuntimeException;
        //  3943   3953   3956   3960   Ljava/lang/RuntimeException;
        //  3948   3967   3970   3974   Ljava/lang/RuntimeException;
        //  3960   3978   3981   3985   Ljava/lang/RuntimeException;
        //  3974   3992   3995   3999   Ljava/lang/RuntimeException;
        //  3985   4004   4007   4011   Ljava/lang/RuntimeException;
        //  3999   4024   4027   4031   Ljava/lang/RuntimeException;
        //  4011   4034   4037   4041   Ljava/lang/RuntimeException;
        //  4083   4091   4094   4098   Ljava/lang/RuntimeException;
        //  4126   4144   4147   4151   Ljava/lang/RuntimeException;
        //  4159   4168   4171   4175   Ljava/lang/RuntimeException;
        //  4175   4191   4194   4198   Ljava/lang/RuntimeException;
        //  4178   4203   4206   4210   Ljava/lang/RuntimeException;
        //  4220   4234   4237   4241   Ljava/lang/RuntimeException;
        //  4283   4297   4300   4304   Ljava/lang/RuntimeException;
        //  4319   4327   4330   4334   Ljava/lang/RuntimeException;
        //  4324   4341   4344   4348   Ljava/lang/RuntimeException;
        //  4334   4357   4360   4364   Ljava/lang/RuntimeException;
        //  4348   4393   4396   4400   Ljava/lang/RuntimeException;
        //  4364   4404   4407   4411   Ljava/lang/RuntimeException;
        //  4426   4434   4437   4441   Ljava/lang/RuntimeException;
        //  4431   4454   4457   4461   Ljava/lang/RuntimeException;
        //  4441   4464   4467   4471   Ljava/lang/RuntimeException;
        //  4481   4489   4492   4496   Ljava/lang/RuntimeException;
        //  4486   4509   4512   4516   Ljava/lang/RuntimeException;
        //  4496   4519   4522   4526   Ljava/lang/RuntimeException;
        //  4536   4544   4547   4551   Ljava/lang/RuntimeException;
        //  4604   4620   4623   4627   Ljava/lang/RuntimeException;
        //  4686   4876   4876   4880   Ljava/lang/RuntimeException;
        //  5041   5057   5060   5064   Ljava/lang/RuntimeException;
        //  5090   5104   5107   5111   Ljava/lang/RuntimeException;
        //  5137   5153   5156   5160   Ljava/lang/RuntimeException;
        //  5175   5183   5186   5190   Ljava/lang/RuntimeException;
        //  5180   5204   5207   5211   Ljava/lang/RuntimeException;
        //  5190   5214   5217   5221   Ljava/lang/RuntimeException;
        //  5211   5246   5249   5253   Ljava/lang/RuntimeException;
        //  5221   5256   5259   5263   Ljava/lang/RuntimeException;
        //  5289   5302   5305   5309   Ljava/lang/RuntimeException;
        //  5354   5368   5371   5375   Ljava/lang/RuntimeException;
        //  5417   5431   5434   5438   Ljava/lang/RuntimeException;
        //  5486   5500   5503   5507   Ljava/lang/RuntimeException;
        //  5549   5563   5566   5570   Ljava/lang/RuntimeException;
        //  5612   5626   5629   5633   Ljava/lang/RuntimeException;
        //  5675   5689   5692   5696   Ljava/lang/RuntimeException;
        //  5741   5755   5758   5762   Ljava/lang/RuntimeException;
        //  5802   5816   5819   5823   Ljava/lang/RuntimeException;
        //  5849   5865   5868   5872   Ljava/lang/RuntimeException;
        //  5899   5913   5916   5920   Ljava/lang/RuntimeException;
        //  5926   5960   5963   5967   Ljava/lang/RuntimeException;
        //  5937   5968   5971   5975   Ljava/lang/RuntimeException;
        //  5975   6007   6010   6014   Ljava/lang/RuntimeException;
        //  5978   6019   6022   6026   Ljava/lang/RuntimeException;
        //  6052   6066   6069   6073   Ljava/lang/RuntimeException;
        //  6099   6113   6116   6120   Ljava/lang/RuntimeException;
        //  6146   6154   6157   6161   Ljava/lang/RuntimeException;
        //  6151   6190   6193   6197   Ljava/lang/RuntimeException;
        //  6161   6202   6205   6209   Ljava/lang/RuntimeException;
        //  6224   6232   6235   6239   Ljava/lang/RuntimeException;
        //  6229   6253   6256   6260   Ljava/lang/RuntimeException;
        //  6239   6263   6266   6270   Ljava/lang/RuntimeException;
        //  6291   6306   6309   6313   Ljava/lang/RuntimeException;
        //  6303   6320   6323   6327   Ljava/lang/RuntimeException;
        //  6351   6366   6369   6373   Ljava/lang/RuntimeException;
        //  6363   6386   6389   6393   Ljava/lang/RuntimeException;
        //  6425   6461   6464   6468   Ljava/lang/RuntimeException;
        //  6444   6471   6474   6478   Ljava/lang/RuntimeException;
        //  6486   6506   6509   6513   Ljava/lang/RuntimeException;
        //  6503   6520   6523   6527   Ljava/lang/RuntimeException;
        //  6513   6535   6538   6542   Ljava/lang/RuntimeException;
        //  6564   6572   6575   6579   Ljava/lang/RuntimeException;
        //  6569   6592   6595   6599   Ljava/lang/RuntimeException;
        //  6579   6607   6610   6614   Ljava/lang/RuntimeException;
        //  6630   6647   6650   6654   Ljava/lang/RuntimeException;
        //  6659   6678   6681   6685   Ljava/lang/RuntimeException;
        //  6674   6698   6701   6705   Ljava/lang/RuntimeException;
        //  6762   6770   6773   6777   Ljava/lang/RuntimeException;
        //  6767   6806   6809   6813   Ljava/lang/RuntimeException;
        //  6777   6816   6819   6823   Ljava/lang/RuntimeException;
        //  6870   6880   6883   6887   Ljava/lang/RuntimeException;
        //  6875   6910   6913   6917   Ljava/lang/RuntimeException;
        //  6887   6922   6925   6929   Ljava/lang/RuntimeException;
        //  6937   6954   6957   6961   Ljava/lang/RuntimeException;
        //  7183   7203   7206   7210   Ljava/lang/RuntimeException;
        //  7212   7220   7223   7227   Ljava/lang/RuntimeException;
        //  7254   7270   7273   7277   Ljava/lang/RuntimeException;
        //  7279   7293   7296   7300   Ljava/lang/RuntimeException;
        //  7290   7306   7309   7313   Ljava/lang/RuntimeException;
        //  7300   7336   7339   7343   Ljava/lang/RuntimeException;
        //  7343   7369   7372   7376   Ljava/lang/RuntimeException;
        //  7352   7379   7382   7386   Ljava/lang/RuntimeException;
        //  7376   7392   7395   7399   Ljava/lang/RuntimeException;
        //  7399   7407   7410   7414   Ljava/lang/RuntimeException;
        //  7404   7426   7429   7433   Ljava/lang/RuntimeException;
        //  7414   7466   7469   7473   Ljava/lang/RuntimeException;
        //  7477   7608   7611   7615   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0211:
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
    
    private boolean lambda$handle$0(final AttributeModifier attributeModifier) {
        return attributeModifier.getUniqueId().equals(this.Vulcan_U);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[8];
        int n = 0;
        String s;
        int n2 = (s = "*I\u007fs\u0011I/$<\u000b$qLX*n\u0010rqI_?>^'sW\u0002*;\u000e;)L_s<\r/'H\r*n\u0006yMsu\u001e\u0007\u0004*If-\b*Ys|\u000e[K7\u0006*Y\u007fv\u001c\u0007").length();
        int n3 = 7;
        int n4 = -1;
    Label_0024:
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
                        Label_0256: {
                            if (length > 1) {
                                break Label_0256;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 33;
                                    case 1 -> 22;
                                    case 2 -> 61;
                                    case 3 -> 59;
                                    case 4 -> 81;
                                    case 5 -> 17;
                                    default -> 57;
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
                                continue Label_0024;
                            }
                            n2 = (s = "aU|a\fVc|B\u00052Hop_").length();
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
                            break Label_0024;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 51)));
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
