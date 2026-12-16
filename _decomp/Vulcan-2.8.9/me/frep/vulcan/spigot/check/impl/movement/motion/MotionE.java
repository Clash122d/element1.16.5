// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'E', complexType = "Modulo", experimental = false, description = "Impossible movement values.")
public class MotionE extends AbstractCheck
{
    private static final String[] b;
    
    public MotionE(final Vulcan_eR vulcan_eR) {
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
        //    75: ifnonnull       113
        //    78: ifeq            693
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_A:([Ljava/lang/Object;)Z
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload           13
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: iflt            170
        //   121: ifnonnull       162
        //   124: ifne            230
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   138: iconst_0       
        //   139: anewarray       Ljava/lang/Object;
        //   142: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   145: invokeinterface org/bukkit/entity/Player.getWalkSpeed:()F
        //   150: f2d            
        //   151: ldc2_w          0.25
        //   154: dcmpl          
        //   155: goto            162
        //   158: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: lload_3        
        //   163: lconst_0       
        //   164: lcmp           
        //   165: iflt            226
        //   168: aload           13
        //   170: ifnonnull       226
        //   173: ifgt            230
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   182: athrow         
        //   183: aload_0        
        //   184: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   187: aload           13
        //   189: lload_3        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            243
        //   195: ifnonnull       239
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iconst_0       
        //   206: anewarray       Ljava/lang/Object;
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   212: iconst_0       
        //   213: anewarray       Ljava/lang/Object;
        //   216: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: iconst_3       
        //   227: if_icmple       235
        //   230: return         
        //   231: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   239: iconst_0       
        //   240: anewarray       Ljava/lang/Object;
        //   243: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   246: iconst_0       
        //   247: anewarray       Ljava/lang/Object;
        //   250: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   253: dstore          14
        //   255: ldc2_w          0.1
        //   258: dload           14
        //   260: ldc2_w          0.1
        //   263: drem           
        //   264: drem           
        //   265: dstore          16
        //   267: aload_0        
        //   268: bipush          23
        //   270: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   273: dup            
        //   274: iconst_0       
        //   275: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   278: aastore        
        //   279: dup            
        //   280: iconst_1       
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   284: aastore        
        //   285: dup            
        //   286: iconst_2       
        //   287: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   290: aastore        
        //   291: dup            
        //   292: iconst_3       
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: dup            
        //   298: iconst_4       
        //   299: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   302: aastore        
        //   303: dup            
        //   304: iconst_5       
        //   305: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   308: aastore        
        //   309: dup            
        //   310: bipush          6
        //   312: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   315: aastore        
        //   316: dup            
        //   317: bipush          7
        //   319: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   322: aastore        
        //   323: dup            
        //   324: bipush          8
        //   326: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   329: aastore        
        //   330: dup            
        //   331: bipush          9
        //   333: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   336: aastore        
        //   337: dup            
        //   338: bipush          10
        //   340: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   343: aastore        
        //   344: dup            
        //   345: bipush          11
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   350: aastore        
        //   351: dup            
        //   352: bipush          12
        //   354: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   357: aastore        
        //   358: dup            
        //   359: bipush          13
        //   361: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   364: aastore        
        //   365: dup            
        //   366: bipush          14
        //   368: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   371: aastore        
        //   372: dup            
        //   373: bipush          15
        //   375: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   378: aastore        
        //   379: dup            
        //   380: bipush          16
        //   382: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   385: aastore        
        //   386: dup            
        //   387: bipush          17
        //   389: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   392: aastore        
        //   393: dup            
        //   394: bipush          18
        //   396: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   399: aastore        
        //   400: dup            
        //   401: bipush          19
        //   403: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   406: aastore        
        //   407: dup            
        //   408: bipush          20
        //   410: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   413: aastore        
        //   414: dup            
        //   415: bipush          21
        //   417: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   420: aastore        
        //   421: dup            
        //   422: bipush          22
        //   424: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   427: aastore        
        //   428: lload           9
        //   430: iconst_2       
        //   431: anewarray       Ljava/lang/Object;
        //   434: dup_x2         
        //   435: dup_x2         
        //   436: pop            
        //   437: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   440: iconst_1       
        //   441: swap           
        //   442: aastore        
        //   443: dup_x1         
        //   444: swap           
        //   445: iconst_0       
        //   446: swap           
        //   447: aastore        
        //   448: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_H:([Ljava/lang/Object;)Z
        //   451: istore          18
        //   453: dload           14
        //   455: ldc2_w          0.11
        //   458: dcmpl          
        //   459: aload           13
        //   461: lload_3        
        //   462: lconst_0       
        //   463: lcmp           
        //   464: iflt            495
        //   467: ifnonnull       493
        //   470: ifle            512
        //   473: goto            480
        //   476: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   479: athrow         
        //   480: dload           16
        //   482: ldc2_w          1.0E-8
        //   485: dcmpg          
        //   486: goto            493
        //   489: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   492: athrow         
        //   493: aload           13
        //   495: ifnonnull       509
        //   498: ifge            512
        //   501: goto            508
        //   504: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   507: athrow         
        //   508: iconst_1       
        //   509: goto            513
        //   512: iconst_0       
        //   513: istore          19
        //   515: iload           19
        //   517: aload           13
        //   519: lload_3        
        //   520: lconst_0       
        //   521: lcmp           
        //   522: iflt            542
        //   525: ifnonnull       540
        //   528: ifeq            678
        //   531: goto            538
        //   534: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   537: athrow         
        //   538: iload           18
        //   540: aload           13
        //   542: ifnonnull       604
        //   545: ifne            678
        //   548: goto            555
        //   551: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   554: athrow         
        //   555: aload_0        
        //   556: aload           13
        //   558: lload_3        
        //   559: lconst_0       
        //   560: lcmp           
        //   561: iflt            664
        //   564: ifnonnull       608
        //   567: goto            574
        //   570: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: lload           11
        //   576: iconst_1       
        //   577: anewarray       Ljava/lang/Object;
        //   580: dup_x2         
        //   581: dup_x2         
        //   582: pop            
        //   583: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   586: iconst_0       
        //   587: swap           
        //   588: aastore        
        //   589: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_p:([Ljava/lang/Object;)D
        //   592: aload_0        
        //   593: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_A:D
        //   596: dcmpl          
        //   597: goto            604
        //   600: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   603: athrow         
        //   604: ifle            693
        //   607: aload_0        
        //   608: new             Ljava/lang/StringBuilder;
        //   611: dup            
        //   612: invokespecial   java/lang/StringBuilder.<init>:()V
        //   615: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.b:[Ljava/lang/String;
        //   618: iconst_1       
        //   619: aaload         
        //   620: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   623: dload           14
        //   625: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   628: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.b:[Ljava/lang/String;
        //   631: iconst_0       
        //   632: aaload         
        //   633: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   636: dload           16
        //   638: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   641: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   644: lload           5
        //   646: iconst_2       
        //   647: anewarray       Ljava/lang/Object;
        //   650: dup_x2         
        //   651: dup_x2         
        //   652: pop            
        //   653: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   656: iconst_1       
        //   657: swap           
        //   658: aastore        
        //   659: dup_x1         
        //   660: swap           
        //   661: iconst_0       
        //   662: swap           
        //   663: aastore        
        //   664: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_s:([Ljava/lang/Object;)V
        //   667: lload_3        
        //   668: lconst_0       
        //   669: lcmp           
        //   670: ifle            686
        //   673: aload           13
        //   675: ifnull          693
        //   678: aload_0        
        //   679: iconst_0       
        //   680: anewarray       Ljava/lang/Object;
        //   683: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.Vulcan_f:([Ljava/lang/Object;)V
        //   686: goto            693
        //   689: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   692: athrow         
        //   693: return         
        //    StackMapTable: 00 2E FF 00 54 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 00 01 07 00 1A 03 54 07 00 1A 43 01 50 07 00 1A 03 57 07 00 1A 43 01 FF 00 07 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 00 02 01 07 00 3D 48 07 00 1A 03 51 07 00 1A 43 07 00 47 50 07 00 1A 43 01 03 40 07 00 1A 03 43 07 00 47 FF 00 03 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 00 02 07 00 47 07 00 3C FF 00 E8 00 0C 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 03 03 01 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 0C 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 03 03 01 00 02 01 07 00 3D 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 03 03 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 03 03 01 01 00 02 01 07 00 3D 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 37 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 03 03 01 01 00 02 07 00 02 07 00 3C 0D 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 07 00 3D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     106    109    113    Ljava/lang/RuntimeException;
        //  113    127    130    134    Ljava/lang/RuntimeException;
        //  124    155    158    162    Ljava/lang/RuntimeException;
        //  162    176    179    183    Ljava/lang/RuntimeException;
        //  173    198    201    205    Ljava/lang/RuntimeException;
        //  183    219    222    226    Ljava/lang/RuntimeException;
        //  226    231    231    235    Ljava/lang/RuntimeException;
        //  453    473    476    480    Ljava/lang/RuntimeException;
        //  470    486    489    493    Ljava/lang/RuntimeException;
        //  493    501    504    508    Ljava/lang/RuntimeException;
        //  515    531    534    538    Ljava/lang/RuntimeException;
        //  540    548    551    555    Ljava/lang/RuntimeException;
        //  545    567    570    574    Ljava/lang/RuntimeException;
        //  555    597    600    604    Ljava/lang/RuntimeException;
        //  608    686    689    693    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0183:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\"z\u001b\u0011\u0013WN?\bfr\u0018\u0001\u0007c{?").length();
        int char1 = 8;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 45);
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
                                case 0 -> 47;
                                case 1 -> 58;
                                case 2 -> 89;
                                case 3 -> 88;
                                case 4 -> 75;
                                case 5 -> 22;
                                default -> 12;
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
