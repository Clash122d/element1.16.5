// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.clientcommand;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInClientCommand extends WrappedPacket
{
    private static boolean v_1_16;
    private static Class enumClientCommandClass;
    private static int[] Vulcan_c;
    private static final long b;
    
    public WrappedPacketInClientCommand(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0xD3684CF7602L;
        final long i = longValue ^ 0x447D978C5FA4L;
        WrappedPacketInClientCommand.v_1_16 = WrappedPacketInClientCommand.version.Vulcan_i(ServerVersion.v_1_16);
        final int[] vulcan_u = Vulcan_u();
        WrappedPacketInClientCommand.enumClientCommandClass = NMSUtils.Vulcan_G(new Object[] { "EnumClientCommand" });
        final int[] array2 = vulcan_u;
        Label_0186: {
            Class enumClientCommandClass2 = null;
            Label_0141: {
                Class enumClientCommandClass = null;
                Label_0126: {
                    Label_0080: {
                        Class clazz;
                        try {
                            clazz = (enumClientCommandClass = (enumClientCommandClass2 = WrappedPacketInClientCommand.enumClientCommandClass));
                            if (array2 == null) {
                                break Label_0126;
                            }
                            if (clazz == null) {
                                break Label_0080;
                            }
                            break Label_0186;
                        }
                        catch (final UnsupportedOperationException ex) {
                            throw a(ex);
                        }
                        try {
                            if (clazz != null) {
                                break Label_0186;
                            }
                            WrappedPacketInClientCommand.enumClientCommandClass = SubclassUtil.Vulcan_e(new Object[] { l, PacketTypeClasses$Play$Client.CLIENT_COMMAND, "EnumClientCommand" });
                            enumClientCommandClass2 = (enumClientCommandClass = WrappedPacketInClientCommand.enumClientCommandClass);
                        }
                        catch (final UnsupportedOperationException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (array2 == null) {
                            break Label_0141;
                        }
                        if (enumClientCommandClass == null) {
                            break Label_0141;
                        }
                        break Label_0186;
                    }
                    catch (final UnsupportedOperationException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (enumClientCommandClass != null) {
                        break Label_0186;
                    }
                    enumClientCommandClass2 = SubclassUtil.Vulcan_i(new Object[] { i, PacketTypeClasses$Play$Client.CLIENT_COMMAND, 0 });
                }
                catch (final UnsupportedOperationException ex4) {
                    throw a(ex4);
                }
            }
            WrappedPacketInClientCommand.enumClientCommandClass = enumClientCommandClass2;
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n <= 0L || vulcan_U == 0) {
                    Vulcan_g(new int[vulcan_U]);
                }
            }
            catch (final UnsupportedOperationException ex5) {
                throw a(ex5);
            }
        }
    }
    
    public WrappedPacketInClientCommand$ClientCommand Vulcan_K(final Object[] array) {
        return WrappedPacketInClientCommand$ClientCommand.values()[this.readEnumConstant(0, WrappedPacketInClientCommand.enumClientCommandClass).ordinal()];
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
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          75687532065145
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.Vulcan_u:()[I
        //    37: astore          7
        //    39: aload_2        
        //    40: aload           7
        //    42: ifnull          130
        //    45: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand.OPEN_INVENTORY_ACHIEVEMENT:Lio/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand;
        //    48: if_acmpne       103
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    57: athrow         
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.v_1_16:Z
        //    61: ifeq            103
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    70: athrow         
        //    71: aload_0        
        //    72: lload           5
        //    74: aload_2        
        //    75: iconst_2       
        //    76: anewarray       Ljava/lang/Object;
        //    79: dup_x1         
        //    80: swap           
        //    81: iconst_1       
        //    82: swap           
        //    83: aastore        
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    90: iconst_0       
        //    91: swap           
        //    92: aastore        
        //    93: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.Vulcan_Y:([Ljava/lang/Object;)V
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   102: athrow         
        //   103: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.enumClientCommandClass:Ljava/lang/Class;
        //   106: aload_2        
        //   107: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand$ClientCommand.ordinal:()I
        //   110: iconst_2       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x1         
        //   115: swap           
        //   116: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   119: iconst_1       
        //   120: swap           
        //   121: aastore        
        //   122: dup_x1         
        //   123: swap           
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   130: astore          9
        //   132: aload_0        
        //   133: iconst_0       
        //   134: aload           9
        //   136: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/clientcommand/WrappedPacketInClientCommand.writeEnumConstant:(ILjava/lang/Enum;)V
        //   139: aload           7
        //   141: ifnonnull       157
        //   144: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   147: istore          8
        //   149: iinc            8, 1
        //   152: iload           8
        //   154: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   157: return         
        //    StackMapTable: 00 08 FF 00 36 00 06 07 00 02 07 00 3F 07 00 6D 04 04 07 00 40 00 01 07 00 15 03 48 07 00 15 03 5B 07 00 15 03 5A 07 00 73 FD 00 1A 00 07 00 73
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  45     64     67     71     Ljava/lang/UnsupportedOperationException;
        //  58     96     99     103    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public static void Vulcan_g(final int[] vulcan_c) {
        WrappedPacketInClientCommand.Vulcan_c = vulcan_c;
    }
    
    public static int[] Vulcan_u() {
        return WrappedPacketInClientCommand.Vulcan_c;
    }
    
    static {
        b = Vulcan_a.a(-369152437054101656L, 1887667898098912600L, MethodHandles.lookup().lookupClass()).a(21730169344766L);
        if (Vulcan_u() == null) {
            Vulcan_g(new int[5]);
        }
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
        return ex;
    }
}
