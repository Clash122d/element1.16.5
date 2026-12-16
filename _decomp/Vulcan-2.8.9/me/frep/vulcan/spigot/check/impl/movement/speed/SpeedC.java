// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.speed;

import org.bukkit.attribute.AttributeModifier;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.UUID;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Speed", type = 'C', complexType = "Air", description = "Moving too quickly in the air.")
public class SpeedC extends AbstractCheck
{
    public final UUID Vulcan_o;
    private static final String[] b;
    
    public SpeedC(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_o = UUID.fromString(SpeedC.b[4]);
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
        //    48: dup2           
        //    49: ldc2_w          50862977894630
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_Y:()[Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           7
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
        //    82: ifnonnull       110
        //    85: ifeq            3613
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload           15
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            154
        //   118: ifnonnull       146
        //   121: ifne            3613
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_n:([Ljava/lang/Object;)Z
        //   139: goto            146
        //   142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: lload_3        
        //   147: lconst_0       
        //   148: lcmp           
        //   149: ifle            192
        //   152: aload           15
        //   154: ifnonnull       192
        //   157: ifne            3613
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: bipush          50
        //   194: aload           15
        //   196: ifnonnull       254
        //   199: if_icmpgt       257
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: aload_0        
        //   210: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   213: aload           15
        //   215: lload_3        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: iflt            266
        //   221: ifnonnull       262
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: iconst_0       
        //   232: anewarray       Ljava/lang/Object;
        //   235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   245: bipush          50
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: if_icmple       258
        //   257: return         
        //   258: aload_0        
        //   259: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   276: dstore          16
        //   278: aload_0        
        //   279: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   282: iconst_0       
        //   283: anewarray       Ljava/lang/Object;
        //   286: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   289: iconst_0       
        //   290: anewarray       Ljava/lang/Object;
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   296: dstore          18
        //   298: aload_0        
        //   299: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   302: iconst_0       
        //   303: anewarray       Ljava/lang/Object;
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   309: iconst_0       
        //   310: anewarray       Ljava/lang/Object;
        //   313: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   316: istore          20
        //   318: aload_0        
        //   319: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   322: iconst_0       
        //   323: anewarray       Ljava/lang/Object;
        //   326: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   329: iconst_0       
        //   330: anewarray       Ljava/lang/Object;
        //   333: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)I
        //   336: aload           15
        //   338: ifnonnull       361
        //   341: bipush          40
        //   343: if_icmpge       364
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: iconst_1       
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: goto            365
        //   364: iconst_0       
        //   365: istore          21
        //   367: aload_0        
        //   368: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   371: iconst_0       
        //   372: anewarray       Ljava/lang/Object;
        //   375: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   385: aload           15
        //   387: ifnonnull       410
        //   390: bipush          30
        //   392: if_icmpge       413
        //   395: goto            402
        //   398: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   401: athrow         
        //   402: iconst_1       
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: goto            414
        //   413: iconst_0       
        //   414: istore          22
        //   416: aload_0        
        //   417: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   420: iconst_0       
        //   421: anewarray       Ljava/lang/Object;
        //   424: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   427: iconst_0       
        //   428: anewarray       Ljava/lang/Object;
        //   431: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //   434: aload           15
        //   436: ifnonnull       459
        //   439: bipush          30
        //   441: if_icmpge       462
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: iconst_1       
        //   452: goto            459
        //   455: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   458: athrow         
        //   459: goto            463
        //   462: iconst_0       
        //   463: istore          23
        //   465: aload_0        
        //   466: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   476: iconst_0       
        //   477: anewarray       Ljava/lang/Object;
        //   480: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HF:([Ljava/lang/Object;)I
        //   483: aload           15
        //   485: ifnonnull       508
        //   488: bipush          30
        //   490: if_icmpge       511
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: iconst_1       
        //   501: goto            508
        //   504: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   507: athrow         
        //   508: goto            512
        //   511: iconst_0       
        //   512: istore          24
        //   514: aload_0        
        //   515: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   518: lload           13
        //   520: iconst_2       
        //   521: anewarray       Ljava/lang/Object;
        //   524: dup_x2         
        //   525: dup_x2         
        //   526: pop            
        //   527: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   530: iconst_1       
        //   531: swap           
        //   532: aastore        
        //   533: dup_x1         
        //   534: swap           
        //   535: iconst_0       
        //   536: swap           
        //   537: aastore        
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_h:([Ljava/lang/Object;)D
        //   541: dstore          25
        //   543: iload           22
        //   545: aload           15
        //   547: lload_3        
        //   548: lconst_0       
        //   549: lcmp           
        //   550: ifle            616
        //   553: ifnonnull       608
        //   556: ifeq            574
        //   559: goto            566
        //   562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   565: athrow         
        //   566: dload           25
        //   568: ldc2_w          0.1
        //   571: dadd           
        //   572: dstore          25
        //   574: aload_0        
        //   575: iconst_1       
        //   576: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   579: dup            
        //   580: iconst_0       
        //   581: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   584: aastore        
        //   585: lload           9
        //   587: iconst_2       
        //   588: anewarray       Ljava/lang/Object;
        //   591: dup_x2         
        //   592: dup_x2         
        //   593: pop            
        //   594: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   597: iconst_1       
        //   598: swap           
        //   599: aastore        
        //   600: dup_x1         
        //   601: swap           
        //   602: iconst_0       
        //   603: swap           
        //   604: aastore        
        //   605: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //   608: lload_3        
        //   609: lconst_0       
        //   610: lcmp           
        //   611: iflt            655
        //   614: aload           15
        //   616: ifnonnull       655
        //   619: ifeq            637
        //   622: goto            629
        //   625: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   628: athrow         
        //   629: dload           25
        //   631: ldc2_w          0.1
        //   634: dadd           
        //   635: dstore          25
        //   637: aload_0        
        //   638: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   641: iconst_0       
        //   642: anewarray       Ljava/lang/Object;
        //   645: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   648: iconst_0       
        //   649: anewarray       Ljava/lang/Object;
        //   652: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)I
        //   655: bipush          15
        //   657: lload_3        
        //   658: lconst_0       
        //   659: lcmp           
        //   660: ifle            701
        //   663: aload           15
        //   665: ifnonnull       701
        //   668: if_icmpge       686
        //   671: goto            678
        //   674: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   677: athrow         
        //   678: dload           25
        //   680: ldc2_w          0.6
        //   683: dadd           
        //   684: dstore          25
        //   686: iload           20
        //   688: aload           15
        //   690: ifnonnull       790
        //   693: iconst_2       
        //   694: goto            701
        //   697: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   700: athrow         
        //   701: if_icmpne       788
        //   704: aload_0        
        //   705: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   708: iconst_0       
        //   709: anewarray       Ljava/lang/Object;
        //   712: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   715: iconst_0       
        //   716: anewarray       Ljava/lang/Object;
        //   719: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   722: aload           15
        //   724: ifnonnull       790
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: bipush          50
        //   736: if_icmpge       788
        //   739: goto            746
        //   742: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   745: athrow         
        //   746: dload           18
        //   748: ldc2_w          -0.07840000152587834
        //   751: dcmpl          
        //   752: aload           15
        //   754: lload_3        
        //   755: lconst_0       
        //   756: lcmp           
        //   757: iflt            792
        //   760: ifnonnull       790
        //   763: goto            770
        //   766: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   769: athrow         
        //   770: ifne            788
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: dload           25
        //   782: ldc2_w          0.165
        //   785: dadd           
        //   786: dstore          25
        //   788: iload           21
        //   790: aload           15
        //   792: lload_3        
        //   793: lconst_0       
        //   794: lcmp           
        //   795: ifle            823
        //   798: ifnonnull       821
        //   801: ifeq            819
        //   804: goto            811
        //   807: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   810: athrow         
        //   811: dload           25
        //   813: ldc2_w          0.25
        //   816: dadd           
        //   817: dstore          25
        //   819: iload           22
        //   821: aload           15
        //   823: ifnonnull       908
        //   826: ifeq            874
        //   829: goto            836
        //   832: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   835: athrow         
        //   836: iload           21
        //   838: aload           15
        //   840: lload_3        
        //   841: lconst_0       
        //   842: lcmp           
        //   843: iflt            910
        //   846: ifnonnull       908
        //   849: goto            856
        //   852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   855: athrow         
        //   856: ifeq            874
        //   859: goto            866
        //   862: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   865: athrow         
        //   866: dload           25
        //   868: ldc2_w          0.3
        //   871: dadd           
        //   872: dstore          25
        //   874: aload_0        
        //   875: iconst_1       
        //   876: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   879: dup            
        //   880: iconst_0       
        //   881: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   884: aastore        
        //   885: lload           9
        //   887: iconst_2       
        //   888: anewarray       Ljava/lang/Object;
        //   891: dup_x2         
        //   892: dup_x2         
        //   893: pop            
        //   894: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   897: iconst_1       
        //   898: swap           
        //   899: aastore        
        //   900: dup_x1         
        //   901: swap           
        //   902: iconst_0       
        //   903: swap           
        //   904: aastore        
        //   905: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //   908: aload           15
        //   910: lload_3        
        //   911: lconst_0       
        //   912: lcmp           
        //   913: ifle            941
        //   916: ifnonnull       939
        //   919: ifeq            937
        //   922: goto            929
        //   925: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   928: athrow         
        //   929: dload           25
        //   931: ldc2_w          0.05
        //   934: dadd           
        //   935: dstore          25
        //   937: iload           23
        //   939: aload           15
        //   941: lload_3        
        //   942: lconst_0       
        //   943: lcmp           
        //   944: iflt            977
        //   947: ifnonnull       975
        //   950: ifeq            968
        //   953: goto            960
        //   956: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   959: athrow         
        //   960: dload           25
        //   962: ldc2_w          0.1
        //   965: dadd           
        //   966: dstore          25
        //   968: iconst_0       
        //   969: anewarray       Ljava/lang/Object;
        //   972: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //   975: aload           15
        //   977: ifnonnull       1040
        //   980: ifeq            1022
        //   983: goto            990
        //   986: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   989: athrow         
        //   990: iload           24
        //   992: aload           15
        //   994: ifnonnull       1040
        //   997: goto            1004
        //  1000: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1003: athrow         
        //  1004: ifeq            1022
        //  1007: goto            1014
        //  1010: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1013: athrow         
        //  1014: dload           25
        //  1016: ldc2_w          0.3
        //  1019: dadd           
        //  1020: dstore          25
        //  1022: aload_0        
        //  1023: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1026: iconst_0       
        //  1027: anewarray       Ljava/lang/Object;
        //  1030: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1033: iconst_0       
        //  1034: anewarray       Ljava/lang/Object;
        //  1037: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //  1040: istore          27
        //  1042: aload_0        
        //  1043: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1046: iconst_0       
        //  1047: anewarray       Ljava/lang/Object;
        //  1050: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1053: iconst_0       
        //  1054: anewarray       Ljava/lang/Object;
        //  1057: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //  1060: astore          28
        //  1062: aload_0        
        //  1063: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1066: iconst_0       
        //  1067: anewarray       Ljava/lang/Object;
        //  1070: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1073: iconst_0       
        //  1074: anewarray       Ljava/lang/Object;
        //  1077: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //  1080: dstore          29
        //  1082: aload           28
        //  1084: aload           15
        //  1086: lload_3        
        //  1087: lconst_0       
        //  1088: lcmp           
        //  1089: iflt            1111
        //  1092: ifnonnull       1107
        //  1095: ifnull          1164
        //  1098: goto            1105
        //  1101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1104: athrow         
        //  1105: aload           28
        //  1107: iconst_0       
        //  1108: anewarray       Ljava/lang/Object;
        //  1111: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  1114: invokevirtual   org/bukkit/util/Vector.getX:()D
        //  1117: dstore          31
        //  1119: aload           28
        //  1121: iconst_0       
        //  1122: anewarray       Ljava/lang/Object;
        //  1125: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //  1128: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //  1131: dstore          33
        //  1133: dload           31
        //  1135: dload           33
        //  1137: iconst_2       
        //  1138: anewarray       Ljava/lang/Object;
        //  1141: dup_x2         
        //  1142: dup_x2         
        //  1143: pop            
        //  1144: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1147: iconst_1       
        //  1148: swap           
        //  1149: aastore        
        //  1150: dup_x2         
        //  1151: dup_x2         
        //  1152: pop            
        //  1153: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1156: iconst_0       
        //  1157: swap           
        //  1158: aastore        
        //  1159: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //  1162: dstore          29
        //  1164: iload           27
        //  1166: aload           15
        //  1168: lload_3        
        //  1169: lconst_0       
        //  1170: lcmp           
        //  1171: iflt            1512
        //  1174: ifnonnull       1510
        //  1177: tableswitch {
        //                0: 1360
        //                1: 1360
        //                2: 1360
        //                3: 1360
        //                4: 1360
        //                5: 1360
        //                6: 1360
        //                7: 1360
        //                8: 1382
        //                9: 1382
        //               10: 1382
        //               11: 1382
        //               12: 1382
        //               13: 1382
        //               14: 1382
        //               15: 1382
        //               16: 1404
        //               17: 1404
        //               18: 1404
        //               19: 1404
        //               20: 1404
        //               21: 1426
        //               22: 1426
        //               23: 1426
        //               24: 1426
        //               25: 1426
        //               26: 1448
        //               27: 1448
        //               28: 1448
        //               29: 1448
        //               30: 1448
        //               31: 1470
        //               32: 1470
        //               33: 1470
        //               34: 1470
        //               35: 1470
        //               36: 1492
        //               37: 1492
        //               38: 1492
        //               39: 1492
        //               40: 1492
        //          default: 1503
        //        }
        //  1356: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1359: athrow         
        //  1360: dload           25
        //  1362: dload           29
        //  1364: ldc2_w          0.05
        //  1367: dadd           
        //  1368: dadd           
        //  1369: dstore          25
        //  1371: aload           15
        //  1373: lload_3        
        //  1374: lconst_0       
        //  1375: lcmp           
        //  1376: ifle            1507
        //  1379: ifnull          1503
        //  1382: dload           25
        //  1384: dload           29
        //  1386: ldc2_w          0.75
        //  1389: dmul           
        //  1390: dadd           
        //  1391: dstore          25
        //  1393: aload           15
        //  1395: lload_3        
        //  1396: lconst_0       
        //  1397: lcmp           
        //  1398: ifle            1507
        //  1401: ifnull          1503
        //  1404: dload           25
        //  1406: dload           29
        //  1408: ldc2_w          0.6
        //  1411: dmul           
        //  1412: dadd           
        //  1413: dstore          25
        //  1415: aload           15
        //  1417: lload_3        
        //  1418: lconst_0       
        //  1419: lcmp           
        //  1420: iflt            1507
        //  1423: ifnull          1503
        //  1426: dload           25
        //  1428: dload           29
        //  1430: ldc2_w          0.5
        //  1433: dmul           
        //  1434: dadd           
        //  1435: dstore          25
        //  1437: aload           15
        //  1439: lload_3        
        //  1440: lconst_0       
        //  1441: lcmp           
        //  1442: iflt            1507
        //  1445: ifnull          1503
        //  1448: dload           25
        //  1450: dload           29
        //  1452: ldc2_w          0.35
        //  1455: dmul           
        //  1456: dadd           
        //  1457: dstore          25
        //  1459: aload           15
        //  1461: lload_3        
        //  1462: lconst_0       
        //  1463: lcmp           
        //  1464: iflt            1507
        //  1467: ifnull          1503
        //  1470: dload           25
        //  1472: dload           29
        //  1474: ldc2_w          0.25
        //  1477: dmul           
        //  1478: dadd           
        //  1479: dstore          25
        //  1481: aload           15
        //  1483: lload_3        
        //  1484: lconst_0       
        //  1485: lcmp           
        //  1486: ifle            1507
        //  1489: ifnull          1503
        //  1492: dload           25
        //  1494: dload           29
        //  1496: ldc2_w          0.1
        //  1499: dmul           
        //  1500: dadd           
        //  1501: dstore          25
        //  1503: iconst_0       
        //  1504: anewarray       Ljava/lang/Object;
        //  1507: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1510: aload           15
        //  1512: lload_3        
        //  1513: lconst_0       
        //  1514: lcmp           
        //  1515: ifle            1601
        //  1518: ifnonnull       1599
        //  1521: ifeq            1581
        //  1524: goto            1531
        //  1527: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1530: athrow         
        //  1531: aload_0        
        //  1532: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1535: iconst_0       
        //  1536: anewarray       Ljava/lang/Object;
        //  1539: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1542: iconst_0       
        //  1543: anewarray       Ljava/lang/Object;
        //  1546: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)I
        //  1549: bipush          20
        //  1551: aload           15
        //  1553: ifnonnull       1619
        //  1556: goto            1563
        //  1559: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1562: athrow         
        //  1563: if_icmpge       1581
        //  1566: goto            1573
        //  1569: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1572: athrow         
        //  1573: dload           25
        //  1575: ldc2_w          0.125
        //  1578: dadd           
        //  1579: dstore          25
        //  1581: aload_0        
        //  1582: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1585: iconst_0       
        //  1586: anewarray       Ljava/lang/Object;
        //  1589: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1592: iconst_0       
        //  1593: anewarray       Ljava/lang/Object;
        //  1596: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tx:([Ljava/lang/Object;)I
        //  1599: aload           15
        //  1601: lload_3        
        //  1602: lconst_0       
        //  1603: lcmp           
        //  1604: ifle            1666
        //  1607: ifnonnull       1664
        //  1610: bipush          40
        //  1612: goto            1619
        //  1615: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1618: athrow         
        //  1619: if_icmpge       1630
        //  1622: dload           25
        //  1624: ldc2_w          0.2
        //  1627: dadd           
        //  1628: dstore          25
        //  1630: aload_0        
        //  1631: iconst_1       
        //  1632: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1635: dup            
        //  1636: iconst_0       
        //  1637: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1640: aastore        
        //  1641: lload           9
        //  1643: iconst_2       
        //  1644: anewarray       Ljava/lang/Object;
        //  1647: dup_x2         
        //  1648: dup_x2         
        //  1649: pop            
        //  1650: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1653: iconst_1       
        //  1654: swap           
        //  1655: aastore        
        //  1656: dup_x1         
        //  1657: swap           
        //  1658: iconst_0       
        //  1659: swap           
        //  1660: aastore        
        //  1661: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1664: aload           15
        //  1666: lload_3        
        //  1667: lconst_0       
        //  1668: lcmp           
        //  1669: ifle            1702
        //  1672: ifnonnull       1700
        //  1675: ifeq            1693
        //  1678: goto            1685
        //  1681: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1684: athrow         
        //  1685: dload           25
        //  1687: ldc2_w          0.025
        //  1690: dadd           
        //  1691: dstore          25
        //  1693: iconst_0       
        //  1694: anewarray       Ljava/lang/Object;
        //  1697: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  1700: aload           15
        //  1702: ifnonnull       1830
        //  1705: ifeq            1796
        //  1708: goto            1715
        //  1711: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1714: athrow         
        //  1715: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Z:Z
        //  1718: aload           15
        //  1720: ifnonnull       1830
        //  1723: goto            1730
        //  1726: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1729: athrow         
        //  1730: ifeq            1796
        //  1733: goto            1740
        //  1736: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1739: athrow         
        //  1740: aload_0        
        //  1741: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1744: iconst_0       
        //  1745: anewarray       Ljava/lang/Object;
        //  1748: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1751: iconst_0       
        //  1752: anewarray       Ljava/lang/Object;
        //  1755: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)I
        //  1758: aload           15
        //  1760: lload_3        
        //  1761: lconst_0       
        //  1762: lcmp           
        //  1763: iflt            1832
        //  1766: ifnonnull       1830
        //  1769: goto            1776
        //  1772: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1775: athrow         
        //  1776: bipush          20
        //  1778: if_icmpge       1796
        //  1781: goto            1788
        //  1784: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1787: athrow         
        //  1788: dload           25
        //  1790: ldc2_w          0.1
        //  1793: dadd           
        //  1794: dstore          25
        //  1796: aload_0        
        //  1797: iconst_1       
        //  1798: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1801: dup            
        //  1802: iconst_0       
        //  1803: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1806: aastore        
        //  1807: lload           9
        //  1809: iconst_2       
        //  1810: anewarray       Ljava/lang/Object;
        //  1813: dup_x2         
        //  1814: dup_x2         
        //  1815: pop            
        //  1816: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1819: iconst_1       
        //  1820: swap           
        //  1821: aastore        
        //  1822: dup_x1         
        //  1823: swap           
        //  1824: iconst_0       
        //  1825: swap           
        //  1826: aastore        
        //  1827: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1830: aload           15
        //  1832: lload_3        
        //  1833: lconst_0       
        //  1834: lcmp           
        //  1835: ifle            1895
        //  1838: ifnonnull       1893
        //  1841: ifeq            1859
        //  1844: goto            1851
        //  1847: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1850: athrow         
        //  1851: dload           25
        //  1853: ldc2_w          0.325
        //  1856: dadd           
        //  1857: dstore          25
        //  1859: aload_0        
        //  1860: iconst_1       
        //  1861: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1864: dup            
        //  1865: iconst_0       
        //  1866: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1869: aastore        
        //  1870: lload           9
        //  1872: iconst_2       
        //  1873: anewarray       Ljava/lang/Object;
        //  1876: dup_x2         
        //  1877: dup_x2         
        //  1878: pop            
        //  1879: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1882: iconst_1       
        //  1883: swap           
        //  1884: aastore        
        //  1885: dup_x1         
        //  1886: swap           
        //  1887: iconst_0       
        //  1888: swap           
        //  1889: aastore        
        //  1890: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1893: aload           15
        //  1895: lload_3        
        //  1896: lconst_0       
        //  1897: lcmp           
        //  1898: iflt            1961
        //  1901: ifnonnull       1959
        //  1904: ifeq            1925
        //  1907: goto            1914
        //  1910: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1913: athrow         
        //  1914: dload           25
        //  1916: dload           29
        //  1918: ldc2_w          2.0
        //  1921: dmul           
        //  1922: dadd           
        //  1923: dstore          25
        //  1925: aload_0        
        //  1926: iconst_1       
        //  1927: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1930: dup            
        //  1931: iconst_0       
        //  1932: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPEED_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1935: aastore        
        //  1936: lload           9
        //  1938: iconst_2       
        //  1939: anewarray       Ljava/lang/Object;
        //  1942: dup_x2         
        //  1943: dup_x2         
        //  1944: pop            
        //  1945: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1948: iconst_1       
        //  1949: swap           
        //  1950: aastore        
        //  1951: dup_x1         
        //  1952: swap           
        //  1953: iconst_0       
        //  1954: swap           
        //  1955: aastore        
        //  1956: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  1959: aload           15
        //  1961: lload_3        
        //  1962: lconst_0       
        //  1963: lcmp           
        //  1964: ifle            2028
        //  1967: ifnonnull       2020
        //  1970: ifeq            1986
        //  1973: goto            1980
        //  1976: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1979: athrow         
        //  1980: dload           25
        //  1982: dconst_1       
        //  1983: dadd           
        //  1984: dstore          25
        //  1986: aload_0        
        //  1987: iconst_1       
        //  1988: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1991: dup            
        //  1992: iconst_0       
        //  1993: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1996: aastore        
        //  1997: lload           9
        //  1999: iconst_2       
        //  2000: anewarray       Ljava/lang/Object;
        //  2003: dup_x2         
        //  2004: dup_x2         
        //  2005: pop            
        //  2006: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2009: iconst_1       
        //  2010: swap           
        //  2011: aastore        
        //  2012: dup_x1         
        //  2013: swap           
        //  2014: iconst_0       
        //  2015: swap           
        //  2016: aastore        
        //  2017: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  2020: lload_3        
        //  2021: lconst_0       
        //  2022: lcmp           
        //  2023: iflt            2067
        //  2026: aload           15
        //  2028: ifnonnull       2067
        //  2031: ifeq            2049
        //  2034: goto            2041
        //  2037: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2040: athrow         
        //  2041: dload           25
        //  2043: ldc2_w          0.05
        //  2046: dadd           
        //  2047: dstore          25
        //  2049: aload_0        
        //  2050: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2053: iconst_0       
        //  2054: anewarray       Ljava/lang/Object;
        //  2057: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2060: iconst_0       
        //  2061: anewarray       Ljava/lang/Object;
        //  2064: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_E:([Ljava/lang/Object;)I
        //  2067: bipush          30
        //  2069: aload           15
        //  2071: lload_3        
        //  2072: lconst_0       
        //  2073: lcmp           
        //  2074: iflt            2120
        //  2077: ifnonnull       2118
        //  2080: if_icmpge       2098
        //  2083: goto            2090
        //  2086: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2089: athrow         
        //  2090: dload           25
        //  2092: ldc2_w          0.75
        //  2095: dadd           
        //  2096: dstore          25
        //  2098: aload_0        
        //  2099: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2102: iconst_0       
        //  2103: anewarray       Ljava/lang/Object;
        //  2106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2109: iconst_0       
        //  2110: anewarray       Ljava/lang/Object;
        //  2113: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t_:([Ljava/lang/Object;)I
        //  2116: bipush          30
        //  2118: aload           15
        //  2120: lload_3        
        //  2121: lconst_0       
        //  2122: lcmp           
        //  2123: iflt            2174
        //  2126: ifnonnull       2166
        //  2129: if_icmpge       2147
        //  2132: goto            2139
        //  2135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2138: athrow         
        //  2139: dload           25
        //  2141: ldc2_w          2.0
        //  2144: dadd           
        //  2145: dstore          25
        //  2147: aload_0        
        //  2148: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2151: iconst_0       
        //  2152: anewarray       Ljava/lang/Object;
        //  2155: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2158: iconst_0       
        //  2159: anewarray       Ljava/lang/Object;
        //  2162: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  2165: iconst_5       
        //  2166: lload_3        
        //  2167: lconst_0       
        //  2168: lcmp           
        //  2169: iflt            2242
        //  2172: aload           15
        //  2174: ifnonnull       2242
        //  2177: if_icmpge       2204
        //  2180: goto            2187
        //  2183: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2186: athrow         
        //  2187: dload           25
        //  2189: dconst_1       
        //  2190: dadd           
        //  2191: dstore          25
        //  2193: aload           15
        //  2195: lload_3        
        //  2196: lconst_0       
        //  2197: lcmp           
        //  2198: iflt            2305
        //  2201: ifnull          2301
        //  2204: aload_0        
        //  2205: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2208: iconst_0       
        //  2209: anewarray       Ljava/lang/Object;
        //  2212: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2215: iconst_0       
        //  2216: anewarray       Ljava/lang/Object;
        //  2219: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  2222: aload           15
        //  2224: ifnonnull       2308
        //  2227: goto            2234
        //  2230: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2233: athrow         
        //  2234: iconst_5       
        //  2235: goto            2242
        //  2238: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2241: athrow         
        //  2242: if_icmple       2301
        //  2245: aload_0        
        //  2246: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2249: iconst_0       
        //  2250: anewarray       Ljava/lang/Object;
        //  2253: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2256: iconst_0       
        //  2257: anewarray       Ljava/lang/Object;
        //  2260: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //  2263: aload           15
        //  2265: lload_3        
        //  2266: lconst_0       
        //  2267: lcmp           
        //  2268: ifle            2310
        //  2271: ifnonnull       2308
        //  2274: goto            2281
        //  2277: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2280: athrow         
        //  2281: bipush          25
        //  2283: if_icmpge       2301
        //  2286: goto            2293
        //  2289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2292: athrow         
        //  2293: dload           25
        //  2295: ldc2_w          0.5
        //  2298: dadd           
        //  2299: dstore          25
        //  2301: iconst_0       
        //  2302: anewarray       Ljava/lang/Object;
        //  2305: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  2308: aload           15
        //  2310: ifnonnull       2862
        //  2313: ifeq            2844
        //  2316: goto            2323
        //  2319: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2322: athrow         
        //  2323: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qt:Z
        //  2326: aload           15
        //  2328: lload_3        
        //  2329: lconst_0       
        //  2330: lcmp           
        //  2331: ifle            2864
        //  2334: ifnonnull       2862
        //  2337: goto            2344
        //  2340: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2343: athrow         
        //  2344: ifeq            2844
        //  2347: goto            2354
        //  2350: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2353: athrow         
        //  2354: aload_0        
        //  2355: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2358: iconst_0       
        //  2359: anewarray       Ljava/lang/Object;
        //  2362: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2365: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  2368: invokeinterface org/bukkit/entity/Player.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  2373: astore          31
        //  2375: aload           31
        //  2377: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  2382: aload           15
        //  2384: ifnonnull       2411
        //  2387: ifnull          2813
        //  2390: goto            2397
        //  2393: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2396: athrow         
        //  2397: aload           31
        //  2399: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  2404: goto            2411
        //  2407: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2410: athrow         
        //  2411: invokeinterface java/util/Collection.isEmpty:()Z
        //  2416: ifne            2813
        //  2419: new             Ljava/util/ArrayList;
        //  2422: dup            
        //  2423: aload           31
        //  2425: invokeinterface org/bukkit/attribute/AttributeInstance.getModifiers:()Ljava/util/Collection;
        //  2430: invokespecial   java/util/ArrayList.<init>:(Ljava/util/Collection;)V
        //  2433: astore          32
        //  2435: iconst_0       
        //  2436: anewarray       Ljava/lang/Object;
        //  2439: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_a:([Ljava/lang/Object;)Z
        //  2442: aload           15
        //  2444: ifnonnull       2477
        //  2447: ifeq            2478
        //  2450: goto            2457
        //  2453: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2456: athrow         
        //  2457: aload           32
        //  2459: aload_0        
        //  2460: invokedynamic   BootstrapMethod #0, test:(Lme/frep/vulcan/spigot/check/impl/movement/speed/SpeedC;)Ljava/util/function/Predicate;
        //  2465: invokeinterface java/util/List.removeIf:(Ljava/util/function/Predicate;)Z
        //  2470: goto            2477
        //  2473: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2476: athrow         
        //  2477: pop            
        //  2478: aload           32
        //  2480: aload           15
        //  2482: ifnonnull       2497
        //  2485: ifnull          2813
        //  2488: goto            2495
        //  2491: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2494: athrow         
        //  2495: aload           32
        //  2497: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  2502: astore          33
        //  2504: aload           33
        //  2506: invokeinterface java/util/Iterator.hasNext:()Z
        //  2511: ifeq            2813
        //  2514: aload           33
        //  2516: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  2521: checkcast       Lorg/bukkit/attribute/AttributeModifier;
        //  2524: astore          34
        //  2526: lload_3        
        //  2527: lconst_0       
        //  2528: lcmp           
        //  2529: ifle            2844
        //  2532: aload           34
        //  2534: lload_3        
        //  2535: lconst_0       
        //  2536: lcmp           
        //  2537: ifle            2586
        //  2540: aload           15
        //  2542: ifnonnull       2586
        //  2545: invokevirtual   org/bukkit/attribute/AttributeModifier.getName:()Ljava/lang/String;
        //  2548: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  2551: iconst_0       
        //  2552: aaload         
        //  2553: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  2556: aload           15
        //  2558: ifnonnull       2862
        //  2561: goto            2568
        //  2564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2567: athrow         
        //  2568: ifeq            2584
        //  2571: goto            2578
        //  2574: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2577: athrow         
        //  2578: lload_3        
        //  2579: lconst_0       
        //  2580: lcmp           
        //  2581: ifgt            2504
        //  2584: aload           34
        //  2586: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2589: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_SCALAR:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2592: aload           15
        //  2594: lload_3        
        //  2595: lconst_0       
        //  2596: lcmp           
        //  2597: iflt            2666
        //  2600: ifnonnull       2664
        //  2603: if_acmpne       2656
        //  2606: goto            2613
        //  2609: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2612: athrow         
        //  2613: aload           34
        //  2615: aload           15
        //  2617: ifnonnull       2658
        //  2620: goto            2627
        //  2623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2626: athrow         
        //  2627: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2630: dconst_0       
        //  2631: dcmpl          
        //  2632: ifle            2656
        //  2635: goto            2642
        //  2638: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2641: athrow         
        //  2642: dload           25
        //  2644: aload           34
        //  2646: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2649: ldc2_w          0.4
        //  2652: dmul           
        //  2653: dadd           
        //  2654: dstore          25
        //  2656: aload           34
        //  2658: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2661: getstatic       org/bukkit/attribute/AttributeModifier$Operation.ADD_NUMBER:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2664: aload           15
        //  2666: ifnonnull       2754
        //  2669: if_acmpne       2728
        //  2672: goto            2679
        //  2675: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2678: athrow         
        //  2679: aload           34
        //  2681: aload           15
        //  2683: lload_3        
        //  2684: lconst_0       
        //  2685: lcmp           
        //  2686: iflt            2738
        //  2689: ifnonnull       2730
        //  2692: goto            2699
        //  2695: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2698: athrow         
        //  2699: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2702: dconst_0       
        //  2703: dcmpl          
        //  2704: ifle            2728
        //  2707: goto            2714
        //  2710: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2713: athrow         
        //  2714: dload           25
        //  2716: aload           34
        //  2718: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2721: ldc2_w          3.5
        //  2724: dmul           
        //  2725: dadd           
        //  2726: dstore          25
        //  2728: aload           34
        //  2730: lload_3        
        //  2731: lconst_0       
        //  2732: lcmp           
        //  2733: ifle            2759
        //  2736: aload           15
        //  2738: ifnonnull       2759
        //  2741: invokevirtual   org/bukkit/attribute/AttributeModifier.getOperation:()Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2744: getstatic       org/bukkit/attribute/AttributeModifier$Operation.MULTIPLY_SCALAR_1:Lorg/bukkit/attribute/AttributeModifier$Operation;
        //  2747: goto            2754
        //  2750: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2753: athrow         
        //  2754: if_acmpne       2808
        //  2757: aload           34
        //  2759: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2762: lload_3        
        //  2763: lconst_0       
        //  2764: lcmp           
        //  2765: iflt            2806
        //  2768: dconst_0       
        //  2769: aload           15
        //  2771: ifnonnull       2805
        //  2774: dcmpl          
        //  2775: ifle            2808
        //  2778: goto            2785
        //  2781: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2784: athrow         
        //  2785: dload           25
        //  2787: dconst_1       
        //  2788: aload           34
        //  2790: invokevirtual   org/bukkit/attribute/AttributeModifier.getAmount:()D
        //  2793: ldc2_w          0.05
        //  2796: dadd           
        //  2797: dadd           
        //  2798: goto            2805
        //  2801: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2804: athrow         
        //  2805: dmul           
        //  2806: dstore          25
        //  2808: aload           15
        //  2810: ifnull          2504
        //  2813: ldc2_w          0.10000000149011612
        //  2816: dstore          32
        //  2818: aload           31
        //  2820: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  2825: ldc2_w          0.10000000149011612
        //  2828: ddiv           
        //  2829: dconst_1       
        //  2830: dsub           
        //  2831: dstore          34
        //  2833: dload           25
        //  2835: dload           34
        //  2837: ldc2_w          0.3
        //  2840: dmul           
        //  2841: dadd           
        //  2842: dstore          25
        //  2844: aload_0        
        //  2845: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2848: iconst_0       
        //  2849: anewarray       Ljava/lang/Object;
        //  2852: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2855: iconst_0       
        //  2856: anewarray       Ljava/lang/Object;
        //  2859: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  2862: aload           15
        //  2864: ifnonnull       2958
        //  2867: ifeq            2952
        //  2870: goto            2877
        //  2873: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2876: athrow         
        //  2877: aload_0        
        //  2878: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2881: iconst_0       
        //  2882: anewarray       Ljava/lang/Object;
        //  2885: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2888: iconst_0       
        //  2889: anewarray       Ljava/lang/Object;
        //  2892: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  2895: aload           15
        //  2897: lload_3        
        //  2898: lconst_0       
        //  2899: lcmp           
        //  2900: ifle            2960
        //  2903: ifnonnull       2958
        //  2906: goto            2913
        //  2909: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2912: athrow         
        //  2913: ifle            2952
        //  2916: goto            2923
        //  2919: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2922: athrow         
        //  2923: dload           25
        //  2925: aload_0        
        //  2926: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2929: iconst_0       
        //  2930: anewarray       Ljava/lang/Object;
        //  2933: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2936: iconst_0       
        //  2937: anewarray       Ljava/lang/Object;
        //  2940: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  2943: i2f            
        //  2944: ldc_w           0.075
        //  2947: fmul           
        //  2948: f2d            
        //  2949: dadd           
        //  2950: dstore          25
        //  2952: dload           25
        //  2954: ldc2_w          0.36
        //  2957: dcmpg          
        //  2958: aload           15
        //  2960: ifnonnull       3197
        //  2963: ifge            2978
        //  2966: goto            2973
        //  2969: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2972: athrow         
        //  2973: ldc2_w          0.36
        //  2976: dstore          25
        //  2978: aload_0        
        //  2979: bipush          28
        //  2981: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  2984: dup            
        //  2985: iconst_0       
        //  2986: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //  2989: aastore        
        //  2990: dup            
        //  2991: iconst_1       
        //  2992: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  2995: aastore        
        //  2996: dup            
        //  2997: iconst_2       
        //  2998: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3001: aastore        
        //  3002: dup            
        //  3003: iconst_3       
        //  3004: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3007: aastore        
        //  3008: dup            
        //  3009: iconst_4       
        //  3010: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3013: aastore        
        //  3014: dup            
        //  3015: iconst_5       
        //  3016: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3019: aastore        
        //  3020: dup            
        //  3021: bipush          6
        //  3023: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3026: aastore        
        //  3027: dup            
        //  3028: bipush          7
        //  3030: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3033: aastore        
        //  3034: dup            
        //  3035: bipush          8
        //  3037: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3040: aastore        
        //  3041: dup            
        //  3042: bipush          9
        //  3044: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3047: aastore        
        //  3048: dup            
        //  3049: bipush          10
        //  3051: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3054: aastore        
        //  3055: dup            
        //  3056: bipush          11
        //  3058: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3061: aastore        
        //  3062: dup            
        //  3063: bipush          12
        //  3065: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3068: aastore        
        //  3069: dup            
        //  3070: bipush          13
        //  3072: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3075: aastore        
        //  3076: dup            
        //  3077: bipush          14
        //  3079: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3082: aastore        
        //  3083: dup            
        //  3084: bipush          15
        //  3086: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3089: aastore        
        //  3090: dup            
        //  3091: bipush          16
        //  3093: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3096: aastore        
        //  3097: dup            
        //  3098: bipush          17
        //  3100: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3103: aastore        
        //  3104: dup            
        //  3105: bipush          18
        //  3107: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3110: aastore        
        //  3111: dup            
        //  3112: bipush          19
        //  3114: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3117: aastore        
        //  3118: dup            
        //  3119: bipush          20
        //  3121: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3124: aastore        
        //  3125: dup            
        //  3126: bipush          21
        //  3128: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3131: aastore        
        //  3132: dup            
        //  3133: bipush          22
        //  3135: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3138: aastore        
        //  3139: dup            
        //  3140: bipush          23
        //  3142: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3145: aastore        
        //  3146: dup            
        //  3147: bipush          24
        //  3149: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3152: aastore        
        //  3153: dup            
        //  3154: bipush          25
        //  3156: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3159: aastore        
        //  3160: dup            
        //  3161: bipush          26
        //  3163: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3166: aastore        
        //  3167: dup            
        //  3168: bipush          27
        //  3170: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_CRAM_FIX:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3173: aastore        
        //  3174: lload           9
        //  3176: iconst_2       
        //  3177: anewarray       Ljava/lang/Object;
        //  3180: dup_x2         
        //  3181: dup_x2         
        //  3182: pop            
        //  3183: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3186: iconst_1       
        //  3187: swap           
        //  3188: aastore        
        //  3189: dup_x1         
        //  3190: swap           
        //  3191: iconst_0       
        //  3192: swap           
        //  3193: aastore        
        //  3194: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  3197: istore          31
        //  3199: dload           16
        //  3201: dload           25
        //  3203: dsub           
        //  3204: dstore          32
        //  3206: iload           20
        //  3208: aload           15
        //  3210: lload_3        
        //  3211: lconst_0       
        //  3212: lcmp           
        //  3213: ifle            3245
        //  3216: ifnonnull       3243
        //  3219: iconst_1       
        //  3220: if_icmple       3262
        //  3223: goto            3230
        //  3226: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3229: athrow         
        //  3230: dload           32
        //  3232: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yJ:D
        //  3235: dcmpl          
        //  3236: goto            3243
        //  3239: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3242: athrow         
        //  3243: aload           15
        //  3245: ifnonnull       3259
        //  3248: ifle            3262
        //  3251: goto            3258
        //  3254: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3257: athrow         
        //  3258: iconst_1       
        //  3259: goto            3263
        //  3262: iconst_0       
        //  3263: istore          34
        //  3265: iload           34
        //  3267: aload           15
        //  3269: lload_3        
        //  3270: lconst_0       
        //  3271: lcmp           
        //  3272: ifle            3298
        //  3275: ifnonnull       3290
        //  3278: ifeq            3598
        //  3281: goto            3288
        //  3284: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3287: athrow         
        //  3288: iload           31
        //  3290: lload_3        
        //  3291: lconst_0       
        //  3292: lcmp           
        //  3293: ifle            3354
        //  3296: aload           15
        //  3298: ifnonnull       3354
        //  3301: ifne            3598
        //  3304: goto            3311
        //  3307: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3310: athrow         
        //  3311: aload_0        
        //  3312: aload           15
        //  3314: ifnonnull       3488
        //  3317: goto            3324
        //  3320: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3323: athrow         
        //  3324: lload           11
        //  3326: iconst_1       
        //  3327: anewarray       Ljava/lang/Object;
        //  3330: dup_x2         
        //  3331: dup_x2         
        //  3332: pop            
        //  3333: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3336: iconst_0       
        //  3337: swap           
        //  3338: aastore        
        //  3339: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_p:([Ljava/lang/Object;)D
        //  3342: aload_0        
        //  3343: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_A:D
        //  3346: dcmpl          
        //  3347: goto            3354
        //  3350: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3353: athrow         
        //  3354: lload_3        
        //  3355: lconst_0       
        //  3356: lcmp           
        //  3357: iflt            3369
        //  3360: ifgt            3487
        //  3363: dload           32
        //  3365: ldc2_w          0.5
        //  3368: dcmpl          
        //  3369: aload           15
        //  3371: lload_3        
        //  3372: lconst_0       
        //  3373: lcmp           
        //  3374: iflt            3412
        //  3377: ifnonnull       3410
        //  3380: goto            3387
        //  3383: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3386: athrow         
        //  3387: ifle            3613
        //  3390: goto            3397
        //  3393: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3396: athrow         
        //  3397: dload           32
        //  3399: ldc2_w          100.0
        //  3402: dcmpg          
        //  3403: goto            3410
        //  3406: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3409: athrow         
        //  3410: aload           15
        //  3412: ifnonnull       3484
        //  3415: ifge            3613
        //  3418: goto            3425
        //  3421: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3424: athrow         
        //  3425: aload_0        
        //  3426: aload           15
        //  3428: lload_3        
        //  3429: lconst_0       
        //  3430: lcmp           
        //  3431: iflt            3584
        //  3434: ifnonnull       3488
        //  3437: goto            3444
        //  3440: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3443: athrow         
        //  3444: iconst_1       
        //  3445: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  3448: dup            
        //  3449: iconst_0       
        //  3450: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  3453: aastore        
        //  3454: lload           9
        //  3456: iconst_2       
        //  3457: anewarray       Ljava/lang/Object;
        //  3460: dup_x2         
        //  3461: dup_x2         
        //  3462: pop            
        //  3463: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3466: iconst_1       
        //  3467: swap           
        //  3468: aastore        
        //  3469: dup_x1         
        //  3470: swap           
        //  3471: iconst_0       
        //  3472: swap           
        //  3473: aastore        
        //  3474: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_H:([Ljava/lang/Object;)Z
        //  3477: goto            3484
        //  3480: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3483: athrow         
        //  3484: ifne            3613
        //  3487: aload_0        
        //  3488: new             Ljava/lang/StringBuilder;
        //  3491: dup            
        //  3492: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3495: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  3498: iconst_1       
        //  3499: aaload         
        //  3500: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3503: dload           16
        //  3505: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3508: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  3511: iconst_3       
        //  3512: aaload         
        //  3513: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3516: dload           25
        //  3518: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3521: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  3524: iconst_2       
        //  3525: aaload         
        //  3526: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3529: dload           32
        //  3531: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3534: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  3537: iconst_5       
        //  3538: aaload         
        //  3539: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3542: iload           20
        //  3544: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3547: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.b:[Ljava/lang/String;
        //  3550: bipush          6
        //  3552: aaload         
        //  3553: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3556: dload           18
        //  3558: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3561: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3564: lload           5
        //  3566: iconst_2       
        //  3567: anewarray       Ljava/lang/Object;
        //  3570: dup_x2         
        //  3571: dup_x2         
        //  3572: pop            
        //  3573: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3576: iconst_1       
        //  3577: swap           
        //  3578: aastore        
        //  3579: dup_x1         
        //  3580: swap           
        //  3581: iconst_0       
        //  3582: swap           
        //  3583: aastore        
        //  3584: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_s:([Ljava/lang/Object;)V
        //  3587: lload_3        
        //  3588: lconst_0       
        //  3589: lcmp           
        //  3590: ifle            3606
        //  3593: aload           15
        //  3595: ifnull          3613
        //  3598: aload_0        
        //  3599: iconst_0       
        //  3600: anewarray       Ljava/lang/Object;
        //  3603: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.Vulcan_f:([Ljava/lang/Object;)V
        //  3606: goto            3613
        //  3609: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3612: athrow         
        //  3613: return         
        //    StackMapTable: 01 34 FF 00 5B 00 0A 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 00 01 07 00 24 03 4A 07 00 24 43 01 50 07 00 24 03 4A 07 00 24 43 01 FF 00 07 00 0A 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 00 02 01 07 00 49 48 07 00 24 03 54 07 00 24 43 01 4C 07 00 24 03 51 07 00 24 43 07 00 59 52 07 00 24 FF 00 03 00 0A 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 00 02 01 01 02 00 43 07 00 59 FF 00 03 00 0A 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 00 02 07 00 59 07 00 48 FF 00 52 00 0D 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 00 01 07 00 24 03 43 07 00 24 43 01 02 40 01 FF 00 31 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 01 07 00 24 03 07 61 01 FF 00 07 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 07 51 01 52 07 00 24 03 07 4A 07 00 24 FF 00 03 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 01 5C 07 00 24 43 01 47 07 00 24 03 53 07 00 24 43 01 45 07 00 24 03 07 41 01 FF 00 01 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 4F 07 00 24 43 01 45 07 00 24 03 07 61 01 FF 00 01 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 41 01 FF 00 01 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 4E 07 00 24 03 07 46 01 FF 00 01 00 12 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 00 02 01 07 00 49 48 07 00 24 03 49 07 00 24 43 01 45 07 00 24 03 07 51 01 FF 00 3C 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 01 07 00 24 03 41 07 00 B7 FF 00 03 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 07 00 B7 07 00 48 34 F7 00 BF 07 00 24 03 15 15 15 15 15 15 0A 43 07 00 48 42 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4E 07 00 24 03 5B 07 00 24 FF 00 03 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 01 45 07 00 24 03 07 51 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4D 07 00 24 FF 00 03 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 01 0A 61 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4E 07 00 24 03 07 46 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 48 07 00 24 03 4A 07 00 24 43 01 45 07 00 24 03 5F 07 00 24 43 01 47 07 00 24 03 07 61 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4E 07 00 24 03 07 61 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4E 07 00 24 03 0A 61 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 4E 07 00 24 03 05 61 01 FF 00 07 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 48 07 00 24 03 07 51 01 52 07 00 24 03 07 FF 00 13 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 03 01 01 07 00 49 4E 07 00 24 03 07 FF 00 12 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 01 FF 00 07 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 03 01 01 07 00 49 48 07 00 24 03 10 59 07 00 24 43 01 43 07 00 24 FF 00 03 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 01 62 07 00 24 43 01 47 07 00 24 03 07 43 07 00 48 42 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 48 07 00 24 03 50 07 00 24 43 01 45 07 00 24 03 FF 00 26 00 16 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 00 01 07 00 24 03 49 07 00 24 43 07 01 1F FF 00 29 00 17 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 00 01 07 00 24 03 4F 07 00 24 43 01 00 4C 07 00 24 03 41 07 01 25 FC 00 06 07 01 4A FF 00 3B 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 01 07 00 24 43 01 45 07 00 24 03 05 41 07 01 53 56 07 00 24 03 49 07 00 24 43 07 01 53 4A 07 00 24 03 0D 41 07 01 53 FF 00 05 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 02 07 01 62 07 01 62 FF 00 01 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 03 07 01 62 07 01 62 07 00 49 48 07 00 24 03 4F 07 00 24 43 07 01 53 4A 07 00 24 03 0D 41 07 01 53 FF 00 07 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 02 07 01 53 07 00 49 4B 07 00 24 FF 00 03 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 02 07 01 62 07 01 62 44 07 01 53 55 07 00 24 03 4F 07 00 24 FF 00 03 00 19 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 07 01 19 07 01 25 07 01 4A 07 01 53 00 02 03 03 40 03 01 F8 00 04 FA 00 1E 51 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 48 07 00 24 03 5F 07 00 24 43 01 45 07 00 24 03 1C 45 01 FF 00 01 00 15 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 00 02 01 07 00 49 48 07 00 24 03 04 F7 00 DA 01 FF 00 1C 00 17 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 00 01 07 00 24 03 48 07 00 24 43 01 FF 00 01 00 17 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 00 02 01 07 00 49 48 07 00 24 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 01 00 01 07 00 24 03 41 01 FF 00 07 00 18 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 01 00 02 01 07 00 49 48 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 4E 01 4D 07 00 24 43 01 45 07 00 24 03 48 07 00 24 43 01 FF 00 01 00 18 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 01 00 02 01 07 00 49 48 07 00 24 03 4E 07 00 24 43 07 00 02 63 07 00 24 43 01 02 40 07 00 02 FF 00 5F 00 18 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 03 03 01 01 01 01 01 03 01 07 00 B7 03 01 03 01 00 02 07 00 02 07 00 48 0D 07 42 07 00 24 FF 00 03 00 0A 07 00 02 07 00 48 07 00 2C 04 04 04 04 04 04 07 00 49 00 00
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
        //  199    224    227    231    Ljava/lang/RuntimeException;
        //  209    247    250    254    Ljava/lang/RuntimeException;
        //  318    346    349    353    Ljava/lang/RuntimeException;
        //  341    354    357    361    Ljava/lang/RuntimeException;
        //  367    395    398    402    Ljava/lang/RuntimeException;
        //  390    403    406    410    Ljava/lang/RuntimeException;
        //  416    444    447    451    Ljava/lang/RuntimeException;
        //  439    452    455    459    Ljava/lang/RuntimeException;
        //  465    493    496    500    Ljava/lang/RuntimeException;
        //  488    501    504    508    Ljava/lang/RuntimeException;
        //  543    559    562    566    Ljava/lang/RuntimeException;
        //  608    622    625    629    Ljava/lang/RuntimeException;
        //  655    671    674    678    Ljava/lang/RuntimeException;
        //  686    694    697    701    Ljava/lang/RuntimeException;
        //  701    727    730    734    Ljava/lang/RuntimeException;
        //  704    739    742    746    Ljava/lang/RuntimeException;
        //  734    763    766    770    Ljava/lang/RuntimeException;
        //  746    773    776    780    Ljava/lang/RuntimeException;
        //  790    804    807    811    Ljava/lang/RuntimeException;
        //  821    829    832    836    Ljava/lang/RuntimeException;
        //  826    849    852    856    Ljava/lang/RuntimeException;
        //  836    859    862    866    Ljava/lang/RuntimeException;
        //  908    922    925    929    Ljava/lang/RuntimeException;
        //  939    953    956    960    Ljava/lang/RuntimeException;
        //  975    983    986    990    Ljava/lang/RuntimeException;
        //  980    997    1000   1004   Ljava/lang/RuntimeException;
        //  990    1007   1010   1014   Ljava/lang/RuntimeException;
        //  1082   1098   1101   1105   Ljava/lang/RuntimeException;
        //  1164   1356   1356   1360   Ljava/lang/RuntimeException;
        //  1510   1524   1527   1531   Ljava/lang/RuntimeException;
        //  1521   1556   1559   1563   Ljava/lang/RuntimeException;
        //  1531   1566   1569   1573   Ljava/lang/RuntimeException;
        //  1599   1612   1615   1619   Ljava/lang/RuntimeException;
        //  1664   1678   1681   1685   Ljava/lang/RuntimeException;
        //  1700   1708   1711   1715   Ljava/lang/RuntimeException;
        //  1705   1723   1726   1730   Ljava/lang/RuntimeException;
        //  1715   1733   1736   1740   Ljava/lang/RuntimeException;
        //  1730   1769   1772   1776   Ljava/lang/RuntimeException;
        //  1740   1781   1784   1788   Ljava/lang/RuntimeException;
        //  1830   1844   1847   1851   Ljava/lang/RuntimeException;
        //  1893   1907   1910   1914   Ljava/lang/RuntimeException;
        //  1959   1973   1976   1980   Ljava/lang/RuntimeException;
        //  2020   2034   2037   2041   Ljava/lang/RuntimeException;
        //  2067   2083   2086   2090   Ljava/lang/RuntimeException;
        //  2118   2132   2135   2139   Ljava/lang/RuntimeException;
        //  2166   2180   2183   2187   Ljava/lang/RuntimeException;
        //  2193   2227   2230   2234   Ljava/lang/RuntimeException;
        //  2204   2235   2238   2242   Ljava/lang/RuntimeException;
        //  2242   2274   2277   2281   Ljava/lang/RuntimeException;
        //  2245   2286   2289   2293   Ljava/lang/RuntimeException;
        //  2308   2316   2319   2323   Ljava/lang/RuntimeException;
        //  2313   2337   2340   2344   Ljava/lang/RuntimeException;
        //  2323   2347   2350   2354   Ljava/lang/RuntimeException;
        //  2375   2390   2393   2397   Ljava/lang/RuntimeException;
        //  2387   2404   2407   2411   Ljava/lang/RuntimeException;
        //  2435   2450   2453   2457   Ljava/lang/RuntimeException;
        //  2447   2470   2473   2477   Ljava/lang/RuntimeException;
        //  2478   2488   2491   2495   Ljava/lang/RuntimeException;
        //  2526   2561   2564   2568   Ljava/lang/RuntimeException;
        //  2545   2571   2574   2578   Ljava/lang/RuntimeException;
        //  2586   2606   2609   2613   Ljava/lang/RuntimeException;
        //  2603   2620   2623   2627   Ljava/lang/RuntimeException;
        //  2613   2635   2638   2642   Ljava/lang/RuntimeException;
        //  2664   2672   2675   2679   Ljava/lang/RuntimeException;
        //  2669   2692   2695   2699   Ljava/lang/RuntimeException;
        //  2679   2707   2710   2714   Ljava/lang/RuntimeException;
        //  2730   2747   2750   2754   Ljava/lang/RuntimeException;
        //  2759   2778   2781   2785   Ljava/lang/RuntimeException;
        //  2774   2798   2801   2805   Ljava/lang/RuntimeException;
        //  2862   2870   2873   2877   Ljava/lang/RuntimeException;
        //  2867   2906   2909   2913   Ljava/lang/RuntimeException;
        //  2877   2916   2919   2923   Ljava/lang/RuntimeException;
        //  2958   2966   2969   2973   Ljava/lang/RuntimeException;
        //  3206   3223   3226   3230   Ljava/lang/RuntimeException;
        //  3219   3236   3239   3243   Ljava/lang/RuntimeException;
        //  3243   3251   3254   3258   Ljava/lang/RuntimeException;
        //  3265   3281   3284   3288   Ljava/lang/RuntimeException;
        //  3290   3304   3307   3311   Ljava/lang/RuntimeException;
        //  3301   3317   3320   3324   Ljava/lang/RuntimeException;
        //  3311   3347   3350   3354   Ljava/lang/RuntimeException;
        //  3354   3380   3383   3387   Ljava/lang/RuntimeException;
        //  3363   3390   3393   3397   Ljava/lang/RuntimeException;
        //  3387   3403   3406   3410   Ljava/lang/RuntimeException;
        //  3410   3418   3421   3425   Ljava/lang/RuntimeException;
        //  3415   3437   3440   3444   Ljava/lang/RuntimeException;
        //  3425   3477   3480   3484   Ljava/lang/RuntimeException;
        //  3488   3606   3609   3613   Ljava/lang/RuntimeException;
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
    
    private boolean lambda$handle$0(final AttributeModifier attributeModifier) {
        return attributeModifier.getUniqueId().equals(this.Vulcan_o);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[7];
        int n = 0;
        String s;
        int n2 = (s = "\u001cd\u0017=.[O\u0001s\u0006\u001cd\u00001$\u0012\u0006Op\f2&\u0012\u0005Oy\u0004,}$Y\"W5vM\u001e\u000b9\u00015sJ\u000b[wT7m\u0017\u001e^'HmvJGY$\\cr\u0018\u001e\u000b").length();
        int n3 = 9;
        int n4 = -1;
    Label_0024:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 26));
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
                                    case 0 -> 117;
                                    case 1 -> 14;
                                    case 2 -> 127;
                                    case 3 -> 78;
                                    case 4 -> 90;
                                    case 5 -> 53;
                                    default -> 60;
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
                            n2 = (s = "Lc\u000f4(_\u0018\bLs\u0003;7M|Q").length();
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
                            break Label_0024;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 25)));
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
