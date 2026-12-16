// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.blockaction;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.Material;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutBlockAction extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private Vector3i blockPos;
    private int actionID;
    private int actionData;
    private Material blockType;
    private static String[] Vulcan_p;
    private static final long b;
    
    public WrappedPacketOutBlockAction(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutBlockAction(final Vector3i blockPos, final int actionID, final int actionData, final Material blockType) {
        final long n = WrappedPacketOutBlockAction.b ^ 0x2BCA1A3917EDL;
        this.blockPos = blockPos;
        Vulcan_S();
        this.actionID = actionID;
        try {
            this.actionData = actionData;
            this.blockType = blockType;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_e(new String[3]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutBlockAction.packetConstructor = PacketTypeClasses$Play$Server.BLOCK_ACTION.getConstructor(NMSUtils.blockPosClass, NMSUtils.blockClass, Integer.TYPE, Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public Vector3i Vulcan_n(final Object[] array) {
        final long l = WrappedPacketOutBlockAction.b ^ (long)array[0] ^ 0x7A316DB6F33FL;
        final String[] vulcan_S = Vulcan_S();
        Label_0051: {
            try {
                final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
                if (vulcan_S == null) {
                    return wrappedPacketOutBlockAction.blockPos;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0051;
                }
                break Label_0051;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.Vulcan_Q(new Object[] { l, 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
        return wrappedPacketOutBlockAction.blockPos;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          39780389860627
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.Vulcan_S:()[Ljava/lang/String;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          114
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          106
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    58: athrow         
        //    59: aload_0        
        //    60: lload           5
        //    62: iconst_0       
        //    63: aload           4
        //    65: iconst_3       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_2       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x1         
        //    75: swap           
        //    76: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    79: iconst_1       
        //    80: swap           
        //    81: aastore        
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    88: iconst_0       
        //    89: swap           
        //    90: aastore        
        //    91: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.Vulcan_I:([Ljava/lang/Object;)V
        //    94: aload           7
        //    96: ifnonnull       119
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   105: athrow         
        //   106: aload_0        
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: aload           4
        //   116: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.blockPos:Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   119: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 6A 04 07 00 3C 04 07 00 3F 00 01 07 00 1B 03 6A 07 00 1B 03 43 07 00 1B 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     99     102    106    Ljava/lang/RuntimeException;
        //  59     107    110    114    Ljava/lang/RuntimeException;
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
    
    public int Vulcan_r(final Object[] array) {
        final long n = WrappedPacketOutBlockAction.b ^ (long)array[0];
        final String[] vulcan_S = Vulcan_S();
        Label_0042: {
            try {
                final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
                if (vulcan_S == null) {
                    return wrappedPacketOutBlockAction.actionID;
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
        final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
        return wrappedPacketOutBlockAction.actionID;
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.Vulcan_S:()[Ljava/lang/String;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.writeInt:(II)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.actionID:I
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 6A 01 04 07 00 3F 00 01 07 00 1B 03 4D 07 00 1B 03 43 07 00 1B 43 07 00 02 03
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
    public int Vulcan_e(final Object[] array) {
        return this.Vulcan_Y(new Object[] { WrappedPacketOutBlockAction.b ^ (long)array[0] ^ 0x551AF5B03757L });
    }
    
    @Deprecated
    public void Vulcan_s(final Object[] array) {
        this.Vulcan_o(new Object[] { (int)array[1], WrappedPacketOutBlockAction.b ^ (long)array[0] ^ 0x3CAD22362A2AL });
    }
    
    public int Vulcan_Y(final Object[] array) {
        final long n = WrappedPacketOutBlockAction.b ^ (long)array[0];
        final String[] vulcan_S = Vulcan_S();
        Label_0042: {
            try {
                final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
                if (vulcan_S == null) {
                    return wrappedPacketOutBlockAction.actionData;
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
        final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
        return wrappedPacketOutBlockAction.actionData;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.Vulcan_S:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.writeInt:(II)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockaction/WrappedPacketOutBlockAction.actionData:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 6A 04 01 07 00 3F 00 01 07 00 1B 03 4E 07 00 1B 03 43 07 00 1B 43 07 00 02 04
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
    
    public Material Vulcan_o(final Object[] array) {
        final long n = WrappedPacketOutBlockAction.b ^ (long)array[0];
        final String[] vulcan_S = Vulcan_S();
        Label_0042: {
            try {
                final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
                if (vulcan_S == null) {
                    return wrappedPacketOutBlockAction.blockType;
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
                    return NMSUtils.Vulcan_D(new Object[] { this.readObject(0, NMSUtils.blockClass) });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutBlockAction wrappedPacketOutBlockAction = this;
        return wrappedPacketOutBlockAction.blockType;
    }
    
    public void Vulcan_T(final Object[] array) {
        final long longValue = (long)array[0];
        final Material blockType = (Material)array[1];
        final long n = WrappedPacketOutBlockAction.b ^ longValue;
        final long l = n ^ 0x3DF75A171339L;
        final String[] vulcan_S = Vulcan_S();
        WrappedPacketOutBlockAction wrappedPacketOutBlockAction = null;
        Label_0127: {
            try {
                wrappedPacketOutBlockAction = this;
                if (vulcan_S == null) {
                    break Label_0127;
                }
                if (this.packet == null) {
                    break Label_0127;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Object vulcan_X = NMSUtils.Vulcan_X(new Object[] { blockType });
            try {
                wrappedPacketOutBlockAction = this;
                if (n >= 0L) {
                    this.Vulcan_u(new Object[] { NMSUtils.blockClass, l, 0, vulcan_X });
                    if (vulcan_S != null) {
                        return;
                    }
                    wrappedPacketOutBlockAction = this;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        wrappedPacketOutBlockAction.blockType = blockType;
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutBlockAction.b ^ 0x38D8E7D97418L;
        final long l = n ^ 0x1CA8F650D4F9L;
        final long i = n ^ 0x266501E108B0L;
        final long j = n ^ 0x53B3B933FE75L;
        final long k = n ^ 0x7DD6F2268667L;
        final String[] vulcan_S = Vulcan_S();
        final Object vulcan_d = NMSUtils.Vulcan_d(new Object[] { this.Vulcan_n(new Object[] { j }) });
        final String[] array = vulcan_S;
        final Object instance = WrappedPacketOutBlockAction.packetConstructor.newInstance(vulcan_d, NMSUtils.Vulcan_X(new Object[] { this.Vulcan_o(new Object[] { k }) }), this.Vulcan_r(new Object[] { l }), this.Vulcan_Y(new Object[] { i }));
        if (array == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_e(final String[] vulcan_p) {
        WrappedPacketOutBlockAction.Vulcan_p = vulcan_p;
    }
    
    public static String[] Vulcan_S() {
        return WrappedPacketOutBlockAction.Vulcan_p;
    }
    
    static {
        b = Vulcan_a.a(8642518389227240395L, 2953603870639667973L, MethodHandles.lookup().lookupClass()).a(206529695623695L);
        if (Vulcan_S() == null) {
            Vulcan_e(new String[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
