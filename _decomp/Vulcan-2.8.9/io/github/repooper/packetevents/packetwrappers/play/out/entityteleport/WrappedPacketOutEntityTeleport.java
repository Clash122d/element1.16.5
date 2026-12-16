// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityteleport;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityTeleport extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static final float rotationMultiplier = 0.7111111f;
    private static boolean v_1_17;
    private static boolean legacyVersionMode;
    private static boolean ultraLegacyVersionMode;
    private static Constructor constructor;
    private Vector3d position;
    private float yaw;
    private float pitch;
    private boolean onGround;
    private static AbstractCheck[] Vulcan_w;
    private static final long c;
    
    public WrappedPacketOutEntityTeleport(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntityTeleport(final int n, final Location location, final boolean b) {
        this(n, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), b);
    }
    
    public WrappedPacketOutEntityTeleport(final Entity entity, final Location location, final boolean b) {
        this(entity, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), b);
    }
    
    public WrappedPacketOutEntityTeleport(final int entityID, final Vector3d position, final float yaw, final float pitch, final boolean onGround) {
        this.entityID = entityID;
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
    }
    
    public WrappedPacketOutEntityTeleport(final Entity entity, final Vector3d position, final float yaw, final float pitch, final boolean onGround) {
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
    }
    
    public WrappedPacketOutEntityTeleport(final int entityID, final double n, final double n2, final double n3, final float yaw, final float pitch, final boolean onGround) {
        this.entityID = entityID;
        this.position = new Vector3d(n, n2, n3);
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
    }
    
    public WrappedPacketOutEntityTeleport(final Entity entity, final double n, final double n2, final double n3, final float yaw, final float pitch, final boolean onGround) {
        final long n4 = WrappedPacketOutEntityTeleport.c ^ 0x4BCD0A7A559AL;
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.position = new Vector3d(n, n2, n3);
        this.yaw = yaw;
        Vulcan_d();
        this.pitch = pitch;
        this.onGround = onGround;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_l(new AbstractCheck[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    private static int Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = WrappedPacketOutEntityTeleport.c ^ longValue;
        final AbstractCheck[] vulcan_d = Vulcan_d();
        final int n2 = (int)doubleValue;
        final AbstractCheck[] array2 = vulcan_d;
        double n4 = 0.0;
        Label_0057: {
            double n3;
            try {
                n3 = (n4 = dcmpg(doubleValue, (double)n2));
                if (array2 == null) {
                    return (int)n4;
                }
                if (n3 < 0) {
                    break Label_0057;
                }
                return n2;
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                if (n3 >= 0) {
                    return n2;
                }
                n4 = n2 - 1;
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        return (int)n4;
        n4 = n2;
        return (int)n4;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_d = Vulcan_d();
        WrappedPacketOutEntityTeleport.v_1_17 = WrappedPacketOutEntityTeleport.version.Vulcan_i(ServerVersion.v_1_17);
        final AbstractCheck[] array2 = vulcan_d;
        final Class entity_TELEPORT = PacketTypeClasses$Play$Server.ENTITY_TELEPORT;
        try {
            WrappedPacketOutEntityTeleport.constructor = entity_TELEPORT.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Byte.TYPE, Byte.TYPE, Boolean.TYPE, Boolean.TYPE);
            WrappedPacketOutEntityTeleport.ultraLegacyVersionMode = true;
            WrappedPacketOutEntityTeleport.legacyVersionMode = true;
        }
        catch (final NoSuchMethodException ex) {
            try {
                WrappedPacketOutEntityTeleport.constructor = entity_TELEPORT.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Byte.TYPE, Byte.TYPE, Boolean.TYPE);
                WrappedPacketOutEntityTeleport.ultraLegacyVersionMode = false;
                WrappedPacketOutEntityTeleport.legacyVersionMode = true;
            }
            catch (final NoSuchMethodException ex2) {
                try {
                    Label_0266: {
                        Label_0239: {
                            AbstractCheck[] array3 = null;
                            Label_0203: {
                                try {
                                    array3 = array2;
                                    if (longValue < 0L) {
                                        break Label_0239;
                                    }
                                    if (array3 == null) {
                                        break Label_0239;
                                    }
                                    final boolean b = WrappedPacketOutEntityTeleport.v_1_17;
                                    if (b) {
                                        break Label_0203;
                                    }
                                    break Label_0239;
                                }
                                catch (final NoSuchMethodException ex3) {
                                    throw a(ex3);
                                }
                                try {
                                    final boolean b = WrappedPacketOutEntityTeleport.v_1_17;
                                    if (!b) {
                                        break Label_0239;
                                    }
                                    WrappedPacketOutEntityTeleport.constructor = entity_TELEPORT.getConstructor(NMSUtils.packetDataSerializerClass);
                                }
                                catch (final NoSuchMethodException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                if (longValue <= 0L) {
                                    break Label_0266;
                                }
                                if (array3 == null) {
                                    WrappedPacketOutEntityTeleport.constructor = entity_TELEPORT.getConstructor((Class[])new Class[0]);
                                }
                            }
                            catch (final NoSuchMethodException ex5) {
                                throw a(ex5);
                            }
                        }
                        WrappedPacketOutEntityTeleport.ultraLegacyVersionMode = false;
                        WrappedPacketOutEntityTeleport.legacyVersionMode = false;
                    }
                }
                catch (final NoSuchMethodException ex6) {
                    ex6.printStackTrace();
                }
            }
        }
    }
    
    public Vector3d Vulcan_x(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          157
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          156
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.legacyVersionMode:Z
        //    45: aload           4
        //    47: ifnull          79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            121
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_1       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: i2d            
        //    80: ldc2_w          32.0
        //    83: ddiv           
        //    84: dstore          5
        //    86: aload_0        
        //    87: iconst_2       
        //    88: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readInt:(I)I
        //    91: i2d            
        //    92: ldc2_w          32.0
        //    95: ddiv           
        //    96: dstore          7
        //    98: aload_0        
        //    99: iconst_3       
        //   100: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readInt:(I)I
        //   103: i2d            
        //   104: ldc2_w          32.0
        //   107: ddiv           
        //   108: dstore          9
        //   110: lload_2        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: ifle            135
        //   116: aload           4
        //   118: ifnonnull       142
        //   121: aload_0        
        //   122: iconst_0       
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readDouble:(I)D
        //   126: dstore          5
        //   128: aload_0        
        //   129: iconst_1       
        //   130: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readDouble:(I)D
        //   133: dstore          7
        //   135: aload_0        
        //   136: iconst_2       
        //   137: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.readDouble:(I)D
        //   140: dstore          9
        //   142: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   145: dup            
        //   146: dload           5
        //   148: dload           7
        //   150: dload           9
        //   152: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   155: areturn        
        //   156: aload_0        
        //   157: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   160: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 7F 04 07 00 6C 00 01 07 00 5A 03 4A 07 00 5A 43 01 45 07 00 5A 03 47 07 00 5A 43 01 29 FD 00 0D 03 03 FC 00 06 03 F8 00 0D 40 07 00 02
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          95106756722494
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          269
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          261
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: lload_2        
        //    60: lconst_0       
        //    61: lcmp           
        //    62: iflt            249
        //    65: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.legacyVersionMode:Z
        //    68: ifeq            219
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_1       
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
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_N:([Ljava/lang/Object;)I
        //   118: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeInt:(II)V
        //   121: aload_0        
        //   122: iconst_2       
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
        //   158: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_N:([Ljava/lang/Object;)I
        //   161: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeInt:(II)V
        //   164: aload_0        
        //   165: iconst_3       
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
        //   201: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_N:([Ljava/lang/Object;)I
        //   204: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeInt:(II)V
        //   207: aload           7
        //   209: ifnonnull       274
        //   212: goto            219
        //   215: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   218: athrow         
        //   219: aload_0        
        //   220: iconst_0       
        //   221: aload           4
        //   223: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   226: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeDouble:(ID)V
        //   229: aload_0        
        //   230: iconst_1       
        //   231: aload           4
        //   233: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   236: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeDouble:(ID)V
        //   239: aload_0        
        //   240: iconst_2       
        //   241: aload           4
        //   243: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   246: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeDouble:(ID)V
        //   249: aload           7
        //   251: ifnonnull       274
        //   254: goto            261
        //   257: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: aload_0        
        //   262: goto            269
        //   265: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   268: athrow         
        //   269: aload           4
        //   271: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   274: return         
        //    StackMapTable: 00 0C FF 00 37 00 06 07 00 02 07 00 7F 04 07 00 55 04 07 00 6C 00 01 07 00 5A 03 4E 07 00 5A 03 F7 00 88 07 00 5A 03 1D 47 07 00 5A 03 43 07 00 5A 43 07 00 02 04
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
    
    public float Vulcan_p(final Object[] array) {
        final long n = WrappedPacketOutEntityTeleport.c ^ (long)array[0];
        final AbstractCheck[] vulcan_d = Vulcan_d();
        Label_0042: {
            try {
                final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
                if (vulcan_d == null) {
                    return wrappedPacketOutEntityTeleport.yaw;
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
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
        return wrappedPacketOutEntityTeleport.yaw;
    }
    
    public void Vulcan_P(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          83
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          75
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: ldc             0.7111111
        //    57: fmul           
        //    58: f2i            
        //    59: i2b            
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeByte:(IB)V
        //    63: aload           5
        //    65: ifnonnull       87
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: fload_2        
        //    84: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.yaw:F
        //    87: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 7F 02 04 07 00 6C 00 01 07 00 5A 03 52 07 00 5A 03 43 07 00 5A 43 07 00 02 03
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
    
    public float Vulcan_R(final Object[] array) {
        final long n = WrappedPacketOutEntityTeleport.c ^ (long)array[0];
        final AbstractCheck[] vulcan_d = Vulcan_d();
        Label_0042: {
            try {
                final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
                if (vulcan_d == null) {
                    return wrappedPacketOutEntityTeleport.pitch;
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
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
        return wrappedPacketOutEntityTeleport.pitch;
    }
    
    public void Vulcan__(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          85
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          77
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: fload           4
        //    57: ldc             0.7111111
        //    59: fmul           
        //    60: f2i            
        //    61: i2b            
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeByte:(IB)V
        //    65: aload           5
        //    67: ifnonnull       90
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: fload           4
        //    87: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.pitch:F
        //    90: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 7F 04 02 07 00 6C 00 01 07 00 5A 03 53 07 00 5A 03 43 07 00 5A 43 07 00 02 04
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
    
    public boolean Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutEntityTeleport.c ^ (long)array[0];
        final AbstractCheck[] vulcan_d = Vulcan_d();
        Label_0042: {
            try {
                final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
                if (vulcan_d == null) {
                    return wrappedPacketOutEntityTeleport.onGround;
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
                    return this.readBoolean(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = this;
        return wrappedPacketOutEntityTeleport.onGround;
    }
    
    public void Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Boolean;
        //     7: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.writeBoolean:(IZ)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityteleport/WrappedPacketOutEntityTeleport.onGround:Z
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 7F 04 01 07 00 6C 00 01 07 00 5A 03 4E 07 00 5A 03 43 07 00 5A 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     65     68     72     Ljava/lang/RuntimeException;
        //  53     73     76     80     Ljava/lang/RuntimeException;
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
        final long n = WrappedPacketOutEntityTeleport.c ^ 0x1EA5E24336FCL;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x22430310F08FL;
        final long j = n ^ 0xA84C318399EL;
        final long n2 = n ^ 0x46F387DA6592L;
        final long n3 = n ^ 0x57135174C16L;
        final long k = n ^ 0xB282D711616L;
        final long m = n ^ 0x42E6DDD11BD0L;
        final long l2 = n ^ 0x60C52DC6AF37L;
        final long l3 = n ^ 0x534E718CB623L;
        final long l4 = n ^ 0x5DDEA50F4B5AL;
        final long l5 = n ^ 0x7CCA77221FB6L;
        final AbstractCheck[] vulcan_d = Vulcan_d();
        final Vector3d vulcan_x = this.Vulcan_x(new Object[] { l5 });
        final AbstractCheck[] array = vulcan_d;
        boolean b2 = false;
        Label_0615: {
            Label_0384: {
                boolean legacyVersionMode = false;
                Label_0369: {
                    Label_0130: {
                        boolean b;
                        try {
                            b = (legacyVersionMode = (b2 = WrappedPacketOutEntityTeleport.ultraLegacyVersionMode));
                            if (array == null) {
                                break Label_0369;
                            }
                            if (b) {
                                break Label_0130;
                            }
                            break Label_0130;
                        }
                        catch (final Exception ex) {
                            throw a(ex);
                        }
                        try {
                            if (b) {
                                return WrappedPacketOutEntityTeleport.constructor.newInstance(this.entityID, Vulcan_N(new Object[] { n3, vulcan_x.x * 32.0 }), Vulcan_N(new Object[] { n3, vulcan_x.y * 32.0 }), Vulcan_N(new Object[] { n3, vulcan_x.z * 32.0 }), (byte)((int)this.Vulcan_p(new Object[] { l2 }) * 0.7111111f), (byte)(this.Vulcan_R(new Object[] { j }) * 0.7111111f), false, false);
                            }
                        }
                        catch (final Exception ex2) {
                            throw a(ex2);
                        }
                    }
                    b2 = (legacyVersionMode = WrappedPacketOutEntityTeleport.legacyVersionMode);
                    try {
                        if (array == null) {
                            break Label_0615;
                        }
                        if (legacyVersionMode) {
                            break Label_0384;
                        }
                        break Label_0384;
                    }
                    catch (final Exception ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (legacyVersionMode) {
                        return WrappedPacketOutEntityTeleport.constructor.newInstance(this.entityID, Vulcan_N(new Object[] { n3, vulcan_x.x * 32.0 }), Vulcan_N(new Object[] { n3, vulcan_x.y * 32.0 }), Vulcan_N(new Object[] { n3, vulcan_x.z * 32.0 }), (byte)((int)this.Vulcan_p(new Object[] { l2 }) * 0.7111111f), (byte)(this.Vulcan_R(new Object[] { j }) * 0.7111111f), false);
                    }
                }
                catch (final Exception ex4) {
                    throw a(ex4);
                }
            }
            b2 = WrappedPacketOutEntityTeleport.v_1_17;
        }
        Object o = null;
        Label_0841: {
            if (b2) {
                o = WrappedPacketOutEntityTeleport.constructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 } }) }));
                if (array != null) {
                    break Label_0841;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = WrappedPacketOutEntityTeleport.constructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = new WrappedPacketOutEntityTeleport(new NMSPacket(o));
        Label_1060: {
            try {
                wrappedPacketOutEntityTeleport.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { m }), l });
                wrappedPacketOutEntityTeleport.Vulcan_d(new Object[] { l3, vulcan_x });
                wrappedPacketOutEntityTeleport.Vulcan__(new Object[] { this.Vulcan_R(new Object[] { j }), i });
                wrappedPacketOutEntityTeleport.Vulcan_P(new Object[] { this.Vulcan_p(new Object[] { l2 }), l4 });
                final Object o2 = this;
                if (array == null) {
                    return o2;
                }
                final long n4 = n2;
                final int n5 = 1;
                final Object[] array2 = new Object[n5];
                final Long n6 = n4;
                final int n7 = 0;
                array2[n7] = n6;
                final boolean b3 = this.Vulcan_t(array2);
                if (b3) {
                    break Label_1060;
                }
                return o;
            }
            catch (final Exception ex5) {
                throw a(ex5);
            }
            try {
                final long n4 = n2;
                final int n5 = 1;
                final Object[] array2 = new Object[n5];
                final Long n6 = n4;
                final int n7 = 0;
                array2[n7] = n6;
                final boolean b3 = this.Vulcan_t(array2);
                if (b3) {
                    wrappedPacketOutEntityTeleport.Vulcan_L(new Object[] { true, k });
                }
            }
            catch (final Exception ex6) {
                throw a(ex6);
            }
        }
        return o;
    }
    
    public static void Vulcan_l(final AbstractCheck[] vulcan_w) {
        WrappedPacketOutEntityTeleport.Vulcan_w = vulcan_w;
    }
    
    public static AbstractCheck[] Vulcan_d() {
        return WrappedPacketOutEntityTeleport.Vulcan_w;
    }
    
    static {
        c = Vulcan_a.a(560529680693155269L, 5446567184964705826L, MethodHandles.lookup().lookupClass()).a(54516336468515L);
        if (Vulcan_d() == null) {
            Vulcan_l(new AbstractCheck[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
