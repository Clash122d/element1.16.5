// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.position;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import java.util.Optional;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.HashSet;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.util.Set;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketOutPosition extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_8;
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static byte constructorMode;
    private static Class enumPlayerTeleportFlagsClass;
    private Vector3d position;
    private float yaw;
    private float pitch;
    private Set relativeFlags;
    private int teleportID;
    private boolean onGround;
    private static String[] Vulcan_Z;
    private static final long b;
    
    public WrappedPacketOutPosition(final NMSPacket nmsPacket) {
        super(nmsPacket);
        this.relativeFlags = new HashSet();
    }
    
    @Deprecated
    public WrappedPacketOutPosition(final double n, final double n2, final double n3, final float yaw, final float pitch, final boolean onGround, final Set relativeFlags) {
        this.position = new Vector3d(n, n2, n3);
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
        this.relativeFlags = relativeFlags;
    }
    
    @Deprecated
    public WrappedPacketOutPosition(final double n, final double n2, final double n3, final float yaw, final float pitch, final Set relativeFlags) {
        this.position = new Vector3d(n, n2, n3);
        this.yaw = yaw;
        this.pitch = pitch;
        this.relativeFlags = relativeFlags;
    }
    
    public WrappedPacketOutPosition(final double n, final double n2, final double n3, final float yaw, final float pitch, final Set relativeFlags, final int teleportID) {
        final long n4 = WrappedPacketOutPosition.b ^ 0x6A13FE90583L;
        Vulcan_f();
        try {
            this.position = new Vector3d(n, n2, n3);
            this.yaw = yaw;
            this.pitch = pitch;
            this.relativeFlags = relativeFlags;
            this.teleportID = teleportID;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_s(new String[5]);
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketOutPosition(final Vector3d position, final float yaw, final float pitch, final Set relativeFlags, final int teleportID) {
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
        this.relativeFlags = relativeFlags;
        this.teleportID = teleportID;
    }
    
    public WrappedPacketOutPosition(final Vector3d position, final float yaw, final float pitch, final Set relativeFlags, final int teleportID, final boolean onGround) {
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
        this.relativeFlags = relativeFlags;
        this.teleportID = teleportID;
        this.onGround = onGround;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long l = (long)array[0] ^ 0xD3684CF7602L;
        final String[] vulcan_f = Vulcan_f();
        WrappedPacketOutPosition.v_1_8 = WrappedPacketOutPosition.version.Vulcan_i(ServerVersion.v_1_8);
        final String[] array2 = vulcan_f;
        WrappedPacketOutPosition.v_1_17 = WrappedPacketOutPosition.version.Vulcan_i(ServerVersion.v_1_17);
        WrappedPacketOutPosition.enumPlayerTeleportFlagsClass = SubclassUtil.Vulcan_e(new Object[] { l, PacketTypeClasses$Play$Server.POSITION, "EnumPlayerTeleportFlags" });
        try {
            WrappedPacketOutPosition.packetConstructor = PacketTypeClasses$Play$Server.POSITION.getConstructor(Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Boolean.TYPE, Byte.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            WrappedPacketOutPosition.constructorMode = 1;
            try {
                WrappedPacketOutPosition.packetConstructor = PacketTypeClasses$Play$Server.POSITION.getConstructor(Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Set.class);
            }
            catch (final NoSuchMethodException ex2) {
                WrappedPacketOutPosition.constructorMode = 2;
                try {
                    WrappedPacketOutPosition.packetConstructor = PacketTypeClasses$Play$Server.POSITION.getConstructor(Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Set.class, Integer.TYPE);
                }
                catch (final NoSuchMethodException ex3) {
                    WrappedPacketOutPosition.constructorMode = 3;
                    try {
                        WrappedPacketOutPosition.packetConstructor = PacketTypeClasses$Play$Server.POSITION.getConstructor(Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Set.class, Integer.TYPE, Boolean.TYPE);
                    }
                    catch (final NoSuchMethodException ex4) {
                        throw new IllegalStateException("Failed to locate a supported constructor of the PacketPlayOutPosition packet class.");
                    }
                }
            }
        }
        if (array2 == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public Optional Vulcan_p(final Object[] array) {
        final long n = ((long)(int)array[0] << 48 | (long)(int)array[1] << 48 >>> 16 | (long)(int)array[2] << 32 >>> 32) ^ WrappedPacketOutPosition.b;
        final String[] vulcan_f = Vulcan_f();
        Label_0119: {
            Label_0100: {
                Label_0089: {
                    boolean v_1_8;
                    try {
                        v_1_8 = WrappedPacketOutPosition.v_1_8;
                        if (vulcan_f == null) {
                            break Label_0089;
                        }
                        if (!v_1_8) {
                            break Label_0100;
                        }
                    }
                    catch (final IllegalStateException ex) {
                        throw a(ex);
                    }
                    final boolean v_1_9 = WrappedPacketOutPosition.v_1_17;
                    try {
                        if (!v_1_8) {
                            return Optional.empty();
                        }
                    }
                    catch (final IllegalStateException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final WrappedPacketOutPosition wrappedPacketOutPosition = this;
                    if (vulcan_f == null) {
                        return Optional.of(wrappedPacketOutPosition.onGround);
                    }
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        break Label_0119;
                    }
                    break Label_0119;
                }
                catch (final IllegalStateException ex3) {
                    throw a(ex3);
                }
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readBoolean(0));
                }
            }
            catch (final IllegalStateException ex4) {
                throw a(ex4);
            }
        }
        final WrappedPacketOutPosition wrappedPacketOutPosition = this;
        return Optional.of(wrappedPacketOutPosition.onGround);
    }
    
    public void Vulcan_f(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.v_1_8:Z
        //    36: aload           5
        //    38: ifnull          54
        //    41: ifeq            58
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.v_1_17:Z
        //    54: ifne            58
        //    57: return         
        //    58: aload_0        
        //    59: aload           5
        //    61: ifnull          103
        //    64: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    67: ifnull          95
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_0       
        //    79: iload_2        
        //    80: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeBoolean:(IZ)V
        //    83: aload           5
        //    85: ifnonnull       107
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: aload_0        
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   102: athrow         
        //   103: iload_2        
        //   104: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.onGround:Z
        //   107: return         
        //    StackMapTable: 00 0B FF 00 2F 00 05 07 00 02 07 00 A7 01 04 07 00 56 00 01 07 00 3D 03 42 01 03 4E 07 00 3D 03 4D 07 00 3D 03 43 07 00 3D 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  33     44     47     51     Ljava/lang/IllegalStateException;
        //  58     70     73     77     Ljava/lang/IllegalStateException;
        //  64     88     91     95     Ljava/lang/IllegalStateException;
        //  77     96     99     103    Ljava/lang/IllegalStateException;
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
    
    public byte Vulcan_G(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          48956406312757
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    30: iconst_0       
        //    31: istore          7
        //    33: astore          6
        //    35: aload_0        
        //    36: aload           6
        //    38: ifnull          215
        //    41: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    44: ifnull          207
        //    47: goto            54
        //    50: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    53: athrow         
        //    54: lload_2        
        //    55: lconst_0       
        //    56: lcmp           
        //    57: ifle            105
        //    60: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    63: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    66: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    69: aload           6
        //    71: ifnull          103
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: ifeq            110
        //    84: goto            91
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    90: athrow         
        //    91: aload_0        
        //    92: iconst_0       
        //    93: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.readByte:(I)B
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   102: athrow         
        //   103: istore          7
        //   105: aload           6
        //   107: ifnonnull       293
        //   110: aload_0        
        //   111: lload           4
        //   113: iconst_1       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x2         
        //   118: dup_x2         
        //   119: pop            
        //   120: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   123: iconst_0       
        //   124: swap           
        //   125: aastore        
        //   126: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_p:([Ljava/lang/Object;)Ljava/util/Set;
        //   129: astore          8
        //   131: aload           8
        //   133: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   138: astore          9
        //   140: aload           9
        //   142: invokeinterface java/util/Iterator.hasNext:()Z
        //   147: ifeq            202
        //   150: aload           9
        //   152: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   157: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   160: astore          10
        //   162: iload           7
        //   164: aload           10
        //   166: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   169: ior            
        //   170: i2b            
        //   171: istore          7
        //   173: aload           6
        //   175: lload_2        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            186
        //   181: ifnull          293
        //   184: aload           6
        //   186: ifnonnull       140
        //   189: lload_2        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            173
        //   195: goto            202
        //   198: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   201: athrow         
        //   202: aload           6
        //   204: ifnonnull       293
        //   207: aload_0        
        //   208: goto            215
        //   211: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   214: athrow         
        //   215: lload           4
        //   217: iconst_1       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   227: iconst_0       
        //   228: swap           
        //   229: aastore        
        //   230: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_p:([Ljava/lang/Object;)Ljava/util/Set;
        //   233: astore          8
        //   235: aload           8
        //   237: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   242: astore          9
        //   244: aload           9
        //   246: invokeinterface java/util/Iterator.hasNext:()Z
        //   251: ifeq            293
        //   254: aload           9
        //   256: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   261: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   264: astore          10
        //   266: lload_2        
        //   267: lconst_0       
        //   268: lcmp           
        //   269: ifle            288
        //   272: iload           7
        //   274: aload           10
        //   276: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   279: ior            
        //   280: i2b            
        //   281: aload           6
        //   283: ifnull          295
        //   286: istore          7
        //   288: aload           6
        //   290: ifnonnull       244
        //   293: iload           7
        //   295: ireturn        
        //    StackMapTable: 00 16 FF 00 32 00 06 07 00 02 07 00 A7 04 04 07 00 56 01 00 01 07 00 3D 03 56 07 00 3D 43 01 45 07 00 3D 03 47 07 00 3D 43 01 01 04 FD 00 1D 07 00 55 07 00 EB FC 00 20 07 00 F4 4C 07 00 56 4B 07 00 3D FA 00 03 F9 00 04 43 07 00 3D 43 07 00 02 FD 00 1C 07 00 55 07 00 EB FC 00 2B 07 00 F4 F8 00 04 41 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  35     47     50     54     Ljava/lang/IllegalStateException;
        //  41     74     77     81     Ljava/lang/IllegalStateException;
        //  54     84     87     91     Ljava/lang/IllegalStateException;
        //  81     96     99     103    Ljava/lang/IllegalStateException;
        //  173    189    198    202    Ljava/lang/IllegalStateException;
        //  202    208    211    215    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0054:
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
    
    public void Vulcan_G(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: lload_2        
        //    30: dup2           
        //    31: ldc2_w          14690441153504
        //    34: lxor           
        //    35: lstore          5
        //    37: dup2           
        //    38: ldc2_w          107809113891010
        //    41: lxor           
        //    42: lstore          7
        //    44: pop2           
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    48: astore          9
        //    50: aload_0        
        //    51: aload           9
        //    53: ifnull          317
        //    56: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    59: ifnull          309
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    72: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    75: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    78: ifeq            107
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: iload           4
        //    92: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeByte:(IB)V
        //    95: aload           9
        //    97: ifnonnull       413
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: new             Ljava/util/HashSet;
        //   110: dup            
        //   111: invokespecial   java/util/HashSet.<init>:()V
        //   114: astore          10
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   119: astore          11
        //   121: aload           11
        //   123: arraylength    
        //   124: istore          12
        //   126: iconst_0       
        //   127: istore          13
        //   129: iload           13
        //   131: iload           12
        //   133: if_icmpge       256
        //   136: aload           11
        //   138: iload           13
        //   140: aaload         
        //   141: astore          14
        //   143: aload           9
        //   145: lload_2        
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            306
        //   151: ifnull          304
        //   154: aload           9
        //   156: lload_2        
        //   157: lconst_0       
        //   158: lcmp           
        //   159: iflt            253
        //   162: ifnull          251
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: iload           4
        //   174: aload           14
        //   176: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   179: iand           
        //   180: aload           14
        //   182: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   185: if_icmpne       248
        //   188: goto            195
        //   191: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: aload           10
        //   197: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.enumPlayerTeleportFlagsClass:Ljava/lang/Class;
        //   200: aload           14
        //   202: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.name:()Ljava/lang/String;
        //   205: lload           5
        //   207: dup2_x1        
        //   208: pop2           
        //   209: iconst_3       
        //   210: anewarray       Ljava/lang/Object;
        //   213: dup_x1         
        //   214: swap           
        //   215: iconst_2       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   224: iconst_1       
        //   225: swap           
        //   226: aastore        
        //   227: dup_x1         
        //   228: swap           
        //   229: iconst_0       
        //   230: swap           
        //   231: aastore        
        //   232: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   235: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            248
        //   244: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   247: athrow         
        //   248: iinc            13, 1
        //   251: aload           9
        //   253: ifnonnull       129
        //   256: aload_0        
        //   257: ldc             Ljava/util/Set;.class
        //   259: lload           7
        //   261: iconst_0       
        //   262: aload           10
        //   264: iconst_4       
        //   265: anewarray       Ljava/lang/Object;
        //   268: dup_x1         
        //   269: swap           
        //   270: iconst_3       
        //   271: swap           
        //   272: aastore        
        //   273: dup_x1         
        //   274: swap           
        //   275: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   278: iconst_2       
        //   279: swap           
        //   280: aastore        
        //   281: dup_x2         
        //   282: dup_x2         
        //   283: pop            
        //   284: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   287: iconst_1       
        //   288: swap           
        //   289: aastore        
        //   290: dup_x1         
        //   291: swap           
        //   292: iconst_0       
        //   293: swap           
        //   294: aastore        
        //   295: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_u:([Ljava/lang/Object;)V
        //   298: lload_2        
        //   299: lconst_0       
        //   300: lcmp           
        //   301: ifle            304
        //   304: aload           9
        //   306: ifnonnull       413
        //   309: aload_0        
        //   310: goto            317
        //   313: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   316: athrow         
        //   317: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.relativeFlags:Ljava/util/Set;
        //   320: invokeinterface java/util/Set.clear:()V
        //   325: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   328: astore          10
        //   330: aload           10
        //   332: arraylength    
        //   333: istore          11
        //   335: iconst_0       
        //   336: istore          12
        //   338: iload           12
        //   340: iload           11
        //   342: if_icmpge       413
        //   345: aload           10
        //   347: iload           12
        //   349: aaload         
        //   350: astore          13
        //   352: aload           9
        //   354: lload_2        
        //   355: lconst_0       
        //   356: lcmp           
        //   357: ifle            410
        //   360: ifnull          408
        //   363: iload           4
        //   365: aload           13
        //   367: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   370: iand           
        //   371: aload           13
        //   373: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   376: if_icmpne       405
        //   379: goto            386
        //   382: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   385: athrow         
        //   386: aload_0        
        //   387: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.relativeFlags:Ljava/util/Set;
        //   390: aload           13
        //   392: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   397: pop            
        //   398: goto            405
        //   401: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   404: athrow         
        //   405: iinc            12, 1
        //   408: aload           9
        //   410: ifnonnull       338
        //   413: return         
        //    StackMapTable: 00 1D FF 00 41 00 07 07 00 02 07 00 A7 04 01 04 04 07 00 56 00 01 07 00 3D 03 4E 07 00 3D 03 4E 07 00 3D 03 FF 00 15 00 0B 07 00 02 07 00 A7 04 01 04 04 07 00 56 07 00 24 07 01 05 01 01 00 00 FF 00 26 00 0C 07 00 02 07 00 A7 04 01 04 04 07 00 56 07 00 24 07 01 05 01 01 07 00 F4 00 01 07 00 3D 03 52 07 00 3D 03 70 07 00 3D 03 02 41 07 00 56 FA 00 02 2F 41 07 00 56 FF 00 02 00 07 07 00 02 07 00 A7 04 01 04 04 07 00 56 00 00 43 07 00 3D 43 07 00 02 FE 00 14 07 01 05 01 01 FF 00 2B 00 0B 07 00 02 07 00 A7 04 01 04 04 07 00 56 07 01 05 01 01 07 00 F4 00 01 07 00 3D 03 4E 07 00 3D 03 02 41 07 00 56 FF 00 02 00 07 07 00 02 07 00 A7 04 01 04 04 07 00 56 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  50     62     65     69     Ljava/lang/IllegalStateException;
        //  56     81     84     88     Ljava/lang/IllegalStateException;
        //  69     100    103    107    Ljava/lang/IllegalStateException;
        //  143    165    168    172    Ljava/lang/IllegalStateException;
        //  154    188    191    195    Ljava/lang/IllegalStateException;
        //  172    241    244    248    Ljava/lang/IllegalStateException;
        //  304    310    313    317    Ljava/lang/IllegalStateException;
        //  352    379    382    386    Ljava/lang/IllegalStateException;
        //  363    398    401    405    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    public Set Vulcan_p(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          302
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          301
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: new             Ljava/util/HashSet;
        //    45: dup            
        //    46: invokespecial   java/util/HashSet.<init>:()V
        //    49: astore          5
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    54: aload           4
        //    56: ifnull          217
        //    59: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    62: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    65: ifeq            203
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: iconst_0       
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.readByte:(I)B
        //    80: istore          6
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //    85: astore          7
        //    87: aload           7
        //    89: arraylength    
        //    90: istore          8
        //    92: iconst_0       
        //    93: istore          9
        //    95: iload           9
        //    97: iload           8
        //    99: if_icmpge       186
        //   102: aload           7
        //   104: iload           9
        //   106: aaload         
        //   107: astore          10
        //   109: aload           4
        //   111: lload_2        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            122
        //   117: ifnull          298
        //   120: aload           4
        //   122: lload_2        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: ifle            183
        //   128: ifnull          181
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   137: athrow         
        //   138: iload           6
        //   140: aload           10
        //   142: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   145: iand           
        //   146: aload           10
        //   148: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   151: if_icmpne       178
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: aload           5
        //   163: aload           10
        //   165: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   170: pop            
        //   171: goto            178
        //   174: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   177: athrow         
        //   178: iinc            9, 1
        //   181: aload           4
        //   183: ifnonnull       95
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            298
        //   192: aload           4
        //   194: lload_2        
        //   195: lconst_0       
        //   196: lcmp           
        //   197: iflt            210
        //   200: ifnonnull       298
        //   203: aload_0        
        //   204: iconst_0       
        //   205: ldc             Ljava/util/Set;.class
        //   207: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   210: goto            217
        //   213: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   216: athrow         
        //   217: checkcast       Ljava/util/Set;
        //   220: astore          6
        //   222: aload           6
        //   224: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   229: astore          7
        //   231: aload           7
        //   233: invokeinterface java/util/Iterator.hasNext:()Z
        //   238: ifeq            298
        //   241: aload           7
        //   243: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   248: checkcast       Ljava/lang/Enum;
        //   251: astore          8
        //   253: lload_2        
        //   254: lconst_0       
        //   255: lcmp           
        //   256: iflt            280
        //   259: aload           5
        //   261: aload           4
        //   263: ifnull          300
        //   266: aload           8
        //   268: invokevirtual   java/lang/Enum.name:()Ljava/lang/String;
        //   271: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.valueOf:(Ljava/lang/String;)Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   274: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   279: pop            
        //   280: aload           4
        //   282: ifnonnull       231
        //   285: lload_2        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: ifle            253
        //   291: goto            298
        //   294: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: aload           5
        //   300: areturn        
        //   301: aload_0        
        //   302: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.relativeFlags:Ljava/util/Set;
        //   305: areturn        
        //    StackMapTable: 00 1B FF 00 26 00 04 07 00 02 07 00 A7 04 07 00 56 00 01 07 00 3D 03 FF 00 1C 00 05 07 00 02 07 00 A7 04 07 00 56 07 00 24 00 01 07 00 3D 03 FF 00 13 00 09 07 00 02 07 00 A7 04 07 00 56 07 00 24 01 07 01 05 01 01 00 00 FF 00 1A 00 0A 07 00 02 07 00 A7 04 07 00 56 07 00 24 01 07 01 05 01 01 07 00 F4 00 01 07 00 56 4B 07 00 3D 03 52 07 00 3D 03 4C 07 00 3D 03 02 41 07 00 56 FA 00 02 FF 00 10 00 05 07 00 02 07 00 A7 04 07 00 56 07 00 24 00 00 46 07 00 83 42 07 00 3D 43 07 00 83 FD 00 0D 07 00 55 07 00 EB FC 00 15 07 01 22 1A 4D 07 00 3D FF 00 03 00 07 07 00 02 07 00 A7 04 07 00 56 07 00 24 00 07 00 83 00 00 41 07 00 24 F8 00 00 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  23     35     38     42     Ljava/lang/IllegalStateException;
        //  51     68     71     75     Ljava/lang/IllegalStateException;
        //  109    131    134    138    Ljava/lang/IllegalStateException;
        //  120    154    157    161    Ljava/lang/IllegalStateException;
        //  138    171    174    178    Ljava/lang/IllegalStateException;
        //  186    210    213    217    Ljava/lang/IllegalStateException;
        //  253    285    294    298    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0122:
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
    
    public void Vulcan_o(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/Set;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          105570211870154
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          16848545586920
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    45: astore          9
        //    47: aload_0        
        //    48: aload           9
        //    50: ifnull          353
        //    53: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    56: ifnull          345
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    69: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    72: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    75: aload           9
        //    77: ifnull          98
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: ifeq            183
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iconst_0       
        //    98: istore          10
        //   100: aload           4
        //   102: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   107: astore          11
        //   109: aload           11
        //   111: invokeinterface java/util/Iterator.hasNext:()Z
        //   116: ifeq            171
        //   119: aload           11
        //   121: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   126: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   129: astore          12
        //   131: iload           10
        //   133: aload           12
        //   135: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.maskFlag:B
        //   138: ior            
        //   139: i2b            
        //   140: istore          10
        //   142: aload           9
        //   144: lload_2        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: ifle            180
        //   150: ifnull          178
        //   153: aload           9
        //   155: ifnonnull       109
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            142
        //   164: goto            171
        //   167: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   170: athrow         
        //   171: aload_0        
        //   172: iconst_0       
        //   173: iload           10
        //   175: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeByte:(IB)V
        //   178: aload           9
        //   180: ifnonnull       358
        //   183: new             Ljava/util/HashSet;
        //   186: dup            
        //   187: invokespecial   java/util/HashSet.<init>:()V
        //   190: astore          10
        //   192: aload           4
        //   194: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   199: astore          11
        //   201: aload           11
        //   203: invokeinterface java/util/Iterator.hasNext:()Z
        //   208: ifeq            298
        //   211: aload           11
        //   213: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   218: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags;
        //   221: astore          12
        //   223: aload           10
        //   225: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.enumPlayerTeleportFlagsClass:Ljava/lang/Class;
        //   228: aload           12
        //   230: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition$PlayerTeleportFlags.name:()Ljava/lang/String;
        //   233: lload           5
        //   235: dup2_x1        
        //   236: pop2           
        //   237: iconst_3       
        //   238: anewarray       Ljava/lang/Object;
        //   241: dup_x1         
        //   242: swap           
        //   243: iconst_2       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   252: iconst_1       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x1         
        //   256: swap           
        //   257: iconst_0       
        //   258: swap           
        //   259: aastore        
        //   260: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   263: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   268: pop            
        //   269: aload           9
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: ifle            342
        //   277: ifnull          340
        //   280: aload           9
        //   282: ifnonnull       201
        //   285: lload_2        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: iflt            269
        //   291: goto            298
        //   294: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: aload_0        
        //   299: ldc             Ljava/util/Set;.class
        //   301: lload           7
        //   303: iconst_0       
        //   304: aload           10
        //   306: iconst_4       
        //   307: anewarray       Ljava/lang/Object;
        //   310: dup_x1         
        //   311: swap           
        //   312: iconst_3       
        //   313: swap           
        //   314: aastore        
        //   315: dup_x1         
        //   316: swap           
        //   317: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   320: iconst_2       
        //   321: swap           
        //   322: aastore        
        //   323: dup_x2         
        //   324: dup_x2         
        //   325: pop            
        //   326: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   329: iconst_1       
        //   330: swap           
        //   331: aastore        
        //   332: dup_x1         
        //   333: swap           
        //   334: iconst_0       
        //   335: swap           
        //   336: aastore        
        //   337: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_u:([Ljava/lang/Object;)V
        //   340: aload           9
        //   342: ifnonnull       358
        //   345: aload_0        
        //   346: goto            353
        //   349: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   352: athrow         
        //   353: aload           4
        //   355: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.relativeFlags:Ljava/util/Set;
        //   358: return         
        //    StackMapTable: 00 18 FF 00 3E 00 07 07 00 02 07 00 A7 04 07 00 55 04 04 07 00 56 00 01 07 00 3D 03 50 07 00 3D 43 01 45 07 00 3D 03 40 01 FD 00 0A 01 07 00 EB FC 00 20 07 00 F4 58 07 00 3D FA 00 03 06 41 07 00 56 F9 00 02 FD 00 11 07 00 24 07 00 EB FC 00 43 07 00 F4 58 07 00 3D FA 00 03 29 41 07 00 56 F9 00 02 43 07 00 3D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  47     59     62     66     Ljava/lang/IllegalStateException;
        //  53     80     83     87     Ljava/lang/IllegalStateException;
        //  66     90     93     97     Ljava/lang/IllegalStateException;
        //  142    158    167    171    Ljava/lang/IllegalStateException;
        //  223    285    294    298    Ljava/lang/IllegalStateException;
        //  340    346    349    353    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0066:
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
    
    public Vector3d Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutPosition.b ^ (long)array[0];
        final String[] vulcan_f = Vulcan_f();
        Label_0077: {
            try {
                final WrappedPacketOutPosition wrappedPacketOutPosition = this;
                if (vulcan_f == null) {
                    return wrappedPacketOutPosition.position;
                }
                if (this.packet == null) {
                    break Label_0077;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return new Vector3d(this.readDouble(0), this.readDouble(1), this.readDouble(2));
        }
        final WrappedPacketOutPosition wrappedPacketOutPosition = this;
        return wrappedPacketOutPosition.position;
    }
    
    public void Vulcan_N(final Object[] p0) {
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
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: aload           5
        //    34: ifnull          100
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          92
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload_0        
        //    51: iconst_0       
        //    52: aload           4
        //    54: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeDouble:(ID)V
        //    60: aload_0        
        //    61: iconst_1       
        //    62: aload           4
        //    64: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    67: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeDouble:(ID)V
        //    70: aload_0        
        //    71: iconst_2       
        //    72: aload           4
        //    74: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeDouble:(ID)V
        //    80: aload           5
        //    82: ifnonnull       105
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload           4
        //   102: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   105: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 A7 04 07 00 2E 07 00 56 00 01 07 00 3D 03 65 07 00 3D 03 43 07 00 3D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  31     43     46     50     Ljava/lang/IllegalStateException;
        //  37     85     88     92     Ljava/lang/IllegalStateException;
        //  50     93     96     100    Ljava/lang/IllegalStateException;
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
    
    public float Vulcan__(final Object[] array) {
        final long n = WrappedPacketOutPosition.b ^ (long)array[0];
        final String[] vulcan_f = Vulcan_f();
        Label_0042: {
            try {
                final WrappedPacketOutPosition wrappedPacketOutPosition = this;
                if (vulcan_f == null) {
                    return wrappedPacketOutPosition.yaw;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(0);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutPosition wrappedPacketOutPosition = this;
        return wrappedPacketOutPosition.yaw;
    }
    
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeFloat:(IF)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.yaw:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 A7 02 04 07 00 56 00 01 07 00 3D 03 4D 07 00 3D 03 43 07 00 3D 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  33     45     48     52     Ljava/lang/IllegalStateException;
        //  39     63     66     70     Ljava/lang/IllegalStateException;
        //  52     71     74     78     Ljava/lang/IllegalStateException;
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
    
    public float Vulcan_Y(final Object[] array) {
        final long n = WrappedPacketOutPosition.b ^ (long)array[0];
        final String[] vulcan_f = Vulcan_f();
        Label_0042: {
            try {
                final WrappedPacketOutPosition wrappedPacketOutPosition = this;
                if (vulcan_f == null) {
                    return wrappedPacketOutPosition.pitch;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(1);
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutPosition wrappedPacketOutPosition = this;
        return wrappedPacketOutPosition.pitch;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeFloat:(IF)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.pitch:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 A7 04 02 07 00 56 00 01 07 00 3D 03 4E 07 00 3D 03 43 07 00 3D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  34     46     49     53     Ljava/lang/IllegalStateException;
        //  40     65     68     72     Ljava/lang/IllegalStateException;
        //  53     73     76     80     Ljava/lang/IllegalStateException;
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
    
    public Optional Vulcan_G(final Object[] array) {
        final long n = WrappedPacketOutPosition.b ^ (long)array[0];
        final String[] vulcan_f = Vulcan_f();
        try {
            if (WrappedPacketOutPosition.version.Vulcan_S(ServerVersion.v_1_9)) {
                return Optional.empty();
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        Label_0062: {
            try {
                final WrappedPacketOutPosition wrappedPacketOutPosition = this;
                if (vulcan_f == null) {
                    return Optional.of(wrappedPacketOutPosition.teleportID);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0062;
                }
                break Label_0062;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readInt(0));
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutPosition wrappedPacketOutPosition = this;
        return Optional.of(wrappedPacketOutPosition.teleportID);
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
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.Vulcan_f:()[Ljava/lang/String;
        //    32: astore          5
        //    34: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    37: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    40: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    43: ifeq            51
        //    46: return         
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: aload_0        
        //    52: aload           5
        //    54: ifnull          97
        //    57: getfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    60: ifnull          89
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: iconst_0       
        //    72: iload           4
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.writeInt:(II)V
        //    77: aload           5
        //    79: ifnonnull       102
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iload           4
        //    99: putfield        io/github/repooper/packetevents/packetwrappers/play/out/position/WrappedPacketOutPosition.teleportID:I
        //   102: return         
        //    StackMapTable: 00 09 FF 00 2F 00 05 07 00 02 07 00 A7 04 01 07 00 56 00 01 07 00 3D 03 4E 07 00 3D 03 4E 07 00 3D 03 43 07 00 3D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  34     47     47     51     Ljava/lang/IllegalStateException;
        //  51     63     66     70     Ljava/lang/IllegalStateException;
        //  57     82     85     89     Ljava/lang/IllegalStateException;
        //  70     90     93     97     Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0070:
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
        final long n = WrappedPacketOutPosition.b ^ 0x6D169AD8489CL;
        final long n2 = n ^ 0x16427D4DB60DL;
        final long l = n ^ 0x3892942887EEL;
        final long i = n ^ 0x86720DB2593L;
        final long n3 = n ^ 0x7AE434540296L;
        final long n4 = n ^ 0x5611E5E01870L;
        final int n5 = (int)(n4 >>> 48);
        final int n6 = (int)(n4 << 16 >>> 48);
        final int n7 = (int)(n4 << 32 >>> 32);
        final long j = n ^ 0x5C28EDC2FAE0L;
        final long n8 = n ^ 0x1C19072EB0CCL;
        final long k = n ^ 0x67E7E16E13B0L;
        final String[] vulcan_f = Vulcan_f();
        final HashSet set = new HashSet();
        final String[] array = vulcan_f;
        if (WrappedPacketOutPosition.constructorMode != 0) {
            final Iterator iterator = this.Vulcan_p(new Object[] { l }).iterator();
            while (iterator.hasNext()) {
                set.add(EnumUtil.Vulcan_V(new Object[] { WrappedPacketOutPosition.enumPlayerTeleportFlagsClass, i, ((WrappedPacketOutPosition$PlayerTeleportFlags)iterator.next()).name() }));
                if (array == null) {
                    break;
                }
            }
        }
        final Vector3d vulcan_t = this.Vulcan_t(new Object[] { j });
        try {
            switch (WrappedPacketOutPosition.constructorMode) {
                case 0: {
                    return WrappedPacketOutPosition.packetConstructor.newInstance(vulcan_t.x, vulcan_t.y, vulcan_t.z, this.Vulcan__(new Object[] { n3 }), this.Vulcan_Y(new Object[] { n8 }), this.Vulcan_p(new Object[] { (int)(char)n5, (int)(char)n6, n7 }), this.Vulcan_G(new Object[] { k }));
                }
                case 1: {
                    break;
                }
                case 2: {
                    return WrappedPacketOutPosition.packetConstructor.newInstance(vulcan_t.x, vulcan_t.y, vulcan_t.z, this.Vulcan__(new Object[] { n3 }), this.Vulcan_Y(new Object[] { n8 }), set, this.Vulcan_G(new Object[] { n2 }).get());
                }
                case 3: {
                    return WrappedPacketOutPosition.packetConstructor.newInstance(vulcan_t.x, vulcan_t.y, vulcan_t.z, this.Vulcan__(new Object[] { n3 }), this.Vulcan_Y(new Object[] { n8 }), set, this.Vulcan_G(new Object[] { n2 }), this.Vulcan_p(new Object[] { (int)(char)n5, (int)(char)n6, n7 }).get());
                }
                default: {
                    return null;
                }
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        return WrappedPacketOutPosition.packetConstructor.newInstance(vulcan_t.x, vulcan_t.y, vulcan_t.z, this.Vulcan__(new Object[] { n3 }), this.Vulcan_Y(new Object[] { n8 }), set);
    }
    
    static {
        b = Vulcan_a.a(677424298173662224L, -4610396397200971601L, MethodHandles.lookup().lookupClass()).a(176422206147156L);
        final String[] array = new String[2];
        WrappedPacketOutPosition.constructorMode = 0;
        Vulcan_s(array);
    }
    
    public static void Vulcan_s(final String[] vulcan_Z) {
        WrappedPacketOutPosition.Vulcan_Z = vulcan_Z;
    }
    
    public static String[] Vulcan_f() {
        return WrappedPacketOutPosition.Vulcan_Z;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
