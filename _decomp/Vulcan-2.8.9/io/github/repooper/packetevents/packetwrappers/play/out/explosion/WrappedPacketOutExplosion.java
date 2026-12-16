// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.explosion;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import java.util.ArrayList;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.util.List;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutExplosion extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_8;
    private static Constructor chunkPosConstructor;
    private static Constructor packetConstructor;
    private double x;
    private double y;
    private double z;
    private float strength;
    private List records;
    private float playerVelocityX;
    private float playerVelocityY;
    private float playerVelocityZ;
    private static int Vulcan_D;
    private static final long b;
    
    public WrappedPacketOutExplosion(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutExplosion(final Vector3d vector3d, final float strength, final List records, final Vector3f vector3f) {
        final long n = WrappedPacketOutExplosion.b ^ 0x692679E6F4E2L;
        this.x = vector3d.x;
        final int vulcan_N = Vulcan_N();
        this.y = vector3d.y;
        this.z = vector3d.z;
        this.strength = strength;
        this.records = records;
        this.playerVelocityX = vector3f.x;
        this.playerVelocityY = vector3f.y;
        int n2 = vulcan_N;
        try {
            this.playerVelocityZ = vector3f.z;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_y(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketOutExplosion(final double x, final double y, final double z, final float strength, final List records, final float playerVelocityX, final float playerVelocityY, final float playerVelocityZ) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.strength = strength;
        this.records = records;
        this.playerVelocityX = playerVelocityX;
        this.playerVelocityY = playerVelocityY;
        this.playerVelocityZ = playerVelocityZ;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int vulcan_N = Vulcan_N();
        WrappedPacketOutExplosion.v_1_8 = WrappedPacketOutExplosion.version.Vulcan_i(ServerVersion.v_1_8);
        final int n = vulcan_N;
        try {
            final Class vulcan_o = NMSUtils.Vulcan_o(new Object[] { "ChunkPosition" });
            Class clazz = null;
            int n2 = 0;
            Label_0119: {
                try {
                    WrappedPacketOutExplosion.packetConstructor = PacketTypeClasses$Play$Server.EXPLOSION.getConstructor(Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, List.class, NMSUtils.vec3DClass);
                    clazz = vulcan_o;
                    n2 = n;
                    if (longValue <= 0L) {
                        break Label_0119;
                    }
                    if (n2 == 0) {
                        break Label_0119;
                    }
                    if (clazz == null) {
                        return;
                    }
                }
                catch (final NoSuchMethodException ex) {
                    throw a(ex);
                }
            }
            final Class[] parameterTypes = new Class[n2];
            parameterTypes[0] = Integer.TYPE;
            parameterTypes[1] = Integer.TYPE;
            parameterTypes[2] = Integer.TYPE;
            WrappedPacketOutExplosion.chunkPosConstructor = clazz.getConstructor((Class[])parameterTypes);
        }
        catch (final NoSuchMethodException ex2) {}
    }
    
    public Vector3d Vulcan_g(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        try {
            if (this.packet != null) {
                return new Vector3d(this.readDouble(0), this.readDouble(1), this.readDouble(2));
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return new Vector3d(this.x, this.y, this.z);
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
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_Q:()I
        //    29: istore          5
        //    31: aload_0        
        //    32: iload           5
        //    34: ifne            118
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          92
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload_0        
        //    51: iconst_0       
        //    52: aload           4
        //    54: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    60: aload_0        
        //    61: iconst_1       
        //    62: aload           4
        //    64: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    67: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    70: aload_0        
        //    71: iconst_2       
        //    72: aload           4
        //    74: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    80: iload           5
        //    82: ifeq            126
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: aload           4
        //    95: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.x:D
        //   101: aload_0        
        //   102: aload           4
        //   104: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   107: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.y:D
        //   110: aload_0        
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: aload           4
        //   120: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   123: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.z:D
        //   126: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 97 04 07 00 2B 01 00 01 07 00 22 03 65 07 00 22 03 55 07 00 22 43 07 00 02 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     85     88     92     Ljava/lang/RuntimeException;
        //  50     111    114    118    Ljava/lang/RuntimeException;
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
    public double Vulcan_A(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_Q = Vulcan_Q();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_Q != 0) {
                    return wrappedPacketOutExplosion.x;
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
                    return this.readDouble(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.x;
    }
    
    @Deprecated
    public void Vulcan_o(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_Q:()I
        //    34: istore          6
        //    36: aload_0        
        //    37: iload           6
        //    39: ifne            81
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          73
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: dload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    61: iload           6
        //    63: ifeq            85
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: dload_2        
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.x:D
        //    85: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 97 03 04 01 00 01 07 00 22 03 4D 07 00 22 03 43 07 00 22 43 07 00 02 03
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
    
    @Deprecated
    public double Vulcan_E(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_Q = Vulcan_Q();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_Q != 0) {
                    return wrappedPacketOutExplosion.y;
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
                    return this.readDouble(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.y;
    }
    
    @Deprecated
    public void Vulcan_Z(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_Q:()I
        //    34: istore          6
        //    36: aload_0        
        //    37: iload           6
        //    39: ifne            81
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          73
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_1       
        //    57: dload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    61: iload           6
        //    63: ifeq            85
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: dload_2        
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.y:D
        //    85: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 97 03 04 01 00 01 07 00 22 03 4D 07 00 22 03 43 07 00 22 43 07 00 02 03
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
    
    @Deprecated
    public double Vulcan_i(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_Q = Vulcan_Q();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_Q != 0) {
                    return wrappedPacketOutExplosion.z;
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
                    return this.readDouble(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.z;
    }
    
    @Deprecated
    public void Vulcan_r(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_N:()I
        //    34: istore          6
        //    36: aload_0        
        //    37: iload           6
        //    39: ifeq            81
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          73
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_2       
        //    57: dload_2        
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeDouble:(ID)V
        //    61: iload           6
        //    63: ifne            85
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: dload_2        
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.z:D
        //    85: return         
        //    StackMapTable: 00 07 FF 00 33 00 05 07 00 02 07 00 97 03 04 01 00 01 07 00 22 03 4D 07 00 22 03 43 07 00 22 43 07 00 02 03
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
    
    public float Vulcan_W(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_N = Vulcan_N();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_N == 0) {
                    return wrappedPacketOutExplosion.strength;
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
                    return this.readFloat(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.strength;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_N:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    60: iload           5
        //    62: ifne            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.strength:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 97 04 02 01 00 01 07 00 22 03 4E 07 00 22 03 43 07 00 22 43 07 00 02 04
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
    
    public List Vulcan_K(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_N = Vulcan_N();
        Label_0220: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_N == 0) {
                    return wrappedPacketOutExplosion.records;
                }
                if (this.packet == null) {
                    break Label_0220;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final ArrayList list = new ArrayList();
            final List list2 = (List)this.readObject(0, List.class);
            List list4 = null;
            Label_0099: {
                Label_0085: {
                    List list3;
                    try {
                        list3 = (list4 = list2);
                        if (vulcan_N == 0) {
                            break Label_0099;
                        }
                        final boolean b = list3.isEmpty();
                        if (b) {
                            break Label_0085;
                        }
                        break Label_0085;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    try {
                        final boolean b = list3.isEmpty();
                        if (b) {
                            return new ArrayList();
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                list4 = list2;
            }
            final Iterator iterator = list4.iterator();
            ArrayList list5 = null;
        Label_0106:
            while (iterator.hasNext()) {
                final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(iterator.next()));
                final int int1 = wrappedPacket.readInt(0);
                final int int2 = wrappedPacket.readInt(1);
                final int int3 = wrappedPacket.readInt(2);
                try {
                    do {
                        if (n > 0L) {
                            list5 = list;
                            if (vulcan_N == 0) {
                                return list5;
                            }
                            list5.add(new Vector3i(int1, int2, int3));
                        }
                        if (vulcan_N == 0) {
                            continue;
                        }
                        continue Label_0106;
                    } while (n < 0L);
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
                break;
            }
            return list5;
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.records;
    }
    
    public void Vulcan_Q(final Object[] array) {
        final List records = (List)array[0];
        final long n = WrappedPacketOutExplosion.b ^ (long)array[1];
        final long l = n ^ 0x77FF48BD6B9L;
        final int vulcan_Q = Vulcan_Q();
        WrappedPacketOutExplosion wrappedPacketOutExplosion = null;
        Label_0270: {
            try {
                wrappedPacketOutExplosion = this;
                if (vulcan_Q != 0) {
                    break Label_0270;
                }
                if (this.packet == null) {
                    break Label_0270;
                }
            }
            catch (final InstantiationException ex) {
                throw a(ex);
            }
            final ArrayList list = new ArrayList();
            Label_0265: {
                int n2 = 0;
                for (final Vector3i vector3i : records) {
                    Object o = null;
                    try {
                        Object o2 = null;
                        Label_0190: {
                            Label_0126: {
                                try {
                                    n2 = vulcan_Q;
                                    if (n < 0L) {
                                        break Label_0265;
                                    }
                                    if (n2 != 0) {
                                        break Label_0265;
                                    }
                                    final boolean b = WrappedPacketOutExplosion.v_1_8;
                                    if (b) {
                                        break Label_0126;
                                    }
                                    break Label_0126;
                                }
                                catch (final InstantiationException ex2) {
                                    throw a(ex2);
                                }
                                try {
                                    final boolean b = WrappedPacketOutExplosion.v_1_8;
                                    if (b) {
                                        o2 = NMSUtils.Vulcan_d(new Object[] { vector3i });
                                        break Label_0190;
                                    }
                                }
                                catch (final InstantiationException ex3) {
                                    throw a(ex3);
                                }
                            }
                            o2 = WrappedPacketOutExplosion.chunkPosConstructor.newInstance(vector3i.x, vector3i.y, vector3i.z);
                        }
                        o = o2;
                    }
                    catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex4) {
                        ((Throwable)ex4).printStackTrace();
                    }
                    list.add(o);
                    if (vulcan_Q != 0) {
                        break;
                    }
                }
                this.Vulcan_u(new Object[] { List.class, l, 0, list });
                if (n >= 0L) {}
                try {
                    if (n2 == 0) {
                        return;
                    }
                    wrappedPacketOutExplosion = this;
                }
                catch (final InstantiationException ex5) {
                    throw a(ex5);
                }
            }
        }
        wrappedPacketOutExplosion.records = records;
    }
    
    public Vector3f Vulcan_J(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        try {
            if (this.packet != null) {
                return new Vector3f(this.readFloat(1), this.readFloat(2), this.readFloat(3));
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return new Vector3f(this.playerVelocityX, this.playerVelocityY, this.playerVelocityZ);
    }
    
    public void Vulcan_h(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3f;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_Q:()I
        //    28: istore          5
        //    30: aload_0        
        //    31: iload           5
        //    33: ifne            112
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          88
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_1       
        //    51: aload_2        
        //    52: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.x:F
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    58: aload_0        
        //    59: iconst_2       
        //    60: aload_2        
        //    61: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.y:F
        //    64: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    67: aload_0        
        //    68: iconst_3       
        //    69: aload_2        
        //    70: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.z:F
        //    73: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    76: iload           5
        //    78: ifeq            119
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: aload_0        
        //    89: aload_2        
        //    90: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.x:F
        //    93: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityX:F
        //    96: aload_0        
        //    97: aload_2        
        //    98: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.y:F
        //   101: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityY:F
        //   104: aload_0        
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: aload_2        
        //   113: getfield        io/github/repooper/packetevents/utils/vector/Vector3f.z:F
        //   116: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityZ:F
        //   119: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 97 07 00 3E 04 01 00 01 07 00 22 03 62 07 00 22 03 53 07 00 22 43 07 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     81     84     88     Ljava/lang/RuntimeException;
        //  49     105    108    112    Ljava/lang/RuntimeException;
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
    
    @Deprecated
    public float Vulcan_e(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_N = Vulcan_N();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_N == 0) {
                    return wrappedPacketOutExplosion.playerVelocityX;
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
                    return this.readFloat(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.playerVelocityX;
    }
    
    @Deprecated
    public void Vulcan_X(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_N:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    60: iload           5
        //    62: ifne            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityX:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 97 04 02 01 00 01 07 00 22 03 4E 07 00 22 03 43 07 00 22 43 07 00 02 04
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
    
    @Deprecated
    public float Vulcan_f(final Object[] array) {
        final long n = ((long)(int)array[0] << 32 | (long)(int)array[1] << 32 >>> 32) ^ WrappedPacketOutExplosion.b;
        final int vulcan_N = Vulcan_N();
        Label_0066: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_N == 0) {
                    return wrappedPacketOutExplosion.playerVelocityY;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0066;
                }
                break Label_0066;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.playerVelocityY;
    }
    
    @Deprecated
    public void Vulcan_p(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_N:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_2       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityY:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 97 02 04 01 00 01 07 00 22 03 4D 07 00 22 03 43 07 00 22 43 07 00 02 03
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
    
    @Deprecated
    public float Vulcan_g(final Object[] array) {
        final long n = WrappedPacketOutExplosion.b ^ (long)array[0];
        final int vulcan_Q = Vulcan_Q();
        Label_0042: {
            try {
                final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
                if (vulcan_Q != 0) {
                    return wrappedPacketOutExplosion.playerVelocityZ;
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
                    return this.readFloat(3);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutExplosion wrappedPacketOutExplosion = this;
        return wrappedPacketOutExplosion.playerVelocityZ;
    }
    
    @Deprecated
    public void Vulcan_P(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.Vulcan_N:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_3       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.writeFloat:(IF)V
        //    60: iload           5
        //    62: ifne            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/explosion/WrappedPacketOutExplosion.playerVelocityZ:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 97 04 02 01 00 01 07 00 22 03 4E 07 00 22 03 43 07 00 22 43 07 00 02 04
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
        final long n = WrappedPacketOutExplosion.b ^ 0x502E943E00D6L;
        final long n2 = n ^ 0x642820321746L;
        final long l = n ^ 0x441CC18CC8D9L;
        final long i = n ^ 0x33D23178E48CL;
        final ArrayList list = new ArrayList();
        final int vulcan_N = Vulcan_N();
        final Iterator iterator = this.Vulcan_K(new Object[] { l }).iterator();
        final int n3 = vulcan_N;
        while (iterator.hasNext()) {
            final Vector3i vector3i = (Vector3i)iterator.next();
            Object o = null;
            Label_0162: {
                try {
                    if (WrappedPacketOutExplosion.v_1_8) {
                        o = NMSUtils.Vulcan_d(new Object[] { vector3i });
                        break Label_0162;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                o = WrappedPacketOutExplosion.chunkPosConstructor.newInstance(vector3i.x, vector3i.y, vector3i.z);
            }
            list.add(o);
            if (n3 == 0) {
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
                break;
            }
        }
        final Vector3f vulcan_J = this.Vulcan_J(new Object[] { n2 });
        final Vector3f vulcan_J2 = this.Vulcan_J(new Object[] { n2 });
        return WrappedPacketOutExplosion.packetConstructor.newInstance(vulcan_J2.x, vulcan_J2.y, vulcan_J2.z, this.Vulcan_W(new Object[] { i }), list, NMSUtils.Vulcan_a(new Object[] { vulcan_J }));
    }
    
    public static void Vulcan_y(final int vulcan_D) {
        WrappedPacketOutExplosion.Vulcan_D = vulcan_D;
    }
    
    public static int Vulcan_Q() {
        return WrappedPacketOutExplosion.Vulcan_D;
    }
    
    public static int Vulcan_N() {
        final int vulcan_Q = Vulcan_Q();
        try {
            if (vulcan_Q == 0) {
                return 60;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(222459941743004968L, 703382510282355760L, MethodHandles.lookup().lookupClass()).a(200487024611630L);
        if (Vulcan_Q() != 0) {
            Vulcan_y(111);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
