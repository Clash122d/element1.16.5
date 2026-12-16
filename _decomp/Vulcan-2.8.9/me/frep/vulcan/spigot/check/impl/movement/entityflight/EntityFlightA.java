// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.entityflight;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Entity Flight", type = 'A', complexType = "Ascension", description = "Ascending while riding an entity.")
public class EntityFlightA extends AbstractCheck
{
    private static final String[] b;
    
    public EntityFlightA(final Vulcan_eR vulcan_eR) {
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
        //    71: ifeq            3282
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Object;
        //    85: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload           11
        //    97: lload_3        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: iflt            139
        //   103: ifnonnull       137
        //   106: ifeq            117
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: return         
        //   117: aload_0        
        //   118: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   148: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: return         
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   164: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   169: instanceof      Lorg/bukkit/entity/Horse;
        //   172: istore          12
        //   174: aload_0        
        //   175: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   207: ifle            251
        //   210: ifnonnull       249
        //   213: ifeq            268
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload_0        
        //   224: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   234: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   239: instanceof      Lorg/bukkit/entity/Donkey;
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: aload           11
        //   251: ifnonnull       265
        //   254: ifeq            268
        //   257: goto            264
        //   260: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   263: athrow         
        //   264: iconst_1       
        //   265: goto            269
        //   268: iconst_0       
        //   269: istore          14
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   275: iconst_0       
        //   276: anewarray       Ljava/lang/Object;
        //   279: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   282: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   287: instanceof      Lorg/bukkit/entity/ZombieHorse;
        //   290: istore          15
        //   292: aload_0        
        //   293: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: aload_0        
        //   342: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   345: iconst_0       
        //   346: anewarray       Ljava/lang/Object;
        //   349: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   352: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   357: instanceof      Lorg/bukkit/entity/Camel;
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: aload           11
        //   369: ifnonnull       383
        //   372: ifeq            386
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: iconst_1       
        //   383: goto            387
        //   386: iconst_0       
        //   387: istore          17
        //   389: aload_0        
        //   390: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   420: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   423: athrow         
        //   424: iconst_1       
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: goto            436
        //   435: iconst_0       
        //   436: istore          18
        //   438: aload_0        
        //   439: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: iconst_1       
        //   474: goto            481
        //   477: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   480: athrow         
        //   481: goto            485
        //   484: iconst_0       
        //   485: istore          19
        //   487: aload_0        
        //   488: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   518: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: iconst_1       
        //   523: goto            530
        //   526: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   529: athrow         
        //   530: goto            534
        //   533: iconst_0       
        //   534: istore          20
        //   536: aload_0        
        //   537: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   540: iconst_0       
        //   541: anewarray       Ljava/lang/Object;
        //   544: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   547: iconst_0       
        //   548: anewarray       Ljava/lang/Object;
        //   551: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   554: istore          21
        //   556: aload_0        
        //   557: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   560: iconst_0       
        //   561: anewarray       Ljava/lang/Object;
        //   564: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   567: iconst_0       
        //   568: anewarray       Ljava/lang/Object;
        //   571: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)I
        //   574: istore          22
        //   576: aload_0        
        //   577: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   580: iconst_0       
        //   581: anewarray       Ljava/lang/Object;
        //   584: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   587: iconst_0       
        //   588: anewarray       Ljava/lang/Object;
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_M:([Ljava/lang/Object;)D
        //   594: dstore          23
        //   596: iload           22
        //   598: aload           11
        //   600: lload_3        
        //   601: lconst_0       
        //   602: lcmp           
        //   603: iflt            634
        //   606: ifnonnull       632
        //   609: bipush          30
        //   611: if_icmple       751
        //   614: goto            621
        //   617: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   620: athrow         
        //   621: dload           23
        //   623: dconst_0       
        //   624: dcmpl          
        //   625: goto            632
        //   628: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   631: athrow         
        //   632: aload           11
        //   634: lload_3        
        //   635: lconst_0       
        //   636: lcmp           
        //   637: ifle            657
        //   640: ifnonnull       655
        //   643: ifle            751
        //   646: goto            653
        //   649: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   652: athrow         
        //   653: iload           18
        //   655: aload           11
        //   657: lload_3        
        //   658: lconst_0       
        //   659: lcmp           
        //   660: iflt            680
        //   663: ifnonnull       678
        //   666: ifne            751
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   675: athrow         
        //   676: iload           19
        //   678: aload           11
        //   680: lload_3        
        //   681: lconst_0       
        //   682: lcmp           
        //   683: ifle            703
        //   686: ifnonnull       701
        //   689: ifne            751
        //   692: goto            699
        //   695: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   698: athrow         
        //   699: iload           20
        //   701: aload           11
        //   703: lload_3        
        //   704: lconst_0       
        //   705: lcmp           
        //   706: iflt            726
        //   709: ifnonnull       724
        //   712: ifne            751
        //   715: goto            722
        //   718: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   721: athrow         
        //   722: iload           21
        //   724: aload           11
        //   726: ifnonnull       748
        //   729: iconst_5       
        //   730: if_icmple       751
        //   733: goto            740
        //   736: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   739: athrow         
        //   740: iconst_1       
        //   741: goto            748
        //   744: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   747: athrow         
        //   748: goto            752
        //   751: iconst_0       
        //   752: istore          25
        //   754: iload           12
        //   756: aload           11
        //   758: lload_3        
        //   759: lconst_0       
        //   760: lcmp           
        //   761: iflt            1186
        //   764: ifnonnull       1184
        //   767: ifeq            1175
        //   770: goto            777
        //   773: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   776: athrow         
        //   777: aload_0        
        //   778: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   781: iconst_0       
        //   782: anewarray       Ljava/lang/Object;
        //   785: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   788: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   793: checkcast       Lorg/bukkit/entity/Horse;
        //   796: astore          26
        //   798: aload           26
        //   800: invokeinterface org/bukkit/entity/Horse.isLeashed:()Z
        //   805: aload           11
        //   807: lload_3        
        //   808: lconst_0       
        //   809: lcmp           
        //   810: ifle            836
        //   813: ifnonnull       834
        //   816: ifeq            827
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: return         
        //   827: iconst_0       
        //   828: anewarray       Ljava/lang/Object;
        //   831: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   834: aload           11
        //   836: ifnonnull       895
        //   839: ifeq            888
        //   842: goto            849
        //   845: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   848: athrow         
        //   849: aload           26
        //   851: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //   854: invokeinterface org/bukkit/entity/Horse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   859: aload           11
        //   861: lload_3        
        //   862: lconst_0       
        //   863: lcmp           
        //   864: ifle            897
        //   867: ifnonnull       895
        //   870: goto            877
        //   873: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   876: athrow         
        //   877: ifeq            888
        //   880: goto            887
        //   883: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   886: athrow         
        //   887: return         
        //   888: iconst_0       
        //   889: anewarray       Ljava/lang/Object;
        //   892: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   895: aload           11
        //   897: ifnonnull       951
        //   900: ifeq            949
        //   903: goto            910
        //   906: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: aload           26
        //   912: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //   915: invokeinterface org/bukkit/entity/Horse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   920: aload           11
        //   922: lload_3        
        //   923: lconst_0       
        //   924: lcmp           
        //   925: ifle            953
        //   928: ifnonnull       951
        //   931: goto            938
        //   934: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   937: athrow         
        //   938: ifeq            949
        //   941: goto            948
        //   944: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   947: athrow         
        //   948: return         
        //   949: iload           25
        //   951: aload           11
        //   953: lload_3        
        //   954: lconst_0       
        //   955: lcmp           
        //   956: iflt            1011
        //   959: ifnonnull       1003
        //   962: ifeq            1155
        //   965: goto            972
        //   968: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   971: athrow         
        //   972: aload_0        
        //   973: lload           9
        //   975: iconst_1       
        //   976: anewarray       Ljava/lang/Object;
        //   979: dup_x2         
        //   980: dup_x2         
        //   981: pop            
        //   982: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   985: iconst_0       
        //   986: swap           
        //   987: aastore        
        //   988: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //   991: aload_0        
        //   992: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //   995: dcmpl          
        //   996: goto            1003
        //   999: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1002: athrow         
        //  1003: lload_3        
        //  1004: lconst_0       
        //  1005: lcmp           
        //  1006: iflt            1113
        //  1009: aload           11
        //  1011: ifnonnull       1113
        //  1014: ifle            1170
        //  1017: goto            1024
        //  1020: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1023: athrow         
        //  1024: aload_0        
        //  1025: new             Ljava/lang/StringBuilder;
        //  1028: dup            
        //  1029: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1032: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1035: iconst_0       
        //  1036: aaload         
        //  1037: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1040: dload           23
        //  1042: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1045: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1048: bipush          7
        //  1050: aaload         
        //  1051: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1054: iload           22
        //  1056: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1059: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1062: lload           7
        //  1064: iconst_2       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x2         
        //  1069: dup_x2         
        //  1070: pop            
        //  1071: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1074: iconst_1       
        //  1075: swap           
        //  1076: aastore        
        //  1077: dup_x1         
        //  1078: swap           
        //  1079: iconst_0       
        //  1080: swap           
        //  1081: aastore        
        //  1082: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  1085: aload           11
        //  1087: lload_3        
        //  1088: lconst_0       
        //  1089: lcmp           
        //  1090: iflt            1146
        //  1093: ifnonnull       1144
        //  1096: goto            1103
        //  1099: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1102: athrow         
        //  1103: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  1106: goto            1113
        //  1109: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1112: athrow         
        //  1113: ifeq            1170
        //  1116: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1119: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1122: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1125: aload_0        
        //  1126: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  1131: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1136: pop            
        //  1137: goto            1144
        //  1140: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1143: athrow         
        //  1144: aload           11
        //  1146: lload_3        
        //  1147: lconst_0       
        //  1148: lcmp           
        //  1149: iflt            1172
        //  1152: ifnull          1170
        //  1155: aload_0        
        //  1156: iconst_0       
        //  1157: anewarray       Ljava/lang/Object;
        //  1160: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  1163: goto            1170
        //  1166: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1169: athrow         
        //  1170: aload           11
        //  1172: ifnull          3282
        //  1175: iload           13
        //  1177: goto            1184
        //  1180: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1183: athrow         
        //  1184: aload           11
        //  1186: lload_3        
        //  1187: lconst_0       
        //  1188: lcmp           
        //  1189: ifle            1613
        //  1192: ifnonnull       1611
        //  1195: ifeq            1602
        //  1198: goto            1205
        //  1201: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1204: athrow         
        //  1205: aload_0        
        //  1206: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1209: iconst_0       
        //  1210: anewarray       Ljava/lang/Object;
        //  1213: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1216: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1221: checkcast       Lorg/bukkit/entity/Pig;
        //  1224: astore          26
        //  1226: aload           26
        //  1228: invokeinterface org/bukkit/entity/Pig.isLeashed:()Z
        //  1233: aload           11
        //  1235: lload_3        
        //  1236: lconst_0       
        //  1237: lcmp           
        //  1238: ifle            1264
        //  1241: ifnonnull       1262
        //  1244: ifeq            1255
        //  1247: goto            1254
        //  1250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1253: athrow         
        //  1254: return         
        //  1255: iconst_0       
        //  1256: anewarray       Ljava/lang/Object;
        //  1259: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1262: aload           11
        //  1264: ifnonnull       1323
        //  1267: ifeq            1316
        //  1270: goto            1277
        //  1273: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1276: athrow         
        //  1277: aload           26
        //  1279: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  1282: invokeinterface org/bukkit/entity/Pig.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1287: aload           11
        //  1289: lload_3        
        //  1290: lconst_0       
        //  1291: lcmp           
        //  1292: iflt            1325
        //  1295: ifnonnull       1323
        //  1298: goto            1305
        //  1301: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1304: athrow         
        //  1305: ifeq            1316
        //  1308: goto            1315
        //  1311: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1314: athrow         
        //  1315: return         
        //  1316: iconst_0       
        //  1317: anewarray       Ljava/lang/Object;
        //  1320: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1323: aload           11
        //  1325: ifnonnull       1379
        //  1328: ifeq            1377
        //  1331: goto            1338
        //  1334: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1337: athrow         
        //  1338: aload           26
        //  1340: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  1343: invokeinterface org/bukkit/entity/Pig.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1348: aload           11
        //  1350: lload_3        
        //  1351: lconst_0       
        //  1352: lcmp           
        //  1353: iflt            1381
        //  1356: ifnonnull       1379
        //  1359: goto            1366
        //  1362: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1365: athrow         
        //  1366: ifeq            1377
        //  1369: goto            1376
        //  1372: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1375: athrow         
        //  1376: return         
        //  1377: iload           25
        //  1379: aload           11
        //  1381: lload_3        
        //  1382: lconst_0       
        //  1383: lcmp           
        //  1384: ifle            1439
        //  1387: ifnonnull       1431
        //  1390: ifeq            1582
        //  1393: goto            1400
        //  1396: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1399: athrow         
        //  1400: aload_0        
        //  1401: lload           9
        //  1403: iconst_1       
        //  1404: anewarray       Ljava/lang/Object;
        //  1407: dup_x2         
        //  1408: dup_x2         
        //  1409: pop            
        //  1410: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1413: iconst_0       
        //  1414: swap           
        //  1415: aastore        
        //  1416: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  1419: aload_0        
        //  1420: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //  1423: dcmpl          
        //  1424: goto            1431
        //  1427: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1430: athrow         
        //  1431: lload_3        
        //  1432: lconst_0       
        //  1433: lcmp           
        //  1434: ifle            1540
        //  1437: aload           11
        //  1439: ifnonnull       1540
        //  1442: ifle            1597
        //  1445: goto            1452
        //  1448: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1451: athrow         
        //  1452: aload_0        
        //  1453: new             Ljava/lang/StringBuilder;
        //  1456: dup            
        //  1457: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1460: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1463: iconst_1       
        //  1464: aaload         
        //  1465: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1468: dload           23
        //  1470: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1473: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1476: iconst_2       
        //  1477: aaload         
        //  1478: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1481: iload           22
        //  1483: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1486: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1489: lload           7
        //  1491: iconst_2       
        //  1492: anewarray       Ljava/lang/Object;
        //  1495: dup_x2         
        //  1496: dup_x2         
        //  1497: pop            
        //  1498: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1501: iconst_1       
        //  1502: swap           
        //  1503: aastore        
        //  1504: dup_x1         
        //  1505: swap           
        //  1506: iconst_0       
        //  1507: swap           
        //  1508: aastore        
        //  1509: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  1512: aload           11
        //  1514: lload_3        
        //  1515: lconst_0       
        //  1516: lcmp           
        //  1517: iflt            1573
        //  1520: ifnonnull       1571
        //  1523: goto            1530
        //  1526: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1529: athrow         
        //  1530: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  1533: goto            1540
        //  1536: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1539: athrow         
        //  1540: ifeq            1597
        //  1543: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1546: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1549: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1552: aload_0        
        //  1553: invokedynamic   BootstrapMethod #1, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  1558: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1563: pop            
        //  1564: goto            1571
        //  1567: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1570: athrow         
        //  1571: aload           11
        //  1573: lload_3        
        //  1574: lconst_0       
        //  1575: lcmp           
        //  1576: ifle            1599
        //  1579: ifnull          1597
        //  1582: aload_0        
        //  1583: iconst_0       
        //  1584: anewarray       Ljava/lang/Object;
        //  1587: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  1590: goto            1597
        //  1593: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1596: athrow         
        //  1597: aload           11
        //  1599: ifnull          3282
        //  1602: iload           14
        //  1604: goto            1611
        //  1607: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1610: athrow         
        //  1611: aload           11
        //  1613: lload_3        
        //  1614: lconst_0       
        //  1615: lcmp           
        //  1616: ifle            2040
        //  1619: ifnonnull       2038
        //  1622: ifeq            2029
        //  1625: goto            1632
        //  1628: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1631: athrow         
        //  1632: aload_0        
        //  1633: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1636: iconst_0       
        //  1637: anewarray       Ljava/lang/Object;
        //  1640: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1643: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1648: checkcast       Lorg/bukkit/entity/Donkey;
        //  1651: astore          26
        //  1653: aload           26
        //  1655: invokeinterface org/bukkit/entity/Donkey.isLeashed:()Z
        //  1660: aload           11
        //  1662: lload_3        
        //  1663: lconst_0       
        //  1664: lcmp           
        //  1665: ifle            1691
        //  1668: ifnonnull       1689
        //  1671: ifeq            1682
        //  1674: goto            1681
        //  1677: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1680: athrow         
        //  1681: return         
        //  1682: iconst_0       
        //  1683: anewarray       Ljava/lang/Object;
        //  1686: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1689: aload           11
        //  1691: ifnonnull       1750
        //  1694: ifeq            1743
        //  1697: goto            1704
        //  1700: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1703: athrow         
        //  1704: aload           26
        //  1706: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  1709: invokeinterface org/bukkit/entity/Donkey.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1714: aload           11
        //  1716: lload_3        
        //  1717: lconst_0       
        //  1718: lcmp           
        //  1719: ifle            1752
        //  1722: ifnonnull       1750
        //  1725: goto            1732
        //  1728: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1731: athrow         
        //  1732: ifeq            1743
        //  1735: goto            1742
        //  1738: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1741: athrow         
        //  1742: return         
        //  1743: iconst_0       
        //  1744: anewarray       Ljava/lang/Object;
        //  1747: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  1750: aload           11
        //  1752: ifnonnull       1806
        //  1755: ifeq            1804
        //  1758: goto            1765
        //  1761: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1764: athrow         
        //  1765: aload           26
        //  1767: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  1770: invokeinterface org/bukkit/entity/Donkey.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1775: aload           11
        //  1777: lload_3        
        //  1778: lconst_0       
        //  1779: lcmp           
        //  1780: iflt            1808
        //  1783: ifnonnull       1806
        //  1786: goto            1793
        //  1789: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1792: athrow         
        //  1793: ifeq            1804
        //  1796: goto            1803
        //  1799: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1802: athrow         
        //  1803: return         
        //  1804: iload           25
        //  1806: aload           11
        //  1808: lload_3        
        //  1809: lconst_0       
        //  1810: lcmp           
        //  1811: iflt            1866
        //  1814: ifnonnull       1858
        //  1817: ifeq            2009
        //  1820: goto            1827
        //  1823: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1826: athrow         
        //  1827: aload_0        
        //  1828: lload           9
        //  1830: iconst_1       
        //  1831: anewarray       Ljava/lang/Object;
        //  1834: dup_x2         
        //  1835: dup_x2         
        //  1836: pop            
        //  1837: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1840: iconst_0       
        //  1841: swap           
        //  1842: aastore        
        //  1843: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  1846: aload_0        
        //  1847: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //  1850: dcmpl          
        //  1851: goto            1858
        //  1854: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1857: athrow         
        //  1858: lload_3        
        //  1859: lconst_0       
        //  1860: lcmp           
        //  1861: ifle            1967
        //  1864: aload           11
        //  1866: ifnonnull       1967
        //  1869: ifle            2024
        //  1872: goto            1879
        //  1875: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1878: athrow         
        //  1879: aload_0        
        //  1880: new             Ljava/lang/StringBuilder;
        //  1883: dup            
        //  1884: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1887: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1890: iconst_4       
        //  1891: aaload         
        //  1892: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1895: dload           23
        //  1897: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1900: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  1903: iconst_2       
        //  1904: aaload         
        //  1905: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1908: iload           22
        //  1910: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1913: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1916: lload           7
        //  1918: iconst_2       
        //  1919: anewarray       Ljava/lang/Object;
        //  1922: dup_x2         
        //  1923: dup_x2         
        //  1924: pop            
        //  1925: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1928: iconst_1       
        //  1929: swap           
        //  1930: aastore        
        //  1931: dup_x1         
        //  1932: swap           
        //  1933: iconst_0       
        //  1934: swap           
        //  1935: aastore        
        //  1936: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  1939: aload           11
        //  1941: lload_3        
        //  1942: lconst_0       
        //  1943: lcmp           
        //  1944: iflt            2000
        //  1947: ifnonnull       1998
        //  1950: goto            1957
        //  1953: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1956: athrow         
        //  1957: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  1960: goto            1967
        //  1963: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1966: athrow         
        //  1967: ifeq            2024
        //  1970: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1973: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1976: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1979: aload_0        
        //  1980: invokedynamic   BootstrapMethod #2, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  1985: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1990: pop            
        //  1991: goto            1998
        //  1994: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1997: athrow         
        //  1998: aload           11
        //  2000: lload_3        
        //  2001: lconst_0       
        //  2002: lcmp           
        //  2003: iflt            2026
        //  2006: ifnull          2024
        //  2009: aload_0        
        //  2010: iconst_0       
        //  2011: anewarray       Ljava/lang/Object;
        //  2014: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  2017: goto            2024
        //  2020: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2023: athrow         
        //  2024: aload           11
        //  2026: ifnull          3282
        //  2029: iload           15
        //  2031: goto            2038
        //  2034: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2037: athrow         
        //  2038: aload           11
        //  2040: lload_3        
        //  2041: lconst_0       
        //  2042: lcmp           
        //  2043: ifle            2467
        //  2046: ifnonnull       2465
        //  2049: ifeq            2456
        //  2052: goto            2059
        //  2055: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2058: athrow         
        //  2059: aload_0        
        //  2060: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2063: iconst_0       
        //  2064: anewarray       Ljava/lang/Object;
        //  2067: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2070: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2075: checkcast       Lorg/bukkit/entity/ZombieHorse;
        //  2078: astore          26
        //  2080: aload           26
        //  2082: invokeinterface org/bukkit/entity/ZombieHorse.isLeashed:()Z
        //  2087: aload           11
        //  2089: lload_3        
        //  2090: lconst_0       
        //  2091: lcmp           
        //  2092: ifle            2118
        //  2095: ifnonnull       2116
        //  2098: ifeq            2109
        //  2101: goto            2108
        //  2104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2107: athrow         
        //  2108: return         
        //  2109: iconst_0       
        //  2110: anewarray       Ljava/lang/Object;
        //  2113: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2116: aload           11
        //  2118: ifnonnull       2177
        //  2121: ifeq            2170
        //  2124: goto            2131
        //  2127: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2130: athrow         
        //  2131: aload           26
        //  2133: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2136: invokeinterface org/bukkit/entity/ZombieHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2141: aload           11
        //  2143: lload_3        
        //  2144: lconst_0       
        //  2145: lcmp           
        //  2146: ifle            2179
        //  2149: ifnonnull       2177
        //  2152: goto            2159
        //  2155: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2158: athrow         
        //  2159: ifeq            2170
        //  2162: goto            2169
        //  2165: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2168: athrow         
        //  2169: return         
        //  2170: iconst_0       
        //  2171: anewarray       Ljava/lang/Object;
        //  2174: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2177: aload           11
        //  2179: ifnonnull       2233
        //  2182: ifeq            2231
        //  2185: goto            2192
        //  2188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2191: athrow         
        //  2192: aload           26
        //  2194: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  2197: invokeinterface org/bukkit/entity/ZombieHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2202: aload           11
        //  2204: lload_3        
        //  2205: lconst_0       
        //  2206: lcmp           
        //  2207: iflt            2235
        //  2210: ifnonnull       2233
        //  2213: goto            2220
        //  2216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2219: athrow         
        //  2220: ifeq            2231
        //  2223: goto            2230
        //  2226: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2229: athrow         
        //  2230: return         
        //  2231: iload           25
        //  2233: aload           11
        //  2235: lload_3        
        //  2236: lconst_0       
        //  2237: lcmp           
        //  2238: ifle            2293
        //  2241: ifnonnull       2285
        //  2244: ifeq            2436
        //  2247: goto            2254
        //  2250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2253: athrow         
        //  2254: aload_0        
        //  2255: lload           9
        //  2257: iconst_1       
        //  2258: anewarray       Ljava/lang/Object;
        //  2261: dup_x2         
        //  2262: dup_x2         
        //  2263: pop            
        //  2264: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2267: iconst_0       
        //  2268: swap           
        //  2269: aastore        
        //  2270: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  2273: aload_0        
        //  2274: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //  2277: dcmpl          
        //  2278: goto            2285
        //  2281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2284: athrow         
        //  2285: lload_3        
        //  2286: lconst_0       
        //  2287: lcmp           
        //  2288: ifle            2394
        //  2291: aload           11
        //  2293: ifnonnull       2394
        //  2296: ifle            2451
        //  2299: goto            2306
        //  2302: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2305: athrow         
        //  2306: aload_0        
        //  2307: new             Ljava/lang/StringBuilder;
        //  2310: dup            
        //  2311: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2314: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  2317: iconst_3       
        //  2318: aaload         
        //  2319: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2322: dload           23
        //  2324: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2327: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  2330: iconst_2       
        //  2331: aaload         
        //  2332: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2335: iload           22
        //  2337: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2340: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2343: lload           7
        //  2345: iconst_2       
        //  2346: anewarray       Ljava/lang/Object;
        //  2349: dup_x2         
        //  2350: dup_x2         
        //  2351: pop            
        //  2352: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2355: iconst_1       
        //  2356: swap           
        //  2357: aastore        
        //  2358: dup_x1         
        //  2359: swap           
        //  2360: iconst_0       
        //  2361: swap           
        //  2362: aastore        
        //  2363: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  2366: aload           11
        //  2368: lload_3        
        //  2369: lconst_0       
        //  2370: lcmp           
        //  2371: ifle            2427
        //  2374: ifnonnull       2425
        //  2377: goto            2384
        //  2380: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2383: athrow         
        //  2384: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  2387: goto            2394
        //  2390: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2393: athrow         
        //  2394: ifeq            2451
        //  2397: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  2400: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  2403: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  2406: aload_0        
        //  2407: invokedynamic   BootstrapMethod #3, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  2412: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  2417: pop            
        //  2418: goto            2425
        //  2421: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2424: athrow         
        //  2425: aload           11
        //  2427: lload_3        
        //  2428: lconst_0       
        //  2429: lcmp           
        //  2430: ifle            2453
        //  2433: ifnull          2451
        //  2436: aload_0        
        //  2437: iconst_0       
        //  2438: anewarray       Ljava/lang/Object;
        //  2441: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  2444: goto            2451
        //  2447: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2450: athrow         
        //  2451: aload           11
        //  2453: ifnull          3282
        //  2456: iload           16
        //  2458: goto            2465
        //  2461: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2464: athrow         
        //  2465: aload           11
        //  2467: ifnonnull       2886
        //  2470: ifeq            2877
        //  2473: goto            2480
        //  2476: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2479: athrow         
        //  2480: aload_0        
        //  2481: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2484: iconst_0       
        //  2485: anewarray       Ljava/lang/Object;
        //  2488: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2491: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2496: checkcast       Lorg/bukkit/entity/SkeletonHorse;
        //  2499: astore          26
        //  2501: aload           26
        //  2503: invokeinterface org/bukkit/entity/SkeletonHorse.isLeashed:()Z
        //  2508: aload           11
        //  2510: lload_3        
        //  2511: lconst_0       
        //  2512: lcmp           
        //  2513: ifle            2539
        //  2516: ifnonnull       2537
        //  2519: ifeq            2530
        //  2522: goto            2529
        //  2525: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2528: athrow         
        //  2529: return         
        //  2530: iconst_0       
        //  2531: anewarray       Ljava/lang/Object;
        //  2534: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2537: aload           11
        //  2539: ifnonnull       2598
        //  2542: ifeq            2591
        //  2545: goto            2552
        //  2548: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2551: athrow         
        //  2552: aload           26
        //  2554: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2557: invokeinterface org/bukkit/entity/SkeletonHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2562: aload           11
        //  2564: lload_3        
        //  2565: lconst_0       
        //  2566: lcmp           
        //  2567: ifle            2600
        //  2570: ifnonnull       2598
        //  2573: goto            2580
        //  2576: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2579: athrow         
        //  2580: ifeq            2591
        //  2583: goto            2590
        //  2586: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2589: athrow         
        //  2590: return         
        //  2591: iconst_0       
        //  2592: anewarray       Ljava/lang/Object;
        //  2595: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2598: aload           11
        //  2600: ifnonnull       2654
        //  2603: ifeq            2652
        //  2606: goto            2613
        //  2609: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2612: athrow         
        //  2613: aload           26
        //  2615: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  2618: invokeinterface org/bukkit/entity/SkeletonHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2623: aload           11
        //  2625: lload_3        
        //  2626: lconst_0       
        //  2627: lcmp           
        //  2628: ifle            2656
        //  2631: ifnonnull       2654
        //  2634: goto            2641
        //  2637: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2640: athrow         
        //  2641: ifeq            2652
        //  2644: goto            2651
        //  2647: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2650: athrow         
        //  2651: return         
        //  2652: iload           25
        //  2654: aload           11
        //  2656: lload_3        
        //  2657: lconst_0       
        //  2658: lcmp           
        //  2659: iflt            2714
        //  2662: ifnonnull       2706
        //  2665: ifeq            2857
        //  2668: goto            2675
        //  2671: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2674: athrow         
        //  2675: aload_0        
        //  2676: lload           9
        //  2678: iconst_1       
        //  2679: anewarray       Ljava/lang/Object;
        //  2682: dup_x2         
        //  2683: dup_x2         
        //  2684: pop            
        //  2685: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2688: iconst_0       
        //  2689: swap           
        //  2690: aastore        
        //  2691: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  2694: aload_0        
        //  2695: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //  2698: dcmpl          
        //  2699: goto            2706
        //  2702: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2705: athrow         
        //  2706: lload_3        
        //  2707: lconst_0       
        //  2708: lcmp           
        //  2709: iflt            2815
        //  2712: aload           11
        //  2714: ifnonnull       2815
        //  2717: ifle            2872
        //  2720: goto            2727
        //  2723: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2726: athrow         
        //  2727: aload_0        
        //  2728: new             Ljava/lang/StringBuilder;
        //  2731: dup            
        //  2732: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2735: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  2738: iconst_5       
        //  2739: aaload         
        //  2740: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2743: dload           23
        //  2745: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2748: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  2751: iconst_2       
        //  2752: aaload         
        //  2753: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2756: iload           22
        //  2758: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2761: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2764: lload           7
        //  2766: iconst_2       
        //  2767: anewarray       Ljava/lang/Object;
        //  2770: dup_x2         
        //  2771: dup_x2         
        //  2772: pop            
        //  2773: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2776: iconst_1       
        //  2777: swap           
        //  2778: aastore        
        //  2779: dup_x1         
        //  2780: swap           
        //  2781: iconst_0       
        //  2782: swap           
        //  2783: aastore        
        //  2784: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  2787: aload           11
        //  2789: lload_3        
        //  2790: lconst_0       
        //  2791: lcmp           
        //  2792: iflt            2848
        //  2795: ifnonnull       2846
        //  2798: goto            2805
        //  2801: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2804: athrow         
        //  2805: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  2808: goto            2815
        //  2811: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2814: athrow         
        //  2815: ifeq            2872
        //  2818: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  2821: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  2824: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  2827: aload_0        
        //  2828: invokedynamic   BootstrapMethod #4, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  2833: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  2838: pop            
        //  2839: goto            2846
        //  2842: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2845: athrow         
        //  2846: aload           11
        //  2848: lload_3        
        //  2849: lconst_0       
        //  2850: lcmp           
        //  2851: iflt            2874
        //  2854: ifnull          2872
        //  2857: aload_0        
        //  2858: iconst_0       
        //  2859: anewarray       Ljava/lang/Object;
        //  2862: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  2865: goto            2872
        //  2868: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2871: athrow         
        //  2872: aload           11
        //  2874: ifnull          3282
        //  2877: iload           17
        //  2879: goto            2886
        //  2882: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2885: athrow         
        //  2886: ifeq            3282
        //  2889: aload_0        
        //  2890: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2893: iconst_0       
        //  2894: anewarray       Ljava/lang/Object;
        //  2897: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2900: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2905: checkcast       Lorg/bukkit/entity/Camel;
        //  2908: astore          26
        //  2910: aload           26
        //  2912: invokeinterface org/bukkit/entity/Camel.isLeashed:()Z
        //  2917: aload           11
        //  2919: lload_3        
        //  2920: lconst_0       
        //  2921: lcmp           
        //  2922: ifle            2948
        //  2925: ifnonnull       2946
        //  2928: ifeq            2939
        //  2931: goto            2938
        //  2934: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2937: athrow         
        //  2938: return         
        //  2939: iconst_0       
        //  2940: anewarray       Ljava/lang/Object;
        //  2943: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2946: aload           11
        //  2948: ifnonnull       3007
        //  2951: ifeq            3000
        //  2954: goto            2961
        //  2957: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2960: athrow         
        //  2961: aload           26
        //  2963: getstatic       org/bukkit/potion/PotionEffectType.LEVITATION:Lorg/bukkit/potion/PotionEffectType;
        //  2966: invokeinterface org/bukkit/entity/Camel.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2971: aload           11
        //  2973: lload_3        
        //  2974: lconst_0       
        //  2975: lcmp           
        //  2976: ifle            3009
        //  2979: ifnonnull       3007
        //  2982: goto            2989
        //  2985: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2988: athrow         
        //  2989: ifeq            3000
        //  2992: goto            2999
        //  2995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2998: athrow         
        //  2999: return         
        //  3000: iconst_0       
        //  3001: anewarray       Ljava/lang/Object;
        //  3004: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  3007: aload           11
        //  3009: ifnonnull       3063
        //  3012: ifeq            3061
        //  3015: goto            3022
        //  3018: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3021: athrow         
        //  3022: aload           26
        //  3024: getstatic       org/bukkit/potion/PotionEffectType.SLOW_FALLING:Lorg/bukkit/potion/PotionEffectType;
        //  3027: invokeinterface org/bukkit/entity/Camel.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  3032: aload           11
        //  3034: lload_3        
        //  3035: lconst_0       
        //  3036: lcmp           
        //  3037: ifle            3065
        //  3040: ifnonnull       3063
        //  3043: goto            3050
        //  3046: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3049: athrow         
        //  3050: ifeq            3061
        //  3053: goto            3060
        //  3056: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3059: athrow         
        //  3060: return         
        //  3061: iload           25
        //  3063: aload           11
        //  3065: lload_3        
        //  3066: lconst_0       
        //  3067: lcmp           
        //  3068: ifle            3123
        //  3071: ifnonnull       3115
        //  3074: ifeq            3267
        //  3077: goto            3084
        //  3080: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3083: athrow         
        //  3084: aload_0        
        //  3085: lload           9
        //  3087: iconst_1       
        //  3088: anewarray       Ljava/lang/Object;
        //  3091: dup_x2         
        //  3092: dup_x2         
        //  3093: pop            
        //  3094: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3097: iconst_0       
        //  3098: swap           
        //  3099: aastore        
        //  3100: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_p:([Ljava/lang/Object;)D
        //  3103: aload_0        
        //  3104: getfield        me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_A:D
        //  3107: dcmpl          
        //  3108: goto            3115
        //  3111: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3114: athrow         
        //  3115: lload_3        
        //  3116: lconst_0       
        //  3117: lcmp           
        //  3118: ifle            3225
        //  3121: aload           11
        //  3123: ifnonnull       3225
        //  3126: ifle            3282
        //  3129: goto            3136
        //  3132: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3135: athrow         
        //  3136: aload_0        
        //  3137: new             Ljava/lang/StringBuilder;
        //  3140: dup            
        //  3141: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3144: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  3147: bipush          6
        //  3149: aaload         
        //  3150: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3153: dload           23
        //  3155: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3158: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.b:[Ljava/lang/String;
        //  3161: iconst_2       
        //  3162: aaload         
        //  3163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3166: iload           22
        //  3168: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  3171: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3174: lload           7
        //  3176: iconst_2       
        //  3177: anewarray       Ljava/lang/Object;
        //  3180: dup_x2         
        //  3181: dup_x2         
        //  3182: pop            
        //  3183: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3186: iconst_1       
        //  3187: swap           
        //  3188: aastore        
        //  3189: dup_x1         
        //  3190: swap           
        //  3191: iconst_0       
        //  3192: swap           
        //  3193: aastore        
        //  3194: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_s:([Ljava/lang/Object;)V
        //  3197: aload           11
        //  3199: lload_3        
        //  3200: lconst_0       
        //  3201: lcmp           
        //  3202: iflt            3264
        //  3205: ifnonnull       3256
        //  3208: goto            3215
        //  3211: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3214: athrow         
        //  3215: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_X:Z
        //  3218: goto            3225
        //  3221: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3224: athrow         
        //  3225: ifeq            3282
        //  3228: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  3231: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  3234: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  3237: aload_0        
        //  3238: invokedynamic   BootstrapMethod #5, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA;)Ljava/lang/Runnable;
        //  3243: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  3248: pop            
        //  3249: goto            3256
        //  3252: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3255: athrow         
        //  3256: lload_3        
        //  3257: lconst_0       
        //  3258: lcmp           
        //  3259: iflt            3275
        //  3262: aload           11
        //  3264: ifnull          3282
        //  3267: aload_0        
        //  3268: iconst_0       
        //  3269: anewarray       Ljava/lang/Object;
        //  3272: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.Vulcan_f:([Ljava/lang/Object;)V
        //  3275: goto            3282
        //  3278: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityflight/EntityFlightA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3281: athrow         
        //  3282: return         
        //    StackMapTable: 01 61 FF 00 4D 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 00 01 07 00 18 03 49 07 00 18 43 01 50 07 00 18 03 00 53 01 FF 00 01 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 00 02 01 07 00 3A 48 07 00 18 03 00 52 01 FF 00 2E 00 0A 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 00 01 07 00 18 03 55 07 00 18 43 01 FF 00 01 00 0A 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 00 02 01 07 00 3A 48 07 00 18 03 40 01 02 40 01 FF 00 43 00 0D 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 00 01 07 00 18 03 55 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 00 02 01 07 00 3A 48 07 00 18 03 40 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 52 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 01 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 4E 07 00 18 03 41 01 FF 00 01 00 14 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 00 02 01 07 00 3A 49 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 14 00 15 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 00 01 07 00 18 03 FF 00 2C 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 5F 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 5F 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 5F 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 5F 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 5F 00 02 01 07 00 3A 48 07 00 18 03 F7 00 4A 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3A 08 4A 07 00 18 03 41 07 00 3A FA 00 02 44 07 00 18 43 01 FF 00 01 00 15 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 3A 4E 07 00 18 03 FF 00 2C 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 61 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 61 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 61 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 61 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 61 00 02 01 07 00 3A 48 07 00 18 03 F7 00 49 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3A 08 4A 07 00 18 03 41 07 00 3A FA 00 02 44 07 00 18 43 01 FF 00 01 00 15 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 3A 4E 07 00 18 03 FF 00 2C 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 66 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 66 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 66 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 66 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 66 00 02 01 07 00 3A 48 07 00 18 03 F7 00 49 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3A 08 4A 07 00 18 03 41 07 00 3A FA 00 02 44 07 00 18 43 01 FF 00 01 00 15 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 3A 4E 07 00 18 03 FF 00 2C 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 68 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 68 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 68 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 68 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 68 00 02 01 07 00 3A 48 07 00 18 03 F7 00 49 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3A 08 4A 07 00 18 03 41 07 00 3A FA 00 02 44 07 00 18 43 01 FF 00 01 00 15 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 07 00 3A 48 07 00 18 03 FF 00 2C 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6A 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6A 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6A 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6A 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6A 00 02 01 07 00 3A 48 07 00 18 03 F7 00 49 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 41 07 00 3A 08 4A 07 00 18 03 41 07 00 3A FA 00 02 44 07 00 18 43 01 FF 00 2F 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6F 00 01 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6F 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 46 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6F 00 02 01 07 00 3A 48 07 00 18 03 57 07 00 18 43 01 45 07 00 18 03 00 41 01 FF 00 01 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6F 00 02 01 07 00 3A 4E 07 00 18 03 5A 07 00 18 43 01 FF 00 07 00 16 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 01 01 01 01 01 01 01 01 01 01 01 03 01 07 00 6F 00 02 01 07 00 3A 48 07 00 18 03 F7 00 4A 07 00 18 03 45 07 00 18 43 01 5A 07 00 18 03 47 07 00 3A 02 07 42 07 00 18 FF 00 03 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 07 00 3A 00 00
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
        //  596    614    617    621    Ljava/lang/RuntimeException;
        //  609    625    628    632    Ljava/lang/RuntimeException;
        //  632    646    649    653    Ljava/lang/RuntimeException;
        //  655    669    672    676    Ljava/lang/RuntimeException;
        //  678    692    695    699    Ljava/lang/RuntimeException;
        //  701    715    718    722    Ljava/lang/RuntimeException;
        //  724    733    736    740    Ljava/lang/RuntimeException;
        //  729    741    744    748    Ljava/lang/RuntimeException;
        //  754    770    773    777    Ljava/lang/RuntimeException;
        //  798    819    822    826    Ljava/lang/RuntimeException;
        //  834    842    845    849    Ljava/lang/RuntimeException;
        //  839    870    873    877    Ljava/lang/RuntimeException;
        //  849    880    883    887    Ljava/lang/RuntimeException;
        //  895    903    906    910    Ljava/lang/RuntimeException;
        //  900    931    934    938    Ljava/lang/RuntimeException;
        //  910    941    944    948    Ljava/lang/RuntimeException;
        //  951    965    968    972    Ljava/lang/RuntimeException;
        //  962    996    999    1003   Ljava/lang/RuntimeException;
        //  1003   1017   1020   1024   Ljava/lang/RuntimeException;
        //  1014   1096   1099   1103   Ljava/lang/RuntimeException;
        //  1024   1106   1109   1113   Ljava/lang/RuntimeException;
        //  1113   1137   1140   1144   Ljava/lang/RuntimeException;
        //  1144   1163   1166   1170   Ljava/lang/RuntimeException;
        //  1170   1177   1180   1184   Ljava/lang/RuntimeException;
        //  1184   1198   1201   1205   Ljava/lang/RuntimeException;
        //  1226   1247   1250   1254   Ljava/lang/RuntimeException;
        //  1262   1270   1273   1277   Ljava/lang/RuntimeException;
        //  1267   1298   1301   1305   Ljava/lang/RuntimeException;
        //  1277   1308   1311   1315   Ljava/lang/RuntimeException;
        //  1323   1331   1334   1338   Ljava/lang/RuntimeException;
        //  1328   1359   1362   1366   Ljava/lang/RuntimeException;
        //  1338   1369   1372   1376   Ljava/lang/RuntimeException;
        //  1379   1393   1396   1400   Ljava/lang/RuntimeException;
        //  1390   1424   1427   1431   Ljava/lang/RuntimeException;
        //  1431   1445   1448   1452   Ljava/lang/RuntimeException;
        //  1442   1523   1526   1530   Ljava/lang/RuntimeException;
        //  1452   1533   1536   1540   Ljava/lang/RuntimeException;
        //  1540   1564   1567   1571   Ljava/lang/RuntimeException;
        //  1571   1590   1593   1597   Ljava/lang/RuntimeException;
        //  1597   1604   1607   1611   Ljava/lang/RuntimeException;
        //  1611   1625   1628   1632   Ljava/lang/RuntimeException;
        //  1653   1674   1677   1681   Ljava/lang/RuntimeException;
        //  1689   1697   1700   1704   Ljava/lang/RuntimeException;
        //  1694   1725   1728   1732   Ljava/lang/RuntimeException;
        //  1704   1735   1738   1742   Ljava/lang/RuntimeException;
        //  1750   1758   1761   1765   Ljava/lang/RuntimeException;
        //  1755   1786   1789   1793   Ljava/lang/RuntimeException;
        //  1765   1796   1799   1803   Ljava/lang/RuntimeException;
        //  1806   1820   1823   1827   Ljava/lang/RuntimeException;
        //  1817   1851   1854   1858   Ljava/lang/RuntimeException;
        //  1858   1872   1875   1879   Ljava/lang/RuntimeException;
        //  1869   1950   1953   1957   Ljava/lang/RuntimeException;
        //  1879   1960   1963   1967   Ljava/lang/RuntimeException;
        //  1967   1991   1994   1998   Ljava/lang/RuntimeException;
        //  1998   2017   2020   2024   Ljava/lang/RuntimeException;
        //  2024   2031   2034   2038   Ljava/lang/RuntimeException;
        //  2038   2052   2055   2059   Ljava/lang/RuntimeException;
        //  2080   2101   2104   2108   Ljava/lang/RuntimeException;
        //  2116   2124   2127   2131   Ljava/lang/RuntimeException;
        //  2121   2152   2155   2159   Ljava/lang/RuntimeException;
        //  2131   2162   2165   2169   Ljava/lang/RuntimeException;
        //  2177   2185   2188   2192   Ljava/lang/RuntimeException;
        //  2182   2213   2216   2220   Ljava/lang/RuntimeException;
        //  2192   2223   2226   2230   Ljava/lang/RuntimeException;
        //  2233   2247   2250   2254   Ljava/lang/RuntimeException;
        //  2244   2278   2281   2285   Ljava/lang/RuntimeException;
        //  2285   2299   2302   2306   Ljava/lang/RuntimeException;
        //  2296   2377   2380   2384   Ljava/lang/RuntimeException;
        //  2306   2387   2390   2394   Ljava/lang/RuntimeException;
        //  2394   2418   2421   2425   Ljava/lang/RuntimeException;
        //  2425   2444   2447   2451   Ljava/lang/RuntimeException;
        //  2451   2458   2461   2465   Ljava/lang/RuntimeException;
        //  2465   2473   2476   2480   Ljava/lang/RuntimeException;
        //  2501   2522   2525   2529   Ljava/lang/RuntimeException;
        //  2537   2545   2548   2552   Ljava/lang/RuntimeException;
        //  2542   2573   2576   2580   Ljava/lang/RuntimeException;
        //  2552   2583   2586   2590   Ljava/lang/RuntimeException;
        //  2598   2606   2609   2613   Ljava/lang/RuntimeException;
        //  2603   2634   2637   2641   Ljava/lang/RuntimeException;
        //  2613   2644   2647   2651   Ljava/lang/RuntimeException;
        //  2654   2668   2671   2675   Ljava/lang/RuntimeException;
        //  2665   2699   2702   2706   Ljava/lang/RuntimeException;
        //  2706   2720   2723   2727   Ljava/lang/RuntimeException;
        //  2717   2798   2801   2805   Ljava/lang/RuntimeException;
        //  2727   2808   2811   2815   Ljava/lang/RuntimeException;
        //  2815   2839   2842   2846   Ljava/lang/RuntimeException;
        //  2846   2865   2868   2872   Ljava/lang/RuntimeException;
        //  2872   2879   2882   2886   Ljava/lang/RuntimeException;
        //  2910   2931   2934   2938   Ljava/lang/RuntimeException;
        //  2946   2954   2957   2961   Ljava/lang/RuntimeException;
        //  2951   2982   2985   2989   Ljava/lang/RuntimeException;
        //  2961   2992   2995   2999   Ljava/lang/RuntimeException;
        //  3007   3015   3018   3022   Ljava/lang/RuntimeException;
        //  3012   3043   3046   3050   Ljava/lang/RuntimeException;
        //  3022   3053   3056   3060   Ljava/lang/RuntimeException;
        //  3063   3077   3080   3084   Ljava/lang/RuntimeException;
        //  3074   3108   3111   3115   Ljava/lang/RuntimeException;
        //  3115   3129   3132   3136   Ljava/lang/RuntimeException;
        //  3126   3208   3211   3215   Ljava/lang/RuntimeException;
        //  3136   3218   3221   3225   Ljava/lang/RuntimeException;
        //  3225   3249   3252   3256   Ljava/lang/RuntimeException;
        //  3256   3275   3278   3282   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0849:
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
    
    private void lambda$handle$5() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$4() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$3() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$2() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$1() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$0() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[8];
        int n = 0;
        String s;
        int n2 = (s = "d9.5\u0019GK\u001f\u0015$+\u001eCO\u0002\rd!( 7\u0002rZ\u001d5&3\u001f\u0007\u001f\u0005($\u0001Q+\u0016d+.*\bKs\u001f9.5\u0019GK\u001f\u0015$+\u001eCO\u0002\u0010d5.)\u0001GobQ%\"\u0006VwfL\u0018d\"*\"\u0006GbP\u001fa\u000f\u0005PeZ,a#\u000fNb^(|").length();
        int n3 = 15;
        int n4 = -1;
    Label_0024:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 120));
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
                        Label_0256: {
                            if (length > 1) {
                                break Label_0256;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 71;
                                    case 1 -> 9;
                                    case 2 -> 57;
                                    case 3 -> 63;
                                    case 4 -> 18;
                                    case 5 -> 90;
                                    default -> 110;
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
                                continue Label_0024;
                            }
                            n2 = (s = "-{icF\u0007\u0002V\\mbW\n\u0006K\u0007VLamH\u0018b").length();
                            n3 = 15;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0024;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 49)));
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
