// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.entityflight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Entity Flight", type = 'B', complexType = "Hover", description = "Hovering while riding an entity.")
public class EntityFlightB extends AbstractCheck
{
    private static int[] Vulcan_Q;
    private static final String[] b;
    
    public EntityFlightB(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          118241852980247
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          127598532482992
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_g:()[I
        //    45: astore          11
        //    47: aload_2        
        //    48: lload           5
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //    66: aload           11
        //    68: ifnonnull       95
        //    71: ifeq            3072
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           11
        //    97: lload_3        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: iflt            139
        //   103: ifnonnull       137
        //   106: ifeq            117
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: return         
        //   117: aload_0        
        //   118: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   121: iconst_0       
        //   122: anewarray       Ljava/lang/Object;
        //   125: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   128: iconst_0       
        //   129: anewarray       Ljava/lang/Object;
        //   132: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)D
        //   135: dconst_0       
        //   136: dcmpg          
        //   137: aload           11
        //   139: ifnonnull       172
        //   142: ifge            153
        //   145: goto            152
        //   148: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: return         
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   164: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   169: instanceof      Lorg/bukkit/entity/Horse;
        //   172: istore          12
        //   174: aload_0        
        //   175: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   185: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   190: instanceof      Lorg/bukkit/entity/Pig;
        //   193: istore          13
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/Object;
        //   199: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   202: aload           11
        //   204: lload_3        
        //   205: lconst_0       
        //   206: lcmp           
        //   207: iflt            251
        //   210: ifnonnull       249
        //   213: ifeq            268
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload_0        
        //   224: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   234: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   239: instanceof      Lorg/bukkit/entity/Donkey;
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: aload           11
        //   251: ifnonnull       265
        //   254: ifeq            268
        //   257: goto            264
        //   260: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: iconst_1       
        //   265: goto            269
        //   268: iconst_0       
        //   269: istore          14
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   275: iconst_0       
        //   276: anewarray       Ljava/lang/Object;
        //   279: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   282: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   287: instanceof      Lorg/bukkit/entity/ZombieHorse;
        //   290: istore          15
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   296: iconst_0       
        //   297: anewarray       Ljava/lang/Object;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   303: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   308: instanceof      Lorg/bukkit/entity/SkeletonHorse;
        //   311: istore          16
        //   313: iconst_0       
        //   314: anewarray       Ljava/lang/Object;
        //   317: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_X:([Ljava/lang/Object;)Z
        //   320: aload           11
        //   322: lload_3        
        //   323: lconst_0       
        //   324: lcmp           
        //   325: iflt            369
        //   328: ifnonnull       367
        //   331: ifeq            386
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: aload_0        
        //   342: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   345: iconst_0       
        //   346: anewarray       Ljava/lang/Object;
        //   349: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   352: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   357: instanceof      Lorg/bukkit/entity/Camel;
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: aload           11
        //   369: ifnonnull       383
        //   372: ifeq            386
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: iconst_1       
        //   383: goto            387
        //   386: iconst_0       
        //   387: istore          17
        //   389: aload_0        
        //   390: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   393: iconst_0       
        //   394: anewarray       Ljava/lang/Object;
        //   397: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   400: iconst_0       
        //   401: anewarray       Ljava/lang/Object;
        //   404: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ht:([Ljava/lang/Object;)I
        //   407: aload           11
        //   409: ifnonnull       432
        //   412: bipush          100
        //   414: if_icmpge       435
        //   417: goto            424
        //   420: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   423: athrow         
        //   424: iconst_1       
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: goto            436
        //   435: iconst_0       
        //   436: istore          18
        //   438: aload_0        
        //   439: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   442: iconst_0       
        //   443: anewarray       Ljava/lang/Object;
        //   446: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   449: iconst_0       
        //   450: anewarray       Ljava/lang/Object;
        //   453: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)I
        //   456: aload           11
        //   458: ifnonnull       481
        //   461: bipush          100
        //   463: if_icmpge       484
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: iconst_1       
        //   474: goto            481
        //   477: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   480: athrow         
        //   481: goto            485
        //   484: iconst_0       
        //   485: istore          19
        //   487: aload_0        
        //   488: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   491: iconst_0       
        //   492: anewarray       Ljava/lang/Object;
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   498: iconst_0       
        //   499: anewarray       Ljava/lang/Object;
        //   502: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H1:([Ljava/lang/Object;)I
        //   505: aload           11
        //   507: ifnonnull       530
        //   510: bipush          100
        //   512: if_icmpge       533
        //   515: goto            522
        //   518: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: iconst_1       
        //   523: goto            530
        //   526: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   529: athrow         
        //   530: goto            534
        //   533: iconst_0       
        //   534: istore          20
        //   536: aload_0        
        //   537: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   540: iconst_0       
        //   541: anewarray       Ljava/lang/Object;
        //   544: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   547: iconst_0       
        //   548: anewarray       Ljava/lang/Object;
        //   551: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   554: istore          21
        //   556: aload_0        
        //   557: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   560: iconst_0       
        //   561: anewarray       Ljava/lang/Object;
        //   564: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   567: iconst_0       
        //   568: anewarray       Ljava/lang/Object;
        //   571: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)I
        //   574: istore          22
        //   576: aload_0        
        //   577: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   580: iconst_0       
        //   581: anewarray       Ljava/lang/Object;
        //   584: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   587: iconst_0       
        //   588: anewarray       Ljava/lang/Object;
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)D
        //   594: dstore          23
        //   596: aload_0        
        //   597: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   600: iconst_0       
        //   601: anewarray       Ljava/lang/Object;
        //   604: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   607: iconst_0       
        //   608: anewarray       Ljava/lang/Object;
        //   611: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_W:([Ljava/lang/Object;)D
        //   614: dstore          25
        //   616: dload           23
        //   618: dload           25
        //   620: dsub           
        //   621: invokestatic    java/lang/Math.abs:(D)D
        //   624: dstore          27
        //   626: iload           22
        //   628: aload           11
        //   630: lload_3        
        //   631: lconst_0       
        //   632: lcmp           
        //   633: ifle            669
        //   636: ifnonnull       667
        //   639: bipush          30
        //   641: if_icmple       847
        //   644: goto            651
        //   647: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   650: athrow         
        //   651: dload           23
        //   653: invokestatic    java/lang/Math.abs:(D)D
        //   656: ldc2_w          5.0
        //   659: dcmpg          
        //   660: goto            667
        //   663: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   666: athrow         
        //   667: aload           11
        //   669: lload_3        
        //   670: lconst_0       
        //   671: lcmp           
        //   672: iflt            703
        //   675: ifnonnull       701
        //   678: ifge            847
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: dload           27
        //   690: ldc2_w          0.05
        //   693: dcmpg          
        //   694: goto            701
        //   697: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   700: athrow         
        //   701: aload           11
        //   703: lload_3        
        //   704: lconst_0       
        //   705: lcmp           
        //   706: iflt            726
        //   709: ifnonnull       724
        //   712: ifge            847
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: iload           18
        //   724: aload           11
        //   726: lload_3        
        //   727: lconst_0       
        //   728: lcmp           
        //   729: iflt            749
        //   732: ifnonnull       747
        //   735: ifne            847
        //   738: goto            745
        //   741: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   744: athrow         
        //   745: iload           19
        //   747: aload           11
        //   749: lload_3        
        //   750: lconst_0       
        //   751: lcmp           
        //   752: iflt            772
        //   755: ifnonnull       770
        //   758: ifne            847
        //   761: goto            768
        //   764: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   767: athrow         
        //   768: iload           20
        //   770: aload           11
        //   772: lload_3        
        //   773: lconst_0       
        //   774: lcmp           
        //   775: iflt            795
        //   778: ifnonnull       793
        //   781: ifne            847
        //   784: goto            791
        //   787: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   790: athrow         
        //   791: iload           21
        //   793: aload           11
        //   795: lload_3        
        //   796: lconst_0       
        //   797: lcmp           
        //   798: ifle            830
        //   801: ifnonnull       828
        //   804: iconst_5       
        //   805: if_icmple       847
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: dload           23
        //   817: ldc2_w          -1.5
        //   820: dcmpl          
        //   821: goto            828
        //   824: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   827: athrow         
        //   828: aload           11
        //   830: ifnonnull       844
        //   833: ifle            847
        //   836: goto            843
        //   839: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   842: athrow         
        //   843: iconst_1       
        //   844: goto            848
        //   847: iconst_0       
        //   848: istore          29
        //   850: iload           12
        //   852: aload           11
        //   854: lload_3        
        //   855: lconst_0       
        //   856: lcmp           
        //   857: iflt            1229
        //   860: ifnonnull       1227
        //   863: ifeq            1218
        //   866: goto            873
        //   869: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   872: athrow         
        //   873: aload_0        
        //   874: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   877: iconst_0       
        //   878: anewarray       Ljava/lang/Object;
        //   881: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   884: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   889: checkcast       Lorg/bukkit/entity/Horse;
        //   892: astore          30
        //   894: iconst_0       
        //   895: anewarray       Ljava/lang/Object;
        //   898: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   901: aload           11
        //   903: ifnonnull       962
        //   906: ifeq            955
        //   909: goto            916
        //   912: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   915: athrow         
        //   916: aload           30
        //   918: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //   921: invokeinterface org/bukkit/entity/Horse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   926: aload           11
        //   928: lload_3        
        //   929: lconst_0       
        //   930: lcmp           
        //   931: iflt            964
        //   934: ifnonnull       962
        //   937: goto            944
        //   940: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   943: athrow         
        //   944: ifeq            955
        //   947: goto            954
        //   950: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   953: athrow         
        //   954: return         
        //   955: iconst_0       
        //   956: anewarray       Ljava/lang/Object;
        //   959: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   962: aload           11
        //   964: ifnonnull       1023
        //   967: ifeq            1016
        //   970: goto            977
        //   973: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   976: athrow         
        //   977: aload           30
        //   979: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   982: invokeinterface org/bukkit/entity/Horse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   987: aload           11
        //   989: lload_3        
        //   990: lconst_0       
        //   991: lcmp           
        //   992: iflt            1025
        //   995: ifnonnull       1023
        //   998: goto            1005
        //  1001: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1004: athrow         
        //  1005: ifeq            1016
        //  1008: goto            1015
        //  1011: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1014: athrow         
        //  1015: return         
        //  1016: aload           30
        //  1018: invokeinterface org/bukkit/entity/Horse.isLeashed:()Z
        //  1023: aload           11
        //  1025: lload_3        
        //  1026: lconst_0       
        //  1027: lcmp           
        //  1028: iflt            1049
        //  1031: ifnonnull       1047
        //  1034: ifeq            1045
        //  1037: goto            1044
        //  1040: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1043: athrow         
        //  1044: return         
        //  1045: iload           29
        //  1047: aload           11
        //  1049: ifnonnull       1111
        //  1052: ifeq            1198
        //  1055: goto            1062
        //  1058: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1061: athrow         
        //  1062: aload_0        
        //  1063: lload_3        
        //  1064: lconst_0       
        //  1065: lcmp           
        //  1066: ifle            1115
        //  1069: aload           11
        //  1071: ifnonnull       1115
        //  1074: goto            1081
        //  1077: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1080: athrow         
        //  1081: lload           9
        //  1083: iconst_1       
        //  1084: anewarray       Ljava/lang/Object;
        //  1087: dup_x2         
        //  1088: dup_x2         
        //  1089: pop            
        //  1090: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1093: iconst_0       
        //  1094: swap           
        //  1095: aastore        
        //  1096: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  1099: aload_0        
        //  1100: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  1103: dcmpl          
        //  1104: goto            1111
        //  1107: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1110: athrow         
        //  1111: ifle            1213
        //  1114: aload_0        
        //  1115: new             Ljava/lang/StringBuilder;
        //  1118: dup            
        //  1119: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1122: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1125: iconst_4       
        //  1126: aaload         
        //  1127: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1130: dload           23
        //  1132: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1135: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1138: iconst_5       
        //  1139: aaload         
        //  1140: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1143: dload           27
        //  1145: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1148: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1151: iconst_0       
        //  1152: aaload         
        //  1153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1156: iload           21
        //  1158: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1161: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1164: lload           7
        //  1166: iconst_2       
        //  1167: anewarray       Ljava/lang/Object;
        //  1170: dup_x2         
        //  1171: dup_x2         
        //  1172: pop            
        //  1173: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1176: iconst_1       
        //  1177: swap           
        //  1178: aastore        
        //  1179: dup_x1         
        //  1180: swap           
        //  1181: iconst_0       
        //  1182: swap           
        //  1183: aastore        
        //  1184: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  1187: aload           11
        //  1189: lload_3        
        //  1190: lconst_0       
        //  1191: lcmp           
        //  1192: iflt            1215
        //  1195: ifnull          1213
        //  1198: aload_0        
        //  1199: iconst_0       
        //  1200: anewarray       Ljava/lang/Object;
        //  1203: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  1206: goto            1213
        //  1209: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1212: athrow         
        //  1213: aload           11
        //  1215: ifnull          3072
        //  1218: iload           13
        //  1220: goto            1227
        //  1223: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1226: athrow         
        //  1227: aload           11
        //  1229: lload_3        
        //  1230: lconst_0       
        //  1231: lcmp           
        //  1232: ifle            1605
        //  1235: ifnonnull       1603
        //  1238: ifeq            1594
        //  1241: goto            1248
        //  1244: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: aload_0        
        //  1249: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1252: iconst_0       
        //  1253: anewarray       Ljava/lang/Object;
        //  1256: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1259: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1264: checkcast       Lorg/bukkit/entity/Pig;
        //  1267: astore          30
        //  1269: iconst_0       
        //  1270: anewarray       Ljava/lang/Object;
        //  1273: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1276: aload           11
        //  1278: ifnonnull       1337
        //  1281: ifeq            1330
        //  1284: goto            1291
        //  1287: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1290: athrow         
        //  1291: aload           30
        //  1293: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  1296: invokeinterface org/bukkit/entity/Pig.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1301: aload           11
        //  1303: lload_3        
        //  1304: lconst_0       
        //  1305: lcmp           
        //  1306: iflt            1339
        //  1309: ifnonnull       1337
        //  1312: goto            1319
        //  1315: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1318: athrow         
        //  1319: ifeq            1330
        //  1322: goto            1329
        //  1325: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1328: athrow         
        //  1329: return         
        //  1330: iconst_0       
        //  1331: anewarray       Ljava/lang/Object;
        //  1334: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1337: aload           11
        //  1339: ifnonnull       1398
        //  1342: ifeq            1391
        //  1345: goto            1352
        //  1348: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1351: athrow         
        //  1352: aload           30
        //  1354: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  1357: invokeinterface org/bukkit/entity/Pig.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1362: aload           11
        //  1364: lload_3        
        //  1365: lconst_0       
        //  1366: lcmp           
        //  1367: iflt            1400
        //  1370: ifnonnull       1398
        //  1373: goto            1380
        //  1376: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1379: athrow         
        //  1380: ifeq            1391
        //  1383: goto            1390
        //  1386: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1389: athrow         
        //  1390: return         
        //  1391: aload           30
        //  1393: invokeinterface org/bukkit/entity/Pig.isLeashed:()Z
        //  1398: aload           11
        //  1400: lload_3        
        //  1401: lconst_0       
        //  1402: lcmp           
        //  1403: ifle            1424
        //  1406: ifnonnull       1422
        //  1409: ifeq            1420
        //  1412: goto            1419
        //  1415: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1418: athrow         
        //  1419: return         
        //  1420: iload           29
        //  1422: aload           11
        //  1424: ifnonnull       1486
        //  1427: ifeq            1574
        //  1430: goto            1437
        //  1433: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1436: athrow         
        //  1437: aload_0        
        //  1438: lload_3        
        //  1439: lconst_0       
        //  1440: lcmp           
        //  1441: iflt            1490
        //  1444: aload           11
        //  1446: ifnonnull       1490
        //  1449: goto            1456
        //  1452: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1455: athrow         
        //  1456: lload           9
        //  1458: iconst_1       
        //  1459: anewarray       Ljava/lang/Object;
        //  1462: dup_x2         
        //  1463: dup_x2         
        //  1464: pop            
        //  1465: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1468: iconst_0       
        //  1469: swap           
        //  1470: aastore        
        //  1471: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  1474: aload_0        
        //  1475: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  1478: dcmpl          
        //  1479: goto            1486
        //  1482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1485: athrow         
        //  1486: ifle            1589
        //  1489: aload_0        
        //  1490: new             Ljava/lang/StringBuilder;
        //  1493: dup            
        //  1494: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1497: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1500: iconst_1       
        //  1501: aaload         
        //  1502: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1505: dload           23
        //  1507: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1510: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1513: iconst_2       
        //  1514: aaload         
        //  1515: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1518: dload           27
        //  1520: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1523: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1526: bipush          8
        //  1528: aaload         
        //  1529: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1532: iload           21
        //  1534: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1537: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1540: lload           7
        //  1542: iconst_2       
        //  1543: anewarray       Ljava/lang/Object;
        //  1546: dup_x2         
        //  1547: dup_x2         
        //  1548: pop            
        //  1549: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1552: iconst_1       
        //  1553: swap           
        //  1554: aastore        
        //  1555: dup_x1         
        //  1556: swap           
        //  1557: iconst_0       
        //  1558: swap           
        //  1559: aastore        
        //  1560: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  1563: aload           11
        //  1565: lload_3        
        //  1566: lconst_0       
        //  1567: lcmp           
        //  1568: iflt            1591
        //  1571: ifnull          1589
        //  1574: aload_0        
        //  1575: iconst_0       
        //  1576: anewarray       Ljava/lang/Object;
        //  1579: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  1582: goto            1589
        //  1585: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1588: athrow         
        //  1589: aload           11
        //  1591: ifnull          3072
        //  1594: iload           14
        //  1596: goto            1603
        //  1599: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1602: athrow         
        //  1603: aload           11
        //  1605: lload_3        
        //  1606: lconst_0       
        //  1607: lcmp           
        //  1608: iflt            1982
        //  1611: ifnonnull       1980
        //  1614: ifeq            1971
        //  1617: goto            1624
        //  1620: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1623: athrow         
        //  1624: aload_0        
        //  1625: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1628: iconst_0       
        //  1629: anewarray       Ljava/lang/Object;
        //  1632: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1635: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1640: checkcast       Lorg/bukkit/entity/Donkey;
        //  1643: astore          30
        //  1645: iconst_0       
        //  1646: anewarray       Ljava/lang/Object;
        //  1649: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1652: aload           11
        //  1654: ifnonnull       1713
        //  1657: ifeq            1706
        //  1660: goto            1667
        //  1663: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1666: athrow         
        //  1667: aload           30
        //  1669: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  1672: invokeinterface org/bukkit/entity/Donkey.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1677: aload           11
        //  1679: lload_3        
        //  1680: lconst_0       
        //  1681: lcmp           
        //  1682: iflt            1715
        //  1685: ifnonnull       1713
        //  1688: goto            1695
        //  1691: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1694: athrow         
        //  1695: ifeq            1706
        //  1698: goto            1705
        //  1701: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1704: athrow         
        //  1705: return         
        //  1706: iconst_0       
        //  1707: anewarray       Ljava/lang/Object;
        //  1710: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1713: aload           11
        //  1715: ifnonnull       1774
        //  1718: ifeq            1767
        //  1721: goto            1728
        //  1724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1727: athrow         
        //  1728: aload           30
        //  1730: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  1733: invokeinterface org/bukkit/entity/Donkey.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1738: aload           11
        //  1740: lload_3        
        //  1741: lconst_0       
        //  1742: lcmp           
        //  1743: ifle            1776
        //  1746: ifnonnull       1774
        //  1749: goto            1756
        //  1752: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1755: athrow         
        //  1756: ifeq            1767
        //  1759: goto            1766
        //  1762: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1765: athrow         
        //  1766: return         
        //  1767: aload           30
        //  1769: invokeinterface org/bukkit/entity/Donkey.isLeashed:()Z
        //  1774: aload           11
        //  1776: lload_3        
        //  1777: lconst_0       
        //  1778: lcmp           
        //  1779: ifle            1800
        //  1782: ifnonnull       1798
        //  1785: ifeq            1796
        //  1788: goto            1795
        //  1791: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1794: athrow         
        //  1795: return         
        //  1796: iload           29
        //  1798: aload           11
        //  1800: ifnonnull       1862
        //  1803: ifeq            1951
        //  1806: goto            1813
        //  1809: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1812: athrow         
        //  1813: aload_0        
        //  1814: lload_3        
        //  1815: lconst_0       
        //  1816: lcmp           
        //  1817: ifle            1866
        //  1820: aload           11
        //  1822: ifnonnull       1866
        //  1825: goto            1832
        //  1828: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1831: athrow         
        //  1832: lload           9
        //  1834: iconst_1       
        //  1835: anewarray       Ljava/lang/Object;
        //  1838: dup_x2         
        //  1839: dup_x2         
        //  1840: pop            
        //  1841: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1844: iconst_0       
        //  1845: swap           
        //  1846: aastore        
        //  1847: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  1850: aload_0        
        //  1851: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  1854: dcmpl          
        //  1855: goto            1862
        //  1858: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1861: athrow         
        //  1862: ifle            1966
        //  1865: aload_0        
        //  1866: new             Ljava/lang/StringBuilder;
        //  1869: dup            
        //  1870: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1873: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1876: bipush          9
        //  1878: aaload         
        //  1879: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1882: dload           23
        //  1884: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1887: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1890: iconst_2       
        //  1891: aaload         
        //  1892: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1895: dload           27
        //  1897: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1900: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  1903: bipush          8
        //  1905: aaload         
        //  1906: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1909: iload           21
        //  1911: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1914: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1917: lload           7
        //  1919: iconst_2       
        //  1920: anewarray       Ljava/lang/Object;
        //  1923: dup_x2         
        //  1924: dup_x2         
        //  1925: pop            
        //  1926: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1929: iconst_1       
        //  1930: swap           
        //  1931: aastore        
        //  1932: dup_x1         
        //  1933: swap           
        //  1934: iconst_0       
        //  1935: swap           
        //  1936: aastore        
        //  1937: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  1940: aload           11
        //  1942: lload_3        
        //  1943: lconst_0       
        //  1944: lcmp           
        //  1945: iflt            1968
        //  1948: ifnull          1966
        //  1951: aload_0        
        //  1952: iconst_0       
        //  1953: anewarray       Ljava/lang/Object;
        //  1956: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  1959: goto            1966
        //  1962: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1965: athrow         
        //  1966: aload           11
        //  1968: ifnull          3072
        //  1971: iload           16
        //  1973: goto            1980
        //  1976: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1979: athrow         
        //  1980: aload           11
        //  1982: lload_3        
        //  1983: lconst_0       
        //  1984: lcmp           
        //  1985: ifle            2359
        //  1988: ifnonnull       2357
        //  1991: ifeq            2348
        //  1994: goto            2001
        //  1997: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2000: athrow         
        //  2001: aload_0        
        //  2002: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2005: iconst_0       
        //  2006: anewarray       Ljava/lang/Object;
        //  2009: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2012: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2017: checkcast       Lorg/bukkit/entity/SkeletonHorse;
        //  2020: astore          30
        //  2022: iconst_0       
        //  2023: anewarray       Ljava/lang/Object;
        //  2026: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2029: aload           11
        //  2031: ifnonnull       2090
        //  2034: ifeq            2083
        //  2037: goto            2044
        //  2040: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2043: athrow         
        //  2044: aload           30
        //  2046: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2049: invokeinterface org/bukkit/entity/SkeletonHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2054: aload           11
        //  2056: lload_3        
        //  2057: lconst_0       
        //  2058: lcmp           
        //  2059: ifle            2092
        //  2062: ifnonnull       2090
        //  2065: goto            2072
        //  2068: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2071: athrow         
        //  2072: ifeq            2083
        //  2075: goto            2082
        //  2078: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2081: athrow         
        //  2082: return         
        //  2083: iconst_0       
        //  2084: anewarray       Ljava/lang/Object;
        //  2087: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2090: aload           11
        //  2092: ifnonnull       2151
        //  2095: ifeq            2144
        //  2098: goto            2105
        //  2101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2104: athrow         
        //  2105: aload           30
        //  2107: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  2110: invokeinterface org/bukkit/entity/SkeletonHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2115: aload           11
        //  2117: lload_3        
        //  2118: lconst_0       
        //  2119: lcmp           
        //  2120: ifle            2153
        //  2123: ifnonnull       2151
        //  2126: goto            2133
        //  2129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2132: athrow         
        //  2133: ifeq            2144
        //  2136: goto            2143
        //  2139: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2142: athrow         
        //  2143: return         
        //  2144: aload           30
        //  2146: invokeinterface org/bukkit/entity/SkeletonHorse.isLeashed:()Z
        //  2151: aload           11
        //  2153: lload_3        
        //  2154: lconst_0       
        //  2155: lcmp           
        //  2156: ifle            2177
        //  2159: ifnonnull       2175
        //  2162: ifeq            2173
        //  2165: goto            2172
        //  2168: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2171: athrow         
        //  2172: return         
        //  2173: iload           29
        //  2175: aload           11
        //  2177: ifnonnull       2239
        //  2180: ifeq            2328
        //  2183: goto            2190
        //  2186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2189: athrow         
        //  2190: aload_0        
        //  2191: lload_3        
        //  2192: lconst_0       
        //  2193: lcmp           
        //  2194: iflt            2243
        //  2197: aload           11
        //  2199: ifnonnull       2243
        //  2202: goto            2209
        //  2205: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2208: athrow         
        //  2209: lload           9
        //  2211: iconst_1       
        //  2212: anewarray       Ljava/lang/Object;
        //  2215: dup_x2         
        //  2216: dup_x2         
        //  2217: pop            
        //  2218: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2221: iconst_0       
        //  2222: swap           
        //  2223: aastore        
        //  2224: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  2227: aload_0        
        //  2228: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  2231: dcmpl          
        //  2232: goto            2239
        //  2235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2238: athrow         
        //  2239: ifle            2343
        //  2242: aload_0        
        //  2243: new             Ljava/lang/StringBuilder;
        //  2246: dup            
        //  2247: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2250: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2253: bipush          7
        //  2255: aaload         
        //  2256: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2259: dload           23
        //  2261: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2264: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2267: iconst_2       
        //  2268: aaload         
        //  2269: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2272: dload           27
        //  2274: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2277: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2280: bipush          8
        //  2282: aaload         
        //  2283: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2286: iload           21
        //  2288: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2291: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2294: lload           7
        //  2296: iconst_2       
        //  2297: anewarray       Ljava/lang/Object;
        //  2300: dup_x2         
        //  2301: dup_x2         
        //  2302: pop            
        //  2303: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2306: iconst_1       
        //  2307: swap           
        //  2308: aastore        
        //  2309: dup_x1         
        //  2310: swap           
        //  2311: iconst_0       
        //  2312: swap           
        //  2313: aastore        
        //  2314: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  2317: aload           11
        //  2319: lload_3        
        //  2320: lconst_0       
        //  2321: lcmp           
        //  2322: ifle            2345
        //  2325: ifnull          2343
        //  2328: aload_0        
        //  2329: iconst_0       
        //  2330: anewarray       Ljava/lang/Object;
        //  2333: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  2336: goto            2343
        //  2339: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2342: athrow         
        //  2343: aload           11
        //  2345: ifnull          3072
        //  2348: iload           15
        //  2350: goto            2357
        //  2353: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2356: athrow         
        //  2357: aload           11
        //  2359: ifnonnull       2728
        //  2362: ifeq            2719
        //  2365: goto            2372
        //  2368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2371: athrow         
        //  2372: aload_0        
        //  2373: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2376: iconst_0       
        //  2377: anewarray       Ljava/lang/Object;
        //  2380: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2383: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2388: checkcast       Lorg/bukkit/entity/ZombieHorse;
        //  2391: astore          30
        //  2393: iconst_0       
        //  2394: anewarray       Ljava/lang/Object;
        //  2397: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2400: aload           11
        //  2402: ifnonnull       2461
        //  2405: ifeq            2454
        //  2408: goto            2415
        //  2411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2414: athrow         
        //  2415: aload           30
        //  2417: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2420: invokeinterface org/bukkit/entity/ZombieHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2425: aload           11
        //  2427: lload_3        
        //  2428: lconst_0       
        //  2429: lcmp           
        //  2430: ifle            2463
        //  2433: ifnonnull       2461
        //  2436: goto            2443
        //  2439: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2442: athrow         
        //  2443: ifeq            2454
        //  2446: goto            2453
        //  2449: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2452: athrow         
        //  2453: return         
        //  2454: iconst_0       
        //  2455: anewarray       Ljava/lang/Object;
        //  2458: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2461: aload           11
        //  2463: ifnonnull       2522
        //  2466: ifeq            2515
        //  2469: goto            2476
        //  2472: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2475: athrow         
        //  2476: aload           30
        //  2478: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  2481: invokeinterface org/bukkit/entity/ZombieHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2486: aload           11
        //  2488: lload_3        
        //  2489: lconst_0       
        //  2490: lcmp           
        //  2491: ifle            2524
        //  2494: ifnonnull       2522
        //  2497: goto            2504
        //  2500: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2503: athrow         
        //  2504: ifeq            2515
        //  2507: goto            2514
        //  2510: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2513: athrow         
        //  2514: return         
        //  2515: aload           30
        //  2517: invokeinterface org/bukkit/entity/ZombieHorse.isLeashed:()Z
        //  2522: aload           11
        //  2524: lload_3        
        //  2525: lconst_0       
        //  2526: lcmp           
        //  2527: ifle            2548
        //  2530: ifnonnull       2546
        //  2533: ifeq            2544
        //  2536: goto            2543
        //  2539: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2542: athrow         
        //  2543: return         
        //  2544: iload           29
        //  2546: aload           11
        //  2548: ifnonnull       2610
        //  2551: ifeq            2699
        //  2554: goto            2561
        //  2557: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2560: athrow         
        //  2561: aload_0        
        //  2562: lload_3        
        //  2563: lconst_0       
        //  2564: lcmp           
        //  2565: ifle            2614
        //  2568: aload           11
        //  2570: ifnonnull       2614
        //  2573: goto            2580
        //  2576: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2579: athrow         
        //  2580: lload           9
        //  2582: iconst_1       
        //  2583: anewarray       Ljava/lang/Object;
        //  2586: dup_x2         
        //  2587: dup_x2         
        //  2588: pop            
        //  2589: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2592: iconst_0       
        //  2593: swap           
        //  2594: aastore        
        //  2595: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  2598: aload_0        
        //  2599: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  2602: dcmpl          
        //  2603: goto            2610
        //  2606: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2609: athrow         
        //  2610: ifle            2714
        //  2613: aload_0        
        //  2614: new             Ljava/lang/StringBuilder;
        //  2617: dup            
        //  2618: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2621: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2624: bipush          6
        //  2626: aaload         
        //  2627: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2630: dload           23
        //  2632: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2635: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2638: iconst_2       
        //  2639: aaload         
        //  2640: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2643: dload           27
        //  2645: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2648: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2651: bipush          8
        //  2653: aaload         
        //  2654: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2657: iload           21
        //  2659: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2662: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2665: lload           7
        //  2667: iconst_2       
        //  2668: anewarray       Ljava/lang/Object;
        //  2671: dup_x2         
        //  2672: dup_x2         
        //  2673: pop            
        //  2674: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2677: iconst_1       
        //  2678: swap           
        //  2679: aastore        
        //  2680: dup_x1         
        //  2681: swap           
        //  2682: iconst_0       
        //  2683: swap           
        //  2684: aastore        
        //  2685: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  2688: aload           11
        //  2690: lload_3        
        //  2691: lconst_0       
        //  2692: lcmp           
        //  2693: ifle            2716
        //  2696: ifnull          2714
        //  2699: aload_0        
        //  2700: iconst_0       
        //  2701: anewarray       Ljava/lang/Object;
        //  2704: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  2707: goto            2714
        //  2710: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2713: athrow         
        //  2714: aload           11
        //  2716: ifnull          3072
        //  2719: iload           17
        //  2721: goto            2728
        //  2724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2727: athrow         
        //  2728: ifeq            3072
        //  2731: aload_0        
        //  2732: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2735: iconst_0       
        //  2736: anewarray       Ljava/lang/Object;
        //  2739: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2742: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2747: checkcast       Lorg/bukkit/entity/Camel;
        //  2750: astore          30
        //  2752: iconst_0       
        //  2753: anewarray       Ljava/lang/Object;
        //  2756: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2759: aload           11
        //  2761: ifnonnull       2820
        //  2764: ifeq            2813
        //  2767: goto            2774
        //  2770: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2773: athrow         
        //  2774: aload           30
        //  2776: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2779: invokeinterface org/bukkit/entity/Camel.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2784: aload           11
        //  2786: lload_3        
        //  2787: lconst_0       
        //  2788: lcmp           
        //  2789: ifle            2822
        //  2792: ifnonnull       2820
        //  2795: goto            2802
        //  2798: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2801: athrow         
        //  2802: ifeq            2813
        //  2805: goto            2812
        //  2808: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2811: athrow         
        //  2812: return         
        //  2813: iconst_0       
        //  2814: anewarray       Ljava/lang/Object;
        //  2817: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2820: aload           11
        //  2822: ifnonnull       2881
        //  2825: ifeq            2874
        //  2828: goto            2835
        //  2831: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2834: athrow         
        //  2835: aload           30
        //  2837: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  2840: invokeinterface org/bukkit/entity/Camel.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2845: aload           11
        //  2847: lload_3        
        //  2848: lconst_0       
        //  2849: lcmp           
        //  2850: ifle            2883
        //  2853: ifnonnull       2881
        //  2856: goto            2863
        //  2859: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2862: athrow         
        //  2863: ifeq            2874
        //  2866: goto            2873
        //  2869: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2872: athrow         
        //  2873: return         
        //  2874: aload           30
        //  2876: invokeinterface org/bukkit/entity/Camel.isLeashed:()Z
        //  2881: aload           11
        //  2883: lload_3        
        //  2884: lconst_0       
        //  2885: lcmp           
        //  2886: ifle            2907
        //  2889: ifnonnull       2905
        //  2892: ifeq            2903
        //  2895: goto            2902
        //  2898: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2901: athrow         
        //  2902: return         
        //  2903: iload           29
        //  2905: aload           11
        //  2907: ifnonnull       2969
        //  2910: ifeq            3057
        //  2913: goto            2920
        //  2916: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2919: athrow         
        //  2920: aload_0        
        //  2921: lload_3        
        //  2922: lconst_0       
        //  2923: lcmp           
        //  2924: iflt            2973
        //  2927: aload           11
        //  2929: ifnonnull       2973
        //  2932: goto            2939
        //  2935: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2938: athrow         
        //  2939: lload           9
        //  2941: iconst_1       
        //  2942: anewarray       Ljava/lang/Object;
        //  2945: dup_x2         
        //  2946: dup_x2         
        //  2947: pop            
        //  2948: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2951: iconst_0       
        //  2952: swap           
        //  2953: aastore        
        //  2954: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_p:([Ljava/lang/Object;)D
        //  2957: aload_0        
        //  2958: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_A:D
        //  2961: dcmpl          
        //  2962: goto            2969
        //  2965: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2968: athrow         
        //  2969: ifle            3072
        //  2972: aload_0        
        //  2973: new             Ljava/lang/StringBuilder;
        //  2976: dup            
        //  2977: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2980: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2983: iconst_3       
        //  2984: aaload         
        //  2985: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2988: dload           23
        //  2990: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2993: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  2996: iconst_2       
        //  2997: aaload         
        //  2998: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3001: dload           27
        //  3003: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3006: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.b:[Ljava/lang/String;
        //  3009: bipush          8
        //  3011: aaload         
        //  3012: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3015: iload           21
        //  3017: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3020: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3023: lload           7
        //  3025: iconst_2       
        //  3026: anewarray       Ljava/lang/Object;
        //  3029: dup_x2         
        //  3030: dup_x2         
        //  3031: pop            
        //  3032: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3035: iconst_1       
        //  3036: swap           
        //  3037: aastore        
        //  3038: dup_x1         
        //  3039: swap           
        //  3040: iconst_0       
        //  3041: swap           
        //  3042: aastore        
        //  3043: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_s:([Ljava/lang/Object;)V
        //  3046: lload_3        
        //  3047: lconst_0       
        //  3048: lcmp           
        //  3049: iflt            3065
        //  3052: aload           11
        //  3054: ifnull          3072
        //  3057: aload_0        
        //  3058: iconst_0       
        //  3059: anewarray       Ljava/lang/Object;
        //  3062: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.Vulcan_f:([Ljava/lang/Object;)V
        //  3065: goto            3072
        //  3068: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3071: athrow         
        //  3072: return         
        //    StackMapTable: 01 40 FF 00 4D 00 08 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 00 01 07 00 1A 03 49 07 00 1A 43 01 50 07 00 1A 03 00 53 01 FF 00 01 00 08 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 00 02 01 07 00 39 48 07 00 1A 03 00 52 01 FF 00 2E 00 0A 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 00 01 07 00 1A 03 55 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 00 02 01 07 00 39 48 07 00 1A 03 40 01 02 40 01 FF 00 43 00 0D 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 00 01 07 00 1A 03 55 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 00 02 01 07 00 39 48 07 00 1A 03 40 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 70 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 01 07 00 1A 03 4B 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4E 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4E 07 00 1A 03 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 4F 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 00 02 01 07 00 39 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 17 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 00 01 07 00 1A 03 FF 00 26 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 5E 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 5E 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 5E 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 5E 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 52 4A 07 00 1A 03 41 07 00 39 FA 00 02 44 07 00 1A 43 01 FF 00 01 00 17 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 00 02 01 07 00 39 4E 07 00 1A 03 FF 00 26 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 60 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 60 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 60 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 60 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 53 4A 07 00 1A 03 41 07 00 39 FA 00 02 44 07 00 1A 43 01 FF 00 01 00 17 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 00 02 01 07 00 39 4E 07 00 1A 03 FF 00 26 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 65 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 65 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 65 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 65 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 54 4A 07 00 1A 03 41 07 00 39 FA 00 02 44 07 00 1A 43 01 FF 00 01 00 17 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 00 02 01 07 00 39 4E 07 00 1A 03 FF 00 26 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 69 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 69 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 69 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 69 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 54 4A 07 00 1A 03 41 07 00 39 FA 00 02 44 07 00 1A 43 01 FF 00 01 00 17 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 00 02 01 07 00 39 48 07 00 1A 03 FF 00 26 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 67 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 67 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 67 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 67 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 54 4A 07 00 1A 03 41 07 00 39 FA 00 02 44 07 00 1A 43 01 FF 00 29 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 6E 00 01 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 6E 00 02 01 07 00 39 48 07 00 1A 03 57 07 00 1A 43 01 45 07 00 1A 03 00 46 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 6E 00 02 01 07 00 39 4E 07 00 1A 03 00 41 01 FF 00 01 00 18 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 01 01 01 01 01 01 01 01 01 01 01 03 03 03 01 07 00 6E 00 02 01 07 00 39 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 53 07 42 07 00 1A FF 00 03 00 08 07 00 02 07 00 38 07 00 22 04 04 04 04 07 00 39 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     88     91     95     Ljava/lang/RuntimeException;
        //  95     109    112    116    Ljava/lang/RuntimeException;
        //  137    145    148    152    Ljava/lang/RuntimeException;
        //  195    216    219    223    Ljava/lang/RuntimeException;
        //  213    242    245    249    Ljava/lang/RuntimeException;
        //  249    257    260    264    Ljava/lang/RuntimeException;
        //  313    334    337    341    Ljava/lang/RuntimeException;
        //  331    360    363    367    Ljava/lang/RuntimeException;
        //  367    375    378    382    Ljava/lang/RuntimeException;
        //  389    417    420    424    Ljava/lang/RuntimeException;
        //  412    425    428    432    Ljava/lang/RuntimeException;
        //  438    466    469    473    Ljava/lang/RuntimeException;
        //  461    474    477    481    Ljava/lang/RuntimeException;
        //  487    515    518    522    Ljava/lang/RuntimeException;
        //  510    523    526    530    Ljava/lang/RuntimeException;
        //  626    644    647    651    Ljava/lang/RuntimeException;
        //  639    660    663    667    Ljava/lang/RuntimeException;
        //  667    681    684    688    Ljava/lang/RuntimeException;
        //  678    694    697    701    Ljava/lang/RuntimeException;
        //  701    715    718    722    Ljava/lang/RuntimeException;
        //  724    738    741    745    Ljava/lang/RuntimeException;
        //  747    761    764    768    Ljava/lang/RuntimeException;
        //  770    784    787    791    Ljava/lang/RuntimeException;
        //  793    808    811    815    Ljava/lang/RuntimeException;
        //  804    821    824    828    Ljava/lang/RuntimeException;
        //  828    836    839    843    Ljava/lang/RuntimeException;
        //  850    866    869    873    Ljava/lang/RuntimeException;
        //  894    909    912    916    Ljava/lang/RuntimeException;
        //  906    937    940    944    Ljava/lang/RuntimeException;
        //  916    947    950    954    Ljava/lang/RuntimeException;
        //  962    970    973    977    Ljava/lang/RuntimeException;
        //  967    998    1001   1005   Ljava/lang/RuntimeException;
        //  977    1008   1011   1015   Ljava/lang/RuntimeException;
        //  1023   1037   1040   1044   Ljava/lang/RuntimeException;
        //  1047   1055   1058   1062   Ljava/lang/RuntimeException;
        //  1052   1074   1077   1081   Ljava/lang/RuntimeException;
        //  1062   1104   1107   1111   Ljava/lang/RuntimeException;
        //  1115   1206   1209   1213   Ljava/lang/RuntimeException;
        //  1213   1220   1223   1227   Ljava/lang/RuntimeException;
        //  1227   1241   1244   1248   Ljava/lang/RuntimeException;
        //  1269   1284   1287   1291   Ljava/lang/RuntimeException;
        //  1281   1312   1315   1319   Ljava/lang/RuntimeException;
        //  1291   1322   1325   1329   Ljava/lang/RuntimeException;
        //  1337   1345   1348   1352   Ljava/lang/RuntimeException;
        //  1342   1373   1376   1380   Ljava/lang/RuntimeException;
        //  1352   1383   1386   1390   Ljava/lang/RuntimeException;
        //  1398   1412   1415   1419   Ljava/lang/RuntimeException;
        //  1422   1430   1433   1437   Ljava/lang/RuntimeException;
        //  1427   1449   1452   1456   Ljava/lang/RuntimeException;
        //  1437   1479   1482   1486   Ljava/lang/RuntimeException;
        //  1490   1582   1585   1589   Ljava/lang/RuntimeException;
        //  1589   1596   1599   1603   Ljava/lang/RuntimeException;
        //  1603   1617   1620   1624   Ljava/lang/RuntimeException;
        //  1645   1660   1663   1667   Ljava/lang/RuntimeException;
        //  1657   1688   1691   1695   Ljava/lang/RuntimeException;
        //  1667   1698   1701   1705   Ljava/lang/RuntimeException;
        //  1713   1721   1724   1728   Ljava/lang/RuntimeException;
        //  1718   1749   1752   1756   Ljava/lang/RuntimeException;
        //  1728   1759   1762   1766   Ljava/lang/RuntimeException;
        //  1774   1788   1791   1795   Ljava/lang/RuntimeException;
        //  1798   1806   1809   1813   Ljava/lang/RuntimeException;
        //  1803   1825   1828   1832   Ljava/lang/RuntimeException;
        //  1813   1855   1858   1862   Ljava/lang/RuntimeException;
        //  1866   1959   1962   1966   Ljava/lang/RuntimeException;
        //  1966   1973   1976   1980   Ljava/lang/RuntimeException;
        //  1980   1994   1997   2001   Ljava/lang/RuntimeException;
        //  2022   2037   2040   2044   Ljava/lang/RuntimeException;
        //  2034   2065   2068   2072   Ljava/lang/RuntimeException;
        //  2044   2075   2078   2082   Ljava/lang/RuntimeException;
        //  2090   2098   2101   2105   Ljava/lang/RuntimeException;
        //  2095   2126   2129   2133   Ljava/lang/RuntimeException;
        //  2105   2136   2139   2143   Ljava/lang/RuntimeException;
        //  2151   2165   2168   2172   Ljava/lang/RuntimeException;
        //  2175   2183   2186   2190   Ljava/lang/RuntimeException;
        //  2180   2202   2205   2209   Ljava/lang/RuntimeException;
        //  2190   2232   2235   2239   Ljava/lang/RuntimeException;
        //  2243   2336   2339   2343   Ljava/lang/RuntimeException;
        //  2343   2350   2353   2357   Ljava/lang/RuntimeException;
        //  2357   2365   2368   2372   Ljava/lang/RuntimeException;
        //  2393   2408   2411   2415   Ljava/lang/RuntimeException;
        //  2405   2436   2439   2443   Ljava/lang/RuntimeException;
        //  2415   2446   2449   2453   Ljava/lang/RuntimeException;
        //  2461   2469   2472   2476   Ljava/lang/RuntimeException;
        //  2466   2497   2500   2504   Ljava/lang/RuntimeException;
        //  2476   2507   2510   2514   Ljava/lang/RuntimeException;
        //  2522   2536   2539   2543   Ljava/lang/RuntimeException;
        //  2546   2554   2557   2561   Ljava/lang/RuntimeException;
        //  2551   2573   2576   2580   Ljava/lang/RuntimeException;
        //  2561   2603   2606   2610   Ljava/lang/RuntimeException;
        //  2614   2707   2710   2714   Ljava/lang/RuntimeException;
        //  2714   2721   2724   2728   Ljava/lang/RuntimeException;
        //  2752   2767   2770   2774   Ljava/lang/RuntimeException;
        //  2764   2795   2798   2802   Ljava/lang/RuntimeException;
        //  2774   2805   2808   2812   Ljava/lang/RuntimeException;
        //  2820   2828   2831   2835   Ljava/lang/RuntimeException;
        //  2825   2856   2859   2863   Ljava/lang/RuntimeException;
        //  2835   2866   2869   2873   Ljava/lang/RuntimeException;
        //  2881   2895   2898   2902   Ljava/lang/RuntimeException;
        //  2905   2913   2916   2920   Ljava/lang/RuntimeException;
        //  2910   2932   2935   2939   Ljava/lang/RuntimeException;
        //  2920   2962   2965   2969   Ljava/lang/RuntimeException;
        //  2973   3065   3068   3072   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0916:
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
    
    public static void Vulcan_D(final int[] vulcan_Q) {
        EntityFlightB.Vulcan_Q = vulcan_Q;
    }
    
    public static int[] Vulcan_g() {
        return EntityFlightB.Vulcan_Q;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[10];
        final int[] array = null;
        int n = 0;
        String s;
        int n2 = (s = "\u0019<ZS-HJ\rb\u0018ZW\u001b\u001b\u0013\\$GQ\u001f\u0006\u000e\u0019)PS#W\u0012K)GY)UJ\u000fb\u000bR]#W*\u0019,V\\2Z.\u0004\u000fb\u0000\\B5^*\u0019,V\\2Z.\u0004\u000e\u0019)PS#W\u0012K)GY)UJ\u0016b\u0012\\]$R\u0012\u0019\u0000\\B5^*\u0019,V\\2Z.\u0004\u0018b\u001bXU*^\u0003V&\u0013x)I\u0004\\\u0015\u0013T#W\u0003X\u0011\u000e").length();
        int n3 = 7;
        int n4 = -1;
        Vulcan_D(array);
    Label_0027:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 118));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0255: {
                            if (length > 1) {
                                break Label_0255;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 79;
                                    case 1 -> 62;
                                    case 2 -> 69;
                                    case 3 -> 70;
                                    case 4 -> 48;
                                    case 5 -> 77;
                                    default -> 1;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0027;
                            }
                            n2 = (s = "Wr\u0014\u001dc\u0006\u0004\r,V\u0014\u0019UU]\u0012j\t\u001fQH").length();
                            n3 = 7;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0027;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 56)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
