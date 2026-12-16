// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.entityaction;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public final class WrappedPacketInEntityAction extends WrappedPacketEntityAbstraction
{
    private static Class enumPlayerActionClass;
    private static boolean newerThan_v_1_8_8;
    private static int Vulcan_m;
    private static final long c;
    
    public WrappedPacketInEntityAction(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0xD3684CF7602L;
        final long i = longValue ^ 0x447D978C5FA4L;
        final int vulcan_v = Vulcan_v();
        int n5 = 0;
        int n4 = 0;
        Label_0188: {
            Label_0132: {
                Label_0080: {
                    int n2;
                    try {
                        final int n3;
                        n2 = (n3 = (n4 = (n5 = (WrappedPacketInEntityAction.version.Vulcan_E(ServerVersion.v_1_8_8) ? 1 : 0))));
                        if (vulcan_v == 0) {
                            break Label_0132;
                        }
                        WrappedPacketInEntityAction.newerThan_v_1_8_8 = (n2 != 0);
                        final String s = "EnumPlayerAction";
                        final int n6 = 1;
                        final Object[] array2 = new Object[n6];
                        final int n7 = 0;
                        array2[n7] = s;
                        WrappedPacketInEntityAction.enumPlayerActionClass = NMSUtils.Vulcan_G(array2);
                        final Class clazz = WrappedPacketInEntityAction.enumPlayerActionClass;
                        if (clazz == null) {
                            break Label_0080;
                        }
                        break Label_0080;
                    }
                    catch (final UnsupportedOperationException ex) {
                        throw a(ex);
                    }
                    try {
                        WrappedPacketInEntityAction.newerThan_v_1_8_8 = (n2 != 0);
                        final String s = "EnumPlayerAction";
                        final int n6 = 1;
                        final Object[] array2 = new Object[n6];
                        final int n7 = 0;
                        array2[n7] = s;
                        WrappedPacketInEntityAction.enumPlayerActionClass = NMSUtils.Vulcan_G(array2);
                        final Class clazz = WrappedPacketInEntityAction.enumPlayerActionClass;
                        if (clazz == null) {
                            WrappedPacketInEntityAction.enumPlayerActionClass = SubclassUtil.Vulcan_e(new Object[] { l, PacketTypeClasses$Play$Client.ENTITY_ACTION, "EnumPlayerAction" });
                        }
                    }
                    catch (final UnsupportedOperationException ex2) {
                        throw a(ex2);
                    }
                }
                int n3;
                n4 = (n3 = (n5 = (WrappedPacketInEntityAction.version.Vulcan_i(ServerVersion.v_1_20_6) ? 1 : 0)));
                try {
                    if (n <= 0L) {
                        break Label_0188;
                    }
                    if (n3 != 0) {
                        WrappedPacketInEntityAction.enumPlayerActionClass = SubclassUtil.Vulcan_i(new Object[] { i, PacketTypeClasses$Play$Client.ENTITY_ACTION, 0 });
                    }
                }
                catch (final UnsupportedOperationException ex3) {
                    throw a(ex3);
                }
            }
            n5 = (n4 = vulcan_v);
        }
        if (n > 0L) {
            if (n4 != 0) {
                return;
            }
            n5 = AbstractCheck.Vulcan_U();
        }
        int n8 = n5;
        AbstractCheck.Vulcan_y(++n8);
    }
    
    public WrappedPacketInEntityAction$PlayerAction Vulcan_a(final Object[] array) {
        final long n = WrappedPacketInEntityAction.c ^ (long)array[0];
        final int vulcan_K = Vulcan_K();
        if (WrappedPacketInEntityAction.enumPlayerActionClass == null) {
            return WrappedPacketInEntityAction$PlayerAction.Vulcan_j((byte)(this.readInt(1) - 1));
        }
        final Enum enumConstant = this.readEnumConstant(0, WrappedPacketInEntityAction.enumPlayerActionClass);
        byte newerThan_v_1_8_8 = 0;
        Label_0073: {
            int n2;
            try {
                n2 = (newerThan_v_1_8_8 = (byte)(WrappedPacketInEntityAction.newerThan_v_1_8_8 ? 1 : 0));
                if (vulcan_K != 0) {
                    return WrappedPacketInEntityAction$PlayerAction.Vulcan_j(newerThan_v_1_8_8);
                }
                if (n2 != 0) {
                    break Label_0073;
                }
                return WrappedPacketInEntityAction$PlayerAction.Vulcan_X(enumConstant.name());
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    return WrappedPacketInEntityAction$PlayerAction.Vulcan_X(enumConstant.name());
                }
                newerThan_v_1_8_8 = (byte)enumConstant.ordinal();
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return WrappedPacketInEntityAction$PlayerAction.Vulcan_j(newerThan_v_1_8_8);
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
        //     4: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          45392207755840
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          88418817136813
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_K:()I
        //    44: istore          9
        //    46: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.enumPlayerActionClass:Ljava/lang/Class;
        //    49: ifnonnull       78
        //    52: aload_2        
        //    53: getfield        io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.actionID:B
        //    56: istore          10
        //    58: aload_0        
        //    59: iconst_1       
        //    60: iload           10
        //    62: iconst_1       
        //    63: iadd           
        //    64: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.writeInt:(II)V
        //    67: iload           9
        //    69: lload_3        
        //    70: lconst_0       
        //    71: lcmp           
        //    72: iflt            301
        //    75: ifeq            298
        //    78: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.newerThan_v_1_8_8:Z
        //    81: ifeq            189
        //    84: goto            91
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    90: athrow         
        //    91: aload_2        
        //    92: iload           9
        //    94: ifne            176
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   103: athrow         
        //   104: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.RIDING_JUMP:Lio/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction;
        //   107: if_acmpne       149
        //   110: goto            117
        //   113: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   116: athrow         
        //   117: aload_0        
        //   118: lload           7
        //   120: aload_2        
        //   121: iconst_2       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x1         
        //   126: swap           
        //   127: iconst_1       
        //   128: swap           
        //   129: aastore        
        //   130: dup_x2         
        //   131: dup_x2         
        //   132: pop            
        //   133: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   136: iconst_0       
        //   137: swap           
        //   138: aastore        
        //   139: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_Y:([Ljava/lang/Object;)V
        //   142: goto            149
        //   145: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   148: athrow         
        //   149: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.enumPlayerActionClass:Ljava/lang/Class;
        //   152: aload_2        
        //   153: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.Vulcan_N:()B
        //   156: iconst_2       
        //   157: anewarray       Ljava/lang/Object;
        //   160: dup_x1         
        //   161: swap           
        //   162: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   165: iconst_1       
        //   166: swap           
        //   167: aastore        
        //   168: dup_x1         
        //   169: swap           
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   176: astore          10
        //   178: lload_3        
        //   179: lconst_0       
        //   180: lcmp           
        //   181: ifle            228
        //   184: iload           9
        //   186: ifeq            291
        //   189: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.enumPlayerActionClass:Ljava/lang/Class;
        //   192: aload_2        
        //   193: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.name:()Ljava/lang/String;
        //   196: lload           5
        //   198: dup2_x1        
        //   199: pop2           
        //   200: iconst_3       
        //   201: anewarray       Ljava/lang/Object;
        //   204: dup_x1         
        //   205: swap           
        //   206: iconst_2       
        //   207: swap           
        //   208: aastore        
        //   209: dup_x2         
        //   210: dup_x2         
        //   211: pop            
        //   212: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   215: iconst_1       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   226: astore          10
        //   228: aload           10
        //   230: iload           9
        //   232: ifne            289
        //   235: ifnonnull       291
        //   238: goto            245
        //   241: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   244: athrow         
        //   245: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.enumPlayerActionClass:Ljava/lang/Class;
        //   248: aload_2        
        //   249: getfield        io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction$PlayerAction.alias:Ljava/lang/String;
        //   252: lload           5
        //   254: dup2_x1        
        //   255: pop2           
        //   256: iconst_3       
        //   257: anewarray       Ljava/lang/Object;
        //   260: dup_x1         
        //   261: swap           
        //   262: iconst_2       
        //   263: swap           
        //   264: aastore        
        //   265: dup_x2         
        //   266: dup_x2         
        //   267: pop            
        //   268: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   271: iconst_1       
        //   272: swap           
        //   273: aastore        
        //   274: dup_x1         
        //   275: swap           
        //   276: iconst_0       
        //   277: swap           
        //   278: aastore        
        //   279: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   282: goto            289
        //   285: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   288: athrow         
        //   289: astore          10
        //   291: aload_0        
        //   292: iconst_0       
        //   293: aload           10
        //   295: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.writeEnumConstant:(ILjava/lang/Enum;)V
        //   298: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   301: lload_3        
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            315
        //   307: ifne            325
        //   310: iinc            9, 1
        //   313: iload           9
        //   315: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.Vulcan_B:(I)V
        //   318: goto            325
        //   321: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/entityaction/WrappedPacketInEntityAction.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   324: athrow         
        //   325: return         
        //    StackMapTable: 00 16 FF 00 4E 00 07 07 00 02 07 00 40 07 00 74 04 04 04 01 00 00 48 07 00 15 03 48 07 00 15 43 07 00 74 48 07 00 15 03 5B 07 00 15 03 5A 07 00 7E 0C FC 00 26 07 00 7E 4C 07 00 15 03 67 07 00 15 43 07 00 7E 01 FA 00 06 42 01 4D 01 45 07 00 15 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  58     84     87     91     Ljava/lang/UnsupportedOperationException;
        //  78     97     100    104    Ljava/lang/UnsupportedOperationException;
        //  91     110    113    117    Ljava/lang/UnsupportedOperationException;
        //  104    142    145    149    Ljava/lang/UnsupportedOperationException;
        //  228    238    241    245    Ljava/lang/UnsupportedOperationException;
        //  235    282    285    289    Ljava/lang/UnsupportedOperationException;
        //  298    318    321    325    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0078:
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
    
    public int Vulcan_n(final Object[] array) {
        final long n = WrappedPacketInEntityAction.c ^ (long)array[0];
        try {
            if (WrappedPacketInEntityAction.enumPlayerActionClass == null) {
                return this.readInt(2);
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
        return this.readInt(1);
    }
    
    public void Vulcan_v(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketInEntityAction.c ^ (long)array[1];
        final int vulcan_v = Vulcan_v();
        Label_0077: {
            Label_0052: {
                try {
                    if (vulcan_v == 0) {
                        break Label_0077;
                    }
                    final Class clazz = WrappedPacketInEntityAction.enumPlayerActionClass;
                    if (clazz == null) {
                        break Label_0052;
                    }
                    break Label_0077;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    final Class clazz = WrappedPacketInEntityAction.enumPlayerActionClass;
                    if (clazz != null) {
                        break Label_0077;
                    }
                    this.writeInt(2, intValue);
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n > 0L) {
                    if (vulcan_v == 0) {
                        this.writeInt(1, intValue);
                    }
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public static void Vulcan_B(final int vulcan_m) {
        WrappedPacketInEntityAction.Vulcan_m = vulcan_m;
    }
    
    public static int Vulcan_K() {
        return WrappedPacketInEntityAction.Vulcan_m;
    }
    
    public static int Vulcan_v() {
        final int vulcan_K = Vulcan_K();
        try {
            if (vulcan_K == 0) {
                return 22;
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        c = Vulcan_a.a(2875924149080035379L, -7630603723338938475L, MethodHandles.lookup().lookupClass()).a(245186156829058L);
        if (Vulcan_K() != 0) {
            Vulcan_B(5);
        }
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
        return ex;
    }
}
