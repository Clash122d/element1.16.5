// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Optional;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntity extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_8;
    private static boolean v_1_15;
    private static boolean v_1_17;
    private static byte mode;
    private static double dXYZDivisor;
    private static final float ROTATION_FACTOR = 0.7111111f;
    private static int yawByteIndex;
    private static int pitchByteIndex;
    private static Constructor entityPacketConstructor;
    private static Constructor entityRelMovePacketConstructor;
    private static Constructor entityLookConstructor;
    private static Constructor entityRelMoveLookConstructor;
    private double deltaX;
    private double deltaY;
    private double deltaZ;
    private float pitch;
    private float yaw;
    private boolean onGround;
    private boolean rotating;
    private boolean moving;
    private static int[] Vulcan_Z;
    private static final long c;
    
    public WrappedPacketOutEntity(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntity(final int entityID, final double deltaX, final double deltaY, final double deltaZ, final float yaw, final float pitch, final boolean onGround, final boolean rotating, final boolean moving) {
        this.entityID = entityID;
        this.deltaX = deltaX;
        this.deltaY = deltaY;
        this.deltaZ = deltaZ;
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
        this.rotating = rotating;
        this.moving = moving;
    }
    
    public WrappedPacketOutEntity(final int n, final double n2, final double n3, final double n4, final float n5, final float n6, final boolean b, final boolean b2) {
        this(n, n2, n3, n4, n5, n6, b, b2, false);
    }
    
    public WrappedPacketOutEntity(final int n, final double n2, final double n3, final double n4, final float n5, final float n6, final boolean b) {
        this(n, n2, n3, n4, n5, n6, b, false, false);
    }
    
    public WrappedPacketOutEntity(final Entity entity, final double n, final double n2, final double n3, final float n4, final float n5, final boolean b, final boolean b2) {
        this(entity.getEntityId(), n, n2, n3, n4, n5, b, b2);
    }
    
    public WrappedPacketOutEntity(final Entity entity, final double n, final double n2, final double n3, final float n4, final float n5, final boolean b) {
        this(entity.getEntityId(), n, n2, n3, n4, n5, b, false);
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
        //    14: ldc2_w          96447176516701
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          53228892262010
        //    24: lxor           
        //    25: lstore          6
        //    27: pop2           
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    31: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    34: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    37: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    40: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_8:Z
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    46: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_15:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    49: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    52: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_15:Z
        //    55: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    58: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    61: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    64: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_17:Z
        //    67: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //    70: astore          9
        //    72: astore          8
        //    74: aload           9
        //    76: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_17:Z
        //    79: aload           8
        //    81: ifnull          95
        //    84: ifeq            98
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: iconst_2       
        //    95: goto            99
        //    98: iconst_1       
        //    99: lload           6
        //   101: dup2_x1        
        //   102: pop2           
        //   103: iconst_3       
        //   104: anewarray       Ljava/lang/Object;
        //   107: dup_x1         
        //   108: swap           
        //   109: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   112: iconst_2       
        //   113: swap           
        //   114: aastore        
        //   115: dup_x2         
        //   116: dup_x2         
        //   117: pop            
        //   118: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   121: iconst_1       
        //   122: swap           
        //   123: aastore        
        //   124: dup_x1         
        //   125: swap           
        //   126: iconst_0       
        //   127: swap           
        //   128: aastore        
        //   129: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_O:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   132: astore          10
        //   134: aload           10
        //   136: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;)Ljava/lang/Object;
        //   139: checkcast       Ljava/lang/reflect/Field;
        //   142: aload           9
        //   144: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //   147: iconst_0       
        //   148: lload           4
        //   150: iconst_4       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x2         
        //   155: dup_x2         
        //   156: pop            
        //   157: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   160: iconst_3       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   168: iconst_2       
        //   169: swap           
        //   170: aastore        
        //   171: dup_x1         
        //   172: swap           
        //   173: iconst_1       
        //   174: swap           
        //   175: aastore        
        //   176: dup_x1         
        //   177: swap           
        //   178: iconst_0       
        //   179: swap           
        //   180: aastore        
        //   181: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   184: invokevirtual   java/lang/reflect/Field.equals:(Ljava/lang/Object;)Z
        //   187: aload           8
        //   189: lload_2        
        //   190: lconst_0       
        //   191: lcmp           
        //   192: iflt            288
        //   195: ifnull          286
        //   198: ifeq            232
        //   201: goto            208
        //   204: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: iconst_0       
        //   209: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //   212: iconst_3       
        //   213: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.yawByteIndex:I
        //   216: iconst_4       
        //   217: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.pitchByteIndex:I
        //   220: aload           8
        //   222: ifnonnull       471
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: aload           10
        //   234: aload           9
        //   236: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   239: iconst_1       
        //   240: lload           4
        //   242: iconst_4       
        //   243: anewarray       Ljava/lang/Object;
        //   246: dup_x2         
        //   247: dup_x2         
        //   248: pop            
        //   249: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   252: iconst_3       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x1         
        //   256: swap           
        //   257: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   260: iconst_2       
        //   261: swap           
        //   262: aastore        
        //   263: dup_x1         
        //   264: swap           
        //   265: iconst_1       
        //   266: swap           
        //   267: aastore        
        //   268: dup_x1         
        //   269: swap           
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   276: invokevirtual   java/lang/reflect/Field.equals:(Ljava/lang/Object;)Z
        //   279: goto            286
        //   282: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   285: athrow         
        //   286: aload           8
        //   288: lload_2        
        //   289: lconst_0       
        //   290: lcmp           
        //   291: iflt            379
        //   294: ifnull          377
        //   297: ifeq            323
        //   300: goto            307
        //   303: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   306: athrow         
        //   307: iconst_1       
        //   308: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //   311: aload           8
        //   313: ifnonnull       471
        //   316: goto            323
        //   319: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   322: athrow         
        //   323: aload           10
        //   325: aload           9
        //   327: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   330: iconst_0       
        //   331: lload           4
        //   333: iconst_4       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x2         
        //   338: dup_x2         
        //   339: pop            
        //   340: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   343: iconst_3       
        //   344: swap           
        //   345: aastore        
        //   346: dup_x1         
        //   347: swap           
        //   348: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   351: iconst_2       
        //   352: swap           
        //   353: aastore        
        //   354: dup_x1         
        //   355: swap           
        //   356: iconst_1       
        //   357: swap           
        //   358: aastore        
        //   359: dup_x1         
        //   360: swap           
        //   361: iconst_0       
        //   362: swap           
        //   363: aastore        
        //   364: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   367: invokevirtual   java/lang/reflect/Field.equals:(Ljava/lang/Object;)Z
        //   370: goto            377
        //   373: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   376: athrow         
        //   377: aload           8
        //   379: ifnull          468
        //   382: ifne            467
        //   385: goto            392
        //   388: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   391: athrow         
        //   392: aload           10
        //   394: aload           9
        //   396: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   399: iconst_1       
        //   400: lload           4
        //   402: iconst_4       
        //   403: anewarray       Ljava/lang/Object;
        //   406: dup_x2         
        //   407: dup_x2         
        //   408: pop            
        //   409: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   412: iconst_3       
        //   413: swap           
        //   414: aastore        
        //   415: dup_x1         
        //   416: swap           
        //   417: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   420: iconst_2       
        //   421: swap           
        //   422: aastore        
        //   423: dup_x1         
        //   424: swap           
        //   425: iconst_1       
        //   426: swap           
        //   427: aastore        
        //   428: dup_x1         
        //   429: swap           
        //   430: iconst_0       
        //   431: swap           
        //   432: aastore        
        //   433: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   436: invokevirtual   java/lang/reflect/Field.equals:(Ljava/lang/Object;)Z
        //   439: lload_2        
        //   440: lconst_0       
        //   441: lcmp           
        //   442: ifle            474
        //   445: aload           8
        //   447: ifnull          474
        //   450: goto            457
        //   453: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   456: athrow         
        //   457: ifeq            471
        //   460: goto            467
        //   463: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   466: athrow         
        //   467: iconst_2       
        //   468: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //   471: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //   474: ifne            501
        //   477: ldc2_w          32.0
        //   480: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   483: lload_2        
        //   484: lconst_0       
        //   485: lcmp           
        //   486: iflt            514
        //   489: aload           8
        //   491: ifnonnull       514
        //   494: goto            501
        //   497: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   500: athrow         
        //   501: ldc2_w          4096.0
        //   504: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   507: goto            514
        //   510: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   513: athrow         
        //   514: lload_2        
        //   515: lconst_0       
        //   516: lcmp           
        //   517: iflt            633
        //   520: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_17:Z
        //   523: ifeq            615
        //   526: aload           9
        //   528: bipush          9
        //   530: anewarray       Ljava/lang/Class;
        //   533: dup            
        //   534: iconst_0       
        //   535: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   538: aastore        
        //   539: dup            
        //   540: iconst_1       
        //   541: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   544: aastore        
        //   545: dup            
        //   546: iconst_2       
        //   547: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   550: aastore        
        //   551: dup            
        //   552: iconst_3       
        //   553: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //   556: aastore        
        //   557: dup            
        //   558: iconst_4       
        //   559: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //   562: aastore        
        //   563: dup            
        //   564: iconst_5       
        //   565: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //   568: aastore        
        //   569: dup            
        //   570: bipush          6
        //   572: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //   575: aastore        
        //   576: dup            
        //   577: bipush          7
        //   579: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //   582: aastore        
        //   583: dup            
        //   584: bipush          8
        //   586: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //   589: aastore        
        //   590: invokevirtual   java/lang/Class.getDeclaredConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   593: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.entityPacketConstructor:Ljava/lang/reflect/Constructor;
        //   596: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.entityPacketConstructor:Ljava/lang/reflect/Constructor;
        //   599: iconst_1       
        //   600: invokevirtual   java/lang/reflect/Constructor.setAccessible:(Z)V
        //   603: aload           8
        //   605: ifnonnull       640
        //   608: goto            615
        //   611: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   614: athrow         
        //   615: aload           9
        //   617: iconst_1       
        //   618: anewarray       Ljava/lang/Class;
        //   621: dup            
        //   622: iconst_0       
        //   623: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   626: aastore        
        //   627: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   630: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.entityPacketConstructor:Ljava/lang/reflect/Constructor;
        //   633: goto            640
        //   636: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   639: athrow         
        //   640: goto            650
        //   643: astore          11
        //   645: aload           11
        //   647: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   650: return         
        //    StackMapTable: 00 27 FF 00 5A 00 07 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 00 01 07 00 53 43 07 00 82 FF 00 00 00 07 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 00 02 07 00 82 01 42 07 00 82 FF 00 00 00 07 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 00 02 07 00 82 01 FF 00 68 00 08 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 07 00 9F 00 01 07 00 53 03 53 07 00 53 03 71 07 00 53 43 01 FF 00 01 00 08 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 07 00 9F 00 02 01 07 00 80 4E 07 00 53 03 4B 07 00 53 03 71 07 00 53 43 01 FF 00 01 00 08 07 00 02 07 00 7F 04 04 04 07 00 80 07 00 82 07 00 9F 00 02 01 07 00 80 48 07 00 53 03 7C 07 00 53 43 01 45 07 00 53 03 40 01 02 42 01 56 07 00 53 03 48 07 00 53 03 F7 00 60 07 00 53 03 11 42 07 00 53 03 42 07 00 53 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  526    633    636    640    Ljava/lang/NoSuchMethodException;
        //  514    608    611    615    Ljava/lang/NoSuchMethodException;
        //  477    507    510    514    Ljava/lang/NoSuchMethodException;
        //  474    494    497    501    Ljava/lang/NoSuchMethodException;
        //  392    460    463    467    Ljava/lang/NoSuchMethodException;
        //  382    450    453    457    Ljava/lang/NoSuchMethodException;
        //  377    385    388    392    Ljava/lang/NoSuchMethodException;
        //  307    370    373    377    Ljava/lang/NoSuchMethodException;
        //  297    316    319    323    Ljava/lang/NoSuchMethodException;
        //  286    300    303    307    Ljava/lang/NoSuchMethodException;
        //  208    279    282    286    Ljava/lang/NoSuchMethodException;
        //  198    225    228    232    Ljava/lang/NoSuchMethodException;
        //  134    201    204    208    Ljava/lang/NoSuchMethodException;
        //  74     87     90     94     Ljava/lang/NoSuchMethodException;
        //  514    640    643    650    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0208:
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
    
    public float Vulcan_R(final Object[] array) {
        final long n = WrappedPacketOutEntity.c ^ (long)array[0];
        final int[] vulcan_F = Vulcan_F();
        Label_0042: {
            try {
                final WrappedPacketOutEntity wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    return wrappedPacketOutEntity.pitch;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readByte(WrappedPacketOutEntity.pitchByteIndex) / 0.7111111f;
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        final WrappedPacketOutEntity wrappedPacketOutEntity = this;
        return wrappedPacketOutEntity.pitch;
    }
    
    public void Vulcan_j(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          85
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          77
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.pitchByteIndex:I
        //    56: fload_2        
        //    57: ldc             0.7111111
        //    59: fmul           
        //    60: f2i            
        //    61: i2b            
        //    62: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeByte:(IB)V
        //    65: aload           5
        //    67: ifnonnull       89
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: fload_2        
        //    86: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.pitch:F
        //    89: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 7F 02 04 07 00 80 00 01 07 00 D4 03 54 07 00 D4 03 43 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     70     73     77     Ljava/lang/RuntimeException;
        //  52     78     81     85     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_K(final Object[] array) {
        final long n = WrappedPacketOutEntity.c ^ (long)array[0];
        final int[] vulcan_F = Vulcan_F();
        Label_0042: {
            try {
                final WrappedPacketOutEntity wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    return wrappedPacketOutEntity.yaw;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readByte(WrappedPacketOutEntity.yawByteIndex) / 0.7111111f;
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        final WrappedPacketOutEntity wrappedPacketOutEntity = this;
        return wrappedPacketOutEntity.yaw;
    }
    
    public void Vulcan_o(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = WrappedPacketOutEntity.c ^ longValue;
        final int[] vulcan_F = Vulcan_F();
        WrappedPacketOutEntity wrappedPacketOutEntity = null;
        Label_0053: {
            try {
                wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    break Label_0053;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0053;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return;
                }
                wrappedPacketOutEntity = this;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        wrappedPacketOutEntity.writeByte(WrappedPacketOutEntity.yawByteIndex, (byte)(floatValue * 0.7111111f));
    }
    
    public double Vulcan_t(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          137
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          136
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    45: aload           4
        //    47: ifnull          104
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: lload_2        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifle            97
        //    63: tableswitch {
        //                0: 92
        //                1: 110
        //                2: 121
        //          default: 132
        //        }
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: iconst_0       
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readByte:(I)B
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: i2d            
        //   105: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   108: ddiv           
        //   109: dreturn        
        //   110: aload_0        
        //   111: iconst_1       
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readInt:(I)I
        //   115: i2d            
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   119: ddiv           
        //   120: dreturn        
        //   121: aload_0        
        //   122: iconst_0       
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readShort:(I)S
        //   126: i2d            
        //   127: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   130: ddiv           
        //   131: dreturn        
        //   132: ldc2_w          -1.0
        //   135: dreturn        
        //   136: aload_0        
        //   137: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaX:D
        //   140: dreturn        
        //    StackMapTable: 00 0E FF 00 26 00 04 07 00 02 07 00 7F 04 07 00 80 00 01 07 00 D4 03 4A 07 00 D4 43 01 5E 07 00 D4 03 44 01 42 07 00 D4 43 01 05 0A 0A 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     88     88     92     Ljava/lang/RuntimeException;
        //  57     97     100    104    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    34: astore          6
        //    36: aload_0        
        //    37: aload           6
        //    39: ifnull          189
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          181
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: dload_2        
        //    56: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //    59: dmul           
        //    60: d2i            
        //    61: istore          7
        //    63: aload           6
        //    65: lload           4
        //    67: lconst_0       
        //    68: lcmp           
        //    69: ifle            125
        //    72: ifnull          123
        //    75: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    78: tableswitch {
        //                0: 108
        //                1: 135
        //                2: 161
        //          default: 176
        //        }
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_0        
        //   109: iconst_0       
        //   110: iload           7
        //   112: i2b            
        //   113: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeByte:(IB)V
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   122: athrow         
        //   123: aload           6
        //   125: lload           4
        //   127: lconst_0       
        //   128: lcmp           
        //   129: ifle            178
        //   132: ifnonnull       176
        //   135: aload_0        
        //   136: iconst_1       
        //   137: iload           7
        //   139: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeInt:(II)V
        //   142: aload           6
        //   144: lload           4
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            178
        //   151: ifnonnull       176
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: aload_0        
        //   162: iconst_0       
        //   163: iload           7
        //   165: i2s            
        //   166: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeShort:(IS)V
        //   169: goto            176
        //   172: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: aload           6
        //   178: ifnonnull       193
        //   181: aload_0        
        //   182: goto            189
        //   185: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   188: athrow         
        //   189: dload_2        
        //   190: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaX:D
        //   193: return         
        //    StackMapTable: 00 11 FF 00 33 00 05 07 00 02 07 00 7F 03 04 07 00 80 00 01 07 00 D4 03 FF 00 30 00 06 07 00 02 07 00 7F 03 04 07 00 80 01 00 01 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 09 55 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 FA 00 02 43 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  63     104    104    108    Ljava/lang/RuntimeException;
        //  75     116    119    123    Ljava/lang/RuntimeException;
        //  123    154    157    161    Ljava/lang/RuntimeException;
        //  135    169    172    176    Ljava/lang/RuntimeException;
        //  176    182    185    189    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
    
    public double Vulcan_n(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          137
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          136
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    45: aload           4
        //    47: ifnull          104
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: lload_2        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifle            97
        //    63: tableswitch {
        //                0: 92
        //                1: 110
        //                2: 121
        //          default: 132
        //        }
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: iconst_1       
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readByte:(I)B
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: i2d            
        //   105: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   108: ddiv           
        //   109: dreturn        
        //   110: aload_0        
        //   111: iconst_2       
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readInt:(I)I
        //   115: i2d            
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   119: ddiv           
        //   120: dreturn        
        //   121: aload_0        
        //   122: iconst_1       
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readShort:(I)S
        //   126: i2d            
        //   127: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   130: ddiv           
        //   131: dreturn        
        //   132: ldc2_w          -1.0
        //   135: dreturn        
        //   136: aload_0        
        //   137: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaY:D
        //   140: dreturn        
        //    StackMapTable: 00 0E FF 00 26 00 04 07 00 02 07 00 7F 04 07 00 80 00 01 07 00 D4 03 4A 07 00 D4 43 01 5E 07 00 D4 03 44 01 42 07 00 D4 43 01 05 0A 0A 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     88     88     92     Ljava/lang/RuntimeException;
        //  57     97     100    104    Ljava/lang/RuntimeException;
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
        //    14: checkcast       Ljava/lang/Double;
        //    17: invokevirtual   java/lang/Double.doubleValue:()D
        //    20: dstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    32: astore          6
        //    34: aload_0        
        //    35: aload           6
        //    37: ifnull          187
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          179
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: dload           4
        //    55: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //    58: dmul           
        //    59: d2i            
        //    60: istore          7
        //    62: aload           6
        //    64: lload_2        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: iflt            125
        //    70: ifnull          123
        //    73: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    76: tableswitch {
        //                0: 108
        //                1: 134
        //                2: 159
        //          default: 174
        //        }
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_0        
        //   109: iconst_1       
        //   110: iload           7
        //   112: i2b            
        //   113: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeByte:(IB)V
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   122: athrow         
        //   123: aload           6
        //   125: lload_2        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: iflt            176
        //   131: ifnonnull       174
        //   134: aload_0        
        //   135: iconst_2       
        //   136: iload           7
        //   138: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeInt:(II)V
        //   141: aload           6
        //   143: lload_2        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: iflt            176
        //   149: ifnonnull       174
        //   152: goto            159
        //   155: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: aload_0        
        //   160: iconst_1       
        //   161: iload           7
        //   163: i2s            
        //   164: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeShort:(IS)V
        //   167: goto            174
        //   170: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   173: athrow         
        //   174: aload           6
        //   176: ifnonnull       192
        //   179: aload_0        
        //   180: goto            187
        //   183: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   186: athrow         
        //   187: dload           4
        //   189: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaY:D
        //   192: return         
        //    StackMapTable: 00 11 FF 00 31 00 05 07 00 02 07 00 7F 04 03 07 00 80 00 01 07 00 D4 03 FF 00 32 00 06 07 00 02 07 00 7F 04 03 07 00 80 01 00 01 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 08 54 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 FA 00 02 43 07 00 D4 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  62     104    104    108    Ljava/lang/RuntimeException;
        //  73     116    119    123    Ljava/lang/RuntimeException;
        //  123    152    155    159    Ljava/lang/RuntimeException;
        //  134    167    170    174    Ljava/lang/RuntimeException;
        //  174    180    183    187    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0134:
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
    
    public double Vulcan_N(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          137
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          136
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    45: aload           4
        //    47: ifnull          104
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: lload_2        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifle            97
        //    63: tableswitch {
        //                0: 92
        //                1: 110
        //                2: 121
        //          default: 132
        //        }
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_0        
        //    93: iconst_2       
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readByte:(I)B
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: i2d            
        //   105: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   108: ddiv           
        //   109: dreturn        
        //   110: aload_0        
        //   111: iconst_3       
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readInt:(I)I
        //   115: i2d            
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   119: ddiv           
        //   120: dreturn        
        //   121: aload_0        
        //   122: iconst_2       
        //   123: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.readShort:(I)S
        //   126: i2d            
        //   127: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //   130: ddiv           
        //   131: dreturn        
        //   132: ldc2_w          -1.0
        //   135: dreturn        
        //   136: aload_0        
        //   137: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaZ:D
        //   140: dreturn        
        //    StackMapTable: 00 0E FF 00 26 00 04 07 00 02 07 00 7F 04 07 00 80 00 01 07 00 D4 03 4A 07 00 D4 43 01 5E 07 00 D4 03 44 01 42 07 00 D4 43 01 05 0A 0A 03 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     88     88     92     Ljava/lang/RuntimeException;
        //  57     97     100    104    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    34: astore          6
        //    36: aload_0        
        //    37: aload           6
        //    39: ifnull          189
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          181
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: dload_2        
        //    56: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.dXYZDivisor:D
        //    59: dmul           
        //    60: d2i            
        //    61: istore          7
        //    63: aload           6
        //    65: lload           4
        //    67: lconst_0       
        //    68: lcmp           
        //    69: ifle            125
        //    72: ifnull          123
        //    75: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.mode:B
        //    78: tableswitch {
        //                0: 108
        //                1: 135
        //                2: 161
        //          default: 176
        //        }
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_0        
        //   109: iconst_2       
        //   110: iload           7
        //   112: i2b            
        //   113: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeByte:(IB)V
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   122: athrow         
        //   123: aload           6
        //   125: lload           4
        //   127: lconst_0       
        //   128: lcmp           
        //   129: iflt            178
        //   132: ifnonnull       176
        //   135: aload_0        
        //   136: iconst_3       
        //   137: iload           7
        //   139: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeInt:(II)V
        //   142: aload           6
        //   144: lload           4
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            178
        //   151: ifnonnull       176
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: aload_0        
        //   162: iconst_2       
        //   163: iload           7
        //   165: i2s            
        //   166: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeShort:(IS)V
        //   169: goto            176
        //   172: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   175: athrow         
        //   176: aload           6
        //   178: ifnonnull       193
        //   181: aload_0        
        //   182: goto            189
        //   185: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   188: athrow         
        //   189: dload_2        
        //   190: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.deltaZ:D
        //   193: return         
        //    StackMapTable: 00 11 FF 00 33 00 05 07 00 02 07 00 7F 03 04 07 00 80 00 01 07 00 D4 03 FF 00 30 00 06 07 00 02 07 00 7F 03 04 07 00 80 01 00 01 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 09 55 07 00 D4 03 4A 07 00 D4 03 41 07 00 80 FA 00 02 43 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     48     51     55     Ljava/lang/RuntimeException;
        //  63     104    104    108    Ljava/lang/RuntimeException;
        //  75     116    119    123    Ljava/lang/RuntimeException;
        //  123    154    157    161    Ljava/lang/RuntimeException;
        //  135    169    172    176    Ljava/lang/RuntimeException;
        //  176    182    185    189    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0135:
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
    
    public boolean Vulcan__(final Object[] array) {
        final long n = WrappedPacketOutEntity.c ^ (long)array[0];
        final int[] vulcan_F = Vulcan_F();
        Label_0042: {
            try {
                final WrappedPacketOutEntity wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    return wrappedPacketOutEntity.onGround;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readBoolean(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        final WrappedPacketOutEntity wrappedPacketOutEntity = this;
        return wrappedPacketOutEntity.onGround;
    }
    
    public void Vulcan_y(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: iload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeBoolean:(IZ)V
        //    58: aload           5
        //    60: ifnonnull       82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: iload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.onGround:Z
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 7F 01 04 07 00 80 00 01 07 00 D4 03 4D 07 00 D4 03 43 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public Optional Vulcan_D(final Object[] array) {
        final long n = WrappedPacketOutEntity.c ^ (long)array[0];
        final int[] vulcan_F = Vulcan_F();
        try {
            if (!WrappedPacketOutEntity.v_1_8) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        Label_0056: {
            try {
                final WrappedPacketOutEntity wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    return Optional.of(wrappedPacketOutEntity.rotating);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readBoolean(1));
                }
            }
            catch (final RuntimeException ex3) {
                throw b(ex3);
            }
        }
        final WrappedPacketOutEntity wrappedPacketOutEntity = this;
        return Optional.of(wrappedPacketOutEntity.rotating);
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_8:Z
        //    36: ifeq            101
        //    39: aload_0        
        //    40: aload           5
        //    42: ifnull          97
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: lload_3        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: ifle            90
        //    58: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    61: ifnull          89
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iconst_1       
        //    73: iload_2        
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeBoolean:(IZ)V
        //    77: aload           5
        //    79: ifnonnull       101
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iload_2        
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.rotating:Z
        //   101: return         
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 07 00 7F 01 04 07 00 80 00 01 07 00 D4 43 07 00 02 4E 07 00 D4 03 4D 07 00 D4 03 40 07 00 02 42 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     64     67     71     Ljava/lang/RuntimeException;
        //  52     82     85     89     Ljava/lang/RuntimeException;
        //  71     90     93     97     Ljava/lang/RuntimeException;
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
    
    public Optional Vulcan_H(final Object[] array) {
        final long n = WrappedPacketOutEntity.c ^ (long)array[0];
        final int[] vulcan_F = Vulcan_F();
        try {
            if (!WrappedPacketOutEntity.v_1_15) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        Label_0056: {
            try {
                final WrappedPacketOutEntity wrappedPacketOutEntity = this;
                if (vulcan_F == null) {
                    return Optional.of(wrappedPacketOutEntity.moving);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readBoolean(2));
                }
            }
            catch (final RuntimeException ex3) {
                throw b(ex3);
            }
        }
        final WrappedPacketOutEntity wrappedPacketOutEntity = this;
        return Optional.of(wrappedPacketOutEntity.moving);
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Boolean;
        //    17: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.Vulcan_F:()[I
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.v_1_15:Z
        //    36: ifeq            101
        //    39: aload_0        
        //    40: aload           5
        //    42: ifnull          97
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: lload_3        
        //    53: lconst_0       
        //    54: lcmp           
        //    55: iflt            90
        //    58: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    61: ifnull          89
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: aload_0        
        //    72: iconst_2       
        //    73: iload_2        
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.writeBoolean:(IZ)V
        //    77: aload           5
        //    79: ifnonnull       101
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: aload_0        
        //    90: goto            97
        //    93: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.b:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iload_2        
        //    98: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entity/WrappedPacketOutEntity.moving:Z
        //   101: return         
        //    StackMapTable: 00 0A FF 00 30 00 05 07 00 02 07 00 7F 01 04 07 00 80 00 01 07 00 D4 43 07 00 02 4E 07 00 D4 03 4D 07 00 D4 03 40 07 00 02 42 07 00 D4 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     64     67     71     Ljava/lang/RuntimeException;
        //  52     82     85     89     Ljava/lang/RuntimeException;
        //  71     90     93     97     Ljava/lang/RuntimeException;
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntity.c ^ 0x3EC9F54695F0L;
        final long l = n ^ 0x7ACA3A3BD0C3L;
        final long i = n ^ 0x599F95E1E94L;
        final long j = n ^ 0x42E6DDD11BD0L;
        final long k = n ^ 0x9C092B5CDEEL;
        final long m = n ^ 0x44AE7D30DFL;
        final long l2 = n ^ 0xA3E735D41D2L;
        final long n2 = n ^ 0xCDD29EC7449L;
        final long l3 = n ^ 0x6F0877554F30L;
        final long l4 = n ^ 0x121FE1B21FC9L;
        final long l5 = n ^ 0x2D3A5D46A34DL;
        final long l6 = n ^ 0x693BD3D9E853L;
        final long l7 = n ^ 0x77617778F50CL;
        final long l8 = n ^ 0x5812AB8D167DL;
        final long n3 = n ^ 0x6C8F0D366421L;
        final long n4 = n ^ 0x4C3E68125974L;
        final long n5 = n ^ 0x72E6D49DB56DL;
        final int[] vulcan_F = Vulcan_F();
        Label_0426: {
            byte v_1_17 = 0;
            Label_0144: {
                int n6;
                try {
                    n6 = (v_1_17 = (byte)(WrappedPacketOutEntity.v_1_17 ? 1 : 0));
                    if (vulcan_F == null) {
                        return WrappedPacketOutEntity.entityPacketConstructor.newInstance(this.Vulcan_M(new Object[] { j }), (short)(this.Vulcan_t(new Object[] { l5 }) * WrappedPacketOutEntity.dXYZDivisor), (short)(this.Vulcan_n(new Object[] { m }) * WrappedPacketOutEntity.dXYZDivisor), (short)(this.Vulcan_N(new Object[] { l2 }) * WrappedPacketOutEntity.dXYZDivisor), v_1_17, (byte)(this.Vulcan_R(new Object[] { l }) * 0.7111111f), this.Vulcan__(new Object[] { n5 }), this.Vulcan_D(new Object[] { l8 }).get(), this.Vulcan_H(new Object[] { n4 }).get());
                    }
                    if (n6 != 0) {
                        break Label_0144;
                    }
                    break Label_0426;
                }
                catch (final Exception ex) {
                    throw b(ex);
                }
                try {
                    if (n6 == 0) {
                        break Label_0426;
                    }
                    v_1_17 = (byte)(this.Vulcan_K(new Object[] { n3 }) * 0.7111111f);
                }
                catch (final Exception ex2) {
                    throw b(ex2);
                }
            }
            return WrappedPacketOutEntity.entityPacketConstructor.newInstance(this.Vulcan_M(new Object[] { j }), (short)(this.Vulcan_t(new Object[] { l5 }) * WrappedPacketOutEntity.dXYZDivisor), (short)(this.Vulcan_n(new Object[] { m }) * WrappedPacketOutEntity.dXYZDivisor), (short)(this.Vulcan_N(new Object[] { l2 }) * WrappedPacketOutEntity.dXYZDivisor), v_1_17, (byte)(this.Vulcan_R(new Object[] { l }) * 0.7111111f), this.Vulcan__(new Object[] { n5 }), this.Vulcan_D(new Object[] { l8 }).get(), this.Vulcan_H(new Object[] { n4 }).get());
        }
        final Object instance = WrappedPacketOutEntity.entityPacketConstructor.newInstance(this.Vulcan_M(new Object[] { j }));
        final WrappedPacketOutEntity wrappedPacketOutEntity = new WrappedPacketOutEntity(new NMSPacket(instance));
        Object o = null;
        Label_0858: {
            Label_0791: {
                WrappedPacketOutEntity wrappedPacketOutEntity2;
                try {
                    wrappedPacketOutEntity.Vulcan_b(new Object[] { this.Vulcan_t(new Object[] { l5 }), l4 });
                    wrappedPacketOutEntity.Vulcan_h(new Object[] { l7, this.Vulcan_n(new Object[] { m }) });
                    wrappedPacketOutEntity.Vulcan_V(new Object[] { this.Vulcan_N(new Object[] { l2 }), l3 });
                    wrappedPacketOutEntity.Vulcan_o(new Object[] { l6, this.Vulcan_K(new Object[] { n3 }) });
                    wrappedPacketOutEntity.Vulcan_j(new Object[] { i, this.Vulcan_R(new Object[] { l }) });
                    wrappedPacketOutEntity2 = (WrappedPacketOutEntity)(o = wrappedPacketOutEntity);
                    if (vulcan_F == null) {
                        break Label_0858;
                    }
                    final WrappedPacketOutEntity wrappedPacketOutEntity3 = this;
                    final long n7 = n5;
                    final int n8 = 1;
                    final Object[] array = new Object[n8];
                    final Long n9 = n7;
                    final int n10 = 0;
                    array[n10] = n9;
                    final boolean b = wrappedPacketOutEntity3.Vulcan__(array);
                    final long n11 = n2;
                    final int n12 = 2;
                    final Object[] array2 = new Object[n12];
                    final Boolean b2 = b;
                    final int n13 = 1;
                    array2[n13] = b2;
                    final Long n14 = n11;
                    final int n15 = 0;
                    array2[n15] = n14;
                    wrappedPacketOutEntity2.Vulcan_y(array2);
                    final boolean b3 = WrappedPacketOutEntity.v_1_8;
                    if (b3) {
                        break Label_0791;
                    }
                    break Label_0791;
                }
                catch (final Exception ex3) {
                    throw b(ex3);
                }
                try {
                    final WrappedPacketOutEntity wrappedPacketOutEntity3 = this;
                    final long n7 = n5;
                    final int n8 = 1;
                    final Object[] array = new Object[n8];
                    final Long n9 = n7;
                    final int n10 = 0;
                    array[n10] = n9;
                    final boolean b = wrappedPacketOutEntity3.Vulcan__(array);
                    final long n11 = n2;
                    final int n12 = 2;
                    final Object[] array2 = new Object[n12];
                    final Boolean b2 = b;
                    final int n13 = 1;
                    array2[n13] = b2;
                    final Long n14 = n11;
                    final int n15 = 0;
                    array2[n15] = n14;
                    wrappedPacketOutEntity2.Vulcan_y(array2);
                    final boolean b3 = WrappedPacketOutEntity.v_1_8;
                    if (b3) {
                        wrappedPacketOutEntity.Vulcan_Q(new Object[] { k, Boolean.valueOf(this.Vulcan_D(new Object[] { l8 }).get()) });
                    }
                }
                catch (final Exception ex4) {
                    throw b(ex4);
                }
            }
            o = instance;
        }
        if (vulcan_F == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return o;
    }
    
    static boolean Vulcan_m(final Object[] array) {
        return WrappedPacketOutEntity.v_1_17;
    }
    
    static Constructor Vulcan_S(final Object[] array) {
        return WrappedPacketOutEntity.entityLookConstructor = (Constructor)array[0];
    }
    
    static Constructor Vulcan_c(final Object[] array) {
        return WrappedPacketOutEntity.entityLookConstructor;
    }
    
    static boolean Vulcan_C(final Object[] array) {
        return WrappedPacketOutEntity.v_1_8;
    }
    
    static Constructor Vulcan_r(final Object[] array) {
        return WrappedPacketOutEntity.entityRelMovePacketConstructor = (Constructor)array[0];
    }
    
    static double Vulcan_g(final Object[] array) {
        return WrappedPacketOutEntity.dXYZDivisor;
    }
    
    static Constructor Vulcan_j(final Object[] array) {
        return WrappedPacketOutEntity.entityRelMovePacketConstructor;
    }
    
    static boolean Vulcan_x(final Object[] array) {
        return WrappedPacketOutEntity.v_1_15;
    }
    
    static Constructor Vulcan_p(final Object[] array) {
        return WrappedPacketOutEntity.entityRelMoveLookConstructor = (Constructor)array[0];
    }
    
    static Constructor Vulcan_B(final Object[] array) {
        return WrappedPacketOutEntity.entityRelMoveLookConstructor;
    }
    
    static {
        c = Vulcan_a.a(-4159186127731265382L, 6889764565423130276L, MethodHandles.lookup().lookupClass()).a(170378964530833L);
        WrappedPacketOutEntity.yawByteIndex = 0;
        final int[] array = new int[4];
        WrappedPacketOutEntity.pitchByteIndex = 1;
        Vulcan_m(array);
    }
    
    public static void Vulcan_m(final int[] vulcan_Z) {
        WrappedPacketOutEntity.Vulcan_Z = vulcan_Z;
    }
    
    public static int[] Vulcan_F() {
        return WrappedPacketOutEntity.Vulcan_Z;
    }
    
    private static Exception b(final Exception ex) {
        return ex;
    }
}
