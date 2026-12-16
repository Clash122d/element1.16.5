// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.bedit;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket$SupportedVersions;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.player.Hand;
import java.util.Optional;
import org.bukkit.inventory.ItemStack;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInBEdit extends WrappedPacket
{
    private static boolean v_1_13;
    private static boolean v_1_17;
    private static String Vulcan_f;
    private static final long b;
    
    public WrappedPacketInBEdit(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String vulcan_u = Vulcan_u();
        WrappedPacketInBEdit.v_1_13 = WrappedPacketInBEdit.version.Vulcan_i(ServerVersion.v_1_13);
        final String s = vulcan_u;
        int n;
        final int v_1_17 = n = (WrappedPacketInBEdit.version.Vulcan_i(ServerVersion.v_1_17) ? 1 : 0);
        if (longValue > 0L) {
            WrappedPacketInBEdit.v_1_17 = (v_1_17 != 0);
            if (s != null) {
                return;
            }
            n = AbstractCheck.Vulcan_U();
        }
        int n2 = n;
        AbstractCheck.Vulcan_y(++n2);
    }
    
    public ItemStack Vulcan_y(final Object[] array) {
        return this.Vulcan_R(new Object[] { 0 });
    }
    
    public void Vulcan_W(final Object[] array) {
        this.Vulcan_O(new Object[] { 0, array[1], WrappedPacketInBEdit.b ^ (long)array[0] ^ 0x698196AE577DL });
    }
    
    public boolean Vulcan_F(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_m(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_13, ServerVersion.ERROR })
    public Optional Vulcan_g(final Object[] array) {
        final long n = WrappedPacketInBEdit.b ^ (long)array[0];
        final String vulcan_u = Vulcan_u();
        boolean b2 = false;
        Label_0061: {
            Label_0041: {
                boolean b;
                try {
                    b = (b2 = WrappedPacketInBEdit.v_1_17);
                    if (vulcan_u == null) {
                        break Label_0061;
                    }
                    if (b) {
                        break Label_0041;
                    }
                    break Label_0041;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return Optional.of(Hand.values()[this.readInt(0)]);
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b2 = WrappedPacketInBEdit.v_1_13;
        }
        if (b2) {
            return Optional.of(Hand.valueOf(this.readEnumConstant(0, NMSUtils.enumHandClass).name()));
        }
        Optional<Object> empty;
        try {
            empty = Optional.empty();
            if (n >= 0L) {
                if (AbstractCheck.Vulcan_K() != 0) {
                    Vulcan_n("apfyvc");
                }
            }
        }
        catch (final RuntimeException ex3) {
            throw a(ex3);
        }
        return empty;
    }
    
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_13, ServerVersion.ERROR })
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lio/github/repooper/packetevents/utils/player/Hand;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          45303243379430
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.Vulcan_u:()Ljava/lang/String;
        //    38: astore          7
        //    40: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.v_1_17:Z
        //    43: aload           7
        //    45: ifnull          90
        //    48: ifeq            80
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: iconst_0       
        //    60: aload           4
        //    62: invokevirtual   io/github/repooper/packetevents/utils/player/Hand.ordinal:()I
        //    65: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.writeInt:(II)V
        //    68: aload           7
        //    70: ifnonnull       140
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    79: athrow         
        //    80: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.v_1_13:Z
        //    83: goto            90
        //    86: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: ifeq            140
        //    93: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //    96: aload           4
        //    98: invokevirtual   io/github/repooper/packetevents/utils/player/Hand.name:()Ljava/lang/String;
        //   101: lload           5
        //   103: dup2_x1        
        //   104: pop2           
        //   105: iconst_3       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: iconst_2       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   120: iconst_1       
        //   121: swap           
        //   122: aastore        
        //   123: dup_x1         
        //   124: swap           
        //   125: iconst_0       
        //   126: swap           
        //   127: aastore        
        //   128: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   131: astore          8
        //   133: aload_0        
        //   134: iconst_0       
        //   135: aload           8
        //   137: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/bedit/WrappedPacketInBEdit.writeEnumConstant:(ILjava/lang/Enum;)V
        //   140: return         
        //    StackMapTable: 00 07 FF 00 36 00 06 07 00 02 07 00 36 04 07 00 73 04 07 00 38 00 01 07 00 6D 03 51 07 00 6D 03 45 07 00 6D 43 01 31
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     51     54     58     Ljava/lang/RuntimeException;
        //  48     73     76     80     Ljava/lang/RuntimeException;
        //  58     83     86     90     Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_n(final String vulcan_f) {
        WrappedPacketInBEdit.Vulcan_f = vulcan_f;
    }
    
    public static String Vulcan_u() {
        return WrappedPacketInBEdit.Vulcan_f;
    }
    
    static {
        b = Vulcan_a.a(-806015418578635213L, -5432333273604967505L, MethodHandles.lookup().lookupClass()).a(208416519669803L);
        if (Vulcan_u() == null) {
            Vulcan_n("bp9Jjc");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
