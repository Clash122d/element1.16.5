// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityequipment;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.pair.MojangPairUtils;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import org.bukkit.entity.Entity;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.ArrayList;
import io.github.repooper.packetevents.utils.pair.Pair;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityEquipment extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Class enumItemSlotClass;
    private static Constructor packetConstructor;
    private List equipment;
    private WrappedPacketOutEntityEquipment$EquipmentSlot legacySlot;
    private ItemStack legacyItemStack;
    private static final long c;
    
    public WrappedPacketOutEntityEquipment(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntityEquipment(final int i, final WrappedPacketOutEntityEquipment$EquipmentSlot legacySlot, final ItemStack legacyItemStack) {
        final long l = WrappedPacketOutEntityEquipment.c ^ 0x33EC948CE6A8L ^ 0x6AEB7D9E3554L;
        WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        this.Vulcan_p(new Object[] { i, l });
        final Pair pair = new Pair(legacySlot, legacyItemStack);
        try {
            (this.equipment = new ArrayList()).add(pair);
            this.legacySlot = legacySlot;
            this.legacyItemStack = legacyItemStack;
            if (AbstractCheck.Vulcan_K() != 0) {
                WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_X("uX0RBc");
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a((Exception)ex);
        }
    }
    
    public WrappedPacketOutEntityEquipment(final Entity entity, final WrappedPacketOutEntityEquipment$EquipmentSlot legacySlot, final ItemStack legacyItemStack) {
        final long n = WrappedPacketOutEntityEquipment.c ^ 0x57C8E0078899L ^ 0x611D12126CC4L;
        final int n2 = (int)(n >>> 32);
        final long n3 = n << 32 >>> 32;
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        final String s = vulcan_u;
        this.Vulcan_W(entity, n2, n3);
        (this.equipment = new ArrayList()).add(new Pair(legacySlot, legacyItemStack));
        this.legacySlot = legacySlot;
        this.legacyItemStack = legacyItemStack;
        if (s != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public WrappedPacketOutEntityEquipment(final int i, final List equipment) {
        final long l = WrappedPacketOutEntityEquipment.c ^ 0xF4D099B8798L ^ 0x564AE0895464L;
        this.Vulcan_p(new Object[] { i, l });
        this.equipment = equipment;
        this.legacySlot = (WrappedPacketOutEntityEquipment$EquipmentSlot)equipment.get(0).Vulcan_y(new Object[0]);
        this.legacyItemStack = (ItemStack)equipment.get(0).Vulcan_Z(new Object[0]);
    }
    
    public WrappedPacketOutEntityEquipment(final Entity entity, final List equipment) {
        final long n = WrappedPacketOutEntityEquipment.c ^ 0x296AC2A79AA7L ^ 0x1FBF30B27EFAL;
        final int n2 = (int)(n >>> 32);
        final long n3 = n << 32 >>> 32;
        this.Vulcan_W(entity, n2, n3);
        this.equipment = equipment;
        this.legacySlot = (WrappedPacketOutEntityEquipment$EquipmentSlot)equipment.get(0).Vulcan_y(new Object[0]);
        this.legacyItemStack = (ItemStack)equipment.get(0).Vulcan_Z(new Object[0]);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        WrappedPacketOutEntityEquipment.v_1_17 = WrappedPacketOutEntityEquipment.version.Vulcan_i(ServerVersion.v_1_17);
        final String s = vulcan_u;
        try {
            Label_0090: {
                String s2 = null;
                Label_0053: {
                    try {
                        s2 = s;
                        if (longValue <= 0L) {
                            break Label_0090;
                        }
                        if (s2 != null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutEntityEquipment.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutEntityEquipment.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutEntityEquipment.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_EQUIPMENT.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (s2 != null) {
                            WrappedPacketOutEntityEquipment.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_EQUIPMENT.getConstructor((Class[])new Class[0]);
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
        Class enumItemSlotClass = null;
        Label_0155: {
            Class clazz;
            try {
                WrappedPacketOutEntityEquipment.enumItemSlotClass = NMSUtils.Vulcan_G(new Object[] { "EnumItemSlot" });
                clazz = (enumItemSlotClass = WrappedPacketOutEntityEquipment.enumItemSlotClass);
                if (s != null) {
                    break Label_0155;
                }
                if (clazz == null) {
                    break Label_0155;
                }
                return;
            }
            catch (final NoSuchMethodException ex5) {
                throw a(ex5);
            }
            try {
                if (clazz != null) {
                    return;
                }
                enumItemSlotClass = NMSUtils.Vulcan_F(new Object[] { "world.entity.EnumItemSlot" });
            }
            catch (final NoSuchMethodException ex6) {
                throw a(ex6);
            }
        }
        WrappedPacketOutEntityEquipment.enumItemSlotClass = enumItemSlotClass;
    }
    
    private WrappedPacketOutEntityEquipment$EquipmentSlot Vulcan_S(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       124
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          123
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: aload           4
        //    47: ifnonnull       107
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    60: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    63: ifeq            92
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: iconst_1       
        //    75: lload_2        
        //    76: lconst_0       
        //    77: lcmp           
        //    78: ifle            94
        //    81: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.readInt:(I)I
        //    84: i2b            
        //    85: istore          5
        //    87: aload           4
        //    89: ifnull          117
        //    92: aload_0        
        //    93: iconst_0       
        //    94: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.enumItemSlotClass:Ljava/lang/Class;
        //    97: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: astore          6
        //   109: aload           6
        //   111: invokevirtual   java/lang/Enum.ordinal:()I
        //   114: i2b            
        //   115: istore          5
        //   117: iload           5
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_b:(B)Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   122: areturn        
        //   123: aload_0        
        //   124: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.legacySlot:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   127: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 9E 04 07 00 60 00 01 07 00 1C 03 4A 07 00 1C 43 07 00 94 4B 07 00 1C 03 12 FF 00 01 00 04 07 00 02 07 00 9E 04 07 00 60 00 02 07 00 02 01 48 07 00 1C 43 07 00 D5 FC 00 09 01 FA 00 05 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  23     35     38     42     Ljava/lang/UnsupportedOperationException;
        //  29     50     53     57     Ljava/lang/UnsupportedOperationException;
        //  42     66     69     73     Ljava/lang/UnsupportedOperationException;
        //  87     100    103    107    Ljava/lang/UnsupportedOperationException;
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
    
    private void Vulcan_n(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u:()Ljava/lang/String;
        //    29: astore          5
        //    31: aload_0        
        //    32: aload           5
        //    34: ifnonnull       172
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          164
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    53: aload           5
        //    55: ifnonnull       144
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: lload_2        
        //    66: lconst_0       
        //    67: lcmp           
        //    68: ifle            137
        //    71: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    74: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    77: ifeq            109
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: aload_0        
        //    88: iconst_1       
        //    89: aload           4
        //    91: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_n:()B
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.writeInt:(II)V
        //    97: aload           5
        //    99: ifnull          177
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.enumItemSlotClass:Ljava/lang/Class;
        //   112: aload           4
        //   114: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_n:()B
        //   117: iconst_2       
        //   118: anewarray       Ljava/lang/Object;
        //   121: dup_x1         
        //   122: swap           
        //   123: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   126: iconst_1       
        //   127: swap           
        //   128: aastore        
        //   129: dup_x1         
        //   130: swap           
        //   131: iconst_0       
        //   132: swap           
        //   133: aastore        
        //   134: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   137: goto            144
        //   140: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   143: athrow         
        //   144: astore          6
        //   146: aload_0        
        //   147: lload_2        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: ifle            165
        //   153: iconst_0       
        //   154: aload           6
        //   156: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.writeEnumConstant:(ILjava/lang/Enum;)V
        //   159: aload           5
        //   161: ifnull          177
        //   164: aload_0        
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: aload           4
        //   174: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.legacySlot:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   177: return         
        //    StackMapTable: 00 10 FF 00 2E 00 05 07 00 02 07 00 9E 04 07 00 24 07 00 60 00 01 07 00 1C 03 4A 07 00 1C 43 07 00 94 51 07 00 1C 03 51 07 00 1C 03 5B 07 00 D5 42 07 00 1C 43 07 00 D5 13 40 07 00 02 42 07 00 1C 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  31     43     46     50     Ljava/lang/UnsupportedOperationException;
        //  37     58     61     65     Ljava/lang/UnsupportedOperationException;
        //  50     80     83     87     Ljava/lang/UnsupportedOperationException;
        //  65     102    105    109    Ljava/lang/UnsupportedOperationException;
        //  87     137    140    144    Ljava/lang/UnsupportedOperationException;
        //  146    165    168    172    Ljava/lang/UnsupportedOperationException;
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
    
    private ItemStack Vulcan_C(final Object[] array) {
        final long n = WrappedPacketOutEntityEquipment.c ^ (long)array[0];
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        Label_0042: {
            try {
                final WrappedPacketOutEntityEquipment wrappedPacketOutEntityEquipment = this;
                if (vulcan_u != null) {
                    return wrappedPacketOutEntityEquipment.legacyItemStack;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final UnsupportedOperationException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.Vulcan_R(new Object[] { 0 });
                }
            }
            catch (final UnsupportedOperationException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityEquipment wrappedPacketOutEntityEquipment = this;
        return wrappedPacketOutEntityEquipment.legacyItemStack;
    }
    
    private void Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/inventory/ItemStack;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          124257682754501
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u:()Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       112
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          104
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: aload_0        
        //    59: iconst_0       
        //    60: aload_2        
        //    61: lload           5
        //    63: iconst_3       
        //    64: anewarray       Ljava/lang/Object;
        //    67: dup_x2         
        //    68: dup_x2         
        //    69: pop            
        //    70: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    73: iconst_2       
        //    74: swap           
        //    75: aastore        
        //    76: dup_x1         
        //    77: swap           
        //    78: iconst_1       
        //    79: swap           
        //    80: aastore        
        //    81: dup_x1         
        //    82: swap           
        //    83: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.Vulcan_O:([Ljava/lang/Object;)V
        //    92: aload           7
        //    94: ifnull          116
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: aload_0        
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: aload_2        
        //   113: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.legacyItemStack:Lorg/bukkit/inventory/ItemStack;
        //   116: return         
        //    StackMapTable: 00 07 FF 00 36 00 06 07 00 02 07 00 9E 07 00 5E 04 04 07 00 60 00 01 07 00 1C 03 69 07 00 1C 03 43 07 00 1C 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  39     51     54     58     Ljava/lang/UnsupportedOperationException;
        //  45     97     100    104    Ljava/lang/UnsupportedOperationException;
        //  58     105    108    112    Ljava/lang/UnsupportedOperationException;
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
    
    private List Vulcan_p(final Object[] array) {
        final long n2;
        final long n = n2 = (WrappedPacketOutEntityEquipment.c ^ (long)array[0]);
        final long l = n2 ^ 0xFCBC0A1E995L;
        final List vulcan_P = this.Vulcan_P(new Object[] { 0, n2 ^ 0x244064CCCE99L });
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        final ArrayList list = new ArrayList();
        final String s = vulcan_u;
        final Iterator iterator = vulcan_P.iterator();
        ArrayList list2 = null;
    Label_0087:
        while (iterator.hasNext()) {
            final Pair vulcan_v = MojangPairUtils.Vulcan_v(new Object[] { iterator.next(), l });
            final Pair pair = new Pair(WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_b((byte)((Enum)vulcan_v.Vulcan_y(new Object[0])).ordinal()), NMSUtils.Vulcan_k(new Object[] { vulcan_v.Vulcan_Z(new Object[0]) }));
            try {
                do {
                    if (n >= 0L) {
                        list2 = list;
                        if (s != null) {
                            return list2;
                        }
                        list2.add(pair);
                    }
                    if (s != null) {
                        continue;
                    }
                    continue Label_0087;
                } while (n <= 0L);
            }
            catch (final UnsupportedOperationException ex) {
                throw a((Exception)ex);
            }
            break;
        }
        return list2;
    }
    
    private void Vulcan_r(final Object[] array) {
        final List list = (List)array[0];
        final long n = WrappedPacketOutEntityEquipment.c ^ (long)array[1];
        final long l = n ^ 0x416638E400A5L;
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        final ArrayList list2 = new ArrayList(list.size());
        final Iterator iterator = list.iterator();
        final String s = vulcan_u;
    Label_0062:
        while (iterator.hasNext()) {
            final Pair pair = (Pair)iterator.next();
            final Object vulcan_p = MojangPairUtils.Vulcan_p(new Object[] { EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutEntityEquipment.enumItemSlotClass, ((WrappedPacketOutEntityEquipment$EquipmentSlot)pair.Vulcan_y(new Object[0])).Vulcan_n() }), NMSUtils.Vulcan_i(new Object[] { pair.Vulcan_Z(new Object[0]) }) });
            try {
                list2.add(vulcan_p);
                do {
                    final String s2 = s;
                    if (n > 0L && s2 != null) {
                        return;
                    }
                    if (s2 != null) {
                        continue;
                    }
                    continue Label_0062;
                } while (n <= 0L);
            }
            catch (final UnsupportedOperationException ex) {
                throw a((Exception)ex);
            }
            break;
        }
        this.Vulcan_J(new Object[] { 0, list2, l });
    }
    
    public List Vulcan_a(final Object[] array) {
        final long n = WrappedPacketOutEntityEquipment.c ^ (long)array[0];
        final long l = n ^ 0x2EE3E8F6F618L;
        final long i = n ^ 0x79B71584A81L;
        final long j = n ^ 0x2962E3B7E654L;
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        Label_0170: {
            Label_0065: {
                try {
                    final WrappedPacketOutEntityEquipment wrappedPacketOutEntityEquipment = this;
                    if (vulcan_u != null) {
                        return wrappedPacketOutEntityEquipment.equipment;
                    }
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        break Label_0065;
                    }
                    break Label_0170;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a((Exception)ex);
                }
                try {
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket == null) {
                        break Label_0170;
                    }
                    if (!WrappedPacketOutEntityEquipment.version.Vulcan_S(ServerVersion.v_1_16)) {
                        return this.Vulcan_p(new Object[] { l });
                    }
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a((Exception)ex2);
                }
            }
            final ArrayList list = new ArrayList(1);
            list.add(new Pair(this.Vulcan_S(new Object[] { j }), this.Vulcan_C(new Object[] { i })));
            return list;
        }
        final WrappedPacketOutEntityEquipment wrappedPacketOutEntityEquipment = this;
        return wrappedPacketOutEntityEquipment.equipment;
    }
    
    public void Vulcan_Q(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/util/List;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          119908189934070
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          40798498965139
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          128189549236552
        //    45: lxor           
        //    46: lstore          9
        //    48: pop2           
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u:()Ljava/lang/String;
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    55: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_16:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    58: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    61: istore          12
        //    63: astore          11
        //    65: iload           12
        //    67: aload           11
        //    69: ifnonnull       96
        //    72: ifeq            115
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: aload           4
        //    84: invokeinterface java/util/List.size:()I
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: if_icmple       115
        //   100: new             Ljava/lang/UnsupportedOperationException;
        //   103: dup            
        //   104: ldc_w           "The equipment pair list size cannot be greater than one on server versions older than 1.16!"
        //   107: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   110: athrow         
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: aload_0        
        //   116: aload           11
        //   118: ifnonnull       307
        //   121: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   124: ifnull          299
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: lload_2        
        //   135: lconst_0       
        //   136: lcmp           
        //   137: iflt            287
        //   140: iload           12
        //   142: ifeq            261
        //   145: goto            152
        //   148: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: aload           4
        //   154: iconst_0       
        //   155: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   160: checkcast       Lio/github/repooper/packetevents/utils/pair/Pair;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   io/github/repooper/packetevents/utils/pair/Pair.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   170: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   173: astore          13
        //   175: aload           4
        //   177: iconst_0       
        //   178: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   183: checkcast       Lio/github/repooper/packetevents/utils/pair/Pair;
        //   186: iconst_0       
        //   187: anewarray       Ljava/lang/Object;
        //   190: invokevirtual   io/github/repooper/packetevents/utils/pair/Pair.Vulcan_Z:([Ljava/lang/Object;)Ljava/lang/Object;
        //   193: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   196: astore          14
        //   198: aload_0        
        //   199: lload           5
        //   201: aload           13
        //   203: iconst_2       
        //   204: anewarray       Ljava/lang/Object;
        //   207: dup_x1         
        //   208: swap           
        //   209: iconst_1       
        //   210: swap           
        //   211: aastore        
        //   212: dup_x2         
        //   213: dup_x2         
        //   214: pop            
        //   215: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   218: iconst_0       
        //   219: swap           
        //   220: aastore        
        //   221: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.Vulcan_n:([Ljava/lang/Object;)V
        //   224: aload_0        
        //   225: aload           14
        //   227: lload           9
        //   229: iconst_2       
        //   230: anewarray       Ljava/lang/Object;
        //   233: dup_x2         
        //   234: dup_x2         
        //   235: pop            
        //   236: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   239: iconst_1       
        //   240: swap           
        //   241: aastore        
        //   242: dup_x1         
        //   243: swap           
        //   244: iconst_0       
        //   245: swap           
        //   246: aastore        
        //   247: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.Vulcan_E:([Ljava/lang/Object;)V
        //   250: aload           11
        //   252: lload_2        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: iflt            289
        //   258: ifnull          312
        //   261: aload_0        
        //   262: aload           4
        //   264: lload           7
        //   266: iconst_2       
        //   267: anewarray       Ljava/lang/Object;
        //   270: dup_x2         
        //   271: dup_x2         
        //   272: pop            
        //   273: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   276: iconst_1       
        //   277: swap           
        //   278: aastore        
        //   279: dup_x1         
        //   280: swap           
        //   281: iconst_0       
        //   282: swap           
        //   283: aastore        
        //   284: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.Vulcan_r:([Ljava/lang/Object;)V
        //   287: aload           11
        //   289: ifnull          312
        //   292: goto            299
        //   295: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   298: athrow         
        //   299: aload_0        
        //   300: goto            307
        //   303: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   306: athrow         
        //   307: aload           4
        //   309: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment.equipment:Ljava/util/List;
        //   312: return         
        //    StackMapTable: 00 12 FF 00 4E 00 09 07 00 02 07 00 9E 04 07 00 48 04 04 04 07 00 60 01 00 01 07 00 1C 03 49 07 00 1C 43 01 4E 07 00 1C 03 4E 07 00 1C 03 4D 07 00 1C 03 FB 00 6C 19 41 07 00 60 45 07 00 1C 03 43 07 00 1C 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  65     75     78     82     Ljava/lang/UnsupportedOperationException;
        //  72     89     92     96     Ljava/lang/UnsupportedOperationException;
        //  96     111    111    115    Ljava/lang/UnsupportedOperationException;
        //  115    127    130    134    Ljava/lang/UnsupportedOperationException;
        //  121    145    148    152    Ljava/lang/UnsupportedOperationException;
        //  198    292    295    299    Ljava/lang/UnsupportedOperationException;
        //  261    300    303    307    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0261:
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
        final long n = WrappedPacketOutEntityEquipment.c ^ 0x7127AFC3513CL;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x453047520DBEL;
        final long j = n ^ 0x42E6DDD11BD0L;
        final long k = n ^ 0x7FB61D43BDCFL;
        final String vulcan_u = WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_u();
        Object o = null;
        Label_0135: {
            if (WrappedPacketOutEntityEquipment.v_1_17) {
                o = WrappedPacketOutEntityEquipment.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0 } }) }));
                if (vulcan_u == null) {
                    break Label_0135;
                }
            }
            o = WrappedPacketOutEntityEquipment.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutEntityEquipment wrappedPacketOutEntityEquipment = new WrappedPacketOutEntityEquipment(new NMSPacket(o));
        wrappedPacketOutEntityEquipment.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { j }), l });
        wrappedPacketOutEntityEquipment.Vulcan_Q(new Object[] { this.Vulcan_a(new Object[] { i }), k });
        return o;
    }
    
    static {
        c = Vulcan_a.a(8024239937291753614L, 3259523899770906542L, MethodHandles.lookup().lookupClass()).a(187057807234716L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
