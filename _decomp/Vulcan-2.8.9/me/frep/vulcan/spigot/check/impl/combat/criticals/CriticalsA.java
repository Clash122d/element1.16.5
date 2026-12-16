// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.criticals;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Criticals", type = 'A', complexType = "Ground", description = "Tried to hit Critical hit on ground.")
public class CriticalsA extends AbstractCheck
{
    private static final String[] b;
    
    public CriticalsA(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          46507136319829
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_L:()I
        //    52: istore          13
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
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifeq            115
        //    78: ifeq            705
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iload           13
        //    91: ifeq            127
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_j:([Ljava/lang/Object;)I
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_2       
        //   116: if_icmpge       705
        //   119: aload_0        
        //   120: goto            127
        //   123: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   144: invokestatic    java/lang/Math.abs:(D)D
        //   147: dstore          14
        //   149: aload_0        
        //   150: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   153: iconst_0       
        //   154: anewarray       Ljava/lang/Object;
        //   157: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   167: ldc2_w          0.015625
        //   170: drem           
        //   171: dstore          16
        //   173: aload_0        
        //   174: bipush          16
        //   176: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   179: dup            
        //   180: iconst_0       
        //   181: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   184: aastore        
        //   185: dup            
        //   186: iconst_1       
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   190: aastore        
        //   191: dup            
        //   192: iconst_2       
        //   193: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   196: aastore        
        //   197: dup            
        //   198: iconst_3       
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   202: aastore        
        //   203: dup            
        //   204: iconst_4       
        //   205: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   208: aastore        
        //   209: dup            
        //   210: iconst_5       
        //   211: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   214: aastore        
        //   215: dup            
        //   216: bipush          6
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   221: aastore        
        //   222: dup            
        //   223: bipush          7
        //   225: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   228: aastore        
        //   229: dup            
        //   230: bipush          8
        //   232: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   235: aastore        
        //   236: dup            
        //   237: bipush          9
        //   239: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   242: aastore        
        //   243: dup            
        //   244: bipush          10
        //   246: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   249: aastore        
        //   250: dup            
        //   251: bipush          11
        //   253: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   256: aastore        
        //   257: dup            
        //   258: bipush          12
        //   260: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   263: aastore        
        //   264: dup            
        //   265: bipush          13
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan_D.FARMLAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   270: aastore        
        //   271: dup            
        //   272: bipush          14
        //   274: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   277: aastore        
        //   278: dup            
        //   279: bipush          15
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   284: aastore        
        //   285: lload           9
        //   287: iconst_2       
        //   288: anewarray       Ljava/lang/Object;
        //   291: dup_x2         
        //   292: dup_x2         
        //   293: pop            
        //   294: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   297: iconst_1       
        //   298: swap           
        //   299: aastore        
        //   300: dup_x1         
        //   301: swap           
        //   302: iconst_0       
        //   303: swap           
        //   304: aastore        
        //   305: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_H:([Ljava/lang/Object;)Z
        //   308: iload           13
        //   310: ifeq            364
        //   313: ifne            363
        //   316: goto            323
        //   319: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   322: athrow         
        //   323: aload_0        
        //   324: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   327: iconst_0       
        //   328: anewarray       Ljava/lang/Object;
        //   331: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   334: iconst_0       
        //   335: anewarray       Ljava/lang/Object;
        //   338: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yQ:([Ljava/lang/Object;)Z
        //   341: iload           13
        //   343: ifeq            364
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: ifeq            367
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: iconst_1       
        //   364: goto            368
        //   367: iconst_0       
        //   368: istore          18
        //   370: dload           14
        //   372: ldc2_w          7.504558659832128E-4
        //   375: dsub           
        //   376: invokestatic    java/lang/Math.abs:(D)D
        //   379: ldc2_w          0.001
        //   382: dcmpg          
        //   383: iload           13
        //   385: lload_3        
        //   386: lconst_0       
        //   387: lcmp           
        //   388: ifle            413
        //   391: ifeq            411
        //   394: ifge            405
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: return         
        //   405: dload           14
        //   407: ldc2_w          0.001
        //   410: dcmpg          
        //   411: iload           13
        //   413: ifeq            505
        //   416: ifge            492
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: dload           14
        //   428: dconst_0       
        //   429: dcmpl          
        //   430: iload           13
        //   432: lload_3        
        //   433: lconst_0       
        //   434: lcmp           
        //   435: ifle            507
        //   438: ifeq            505
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: lload_3        
        //   449: lconst_0       
        //   450: lcmp           
        //   451: ifle            498
        //   454: ifle            492
        //   457: goto            464
        //   460: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   463: athrow         
        //   464: dload           16
        //   466: ldc2_w          1.0E-5
        //   469: dcmpg          
        //   470: iload           13
        //   472: ifeq            521
        //   475: goto            482
        //   478: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   481: athrow         
        //   482: iflt            520
        //   485: goto            492
        //   488: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: dload           14
        //   494: ldc2_w          0.0625
        //   497: dcmpl          
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: iload           13
        //   507: ifeq            521
        //   510: ifne            524
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: iconst_1       
        //   521: goto            525
        //   524: iconst_0       
        //   525: istore          19
        //   527: iload           19
        //   529: iload           13
        //   531: lload_3        
        //   532: lconst_0       
        //   533: lcmp           
        //   534: ifle            554
        //   537: ifeq            552
        //   540: ifeq            690
        //   543: goto            550
        //   546: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   549: athrow         
        //   550: iload           18
        //   552: iload           13
        //   554: ifeq            616
        //   557: ifne            690
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: aload_0        
        //   568: lload_3        
        //   569: lconst_0       
        //   570: lcmp           
        //   571: ifle            620
        //   574: iload           13
        //   576: ifeq            620
        //   579: goto            586
        //   582: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   585: athrow         
        //   586: lload           11
        //   588: iconst_1       
        //   589: anewarray       Ljava/lang/Object;
        //   592: dup_x2         
        //   593: dup_x2         
        //   594: pop            
        //   595: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   598: iconst_0       
        //   599: swap           
        //   600: aastore        
        //   601: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_p:([Ljava/lang/Object;)D
        //   604: aload_0        
        //   605: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_A:D
        //   608: dcmpl          
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: ifle            705
        //   619: aload_0        
        //   620: new             Ljava/lang/StringBuilder;
        //   623: dup            
        //   624: invokespecial   java/lang/StringBuilder.<init>:()V
        //   627: getstatic       me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.b:[Ljava/lang/String;
        //   630: iconst_1       
        //   631: aaload         
        //   632: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   635: dload           14
        //   637: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   640: getstatic       me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.b:[Ljava/lang/String;
        //   643: iconst_0       
        //   644: aaload         
        //   645: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   648: dload           16
        //   650: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   653: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   656: lload           5
        //   658: iconst_2       
        //   659: anewarray       Ljava/lang/Object;
        //   662: dup_x2         
        //   663: dup_x2         
        //   664: pop            
        //   665: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   668: iconst_1       
        //   669: swap           
        //   670: aastore        
        //   671: dup_x1         
        //   672: swap           
        //   673: iconst_0       
        //   674: swap           
        //   675: aastore        
        //   676: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_s:([Ljava/lang/Object;)V
        //   679: lload_3        
        //   680: lconst_0       
        //   681: lcmp           
        //   682: ifle            698
        //   685: iload           13
        //   687: ifne            705
        //   690: aload_0        
        //   691: iconst_0       
        //   692: anewarray       Ljava/lang/Object;
        //   695: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.Vulcan_f:([Ljava/lang/Object;)V
        //   698: goto            705
        //   701: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   704: athrow         
        //   705: return         
        //    StackMapTable: 00 38 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 47 07 00 18 43 07 00 02 FF 00 BF 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 1F 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 01 00 01 07 00 18 03 00 45 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 01 00 02 01 01 48 07 00 18 03 51 07 00 18 43 01 4B 07 00 18 03 4D 07 00 18 43 01 45 07 00 18 03 45 01 42 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 03 03 01 01 00 02 01 01 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 45 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     108    111    115    Ljava/lang/RuntimeException;
        //  115    120    123    127    Ljava/lang/RuntimeException;
        //  173    316    319    323    Ljava/lang/RuntimeException;
        //  313    346    349    353    Ljava/lang/RuntimeException;
        //  323    356    359    363    Ljava/lang/RuntimeException;
        //  370    397    400    404    Ljava/lang/RuntimeException;
        //  411    419    422    426    Ljava/lang/RuntimeException;
        //  416    441    444    448    Ljava/lang/RuntimeException;
        //  426    457    460    464    Ljava/lang/RuntimeException;
        //  448    475    478    482    Ljava/lang/RuntimeException;
        //  464    485    488    492    Ljava/lang/RuntimeException;
        //  482    498    501    505    Ljava/lang/RuntimeException;
        //  505    513    516    520    Ljava/lang/RuntimeException;
        //  527    543    546    550    Ljava/lang/RuntimeException;
        //  552    560    563    567    Ljava/lang/RuntimeException;
        //  557    579    582    586    Ljava/lang/RuntimeException;
        //  567    609    612    616    Ljava/lang/RuntimeException;
        //  620    698    701    705    Ljava/lang/RuntimeException;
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "ujUH,K'h\u00071bVX8~u").length();
        int char1 = 8;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 22);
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
                                case 0 -> 67;
                                case 1 -> 17;
                                case 2 -> 44;
                                case 3 -> 58;
                                case 4 -> 79;
                                case 5 -> 49;
                                default -> 94;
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
