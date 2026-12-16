// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.windowitems;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import java.util.ArrayList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutWindowItems extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_17;
    private static boolean v_1_17_1;
    private static Object nonNullListInstance;
    private static Class nonNullListClass;
    private static Constructor packetConstructor;
    private int windowID;
    private int stateID;
    private List slotData;
    private ItemStack heldItem;
    private static int[] Vulcan_J;
    private static final long b;
    
    public WrappedPacketOutWindowItems(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutWindowItems(final int windowID, final int stateID, final List slotData, final ItemStack heldItem) {
        final long n = WrappedPacketOutWindowItems.b ^ 0x239A3A6F33DFL;
        Vulcan_x();
        try {
            this.windowID = windowID;
            this.stateID = stateID;
            this.slotData = slotData;
            this.heldItem = heldItem;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_U(new int[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_x:()[I
        //    15: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    18: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    21: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    24: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.v_1_17:Z
        //    27: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    30: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    33: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    36: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.v_1_17_1:Z
        //    39: astore          4
        //    41: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.v_1_17:Z
        //    44: aload           4
        //    46: ifnull          98
        //    49: ifeq            264
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: ldc             "core.NonNullList"
        //    61: iconst_1       
        //    62: anewarray       Ljava/lang/Object;
        //    65: dup_x1         
        //    66: swap           
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //    73: aload           4
        //    75: ifnull          201
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListClass:Ljava/lang/Class;
        //    88: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.v_1_17_1:Z
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: ifeq            191
        //   101: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListClass:Ljava/lang/Class;
        //   104: invokevirtual   java/lang/Class.getDeclaredConstructors:()[Ljava/lang/reflect/Constructor;
        //   107: iconst_0       
        //   108: aaload         
        //   109: astore          5
        //   111: aload           5
        //   113: iconst_1       
        //   114: invokevirtual   java/lang/reflect/Constructor.setAccessible:(Z)V
        //   117: aload           5
        //   119: iconst_2       
        //   120: anewarray       Ljava/lang/Object;
        //   123: dup            
        //   124: iconst_0       
        //   125: new             Ljava/util/ArrayList;
        //   128: dup            
        //   129: invokespecial   java/util/ArrayList.<init>:()V
        //   132: aastore        
        //   133: dup            
        //   134: iconst_1       
        //   135: aconst_null    
        //   136: aastore        
        //   137: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   140: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListInstance:Ljava/lang/Object;
        //   143: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WINDOW_ITEMS:Ljava/lang/Class;
        //   146: lload_2        
        //   147: lconst_0       
        //   148: lcmp           
        //   149: iflt            194
        //   152: iconst_4       
        //   153: anewarray       Ljava/lang/Class;
        //   156: dup            
        //   157: iconst_0       
        //   158: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   161: aastore        
        //   162: dup            
        //   163: iconst_1       
        //   164: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   167: aastore        
        //   168: dup            
        //   169: iconst_2       
        //   170: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListClass:Ljava/lang/Class;
        //   173: aastore        
        //   174: dup            
        //   175: iconst_3       
        //   176: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //   179: aastore        
        //   180: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   183: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packetConstructor:Ljava/lang/reflect/Constructor;
        //   186: aload           4
        //   188: ifnonnull       284
        //   191: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListClass:Ljava/lang/Class;
        //   194: goto            201
        //   197: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   200: athrow         
        //   201: iconst_0       
        //   202: anewarray       Ljava/lang/Class;
        //   205: invokevirtual   java/lang/Class.getDeclaredConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   208: astore          5
        //   210: aload           5
        //   212: iconst_1       
        //   213: invokevirtual   java/lang/reflect/Constructor.setAccessible:(Z)V
        //   216: aload           5
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   225: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListInstance:Ljava/lang/Object;
        //   228: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WINDOW_ITEMS:Ljava/lang/Class;
        //   231: iconst_2       
        //   232: anewarray       Ljava/lang/Class;
        //   235: dup            
        //   236: iconst_0       
        //   237: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   240: aastore        
        //   241: dup            
        //   242: iconst_1       
        //   243: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.nonNullListClass:Ljava/lang/Class;
        //   246: aastore        
        //   247: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   250: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packetConstructor:Ljava/lang/reflect/Constructor;
        //   253: lload_2        
        //   254: lconst_0       
        //   255: lcmp           
        //   256: ifle            277
        //   259: aload           4
        //   261: ifnonnull       284
        //   264: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WINDOW_ITEMS:Ljava/lang/Class;
        //   267: iconst_0       
        //   268: anewarray       Ljava/lang/Class;
        //   271: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   274: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packetConstructor:Ljava/lang/reflect/Constructor;
        //   277: goto            284
        //   280: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: goto            294
        //   287: astore          5
        //   289: aload           5
        //   291: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   294: return         
        //    StackMapTable: 00 10 FF 00 37 00 04 07 00 02 07 00 6C 04 07 00 44 00 01 07 00 4C 03 55 07 00 4C 43 07 00 78 48 07 00 4C 43 01 FB 00 5C 42 07 00 78 42 07 00 4C 43 07 00 78 3E 0C 42 07 00 4C 03 42 07 00 A5 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  210    277    280    284    Ljava/lang/NoSuchMethodException;
        //  111    194    197    201    Ljava/lang/NoSuchMethodException;
        //  59     91     94     98     Ljava/lang/NoSuchMethodException;
        //  49     78     81     85     Ljava/lang/NoSuchMethodException;
        //  41     52     55     59     Ljava/lang/NoSuchMethodException;
        //  41     284    287    294    Ljava/lang/NoSuchMethodException;
        //  41     284    287    294    Ljava/lang/IllegalAccessException;
        //  41     284    287    294    Ljava/lang/reflect/InvocationTargetException;
        //  41     284    287    294    Ljava/lang/InstantiationException;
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
    
    public int Vulcan_J(final Object[] array) {
        final long n = WrappedPacketOutWindowItems.b ^ (long)array[0];
        final int[] vulcan_x = Vulcan_x();
        Label_0042: {
            try {
                final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
                if (vulcan_x == null) {
                    return wrappedPacketOutWindowItems.windowID;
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
        final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
        return wrappedPacketOutWindowItems.windowID;
    }
    
    @Override
    public void Vulcan_c(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_x:()[I
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_0       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.writeInt:(II)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.windowID:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 6C 04 01 07 00 44 00 01 07 00 22 03 4E 07 00 22 03 43 07 00 22 43 07 00 02 04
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
    
    public int Vulcan_A(final Object[] array) {
        final long n = WrappedPacketOutWindowItems.b ^ (long)array[0];
        final int[] vulcan_x = Vulcan_x();
        Label_0042: {
            try {
                final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
                if (vulcan_x == null) {
                    return wrappedPacketOutWindowItems.stateID;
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
        final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
        return wrappedPacketOutWindowItems.stateID;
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_x:()[I
        //    32: astore          5
        //    34: aload_0        
        //    35: aload           5
        //    37: ifnull          80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_1       
        //    55: iload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.writeInt:(II)V
        //    60: aload           5
        //    62: ifnonnull       85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: iload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.stateID:I
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 6C 04 01 07 00 44 00 01 07 00 22 03 4E 07 00 22 03 43 07 00 22 43 07 00 02 04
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
    
    public List Vulcan_n(final Object[] array) {
        final long n = WrappedPacketOutWindowItems.b ^ (long)array[0];
        final long l = n ^ 0x735E5B74E9EDL;
        final int[] vulcan_x = Vulcan_x();
        Label_0307: {
            try {
                final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
                if (vulcan_x == null) {
                    return wrappedPacketOutWindowItems.slotData;
                }
                if (this.packet == null) {
                    break Label_0307;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final ArrayList list = new ArrayList();
            ArrayList list2 = null;
            Label_0304: {
                Object o = null;
                Label_0204: {
                    try {
                        final ServerVersion serverVersion = (ServerVersion)(o = WrappedPacketOutWindowItems.version);
                        if (vulcan_x == null) {
                            break Label_0204;
                        }
                        if (!serverVersion.Vulcan_E(ServerVersion.v_1_10_2)) {
                            break Label_0204;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                Label_0123:
                    for (final Object next : this.Vulcan_P(new Object[] { 0, l })) {
                        try {
                            list.add(NMSUtils.Vulcan_k(new Object[] { next }));
                            do {
                                final int[] array2 = vulcan_x;
                                if (n >= 0L && array2 == null) {
                                    break Label_0304;
                                }
                                if (array2 == null) {
                                    continue;
                                }
                                continue Label_0123;
                            } while (n < 0L);
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                        break;
                    }
                    try {
                        final int[] array3 = (int[])(o = vulcan_x);
                        if (n >= 0L) {
                            if (array3 != null) {
                                break Label_0304;
                            }
                            o = this.readAnyObject(1);
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                final Object[] array4 = (Object[])o;
                final int length = array4.length;
                int i = 0;
            Label_0236:
                while (i < length) {
                    final Object o2 = array4[i];
                    try {
                        do {
                            list2 = list;
                            Object o3;
                            final int[] array5 = (int[])(o3 = vulcan_x);
                            if (n > 0L) {
                                if (array5 == null) {
                                    return list2;
                                }
                                o3 = o2;
                            }
                            list2.add(NMSUtils.Vulcan_k(new Object[] { o3 }));
                            ++i;
                            if (vulcan_x == null) {
                                continue;
                            }
                            continue Label_0236;
                        } while (n <= 0L);
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                    break;
                }
            }
            return list2;
        }
        final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
        return wrappedPacketOutWindowItems.slotData;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/util/List;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          131042004711930
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_x:()[I
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          336
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          328
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    62: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_10_2:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    65: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    68: aload           7
        //    70: ifnull          235
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: ifeq            221
        //    83: goto            90
        //    86: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    89: athrow         
        //    90: new             Ljava/util/ArrayList;
        //    93: dup            
        //    94: invokespecial   java/util/ArrayList.<init>:()V
        //    97: astore          8
        //    99: aload           4
        //   101: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   106: astore          9
        //   108: aload           9
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            181
        //   118: aload           9
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   128: astore          10
        //   130: aload           8
        //   132: aload           10
        //   134: iconst_1       
        //   135: anewarray       Ljava/lang/Object;
        //   138: dup_x1         
        //   139: swap           
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Object;
        //   146: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   151: pop            
        //   152: aload           7
        //   154: lload_2        
        //   155: lconst_0       
        //   156: lcmp           
        //   157: ifle            218
        //   160: ifnull          216
        //   163: aload           7
        //   165: ifnonnull       108
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: ifle            152
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: aload_0        
        //   182: iconst_0       
        //   183: aload           8
        //   185: lload           5
        //   187: iconst_3       
        //   188: anewarray       Ljava/lang/Object;
        //   191: dup_x2         
        //   192: dup_x2         
        //   193: pop            
        //   194: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   197: iconst_2       
        //   198: swap           
        //   199: aastore        
        //   200: dup_x1         
        //   201: swap           
        //   202: iconst_1       
        //   203: swap           
        //   204: aastore        
        //   205: dup_x1         
        //   206: swap           
        //   207: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   210: iconst_0       
        //   211: swap           
        //   212: aastore        
        //   213: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_J:([Ljava/lang/Object;)V
        //   216: aload           7
        //   218: ifnonnull       341
        //   221: aload           4
        //   223: invokeinterface java/util/List.size:()I
        //   228: goto            235
        //   231: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   234: athrow         
        //   235: anewarray       Ljava/lang/Object;
        //   238: astore          8
        //   240: iconst_0       
        //   241: istore          9
        //   243: iload           9
        //   245: aload           4
        //   247: invokeinterface java/util/List.size:()I
        //   252: if_icmpge       316
        //   255: aload           8
        //   257: iload           9
        //   259: aload           4
        //   261: iload           9
        //   263: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   268: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   271: iconst_1       
        //   272: anewarray       Ljava/lang/Object;
        //   275: dup_x1         
        //   276: swap           
        //   277: iconst_0       
        //   278: swap           
        //   279: aastore        
        //   280: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Object;
        //   283: aastore        
        //   284: iinc            9, 1
        //   287: aload           7
        //   289: lload_2        
        //   290: lconst_0       
        //   291: lcmp           
        //   292: ifle            325
        //   295: ifnull          323
        //   298: aload           7
        //   300: ifnonnull       243
        //   303: lload_2        
        //   304: lconst_0       
        //   305: lcmp           
        //   306: iflt            287
        //   309: goto            316
        //   312: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   315: athrow         
        //   316: aload_0        
        //   317: iconst_1       
        //   318: aload           8
        //   320: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.writeAnyObject:(ILjava/lang/Object;)V
        //   323: aload           7
        //   325: ifnonnull       341
        //   328: aload_0        
        //   329: goto            336
        //   332: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   335: athrow         
        //   336: aload           4
        //   338: putfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.slotData:Ljava/util/List;
        //   341: return         
        //    StackMapTable: 00 19 FF 00 37 00 06 07 00 02 07 00 6C 04 07 00 41 04 07 00 44 00 01 07 00 22 03 50 07 00 22 43 01 45 07 00 22 03 FD 00 11 07 00 86 07 00 D5 FC 00 2B 07 00 43 58 07 00 22 FA 00 03 22 41 07 00 44 F9 00 02 49 07 00 22 43 01 FD 00 07 07 00 6C 01 2B 58 07 00 22 03 06 41 07 00 44 F9 00 02 43 07 00 22 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     73     76     80     Ljava/lang/RuntimeException;
        //  59     83     86     90     Ljava/lang/RuntimeException;
        //  130    168    177    181    Ljava/lang/RuntimeException;
        //  216    228    231    235    Ljava/lang/RuntimeException;
        //  255    303    312    316    Ljava/lang/RuntimeException;
        //  323    329    332    336    Ljava/lang/RuntimeException;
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
    
    public Optional Vulcan_K(final Object[] array) {
        final long n = WrappedPacketOutWindowItems.b ^ (long)array[0];
        final int[] vulcan_x = Vulcan_x();
        try {
            if (!WrappedPacketOutWindowItems.v_1_17_1) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Label_0056: {
            try {
                final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
                if (vulcan_x == null) {
                    return Optional.of(wrappedPacketOutWindowItems.heldItem);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.ofNullable(NMSUtils.Vulcan_k(new Object[] { this.readObject(0, NMSUtils.nmsItemStackClass) }));
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = this;
        return Optional.of(wrappedPacketOutWindowItems.heldItem);
    }
    
    public void Vulcan_n(final Object[] p0) {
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
        //    14: checkcast       Lorg/bukkit/inventory/ItemStack;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.Vulcan_x:()[I
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnull          87
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          79
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_0       
        //    51: aload_2        
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x1         
        //    57: swap           
        //    58: iconst_0       
        //    59: swap           
        //    60: aastore        
        //    61: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Object;
        //    64: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.writeObject:(ILjava/lang/Object;)V
        //    67: aload           5
        //    69: ifnonnull       91
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload_0        
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: aload_2        
        //    88: putfield        io/github/repooper/packetevents/packetwrappers/play/out/windowitems/WrappedPacketOutWindowItems.heldItem:Lorg/bukkit/inventory/ItemStack;
        //    91: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 6C 07 00 43 04 07 00 44 00 01 07 00 22 03 59 07 00 22 03 43 07 00 22 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     72     75     79     Ljava/lang/RuntimeException;
        //  49     80     83     87     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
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
    
    private Object Vulcan_G(final Object[] array) {
        final long n = WrappedPacketOutWindowItems.b ^ (long)array[0];
        final int[] vulcan_x = Vulcan_x();
        Label_0042: {
            NMSPacket nmsPacket;
            try {
                final Object o;
                nmsPacket = (NMSPacket)(o = this.packet);
                if (vulcan_x == null) {
                    return o;
                }
                if (nmsPacket != null) {
                    break Label_0042;
                }
                return NMSUtils.Vulcan_i(new Object[] { this.heldItem });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (nmsPacket != null) {
                    return this.readObject(0, NMSUtils.nmsItemStackClass);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return NMSUtils.Vulcan_i(new Object[] { this.heldItem });
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutWindowItems.b ^ 0x5FFE83A5EE6EL;
        final long l = n ^ 0x6994D9935AFDL;
        final long i = n ^ 0x365DCAC5BA2DL;
        final long j = n ^ 0x2DFE78845F9AL;
        final long k = n ^ 0x7DD67112C14BL;
        final long m = n ^ 0x7B82A777B887L;
        final int[] vulcan_x = Vulcan_x();
        boolean v_1_17_1 = false;
        Label_0226: {
            Label_0223: {
                try {
                    v_1_17_1 = WrappedPacketOutWindowItems.v_1_17_1;
                    if (vulcan_x == null) {
                        break Label_0226;
                    }
                    if (!v_1_17_1) {
                        break Label_0223;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                final Object o = WrappedPacketOutWindowItems.packetConstructor.newInstance(this.Vulcan_J(new Object[] { i }), this.stateID, WrappedPacketOutWindowItems.nonNullListInstance, this.Vulcan_G(new Object[] { l }));
                new WrappedPacketOutWindowItems(new NMSPacket(o)).Vulcan_x(new Object[] { j, this.Vulcan_n(new Object[] { k }) });
                if (vulcan_x != null) {
                    return o;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            final boolean v_1_17 = WrappedPacketOutWindowItems.v_1_17;
        }
        if (v_1_17_1) {
            final Object o = WrappedPacketOutWindowItems.packetConstructor.newInstance(this.Vulcan_J(new Object[] { i }), WrappedPacketOutWindowItems.nonNullListInstance);
            new WrappedPacketOutWindowItems(new NMSPacket(o)).Vulcan_x(new Object[] { j, this.Vulcan_n(new Object[] { k }) });
            if (vulcan_x != null) {
                return o;
            }
        }
        final Object o = WrappedPacketOutWindowItems.packetConstructor.newInstance(new Object[0]);
        final WrappedPacketOutWindowItems wrappedPacketOutWindowItems = new WrappedPacketOutWindowItems(new NMSPacket(o));
        wrappedPacketOutWindowItems.Vulcan_c(new Object[] { m, this.Vulcan_J(new Object[] { i }) });
        wrappedPacketOutWindowItems.Vulcan_x(new Object[] { j, this.Vulcan_n(new Object[] { k }) });
        return o;
    }
    
    public static void Vulcan_U(final int[] vulcan_J) {
        WrappedPacketOutWindowItems.Vulcan_J = vulcan_J;
    }
    
    public static int[] Vulcan_x() {
        return WrappedPacketOutWindowItems.Vulcan_J;
    }
    
    static {
        b = Vulcan_a.a(2123245670051450286L, 8014040193748680152L, MethodHandles.lookup().lookupClass()).a(170527889538652L);
        if (Vulcan_x() == null) {
            Vulcan_U(new int[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
