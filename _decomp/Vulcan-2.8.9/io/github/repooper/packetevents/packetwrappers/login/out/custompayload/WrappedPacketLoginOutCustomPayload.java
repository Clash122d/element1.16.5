// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.out.custompayload;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginOutCustomPayload extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor constructor;
    private static Constructor packetDataSerializerConstructor;
    private int messageID;
    private String channelName;
    private byte[] data;
    private static AbstractCheck[] Vulcan_h;
    private static final long b;
    
    public WrappedPacketLoginOutCustomPayload(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketLoginOutCustomPayload(final int messageID, final String channelName, final byte[] data) {
        final long n = WrappedPacketLoginOutCustomPayload.b ^ 0x3F272161DAD7L;
        Vulcan_y();
        this.messageID = messageID;
        try {
            this.channelName = channelName;
            this.data = data;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_u(new AbstractCheck[3]);
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        WrappedPacketLoginOutCustomPayload.v_1_17 = WrappedPacketLoginOutCustomPayload.version.Vulcan_i(ServerVersion.v_1_17);
        final AbstractCheck[] vulcan_y = Vulcan_y();
        final Class custom_PAYLOAD = PacketTypeClasses$Login$Server.CUSTOM_PAYLOAD;
        final AbstractCheck[] array2 = vulcan_y;
        Label_0060: {
            Class clazz;
            AbstractCheck[] array3;
            try {
                final Class packetDataSerializerClass;
                clazz = (packetDataSerializerClass = custom_PAYLOAD);
                array3 = array2;
                if (longValue <= 0L) {
                    break Label_0060;
                }
                if (array3 != null) {
                    break Label_0060;
                }
                if (clazz == null) {
                    return;
                }
            }
            catch (final NoSuchMethodException ex) {
                throw a(ex);
            }
            try {
                final Class packetDataSerializerClass2 = NMSUtils.packetDataSerializerClass;
                Label_0094: {
                    Label_0078: {
                        try {
                            if (array3 != null) {
                                break Label_0078;
                            }
                            if (clazz == null) {
                                break Label_0094;
                            }
                        }
                        catch (final NoSuchMethodException ex2) {
                            throw a(ex2);
                        }
                        final Class packetDataSerializerClass = NMSUtils.packetDataSerializerClass;
                    }
                    WrappedPacketLoginOutCustomPayload.packetDataSerializerConstructor = packetDataSerializerClass2.getConstructor(NMSUtils.byteBufClass);
                }
            }
            catch (final NoSuchMethodException ex3) {
                ex3.printStackTrace();
            }
        }
        try {
            WrappedPacketLoginOutCustomPayload.constructor = custom_PAYLOAD.getConstructor(Integer.TYPE, NMSUtils.minecraftKeyClass, NMSUtils.packetDataSerializerClass);
        }
        catch (final NoSuchMethodException ex4) {
            throw new IllegalStateException("PacketEvents is unable to resolve the PacketPlayOutCustomPayload constructor.");
        }
    }
    
    public int Vulcan_I(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       78
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          77
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: aload_0        
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.v_1_17:Z
        //    46: aload           4
        //    48: ifnonnull       69
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: ifeq            72
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: iconst_1       
        //    69: goto            73
        //    72: iconst_0       
        //    73: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.readInt:(I)I
        //    76: ireturn        
        //    77: aload_0        
        //    78: getfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.messageID:I
        //    81: ireturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 60 04 07 00 3C 00 01 07 00 1D 03 4B 07 00 1D FF 00 03 00 04 07 00 02 07 00 60 04 07 00 3C 00 02 07 00 02 01 45 07 00 1D 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 60 04 07 00 3C 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 60 04 07 00 3C 00 02 07 00 02 01 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  23     35     38     42     Ljava/lang/IllegalStateException;
        //  29     51     54     58     Ljava/lang/IllegalStateException;
        //  42     61     64     68     Ljava/lang/IllegalStateException;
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
    
    public void Vulcan_q(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       102
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          94
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.v_1_17:Z
        //    57: aload           5
        //    59: ifnonnull       80
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: ifeq            83
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: iload           4
        //    86: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.writeInt:(II)V
        //    89: aload           5
        //    91: ifnull          107
        //    94: aload_0        
        //    95: goto            102
        //    98: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: iload           4
        //   104: putfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.messageID:I
        //   107: return         
        //    StackMapTable: 00 0D FF 00 31 00 05 07 00 02 07 00 60 04 01 07 00 3C 00 01 07 00 1D 03 4B 07 00 1D FF 00 03 00 05 07 00 02 07 00 60 04 01 07 00 3C 00 02 07 00 02 01 45 07 00 1D 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 60 04 01 07 00 3C 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 60 04 01 07 00 3C 00 02 07 00 02 01 09 43 07 00 1D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  34     46     49     53     Ljava/lang/IllegalStateException;
        //  40     62     65     69     Ljava/lang/IllegalStateException;
        //  53     72     75     79     Ljava/lang/IllegalStateException;
        //  84     95     98     102    Ljava/lang/IllegalStateException;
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
    
    public String Vulcan_W(final Object[] array) {
        final long l = WrappedPacketLoginOutCustomPayload.b ^ (long)array[0] ^ 0x6F0B627AF9FCL;
        final AbstractCheck[] vulcan_y = Vulcan_y();
        Label_0051: {
            try {
                final WrappedPacketLoginOutCustomPayload wrappedPacketLoginOutCustomPayload = this;
                if (vulcan_y != null) {
                    return wrappedPacketLoginOutCustomPayload.channelName;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0051;
                }
                break Label_0051;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.Vulcan_V(new Object[] { l, 0 });
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketLoginOutCustomPayload wrappedPacketLoginOutCustomPayload = this;
        return wrappedPacketLoginOutCustomPayload.channelName;
    }
    
    public void Vulcan_r(final Object[] p0) {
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
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          17618997735461
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnonnull       114
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          106
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: aload_0        
        //    60: iconst_0       
        //    61: lload           5
        //    63: aload           4
        //    65: iconst_3       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_2       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x2         
        //    75: dup_x2         
        //    76: pop            
        //    77: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    80: iconst_1       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x1         
        //    84: swap           
        //    85: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    88: iconst_0       
        //    89: swap           
        //    90: aastore        
        //    91: invokevirtual   io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_A:([Ljava/lang/Object;)V
        //    94: aload           7
        //    96: ifnull          119
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: aload_0        
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   113: athrow         
        //   114: aload           4
        //   116: putfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.channelName:Ljava/lang/String;
        //   119: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 60 04 07 00 3A 04 07 00 3C 00 01 07 00 1D 03 6A 07 00 1D 03 43 07 00 1D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  40     52     55     59     Ljava/lang/IllegalStateException;
        //  46     99     102    106    Ljava/lang/IllegalStateException;
        //  59     107    110    114    Ljava/lang/IllegalStateException;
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
    
    public byte[] Vulcan_D(final Object[] array) {
        final long l = WrappedPacketLoginOutCustomPayload.b ^ (long)array[0] ^ 0x4AB4EC29A0F9L;
        final AbstractCheck[] vulcan_y = Vulcan_y();
        Label_0124: {
            try {
                final WrappedPacketLoginOutCustomPayload wrappedPacketLoginOutCustomPayload = this;
                if (vulcan_y != null) {
                    return wrappedPacketLoginOutCustomPayload.data;
                }
                if (this.packet == null) {
                    break Label_0124;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            return PacketEvents.Vulcan_g().Vulcan_v().Vulcan_s(new Object[] { new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.packetDataSerializerClass))).readObject(0, NMSUtils.byteBufClass), l });
        }
        final WrappedPacketLoginOutCustomPayload wrappedPacketLoginOutCustomPayload = this;
        return wrappedPacketLoginOutCustomPayload.data;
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [B
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          18676022601214
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnonnull       125
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          117
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    62: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_v:()Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil;
        //    65: aload_0        
        //    66: iconst_0       
        //    67: anewarray       Ljava/lang/Object;
        //    70: invokespecial   io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/Object;
        //    73: aload           4
        //    75: lload           5
        //    77: iconst_3       
        //    78: anewarray       Ljava/lang/Object;
        //    81: dup_x2         
        //    82: dup_x2         
        //    83: pop            
        //    84: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    87: iconst_2       
        //    88: swap           
        //    89: aastore        
        //    90: dup_x1         
        //    91: swap           
        //    92: iconst_1       
        //    93: swap           
        //    94: aastore        
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokeinterface io/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil.Vulcan_B:([Ljava/lang/Object;)V
        //   105: aload           7
        //   107: ifnull          130
        //   110: goto            117
        //   113: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   116: athrow         
        //   117: aload_0        
        //   118: goto            125
        //   121: invokestatic    io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   124: athrow         
        //   125: aload           4
        //   127: putfield        io/github/repooper/packetevents/packetwrappers/login/out/custompayload/WrappedPacketLoginOutCustomPayload.data:[B
        //   130: return         
        //    StackMapTable: 00 07 FF 00 37 00 06 07 00 02 07 00 60 04 07 00 3B 04 07 00 3C 00 01 07 00 1D 03 75 07 00 1D 03 43 07 00 1D 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  40     52     55     59     Ljava/lang/IllegalStateException;
        //  46     110    113    117    Ljava/lang/IllegalStateException;
        //  59     118    121    125    Ljava/lang/IllegalStateException;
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
    
    private Object Vulcan_v(final Object[] array) {
        return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.packetDataSerializerClass))).readObject(0, NMSUtils.byteBufClass);
    }
    
    @Override
    public Object asNMSPacket() {
        final long l = WrappedPacketLoginOutCustomPayload.b ^ 0x21943039EE17L ^ 0x2298B5217622L;
        final AbstractCheck[] vulcan_y = Vulcan_y();
        final Object vulcan_g = PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { this.data });
        final Object vulcan_B = NMSUtils.Vulcan_B(new Object[] { this.channelName });
        final AbstractCheck[] array = vulcan_y;
        final Object instance = WrappedPacketLoginOutCustomPayload.constructor.newInstance(this.Vulcan_I(new Object[] { l }), vulcan_B, WrappedPacketLoginOutCustomPayload.packetDataSerializerConstructor.newInstance(vulcan_g));
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Server.CUSTOM_PAYLOAD != null) {
                return true;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_u(final AbstractCheck[] vulcan_h) {
        WrappedPacketLoginOutCustomPayload.Vulcan_h = vulcan_h;
    }
    
    public static AbstractCheck[] Vulcan_y() {
        return WrappedPacketLoginOutCustomPayload.Vulcan_h;
    }
    
    static {
        b = Vulcan_a.a(-8833054016959645579L, -5169643496905237210L, MethodHandles.lookup().lookupClass()).a(56414885203964L);
        if (Vulcan_y() != null) {
            Vulcan_u(new AbstractCheck[1]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
