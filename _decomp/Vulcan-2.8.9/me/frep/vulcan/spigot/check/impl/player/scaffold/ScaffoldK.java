// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Map;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'K', complexType = "Limit", description = "Bridging too quickly.")
public class ScaffoldK extends AbstractCheck
{
    private int Vulcan_x;
    private final Map Vulcan_X;
    private int Vulcan_F;
    private static final String b;
    
    public ScaffoldK(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_X = new HashMap();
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
        //    21: ldc2_w          134294113324725
        //    24: lxor           
        //    25: dup2           
        //    26: bipush          32
        //    28: lushr          
        //    29: l2i            
        //    30: istore          5
        //    32: dup2           
        //    33: bipush          32
        //    35: lshl           
        //    36: bipush          40
        //    38: lushr          
        //    39: l2i            
        //    40: istore          6
        //    42: dup2           
        //    43: bipush          56
        //    45: lshl           
        //    46: bipush          56
        //    48: lushr          
        //    49: l2i            
        //    50: istore          7
        //    52: pop2           
        //    53: dup2           
        //    54: ldc2_w          99927444616179
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          69226156387839
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          5205288039344
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          101805075176407
        //    78: lxor           
        //    79: lstore          14
        //    81: dup2           
        //    82: ldc2_w          127598532482992
        //    85: lxor           
        //    86: lstore          16
        //    88: dup2           
        //    89: ldc2_w          81541055647596
        //    92: lxor           
        //    93: lstore          18
        //    95: pop2           
        //    96: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    99: istore          20
        //   101: aload_2        
        //   102: lload           18
        //   104: iconst_1       
        //   105: anewarray       Ljava/lang/Object;
        //   108: dup_x2         
        //   109: dup_x2         
        //   110: pop            
        //   111: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   120: iload           20
        //   122: ifne            776
        //   125: ifeq            750
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: aload_2        
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   150: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   153: astore          21
        //   155: aload           21
        //   157: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   160: iload           20
        //   162: lload_3        
        //   163: lconst_0       
        //   164: lcmp           
        //   165: ifle            203
        //   168: ifne            201
        //   171: ifne            284
        //   174: goto            181
        //   177: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload           21
        //   183: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   186: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   191: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_ja:(Lorg/bukkit/Material;)Z
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: iload           20
        //   203: lload_3        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            265
        //   209: ifne            263
        //   212: ifne            284
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: aload_0        
        //   223: iconst_1       
        //   224: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   227: dup            
        //   228: iconst_0       
        //   229: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   232: aastore        
        //   233: lload           14
        //   235: iconst_2       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x2         
        //   240: dup_x2         
        //   241: pop            
        //   242: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   245: iconst_1       
        //   246: swap           
        //   247: aastore        
        //   248: dup_x1         
        //   249: swap           
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_H:([Ljava/lang/Object;)Z
        //   256: goto            263
        //   259: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: iload           20
        //   265: lload_3        
        //   266: lconst_0       
        //   267: lcmp           
        //   268: ifle            294
        //   271: ifne            292
        //   274: ifeq            285
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: return         
        //   285: iconst_0       
        //   286: anewarray       Ljava/lang/Object;
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_K:([Ljava/lang/Object;)Z
        //   292: iload           20
        //   294: ifne            399
        //   297: ifeq            354
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: aload_0        
        //   308: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   318: iconst_0       
        //   319: anewarray       Ljava/lang/Object;
        //   322: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)Z
        //   325: iload           20
        //   327: lload_3        
        //   328: lconst_0       
        //   329: lcmp           
        //   330: ifle            401
        //   333: ifne            399
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: ifeq            354
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: return         
        //   354: iload           5
        //   356: iload           6
        //   358: aload           21
        //   360: iload           7
        //   362: i2b            
        //   363: iconst_4       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x1         
        //   368: swap           
        //   369: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   372: iconst_3       
        //   373: swap           
        //   374: aastore        
        //   375: dup_x1         
        //   376: swap           
        //   377: iconst_2       
        //   378: swap           
        //   379: aastore        
        //   380: dup_x1         
        //   381: swap           
        //   382: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   385: iconst_1       
        //   386: swap           
        //   387: aastore        
        //   388: dup_x1         
        //   389: swap           
        //   390: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   393: iconst_0       
        //   394: swap           
        //   395: aastore        
        //   396: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   399: iload           20
        //   401: lload_3        
        //   402: lconst_0       
        //   403: lcmp           
        //   404: iflt            442
        //   407: ifne            440
        //   410: ifeq            739
        //   413: goto            420
        //   416: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   419: athrow         
        //   420: aload_0        
        //   421: iconst_0       
        //   422: anewarray       Ljava/lang/Object;
        //   425: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_A:([Ljava/lang/Object;)I
        //   428: aload_0        
        //   429: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_x:I
        //   432: isub           
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: iload           20
        //   442: lload_3        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: iflt            532
        //   448: ifne            530
        //   451: bipush          20
        //   453: if_icmple       739
        //   456: goto            463
        //   459: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   462: athrow         
        //   463: aload_0        
        //   464: dup            
        //   465: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_F:I
        //   468: iconst_1       
        //   469: iadd           
        //   470: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_F:I
        //   473: aload_0        
        //   474: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_X:Ljava/util/Map;
        //   477: aload_0        
        //   478: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_F:I
        //   481: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   484: invokestatic    java/lang/System.currentTimeMillis:()J
        //   487: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   490: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   495: pop            
        //   496: invokestatic    java/lang/System.currentTimeMillis:()J
        //   499: aload_0        
        //   500: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_X:Ljava/util/Map;
        //   503: iconst_1       
        //   504: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   507: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   512: checkcast       Ljava/lang/Long;
        //   515: invokevirtual   java/lang/Long.longValue:()J
        //   518: lsub           
        //   519: ldc2_w          1000
        //   522: lcmp           
        //   523: goto            530
        //   526: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   529: athrow         
        //   530: iload           20
        //   532: ifne            561
        //   535: ifle            739
        //   538: goto            545
        //   541: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   544: athrow         
        //   545: aload_0        
        //   546: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_X:Ljava/util/Map;
        //   549: invokeinterface java/util/Map.size:()I
        //   554: goto            561
        //   557: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   560: athrow         
        //   561: istore          22
        //   563: iload           22
        //   565: lload_3        
        //   566: lconst_0       
        //   567: lcmp           
        //   568: ifle            638
        //   571: iload           20
        //   573: ifne            638
        //   576: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qA:I
        //   579: if_icmplt       710
        //   582: goto            589
        //   585: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: aload_0        
        //   590: iload           20
        //   592: lload_3        
        //   593: lconst_0       
        //   594: lcmp           
        //   595: ifle            736
        //   598: ifne            735
        //   601: goto            608
        //   604: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   607: athrow         
        //   608: lload           16
        //   610: iconst_1       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x2         
        //   615: dup_x2         
        //   616: pop            
        //   617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_p:([Ljava/lang/Object;)D
        //   626: aload_0        
        //   627: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_A:D
        //   630: dcmpl          
        //   631: goto            638
        //   634: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   637: athrow         
        //   638: lload_3        
        //   639: lconst_0       
        //   640: lcmp           
        //   641: ifle            700
        //   644: ifle            725
        //   647: aload_0        
        //   648: new             Ljava/lang/StringBuilder;
        //   651: dup            
        //   652: invokespecial   java/lang/StringBuilder.<init>:()V
        //   655: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.b:Ljava/lang/String;
        //   658: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   661: iload           22
        //   663: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   666: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   669: lload           8
        //   671: iconst_2       
        //   672: anewarray       Ljava/lang/Object;
        //   675: dup_x2         
        //   676: dup_x2         
        //   677: pop            
        //   678: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   681: iconst_1       
        //   682: swap           
        //   683: aastore        
        //   684: dup_x1         
        //   685: swap           
        //   686: iconst_0       
        //   687: swap           
        //   688: aastore        
        //   689: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_s:([Ljava/lang/Object;)V
        //   692: lload_3        
        //   693: lconst_0       
        //   694: lcmp           
        //   695: ifle            734
        //   698: iload           20
        //   700: ifeq            725
        //   703: goto            710
        //   706: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: aload_0        
        //   711: iconst_0       
        //   712: anewarray       Ljava/lang/Object;
        //   715: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_f:([Ljava/lang/Object;)V
        //   718: goto            725
        //   721: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   724: athrow         
        //   725: aload_0        
        //   726: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_X:Ljava/util/Map;
        //   729: invokeinterface java/util/Map.clear:()V
        //   734: aload_0        
        //   735: iconst_0       
        //   736: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_F:I
        //   739: iload           20
        //   741: lload_3        
        //   742: lconst_0       
        //   743: lcmp           
        //   744: iflt            769
        //   747: ifeq            888
        //   750: aload_2        
        //   751: lload           10
        //   753: iconst_1       
        //   754: anewarray       Ljava/lang/Object;
        //   757: dup_x2         
        //   758: dup_x2         
        //   759: pop            
        //   760: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   763: iconst_0       
        //   764: swap           
        //   765: aastore        
        //   766: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //   769: goto            776
        //   772: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   775: athrow         
        //   776: ifeq            888
        //   779: aload_0        
        //   780: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   783: iconst_0       
        //   784: anewarray       Ljava/lang/Object;
        //   787: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction;
        //   790: astore          21
        //   792: aload           21
        //   794: lload           12
        //   796: iconst_1       
        //   797: anewarray       Ljava/lang/Object;
        //   800: dup_x2         
        //   801: dup_x2         
        //   802: pop            
        //   803: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   806: iconst_0       
        //   807: swap           
        //   808: aastore        
        //   809: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   812: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.START_SNEAKING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   815: lload_3        
        //   816: lconst_0       
        //   817: lcmp           
        //   818: iflt            866
        //   821: iload           20
        //   823: ifne            866
        //   826: if_acmpeq       869
        //   829: goto            836
        //   832: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   835: athrow         
        //   836: aload           21
        //   838: lload           12
        //   840: iconst_1       
        //   841: anewarray       Ljava/lang/Object;
        //   844: dup_x2         
        //   845: dup_x2         
        //   846: pop            
        //   847: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   850: iconst_0       
        //   851: swap           
        //   852: aastore        
        //   853: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_a:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   856: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.STOP_SNEAKING:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   859: goto            866
        //   862: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   865: athrow         
        //   866: if_acmpne       888
        //   869: aload_0        
        //   870: aload_0        
        //   871: iconst_0       
        //   872: anewarray       Ljava/lang/Object;
        //   875: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_A:([Ljava/lang/Object;)I
        //   878: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.Vulcan_x:I
        //   881: goto            888
        //   884: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   887: athrow         
        //   888: return         
        //    StackMapTable: 00 42 FF 00 83 00 0E 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 00 01 07 00 24 03 FF 00 29 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 01 07 00 24 03 4F 07 00 24 43 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 4E 07 00 24 03 64 07 00 24 43 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 4E 07 00 24 03 00 46 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 48 07 00 24 03 5F 07 00 24 43 01 45 07 00 24 03 00 6C 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 4E 07 00 24 03 4F 07 00 24 43 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 50 07 00 24 03 7E 07 00 24 43 01 FF 00 01 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 00 02 01 01 48 07 00 24 03 4B 07 00 24 43 01 FF 00 17 00 10 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 01 00 01 07 00 24 03 4E 07 00 24 43 07 00 02 59 07 00 24 43 01 7D 01 45 07 00 24 03 4A 07 00 24 03 08 40 07 00 02 FF 00 00 00 10 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 5C 01 00 02 07 00 02 01 FA 00 02 FA 00 0A 52 01 42 07 00 24 43 01 FF 00 37 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 DD 00 01 07 00 24 03 59 07 00 24 FF 00 03 00 0F 07 00 02 07 00 4C 07 00 2C 04 01 01 01 04 04 04 04 04 04 01 07 00 DD 00 02 07 00 E3 07 00 E3 02 4E 07 00 24 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  101    128    131    135    Ljava/lang/RuntimeException;
        //  155    174    177    181    Ljava/lang/RuntimeException;
        //  171    194    197    201    Ljava/lang/RuntimeException;
        //  201    215    218    222    Ljava/lang/RuntimeException;
        //  212    256    259    263    Ljava/lang/RuntimeException;
        //  263    277    280    284    Ljava/lang/RuntimeException;
        //  292    300    303    307    Ljava/lang/RuntimeException;
        //  297    336    339    343    Ljava/lang/RuntimeException;
        //  307    346    349    353    Ljava/lang/RuntimeException;
        //  399    413    416    420    Ljava/lang/RuntimeException;
        //  410    433    436    440    Ljava/lang/RuntimeException;
        //  440    456    459    463    Ljava/lang/RuntimeException;
        //  451    523    526    530    Ljava/lang/RuntimeException;
        //  530    538    541    545    Ljava/lang/RuntimeException;
        //  535    554    557    561    Ljava/lang/RuntimeException;
        //  563    582    585    589    Ljava/lang/RuntimeException;
        //  576    601    604    608    Ljava/lang/RuntimeException;
        //  589    631    634    638    Ljava/lang/RuntimeException;
        //  638    703    706    710    Ljava/lang/RuntimeException;
        //  647    718    721    725    Ljava/lang/RuntimeException;
        //  739    769    772    776    Ljava/lang/RuntimeException;
        //  792    829    832    836    Ljava/lang/RuntimeException;
        //  826    859    862    866    Ljava/lang/RuntimeException;
        //  866    881    884    888    Ljava/lang/RuntimeException;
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 85);
        final char[] charArray = "DN\u0003d+L\u000f".toCharArray();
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
                        case 0 -> 112;
                        case 1 -> 118;
                        case 2 -> 57;
                        case 3 -> 68;
                        case 4 -> 16;
                        case 5 -> 109;
                        default -> 103;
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
