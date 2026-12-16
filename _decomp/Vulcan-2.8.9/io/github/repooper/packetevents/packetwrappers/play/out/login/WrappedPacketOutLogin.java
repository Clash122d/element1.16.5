// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.login;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.player.GameMode;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutLogin extends WrappedPacketEntityAbstraction
{
    private static boolean v_1_13_2;
    private static boolean v_1_17;
    private static int Vulcan_P;
    private static final long c;
    
    public WrappedPacketOutLogin(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int vulcan_u = Vulcan_u();
        WrappedPacketOutLogin.v_1_13_2 = WrappedPacketOutLogin.version.Vulcan_i(ServerVersion.v_1_13_2);
        final int n = vulcan_u;
        WrappedPacketOutLogin.v_1_17 = WrappedPacketOutLogin.version.Vulcan_i(ServerVersion.v_1_17);
        final int n2 = n;
        if (longValue > 0L) {
            if (n2 != 0) {
                return;
            }
            AbstractCheck.Vulcan_U();
        }
        int n3 = n2;
        AbstractCheck.Vulcan_y(++n3);
    }
    
    public boolean Vulcan_i(final Object[] array) {
        final long n = WrappedPacketOutLogin.c ^ (long)array[0];
        final int vulcan_u = Vulcan_u();
        WrappedPacketOutLogin wrappedPacketOutLogin = null;
        Label_0042: {
            try {
                wrappedPacketOutLogin = this;
                if (vulcan_u == 0) {
                    return wrappedPacketOutLogin.readBoolean(0);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return false;
                }
                wrappedPacketOutLogin = this;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        return wrappedPacketOutLogin.readBoolean(0);
    }
    
    public void Vulcan_s(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = WrappedPacketOutLogin.c ^ (long)array[1];
        final int vulcan_u = Vulcan_u();
        WrappedPacketOutLogin wrappedPacketOutLogin = null;
        Label_0052: {
            try {
                wrappedPacketOutLogin = this;
                if (vulcan_u == 0) {
                    break Label_0052;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0052;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return;
                }
                wrappedPacketOutLogin = this;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        wrappedPacketOutLogin.writeBoolean(0, booleanValue);
    }
    
    public GameMode Vulcan_y(final Object[] array) {
        final long n = WrappedPacketOutLogin.c ^ (long)array[0] ^ 0x123FEA3775ABL;
        final int vulcan_I = Vulcan_I();
        WrappedPacketOutLogin wrappedPacketOutLogin = null;
        Label_0051: {
            try {
                wrappedPacketOutLogin = this;
                if (vulcan_I != 0) {
                    return wrappedPacketOutLogin.Vulcan_S(new Object[] { n, 0 });
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0051;
                }
                return null;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return null;
                }
                wrappedPacketOutLogin = this;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        return wrappedPacketOutLogin.Vulcan_S(new Object[] { n, 0 });
    }
    
    public void Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final GameMode gameMode = (GameMode)array[1];
        final long n = WrappedPacketOutLogin.c ^ longValue ^ 0x380F33F91638L;
        final int n2 = (int)(n >>> 32);
        final int n3 = (int)(n << 32 >>> 56);
        final int n4 = (int)(n << 40 >>> 40);
        final int vulcan_I = Vulcan_I();
        WrappedPacketOutLogin wrappedPacketOutLogin = null;
        Label_0085: {
            try {
                wrappedPacketOutLogin = this;
                if (vulcan_I != 0) {
                    break Label_0085;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0085;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return;
                }
                wrappedPacketOutLogin = this;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        wrappedPacketOutLogin.Vulcan_f(n2, (byte)n3, 0, n4, gameMode);
    }
    
    public int Vulcan_g(final Object[] array) {
        final long n = WrappedPacketOutLogin.c ^ (long)array[0];
        final int vulcan_I = Vulcan_I();
        Label_0083: {
            Label_0064: {
                Label_0051: {
                    try {
                        if (this.packet == null) {
                            return -1;
                        }
                        final int n3;
                        final int n2;
                        final int v_1_17 = n2 = (n3 = (WrappedPacketOutLogin.v_1_13_2 ? 1 : 0));
                        final int n5;
                        final int n4 = n5 = vulcan_I;
                        final long n6 = n;
                        final long n7 = 0L;
                        final long n8 = lcmp(n6, n7);
                        if (n8 < 0) {
                            break Label_0064;
                        }
                        if (n5 == 0) {
                            break Label_0051;
                        }
                        break Label_0064;
                    }
                    catch (final RuntimeException ex) {
                        throw b(ex);
                    }
                    try {
                        final int n3;
                        final int n2;
                        final int v_1_17 = n2 = (n3 = (WrappedPacketOutLogin.v_1_13_2 ? 1 : 0));
                        final int n5;
                        final int n4 = n5 = vulcan_I;
                        final long n6 = n;
                        final long n7 = 0L;
                        final long n8 = lcmp(n6, n7);
                        if (n8 < 0) {
                            break Label_0064;
                        }
                        if (n5 != 0) {
                            break Label_0064;
                        }
                        if (n2 == 0) {
                            break Label_0083;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw b(ex2);
                    }
                }
                int v_1_17;
                int n3 = v_1_17 = (WrappedPacketOutLogin.v_1_17 ? 1 : 0);
                try {
                    final int n4 = vulcan_I;
                    if (n4 != 0) {
                        return this.readInt(n3);
                    }
                    if (v_1_17 != 0) {
                        break Label_0083;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw b(ex3);
                }
            }
            int n3 = 1;
            return this.readInt(n3);
        }
        int n3 = 2;
        return this.readInt(n3);
    }
    
    public int Vulcan_y(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.Vulcan_I:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: getfield        io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    27: ifnull          71
        //    30: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    33: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_20:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    36: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    39: iload           4
        //    41: ifne            72
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: ifeq            71
        //    54: goto            61
        //    57: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_0        
        //    62: iconst_4       
        //    63: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.readInt:(I)I
        //    66: ireturn        
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/login/WrappedPacketOutLogin.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: iconst_0       
        //    72: ireturn        
        //    StackMapTable: 00 07 FF 00 2F 00 04 07 00 02 07 00 35 04 01 00 01 07 00 3C 43 01 45 07 00 3C 03 45 07 00 3C 03 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     44     47     51     Ljava/lang/RuntimeException;
        //  30     54     57     61     Ljava/lang/RuntimeException;
        //  51     67     67     71     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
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
    
    public void Vulcan_x(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketOutLogin.c ^ (long)array[1];
        Label_0054: {
            try {
                if (this.packet == null) {
                    return;
                }
                final ServerVersion serverVersion = WrappedPacketOutLogin.version;
                final ServerVersion serverVersion2 = ServerVersion.v_1_20;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0054;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final ServerVersion serverVersion = WrappedPacketOutLogin.version;
                final ServerVersion serverVersion2 = ServerVersion.v_1_20;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    this.writeInt(4, intValue);
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
    }
    
    public static void Vulcan_z(final int vulcan_P) {
        WrappedPacketOutLogin.Vulcan_P = vulcan_P;
    }
    
    public static int Vulcan_I() {
        return WrappedPacketOutLogin.Vulcan_P;
    }
    
    public static int Vulcan_u() {
        final int vulcan_I = Vulcan_I();
        try {
            if (vulcan_I == 0) {
                return 87;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        return 0;
    }
    
    static {
        c = Vulcan_a.a(4716101223595615278L, -2676616715125234095L, MethodHandles.lookup().lookupClass()).a(194418148649736L);
        if (Vulcan_I() != 0) {
            Vulcan_z(5);
        }
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
