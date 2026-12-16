// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.openwindow;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutOpenWindow extends WrappedPacket
{
    private static boolean legacyMode;
    private static boolean ultraLegacyMode;
    private int windowID;
    private int windowTypeID;
    @Deprecated
    private String windowType;
    private String windowTitle;
    private static String[] Vulcan_A;
    private static final long b;
    
    public WrappedPacketOutOpenWindow(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long n = longValue ^ 0x57B7DBB2245DL;
        final String[] vulcan__ = Vulcan__();
        boolean ultraLegacyMode = false;
        Label_0144: {
            Label_0080: {
                try {
                    if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Server.OPEN_WINDOW, String.class, 0, n }) != null) {
                        final boolean legacyMode;
                        ultraLegacyMode = (legacyMode = true);
                        break Label_0080;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                boolean legacyMode;
                ultraLegacyMode = (legacyMode = false);
                try {
                    if (longValue >= 0L) {
                        WrappedPacketOutOpenWindow.legacyMode = legacyMode;
                        if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Server.OPEN_WINDOW, Boolean.TYPE, 0, n }) == null) {
                            break Label_0080;
                        }
                        ultraLegacyMode = true;
                    }
                    break Label_0144;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            ultraLegacyMode = false;
        }
        WrappedPacketOutOpenWindow.ultraLegacyMode = ultraLegacyMode;
        if (vulcan__ == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public int Vulcan_m(final Object[] array) {
        final long n = WrappedPacketOutOpenWindow.b ^ (long)array[0];
        final String[] vulcan__ = Vulcan__();
        Label_0042: {
            try {
                final WrappedPacketOutOpenWindow wrappedPacketOutOpenWindow = this;
                if (vulcan__ == null) {
                    return wrappedPacketOutOpenWindow.windowID;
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
        final WrappedPacketOutOpenWindow wrappedPacketOutOpenWindow = this;
        return wrappedPacketOutOpenWindow.windowID;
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.writeInt:(II)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.windowID:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 42 04 01 07 00 43 00 01 07 00 1B 03 4E 07 00 1B 03 43 07 00 1B 43 07 00 02 04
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
    
    public Optional Vulcan_F(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          113
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          112
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.legacyMode:Z
        //    45: aload           4
        //    47: ifnull          105
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: ifeq            100
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.ultraLegacyMode:Z
        //    70: aload           4
        //    72: ifnull          105
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: ifne            100
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    95: areturn        
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: iconst_1       
        //   102: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.readInt:(I)I
        //   105: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   108: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   111: areturn        
        //   112: aload_0        
        //   113: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.windowTypeID:I
        //   116: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   119: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   122: areturn        
        //    StackMapTable: 00 0F FF 00 26 00 04 07 00 02 07 00 42 04 07 00 43 00 01 07 00 1B 03 4A 07 00 1B 43 01 45 07 00 1B 03 4A 07 00 1B 43 01 45 07 00 1B 03 43 07 00 1B 03 44 01 06 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  57     75     78     82     Ljava/lang/RuntimeException;
        //  67     85     88     92     Ljava/lang/RuntimeException;
        //  82     96     96     100    Ljava/lang/RuntimeException;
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          111
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          103
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.legacyMode:Z
        //    56: aload           5
        //    58: ifnull          81
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    67: athrow         
        //    68: ifeq            85
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.ultraLegacyMode:Z
        //    81: ifne            85
        //    84: return         
        //    85: aload_0        
        //    86: iconst_1       
        //    87: iload           4
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.writeInt:(II)V
        //    92: lload_2        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: ifle            116
        //    98: aload           5
        //   100: ifnonnull       116
        //   103: aload_0        
        //   104: goto            111
        //   107: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: iload           4
        //   113: putfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.windowTypeID:I
        //   116: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: iflt            129
        //   125: ifne            142
        //   128: iconst_4       
        //   129: anewarray       Ljava/lang/String;
        //   132: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan_D:([Ljava/lang/String;)V
        //   135: goto            142
        //   138: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: return         
        //    StackMapTable: 00 0F FF 00 31 00 05 07 00 02 07 00 42 04 01 07 00 43 00 01 07 00 1B 03 4A 07 00 1B 43 01 45 07 00 1B 03 42 01 03 11 43 07 00 1B 43 07 00 02 04 4C 01 48 07 00 1B 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     61     64     68     Ljava/lang/RuntimeException;
        //  53     71     74     78     Ljava/lang/RuntimeException;
        //  85     104    107    111    Ljava/lang/RuntimeException;
        //  116    135    138    142    Ljava/lang/RuntimeException;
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
    public Optional Vulcan_c(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          97
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          96
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.legacyMode:Z
        //    45: lload_2        
        //    46: lconst_0       
        //    47: lcmp           
        //    48: iflt            76
        //    51: aload           4
        //    53: ifnull          76
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    62: athrow         
        //    63: ifeq            79
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.ultraLegacyMode:Z
        //    76: ifeq            87
        //    79: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    82: areturn        
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_0        
        //    88: iconst_0       
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.readString:(I)Ljava/lang/String;
        //    92: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    95: areturn        
        //    96: aload_0        
        //    97: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.windowType:Ljava/lang/String;
        //   100: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   103: areturn        
        //    StackMapTable: 00 0C FF 00 26 00 04 07 00 02 07 00 42 04 07 00 43 00 01 07 00 1B 03 50 07 00 1B 43 01 45 07 00 1B 03 42 01 02 43 07 00 1B 03 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     56     59     63     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  76     83     83     87     Ljava/lang/RuntimeException;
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
    
    public String Vulcan_p(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          83885928307556
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnull          104
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          103
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.ultraLegacyMode:Z
        //    54: ifeq            74
        //    57: goto            64
        //    60: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: aload_0        
        //    65: iconst_0       
        //    66: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.readString:(I)Ljava/lang/String;
        //    69: areturn        
        //    70: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    73: athrow         
        //    74: aload_0        
        //    75: lload           4
        //    77: iconst_0       
        //    78: iconst_2       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x1         
        //    83: swap           
        //    84: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    87: iconst_1       
        //    88: swap           
        //    89: aastore        
        //    90: dup_x2         
        //    91: dup_x2         
        //    92: pop            
        //    93: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    96: iconst_0       
        //    97: swap           
        //    98: aastore        
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/String;
        //   102: areturn        
        //   103: aload_0        
        //   104: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.windowTitle:Ljava/lang/String;
        //   107: areturn        
        //    StackMapTable: 00 08 FF 00 2F 00 05 07 00 02 07 00 42 04 04 07 00 43 00 01 07 00 1B 03 48 07 00 1B 03 45 07 00 1B 03 1C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     44     47     51     Ljava/lang/RuntimeException;
        //  38     57     60     64     Ljava/lang/RuntimeException;
        //  51     70     70     74     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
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
    
    public void Vulcan_D(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          51112945756990
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan__:()[Ljava/lang/String;
        //    38: astore          7
        //    40: aload_0        
        //    41: getfield        io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    44: ifnull          127
        //    47: lload_2        
        //    48: lconst_0       
        //    49: lcmp           
        //    50: ifle            120
        //    53: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.ultraLegacyMode:Z
        //    56: ifeq            85
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: aload_0        
        //    67: iconst_0       
        //    68: aload           4
        //    70: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.writeString:(ILjava/lang/String;)V
        //    73: aload           7
        //    75: ifnonnull       127
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: aload_0        
        //    86: iconst_0       
        //    87: lload           5
        //    89: aload           4
        //    91: iconst_3       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_2       
        //    98: swap           
        //    99: aastore        
        //   100: dup_x2         
        //   101: dup_x2         
        //   102: pop            
        //   103: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   106: iconst_1       
        //   107: swap           
        //   108: aastore        
        //   109: dup_x1         
        //   110: swap           
        //   111: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   114: iconst_0       
        //   115: swap           
        //   116: aastore        
        //   117: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.Vulcan_B:([Ljava/lang/Object;)V
        //   120: goto            127
        //   123: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/openwindow/WrappedPacketOutOpenWindow.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: return         
        //    StackMapTable: 00 07 FF 00 3E 00 06 07 00 02 07 00 42 04 07 00 2F 04 07 00 43 00 01 07 00 1B 03 4E 07 00 1B 03 22 42 07 00 1B 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     59     62     66     Ljava/lang/RuntimeException;
        //  47     78     81     85     Ljava/lang/RuntimeException;
        //  66     120    123    127    Ljava/lang/RuntimeException;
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
    
    static {
        b = Vulcan_a.a(4716519246829747984L, 3542378972071592318L, MethodHandles.lookup().lookupClass()).a(130858395862685L);
        final String[] array = new String[2];
        WrappedPacketOutOpenWindow.legacyMode = false;
        Vulcan_D(array);
        WrappedPacketOutOpenWindow.ultraLegacyMode = false;
    }
    
    public static void Vulcan_D(final String[] vulcan_A) {
        WrappedPacketOutOpenWindow.Vulcan_A = vulcan_A;
    }
    
    public static String[] Vulcan__() {
        return WrappedPacketOutOpenWindow.Vulcan_A;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
