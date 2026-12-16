// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.noslow;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "No Slow", type = 'B', complexType = "Soul Sand", description = "Moving too quickly on Soul Sand.")
public class NoSlowB extends AbstractCheck
{
    private static final String[] b;
    
    public NoSlowB(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          65244883130721
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          99927444616179
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          73208193498323
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          101805075176407
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          127598532482992
        //    60: lxor           
        //    61: lstore          15
        //    63: pop2           
        //    64: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_U:()Ljava/lang/String;
        //    67: astore          17
        //    69: aload           4
        //    71: lload           11
        //    73: iconst_1       
        //    74: anewarray       Ljava/lang/Object;
        //    77: dup_x2         
        //    78: dup_x2         
        //    79: pop            
        //    80: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    83: iconst_0       
        //    84: swap           
        //    85: aastore        
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    89: ifeq            846
        //    92: aload_0        
        //    93: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   110: dstore          18
        //   112: aload_0        
        //   113: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   116: lload           5
        //   118: dup2_x1        
        //   119: pop2           
        //   120: ldc             0.2
        //   122: iconst_3       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x1         
        //   127: swap           
        //   128: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   131: iconst_2       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x1         
        //   135: swap           
        //   136: iconst_1       
        //   137: swap           
        //   138: aastore        
        //   139: dup_x2         
        //   140: dup_x2         
        //   141: pop            
        //   142: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   151: aload_0        
        //   152: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   155: iconst_0       
        //   156: anewarray       Ljava/lang/Object;
        //   159: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //   169: i2f            
        //   170: ldc             0.0625
        //   172: fmul           
        //   173: fadd           
        //   174: f2d            
        //   175: dstore          20
        //   177: aload_0        
        //   178: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   188: iconst_0       
        //   189: anewarray       Ljava/lang/Object;
        //   192: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //   195: aload           17
        //   197: ifnull          347
        //   200: ifne            318
        //   203: goto            210
        //   206: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: aload_0        
        //   211: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   214: iconst_0       
        //   215: anewarray       Ljava/lang/Object;
        //   218: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   221: iconst_0       
        //   222: anewarray       Ljava/lang/Object;
        //   225: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //   228: aload           17
        //   230: ifnull          347
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: ifeq            318
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: aload_0        
        //   251: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   254: iconst_0       
        //   255: anewarray       Ljava/lang/Object;
        //   258: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   261: iconst_0       
        //   262: anewarray       Ljava/lang/Object;
        //   265: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //   268: aload           17
        //   270: ifnull          347
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: ifle            318
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: dload           20
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   296: iconst_0       
        //   297: anewarray       Ljava/lang/Object;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   303: iconst_0       
        //   304: anewarray       Ljava/lang/Object;
        //   307: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //   310: i2f            
        //   311: ldc             0.0625
        //   313: fmul           
        //   314: f2d            
        //   315: dadd           
        //   316: dstore          20
        //   318: aload_0        
        //   319: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   322: iconst_0       
        //   323: anewarray       Ljava/lang/Object;
        //   326: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   329: lload           7
        //   331: iconst_1       
        //   332: anewarray       Ljava/lang/Object;
        //   335: dup_x2         
        //   336: dup_x2         
        //   337: pop            
        //   338: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   341: iconst_0       
        //   342: swap           
        //   343: aastore        
        //   344: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)Z
        //   347: istore          22
        //   349: aload_0        
        //   350: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   353: iconst_0       
        //   354: anewarray       Ljava/lang/Object;
        //   357: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   360: iconst_0       
        //   361: anewarray       Ljava/lang/Object;
        //   364: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   367: istore          23
        //   369: aload_0        
        //   370: bipush          12
        //   372: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   375: dup            
        //   376: iconst_0       
        //   377: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   380: aastore        
        //   381: dup            
        //   382: iconst_1       
        //   383: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   386: aastore        
        //   387: dup            
        //   388: iconst_2       
        //   389: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   392: aastore        
        //   393: dup            
        //   394: iconst_3       
        //   395: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   398: aastore        
        //   399: dup            
        //   400: iconst_4       
        //   401: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   404: aastore        
        //   405: dup            
        //   406: iconst_5       
        //   407: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   410: aastore        
        //   411: dup            
        //   412: bipush          6
        //   414: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   417: aastore        
        //   418: dup            
        //   419: bipush          7
        //   421: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   424: aastore        
        //   425: dup            
        //   426: bipush          8
        //   428: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   431: aastore        
        //   432: dup            
        //   433: bipush          9
        //   435: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   438: aastore        
        //   439: dup            
        //   440: bipush          10
        //   442: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   445: aastore        
        //   446: dup            
        //   447: bipush          11
        //   449: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   452: aastore        
        //   453: lload           13
        //   455: iconst_2       
        //   456: anewarray       Ljava/lang/Object;
        //   459: dup_x2         
        //   460: dup_x2         
        //   461: pop            
        //   462: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   465: iconst_1       
        //   466: swap           
        //   467: aastore        
        //   468: dup_x1         
        //   469: swap           
        //   470: iconst_0       
        //   471: swap           
        //   472: aastore        
        //   473: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_H:([Ljava/lang/Object;)Z
        //   476: istore          24
        //   478: iload           22
        //   480: aload           17
        //   482: lload_2        
        //   483: lconst_0       
        //   484: lcmp           
        //   485: iflt            515
        //   488: ifnull          513
        //   491: ifeq            555
        //   494: goto            501
        //   497: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   500: athrow         
        //   501: dload           18
        //   503: dload           20
        //   505: dcmpl          
        //   506: goto            513
        //   509: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   512: athrow         
        //   513: aload           17
        //   515: lload_2        
        //   516: lconst_0       
        //   517: lcmp           
        //   518: iflt            538
        //   521: ifnull          536
        //   524: ifle            555
        //   527: goto            534
        //   530: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   533: athrow         
        //   534: iload           23
        //   536: aload           17
        //   538: ifnull          552
        //   541: ifeq            555
        //   544: goto            551
        //   547: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   550: athrow         
        //   551: iconst_1       
        //   552: goto            556
        //   555: iconst_0       
        //   556: istore          25
        //   558: aload_0        
        //   559: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   562: iconst_0       
        //   563: anewarray       Ljava/lang/Object;
        //   566: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   569: iconst_0       
        //   570: anewarray       Ljava/lang/Object;
        //   573: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)F
        //   576: ldc             0.11
        //   578: fcmpl          
        //   579: aload           17
        //   581: ifnull          639
        //   584: ifgt            638
        //   587: goto            594
        //   590: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   593: athrow         
        //   594: aload_0        
        //   595: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   605: iconst_0       
        //   606: anewarray       Ljava/lang/Object;
        //   609: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_B:([Ljava/lang/Object;)D
        //   612: ldc2_w          0.10999999940395355
        //   615: dcmpl          
        //   616: aload           17
        //   618: ifnull          639
        //   621: goto            628
        //   624: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   627: athrow         
        //   628: ifle            642
        //   631: goto            638
        //   634: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   637: athrow         
        //   638: iconst_1       
        //   639: goto            643
        //   642: iconst_0       
        //   643: istore          26
        //   645: iload           25
        //   647: aload           17
        //   649: lload_2        
        //   650: lconst_0       
        //   651: lcmp           
        //   652: iflt            672
        //   655: ifnull          670
        //   658: ifeq            831
        //   661: goto            668
        //   664: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   667: athrow         
        //   668: iload           24
        //   670: aload           17
        //   672: lload_2        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: ifle            695
        //   678: ifnull          693
        //   681: ifne            831
        //   684: goto            691
        //   687: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   690: athrow         
        //   691: iload           26
        //   693: aload           17
        //   695: ifnull          757
        //   698: ifne            831
        //   701: goto            708
        //   704: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   707: athrow         
        //   708: aload_0        
        //   709: aload           17
        //   711: lload_2        
        //   712: lconst_0       
        //   713: lcmp           
        //   714: ifle            797
        //   717: ifnull          761
        //   720: goto            727
        //   723: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   726: athrow         
        //   727: lload           15
        //   729: iconst_1       
        //   730: anewarray       Ljava/lang/Object;
        //   733: dup_x2         
        //   734: dup_x2         
        //   735: pop            
        //   736: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   739: iconst_0       
        //   740: swap           
        //   741: aastore        
        //   742: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_p:([Ljava/lang/Object;)D
        //   745: aload_0        
        //   746: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_A:D
        //   749: dcmpl          
        //   750: goto            757
        //   753: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   756: athrow         
        //   757: ifle            846
        //   760: aload_0        
        //   761: new             Ljava/lang/StringBuilder;
        //   764: dup            
        //   765: invokespecial   java/lang/StringBuilder.<init>:()V
        //   768: getstatic       me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.b:[Ljava/lang/String;
        //   771: iconst_1       
        //   772: aaload         
        //   773: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   776: dload           18
        //   778: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   781: getstatic       me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.b:[Ljava/lang/String;
        //   784: iconst_0       
        //   785: aaload         
        //   786: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   789: dload           20
        //   791: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   794: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   797: lload           9
        //   799: iconst_2       
        //   800: anewarray       Ljava/lang/Object;
        //   803: dup_x2         
        //   804: dup_x2         
        //   805: pop            
        //   806: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   809: iconst_1       
        //   810: swap           
        //   811: aastore        
        //   812: dup_x1         
        //   813: swap           
        //   814: iconst_0       
        //   815: swap           
        //   816: aastore        
        //   817: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_s:([Ljava/lang/Object;)V
        //   820: lload_2        
        //   821: lconst_0       
        //   822: lcmp           
        //   823: ifle            839
        //   826: aload           17
        //   828: ifnonnull       846
        //   831: aload_0        
        //   832: iconst_0       
        //   833: anewarray       Ljava/lang/Object;
        //   836: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.Vulcan_f:([Ljava/lang/Object;)V
        //   839: goto            846
        //   842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   845: athrow         
        //   846: return         
        //    StackMapTable: 00 37 FF 00 CE 00 0D 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 1B 5C 01 FF 00 95 00 10 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 10 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 00 02 01 07 00 69 4E 07 00 18 03 41 01 FF 00 01 00 10 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 00 02 01 07 00 69 48 07 00 18 03 40 01 02 40 01 FF 00 21 00 11 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 01 00 01 07 00 18 03 5D 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 14 00 12 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 01 01 00 02 01 07 00 69 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 01 01 00 02 01 07 00 69 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 23 00 12 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 03 03 01 01 01 01 01 00 02 07 00 02 07 00 69 21 07 42 07 00 18 FF 00 03 00 0B 07 00 02 07 00 67 04 07 00 20 04 04 04 04 04 04 07 00 69 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  177    203    206    210    Ljava/lang/RuntimeException;
        //  200    233    236    240    Ljava/lang/RuntimeException;
        //  210    243    246    250    Ljava/lang/RuntimeException;
        //  240    273    276    280    Ljava/lang/RuntimeException;
        //  250    283    286    290    Ljava/lang/RuntimeException;
        //  478    494    497    501    Ljava/lang/RuntimeException;
        //  491    506    509    513    Ljava/lang/RuntimeException;
        //  513    527    530    534    Ljava/lang/RuntimeException;
        //  536    544    547    551    Ljava/lang/RuntimeException;
        //  558    587    590    594    Ljava/lang/RuntimeException;
        //  584    621    624    628    Ljava/lang/RuntimeException;
        //  594    631    634    638    Ljava/lang/RuntimeException;
        //  645    661    664    668    Ljava/lang/RuntimeException;
        //  670    684    687    691    Ljava/lang/RuntimeException;
        //  693    701    704    708    Ljava/lang/RuntimeException;
        //  698    720    723    727    Ljava/lang/RuntimeException;
        //  708    750    753    757    Ljava/lang/RuntimeException;
        //  761    839    842    846    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0210:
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
        final int length = (s = "/_]\u0018X\bkWP\u0014\u0004z\\2").length();
        int char1 = 5;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 105);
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
                                case 0 -> 102;
                                case 1 -> 91;
                                case 2 -> 85;
                                case 3 -> 9;
                                case 4 -> 12;
                                case 5 -> 75;
                                default -> 111;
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
