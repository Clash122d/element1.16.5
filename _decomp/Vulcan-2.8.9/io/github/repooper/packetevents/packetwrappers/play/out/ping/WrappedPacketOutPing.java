// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.ping;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutPing extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private int id;
    private static AbstractCheck[] Vulcan_h;
    private static final long b;
    
    public WrappedPacketOutPing(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutPing(final int id) {
        this.id = id;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutPing.packetConstructor = PacketTypeClasses$Play$Server.PING.getConstructor(Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public int Vulcan_g(final Object[] array) {
        final long n = ((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[2] << 48 >>> 48) ^ WrappedPacketOutPing.b;
        final AbstractCheck[] vulcan_Z = Vulcan_Z();
        Label_0087: {
            try {
                final WrappedPacketOutPing wrappedPacketOutPing = this;
                if (vulcan_Z != null) {
                    return wrappedPacketOutPing.id;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0087;
                }
                break Label_0087;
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
        final WrappedPacketOutPing wrappedPacketOutPing = this;
        return wrappedPacketOutPing.id;
    }
    
    public void Vulcan_P(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.Vulcan_Z:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       84
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          76
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.writeInt:(II)V
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            88
        //    64: aload           5
        //    66: ifnull          88
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: aload_0        
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: iload_2        
        //    85: putfield        io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.id:I
        //    88: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    91: lload_3        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: iflt            101
        //    97: ifne            114
        //   100: iconst_1       
        //   101: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.Vulcan_G:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/ping/WrappedPacketOutPing.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: return         
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 07 00 38 01 04 07 00 4E 00 01 07 00 3F 03 53 07 00 3F 03 43 07 00 3F 43 07 00 02 03 4C 01 48 07 00 3F 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     69     72     76     Ljava/lang/RuntimeException;
        //  52     77     80     84     Ljava/lang/RuntimeException;
        //  88     107    110    114    Ljava/lang/RuntimeException;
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
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutPing.version.Vulcan_i(ServerVersion.v_1_17);
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutPing.b ^ 0x7A8B9AA961D5L ^ 0x293D43F066EL;
        final int i = (int)(n >>> 32);
        final int n2 = (int)(n << 32 >>> 48);
        final int j = (int)(n << 48 >>> 48);
        final AbstractCheck[] vulcan_Z = Vulcan_Z();
        final Object instance = WrappedPacketOutPing.packetConstructor.newInstance(this.Vulcan_g(new Object[] { i, (int)(char)n2, j }));
        if (vulcan_Z != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public static void Vulcan_G(final AbstractCheck[] vulcan_h) {
        WrappedPacketOutPing.Vulcan_h = vulcan_h;
    }
    
    public static AbstractCheck[] Vulcan_Z() {
        return WrappedPacketOutPing.Vulcan_h;
    }
    
    static {
        b = Vulcan_a.a(-4367321300667877050L, 6509096635733131679L, MethodHandles.lookup().lookupClass()).a(144009773421566L);
        if (Vulcan_Z() != null) {
            Vulcan_G(new AbstractCheck[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
