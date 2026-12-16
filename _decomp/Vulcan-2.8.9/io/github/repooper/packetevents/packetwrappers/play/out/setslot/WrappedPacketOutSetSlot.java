// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.setslot;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutSetSlot extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_17;
    private static boolean v_1_17_1;
    private static Constructor packetConstructor;
    private int windowID;
    private int stateID;
    private int slot;
    private ItemStack itemStack;
    private static int Vulcan_q;
    private static final long b;
    
    public WrappedPacketOutSetSlot(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutSetSlot(final int windowID, final int slot, final ItemStack itemStack) {
        this.windowID = windowID;
        this.stateID = 0;
        this.slot = slot;
        this.itemStack = itemStack;
    }
    
    public WrappedPacketOutSetSlot(final int windowID, final int stateID, final int slot, final ItemStack itemStack) {
        final long n = WrappedPacketOutSetSlot.b ^ 0x371168F42F1FL;
        final int vulcan_M = Vulcan_M();
        this.windowID = windowID;
        int n2 = vulcan_M;
        try {
            this.stateID = stateID;
            this.slot = slot;
            this.itemStack = itemStack;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_P(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int vulcan_M = Vulcan_M();
        WrappedPacketOutSetSlot.v_1_17 = WrappedPacketOutSetSlot.version.Vulcan_i(ServerVersion.v_1_17);
        final int n = vulcan_M;
        WrappedPacketOutSetSlot.v_1_17_1 = WrappedPacketOutSetSlot.version.Vulcan_i(ServerVersion.v_1_17_1);
        try {
            final int n2 = n;
            Label_0110: {
                if (longValue < 0L) {
                    break Label_0110;
                }
                Label_0113: {
                    if (n2 != 0) {
                        try {
                            if (!WrappedPacketOutSetSlot.v_1_17_1) {
                                break Label_0113;
                            }
                            WrappedPacketOutSetSlot.packetConstructor = PacketTypeClasses$Play$Server.SET_SLOT.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, NMSUtils.nmsItemStackClass);
                        }
                        catch (final NoSuchMethodException ex) {
                            throw a(ex);
                        }
                    }
                    try {
                        if (longValue >= 0L) {
                            if (n2 == 0) {
                                WrappedPacketOutSetSlot.packetConstructor = PacketTypeClasses$Play$Server.SET_SLOT.getConstructor(Integer.TYPE, Integer.TYPE, NMSUtils.nmsItemStackClass);
                            }
                        }
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
            }
        }
        catch (final NoSuchMethodException ex3) {
            ex3.printStackTrace();
        }
    }
    
    public int Vulcan_K(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_M:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifeq            82
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          81
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17:Z
        //    45: iload           4
        //    47: ifeq            68
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            71
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: iconst_2       
        //    68: goto            72
        //    71: iconst_0       
        //    72: istore          5
        //    74: aload_0        
        //    75: iload           5
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.readInt:(I)I
        //    80: ireturn        
        //    81: aload_0        
        //    82: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.windowID:I
        //    85: ireturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 75 04 01 00 01 07 00 28 03 4A 07 00 28 43 01 45 07 00 28 03 40 01 02 40 01 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_e(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_t:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifne            112
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          104
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17:Z
        //    56: iload           5
        //    58: ifne            79
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: ifeq            82
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iconst_2       
        //    79: goto            83
        //    82: iconst_0       
        //    83: istore          6
        //    85: aload_0        
        //    86: lload_2        
        //    87: lconst_0       
        //    88: lcmp           
        //    89: iflt            105
        //    92: iload           6
        //    94: iload           4
        //    96: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.writeInt:(II)V
        //    99: iload           5
        //   101: ifeq            117
        //   104: aload_0        
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: iload           4
        //   114: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.windowID:I
        //   117: return         
        //    StackMapTable: 00 0E FF 00 31 00 05 07 00 02 07 00 75 04 01 01 00 01 07 00 28 03 4A 07 00 28 43 01 45 07 00 28 03 40 01 02 40 01 14 40 07 00 02 42 07 00 28 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     61     64     68     Ljava/lang/RuntimeException;
        //  53     71     74     78     Ljava/lang/RuntimeException;
        //  85     105    108    112    Ljava/lang/RuntimeException;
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
    
    public Optional Vulcan_k(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_M:()I
        //    21: istore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17_1:Z
        //    26: ifeq            82
        //    29: aload_0        
        //    30: iload           4
        //    32: ifeq            72
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          71
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_4       
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.readInt:(I)I
        //    60: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    63: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    66: areturn        
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.stateID:I
        //    75: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    78: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    81: areturn        
        //    82: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    85: areturn        
        //    StackMapTable: 00 08 FF 00 26 00 04 07 00 02 07 00 75 04 01 00 01 07 00 28 43 07 00 02 48 07 00 28 03 4B 07 00 28 03 40 07 00 02 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     48     51     55     Ljava/lang/RuntimeException;
        //  42     67     67     71     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_s(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_M:()I
        //    32: istore          5
        //    34: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17_1:Z
        //    37: ifeq            110
        //    40: aload_0        
        //    41: iload           5
        //    43: lload_2        
        //    44: lconst_0       
        //    45: lcmp           
        //    46: ifle            107
        //    49: ifeq            105
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: lload_2        
        //    60: lconst_0       
        //    61: lcmp           
        //    62: ifle            98
        //    65: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    68: ifnull          97
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_4       
        //    80: iload           4
        //    82: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.writeInt:(II)V
        //    85: iload           5
        //    87: ifne            110
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: aload_0        
        //    98: goto            105
        //   101: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: iload           4
        //   107: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.stateID:I
        //   110: return         
        //    StackMapTable: 00 0B FF 00 37 00 05 07 00 02 07 00 75 04 01 01 00 01 07 00 28 43 07 00 02 4E 07 00 28 03 4E 07 00 28 03 40 07 00 02 42 07 00 28 43 07 00 02 FF 00 01 00 05 07 00 02 07 00 75 04 01 01 00 02 07 00 02 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     52     55     59     Ljava/lang/RuntimeException;
        //  40     71     74     78     Ljava/lang/RuntimeException;
        //  59     90     93     97     Ljava/lang/RuntimeException;
        //  78     98     101    105    Ljava/lang/RuntimeException;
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
    
    public int Vulcan_j(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_t:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            114
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          113
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17_1:Z
        //    45: iload           4
        //    47: lload_2        
        //    48: lconst_0       
        //    49: lcmp           
        //    50: ifle            86
        //    53: ifne            84
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: ifeq            81
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: iconst_4       
        //    74: goto            104
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17:Z
        //    84: iload           4
        //    86: ifne            100
        //    89: ifeq            103
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: iconst_3       
        //   100: goto            104
        //   103: iconst_1       
        //   104: istore          5
        //   106: aload_0        
        //   107: iload           5
        //   109: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.readInt:(I)I
        //   112: ireturn        
        //   113: aload_0        
        //   114: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.slot:I
        //   117: ireturn        
        //    StackMapTable: 00 11 FF 00 26 00 04 07 00 02 07 00 75 04 01 00 01 07 00 28 03 50 07 00 28 43 01 45 07 00 28 03 43 07 00 28 03 42 01 FF 00 01 00 04 07 00 02 07 00 75 04 01 00 02 01 01 48 07 00 28 03 40 01 02 40 01 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     56     59     63     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  63     77     77     81     Ljava/lang/RuntimeException;
        //  84     92     95     99     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_m(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_t:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifne            142
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          134
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17_1:Z
        //    55: iload           5
        //    57: lload_3        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: iflt            96
        //    63: ifne            94
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: ifeq            91
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: iconst_4       
        //    84: goto            114
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    90: athrow         
        //    91: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.v_1_17:Z
        //    94: iload           5
        //    96: ifne            110
        //    99: ifeq            113
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: iconst_3       
        //   110: goto            114
        //   113: iconst_1       
        //   114: istore          6
        //   116: aload_0        
        //   117: lload_3        
        //   118: lconst_0       
        //   119: lcmp           
        //   120: iflt            135
        //   123: iload           6
        //   125: iload_2        
        //   126: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.writeInt:(II)V
        //   129: iload           5
        //   131: ifeq            146
        //   134: aload_0        
        //   135: goto            142
        //   138: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   141: athrow         
        //   142: iload_2        
        //   143: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.slot:I
        //   146: return         
        //    StackMapTable: 00 14 FF 00 30 00 05 07 00 02 07 00 75 01 04 01 00 01 07 00 28 03 50 07 00 28 43 01 45 07 00 28 03 43 07 00 28 03 42 01 FF 00 01 00 05 07 00 02 07 00 75 01 04 01 00 02 01 01 48 07 00 28 03 40 01 02 40 01 13 40 07 00 02 42 07 00 28 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     66     69     73     Ljava/lang/RuntimeException;
        //  52     76     79     83     Ljava/lang/RuntimeException;
        //  73     87     87     91     Ljava/lang/RuntimeException;
        //  94     102    105    109    Ljava/lang/RuntimeException;
        //  116    135    138    142    Ljava/lang/RuntimeException;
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
    public ItemStack Vulcan_c(final Object[] array) {
        final long n = WrappedPacketOutSetSlot.b ^ (long)array[0];
        final int vulcan_M = Vulcan_M();
        Label_0042: {
            try {
                final WrappedPacketOutSetSlot wrappedPacketOutSetSlot = this;
                if (vulcan_M == 0) {
                    return wrappedPacketOutSetSlot.itemStack;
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
                    return this.Vulcan_R(new Object[] { 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutSetSlot wrappedPacketOutSetSlot = this;
        return wrappedPacketOutSetSlot.itemStack;
    }
    
    public void Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/inventory/ItemStack;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          72688936023439
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_M:()I
        //    38: istore          7
        //    40: aload_0        
        //    41: iload           7
        //    43: ifeq            114
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          106
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: aload_0        
        //    60: iconst_0       
        //    61: aload           4
        //    63: lload           5
        //    65: iconst_3       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x2         
        //    70: dup_x2         
        //    71: pop            
        //    72: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    75: iconst_2       
        //    76: swap           
        //    77: aastore        
        //    78: dup_x1         
        //    79: swap           
        //    80: iconst_1       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x1         
        //    84: swap           
        //    85: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    88: iconst_0       
        //    89: swap           
        //    90: aastore        
        //    91: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.Vulcan_O:([Ljava/lang/Object;)V
        //    94: iload           7
        //    96: ifne            119
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: aload_0        
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   113: athrow         
        //   114: aload           4
        //   116: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setslot/WrappedPacketOutSetSlot.itemStack:Lorg/bukkit/inventory/ItemStack;
        //   119: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 75 04 07 00 3B 04 01 00 01 07 00 28 03 6A 07 00 28 03 43 07 00 28 43 07 00 02 04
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutSetSlot.b ^ 0x1D55E6898293L;
        final long n2 = n ^ 0x30758D71AB85L;
        final long n3 = n ^ 0x5A18B1EABBFDL;
        final long l = n ^ 0x7EC1997A34B2L;
        final long n4 = n ^ 0x1B2C143979B0L;
        final int vulcan_t = Vulcan_t();
        try {
            if (WrappedPacketOutSetSlot.v_1_17_1) {
                return WrappedPacketOutSetSlot.packetConstructor.newInstance(this.Vulcan_K(new Object[] { n4 }), this.Vulcan_k(new Object[] { l }).get(), this.Vulcan_j(new Object[] { n2 }), NMSUtils.Vulcan_i(new Object[] { this.Vulcan_c(new Object[] { n3 }) }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final Object instance = WrappedPacketOutSetSlot.packetConstructor.newInstance(this.Vulcan_K(new Object[] { n4 }), this.Vulcan_j(new Object[] { n2 }), NMSUtils.Vulcan_i(new Object[] { this.Vulcan_c(new Object[] { n3 }) }));
        if (vulcan_t != 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public static void Vulcan_P(final int vulcan_q) {
        WrappedPacketOutSetSlot.Vulcan_q = vulcan_q;
    }
    
    public static int Vulcan_M() {
        return WrappedPacketOutSetSlot.Vulcan_q;
    }
    
    public static int Vulcan_t() {
        final int vulcan_M = Vulcan_M();
        try {
            if (vulcan_M == 0) {
                return 75;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(5610361903327207899L, -5356446007043978034L, MethodHandles.lookup().lookupClass()).a(182842522761707L);
        if (Vulcan_M() == 0) {
            Vulcan_P(70);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
