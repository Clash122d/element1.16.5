// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'B', complexType = "Inverse", description = "Repeated vertical motions.")
public class MotionB extends AbstractCheck
{
    private static final String b;
    
    public MotionB(final Vulcan_eR vulcan_eR) {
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
        //    75: ifnonnull       115
        //    78: ifeq            819
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: aload           13
        //    91: ifnonnull       119
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_i:([Ljava/lang/Object;)Z
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: ifne            819
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   136: dstore          14
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //   156: dstore          16
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_L:([Ljava/lang/Object;)I
        //   176: aload           13
        //   178: ifnonnull       201
        //   181: bipush          50
        //   183: if_icmpge       204
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: iconst_1       
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: goto            205
        //   204: iconst_0       
        //   205: istore          18
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   211: iconst_0       
        //   212: anewarray       Ljava/lang/Object;
        //   215: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)Z
        //   225: aload           13
        //   227: ifnonnull       281
        //   230: ifne            280
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   244: iconst_0       
        //   245: anewarray       Ljava/lang/Object;
        //   248: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yc:([Ljava/lang/Object;)Z
        //   258: aload           13
        //   260: ifnonnull       281
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: ifeq            284
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: iconst_1       
        //   281: goto            285
        //   284: iconst_0       
        //   285: istore          19
        //   287: aload_0        
        //   288: bipush          34
        //   290: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   293: dup            
        //   294: iconst_0       
        //   295: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   298: aastore        
        //   299: dup            
        //   300: iconst_1       
        //   301: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   304: aastore        
        //   305: dup            
        //   306: iconst_2       
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   310: aastore        
        //   311: dup            
        //   312: iconst_3       
        //   313: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   316: aastore        
        //   317: dup            
        //   318: iconst_4       
        //   319: getstatic       me/frep/vulcan/spigot/Vulcan_D.SIGN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   322: aastore        
        //   323: dup            
        //   324: iconst_5       
        //   325: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   328: aastore        
        //   329: dup            
        //   330: bipush          6
        //   332: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   335: aastore        
        //   336: dup            
        //   337: bipush          7
        //   339: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   342: aastore        
        //   343: dup            
        //   344: bipush          8
        //   346: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   349: aastore        
        //   350: dup            
        //   351: bipush          9
        //   353: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   356: aastore        
        //   357: dup            
        //   358: bipush          10
        //   360: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   363: aastore        
        //   364: dup            
        //   365: bipush          11
        //   367: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   370: aastore        
        //   371: dup            
        //   372: bipush          12
        //   374: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   377: aastore        
        //   378: dup            
        //   379: bipush          13
        //   381: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   384: aastore        
        //   385: dup            
        //   386: bipush          14
        //   388: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   391: aastore        
        //   392: dup            
        //   393: bipush          15
        //   395: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   398: aastore        
        //   399: dup            
        //   400: bipush          16
        //   402: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   405: aastore        
        //   406: dup            
        //   407: bipush          17
        //   409: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   412: aastore        
        //   413: dup            
        //   414: bipush          18
        //   416: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   419: aastore        
        //   420: dup            
        //   421: bipush          19
        //   423: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   426: aastore        
        //   427: dup            
        //   428: bipush          20
        //   430: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   433: aastore        
        //   434: dup            
        //   435: bipush          21
        //   437: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   440: aastore        
        //   441: dup            
        //   442: bipush          22
        //   444: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   447: aastore        
        //   448: dup            
        //   449: bipush          23
        //   451: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   454: aastore        
        //   455: dup            
        //   456: bipush          24
        //   458: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   461: aastore        
        //   462: dup            
        //   463: bipush          25
        //   465: getstatic       me/frep/vulcan/spigot/Vulcan_D.LENIENT_SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   468: aastore        
        //   469: dup            
        //   470: bipush          26
        //   472: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   475: aastore        
        //   476: dup            
        //   477: bipush          27
        //   479: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   482: aastore        
        //   483: dup            
        //   484: bipush          28
        //   486: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   489: aastore        
        //   490: dup            
        //   491: bipush          29
        //   493: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   496: aastore        
        //   497: dup            
        //   498: bipush          30
        //   500: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   503: aastore        
        //   504: dup            
        //   505: bipush          31
        //   507: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   510: aastore        
        //   511: dup            
        //   512: bipush          32
        //   514: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   517: aastore        
        //   518: dup            
        //   519: bipush          33
        //   521: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   524: aastore        
        //   525: lload           9
        //   527: iconst_2       
        //   528: anewarray       Ljava/lang/Object;
        //   531: dup_x2         
        //   532: dup_x2         
        //   533: pop            
        //   534: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   537: iconst_1       
        //   538: swap           
        //   539: aastore        
        //   540: dup_x1         
        //   541: swap           
        //   542: iconst_0       
        //   543: swap           
        //   544: aastore        
        //   545: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_H:([Ljava/lang/Object;)Z
        //   548: istore          20
        //   550: dload           14
        //   552: dconst_0       
        //   553: dcmpl          
        //   554: aload           13
        //   556: lload_3        
        //   557: lconst_0       
        //   558: lcmp           
        //   559: iflt            590
        //   562: ifnonnull       588
        //   565: ifle            607
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   574: athrow         
        //   575: dload           14
        //   577: dload           16
        //   579: dneg           
        //   580: dcmpl          
        //   581: goto            588
        //   584: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   587: athrow         
        //   588: aload           13
        //   590: ifnonnull       604
        //   593: ifne            607
        //   596: goto            603
        //   599: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   602: athrow         
        //   603: iconst_1       
        //   604: goto            608
        //   607: iconst_0       
        //   608: istore          21
        //   610: iload           21
        //   612: aload           13
        //   614: lload_3        
        //   615: lconst_0       
        //   616: lcmp           
        //   617: iflt            637
        //   620: ifnonnull       635
        //   623: ifeq            804
        //   626: goto            633
        //   629: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   632: athrow         
        //   633: iload           20
        //   635: aload           13
        //   637: lload_3        
        //   638: lconst_0       
        //   639: lcmp           
        //   640: ifle            660
        //   643: ifnonnull       658
        //   646: ifne            804
        //   649: goto            656
        //   652: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   655: athrow         
        //   656: iload           18
        //   658: aload           13
        //   660: lload_3        
        //   661: lconst_0       
        //   662: lcmp           
        //   663: iflt            683
        //   666: ifnonnull       681
        //   669: ifne            804
        //   672: goto            679
        //   675: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   678: athrow         
        //   679: iload           19
        //   681: aload           13
        //   683: ifnonnull       745
        //   686: ifne            804
        //   689: goto            696
        //   692: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   695: athrow         
        //   696: aload_0        
        //   697: aload           13
        //   699: lload_3        
        //   700: lconst_0       
        //   701: lcmp           
        //   702: iflt            790
        //   705: ifnonnull       749
        //   708: goto            715
        //   711: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   714: athrow         
        //   715: lload           11
        //   717: iconst_1       
        //   718: anewarray       Ljava/lang/Object;
        //   721: dup_x2         
        //   722: dup_x2         
        //   723: pop            
        //   724: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   727: iconst_0       
        //   728: swap           
        //   729: aastore        
        //   730: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_p:([Ljava/lang/Object;)D
        //   733: aload_0        
        //   734: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_A:D
        //   737: dcmpl          
        //   738: goto            745
        //   741: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   744: athrow         
        //   745: ifle            819
        //   748: aload_0        
        //   749: new             Ljava/lang/StringBuilder;
        //   752: dup            
        //   753: invokespecial   java/lang/StringBuilder.<init>:()V
        //   756: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.b:Ljava/lang/String;
        //   759: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   762: dload           14
        //   764: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   767: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   770: lload           5
        //   772: iconst_2       
        //   773: anewarray       Ljava/lang/Object;
        //   776: dup_x2         
        //   777: dup_x2         
        //   778: pop            
        //   779: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   782: iconst_1       
        //   783: swap           
        //   784: aastore        
        //   785: dup_x1         
        //   786: swap           
        //   787: iconst_0       
        //   788: swap           
        //   789: aastore        
        //   790: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_s:([Ljava/lang/Object;)V
        //   793: lload_3        
        //   794: lconst_0       
        //   795: lcmp           
        //   796: iflt            812
        //   799: aload           13
        //   801: ifnull          819
        //   804: aload_0        
        //   805: iconst_0       
        //   806: anewarray       Ljava/lang/Object;
        //   809: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.Vulcan_f:([Ljava/lang/Object;)V
        //   812: goto            819
        //   815: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   818: athrow         
        //   819: return         
        //    StackMapTable: 00 38 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 45 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 1E 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 01 1D 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     108    111    115    Ljava/lang/RuntimeException;
        //  158    186    189    193    Ljava/lang/RuntimeException;
        //  181    194    197    201    Ljava/lang/RuntimeException;
        //  207    233    236    240    Ljava/lang/RuntimeException;
        //  230    263    266    270    Ljava/lang/RuntimeException;
        //  240    273    276    280    Ljava/lang/RuntimeException;
        //  550    568    571    575    Ljava/lang/RuntimeException;
        //  565    581    584    588    Ljava/lang/RuntimeException;
        //  588    596    599    603    Ljava/lang/RuntimeException;
        //  610    626    629    633    Ljava/lang/RuntimeException;
        //  635    649    652    656    Ljava/lang/RuntimeException;
        //  658    672    675    679    Ljava/lang/RuntimeException;
        //  681    689    692    696    Ljava/lang/RuntimeException;
        //  686    708    711    715    Ljava/lang/RuntimeException;
        //  696    738    741    745    Ljava/lang/RuntimeException;
        //  749    812    815    819    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0088:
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
        final int n = n2 = (n3 = 88);
        final char[] charArray = "\u0007\u0018(X\rbk".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 59;
                        case 1 -> 37;
                        case 2 -> 28;
                        case 3 -> 116;
                        case 4 -> 52;
                        case 5 -> 99;
                        default -> 14;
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
