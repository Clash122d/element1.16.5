// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.attributesnapshot;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import java.util.function.Supplier;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import java.util.UUID;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class AttributeModifierWrapper extends WrappedPacket
{
    private static boolean supplierPresent;
    private static Class operationEnumClass;
    private static Class attributeModifierClass;
    private static Constructor attributeModifierConstructor;
    private static String Vulcan_R;
    private static final long b;
    
    public AttributeModifierWrapper(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public AttributeModifierWrapper(final UUID uuid, final String s, final double d, final AttributeModifierWrapper$Operation attributeModifierWrapper$Operation) {
        super(Vulcan_B(new Object[] { uuid, AttributeModifierWrapper.b ^ 0x32E49760CFC1L ^ 0x2BF426C2C3BDL, s, d, attributeModifierWrapper$Operation }).packet);
    }
    
    public static AttributeModifierWrapper Vulcan_B(final Object[] array) {
        final UUID uuid = (UUID)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final double doubleValue = (double)array[3];
        final AttributeModifierWrapper$Operation attributeModifierWrapper$Operation = (AttributeModifierWrapper$Operation)array[4];
        final long n = AttributeModifierWrapper.b ^ longValue;
        final String vulcan_g = Vulcan_g();
        if (AttributeModifierWrapper.attributeModifierConstructor == null) {
            try {
                Class attributeModifierClass = null;
                Class[] parameterTypes = null;
                int n2 = 0;
                Class<Integer> clazz2 = null;
                Label_0115: {
                    Label_0112: {
                        Label_0109: {
                            try {
                                attributeModifierClass = AttributeModifierWrapper.attributeModifierClass;
                                parameterTypes = new Class[] { UUID.class, String.class, Double.TYPE, null };
                                n2 = 3;
                                final Class clazz = clazz2 = AttributeModifierWrapper.operationEnumClass;
                                if (vulcan_g == null) {
                                    break Label_0109;
                                }
                                if (clazz != null) {
                                    break Label_0112;
                                }
                            }
                            catch (final NoSuchMethodException ex) {
                                throw a(ex);
                            }
                            clazz2 = Integer.TYPE;
                        }
                        break Label_0115;
                    }
                    clazz2 = AttributeModifierWrapper.operationEnumClass;
                }
                parameterTypes[n2] = clazz2;
                AttributeModifierWrapper.attributeModifierConstructor = attributeModifierClass.getConstructor((Class[])parameterTypes);
            }
            catch (final NoSuchMethodException ex2) {
                ex2.printStackTrace();
            }
        }
        final int ordinal = attributeModifierWrapper$Operation.ordinal();
        Object o = null;
        try {
            Class operationEnumClass = null;
            Label_0203: {
                Label_0200: {
                    try {
                        operationEnumClass = AttributeModifierWrapper.operationEnumClass;
                        if (vulcan_g == null) {
                            break Label_0203;
                        }
                        if (operationEnumClass != null) {
                            break Label_0200;
                        }
                    }
                    catch (final NoSuchMethodException ex3) {
                        throw a(ex3);
                    }
                    o = AttributeModifierWrapper.attributeModifierConstructor.newInstance(uuid, s, doubleValue, ordinal);
                    return new AttributeModifierWrapper(new NMSPacket(o));
                }
                final Class operationEnumClass2 = AttributeModifierWrapper.operationEnumClass;
            }
            o = AttributeModifierWrapper.attributeModifierConstructor.newInstance(uuid, s, doubleValue, EnumUtil.Vulcan_d(new Object[] { operationEnumClass, ordinal }));
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex4) {
            ((Throwable)ex4).printStackTrace();
        }
        return new AttributeModifierWrapper(new NMSPacket(o));
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        final long i = longValue ^ 0xD3684CF7602L;
        final String vulcan_g = Vulcan_g();
        boolean supplierPresent = false;
        Label_0098: {
            try {
                if (Reflection.Vulcan_Y(new Object[] { this.packet.Vulcan_y(new Object[0]).getClass(), Supplier.class, 0, l }) != null) {
                    supplierPresent = true;
                    break Label_0098;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            supplierPresent = false;
        }
        AttributeModifierWrapper.supplierPresent = supplierPresent;
        AttributeModifierWrapper.operationEnumClass = SubclassUtil.Vulcan_e(new Object[] { i, this.packet.Vulcan_y(new Object[0]).getClass(), "Operation" });
        AttributeModifierWrapper.attributeModifierClass = NMSUtils.Vulcan_o(new Object[] { "AttributeModifier" });
        if (vulcan_g == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public double Vulcan_n(final Object[] array) {
        return this.readDouble(0);
    }
    
    public void Vulcan_o(final Object[] array) {
        this.writeDouble(0, (double)array[0]);
    }
    
    public AttributeModifierWrapper$Operation Vulcan_R(final Object[] array) {
        final long n = AttributeModifierWrapper.b ^ (long)array[0];
        if (AttributeModifierWrapper.operationEnumClass == null) {
            return AttributeModifierWrapper$Operation.values()[this.readInt(0)];
        }
        return AttributeModifierWrapper$Operation.values()[this.readEnumConstant(0, AttributeModifierWrapper.operationEnumClass).ordinal()];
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
        //     4: checkcast       Lio/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper$Operation;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.Vulcan_g:()Ljava/lang/String;
        //    28: astore          5
        //    30: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.operationEnumClass:Ljava/lang/Class;
        //    33: aload           5
        //    35: ifnull          79
        //    38: ifnonnull       69
        //    41: goto            48
        //    44: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    47: athrow         
        //    48: aload_0        
        //    49: iconst_0       
        //    50: aload_2        
        //    51: invokevirtual   io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper$Operation.ordinal:()I
        //    54: invokevirtual   io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.writeInt:(II)V
        //    57: aload           5
        //    59: ifnonnull       112
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.operationEnumClass:Ljava/lang/Class;
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload_2        
        //    80: invokevirtual   io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper$Operation.ordinal:()I
        //    83: iconst_2       
        //    84: anewarray       Ljava/lang/Object;
        //    87: dup_x1         
        //    88: swap           
        //    89: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    92: iconst_1       
        //    93: swap           
        //    94: aastore        
        //    95: dup_x1         
        //    96: swap           
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   103: astore          6
        //   105: aload_0        
        //   106: iconst_0       
        //   107: aload           6
        //   109: invokevirtual   io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.writeEnumConstant:(ILjava/lang/Enum;)V
        //   112: return         
        //    StackMapTable: 00 07 FF 00 2C 00 05 07 00 02 07 00 57 07 00 46 04 07 00 40 00 01 07 00 88 03 50 07 00 88 03 45 07 00 88 43 07 00 50 20
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     41     44     48     Ljava/lang/RuntimeException;
        //  38     62     65     69     Ljava/lang/RuntimeException;
        //  48     72     75     79     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0048:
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
    
    public String Vulcan_z(final Object[] array) {
        final long n = AttributeModifierWrapper.b ^ (long)array[0];
        if (AttributeModifierWrapper.supplierPresent) {
            return ((Supplier)this.readObject(0, Supplier.class)).get();
        }
        return this.readString(0);
    }
    
    public void Vulcan_s(final Object[] array) {
        final String s = (String)array[0];
        final long n = AttributeModifierWrapper.b ^ (long)array[1];
        final String vulcan_g = Vulcan_g();
        while (true) {
            if (AttributeModifierWrapper.supplierPresent) {
                final Supplier<String> supplier = AttributeModifierWrapper::lambda$setName$0;
                try {
                    this.writeObject(0, supplier);
                    if (n >= 0L) {
                        if (vulcan_g == null) {
                            this.writeString(0, s);
                        }
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                return;
            }
            continue;
        }
    }
    
    public UUID Vulcan_W(final Object[] array) {
        return (UUID)this.readObject(0, UUID.class);
    }
    
    public void Vulcan_U(final Object[] array) {
        this.writeObject(0, array[0]);
    }
    
    public NMSPacket Vulcan_J(final Object[] array) {
        return this.packet;
    }
    
    private static String lambda$setName$0(final String s) {
        return s;
    }
    
    public static void Vulcan_G(final String vulcan_R) {
        AttributeModifierWrapper.Vulcan_R = vulcan_R;
    }
    
    public static String Vulcan_g() {
        return AttributeModifierWrapper.Vulcan_R;
    }
    
    static {
        b = Vulcan_a.a(-8176372419376896864L, 457779085589337791L, MethodHandles.lookup().lookupClass()).a(85367078165573L);
        if (Vulcan_g() == null) {
            Vulcan_G("tQu86b");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
