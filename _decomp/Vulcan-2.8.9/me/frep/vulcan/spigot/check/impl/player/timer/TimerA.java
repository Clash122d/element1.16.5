// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.timer;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_sR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Timer", type = 'A', complexType = "Average", description = "Increased game speed.")
public class TimerA extends AbstractCheck
{
    private final Vulcan_sR Vulcan_p;
    private long Vulcan_z;
    private static final String[] b;
    
    public TimerA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_p = new Vulcan_sR(50);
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
        //    21: ldc2_w          93857062806061
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          38415638806639
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          118241852980247
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          99927444616179
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          111366497619682
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          139869895474552
        //    59: lxor           
        //    60: lstore          15
        //    62: dup2           
        //    63: ldc2_w          101805075176407
        //    66: lxor           
        //    67: lstore          17
        //    69: dup2           
        //    70: ldc2_w          127598532482992
        //    73: lxor           
        //    74: lstore          19
        //    76: pop2           
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_v:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    80: astore          21
        //    82: aload_2        
        //    83: lload           7
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   101: aload           21
        //   103: ifnonnull       178
        //   106: ifne            163
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_2        
        //   117: lload           9
        //   119: iconst_1       
        //   120: anewarray       Ljava/lang/Object;
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //   135: aload           21
        //   137: ifnonnull       648
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: lload_3        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: iflt            641
        //   153: ifeq            622
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   162: athrow         
        //   163: aload_0        
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_n:([Ljava/lang/Object;)Z
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   177: athrow         
        //   178: aload           21
        //   180: lload_3        
        //   181: lconst_0       
        //   182: lcmp           
        //   183: iflt            650
        //   186: ifnonnull       648
        //   189: ifne            622
        //   192: goto            199
        //   195: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   198: athrow         
        //   199: invokestatic    java/lang/System.currentTimeMillis:()J
        //   202: aload_0        
        //   203: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_z:J
        //   206: lsub           
        //   207: lstore          22
        //   209: aload_0        
        //   210: iconst_3       
        //   211: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   214: dup            
        //   215: iconst_0       
        //   216: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   219: aastore        
        //   220: dup            
        //   221: iconst_1       
        //   222: getstatic       me/frep/vulcan/spigot/Vulcan_D.TPS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   225: aastore        
        //   226: dup            
        //   227: iconst_2       
        //   228: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   231: aastore        
        //   232: lload           17
        //   234: iconst_2       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   244: iconst_1       
        //   245: swap           
        //   246: aastore        
        //   247: dup_x1         
        //   248: swap           
        //   249: iconst_0       
        //   250: swap           
        //   251: aastore        
        //   252: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_H:([Ljava/lang/Object;)Z
        //   255: istore          24
        //   257: aload_0        
        //   258: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   261: iconst_0       
        //   262: anewarray       Ljava/lang/Object;
        //   265: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   268: iconst_0       
        //   269: anewarray       Ljava/lang/Object;
        //   272: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)Z
        //   275: aload           21
        //   277: lload_3        
        //   278: lconst_0       
        //   279: lcmp           
        //   280: iflt            305
        //   283: ifnonnull       303
        //   286: ifeq            297
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: return         
        //   297: lload           22
        //   299: ldc2_w          4
        //   302: lcmp           
        //   303: aload           21
        //   305: ifnonnull       396
        //   308: ifle            362
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: iload           24
        //   320: aload           21
        //   322: ifnonnull       396
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: ifne            362
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: aload_0        
        //   343: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_p:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   346: lload           22
        //   348: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   351: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   354: pop            
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: aload_0        
        //   363: aload           21
        //   365: ifnonnull       611
        //   368: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_p:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   371: lload           13
        //   373: iconst_1       
        //   374: anewarray       Ljava/lang/Object;
        //   377: dup_x2         
        //   378: dup_x2         
        //   379: pop            
        //   380: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   383: iconst_0       
        //   384: swap           
        //   385: aastore        
        //   386: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.Vulcan_Z:([Ljava/lang/Object;)Z
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: ifeq            610
        //   399: aload_0        
        //   400: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_p:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   403: lload           15
        //   405: iconst_2       
        //   406: anewarray       Ljava/lang/Object;
        //   409: dup_x2         
        //   410: dup_x2         
        //   411: pop            
        //   412: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   415: iconst_1       
        //   416: swap           
        //   417: aastore        
        //   418: dup_x1         
        //   419: swap           
        //   420: iconst_0       
        //   421: swap           
        //   422: aastore        
        //   423: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_A:([Ljava/lang/Object;)D
        //   426: dstore          25
        //   428: ldc2_w          50.0
        //   431: dload           25
        //   433: ddiv           
        //   434: dstore          27
        //   436: dload           27
        //   438: ldc2_w          100.0
        //   441: dmul           
        //   442: dstore          29
        //   444: dload           27
        //   446: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ql:D
        //   449: dcmpl          
        //   450: lload_3        
        //   451: lconst_0       
        //   452: lcmp           
        //   453: iflt            520
        //   456: aload           21
        //   458: ifnonnull       520
        //   461: iflt            595
        //   464: goto            471
        //   467: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   470: athrow         
        //   471: aload_0        
        //   472: lload_3        
        //   473: lconst_0       
        //   474: lcmp           
        //   475: ifle            611
        //   478: aload           21
        //   480: ifnonnull       611
        //   483: goto            490
        //   486: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   489: athrow         
        //   490: lload           19
        //   492: iconst_1       
        //   493: anewarray       Ljava/lang/Object;
        //   496: dup_x2         
        //   497: dup_x2         
        //   498: pop            
        //   499: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   502: iconst_0       
        //   503: swap           
        //   504: aastore        
        //   505: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_p:([Ljava/lang/Object;)D
        //   508: aload_0        
        //   509: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_A:D
        //   512: dcmpl          
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: ifle            610
        //   523: aload_0        
        //   524: new             Ljava/lang/StringBuilder;
        //   527: dup            
        //   528: invokespecial   java/lang/StringBuilder.<init>:()V
        //   531: getstatic       me/frep/vulcan/spigot/check/impl/player/timer/TimerA.b:[Ljava/lang/String;
        //   534: iconst_0       
        //   535: aaload         
        //   536: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   539: dload           29
        //   541: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   544: getstatic       me/frep/vulcan/spigot/check/impl/player/timer/TimerA.b:[Ljava/lang/String;
        //   547: iconst_1       
        //   548: aaload         
        //   549: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   552: lload           22
        //   554: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   557: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   560: lload           11
        //   562: iconst_2       
        //   563: anewarray       Ljava/lang/Object;
        //   566: dup_x2         
        //   567: dup_x2         
        //   568: pop            
        //   569: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   572: iconst_1       
        //   573: swap           
        //   574: aastore        
        //   575: dup_x1         
        //   576: swap           
        //   577: iconst_0       
        //   578: swap           
        //   579: aastore        
        //   580: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_s:([Ljava/lang/Object;)V
        //   583: aload           21
        //   585: ifnull          610
        //   588: goto            595
        //   591: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   594: athrow         
        //   595: aload_0        
        //   596: iconst_0       
        //   597: anewarray       Ljava/lang/Object;
        //   600: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_f:([Ljava/lang/Object;)V
        //   603: goto            610
        //   606: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   609: athrow         
        //   610: aload_0        
        //   611: invokestatic    java/lang/System.currentTimeMillis:()J
        //   614: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_z:J
        //   617: aload           21
        //   619: ifnull          684
        //   622: aload_2        
        //   623: lload           5
        //   625: iconst_1       
        //   626: anewarray       Ljava/lang/Object;
        //   629: dup_x2         
        //   630: dup_x2         
        //   631: pop            
        //   632: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   635: iconst_0       
        //   636: swap           
        //   637: aastore        
        //   638: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_o:([Ljava/lang/Object;)Z
        //   641: goto            648
        //   644: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   647: athrow         
        //   648: aload           21
        //   650: ifnonnull       683
        //   653: ifeq            684
        //   656: goto            663
        //   659: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   662: athrow         
        //   663: aload_0        
        //   664: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerA.Vulcan_p:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   667: ldc2_w          150
        //   670: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   673: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   676: goto            683
        //   679: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   682: athrow         
        //   683: pop            
        //   684: return         
        //    StackMapTable: 00 2E FF 00 70 00 0D 07 00 02 07 00 4D 07 00 2B 04 04 04 04 04 04 04 04 04 07 00 4F 00 01 07 00 23 03 5A 07 00 23 43 01 4B 07 00 23 03 4A 07 00 23 43 01 50 07 00 23 03 FF 00 5C 00 0F 07 00 02 07 00 4D 07 00 2B 04 04 04 04 04 04 04 04 04 07 00 4F 04 01 00 01 07 00 23 03 00 45 01 FF 00 01 00 0F 07 00 02 07 00 4D 07 00 2B 04 04 04 04 04 04 04 04 04 07 00 4F 04 01 00 02 01 07 00 4F 48 07 00 23 03 49 07 00 23 43 01 45 07 00 23 03 4F 07 00 23 03 5D 07 00 23 43 01 FF 00 46 00 12 07 00 02 07 00 4D 07 00 2B 04 04 04 04 04 04 04 04 04 07 00 4F 04 01 03 03 03 00 01 07 00 23 03 4E 07 00 23 43 07 00 02 59 07 00 23 43 01 F7 00 46 07 00 23 03 4A 07 00 23 F8 00 03 40 07 00 02 F9 00 0A 52 01 42 07 00 23 43 01 FF 00 01 00 0D 07 00 02 07 00 4D 07 00 2B 04 04 04 04 04 04 04 04 04 07 00 4F 00 02 01 07 00 4F 48 07 00 23 03 4F 07 00 23 43 01 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  82     109    112    116    Ljava/lang/RuntimeException;
        //  106    140    143    147    Ljava/lang/RuntimeException;
        //  116    156    159    163    Ljava/lang/RuntimeException;
        //  147    171    174    178    Ljava/lang/RuntimeException;
        //  178    192    195    199    Ljava/lang/RuntimeException;
        //  257    289    292    296    Ljava/lang/RuntimeException;
        //  303    311    314    318    Ljava/lang/RuntimeException;
        //  308    325    328    332    Ljava/lang/RuntimeException;
        //  318    335    338    342    Ljava/lang/RuntimeException;
        //  332    355    358    362    Ljava/lang/RuntimeException;
        //  362    389    392    396    Ljava/lang/RuntimeException;
        //  444    464    467    471    Ljava/lang/RuntimeException;
        //  461    483    486    490    Ljava/lang/RuntimeException;
        //  471    513    516    520    Ljava/lang/RuntimeException;
        //  520    588    591    595    Ljava/lang/RuntimeException;
        //  523    603    606    610    Ljava/lang/RuntimeException;
        //  611    641    644    648    Ljava/lang/RuntimeException;
        //  648    656    659    663    Ljava/lang/RuntimeException;
        //  653    676    679    683    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0116:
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
        final int length = (s = "ds\u001f\u001a\u001d@\b2#\u001e\u001a\u0015\u001c}*").length();
        int char1 = 6;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 36);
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
                                case 0 -> 51;
                                case 1 -> 39;
                                case 2 -> 94;
                                case 3 -> 91;
                                case 4 -> 93;
                                case 5 -> 89;
                                default -> 32;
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
