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
import org.bukkit.util.NumberConversions;
import java.util.List;
import java.util.function.Predicate;
import org.bukkit.GameMode;
import io.github.repooper.packetevents.utils.player.ClientVersion;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.function.Function;

public enum Vulcan_D
{
    public static final Vulcan_D TPS;
    public static final Vulcan_D CHUNK;
    public static final Vulcan_D JOINED;
    public static final Vulcan_D CAKE;
    public static final Vulcan_D BAMBOO;
    public static final Vulcan_D ENTITY_CRAM_FIX;
    public static final Vulcan_D AROUND_SLIME;
    public static final Vulcan_D SIGN;
    public static final Vulcan_D PRESSURE_PLATE;
    public static final Vulcan_D SWIMMING;
    public static final Vulcan_D SWIMMING_JESUS;
    public static final Vulcan_D COLLIDING_HORIZONTALLY;
    public static final Vulcan_D DRIPSTONE;
    public static final Vulcan_D HIGH_FLY_SPEED;
    public static final Vulcan_D GLITCHED_BLOCKS_ABOVE;
    public static final Vulcan_D PROJECTILE_DAMAGE;
    public static final Vulcan_D CHEST;
    public static final Vulcan_D ATTACK_DAMAGE;
    public static final Vulcan_D SKULL;
    public static final Vulcan_D EXPLOSION;
    public static final Vulcan_D STAIRS;
    public static final Vulcan_D HIGH_LEVITATION;
    public static final Vulcan_D FENCE_GATE;
    public static final Vulcan_D POWDER_SNOW;
    public static final Vulcan_D DRAGON_DAMAGE;
    public static final Vulcan_D JUMP_BOOST_RAN_OUT;
    public static final Vulcan_D LAGGED_NEAR_GROUND;
    public static final Vulcan_D SNOW;
    public static final Vulcan_D NETHERITE_ARMOR;
    public static final Vulcan_D FAST_ZERO;
    public static final Vulcan_D JOINED_CHUNK_LOAD;
    public static final Vulcan_D NEAR_SOLID;
    public static final Vulcan_D CAMPFIRE;
    public static final Vulcan_D CANCELLED_MOVE;
    public static final Vulcan_D CARPET;
    public static final Vulcan_D FLOWER_POT;
    public static final Vulcan_D EMPTIED_BUCKET;
    public static final Vulcan_D END_ROD;
    public static final Vulcan_D HOPPER;
    public static final Vulcan_D CHAIN;
    public static final Vulcan_D DOOR;
    public static final Vulcan_D PICKED_UP_ITEM;
    public static final Vulcan_D ANVIL;
    public static final Vulcan_D LAGGED_NEAR_GROUND_MODERN;
    public static final Vulcan_D FULLY_SUBMERGED;
    public static final Vulcan_D RESPAWN;
    public static final Vulcan_D ICE;
    public static final Vulcan_D BED;
    public static final Vulcan_D SLAB;
    public static final Vulcan_D HIGH_JUMP_BOOST;
    public static final Vulcan_D LILY_PAD;
    public static final Vulcan_D HIGH_SPEED;
    public static final Vulcan_D WALL;
    public static final Vulcan_D SWEET_BERRIES;
    public static final Vulcan_D CONDUIT;
    public static final Vulcan_D PLACED_WEB;
    public static final Vulcan_D PISTON;
    public static final Vulcan_D CHORUS_FRUIT;
    public static final Vulcan_D ENDER_PEARL;
    public static final Vulcan_D NEAR_GROUND;
    public static final Vulcan_D SLEEPING;
    public static final Vulcan_D SOUL_SPEED;
    public static final Vulcan_D TRAPDOOR;
    public static final Vulcan_D FISHING_ROD;
    public static final Vulcan_D PLUGIN_LOAD;
    public static final Vulcan_D RIPTIDE;
    public static final Vulcan_D FIREWORK;
    public static final Vulcan_D SPECTATOR;
    public static final Vulcan_D CAULDRON;
    public static final Vulcan_D ENTITY_COLLISION;
    public static final Vulcan_D DEATH;
    public static final Vulcan_D DEPTH_STRIDER;
    public static final Vulcan_D LEVITATION;
    public static final Vulcan_D FROZEN;
    public static final Vulcan_D DIGGING;
    public static final Vulcan_D BLOCK_BREAK;
    public static final Vulcan_D PLACING;
    public static final Vulcan_D SPEED_RAN_OUT;
    public static final Vulcan_D ATTRIBUTE_MODIFIER;
    public static final Vulcan_D SERVER_POSITION;
    public static final Vulcan_D SERVER_POSITION_FAST;
    public static final Vulcan_D SERVER_POSITION_FAST_FAST;
    public static final Vulcan_D CANCELLED_PLACE;
    public static final Vulcan_D BLOCK_PLACE;
    public static final Vulcan_D BLOCK_PLACE_FAST;
    public static final Vulcan_D SWIMMING_ON_OLD_VERSION;
    public static final Vulcan_D FULLY_STUCK;
    public static final Vulcan_D PLACED_CLIMBABLE;
    public static final Vulcan_D PARTIALLY_STUCK;
    public static final Vulcan_D NOT_MOVING;
    public static final Vulcan_D PLACED_SLIME;
    public static final Vulcan_D FIREBALL;
    public static final Vulcan_D WORLD_CHANGE;
    public static final Vulcan_D FALL_DAMAGE;
    public static final Vulcan_D ILLEGAL_BLOCK;
    public static final Vulcan_D HONEY;
    public static final Vulcan_D SCAFFOLDING;
    public static final Vulcan_D HALF_BLOCK;
    public static final Vulcan_D SHULKER;
    public static final Vulcan_D GLIDING;
    public static final Vulcan_D GLIDING_TEST;
    public static final Vulcan_D ELYTRA;
    public static final Vulcan_D VELOCITY;
    public static final Vulcan_D DEAD;
    public static final Vulcan_D WEB;
    public static final Vulcan_D SOUL_SAND;
    public static final Vulcan_D CINEMATIC;
    public static final Vulcan_D FAST;
    public static final Vulcan_D LENIENT_SCAFFOLDING;
    public static final Vulcan_D WINDOW_CLICK;
    public static final Vulcan_D DROPPED_ITEM;
    public static final Vulcan_D CANCELLED_BREAK;
    public static final Vulcan_D MYTHIC_MOB;
    public static final Vulcan_D CREATIVE;
    public static final Vulcan_D AUTOCLICKER_NON_DIG;
    public static final Vulcan_D AUTOCLICKER;
    public static final Vulcan_D COLLIDING_VERTICALLY;
    public static final Vulcan_D SLOW_FALLING;
    public static final Vulcan_D BUBBLE_COLUMN;
    public static final Vulcan_D FENCE;
    public static final Vulcan_D JUMP_BOOST;
    public static final Vulcan_D FLIGHT;
    public static final Vulcan_D COMBO_MODE;
    public static final Vulcan_D DOLPHINS_GRACE;
    public static final Vulcan_D TELEPORT;
    public static final Vulcan_D SERVER_VERSION;
    public static final Vulcan_D KELP;
    public static final Vulcan_D CLIENT_VERSION;
    public static final Vulcan_D SLIME;
    public static final Vulcan_D BOAT;
    public static final Vulcan_D BUKKIT_VELOCITY;
    public static final Vulcan_D SEA_PICKLE;
    public static final Vulcan_D SEAGRASS;
    public static final Vulcan_D TURTLE_EGG;
    public static final Vulcan_D SHULKER_BOX;
    public static final Vulcan_D WATERLOGGED;
    public static final Vulcan_D CLIMBABLE;
    public static final Vulcan_D LIQUID;
    public static final Vulcan_D GLASS_PANE;
    public static final Vulcan_D FARMLAND;
    public static final Vulcan_D VEHICLE;
    public static final Vulcan_D VOID;
    private final Function Vulcan_C;
    private static final Vulcan_D[] Vulcan_A;
    private static int[] Vulcan_B;
    private static final long a;
    
    private Vulcan_D(final String name, final int ordinal, final Function vulcan_C) {
        this.Vulcan_C = vulcan_C;
    }
    
    public Function Vulcan_h() {
        return this.Vulcan_C;
    }
    
    private static Boolean lambda$static$141(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          19060294241431
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: iconst_0       
        //    13: anewarray       Ljava/lang/Object;
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_Q:([Ljava/lang/Object;)Z
        //    19: aload_3        
        //    20: ifnull          102
        //    23: ifeq            85
        //    26: goto            33
        //    29: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    32: athrow         
        //    33: aload_0        
        //    34: iconst_0       
        //    35: anewarray       Ljava/lang/Object;
        //    38: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    41: iconst_0       
        //    42: anewarray       Ljava/lang/Object;
        //    45: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //    48: ldc2_w          -70.0
        //    51: dcmpg          
        //    52: aload_3        
        //    53: ifnull          82
        //    56: goto            63
        //    59: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: ifge            81
        //    66: goto            73
        //    69: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: iconst_1       
        //    74: goto            121
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: iconst_0       
        //    82: goto            121
        //    85: aload_0        
        //    86: iconst_0       
        //    87: anewarray       Ljava/lang/Object;
        //    90: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    93: iconst_0       
        //    94: anewarray       Ljava/lang/Object;
        //    97: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   100: dconst_0       
        //   101: dcmpg          
        //   102: aload_3        
        //   103: ifnull          117
        //   106: ifge            120
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iconst_1       
        //   117: goto            121
        //   120: iconst_0       
        //   121: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   124: areturn        
        //    StackMapTable: 00 10 FF 00 1D 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 59 07 00 B7 43 01 45 07 00 B7 03 43 07 00 B7 03 40 01 02 50 01 49 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     26     29     33     Ljava/lang/RuntimeException;
        //  23     56     59     63     Ljava/lang/RuntimeException;
        //  33     66     69     73     Ljava/lang/RuntimeException;
        //  63     77     77     81     Ljava/lang/RuntimeException;
        //  102    109    112    116    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0033:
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
    
    private static Boolean lambda$static$140(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x1034419D94AAL;
        final int[] vulcan_a = Vulcan_a();
        Label_0088: {
            int vulcan_K = 0;
            Label_0077: {
                int n3 = 0;
                Label_0047: {
                    Vulcan_eR vulcan_eR2 = null;
                    Label_0039: {
                        try {
                            vulcan_eR2 = vulcan_eR;
                            if (vulcan_a == null) {
                                break Label_0047;
                            }
                            final int n2 = 0;
                            final Object[] array = new Object[n2];
                            final Player player = vulcan_eR.Vulcan_h(array);
                            final Entity entity = player.getVehicle();
                            if (entity == null) {
                                break Label_0039;
                            }
                            break Label_0077;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final int n2 = 0;
                            final Object[] array = new Object[n2];
                            final Player player = vulcan_eR.Vulcan_h(array);
                            final Entity entity = player.getVehicle();
                            if (entity != null) {
                                break Label_0077;
                            }
                            vulcan_eR2 = vulcan_eR;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        n3 = (vulcan_K = vulcan_eR2.Vulcan_p(new Object[0]).Vulcan_K(new Object[0]));
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_K != 0);
                        }
                        final int n4 = 25;
                        if (n3 < n4) {
                            break Label_0077;
                        }
                        break Label_0088;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n4 = 25;
                    if (n3 >= n4) {
                        break Label_0088;
                    }
                    vulcan_K = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_K != 0);
        }
        int vulcan_K = 0;
        return (boolean)(vulcan_K != 0);
    }
    
    private static Boolean lambda$static$139(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x780B4B23AE3AL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_y = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_y = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_y != 0);
                    }
                    final int n3 = 20;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 20;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_y = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_y != 0);
        }
        int vulcan_y = 0;
        return (boolean)(vulcan_y != 0);
    }
    
    private static Boolean lambda$static$138(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_f(new Object[0]);
    }
    
    private static Boolean lambda$static$137(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x1DE6F24E972AL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan__ = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan__ = vulcan_eR.Vulcan_p(new Object[0]).Vulcan__(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan__ != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan__ = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan__ != 0);
        }
        int vulcan__ = 0;
        return (boolean)(vulcan__ != 0);
    }
    
    private static Boolean lambda$static$136(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          41077580261623
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yl:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          78
        //    31: ifne            77
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:([Ljava/lang/Object;)Z
        //    56: aload_3        
        //    57: ifnull          78
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: ifeq            81
        //    70: goto            77
        //    73: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: iconst_1       
        //    78: goto            82
        //    81: iconst_0       
        //    82: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    85: areturn        
        //    StackMapTable: 00 09 FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     70     73     77     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$135(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x195011F63194L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_W = 0;
            Label_0071: {
                int vulcan_HO = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_HO = (vulcan_W = (Vulcan_sT.Vulcan_W(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_W = (vulcan_HO = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HO(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_W != 0);
                        }
                        final int n3 = 30;
                        if (vulcan_HO < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 30;
                    if (vulcan_HO >= n3) {
                        break Label_0082;
                    }
                    vulcan_W = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_W != 0);
        }
        int vulcan_W = 0;
        return (boolean)(vulcan_W != 0);
    }
    
    private static Boolean lambda$static$134(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          25724078978819
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yL:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_x:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          60
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$133(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_V(new Object[0]);
    }
    
    private static Boolean lambda$static$132(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_L(new Object[0]);
    }
    
    private static Boolean lambda$static$131(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_l(new Object[0]);
    }
    
    private static Boolean lambda$static$130(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x2190AE527E45L;
        final int[] vulcan_a = Vulcan_a();
        Label_0055: {
            int vulcan_t0 = 0;
            Label_0044: {
                int n2;
                try {
                    n2 = (vulcan_t0 = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_t0(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_t0 != 0);
                    }
                    final int n3 = Vulcan__j.Vulcan_rg;
                    if (n2 < n3) {
                        break Label_0044;
                    }
                    break Label_0055;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = Vulcan__j.Vulcan_rg;
                    if (n2 >= n3) {
                        break Label_0055;
                    }
                    vulcan_t0 = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_t0 != 0);
        }
        int vulcan_t0 = 0;
        return (boolean)(vulcan_t0 != 0);
    }
    
    private static Boolean lambda$static$129(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yx(new Object[0]);
    }
    
    private static Boolean lambda$static$128(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          11519784175126
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yR:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_c:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          65
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$127(final Vulcan_eR vulcan_eR) {
        final long l = Vulcan_D.a ^ 0x1D3154684B50L ^ 0x7B8A529E09DFL;
        final int[] vulcan_a = Vulcan_a();
        boolean vulcan_d = false;
        Label_0189: {
            Label_0167: {
                ClientVersion clientVersion2 = null;
                ClientVersion clientVersion4 = null;
                Label_0125: {
                    ClientVersion vulcan_z = null;
                    ClientVersion clientVersion3 = null;
                    Label_0107: {
                        Label_0068: {
                            ClientVersion clientVersion;
                            try {
                                clientVersion = (vulcan_z = (clientVersion2 = Vulcan_eS.Vulcan_z(new Object[] { l, vulcan_eR.Vulcan_h(new Object[0]) })));
                                if (vulcan_a == null) {
                                    break Label_0107;
                                }
                                if (clientVersion != null) {
                                    break Label_0068;
                                }
                                break Label_0189;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (clientVersion == null) {
                                    break Label_0189;
                                }
                                clientVersion2 = (vulcan_z = Vulcan_eS.Vulcan_z(new Object[] { l, vulcan_eR.Vulcan_h(new Object[0]) }));
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            clientVersion3 = (clientVersion4 = ClientVersion.UNRESOLVED);
                            if (vulcan_a == null) {
                                break Label_0167;
                            }
                            if (vulcan_z != clientVersion3) {
                                break Label_0125;
                            }
                            break Label_0167;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (vulcan_z == clientVersion3) {
                            break Label_0167;
                        }
                        clientVersion2 = Vulcan_eS.Vulcan_z(new Object[] { l, vulcan_eR.Vulcan_h(new Object[0]) });
                        clientVersion4 = ClientVersion.v_1_9;
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    vulcan_d = clientVersion2.Vulcan_d(clientVersion4);
                    if (vulcan_a == null) {
                        return vulcan_d;
                    }
                    if (!vulcan_d) {
                        break Label_0189;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            return vulcan_d;
        }
        return vulcan_d;
    }
    
    private static Boolean lambda$static$126(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_i(new Object[0]);
    }
    
    private static Boolean lambda$static$125(final Vulcan_eR vulcan_eR) {
        return Vulcan_sT.Vulcan_i(new Object[0]);
    }
    
    private static Boolean lambda$static$124(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          131590483357512
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)I
        //    27: aload_3        
        //    28: ifnull          80
        //    31: bipush          10
        //    33: if_icmplt       79
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_e:([Ljava/lang/Object;)Z
        //    58: aload_3        
        //    59: ifnull          80
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    87: areturn        
        //    StackMapTable: 00 09 FF 00 27 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     36     39     43     Ljava/lang/RuntimeException;
        //  31     62     65     69     Ljava/lang/RuntimeException;
        //  43     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static Boolean lambda$static$123(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          31315563678965
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          95581703669988
        //    13: lxor           
        //    14: lstore_3       
        //    15: pop2           
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    19: astore          5
        //    21: iconst_0       
        //    22: anewarray       Ljava/lang/Object;
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //    28: aload           5
        //    30: ifnull          65
        //    33: ifeq            140
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)I
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload           5
        //    67: ifnull          137
        //    70: bipush          50
        //    72: if_icmplt       136
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: aload_0        
        //    83: iconst_0       
        //    84: anewarray       Ljava/lang/Object;
        //    87: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    90: lload_3        
        //    91: dup2_x1        
        //    92: pop2           
        //    93: iconst_2       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x1         
        //    98: swap           
        //    99: iconst_1       
        //   100: swap           
        //   101: aastore        
        //   102: dup_x2         
        //   103: dup_x2         
        //   104: pop            
        //   105: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_i:([Ljava/lang/Object;)Z
        //   114: aload           5
        //   116: ifnull          137
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: ifeq            140
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_1       
        //   137: goto            141
        //   140: iconst_0       
        //   141: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   144: areturn        
        //    StackMapTable: 00 0D FF 00 27 00 04 07 00 C9 04 04 07 00 CA 00 01 07 00 B7 03 51 07 00 B7 43 01 4C 07 00 B7 03 67 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  21     36     39     43     Ljava/lang/RuntimeException;
        //  33     58     61     65     Ljava/lang/RuntimeException;
        //  65     75     78     82     Ljava/lang/RuntimeException;
        //  70     119    122    126    Ljava/lang/RuntimeException;
        //  82     129    132    136    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0082:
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
    
    private static Boolean lambda$static$122(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          118955739662848
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_R:([Ljava/lang/Object;)I
        //    27: bipush          25
        //    29: aload_3        
        //    30: ifnull          76
        //    33: if_icmpge       83
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    51: invokeinterface org/bukkit/entity/Player.getMaximumNoDamageTicks:()I
        //    56: aload_3        
        //    57: ifnull          80
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          15
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: if_icmpge       83
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    87: areturn        
        //    StackMapTable: 00 09 FF 00 27 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 53 07 00 B7 43 01 44 07 00 B7 FF 00 03 00 03 07 00 C9 04 07 00 CA 00 02 01 01 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     36     39     43     Ljava/lang/RuntimeException;
        //  33     60     63     67     Ljava/lang/RuntimeException;
        //  43     69     72     76     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static Boolean lambda$static$121(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          123961892357811
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    20: invokeinterface org/bukkit/entity/Player.getAllowFlight:()Z
        //    25: aload_3        
        //    26: ifnull          86
        //    29: ifne            78
        //    32: goto            39
        //    35: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    38: athrow         
        //    39: aload_0        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    47: iconst_0       
        //    48: anewarray       Ljava/lang/Object;
        //    51: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)I
        //    54: aload_3        
        //    55: ifnull          86
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q5:I
        //    68: if_icmpge       89
        //    71: goto            78
        //    74: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: iconst_1       
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: goto            90
        //    89: iconst_0       
        //    90: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    93: areturn        
        //    StackMapTable: 00 0A FF 00 23 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 48 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     32     35     39     Ljava/lang/RuntimeException;
        //  29     58     61     65     Ljava/lang/RuntimeException;
        //  39     71     74     78     Ljava/lang/RuntimeException;
        //  65     79     82     86     Ljava/lang/RuntimeException;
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
    
    private static Boolean lambda$static$120(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          119456947686244
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:([Ljava/lang/Object;)I
        //    27: aload_3        
        //    28: ifnull          80
        //    31: bipush          40
        //    33: if_icmplt       79
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_c:([Ljava/lang/Object;)Z
        //    58: aload_3        
        //    59: ifnull          80
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    87: areturn        
        //    StackMapTable: 00 09 FF 00 27 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     36     39     43     Ljava/lang/RuntimeException;
        //  31     62     65     69     Ljava/lang/RuntimeException;
        //  43     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static Boolean lambda$static$119(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          112409058507326
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          7
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$118(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0xF3ACE00D9A5L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_Hr = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_Hr = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_Hr = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_Hr(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 40;
                        if (vulcan_Hr < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 40;
                    if (vulcan_Hr >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$117(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x554D18AF1713L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_V = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_V = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_V = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_V(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 40;
                        if (vulcan_V < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 40;
                    if (vulcan_V >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$116(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x185393F64BDBL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_H2 = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_H2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_H2(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_H2 != 0);
                    }
                    final int n3 = 20;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 20;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_H2 = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_H2 != 0);
        }
        int vulcan_H2 = 0;
        return (boolean)(vulcan_H2 != 0);
    }
    
    private static Boolean lambda$static$115(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          119721434347530
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          94551982013922
        //    13: lxor           
        //    14: lstore_3       
        //    15: pop2           
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    19: astore          5
        //    21: aload_0        
        //    22: iconst_0       
        //    23: anewarray       Ljava/lang/Object;
        //    26: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //    29: bipush          8
        //    31: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //    34: dup            
        //    35: iconst_0       
        //    36: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACING:Lme/frep/vulcan/spigot/Vulcan_D;
        //    39: aastore        
        //    40: dup            
        //    41: iconst_1       
        //    42: getstatic       me/frep/vulcan/spigot/Vulcan_D.DIGGING:Lme/frep/vulcan/spigot/Vulcan_D;
        //    45: aastore        
        //    46: dup            
        //    47: iconst_2       
        //    48: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    51: aastore        
        //    52: dup            
        //    53: iconst_3       
        //    54: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //    57: aastore        
        //    58: dup            
        //    59: iconst_4       
        //    60: getstatic       me/frep/vulcan/spigot/Vulcan_D.DROPPED_ITEM:Lme/frep/vulcan/spigot/Vulcan_D;
        //    63: aastore        
        //    64: dup            
        //    65: iconst_5       
        //    66: getstatic       me/frep/vulcan/spigot/Vulcan_D.WINDOW_CLICK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    69: aastore        
        //    70: dup            
        //    71: bipush          6
        //    73: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //    76: aastore        
        //    77: dup            
        //    78: bipush          7
        //    80: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    83: aastore        
        //    84: lload_3        
        //    85: dup2_x1        
        //    86: pop2           
        //    87: iconst_2       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x1         
        //    92: swap           
        //    93: iconst_1       
        //    94: swap           
        //    95: aastore        
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   102: iconst_0       
        //   103: swap           
        //   104: aastore        
        //   105: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   108: aload           5
        //   110: ifnull          666
        //   113: ifne            665
        //   116: goto            123
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: invokestatic    java/lang/System.currentTimeMillis:()J
        //   126: aload_0        
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_b:([Ljava/lang/Object;)J
        //   141: lsub           
        //   142: ldc2_w          110
        //   145: lcmp           
        //   146: aload           5
        //   148: ifnull          666
        //   151: goto            158
        //   154: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: iflt            665
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_0        
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HG:([Ljava/lang/Object;)I
        //   183: aload           5
        //   185: ifnull          666
        //   188: goto            195
        //   191: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: bipush          20
        //   197: if_icmplt       665
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: invokestatic    java/lang/System.currentTimeMillis:()J
        //   210: aload_0        
        //   211: iconst_0       
        //   212: anewarray       Ljava/lang/Object;
        //   215: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_P:([Ljava/lang/Object;)J
        //   225: lsub           
        //   226: ldc2_w          3000
        //   229: lcmp           
        //   230: aload           5
        //   232: ifnull          666
        //   235: goto            242
        //   238: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   241: athrow         
        //   242: iflt            665
        //   245: goto            252
        //   248: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: invokestatic    java/lang/System.currentTimeMillis:()J
        //   255: aload_0        
        //   256: iconst_0       
        //   257: anewarray       Ljava/lang/Object;
        //   260: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   263: iconst_0       
        //   264: anewarray       Ljava/lang/Object;
        //   267: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_W:([Ljava/lang/Object;)J
        //   270: lsub           
        //   271: ldc2_w          250
        //   274: lcmp           
        //   275: aload           5
        //   277: ifnull          666
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: iflt            665
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: aload_0        
        //   298: iconst_0       
        //   299: anewarray       Ljava/lang/Object;
        //   302: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   305: iconst_0       
        //   306: anewarray       Ljava/lang/Object;
        //   309: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tz:([Ljava/lang/Object;)I
        //   312: aload           5
        //   314: ifnull          666
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: bipush          15
        //   326: if_icmplt       665
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: invokestatic    java/lang/System.currentTimeMillis:()J
        //   339: aload_0        
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   347: iconst_0       
        //   348: anewarray       Ljava/lang/Object;
        //   351: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_s:([Ljava/lang/Object;)J
        //   354: lsub           
        //   355: ldc2_w          110
        //   358: lcmp           
        //   359: aload           5
        //   361: ifnull          666
        //   364: goto            371
        //   367: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: iflt            665
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: invokestatic    java/lang/System.currentTimeMillis:()J
        //   384: aload_0        
        //   385: iconst_0       
        //   386: anewarray       Ljava/lang/Object;
        //   389: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   392: iconst_0       
        //   393: anewarray       Ljava/lang/Object;
        //   396: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_U:([Ljava/lang/Object;)J
        //   399: lsub           
        //   400: ldc2_w          110
        //   403: lcmp           
        //   404: aload           5
        //   406: ifnull          666
        //   409: goto            416
        //   412: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: iflt            665
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   429: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   432: iconst_0       
        //   433: anewarray       Ljava/lang/Object;
        //   436: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   439: aload_0        
        //   440: iconst_0       
        //   441: anewarray       Ljava/lang/Object;
        //   444: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   447: iconst_0       
        //   448: anewarray       Ljava/lang/Object;
        //   451: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_P:([Ljava/lang/Object;)I
        //   454: isub           
        //   455: aload           5
        //   457: ifnull          666
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: bipush          20
        //   469: if_icmplt       665
        //   472: goto            479
        //   475: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   478: athrow         
        //   479: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   482: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   485: iconst_0       
        //   486: anewarray       Ljava/lang/Object;
        //   489: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   492: aload_0        
        //   493: iconst_0       
        //   494: anewarray       Ljava/lang/Object;
        //   497: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   500: iconst_0       
        //   501: anewarray       Ljava/lang/Object;
        //   504: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)I
        //   507: isub           
        //   508: aload           5
        //   510: ifnull          666
        //   513: goto            520
        //   516: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   519: athrow         
        //   520: bipush          20
        //   522: if_icmplt       665
        //   525: goto            532
        //   528: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   531: athrow         
        //   532: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   535: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   538: iconst_0       
        //   539: anewarray       Ljava/lang/Object;
        //   542: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   545: aload_0        
        //   546: iconst_0       
        //   547: anewarray       Ljava/lang/Object;
        //   550: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   553: iconst_0       
        //   554: anewarray       Ljava/lang/Object;
        //   557: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_L:([Ljava/lang/Object;)I
        //   560: isub           
        //   561: aload           5
        //   563: ifnull          666
        //   566: goto            573
        //   569: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   572: athrow         
        //   573: bipush          20
        //   575: if_icmplt       665
        //   578: goto            585
        //   581: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   584: athrow         
        //   585: aload_0        
        //   586: iconst_0       
        //   587: anewarray       Ljava/lang/Object;
        //   590: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   593: iconst_0       
        //   594: anewarray       Ljava/lang/Object;
        //   597: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_q:([Ljava/lang/Object;)D
        //   600: ldc2_w          6.5
        //   603: dcmpg          
        //   604: aload           5
        //   606: ifnull          650
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: ifge            669
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: aload_0        
        //   627: iconst_0       
        //   628: anewarray       Ljava/lang/Object;
        //   631: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   634: iconst_0       
        //   635: anewarray       Ljava/lang/Object;
        //   638: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_q:([Ljava/lang/Object;)D
        //   641: dconst_0       
        //   642: dcmpl          
        //   643: goto            650
        //   646: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   649: athrow         
        //   650: aload           5
        //   652: ifnull          666
        //   655: ifle            669
        //   658: goto            665
        //   661: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   664: athrow         
        //   665: iconst_1       
        //   666: goto            670
        //   669: iconst_0       
        //   670: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   673: areturn        
        //    StackMapTable: 00 35 FF 00 77 00 04 07 00 C9 04 04 07 00 CA 00 01 07 00 B7 03 5E 07 00 B7 43 01 45 07 00 B7 03 56 07 00 B7 43 01 47 07 00 B7 03 5E 07 00 B7 43 01 45 07 00 B7 03 5E 07 00 B7 43 01 45 07 00 B7 03 56 07 00 B7 43 01 47 07 00 B7 03 5E 07 00 B7 43 01 45 07 00 B7 03 5E 07 00 B7 43 01 45 07 00 B7 03 64 07 00 B7 43 01 47 07 00 B7 03 64 07 00 B7 43 01 47 07 00 B7 03 64 07 00 B7 43 01 47 07 00 B7 03 5A 07 00 B7 43 01 45 07 00 B7 03 53 07 00 B7 43 01 4A 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  21     116    119    123    Ljava/lang/RuntimeException;
        //  113    151    154    158    Ljava/lang/RuntimeException;
        //  123    161    164    168    Ljava/lang/RuntimeException;
        //  158    188    191    195    Ljava/lang/RuntimeException;
        //  168    200    203    207    Ljava/lang/RuntimeException;
        //  195    235    238    242    Ljava/lang/RuntimeException;
        //  207    245    248    252    Ljava/lang/RuntimeException;
        //  242    280    283    287    Ljava/lang/RuntimeException;
        //  252    290    293    297    Ljava/lang/RuntimeException;
        //  287    317    320    324    Ljava/lang/RuntimeException;
        //  297    329    332    336    Ljava/lang/RuntimeException;
        //  324    364    367    371    Ljava/lang/RuntimeException;
        //  336    374    377    381    Ljava/lang/RuntimeException;
        //  371    409    412    416    Ljava/lang/RuntimeException;
        //  381    419    422    426    Ljava/lang/RuntimeException;
        //  416    460    463    467    Ljava/lang/RuntimeException;
        //  426    472    475    479    Ljava/lang/RuntimeException;
        //  467    513    516    520    Ljava/lang/RuntimeException;
        //  479    525    528    532    Ljava/lang/RuntimeException;
        //  520    566    569    573    Ljava/lang/RuntimeException;
        //  532    578    581    585    Ljava/lang/RuntimeException;
        //  573    609    612    616    Ljava/lang/RuntimeException;
        //  585    619    622    626    Ljava/lang/RuntimeException;
        //  616    643    646    650    Ljava/lang/RuntimeException;
        //  650    658    661    665    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0123:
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
    
    private static Boolean lambda$static$114(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          58203930010386
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          15341091464954
        //    13: lxor           
        //    14: lstore_3       
        //    15: pop2           
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    19: astore          5
        //    21: aload_0        
        //    22: iconst_0       
        //    23: anewarray       Ljava/lang/Object;
        //    26: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //    29: bipush          8
        //    31: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //    34: dup            
        //    35: iconst_0       
        //    36: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACING:Lme/frep/vulcan/spigot/Vulcan_D;
        //    39: aastore        
        //    40: dup            
        //    41: iconst_1       
        //    42: getstatic       me/frep/vulcan/spigot/Vulcan_D.DIGGING:Lme/frep/vulcan/spigot/Vulcan_D;
        //    45: aastore        
        //    46: dup            
        //    47: iconst_2       
        //    48: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    51: aastore        
        //    52: dup            
        //    53: iconst_3       
        //    54: getstatic       me/frep/vulcan/spigot/Vulcan_D.FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //    57: aastore        
        //    58: dup            
        //    59: iconst_4       
        //    60: getstatic       me/frep/vulcan/spigot/Vulcan_D.DROPPED_ITEM:Lme/frep/vulcan/spigot/Vulcan_D;
        //    63: aastore        
        //    64: dup            
        //    65: iconst_5       
        //    66: getstatic       me/frep/vulcan/spigot/Vulcan_D.WINDOW_CLICK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    69: aastore        
        //    70: dup            
        //    71: bipush          6
        //    73: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //    76: aastore        
        //    77: dup            
        //    78: bipush          7
        //    80: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //    83: aastore        
        //    84: lload_3        
        //    85: dup2_x1        
        //    86: pop2           
        //    87: iconst_2       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x1         
        //    92: swap           
        //    93: iconst_1       
        //    94: swap           
        //    95: aastore        
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   102: iconst_0       
        //   103: swap           
        //   104: aastore        
        //   105: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   108: aload           5
        //   110: ifnull          276
        //   113: ifne            268
        //   116: goto            123
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: aload_0        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tz:([Ljava/lang/Object;)I
        //   138: aload           5
        //   140: ifnull          276
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: bipush          15
        //   152: if_icmplt       268
        //   155: goto            162
        //   158: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   168: iconst_0       
        //   169: anewarray       Ljava/lang/Object;
        //   172: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   175: aload_0        
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_L:([Ljava/lang/Object;)I
        //   190: isub           
        //   191: aload           5
        //   193: ifnull          276
        //   196: goto            203
        //   199: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: bipush          20
        //   205: if_icmplt       268
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   214: athrow         
        //   215: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   218: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //   221: iconst_0       
        //   222: anewarray       Ljava/lang/Object;
        //   225: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   228: aload_0        
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   236: iconst_0       
        //   237: anewarray       Ljava/lang/Object;
        //   240: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_S:([Ljava/lang/Object;)I
        //   243: isub           
        //   244: aload           5
        //   246: ifnull          276
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          20
        //   258: if_icmpge       279
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: iconst_1       
        //   269: goto            276
        //   272: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   275: athrow         
        //   276: goto            280
        //   279: iconst_0       
        //   280: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   283: areturn        
        //    StackMapTable: 00 12 FF 00 77 00 04 07 00 C9 04 04 07 00 CA 00 01 07 00 B7 03 56 07 00 B7 43 01 47 07 00 B7 03 64 07 00 B7 43 01 47 07 00 B7 03 64 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  21     116    119    123    Ljava/lang/RuntimeException;
        //  113    143    146    150    Ljava/lang/RuntimeException;
        //  123    155    158    162    Ljava/lang/RuntimeException;
        //  150    196    199    203    Ljava/lang/RuntimeException;
        //  162    208    211    215    Ljava/lang/RuntimeException;
        //  203    249    252    256    Ljava/lang/RuntimeException;
        //  215    261    264    268    Ljava/lang/RuntimeException;
        //  256    269    272    276    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0123:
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
    
    private static Boolean lambda$static$113(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x3493A1588186L;
        final int[] vulcan_a = Vulcan_a();
        Label_0070: {
            GameMode gameMode2 = null;
            GameMode gameMode4 = null;
            Label_0042: {
                GameMode gameMode;
                GameMode gameMode3;
                try {
                    gameMode = (gameMode2 = vulcan_eR.Vulcan_h(new Object[0]).getGameMode());
                    gameMode3 = (gameMode4 = GameMode.CREATIVE);
                    if (vulcan_a == null) {
                        break Label_0070;
                    }
                    if (gameMode != gameMode3) {
                        break Label_0042;
                    }
                    break Label_0070;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (gameMode == gameMode3) {
                        break Label_0070;
                    }
                    gameMode2 = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_L(new Object[0]);
                    gameMode4 = GameMode.CREATIVE;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (gameMode2 == gameMode4) {
                    return true;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return false;
    }
    
    private static Boolean lambda$static$112(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x3791AACBE009L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_p = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_p = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_p(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_p != 0);
                    }
                    final int n3 = 50;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 50;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_p = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_p != 0);
        }
        int vulcan_p = 0;
        return (boolean)(vulcan_p != 0);
    }
    
    private static Boolean lambda$static$111(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x48EE0E55DC9L;
        final int[] vulcan_a = Vulcan_a();
        Label_0068: {
            int b = 0;
            Label_0057: {
                int n2;
                try {
                    n2 = (b = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tC(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    final int n3 = 40;
                    if (n2 < n3) {
                        break Label_0057;
                    }
                    break Label_0068;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 40;
                    if (n2 >= n3) {
                        break Label_0068;
                    }
                    b = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$110(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x13D7A56D074AL;
        final int[] vulcan_a = Vulcan_a();
        Label_0068: {
            int b = 0;
            Label_0057: {
                int n2;
                try {
                    n2 = (b = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tD(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    final int n3 = 15;
                    if (n2 < n3) {
                        break Label_0057;
                    }
                    break Label_0068;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 15;
                    if (n2 >= n3) {
                        break Label_0068;
                    }
                    b = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$109(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x4A58241711F5L;
        final int[] vulcan_a = Vulcan_a();
        Label_0068: {
            int b = 0;
            Label_0057: {
                int n2;
                try {
                    n2 = (b = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - vulcan_eR.Vulcan_F(new Object[0]).Vulcan_q(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    final int n3 = 15;
                    if (n2 < n3) {
                        break Label_0057;
                    }
                    break Label_0068;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 15;
                    if (n2 >= n3) {
                        break Label_0068;
                    }
                    b = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$108(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x264B37A8D4C0L;
        final int[] vulcan_a = Vulcan_a();
        Label_0139: {
            Label_0121: {
                double b = 0.0;
                double n5 = 0.0;
                Label_0097: {
                    double n4 = 0.0;
                    Label_0083: {
                        Label_0057: {
                            int n3 = 0;
                            Label_0043: {
                                Label_0029: {
                                    int n2;
                                    try {
                                        n2 = (n3 = (int)(n4 = (n5 = (b = (Vulcan__j.Vulcan_H ? 1 : 0)))));
                                        if (vulcan_a == null) {
                                            break Label_0043;
                                        }
                                        if (n2 != 0) {
                                            break Label_0029;
                                        }
                                        break Label_0139;
                                    }
                                    catch (final RuntimeException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        if (n2 == 0) {
                                            break Label_0139;
                                        }
                                        n4 = (n3 = (int)(n5 = (b = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0))));
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    if (vulcan_a == null) {
                                        break Label_0083;
                                    }
                                    if (n3 != 0) {
                                        break Label_0057;
                                    }
                                    break Label_0139;
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                if (n3 == 0) {
                                    break Label_0139;
                                }
                                n5 = (n4 = (b = dcmpg(vulcan_eR.Vulcan_F(new Object[0]).Vulcan_e(new Object[0]), 3.0)));
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (vulcan_a == null) {
                                break Label_0121;
                            }
                            if (n4 < 0) {
                                break Label_0097;
                            }
                            break Label_0139;
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        if (n4 >= 0) {
                            break Label_0139;
                        }
                        b = (n5 = dcmpl(vulcan_eR.Vulcan_F(new Object[0]).Vulcan_e(new Object[0]), 0.0));
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return (boolean)(b != 0.0);
                    }
                    if (n5 <= 0) {
                        break Label_0139;
                    }
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            double b = 1;
            return (boolean)(b != 0.0);
        }
        double b = 0;
        return (boolean)(b != 0.0);
    }
    
    private static Boolean lambda$static$107(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_l(new Object[0]).Vulcan_y(new Object[0]);
    }
    
    private static Boolean lambda$static$106(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x449B81E57E17L;
        final int[] vulcan_a = Vulcan_a();
        Label_0069: {
            Label_0051: {
                boolean vulcan_rq = false;
                boolean vulcan_o = false;
                Label_0029: {
                    boolean b;
                    try {
                        b = (vulcan_o = (vulcan_rq = Vulcan__j.Vulcan_rq));
                        if (vulcan_a == null) {
                            break Label_0051;
                        }
                        if (b) {
                            break Label_0029;
                        }
                        break Label_0069;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (!b) {
                            break Label_0069;
                        }
                        vulcan_rq = (vulcan_o = vulcan_eR.Vulcan_j(new Object[0]).Vulcan_o(new Object[0]));
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return vulcan_rq;
                    }
                    if (!vulcan_o) {
                        break Label_0069;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            return true;
        }
        return false;
    }
    
    private static Boolean lambda$static$105(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_p(new Object[0]);
    }
    
    private static Boolean lambda$static$104(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x4E8F4C78B5D2L;
        final int[] vulcan_a = Vulcan_a();
        Label_0087: {
            Label_0069: {
                double vulcan_HK = 0.0;
                int n3 = 0;
                Label_0043: {
                    int n2;
                    try {
                        n2 = (n3 = (int)(vulcan_HK = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HK(new Object[0])));
                        if (vulcan_a == null) {
                            break Label_0069;
                        }
                        final int n4 = 25;
                        if (n2 < n4) {
                            break Label_0043;
                        }
                        break Label_0087;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n4 = 25;
                        if (n2 >= n4) {
                            break Label_0087;
                        }
                        vulcan_HK = (n3 = dcmpg(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_F(new Object[0]), 0.1));
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_HK != 0.0);
                    }
                    if (n3 >= 0) {
                        break Label_0087;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            double vulcan_HK = 1;
            return (boolean)(vulcan_HK != 0.0);
        }
        double vulcan_HK = 0;
        return (boolean)(vulcan_HK != 0.0);
    }
    
    private static Boolean lambda$static$103(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_h(new Object[0]).isDead();
    }
    
    private static Boolean lambda$static$102(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x52578D079FFDL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_T = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_T = vulcan_eR.Vulcan_U(new Object[0]).Vulcan_T(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_T != 0);
                    }
                    final int n3 = 40;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 40;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_T = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_T != 0);
        }
        int vulcan_T = 0;
        return (boolean)(vulcan_T != 0);
    }
    
    private static Boolean lambda$static$101(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          16143813807755
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_a:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          100
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$100(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x5335BAFC58F3L;
        final int[] vulcan_a = Vulcan_a();
        Label_0071: {
            Label_0053: {
                boolean vulcan_i = false;
                boolean gliding = false;
                Label_0033: {
                    boolean b;
                    try {
                        b = (gliding = (vulcan_i = Vulcan_sT.Vulcan_i(new Object[0])));
                        if (vulcan_a == null) {
                            break Label_0053;
                        }
                        if (b) {
                            break Label_0033;
                        }
                        break Label_0071;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (!b) {
                            break Label_0071;
                        }
                        vulcan_i = (gliding = vulcan_eR.Vulcan_h(new Object[0]).isGliding());
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return vulcan_i;
                    }
                    if (!gliding) {
                        break Label_0071;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            return true;
        }
        return false;
    }
    
    private static Boolean lambda$static$99(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x40A1727EB775L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_HT = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_HT = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_HT = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HT(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 40;
                        if (vulcan_HT < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 40;
                    if (vulcan_HT >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$98(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          97725959646219
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yg:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          20
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$97(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          117452358039658
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          78
        //    31: ifne            77
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yy:([Ljava/lang/Object;)Z
        //    56: aload_3        
        //    57: ifnull          78
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: ifeq            81
        //    70: goto            77
        //    73: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: iconst_1       
        //    78: goto            82
        //    81: iconst_0       
        //    82: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    85: areturn        
        //    StackMapTable: 00 09 FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     70     73     77     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$96(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          27938795134166
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: iconst_0       
        //    13: anewarray       Ljava/lang/Object;
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //    19: aload_3        
        //    20: ifnull          55
        //    23: ifeq            118
        //    26: goto            33
        //    29: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    32: athrow         
        //    33: aload_0        
        //    34: iconst_0       
        //    35: anewarray       Ljava/lang/Object;
        //    38: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    41: iconst_0       
        //    42: anewarray       Ljava/lang/Object;
        //    45: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)Z
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_3        
        //    56: ifnull          115
        //    59: ifne            107
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload_0        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Hg:([Ljava/lang/Object;)I
        //    84: aload_3        
        //    85: ifnull          115
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: bipush          30
        //    97: if_icmpge       118
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: iconst_1       
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: goto            119
        //   118: iconst_0       
        //   119: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   122: areturn        
        //    StackMapTable: 00 0E FF 00 1D 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 51 07 00 B7 43 01 49 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     26     29     33     Ljava/lang/RuntimeException;
        //  23     48     51     55     Ljava/lang/RuntimeException;
        //  55     62     65     69     Ljava/lang/RuntimeException;
        //  59     88     91     95     Ljava/lang/RuntimeException;
        //  69     100    103    107    Ljava/lang/RuntimeException;
        //  95     108    111    115    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    private static Boolean lambda$static$95(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          80156306687321
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: iconst_0       
        //    13: anewarray       Ljava/lang/Object;
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //    19: aload_3        
        //    20: ifnull          55
        //    23: ifeq            118
        //    26: goto            33
        //    29: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    32: athrow         
        //    33: aload_0        
        //    34: iconst_0       
        //    35: anewarray       Ljava/lang/Object;
        //    38: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    41: iconst_0       
        //    42: anewarray       Ljava/lang/Object;
        //    45: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_U:([Ljava/lang/Object;)Z
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_3        
        //    56: ifnull          115
        //    59: ifne            107
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload_0        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)I
        //    84: aload_3        
        //    85: ifnull          115
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: bipush          30
        //    97: if_icmpge       118
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: iconst_1       
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: goto            119
        //   118: iconst_0       
        //   119: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   122: areturn        
        //    StackMapTable: 00 0E FF 00 1D 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 51 07 00 B7 43 01 49 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     26     29     33     Ljava/lang/RuntimeException;
        //  23     48     51     55     Ljava/lang/RuntimeException;
        //  55     62     65     69     Ljava/lang/RuntimeException;
        //  59     88     91     95     Ljava/lang/RuntimeException;
        //  69     100    103    107    Ljava/lang/RuntimeException;
        //  95     108    111    115    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    private static Boolean lambda$static$94(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          21014018990534
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_b:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          294
        //    31: ifne            293
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yD:([Ljava/lang/Object;)Z
        //    56: aload_3        
        //    57: ifnull          294
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: ifne            293
        //    70: goto            77
        //    73: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_0       
        //    79: anewarray       Ljava/lang/Object;
        //    82: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yO:([Ljava/lang/Object;)Z
        //    92: aload_3        
        //    93: ifnull          294
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: ifne            293
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: aload_0        
        //   114: iconst_0       
        //   115: anewarray       Ljava/lang/Object;
        //   118: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   121: iconst_0       
        //   122: anewarray       Ljava/lang/Object;
        //   125: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_g:([Ljava/lang/Object;)Z
        //   128: aload_3        
        //   129: ifnull          294
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: ifne            293
        //   142: goto            149
        //   145: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   148: athrow         
        //   149: aload_0        
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yU:([Ljava/lang/Object;)Z
        //   164: aload_3        
        //   165: ifnull          294
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: ifne            293
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   184: athrow         
        //   185: aload_0        
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   193: iconst_0       
        //   194: anewarray       Ljava/lang/Object;
        //   197: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yH:([Ljava/lang/Object;)Z
        //   200: aload_3        
        //   201: ifnull          294
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: ifne            293
        //   214: goto            221
        //   217: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: aload_0        
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   229: iconst_0       
        //   230: anewarray       Ljava/lang/Object;
        //   233: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)Z
        //   236: aload_3        
        //   237: ifnull          294
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: ifne            293
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: aload_0        
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y8:([Ljava/lang/Object;)Z
        //   272: aload_3        
        //   273: ifnull          294
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: ifeq            297
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: iconst_1       
        //   294: goto            298
        //   297: iconst_0       
        //   298: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   301: areturn        
        //    StackMapTable: 00 21 FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     70     73     77     Ljava/lang/RuntimeException;
        //  67     96     99     103    Ljava/lang/RuntimeException;
        //  77     106    109    113    Ljava/lang/RuntimeException;
        //  103    132    135    139    Ljava/lang/RuntimeException;
        //  113    142    145    149    Ljava/lang/RuntimeException;
        //  139    168    171    175    Ljava/lang/RuntimeException;
        //  149    178    181    185    Ljava/lang/RuntimeException;
        //  175    204    207    211    Ljava/lang/RuntimeException;
        //  185    214    217    221    Ljava/lang/RuntimeException;
        //  211    240    243    247    Ljava/lang/RuntimeException;
        //  221    250    253    257    Ljava/lang/RuntimeException;
        //  247    276    279    283    Ljava/lang/RuntimeException;
        //  257    286    289    293    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$93(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0xCCC7292EF85L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tU = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tU = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tU(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tU != 0);
                    }
                    final int n3 = 40;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 40;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tU = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tU != 0);
        }
        int vulcan_tU = 0;
        return (boolean)(vulcan_tU != 0);
    }
    
    private static Boolean lambda$static$92(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x6ED13C3541FAL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_e = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_e = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_e(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_e != 0);
                    }
                    final int n3 = 40;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 40;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_e = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_e != 0);
        }
        int vulcan_e = 0;
        return (boolean)(vulcan_e != 0);
    }
    
    private static Boolean lambda$static$91(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x4105F1EAE1L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_E = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_E = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_E(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_E != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_E = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_E != 0);
        }
        int vulcan_E = 0;
        return (boolean)(vulcan_E != 0);
    }
    
    private static Boolean lambda$static$90(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0xCCAC767862FL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_s = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_s = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_s(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_s != 0);
                    }
                    final int n3 = 120;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 120;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_s = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_s != 0);
        }
        int vulcan_s = 0;
        return (boolean)(vulcan_s != 0);
    }
    
    private static Boolean lambda$static$89(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x4384849FA6EEL;
        final int[] vulcan_a = Vulcan_a();
        boolean vulcan_a2 = false;
        Label_0045: {
            try {
                vulcan_a2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_a(new Object[0]);
                if (vulcan_a == null) {
                    return vulcan_a2;
                }
                if (vulcan_a2) {
                    break Label_0045;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return vulcan_a2;
        }
        return vulcan_a2;
    }
    
    private static Boolean lambda$static$88(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_R(new Object[0]);
    }
    
    private static Boolean lambda$static$87(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x505070F6D70AL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_g = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_g = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_g(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_g != 0);
                    }
                    final int n3 = 30;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 30;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_g = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_g != 0);
        }
        int vulcan_g = 0;
        return (boolean)(vulcan_g != 0);
    }
    
    private static Boolean lambda$static$86(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yZ(new Object[0]);
    }
    
    private static Boolean lambda$static$85(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x20816C7B19E9L ^ 0x463A6A8D5B66L;
        final int[] vulcan_a = Vulcan_a();
        Label_0200: {
            Label_0181: {
                boolean vulcan_d = false;
                boolean vulcan_U = false;
                Label_0167: {
                    boolean b = false;
                    Label_0146: {
                        ClientVersion clientVersion2 = null;
                        Label_0107: {
                            ClientVersion clientVersion = null;
                            Label_0061: {
                                Vulcan_eR vulcan_eR2 = null;
                                Label_0053: {
                                    try {
                                        vulcan_eR2 = vulcan_eR;
                                        if (vulcan_a == null) {
                                            break Label_0061;
                                        }
                                        final int n2 = 0;
                                        final Object[] array = new Object[n2];
                                        final Vulcan_QO vulcan_QO = vulcan_eR.Vulcan_p(array);
                                        final int n3 = 0;
                                        final Object[] array2 = new Object[n3];
                                        final int n4 = vulcan_QO.Vulcan__(array2);
                                        final int n5 = 60;
                                        if (n4 < n5) {
                                            break Label_0053;
                                        }
                                        break Label_0200;
                                    }
                                    catch (final RuntimeException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        final int n2 = 0;
                                        final Object[] array = new Object[n2];
                                        final Vulcan_QO vulcan_QO = vulcan_eR.Vulcan_p(array);
                                        final int n3 = 0;
                                        final Object[] array2 = new Object[n3];
                                        final int n4 = vulcan_QO.Vulcan__(array2);
                                        final int n5 = 60;
                                        if (n4 >= n5) {
                                            break Label_0200;
                                        }
                                        vulcan_eR2 = vulcan_eR;
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    clientVersion = (clientVersion2 = Vulcan_eS.Vulcan_z(new Object[] { n, vulcan_eR2.Vulcan_h(new Object[0]) }));
                                    if (vulcan_a == null) {
                                        break Label_0146;
                                    }
                                    if (clientVersion != null) {
                                        break Label_0107;
                                    }
                                    break Label_0200;
                                }
                                catch (final RuntimeException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                if (clientVersion == null) {
                                    break Label_0200;
                                }
                                clientVersion2 = Vulcan_eS.Vulcan_z(new Object[] { n, vulcan_eR.Vulcan_h(new Object[0]) });
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            b = (vulcan_U = (vulcan_d = clientVersion2.Vulcan_d(ClientVersion.v_1_13)));
                            if (vulcan_a == null) {
                                break Label_0181;
                            }
                            if (b) {
                                break Label_0167;
                            }
                            break Label_0200;
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        if (!b) {
                            break Label_0200;
                        }
                        vulcan_d = (vulcan_U = Vulcan_sT.Vulcan_U(new Object[0]));
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return vulcan_d;
                    }
                    if (!vulcan_U) {
                        break Label_0200;
                    }
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            return true;
        }
        return false;
    }
    
    private static Boolean lambda$static$84(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x74240F9ED69DL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tT = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tT = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tT(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tT != 0);
                    }
                    final int n3 = 15;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 15;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tT = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tT != 0);
        }
        int vulcan_tT = 0;
        return (boolean)(vulcan_tT != 0);
    }
    
    private static Boolean lambda$static$83(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x779D821710E5L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tT = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tT = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tT(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tT != 0);
                    }
                    final int n3 = 30;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 30;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tT = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tT != 0);
        }
        int vulcan_tT = 0;
        return (boolean)(vulcan_tT != 0);
    }
    
    private static Boolean lambda$static$82(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x5F40CB9C6F22L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_j = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_j = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_j(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_j != 0);
                    }
                    final int n3 = 40;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 40;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_j = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_j != 0);
        }
        int vulcan_j = 0;
        return (boolean)(vulcan_j != 0);
    }
    
    private static Boolean lambda$static$81(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x47658D40FD4FL;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_H = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_H = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_H(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_H != 0);
                    }
                    final int n3 = 3;
                    if (n2 < n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 3;
                    if (n2 >= n3) {
                        break Label_0053;
                    }
                    vulcan_H = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_H != 0);
        }
        int vulcan_H = 0;
        return (boolean)(vulcan_H != 0);
    }
    
    private static Boolean lambda$static$80(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x55C92FF82F0L;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_H = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_H = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_H(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_H != 0);
                    }
                    final int n3 = 5;
                    if (n2 < n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 5;
                    if (n2 >= n3) {
                        break Label_0053;
                    }
                    vulcan_H = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_H != 0);
        }
        int vulcan_H = 0;
        return (boolean)(vulcan_H != 0);
    }
    
    private static Boolean lambda$static$79(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x39E460898052L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_H = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_H = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_H(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_H != 0);
                    }
                    final int n3 = 8;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 8;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_H = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_H != 0);
        }
        int vulcan_H = 0;
        return (boolean)(vulcan_H != 0);
    }
    
    private static Boolean lambda$static$78(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x1CA776C3401FL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_l = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_l = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_l(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_l != 0);
                    }
                    final int n3 = 80;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 80;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_l = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_l != 0);
        }
        int vulcan_l = 0;
        return (boolean)(vulcan_l != 0);
    }
    
    private static Boolean lambda$static$77(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x323D32D7C6C5L;
        final int[] vulcan_a = Vulcan_a();
        Label_0083: {
            Label_0065: {
                int vulcan_M2 = 0;
                int vulcan_M = 0;
                Label_0043: {
                    int n2;
                    try {
                        n2 = (vulcan_M = (vulcan_M2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_M(new Object[0])));
                        if (vulcan_a == null) {
                            break Label_0065;
                        }
                        final int n3 = 30;
                        if (n2 < n3) {
                            break Label_0043;
                        }
                        break Label_0083;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n3 = 30;
                        if (n2 >= n3) {
                            break Label_0083;
                        }
                        vulcan_M2 = (vulcan_M = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_M(new Object[0]));
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_M2 != 0);
                    }
                    if (vulcan_M <= 0) {
                        break Label_0083;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            int vulcan_M2 = 1;
            return (boolean)(vulcan_M2 != 0);
        }
        int vulcan_M2 = 0;
        return (boolean)(vulcan_M2 != 0);
    }
    
    private static Boolean lambda$static$76(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x66A2F7E91DBFL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tT = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tT = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tT(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tT != 0);
                    }
                    final int n3 = 10;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 10;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tT = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tT != 0);
        }
        int vulcan_tT = 0;
        return (boolean)(vulcan_tT != 0);
    }
    
    private static Boolean lambda$static$75(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x685AF8AD2C29L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_h = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_h = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_h(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_h != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_h = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_h != 0);
        }
        int vulcan_h = 0;
        return (boolean)(vulcan_h != 0);
    }
    
    private static Boolean lambda$static$74(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          56644592790098
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    15: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    18: iconst_0       
        //    19: anewarray       Ljava/lang/Object;
        //    22: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    25: aload_0        
        //    26: iconst_0       
        //    27: anewarray       Ljava/lang/Object;
        //    30: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    33: iconst_0       
        //    34: anewarray       Ljava/lang/Object;
        //    37: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan__:([Ljava/lang/Object;)I
        //    40: isub           
        //    41: aload_3        
        //    42: ifnull          117
        //    45: bipush          20
        //    47: if_icmplt       109
        //    50: goto            57
        //    53: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    60: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    63: iconst_0       
        //    64: anewarray       Ljava/lang/Object;
        //    67: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    70: aload_0        
        //    71: iconst_0       
        //    72: anewarray       Ljava/lang/Object;
        //    75: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    78: iconst_0       
        //    79: anewarray       Ljava/lang/Object;
        //    82: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_W:([Ljava/lang/Object;)I
        //    85: isub           
        //    86: aload_3        
        //    87: ifnull          117
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: bipush          20
        //    99: if_icmpge       120
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: iconst_1       
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: goto            121
        //   120: iconst_0       
        //   121: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   124: areturn        
        //    StackMapTable: 00 0A FF 00 35 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 63 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     50     53     57     Ljava/lang/RuntimeException;
        //  45     90     93     97     Ljava/lang/RuntimeException;
        //  57     102    105    109    Ljava/lang/RuntimeException;
        //  97     110    113    117    Ljava/lang/RuntimeException;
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
    
    private static Boolean lambda$static$73(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yf(new Object[0]);
    }
    
    private static Boolean lambda$static$72(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x6355700FE219L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_g = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_g = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_g = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_g(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 75;
                        if (vulcan_g < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 75;
                    if (vulcan_g >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$71(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x60336F9D80ACL;
        final int[] vulcan_a = Vulcan_a();
        Label_0090: {
            int vulcan_f = 0;
            Label_0079: {
                int vulcan__ = 0;
                Label_0063: {
                    Label_0041: {
                        int n2;
                        try {
                            n2 = (vulcan__ = (vulcan_f = (vulcan_eR.Vulcan_F(new Object[0]).Vulcan_f(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0063;
                            }
                            if (n2 != 0) {
                                break Label_0041;
                            }
                            break Label_0090;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0090;
                            }
                            vulcan_f = (vulcan__ = vulcan_eR.Vulcan_p(new Object[0]).Vulcan__(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_f != 0);
                        }
                        final int n3 = 30;
                        if (vulcan__ < n3) {
                            break Label_0079;
                        }
                        break Label_0090;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 30;
                    if (vulcan__ >= n3) {
                        break Label_0090;
                    }
                    vulcan_f = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_f != 0);
        }
        int vulcan_f = 0;
        return (boolean)(vulcan_f != 0);
    }
    
    private static Boolean lambda$static$70(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x60435E861BA6L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_ty = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_ty = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_ty(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_ty != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_ty = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_ty != 0);
        }
        int vulcan_ty = 0;
        return (boolean)(vulcan_ty != 0);
    }
    
    private static Boolean lambda$static$69(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x161537426003L;
        final int[] vulcan_a = Vulcan_a();
        Label_0078: {
            int vulcan_Z = 0;
            Label_0067: {
                int vulcan_m = 0;
                Label_0051: {
                    Label_0029: {
                        int n2;
                        try {
                            n2 = (vulcan_m = (vulcan_Z = (Vulcan__j.Vulcan_Z ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0051;
                            }
                            if (n2 != 0) {
                                break Label_0029;
                            }
                            break Label_0078;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0078;
                            }
                            vulcan_Z = (vulcan_m = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_m(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_Z != 0);
                        }
                        final int n3 = 8;
                        if (vulcan_m < n3) {
                            break Label_0067;
                        }
                        break Label_0078;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 8;
                    if (vulcan_m >= n3) {
                        break Label_0078;
                    }
                    vulcan_Z = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_Z != 0);
        }
        int vulcan_Z = 0;
        return (boolean)(vulcan_Z != 0);
    }
    
    private static Boolean lambda$static$68(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yW(new Object[0]);
    }
    
    private static Boolean lambda$static$67(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          50828052172778
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: iconst_0       
        //    13: anewarray       Ljava/lang/Object;
        //    16: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_L:([Ljava/lang/Object;)Z
        //    19: ifeq            93
        //    22: aload_0        
        //    23: iconst_0       
        //    24: anewarray       Ljava/lang/Object;
        //    27: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    30: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //    35: getstatic       org/bukkit/GameMode.SPECTATOR:Lorg/bukkit/GameMode;
        //    38: aload_3        
        //    39: ifnull          82
        //    42: goto            49
        //    45: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    48: athrow         
        //    49: if_acmpeq       85
        //    52: goto            59
        //    55: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: aload_0        
        //    60: iconst_0       
        //    61: anewarray       Ljava/lang/Object;
        //    64: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    67: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //    72: getstatic       org/bukkit/GameMode.SPECTATOR:Lorg/bukkit/GameMode;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: if_acmpne       93
        //    85: iconst_1       
        //    86: goto            94
        //    89: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: iconst_0       
        //    94: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    97: areturn        
        //    StackMapTable: 00 0A FF 00 2D 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 FF 00 03 00 03 07 00 C9 04 07 00 CA 00 02 07 02 1A 07 02 1A 45 07 00 B7 03 52 07 00 B7 FF 00 03 00 03 07 00 C9 04 07 00 CA 00 02 07 02 1A 07 02 1A 02 43 07 00 B7 03 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     42     45     49     Ljava/lang/RuntimeException;
        //  22     52     55     59     Ljava/lang/RuntimeException;
        //  49     75     78     82     Ljava/lang/RuntimeException;
        //  82     89     89     93     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    private static Boolean lambda$static$66(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x559FAEC2343CL;
        final int[] vulcan_a = Vulcan_a();
        Label_0083: {
            int vulcan_i = 0;
            Label_0072: {
                int vulcan_HG = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_HG = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0083;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0083;
                            }
                            vulcan_i = (vulcan_HG = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HG(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 150;
                        if (vulcan_HG < n3) {
                            break Label_0072;
                        }
                        break Label_0083;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 150;
                    if (vulcan_HG >= n3) {
                        break Label_0083;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$65(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x2AB889FA8324L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_W = 0;
            Label_0071: {
                int vulcan_I = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_I = (vulcan_W = (Vulcan_sT.Vulcan_W(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_W = (vulcan_I = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_I(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_W != 0);
                        }
                        final int n3 = 80;
                        if (vulcan_I < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 80;
                    if (vulcan_I >= n3) {
                        break Label_0082;
                    }
                    vulcan_W = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_W != 0);
        }
        int vulcan_W = 0;
        return (boolean)(vulcan_W != 0);
    }
    
    private static Boolean lambda$static$64(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x74375F13B8BBL;
        final int[] vulcan_a = Vulcan_a();
        long b = 0L;
        Label_0044: {
            try {
                b = lcmp(System.currentTimeMillis() - Vulcan_ez.INSTANCE.Vulcan__(), 10000L);
                if (vulcan_a == null) {
                    return (boolean)(b != 0L);
                }
                if (b >= 0) {
                    break Label_0044;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return (boolean)(b != 0L);
        }
        return (boolean)(b != 0L);
    }
    
    private static Boolean lambda$static$63(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x771C4D10B0D1L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_R = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_R = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_R = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_R(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 100;
                        if (vulcan_R < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 100;
                    if (vulcan_R >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$62(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          16010963303754
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HV:([Ljava/lang/Object;)I
        //    27: aload_3        
        //    28: ifnull          80
        //    31: bipush          20
        //    33: if_icmplt       79
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:([Ljava/lang/Object;)Z
        //    58: aload_3        
        //    59: ifnull          80
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    87: areturn        
        //    StackMapTable: 00 09 FF 00 27 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     36     39     43     Ljava/lang/RuntimeException;
        //  31     62     65     69     Ljava/lang/RuntimeException;
        //  43     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static Boolean lambda$static$61(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x4DAC5C047CE2L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_H = 0;
            Label_0071: {
                int vulcan_HF = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_HF = (vulcan_H = (Vulcan_sT.Vulcan_H(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_H = (vulcan_HF = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HF(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_H != 0);
                        }
                        final int n3 = 60;
                        if (vulcan_HF < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 60;
                    if (vulcan_HF >= n3) {
                        break Label_0082;
                    }
                    vulcan_H = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_H != 0);
        }
        int vulcan_H = 0;
        return (boolean)(vulcan_H != 0);
    }
    
    private static Boolean lambda$static$60(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          23542976592832
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    20: invokeinterface org/bukkit/entity/Player.isSleeping:()Z
        //    25: aload_3        
        //    26: ifnull          151
        //    29: ifne            143
        //    32: goto            39
        //    35: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    38: athrow         
        //    39: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    45: iconst_0       
        //    46: anewarray       Ljava/lang/Object;
        //    49: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //    52: aload_0        
        //    53: iconst_0       
        //    54: anewarray       Ljava/lang/Object;
        //    57: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    60: iconst_0       
        //    61: anewarray       Ljava/lang/Object;
        //    64: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t5:([Ljava/lang/Object;)I
        //    67: isub           
        //    68: aload_3        
        //    69: ifnull          151
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: bipush          40
        //    81: if_icmplt       143
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    94: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_H:()Lme/frep/vulcan/spigot/Vulcan___;
        //    97: iconst_0       
        //    98: anewarray       Ljava/lang/Object;
        //   101: invokevirtual   me/frep/vulcan/spigot/Vulcan___.Vulcan_b:([Ljava/lang/Object;)I
        //   104: aload_0        
        //   105: iconst_0       
        //   106: anewarray       Ljava/lang/Object;
        //   109: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   112: iconst_0       
        //   113: anewarray       Ljava/lang/Object;
        //   116: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_b:([Ljava/lang/Object;)I
        //   119: isub           
        //   120: aload_3        
        //   121: ifnull          151
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: bipush          40
        //   133: if_icmpge       154
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iconst_1       
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: goto            155
        //   154: iconst_0       
        //   155: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   158: areturn        
        //    StackMapTable: 00 0E FF 00 23 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 63 07 00 B7 43 01 47 07 00 B7 03 63 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     32     35     39     Ljava/lang/RuntimeException;
        //  29     72     75     79     Ljava/lang/RuntimeException;
        //  39     84     87     91     Ljava/lang/RuntimeException;
        //  79     124    127    131    Ljava/lang/RuntimeException;
        //  91     136    139    143    Ljava/lang/RuntimeException;
        //  131    144    147    151    Ljava/lang/RuntimeException;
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
    
    private static Boolean lambda$static$59(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_K(new Object[] { Vulcan_D.a ^ 0x21A8D63857C0L ^ 0x8AE2160A8CDL });
    }
    
    private static Boolean lambda$static$58(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x63DCD9517768L;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_tB = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_tB = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tB(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tB != 0);
                    }
                    final int n3 = 5;
                    if (n2 < n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 5;
                    if (n2 >= n3) {
                        break Label_0053;
                    }
                    vulcan_tB = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tB != 0);
        }
        int vulcan_tB = 0;
        return (boolean)(vulcan_tB != 0);
    }
    
    private static Boolean lambda$static$57(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x76438E89E000L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_L = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_L = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_L(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_L != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_L = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_L != 0);
        }
        int vulcan_L = 0;
        return (boolean)(vulcan_L != 0);
    }
    
    private static Boolean lambda$static$56(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          124212423959111
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_d:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          20
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$55(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x2EB84F50320CL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tH = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tH = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tH(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tH != 0);
                    }
                    final int n3 = 25;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 25;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tH = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tH != 0);
        }
        int vulcan_tH = 0;
        return (boolean)(vulcan_tH != 0);
    }
    
    private static Boolean lambda$static$54(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yX(new Object[0]);
    }
    
    private static Boolean lambda$static$53(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yY(new Object[0]);
    }
    
    private static Boolean lambda$static$52(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_g(new Object[0]);
    }
    
    private static Boolean lambda$static$51(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x10BB1CF76210L;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_C = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_C = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_C != 0);
                    }
                    final int n3 = 5;
                    if (n2 > n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 5;
                    if (n2 <= n3) {
                        break Label_0053;
                    }
                    vulcan_C = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_C != 0);
        }
        int vulcan_C = 0;
        return (boolean)(vulcan_C != 0);
    }
    
    private static Boolean lambda$static$50(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan__(new Object[0]);
    }
    
    private static Boolean lambda$static$49(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0xD5107F3D9CDL;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_O = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_O = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_O(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_O != 0);
                    }
                    final int n3 = 2;
                    if (n2 > n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 2;
                    if (n2 <= n3) {
                        break Label_0053;
                    }
                    vulcan_O = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_O != 0);
        }
        int vulcan_O = 0;
        return (boolean)(vulcan_O != 0);
    }
    
    private static Boolean lambda$static$48(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yy(new Object[0]);
    }
    
    private static Boolean lambda$static$47(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          53939653797660
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y_:([Ljava/lang/Object;)Z
        //    27: aload_3        
        //    28: ifnull          87
        //    31: ifne            79
        //    34: goto            41
        //    37: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: anewarray       Ljava/lang/Object;
        //    46: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    49: iconst_0       
        //    50: anewarray       Ljava/lang/Object;
        //    53: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_D:([Ljava/lang/Object;)I
        //    56: aload_3        
        //    57: ifnull          87
        //    60: goto            67
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: bipush          30
        //    69: if_icmpge       90
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: goto            91
        //    90: iconst_0       
        //    91: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    94: areturn        
        //    StackMapTable: 00 0A FF 00 25 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 47 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     34     37     41     Ljava/lang/RuntimeException;
        //  31     60     63     67     Ljava/lang/RuntimeException;
        //  41     72     75     79     Ljava/lang/RuntimeException;
        //  67     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    private static Boolean lambda$static$46(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          65988865766737
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    20: iconst_0       
        //    21: anewarray       Ljava/lang/Object;
        //    24: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H9:([Ljava/lang/Object;)I
        //    27: aload_3        
        //    28: ifnull          80
        //    31: bipush          20
        //    33: if_icmplt       79
        //    36: goto            43
        //    39: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    42: athrow         
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_S:([Ljava/lang/Object;)Z
        //    58: aload_3        
        //    59: ifnull          80
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    87: areturn        
        //    StackMapTable: 00 09 FF 00 27 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     36     39     43     Ljava/lang/RuntimeException;
        //  31     62     65     69     Ljava/lang/RuntimeException;
        //  43     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0043:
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
    
    private static Boolean lambda$static$45(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x446B066484C6L;
        final int[] vulcan_a = Vulcan_a();
        Label_0068: {
            int b = 0;
            Label_0057: {
                int n2;
                try {
                    n2 = (b = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tG(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    final int n3 = 20;
                    if (n2 < n3) {
                        break Label_0057;
                    }
                    break Label_0068;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 20;
                    if (n2 >= n3) {
                        break Label_0068;
                    }
                    b = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$44(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yh(new Object[0]);
    }
    
    private static Boolean lambda$static$43(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          85667258133467
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          115384083608969
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          70785586655605
        //    19: lxor           
        //    20: dup2           
        //    21: bipush          16
        //    23: lushr          
        //    24: lstore          5
        //    26: dup2           
        //    27: bipush          48
        //    29: lshl           
        //    30: bipush          48
        //    32: lushr          
        //    33: l2i            
        //    34: istore          7
        //    36: pop2           
        //    37: pop2           
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    41: astore          8
        //    43: iconst_0       
        //    44: anewarray       Ljava/lang/Object;
        //    47: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    50: aload           8
        //    52: ifnull          91
        //    55: ifeq            216
        //    58: goto            65
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    64: athrow         
        //    65: aload_0        
        //    66: iconst_0       
        //    67: anewarray       Ljava/lang/Object;
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //    73: iconst_0       
        //    74: anewarray       Ljava/lang/Object;
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //    80: ldc2_w          10
        //    83: lcmp           
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload           8
        //    93: ifnull          138
        //    96: ifge            216
        //    99: goto            106
        //   102: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_0        
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   114: lload_3        
        //   115: iconst_1       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   125: iconst_0       
        //   126: swap           
        //   127: aastore        
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y5:([Ljava/lang/Object;)Z
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload           8
        //   140: ifnull          213
        //   143: ifne            212
        //   146: goto            153
        //   149: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: aload_0        
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   161: lload           5
        //   163: iload           7
        //   165: i2s            
        //   166: iconst_2       
        //   167: anewarray       Ljava/lang/Object;
        //   170: dup_x1         
        //   171: swap           
        //   172: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   175: iconst_1       
        //   176: swap           
        //   177: aastore        
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   184: iconst_0       
        //   185: swap           
        //   186: aastore        
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Z
        //   190: aload           8
        //   192: ifnull          213
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: ifne            216
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: iconst_1       
        //   213: goto            217
        //   216: iconst_0       
        //   217: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   220: areturn        
        //    StackMapTable: 00 11 FF 00 3D 00 06 07 00 C9 04 04 04 01 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 4A 07 00 B7 03 5B 07 00 B7 43 01 4A 07 00 B7 03 6C 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     58     61     65     Ljava/lang/RuntimeException;
        //  55     84     87     91     Ljava/lang/RuntimeException;
        //  91     99     102    106    Ljava/lang/RuntimeException;
        //  96     131    134    138    Ljava/lang/RuntimeException;
        //  138    146    149    153    Ljava/lang/RuntimeException;
        //  143    195    198    202    Ljava/lang/RuntimeException;
        //  153    205    208    212    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0153:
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
    
    private static Boolean lambda$static$42(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y4(new Object[0]);
    }
    
    private static Boolean lambda$static$41(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x6BB5E7447619L;
        final int[] vulcan_a = Vulcan_a();
        Label_0068: {
            int b = 0;
            Label_0057: {
                int n2;
                try {
                    n2 = (b = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - vulcan_eR.Vulcan_F(new Object[0]).Vulcan_I(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    final int n3 = 30;
                    if (n2 < n3) {
                        break Label_0057;
                    }
                    break Label_0068;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 30;
                    if (n2 >= n3) {
                        break Label_0068;
                    }
                    b = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$40(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yA(new Object[0]);
    }
    
    private static Boolean lambda$static$39(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yw(new Object[0]);
    }
    
    private static Boolean lambda$static$38(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_E(new Object[0]);
    }
    
    private static Boolean lambda$static$37(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_D(new Object[0]);
    }
    
    private static Boolean lambda$static$36(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x3FCDC40E1E3CL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_tZ = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_tZ = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tZ(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_tZ != 0);
                    }
                    final int n3 = 15;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 15;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_tZ = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_tZ != 0);
        }
        int vulcan_tZ = 0;
        return (boolean)(vulcan_tZ != 0);
    }
    
    private static Boolean lambda$static$35(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_c(new Object[0]);
    }
    
    private static Boolean lambda$static$34(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yO(new Object[0]);
    }
    
    private static Boolean lambda$static$33(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x73C1A4A7D3A1L;
        final int[] vulcan_a = Vulcan_a();
        Label_0053: {
            int vulcan_ta = 0;
            Label_0042: {
                int n2;
                try {
                    n2 = (vulcan_ta = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_ta(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_ta != 0);
                    }
                    final int n3 = 5;
                    if (n2 < n3) {
                        break Label_0042;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 5;
                    if (n2 >= n3) {
                        break Label_0053;
                    }
                    vulcan_ta = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_ta != 0);
        }
        int vulcan_ta = 0;
        return (boolean)(vulcan_ta != 0);
    }
    
    private static Boolean lambda$static$32(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y8(new Object[0]);
    }
    
    private static Boolean lambda$static$31(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_r(new Object[0]);
    }
    
    private static Boolean lambda$static$30(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x73F7787F73BAL;
        final int[] vulcan_a = Vulcan_a();
        Label_0122: {
            Label_0104: {
                double b = 0.0;
                double n4 = 0.0;
                Label_0078: {
                    double n3 = 0.0;
                    Label_0064: {
                        Label_0038: {
                            int n2;
                            try {
                                n2 = (int)(n3 = (n4 = (b = lcmp(System.currentTimeMillis() - vulcan_eR.getJoinTime(), 30000L))));
                                if (vulcan_a == null) {
                                    break Label_0064;
                                }
                                if (n2 < 0) {
                                    break Label_0038;
                                }
                                break Label_0122;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (n2 >= 0) {
                                    break Label_0122;
                                }
                                n4 = (n3 = (b = dcmpg(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_F(new Object[0]), -0.05000000074505806)));
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (vulcan_a == null) {
                                break Label_0104;
                            }
                            if (n3 < 0) {
                                break Label_0078;
                            }
                            break Label_0122;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n3 >= 0) {
                            break Label_0122;
                        }
                        b = (n4 = dcmpl(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_F(new Object[0]), -0.10000000149011612));
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return (boolean)(b != 0.0);
                    }
                    if (n4 <= 0) {
                        break Label_0122;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            double b = 1;
            return (boolean)(b != 0.0);
        }
        double b = 0;
        return (boolean)(b != 0.0);
    }
    
    private static Boolean lambda$static$29(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x1170B57AD98DL;
        final int[] vulcan_a = Vulcan_a();
        Label_0083: {
            Label_0065: {
                int b = 0;
                double vulcan_y = 0.0;
                Label_0043: {
                    int n2;
                    try {
                        n2 = (int)(vulcan_y = (b = dcmpl(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_F(new Object[0]), 0.0)));
                        if (vulcan_a == null) {
                            break Label_0065;
                        }
                        if (n2 == 0) {
                            break Label_0043;
                        }
                        break Label_0083;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n2 != 0) {
                            break Label_0083;
                        }
                        b = (int)(vulcan_y = (vulcan_eR.Vulcan_l(new Object[0]).Vulcan_y(new Object[0]) ? 1 : 0));
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_a == null) {
                        return (boolean)(b != 0);
                    }
                    if (vulcan_y == 0) {
                        break Label_0083;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            int b = 1;
            return (boolean)(b != 0);
        }
        int b = 0;
        return (boolean)(b != 0);
    }
    
    private static Boolean lambda$static$28(final Vulcan_eR vulcan_eR) {
        return Vulcan_eS.Vulcan_H(new Object[] { Vulcan_D.a ^ 0x33E07F3A9C3BL ^ 0x68E3CB9FB892L, vulcan_eR.Vulcan_h(new Object[0]) });
    }
    
    private static Boolean lambda$static$27(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_d(new Object[0]);
    }
    
    private static Boolean lambda$static$26(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          55193476678448
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          29911440604221
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          70069175474590
        //    19: lxor           
        //    20: dup2           
        //    21: bipush          16
        //    23: lushr          
        //    24: lstore          5
        //    26: dup2           
        //    27: bipush          48
        //    29: lshl           
        //    30: bipush          48
        //    32: lushr          
        //    33: l2i            
        //    34: istore          7
        //    36: pop2           
        //    37: pop2           
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    41: astore          8
        //    43: aload_0        
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    51: lload_3        
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Z
        //    68: aload           8
        //    70: ifnull          164
        //    73: ifne            142
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload_0        
        //    84: iconst_0       
        //    85: anewarray       Ljava/lang/Object;
        //    88: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    91: lload           5
        //    93: iload           7
        //    95: i2s            
        //    96: iconst_2       
        //    97: anewarray       Ljava/lang/Object;
        //   100: dup_x1         
        //   101: swap           
        //   102: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   105: iconst_1       
        //   106: swap           
        //   107: aastore        
        //   108: dup_x2         
        //   109: dup_x2         
        //   110: pop            
        //   111: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Z
        //   120: aload           8
        //   122: ifnull          164
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: ifne            183
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: aload_0        
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_y:([Ljava/lang/Object;)Z
        //   157: goto            164
        //   160: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   163: athrow         
        //   164: aload           8
        //   166: ifnull          180
        //   169: ifeq            183
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: iconst_1       
        //   180: goto            184
        //   183: iconst_0       
        //   184: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   187: areturn        
        //    StackMapTable: 00 0D FF 00 4F 00 06 07 00 C9 04 04 04 01 07 00 CA 00 01 07 00 B7 03 6C 07 00 B7 43 01 45 07 00 B7 03 51 07 00 B7 43 01 4A 07 00 B7 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     76     79     83     Ljava/lang/RuntimeException;
        //  73     125    128    132    Ljava/lang/RuntimeException;
        //  83     135    138    142    Ljava/lang/RuntimeException;
        //  132    157    160    164    Ljava/lang/RuntimeException;
        //  164    172    175    179    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0083:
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
    
    private static Boolean lambda$static$25(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x65041F482D61L;
        final int[] vulcan_a = Vulcan_a();
        Label_0090: {
            int vulcan_b2 = 0;
            Label_0079: {
                int vulcan_b = 0;
                Label_0063: {
                    Label_0041: {
                        int n2;
                        try {
                            n2 = (vulcan_b = (vulcan_b2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_b(new Object[0])));
                            if (vulcan_a == null) {
                                break Label_0063;
                            }
                            if (n2 > 0) {
                                break Label_0041;
                            }
                            break Label_0090;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 <= 0) {
                                break Label_0090;
                            }
                            vulcan_b2 = (vulcan_b = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_b(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_b2 != 0);
                        }
                        final int n3 = 30;
                        if (vulcan_b < n3) {
                            break Label_0079;
                        }
                        break Label_0090;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 30;
                    if (vulcan_b >= n3) {
                        break Label_0090;
                    }
                    vulcan_b2 = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_b2 != 0);
        }
        int vulcan_b2 = 0;
        return (boolean)(vulcan_b2 != 0);
    }
    
    private static Boolean lambda$static$24(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x5571C5008FFCL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_td = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_td = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_td(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_td != 0);
                    }
                    final int n3 = 60;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 60;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_td = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_td != 0);
        }
        int vulcan_td = 0;
        return (boolean)(vulcan_td != 0);
    }
    
    private static Boolean lambda$static$23(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yj(new Object[0]);
    }
    
    private static Boolean lambda$static$22(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_pc(new Object[0]);
    }
    
    private static Boolean lambda$static$21(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x2B839B115498L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_tV = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_tV = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_tV = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_tV(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 10;
                        if (vulcan_tV > n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 10;
                    if (vulcan_tV <= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$20(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_G(new Object[0]);
    }
    
    private static Boolean lambda$static$19(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x513114DE261DL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_u = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_u = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_u(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_u != 0);
                    }
                    final int n3 = 50;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 50;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_u = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_u != 0);
        }
        int vulcan_u = 0;
        return (boolean)(vulcan_u != 0);
    }
    
    private static Boolean lambda$static$18(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yU(new Object[0]);
    }
    
    private static Boolean lambda$static$17(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x66C54FD80538L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_R = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_R = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_R(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_R != 0);
                    }
                    final int n3 = 80;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 80;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_R = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_R != 0);
        }
        int vulcan_R = 0;
        return (boolean)(vulcan_R != 0);
    }
    
    private static Boolean lambda$static$16(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_B(new Object[0]);
    }
    
    private static Boolean lambda$static$15(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x1B091C126645L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_t4 = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_t4 = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_t4(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_t4 != 0);
                    }
                    final int n3 = 20;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 20;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_t4 = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_t4 != 0);
        }
        int vulcan_t4 = 0;
        return (boolean)(vulcan_t4 != 0);
    }
    
    private static Boolean lambda$static$14(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x28F43C459097L;
        final int[] vulcan_a = Vulcan_a();
        boolean allMatch = false;
        Label_0096: {
            Label_0063: {
                List list2 = null;
                Label_0041: {
                    List list;
                    try {
                        list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_k(new Object[0]));
                        if (vulcan_a == null) {
                            break Label_0063;
                        }
                        if (list != null) {
                            break Label_0041;
                        }
                        break Label_0096;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (list == null) {
                            break Label_0096;
                        }
                        list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_k(new Object[0]);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    allMatch = list2.stream().allMatch(Vulcan_b::Vulcan_jt);
                    if (vulcan_a == null) {
                        return allMatch;
                    }
                    if (allMatch) {
                        break Label_0096;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            return allMatch;
        }
        return allMatch;
    }
    
    private static Boolean lambda$static$13(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x5B130CA69741L;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_Hy = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_Hy = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_Hy(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_Hy != 0);
                    }
                    final int n3 = 100;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 100;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_Hy = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_Hy != 0);
        }
        int vulcan_Hy = 0;
        return (boolean)(vulcan_Hy != 0);
    }
    
    private static Boolean lambda$static$12(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yt(new Object[0]);
    }
    
    private static Boolean lambda$static$11(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_j(new Object[0]);
    }
    
    private static Boolean lambda$static$10(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x677CADC8B228L;
        final int[] vulcan_a = Vulcan_a();
        Label_0081: {
            int vulcan_i = 0;
            Label_0070: {
                int vulcan_z = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_z = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0081;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0081;
                            }
                            vulcan_i = (vulcan_z = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_z(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 5;
                        if (vulcan_z < n3) {
                            break Label_0070;
                        }
                        break Label_0081;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 5;
                    if (vulcan_z >= n3) {
                        break Label_0081;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$9(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x78BE97BB8521L;
        final int[] vulcan_a = Vulcan_a();
        Label_0082: {
            int vulcan_i = 0;
            Label_0071: {
                int vulcan_z = 0;
                Label_0055: {
                    Label_0033: {
                        int n2;
                        try {
                            n2 = (vulcan_z = (vulcan_i = (Vulcan_sT.Vulcan_i(new Object[0]) ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0055;
                            }
                            if (n2 != 0) {
                                break Label_0033;
                            }
                            break Label_0082;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0082;
                            }
                            vulcan_i = (vulcan_z = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_z(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_i != 0);
                        }
                        final int n3 = 40;
                        if (vulcan_z < n3) {
                            break Label_0071;
                        }
                        break Label_0082;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = 40;
                    if (vulcan_z >= n3) {
                        break Label_0082;
                    }
                    vulcan_i = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_i != 0);
        }
        int vulcan_i = 0;
        return (boolean)(vulcan_i != 0);
    }
    
    private static Boolean lambda$static$8(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_X(new Object[0]);
    }
    
    private static Boolean lambda$static$7(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yo(new Object[0]);
    }
    
    private static Boolean lambda$static$6(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x40690903154CL;
        final int[] vulcan_a = Vulcan_a();
        Label_0054: {
            int vulcan_j = 0;
            Label_0043: {
                int n2;
                try {
                    n2 = (vulcan_j = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_j(new Object[0]));
                    if (vulcan_a == null) {
                        return (boolean)(vulcan_j != 0);
                    }
                    final int n3 = 20;
                    if (n2 < n3) {
                        break Label_0043;
                    }
                    break Label_0054;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int n3 = 20;
                    if (n2 >= n3) {
                        break Label_0054;
                    }
                    vulcan_j = 1;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            return (boolean)(vulcan_j != 0);
        }
        int vulcan_j = 0;
        return (boolean)(vulcan_j != 0);
    }
    
    private static Boolean lambda$static$5(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x5C2B5355DCC6L;
        final int[] vulcan_a = Vulcan_a();
        Label_0079: {
            int vulcan_qC = 0;
            Label_0068: {
                int vulcan_w = 0;
                Label_0051: {
                    Label_0029: {
                        int n2;
                        try {
                            n2 = (vulcan_w = (vulcan_qC = (Vulcan__j.Vulcan_qC ? 1 : 0)));
                            if (vulcan_a == null) {
                                break Label_0051;
                            }
                            if (n2 != 0) {
                                break Label_0029;
                            }
                            break Label_0079;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == 0) {
                                break Label_0079;
                            }
                            vulcan_qC = (vulcan_w = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_a == null) {
                            return (boolean)(vulcan_qC != 0);
                        }
                        final int n3 = Vulcan__j.Vulcan_a;
                        if (vulcan_w < n3) {
                            break Label_0068;
                        }
                        break Label_0079;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n3 = Vulcan__j.Vulcan_a;
                    if (vulcan_w >= n3) {
                        break Label_0079;
                    }
                    vulcan_qC = 1;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            return (boolean)(vulcan_qC != 0);
        }
        int vulcan_qC = 0;
        return (boolean)(vulcan_qC != 0);
    }
    
    private static Boolean lambda$static$4(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_pM(new Object[0]);
    }
    
    private static Boolean lambda$static$3(final Vulcan_eR vulcan_eR) {
        return vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yJ(new Object[0]);
    }
    
    private static Boolean lambda$static$2(final Vulcan_eR p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          115581855128316
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_D.Vulcan_a:()[I
        //    11: astore_3       
        //    12: invokestatic    java/lang/System.currentTimeMillis:()J
        //    15: aload_0        
        //    16: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //    19: lsub           
        //    20: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y5:J
        //    23: lcmp           
        //    24: aload_3        
        //    25: ifnull          85
        //    28: iflt            77
        //    31: goto            38
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    37: athrow         
        //    38: aload_0        
        //    39: iconst_0       
        //    40: anewarray       Ljava/lang/Object;
        //    43: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    46: iconst_0       
        //    47: anewarray       Ljava/lang/Object;
        //    50: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_tn:([Ljava/lang/Object;)I
        //    53: aload_3        
        //    54: ifnull          85
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_im:I
        //    67: if_icmpge       88
        //    70: goto            77
        //    73: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: iconst_1       
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan_D.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: goto            89
        //    88: iconst_0       
        //    89: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    92: areturn        
        //    StackMapTable: 00 0A FF 00 22 00 03 07 00 C9 04 07 00 CA 00 01 07 00 B7 03 55 07 00 B7 43 01 48 07 00 B7 03 43 07 00 B7 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     31     34     38     Ljava/lang/RuntimeException;
        //  28     57     60     64     Ljava/lang/RuntimeException;
        //  38     70     73     77     Ljava/lang/RuntimeException;
        //  64     78     81     85     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0038:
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
    
    private static Boolean lambda$static$1(final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_D.a ^ 0x32B30EA24E25L;
        final int[] vulcan_a = Vulcan_a();
        boolean chunkLoaded = false;
        Label_0088: {
            try {
                chunkLoaded = vulcan_eR.Vulcan_h(new Object[0]).getWorld().isChunkLoaded(NumberConversions.floor(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_u(new Object[0])) >> 4, NumberConversions.floor(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_K(new Object[0])) >> 4);
                if (vulcan_a == null) {
                    return chunkLoaded;
                }
                if (chunkLoaded) {
                    break Label_0088;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return chunkLoaded;
        }
        return chunkLoaded;
    }
    
    private static Boolean lambda$static$0(final Vulcan_eR vulcan_eR) {
        final long l = Vulcan_D.a ^ 0x7940536E4908L ^ 0x75FCC2CFE757L;
        final int[] vulcan_a = Vulcan_a();
        double b = 0.0;
        Label_0061: {
            try {
                b = dcmpg(Vulcan_sT.Vulcan_i(new Object[] { l }), 19.25);
                if (vulcan_a == null) {
                    return (boolean)(b != 0.0);
                }
                if (b >= 0) {
                    break Label_0061;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return (boolean)(b != 0.0);
        }
        return (boolean)(b != 0.0);
    }
    
    private static Vulcan_D[] Vulcan_q() {
        return new Vulcan_D[] { Vulcan_D.TPS, Vulcan_D.CHUNK, Vulcan_D.JOINED, Vulcan_D.CAKE, Vulcan_D.BAMBOO, Vulcan_D.ENTITY_CRAM_FIX, Vulcan_D.AROUND_SLIME, Vulcan_D.SIGN, Vulcan_D.PRESSURE_PLATE, Vulcan_D.SWIMMING, Vulcan_D.SWIMMING_JESUS, Vulcan_D.COLLIDING_HORIZONTALLY, Vulcan_D.DRIPSTONE, Vulcan_D.HIGH_FLY_SPEED, Vulcan_D.GLITCHED_BLOCKS_ABOVE, Vulcan_D.PROJECTILE_DAMAGE, Vulcan_D.CHEST, Vulcan_D.ATTACK_DAMAGE, Vulcan_D.SKULL, Vulcan_D.EXPLOSION, Vulcan_D.STAIRS, Vulcan_D.HIGH_LEVITATION, Vulcan_D.FENCE_GATE, Vulcan_D.POWDER_SNOW, Vulcan_D.DRAGON_DAMAGE, Vulcan_D.JUMP_BOOST_RAN_OUT, Vulcan_D.LAGGED_NEAR_GROUND, Vulcan_D.SNOW, Vulcan_D.NETHERITE_ARMOR, Vulcan_D.FAST_ZERO, Vulcan_D.JOINED_CHUNK_LOAD, Vulcan_D.NEAR_SOLID, Vulcan_D.CAMPFIRE, Vulcan_D.CANCELLED_MOVE, Vulcan_D.CARPET, Vulcan_D.FLOWER_POT, Vulcan_D.EMPTIED_BUCKET, Vulcan_D.END_ROD, Vulcan_D.HOPPER, Vulcan_D.CHAIN, Vulcan_D.DOOR, Vulcan_D.PICKED_UP_ITEM, Vulcan_D.ANVIL, Vulcan_D.LAGGED_NEAR_GROUND_MODERN, Vulcan_D.FULLY_SUBMERGED, Vulcan_D.RESPAWN, Vulcan_D.ICE, Vulcan_D.BED, Vulcan_D.SLAB, Vulcan_D.HIGH_JUMP_BOOST, Vulcan_D.LILY_PAD, Vulcan_D.HIGH_SPEED, Vulcan_D.WALL, Vulcan_D.SWEET_BERRIES, Vulcan_D.CONDUIT, Vulcan_D.PLACED_WEB, Vulcan_D.PISTON, Vulcan_D.CHORUS_FRUIT, Vulcan_D.ENDER_PEARL, Vulcan_D.NEAR_GROUND, Vulcan_D.SLEEPING, Vulcan_D.SOUL_SPEED, Vulcan_D.TRAPDOOR, Vulcan_D.FISHING_ROD, Vulcan_D.PLUGIN_LOAD, Vulcan_D.RIPTIDE, Vulcan_D.FIREWORK, Vulcan_D.SPECTATOR, Vulcan_D.CAULDRON, Vulcan_D.ENTITY_COLLISION, Vulcan_D.DEATH, Vulcan_D.DEPTH_STRIDER, Vulcan_D.LEVITATION, Vulcan_D.FROZEN, Vulcan_D.DIGGING, Vulcan_D.BLOCK_BREAK, Vulcan_D.PLACING, Vulcan_D.SPEED_RAN_OUT, Vulcan_D.ATTRIBUTE_MODIFIER, Vulcan_D.SERVER_POSITION, Vulcan_D.SERVER_POSITION_FAST, Vulcan_D.SERVER_POSITION_FAST_FAST, Vulcan_D.CANCELLED_PLACE, Vulcan_D.BLOCK_PLACE, Vulcan_D.BLOCK_PLACE_FAST, Vulcan_D.SWIMMING_ON_OLD_VERSION, Vulcan_D.FULLY_STUCK, Vulcan_D.PLACED_CLIMBABLE, Vulcan_D.PARTIALLY_STUCK, Vulcan_D.NOT_MOVING, Vulcan_D.PLACED_SLIME, Vulcan_D.FIREBALL, Vulcan_D.WORLD_CHANGE, Vulcan_D.FALL_DAMAGE, Vulcan_D.ILLEGAL_BLOCK, Vulcan_D.HONEY, Vulcan_D.SCAFFOLDING, Vulcan_D.HALF_BLOCK, Vulcan_D.SHULKER, Vulcan_D.GLIDING, Vulcan_D.GLIDING_TEST, Vulcan_D.ELYTRA, Vulcan_D.VELOCITY, Vulcan_D.DEAD, Vulcan_D.WEB, Vulcan_D.SOUL_SAND, Vulcan_D.CINEMATIC, Vulcan_D.FAST, Vulcan_D.LENIENT_SCAFFOLDING, Vulcan_D.WINDOW_CLICK, Vulcan_D.DROPPED_ITEM, Vulcan_D.CANCELLED_BREAK, Vulcan_D.MYTHIC_MOB, Vulcan_D.CREATIVE, Vulcan_D.AUTOCLICKER_NON_DIG, Vulcan_D.AUTOCLICKER, Vulcan_D.COLLIDING_VERTICALLY, Vulcan_D.SLOW_FALLING, Vulcan_D.BUBBLE_COLUMN, Vulcan_D.FENCE, Vulcan_D.JUMP_BOOST, Vulcan_D.FLIGHT, Vulcan_D.COMBO_MODE, Vulcan_D.DOLPHINS_GRACE, Vulcan_D.TELEPORT, Vulcan_D.SERVER_VERSION, Vulcan_D.KELP, Vulcan_D.CLIENT_VERSION, Vulcan_D.SLIME, Vulcan_D.BOAT, Vulcan_D.BUKKIT_VELOCITY, Vulcan_D.SEA_PICKLE, Vulcan_D.SEAGRASS, Vulcan_D.TURTLE_EGG, Vulcan_D.SHULKER_BOX, Vulcan_D.WATERLOGGED, Vulcan_D.CLIMBABLE, Vulcan_D.LIQUID, Vulcan_D.GLASS_PANE, Vulcan_D.FARMLAND, Vulcan_D.VEHICLE, Vulcan_D.VOID };
    }
    
    static {
        a = Vulcan_a.a(-3388624875827971212L, 6595583463722087798L, MethodHandles.lookup().lookupClass()).a(12202691708447L);
        final int[] array = new int[5];
        final long n = Vulcan_D.a ^ 0x1CF93147EA76L;
        Vulcan_D(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] array2 = new String[142];
        int n2 = 0;
        String s;
        int n3 = (s = ")\u00cc1)k|\u0003\u009d\u00fd·<´\u0098\t¼\u00e0\bx\u00ca\u00f7\u0000q:\u0012P\u0018\u00fc+¿+\u007f\u00ad\u001f\u00c2\u00e2\u00f8\u00e8XaJ\u00e7\u00dc\u0019|sW\u00c7L&>\u0010\u008dj\u008d\u00f3\u00e8l\u00d5´\u009aF\u0011\u00d9i\u00c6\u00c8R\u0010I\f\u00ea\u0080\u00ff\u00f9\u00e2,\u00ec\u0089z?\u00e7{J\u0001\u0010\r\u0092vd\u008a`\u00c5_1¥`\nz\u00fe¢y\u0018»\u0090\u00e0\u00cd\u00d7\u00c6\u00dd\u00d55\u001aq\u00ffd½v_<\u0089\u001f\u007f\u009a\u00dc:¤\b\u00e6\u00de\u008b\u0081£\u0095\u00f6M\u0010?\u00fb\u00e0j\u00d8\b\u0019}!!$¢£x\u0017\u00e1\u0018©5$>\u0016\u000b4\u00cc\u0001\u00fd-\u0016\u00de´\u009b\u00ff\u0001oMi\u0010\u0006}\u00c8\u0010®\u00e6®\u0013\u00ca)`\u0085\u001d{y\u00f2±¢2£\u0010\u0096z®\u00c7\u0001>\u00fa\u00ea\u0002\u00c7\u00f2x@)DV\u0018±®\u008f\u00f6\"\u0090\n\u0011\u00fd¼~ª>!¡Xn\u00d1\u0006\bA\u0095¶o\u0010\u00deqZJ\u009e±7d(;G\u0018-GZ\u00e2 ©5$>\u0016\u000b4\u00cc\u0001\u00fd-\u0016\u00de´\u009b\u00ff\u00fc\u0085\u00fd{B\u00cf\u00e3\u0093\u00db{o\u008c\\=\u0007\u00cb\bz5h\u00c7g:gQ\u0010ª3\u00d4\u00e0`\u009d\u00e5yM©\u0081f\u00dc\u00d4\u00f0c\u0010z\u008b{®\u0087(\u00e75\u00df$\u00d1\u00f3\u00e4&\u00d4\u0091\u0010,²G8\u00faºY\u001dV\u008e7G\u0089#¤¸\u0010\u00f2\u0016\u009e\u0094\u0017\u0086%@\u0088h\u0099D;\bBi\u0010¹\u00f7u\u0016FT%,\u00da® \u00dabDºN\bD®1a\u00d5Y\u001ae\u0010¢\u00e2/B\u001a\u001dE\u0000\"¿\u00d1\u0098º:\u00cdj\u00100\u0089+3\u009d\u0084««+V,]sZ$!\u0010©\u009e²\u0010 \u00ea\u00c2\u0095dv\u00c3¥\u00f37¨?\b³\u00ff\u00d1\u009a\u001b\u0006Z¡\b\u00f89\u0096\u00fc\u00eew|\u00ff\u0010 \u0007\u00f4j\u00c1\u0088A\u00d9\u00cb\u00cf\\\u00e1s\u00df¼\u0080\b\u00f6\u00f4\u00c0H\u0093\u00d6\u0007\"\u0010\u00cf°z\u00e6±Kº\u00ed8\u001fY\u009a\u001fa\u0095\n\b\u001e\u009c\u00d6:'j\u009b\u001d\u0010®\u00e6®\u0013\u00ca)`\u0085\u0088\u00f2\u0006c.8¬\u00ca\u0010\u0095\u00d4nat\u0091\u00f3,0\u0080C:|\u00e67T\u0018\u00f7¥\u00d2?¥\u00d2\u0013f\u00f6Q\u00dbG\u0099\u00d3K\r\u00d6\u00fc\u0084\u00d3\u00c6H\u0003Q\u0010\\\u00e5\u0005\u007f$\u009e-ºg\u001e\u0081<º\u0095K\u00cf\u0010M\u000f\u0001\u00f4&\u00f7\u00fe\u00c0'R\u0097¿\u0096\u0006\t\u0090\u0010\u00eb=¿F\u0014\u00fc½%M½\u0012\u0080\u00ed\u009c·K\u0010\u0007Hf\u0019\u0092@\u001by¶4\u000b\u00f9\u00caR\u0087\u00f7\b»\u0011\u0004z\u00f5\u0095\u00f9\u0019\b¬;\u00db«\u00c7\u008a:§\b\u008f\u00eekK\u0089<y\"\bµ\u00d1A\u00f6u®\u009d=\u0010\u00eb\u001cB\u0011f\bA\u00c8«\u0005a\u00c9²\u0011ª\u008b\b\u009c%\u0017+\u008b\u001a\u0011\u00f6\b\u00e7HM\u001a\u00c2\u00f4µm\b\u00e4´\u00ee\u00f2\u001c\u007fS!\u0018U[»5\u0018³\u00d4UR\u00c7¨\u00ad\u00fak\\\u00d7\u00d8W\u0093°µ\u00fa\u0096\u007f\u0010c\u001d©ANQ\u00f0\u00f0\u0006'S\u009a\u00d9\u00cd:k\u0010\u0005\u0006\u00c2\u0018\u0085\u0016\u00eaDIL\u0002\u00e8\u00c3\u00c2\u00f9\u0018\u0010\u0080H-\u00fc\u0090\u00dc>\u00c0\u008eU4·\u00c5*k\u00f5\u0010P\u00f7¼&¤\r\\F%u\u0001²\u00fd\u00d1\u0088U\u0018®}\u008c\u00d0\u0091©\u0082²\n\u00c1«\u00e7\u00caOT\u001a\u0095\u008d\u00ce\u00fd¸}\u00ed2\u0010Lu\u009d\tK\u00c2G©\u00ef\u00d4¾\u00c0'\u00ee\u00803\u0010\u0010´b\u00c3+\u00c1t¤'\u00f5©\u0090)0 \u00c1\b±E^\u00e1§\u00ca{\u00ad\u0010\u00fb\u00d3Eo\u00c7\r·+j\u00f2³\u0007\u00d1\u0001\u009c¬\u0010®}\u008c\u00d0\u0091©\u0082²±\u00cc%\u0018\u001d\u00fa£\u009f\u0010±®\u008f\u00f6\"\u0090\n\u0011\u00c7*M\u0000YC\u00ff\u00cf\u0010PX\u00f5$\u00db\u00e7<:\u0082W)\u009eZ\u0086\u0089±\b\u000e\u009ec\u0086z\u00fc\u00adW\u0010\u0003\u00d3\u00ec\u00ce\u00e1¯\u00c1%\u0012gi§3\u00c1\u001a¾\u0018\u009f\u00f6\u00dc\u00c0\u00dfo\u00ff°\u001bQ\u00f1³6,\u008c\u0017q¢\u00f7l\u001f\u00c5®\u00e0\u0010D\u00ed\u0086R3\u00ef=\u00cdB`3w¦\u00e2\u00cck\bq|b\u00e5S\u009d\u0018d\u0018\u00fa]\u009f\u00daW¢¶\u009d\u00eb\u00da\u008b\u0080¼ut\u0098\u00ee\rp\u00e4\u00c2\u00f3\u0002\r\u0010\u00d7}\u0000\u00ea²\u00f7%\u00ca\u00e1g\u00dbB<$\u0080q\u0010±]\u00e2\u00c2\u0091\u0081\u00d5.\u0085\b\u00c5XwB\u0099\u00f1\u0010²\u001f\u000e\u00ad\u0006¦\u00d9[[\b\u000f¶+Z\u00d6\n\b¯!g\u00d7(\u00eb\u0003\u00d7\b \u00fd\u009e¨\u0007\u009fXµ\u0010®\u00e6®\u0013\u00ca)`\u0085Kº\u0090\u009a\u00cf¡\u00c1,\b\u00d4*;\u00f7\u00f4u;\u00e7\u0010\u0087¢\u00eb\u00ce#µ\u00e0\u00fa\u00ed\u00d2g8\u00d6\u00cb\u00cf½\u0010\u009eRZ\u00ee\u00db·|\f$\u0093\u0005\u00fd\u009a\u00d0\u00d8\u00ff\u0010\u00f4\u00d3¸\\\u00c4\u00d6\u00edRe|2\u00cc\u00cc\u00f1¡±\u0010\u00dau\u0003¡\u001a¤°\u00c4\u001f='\u00fa_\u00f9ª)\b\u009dAI2*\u0083\u009c\u00f6\u0010\u0094\u00c36\u00d2\u00c44VER\u00f0o\u009a²\u0098V\u0082\bj©¢\u00e0]\u008bh¼\b\u00ffD\u00d6M\u00e6B\"\u0002 \u00f7¥\u00d2?¥\u00d2\u0013f\u00f6Q\u00dbG\u0099\u00d3K\r\u00da\u00d8\u00c1>\u00ad\u001e\u000b{kº\u0012\u00e7\u00fdI\u00e5\u0098\u0010\u00c0\u00fe\u009e¾\u0018¾.&\u0017S\r\u00e4\u00e7¿\u00e1+\u0010d¦\u0093w\u007f4&\u00e6g?\u001b\u00e59\u008c\u00878\b\u00d61\u00ebw/a\t%\u0010sx\u00ad®cNµJ\u0016\u0084± \u00d6\u0004¾\u001a\u0010U[»5\u0018³\u00d4U\u0018Y\u0006?\u0086\fme\u0018\u0010h\u00e7?\u0011\u00f0\u0087rE]\u00e8\u001e\u00fd\\¿\u008d\u00e9?,AI/v \bho\u0091AX\u00e1\u0095¦\u0010\u001a§\u00cc\u00dcf©§\u000f\u00e7w\u00e3\u001c\u0017º\u0002_\u0018 \u0007\u00f4j\u00c1\u0088A\u00d9¥Xu:\u0010\f=\u0019®A\u00e4gzd\u0015e\u0010W\u00ee\u00d2{\u00cc\b\u00cc\u00dfZ\u00ce\"\u00ebj©\u00fd\u0091\u0010lAB\u0093¿\u00f6ohc;$\u00fa®\u00e2C)\u0010h\u0090BuW\u00e5q\u00e3W\u00e9b\u0084\u007f¾\u00cd\u00f2\b\u00e1\u00d6\u008a\u00fa%\u00e7\u00c6\u00ad\u00106vA\u000e\u0099\u00dd\u009f\u0011\u00ec\u00d9MX\u0000\u000e\u00d6\u0010\b8µ\u0088_\b«°C\u0010\u00d8\u00de\u00e5\u0091MdY1q+\u0092\u0083h'\u00c9\u0004\u0010\u001c\u00ed2Q\u00f9Z\u00d0\u0012r\u0099\"\u00ee°¹2\u00dc\u0010\u009f\r\u0093\u00e5\u00db\u00f1\u00ee±¯!~¼\u0088\u0081\u0004\u00e8\bM\u00f2\u00fb\u0087*}\u00cf$\u0010\u00db\u000e\u001a%U\u009c_uQ¼m¶«.\u00e76\u0018\u00d2\u0080a\u00c9\u0001\u00d1\u00d8\u008f\u00c6\u00e6¤\u00c1{w\u0099gEfi\u00f3`©\u0082~\b\r\u0097 \u00e5\u0096^q^\b\u009e\u00c7P¿:\u000b\u009b\u00ff\b\u00f3\u009c\u00d3\u00c4\u00cf)\u00eeY\u0010o\u00f0\u001e\u001b+\u009a\u00c2\u00f2¬¤L\u008a½Z\u0099\u00f2\u0010\u0087xuv4Z\u00ad\u00e0\u00d6\u0083|-\u00e1%[\u00e8\u0010\u00c2\u0082IT\u0082\u00da\u00c0\u008d\u00d3Y\u00d2>/(#a\u0010\u0087>{\u00cc\u00eda\u00fa»\u0001\u00ce\r\u009c\u009a&\u0005\u00fa\u0018\u008dj\u008d\u00f3\u00e8l\u00d5´\u00d8\u000b[9\u0093\u009d\u001d%X\u00de\u00c4¸ |\u00fa\u008c\u0010\u009082\u00e7\u007f jI\u0017\u00ee\u00de¯\u0091a¯\u00c3\u0010j\u009a\u00ff\u00e3=b\u001f§\u00c1\u0084^\u00e2\u0097¢\u0090\u00cd\u0010n[C\u00ee4\u0099ª\u00c8/\u00c0¼\u00ff\u0003\u0015IQ\bH\u0088\u008a\u0012¦ x\u001e\b\u00ff\tA\u0086\b´l3\u0010 \u0007\u00f4j\u00c1\u0088A\u00d9\u00e4\u0089\u0000¾¸\u00ebH\u00e8\u0010\u0007\u00ef#\u000f\u0000³K]µm\u0005\u009fd\u009bFr\u0010U2\u00c8\u00043.\u00c1\u0090\u00f5#\u00d5\u00e8\u008fª\u009d\u0005\b¥\u00ec\u00c4\u001fW¹\u00e2\u0082\u0018»\u0090\u00e0\u00cd\u00d7\u00c6\u00dd\u00d5\u0086\u00f7\u0094\u0088\u00d9\u00d0\u00ad\u0087\u0082\u0019:)\u0017\u00d1\u00ces\u0010\u0011\u0092\u00c6¢l\u00e8XH.%\u00e4\u00caV-¤\u009b\b3\u007f\u0011f\u00dbO/\u00db\u0010\u00c5\u008e±\u001cej\u000e7Y\u00c8\u00f0°»F\u0000y\b*F|¨\u0087\u00d4\u00e9\u00e1\u0010\u00c8(.Vµ\u0000s¯}\u0010i\u00f9#\u00fe\\\u00c3\u0010\u0086r,$|\u0019\u0090«8\u001c\u00d4\u00f6\u00d5\r\u00e1\u001d\b\u0014¦\u00eb\u001c*B\u009d\r\b\u0097²\u000eT\u00c9M\u00dc½\u0010\u00c9V\u0017\u0092\u00d7\u009f,\u0096\u0019\u009e\u0010@p\u0089\u0096\u00fc\bª#Xw,f\u008am\u0010\u0086\u00f3\u00042Azy \u00de\u00ca\b6-\u00070\u001d\u0010\u0097?¹f\u00c9\u00fe\u001d\u00dc«\u00f4»&¿Y\u00f0¦\b\u0098\u00e1$\u0082h®\u007f«\b1S`J\u00d4o\n\u00ce\u0010©5$>\u0016\u000b4\u00ccb\u0093\u009c\u0017L1\u00e6\u00d1\u0010M\u0084>¤\u001f\u0003\"¨\u001d\u00e4\u00fdw½®\u00ec\u001c\u0018\u0010:\u00cc\u0098b_zfe·\u0010Y\u00ee\u0005\u0089\r\u007f\u00fc#\u00d8;r\u0010\u00ad\u0010\u0000©¸\u0011/\u00c5\u0095§Qp\u0002z\u009e\u00c4¸\u00c5\b\t\u00c7\u00cc®\u001d\u001b\u00f5\u00cb\u0010\u0095]y¨0R\u00f5\u00c4Mbx\u00d7\u00c9\u00d8Sr").length();
        int n4 = 16;
        int n5 = -1;
    Label_0154:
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
                            array2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0154;
                            }
                            n3 = (s = "\u0095\u00f1\u001f\u00ff\u00fd<\u0090\u0095\u00e0b\u00ea\u0090\u0089\u00c3\u00f4\u00f9\u0010~¢\u0016\"WR\u00de\u0096\\Z°'\u00d1\u009a \u00ff").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            array2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0154;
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
        final String[] array3 = array2;
        TPS = new Vulcan_D(array3[59], 0, Vulcan_D::lambda$static$0);
        CHUNK = new Vulcan_D(array3[1], 1, Vulcan_D::lambda$static$1);
        JOINED = new Vulcan_D(array3[95], 2, Vulcan_D::lambda$static$2);
        CAKE = new Vulcan_D(array3[71], 3, Vulcan_D::lambda$static$3);
        BAMBOO = new Vulcan_D(array3[25], 4, Vulcan_D::lambda$static$4);
        ENTITY_CRAM_FIX = new Vulcan_D(array3[85], 5, Vulcan_D::lambda$static$5);
        AROUND_SLIME = new Vulcan_D(array3[116], 6, Vulcan_D::lambda$static$6);
        SIGN = new Vulcan_D(array3[118], 7, Vulcan_D::lambda$static$7);
        PRESSURE_PLATE = new Vulcan_D(array3[137], 8, Vulcan_D::lambda$static$8);
        SWIMMING = new Vulcan_D(array3[27], 9, Vulcan_D::lambda$static$9);
        SWIMMING_JESUS = new Vulcan_D(array3[115], 10, Vulcan_D::lambda$static$10);
        COLLIDING_HORIZONTALLY = new Vulcan_D(array3[119], 11, Vulcan_D::lambda$static$11);
        DRIPSTONE = new Vulcan_D(array3[52], 12, Vulcan_D::lambda$static$12);
        HIGH_FLY_SPEED = new Vulcan_D(array3[88], 13, Vulcan_D::lambda$static$13);
        GLITCHED_BLOCKS_ABOVE = new Vulcan_D(array3[64], 14, Vulcan_D::lambda$static$14);
        PROJECTILE_DAMAGE = new Vulcan_D(array3[86], 15, Vulcan_D::lambda$static$15);
        CHEST = new Vulcan_D(array3[30], 16, Vulcan_D::lambda$static$16);
        ATTACK_DAMAGE = new Vulcan_D(array3[22], 17, Vulcan_D::lambda$static$17);
        SKULL = new Vulcan_D(array3[87], 18, Vulcan_D::lambda$static$18);
        EXPLOSION = new Vulcan_D(array3[82], 19, Vulcan_D::lambda$static$19);
        STAIRS = new Vulcan_D(array3[15], 20, Vulcan_D::lambda$static$20);
        HIGH_LEVITATION = new Vulcan_D(array3[19], 21, Vulcan_D::lambda$static$21);
        FENCE_GATE = new Vulcan_D(array3[77], 22, Vulcan_D::lambda$static$22);
        POWDER_SNOW = new Vulcan_D(array3[73], 23, Vulcan_D::lambda$static$23);
        DRAGON_DAMAGE = new Vulcan_D(array3[91], 24, Vulcan_D::lambda$static$24);
        JUMP_BOOST_RAN_OUT = new Vulcan_D(array3[109], 25, Vulcan_D::lambda$static$25);
        LAGGED_NEAR_GROUND = new Vulcan_D(array3[33], 26, Vulcan_D::lambda$static$26);
        SNOW = new Vulcan_D(array3[45], 27, Vulcan_D::lambda$static$27);
        NETHERITE_ARMOR = new Vulcan_D(array3[29], 28, Vulcan_D::lambda$static$28);
        FAST_ZERO = new Vulcan_D(array3[108], 29, Vulcan_D::lambda$static$29);
        JOINED_CHUNK_LOAD = new Vulcan_D(array3[101], 30, Vulcan_D::lambda$static$30);
        NEAR_SOLID = new Vulcan_D(array3[11], 31, Vulcan_D::lambda$static$31);
        CAMPFIRE = new Vulcan_D(array3[48], 32, Vulcan_D::lambda$static$32);
        CANCELLED_MOVE = new Vulcan_D(array3[31], 33, Vulcan_D::lambda$static$33);
        CARPET = new Vulcan_D(array3[44], 34, Vulcan_D::lambda$static$34);
        FLOWER_POT = new Vulcan_D(array3[0], 35, Vulcan_D::lambda$static$35);
        EMPTIED_BUCKET = new Vulcan_D(array3[110], 36, Vulcan_D::lambda$static$36);
        END_ROD = new Vulcan_D(array3[21], 37, Vulcan_D::lambda$static$37);
        HOPPER = new Vulcan_D(array3[68], 38, Vulcan_D::lambda$static$38);
        CHAIN = new Vulcan_D(array3[114], 39, Vulcan_D::lambda$static$39);
        DOOR = new Vulcan_D(array3[76], 40, Vulcan_D::lambda$static$40);
        PICKED_UP_ITEM = new Vulcan_D(array3[16], 41, Vulcan_D::lambda$static$41);
        ANVIL = new Vulcan_D(array3[104], 42, Vulcan_D::lambda$static$42);
        LAGGED_NEAR_GROUND_MODERN = new Vulcan_D(array3[80], 43, Vulcan_D::lambda$static$43);
        FULLY_SUBMERGED = new Vulcan_D(array3[131], 44, Vulcan_D::lambda$static$44);
        RESPAWN = new Vulcan_D(array3[126], 45, Vulcan_D::lambda$static$45);
        ICE = new Vulcan_D(array3[69], 46, Vulcan_D::lambda$static$46);
        BED = new Vulcan_D(array3[39], 47, Vulcan_D::lambda$static$47);
        SLAB = new Vulcan_D(array3[26], 48, Vulcan_D::lambda$static$48);
        HIGH_JUMP_BOOST = new Vulcan_D(array3[130], 49, Vulcan_D::lambda$static$49);
        LILY_PAD = new Vulcan_D(array3[65], 50, Vulcan_D::lambda$static$50);
        HIGH_SPEED = new Vulcan_D(array3[135], 51, Vulcan_D::lambda$static$51);
        WALL = new Vulcan_D(array3[41], 52, Vulcan_D::lambda$static$52);
        SWEET_BERRIES = new Vulcan_D(array3[141], 53, Vulcan_D::lambda$static$53);
        CONDUIT = new Vulcan_D(array3[7], 54, Vulcan_D::lambda$static$54);
        PLACED_WEB = new Vulcan_D(array3[20], 55, Vulcan_D::lambda$static$55);
        PISTON = new Vulcan_D(array3[78], 56, Vulcan_D::lambda$static$56);
        CHORUS_FRUIT = new Vulcan_D(array3[96], 57, Vulcan_D::lambda$static$57);
        ENDER_PEARL = new Vulcan_D(array3[13], 58, Vulcan_D::lambda$static$58);
        NEAR_GROUND = new Vulcan_D(array3[140], 59, Vulcan_D::lambda$static$59);
        SLEEPING = new Vulcan_D(array3[106], 60, Vulcan_D::lambda$static$60);
        SOUL_SPEED = new Vulcan_D(array3[18], 61, Vulcan_D::lambda$static$61);
        TRAPDOOR = new Vulcan_D(array3[81], 62, Vulcan_D::lambda$static$62);
        FISHING_ROD = new Vulcan_D(array3[35], 63, Vulcan_D::lambda$static$63);
        PLUGIN_LOAD = new Vulcan_D(array3[111], 64, Vulcan_D::lambda$static$64);
        RIPTIDE = new Vulcan_D(array3[83], 65, Vulcan_D::lambda$static$65);
        FIREWORK = new Vulcan_D(array3[120], 66, Vulcan_D::lambda$static$66);
        SPECTATOR = new Vulcan_D(array3[62], 67, Vulcan_D::lambda$static$67);
        CAULDRON = new Vulcan_D(array3[107], 68, Vulcan_D::lambda$static$68);
        ENTITY_COLLISION = new Vulcan_D(array3[46], 69, Vulcan_D::lambda$static$69);
        DEATH = new Vulcan_D(array3[121], 70, Vulcan_D::lambda$static$70);
        DEPTH_STRIDER = new Vulcan_D(array3[47], 71, Vulcan_D::lambda$static$71);
        LEVITATION = new Vulcan_D(array3[72], 72, Vulcan_D::lambda$static$72);
        FROZEN = new Vulcan_D(array3[79], 73, Vulcan_D::lambda$static$73);
        DIGGING = new Vulcan_D(array3[123], 74, Vulcan_D::lambda$static$74);
        BLOCK_BREAK = new Vulcan_D(array3[34], 75, Vulcan_D::lambda$static$75);
        PLACING = new Vulcan_D(array3[93], 76, Vulcan_D::lambda$static$76);
        SPEED_RAN_OUT = new Vulcan_D(array3[58], 77, Vulcan_D::lambda$static$77);
        ATTRIBUTE_MODIFIER = new Vulcan_D(array3[61], 78, Vulcan_D::lambda$static$78);
        SERVER_POSITION = new Vulcan_D(array3[134], 79, Vulcan_D::lambda$static$79);
        SERVER_POSITION_FAST = new Vulcan_D(array3[9], 80, Vulcan_D::lambda$static$80);
        SERVER_POSITION_FAST_FAST = new Vulcan_D(array3[14], 81, Vulcan_D::lambda$static$81);
        CANCELLED_PLACE = new Vulcan_D(array3[10], 82, Vulcan_D::lambda$static$82);
        BLOCK_PLACE = new Vulcan_D(array3[56], 83, Vulcan_D::lambda$static$83);
        BLOCK_PLACE_FAST = new Vulcan_D(array3[51], 84, Vulcan_D::lambda$static$84);
        SWIMMING_ON_OLD_VERSION = new Vulcan_D(array3[89], 85, Vulcan_D::lambda$static$85);
        FULLY_STUCK = new Vulcan_D(array3[84], 86, Vulcan_D::lambda$static$86);
        PLACED_CLIMBABLE = new Vulcan_D(array3[136], 87, Vulcan_D::lambda$static$87);
        PARTIALLY_STUCK = new Vulcan_D(array3[100], 88, Vulcan_D::lambda$static$88);
        NOT_MOVING = new Vulcan_D(array3[66], 89, Vulcan_D::lambda$static$89);
        PLACED_SLIME = new Vulcan_D(array3[98], 90, Vulcan_D::lambda$static$90);
        FIREBALL = new Vulcan_D(array3[105], 91, Vulcan_D::lambda$static$91);
        WORLD_CHANGE = new Vulcan_D(array3[94], 92, Vulcan_D::lambda$static$92);
        FALL_DAMAGE = new Vulcan_D(array3[97], 93, Vulcan_D::lambda$static$93);
        ILLEGAL_BLOCK = new Vulcan_D(array3[117], 94, Vulcan_D::lambda$static$94);
        HONEY = new Vulcan_D(array3[99], 95, Vulcan_D::lambda$static$95);
        SCAFFOLDING = new Vulcan_D(array3[112], 96, Vulcan_D::lambda$static$96);
        HALF_BLOCK = new Vulcan_D(array3[74], 97, Vulcan_D::lambda$static$97);
        SHULKER = new Vulcan_D(array3[138], 98, Vulcan_D::lambda$static$98);
        GLIDING = new Vulcan_D(array3[132], 99, Vulcan_D::lambda$static$99);
        GLIDING_TEST = new Vulcan_D(array3[49], 100, Vulcan_D::lambda$static$100);
        ELYTRA = new Vulcan_D(array3[54], 101, Vulcan_D::lambda$static$101);
        VELOCITY = new Vulcan_D(array3[128], 102, Vulcan_D::lambda$static$102);
        DEAD = new Vulcan_D(array3[103], 103, Vulcan_D::lambda$static$103);
        WEB = new Vulcan_D(array3[133], 104, Vulcan_D::lambda$static$104);
        SOUL_SAND = new Vulcan_D(array3[53], 105, Vulcan_D::lambda$static$105);
        CINEMATIC = new Vulcan_D(array3[5], 106, Vulcan_D::lambda$static$106);
        FAST = new Vulcan_D(array3[127], 107, Vulcan_D::lambda$static$107);
        LENIENT_SCAFFOLDING = new Vulcan_D(array3[2], 108, Vulcan_D::lambda$static$108);
        WINDOW_CLICK = new Vulcan_D(array3[32], 109, Vulcan_D::lambda$static$109);
        DROPPED_ITEM = new Vulcan_D(array3[139], 110, Vulcan_D::lambda$static$110);
        CANCELLED_BREAK = new Vulcan_D(array3[70], 111, Vulcan_D::lambda$static$111);
        MYTHIC_MOB = new Vulcan_D(array3[125], 112, Vulcan_D::lambda$static$112);
        CREATIVE = new Vulcan_D(array3[42], 113, Vulcan_D::lambda$static$113);
        AUTOCLICKER_NON_DIG = new Vulcan_D(array3[12], 114, Vulcan_D::lambda$static$114);
        AUTOCLICKER = new Vulcan_D(array3[57], 115, Vulcan_D::lambda$static$115);
        COLLIDING_VERTICALLY = new Vulcan_D(array3[6], 116, Vulcan_D::lambda$static$116);
        SLOW_FALLING = new Vulcan_D(array3[75], 117, Vulcan_D::lambda$static$117);
        BUBBLE_COLUMN = new Vulcan_D(array3[122], 118, Vulcan_D::lambda$static$118);
        FENCE = new Vulcan_D(array3[63], 119, Vulcan_D::lambda$static$119);
        JUMP_BOOST = new Vulcan_D(array3[3], 120, Vulcan_D::lambda$static$120);
        FLIGHT = new Vulcan_D(array3[28], 121, Vulcan_D::lambda$static$121);
        COMBO_MODE = new Vulcan_D(array3[92], 122, Vulcan_D::lambda$static$122);
        DOLPHINS_GRACE = new Vulcan_D(array3[60], 123, Vulcan_D::lambda$static$123);
        TELEPORT = new Vulcan_D(array3[55], 124, Vulcan_D::lambda$static$124);
        SERVER_VERSION = new Vulcan_D(array3[23], 125, Vulcan_D::lambda$static$125);
        KELP = new Vulcan_D(array3[40], 126, Vulcan_D::lambda$static$126);
        CLIENT_VERSION = new Vulcan_D(array3[36], 127, Vulcan_D::lambda$static$127);
        SLIME = new Vulcan_D(array3[129], 128, Vulcan_D::lambda$static$128);
        BOAT = new Vulcan_D(array3[113], 129, Vulcan_D::lambda$static$129);
        BUKKIT_VELOCITY = new Vulcan_D(array3[24], 130, Vulcan_D::lambda$static$130);
        SEA_PICKLE = new Vulcan_D(array3[17], 131, Vulcan_D::lambda$static$131);
        SEAGRASS = new Vulcan_D(array3[67], 132, Vulcan_D::lambda$static$132);
        TURTLE_EGG = new Vulcan_D(array3[37], 133, Vulcan_D::lambda$static$133);
        SHULKER_BOX = new Vulcan_D(array3[50], 134, Vulcan_D::lambda$static$134);
        WATERLOGGED = new Vulcan_D(array3[4], 135, Vulcan_D::lambda$static$135);
        CLIMBABLE = new Vulcan_D(array3[124], 136, Vulcan_D::lambda$static$136);
        LIQUID = new Vulcan_D(array3[38], 137, Vulcan_D::lambda$static$137);
        GLASS_PANE = new Vulcan_D(array3[90], 138, Vulcan_D::lambda$static$138);
        FARMLAND = new Vulcan_D(array3[8], 139, Vulcan_D::lambda$static$139);
        VEHICLE = new Vulcan_D(array3[43], 140, Vulcan_D::lambda$static$140);
        VOID = new Vulcan_D(array3[102], 141, Vulcan_D::lambda$static$141);
        Vulcan_A = Vulcan_q();
    }
    
    public static void Vulcan_D(final int[] vulcan_B) {
        Vulcan_D.Vulcan_B = vulcan_B;
    }
    
    public static int[] Vulcan_a() {
        return Vulcan_D.Vulcan_B;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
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
