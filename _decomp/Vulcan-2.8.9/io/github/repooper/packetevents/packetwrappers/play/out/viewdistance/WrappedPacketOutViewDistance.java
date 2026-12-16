// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.viewdistance;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutViewDistance extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private int viewDistance;
    private static int Vulcan_p;
    private static final long b;
    
    public WrappedPacketOutViewDistance(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutViewDistance(final int viewDistance) {
        this.viewDistance = viewDistance;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutViewDistance.packetConstructor = PacketTypeClasses$Play$Server.VIEW_DISTANCE.getConstructor(Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public int Vulcan_z(final Object[] array) {
        final long n = WrappedPacketOutViewDistance.b ^ (long)array[0];
        final int vulcan_b = Vulcan_b();
        Label_0042: {
            try {
                final WrappedPacketOutViewDistance wrappedPacketOutViewDistance = this;
                if (vulcan_b != 0) {
                    return wrappedPacketOutViewDistance.viewDistance;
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
        final WrappedPacketOutViewDistance wrappedPacketOutViewDistance = this;
        return wrappedPacketOutViewDistance.viewDistance;
    }
    
    public void Vulcan_H(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.Vulcan_m:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            86
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          78
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.writeInt:(II)V
        //    60: iload           5
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: iflt            94
        //    68: ifne            91
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: aload_0        
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: iload           4
        //    88: putfield        io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.viewDistance:I
        //    91: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    94: lload_2        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: iflt            108
        //   100: ifne            118
        //   103: iinc            5, 1
        //   106: iload           5
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.Vulcan_F:(I)V
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/viewdistance/WrappedPacketOutViewDistance.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: return         
        //    StackMapTable: 00 0B FF 00 31 00 05 07 00 02 07 00 37 04 01 01 00 01 07 00 3E 03 54 07 00 3E 03 43 07 00 3E 43 07 00 02 04 42 01 4D 01 45 07 00 3E 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     71     74     78     Ljava/lang/RuntimeException;
        //  53     79     82     86     Ljava/lang/RuntimeException;
        //  91     111    114    118    Ljava/lang/RuntimeException;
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
        final long l = WrappedPacketOutViewDistance.b ^ 0x4D61944C7054L ^ 0x24108B67731BL;
        final int vulcan_b = Vulcan_b();
        final Object instance = WrappedPacketOutViewDistance.packetConstructor.newInstance(this.Vulcan_z(new Object[] { l }));
        if (vulcan_b != 0) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutViewDistance.version.Vulcan_E(ServerVersion.v_1_13_2);
    }
    
    public static void Vulcan_F(final int vulcan_p) {
        WrappedPacketOutViewDistance.Vulcan_p = vulcan_p;
    }
    
    public static int Vulcan_m() {
        return WrappedPacketOutViewDistance.Vulcan_p;
    }
    
    public static int Vulcan_b() {
        final int vulcan_m = Vulcan_m();
        try {
            if (vulcan_m == 0) {
                return 109;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(8173883922284869580L, 6760805847507368538L, MethodHandles.lookup().lookupClass()).a(125099108619605L);
        if (Vulcan_b() != 0) {
            Vulcan_F(23);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
