// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.collect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutCollect extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_11;
    private static Constructor packetConstructor;
    private int collectedEntityId;
    private int collectorEntityId;
    private int itemCount;
    private static AbstractCheck[] Vulcan_L;
    private static final long b;
    
    public WrappedPacketOutCollect(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutCollect(final int collectedEntityId, final int collectorEntityId, final int itemCount) {
        final long n = WrappedPacketOutCollect.b ^ 0x4AC12D1F1493L;
        Vulcan_f();
        this.collectedEntityId = collectedEntityId;
        try {
            this.collectorEntityId = collectorEntityId;
            this.itemCount = itemCount;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_a(new AbstractCheck[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_f = Vulcan_f();
        WrappedPacketOutCollect.v_1_11 = WrappedPacketOutCollect.version.Vulcan_i(ServerVersion.v_1_11);
        final AbstractCheck[] array2 = vulcan_f;
        try {
            Label_0102: {
                AbstractCheck[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue <= 0L) {
                            break Label_0102;
                        }
                        if (array3 != null) {
                            break Label_0102;
                        }
                        final boolean b = WrappedPacketOutCollect.v_1_11;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0102;
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutCollect.v_1_11;
                        if (!b) {
                            break Label_0102;
                        }
                        WrappedPacketOutCollect.packetConstructor = PacketTypeClasses$Play$Server.COLLECT.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE);
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array3 != null) {
                            WrappedPacketOutCollect.packetConstructor = PacketTypeClasses$Play$Server.COLLECT.getConstructor(Integer.TYPE, Integer.TYPE);
                        }
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final Exception ex4) {
            ex4.printStackTrace();
        }
    }
    
    public int Vulcan_N(final Object[] array) {
        final long n = WrappedPacketOutCollect.b ^ (long)array[0];
        final AbstractCheck[] vulcan_f = Vulcan_f();
        Label_0042: {
            try {
                final WrappedPacketOutCollect wrappedPacketOutCollect = this;
                if (vulcan_f != null) {
                    return wrappedPacketOutCollect.collectedEntityId;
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
                    return this.readInt(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutCollect wrappedPacketOutCollect = this;
        return wrappedPacketOutCollect.collectedEntityId;
    }
    
    public void Vulcan_x(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.writeInt:(II)V
        //    60: aload           5
        //    62: ifnull          85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.collectedEntityId:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 53 04 01 07 00 36 00 01 07 00 1A 03 4E 07 00 1A 03 43 07 00 1A 43 07 00 02 04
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
    
    public int Vulcan_K(final Object[] array) {
        final long n = WrappedPacketOutCollect.b ^ (long)array[0];
        final AbstractCheck[] vulcan_f = Vulcan_f();
        Label_0042: {
            try {
                final WrappedPacketOutCollect wrappedPacketOutCollect = this;
                if (vulcan_f != null) {
                    return wrappedPacketOutCollect.collectorEntityId;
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
                    return this.readInt(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutCollect wrappedPacketOutCollect = this;
        return wrappedPacketOutCollect.collectorEntityId;
    }
    
    public void Vulcan_U(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_1       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.writeInt:(II)V
        //    58: aload           5
        //    60: ifnull          82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.collectorEntityId:I
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 53 01 04 07 00 36 00 01 07 00 1A 03 4D 07 00 1A 03 43 07 00 1A 43 07 00 02 03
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
    
    public Optional Vulcan_P(final Object[] array) {
        final long n = WrappedPacketOutCollect.b ^ (long)array[0];
        final AbstractCheck[] vulcan_f = Vulcan_f();
        try {
            if (!WrappedPacketOutCollect.v_1_11) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Label_0056: {
            try {
                final WrappedPacketOutCollect wrappedPacketOutCollect = this;
                if (vulcan_f != null) {
                    return Optional.of(wrappedPacketOutCollect.itemCount);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readInt(2));
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutCollect wrappedPacketOutCollect = this;
        return Optional.of(wrappedPacketOutCollect.itemCount);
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.Vulcan_f:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.v_1_11:Z
        //    36: ifeq            101
        //    39: aload_0        
        //    40: aload           5
        //    42: ifnonnull       97
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: lload_3        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: iflt            90
        //    58: getfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    61: ifnull          89
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iconst_2       
        //    73: iload_2        
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.writeInt:(II)V
        //    77: aload           5
        //    79: ifnull          101
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iload_2        
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/collect/WrappedPacketOutCollect.itemCount:I
        //   101: return         
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 07 00 53 01 04 07 00 36 00 01 07 00 1A 43 07 00 02 4E 07 00 1A 03 4D 07 00 1A 03 40 07 00 02 42 07 00 1A 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     64     67     71     Ljava/lang/RuntimeException;
        //  52     82     85     89     Ljava/lang/RuntimeException;
        //  71     90     93     97     Ljava/lang/RuntimeException;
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
        final long n = WrappedPacketOutCollect.b ^ 0x1C3B883F48C1L;
        final long n2 = n ^ 0x24521A485B93L;
        final long l = n ^ 0x6E4C5E7315E5L;
        final long n3 = n ^ 0xE5ABA333E56L;
        final AbstractCheck[] vulcan_f = Vulcan_f();
        Object o = null;
        Label_0200: {
            try {
                if (WrappedPacketOutCollect.v_1_11) {
                    o = WrappedPacketOutCollect.packetConstructor.newInstance(this.Vulcan_N(new Object[] { n3 }), this.Vulcan_K(new Object[] { n2 }), this.Vulcan_P(new Object[] { l }).get());
                    break Label_0200;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            o = WrappedPacketOutCollect.packetConstructor.newInstance(this.Vulcan_N(new Object[] { n3 }), this.Vulcan_K(new Object[] { n2 }));
        }
        if (vulcan_f != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return o;
    }
    
    public static void Vulcan_a(final AbstractCheck[] vulcan_L) {
        WrappedPacketOutCollect.Vulcan_L = vulcan_L;
    }
    
    public static AbstractCheck[] Vulcan_f() {
        return WrappedPacketOutCollect.Vulcan_L;
    }
    
    static {
        b = Vulcan_a.a(-8165830125633651885L, 838132712936634173L, MethodHandles.lookup().lookupClass()).a(252730957300379L);
        if (Vulcan_f() != null) {
            Vulcan_a(new AbstractCheck[3]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
