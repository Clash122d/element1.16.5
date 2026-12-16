// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'D', complexType = "Exponent", description = "Too small Y-axis change.")
public class MotionD extends AbstractCheck
{
    private static final String b;
    
    public MotionD(final Vulcan_eR vulcan_eR) {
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
        //    78: ifeq            787
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: ifnonnull       145
        //   108: ifne            787
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: aload           13
        //   121: ifnonnull       149
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_n:([Ljava/lang/Object;)Z
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: ifne            787
        //   148: aload_0        
        //   149: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   152: iconst_0       
        //   153: anewarray       Ljava/lang/Object;
        //   156: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   166: invokestatic    java/lang/Math.abs:(D)D
        //   169: dstore          14
        //   171: aload_0        
        //   172: bipush          24
        //   174: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   177: dup            
        //   178: iconst_0       
        //   179: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   182: aastore        
        //   183: dup            
        //   184: iconst_1       
        //   185: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   188: aastore        
        //   189: dup            
        //   190: iconst_2       
        //   191: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   194: aastore        
        //   195: dup            
        //   196: iconst_3       
        //   197: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   200: aastore        
        //   201: dup            
        //   202: iconst_4       
        //   203: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   206: aastore        
        //   207: dup            
        //   208: iconst_5       
        //   209: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   212: aastore        
        //   213: dup            
        //   214: bipush          6
        //   216: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   219: aastore        
        //   220: dup            
        //   221: bipush          7
        //   223: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   226: aastore        
        //   227: dup            
        //   228: bipush          8
        //   230: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   233: aastore        
        //   234: dup            
        //   235: bipush          9
        //   237: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   240: aastore        
        //   241: dup            
        //   242: bipush          10
        //   244: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   247: aastore        
        //   248: dup            
        //   249: bipush          11
        //   251: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   254: aastore        
        //   255: dup            
        //   256: bipush          12
        //   258: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   261: aastore        
        //   262: dup            
        //   263: bipush          13
        //   265: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   268: aastore        
        //   269: dup            
        //   270: bipush          14
        //   272: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   275: aastore        
        //   276: dup            
        //   277: bipush          15
        //   279: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   282: aastore        
        //   283: dup            
        //   284: bipush          16
        //   286: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   289: aastore        
        //   290: dup            
        //   291: bipush          17
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: dup            
        //   298: bipush          18
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   303: aastore        
        //   304: dup            
        //   305: bipush          19
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   310: aastore        
        //   311: dup            
        //   312: bipush          20
        //   314: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   317: aastore        
        //   318: dup            
        //   319: bipush          21
        //   321: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   324: aastore        
        //   325: dup            
        //   326: bipush          22
        //   328: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   331: aastore        
        //   332: dup            
        //   333: bipush          23
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   338: aastore        
        //   339: lload           9
        //   341: iconst_2       
        //   342: anewarray       Ljava/lang/Object;
        //   345: dup_x2         
        //   346: dup_x2         
        //   347: pop            
        //   348: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   351: iconst_1       
        //   352: swap           
        //   353: aastore        
        //   354: dup_x1         
        //   355: swap           
        //   356: iconst_0       
        //   357: swap           
        //   358: aastore        
        //   359: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_H:([Ljava/lang/Object;)Z
        //   362: aload           13
        //   364: ifnonnull       498
        //   367: ifne            497
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: aload_0        
        //   378: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   381: iconst_0       
        //   382: anewarray       Ljava/lang/Object;
        //   385: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   388: iconst_0       
        //   389: anewarray       Ljava/lang/Object;
        //   392: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ys:([Ljava/lang/Object;)Z
        //   395: aload           13
        //   397: ifnonnull       498
        //   400: goto            407
        //   403: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   406: athrow         
        //   407: ifne            497
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: aload_0        
        //   418: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   421: iconst_0       
        //   422: anewarray       Ljava/lang/Object;
        //   425: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   428: iconst_0       
        //   429: anewarray       Ljava/lang/Object;
        //   432: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //   435: aload           13
        //   437: ifnonnull       498
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: iflt            497
        //   450: goto            457
        //   453: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: aload_0        
        //   458: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   461: iconst_0       
        //   462: anewarray       Ljava/lang/Object;
        //   465: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   468: iconst_0       
        //   469: anewarray       Ljava/lang/Object;
        //   472: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_M:([Ljava/lang/Object;)I
        //   475: aload           13
        //   477: ifnonnull       498
        //   480: goto            487
        //   483: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: ifge            501
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: iconst_1       
        //   498: goto            502
        //   501: iconst_0       
        //   502: istore          16
        //   504: dload           14
        //   506: ldc2_w          0.003
        //   509: dcmpg          
        //   510: aload           13
        //   512: lload_3        
        //   513: lconst_0       
        //   514: lcmp           
        //   515: iflt            544
        //   518: ifnonnull       542
        //   521: ifge            561
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: dload           14
        //   533: dconst_0       
        //   534: dcmpl          
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: aload           13
        //   544: ifnonnull       558
        //   547: ifle            561
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: iconst_1       
        //   558: goto            562
        //   561: iconst_0       
        //   562: istore          17
        //   564: invokestatic    java/lang/System.currentTimeMillis:()J
        //   567: aload_0        
        //   568: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   571: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //   574: lsub           
        //   575: ldc2_w          10000
        //   578: lcmp           
        //   579: aload           13
        //   581: ifnonnull       595
        //   584: ifge            598
        //   587: goto            594
        //   590: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   593: athrow         
        //   594: iconst_1       
        //   595: goto            599
        //   598: iconst_0       
        //   599: istore          18
        //   601: iload           17
        //   603: aload           13
        //   605: lload_3        
        //   606: lconst_0       
        //   607: lcmp           
        //   608: ifle            628
        //   611: ifnonnull       626
        //   614: ifeq            772
        //   617: goto            624
        //   620: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   623: athrow         
        //   624: iload           16
        //   626: aload           13
        //   628: lload_3        
        //   629: lconst_0       
        //   630: lcmp           
        //   631: iflt            651
        //   634: ifnonnull       649
        //   637: ifne            772
        //   640: goto            647
        //   643: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   646: athrow         
        //   647: iload           18
        //   649: aload           13
        //   651: ifnonnull       713
        //   654: ifne            772
        //   657: goto            664
        //   660: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   663: athrow         
        //   664: aload_0        
        //   665: aload           13
        //   667: lload_3        
        //   668: lconst_0       
        //   669: lcmp           
        //   670: iflt            758
        //   673: ifnonnull       717
        //   676: goto            683
        //   679: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   682: athrow         
        //   683: lload           11
        //   685: iconst_1       
        //   686: anewarray       Ljava/lang/Object;
        //   689: dup_x2         
        //   690: dup_x2         
        //   691: pop            
        //   692: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   695: iconst_0       
        //   696: swap           
        //   697: aastore        
        //   698: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_p:([Ljava/lang/Object;)D
        //   701: aload_0        
        //   702: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_A:D
        //   705: dcmpl          
        //   706: goto            713
        //   709: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   712: athrow         
        //   713: ifle            787
        //   716: aload_0        
        //   717: new             Ljava/lang/StringBuilder;
        //   720: dup            
        //   721: invokespecial   java/lang/StringBuilder.<init>:()V
        //   724: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.b:Ljava/lang/String;
        //   727: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   730: dload           14
        //   732: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   735: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   738: lload           5
        //   740: iconst_2       
        //   741: anewarray       Ljava/lang/Object;
        //   744: dup_x2         
        //   745: dup_x2         
        //   746: pop            
        //   747: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   750: iconst_1       
        //   751: swap           
        //   752: aastore        
        //   753: dup_x1         
        //   754: swap           
        //   755: iconst_0       
        //   756: swap           
        //   757: aastore        
        //   758: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_s:([Ljava/lang/Object;)V
        //   761: lload_3        
        //   762: lconst_0       
        //   763: lcmp           
        //   764: iflt            780
        //   767: aload           13
        //   769: ifnull          787
        //   772: aload_0        
        //   773: iconst_0       
        //   774: anewarray       Ljava/lang/Object;
        //   777: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.Vulcan_f:([Ljava/lang/Object;)V
        //   780: goto            787
        //   783: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   786: athrow         
        //   787: return         
        //    StackMapTable: 00 3F FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 DF 00 0A 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 18 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 00 01 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 1B 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    111    114    118    Ljava/lang/RuntimeException;
        //  108    124    127    131    Ljava/lang/RuntimeException;
        //  118    138    141    145    Ljava/lang/RuntimeException;
        //  171    370    373    377    Ljava/lang/RuntimeException;
        //  367    400    403    407    Ljava/lang/RuntimeException;
        //  377    410    413    417    Ljava/lang/RuntimeException;
        //  407    440    443    447    Ljava/lang/RuntimeException;
        //  417    450    453    457    Ljava/lang/RuntimeException;
        //  447    480    483    487    Ljava/lang/RuntimeException;
        //  457    490    493    497    Ljava/lang/RuntimeException;
        //  504    524    527    531    Ljava/lang/RuntimeException;
        //  521    535    538    542    Ljava/lang/RuntimeException;
        //  542    550    553    557    Ljava/lang/RuntimeException;
        //  564    587    590    594    Ljava/lang/RuntimeException;
        //  601    617    620    624    Ljava/lang/RuntimeException;
        //  626    640    643    647    Ljava/lang/RuntimeException;
        //  649    657    660    664    Ljava/lang/RuntimeException;
        //  654    676    679    683    Ljava/lang/RuntimeException;
        //  664    706    709    713    Ljava/lang/RuntimeException;
        //  717    780    783    787    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0118:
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
        final int n = n2 = (n3 = 77);
        final char[] charArray = "l6[\u001dn\u0000\u001c".toCharArray();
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
                        case 0 -> 69;
                        case 1 -> 30;
                        case 2 -> 122;
                        case 3 -> 36;
                        case 4 -> 66;
                        case 5 -> 20;
                        default -> 108;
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
