// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'F', complexType = "Switch", experimental = false, description = "Switching targets too quickly.")
public class KillAuraF extends AbstractCheck
{
    private int Vulcan_K;
    private int Vulcan_H;
    private int Vulcan_C;
    private long Vulcan_o;
    private static final String[] b;
    
    public KillAuraF(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_o = -1L;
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
        //    22: ldc2_w          87751047727932
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          99927444616179
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          8922562637652
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          46507136319829
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          84912472943740
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          127598532482992
        //    67: lxor           
        //    68: lstore          17
        //    70: pop2           
        //    71: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    74: astore          19
        //    76: aload           4
        //    78: lload           13
        //    80: iconst_1       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    90: iconst_0       
        //    91: swap           
        //    92: aastore        
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    96: aload           19
        //    98: ifnonnull       286
        //   101: ifeq            266
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: aload_0        
        //   112: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   122: astore          21
        //   124: aload           21
        //   126: aload           19
        //   128: lload_2        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: ifle            190
        //   134: ifnonnull       175
        //   137: lload           5
        //   139: iconst_1       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x2         
        //   144: dup_x2         
        //   145: pop            
        //   146: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   155: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   158: if_acmpeq       173
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: return         
        //   169: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: aload           21
        //   175: lload           11
        //   177: iconst_1       
        //   178: anewarray       Ljava/lang/Object;
        //   181: dup_x2         
        //   182: dup_x2         
        //   183: pop            
        //   184: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   187: iconst_0       
        //   188: swap           
        //   189: aastore        
        //   190: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)I
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_K:I
        //   197: if_icmpeq       214
        //   200: aload_0        
        //   201: invokestatic    java/lang/System.currentTimeMillis:()J
        //   204: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_o:J
        //   207: goto            214
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: dup            
        //   216: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   219: iconst_1       
        //   220: iadd           
        //   221: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   224: aload_0        
        //   225: aload           21
        //   227: lload           11
        //   229: iconst_1       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   239: iconst_0       
        //   240: swap           
        //   241: aastore        
        //   242: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)I
        //   245: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_K:I
        //   248: aload           19
        //   250: ifnull          835
        //   253: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   256: istore          20
        //   258: iinc            20, 1
        //   261: iload           20
        //   263: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   266: aload           4
        //   268: lload           15
        //   270: iconst_1       
        //   271: anewarray       Ljava/lang/Object;
        //   274: dup_x2         
        //   275: dup_x2         
        //   276: pop            
        //   277: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   280: iconst_0       
        //   281: swap           
        //   282: aastore        
        //   283: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   286: aload           19
        //   288: lload_2        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: ifle            358
        //   294: ifnonnull       356
        //   297: ifeq            329
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: aload_0        
        //   308: dup            
        //   309: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   312: iconst_1       
        //   313: iadd           
        //   314: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   317: aload           19
        //   319: ifnull          835
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: aload           4
        //   331: lload           7
        //   333: iconst_1       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x2         
        //   338: dup_x2         
        //   339: pop            
        //   340: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   343: iconst_0       
        //   344: swap           
        //   345: aastore        
        //   346: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   349: goto            356
        //   352: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: aload           19
        //   358: lload_2        
        //   359: lconst_0       
        //   360: lcmp           
        //   361: ifle            394
        //   364: ifnonnull       392
        //   367: ifeq            835
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: aload_0        
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_j:([Ljava/lang/Object;)I
        //   385: goto            392
        //   388: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   391: athrow         
        //   392: aload           19
        //   394: lload_2        
        //   395: lconst_0       
        //   396: lcmp           
        //   397: ifle            427
        //   400: ifnonnull       425
        //   403: iconst_2       
        //   404: if_icmpge       835
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: aload_0        
        //   415: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: aload           19
        //   427: ifnonnull       451
        //   430: ifle            835
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: aload_0        
        //   441: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: i2d            
        //   452: aload_0        
        //   453: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   456: i2d            
        //   457: ddiv           
        //   458: ldc2_w          100.0
        //   461: dmul           
        //   462: dstore          21
        //   464: aload_0        
        //   465: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   468: iconst_0       
        //   469: anewarray       Ljava/lang/Object;
        //   472: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   475: iconst_0       
        //   476: anewarray       Ljava/lang/Object;
        //   479: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   482: f2d            
        //   483: dstore          23
        //   485: invokestatic    java/lang/System.currentTimeMillis:()J
        //   488: aload_0        
        //   489: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_o:J
        //   492: lsub           
        //   493: lstore          25
        //   495: aload_0        
        //   496: aload           19
        //   498: lload_2        
        //   499: lconst_0       
        //   500: lcmp           
        //   501: ifle            766
        //   504: ifnonnull       762
        //   507: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   510: bipush          20
        //   512: if_icmple       754
        //   515: goto            522
        //   518: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: dload           21
        //   524: ldc2_w          85.0
        //   527: dcmpl          
        //   528: aload           19
        //   530: lload_2        
        //   531: lconst_0       
        //   532: lcmp           
        //   533: iflt            571
        //   536: ifnonnull       569
        //   539: goto            546
        //   542: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: ifle            754
        //   549: goto            556
        //   552: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   555: athrow         
        //   556: lload           25
        //   558: ldc2_w          5
        //   561: lcmp           
        //   562: goto            569
        //   565: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   568: athrow         
        //   569: aload           19
        //   571: lload_2        
        //   572: lconst_0       
        //   573: lcmp           
        //   574: ifle            605
        //   577: ifnonnull       603
        //   580: ifge            754
        //   583: goto            590
        //   586: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   589: athrow         
        //   590: dload           23
        //   592: ldc2_w          15.0
        //   595: dcmpl          
        //   596: goto            603
        //   599: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   602: athrow         
        //   603: aload           19
        //   605: lload_2        
        //   606: lconst_0       
        //   607: lcmp           
        //   608: ifle            663
        //   611: ifnonnull       655
        //   614: ifle            754
        //   617: goto            624
        //   620: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   623: athrow         
        //   624: aload_0        
        //   625: lload           17
        //   627: iconst_1       
        //   628: anewarray       Ljava/lang/Object;
        //   631: dup_x2         
        //   632: dup_x2         
        //   633: pop            
        //   634: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   637: iconst_0       
        //   638: swap           
        //   639: aastore        
        //   640: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_p:([Ljava/lang/Object;)D
        //   643: aload_0        
        //   644: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_A:D
        //   647: dcmpl          
        //   648: goto            655
        //   651: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: lload_2        
        //   656: lconst_0       
        //   657: lcmp           
        //   658: iflt            785
        //   661: aload           19
        //   663: ifnonnull       785
        //   666: ifle            769
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: aload_0        
        //   677: new             Ljava/lang/StringBuilder;
        //   680: dup            
        //   681: invokespecial   java/lang/StringBuilder.<init>:()V
        //   684: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.b:[Ljava/lang/String;
        //   687: iconst_1       
        //   688: aaload         
        //   689: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   692: dload           21
        //   694: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   697: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.b:[Ljava/lang/String;
        //   700: iconst_0       
        //   701: aaload         
        //   702: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   705: lload           25
        //   707: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   710: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   713: lload           9
        //   715: iconst_2       
        //   716: anewarray       Ljava/lang/Object;
        //   719: dup_x2         
        //   720: dup_x2         
        //   721: pop            
        //   722: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   725: iconst_1       
        //   726: swap           
        //   727: aastore        
        //   728: dup_x1         
        //   729: swap           
        //   730: iconst_0       
        //   731: swap           
        //   732: aastore        
        //   733: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_s:([Ljava/lang/Object;)V
        //   736: lload_2        
        //   737: lconst_0       
        //   738: lcmp           
        //   739: iflt            769
        //   742: aload           19
        //   744: ifnull          769
        //   747: goto            754
        //   750: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   753: athrow         
        //   754: aload_0        
        //   755: goto            762
        //   758: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   761: athrow         
        //   762: iconst_0       
        //   763: anewarray       Ljava/lang/Object;
        //   766: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_f:([Ljava/lang/Object;)V
        //   769: aload_0        
        //   770: aload           19
        //   772: ifnonnull       826
        //   775: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: bipush          40
        //   787: if_icmpgt       818
        //   790: aload_0        
        //   791: aload           19
        //   793: ifnonnull       826
        //   796: goto            803
        //   799: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   802: athrow         
        //   803: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   806: bipush          40
        //   808: if_icmple       835
        //   811: goto            818
        //   814: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   817: athrow         
        //   818: aload_0        
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: aload_0        
        //   827: iconst_0       
        //   828: dup_x1         
        //   829: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_C:I
        //   832: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraF.Vulcan_H:I
        //   835: return         
        //    StackMapTable: 00 45 FF 00 6B 00 0C 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 01 07 00 24 03 FF 00 34 00 0E 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 07 00 5D 00 01 07 00 24 03 40 07 00 24 03 41 07 00 5D FF 00 0E 00 0E 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 07 00 5D 00 02 07 00 5D 07 00 4B 53 07 00 24 03 F9 00 33 53 01 50 07 00 24 03 51 07 00 24 03 56 07 00 24 43 01 FF 00 01 00 0C 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 02 01 07 00 4D 4E 07 00 24 03 4A 07 00 24 43 01 FF 00 01 00 0C 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 02 01 07 00 4D 4F 07 00 24 03 46 07 00 24 43 01 FF 00 01 00 0C 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 02 01 07 00 4D 48 07 00 24 03 46 07 00 24 43 01 FF 00 42 00 10 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 03 03 04 00 01 07 00 24 03 53 07 00 24 43 01 45 07 00 24 03 48 07 00 24 43 01 FF 00 01 00 10 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 03 03 04 00 02 01 07 00 4D 4E 07 00 24 03 48 07 00 24 43 01 FF 00 01 00 10 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 03 03 04 00 02 01 07 00 4D 4E 07 00 24 03 5A 07 00 24 43 01 FF 00 07 00 10 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 03 03 04 00 02 01 07 00 4D 48 07 00 24 03 F7 00 49 07 00 24 03 43 07 00 24 43 07 00 02 FF 00 03 00 10 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 03 03 04 00 02 07 00 02 07 00 4B 02 4B 07 00 24 43 01 4D 07 00 24 43 07 00 02 4A 07 00 24 03 43 07 00 24 43 07 00 02 FF 00 08 00 0C 07 00 02 07 00 4B 04 07 00 2C 04 04 04 04 04 04 04 07 00 4D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     104    107    111    Ljava/lang/RuntimeException;
        //  124    161    164    168    Ljava/lang/RuntimeException;
        //  137    169    169    173    Ljava/lang/RuntimeException;
        //  175    207    210    214    Ljava/lang/RuntimeException;
        //  286    300    303    307    Ljava/lang/RuntimeException;
        //  297    322    325    329    Ljava/lang/RuntimeException;
        //  307    349    352    356    Ljava/lang/RuntimeException;
        //  356    370    373    377    Ljava/lang/RuntimeException;
        //  367    385    388    392    Ljava/lang/RuntimeException;
        //  392    407    410    414    Ljava/lang/RuntimeException;
        //  403    418    421    425    Ljava/lang/RuntimeException;
        //  425    433    436    440    Ljava/lang/RuntimeException;
        //  430    444    447    451    Ljava/lang/RuntimeException;
        //  495    515    518    522    Ljava/lang/RuntimeException;
        //  507    539    542    546    Ljava/lang/RuntimeException;
        //  522    549    552    556    Ljava/lang/RuntimeException;
        //  546    562    565    569    Ljava/lang/RuntimeException;
        //  569    583    586    590    Ljava/lang/RuntimeException;
        //  580    596    599    603    Ljava/lang/RuntimeException;
        //  603    617    620    624    Ljava/lang/RuntimeException;
        //  614    648    651    655    Ljava/lang/RuntimeException;
        //  655    669    672    676    Ljava/lang/RuntimeException;
        //  666    747    750    754    Ljava/lang/RuntimeException;
        //  676    755    758    762    Ljava/lang/RuntimeException;
        //  769    778    781    785    Ljava/lang/RuntimeException;
        //  785    796    799    803    Ljava/lang/RuntimeException;
        //  790    811    814    818    Ljava/lang/RuntimeException;
        //  803    819    822    826    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0307:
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
        final int length = (s = "\u0010]2`tT \u0006BX#ez\u0010").length();
        int char1 = 7;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 81);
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
                                case 0 -> 97;
                                case 1 -> 104;
                                case 2 -> 6;
                                case 3 -> 93;
                                case 4 -> 68;
                                case 5 -> 124;
                                default -> 76;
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
