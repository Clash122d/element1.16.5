// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;

public final class Vulcan_k
{
    private static final long a;
    private static final String[] b;
    
    public static long Vulcan_l(final Object[] array) {
        final Block block = (Block)array[0];
        final long longValue = (long)array[1];
        final Player player = (Player)array[2];
        final long n2;
        final long n = n2 = (Vulcan_k.a ^ longValue);
        final long n3 = n2 ^ 0x42035F34DBBDL;
        final long l = n2 ^ 0x72994DEBBA13L;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        try {
            if (!Vulcan__C.Vulcan_q.containsKey(block.getType())) {
                return 0L;
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
        final ItemStack itemInHand = player.getItemInHand();
        boolean equalsIgnoreCase = false;
        Label_0161: {
            Label_0160: {
                Label_0157: {
                    Label_0141: {
                        String[] array2 = null;
                        Label_0128: {
                            boolean b;
                            try {
                                final boolean empty;
                                b = (empty = (equalsIgnoreCase = itemInHand.getType().toString().equalsIgnoreCase(Vulcan_k.b[22])));
                                array2 = vulcan_j;
                                if (n <= 0L) {
                                    break Label_0141;
                                }
                                if (array2 == null) {
                                    break Label_0141;
                                }
                                if (b) {
                                    return 0L;
                                }
                                break Label_0128;
                            }
                            catch (final UnsupportedOperationException ex2) {
                                throw a(ex2);
                            }
                            try {
                                if (b) {
                                    return 0L;
                                }
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        boolean empty;
                        equalsIgnoreCase = (empty = block.getDrops(itemInHand).isEmpty());
                        try {
                            if (array2 == null) {
                                break Label_0157;
                            }
                            if (empty) {
                                break Label_0160;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    equalsIgnoreCase = true;
                }
                break Label_0161;
            }
            equalsIgnoreCase = false;
        }
        final boolean b2 = equalsIgnoreCase;
        double n4 = 0.0;
        double n5 = 0.0;
        Label_0202: {
            try {
                n4 = Vulcan__C.Vulcan_q.get(block.getType());
                if (b2) {
                    n5 = 1.5;
                    break Label_0202;
                }
            }
            catch (final UnsupportedOperationException ex5) {
                throw a(ex5);
            }
            n5 = 5.0;
        }
        final double n6 = n4 * n5;
        double n7 = Vulcan_F(new Object[] { l, itemInHand });
        boolean b4 = false;
        Label_0363: {
            Label_0354: {
                Label_0295: {
                    boolean b3 = false;
                    String[] array3 = null;
                    Label_0286: {
                        try {
                            b3 = (b4 = itemInHand.containsEnchantment(Enchantment.DIG_SPEED));
                            array3 = vulcan_j;
                            if (n < 0L) {
                                break Label_0295;
                            }
                            if (array3 == null) {
                                break Label_0295;
                            }
                            if (!b3) {
                                break Label_0286;
                            }
                        }
                        catch (final UnsupportedOperationException ex6) {
                            throw a(ex6);
                        }
                        final int enchantmentLevel = itemInHand.getEnchantmentLevel(Enchantment.DIG_SPEED);
                        n7 += (float)(enchantmentLevel * enchantmentLevel + 1);
                    }
                    final boolean hasPotionEffect;
                    b4 = (hasPotionEffect = player.hasPotionEffect(PotionEffectType.FAST_DIGGING));
                    try {
                        if (array3 == null) {
                            break Label_0363;
                        }
                        if (!b3) {
                            break Label_0354;
                        }
                    }
                    catch (final UnsupportedOperationException ex7) {
                        throw a(ex7);
                    }
                }
                n7 *= 1.0 + 0.2 * Vulcan_eS.Vulcan_W(new Object[] { player, n3, PotionEffectType.FAST_DIGGING });
            }
            b4 = player.hasPotionEffect(PotionEffectType.SLOW_DIGGING);
        }
        if (b4) {
            n7 /= (0x3 ^ Vulcan_eS.Vulcan_W(new Object[] { player, n3, PotionEffectType.SLOW_DIGGING }));
        }
        return (long)(n6 / n7 * 1000.0);
    }
    
    private static int Vulcan_F(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/inventory/ItemStack;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_k.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: aload_1        
        //    26: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //    29: invokevirtual   org/bukkit/Material.name:()Ljava/lang/String;
        //    32: astore          6
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: iconst_m1      
        //    38: istore          7
        //    40: astore          4
        //    42: aload           6
        //    44: invokevirtual   java/lang/String.hashCode:()I
        //    47: aload           4
        //    49: ifnull          1790
        //    52: lookupswitch {
        //          -2004951435: 979
        //          -2004114189: 1027
        //          -1850063282: 1745
        //          -1474660721: 1458
        //          -1376059913: 1697
        //          -1092987765: 596
        //          -1048733105: 1553
        //          -955115213: 503
        //          -541889864: 1410
        //          -487815164: 691
        //          -374280293: 883
        //          -262974918: 1362
        //          -170122909: 1267
        //          -95218994: 456
        //          70353908: 643
        //          122966710: 316
        //          206638182: 1649
        //          346690796: 787
        //          427049884: 835
        //          430758414: 1314
        //          470163933: 549
        //          473626359: 363
        //          726388316: 931
        //          872992337: 1075
        //          1263725840: 1171
        //          1336224762: 409
        //          1542325061: 739
        //          1788665440: 1123
        //          1842058393: 1506
        //          2103862626: 1601
        //          2118280994: 1219
        //          default: 1788
        //        }
        //   312: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   315: athrow         
        //   316: aload           6
        //   318: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   321: bipush          6
        //   323: aaload         
        //   324: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   327: aload           4
        //   329: ifnull          1790
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   338: athrow         
        //   339: ifeq            1788
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   348: athrow         
        //   349: iconst_0       
        //   350: istore          7
        //   352: lload_2        
        //   353: lconst_0       
        //   354: lcmp           
        //   355: ifle            363
        //   358: aload           4
        //   360: ifnonnull       1788
        //   363: aload           6
        //   365: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   368: iconst_1       
        //   369: aaload         
        //   370: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   373: aload           4
        //   375: ifnull          1790
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   384: athrow         
        //   385: ifeq            1788
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   394: athrow         
        //   395: iconst_1       
        //   396: istore          7
        //   398: lload_2        
        //   399: lconst_0       
        //   400: lcmp           
        //   401: iflt            409
        //   404: aload           4
        //   406: ifnonnull       1788
        //   409: aload           6
        //   411: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   414: bipush          18
        //   416: aaload         
        //   417: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   420: aload           4
        //   422: ifnull          1790
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   431: athrow         
        //   432: ifeq            1788
        //   435: goto            442
        //   438: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   441: athrow         
        //   442: iconst_2       
        //   443: istore          7
        //   445: lload_2        
        //   446: lconst_0       
        //   447: lcmp           
        //   448: ifle            456
        //   451: aload           4
        //   453: ifnonnull       1788
        //   456: aload           6
        //   458: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   461: bipush          23
        //   463: aaload         
        //   464: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   467: aload           4
        //   469: ifnull          1790
        //   472: goto            479
        //   475: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   478: athrow         
        //   479: ifeq            1788
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   488: athrow         
        //   489: iconst_3       
        //   490: istore          7
        //   492: lload_2        
        //   493: lconst_0       
        //   494: lcmp           
        //   495: ifle            503
        //   498: aload           4
        //   500: ifnonnull       1788
        //   503: aload           6
        //   505: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   508: iconst_3       
        //   509: aaload         
        //   510: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   513: aload           4
        //   515: ifnull          1790
        //   518: goto            525
        //   521: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   524: athrow         
        //   525: ifeq            1788
        //   528: goto            535
        //   531: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   534: athrow         
        //   535: iconst_4       
        //   536: istore          7
        //   538: lload_2        
        //   539: lconst_0       
        //   540: lcmp           
        //   541: ifle            549
        //   544: aload           4
        //   546: ifnonnull       1788
        //   549: aload           6
        //   551: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   554: bipush          21
        //   556: aaload         
        //   557: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   560: aload           4
        //   562: ifnull          1790
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   571: athrow         
        //   572: ifeq            1788
        //   575: goto            582
        //   578: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   581: athrow         
        //   582: iconst_5       
        //   583: istore          7
        //   585: lload_2        
        //   586: lconst_0       
        //   587: lcmp           
        //   588: iflt            596
        //   591: aload           4
        //   593: ifnonnull       1788
        //   596: aload           6
        //   598: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   601: iconst_0       
        //   602: aaload         
        //   603: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   606: aload           4
        //   608: ifnull          1790
        //   611: goto            618
        //   614: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   617: athrow         
        //   618: ifeq            1788
        //   621: goto            628
        //   624: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   627: athrow         
        //   628: bipush          6
        //   630: istore          7
        //   632: lload_2        
        //   633: lconst_0       
        //   634: lcmp           
        //   635: iflt            643
        //   638: aload           4
        //   640: ifnonnull       1788
        //   643: aload           6
        //   645: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   648: bipush          20
        //   650: aaload         
        //   651: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   654: aload           4
        //   656: ifnull          1790
        //   659: goto            666
        //   662: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   665: athrow         
        //   666: ifeq            1788
        //   669: goto            676
        //   672: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   675: athrow         
        //   676: bipush          7
        //   678: istore          7
        //   680: lload_2        
        //   681: lconst_0       
        //   682: lcmp           
        //   683: ifle            691
        //   686: aload           4
        //   688: ifnonnull       1788
        //   691: aload           6
        //   693: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   696: bipush          30
        //   698: aaload         
        //   699: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   702: aload           4
        //   704: ifnull          1790
        //   707: goto            714
        //   710: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   713: athrow         
        //   714: ifeq            1788
        //   717: goto            724
        //   720: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   723: athrow         
        //   724: bipush          8
        //   726: istore          7
        //   728: lload_2        
        //   729: lconst_0       
        //   730: lcmp           
        //   731: ifle            739
        //   734: aload           4
        //   736: ifnonnull       1788
        //   739: aload           6
        //   741: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   744: bipush          26
        //   746: aaload         
        //   747: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   750: aload           4
        //   752: ifnull          1790
        //   755: goto            762
        //   758: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   761: athrow         
        //   762: ifeq            1788
        //   765: goto            772
        //   768: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   771: athrow         
        //   772: bipush          9
        //   774: istore          7
        //   776: lload_2        
        //   777: lconst_0       
        //   778: lcmp           
        //   779: ifle            787
        //   782: aload           4
        //   784: ifnonnull       1788
        //   787: aload           6
        //   789: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   792: bipush          28
        //   794: aaload         
        //   795: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   798: aload           4
        //   800: ifnull          1790
        //   803: goto            810
        //   806: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   809: athrow         
        //   810: ifeq            1788
        //   813: goto            820
        //   816: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   819: athrow         
        //   820: bipush          10
        //   822: istore          7
        //   824: lload_2        
        //   825: lconst_0       
        //   826: lcmp           
        //   827: ifle            835
        //   830: aload           4
        //   832: ifnonnull       1788
        //   835: aload           6
        //   837: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   840: bipush          24
        //   842: aaload         
        //   843: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   846: aload           4
        //   848: ifnull          1790
        //   851: goto            858
        //   854: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   857: athrow         
        //   858: ifeq            1788
        //   861: goto            868
        //   864: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   867: athrow         
        //   868: bipush          11
        //   870: istore          7
        //   872: lload_2        
        //   873: lconst_0       
        //   874: lcmp           
        //   875: iflt            883
        //   878: aload           4
        //   880: ifnonnull       1788
        //   883: aload           6
        //   885: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   888: bipush          32
        //   890: aaload         
        //   891: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   894: aload           4
        //   896: ifnull          1790
        //   899: goto            906
        //   902: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   905: athrow         
        //   906: ifeq            1788
        //   909: goto            916
        //   912: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   915: athrow         
        //   916: bipush          12
        //   918: istore          7
        //   920: lload_2        
        //   921: lconst_0       
        //   922: lcmp           
        //   923: ifle            931
        //   926: aload           4
        //   928: ifnonnull       1788
        //   931: aload           6
        //   933: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   936: bipush          11
        //   938: aaload         
        //   939: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   942: aload           4
        //   944: ifnull          1790
        //   947: goto            954
        //   950: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   953: athrow         
        //   954: ifeq            1788
        //   957: goto            964
        //   960: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   963: athrow         
        //   964: bipush          13
        //   966: istore          7
        //   968: lload_2        
        //   969: lconst_0       
        //   970: lcmp           
        //   971: iflt            979
        //   974: aload           4
        //   976: ifnonnull       1788
        //   979: aload           6
        //   981: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //   984: bipush          29
        //   986: aaload         
        //   987: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   990: aload           4
        //   992: ifnull          1790
        //   995: goto            1002
        //   998: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1001: athrow         
        //  1002: ifeq            1788
        //  1005: goto            1012
        //  1008: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1011: athrow         
        //  1012: bipush          14
        //  1014: istore          7
        //  1016: lload_2        
        //  1017: lconst_0       
        //  1018: lcmp           
        //  1019: ifle            1027
        //  1022: aload           4
        //  1024: ifnonnull       1788
        //  1027: aload           6
        //  1029: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1032: bipush          12
        //  1034: aaload         
        //  1035: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1038: aload           4
        //  1040: ifnull          1790
        //  1043: goto            1050
        //  1046: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1049: athrow         
        //  1050: ifeq            1788
        //  1053: goto            1060
        //  1056: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1059: athrow         
        //  1060: bipush          15
        //  1062: istore          7
        //  1064: lload_2        
        //  1065: lconst_0       
        //  1066: lcmp           
        //  1067: iflt            1075
        //  1070: aload           4
        //  1072: ifnonnull       1788
        //  1075: aload           6
        //  1077: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1080: bipush          16
        //  1082: aaload         
        //  1083: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1086: aload           4
        //  1088: ifnull          1790
        //  1091: goto            1098
        //  1094: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1097: athrow         
        //  1098: ifeq            1788
        //  1101: goto            1108
        //  1104: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1107: athrow         
        //  1108: bipush          16
        //  1110: istore          7
        //  1112: lload_2        
        //  1113: lconst_0       
        //  1114: lcmp           
        //  1115: iflt            1123
        //  1118: aload           4
        //  1120: ifnonnull       1788
        //  1123: aload           6
        //  1125: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1128: bipush          15
        //  1130: aaload         
        //  1131: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1134: aload           4
        //  1136: ifnull          1790
        //  1139: goto            1146
        //  1142: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1145: athrow         
        //  1146: ifeq            1788
        //  1149: goto            1156
        //  1152: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1155: athrow         
        //  1156: bipush          17
        //  1158: istore          7
        //  1160: lload_2        
        //  1161: lconst_0       
        //  1162: lcmp           
        //  1163: ifle            1171
        //  1166: aload           4
        //  1168: ifnonnull       1788
        //  1171: aload           6
        //  1173: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1176: bipush          14
        //  1178: aaload         
        //  1179: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1182: aload           4
        //  1184: ifnull          1790
        //  1187: goto            1194
        //  1190: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1193: athrow         
        //  1194: ifeq            1788
        //  1197: goto            1204
        //  1200: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1203: athrow         
        //  1204: bipush          18
        //  1206: istore          7
        //  1208: lload_2        
        //  1209: lconst_0       
        //  1210: lcmp           
        //  1211: iflt            1219
        //  1214: aload           4
        //  1216: ifnonnull       1788
        //  1219: aload           6
        //  1221: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1224: bipush          27
        //  1226: aaload         
        //  1227: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1230: aload           4
        //  1232: ifnull          1790
        //  1235: goto            1242
        //  1238: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1241: athrow         
        //  1242: ifeq            1788
        //  1245: goto            1252
        //  1248: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1251: athrow         
        //  1252: bipush          19
        //  1254: istore          7
        //  1256: lload_2        
        //  1257: lconst_0       
        //  1258: lcmp           
        //  1259: ifle            1267
        //  1262: aload           4
        //  1264: ifnonnull       1788
        //  1267: aload           6
        //  1269: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1272: iconst_2       
        //  1273: aaload         
        //  1274: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1277: aload           4
        //  1279: ifnull          1790
        //  1282: goto            1289
        //  1285: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1288: athrow         
        //  1289: ifeq            1788
        //  1292: goto            1299
        //  1295: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1298: athrow         
        //  1299: bipush          20
        //  1301: istore          7
        //  1303: lload_2        
        //  1304: lconst_0       
        //  1305: lcmp           
        //  1306: iflt            1314
        //  1309: aload           4
        //  1311: ifnonnull       1788
        //  1314: aload           6
        //  1316: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1319: bipush          13
        //  1321: aaload         
        //  1322: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1325: aload           4
        //  1327: ifnull          1790
        //  1330: goto            1337
        //  1333: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1336: athrow         
        //  1337: ifeq            1788
        //  1340: goto            1347
        //  1343: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1346: athrow         
        //  1347: bipush          21
        //  1349: istore          7
        //  1351: lload_2        
        //  1352: lconst_0       
        //  1353: lcmp           
        //  1354: iflt            1362
        //  1357: aload           4
        //  1359: ifnonnull       1788
        //  1362: aload           6
        //  1364: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1367: bipush          19
        //  1369: aaload         
        //  1370: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1373: aload           4
        //  1375: ifnull          1790
        //  1378: goto            1385
        //  1381: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1384: athrow         
        //  1385: ifeq            1788
        //  1388: goto            1395
        //  1391: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1394: athrow         
        //  1395: bipush          22
        //  1397: istore          7
        //  1399: lload_2        
        //  1400: lconst_0       
        //  1401: lcmp           
        //  1402: ifle            1410
        //  1405: aload           4
        //  1407: ifnonnull       1788
        //  1410: aload           6
        //  1412: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1415: bipush          8
        //  1417: aaload         
        //  1418: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1421: aload           4
        //  1423: ifnull          1790
        //  1426: goto            1433
        //  1429: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1432: athrow         
        //  1433: ifeq            1788
        //  1436: goto            1443
        //  1439: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1442: athrow         
        //  1443: bipush          23
        //  1445: istore          7
        //  1447: lload_2        
        //  1448: lconst_0       
        //  1449: lcmp           
        //  1450: iflt            1458
        //  1453: aload           4
        //  1455: ifnonnull       1788
        //  1458: aload           6
        //  1460: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1463: bipush          31
        //  1465: aaload         
        //  1466: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1469: aload           4
        //  1471: ifnull          1790
        //  1474: goto            1481
        //  1477: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1480: athrow         
        //  1481: ifeq            1788
        //  1484: goto            1491
        //  1487: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1490: athrow         
        //  1491: bipush          24
        //  1493: istore          7
        //  1495: lload_2        
        //  1496: lconst_0       
        //  1497: lcmp           
        //  1498: iflt            1506
        //  1501: aload           4
        //  1503: ifnonnull       1788
        //  1506: aload           6
        //  1508: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1511: iconst_4       
        //  1512: aaload         
        //  1513: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1516: aload           4
        //  1518: ifnull          1790
        //  1521: goto            1528
        //  1524: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1527: athrow         
        //  1528: ifeq            1788
        //  1531: goto            1538
        //  1534: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1537: athrow         
        //  1538: bipush          25
        //  1540: istore          7
        //  1542: lload_2        
        //  1543: lconst_0       
        //  1544: lcmp           
        //  1545: iflt            1553
        //  1548: aload           4
        //  1550: ifnonnull       1788
        //  1553: aload           6
        //  1555: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1558: bipush          17
        //  1560: aaload         
        //  1561: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1564: aload           4
        //  1566: ifnull          1790
        //  1569: goto            1576
        //  1572: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1575: athrow         
        //  1576: ifeq            1788
        //  1579: goto            1586
        //  1582: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1585: athrow         
        //  1586: bipush          26
        //  1588: istore          7
        //  1590: lload_2        
        //  1591: lconst_0       
        //  1592: lcmp           
        //  1593: iflt            1601
        //  1596: aload           4
        //  1598: ifnonnull       1788
        //  1601: aload           6
        //  1603: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1606: bipush          9
        //  1608: aaload         
        //  1609: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1612: aload           4
        //  1614: ifnull          1790
        //  1617: goto            1624
        //  1620: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1623: athrow         
        //  1624: ifeq            1788
        //  1627: goto            1634
        //  1630: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1633: athrow         
        //  1634: bipush          27
        //  1636: istore          7
        //  1638: lload_2        
        //  1639: lconst_0       
        //  1640: lcmp           
        //  1641: ifle            1649
        //  1644: aload           4
        //  1646: ifnonnull       1788
        //  1649: aload           6
        //  1651: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1654: bipush          7
        //  1656: aaload         
        //  1657: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1660: aload           4
        //  1662: ifnull          1790
        //  1665: goto            1672
        //  1668: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1671: athrow         
        //  1672: ifeq            1788
        //  1675: goto            1682
        //  1678: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1681: athrow         
        //  1682: bipush          28
        //  1684: istore          7
        //  1686: lload_2        
        //  1687: lconst_0       
        //  1688: lcmp           
        //  1689: iflt            1697
        //  1692: aload           4
        //  1694: ifnonnull       1788
        //  1697: aload           6
        //  1699: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1702: bipush          10
        //  1704: aaload         
        //  1705: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1708: aload           4
        //  1710: ifnull          1790
        //  1713: goto            1720
        //  1716: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1719: athrow         
        //  1720: ifeq            1788
        //  1723: goto            1730
        //  1726: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1729: athrow         
        //  1730: bipush          29
        //  1732: istore          7
        //  1734: lload_2        
        //  1735: lconst_0       
        //  1736: lcmp           
        //  1737: ifle            1745
        //  1740: aload           4
        //  1742: ifnonnull       1788
        //  1745: aload           6
        //  1747: getstatic       me/frep/vulcan/spigot/Vulcan_k.b:[Ljava/lang/String;
        //  1750: bipush          25
        //  1752: aaload         
        //  1753: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  1756: aload           4
        //  1758: lload_2        
        //  1759: lconst_0       
        //  1760: lcmp           
        //  1761: iflt            1792
        //  1764: ifnull          1790
        //  1767: goto            1774
        //  1770: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1773: athrow         
        //  1774: ifeq            1788
        //  1777: goto            1784
        //  1780: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1783: athrow         
        //  1784: bipush          30
        //  1786: istore          7
        //  1788: iload           7
        //  1790: aload           4
        //  1792: ifnull          2058
        //  1795: tableswitch {
        //                0: 1936
        //                1: 1936
        //                2: 1936
        //                3: 1936
        //                4: 1955
        //                5: 1955
        //                6: 1955
        //                7: 1955
        //                8: 1974
        //                9: 1974
        //               10: 1974
        //               11: 1974
        //               12: 1974
        //               13: 1974
        //               14: 1974
        //               15: 1974
        //               16: 1993
        //               17: 1993
        //               18: 1993
        //               19: 2012
        //               20: 2012
        //               21: 2012
        //               22: 2012
        //               23: 2031
        //               24: 2031
        //               25: 2031
        //               26: 2031
        //               27: 2031
        //               28: 2031
        //               29: 2031
        //               30: 2031
        //          default: 2050
        //        }
        //  1932: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1935: athrow         
        //  1936: getstatic       me/frep/vulcan/spigot/Vulcan_Q.IRON:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  1939: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  1942: istore          5
        //  1944: aload           4
        //  1946: lload_2        
        //  1947: lconst_0       
        //  1948: lcmp           
        //  1949: ifle            1965
        //  1952: ifnonnull       2060
        //  1955: getstatic       me/frep/vulcan/spigot/Vulcan_Q.STONE:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  1958: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  1961: istore          5
        //  1963: aload           4
        //  1965: lload_2        
        //  1966: lconst_0       
        //  1967: lcmp           
        //  1968: ifle            1984
        //  1971: ifnonnull       2060
        //  1974: getstatic       me/frep/vulcan/spigot/Vulcan_Q.WOOD:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  1977: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  1980: istore          5
        //  1982: aload           4
        //  1984: lload_2        
        //  1985: lconst_0       
        //  1986: lcmp           
        //  1987: iflt            2003
        //  1990: ifnonnull       2060
        //  1993: getstatic       me/frep/vulcan/spigot/Vulcan_Q.NETHERITE:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  1996: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  1999: istore          5
        //  2001: aload           4
        //  2003: lload_2        
        //  2004: lconst_0       
        //  2005: lcmp           
        //  2006: ifle            2022
        //  2009: ifnonnull       2060
        //  2012: getstatic       me/frep/vulcan/spigot/Vulcan_Q.DIAMOND:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  2015: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  2018: istore          5
        //  2020: aload           4
        //  2022: lload_2        
        //  2023: lconst_0       
        //  2024: lcmp           
        //  2025: iflt            2047
        //  2028: ifnonnull       2060
        //  2031: getstatic       me/frep/vulcan/spigot/Vulcan_Q.GOLD:Lme/frep/vulcan/spigot/Vulcan_Q;
        //  2034: invokestatic    me/frep/vulcan/spigot/Vulcan_Q.Vulcan_f:(Lme/frep/vulcan/spigot/Vulcan_Q;)I
        //  2037: lload_2        
        //  2038: lconst_0       
        //  2039: lcmp           
        //  2040: iflt            2051
        //  2043: istore          5
        //  2045: aload           4
        //  2047: ifnonnull       2060
        //  2050: iconst_1       
        //  2051: goto            2058
        //  2054: invokestatic    me/frep/vulcan/spigot/Vulcan_k.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  2057: athrow         
        //  2058: istore          5
        //  2060: iload           5
        //  2062: ireturn        
        //    StackMapTable: 00 B0 FF 01 38 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 01 07 00 0D 03 52 07 00 0D 43 01 45 07 00 0D 03 0D 51 07 00 0D 43 01 45 07 00 0D 03 0D 52 07 00 0D 43 01 45 07 00 0D 03 0D 52 07 00 0D 43 01 45 07 00 0D 03 0D 51 07 00 0D 43 01 45 07 00 0D 03 0D 52 07 00 0D 43 01 45 07 00 0D 03 0D 51 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 51 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 51 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 52 07 00 0D 43 01 45 07 00 0D 03 0E 58 07 00 0D 43 01 45 07 00 0D 03 03 41 01 FF 00 01 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 02 01 07 00 36 F7 00 8B 07 00 0D 03 12 FF 00 09 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 01 07 00 36 FF 00 08 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 00 FF 00 09 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 01 07 00 36 FF 00 08 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 00 FF 00 09 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 01 07 00 36 FF 00 08 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 00 FF 00 09 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 01 07 00 36 FF 00 08 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 00 FF 00 0F 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 01 07 00 36 FF 00 02 00 07 07 00 35 07 00 3F 04 07 00 36 00 07 00 4A 01 00 00 40 01 42 07 00 0D 43 01 FF 00 01 00 07 07 00 35 07 00 3F 04 07 00 36 01 07 00 4A 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  42     312    312    316    Ljava/lang/UnsupportedOperationException;
        //  52     332    335    339    Ljava/lang/UnsupportedOperationException;
        //  316    342    345    349    Ljava/lang/UnsupportedOperationException;
        //  352    378    381    385    Ljava/lang/UnsupportedOperationException;
        //  363    388    391    395    Ljava/lang/UnsupportedOperationException;
        //  398    425    428    432    Ljava/lang/UnsupportedOperationException;
        //  409    435    438    442    Ljava/lang/UnsupportedOperationException;
        //  445    472    475    479    Ljava/lang/UnsupportedOperationException;
        //  456    482    485    489    Ljava/lang/UnsupportedOperationException;
        //  492    518    521    525    Ljava/lang/UnsupportedOperationException;
        //  503    528    531    535    Ljava/lang/UnsupportedOperationException;
        //  538    565    568    572    Ljava/lang/UnsupportedOperationException;
        //  549    575    578    582    Ljava/lang/UnsupportedOperationException;
        //  585    611    614    618    Ljava/lang/UnsupportedOperationException;
        //  596    621    624    628    Ljava/lang/UnsupportedOperationException;
        //  632    659    662    666    Ljava/lang/UnsupportedOperationException;
        //  643    669    672    676    Ljava/lang/UnsupportedOperationException;
        //  680    707    710    714    Ljava/lang/UnsupportedOperationException;
        //  691    717    720    724    Ljava/lang/UnsupportedOperationException;
        //  728    755    758    762    Ljava/lang/UnsupportedOperationException;
        //  739    765    768    772    Ljava/lang/UnsupportedOperationException;
        //  776    803    806    810    Ljava/lang/UnsupportedOperationException;
        //  787    813    816    820    Ljava/lang/UnsupportedOperationException;
        //  824    851    854    858    Ljava/lang/UnsupportedOperationException;
        //  835    861    864    868    Ljava/lang/UnsupportedOperationException;
        //  872    899    902    906    Ljava/lang/UnsupportedOperationException;
        //  883    909    912    916    Ljava/lang/UnsupportedOperationException;
        //  920    947    950    954    Ljava/lang/UnsupportedOperationException;
        //  931    957    960    964    Ljava/lang/UnsupportedOperationException;
        //  968    995    998    1002   Ljava/lang/UnsupportedOperationException;
        //  979    1005   1008   1012   Ljava/lang/UnsupportedOperationException;
        //  1016   1043   1046   1050   Ljava/lang/UnsupportedOperationException;
        //  1027   1053   1056   1060   Ljava/lang/UnsupportedOperationException;
        //  1064   1091   1094   1098   Ljava/lang/UnsupportedOperationException;
        //  1075   1101   1104   1108   Ljava/lang/UnsupportedOperationException;
        //  1112   1139   1142   1146   Ljava/lang/UnsupportedOperationException;
        //  1123   1149   1152   1156   Ljava/lang/UnsupportedOperationException;
        //  1160   1187   1190   1194   Ljava/lang/UnsupportedOperationException;
        //  1171   1197   1200   1204   Ljava/lang/UnsupportedOperationException;
        //  1208   1235   1238   1242   Ljava/lang/UnsupportedOperationException;
        //  1219   1245   1248   1252   Ljava/lang/UnsupportedOperationException;
        //  1256   1282   1285   1289   Ljava/lang/UnsupportedOperationException;
        //  1267   1292   1295   1299   Ljava/lang/UnsupportedOperationException;
        //  1303   1330   1333   1337   Ljava/lang/UnsupportedOperationException;
        //  1314   1340   1343   1347   Ljava/lang/UnsupportedOperationException;
        //  1351   1378   1381   1385   Ljava/lang/UnsupportedOperationException;
        //  1362   1388   1391   1395   Ljava/lang/UnsupportedOperationException;
        //  1399   1426   1429   1433   Ljava/lang/UnsupportedOperationException;
        //  1410   1436   1439   1443   Ljava/lang/UnsupportedOperationException;
        //  1447   1474   1477   1481   Ljava/lang/UnsupportedOperationException;
        //  1458   1484   1487   1491   Ljava/lang/UnsupportedOperationException;
        //  1495   1521   1524   1528   Ljava/lang/UnsupportedOperationException;
        //  1506   1531   1534   1538   Ljava/lang/UnsupportedOperationException;
        //  1542   1569   1572   1576   Ljava/lang/UnsupportedOperationException;
        //  1553   1579   1582   1586   Ljava/lang/UnsupportedOperationException;
        //  1590   1617   1620   1624   Ljava/lang/UnsupportedOperationException;
        //  1601   1627   1630   1634   Ljava/lang/UnsupportedOperationException;
        //  1638   1665   1668   1672   Ljava/lang/UnsupportedOperationException;
        //  1649   1675   1678   1682   Ljava/lang/UnsupportedOperationException;
        //  1686   1713   1716   1720   Ljava/lang/UnsupportedOperationException;
        //  1697   1723   1726   1730   Ljava/lang/UnsupportedOperationException;
        //  1734   1767   1770   1774   Ljava/lang/UnsupportedOperationException;
        //  1745   1777   1780   1784   Ljava/lang/UnsupportedOperationException;
        //  1790   1932   1932   1936   Ljava/lang/UnsupportedOperationException;
        //  2045   2051   2054   2058   Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0316:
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
    
    private Vulcan_k() {
        throw new UnsupportedOperationException(Vulcan_k.b[5]);
    }
    
    static {
        a = Vulcan_a.a(-6790825443915280936L, -711218481876680245L, MethodHandles.lookup().lookupClass()).a(8439941615195L);
        final long n = Vulcan_k.a ^ 0x5ADBFDA006B0L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[33];
        int n2 = 0;
        String s;
        int n3 = (s = "\u0084\u00f8\u008a\u0003\u000f#\u00c1\u00dcn\u009f\u00d1\u00d5\u00cb\u00f6\u0006m\u0010\r\u009c¦\u001e\rLª\u00fdg{»»>3»\u0091\u0010G\r~1;mo\u00ce\u00db\u009b¥\u00d8\\\u0093\u0002h\u0010)YL\t\u0019~¶\u00e5\u00f9\u000bµ\u0010\u00e1!+¼\u0010\u0098§QKx±6\u008cº\u00d1¾\u00fd¯\u009fM\u00ef8:^\u00c6[n>\u0006\u00f9\u0010i\u0090\u0081\u00e2jg._¡7V\u008c¬\u0095C¼ª\u0010:\u00d9\u0098µQ\u00fd h\u0094\u007f\u00ee9\u00f5Q\u00ce \u00d7\u001c\u008c9E\u0088*\u00ee¿\u008b\u009f\u00dd1\u0010A\u0006bU\u00f5\u009b\u00d1\u00ccMº\u0090\u001c\u00fd±\u0005\u0003\u00102Y\u008c¶\u00f2)c\u00e8~«\u00cd©\u0015Z\u0001\u00e7\u0010$Gª§M\u00e61\u00e8r\u000f~\u0096\r?\u00895\u00103\u009c\u00cf,¯Q\u00f5\u0006¨\u00ff\u00c6Z6\u000fsH\u0010\u0017\u0015\u00f78¡B\u007fp\u0087.\u00ea\u000b7\u00c1\u00002\u0010o$«\u0014\u00e1&7s/I\u00c6h»!j«\u0010Y^\u0085\u00eb\f)w}¬\u001d \u0010¡\u00ce~U\u0010G\r~1;mo\u00ce\u00cdk\u0096¦\u00906¤\u00f8\u0018F\u00fa\u00ea)\u00d4^\u00e5\u007f½k\u00e2\u008e\u0013X\u00e3&¶\u0098\u00d0\u0088²`\u009dp\u0018F\u00fa\u00ea)\u00d4^\u00e5\u007f\u0085\u001bSZ¢\u0001d|\u00c0\u0017\u00d3\u009b%(\u0018L\u0010F\u00fa\u00ea)\u00d4^\u00e5\u007f\u0017\u00f0\n\u001c\u0089,¼A\u0010\u0098§QKx±6\u008c\u009f\u00e7£\u00fa\u0017e\u00f2`\u0010\u00ee(\u00e68\u001a\u0098)d+(\u0003\u001c) t\u00ad\u0010G\r~1;mo\u00ce\u0011ZJ\u0085\u0093U®\u00dc\u0010\u0087\u00c2|r|3\u007f?.&\u001f\u00d5\u0092\u00d3\u00f1\u00e8\u00102&\u0092\u009c\u0017\u00cdh\u00ff\u00f3\u0098_\u0000\u00c8\u00ce\u00f4\u0085\b\u00f8\u00d6\u001d\u00e7\u00f9\u0012\u00c3\u00d8\u0010hV\u001c\u00c3\u009aX»*\u00c6#eC\u0005r\nH\u0010\u00917\u009c\u00cb\u008cGµR\u00e7|\u0015.\u000b%!³\u0010\u00e3|±\u0011MY\u009b,«¤\u00f4¥i\u001a½\u00d2\u0010£\u00e4\u00c4$\u00db\u0096Z\u00c4:5\u00e3AL\u0013\u00d5b\u0010G\r~1;mo\u00ce\u008c\u00f4¢\u0095\u0080g\u009e=\u0010\u00917\u009c\u00cb\u008cGµR\u00e0\u00e6\r$a\u0088C¹\u0010\u00d9\u0001Vs\u009a\u008c\u00f4\u00f0\u00d2N¶\u0085·\u001c¤\u00ff\u0010)[`lc xº¯\u0011\u00f6A<\u009aq\u00f7").length();
        int n4 = 16;
        int n5 = -1;
    Label_0140:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0140;
                            }
                            n3 = (s = "A\u00f0+x\u00f2\u0012\u00ee\u00edK\u00ec\u0094\u00efg\u00d8\u00d5Q\u0010N\u00d9\u00c2E/J3ex¦\u00ca\u00f0;9\u009cv").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0140;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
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
