// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.updatetime;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutUpdateTime extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private long worldAgeTicks;
    private long timeOfDayTicks;
    private static AbstractCheck[] Vulcan_b;
    private static final long b;
    
    public WrappedPacketOutUpdateTime(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutUpdateTime(final long worldAgeTicks, final long timeOfDayTicks) {
        final long n = WrappedPacketOutUpdateTime.b ^ 0x971041A415AL;
        Vulcan_I();
        this.worldAgeTicks = worldAgeTicks;
        this.timeOfDayTicks = timeOfDayTicks;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_a(new AbstractCheck[3]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutUpdateTime.packetConstructor = PacketTypeClasses$Play$Server.UPDATE_TIME.getConstructor(Long.TYPE, Long.TYPE, Boolean.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public long Vulcan_w(final Object[] array) {
        final long n = WrappedPacketOutUpdateTime.b ^ (long)array[0];
        final AbstractCheck[] vulcan_I = Vulcan_I();
        Label_0042: {
            try {
                final WrappedPacketOutUpdateTime wrappedPacketOutUpdateTime = this;
                if (vulcan_I == null) {
                    return wrappedPacketOutUpdateTime.worldAgeTicks;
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
        final WrappedPacketOutUpdateTime wrappedPacketOutUpdateTime = this;
        return wrappedPacketOutUpdateTime.worldAgeTicks;
    }
    
    public void Vulcan_d(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.Vulcan_I:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    34: astore          6
        //    36: aload_0        
        //    37: aload           6
        //    39: ifnull          81
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          73
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: lload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.writeLong:(IJ)V
        //    61: aload           6
        //    63: ifnonnull       85
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_0        
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: lload_2        
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.worldAgeTicks:J
        //    85: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 53 04 04 07 00 30 00 01 07 00 16 03 4D 07 00 16 03 43 07 00 16 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  55     74     77     81     Ljava/lang/RuntimeException;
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
    
    public long Vulcan_f(final Object[] array) {
        final long n = WrappedPacketOutUpdateTime.b ^ (long)array[0];
        final AbstractCheck[] vulcan_I = Vulcan_I();
        Label_0042: {
            try {
                final WrappedPacketOutUpdateTime wrappedPacketOutUpdateTime = this;
                if (vulcan_I == null) {
                    return wrappedPacketOutUpdateTime.timeOfDayTicks;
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
                    return this.readLong(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutUpdateTime wrappedPacketOutUpdateTime = this;
        return wrappedPacketOutUpdateTime.timeOfDayTicks;
    }
    
    public void Vulcan_Q(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.Vulcan_I:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    34: astore          6
        //    36: aload_0        
        //    37: aload           6
        //    39: ifnull          81
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          73
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_1       
        //    57: lload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.writeLong:(IJ)V
        //    61: aload           6
        //    63: ifnonnull       85
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_0        
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: lload_2        
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/updatetime/WrappedPacketOutUpdateTime.timeOfDayTicks:J
        //    85: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 53 04 04 07 00 30 00 01 07 00 16 03 4D 07 00 16 03 43 07 00 16 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  55     74     77     81     Ljava/lang/RuntimeException;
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
        final long n = WrappedPacketOutUpdateTime.b ^ 0xD1565F7F6AFL;
        final long l = n ^ 0x3E41F5BB9634L;
        final long i = n ^ 0x1ADE78AF739AL;
        final AbstractCheck[] vulcan_I = Vulcan_I();
        final Object instance = WrappedPacketOutUpdateTime.packetConstructor.newInstance(this.Vulcan_w(new Object[] { i }), this.Vulcan_f(new Object[] { l }), true);
        if (vulcan_I == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_a(final AbstractCheck[] vulcan_b) {
        WrappedPacketOutUpdateTime.Vulcan_b = vulcan_b;
    }
    
    public static AbstractCheck[] Vulcan_I() {
        return WrappedPacketOutUpdateTime.Vulcan_b;
    }
    
    static {
        b = Vulcan_a.a(-6553044865294480904L, -3502526542840151867L, MethodHandles.lookup().lookupClass()).a(157916421966381L);
        if (Vulcan_I() == null) {
            Vulcan_a(new AbstractCheck[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
