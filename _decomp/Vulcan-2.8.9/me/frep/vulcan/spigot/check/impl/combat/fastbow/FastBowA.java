// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.fastbow;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Fast Bow", type = 'A', complexType = "Limit", description = "Shooting a bow too quickly")
public class FastBowA extends AbstractCheck
{
    private long Vulcan_o;
    private static String[] Vulcan_k;
    private static final String[] d;
    
    public FastBowA(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          24200474866829
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_z:()[Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: aload           13
        //    59: ifnonnull       113
        //    62: lload           7
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_e:([Ljava/lang/Object;)Z
        //    80: ifeq            1248
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           4
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: checkcast       Lorg/bukkit/event/entity/ProjectileLaunchEvent;
        //   116: astore          14
        //   118: aload           14
        //   120: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   123: aload           13
        //   125: ifnonnull       153
        //   128: instanceof      Lorg/bukkit/entity/Arrow;
        //   131: ifeq            1248
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload           14
        //   143: invokevirtual   org/bukkit/event/entity/ProjectileLaunchEvent.getEntity:()Lorg/bukkit/entity/Projectile;
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: checkcast       Lorg/bukkit/entity/Arrow;
        //   156: astore          15
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   169: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   174: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   177: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   180: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   183: iconst_5       
        //   184: aaload         
        //   185: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   188: aload           13
        //   190: ifnonnull       297
        //   193: ifne            296
        //   196: goto            203
        //   199: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: iconst_0       
        //   204: anewarray       Ljava/lang/Object;
        //   207: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   210: aload           13
        //   212: lload_2        
        //   213: lconst_0       
        //   214: lcmp           
        //   215: ifle            283
        //   218: ifnonnull       281
        //   221: goto            228
        //   224: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: ifeq            300
        //   231: goto            238
        //   234: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: aload_0        
        //   239: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   242: iconst_0       
        //   243: anewarray       Ljava/lang/Object;
        //   246: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   249: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   254: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   259: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   262: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   265: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   268: bipush          7
        //   270: aaload         
        //   271: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   274: goto            281
        //   277: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: aload           13
        //   283: ifnonnull       297
        //   286: ifeq            300
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: iconst_1       
        //   297: goto            301
        //   300: iconst_0       
        //   301: istore          16
        //   303: aload_0        
        //   304: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   307: iconst_0       
        //   308: anewarray       Ljava/lang/Object;
        //   311: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   314: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   319: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   322: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   325: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   328: iconst_0       
        //   329: aaload         
        //   330: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   333: aload           13
        //   335: ifnonnull       442
        //   338: ifne            441
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: iconst_0       
        //   349: anewarray       Ljava/lang/Object;
        //   352: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   355: aload           13
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: ifle            428
        //   363: ifnonnull       426
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: ifeq            445
        //   376: goto            383
        //   379: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   382: athrow         
        //   383: aload_0        
        //   384: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   387: iconst_0       
        //   388: anewarray       Ljava/lang/Object;
        //   391: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   394: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   399: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   404: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   407: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   410: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   413: bipush          8
        //   415: aaload         
        //   416: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: aload           13
        //   428: ifnonnull       442
        //   431: ifeq            445
        //   434: goto            441
        //   437: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: iconst_1       
        //   442: goto            446
        //   445: iconst_0       
        //   446: istore          17
        //   448: aload           15
        //   450: invokeinterface org/bukkit/entity/Arrow.getVelocity:()Lorg/bukkit/util/Vector;
        //   455: invokevirtual   org/bukkit/util/Vector.length:()D
        //   458: ldc2_w          2.0
        //   461: dcmpl          
        //   462: aload           13
        //   464: lload_2        
        //   465: lconst_0       
        //   466: lcmp           
        //   467: ifle            487
        //   470: ifnonnull       485
        //   473: ifle            1248
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: iload           16
        //   485: aload           13
        //   487: lload_2        
        //   488: lconst_0       
        //   489: lcmp           
        //   490: iflt            510
        //   493: ifnonnull       508
        //   496: ifne            1248
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: iload           17
        //   508: aload           13
        //   510: lload_2        
        //   511: lconst_0       
        //   512: lcmp           
        //   513: iflt            557
        //   516: ifnonnull       555
        //   519: ifeq            1248
        //   522: goto            529
        //   525: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: aload_0        
        //   530: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   533: iconst_0       
        //   534: anewarray       Ljava/lang/Object;
        //   537: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   540: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   545: invokevirtual   org/bukkit/inventory/ItemStack.hasItemMeta:()Z
        //   548: goto            555
        //   551: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   554: athrow         
        //   555: aload           13
        //   557: ifnonnull       817
        //   560: ifeq            810
        //   563: goto            570
        //   566: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   569: athrow         
        //   570: aload_0        
        //   571: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   574: iconst_0       
        //   575: anewarray       Ljava/lang/Object;
        //   578: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   581: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   586: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   589: invokeinterface org/bukkit/inventory/meta/ItemMeta.hasLore:()Z
        //   594: aload           13
        //   596: ifnonnull       817
        //   599: goto            606
        //   602: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   605: athrow         
        //   606: lload_2        
        //   607: lconst_0       
        //   608: lcmp           
        //   609: iflt            811
        //   612: ifeq            810
        //   615: goto            622
        //   618: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   621: athrow         
        //   622: aload_0        
        //   623: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   626: iconst_0       
        //   627: anewarray       Ljava/lang/Object;
        //   630: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   633: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   638: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   641: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore:()Ljava/util/List;
        //   646: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   649: iconst_1       
        //   650: aaload         
        //   651: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   656: aload           13
        //   658: lload_2        
        //   659: lconst_0       
        //   660: lcmp           
        //   661: iflt            728
        //   664: ifnonnull       726
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: ifne            809
        //   677: goto            684
        //   680: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   683: athrow         
        //   684: aload_0        
        //   685: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   688: iconst_0       
        //   689: anewarray       Ljava/lang/Object;
        //   692: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   695: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   700: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   703: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore:()Ljava/util/List;
        //   708: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   711: bipush          9
        //   713: aaload         
        //   714: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   725: athrow         
        //   726: aload           13
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: iflt            790
        //   734: ifnonnull       788
        //   737: ifne            809
        //   740: goto            747
        //   743: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   746: athrow         
        //   747: aload_0        
        //   748: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   751: iconst_0       
        //   752: anewarray       Ljava/lang/Object;
        //   755: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   758: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   763: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   766: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore:()Ljava/util/List;
        //   771: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   774: iconst_3       
        //   775: aaload         
        //   776: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   781: goto            788
        //   784: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   787: athrow         
        //   788: aload           13
        //   790: lload_2        
        //   791: lconst_0       
        //   792: lcmp           
        //   793: ifle            819
        //   796: ifnonnull       817
        //   799: ifeq            810
        //   802: goto            809
        //   805: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   808: athrow         
        //   809: return         
        //   810: iconst_0       
        //   811: anewarray       Ljava/lang/Object;
        //   814: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   817: aload           13
        //   819: lload_2        
        //   820: lconst_0       
        //   821: lcmp           
        //   822: iflt            871
        //   825: ifnonnull       869
        //   828: ifeq            992
        //   831: goto            838
        //   834: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   837: athrow         
        //   838: aload_0        
        //   839: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   842: iconst_0       
        //   843: anewarray       Ljava/lang/Object;
        //   846: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   849: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   854: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   859: invokevirtual   org/bukkit/inventory/ItemStack.hasItemMeta:()Z
        //   862: goto            869
        //   865: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   868: athrow         
        //   869: aload           13
        //   871: lload_2        
        //   872: lconst_0       
        //   873: lcmp           
        //   874: ifle            928
        //   877: ifnonnull       926
        //   880: ifeq            992
        //   883: goto            890
        //   886: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   889: athrow         
        //   890: aload_0        
        //   891: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   894: iconst_0       
        //   895: anewarray       Ljava/lang/Object;
        //   898: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   901: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   906: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   911: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   914: invokeinterface org/bukkit/inventory/meta/ItemMeta.hasLore:()Z
        //   919: goto            926
        //   922: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   925: athrow         
        //   926: aload           13
        //   928: ifnonnull       988
        //   931: ifeq            992
        //   934: goto            941
        //   937: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   940: athrow         
        //   941: aload_0        
        //   942: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   945: iconst_0       
        //   946: anewarray       Ljava/lang/Object;
        //   949: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   952: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   957: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   962: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   965: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore:()Ljava/util/List;
        //   970: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //   973: bipush          6
        //   975: aaload         
        //   976: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: ifeq            992
        //   991: return         
        //   992: invokestatic    java/lang/System.currentTimeMillis:()J
        //   995: aload_0        
        //   996: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_o:J
        //   999: lsub           
        //  1000: lstore          18
        //  1002: aload_0        
        //  1003: iconst_3       
        //  1004: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //  1007: dup            
        //  1008: iconst_0       
        //  1009: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1012: aastore        
        //  1013: dup            
        //  1014: iconst_1       
        //  1015: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1018: aastore        
        //  1019: dup            
        //  1020: iconst_2       
        //  1021: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //  1024: aastore        
        //  1025: lload           9
        //  1027: iconst_2       
        //  1028: anewarray       Ljava/lang/Object;
        //  1031: dup_x2         
        //  1032: dup_x2         
        //  1033: pop            
        //  1034: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1037: iconst_1       
        //  1038: swap           
        //  1039: aastore        
        //  1040: dup_x1         
        //  1041: swap           
        //  1042: iconst_0       
        //  1043: swap           
        //  1044: aastore        
        //  1045: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1048: istore          20
        //  1050: lload           18
        //  1052: ldc2_w          750
        //  1055: lcmp           
        //  1056: aload           13
        //  1058: lload_2        
        //  1059: lconst_0       
        //  1060: lcmp           
        //  1061: iflt            1087
        //  1064: ifnonnull       1079
        //  1067: ifge            1226
        //  1070: goto            1077
        //  1073: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1076: athrow         
        //  1077: iload           20
        //  1079: lload_2        
        //  1080: lconst_0       
        //  1081: lcmp           
        //  1082: iflt            1143
        //  1085: aload           13
        //  1087: ifnonnull       1143
        //  1090: ifne            1226
        //  1093: goto            1100
        //  1096: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1099: athrow         
        //  1100: aload_0        
        //  1101: aload           13
        //  1103: ifnonnull       1242
        //  1106: goto            1113
        //  1109: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1112: athrow         
        //  1113: lload           11
        //  1115: iconst_1       
        //  1116: anewarray       Ljava/lang/Object;
        //  1119: dup_x2         
        //  1120: dup_x2         
        //  1121: pop            
        //  1122: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1125: iconst_0       
        //  1126: swap           
        //  1127: aastore        
        //  1128: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_p:([Ljava/lang/Object;)D
        //  1131: aload_0        
        //  1132: getfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_A:D
        //  1135: dcmpl          
        //  1136: goto            1143
        //  1139: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1142: athrow         
        //  1143: ifle            1241
        //  1146: aload_0        
        //  1147: new             Ljava/lang/StringBuilder;
        //  1150: dup            
        //  1151: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1154: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //  1157: iconst_2       
        //  1158: aaload         
        //  1159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1162: aload           15
        //  1164: invokeinterface org/bukkit/entity/Arrow.getVelocity:()Lorg/bukkit/util/Vector;
        //  1169: invokevirtual   org/bukkit/util/Vector.length:()D
        //  1172: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1175: getstatic       me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.d:[Ljava/lang/String;
        //  1178: iconst_4       
        //  1179: aaload         
        //  1180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1183: lload           18
        //  1185: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1191: lload           5
        //  1193: iconst_2       
        //  1194: anewarray       Ljava/lang/Object;
        //  1197: dup_x2         
        //  1198: dup_x2         
        //  1199: pop            
        //  1200: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1203: iconst_1       
        //  1204: swap           
        //  1205: aastore        
        //  1206: dup_x1         
        //  1207: swap           
        //  1208: iconst_0       
        //  1209: swap           
        //  1210: aastore        
        //  1211: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_s:([Ljava/lang/Object;)V
        //  1214: aload           13
        //  1216: ifnull          1241
        //  1219: goto            1226
        //  1222: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1225: athrow         
        //  1226: aload_0        
        //  1227: iconst_0       
        //  1228: anewarray       Ljava/lang/Object;
        //  1231: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_f:([Ljava/lang/Object;)V
        //  1234: goto            1241
        //  1237: invokestatic    me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1240: athrow         
        //  1241: aload_0        
        //  1242: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1245: putfield        me/frep/vulcan/spigot/check/impl/combat/fastbow/FastBowA.Vulcan_o:J
        //  1248: return         
        //    StackMapTable: 00 68 FF 00 56 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 01 07 00 1B 03 52 07 00 1B 43 07 00 31 FF 00 17 00 0A 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 00 01 07 00 1B 03 47 07 00 1B 43 07 00 54 FF 00 2D 00 0B 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 00 01 07 00 1B 03 54 07 00 1B 43 01 45 07 00 1B 03 66 07 00 1B 43 01 FF 00 01 00 0B 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 00 02 01 07 00 3C 48 07 00 1B 03 40 01 02 40 01 FF 00 2A 00 0C 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 00 01 07 00 1B 03 54 07 00 1B 43 01 45 07 00 1B 03 66 07 00 1B 43 01 FF 00 01 00 0C 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 00 02 01 07 00 3C 48 07 00 1B 03 40 01 02 40 01 FF 00 20 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 01 07 00 1B 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 55 07 00 1B 43 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 48 07 00 1B 03 5F 07 00 1B 43 01 4B 07 00 1B 03 6F 07 00 1B 43 01 45 07 00 1B 03 65 07 00 1B 43 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 64 07 00 1B 43 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 00 40 01 45 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 5A 07 00 1B 43 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 4E 07 00 1B 03 5F 07 00 1B 43 01 FF 00 01 00 0D 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 00 02 01 07 00 3C 48 07 00 1B 03 6A 07 00 1B 43 01 03 FF 00 50 00 0F 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 04 01 00 01 07 00 1B 03 41 01 FF 00 07 00 0F 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 07 00 4C 07 00 52 01 01 04 01 00 02 01 07 00 3C 48 07 00 1B 03 48 07 00 1B 43 07 00 02 59 07 00 1B 43 01 F7 00 4E 07 00 1B 03 4A 07 00 1B 03 40 07 00 02 FF 00 05 00 09 07 00 02 07 00 3B 04 07 00 23 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  62     106    109    113    Ljava/lang/RuntimeException;
        //  118    134    137    141    Ljava/lang/RuntimeException;
        //  128    146    149    153    Ljava/lang/RuntimeException;
        //  158    196    199    203    Ljava/lang/RuntimeException;
        //  193    221    224    228    Ljava/lang/RuntimeException;
        //  203    231    234    238    Ljava/lang/RuntimeException;
        //  228    274    277    281    Ljava/lang/RuntimeException;
        //  281    289    292    296    Ljava/lang/RuntimeException;
        //  303    341    344    348    Ljava/lang/RuntimeException;
        //  338    366    369    373    Ljava/lang/RuntimeException;
        //  348    376    379    383    Ljava/lang/RuntimeException;
        //  373    419    422    426    Ljava/lang/RuntimeException;
        //  426    434    437    441    Ljava/lang/RuntimeException;
        //  448    476    479    483    Ljava/lang/RuntimeException;
        //  485    499    502    506    Ljava/lang/RuntimeException;
        //  508    522    525    529    Ljava/lang/RuntimeException;
        //  519    548    551    555    Ljava/lang/RuntimeException;
        //  555    563    566    570    Ljava/lang/RuntimeException;
        //  560    599    602    606    Ljava/lang/RuntimeException;
        //  570    615    618    622    Ljava/lang/RuntimeException;
        //  606    667    670    674    Ljava/lang/RuntimeException;
        //  622    677    680    684    Ljava/lang/RuntimeException;
        //  674    719    722    726    Ljava/lang/RuntimeException;
        //  726    740    743    747    Ljava/lang/RuntimeException;
        //  737    781    784    788    Ljava/lang/RuntimeException;
        //  788    802    805    809    Ljava/lang/RuntimeException;
        //  817    831    834    838    Ljava/lang/RuntimeException;
        //  828    862    865    869    Ljava/lang/RuntimeException;
        //  869    883    886    890    Ljava/lang/RuntimeException;
        //  880    919    922    926    Ljava/lang/RuntimeException;
        //  926    934    937    941    Ljava/lang/RuntimeException;
        //  931    981    984    988    Ljava/lang/RuntimeException;
        //  1050   1070   1073   1077   Ljava/lang/RuntimeException;
        //  1079   1093   1096   1100   Ljava/lang/RuntimeException;
        //  1090   1106   1109   1113   Ljava/lang/RuntimeException;
        //  1100   1136   1139   1143   Ljava/lang/RuntimeException;
        //  1143   1219   1222   1226   Ljava/lang/RuntimeException;
        //  1146   1234   1237   1241   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0203:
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
    
    public static void Vulcan_X(final String[] vulcan_k) {
        FastBowA.Vulcan_k = vulcan_k;
    }
    
    public static String[] Vulcan_z() {
        return FastBowA.Vulcan_k;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] d2 = new String[10];
        int n = 0;
        final String[] array = null;
        String s;
        int n2 = (s = "l\",\u0005\\\f\u000bPW\u0007B\b\u0015^G[H\n|\f\u000bPW\u0013\u0013G\u001f\u001e\u0007\u000e\t\u001eURJH\u0005m?4j`\n|\f\u000bPW\u0013\u0013G\u001f\u001e\u0005m?4j`").length();
        Vulcan_X(array);
        int n3 = 3;
        int n4 = -1;
    Label_0026:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 31));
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
                                    case 0 -> 49;
                                    case 1 -> 114;
                                    case 2 -> 100;
                                    case 3 -> 38;
                                    case 4 -> 44;
                                    case 5 -> 44;
                                    default -> 106;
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
                            d2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0026;
                            }
                            n2 = (s = "&hf\n\u0010UX\u0003\u0015\u001cL\fHE").length();
                            n3 = 3;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            d2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0026;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 85)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        d = d2;
    }
}
