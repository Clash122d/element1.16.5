// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.status.out.pong;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Status$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketStatusPong extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private long payload;
    private static String[] Vulcan_f;
    private static final long b;
    
    public WrappedPacketStatusPong(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketStatusPong(final long payload) {
        this.payload = payload;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketStatusPong.packetConstructor = PacketTypeClasses$Status$Server.PONG.getConstructor(Long.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public long Vulcan_g(final Object[] array) {
        final long n = WrappedPacketStatusPong.b ^ (long)array[0];
        final String[] vulcan_U = Vulcan_U();
        Label_0042: {
            try {
                final WrappedPacketStatusPong wrappedPacketStatusPong = this;
                if (vulcan_U != null) {
                    return wrappedPacketStatusPong.payload;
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
                    return this.readLong(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketStatusPong wrappedPacketStatusPong = this;
        return wrappedPacketStatusPong.payload;
    }
    
    public void Vulcan_q(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.Vulcan_U:()[Ljava/lang/String;
        //    34: astore          6
        //    36: aload_0        
        //    37: aload           6
        //    39: ifnonnull       88
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          80
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: lload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.writeLong:(IJ)V
        //    61: lload           4
        //    63: lconst_0       
        //    64: lcmp           
        //    65: ifle            92
        //    68: aload           6
        //    70: ifnull          92
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: aload_0        
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: lload_2        
        //    89: putfield        io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.payload:J
        //    92: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    95: lload           4
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            106
        //   102: ifne            119
        //   105: iconst_4       
        //   106: anewarray       Ljava/lang/String;
        //   109: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.Vulcan_v:([Ljava/lang/String;)V
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/status/out/pong/WrappedPacketStatusPong.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: return         
        //    StackMapTable: 00 0A FF 00 33 00 05 07 00 02 07 00 35 04 04 07 00 47 00 01 07 00 3C 03 54 07 00 3C 03 43 07 00 3C 43 07 00 02 03 4D 01 48 07 00 3C 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  42     73     76     80     Ljava/lang/RuntimeException;
        //  55     81     84     88     Ljava/lang/RuntimeException;
        //  92     112    115    119    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
        final long l = WrappedPacketStatusPong.b ^ 0x1EE97B9FD7EL ^ 0x2FDE1E9AC1AAL;
        final String[] vulcan_U = Vulcan_U();
        final Object instance = WrappedPacketStatusPong.packetConstructor.newInstance(this.Vulcan_g(new Object[] { l }));
        if (vulcan_U != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public static void Vulcan_v(final String[] vulcan_f) {
        WrappedPacketStatusPong.Vulcan_f = vulcan_f;
    }
    
    public static String[] Vulcan_U() {
        return WrappedPacketStatusPong.Vulcan_f;
    }
    
    static {
        b = Vulcan_a.a(-2966925940806322401L, 4402756216145926438L, MethodHandles.lookup().lookupClass()).a(136041233550575L);
        if (Vulcan_U() != null) {
            Vulcan_v(new String[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
