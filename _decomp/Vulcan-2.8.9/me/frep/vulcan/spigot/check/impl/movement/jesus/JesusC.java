// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jesus;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jesus", type = 'C', complexType = "Y Motion", description = "Invalid Y-Change in water.")
public class JesusC extends AbstractCheck
{
    private static final String b;
    
    public JesusC(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_T:()[Ljava/lang/String;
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
        //    73: ifeq            954
        //    76: aload_0        
        //    77: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    80: iconst_0       
        //    81: anewarray       Ljava/lang/Object;
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //    94: dstore          14
        //    96: aload_0        
        //    97: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   100: iconst_0       
        //   101: anewarray       Ljava/lang/Object;
        //   104: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yF:([Ljava/lang/Object;)Z
        //   114: istore          16
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   134: ldc2_w          250.0
        //   137: dcmpl          
        //   138: aload           13
        //   140: lload_3        
        //   141: lconst_0       
        //   142: lcmp           
        //   143: ifle            374
        //   146: ifnonnull       372
        //   149: ifle            160
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: return         
        //   160: aload_0        
        //   161: bipush          27
        //   163: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   166: dup            
        //   167: iconst_0       
        //   168: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   171: aastore        
        //   172: dup            
        //   173: iconst_1       
        //   174: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   177: aastore        
        //   178: dup            
        //   179: iconst_2       
        //   180: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   183: aastore        
        //   184: dup            
        //   185: iconst_3       
        //   186: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAMPFIRE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   189: aastore        
        //   190: dup            
        //   191: iconst_4       
        //   192: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   195: aastore        
        //   196: dup            
        //   197: iconst_5       
        //   198: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   201: aastore        
        //   202: dup            
        //   203: bipush          6
        //   205: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   208: aastore        
        //   209: dup            
        //   210: bipush          7
        //   212: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   215: aastore        
        //   216: dup            
        //   217: bipush          8
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   222: aastore        
        //   223: dup            
        //   224: bipush          9
        //   226: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   229: aastore        
        //   230: dup            
        //   231: bipush          10
        //   233: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   236: aastore        
        //   237: dup            
        //   238: bipush          11
        //   240: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   243: aastore        
        //   244: dup            
        //   245: bipush          12
        //   247: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_JESUS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   250: aastore        
        //   251: dup            
        //   252: bipush          13
        //   254: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   257: aastore        
        //   258: dup            
        //   259: bipush          14
        //   261: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   264: aastore        
        //   265: dup            
        //   266: bipush          15
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   271: aastore        
        //   272: dup            
        //   273: bipush          16
        //   275: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_SUBMERGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   278: aastore        
        //   279: dup            
        //   280: bipush          17
        //   282: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   285: aastore        
        //   286: dup            
        //   287: bipush          18
        //   289: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   292: aastore        
        //   293: dup            
        //   294: bipush          19
        //   296: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_ON_OLD_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   299: aastore        
        //   300: dup            
        //   301: bipush          20
        //   303: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   306: aastore        
        //   307: dup            
        //   308: bipush          21
        //   310: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   313: aastore        
        //   314: dup            
        //   315: bipush          22
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_SOLID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   320: aastore        
        //   321: dup            
        //   322: bipush          23
        //   324: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   327: aastore        
        //   328: dup            
        //   329: bipush          24
        //   331: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   334: aastore        
        //   335: dup            
        //   336: bipush          25
        //   338: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   341: aastore        
        //   342: dup            
        //   343: bipush          26
        //   345: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   348: aastore        
        //   349: lload           9
        //   351: iconst_2       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x2         
        //   356: dup_x2         
        //   357: pop            
        //   358: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   361: iconst_1       
        //   362: swap           
        //   363: aastore        
        //   364: dup_x1         
        //   365: swap           
        //   366: iconst_0       
        //   367: swap           
        //   368: aastore        
        //   369: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_H:([Ljava/lang/Object;)Z
        //   372: aload           13
        //   374: ifnonnull       708
        //   377: ifne            707
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: aload_0        
        //   388: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   398: iconst_0       
        //   399: anewarray       Ljava/lang/Object;
        //   402: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   405: aload           13
        //   407: ifnonnull       708
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: ifne            707
        //   420: goto            427
        //   423: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   426: athrow         
        //   427: aload_0        
        //   428: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   431: iconst_0       
        //   432: anewarray       Ljava/lang/Object;
        //   435: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   438: iconst_0       
        //   439: anewarray       Ljava/lang/Object;
        //   442: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //   445: aload           13
        //   447: ifnonnull       708
        //   450: goto            457
        //   453: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: ifne            707
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: aload_0        
        //   468: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   471: iconst_0       
        //   472: anewarray       Ljava/lang/Object;
        //   475: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   478: iconst_0       
        //   479: anewarray       Ljava/lang/Object;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   485: aload           13
        //   487: ifnonnull       708
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: ifne            707
        //   500: goto            507
        //   503: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   506: athrow         
        //   507: aload_0        
        //   508: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   518: iconst_0       
        //   519: anewarray       Ljava/lang/Object;
        //   522: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   525: aload           13
        //   527: ifnonnull       708
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: ifne            707
        //   540: goto            547
        //   543: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   546: athrow         
        //   547: aload_0        
        //   548: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   551: iconst_0       
        //   552: anewarray       Ljava/lang/Object;
        //   555: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   558: iconst_0       
        //   559: anewarray       Ljava/lang/Object;
        //   562: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   565: aload           13
        //   567: ifnonnull       708
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   576: athrow         
        //   577: ifne            707
        //   580: goto            587
        //   583: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   586: athrow         
        //   587: aload_0        
        //   588: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   591: iconst_0       
        //   592: anewarray       Ljava/lang/Object;
        //   595: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   605: aload           13
        //   607: ifnonnull       708
        //   610: goto            617
        //   613: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   616: athrow         
        //   617: ifne            707
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: aload_0        
        //   628: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   631: iconst_0       
        //   632: anewarray       Ljava/lang/Object;
        //   635: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   638: iconst_0       
        //   639: anewarray       Ljava/lang/Object;
        //   642: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   645: aload           13
        //   647: ifnonnull       708
        //   650: goto            657
        //   653: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   656: athrow         
        //   657: ifne            707
        //   660: goto            667
        //   663: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   666: athrow         
        //   667: aload_0        
        //   668: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   671: iconst_0       
        //   672: anewarray       Ljava/lang/Object;
        //   675: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   678: iconst_0       
        //   679: anewarray       Ljava/lang/Object;
        //   682: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:([Ljava/lang/Object;)Z
        //   685: aload           13
        //   687: ifnonnull       708
        //   690: goto            697
        //   693: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   696: athrow         
        //   697: ifeq            711
        //   700: goto            707
        //   703: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   706: athrow         
        //   707: iconst_1       
        //   708: goto            712
        //   711: iconst_0       
        //   712: istore          17
        //   714: iload           16
        //   716: aload           13
        //   718: lload_3        
        //   719: lconst_0       
        //   720: lcmp           
        //   721: iflt            741
        //   724: ifnonnull       739
        //   727: ifeq            939
        //   730: goto            737
        //   733: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   736: athrow         
        //   737: iload           17
        //   739: aload           13
        //   741: lload_3        
        //   742: lconst_0       
        //   743: lcmp           
        //   744: iflt            784
        //   747: ifnonnull       776
        //   750: ifne            939
        //   753: goto            760
        //   756: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   759: athrow         
        //   760: dload           14
        //   762: invokestatic    java/lang/Math.abs:(D)D
        //   765: ldc2_w          0.001
        //   768: dcmpg          
        //   769: goto            776
        //   772: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   775: athrow         
        //   776: lload_3        
        //   777: lconst_0       
        //   778: lcmp           
        //   779: iflt            846
        //   782: aload           13
        //   784: ifnonnull       846
        //   787: ifge            939
        //   790: goto            797
        //   793: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   796: athrow         
        //   797: aload_0        
        //   798: lload_3        
        //   799: lconst_0       
        //   800: lcmp           
        //   801: iflt            902
        //   804: aload           13
        //   806: ifnonnull       902
        //   809: goto            816
        //   812: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   815: athrow         
        //   816: lload           11
        //   818: iconst_1       
        //   819: anewarray       Ljava/lang/Object;
        //   822: dup_x2         
        //   823: dup_x2         
        //   824: pop            
        //   825: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   828: iconst_0       
        //   829: swap           
        //   830: aastore        
        //   831: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_p:([Ljava/lang/Object;)D
        //   834: aload_0        
        //   835: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_A:D
        //   838: dcmpl          
        //   839: goto            846
        //   842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   845: athrow         
        //   846: ifle            954
        //   849: aload_0        
        //   850: new             Ljava/lang/StringBuilder;
        //   853: dup            
        //   854: invokespecial   java/lang/StringBuilder.<init>:()V
        //   857: getstatic       me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.b:Ljava/lang/String;
        //   860: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   863: dload           14
        //   865: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   868: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   871: lload           5
        //   873: iconst_2       
        //   874: anewarray       Ljava/lang/Object;
        //   877: dup_x2         
        //   878: dup_x2         
        //   879: pop            
        //   880: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   883: iconst_1       
        //   884: swap           
        //   885: aastore        
        //   886: dup_x1         
        //   887: swap           
        //   888: iconst_0       
        //   889: swap           
        //   890: aastore        
        //   891: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_s:([Ljava/lang/Object;)V
        //   894: aload_0        
        //   895: goto            902
        //   898: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   901: athrow         
        //   902: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   905: iconst_0       
        //   906: anewarray       Ljava/lang/Object;
        //   909: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   912: iconst_1       
        //   913: iconst_1       
        //   914: anewarray       Ljava/lang/Object;
        //   917: dup_x1         
        //   918: swap           
        //   919: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   922: iconst_0       
        //   923: swap           
        //   924: aastore        
        //   925: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //   928: lload_3        
        //   929: lconst_0       
        //   930: lcmp           
        //   931: ifle            947
        //   934: aload           13
        //   936: ifnull          954
        //   939: aload_0        
        //   940: iconst_0       
        //   941: anewarray       Ljava/lang/Object;
        //   944: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.Vulcan_f:([Ljava/lang/Object;)V
        //   947: goto            954
        //   950: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   953: athrow         
        //   954: return         
        //    StackMapTable: 00 3F FF 00 9B 00 0B 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 00 01 07 00 18 03 00 F7 00 D3 01 FF 00 01 00 0B 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 00 02 01 07 00 54 48 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 14 00 0C 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 00 02 01 07 00 54 4E 07 00 18 03 4B 07 00 18 43 01 FF 00 07 00 0C 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 00 02 01 07 00 54 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 73 07 00 18 43 07 00 02 24 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  116    152    155    159    Ljava/lang/RuntimeException;
        //  372    380    383    387    Ljava/lang/RuntimeException;
        //  377    410    413    417    Ljava/lang/RuntimeException;
        //  387    420    423    427    Ljava/lang/RuntimeException;
        //  417    450    453    457    Ljava/lang/RuntimeException;
        //  427    460    463    467    Ljava/lang/RuntimeException;
        //  457    490    493    497    Ljava/lang/RuntimeException;
        //  467    500    503    507    Ljava/lang/RuntimeException;
        //  497    530    533    537    Ljava/lang/RuntimeException;
        //  507    540    543    547    Ljava/lang/RuntimeException;
        //  537    570    573    577    Ljava/lang/RuntimeException;
        //  547    580    583    587    Ljava/lang/RuntimeException;
        //  577    610    613    617    Ljava/lang/RuntimeException;
        //  587    620    623    627    Ljava/lang/RuntimeException;
        //  617    650    653    657    Ljava/lang/RuntimeException;
        //  627    660    663    667    Ljava/lang/RuntimeException;
        //  657    690    693    697    Ljava/lang/RuntimeException;
        //  667    700    703    707    Ljava/lang/RuntimeException;
        //  714    730    733    737    Ljava/lang/RuntimeException;
        //  739    753    756    760    Ljava/lang/RuntimeException;
        //  750    769    772    776    Ljava/lang/RuntimeException;
        //  776    790    793    797    Ljava/lang/RuntimeException;
        //  787    809    812    816    Ljava/lang/RuntimeException;
        //  797    839    842    846    Ljava/lang/RuntimeException;
        //  846    895    898    902    Ljava/lang/RuntimeException;
        //  902    947    950    954    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0387:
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 43);
        final char[] charArray = "IODY:p\u0004".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0125: {
                if (length > 1) {
                    break Label_0125;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 6;
                        case 1 -> 1;
                        case 2 -> 3;
                        case 3 -> 6;
                        case 4 -> 112;
                        case 5 -> 2;
                        default -> 18;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
