// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.title;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutTitle extends WrappedPacket implements SendableWrapper
{
    private static Class enumTitleActionClass;
    private static Constructor packetConstructor;
    private WrappedPacketOutTitle$TitleAction action;
    private String text;
    private int fadeInTicks;
    private int stayTicks;
    private int fadeOutTicks;
    private static final long b;
    
    public WrappedPacketOutTitle(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutTitle(final WrappedPacketOutTitle$TitleAction action, final String text, final int fadeInTicks, final int stayTicks, final int fadeOutTicks) {
        final long n = WrappedPacketOutTitle.b ^ 0x4966206290A6L;
        WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        try {
            this.action = action;
            this.text = text;
            this.fadeInTicks = fadeInTicks;
            this.stayTicks = stayTicks;
            this.fadeOutTicks = fadeOutTicks;
            if (AbstractCheck.Vulcan_U() == 0) {
                WrappedPacketOutTitle$TitleAction.Vulcan_z(new AbstractCheck[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        WrappedPacketOutTitle.enumTitleActionClass = SubclassUtil.Vulcan_i(new Object[] { (long)array[0] ^ 0x447D978C5FA4L, PacketTypeClasses$Play$Server.TITLE, 0 });
        try {
            WrappedPacketOutTitle.packetConstructor = PacketTypeClasses$Play$Server.TITLE.getConstructor(WrappedPacketOutTitle.enumTitleActionClass, NMSUtils.iChatBaseComponentClass, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public WrappedPacketOutTitle$TitleAction Vulcan_S(final Object[] array) {
        final long n = WrappedPacketOutTitle.b ^ (long)array[0];
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0062: {
            try {
                final WrappedPacketOutTitle wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    return wrappedPacketOutTitle.action;
                }
                if (this.packet == null) {
                    break Label_0062;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return WrappedPacketOutTitle$TitleAction.values()[this.readEnumConstant(0, WrappedPacketOutTitle.enumTitleActionClass).ordinal()];
        }
        final WrappedPacketOutTitle wrappedPacketOutTitle = this;
        return wrappedPacketOutTitle.action;
    }
    
    public void Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketOutTitle$TitleAction action = (WrappedPacketOutTitle$TitleAction)array[1];
        final long n = WrappedPacketOutTitle.b ^ longValue;
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        WrappedPacketOutTitle wrappedPacketOutTitle = null;
        Label_0098: {
            try {
                wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    break Label_0098;
                }
                if (this.packet == null) {
                    break Label_0098;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutTitle.enumTitleActionClass, action.ordinal() });
            try {
                wrappedPacketOutTitle = this;
                if (n >= 0L) {
                    this.writeEnumConstant(0, vulcan_d);
                    if (vulcan_Y == null) {
                        return;
                    }
                    wrappedPacketOutTitle = this;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        wrappedPacketOutTitle.action = action;
    }
    
    public String Vulcan_u(final Object[] array) {
        final long l = WrappedPacketOutTitle.b ^ (long)array[0] ^ 0x7E15F28E1BBFL;
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0051: {
            try {
                final WrappedPacketOutTitle wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    return wrappedPacketOutTitle.text;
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
                    return this.Vulcan_n(new Object[] { l, 0 });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutTitle wrappedPacketOutTitle = this;
        return wrappedPacketOutTitle.text;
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
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          117197488724567
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle$TitleAction.Vulcan_Y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       112
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          104
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: iconst_0       
        //    60: lload           5
        //    62: aload_2        
        //    63: iconst_3       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x1         
        //    68: swap           
        //    69: iconst_2       
        //    70: swap           
        //    71: aastore        
        //    72: dup_x2         
        //    73: dup_x2         
        //    74: pop            
        //    75: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    78: iconst_1       
        //    79: swap           
        //    80: aastore        
        //    81: dup_x1         
        //    82: swap           
        //    83: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.Vulcan_B:([Ljava/lang/Object;)V
        //    92: aload           7
        //    94: ifnull          116
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload_2        
        //   113: putfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.text:Ljava/lang/String;
        //   116: return         
        //    StackMapTable: 00 07 FF 00 36 00 06 07 00 02 07 00 7B 07 00 3F 04 04 07 00 41 00 01 07 00 1C 03 69 07 00 1C 03 43 07 00 1C 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     97     100    104    Ljava/lang/RuntimeException;
        //  58     105    108    112    Ljava/lang/RuntimeException;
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
    
    public int Vulcan_s(final Object[] array) {
        final long n = WrappedPacketOutTitle.b ^ (long)array[0];
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0042: {
            try {
                final WrappedPacketOutTitle wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    return wrappedPacketOutTitle.fadeInTicks;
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
        final WrappedPacketOutTitle wrappedPacketOutTitle = this;
        return wrappedPacketOutTitle.fadeInTicks;
    }
    
    public void Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketOutTitle.b ^ longValue;
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        WrappedPacketOutTitle wrappedPacketOutTitle = null;
        Label_0068: {
            Label_0053: {
                try {
                    wrappedPacketOutTitle = this;
                    if (vulcan_Y != null) {
                        break Label_0068;
                    }
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        break Label_0053;
                    }
                    break Label_0053;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        this.writeInt(0, intValue);
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            wrappedPacketOutTitle = this;
        }
        wrappedPacketOutTitle.fadeInTicks = intValue;
    }
    
    public int Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutTitle.b ^ (long)array[0];
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0042: {
            try {
                final WrappedPacketOutTitle wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    return wrappedPacketOutTitle.stayTicks;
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
        final WrappedPacketOutTitle wrappedPacketOutTitle = this;
        return wrappedPacketOutTitle.stayTicks;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle$TitleAction.Vulcan_Y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.writeInt:(II)V
        //    60: aload           5
        //    62: ifnull          85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.stayTicks:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 7B 04 01 07 00 41 00 01 07 00 1C 03 4E 07 00 1C 03 43 07 00 1C 43 07 00 02 04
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
    
    public int Vulcan_o(final Object[] array) {
        final long n = WrappedPacketOutTitle.b ^ (long)array[0];
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0042: {
            try {
                final WrappedPacketOutTitle wrappedPacketOutTitle = this;
                if (vulcan_Y != null) {
                    return wrappedPacketOutTitle.fadeOutTicks;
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
                    return this.readInt(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutTitle wrappedPacketOutTitle = this;
        return wrappedPacketOutTitle.fadeOutTicks;
    }
    
    public void Vulcan_T(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle$TitleAction.Vulcan_Y:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_2       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.writeInt:(II)V
        //    58: aload           5
        //    60: ifnull          82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/title/WrappedPacketOutTitle.fadeOutTicks:I
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 7B 01 04 07 00 41 00 01 07 00 1C 03 4D 07 00 1C 03 43 07 00 1C 43 07 00 02 03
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
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        Label_0063: {
            boolean vulcan_E = false;
            boolean vulcan_S = false;
            AbstractCheck[] array2 = null;
            Label_0047: {
                boolean b;
                try {
                    b = (vulcan_S = (vulcan_E = WrappedPacketOutTitle.version.Vulcan_E(ServerVersion.v_1_7_10)));
                    array2 = vulcan_Y;
                    if (longValue < 0L) {
                        break Label_0063;
                    }
                    if (array2 != null) {
                        break Label_0063;
                    }
                    if (b) {
                        break Label_0047;
                    }
                    return false;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        return false;
                    }
                    vulcan_E = (vulcan_S = WrappedPacketOutTitle.version.Vulcan_S(ServerVersion.v_1_17));
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (array2 != null) {
                    return vulcan_E;
                }
                if (!vulcan_S) {
                    return false;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return true;
        vulcan_E = false;
        return vulcan_E;
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutTitle.b ^ 0x922E2867ADL;
        final long l = n ^ 0x483807668FB4L;
        final long i = n ^ 0x1FAB872427A2L;
        final long j = n ^ 0x1346BCC37B4FL;
        final long k = n ^ 0x3099705243FAL;
        final long m = n ^ 0x1A89732A6ACBL;
        final long l2 = n ^ 0x5868953940CL;
        final AbstractCheck[] vulcan_Y = WrappedPacketOutTitle$TitleAction.Vulcan_Y();
        final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutTitle.enumTitleActionClass, this.Vulcan_S(new Object[] { l }).ordinal() });
        final AbstractCheck[] array = vulcan_Y;
        final Object instance = WrappedPacketOutTitle.packetConstructor.newInstance(vulcan_d, NMSUtils.Vulcan_W(new Object[] { this.Vulcan_u(new Object[] { m }), l2 }), this.Vulcan_s(new Object[] { j }), this.Vulcan_t(new Object[] { i }), this.Vulcan_o(new Object[] { k }));
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    static {
        b = Vulcan_a.a(7001365421548715291L, 5533870507351816873L, MethodHandles.lookup().lookupClass()).a(113130994948833L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
