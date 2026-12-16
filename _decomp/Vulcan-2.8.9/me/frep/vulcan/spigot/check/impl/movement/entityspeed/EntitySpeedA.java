// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.entityspeed;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Entity Speed", type = 'A', complexType = "Limit", description = "Riding an entity too quickly.")
public class EntitySpeedA extends AbstractCheck
{
    private static int Vulcan_j;
    private static final String[] b;
    
    public EntitySpeedA(final Vulcan_eR vulcan_eR) {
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
        //    41: dup2           
        //    42: ldc2_w          137618167712025
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_i:()I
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
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_v:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifne            102
        //    78: ifeq            8856
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: iconst_0       
        //    89: anewarray       Ljava/lang/Object;
        //    92: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: iload           13
        //   104: ifne            137
        //   107: ifeq            118
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: return         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   129: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   134: instanceof      Lorg/bukkit/entity/Horse;
        //   137: istore          14
        //   139: aload_0        
        //   140: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   150: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   155: instanceof      Lorg/bukkit/entity/Boat;
        //   158: istore          15
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   171: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   176: instanceof      Lorg/bukkit/entity/Pig;
        //   179: istore          16
        //   181: aload_0        
        //   182: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   185: iconst_0       
        //   186: anewarray       Ljava/lang/Object;
        //   189: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   192: iconst_0       
        //   193: anewarray       Ljava/lang/Object;
        //   196: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Ht:([Ljava/lang/Object;)I
        //   199: iload           13
        //   201: lload_3        
        //   202: lconst_0       
        //   203: lcmp           
        //   204: ifle            212
        //   207: ifne            230
        //   210: bipush          100
        //   212: if_icmpge       233
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: iconst_1       
        //   223: goto            230
        //   226: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: goto            234
        //   233: iconst_0       
        //   234: istore          17
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_s:([Ljava/lang/Object;)I
        //   254: iload           13
        //   256: lload_3        
        //   257: lconst_0       
        //   258: lcmp           
        //   259: iflt            267
        //   262: ifne            285
        //   265: bipush          100
        //   267: if_icmpge       288
        //   270: goto            277
        //   273: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   276: athrow         
        //   277: iconst_1       
        //   278: goto            285
        //   281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   284: athrow         
        //   285: goto            289
        //   288: iconst_0       
        //   289: istore          18
        //   291: aload_0        
        //   292: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   295: iconst_0       
        //   296: anewarray       Ljava/lang/Object;
        //   299: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   302: iconst_0       
        //   303: anewarray       Ljava/lang/Object;
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H1:([Ljava/lang/Object;)I
        //   309: iload           13
        //   311: lload_3        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: ifle            322
        //   317: ifne            340
        //   320: bipush          100
        //   322: if_icmpge       343
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: iconst_1       
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: goto            344
        //   343: iconst_0       
        //   344: istore          19
        //   346: aload_0        
        //   347: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   357: iconst_0       
        //   358: anewarray       Ljava/lang/Object;
        //   361: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_N:([Ljava/lang/Object;)I
        //   364: iload           13
        //   366: lload_3        
        //   367: lconst_0       
        //   368: lcmp           
        //   369: ifle            377
        //   372: ifne            395
        //   375: bipush          100
        //   377: if_icmpge       398
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: iconst_1       
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: goto            399
        //   398: iconst_0       
        //   399: istore          20
        //   401: aload_0        
        //   402: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   405: iconst_0       
        //   406: anewarray       Ljava/lang/Object;
        //   409: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   412: iconst_0       
        //   413: anewarray       Ljava/lang/Object;
        //   416: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)I
        //   419: iload           13
        //   421: lload_3        
        //   422: lconst_0       
        //   423: lcmp           
        //   424: ifle            432
        //   427: ifne            450
        //   430: bipush          40
        //   432: if_icmpge       453
        //   435: goto            442
        //   438: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   441: athrow         
        //   442: iconst_1       
        //   443: goto            450
        //   446: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   449: athrow         
        //   450: goto            454
        //   453: iconst_0       
        //   454: istore          21
        //   456: iload           21
        //   458: iload           13
        //   460: ifne            492
        //   463: ifeq            474
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: return         
        //   474: aload_0        
        //   475: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   478: iconst_0       
        //   479: anewarray       Ljava/lang/Object;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   485: iconst_0       
        //   486: anewarray       Ljava/lang/Object;
        //   489: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)I
        //   492: istore          22
        //   494: aload_0        
        //   495: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   498: iconst_0       
        //   499: anewarray       Ljava/lang/Object;
        //   502: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   505: iconst_0       
        //   506: anewarray       Ljava/lang/Object;
        //   509: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:([Ljava/lang/Object;)D
        //   512: dstore          23
        //   514: aload_0        
        //   515: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   518: iconst_0       
        //   519: anewarray       Ljava/lang/Object;
        //   522: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   525: iconst_0       
        //   526: anewarray       Ljava/lang/Object;
        //   529: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Y:([Ljava/lang/Object;)D
        //   532: ldc2_w          0.015625
        //   535: drem           
        //   536: dconst_0       
        //   537: dcmpl          
        //   538: iload           13
        //   540: ifne            554
        //   543: ifne            557
        //   546: goto            553
        //   549: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   552: athrow         
        //   553: iconst_1       
        //   554: goto            558
        //   557: iconst_0       
        //   558: istore          25
        //   560: iload           14
        //   562: iload           13
        //   564: lload_3        
        //   565: lconst_0       
        //   566: lcmp           
        //   567: ifle            1361
        //   570: ifne            1359
        //   573: ifeq            1345
        //   576: goto            583
        //   579: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   582: athrow         
        //   583: aload_0        
        //   584: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   587: iconst_0       
        //   588: anewarray       Ljava/lang/Object;
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   594: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   599: checkcast       Lorg/bukkit/entity/Horse;
        //   602: astore          26
        //   604: aload           26
        //   606: lload_3        
        //   607: lconst_0       
        //   608: lcmp           
        //   609: ifle            629
        //   612: iload           13
        //   614: ifne            629
        //   617: ifnull          684
        //   620: goto            627
        //   623: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   626: athrow         
        //   627: aload           26
        //   629: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //   632: bipush          9
        //   634: aaload         
        //   635: invokeinterface org/bukkit/entity/Horse.hasMetadata:(Ljava/lang/String;)Z
        //   640: iload           13
        //   642: ifne            681
        //   645: ifne            684
        //   648: goto            655
        //   651: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: aload           26
        //   657: iload           13
        //   659: ifne            687
        //   662: goto            669
        //   665: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   668: athrow         
        //   669: invokeinterface org/bukkit/entity/Horse.isLeashed:()Z
        //   674: goto            681
        //   677: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   680: athrow         
        //   681: ifeq            685
        //   684: return         
        //   685: aload           26
        //   687: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //   690: invokeinterface org/bukkit/entity/Horse.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //   695: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //   700: ldc2_w          2.25
        //   703: dmul           
        //   704: ldc2_w          0.1
        //   707: dadd           
        //   708: dstore          27
        //   710: aload           26
        //   712: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //   715: invokeinterface org/bukkit/entity/Horse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //   720: iload           13
        //   722: lload_3        
        //   723: lconst_0       
        //   724: lcmp           
        //   725: ifle            796
        //   728: ifne            794
        //   731: ifeq            776
        //   734: goto            741
        //   737: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   740: athrow         
        //   741: dload           27
        //   743: lload           11
        //   745: aload           26
        //   747: iconst_2       
        //   748: anewarray       Ljava/lang/Object;
        //   751: dup_x1         
        //   752: swap           
        //   753: iconst_1       
        //   754: swap           
        //   755: aastore        
        //   756: dup_x2         
        //   757: dup_x2         
        //   758: pop            
        //   759: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   762: iconst_0       
        //   763: swap           
        //   764: aastore        
        //   765: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //   768: i2d            
        //   769: ldc2_w          0.35
        //   772: dmul           
        //   773: dadd           
        //   774: dstore          27
        //   776: aload_0        
        //   777: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   780: iconst_0       
        //   781: anewarray       Ljava/lang/Object;
        //   784: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   787: iconst_0       
        //   788: anewarray       Ljava/lang/Object;
        //   791: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //   794: iload           13
        //   796: lload_3        
        //   797: lconst_0       
        //   798: lcmp           
        //   799: ifle            847
        //   802: ifne            845
        //   805: ifeq            843
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: dload           27
        //   817: aload_0        
        //   818: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   821: iconst_0       
        //   822: anewarray       Ljava/lang/Object;
        //   825: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   828: iconst_0       
        //   829: anewarray       Ljava/lang/Object;
        //   832: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //   835: i2d            
        //   836: ldc2_w          0.065
        //   839: dmul           
        //   840: dadd           
        //   841: dstore          27
        //   843: iload           25
        //   845: iload           13
        //   847: lload_3        
        //   848: lconst_0       
        //   849: lcmp           
        //   850: iflt            894
        //   853: ifne            892
        //   856: ifne            874
        //   859: goto            866
        //   862: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   865: athrow         
        //   866: dload           27
        //   868: ldc2_w          0.17499999701976776
        //   871: dadd           
        //   872: dstore          27
        //   874: aload_0        
        //   875: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   878: iconst_0       
        //   879: anewarray       Ljava/lang/Object;
        //   882: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   885: iconst_0       
        //   886: anewarray       Ljava/lang/Object;
        //   889: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //   892: iload           13
        //   894: lload_3        
        //   895: lconst_0       
        //   896: lcmp           
        //   897: ifle            940
        //   900: ifne            938
        //   903: ifne            1009
        //   906: goto            913
        //   909: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   912: athrow         
        //   913: aload_0        
        //   914: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   917: iconst_0       
        //   918: anewarray       Ljava/lang/Object;
        //   921: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   924: iconst_0       
        //   925: anewarray       Ljava/lang/Object;
        //   928: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //   931: goto            938
        //   934: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   937: athrow         
        //   938: iload           13
        //   940: ifne            978
        //   943: ifeq            1009
        //   946: goto            953
        //   949: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   952: athrow         
        //   953: aload_0        
        //   954: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   957: iconst_0       
        //   958: anewarray       Ljava/lang/Object;
        //   961: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   964: iconst_0       
        //   965: anewarray       Ljava/lang/Object;
        //   968: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //   971: goto            978
        //   974: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   977: athrow         
        //   978: ifle            1009
        //   981: dload           27
        //   983: aload_0        
        //   984: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   987: iconst_0       
        //   988: anewarray       Ljava/lang/Object;
        //   991: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   994: iconst_0       
        //   995: anewarray       Ljava/lang/Object;
        //   998: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  1001: i2f            
        //  1002: ldc             0.0625
        //  1004: fmul           
        //  1005: f2d            
        //  1006: dadd           
        //  1007: dstore          27
        //  1009: dload           23
        //  1011: dload           27
        //  1013: dsub           
        //  1014: dstore          29
        //  1016: dload           29
        //  1018: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  1021: dcmpl          
        //  1022: iload           13
        //  1024: ifne            1038
        //  1027: ifle            1041
        //  1030: goto            1037
        //  1033: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1036: athrow         
        //  1037: iconst_1       
        //  1038: goto            1042
        //  1041: iconst_0       
        //  1042: istore          31
        //  1044: iload           31
        //  1046: iload           13
        //  1048: lload_3        
        //  1049: lconst_0       
        //  1050: lcmp           
        //  1051: iflt            1071
        //  1054: ifne            1069
        //  1057: ifeq            1319
        //  1060: goto            1067
        //  1063: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1066: athrow         
        //  1067: iload           20
        //  1069: iload           13
        //  1071: lload_3        
        //  1072: lconst_0       
        //  1073: lcmp           
        //  1074: iflt            1094
        //  1077: ifne            1092
        //  1080: ifne            1319
        //  1083: goto            1090
        //  1086: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1089: athrow         
        //  1090: iload           22
        //  1092: iload           13
        //  1094: lload_3        
        //  1095: lconst_0       
        //  1096: lcmp           
        //  1097: iflt            1154
        //  1100: ifne            1146
        //  1103: bipush          10
        //  1105: if_icmple       1319
        //  1108: goto            1115
        //  1111: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1114: athrow         
        //  1115: aload_0        
        //  1116: lload           9
        //  1118: iconst_1       
        //  1119: anewarray       Ljava/lang/Object;
        //  1122: dup_x2         
        //  1123: dup_x2         
        //  1124: pop            
        //  1125: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1128: iconst_0       
        //  1129: swap           
        //  1130: aastore        
        //  1131: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  1134: aload_0        
        //  1135: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  1138: dcmpl          
        //  1139: goto            1146
        //  1142: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1145: athrow         
        //  1146: lload_3        
        //  1147: lconst_0       
        //  1148: lcmp           
        //  1149: iflt            1271
        //  1152: iload           13
        //  1154: ifne            1271
        //  1157: ifle            1334
        //  1160: goto            1167
        //  1163: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1166: athrow         
        //  1167: aload_0        
        //  1168: new             Ljava/lang/StringBuilder;
        //  1171: dup            
        //  1172: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1175: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  1178: bipush          7
        //  1180: aaload         
        //  1181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1184: dload           23
        //  1186: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1189: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  1192: bipush          6
        //  1194: aaload         
        //  1195: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1198: dload           27
        //  1200: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1203: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  1206: bipush          16
        //  1208: aaload         
        //  1209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1212: dload           29
        //  1214: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1217: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1220: lload           7
        //  1222: iconst_2       
        //  1223: anewarray       Ljava/lang/Object;
        //  1226: dup_x2         
        //  1227: dup_x2         
        //  1228: pop            
        //  1229: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1232: iconst_1       
        //  1233: swap           
        //  1234: aastore        
        //  1235: dup_x1         
        //  1236: swap           
        //  1237: iconst_0       
        //  1238: swap           
        //  1239: aastore        
        //  1240: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  1243: iload           13
        //  1245: lload_3        
        //  1246: lconst_0       
        //  1247: lcmp           
        //  1248: ifle            1310
        //  1251: ifne            1308
        //  1254: goto            1261
        //  1257: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1260: athrow         
        //  1261: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  1264: goto            1271
        //  1267: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1270: athrow         
        //  1271: lload_3        
        //  1272: lconst_0       
        //  1273: lcmp           
        //  1274: iflt            1336
        //  1277: ifeq            1334
        //  1280: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1283: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1286: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1289: aload_0        
        //  1290: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  1295: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1300: pop            
        //  1301: goto            1308
        //  1304: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1307: athrow         
        //  1308: iload           13
        //  1310: lload_3        
        //  1311: lconst_0       
        //  1312: lcmp           
        //  1313: ifle            1336
        //  1316: ifeq            1334
        //  1319: aload_0        
        //  1320: iconst_0       
        //  1321: anewarray       Ljava/lang/Object;
        //  1324: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  1327: goto            1334
        //  1330: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1333: athrow         
        //  1334: iload           13
        //  1336: lload_3        
        //  1337: lconst_0       
        //  1338: lcmp           
        //  1339: ifle            1352
        //  1342: ifeq            8856
        //  1345: iconst_0       
        //  1346: anewarray       Ljava/lang/Object;
        //  1349: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_J:([Ljava/lang/Object;)Z
        //  1352: goto            1359
        //  1355: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1358: athrow         
        //  1359: iload           13
        //  1361: ifne            2165
        //  1364: ifeq            2151
        //  1367: goto            1374
        //  1370: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1373: athrow         
        //  1374: aload_0        
        //  1375: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1378: iconst_0       
        //  1379: anewarray       Ljava/lang/Object;
        //  1382: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1385: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1390: instanceof      Lorg/bukkit/entity/Mule;
        //  1393: iload           13
        //  1395: lload_3        
        //  1396: lconst_0       
        //  1397: lcmp           
        //  1398: ifle            2167
        //  1401: ifne            2165
        //  1404: goto            1411
        //  1407: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1410: athrow         
        //  1411: ifeq            2151
        //  1414: goto            1421
        //  1417: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1420: athrow         
        //  1421: aload_0        
        //  1422: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1425: iconst_0       
        //  1426: anewarray       Ljava/lang/Object;
        //  1429: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1432: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  1437: checkcast       Lorg/bukkit/entity/Mule;
        //  1440: astore          26
        //  1442: aload           26
        //  1444: iload           13
        //  1446: lload_3        
        //  1447: lconst_0       
        //  1448: lcmp           
        //  1449: iflt            1469
        //  1452: ifne            1467
        //  1455: ifnull          1487
        //  1458: goto            1465
        //  1461: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1464: athrow         
        //  1465: aload           26
        //  1467: iload           13
        //  1469: ifne            1494
        //  1472: invokeinterface org/bukkit/entity/Mule.isLeashed:()Z
        //  1477: ifeq            1492
        //  1480: goto            1487
        //  1483: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1486: athrow         
        //  1487: return         
        //  1488: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1491: athrow         
        //  1492: aload           26
        //  1494: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  1497: invokeinterface org/bukkit/entity/Mule.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  1502: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  1507: ldc2_w          2.25
        //  1510: dmul           
        //  1511: ldc2_w          0.1
        //  1514: dadd           
        //  1515: dstore          27
        //  1517: aload           26
        //  1519: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  1522: invokeinterface org/bukkit/entity/Mule.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  1527: iload           13
        //  1529: lload_3        
        //  1530: lconst_0       
        //  1531: lcmp           
        //  1532: ifle            1603
        //  1535: ifne            1601
        //  1538: ifeq            1583
        //  1541: goto            1548
        //  1544: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1547: athrow         
        //  1548: dload           27
        //  1550: lload           11
        //  1552: aload           26
        //  1554: iconst_2       
        //  1555: anewarray       Ljava/lang/Object;
        //  1558: dup_x1         
        //  1559: swap           
        //  1560: iconst_1       
        //  1561: swap           
        //  1562: aastore        
        //  1563: dup_x2         
        //  1564: dup_x2         
        //  1565: pop            
        //  1566: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1569: iconst_0       
        //  1570: swap           
        //  1571: aastore        
        //  1572: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  1575: i2d            
        //  1576: ldc2_w          0.15
        //  1579: dmul           
        //  1580: dadd           
        //  1581: dstore          27
        //  1583: aload_0        
        //  1584: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1587: iconst_0       
        //  1588: anewarray       Ljava/lang/Object;
        //  1591: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1594: iconst_0       
        //  1595: anewarray       Ljava/lang/Object;
        //  1598: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  1601: iload           13
        //  1603: lload_3        
        //  1604: lconst_0       
        //  1605: lcmp           
        //  1606: ifle            1654
        //  1609: ifne            1652
        //  1612: ifeq            1650
        //  1615: goto            1622
        //  1618: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1621: athrow         
        //  1622: dload           27
        //  1624: aload_0        
        //  1625: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1628: iconst_0       
        //  1629: anewarray       Ljava/lang/Object;
        //  1632: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1635: iconst_0       
        //  1636: anewarray       Ljava/lang/Object;
        //  1639: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  1642: i2d            
        //  1643: ldc2_w          0.065
        //  1646: dmul           
        //  1647: dadd           
        //  1648: dstore          27
        //  1650: iload           25
        //  1652: iload           13
        //  1654: lload_3        
        //  1655: lconst_0       
        //  1656: lcmp           
        //  1657: iflt            1701
        //  1660: ifne            1699
        //  1663: ifne            1681
        //  1666: goto            1673
        //  1669: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1672: athrow         
        //  1673: dload           27
        //  1675: ldc2_w          0.17499999701976776
        //  1678: dadd           
        //  1679: dstore          27
        //  1681: aload_0        
        //  1682: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1685: iconst_0       
        //  1686: anewarray       Ljava/lang/Object;
        //  1689: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1692: iconst_0       
        //  1693: anewarray       Ljava/lang/Object;
        //  1696: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  1699: iload           13
        //  1701: lload_3        
        //  1702: lconst_0       
        //  1703: lcmp           
        //  1704: iflt            1747
        //  1707: ifne            1745
        //  1710: ifne            1816
        //  1713: goto            1720
        //  1716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1719: athrow         
        //  1720: aload_0        
        //  1721: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1724: iconst_0       
        //  1725: anewarray       Ljava/lang/Object;
        //  1728: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1731: iconst_0       
        //  1732: anewarray       Ljava/lang/Object;
        //  1735: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  1738: goto            1745
        //  1741: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1744: athrow         
        //  1745: iload           13
        //  1747: ifne            1785
        //  1750: ifeq            1816
        //  1753: goto            1760
        //  1756: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1759: athrow         
        //  1760: aload_0        
        //  1761: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1764: iconst_0       
        //  1765: anewarray       Ljava/lang/Object;
        //  1768: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1771: iconst_0       
        //  1772: anewarray       Ljava/lang/Object;
        //  1775: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  1778: goto            1785
        //  1781: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1784: athrow         
        //  1785: ifle            1816
        //  1788: dload           27
        //  1790: aload_0        
        //  1791: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1794: iconst_0       
        //  1795: anewarray       Ljava/lang/Object;
        //  1798: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1801: iconst_0       
        //  1802: anewarray       Ljava/lang/Object;
        //  1805: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  1808: i2f            
        //  1809: ldc             0.0625
        //  1811: fmul           
        //  1812: f2d            
        //  1813: dadd           
        //  1814: dstore          27
        //  1816: dload           23
        //  1818: dload           27
        //  1820: dsub           
        //  1821: dstore          29
        //  1823: dload           29
        //  1825: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  1828: dcmpl          
        //  1829: iload           13
        //  1831: ifne            1845
        //  1834: ifle            1848
        //  1837: goto            1844
        //  1840: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1843: athrow         
        //  1844: iconst_1       
        //  1845: goto            1849
        //  1848: iconst_0       
        //  1849: istore          31
        //  1851: iload           31
        //  1853: iload           13
        //  1855: lload_3        
        //  1856: lconst_0       
        //  1857: lcmp           
        //  1858: iflt            1878
        //  1861: ifne            1876
        //  1864: ifeq            2125
        //  1867: goto            1874
        //  1870: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1873: athrow         
        //  1874: iload           20
        //  1876: iload           13
        //  1878: lload_3        
        //  1879: lconst_0       
        //  1880: lcmp           
        //  1881: ifle            1901
        //  1884: ifne            1899
        //  1887: ifne            2125
        //  1890: goto            1897
        //  1893: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1896: athrow         
        //  1897: iload           22
        //  1899: iload           13
        //  1901: lload_3        
        //  1902: lconst_0       
        //  1903: lcmp           
        //  1904: iflt            1961
        //  1907: ifne            1953
        //  1910: bipush          10
        //  1912: if_icmple       2125
        //  1915: goto            1922
        //  1918: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1921: athrow         
        //  1922: aload_0        
        //  1923: lload           9
        //  1925: iconst_1       
        //  1926: anewarray       Ljava/lang/Object;
        //  1929: dup_x2         
        //  1930: dup_x2         
        //  1931: pop            
        //  1932: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1935: iconst_0       
        //  1936: swap           
        //  1937: aastore        
        //  1938: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  1941: aload_0        
        //  1942: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  1945: dcmpl          
        //  1946: goto            1953
        //  1949: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1952: athrow         
        //  1953: lload_3        
        //  1954: lconst_0       
        //  1955: lcmp           
        //  1956: iflt            2077
        //  1959: iload           13
        //  1961: ifne            2077
        //  1964: ifle            2140
        //  1967: goto            1974
        //  1970: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1973: athrow         
        //  1974: aload_0        
        //  1975: new             Ljava/lang/StringBuilder;
        //  1978: dup            
        //  1979: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1982: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  1985: bipush          11
        //  1987: aaload         
        //  1988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1991: dload           23
        //  1993: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1996: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  1999: bipush          13
        //  2001: aaload         
        //  2002: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2005: dload           27
        //  2007: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2010: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  2013: iconst_3       
        //  2014: aaload         
        //  2015: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2018: dload           29
        //  2020: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2023: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2026: lload           7
        //  2028: iconst_2       
        //  2029: anewarray       Ljava/lang/Object;
        //  2032: dup_x2         
        //  2033: dup_x2         
        //  2034: pop            
        //  2035: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2038: iconst_1       
        //  2039: swap           
        //  2040: aastore        
        //  2041: dup_x1         
        //  2042: swap           
        //  2043: iconst_0       
        //  2044: swap           
        //  2045: aastore        
        //  2046: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  2049: iload           13
        //  2051: lload_3        
        //  2052: lconst_0       
        //  2053: lcmp           
        //  2054: iflt            2116
        //  2057: ifne            2114
        //  2060: goto            2067
        //  2063: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2066: athrow         
        //  2067: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  2070: goto            2077
        //  2073: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2076: athrow         
        //  2077: lload_3        
        //  2078: lconst_0       
        //  2079: lcmp           
        //  2080: ifle            2142
        //  2083: ifeq            2140
        //  2086: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  2089: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  2092: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  2095: aload_0        
        //  2096: invokedynamic   BootstrapMethod #1, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  2101: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  2106: pop            
        //  2107: goto            2114
        //  2110: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2113: athrow         
        //  2114: iload           13
        //  2116: lload_3        
        //  2117: lconst_0       
        //  2118: lcmp           
        //  2119: ifle            2142
        //  2122: ifeq            2140
        //  2125: aload_0        
        //  2126: iconst_0       
        //  2127: anewarray       Ljava/lang/Object;
        //  2130: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  2133: goto            2140
        //  2136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2139: athrow         
        //  2140: iload           13
        //  2142: lload_3        
        //  2143: lconst_0       
        //  2144: lcmp           
        //  2145: ifle            2158
        //  2148: ifeq            8856
        //  2151: iconst_0       
        //  2152: anewarray       Ljava/lang/Object;
        //  2155: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_J:([Ljava/lang/Object;)Z
        //  2158: goto            2165
        //  2161: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2164: athrow         
        //  2165: iload           13
        //  2167: ifne            2971
        //  2170: ifeq            2957
        //  2173: goto            2180
        //  2176: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2179: athrow         
        //  2180: aload_0        
        //  2181: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2184: iconst_0       
        //  2185: anewarray       Ljava/lang/Object;
        //  2188: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2191: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2196: instanceof      Lorg/bukkit/entity/Donkey;
        //  2199: iload           13
        //  2201: lload_3        
        //  2202: lconst_0       
        //  2203: lcmp           
        //  2204: ifle            2973
        //  2207: ifne            2971
        //  2210: goto            2217
        //  2213: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2216: athrow         
        //  2217: ifeq            2957
        //  2220: goto            2227
        //  2223: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2226: athrow         
        //  2227: aload_0        
        //  2228: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2231: iconst_0       
        //  2232: anewarray       Ljava/lang/Object;
        //  2235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2238: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  2243: checkcast       Lorg/bukkit/entity/Donkey;
        //  2246: astore          26
        //  2248: aload           26
        //  2250: iload           13
        //  2252: lload_3        
        //  2253: lconst_0       
        //  2254: lcmp           
        //  2255: ifle            2275
        //  2258: ifne            2273
        //  2261: ifnull          2293
        //  2264: goto            2271
        //  2267: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2270: athrow         
        //  2271: aload           26
        //  2273: iload           13
        //  2275: ifne            2300
        //  2278: invokeinterface org/bukkit/entity/Donkey.isLeashed:()Z
        //  2283: ifeq            2298
        //  2286: goto            2293
        //  2289: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2292: athrow         
        //  2293: return         
        //  2294: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2297: athrow         
        //  2298: aload           26
        //  2300: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  2303: invokeinterface org/bukkit/entity/Donkey.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  2308: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  2313: ldc2_w          2.25
        //  2316: dmul           
        //  2317: ldc2_w          0.1
        //  2320: dadd           
        //  2321: dstore          27
        //  2323: aload           26
        //  2325: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  2328: invokeinterface org/bukkit/entity/Donkey.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  2333: iload           13
        //  2335: lload_3        
        //  2336: lconst_0       
        //  2337: lcmp           
        //  2338: iflt            2409
        //  2341: ifne            2407
        //  2344: ifeq            2389
        //  2347: goto            2354
        //  2350: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2353: athrow         
        //  2354: dload           27
        //  2356: lload           11
        //  2358: aload           26
        //  2360: iconst_2       
        //  2361: anewarray       Ljava/lang/Object;
        //  2364: dup_x1         
        //  2365: swap           
        //  2366: iconst_1       
        //  2367: swap           
        //  2368: aastore        
        //  2369: dup_x2         
        //  2370: dup_x2         
        //  2371: pop            
        //  2372: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2375: iconst_0       
        //  2376: swap           
        //  2377: aastore        
        //  2378: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  2381: i2d            
        //  2382: ldc2_w          0.15
        //  2385: dmul           
        //  2386: dadd           
        //  2387: dstore          27
        //  2389: aload_0        
        //  2390: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2393: iconst_0       
        //  2394: anewarray       Ljava/lang/Object;
        //  2397: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2400: iconst_0       
        //  2401: anewarray       Ljava/lang/Object;
        //  2404: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  2407: iload           13
        //  2409: lload_3        
        //  2410: lconst_0       
        //  2411: lcmp           
        //  2412: ifle            2460
        //  2415: ifne            2458
        //  2418: ifeq            2456
        //  2421: goto            2428
        //  2424: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2427: athrow         
        //  2428: dload           27
        //  2430: aload_0        
        //  2431: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2434: iconst_0       
        //  2435: anewarray       Ljava/lang/Object;
        //  2438: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2441: iconst_0       
        //  2442: anewarray       Ljava/lang/Object;
        //  2445: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  2448: i2d            
        //  2449: ldc2_w          0.065
        //  2452: dmul           
        //  2453: dadd           
        //  2454: dstore          27
        //  2456: iload           25
        //  2458: iload           13
        //  2460: lload_3        
        //  2461: lconst_0       
        //  2462: lcmp           
        //  2463: iflt            2507
        //  2466: ifne            2505
        //  2469: ifne            2487
        //  2472: goto            2479
        //  2475: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2478: athrow         
        //  2479: dload           27
        //  2481: ldc2_w          0.17499999701976776
        //  2484: dadd           
        //  2485: dstore          27
        //  2487: aload_0        
        //  2488: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2491: iconst_0       
        //  2492: anewarray       Ljava/lang/Object;
        //  2495: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2498: iconst_0       
        //  2499: anewarray       Ljava/lang/Object;
        //  2502: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  2505: iload           13
        //  2507: lload_3        
        //  2508: lconst_0       
        //  2509: lcmp           
        //  2510: ifle            2553
        //  2513: ifne            2551
        //  2516: ifne            2622
        //  2519: goto            2526
        //  2522: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2525: athrow         
        //  2526: aload_0        
        //  2527: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2530: iconst_0       
        //  2531: anewarray       Ljava/lang/Object;
        //  2534: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2537: iconst_0       
        //  2538: anewarray       Ljava/lang/Object;
        //  2541: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  2544: goto            2551
        //  2547: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2550: athrow         
        //  2551: iload           13
        //  2553: ifne            2591
        //  2556: ifeq            2622
        //  2559: goto            2566
        //  2562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2565: athrow         
        //  2566: aload_0        
        //  2567: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2570: iconst_0       
        //  2571: anewarray       Ljava/lang/Object;
        //  2574: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2577: iconst_0       
        //  2578: anewarray       Ljava/lang/Object;
        //  2581: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  2584: goto            2591
        //  2587: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2590: athrow         
        //  2591: ifle            2622
        //  2594: dload           27
        //  2596: aload_0        
        //  2597: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2600: iconst_0       
        //  2601: anewarray       Ljava/lang/Object;
        //  2604: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  2607: iconst_0       
        //  2608: anewarray       Ljava/lang/Object;
        //  2611: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  2614: i2f            
        //  2615: ldc             0.0625
        //  2617: fmul           
        //  2618: f2d            
        //  2619: dadd           
        //  2620: dstore          27
        //  2622: dload           23
        //  2624: dload           27
        //  2626: dsub           
        //  2627: dstore          29
        //  2629: dload           29
        //  2631: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  2634: dcmpl          
        //  2635: iload           13
        //  2637: ifne            2651
        //  2640: ifle            2654
        //  2643: goto            2650
        //  2646: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2649: athrow         
        //  2650: iconst_1       
        //  2651: goto            2655
        //  2654: iconst_0       
        //  2655: istore          31
        //  2657: iload           31
        //  2659: iload           13
        //  2661: lload_3        
        //  2662: lconst_0       
        //  2663: lcmp           
        //  2664: ifle            2684
        //  2667: ifne            2682
        //  2670: ifeq            2931
        //  2673: goto            2680
        //  2676: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2679: athrow         
        //  2680: iload           20
        //  2682: iload           13
        //  2684: lload_3        
        //  2685: lconst_0       
        //  2686: lcmp           
        //  2687: ifle            2707
        //  2690: ifne            2705
        //  2693: ifne            2931
        //  2696: goto            2703
        //  2699: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2702: athrow         
        //  2703: iload           22
        //  2705: iload           13
        //  2707: lload_3        
        //  2708: lconst_0       
        //  2709: lcmp           
        //  2710: ifle            2767
        //  2713: ifne            2759
        //  2716: bipush          10
        //  2718: if_icmple       2931
        //  2721: goto            2728
        //  2724: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2727: athrow         
        //  2728: aload_0        
        //  2729: lload           9
        //  2731: iconst_1       
        //  2732: anewarray       Ljava/lang/Object;
        //  2735: dup_x2         
        //  2736: dup_x2         
        //  2737: pop            
        //  2738: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2741: iconst_0       
        //  2742: swap           
        //  2743: aastore        
        //  2744: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  2747: aload_0        
        //  2748: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  2751: dcmpl          
        //  2752: goto            2759
        //  2755: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2758: athrow         
        //  2759: lload_3        
        //  2760: lconst_0       
        //  2761: lcmp           
        //  2762: iflt            2883
        //  2765: iload           13
        //  2767: ifne            2883
        //  2770: ifle            2946
        //  2773: goto            2780
        //  2776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2779: athrow         
        //  2780: aload_0        
        //  2781: new             Ljava/lang/StringBuilder;
        //  2784: dup            
        //  2785: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2788: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  2791: bipush          8
        //  2793: aaload         
        //  2794: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2797: dload           23
        //  2799: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2802: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  2805: bipush          13
        //  2807: aaload         
        //  2808: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2811: dload           27
        //  2813: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2816: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  2819: iconst_3       
        //  2820: aaload         
        //  2821: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2824: dload           29
        //  2826: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2829: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2832: lload           7
        //  2834: iconst_2       
        //  2835: anewarray       Ljava/lang/Object;
        //  2838: dup_x2         
        //  2839: dup_x2         
        //  2840: pop            
        //  2841: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2844: iconst_1       
        //  2845: swap           
        //  2846: aastore        
        //  2847: dup_x1         
        //  2848: swap           
        //  2849: iconst_0       
        //  2850: swap           
        //  2851: aastore        
        //  2852: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  2855: iload           13
        //  2857: lload_3        
        //  2858: lconst_0       
        //  2859: lcmp           
        //  2860: ifle            2922
        //  2863: ifne            2920
        //  2866: goto            2873
        //  2869: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2872: athrow         
        //  2873: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  2876: goto            2883
        //  2879: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2882: athrow         
        //  2883: lload_3        
        //  2884: lconst_0       
        //  2885: lcmp           
        //  2886: ifle            2948
        //  2889: ifeq            2946
        //  2892: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  2895: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  2898: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  2901: aload_0        
        //  2902: invokedynamic   BootstrapMethod #2, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  2907: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  2912: pop            
        //  2913: goto            2920
        //  2916: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2919: athrow         
        //  2920: iload           13
        //  2922: lload_3        
        //  2923: lconst_0       
        //  2924: lcmp           
        //  2925: iflt            2948
        //  2928: ifeq            2946
        //  2931: aload_0        
        //  2932: iconst_0       
        //  2933: anewarray       Ljava/lang/Object;
        //  2936: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  2939: goto            2946
        //  2942: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2945: athrow         
        //  2946: iload           13
        //  2948: lload_3        
        //  2949: lconst_0       
        //  2950: lcmp           
        //  2951: ifle            2964
        //  2954: ifeq            8856
        //  2957: iconst_0       
        //  2958: anewarray       Ljava/lang/Object;
        //  2961: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_J:([Ljava/lang/Object;)Z
        //  2964: goto            2971
        //  2967: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2970: athrow         
        //  2971: iload           13
        //  2973: ifne            3776
        //  2976: ifeq            3762
        //  2979: goto            2986
        //  2982: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2985: athrow         
        //  2986: aload_0        
        //  2987: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2990: iconst_0       
        //  2991: anewarray       Ljava/lang/Object;
        //  2994: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2997: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  3002: instanceof      Lorg/bukkit/entity/ZombieHorse;
        //  3005: iload           13
        //  3007: lload_3        
        //  3008: lconst_0       
        //  3009: lcmp           
        //  3010: ifle            3778
        //  3013: ifne            3776
        //  3016: goto            3023
        //  3019: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3022: athrow         
        //  3023: ifeq            3762
        //  3026: goto            3033
        //  3029: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3032: athrow         
        //  3033: aload_0        
        //  3034: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3037: iconst_0       
        //  3038: anewarray       Ljava/lang/Object;
        //  3041: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3044: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  3049: checkcast       Lorg/bukkit/entity/ZombieHorse;
        //  3052: astore          26
        //  3054: aload           26
        //  3056: iload           13
        //  3058: lload_3        
        //  3059: lconst_0       
        //  3060: lcmp           
        //  3061: iflt            3081
        //  3064: ifne            3079
        //  3067: ifnull          3099
        //  3070: goto            3077
        //  3073: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3076: athrow         
        //  3077: aload           26
        //  3079: iload           13
        //  3081: ifne            3106
        //  3084: invokeinterface org/bukkit/entity/ZombieHorse.isLeashed:()Z
        //  3089: ifeq            3104
        //  3092: goto            3099
        //  3095: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3098: athrow         
        //  3099: return         
        //  3100: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3103: athrow         
        //  3104: aload           26
        //  3106: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  3109: invokeinterface org/bukkit/entity/ZombieHorse.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  3114: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  3119: ldc2_w          2.25
        //  3122: dmul           
        //  3123: ldc2_w          0.1
        //  3126: dadd           
        //  3127: dstore          27
        //  3129: aload           26
        //  3131: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  3134: invokeinterface org/bukkit/entity/ZombieHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  3139: iload           13
        //  3141: lload_3        
        //  3142: lconst_0       
        //  3143: lcmp           
        //  3144: iflt            3215
        //  3147: ifne            3213
        //  3150: ifeq            3195
        //  3153: goto            3160
        //  3156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3159: athrow         
        //  3160: dload           27
        //  3162: lload           11
        //  3164: aload           26
        //  3166: iconst_2       
        //  3167: anewarray       Ljava/lang/Object;
        //  3170: dup_x1         
        //  3171: swap           
        //  3172: iconst_1       
        //  3173: swap           
        //  3174: aastore        
        //  3175: dup_x2         
        //  3176: dup_x2         
        //  3177: pop            
        //  3178: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3181: iconst_0       
        //  3182: swap           
        //  3183: aastore        
        //  3184: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  3187: i2d            
        //  3188: ldc2_w          0.15
        //  3191: dmul           
        //  3192: dadd           
        //  3193: dstore          27
        //  3195: aload_0        
        //  3196: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3199: iconst_0       
        //  3200: anewarray       Ljava/lang/Object;
        //  3203: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3206: iconst_0       
        //  3207: anewarray       Ljava/lang/Object;
        //  3210: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  3213: iload           13
        //  3215: lload_3        
        //  3216: lconst_0       
        //  3217: lcmp           
        //  3218: iflt            3266
        //  3221: ifne            3264
        //  3224: ifeq            3262
        //  3227: goto            3234
        //  3230: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3233: athrow         
        //  3234: dload           27
        //  3236: aload_0        
        //  3237: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3240: iconst_0       
        //  3241: anewarray       Ljava/lang/Object;
        //  3244: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3247: iconst_0       
        //  3248: anewarray       Ljava/lang/Object;
        //  3251: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  3254: i2d            
        //  3255: ldc2_w          0.065
        //  3258: dmul           
        //  3259: dadd           
        //  3260: dstore          27
        //  3262: iload           25
        //  3264: iload           13
        //  3266: lload_3        
        //  3267: lconst_0       
        //  3268: lcmp           
        //  3269: ifle            3313
        //  3272: ifne            3311
        //  3275: ifne            3293
        //  3278: goto            3285
        //  3281: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3284: athrow         
        //  3285: dload           27
        //  3287: ldc2_w          0.17499999701976776
        //  3290: dadd           
        //  3291: dstore          27
        //  3293: aload_0        
        //  3294: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3297: iconst_0       
        //  3298: anewarray       Ljava/lang/Object;
        //  3301: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3304: iconst_0       
        //  3305: anewarray       Ljava/lang/Object;
        //  3308: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  3311: iload           13
        //  3313: lload_3        
        //  3314: lconst_0       
        //  3315: lcmp           
        //  3316: ifle            3359
        //  3319: ifne            3357
        //  3322: ifne            3428
        //  3325: goto            3332
        //  3328: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3331: athrow         
        //  3332: aload_0        
        //  3333: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3336: iconst_0       
        //  3337: anewarray       Ljava/lang/Object;
        //  3340: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3343: iconst_0       
        //  3344: anewarray       Ljava/lang/Object;
        //  3347: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  3350: goto            3357
        //  3353: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3356: athrow         
        //  3357: iload           13
        //  3359: ifne            3397
        //  3362: ifeq            3428
        //  3365: goto            3372
        //  3368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3371: athrow         
        //  3372: aload_0        
        //  3373: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3376: iconst_0       
        //  3377: anewarray       Ljava/lang/Object;
        //  3380: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3383: iconst_0       
        //  3384: anewarray       Ljava/lang/Object;
        //  3387: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  3390: goto            3397
        //  3393: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3396: athrow         
        //  3397: ifle            3428
        //  3400: dload           27
        //  3402: aload_0        
        //  3403: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3406: iconst_0       
        //  3407: anewarray       Ljava/lang/Object;
        //  3410: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  3413: iconst_0       
        //  3414: anewarray       Ljava/lang/Object;
        //  3417: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  3420: i2f            
        //  3421: ldc             0.0625
        //  3423: fmul           
        //  3424: f2d            
        //  3425: dadd           
        //  3426: dstore          27
        //  3428: dload           23
        //  3430: dload           27
        //  3432: dsub           
        //  3433: dstore          29
        //  3435: dload           29
        //  3437: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  3440: dcmpl          
        //  3441: iload           13
        //  3443: ifne            3457
        //  3446: ifle            3460
        //  3449: goto            3456
        //  3452: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3455: athrow         
        //  3456: iconst_1       
        //  3457: goto            3461
        //  3460: iconst_0       
        //  3461: istore          31
        //  3463: iload           31
        //  3465: iload           13
        //  3467: lload_3        
        //  3468: lconst_0       
        //  3469: lcmp           
        //  3470: ifle            3490
        //  3473: ifne            3488
        //  3476: ifeq            3736
        //  3479: goto            3486
        //  3482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3485: athrow         
        //  3486: iload           20
        //  3488: iload           13
        //  3490: lload_3        
        //  3491: lconst_0       
        //  3492: lcmp           
        //  3493: ifle            3513
        //  3496: ifne            3511
        //  3499: ifne            3736
        //  3502: goto            3509
        //  3505: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3508: athrow         
        //  3509: iload           22
        //  3511: iload           13
        //  3513: lload_3        
        //  3514: lconst_0       
        //  3515: lcmp           
        //  3516: iflt            3573
        //  3519: ifne            3565
        //  3522: bipush          10
        //  3524: if_icmple       3736
        //  3527: goto            3534
        //  3530: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3533: athrow         
        //  3534: aload_0        
        //  3535: lload           9
        //  3537: iconst_1       
        //  3538: anewarray       Ljava/lang/Object;
        //  3541: dup_x2         
        //  3542: dup_x2         
        //  3543: pop            
        //  3544: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3547: iconst_0       
        //  3548: swap           
        //  3549: aastore        
        //  3550: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  3553: aload_0        
        //  3554: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  3557: dcmpl          
        //  3558: goto            3565
        //  3561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3564: athrow         
        //  3565: lload_3        
        //  3566: lconst_0       
        //  3567: lcmp           
        //  3568: ifle            3688
        //  3571: iload           13
        //  3573: ifne            3688
        //  3576: ifle            3751
        //  3579: goto            3586
        //  3582: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3585: athrow         
        //  3586: aload_0        
        //  3587: new             Ljava/lang/StringBuilder;
        //  3590: dup            
        //  3591: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3594: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  3597: iconst_0       
        //  3598: aaload         
        //  3599: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3602: dload           23
        //  3604: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3607: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  3610: bipush          13
        //  3612: aaload         
        //  3613: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3616: dload           27
        //  3618: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3621: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  3624: iconst_3       
        //  3625: aaload         
        //  3626: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3629: dload           29
        //  3631: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  3634: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3637: lload           7
        //  3639: iconst_2       
        //  3640: anewarray       Ljava/lang/Object;
        //  3643: dup_x2         
        //  3644: dup_x2         
        //  3645: pop            
        //  3646: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3649: iconst_1       
        //  3650: swap           
        //  3651: aastore        
        //  3652: dup_x1         
        //  3653: swap           
        //  3654: iconst_0       
        //  3655: swap           
        //  3656: aastore        
        //  3657: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  3660: iload           13
        //  3662: lload_3        
        //  3663: lconst_0       
        //  3664: lcmp           
        //  3665: ifle            3727
        //  3668: ifne            3725
        //  3671: goto            3678
        //  3674: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3677: athrow         
        //  3678: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  3681: goto            3688
        //  3684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3687: athrow         
        //  3688: lload_3        
        //  3689: lconst_0       
        //  3690: lcmp           
        //  3691: ifle            3753
        //  3694: ifeq            3751
        //  3697: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  3700: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  3703: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  3706: aload_0        
        //  3707: invokedynamic   BootstrapMethod #3, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  3712: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  3717: pop            
        //  3718: goto            3725
        //  3721: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3724: athrow         
        //  3725: iload           13
        //  3727: lload_3        
        //  3728: lconst_0       
        //  3729: lcmp           
        //  3730: iflt            3753
        //  3733: ifeq            3751
        //  3736: aload_0        
        //  3737: iconst_0       
        //  3738: anewarray       Ljava/lang/Object;
        //  3741: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  3744: goto            3751
        //  3747: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3750: athrow         
        //  3751: iload           13
        //  3753: lload_3        
        //  3754: lconst_0       
        //  3755: lcmp           
        //  3756: iflt            3769
        //  3759: ifeq            8856
        //  3762: iconst_0       
        //  3763: anewarray       Ljava/lang/Object;
        //  3766: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_J:([Ljava/lang/Object;)Z
        //  3769: goto            3776
        //  3772: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3775: athrow         
        //  3776: iload           13
        //  3778: ifne            4577
        //  3781: ifeq            4568
        //  3784: goto            3791
        //  3787: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3790: athrow         
        //  3791: aload_0        
        //  3792: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3795: iconst_0       
        //  3796: anewarray       Ljava/lang/Object;
        //  3799: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3802: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  3807: instanceof      Lorg/bukkit/entity/SkeletonHorse;
        //  3810: iload           13
        //  3812: lload_3        
        //  3813: lconst_0       
        //  3814: lcmp           
        //  3815: ifle            4579
        //  3818: ifne            4577
        //  3821: goto            3828
        //  3824: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3827: athrow         
        //  3828: ifeq            4568
        //  3831: goto            3838
        //  3834: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3837: athrow         
        //  3838: aload_0        
        //  3839: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  3842: iconst_0       
        //  3843: anewarray       Ljava/lang/Object;
        //  3846: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  3849: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  3854: checkcast       Lorg/bukkit/entity/SkeletonHorse;
        //  3857: astore          26
        //  3859: aload           26
        //  3861: iload           13
        //  3863: lload_3        
        //  3864: lconst_0       
        //  3865: lcmp           
        //  3866: iflt            3886
        //  3869: ifne            3884
        //  3872: ifnull          3904
        //  3875: goto            3882
        //  3878: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3881: athrow         
        //  3882: aload           26
        //  3884: iload           13
        //  3886: ifne            3911
        //  3889: invokeinterface org/bukkit/entity/SkeletonHorse.isLeashed:()Z
        //  3894: ifeq            3909
        //  3897: goto            3904
        //  3900: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3903: athrow         
        //  3904: return         
        //  3905: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3908: athrow         
        //  3909: aload           26
        //  3911: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  3914: invokeinterface org/bukkit/entity/SkeletonHorse.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  3919: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  3924: ldc2_w          2.25
        //  3927: dmul           
        //  3928: ldc2_w          0.1
        //  3931: dadd           
        //  3932: dstore          27
        //  3934: aload           26
        //  3936: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  3939: invokeinterface org/bukkit/entity/SkeletonHorse.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  3944: iload           13
        //  3946: lload_3        
        //  3947: lconst_0       
        //  3948: lcmp           
        //  3949: iflt            4020
        //  3952: ifne            4018
        //  3955: ifeq            4000
        //  3958: goto            3965
        //  3961: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3964: athrow         
        //  3965: dload           27
        //  3967: lload           11
        //  3969: aload           26
        //  3971: iconst_2       
        //  3972: anewarray       Ljava/lang/Object;
        //  3975: dup_x1         
        //  3976: swap           
        //  3977: iconst_1       
        //  3978: swap           
        //  3979: aastore        
        //  3980: dup_x2         
        //  3981: dup_x2         
        //  3982: pop            
        //  3983: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3986: iconst_0       
        //  3987: swap           
        //  3988: aastore        
        //  3989: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  3992: i2d            
        //  3993: ldc2_w          0.15
        //  3996: dmul           
        //  3997: dadd           
        //  3998: dstore          27
        //  4000: aload_0        
        //  4001: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4004: iconst_0       
        //  4005: anewarray       Ljava/lang/Object;
        //  4008: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4011: iconst_0       
        //  4012: anewarray       Ljava/lang/Object;
        //  4015: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  4018: iload           13
        //  4020: lload_3        
        //  4021: lconst_0       
        //  4022: lcmp           
        //  4023: ifle            4071
        //  4026: ifne            4069
        //  4029: ifeq            4067
        //  4032: goto            4039
        //  4035: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4038: athrow         
        //  4039: dload           27
        //  4041: aload_0        
        //  4042: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4045: iconst_0       
        //  4046: anewarray       Ljava/lang/Object;
        //  4049: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4052: iconst_0       
        //  4053: anewarray       Ljava/lang/Object;
        //  4056: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  4059: i2d            
        //  4060: ldc2_w          0.065
        //  4063: dmul           
        //  4064: dadd           
        //  4065: dstore          27
        //  4067: iload           25
        //  4069: iload           13
        //  4071: lload_3        
        //  4072: lconst_0       
        //  4073: lcmp           
        //  4074: ifle            4118
        //  4077: ifne            4116
        //  4080: ifne            4098
        //  4083: goto            4090
        //  4086: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4089: athrow         
        //  4090: dload           27
        //  4092: ldc2_w          0.17499999701976776
        //  4095: dadd           
        //  4096: dstore          27
        //  4098: aload_0        
        //  4099: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4102: iconst_0       
        //  4103: anewarray       Ljava/lang/Object;
        //  4106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4109: iconst_0       
        //  4110: anewarray       Ljava/lang/Object;
        //  4113: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  4116: iload           13
        //  4118: lload_3        
        //  4119: lconst_0       
        //  4120: lcmp           
        //  4121: iflt            4164
        //  4124: ifne            4162
        //  4127: ifne            4233
        //  4130: goto            4137
        //  4133: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4136: athrow         
        //  4137: aload_0        
        //  4138: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4141: iconst_0       
        //  4142: anewarray       Ljava/lang/Object;
        //  4145: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4148: iconst_0       
        //  4149: anewarray       Ljava/lang/Object;
        //  4152: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  4155: goto            4162
        //  4158: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4161: athrow         
        //  4162: iload           13
        //  4164: ifne            4202
        //  4167: ifeq            4233
        //  4170: goto            4177
        //  4173: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4176: athrow         
        //  4177: aload_0        
        //  4178: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4181: iconst_0       
        //  4182: anewarray       Ljava/lang/Object;
        //  4185: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4188: iconst_0       
        //  4189: anewarray       Ljava/lang/Object;
        //  4192: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  4195: goto            4202
        //  4198: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4201: athrow         
        //  4202: ifle            4233
        //  4205: dload           27
        //  4207: aload_0        
        //  4208: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  4211: iconst_0       
        //  4212: anewarray       Ljava/lang/Object;
        //  4215: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  4218: iconst_0       
        //  4219: anewarray       Ljava/lang/Object;
        //  4222: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  4225: i2f            
        //  4226: ldc             0.0625
        //  4228: fmul           
        //  4229: f2d            
        //  4230: dadd           
        //  4231: dstore          27
        //  4233: dload           23
        //  4235: dload           27
        //  4237: dsub           
        //  4238: dstore          29
        //  4240: dload           29
        //  4242: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  4245: dcmpl          
        //  4246: iload           13
        //  4248: ifne            4262
        //  4251: ifle            4265
        //  4254: goto            4261
        //  4257: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4260: athrow         
        //  4261: iconst_1       
        //  4262: goto            4266
        //  4265: iconst_0       
        //  4266: istore          31
        //  4268: iload           31
        //  4270: iload           13
        //  4272: lload_3        
        //  4273: lconst_0       
        //  4274: lcmp           
        //  4275: ifle            4295
        //  4278: ifne            4293
        //  4281: ifeq            4542
        //  4284: goto            4291
        //  4287: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4290: athrow         
        //  4291: iload           20
        //  4293: iload           13
        //  4295: lload_3        
        //  4296: lconst_0       
        //  4297: lcmp           
        //  4298: ifle            4318
        //  4301: ifne            4316
        //  4304: ifne            4542
        //  4307: goto            4314
        //  4310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4313: athrow         
        //  4314: iload           22
        //  4316: iload           13
        //  4318: lload_3        
        //  4319: lconst_0       
        //  4320: lcmp           
        //  4321: iflt            4378
        //  4324: ifne            4370
        //  4327: bipush          10
        //  4329: if_icmple       4542
        //  4332: goto            4339
        //  4335: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4338: athrow         
        //  4339: aload_0        
        //  4340: lload           9
        //  4342: iconst_1       
        //  4343: anewarray       Ljava/lang/Object;
        //  4346: dup_x2         
        //  4347: dup_x2         
        //  4348: pop            
        //  4349: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4352: iconst_0       
        //  4353: swap           
        //  4354: aastore        
        //  4355: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  4358: aload_0        
        //  4359: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  4362: dcmpl          
        //  4363: goto            4370
        //  4366: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4369: athrow         
        //  4370: lload_3        
        //  4371: lconst_0       
        //  4372: lcmp           
        //  4373: iflt            4494
        //  4376: iload           13
        //  4378: ifne            4494
        //  4381: ifle            4557
        //  4384: goto            4391
        //  4387: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4390: athrow         
        //  4391: aload_0        
        //  4392: new             Ljava/lang/StringBuilder;
        //  4395: dup            
        //  4396: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4399: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4402: bipush          14
        //  4404: aaload         
        //  4405: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4408: dload           23
        //  4410: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4413: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4416: bipush          13
        //  4418: aaload         
        //  4419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4422: dload           27
        //  4424: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4427: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4430: iconst_3       
        //  4431: aaload         
        //  4432: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4435: dload           29
        //  4437: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4440: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4443: lload           7
        //  4445: iconst_2       
        //  4446: anewarray       Ljava/lang/Object;
        //  4449: dup_x2         
        //  4450: dup_x2         
        //  4451: pop            
        //  4452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4455: iconst_1       
        //  4456: swap           
        //  4457: aastore        
        //  4458: dup_x1         
        //  4459: swap           
        //  4460: iconst_0       
        //  4461: swap           
        //  4462: aastore        
        //  4463: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  4466: iload           13
        //  4468: lload_3        
        //  4469: lconst_0       
        //  4470: lcmp           
        //  4471: iflt            4533
        //  4474: ifne            4531
        //  4477: goto            4484
        //  4480: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4483: athrow         
        //  4484: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  4487: goto            4494
        //  4490: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4493: athrow         
        //  4494: lload_3        
        //  4495: lconst_0       
        //  4496: lcmp           
        //  4497: ifle            4559
        //  4500: ifeq            4557
        //  4503: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  4506: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  4509: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  4512: aload_0        
        //  4513: invokedynamic   BootstrapMethod #4, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  4518: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  4523: pop            
        //  4524: goto            4531
        //  4527: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4530: athrow         
        //  4531: iload           13
        //  4533: lload_3        
        //  4534: lconst_0       
        //  4535: lcmp           
        //  4536: iflt            4559
        //  4539: ifeq            4557
        //  4542: aload_0        
        //  4543: iconst_0       
        //  4544: anewarray       Ljava/lang/Object;
        //  4547: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  4550: goto            4557
        //  4553: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4556: athrow         
        //  4557: iload           13
        //  4559: lload_3        
        //  4560: lconst_0       
        //  4561: lcmp           
        //  4562: ifle            4570
        //  4565: ifeq            8856
        //  4568: iload           15
        //  4570: goto            4577
        //  4573: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4576: athrow         
        //  4577: iload           13
        //  4579: lload_3        
        //  4580: lconst_0       
        //  4581: lcmp           
        //  4582: iflt            5006
        //  4585: ifne            5004
        //  4588: ifeq            4995
        //  4591: goto            4598
        //  4594: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4597: athrow         
        //  4598: ldc2_w          0.65
        //  4601: dstore          26
        //  4603: iload           17
        //  4605: ifeq            4616
        //  4608: dload           26
        //  4610: ldc2_w          0.15
        //  4613: dadd           
        //  4614: dstore          26
        //  4616: dload           23
        //  4618: dload           26
        //  4620: dsub           
        //  4621: dstore          28
        //  4623: dload           28
        //  4625: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  4628: dcmpl          
        //  4629: iload           13
        //  4631: ifne            4645
        //  4634: ifle            4648
        //  4637: goto            4644
        //  4640: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4643: athrow         
        //  4644: iconst_1       
        //  4645: goto            4649
        //  4648: iconst_0       
        //  4649: istore          30
        //  4651: iload           30
        //  4653: iload           13
        //  4655: lload_3        
        //  4656: lconst_0       
        //  4657: lcmp           
        //  4658: iflt            4678
        //  4661: ifne            4676
        //  4664: ifeq            4969
        //  4667: goto            4674
        //  4670: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4673: athrow         
        //  4674: iload           20
        //  4676: iload           13
        //  4678: lload_3        
        //  4679: lconst_0       
        //  4680: lcmp           
        //  4681: iflt            4701
        //  4684: ifne            4699
        //  4687: ifne            4969
        //  4690: goto            4697
        //  4693: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4696: athrow         
        //  4697: iload           19
        //  4699: iload           13
        //  4701: lload_3        
        //  4702: lconst_0       
        //  4703: lcmp           
        //  4704: ifle            4724
        //  4707: ifne            4722
        //  4710: ifne            4969
        //  4713: goto            4720
        //  4716: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4719: athrow         
        //  4720: iload           18
        //  4722: iload           13
        //  4724: lload_3        
        //  4725: lconst_0       
        //  4726: lcmp           
        //  4727: ifle            4747
        //  4730: ifne            4745
        //  4733: ifne            4969
        //  4736: goto            4743
        //  4739: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4742: athrow         
        //  4743: iload           22
        //  4745: iload           13
        //  4747: lload_3        
        //  4748: lconst_0       
        //  4749: lcmp           
        //  4750: ifle            4806
        //  4753: ifne            4798
        //  4756: iconst_5       
        //  4757: if_icmple       4969
        //  4760: goto            4767
        //  4763: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4766: athrow         
        //  4767: aload_0        
        //  4768: lload           9
        //  4770: iconst_1       
        //  4771: anewarray       Ljava/lang/Object;
        //  4774: dup_x2         
        //  4775: dup_x2         
        //  4776: pop            
        //  4777: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4780: iconst_0       
        //  4781: swap           
        //  4782: aastore        
        //  4783: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  4786: aload_0        
        //  4787: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  4790: dcmpl          
        //  4791: goto            4798
        //  4794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4797: athrow         
        //  4798: lload_3        
        //  4799: lconst_0       
        //  4800: lcmp           
        //  4801: iflt            4921
        //  4804: iload           13
        //  4806: ifne            4921
        //  4809: ifle            4984
        //  4812: goto            4819
        //  4815: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4818: athrow         
        //  4819: aload_0        
        //  4820: new             Ljava/lang/StringBuilder;
        //  4823: dup            
        //  4824: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4827: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4830: iconst_2       
        //  4831: aaload         
        //  4832: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4835: dload           23
        //  4837: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4840: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4843: bipush          15
        //  4845: aaload         
        //  4846: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4849: dload           26
        //  4851: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4854: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  4857: iconst_3       
        //  4858: aaload         
        //  4859: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4862: dload           28
        //  4864: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  4867: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4870: lload           7
        //  4872: iconst_2       
        //  4873: anewarray       Ljava/lang/Object;
        //  4876: dup_x2         
        //  4877: dup_x2         
        //  4878: pop            
        //  4879: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4882: iconst_1       
        //  4883: swap           
        //  4884: aastore        
        //  4885: dup_x1         
        //  4886: swap           
        //  4887: iconst_0       
        //  4888: swap           
        //  4889: aastore        
        //  4890: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  4893: iload           13
        //  4895: lload_3        
        //  4896: lconst_0       
        //  4897: lcmp           
        //  4898: iflt            4960
        //  4901: ifne            4958
        //  4904: goto            4911
        //  4907: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4910: athrow         
        //  4911: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  4914: goto            4921
        //  4917: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4920: athrow         
        //  4921: lload_3        
        //  4922: lconst_0       
        //  4923: lcmp           
        //  4924: iflt            4986
        //  4927: ifeq            4984
        //  4930: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  4933: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  4936: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  4939: aload_0        
        //  4940: invokedynamic   BootstrapMethod #5, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  4945: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  4950: pop            
        //  4951: goto            4958
        //  4954: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4957: athrow         
        //  4958: iload           13
        //  4960: lload_3        
        //  4961: lconst_0       
        //  4962: lcmp           
        //  4963: ifle            4986
        //  4966: ifeq            4984
        //  4969: aload_0        
        //  4970: iconst_0       
        //  4971: anewarray       Ljava/lang/Object;
        //  4974: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  4977: goto            4984
        //  4980: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4983: athrow         
        //  4984: iload           13
        //  4986: lload_3        
        //  4987: lconst_0       
        //  4988: lcmp           
        //  4989: iflt            4997
        //  4992: ifeq            8856
        //  4995: iload           16
        //  4997: goto            5004
        //  5000: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5003: athrow         
        //  5004: iload           13
        //  5006: lload_3        
        //  5007: lconst_0       
        //  5008: lcmp           
        //  5009: iflt            5636
        //  5012: ifne            5634
        //  5015: ifeq            5620
        //  5018: goto            5025
        //  5021: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5024: athrow         
        //  5025: aload_0        
        //  5026: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5029: iconst_0       
        //  5030: anewarray       Ljava/lang/Object;
        //  5033: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  5036: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  5041: checkcast       Lorg/bukkit/entity/Pig;
        //  5044: astore          26
        //  5046: aload           26
        //  5048: iload           13
        //  5050: lload_3        
        //  5051: lconst_0       
        //  5052: lcmp           
        //  5053: iflt            5073
        //  5056: ifne            5071
        //  5059: ifnull          5091
        //  5062: goto            5069
        //  5065: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5068: athrow         
        //  5069: aload           26
        //  5071: iload           13
        //  5073: ifne            5098
        //  5076: invokeinterface org/bukkit/entity/Pig.isLeashed:()Z
        //  5081: ifeq            5096
        //  5084: goto            5091
        //  5087: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5090: athrow         
        //  5091: return         
        //  5092: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5095: athrow         
        //  5096: aload           26
        //  5098: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  5101: invokeinterface org/bukkit/entity/Pig.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  5106: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  5111: ldc2_w          2.25
        //  5114: dmul           
        //  5115: ldc2_w          0.1
        //  5118: dadd           
        //  5119: dstore          27
        //  5121: aload_0        
        //  5122: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5125: iconst_0       
        //  5126: anewarray       Ljava/lang/Object;
        //  5129: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5132: iconst_0       
        //  5133: anewarray       Ljava/lang/Object;
        //  5136: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  5139: iload           13
        //  5141: lload_3        
        //  5142: lconst_0       
        //  5143: lcmp           
        //  5144: ifle            5187
        //  5147: ifne            5185
        //  5150: ifne            5256
        //  5153: goto            5160
        //  5156: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5159: athrow         
        //  5160: aload_0        
        //  5161: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5164: iconst_0       
        //  5165: anewarray       Ljava/lang/Object;
        //  5168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5171: iconst_0       
        //  5172: anewarray       Ljava/lang/Object;
        //  5175: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  5178: goto            5185
        //  5181: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5184: athrow         
        //  5185: iload           13
        //  5187: ifne            5225
        //  5190: ifeq            5256
        //  5193: goto            5200
        //  5196: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5199: athrow         
        //  5200: aload_0        
        //  5201: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5204: iconst_0       
        //  5205: anewarray       Ljava/lang/Object;
        //  5208: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5211: iconst_0       
        //  5212: anewarray       Ljava/lang/Object;
        //  5215: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  5218: goto            5225
        //  5221: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5224: athrow         
        //  5225: ifle            5256
        //  5228: dload           27
        //  5230: aload_0        
        //  5231: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5234: iconst_0       
        //  5235: anewarray       Ljava/lang/Object;
        //  5238: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5241: iconst_0       
        //  5242: anewarray       Ljava/lang/Object;
        //  5245: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  5248: i2f            
        //  5249: ldc             0.0625
        //  5251: fmul           
        //  5252: f2d            
        //  5253: dadd           
        //  5254: dstore          27
        //  5256: dload           23
        //  5258: dload           27
        //  5260: dsub           
        //  5261: dstore          29
        //  5263: dload           29
        //  5265: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  5268: dcmpl          
        //  5269: iload           13
        //  5271: ifne            5285
        //  5274: ifle            5288
        //  5277: goto            5284
        //  5280: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5283: athrow         
        //  5284: iconst_1       
        //  5285: goto            5289
        //  5288: iconst_0       
        //  5289: istore          31
        //  5291: iload           31
        //  5293: iload           13
        //  5295: lload_3        
        //  5296: lconst_0       
        //  5297: lcmp           
        //  5298: ifle            5318
        //  5301: ifne            5316
        //  5304: ifeq            5594
        //  5307: goto            5314
        //  5310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5313: athrow         
        //  5314: iload           20
        //  5316: iload           13
        //  5318: lload_3        
        //  5319: lconst_0       
        //  5320: lcmp           
        //  5321: ifle            5341
        //  5324: ifne            5339
        //  5327: ifne            5594
        //  5330: goto            5337
        //  5333: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5336: athrow         
        //  5337: iload           22
        //  5339: iload           13
        //  5341: lload_3        
        //  5342: lconst_0       
        //  5343: lcmp           
        //  5344: ifle            5373
        //  5347: ifne            5371
        //  5350: bipush          10
        //  5352: if_icmple       5594
        //  5355: goto            5362
        //  5358: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5361: athrow         
        //  5362: iload           25
        //  5364: goto            5371
        //  5367: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5370: athrow         
        //  5371: iload           13
        //  5373: lload_3        
        //  5374: lconst_0       
        //  5375: lcmp           
        //  5376: ifle            5431
        //  5379: ifne            5423
        //  5382: ifeq            5594
        //  5385: goto            5392
        //  5388: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5391: athrow         
        //  5392: aload_0        
        //  5393: lload           9
        //  5395: iconst_1       
        //  5396: anewarray       Ljava/lang/Object;
        //  5399: dup_x2         
        //  5400: dup_x2         
        //  5401: pop            
        //  5402: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5405: iconst_0       
        //  5406: swap           
        //  5407: aastore        
        //  5408: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  5411: aload_0        
        //  5412: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  5415: dcmpl          
        //  5416: goto            5423
        //  5419: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5422: athrow         
        //  5423: lload_3        
        //  5424: lconst_0       
        //  5425: lcmp           
        //  5426: ifle            5546
        //  5429: iload           13
        //  5431: ifne            5546
        //  5434: ifle            5609
        //  5437: goto            5444
        //  5440: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5443: athrow         
        //  5444: aload_0        
        //  5445: new             Ljava/lang/StringBuilder;
        //  5448: dup            
        //  5449: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5452: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  5455: iconst_4       
        //  5456: aaload         
        //  5457: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5460: dload           23
        //  5462: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5465: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  5468: bipush          13
        //  5470: aaload         
        //  5471: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5474: dload           27
        //  5476: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5479: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  5482: iconst_3       
        //  5483: aaload         
        //  5484: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5487: dload           29
        //  5489: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  5492: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5495: lload           7
        //  5497: iconst_2       
        //  5498: anewarray       Ljava/lang/Object;
        //  5501: dup_x2         
        //  5502: dup_x2         
        //  5503: pop            
        //  5504: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5507: iconst_1       
        //  5508: swap           
        //  5509: aastore        
        //  5510: dup_x1         
        //  5511: swap           
        //  5512: iconst_0       
        //  5513: swap           
        //  5514: aastore        
        //  5515: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  5518: iload           13
        //  5520: lload_3        
        //  5521: lconst_0       
        //  5522: lcmp           
        //  5523: ifle            5585
        //  5526: ifne            5583
        //  5529: goto            5536
        //  5532: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5535: athrow         
        //  5536: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  5539: goto            5546
        //  5542: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5545: athrow         
        //  5546: lload_3        
        //  5547: lconst_0       
        //  5548: lcmp           
        //  5549: ifle            5611
        //  5552: ifeq            5609
        //  5555: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  5558: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  5561: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  5564: aload_0        
        //  5565: invokedynamic   BootstrapMethod #6, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  5570: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  5575: pop            
        //  5576: goto            5583
        //  5579: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5582: athrow         
        //  5583: iload           13
        //  5585: lload_3        
        //  5586: lconst_0       
        //  5587: lcmp           
        //  5588: iflt            5611
        //  5591: ifeq            5609
        //  5594: aload_0        
        //  5595: iconst_0       
        //  5596: anewarray       Ljava/lang/Object;
        //  5599: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  5602: goto            5609
        //  5605: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5608: athrow         
        //  5609: iload           13
        //  5611: lload_3        
        //  5612: lconst_0       
        //  5613: lcmp           
        //  5614: ifle            5627
        //  5617: ifeq            8856
        //  5620: iconst_0       
        //  5621: anewarray       Ljava/lang/Object;
        //  5624: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //  5627: goto            5634
        //  5630: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5633: athrow         
        //  5634: iload           13
        //  5636: ifne            6440
        //  5639: ifeq            6426
        //  5642: goto            5649
        //  5645: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5648: athrow         
        //  5649: aload_0        
        //  5650: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5653: iconst_0       
        //  5654: anewarray       Ljava/lang/Object;
        //  5657: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  5660: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  5665: instanceof      Lorg/bukkit/entity/Strider;
        //  5668: iload           13
        //  5670: lload_3        
        //  5671: lconst_0       
        //  5672: lcmp           
        //  5673: ifle            6442
        //  5676: ifne            6440
        //  5679: goto            5686
        //  5682: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5685: athrow         
        //  5686: ifeq            6426
        //  5689: goto            5696
        //  5692: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5695: athrow         
        //  5696: aload_0        
        //  5697: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5700: iconst_0       
        //  5701: anewarray       Ljava/lang/Object;
        //  5704: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  5707: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  5712: checkcast       Lorg/bukkit/entity/Strider;
        //  5715: astore          26
        //  5717: aload           26
        //  5719: iload           13
        //  5721: lload_3        
        //  5722: lconst_0       
        //  5723: lcmp           
        //  5724: ifle            5744
        //  5727: ifne            5742
        //  5730: ifnull          5762
        //  5733: goto            5740
        //  5736: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5739: athrow         
        //  5740: aload           26
        //  5742: iload           13
        //  5744: ifne            5769
        //  5747: invokeinterface org/bukkit/entity/Strider.isLeashed:()Z
        //  5752: ifeq            5767
        //  5755: goto            5762
        //  5758: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5761: athrow         
        //  5762: return         
        //  5763: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5766: athrow         
        //  5767: aload           26
        //  5769: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  5772: invokeinterface org/bukkit/entity/Strider.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  5777: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  5782: ldc2_w          2.25
        //  5785: dmul           
        //  5786: ldc2_w          0.1
        //  5789: dadd           
        //  5790: dstore          27
        //  5792: aload           26
        //  5794: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  5797: invokeinterface org/bukkit/entity/Strider.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  5802: iload           13
        //  5804: lload_3        
        //  5805: lconst_0       
        //  5806: lcmp           
        //  5807: ifle            5878
        //  5810: ifne            5876
        //  5813: ifeq            5858
        //  5816: goto            5823
        //  5819: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5822: athrow         
        //  5823: dload           27
        //  5825: lload           11
        //  5827: aload           26
        //  5829: iconst_2       
        //  5830: anewarray       Ljava/lang/Object;
        //  5833: dup_x1         
        //  5834: swap           
        //  5835: iconst_1       
        //  5836: swap           
        //  5837: aastore        
        //  5838: dup_x2         
        //  5839: dup_x2         
        //  5840: pop            
        //  5841: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5844: iconst_0       
        //  5845: swap           
        //  5846: aastore        
        //  5847: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  5850: i2d            
        //  5851: ldc2_w          0.15
        //  5854: dmul           
        //  5855: dadd           
        //  5856: dstore          27
        //  5858: aload_0        
        //  5859: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5862: iconst_0       
        //  5863: anewarray       Ljava/lang/Object;
        //  5866: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5869: iconst_0       
        //  5870: anewarray       Ljava/lang/Object;
        //  5873: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  5876: iload           13
        //  5878: lload_3        
        //  5879: lconst_0       
        //  5880: lcmp           
        //  5881: ifle            5929
        //  5884: ifne            5927
        //  5887: ifeq            5925
        //  5890: goto            5897
        //  5893: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5896: athrow         
        //  5897: dload           27
        //  5899: aload_0        
        //  5900: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5903: iconst_0       
        //  5904: anewarray       Ljava/lang/Object;
        //  5907: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5910: iconst_0       
        //  5911: anewarray       Ljava/lang/Object;
        //  5914: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  5917: i2d            
        //  5918: ldc2_w          0.065
        //  5921: dmul           
        //  5922: dadd           
        //  5923: dstore          27
        //  5925: iload           25
        //  5927: iload           13
        //  5929: lload_3        
        //  5930: lconst_0       
        //  5931: lcmp           
        //  5932: ifle            5976
        //  5935: ifne            5974
        //  5938: ifne            5956
        //  5941: goto            5948
        //  5944: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5947: athrow         
        //  5948: dload           27
        //  5950: ldc2_w          0.17499999701976776
        //  5953: dadd           
        //  5954: dstore          27
        //  5956: aload_0        
        //  5957: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5960: iconst_0       
        //  5961: anewarray       Ljava/lang/Object;
        //  5964: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  5967: iconst_0       
        //  5968: anewarray       Ljava/lang/Object;
        //  5971: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  5974: iload           13
        //  5976: lload_3        
        //  5977: lconst_0       
        //  5978: lcmp           
        //  5979: ifle            6022
        //  5982: ifne            6020
        //  5985: ifne            6091
        //  5988: goto            5995
        //  5991: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5994: athrow         
        //  5995: aload_0        
        //  5996: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5999: iconst_0       
        //  6000: anewarray       Ljava/lang/Object;
        //  6003: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6006: iconst_0       
        //  6007: anewarray       Ljava/lang/Object;
        //  6010: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  6013: goto            6020
        //  6016: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6019: athrow         
        //  6020: iload           13
        //  6022: ifne            6060
        //  6025: ifeq            6091
        //  6028: goto            6035
        //  6031: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6034: athrow         
        //  6035: aload_0        
        //  6036: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6039: iconst_0       
        //  6040: anewarray       Ljava/lang/Object;
        //  6043: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6046: iconst_0       
        //  6047: anewarray       Ljava/lang/Object;
        //  6050: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6053: goto            6060
        //  6056: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6059: athrow         
        //  6060: ifle            6091
        //  6063: dload           27
        //  6065: aload_0        
        //  6066: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6069: iconst_0       
        //  6070: anewarray       Ljava/lang/Object;
        //  6073: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6076: iconst_0       
        //  6077: anewarray       Ljava/lang/Object;
        //  6080: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6083: i2f            
        //  6084: ldc             0.0625
        //  6086: fmul           
        //  6087: f2d            
        //  6088: dadd           
        //  6089: dstore          27
        //  6091: dload           23
        //  6093: dload           27
        //  6095: dsub           
        //  6096: dstore          29
        //  6098: dload           29
        //  6100: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  6103: dcmpl          
        //  6104: iload           13
        //  6106: ifne            6120
        //  6109: ifle            6123
        //  6112: goto            6119
        //  6115: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6118: athrow         
        //  6119: iconst_1       
        //  6120: goto            6124
        //  6123: iconst_0       
        //  6124: istore          31
        //  6126: iload           31
        //  6128: iload           13
        //  6130: lload_3        
        //  6131: lconst_0       
        //  6132: lcmp           
        //  6133: ifle            6153
        //  6136: ifne            6151
        //  6139: ifeq            6400
        //  6142: goto            6149
        //  6145: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6148: athrow         
        //  6149: iload           20
        //  6151: iload           13
        //  6153: lload_3        
        //  6154: lconst_0       
        //  6155: lcmp           
        //  6156: iflt            6176
        //  6159: ifne            6174
        //  6162: ifne            6400
        //  6165: goto            6172
        //  6168: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6171: athrow         
        //  6172: iload           22
        //  6174: iload           13
        //  6176: lload_3        
        //  6177: lconst_0       
        //  6178: lcmp           
        //  6179: ifle            6236
        //  6182: ifne            6228
        //  6185: bipush          10
        //  6187: if_icmple       6400
        //  6190: goto            6197
        //  6193: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6196: athrow         
        //  6197: aload_0        
        //  6198: lload           9
        //  6200: iconst_1       
        //  6201: anewarray       Ljava/lang/Object;
        //  6204: dup_x2         
        //  6205: dup_x2         
        //  6206: pop            
        //  6207: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6210: iconst_0       
        //  6211: swap           
        //  6212: aastore        
        //  6213: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  6216: aload_0        
        //  6217: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  6220: dcmpl          
        //  6221: goto            6228
        //  6224: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6227: athrow         
        //  6228: lload_3        
        //  6229: lconst_0       
        //  6230: lcmp           
        //  6231: iflt            6352
        //  6234: iload           13
        //  6236: ifne            6352
        //  6239: ifle            6415
        //  6242: goto            6249
        //  6245: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6248: athrow         
        //  6249: aload_0        
        //  6250: new             Ljava/lang/StringBuilder;
        //  6253: dup            
        //  6254: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6257: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  6260: bipush          10
        //  6262: aaload         
        //  6263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6266: dload           23
        //  6268: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6271: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  6274: bipush          13
        //  6276: aaload         
        //  6277: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6280: dload           27
        //  6282: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6285: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  6288: iconst_3       
        //  6289: aaload         
        //  6290: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6293: dload           29
        //  6295: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  6298: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6301: lload           7
        //  6303: iconst_2       
        //  6304: anewarray       Ljava/lang/Object;
        //  6307: dup_x2         
        //  6308: dup_x2         
        //  6309: pop            
        //  6310: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6313: iconst_1       
        //  6314: swap           
        //  6315: aastore        
        //  6316: dup_x1         
        //  6317: swap           
        //  6318: iconst_0       
        //  6319: swap           
        //  6320: aastore        
        //  6321: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  6324: iload           13
        //  6326: lload_3        
        //  6327: lconst_0       
        //  6328: lcmp           
        //  6329: ifle            6391
        //  6332: ifne            6389
        //  6335: goto            6342
        //  6338: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6341: athrow         
        //  6342: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  6345: goto            6352
        //  6348: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6351: athrow         
        //  6352: lload_3        
        //  6353: lconst_0       
        //  6354: lcmp           
        //  6355: iflt            6417
        //  6358: ifeq            6415
        //  6361: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  6364: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  6367: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  6370: aload_0        
        //  6371: invokedynamic   BootstrapMethod #7, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  6376: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  6381: pop            
        //  6382: goto            6389
        //  6385: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6388: athrow         
        //  6389: iload           13
        //  6391: lload_3        
        //  6392: lconst_0       
        //  6393: lcmp           
        //  6394: iflt            6417
        //  6397: ifeq            6415
        //  6400: aload_0        
        //  6401: iconst_0       
        //  6402: anewarray       Ljava/lang/Object;
        //  6405: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  6408: goto            6415
        //  6411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6414: athrow         
        //  6415: iload           13
        //  6417: lload_3        
        //  6418: lconst_0       
        //  6419: lcmp           
        //  6420: ifle            6433
        //  6423: ifeq            8856
        //  6426: iconst_0       
        //  6427: anewarray       Ljava/lang/Object;
        //  6430: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //  6433: goto            6440
        //  6436: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6439: athrow         
        //  6440: iload           13
        //  6442: ifne            7245
        //  6445: ifeq            7231
        //  6448: goto            6455
        //  6451: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6454: athrow         
        //  6455: aload_0        
        //  6456: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6459: iconst_0       
        //  6460: anewarray       Ljava/lang/Object;
        //  6463: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  6466: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  6471: instanceof      Lorg/bukkit/entity/Llama;
        //  6474: iload           13
        //  6476: lload_3        
        //  6477: lconst_0       
        //  6478: lcmp           
        //  6479: iflt            7247
        //  6482: ifne            7245
        //  6485: goto            6492
        //  6488: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6491: athrow         
        //  6492: ifeq            7231
        //  6495: goto            6502
        //  6498: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6501: athrow         
        //  6502: aload_0        
        //  6503: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6506: iconst_0       
        //  6507: anewarray       Ljava/lang/Object;
        //  6510: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  6513: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  6518: checkcast       Lorg/bukkit/entity/Llama;
        //  6521: astore          26
        //  6523: aload           26
        //  6525: iload           13
        //  6527: lload_3        
        //  6528: lconst_0       
        //  6529: lcmp           
        //  6530: iflt            6550
        //  6533: ifne            6548
        //  6536: ifnull          6568
        //  6539: goto            6546
        //  6542: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6545: athrow         
        //  6546: aload           26
        //  6548: iload           13
        //  6550: ifne            6575
        //  6553: invokeinterface org/bukkit/entity/Llama.isLeashed:()Z
        //  6558: ifeq            6573
        //  6561: goto            6568
        //  6564: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6567: athrow         
        //  6568: return         
        //  6569: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6572: athrow         
        //  6573: aload           26
        //  6575: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  6578: invokeinterface org/bukkit/entity/Llama.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  6583: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  6588: ldc2_w          2.25
        //  6591: dmul           
        //  6592: ldc2_w          0.1
        //  6595: dadd           
        //  6596: dstore          27
        //  6598: aload           26
        //  6600: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  6603: invokeinterface org/bukkit/entity/Llama.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  6608: iload           13
        //  6610: lload_3        
        //  6611: lconst_0       
        //  6612: lcmp           
        //  6613: iflt            6684
        //  6616: ifne            6682
        //  6619: ifeq            6664
        //  6622: goto            6629
        //  6625: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6628: athrow         
        //  6629: dload           27
        //  6631: lload           11
        //  6633: aload           26
        //  6635: iconst_2       
        //  6636: anewarray       Ljava/lang/Object;
        //  6639: dup_x1         
        //  6640: swap           
        //  6641: iconst_1       
        //  6642: swap           
        //  6643: aastore        
        //  6644: dup_x2         
        //  6645: dup_x2         
        //  6646: pop            
        //  6647: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6650: iconst_0       
        //  6651: swap           
        //  6652: aastore        
        //  6653: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  6656: i2d            
        //  6657: ldc2_w          0.15
        //  6660: dmul           
        //  6661: dadd           
        //  6662: dstore          27
        //  6664: aload_0        
        //  6665: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6668: iconst_0       
        //  6669: anewarray       Ljava/lang/Object;
        //  6672: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6675: iconst_0       
        //  6676: anewarray       Ljava/lang/Object;
        //  6679: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  6682: iload           13
        //  6684: lload_3        
        //  6685: lconst_0       
        //  6686: lcmp           
        //  6687: ifle            6735
        //  6690: ifne            6733
        //  6693: ifeq            6731
        //  6696: goto            6703
        //  6699: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6702: athrow         
        //  6703: dload           27
        //  6705: aload_0        
        //  6706: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6709: iconst_0       
        //  6710: anewarray       Ljava/lang/Object;
        //  6713: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6716: iconst_0       
        //  6717: anewarray       Ljava/lang/Object;
        //  6720: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  6723: i2d            
        //  6724: ldc2_w          0.065
        //  6727: dmul           
        //  6728: dadd           
        //  6729: dstore          27
        //  6731: iload           25
        //  6733: iload           13
        //  6735: lload_3        
        //  6736: lconst_0       
        //  6737: lcmp           
        //  6738: iflt            6782
        //  6741: ifne            6780
        //  6744: ifne            6762
        //  6747: goto            6754
        //  6750: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6753: athrow         
        //  6754: dload           27
        //  6756: ldc2_w          0.17499999701976776
        //  6759: dadd           
        //  6760: dstore          27
        //  6762: aload_0        
        //  6763: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6766: iconst_0       
        //  6767: anewarray       Ljava/lang/Object;
        //  6770: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6773: iconst_0       
        //  6774: anewarray       Ljava/lang/Object;
        //  6777: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  6780: iload           13
        //  6782: lload_3        
        //  6783: lconst_0       
        //  6784: lcmp           
        //  6785: iflt            6828
        //  6788: ifne            6826
        //  6791: ifne            6897
        //  6794: goto            6801
        //  6797: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6800: athrow         
        //  6801: aload_0        
        //  6802: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6805: iconst_0       
        //  6806: anewarray       Ljava/lang/Object;
        //  6809: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6812: iconst_0       
        //  6813: anewarray       Ljava/lang/Object;
        //  6816: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  6819: goto            6826
        //  6822: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6825: athrow         
        //  6826: iload           13
        //  6828: ifne            6866
        //  6831: ifeq            6897
        //  6834: goto            6841
        //  6837: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6840: athrow         
        //  6841: aload_0        
        //  6842: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6845: iconst_0       
        //  6846: anewarray       Ljava/lang/Object;
        //  6849: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6852: iconst_0       
        //  6853: anewarray       Ljava/lang/Object;
        //  6856: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6859: goto            6866
        //  6862: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6865: athrow         
        //  6866: ifle            6897
        //  6869: dload           27
        //  6871: aload_0        
        //  6872: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6875: iconst_0       
        //  6876: anewarray       Ljava/lang/Object;
        //  6879: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  6882: iconst_0       
        //  6883: anewarray       Ljava/lang/Object;
        //  6886: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  6889: i2f            
        //  6890: ldc             0.0625
        //  6892: fmul           
        //  6893: f2d            
        //  6894: dadd           
        //  6895: dstore          27
        //  6897: dload           23
        //  6899: dload           27
        //  6901: dsub           
        //  6902: dstore          29
        //  6904: dload           29
        //  6906: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  6909: dcmpl          
        //  6910: iload           13
        //  6912: ifne            6926
        //  6915: ifle            6929
        //  6918: goto            6925
        //  6921: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6924: athrow         
        //  6925: iconst_1       
        //  6926: goto            6930
        //  6929: iconst_0       
        //  6930: istore          31
        //  6932: iload           31
        //  6934: iload           13
        //  6936: lload_3        
        //  6937: lconst_0       
        //  6938: lcmp           
        //  6939: ifle            6959
        //  6942: ifne            6957
        //  6945: ifeq            7205
        //  6948: goto            6955
        //  6951: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6954: athrow         
        //  6955: iload           20
        //  6957: iload           13
        //  6959: lload_3        
        //  6960: lconst_0       
        //  6961: lcmp           
        //  6962: ifle            6982
        //  6965: ifne            6980
        //  6968: ifne            7205
        //  6971: goto            6978
        //  6974: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6977: athrow         
        //  6978: iload           22
        //  6980: iload           13
        //  6982: lload_3        
        //  6983: lconst_0       
        //  6984: lcmp           
        //  6985: iflt            7042
        //  6988: ifne            7034
        //  6991: bipush          10
        //  6993: if_icmple       7205
        //  6996: goto            7003
        //  6999: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7002: athrow         
        //  7003: aload_0        
        //  7004: lload           9
        //  7006: iconst_1       
        //  7007: anewarray       Ljava/lang/Object;
        //  7010: dup_x2         
        //  7011: dup_x2         
        //  7012: pop            
        //  7013: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7016: iconst_0       
        //  7017: swap           
        //  7018: aastore        
        //  7019: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  7022: aload_0        
        //  7023: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  7026: dcmpl          
        //  7027: goto            7034
        //  7030: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7033: athrow         
        //  7034: lload_3        
        //  7035: lconst_0       
        //  7036: lcmp           
        //  7037: iflt            7157
        //  7040: iload           13
        //  7042: ifne            7157
        //  7045: ifle            7220
        //  7048: goto            7055
        //  7051: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7054: athrow         
        //  7055: aload_0        
        //  7056: new             Ljava/lang/StringBuilder;
        //  7059: dup            
        //  7060: invokespecial   java/lang/StringBuilder.<init>:()V
        //  7063: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7066: iconst_1       
        //  7067: aaload         
        //  7068: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7071: dload           23
        //  7073: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7076: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7079: bipush          13
        //  7081: aaload         
        //  7082: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7085: dload           27
        //  7087: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7090: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7093: iconst_3       
        //  7094: aaload         
        //  7095: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7098: dload           29
        //  7100: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7103: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  7106: lload           7
        //  7108: iconst_2       
        //  7109: anewarray       Ljava/lang/Object;
        //  7112: dup_x2         
        //  7113: dup_x2         
        //  7114: pop            
        //  7115: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7118: iconst_1       
        //  7119: swap           
        //  7120: aastore        
        //  7121: dup_x1         
        //  7122: swap           
        //  7123: iconst_0       
        //  7124: swap           
        //  7125: aastore        
        //  7126: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  7129: iload           13
        //  7131: lload_3        
        //  7132: lconst_0       
        //  7133: lcmp           
        //  7134: ifle            7196
        //  7137: ifne            7194
        //  7140: goto            7147
        //  7143: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7146: athrow         
        //  7147: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  7150: goto            7157
        //  7153: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7156: athrow         
        //  7157: lload_3        
        //  7158: lconst_0       
        //  7159: lcmp           
        //  7160: iflt            7222
        //  7163: ifeq            7220
        //  7166: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  7169: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  7172: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  7175: aload_0        
        //  7176: invokedynamic   BootstrapMethod #8, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  7181: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  7186: pop            
        //  7187: goto            7194
        //  7190: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7193: athrow         
        //  7194: iload           13
        //  7196: lload_3        
        //  7197: lconst_0       
        //  7198: lcmp           
        //  7199: ifle            7222
        //  7202: ifeq            7220
        //  7205: aload_0        
        //  7206: iconst_0       
        //  7207: anewarray       Ljava/lang/Object;
        //  7210: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  7213: goto            7220
        //  7216: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7219: athrow         
        //  7220: iload           13
        //  7222: lload_3        
        //  7223: lconst_0       
        //  7224: lcmp           
        //  7225: iflt            7238
        //  7228: ifeq            8856
        //  7231: iconst_0       
        //  7232: anewarray       Ljava/lang/Object;
        //  7235: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //  7238: goto            7245
        //  7241: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7244: athrow         
        //  7245: iload           13
        //  7247: ifne            8050
        //  7250: ifeq            8036
        //  7253: goto            7260
        //  7256: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7259: athrow         
        //  7260: aload_0        
        //  7261: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7264: iconst_0       
        //  7265: anewarray       Ljava/lang/Object;
        //  7268: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  7271: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  7276: instanceof      Lorg/bukkit/entity/TraderLlama;
        //  7279: iload           13
        //  7281: lload_3        
        //  7282: lconst_0       
        //  7283: lcmp           
        //  7284: iflt            8058
        //  7287: ifne            8050
        //  7290: goto            7297
        //  7293: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7296: athrow         
        //  7297: ifeq            8036
        //  7300: goto            7307
        //  7303: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7306: athrow         
        //  7307: aload_0        
        //  7308: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7311: iconst_0       
        //  7312: anewarray       Ljava/lang/Object;
        //  7315: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  7318: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  7323: checkcast       Lorg/bukkit/entity/TraderLlama;
        //  7326: astore          26
        //  7328: aload           26
        //  7330: iload           13
        //  7332: lload_3        
        //  7333: lconst_0       
        //  7334: lcmp           
        //  7335: iflt            7355
        //  7338: ifne            7353
        //  7341: ifnull          7373
        //  7344: goto            7351
        //  7347: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7350: athrow         
        //  7351: aload           26
        //  7353: iload           13
        //  7355: ifne            7380
        //  7358: invokeinterface org/bukkit/entity/TraderLlama.isLeashed:()Z
        //  7363: ifeq            7378
        //  7366: goto            7373
        //  7369: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7372: athrow         
        //  7373: return         
        //  7374: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7377: athrow         
        //  7378: aload           26
        //  7380: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  7383: invokeinterface org/bukkit/entity/TraderLlama.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  7388: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  7393: ldc2_w          2.25
        //  7396: dmul           
        //  7397: ldc2_w          0.1
        //  7400: dadd           
        //  7401: dstore          27
        //  7403: aload           26
        //  7405: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  7408: invokeinterface org/bukkit/entity/TraderLlama.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  7413: iload           13
        //  7415: lload_3        
        //  7416: lconst_0       
        //  7417: lcmp           
        //  7418: ifle            7489
        //  7421: ifne            7487
        //  7424: ifeq            7469
        //  7427: goto            7434
        //  7430: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7433: athrow         
        //  7434: dload           27
        //  7436: lload           11
        //  7438: aload           26
        //  7440: iconst_2       
        //  7441: anewarray       Ljava/lang/Object;
        //  7444: dup_x1         
        //  7445: swap           
        //  7446: iconst_1       
        //  7447: swap           
        //  7448: aastore        
        //  7449: dup_x2         
        //  7450: dup_x2         
        //  7451: pop            
        //  7452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7455: iconst_0       
        //  7456: swap           
        //  7457: aastore        
        //  7458: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  7461: i2d            
        //  7462: ldc2_w          0.15
        //  7465: dmul           
        //  7466: dadd           
        //  7467: dstore          27
        //  7469: aload_0        
        //  7470: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7473: iconst_0       
        //  7474: anewarray       Ljava/lang/Object;
        //  7477: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7480: iconst_0       
        //  7481: anewarray       Ljava/lang/Object;
        //  7484: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  7487: iload           13
        //  7489: lload_3        
        //  7490: lconst_0       
        //  7491: lcmp           
        //  7492: ifle            7540
        //  7495: ifne            7538
        //  7498: ifeq            7536
        //  7501: goto            7508
        //  7504: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7507: athrow         
        //  7508: dload           27
        //  7510: aload_0        
        //  7511: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7514: iconst_0       
        //  7515: anewarray       Ljava/lang/Object;
        //  7518: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7521: iconst_0       
        //  7522: anewarray       Ljava/lang/Object;
        //  7525: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  7528: i2d            
        //  7529: ldc2_w          0.065
        //  7532: dmul           
        //  7533: dadd           
        //  7534: dstore          27
        //  7536: iload           25
        //  7538: iload           13
        //  7540: lload_3        
        //  7541: lconst_0       
        //  7542: lcmp           
        //  7543: iflt            7587
        //  7546: ifne            7585
        //  7549: ifne            7567
        //  7552: goto            7559
        //  7555: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7558: athrow         
        //  7559: dload           27
        //  7561: ldc2_w          0.17499999701976776
        //  7564: dadd           
        //  7565: dstore          27
        //  7567: aload_0        
        //  7568: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7571: iconst_0       
        //  7572: anewarray       Ljava/lang/Object;
        //  7575: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7578: iconst_0       
        //  7579: anewarray       Ljava/lang/Object;
        //  7582: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  7585: iload           13
        //  7587: lload_3        
        //  7588: lconst_0       
        //  7589: lcmp           
        //  7590: ifle            7633
        //  7593: ifne            7631
        //  7596: ifne            7702
        //  7599: goto            7606
        //  7602: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7605: athrow         
        //  7606: aload_0        
        //  7607: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7610: iconst_0       
        //  7611: anewarray       Ljava/lang/Object;
        //  7614: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7617: iconst_0       
        //  7618: anewarray       Ljava/lang/Object;
        //  7621: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  7624: goto            7631
        //  7627: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7630: athrow         
        //  7631: iload           13
        //  7633: ifne            7671
        //  7636: ifeq            7702
        //  7639: goto            7646
        //  7642: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7645: athrow         
        //  7646: aload_0        
        //  7647: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7650: iconst_0       
        //  7651: anewarray       Ljava/lang/Object;
        //  7654: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7657: iconst_0       
        //  7658: anewarray       Ljava/lang/Object;
        //  7661: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  7664: goto            7671
        //  7667: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7670: athrow         
        //  7671: ifle            7702
        //  7674: dload           27
        //  7676: aload_0        
        //  7677: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7680: iconst_0       
        //  7681: anewarray       Ljava/lang/Object;
        //  7684: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  7687: iconst_0       
        //  7688: anewarray       Ljava/lang/Object;
        //  7691: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  7694: i2f            
        //  7695: ldc             0.0625
        //  7697: fmul           
        //  7698: f2d            
        //  7699: dadd           
        //  7700: dstore          27
        //  7702: dload           23
        //  7704: dload           27
        //  7706: dsub           
        //  7707: dstore          29
        //  7709: dload           29
        //  7711: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  7714: dcmpl          
        //  7715: iload           13
        //  7717: ifne            7731
        //  7720: ifle            7734
        //  7723: goto            7730
        //  7726: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7729: athrow         
        //  7730: iconst_1       
        //  7731: goto            7735
        //  7734: iconst_0       
        //  7735: istore          31
        //  7737: iload           31
        //  7739: iload           13
        //  7741: lload_3        
        //  7742: lconst_0       
        //  7743: lcmp           
        //  7744: iflt            7764
        //  7747: ifne            7762
        //  7750: ifeq            8010
        //  7753: goto            7760
        //  7756: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7759: athrow         
        //  7760: iload           20
        //  7762: iload           13
        //  7764: lload_3        
        //  7765: lconst_0       
        //  7766: lcmp           
        //  7767: iflt            7787
        //  7770: ifne            7785
        //  7773: ifne            8010
        //  7776: goto            7783
        //  7779: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7782: athrow         
        //  7783: iload           22
        //  7785: iload           13
        //  7787: lload_3        
        //  7788: lconst_0       
        //  7789: lcmp           
        //  7790: ifle            7847
        //  7793: ifne            7839
        //  7796: bipush          10
        //  7798: if_icmple       8010
        //  7801: goto            7808
        //  7804: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7807: athrow         
        //  7808: aload_0        
        //  7809: lload           9
        //  7811: iconst_1       
        //  7812: anewarray       Ljava/lang/Object;
        //  7815: dup_x2         
        //  7816: dup_x2         
        //  7817: pop            
        //  7818: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7821: iconst_0       
        //  7822: swap           
        //  7823: aastore        
        //  7824: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  7827: aload_0        
        //  7828: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  7831: dcmpl          
        //  7832: goto            7839
        //  7835: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7838: athrow         
        //  7839: lload_3        
        //  7840: lconst_0       
        //  7841: lcmp           
        //  7842: iflt            7962
        //  7845: iload           13
        //  7847: ifne            7962
        //  7850: ifle            8025
        //  7853: goto            7860
        //  7856: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7859: athrow         
        //  7860: aload_0        
        //  7861: new             Ljava/lang/StringBuilder;
        //  7864: dup            
        //  7865: invokespecial   java/lang/StringBuilder.<init>:()V
        //  7868: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7871: iconst_5       
        //  7872: aaload         
        //  7873: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7876: dload           23
        //  7878: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7881: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7884: bipush          13
        //  7886: aaload         
        //  7887: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7890: dload           27
        //  7892: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7895: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  7898: iconst_3       
        //  7899: aaload         
        //  7900: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  7903: dload           29
        //  7905: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  7908: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  7911: lload           7
        //  7913: iconst_2       
        //  7914: anewarray       Ljava/lang/Object;
        //  7917: dup_x2         
        //  7918: dup_x2         
        //  7919: pop            
        //  7920: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7923: iconst_1       
        //  7924: swap           
        //  7925: aastore        
        //  7926: dup_x1         
        //  7927: swap           
        //  7928: iconst_0       
        //  7929: swap           
        //  7930: aastore        
        //  7931: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  7934: iload           13
        //  7936: lload_3        
        //  7937: lconst_0       
        //  7938: lcmp           
        //  7939: ifle            8001
        //  7942: ifne            7999
        //  7945: goto            7952
        //  7948: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7951: athrow         
        //  7952: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  7955: goto            7962
        //  7958: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7961: athrow         
        //  7962: lload_3        
        //  7963: lconst_0       
        //  7964: lcmp           
        //  7965: iflt            8027
        //  7968: ifeq            8025
        //  7971: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  7974: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  7977: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  7980: aload_0        
        //  7981: invokedynamic   BootstrapMethod #9, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  7986: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  7991: pop            
        //  7992: goto            7999
        //  7995: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7998: athrow         
        //  7999: iload           13
        //  8001: lload_3        
        //  8002: lconst_0       
        //  8003: lcmp           
        //  8004: iflt            8027
        //  8007: ifeq            8025
        //  8010: aload_0        
        //  8011: iconst_0       
        //  8012: anewarray       Ljava/lang/Object;
        //  8015: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  8018: goto            8025
        //  8021: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8024: athrow         
        //  8025: iload           13
        //  8027: lload_3        
        //  8028: lconst_0       
        //  8029: lcmp           
        //  8030: iflt            8043
        //  8033: ifeq            8856
        //  8036: iconst_0       
        //  8037: anewarray       Ljava/lang/Object;
        //  8040: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_C:([Ljava/lang/Object;)Z
        //  8043: goto            8050
        //  8046: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8049: athrow         
        //  8050: lload_3        
        //  8051: lconst_0       
        //  8052: lcmp           
        //  8053: ifle            8109
        //  8056: iload           13
        //  8058: ifne            8109
        //  8061: ifeq            8856
        //  8064: goto            8071
        //  8067: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8070: athrow         
        //  8071: aload_0        
        //  8072: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8075: iconst_0       
        //  8076: anewarray       Ljava/lang/Object;
        //  8079: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  8082: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  8087: iload           13
        //  8089: ifne            8135
        //  8092: goto            8099
        //  8095: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8098: athrow         
        //  8099: instanceof      Lorg/bukkit/entity/Camel;
        //  8102: goto            8109
        //  8105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8108: athrow         
        //  8109: ifeq            8856
        //  8112: aload_0        
        //  8113: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8116: iconst_0       
        //  8117: anewarray       Ljava/lang/Object;
        //  8120: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  8123: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //  8128: goto            8135
        //  8131: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8134: athrow         
        //  8135: checkcast       Lorg/bukkit/entity/Camel;
        //  8138: astore          26
        //  8140: aload           26
        //  8142: iload           13
        //  8144: lload_3        
        //  8145: lconst_0       
        //  8146: lcmp           
        //  8147: ifle            8167
        //  8150: ifne            8165
        //  8153: ifnull          8185
        //  8156: goto            8163
        //  8159: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8162: athrow         
        //  8163: aload           26
        //  8165: iload           13
        //  8167: ifne            8192
        //  8170: invokeinterface org/bukkit/entity/Camel.isLeashed:()Z
        //  8175: ifeq            8190
        //  8178: goto            8185
        //  8181: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8184: athrow         
        //  8185: return         
        //  8186: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8189: athrow         
        //  8190: aload           26
        //  8192: getstatic       org/bukkit/attribute/Attribute.GENERIC_MOVEMENT_SPEED:Lorg/bukkit/attribute/Attribute;
        //  8195: invokeinterface org/bukkit/entity/Camel.getAttribute:(Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance;
        //  8200: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue:()D
        //  8205: ldc2_w          2.25
        //  8208: dmul           
        //  8209: ldc2_w          0.25
        //  8212: dadd           
        //  8213: dstore          27
        //  8215: aload           26
        //  8217: getstatic       org/bukkit/potion/PotionEffectType.SPEED:Lorg/bukkit/potion/PotionEffectType;
        //  8220: invokeinterface org/bukkit/entity/Camel.hasPotionEffect:(Lorg/bukkit/potion/PotionEffectType;)Z
        //  8225: iload           13
        //  8227: lload_3        
        //  8228: lconst_0       
        //  8229: lcmp           
        //  8230: iflt            8301
        //  8233: ifne            8299
        //  8236: ifeq            8281
        //  8239: goto            8246
        //  8242: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8245: athrow         
        //  8246: dload           27
        //  8248: lload           11
        //  8250: aload           26
        //  8252: iconst_2       
        //  8253: anewarray       Ljava/lang/Object;
        //  8256: dup_x1         
        //  8257: swap           
        //  8258: iconst_1       
        //  8259: swap           
        //  8260: aastore        
        //  8261: dup_x2         
        //  8262: dup_x2         
        //  8263: pop            
        //  8264: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8267: iconst_0       
        //  8268: swap           
        //  8269: aastore        
        //  8270: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_u:([Ljava/lang/Object;)I
        //  8273: i2d            
        //  8274: ldc2_w          0.15
        //  8277: dmul           
        //  8278: dadd           
        //  8279: dstore          27
        //  8281: aload_0        
        //  8282: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8285: iconst_0       
        //  8286: anewarray       Ljava/lang/Object;
        //  8289: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8292: iconst_0       
        //  8293: anewarray       Ljava/lang/Object;
        //  8296: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  8299: iload           13
        //  8301: lload_3        
        //  8302: lconst_0       
        //  8303: lcmp           
        //  8304: iflt            8352
        //  8307: ifne            8350
        //  8310: ifeq            8348
        //  8313: goto            8320
        //  8316: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8319: athrow         
        //  8320: dload           27
        //  8322: aload_0        
        //  8323: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8326: iconst_0       
        //  8327: anewarray       Ljava/lang/Object;
        //  8330: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8333: iconst_0       
        //  8334: anewarray       Ljava/lang/Object;
        //  8337: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_C:([Ljava/lang/Object;)I
        //  8340: i2d            
        //  8341: ldc2_w          0.065
        //  8344: dmul           
        //  8345: dadd           
        //  8346: dstore          27
        //  8348: iload           25
        //  8350: iload           13
        //  8352: lload_3        
        //  8353: lconst_0       
        //  8354: lcmp           
        //  8355: iflt            8399
        //  8358: ifne            8397
        //  8361: ifne            8379
        //  8364: goto            8371
        //  8367: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8370: athrow         
        //  8371: dload           27
        //  8373: ldc2_w          0.17499999701976776
        //  8376: dadd           
        //  8377: dstore          27
        //  8379: aload_0        
        //  8380: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8383: iconst_0       
        //  8384: anewarray       Ljava/lang/Object;
        //  8387: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8390: iconst_0       
        //  8391: anewarray       Ljava/lang/Object;
        //  8394: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)Z
        //  8397: iload           13
        //  8399: ifne            8527
        //  8402: ifne            8520
        //  8405: goto            8412
        //  8408: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8411: athrow         
        //  8412: aload_0        
        //  8413: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8416: iconst_0       
        //  8417: anewarray       Ljava/lang/Object;
        //  8420: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8423: iconst_0       
        //  8424: anewarray       Ljava/lang/Object;
        //  8427: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_v:([Ljava/lang/Object;)Z
        //  8430: iload           13
        //  8432: ifne            8527
        //  8435: goto            8442
        //  8438: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8441: athrow         
        //  8442: ifeq            8520
        //  8445: goto            8452
        //  8448: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8451: athrow         
        //  8452: aload_0        
        //  8453: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8456: iconst_0       
        //  8457: anewarray       Ljava/lang/Object;
        //  8460: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8463: iconst_0       
        //  8464: anewarray       Ljava/lang/Object;
        //  8467: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  8470: iload           13
        //  8472: ifne            8527
        //  8475: goto            8482
        //  8478: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8481: athrow         
        //  8482: ifle            8520
        //  8485: goto            8492
        //  8488: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8491: athrow         
        //  8492: dload           27
        //  8494: aload_0        
        //  8495: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  8498: iconst_0       
        //  8499: anewarray       Ljava/lang/Object;
        //  8502: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  8505: iconst_0       
        //  8506: anewarray       Ljava/lang/Object;
        //  8509: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)I
        //  8512: i2f            
        //  8513: ldc             0.0625
        //  8515: fmul           
        //  8516: f2d            
        //  8517: dadd           
        //  8518: dstore          27
        //  8520: aload           26
        //  8522: invokeinterface org/bukkit/entity/Camel.isDashing:()Z
        //  8527: ifeq            8538
        //  8530: dload           27
        //  8532: ldc2_w          0.25
        //  8535: dadd           
        //  8536: dstore          27
        //  8538: dload           23
        //  8540: dload           27
        //  8542: dsub           
        //  8543: dstore          29
        //  8545: dload           29
        //  8547: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iU:D
        //  8550: dcmpl          
        //  8551: iload           13
        //  8553: ifne            8567
        //  8556: ifle            8570
        //  8559: goto            8566
        //  8562: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8565: athrow         
        //  8566: iconst_1       
        //  8567: goto            8571
        //  8570: iconst_0       
        //  8571: istore          31
        //  8573: iload           31
        //  8575: iload           13
        //  8577: lload_3        
        //  8578: lconst_0       
        //  8579: lcmp           
        //  8580: ifle            8600
        //  8583: ifne            8598
        //  8586: ifeq            8841
        //  8589: goto            8596
        //  8592: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8595: athrow         
        //  8596: iload           20
        //  8598: iload           13
        //  8600: lload_3        
        //  8601: lconst_0       
        //  8602: lcmp           
        //  8603: iflt            8623
        //  8606: ifne            8621
        //  8609: ifne            8841
        //  8612: goto            8619
        //  8615: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8618: athrow         
        //  8619: iload           22
        //  8621: iload           13
        //  8623: lload_3        
        //  8624: lconst_0       
        //  8625: lcmp           
        //  8626: ifle            8683
        //  8629: ifne            8675
        //  8632: bipush          10
        //  8634: if_icmple       8841
        //  8637: goto            8644
        //  8640: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8643: athrow         
        //  8644: aload_0        
        //  8645: lload           9
        //  8647: iconst_1       
        //  8648: anewarray       Ljava/lang/Object;
        //  8651: dup_x2         
        //  8652: dup_x2         
        //  8653: pop            
        //  8654: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8657: iconst_0       
        //  8658: swap           
        //  8659: aastore        
        //  8660: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  8663: aload_0        
        //  8664: getfield        me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_A:D
        //  8667: dcmpl          
        //  8668: goto            8675
        //  8671: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8674: athrow         
        //  8675: lload_3        
        //  8676: lconst_0       
        //  8677: lcmp           
        //  8678: iflt            8799
        //  8681: iload           13
        //  8683: ifne            8799
        //  8686: ifle            8856
        //  8689: goto            8696
        //  8692: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8695: athrow         
        //  8696: aload_0        
        //  8697: new             Ljava/lang/StringBuilder;
        //  8700: dup            
        //  8701: invokespecial   java/lang/StringBuilder.<init>:()V
        //  8704: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  8707: bipush          12
        //  8709: aaload         
        //  8710: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  8713: dload           23
        //  8715: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  8718: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  8721: bipush          13
        //  8723: aaload         
        //  8724: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  8727: dload           27
        //  8729: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  8732: getstatic       me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.b:[Ljava/lang/String;
        //  8735: iconst_3       
        //  8736: aaload         
        //  8737: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  8740: dload           29
        //  8742: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  8745: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  8748: lload           7
        //  8750: iconst_2       
        //  8751: anewarray       Ljava/lang/Object;
        //  8754: dup_x2         
        //  8755: dup_x2         
        //  8756: pop            
        //  8757: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8760: iconst_1       
        //  8761: swap           
        //  8762: aastore        
        //  8763: dup_x1         
        //  8764: swap           
        //  8765: iconst_0       
        //  8766: swap           
        //  8767: aastore        
        //  8768: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  8771: iload           13
        //  8773: lload_3        
        //  8774: lconst_0       
        //  8775: lcmp           
        //  8776: ifle            8838
        //  8779: ifne            8830
        //  8782: goto            8789
        //  8785: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8788: athrow         
        //  8789: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_R:Z
        //  8792: goto            8799
        //  8795: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8798: athrow         
        //  8799: ifeq            8856
        //  8802: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  8805: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  8808: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  8811: aload_0        
        //  8812: invokedynamic   BootstrapMethod #10, run:(Lme/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA;)Ljava/lang/Runnable;
        //  8817: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  8822: pop            
        //  8823: goto            8830
        //  8826: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8829: athrow         
        //  8830: lload_3        
        //  8831: lconst_0       
        //  8832: lcmp           
        //  8833: iflt            8849
        //  8836: iload           13
        //  8838: ifeq            8856
        //  8841: aload_0        
        //  8842: iconst_0       
        //  8843: anewarray       Ljava/lang/Object;
        //  8846: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  8849: goto            8856
        //  8852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/entityspeed/EntitySpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8855: athrow         
        //  8856: return         
        //    StackMapTable: 03 4C FF 00 54 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 49 07 00 1A 43 01 4A 07 00 1A 03 00 52 01 FF 00 4A 00 0C 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 0F 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 20 00 10 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 00 02 01 01 45 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 0E 00 11 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 00 01 07 00 1A 03 00 51 01 FF 00 38 00 13 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 01 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 00 01 07 00 1A 03 41 07 00 55 55 07 00 1A 03 49 07 00 1A 43 07 00 55 47 07 00 1A 43 01 02 00 41 07 00 55 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 55 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 59 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 00 01 07 00 1A 03 41 07 01 0B FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 00 02 07 01 0B 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 0B FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 0B 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 58 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 00 01 07 00 1A 03 41 07 01 17 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 00 02 07 01 17 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 17 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 17 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 58 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 00 01 07 00 1A 03 41 07 01 21 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 00 02 07 01 21 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 21 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 21 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 57 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 00 01 07 00 1A 03 41 07 01 2B FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 00 02 07 01 2B 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 2B FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 2B 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 58 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 41 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 4E 07 00 1A 03 FC 00 11 03 FF 00 17 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 02 01 01 4F 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 57 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 F8 00 08 41 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 4E 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 00 01 07 00 1A 03 41 07 00 59 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 00 02 07 00 59 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 00 59 FF 00 39 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 00 01 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 01 00 02 01 01 50 07 00 1A 03 44 07 00 1A 43 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 01 00 02 01 01 4E 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 00 59 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 57 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 00 01 07 00 1A 03 41 07 01 46 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 00 02 07 01 46 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 46 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 46 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 58 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 00 01 07 00 1A 03 41 07 01 52 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 00 02 07 01 52 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 52 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 52 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 57 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 01 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 60 07 00 1A 43 01 45 07 00 1A 03 FF 00 27 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 00 01 07 00 1A 03 41 07 01 5C FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 00 02 07 01 5C 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 5C FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 00 02 01 01 4E 07 00 1A 03 54 07 00 1A 43 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 00 02 01 01 48 07 00 1A 03 54 07 00 1A 43 01 1E FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 5C 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 57 07 00 1A 03 45 07 00 1A 43 01 60 07 00 1A 03 41 01 08 4A 07 00 1A 03 41 01 FF 00 08 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 00 46 01 42 07 00 1A 43 01 FF 00 07 00 14 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 00 02 01 01 48 07 00 1A 03 57 07 00 1A 43 07 01 66 45 07 00 1A 43 01 55 07 00 1A 43 07 01 66 FF 00 17 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 00 01 07 00 1A 03 41 07 01 68 FF 00 01 00 15 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 00 02 07 01 68 01 4D 07 00 1A 03 40 07 00 1A 03 41 07 01 68 FF 00 31 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 00 01 07 00 1A 03 22 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 00 02 01 01 4E 07 00 1A 03 1B 41 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 00 02 01 01 4E 07 00 1A 03 07 51 01 FF 00 01 00 16 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 00 02 01 01 48 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 59 07 00 1A 43 01 45 07 00 1A 03 1B 46 01 0A FF 00 17 00 17 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 03 00 01 07 00 1A 03 40 01 02 40 01 FF 00 14 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 03 01 00 01 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 03 01 00 02 01 01 4E 07 00 1A 03 41 01 FF 00 01 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 03 01 00 02 01 01 50 07 00 1A 03 5A 07 00 1A 43 01 FF 00 07 00 18 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 01 01 01 01 01 01 01 01 01 03 01 07 01 68 03 03 01 00 02 01 01 48 07 00 1A 03 F7 00 58 07 00 1A 03 45 07 00 1A 43 01 5A 07 00 1A 03 47 01 02 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     95     98     102    Ljava/lang/RuntimeException;
        //  102    110    113    117    Ljava/lang/RuntimeException;
        //  181    215    218    222    Ljava/lang/RuntimeException;
        //  210    223    226    230    Ljava/lang/RuntimeException;
        //  236    270    273    277    Ljava/lang/RuntimeException;
        //  265    278    281    285    Ljava/lang/RuntimeException;
        //  291    325    328    332    Ljava/lang/RuntimeException;
        //  320    333    336    340    Ljava/lang/RuntimeException;
        //  346    380    383    387    Ljava/lang/RuntimeException;
        //  375    388    391    395    Ljava/lang/RuntimeException;
        //  401    435    438    442    Ljava/lang/RuntimeException;
        //  430    443    446    450    Ljava/lang/RuntimeException;
        //  456    466    469    473    Ljava/lang/RuntimeException;
        //  514    546    549    553    Ljava/lang/RuntimeException;
        //  560    576    579    583    Ljava/lang/RuntimeException;
        //  604    620    623    627    Ljava/lang/RuntimeException;
        //  629    648    651    655    Ljava/lang/RuntimeException;
        //  645    662    665    669    Ljava/lang/RuntimeException;
        //  655    674    677    681    Ljava/lang/RuntimeException;
        //  710    734    737    741    Ljava/lang/RuntimeException;
        //  794    808    811    815    Ljava/lang/RuntimeException;
        //  845    859    862    866    Ljava/lang/RuntimeException;
        //  892    906    909    913    Ljava/lang/RuntimeException;
        //  903    931    934    938    Ljava/lang/RuntimeException;
        //  938    946    949    953    Ljava/lang/RuntimeException;
        //  943    971    974    978    Ljava/lang/RuntimeException;
        //  1016   1030   1033   1037   Ljava/lang/RuntimeException;
        //  1044   1060   1063   1067   Ljava/lang/RuntimeException;
        //  1069   1083   1086   1090   Ljava/lang/RuntimeException;
        //  1092   1108   1111   1115   Ljava/lang/RuntimeException;
        //  1103   1139   1142   1146   Ljava/lang/RuntimeException;
        //  1146   1160   1163   1167   Ljava/lang/RuntimeException;
        //  1157   1254   1257   1261   Ljava/lang/RuntimeException;
        //  1167   1264   1267   1271   Ljava/lang/RuntimeException;
        //  1271   1301   1304   1308   Ljava/lang/RuntimeException;
        //  1308   1327   1330   1334   Ljava/lang/RuntimeException;
        //  1334   1352   1355   1359   Ljava/lang/RuntimeException;
        //  1359   1367   1370   1374   Ljava/lang/RuntimeException;
        //  1364   1404   1407   1411   Ljava/lang/RuntimeException;
        //  1374   1414   1417   1421   Ljava/lang/RuntimeException;
        //  1442   1458   1461   1465   Ljava/lang/RuntimeException;
        //  1467   1480   1483   1487   Ljava/lang/RuntimeException;
        //  1472   1488   1488   1492   Ljava/lang/RuntimeException;
        //  1517   1541   1544   1548   Ljava/lang/RuntimeException;
        //  1601   1615   1618   1622   Ljava/lang/RuntimeException;
        //  1652   1666   1669   1673   Ljava/lang/RuntimeException;
        //  1699   1713   1716   1720   Ljava/lang/RuntimeException;
        //  1710   1738   1741   1745   Ljava/lang/RuntimeException;
        //  1745   1753   1756   1760   Ljava/lang/RuntimeException;
        //  1750   1778   1781   1785   Ljava/lang/RuntimeException;
        //  1823   1837   1840   1844   Ljava/lang/RuntimeException;
        //  1851   1867   1870   1874   Ljava/lang/RuntimeException;
        //  1876   1890   1893   1897   Ljava/lang/RuntimeException;
        //  1899   1915   1918   1922   Ljava/lang/RuntimeException;
        //  1910   1946   1949   1953   Ljava/lang/RuntimeException;
        //  1953   1967   1970   1974   Ljava/lang/RuntimeException;
        //  1964   2060   2063   2067   Ljava/lang/RuntimeException;
        //  1974   2070   2073   2077   Ljava/lang/RuntimeException;
        //  2077   2107   2110   2114   Ljava/lang/RuntimeException;
        //  2114   2133   2136   2140   Ljava/lang/RuntimeException;
        //  2140   2158   2161   2165   Ljava/lang/RuntimeException;
        //  2165   2173   2176   2180   Ljava/lang/RuntimeException;
        //  2170   2210   2213   2217   Ljava/lang/RuntimeException;
        //  2180   2220   2223   2227   Ljava/lang/RuntimeException;
        //  2248   2264   2267   2271   Ljava/lang/RuntimeException;
        //  2273   2286   2289   2293   Ljava/lang/RuntimeException;
        //  2278   2294   2294   2298   Ljava/lang/RuntimeException;
        //  2323   2347   2350   2354   Ljava/lang/RuntimeException;
        //  2407   2421   2424   2428   Ljava/lang/RuntimeException;
        //  2458   2472   2475   2479   Ljava/lang/RuntimeException;
        //  2505   2519   2522   2526   Ljava/lang/RuntimeException;
        //  2516   2544   2547   2551   Ljava/lang/RuntimeException;
        //  2551   2559   2562   2566   Ljava/lang/RuntimeException;
        //  2556   2584   2587   2591   Ljava/lang/RuntimeException;
        //  2629   2643   2646   2650   Ljava/lang/RuntimeException;
        //  2657   2673   2676   2680   Ljava/lang/RuntimeException;
        //  2682   2696   2699   2703   Ljava/lang/RuntimeException;
        //  2705   2721   2724   2728   Ljava/lang/RuntimeException;
        //  2716   2752   2755   2759   Ljava/lang/RuntimeException;
        //  2759   2773   2776   2780   Ljava/lang/RuntimeException;
        //  2770   2866   2869   2873   Ljava/lang/RuntimeException;
        //  2780   2876   2879   2883   Ljava/lang/RuntimeException;
        //  2883   2913   2916   2920   Ljava/lang/RuntimeException;
        //  2920   2939   2942   2946   Ljava/lang/RuntimeException;
        //  2946   2964   2967   2971   Ljava/lang/RuntimeException;
        //  2971   2979   2982   2986   Ljava/lang/RuntimeException;
        //  2976   3016   3019   3023   Ljava/lang/RuntimeException;
        //  2986   3026   3029   3033   Ljava/lang/RuntimeException;
        //  3054   3070   3073   3077   Ljava/lang/RuntimeException;
        //  3079   3092   3095   3099   Ljava/lang/RuntimeException;
        //  3084   3100   3100   3104   Ljava/lang/RuntimeException;
        //  3129   3153   3156   3160   Ljava/lang/RuntimeException;
        //  3213   3227   3230   3234   Ljava/lang/RuntimeException;
        //  3264   3278   3281   3285   Ljava/lang/RuntimeException;
        //  3311   3325   3328   3332   Ljava/lang/RuntimeException;
        //  3322   3350   3353   3357   Ljava/lang/RuntimeException;
        //  3357   3365   3368   3372   Ljava/lang/RuntimeException;
        //  3362   3390   3393   3397   Ljava/lang/RuntimeException;
        //  3435   3449   3452   3456   Ljava/lang/RuntimeException;
        //  3463   3479   3482   3486   Ljava/lang/RuntimeException;
        //  3488   3502   3505   3509   Ljava/lang/RuntimeException;
        //  3511   3527   3530   3534   Ljava/lang/RuntimeException;
        //  3522   3558   3561   3565   Ljava/lang/RuntimeException;
        //  3565   3579   3582   3586   Ljava/lang/RuntimeException;
        //  3576   3671   3674   3678   Ljava/lang/RuntimeException;
        //  3586   3681   3684   3688   Ljava/lang/RuntimeException;
        //  3688   3718   3721   3725   Ljava/lang/RuntimeException;
        //  3725   3744   3747   3751   Ljava/lang/RuntimeException;
        //  3751   3769   3772   3776   Ljava/lang/RuntimeException;
        //  3776   3784   3787   3791   Ljava/lang/RuntimeException;
        //  3781   3821   3824   3828   Ljava/lang/RuntimeException;
        //  3791   3831   3834   3838   Ljava/lang/RuntimeException;
        //  3859   3875   3878   3882   Ljava/lang/RuntimeException;
        //  3884   3897   3900   3904   Ljava/lang/RuntimeException;
        //  3889   3905   3905   3909   Ljava/lang/RuntimeException;
        //  3934   3958   3961   3965   Ljava/lang/RuntimeException;
        //  4018   4032   4035   4039   Ljava/lang/RuntimeException;
        //  4069   4083   4086   4090   Ljava/lang/RuntimeException;
        //  4116   4130   4133   4137   Ljava/lang/RuntimeException;
        //  4127   4155   4158   4162   Ljava/lang/RuntimeException;
        //  4162   4170   4173   4177   Ljava/lang/RuntimeException;
        //  4167   4195   4198   4202   Ljava/lang/RuntimeException;
        //  4240   4254   4257   4261   Ljava/lang/RuntimeException;
        //  4268   4284   4287   4291   Ljava/lang/RuntimeException;
        //  4293   4307   4310   4314   Ljava/lang/RuntimeException;
        //  4316   4332   4335   4339   Ljava/lang/RuntimeException;
        //  4327   4363   4366   4370   Ljava/lang/RuntimeException;
        //  4370   4384   4387   4391   Ljava/lang/RuntimeException;
        //  4381   4477   4480   4484   Ljava/lang/RuntimeException;
        //  4391   4487   4490   4494   Ljava/lang/RuntimeException;
        //  4494   4524   4527   4531   Ljava/lang/RuntimeException;
        //  4531   4550   4553   4557   Ljava/lang/RuntimeException;
        //  4557   4570   4573   4577   Ljava/lang/RuntimeException;
        //  4577   4591   4594   4598   Ljava/lang/RuntimeException;
        //  4623   4637   4640   4644   Ljava/lang/RuntimeException;
        //  4651   4667   4670   4674   Ljava/lang/RuntimeException;
        //  4676   4690   4693   4697   Ljava/lang/RuntimeException;
        //  4699   4713   4716   4720   Ljava/lang/RuntimeException;
        //  4722   4736   4739   4743   Ljava/lang/RuntimeException;
        //  4745   4760   4763   4767   Ljava/lang/RuntimeException;
        //  4756   4791   4794   4798   Ljava/lang/RuntimeException;
        //  4798   4812   4815   4819   Ljava/lang/RuntimeException;
        //  4809   4904   4907   4911   Ljava/lang/RuntimeException;
        //  4819   4914   4917   4921   Ljava/lang/RuntimeException;
        //  4921   4951   4954   4958   Ljava/lang/RuntimeException;
        //  4958   4977   4980   4984   Ljava/lang/RuntimeException;
        //  4984   4997   5000   5004   Ljava/lang/RuntimeException;
        //  5004   5018   5021   5025   Ljava/lang/RuntimeException;
        //  5046   5062   5065   5069   Ljava/lang/RuntimeException;
        //  5071   5084   5087   5091   Ljava/lang/RuntimeException;
        //  5076   5092   5092   5096   Ljava/lang/RuntimeException;
        //  5121   5153   5156   5160   Ljava/lang/RuntimeException;
        //  5150   5178   5181   5185   Ljava/lang/RuntimeException;
        //  5185   5193   5196   5200   Ljava/lang/RuntimeException;
        //  5190   5218   5221   5225   Ljava/lang/RuntimeException;
        //  5263   5277   5280   5284   Ljava/lang/RuntimeException;
        //  5291   5307   5310   5314   Ljava/lang/RuntimeException;
        //  5316   5330   5333   5337   Ljava/lang/RuntimeException;
        //  5339   5355   5358   5362   Ljava/lang/RuntimeException;
        //  5350   5364   5367   5371   Ljava/lang/RuntimeException;
        //  5371   5385   5388   5392   Ljava/lang/RuntimeException;
        //  5382   5416   5419   5423   Ljava/lang/RuntimeException;
        //  5423   5437   5440   5444   Ljava/lang/RuntimeException;
        //  5434   5529   5532   5536   Ljava/lang/RuntimeException;
        //  5444   5539   5542   5546   Ljava/lang/RuntimeException;
        //  5546   5576   5579   5583   Ljava/lang/RuntimeException;
        //  5583   5602   5605   5609   Ljava/lang/RuntimeException;
        //  5609   5627   5630   5634   Ljava/lang/RuntimeException;
        //  5634   5642   5645   5649   Ljava/lang/RuntimeException;
        //  5639   5679   5682   5686   Ljava/lang/RuntimeException;
        //  5649   5689   5692   5696   Ljava/lang/RuntimeException;
        //  5717   5733   5736   5740   Ljava/lang/RuntimeException;
        //  5742   5755   5758   5762   Ljava/lang/RuntimeException;
        //  5747   5763   5763   5767   Ljava/lang/RuntimeException;
        //  5792   5816   5819   5823   Ljava/lang/RuntimeException;
        //  5876   5890   5893   5897   Ljava/lang/RuntimeException;
        //  5927   5941   5944   5948   Ljava/lang/RuntimeException;
        //  5974   5988   5991   5995   Ljava/lang/RuntimeException;
        //  5985   6013   6016   6020   Ljava/lang/RuntimeException;
        //  6020   6028   6031   6035   Ljava/lang/RuntimeException;
        //  6025   6053   6056   6060   Ljava/lang/RuntimeException;
        //  6098   6112   6115   6119   Ljava/lang/RuntimeException;
        //  6126   6142   6145   6149   Ljava/lang/RuntimeException;
        //  6151   6165   6168   6172   Ljava/lang/RuntimeException;
        //  6174   6190   6193   6197   Ljava/lang/RuntimeException;
        //  6185   6221   6224   6228   Ljava/lang/RuntimeException;
        //  6228   6242   6245   6249   Ljava/lang/RuntimeException;
        //  6239   6335   6338   6342   Ljava/lang/RuntimeException;
        //  6249   6345   6348   6352   Ljava/lang/RuntimeException;
        //  6352   6382   6385   6389   Ljava/lang/RuntimeException;
        //  6389   6408   6411   6415   Ljava/lang/RuntimeException;
        //  6415   6433   6436   6440   Ljava/lang/RuntimeException;
        //  6440   6448   6451   6455   Ljava/lang/RuntimeException;
        //  6445   6485   6488   6492   Ljava/lang/RuntimeException;
        //  6455   6495   6498   6502   Ljava/lang/RuntimeException;
        //  6523   6539   6542   6546   Ljava/lang/RuntimeException;
        //  6548   6561   6564   6568   Ljava/lang/RuntimeException;
        //  6553   6569   6569   6573   Ljava/lang/RuntimeException;
        //  6598   6622   6625   6629   Ljava/lang/RuntimeException;
        //  6682   6696   6699   6703   Ljava/lang/RuntimeException;
        //  6733   6747   6750   6754   Ljava/lang/RuntimeException;
        //  6780   6794   6797   6801   Ljava/lang/RuntimeException;
        //  6791   6819   6822   6826   Ljava/lang/RuntimeException;
        //  6826   6834   6837   6841   Ljava/lang/RuntimeException;
        //  6831   6859   6862   6866   Ljava/lang/RuntimeException;
        //  6904   6918   6921   6925   Ljava/lang/RuntimeException;
        //  6932   6948   6951   6955   Ljava/lang/RuntimeException;
        //  6957   6971   6974   6978   Ljava/lang/RuntimeException;
        //  6980   6996   6999   7003   Ljava/lang/RuntimeException;
        //  6991   7027   7030   7034   Ljava/lang/RuntimeException;
        //  7034   7048   7051   7055   Ljava/lang/RuntimeException;
        //  7045   7140   7143   7147   Ljava/lang/RuntimeException;
        //  7055   7150   7153   7157   Ljava/lang/RuntimeException;
        //  7157   7187   7190   7194   Ljava/lang/RuntimeException;
        //  7194   7213   7216   7220   Ljava/lang/RuntimeException;
        //  7220   7238   7241   7245   Ljava/lang/RuntimeException;
        //  7245   7253   7256   7260   Ljava/lang/RuntimeException;
        //  7250   7290   7293   7297   Ljava/lang/RuntimeException;
        //  7260   7300   7303   7307   Ljava/lang/RuntimeException;
        //  7328   7344   7347   7351   Ljava/lang/RuntimeException;
        //  7353   7366   7369   7373   Ljava/lang/RuntimeException;
        //  7358   7374   7374   7378   Ljava/lang/RuntimeException;
        //  7403   7427   7430   7434   Ljava/lang/RuntimeException;
        //  7487   7501   7504   7508   Ljava/lang/RuntimeException;
        //  7538   7552   7555   7559   Ljava/lang/RuntimeException;
        //  7585   7599   7602   7606   Ljava/lang/RuntimeException;
        //  7596   7624   7627   7631   Ljava/lang/RuntimeException;
        //  7631   7639   7642   7646   Ljava/lang/RuntimeException;
        //  7636   7664   7667   7671   Ljava/lang/RuntimeException;
        //  7709   7723   7726   7730   Ljava/lang/RuntimeException;
        //  7737   7753   7756   7760   Ljava/lang/RuntimeException;
        //  7762   7776   7779   7783   Ljava/lang/RuntimeException;
        //  7785   7801   7804   7808   Ljava/lang/RuntimeException;
        //  7796   7832   7835   7839   Ljava/lang/RuntimeException;
        //  7839   7853   7856   7860   Ljava/lang/RuntimeException;
        //  7850   7945   7948   7952   Ljava/lang/RuntimeException;
        //  7860   7955   7958   7962   Ljava/lang/RuntimeException;
        //  7962   7992   7995   7999   Ljava/lang/RuntimeException;
        //  7999   8018   8021   8025   Ljava/lang/RuntimeException;
        //  8025   8043   8046   8050   Ljava/lang/RuntimeException;
        //  8050   8064   8067   8071   Ljava/lang/RuntimeException;
        //  8061   8092   8095   8099   Ljava/lang/RuntimeException;
        //  8071   8102   8105   8109   Ljava/lang/RuntimeException;
        //  8109   8128   8131   8135   Ljava/lang/RuntimeException;
        //  8140   8156   8159   8163   Ljava/lang/RuntimeException;
        //  8165   8178   8181   8185   Ljava/lang/RuntimeException;
        //  8170   8186   8186   8190   Ljava/lang/RuntimeException;
        //  8215   8239   8242   8246   Ljava/lang/RuntimeException;
        //  8299   8313   8316   8320   Ljava/lang/RuntimeException;
        //  8350   8364   8367   8371   Ljava/lang/RuntimeException;
        //  8397   8405   8408   8412   Ljava/lang/RuntimeException;
        //  8402   8435   8438   8442   Ljava/lang/RuntimeException;
        //  8412   8445   8448   8452   Ljava/lang/RuntimeException;
        //  8442   8475   8478   8482   Ljava/lang/RuntimeException;
        //  8452   8485   8488   8492   Ljava/lang/RuntimeException;
        //  8545   8559   8562   8566   Ljava/lang/RuntimeException;
        //  8573   8589   8592   8596   Ljava/lang/RuntimeException;
        //  8598   8612   8615   8619   Ljava/lang/RuntimeException;
        //  8621   8637   8640   8644   Ljava/lang/RuntimeException;
        //  8632   8668   8671   8675   Ljava/lang/RuntimeException;
        //  8675   8689   8692   8696   Ljava/lang/RuntimeException;
        //  8686   8782   8785   8789   Ljava/lang/RuntimeException;
        //  8696   8792   8795   8799   Ljava/lang/RuntimeException;
        //  8799   8823   8826   8830   Ljava/lang/RuntimeException;
        //  8830   8849   8852   8856   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0212:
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
    
    private void lambda$handle$10() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$9() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$8() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$7() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
    }
    
    private void lambda$handle$6() {
        this.Vulcan_B.Vulcan_h(new Object[0]).leaveVehicle();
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
    
    public static void Vulcan_s(final int vulcan_j) {
        EntitySpeedA.Vulcan_j = vulcan_j;
    }
    
    public static int Vulcan_i() {
        return EntitySpeedA.Vulcan_j;
    }
    
    public static int Vulcan_Q() {
        final int vulcan_i = Vulcan_i();
        try {
            if (vulcan_i == 0) {
                return 17;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[17];
        final int n = 0;
        int n2 = 0;
        Vulcan_s(n);
        String s;
        int n3 = (s = "^o5@u!4%}5_d-\f%F*Hr,l\u000e^y6Lz)\f%F*Hr,l\u000f^w5Lc\u0015qaP6Yv\u0010\u000b8\u0006%Q3Kqu\f^e3JJh\"uP?I*\u0014^a(Ls-#IY;@v\u0015qvE?Hsu\n%X;UD84`Qg\u000e^}5_d-\f%F*Hr,l\u000f^q5C|-(X\u0015)]r-58\u0013Ug\u0015nX\u001b\u001c@a\u0013nD\u0017\u0014Ka\u0013yN\u0010^f._~,4whz^g-4a\b\r^x/Ar\u0015qvE?Hsu\u000e^v;@r$\f%F*Hr,l\n%X;UD84`Qg\u0017^f1H{-%j[zex:\"`hz^g-4a\b").length();
        int n4 = 21;
        int n5 = -1;
    Label_0028:
        while (true) {
            while (true) {
                int n9;
                int n8;
                int n7;
                int n6 = n7 = (n8 = (n9 = 118));
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n10 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n11 = 0;
                    while (true) {
                        Label_0256: {
                            if (length > 1) {
                                break Label_0256;
                            }
                            n8 = (n7 = n11);
                            do {
                                final char c = charArray[n7];
                                charArray[n8] = (char)(c ^ (n6 ^ switch (n11 % 7) {
                                    case 0 -> 115;
                                    case 1 -> 67;
                                    case 2 -> 44;
                                    case 3 -> 91;
                                    case 4 -> 97;
                                    case 5 -> 62;
                                    default -> 39;
                                }));
                                ++n11;
                            } while (n9 == 0);
                        }
                        if (length > n11) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n10) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0028;
                            }
                            n3 = (s = "a\u001c\u007f\u0011n\u0006a\u0015w\u000f51").length();
                            n4 = 5;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0028;
                        }
                    }
                    n6 = (n7 = (n8 = (n9 = 50)));
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n10 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
