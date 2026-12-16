// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.abilities;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketOutAbilities extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private static Constructor playerAbilitiesConstructor;
    private static Class playerAbilitiesClass;
    private boolean vulnerable;
    private boolean flying;
    private boolean allowFlight;
    private boolean instantBuild;
    private float flySpeed;
    private float walkSpeed;
    private static AbstractCheck[] Vulcan_k;
    private static final long b;
    
    public WrappedPacketOutAbilities(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutAbilities(final boolean vulnerable, final boolean flying, final boolean allowFlight, final boolean instantBuild, final float flySpeed, final float walkSpeed) {
        final long n = WrappedPacketOutAbilities.b ^ 0x6F2EE5C362C9L;
        final AbstractCheck[] vulcan_r = Vulcan_r();
        this.vulnerable = vulnerable;
        this.flying = flying;
        final AbstractCheck[] array = vulcan_r;
        this.allowFlight = allowFlight;
        this.instantBuild = instantBuild;
        this.flySpeed = flySpeed;
        this.walkSpeed = walkSpeed;
        if (array == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    15: astore          4
        //    17: ldc             "PlayerAbilities"
        //    19: iconst_1       
        //    20: anewarray       Ljava/lang/Object;
        //    23: dup_x1         
        //    24: swap           
        //    25: iconst_0       
        //    26: swap           
        //    27: aastore        
        //    28: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_t:([Ljava/lang/Object;)Ljava/lang/Class;
        //    31: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesClass:Ljava/lang/Class;
        //    34: goto            56
        //    37: astore          5
        //    39: ldc             "world.entity.player.PlayerAbilities"
        //    41: iconst_1       
        //    42: anewarray       Ljava/lang/Object;
        //    45: dup_x1         
        //    46: swap           
        //    47: iconst_0       
        //    48: swap           
        //    49: aastore        
        //    50: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //    53: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesClass:Ljava/lang/Class;
        //    56: lload_2        
        //    57: lconst_0       
        //    58: lcmp           
        //    59: iflt            126
        //    62: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesClass:Ljava/lang/Class;
        //    65: aload           4
        //    67: ifnull          110
        //    70: ifnull          107
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesClass:Ljava/lang/Class;
        //    83: iconst_0       
        //    84: anewarray       Ljava/lang/Class;
        //    87: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //    90: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesConstructor:Ljava/lang/reflect/Constructor;
        //    93: goto            107
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: astore          5
        //   102: aload           5
        //   104: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   107: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ABILITIES:Ljava/lang/Class;
        //   110: iconst_1       
        //   111: anewarray       Ljava/lang/Class;
        //   114: dup            
        //   115: iconst_0       
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.playerAbilitiesClass:Ljava/lang/Class;
        //   119: aastore        
        //   120: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   123: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packetConstructor:Ljava/lang/reflect/Constructor;
        //   126: goto            136
        //   129: astore          5
        //   131: aload           5
        //   133: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   136: return         
        //    StackMapTable: 00 0B FF 00 25 00 04 07 00 02 07 00 59 04 07 00 3F 00 01 07 00 43 12 53 07 00 43 03 4F 07 00 43 43 07 00 45 06 42 07 00 64 0F 42 07 00 45 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  17     34     37     56     Ljava/lang/ClassNotFoundException;
        //  56     73     76     80     Ljava/lang/ClassNotFoundException;
        //  80     93     100    107    Ljava/lang/NoSuchMethodException;
        //  70     96     96     100    Ljava/lang/ClassNotFoundException;
        //  107    126    129    136    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0080:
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
    
    public boolean Vulcan_z(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.vulnerable;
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
                    return this.readBoolean(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.vulnerable;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeBoolean:(IZ)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.vulnerable:Z
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 59 01 04 07 00 3F 00 01 07 00 78 03 4D 07 00 78 03 43 07 00 78 43 07 00 02 03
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
    
    public boolean Vulcan_C(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.flying;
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
                    return this.readBoolean(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.flying;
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_1       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeBoolean:(IZ)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.flying:Z
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 59 01 04 07 00 3F 00 01 07 00 78 03 4D 07 00 78 03 43 07 00 78 43 07 00 02 03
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
    
    public boolean Vulcan_B(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.allowFlight;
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
                    return this.readBoolean(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.allowFlight;
    }
    
    public void Vulcan_X(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_2       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeBoolean:(IZ)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.allowFlight:Z
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 59 01 04 07 00 3F 00 01 07 00 78 03 4D 07 00 78 03 43 07 00 78 43 07 00 02 03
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
    
    public boolean Vulcan_Z(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.instantBuild;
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
                    return this.readBoolean(3);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.instantBuild;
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
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_3       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeBoolean:(IZ)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.instantBuild:Z
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 59 04 01 07 00 3F 00 01 07 00 78 03 4E 07 00 78 03 43 07 00 78 43 07 00 02 04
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
    
    public float Vulcan_G(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.flySpeed;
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
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.flySpeed;
    }
    
    public void Vulcan_l(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeFloat:(IF)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.flySpeed:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 59 02 04 07 00 3F 00 01 07 00 78 03 4D 07 00 78 03 43 07 00 78 43 07 00 02 03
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
    
    public float Vulcan_D(final Object[] array) {
        final long n = WrappedPacketOutAbilities.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
                if (vulcan_r == null) {
                    return wrappedPacketOutAbilities.walkSpeed;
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
        final WrappedPacketOutAbilities wrappedPacketOutAbilities = this;
        return wrappedPacketOutAbilities.walkSpeed;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_1       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.writeFloat:(IF)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/abilities/WrappedPacketOutAbilities.walkSpeed:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 59 02 04 07 00 3F 00 01 07 00 78 03 4D 07 00 78 03 43 07 00 78 43 07 00 02 03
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
    
    private Object Vulcan_k(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final boolean booleanValue2 = (boolean)array[1];
        final boolean booleanValue3 = (boolean)array[2];
        final boolean booleanValue4 = (boolean)array[3];
        final float floatValue = (float)array[4];
        final float floatValue2 = (float)array[5];
        Object instance = null;
        try {
            instance = WrappedPacketOutAbilities.playerAbilitiesConstructor.newInstance(new Object[0]);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
        }
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(instance));
        wrappedPacket.writeBoolean(0, booleanValue);
        wrappedPacket.writeBoolean(1, booleanValue2);
        wrappedPacket.writeBoolean(2, booleanValue3);
        wrappedPacket.writeBoolean(3, booleanValue4);
        wrappedPacket.writeFloat(0, floatValue);
        wrappedPacket.writeFloat(1, floatValue2);
        return instance;
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutAbilities.b ^ 0x5DC3ED7ED809L;
        final long l = n ^ 0x4FF49AC2A4CAL;
        final long i = n ^ 0x74615EF98822L;
        final long j = n ^ 0x224CA2968B54L;
        final long k = n ^ 0x7828BF2A701EL;
        final long m = n ^ 0x4320D3DA32A8L;
        final long l2 = n ^ 0x46CC2693232BL;
        Vulcan_r();
        Object instance;
        try {
            instance = WrappedPacketOutAbilities.packetConstructor.newInstance(this.Vulcan_k(new Object[] { this.Vulcan_z(new Object[] { j }), this.Vulcan_C(new Object[] { l2 }), this.Vulcan_B(new Object[] { m }), this.Vulcan_Z(new Object[] { l }), this.Vulcan_G(new Object[] { k }), this.Vulcan_D(new Object[] { i }) }));
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_F(new AbstractCheck[3]);
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        return instance;
    }
    
    public static void Vulcan_F(final AbstractCheck[] vulcan_k) {
        WrappedPacketOutAbilities.Vulcan_k = vulcan_k;
    }
    
    public static AbstractCheck[] Vulcan_r() {
        return WrappedPacketOutAbilities.Vulcan_k;
    }
    
    static {
        b = Vulcan_a.a(8105329389205598110L, 1101020031500092129L, MethodHandles.lookup().lookupClass()).a(220708950611077L);
        if (Vulcan_r() == null) {
            Vulcan_F(new AbstractCheck[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
