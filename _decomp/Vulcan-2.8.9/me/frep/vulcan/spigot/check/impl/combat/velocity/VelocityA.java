// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.velocity;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Velocity", type = 'A', complexType = "Vertical", description = "Vertical velocity modifications.")
public class VelocityA extends AbstractCheck
{
    private static final String[] b;
    
    public VelocityA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          38415638806639
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_x:()I
        //    52: istore          13
        //    54: aload_2        
        //    55: lload           5
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifne            113
        //    78: ifeq            1012
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Y:([Ljava/lang/Object;)I
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: iload           13
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: iflt            126
        //   121: ifne            144
        //   124: bipush          20
        //   126: if_icmpge       147
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_1       
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: goto            148
        //   147: iconst_0       
        //   148: istore          14
        //   150: iload           14
        //   152: iload           13
        //   154: ifne            210
        //   157: ifne            213
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   178: iload           13
        //   180: lload_3        
        //   181: lconst_0       
        //   182: lcmp           
        //   183: ifle            226
        //   186: ifne            225
        //   189: goto            196
        //   192: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   195: athrow         
        //   196: iconst_0       
        //   197: anewarray       Ljava/lang/Object;
        //   200: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yC:([Ljava/lang/Object;)Z
        //   203: goto            210
        //   206: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: ifeq            214
        //   213: return         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   232: dstore          15
        //   234: aload_0        
        //   235: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //   252: astore          17
        //   254: aload           17
        //   256: iload           13
        //   258: lload_3        
        //   259: lconst_0       
        //   260: lcmp           
        //   261: ifle            281
        //   264: ifne            280
        //   267: ifnonnull       278
        //   270: goto            277
        //   273: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   276: athrow         
        //   277: return         
        //   278: aload           17
        //   280: iconst_0       
        //   281: anewarray       Ljava/lang/Object;
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   287: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   290: dstore          18
        //   292: dload           18
        //   294: ldc2_w          0.01
        //   297: dcmpg          
        //   298: iload           13
        //   300: ifne            332
        //   303: ifge            314
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: return         
        //   314: aload_0        
        //   315: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   318: iconst_0       
        //   319: anewarray       Ljava/lang/Object;
        //   322: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   325: iconst_0       
        //   326: anewarray       Ljava/lang/Object;
        //   329: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   332: istore          20
        //   334: dload           15
        //   336: dload           18
        //   338: ddiv           
        //   339: dstore          21
        //   341: aload_0        
        //   342: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   345: iconst_0       
        //   346: anewarray       Ljava/lang/Object;
        //   349: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   352: iconst_0       
        //   353: anewarray       Ljava/lang/Object;
        //   356: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_k:([Ljava/lang/Object;)I
        //   359: iload           13
        //   361: lload_3        
        //   362: lconst_0       
        //   363: lcmp           
        //   364: ifle            372
        //   367: ifne            390
        //   370: bipush          10
        //   372: if_icmpge       393
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: iconst_1       
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: goto            394
        //   393: iconst_0       
        //   394: istore          23
        //   396: iload           20
        //   398: iload           13
        //   400: lload_3        
        //   401: lconst_0       
        //   402: lcmp           
        //   403: ifle            431
        //   406: ifne            429
        //   409: iconst_1       
        //   410: if_icmpne       1012
        //   413: goto            420
        //   416: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   419: athrow         
        //   420: iload           23
        //   422: goto            429
        //   425: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   428: athrow         
        //   429: iload           13
        //   431: ifne            649
        //   434: ifne            1012
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: aload_0        
        //   445: bipush          25
        //   447: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   450: dup            
        //   451: iconst_0       
        //   452: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   455: aastore        
        //   456: dup            
        //   457: iconst_1       
        //   458: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   461: aastore        
        //   462: dup            
        //   463: iconst_2       
        //   464: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   467: aastore        
        //   468: dup            
        //   469: iconst_3       
        //   470: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   473: aastore        
        //   474: dup            
        //   475: iconst_4       
        //   476: getstatic       me/frep/vulcan/spigot/Vulcan_D.FALL_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   479: aastore        
        //   480: dup            
        //   481: iconst_5       
        //   482: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   485: aastore        
        //   486: dup            
        //   487: bipush          6
        //   489: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   492: aastore        
        //   493: dup            
        //   494: bipush          7
        //   496: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   499: aastore        
        //   500: dup            
        //   501: bipush          8
        //   503: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   506: aastore        
        //   507: dup            
        //   508: bipush          9
        //   510: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   513: aastore        
        //   514: dup            
        //   515: bipush          10
        //   517: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   520: aastore        
        //   521: dup            
        //   522: bipush          11
        //   524: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   527: aastore        
        //   528: dup            
        //   529: bipush          12
        //   531: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   534: aastore        
        //   535: dup            
        //   536: bipush          13
        //   538: getstatic       me/frep/vulcan/spigot/Vulcan_D.COMBO_MODE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   541: aastore        
        //   542: dup            
        //   543: bipush          14
        //   545: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   548: aastore        
        //   549: dup            
        //   550: bipush          15
        //   552: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   555: aastore        
        //   556: dup            
        //   557: bipush          16
        //   559: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   562: aastore        
        //   563: dup            
        //   564: bipush          17
        //   566: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   569: aastore        
        //   570: dup            
        //   571: bipush          18
        //   573: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   576: aastore        
        //   577: dup            
        //   578: bipush          19
        //   580: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   583: aastore        
        //   584: dup            
        //   585: bipush          20
        //   587: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   590: aastore        
        //   591: dup            
        //   592: bipush          21
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   597: aastore        
        //   598: dup            
        //   599: bipush          22
        //   601: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   604: aastore        
        //   605: dup            
        //   606: bipush          23
        //   608: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   611: aastore        
        //   612: dup            
        //   613: bipush          24
        //   615: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   618: aastore        
        //   619: lload           9
        //   621: iconst_2       
        //   622: anewarray       Ljava/lang/Object;
        //   625: dup_x2         
        //   626: dup_x2         
        //   627: pop            
        //   628: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   631: iconst_1       
        //   632: swap           
        //   633: aastore        
        //   634: dup_x1         
        //   635: swap           
        //   636: iconst_0       
        //   637: swap           
        //   638: aastore        
        //   639: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_H:([Ljava/lang/Object;)Z
        //   642: goto            649
        //   645: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   648: athrow         
        //   649: istore          24
        //   651: ldc2_w          0.999
        //   654: dstore          25
        //   656: aload_0        
        //   657: iconst_1       
        //   658: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   661: dup            
        //   662: iconst_0       
        //   663: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_HORIZONTALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   666: aastore        
        //   667: lload           9
        //   669: iconst_2       
        //   670: anewarray       Ljava/lang/Object;
        //   673: dup_x2         
        //   674: dup_x2         
        //   675: pop            
        //   676: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   679: iconst_1       
        //   680: swap           
        //   681: aastore        
        //   682: dup_x1         
        //   683: swap           
        //   684: iconst_0       
        //   685: swap           
        //   686: aastore        
        //   687: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_H:([Ljava/lang/Object;)Z
        //   690: iload           13
        //   692: lload_3        
        //   693: lconst_0       
        //   694: lcmp           
        //   695: iflt            755
        //   698: ifne            753
        //   701: ifeq            719
        //   704: goto            711
        //   707: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   710: athrow         
        //   711: dload           25
        //   713: ldc2_w          0.1
        //   716: dsub           
        //   717: dstore          25
        //   719: aload_0        
        //   720: iconst_1       
        //   721: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   724: dup            
        //   725: iconst_0       
        //   726: getstatic       me/frep/vulcan/spigot/Vulcan_D.NETHERITE_ARMOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   729: aastore        
        //   730: lload           9
        //   732: iconst_2       
        //   733: anewarray       Ljava/lang/Object;
        //   736: dup_x2         
        //   737: dup_x2         
        //   738: pop            
        //   739: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   742: iconst_1       
        //   743: swap           
        //   744: aastore        
        //   745: dup_x1         
        //   746: swap           
        //   747: iconst_0       
        //   748: swap           
        //   749: aastore        
        //   750: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_H:([Ljava/lang/Object;)Z
        //   753: iload           13
        //   755: lload_3        
        //   756: lconst_0       
        //   757: lcmp           
        //   758: ifle            789
        //   761: ifne            787
        //   764: ifeq            782
        //   767: goto            774
        //   770: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   773: athrow         
        //   774: dload           25
        //   776: ldc2_w          0.1
        //   779: dsub           
        //   780: dstore          25
        //   782: dload           21
        //   784: dload           25
        //   786: dcmpg          
        //   787: iload           13
        //   789: lload_3        
        //   790: lconst_0       
        //   791: lcmp           
        //   792: iflt            821
        //   795: ifne            819
        //   798: ifge            997
        //   801: goto            808
        //   804: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   807: athrow         
        //   808: dload           18
        //   810: dconst_0       
        //   811: dcmpl          
        //   812: goto            819
        //   815: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   818: athrow         
        //   819: iload           13
        //   821: lload_3        
        //   822: lconst_0       
        //   823: lcmp           
        //   824: ifle            844
        //   827: ifne            842
        //   830: ifle            997
        //   833: goto            840
        //   836: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   839: athrow         
        //   840: iload           24
        //   842: iload           13
        //   844: ifne            906
        //   847: ifne            997
        //   850: goto            857
        //   853: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   856: athrow         
        //   857: aload_0        
        //   858: lload_3        
        //   859: lconst_0       
        //   860: lcmp           
        //   861: ifle            910
        //   864: iload           13
        //   866: ifne            910
        //   869: goto            876
        //   872: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   875: athrow         
        //   876: lload           11
        //   878: iconst_1       
        //   879: anewarray       Ljava/lang/Object;
        //   882: dup_x2         
        //   883: dup_x2         
        //   884: pop            
        //   885: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   888: iconst_0       
        //   889: swap           
        //   890: aastore        
        //   891: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_p:([Ljava/lang/Object;)D
        //   894: aload_0        
        //   895: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_A:D
        //   898: dcmpl          
        //   899: goto            906
        //   902: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   905: athrow         
        //   906: ifle            1012
        //   909: aload_0        
        //   910: new             Ljava/lang/StringBuilder;
        //   913: dup            
        //   914: invokespecial   java/lang/StringBuilder.<init>:()V
        //   917: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.b:[Ljava/lang/String;
        //   920: iconst_0       
        //   921: aaload         
        //   922: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   925: dload           21
        //   927: ldc2_w          100.0
        //   930: dmul           
        //   931: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   934: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.b:[Ljava/lang/String;
        //   937: iconst_2       
        //   938: aaload         
        //   939: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   942: dload           15
        //   944: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   947: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.b:[Ljava/lang/String;
        //   950: iconst_1       
        //   951: aaload         
        //   952: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   955: dload           18
        //   957: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   960: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   963: lload           7
        //   965: iconst_2       
        //   966: anewarray       Ljava/lang/Object;
        //   969: dup_x2         
        //   970: dup_x2         
        //   971: pop            
        //   972: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   975: iconst_1       
        //   976: swap           
        //   977: aastore        
        //   978: dup_x1         
        //   979: swap           
        //   980: iconst_0       
        //   981: swap           
        //   982: aastore        
        //   983: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_s:([Ljava/lang/Object;)V
        //   986: lload_3        
        //   987: lconst_0       
        //   988: lcmp           
        //   989: iflt            1005
        //   992: iload           13
        //   994: ifeq            1012
        //   997: aload_0        
        //   998: iconst_0       
        //   999: anewarray       Ljava/lang/Object;
        //  1002: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.Vulcan_f:([Ljava/lang/Object;)V
        //  1005: goto            1012
        //  1008: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1011: athrow         
        //  1012: return         
        //    StackMapTable: 00 4C FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 0C 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 02 01 01 45 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 0E 00 0A 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 00 01 07 00 18 03 58 07 00 18 43 07 00 54 49 07 00 18 43 01 02 00 4A 07 00 54 FF 00 00 00 0A 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 00 02 07 00 54 01 FF 00 2E 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 00 01 07 00 18 03 00 41 07 00 66 FF 00 00 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 00 02 07 00 66 01 FF 00 1B 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 00 01 07 00 18 03 00 51 01 FF 00 27 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 00 02 01 01 45 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 15 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 00 01 07 00 18 03 44 07 00 18 43 01 FF 00 01 00 10 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 00 02 01 01 48 07 00 18 03 F7 00 C8 07 00 18 43 01 FF 00 39 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 01 03 00 01 07 00 18 03 07 61 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 01 03 00 02 01 01 4E 07 00 18 03 07 44 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 01 03 00 02 01 01 4E 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 01 03 00 02 01 01 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 01 03 07 00 66 03 01 03 01 01 03 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 56 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     106    109    113    Ljava/lang/RuntimeException;
        //  113    129    132    136    Ljava/lang/RuntimeException;
        //  124    137    140    144    Ljava/lang/RuntimeException;
        //  150    160    163    167    Ljava/lang/RuntimeException;
        //  157    189    192    196    Ljava/lang/RuntimeException;
        //  167    203    206    210    Ljava/lang/RuntimeException;
        //  254    270    273    277    Ljava/lang/RuntimeException;
        //  292    306    309    313    Ljava/lang/RuntimeException;
        //  341    375    378    382    Ljava/lang/RuntimeException;
        //  370    383    386    390    Ljava/lang/RuntimeException;
        //  396    413    416    420    Ljava/lang/RuntimeException;
        //  409    422    425    429    Ljava/lang/RuntimeException;
        //  429    437    440    444    Ljava/lang/RuntimeException;
        //  434    642    645    649    Ljava/lang/RuntimeException;
        //  656    704    707    711    Ljava/lang/RuntimeException;
        //  753    767    770    774    Ljava/lang/RuntimeException;
        //  787    801    804    808    Ljava/lang/RuntimeException;
        //  798    812    815    819    Ljava/lang/RuntimeException;
        //  819    833    836    840    Ljava/lang/RuntimeException;
        //  842    850    853    857    Ljava/lang/RuntimeException;
        //  847    869    872    876    Ljava/lang/RuntimeException;
        //  857    899    902    906    Ljava/lang/RuntimeException;
        //  910    1005   1008   1012   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0126:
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
        final int length = (s = "3Y%\u0013oH\u00117U4\u001b7\u0017Ez\ngF#\u0014=\u001aX3I{\tb\u0010\"\u001d>\rP\u001e\r").length();
        int char1 = 15;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 97);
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
                                case 0 -> 38;
                                case 1 -> 81;
                                case 2 -> 39;
                                case 3 -> 25;
                                case 4 -> 51;
                                case 5 -> 24;
                                default -> 80;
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
