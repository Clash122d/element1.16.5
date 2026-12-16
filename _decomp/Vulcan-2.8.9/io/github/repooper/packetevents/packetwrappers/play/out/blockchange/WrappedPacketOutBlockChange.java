// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.blockchange;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.Location;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.Material;
import org.bukkit.World;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutBlockChange extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_7_10;
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static Method getNMSBlockMethodCache;
    private static Method getNMSWorldTypeMethodCache;
    private Vector3i blockPos;
    private World world;
    private Material blockType;
    private static int[] Vulcan_a;
    private static final long b;
    
    public WrappedPacketOutBlockChange(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutBlockChange(final World world, final Vector3i blockPos) {
        this.blockPos = blockPos;
        this.world = world;
    }
    
    public WrappedPacketOutBlockChange(final Location location) {
        final long n = WrappedPacketOutBlockChange.b ^ 0x6E754A235DBDL;
        Vulcan_l();
        try {
            this.blockPos = new Vector3i(location);
            this.world = location.getWorld();
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_p(new int[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketOutBlockChange(final World world, final Vector3i vector3i, final Material blockType) {
        this(world, vector3i);
        this.blockType = blockType;
    }
    
    public WrappedPacketOutBlockChange(final Location location, final Material blockType) {
        this(location);
        this.blockType = blockType;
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          100382605617734
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          137545061329712
        //    24: lxor           
        //    25: lstore          6
        //    27: pop2           
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_l:()[I
        //    31: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //    34: ldc             "getBlock"
        //    36: iconst_0       
        //    37: lload           6
        //    39: iconst_4       
        //    40: anewarray       Ljava/lang/Object;
        //    43: dup_x2         
        //    44: dup_x2         
        //    45: pop            
        //    46: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    49: iconst_3       
        //    50: swap           
        //    51: aastore        
        //    52: dup_x1         
        //    53: swap           
        //    54: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    57: iconst_2       
        //    58: swap           
        //    59: aastore        
        //    60: dup_x1         
        //    61: swap           
        //    62: iconst_1       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x1         
        //    66: swap           
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //    73: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSBlockMethodCache:Ljava/lang/reflect/Method;
        //    76: astore          8
        //    78: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSBlockMethodCache:Ljava/lang/reflect/Method;
        //    81: aload           8
        //    83: ifnull          215
        //    86: ifnonnull       149
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //    99: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   102: astore          9
        //   104: lload           4
        //   106: aload           9
        //   108: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //   111: iconst_0       
        //   112: iconst_4       
        //   113: anewarray       Ljava/lang/Object;
        //   116: dup_x1         
        //   117: swap           
        //   118: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   121: iconst_3       
        //   122: swap           
        //   123: aastore        
        //   124: dup_x1         
        //   125: swap           
        //   126: iconst_2       
        //   127: swap           
        //   128: aastore        
        //   129: dup_x1         
        //   130: swap           
        //   131: iconst_1       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   146: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSBlockMethodCache:Ljava/lang/reflect/Method;
        //   149: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //   152: ldc             "getType"
        //   154: iconst_0       
        //   155: lload           6
        //   157: iconst_4       
        //   158: anewarray       Ljava/lang/Object;
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   167: iconst_3       
        //   168: swap           
        //   169: aastore        
        //   170: dup_x1         
        //   171: swap           
        //   172: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   175: iconst_2       
        //   176: swap           
        //   177: aastore        
        //   178: dup_x1         
        //   179: swap           
        //   180: iconst_1       
        //   181: swap           
        //   182: aastore        
        //   183: dup_x1         
        //   184: swap           
        //   185: iconst_0       
        //   186: swap           
        //   187: aastore        
        //   188: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   191: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSWorldTypeMethodCache:Ljava/lang/reflect/Method;
        //   194: lload_2        
        //   195: lconst_0       
        //   196: lcmp           
        //   197: iflt            300
        //   200: aload           8
        //   202: ifnull          300
        //   205: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSWorldTypeMethodCache:Ljava/lang/reflect/Method;
        //   208: goto            215
        //   211: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   214: athrow         
        //   215: lload_2        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: iflt            266
        //   221: ifnonnull       276
        //   224: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //   227: ldc             "getBlockStateIfLoaded"
        //   229: iconst_0       
        //   230: lload           6
        //   232: iconst_4       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x2         
        //   237: dup_x2         
        //   238: pop            
        //   239: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   242: iconst_3       
        //   243: swap           
        //   244: aastore        
        //   245: dup_x1         
        //   246: swap           
        //   247: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   250: iconst_2       
        //   251: swap           
        //   252: aastore        
        //   253: dup_x1         
        //   254: swap           
        //   255: iconst_1       
        //   256: swap           
        //   257: aastore        
        //   258: dup_x1         
        //   259: swap           
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   266: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSWorldTypeMethodCache:Ljava/lang/reflect/Method;
        //   269: goto            276
        //   272: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   275: athrow         
        //   276: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   279: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   282: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   285: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_7_10:Z
        //   288: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   291: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   294: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   297: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_17:Z
        //   300: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_17:Z
        //   303: lload_2        
        //   304: lconst_0       
        //   305: lcmp           
        //   306: ifle            378
        //   309: aload           8
        //   311: ifnull          378
        //   314: ifeq            368
        //   317: goto            324
        //   320: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   323: athrow         
        //   324: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_CHANGE:Ljava/lang/Class;
        //   327: iconst_2       
        //   328: anewarray       Ljava/lang/Class;
        //   331: dup            
        //   332: iconst_0       
        //   333: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //   336: aastore        
        //   337: dup            
        //   338: iconst_1       
        //   339: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //   342: aastore        
        //   343: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   346: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   349: goto            470
        //   352: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   355: athrow         
        //   356: astore          9
        //   358: aload           9
        //   360: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   363: aload           8
        //   365: ifnonnull       470
        //   368: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_7_10:Z
        //   371: goto            378
        //   374: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   377: athrow         
        //   378: ifeq            443
        //   381: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_CHANGE:Ljava/lang/Class;
        //   384: iconst_4       
        //   385: anewarray       Ljava/lang/Class;
        //   388: dup            
        //   389: iconst_0       
        //   390: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   393: aastore        
        //   394: dup            
        //   395: iconst_1       
        //   396: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   399: aastore        
        //   400: dup            
        //   401: iconst_2       
        //   402: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   405: aastore        
        //   406: dup            
        //   407: iconst_3       
        //   408: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //   411: aastore        
        //   412: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   415: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   418: goto            470
        //   421: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   424: athrow         
        //   425: astore          9
        //   427: aload           9
        //   429: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   432: lload_2        
        //   433: lconst_0       
        //   434: lcmp           
        //   435: ifle            456
        //   438: aload           8
        //   440: ifnonnull       470
        //   443: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_CHANGE:Ljava/lang/Class;
        //   446: iconst_0       
        //   447: anewarray       Ljava/lang/Class;
        //   450: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   453: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   456: goto            470
        //   459: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   462: athrow         
        //   463: astore          9
        //   465: aload           9
        //   467: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   470: return         
        //    StackMapTable: 00 17 FF 00 5C 00 06 07 00 02 07 00 7A 04 04 04 07 00 45 00 01 07 00 53 03 34 7D 07 00 53 43 07 00 8F 72 07 00 8F 45 07 00 53 03 17 53 07 00 53 03 5B 07 00 28 43 07 00 53 0B 45 07 00 53 43 01 6A 07 00 28 43 07 00 53 11 0C 42 07 00 28 43 07 00 53 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  300    317    320    324    Ljava/lang/NoSuchMethodException;
        //  215    269    272    276    Ljava/lang/NoSuchMethodException;
        //  149    208    211    215    Ljava/lang/NoSuchMethodException;
        //  78     89     92     96     Ljava/lang/NoSuchMethodException;
        //  324    349    356    368    Ljava/lang/NoSuchMethodException;
        //  358    371    374    378    Ljava/lang/NoSuchMethodException;
        //  314    352    352    356    Ljava/lang/RuntimeException;
        //  381    418    425    443    Ljava/lang/NoSuchMethodException;
        //  378    421    421    425    Ljava/lang/RuntimeException;
        //  443    456    463    470    Ljava/lang/NoSuchMethodException;
        //  427    459    459    463    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0324:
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
    
    public Vector3i Vulcan_Z(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          63458417297084
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_l:()[I
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnull          148
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          147
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_7_10:Z
        //    54: aload           6
        //    56: ifnull          88
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: ifeq            118
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    75: athrow         
        //    76: aload_0        
        //    77: iconst_0       
        //    78: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.readInt:(I)I
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: istore          7
        //    90: aload_0        
        //    91: iconst_1       
        //    92: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.readInt:(I)I
        //    95: istore          8
        //    97: aload_0        
        //    98: iconst_2       
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.readInt:(I)I
        //   102: istore          9
        //   104: new             Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   107: dup            
        //   108: iload           7
        //   110: iload           8
        //   112: iload           9
        //   114: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3i.<init>:(III)V
        //   117: areturn        
        //   118: aload_0        
        //   119: lload           4
        //   121: iconst_0       
        //   122: iconst_2       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x1         
        //   127: swap           
        //   128: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   131: iconst_1       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_Q:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   146: areturn        
        //   147: aload_0        
        //   148: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.blockPos:Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   151: areturn        
        //    StackMapTable: 00 0B FF 00 2F 00 05 07 00 02 07 00 7A 04 04 07 00 45 00 01 07 00 28 03 4A 07 00 28 43 01 45 07 00 28 03 47 07 00 28 43 01 1D 1C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     44     47     51     Ljava/lang/RuntimeException;
        //  38     59     62     66     Ljava/lang/RuntimeException;
        //  51     69     72     76     Ljava/lang/RuntimeException;
        //  66     81     84     88     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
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
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          139702594512426
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_l:()[I
        //    38: astore          7
        //    40: aload_0        
        //    41: aload           7
        //    43: ifnull          175
        //    46: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    49: ifnull          167
        //    52: goto            59
        //    55: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: lload_2        
        //    60: lconst_0       
        //    61: lcmp           
        //    62: iflt            155
        //    65: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_7_10:Z
        //    68: ifeq            120
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_0       
        //    80: aload           4
        //    82: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.writeInt:(II)V
        //    88: aload_0        
        //    89: iconst_1       
        //    90: aload           4
        //    92: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    95: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.writeInt:(II)V
        //    98: aload_0        
        //    99: iconst_2       
        //   100: aload           4
        //   102: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   105: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.writeInt:(II)V
        //   108: aload           7
        //   110: ifnonnull       180
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: aload_0        
        //   121: lload           5
        //   123: iconst_0       
        //   124: aload           4
        //   126: iconst_3       
        //   127: anewarray       Ljava/lang/Object;
        //   130: dup_x1         
        //   131: swap           
        //   132: iconst_2       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   140: iconst_1       
        //   141: swap           
        //   142: aastore        
        //   143: dup_x2         
        //   144: dup_x2         
        //   145: pop            
        //   146: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_I:([Ljava/lang/Object;)V
        //   155: aload           7
        //   157: ifnonnull       180
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: aload_0        
        //   168: goto            175
        //   171: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   174: athrow         
        //   175: aload           4
        //   177: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.blockPos:Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   180: return         
        //    StackMapTable: 00 0C FF 00 37 00 06 07 00 02 07 00 7A 04 07 00 32 04 07 00 45 00 01 07 00 28 03 4E 07 00 28 03 65 07 00 28 03 22 47 07 00 28 03 43 07 00 28 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     52     55     59     Ljava/lang/RuntimeException;
        //  46     71     74     78     Ljava/lang/RuntimeException;
        //  59     113    116    120    Ljava/lang/RuntimeException;
        //  78     160    163    167    Ljava/lang/RuntimeException;
        //  120    168    171    175    Ljava/lang/RuntimeException;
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
    
    @Deprecated
    public Material Vulcan_b(final Object[] array) {
        return this.Vulcan_a(new Object[] { WrappedPacketOutBlockChange.b ^ (long)array[0] ^ 0x199BCF7358C3L });
    }
    
    @Deprecated
    public void Vulcan_e(final Object[] array) {
        this.Vulcan_s(new Object[] { WrappedPacketOutBlockChange.b ^ (long)array[0] ^ 0x3B08616CA30FL, array[1] });
    }
    
    public Material Vulcan_a(final Object[] array) {
        final long n = WrappedPacketOutBlockChange.b ^ (long)array[0];
        final int[] vulcan_l = Vulcan_l();
        Label_0113: {
            try {
                final WrappedPacketOutBlockChange wrappedPacketOutBlockChange = this;
                if (vulcan_l == null) {
                    return wrappedPacketOutBlockChange.blockType;
                }
                if (this.packet == null) {
                    break Label_0113;
                }
            }
            catch (final IllegalAccessException ex) {
                throw a(ex);
            }
            Object o = null;
            if (WrappedPacketOutBlockChange.v_1_7_10) {
                o = this.readObject(0, NMSUtils.blockClass);
            }
            else {
                final Object object = this.readObject(0, NMSUtils.iBlockDataClass);
                try {
                    o = WrappedPacketOutBlockChange.getNMSBlockMethodCache.invoke(object, new Object[0]);
                }
                catch (final IllegalAccessException | InvocationTargetException ex2) {
                    ((Throwable)ex2).printStackTrace();
                }
            }
            return NMSUtils.Vulcan_D(new Object[] { o });
        }
        final WrappedPacketOutBlockChange wrappedPacketOutBlockChange = this;
        return wrappedPacketOutBlockChange.blockType;
    }
    
    public void Vulcan_s(final Object[] array) {
        final long longValue = (long)array[0];
        final Material blockType = (Material)array[1];
        final long n = WrappedPacketOutBlockChange.b ^ longValue;
        final long n2 = n ^ 0x65D3A1354419L;
        final int[] vulcan_l = Vulcan_l();
        WrappedPacketOutBlockChange wrappedPacketOutBlockChange = null;
        Label_0238: {
            try {
                wrappedPacketOutBlockChange = this;
                if (vulcan_l == null) {
                    break Label_0238;
                }
                if (this.packet == null) {
                    break Label_0238;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Object vulcan_X = NMSUtils.Vulcan_X(new Object[] { blockType });
            Label_0233: {
                Label_0158: {
                    int[] array2 = null;
                    Label_0149: {
                        Label_0097: {
                            try {
                                final int[] array3;
                                array2 = (array3 = vulcan_l);
                                if (n <= 0L) {
                                    break Label_0149;
                                }
                                if (array2 == null) {
                                    break Label_0097;
                                }
                                final boolean b = WrappedPacketOutBlockChange.v_1_7_10;
                                if (b) {
                                    break Label_0097;
                                }
                                break Label_0158;
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                            try {
                                final boolean b = WrappedPacketOutBlockChange.v_1_7_10;
                                if (!b) {
                                    break Label_0158;
                                }
                                this.Vulcan_u(new Object[] { NMSUtils.blockClass, n2, 0, vulcan_X });
                            }
                            catch (final RuntimeException ex3) {
                                throw a(ex3);
                            }
                        }
                        final int[] array4;
                        int[] array3 = array4 = vulcan_l;
                    }
                    if (n < 0L) {
                        break Label_0233;
                    }
                    if (array2 != null) {
                        break Label_0233;
                    }
                }
                this.Vulcan_u(new Object[] { NMSUtils.iBlockDataClass, n2, 0, new WrappedPacket(new NMSPacket(vulcan_X), NMSUtils.blockClass).readObject(0, NMSUtils.iBlockDataClass) });
                try {
                    final int[] array3 = vulcan_l;
                    if (array3 != null) {
                        return;
                    }
                    wrappedPacketOutBlockChange = this;
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
        }
        wrappedPacketOutBlockChange.blockType = blockType;
    }
    
    @Override
    public Object asNMSPacket() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          5553515675769
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          5868004244316
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          50440706457495
        //    19: lxor           
        //    20: lstore          5
        //    22: dup2           
        //    23: ldc2_w          27546938308902
        //    26: lxor           
        //    27: lstore          7
        //    29: dup2           
        //    30: ldc2_w          96024764255986
        //    33: lxor           
        //    34: lstore          9
        //    36: dup2           
        //    37: ldc2_w          113481654341297
        //    40: lxor           
        //    41: lstore          11
        //    43: pop2           
        //    44: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_l:()[I
        //    47: aload_0        
        //    48: lload           5
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_Z:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //    66: astore          17
        //    68: astore          13
        //    70: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_17:Z
        //    73: aload           13
        //    75: ifnull          212
        //    78: ifeq            209
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: aload           17
        //    90: iconst_1       
        //    91: anewarray       Ljava/lang/Object;
        //    94: dup_x1         
        //    95: swap           
        //    96: iconst_0       
        //    97: swap           
        //    98: aastore        
        //    99: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //   102: astore          18
        //   104: aload_0        
        //   105: lload           9
        //   107: iconst_1       
        //   108: anewarray       Ljava/lang/Object;
        //   111: dup_x2         
        //   112: dup_x2         
        //   113: pop            
        //   114: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   117: iconst_0       
        //   118: swap           
        //   119: aastore        
        //   120: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_a:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   123: iconst_1       
        //   124: anewarray       Ljava/lang/Object;
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_X:([Ljava/lang/Object;)Ljava/lang/Object;
        //   135: astore          19
        //   137: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   140: dup            
        //   141: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   144: dup            
        //   145: aload           19
        //   147: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   150: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //   153: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;Ljava/lang/Class;)V
        //   156: astore          20
        //   158: aload           20
        //   160: iconst_0       
        //   161: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //   164: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   167: astore          21
        //   169: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   172: iconst_2       
        //   173: anewarray       Ljava/lang/Object;
        //   176: dup            
        //   177: iconst_0       
        //   178: aload           18
        //   180: aastore        
        //   181: dup            
        //   182: iconst_1       
        //   183: aload           21
        //   185: aastore        
        //   186: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   189: astore          15
        //   191: aload           13
        //   193: ifnonnull       603
        //   196: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   199: istore          14
        //   201: iinc            14, 1
        //   204: iload           14
        //   206: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   209: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.v_1_7_10:Z
        //   212: ifeq            366
        //   215: aload_0        
        //   216: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.world:Lorg/bukkit/World;
        //   219: iconst_1       
        //   220: anewarray       Ljava/lang/Object;
        //   223: dup_x1         
        //   224: swap           
        //   225: iconst_0       
        //   226: swap           
        //   227: aastore        
        //   228: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/Object;
        //   231: astore          18
        //   233: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   236: iconst_4       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup            
        //   241: iconst_0       
        //   242: aload           17
        //   244: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //   247: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   250: aastore        
        //   251: dup            
        //   252: iconst_1       
        //   253: aload           17
        //   255: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //   258: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   261: aastore        
        //   262: dup            
        //   263: iconst_2       
        //   264: aload           17
        //   266: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   269: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   272: aastore        
        //   273: dup            
        //   274: iconst_3       
        //   275: aload           18
        //   277: aastore        
        //   278: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   281: astore          15
        //   283: new             Lio/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange;
        //   286: dup            
        //   287: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   290: dup            
        //   291: aload           15
        //   293: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   296: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   299: astore          16
        //   301: aload_0        
        //   302: lload           9
        //   304: iconst_1       
        //   305: anewarray       Ljava/lang/Object;
        //   308: dup_x2         
        //   309: dup_x2         
        //   310: pop            
        //   311: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_a:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   320: astore          19
        //   322: aload           19
        //   324: ifnull          361
        //   327: aload           16
        //   329: lload           7
        //   331: aload           19
        //   333: iconst_2       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x1         
        //   338: swap           
        //   339: iconst_1       
        //   340: swap           
        //   341: aastore        
        //   342: dup_x2         
        //   343: dup_x2         
        //   344: pop            
        //   345: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   348: iconst_0       
        //   349: swap           
        //   350: aastore        
        //   351: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_s:([Ljava/lang/Object;)V
        //   354: goto            361
        //   357: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   360: athrow         
        //   361: aload           13
        //   363: ifnonnull       603
        //   366: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.packetConstructor:Ljava/lang/reflect/Constructor;
        //   369: iconst_0       
        //   370: anewarray       Ljava/lang/Object;
        //   373: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   376: astore          15
        //   378: new             Lio/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange;
        //   381: dup            
        //   382: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   385: dup            
        //   386: aload           15
        //   388: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   391: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   394: astore          16
        //   396: aload_0        
        //   397: lload           9
        //   399: iconst_1       
        //   400: anewarray       Ljava/lang/Object;
        //   403: dup_x2         
        //   404: dup_x2         
        //   405: pop            
        //   406: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   409: iconst_0       
        //   410: swap           
        //   411: aastore        
        //   412: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_a:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   415: astore          18
        //   417: aload           18
        //   419: aload           13
        //   421: ifnull          494
        //   424: ifnull          473
        //   427: goto            434
        //   430: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   433: athrow         
        //   434: aload           16
        //   436: lload           7
        //   438: aload           18
        //   440: iconst_2       
        //   441: anewarray       Ljava/lang/Object;
        //   444: dup_x1         
        //   445: swap           
        //   446: iconst_1       
        //   447: swap           
        //   448: aastore        
        //   449: dup_x2         
        //   450: dup_x2         
        //   451: pop            
        //   452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   455: iconst_0       
        //   456: swap           
        //   457: aastore        
        //   458: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_s:([Ljava/lang/Object;)V
        //   461: aload           13
        //   463: ifnonnull       577
        //   466: goto            473
        //   469: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   472: athrow         
        //   473: aload           17
        //   475: iconst_1       
        //   476: anewarray       Ljava/lang/Object;
        //   479: dup_x1         
        //   480: swap           
        //   481: iconst_0       
        //   482: swap           
        //   483: aastore        
        //   484: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //   487: goto            494
        //   490: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   493: athrow         
        //   494: astore          19
        //   496: aload_0        
        //   497: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.world:Lorg/bukkit/World;
        //   500: iconst_1       
        //   501: anewarray       Ljava/lang/Object;
        //   504: dup_x1         
        //   505: swap           
        //   506: iconst_0       
        //   507: swap           
        //   508: aastore        
        //   509: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/Object;
        //   512: astore          20
        //   514: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.getNMSWorldTypeMethodCache:Ljava/lang/reflect/Method;
        //   517: aload           20
        //   519: iconst_1       
        //   520: anewarray       Ljava/lang/Object;
        //   523: dup            
        //   524: iconst_0       
        //   525: aload           19
        //   527: aastore        
        //   528: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   531: astore          21
        //   533: aload           16
        //   535: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //   538: lload           11
        //   540: iconst_0       
        //   541: aload           21
        //   543: iconst_4       
        //   544: anewarray       Ljava/lang/Object;
        //   547: dup_x1         
        //   548: swap           
        //   549: iconst_3       
        //   550: swap           
        //   551: aastore        
        //   552: dup_x1         
        //   553: swap           
        //   554: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   557: iconst_2       
        //   558: swap           
        //   559: aastore        
        //   560: dup_x2         
        //   561: dup_x2         
        //   562: pop            
        //   563: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   566: iconst_1       
        //   567: swap           
        //   568: aastore        
        //   569: dup_x1         
        //   570: swap           
        //   571: iconst_0       
        //   572: swap           
        //   573: aastore        
        //   574: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_u:([Ljava/lang/Object;)V
        //   577: aload           16
        //   579: aload           17
        //   581: lload_3        
        //   582: iconst_2       
        //   583: anewarray       Ljava/lang/Object;
        //   586: dup_x2         
        //   587: dup_x2         
        //   588: pop            
        //   589: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   592: iconst_1       
        //   593: swap           
        //   594: aastore        
        //   595: dup_x1         
        //   596: swap           
        //   597: iconst_0       
        //   598: swap           
        //   599: aastore        
        //   600: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockchange/WrappedPacketOutBlockChange.Vulcan_N:([Ljava/lang/Object;)V
        //   603: aload           15
        //   605: areturn        
        //    StackMapTable: 00 0F FF 00 54 00 0C 07 00 02 04 04 04 04 04 04 07 00 45 00 00 00 07 00 32 00 01 07 01 17 03 FB 00 78 42 01 FF 00 90 00 0E 07 00 02 04 04 04 04 04 04 07 00 45 00 07 00 67 07 00 02 07 00 32 07 00 67 07 00 EA 00 01 07 01 17 03 FF 00 04 00 0C 07 00 02 04 04 04 04 04 04 07 00 45 00 00 00 07 00 32 00 00 FF 00 3F 00 0D 07 00 02 04 04 04 04 04 04 07 00 45 00 07 00 67 07 00 02 07 00 32 07 00 EA 00 01 07 01 17 03 62 07 01 17 03 50 07 01 17 43 07 00 67 FB 00 52 FF 00 19 00 0D 07 00 02 04 04 04 04 04 04 07 00 45 00 07 00 67 00 07 00 32 07 00 67 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  70     81     84     88     Ljava/lang/Exception;
        //  322    354    357    361    Ljava/lang/Exception;
        //  417    427    430    434    Ljava/lang/Exception;
        //  424    466    469    473    Ljava/lang/Exception;
        //  434    487    490    494    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0434:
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
    
    static {
        b = me.frep.vulcan.spigot.Vulcan_a.a(-7151809010681386009L, 7860873724753026320L, MethodHandles.lookup().lookupClass()).a(35722138966506L);
        final int[] array = new int[5];
        WrappedPacketOutBlockChange.getNMSBlockMethodCache = null;
        Vulcan_p(array);
        WrappedPacketOutBlockChange.getNMSWorldTypeMethodCache = null;
    }
    
    public static void Vulcan_p(final int[] vulcan_a) {
        WrappedPacketOutBlockChange.Vulcan_a = vulcan_a;
    }
    
    public static int[] Vulcan_l() {
        return WrappedPacketOutBlockChange.Vulcan_a;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
