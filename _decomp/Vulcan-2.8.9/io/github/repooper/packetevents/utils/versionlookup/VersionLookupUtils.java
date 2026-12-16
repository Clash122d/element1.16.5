// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.versionlookup.protocolsupport.ProtocolSupportVersionLookupUtils;
import io.github.repooper.packetevents.utils.versionlookup.viaversion.ViaVersionLookupUtils;
import org.bukkit.entity.Player;

public class VersionLookupUtils
{
    private static boolean Vulcan_P;
    private static final long a;
    
    public static boolean Vulcan_x(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          17251656627095
        //    23: lxor           
        //    24: lstore_3       
        //    25: dup2           
        //    26: ldc2_w          135896669219677
        //    29: lxor           
        //    30: lstore          5
        //    32: pop2           
        //    33: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.Vulcan_f:()Z
        //    36: istore          7
        //    38: lload           5
        //    40: iconst_1       
        //    41: anewarray       Ljava/lang/Object;
        //    44: dup_x2         
        //    45: dup_x2         
        //    46: pop            
        //    47: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    50: iconst_0       
        //    51: swap           
        //    52: aastore        
        //    53: invokestatic    io/github/repooper/packetevents/utils/versionlookup/viaversion/ViaVersionLookupUtils.Vulcan_i:([Ljava/lang/Object;)Z
        //    56: iload           7
        //    58: ifne            111
        //    61: ifne            110
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    70: athrow         
        //    71: lload_3        
        //    72: iconst_1       
        //    73: anewarray       Ljava/lang/Object;
        //    76: dup_x2         
        //    77: dup_x2         
        //    78: pop            
        //    79: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    82: iconst_0       
        //    83: swap           
        //    84: aastore        
        //    85: invokestatic    io/github/repooper/packetevents/utils/versionlookup/protocolsupport/ProtocolSupportVersionLookupUtils.Vulcan_f:([Ljava/lang/Object;)Z
        //    88: iload           7
        //    90: ifne            111
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: ifeq            114
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_1       
        //   111: goto            115
        //   114: iconst_0       
        //   115: ireturn        
        //    StackMapTable: 00 09 FF 00 43 00 05 07 00 2C 04 04 04 01 00 01 07 00 11 03 58 07 00 11 43 01 45 07 00 11 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  38     64     67     71     Ljava/lang/RuntimeException;
        //  61     93     96     100    Ljava/lang/RuntimeException;
        //  71     103    106    110    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0071:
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
    
    public static int Vulcan_E(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = VersionLookupUtils.a ^ (long)array[1];
        final long l = n ^ 0x4807F83E8696L;
        final long i = n ^ 0x18BDE4CB32A2L;
        final long j = n ^ 0x6C95BAA7AA68L;
        final boolean vulcan_f = Vulcan_f();
        Label_0148: {
            boolean vulcan_f2 = false;
            Label_0133: {
                Label_0086: {
                    boolean b;
                    try {
                        final int vulcan_i;
                        b = (vulcan_f2 = ((vulcan_i = (ViaVersionLookupUtils.Vulcan_i(new Object[] { j }) ? 1 : 0)) != 0));
                        if (vulcan_f) {
                            break Label_0133;
                        }
                        if (b) {
                            break Label_0086;
                        }
                        break Label_0086;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (b) {
                            return ViaVersionLookupUtils.Vulcan_V(new Object[] { l, player });
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                int vulcan_i = (vulcan_f2 = ProtocolSupportVersionLookupUtils.Vulcan_f(new Object[] { i })) ? 1 : 0;
                try {
                    if (vulcan_f) {
                        return vulcan_i;
                    }
                    if (vulcan_f2) {
                        break Label_0148;
                    }
                    return -1;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (vulcan_f2) {
                    return ProtocolSupportVersionLookupUtils.Vulcan_u(new Object[] { player });
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return -1;
    }
    
    public static void Vulcan_I(final boolean vulcan_P) {
        VersionLookupUtils.Vulcan_P = vulcan_P;
    }
    
    public static boolean Vulcan_v() {
        return VersionLookupUtils.Vulcan_P;
    }
    
    public static boolean Vulcan_f() {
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
        a = Vulcan_a.a(6482776473406593617L, 1528940279176800262L, MethodHandles.lookup().lookupClass()).a(28570231635604L);
        if (Vulcan_f()) {
            Vulcan_I(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
