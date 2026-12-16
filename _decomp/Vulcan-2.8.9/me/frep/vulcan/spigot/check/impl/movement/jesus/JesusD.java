// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jesus;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jesus", type = 'D', complexType = "Jump", description = "Jumping on/in water.")
public class JesusD extends AbstractCheck
{
    private static final String b;
    
    public JesusD(final Vulcan_eR vulcan_eR) {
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
        //    73: ifeq            1145
        //    76: aload_0        
        //    77: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    80: iconst_0       
        //    81: anewarray       Ljava/lang/Object;
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //    94: dstore          14
        //    96: aload_0        
        //    97: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   100: iconst_0       
        //   101: anewarray       Ljava/lang/Object;
        //   104: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yF:([Ljava/lang/Object;)Z
        //   114: istore          16
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   134: ldc2_w          250.0
        //   137: dcmpl          
        //   138: lload_3        
        //   139: lconst_0       
        //   140: lcmp           
        //   141: iflt            167
        //   144: aload           13
        //   146: ifnonnull       167
        //   149: ifle            160
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: return         
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   167: ifeq            277
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   174: iconst_0       
        //   175: anewarray       Ljava/lang/Object;
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   188: lload_3        
        //   189: lconst_0       
        //   190: lcmp           
        //   191: iflt            241
        //   194: aload           13
        //   196: ifnonnull       241
        //   199: goto            206
        //   202: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   205: athrow         
        //   206: ifnull          263
        //   209: goto            216
        //   212: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: aload_0        
        //   217: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   244: aload           13
        //   246: ifnonnull       260
        //   249: ifeq            263
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: iconst_1       
        //   260: goto            264
        //   263: iconst_0       
        //   264: istore          17
        //   266: lload_3        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            373
        //   272: aload           13
        //   274: ifnull          373
        //   277: aload_0        
        //   278: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   281: iconst_0       
        //   282: anewarray       Ljava/lang/Object;
        //   285: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   288: iconst_0       
        //   289: anewarray       Ljava/lang/Object;
        //   292: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   295: lload_3        
        //   296: lconst_0       
        //   297: lcmp           
        //   298: iflt            348
        //   301: aload           13
        //   303: ifnonnull       348
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: ifnull          370
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: aload_0        
        //   324: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   327: iconst_0       
        //   328: anewarray       Ljava/lang/Object;
        //   331: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   334: iconst_0       
        //   335: anewarray       Ljava/lang/Object;
        //   338: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   351: aload           13
        //   353: ifnonnull       367
        //   356: ifeq            370
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: iconst_1       
        //   367: goto            371
        //   370: iconst_0       
        //   371: istore          17
        //   373: aload_0        
        //   374: bipush          27
        //   376: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   379: dup            
        //   380: iconst_0       
        //   381: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   384: aastore        
        //   385: dup            
        //   386: iconst_1       
        //   387: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   390: aastore        
        //   391: dup            
        //   392: iconst_2       
        //   393: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   396: aastore        
        //   397: dup            
        //   398: iconst_3       
        //   399: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAMPFIRE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   402: aastore        
        //   403: dup            
        //   404: iconst_4       
        //   405: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   408: aastore        
        //   409: dup            
        //   410: iconst_5       
        //   411: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   414: aastore        
        //   415: dup            
        //   416: bipush          6
        //   418: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   421: aastore        
        //   422: dup            
        //   423: bipush          7
        //   425: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   428: aastore        
        //   429: dup            
        //   430: bipush          8
        //   432: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   435: aastore        
        //   436: dup            
        //   437: bipush          9
        //   439: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   442: aastore        
        //   443: dup            
        //   444: bipush          10
        //   446: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   449: aastore        
        //   450: dup            
        //   451: bipush          11
        //   453: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   456: aastore        
        //   457: dup            
        //   458: bipush          12
        //   460: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_JESUS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   463: aastore        
        //   464: dup            
        //   465: bipush          13
        //   467: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   470: aastore        
        //   471: dup            
        //   472: bipush          14
        //   474: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   477: aastore        
        //   478: dup            
        //   479: bipush          15
        //   481: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   484: aastore        
        //   485: dup            
        //   486: bipush          16
        //   488: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_SUBMERGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   491: aastore        
        //   492: dup            
        //   493: bipush          17
        //   495: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   498: aastore        
        //   499: dup            
        //   500: bipush          18
        //   502: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   505: aastore        
        //   506: dup            
        //   507: bipush          19
        //   509: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_ON_OLD_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   512: aastore        
        //   513: dup            
        //   514: bipush          20
        //   516: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   519: aastore        
        //   520: dup            
        //   521: bipush          21
        //   523: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_SOLID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   526: aastore        
        //   527: dup            
        //   528: bipush          22
        //   530: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   533: aastore        
        //   534: dup            
        //   535: bipush          23
        //   537: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   540: aastore        
        //   541: dup            
        //   542: bipush          24
        //   544: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   547: aastore        
        //   548: dup            
        //   549: bipush          25
        //   551: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   554: aastore        
        //   555: dup            
        //   556: bipush          26
        //   558: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   561: aastore        
        //   562: lload           9
        //   564: iconst_2       
        //   565: anewarray       Ljava/lang/Object;
        //   568: dup_x2         
        //   569: dup_x2         
        //   570: pop            
        //   571: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   574: iconst_1       
        //   575: swap           
        //   576: aastore        
        //   577: dup_x1         
        //   578: swap           
        //   579: iconst_0       
        //   580: swap           
        //   581: aastore        
        //   582: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_H:([Ljava/lang/Object;)Z
        //   585: aload           13
        //   587: ifnonnull       881
        //   590: ifne            880
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: aload_0        
        //   601: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   604: iconst_0       
        //   605: anewarray       Ljava/lang/Object;
        //   608: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   611: iconst_0       
        //   612: anewarray       Ljava/lang/Object;
        //   615: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   618: aload           13
        //   620: ifnonnull       881
        //   623: goto            630
        //   626: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: ifne            880
        //   633: goto            640
        //   636: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   639: athrow         
        //   640: aload_0        
        //   641: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   644: iconst_0       
        //   645: anewarray       Ljava/lang/Object;
        //   648: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   651: iconst_0       
        //   652: anewarray       Ljava/lang/Object;
        //   655: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //   658: aload           13
        //   660: ifnonnull       881
        //   663: goto            670
        //   666: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   669: athrow         
        //   670: ifne            880
        //   673: goto            680
        //   676: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   679: athrow         
        //   680: aload_0        
        //   681: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   684: iconst_0       
        //   685: anewarray       Ljava/lang/Object;
        //   688: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   691: iconst_0       
        //   692: anewarray       Ljava/lang/Object;
        //   695: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   698: aload           13
        //   700: ifnonnull       881
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: ifne            880
        //   713: goto            720
        //   716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   719: athrow         
        //   720: aload_0        
        //   721: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   724: iconst_0       
        //   725: anewarray       Ljava/lang/Object;
        //   728: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   731: iconst_0       
        //   732: anewarray       Ljava/lang/Object;
        //   735: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   738: aload           13
        //   740: ifnonnull       881
        //   743: goto            750
        //   746: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   749: athrow         
        //   750: ifne            880
        //   753: goto            760
        //   756: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   759: athrow         
        //   760: aload_0        
        //   761: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   764: iconst_0       
        //   765: anewarray       Ljava/lang/Object;
        //   768: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   771: iconst_0       
        //   772: anewarray       Ljava/lang/Object;
        //   775: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   778: aload           13
        //   780: ifnonnull       881
        //   783: goto            790
        //   786: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   789: athrow         
        //   790: ifne            880
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: aload_0        
        //   801: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   804: iconst_0       
        //   805: anewarray       Ljava/lang/Object;
        //   808: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   811: iconst_0       
        //   812: anewarray       Ljava/lang/Object;
        //   815: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   818: aload           13
        //   820: ifnonnull       881
        //   823: goto            830
        //   826: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   829: athrow         
        //   830: ifne            880
        //   833: goto            840
        //   836: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   839: athrow         
        //   840: aload_0        
        //   841: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   844: iconst_0       
        //   845: anewarray       Ljava/lang/Object;
        //   848: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   851: iconst_0       
        //   852: anewarray       Ljava/lang/Object;
        //   855: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   858: aload           13
        //   860: ifnonnull       881
        //   863: goto            870
        //   866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   869: athrow         
        //   870: ifeq            884
        //   873: goto            880
        //   876: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   879: athrow         
        //   880: iconst_1       
        //   881: goto            885
        //   884: iconst_0       
        //   885: istore          18
        //   887: iload           16
        //   889: aload           13
        //   891: lload_3        
        //   892: lconst_0       
        //   893: lcmp           
        //   894: ifle            914
        //   897: ifnonnull       912
        //   900: ifeq            1130
        //   903: goto            910
        //   906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: iload           17
        //   912: aload           13
        //   914: lload_3        
        //   915: lconst_0       
        //   916: lcmp           
        //   917: iflt            937
        //   920: ifnonnull       935
        //   923: ifeq            1130
        //   926: goto            933
        //   929: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   932: athrow         
        //   933: iload           18
        //   935: aload           13
        //   937: lload_3        
        //   938: lconst_0       
        //   939: lcmp           
        //   940: ifle            975
        //   943: ifnonnull       967
        //   946: ifne            1130
        //   949: goto            956
        //   952: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   955: athrow         
        //   956: dload           14
        //   958: dconst_0       
        //   959: dcmpl          
        //   960: goto            967
        //   963: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   966: athrow         
        //   967: lload_3        
        //   968: lconst_0       
        //   969: lcmp           
        //   970: ifle            1037
        //   973: aload           13
        //   975: ifnonnull       1037
        //   978: ifle            1145
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: aload_0        
        //   989: lload_3        
        //   990: lconst_0       
        //   991: lcmp           
        //   992: iflt            1093
        //   995: aload           13
        //   997: ifnonnull       1093
        //  1000: goto            1007
        //  1003: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1006: athrow         
        //  1007: lload           11
        //  1009: iconst_1       
        //  1010: anewarray       Ljava/lang/Object;
        //  1013: dup_x2         
        //  1014: dup_x2         
        //  1015: pop            
        //  1016: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1019: iconst_0       
        //  1020: swap           
        //  1021: aastore        
        //  1022: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_p:([Ljava/lang/Object;)D
        //  1025: aload_0        
        //  1026: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_A:D
        //  1029: dcmpl          
        //  1030: goto            1037
        //  1033: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1036: athrow         
        //  1037: ifle            1145
        //  1040: aload_0        
        //  1041: new             Ljava/lang/StringBuilder;
        //  1044: dup            
        //  1045: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1048: getstatic       me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.b:Ljava/lang/String;
        //  1051: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1054: dload           14
        //  1056: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1059: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1062: lload           5
        //  1064: iconst_2       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x2         
        //  1069: dup_x2         
        //  1070: pop            
        //  1071: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1074: iconst_1       
        //  1075: swap           
        //  1076: aastore        
        //  1077: dup_x1         
        //  1078: swap           
        //  1079: iconst_0       
        //  1080: swap           
        //  1081: aastore        
        //  1082: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_s:([Ljava/lang/Object;)V
        //  1085: aload_0        
        //  1086: goto            1093
        //  1089: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1092: athrow         
        //  1093: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1096: iconst_0       
        //  1097: anewarray       Ljava/lang/Object;
        //  1100: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1103: iconst_1       
        //  1104: iconst_1       
        //  1105: anewarray       Ljava/lang/Object;
        //  1108: dup_x1         
        //  1109: swap           
        //  1110: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1113: iconst_0       
        //  1114: swap           
        //  1115: aastore        
        //  1116: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //  1119: lload_3        
        //  1120: lconst_0       
        //  1121: lcmp           
        //  1122: ifle            1138
        //  1125: aload           13
        //  1127: ifnull          1145
        //  1130: aload_0        
        //  1131: iconst_0       
        //  1132: anewarray       Ljava/lang/Object;
        //  1135: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.Vulcan_f:([Ljava/lang/Object;)V
        //  1138: goto            1145
        //  1141: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1144: athrow         
        //  1145: return         
        //    StackMapTable: 00 56 FF 00 9B 00 0B 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 00 01 07 00 18 03 00 46 01 62 07 00 18 43 07 00 63 45 07 00 18 03 54 07 00 18 43 07 00 63 4D 07 00 18 03 40 01 02 40 01 0C 5F 07 00 18 43 07 00 63 45 07 00 18 03 54 07 00 18 43 07 00 63 4D 07 00 18 03 40 01 02 40 01 FC 00 01 01 F7 00 DE 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 01 00 02 01 07 00 54 4E 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 01 00 02 01 07 00 54 4E 07 00 18 03 46 07 00 18 43 01 FF 00 07 00 0D 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 03 01 01 01 00 02 01 07 00 54 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 73 07 00 18 43 07 00 02 24 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 52 07 00 20 04 04 04 04 04 07 00 54 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  116    152    155    159    Ljava/lang/RuntimeException;
        //  167    199    202    206    Ljava/lang/RuntimeException;
        //  170    209    212    216    Ljava/lang/RuntimeException;
        //  206    234    237    241    Ljava/lang/RuntimeException;
        //  241    252    255    259    Ljava/lang/RuntimeException;
        //  266    306    309    313    Ljava/lang/RuntimeException;
        //  277    316    319    323    Ljava/lang/RuntimeException;
        //  313    341    344    348    Ljava/lang/RuntimeException;
        //  348    359    362    366    Ljava/lang/RuntimeException;
        //  373    593    596    600    Ljava/lang/RuntimeException;
        //  590    623    626    630    Ljava/lang/RuntimeException;
        //  600    633    636    640    Ljava/lang/RuntimeException;
        //  630    663    666    670    Ljava/lang/RuntimeException;
        //  640    673    676    680    Ljava/lang/RuntimeException;
        //  670    703    706    710    Ljava/lang/RuntimeException;
        //  680    713    716    720    Ljava/lang/RuntimeException;
        //  710    743    746    750    Ljava/lang/RuntimeException;
        //  720    753    756    760    Ljava/lang/RuntimeException;
        //  750    783    786    790    Ljava/lang/RuntimeException;
        //  760    793    796    800    Ljava/lang/RuntimeException;
        //  790    823    826    830    Ljava/lang/RuntimeException;
        //  800    833    836    840    Ljava/lang/RuntimeException;
        //  830    863    866    870    Ljava/lang/RuntimeException;
        //  840    873    876    880    Ljava/lang/RuntimeException;
        //  887    903    906    910    Ljava/lang/RuntimeException;
        //  912    926    929    933    Ljava/lang/RuntimeException;
        //  935    949    952    956    Ljava/lang/RuntimeException;
        //  946    960    963    967    Ljava/lang/RuntimeException;
        //  967    981    984    988    Ljava/lang/RuntimeException;
        //  978    1000   1003   1007   Ljava/lang/RuntimeException;
        //  988    1030   1033   1037   Ljava/lang/RuntimeException;
        //  1037   1086   1089   1093   Ljava/lang/RuntimeException;
        //  1093   1138   1141   1145   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0206:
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
        final int n = n2 = (n3 = 89);
        final char[] charArray = "\u0010XC9;\u0019g".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0126: {
                if (length > 1) {
                    break Label_0126;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 45;
                        case 1 -> 100;
                        case 2 -> 118;
                        case 3 -> 20;
                        case 4 -> 3;
                        case 5 -> 25;
                        default -> 3;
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
