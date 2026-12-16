// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jesus;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jesus", type = 'E', complexType = "Speed", description = "Moving too quickly on water.")
public class JesusE extends AbstractCheck
{
    private static String[] Vulcan_T;
    private static final String b;
    
    public JesusE(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          487416504364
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
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_T:()[Ljava/lang/String;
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
        //    82: ifeq            1152
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   103: dstore          16
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   116: iconst_0       
        //   117: anewarray       Ljava/lang/Object;
        //   120: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yF:([Ljava/lang/Object;)Z
        //   123: istore          18
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   143: ldc2_w          250.0
        //   146: dcmpl          
        //   147: aload           15
        //   149: lload_2        
        //   150: lconst_0       
        //   151: lcmp           
        //   152: iflt            195
        //   155: ifnonnull       193
        //   158: ifgt            214
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yC:([Ljava/lang/Object;)Z
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload           15
        //   195: lload_2        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: iflt            443
        //   201: ifnonnull       441
        //   204: ifeq            215
        //   207: goto            214
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: return         
        //   215: aload_0        
        //   216: bipush          29
        //   218: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   221: dup            
        //   222: iconst_0       
        //   223: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   226: aastore        
        //   227: dup            
        //   228: iconst_1       
        //   229: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   232: aastore        
        //   233: dup            
        //   234: iconst_2       
        //   235: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   238: aastore        
        //   239: dup            
        //   240: iconst_3       
        //   241: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAMPFIRE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   244: aastore        
        //   245: dup            
        //   246: iconst_4       
        //   247: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   250: aastore        
        //   251: dup            
        //   252: iconst_5       
        //   253: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   256: aastore        
        //   257: dup            
        //   258: bipush          6
        //   260: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   263: aastore        
        //   264: dup            
        //   265: bipush          7
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   270: aastore        
        //   271: dup            
        //   272: bipush          8
        //   274: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   277: aastore        
        //   278: dup            
        //   279: bipush          9
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   284: aastore        
        //   285: dup            
        //   286: bipush          10
        //   288: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   291: aastore        
        //   292: dup            
        //   293: bipush          11
        //   295: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_JESUS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   298: aastore        
        //   299: dup            
        //   300: bipush          12
        //   302: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   305: aastore        
        //   306: dup            
        //   307: bipush          13
        //   309: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   312: aastore        
        //   313: dup            
        //   314: bipush          14
        //   316: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   319: aastore        
        //   320: dup            
        //   321: bipush          15
        //   323: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_SUBMERGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   326: aastore        
        //   327: dup            
        //   328: bipush          16
        //   330: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   333: aastore        
        //   334: dup            
        //   335: bipush          17
        //   337: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   340: aastore        
        //   341: dup            
        //   342: bipush          18
        //   344: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   347: aastore        
        //   348: dup            
        //   349: bipush          19
        //   351: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   354: aastore        
        //   355: dup            
        //   356: bipush          20
        //   358: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_ON_OLD_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   361: aastore        
        //   362: dup            
        //   363: bipush          21
        //   365: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   368: aastore        
        //   369: dup            
        //   370: bipush          22
        //   372: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   375: aastore        
        //   376: dup            
        //   377: bipush          23
        //   379: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_SOLID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   382: aastore        
        //   383: dup            
        //   384: bipush          24
        //   386: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   389: aastore        
        //   390: dup            
        //   391: bipush          25
        //   393: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   396: aastore        
        //   397: dup            
        //   398: bipush          26
        //   400: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   403: aastore        
        //   404: dup            
        //   405: bipush          27
        //   407: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   410: aastore        
        //   411: dup            
        //   412: bipush          28
        //   414: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   417: aastore        
        //   418: lload           11
        //   420: iconst_2       
        //   421: anewarray       Ljava/lang/Object;
        //   424: dup_x2         
        //   425: dup_x2         
        //   426: pop            
        //   427: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   430: iconst_1       
        //   431: swap           
        //   432: aastore        
        //   433: dup_x1         
        //   434: swap           
        //   435: iconst_0       
        //   436: swap           
        //   437: aastore        
        //   438: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_H:([Ljava/lang/Object;)Z
        //   441: aload           15
        //   443: ifnonnull       737
        //   446: ifne            736
        //   449: goto            456
        //   452: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   455: athrow         
        //   456: aload_0        
        //   457: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   460: iconst_0       
        //   461: anewarray       Ljava/lang/Object;
        //   464: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   467: iconst_0       
        //   468: anewarray       Ljava/lang/Object;
        //   471: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   474: aload           15
        //   476: ifnonnull       737
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: ifne            736
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: aload_0        
        //   497: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   500: iconst_0       
        //   501: anewarray       Ljava/lang/Object;
        //   504: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   507: iconst_0       
        //   508: anewarray       Ljava/lang/Object;
        //   511: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //   514: aload           15
        //   516: ifnonnull       737
        //   519: goto            526
        //   522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   525: athrow         
        //   526: ifne            736
        //   529: goto            536
        //   532: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   535: athrow         
        //   536: aload_0        
        //   537: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   540: iconst_0       
        //   541: anewarray       Ljava/lang/Object;
        //   544: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   547: iconst_0       
        //   548: anewarray       Ljava/lang/Object;
        //   551: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   554: aload           15
        //   556: ifnonnull       737
        //   559: goto            566
        //   562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   565: athrow         
        //   566: ifne            736
        //   569: goto            576
        //   572: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   575: athrow         
        //   576: aload_0        
        //   577: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   580: iconst_0       
        //   581: anewarray       Ljava/lang/Object;
        //   584: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   587: iconst_0       
        //   588: anewarray       Ljava/lang/Object;
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   594: aload           15
        //   596: ifnonnull       737
        //   599: goto            606
        //   602: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   605: athrow         
        //   606: ifne            736
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: aload_0        
        //   617: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   620: iconst_0       
        //   621: anewarray       Ljava/lang/Object;
        //   624: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   627: iconst_0       
        //   628: anewarray       Ljava/lang/Object;
        //   631: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   634: aload           15
        //   636: ifnonnull       737
        //   639: goto            646
        //   642: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   645: athrow         
        //   646: ifne            736
        //   649: goto            656
        //   652: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   655: athrow         
        //   656: aload_0        
        //   657: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   660: iconst_0       
        //   661: anewarray       Ljava/lang/Object;
        //   664: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   667: iconst_0       
        //   668: anewarray       Ljava/lang/Object;
        //   671: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   674: aload           15
        //   676: ifnonnull       737
        //   679: goto            686
        //   682: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   685: athrow         
        //   686: ifne            736
        //   689: goto            696
        //   692: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   695: athrow         
        //   696: aload_0        
        //   697: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   700: iconst_0       
        //   701: anewarray       Ljava/lang/Object;
        //   704: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   707: iconst_0       
        //   708: anewarray       Ljava/lang/Object;
        //   711: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   714: aload           15
        //   716: ifnonnull       737
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: ifeq            740
        //   729: goto            736
        //   732: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   735: athrow         
        //   736: iconst_1       
        //   737: goto            741
        //   740: iconst_0       
        //   741: istore          19
        //   743: aload_0        
        //   744: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   747: lload           5
        //   749: dup2_x1        
        //   750: pop2           
        //   751: ldc             0.166
        //   753: iconst_3       
        //   754: anewarray       Ljava/lang/Object;
        //   757: dup_x1         
        //   758: swap           
        //   759: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   762: iconst_2       
        //   763: swap           
        //   764: aastore        
        //   765: dup_x1         
        //   766: swap           
        //   767: iconst_1       
        //   768: swap           
        //   769: aastore        
        //   770: dup_x2         
        //   771: dup_x2         
        //   772: pop            
        //   773: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   776: iconst_0       
        //   777: swap           
        //   778: aastore        
        //   779: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   782: f2d            
        //   783: dstore          20
        //   785: aload_0        
        //   786: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   789: iconst_0       
        //   790: anewarray       Ljava/lang/Object;
        //   793: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   796: iconst_0       
        //   797: anewarray       Ljava/lang/Object;
        //   800: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:([Ljava/lang/Object;)I
        //   803: istore          22
        //   805: iload           22
        //   807: aload           15
        //   809: lload_2        
        //   810: lconst_0       
        //   811: lcmp           
        //   812: iflt            847
        //   815: ifnonnull       845
        //   818: bipush          10
        //   820: if_icmpge       838
        //   823: goto            830
        //   826: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   829: athrow         
        //   830: dload           20
        //   832: ldc2_w          0.05
        //   835: dadd           
        //   836: dstore          20
        //   838: iconst_0       
        //   839: anewarray       Ljava/lang/Object;
        //   842: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   845: aload           15
        //   847: ifnonnull       918
        //   850: ifeq            916
        //   853: goto            860
        //   856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   859: athrow         
        //   860: aload_0        
        //   861: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   864: iconst_0       
        //   865: anewarray       Ljava/lang/Object;
        //   868: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   871: iconst_0       
        //   872: anewarray       Ljava/lang/Object;
        //   875: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)I
        //   878: aload           15
        //   880: lload_2        
        //   881: lconst_0       
        //   882: lcmp           
        //   883: ifle            920
        //   886: ifnonnull       918
        //   889: goto            896
        //   892: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   895: athrow         
        //   896: bipush          20
        //   898: if_icmpge       916
        //   901: goto            908
        //   904: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   907: athrow         
        //   908: dload           20
        //   910: ldc2_w          0.2
        //   913: dadd           
        //   914: dstore          20
        //   916: iload           18
        //   918: aload           15
        //   920: lload_2        
        //   921: lconst_0       
        //   922: lcmp           
        //   923: iflt            943
        //   926: ifnonnull       941
        //   929: ifeq            1137
        //   932: goto            939
        //   935: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   938: athrow         
        //   939: iload           19
        //   941: aload           15
        //   943: lload_2        
        //   944: lconst_0       
        //   945: lcmp           
        //   946: ifle            982
        //   949: ifnonnull       974
        //   952: ifne            1137
        //   955: goto            962
        //   958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   961: athrow         
        //   962: dload           16
        //   964: dload           20
        //   966: dcmpl          
        //   967: goto            974
        //   970: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   973: athrow         
        //   974: lload_2        
        //   975: lconst_0       
        //   976: lcmp           
        //   977: ifle            1044
        //   980: aload           15
        //   982: ifnonnull       1044
        //   985: ifle            1152
        //   988: goto            995
        //   991: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   994: athrow         
        //   995: aload_0        
        //   996: lload_2        
        //   997: lconst_0       
        //   998: lcmp           
        //   999: ifle            1100
        //  1002: aload           15
        //  1004: ifnonnull       1100
        //  1007: goto            1014
        //  1010: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1013: athrow         
        //  1014: lload           13
        //  1016: iconst_1       
        //  1017: anewarray       Ljava/lang/Object;
        //  1020: dup_x2         
        //  1021: dup_x2         
        //  1022: pop            
        //  1023: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1026: iconst_0       
        //  1027: swap           
        //  1028: aastore        
        //  1029: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_p:([Ljava/lang/Object;)D
        //  1032: aload_0        
        //  1033: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_A:D
        //  1036: dcmpl          
        //  1037: goto            1044
        //  1040: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1043: athrow         
        //  1044: ifle            1152
        //  1047: aload_0        
        //  1048: new             Ljava/lang/StringBuilder;
        //  1051: dup            
        //  1052: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1055: getstatic       me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.b:Ljava/lang/String;
        //  1058: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1061: dload           16
        //  1063: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1066: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1069: lload           7
        //  1071: iconst_2       
        //  1072: anewarray       Ljava/lang/Object;
        //  1075: dup_x2         
        //  1076: dup_x2         
        //  1077: pop            
        //  1078: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1081: iconst_1       
        //  1082: swap           
        //  1083: aastore        
        //  1084: dup_x1         
        //  1085: swap           
        //  1086: iconst_0       
        //  1087: swap           
        //  1088: aastore        
        //  1089: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_s:([Ljava/lang/Object;)V
        //  1092: aload_0        
        //  1093: goto            1100
        //  1096: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1099: athrow         
        //  1100: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1103: iconst_0       
        //  1104: anewarray       Ljava/lang/Object;
        //  1107: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1110: iconst_1       
        //  1111: iconst_1       
        //  1112: anewarray       Ljava/lang/Object;
        //  1115: dup_x1         
        //  1116: swap           
        //  1117: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1120: iconst_0       
        //  1121: swap           
        //  1122: aastore        
        //  1123: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //  1126: lload_2        
        //  1127: lconst_0       
        //  1128: lcmp           
        //  1129: ifle            1145
        //  1132: aload           15
        //  1134: ifnull          1152
        //  1137: aload_0        
        //  1138: iconst_0       
        //  1139: anewarray       Ljava/lang/Object;
        //  1142: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_f:([Ljava/lang/Object;)V
        //  1145: goto            1152
        //  1148: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1151: athrow         
        //  1152: return         
        //    StackMapTable: 00 4E FF 00 A4 00 0C 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 00 01 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 0C 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 00 02 01 07 00 54 4E 07 00 1A 03 00 F7 00 E1 01 FF 00 01 00 0C 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 00 02 01 07 00 54 48 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 40 01 02 40 01 FF 00 54 00 0F 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 01 03 01 00 01 07 00 1A 03 07 46 01 FF 00 01 00 0F 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 01 03 01 00 02 01 07 00 54 48 07 00 1A 03 5F 07 00 1A 43 01 47 07 00 1A 03 07 41 01 FF 00 01 00 0F 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 01 03 01 00 02 01 07 00 54 4E 07 00 1A 03 41 01 FF 00 01 00 0F 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 01 03 01 00 02 01 07 00 54 4E 07 00 1A 03 47 07 00 1A 43 01 FF 00 07 00 0F 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 03 01 01 03 01 00 02 01 07 00 54 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 73 07 00 1A 43 07 00 02 24 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 53 04 07 00 22 04 04 04 04 04 07 00 54 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  125    161    164    168    Ljava/lang/RuntimeException;
        //  158    186    189    193    Ljava/lang/RuntimeException;
        //  193    207    210    214    Ljava/lang/RuntimeException;
        //  441    449    452    456    Ljava/lang/RuntimeException;
        //  446    479    482    486    Ljava/lang/RuntimeException;
        //  456    489    492    496    Ljava/lang/RuntimeException;
        //  486    519    522    526    Ljava/lang/RuntimeException;
        //  496    529    532    536    Ljava/lang/RuntimeException;
        //  526    559    562    566    Ljava/lang/RuntimeException;
        //  536    569    572    576    Ljava/lang/RuntimeException;
        //  566    599    602    606    Ljava/lang/RuntimeException;
        //  576    609    612    616    Ljava/lang/RuntimeException;
        //  606    639    642    646    Ljava/lang/RuntimeException;
        //  616    649    652    656    Ljava/lang/RuntimeException;
        //  646    679    682    686    Ljava/lang/RuntimeException;
        //  656    689    692    696    Ljava/lang/RuntimeException;
        //  686    719    722    726    Ljava/lang/RuntimeException;
        //  696    729    732    736    Ljava/lang/RuntimeException;
        //  805    823    826    830    Ljava/lang/RuntimeException;
        //  845    853    856    860    Ljava/lang/RuntimeException;
        //  850    889    892    896    Ljava/lang/RuntimeException;
        //  860    901    904    908    Ljava/lang/RuntimeException;
        //  918    932    935    939    Ljava/lang/RuntimeException;
        //  941    955    958    962    Ljava/lang/RuntimeException;
        //  952    967    970    974    Ljava/lang/RuntimeException;
        //  974    988    991    995    Ljava/lang/RuntimeException;
        //  985    1007   1010   1014   Ljava/lang/RuntimeException;
        //  995    1037   1040   1044   Ljava/lang/RuntimeException;
        //  1044   1093   1096   1100   Ljava/lang/RuntimeException;
        //  1100   1145   1148   1152   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0456:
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
    
    public static void Vulcan_g(final String[] vulcan_T) {
        JesusE.Vulcan_T = vulcan_T;
    }
    
    public static String[] Vulcan_T() {
        return JesusE.Vulcan_T;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_T() != null) {
            Vulcan_g(new String[1]);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 118);
        final char[] charArray = "1_G`\u0014)'h".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0143: {
                if (length > 1) {
                    break Label_0143;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 35;
                        case 1 -> 76;
                        case 2 -> 93;
                        case 3 -> 98;
                        case 4 -> 3;
                        case 5 -> 7;
                        default -> 11;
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
