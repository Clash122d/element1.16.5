// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entitydestroy;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityDestroy extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static Class INT_COLLECTION_CLASS;
    private static Class INT_LIST_CLASS;
    private static Class INT_ARRAY_LIST_CLASS;
    private static Constructor INT_ARRAY_LIST_CONSTRUCTOR;
    private static Method TO_INT_ARRAY_METHOD;
    private static boolean v_1_17;
    private static boolean v_1_17_1;
    private static Constructor packetConstructor;
    private int[] entityIds;
    private static boolean Vulcan_B;
    private static final long c;
    
    public WrappedPacketOutEntityDestroy(final NMSPacket nmsPacket) {
        super(nmsPacket);
        this.entityIds = new int[0];
    }
    
    @Deprecated
    public WrappedPacketOutEntityDestroy(final int[] entityIds) {
        this.entityIds = new int[0];
        this.entityIds = entityIds;
    }
    
    public WrappedPacketOutEntityDestroy(final int i) {
        final long l = WrappedPacketOutEntityDestroy.c ^ 0x5140E565DD37L ^ 0x47610BD6C0FDL;
        this.entityIds = new int[0];
        this.Vulcan_p(new Object[] { i, l });
    }
    
    public WrappedPacketOutEntityDestroy(final Entity entity) {
        final long n = WrappedPacketOutEntityDestroy.c ^ 0x19C4CFB0B01CL ^ 0x60373A049A77L;
        final int n2 = (int)(n >>> 32);
        final long n3 = n << 32 >>> 32;
        this.entityIds = new int[0];
        this.Vulcan_W(entity, n2, n3);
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_T:()Z
        //    15: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    18: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    21: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    24: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //    27: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    30: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    33: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.equals:(Ljava/lang/Object;)Z
        //    36: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //    39: istore          4
        //    41: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //    44: lload_2        
        //    45: lconst_0       
        //    46: lcmp           
        //    47: iflt            225
        //    50: iload           4
        //    52: ifne            225
        //    55: ifeq            222
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_COLLECTION_CLASS:Ljava/lang/Class;
        //    68: iload           4
        //    70: lload_2        
        //    71: lconst_0       
        //    72: lcmp           
        //    73: ifle            151
        //    76: ifne            150
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: ifnonnull       222
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: ldc             "it.unimi.dsi.fastutil.ints.IntCollection"
        //    98: iconst_1       
        //    99: anewarray       Ljava/lang/Object;
        //   102: dup_x1         
        //   103: swap           
        //   104: iconst_0       
        //   105: swap           
        //   106: aastore        
        //   107: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   110: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_COLLECTION_CLASS:Ljava/lang/Class;
        //   113: ldc             "it.unimi.dsi.fastutil.ints.IntList"
        //   115: iconst_1       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_0       
        //   122: swap           
        //   123: aastore        
        //   124: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   127: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_LIST_CLASS:Ljava/lang/Class;
        //   130: ldc             "it.unimi.dsi.fastutil.ints.IntArrayList"
        //   132: iconst_1       
        //   133: anewarray       Ljava/lang/Object;
        //   136: dup_x1         
        //   137: swap           
        //   138: iconst_0       
        //   139: swap           
        //   140: aastore        
        //   141: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   144: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CLASS:Ljava/lang/Class;
        //   147: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CLASS:Ljava/lang/Class;
        //   150: iconst_1       
        //   151: anewarray       Ljava/lang/Class;
        //   154: dup            
        //   155: iconst_0       
        //   156: ldc             [I.class
        //   158: aastore        
        //   159: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   162: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CONSTRUCTOR:Ljava/lang/reflect/Constructor;
        //   165: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CONSTRUCTOR:Ljava/lang/reflect/Constructor;
        //   168: iconst_1       
        //   169: invokevirtual   java/lang/reflect/Constructor.setAccessible:(Z)V
        //   172: goto            182
        //   175: astore          5
        //   177: aload           5
        //   179: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   182: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_COLLECTION_CLASS:Ljava/lang/Class;
        //   185: ldc             "toIntArray"
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Class;
        //   191: swap           
        //   192: dup_x2         
        //   193: pop            
        //   194: dup2_x1        
        //   195: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //   198: swap           
        //   199: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   202: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.TO_INT_ARRAY_METHOD:Ljava/lang/reflect/Method;
        //   205: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.TO_INT_ARRAY_METHOD:Ljava/lang/reflect/Method;
        //   208: iconst_1       
        //   209: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //   212: goto            222
        //   215: astore          5
        //   217: aload           5
        //   219: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   222: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   225: lload_2        
        //   226: lconst_0       
        //   227: lcmp           
        //   228: ifle            255
        //   231: ifeq            265
        //   234: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_DESTROY:Ljava/lang/Class;
        //   237: iconst_1       
        //   238: anewarray       Ljava/lang/Class;
        //   241: dup            
        //   242: iconst_0       
        //   243: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   246: aastore        
        //   247: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   250: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packetConstructor:Ljava/lang/reflect/Constructor;
        //   253: iload           4
        //   255: ifeq            290
        //   258: goto            265
        //   261: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_DESTROY:Ljava/lang/Class;
        //   268: iconst_1       
        //   269: anewarray       Ljava/lang/Class;
        //   272: dup            
        //   273: iconst_0       
        //   274: ldc             [I.class
        //   276: aastore        
        //   277: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   280: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packetConstructor:Ljava/lang/reflect/Constructor;
        //   283: goto            290
        //   286: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   289: athrow         
        //   290: goto            300
        //   293: astore          5
        //   295: aload           5
        //   297: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   300: return         
        //    StackMapTable: 00 14 FF 00 3D 00 04 07 00 02 07 00 67 04 01 00 01 07 00 47 03 50 07 00 47 43 07 00 6F 45 07 00 47 03 75 07 00 6F FF 00 00 00 04 07 00 02 07 00 67 04 01 00 02 07 00 6F 01 57 07 00 47 06 60 07 00 47 06 42 01 5D 01 45 07 00 47 03 54 07 00 47 03 42 07 00 47 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  65     89     92     96     Ljava/lang/NoSuchMethodException;
        //  55     79     82     86     Ljava/lang/NoSuchMethodException;
        //  41     58     61     65     Ljava/lang/NoSuchMethodException;
        //  147    172    175    182    Ljava/lang/NoSuchMethodException;
        //  182    212    215    222    Ljava/lang/NoSuchMethodException;
        //  234    283    286    290    Ljava/lang/NoSuchMethodException;
        //  225    258    261    265    Ljava/lang/NoSuchMethodException;
        //  222    290    293    300    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0065:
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
    public int Vulcan_M(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_H:()Z
        //    15: istore          4
        //    17: aload_0        
        //    18: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //    21: iload           4
        //    23: lload_2        
        //    24: lconst_0       
        //    25: lcmp           
        //    26: ifle            33
        //    29: ifeq            112
        //    32: iconst_m1      
        //    33: if_icmpne       102
        //    36: goto            43
        //    39: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    42: athrow         
        //    43: aload_0        
        //    44: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //    47: arraylength    
        //    48: iload           4
        //    50: lload_2        
        //    51: lconst_0       
        //    52: lcmp           
        //    53: iflt            114
        //    56: ifeq            112
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: lload_2        
        //    67: lconst_0       
        //    68: lcmp           
        //    69: ifle            105
        //    72: ifgt            102
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: lload_2        
        //    83: lconst_0       
        //    84: lcmp           
        //    85: iflt            143
        //    88: aload_0        
        //    89: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    92: ifnonnull       143
        //    95: goto            102
        //    98: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: iload           4
        //   114: ifeq            142
        //   117: ifeq            136
        //   120: goto            127
        //   123: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: aload_0        
        //   128: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //   131: ireturn        
        //   132: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: aload_0        
        //   137: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   140: iconst_0       
        //   141: iaload         
        //   142: ireturn        
        //   143: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //   146: iload           4
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            221
        //   154: ifeq            219
        //   157: ifeq            216
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: aload_0        
        //   168: iconst_0       
        //   169: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_LIST_CLASS:Ljava/lang/Class;
        //   172: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   175: astore          5
        //   177: aload_0        
        //   178: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.TO_INT_ARRAY_METHOD:Ljava/lang/reflect/Method;
        //   181: aload           5
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   190: checkcast       [I
        //   193: checkcast       [I
        //   196: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   199: goto            209
        //   202: astore          6
        //   204: aload           6
        //   206: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   209: aload_0        
        //   210: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   213: iconst_0       
        //   214: iaload         
        //   215: ireturn        
        //   216: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   219: iload           4
        //   221: ifeq            264
        //   224: ifeq            249
        //   227: goto            234
        //   230: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   233: athrow         
        //   234: aload_0        
        //   235: aload_0        
        //   236: iconst_0       
        //   237: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.readInt:(I)I
        //   240: dup_x1         
        //   241: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //   244: ireturn        
        //   245: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   248: athrow         
        //   249: aload_0        
        //   250: aload_0        
        //   251: iconst_0       
        //   252: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.readIntArray:(I)[I
        //   255: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   258: aload_0        
        //   259: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   262: iconst_0       
        //   263: iaload         
        //   264: ireturn        
        //    StackMapTable: 00 1F FF 00 21 00 04 07 00 02 07 00 67 04 01 00 02 01 01 45 07 00 AE 03 52 07 00 AE 43 01 4B 07 00 AE 03 4F 07 00 AE 03 42 01 42 07 00 AE 43 01 FF 00 01 00 04 07 00 02 07 00 67 04 01 00 02 01 01 48 07 00 AE 03 44 07 00 AE 03 45 01 00 53 07 00 AE 03 FF 00 22 00 05 07 00 02 07 00 67 04 01 07 00 2C 00 01 07 00 C5 06 FA 00 06 42 01 FF 00 01 00 04 07 00 02 07 00 67 04 01 00 02 01 01 48 07 00 AE 03 4A 07 00 AE 03 4E 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  143    160    163    167    Ljava/lang/IllegalAccessException;
        //  117    132    132    136    Ljava/lang/IllegalAccessException;
        //  112    120    123    127    Ljava/lang/IllegalAccessException;
        //  82     105    108    112    Ljava/lang/IllegalAccessException;
        //  66     95     98     102    Ljava/lang/IllegalAccessException;
        //  43     75     78     82     Ljava/lang/IllegalAccessException;
        //  32     59     62     66     Ljava/lang/IllegalAccessException;
        //  17     36     39     43     Ljava/lang/IllegalAccessException;
        //  177    199    202    209    Ljava/lang/IllegalAccessException;
        //  177    199    202    209    Ljava/lang/reflect/InvocationTargetException;
        //  219    227    230    234    Ljava/lang/IllegalAccessException;
        //  224    245    245    249    Ljava/lang/IllegalAccessException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0033:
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
    public void Vulcan_p(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: lload_3        
        //    23: dup2           
        //    24: ldc2_w          86957105581169
        //    27: lxor           
        //    28: lstore          5
        //    30: pop2           
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_H:()Z
        //    34: istore          7
        //    36: aload_0        
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          272
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //    46: iload           7
        //    48: ifeq            148
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            129
        //    64: ifeq            116
        //    67: goto            74
        //    70: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: aload_0        
        //    75: iconst_0       
        //    76: aload_0        
        //    77: iload_2        
        //    78: dup_x1         
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //    82: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.writeInt:(II)V
        //    85: lload_3        
        //    86: lconst_0       
        //    87: lcmp           
        //    88: iflt            337
        //    91: iload           7
        //    93: ifne            332
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   102: athrow         
        //   103: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   106: istore          8
        //   108: iinc            8, 1
        //   111: iload           8
        //   113: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   116: aload_0        
        //   117: iconst_1       
        //   118: newarray        I
        //   120: dup            
        //   121: iconst_0       
        //   122: iload_2        
        //   123: iastore        
        //   124: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   127: iload           7
        //   129: lload_3        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            269
        //   135: ifeq            261
        //   138: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   147: athrow         
        //   148: ifeq            237
        //   151: aconst_null    
        //   152: astore          9
        //   154: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CONSTRUCTOR:Ljava/lang/reflect/Constructor;
        //   157: iconst_1       
        //   158: anewarray       Ljava/lang/Object;
        //   161: dup            
        //   162: iconst_0       
        //   163: aload_0        
        //   164: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   167: aastore        
        //   168: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   171: astore          9
        //   173: goto            183
        //   176: astore          10
        //   178: aload           10
        //   180: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   183: aload_0        
        //   184: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_LIST_CLASS:Ljava/lang/Class;
        //   187: lload           5
        //   189: iconst_0       
        //   190: aload           9
        //   192: iconst_4       
        //   193: anewarray       Ljava/lang/Object;
        //   196: dup_x1         
        //   197: swap           
        //   198: iconst_3       
        //   199: swap           
        //   200: aastore        
        //   201: dup_x1         
        //   202: swap           
        //   203: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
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
        //   223: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_u:([Ljava/lang/Object;)V
        //   226: lload_3        
        //   227: lconst_0       
        //   228: lcmp           
        //   229: ifle            337
        //   232: iload           7
        //   234: ifne            332
        //   237: aload_0        
        //   238: iconst_0       
        //   239: iconst_1       
        //   240: newarray        I
        //   242: dup            
        //   243: iconst_0       
        //   244: aload_0        
        //   245: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   248: iconst_0       
        //   249: iaload         
        //   250: iastore        
        //   251: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.writeIntArray:(I[I)V
        //   254: goto            261
        //   257: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   260: athrow         
        //   261: lload_3        
        //   262: lconst_0       
        //   263: lcmp           
        //   264: ifle            337
        //   267: iload           7
        //   269: ifne            332
        //   272: lload_3        
        //   273: lconst_0       
        //   274: lcmp           
        //   275: iflt            325
        //   278: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   281: ifeq            314
        //   284: goto            291
        //   287: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   290: athrow         
        //   291: aload_0        
        //   292: iload_2        
        //   293: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //   296: lload_3        
        //   297: lconst_0       
        //   298: lcmp           
        //   299: iflt            337
        //   302: iload           7
        //   304: ifne            332
        //   307: goto            314
        //   310: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   313: athrow         
        //   314: aload_0        
        //   315: iconst_1       
        //   316: newarray        I
        //   318: dup            
        //   319: iconst_0       
        //   320: iload_2        
        //   321: iastore        
        //   322: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   325: goto            332
        //   328: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   331: athrow         
        //   332: aload_0        
        //   333: aconst_null    
        //   334: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entity:Lorg/bukkit/entity/Entity;
        //   337: return         
        //    StackMapTable: 00 19 FF 00 36 00 06 07 00 02 07 00 67 01 04 04 01 00 01 07 00 D0 43 01 4B 07 00 D0 03 58 07 00 D0 03 0C 4C 01 4E 07 00 D0 43 01 FF 00 1B 00 08 07 00 02 07 00 67 01 04 04 01 00 07 00 2C 00 01 07 00 C5 06 F9 00 35 53 07 00 D0 03 47 01 02 4E 07 00 D0 03 52 07 00 D0 03 0A 42 07 00 D0 03 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  116    141    144    148    Ljava/lang/InstantiationException;
        //  58     96     99     103    Ljava/lang/InstantiationException;
        //  43     67     70     74     Ljava/lang/InstantiationException;
        //  36     51     54     58     Ljava/lang/InstantiationException;
        //  154    173    176    183    Ljava/lang/InstantiationException;
        //  154    173    176    183    Ljava/lang/IllegalAccessException;
        //  154    173    176    183    Ljava/lang/reflect/InvocationTargetException;
        //  183    254    257    261    Ljava/lang/InstantiationException;
        //  261    284    287    291    Ljava/lang/InstantiationException;
        //  272    307    310    314    Ljava/lang/InstantiationException;
        //  291    325    328    332    Ljava/lang/InstantiationException;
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
    
    public int[] Vulcan_Y(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          102518286914972
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_T:()Z
        //    30: istore          6
        //    32: aload_0        
        //    33: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    36: ifnull          144
        //    39: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //    42: iload           6
        //    44: ifne            97
        //    47: goto            54
        //    50: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    53: athrow         
        //    54: ifeq            94
        //    57: goto            64
        //    60: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    63: athrow         
        //    64: iconst_1       
        //    65: newarray        I
        //    67: dup            
        //    68: iconst_0       
        //    69: aload_0        
        //    70: lload           4
        //    72: iconst_1       
        //    73: anewarray       Ljava/lang/Object;
        //    76: dup_x2         
        //    77: dup_x2         
        //    78: pop            
        //    79: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    82: iconst_0       
        //    83: swap           
        //    84: aastore        
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_M:([Ljava/lang/Object;)I
        //    88: iastore        
        //    89: areturn        
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //    97: ifeq            138
        //   100: aload_0        
        //   101: iconst_0       
        //   102: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_LIST_CLASS:Ljava/lang/Class;
        //   105: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   108: astore          7
        //   110: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.TO_INT_ARRAY_METHOD:Ljava/lang/reflect/Method;
        //   113: aload           7
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   122: checkcast       [I
        //   125: checkcast       [I
        //   128: areturn        
        //   129: astore          8
        //   131: aload           8
        //   133: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   136: aconst_null    
        //   137: areturn        
        //   138: aload_0        
        //   139: iconst_0       
        //   140: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.readIntArray:(I)[I
        //   143: areturn        
        //   144: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   147: iload           6
        //   149: ifne            163
        //   152: ifeq            173
        //   155: goto            162
        //   158: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   161: athrow         
        //   162: iconst_1       
        //   163: newarray        I
        //   165: dup            
        //   166: iconst_0       
        //   167: aload_0        
        //   168: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //   171: iastore        
        //   172: areturn        
        //   173: aload_0        
        //   174: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   177: areturn        
        //    StackMapTable: 00 0E FF 00 32 00 05 07 00 02 07 00 67 04 04 01 00 01 07 00 AE 43 01 45 07 00 AE 03 59 07 00 AE 03 42 01 FF 00 1F 00 06 07 00 02 07 00 67 04 04 01 07 00 2C 00 01 07 00 C5 FA 00 08 05 4D 07 00 AE 03 40 01 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  54     90     90     94     Ljava/lang/IllegalAccessException;
        //  39     57     60     64     Ljava/lang/IllegalAccessException;
        //  32     47     50     54     Ljava/lang/IllegalAccessException;
        //  110    128    129    138    Ljava/lang/IllegalAccessException;
        //  110    128    129    138    Ljava/lang/reflect/InvocationTargetException;
        //  144    155    158    162    Ljava/lang/IllegalAccessException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0054:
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
    
    public void Vulcan_D(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          139382863891190
        //    30: lxor           
        //    31: lstore          5
        //    33: dup2           
        //    34: ldc2_w          54781728294535
        //    37: lxor           
        //    38: lstore          7
        //    40: pop2           
        //    41: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_H:()Z
        //    44: istore          9
        //    46: aload_0        
        //    47: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    50: ifnull          240
        //    53: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //    56: iload           9
        //    58: ifeq            136
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: lload_3        
        //    69: lconst_0       
        //    70: lcmp           
        //    71: ifle            129
        //    74: ifeq            126
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: aload_0        
        //    85: aload_2        
        //    86: iconst_0       
        //    87: iaload         
        //    88: lload           7
        //    90: iconst_2       
        //    91: anewarray       Ljava/lang/Object;
        //    94: dup_x2         
        //    95: dup_x2         
        //    96: pop            
        //    97: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   100: iconst_1       
        //   101: swap           
        //   102: aastore        
        //   103: dup_x1         
        //   104: swap           
        //   105: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_p:([Ljava/lang/Object;)V
        //   114: iload           9
        //   116: ifne            290
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17_1:Z
        //   129: goto            136
        //   132: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: ifeq            222
        //   139: aconst_null    
        //   140: astore          10
        //   142: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_ARRAY_LIST_CONSTRUCTOR:Ljava/lang/reflect/Constructor;
        //   145: iconst_1       
        //   146: anewarray       Ljava/lang/Object;
        //   149: dup            
        //   150: iconst_0       
        //   151: aload_2        
        //   152: aastore        
        //   153: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   156: astore          10
        //   158: goto            168
        //   161: astore          11
        //   163: aload           11
        //   165: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   168: aload_0        
        //   169: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.INT_LIST_CLASS:Ljava/lang/Class;
        //   172: lload           5
        //   174: iconst_0       
        //   175: aload           10
        //   177: iconst_4       
        //   178: anewarray       Ljava/lang/Object;
        //   181: dup_x1         
        //   182: swap           
        //   183: iconst_3       
        //   184: swap           
        //   185: aastore        
        //   186: dup_x1         
        //   187: swap           
        //   188: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   191: iconst_2       
        //   192: swap           
        //   193: aastore        
        //   194: dup_x2         
        //   195: dup_x2         
        //   196: pop            
        //   197: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   200: iconst_1       
        //   201: swap           
        //   202: aastore        
        //   203: dup_x1         
        //   204: swap           
        //   205: iconst_0       
        //   206: swap           
        //   207: aastore        
        //   208: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.Vulcan_u:([Ljava/lang/Object;)V
        //   211: iload           9
        //   213: lload_3        
        //   214: lconst_0       
        //   215: lcmp           
        //   216: ifle            230
        //   219: ifne            290
        //   222: aload_0        
        //   223: iconst_0       
        //   224: aload_2        
        //   225: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.writeIntArray:(I[I)V
        //   228: iload           9
        //   230: ifne            290
        //   233: goto            240
        //   236: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   239: athrow         
        //   240: lload_3        
        //   241: lconst_0       
        //   242: lcmp           
        //   243: ifle            283
        //   246: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.v_1_17:Z
        //   249: ifeq            278
        //   252: goto            259
        //   255: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   258: athrow         
        //   259: aload_0        
        //   260: aload_2        
        //   261: iconst_0       
        //   262: iaload         
        //   263: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityID:I
        //   266: iload           9
        //   268: ifne            290
        //   271: goto            278
        //   274: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   277: athrow         
        //   278: aload_0        
        //   279: aload_2        
        //   280: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.entityIds:[I
        //   283: goto            290
        //   286: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitydestroy/WrappedPacketOutEntityDestroy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   289: athrow         
        //   290: return         
        //    StackMapTable: 00 16 FF 00 40 00 07 07 00 02 07 00 67 07 00 80 04 04 04 01 00 01 07 00 D0 43 01 4B 07 00 D0 03 65 07 00 D0 03 42 01 42 07 00 D0 43 01 FF 00 18 00 08 07 00 02 07 00 67 07 00 80 04 04 04 01 07 00 2C 00 01 07 00 C5 06 FA 00 35 47 01 45 07 00 D0 03 4E 07 00 D0 03 4E 07 00 D0 03 04 42 07 00 D0 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  84     129    132    136    Ljava/lang/InstantiationException;
        //  68     119    122    126    Ljava/lang/InstantiationException;
        //  53     77     80     84     Ljava/lang/InstantiationException;
        //  46     61     64     68     Ljava/lang/InstantiationException;
        //  142    158    161    168    Ljava/lang/InstantiationException;
        //  142    158    161    168    Ljava/lang/IllegalAccessException;
        //  142    158    161    168    Ljava/lang/reflect/InvocationTargetException;
        //  168    233    236    240    Ljava/lang/InstantiationException;
        //  222    252    255    259    Ljava/lang/InstantiationException;
        //  240    271    274    278    Ljava/lang/InstantiationException;
        //  259    283    286    290    Ljava/lang/InstantiationException;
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntityDestroy.c ^ 0x3E01A8629F0AL;
        final long l = n ^ 0x42E6DDD11BD0L;
        final long i = n ^ 0x3F3F710B62B1L;
        final boolean vulcan_H = Vulcan_H();
        try {
            if (WrappedPacketOutEntityDestroy.v_1_17) {
                return WrappedPacketOutEntityDestroy.packetConstructor.newInstance(this.Vulcan_M(new Object[] { l }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        Object instance = null;
        boolean b2 = false;
        Label_0132: {
            Label_0123: {
                try {
                    instance = WrappedPacketOutEntityDestroy.packetConstructor.newInstance(this.Vulcan_Y(new Object[] { i }));
                    if (AbstractCheck.Vulcan_K() == 0) {
                        return instance;
                    }
                    final boolean b = vulcan_H;
                    if (b) {
                        break Label_0123;
                    }
                    break Label_0123;
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
                try {
                    final boolean b = vulcan_H;
                    if (b) {
                        b2 = false;
                        break Label_0132;
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            b2 = true;
        }
        Vulcan_s(b2);
        return instance;
    }
    
    public static void Vulcan_s(final boolean vulcan_B) {
        WrappedPacketOutEntityDestroy.Vulcan_B = vulcan_B;
    }
    
    public static boolean Vulcan_H() {
        return WrappedPacketOutEntityDestroy.Vulcan_B;
    }
    
    public static boolean Vulcan_T() {
        final boolean vulcan_H = Vulcan_H();
        try {
            if (!vulcan_H) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
        return false;
    }
    
    static {
        c = Vulcan_a.a(-2683609319960508125L, -2218311286312136608L, MethodHandles.lookup().lookupClass()).a(29033418533698L);
        if (!Vulcan_H()) {
            Vulcan_s(true);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
