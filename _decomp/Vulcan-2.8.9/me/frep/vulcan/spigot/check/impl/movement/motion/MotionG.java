// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'G', complexType = "Additional velocity", description = "Took additional velocity.")
public class MotionG extends AbstractCheck
{
    private static final String[] b;
    
    public MotionG(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_a:()[Ljava/lang/String;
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
        //    75: ifnonnull       103
        //    78: ifeq            3121
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: ifle            155
        //   111: ifnonnull       153
        //   114: ifne            3121
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   128: iconst_0       
        //   129: anewarray       Ljava/lang/Object;
        //   132: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   135: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //   138: bipush          8
        //   140: aaload         
        //   141: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload           13
        //   155: lload_3        
        //   156: lconst_0       
        //   157: lcmp           
        //   158: iflt            195
        //   161: ifnonnull       193
        //   164: ifeq            175
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: return         
        //   175: aload_0        
        //   176: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:([Ljava/lang/Object;)I
        //   193: aload           13
        //   195: lload_3        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            241
        //   201: ifnonnull       239
        //   204: bipush          30
        //   206: if_icmpge       221
        //   209: goto            216
        //   212: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: return         
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   239: aload           13
        //   241: ifnonnull       306
        //   244: iflt            288
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: lload_3        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: ifle            303
        //   275: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   278: ifge            288
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: aload_0        
        //   289: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   292: iconst_0       
        //   293: anewarray       Ljava/lang/Object;
        //   296: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   299: iconst_0       
        //   300: anewarray       Ljava/lang/Object;
        //   303: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tX:([Ljava/lang/Object;)I
        //   306: istore          14
        //   308: aload_0        
        //   309: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   312: iconst_0       
        //   313: anewarray       Ljava/lang/Object;
        //   316: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   319: iconst_0       
        //   320: anewarray       Ljava/lang/Object;
        //   323: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_R:([Ljava/lang/Object;)I
        //   326: istore          15
        //   328: aload_0        
        //   329: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   332: iconst_0       
        //   333: anewarray       Ljava/lang/Object;
        //   336: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   339: iconst_0       
        //   340: anewarray       Ljava/lang/Object;
        //   343: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t8:([Ljava/lang/Object;)I
        //   346: istore          16
        //   348: aload_0        
        //   349: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   352: iconst_0       
        //   353: anewarray       Ljava/lang/Object;
        //   356: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   359: iconst_0       
        //   360: anewarray       Ljava/lang/Object;
        //   363: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tU:([Ljava/lang/Object;)I
        //   366: istore          17
        //   368: aload_0        
        //   369: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   372: iconst_0       
        //   373: anewarray       Ljava/lang/Object;
        //   376: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   379: iconst_0       
        //   380: anewarray       Ljava/lang/Object;
        //   383: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t6:([Ljava/lang/Object;)I
        //   386: istore          18
        //   388: aload_0        
        //   389: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   392: iconst_0       
        //   393: anewarray       Ljava/lang/Object;
        //   396: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   399: iconst_0       
        //   400: anewarray       Ljava/lang/Object;
        //   403: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t4:([Ljava/lang/Object;)I
        //   406: istore          19
        //   408: aload_0        
        //   409: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   412: iconst_0       
        //   413: anewarray       Ljava/lang/Object;
        //   416: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   419: iconst_0       
        //   420: anewarray       Ljava/lang/Object;
        //   423: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_K:([Ljava/lang/Object;)I
        //   426: istore          20
        //   428: aload_0        
        //   429: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   432: iconst_0       
        //   433: anewarray       Ljava/lang/Object;
        //   436: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   439: iconst_0       
        //   440: anewarray       Ljava/lang/Object;
        //   443: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Z:([Ljava/lang/Object;)I
        //   446: istore          21
        //   448: aload_0        
        //   449: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   452: iconst_0       
        //   453: anewarray       Ljava/lang/Object;
        //   456: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   459: iconst_0       
        //   460: anewarray       Ljava/lang/Object;
        //   463: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tM:([Ljava/lang/Object;)I
        //   466: istore          22
        //   468: aload_0        
        //   469: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   472: iconst_0       
        //   473: anewarray       Ljava/lang/Object;
        //   476: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   479: iconst_0       
        //   480: anewarray       Ljava/lang/Object;
        //   483: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   486: dstore          23
        //   488: aload_0        
        //   489: bipush          38
        //   491: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   494: dup            
        //   495: iconst_0       
        //   496: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   499: aastore        
        //   500: dup            
        //   501: iconst_1       
        //   502: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   505: aastore        
        //   506: dup            
        //   507: iconst_2       
        //   508: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   511: aastore        
        //   512: dup            
        //   513: iconst_3       
        //   514: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   517: aastore        
        //   518: dup            
        //   519: iconst_4       
        //   520: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   523: aastore        
        //   524: dup            
        //   525: iconst_5       
        //   526: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   529: aastore        
        //   530: dup            
        //   531: bipush          6
        //   533: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   536: aastore        
        //   537: dup            
        //   538: bipush          7
        //   540: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   543: aastore        
        //   544: dup            
        //   545: bipush          8
        //   547: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   550: aastore        
        //   551: dup            
        //   552: bipush          9
        //   554: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   557: aastore        
        //   558: dup            
        //   559: bipush          10
        //   561: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   564: aastore        
        //   565: dup            
        //   566: bipush          11
        //   568: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   571: aastore        
        //   572: dup            
        //   573: bipush          12
        //   575: getstatic       me/frep/vulcan/spigot/Vulcan_D.RESPAWN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   578: aastore        
        //   579: dup            
        //   580: bipush          13
        //   582: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST_RAN_OUT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   585: aastore        
        //   586: dup            
        //   587: bipush          14
        //   589: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   592: aastore        
        //   593: dup            
        //   594: bipush          15
        //   596: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   599: aastore        
        //   600: dup            
        //   601: bipush          16
        //   603: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   606: aastore        
        //   607: dup            
        //   608: bipush          17
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   613: aastore        
        //   614: dup            
        //   615: bipush          18
        //   617: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   620: aastore        
        //   621: dup            
        //   622: bipush          19
        //   624: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   627: aastore        
        //   628: dup            
        //   629: bipush          20
        //   631: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   634: aastore        
        //   635: dup            
        //   636: bipush          21
        //   638: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   641: aastore        
        //   642: dup            
        //   643: bipush          22
        //   645: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   648: aastore        
        //   649: dup            
        //   650: bipush          23
        //   652: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   655: aastore        
        //   656: dup            
        //   657: bipush          24
        //   659: getstatic       me/frep/vulcan/spigot/Vulcan_D.TURTLE_EGG:Lme/frep/vulcan/spigot/Vulcan_D;
        //   662: aastore        
        //   663: dup            
        //   664: bipush          25
        //   666: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   669: aastore        
        //   670: dup            
        //   671: bipush          26
        //   673: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   676: aastore        
        //   677: dup            
        //   678: bipush          27
        //   680: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE_GATE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   683: aastore        
        //   684: dup            
        //   685: bipush          28
        //   687: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   690: aastore        
        //   691: dup            
        //   692: bipush          29
        //   694: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   697: aastore        
        //   698: dup            
        //   699: bipush          30
        //   701: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   704: aastore        
        //   705: dup            
        //   706: bipush          31
        //   708: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   711: aastore        
        //   712: dup            
        //   713: bipush          32
        //   715: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   718: aastore        
        //   719: dup            
        //   720: bipush          33
        //   722: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   725: aastore        
        //   726: dup            
        //   727: bipush          34
        //   729: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   732: aastore        
        //   733: dup            
        //   734: bipush          35
        //   736: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   739: aastore        
        //   740: dup            
        //   741: bipush          36
        //   743: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   746: aastore        
        //   747: dup            
        //   748: bipush          37
        //   750: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   753: aastore        
        //   754: lload           9
        //   756: iconst_2       
        //   757: anewarray       Ljava/lang/Object;
        //   760: dup_x2         
        //   761: dup_x2         
        //   762: pop            
        //   763: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   766: iconst_1       
        //   767: swap           
        //   768: aastore        
        //   769: dup_x1         
        //   770: swap           
        //   771: iconst_0       
        //   772: swap           
        //   773: aastore        
        //   774: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_H:([Ljava/lang/Object;)Z
        //   777: istore          25
        //   779: aload_0        
        //   780: iconst_1       
        //   781: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   784: dup            
        //   785: iconst_0       
        //   786: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   789: aastore        
        //   790: lload           9
        //   792: iconst_2       
        //   793: anewarray       Ljava/lang/Object;
        //   796: dup_x2         
        //   797: dup_x2         
        //   798: pop            
        //   799: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   802: iconst_1       
        //   803: swap           
        //   804: aastore        
        //   805: dup_x1         
        //   806: swap           
        //   807: iconst_0       
        //   808: swap           
        //   809: aastore        
        //   810: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_H:([Ljava/lang/Object;)Z
        //   813: istore          26
        //   815: ldc2_w          0.41999998688697815
        //   818: dstore          27
        //   820: aload_0        
        //   821: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   824: iconst_0       
        //   825: anewarray       Ljava/lang/Object;
        //   828: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   831: iconst_0       
        //   832: anewarray       Ljava/lang/Object;
        //   835: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   838: aload           13
        //   840: lload_3        
        //   841: lconst_0       
        //   842: lcmp           
        //   843: iflt            908
        //   846: ifnonnull       906
        //   849: ifle            888
        //   852: goto            859
        //   855: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   858: athrow         
        //   859: dload           27
        //   861: aload_0        
        //   862: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   865: iconst_0       
        //   866: anewarray       Ljava/lang/Object;
        //   869: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   872: iconst_0       
        //   873: anewarray       Ljava/lang/Object;
        //   876: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   879: i2f            
        //   880: ldc_w           1.25
        //   883: fmul           
        //   884: f2d            
        //   885: dadd           
        //   886: dstore          27
        //   888: aload_0        
        //   889: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   892: iconst_0       
        //   893: anewarray       Ljava/lang/Object;
        //   896: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   899: iconst_0       
        //   900: anewarray       Ljava/lang/Object;
        //   903: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //   906: aload           13
        //   908: ifnonnull       998
        //   911: ifeq            996
        //   914: goto            921
        //   917: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   920: athrow         
        //   921: aload_0        
        //   922: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   925: iconst_0       
        //   926: anewarray       Ljava/lang/Object;
        //   929: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   932: iconst_0       
        //   933: anewarray       Ljava/lang/Object;
        //   936: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   939: aload           13
        //   941: lload_3        
        //   942: lconst_0       
        //   943: lcmp           
        //   944: iflt            1000
        //   947: ifnonnull       998
        //   950: goto            957
        //   953: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   956: athrow         
        //   957: ifle            996
        //   960: goto            967
        //   963: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   966: athrow         
        //   967: dload           27
        //   969: aload_0        
        //   970: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   973: iconst_0       
        //   974: anewarray       Ljava/lang/Object;
        //   977: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   980: iconst_0       
        //   981: anewarray       Ljava/lang/Object;
        //   984: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   987: i2f            
        //   988: ldc_w           1.25
        //   991: fmul           
        //   992: f2d            
        //   993: dadd           
        //   994: dstore          27
        //   996: iload           26
        //   998: aload           13
        //  1000: ifnonnull       1045
        //  1003: ifeq            1021
        //  1006: goto            1013
        //  1009: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1012: athrow         
        //  1013: dload           27
        //  1015: ldc2_w          0.4000000059604645
        //  1018: dadd           
        //  1019: dstore          27
        //  1021: dload           27
        //  1023: lload_3        
        //  1024: lconst_0       
        //  1025: lcmp           
        //  1026: iflt            1058
        //  1029: ldc2_w          0.42
        //  1032: aload           13
        //  1034: ifnonnull       1057
        //  1037: dcmpg          
        //  1038: goto            1045
        //  1041: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1044: athrow         
        //  1045: ifge            1053
        //  1048: ldc2_w          0.42
        //  1051: dstore          27
        //  1053: dload           23
        //  1055: dload           27
        //  1057: dsub           
        //  1058: dstore          29
        //  1060: iload           14
        //  1062: bipush          20
        //  1064: aload           13
        //  1066: lload_3        
        //  1067: lconst_0       
        //  1068: lcmp           
        //  1069: iflt            1339
        //  1072: ifnonnull       1337
        //  1075: if_icmpge       1326
        //  1078: goto            1085
        //  1081: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1084: athrow         
        //  1085: dload           23
        //  1087: dload           27
        //  1089: dcmpl          
        //  1090: aload           13
        //  1092: lload_3        
        //  1093: lconst_0       
        //  1094: lcmp           
        //  1095: iflt            1128
        //  1098: ifnonnull       1120
        //  1101: goto            1108
        //  1104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1107: athrow         
        //  1108: ifle            1306
        //  1111: goto            1118
        //  1114: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1117: athrow         
        //  1118: iload           25
        //  1120: lload_3        
        //  1121: lconst_0       
        //  1122: lcmp           
        //  1123: iflt            1190
        //  1126: aload           13
        //  1128: ifnonnull       1190
        //  1131: ifne            1306
        //  1134: goto            1141
        //  1137: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1140: athrow         
        //  1141: aload_0        
        //  1142: aload           13
        //  1144: lload_3        
        //  1145: lconst_0       
        //  1146: lcmp           
        //  1147: ifle            1292
        //  1150: ifnonnull       1223
        //  1153: goto            1160
        //  1156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1159: athrow         
        //  1160: lload           11
        //  1162: iconst_1       
        //  1163: anewarray       Ljava/lang/Object;
        //  1166: dup_x2         
        //  1167: dup_x2         
        //  1168: pop            
        //  1169: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1172: iconst_0       
        //  1173: swap           
        //  1174: aastore        
        //  1175: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  1178: aload_0        
        //  1179: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  1182: dcmpl          
        //  1183: goto            1190
        //  1186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1189: athrow         
        //  1190: lload_3        
        //  1191: lconst_0       
        //  1192: lcmp           
        //  1193: ifle            1205
        //  1196: ifgt            1215
        //  1199: dload           29
        //  1201: ldc2_w          5.0
        //  1204: dcmpl          
        //  1205: ifle            3121
        //  1208: goto            1215
        //  1211: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1214: athrow         
        //  1215: aload_0        
        //  1216: goto            1223
        //  1219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1222: athrow         
        //  1223: new             Ljava/lang/StringBuilder;
        //  1226: dup            
        //  1227: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1230: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1233: iconst_4       
        //  1234: aaload         
        //  1235: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1238: dload           23
        //  1240: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1243: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1246: iconst_0       
        //  1247: aaload         
        //  1248: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1251: dload           27
        //  1253: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1256: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1259: iconst_3       
        //  1260: aaload         
        //  1261: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1264: iload           14
        //  1266: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1269: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1272: lload           5
        //  1274: iconst_2       
        //  1275: anewarray       Ljava/lang/Object;
        //  1278: dup_x2         
        //  1279: dup_x2         
        //  1280: pop            
        //  1281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1284: iconst_1       
        //  1285: swap           
        //  1286: aastore        
        //  1287: dup_x1         
        //  1288: swap           
        //  1289: iconst_0       
        //  1290: swap           
        //  1291: aastore        
        //  1292: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  1295: aload           13
        //  1297: lload_3        
        //  1298: lconst_0       
        //  1299: lcmp           
        //  1300: iflt            1316
        //  1303: ifnull          3121
        //  1306: aload_0        
        //  1307: iconst_0       
        //  1308: anewarray       Ljava/lang/Object;
        //  1311: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  1314: aload           13
        //  1316: ifnull          3121
        //  1319: goto            1326
        //  1322: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1325: athrow         
        //  1326: iload           15
        //  1328: bipush          20
        //  1330: goto            1337
        //  1333: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1336: athrow         
        //  1337: aload           13
        //  1339: lload_3        
        //  1340: lconst_0       
        //  1341: lcmp           
        //  1342: iflt            1676
        //  1345: ifnonnull       1674
        //  1348: if_icmpge       1663
        //  1351: goto            1358
        //  1354: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1357: athrow         
        //  1358: dload           27
        //  1360: ldc2_w          0.3499999940395355
        //  1363: dadd           
        //  1364: dstore          27
        //  1366: iload           21
        //  1368: bipush          20
        //  1370: aload           13
        //  1372: ifnonnull       1415
        //  1375: if_icmpge       1393
        //  1378: goto            1385
        //  1381: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1384: athrow         
        //  1385: dload           27
        //  1387: ldc2_w          0.20000000298023224
        //  1390: dadd           
        //  1391: dstore          27
        //  1393: iload           22
        //  1395: aload           13
        //  1397: lload_3        
        //  1398: lconst_0       
        //  1399: lcmp           
        //  1400: ifle            1433
        //  1403: ifnonnull       1431
        //  1406: bipush          20
        //  1408: goto            1415
        //  1411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1414: athrow         
        //  1415: if_icmpge       1426
        //  1418: dload           27
        //  1420: ldc2_w          0.25
        //  1423: dadd           
        //  1424: dstore          27
        //  1426: dload           23
        //  1428: dload           27
        //  1430: dcmpl          
        //  1431: aload           13
        //  1433: lload_3        
        //  1434: lconst_0       
        //  1435: lcmp           
        //  1436: iflt            1462
        //  1439: ifnonnull       1454
        //  1442: ifle            1643
        //  1445: goto            1452
        //  1448: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1451: athrow         
        //  1452: iload           25
        //  1454: lload_3        
        //  1455: lconst_0       
        //  1456: lcmp           
        //  1457: ifle            1524
        //  1460: aload           13
        //  1462: ifnonnull       1524
        //  1465: ifne            1643
        //  1468: goto            1475
        //  1471: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1474: athrow         
        //  1475: aload_0        
        //  1476: aload           13
        //  1478: lload_3        
        //  1479: lconst_0       
        //  1480: lcmp           
        //  1481: ifle            1629
        //  1484: ifnonnull       1557
        //  1487: goto            1494
        //  1490: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1493: athrow         
        //  1494: lload           11
        //  1496: iconst_1       
        //  1497: anewarray       Ljava/lang/Object;
        //  1500: dup_x2         
        //  1501: dup_x2         
        //  1502: pop            
        //  1503: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1506: iconst_0       
        //  1507: swap           
        //  1508: aastore        
        //  1509: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  1512: aload_0        
        //  1513: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  1516: dcmpl          
        //  1517: goto            1524
        //  1520: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1523: athrow         
        //  1524: lload_3        
        //  1525: lconst_0       
        //  1526: lcmp           
        //  1527: ifle            1539
        //  1530: ifgt            1549
        //  1533: dload           29
        //  1535: ldc2_w          5.0
        //  1538: dcmpl          
        //  1539: ifle            3121
        //  1542: goto            1549
        //  1545: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1548: athrow         
        //  1549: aload_0        
        //  1550: goto            1557
        //  1553: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1556: athrow         
        //  1557: new             Ljava/lang/StringBuilder;
        //  1560: dup            
        //  1561: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1564: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1567: bipush          7
        //  1569: aaload         
        //  1570: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1573: dload           23
        //  1575: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1578: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1581: bipush          10
        //  1583: aaload         
        //  1584: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1587: dload           27
        //  1589: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1592: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1595: bipush          12
        //  1597: aaload         
        //  1598: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1601: iload           15
        //  1603: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1606: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1609: lload           5
        //  1611: iconst_2       
        //  1612: anewarray       Ljava/lang/Object;
        //  1615: dup_x2         
        //  1616: dup_x2         
        //  1617: pop            
        //  1618: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1621: iconst_1       
        //  1622: swap           
        //  1623: aastore        
        //  1624: dup_x1         
        //  1625: swap           
        //  1626: iconst_0       
        //  1627: swap           
        //  1628: aastore        
        //  1629: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  1632: aload           13
        //  1634: lload_3        
        //  1635: lconst_0       
        //  1636: lcmp           
        //  1637: iflt            1653
        //  1640: ifnull          3121
        //  1643: aload_0        
        //  1644: iconst_0       
        //  1645: anewarray       Ljava/lang/Object;
        //  1648: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  1651: aload           13
        //  1653: ifnull          3121
        //  1656: goto            1663
        //  1659: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1662: athrow         
        //  1663: iload           16
        //  1665: bipush          20
        //  1667: goto            1674
        //  1670: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1673: athrow         
        //  1674: aload           13
        //  1676: lload_3        
        //  1677: lconst_0       
        //  1678: lcmp           
        //  1679: iflt            1951
        //  1682: ifnonnull       1949
        //  1685: if_icmpge       1938
        //  1688: goto            1695
        //  1691: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1694: athrow         
        //  1695: dload           23
        //  1697: dload           27
        //  1699: dcmpl          
        //  1700: aload           13
        //  1702: lload_3        
        //  1703: lconst_0       
        //  1704: lcmp           
        //  1705: iflt            1738
        //  1708: ifnonnull       1730
        //  1711: goto            1718
        //  1714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1717: athrow         
        //  1718: ifle            1918
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: iload           25
        //  1730: lload_3        
        //  1731: lconst_0       
        //  1732: lcmp           
        //  1733: iflt            1800
        //  1736: aload           13
        //  1738: ifnonnull       1800
        //  1741: ifne            1918
        //  1744: goto            1751
        //  1747: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1750: athrow         
        //  1751: aload_0        
        //  1752: aload           13
        //  1754: lload_3        
        //  1755: lconst_0       
        //  1756: lcmp           
        //  1757: ifle            1904
        //  1760: ifnonnull       1833
        //  1763: goto            1770
        //  1766: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1769: athrow         
        //  1770: lload           11
        //  1772: iconst_1       
        //  1773: anewarray       Ljava/lang/Object;
        //  1776: dup_x2         
        //  1777: dup_x2         
        //  1778: pop            
        //  1779: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1782: iconst_0       
        //  1783: swap           
        //  1784: aastore        
        //  1785: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  1788: aload_0        
        //  1789: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  1792: dcmpl          
        //  1793: goto            1800
        //  1796: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1799: athrow         
        //  1800: lload_3        
        //  1801: lconst_0       
        //  1802: lcmp           
        //  1803: ifle            1815
        //  1806: ifgt            1825
        //  1809: dload           29
        //  1811: ldc2_w          5.0
        //  1814: dcmpl          
        //  1815: ifle            3121
        //  1818: goto            1825
        //  1821: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1824: athrow         
        //  1825: aload_0        
        //  1826: goto            1833
        //  1829: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1832: athrow         
        //  1833: new             Ljava/lang/StringBuilder;
        //  1836: dup            
        //  1837: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1840: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1843: bipush          11
        //  1845: aaload         
        //  1846: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1849: dload           23
        //  1851: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1854: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1857: bipush          10
        //  1859: aaload         
        //  1860: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1863: dload           27
        //  1865: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1868: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  1871: iconst_1       
        //  1872: aaload         
        //  1873: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1876: iload           16
        //  1878: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1881: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1884: lload           5
        //  1886: iconst_2       
        //  1887: anewarray       Ljava/lang/Object;
        //  1890: dup_x2         
        //  1891: dup_x2         
        //  1892: pop            
        //  1893: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1896: iconst_1       
        //  1897: swap           
        //  1898: aastore        
        //  1899: dup_x1         
        //  1900: swap           
        //  1901: iconst_0       
        //  1902: swap           
        //  1903: aastore        
        //  1904: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  1907: aload           13
        //  1909: lload_3        
        //  1910: lconst_0       
        //  1911: lcmp           
        //  1912: ifle            1928
        //  1915: ifnull          3121
        //  1918: aload_0        
        //  1919: iconst_0       
        //  1920: anewarray       Ljava/lang/Object;
        //  1923: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  1926: aload           13
        //  1928: ifnull          3121
        //  1931: goto            1938
        //  1934: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1937: athrow         
        //  1938: iload           17
        //  1940: bipush          20
        //  1942: goto            1949
        //  1945: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1948: athrow         
        //  1949: aload           13
        //  1951: lload_3        
        //  1952: lconst_0       
        //  1953: lcmp           
        //  1954: ifle            2226
        //  1957: ifnonnull       2224
        //  1960: if_icmpge       2213
        //  1963: goto            1970
        //  1966: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1969: athrow         
        //  1970: dload           23
        //  1972: dload           27
        //  1974: dcmpl          
        //  1975: aload           13
        //  1977: lload_3        
        //  1978: lconst_0       
        //  1979: lcmp           
        //  1980: iflt            2013
        //  1983: ifnonnull       2005
        //  1986: goto            1993
        //  1989: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1992: athrow         
        //  1993: ifle            2193
        //  1996: goto            2003
        //  1999: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2002: athrow         
        //  2003: iload           25
        //  2005: lload_3        
        //  2006: lconst_0       
        //  2007: lcmp           
        //  2008: iflt            2075
        //  2011: aload           13
        //  2013: ifnonnull       2075
        //  2016: ifne            2193
        //  2019: goto            2026
        //  2022: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2025: athrow         
        //  2026: aload_0        
        //  2027: aload           13
        //  2029: lload_3        
        //  2030: lconst_0       
        //  2031: lcmp           
        //  2032: ifle            2179
        //  2035: ifnonnull       2108
        //  2038: goto            2045
        //  2041: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2044: athrow         
        //  2045: lload           11
        //  2047: iconst_1       
        //  2048: anewarray       Ljava/lang/Object;
        //  2051: dup_x2         
        //  2052: dup_x2         
        //  2053: pop            
        //  2054: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2057: iconst_0       
        //  2058: swap           
        //  2059: aastore        
        //  2060: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  2063: aload_0        
        //  2064: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  2067: dcmpl          
        //  2068: goto            2075
        //  2071: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2074: athrow         
        //  2075: lload_3        
        //  2076: lconst_0       
        //  2077: lcmp           
        //  2078: ifle            2090
        //  2081: ifgt            2100
        //  2084: dload           29
        //  2086: ldc2_w          5.0
        //  2089: dcmpl          
        //  2090: ifle            3121
        //  2093: goto            2100
        //  2096: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2099: athrow         
        //  2100: aload_0        
        //  2101: goto            2108
        //  2104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2107: athrow         
        //  2108: new             Ljava/lang/StringBuilder;
        //  2111: dup            
        //  2112: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2115: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2118: iconst_5       
        //  2119: aaload         
        //  2120: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2123: dload           23
        //  2125: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2128: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2131: bipush          10
        //  2133: aaload         
        //  2134: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2137: dload           27
        //  2139: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2142: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2145: bipush          12
        //  2147: aaload         
        //  2148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2151: iload           17
        //  2153: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2156: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2159: lload           5
        //  2161: iconst_2       
        //  2162: anewarray       Ljava/lang/Object;
        //  2165: dup_x2         
        //  2166: dup_x2         
        //  2167: pop            
        //  2168: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2171: iconst_1       
        //  2172: swap           
        //  2173: aastore        
        //  2174: dup_x1         
        //  2175: swap           
        //  2176: iconst_0       
        //  2177: swap           
        //  2178: aastore        
        //  2179: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  2182: aload           13
        //  2184: lload_3        
        //  2185: lconst_0       
        //  2186: lcmp           
        //  2187: iflt            2203
        //  2190: ifnull          3121
        //  2193: aload_0        
        //  2194: iconst_0       
        //  2195: anewarray       Ljava/lang/Object;
        //  2198: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  2201: aload           13
        //  2203: ifnull          3121
        //  2206: goto            2213
        //  2209: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2212: athrow         
        //  2213: iload           18
        //  2215: bipush          20
        //  2217: goto            2224
        //  2220: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2223: athrow         
        //  2224: aload           13
        //  2226: lload_3        
        //  2227: lconst_0       
        //  2228: lcmp           
        //  2229: ifle            2508
        //  2232: ifnonnull       2500
        //  2235: if_icmpge       2489
        //  2238: goto            2245
        //  2241: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2244: athrow         
        //  2245: dload           23
        //  2247: dload           27
        //  2249: dcmpl          
        //  2250: aload           13
        //  2252: lload_3        
        //  2253: lconst_0       
        //  2254: lcmp           
        //  2255: ifle            2288
        //  2258: ifnonnull       2280
        //  2261: goto            2268
        //  2264: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2267: athrow         
        //  2268: ifle            2469
        //  2271: goto            2278
        //  2274: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2277: athrow         
        //  2278: iload           25
        //  2280: lload_3        
        //  2281: lconst_0       
        //  2282: lcmp           
        //  2283: iflt            2350
        //  2286: aload           13
        //  2288: ifnonnull       2350
        //  2291: ifne            2469
        //  2294: goto            2301
        //  2297: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2300: athrow         
        //  2301: aload_0        
        //  2302: aload           13
        //  2304: lload_3        
        //  2305: lconst_0       
        //  2306: lcmp           
        //  2307: ifle            2455
        //  2310: ifnonnull       2383
        //  2313: goto            2320
        //  2316: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2319: athrow         
        //  2320: lload           11
        //  2322: iconst_1       
        //  2323: anewarray       Ljava/lang/Object;
        //  2326: dup_x2         
        //  2327: dup_x2         
        //  2328: pop            
        //  2329: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2332: iconst_0       
        //  2333: swap           
        //  2334: aastore        
        //  2335: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  2338: aload_0        
        //  2339: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  2342: dcmpl          
        //  2343: goto            2350
        //  2346: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2349: athrow         
        //  2350: lload_3        
        //  2351: lconst_0       
        //  2352: lcmp           
        //  2353: ifle            2365
        //  2356: ifgt            2375
        //  2359: dload           29
        //  2361: ldc2_w          5.0
        //  2364: dcmpl          
        //  2365: ifle            3121
        //  2368: goto            2375
        //  2371: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2374: athrow         
        //  2375: aload_0        
        //  2376: goto            2383
        //  2379: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2382: athrow         
        //  2383: new             Ljava/lang/StringBuilder;
        //  2386: dup            
        //  2387: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2390: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2393: bipush          6
        //  2395: aaload         
        //  2396: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2399: dload           23
        //  2401: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2404: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2407: bipush          10
        //  2409: aaload         
        //  2410: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2413: dload           27
        //  2415: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2418: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2421: bipush          12
        //  2423: aaload         
        //  2424: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2427: iload           18
        //  2429: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2432: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2435: lload           5
        //  2437: iconst_2       
        //  2438: anewarray       Ljava/lang/Object;
        //  2441: dup_x2         
        //  2442: dup_x2         
        //  2443: pop            
        //  2444: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2447: iconst_1       
        //  2448: swap           
        //  2449: aastore        
        //  2450: dup_x1         
        //  2451: swap           
        //  2452: iconst_0       
        //  2453: swap           
        //  2454: aastore        
        //  2455: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  2458: aload           13
        //  2460: lload_3        
        //  2461: lconst_0       
        //  2462: lcmp           
        //  2463: ifle            2479
        //  2466: ifnull          3121
        //  2469: aload_0        
        //  2470: iconst_0       
        //  2471: anewarray       Ljava/lang/Object;
        //  2474: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  2477: aload           13
        //  2479: ifnull          3121
        //  2482: goto            2489
        //  2485: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2488: athrow         
        //  2489: iload           19
        //  2491: bipush          20
        //  2493: goto            2500
        //  2496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2499: athrow         
        //  2500: lload_3        
        //  2501: lconst_0       
        //  2502: lcmp           
        //  2503: ifle            2879
        //  2506: aload           13
        //  2508: ifnonnull       2879
        //  2511: if_icmpge       2850
        //  2514: goto            2521
        //  2517: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2520: athrow         
        //  2521: aload_0        
        //  2522: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2525: iconst_0       
        //  2526: anewarray       Ljava/lang/Object;
        //  2529: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2532: iconst_0       
        //  2533: anewarray       Ljava/lang/Object;
        //  2536: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_l:([Ljava/lang/Object;)I
        //  2539: aload           13
        //  2541: ifnonnull       2571
        //  2544: goto            2551
        //  2547: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2550: athrow         
        //  2551: bipush          100
        //  2553: if_icmpge       2574
        //  2556: goto            2563
        //  2559: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2562: athrow         
        //  2563: iconst_1       
        //  2564: goto            2571
        //  2567: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2570: athrow         
        //  2571: goto            2575
        //  2574: iconst_0       
        //  2575: istore          31
        //  2577: dload           27
        //  2579: ldc2_w          0.02
        //  2582: dadd           
        //  2583: dstore          27
        //  2585: dload           23
        //  2587: dload           27
        //  2589: dcmpl          
        //  2590: aload           13
        //  2592: lload_3        
        //  2593: lconst_0       
        //  2594: lcmp           
        //  2595: ifle            2615
        //  2598: ifnonnull       2613
        //  2601: ifle            2824
        //  2604: goto            2611
        //  2607: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2610: athrow         
        //  2611: iload           25
        //  2613: aload           13
        //  2615: lload_3        
        //  2616: lconst_0       
        //  2617: lcmp           
        //  2618: iflt            2644
        //  2621: ifnonnull       2636
        //  2624: ifne            2824
        //  2627: goto            2634
        //  2630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2633: athrow         
        //  2634: iload           31
        //  2636: lload_3        
        //  2637: lconst_0       
        //  2638: lcmp           
        //  2639: ifle            2706
        //  2642: aload           13
        //  2644: ifnonnull       2706
        //  2647: ifne            2824
        //  2650: goto            2657
        //  2653: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2656: athrow         
        //  2657: aload_0        
        //  2658: aload           13
        //  2660: lload_3        
        //  2661: lconst_0       
        //  2662: lcmp           
        //  2663: ifle            2810
        //  2666: ifnonnull       2739
        //  2669: goto            2676
        //  2672: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2675: athrow         
        //  2676: lload           11
        //  2678: iconst_1       
        //  2679: anewarray       Ljava/lang/Object;
        //  2682: dup_x2         
        //  2683: dup_x2         
        //  2684: pop            
        //  2685: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2688: iconst_0       
        //  2689: swap           
        //  2690: aastore        
        //  2691: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  2694: aload_0        
        //  2695: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  2698: dcmpl          
        //  2699: goto            2706
        //  2702: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2705: athrow         
        //  2706: lload_3        
        //  2707: lconst_0       
        //  2708: lcmp           
        //  2709: iflt            2721
        //  2712: ifgt            2731
        //  2715: dload           29
        //  2717: ldc2_w          5.0
        //  2720: dcmpl          
        //  2721: ifle            2839
        //  2724: goto            2731
        //  2727: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2730: athrow         
        //  2731: aload_0        
        //  2732: goto            2739
        //  2735: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2738: athrow         
        //  2739: new             Ljava/lang/StringBuilder;
        //  2742: dup            
        //  2743: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2746: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2749: iconst_2       
        //  2750: aaload         
        //  2751: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2754: dload           23
        //  2756: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2759: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2762: bipush          10
        //  2764: aaload         
        //  2765: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2768: dload           27
        //  2770: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2773: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  2776: bipush          12
        //  2778: aaload         
        //  2779: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2782: iload           19
        //  2784: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2787: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2790: lload           5
        //  2792: iconst_2       
        //  2793: anewarray       Ljava/lang/Object;
        //  2796: dup_x2         
        //  2797: dup_x2         
        //  2798: pop            
        //  2799: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2802: iconst_1       
        //  2803: swap           
        //  2804: aastore        
        //  2805: dup_x1         
        //  2806: swap           
        //  2807: iconst_0       
        //  2808: swap           
        //  2809: aastore        
        //  2810: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  2813: aload           13
        //  2815: lload_3        
        //  2816: lconst_0       
        //  2817: lcmp           
        //  2818: ifle            2847
        //  2821: ifnull          2839
        //  2824: aload_0        
        //  2825: iconst_0       
        //  2826: anewarray       Ljava/lang/Object;
        //  2829: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  2832: goto            2839
        //  2835: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2838: athrow         
        //  2839: lload_3        
        //  2840: lconst_0       
        //  2841: lcmp           
        //  2842: ifle            2850
        //  2845: aload           13
        //  2847: ifnull          3121
        //  2850: iload           20
        //  2852: aload           13
        //  2854: lload_3        
        //  2855: lconst_0       
        //  2856: lcmp           
        //  2857: iflt            2896
        //  2860: ifnonnull       2894
        //  2863: goto            2870
        //  2866: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2869: athrow         
        //  2870: bipush          20
        //  2872: goto            2879
        //  2875: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2878: athrow         
        //  2879: if_icmpge       3121
        //  2882: dload           23
        //  2884: dload           27
        //  2886: dcmpl          
        //  2887: goto            2894
        //  2890: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2893: athrow         
        //  2894: aload           13
        //  2896: lload_3        
        //  2897: lconst_0       
        //  2898: lcmp           
        //  2899: ifle            2925
        //  2902: ifnonnull       2917
        //  2905: ifle            3106
        //  2908: goto            2915
        //  2911: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2914: athrow         
        //  2915: iload           25
        //  2917: lload_3        
        //  2918: lconst_0       
        //  2919: lcmp           
        //  2920: ifle            2987
        //  2923: aload           13
        //  2925: ifnonnull       2987
        //  2928: ifne            3106
        //  2931: goto            2938
        //  2934: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2937: athrow         
        //  2938: aload_0        
        //  2939: aload           13
        //  2941: lload_3        
        //  2942: lconst_0       
        //  2943: lcmp           
        //  2944: ifle            3092
        //  2947: ifnonnull       3020
        //  2950: goto            2957
        //  2953: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2956: athrow         
        //  2957: lload           11
        //  2959: iconst_1       
        //  2960: anewarray       Ljava/lang/Object;
        //  2963: dup_x2         
        //  2964: dup_x2         
        //  2965: pop            
        //  2966: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2969: iconst_0       
        //  2970: swap           
        //  2971: aastore        
        //  2972: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_p:([Ljava/lang/Object;)D
        //  2975: aload_0        
        //  2976: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_A:D
        //  2979: dcmpl          
        //  2980: goto            2987
        //  2983: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2986: athrow         
        //  2987: lload_3        
        //  2988: lconst_0       
        //  2989: lcmp           
        //  2990: ifle            3002
        //  2993: ifgt            3012
        //  2996: dload           29
        //  2998: ldc2_w          5.0
        //  3001: dcmpl          
        //  3002: ifle            3121
        //  3005: goto            3012
        //  3008: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3011: athrow         
        //  3012: aload_0        
        //  3013: goto            3020
        //  3016: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3019: athrow         
        //  3020: new             Ljava/lang/StringBuilder;
        //  3023: dup            
        //  3024: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3027: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  3030: bipush          9
        //  3032: aaload         
        //  3033: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3036: dload           23
        //  3038: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3041: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  3044: bipush          10
        //  3046: aaload         
        //  3047: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3050: dload           27
        //  3052: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3055: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.b:[Ljava/lang/String;
        //  3058: bipush          12
        //  3060: aaload         
        //  3061: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3064: iload           20
        //  3066: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3069: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3072: lload           5
        //  3074: iconst_2       
        //  3075: anewarray       Ljava/lang/Object;
        //  3078: dup_x2         
        //  3079: dup_x2         
        //  3080: pop            
        //  3081: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3084: iconst_1       
        //  3085: swap           
        //  3086: aastore        
        //  3087: dup_x1         
        //  3088: swap           
        //  3089: iconst_0       
        //  3090: swap           
        //  3091: aastore        
        //  3092: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_s:([Ljava/lang/Object;)V
        //  3095: lload_3        
        //  3096: lconst_0       
        //  3097: lcmp           
        //  3098: ifle            3114
        //  3101: aload           13
        //  3103: ifnull          3121
        //  3106: aload_0        
        //  3107: iconst_0       
        //  3108: anewarray       Ljava/lang/Object;
        //  3111: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.Vulcan_f:([Ljava/lang/Object;)V
        //  3114: goto            3121
        //  3117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3120: athrow         
        //  3121: return         
        //    StackMapTable: 00 FB FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 58 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 4E 07 00 18 03 00 51 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 50 07 00 18 03 40 07 00 18 03 51 01 FF 00 01 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 5D 07 00 18 03 FF 00 0E 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 02 07 00 5A 07 00 3A 42 01 FF 02 24 00 16 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 00 01 07 00 18 03 1C 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 5F 07 00 18 43 01 45 07 00 18 03 1C 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 00 02 01 07 00 3B 48 07 00 18 03 07 53 07 00 18 43 01 07 FF 00 03 00 16 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 00 02 03 03 40 03 FF 00 16 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 01 07 00 18 03 52 07 00 18 43 01 45 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 44 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 49 07 00 3B 45 07 00 18 03 46 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 03 01 01 07 00 3B 4E 07 00 18 03 56 07 00 18 03 07 51 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 0A 44 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 47 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 49 07 00 3B 45 07 00 18 03 46 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 03 01 01 07 00 3B 4E 07 00 18 03 52 07 00 18 43 01 45 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 46 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 49 07 00 3B 45 07 00 18 03 46 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 03 01 01 07 00 3B 4E 07 00 18 03 52 07 00 18 43 01 45 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 46 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 49 07 00 3B 45 07 00 18 03 46 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 03 01 01 07 00 3B 4E 07 00 18 03 52 07 00 18 43 01 45 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 47 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 49 07 00 3B 45 07 00 18 03 46 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 03 01 01 07 00 3B 48 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 1F 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 46 00 18 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 01 00 02 07 00 02 07 00 3A 0D 4A 07 00 18 03 47 07 00 3B FA 00 02 4F 07 00 18 43 01 44 07 00 18 FF 00 03 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 01 4A 07 00 18 43 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 4E 01 45 07 00 18 03 43 07 00 18 43 07 00 02 FF 00 47 00 17 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 01 01 01 01 01 01 01 01 01 03 01 01 03 03 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    117    120    124    Ljava/lang/RuntimeException;
        //  114    146    149    153    Ljava/lang/RuntimeException;
        //  153    167    170    174    Ljava/lang/RuntimeException;
        //  193    209    212    216    Ljava/lang/RuntimeException;
        //  204    217    217    221    Ljava/lang/RuntimeException;
        //  239    247    250    254    Ljava/lang/RuntimeException;
        //  244    281    284    288    Ljava/lang/RuntimeException;
        //  820    852    855    859    Ljava/lang/RuntimeException;
        //  906    914    917    921    Ljava/lang/RuntimeException;
        //  911    950    953    957    Ljava/lang/RuntimeException;
        //  921    960    963    967    Ljava/lang/RuntimeException;
        //  998    1006   1009   1013   Ljava/lang/RuntimeException;
        //  1021   1038   1041   1045   Ljava/lang/RuntimeException;
        //  1060   1078   1081   1085   Ljava/lang/RuntimeException;
        //  1075   1101   1104   1108   Ljava/lang/RuntimeException;
        //  1085   1111   1114   1118   Ljava/lang/RuntimeException;
        //  1120   1134   1137   1141   Ljava/lang/RuntimeException;
        //  1131   1153   1156   1160   Ljava/lang/RuntimeException;
        //  1141   1183   1186   1190   Ljava/lang/RuntimeException;
        //  1190   1208   1211   1215   Ljava/lang/RuntimeException;
        //  1199   1216   1219   1223   Ljava/lang/RuntimeException;
        //  1223   1319   1322   1326   Ljava/lang/RuntimeException;
        //  1306   1330   1333   1337   Ljava/lang/RuntimeException;
        //  1337   1351   1354   1358   Ljava/lang/RuntimeException;
        //  1366   1378   1381   1385   Ljava/lang/RuntimeException;
        //  1393   1408   1411   1415   Ljava/lang/RuntimeException;
        //  1431   1445   1448   1452   Ljava/lang/RuntimeException;
        //  1454   1468   1471   1475   Ljava/lang/RuntimeException;
        //  1465   1487   1490   1494   Ljava/lang/RuntimeException;
        //  1475   1517   1520   1524   Ljava/lang/RuntimeException;
        //  1524   1542   1545   1549   Ljava/lang/RuntimeException;
        //  1533   1550   1553   1557   Ljava/lang/RuntimeException;
        //  1557   1656   1659   1663   Ljava/lang/RuntimeException;
        //  1643   1667   1670   1674   Ljava/lang/RuntimeException;
        //  1674   1688   1691   1695   Ljava/lang/RuntimeException;
        //  1685   1711   1714   1718   Ljava/lang/RuntimeException;
        //  1695   1721   1724   1728   Ljava/lang/RuntimeException;
        //  1730   1744   1747   1751   Ljava/lang/RuntimeException;
        //  1741   1763   1766   1770   Ljava/lang/RuntimeException;
        //  1751   1793   1796   1800   Ljava/lang/RuntimeException;
        //  1800   1818   1821   1825   Ljava/lang/RuntimeException;
        //  1809   1826   1829   1833   Ljava/lang/RuntimeException;
        //  1833   1931   1934   1938   Ljava/lang/RuntimeException;
        //  1918   1942   1945   1949   Ljava/lang/RuntimeException;
        //  1949   1963   1966   1970   Ljava/lang/RuntimeException;
        //  1960   1986   1989   1993   Ljava/lang/RuntimeException;
        //  1970   1996   1999   2003   Ljava/lang/RuntimeException;
        //  2005   2019   2022   2026   Ljava/lang/RuntimeException;
        //  2016   2038   2041   2045   Ljava/lang/RuntimeException;
        //  2026   2068   2071   2075   Ljava/lang/RuntimeException;
        //  2075   2093   2096   2100   Ljava/lang/RuntimeException;
        //  2084   2101   2104   2108   Ljava/lang/RuntimeException;
        //  2108   2206   2209   2213   Ljava/lang/RuntimeException;
        //  2193   2217   2220   2224   Ljava/lang/RuntimeException;
        //  2224   2238   2241   2245   Ljava/lang/RuntimeException;
        //  2235   2261   2264   2268   Ljava/lang/RuntimeException;
        //  2245   2271   2274   2278   Ljava/lang/RuntimeException;
        //  2280   2294   2297   2301   Ljava/lang/RuntimeException;
        //  2291   2313   2316   2320   Ljava/lang/RuntimeException;
        //  2301   2343   2346   2350   Ljava/lang/RuntimeException;
        //  2350   2368   2371   2375   Ljava/lang/RuntimeException;
        //  2359   2376   2379   2383   Ljava/lang/RuntimeException;
        //  2383   2482   2485   2489   Ljava/lang/RuntimeException;
        //  2469   2493   2496   2500   Ljava/lang/RuntimeException;
        //  2500   2514   2517   2521   Ljava/lang/RuntimeException;
        //  2511   2544   2547   2551   Ljava/lang/RuntimeException;
        //  2521   2556   2559   2563   Ljava/lang/RuntimeException;
        //  2551   2564   2567   2571   Ljava/lang/RuntimeException;
        //  2585   2604   2607   2611   Ljava/lang/RuntimeException;
        //  2613   2627   2630   2634   Ljava/lang/RuntimeException;
        //  2636   2650   2653   2657   Ljava/lang/RuntimeException;
        //  2647   2669   2672   2676   Ljava/lang/RuntimeException;
        //  2657   2699   2702   2706   Ljava/lang/RuntimeException;
        //  2706   2724   2727   2731   Ljava/lang/RuntimeException;
        //  2715   2732   2735   2739   Ljava/lang/RuntimeException;
        //  2739   2832   2835   2839   Ljava/lang/RuntimeException;
        //  2839   2863   2866   2870   Ljava/lang/RuntimeException;
        //  2850   2872   2875   2879   Ljava/lang/RuntimeException;
        //  2879   2887   2890   2894   Ljava/lang/RuntimeException;
        //  2894   2908   2911   2915   Ljava/lang/RuntimeException;
        //  2917   2931   2934   2938   Ljava/lang/RuntimeException;
        //  2928   2950   2953   2957   Ljava/lang/RuntimeException;
        //  2938   2980   2983   2987   Ljava/lang/RuntimeException;
        //  2987   3005   3008   3012   Ljava/lang/RuntimeException;
        //  2996   3013   3016   3020   Ljava/lang/RuntimeException;
        //  3020   3114   3117   3121   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0921:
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
        final String[] b2 = new String[13];
        int n = 0;
        String s;
        int n2 = (s = "\u0000r7C%\u0006\u0000k?Xs_\u0014{O$TrI2Tv:^E\f5Es\"ZA\u0011\u0007\u0000k?Xs_l\u000e{Y?I}qqDz:Oyul\u0015{Y7Wt\f\u0015Ar7\\}qqDz:Oyul\u000f{R7\\qO\f\u0000{3WlM\b\u001d\u0010{^\"OyO:}?2^tX0y\"\ftw$ToB\u0013Y]9Hk\u000f{R7\\qO\f\u0000{3WlM\b\u001d\u0005\u0000r7C%").length();
        int n3 = 5;
        int n4 = -1;
    Label_0023:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 48));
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
                                    case 0 -> 16;
                                    case 1 -> 47;
                                    case 2 -> 102;
                                    case 3 -> 11;
                                    case 4 -> 40;
                                    case 5 -> 28;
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
                            n2 = (s = "%\ri\u0013'//\u001a$d\u0011'+2\u0007^5a\u0006-\u00012").length();
                            n3 = 14;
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
                    n5 = (n6 = (n7 = (n8 = 110)));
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
