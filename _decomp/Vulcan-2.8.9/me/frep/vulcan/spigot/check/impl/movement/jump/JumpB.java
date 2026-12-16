// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jump;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jump", type = 'B', complexType = "Height", description = "Invalid jump motion.")
public class JumpB extends AbstractCheck
{
    private static final String[] b;
    
    public JumpB(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          73311158974746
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpC.Vulcan_I:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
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
        //    85: ifeq            1850
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_i:([Ljava/lang/Object;)Z
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: lload_3        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: ifle            174
        //   116: aload           15
        //   118: ifnull          174
        //   121: ifne            1850
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: aload_0        
        //   132: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   135: aload           15
        //   137: lload_3        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: iflt            192
        //   143: ifnull          188
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: iconst_0       
        //   154: anewarray       Ljava/lang/Object;
        //   157: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:([Ljava/lang/Object;)I
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: bipush          30
        //   176: if_icmpge       184
        //   179: return         
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: aload_0        
        //   185: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   188: iconst_0       
        //   189: anewarray       Ljava/lang/Object;
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/Object;
        //   199: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   202: dstore          16
        //   204: aload_0        
        //   205: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   208: iconst_0       
        //   209: anewarray       Ljava/lang/Object;
        //   212: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   215: iconst_0       
        //   216: anewarray       Ljava/lang/Object;
        //   219: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   222: istore          18
        //   224: aload_0        
        //   225: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   228: iconst_0       
        //   229: anewarray       Ljava/lang/Object;
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   235: iconst_0       
        //   236: anewarray       Ljava/lang/Object;
        //   239: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)I
        //   242: aload           15
        //   244: ifnull          267
        //   247: bipush          20
        //   249: if_icmpge       270
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: iconst_1       
        //   260: goto            267
        //   263: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   266: athrow         
        //   267: goto            271
        //   270: iconst_0       
        //   271: istore          19
        //   273: aload_0        
        //   274: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   277: iconst_0       
        //   278: anewarray       Ljava/lang/Object;
        //   281: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   284: lload           7
        //   286: iconst_2       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x2         
        //   291: dup_x2         
        //   292: pop            
        //   293: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   296: iconst_1       
        //   297: swap           
        //   298: aastore        
        //   299: dup_x1         
        //   300: swap           
        //   301: iconst_0       
        //   302: swap           
        //   303: aastore        
        //   304: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_E:([Ljava/lang/Object;)Z
        //   307: aload           15
        //   309: lload_3        
        //   310: lconst_0       
        //   311: lcmp           
        //   312: ifle            355
        //   315: ifnull          353
        //   318: ifeq            381
        //   321: goto            328
        //   324: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: aload_0        
        //   329: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: aload           15
        //   355: ifnull          378
        //   358: bipush          40
        //   360: if_icmpge       381
        //   363: goto            370
        //   366: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   369: athrow         
        //   370: iconst_1       
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: goto            382
        //   381: iconst_0       
        //   382: istore          20
        //   384: aload_0        
        //   385: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   388: iconst_0       
        //   389: anewarray       Ljava/lang/Object;
        //   392: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   395: iconst_0       
        //   396: anewarray       Ljava/lang/Object;
        //   399: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   402: aload           15
        //   404: ifnull          427
        //   407: bipush          100
        //   409: if_icmpge       430
        //   412: goto            419
        //   415: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   418: athrow         
        //   419: iconst_1       
        //   420: goto            427
        //   423: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   426: athrow         
        //   427: goto            431
        //   430: iconst_0       
        //   431: istore          21
        //   433: aload_0        
        //   434: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   437: iconst_0       
        //   438: anewarray       Ljava/lang/Object;
        //   441: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   444: iconst_0       
        //   445: anewarray       Ljava/lang/Object;
        //   448: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:([Ljava/lang/Object;)I
        //   451: aload           15
        //   453: ifnull          476
        //   456: bipush          30
        //   458: if_icmpge       479
        //   461: goto            468
        //   464: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   467: athrow         
        //   468: iconst_1       
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: goto            480
        //   479: iconst_0       
        //   480: istore          22
        //   482: aload_0        
        //   483: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   486: iconst_0       
        //   487: anewarray       Ljava/lang/Object;
        //   490: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   493: iconst_0       
        //   494: anewarray       Ljava/lang/Object;
        //   497: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_td:([Ljava/lang/Object;)I
        //   500: aload           15
        //   502: ifnull          526
        //   505: sipush          200
        //   508: if_icmpge       529
        //   511: goto            518
        //   514: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   517: athrow         
        //   518: iconst_1       
        //   519: goto            526
        //   522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   525: athrow         
        //   526: goto            530
        //   529: iconst_0       
        //   530: istore          23
        //   532: aload_0        
        //   533: iconst_1       
        //   534: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   537: dup            
        //   538: iconst_0       
        //   539: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   542: aastore        
        //   543: lload           11
        //   545: iconst_2       
        //   546: anewarray       Ljava/lang/Object;
        //   549: dup_x2         
        //   550: dup_x2         
        //   551: pop            
        //   552: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   555: iconst_1       
        //   556: swap           
        //   557: aastore        
        //   558: dup_x1         
        //   559: swap           
        //   560: iconst_0       
        //   561: swap           
        //   562: aastore        
        //   563: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_H:([Ljava/lang/Object;)Z
        //   566: istore          24
        //   568: aload_0        
        //   569: bipush          32
        //   571: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   574: dup            
        //   575: iconst_0       
        //   576: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   579: aastore        
        //   580: dup            
        //   581: iconst_1       
        //   582: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   585: aastore        
        //   586: dup            
        //   587: iconst_2       
        //   588: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   591: aastore        
        //   592: dup            
        //   593: iconst_3       
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   597: aastore        
        //   598: dup            
        //   599: iconst_4       
        //   600: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   603: aastore        
        //   604: dup            
        //   605: iconst_5       
        //   606: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   609: aastore        
        //   610: dup            
        //   611: bipush          6
        //   613: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   616: aastore        
        //   617: dup            
        //   618: bipush          7
        //   620: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   623: aastore        
        //   624: dup            
        //   625: bipush          8
        //   627: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   630: aastore        
        //   631: dup            
        //   632: bipush          9
        //   634: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   637: aastore        
        //   638: dup            
        //   639: bipush          10
        //   641: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   644: aastore        
        //   645: dup            
        //   646: bipush          11
        //   648: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   651: aastore        
        //   652: dup            
        //   653: bipush          12
        //   655: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   658: aastore        
        //   659: dup            
        //   660: bipush          13
        //   662: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   665: aastore        
        //   666: dup            
        //   667: bipush          14
        //   669: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   672: aastore        
        //   673: dup            
        //   674: bipush          15
        //   676: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   679: aastore        
        //   680: dup            
        //   681: bipush          16
        //   683: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   686: aastore        
        //   687: dup            
        //   688: bipush          17
        //   690: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   693: aastore        
        //   694: dup            
        //   695: bipush          18
        //   697: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   700: aastore        
        //   701: dup            
        //   702: bipush          19
        //   704: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   707: aastore        
        //   708: dup            
        //   709: bipush          20
        //   711: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   714: aastore        
        //   715: dup            
        //   716: bipush          21
        //   718: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   721: aastore        
        //   722: dup            
        //   723: bipush          22
        //   725: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   728: aastore        
        //   729: dup            
        //   730: bipush          23
        //   732: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   735: aastore        
        //   736: dup            
        //   737: bipush          24
        //   739: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   742: aastore        
        //   743: dup            
        //   744: bipush          25
        //   746: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   749: aastore        
        //   750: dup            
        //   751: bipush          26
        //   753: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   756: aastore        
        //   757: dup            
        //   758: bipush          27
        //   760: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   763: aastore        
        //   764: dup            
        //   765: bipush          28
        //   767: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   770: aastore        
        //   771: dup            
        //   772: bipush          29
        //   774: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   777: aastore        
        //   778: dup            
        //   779: bipush          30
        //   781: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   784: aastore        
        //   785: dup            
        //   786: bipush          31
        //   788: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   791: aastore        
        //   792: lload           11
        //   794: iconst_2       
        //   795: anewarray       Ljava/lang/Object;
        //   798: dup_x2         
        //   799: dup_x2         
        //   800: pop            
        //   801: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   804: iconst_1       
        //   805: swap           
        //   806: aastore        
        //   807: dup_x1         
        //   808: swap           
        //   809: iconst_0       
        //   810: swap           
        //   811: aastore        
        //   812: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_H:([Ljava/lang/Object;)Z
        //   815: istore          25
        //   817: aload_0        
        //   818: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   821: iconst_0       
        //   822: anewarray       Ljava/lang/Object;
        //   825: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   828: iconst_0       
        //   829: anewarray       Ljava/lang/Object;
        //   832: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)I
        //   835: sipush          250
        //   838: if_icmpge       846
        //   841: return         
        //   842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   845: athrow         
        //   846: ldc2_w          0.41999998688697815
        //   849: dstore          26
        //   851: aload_0        
        //   852: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   855: iconst_0       
        //   856: anewarray       Ljava/lang/Object;
        //   859: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   862: iconst_0       
        //   863: anewarray       Ljava/lang/Object;
        //   866: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)I
        //   869: aload           15
        //   871: lload_3        
        //   872: lconst_0       
        //   873: lcmp           
        //   874: ifle            902
        //   877: ifnull          900
        //   880: bipush          10
        //   882: if_icmpge       898
        //   885: goto            892
        //   888: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   891: athrow         
        //   892: dload           26
        //   894: dconst_1       
        //   895: dadd           
        //   896: dstore          26
        //   898: iload           22
        //   900: aload           15
        //   902: lload_3        
        //   903: lconst_0       
        //   904: lcmp           
        //   905: iflt            933
        //   908: ifnull          931
        //   911: ifeq            929
        //   914: goto            921
        //   917: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   920: athrow         
        //   921: dload           26
        //   923: ldc2_w          0.4000000059604645
        //   926: dadd           
        //   927: dstore          26
        //   929: iload           24
        //   931: aload           15
        //   933: lload_3        
        //   934: lconst_0       
        //   935: lcmp           
        //   936: iflt            980
        //   939: ifnull          978
        //   942: ifeq            960
        //   945: goto            952
        //   948: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   951: athrow         
        //   952: dload           26
        //   954: ldc2_w          0.5
        //   957: dadd           
        //   958: dstore          26
        //   960: aload_0        
        //   961: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   964: iconst_0       
        //   965: anewarray       Ljava/lang/Object;
        //   968: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   971: iconst_0       
        //   972: anewarray       Ljava/lang/Object;
        //   975: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y_:([Ljava/lang/Object;)Z
        //   978: aload           15
        //   980: lload_3        
        //   981: lconst_0       
        //   982: lcmp           
        //   983: iflt            1043
        //   986: ifnull          1041
        //   989: ifeq            1007
        //   992: goto            999
        //   995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   998: athrow         
        //   999: dload           26
        //  1001: ldc2_w          0.1
        //  1004: dadd           
        //  1005: dstore          26
        //  1007: aload_0        
        //  1008: iconst_1       
        //  1009: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1012: dup            
        //  1013: iconst_0       
        //  1014: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1017: aastore        
        //  1018: lload           11
        //  1020: iconst_2       
        //  1021: anewarray       Ljava/lang/Object;
        //  1024: dup_x2         
        //  1025: dup_x2         
        //  1026: pop            
        //  1027: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1030: iconst_1       
        //  1031: swap           
        //  1032: aastore        
        //  1033: dup_x1         
        //  1034: swap           
        //  1035: iconst_0       
        //  1036: swap           
        //  1037: aastore        
        //  1038: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_H:([Ljava/lang/Object;)Z
        //  1041: aload           15
        //  1043: lload_3        
        //  1044: lconst_0       
        //  1045: lcmp           
        //  1046: iflt            1090
        //  1049: ifnull          1088
        //  1052: ifeq            1070
        //  1055: goto            1062
        //  1058: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1061: athrow         
        //  1062: dload           26
        //  1064: ldc2_w          0.1
        //  1067: dadd           
        //  1068: dstore          26
        //  1070: aload_0        
        //  1071: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1074: iconst_0       
        //  1075: anewarray       Ljava/lang/Object;
        //  1078: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1081: iconst_0       
        //  1082: anewarray       Ljava/lang/Object;
        //  1085: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yj:([Ljava/lang/Object;)Z
        //  1088: aload           15
        //  1090: lload_3        
        //  1091: lconst_0       
        //  1092: lcmp           
        //  1093: iflt            1137
        //  1096: ifnull          1135
        //  1099: ifeq            1117
        //  1102: goto            1109
        //  1105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1108: athrow         
        //  1109: dload           26
        //  1111: ldc2_w          0.5
        //  1114: dadd           
        //  1115: dstore          26
        //  1117: aload_0        
        //  1118: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1121: iconst_0       
        //  1122: anewarray       Ljava/lang/Object;
        //  1125: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1128: iconst_0       
        //  1129: anewarray       Ljava/lang/Object;
        //  1132: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tM:([Ljava/lang/Object;)I
        //  1135: aload           15
        //  1137: lload_3        
        //  1138: lconst_0       
        //  1139: lcmp           
        //  1140: iflt            1186
        //  1143: ifnull          1184
        //  1146: bipush          20
        //  1148: if_icmpge       1166
        //  1151: goto            1158
        //  1154: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1157: athrow         
        //  1158: dload           26
        //  1160: ldc2_w          0.15000000596046448
        //  1163: dadd           
        //  1164: dstore          26
        //  1166: aload_0        
        //  1167: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1170: iconst_0       
        //  1171: anewarray       Ljava/lang/Object;
        //  1174: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1177: iconst_0       
        //  1178: anewarray       Ljava/lang/Object;
        //  1181: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //  1184: aload           15
        //  1186: ifnull          1292
        //  1189: ifeq            1274
        //  1192: goto            1199
        //  1195: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1198: athrow         
        //  1199: aload_0        
        //  1200: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1203: iconst_0       
        //  1204: anewarray       Ljava/lang/Object;
        //  1207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1210: iconst_0       
        //  1211: anewarray       Ljava/lang/Object;
        //  1214: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //  1217: aload           15
        //  1219: lload_3        
        //  1220: lconst_0       
        //  1221: lcmp           
        //  1222: ifle            1294
        //  1225: ifnull          1292
        //  1228: goto            1235
        //  1231: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1234: athrow         
        //  1235: ifle            1274
        //  1238: goto            1245
        //  1241: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1244: athrow         
        //  1245: dload           26
        //  1247: aload_0        
        //  1248: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1251: iconst_0       
        //  1252: anewarray       Ljava/lang/Object;
        //  1255: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1258: iconst_0       
        //  1259: anewarray       Ljava/lang/Object;
        //  1262: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //  1265: i2f            
        //  1266: ldc_w           0.125
        //  1269: fmul           
        //  1270: f2d            
        //  1271: dadd           
        //  1272: dstore          26
        //  1274: aload_0        
        //  1275: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1278: iconst_0       
        //  1279: anewarray       Ljava/lang/Object;
        //  1282: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1285: iconst_0       
        //  1286: anewarray       Ljava/lang/Object;
        //  1289: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //  1292: aload           15
        //  1294: ifnull          1400
        //  1297: ifeq            1382
        //  1300: goto            1307
        //  1303: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1306: athrow         
        //  1307: aload_0        
        //  1308: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1311: iconst_0       
        //  1312: anewarray       Ljava/lang/Object;
        //  1315: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1318: iconst_0       
        //  1319: anewarray       Ljava/lang/Object;
        //  1322: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //  1325: aload           15
        //  1327: lload_3        
        //  1328: lconst_0       
        //  1329: lcmp           
        //  1330: ifle            1402
        //  1333: ifnull          1400
        //  1336: goto            1343
        //  1339: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1342: athrow         
        //  1343: ifle            1382
        //  1346: goto            1353
        //  1349: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1352: athrow         
        //  1353: dload           26
        //  1355: aload_0        
        //  1356: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1359: iconst_0       
        //  1360: anewarray       Ljava/lang/Object;
        //  1363: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1366: iconst_0       
        //  1367: anewarray       Ljava/lang/Object;
        //  1370: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //  1373: i2f            
        //  1374: ldc_w           0.125
        //  1377: fmul           
        //  1378: f2d            
        //  1379: dadd           
        //  1380: dstore          26
        //  1382: aload_0        
        //  1383: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1386: iconst_0       
        //  1387: anewarray       Ljava/lang/Object;
        //  1390: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1393: iconst_0       
        //  1394: anewarray       Ljava/lang/Object;
        //  1397: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)I
        //  1400: aload           15
        //  1402: lload_3        
        //  1403: lconst_0       
        //  1404: lcmp           
        //  1405: iflt            1438
        //  1408: ifnull          1436
        //  1411: iconst_5       
        //  1412: if_icmpge       1430
        //  1415: goto            1422
        //  1418: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1421: athrow         
        //  1422: dload           26
        //  1424: ldc2_w          0.125
        //  1427: dadd           
        //  1428: dstore          26
        //  1430: dload           26
        //  1432: ldc2_w          0.4
        //  1435: dcmpg          
        //  1436: aload           15
        //  1438: lload_3        
        //  1439: lconst_0       
        //  1440: lcmp           
        //  1441: iflt            1466
        //  1444: ifnull          1464
        //  1447: ifge            1462
        //  1450: goto            1457
        //  1453: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1456: athrow         
        //  1457: ldc2_w          0.41999998688697815
        //  1460: dstore          26
        //  1462: iload           18
        //  1464: aload           15
        //  1466: lload_3        
        //  1467: lconst_0       
        //  1468: lcmp           
        //  1469: ifle            1499
        //  1472: ifnull          1497
        //  1475: ifle            1835
        //  1478: goto            1485
        //  1481: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1484: athrow         
        //  1485: dload           16
        //  1487: dload           26
        //  1489: dcmpl          
        //  1490: goto            1497
        //  1493: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1496: athrow         
        //  1497: aload           15
        //  1499: lload_3        
        //  1500: lconst_0       
        //  1501: lcmp           
        //  1502: iflt            1522
        //  1505: ifnull          1520
        //  1508: ifle            1835
        //  1511: goto            1518
        //  1514: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1517: athrow         
        //  1518: iload           19
        //  1520: aload           15
        //  1522: lload_3        
        //  1523: lconst_0       
        //  1524: lcmp           
        //  1525: ifle            1545
        //  1528: ifnull          1543
        //  1531: ifne            1835
        //  1534: goto            1541
        //  1537: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1540: athrow         
        //  1541: iload           25
        //  1543: aload           15
        //  1545: lload_3        
        //  1546: lconst_0       
        //  1547: lcmp           
        //  1548: ifle            1568
        //  1551: ifnull          1566
        //  1554: ifne            1835
        //  1557: goto            1564
        //  1560: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1563: athrow         
        //  1564: iload           20
        //  1566: aload           15
        //  1568: lload_3        
        //  1569: lconst_0       
        //  1570: lcmp           
        //  1571: ifle            1591
        //  1574: ifnull          1589
        //  1577: ifne            1835
        //  1580: goto            1587
        //  1583: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1586: athrow         
        //  1587: iload           21
        //  1589: aload           15
        //  1591: lload_3        
        //  1592: lconst_0       
        //  1593: lcmp           
        //  1594: iflt            1620
        //  1597: ifnull          1612
        //  1600: ifne            1835
        //  1603: goto            1610
        //  1606: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1609: athrow         
        //  1610: iload           23
        //  1612: lload_3        
        //  1613: lconst_0       
        //  1614: lcmp           
        //  1615: iflt            1682
        //  1618: aload           15
        //  1620: ifnull          1682
        //  1623: ifne            1835
        //  1626: goto            1633
        //  1629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1632: athrow         
        //  1633: aload_0        
        //  1634: aload           15
        //  1636: lload_3        
        //  1637: lconst_0       
        //  1638: lcmp           
        //  1639: ifle            1821
        //  1642: ifnull          1736
        //  1645: goto            1652
        //  1648: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1651: athrow         
        //  1652: lload           13
        //  1654: iconst_1       
        //  1655: anewarray       Ljava/lang/Object;
        //  1658: dup_x2         
        //  1659: dup_x2         
        //  1660: pop            
        //  1661: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1664: iconst_0       
        //  1665: swap           
        //  1666: aastore        
        //  1667: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_p:([Ljava/lang/Object;)D
        //  1670: aload_0        
        //  1671: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_A:D
        //  1674: dcmpl          
        //  1675: goto            1682
        //  1678: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1681: athrow         
        //  1682: lload_3        
        //  1683: lconst_0       
        //  1684: lcmp           
        //  1685: ifle            1697
        //  1688: ifgt            1735
        //  1691: dload           16
        //  1693: ldc2_w          0.8
        //  1696: dcmpl          
        //  1697: aload           15
        //  1699: ifnull          1732
        //  1702: goto            1709
        //  1705: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1708: athrow         
        //  1709: ifle            1850
        //  1712: goto            1719
        //  1715: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1718: athrow         
        //  1719: dload           16
        //  1721: ldc2_w          15.0
        //  1724: dcmpg          
        //  1725: goto            1732
        //  1728: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1731: athrow         
        //  1732: ifge            1850
        //  1735: aload_0        
        //  1736: new             Ljava/lang/StringBuilder;
        //  1739: dup            
        //  1740: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1743: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.b:[Ljava/lang/String;
        //  1746: iconst_0       
        //  1747: aaload         
        //  1748: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1751: dload           16
        //  1753: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1756: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.b:[Ljava/lang/String;
        //  1759: iconst_1       
        //  1760: aaload         
        //  1761: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1764: dload           26
        //  1766: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1769: getstatic       me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.b:[Ljava/lang/String;
        //  1772: iconst_2       
        //  1773: aaload         
        //  1774: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1777: aload_0        
        //  1778: getfield        me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1781: iconst_0       
        //  1782: anewarray       Ljava/lang/Object;
        //  1785: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1788: iconst_0       
        //  1789: anewarray       Ljava/lang/Object;
        //  1792: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1795: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1798: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1801: lload           5
        //  1803: iconst_2       
        //  1804: anewarray       Ljava/lang/Object;
        //  1807: dup_x2         
        //  1808: dup_x2         
        //  1809: pop            
        //  1810: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1813: iconst_1       
        //  1814: swap           
        //  1815: aastore        
        //  1816: dup_x1         
        //  1817: swap           
        //  1818: iconst_0       
        //  1819: swap           
        //  1820: aastore        
        //  1821: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_s:([Ljava/lang/Object;)V
        //  1824: lload_3        
        //  1825: lconst_0       
        //  1826: lcmp           
        //  1827: iflt            1843
        //  1830: aload           15
        //  1832: ifnonnull       1850
        //  1835: aload_0        
        //  1836: iconst_0       
        //  1837: anewarray       Ljava/lang/Object;
        //  1840: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.Vulcan_f:([Ljava/lang/Object;)V
        //  1843: goto            1850
        //  1846: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jump/JumpB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1849: athrow         
        //  1850: return         
        //    StackMapTable: 00 9F FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 51 07 00 18 43 07 00 4B 50 07 00 18 43 01 45 07 00 18 03 43 07 00 4B FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 02 07 00 4B 07 00 3C FF 00 3E 00 0C 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 34 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 00 02 01 07 00 3E 4A 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 21 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 01 37 00 13 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 00 01 07 00 18 03 FF 00 29 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 01 07 00 18 03 05 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 61 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 07 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 50 07 00 18 03 07 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 48 07 00 18 03 5F 07 00 18 43 01 45 07 00 18 03 1C 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 48 07 00 18 03 5F 07 00 18 43 01 45 07 00 18 03 1C 51 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4F 07 00 18 03 07 45 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 04 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 07 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3E 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 47 07 00 18 43 01 45 07 00 18 03 48 07 00 18 43 01 02 40 07 00 02 FF 00 54 00 14 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 01 01 01 01 01 01 01 01 03 00 02 07 00 02 07 00 3C 0D 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     103    106    110    Ljava/lang/RuntimeException;
        //  110    124    127    131    Ljava/lang/RuntimeException;
        //  121    146    149    153    Ljava/lang/RuntimeException;
        //  131    167    170    174    Ljava/lang/RuntimeException;
        //  174    180    180    184    Ljava/lang/RuntimeException;
        //  224    252    255    259    Ljava/lang/RuntimeException;
        //  247    260    263    267    Ljava/lang/RuntimeException;
        //  273    321    324    328    Ljava/lang/RuntimeException;
        //  318    346    349    353    Ljava/lang/RuntimeException;
        //  353    363    366    370    Ljava/lang/RuntimeException;
        //  358    371    374    378    Ljava/lang/RuntimeException;
        //  384    412    415    419    Ljava/lang/RuntimeException;
        //  407    420    423    427    Ljava/lang/RuntimeException;
        //  433    461    464    468    Ljava/lang/RuntimeException;
        //  456    469    472    476    Ljava/lang/RuntimeException;
        //  482    511    514    518    Ljava/lang/RuntimeException;
        //  505    519    522    526    Ljava/lang/RuntimeException;
        //  817    842    842    846    Ljava/lang/RuntimeException;
        //  851    885    888    892    Ljava/lang/RuntimeException;
        //  900    914    917    921    Ljava/lang/RuntimeException;
        //  931    945    948    952    Ljava/lang/RuntimeException;
        //  978    992    995    999    Ljava/lang/RuntimeException;
        //  1041   1055   1058   1062   Ljava/lang/RuntimeException;
        //  1088   1102   1105   1109   Ljava/lang/RuntimeException;
        //  1135   1151   1154   1158   Ljava/lang/RuntimeException;
        //  1184   1192   1195   1199   Ljava/lang/RuntimeException;
        //  1189   1228   1231   1235   Ljava/lang/RuntimeException;
        //  1199   1238   1241   1245   Ljava/lang/RuntimeException;
        //  1292   1300   1303   1307   Ljava/lang/RuntimeException;
        //  1297   1336   1339   1343   Ljava/lang/RuntimeException;
        //  1307   1346   1349   1353   Ljava/lang/RuntimeException;
        //  1400   1415   1418   1422   Ljava/lang/RuntimeException;
        //  1436   1450   1453   1457   Ljava/lang/RuntimeException;
        //  1464   1478   1481   1485   Ljava/lang/RuntimeException;
        //  1475   1490   1493   1497   Ljava/lang/RuntimeException;
        //  1497   1511   1514   1518   Ljava/lang/RuntimeException;
        //  1520   1534   1537   1541   Ljava/lang/RuntimeException;
        //  1543   1557   1560   1564   Ljava/lang/RuntimeException;
        //  1566   1580   1583   1587   Ljava/lang/RuntimeException;
        //  1589   1603   1606   1610   Ljava/lang/RuntimeException;
        //  1612   1626   1629   1633   Ljava/lang/RuntimeException;
        //  1623   1645   1648   1652   Ljava/lang/RuntimeException;
        //  1633   1675   1678   1682   Ljava/lang/RuntimeException;
        //  1682   1702   1705   1709   Ljava/lang/RuntimeException;
        //  1691   1712   1715   1719   Ljava/lang/RuntimeException;
        //  1709   1725   1728   1732   Ljava/lang/RuntimeException;
        //  1736   1843   1846   1850   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0131:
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
        final int length = (s = "4M\u000f\u0017,>I\u0007pD\n\u000e$\u0013I\u0004p\\\u0013^").length();
        int char1 = 7;
        int index = -1;
        Label_0023: {
            break Label_0023;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 67);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 19;
                                case 1 -> 107;
                                case 2 -> 32;
                                case 3 -> 32;
                                case 4 -> 14;
                                case 5 -> 36;
                                default -> 55;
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
