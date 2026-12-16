// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.respawn;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.WorldType;
import io.github.repooper.packetevents.utils.player.GameMode;
import io.github.repooper.packetevents.utils.world.Difficulty;
import io.github.repooper.packetevents.utils.world.Dimension;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

class WrappedPacketOutRespawn extends WrappedPacket
{
    private Dimension dimension;
    private Difficulty difficulty;
    private GameMode gameMode;
    private WorldType levelType;
    private int portalCooldown;
    private static final long b;
    
    public WrappedPacketOutRespawn(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
    }
    
    public Dimension Vulcan_O(final Object[] array) {
        final long l = WrappedPacketOutRespawn.b ^ (long)array[0] ^ 0x8C013BDFDBDL;
        final int[] vulcan_K = PacketTypeClasses$Play.Vulcan_K();
        Label_0051: {
            try {
                final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
                if (vulcan_K == null) {
                    return wrappedPacketOutRespawn.dimension;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0051;
                }
                break Label_0051;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.Vulcan_q(new Object[] { l, 0, 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
        return wrappedPacketOutRespawn.dimension;
    }
    
    public void Vulcan_l(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/world/Dimension;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          23758206159352
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play.Vulcan_K:()[I
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          123
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          115
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: aload_0        
        //    60: iconst_0       
        //    61: iconst_0       
        //    62: aload           4
        //    64: lload           5
        //    66: iconst_4       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_3       
        //    77: swap           
        //    78: aastore        
        //    79: dup_x1         
        //    80: swap           
        //    81: iconst_2       
        //    82: swap           
        //    83: aastore        
        //    84: dup_x1         
        //    85: swap           
        //    86: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    89: iconst_1       
        //    90: swap           
        //    91: aastore        
        //    92: dup_x1         
        //    93: swap           
        //    94: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.Vulcan_w:([Ljava/lang/Object;)V
        //   103: aload           7
        //   105: ifnonnull       128
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload_0        
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: aload           4
        //   125: putfield        io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.dimension:Lio/github/repooper/packetevents/utils/world/Dimension;
        //   128: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 31 04 07 00 4A 04 07 00 33 00 01 07 00 21 03 73 07 00 21 03 43 07 00 21 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     108    111    115    Ljava/lang/RuntimeException;
        //  59     116    119    123    Ljava/lang/RuntimeException;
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
    
    public GameMode Vulcan_D(final Object[] array) {
        final long l = WrappedPacketOutRespawn.b ^ (long)array[0] ^ 0x7E30248CB27BL;
        final int[] vulcan_K = PacketTypeClasses$Play.Vulcan_K();
        Label_0051: {
            try {
                final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
                if (vulcan_K == null) {
                    return wrappedPacketOutRespawn.gameMode;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0051;
                }
                break Label_0051;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.Vulcan_S(new Object[] { l, 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
        return wrappedPacketOutRespawn.gameMode;
    }
    
    public void Vulcan_N(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/player/GameMode;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          58134769039109
        //    30: lxor           
        //    31: dup2           
        //    32: bipush          32
        //    34: lushr          
        //    35: l2i            
        //    36: istore          5
        //    38: dup2           
        //    39: bipush          32
        //    41: lshl           
        //    42: bipush          56
        //    44: lushr          
        //    45: l2i            
        //    46: istore          6
        //    48: dup2           
        //    49: bipush          40
        //    51: lshl           
        //    52: bipush          40
        //    54: lushr          
        //    55: l2i            
        //    56: istore          7
        //    58: pop2           
        //    59: pop2           
        //    60: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play.Vulcan_K:()[I
        //    63: astore          8
        //    65: aload_0        
        //    66: aload           8
        //    68: ifnull          123
        //    71: getfield        io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    74: ifnull          115
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_0        
        //    85: iload           5
        //    87: iload           6
        //    89: i2b            
        //    90: iconst_0       
        //    91: iload           7
        //    93: aload_2        
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.Vulcan_f:(IBIILio/github/repooper/packetevents/utils/player/GameMode;)V
        //    97: lload_3        
        //    98: lconst_0       
        //    99: lcmp           
        //   100: iflt            127
        //   103: aload           8
        //   105: ifnonnull       127
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload_0        
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: aload_2        
        //   124: putfield        io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.gameMode:Lio/github/repooper/packetevents/utils/player/GameMode;
        //   127: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   130: lload_3        
        //   131: lconst_0       
        //   132: lcmp           
        //   133: ifle            140
        //   136: ifeq            152
        //   139: iconst_1       
        //   140: newarray        I
        //   142: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play.Vulcan_o:([I)V
        //   145: goto            152
        //   148: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/respawn/WrappedPacketOutRespawn.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: return         
        //    StackMapTable: 00 0A FF 00 50 00 08 07 00 02 07 00 31 07 00 5B 04 01 01 01 07 00 33 00 01 07 00 21 03 5A 07 00 21 03 43 07 00 21 43 07 00 02 03 4C 01 47 07 00 21 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  65     77     80     84     Ljava/lang/RuntimeException;
        //  71     108    111    115    Ljava/lang/RuntimeException;
        //  84     116    119    123    Ljava/lang/RuntimeException;
        //  127    145    148    152    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0084:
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
    
    public int Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutRespawn.b ^ (long)array[0];
        final int[] vulcan_K = PacketTypeClasses$Play.Vulcan_K();
        Label_0042: {
            try {
                final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
                if (vulcan_K == null) {
                    return wrappedPacketOutRespawn.portalCooldown;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readInt(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutRespawn wrappedPacketOutRespawn = this;
        return wrappedPacketOutRespawn.portalCooldown;
    }
    
    public void Vulcan_s(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketOutRespawn.b ^ (long)array[1];
        final int[] vulcan_K = PacketTypeClasses$Play.Vulcan_K();
        WrappedPacketOutRespawn wrappedPacketOutRespawn = null;
        Label_0086: {
            Label_0085: {
                Label_0053: {
                    try {
                        wrappedPacketOutRespawn = this;
                        if (vulcan_K == null) {
                            break Label_0086;
                        }
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket != null) {
                            break Label_0053;
                        }
                        break Label_0085;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket == null) {
                            break Label_0085;
                        }
                        this.writeInt(0, intValue);
                        if (vulcan_K != null) {
                            return;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                int vulcan_K2 = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K2);
            }
            wrappedPacketOutRespawn = this;
        }
        wrappedPacketOutRespawn.portalCooldown = intValue;
    }
    
    static {
        b = Vulcan_a.a(-5927100348949093382L, -4138254902193444250L, MethodHandles.lookup().lookupClass()).a(265478797567922L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
