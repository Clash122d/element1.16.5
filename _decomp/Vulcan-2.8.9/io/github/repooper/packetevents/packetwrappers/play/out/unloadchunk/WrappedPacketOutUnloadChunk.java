// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.unloadchunk;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketOutUnloadChunk extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private int chunkX;
    private int chunkZ;
    private static int Vulcan_d;
    private static final long b;
    
    public WrappedPacketOutUnloadChunk(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutUnloadChunk(final int chunkX, final int chunkZ) {
        final long n = WrappedPacketOutUnloadChunk.b ^ 0x352572B3AE28L;
        final int vulcan_O = Vulcan_O();
        int n2 = vulcan_O;
        try {
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_b(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutUnloadChunk.packetConstructor = PacketTypeClasses$Play$Server.UNLOAD_CHUNK.getConstructor(Integer.TYPE, Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public int Vulcan_l(final Object[] array) {
        final long n = WrappedPacketOutUnloadChunk.b ^ (long)array[0];
        final int vulcan_O = Vulcan_O();
        Label_0042: {
            try {
                final WrappedPacketOutUnloadChunk wrappedPacketOutUnloadChunk = this;
                if (vulcan_O != 0) {
                    return wrappedPacketOutUnloadChunk.chunkX;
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
        final WrappedPacketOutUnloadChunk wrappedPacketOutUnloadChunk = this;
        return wrappedPacketOutUnloadChunk.chunkX;
    }
    
    public void Vulcan_m(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.Vulcan_D:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.writeInt:(II)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.chunkX:I
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 51 01 04 01 00 01 07 00 16 03 4D 07 00 16 03 43 07 00 16 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public int Vulcan_N(final Object[] array) {
        final long n = WrappedPacketOutUnloadChunk.b ^ (long)array[0];
        final int vulcan_D = Vulcan_D();
        Label_0042: {
            try {
                final WrappedPacketOutUnloadChunk wrappedPacketOutUnloadChunk = this;
                if (vulcan_D == 0) {
                    return wrappedPacketOutUnloadChunk.chunkZ;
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
                    return this.readInt(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutUnloadChunk wrappedPacketOutUnloadChunk = this;
        return wrappedPacketOutUnloadChunk.chunkZ;
    }
    
    public void Vulcan_C(final Object[] p0) {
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
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.Vulcan_O:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifne            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.writeInt:(II)V
        //    60: iload           5
        //    62: ifeq            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/unloadchunk/WrappedPacketOutUnloadChunk.chunkZ:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 51 04 01 01 00 01 07 00 16 03 4E 07 00 16 03 43 07 00 16 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     65     68     72     Ljava/lang/RuntimeException;
        //  53     73     76     80     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutUnloadChunk.version.Vulcan_E(ServerVersion.v_1_8_8);
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutUnloadChunk.b ^ 0x364B638F5FC7L;
        final long l = n ^ 0x35073130630EL;
        final long i = n ^ 0x3E734EC2E5F0L;
        final int vulcan_D = Vulcan_D();
        final Object instance = WrappedPacketOutUnloadChunk.packetConstructor.newInstance(this.Vulcan_l(new Object[] { i }), this.Vulcan_N(new Object[] { l }));
        if (vulcan_D == 0) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_b(final int vulcan_d) {
        WrappedPacketOutUnloadChunk.Vulcan_d = vulcan_d;
    }
    
    public static int Vulcan_O() {
        return WrappedPacketOutUnloadChunk.Vulcan_d;
    }
    
    public static int Vulcan_D() {
        final int vulcan_O = Vulcan_O();
        try {
            if (vulcan_O == 0) {
                return 31;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(6989390643709956066L, 8393023638121703983L, MethodHandles.lookup().lookupClass()).a(2885657815561L);
        if (Vulcan_O() != 0) {
            Vulcan_b(49);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
