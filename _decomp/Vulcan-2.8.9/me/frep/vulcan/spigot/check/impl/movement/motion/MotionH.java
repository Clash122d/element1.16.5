// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'H', complexType = "Velocity", description = "Took additional explosion.", experimental = true)
public class MotionH extends AbstractCheck
{
    private static String[] Vulcan_t;
    private static final String[] d;
    
    public MotionH(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          73208193498323
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_a:()[Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            994
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: ifle            156
        //   113: ifnonnull       154
        //   116: ifne            994
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_0        
        //   127: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   137: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.d:[Ljava/lang/String;
        //   140: iconst_1       
        //   141: aaload         
        //   142: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload           13
        //   156: lload_2        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            202
        //   162: ifnonnull       200
        //   165: ifne            223
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload_0        
        //   176: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_m:([Ljava/lang/Object;)I
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload           13
        //   202: lload_2        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: iflt            258
        //   208: ifnonnull       250
        //   211: bipush          50
        //   213: if_icmple       228
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: return         
        //   224: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: aload_0        
        //   229: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   239: iconst_0       
        //   240: anewarray       Ljava/lang/Object;
        //   243: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:([Ljava/lang/Object;)D
        //   246: ldc2_w          0.01
        //   249: dcmpg          
        //   250: lload_2        
        //   251: lconst_0       
        //   252: lcmp           
        //   253: iflt            314
        //   256: aload           13
        //   258: ifnonnull       314
        //   261: iflt            319
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   275: aload           13
        //   277: lload_2        
        //   278: lconst_0       
        //   279: lcmp           
        //   280: iflt            332
        //   283: ifnonnull       328
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   300: iconst_0       
        //   301: anewarray       Ljava/lang/Object;
        //   304: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: bipush          10
        //   316: if_icmple       324
        //   319: return         
        //   320: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   328: iconst_0       
        //   329: anewarray       Ljava/lang/Object;
        //   332: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   335: iconst_0       
        //   336: anewarray       Ljava/lang/Object;
        //   339: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   342: dstore          14
        //   344: aload_0        
        //   345: bipush          37
        //   347: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   350: dup            
        //   351: iconst_0       
        //   352: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   355: aastore        
        //   356: dup            
        //   357: iconst_1       
        //   358: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   361: aastore        
        //   362: dup            
        //   363: iconst_2       
        //   364: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   367: aastore        
        //   368: dup            
        //   369: iconst_3       
        //   370: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   373: aastore        
        //   374: dup            
        //   375: iconst_4       
        //   376: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   379: aastore        
        //   380: dup            
        //   381: iconst_5       
        //   382: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   385: aastore        
        //   386: dup            
        //   387: bipush          6
        //   389: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   392: aastore        
        //   393: dup            
        //   394: bipush          7
        //   396: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   399: aastore        
        //   400: dup            
        //   401: bipush          8
        //   403: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   406: aastore        
        //   407: dup            
        //   408: bipush          9
        //   410: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   413: aastore        
        //   414: dup            
        //   415: bipush          10
        //   417: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   420: aastore        
        //   421: dup            
        //   422: bipush          11
        //   424: getstatic       me/frep/vulcan/spigot/Vulcan_D.RESPAWN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   427: aastore        
        //   428: dup            
        //   429: bipush          12
        //   431: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   434: aastore        
        //   435: dup            
        //   436: bipush          13
        //   438: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   441: aastore        
        //   442: dup            
        //   443: bipush          14
        //   445: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   448: aastore        
        //   449: dup            
        //   450: bipush          15
        //   452: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   455: aastore        
        //   456: dup            
        //   457: bipush          16
        //   459: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   462: aastore        
        //   463: dup            
        //   464: bipush          17
        //   466: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   469: aastore        
        //   470: dup            
        //   471: bipush          18
        //   473: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   476: aastore        
        //   477: dup            
        //   478: bipush          19
        //   480: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   483: aastore        
        //   484: dup            
        //   485: bipush          20
        //   487: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   490: aastore        
        //   491: dup            
        //   492: bipush          21
        //   494: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   497: aastore        
        //   498: dup            
        //   499: bipush          22
        //   501: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   504: aastore        
        //   505: dup            
        //   506: bipush          23
        //   508: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   511: aastore        
        //   512: dup            
        //   513: bipush          24
        //   515: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   518: aastore        
        //   519: dup            
        //   520: bipush          25
        //   522: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   525: aastore        
        //   526: dup            
        //   527: bipush          26
        //   529: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE_GATE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   532: aastore        
        //   533: dup            
        //   534: bipush          27
        //   536: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   539: aastore        
        //   540: dup            
        //   541: bipush          28
        //   543: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   546: aastore        
        //   547: dup            
        //   548: bipush          29
        //   550: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   553: aastore        
        //   554: dup            
        //   555: bipush          30
        //   557: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   560: aastore        
        //   561: dup            
        //   562: bipush          31
        //   564: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   567: aastore        
        //   568: dup            
        //   569: bipush          32
        //   571: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   574: aastore        
        //   575: dup            
        //   576: bipush          33
        //   578: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   581: aastore        
        //   582: dup            
        //   583: bipush          34
        //   585: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   588: aastore        
        //   589: dup            
        //   590: bipush          35
        //   592: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   595: aastore        
        //   596: dup            
        //   597: bipush          36
        //   599: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   602: aastore        
        //   603: lload           9
        //   605: iconst_2       
        //   606: anewarray       Ljava/lang/Object;
        //   609: dup_x2         
        //   610: dup_x2         
        //   611: pop            
        //   612: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   615: iconst_1       
        //   616: swap           
        //   617: aastore        
        //   618: dup_x1         
        //   619: swap           
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_H:([Ljava/lang/Object;)Z
        //   626: istore          16
        //   628: aload_0        
        //   629: iconst_1       
        //   630: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   633: dup            
        //   634: iconst_0       
        //   635: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   638: aastore        
        //   639: lload           9
        //   641: iconst_2       
        //   642: anewarray       Ljava/lang/Object;
        //   645: dup_x2         
        //   646: dup_x2         
        //   647: pop            
        //   648: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   651: iconst_1       
        //   652: swap           
        //   653: aastore        
        //   654: dup_x1         
        //   655: swap           
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_H:([Ljava/lang/Object;)Z
        //   662: istore          17
        //   664: aload_0        
        //   665: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   668: iconst_0       
        //   669: anewarray       Ljava/lang/Object;
        //   672: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   675: iconst_0       
        //   676: anewarray       Ljava/lang/Object;
        //   679: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:([Ljava/lang/Object;)D
        //   682: invokestatic    java/lang/Math.abs:(D)D
        //   685: aload_0        
        //   686: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   689: iconst_0       
        //   690: anewarray       Ljava/lang/Object;
        //   693: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   696: iconst_0       
        //   697: anewarray       Ljava/lang/Object;
        //   700: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   703: i2f            
        //   704: ldc             1.25
        //   706: fmul           
        //   707: f2d            
        //   708: dadd           
        //   709: ldc2_w          0.2
        //   712: dadd           
        //   713: dstore          18
        //   715: aload_0        
        //   716: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   719: iconst_0       
        //   720: anewarray       Ljava/lang/Object;
        //   723: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   726: iconst_0       
        //   727: anewarray       Ljava/lang/Object;
        //   730: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //   733: aload           13
        //   735: ifnonnull       778
        //   738: ifeq            776
        //   741: goto            748
        //   744: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   747: athrow         
        //   748: dload           18
        //   750: aload_0        
        //   751: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   754: iconst_0       
        //   755: anewarray       Ljava/lang/Object;
        //   758: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   761: iconst_0       
        //   762: anewarray       Ljava/lang/Object;
        //   765: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   768: i2f            
        //   769: ldc             1.25
        //   771: fmul           
        //   772: f2d            
        //   773: dadd           
        //   774: dstore          18
        //   776: iload           17
        //   778: ifeq            789
        //   781: dload           18
        //   783: ldc2_w          0.44999998807907104
        //   786: dadd           
        //   787: dstore          18
        //   789: dload           14
        //   791: dload           18
        //   793: dsub           
        //   794: dstore          20
        //   796: dload           20
        //   798: ldc2_w          0.1
        //   801: dcmpl          
        //   802: aload           13
        //   804: lload_2        
        //   805: lconst_0       
        //   806: lcmp           
        //   807: iflt            827
        //   810: ifnonnull       825
        //   813: ifle            979
        //   816: goto            823
        //   819: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   822: athrow         
        //   823: iload           16
        //   825: aload           13
        //   827: ifnonnull       889
        //   830: ifne            979
        //   833: goto            840
        //   836: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   839: athrow         
        //   840: aload_0        
        //   841: aload           13
        //   843: lload_2        
        //   844: lconst_0       
        //   845: lcmp           
        //   846: ifle            965
        //   849: ifnonnull       893
        //   852: goto            859
        //   855: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   858: athrow         
        //   859: lload           11
        //   861: iconst_1       
        //   862: anewarray       Ljava/lang/Object;
        //   865: dup_x2         
        //   866: dup_x2         
        //   867: pop            
        //   868: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   871: iconst_0       
        //   872: swap           
        //   873: aastore        
        //   874: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_p:([Ljava/lang/Object;)D
        //   877: aload_0        
        //   878: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_A:D
        //   881: dcmpl          
        //   882: goto            889
        //   885: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   888: athrow         
        //   889: ifle            994
        //   892: aload_0        
        //   893: new             Ljava/lang/StringBuilder;
        //   896: dup            
        //   897: invokespecial   java/lang/StringBuilder.<init>:()V
        //   900: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.d:[Ljava/lang/String;
        //   903: iconst_0       
        //   904: aaload         
        //   905: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   908: dload           14
        //   910: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   913: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.d:[Ljava/lang/String;
        //   916: iconst_2       
        //   917: aaload         
        //   918: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   921: aload_0        
        //   922: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   925: iconst_0       
        //   926: anewarray       Ljava/lang/Object;
        //   929: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   932: iconst_0       
        //   933: anewarray       Ljava/lang/Object;
        //   936: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:([Ljava/lang/Object;)D
        //   939: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   942: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   945: lload           5
        //   947: iconst_2       
        //   948: anewarray       Ljava/lang/Object;
        //   951: dup_x2         
        //   952: dup_x2         
        //   953: pop            
        //   954: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   957: iconst_1       
        //   958: swap           
        //   959: aastore        
        //   960: dup_x1         
        //   961: swap           
        //   962: iconst_0       
        //   963: swap           
        //   964: aastore        
        //   965: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_s:([Ljava/lang/Object;)V
        //   968: lload_2        
        //   969: lconst_0       
        //   970: lcmp           
        //   971: ifle            987
        //   974: aload           13
        //   976: ifnull          994
        //   979: aload_0        
        //   980: iconst_0       
        //   981: anewarray       Ljava/lang/Object;
        //   984: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_f:([Ljava/lang/Object;)V
        //   987: goto            994
        //   990: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   993: athrow         
        //   994: return         
        //    StackMapTable: 00 34 FF 00 56 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 01 07 00 1B 03 4A 07 00 1B 43 01 50 07 00 1B 03 57 07 00 1B 43 01 FF 00 01 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 02 01 07 00 3C 4E 07 00 1B 03 54 07 00 1B 43 01 FF 00 01 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 02 01 07 00 3C 50 07 00 1B 03 40 07 00 1B 03 55 01 FF 00 07 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 1B 03 51 07 00 1B 43 07 00 49 50 07 00 1B 43 01 04 40 07 00 1B 03 43 07 00 49 FF 00 03 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 02 07 00 49 07 00 3B FF 01 9B 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 03 01 01 03 00 01 07 00 1B 03 1B 41 01 0A FF 00 1D 00 0E 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 03 01 01 03 03 00 01 07 00 1B 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 03 01 01 03 03 00 02 01 07 00 3C 48 07 00 1B 03 4E 07 00 1B 43 07 00 02 59 07 00 1B 43 01 43 07 00 02 FF 00 47 00 0E 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 03 01 01 03 03 00 02 07 00 02 07 00 3B 0D 07 42 07 00 1B FF 00 03 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  116    147    150    154    Ljava/lang/RuntimeException;
        //  154    168    171    175    Ljava/lang/RuntimeException;
        //  165    193    196    200    Ljava/lang/RuntimeException;
        //  200    216    219    223    Ljava/lang/RuntimeException;
        //  211    224    224    228    Ljava/lang/RuntimeException;
        //  250    264    267    271    Ljava/lang/RuntimeException;
        //  261    286    289    293    Ljava/lang/RuntimeException;
        //  271    307    310    314    Ljava/lang/RuntimeException;
        //  314    320    320    324    Ljava/lang/RuntimeException;
        //  715    741    744    748    Ljava/lang/RuntimeException;
        //  796    816    819    823    Ljava/lang/RuntimeException;
        //  825    833    836    840    Ljava/lang/RuntimeException;
        //  830    852    855    859    Ljava/lang/RuntimeException;
        //  840    882    885    889    Ljava/lang/RuntimeException;
        //  893    987    990    994    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0271:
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
    
    public static void Vulcan_C(final String[] vulcan_t) {
        MotionH.Vulcan_t = vulcan_t;
    }
    
    public static String[] Vulcan_a() {
        return MotionH.Vulcan_t;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] d2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = ".Me4@\u0015\r\f\u001e@{/V\"r3jf3R\nj^l,N/Y>Q4").length();
        final String[] array = null;
        int char1 = 7;
        Vulcan_C(array);
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 29);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 87;
                                case 1 -> 53;
                                case 2 -> 20;
                                case 3 -> 93;
                                case 4 -> 60;
                                case 5 -> 81;
                                default -> 45;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                d2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        d = d2;
    }
}
