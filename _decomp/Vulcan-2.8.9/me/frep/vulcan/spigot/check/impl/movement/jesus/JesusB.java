// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jesus;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jesus", type = 'B', complexType = "Motion", description = "Invalid Y-change in water.")
public class JesusB extends AbstractCheck
{
    private static final String[] b;
    
    public JesusB(final Vulcan_eR vulcan_eR) {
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
        //    73: ifeq            1244
        //    76: aload_0        
        //    77: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    80: iconst_0       
        //    81: anewarray       Ljava/lang/Object;
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //    94: dstore          14
        //    96: aload_0        
        //    97: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   100: iconst_0       
        //   101: anewarray       Ljava/lang/Object;
        //   104: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   114: dstore          16
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yF:([Ljava/lang/Object;)Z
        //   134: istore          18
        //   136: aload_0        
        //   137: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   140: iconst_0       
        //   141: anewarray       Ljava/lang/Object;
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   154: ldc2_w          250.0
        //   157: dcmpl          
        //   158: aload           13
        //   160: lload_3        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            415
        //   166: ifnonnull       413
        //   169: ifle            180
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: return         
        //   180: aload_0        
        //   181: bipush          30
        //   183: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   186: dup            
        //   187: iconst_0       
        //   188: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   191: aastore        
        //   192: dup            
        //   193: iconst_1       
        //   194: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   197: aastore        
        //   198: dup            
        //   199: iconst_2       
        //   200: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   203: aastore        
        //   204: dup            
        //   205: iconst_3       
        //   206: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAMPFIRE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   209: aastore        
        //   210: dup            
        //   211: iconst_4       
        //   212: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   215: aastore        
        //   216: dup            
        //   217: iconst_5       
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   221: aastore        
        //   222: dup            
        //   223: bipush          6
        //   225: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   228: aastore        
        //   229: dup            
        //   230: bipush          7
        //   232: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   235: aastore        
        //   236: dup            
        //   237: bipush          8
        //   239: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLOWER_POT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   242: aastore        
        //   243: dup            
        //   244: bipush          9
        //   246: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   249: aastore        
        //   250: dup            
        //   251: bipush          10
        //   253: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   256: aastore        
        //   257: dup            
        //   258: bipush          11
        //   260: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   263: aastore        
        //   264: dup            
        //   265: bipush          12
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_JESUS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   270: aastore        
        //   271: dup            
        //   272: bipush          13
        //   274: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   277: aastore        
        //   278: dup            
        //   279: bipush          14
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   284: aastore        
        //   285: dup            
        //   286: bipush          15
        //   288: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   291: aastore        
        //   292: dup            
        //   293: bipush          16
        //   295: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_SUBMERGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   298: aastore        
        //   299: dup            
        //   300: bipush          17
        //   302: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   305: aastore        
        //   306: dup            
        //   307: bipush          18
        //   309: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   312: aastore        
        //   313: dup            
        //   314: bipush          19
        //   316: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   319: aastore        
        //   320: dup            
        //   321: bipush          20
        //   323: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   326: aastore        
        //   327: dup            
        //   328: bipush          21
        //   330: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_ON_OLD_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   333: aastore        
        //   334: dup            
        //   335: bipush          22
        //   337: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   340: aastore        
        //   341: dup            
        //   342: bipush          23
        //   344: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   347: aastore        
        //   348: dup            
        //   349: bipush          24
        //   351: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   354: aastore        
        //   355: dup            
        //   356: bipush          25
        //   358: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_SOLID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   361: aastore        
        //   362: dup            
        //   363: bipush          26
        //   365: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   368: aastore        
        //   369: dup            
        //   370: bipush          27
        //   372: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   375: aastore        
        //   376: dup            
        //   377: bipush          28
        //   379: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   382: aastore        
        //   383: dup            
        //   384: bipush          29
        //   386: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   389: aastore        
        //   390: lload           9
        //   392: iconst_2       
        //   393: anewarray       Ljava/lang/Object;
        //   396: dup_x2         
        //   397: dup_x2         
        //   398: pop            
        //   399: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   402: iconst_1       
        //   403: swap           
        //   404: aastore        
        //   405: dup_x1         
        //   406: swap           
        //   407: iconst_0       
        //   408: swap           
        //   409: aastore        
        //   410: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_H:([Ljava/lang/Object;)Z
        //   413: aload           13
        //   415: ifnonnull       892
        //   418: ifne            884
        //   421: goto            428
        //   424: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: aload_0        
        //   429: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   432: iconst_0       
        //   433: anewarray       Ljava/lang/Object;
        //   436: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   439: iconst_0       
        //   440: anewarray       Ljava/lang/Object;
        //   443: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   446: aload           13
        //   448: ifnonnull       892
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: lload_3        
        //   459: lconst_0       
        //   460: lcmp           
        //   461: ifle            885
        //   464: ifne            884
        //   467: goto            474
        //   470: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   473: athrow         
        //   474: aload_0        
        //   475: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   478: iconst_0       
        //   479: anewarray       Ljava/lang/Object;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   485: iconst_0       
        //   486: anewarray       Ljava/lang/Object;
        //   489: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //   492: aload           13
        //   494: ifnonnull       892
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: lload_3        
        //   505: lconst_0       
        //   506: lcmp           
        //   507: iflt            885
        //   510: ifne            884
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: aload_0        
        //   521: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   524: iconst_0       
        //   525: anewarray       Ljava/lang/Object;
        //   528: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   531: iconst_0       
        //   532: anewarray       Ljava/lang/Object;
        //   535: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   538: aload           13
        //   540: ifnonnull       892
        //   543: goto            550
        //   546: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   549: athrow         
        //   550: lload_3        
        //   551: lconst_0       
        //   552: lcmp           
        //   553: iflt            885
        //   556: ifne            884
        //   559: goto            566
        //   562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   565: athrow         
        //   566: aload_0        
        //   567: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   570: iconst_0       
        //   571: anewarray       Ljava/lang/Object;
        //   574: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   577: iconst_0       
        //   578: anewarray       Ljava/lang/Object;
        //   581: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   584: aload           13
        //   586: ifnonnull       892
        //   589: goto            596
        //   592: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   595: athrow         
        //   596: lload_3        
        //   597: lconst_0       
        //   598: lcmp           
        //   599: iflt            885
        //   602: ifne            884
        //   605: goto            612
        //   608: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: aload_0        
        //   613: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   616: iconst_0       
        //   617: anewarray       Ljava/lang/Object;
        //   620: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   623: iconst_0       
        //   624: anewarray       Ljava/lang/Object;
        //   627: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   630: aload           13
        //   632: ifnonnull       892
        //   635: goto            642
        //   638: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   641: athrow         
        //   642: lload_3        
        //   643: lconst_0       
        //   644: lcmp           
        //   645: ifle            885
        //   648: ifne            884
        //   651: goto            658
        //   654: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   657: athrow         
        //   658: aload_0        
        //   659: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   662: iconst_0       
        //   663: anewarray       Ljava/lang/Object;
        //   666: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   669: iconst_0       
        //   670: anewarray       Ljava/lang/Object;
        //   673: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   676: aload           13
        //   678: ifnonnull       892
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: lload_3        
        //   689: lconst_0       
        //   690: lcmp           
        //   691: iflt            885
        //   694: ifne            884
        //   697: goto            704
        //   700: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: aload_0        
        //   705: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   708: iconst_0       
        //   709: anewarray       Ljava/lang/Object;
        //   712: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   715: iconst_0       
        //   716: anewarray       Ljava/lang/Object;
        //   719: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   722: aload           13
        //   724: ifnonnull       892
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: lload_3        
        //   735: lconst_0       
        //   736: lcmp           
        //   737: iflt            885
        //   740: ifne            884
        //   743: goto            750
        //   746: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   749: athrow         
        //   750: aload_0        
        //   751: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   754: iconst_0       
        //   755: anewarray       Ljava/lang/Object;
        //   758: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   761: iconst_0       
        //   762: anewarray       Ljava/lang/Object;
        //   765: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yN:([Ljava/lang/Object;)Z
        //   768: aload           13
        //   770: ifnonnull       892
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: lload_3        
        //   781: lconst_0       
        //   782: lcmp           
        //   783: iflt            885
        //   786: ifne            884
        //   789: goto            796
        //   792: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   795: athrow         
        //   796: aload_0        
        //   797: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   800: iconst_0       
        //   801: anewarray       Ljava/lang/Object;
        //   804: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   807: iconst_0       
        //   808: anewarray       Ljava/lang/Object;
        //   811: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yp:([Ljava/lang/Object;)Z
        //   814: aload           13
        //   816: ifnonnull       892
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: lload_3        
        //   827: lconst_0       
        //   828: lcmp           
        //   829: iflt            885
        //   832: ifne            884
        //   835: goto            842
        //   838: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   841: athrow         
        //   842: aload_0        
        //   843: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   846: iconst_0       
        //   847: anewarray       Ljava/lang/Object;
        //   850: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   853: iconst_0       
        //   854: anewarray       Ljava/lang/Object;
        //   857: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)I
        //   860: aload           13
        //   862: ifnonnull       892
        //   865: goto            872
        //   868: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   871: athrow         
        //   872: bipush          20
        //   874: if_icmpge       895
        //   877: goto            884
        //   880: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   883: athrow         
        //   884: iconst_1       
        //   885: goto            892
        //   888: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   891: athrow         
        //   892: goto            896
        //   895: iconst_0       
        //   896: istore          19
        //   898: ldc2_w          0.11
        //   901: dstore          20
        //   903: aload_0        
        //   904: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   907: iconst_0       
        //   908: anewarray       Ljava/lang/Object;
        //   911: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   914: iconst_0       
        //   915: anewarray       Ljava/lang/Object;
        //   918: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_e:([Ljava/lang/Object;)I
        //   921: istore          22
        //   923: iload           22
        //   925: aload           13
        //   927: lload_3        
        //   928: lconst_0       
        //   929: lcmp           
        //   930: ifle            960
        //   933: ifnonnull       958
        //   936: bipush          10
        //   938: if_icmpge       956
        //   941: goto            948
        //   944: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   947: athrow         
        //   948: dload           20
        //   950: ldc2_w          0.05
        //   953: dadd           
        //   954: dstore          20
        //   956: iload           18
        //   958: aload           13
        //   960: lload_3        
        //   961: lconst_0       
        //   962: lcmp           
        //   963: iflt            983
        //   966: ifnonnull       981
        //   969: ifeq            1244
        //   972: goto            979
        //   975: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   978: athrow         
        //   979: iload           19
        //   981: aload           13
        //   983: lload_3        
        //   984: lconst_0       
        //   985: lcmp           
        //   986: ifle            1020
        //   989: ifnonnull       1018
        //   992: ifne            1244
        //   995: goto            1002
        //   998: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1001: athrow         
        //  1002: dload           14
        //  1004: invokestatic    java/lang/Math.abs:(D)D
        //  1007: ldc2_w          0.015
        //  1010: dcmpg          
        //  1011: goto            1018
        //  1014: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1017: athrow         
        //  1018: aload           13
        //  1020: lload_3        
        //  1021: lconst_0       
        //  1022: lcmp           
        //  1023: ifle            1059
        //  1026: ifnonnull       1051
        //  1029: ifge            1229
        //  1032: goto            1039
        //  1035: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1038: athrow         
        //  1039: dload           16
        //  1041: dload           20
        //  1043: dcmpl          
        //  1044: goto            1051
        //  1047: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1050: athrow         
        //  1051: lload_3        
        //  1052: lconst_0       
        //  1053: lcmp           
        //  1054: ifle            1121
        //  1057: aload           13
        //  1059: ifnonnull       1121
        //  1062: ifle            1229
        //  1065: goto            1072
        //  1068: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1071: athrow         
        //  1072: aload_0        
        //  1073: lload_3        
        //  1074: lconst_0       
        //  1075: lcmp           
        //  1076: iflt            1192
        //  1079: aload           13
        //  1081: ifnonnull       1192
        //  1084: goto            1091
        //  1087: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1090: athrow         
        //  1091: lload           11
        //  1093: iconst_1       
        //  1094: anewarray       Ljava/lang/Object;
        //  1097: dup_x2         
        //  1098: dup_x2         
        //  1099: pop            
        //  1100: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1103: iconst_0       
        //  1104: swap           
        //  1105: aastore        
        //  1106: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_p:([Ljava/lang/Object;)D
        //  1109: aload_0        
        //  1110: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_A:D
        //  1113: dcmpl          
        //  1114: goto            1121
        //  1117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1120: athrow         
        //  1121: ifle            1244
        //  1124: aload_0        
        //  1125: new             Ljava/lang/StringBuilder;
        //  1128: dup            
        //  1129: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1132: getstatic       me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.b:[Ljava/lang/String;
        //  1135: iconst_1       
        //  1136: aaload         
        //  1137: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1140: dload           14
        //  1142: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1145: getstatic       me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.b:[Ljava/lang/String;
        //  1148: iconst_0       
        //  1149: aaload         
        //  1150: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1153: dload           16
        //  1155: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1158: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1161: lload           5
        //  1163: iconst_2       
        //  1164: anewarray       Ljava/lang/Object;
        //  1167: dup_x2         
        //  1168: dup_x2         
        //  1169: pop            
        //  1170: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1173: iconst_1       
        //  1174: swap           
        //  1175: aastore        
        //  1176: dup_x1         
        //  1177: swap           
        //  1178: iconst_0       
        //  1179: swap           
        //  1180: aastore        
        //  1181: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_s:([Ljava/lang/Object;)V
        //  1184: aload_0        
        //  1185: goto            1192
        //  1188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1191: athrow         
        //  1192: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1195: iconst_0       
        //  1196: anewarray       Ljava/lang/Object;
        //  1199: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1202: iconst_1       
        //  1203: iconst_1       
        //  1204: anewarray       Ljava/lang/Object;
        //  1207: dup_x1         
        //  1208: swap           
        //  1209: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1212: iconst_0       
        //  1213: swap           
        //  1214: aastore        
        //  1215: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //  1218: lload_3        
        //  1219: lconst_0       
        //  1220: lcmp           
        //  1221: iflt            1237
        //  1224: aload           13
        //  1226: ifnull          1244
        //  1229: aload_0        
        //  1230: iconst_0       
        //  1231: anewarray       Ljava/lang/Object;
        //  1234: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.Vulcan_f:([Ljava/lang/Object;)V
        //  1237: goto            1244
        //  1240: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1243: athrow         
        //  1244: return         
        //    StackMapTable: 00 53 FF 00 AF 00 0C 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 00 01 07 00 18 03 00 F7 00 E8 01 FF 00 01 00 0C 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 00 02 01 07 00 56 48 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 4B 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 40 01 42 07 00 18 43 01 02 40 01 FF 00 2F 00 0F 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 01 03 01 00 01 07 00 18 03 07 41 01 FF 00 01 00 0F 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 01 03 01 00 02 01 07 00 56 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 01 03 01 00 02 01 07 00 56 4E 07 00 18 03 4B 07 00 18 43 01 FF 00 01 00 0F 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 01 03 01 00 02 01 07 00 56 4E 07 00 18 03 47 07 00 18 43 01 FF 00 07 00 0F 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 03 03 01 01 03 01 00 02 01 07 00 56 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 F7 00 42 07 00 18 43 07 00 02 24 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 55 07 00 20 04 04 04 04 04 07 00 56 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  136    172    175    179    Ljava/lang/RuntimeException;
        //  413    421    424    428    Ljava/lang/RuntimeException;
        //  418    451    454    458    Ljava/lang/RuntimeException;
        //  428    467    470    474    Ljava/lang/RuntimeException;
        //  458    497    500    504    Ljava/lang/RuntimeException;
        //  474    513    516    520    Ljava/lang/RuntimeException;
        //  504    543    546    550    Ljava/lang/RuntimeException;
        //  520    559    562    566    Ljava/lang/RuntimeException;
        //  550    589    592    596    Ljava/lang/RuntimeException;
        //  566    605    608    612    Ljava/lang/RuntimeException;
        //  596    635    638    642    Ljava/lang/RuntimeException;
        //  612    651    654    658    Ljava/lang/RuntimeException;
        //  642    681    684    688    Ljava/lang/RuntimeException;
        //  658    697    700    704    Ljava/lang/RuntimeException;
        //  688    727    730    734    Ljava/lang/RuntimeException;
        //  704    743    746    750    Ljava/lang/RuntimeException;
        //  734    773    776    780    Ljava/lang/RuntimeException;
        //  750    789    792    796    Ljava/lang/RuntimeException;
        //  780    819    822    826    Ljava/lang/RuntimeException;
        //  796    835    838    842    Ljava/lang/RuntimeException;
        //  826    865    868    872    Ljava/lang/RuntimeException;
        //  842    877    880    884    Ljava/lang/RuntimeException;
        //  872    885    888    892    Ljava/lang/RuntimeException;
        //  923    941    944    948    Ljava/lang/RuntimeException;
        //  958    972    975    979    Ljava/lang/RuntimeException;
        //  981    995    998    1002   Ljava/lang/RuntimeException;
        //  992    1011   1014   1018   Ljava/lang/RuntimeException;
        //  1018   1032   1035   1039   Ljava/lang/RuntimeException;
        //  1029   1044   1047   1051   Ljava/lang/RuntimeException;
        //  1051   1065   1068   1072   Ljava/lang/RuntimeException;
        //  1062   1084   1087   1091   Ljava/lang/RuntimeException;
        //  1072   1114   1117   1121   Ljava/lang/RuntimeException;
        //  1121   1185   1188   1192   Ljava/lang/RuntimeException;
        //  1192   1237   1240   1244   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0428:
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
        final int length = (s = "\u001f0\f\u0005\u0014kGei\u0007[1\u0005\u001d\u0001S\"").length();
        int char1 = 9;
        int index = -1;
        Label_0023: {
            break Label_0023;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 21);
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
                                case 0 -> 42;
                                case 1 -> 65;
                                case 2 -> 124;
                                case 3 -> 124;
                                case 4 -> 117;
                                case 5 -> 31;
                                default -> 10;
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
