// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.systemchat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.play.out.chat.WrappedPacketOutChat$ChatPosition;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutSystemChat extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private String message;
    private WrappedPacketOutChat$ChatPosition position;
    private static AbstractCheck[] Vulcan_v;
    private static final long b;
    
    public WrappedPacketOutSystemChat(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutSystemChat(final String message, final WrappedPacketOutChat$ChatPosition position) {
        final long n = WrappedPacketOutSystemChat.b ^ 0x7C40B74BAD1AL;
        Vulcan_k();
        this.message = message;
        try {
            this.position = position;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_S(new AbstractCheck[3]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_k = Vulcan_k();
        try {
            Label_0089: {
                AbstractCheck[] array2 = null;
                Label_0047: {
                    try {
                        array2 = vulcan_k;
                        if (longValue < 0L) {
                            break Label_0089;
                        }
                        if (array2 != null) {
                            break Label_0089;
                        }
                        final ServerVersion serverVersion = WrappedPacketOutSystemChat.version;
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (b) {
                            break Label_0047;
                        }
                        break Label_0089;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final ServerVersion serverVersion = WrappedPacketOutSystemChat.version;
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (!b) {
                            break Label_0089;
                        }
                        WrappedPacketOutSystemChat.packetConstructor = PacketTypeClasses$Play$Server.SYSTEM_CHAT.getConstructor(String.class, Boolean.TYPE);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array2 != null) {
                            WrappedPacketOutSystemChat.packetConstructor = PacketTypeClasses$Play$Server.SYSTEM_CHAT.getConstructor(String.class, Integer.TYPE);
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    public String Vulcan_A(final Object[] array) {
        final long n = WrappedPacketOutSystemChat.b ^ (long)array[0];
        final AbstractCheck[] vulcan_k = Vulcan_k();
        Label_0042: {
            try {
                final WrappedPacketOutSystemChat wrappedPacketOutSystemChat = this;
                if (vulcan_k != null) {
                    return wrappedPacketOutSystemChat.message;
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
                    return this.readString(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutSystemChat wrappedPacketOutSystemChat = this;
        return wrappedPacketOutSystemChat.message;
    }
    
    public void Vulcan_j(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_k:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnonnull       75
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          67
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_0       
        //    51: aload_2        
        //    52: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.writeString:(ILjava/lang/String;)V
        //    55: aload           5
        //    57: ifnull          79
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_2        
        //    76: putfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.message:Ljava/lang/String;
        //    79: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 53 07 00 33 04 07 00 36 00 01 07 00 18 03 4D 07 00 18 03 43 07 00 18 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     60     63     67     Ljava/lang/RuntimeException;
        //  49     68     71     75     Ljava/lang/RuntimeException;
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
    
    public WrappedPacketOutChat$ChatPosition Vulcan_G(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_k:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       115
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          114
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: aload           4
        //    47: ifnonnull       105
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    60: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    63: ifeq            102
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: iconst_1       
        //    75: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.readBoolean:(I)Z
        //    78: ifeq            98
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.GAME_INFO:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //    91: goto            101
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.SYSTEM:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   101: areturn        
        //   102: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   105: aload_0        
        //   106: iconst_0       
        //   107: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.readInt:(I)I
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.Vulcan_M:(Lio/github/repooper/packetevents/utils/server/ServerVersion;I)Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   113: areturn        
        //   114: aload_0        
        //   115: getfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.position:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   118: areturn        
        //    StackMapTable: 00 0F FF 00 26 00 04 07 00 02 07 00 53 04 07 00 36 00 01 07 00 18 03 4A 07 00 18 43 07 00 4A 4B 07 00 18 03 4A 07 00 18 03 45 07 00 18 03 42 07 00 35 00 42 07 00 4A 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  57     81     84     88     Ljava/lang/RuntimeException;
        //  73     94     94     98     Ljava/lang/RuntimeException;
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
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_k:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    29: astore          5
        //    31: aload_0        
        //    32: aload           5
        //    34: ifnonnull       134
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          126
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: lload_2        
        //    51: lconst_0       
        //    52: lcmp           
        //    53: iflt            121
        //    56: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    59: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    62: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    65: ifeq            105
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: iconst_1       
        //    77: aload           4
        //    79: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.GAME_INFO:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //    82: if_acmpne       100
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: iconst_1       
        //    93: goto            101
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: iconst_0       
        //   101: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.writeBoolean:(IZ)V
        //   104: return         
        //   105: aload_0        
        //   106: lload_2        
        //   107: lconst_0       
        //   108: lcmp           
        //   109: ifle            127
        //   112: iconst_0       
        //   113: aload           4
        //   115: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.ordinal:()I
        //   118: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.writeInt:(II)V
        //   121: aload           5
        //   123: ifnull          139
        //   126: aload_0        
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: aload           4
        //   136: putfield        io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.position:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   139: return         
        //    StackMapTable: 00 10 FF 00 2E 00 05 07 00 02 07 00 53 04 07 00 35 07 00 36 00 01 07 00 18 03 54 07 00 18 03 4C 07 00 18 FF 00 03 00 05 07 00 02 07 00 53 04 07 00 35 07 00 36 00 02 07 00 02 01 43 07 00 18 FF 00 03 00 05 07 00 02 07 00 53 04 07 00 35 07 00 36 00 02 07 00 02 01 FF 00 00 00 05 07 00 02 07 00 53 04 07 00 35 07 00 36 00 03 07 00 02 01 01 03 0F 04 40 07 00 02 42 07 00 18 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     68     71     75     Ljava/lang/RuntimeException;
        //  50     85     88     92     Ljava/lang/RuntimeException;
        //  75     96     96     100    Ljava/lang/RuntimeException;
        //  105    127    130    134    Ljava/lang/RuntimeException;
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
    
    @Override
    public Object asNMSPacket() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          124644229101296
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          50606842496561
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          80505080263100
        //    19: lxor           
        //    20: lstore          5
        //    22: pop2           
        //    23: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_k:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    26: astore          7
        //    28: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    31: aload           7
        //    33: ifnonnull       190
        //    36: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    39: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    42: ifeq            131
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.packetConstructor:Ljava/lang/reflect/Constructor;
        //    55: iconst_2       
        //    56: anewarray       Ljava/lang/Object;
        //    59: dup            
        //    60: iconst_0       
        //    61: aload_0        
        //    62: lload_3        
        //    63: iconst_1       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x2         
        //    68: dup_x2         
        //    69: pop            
        //    70: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    73: iconst_0       
        //    74: swap           
        //    75: aastore        
        //    76: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_A:([Ljava/lang/Object;)Ljava/lang/String;
        //    79: aastore        
        //    80: dup            
        //    81: iconst_1       
        //    82: aload_0        
        //    83: lload           5
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   101: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.GAME_INFO:Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   104: if_acmpne       122
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   113: athrow         
        //   114: iconst_1       
        //   115: goto            123
        //   118: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: iconst_0       
        //   123: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   126: aastore        
        //   127: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   130: areturn        
        //   131: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.packetConstructor:Ljava/lang/reflect/Constructor;
        //   134: iconst_2       
        //   135: anewarray       Ljava/lang/Object;
        //   138: dup            
        //   139: iconst_0       
        //   140: aload_0        
        //   141: lload_3        
        //   142: iconst_1       
        //   143: anewarray       Ljava/lang/Object;
        //   146: dup_x2         
        //   147: dup_x2         
        //   148: pop            
        //   149: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   152: iconst_0       
        //   153: swap           
        //   154: aastore        
        //   155: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_A:([Ljava/lang/Object;)Ljava/lang/String;
        //   158: aastore        
        //   159: dup            
        //   160: iconst_1       
        //   161: aload_0        
        //   162: lload           5
        //   164: iconst_1       
        //   165: anewarray       Ljava/lang/Object;
        //   168: dup_x2         
        //   169: dup_x2         
        //   170: pop            
        //   171: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   174: iconst_0       
        //   175: swap           
        //   176: aastore        
        //   177: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/systemchat/WrappedPacketOutSystemChat.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition;
        //   180: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/chat/WrappedPacketOutChat$ChatPosition.ordinal:()I
        //   183: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   186: aastore        
        //   187: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   190: aload           7
        //   192: ifnull          208
        //   195: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   198: istore          8
        //   200: iinc            8, 1
        //   203: iload           8
        //   205: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   208: areturn        
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 04 04 04 07 00 36 00 01 07 00 9F 03 79 07 00 9F FF 00 03 00 05 07 00 02 04 04 04 07 00 36 00 04 07 00 B1 07 00 53 07 00 53 01 43 07 00 9F FF 00 03 00 05 07 00 02 04 04 04 07 00 36 00 04 07 00 B1 07 00 53 07 00 53 01 FF 00 00 00 05 07 00 02 04 04 04 07 00 36 00 05 07 00 B1 07 00 53 07 00 53 01 01 07 7A 07 00 A7 51 07 00 A7
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  28     45     48     52     Ljava/lang/Exception;
        //  36     107    110    114    Ljava/lang/Exception;
        //  52     118    118    122    Ljava/lang/Exception;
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
    
    public static void Vulcan_S(final AbstractCheck[] vulcan_v) {
        WrappedPacketOutSystemChat.Vulcan_v = vulcan_v;
    }
    
    public static AbstractCheck[] Vulcan_k() {
        return WrappedPacketOutSystemChat.Vulcan_v;
    }
    
    static {
        b = Vulcan_a.a(5204368841060510836L, -6879007830663778860L, MethodHandles.lookup().lookupClass()).a(86659653944693L);
        if (Vulcan_k() != null) {
            Vulcan_S(new AbstractCheck[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
