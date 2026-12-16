// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.abilities;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInAbilities extends WrappedPacket
{
    private static boolean v_1_16_Mode;
    private static boolean Vulcan_i;
    private static final long b;
    
    public WrappedPacketInAbilities(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        final boolean vulcan_S = Vulcan_S();
        boolean v_1_16_Mode = false;
        Label_0081: {
            try {
                if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.ABILITIES, Boolean.TYPE, 1, l }) == null) {
                    v_1_16_Mode = true;
                    break Label_0081;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            v_1_16_Mode = false;
        }
        WrappedPacketInAbilities.v_1_16_Mode = v_1_16_Mode;
        int vulcan_U;
        final int n = vulcan_U = (vulcan_S ? 1 : 0);
        if (longValue > 0L) {
            if (n == 0) {
                return;
            }
            vulcan_U = AbstractCheck.Vulcan_U();
        }
        int n2 = vulcan_U;
        AbstractCheck.Vulcan_y(++n2);
    }
    
    public boolean Vulcan_B(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        final boolean vulcan_Q = Vulcan_Q();
        int v_1_16_Mode = 0;
        Label_0046: {
            try {
                v_1_16_Mode = (WrappedPacketInAbilities.v_1_16_Mode ? 1 : 0);
                if (!vulcan_Q) {
                    return this.readBoolean(v_1_16_Mode);
                }
                if (v_1_16_Mode == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readBoolean(v_1_16_Mode);
        }
        return this.readBoolean(v_1_16_Mode);
    }
    
    public void Vulcan_D(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.Vulcan_Q:()Z
        //    32: istore          5
        //    34: aload_0        
        //    35: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.v_1_16_Mode:Z
        //    38: iload           5
        //    40: ifeq            54
        //    43: ifeq            57
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: iconst_0       
        //    54: goto            58
        //    57: iconst_1       
        //    58: iload           4
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.writeBoolean:(IZ)V
        //    63: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //    66: lload_2        
        //    67: lconst_0       
        //    68: lcmp           
        //    69: iflt            77
        //    72: ifeq            99
        //    75: iload           5
        //    77: ifeq            95
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: iconst_0       
        //    88: goto            96
        //    91: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: iconst_1       
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.Vulcan_f:(Z)V
        //    99: return         
        //    StackMapTable: 00 0C FF 00 31 00 05 07 00 02 07 00 3C 04 01 01 00 01 07 00 12 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 3C 04 01 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 3C 04 01 01 00 02 07 00 02 01 52 01 45 07 00 12 03 43 07 00 12 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  58     80     83     87     Ljava/lang/RuntimeException;
        //  75     91     91     95     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0077:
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
    
    public Optional Vulcan_s(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        final boolean vulcan_S = Vulcan_S();
        Label_0041: {
            boolean b;
            try {
                final boolean b2;
                b = (b2 = WrappedPacketInAbilities.v_1_16_Mode);
                if (vulcan_S) {
                    return Optional.of(b2);
                }
                if (b) {
                    break Label_0041;
                }
                break Label_0041;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return Optional.empty();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        boolean b2 = this.readBoolean(0);
        return Optional.of(b2);
    }
    
    public void Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = WrappedPacketInAbilities.b ^ longValue;
        try {
            if (!WrappedPacketInAbilities.v_1_16_Mode) {
                this.writeBoolean(0, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Optional Vulcan_M(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        final boolean vulcan_S = Vulcan_S();
        Label_0041: {
            boolean b;
            try {
                final boolean b2;
                b = (b2 = WrappedPacketInAbilities.v_1_16_Mode);
                if (vulcan_S) {
                    return Optional.of(b2);
                }
                if (b) {
                    break Label_0041;
                }
                break Label_0041;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return Optional.empty();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        boolean b2 = this.readBoolean(2);
        return Optional.of(b2);
    }
    
    public void Vulcan_T(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = WrappedPacketInAbilities.b ^ (long)array[1];
        try {
            if (!WrappedPacketInAbilities.v_1_16_Mode) {
                this.writeBoolean(2, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Optional Vulcan_i(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        final boolean vulcan_S = Vulcan_S();
        Label_0041: {
            boolean b;
            try {
                final boolean b2;
                b = (b2 = WrappedPacketInAbilities.v_1_16_Mode);
                if (vulcan_S) {
                    return Optional.of(b2);
                }
                if (b) {
                    break Label_0041;
                }
                break Label_0041;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return Optional.empty();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        boolean b2 = this.readBoolean(3);
        return Optional.of(b2);
    }
    
    public void Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = WrappedPacketInAbilities.b ^ longValue;
        try {
            if (!WrappedPacketInAbilities.v_1_16_Mode) {
                this.writeBoolean(3, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Optional Vulcan_f(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        try {
            if (WrappedPacketInAbilities.v_1_16_Mode) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return Optional.of(this.readFloat(0));
    }
    
    public void Vulcan_j(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = WrappedPacketInAbilities.b ^ longValue;
        try {
            if (!WrappedPacketInAbilities.v_1_16_Mode) {
                this.writeFloat(0, floatValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Optional Vulcan_p(final Object[] array) {
        final long n = WrappedPacketInAbilities.b ^ (long)array[0];
        try {
            if (WrappedPacketInAbilities.v_1_16_Mode) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return Optional.of(this.readFloat(1));
    }
    
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = WrappedPacketInAbilities.b ^ longValue;
        try {
            if (!WrappedPacketInAbilities.v_1_16_Mode) {
                this.writeFloat(1, floatValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public static void Vulcan_f(final boolean vulcan_i) {
        WrappedPacketInAbilities.Vulcan_i = vulcan_i;
    }
    
    public static boolean Vulcan_Q() {
        return WrappedPacketInAbilities.Vulcan_i;
    }
    
    public static boolean Vulcan_S() {
        final boolean vulcan_Q = Vulcan_Q();
        try {
            if (!vulcan_Q) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        b = Vulcan_a.a(-6933206799160774997L, -387154621445784195L, MethodHandles.lookup().lookupClass()).a(140051469138092L);
        if (Vulcan_S()) {
            Vulcan_f(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
