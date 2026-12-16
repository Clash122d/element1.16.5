// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityeffect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.function.Consumer;
import io.github.repooper.packetevents.PacketEvents;
import java.util.Optional;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import org.bukkit.Effect;
import org.bukkit.potion.PotionEffectType;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityEffect extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_7_10;
    private static boolean v_1_17;
    private static boolean v_1_18_2;
    private static boolean v_1_19;
    private static boolean v_1_20_5;
    private static Constructor packetConstructor;
    private static Class holderClass;
    private static Method accessHolderValueMethod;
    private static boolean hasHolder;
    private int effectID;
    private int amplifier;
    private int duration;
    private byte byteMask;
    private boolean byteMaskInitialized;
    private static boolean Vulcan_m;
    private static final long c;
    
    public WrappedPacketOutEntityEffect(final NMSPacket nmsPacket) {
        final long n = WrappedPacketOutEntityEffect.c ^ 0x43AE584326F6L;
        super(nmsPacket, WrappedPacketOutEntityEffect.v_1_17 ? 3 : 0);
        this.byteMaskInitialized = false;
    }
    
    public WrappedPacketOutEntityEffect(final Entity entity, final int effectID, final int amplifier, final int duration) {
        final long n = WrappedPacketOutEntityEffect.c ^ 0xBDDD7F7C6DL;
        super(WrappedPacketOutEntityEffect.v_1_17 ? 3 : 0);
        this.byteMaskInitialized = false;
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.effectID = effectID;
        this.amplifier = amplifier;
        this.duration = duration;
        this.byteMaskInitialized = true;
    }
    
    public WrappedPacketOutEntityEffect(final int entityID, final int effectID, final int amplifier, final int duration, final boolean b, final boolean b2, final boolean b3) {
        final long n = WrappedPacketOutEntityEffect.c ^ 0x1EAB26D2CC36L;
        final boolean vulcan_j = Vulcan_j();
        super(WrappedPacketOutEntityEffect.v_1_17 ? 3 : 0);
        this.byteMaskInitialized = false;
        this.entityID = entityID;
        this.effectID = effectID;
        this.amplifier = amplifier;
        this.duration = duration;
        this.byteMaskInitialized = true;
        this.byteMask = 0;
        boolean b8;
        boolean vulcan_E;
        boolean b7;
        boolean b6;
        boolean b5;
        final boolean b4 = b5 = (b6 = (b7 = (vulcan_E = (b8 = WrappedPacketOutEntityEffect.version.Vulcan_S(ServerVersion.v_1_9)))));
        boolean b12 = false;
        Label_0295: {
            Label_0286: {
                Label_0268: {
                    if (vulcan_j) {
                        Label_0112: {
                            WrappedPacketOutEntityEffect wrappedPacketOutEntityEffect = null;
                            Label_0111: {
                                Label_0108: {
                                    Label_0097: {
                                        try {
                                            if (!b4) {
                                                break Label_0112;
                                            }
                                            wrappedPacketOutEntityEffect = this;
                                            final byte byteMask = (byte)(b ? 1 : 0);
                                            final boolean b9 = b;
                                            final boolean b10 = vulcan_j;
                                            if (b10) {
                                                break Label_0097;
                                            }
                                            break Label_0108;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a((Exception)ex);
                                        }
                                        try {
                                            wrappedPacketOutEntityEffect = this;
                                            final byte byteMask = (byte)(b ? 1 : 0);
                                            final boolean b9 = b;
                                            final boolean b10 = vulcan_j;
                                            if (!b10) {
                                                break Label_0108;
                                            }
                                            if (!b9) {
                                                break Label_0111;
                                            }
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a((Exception)ex2);
                                        }
                                    }
                                    final byte byteMask = 1;
                                }
                                break Label_0112;
                            }
                            final byte byteMask = 0;
                            try {
                                wrappedPacketOutEntityEffect.byteMask = byteMask;
                                if (vulcan_j) {
                                    break Label_0268;
                                }
                                b8 = b;
                                vulcan_E = b;
                                b7 = b;
                                b6 = b;
                                b5 = b;
                            }
                            catch (final RuntimeException ex3) {
                                throw a((Exception)ex3);
                            }
                        }
                    }
                    Label_0247: {
                        Label_0230: {
                            Label_0203: {
                                Label_0188: {
                                    Label_0171: {
                                        Label_0144: {
                                            try {
                                                if (!vulcan_j) {
                                                    break Label_0171;
                                                }
                                                if (b5) {
                                                    break Label_0144;
                                                }
                                                break Label_0144;
                                            }
                                            catch (final RuntimeException ex4) {
                                                throw a((Exception)ex4);
                                            }
                                            try {
                                                if (b5) {
                                                    this.byteMask |= 0x2;
                                                }
                                            }
                                            catch (final RuntimeException ex5) {
                                                throw a((Exception)ex5);
                                            }
                                        }
                                        b7 = (b6 = (vulcan_E = (b8 = WrappedPacketOutEntityEffect.version.Vulcan_E(ServerVersion.v_1_8_8))));
                                        try {
                                            if (!vulcan_j) {
                                                break Label_0188;
                                            }
                                            if (!b6) {
                                                break Label_0268;
                                            }
                                        }
                                        catch (final RuntimeException ex6) {
                                            throw a((Exception)ex6);
                                        }
                                    }
                                    b8 = b2;
                                    vulcan_E = b2;
                                    b7 = b2;
                                    try {
                                        if (!vulcan_j) {
                                            break Label_0230;
                                        }
                                        if (b7) {
                                            break Label_0203;
                                        }
                                        break Label_0203;
                                    }
                                    catch (final RuntimeException ex7) {
                                        throw a((Exception)ex7);
                                    }
                                }
                                try {
                                    if (b7) {
                                        this.byteMask |= 0x1;
                                    }
                                }
                                catch (final RuntimeException ex8) {
                                    throw a((Exception)ex8);
                                }
                            }
                            b8 = (vulcan_E = WrappedPacketOutEntityEffect.version.Vulcan_E(ServerVersion.v_1_12_2));
                            try {
                                if (!vulcan_j) {
                                    break Label_0247;
                                }
                                if (!vulcan_E) {
                                    break Label_0268;
                                }
                            }
                            catch (final RuntimeException ex9) {
                                throw a((Exception)ex9);
                            }
                        }
                        b8 = b3;
                        try {
                            if (b8) {
                                this.byteMask |= 0x4;
                            }
                        }
                        catch (final RuntimeException ex10) {
                            throw a((Exception)ex10);
                        }
                    }
                    try {
                        if (AbstractCheck.Vulcan_K() == 0) {
                            return;
                        }
                        final boolean b11 = vulcan_j;
                        if (b11) {
                            break Label_0286;
                        }
                        break Label_0286;
                    }
                    catch (final RuntimeException ex11) {
                        throw a((Exception)ex11);
                    }
                }
                try {
                    final boolean b11 = vulcan_j;
                    if (b11) {
                        b12 = false;
                        break Label_0295;
                    }
                }
                catch (final RuntimeException ex12) {
                    throw a((Exception)ex12);
                }
            }
            b12 = true;
        }
        Vulcan_W(b12);
    }
    
    public WrappedPacketOutEntityEffect(final Entity entity, final PotionEffectType potionEffectType, final int n, final int n2) {
        this(entity, potionEffectType.getId(), n, n2);
    }
    
    public WrappedPacketOutEntityEffect(final int n, final PotionEffectType potionEffectType, final int n2, final int n3, final boolean b, final boolean b2, final boolean b3) {
        this(n, potionEffectType.getId(), n2, n3, b, b2, b3);
    }
    
    public WrappedPacketOutEntityEffect(final Entity entity, final Effect effect, final int n, final int n2) {
        this(entity, effect.getId(), n, n2);
    }
    
    public WrappedPacketOutEntityEffect(final int n, final Effect effect, final int n2, final int n3, final boolean b, final boolean b2, final boolean b3) {
        this(n, effect.getId(), n2, n3, b, b2, b3);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        WrappedPacketOutEntityEffect.v_1_7_10 = WrappedPacketOutEntityEffect.version.Vulcan_S(ServerVersion.v_1_8);
        WrappedPacketOutEntityEffect.v_1_17 = WrappedPacketOutEntityEffect.version.Vulcan_i(ServerVersion.v_1_17);
        final boolean vulcan_N = Vulcan_N();
        WrappedPacketOutEntityEffect.v_1_18_2 = WrappedPacketOutEntityEffect.version.Vulcan_i(ServerVersion.v_1_18_2);
        WrappedPacketOutEntityEffect.v_1_19 = WrappedPacketOutEntityEffect.version.Vulcan_i(ServerVersion.v_1_19);
        final boolean b = vulcan_N;
        WrappedPacketOutEntityEffect.v_1_20_5 = WrappedPacketOutEntityEffect.version.Vulcan_i(ServerVersion.v_1_20_5);
        try {
            if (!WrappedPacketOutEntityEffect.v_1_17) {
                WrappedPacketOutEntityEffect.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_EFFECT.getConstructor((Class[])new Class[0]);
            }
            boolean hasHolder = false;
            Label_0204: {
                Label_0152: {
                    Class holderClass;
                    try {
                        WrappedPacketOutEntityEffect.holderClass = NMSUtils.Vulcan_R(new Object[] { "core.Holder" });
                        holderClass = WrappedPacketOutEntityEffect.holderClass;
                        if (longValue <= 0L || b) {
                            break Label_0152;
                        }
                        if (holderClass == null) {
                            return;
                        }
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    final Class entity_EFFECT = PacketTypeClasses$Play$Server.ENTITY_EFFECT;
                    try {
                        if (Reflection.Vulcan_Y(new Object[] { holderClass, WrappedPacketOutEntityEffect.holderClass, 0, l }) != null) {
                            hasHolder = true;
                            break Label_0204;
                        }
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                hasHolder = false;
            }
            WrappedPacketOutEntityEffect.hasHolder = hasHolder;
        }
        catch (final NoSuchMethodException ex3) {
            ex3.printStackTrace();
        }
    }
    
    public int Vulcan_f(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          112379876630311
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          56734135993310
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_N:()Z
        //    37: istore          8
        //    39: aload_0        
        //    40: iload           8
        //    42: ifne            280
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          279
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_19:Z
        //    61: iload           8
        //    63: lload_2        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: ifle            250
        //    69: ifne            248
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: ifeq            245
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aconst_null    
        //    90: astore          9
        //    92: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.hasHolder:Z
        //    95: ifeq            209
        //    98: aload_0        
        //    99: iconst_0       
        //   100: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.holderClass:Ljava/lang/Class;
        //   103: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   106: astore          10
        //   108: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   111: iload           8
        //   113: ifne            194
        //   116: ifnonnull       182
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.holderClass:Ljava/lang/Class;
        //   129: iconst_0       
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Class;
        //   134: lload           4
        //   136: dup2_x1        
        //   137: pop2           
        //   138: iconst_4       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_3       
        //   145: swap           
        //   146: aastore        
        //   147: dup_x2         
        //   148: dup_x2         
        //   149: pop            
        //   150: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   153: iconst_2       
        //   154: swap           
        //   155: aastore        
        //   156: dup_x1         
        //   157: swap           
        //   158: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   161: iconst_1       
        //   162: swap           
        //   163: aastore        
        //   164: dup_x1         
        //   165: swap           
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   172: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   175: goto            182
        //   178: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.accessHolderValueMethod:Ljava/lang/reflect/Method;
        //   185: aload           10
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   194: astore          9
        //   196: goto            206
        //   199: astore          11
        //   201: aload           11
        //   203: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   206: goto            219
        //   209: aload_0        
        //   210: iconst_0       
        //   211: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //   214: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   217: astore          9
        //   219: lload           6
        //   221: aload           9
        //   223: iconst_2       
        //   224: anewarray       Ljava/lang/Object;
        //   227: dup_x1         
        //   228: swap           
        //   229: iconst_1       
        //   230: swap           
        //   231: aastore        
        //   232: dup_x2         
        //   233: dup_x2         
        //   234: pop            
        //   235: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   238: iconst_0       
        //   239: swap           
        //   240: aastore        
        //   241: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_n:([Ljava/lang/Object;)I
        //   244: ireturn        
        //   245: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   248: iload           8
        //   250: ifne            278
        //   253: ifeq            273
        //   256: goto            263
        //   259: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   262: athrow         
        //   263: aload_0        
        //   264: iconst_4       
        //   265: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //   268: ireturn        
        //   269: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   272: athrow         
        //   273: aload_0        
        //   274: iconst_0       
        //   275: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readByte:(I)B
        //   278: ireturn        
        //   279: aload_0        
        //   280: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.effectID:I
        //   283: ireturn        
        //    StackMapTable: 00 19 FF 00 36 00 06 07 00 02 07 00 E7 04 04 04 01 00 01 07 00 DB 03 50 07 00 DB 43 01 45 07 00 DB 03 FF 00 20 00 08 07 00 02 07 00 E7 04 04 04 01 05 07 00 BA 00 01 07 00 DB 03 73 07 00 DB 03 4B 07 00 BA FF 00 04 00 08 07 00 02 07 00 E7 04 04 04 01 07 00 BA 07 00 BA 00 01 07 00 F9 06 FF 00 02 00 07 07 00 02 07 00 E7 04 04 04 01 05 00 00 FF 00 09 00 07 07 00 02 07 00 E7 04 04 04 01 07 00 BA 00 00 FA 00 19 42 01 FF 00 01 00 06 07 00 02 07 00 E7 04 04 04 01 00 02 01 01 48 07 00 DB 03 45 07 00 DB 03 44 01 00 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  116    175    178    182    Ljava/lang/IllegalAccessException;
        //  108    119    122    126    Ljava/lang/IllegalAccessException;
        //  58     82     85     89     Ljava/lang/IllegalAccessException;
        //  45     72     75     79     Ljava/lang/IllegalAccessException;
        //  39     51     54     58     Ljava/lang/IllegalAccessException;
        //  182    196    199    206    Ljava/lang/IllegalAccessException;
        //  182    196    199    206    Ljava/lang/reflect/InvocationTargetException;
        //  248    256    259    263    Ljava/lang/IllegalAccessException;
        //  253    269    269    273    Ljava/lang/IllegalAccessException;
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
    
    public void Vulcan_r(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: lload_3        
        //    29: dup2           
        //    30: ldc2_w          11962898142493
        //    33: lxor           
        //    34: lstore          5
        //    36: dup2           
        //    37: ldc2_w          97423173444697
        //    40: lxor           
        //    41: lstore          7
        //    43: pop2           
        //    44: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_N:()Z
        //    47: istore          9
        //    49: aload_0        
        //    50: iload           9
        //    52: ifne            246
        //    55: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    58: ifnull          238
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_19:Z
        //    71: lload_3        
        //    72: lconst_0       
        //    73: lcmp           
        //    74: ifle            192
        //    77: iload           9
        //    79: ifne            192
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: ifeq            182
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: iload_2        
        //   100: lload           5
        //   102: iconst_2       
        //   103: anewarray       Ljava/lang/Object;
        //   106: dup_x2         
        //   107: dup_x2         
        //   108: pop            
        //   109: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   112: iconst_1       
        //   113: swap           
        //   114: aastore        
        //   115: dup_x1         
        //   116: swap           
        //   117: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   120: iconst_0       
        //   121: swap           
        //   122: aastore        
        //   123: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/Object;
        //   126: astore          10
        //   128: aload_0        
        //   129: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //   132: lload           7
        //   134: iconst_0       
        //   135: aload           10
        //   137: iconst_4       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x1         
        //   142: swap           
        //   143: iconst_3       
        //   144: swap           
        //   145: aastore        
        //   146: dup_x1         
        //   147: swap           
        //   148: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   151: iconst_2       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_u:([Ljava/lang/Object;)V
        //   171: iload           9
        //   173: lload_3        
        //   174: lconst_0       
        //   175: lcmp           
        //   176: ifle            185
        //   179: ifeq            250
        //   182: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: lload_3        
        //   193: lconst_0       
        //   194: lcmp           
        //   195: ifle            228
        //   198: ifeq            219
        //   201: aload_0        
        //   202: iconst_4       
        //   203: iload_2        
        //   204: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   207: iload           9
        //   209: ifeq            250
        //   212: goto            219
        //   215: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   218: athrow         
        //   219: aload_0        
        //   220: iconst_0       
        //   221: iload_2        
        //   222: i2b            
        //   223: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeByte:(IB)V
        //   226: iload           9
        //   228: ifeq            250
        //   231: goto            238
        //   234: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   237: athrow         
        //   238: aload_0        
        //   239: goto            246
        //   242: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   245: athrow         
        //   246: iload_2        
        //   247: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.effectID:I
        //   250: return         
        //    StackMapTable: 00 12 FF 00 40 00 07 07 00 02 07 00 E7 01 04 04 04 01 00 01 07 00 49 03 50 07 00 49 43 01 45 07 00 49 03 FB 00 52 42 01 42 07 00 49 43 01 56 07 00 49 03 48 01 45 07 00 49 03 43 07 00 49 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  49     61     64     68     Ljava/lang/RuntimeException;
        //  55     82     85     89     Ljava/lang/RuntimeException;
        //  68     92     95     99     Ljava/lang/RuntimeException;
        //  128    185    188    192    Ljava/lang/RuntimeException;
        //  192    212    215    219    Ljava/lang/RuntimeException;
        //  201    231    234    238    Ljava/lang/RuntimeException;
        //  219    239    242    246    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0068:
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
    
    public int Vulcan_A(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifeq            109
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          108
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_20_5:Z
        //    45: iload           4
        //    47: ifeq            79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            80
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_5       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: ireturn        
        //    80: aload_0        
        //    81: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //    84: iload           4
        //    86: ifeq            100
        //    89: ifeq            103
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: iconst_0       
        //   100: goto            104
        //   103: iconst_1       
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readByte:(I)B
        //   107: ireturn        
        //   108: aload_0        
        //   109: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.amplifier:I
        //   112: ireturn        
        //    StackMapTable: 00 10 FF 00 26 00 04 07 00 02 07 00 E7 04 01 00 01 07 00 49 03 4A 07 00 49 43 01 45 07 00 49 03 47 07 00 49 43 01 00 4E 07 00 49 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 01 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  57     72     75     79     Ljava/lang/RuntimeException;
        //  80     92     95     99     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_C(final Object[] p0) {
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
        //    10: istore          5
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Integer;
        //    18: invokevirtual   java/lang/Integer.intValue:()I
        //    21: istore_2       
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore          4
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Integer;
        //    39: invokevirtual   java/lang/Integer.intValue:()I
        //    42: istore_3       
        //    43: pop            
        //    44: iload           5
        //    46: i2l            
        //    47: bipush          32
        //    49: lshl           
        //    50: iload_2        
        //    51: i2l            
        //    52: bipush          48
        //    54: lshl           
        //    55: bipush          32
        //    57: lushr          
        //    58: lor            
        //    59: iload_3        
        //    60: i2l            
        //    61: bipush          48
        //    63: lshl           
        //    64: bipush          48
        //    66: lushr          
        //    67: lor            
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    71: lxor           
        //    72: lstore          6
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    77: istore          8
        //    79: aload_0        
        //    80: iload           8
        //    82: ifeq            172
        //    85: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    88: ifnull          164
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: iload_3        
        //    99: iflt            129
        //   102: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_20_5:Z
        //   105: ifeq            129
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: aload_0        
        //   116: iconst_5       
        //   117: iload           4
        //   119: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   122: goto            129
        //   125: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   128: athrow         
        //   129: aload_0        
        //   130: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   133: iload           8
        //   135: ifeq            149
        //   138: ifeq            152
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: iconst_0       
        //   149: goto            153
        //   152: iconst_1       
        //   153: iload           4
        //   155: i2b            
        //   156: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeByte:(IB)V
        //   159: iload           8
        //   161: ifne            177
        //   164: aload_0        
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: iload           4
        //   174: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.amplifier:I
        //   177: return         
        //    StackMapTable: 00 0F FF 00 5E 00 08 07 00 02 07 00 E7 01 01 01 01 04 01 00 01 07 00 49 03 4C 07 00 49 03 49 07 00 49 03 4E 07 00 49 43 07 00 02 FF 00 00 00 08 07 00 02 07 00 E7 01 01 01 01 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 08 07 00 02 07 00 E7 01 01 01 01 04 01 00 02 07 00 02 01 0A 43 07 00 49 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  79     91     94     98     Ljava/lang/RuntimeException;
        //  85     108    111    115    Ljava/lang/RuntimeException;
        //  98     122    125    129    Ljava/lang/RuntimeException;
        //  129    141    144    148    Ljava/lang/RuntimeException;
        //  153    165    168    172    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0098:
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
    
    public int Vulcan_j(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_N:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            212
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          211
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_7_10:Z
        //    45: iload           4
        //    47: lload_2        
        //    48: lconst_0       
        //    49: lcmp           
        //    50: iflt            88
        //    53: ifne            86
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: ifeq            83
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: iconst_1       
        //    75: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readShort:(I)S
        //    78: ireturn        
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_20_5:Z
        //    86: iload           4
        //    88: lload_2        
        //    89: lconst_0       
        //    90: lcmp           
        //    91: iflt            123
        //    94: ifne            121
        //    97: ifeq            118
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload_0        
        //   108: bipush          6
        //   110: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //   113: ireturn        
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_19:Z
        //   121: iload           4
        //   123: lload_2        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            157
        //   129: ifne            155
        //   132: ifeq            152
        //   135: goto            142
        //   138: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   141: athrow         
        //   142: aload_0        
        //   143: iconst_4       
        //   144: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //   147: ireturn        
        //   148: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   155: iload           4
        //   157: ifne            182
        //   160: ifeq            183
        //   163: goto            170
        //   166: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: aload_0        
        //   171: iconst_5       
        //   172: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //   175: goto            182
        //   178: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   181: athrow         
        //   182: ireturn        
        //   183: aload_0        
        //   184: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_17:Z
        //   187: iload           4
        //   189: ifne            203
        //   192: ifeq            206
        //   195: goto            202
        //   198: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   201: athrow         
        //   202: iconst_4       
        //   203: goto            207
        //   206: iconst_1       
        //   207: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readInt:(I)I
        //   210: ireturn        
        //   211: aload_0        
        //   212: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.duration:I
        //   215: ireturn        
        //    StackMapTable: 00 22 FF 00 26 00 04 07 00 02 07 00 E7 04 01 00 01 07 00 49 03 50 07 00 49 43 01 45 07 00 49 03 45 07 00 49 03 42 01 FF 00 01 00 04 07 00 02 07 00 E7 04 01 00 02 01 01 4E 07 00 49 03 46 07 00 49 03 42 01 FF 00 01 00 04 07 00 02 07 00 E7 04 01 00 02 01 01 4E 07 00 49 03 45 07 00 49 03 42 01 FF 00 01 00 04 07 00 02 07 00 E7 04 01 00 02 01 01 48 07 00 49 03 47 07 00 49 43 01 00 4E 07 00 49 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 01 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     56     59     63     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  63     79     79     83     Ljava/lang/RuntimeException;
        //  86     100    103    107    Ljava/lang/RuntimeException;
        //  97     114    114    118    Ljava/lang/RuntimeException;
        //  121    135    138    142    Ljava/lang/RuntimeException;
        //  132    148    148    152    Ljava/lang/RuntimeException;
        //  155    163    166    170    Ljava/lang/RuntimeException;
        //  160    175    178    182    Ljava/lang/RuntimeException;
        //  183    195    198    202    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_N(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            367
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          359
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iload_2        
        //    54: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.duration:I
        //    57: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_7_10:Z
        //    60: iload           5
        //    62: lload_3        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: ifle            195
        //    68: ifeq            193
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: lload_3        
        //    79: lconst_0       
        //    80: lcmp           
        //    81: ifle            186
        //    84: ifeq            183
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: iload_2        
        //    95: sipush          32767
        //    98: iload           5
        //   100: ifeq            158
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: if_icmple       135
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: sipush          32767
        //   123: istore_2       
        //   124: iload           5
        //   126: lload_3        
        //   127: lconst_0       
        //   128: lcmp           
        //   129: ifle            174
        //   132: ifne            165
        //   135: iload_2        
        //   136: iload           5
        //   138: ifeq            164
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: sipush          -32768
        //   151: goto            158
        //   154: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   157: athrow         
        //   158: if_icmpge       165
        //   161: sipush          -32768
        //   164: istore_2       
        //   165: aload_0        
        //   166: iconst_0       
        //   167: iload_2        
        //   168: i2s            
        //   169: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeShort:(IS)V
        //   172: iload           5
        //   174: lload_3        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            186
        //   180: ifne            371
        //   183: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_20_5:Z
        //   186: goto            193
        //   189: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   192: athrow         
        //   193: iload           5
        //   195: lload_3        
        //   196: lconst_0       
        //   197: lcmp           
        //   198: ifle            251
        //   201: ifeq            243
        //   204: ifeq            233
        //   207: goto            214
        //   210: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   213: athrow         
        //   214: aload_0        
        //   215: bipush          6
        //   217: iload_2        
        //   218: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   221: iload           5
        //   223: ifne            371
        //   226: goto            233
        //   229: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   232: athrow         
        //   233: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_19:Z
        //   236: goto            243
        //   239: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   242: athrow         
        //   243: lload_3        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            292
        //   249: iload           5
        //   251: ifeq            292
        //   254: ifeq            282
        //   257: goto            264
        //   260: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   263: athrow         
        //   264: aload_0        
        //   265: iconst_4       
        //   266: iload_2        
        //   267: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   270: iload           5
        //   272: ifne            371
        //   275: goto            282
        //   278: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   281: athrow         
        //   282: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: lload_3        
        //   293: lconst_0       
        //   294: lcmp           
        //   295: iflt            309
        //   298: ifeq            319
        //   301: aload_0        
        //   302: iconst_5       
        //   303: iload_2        
        //   304: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   307: iload           5
        //   309: ifne            371
        //   312: goto            319
        //   315: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   318: athrow         
        //   319: aload_0        
        //   320: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_17:Z
        //   323: iload           5
        //   325: ifeq            346
        //   328: goto            335
        //   331: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   334: athrow         
        //   335: ifeq            349
        //   338: goto            345
        //   341: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   344: athrow         
        //   345: iconst_4       
        //   346: goto            350
        //   349: iconst_1       
        //   350: iload_2        
        //   351: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.writeInt:(II)V
        //   354: iload           5
        //   356: ifne            371
        //   359: aload_0        
        //   360: goto            367
        //   363: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   366: athrow         
        //   367: iload_2        
        //   368: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.duration:I
        //   371: return         
        //    StackMapTable: 00 32 FF 00 30 00 05 07 00 02 07 00 E7 01 04 01 00 01 07 00 49 03 55 07 00 49 43 01 4B 07 00 49 03 4B 07 00 49 FF 00 03 00 05 07 00 02 07 00 E7 01 04 01 00 02 01 01 45 07 00 49 03 0E 48 07 00 49 43 01 45 07 00 49 FF 00 03 00 05 07 00 02 07 00 E7 01 04 01 00 02 01 01 45 01 00 48 01 08 42 01 42 07 00 49 43 01 FF 00 01 00 05 07 00 02 07 00 E7 01 04 01 00 02 01 01 4E 07 00 49 03 4E 07 00 49 03 45 07 00 49 43 01 FF 00 07 00 05 07 00 02 07 00 E7 01 04 01 00 02 01 01 48 07 00 49 03 4D 07 00 49 03 45 07 00 49 43 01 50 01 45 07 00 49 03 4B 07 00 49 FF 00 03 00 05 07 00 02 07 00 E7 01 04 01 00 02 07 00 02 01 45 07 00 49 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 E7 01 04 01 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 E7 01 04 01 00 02 07 00 02 01 08 43 07 00 49 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     71     74     78     Ljava/lang/RuntimeException;
        //  52     87     90     94     Ljava/lang/RuntimeException;
        //  78     103    106    110    Ljava/lang/RuntimeException;
        //  94     113    116    120    Ljava/lang/RuntimeException;
        //  124    141    144    148    Ljava/lang/RuntimeException;
        //  135    151    154    158    Ljava/lang/RuntimeException;
        //  165    186    189    193    Ljava/lang/RuntimeException;
        //  193    207    210    214    Ljava/lang/RuntimeException;
        //  204    226    229    233    Ljava/lang/RuntimeException;
        //  214    236    239    243    Ljava/lang/RuntimeException;
        //  243    257    260    264    Ljava/lang/RuntimeException;
        //  254    275    278    282    Ljava/lang/RuntimeException;
        //  264    285    288    292    Ljava/lang/RuntimeException;
        //  292    312    315    319    Ljava/lang/RuntimeException;
        //  301    328    331    335    Ljava/lang/RuntimeException;
        //  319    338    341    345    Ljava/lang/RuntimeException;
        //  350    360    363    367    Ljava/lang/RuntimeException;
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
    
    private Optional Vulcan_Y(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    21: istore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_7_10:Z
        //    26: ifeq            37
        //    29: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    32: areturn        
        //    33: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    36: athrow         
        //    37: aload_0        
        //    38: iload           4
        //    40: ifeq            166
        //    43: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    46: ifnull          165
        //    49: goto            56
        //    52: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    55: athrow         
        //    56: aload_0        
        //    57: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.byteMaskInitialized:Z
        //    60: iload           4
        //    62: ifeq            169
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: ifne            165
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_20_5:Z
        //    85: iload           4
        //    87: ifeq            119
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: ifeq            126
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload_0        
        //   108: iconst_0       
        //   109: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readByte:(I)B
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   122: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   125: areturn        
        //   126: aload_0        
        //   127: aload_0        
        //   128: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.v_1_18_2:Z
        //   131: iload           4
        //   133: ifeq            147
        //   136: ifeq            150
        //   139: goto            146
        //   142: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   145: athrow         
        //   146: iconst_1       
        //   147: goto            151
        //   150: iconst_2       
        //   151: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.readByte:(I)B
        //   154: dup_x1         
        //   155: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.byteMask:B
        //   158: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   161: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   164: areturn        
        //   165: aload_0        
        //   166: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.byteMask:B
        //   169: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   172: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   175: areturn        
        //    StackMapTable: 00 17 FF 00 21 00 04 07 00 02 07 00 E7 04 01 00 01 07 00 49 03 4E 07 00 49 03 4B 07 00 49 43 01 45 07 00 49 03 4A 07 00 49 43 01 45 07 00 49 03 47 07 00 49 43 01 06 4F 07 00 49 FF 00 03 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 03 07 00 02 07 00 02 01 FF 00 02 00 04 07 00 02 07 00 E7 04 01 00 02 07 00 02 07 00 02 FF 00 00 00 04 07 00 02 07 00 E7 04 01 00 03 07 00 02 07 00 02 01 0D 40 07 00 02 42 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     33     33     37     Ljava/lang/RuntimeException;
        //  37     49     52     56     Ljava/lang/RuntimeException;
        //  43     65     68     72     Ljava/lang/RuntimeException;
        //  56     75     78     82     Ljava/lang/RuntimeException;
        //  72     90     93     97     Ljava/lang/RuntimeException;
        //  82     100    103    107    Ljava/lang/RuntimeException;
        //  97     112    115    119    Ljava/lang/RuntimeException;
        //  126    139    142    146    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0056:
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
    
    private void Vulcan_V(final byte byteMask) {
        final long n = WrappedPacketOutEntityEffect.c ^ 0x2C7FE951690AL;
        final boolean vulcan_N = Vulcan_N();
        int v_1_18_2 = 0;
        Label_0099: {
            Label_0076: {
                Label_0063: {
                    Label_0043: {
                        Label_0031: {
                            try {
                                if (vulcan_N) {
                                    break Label_0043;
                                }
                                final boolean b = WrappedPacketOutEntityEffect.v_1_7_10;
                                if (!b) {
                                    break Label_0031;
                                }
                                return;
                            }
                            catch (final RuntimeException ex) {
                                throw a((Exception)ex);
                            }
                            try {
                                final boolean b = WrappedPacketOutEntityEffect.v_1_7_10;
                                if (b) {
                                    return;
                                }
                                this.byteMask = byteMask;
                            }
                            catch (final RuntimeException ex2) {
                                throw a((Exception)ex2);
                            }
                        }
                        try {
                            if (this.packet == null) {
                                return;
                            }
                            final boolean b2 = WrappedPacketOutEntityEffect.v_1_20_5;
                            if (b2) {
                                break Label_0063;
                            }
                            break Label_0076;
                        }
                        catch (final RuntimeException ex3) {
                            throw a((Exception)ex3);
                        }
                    }
                    try {
                        final boolean b2 = WrappedPacketOutEntityEffect.v_1_20_5;
                        if (b2) {
                            this.writeByte(0, byteMask);
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a((Exception)ex4);
                    }
                }
                try {
                    v_1_18_2 = (WrappedPacketOutEntityEffect.v_1_18_2 ? 1 : 0);
                    if (vulcan_N) {
                        break Label_0076;
                    }
                    if (v_1_18_2 == 0) {
                        break Label_0099;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a((Exception)ex5);
                }
            }
            break Label_0099;
        }
        this.writeByte(v_1_18_2, byteMask);
    }
    
    public Optional Vulcan_r(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          1481615341839
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_N:()Z
        //    30: aload_0        
        //    31: lload           4
        //    33: iconst_1       
        //    34: anewarray       Ljava/lang/Object;
        //    37: dup_x2         
        //    38: dup_x2         
        //    39: pop            
        //    40: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    43: iconst_0       
        //    44: swap           
        //    45: aastore        
        //    46: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_Y:([Ljava/lang/Object;)Ljava/util/Optional;
        //    49: astore          7
        //    51: istore          6
        //    53: aload           7
        //    55: invokevirtual   java/util/Optional.isPresent:()Z
        //    58: iload           6
        //    60: ifne            92
        //    63: ifne            81
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    76: areturn        
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: aload           7
        //    83: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //    86: checkcast       Ljava/lang/Byte;
        //    89: invokevirtual   java/lang/Byte.byteValue:()B
        //    92: istore          8
        //    94: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    97: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   100: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   103: iload           6
        //   105: lload_2        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            174
        //   111: ifne            172
        //   114: ifeq            168
        //   117: goto            124
        //   120: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: iload           8
        //   126: iload           6
        //   128: ifne            157
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   137: athrow         
        //   138: iconst_1       
        //   139: if_icmpne       160
        //   142: goto            149
        //   145: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   148: athrow         
        //   149: iconst_1       
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: goto            161
        //   160: iconst_0       
        //   161: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   164: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   167: areturn        
        //   168: iload           8
        //   170: iconst_2       
        //   171: iand           
        //   172: iload           6
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: ifle            184
        //   180: ifne            202
        //   183: iconst_2       
        //   184: if_icmpne       205
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: iconst_1       
        //   195: goto            202
        //   198: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   201: athrow         
        //   202: goto            206
        //   205: iconst_0       
        //   206: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   209: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   212: areturn        
        //    StackMapTable: 00 19 FF 00 45 00 06 07 00 02 07 00 E7 04 04 01 07 01 2B 00 01 07 00 49 03 43 07 00 49 03 4A 01 FF 00 1B 00 07 07 00 02 07 00 E7 04 04 01 07 01 2B 01 00 01 07 00 49 03 49 07 00 49 43 01 46 07 00 49 03 43 07 00 49 43 01 02 40 01 06 43 01 FF 00 01 00 07 07 00 02 07 00 E7 04 04 01 07 01 2B 01 00 02 01 01 FF 00 09 00 07 07 00 02 07 00 E7 04 04 01 07 01 2B 01 00 02 01 01 45 07 00 49 03 43 07 00 49 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  53     66     69     73     Ljava/lang/RuntimeException;
        //  63     77     77     81     Ljava/lang/RuntimeException;
        //  94     117    120    124    Ljava/lang/RuntimeException;
        //  114    131    134    138    Ljava/lang/RuntimeException;
        //  124    142    145    149    Ljava/lang/RuntimeException;
        //  138    150    153    157    Ljava/lang/RuntimeException;
        //  172    187    190    194    Ljava/lang/RuntimeException;
        //  183    195    198    202    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0124:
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
    
    public void Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final int booleanValue = ((boolean)array[1]) ? 1 : 0;
        final long n2;
        final long n = n2 = (WrappedPacketOutEntityEffect.c ^ longValue);
        final long l = n2 ^ 0x19014B04594EL;
        final long i = n2 ^ 0x54BE4A7BFABDL;
        final int vulcan_N = Vulcan_N() ? 1 : 0;
        if (WrappedPacketOutEntityEffect.version.Vulcan_E(ServerVersion.v_1_7_10)) {
            final Optional vulcan_Y = this.Vulcan_Y(new Object[] { l });
            int n4 = 0;
            Label_0103: {
                int n3;
                try {
                    n3 = (n4 = (vulcan_Y.isPresent() ? 1 : 0));
                    if (vulcan_N != 0) {
                        break Label_0103;
                    }
                    if (n3 != 0) {
                        break Label_0103;
                    }
                    return;
                }
                catch (final RuntimeException ex) {
                    throw a((Exception)ex);
                }
                try {
                    if (n3 == 0) {
                        return;
                    }
                    n4 = vulcan_Y.get();
                }
                catch (final RuntimeException ex2) {
                    throw a((Exception)ex2);
                }
            }
            int n5 = n4;
            final int booleanValue2 = ((boolean)this.Vulcan_r(new Object[] { i }).get()) ? 1 : 0;
            Label_0232: {
                int n8 = 0;
                Label_0218: {
                    int n7 = 0;
                    Label_0203: {
                        int n9 = 0;
                        Label_0194: {
                            try {
                                final int n6 = n7 = (n8 = booleanValue);
                                n9 = vulcan_N;
                                if (n < 0L) {
                                    break Label_0203;
                                }
                                if (n9 != 0) {
                                    break Label_0203;
                                }
                                if (n6 == 0) {
                                    break Label_0194;
                                }
                            }
                            catch (final RuntimeException ex3) {
                                throw a((Exception)ex3);
                            }
                            n5 = (byte)(n5 | 0x2);
                            try {
                                final int n10 = n7 = (n8 = vulcan_N);
                                if (n > 0L) {
                                    if (n10 == 0) {
                                        break Label_0232;
                                    }
                                    n8 = (n7 = booleanValue2);
                                }
                            }
                            catch (final RuntimeException ex4) {
                                throw a((Exception)ex4);
                            }
                        }
                        try {
                            if (n9 != 0) {
                                break Label_0218;
                            }
                            if (n7 != 0) {
                                break Label_0218;
                            }
                            break Label_0232;
                        }
                        catch (final RuntimeException ex5) {
                            throw a((Exception)ex5);
                        }
                    }
                    try {
                        if (n7 == 0) {
                            break Label_0232;
                        }
                        n8 = (byte)(n5 - 2);
                    }
                    catch (final RuntimeException ex6) {
                        throw a((Exception)ex6);
                    }
                }
                n5 = n8;
            }
            this.Vulcan_V((byte)n5);
        }
    }
    
    public Optional Vulcan_j(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          74024339392395
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    30: istore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    35: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    41: ifeq            52
        //    44: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    47: areturn        
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: lload           4
        //    55: iconst_1       
        //    56: anewarray       Ljava/lang/Object;
        //    59: dup_x2         
        //    60: dup_x2         
        //    61: pop            
        //    62: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    65: iconst_0       
        //    66: swap           
        //    67: aastore        
        //    68: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_Y:([Ljava/lang/Object;)Ljava/util/Optional;
        //    71: astore          7
        //    73: aload           7
        //    75: invokevirtual   java/util/Optional.isPresent:()Z
        //    78: iload           6
        //    80: ifeq            112
        //    83: ifne            101
        //    86: goto            93
        //    89: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    92: athrow         
        //    93: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    96: areturn        
        //    97: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload           7
        //   103: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   106: checkcast       Ljava/lang/Byte;
        //   109: invokevirtual   java/lang/Byte.byteValue:()B
        //   112: istore          8
        //   114: iload           8
        //   116: iconst_1       
        //   117: iand           
        //   118: iload           6
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: ifle            130
        //   126: ifeq            148
        //   129: iconst_1       
        //   130: if_icmpne       151
        //   133: goto            140
        //   136: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   139: athrow         
        //   140: iconst_1       
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: goto            152
        //   151: iconst_0       
        //   152: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   155: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   158: areturn        
        //    StackMapTable: 00 0E FF 00 30 00 05 07 00 02 07 00 E7 04 04 01 00 01 07 00 49 03 FF 00 24 00 06 07 00 02 07 00 E7 04 04 01 07 01 2B 00 01 07 00 49 03 43 07 00 49 03 4A 01 FF 00 11 00 07 07 00 02 07 00 E7 04 04 01 07 01 2B 01 00 02 01 01 45 07 00 49 03 43 07 00 49 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     48     48     52     Ljava/lang/RuntimeException;
        //  73     86     89     93     Ljava/lang/RuntimeException;
        //  83     97     97     101    Ljava/lang/RuntimeException;
        //  114    133    136    140    Ljava/lang/RuntimeException;
        //  129    141    144    148    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public void Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final int booleanValue = ((boolean)array[1]) ? 1 : 0;
        final long n2;
        final long n = n2 = (WrappedPacketOutEntityEffect.c ^ longValue);
        final long l = n2 ^ 0x5438654CE18L;
        final long i = n2 ^ 0xAF75278D36FL;
        final int vulcan_j = Vulcan_j() ? 1 : 0;
        if (WrappedPacketOutEntityEffect.version.Vulcan_E(ServerVersion.v_1_8_8)) {
            final Optional vulcan_Y = this.Vulcan_Y(new Object[] { i });
            int n4 = 0;
            Label_0103: {
                int n3;
                try {
                    n3 = (n4 = (vulcan_Y.isPresent() ? 1 : 0));
                    if (vulcan_j == 0) {
                        break Label_0103;
                    }
                    if (n3 != 0) {
                        break Label_0103;
                    }
                    return;
                }
                catch (final RuntimeException ex) {
                    throw a((Exception)ex);
                }
                try {
                    if (n3 == 0) {
                        return;
                    }
                    n4 = vulcan_Y.get();
                }
                catch (final RuntimeException ex2) {
                    throw a((Exception)ex2);
                }
            }
            int n5 = n4;
            final int booleanValue2 = ((boolean)this.Vulcan_j(new Object[] { l }).get()) ? 1 : 0;
            Label_0232: {
                int n8 = 0;
                Label_0218: {
                    int n7 = 0;
                    Label_0203: {
                        int n9 = 0;
                        Label_0194: {
                            try {
                                final int n6 = n7 = (n8 = booleanValue);
                                n9 = vulcan_j;
                                if (n <= 0L) {
                                    break Label_0203;
                                }
                                if (n9 == 0) {
                                    break Label_0203;
                                }
                                if (n6 == 0) {
                                    break Label_0194;
                                }
                            }
                            catch (final RuntimeException ex3) {
                                throw a((Exception)ex3);
                            }
                            n5 = (byte)(n5 | 0x1);
                            try {
                                final int n10 = n7 = (n8 = vulcan_j);
                                if (n >= 0L) {
                                    if (n10 != 0) {
                                        break Label_0232;
                                    }
                                    n8 = (n7 = booleanValue2);
                                }
                            }
                            catch (final RuntimeException ex4) {
                                throw a((Exception)ex4);
                            }
                        }
                        try {
                            if (n9 == 0) {
                                break Label_0218;
                            }
                            if (n7 != 0) {
                                break Label_0218;
                            }
                            break Label_0232;
                        }
                        catch (final RuntimeException ex5) {
                            throw a((Exception)ex5);
                        }
                    }
                    try {
                        if (n7 == 0) {
                            break Label_0232;
                        }
                        n8 = (byte)(n5 - 1);
                    }
                    catch (final RuntimeException ex6) {
                        throw a((Exception)ex6);
                    }
                }
                n5 = n8;
            }
            this.Vulcan_V((byte)n5);
        }
    }
    
    public Optional Vulcan_i(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          123401909779030
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_j:()Z
        //    30: istore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    35: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_13:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    38: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    41: ifeq            52
        //    44: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    47: areturn        
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: lload           4
        //    55: iconst_1       
        //    56: anewarray       Ljava/lang/Object;
        //    59: dup_x2         
        //    60: dup_x2         
        //    61: pop            
        //    62: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    65: iconst_0       
        //    66: swap           
        //    67: aastore        
        //    68: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.Vulcan_Y:([Ljava/lang/Object;)Ljava/util/Optional;
        //    71: astore          7
        //    73: aload           7
        //    75: invokevirtual   java/util/Optional.isPresent:()Z
        //    78: iload           6
        //    80: ifeq            112
        //    83: ifne            101
        //    86: goto            93
        //    89: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    92: athrow         
        //    93: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    96: areturn        
        //    97: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload           7
        //   103: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   106: checkcast       Ljava/lang/Byte;
        //   109: invokevirtual   java/lang/Byte.byteValue:()B
        //   112: istore          8
        //   114: iload           8
        //   116: iconst_4       
        //   117: iand           
        //   118: iload           6
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            130
        //   126: ifeq            148
        //   129: iconst_4       
        //   130: if_icmpne       151
        //   133: goto            140
        //   136: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   139: athrow         
        //   140: iconst_1       
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityeffect/WrappedPacketOutEntityEffect.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: goto            152
        //   151: iconst_0       
        //   152: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   155: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   158: areturn        
        //    StackMapTable: 00 0E FF 00 30 00 05 07 00 02 07 00 E7 04 04 01 00 01 07 00 49 03 FF 00 24 00 06 07 00 02 07 00 E7 04 04 01 07 01 2B 00 01 07 00 49 03 43 07 00 49 03 4A 01 FF 00 11 00 07 07 00 02 07 00 E7 04 04 01 07 01 2B 01 00 02 01 01 45 07 00 49 03 43 07 00 49 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     48     48     52     Ljava/lang/RuntimeException;
        //  73     86     89     93     Ljava/lang/RuntimeException;
        //  83     97     97     101    Ljava/lang/RuntimeException;
        //  114    133    136    140    Ljava/lang/RuntimeException;
        //  129    141    144    148    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public void Vulcan_K(final Object[] array) {
        final long longValue = (long)array[0];
        final int booleanValue = ((boolean)array[1]) ? 1 : 0;
        final long n2;
        final long n = n2 = (WrappedPacketOutEntityEffect.c ^ longValue);
        final long l = n2 ^ 0x3C8997BA287BL;
        final long i = n2 ^ 0x55DF1D48D1L;
        final int vulcan_N = Vulcan_N() ? 1 : 0;
        if (WrappedPacketOutEntityEffect.version.Vulcan_E(ServerVersion.v_1_12_2)) {
            final Optional vulcan_Y = this.Vulcan_Y(new Object[] { l });
            int n4 = 0;
            Label_0103: {
                int n3;
                try {
                    n3 = (n4 = (vulcan_Y.isPresent() ? 1 : 0));
                    if (vulcan_N != 0) {
                        break Label_0103;
                    }
                    if (n3 != 0) {
                        break Label_0103;
                    }
                    return;
                }
                catch (final RuntimeException ex) {
                    throw a((Exception)ex);
                }
                try {
                    if (n3 == 0) {
                        return;
                    }
                    n4 = vulcan_Y.get();
                }
                catch (final RuntimeException ex2) {
                    throw a((Exception)ex2);
                }
            }
            int n5 = n4;
            final int booleanValue2 = ((boolean)this.Vulcan_i(new Object[] { i }).get()) ? 1 : 0;
            Label_0232: {
                int n8 = 0;
                Label_0218: {
                    int n7 = 0;
                    Label_0203: {
                        int n9 = 0;
                        Label_0194: {
                            try {
                                final int n6 = n7 = (n8 = booleanValue);
                                n9 = vulcan_N;
                                if (n < 0L) {
                                    break Label_0203;
                                }
                                if (n9 != 0) {
                                    break Label_0203;
                                }
                                if (n6 == 0) {
                                    break Label_0194;
                                }
                            }
                            catch (final RuntimeException ex3) {
                                throw a((Exception)ex3);
                            }
                            n5 = (byte)(n5 | 0x4);
                            try {
                                final int n10 = n7 = (n8 = vulcan_N);
                                if (n > 0L) {
                                    if (n10 == 0) {
                                        break Label_0232;
                                    }
                                    n8 = (n7 = booleanValue2);
                                }
                            }
                            catch (final RuntimeException ex4) {
                                throw a((Exception)ex4);
                            }
                        }
                        try {
                            if (n9 != 0) {
                                break Label_0218;
                            }
                            if (n7 != 0) {
                                break Label_0218;
                            }
                            break Label_0232;
                        }
                        catch (final RuntimeException ex5) {
                            throw a((Exception)ex5);
                        }
                    }
                    try {
                        if (n7 == 0) {
                            break Label_0232;
                        }
                        n8 = (byte)(n5 - 4);
                    }
                    catch (final RuntimeException ex6) {
                        throw a((Exception)ex6);
                    }
                }
                n5 = n8;
            }
            this.Vulcan_V((byte)n5);
        }
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntityEffect.c ^ 0x520294F3A90BL;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x3D75B28AE924L;
        final long j = n ^ 0x42E6DDD11BD0L;
        final long k = n ^ 0x29B589C65400L;
        final long m = n ^ 0x34A846B3FA81L;
        final long l2 = n ^ 0x7C5F1429FD5L;
        final long n2 = n ^ 0x13029E19576BL;
        final int i2 = (int)(n2 >>> 32);
        final int n3 = (int)(n2 << 32 >>> 48);
        final int i3 = (int)(n2 << 48 >>> 48);
        final long l3 = n ^ 0x7047BD943A7L;
        final long l4 = n ^ 0x734AEE4F3014L;
        final boolean vulcan_j = Vulcan_j();
        Object o = null;
        Label_0210: {
            Label_0198: {
                int v_1_17 = 0;
                Label_0123: {
                    try {
                        v_1_17 = (WrappedPacketOutEntityEffect.v_1_17 ? 1 : 0);
                        if (!vulcan_j) {
                            break Label_0123;
                        }
                        if (v_1_17 == 0) {
                            break Label_0198;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                }
                o = WrappedPacketOutEntityEffect.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { new byte[v_1_17] }) }));
                if (vulcan_j) {
                    break Label_0210;
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            o = WrappedPacketOutEntityEffect.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutEntityEffect wrappedPacketOutEntityEffect = new WrappedPacketOutEntityEffect(new NMSPacket(o));
        wrappedPacketOutEntityEffect.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { j }), l });
        wrappedPacketOutEntityEffect.Vulcan_r(new Object[] { l4, this.Vulcan_f(new Object[] { i }) });
        wrappedPacketOutEntityEffect.Vulcan_C(new Object[] { i2, (int)(char)n3, this.Vulcan_A(new Object[] { l2 }), i3 });
        wrappedPacketOutEntityEffect.Vulcan_N(new Object[] { k, this.Vulcan_j(new Object[] { l3 }) });
        this.Vulcan_Y(new Object[] { m }).ifPresent(wrappedPacketOutEntityEffect::Vulcan_V);
        return o;
    }
    
    static {
        c = Vulcan_a.a(-641500096805513328L, 1257658050419687053L, MethodHandles.lookup().lookupClass()).a(108292908783290L);
        final boolean b = false;
        WrappedPacketOutEntityEffect.hasHolder = false;
        Vulcan_W(b);
    }
    
    public static void Vulcan_W(final boolean vulcan_m) {
        WrappedPacketOutEntityEffect.Vulcan_m = vulcan_m;
    }
    
    public static boolean Vulcan_N() {
        return WrappedPacketOutEntityEffect.Vulcan_m;
    }
    
    public static boolean Vulcan_j() {
        final boolean vulcan_N = Vulcan_N();
        try {
            if (!vulcan_N) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
        return false;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
