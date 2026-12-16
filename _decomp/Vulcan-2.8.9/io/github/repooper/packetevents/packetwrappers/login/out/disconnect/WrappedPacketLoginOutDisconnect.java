// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.out.disconnect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginOutDisconnect extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private String reason;
    private static int[] Vulcan_N;
    private static final long b;
    
    public WrappedPacketLoginOutDisconnect(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketLoginOutDisconnect(final String reason) {
        this.reason = reason;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketLoginOutDisconnect.packetConstructor = PacketTypeClasses$Login$Server.DISCONNECT.getConstructor(NMSUtils.iChatBaseComponentClass);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public String Vulcan_Z(final Object[] array) {
        final long l = WrappedPacketLoginOutDisconnect.b ^ (long)array[0] ^ 0x2129DB5E7A13L;
        final int[] vulcan_p = Vulcan_p();
        Label_0051: {
            try {
                final WrappedPacketLoginOutDisconnect wrappedPacketLoginOutDisconnect = this;
                if (vulcan_p == null) {
                    return wrappedPacketLoginOutDisconnect.reason;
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
                    return this.Vulcan_n(new Object[] { l, 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketLoginOutDisconnect wrappedPacketLoginOutDisconnect = this;
        return wrappedPacketLoginOutDisconnect.reason;
    }
    
    public void Vulcan_W(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          7550636681010
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.Vulcan_p:()[I
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnull          118
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          110
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: iconst_0       
        //    60: lload           5
        //    62: aload_2        
        //    63: iconst_3       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_2       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    78: iconst_1       
        //    79: swap           
        //    80: aastore        
        //    81: dup_x1         
        //    82: swap           
        //    83: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.Vulcan_B:([Ljava/lang/Object;)V
        //    92: lload_3        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: iflt            122
        //    98: aload           7
        //   100: ifnonnull       122
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: aload_0        
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_2        
        //   119: putfield        io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.reason:Ljava/lang/String;
        //   122: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   125: lload_3        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            135
        //   131: ifne            147
        //   134: iconst_1       
        //   135: newarray        I
        //   137: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.Vulcan_U:([I)V
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/disconnect/WrappedPacketLoginOutDisconnect.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: return         
        //    StackMapTable: 00 0A FF 00 36 00 06 07 00 02 07 00 38 07 00 61 04 04 07 00 4C 00 01 07 00 3F 03 6F 07 00 3F 03 43 07 00 3F 43 07 00 02 03 4C 01 47 07 00 3F 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     103    106    110    Ljava/lang/RuntimeException;
        //  58     111    114    118    Ljava/lang/RuntimeException;
        //  122    140    143    147    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
        final long n = WrappedPacketLoginOutDisconnect.b ^ 0x554268071B42L;
        final long l = n ^ 0x10651CD57788L;
        final long i = n ^ 0x5868953940CL;
        final int[] vulcan_p = Vulcan_p();
        final Object instance = WrappedPacketLoginOutDisconnect.packetConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { this.Vulcan_Z(new Object[] { l }), i }));
        if (vulcan_p == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Server.DISCONNECT != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_U(final int[] vulcan_N) {
        WrappedPacketLoginOutDisconnect.Vulcan_N = vulcan_N;
    }
    
    public static int[] Vulcan_p() {
        return WrappedPacketLoginOutDisconnect.Vulcan_N;
    }
    
    static {
        b = Vulcan_a.a(5185582762145203427L, 2431113837379548765L, MethodHandles.lookup().lookupClass()).a(114563417899394L);
        if (Vulcan_p() == null) {
            Vulcan_U(new int[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
