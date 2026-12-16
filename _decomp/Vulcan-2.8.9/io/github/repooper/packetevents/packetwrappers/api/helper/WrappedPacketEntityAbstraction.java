// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.api.helper;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_sl;
import io.github.repooper.packetevents.PacketEvents;
import ac.vulcan.anticheat.Vulcan_Qh;
import org.bukkit.World;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public abstract class WrappedPacketEntityAbstraction extends WrappedPacket
{
    private final int entityIDFieldIndex;
    protected Entity entity;
    protected int entityID;
    private static String[] Vulcan_x;
    private static final long b;
    
    public WrappedPacketEntityAbstraction(final NMSPacket nmsPacket, final int entityIDFieldIndex) {
        super(nmsPacket);
        this.entityID = -1;
        this.entityIDFieldIndex = entityIDFieldIndex;
    }
    
    public WrappedPacketEntityAbstraction(final NMSPacket nmsPacket) {
        final long n = WrappedPacketEntityAbstraction.b ^ 0x2B0584F065B8L;
        Vulcan_E();
        super(nmsPacket);
        this.entityID = -1;
        try {
            this.entityIDFieldIndex = 0;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_D(new String[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketEntityAbstraction(final int entityIDFieldIndex) {
        this.entityID = -1;
        this.entityIDFieldIndex = entityIDFieldIndex;
    }
    
    public WrappedPacketEntityAbstraction() {
        this.entityID = -1;
        this.entityIDFieldIndex = 0;
    }
    
    public int Vulcan_M(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.Vulcan_E:()[Ljava/lang/String;
        //    15: astore          4
        //    17: aload_0        
        //    18: getfield        io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.entityID:I
        //    21: aload           4
        //    23: ifnonnull       74
        //    26: iconst_m1      
        //    27: if_icmpne       63
        //    30: goto            37
        //    33: invokestatic    io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    36: athrow         
        //    37: aload_0        
        //    38: aload           4
        //    40: ifnonnull       76
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    49: athrow         
        //    50: getfield        io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    53: ifnonnull       75
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: aload_0        
        //    64: getfield        io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.entityID:I
        //    67: goto            74
        //    70: invokestatic    io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: ireturn        
        //    75: aload_0        
        //    76: aload_0        
        //    77: aload_0        
        //    78: getfield        io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.entityIDFieldIndex:I
        //    81: invokevirtual   io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.readInt:(I)I
        //    84: dup_x1         
        //    85: putfield        io/github/repooper/packetevents/packetwrappers/api/helper/WrappedPacketEntityAbstraction.entityID:I
        //    88: ireturn        
        //    StackMapTable: 00 0A FF 00 21 00 04 07 00 02 07 00 42 04 07 00 30 00 01 07 00 19 03 48 07 00 19 43 07 00 02 48 07 00 19 03 46 07 00 19 43 01 00 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  17     30     33     37     Ljava/lang/RuntimeException;
        //  26     43     46     50     Ljava/lang/RuntimeException;
        //  37     56     59     63     Ljava/lang/RuntimeException;
        //  50     67     70     74     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0037:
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
    
    public void Vulcan_p(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final String[] vulcan_E = Vulcan_E();
        Label_0096: {
            WrappedPacketEntityAbstraction wrappedPacketEntityAbstraction = null;
            Label_0092: {
                Label_0091: {
                    Label_0046: {
                        try {
                            wrappedPacketEntityAbstraction = this;
                            if (vulcan_E != null) {
                                break Label_0092;
                            }
                            final NMSPacket nmsPacket = this.packet;
                            if (nmsPacket != null) {
                                break Label_0046;
                            }
                            break Label_0091;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final NMSPacket nmsPacket = this.packet;
                            if (nmsPacket == null) {
                                break Label_0091;
                            }
                            this.writeInt(this.entityIDFieldIndex, this.entityID = intValue);
                            if (longValue < 0L) {
                                return;
                            }
                            if (vulcan_E == null) {
                                break Label_0096;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    int vulcan_K = AbstractCheck.Vulcan_K();
                    AbstractCheck.Vulcan_y(++vulcan_K);
                }
                wrappedPacketEntityAbstraction = this;
            }
            wrappedPacketEntityAbstraction.entityID = intValue;
        }
        this.entity = null;
    }
    
    @Vulcan_Qh
    public Entity Vulcan_l(long n, @Vulcan_Qh final World world) {
        final long n2;
        n = (n2 = (WrappedPacketEntityAbstraction.b ^ n));
        final long n3 = n2 ^ 0x5D2DC5C6CF6AL;
        final long n4 = n2 ^ 0x69C8EADE9EACL;
        final String[] vulcan_E = Vulcan_E();
        Label_0046: {
            Entity entity;
            try {
                final Entity entity2;
                entity = (entity2 = this.entity);
                if (vulcan_E != null) {
                    return entity2;
                }
                if (entity != null) {
                    break Label_0046;
                }
                return PacketEvents.Vulcan_g().Vulcan_m().Vulcan_E(world, this.Vulcan_M(new Object[] { n3 }), n4);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (entity != null) {
                    return this.entity;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return PacketEvents.Vulcan_g().Vulcan_m().Vulcan_E(world, this.Vulcan_M(new Object[] { n3 }), n4);
    }
    
    @Vulcan_Qh
    public Entity Vulcan_T(final Object[] array) {
        final long n = WrappedPacketEntityAbstraction.b ^ (long)array[0];
        final long n2 = n ^ 0x5129F7D67BBAL;
        final long n3 = n ^ 0x4D115E19ABEBL;
        final String[] vulcan_E = Vulcan_E();
        Label_0058: {
            Entity entity;
            try {
                final Entity entity2;
                entity = (entity2 = this.entity);
                if (vulcan_E != null) {
                    return entity2;
                }
                if (entity != null) {
                    break Label_0058;
                }
                return PacketEvents.Vulcan_g().Vulcan_m().Vulcan_E(new Object[] { this.Vulcan_M(new Object[] { n3 }), n2 });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (entity != null) {
                    return this.entity;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return PacketEvents.Vulcan_g().Vulcan_m().Vulcan_E(new Object[] { this.Vulcan_M(new Object[] { n3 }), n2 });
    }
    
    public void Vulcan_W(@Vulcan_sl final Entity entity, final int n, final long n2) {
        this.Vulcan_p(new Object[] { entity.getEntityId(), ((long)n << 32 | n2 << 32 >>> 32) ^ WrappedPacketEntityAbstraction.b ^ 0x1896E7108A30L });
        this.entity = entity;
    }
    
    public static void Vulcan_D(final String[] vulcan_x) {
        WrappedPacketEntityAbstraction.Vulcan_x = vulcan_x;
    }
    
    public static String[] Vulcan_E() {
        return WrappedPacketEntityAbstraction.Vulcan_x;
    }
    
    static {
        b = Vulcan_a.a(1016720809736209874L, -5985228905535049962L, MethodHandles.lookup().lookupClass()).a(38020191080748L);
        if (Vulcan_E() != null) {
            Vulcan_D(new String[5]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
