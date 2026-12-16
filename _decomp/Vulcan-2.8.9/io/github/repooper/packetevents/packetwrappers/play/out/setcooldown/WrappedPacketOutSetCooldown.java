// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.setcooldown;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutSetCooldown extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private Object nmsItem;
    private int cooldownTicks;
    private static AbstractCheck[] Vulcan_H;
    private static final long b;
    
    public WrappedPacketOutSetCooldown(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutSetCooldown(final Object nmsItem, final int cooldownTicks) {
        final long n = WrappedPacketOutSetCooldown.b ^ 0x64A86E7D6FA1L;
        this.nmsItem = nmsItem;
        Vulcan_r();
        this.cooldownTicks = cooldownTicks;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_Z(new AbstractCheck[1]);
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
            WrappedPacketOutSetCooldown.packetConstructor = PacketTypeClasses$Play$Server.SET_COOLDOWN.getConstructor(NMSUtils.nmsItemClass, Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutSetCooldown.version.Vulcan_E(ServerVersion.v_1_8_8);
    }
    
    public ItemStack Vulcan_C(final Object[] array) {
        try {
            return NMSUtils.Vulcan_k(new Object[] { NMSUtils.itemStackConstructor.newInstance(this.readObject(0, NMSUtils.nmsItemClass)) });
        }
        catch (final InvocationTargetException | InstantiationException | IllegalAccessException ex) {
            ((Throwable)ex).printStackTrace();
            return new ItemStack(Material.AIR);
        }
    }
    
    public Object Vulcan_f(final Object[] array) {
        return this.nmsItem;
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          41801898423849
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       120
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          112
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //    62: lload           5
        //    64: iconst_0       
        //    65: aload_2        
        //    66: iconst_4       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x1         
        //    71: swap           
        //    72: iconst_3       
        //    73: swap           
        //    74: aastore        
        //    75: dup_x1         
        //    76: swap           
        //    77: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    80: iconst_2       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x2         
        //    84: dup_x2         
        //    85: pop            
        //    86: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    89: iconst_1       
        //    90: swap           
        //    91: aastore        
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.Vulcan_u:([Ljava/lang/Object;)V
        //   100: aload           7
        //   102: ifnull          124
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: aload_0        
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_2        
        //   121: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.nmsItem:Ljava/lang/Object;
        //   124: return         
        //    StackMapTable: 00 07 FF 00 36 00 06 07 00 02 07 00 5C 07 00 33 04 04 07 00 34 00 01 07 00 18 03 71 07 00 18 03 43 07 00 18 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     105    108    112    Ljava/lang/RuntimeException;
        //  58     113    116    120    Ljava/lang/RuntimeException;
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
    
    @Override
    public Object asNMSPacket() {
        final long l = WrappedPacketOutSetCooldown.b ^ 0x233D6A12B8D1L ^ 0x5ECF96936A18L;
        final AbstractCheck[] vulcan_r = Vulcan_r();
        final Object instance = WrappedPacketOutSetCooldown.packetConstructor.newInstance(this.nmsItem, this.Vulcan_o(new Object[] { l }));
        if (vulcan_r != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public int Vulcan_o(final Object[] array) {
        final long n = WrappedPacketOutSetCooldown.b ^ (long)array[0];
        final AbstractCheck[] vulcan_r = Vulcan_r();
        Label_0042: {
            try {
                final WrappedPacketOutSetCooldown wrappedPacketOutSetCooldown = this;
                if (vulcan_r != null) {
                    return wrappedPacketOutSetCooldown.cooldownTicks;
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
        final WrappedPacketOutSetCooldown wrappedPacketOutSetCooldown = this;
        return wrappedPacketOutSetCooldown.cooldownTicks;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.Vulcan_r:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnonnull       80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.writeInt:(II)V
        //    60: aload           5
        //    62: ifnull          85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/setcooldown/WrappedPacketOutSetCooldown.cooldownTicks:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 5C 04 01 07 00 34 00 01 07 00 18 03 4E 07 00 18 03 43 07 00 18 43 07 00 02 04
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
    
    public static void Vulcan_Z(final AbstractCheck[] vulcan_H) {
        WrappedPacketOutSetCooldown.Vulcan_H = vulcan_H;
    }
    
    public static AbstractCheck[] Vulcan_r() {
        return WrappedPacketOutSetCooldown.Vulcan_H;
    }
    
    static {
        b = Vulcan_a.a(-155624588167867156L, 5752476081462729713L, MethodHandles.lookup().lookupClass()).a(104213432919306L);
        if (Vulcan_r() != null) {
            Vulcan_Z(new AbstractCheck[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
