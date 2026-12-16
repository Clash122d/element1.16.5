// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.ArrayList;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.block.Block;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.LinkedList;
import org.bukkit.World;
import java.util.List;

public final class Vulcan_b
{
    public static List Vulcan_a;
    public static List Vulcan_t;
    private static String[] Vulcan_Z;
    private static final long a;
    private static final String[] b;
    
    public static List Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/World;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore          5
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore_1       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore_2       
        //    40: dup            
        //    41: iconst_4       
        //    42: aaload         
        //    43: checkcast       Ljava/lang/Long;
        //    46: invokevirtual   java/lang/Long.longValue:()J
        //    49: lstore_3       
        //    50: dup            
        //    51: iconst_5       
        //    52: aaload         
        //    53: checkcast       Ljava/lang/Integer;
        //    56: invokevirtual   java/lang/Integer.intValue:()I
        //    59: istore          7
        //    61: pop            
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    65: lload_3        
        //    66: lxor           
        //    67: lstore_3       
        //    68: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    71: new             Ljava/util/LinkedList;
        //    74: dup            
        //    75: invokespecial   java/util/LinkedList.<init>:()V
        //    78: astore          9
        //    80: astore          8
        //    82: iload           5
        //    84: iload           7
        //    86: isub           
        //    87: istore          10
        //    89: iload           10
        //    91: iload           5
        //    93: iload           7
        //    95: iadd           
        //    96: if_icmpgt       275
        //    99: iload_1        
        //   100: iload           7
        //   102: isub           
        //   103: istore          11
        //   105: iload           11
        //   107: iload_1        
        //   108: iload           7
        //   110: iadd           
        //   111: iconst_1       
        //   112: iadd           
        //   113: if_icmpgt       261
        //   116: iload_2        
        //   117: iload           7
        //   119: isub           
        //   120: aload           8
        //   122: ifnull          91
        //   125: istore          12
        //   127: iload           12
        //   129: iload_2        
        //   130: iload           7
        //   132: iadd           
        //   133: if_icmpgt       247
        //   136: aload           6
        //   138: iload           10
        //   140: iconst_4       
        //   141: ishr           
        //   142: iload           12
        //   144: iconst_4       
        //   145: ishr           
        //   146: invokeinterface org/bukkit/World.isChunkLoaded:(II)Z
        //   151: aload           8
        //   153: ifnull          107
        //   156: aload           8
        //   158: lload_3        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            122
        //   164: ifnull          238
        //   167: ifeq            221
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   176: athrow         
        //   177: aload           9
        //   179: aload           6
        //   181: iload           10
        //   183: iload           11
        //   185: iload           12
        //   187: invokeinterface org/bukkit/World.getBlockAt:(III)Lorg/bukkit/block/Block;
        //   192: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   197: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: aload           8
        //   205: lload_3        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            244
        //   211: ifnonnull       239
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   220: athrow         
        //   221: aload           9
        //   223: getstatic       org/bukkit/Material.SPONGE:Lorg/bukkit/Material;
        //   226: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   231: goto            238
        //   234: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   237: athrow         
        //   238: pop            
        //   239: iinc            12, 1
        //   242: aload           8
        //   244: ifnonnull       127
        //   247: iinc            11, 1
        //   250: aload           8
        //   252: lload_3        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: ifle            272
        //   258: ifnonnull       105
        //   261: iinc            10, 1
        //   264: lload_3        
        //   265: lconst_0       
        //   266: lcmp           
        //   267: ifle            116
        //   270: aload           8
        //   272: ifnonnull       89
        //   275: lload_3        
        //   276: lconst_0       
        //   277: lcmp           
        //   278: ifle            99
        //   281: aload           9
        //   283: areturn        
        //    StackMapTable: 00 14 FF 00 59 00 0A 07 00 2F 01 01 04 01 07 00 13 01 07 00 30 07 00 29 01 00 00 41 01 07 FC 00 05 01 41 01 08 FF 00 05 00 0B 07 00 2F 01 01 04 01 07 00 13 01 07 00 30 07 00 29 01 01 00 02 01 07 00 30 FC 00 04 01 6D 07 00 11 03 67 07 00 11 03 4C 07 00 11 43 01 00 44 07 00 30 02 FA 00 0D 4A 07 00 30 FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  156    170    173    177    Ljava/lang/UnsupportedOperationException;
        //  167    214    217    221    Ljava/lang/UnsupportedOperationException;
        //  177    231    234    238    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0177:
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
    
    public static List Vulcan_s(final Object[] array) {
        final World world = (World)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final int intValue3 = (int)array[3];
        final long longValue = (long)array[4];
        final int intValue4 = (int)array[5];
        final long n = Vulcan_b.a ^ longValue;
        final LinkedList list = new LinkedList();
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        int n2 = intValue - intValue4;
        final String[] array2 = vulcan_j;
    Label_0227:
        while (true) {
        Label_0099_Outer:
            while (true) {
                while (true) {
                    Label_0220: {
                        int n3 = 0;
                        if (n3 > intValue + intValue4) {
                            break Label_0220;
                        }
                        int i = intValue2 - intValue4;
                    Label_0205:
                        while (i <= intValue2 + intValue4 + 1) {
                            n3 = intValue3 - intValue4;
                            if (array2 != null) {
                                int j = n3;
                            Label_0200:
                                while (true) {
                                    while (j <= intValue3 + intValue4) {
                                        String[] array3 = null;
                                        Label_0202: {
                                            try {
                                                list.add(world.getBlockAt(n2, i, j).getType());
                                                ++j;
                                                do {
                                                    array3 = array2;
                                                    if (n < 0L) {
                                                        break Label_0202;
                                                    }
                                                    if (array3 == null) {
                                                        break Label_0200;
                                                    }
                                                    if (array2 == null) {
                                                        continue Label_0099_Outer;
                                                    }
                                                    continue Label_0200;
                                                } while (n <= 0L);
                                            }
                                            catch (final UnsupportedOperationException ex) {
                                                throw a(ex);
                                            }
                                            break;
                                        }
                                        if (array3 == null) {
                                            break Label_0205;
                                        }
                                        continue Label_0205;
                                    }
                                    ++i;
                                    continue Label_0200;
                                }
                            }
                            continue Label_0099_Outer;
                        }
                        ++n2;
                        if (n < 0L) {
                            break Label_0227;
                        }
                        if (array2 != null) {
                            break;
                        }
                    }
                    if (n >= 0L) {
                        break Label_0227;
                    }
                    continue;
                }
            }
        }
        return list;
    }
    
    public static List Vulcan_D(final Object[] array) {
        final World world = (World)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final int intValue3 = (int)array[4];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final String[] array2 = vulcan_j;
        list.add(world.getBlockAt(intValue + 1, intValue2 - 2, intValue3).getType());
        list.add(world.getBlockAt(intValue - 1, intValue2 - 2, intValue3).getType());
        list.add(world.getBlockAt(intValue, intValue2 - 2, intValue3 + 1).getType());
        list.add(world.getBlockAt(intValue, intValue2 - 2, intValue3 - 1).getType());
        list.add(world.getBlockAt(intValue + 1, intValue2 - 2, intValue3 + 1).getType());
        list.add(world.getBlockAt(intValue - 1, intValue2 - 2, intValue3 + 1).getType());
        list.add(world.getBlockAt(intValue - 1, intValue2 - 2, intValue3 - 1).getType());
        list.add(world.getBlockAt(intValue, intValue2 - 2, intValue3).getType());
        list.add(world.getBlockAt(intValue + 1, intValue2 - 2, intValue3 - 1).getType());
        final LinkedList list2 = list;
        if (array2 == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return list2;
    }
    
    public static Block Vulcan_E(final Object[] array) {
        final Location location = (Location)array[0];
        final long n = Vulcan_b.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        World world2 = null;
        int blockX = 0;
        int blockY = 0;
        Label_0066: {
            World world;
            int n2;
            int n3;
            try {
                world = (world2 = location.getWorld());
                n2 = (blockX = location.getBlockX() >> 4);
                n3 = (blockY = location.getBlockZ() >> 4);
                if (vulcan_j == null) {
                    return world2.getBlockAt(blockX, blockY, location.getBlockZ());
                }
                final boolean b = world.isChunkLoaded(n2, n3);
                if (b) {
                    break Label_0066;
                }
                return null;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final boolean b = world.isChunkLoaded(n2, n3);
                if (!b) {
                    return null;
                }
                world2 = location.getWorld();
                blockX = location.getBlockX();
                blockY = location.getBlockY();
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return world2.getBlockAt(blockX, blockY, location.getBlockZ());
    }
    
    public static Block Vulcan_G(final Object[] array) {
        final World world = (World)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final int intValue3 = (int)array[4];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        World world3 = null;
        int n3 = 0;
        int n5 = 0;
        Label_0090: {
            World world2;
            int n2;
            int n4;
            try {
                world2 = (world3 = world);
                n2 = (n3 = intValue >> 4);
                n4 = (n5 = intValue3 >> 4);
                if (vulcan_j == null) {
                    return world3.getBlockAt(n3, n5, intValue3);
                }
                final boolean b = world2.isChunkLoaded(n2, n4);
                if (b) {
                    break Label_0090;
                }
                return null;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final boolean b = world2.isChunkLoaded(n2, n4);
                if (!b) {
                    return null;
                }
                world3 = world;
                n3 = intValue;
                n5 = intValue2;
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return world3.getBlockAt(n3, n5, intValue3);
    }
    
    public static Material Vulcan_H(final Object[] array) {
        final World world = (World)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final int intValue3 = (int)array[4];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        World world3 = null;
        int n3 = 0;
        int n5 = 0;
        Label_0092: {
            World world2;
            int n2;
            int n4;
            try {
                world2 = (world3 = world);
                n2 = (n3 = intValue >> 4);
                n4 = (n5 = intValue3 >> 4);
                if (vulcan_j == null) {
                    return world3.getBlockAt(n3, n5, intValue3).getType();
                }
                final boolean b = world2.isChunkLoaded(n2, n4);
                if (b) {
                    break Label_0092;
                }
                return Material.SPONGE;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final boolean b = world2.isChunkLoaded(n2, n4);
                if (!b) {
                    return Material.SPONGE;
                }
                world3 = world;
                n3 = intValue;
                n5 = intValue2;
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return world3.getBlockAt(n3, n5, intValue3).getType();
    }
    
    public static boolean Vulcan_j5(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[146]);
    }
    
    public static boolean Vulcan_jt(final Material p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          25723012556028
        //     6: lxor           
        //     7: lstore_1       
        //     8: aload_0        
        //     9: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    12: astore          4
        //    14: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    17: iconst_m1      
        //    18: istore          5
        //    20: astore_3       
        //    21: aload           4
        //    23: invokevirtual   java/lang/String.hashCode:()I
        //    26: aload_3        
        //    27: ifnull          183
        //    30: lookupswitch {
        //          -1188197377: 146
        //            64810: 68
        //          891097464: 107
        //          default: 181
        //        }
        //    64: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    67: athrow         
        //    68: aload           4
        //    70: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    73: bipush          6
        //    75: aaload         
        //    76: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    79: aload_3        
        //    80: ifnull          183
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    89: athrow         
        //    90: ifeq            181
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    99: athrow         
        //   100: iconst_0       
        //   101: istore          5
        //   103: aload_3        
        //   104: ifnonnull       181
        //   107: aload           4
        //   109: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   112: bipush          31
        //   114: aaload         
        //   115: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   118: aload_3        
        //   119: ifnull          183
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   128: athrow         
        //   129: ifeq            181
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   138: athrow         
        //   139: iconst_1       
        //   140: istore          5
        //   142: aload_3        
        //   143: ifnonnull       181
        //   146: aload           4
        //   148: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   151: bipush          106
        //   153: aaload         
        //   154: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   157: aload_3        
        //   158: ifnull          183
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   167: athrow         
        //   168: ifeq            181
        //   171: goto            178
        //   174: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   177: athrow         
        //   178: iconst_2       
        //   179: istore          5
        //   181: iload           5
        //   183: aload_3        
        //   184: ifnull          223
        //   187: tableswitch {
        //                0: 216
        //                1: 216
        //                2: 216
        //          default: 222
        //        }
        //   212: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   215: athrow         
        //   216: iconst_1       
        //   217: ireturn        
        //   218: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   221: athrow         
        //   222: iconst_0       
        //   223: ireturn        
        //    StackMapTable: 00 17 FF 00 40 00 05 07 00 49 04 07 00 30 07 00 75 01 00 01 07 00 11 03 51 07 00 11 43 01 45 07 00 11 03 06 51 07 00 11 43 01 45 07 00 11 03 06 51 07 00 11 43 01 45 07 00 11 03 02 41 01 5C 07 00 11 03 41 07 00 11 03 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  21     64     64     68     Ljava/lang/UnsupportedOperationException;
        //  30     83     86     90     Ljava/lang/UnsupportedOperationException;
        //  68     93     96     100    Ljava/lang/UnsupportedOperationException;
        //  103    122    125    129    Ljava/lang/UnsupportedOperationException;
        //  107    132    135    139    Ljava/lang/UnsupportedOperationException;
        //  142    161    164    168    Ljava/lang/UnsupportedOperationException;
        //  146    171    174    178    Ljava/lang/UnsupportedOperationException;
        //  183    212    212    216    Ljava/lang/UnsupportedOperationException;
        //  187    218    218    222    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0068:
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
    
    public static boolean Vulcan_jO(final Material material) {
        return material.isSolid();
    }
    
    public static boolean Vulcan_L(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[83]);
    }
    
    public static boolean Vulcan_jJ(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/Material;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          118
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          37
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_Y(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[110]);
    }
    
    public static boolean Vulcan_jU(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[60]);
    }
    
    public static boolean Vulcan_je(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[142]);
    }
    
    public static boolean Vulcan_F(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[130]);
    }
    
    public static boolean Vulcan_jc(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[134]);
    }
    
    public static boolean Vulcan_jo(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[58]);
    }
    
    public static boolean Vulcan_jp(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[10]);
    }
    
    public static boolean Vulcan_n(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[46]);
    }
    
    public static boolean Vulcan_h(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[48]);
    }
    
    public static boolean Vulcan_jf(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[116]);
    }
    
    public static boolean Vulcan_v(final Material material) {
        final long n = Vulcan_b.a ^ 0x2423C1A2EB81L;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0059: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0039: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[50])));
                    if (vulcan_j == null) {
                        break Label_0059;
                    }
                    if (b) {
                        break Label_0039;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[119]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_K(final Object[] array) {
        final Material material = (Material)array[0];
        final long n = Vulcan_b.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0079: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[107])));
                    if (vulcan_j == null) {
                        break Label_0079;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[144]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_jg(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[48]);
    }
    
    public static boolean Vulcan_B(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[12]);
    }
    
    public static boolean Vulcan_jv(final Object[] array) {
        final long longValue = (long)array[0];
        final Material material = (Material)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[52])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[113]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_j9(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[94]);
    }
    
    public static boolean Vulcan_j3(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[34]);
    }
    
    public static boolean Vulcan_c(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[104]);
    }
    
    public static boolean Vulcan_J(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[122]);
    }
    
    public static boolean Vulcan_f(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[129]);
    }
    
    public static boolean Vulcan_jr(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[84]);
    }
    
    public static boolean Vulcan_r(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[17]);
    }
    
    public static boolean Vulcan_q(final Object[] array) {
        return ((Material)array[0]).toString().equalsIgnoreCase(Vulcan_b.b[0]);
    }
    
    public static boolean Vulcan_jm(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[70]);
    }
    
    public static boolean Vulcan_p(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[54]);
    }
    
    public static boolean Vulcan_D(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[96]);
    }
    
    public static boolean Vulcan_U(final Object[] array) {
        return ((Material)array[0]).toString().equalsIgnoreCase(Vulcan_b.b[111]);
    }
    
    public static boolean Vulcan_h(final Material material) {
        return material.toString().contains(Vulcan_b.b[86]);
    }
    
    public static boolean Vulcan_jY(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[20]);
    }
    
    public static boolean Vulcan_jx(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[140]);
    }
    
    public static boolean Vulcan_Sj(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[89]);
    }
    
    public static boolean Vulcan_x(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[145]);
    }
    
    public static boolean Vulcan_I(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/block/Block;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    36: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    42: sipush          138
        //    45: aaload         
        //    46: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    49: aload           4
        //    51: ifnull          145
        //    54: ifne            144
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    63: athrow         
        //    64: aload_1        
        //    65: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    70: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    73: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    76: bipush          22
        //    78: aaload         
        //    79: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    82: aload           4
        //    84: ifnull          145
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    93: athrow         
        //    94: ifne            144
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   103: athrow         
        //   104: aload_1        
        //   105: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   110: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   113: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   116: bipush          80
        //   118: aaload         
        //   119: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   122: aload           4
        //   124: ifnull          145
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   133: athrow         
        //   134: ifeq            148
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   143: athrow         
        //   144: iconst_1       
        //   145: goto            149
        //   148: iconst_0       
        //   149: ireturn        
        //    StackMapTable: 00 0D FF 00 3C 00 04 07 00 2F 07 00 3D 04 07 00 30 00 01 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     57     60     64     Ljava/lang/UnsupportedOperationException;
        //  54     87     90     94     Ljava/lang/UnsupportedOperationException;
        //  64     97     100    104    Ljava/lang/UnsupportedOperationException;
        //  94     127    130    134    Ljava/lang/UnsupportedOperationException;
        //  104    137    140    144    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0064:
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
    
    public static boolean Vulcan_jA(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/Material;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          81
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          128
        //    48: ifne            127
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_1        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: iconst_2       
        //    66: aaload         
        //    67: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    70: aload           4
        //    72: ifnull          128
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: ifne            127
        //    85: goto            92
        //    88: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    91: athrow         
        //    92: aload_1        
        //    93: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    96: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    99: bipush          80
        //   101: aaload         
        //   102: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   105: aload           4
        //   107: ifnull          128
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: ifeq            131
        //   120: goto            127
        //   123: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   126: athrow         
        //   127: iconst_1       
        //   128: goto            132
        //   131: iconst_0       
        //   132: ireturn        
        //    StackMapTable: 00 0D FF 00 36 00 04 07 00 2F 07 00 49 04 07 00 30 00 01 07 00 11 03 53 07 00 11 43 01 45 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  58     85     88     92     Ljava/lang/UnsupportedOperationException;
        //  82     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  92     120    123    127    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_R(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[109]);
    }
    
    public static boolean Vulcan_A(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/block/Block;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    36: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    42: bipush          100
        //    44: aaload         
        //    45: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    48: aload           4
        //    50: ifnull          143
        //    53: ifne            142
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    62: athrow         
        //    63: aload_3        
        //    64: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    69: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    72: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    75: iconst_1       
        //    76: aaload         
        //    77: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    80: aload           4
        //    82: ifnull          143
        //    85: goto            92
        //    88: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    91: athrow         
        //    92: ifne            142
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   101: athrow         
        //   102: aload_3        
        //   103: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   108: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   111: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   114: bipush          102
        //   116: aaload         
        //   117: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   120: aload           4
        //   122: ifnull          143
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   131: athrow         
        //   132: ifeq            146
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   141: athrow         
        //   142: iconst_1       
        //   143: goto            147
        //   146: iconst_0       
        //   147: ireturn        
        //    StackMapTable: 00 0D FF 00 3B 00 04 07 00 2F 04 07 00 3D 07 00 30 00 01 07 00 11 03 58 07 00 11 43 01 45 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     56     59     63     Ljava/lang/UnsupportedOperationException;
        //  53     85     88     92     Ljava/lang/UnsupportedOperationException;
        //  63     95     98     102    Ljava/lang/UnsupportedOperationException;
        //  92     125    128    132    Ljava/lang/UnsupportedOperationException;
        //  102    135    138    142    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    public static boolean Vulcan_T(final Material p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          128247068950861
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    11: astore_3       
        //    12: aload_0        
        //    13: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    16: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    19: bipush          10
        //    21: aaload         
        //    22: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    25: aload_3        
        //    26: ifnull          108
        //    29: ifne            107
        //    32: goto            39
        //    35: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    38: athrow         
        //    39: aload_0        
        //    40: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    43: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    46: bipush          79
        //    48: aaload         
        //    49: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    52: aload_3        
        //    53: ifnull          108
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    62: athrow         
        //    63: ifne            107
        //    66: goto            73
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    72: athrow         
        //    73: aload_0        
        //    74: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    77: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    80: bipush          102
        //    82: aaload         
        //    83: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    86: aload_3        
        //    87: ifnull          108
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    96: athrow         
        //    97: ifeq            111
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   106: athrow         
        //   107: iconst_1       
        //   108: goto            112
        //   111: iconst_0       
        //   112: ireturn        
        //    StackMapTable: 00 0D FF 00 23 00 03 07 00 49 04 07 00 30 00 01 07 00 11 03 53 07 00 11 43 01 45 07 00 11 03 53 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  12     32     35     39     Ljava/lang/UnsupportedOperationException;
        //  29     56     59     63     Ljava/lang/UnsupportedOperationException;
        //  39     66     69     73     Ljava/lang/UnsupportedOperationException;
        //  63     90     93     97     Ljava/lang/UnsupportedOperationException;
        //  73     100    103    107    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0039:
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
    
    public static boolean Vulcan_u(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[29]);
    }
    
    public static boolean Vulcan_jB(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[18]);
    }
    
    public static boolean Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final Block block = (Block)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0088: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0063: {
                boolean b;
                try {
                    b = (contains = (contains2 = block.getType().toString().contains(Vulcan_b.b[43])));
                    if (vulcan_j == null) {
                        break Label_0088;
                    }
                    if (b) {
                        break Label_0063;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = block.getType().toString().contains(Vulcan_b.b[92]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_W(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[49]);
    }
    
    public static boolean Vulcan_Sn(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[27]);
    }
    
    public static boolean Vulcan_jl(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[65]);
    }
    
    public static boolean Vulcan_Sa(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[5]);
    }
    
    public static boolean Vulcan_N(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: iconst_4       
        //    38: aaload         
        //    39: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    42: aload           4
        //    44: ifnull          93
        //    47: ifne            92
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    56: athrow         
        //    57: aload_1        
        //    58: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    61: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    64: bipush          91
        //    66: aaload         
        //    67: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    70: aload           4
        //    72: ifnull          93
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: ifeq            96
        //    85: goto            92
        //    88: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    91: athrow         
        //    92: iconst_1       
        //    93: goto            97
        //    96: iconst_0       
        //    97: ireturn        
        //    StackMapTable: 00 09 FF 00 35 00 04 07 00 2F 07 00 49 04 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     50     53     57     Ljava/lang/UnsupportedOperationException;
        //  47     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  57     85     88     92     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0057:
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
    
    public static boolean Vulcan_t(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[98]);
    }
    
    public static boolean Vulcan_O(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          93
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          130
        //    48: ifne            129
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_1        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: sipush          147
        //    68: aaload         
        //    69: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    72: aload           4
        //    74: ifnull          130
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    83: athrow         
        //    84: ifne            129
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    93: athrow         
        //    94: aload_1        
        //    95: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    98: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   101: bipush          35
        //   103: aaload         
        //   104: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   107: aload           4
        //   109: ifnull          130
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   118: athrow         
        //   119: ifeq            133
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   128: athrow         
        //   129: iconst_1       
        //   130: goto            134
        //   133: iconst_0       
        //   134: ireturn        
        //    StackMapTable: 00 0D FF 00 36 00 04 07 00 2F 07 00 49 04 07 00 30 00 01 07 00 11 03 55 07 00 11 43 01 45 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     77     80     84     Ljava/lang/UnsupportedOperationException;
        //  58     87     90     94     Ljava/lang/UnsupportedOperationException;
        //  84     112    115    119    Ljava/lang/UnsupportedOperationException;
        //  94     122    125    129    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_o(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[61]);
    }
    
    public static boolean Vulcan_j2(final Material material) {
        return material.toString().equals(Vulcan_b.b[148]);
    }
    
    public static boolean Vulcan_Sq(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[7]);
    }
    
    public static boolean Vulcan_St(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[71]);
    }
    
    public static boolean Vulcan_j(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[41]);
    }
    
    public static boolean Vulcan_jL(final Object[] array) {
        final Material material = (Material)array[0];
        final long n = Vulcan_b.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[47])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[56]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_Sr(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[3]);
    }
    
    public static boolean Vulcan_C(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[63]);
    }
    
    public static boolean Vulcan_s(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[15]);
    }
    
    public static boolean Vulcan_SD(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[99]);
    }
    
    public static boolean Vulcan_ji(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          115
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          44
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final Material material = (Material)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains = false;
            boolean equals = false;
            Label_0058: {
                boolean b;
                try {
                    b = (equals = (contains = material.toString().contains(Vulcan_b.b[73])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains = (equals = material.toString().equals(Vulcan_b.b[82]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains;
                }
                if (equals) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains = false;
        return contains;
    }
    
    public static boolean Vulcan_Ss(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[144]);
    }
    
    public static boolean Vulcan_m(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: sipush          137
        //    40: aaload         
        //    41: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    44: aload           4
        //    46: ifnull          95
        //    49: ifne            94
        //    52: goto            59
        //    55: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    58: athrow         
        //    59: aload_3        
        //    60: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    63: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    66: bipush          57
        //    68: aaload         
        //    69: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    72: aload           4
        //    74: ifnull          95
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    83: athrow         
        //    84: ifeq            98
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    93: athrow         
        //    94: iconst_1       
        //    95: goto            99
        //    98: iconst_0       
        //    99: ireturn        
        //    StackMapTable: 00 09 FF 00 37 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     52     55     59     Ljava/lang/UnsupportedOperationException;
        //  49     77     80     84     Ljava/lang/UnsupportedOperationException;
        //  59     87     90     94     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0059:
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
    
    public static boolean Vulcan_SV(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[131]);
    }
    
    public static boolean Vulcan_d(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[141]);
    }
    
    public static boolean Vulcan_z(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[128]);
    }
    
    public static boolean Vulcan_k(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[67]);
    }
    
    public static boolean Vulcan_SW(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[66]);
    }
    
    public static boolean Vulcan_jh(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[85]);
    }
    
    public static boolean Vulcan_T(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/block/Block;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    36: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    42: bipush          26
        //    44: aaload         
        //    45: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    48: aload           4
        //    50: ifnull          104
        //    53: ifne            103
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    62: athrow         
        //    63: aload_3        
        //    64: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    69: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    72: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    75: bipush          75
        //    77: aaload         
        //    78: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    81: aload           4
        //    83: ifnull          104
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: ifeq            107
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   102: athrow         
        //   103: iconst_1       
        //   104: goto            108
        //   107: iconst_0       
        //   108: ireturn        
        //    StackMapTable: 00 09 FF 00 3B 00 04 07 00 2F 04 07 00 3D 07 00 30 00 01 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     56     59     63     Ljava/lang/UnsupportedOperationException;
        //  53     86     89     93     Ljava/lang/UnsupportedOperationException;
        //  63     96     99     103    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    public static boolean Vulcan_ja(final Material p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          116340053848200
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    11: astore_3       
        //    12: aload_0        
        //    13: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    16: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    19: bipush          19
        //    21: aaload         
        //    22: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    25: aload_3        
        //    26: ifnull          74
        //    29: ifne            73
        //    32: goto            39
        //    35: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    38: athrow         
        //    39: aload_0        
        //    40: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    43: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    46: bipush          90
        //    48: aaload         
        //    49: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    52: aload_3        
        //    53: ifnull          74
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    62: athrow         
        //    63: ifeq            77
        //    66: goto            73
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    72: athrow         
        //    73: iconst_1       
        //    74: goto            78
        //    77: iconst_0       
        //    78: ireturn        
        //    StackMapTable: 00 09 FF 00 23 00 03 07 00 49 04 07 00 30 00 01 07 00 11 03 53 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  12     32     35     39     Ljava/lang/UnsupportedOperationException;
        //  29     56     59     63     Ljava/lang/UnsupportedOperationException;
        //  39     66     69     73     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0039:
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
    
    public static boolean Vulcan_jj(final Object[] array) {
        final long longValue = (long)array[0];
        final Material material = (Material)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[39])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[40]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_H(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/block/Block;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    36: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    42: bipush          108
        //    44: aaload         
        //    45: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    48: aload           4
        //    50: ifnull          104
        //    53: ifne            103
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    62: athrow         
        //    63: aload_3        
        //    64: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    69: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    72: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    75: bipush          32
        //    77: aaload         
        //    78: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    81: aload           4
        //    83: ifnull          104
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: ifeq            107
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   102: athrow         
        //   103: iconst_1       
        //   104: goto            108
        //   107: iconst_0       
        //   108: ireturn        
        //    StackMapTable: 00 09 FF 00 3B 00 04 07 00 2F 04 07 00 3D 07 00 30 00 01 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     56     59     63     Ljava/lang/UnsupportedOperationException;
        //  53     86     89     93     Ljava/lang/UnsupportedOperationException;
        //  63     96     99     103    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0063:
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
    
    public static boolean Vulcan_y(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/Material;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          59
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          21
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_Sw(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[77]);
    }
    
    public static boolean Vulcan_Q(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[95]);
    }
    
    public static boolean Vulcan_SS(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[55]);
    }
    
    public static boolean Vulcan_e(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[8]);
    }
    
    public static boolean Vulcan_v(final Object[] array) {
        return ((Block)array[0]).getType().toString().equals(Vulcan_b.b[9]);
    }
    
    public static boolean Vulcan_jM(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[80]);
    }
    
    public static boolean Vulcan_S(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[64]);
    }
    
    public static boolean Vulcan_js(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          114
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          14
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_SK(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[105]);
    }
    
    public static boolean Vulcan_M(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[101]);
    }
    
    public static boolean Vulcan_jX(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[132]);
    }
    
    public static boolean Vulcan_w(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[28]);
    }
    
    public static boolean Vulcan_V(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[78]);
    }
    
    public static boolean Vulcan_jV(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/Material;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          23
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          164
        //    48: ifne            163
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_1        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          74
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    71: aload           4
        //    73: ifnull          164
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifne            163
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: aload_1        
        //    94: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    97: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   100: bipush          112
        //   102: aaload         
        //   103: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   106: aload           4
        //   108: ifnull          164
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   117: athrow         
        //   118: ifne            163
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   127: athrow         
        //   128: aload_1        
        //   129: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   132: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //   135: bipush          24
        //   137: aaload         
        //   138: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   141: aload           4
        //   143: ifnull          164
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   152: athrow         
        //   153: ifeq            167
        //   156: goto            163
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   162: athrow         
        //   163: iconst_1       
        //   164: goto            168
        //   167: iconst_0       
        //   168: ireturn        
        //    StackMapTable: 00 11 FF 00 36 00 04 07 00 2F 07 00 49 04 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        //  83     111    114    118    Ljava/lang/UnsupportedOperationException;
        //  93     121    124    128    Ljava/lang/UnsupportedOperationException;
        //  118    146    149    153    Ljava/lang/UnsupportedOperationException;
        //  128    156    159    163    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_S5(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/block/Block;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    36: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    42: sipush          136
        //    45: aaload         
        //    46: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    49: aload           4
        //    51: ifnull          105
        //    54: ifne            104
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    63: athrow         
        //    64: aload_3        
        //    65: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //    70: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    73: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    76: bipush          72
        //    78: aaload         
        //    79: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    82: aload           4
        //    84: ifnull          105
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    93: athrow         
        //    94: ifeq            108
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   103: athrow         
        //   104: iconst_1       
        //   105: goto            109
        //   108: iconst_0       
        //   109: ireturn        
        //    StackMapTable: 00 09 FF 00 3C 00 04 07 00 2F 04 07 00 3D 07 00 30 00 01 07 00 11 03 59 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     57     60     64     Ljava/lang/UnsupportedOperationException;
        //  54     87     90     94     Ljava/lang/UnsupportedOperationException;
        //  64     97     100    104    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0064:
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
    
    public static boolean Vulcan_Z(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[117]);
    }
    
    public static boolean Vulcan__(final Object[] array) {
        return ((Material)array[0]).toString().equals(Vulcan_b.b[13]);
    }
    
    public static boolean Vulcan_g(final Object[] array) {
        return ((Block)array[0]).getType().toString().contains(Vulcan_b.b[68]);
    }
    
    public static boolean Vulcan_jP(final Object[] array) {
        return ((Material)array[0]).toString().equalsIgnoreCase(Vulcan_b.b[139]);
    }
    
    public static boolean Vulcan_jd(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          36
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_3        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          25
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 04 07 00 49 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_a(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/Material;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_b.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    37: bipush          69
        //    39: aaload         
        //    40: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    43: aload           4
        //    45: ifnull          94
        //    48: ifne            93
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: aload_1        
        //    59: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    62: getstatic       me/frep/vulcan/spigot/Vulcan_b.b:[Ljava/lang/String;
        //    65: bipush          87
        //    67: aaload         
        //    68: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //    71: aload           4
        //    73: ifnull          94
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    82: athrow         
        //    83: ifeq            97
        //    86: goto            93
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_b.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    92: athrow         
        //    93: iconst_1       
        //    94: goto            98
        //    97: iconst_0       
        //    98: ireturn        
        //    StackMapTable: 00 09 FF 00 36 00 04 07 00 2F 07 00 49 04 07 00 30 00 01 07 00 11 03 54 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  48     76     79     83     Ljava/lang/UnsupportedOperationException;
        //  58     86     89     93     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static boolean Vulcan_l(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[143]);
    }
    
    public static boolean Vulcan_jW(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[11]);
    }
    
    public static boolean Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final Material material = (Material)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[124])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[45]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_jQ(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[76]);
    }
    
    public static boolean Vulcan_E(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[88]);
    }
    
    public static boolean Vulcan_G(final Object[] array) {
        final Material material = (Material)array[0];
        final long n = Vulcan_b.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[127])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[51]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    public static boolean Vulcan_j6(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[121]);
    }
    
    public static boolean Vulcan_j7(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[133]);
    }
    
    public static boolean Vulcan_P(final Object[] array) {
        return ((Material)array[0]).toString().contains(Vulcan_b.b[123]);
    }
    
    public static boolean Vulcan_j_(final Object[] array) {
        final long longValue = (long)array[0];
        final Material material = (Material)array[1];
        final long n = Vulcan_b.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0078: {
            boolean contains2 = false;
            boolean contains = false;
            Label_0058: {
                boolean b;
                try {
                    b = (contains = (contains2 = material.toString().contains(Vulcan_b.b[53])));
                    if (vulcan_j == null) {
                        break Label_0078;
                    }
                    if (b) {
                        break Label_0058;
                    }
                    return false;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    contains2 = (contains = material.toString().contains(Vulcan_b.b[38]));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return contains2;
                }
                if (!contains) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        contains2 = false;
        return contains2;
    }
    
    private Vulcan_b() {
        throw new UnsupportedOperationException(Vulcan_b.b[135]);
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(-5187803600130370114L, 2792222959002724990L, MethodHandles.lookup().lookupClass()).a(176784600196106L);
        final String[] array = null;
        final long n = Vulcan_b.a ^ 0x740B634D2A8DL;
        Vulcan_c(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[149];
        int n2 = 0;
        String s;
        int n3 = (s = "\u0000¨\u0014[¦\u00c1^±\b\u00e0\u0084\u00c6\u0096\u0082s»\u0095\b\u0016!\u00cd\u009c? \tW\ba\u001c\u00d5g¬g\u00f9)\b\u00d7³«\u00cd\u007f\u00c4\u00ff_\b\u00d7³«\u00cd\u007f\u00c4\u00ff_\b4\u0094\u0099\u0001l\u00cfL\u0094\b\u00ca\u0006? /^\u009cz\u0010!!\u00d1\u00e7°³7\u000f\u0019R\u001b\u00d0\u0080P\u00c5\u0095\u0010»\u0080KA\u008a\u00eb\u009e\u009ew \u0086f\b\u00e3Q \b\u0089\u009f\u008a=v¶\u0003\u00cc\b9\u00ed60\u00daN¿R\u0010\u009a»Y\u0097j\u001ek#\u009c\u00cd\u001cy°\u008f!^\b\u00c5\u009d\t¾±2\u001b¹\u0010\u00da\u0011\u0082\u00de\u00db\u00f6²¼N\u00cak\u00e1\u00e11t*\u0018\u000bx\u0015n\u008aY³\u0014\u00ad.\u0085\u00e2\u0087\u00e5)©\u008c¿\u0003¡{B\u00e3s\b\u00f0Y\\\u0003G\u00f0\u0099\u00df\bv\u0018\u00f6#J\u008bh7\u00109L\u00feY>\u00e13\u0017h\u00c0\u0000~\u00f6\u0017\u0013\t\b¾\u001e\u000b³\u00fa\u00c3'\u0081\b\u00c5¬·5\u00c9w\u00da\u00f1\b\u009f«\\\u0098&\u00ffY\u00ec\b\u0016!\u00cd\u009c? \tW\b\u00e5\u00cb\u00dbL\u0019\u0007:\u00c2\u0010@H>M\u00ca\u001d.4\u00c6\\/?b-#D\u0010F\u0080\u000bG\u00ef\u00d7\u00d0\u007f½yR\u001a6«\u0000\u00fb\b¾\u001e\u000b³\u00fa\u00c3'\u0081\b\u008b\u009f\u008f,\u00e6\u00e3e\u00cb\b\u001c\u00e1¡[\u00ed\u0097:±\b\u00f5\u00c1\u0007\u009a\u00d3\u00f23\u00c4\b\u00c2\u00c8\u0001\u00e5xBh\u0003\u0010¦\n\\\u0088+k\r>\u00dd\u0085D\u0084@hD9\b\u009f«\\\u0098&\u00ffY\u00ec\bo \\T\u009d\u0082\u0001\u008a\b\u001c,\u009bA\u00d0\\:B\u0010\u00d2¢\u00fd¯\u00e8l\u0087\u0081\u0093\u0000C\u0018©n\u0003\u001d\u0010\u00e7¼P\u0096~\u00ec*$\u00c83¾\u00ef\u00e74\u00e7®\bW\u008feµ\u009fA\u0095\u0099\b\u001f\u0086\u008b\u00f3\u0097c\u0099\u00c1\b¢\u00cb\u00c9y\u0088\u000e\u000b&\b\u00c5¬·5\u00c9w\u00da\u00f1\u0010\u00f7j©\u00e3S½\u00d18`\u00d2\b\u0003E\u001c\u0098j\b\u009fc*\u00d0\u0003e\u00c8R\b¤\u0003\tG>³±2\u0010\u001d&\u00ddy\u0003\u00fe¤M¥\u00f4\f\u009fL¼\u00d6°\bH\u009a\u0003 §¾|\u00c5\b;\u0011 n½\u00ef\u0084\u0095\b\u00ea©\u00db\u00d0\u0001¸9µ\b\u00ea\u00d8\f(\u0088!o<\u0010A¾w²\u00de\u00807B½%\u0011\u008eªm¼\u0019\b\n\u0003\u008c\u00d9\u00f9s\u0000\u00fc\b\u00fa¨r5\u0094\u0017\u00fb°\bh\u0012²0D\u00e3S\u00e4\bS\u00f7Yµ\u000b\u0010N¸\b»\u001c\u00ddx7\u00cd\u00c4E\be9\u00d9S\u0005\u0014\u00e4}\b\u0003¿\u00d0\u001b$\u0094U\\\u0018\u0018\u00df\u00e1\u00f5£)®p\u0094\u008c3¦(\u0098r\u0082\u00fcp_\u0083\u0097\u0091\u000f´\u0010\u00e5\u00ffa<µB}\u00fb'Ydi\u00c3_\u00921\b;¼\u0003E\u008b\u00d8§¹\u0010\u00ad\u001ar\b\u00dd\u00fdjEi1\u001cºDº\u00f8\u00d8\b\u00f9\u0088S\u00da\u00fdaº\u00dd\b\u0007\u00d8¥¥\u00f3\u00da\u008fy\u0010\n\u0094\u00f3\u00e3\u00e9X\u008c\u0090{\u0019i\u00f5\u00e0k\u0017`\u0010\u0092\u00c0\u00ad·\u00c1\u0017eK\u00e4\u0086§83·\u00fb\u0088\b\u008b\u009f\u008f,\u00e6\u00e3e\u00cb\b3\u00f6\t~\u00de\u0004\u000eU\u0018\u001f\u00cc@\r\u00c9\"<\u00840¢®\u009c\u009c\u001c±\\©\u0099\u00e43\u0001©\\\u009a\b\\\u00ff\u00da!\u00c6\u007f(P\b\u008d\u00ca\u00e5knx\\\u0002\u0010@'\b\u0086\u00ca5\u00f7§\u00d4X\u00f7zJ±Hp\u0010\u00f7j©\u00e3S½\u00d18`\u00d2\b\u0003E\u001c\u0098j\b\u0015V\u0010\u008ce#¬\u009a\b&¦]¬\u008e<\u00c7q\u0010\u0019\u0080\u009dS\u00d5\u00c9k \u00dfY.\u0090\u00c0\u00fb\u00110\b³«\u00e6\u00c0\u00fbLv©\b \u00ccxº±\u00f5[s\b\u0088^xZ\u0004\u008d\u0085K\b\u001c\u00e1¡[\u00ed\u0097:±\b\u00e0\u0084\u00c6\u0096\u0082s»\u0095\u0010»\u0080KA\u008a\u00eb\u009e\u009ew \u0086f\b\u00e3Q \bl\u00f9O´\u00e37\u00e0\u00c4\b \u009f>jJ\u0097wI\b\u0003¿\u00d0\u001b$\u0094U\\\bN\u0018R\u00e3#\u00d0\u00e6°\b3\u00f6\t~\u00de\u0004\u000eU\b\u0094d&\u0092m{\u008e5\b\u008d\u00ca\u00e5knx\\\u0002\b\u00d2*d§½7\u00fc\u00fb\b\u00d2¢\u0096»4\u00dcq\u00e2\b³«\u00e6\u00c0\u00fbLv©\bN\u0012\u00d0p\u00ee±\u00df\u00f2\b~:]\u009e\u0095\u00ef\u0014\u0092\b?1\u00f0\f\u0002\u00e8\u00d6\u00c4\u0010$\u00c2/\u00c1³`0~IF¶&\u00eda\u0017\u0098\u0010\u000e\u0092\u000f}L\u00e6'\u00fd\u008a&\u00daC\u0007$\u0003´\u0010\u00ea\u00d6Gw'R\u0014\u009bHtgU2\u00ea\u00c7°\b\u0084$\u0005-\u008dq¼:\b?1\u00f0\f\u0002\u00e8\u00d6\u00c4\b\u00d1\u001c\t\u00c4\u0080\u0011\f[\b\u0089\u009f\u008a=v¶\u0003\u00cc\u0010\u001fw2]y\u009c\u00e3cs#s03\u0084\u008f\u00e5\be9\u00d9S\u0005\u0014\u00e4}\b\u0015f¢\u00df\u00c3\u00073W\b¿g¸h¡\r«\u00fd\b\u00f3\u009c!£D\u00f8Rq\u0010\u009d\u00fd\u0085\u0097c\u00e4A\u00cc/\u00cf5¼)\u00d7G\u00d2\b\u00d0¤\u0004\u00185p\u00dc\u00f6\b;¼\u0003E\u008b\u00d8§¹\b\u0084q\r\u0081\u00e1\u001a.\u00d8\b7\u00ad¾;'\u00c8I\u00f6\u0018\u000bx\u0015n\u008aY³\u0014\u00ad.\u0085\u00e2\u0087\u00e5)©\u008c¿\u0003¡{B\u00e3s\u0010\u00d7\u001a\u00eaº\u00e5\u00eeg7\u007f\u0003\u0007\u00d4H¸\u0081u\b\u00c0o\u00deo\u00f0\u0093\u00ea'\u0010\u0092\u00c0\u00ad·\u00c1\u0017eK\u00e4\u0086§83·\u00fb\u0088\u0010\u0093¿e¢qt\u0093·\u0084\u000e\u00cd\u0085l¦\u008b\u00e1\b\u00c1aL?\u00db\u0080]U\b\u00c5\u009d\t¾±2\u001b¹\u0010+3\u00f9\u0093`\u00c9o/\u0091·\u00efT\u00f5\b(\u0013\b\u00ea\u00d8\f(\u0088!o<\b\u00f1c\u008f\u0088\u008fg\u00ed\u000e\u0010¹\u001a P\u00c9\u0090)n¡kQ\u0093=\u00f8\u0093\u00ca\u0010/\u00cb\u00cdvF\u00cd>wD\fQx(I\u00e2n\b,\u00e9\u0096\u000e@\u00d7\u00cfH\bR[`@¢\u0095\u0003°\b\t\u0004&¬KL\u0087\u0010\bR,¸\u00d0\u0094G\u0017\u00c0\u0010°¨[\u007f\u001c\u00cal\u0089©c¯º\u008bG»p\u0010\u001f\u00cc@\r\u00c9\"<\u0084)Bb\u00ea¡\u001d\u001b\u00d6\u0010D\u0080º¢J©(\u00cbj\u0091\u00d1\u0098\u001d;pµ\b\u001d\u0007\u0091¯2\u008e\u00ce5\bk\u00fd\u001a©O\u0086L\u00f0\u0010@H>M\u00ca\u001d.4\u00c6\\/?b-#D\b\u00eb,\u009dmS|\u0015\u0082\b\u00cd\u00e2J\u0005\u008a2zF8¿³\u0092\u00ef\u0007\"\u009eC\u009az\u00076\u00ce\u0019D~\u00f1®\u00faW\u00deP/\u0092]S\u008eP4\u0089½5?£\u0005\u00e8\u0016\u0012\u00ad\u00fb\u00da\u00d5\u0014\u000f\u00d3l©m«»\u00e2\t©\u009e\u00911\b:Ly[\u0016§z0\u0018\u0003g\u00cf\u009c\u0083\u00c5\u0007¿>\u008d¦EH\u00122\u0089r\u008fJ\f\u00c8\u0005+¿\bl\u00f9O´\u00e37\u00e0\u00c4\u0010\u00e7¼P\u0096~\u00ec*$\u00c83¾\u00ef\u00e74\u00e7®\b\u00de\u001f\u0098M\u0080\u00c1T\u00cd\bk\u00fd\u001a©O\u0086L\u00f0\u0010\u00adI]»Z\u0089¥\u009fK\u00f8=\u00cb\u008d\u00ed\u00e7\u0002\u0010°\u00c1\u00fb\u0005»\u00fd\u0001\u00e7¼\u00dc@|\u00d7\u00ee]z\b\u00d0¤\u0004\u00185p\u00dc\u00f6\b\u00d2¢\u0096»4\u00dcq\u00e2\b\u00d98f\u00f3\u00e4\u00d7\u001f¼").length();
        int n4 = 8;
        int n5 = -1;
    Label_0148:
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
                                continue Label_0148;
                            }
                            n3 = (s = "\u00c4\u0090\rA\u00181d¾\u0097w¿A©¢]\u0095\u0010\u00df¹\u0016\u0092$~\u00ca\u00c8y\u0012\u0091/\u008ems\u0011").length();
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
                            break Label_0148;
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
        Vulcan_b.Vulcan_a = new ArrayList();
        Vulcan_b.Vulcan_t = new ArrayList();
        Vulcan_b.Vulcan_a.add("");
        final List vulcan_a = Vulcan_b.Vulcan_a;
        final String[] b3 = Vulcan_b.b;
        vulcan_a.add(b3[33]);
        Vulcan_b.Vulcan_a.add(b3[120]);
        Vulcan_b.Vulcan_a.add(b3[16]);
        Vulcan_b.Vulcan_a.add(b3[103]);
        Vulcan_b.Vulcan_a.add(b3[125]);
        Vulcan_b.Vulcan_a.add(b3[62]);
        Vulcan_b.Vulcan_a.add(b3[97]);
        Vulcan_b.Vulcan_a.add(b3[42]);
        Vulcan_b.Vulcan_a.add(b3[30]);
        Vulcan_b.Vulcan_a.add(b3[126]);
    }
    
    public static void Vulcan_c(final String[] vulcan_Z) {
        Vulcan_b.Vulcan_Z = vulcan_Z;
    }
    
    public static String[] Vulcan_u() {
        return Vulcan_b.Vulcan_Z;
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
