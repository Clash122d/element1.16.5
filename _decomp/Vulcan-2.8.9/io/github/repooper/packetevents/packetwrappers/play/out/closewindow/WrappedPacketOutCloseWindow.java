// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.closewindow;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutCloseWindow extends WrappedPacket implements SendableWrapper
{
    private static Constructor constructor;
    private int windowID;
    private static boolean Vulcan_s;
    private static final long b;
    
    public WrappedPacketOutCloseWindow(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutCloseWindow(final int windowID) {
        this.windowID = windowID;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutCloseWindow.constructor = PacketTypeClasses$Play$Server.CLOSE_WINDOW.getConstructor(Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public int Vulcan_j(final Object[] array) {
        final long n = WrappedPacketOutCloseWindow.b ^ (long)array[0];
        final boolean vulcan_z = Vulcan_z();
        Label_0042: {
            try {
                final WrappedPacketOutCloseWindow wrappedPacketOutCloseWindow = this;
                if (!vulcan_z) {
                    return wrappedPacketOutCloseWindow.windowID;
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
        final WrappedPacketOutCloseWindow wrappedPacketOutCloseWindow = this;
        return wrappedPacketOutCloseWindow.windowID;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.Vulcan_z:()Z
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            86
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          78
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.writeInt:(II)V
        //    60: iload           5
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: ifle            94
        //    68: ifne            91
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: aload_0        
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: iload           4
        //    88: putfield        io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.windowID:I
        //    91: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    94: lload_2        
        //    95: lconst_0       
        //    96: lcmp           
        //    97: iflt            105
        //   100: ifne            127
        //   103: iload           5
        //   105: ifeq            123
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_0       
        //   116: goto            124
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: iconst_1       
        //   124: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/closewindow/WrappedPacketOutCloseWindow.Vulcan_u:(Z)V
        //   127: return         
        //    StackMapTable: 00 0F FF 00 31 00 05 07 00 02 07 00 38 04 01 01 00 01 07 00 3F 03 54 07 00 3F 03 43 07 00 3F 43 07 00 02 04 42 01 4A 01 45 07 00 3F 03 43 07 00 3F 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     71     74     78     Ljava/lang/RuntimeException;
        //  53     79     82     86     Ljava/lang/RuntimeException;
        //  91     108    111    115    Ljava/lang/RuntimeException;
        //  103    119    119    123    Ljava/lang/RuntimeException;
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
        final long l = WrappedPacketOutCloseWindow.b ^ 0x22B00EDF32CAL ^ 0x4F9BA41EECB6L;
        final boolean vulcan_z = Vulcan_z();
        final Object instance = WrappedPacketOutCloseWindow.constructor.newInstance(this.Vulcan_j(new Object[] { l }));
        if (!vulcan_z) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public static void Vulcan_u(final boolean vulcan_s) {
        WrappedPacketOutCloseWindow.Vulcan_s = vulcan_s;
    }
    
    public static boolean Vulcan_v() {
        return WrappedPacketOutCloseWindow.Vulcan_s;
    }
    
    public static boolean Vulcan_z() {
        final boolean vulcan_v = Vulcan_v();
        try {
            if (!vulcan_v) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        b = Vulcan_a.a(166140747594577319L, -1317529316402705237L, MethodHandles.lookup().lookupClass()).a(164649253450283L);
        if (!Vulcan_z()) {
            Vulcan_u(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
