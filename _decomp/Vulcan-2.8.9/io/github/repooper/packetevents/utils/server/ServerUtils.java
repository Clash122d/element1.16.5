// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.server;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.List;
import ac.vulcan.anticheat.Vulcan_Qh;
import java.util.Iterator;
import io.github.repooper.packetevents.PacketEvents;
import ac.vulcan.anticheat.Vulcan_sl;
import org.bukkit.World;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.utils.boundingbox.BoundingBox;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.util.Map;
import io.github.repooper.packetevents.utils.npc.NPCManager;
import java.lang.reflect.Method;

public final class ServerUtils
{
    private static Method getLevelEntityGetterIterable;
    private static Class persistentEntitySectionManagerClass;
    private static Class levelEntityGetterClass;
    private static byte v_1_17;
    private static Class geyserClass;
    private boolean geyserClassChecked;
    private final NPCManager npcManager;
    public Map entityCache;
    private static final long a;
    
    public ServerUtils() {
        this.npcManager = new NPCManager();
    }
    
    public ServerVersion Vulcan_G(final Object[] array) {
        return ServerVersion.Vulcan_V();
    }
    
    public double[] Vulcan_P(final Object[] array) {
        return NMSUtils.Vulcan_A(new Object[] { ServerUtils.a ^ (long)array[0] ^ 0x701A96C5B2AFL });
    }
    
    public double Vulcan_W(final Object[] array) {
        return this.Vulcan_P(new Object[] { ServerUtils.a ^ (long)array[0] ^ 0xC31357F0EC7L })[0];
    }
    
    public SystemOS Vulcan_Q(final Object[] array) {
        return SystemOS.Vulcan_K();
    }
    
    public NPCManager Vulcan_V(final Object[] array) {
        return this.npcManager;
    }
    
    public BoundingBox Vulcan_r(final Object[] array) {
        final Entity entity = (Entity)array[0];
        final long n = ServerUtils.a ^ (long)array[1];
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(NMSUtils.Vulcan_l(new Object[] { NMSUtils.Vulcan_P(new Object[] { entity }) })));
        final double double1 = wrappedPacket.readDouble(0);
        final double double2 = wrappedPacket.readDouble(1);
        final AbstractCheck[] vulcan_p = ServerVersion.Vulcan_p();
        final double double3 = wrappedPacket.readDouble(2);
        final double double4 = wrappedPacket.readDouble(3);
        final double double5 = wrappedPacket.readDouble(4);
        final AbstractCheck[] array2 = vulcan_p;
        final BoundingBox boundingBox = new BoundingBox(double1, double2, double3, double4, double5, wrappedPacket.readDouble(5));
        if (array2 == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return boundingBox;
    }
    
    @Vulcan_Qh
    private Entity Vulcan_I(long n, @Vulcan_sl final World world, final int n2) {
        n ^= ServerUtils.a;
        final long l = n ^ 0x67173222FFD6L;
        final AbstractCheck[] vulcan_p = ServerVersion.Vulcan_p();
        final Iterator iterator = PacketEvents.Vulcan_g().Vulcan_m().Vulcan_O(new Object[] { world, l }).iterator();
        final AbstractCheck[] array = vulcan_p;
        while (iterator.hasNext()) {
            final Entity value = (Entity)iterator.next();
            Label_0135: {
                Entity entity2 = null;
                Label_0103: {
                    Entity entity;
                    try {
                        entity = (entity2 = value);
                        if (array == null) {
                            return entity2;
                        }
                        final int n3 = entity.getEntityId();
                        final int n4 = n2;
                        if (n3 == n4) {
                            break Label_0103;
                        }
                        break Label_0135;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n3 = entity.getEntityId();
                        final int n4 = n2;
                        if (n3 != n4) {
                            break Label_0135;
                        }
                        this.entityCache.putIfAbsent(value.getEntityId(), value);
                        entity2 = value;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                return entity2;
            }
            if (array == null) {
                break;
            }
        }
        return null;
    }
    
    @Vulcan_Qh
    public Entity Vulcan_E(@Vulcan_Qh final World p0, final int p1, final long p2) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: lload_3        
        //     4: lxor           
        //     5: lstore_3       
        //     6: lload_3        
        //     7: dup2           
        //     8: ldc2_w          5728425976151
        //    11: lxor           
        //    12: lstore          5
        //    14: dup2           
        //    15: ldc2_w          130851177886345
        //    18: lxor           
        //    19: lstore          7
        //    21: pop2           
        //    22: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_p:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    25: aload_0        
        //    26: getfield        io/github/repooper/packetevents/utils/server/ServerUtils.entityCache:Ljava/util/Map;
        //    29: iload_2        
        //    30: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    33: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    38: checkcast       Lorg/bukkit/entity/Entity;
        //    41: astore          10
        //    43: astore          9
        //    45: aload           10
        //    47: aload           9
        //    49: ifnull          64
        //    52: ifnull          65
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    61: athrow         
        //    62: aload           10
        //    64: areturn        
        //    65: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //    68: iconst_m1      
        //    69: aload           9
        //    71: ifnull          133
        //    74: if_icmpne       129
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: aload_0        
        //    85: iconst_0       
        //    86: anewarray       Ljava/lang/Object;
        //    89: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    92: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    95: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    98: aload           9
        //   100: ifnull          121
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: ifeq            124
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: iconst_1       
        //   121: goto            125
        //   124: iconst_0       
        //   125: i2b            
        //   126: putstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //   129: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //   132: iconst_1       
        //   133: if_icmpne       268
        //   136: aload_1        
        //   137: ifnull          170
        //   140: aload_0        
        //   141: lload           7
        //   143: aload_1        
        //   144: iload_2        
        //   145: invokespecial   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_I:(JLorg/bukkit/World;I)Lorg/bukkit/entity/Entity;
        //   148: astore          11
        //   150: aload           11
        //   152: aload           9
        //   154: ifnull          169
        //   157: ifnull          170
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: aload           11
        //   169: areturn        
        //   170: goto            175
        //   173: astore          11
        //   175: invokestatic    org/bukkit/Bukkit.getWorlds:()Ljava/util/List;
        //   178: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   183: astore          11
        //   185: aload           11
        //   187: invokeinterface java/util/Iterator.hasNext:()Z
        //   192: ifeq            255
        //   195: aload           11
        //   197: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   202: checkcast       Lorg/bukkit/World;
        //   205: astore          12
        //   207: aload_0        
        //   208: lload           7
        //   210: aload           12
        //   212: iload_2        
        //   213: invokespecial   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_I:(JLorg/bukkit/World;I)Lorg/bukkit/entity/Entity;
        //   216: astore          13
        //   218: aload           9
        //   220: ifnull          302
        //   223: aload           13
        //   225: aload           9
        //   227: ifnull          249
        //   230: goto            237
        //   233: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   236: athrow         
        //   237: ifnull          250
        //   240: goto            247
        //   243: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: aload           13
        //   249: areturn        
        //   250: aload           9
        //   252: ifnonnull       185
        //   255: lload_3        
        //   256: lconst_0       
        //   257: lcmp           
        //   258: ifle            302
        //   261: goto            302
        //   264: astore          11
        //   266: aconst_null    
        //   267: areturn        
        //   268: lload           5
        //   270: aload_1        
        //   271: iload_2        
        //   272: iconst_3       
        //   273: anewarray       Ljava/lang/Object;
        //   276: dup_x1         
        //   277: swap           
        //   278: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   281: iconst_2       
        //   282: swap           
        //   283: aastore        
        //   284: dup_x1         
        //   285: swap           
        //   286: iconst_1       
        //   287: swap           
        //   288: aastore        
        //   289: dup_x2         
        //   290: dup_x2         
        //   291: pop            
        //   292: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokestatic    io/github/repooper/packetevents/utils/entityfinder/EntityFinderUtils.Vulcan_D:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   301: areturn        
        //   302: aconst_null    
        //   303: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 02 14 00 00 7B 00 00 16 00 00 00 7B 00 00
        //    StackMapTable: 00 20 FF 00 3A 00 08 07 00 02 07 00 A3 01 04 04 04 07 00 78 07 00 4E 00 01 07 00 B7 03 41 07 00 4E 00 4E 07 00 B7 03 55 07 00 B7 43 01 45 07 00 B7 03 40 01 02 40 01 03 FF 00 03 00 08 07 00 02 07 00 A3 01 04 04 04 07 00 78 07 00 4E 00 02 01 01 FF 00 1D 00 09 07 00 02 07 00 A3 01 04 04 04 07 00 78 07 00 4E 07 00 4E 00 01 07 00 B7 03 41 07 00 4E FA 00 00 42 07 00 B7 01 FC 00 09 07 00 96 FF 00 2F 00 0B 07 00 02 07 00 A3 01 04 04 04 07 00 78 07 00 4E 07 00 96 07 00 A3 07 00 4E 00 01 07 00 B7 43 07 00 4E 45 07 00 B7 03 41 07 00 4E 00 F9 00 04 FF 00 08 00 08 07 00 02 07 00 A3 01 04 04 04 07 00 78 07 00 4E 00 01 07 00 B7 03 FC 00 21 07 00 96
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  150    160    163    167    Ljava/lang/Exception;
        //  84     113    116    120    Ljava/lang/Exception;
        //  74     103    106    110    Ljava/lang/Exception;
        //  65     77     80     84     Ljava/lang/Exception;
        //  45     55     58     62     Ljava/lang/Exception;
        //  136    169    173    175    Ljava/lang/Exception;
        //  223    240    243    247    Ljava/lang/Exception;
        //  218    230    233    237    Ljava/lang/Exception;
        //  175    249    264    268    Ljava/lang/Exception;
        //  250    255    264    268    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0084:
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
    
    @Vulcan_Qh
    public Entity Vulcan_E(final Object[] array) {
        return this.Vulcan_E(null, (int)array[0], ServerUtils.a ^ (long)array[1] ^ 0x633A6D46DC7EL);
    }
    
    public List Vulcan_O(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/World;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          23093695013375
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_p:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    37: astore          7
        //    39: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //    42: iconst_m1      
        //    43: aload           7
        //    45: ifnull          107
        //    48: if_icmpne       103
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: aload_0        
        //    59: iconst_0       
        //    60: anewarray       Ljava/lang/Object;
        //    63: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    66: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    69: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    72: aload           7
        //    74: ifnull          95
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: ifeq            98
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: iconst_1       
        //    95: goto            99
        //    98: iconst_0       
        //    99: i2b            
        //   100: putstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //   103: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.v_1_17:B
        //   106: iconst_1       
        //   107: if_icmpne       492
        //   110: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.persistentEntitySectionManagerClass:Ljava/lang/Class;
        //   113: aload           7
        //   115: lload_3        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: iflt            170
        //   121: ifnull          168
        //   124: goto            131
        //   127: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   130: athrow         
        //   131: ifnonnull       165
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   140: athrow         
        //   141: ldc             "world.level.entity.PersistentEntitySectionManager"
        //   143: iconst_1       
        //   144: anewarray       Ljava/lang/Object;
        //   147: dup_x1         
        //   148: swap           
        //   149: iconst_0       
        //   150: swap           
        //   151: aastore        
        //   152: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   155: putstatic       io/github/repooper/packetevents/utils/server/ServerUtils.persistentEntitySectionManagerClass:Ljava/lang/Class;
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   164: athrow         
        //   165: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.levelEntityGetterClass:Ljava/lang/Class;
        //   168: aload           7
        //   170: ifnull          204
        //   173: ifnonnull       207
        //   176: goto            183
        //   179: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   182: athrow         
        //   183: ldc             "world.level.entity.LevelEntityGetter"
        //   185: iconst_1       
        //   186: anewarray       Ljava/lang/Object;
        //   189: dup_x1         
        //   190: swap           
        //   191: iconst_0       
        //   192: swap           
        //   193: aastore        
        //   194: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   197: goto            204
        //   200: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: putstatic       io/github/repooper/packetevents/utils/server/ServerUtils.levelEntityGetterClass:Ljava/lang/Class;
        //   207: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.getLevelEntityGetterIterable:Ljava/lang/reflect/Method;
        //   210: aload           7
        //   212: ifnull          290
        //   215: ifnonnull       277
        //   218: goto            225
        //   221: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   224: athrow         
        //   225: lload           5
        //   227: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.levelEntityGetterClass:Ljava/lang/Class;
        //   230: ldc             Ljava/lang/Iterable;.class
        //   232: iconst_0       
        //   233: iconst_4       
        //   234: anewarray       Ljava/lang/Object;
        //   237: dup_x1         
        //   238: swap           
        //   239: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   242: iconst_3       
        //   243: swap           
        //   244: aastore        
        //   245: dup_x1         
        //   246: swap           
        //   247: iconst_2       
        //   248: swap           
        //   249: aastore        
        //   250: dup_x1         
        //   251: swap           
        //   252: iconst_1       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_0       
        //   262: swap           
        //   263: aastore        
        //   264: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   267: putstatic       io/github/repooper/packetevents/utils/server/ServerUtils.getLevelEntityGetterIterable:Ljava/lang/reflect/Method;
        //   270: goto            277
        //   273: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   276: athrow         
        //   277: aload_2        
        //   278: iconst_1       
        //   279: anewarray       Ljava/lang/Object;
        //   282: dup_x1         
        //   283: swap           
        //   284: iconst_0       
        //   285: swap           
        //   286: aastore        
        //   287: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/Object;
        //   290: astore          8
        //   292: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   295: dup            
        //   296: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   299: dup            
        //   300: aload           8
        //   302: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   305: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   308: astore          9
        //   310: aload           9
        //   312: iconst_0       
        //   313: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.persistentEntitySectionManagerClass:Ljava/lang/Class;
        //   316: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   319: astore          10
        //   321: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   324: dup            
        //   325: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   328: dup            
        //   329: aload           10
        //   331: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   334: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   337: astore          11
        //   339: aload           11
        //   341: iconst_0       
        //   342: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.levelEntityGetterClass:Ljava/lang/Class;
        //   345: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   348: astore          12
        //   350: aconst_null    
        //   351: astore          13
        //   353: getstatic       io/github/repooper/packetevents/utils/server/ServerUtils.getLevelEntityGetterIterable:Ljava/lang/reflect/Method;
        //   356: aload           12
        //   358: iconst_0       
        //   359: anewarray       Ljava/lang/Object;
        //   362: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   365: checkcast       Ljava/lang/Iterable;
        //   368: astore          13
        //   370: goto            380
        //   373: astore          14
        //   375: aload           14
        //   377: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   380: new             Ljava/util/ArrayList;
        //   383: dup            
        //   384: invokespecial   java/util/ArrayList.<init>:()V
        //   387: astore          14
        //   389: aload           13
        //   391: aload           7
        //   393: ifnull          408
        //   396: ifnull          489
        //   399: goto            406
        //   402: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   405: athrow         
        //   406: aload           13
        //   408: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   413: astore          15
        //   415: aload           15
        //   417: invokeinterface java/util/Iterator.hasNext:()Z
        //   422: ifeq            489
        //   425: aload           15
        //   427: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   432: astore          16
        //   434: aload           16
        //   436: iconst_1       
        //   437: anewarray       Ljava/lang/Object;
        //   440: dup_x1         
        //   441: swap           
        //   442: iconst_0       
        //   443: swap           
        //   444: aastore        
        //   445: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   448: astore          17
        //   450: lload_3        
        //   451: lconst_0       
        //   452: lcmp           
        //   453: iflt            471
        //   456: aload           14
        //   458: aload           7
        //   460: ifnull          491
        //   463: aload           17
        //   465: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   470: pop            
        //   471: aload           7
        //   473: ifnonnull       415
        //   476: lload_3        
        //   477: lconst_0       
        //   478: lcmp           
        //   479: ifle            450
        //   482: goto            489
        //   485: invokestatic    io/github/repooper/packetevents/utils/server/ServerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   488: athrow         
        //   489: aload           14
        //   491: areturn        
        //   492: aload_2        
        //   493: invokeinterface org/bukkit/World.getEntities:()Ljava/util/List;
        //   498: areturn        
        //    StackMapTable: 00 29 FF 00 36 00 06 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 00 01 07 00 E1 03 55 07 00 E1 43 01 45 07 00 E1 03 40 01 02 40 01 03 FF 00 03 00 06 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 00 02 01 01 53 07 00 E1 43 07 00 E9 45 07 00 E1 03 53 07 00 E1 03 42 07 00 E9 FF 00 01 00 06 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 00 02 07 00 E9 07 00 78 48 07 00 E1 03 50 07 00 E1 43 07 00 E9 02 4D 07 00 E1 03 6F 07 00 E1 03 4C 07 00 04 FF 00 52 00 0C 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 07 00 04 07 00 56 07 00 04 07 00 56 07 00 04 07 00 F7 00 01 07 01 0C 06 FF 00 15 00 0D 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 07 00 04 07 00 56 07 00 04 07 00 56 07 00 04 07 00 F7 07 01 11 00 01 07 00 E1 03 41 07 00 F7 FC 00 06 07 00 96 FD 00 22 07 00 04 07 00 4E 14 4D 07 00 E1 F8 00 03 41 07 01 11 FF 00 00 00 06 07 00 02 07 00 76 07 00 A3 04 04 07 00 78 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  215    270    273    277    Ljava/lang/IllegalAccessException;
        //  207    218    221    225    Ljava/lang/IllegalAccessException;
        //  173    197    200    204    Ljava/lang/IllegalAccessException;
        //  168    176    179    183    Ljava/lang/IllegalAccessException;
        //  131    158    161    165    Ljava/lang/IllegalAccessException;
        //  110    134    137    141    Ljava/lang/IllegalAccessException;
        //  107    124    127    131    Ljava/lang/IllegalAccessException;
        //  58     87     90     94     Ljava/lang/IllegalAccessException;
        //  48     77     80     84     Ljava/lang/IllegalAccessException;
        //  39     51     54     58     Ljava/lang/IllegalAccessException;
        //  353    370    373    380    Ljava/lang/IllegalAccessException;
        //  353    370    373    380    Ljava/lang/reflect/InvocationTargetException;
        //  389    399    402    406    Ljava/lang/IllegalAccessException;
        //  450    476    485    489    Ljava/lang/IllegalAccessException;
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
    
    public boolean Vulcan_k(final Object[] array) {
        final long n = ServerUtils.a ^ (long)array[0];
        final AbstractCheck[] vulcan_p = ServerVersion.Vulcan_p();
        Label_0062: {
            boolean geyserClassChecked;
            try {
                geyserClassChecked = this.geyserClassChecked;
                if (vulcan_p == null) {
                    return geyserClassChecked;
                }
                if (geyserClassChecked) {
                    break Label_0062;
                }
            }
            catch (final ClassNotFoundException ex) {
                throw a(ex);
            }
            this.geyserClassChecked = true;
            try {
                ServerUtils.geyserClass = Class.forName("org.geysermc.connector.GeyserConnector");
                return geyserClassChecked;
            }
            catch (final ClassNotFoundException ex2) {
                return false;
            }
            try {
                if (ServerUtils.geyserClass != null) {
                    return true;
                }
            }
            catch (final ClassNotFoundException ex3) {
                throw a(ex3);
            }
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(6785561353889770248L, 2769228806112929136L, MethodHandles.lookup().lookupClass()).a(258351849491326L);
        ServerUtils.v_1_17 = -1;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
