// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.gamestatechange;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutGameStateChange extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private static Constructor reasonClassConstructor;
    private static Class reasonClassType;
    private static boolean reasonIntMode;
    private static boolean valueFloatMode;
    private int reason;
    private double value;
    private static boolean Vulcan_l;
    private static final long b;
    
    public WrappedPacketOutGameStateChange(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutGameStateChange(final int reason, final double value) {
        final long n = WrappedPacketOutGameStateChange.b ^ 0x39964172C7C4L;
        this.reason = reason;
        final boolean vulcan_I = Vulcan_I();
        this.value = value;
        final boolean b = vulcan_I;
        boolean b3 = false;
        Label_0055: {
            Label_0046: {
                try {
                    if (AbstractCheck.Vulcan_K() == 0) {
                        return;
                    }
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0046;
                    }
                    break Label_0046;
                }
                catch (final NullPointerException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b2 = b;
                    if (b2) {
                        b3 = false;
                        break Label_0055;
                    }
                }
                catch (final NullPointerException ex2) {
                    throw a(ex2);
                }
            }
            b3 = true;
        }
        Vulcan_D(b3);
    }
    
    public WrappedPacketOutGameStateChange(final int n, final float n2) {
        this(n, (double)n2);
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          96447176516701
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          54673878488012
        //    24: lxor           
        //    25: lstore          6
        //    27: pop2           
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_O:()Z
        //    31: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.GAME_STATE_CHANGE:Ljava/lang/Class;
        //    34: iconst_0       
        //    35: lload           6
        //    37: iconst_3       
        //    38: anewarray       Ljava/lang/Object;
        //    41: dup_x2         
        //    42: dup_x2         
        //    43: pop            
        //    44: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    47: iconst_2       
        //    48: swap           
        //    49: aastore        
        //    50: dup_x1         
        //    51: swap           
        //    52: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    55: iconst_1       
        //    56: swap           
        //    57: aastore        
        //    58: dup_x1         
        //    59: swap           
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //    66: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //    69: istore          8
        //    71: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //    74: iload           8
        //    76: ifeq            125
        //    79: ifnull          122
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //    92: iconst_1       
        //    93: anewarray       Ljava/lang/Class;
        //    96: dup            
        //    97: iconst_0       
        //    98: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   101: aastore        
        //   102: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   105: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassConstructor:Ljava/lang/reflect/Constructor;
        //   108: goto            122
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: astore          10
        //   117: aload           10
        //   119: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   122: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //   125: ifnonnull       136
        //   128: iconst_1       
        //   129: goto            137
        //   132: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: iconst_0       
        //   137: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonIntMode:Z
        //   140: lload_2        
        //   141: lconst_0       
        //   142: lcmp           
        //   143: ifle            165
        //   146: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonIntMode:Z
        //   149: ifeq            165
        //   152: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   155: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   164: athrow         
        //   165: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.GAME_STATE_CHANGE:Ljava/lang/Class;
        //   168: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   171: iconst_0       
        //   172: lload           4
        //   174: iconst_4       
        //   175: anewarray       Ljava/lang/Object;
        //   178: dup_x2         
        //   179: dup_x2         
        //   180: pop            
        //   181: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   184: iconst_3       
        //   185: swap           
        //   186: aastore        
        //   187: dup_x1         
        //   188: swap           
        //   189: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   192: iconst_2       
        //   193: swap           
        //   194: aastore        
        //   195: dup_x1         
        //   196: swap           
        //   197: iconst_1       
        //   198: swap           
        //   199: aastore        
        //   200: dup_x1         
        //   201: swap           
        //   202: iconst_0       
        //   203: swap           
        //   204: aastore        
        //   205: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   208: ifnonnull       219
        //   211: iconst_1       
        //   212: goto            220
        //   215: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   218: athrow         
        //   219: iconst_0       
        //   220: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.valueFloatMode:Z
        //   223: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.valueFloatMode:Z
        //   226: ifeq            245
        //   229: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //   232: astore          10
        //   234: lload_2        
        //   235: lconst_0       
        //   236: lcmp           
        //   237: ifle            274
        //   240: iload           8
        //   242: ifne            250
        //   245: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   248: astore          10
        //   250: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.GAME_STATE_CHANGE:Ljava/lang/Class;
        //   253: iconst_2       
        //   254: anewarray       Ljava/lang/Class;
        //   257: dup            
        //   258: iconst_0       
        //   259: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //   262: aastore        
        //   263: dup            
        //   264: iconst_1       
        //   265: aload           10
        //   267: aastore        
        //   268: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   271: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   274: goto            318
        //   277: astore          10
        //   279: invokestatic    org/bukkit/Bukkit.getConsoleSender:()Lorg/bukkit/command/ConsoleCommandSender;
        //   282: new             Ljava/lang/StringBuilder;
        //   285: dup            
        //   286: invokespecial   java/lang/StringBuilder.<init>:()V
        //   289: getstatic       org/bukkit/ChatColor.RED:Lorg/bukkit/ChatColor;
        //   292: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   295: ldc             "PacketEvents failed to find the constructor for the outbound Game state packet wrapper."
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   303: invokeinterface org/bukkit/command/ConsoleCommandSender.sendMessage:(Ljava/lang/String;)V
        //   308: goto            318
        //   311: astore          10
        //   313: aload           10
        //   315: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   318: return         
        //    StackMapTable: 00 14 FF 00 55 00 06 07 00 02 07 00 68 04 04 04 01 00 01 07 00 41 03 55 07 00 1D 43 07 00 41 06 42 07 00 6A 46 07 00 41 03 40 01 57 07 00 41 03 71 07 00 41 03 40 01 18 FD 00 04 00 07 00 6A 17 FF 00 02 00 06 07 00 02 07 00 68 04 04 04 01 00 01 07 00 1D 61 07 00 41 FD 00 06 00 07 00 AC
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  71     82     85     89     Ljava/lang/NoSuchMethodException;
        //  89     108    115    122    Ljava/lang/NoSuchMethodException;
        //  165    215    215    219    Ljava/lang/NoSuchMethodException;
        //  137    158    161    165    Ljava/lang/NoSuchMethodException;
        //  125    132    132    136    Ljava/lang/NoSuchMethodException;
        //  79     111    111    115    Ljava/lang/NullPointerException;
        //  223    274    277    311    Ljava/lang/NullPointerException;
        //  223    274    311    318    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0089:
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
    
    public int Vulcan_y(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_I:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            117
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          116
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonIntMode:Z
        //    45: iload           4
        //    47: ifne            79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            80
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_0       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: ireturn        
        //    80: aload_0        
        //    81: bipush          12
        //    83: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //    86: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    89: astore          5
        //    91: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    94: dup            
        //    95: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    98: dup            
        //    99: aload           5
        //   101: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   104: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   107: astore          6
        //   109: aload           6
        //   111: iconst_0       
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readInt:(I)I
        //   115: ireturn        
        //   116: aload_0        
        //   117: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reason:I
        //   120: ireturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 68 04 01 00 01 07 00 1D 03 4A 07 00 1D 43 01 45 07 00 1D 03 47 07 00 1D 43 01 00 23 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  23     35     38     42     Ljava/lang/NullPointerException;
        //  29     50     53     57     Ljava/lang/NullPointerException;
        //  42     60     63     67     Ljava/lang/NullPointerException;
        //  57     72     75     79     Ljava/lang/NullPointerException;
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_O:()Z
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            138
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          130
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonIntMode:Z
        //    55: ifeq            83
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: aload_0        
        //    66: iconst_0       
        //    67: iload_2        
        //    68: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.writeInt:(II)V
        //    71: iload           5
        //    73: ifne            142
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: aload_0        
        //    84: lload_3        
        //    85: lconst_0       
        //    86: lcmp           
        //    87: iflt            131
        //    90: bipush          12
        //    92: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reasonClassType:Ljava/lang/Class;
        //    95: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    98: astore          6
        //   100: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   103: dup            
        //   104: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   107: dup            
        //   108: aload           6
        //   110: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   113: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   116: astore          7
        //   118: aload           7
        //   120: iconst_0       
        //   121: iload_2        
        //   122: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //   125: iload           5
        //   127: ifne            142
        //   130: aload_0        
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   137: athrow         
        //   138: iload_2        
        //   139: putfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.reason:I
        //   142: return         
        //    StackMapTable: 00 0B FF 00 30 00 05 07 00 02 07 00 68 01 04 01 00 01 07 00 1D 03 48 07 00 1D 03 4D 07 00 1D 03 2E 40 07 00 02 42 07 00 1D 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  33     45     48     52     Ljava/lang/NullPointerException;
        //  39     58     61     65     Ljava/lang/NullPointerException;
        //  52     76     79     83     Ljava/lang/NullPointerException;
        //  118    131    134    138    Ljava/lang/NullPointerException;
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
    
    public double Vulcan_A(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_I:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            73
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          72
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.valueFloatMode:Z
        //    45: ifeq            66
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.readFloat:(I)F
        //    60: f2d            
        //    61: dreturn        
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: iconst_0       
        //    68: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.readDouble:(I)D
        //    71: dreturn        
        //    72: aload_0        
        //    73: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.value:D
        //    76: dreturn        
        //    StackMapTable: 00 08 FF 00 26 00 04 07 00 02 07 00 68 04 01 00 01 07 00 1D 03 48 07 00 1D 03 46 07 00 1D 03 05 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  23     35     38     42     Ljava/lang/NullPointerException;
        //  29     48     51     55     Ljava/lang/NullPointerException;
        //  42     62     62     66     Ljava/lang/NullPointerException;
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
    
    public void Vulcan_P(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.Vulcan_I:()Z
        //    34: istore          6
        //    36: aload_0        
        //    37: iload           6
        //    39: ifne            120
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          112
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.valueFloatMode:Z
        //    58: lload           4
        //    60: lconst_0       
        //    61: lcmp           
        //    62: ifle            102
        //    65: ifeq            94
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: iconst_0       
        //    77: dload_2        
        //    78: d2f            
        //    79: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.writeFloat:(IF)V
        //    82: iload           6
        //    84: ifeq            124
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aload_0        
        //    95: iconst_0       
        //    96: dload_2        
        //    97: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.writeDouble:(ID)V
        //   100: iload           6
        //   102: ifeq            124
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: aload_0        
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: dload_2        
        //   121: putfield        io/github/repooper/packetevents/packetwrappers/play/out/gamestatechange/WrappedPacketOutGameStateChange.value:D
        //   124: return         
        //    StackMapTable: 00 0C FF 00 33 00 05 07 00 02 07 00 68 03 04 01 00 01 07 00 1D 03 4F 07 00 1D 03 4E 07 00 1D 03 47 01 45 07 00 1D 03 43 07 00 1D 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  36     48     51     55     Ljava/lang/NullPointerException;
        //  42     68     71     75     Ljava/lang/NullPointerException;
        //  55     87     90     94     Ljava/lang/NullPointerException;
        //  75     105    108    112    Ljava/lang/NullPointerException;
        //  94     113    116    120    Ljava/lang/NullPointerException;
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutGameStateChange.b ^ 0x3AA422C41763L;
        final long l = n ^ 0xE0B13647D2BL;
        final long n2 = n ^ 0x6ED10880F3ABL;
        final boolean vulcan_I = Vulcan_I();
        Label_0177: {
            Label_0049: {
                boolean reasonIntMode;
                try {
                    reasonIntMode = WrappedPacketOutGameStateChange.reasonIntMode;
                    if (vulcan_I) {
                        break Label_0049;
                    }
                    if (!reasonIntMode) {
                        break Label_0177;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                final boolean valueFloatMode = WrappedPacketOutGameStateChange.valueFloatMode;
                try {
                    if (reasonIntMode) {
                        return WrappedPacketOutGameStateChange.packetConstructor.newInstance(this.Vulcan_y(new Object[] { l }), (float)this.Vulcan_A(new Object[] { n2 }));
                    }
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            return WrappedPacketOutGameStateChange.packetConstructor.newInstance(this.Vulcan_y(new Object[] { l }), this.Vulcan_A(new Object[] { n2 }));
        }
        final Object instance = WrappedPacketOutGameStateChange.reasonClassConstructor.newInstance(this.Vulcan_y(new Object[] { l }));
        try {
            if (WrappedPacketOutGameStateChange.valueFloatMode) {
                return WrappedPacketOutGameStateChange.packetConstructor.newInstance(instance, (float)this.Vulcan_A(new Object[] { n2 }));
            }
        }
        catch (final Exception ex3) {
            throw a(ex3);
        }
        final Object instance2 = WrappedPacketOutGameStateChange.packetConstructor.newInstance(instance, this.Vulcan_A(new Object[] { n2 }));
        if (vulcan_I) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance2;
    }
    
    public static void Vulcan_D(final boolean vulcan_l) {
        WrappedPacketOutGameStateChange.Vulcan_l = vulcan_l;
    }
    
    public static boolean Vulcan_O() {
        return WrappedPacketOutGameStateChange.Vulcan_l;
    }
    
    public static boolean Vulcan_I() {
        final boolean vulcan_O = Vulcan_O();
        try {
            if (!vulcan_O) {
                return true;
            }
        }
        catch (final NullPointerException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        b = Vulcan_a.a(-6767407231953954869L, -4133668754513129493L, MethodHandles.lookup().lookupClass()).a(12141905929663L);
        if (!Vulcan_O()) {
            Vulcan_D(true);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
