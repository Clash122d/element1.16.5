// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.timer;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Timer", type = 'D', complexType = "Balance", description = "Increased game speed.")
public class TimerD extends AbstractCheck
{
    private long Vulcan_x;
    private long Vulcan_r;
    private int Vulcan_g;
    private static AbstractCheck[] Vulcan_I;
    private static final long b;
    private static final String[] d;
    
    public TimerD(final Vulcan_eR vulcan_eR) {
        final long n = TimerD.b ^ 0x32521669C7EBL;
        super(vulcan_eR);
        final AbstractCheck[] vulcan_v = Vulcan_v();
        this.Vulcan_x = 0L;
        this.Vulcan_r = 0L;
        this.Vulcan_g = 0;
        if (vulcan_v != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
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
        //    22: ldc2_w          93857062806061
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          118241852980247
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          99927444616179
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          73311158974746
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          101805075176407
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          127598532482992
        //    67: lxor           
        //    68: lstore          17
        //    70: pop2           
        //    71: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_v:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    74: astore          19
        //    76: aload           4
        //    78: lload           7
        //    80: iconst_1       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    90: iconst_0       
        //    91: swap           
        //    92: aastore        
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    96: aload           19
        //    98: ifnonnull       174
        //   101: ifne            159
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aload           4
        //   113: lload           9
        //   115: iconst_1       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   125: iconst_0       
        //   126: swap           
        //   127: aastore        
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //   131: aload           19
        //   133: ifnonnull       800
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: lload_2        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: iflt            793
        //   149: ifeq            773
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: aload_0        
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_n:([Ljava/lang/Object;)Z
        //   167: goto            174
        //   170: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   173: athrow         
        //   174: aload           19
        //   176: lload_2        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: ifle            808
        //   182: ifnonnull       800
        //   185: ifne            773
        //   188: goto            195
        //   191: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: invokestatic    java/lang/System.currentTimeMillis:()J
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_x:J
        //   202: lsub           
        //   203: lstore          20
        //   205: aload_0        
        //   206: iconst_3       
        //   207: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   210: dup            
        //   211: iconst_0       
        //   212: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   215: aastore        
        //   216: dup            
        //   217: iconst_1       
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_D.TPS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   221: aastore        
        //   222: dup            
        //   223: iconst_2       
        //   224: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   227: aastore        
        //   228: lload           15
        //   230: iconst_2       
        //   231: anewarray       Ljava/lang/Object;
        //   234: dup_x2         
        //   235: dup_x2         
        //   236: pop            
        //   237: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   240: iconst_1       
        //   241: swap           
        //   242: aastore        
        //   243: dup_x1         
        //   244: swap           
        //   245: iconst_0       
        //   246: swap           
        //   247: aastore        
        //   248: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_H:([Ljava/lang/Object;)Z
        //   251: istore          22
        //   253: aload_0        
        //   254: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   257: iconst_0       
        //   258: anewarray       Ljava/lang/Object;
        //   261: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   264: iconst_0       
        //   265: anewarray       Ljava/lang/Object;
        //   268: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)Z
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            311
        //   277: aload           19
        //   279: ifnonnull       311
        //   282: ifeq            293
        //   285: goto            292
        //   288: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: return         
        //   293: aload_0        
        //   294: aload           19
        //   296: ifnonnull       756
        //   299: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_x:J
        //   302: lconst_0       
        //   303: lcmp           
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: lload_2        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: iflt            322
        //   317: ifeq            745
        //   320: iload           22
        //   322: aload           19
        //   324: lload_2        
        //   325: lconst_0       
        //   326: lcmp           
        //   327: iflt            390
        //   330: ifnonnull       388
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: ifne            745
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: aload_0        
        //   351: dup            
        //   352: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   355: ldc2_w          50
        //   358: ladd           
        //   359: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   362: aload_0        
        //   363: dup            
        //   364: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   367: lload           20
        //   369: lsub           
        //   370: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   377: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M8:J
        //   380: lcmp           
        //   381: goto            388
        //   384: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: aload           19
        //   390: lload_2        
        //   391: lconst_0       
        //   392: lcmp           
        //   393: iflt            611
        //   396: ifnonnull       603
        //   399: ifle            569
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: aload_0        
        //   410: aload           19
        //   412: lload_2        
        //   413: lconst_0       
        //   414: lcmp           
        //   415: iflt            559
        //   418: ifnonnull       555
        //   421: goto            428
        //   424: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: lload_2        
        //   429: lconst_0       
        //   430: lcmp           
        //   431: ifle            548
        //   434: lload           17
        //   436: iconst_1       
        //   437: anewarray       Ljava/lang/Object;
        //   440: dup_x2         
        //   441: dup_x2         
        //   442: pop            
        //   443: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   446: iconst_0       
        //   447: swap           
        //   448: aastore        
        //   449: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_p:([Ljava/lang/Object;)D
        //   452: aload_0        
        //   453: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_A:D
        //   456: dcmpl          
        //   457: ifle            547
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: aload_0        
        //   468: lload_2        
        //   469: lconst_0       
        //   470: lcmp           
        //   471: ifle            563
        //   474: new             Ljava/lang/StringBuilder;
        //   477: dup            
        //   478: invokespecial   java/lang/StringBuilder.<init>:()V
        //   481: getstatic       me/frep/vulcan/spigot/check/impl/player/timer/TimerD.d:[Ljava/lang/String;
        //   484: iconst_0       
        //   485: aaload         
        //   486: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   489: aload_0        
        //   490: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   493: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   496: getstatic       me/frep/vulcan/spigot/check/impl/player/timer/TimerD.d:[Ljava/lang/String;
        //   499: iconst_1       
        //   500: aaload         
        //   501: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   504: lload           20
        //   506: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   509: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   512: lload           11
        //   514: iconst_2       
        //   515: anewarray       Ljava/lang/Object;
        //   518: dup_x2         
        //   519: dup_x2         
        //   520: pop            
        //   521: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   524: iconst_1       
        //   525: swap           
        //   526: aastore        
        //   527: dup_x1         
        //   528: swap           
        //   529: iconst_0       
        //   530: swap           
        //   531: aastore        
        //   532: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_s:([Ljava/lang/Object;)V
        //   535: aload           19
        //   537: ifnull          562
        //   540: goto            547
        //   543: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   546: athrow         
        //   547: aload_0        
        //   548: goto            555
        //   551: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   554: athrow         
        //   555: iconst_0       
        //   556: anewarray       Ljava/lang/Object;
        //   559: invokevirtual   me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_f:([Ljava/lang/Object;)V
        //   562: aload_0        
        //   563: ldc2_w          -200
        //   566: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   569: aload_0        
        //   570: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   573: iconst_0       
        //   574: anewarray       Ljava/lang/Object;
        //   577: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   580: lload           13
        //   582: iconst_2       
        //   583: anewarray       Ljava/lang/Object;
        //   586: dup_x2         
        //   587: dup_x2         
        //   588: pop            
        //   589: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   592: iconst_1       
        //   593: swap           
        //   594: aastore        
        //   595: dup_x1         
        //   596: swap           
        //   597: iconst_0       
        //   598: swap           
        //   599: aastore        
        //   600: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_E:([Ljava/lang/Object;)Z
        //   603: lload_2        
        //   604: lconst_0       
        //   605: lcmp           
        //   606: ifle            723
        //   609: aload           19
        //   611: ifnonnull       723
        //   614: ifeq            690
        //   617: goto            624
        //   620: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   623: athrow         
        //   624: aload_0        
        //   625: aload           19
        //   627: ifnonnull       756
        //   630: goto            637
        //   633: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   636: athrow         
        //   637: lload_2        
        //   638: lconst_0       
        //   639: lcmp           
        //   640: ifle            746
        //   643: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   646: sipush          400
        //   649: irem           
        //   650: ifne            745
        //   653: goto            660
        //   656: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   659: athrow         
        //   660: aload_0        
        //   661: ldc2_w          -200
        //   664: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   667: aload_0        
        //   668: iconst_0       
        //   669: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   672: lload_2        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: iflt            755
        //   678: aload           19
        //   680: ifnull          745
        //   683: goto            690
        //   686: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   689: athrow         
        //   690: aload_0        
        //   691: lload_2        
        //   692: lconst_0       
        //   693: lcmp           
        //   694: ifle            756
        //   697: aload           19
        //   699: ifnonnull       756
        //   702: goto            709
        //   705: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   708: athrow         
        //   709: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   712: sipush          3000
        //   715: irem           
        //   716: goto            723
        //   719: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   722: athrow         
        //   723: ifne            745
        //   726: aload_0        
        //   727: ldc2_w          -200
        //   730: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   733: aload_0        
        //   734: iconst_0       
        //   735: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   738: goto            745
        //   741: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   744: athrow         
        //   745: aload_0        
        //   746: dup            
        //   747: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   750: iconst_1       
        //   751: iadd           
        //   752: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_g:I
        //   755: aload_0        
        //   756: invokestatic    java/lang/System.currentTimeMillis:()J
        //   759: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_x:J
        //   762: lload_2        
        //   763: lconst_0       
        //   764: lcmp           
        //   765: iflt            887
        //   768: aload           19
        //   770: ifnull          887
        //   773: aload           4
        //   775: lload           5
        //   777: iconst_1       
        //   778: anewarray       Ljava/lang/Object;
        //   781: dup_x2         
        //   782: dup_x2         
        //   783: pop            
        //   784: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   787: iconst_0       
        //   788: swap           
        //   789: aastore        
        //   790: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_o:([Ljava/lang/Object;)Z
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: lload_2        
        //   801: lconst_0       
        //   802: lcmp           
        //   803: iflt            835
        //   806: aload           19
        //   808: ifnonnull       835
        //   811: ifeq            887
        //   814: goto            821
        //   817: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   820: athrow         
        //   821: iconst_0       
        //   822: anewarray       Ljava/lang/Object;
        //   825: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   828: goto            835
        //   831: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   834: athrow         
        //   835: ifeq            868
        //   838: aload_0        
        //   839: dup            
        //   840: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   843: ldc2_w          150
        //   846: lsub           
        //   847: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   850: lload_2        
        //   851: lconst_0       
        //   852: lcmp           
        //   853: ifle            887
        //   856: aload           19
        //   858: ifnull          887
        //   861: goto            868
        //   864: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   867: athrow         
        //   868: aload_0        
        //   869: dup            
        //   870: getfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   873: ldc2_w          50
        //   876: lsub           
        //   877: putfield        me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_r:J
        //   880: goto            887
        //   883: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   886: athrow         
        //   887: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   890: lload_2        
        //   891: lconst_0       
        //   892: lcmp           
        //   893: iflt            900
        //   896: ifeq            913
        //   899: iconst_4       
        //   900: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //   903: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.Vulcan_z:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //   906: goto            913
        //   909: invokestatic    me/frep/vulcan/spigot/check/impl/player/timer/TimerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   912: athrow         
        //   913: return         
        //    StackMapTable: 00 49 FF 00 6B 00 0C 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 00 01 07 00 39 03 5B 07 00 39 43 01 4B 07 00 39 03 4A 07 00 39 43 01 50 07 00 39 03 FF 00 5C 00 0E 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 04 01 00 01 07 00 39 03 00 4D 07 00 39 43 01 4A 01 4D 07 00 39 43 01 45 07 00 39 03 61 07 00 39 43 01 FF 00 01 00 0E 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 04 01 00 02 01 07 00 35 4E 07 00 39 03 4E 07 00 39 43 07 00 02 62 07 00 39 03 F7 00 4B 07 00 39 03 40 07 00 02 42 07 00 39 43 07 00 02 FF 00 03 00 0E 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 04 01 00 02 07 00 02 07 00 5B 02 40 07 00 02 05 61 01 FF 00 07 00 0E 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 04 01 00 02 01 07 00 35 48 07 00 39 03 48 07 00 39 43 07 00 02 52 07 00 39 03 59 07 00 39 03 4E 07 00 39 43 07 00 02 49 07 00 39 43 01 51 07 00 39 03 40 07 00 02 08 40 07 00 02 F9 00 10 53 01 42 07 00 39 43 01 FF 00 07 00 0C 07 00 02 07 00 5B 04 07 00 41 04 04 04 04 04 04 04 07 00 35 00 02 01 07 00 35 48 07 00 39 03 49 07 00 39 43 01 5C 07 00 39 03 4E 07 00 39 03 4C 01 48 07 00 39 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     104    107    111    Ljava/lang/RuntimeException;
        //  101    136    139    143    Ljava/lang/RuntimeException;
        //  111    152    155    159    Ljava/lang/RuntimeException;
        //  143    167    170    174    Ljava/lang/RuntimeException;
        //  174    188    191    195    Ljava/lang/RuntimeException;
        //  253    285    288    292    Ljava/lang/RuntimeException;
        //  293    304    307    311    Ljava/lang/RuntimeException;
        //  311    333    336    340    Ljava/lang/RuntimeException;
        //  320    343    346    350    Ljava/lang/RuntimeException;
        //  340    381    384    388    Ljava/lang/RuntimeException;
        //  388    402    405    409    Ljava/lang/RuntimeException;
        //  399    421    424    428    Ljava/lang/RuntimeException;
        //  409    460    463    467    Ljava/lang/RuntimeException;
        //  428    540    543    547    Ljava/lang/RuntimeException;
        //  467    548    551    555    Ljava/lang/RuntimeException;
        //  603    617    620    624    Ljava/lang/RuntimeException;
        //  614    630    633    637    Ljava/lang/RuntimeException;
        //  624    653    656    660    Ljava/lang/RuntimeException;
        //  637    683    686    690    Ljava/lang/RuntimeException;
        //  660    702    705    709    Ljava/lang/RuntimeException;
        //  690    716    719    723    Ljava/lang/RuntimeException;
        //  723    738    741    745    Ljava/lang/RuntimeException;
        //  756    793    796    800    Ljava/lang/RuntimeException;
        //  800    814    817    821    Ljava/lang/RuntimeException;
        //  811    828    831    835    Ljava/lang/RuntimeException;
        //  835    861    864    868    Ljava/lang/RuntimeException;
        //  838    880    883    887    Ljava/lang/RuntimeException;
        //  887    906    909    913    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0111:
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
    
    public static void Vulcan_z(final AbstractCheck[] vulcan_I) {
        TimerD.Vulcan_I = vulcan_I;
    }
    
    public static AbstractCheck[] Vulcan_v() {
        return TimerD.Vulcan_I;
    }
    
    static {
        b = Vulcan_a.a(9090559639515088802L, 9187410554843878138L, MethodHandles.lookup().lookupClass()).a(183698868921683L);
        final AbstractCheck[] array = null;
        final long n = TimerD.b ^ 0x5417A43ED7E5L;
        Vulcan_z(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u0098Y\u0084&\\\u00863±\u00de\u00d4BW\u0098Rx\u0085\b\u00c4\u00d5\u0000\u00cf \u001a\u00c7½").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
