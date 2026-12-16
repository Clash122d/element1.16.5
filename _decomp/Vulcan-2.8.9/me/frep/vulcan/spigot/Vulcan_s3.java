// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import org.bukkit.event.player.PlayerTeleportEvent$TeleportCause;
import org.bukkit.Location;

public class Vulcan_s3
{
    private static boolean Vulcan_T;
    private static final long a;
    
    public void Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan_s3.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          94562038532763
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          48449193510776
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          102862974769718
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          53420115795439
        //    62: lxor           
        //    63: lstore          12
        //    65: dup2           
        //    66: ldc2_w          32489634445535
        //    69: lxor           
        //    70: lstore          14
        //    72: dup2           
        //    73: ldc2_w          83841179471060
        //    76: lxor           
        //    77: lstore          16
        //    79: dup2           
        //    80: ldc2_w          21367695615881
        //    83: lxor           
        //    84: lstore          18
        //    86: dup2           
        //    87: ldc2_w          26172909841531
        //    90: lxor           
        //    91: lstore          20
        //    93: dup2           
        //    94: ldc2_w          137761450005674
        //    97: lxor           
        //    98: lstore          22
        //   100: dup2           
        //   101: ldc2_w          63772062116922
        //   104: lxor           
        //   105: lstore          24
        //   107: dup2           
        //   108: ldc2_w          45218208449480
        //   111: lxor           
        //   112: lstore          26
        //   114: dup2           
        //   115: ldc2_w          62823640016604
        //   118: lxor           
        //   119: lstore          28
        //   121: dup2           
        //   122: ldc2_w          16451074650040
        //   125: lxor           
        //   126: lstore          30
        //   128: dup2           
        //   129: ldc2_w          102986355181925
        //   132: lxor           
        //   133: lstore          32
        //   135: dup2           
        //   136: ldc2_w          53574940542381
        //   139: lxor           
        //   140: lstore          34
        //   142: dup2           
        //   143: ldc2_w          70789076338817
        //   146: lxor           
        //   147: lstore          36
        //   149: dup2           
        //   150: ldc2_w          54560503195622
        //   153: lxor           
        //   154: lstore          38
        //   156: dup2           
        //   157: ldc2_w          132926524939166
        //   160: lxor           
        //   161: lstore          40
        //   163: dup2           
        //   164: ldc2_w          98009374514192
        //   167: lxor           
        //   168: lstore          42
        //   170: dup2           
        //   171: ldc2_w          37379500241323
        //   174: lxor           
        //   175: lstore          44
        //   177: dup2           
        //   178: ldc2_w          103720039828469
        //   181: lxor           
        //   182: lstore          46
        //   184: dup2           
        //   185: ldc2_w          89145427446186
        //   188: lxor           
        //   189: lstore          48
        //   191: dup2           
        //   192: ldc2_w          13460437141917
        //   195: lxor           
        //   196: lstore          50
        //   198: dup2           
        //   199: ldc2_w          72881745121042
        //   202: lxor           
        //   203: lstore          52
        //   205: dup2           
        //   206: ldc2_w          110061070451342
        //   209: lxor           
        //   210: lstore          54
        //   212: dup2           
        //   213: ldc2_w          53603351576499
        //   216: lxor           
        //   217: lstore          56
        //   219: dup2           
        //   220: ldc2_w          1047940673126
        //   223: lxor           
        //   224: lstore          58
        //   226: dup2           
        //   227: ldc2_w          22318862697898
        //   230: lxor           
        //   231: lstore          60
        //   233: dup2           
        //   234: ldc2_w          5315449867976
        //   237: lxor           
        //   238: lstore          62
        //   240: dup2           
        //   241: ldc2_w          139527404979339
        //   244: lxor           
        //   245: lstore          64
        //   247: dup2           
        //   248: ldc2_w          50143568972406
        //   251: lxor           
        //   252: lstore          66
        //   254: dup2           
        //   255: ldc2_w          22707573708851
        //   258: lxor           
        //   259: lstore          68
        //   261: dup2           
        //   262: ldc2_w          136852182340607
        //   265: lxor           
        //   266: lstore          70
        //   268: dup2           
        //   269: ldc2_w          77569312183816
        //   272: lxor           
        //   273: lstore          72
        //   275: dup2           
        //   276: ldc2_w          82491224437164
        //   279: lxor           
        //   280: lstore          74
        //   282: dup2           
        //   283: ldc2_w          131325860291827
        //   286: lxor           
        //   287: lstore          76
        //   289: dup2           
        //   290: ldc2_w          59288476481654
        //   293: lxor           
        //   294: lstore          78
        //   296: dup2           
        //   297: ldc2_w          16512375873161
        //   300: lxor           
        //   301: lstore          80
        //   303: pop2           
        //   304: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.Vulcan_L:()Z
        //   307: istore          82
        //   309: aload_2        
        //   310: lload           38
        //   312: iconst_1       
        //   313: anewarray       Ljava/lang/Object;
        //   316: dup_x2         
        //   317: dup_x2         
        //   318: pop            
        //   319: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   328: iload           82
        //   330: ifeq            903
        //   333: ifeq            884
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: new             Lio/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying;
        //   346: dup            
        //   347: aload_2        
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   355: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   358: astore          84
        //   360: aload_3        
        //   361: aload           84
        //   363: iconst_1       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x1         
        //   368: swap           
        //   369: iconst_0       
        //   370: swap           
        //   371: aastore        
        //   372: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_t:([Ljava/lang/Object;)V
        //   375: aload_3        
        //   376: iconst_0       
        //   377: anewarray       Ljava/lang/Object;
        //   380: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_Q:([Ljava/lang/Object;)Z
        //   383: iload           82
        //   385: ifeq            795
        //   388: ifeq            653
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: aload           84
        //   400: iconst_0       
        //   401: anewarray       Ljava/lang/Object;
        //   404: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_z:([Ljava/lang/Object;)Z
        //   407: iload           82
        //   409: ifeq            795
        //   412: goto            419
        //   415: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   418: athrow         
        //   419: ifeq            653
        //   422: goto            429
        //   425: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   428: athrow         
        //   429: aload           84
        //   431: iconst_0       
        //   432: anewarray       Ljava/lang/Object;
        //   435: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_M:([Ljava/lang/Object;)Z
        //   438: iload           82
        //   440: ifeq            795
        //   443: goto            450
        //   446: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: ifeq            653
        //   453: goto            460
        //   456: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   459: athrow         
        //   460: aload           84
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_J:([Ljava/lang/Object;)D
        //   469: dstore          85
        //   471: aload           84
        //   473: iconst_0       
        //   474: anewarray       Ljava/lang/Object;
        //   477: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_X:([Ljava/lang/Object;)D
        //   480: dstore          87
        //   482: aload           84
        //   484: iconst_0       
        //   485: anewarray       Ljava/lang/Object;
        //   488: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan__:([Ljava/lang/Object;)D
        //   491: dstore          89
        //   493: aload_3        
        //   494: iconst_0       
        //   495: anewarray       Ljava/lang/Object;
        //   498: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   501: iconst_0       
        //   502: anewarray       Ljava/lang/Object;
        //   505: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   508: dstore          91
        //   510: aload_3        
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   518: iconst_0       
        //   519: anewarray       Ljava/lang/Object;
        //   522: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   525: dstore          93
        //   527: aload_3        
        //   528: iconst_0       
        //   529: anewarray       Ljava/lang/Object;
        //   532: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   535: iconst_0       
        //   536: anewarray       Ljava/lang/Object;
        //   539: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   542: dstore          95
        //   544: dload           85
        //   546: dload           91
        //   548: dsub           
        //   549: invokestatic    java/lang/Math.abs:(D)D
        //   552: dstore          97
        //   554: dload           87
        //   556: dload           93
        //   558: dsub           
        //   559: invokestatic    java/lang/Math.abs:(D)D
        //   562: dstore          99
        //   564: dload           89
        //   566: dload           95
        //   568: dsub           
        //   569: invokestatic    java/lang/Math.abs:(D)D
        //   572: dstore          101
        //   574: dload           97
        //   576: dconst_0       
        //   577: dcmpl          
        //   578: iload           82
        //   580: ifeq            795
        //   583: ifne            653
        //   586: goto            593
        //   589: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: dload           99
        //   595: dconst_0       
        //   596: dcmpl          
        //   597: iload           82
        //   599: ifeq            795
        //   602: goto            609
        //   605: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   608: athrow         
        //   609: ifne            653
        //   612: goto            619
        //   615: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   618: athrow         
        //   619: dload           101
        //   621: dconst_0       
        //   622: dcmpl          
        //   623: iload           82
        //   625: lload           4
        //   627: lconst_0       
        //   628: lcmp           
        //   629: iflt            797
        //   632: ifeq            795
        //   635: goto            642
        //   638: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   641: athrow         
        //   642: ifne            653
        //   645: goto            652
        //   648: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   651: athrow         
        //   652: return         
        //   653: aload_3        
        //   654: iconst_0       
        //   655: anewarray       Ljava/lang/Object;
        //   658: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   661: lload           48
        //   663: iconst_1       
        //   664: anewarray       Ljava/lang/Object;
        //   667: dup_x2         
        //   668: dup_x2         
        //   669: pop            
        //   670: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   673: iconst_0       
        //   674: swap           
        //   675: aastore        
        //   676: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_x:([Ljava/lang/Object;)V
        //   679: aload_3        
        //   680: iconst_0       
        //   681: anewarray       Ljava/lang/Object;
        //   684: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   687: lload           14
        //   689: iconst_1       
        //   690: anewarray       Ljava/lang/Object;
        //   693: dup_x2         
        //   694: dup_x2         
        //   695: pop            
        //   696: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   699: iconst_0       
        //   700: swap           
        //   701: aastore        
        //   702: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_s:([Ljava/lang/Object;)V
        //   705: aload_3        
        //   706: iconst_0       
        //   707: anewarray       Ljava/lang/Object;
        //   710: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   713: iconst_0       
        //   714: anewarray       Ljava/lang/Object;
        //   717: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)V
        //   720: aload_3        
        //   721: iconst_0       
        //   722: anewarray       Ljava/lang/Object;
        //   725: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   728: aload           84
        //   730: lload           60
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
        //   750: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Xc:([Ljava/lang/Object;)V
        //   753: aload_3        
        //   754: iconst_0       
        //   755: anewarray       Ljava/lang/Object;
        //   758: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   761: lload           10
        //   763: aload           84
        //   765: iconst_2       
        //   766: anewarray       Ljava/lang/Object;
        //   769: dup_x1         
        //   770: swap           
        //   771: iconst_1       
        //   772: swap           
        //   773: aastore        
        //   774: dup_x2         
        //   775: dup_x2         
        //   776: pop            
        //   777: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   780: iconst_0       
        //   781: swap           
        //   782: aastore        
        //   783: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_My:([Ljava/lang/Object;)V
        //   786: aload           84
        //   788: iconst_0       
        //   789: anewarray       Ljava/lang/Object;
        //   792: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_E:([Ljava/lang/Object;)Z
        //   795: iload           82
        //   797: lload           4
        //   799: lconst_0       
        //   800: lcmp           
        //   801: ifle            905
        //   804: ifeq            903
        //   807: ifeq            884
        //   810: goto            817
        //   813: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   816: athrow         
        //   817: aload_3        
        //   818: iconst_0       
        //   819: anewarray       Ljava/lang/Object;
        //   822: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   825: aload           84
        //   827: iconst_0       
        //   828: anewarray       Ljava/lang/Object;
        //   831: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_L:([Ljava/lang/Object;)F
        //   834: aload           84
        //   836: iconst_0       
        //   837: anewarray       Ljava/lang/Object;
        //   840: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_d:([Ljava/lang/Object;)F
        //   843: lload           80
        //   845: iconst_3       
        //   846: anewarray       Ljava/lang/Object;
        //   849: dup_x2         
        //   850: dup_x2         
        //   851: pop            
        //   852: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   855: iconst_2       
        //   856: swap           
        //   857: aastore        
        //   858: dup_x1         
        //   859: swap           
        //   860: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   863: iconst_1       
        //   864: swap           
        //   865: aastore        
        //   866: dup_x1         
        //   867: swap           
        //   868: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   871: iconst_0       
        //   872: swap           
        //   873: aastore        
        //   874: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:([Ljava/lang/Object;)V
        //   877: goto            884
        //   880: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   883: athrow         
        //   884: aload_2        
        //   885: lload           66
        //   887: iconst_1       
        //   888: anewarray       Ljava/lang/Object;
        //   891: dup_x2         
        //   892: dup_x2         
        //   893: pop            
        //   894: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   897: iconst_0       
        //   898: swap           
        //   899: aastore        
        //   900: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //   903: iload           82
        //   905: lload           4
        //   907: lconst_0       
        //   908: lcmp           
        //   909: ifle            1011
        //   912: ifeq            1009
        //   915: ifeq            990
        //   918: goto            925
        //   921: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   924: athrow         
        //   925: new             Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //   928: dup            
        //   929: aload_2        
        //   930: iconst_0       
        //   931: anewarray       Ljava/lang/Object;
        //   934: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   937: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   940: astore          84
        //   942: aload_3        
        //   943: aload           84
        //   945: iconst_1       
        //   946: anewarray       Ljava/lang/Object;
        //   949: dup_x1         
        //   950: swap           
        //   951: iconst_0       
        //   952: swap           
        //   953: aastore        
        //   954: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_P:([Ljava/lang/Object;)V
        //   957: aload_3        
        //   958: iconst_0       
        //   959: anewarray       Ljava/lang/Object;
        //   962: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   965: aload           84
        //   967: lload           52
        //   969: iconst_2       
        //   970: anewarray       Ljava/lang/Object;
        //   973: dup_x2         
        //   974: dup_x2         
        //   975: pop            
        //   976: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   979: iconst_1       
        //   980: swap           
        //   981: aastore        
        //   982: dup_x1         
        //   983: swap           
        //   984: iconst_0       
        //   985: swap           
        //   986: aastore        
        //   987: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Px:([Ljava/lang/Object;)V
        //   990: aload_2        
        //   991: lload           72
        //   993: iconst_1       
        //   994: anewarray       Ljava/lang/Object;
        //   997: dup_x2         
        //   998: dup_x2         
        //   999: pop            
        //  1000: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1003: iconst_0       
        //  1004: swap           
        //  1005: aastore        
        //  1006: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_L:([Ljava/lang/Object;)Z
        //  1009: iload           82
        //  1011: lload           4
        //  1013: lconst_0       
        //  1014: lcmp           
        //  1015: iflt            1150
        //  1018: ifeq            1148
        //  1021: ifeq            1129
        //  1024: goto            1031
        //  1027: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1030: athrow         
        //  1031: new             Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //  1034: dup            
        //  1035: aload_2        
        //  1036: iconst_0       
        //  1037: anewarray       Ljava/lang/Object;
        //  1040: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1043: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1046: astore          84
        //  1048: aload_3        
        //  1049: aload           84
        //  1051: iconst_1       
        //  1052: anewarray       Ljava/lang/Object;
        //  1055: dup_x1         
        //  1056: swap           
        //  1057: iconst_0       
        //  1058: swap           
        //  1059: aastore        
        //  1060: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_u:([Ljava/lang/Object;)V
        //  1063: aload_3        
        //  1064: iconst_0       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1071: aload           84
        //  1073: lload           74
        //  1075: iconst_2       
        //  1076: anewarray       Ljava/lang/Object;
        //  1079: dup_x2         
        //  1080: dup_x2         
        //  1081: pop            
        //  1082: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1085: iconst_1       
        //  1086: swap           
        //  1087: aastore        
        //  1088: dup_x1         
        //  1089: swap           
        //  1090: iconst_0       
        //  1091: swap           
        //  1092: aastore        
        //  1093: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_oF:([Ljava/lang/Object;)V
        //  1096: aload_3        
        //  1097: iconst_0       
        //  1098: anewarray       Ljava/lang/Object;
        //  1101: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1104: lload           42
        //  1106: aload           84
        //  1108: iconst_2       
        //  1109: anewarray       Ljava/lang/Object;
        //  1112: dup_x1         
        //  1113: swap           
        //  1114: iconst_1       
        //  1115: swap           
        //  1116: aastore        
        //  1117: dup_x2         
        //  1118: dup_x2         
        //  1119: pop            
        //  1120: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1123: iconst_0       
        //  1124: swap           
        //  1125: aastore        
        //  1126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D_:([Ljava/lang/Object;)V
        //  1129: aload_2        
        //  1130: lload           68
        //  1132: iconst_1       
        //  1133: anewarray       Ljava/lang/Object;
        //  1136: dup_x2         
        //  1137: dup_x2         
        //  1138: pop            
        //  1139: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1142: iconst_0       
        //  1143: swap           
        //  1144: aastore        
        //  1145: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_g:([Ljava/lang/Object;)Z
        //  1148: iload           82
        //  1150: lload           4
        //  1152: lconst_0       
        //  1153: lcmp           
        //  1154: iflt            1223
        //  1157: ifeq            1221
        //  1160: ifeq            1202
        //  1163: goto            1170
        //  1166: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1169: athrow         
        //  1170: new             Lio/github/repooper/packetevents/packetwrappers/play/in/helditemslot/WrappedPacketInHeldItemSlot;
        //  1173: dup            
        //  1174: aload_2        
        //  1175: iconst_0       
        //  1176: anewarray       Ljava/lang/Object;
        //  1179: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1182: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/helditemslot/WrappedPacketInHeldItemSlot.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1185: astore          84
        //  1187: aload_3        
        //  1188: aload           84
        //  1190: iconst_1       
        //  1191: anewarray       Ljava/lang/Object;
        //  1194: dup_x1         
        //  1195: swap           
        //  1196: iconst_0       
        //  1197: swap           
        //  1198: aastore        
        //  1199: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_Q:([Ljava/lang/Object;)V
        //  1202: aload_2        
        //  1203: lload           40
        //  1205: iconst_1       
        //  1206: anewarray       Ljava/lang/Object;
        //  1209: dup_x2         
        //  1210: dup_x2         
        //  1211: pop            
        //  1212: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1215: iconst_0       
        //  1216: swap           
        //  1217: aastore        
        //  1218: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //  1221: iload           82
        //  1223: lload           4
        //  1225: lconst_0       
        //  1226: lcmp           
        //  1227: iflt            1314
        //  1230: ifeq            1312
        //  1233: ifeq            1293
        //  1236: goto            1243
        //  1239: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1242: athrow         
        //  1243: new             Lio/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove;
        //  1246: dup            
        //  1247: aload_2        
        //  1248: iconst_0       
        //  1249: anewarray       Ljava/lang/Object;
        //  1252: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1255: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/vehiclemove/WrappedPacketInVehicleMove.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1258: astore          84
        //  1260: aload_3        
        //  1261: iconst_0       
        //  1262: anewarray       Ljava/lang/Object;
        //  1265: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1268: lload           56
        //  1270: aload           84
        //  1272: iconst_2       
        //  1273: anewarray       Ljava/lang/Object;
        //  1276: dup_x1         
        //  1277: swap           
        //  1278: iconst_1       
        //  1279: swap           
        //  1280: aastore        
        //  1281: dup_x2         
        //  1282: dup_x2         
        //  1283: pop            
        //  1284: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1287: iconst_0       
        //  1288: swap           
        //  1289: aastore        
        //  1290: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_VT:([Ljava/lang/Object;)V
        //  1293: aload_2        
        //  1294: lload           62
        //  1296: iconst_1       
        //  1297: anewarray       Ljava/lang/Object;
        //  1300: dup_x2         
        //  1301: dup_x2         
        //  1302: pop            
        //  1303: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1306: iconst_0       
        //  1307: swap           
        //  1308: aastore        
        //  1309: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_R:([Ljava/lang/Object;)Z
        //  1312: iload           82
        //  1314: lload           4
        //  1316: lconst_0       
        //  1317: lcmp           
        //  1318: iflt            1405
        //  1321: ifeq            1403
        //  1324: ifeq            1384
        //  1327: goto            1334
        //  1330: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1333: athrow         
        //  1334: new             Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand;
        //  1337: dup            
        //  1338: aload_2        
        //  1339: iconst_0       
        //  1340: anewarray       Ljava/lang/Object;
        //  1343: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1346: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1349: astore          84
        //  1351: aload_3        
        //  1352: iconst_0       
        //  1353: anewarray       Ljava/lang/Object;
        //  1356: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1359: lload           44
        //  1361: aload           84
        //  1363: iconst_2       
        //  1364: anewarray       Ljava/lang/Object;
        //  1367: dup_x1         
        //  1368: swap           
        //  1369: iconst_1       
        //  1370: swap           
        //  1371: aastore        
        //  1372: dup_x2         
        //  1373: dup_x2         
        //  1374: pop            
        //  1375: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1378: iconst_0       
        //  1379: swap           
        //  1380: aastore        
        //  1381: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_F:([Ljava/lang/Object;)V
        //  1384: aload_2        
        //  1385: lload           64
        //  1387: iconst_1       
        //  1388: anewarray       Ljava/lang/Object;
        //  1391: dup_x2         
        //  1392: dup_x2         
        //  1393: pop            
        //  1394: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1397: iconst_0       
        //  1398: swap           
        //  1399: aastore        
        //  1400: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_u:([Ljava/lang/Object;)Z
        //  1403: iload           82
        //  1405: lload           4
        //  1407: lconst_0       
        //  1408: lcmp           
        //  1409: iflt            1595
        //  1412: ifeq            1593
        //  1415: ifeq            1574
        //  1418: goto            1425
        //  1421: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1424: athrow         
        //  1425: new             Lio/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong;
        //  1428: dup            
        //  1429: aload_2        
        //  1430: iconst_0       
        //  1431: anewarray       Ljava/lang/Object;
        //  1434: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1437: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/pong/WrappedPacketInPong.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1440: astore          84
        //  1442: aload_3        
        //  1443: iconst_0       
        //  1444: anewarray       Ljava/lang/Object;
        //  1447: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1450: lload           76
        //  1452: aload           84
        //  1454: iconst_2       
        //  1455: anewarray       Ljava/lang/Object;
        //  1458: dup_x1         
        //  1459: swap           
        //  1460: iconst_1       
        //  1461: swap           
        //  1462: aastore        
        //  1463: dup_x2         
        //  1464: dup_x2         
        //  1465: pop            
        //  1466: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1469: iconst_0       
        //  1470: swap           
        //  1471: aastore        
        //  1472: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_V:([Ljava/lang/Object;)V
        //  1475: aload_3        
        //  1476: iconst_0       
        //  1477: anewarray       Ljava/lang/Object;
        //  1480: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1483: aload           84
        //  1485: lload           26
        //  1487: iconst_2       
        //  1488: anewarray       Ljava/lang/Object;
        //  1491: dup_x2         
        //  1492: dup_x2         
        //  1493: pop            
        //  1494: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1497: iconst_1       
        //  1498: swap           
        //  1499: aastore        
        //  1500: dup_x1         
        //  1501: swap           
        //  1502: iconst_0       
        //  1503: swap           
        //  1504: aastore        
        //  1505: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_gg:([Ljava/lang/Object;)V
        //  1508: aload_3        
        //  1509: iconst_0       
        //  1510: anewarray       Ljava/lang/Object;
        //  1513: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1516: lload           16
        //  1518: aload           84
        //  1520: iconst_2       
        //  1521: anewarray       Ljava/lang/Object;
        //  1524: dup_x1         
        //  1525: swap           
        //  1526: iconst_1       
        //  1527: swap           
        //  1528: aastore        
        //  1529: dup_x2         
        //  1530: dup_x2         
        //  1531: pop            
        //  1532: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1535: iconst_0       
        //  1536: swap           
        //  1537: aastore        
        //  1538: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_t:([Ljava/lang/Object;)V
        //  1541: aload_3        
        //  1542: iconst_0       
        //  1543: anewarray       Ljava/lang/Object;
        //  1546: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1549: lload           24
        //  1551: aload           84
        //  1553: iconst_2       
        //  1554: anewarray       Ljava/lang/Object;
        //  1557: dup_x1         
        //  1558: swap           
        //  1559: iconst_1       
        //  1560: swap           
        //  1561: aastore        
        //  1562: dup_x2         
        //  1563: dup_x2         
        //  1564: pop            
        //  1565: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1568: iconst_0       
        //  1569: swap           
        //  1570: aastore        
        //  1571: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_J:([Ljava/lang/Object;)V
        //  1574: aload_2        
        //  1575: lload           36
        //  1577: iconst_1       
        //  1578: anewarray       Ljava/lang/Object;
        //  1581: dup_x2         
        //  1582: dup_x2         
        //  1583: pop            
        //  1584: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1587: iconst_0       
        //  1588: swap           
        //  1589: aastore        
        //  1590: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_h:([Ljava/lang/Object;)Z
        //  1593: iload           82
        //  1595: lload           4
        //  1597: lconst_0       
        //  1598: lcmp           
        //  1599: ifle            1785
        //  1602: ifeq            1783
        //  1605: ifeq            1764
        //  1608: goto            1615
        //  1611: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1614: athrow         
        //  1615: new             Lio/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction;
        //  1618: dup            
        //  1619: aload_2        
        //  1620: iconst_0       
        //  1621: anewarray       Ljava/lang/Object;
        //  1624: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  1627: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/transaction/WrappedPacketInTransaction.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  1630: astore          84
        //  1632: aload_3        
        //  1633: iconst_0       
        //  1634: anewarray       Ljava/lang/Object;
        //  1637: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1640: lload           8
        //  1642: aload           84
        //  1644: iconst_2       
        //  1645: anewarray       Ljava/lang/Object;
        //  1648: dup_x1         
        //  1649: swap           
        //  1650: iconst_1       
        //  1651: swap           
        //  1652: aastore        
        //  1653: dup_x2         
        //  1654: dup_x2         
        //  1655: pop            
        //  1656: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1659: iconst_0       
        //  1660: swap           
        //  1661: aastore        
        //  1662: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_A:([Ljava/lang/Object;)V
        //  1665: aload_3        
        //  1666: iconst_0       
        //  1667: anewarray       Ljava/lang/Object;
        //  1670: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1673: aload           84
        //  1675: lload           20
        //  1677: iconst_2       
        //  1678: anewarray       Ljava/lang/Object;
        //  1681: dup_x2         
        //  1682: dup_x2         
        //  1683: pop            
        //  1684: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1687: iconst_1       
        //  1688: swap           
        //  1689: aastore        
        //  1690: dup_x1         
        //  1691: swap           
        //  1692: iconst_0       
        //  1693: swap           
        //  1694: aastore        
        //  1695: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_pV:([Ljava/lang/Object;)V
        //  1698: aload_3        
        //  1699: iconst_0       
        //  1700: anewarray       Ljava/lang/Object;
        //  1703: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1706: lload           6
        //  1708: aload           84
        //  1710: iconst_2       
        //  1711: anewarray       Ljava/lang/Object;
        //  1714: dup_x1         
        //  1715: swap           
        //  1716: iconst_1       
        //  1717: swap           
        //  1718: aastore        
        //  1719: dup_x2         
        //  1720: dup_x2         
        //  1721: pop            
        //  1722: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1725: iconst_0       
        //  1726: swap           
        //  1727: aastore        
        //  1728: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F2:([Ljava/lang/Object;)V
        //  1731: aload_3        
        //  1732: iconst_0       
        //  1733: anewarray       Ljava/lang/Object;
        //  1736: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1739: aload           84
        //  1741: lload           12
        //  1743: iconst_2       
        //  1744: anewarray       Ljava/lang/Object;
        //  1747: dup_x2         
        //  1748: dup_x2         
        //  1749: pop            
        //  1750: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1753: iconst_1       
        //  1754: swap           
        //  1755: aastore        
        //  1756: dup_x1         
        //  1757: swap           
        //  1758: iconst_0       
        //  1759: swap           
        //  1760: aastore        
        //  1761: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_I:([Ljava/lang/Object;)V
        //  1764: aload_2        
        //  1765: lload           32
        //  1767: iconst_1       
        //  1768: anewarray       Ljava/lang/Object;
        //  1771: dup_x2         
        //  1772: dup_x2         
        //  1773: pop            
        //  1774: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1777: iconst_0       
        //  1778: swap           
        //  1779: aastore        
        //  1780: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_r:([Ljava/lang/Object;)Z
        //  1783: iload           82
        //  1785: lload           4
        //  1787: lconst_0       
        //  1788: lcmp           
        //  1789: ifle            1848
        //  1792: ifeq            1846
        //  1795: ifeq            1827
        //  1798: goto            1805
        //  1801: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1804: athrow         
        //  1805: aload_3        
        //  1806: iconst_0       
        //  1807: anewarray       Ljava/lang/Object;
        //  1810: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1813: iconst_0       
        //  1814: anewarray       Ljava/lang/Object;
        //  1817: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_H:([Ljava/lang/Object;)V
        //  1820: goto            1827
        //  1823: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1826: athrow         
        //  1827: aload_2        
        //  1828: lload           22
        //  1830: iconst_1       
        //  1831: anewarray       Ljava/lang/Object;
        //  1834: dup_x2         
        //  1835: dup_x2         
        //  1836: pop            
        //  1837: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1840: iconst_0       
        //  1841: swap           
        //  1842: aastore        
        //  1843: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_x:([Ljava/lang/Object;)Z
        //  1846: iload           82
        //  1848: lload           4
        //  1850: lconst_0       
        //  1851: lcmp           
        //  1852: iflt            1922
        //  1855: ifeq            1920
        //  1858: ifeq            1901
        //  1861: goto            1868
        //  1864: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1867: athrow         
        //  1868: aload_3        
        //  1869: iconst_0       
        //  1870: anewarray       Ljava/lang/Object;
        //  1873: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1876: lload           50
        //  1878: iconst_1       
        //  1879: anewarray       Ljava/lang/Object;
        //  1882: dup_x2         
        //  1883: dup_x2         
        //  1884: pop            
        //  1885: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1888: iconst_0       
        //  1889: swap           
        //  1890: aastore        
        //  1891: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DH:([Ljava/lang/Object;)V
        //  1894: goto            1901
        //  1897: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1900: athrow         
        //  1901: aload_2        
        //  1902: lload           70
        //  1904: iconst_1       
        //  1905: anewarray       Ljava/lang/Object;
        //  1908: dup_x2         
        //  1909: dup_x2         
        //  1910: pop            
        //  1911: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1914: iconst_0       
        //  1915: swap           
        //  1916: aastore        
        //  1917: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_m:([Ljava/lang/Object;)Z
        //  1920: iload           82
        //  1922: lload           4
        //  1924: lconst_0       
        //  1925: lcmp           
        //  1926: ifle            1985
        //  1929: ifeq            1983
        //  1932: ifeq            1964
        //  1935: goto            1942
        //  1938: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1941: athrow         
        //  1942: aload_3        
        //  1943: iconst_0       
        //  1944: anewarray       Ljava/lang/Object;
        //  1947: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1950: iconst_0       
        //  1951: anewarray       Ljava/lang/Object;
        //  1954: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Dx:([Ljava/lang/Object;)V
        //  1957: goto            1964
        //  1960: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1963: athrow         
        //  1964: aload_2        
        //  1965: lload           28
        //  1967: iconst_1       
        //  1968: anewarray       Ljava/lang/Object;
        //  1971: dup_x2         
        //  1972: dup_x2         
        //  1973: pop            
        //  1974: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1977: iconst_0       
        //  1978: swap           
        //  1979: aastore        
        //  1980: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //  1983: iload           82
        //  1985: lload           4
        //  1987: lconst_0       
        //  1988: lcmp           
        //  1989: ifle            2098
        //  1992: ifeq            2089
        //  1995: ifeq            2070
        //  1998: goto            2005
        //  2001: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2004: athrow         
        //  2005: new             Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //  2008: dup            
        //  2009: aload_2        
        //  2010: iconst_0       
        //  2011: anewarray       Ljava/lang/Object;
        //  2014: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //  2017: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //  2020: astore          84
        //  2022: aload_3        
        //  2023: aload           84
        //  2025: iconst_1       
        //  2026: anewarray       Ljava/lang/Object;
        //  2029: dup_x1         
        //  2030: swap           
        //  2031: iconst_0       
        //  2032: swap           
        //  2033: aastore        
        //  2034: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_M:([Ljava/lang/Object;)V
        //  2037: aload_3        
        //  2038: iconst_0       
        //  2039: anewarray       Ljava/lang/Object;
        //  2042: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  2045: aload           84
        //  2047: lload           78
        //  2049: iconst_2       
        //  2050: anewarray       Ljava/lang/Object;
        //  2053: dup_x2         
        //  2054: dup_x2         
        //  2055: pop            
        //  2056: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2059: iconst_1       
        //  2060: swap           
        //  2061: aastore        
        //  2062: dup_x1         
        //  2063: swap           
        //  2064: iconst_0       
        //  2065: swap           
        //  2066: aastore        
        //  2067: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_U:([Ljava/lang/Object;)V
        //  2070: aload_2        
        //  2071: lload           34
        //  2073: iconst_1       
        //  2074: anewarray       Ljava/lang/Object;
        //  2077: dup_x2         
        //  2078: dup_x2         
        //  2079: pop            
        //  2080: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2083: iconst_0       
        //  2084: swap           
        //  2085: aastore        
        //  2086: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_S:([Ljava/lang/Object;)Z
        //  2089: lload           4
        //  2091: lconst_0       
        //  2092: lcmp           
        //  2093: iflt            2152
        //  2096: iload           82
        //  2098: ifeq            2152
        //  2101: ifeq            2133
        //  2104: goto            2111
        //  2107: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2110: athrow         
        //  2111: aload_3        
        //  2112: iconst_0       
        //  2113: anewarray       Ljava/lang/Object;
        //  2116: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2119: iconst_0       
        //  2120: anewarray       Ljava/lang/Object;
        //  2123: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Di:([Ljava/lang/Object;)V
        //  2126: goto            2133
        //  2129: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2132: athrow         
        //  2133: aload_2        
        //  2134: lload           46
        //  2136: iconst_1       
        //  2137: anewarray       Ljava/lang/Object;
        //  2140: dup_x2         
        //  2141: dup_x2         
        //  2142: pop            
        //  2143: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2146: iconst_0       
        //  2147: swap           
        //  2148: aastore        
        //  2149: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //  2152: ifeq            2240
        //  2155: aload_3        
        //  2156: iconst_0       
        //  2157: anewarray       Ljava/lang/Object;
        //  2160: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //  2163: lload           30
        //  2165: iconst_1       
        //  2166: anewarray       Ljava/lang/Object;
        //  2169: dup_x2         
        //  2170: dup_x2         
        //  2171: pop            
        //  2172: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2175: iconst_0       
        //  2176: swap           
        //  2177: aastore        
        //  2178: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_f:([Ljava/lang/Object;)V
        //  2181: aload_3        
        //  2182: iconst_0       
        //  2183: anewarray       Ljava/lang/Object;
        //  2186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2189: lload           54
        //  2191: iconst_1       
        //  2192: anewarray       Ljava/lang/Object;
        //  2195: dup_x2         
        //  2196: dup_x2         
        //  2197: pop            
        //  2198: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2201: iconst_0       
        //  2202: swap           
        //  2203: aastore        
        //  2204: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_nH:([Ljava/lang/Object;)V
        //  2207: aload_3        
        //  2208: iconst_0       
        //  2209: anewarray       Ljava/lang/Object;
        //  2212: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2215: lload           58
        //  2217: iconst_1       
        //  2218: anewarray       Ljava/lang/Object;
        //  2221: dup_x2         
        //  2222: dup_x2         
        //  2223: pop            
        //  2224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2227: iconst_0       
        //  2228: swap           
        //  2229: aastore        
        //  2230: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_DJ:([Ljava/lang/Object;)V
        //  2233: goto            2240
        //  2236: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2239: athrow         
        //  2240: aload_3        
        //  2241: iconst_0       
        //  2242: anewarray       Ljava/lang/Object;
        //  2245: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        //  2248: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  2253: astore          84
        //  2255: aload           84
        //  2257: invokeinterface java/util/Iterator.hasNext:()Z
        //  2262: ifeq            2347
        //  2265: aload           84
        //  2267: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  2272: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //  2275: astore          85
        //  2277: aload           85
        //  2279: lload           18
        //  2281: aload_2        
        //  2282: iconst_2       
        //  2283: anewarray       Ljava/lang/Object;
        //  2286: dup_x1         
        //  2287: swap           
        //  2288: iconst_1       
        //  2289: swap           
        //  2290: aastore        
        //  2291: dup_x2         
        //  2292: dup_x2         
        //  2293: pop            
        //  2294: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2297: iconst_0       
        //  2298: swap           
        //  2299: aastore        
        //  2300: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_Z:([Ljava/lang/Object;)V
        //  2303: iload           82
        //  2305: lload           4
        //  2307: lconst_0       
        //  2308: lcmp           
        //  2309: ifle            2317
        //  2312: ifeq            3580
        //  2315: iload           82
        //  2317: ifne            2255
        //  2320: lload           4
        //  2322: lconst_0       
        //  2323: lcmp           
        //  2324: iflt            2303
        //  2327: goto            2334
        //  2330: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2333: athrow         
        //  2334: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  2337: istore          83
        //  2339: iinc            83, 1
        //  2342: iload           83
        //  2344: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //  2347: aload_2        
        //  2348: lload           38
        //  2350: iconst_1       
        //  2351: anewarray       Ljava/lang/Object;
        //  2354: dup_x2         
        //  2355: dup_x2         
        //  2356: pop            
        //  2357: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2360: iconst_0       
        //  2361: swap           
        //  2362: aastore        
        //  2363: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //  2366: iload           82
        //  2368: lload           4
        //  2370: lconst_0       
        //  2371: lcmp           
        //  2372: iflt            2411
        //  2375: ifeq            2402
        //  2378: ifeq            3580
        //  2381: goto            2388
        //  2384: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2387: athrow         
        //  2388: iconst_0       
        //  2389: anewarray       Ljava/lang/Object;
        //  2392: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2395: goto            2402
        //  2398: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2401: athrow         
        //  2402: lload           4
        //  2404: lconst_0       
        //  2405: lcmp           
        //  2406: ifle            2465
        //  2409: iload           82
        //  2411: ifeq            2465
        //  2414: ifeq            2946
        //  2417: goto            2424
        //  2420: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2423: athrow         
        //  2424: aload_3        
        //  2425: iconst_0       
        //  2426: anewarray       Ljava/lang/Object;
        //  2429: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2432: iload           82
        //  2434: lload           4
        //  2436: lconst_0       
        //  2437: lcmp           
        //  2438: ifle            2981
        //  2441: ifeq            2980
        //  2444: goto            2451
        //  2447: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2450: athrow         
        //  2451: iconst_0       
        //  2452: anewarray       Ljava/lang/Object;
        //  2455: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //  2458: goto            2465
        //  2461: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2464: athrow         
        //  2465: ifne            2946
        //  2468: aload_3        
        //  2469: iload           82
        //  2471: ifeq            3431
        //  2474: goto            2481
        //  2477: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2480: athrow         
        //  2481: iconst_0       
        //  2482: anewarray       Ljava/lang/Object;
        //  2485: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2488: iconst_0       
        //  2489: anewarray       Ljava/lang/Object;
        //  2492: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  2495: ifnull          3430
        //  2498: goto            2505
        //  2501: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2504: athrow         
        //  2505: aload_3        
        //  2506: iload           82
        //  2508: ifeq            3431
        //  2511: goto            2518
        //  2514: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2517: athrow         
        //  2518: iconst_0       
        //  2519: anewarray       Ljava/lang/Object;
        //  2522: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2525: iconst_0       
        //  2526: anewarray       Ljava/lang/Object;
        //  2529: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  2532: getstatic       org/bukkit/Material.AIR:Lorg/bukkit/Material;
        //  2535: if_acmpeq       3430
        //  2538: goto            2545
        //  2541: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2544: athrow         
        //  2545: aload_3        
        //  2546: iconst_0       
        //  2547: anewarray       Ljava/lang/Object;
        //  2550: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2553: iconst_0       
        //  2554: anewarray       Ljava/lang/Object;
        //  2557: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  2560: invokevirtual   org/bukkit/Material.isBlock:()Z
        //  2563: iload           82
        //  2565: ifeq            3438
        //  2568: goto            2575
        //  2571: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2574: athrow         
        //  2575: ifeq            3430
        //  2578: goto            2585
        //  2581: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2584: athrow         
        //  2585: aload_3        
        //  2586: iconst_0       
        //  2587: anewarray       Ljava/lang/Object;
        //  2590: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2593: iconst_0       
        //  2594: anewarray       Ljava/lang/Object;
        //  2597: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //  2600: iload           82
        //  2602: ifeq            3438
        //  2605: goto            2612
        //  2608: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2611: athrow         
        //  2612: ifeq            3430
        //  2615: goto            2622
        //  2618: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2621: athrow         
        //  2622: aload_3        
        //  2623: iconst_0       
        //  2624: anewarray       Ljava/lang/Object;
        //  2627: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2630: iconst_0       
        //  2631: anewarray       Ljava/lang/Object;
        //  2634: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  2637: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //  2640: iload           82
        //  2642: ifeq            3438
        //  2645: goto            2652
        //  2648: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2651: athrow         
        //  2652: ifne            3430
        //  2655: goto            2662
        //  2658: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2661: athrow         
        //  2662: aload_3        
        //  2663: iconst_0       
        //  2664: anewarray       Ljava/lang/Object;
        //  2667: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2670: iconst_0       
        //  2671: anewarray       Ljava/lang/Object;
        //  2674: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)I
        //  2677: iload           82
        //  2679: ifeq            3438
        //  2682: goto            2689
        //  2685: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2688: athrow         
        //  2689: iconst_5       
        //  2690: if_icmple       3430
        //  2693: goto            2700
        //  2696: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2699: athrow         
        //  2700: aload_3        
        //  2701: iconst_0       
        //  2702: anewarray       Ljava/lang/Object;
        //  2705: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2708: iconst_0       
        //  2709: anewarray       Ljava/lang/Object;
        //  2712: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //  2715: ldc2_w          2.0
        //  2718: dcmpg          
        //  2719: iload           82
        //  2721: ifeq            3438
        //  2724: goto            2731
        //  2727: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2730: athrow         
        //  2731: ifge            3430
        //  2734: goto            2741
        //  2737: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2740: athrow         
        //  2741: aload_3        
        //  2742: iconst_0       
        //  2743: anewarray       Ljava/lang/Object;
        //  2746: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2749: iconst_0       
        //  2750: anewarray       Ljava/lang/Object;
        //  2753: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_e:([Ljava/lang/Object;)Z
        //  2756: iload           82
        //  2758: ifeq            3438
        //  2761: goto            2768
        //  2764: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2767: athrow         
        //  2768: ifne            3430
        //  2771: goto            2778
        //  2774: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2777: athrow         
        //  2778: aload_3        
        //  2779: iconst_0       
        //  2780: anewarray       Ljava/lang/Object;
        //  2783: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2786: iconst_0       
        //  2787: anewarray       Ljava/lang/Object;
        //  2790: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HW:([Ljava/lang/Object;)I
        //  2793: iload           82
        //  2795: ifeq            3438
        //  2798: goto            2805
        //  2801: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2804: athrow         
        //  2805: bipush          20
        //  2807: if_icmple       3430
        //  2810: goto            2817
        //  2813: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2816: athrow         
        //  2817: aload_3        
        //  2818: iconst_0       
        //  2819: anewarray       Ljava/lang/Object;
        //  2822: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2825: aload_3        
        //  2826: iconst_0       
        //  2827: anewarray       Ljava/lang/Object;
        //  2830: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2833: iconst_0       
        //  2834: anewarray       Ljava/lang/Object;
        //  2837: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //  2840: iconst_1       
        //  2841: anewarray       Ljava/lang/Object;
        //  2844: dup_x2         
        //  2845: dup_x2         
        //  2846: pop            
        //  2847: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  2850: iconst_0       
        //  2851: swap           
        //  2852: aastore        
        //  2853: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oV:([Ljava/lang/Object;)V
        //  2856: aload_3        
        //  2857: iconst_0       
        //  2858: anewarray       Ljava/lang/Object;
        //  2861: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2864: aload_3        
        //  2865: iconst_0       
        //  2866: anewarray       Ljava/lang/Object;
        //  2869: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2872: iconst_0       
        //  2873: anewarray       Ljava/lang/Object;
        //  2876: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //  2879: iconst_1       
        //  2880: anewarray       Ljava/lang/Object;
        //  2883: dup_x2         
        //  2884: dup_x2         
        //  2885: pop            
        //  2886: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  2889: iconst_0       
        //  2890: swap           
        //  2891: aastore        
        //  2892: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oI:([Ljava/lang/Object;)V
        //  2895: aload_3        
        //  2896: iconst_0       
        //  2897: anewarray       Ljava/lang/Object;
        //  2900: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2903: aload_3        
        //  2904: iconst_0       
        //  2905: anewarray       Ljava/lang/Object;
        //  2908: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2911: iconst_0       
        //  2912: anewarray       Ljava/lang/Object;
        //  2915: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //  2918: iconst_1       
        //  2919: anewarray       Ljava/lang/Object;
        //  2922: dup_x2         
        //  2923: dup_x2         
        //  2924: pop            
        //  2925: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  2928: iconst_0       
        //  2929: swap           
        //  2930: aastore        
        //  2931: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oe:([Ljava/lang/Object;)V
        //  2934: iload           82
        //  2936: ifne            3430
        //  2939: goto            2946
        //  2942: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2945: athrow         
        //  2946: aload_3        
        //  2947: iload           82
        //  2949: lload           4
        //  2951: lconst_0       
        //  2952: lcmp           
        //  2953: iflt            3432
        //  2956: ifeq            3431
        //  2959: goto            2966
        //  2962: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2965: athrow         
        //  2966: iconst_0       
        //  2967: anewarray       Ljava/lang/Object;
        //  2970: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2973: goto            2980
        //  2976: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2979: athrow         
        //  2980: iconst_0       
        //  2981: anewarray       Ljava/lang/Object;
        //  2984: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  2987: lload           4
        //  2989: lconst_0       
        //  2990: lcmp           
        //  2991: ifle            3012
        //  2994: ifnull          3430
        //  2997: aload_3        
        //  2998: iconst_0       
        //  2999: anewarray       Ljava/lang/Object;
        //  3002: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3005: iconst_0       
        //  3006: anewarray       Ljava/lang/Object;
        //  3009: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  3012: invokevirtual   org/bukkit/Material.isSolid:()Z
        //  3015: iload           82
        //  3017: ifeq            3438
        //  3020: goto            3027
        //  3023: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3026: athrow         
        //  3027: ifeq            3430
        //  3030: goto            3037
        //  3033: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3036: athrow         
        //  3037: aload_3        
        //  3038: iconst_0       
        //  3039: anewarray       Ljava/lang/Object;
        //  3042: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3045: iconst_0       
        //  3046: anewarray       Ljava/lang/Object;
        //  3049: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //  3052: iload           82
        //  3054: ifeq            3438
        //  3057: goto            3064
        //  3060: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3063: athrow         
        //  3064: ifeq            3430
        //  3067: goto            3074
        //  3070: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3073: athrow         
        //  3074: aload_3        
        //  3075: iconst_0       
        //  3076: anewarray       Ljava/lang/Object;
        //  3079: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3082: iconst_0       
        //  3083: anewarray       Ljava/lang/Object;
        //  3086: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //  3089: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //  3092: iload           82
        //  3094: ifeq            3438
        //  3097: goto            3104
        //  3100: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3103: athrow         
        //  3104: ifne            3430
        //  3107: goto            3114
        //  3110: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3113: athrow         
        //  3114: aload_3        
        //  3115: iconst_0       
        //  3116: anewarray       Ljava/lang/Object;
        //  3119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3122: iconst_0       
        //  3123: anewarray       Ljava/lang/Object;
        //  3126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //  3129: iload           82
        //  3131: ifeq            3438
        //  3134: goto            3141
        //  3137: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3140: athrow         
        //  3141: ifne            3430
        //  3144: goto            3151
        //  3147: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3150: athrow         
        //  3151: aload_3        
        //  3152: iconst_0       
        //  3153: anewarray       Ljava/lang/Object;
        //  3156: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3159: iconst_0       
        //  3160: anewarray       Ljava/lang/Object;
        //  3163: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //  3166: ldc2_w          2.0
        //  3169: dcmpg          
        //  3170: iload           82
        //  3172: ifeq            3438
        //  3175: goto            3182
        //  3178: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3181: athrow         
        //  3182: ifge            3430
        //  3185: goto            3192
        //  3188: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3191: athrow         
        //  3192: aload_3        
        //  3193: iconst_0       
        //  3194: anewarray       Ljava/lang/Object;
        //  3197: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3200: iconst_0       
        //  3201: anewarray       Ljava/lang/Object;
        //  3204: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)I
        //  3207: iload           82
        //  3209: ifeq            3438
        //  3212: goto            3219
        //  3215: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3218: athrow         
        //  3219: iconst_5       
        //  3220: if_icmple       3430
        //  3223: goto            3230
        //  3226: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3229: athrow         
        //  3230: aload_3        
        //  3231: iconst_0       
        //  3232: anewarray       Ljava/lang/Object;
        //  3235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3238: iconst_0       
        //  3239: anewarray       Ljava/lang/Object;
        //  3242: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_e:([Ljava/lang/Object;)Z
        //  3245: iload           82
        //  3247: ifeq            3438
        //  3250: goto            3257
        //  3253: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3256: athrow         
        //  3257: ifne            3430
        //  3260: goto            3267
        //  3263: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3266: athrow         
        //  3267: aload_3        
        //  3268: iconst_0       
        //  3269: anewarray       Ljava/lang/Object;
        //  3272: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3275: iconst_0       
        //  3276: anewarray       Ljava/lang/Object;
        //  3279: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HW:([Ljava/lang/Object;)I
        //  3282: iload           82
        //  3284: ifeq            3438
        //  3287: goto            3294
        //  3290: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3293: athrow         
        //  3294: bipush          20
        //  3296: if_icmple       3430
        //  3299: goto            3306
        //  3302: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3305: athrow         
        //  3306: aload_3        
        //  3307: iconst_0       
        //  3308: anewarray       Ljava/lang/Object;
        //  3311: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3314: aload_3        
        //  3315: iconst_0       
        //  3316: anewarray       Ljava/lang/Object;
        //  3319: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3322: iconst_0       
        //  3323: anewarray       Ljava/lang/Object;
        //  3326: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //  3329: iconst_1       
        //  3330: anewarray       Ljava/lang/Object;
        //  3333: dup_x2         
        //  3334: dup_x2         
        //  3335: pop            
        //  3336: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  3339: iconst_0       
        //  3340: swap           
        //  3341: aastore        
        //  3342: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oV:([Ljava/lang/Object;)V
        //  3345: aload_3        
        //  3346: iconst_0       
        //  3347: anewarray       Ljava/lang/Object;
        //  3350: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3353: aload_3        
        //  3354: iconst_0       
        //  3355: anewarray       Ljava/lang/Object;
        //  3358: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3361: iconst_0       
        //  3362: anewarray       Ljava/lang/Object;
        //  3365: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //  3368: iconst_1       
        //  3369: anewarray       Ljava/lang/Object;
        //  3372: dup_x2         
        //  3373: dup_x2         
        //  3374: pop            
        //  3375: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  3378: iconst_0       
        //  3379: swap           
        //  3380: aastore        
        //  3381: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oI:([Ljava/lang/Object;)V
        //  3384: aload_3        
        //  3385: iconst_0       
        //  3386: anewarray       Ljava/lang/Object;
        //  3389: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3392: aload_3        
        //  3393: iconst_0       
        //  3394: anewarray       Ljava/lang/Object;
        //  3397: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3400: iconst_0       
        //  3401: anewarray       Ljava/lang/Object;
        //  3404: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //  3407: iconst_1       
        //  3408: anewarray       Ljava/lang/Object;
        //  3411: dup_x2         
        //  3412: dup_x2         
        //  3413: pop            
        //  3414: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  3417: iconst_0       
        //  3418: swap           
        //  3419: aastore        
        //  3420: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_oe:([Ljava/lang/Object;)V
        //  3423: goto            3430
        //  3426: invokestatic    me/frep/vulcan/spigot/Vulcan_s3.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3429: athrow         
        //  3430: aload_3        
        //  3431: iconst_0       
        //  3432: anewarray       Ljava/lang/Object;
        //  3435: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_M:([Ljava/lang/Object;)Z
        //  3438: ifeq            3580
        //  3441: new             Lorg/bukkit/Location;
        //  3444: dup            
        //  3445: aload_3        
        //  3446: iconst_0       
        //  3447: anewarray       Ljava/lang/Object;
        //  3450: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3453: iconst_0       
        //  3454: anewarray       Ljava/lang/Object;
        //  3457: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)Lorg/bukkit/World;
        //  3460: aload_3        
        //  3461: iconst_0       
        //  3462: anewarray       Ljava/lang/Object;
        //  3465: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3468: iconst_0       
        //  3469: anewarray       Ljava/lang/Object;
        //  3472: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_R:([Ljava/lang/Object;)D
        //  3475: aload_3        
        //  3476: iconst_0       
        //  3477: anewarray       Ljava/lang/Object;
        //  3480: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3483: iconst_0       
        //  3484: anewarray       Ljava/lang/Object;
        //  3487: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)D
        //  3490: aload_3        
        //  3491: iconst_0       
        //  3492: anewarray       Ljava/lang/Object;
        //  3495: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  3498: iconst_0       
        //  3499: anewarray       Ljava/lang/Object;
        //  3502: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)D
        //  3505: aload_3        
        //  3506: iconst_0       
        //  3507: anewarray       Ljava/lang/Object;
        //  3510: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  3513: iconst_0       
        //  3514: anewarray       Ljava/lang/Object;
        //  3517: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //  3520: aload_3        
        //  3521: iconst_0       
        //  3522: anewarray       Ljava/lang/Object;
        //  3525: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  3528: iconst_0       
        //  3529: anewarray       Ljava/lang/Object;
        //  3532: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //  3535: invokespecial   org/bukkit/Location.<init>:(Lorg/bukkit/World;DDDFF)V
        //  3538: astore          84
        //  3540: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  3543: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  3546: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  3549: aload_3        
        //  3550: aload           84
        //  3552: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/Vulcan_eR;Lorg/bukkit/Location;)Ljava/lang/Runnable;
        //  3557: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  3562: pop            
        //  3563: aload_3        
        //  3564: iconst_0       
        //  3565: iconst_1       
        //  3566: anewarray       Ljava/lang/Object;
        //  3569: dup_x1         
        //  3570: swap           
        //  3571: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  3574: iconst_0       
        //  3575: swap           
        //  3576: aastore        
        //  3577: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_r:([Ljava/lang/Object;)V
        //  3580: return         
        //    StackMapTable: 00 C3 FF 01 53 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 01 07 00 11 03 FF 00 32 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 00 7C 00 01 07 00 11 03 50 07 00 11 43 01 45 07 00 11 03 50 07 00 11 43 01 45 07 00 11 03 FF 00 80 00 37 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 00 7C 03 03 03 03 03 03 03 03 03 00 01 07 00 11 03 4B 07 00 11 43 01 45 07 00 11 03 52 07 00 11 43 01 45 07 00 11 03 FF 00 00 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 00 7C 00 00 F7 00 8D 01 FF 00 01 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 00 7C 00 02 01 01 4F 07 00 11 03 7E 07 00 11 F9 00 03 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 FB 00 40 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 FB 00 61 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 1F 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 31 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 31 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 FB 00 94 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 FB 00 94 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 51 07 00 11 03 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 5C 07 00 11 03 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 51 07 00 11 03 52 01 FF 00 01 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 4F 07 00 11 03 FB 00 40 52 01 FF 00 08 00 2C 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 02 01 01 48 07 00 11 03 51 07 00 11 03 52 01 F7 00 53 07 00 11 03 FD 00 0E 00 07 01 73 FC 00 2F 07 01 7C 4D 01 4C 07 00 11 03 FA 00 0C 64 07 00 11 03 49 07 00 11 43 01 FF 00 08 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 01 73 00 02 01 01 48 07 00 11 03 56 07 00 11 43 07 00 9E 49 07 00 11 43 01 4B 07 00 11 43 07 00 13 53 07 00 11 03 48 07 00 11 43 07 00 13 56 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 45 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 46 07 00 11 03 5A 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 47 07 00 11 03 F7 00 7C 07 00 11 03 4F 07 00 11 43 07 00 13 49 07 00 11 43 07 00 9E FF 00 00 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 01 73 00 02 07 00 9E 01 5E 07 01 92 4A 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 45 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 45 07 00 11 03 5A 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 46 07 00 11 03 56 07 00 11 43 01 45 07 00 11 03 56 07 00 11 43 01 47 07 00 11 03 F7 00 77 07 00 11 03 40 07 00 13 FF 00 00 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 01 73 00 02 07 00 13 01 45 01 FF 00 8D 00 2E 07 00 02 07 00 77 07 00 15 07 00 13 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 01 00 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  309    336    339    343    Ljava/lang/RuntimeException;
        //  360    391    394    398    Ljava/lang/RuntimeException;
        //  388    412    415    419    Ljava/lang/RuntimeException;
        //  398    422    425    429    Ljava/lang/RuntimeException;
        //  419    443    446    450    Ljava/lang/RuntimeException;
        //  429    453    456    460    Ljava/lang/RuntimeException;
        //  574    586    589    593    Ljava/lang/RuntimeException;
        //  583    602    605    609    Ljava/lang/RuntimeException;
        //  593    612    615    619    Ljava/lang/RuntimeException;
        //  609    635    638    642    Ljava/lang/RuntimeException;
        //  619    645    648    652    Ljava/lang/RuntimeException;
        //  795    810    813    817    Ljava/lang/RuntimeException;
        //  807    877    880    884    Ljava/lang/RuntimeException;
        //  903    918    921    925    Ljava/lang/RuntimeException;
        //  1009   1024   1027   1031   Ljava/lang/RuntimeException;
        //  1148   1163   1166   1170   Ljava/lang/RuntimeException;
        //  1221   1236   1239   1243   Ljava/lang/RuntimeException;
        //  1312   1327   1330   1334   Ljava/lang/RuntimeException;
        //  1403   1418   1421   1425   Ljava/lang/RuntimeException;
        //  1593   1608   1611   1615   Ljava/lang/RuntimeException;
        //  1783   1798   1801   1805   Ljava/lang/RuntimeException;
        //  1795   1820   1823   1827   Ljava/lang/RuntimeException;
        //  1846   1861   1864   1868   Ljava/lang/RuntimeException;
        //  1858   1894   1897   1901   Ljava/lang/RuntimeException;
        //  1920   1935   1938   1942   Ljava/lang/RuntimeException;
        //  1932   1957   1960   1964   Ljava/lang/RuntimeException;
        //  1983   1998   2001   2005   Ljava/lang/RuntimeException;
        //  2089   2104   2107   2111   Ljava/lang/RuntimeException;
        //  2101   2126   2129   2133   Ljava/lang/RuntimeException;
        //  2152   2233   2236   2240   Ljava/lang/RuntimeException;
        //  2277   2320   2330   2334   Ljava/lang/RuntimeException;
        //  2347   2381   2384   2388   Ljava/lang/RuntimeException;
        //  2378   2395   2398   2402   Ljava/lang/RuntimeException;
        //  2402   2417   2420   2424   Ljava/lang/RuntimeException;
        //  2414   2444   2447   2451   Ljava/lang/RuntimeException;
        //  2424   2458   2461   2465   Ljava/lang/RuntimeException;
        //  2465   2474   2477   2481   Ljava/lang/RuntimeException;
        //  2468   2498   2501   2505   Ljava/lang/RuntimeException;
        //  2481   2511   2514   2518   Ljava/lang/RuntimeException;
        //  2505   2538   2541   2545   Ljava/lang/RuntimeException;
        //  2518   2568   2571   2575   Ljava/lang/RuntimeException;
        //  2545   2578   2581   2585   Ljava/lang/RuntimeException;
        //  2575   2605   2608   2612   Ljava/lang/RuntimeException;
        //  2585   2615   2618   2622   Ljava/lang/RuntimeException;
        //  2612   2645   2648   2652   Ljava/lang/RuntimeException;
        //  2622   2655   2658   2662   Ljava/lang/RuntimeException;
        //  2652   2682   2685   2689   Ljava/lang/RuntimeException;
        //  2662   2693   2696   2700   Ljava/lang/RuntimeException;
        //  2689   2724   2727   2731   Ljava/lang/RuntimeException;
        //  2700   2734   2737   2741   Ljava/lang/RuntimeException;
        //  2731   2761   2764   2768   Ljava/lang/RuntimeException;
        //  2741   2771   2774   2778   Ljava/lang/RuntimeException;
        //  2768   2798   2801   2805   Ljava/lang/RuntimeException;
        //  2778   2810   2813   2817   Ljava/lang/RuntimeException;
        //  2805   2939   2942   2946   Ljava/lang/RuntimeException;
        //  2817   2959   2962   2966   Ljava/lang/RuntimeException;
        //  2946   2973   2976   2980   Ljava/lang/RuntimeException;
        //  2980   3020   3023   3027   Ljava/lang/RuntimeException;
        //  2997   3030   3033   3037   Ljava/lang/RuntimeException;
        //  3027   3057   3060   3064   Ljava/lang/RuntimeException;
        //  3037   3067   3070   3074   Ljava/lang/RuntimeException;
        //  3064   3097   3100   3104   Ljava/lang/RuntimeException;
        //  3074   3107   3110   3114   Ljava/lang/RuntimeException;
        //  3104   3134   3137   3141   Ljava/lang/RuntimeException;
        //  3114   3144   3147   3151   Ljava/lang/RuntimeException;
        //  3141   3175   3178   3182   Ljava/lang/RuntimeException;
        //  3151   3185   3188   3192   Ljava/lang/RuntimeException;
        //  3182   3212   3215   3219   Ljava/lang/RuntimeException;
        //  3192   3223   3226   3230   Ljava/lang/RuntimeException;
        //  3219   3250   3253   3257   Ljava/lang/RuntimeException;
        //  3230   3260   3263   3267   Ljava/lang/RuntimeException;
        //  3257   3287   3290   3294   Ljava/lang/RuntimeException;
        //  3267   3299   3302   3306   Ljava/lang/RuntimeException;
        //  3294   3423   3426   3430   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0398:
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
    
    private static void lambda$handle$0(final Vulcan_eR vulcan_eR, final Location location) {
        vulcan_eR.Vulcan_h(new Object[0]).teleport(location, PlayerTeleportEvent$TeleportCause.UNKNOWN);
    }
    
    public static void Vulcan_n(final boolean vulcan_T) {
        Vulcan_s3.Vulcan_T = vulcan_T;
    }
    
    public static boolean Vulcan_e() {
        return Vulcan_s3.Vulcan_T;
    }
    
    public static boolean Vulcan_L() {
        final boolean vulcan_e = Vulcan_e();
        try {
            if (!vulcan_e) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-8214528308219776187L, -5869314430464134369L, MethodHandles.lookup().lookupClass()).a(239663583868454L);
        if (Vulcan_e()) {
            Vulcan_n(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
