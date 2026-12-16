// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.function.Supplier;
import io.github.repooper.packetevents.utils.MojangEitherUtil;
import io.github.repooper.packetevents.utils.ConditionalValue;
import io.github.repooper.packetevents.utils.world.Difficulty;
import io.github.repooper.packetevents.utils.world.Dimension;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.exceptions.WrapperUnsupportedUsageException;
import io.github.repooper.packetevents.utils.player.GameMode;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.exceptions.WrapperFieldNotFoundException;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;
import java.util.Iterator;
import java.util.List;
import java.lang.reflect.Method;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import io.github.repooper.packetevents.PacketEvents;
import me.frep.vulcan.spigot.Vulcan_u;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import java.lang.reflect.Field;
import java.util.Map;
import io.github.repooper.packetevents.packetwrappers.api.WrapperPacketWriter;
import io.github.repooper.packetevents.packetwrappers.api.WrapperPacketReader;

public class WrappedPacket implements WrapperPacketReader, WrapperPacketWriter
{
    private static final Map LOADED_WRAPPERS;
    private static final Map FIELD_CACHE;
    private static final Field[] EMPTY_FIELD_ARRAY;
    private static byte isVersion_1_17;
    public static ServerVersion version;
    protected final NMSPacket packet;
    private final Class packetClass;
    private static int[] Vulcan_W;
    private static final long a;
    
    public WrappedPacket() {
        final long l = WrappedPacket.a ^ 0xC4B0D3E693AL ^ 0x2445A7FDA800L;
        this.packet = null;
        this.packetClass = null;
        this.Vulcan_F(new Object[] { l });
    }
    
    public WrappedPacket(final NMSPacket nmsPacket) {
        this(nmsPacket, nmsPacket.Vulcan_y(new Object[0]).getClass());
    }
    
    public WrappedPacket(final NMSPacket p0, final Class p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          138389539394932
        //     6: lxor           
        //     7: lstore_3       
        //     8: lload_3        
        //     9: dup2           
        //    10: ldc2_w          94368913806414
        //    13: lxor           
        //    14: lstore          5
        //    16: pop2           
        //    17: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    20: aload_0        
        //    21: invokespecial   java/lang/Object.<init>:()V
        //    24: astore          7
        //    26: aload_2        
        //    27: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //    30: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //    33: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //    36: aload           7
        //    38: ifnonnull       89
        //    41: ifeq            60
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //    54: astore_2       
        //    55: aload           7
        //    57: ifnull          96
        //    60: aload_2        
        //    61: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //    64: aload           7
        //    66: ifnonnull       95
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    75: athrow         
        //    76: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //    79: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    88: athrow         
        //    89: ifeq            96
        //    92: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //    95: astore_2       
        //    96: aload_0        
        //    97: aload_2        
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/WrappedPacket.packetClass:Ljava/lang/Class;
        //   101: aload_0        
        //   102: aload_1        
        //   103: putfield        io/github/repooper/packetevents/packetwrappers/WrappedPacket.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   106: aload_0        
        //   107: lload           5
        //   109: iconst_1       
        //   110: anewarray       Ljava/lang/Object;
        //   113: dup_x2         
        //   114: dup_x2         
        //   115: pop            
        //   116: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_F:([Ljava/lang/Object;)V
        //   125: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   128: ifne            144
        //   131: iconst_4       
        //   132: newarray        I
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_u:([I)V
        //   137: goto            144
        //   140: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   143: athrow         
        //   144: return         
        //    StackMapTable: 00 0B FF 00 2F 00 06 07 00 02 07 00 35 07 00 4C 04 04 07 00 59 00 01 07 00 42 03 08 4B 07 00 42 43 07 00 4C 48 07 00 42 43 01 45 07 00 4C 00 6B 07 00 42 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  26     44     47     51     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  55     69     72     76     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  60     82     85     89     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  96     137    140    144    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0060:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    private void Vulcan_F(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          93827924452308
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          64879213705243
        //    30: lxor           
        //    31: lstore          6
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    37: aload_0        
        //    38: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    41: astore          9
        //    43: astore          8
        //    45: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.LOADED_WRAPPERS:Ljava/util/Map;
        //    48: aload           9
        //    50: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //    55: aload           8
        //    57: ifnonnull       114
        //    60: ifne            247
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    69: athrow         
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: iflt            152
        //    76: aload_0        
        //    77: aload           8
        //    79: ifnonnull       134
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    88: athrow         
        //    89: lload           6
        //    91: iconst_1       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x2         
        //    96: dup_x2         
        //    97: pop            
        //    98: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   101: iconst_0       
        //   102: swap           
        //   103: aastore        
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_n:([Ljava/lang/Object;)Z
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   113: athrow         
        //   114: ifne            133
        //   117: new             Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //   120: dup            
        //   121: aload_0        
        //   122: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   125: invokespecial   io/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException.<init>:(Ljava/lang/Class;)V
        //   128: athrow         
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   132: athrow         
        //   133: aload_0        
        //   134: lload           4
        //   136: iconst_1       
        //   137: anewarray       Ljava/lang/Object;
        //   140: dup_x2         
        //   141: dup_x2         
        //   142: pop            
        //   143: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_a:([Ljava/lang/Object;)V
        //   152: goto            232
        //   155: astore          10
        //   157: aload           9
        //   159: iconst_1       
        //   160: anewarray       Ljava/lang/Object;
        //   163: dup_x1         
        //   164: swap           
        //   165: iconst_0       
        //   166: swap           
        //   167: aastore        
        //   168: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   171: astore          11
        //   173: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   176: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   179: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   184: getstatic       java/util/logging/Level.SEVERE:Ljava/util/logging/Level;
        //   187: new             Ljava/lang/StringBuilder;
        //   190: dup            
        //   191: invokespecial   java/lang/StringBuilder.<init>:()V
        //   194: ldc             "PacketEvents found an exception while loading the "
        //   196: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   199: aload           11
        //   201: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   204: ldc             " packet wrapper. Please report this bug! Tell us about your server version, spigot and code(of you using the wrapper)"
        //   206: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   209: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   212: aload           10
        //   214: invokevirtual   java/util/logging/Logger.log:(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
        //   217: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.LOADED_WRAPPERS:Ljava/util/Map;
        //   220: aload           9
        //   222: iconst_0       
        //   223: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   226: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   231: pop            
        //   232: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.LOADED_WRAPPERS:Ljava/util/Map;
        //   235: aload           9
        //   237: iconst_1       
        //   238: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   241: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   246: pop            
        //   247: return         
        //    StackMapTable: 00 0D FF 00 42 00 07 07 00 02 07 00 7E 04 04 04 07 00 59 07 00 4C 00 01 07 00 6D 03 4E 07 00 6D 43 07 00 02 54 07 00 6D 43 01 4E 07 00 6D 03 40 07 00 02 11 42 07 00 6D FB 00 4C 0E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  114    129    129    133    Ljava/lang/Exception;
        //  70     107    110    114    Ljava/lang/Exception;
        //  60     82     85     89     Ljava/lang/Exception;
        //  45     63     66     70     Ljava/lang/Exception;
        //  133    152    155    232    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0070:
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
    
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
    }
    
    protected boolean Vulcan_A(final Object[] array) {
        return WrappedPacket.LOADED_WRAPPERS.getOrDefault(this.getClass(), false);
    }
    
    protected void Vulcan_Y(final Object[] array) {
        final long longValue = (long)array[0];
        final Enum enum1 = (Enum)array[1];
        final long n = WrappedPacket.a ^ longValue ^ 0x44F2C8DCDCB2L;
        final Class<? extends Enum> class1 = enum1.getClass();
        final int[] vulcan_G = Vulcan_G();
        Field field = null;
        final int[] array2 = vulcan_G;
        try {
            final Class<? extends Enum> clazz = class1;
            field = clazz.getField(Vulcan_u.c(clazz, enum1.name()));
        }
        catch (final NoSuchFieldException ex) {
            ex.printStackTrace();
        }
        Field field3 = null;
        Class<WrappedPacket$SupportedVersions> clazz3 = null;
        Label_0097: {
            Field field2;
            Class<WrappedPacket$SupportedVersions> clazz2;
            try {
                field2 = (field3 = field);
                clazz2 = (clazz3 = WrappedPacket$SupportedVersions.class);
                if (array2 != null) {
                    throw new UnsupportedOperationException("PacketEvents failed to use the " + enum1.name() + " enum constant in the " + class1.getSimpleName() + " enum. This enum constant is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n This enum constant is only supported on these server versions: " + Arrays.toString(this.Vulcan_X(new Object[] { n, field3.getAnnotation(clazz3) }).toArray(new ServerVersion[0])));
                }
                final boolean b = field2.isAnnotationPresent(clazz2);
                if (b) {
                    break Label_0097;
                }
                throw new UnsupportedOperationException("PacketEvents failed to use the " + enum1.name() + " enum constant in the " + class1.getSimpleName() + " enum. This enum constant is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n Failed to find out what server versions this enum constant is supported on.");
            }
            catch (final NoSuchFieldException ex2) {
                throw a(ex2);
            }
            try {
                final boolean b = field2.isAnnotationPresent(clazz2);
                if (!b) {
                    throw new UnsupportedOperationException("PacketEvents failed to use the " + enum1.name() + " enum constant in the " + class1.getSimpleName() + " enum. This enum constant is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n Failed to find out what server versions this enum constant is supported on.");
                }
                field3 = field;
                clazz3 = WrappedPacket$SupportedVersions.class;
            }
            catch (final NoSuchFieldException ex3) {
                throw a(ex3);
            }
        }
        throw new UnsupportedOperationException("PacketEvents failed to use the " + enum1.name() + " enum constant in the " + class1.getSimpleName() + " enum. This enum constant is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n This enum constant is only supported on these server versions: " + Arrays.toString(this.Vulcan_X(new Object[] { n, field3.getAnnotation(clazz3) }).toArray(new ServerVersion[0])));
    }
    
    protected void Vulcan_S(final Object[] array) {
        final long n2;
        final long n = n2 = (WrappedPacket.a ^ (long)array[0]);
        final long l = n2 ^ 0xC0D5DD0DE7CL;
        final long n3 = n2 ^ 0x25660E799F16L;
        final int[] vulcan_G = Vulcan_G();
        final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        final int[] array2 = vulcan_G;
        int n4 = 2;
        int n5 = 0;
        StackTraceElement stackTraceElement2 = null;
    Label_0070_Outer:
        while (true) {
            while (true) {
                Label_0149: {
                    if (n5 >= stackTrace.length) {
                        break Label_0149;
                    }
                    final StackTraceElement[] array3;
                    final int n6;
                    final StackTraceElement stackTraceElement = array3[n6];
                    int[] array4 = null;
                    Label_0134: {
                        Label_0098: {
                            try {
                                array4 = array2;
                                if (n < 0L) {
                                    break Label_0134;
                                }
                                if (array4 != null) {
                                    break Label_0134;
                                }
                                final StackTraceElement stackTraceElement3;
                                stackTraceElement2 = (stackTraceElement3 = stackTraceElement);
                                final int[] array5 = array2;
                                if (array5 == null) {
                                    break Label_0098;
                                }
                                break;
                            }
                            catch (final UnsupportedOperationException ex) {
                                throw a(ex);
                            }
                            try {
                                final StackTraceElement stackTraceElement3;
                                stackTraceElement2 = (stackTraceElement3 = stackTraceElement);
                                final int[] array5 = array2;
                                if (array5 != null) {
                                    break;
                                }
                                if (!stackTraceElement3.getMethodName().equals("throwUnsupportedOperation")) {
                                    break Label_0134;
                                }
                            }
                            catch (final UnsupportedOperationException ex2) {
                                throw a(ex2);
                            }
                        }
                        n4 = n5 + 1;
                        try {
                            if (n > 0L) {
                                if (array2 == null) {
                                    break Label_0149;
                                }
                                ++n5;
                            }
                        }
                        catch (final UnsupportedOperationException ex3) {
                            throw a(ex3);
                        }
                    }
                    if (array4 == null) {
                        continue Label_0070_Outer;
                    }
                }
                final StackTraceElement[] array3 = stackTrace;
                final int n6 = n4;
                if (n > 0L) {
                    stackTraceElement2 = array3[n6];
                    break;
                }
                continue;
            }
        }
        final List vulcan_S = Reflection.Vulcan_S(new Object[] { this.getClass(), stackTraceElement2.getMethodName(), l, { null } });
        Method method = null;
        for (final Method method2 : vulcan_S) {
            Method method4 = null;
            Label_0288: {
                Label_0279: {
                    Method method3;
                    try {
                        method3 = (method4 = method2);
                        if (array2 != null) {
                            break Label_0288;
                        }
                        final Class<WrappedPacket$SupportedVersions> clazz = WrappedPacket$SupportedVersions.class;
                        final boolean b = method3.isAnnotationPresent(clazz);
                        if (b) {
                            break Label_0279;
                        }
                        continue;
                    }
                    catch (final UnsupportedOperationException ex4) {
                        throw a(ex4);
                    }
                    try {
                        final Class<WrappedPacket$SupportedVersions> clazz = WrappedPacket$SupportedVersions.class;
                        final boolean b = method3.isAnnotationPresent(clazz);
                        if (!b) {
                            continue;
                        }
                        method4 = method2;
                    }
                    catch (final UnsupportedOperationException ex5) {
                        throw a(ex5);
                    }
                }
                break Label_0288;
                continue;
            }
            method = method4;
            break;
        }
        Label_0313: {
            Method method5;
            try {
                final Method method6;
                method5 = (method6 = method);
                if (array2 != null) {
                    throw new UnsupportedOperationException("PacketEvents failed to access your requested field. This field is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n This field is only supported on these server versions: " + Arrays.toString(this.Vulcan_X(new Object[] { n3, method6.getAnnotation(WrappedPacket$SupportedVersions.class) }).toArray(new ServerVersion[0])));
                }
                if (method5 == null) {
                    break Label_0313;
                }
                break Label_0313;
            }
            catch (final UnsupportedOperationException ex6) {
                throw a(ex6);
            }
            try {
                if (method5 == null) {
                    throw new UnsupportedOperationException("PacketEvents failed to access your requested field. This field is not supported on your server version. Failed to lookup the server versions this field supports...");
                }
            }
            catch (final UnsupportedOperationException ex7) {
                throw a(ex7);
            }
        }
        Method method6 = method;
        throw new UnsupportedOperationException("PacketEvents failed to access your requested field. This field is not supported on your server version. (" + PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]) + ")\n This field is only supported on these server versions: " + Arrays.toString(this.Vulcan_X(new Object[] { n3, method6.getAnnotation(WrappedPacket$SupportedVersions.class) }).toArray(new ServerVersion[0])));
    }
    
    private List Vulcan_X(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/WrappedPacket$SupportedVersions;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: astore          6
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    38: iconst_0       
        //    39: istore          7
        //    41: astore          5
        //    43: iload           7
        //    45: aload           4
        //    47: invokeinterface io/github/repooper/packetevents/packetwrappers/WrappedPacket$SupportedVersions.Vulcan_A:()[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    52: arraylength    
        //    53: if_icmpge       267
        //    56: aload           4
        //    58: invokeinterface io/github/repooper/packetevents/packetwrappers/WrappedPacket$SupportedVersions.Vulcan_A:()[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    63: iload           7
        //    65: aaload         
        //    66: astore          8
        //    68: aload           4
        //    70: invokeinterface io/github/repooper/packetevents/packetwrappers/WrappedPacket$SupportedVersions.Vulcan_A:()[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    75: iload           7
        //    77: iconst_1       
        //    78: iadd           
        //    79: aaload         
        //    80: astore          9
        //    82: aload           5
        //    84: ifnonnull       284
        //    87: aload           8
        //    89: aload           9
        //    91: aload           5
        //    93: lload_2        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: iflt            167
        //    99: ifnonnull       165
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   108: athrow         
        //   109: lload_2        
        //   110: lconst_0       
        //   111: lcmp           
        //   112: iflt            158
        //   115: if_acmpne       153
        //   118: goto            125
        //   121: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   124: athrow         
        //   125: aload           6
        //   127: aload           8
        //   129: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   134: pop            
        //   135: aload           5
        //   137: lload_2        
        //   138: lconst_0       
        //   139: lcmp           
        //   140: iflt            264
        //   143: ifnull          259
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   152: athrow         
        //   153: aload           8
        //   155: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.ERROR:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   164: athrow         
        //   165: aload           5
        //   167: ifnonnull       220
        //   170: if_acmpne       196
        //   173: goto            180
        //   176: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   179: athrow         
        //   180: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:()Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   183: astore          8
        //   185: lload_2        
        //   186: lconst_0       
        //   187: lcmp           
        //   188: iflt            196
        //   191: aload           5
        //   193: ifnull          228
        //   196: aload           9
        //   198: aload           5
        //   200: ifnonnull       226
        //   203: goto            210
        //   206: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   209: athrow         
        //   210: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.ERROR:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   213: goto            220
        //   216: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   219: athrow         
        //   220: if_acmpne       228
        //   223: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_M:()Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   226: astore          9
        //   228: aload           6
        //   230: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.values:()[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   233: invokestatic    java/util/Arrays.asList:([Ljava/lang/Object;)Ljava/util/List;
        //   236: aload           8
        //   238: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.ordinal:()I
        //   241: aload           9
        //   243: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.ordinal:()I
        //   246: iconst_1       
        //   247: iadd           
        //   248: invokeinterface java/util/List.subList:(II)Ljava/util/List;
        //   253: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   258: pop            
        //   259: iinc            7, 2
        //   262: aload           5
        //   264: ifnull          43
        //   267: aload           6
        //   269: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.ERROR:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   272: invokeinterface java/util/List.remove:(Ljava/lang/Object;)Z
        //   277: pop            
        //   278: lload_2        
        //   279: lconst_0       
        //   280: lcmp           
        //   281: iflt            284
        //   284: aload           6
        //   286: areturn        
        //    StackMapTable: 00 18 FF 00 2B 00 07 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 00 00 FF 00 3D 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 01 07 00 42 FF 00 03 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 02 07 00 F2 07 00 F2 4B 07 00 42 03 57 07 00 42 03 FF 00 04 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 02 07 00 F2 07 00 F2 42 07 00 42 FF 00 03 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 02 07 00 F2 07 00 F2 FF 00 01 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 03 07 00 F2 07 00 F2 07 00 59 48 07 00 42 03 0F 49 07 00 42 43 07 00 F2 45 07 00 42 FF 00 03 00 09 07 00 02 07 00 7E 04 07 00 E4 07 00 59 07 01 52 01 07 00 F2 07 00 F2 00 02 07 00 F2 07 00 F2 45 07 00 F2 01 1E 44 07 00 59 F9 00 02 10
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  82     102    105    109    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  87     118    121    125    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  109    146    149    153    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  125    158    161    165    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  165    173    176    180    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  185    203    206    210    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  196    213    216    220    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0109:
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
    public boolean readBoolean(final int i) {
        return (boolean)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x3042BDCBEE19L ^ 0x6B097336D77BL, Boolean.TYPE });
    }
    
    @Override
    public byte readByte(final int i) {
        return (byte)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x432071D44637L ^ 0x186BBF297F55L, Byte.TYPE });
    }
    
    @Override
    public short readShort(final int i) {
        return (short)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x702238E365CFL ^ 0x2B69F61E5CADL, Short.TYPE });
    }
    
    @Override
    public int readInt(final int i) {
        return (int)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x59EE80FAFA9FL ^ 0x2A54E07C3FDL, Integer.TYPE });
    }
    
    @Override
    public long readLong(final int i) {
        return (long)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x2016CAE2771CL ^ 0x7B5D041F4E7EL, Long.TYPE });
    }
    
    @Override
    public float readFloat(final int i) {
        return (float)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x427391342923L ^ 0x19385FC91041L, Float.TYPE });
    }
    
    @Override
    public double readDouble(final int i) {
        return (double)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x6432AAC3DDA5L ^ 0x3F79643EE4C7L, Double.TYPE });
    }
    
    @Override
    public boolean[] readBooleanArray(final int i) {
        return (boolean[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0xE2133C83AE5L ^ 0x556AFD350387L, boolean[].class });
    }
    
    @Override
    public byte[] readByteArray(final int i) {
        return (byte[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x58020395168CL ^ 0x349CD682FEEL, byte[].class });
    }
    
    @Override
    public short[] readShortArray(final int i) {
        return (short[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x97139887E9CL ^ 0x523AF77547FEL, short[].class });
    }
    
    @Override
    public int[] readIntArray(final int i) {
        return (int[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x3FC45FDD64C8L ^ 0x648F91205DAAL, int[].class });
    }
    
    @Override
    public long[] readLongArray(final int i) {
        return (long[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x2095D1A1482AL ^ 0x7BDE1F5C7148L, long[].class });
    }
    
    @Override
    public float[] readFloatArray(final int i) {
        return (float[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x4EE299BE3C5CL ^ 0x15A95743053EL, float[].class });
    }
    
    @Override
    public double[] readDoubleArray(final int i) {
        return (double[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x19385F62EF28L ^ 0x4273919FD64AL, double[].class });
    }
    
    @Override
    public String[] readStringArray(final int i) {
        return (String[])this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x7D75539D4F97L ^ 0x263E9D6076F5L, String[].class });
    }
    
    @Override
    public String readString(final int i) {
        return (String)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x7D142307F17AL ^ 0x265FEDFAC818L, String.class });
    }
    
    @Override
    public Object readAnyObject(final int i) {
        final long n = WrappedPacket.a ^ 0x3D9588F4F904L;
        final int[] vulcan_G = Vulcan_G();
        try {
            final Field field = this.packetClass.getDeclaredFields()[i];
            Label_0057: {
                Label_0044: {
                    Field field2;
                    try {
                        final Object value;
                        field2 = (Field)(value = field);
                        if (vulcan_G != null) {
                            return value;
                        }
                        final boolean b = field2.isAccessible();
                        if (!b) {
                            break Label_0044;
                        }
                        break Label_0057;
                    }
                    catch (final IllegalAccessException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = field2.isAccessible();
                        if (!b) {
                            field.setAccessible(true);
                        }
                    }
                    catch (final IllegalAccessException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    return field.get(this.packet.Vulcan_y(new Object[0]));
                }
                catch (final IllegalAccessException | NullPointerException | ArrayIndexOutOfBoundsException ex3) {
                    ((Throwable)ex3).printStackTrace();
                }
            }
        }
        catch (final ArrayIndexOutOfBoundsException ex4) {
            throw new WrapperFieldNotFoundException("PacketEvents failed to find any field indexed " + i + " in the " + ClassUtil.Vulcan_W(new Object[] { this.packetClass }) + " class!");
        }
        return null;
    }
    
    @Override
    public Object readObject(final int i, final Class clazz) {
        return this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x754AB599F07DL ^ 0x2E017B64C91FL, clazz });
    }
    
    @Override
    public Enum readEnumConstant(final int i, final Class clazz) {
        return (Enum)this.Vulcan_c(new Object[] { i, WrappedPacket.a ^ 0x70D9BF8D34EAL ^ 0x2B9271700D88L, clazz });
    }
    
    public Object Vulcan_c(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final Class clazz = (Class)array[2];
        final long l = WrappedPacket.a ^ longValue ^ 0x1847D34ABAFCL;
        try {
            return this.Vulcan_K(new Object[] { clazz, l, intValue }).get(this.packet.Vulcan_y(new Object[0]));
        }
        catch (final IllegalAccessException | NullPointerException | ArrayIndexOutOfBoundsException ex) {
            throw new WrapperFieldNotFoundException(this.packetClass, clazz, intValue);
        }
    }
    
    @Override
    public void writeBoolean(final int i, final boolean b) {
        this.Vulcan_u(new Object[] { Boolean.TYPE, WrappedPacket.a ^ 0x88B000D9C0L ^ 0x3D6216974DC8L, i, b });
    }
    
    @Override
    public void writeByte(final int i, final byte b) {
        this.Vulcan_u(new Object[] { Byte.TYPE, WrappedPacket.a ^ 0x69F3B0C3E55FL ^ 0x541916547157L, i, b });
    }
    
    @Override
    public void writeShort(final int i, final short s) {
        this.Vulcan_u(new Object[] { Short.TYPE, WrappedPacket.a ^ 0x748052CA7413L ^ 0x496AF45DE01BL, i, s });
    }
    
    @Override
    public void writeInt(final int i, final int j) {
        this.Vulcan_u(new Object[] { Integer.TYPE, WrappedPacket.a ^ 0x620502FFB886L ^ 0x5FEFA4682C8EL, i, j });
    }
    
    @Override
    public void writeLong(final int i, final long l) {
        this.Vulcan_u(new Object[] { Long.TYPE, WrappedPacket.a ^ 0x76937E62FA3DL ^ 0x4B79D8F56E35L, i, l });
    }
    
    @Override
    public void writeFloat(final int i, final float f) {
        this.Vulcan_u(new Object[] { Float.TYPE, WrappedPacket.a ^ 0x194AF6FB6AAL ^ 0x3C7E09F822A2L, i, f });
    }
    
    @Override
    public void writeDouble(final int i, final double d) {
        this.Vulcan_u(new Object[] { Double.TYPE, WrappedPacket.a ^ 0xD3F9D55A5E4L ^ 0x30D53BC231ECL, i, d });
    }
    
    @Override
    public void writeString(final int i, final String s) {
        this.Vulcan_u(new Object[] { String.class, WrappedPacket.a ^ 0x3CEAF1036093L ^ 0x1005794F49BL, i, s });
    }
    
    @Override
    public void writeObject(final int i, final Object o) {
        this.Vulcan_u(new Object[] { o.getClass(), WrappedPacket.a ^ 0x150221E98B4L ^ 0x3CBA84890CBCL, i, o });
    }
    
    @Override
    public void writeBooleanArray(final int i, final boolean[] array) {
        this.Vulcan_u(new Object[] { boolean[].class, WrappedPacket.a ^ 0x4D0F2ED2D4A5L ^ 0x70E5884540ADL, i, array });
    }
    
    @Override
    public void writeByteArray(final int i, final byte[] array) {
        this.Vulcan_u(new Object[] { byte[].class, WrappedPacket.a ^ 0x5D73B215D76AL ^ 0x609914824362L, i, array });
    }
    
    @Override
    public void writeShortArray(final int i, final short[] array) {
        this.Vulcan_u(new Object[] { short[].class, WrappedPacket.a ^ 0x668E19DFABF1L ^ 0x5B64BF483FF9L, i, array });
    }
    
    @Override
    public void writeIntArray(final int i, final int[] array) {
        this.Vulcan_u(new Object[] { int[].class, WrappedPacket.a ^ 0x68D890E92572L ^ 0x5532367EB17AL, i, array });
    }
    
    @Override
    public void writeLongArray(final int i, final long[] array) {
        this.Vulcan_u(new Object[] { long[].class, WrappedPacket.a ^ 0x368ED6774E6CL ^ 0xB6470E0DA64L, i, array });
    }
    
    @Override
    public void writeFloatArray(final int i, final float[] array) {
        this.Vulcan_u(new Object[] { float[].class, WrappedPacket.a ^ 0x7B2FD7189D0EL ^ 0x46C5718F0906L, i, array });
    }
    
    @Override
    public void writeDoubleArray(final int i, final double[] array) {
        this.Vulcan_u(new Object[] { double[].class, WrappedPacket.a ^ 0x46CB98831C43L ^ 0x7B213E14884BL, i, array });
    }
    
    @Override
    public void writeStringArray(final int i, final String[] array) {
        this.Vulcan_u(new Object[] { String[].class, WrappedPacket.a ^ 0x85877155805L ^ 0x35B2D182CC0DL, i, array });
    }
    
    @Override
    public void writeAnyObject(final int i, final Object value) {
        final long n = WrappedPacket.a ^ 0x1A8CAD449ECAL;
        final int[] vulcan_G = Vulcan_G();
        try {
            final Field field = this.packetClass.getDeclaredFields()[i];
            Field field3 = null;
            Label_0059: {
                Label_0044: {
                    Field field2;
                    try {
                        field2 = (field3 = field);
                        if (vulcan_G != null) {
                            break Label_0059;
                        }
                        final boolean b = field2.isAccessible();
                        if (!b) {
                            break Label_0044;
                        }
                        break Label_0044;
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = field2.isAccessible();
                        if (!b) {
                            field.setAccessible(true);
                        }
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                }
                field3 = field;
            }
            field3.set(this.packet.Vulcan_y(new Object[0]), value);
        }
        catch (final Exception ex3) {
            throw new WrapperFieldNotFoundException("PacketEvents failed to find any field indexed " + i + " in the " + ClassUtil.Vulcan_W(new Object[] { this.packetClass }) + " class!");
        }
    }
    
    @Override
    public void writeEnumConstant(final int n, final Enum enum1) {
        final long n2 = WrappedPacket.a ^ 0x1A6C60959354L ^ 0x2786C602075CL;
        try {
            this.Vulcan_u(new Object[] { enum1.getClass(), n2, n, enum1 });
        }
        catch (final WrapperFieldNotFoundException ex) {
            this.Vulcan_u(new Object[] { enum1.getDeclaringClass(), n2, n, enum1 });
        }
    }
    
    public void Vulcan_u(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final Object value = array[3];
        final long l = WrappedPacket.a ^ longValue ^ 0x7EE6BB201796L;
        final int[] vulcan_G = Vulcan_G();
        final Field vulcan_K = this.Vulcan_K(new Object[] { clazz, l, intValue });
        final int[] array2 = vulcan_G;
        Label_0131: {
            Label_0112: {
                Field field;
                try {
                    final Field field2;
                    field = (field2 = vulcan_K);
                    if (array2 != null) {
                        break Label_0131;
                    }
                    if (field == null) {
                        break Label_0112;
                    }
                    break Label_0131;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (field == null) {
                        throw new WrapperFieldNotFoundException(this.packetClass, clazz, intValue);
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            try {
                final Field field2 = vulcan_K;
                field2.set(this.packet.Vulcan_y(new Object[0]), value);
            }
            catch (final IllegalAccessException | NullPointerException ex3) {
                ((Throwable)ex3).printStackTrace();
            }
        }
    }
    
    public Vector3i Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacket.a ^ longValue;
        final int[] vulcan_G = Vulcan_G();
        final Object object = this.readObject(intValue, NMSUtils.blockPosClass);
        final int[] array2 = vulcan_G;
        try {
            int n2 = 0;
            Label_0126: {
                try {
                    final boolean b = (n2 = (WrappedPacket.version.Vulcan_i(ServerVersion.v_1_20_5) ? 1 : 0)) != 0;
                    if (array2 != null) {
                        break Label_0126;
                    }
                    if (!b) {
                        break Label_0126;
                    }
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                final int intValue2 = (int)NMSUtils.getBaseBlockPosX.get(object);
                final int n3 = (int)NMSUtils.getBaseBlockPosY.get(object);
                final int n4 = (int)NMSUtils.getBaseBlockPosZ.get(object);
                try {
                    Object invoke;
                    final int[] array3 = (int[])(invoke = array2);
                    if (n > 0L) {
                        if (array3 == null) {
                            return new Vector3i(intValue2, n3, n4);
                        }
                        invoke = NMSUtils.getBlockPosX.invoke(object, new Object[0]);
                    }
                    n2 = (int)invoke;
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            final int intValue2 = n2;
            final int n3 = (int)NMSUtils.getBlockPosY.invoke(object, new Object[0]);
            final int n4 = (int)NMSUtils.getBlockPosZ.invoke(object, new Object[0]);
            return new Vector3i(intValue2, n3, n4);
        }
        catch (final IllegalAccessException | InvocationTargetException ex3) {
            ((Throwable)ex3).printStackTrace();
            return null;
        }
    }
    
    public Vector3i Vulcan_r(final Object[] array) {
        final Object object = this.readObject((int)array[0], NMSUtils.sectionPositionClass);
        try {
            return new Vector3i((int)NMSUtils.getBlockPosX.invoke(object, new Object[0]), (int)NMSUtils.getBlockPosY.invoke(object, new Object[0]), (int)NMSUtils.getBlockPosZ.invoke(object, new Object[0]));
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public void Vulcan_I(final Object[] array) {
        this.Vulcan_u(new Object[] { NMSUtils.blockPosClass, WrappedPacket.a ^ (long)array[0] ^ 0x42BEEA080907L, (int)array[1], NMSUtils.Vulcan_d(new Object[] { array[2] }) });
    }
    
    public ItemStack Vulcan_R(final Object[] array) {
        return NMSUtils.Vulcan_k(new Object[] { this.readObject((int)array[0], NMSUtils.nmsItemStackClass) });
    }
    
    public void Vulcan_O(final Object[] array) {
        this.Vulcan_u(new Object[] { NMSUtils.nmsItemStackClass, WrappedPacket.a ^ (long)array[2] ^ 0x592D52FE80BDL, (int)array[0], NMSUtils.Vulcan_i(new Object[] { array[1] }) });
    }
    
    @Vulcan_Qh
    public GameMode Vulcan_S(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacket.a ^ longValue;
        final int n2 = this.readEnumConstant(intValue, NMSUtils.enumGameModeClass).ordinal() - 1;
        try {
            if (n2 == -1) {
                return null;
            }
        }
        catch (final WrapperUnsupportedUsageException ex) {
            throw a(ex);
        }
        return GameMode.values()[n2];
    }
    
    public void Vulcan_f(final int n, final byte b, final int n2, final int n3, @Vulcan_Qh final GameMode gameMode) {
        final long n4 = ((long)n << 32 | (long)b << 56 >>> 32 | (long)n3 << 40 >>> 40) ^ WrappedPacket.a;
        final int[] vulcan_G = Vulcan_G();
        int i = 0;
        Label_0063: {
            Label_0062: {
                GameMode gameMode2 = null;
                Label_0054: {
                    try {
                        gameMode2 = gameMode;
                        if (vulcan_G != null) {
                            break Label_0054;
                        }
                        if (gameMode == null) {
                            break Label_0062;
                        }
                    }
                    catch (final WrapperUnsupportedUsageException ex) {
                        throw a(ex);
                    }
                    gameMode2 = gameMode;
                }
                i = gameMode2.ordinal() + 1;
                break Label_0063;
            }
            i = 0;
        }
        this.writeEnumConstant(n2, EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumGameModeClass, i }));
    }
    
    public Dimension Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = WrappedPacket.a ^ longValue;
        final int[] vulcan_G = Vulcan_G();
        Object o = null;
        Label_0089: {
            try {
                final ServerVersion serverVersion = (ServerVersion)(o = WrappedPacket.version);
                if (vulcan_G != null) {
                    break Label_0089;
                }
                if (!serverVersion.Vulcan_S(ServerVersion.v_1_13_2)) {
                    break Label_0089;
                }
            }
            catch (final WrapperUnsupportedUsageException ex) {
                throw a(ex);
            }
            final int int1 = this.readInt(intValue2);
            try {
                final int[] array2 = (int[])(o = vulcan_G);
                if (n > 0L) {
                    if (array2 == null) {
                        return Dimension.Vulcan_t(int1);
                    }
                    o = this.readObject(intValue, NMSUtils.dimensionManagerClass);
                }
            }
            catch (final WrapperUnsupportedUsageException ex2) {
                throw a(ex2);
            }
        }
        final int int1 = new WrappedPacket(new NMSPacket(o)).readInt(0) - 1;
        return Dimension.Vulcan_t(int1);
    }
    
    public void Vulcan_w(final Object[] p0) {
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
        //    21: istore          6
        //    23: dup            
        //    24: iconst_2       
        //    25: aaload         
        //    26: checkcast       Lio/github/repooper/packetevents/utils/world/Dimension;
        //    29: astore_2       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Long;
        //    36: invokevirtual   java/lang/Long.longValue:()J
        //    39: lstore_3       
        //    40: pop            
        //    41: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:J
        //    44: lload_3        
        //    45: lxor           
        //    46: lstore_3       
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    50: astore          7
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    55: aload           7
        //    57: ifnonnull       114
        //    60: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_13_2:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    63: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    66: ifeq            98
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    75: athrow         
        //    76: aload_0        
        //    77: iload           6
        //    79: aload_2        
        //    80: invokevirtual   io/github/repooper/packetevents/utils/world/Dimension.Vulcan_Q:()I
        //    83: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //    86: aload           7
        //    88: ifnull          146
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    97: athrow         
        //    98: aload_0        
        //    99: iload           5
        //   101: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dimensionManagerClass:Ljava/lang/Class;
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   113: athrow         
        //   114: astore          8
        //   116: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   119: dup            
        //   120: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   123: dup            
        //   124: aload           8
        //   126: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   129: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   132: astore          9
        //   134: aload           9
        //   136: iconst_0       
        //   137: aload_2        
        //   138: invokevirtual   io/github/repooper/packetevents/utils/world/Dimension.Vulcan_Q:()I
        //   141: iconst_1       
        //   142: iadd           
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //   146: return         
        //    StackMapTable: 00 07 FF 00 48 00 07 07 00 02 07 00 7E 07 03 48 04 01 01 07 00 59 00 01 07 00 42 03 51 07 00 42 03 4B 07 00 42 43 07 00 04 1F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  52     69     72     76     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  60     91     94     98     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  76     107    110    114    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0076:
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
    
    public Difficulty Vulcan_s(final Object[] array) {
        return Difficulty.values()[this.readEnumConstant((int)array[0], NMSUtils.enumDifficultyClass).ordinal()];
    }
    
    public void Vulcan_t(final Object[] array) {
        this.writeEnumConstant((int)array[0], EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumDifficultyClass, ((Difficulty)array[1]).ordinal() }));
    }
    
    public String Vulcan_n(final Object[] array) {
        return NMSUtils.Vulcan_J(new Object[] { WrappedPacket.a ^ (long)array[0] ^ 0x705680445FC0L, this.readObject((int)array[1], NMSUtils.iChatBaseComponentClass) });
    }
    
    public void Vulcan_B(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long n = WrappedPacket.a ^ longValue;
        this.Vulcan_u(new Object[] { NMSUtils.iChatBaseComponentClass, n ^ 0x1AFA4556B3C3L, intValue, NMSUtils.Vulcan_W(new Object[] { s, n ^ 0x784ACDB7297EL }) });
    }
    
    public String Vulcan_V(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.isVersion_1_17:B
        //    36: iconst_m1      
        //    37: aload           5
        //    39: ifnonnull       108
        //    42: if_icmpne       92
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    51: athrow         
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    55: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    58: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    61: aload           5
        //    63: ifnonnull       84
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    72: athrow         
        //    73: ifeq            87
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    82: athrow         
        //    83: iconst_1       
        //    84: goto            88
        //    87: iconst_0       
        //    88: i2b            
        //    89: putstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.isVersion_1_17:B
        //    92: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.isVersion_1_17:B
        //    95: aload           5
        //    97: ifnonnull       112
        //   100: iconst_1       
        //   101: goto            108
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   107: athrow         
        //   108: if_icmpne       115
        //   111: iconst_2       
        //   112: goto            116
        //   115: iconst_0       
        //   116: istore          7
        //   118: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.isVersion_1_17:B
        //   121: aload           5
        //   123: ifnonnull       145
        //   126: iconst_1       
        //   127: if_icmpne       148
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   136: athrow         
        //   137: iconst_3       
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   144: athrow         
        //   145: goto            149
        //   148: iconst_1       
        //   149: istore          8
        //   151: aload_0        
        //   152: iload_2        
        //   153: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //   156: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   159: astore          9
        //   161: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   164: dup            
        //   165: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   168: dup            
        //   169: aload           9
        //   171: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   174: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   177: astore          10
        //   179: new             Ljava/lang/StringBuilder;
        //   182: dup            
        //   183: invokespecial   java/lang/StringBuilder.<init>:()V
        //   186: aload           10
        //   188: iload           7
        //   190: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   193: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   196: ldc_w           ":"
        //   199: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   202: aload           10
        //   204: iload           8
        //   206: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   212: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   215: aload           5
        //   217: ifnull          233
        //   220: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   223: istore          6
        //   225: iinc            6, 1
        //   228: iload           6
        //   230: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   233: areturn        
        //    StackMapTable: 00 16 FF 00 30 00 05 07 00 02 07 00 7E 01 04 07 00 59 00 01 07 00 42 03 50 07 00 42 43 01 45 07 00 42 03 40 01 02 40 01 03 4B 07 00 42 FF 00 03 00 05 07 00 02 07 00 7E 01 04 07 00 59 00 02 01 01 43 01 02 40 01 FF 00 10 00 07 07 00 02 07 00 7E 01 04 07 00 59 00 01 00 01 07 00 42 03 43 07 00 42 43 01 02 40 01 FF 00 53 00 0A 07 00 02 07 00 7E 01 04 07 00 59 00 01 01 07 00 04 07 00 02 00 01 07 01 2D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  33     45     48     52     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  42     66     69     73     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  52     76     79     83     Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  92     101    104    108    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  118    130    133    137    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  126    138    141    145    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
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
    
    public void Vulcan_A(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final String s = (String)array[2];
        final long l = WrappedPacket.a ^ longValue ^ 0x888C5B3F162L;
        Object instance = null;
        try {
            instance = NMSUtils.minecraftKeyConstructor.newInstance(s);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
        }
        this.Vulcan_u(new Object[] { NMSUtils.minecraftKeyClass, l, intValue, instance });
    }
    
    public List Vulcan_P(final Object[] array) {
        return (List)this.Vulcan_c(new Object[] { (int)array[0], WrappedPacket.a ^ (long)array[1] ^ 0xA3D673EFFAAL, List.class });
    }
    
    public void Vulcan_J(final Object[] array) {
        this.Vulcan_u(new Object[] { List.class, WrappedPacket.a ^ (long)array[2] ^ 0x38C4C5921C06L, (int)array[0], array[1] });
    }
    
    public ConditionalValue Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacket.a ^ longValue;
        final int[] vulcan_G = Vulcan_G();
        final Object object = this.readObject(intValue, NMSUtils.mojangEitherClass);
        final Optional vulcan_H = MojangEitherUtil.Vulcan_H(new Object[] { object });
        final int[] array2 = vulcan_G;
        Optional vulcan_p = null;
        Label_0117: {
            Label_0081: {
                Optional optional;
                try {
                    optional = (vulcan_p = vulcan_H);
                    if (array2 != null) {
                        break Label_0117;
                    }
                    final boolean b = optional.isPresent();
                    if (b) {
                        break Label_0081;
                    }
                    break Label_0081;
                }
                catch (final Throwable t) {
                    throw a(t);
                }
                try {
                    final boolean b = optional.isPresent();
                    if (b) {
                        return ConditionalValue.Vulcan_r(new Object[] { vulcan_H.get() });
                    }
                }
                catch (final Throwable t2) {
                    throw a(t2);
                }
            }
            vulcan_p = MojangEitherUtil.Vulcan_p(new Object[] { object });
        }
        final Optional optional2 = vulcan_p;
        try {
            return ConditionalValue.Vulcan_Z(new Object[] { optional2.orElseThrow(WrappedPacket::lambda$readEither$0) });
        }
        catch (final Throwable t3) {
            t3.printStackTrace();
            return null;
        }
    }
    
    public void Vulcan_M(final Object[] array) {
        final int intValue = (int)array[0];
        final ConditionalValue conditionalValue = (ConditionalValue)array[1];
        final long n = WrappedPacket.a ^ (long)array[2];
        final long l = n ^ 0x74A6EC4E40E5L;
        final int[] vulcan_G = Vulcan_G();
        Either either = null;
        Label_0144: {
            Object o = null;
            Label_0112: {
                try {
                    final Optional optional = (Optional)(o = conditionalValue.Vulcan_e(new Object[0]));
                    if (vulcan_G != null) {
                        break Label_0112;
                    }
                    if (!optional.isPresent()) {
                        break Label_0112;
                    }
                }
                catch (final WrapperUnsupportedUsageException ex) {
                    throw a(ex);
                }
                either = MojangEitherUtil.Vulcan_R(new Object[] { conditionalValue.Vulcan_e(new Object[0]).get() });
                try {
                    if (n <= 0L) {
                        return;
                    }
                    if (vulcan_G == null) {
                        break Label_0144;
                    }
                    o = conditionalValue.Vulcan_v(new Object[0]).get();
                }
                catch (final WrapperUnsupportedUsageException ex2) {
                    throw a(ex2);
                }
            }
            either = MojangEitherUtil.Vulcan_c(new Object[] { o });
        }
        this.Vulcan_u(new Object[] { NMSUtils.mojangEitherClass, l, intValue, either });
    }
    
    private Field Vulcan_K(final Object[] array) {
        final Class key = (Class)array[0];
        final long longValue = (long)array[1];
        final int intValue = (int)array[2];
        final long n = WrappedPacket.a ^ longValue;
        final int[] vulcan_G = Vulcan_G();
        final Field[] array2 = WrappedPacket.FIELD_CACHE.computeIfAbsent(this.packetClass, WrappedPacket::lambda$getField$1).computeIfAbsent(key, this::lambda$getField$2);
        final int[] array3 = vulcan_G;
        Field[] array5 = null;
        Label_0105: {
            Field[] array4;
            try {
                array4 = (array5 = array2);
                if (array3 != null) {
                    return array5[intValue];
                }
                final int n2 = array4.length;
                final int n3 = intValue;
                final int n4 = 1;
                final int n5 = n3 + n4;
                if (n2 >= n5) {
                    break Label_0105;
                }
                throw new WrapperFieldNotFoundException(this.packetClass, key, intValue);
            }
            catch (final WrapperUnsupportedUsageException ex) {
                throw a(ex);
            }
            try {
                final int n2 = array4.length;
                final int n3 = intValue;
                final int n4 = 1;
                final int n5 = n3 + n4;
                if (n2 < n5) {
                    throw new WrapperFieldNotFoundException(this.packetClass, key, intValue);
                }
                array5 = array2;
            }
            catch (final WrapperUnsupportedUsageException ex2) {
                throw a(ex2);
            }
        }
        return array5[intValue];
    }
    
    private Field[] Vulcan_c(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [Ljava/lang/reflect/Field;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_G:()[I
        //    38: new             Ljava/util/ArrayList;
        //    41: dup            
        //    42: invokespecial   java/util/ArrayList.<init>:()V
        //    45: astore          7
        //    47: aload_2        
        //    48: astore          8
        //    50: astore          6
        //    52: aload           8
        //    54: arraylength    
        //    55: istore          9
        //    57: iconst_0       
        //    58: istore          10
        //    60: iload           10
        //    62: iload           9
        //    64: if_icmpge       168
        //    67: aload           8
        //    69: aload           6
        //    71: ifnonnull       181
        //    74: iload           10
        //    76: aaload         
        //    77: astore          11
        //    79: aload           6
        //    81: lload           4
        //    83: lconst_0       
        //    84: lcmp           
        //    85: iflt            165
        //    88: ifnonnull       163
        //    91: aload           11
        //    93: invokevirtual   java/lang/reflect/Field.getType:()Ljava/lang/Class;
        //    96: aload_3        
        //    97: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   100: ifeq            160
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   109: athrow         
        //   110: aload           11
        //   112: invokevirtual   java/lang/reflect/Field.isAccessible:()Z
        //   115: aload           6
        //   117: ifnonnull       159
        //   120: goto            127
        //   123: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   126: athrow         
        //   127: ifne            150
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   136: athrow         
        //   137: aload           11
        //   139: iconst_1       
        //   140: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   143: goto            150
        //   146: invokestatic    io/github/repooper/packetevents/packetwrappers/WrappedPacket.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   149: athrow         
        //   150: aload           7
        //   152: aload           11
        //   154: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   159: pop            
        //   160: iinc            10, 1
        //   163: aload           6
        //   165: ifnull          60
        //   168: aload           7
        //   170: getstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.EMPTY_FIELD_ARRAY:[Ljava/lang/reflect/Field;
        //   173: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   178: checkcast       [Ljava/lang/reflect/Field;
        //   181: areturn        
        //    StackMapTable: 00 0F FF 00 3C 00 0A 07 00 02 07 00 7E 07 03 EA 07 00 4C 04 07 00 59 07 01 52 07 03 EA 01 01 00 00 FF 00 2D 00 0B 07 00 02 07 00 7E 07 03 EA 07 00 4C 04 07 00 59 07 01 52 07 03 EA 01 01 07 00 DF 00 01 07 00 42 03 4C 07 00 42 43 01 45 07 00 42 03 48 07 00 42 03 48 01 00 02 41 07 00 59 FA 00 02 4C 07 03 EA
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  79     103    106    110    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  91     120    123    127    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  110    130    133    137    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        //  127    143    146    150    Lio/github/repooper/packetevents/exceptions/WrapperUnsupportedUsageException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0110:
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
    
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return true;
    }
    
    private Field[] lambda$getField$2(final Class clazz) {
        return this.Vulcan_c(new Object[] { clazz, this.packetClass.getDeclaredFields(), WrappedPacket.a ^ 0x4DD6D93B6893L ^ 0x11A0FCFB3705L });
    }
    
    private static Map lambda$getField$1(final Class clazz) {
        return new ConcurrentHashMap();
    }
    
    private static Throwable lambda$readEither$0() {
        return new IllegalStateException("Conditional value has no values. Atleast one side must have a value!");
    }
    
    static {
        a = Vulcan_a.a(-1318978261629836309L, 7570444368973992740L, MethodHandles.lookup().lookupClass()).a(234536584845972L);
        LOADED_WRAPPERS = new ConcurrentHashMap();
        final int[] array = null;
        FIELD_CACHE = new ConcurrentHashMap();
        Vulcan_u(array);
        EMPTY_FIELD_ARRAY = new Field[0];
        WrappedPacket.isVersion_1_17 = -1;
    }
    
    public static void Vulcan_u(final int[] vulcan_W) {
        WrappedPacket.Vulcan_W = vulcan_W;
    }
    
    public static int[] Vulcan_G() {
        return WrappedPacket.Vulcan_W;
    }
    
    private static Throwable a(final Throwable t) {
        return t;
    }
}
