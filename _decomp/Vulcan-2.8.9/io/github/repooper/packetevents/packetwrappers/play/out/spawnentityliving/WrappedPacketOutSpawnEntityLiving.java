// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.spawnentityliving;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import java.util.Optional;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.util.UUID;
import org.bukkit.entity.EntityType;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutSpawnEntityLiving extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static final byte[] byteBufAllocation;
    private static final float ROTATION_FACTOR = 0.7111111f;
    private static final double VELOCITY_FACTOR = 8000.0;
    private static boolean v_1_9;
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private Vector3d position;
    private Vector3d velocity;
    private EntityType entityType;
    private UUID uuid;
    private float yaw;
    private float pitch;
    private float headPitch;
    private static String[] Vulcan_p;
    private static final long c;
    
    public WrappedPacketOutSpawnEntityLiving(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutSpawnEntityLiving(final Entity entity, final UUID uuid, final EntityType entityType, final Vector3d position, final Vector3d velocity, final float yaw, final float pitch, final float headPitch) {
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ 0x735BD4E4C817L ^ 0x36F4BA3AE137L;
        final int n2 = (int)(n >>> 32);
        final long n3 = n << 32 >>> 32;
        this.Vulcan_W(entity, n2, n3);
        this.uuid = uuid;
        this.entityType = entityType;
        this.position = position;
        this.velocity = velocity;
        this.yaw = yaw;
        this.pitch = pitch;
        this.headPitch = headPitch;
    }
    
    public WrappedPacketOutSpawnEntityLiving(final int i, final UUID uuid, final EntityType entityType, final Vector3d position, final Vector3d velocity, final float yaw, final float pitch, final float headPitch) {
        final long l = WrappedPacketOutSpawnEntityLiving.c ^ 0x191973767B9L ^ 0x2BECE2EE7938L;
        this.Vulcan_p(new Object[] { i, l });
        this.uuid = uuid;
        Vulcan_g();
        this.entityType = entityType;
        this.position = position;
        try {
            this.velocity = velocity;
            this.yaw = yaw;
            this.pitch = pitch;
            this.headPitch = headPitch;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_o(new String[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] vulcan_g = Vulcan_g();
        try {
            Label_0102: {
                String[] array2 = null;
                Label_0065: {
                    try {
                        WrappedPacketOutSpawnEntityLiving.v_1_9 = WrappedPacketOutSpawnEntityLiving.version.Vulcan_i(ServerVersion.v_1_9);
                        WrappedPacketOutSpawnEntityLiving.v_1_17 = WrappedPacketOutSpawnEntityLiving.version.Vulcan_i(ServerVersion.v_1_17);
                        array2 = vulcan_g;
                        if (longValue < 0L) {
                            break Label_0102;
                        }
                        if (array2 != null) {
                            break Label_0102;
                        }
                        final boolean b = WrappedPacketOutSpawnEntityLiving.v_1_17;
                        if (b) {
                            break Label_0065;
                        }
                        break Label_0102;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutSpawnEntityLiving.v_1_17;
                        if (!b) {
                            break Label_0102;
                        }
                        WrappedPacketOutSpawnEntityLiving.packetConstructor = PacketTypeClasses$Play$Server.SPAWN_ENTITY_LIVING.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array2 != null) {
                            WrappedPacketOutSpawnEntityLiving.packetConstructor = PacketTypeClasses$Play$Server.SPAWN_ENTITY_LIVING.getConstructor((Class[])new Class[0]);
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
    
    public Optional Vulcan_H(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    26: ifeq            78
        //    29: aload_0        
        //    30: aload           4
        //    32: ifnonnull       71
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          70
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: ldc             Ljava/util/UUID;.class
        //    59: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    62: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    65: areturn        
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.uuid:Ljava/util/UUID;
        //    74: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    77: areturn        
        //    78: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    81: areturn        
        //    StackMapTable: 00 08 FF 00 26 00 04 07 00 02 07 00 90 04 07 00 71 00 01 07 00 46 43 07 00 02 48 07 00 46 03 4A 07 00 46 03 40 07 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     48     51     55     Ljava/lang/RuntimeException;
        //  42     66     66     70     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_V(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/UUID;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    29: astore          5
        //    31: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    34: ifeq            101
        //    37: aload_0        
        //    38: aload           5
        //    40: ifnonnull       96
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: lload_2        
        //    51: lconst_0       
        //    52: lcmp           
        //    53: ifle            89
        //    56: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    59: ifnull          88
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: aload_0        
        //    70: iconst_0       
        //    71: aload           4
        //    73: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeObject:(ILjava/lang/Object;)V
        //    76: aload           5
        //    78: ifnull          101
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: aload_0        
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload           4
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.uuid:Ljava/util/UUID;
        //   101: return         
        //    StackMapTable: 00 0A FF 00 2E 00 05 07 00 02 07 00 90 04 07 00 6C 07 00 71 00 01 07 00 46 43 07 00 02 4E 07 00 46 03 4E 07 00 46 03 40 07 00 02 42 07 00 46 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     62     65     69     Ljava/lang/RuntimeException;
        //  50     81     84     88     Ljava/lang/RuntimeException;
        //  69     89     92     96     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0050:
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
    
    public EntityType Vulcan_J(final Object[] array) {
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ (long)array[0];
        final String[] vulcan_g = Vulcan_g();
        Label_0055: {
            try {
                final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
                if (vulcan_g != null) {
                    return wrappedPacketOutSpawnEntityLiving.entityType;
                }
                if (this.packet == null) {
                    break Label_0055;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            return EntityType.fromId(this.readInt(1));
        }
        final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
        return wrappedPacketOutSpawnEntityLiving.entityType;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/entity/EntityType;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnonnull       78
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          70
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_1       
        //    51: aload_2        
        //    52: invokevirtual   org/bukkit/entity/EntityType.getTypeId:()S
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //    58: aload           5
        //    60: ifnull          82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.entityType:Lorg/bukkit/entity/EntityType;
        //    82: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 90 07 00 6E 04 07 00 71 00 01 07 00 46 03 50 07 00 46 03 43 07 00 46 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     63     66     70     Ljava/lang/RuntimeException;
        //  49     71     74     78     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    public Vector3d Vulcan_X(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       157
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          156
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    45: aload           4
        //    47: ifnonnull       79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifne            121
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_2       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: i2d            
        //    80: ldc2_w          32.0
        //    83: ddiv           
        //    84: dstore          5
        //    86: aload_0        
        //    87: iconst_3       
        //    88: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //    91: i2d            
        //    92: ldc2_w          32.0
        //    95: ddiv           
        //    96: dstore          7
        //    98: aload_0        
        //    99: iconst_4       
        //   100: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //   103: i2d            
        //   104: ldc2_w          32.0
        //   107: ddiv           
        //   108: dstore          9
        //   110: lload_2        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: iflt            135
        //   116: aload           4
        //   118: ifnull          142
        //   121: aload_0        
        //   122: iconst_0       
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readDouble:(I)D
        //   126: dstore          5
        //   128: aload_0        
        //   129: iconst_1       
        //   130: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readDouble:(I)D
        //   133: dstore          7
        //   135: aload_0        
        //   136: iconst_2       
        //   137: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readDouble:(I)D
        //   140: dstore          9
        //   142: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   145: dup            
        //   146: dload           5
        //   148: dload           7
        //   150: dload           9
        //   152: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   155: areturn        
        //   156: aload_0        
        //   157: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   160: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 90 04 07 00 71 00 01 07 00 46 03 4A 07 00 46 43 01 45 07 00 46 03 47 07 00 46 43 01 29 FD 00 0D 03 03 FC 00 06 03 F8 00 0D 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  57     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_T(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          23162364405447
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnonnull       269
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          261
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: lload_2        
        //    60: lconst_0       
        //    61: lcmp           
        //    62: iflt            249
        //    65: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    68: ifne            219
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_2       
        //    80: aload           4
        //    82: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    85: ldc2_w          32.0
        //    88: dmul           
        //    89: lload           5
        //    91: dup2_x2        
        //    92: pop2           
        //    93: iconst_2       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x2         
        //    98: dup_x2         
        //    99: pop            
        //   100: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   103: iconst_1       
        //   104: swap           
        //   105: aastore        
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   112: iconst_0       
        //   113: swap           
        //   114: aastore        
        //   115: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   118: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   121: aload_0        
        //   122: iconst_3       
        //   123: aload           4
        //   125: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   128: ldc2_w          32.0
        //   131: dmul           
        //   132: lload           5
        //   134: dup2_x2        
        //   135: pop2           
        //   136: iconst_2       
        //   137: anewarray       Ljava/lang/Object;
        //   140: dup_x2         
        //   141: dup_x2         
        //   142: pop            
        //   143: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   146: iconst_1       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x2         
        //   150: dup_x2         
        //   151: pop            
        //   152: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   155: iconst_0       
        //   156: swap           
        //   157: aastore        
        //   158: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   161: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   164: aload_0        
        //   165: iconst_4       
        //   166: aload           4
        //   168: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   171: ldc2_w          32.0
        //   174: dmul           
        //   175: lload           5
        //   177: dup2_x2        
        //   178: pop2           
        //   179: iconst_2       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x2         
        //   184: dup_x2         
        //   185: pop            
        //   186: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   189: iconst_1       
        //   190: swap           
        //   191: aastore        
        //   192: dup_x2         
        //   193: dup_x2         
        //   194: pop            
        //   195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   198: iconst_0       
        //   199: swap           
        //   200: aastore        
        //   201: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   204: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   207: aload           7
        //   209: ifnull          274
        //   212: goto            219
        //   215: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   218: athrow         
        //   219: aload_0        
        //   220: iconst_0       
        //   221: aload           4
        //   223: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   226: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeDouble:(ID)V
        //   229: aload_0        
        //   230: iconst_1       
        //   231: aload           4
        //   233: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   236: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeDouble:(ID)V
        //   239: aload_0        
        //   240: iconst_2       
        //   241: aload           4
        //   243: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   246: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeDouble:(ID)V
        //   249: aload           7
        //   251: ifnull          274
        //   254: goto            261
        //   257: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: aload_0        
        //   262: goto            269
        //   265: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   268: athrow         
        //   269: aload           4
        //   271: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   274: return         
        //    StackMapTable: 00 0C FF 00 37 00 06 07 00 02 07 00 90 04 07 00 70 04 07 00 71 00 01 07 00 46 03 4E 07 00 46 03 F7 00 88 07 00 46 03 1D 47 07 00 46 03 43 07 00 46 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     71     74     78     Ljava/lang/RuntimeException;
        //  59     212    215    219    Ljava/lang/RuntimeException;
        //  78     254    257    261    Ljava/lang/RuntimeException;
        //  219    262    265    269    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0059:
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
    
    public Vector3d Vulcan_G(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       159
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          158
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    45: aload           4
        //    47: ifnonnull       113
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifne            101
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_5       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //    72: istore          5
        //    74: aload_0        
        //    75: bipush          6
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //    80: istore          6
        //    82: aload_0        
        //    83: bipush          7
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //    88: lload_2        
        //    89: lconst_0       
        //    90: lcmp           
        //    91: iflt            106
        //    94: istore          7
        //    96: aload           4
        //    98: ifnull          129
        //   101: aload_0        
        //   102: iconst_2       
        //   103: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //   106: goto            113
        //   109: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   112: athrow         
        //   113: istore          5
        //   115: aload_0        
        //   116: iconst_3       
        //   117: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //   120: istore          6
        //   122: aload_0        
        //   123: iconst_4       
        //   124: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.readInt:(I)I
        //   127: istore          7
        //   129: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   132: dup            
        //   133: iload           5
        //   135: i2d            
        //   136: ldc2_w          8000.0
        //   139: ddiv           
        //   140: iload           6
        //   142: i2d            
        //   143: ldc2_w          8000.0
        //   146: ddiv           
        //   147: iload           7
        //   149: i2d            
        //   150: ldc2_w          8000.0
        //   153: ddiv           
        //   154: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   157: areturn        
        //   158: aload_0        
        //   159: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.velocity:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   162: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 90 04 07 00 71 00 01 07 00 46 03 4A 07 00 46 43 01 45 07 00 46 03 21 44 01 42 07 00 46 43 01 FE 00 0F 01 01 01 F8 00 1C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  96     106    109    113    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: aload           5
        //    34: ifnonnull       186
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          178
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload           4
        //    52: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    55: ldc2_w          8000.0
        //    58: dmul           
        //    59: d2i            
        //    60: istore          6
        //    62: aload           4
        //    64: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    67: ldc2_w          8000.0
        //    70: dmul           
        //    71: d2i            
        //    72: istore          7
        //    74: aload           4
        //    76: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    79: ldc2_w          8000.0
        //    82: dmul           
        //    83: d2i            
        //    84: istore          8
        //    86: aload           5
        //    88: ifnonnull       166
        //    91: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.v_1_9:Z
        //    94: ifne            145
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: aload_0        
        //   105: iconst_5       
        //   106: iload           6
        //   108: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   111: aload_0        
        //   112: bipush          6
        //   114: iload           7
        //   116: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   119: aload_0        
        //   120: bipush          7
        //   122: iload           8
        //   124: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   127: aload           5
        //   129: lload_2        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            175
        //   135: ifnull          173
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: aload_0        
        //   146: iconst_2       
        //   147: iload           6
        //   149: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   152: aload_0        
        //   153: iconst_3       
        //   154: iload           7
        //   156: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   159: goto            166
        //   162: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   165: athrow         
        //   166: aload_0        
        //   167: iconst_4       
        //   168: iload           8
        //   170: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeInt:(II)V
        //   173: aload           5
        //   175: ifnull          191
        //   178: aload_0        
        //   179: goto            186
        //   182: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   185: athrow         
        //   186: aload           4
        //   188: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.velocity:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   191: return         
        //    StackMapTable: 00 0E FF 00 2E 00 05 07 00 02 07 00 90 04 07 00 70 07 00 71 00 01 07 00 46 03 FF 00 31 00 08 07 00 02 07 00 90 04 07 00 70 07 00 71 01 01 01 00 01 07 00 46 03 64 07 00 46 03 50 07 00 46 03 06 41 07 00 71 F8 00 02 43 07 00 46 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  86     97     100    104    Ljava/lang/RuntimeException;
        //  91     138    141    145    Ljava/lang/RuntimeException;
        //  104    159    162    166    Ljava/lang/RuntimeException;
        //  173    179    182    186    Ljava/lang/RuntimeException;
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
    
    public float Vulcan_V(final Object[] array) {
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ (long)array[0];
        final String[] vulcan_g = Vulcan_g();
        Label_0056: {
            try {
                final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
                if (vulcan_g != null) {
                    return wrappedPacketOutSpawnEntityLiving.yaw;
                }
                if (this.packet == null) {
                    break Label_0056;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            return this.readByte(0) / 0.7111111f;
        }
        final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
        return wrappedPacketOutSpawnEntityLiving.yaw;
    }
    
    public void Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       83
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          75
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: ldc             0.7111111
        //    57: fmul           
        //    58: f2i            
        //    59: i2b            
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeByte:(IB)V
        //    63: aload           5
        //    65: ifnull          87
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: fload_2        
        //    84: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.yaw:F
        //    87: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 90 02 04 07 00 71 00 01 07 00 46 03 52 07 00 46 03 43 07 00 46 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     68     71     75     Ljava/lang/RuntimeException;
        //  52     76     79     83     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_B(final Object[] array) {
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ (long)array[0];
        final String[] vulcan_g = Vulcan_g();
        Label_0056: {
            try {
                final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
                if (vulcan_g != null) {
                    return wrappedPacketOutSpawnEntityLiving.pitch;
                }
                if (this.packet == null) {
                    break Label_0056;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            return this.readByte(1) / 0.7111111f;
        }
        final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
        return wrappedPacketOutSpawnEntityLiving.pitch;
    }
    
    public void Vulcan_v(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       85
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          77
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: fload           4
        //    57: ldc             0.7111111
        //    59: fmul           
        //    60: f2i            
        //    61: i2b            
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeByte:(IB)V
        //    65: aload           5
        //    67: ifnull          90
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: fload           4
        //    87: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.pitch:F
        //    90: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 90 04 02 07 00 71 00 01 07 00 46 03 53 07 00 46 03 43 07 00 46 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     70     73     77     Ljava/lang/RuntimeException;
        //  53     78     81     85     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_R(final Object[] array) {
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ (long)array[0];
        final String[] vulcan_g = Vulcan_g();
        Label_0056: {
            try {
                final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
                if (vulcan_g != null) {
                    return wrappedPacketOutSpawnEntityLiving.headPitch;
                }
                if (this.packet == null) {
                    break Label_0056;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            return this.readByte(2) / 0.7111111f;
        }
        final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = this;
        return wrappedPacketOutSpawnEntityLiving.headPitch;
    }
    
    public void Vulcan_C(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.Vulcan_g:()[Ljava/lang/String;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       83
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          75
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_2       
        //    54: fload_2        
        //    55: ldc             0.7111111
        //    57: fmul           
        //    58: f2i            
        //    59: i2b            
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.writeByte:(IB)V
        //    63: aload           5
        //    65: ifnull          87
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: fload_2        
        //    84: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentityliving/WrappedPacketOutSpawnEntityLiving.headPitch:F
        //    87: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 90 02 04 07 00 71 00 01 07 00 46 03 52 07 00 46 03 43 07 00 46 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     68     71     75     Ljava/lang/RuntimeException;
        //  52     76     79     83     Ljava/lang/RuntimeException;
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
        final long n = WrappedPacketOutSpawnEntityLiving.c ^ 0x25D33089C41L;
        final long l = n ^ 0x2032D4BB8CCBL;
        final long i = n ^ 0x6CB69E992E06L;
        final long j = n ^ 0x42E6DDD11BD0L;
        final long k = n ^ 0x4B397DB182A7L;
        final long m = n ^ 0x7CA6CCAA34DEL;
        final long l2 = n ^ 0x282046D182C0L;
        final long l3 = n ^ 0x447317C1504EL;
        final long l4 = n ^ 0x116BEAE68F39L;
        final long l5 = n ^ 0x232AFE4A3AEFL;
        final long l6 = n ^ 0x3EEE8C12C4B0L;
        final long l7 = n ^ 0x4253974034E7L;
        final long l8 = n ^ 0x5799730BD233L;
        final long l9 = n ^ 0x37A7CED5C051L;
        final long l10 = n ^ 0x42E2C04E9A76L;
        final long l11 = n ^ 0xFC8ABB46284L;
        final long l12 = n ^ 0x5CD17E2D9469L;
        final String[] vulcan_g = Vulcan_g();
        Object o = null;
        Label_0220: {
            if (WrappedPacketOutSpawnEntityLiving.v_1_17) {
                o = WrappedPacketOutSpawnEntityLiving.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { WrappedPacketOutSpawnEntityLiving.byteBufAllocation }) }));
                if (vulcan_g == null) {
                    break Label_0220;
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            o = WrappedPacketOutSpawnEntityLiving.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutSpawnEntityLiving wrappedPacketOutSpawnEntityLiving = new WrappedPacketOutSpawnEntityLiving(new NMSPacket(o));
        Label_0303: {
            try {
                wrappedPacketOutSpawnEntityLiving.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { j }), l2 });
                if (vulcan_g != null) {
                    return o;
                }
                final boolean b = WrappedPacketOutSpawnEntityLiving.v_1_9;
                if (b) {
                    break Label_0303;
                }
                break Label_0303;
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final boolean b = WrappedPacketOutSpawnEntityLiving.v_1_9;
                if (b) {
                    wrappedPacketOutSpawnEntityLiving.Vulcan_V(new Object[] { l12, this.Vulcan_H(new Object[] { l6 }).get() });
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        wrappedPacketOutSpawnEntityLiving.Vulcan_W(new Object[] { k, this.Vulcan_J(new Object[] { l3 }) });
        wrappedPacketOutSpawnEntityLiving.Vulcan_T(new Object[] { l9, this.Vulcan_X(new Object[] { l8 }) });
        wrappedPacketOutSpawnEntityLiving.Vulcan_y(new Object[] { this.Vulcan_G(new Object[] { m }), l5 });
        wrappedPacketOutSpawnEntityLiving.Vulcan_b(new Object[] { this.Vulcan_V(new Object[] { l }), l4 });
        wrappedPacketOutSpawnEntityLiving.Vulcan_v(new Object[] { l11, this.Vulcan_B(new Object[] { l7 }) });
        wrappedPacketOutSpawnEntityLiving.Vulcan_C(new Object[] { this.Vulcan_R(new Object[] { l10 }), i });
        return o;
    }
    
    static {
        c = Vulcan_a.a(-2608496409172416031L, 814310327343511431L, MethodHandles.lookup().lookupClass()).a(235235114885360L);
        final String[] array = null;
        byteBufAllocation = new byte[48];
        Vulcan_o(array);
    }
    
    public static void Vulcan_o(final String[] vulcan_p) {
        WrappedPacketOutSpawnEntityLiving.Vulcan_p = vulcan_p;
    }
    
    public static String[] Vulcan_g() {
        return WrappedPacketOutSpawnEntityLiving.Vulcan_p;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
