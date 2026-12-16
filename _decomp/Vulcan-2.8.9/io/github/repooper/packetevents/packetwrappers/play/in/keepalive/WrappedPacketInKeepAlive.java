// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.keepalive;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInKeepAlive extends WrappedPacket
{
    private static boolean integerPresentInIndex0;
    private static int Vulcan_k;
    private static final long b;
    
    public WrappedPacketInKeepAlive(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        final int vulcan_B = Vulcan_B();
        final Class keep_ALIVE = PacketTypeClasses$Play$Client.KEEP_ALIVE;
        final int n = vulcan_B;
        boolean integerPresentInIndex0 = false;
        Label_0085: {
            try {
                if (Reflection.Vulcan_Y(new Object[] { keep_ALIVE, Integer.TYPE, 0, l }) != null) {
                    integerPresentInIndex0 = true;
                    break Label_0085;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            integerPresentInIndex0 = false;
        }
        WrappedPacketInKeepAlive.integerPresentInIndex0 = integerPresentInIndex0;
        final int n2 = n;
        if (longValue > 0L) {
            if (n2 == 0) {
                return;
            }
            AbstractCheck.Vulcan_K();
        }
        int n3 = n2;
        AbstractCheck.Vulcan_y(++n3);
    }
    
    public long Vulcan_E(final Object[] array) {
        final long n = WrappedPacketInKeepAlive.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        Label_0041: {
            boolean b;
            try {
                final int n2;
                b = ((n2 = (WrappedPacketInKeepAlive.integerPresentInIndex0 ? 1 : 0)) != 0);
                if (vulcan_n == 0) {
                    return n2;
                }
                if (!b) {
                    break Label_0041;
                }
                break Label_0041;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return this.readLong(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this.readInt(0);
    }
    
    public void Vulcan_n(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.Vulcan_n:()I
        //    34: istore          6
        //    36: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.integerPresentInIndex0:Z
        //    39: iload           6
        //    41: ifeq            91
        //    44: ifne            79
        //    47: goto            54
        //    50: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: aload_0        
        //    55: iconst_0       
        //    56: lload_2        
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.writeLong:(IJ)V
        //    60: iload           6
        //    62: lload           4
        //    64: lconst_0       
        //    65: lcmp           
        //    66: ifle            163
        //    69: ifne            160
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    78: athrow         
        //    79: lload_2        
        //    80: ldc2_w          2147483647
        //    83: lcmp           
        //    84: goto            91
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: iload           6
        //    93: ifeq            146
        //    96: ifle            122
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: ldc2_w          2147483647
        //   109: lstore_2       
        //   110: lload           4
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            122
        //   117: iload           6
        //   119: ifne            153
        //   122: lload_2        
        //   123: iload           6
        //   125: ifeq            152
        //   128: goto            135
        //   131: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: ldc2_w          -2147483648
        //   138: lcmp           
        //   139: goto            146
        //   142: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: ifge            153
        //   149: ldc2_w          -2147483648
        //   152: lstore_2       
        //   153: aload_0        
        //   154: iconst_0       
        //   155: lload_2        
        //   156: l2i            
        //   157: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.writeInt:(II)V
        //   160: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   163: lload           4
        //   165: lconst_0       
        //   166: lcmp           
        //   167: iflt            178
        //   170: ifne            188
        //   173: iinc            6, 1
        //   176: iload           6
        //   178: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.Vulcan_c:(I)V
        //   181: goto            188
        //   184: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/keepalive/WrappedPacketInKeepAlive.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: return         
        //    StackMapTable: 00 14 FF 00 32 00 05 07 00 02 07 00 3B 04 04 01 00 01 07 00 13 03 54 07 00 13 03 47 07 00 13 43 01 4A 07 00 13 03 0F 48 07 00 13 43 04 46 07 00 13 43 01 45 04 00 06 42 01 4E 01 45 07 00 13 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     47     50     54     Ljava/lang/RuntimeException;
        //  44     72     75     79     Ljava/lang/RuntimeException;
        //  54     84     87     91     Ljava/lang/RuntimeException;
        //  91     99     102    106    Ljava/lang/RuntimeException;
        //  110    128    131    135    Ljava/lang/RuntimeException;
        //  122    139    142    146    Ljava/lang/RuntimeException;
        //  160    181    184    188    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0054:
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
    
    public static void Vulcan_c(final int vulcan_k) {
        WrappedPacketInKeepAlive.Vulcan_k = vulcan_k;
    }
    
    public static int Vulcan_B() {
        return WrappedPacketInKeepAlive.Vulcan_k;
    }
    
    public static int Vulcan_n() {
        final int vulcan_B = Vulcan_B();
        try {
            if (vulcan_B == 0) {
                return 126;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(2960704219452175890L, -1563419907792924272L, MethodHandles.lookup().lookupClass()).a(256914887327216L);
        if (Vulcan_B() != 0) {
            Vulcan_c(77);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
