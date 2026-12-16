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
import org.bukkit.event.player.PlayerTeleportEvent$TeleportCause;
import org.bukkit.plugin.Plugin;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import io.github.repooper.packetevents.packetwrappers.play.out.helditemslot.WrappedPacketOutHeldItemSlot;
import java.util.concurrent.ThreadLocalRandom;
import java.util.LinkedList;
import org.bukkit.potion.PotionEffectType;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.player.ClientVersion;

public final class Vulcan_eS
{
    private static String[] Vulcan_L;
    private static final long a;
    private static final String[] b;
    
    public static ClientVersion Vulcan_z(final Object[] array) {
        return PacketEvents.Vulcan_g().Vulcan_R().Vulcan_w((Player)array[1], Vulcan_eS.a ^ (long)array[0] ^ 0x21874AFFB72EL);
    }
    
    public static String Vulcan_v(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/entity/Player;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          95828939287757
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: astore          6
        //    39: aload_1        
        //    40: aload           6
        //    42: ifnull          88
        //    45: lload           4
        //    47: dup2_x1        
        //    48: pop2           
        //    49: iconst_2       
        //    50: anewarray       Ljava/lang/Object;
        //    53: dup_x1         
        //    54: swap           
        //    55: iconst_1       
        //    56: swap           
        //    57: aastore        
        //    58: dup_x2         
        //    59: dup_x2         
        //    60: pop            
        //    61: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    64: iconst_0       
        //    65: swap           
        //    66: aastore        
        //    67: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    70: ifnull          152
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    79: athrow         
        //    80: aload_1        
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    87: athrow         
        //    88: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    91: iconst_5       
        //    92: aaload         
        //    93: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            149
        //   104: aload           6
        //   106: ifnull          149
        //   109: ifne            152
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   118: athrow         
        //   119: aload_1        
        //   120: aload           6
        //   122: ifnull          164
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   131: athrow         
        //   132: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //   135: iconst_0       
        //   136: aaload         
        //   137: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //   142: goto            149
        //   145: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   148: athrow         
        //   149: ifeq            163
        //   152: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //   155: bipush          7
        //   157: aaload         
        //   158: areturn        
        //   159: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   162: athrow         
        //   163: aload_1        
        //   164: lload           4
        //   166: dup2_x1        
        //   167: pop2           
        //   168: iconst_2       
        //   169: anewarray       Ljava/lang/Object;
        //   172: dup_x1         
        //   173: swap           
        //   174: iconst_1       
        //   175: swap           
        //   176: aastore        
        //   177: dup_x2         
        //   178: dup_x2         
        //   179: pop            
        //   180: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   183: iconst_0       
        //   184: swap           
        //   185: aastore        
        //   186: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   189: invokevirtual   io/github/repooper/packetevents/utils/player/ClientVersion.toString:()Ljava/lang/String;
        //   192: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //   195: iconst_4       
        //   196: aaload         
        //   197: ldc             ""
        //   199: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   202: ldc             "_"
        //   204: ldc             "."
        //   206: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   209: areturn        
        //    StackMapTable: 00 0E FF 00 4C 00 05 07 00 3C 07 00 14 04 04 07 00 3D 00 01 07 00 2C 03 43 07 00 2C 43 07 00 14 5A 07 00 2C 03 48 07 00 2C 43 07 00 14 4C 07 00 2C 43 01 02 46 07 00 2C 03 40 07 00 14
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     73     76     80     Ljava/lang/UnsupportedOperationException;
        //  45     81     84     88     Ljava/lang/UnsupportedOperationException;
        //  88     112    115    119    Ljava/lang/UnsupportedOperationException;
        //  109    125    128    132    Ljava/lang/UnsupportedOperationException;
        //  119    142    145    149    Ljava/lang/UnsupportedOperationException;
        //  149    159    159    163    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0119:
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
    
    public static boolean Vulcan_E(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final long l = n ^ 0x5BFD9D9BD380L;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        boolean vulcan_d = false;
        Label_0189: {
            Label_0167: {
                ClientVersion clientVersion2 = null;
                ClientVersion clientVersion4 = null;
                Label_0133: {
                    ClientVersion vulcan_z = null;
                    ClientVersion clientVersion3 = null;
                    Label_0109: {
                        Label_0078: {
                            ClientVersion clientVersion;
                            try {
                                clientVersion = (vulcan_z = (clientVersion2 = Vulcan_z(new Object[] { l, player })));
                                if (vulcan_j == null) {
                                    break Label_0109;
                                }
                                if (clientVersion != null) {
                                    break Label_0078;
                                }
                                break Label_0189;
                            }
                            catch (final UnsupportedOperationException ex) {
                                throw a(ex);
                            }
                            try {
                                if (clientVersion == null) {
                                    break Label_0189;
                                }
                                clientVersion2 = (vulcan_z = Vulcan_z(new Object[] { l, player }));
                            }
                            catch (final UnsupportedOperationException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            clientVersion3 = (clientVersion4 = ClientVersion.UNRESOLVED);
                            if (n < 0L || vulcan_j == null) {
                                break Label_0167;
                            }
                            if (vulcan_z != clientVersion3) {
                                break Label_0133;
                            }
                            break Label_0189;
                        }
                        catch (final UnsupportedOperationException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (vulcan_z == clientVersion3) {
                            break Label_0189;
                        }
                        clientVersion2 = Vulcan_z(new Object[] { l, player });
                        clientVersion4 = ClientVersion.v_1_9;
                    }
                    catch (final UnsupportedOperationException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    vulcan_d = clientVersion2.Vulcan_d(clientVersion4);
                    if (vulcan_j == null) {
                        return vulcan_d;
                    }
                    if (!vulcan_d) {
                        break Label_0189;
                    }
                }
                catch (final UnsupportedOperationException ex5) {
                    throw a(ex5);
                }
            }
            return vulcan_d;
        }
        return vulcan_d;
    }
    
    public static boolean Vulcan_P(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final long l = n ^ 0x1CB6ECB8993FL;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        boolean vulcan_d = false;
        Label_0189: {
            Label_0167: {
                ClientVersion clientVersion2 = null;
                ClientVersion clientVersion4 = null;
                Label_0133: {
                    ClientVersion vulcan_z = null;
                    ClientVersion clientVersion3 = null;
                    Label_0109: {
                        Label_0078: {
                            ClientVersion clientVersion;
                            try {
                                clientVersion = (vulcan_z = (clientVersion2 = Vulcan_z(new Object[] { l, player })));
                                if (vulcan_j == null) {
                                    break Label_0109;
                                }
                                if (clientVersion != null) {
                                    break Label_0078;
                                }
                                break Label_0189;
                            }
                            catch (final UnsupportedOperationException ex) {
                                throw a(ex);
                            }
                            try {
                                if (clientVersion == null) {
                                    break Label_0189;
                                }
                                clientVersion2 = (vulcan_z = Vulcan_z(new Object[] { l, player }));
                            }
                            catch (final UnsupportedOperationException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            clientVersion3 = (clientVersion4 = ClientVersion.UNRESOLVED);
                            if (n <= 0L || vulcan_j == null) {
                                break Label_0167;
                            }
                            if (vulcan_z != clientVersion3) {
                                break Label_0133;
                            }
                            break Label_0189;
                        }
                        catch (final UnsupportedOperationException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (vulcan_z == clientVersion3) {
                            break Label_0189;
                        }
                        clientVersion2 = Vulcan_z(new Object[] { l, player });
                        clientVersion4 = ClientVersion.v_1_13;
                    }
                    catch (final UnsupportedOperationException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    vulcan_d = clientVersion2.Vulcan_d(clientVersion4);
                    if (vulcan_j == null) {
                        return vulcan_d;
                    }
                    if (!vulcan_d) {
                        break Label_0189;
                    }
                }
                catch (final UnsupportedOperationException ex5) {
                    throw a(ex5);
                }
            }
            return vulcan_d;
        }
        return vulcan_d;
    }
    
    public static int Vulcan_L(final Object[] array) {
        return PacketEvents.Vulcan_g().Vulcan_R().Vulcan_D(new Object[] { ((long)(int)array[0] << 32 | (long)(int)array[1] << 56 >>> 32 | (long)(int)array[2] << 40 >>> 40) ^ Vulcan_eS.a ^ 0x94A60B2F5EAL, array[3] });
    }
    
    public static void Vulcan_Z(final Object[] array) {
        final Player obj = (Player)array[0];
        final String s = (String)array[1];
        try {
            final Class<? extends Player> class1 = obj.getClass();
            final String s2 = Vulcan_eS.b[8];
            final Class[] parameterTypes = { String.class };
            class1.getMethod(Vulcan_u.b(s2, class1, parameterTypes), (Class<?>[])parameterTypes).invoke(obj, s);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static void Vulcan_o(final Object[] array) {
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { Vulcan_eS.a ^ (long)array[0] ^ 0x43D291B1FDAL, array[1], array[2] });
    }
    
    public static boolean Vulcan_j(final Object[] array) {
        return ((Vulcan_eR)array[0]).Vulcan_j(new Object[0]).Vulcan_d(ClientVersion.v_1_17);
    }
    
    public static boolean Vulcan_l(final Object[] array) {
        return ((Vulcan_eR)array[0]).Vulcan_j(new Object[0]).Vulcan_Z(ClientVersion.v_1_9);
    }
    
    public static boolean Vulcan_p(final Object[] array) {
        return ((Vulcan_eR)array[0]).Vulcan_j(new Object[0]).Vulcan_d(ClientVersion.v_1_13);
    }
    
    public static void Vulcan_H(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/entity/Player;
        //    17: astore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_2       
        //    28: pop            
        //    29: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    32: lload_3        
        //    33: lxor           
        //    34: lstore_3       
        //    35: lload_3        
        //    36: dup2           
        //    37: ldc2_w          136448799956771
        //    40: lxor           
        //    41: lstore          5
        //    43: pop2           
        //    44: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    47: astore          7
        //    49: aload_1        
        //    50: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    53: bipush          10
        //    55: aaload         
        //    56: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //    61: aload           7
        //    63: ifnull          112
        //    66: ifne            115
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    75: athrow         
        //    76: lload_3        
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            157
        //    82: aload_1        
        //    83: aload           7
        //    85: ifnull          117
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    94: athrow         
        //    95: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    98: iconst_3       
        //    99: aaload         
        //   100: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   111: athrow         
        //   112: ifeq            116
        //   115: return         
        //   116: aload_1        
        //   117: new             Lio/github/repooper/packetevents/packetwrappers/play/out/transaction/WrappedPacketOutTransaction;
        //   120: dup            
        //   121: iconst_0       
        //   122: iload_2        
        //   123: iconst_0       
        //   124: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/transaction/WrappedPacketOutTransaction.<init>:(ISZ)V
        //   127: lload           5
        //   129: dup2_x2        
        //   130: pop2           
        //   131: iconst_3       
        //   132: anewarray       Ljava/lang/Object;
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_2       
        //   138: swap           
        //   139: aastore        
        //   140: dup_x1         
        //   141: swap           
        //   142: iconst_1       
        //   143: swap           
        //   144: aastore        
        //   145: dup_x2         
        //   146: dup_x2         
        //   147: pop            
        //   148: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   151: iconst_0       
        //   152: swap           
        //   153: aastore        
        //   154: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_o:([Ljava/lang/Object;)V
        //   157: return         
        //    StackMapTable: 00 0A FF 00 48 00 06 07 00 3C 07 00 14 01 04 04 07 00 3D 00 01 07 00 2C 03 4E 07 00 2C 43 07 00 14 4C 07 00 2C 43 01 02 00 40 07 00 14 27
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  49     69     72     76     Ljava/lang/UnsupportedOperationException;
        //  66     88     91     95     Ljava/lang/UnsupportedOperationException;
        //  76     105    108    112    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0076:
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
    
    public static void Vulcan_a(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/entity/Player;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore_1       
        //    28: pop            
        //    29: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    32: lload_3        
        //    33: lxor           
        //    34: lstore_3       
        //    35: lload_3        
        //    36: dup2           
        //    37: ldc2_w          24757476298902
        //    40: lxor           
        //    41: lstore          5
        //    43: pop2           
        //    44: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    47: astore          7
        //    49: aload_2        
        //    50: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    53: iconst_5       
        //    54: aaload         
        //    55: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //    60: aload           7
        //    62: ifnull          111
        //    65: ifne            114
        //    68: goto            75
        //    71: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    74: athrow         
        //    75: lload_3        
        //    76: lconst_0       
        //    77: lcmp           
        //    78: ifle            154
        //    81: aload_2        
        //    82: aload           7
        //    84: ifnull          116
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    93: athrow         
        //    94: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    97: iconst_0       
        //    98: aaload         
        //    99: invokeinterface org/bukkit/entity/Player.hasMetadata:(Ljava/lang/String;)Z
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   110: athrow         
        //   111: ifeq            115
        //   114: return         
        //   115: aload_2        
        //   116: new             Lio/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing;
        //   119: dup            
        //   120: iload_1        
        //   121: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.<init>:(I)V
        //   124: lload           5
        //   126: dup2_x2        
        //   127: pop2           
        //   128: iconst_3       
        //   129: anewarray       Ljava/lang/Object;
        //   132: dup_x1         
        //   133: swap           
        //   134: iconst_2       
        //   135: swap           
        //   136: aastore        
        //   137: dup_x1         
        //   138: swap           
        //   139: iconst_1       
        //   140: swap           
        //   141: aastore        
        //   142: dup_x2         
        //   143: dup_x2         
        //   144: pop            
        //   145: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_o:([Ljava/lang/Object;)V
        //   154: return         
        //    StackMapTable: 00 0A FF 00 47 00 06 07 00 3C 01 07 00 14 04 04 07 00 3D 00 01 07 00 2C 03 4E 07 00 2C 43 07 00 14 4C 07 00 2C 43 01 02 00 40 07 00 14 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  49     68     71     75     Ljava/lang/UnsupportedOperationException;
        //  65     87     90     94     Ljava/lang/UnsupportedOperationException;
        //  75     104    107    111    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0075:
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
    
    public static boolean Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0065: {
            boolean vulcan_W = false;
            boolean swimming = false;
            Label_0052: {
                boolean b;
                try {
                    b = (swimming = (vulcan_W = Vulcan_sT.Vulcan_W(new Object[0])));
                    if (vulcan_j == null) {
                        break Label_0065;
                    }
                    if (b) {
                        break Label_0052;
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
                    vulcan_W = (swimming = player.isSwimming());
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return vulcan_W;
                }
                if (!swimming) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        vulcan_W = false;
        return vulcan_W;
    }
    
    public static boolean Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0198: {
            boolean b3 = false;
            boolean solid = false;
            String[] array4 = null;
            Label_0163: {
                boolean b2 = false;
                Label_0142: {
                    String[] array2 = null;
                    Label_0114: {
                        boolean b = false;
                        Label_0082: {
                            List list2 = null;
                            Label_0060: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0082;
                                    }
                                    if (list != null) {
                                        break Label_0060;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (solid = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n <= 0L) {
                                    break Label_0142;
                                }
                                if (array2 == null) {
                                    break Label_0142;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0114;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    solid = (b2 = (b3 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(16).isSolid()));
                    try {
                        array4 = vulcan_j;
                        if (n < 0L) {
                            break Label_0198;
                        }
                        if (array2 == null) {
                            break Label_0198;
                        }
                        if (b2) {
                            break Label_0163;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (solid = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(19).isSolid());
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!solid) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static boolean Vulcan_B(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0198: {
            boolean b3 = false;
            boolean solid = false;
            String[] array4 = null;
            Label_0163: {
                boolean b2 = false;
                Label_0142: {
                    String[] array2 = null;
                    Label_0114: {
                        boolean b = false;
                        Label_0082: {
                            List list2 = null;
                            Label_0060: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0082;
                                    }
                                    if (list != null) {
                                        break Label_0060;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (solid = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n <= 0L) {
                                    break Label_0142;
                                }
                                if (array2 == null) {
                                    break Label_0142;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0114;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    solid = (b2 = (b3 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(16).isSolid()));
                    try {
                        array4 = vulcan_j;
                        if (n <= 0L) {
                            break Label_0198;
                        }
                        if (array2 == null) {
                            break Label_0198;
                        }
                        if (b2) {
                            break Label_0163;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (solid = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(19).isSolid());
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!solid) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static boolean Vulcan_G(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_1        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_2        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: iflt            144
        //    95: ifnull          142
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_1        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   142: aload           4
        //   144: ifnull          208
        //   147: ifne            207
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   156: athrow         
        //   157: aload_1        
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   172: bipush          19
        //   174: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   179: checkcast       Lorg/bukkit/Material;
        //   182: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   185: aload           4
        //   187: ifnull          208
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   196: athrow         
        //   197: ifeq            211
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   206: athrow         
        //   207: iconst_1       
        //   208: goto            212
        //   211: iconst_0       
        //   212: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 5B 01 FF 00 01 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 63 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  142    150    153    157    Ljava/lang/UnsupportedOperationException;
        //  147    190    193    197    Ljava/lang/UnsupportedOperationException;
        //  157    200    203    207    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0157:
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
    
    public static boolean Vulcan__(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_3        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_1        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: ifle            144
        //    95: ifnull          142
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_3        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   142: aload           4
        //   144: ifnull          208
        //   147: ifne            207
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   156: athrow         
        //   157: aload_3        
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   172: bipush          19
        //   174: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   179: checkcast       Lorg/bukkit/Material;
        //   182: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   185: aload           4
        //   187: ifnull          208
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   196: athrow         
        //   197: ifeq            211
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   206: athrow         
        //   207: iconst_1       
        //   208: goto            212
        //   211: iconst_0       
        //   212: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 5B 01 FF 00 01 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 63 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  142    150    153    157    Ljava/lang/UnsupportedOperationException;
        //  147    190    193    197    Ljava/lang/UnsupportedOperationException;
        //  157    200    203    207    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0157:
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
    
    public static boolean Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0068: {
            boolean vulcan_W = false;
            boolean hasPotionEffect = false;
            Label_0052: {
                boolean b;
                try {
                    b = (hasPotionEffect = (vulcan_W = Vulcan_sT.Vulcan_W(new Object[0])));
                    if (vulcan_j == null) {
                        break Label_0068;
                    }
                    if (b) {
                        break Label_0052;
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
                    vulcan_W = (hasPotionEffect = player.hasPotionEffect(PotionEffectType.DOLPHINS_GRACE));
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return vulcan_W;
                }
                if (!hasPotionEffect) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        vulcan_W = false;
        return vulcan_W;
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
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_1        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_2        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: ifle            153
        //    95: ifnull          151
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_1        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: iconst_1       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //   151: aload           4
        //   153: ifnull          226
        //   156: ifne            225
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   165: athrow         
        //   166: aload_1        
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   174: iconst_0       
        //   175: anewarray       Ljava/lang/Object;
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   181: bipush          19
        //   183: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   188: checkcast       Lorg/bukkit/Material;
        //   191: iconst_1       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_0       
        //   198: swap           
        //   199: aastore        
        //   200: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //   203: aload           4
        //   205: ifnull          226
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   214: athrow         
        //   215: ifeq            229
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   224: athrow         
        //   225: iconst_1       
        //   226: goto            230
        //   229: iconst_0       
        //   230: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 64 01 FF 00 01 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 6C 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  151    159    162    166    Ljava/lang/UnsupportedOperationException;
        //  156    208    211    215    Ljava/lang/UnsupportedOperationException;
        //  166    218    221    225    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0166:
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
    
    public static double Vulcan_V(final Object[] array) {
        return Math.abs(180.0f - Math.abs(((Player)array[0]).getLocation().getYaw() - ((Player)array[1]).getLocation().getYaw()));
    }
    
    public static boolean Vulcan_w(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_3        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_1        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: ifle            153
        //    95: ifnull          151
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_3        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: iconst_1       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_0       
        //   146: swap           
        //   147: aastore        
        //   148: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //   151: aload           4
        //   153: ifnull          226
        //   156: ifne            225
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   165: athrow         
        //   166: aload_3        
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   174: iconst_0       
        //   175: anewarray       Ljava/lang/Object;
        //   178: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   181: bipush          19
        //   183: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   188: checkcast       Lorg/bukkit/Material;
        //   191: iconst_1       
        //   192: anewarray       Ljava/lang/Object;
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_0       
        //   198: swap           
        //   199: aastore        
        //   200: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_e:([Ljava/lang/Object;)Z
        //   203: aload           4
        //   205: ifnull          226
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   214: athrow         
        //   215: ifeq            229
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   224: athrow         
        //   225: iconst_1       
        //   226: goto            230
        //   229: iconst_0       
        //   230: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 64 01 FF 00 01 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 6C 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  151    159    162    166    Ljava/lang/UnsupportedOperationException;
        //  156    208    211    215    Ljava/lang/UnsupportedOperationException;
        //  166    218    221    225    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0166:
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
    
    public static List Vulcan_j(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final String[] array2 = vulcan_j;
        final List vulcan_y = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_y;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_y.get(0));
        list.add(vulcan_y.get(1));
        list.add(vulcan_y.get(2));
        list.add(vulcan_y.get(12));
        list.add(vulcan_y.get(13));
        list.add(vulcan_y.get(14));
        list.add(vulcan_y.get(24));
        list.add(vulcan_y.get(25));
        list.add(vulcan_y.get(26));
        return list;
    }
    
    public static List Vulcan_K(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final List vulcan_y = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
        final String[] array2 = vulcan_j;
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_y;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_y.get(6));
        list.add(vulcan_y.get(7));
        list.add(vulcan_y.get(8));
        list.add(vulcan_y.get(18));
        list.add(vulcan_y.get(19));
        list.add(vulcan_y.get(20));
        list.add(vulcan_y.get(30));
        list.add(vulcan_y.get(31));
        list.add(vulcan_y.get(32));
        return list;
    }
    
    public static List Vulcan_k(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final String[] array2 = vulcan_j;
        final List vulcan_w = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_w;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_w.get(6));
        list.add(vulcan_w.get(7));
        list.add(vulcan_w.get(8));
        list.add(vulcan_w.get(18));
        list.add(vulcan_w.get(19));
        list.add(vulcan_w.get(20));
        list.add(vulcan_w.get(30));
        list.add(vulcan_w.get(31));
        list.add(vulcan_w.get(32));
        return list;
    }
    
    public static List Vulcan_F(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final List vulcan_w = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
        final String[] array2 = vulcan_j;
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_w;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_w.get(0));
        list.add(vulcan_w.get(1));
        list.add(vulcan_w.get(2));
        list.add(vulcan_w.get(12));
        list.add(vulcan_w.get(13));
        list.add(vulcan_w.get(14));
        list.add(vulcan_w.get(24));
        list.add(vulcan_w.get(25));
        list.add(vulcan_w.get(26));
        return list;
    }
    
    public static List Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final List vulcan_y = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
        final String[] array2 = vulcan_j;
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_y;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_y.get(3));
        list.add(vulcan_y.get(4));
        list.add(vulcan_y.get(5));
        list.add(vulcan_y.get(6));
        list.add(vulcan_y.get(7));
        list.add(vulcan_y.get(8));
        list.add(vulcan_y.get(15));
        list.add(vulcan_y.get(16));
        list.add(vulcan_y.get(17));
        list.add(vulcan_y.get(18));
        list.add(vulcan_y.get(19));
        list.add(vulcan_y.get(20));
        list.add(vulcan_y.get(27));
        list.add(vulcan_y.get(28));
        list.add(vulcan_y.get(29));
        list.add(vulcan_y.get(30));
        list.add(vulcan_y.get(31));
        list.add(vulcan_y.get(32));
        return list;
    }
    
    public static List Vulcan_q(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final LinkedList list = new LinkedList();
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final List vulcan_w = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
        final String[] array2 = vulcan_j;
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_w;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_w.get(3));
        list.add(vulcan_w.get(4));
        list.add(vulcan_w.get(5));
        list.add(vulcan_w.get(6));
        list.add(vulcan_w.get(7));
        list.add(vulcan_w.get(8));
        list.add(vulcan_w.get(15));
        list.add(vulcan_w.get(16));
        list.add(vulcan_w.get(17));
        list.add(vulcan_w.get(18));
        list.add(vulcan_w.get(19));
        list.add(vulcan_w.get(20));
        list.add(vulcan_w.get(27));
        list.add(vulcan_w.get(28));
        list.add(vulcan_w.get(29));
        list.add(vulcan_w.get(30));
        list.add(vulcan_w.get(31));
        list.add(vulcan_w.get(32));
        return list;
    }
    
    public static List Vulcan_D(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final LinkedList list = new LinkedList();
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final List vulcan_w = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
        final String[] array2 = vulcan_j;
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_w;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_w.get(9));
        list.add(vulcan_w.get(10));
        list.add(vulcan_w.get(11));
        list.add(vulcan_w.get(21));
        list.add(vulcan_w.get(22));
        list.add(vulcan_w.get(23));
        list.add(vulcan_w.get(33));
        list.add(vulcan_w.get(34));
        list.add(vulcan_w.get(35));
        return list;
    }
    
    public static List Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final LinkedList list = new LinkedList();
        final String[] array2 = vulcan_j;
        final List vulcan_y = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
        Label_0102: {
            boolean empty = false;
            Label_0075: {
                List list2;
                try {
                    list2 = vulcan_y;
                    if (array2 == null) {
                        break Label_0075;
                    }
                    if (list2 == null) {
                        return list;
                    }
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    empty = list2.isEmpty();
                    if (array2 == null) {
                        return list;
                    }
                    if (empty) {
                        return list;
                    }
                    break Label_0102;
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (empty) {
                    return list;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        list.add(vulcan_y.get(9));
        list.add(vulcan_y.get(10));
        list.add(vulcan_y.get(11));
        list.add(vulcan_y.get(21));
        list.add(vulcan_y.get(22));
        list.add(vulcan_y.get(23));
        list.add(vulcan_y.get(33));
        list.add(vulcan_y.get(34));
        list.add(vulcan_y.get(35));
        return list;
    }
    
    public static boolean Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0065: {
            boolean vulcan_W = false;
            boolean riptiding = false;
            Label_0052: {
                boolean b;
                try {
                    b = (riptiding = (vulcan_W = Vulcan_sT.Vulcan_W(new Object[0])));
                    if (vulcan_j == null) {
                        break Label_0065;
                    }
                    if (b) {
                        break Label_0052;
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
                    vulcan_W = (riptiding = player.isRiptiding());
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return vulcan_W;
                }
                if (!riptiding) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        vulcan_W = false;
        return vulcan_W;
    }
    
    public static boolean Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0065: {
            boolean vulcan_i = false;
            boolean gliding = false;
            Label_0052: {
                boolean b;
                try {
                    b = (gliding = (vulcan_i = Vulcan_sT.Vulcan_i(new Object[0])));
                    if (vulcan_j == null) {
                        break Label_0065;
                    }
                    if (b) {
                        break Label_0052;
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
                    vulcan_i = (gliding = player.isGliding());
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return vulcan_i;
                }
                if (!gliding) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
        return true;
        vulcan_i = false;
        return vulcan_i;
    }
    
    public static int Vulcan_W(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/entity/Player;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Lorg/bukkit/potion/PotionEffectType;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    36: aload_3        
        //    37: invokevirtual   org/bukkit/potion/PotionEffectType.getId:()I
        //    40: istore          6
        //    42: astore          5
        //    44: aload           4
        //    46: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //    51: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    56: astore          7
        //    58: aload           7
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            137
        //    68: aload           7
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: checkcast       Lorg/bukkit/potion/PotionEffect;
        //    78: astore          8
        //    80: iload           6
        //    82: aload           5
        //    84: ifnull          138
        //    87: aload           8
        //    89: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //    92: invokevirtual   org/bukkit/potion/PotionEffectType.getId:()I
        //    95: aload           5
        //    97: ifnull          130
        //   100: goto            107
        //   103: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   106: athrow         
        //   107: if_icmpne       132
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: aload           8
        //   119: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   122: iconst_1       
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   129: athrow         
        //   130: iadd           
        //   131: ireturn        
        //   132: aload           5
        //   134: ifnonnull       58
        //   137: iconst_0       
        //   138: ireturn        
        //    StackMapTable: 00 0A FF 00 3A 00 07 07 00 3C 04 07 00 E4 07 00 14 07 00 3D 01 07 01 28 00 00 FF 00 2C 00 08 07 00 3C 04 07 00 E4 07 00 14 07 00 3D 01 07 01 28 07 01 31 00 01 07 00 2C FF 00 03 00 08 07 00 3C 04 07 00 E4 07 00 14 07 00 3D 01 07 01 28 07 01 31 00 02 01 01 45 07 00 2C 03 48 07 00 2C FF 00 03 00 08 07 00 3C 04 07 00 E4 07 00 14 07 00 3D 01 07 01 28 07 01 31 00 02 01 01 01 FA 00 04 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  80     100    103    107    Ljava/lang/UnsupportedOperationException;
        //  87     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  107    123    126    130    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0107:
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
    
    public static double Vulcan_h(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.36 + (vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f + (vulcan_eR.Vulcan_p(new Object[0]).Vulcan_s(new Object[0]) - 0.2f) * 3.5f);
        final String[] array2 = vulcan_j;
        double n3 = 0.0;
        Label_0129: {
            try {
                n3 = n2;
                if (array2 == null) {
                    return n3;
                }
                if (n3 >= 0.36) {
                    break Label_0129;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            n2 = 0.36 + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f;
        }
        return n3;
    }
    
    public static double Vulcan_O(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.4 + (vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f + (vulcan_eR.Vulcan_p(new Object[0]).Vulcan_s(new Object[0]) - 0.2f) * 3.5f);
        final String[] array2 = vulcan_j;
        double n3 = 0.0;
        Label_0129: {
            try {
                n3 = n2;
                if (array2 == null) {
                    return n3;
                }
                if (n3 >= 0.36) {
                    break Label_0129;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            n2 = 0.36 + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f;
        }
        return n3;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          97558425069637
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: astore          6
        //    39: aload_1        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    47: iconst_0       
        //    48: anewarray       Ljava/lang/Object;
        //    51: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    54: aload           6
        //    56: ifnull          91
        //    59: ifnull          117
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    68: athrow         
        //    69: aload_1        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    90: athrow         
        //    91: invokeinterface java/util/List.isEmpty:()Z
        //    96: aload           6
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: iflt            175
        //   104: ifnull          173
        //   107: ifeq            123
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: ireturn        
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   122: athrow         
        //   123: aload_1        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   138: bipush          13
        //   140: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   145: lload           4
        //   147: dup2_x1        
        //   148: pop2           
        //   149: checkcast       Lorg/bukkit/Material;
        //   152: iconst_2       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: iconst_1       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   173: aload           6
        //   175: ifnull          313
        //   178: ifne            312
        //   181: goto            188
        //   184: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   187: athrow         
        //   188: aload_1        
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   196: iconst_0       
        //   197: anewarray       Ljava/lang/Object;
        //   200: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   203: lload           4
        //   205: dup2_x1        
        //   206: pop2           
        //   207: iconst_2       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x1         
        //   212: swap           
        //   213: iconst_1       
        //   214: swap           
        //   215: aastore        
        //   216: dup_x2         
        //   217: dup_x2         
        //   218: pop            
        //   219: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   222: iconst_0       
        //   223: swap           
        //   224: aastore        
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   228: aload           6
        //   230: ifnull          313
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   239: athrow         
        //   240: ifne            312
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   249: athrow         
        //   250: aload_1        
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_i:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   265: lload           4
        //   267: dup2_x1        
        //   268: pop2           
        //   269: iconst_2       
        //   270: anewarray       Ljava/lang/Object;
        //   273: dup_x1         
        //   274: swap           
        //   275: iconst_1       
        //   276: swap           
        //   277: aastore        
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_0       
        //   285: swap           
        //   286: aastore        
        //   287: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   290: aload           6
        //   292: ifnull          313
        //   295: goto            302
        //   298: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   301: athrow         
        //   302: ifeq            316
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   311: athrow         
        //   312: iconst_1       
        //   313: goto            317
        //   316: iconst_0       
        //   317: ireturn        
        //    StackMapTable: 00 17 FF 00 41 00 05 07 00 3C 07 00 A0 04 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 71 01 FF 00 01 00 05 07 00 3C 07 00 A0 04 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 6F 07 00 2C 43 01 45 07 00 2C 03 6F 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     62     65     69     Ljava/lang/UnsupportedOperationException;
        //  59     84     87     91     Ljava/lang/UnsupportedOperationException;
        //  91     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  107    119    119    123    Ljava/lang/UnsupportedOperationException;
        //  173    181    184    188    Ljava/lang/UnsupportedOperationException;
        //  178    233    236    240    Ljava/lang/UnsupportedOperationException;
        //  188    243    246    250    Ljava/lang/UnsupportedOperationException;
        //  240    295    298    302    Ljava/lang/UnsupportedOperationException;
        //  250    305    308    312    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0188:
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
    
    public static boolean Vulcan_u(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          41301395519669
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: astore          6
        //    39: aload_3        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    47: iconst_0       
        //    48: anewarray       Ljava/lang/Object;
        //    51: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    54: aload           6
        //    56: ifnull          91
        //    59: ifnull          117
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    68: athrow         
        //    69: aload_3        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    90: athrow         
        //    91: invokeinterface java/util/List.isEmpty:()Z
        //    96: aload           6
        //    98: lload_1        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            175
        //   104: ifnull          173
        //   107: ifeq            123
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: ireturn        
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   122: athrow         
        //   123: aload_3        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   138: bipush          13
        //   140: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   145: lload           4
        //   147: dup2_x1        
        //   148: pop2           
        //   149: checkcast       Lorg/bukkit/Material;
        //   152: iconst_2       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x1         
        //   157: swap           
        //   158: iconst_1       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   173: aload           6
        //   175: ifnull          313
        //   178: ifne            312
        //   181: goto            188
        //   184: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   187: athrow         
        //   188: aload_3        
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   196: iconst_0       
        //   197: anewarray       Ljava/lang/Object;
        //   200: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   203: lload           4
        //   205: dup2_x1        
        //   206: pop2           
        //   207: iconst_2       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x1         
        //   212: swap           
        //   213: iconst_1       
        //   214: swap           
        //   215: aastore        
        //   216: dup_x2         
        //   217: dup_x2         
        //   218: pop            
        //   219: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   222: iconst_0       
        //   223: swap           
        //   224: aastore        
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   228: aload           6
        //   230: ifnull          313
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   239: athrow         
        //   240: ifne            312
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   249: athrow         
        //   250: aload_3        
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_n:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   265: lload           4
        //   267: dup2_x1        
        //   268: pop2           
        //   269: iconst_2       
        //   270: anewarray       Ljava/lang/Object;
        //   273: dup_x1         
        //   274: swap           
        //   275: iconst_1       
        //   276: swap           
        //   277: aastore        
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_0       
        //   285: swap           
        //   286: aastore        
        //   287: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jV:([Ljava/lang/Object;)Z
        //   290: aload           6
        //   292: ifnull          313
        //   295: goto            302
        //   298: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   301: athrow         
        //   302: ifeq            316
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   311: athrow         
        //   312: iconst_1       
        //   313: goto            317
        //   316: iconst_0       
        //   317: ireturn        
        //    StackMapTable: 00 17 FF 00 41 00 05 07 00 3C 04 07 00 A0 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 71 01 FF 00 01 00 05 07 00 3C 04 07 00 A0 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 6F 07 00 2C 43 01 45 07 00 2C 03 6F 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     62     65     69     Ljava/lang/UnsupportedOperationException;
        //  59     84     87     91     Ljava/lang/UnsupportedOperationException;
        //  91     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  107    119    119    123    Ljava/lang/UnsupportedOperationException;
        //  173    181    184    188    Ljava/lang/UnsupportedOperationException;
        //  178    233    236    240    Ljava/lang/UnsupportedOperationException;
        //  188    243    246    250    Ljava/lang/UnsupportedOperationException;
        //  240    295    298    302    Ljava/lang/UnsupportedOperationException;
        //  250    305    308    312    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0188:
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
    
    public static boolean Vulcan_t(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          64089687795375
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: astore          6
        //    39: aload_3        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    47: iconst_0       
        //    48: anewarray       Ljava/lang/Object;
        //    51: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    54: aload           6
        //    56: ifnull          91
        //    59: ifnull          117
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    68: athrow         
        //    69: aload_3        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    90: athrow         
        //    91: invokeinterface java/util/List.isEmpty:()Z
        //    96: aload           6
        //    98: lload_1        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: iflt            173
        //   104: ifnull          171
        //   107: ifeq            123
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: ireturn        
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   122: athrow         
        //   123: aload_3        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   138: bipush          16
        //   140: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   145: checkcast       Lorg/bukkit/Material;
        //   148: lload           4
        //   150: iconst_2       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_N:([Ljava/lang/Object;)Z
        //   171: aload           6
        //   173: ifnull          257
        //   176: ifne            256
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   185: athrow         
        //   186: aload_3        
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   201: bipush          19
        //   203: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   208: checkcast       Lorg/bukkit/Material;
        //   211: lload           4
        //   213: iconst_2       
        //   214: anewarray       Ljava/lang/Object;
        //   217: dup_x2         
        //   218: dup_x2         
        //   219: pop            
        //   220: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   223: iconst_1       
        //   224: swap           
        //   225: aastore        
        //   226: dup_x1         
        //   227: swap           
        //   228: iconst_0       
        //   229: swap           
        //   230: aastore        
        //   231: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_N:([Ljava/lang/Object;)Z
        //   234: aload           6
        //   236: ifnull          257
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   245: athrow         
        //   246: ifeq            260
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   255: athrow         
        //   256: iconst_1       
        //   257: goto            261
        //   260: iconst_0       
        //   261: ireturn        
        //    StackMapTable: 00 13 FF 00 41 00 05 07 00 3C 04 07 00 A0 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 6F 01 FF 00 01 00 05 07 00 3C 04 07 00 A0 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 77 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     62     65     69     Ljava/lang/UnsupportedOperationException;
        //  59     84     87     91     Ljava/lang/UnsupportedOperationException;
        //  91     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  107    119    119    123    Ljava/lang/UnsupportedOperationException;
        //  171    179    182    186    Ljava/lang/UnsupportedOperationException;
        //  176    239    242    246    Ljava/lang/UnsupportedOperationException;
        //  186    249    252    256    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0186:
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
    
    public static boolean Vulcan_N(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: lload_2        
        //    26: dup2           
        //    27: ldc2_w          92682375858245
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    37: astore          6
        //    39: aload_1        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    47: iconst_0       
        //    48: anewarray       Ljava/lang/Object;
        //    51: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    54: aload           6
        //    56: ifnull          91
        //    59: ifnull          117
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    68: athrow         
        //    69: aload_1        
        //    70: iconst_0       
        //    71: anewarray       Ljava/lang/Object;
        //    74: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    90: athrow         
        //    91: invokeinterface java/util/List.isEmpty:()Z
        //    96: aload           6
        //    98: lload_2        
        //    99: lconst_0       
        //   100: lcmp           
        //   101: ifle            173
        //   104: ifnull          171
        //   107: ifeq            123
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: iconst_0       
        //   118: ireturn        
        //   119: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   122: athrow         
        //   123: aload_1        
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   138: bipush          16
        //   140: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   145: checkcast       Lorg/bukkit/Material;
        //   148: lload           4
        //   150: iconst_2       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_N:([Ljava/lang/Object;)Z
        //   171: aload           6
        //   173: ifnull          257
        //   176: ifne            256
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   185: athrow         
        //   186: aload_1        
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   201: bipush          19
        //   203: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   208: checkcast       Lorg/bukkit/Material;
        //   211: lload           4
        //   213: iconst_2       
        //   214: anewarray       Ljava/lang/Object;
        //   217: dup_x2         
        //   218: dup_x2         
        //   219: pop            
        //   220: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   223: iconst_1       
        //   224: swap           
        //   225: aastore        
        //   226: dup_x1         
        //   227: swap           
        //   228: iconst_0       
        //   229: swap           
        //   230: aastore        
        //   231: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_N:([Ljava/lang/Object;)Z
        //   234: aload           6
        //   236: ifnull          257
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   245: athrow         
        //   246: ifeq            260
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   255: athrow         
        //   256: iconst_1       
        //   257: goto            261
        //   260: iconst_0       
        //   261: ireturn        
        //    StackMapTable: 00 13 FF 00 41 00 05 07 00 3C 07 00 A0 04 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 6F 01 FF 00 01 00 05 07 00 3C 07 00 A0 04 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 77 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     62     65     69     Ljava/lang/UnsupportedOperationException;
        //  59     84     87     91     Ljava/lang/UnsupportedOperationException;
        //  91     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  107    119    119    123    Ljava/lang/UnsupportedOperationException;
        //  171    179    182    186    Ljava/lang/UnsupportedOperationException;
        //  176    239    242    246    Ljava/lang/UnsupportedOperationException;
        //  186    249    252    256    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0186:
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
    
    public static boolean Vulcan_s(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_3        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_1        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: iflt            144
        //    95: ifnull          142
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_3        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   142: aload           4
        //   144: ifnull          208
        //   147: ifne            207
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   156: athrow         
        //   157: aload_3        
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //   172: bipush          19
        //   174: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   179: checkcast       Lorg/bukkit/Material;
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   185: aload           4
        //   187: ifnull          208
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   196: athrow         
        //   197: ifeq            211
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   206: athrow         
        //   207: iconst_1       
        //   208: goto            212
        //   211: iconst_0       
        //   212: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 5B 01 FF 00 01 00 04 07 00 3C 04 07 00 A0 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 63 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  142    150    153    157    Ljava/lang/UnsupportedOperationException;
        //  147    190    193    197    Ljava/lang/UnsupportedOperationException;
        //  157    200    203    207    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0157:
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
    
    public static boolean Vulcan_C(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_1        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    45: aload           4
        //    47: ifnull          82
        //    50: ifnull          108
        //    53: goto            60
        //    56: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    59: athrow         
        //    60: aload_1        
        //    61: iconst_0       
        //    62: anewarray       Ljava/lang/Object;
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //    75: goto            82
        //    78: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    81: athrow         
        //    82: invokeinterface java/util/List.isEmpty:()Z
        //    87: aload           4
        //    89: lload_2        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: iflt            144
        //    95: ifnull          142
        //    98: ifeq            114
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: ireturn        
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload_1        
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   129: bipush          16
        //   131: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/Material;
        //   139: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   142: aload           4
        //   144: ifnull          208
        //   147: ifne            207
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   156: athrow         
        //   157: aload_1        
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //   172: bipush          19
        //   174: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   179: checkcast       Lorg/bukkit/Material;
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_T:(Lorg/bukkit/Material;)Z
        //   185: aload           4
        //   187: ifnull          208
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   196: athrow         
        //   197: ifeq            211
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   206: athrow         
        //   207: iconst_1       
        //   208: goto            212
        //   211: iconst_0       
        //   212: ireturn        
        //    StackMapTable: 00 13 FF 00 38 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 01 07 00 2C 03 51 07 00 2C 43 07 00 D0 55 07 00 2C 03 41 07 00 2C 03 5B 01 FF 00 01 00 04 07 00 3C 07 00 A0 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 63 07 00 2C 43 01 45 07 00 2C 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     53     56     60     Ljava/lang/UnsupportedOperationException;
        //  50     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  82     101    104    108    Ljava/lang/UnsupportedOperationException;
        //  98     110    110    114    Ljava/lang/UnsupportedOperationException;
        //  142    150    153    157    Ljava/lang/UnsupportedOperationException;
        //  147    190    193    197    Ljava/lang/UnsupportedOperationException;
        //  157    200    203    207    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0157:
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
    
    public static boolean Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final long n2 = n ^ 0x7D292A40B0E9L;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0251: {
            boolean b3 = false;
            boolean vulcan_jA = false;
            String[] array4 = null;
            Label_0194: {
                boolean b2 = false;
                Label_0173: {
                    String[] array2 = null;
                    Label_0123: {
                        boolean b = false;
                        Label_0091: {
                            List list2 = null;
                            Label_0069: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0091;
                                    }
                                    if (list != null) {
                                        break Label_0069;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (vulcan_jA = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n < 0L) {
                                    break Label_0173;
                                }
                                if (array2 == null) {
                                    break Label_0173;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0123;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    vulcan_jA = (b2 = (b3 = Vulcan_b.Vulcan_jA(new Object[] { n2, vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(16) })));
                    try {
                        array4 = vulcan_j;
                        if (n < 0L) {
                            break Label_0251;
                        }
                        if (array2 == null) {
                            break Label_0251;
                        }
                        if (b2) {
                            break Label_0194;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (vulcan_jA = Vulcan_b.Vulcan_jA(new Object[] { n2, vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(19) }));
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!vulcan_jA) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static boolean Vulcan_I(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final long n2 = n ^ 0x29C90952619BL;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0251: {
            boolean b3 = false;
            boolean vulcan_jA = false;
            String[] array4 = null;
            Label_0194: {
                boolean b2 = false;
                Label_0173: {
                    String[] array2 = null;
                    Label_0123: {
                        boolean b = false;
                        Label_0091: {
                            List list2 = null;
                            Label_0069: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0091;
                                    }
                                    if (list != null) {
                                        break Label_0069;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (vulcan_jA = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n <= 0L) {
                                    break Label_0173;
                                }
                                if (array2 == null) {
                                    break Label_0173;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0123;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    vulcan_jA = (b2 = (b3 = Vulcan_b.Vulcan_jA(new Object[] { n2, vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(16) })));
                    try {
                        array4 = vulcan_j;
                        if (n < 0L) {
                            break Label_0251;
                        }
                        if (array2 == null) {
                            break Label_0251;
                        }
                        if (b2) {
                            break Label_0194;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (vulcan_jA = Vulcan_b.Vulcan_jA(new Object[] { n2, vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(19) }));
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!vulcan_jA) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static int Vulcan_u(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/entity/LivingEntity;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: aload_1        
        //    29: invokeinterface org/bukkit/entity/LivingEntity.getActivePotionEffects:()Ljava/util/Collection;
        //    34: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    39: astore          5
        //    41: astore          4
        //    43: aload           5
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            134
        //    53: aload           5
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: checkcast       Lorg/bukkit/potion/PotionEffect;
        //    63: astore          6
        //    65: aload           6
        //    67: invokevirtual   org/bukkit/potion/PotionEffect.getType:()Lorg/bukkit/potion/PotionEffectType;
        //    70: invokevirtual   org/bukkit/potion/PotionEffectType.toString:()Ljava/lang/String;
        //    73: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    76: iconst_2       
        //    77: aaload         
        //    78: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    81: aload           4
        //    83: lload_2        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: iflt            94
        //    89: ifnull          135
        //    92: aload           4
        //    94: ifnull          128
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   103: athrow         
        //   104: ifeq            129
        //   107: goto            114
        //   110: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   113: athrow         
        //   114: aload           6
        //   116: invokevirtual   org/bukkit/potion/PotionEffect.getAmplifier:()I
        //   119: iconst_1       
        //   120: iadd           
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   127: athrow         
        //   128: ireturn        
        //   129: aload           4
        //   131: ifnonnull       43
        //   134: iconst_0       
        //   135: ireturn        
        //    StackMapTable: 00 0B FF 00 2B 00 05 07 00 3C 07 01 74 04 07 00 3D 07 01 28 00 00 FF 00 32 00 06 07 00 3C 07 01 74 04 07 00 3D 07 01 28 07 01 31 00 02 01 07 00 3D 45 07 00 2C 43 01 45 07 00 2C 03 49 07 00 2C 43 01 00 FA 00 04 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  65     97     100    104    Ljava/lang/UnsupportedOperationException;
        //  92     107    110    114    Ljava/lang/UnsupportedOperationException;
        //  104    121    124    128    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    public static double Vulcan_v(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.2975 + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.075f + (vulcan_eR.Vulcan_p(new Object[0]).Vulcan_s(new Object[0]) - 0.2f) * 3.5;
        final String[] array2 = vulcan_j;
        double n3 = 0.0;
        Label_0130: {
            try {
                n3 = n2;
                if (array2 == null) {
                    return n3;
                }
                if (n3 >= 0.2975) {
                    break Label_0130;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            n2 = 0.2975 + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.075f;
        }
        return n3;
    }
    
    public static boolean Vulcan_A(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0133: {
            Material material2 = null;
            Material material4 = null;
            Label_0099: {
                Material material = null;
                Material material3 = null;
                Label_0054: {
                    boolean vulcan_i;
                    try {
                        vulcan_i = Vulcan_sT.Vulcan_i(new Object[0]);
                        if (vulcan_j == null) {
                            return vulcan_i;
                        }
                        if (vulcan_i) {
                            break Label_0054;
                        }
                    }
                    catch (final UnsupportedOperationException ex) {
                        throw a(ex);
                    }
                    return vulcan_i;
                    try {
                        material = (material2 = vulcan_eR.Vulcan_h(new Object[0]).getInventory().getItemInMainHand().getType());
                        material3 = (material4 = Material.AIR);
                        if (n < 0L || vulcan_j == null) {
                            break Label_0133;
                        }
                        if (material == material3) {
                            break Label_0099;
                        }
                        break Label_0133;
                    }
                    catch (final UnsupportedOperationException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (material != material3) {
                        break Label_0133;
                    }
                    material2 = vulcan_eR.Vulcan_h(new Object[0]).getInventory().getItemInOffHand().getType();
                    material4 = Material.AIR;
                }
                catch (final UnsupportedOperationException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (material2 != material4) {
                    return true;
                }
            }
            catch (final UnsupportedOperationException ex4) {
                throw a(ex4);
            }
        }
        return false;
    }
    
    public static double Vulcan_j(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.32 + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.08f + (vulcan_eR.Vulcan_p(new Object[0]).Vulcan_s(new Object[0]) - 0.2f) * 3.5;
        final String[] array2 = vulcan_j;
        double n3 = 0.0;
        Label_0108: {
            try {
                n3 = n2;
                if (array2 == null) {
                    return n3;
                }
                if (n3 >= 0.32) {
                    break Label_0108;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            n2 = 0.32;
        }
        return n3;
    }
    
    public static boolean Vulcan_S(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Integer;
        //    18: invokevirtual   java/lang/Integer.intValue:()I
        //    21: istore_2       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //    28: astore_3       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/lang/Integer;
        //    35: invokevirtual   java/lang/Integer.intValue:()I
        //    38: istore_1       
        //    39: pop            
        //    40: iload           4
        //    42: i2l            
        //    43: bipush          32
        //    45: lshl           
        //    46: iload_2        
        //    47: i2l            
        //    48: bipush          40
        //    50: lshl           
        //    51: bipush          32
        //    53: lushr          
        //    54: lor            
        //    55: iload_1        
        //    56: i2l            
        //    57: bipush          56
        //    59: lshl           
        //    60: bipush          56
        //    62: lushr          
        //    63: lor            
        //    64: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    67: lxor           
        //    68: lstore          5
        //    70: lload           5
        //    72: dup2           
        //    73: ldc2_w          19217090173896
        //    76: lxor           
        //    77: lstore          7
        //    79: dup2           
        //    80: ldc2_w          61509687660213
        //    83: lxor           
        //    84: lstore          9
        //    86: pop2           
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    90: aload_3        
        //    91: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    94: astore          12
        //    96: astore          11
        //    98: aload           12
        //   100: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   105: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   108: invokevirtual   org/bukkit/Material.isSolid:()Z
        //   111: aload           11
        //   113: ifnull          280
        //   116: ifeq            279
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   125: athrow         
        //   126: aload_3        
        //   127: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   130: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   135: lload           7
        //   137: dup2_x1        
        //   138: pop2           
        //   139: iconst_2       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x1         
        //   144: swap           
        //   145: iconst_1       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x2         
        //   149: dup_x2         
        //   150: pop            
        //   151: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   154: iconst_0       
        //   155: swap           
        //   156: aastore        
        //   157: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_b:([Ljava/lang/Object;)Z
        //   160: aload           11
        //   162: ifnull          280
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   171: athrow         
        //   172: ifne            279
        //   175: goto            182
        //   178: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   181: athrow         
        //   182: aload_3        
        //   183: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   186: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   191: lload           9
        //   193: iconst_2       
        //   194: anewarray       Ljava/lang/Object;
        //   197: dup_x2         
        //   198: dup_x2         
        //   199: pop            
        //   200: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   203: iconst_1       
        //   204: swap           
        //   205: aastore        
        //   206: dup_x1         
        //   207: swap           
        //   208: iconst_0       
        //   209: swap           
        //   210: aastore        
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_G:([Ljava/lang/Object;)Z
        //   214: aload           11
        //   216: ifnull          280
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   225: athrow         
        //   226: ifne            279
        //   229: goto            236
        //   232: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   235: athrow         
        //   236: aload_3        
        //   237: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   240: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   245: iconst_1       
        //   246: anewarray       Ljava/lang/Object;
        //   249: dup_x1         
        //   250: swap           
        //   251: iconst_0       
        //   252: swap           
        //   253: aastore        
        //   254: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jQ:([Ljava/lang/Object;)Z
        //   257: aload           11
        //   259: ifnull          280
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   268: athrow         
        //   269: ifeq            281
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   278: athrow         
        //   279: iconst_0       
        //   280: ireturn        
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   287: aload           12
        //   289: iconst_1       
        //   290: anewarray       Ljava/lang/Object;
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   301: astore          13
        //   303: aload           13
        //   305: ifnull          761
        //   308: iconst_0       
        //   309: anewarray       Ljava/lang/Object;
        //   312: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   315: ifeq            353
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   324: athrow         
        //   325: aload           13
        //   327: iconst_0       
        //   328: anewarray       Ljava/lang/Object;
        //   331: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   334: iconst_0       
        //   335: anewarray       Ljava/lang/Object;
        //   338: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   341: iload           4
        //   343: ifle            369
        //   346: astore          14
        //   348: aload           11
        //   350: ifnonnull       371
        //   353: aload           13
        //   355: iconst_0       
        //   356: anewarray       Ljava/lang/Object;
        //   359: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   362: iconst_0       
        //   363: anewarray       Ljava/lang/Object;
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   369: astore          14
        //   371: aload_3        
        //   372: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   375: aload_3        
        //   376: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   379: invokeinterface org/bukkit/block/Block.getFace:(Lorg/bukkit/block/Block;)Lorg/bukkit/block/BlockFace;
        //   384: astore          15
        //   386: aload_3        
        //   387: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   390: invokeinterface org/bukkit/block/Block.getX:()I
        //   395: i2d            
        //   396: dstore          16
        //   398: aload_3        
        //   399: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   402: invokeinterface org/bukkit/block/Block.getY:()I
        //   407: i2d            
        //   408: dstore          18
        //   410: aload_3        
        //   411: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   414: invokeinterface org/bukkit/block/Block.getZ:()I
        //   419: i2d            
        //   420: dstore          20
        //   422: aload           13
        //   424: iconst_0       
        //   425: anewarray       Ljava/lang/Object;
        //   428: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   431: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   436: invokevirtual   org/bukkit/Location.getX:()D
        //   439: dstore          22
        //   441: aload           13
        //   443: iconst_0       
        //   444: anewarray       Ljava/lang/Object;
        //   447: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   450: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   455: invokevirtual   org/bukkit/Location.getY:()D
        //   458: dstore          24
        //   460: aload           13
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   469: invokeinterface org/bukkit/entity/Player.getLocation:()Lorg/bukkit/Location;
        //   474: invokevirtual   org/bukkit/Location.getZ:()D
        //   477: dstore          26
        //   479: dload           16
        //   481: dload           22
        //   483: dsub           
        //   484: invokestatic    java/lang/Math.abs:(D)D
        //   487: dload           20
        //   489: dload           26
        //   491: dsub           
        //   492: invokestatic    java/lang/Math.abs:(D)D
        //   495: iconst_2       
        //   496: anewarray       Ljava/lang/Object;
        //   499: dup_x2         
        //   500: dup_x2         
        //   501: pop            
        //   502: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   505: iconst_1       
        //   506: swap           
        //   507: aastore        
        //   508: dup_x2         
        //   509: dup_x2         
        //   510: pop            
        //   511: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   514: iconst_0       
        //   515: swap           
        //   516: aastore        
        //   517: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   520: dstore          28
        //   522: aload           13
        //   524: iconst_0       
        //   525: anewarray       Ljava/lang/Object;
        //   528: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   531: iconst_0       
        //   532: anewarray       Ljava/lang/Object;
        //   535: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_p:([Ljava/lang/Object;)Ljava/util/List;
        //   538: astore          30
        //   540: aload           30
        //   542: aload           11
        //   544: ifnull          565
        //   547: ifnonnull       563
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   556: athrow         
        //   557: iconst_0       
        //   558: ireturn        
        //   559: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   562: athrow         
        //   563: aload           30
        //   565: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //   570: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   575: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //   580: invokeinterface java/util/stream/Stream.count:()J
        //   585: l2i            
        //   586: aload           11
        //   588: ifnull          762
        //   591: istore          31
        //   593: aload           14
        //   595: ifnull          761
        //   598: aload           15
        //   600: iload_1        
        //   601: ifge            628
        //   604: aload           11
        //   606: ifnull          628
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   615: athrow         
        //   616: ifnull          761
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   625: athrow         
        //   626: aload           15
        //   628: getstatic       org/bukkit/block/BlockFace.UP:Lorg/bukkit/block/BlockFace;
        //   631: if_acmpeq       761
        //   634: aload           14
        //   636: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jt:(Lorg/bukkit/Material;)Z
        //   639: aload           11
        //   641: iload_2        
        //   642: ifle            680
        //   645: ifnull          678
        //   648: goto            655
        //   651: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   654: athrow         
        //   655: ifeq            759
        //   658: goto            665
        //   661: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   664: athrow         
        //   665: dload           28
        //   667: ldc2_w          2.25
        //   670: dcmpg          
        //   671: goto            678
        //   674: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   677: athrow         
        //   678: aload           11
        //   680: iload_2        
        //   681: iflt            711
        //   684: ifnull          709
        //   687: ifge            759
        //   690: goto            697
        //   693: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   696: athrow         
        //   697: dload           18
        //   699: dload           24
        //   701: dcmpg          
        //   702: goto            709
        //   705: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   708: athrow         
        //   709: aload           11
        //   711: iload           4
        //   713: iflt            733
        //   716: ifnull          731
        //   719: ifge            759
        //   722: goto            729
        //   725: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   728: athrow         
        //   729: iload           31
        //   731: aload           11
        //   733: ifnull          756
        //   736: bipush          6
        //   738: if_icmple       759
        //   741: goto            748
        //   744: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   747: athrow         
        //   748: iconst_1       
        //   749: goto            756
        //   752: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   755: athrow         
        //   756: goto            760
        //   759: iconst_0       
        //   760: ireturn        
        //   761: iconst_0       
        //   762: ireturn        
        //    StackMapTable: 00 37 FF 00 7A 00 0A 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 00 01 07 00 2C 03 69 07 00 2C 43 01 45 07 00 2C 03 67 07 00 2C 43 01 45 07 00 2C 03 5C 07 00 2C 43 01 45 07 00 2C 03 40 01 00 FF 00 27 00 0B 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 00 01 07 00 2C 03 1B 4F 07 00 D9 FC 00 01 07 00 D9 FF 00 B5 00 15 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 07 00 D9 07 01 F0 03 03 03 03 03 03 03 07 00 D0 00 01 07 00 2C 03 41 07 00 2C 03 41 07 00 D0 FF 00 2E 00 16 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 07 00 D9 07 01 F0 03 03 03 03 03 03 03 07 00 D0 01 00 01 07 00 2C 43 07 01 F0 45 07 00 2C 03 41 07 01 F0 56 07 00 2C 43 01 45 07 00 2C 03 48 07 00 2C 43 01 FF 00 01 00 16 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 07 00 D9 07 01 F0 03 03 03 03 03 03 03 07 00 D0 01 00 02 01 07 00 3D 4C 07 00 2C 03 47 07 00 2C 43 01 FF 00 01 00 16 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 07 00 D9 07 01 F0 03 03 03 03 03 03 03 07 00 D0 01 00 02 01 07 00 3D 4D 07 00 2C 03 41 01 FF 00 01 00 16 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 07 00 D9 07 01 F0 03 03 03 03 03 03 03 07 00 D0 01 00 02 01 07 00 3D 4A 07 00 2C 03 43 07 00 2C 43 01 02 40 01 FF 00 00 00 0B 07 00 3C 01 01 07 01 9F 01 04 04 04 07 00 3D 07 00 14 07 00 A0 00 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  98     119    122    126    Ljava/lang/UnsupportedOperationException;
        //  116    165    168    172    Ljava/lang/UnsupportedOperationException;
        //  126    175    178    182    Ljava/lang/UnsupportedOperationException;
        //  172    219    222    226    Ljava/lang/UnsupportedOperationException;
        //  182    229    232    236    Ljava/lang/UnsupportedOperationException;
        //  226    262    265    269    Ljava/lang/UnsupportedOperationException;
        //  236    272    275    279    Ljava/lang/UnsupportedOperationException;
        //  303    318    321    325    Ljava/lang/UnsupportedOperationException;
        //  540    550    553    557    Ljava/lang/UnsupportedOperationException;
        //  547    559    559    563    Ljava/lang/UnsupportedOperationException;
        //  593    609    612    616    Ljava/lang/UnsupportedOperationException;
        //  598    619    622    626    Ljava/lang/UnsupportedOperationException;
        //  628    648    651    655    Ljava/lang/UnsupportedOperationException;
        //  634    658    661    665    Ljava/lang/UnsupportedOperationException;
        //  655    671    674    678    Ljava/lang/UnsupportedOperationException;
        //  678    690    693    697    Ljava/lang/UnsupportedOperationException;
        //  687    702    705    709    Ljava/lang/UnsupportedOperationException;
        //  709    722    725    729    Ljava/lang/UnsupportedOperationException;
        //  731    741    744    748    Ljava/lang/UnsupportedOperationException;
        //  736    749    752    756    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0126:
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
    
    public static boolean Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0198: {
            boolean b3 = false;
            boolean vulcan_T = false;
            String[] array4 = null;
            Label_0163: {
                boolean b2 = false;
                Label_0142: {
                    String[] array2 = null;
                    Label_0114: {
                        boolean b = false;
                        Label_0082: {
                            List list2 = null;
                            Label_0060: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0082;
                                    }
                                    if (list != null) {
                                        break Label_0060;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (vulcan_T = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n < 0L) {
                                    break Label_0142;
                                }
                                if (array2 == null) {
                                    break Label_0142;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0114;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    vulcan_T = (b2 = (b3 = Vulcan_b.Vulcan_T(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(16))));
                    try {
                        array4 = vulcan_j;
                        if (n <= 0L) {
                            break Label_0198;
                        }
                        if (array2 == null) {
                            break Label_0198;
                        }
                        if (b2) {
                            break Label_0163;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (vulcan_T = Vulcan_b.Vulcan_T(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_y(new Object[0]).get(19)));
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!vulcan_T) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static boolean Vulcan_K(final Object[] array) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[0];
        final long n = Vulcan_eS.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0198: {
            boolean b3 = false;
            boolean vulcan_T = false;
            String[] array4 = null;
            Label_0163: {
                boolean b2 = false;
                Label_0142: {
                    String[] array2 = null;
                    Label_0114: {
                        boolean b = false;
                        Label_0082: {
                            List list2 = null;
                            Label_0060: {
                                List list;
                                try {
                                    list = (list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]));
                                    if (vulcan_j == null) {
                                        break Label_0082;
                                    }
                                    if (list != null) {
                                        break Label_0060;
                                    }
                                    return false;
                                }
                                catch (final UnsupportedOperationException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (list == null) {
                                        return false;
                                    }
                                    list2 = vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]);
                                }
                                catch (final UnsupportedOperationException ex2) {
                                    throw a(ex2);
                                }
                            }
                            try {
                                b = (b2 = (vulcan_T = (b3 = list2.isEmpty())));
                                final String[] array3;
                                array2 = (array3 = vulcan_j);
                                if (n < 0L) {
                                    break Label_0142;
                                }
                                if (array2 == null) {
                                    break Label_0142;
                                }
                                if (b) {
                                    return false;
                                }
                                break Label_0114;
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (b) {
                                return false;
                            }
                        }
                        catch (final UnsupportedOperationException ex4) {
                            throw a(ex4);
                        }
                    }
                    vulcan_T = (b2 = (b3 = Vulcan_b.Vulcan_T(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(16))));
                    try {
                        array4 = vulcan_j;
                        if (n <= 0L) {
                            break Label_0198;
                        }
                        if (array2 == null) {
                            break Label_0198;
                        }
                        if (b2) {
                            break Label_0163;
                        }
                        return false;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    b3 = (vulcan_T = Vulcan_b.Vulcan_T(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_w(new Object[0]).get(19)));
                }
                catch (final UnsupportedOperationException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (array4 == null) {
                    return b3;
                }
                if (!vulcan_T) {
                    return false;
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        return true;
        b3 = false;
        return b3;
    }
    
    public static boolean Vulcan_e(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/entity/Player;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: iconst_0       
        //    31: anewarray       Ljava/lang/Object;
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //    37: aload           4
        //    39: ifnull          250
        //    42: ifeq            249
        //    45: goto            52
        //    48: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    51: athrow         
        //    52: aload_1        
        //    53: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //    58: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand:()Lorg/bukkit/inventory/ItemStack;
        //    63: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //    66: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //    69: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //    72: bipush          6
        //    74: aaload         
        //    75: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    78: aload           4
        //    80: lload_2        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: iflt            185
        //    86: ifnull          183
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    95: athrow         
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            176
        //   102: ifeq            151
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   111: athrow         
        //   112: aload_1        
        //   113: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   118: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand:()Lorg/bukkit/inventory/ItemStack;
        //   123: getstatic       org/bukkit/enchantments/Enchantment.RIPTIDE:Lorg/bukkit/enchantments/Enchantment;
        //   126: invokevirtual   org/bukkit/inventory/ItemStack.getEnchantmentLevel:(Lorg/bukkit/enchantments/Enchantment;)I
        //   129: aload           4
        //   131: ifnull          244
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   140: athrow         
        //   141: ifgt            243
        //   144: goto            151
        //   147: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   150: athrow         
        //   151: aload_1        
        //   152: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   157: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   162: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   165: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   168: getstatic       me/frep/vulcan/spigot/Vulcan_eS.b:[Ljava/lang/String;
        //   171: iconst_1       
        //   172: aaload         
        //   173: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   182: athrow         
        //   183: aload           4
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: iflt            230
        //   191: ifnull          228
        //   194: ifeq            247
        //   197: goto            204
        //   200: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   203: athrow         
        //   204: aload_1        
        //   205: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   210: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   215: getstatic       org/bukkit/enchantments/Enchantment.RIPTIDE:Lorg/bukkit/enchantments/Enchantment;
        //   218: invokevirtual   org/bukkit/inventory/ItemStack.getEnchantmentLevel:(Lorg/bukkit/enchantments/Enchantment;)I
        //   221: goto            228
        //   224: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   227: athrow         
        //   228: aload           4
        //   230: ifnull          244
        //   233: ifle            247
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   242: athrow         
        //   243: iconst_1       
        //   244: goto            248
        //   247: iconst_0       
        //   248: ireturn        
        //   249: iconst_0       
        //   250: ireturn        
        //    StackMapTable: 00 1A FF 00 30 00 04 07 00 3C 07 00 14 04 07 00 3D 00 01 07 00 2C 03 67 07 00 2C 43 01 4B 07 00 2C 03 58 07 00 2C 43 01 45 07 00 2C 03 58 01 42 07 00 2C 43 01 FF 00 01 00 04 07 00 3C 07 00 14 04 07 00 3D 00 02 01 07 00 3D 4E 07 00 2C 03 53 07 00 2C 43 01 FF 00 01 00 04 07 00 3C 07 00 14 04 07 00 3D 00 02 01 07 00 3D 48 07 00 2C 03 40 01 02 40 01 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     45     48     52     Ljava/lang/UnsupportedOperationException;
        //  42     89     92     96     Ljava/lang/UnsupportedOperationException;
        //  52     105    108    112    Ljava/lang/UnsupportedOperationException;
        //  96     134    137    141    Ljava/lang/UnsupportedOperationException;
        //  112    144    147    151    Ljava/lang/UnsupportedOperationException;
        //  141    176    179    183    Ljava/lang/UnsupportedOperationException;
        //  183    197    200    204    Ljava/lang/UnsupportedOperationException;
        //  194    221    224    228    Ljava/lang/UnsupportedOperationException;
        //  228    236    239    243    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
    
    public static void Vulcan_j(final Object[] array) {
        Vulcan_o(new Object[] { Vulcan_eS.a ^ (long)array[1] ^ 0x64028AFBFC4AL, array[0], new WrappedPacketOutHeldItemSlot(ThreadLocalRandom.current().nextInt(8)) });
    }
    
    public static float Vulcan_K(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final float floatValue = (float)array[2];
        final long n = Vulcan_eS.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final float n2 = floatValue + (vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f + (vulcan_eR.Vulcan_p(new Object[0]).Vulcan_s(new Object[0]) - 0.2f) * 3.5f);
        final String[] array2 = vulcan_j;
        Label_0110: {
            float n3;
            try {
                final float n4;
                n3 = (n4 = n2);
                if (array2 == null) {
                    return n4;
                }
                final float n5 = floatValue;
                final float n6 = fcmpg(n3, n5);
                if (n6 < 0) {
                    break Label_0110;
                }
                return floatValue;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final float n5 = floatValue;
                final float n6 = fcmpg(n3, n5);
                if (n6 < 0) {
                    return floatValue + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.0675f;
                }
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return floatValue;
    }
    
    public static void Vulcan_F(final Object[] array) {
        final Player player = (Player)array[0];
        Bukkit.getScheduler().runTask((Plugin)Vulcan_ez.INSTANCE.Vulcan_p(), Vulcan_eS::lambda$rotateRandomly$0);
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/entity/Player;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan_eS.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: iconst_0       
        //    31: anewarray       Ljava/lang/Object;
        //    34: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_H:([Ljava/lang/Object;)Z
        //    37: aload           4
        //    39: ifnull          53
        //    42: ifne            54
        //    45: goto            52
        //    48: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    51: athrow         
        //    52: iconst_0       
        //    53: ireturn        
        //    54: aload_1        
        //    55: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //    60: invokeinterface org/bukkit/inventory/PlayerInventory.getHelmet:()Lorg/bukkit/inventory/ItemStack;
        //    65: aload           4
        //    67: lload_2        
        //    68: lconst_0       
        //    69: lcmp           
        //    70: ifle            136
        //    73: ifnull          134
        //    76: ifnull          123
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    85: athrow         
        //    86: aload_1        
        //    87: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //    92: invokeinterface org/bukkit/inventory/PlayerInventory.getHelmet:()Lorg/bukkit/inventory/ItemStack;
        //    97: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   100: getstatic       org/bukkit/Material.NETHERITE_HELMET:Lorg/bukkit/Material;
        //   103: if_acmpne       121
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   112: athrow         
        //   113: iconst_1       
        //   114: goto            122
        //   117: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   120: athrow         
        //   121: iconst_0       
        //   122: ireturn        
        //   123: aload_1        
        //   124: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   129: invokeinterface org/bukkit/inventory/PlayerInventory.getChestplate:()Lorg/bukkit/inventory/ItemStack;
        //   134: aload           4
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: ifle            205
        //   142: ifnull          203
        //   145: ifnull          192
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   154: athrow         
        //   155: aload_1        
        //   156: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   161: invokeinterface org/bukkit/inventory/PlayerInventory.getChestplate:()Lorg/bukkit/inventory/ItemStack;
        //   166: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   169: getstatic       org/bukkit/Material.NETHERITE_CHESTPLATE:Lorg/bukkit/Material;
        //   172: if_acmpne       190
        //   175: goto            182
        //   178: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   181: athrow         
        //   182: iconst_1       
        //   183: goto            191
        //   186: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   189: athrow         
        //   190: iconst_0       
        //   191: ireturn        
        //   192: aload_1        
        //   193: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   198: invokeinterface org/bukkit/inventory/PlayerInventory.getLeggings:()Lorg/bukkit/inventory/ItemStack;
        //   203: aload           4
        //   205: lload_2        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            280
        //   211: ifnull          272
        //   214: ifnull          261
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   223: athrow         
        //   224: aload_1        
        //   225: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   230: invokeinterface org/bukkit/inventory/PlayerInventory.getLeggings:()Lorg/bukkit/inventory/ItemStack;
        //   235: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   238: getstatic       org/bukkit/Material.NETHERITE_LEGGINGS:Lorg/bukkit/Material;
        //   241: if_acmpne       259
        //   244: goto            251
        //   247: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   250: athrow         
        //   251: iconst_1       
        //   252: goto            260
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   258: athrow         
        //   259: iconst_0       
        //   260: ireturn        
        //   261: aload_1        
        //   262: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   267: invokeinterface org/bukkit/inventory/PlayerInventory.getBoots:()Lorg/bukkit/inventory/ItemStack;
        //   272: lload_2        
        //   273: lconst_0       
        //   274: lcmp           
        //   275: ifle            311
        //   278: aload           4
        //   280: ifnull          311
        //   283: ifnull          330
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   292: athrow         
        //   293: aload_1        
        //   294: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   299: invokeinterface org/bukkit/inventory/PlayerInventory.getBoots:()Lorg/bukkit/inventory/ItemStack;
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   310: athrow         
        //   311: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   314: getstatic       org/bukkit/Material.NETHERITE_BOOTS:Lorg/bukkit/Material;
        //   317: if_acmpne       328
        //   320: iconst_1       
        //   321: goto            329
        //   324: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   327: athrow         
        //   328: iconst_0       
        //   329: ireturn        
        //   330: iconst_0       
        //   331: ireturn        
        //    StackMapTable: 00 2A FF 00 30 00 04 07 00 3C 07 00 14 04 07 00 3D 00 01 07 00 2C 03 40 01 00 5B 07 00 2C 03 56 07 00 2C 03 43 07 00 2C 03 40 01 00 4A 07 01 8F FF 00 01 00 04 07 00 3C 07 00 14 04 07 00 3D 00 02 07 01 8F 07 00 3D 4E 07 00 2C 03 56 07 00 2C 03 43 07 00 2C 03 40 01 00 4A 07 01 8F FF 00 01 00 04 07 00 3C 07 00 14 04 07 00 3D 00 02 07 01 8F 07 00 3D 4E 07 00 2C 03 56 07 00 2C 03 43 07 00 2C 03 40 01 00 4A 07 01 8F FF 00 07 00 04 07 00 3C 07 00 14 04 07 00 3D 00 02 07 01 8F 07 00 3D 48 07 00 2C 03 4D 07 00 2C 43 07 01 8F 4C 07 00 2C 03 40 01 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     45     48     52     Ljava/lang/UnsupportedOperationException;
        //  54     79     82     86     Ljava/lang/UnsupportedOperationException;
        //  76     106    109    113    Ljava/lang/UnsupportedOperationException;
        //  86     117    117    121    Ljava/lang/UnsupportedOperationException;
        //  134    148    151    155    Ljava/lang/UnsupportedOperationException;
        //  145    175    178    182    Ljava/lang/UnsupportedOperationException;
        //  155    186    186    190    Ljava/lang/UnsupportedOperationException;
        //  203    217    220    224    Ljava/lang/UnsupportedOperationException;
        //  214    244    247    251    Ljava/lang/UnsupportedOperationException;
        //  224    255    255    259    Ljava/lang/UnsupportedOperationException;
        //  272    286    289    293    Ljava/lang/UnsupportedOperationException;
        //  283    304    307    311    Ljava/lang/UnsupportedOperationException;
        //  311    324    324    328    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0086:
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
    
    private Vulcan_eS() {
        throw new UnsupportedOperationException(Vulcan_eS.b[9]);
    }
    
    private static void lambda$rotateRandomly$0(final Player player, final Location location) {
        player.teleport(location, PlayerTeleportEvent$TeleportCause.UNKNOWN);
    }
    
    public static void Vulcan_U(final String[] vulcan_L) {
        Vulcan_eS.Vulcan_L = vulcan_L;
    }
    
    public static String[] Vulcan_H() {
        return Vulcan_eS.Vulcan_L;
    }
    
    static {
        a = Vulcan_a.a(8922533997042790537L, -8514768996166193555L, MethodHandles.lookup().lookupClass()).a(78986500087538L);
        final String[] array = null;
        final long n = Vulcan_eS.a ^ 0x17106C575EE3L;
        Vulcan_U(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[11];
        int n2 = 0;
        String s;
        int n3 = (s = "\u0091\u00d7#\u0002|F5o\b\u00d5\u0094>§²\u000e!\u008a\b:\u000b\"\u00f3!\u001d\u0006\u00f4\b\u0091\u00d7#\u0002|F5o\b\u00f2\u0083\u00e6\u00e0\u0005\u0016\u0007½\b\u0003k\u00f5¥\u0016\u008f\u0085µ\b\u00d5\u0094>§²\u000e!\u008a\u0010_k\u00c1\u0013u\u009f§¥\u00ad\u0018-\u00e5\u008c\u00ec¾\u00fb\u0010\u00c8\u00d7\u0006\u0094B\u0083|\u00f6·¬¡\u00dc\u00d5\u0081#\u0085").length();
        int n4 = 8;
        int n5 = -1;
    Label_0147:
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
                                continue Label_0147;
                            }
                            n3 = (s = "¡B\u00fa\u0088\u008a\u008a\u00ffB`\u00d7\u009e\u00ee/<\u001e\u0017\u007fe\u0091{\u001c\u00fe\u00f1\u00d9L7l\u008b\u008dI\r\u009cºc*f\u0017\u00c3n\u0012$2#\u000f\u0001\u00dc\u00d1\u00f8R\u00c5\u00c9\u009e\u009e\u0087/\u0002\b\u0003k\u00f5¥\u0016\u008f\u0085µ").length();
                            n4 = 56;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0147;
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
