// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.out.setcompression;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginOutSetCompression extends WrappedPacket implements SendableWrapper
{
    private static Constructor constructor;
    private int threshold;
    private static String[] Vulcan_x;
    private static final long b;
    
    public WrappedPacketLoginOutSetCompression(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketLoginOutSetCompression(final int threshold) {
        this.threshold = threshold;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        final String[] vulcan_W = Vulcan_W();
        try {
            Class set_COMPRESSION = null;
            Label_0038: {
                try {
                    set_COMPRESSION = PacketTypeClasses$Login$Server.SET_COMPRESSION;
                    if (vulcan_W != null) {
                        break Label_0038;
                    }
                    if (set_COMPRESSION == null) {
                        return;
                    }
                }
                catch (final NoSuchMethodException ex) {
                    throw a(ex);
                }
                final Class set_COMPRESSION2 = PacketTypeClasses$Login$Server.SET_COMPRESSION;
            }
            WrappedPacketLoginOutSetCompression.constructor = set_COMPRESSION.getConstructor(Integer.TYPE);
        }
        catch (final NoSuchMethodException ex2) {}
    }
    
    public int Vulcan_M(final Object[] array) {
        final long n = WrappedPacketLoginOutSetCompression.b ^ (long)array[0];
        final String[] vulcan_W = Vulcan_W();
        Label_0042: {
            try {
                final WrappedPacketLoginOutSetCompression wrappedPacketLoginOutSetCompression = this;
                if (vulcan_W != null) {
                    return wrappedPacketLoginOutSetCompression.threshold;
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
        final WrappedPacketLoginOutSetCompression wrappedPacketLoginOutSetCompression = this;
        return wrappedPacketLoginOutSetCompression.threshold;
    }
    
    public void Vulcan_R(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.Vulcan_W:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       86
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          78
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.writeInt:(II)V
        //    60: lload_2        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            91
        //    66: aload           5
        //    68: ifnull          91
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: iload           4
        //    88: putfield        io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.threshold:I
        //    91: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    94: lload_2        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            104
        //   100: ifne            117
        //   103: iconst_1       
        //   104: anewarray       Ljava/lang/String;
        //   107: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.Vulcan_k:([Ljava/lang/String;)V
        //   110: goto            117
        //   113: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/setcompression/WrappedPacketLoginOutSetCompression.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   116: athrow         
        //   117: return         
        //    StackMapTable: 00 0A FF 00 31 00 05 07 00 02 07 00 2F 04 01 07 00 30 00 01 07 00 45 03 54 07 00 45 03 43 07 00 45 43 07 00 02 04 4C 01 48 07 00 45 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     71     74     78     Ljava/lang/RuntimeException;
        //  53     79     82     86     Ljava/lang/RuntimeException;
        //  91     110    113    117    Ljava/lang/RuntimeException;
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
    public Object asNMSPacket() {
        final long l = WrappedPacketLoginOutSetCompression.b ^ 0x25E62E6399B9L ^ 0x3CDE0AFC9997L;
        final String[] vulcan_W = Vulcan_W();
        final Object instance = WrappedPacketLoginOutSetCompression.constructor.newInstance(this.Vulcan_M(new Object[] { l }));
        if (vulcan_W != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketLoginOutSetCompression.version.Vulcan_E(ServerVersion.v_1_7_10);
    }
    
    public static void Vulcan_k(final String[] vulcan_x) {
        WrappedPacketLoginOutSetCompression.Vulcan_x = vulcan_x;
    }
    
    public static String[] Vulcan_W() {
        return WrappedPacketLoginOutSetCompression.Vulcan_x;
    }
    
    static {
        b = Vulcan_a.a(8703035657822581879L, -8769405384680197743L, MethodHandles.lookup().lookupClass()).a(137415212630323L);
        if (Vulcan_W() != null) {
            Vulcan_k(new String[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
