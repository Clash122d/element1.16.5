// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.gameprofile;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.UUID;

public class WrappedGameProfile
{
    private final UUID id;
    private final String name;
    private static String[] Vulcan_d;
    private static final long a;
    
    public WrappedGameProfile(final UUID id, final String name) {
        this.id = id;
        this.name = name;
    }
    
    public UUID Vulcan_b(final Object[] array) {
        return this.id;
    }
    
    public String Vulcan_s(final Object[] array) {
        return this.name;
    }
    
    public boolean Vulcan_G(final Object[] array) {
        final long l = WrappedGameProfile.a ^ (long)array[0] ^ 0x500B8065D651L;
        final String[] vulcan_o = Vulcan_o();
        boolean vulcan_Z = false;
        Label_0105: {
            Label_0059: {
                WrappedGameProfile wrappedGameProfile = null;
                Label_0051: {
                    try {
                        wrappedGameProfile = this;
                        if (vulcan_o != null) {
                            break Label_0059;
                        }
                        final UUID uuid = this.id;
                        if (uuid != null) {
                            break Label_0051;
                        }
                        break Label_0105;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final UUID uuid = this.id;
                        if (uuid == null) {
                            break Label_0105;
                        }
                        wrappedGameProfile = this;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    vulcan_Z = wrappedGameProfile.Vulcan_Z(new Object[] { this.name, l });
                    if (vulcan_o != null) {
                        return vulcan_Z;
                    }
                    if (vulcan_Z) {
                        break Label_0105;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            return vulcan_Z;
        }
        return vulcan_Z;
    }
    
    private boolean Vulcan_Z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/CharSequence;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.Vulcan_o:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_2        
        //    31: aload           5
        //    33: ifnonnull       47
        //    36: ifnull          134
        //    39: goto            46
        //    42: invokestatic    io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: aload_2        
        //    47: invokeinterface java/lang/CharSequence.length:()I
        //    52: dup            
        //    53: istore          6
        //    55: aload           5
        //    57: ifnonnull       135
        //    60: ifeq            134
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: iconst_0       
        //    71: istore          7
        //    73: iload           7
        //    75: iload           6
        //    77: if_icmpge       134
        //    80: aload_2        
        //    81: iload           7
        //    83: invokeinterface java/lang/CharSequence.charAt:(I)C
        //    88: invokestatic    java/lang/Character.isWhitespace:(C)Z
        //    91: aload           5
        //    93: lload_3        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: iflt            104
        //    99: ifnonnull       135
        //   102: aload           5
        //   104: ifnonnull       125
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: ifne            126
        //   117: goto            124
        //   120: invokestatic    io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: iconst_0       
        //   125: ireturn        
        //   126: iinc            7, 1
        //   129: aload           5
        //   131: ifnull          73
        //   134: iconst_1       
        //   135: ireturn        
        //    StackMapTable: 00 0F FF 00 2A 00 05 07 00 02 07 00 2E 07 00 3B 04 07 00 2F 00 01 07 00 1E 03 40 07 00 3B FF 00 12 00 06 07 00 02 07 00 2E 07 00 3B 04 07 00 2F 01 00 01 07 00 1E 03 FC 00 02 01 FF 00 1E 00 07 07 00 02 07 00 2E 07 00 3B 04 07 00 2F 01 01 00 02 01 07 00 2F 45 07 00 1E 43 01 45 07 00 1E 03 40 01 00 F9 00 07 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     39     42     46     Ljava/lang/RuntimeException;
        //  55     63     66     70     Ljava/lang/RuntimeException;
        //  80     107    110    114    Ljava/lang/RuntimeException;
        //  102    117    120    124    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0104:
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
    
    public static void Vulcan_V(final String[] vulcan_d) {
        WrappedGameProfile.Vulcan_d = vulcan_d;
    }
    
    public static String[] Vulcan_o() {
        return WrappedGameProfile.Vulcan_d;
    }
    
    static {
        a = Vulcan_a.a(9098876480144354368L, 6351481261892410378L, MethodHandles.lookup().lookupClass()).a(78106338199476L);
        if (Vulcan_o() != null) {
            Vulcan_V(new String[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
