// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.namedentityspawn;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import java.lang.reflect.Field;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.util.UUID;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutNamedEntitySpawn extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static final float rotationDividend = 0.7111111f;
    private static boolean doublesPresent;
    private static boolean dataWatcherPresent;
    private static Constructor packetConstructor;
    private UUID uuid;
    private Vector3d position;
    private float yaw;
    private float pitch;
    private static String Vulcan_X;
    private static final long c;
    
    public WrappedPacketOutNamedEntitySpawn(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutNamedEntitySpawn(final int entityID, final UUID uuid, final Location location) {
        this.entityID = entityID;
        this.uuid = uuid;
        this.position = new Vector3d(location.getX(), location.getY(), location.getZ());
        this.yaw = location.getYaw();
        this.pitch = location.getPitch();
    }
    
    public WrappedPacketOutNamedEntitySpawn(final Entity entity, final UUID uuid, final Location location) {
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.uuid = uuid;
        this.position = new Vector3d(location.getX(), location.getY(), location.getZ());
        this.yaw = location.getYaw();
        this.pitch = location.getPitch();
    }
    
    public WrappedPacketOutNamedEntitySpawn(final Entity entity, final Location location) {
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.uuid = entity.getUniqueId();
        this.position = new Vector3d(location.getX(), location.getY(), location.getZ());
        this.yaw = location.getYaw();
        this.pitch = location.getPitch();
    }
    
    public WrappedPacketOutNamedEntitySpawn(final Entity entity) {
        final long n = WrappedPacketOutNamedEntitySpawn.c ^ 0x46681642DD8DL;
        Vulcan_p();
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.uuid = entity.getUniqueId();
        final Location location = entity.getLocation();
        try {
            this.position = new Vector3d(location.getX(), location.getY(), location.getZ());
            this.yaw = location.getYaw();
            this.pitch = location.getPitch();
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_c("Lq0z6b");
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    public WrappedPacketOutNamedEntitySpawn(final int entityID, final UUID uuid, final Vector3d position, final float yaw, final float pitch) {
        this.entityID = entityID;
        this.uuid = uuid;
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public WrappedPacketOutNamedEntitySpawn(final Entity entity, final UUID uuid, final Vector3d position, final float yaw, final float pitch) {
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.uuid = uuid;
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        final String vulcan_p = Vulcan_p();
        boolean vulcan_i = false;
        Label_0172: {
            Label_0108: {
                Label_0107: {
                    Label_0096: {
                        boolean b;
                        try {
                            final boolean doublesPresent;
                            b = (doublesPresent = (vulcan_i = WrappedPacketOutNamedEntitySpawn.version.Vulcan_i(ServerVersion.v_1_17)));
                            if (vulcan_p == null) {
                                break Label_0096;
                            }
                            WrappedPacketOutNamedEntitySpawn.v_1_17 = b;
                            final Class clazz = PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN;
                            final Class<Double> clazz2 = Double.TYPE;
                            final int n = 1;
                            final long n2 = l;
                            final int n3 = 4;
                            final Object[] array2 = new Object[n3];
                            final Long n4 = n2;
                            final int n5 = 3;
                            array2[n5] = n4;
                            final Integer n6 = n;
                            final int n7 = 2;
                            array2[n7] = n6;
                            final int n8 = 1;
                            array2[n8] = clazz2;
                            final int n9 = 0;
                            array2[n9] = clazz;
                            final Field field = Reflection.Vulcan_Y(array2);
                            if (field != null) {
                                break Label_0096;
                            }
                            break Label_0107;
                        }
                        catch (final NoSuchMethodException ex) {
                            throw a(ex);
                        }
                        try {
                            WrappedPacketOutNamedEntitySpawn.v_1_17 = b;
                            final Class clazz = PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN;
                            final Class<Double> clazz2 = Double.TYPE;
                            final int n = 1;
                            final long n2 = l;
                            final int n3 = 4;
                            final Object[] array2 = new Object[n3];
                            final Long n4 = n2;
                            final int n5 = 3;
                            array2[n5] = n4;
                            final Integer n6 = n;
                            final int n7 = 2;
                            array2[n7] = n6;
                            final int n8 = 1;
                            array2[n8] = clazz2;
                            final int n9 = 0;
                            array2[n9] = clazz;
                            final Field field = Reflection.Vulcan_Y(array2);
                            if (field == null) {
                                break Label_0107;
                            }
                            final boolean doublesPresent;
                            vulcan_i = (doublesPresent = true);
                        }
                        catch (final NoSuchMethodException ex2) {
                            throw a(ex2);
                        }
                    }
                    break Label_0108;
                }
                boolean doublesPresent;
                vulcan_i = (doublesPresent = false);
                try {
                    if (longValue >= 0L) {
                        WrappedPacketOutNamedEntitySpawn.doublesPresent = doublesPresent;
                        if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN, NMSUtils.dataWatcherClass, 0, l }) == null) {
                            break Label_0108;
                        }
                        vulcan_i = true;
                    }
                    break Label_0172;
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
            vulcan_i = false;
        }
        WrappedPacketOutNamedEntitySpawn.dataWatcherPresent = vulcan_i;
        try {
            final String s = vulcan_p;
            Label_0226: {
                if (longValue < 0L) {
                    break Label_0226;
                }
                Label_0229: {
                    if (s != null) {
                        try {
                            if (!WrappedPacketOutNamedEntitySpawn.v_1_17) {
                                break Label_0229;
                            }
                            WrappedPacketOutNamedEntitySpawn.packetConstructor = PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN.getConstructor(NMSUtils.packetDataSerializerClass);
                        }
                        catch (final NoSuchMethodException ex4) {
                            throw a(ex4);
                        }
                    }
                    try {
                        if (longValue >= 0L) {
                            if (s == null) {
                                WrappedPacketOutNamedEntitySpawn.packetConstructor = PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN.getConstructor((Class[])new Class[0]);
                            }
                        }
                    }
                    catch (final NoSuchMethodException ex5) {
                        throw a(ex5);
                    }
                }
            }
        }
        catch (final NoSuchMethodException ex6) {
            ex6.printStackTrace();
        }
    }
    
    public UUID Vulcan_C(final Object[] array) {
        final long n = WrappedPacketOutNamedEntitySpawn.c ^ (long)array[0];
        final String vulcan_p = Vulcan_p();
        Label_0042: {
            try {
                final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
                if (vulcan_p == null) {
                    return wrappedPacketOutNamedEntitySpawn.uuid;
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
                    return (UUID)this.readObject(0, UUID.class);
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
        return wrappedPacketOutNamedEntitySpawn.uuid;
    }
    
    public void Vulcan_R(final Object[] p0) {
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
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          102604500485163
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_p:()Ljava/lang/String;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          121
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          113
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: aload_0        
        //    60: ldc             Ljava/util/UUID;.class
        //    62: lload           5
        //    64: iconst_0       
        //    65: aload           4
        //    67: iconst_4       
        //    68: anewarray       Ljava/lang/Object;
        //    71: dup_x1         
        //    72: swap           
        //    73: iconst_3       
        //    74: swap           
        //    75: aastore        
        //    76: dup_x1         
        //    77: swap           
        //    78: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    81: iconst_2       
        //    82: swap           
        //    83: aastore        
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    90: iconst_1       
        //    91: swap           
        //    92: aastore        
        //    93: dup_x1         
        //    94: swap           
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_u:([Ljava/lang/Object;)V
        //   101: aload           7
        //   103: ifnonnull       126
        //   106: goto            113
        //   109: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   112: athrow         
        //   113: aload_0        
        //   114: goto            121
        //   117: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   120: athrow         
        //   121: aload           4
        //   123: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.uuid:Ljava/util/UUID;
        //   126: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 B0 04 07 00 CF 04 07 00 72 00 01 07 00 59 03 71 07 00 59 03 43 07 00 59 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     106    109    113    Ljava/lang/RuntimeException;
        //  59     114    117    121    Ljava/lang/RuntimeException;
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
    
    public Vector3d Vulcan_E(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_p:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          157
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          156
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.doublesPresent:Z
        //    45: aload           4
        //    47: ifnull          111
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            99
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_0       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readDouble:(I)D
        //    72: dstore          5
        //    74: aload_0        
        //    75: iconst_1       
        //    76: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readDouble:(I)D
        //    79: dstore          7
        //    81: aload_0        
        //    82: iconst_2       
        //    83: lload_2        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: ifle            101
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readDouble:(I)D
        //    92: dstore          9
        //    94: aload           4
        //    96: ifnonnull       142
        //    99: aload_0        
        //   100: iconst_1       
        //   101: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readInt:(I)I
        //   104: goto            111
        //   107: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   110: athrow         
        //   111: i2d            
        //   112: ldc2_w          32.0
        //   115: ddiv           
        //   116: dstore          5
        //   118: aload_0        
        //   119: iconst_2       
        //   120: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readInt:(I)I
        //   123: i2d            
        //   124: ldc2_w          32.0
        //   127: ddiv           
        //   128: dstore          7
        //   130: aload_0        
        //   131: iconst_3       
        //   132: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.readInt:(I)I
        //   135: i2d            
        //   136: ldc2_w          32.0
        //   139: ddiv           
        //   140: dstore          9
        //   142: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   145: dup            
        //   146: dload           5
        //   148: dload           7
        //   150: dload           9
        //   152: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   155: areturn        
        //   156: aload_0        
        //   157: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   160: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 B0 04 07 00 72 00 01 07 00 59 03 4A 07 00 59 43 01 45 07 00 59 03 1F FF 00 01 00 04 07 00 02 07 00 B0 04 07 00 72 00 02 07 00 02 01 45 07 00 59 43 01 FE 00 1E 03 03 03 F8 00 0D 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  94     104    107    111    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_z(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_3       
        //    29: pop            
        //    30: iload_2        
        //    31: i2l            
        //    32: bipush          56
        //    34: lshl           
        //    35: lload_3        
        //    36: bipush          8
        //    38: lshl           
        //    39: bipush          8
        //    41: lushr          
        //    42: lor            
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.c:J
        //    46: lxor           
        //    47: lstore          6
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_p:()Ljava/lang/String;
        //    52: astore          8
        //    54: aload_0        
        //    55: aload           8
        //    57: ifnull          239
        //    60: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    63: ifnull          231
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: lload_3        
        //    74: lconst_0       
        //    75: lcmp           
        //    76: ifle            185
        //    79: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.doublesPresent:Z
        //    82: ifeq            140
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: iconst_0       
        //    94: aload           5
        //    96: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeDouble:(ID)V
        //   102: aload_0        
        //   103: iconst_1       
        //   104: aload           5
        //   106: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   109: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeDouble:(ID)V
        //   112: aload_0        
        //   113: iconst_2       
        //   114: aload           5
        //   116: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   119: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeDouble:(ID)V
        //   122: aload           8
        //   124: lload_3        
        //   125: lconst_0       
        //   126: lcmp           
        //   127: ifle            228
        //   130: ifnonnull       192
        //   133: goto            140
        //   136: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   139: athrow         
        //   140: aload_0        
        //   141: iconst_1       
        //   142: aload           5
        //   144: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   147: ldc2_w          32.0
        //   150: dmul           
        //   151: d2i            
        //   152: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeInt:(II)V
        //   155: aload_0        
        //   156: iconst_2       
        //   157: aload           5
        //   159: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   162: ldc2_w          32.0
        //   165: dmul           
        //   166: d2i            
        //   167: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeInt:(II)V
        //   170: aload_0        
        //   171: iconst_3       
        //   172: aload           5
        //   174: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   177: ldc2_w          32.0
        //   180: dmul           
        //   181: d2i            
        //   182: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeInt:(II)V
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: aload_0        
        //   193: iconst_0       
        //   194: aload_0        
        //   195: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.yaw:F
        //   198: ldc             0.7111111
        //   200: fmul           
        //   201: f2i            
        //   202: i2b            
        //   203: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeByte:(IB)V
        //   206: aload_0        
        //   207: lload_3        
        //   208: lconst_0       
        //   209: lcmp           
        //   210: iflt            232
        //   213: iconst_1       
        //   214: aload_0        
        //   215: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.pitch:F
        //   218: ldc             0.7111111
        //   220: fmul           
        //   221: f2i            
        //   222: i2b            
        //   223: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeByte:(IB)V
        //   226: aload           8
        //   228: ifnonnull       244
        //   231: aload_0        
        //   232: goto            239
        //   235: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: aload           5
        //   241: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   244: return         
        //    StackMapTable: 00 0F FF 00 45 00 07 07 00 02 07 00 B0 01 04 07 00 2A 04 07 00 72 00 01 07 00 59 03 4E 07 00 59 03 6B 07 00 59 03 2C 42 07 00 59 03 63 07 00 72 02 40 07 00 02 42 07 00 59 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     66     69     73     Ljava/lang/RuntimeException;
        //  60     85     88     92     Ljava/lang/RuntimeException;
        //  73     133    136    140    Ljava/lang/RuntimeException;
        //  92     185    188    192    Ljava/lang/RuntimeException;
        //  192    232    235    239    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0073:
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
    
    public float Vulcan_D(final Object[] array) {
        final long n = WrappedPacketOutNamedEntitySpawn.c ^ (long)array[0];
        final String vulcan_p = Vulcan_p();
        Label_0042: {
            try {
                final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
                if (vulcan_p == null) {
                    return wrappedPacketOutNamedEntitySpawn.yaw;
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
                    return this.readByte(0) / 0.7111111f;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
        return wrappedPacketOutNamedEntitySpawn.yaw;
    }
    
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore_3       
        //    32: dup            
        //    33: iconst_3       
        //    34: aaload         
        //    35: checkcast       Ljava/lang/Integer;
        //    38: invokevirtual   java/lang/Integer.intValue:()I
        //    41: istore          5
        //    43: pop            
        //    44: iload           4
        //    46: i2l            
        //    47: bipush          32
        //    49: lshl           
        //    50: iload_3        
        //    51: i2l            
        //    52: bipush          48
        //    54: lshl           
        //    55: bipush          32
        //    57: lushr          
        //    58: lor            
        //    59: iload           5
        //    61: i2l            
        //    62: bipush          48
        //    64: lshl           
        //    65: bipush          48
        //    67: lushr          
        //    68: lor            
        //    69: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.c:J
        //    72: lxor           
        //    73: lstore          6
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_p:()Ljava/lang/String;
        //    78: astore          8
        //    80: aload_0        
        //    81: aload           8
        //    83: ifnull          130
        //    86: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    89: ifnull          122
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload_0        
        //   100: iconst_0       
        //   101: fload_2        
        //   102: ldc             0.7111111
        //   104: fmul           
        //   105: f2i            
        //   106: i2b            
        //   107: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeByte:(IB)V
        //   110: aload           8
        //   112: ifnonnull       134
        //   115: goto            122
        //   118: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: aload_0        
        //   123: goto            130
        //   126: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: fload_2        
        //   131: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.yaw:F
        //   134: return         
        //    StackMapTable: 00 07 FF 00 5F 00 08 07 00 02 07 00 B0 02 01 01 01 04 07 00 72 00 01 07 00 59 03 52 07 00 59 03 43 07 00 59 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  80     92     95     99     Ljava/lang/RuntimeException;
        //  86     115    118    122    Ljava/lang/RuntimeException;
        //  99     123    126    130    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0099:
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
    
    public float Vulcan_f(final Object[] array) {
        final long n = WrappedPacketOutNamedEntitySpawn.c ^ (long)array[0];
        final String vulcan_p = Vulcan_p();
        Label_0042: {
            try {
                final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
                if (vulcan_p == null) {
                    return wrappedPacketOutNamedEntitySpawn.pitch;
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
                    return this.readByte(1) / 0.7111111f;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = this;
        return wrappedPacketOutNamedEntitySpawn.pitch;
    }
    
    public void Vulcan_s(final Object[] p0) {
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
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.Vulcan_p:()Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          85
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          77
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: fload           4
        //    57: ldc             0.7111111
        //    59: fmul           
        //    60: f2i            
        //    61: i2b            
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.writeByte:(IB)V
        //    65: aload           5
        //    67: ifnonnull       90
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: fload           4
        //    87: putfield        io/github/repooper/packetevents/packetwrappers/play/out/namedentityspawn/WrappedPacketOutNamedEntitySpawn.pitch:F
        //    90: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 B0 04 02 07 00 72 00 01 07 00 59 03 53 07 00 59 03 43 07 00 59 43 07 00 02 04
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutNamedEntitySpawn.c ^ 0x6758B81A1BB4L;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x2B865DCEDFD2L;
        final long j = n ^ 0x1207AE8B2F47L;
        final long n2 = n ^ 0x957FEE483B5L;
        final int n3 = (int)(n2 >>> 56);
        final long k = n2 << 8 >>> 8;
        final long m = n ^ 0x56EE781D5687L;
        final long n4 = n ^ 0x751A647F45F3L;
        final long l2 = n ^ 0x42E6DDD11BD0L;
        final long l3 = n ^ 0x673601B20EB1L;
        final long l4 = n ^ 0x1CA4238A5F15L;
        final long n5 = n ^ 0x4FB9FE965C74L;
        final long l5 = n ^ 0x43DAA3CE22D9L;
        final long n6 = n ^ 0x47D51797591BL;
        final int i2 = (int)(n6 >>> 32);
        final int n7 = (int)(n6 << 32 >>> 48);
        final int i3 = (int)(n6 << 48 >>> 48);
        final String vulcan_p = Vulcan_p();
        Object o = null;
        Label_0250: {
            Label_0238: {
                int v_1_17 = 0;
                Label_0159: {
                    try {
                        v_1_17 = (WrappedPacketOutNamedEntitySpawn.v_1_17 ? 1 : 0);
                        if (vulcan_p == null) {
                            break Label_0159;
                        }
                        if (v_1_17 == 0) {
                            break Label_0238;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                }
                o = WrappedPacketOutNamedEntitySpawn.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { new byte[v_1_17] }) }));
                if (vulcan_p != null) {
                    break Label_0250;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = WrappedPacketOutNamedEntitySpawn.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn = new WrappedPacketOutNamedEntitySpawn(new NMSPacket(o));
        Label_0548: {
            WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn2;
            try {
                wrappedPacketOutNamedEntitySpawn.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { l2 }), l });
                wrappedPacketOutNamedEntitySpawn.Vulcan_R(new Object[] { l5, this.Vulcan_C(new Object[] { i }) });
                wrappedPacketOutNamedEntitySpawn.Vulcan_z(new Object[] { (int)(byte)n3, this.Vulcan_E(new Object[] { l4 }), k });
                wrappedPacketOutNamedEntitySpawn.Vulcan_Z(new Object[] { this.Vulcan_D(new Object[] { j }), i2, (int)(char)n7, i3 });
                final Object o2;
                wrappedPacketOutNamedEntitySpawn2 = (WrappedPacketOutNamedEntitySpawn)(o2 = wrappedPacketOutNamedEntitySpawn);
                if (vulcan_p == null) {
                    return o2;
                }
                final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn3 = this;
                final long n8 = n4;
                final int n9 = 1;
                final Object[] array = new Object[n9];
                final Long n10 = n8;
                final int n11 = 0;
                array[n11] = n10;
                final float n12 = wrappedPacketOutNamedEntitySpawn3.Vulcan_f(array);
                final long n13 = n5;
                final int n14 = 2;
                final Object[] array2 = new Object[n14];
                final Long n15 = n13;
                final int n16 = 1;
                array2[n16] = n15;
                final Float n17 = n12;
                final int n18 = 0;
                array2[n18] = n17;
                wrappedPacketOutNamedEntitySpawn2.Vulcan_s(array2);
                final boolean b = WrappedPacketOutNamedEntitySpawn.dataWatcherPresent;
                if (b) {
                    break Label_0548;
                }
                return o;
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
            try {
                final WrappedPacketOutNamedEntitySpawn wrappedPacketOutNamedEntitySpawn3 = this;
                final long n8 = n4;
                final int n9 = 1;
                final Object[] array = new Object[n9];
                final Long n10 = n8;
                final int n11 = 0;
                array[n11] = n10;
                final float n12 = wrappedPacketOutNamedEntitySpawn3.Vulcan_f(array);
                final long n13 = n5;
                final int n14 = 2;
                final Object[] array2 = new Object[n14];
                final Long n15 = n13;
                final int n16 = 1;
                array2[n16] = n15;
                final Float n17 = n12;
                final int n18 = 0;
                array2[n18] = n17;
                wrappedPacketOutNamedEntitySpawn2.Vulcan_s(array2);
                final boolean b = WrappedPacketOutNamedEntitySpawn.dataWatcherPresent;
                if (b) {
                    wrappedPacketOutNamedEntitySpawn.Vulcan_u(new Object[] { NMSUtils.dataWatcherClass, l3, 0, NMSUtils.Vulcan_q(new Object[] { m, null }) });
                }
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
        }
        return o;
    }
    
    public static void Vulcan_c(final String vulcan_X) {
        WrappedPacketOutNamedEntitySpawn.Vulcan_X = vulcan_X;
    }
    
    public static String Vulcan_p() {
        return WrappedPacketOutNamedEntitySpawn.Vulcan_X;
    }
    
    static {
        c = Vulcan_a.a(1209457905634866950L, 6154549423168700503L, MethodHandles.lookup().lookupClass()).a(5867371706915L);
        if (Vulcan_p() == null) {
            Vulcan_c("xZgJuc");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
