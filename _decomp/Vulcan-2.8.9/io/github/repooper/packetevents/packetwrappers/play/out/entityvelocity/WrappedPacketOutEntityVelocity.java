// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityvelocity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public final class WrappedPacketOutEntityVelocity extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static Constructor velocityConstructor;
    private static boolean isVec3dPresent;
    private double velocityX;
    private double velocityY;
    private double velocityZ;
    private static int Vulcan_M;
    private static final long c;
    
    public WrappedPacketOutEntityVelocity(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntityVelocity(final Entity entity, final double velocityX, final double velocityY, final double velocityZ) {
        final long n = WrappedPacketOutEntityVelocity.c ^ 0x60A329FE0219L;
        final int vulcan_m = Vulcan_m();
        this.entityID = entity.getEntityId();
        final int n2 = vulcan_m;
        this.entity = entity;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
        if (n2 == 0) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public WrappedPacketOutEntityVelocity(final int entityID, final double velocityX, final double velocityY, final double velocityZ) {
        this.entityID = entityID;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        final Class entity_VELOCITY = PacketTypeClasses$Play$Server.ENTITY_VELOCITY;
        try {
            WrappedPacketOutEntityVelocity.velocityConstructor = entity_VELOCITY.getConstructor(Integer.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            try {
                WrappedPacketOutEntityVelocity.velocityConstructor = entity_VELOCITY.getConstructor(Integer.TYPE, NMSUtils.vec3DClass);
                WrappedPacketOutEntityVelocity.isVec3dPresent = true;
            }
            catch (final NoSuchMethodException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    public Vector3d Vulcan_x(final Object[] array) {
        final long n = WrappedPacketOutEntityVelocity.c ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = null;
        Label_0042: {
            try {
                wrappedPacketOutEntityVelocity = this;
                if (vulcan_v != 0) {
                    return new Vector3d(wrappedPacketOutEntityVelocity.readInt(1) / 8000.0, this.readInt(2) / 8000.0, this.readInt(3) / 8000.0);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                return new Vector3d(this.velocityX, this.velocityY, this.velocityZ);
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return new Vector3d(this.velocityX, this.velocityY, this.velocityZ);
                }
                wrappedPacketOutEntityVelocity = this;
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        return new Vector3d(wrappedPacketOutEntityVelocity.readInt(1) / 8000.0, this.readInt(2) / 8000.0, this.readInt(3) / 8000.0);
    }
    
    public void Vulcan_m(final Object[] p0) {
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
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.Vulcan_v:()I
        //    29: istore          5
        //    31: aload_0        
        //    32: iload           5
        //    34: ifne            133
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          107
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload_0        
        //    51: iconst_1       
        //    52: aload           4
        //    54: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    57: ldc2_w          8000.0
        //    60: dmul           
        //    61: d2i            
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.writeInt:(II)V
        //    65: aload_0        
        //    66: iconst_2       
        //    67: aload           4
        //    69: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    72: ldc2_w          8000.0
        //    75: dmul           
        //    76: d2i            
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.writeInt:(II)V
        //    80: aload_0        
        //    81: iconst_3       
        //    82: aload           4
        //    84: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    87: ldc2_w          8000.0
        //    90: dmul           
        //    91: d2i            
        //    92: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.writeInt:(II)V
        //    95: iload           5
        //    97: ifeq            141
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload_0        
        //   108: aload           4
        //   110: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   113: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.velocityX:D
        //   116: aload_0        
        //   117: aload           4
        //   119: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   122: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.velocityY:D
        //   125: aload_0        
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: aload           4
        //   135: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   138: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.velocityZ:D
        //   141: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 61 04 07 00 82 01 00 01 07 00 6F 03 74 07 00 6F 03 55 07 00 6F 43 07 00 02 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     100    103    107    Ljava/lang/RuntimeException;
        //  50     126    129    133    Ljava/lang/RuntimeException;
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
    
    @Deprecated
    public double Vulcan_B(final Object[] array) {
        final long n = WrappedPacketOutEntityVelocity.c ^ (long)array[0];
        final int vulcan_m = Vulcan_m();
        Label_0042: {
            try {
                final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
                if (vulcan_m == 0) {
                    return wrappedPacketOutEntityVelocity.velocityX;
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
                    return this.readInt(1) / 8000.0;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
        return wrappedPacketOutEntityVelocity.velocityX;
    }
    
    @Deprecated
    public void Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.c:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.Vulcan_v:()I
        //    34: istore          6
        //    36: aload_0        
        //    37: iload           6
        //    39: ifne            86
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          78
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_1       
        //    57: dload_2        
        //    58: ldc2_w          8000.0
        //    61: dmul           
        //    62: d2i            
        //    63: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.writeInt:(II)V
        //    66: iload           6
        //    68: ifeq            90
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: dload_2        
        //    87: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityvelocity/WrappedPacketOutEntityVelocity.velocityX:D
        //    90: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 61 03 04 01 00 01 07 00 6F 03 52 07 00 6F 03 43 07 00 6F 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  42     71     74     78     Ljava/lang/RuntimeException;
        //  55     79     82     86     Ljava/lang/RuntimeException;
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
    
    @Deprecated
    public double Vulcan_p(final Object[] array) {
        final long n = WrappedPacketOutEntityVelocity.c ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        Label_0042: {
            try {
                final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
                if (vulcan_v != 0) {
                    return wrappedPacketOutEntityVelocity.velocityY;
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
                    return this.readInt(2) / 8000.0;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
        return wrappedPacketOutEntityVelocity.velocityY;
    }
    
    @Deprecated
    public void Vulcan_U(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long n = WrappedPacketOutEntityVelocity.c ^ (long)array[1];
        final int vulcan_v = Vulcan_v();
        WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = null;
        Label_0055: {
            try {
                wrappedPacketOutEntityVelocity = this;
                if (vulcan_v != 0) {
                    break Label_0055;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0055;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return;
                }
                wrappedPacketOutEntityVelocity = this;
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        wrappedPacketOutEntityVelocity.writeInt(2, (int)(doubleValue * 8000.0));
    }
    
    @Deprecated
    public double Vulcan_r(final Object[] array) {
        final long n = WrappedPacketOutEntityVelocity.c ^ (long)array[0];
        final int vulcan_m = Vulcan_m();
        Label_0042: {
            try {
                final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
                if (vulcan_m == 0) {
                    return wrappedPacketOutEntityVelocity.velocityZ;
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
                    return this.readInt(3) / 8000.0;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = this;
        return wrappedPacketOutEntityVelocity.velocityZ;
    }
    
    @Deprecated
    public void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = WrappedPacketOutEntityVelocity.c ^ longValue;
        final int vulcan_v = Vulcan_v();
        WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = null;
        Label_0053: {
            try {
                wrappedPacketOutEntityVelocity = this;
                if (vulcan_v != 0) {
                    break Label_0053;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0053;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return;
                }
                wrappedPacketOutEntityVelocity = this;
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        wrappedPacketOutEntityVelocity.writeInt(3, (int)(doubleValue * 8000.0));
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntityVelocity.c ^ 0x46263CD69B1BL;
        final long n2 = n ^ 0x1440D8AB3E48L;
        final long n3 = n ^ 0x23A3226C3A65L;
        final long n4 = n ^ 0x42E6DDD11BD0L;
        final long n5 = n ^ 0x7B88AF1D2C0BL;
        int vulcan_v = Vulcan_v();
        try {
            if (!WrappedPacketOutEntityVelocity.isVec3dPresent) {
                return WrappedPacketOutEntityVelocity.velocityConstructor.newInstance(this.Vulcan_M(new Object[] { n4 }), this.Vulcan_B(new Object[] { n3 }), this.Vulcan_p(new Object[] { n5 }), this.Vulcan_r(new Object[] { n2 }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        Object instance;
        try {
            instance = WrappedPacketOutEntityVelocity.velocityConstructor.newInstance(this.Vulcan_M(new Object[] { n4 }), NMSUtils.Vulcan_o(new Object[] { this.Vulcan_B(new Object[] { n3 }), this.Vulcan_p(new Object[] { n5 }), this.Vulcan_r(new Object[] { n2 }) }));
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_d(++vulcan_v);
            }
        }
        catch (final Exception ex2) {
            throw a(ex2);
        }
        return instance;
    }
    
    public static void Vulcan_d(final int vulcan_M) {
        WrappedPacketOutEntityVelocity.Vulcan_M = vulcan_M;
    }
    
    public static int Vulcan_m() {
        return WrappedPacketOutEntityVelocity.Vulcan_M;
    }
    
    public static int Vulcan_v() {
        final int vulcan_m = Vulcan_m();
        try {
            if (vulcan_m == 0) {
                return 46;
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
        return 0;
    }
    
    static {
        c = Vulcan_a.a(4633118201228819521L, -8482765187726135166L, MethodHandles.lookup().lookupClass()).a(254272527296721L);
        if (Vulcan_m() == 0) {
            Vulcan_d(82);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
