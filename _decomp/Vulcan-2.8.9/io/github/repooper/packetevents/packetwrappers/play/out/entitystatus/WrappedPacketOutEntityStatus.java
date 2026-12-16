// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entitystatus;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityStatus extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private byte status;
    private static AbstractCheck[] Vulcan_S;
    private static final long c;
    
    public WrappedPacketOutEntityStatus(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntityStatus(final Entity entity, final byte status) {
        final long n = WrappedPacketOutEntityStatus.c ^ 0x34EC1397982FL;
        Vulcan_h();
        try {
            this.entityID = entity.getEntityId();
            this.entity = entity;
            this.status = status;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_Z(new AbstractCheck[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    public WrappedPacketOutEntityStatus(final int entityID, final byte status) {
        this.entityID = entityID;
        this.status = status;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_h = Vulcan_h();
        WrappedPacketOutEntityStatus.v_1_17 = WrappedPacketOutEntityStatus.version.Vulcan_i(ServerVersion.v_1_17);
        final AbstractCheck[] array2 = vulcan_h;
        try {
            Label_0090: {
                AbstractCheck[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue < 0L) {
                            break Label_0090;
                        }
                        if (array3 != null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutEntityStatus.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutEntityStatus.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutEntityStatus.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_STATUS.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array3 != null) {
                            WrappedPacketOutEntityStatus.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_STATUS.getConstructor((Class[])new Class[0]);
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    public byte Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutEntityStatus.c ^ (long)array[0];
        final AbstractCheck[] vulcan_h = Vulcan_h();
        Label_0042: {
            try {
                final WrappedPacketOutEntityStatus wrappedPacketOutEntityStatus = this;
                if (vulcan_h != null) {
                    return wrappedPacketOutEntityStatus.status;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readByte(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityStatus wrappedPacketOutEntityStatus = this;
        return wrappedPacketOutEntityStatus.status;
    }
    
    public void Vulcan_r(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.Vulcan_h:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.writeByte:(IB)V
        //    58: aload           5
        //    60: ifnull          82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitystatus/WrappedPacketOutEntityStatus.status:B
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 5C 01 04 07 00 3D 00 01 07 00 18 03 4D 07 00 18 03 43 07 00 18 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
        final long n = WrappedPacketOutEntityStatus.c ^ 0x158DE2CEB642L;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x42E6DDD11BD0L;
        final long j = n ^ 0x6E89230B549EL;
        final long k = n ^ 0x31AD0C44CDAL;
        final AbstractCheck[] vulcan_h = Vulcan_h();
        Object o = null;
        Label_0152: {
            if (WrappedPacketOutEntityStatus.v_1_17) {
                o = WrappedPacketOutEntityStatus.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0, 0 } }) }));
                if (vulcan_h == null) {
                    break Label_0152;
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            o = WrappedPacketOutEntityStatus.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutEntityStatus wrappedPacketOutEntityStatus = new WrappedPacketOutEntityStatus(new NMSPacket(o));
        wrappedPacketOutEntityStatus.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { i }), l });
        wrappedPacketOutEntityStatus.Vulcan_r(new Object[] { this.Vulcan_t(new Object[] { k }), j });
        return o;
    }
    
    public static void Vulcan_Z(final AbstractCheck[] vulcan_S) {
        WrappedPacketOutEntityStatus.Vulcan_S = vulcan_S;
    }
    
    public static AbstractCheck[] Vulcan_h() {
        return WrappedPacketOutEntityStatus.Vulcan_S;
    }
    
    static {
        c = Vulcan_a.a(-2774463968319945689L, -4040583730176134596L, MethodHandles.lookup().lookupClass()).a(77747534951185L);
        if (Vulcan_h() != null) {
            Vulcan_Z(new AbstractCheck[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
