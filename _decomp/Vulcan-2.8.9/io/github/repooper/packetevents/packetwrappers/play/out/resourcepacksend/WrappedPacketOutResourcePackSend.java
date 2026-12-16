// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.resourcepacksend;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutResourcePackSend extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private String url;
    private String hash;
    private boolean forced;
    private String forcedMessage;
    private static int[] Vulcan_J;
    private static final long b;
    
    public WrappedPacketOutResourcePackSend(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutResourcePackSend(final String url, final String hash) {
        final long n = WrappedPacketOutResourcePackSend.b ^ 0x503E81A454DCL;
        Vulcan_W();
        try {
            this.url = url;
            this.hash = hash;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_O(new int[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] vulcan_W = Vulcan_W();
        WrappedPacketOutResourcePackSend.v_1_17 = WrappedPacketOutResourcePackSend.version.Vulcan_i(ServerVersion.v_1_17);
        final int[] array2 = vulcan_W;
        try {
            Label_0106: {
                int[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue < 0L) {
                            break Label_0106;
                        }
                        if (array3 == null) {
                            break Label_0106;
                        }
                        final boolean b = WrappedPacketOutResourcePackSend.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0106;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutResourcePackSend.v_1_17;
                        if (!b) {
                            break Label_0106;
                        }
                        WrappedPacketOutResourcePackSend.packetConstructor = PacketTypeClasses$Play$Server.RESOURCE_PACK_SEND.getConstructor(String.class, String.class, Boolean.TYPE, NMSUtils.iChatBaseComponentClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array3 == null) {
                            WrappedPacketOutResourcePackSend.packetConstructor = PacketTypeClasses$Play$Server.RESOURCE_PACK_SEND.getConstructor(String.class, String.class);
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
    
    public String Vulcan_N(final Object[] array) {
        final long n = WrappedPacketOutResourcePackSend.b ^ (long)array[0];
        final int[] vulcan_W = Vulcan_W();
        Label_0042: {
            try {
                final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
                if (vulcan_W == null) {
                    return wrappedPacketOutResourcePackSend.url;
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
        final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
        return wrappedPacketOutResourcePackSend.url;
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_W:()[I
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnull          75
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          67
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_0       
        //    51: aload_2        
        //    52: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.writeString:(ILjava/lang/String;)V
        //    55: aload           5
        //    57: ifnonnull       79
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_2        
        //    76: putfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.url:Ljava/lang/String;
        //    79: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 55 07 00 36 04 07 00 37 00 01 07 00 1B 03 4D 07 00 1B 03 43 07 00 1B 43 07 00 02 03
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
    
    public String Vulcan_e(final Object[] array) {
        final long n = WrappedPacketOutResourcePackSend.b ^ (long)array[0];
        final int[] vulcan_W = Vulcan_W();
        Label_0042: {
            try {
                final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
                if (vulcan_W == null) {
                    return wrappedPacketOutResourcePackSend.hash;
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
                    return this.readString(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
        return wrappedPacketOutResourcePackSend.hash;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_W:()[I
        //    29: astore          5
        //    31: aload_0        
        //    32: aload           5
        //    34: ifnull          77
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          69
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload_0        
        //    51: iconst_1       
        //    52: aload           4
        //    54: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.writeString:(ILjava/lang/String;)V
        //    57: aload           5
        //    59: ifnonnull       82
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: aload_0        
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload           4
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.hash:Ljava/lang/String;
        //    82: return         
        //    StackMapTable: 00 07 FF 00 2E 00 05 07 00 02 07 00 55 04 07 00 36 07 00 37 00 01 07 00 1B 03 4E 07 00 1B 03 43 07 00 1B 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     43     46     50     Ljava/lang/RuntimeException;
        //  37     62     65     69     Ljava/lang/RuntimeException;
        //  50     70     73     77     Ljava/lang/RuntimeException;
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
    
    public Optional Vulcan_U(final Object[] array) {
        final long n = WrappedPacketOutResourcePackSend.b ^ (long)array[0];
        final int[] vulcan_W = Vulcan_W();
        try {
            if (!WrappedPacketOutResourcePackSend.v_1_17) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Label_0056: {
            try {
                final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
                if (vulcan_W == null) {
                    return Optional.of(wrappedPacketOutResourcePackSend.forced);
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
                    return Optional.of(this.readBoolean(0));
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutResourcePackSend wrappedPacketOutResourcePackSend = this;
        return Optional.of(wrappedPacketOutResourcePackSend.forced);
    }
    
    public void Vulcan_v(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_W:()[I
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.v_1_17:Z
        //    36: ifeq            101
        //    39: aload_0        
        //    40: aload           5
        //    42: ifnull          97
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: lload_3        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: iflt            90
        //    58: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    61: ifnull          89
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iconst_0       
        //    73: iload_2        
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.writeBoolean:(IZ)V
        //    77: aload           5
        //    79: ifnonnull       101
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iload_2        
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.forced:Z
        //   101: return         
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 07 00 55 01 04 07 00 37 00 01 07 00 1B 43 07 00 02 4E 07 00 1B 03 4D 07 00 1B 03 40 07 00 02 42 07 00 1B 43 07 00 02 03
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
    
    public Optional Vulcan_o(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          32962983800856
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_W:()[I
        //    30: astore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.v_1_17:Z
        //    35: ifeq            108
        //    38: aload_0        
        //    39: aload           6
        //    41: ifnull          101
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    54: ifnull          100
        //    57: goto            64
        //    60: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    63: athrow         
        //    64: aload_0        
        //    65: lload           4
        //    67: iconst_0       
        //    68: iconst_2       
        //    69: anewarray       Ljava/lang/Object;
        //    72: dup_x1         
        //    73: swap           
        //    74: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    77: iconst_1       
        //    78: swap           
        //    79: aastore        
        //    80: dup_x2         
        //    81: dup_x2         
        //    82: pop            
        //    83: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/String;
        //    92: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    95: areturn        
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload_0        
        //   101: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.forcedMessage:Ljava/lang/String;
        //   104: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   107: areturn        
        //   108: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   111: areturn        
        //    StackMapTable: 00 08 FF 00 2F 00 05 07 00 02 07 00 55 04 04 07 00 37 00 01 07 00 1B 43 07 00 02 48 07 00 1B 03 5F 07 00 1B 03 40 07 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     44     47     51     Ljava/lang/RuntimeException;
        //  38     57     60     64     Ljava/lang/RuntimeException;
        //  51     96     96     100    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_x(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          75365180741976
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_W:()[I
        //    38: astore          7
        //    40: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.v_1_17:Z
        //    43: ifeq            138
        //    46: aload_0        
        //    47: aload           7
        //    49: ifnull          133
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: lload_2        
        //    60: lconst_0       
        //    61: lcmp           
        //    62: ifle            126
        //    65: getfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    68: ifnull          125
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_0       
        //    80: lload           5
        //    82: aload           4
        //    84: iconst_3       
        //    85: anewarray       Ljava/lang/Object;
        //    88: dup_x1         
        //    89: swap           
        //    90: iconst_2       
        //    91: swap           
        //    92: aastore        
        //    93: dup_x2         
        //    94: dup_x2         
        //    95: pop            
        //    96: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    99: iconst_1       
        //   100: swap           
        //   101: aastore        
        //   102: dup_x1         
        //   103: swap           
        //   104: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.Vulcan_B:([Ljava/lang/Object;)V
        //   113: aload           7
        //   115: ifnonnull       138
        //   118: goto            125
        //   121: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   124: athrow         
        //   125: aload_0        
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: aload           4
        //   135: putfield        io/github/repooper/packetevents/packetwrappers/play/out/resourcepacksend/WrappedPacketOutResourcePackSend.forcedMessage:Ljava/lang/String;
        //   138: return         
        //    StackMapTable: 00 0A FF 00 37 00 06 07 00 02 07 00 55 04 07 00 36 04 07 00 37 00 01 07 00 1B 43 07 00 02 4E 07 00 1B 03 6A 07 00 1B 03 40 07 00 02 42 07 00 1B 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     71     74     78     Ljava/lang/RuntimeException;
        //  59     118    121    125    Ljava/lang/RuntimeException;
        //  78     126    129    133    Ljava/lang/RuntimeException;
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
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutResourcePackSend.version.Vulcan_E(ServerVersion.v_1_7_10);
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutResourcePackSend.b ^ 0x2F5855F72C40L;
        final long n2 = n ^ 0x129032FAB51BL;
        final long n3 = n ^ 0x333894FD5B2EL;
        final long l = n ^ 0x56AC308B8A81L;
        final long i = n ^ 0x73E9DA26C5FAL;
        final long j = n ^ 0x5868953940CL;
        final int[] vulcan_W = Vulcan_W();
        try {
            if (WrappedPacketOutResourcePackSend.v_1_17) {
                return WrappedPacketOutResourcePackSend.packetConstructor.newInstance(this.Vulcan_N(new Object[] { n3 }), this.Vulcan_e(new Object[] { n2 }), this.Vulcan_U(new Object[] { i }).get(), NMSUtils.Vulcan_W(new Object[] { this.Vulcan_o(new Object[] { l }).get(), j }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final Object instance = WrappedPacketOutResourcePackSend.packetConstructor.newInstance(this.Vulcan_N(new Object[] { n3 }), this.Vulcan_e(new Object[] { n2 }));
        if (vulcan_W == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_O(final int[] vulcan_J) {
        WrappedPacketOutResourcePackSend.Vulcan_J = vulcan_J;
    }
    
    public static int[] Vulcan_W() {
        return WrappedPacketOutResourcePackSend.Vulcan_J;
    }
    
    static {
        b = Vulcan_a.a(704614850367578163L, -4559439448797726482L, MethodHandles.lookup().lookupClass()).a(149487995627571L);
        if (Vulcan_W() == null) {
            Vulcan_O(new int[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
