// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.nms;

import java.util.function.Supplier;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Random;
import java.util.UUID;
import org.bukkit.Material;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.entity.Entity;
import ac.vulcan.anticheat.Vulcan_Qh;
import org.bukkit.World;
import me.frep.vulcan.spigot.Vulcan_u;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.Bukkit;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.utils.server.ServerVersion;

public final class NMSUtils
{
    private static final ThreadLocal randomThreadLocal;
    public static boolean legacyNettyImportMode;
    public static ServerVersion version;
    public static Constructor blockPosConstructor;
    public static Constructor minecraftKeyConstructor;
    public static Constructor vec3DConstructor;
    public static Constructor dataWatcherConstructor;
    public static Constructor packetDataSerializerConstructor;
    public static Constructor itemStackConstructor;
    public static Class mobEffectListClass;
    public static Class nmsEntityClass;
    public static Class minecraftServerClass;
    public static Class craftWorldClass;
    public static Class playerInteractManagerClass;
    public static Class entityPlayerClass;
    public static Class playerConnectionClass;
    public static Class SERVER_COMMON_PACKETLISTENER_IMPL_CLASS;
    public static Class craftServerClass;
    public static Class craftPlayerClass;
    public static Class serverConnectionClass;
    public static Class craftEntityClass;
    public static Class nmsItemStackClass;
    public static Class networkManagerClass;
    public static Class nettyChannelClass;
    public static Class gameProfileClass;
    public static Class iChatBaseComponentClass;
    public static Class blockPosClass;
    public static Class sectionPositionClass;
    public static Class vec3DClass;
    public static Class channelFutureClass;
    public static Class blockClass;
    public static Class iBlockDataClass;
    public static Class nmsWorldClass;
    public static Class craftItemStackClass;
    public static Class soundEffectClass;
    public static Class minecraftKeyClass;
    public static Class chatSerializerClass;
    public static Class craftMagicNumbersClass;
    public static Class worldSettingsClass;
    public static Class worldServerClass;
    public static Class dataWatcherClass;
    public static Class dedicatedServerClass;
    public static Class entityHumanClass;
    public static Class packetDataSerializerClass;
    public static Class byteBufClass;
    public static Class dimensionManagerClass;
    public static Class nmsItemClass;
    public static Class iMaterialClass;
    public static Class movingObjectPositionBlockClass;
    public static Class boundingBoxClass;
    public static Class tileEntityCommandClass;
    public static Class mojangEitherClass;
    public static Class registryMaterials;
    public static Class builtInRegistriesClass;
    public static Class enumDirectionClass;
    public static Class enumHandClass;
    public static Class enumGameModeClass;
    public static Class enumDifficultyClass;
    public static Class tileEntityCommandTypeClass;
    public static Method getBlockPosX;
    public static Method getBlockPosY;
    public static Method getBlockPosZ;
    public static Method mojangEitherLeft;
    public static Method mojangEitherRight;
    public static Method getRegistryId;
    public static Method getRegistryById;
    private static String nettyPrefix;
    private static Method getCraftPlayerHandle;
    private static Method getCraftEntityHandle;
    private static Method getCraftWorldHandle;
    private static Method asBukkitCopy;
    private static Method asNMSCopy;
    private static Method getMessageMethod;
    private static Method chatFromStringMethod;
    private static Method getMaterialFromNMSBlock;
    private static Method getNMSBlockFromMaterial;
    private static Method getMobEffectListId;
    private static Method getMobEffectListById;
    private static Method getItemId;
    private static Method getItemById;
    private static Method getBukkitEntity;
    private static Field entityPlayerPingField;
    private static Field entityBoundingBoxField;
    private static Field mobEffectsRegistryField;
    public static Field getBaseBlockPosX;
    public static Field getBaseBlockPosY;
    public static Field getBaseBlockPosZ;
    private static Object minecraftServer;
    private static Object minecraftServerConnection;
    private static int[] Vulcan_U;
    private static final long a;
    
    public static void Vulcan_O(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          5109450452937
        //    23: lxor           
        //    24: lstore_3       
        //    25: dup2           
        //    26: ldc2_w          30322753952299
        //    29: lxor           
        //    30: lstore          5
        //    32: dup2           
        //    33: ldc2_w          91117793670029
        //    36: lxor           
        //    37: lstore          7
        //    39: dup2           
        //    40: ldc2_w          92050651374787
        //    43: lxor           
        //    44: lstore          9
        //    46: dup2           
        //    47: ldc2_w          37339544590305
        //    50: lxor           
        //    51: lstore          11
        //    53: dup2           
        //    54: ldc2_w          112390061899146
        //    57: lxor           
        //    58: lstore          13
        //    60: dup2           
        //    61: ldc2_w          9201376305618
        //    64: lxor           
        //    65: lstore          15
        //    67: dup2           
        //    68: ldc2_w          49368101195954
        //    71: lxor           
        //    72: lstore          17
        //    74: dup2           
        //    75: ldc2_w          123374588215782
        //    78: lxor           
        //    79: lstore          19
        //    81: dup2           
        //    82: ldc2_w          79338182144883
        //    85: lxor           
        //    86: lstore          21
        //    88: dup2           
        //    89: ldc2_w          133696233884454
        //    92: lxor           
        //    93: lstore          23
        //    95: dup2           
        //    96: ldc2_w          48324647827561
        //    99: lxor           
        //   100: lstore          25
        //   102: dup2           
        //   103: ldc2_w          95049255909756
        //   106: lxor           
        //   107: lstore          27
        //   109: dup2           
        //   110: ldc2_w          69925838959416
        //   113: lxor           
        //   114: lstore          29
        //   116: pop2           
        //   117: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_E:()[I
        //   120: ldc             "net.minecraft.util.io.netty."
        //   122: astore          33
        //   124: astore          31
        //   126: ldc             "io.netty."
        //   128: astore          34
        //   130: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   133: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_7_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   136: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   139: aload           31
        //   141: ifnull          195
        //   144: ifeq            194
        //   147: goto            154
        //   150: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   153: athrow         
        //   154: iconst_0       
        //   155: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   158: aload           34
        //   160: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyPrefix:Ljava/lang/String;
        //   163: lload_1        
        //   164: lconst_0       
        //   165: lcmp           
        //   166: iflt            218
        //   169: aload           31
        //   171: ifnonnull       203
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   184: istore          32
        //   186: iinc            32, 1
        //   189: iload           32
        //   191: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   194: iconst_1       
        //   195: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   198: aload           33
        //   200: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyPrefix:Ljava/lang/String;
        //   203: ldc             "channel.Channel"
        //   205: iconst_1       
        //   206: anewarray       Ljava/lang/Object;
        //   209: dup_x1         
        //   210: swap           
        //   211: iconst_0       
        //   212: swap           
        //   213: aastore        
        //   214: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/Class;
        //   217: pop            
        //   218: goto            319
        //   221: astore          35
        //   223: invokestatic    org/bukkit/Bukkit.getConsoleSender:()Lorg/bukkit/command/ConsoleCommandSender;
        //   226: new             Ljava/lang/StringBuilder;
        //   229: dup            
        //   230: invokespecial   java/lang/StringBuilder.<init>:()V
        //   233: getstatic       org/bukkit/ChatColor.DARK_RED:Lorg/bukkit/ChatColor;
        //   236: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   239: ldc             "[packetevents] Failed to locate the netty package location for your server version. Searching..."
        //   241: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   244: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   247: invokeinterface org/bukkit/command/ConsoleCommandSender.sendMessage:(Ljava/lang/String;)V
        //   252: lload_1        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: ifle            314
        //   258: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   261: aload           31
        //   263: ifnull          311
        //   266: ifeq            303
        //   269: goto            276
        //   272: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   275: athrow         
        //   276: iconst_0       
        //   277: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   280: aload           34
        //   282: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyPrefix:Ljava/lang/String;
        //   285: lload_1        
        //   286: lconst_0       
        //   287: lcmp           
        //   288: ifle            458
        //   291: aload           31
        //   293: ifnonnull       319
        //   296: goto            303
        //   299: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   302: athrow         
        //   303: iconst_1       
        //   304: goto            311
        //   307: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   310: athrow         
        //   311: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   314: aload           33
        //   316: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyPrefix:Ljava/lang/String;
        //   319: ldc             "buffer.ByteBuf"
        //   321: iconst_1       
        //   322: anewarray       Ljava/lang/Object;
        //   325: dup_x1         
        //   326: swap           
        //   327: iconst_0       
        //   328: swap           
        //   329: aastore        
        //   330: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/Class;
        //   333: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.byteBufClass:Ljava/lang/Class;
        //   336: ldc             "channel.Channel"
        //   338: iconst_1       
        //   339: anewarray       Ljava/lang/Object;
        //   342: dup_x1         
        //   343: swap           
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/Class;
        //   350: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyChannelClass:Ljava/lang/Class;
        //   353: ldc             "channel.ChannelFuture"
        //   355: iconst_1       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x1         
        //   360: swap           
        //   361: iconst_0       
        //   362: swap           
        //   363: aastore        
        //   364: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/Class;
        //   367: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.channelFutureClass:Ljava/lang/Class;
        //   370: ldc             "CraftWorld"
        //   372: iconst_1       
        //   373: anewarray       Ljava/lang/Object;
        //   376: dup_x1         
        //   377: swap           
        //   378: iconst_0       
        //   379: swap           
        //   380: aastore        
        //   381: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //   384: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftWorldClass:Ljava/lang/Class;
        //   387: ldc             "entity.CraftPlayer"
        //   389: iconst_1       
        //   390: anewarray       Ljava/lang/Object;
        //   393: dup_x1         
        //   394: swap           
        //   395: iconst_0       
        //   396: swap           
        //   397: aastore        
        //   398: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //   401: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftPlayerClass:Ljava/lang/Class;
        //   404: ldc_w           "CraftServer"
        //   407: iconst_1       
        //   408: anewarray       Ljava/lang/Object;
        //   411: dup_x1         
        //   412: swap           
        //   413: iconst_0       
        //   414: swap           
        //   415: aastore        
        //   416: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //   419: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftServerClass:Ljava/lang/Class;
        //   422: ldc_w           "entity.CraftEntity"
        //   425: iconst_1       
        //   426: anewarray       Ljava/lang/Object;
        //   429: dup_x1         
        //   430: swap           
        //   431: iconst_0       
        //   432: swap           
        //   433: aastore        
        //   434: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //   437: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftEntityClass:Ljava/lang/Class;
        //   440: ldc_w           "inventory.CraftItemStack"
        //   443: iconst_1       
        //   444: anewarray       Ljava/lang/Object;
        //   447: dup_x1         
        //   448: swap           
        //   449: iconst_0       
        //   450: swap           
        //   451: aastore        
        //   452: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //   455: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftItemStackClass:Ljava/lang/Class;
        //   458: goto            468
        //   461: astore          35
        //   463: aload           35
        //   465: invokevirtual   java/lang/ClassNotFoundException.printStackTrace:()V
        //   468: ldc_w           "Entity"
        //   471: iconst_1       
        //   472: anewarray       Ljava/lang/Object;
        //   475: dup_x1         
        //   476: swap           
        //   477: iconst_0       
        //   478: swap           
        //   479: aastore        
        //   480: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   483: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   486: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   489: aload           31
        //   491: lload_1        
        //   492: lconst_0       
        //   493: lcmp           
        //   494: iflt            558
        //   497: ifnull          556
        //   500: ifnonnull       535
        //   503: goto            510
        //   506: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   509: athrow         
        //   510: ldc_w           "world.entity.Entity"
        //   513: iconst_1       
        //   514: anewarray       Ljava/lang/Object;
        //   517: dup_x1         
        //   518: swap           
        //   519: iconst_0       
        //   520: swap           
        //   521: aastore        
        //   522: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   525: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   528: goto            535
        //   531: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   534: athrow         
        //   535: ldc_w           "AxisAlignedBB"
        //   538: iconst_1       
        //   539: anewarray       Ljava/lang/Object;
        //   542: dup_x1         
        //   543: swap           
        //   544: iconst_0       
        //   545: swap           
        //   546: aastore        
        //   547: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   550: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.boundingBoxClass:Ljava/lang/Class;
        //   553: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.boundingBoxClass:Ljava/lang/Class;
        //   556: aload           31
        //   558: lload_1        
        //   559: lconst_0       
        //   560: lcmp           
        //   561: ifle            662
        //   564: ifnull          660
        //   567: ifnonnull       602
        //   570: goto            577
        //   573: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   576: athrow         
        //   577: ldc_w           "world.phys.AxisAlignedBB"
        //   580: iconst_1       
        //   581: anewarray       Ljava/lang/Object;
        //   584: dup_x1         
        //   585: swap           
        //   586: iconst_0       
        //   587: swap           
        //   588: aastore        
        //   589: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   592: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.boundingBoxClass:Ljava/lang/Class;
        //   595: goto            602
        //   598: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   601: athrow         
        //   602: lload           17
        //   604: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   607: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.boundingBoxClass:Ljava/lang/Class;
        //   610: iconst_0       
        //   611: iconst_1       
        //   612: iconst_5       
        //   613: anewarray       Ljava/lang/Object;
        //   616: dup_x1         
        //   617: swap           
        //   618: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   621: iconst_4       
        //   622: swap           
        //   623: aastore        
        //   624: dup_x1         
        //   625: swap           
        //   626: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   629: iconst_3       
        //   630: swap           
        //   631: aastore        
        //   632: dup_x1         
        //   633: swap           
        //   634: iconst_2       
        //   635: swap           
        //   636: aastore        
        //   637: dup_x1         
        //   638: swap           
        //   639: iconst_1       
        //   640: swap           
        //   641: aastore        
        //   642: dup_x2         
        //   643: dup_x2         
        //   644: pop            
        //   645: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   648: iconst_0       
        //   649: swap           
        //   650: aastore        
        //   651: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   654: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityBoundingBoxField:Ljava/lang/reflect/Field;
        //   657: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   660: aload           31
        //   662: lload_1        
        //   663: lconst_0       
        //   664: lcmp           
        //   665: ifle            756
        //   668: ifnull          754
        //   671: ifnull          733
        //   674: goto            681
        //   677: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   680: athrow         
        //   681: lload_3        
        //   682: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //   685: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftEntityClass:Ljava/lang/Class;
        //   688: iconst_0       
        //   689: iconst_4       
        //   690: anewarray       Ljava/lang/Object;
        //   693: dup_x1         
        //   694: swap           
        //   695: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   698: iconst_3       
        //   699: swap           
        //   700: aastore        
        //   701: dup_x1         
        //   702: swap           
        //   703: iconst_2       
        //   704: swap           
        //   705: aastore        
        //   706: dup_x1         
        //   707: swap           
        //   708: iconst_1       
        //   709: swap           
        //   710: aastore        
        //   711: dup_x2         
        //   712: dup_x2         
        //   713: pop            
        //   714: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   717: iconst_0       
        //   718: swap           
        //   719: aastore        
        //   720: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   723: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBukkitEntity:Ljava/lang/reflect/Method;
        //   726: goto            733
        //   729: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   732: athrow         
        //   733: ldc_w           "MinecraftServer"
        //   736: iconst_1       
        //   737: anewarray       Ljava/lang/Object;
        //   740: dup_x1         
        //   741: swap           
        //   742: iconst_0       
        //   743: swap           
        //   744: aastore        
        //   745: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   748: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //   751: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //   754: aload           31
        //   756: lload_1        
        //   757: lconst_0       
        //   758: lcmp           
        //   759: ifle            823
        //   762: ifnull          821
        //   765: ifnonnull       800
        //   768: goto            775
        //   771: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   774: athrow         
        //   775: ldc_w           "server.MinecraftServer"
        //   778: iconst_1       
        //   779: anewarray       Ljava/lang/Object;
        //   782: dup_x1         
        //   783: swap           
        //   784: iconst_0       
        //   785: swap           
        //   786: aastore        
        //   787: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   790: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //   793: goto            800
        //   796: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   799: athrow         
        //   800: ldc_w           "EntityPlayer"
        //   803: iconst_1       
        //   804: anewarray       Ljava/lang/Object;
        //   807: dup_x1         
        //   808: swap           
        //   809: iconst_0       
        //   810: swap           
        //   811: aastore        
        //   812: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   815: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityPlayerClass:Ljava/lang/Class;
        //   818: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityPlayerClass:Ljava/lang/Class;
        //   821: aload           31
        //   823: lload_1        
        //   824: lconst_0       
        //   825: lcmp           
        //   826: ifle            890
        //   829: ifnull          888
        //   832: ifnonnull       867
        //   835: goto            842
        //   838: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   841: athrow         
        //   842: ldc_w           "server.level.EntityPlayer"
        //   845: iconst_1       
        //   846: anewarray       Ljava/lang/Object;
        //   849: dup_x1         
        //   850: swap           
        //   851: iconst_0       
        //   852: swap           
        //   853: aastore        
        //   854: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   857: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityPlayerClass:Ljava/lang/Class;
        //   860: goto            867
        //   863: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   866: athrow         
        //   867: ldc_w           "EntityHuman"
        //   870: iconst_1       
        //   871: anewarray       Ljava/lang/Object;
        //   874: dup_x1         
        //   875: swap           
        //   876: iconst_0       
        //   877: swap           
        //   878: aastore        
        //   879: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   882: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityHumanClass:Ljava/lang/Class;
        //   885: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityHumanClass:Ljava/lang/Class;
        //   888: aload           31
        //   890: lload_1        
        //   891: lconst_0       
        //   892: lcmp           
        //   893: ifle            957
        //   896: ifnull          955
        //   899: ifnonnull       934
        //   902: goto            909
        //   905: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   908: athrow         
        //   909: ldc_w           "world.entity.player.EntityHuman"
        //   912: iconst_1       
        //   913: anewarray       Ljava/lang/Object;
        //   916: dup_x1         
        //   917: swap           
        //   918: iconst_0       
        //   919: swap           
        //   920: aastore        
        //   921: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   924: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityHumanClass:Ljava/lang/Class;
        //   927: goto            934
        //   930: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   933: athrow         
        //   934: ldc_w           "PlayerConnection"
        //   937: iconst_1       
        //   938: anewarray       Ljava/lang/Object;
        //   941: dup_x1         
        //   942: swap           
        //   943: iconst_0       
        //   944: swap           
        //   945: aastore        
        //   946: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   949: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerConnectionClass:Ljava/lang/Class;
        //   952: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerConnectionClass:Ljava/lang/Class;
        //   955: aload           31
        //   957: lload_1        
        //   958: lconst_0       
        //   959: lcmp           
        //   960: iflt            1042
        //   963: ifnull          1040
        //   966: ifnonnull       1019
        //   969: goto            976
        //   972: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   975: athrow         
        //   976: ldc_w           "server.network.PlayerConnection"
        //   979: iconst_1       
        //   980: anewarray       Ljava/lang/Object;
        //   983: dup_x1         
        //   984: swap           
        //   985: iconst_0       
        //   986: swap           
        //   987: aastore        
        //   988: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   991: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerConnectionClass:Ljava/lang/Class;
        //   994: ldc_w           "server.network.ServerCommonPacketListenerImpl"
        //   997: iconst_1       
        //   998: anewarray       Ljava/lang/Object;
        //  1001: dup_x1         
        //  1002: swap           
        //  1003: iconst_0       
        //  1004: swap           
        //  1005: aastore        
        //  1006: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1009: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.SERVER_COMMON_PACKETLISTENER_IMPL_CLASS:Ljava/lang/Class;
        //  1012: goto            1019
        //  1015: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1018: athrow         
        //  1019: ldc_w           "ServerConnection"
        //  1022: iconst_1       
        //  1023: anewarray       Ljava/lang/Object;
        //  1026: dup_x1         
        //  1027: swap           
        //  1028: iconst_0       
        //  1029: swap           
        //  1030: aastore        
        //  1031: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1034: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.serverConnectionClass:Ljava/lang/Class;
        //  1037: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.serverConnectionClass:Ljava/lang/Class;
        //  1040: aload           31
        //  1042: lload_1        
        //  1043: lconst_0       
        //  1044: lcmp           
        //  1045: ifle            1109
        //  1048: ifnull          1107
        //  1051: ifnonnull       1086
        //  1054: goto            1061
        //  1057: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1060: athrow         
        //  1061: ldc_w           "server.network.ServerConnection"
        //  1064: iconst_1       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x1         
        //  1069: swap           
        //  1070: iconst_0       
        //  1071: swap           
        //  1072: aastore        
        //  1073: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1076: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.serverConnectionClass:Ljava/lang/Class;
        //  1079: goto            1086
        //  1082: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1085: athrow         
        //  1086: ldc_w           "ItemStack"
        //  1089: iconst_1       
        //  1090: anewarray       Ljava/lang/Object;
        //  1093: dup_x1         
        //  1094: swap           
        //  1095: iconst_0       
        //  1096: swap           
        //  1097: aastore        
        //  1098: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1101: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  1104: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  1107: aload           31
        //  1109: lload_1        
        //  1110: lconst_0       
        //  1111: lcmp           
        //  1112: iflt            1176
        //  1115: ifnull          1174
        //  1118: ifnonnull       1153
        //  1121: goto            1128
        //  1124: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1127: athrow         
        //  1128: ldc_w           "world.item.ItemStack"
        //  1131: iconst_1       
        //  1132: anewarray       Ljava/lang/Object;
        //  1135: dup_x1         
        //  1136: swap           
        //  1137: iconst_0       
        //  1138: swap           
        //  1139: aastore        
        //  1140: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1143: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  1146: goto            1153
        //  1149: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1152: athrow         
        //  1153: ldc_w           "NetworkManager"
        //  1156: iconst_1       
        //  1157: anewarray       Ljava/lang/Object;
        //  1160: dup_x1         
        //  1161: swap           
        //  1162: iconst_0       
        //  1163: swap           
        //  1164: aastore        
        //  1165: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1168: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //  1171: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //  1174: aload           31
        //  1176: lload_1        
        //  1177: lconst_0       
        //  1178: lcmp           
        //  1179: ifle            1243
        //  1182: ifnull          1241
        //  1185: ifnonnull       1220
        //  1188: goto            1195
        //  1191: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1194: athrow         
        //  1195: ldc_w           "network.NetworkManager"
        //  1198: iconst_1       
        //  1199: anewarray       Ljava/lang/Object;
        //  1202: dup_x1         
        //  1203: swap           
        //  1204: iconst_0       
        //  1205: swap           
        //  1206: aastore        
        //  1207: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1210: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //  1213: goto            1220
        //  1216: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1219: athrow         
        //  1220: ldc_w           "MobEffectList"
        //  1223: iconst_1       
        //  1224: anewarray       Ljava/lang/Object;
        //  1227: dup_x1         
        //  1228: swap           
        //  1229: iconst_0       
        //  1230: swap           
        //  1231: aastore        
        //  1232: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1235: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  1238: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  1241: aload           31
        //  1243: lload_1        
        //  1244: lconst_0       
        //  1245: lcmp           
        //  1246: iflt            1310
        //  1249: ifnull          1308
        //  1252: ifnonnull       1287
        //  1255: goto            1262
        //  1258: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1261: athrow         
        //  1262: ldc_w           "world.effect.MobEffectList"
        //  1265: iconst_1       
        //  1266: anewarray       Ljava/lang/Object;
        //  1269: dup_x1         
        //  1270: swap           
        //  1271: iconst_0       
        //  1272: swap           
        //  1273: aastore        
        //  1274: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1277: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  1280: goto            1287
        //  1283: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1286: athrow         
        //  1287: ldc_w           "PlayerInteractManager"
        //  1290: iconst_1       
        //  1291: anewarray       Ljava/lang/Object;
        //  1294: dup_x1         
        //  1295: swap           
        //  1296: iconst_0       
        //  1297: swap           
        //  1298: aastore        
        //  1299: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1302: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerInteractManagerClass:Ljava/lang/Class;
        //  1305: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerInteractManagerClass:Ljava/lang/Class;
        //  1308: aload           31
        //  1310: lload_1        
        //  1311: lconst_0       
        //  1312: lcmp           
        //  1313: iflt            1377
        //  1316: ifnull          1375
        //  1319: ifnonnull       1354
        //  1322: goto            1329
        //  1325: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1328: athrow         
        //  1329: ldc_w           "server.level.PlayerInteractManager"
        //  1332: iconst_1       
        //  1333: anewarray       Ljava/lang/Object;
        //  1336: dup_x1         
        //  1337: swap           
        //  1338: iconst_0       
        //  1339: swap           
        //  1340: aastore        
        //  1341: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1344: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerInteractManagerClass:Ljava/lang/Class;
        //  1347: goto            1354
        //  1350: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1353: athrow         
        //  1354: ldc_w           "Block"
        //  1357: iconst_1       
        //  1358: anewarray       Ljava/lang/Object;
        //  1361: dup_x1         
        //  1362: swap           
        //  1363: iconst_0       
        //  1364: swap           
        //  1365: aastore        
        //  1366: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1369: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //  1372: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //  1375: aload           31
        //  1377: lload_1        
        //  1378: lconst_0       
        //  1379: lcmp           
        //  1380: ifle            1444
        //  1383: ifnull          1442
        //  1386: ifnonnull       1421
        //  1389: goto            1396
        //  1392: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1395: athrow         
        //  1396: ldc_w           "world.level.block.Block"
        //  1399: iconst_1       
        //  1400: anewarray       Ljava/lang/Object;
        //  1403: dup_x1         
        //  1404: swap           
        //  1405: iconst_0       
        //  1406: swap           
        //  1407: aastore        
        //  1408: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1411: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //  1414: goto            1421
        //  1417: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1420: athrow         
        //  1421: ldc_w           "IBlockData"
        //  1424: iconst_1       
        //  1425: anewarray       Ljava/lang/Object;
        //  1428: dup_x1         
        //  1429: swap           
        //  1430: iconst_0       
        //  1431: swap           
        //  1432: aastore        
        //  1433: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1436: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //  1439: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //  1442: aload           31
        //  1444: lload_1        
        //  1445: lconst_0       
        //  1446: lcmp           
        //  1447: ifle            1511
        //  1450: ifnull          1509
        //  1453: ifnonnull       1488
        //  1456: goto            1463
        //  1459: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1462: athrow         
        //  1463: ldc_w           "world.level.block.state.IBlockData"
        //  1466: iconst_1       
        //  1467: anewarray       Ljava/lang/Object;
        //  1470: dup_x1         
        //  1471: swap           
        //  1472: iconst_0       
        //  1473: swap           
        //  1474: aastore        
        //  1475: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1478: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iBlockDataClass:Ljava/lang/Class;
        //  1481: goto            1488
        //  1484: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1487: athrow         
        //  1488: ldc_w           "World"
        //  1491: iconst_1       
        //  1492: anewarray       Ljava/lang/Object;
        //  1495: dup_x1         
        //  1496: swap           
        //  1497: iconst_0       
        //  1498: swap           
        //  1499: aastore        
        //  1500: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1503: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //  1506: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //  1509: aload           31
        //  1511: lload_1        
        //  1512: lconst_0       
        //  1513: lcmp           
        //  1514: ifle            1578
        //  1517: ifnull          1576
        //  1520: ifnonnull       1555
        //  1523: goto            1530
        //  1526: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1529: athrow         
        //  1530: ldc_w           "world.level.World"
        //  1533: iconst_1       
        //  1534: anewarray       Ljava/lang/Object;
        //  1537: dup_x1         
        //  1538: swap           
        //  1539: iconst_0       
        //  1540: swap           
        //  1541: aastore        
        //  1542: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1545: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsWorldClass:Ljava/lang/Class;
        //  1548: goto            1555
        //  1551: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1554: athrow         
        //  1555: ldc_w           "SoundEffect"
        //  1558: iconst_1       
        //  1559: anewarray       Ljava/lang/Object;
        //  1562: dup_x1         
        //  1563: swap           
        //  1564: iconst_0       
        //  1565: swap           
        //  1566: aastore        
        //  1567: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1570: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //  1573: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //  1576: aload           31
        //  1578: lload_1        
        //  1579: lconst_0       
        //  1580: lcmp           
        //  1581: ifle            1645
        //  1584: ifnull          1643
        //  1587: ifnonnull       1622
        //  1590: goto            1597
        //  1593: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1596: athrow         
        //  1597: ldc_w           "sounds.SoundEffect"
        //  1600: iconst_1       
        //  1601: anewarray       Ljava/lang/Object;
        //  1604: dup_x1         
        //  1605: swap           
        //  1606: iconst_0       
        //  1607: swap           
        //  1608: aastore        
        //  1609: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1612: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.soundEffectClass:Ljava/lang/Class;
        //  1615: goto            1622
        //  1618: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1621: athrow         
        //  1622: ldc_w           "MinecraftKey"
        //  1625: iconst_1       
        //  1626: anewarray       Ljava/lang/Object;
        //  1629: dup_x1         
        //  1630: swap           
        //  1631: iconst_0       
        //  1632: swap           
        //  1633: aastore        
        //  1634: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1637: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //  1640: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //  1643: aload           31
        //  1645: lload_1        
        //  1646: lconst_0       
        //  1647: lcmp           
        //  1648: iflt            1712
        //  1651: ifnull          1710
        //  1654: ifnonnull       1689
        //  1657: goto            1664
        //  1660: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1663: athrow         
        //  1664: ldc_w           "resources.MinecraftKey"
        //  1667: iconst_1       
        //  1668: anewarray       Ljava/lang/Object;
        //  1671: dup_x1         
        //  1672: swap           
        //  1673: iconst_0       
        //  1674: swap           
        //  1675: aastore        
        //  1676: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1679: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //  1682: goto            1689
        //  1685: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1688: athrow         
        //  1689: ldc_w           "WorldServer"
        //  1692: iconst_1       
        //  1693: anewarray       Ljava/lang/Object;
        //  1696: dup_x1         
        //  1697: swap           
        //  1698: iconst_0       
        //  1699: swap           
        //  1700: aastore        
        //  1701: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1704: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldServerClass:Ljava/lang/Class;
        //  1707: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldServerClass:Ljava/lang/Class;
        //  1710: aload           31
        //  1712: lload_1        
        //  1713: lconst_0       
        //  1714: lcmp           
        //  1715: ifle            1779
        //  1718: ifnull          1777
        //  1721: ifnonnull       1756
        //  1724: goto            1731
        //  1727: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1730: athrow         
        //  1731: ldc_w           "server.level.WorldServer"
        //  1734: iconst_1       
        //  1735: anewarray       Ljava/lang/Object;
        //  1738: dup_x1         
        //  1739: swap           
        //  1740: iconst_0       
        //  1741: swap           
        //  1742: aastore        
        //  1743: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1746: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldServerClass:Ljava/lang/Class;
        //  1749: goto            1756
        //  1752: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1755: athrow         
        //  1756: ldc_w           "DataWatcher"
        //  1759: iconst_1       
        //  1760: anewarray       Ljava/lang/Object;
        //  1763: dup_x1         
        //  1764: swap           
        //  1765: iconst_0       
        //  1766: swap           
        //  1767: aastore        
        //  1768: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1771: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  1774: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  1777: aload           31
        //  1779: ifnull          1893
        //  1782: ifnonnull       1872
        //  1785: goto            1792
        //  1788: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1791: athrow         
        //  1792: ldc_w           "network.syncher.DataWatcher"
        //  1795: iconst_1       
        //  1796: anewarray       Ljava/lang/Object;
        //  1799: dup_x1         
        //  1800: swap           
        //  1801: iconst_0       
        //  1802: swap           
        //  1803: aastore        
        //  1804: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1807: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  1810: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  1813: aload           31
        //  1815: lload_1        
        //  1816: lconst_0       
        //  1817: lcmp           
        //  1818: ifle            1895
        //  1821: ifnull          1893
        //  1824: goto            1831
        //  1827: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1830: athrow         
        //  1831: lload_1        
        //  1832: lconst_0       
        //  1833: lcmp           
        //  1834: ifle            1887
        //  1837: ifnonnull       1872
        //  1840: goto            1847
        //  1843: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1846: athrow         
        //  1847: ldc_w           "network.syncher.SynchedEntityData"
        //  1850: iconst_1       
        //  1851: anewarray       Ljava/lang/Object;
        //  1854: dup_x1         
        //  1855: swap           
        //  1856: iconst_0       
        //  1857: swap           
        //  1858: aastore        
        //  1859: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1862: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  1865: goto            1872
        //  1868: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1871: athrow         
        //  1872: ldc_w           "Item"
        //  1875: iconst_1       
        //  1876: anewarray       Ljava/lang/Object;
        //  1879: dup_x1         
        //  1880: swap           
        //  1881: iconst_0       
        //  1882: swap           
        //  1883: aastore        
        //  1884: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1887: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  1890: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  1893: aload           31
        //  1895: lload_1        
        //  1896: lconst_0       
        //  1897: lcmp           
        //  1898: ifle            1962
        //  1901: ifnull          1960
        //  1904: ifnonnull       1939
        //  1907: goto            1914
        //  1910: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1913: athrow         
        //  1914: ldc_w           "world.item.Item"
        //  1917: iconst_1       
        //  1918: anewarray       Ljava/lang/Object;
        //  1921: dup_x1         
        //  1922: swap           
        //  1923: iconst_0       
        //  1924: swap           
        //  1925: aastore        
        //  1926: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1929: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  1932: goto            1939
        //  1935: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1938: athrow         
        //  1939: ldc_w           "IMaterial"
        //  1942: iconst_1       
        //  1943: anewarray       Ljava/lang/Object;
        //  1946: dup_x1         
        //  1947: swap           
        //  1948: iconst_0       
        //  1949: swap           
        //  1950: aastore        
        //  1951: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1954: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iMaterialClass:Ljava/lang/Class;
        //  1957: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iMaterialClass:Ljava/lang/Class;
        //  1960: aload           31
        //  1962: lload_1        
        //  1963: lconst_0       
        //  1964: lcmp           
        //  1965: ifle            2029
        //  1968: ifnull          2027
        //  1971: ifnonnull       2006
        //  1974: goto            1981
        //  1977: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1980: athrow         
        //  1981: ldc_w           "world.level.IMaterial"
        //  1984: iconst_1       
        //  1985: anewarray       Ljava/lang/Object;
        //  1988: dup_x1         
        //  1989: swap           
        //  1990: iconst_0       
        //  1991: swap           
        //  1992: aastore        
        //  1993: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1996: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iMaterialClass:Ljava/lang/Class;
        //  1999: goto            2006
        //  2002: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2005: athrow         
        //  2006: ldc_w           "DedicatedServer"
        //  2009: iconst_1       
        //  2010: anewarray       Ljava/lang/Object;
        //  2013: dup_x1         
        //  2014: swap           
        //  2015: iconst_0       
        //  2016: swap           
        //  2017: aastore        
        //  2018: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2021: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dedicatedServerClass:Ljava/lang/Class;
        //  2024: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dedicatedServerClass:Ljava/lang/Class;
        //  2027: aload           31
        //  2029: lload_1        
        //  2030: lconst_0       
        //  2031: lcmp           
        //  2032: ifle            2096
        //  2035: ifnull          2094
        //  2038: ifnonnull       2073
        //  2041: goto            2048
        //  2044: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2047: athrow         
        //  2048: ldc_w           "server.dedicated.DedicatedServer"
        //  2051: iconst_1       
        //  2052: anewarray       Ljava/lang/Object;
        //  2055: dup_x1         
        //  2056: swap           
        //  2057: iconst_0       
        //  2058: swap           
        //  2059: aastore        
        //  2060: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2063: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dedicatedServerClass:Ljava/lang/Class;
        //  2066: goto            2073
        //  2069: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2072: athrow         
        //  2073: ldc_w           "PacketDataSerializer"
        //  2076: iconst_1       
        //  2077: anewarray       Ljava/lang/Object;
        //  2080: dup_x1         
        //  2081: swap           
        //  2082: iconst_0       
        //  2083: swap           
        //  2084: aastore        
        //  2085: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2088: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //  2091: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //  2094: aload           31
        //  2096: lload_1        
        //  2097: lconst_0       
        //  2098: lcmp           
        //  2099: iflt            2145
        //  2102: ifnull          2143
        //  2105: ifnonnull       2140
        //  2108: goto            2115
        //  2111: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2114: athrow         
        //  2115: ldc_w           "network.PacketDataSerializer"
        //  2118: iconst_1       
        //  2119: anewarray       Ljava/lang/Object;
        //  2122: dup_x1         
        //  2123: swap           
        //  2124: iconst_0       
        //  2125: swap           
        //  2126: aastore        
        //  2127: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2130: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //  2133: goto            2140
        //  2136: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2139: athrow         
        //  2140: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //  2143: aload           31
        //  2145: lload_1        
        //  2146: lconst_0       
        //  2147: lcmp           
        //  2148: ifle            2220
        //  2151: ifnull          2218
        //  2154: ifnull          2197
        //  2157: goto            2164
        //  2160: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2163: athrow         
        //  2164: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //  2167: iconst_1       
        //  2168: anewarray       Ljava/lang/Class;
        //  2171: dup            
        //  2172: iconst_0       
        //  2173: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.byteBufClass:Ljava/lang/Class;
        //  2176: aastore        
        //  2177: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  2180: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerConstructor:Ljava/lang/reflect/Constructor;
        //  2183: goto            2197
        //  2186: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2189: athrow         
        //  2190: astore          35
        //  2192: aload           35
        //  2194: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //  2197: ldc_w           "DimensionManager"
        //  2200: iconst_1       
        //  2201: anewarray       Ljava/lang/Object;
        //  2204: dup_x1         
        //  2205: swap           
        //  2206: iconst_0       
        //  2207: swap           
        //  2208: aastore        
        //  2209: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2212: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dimensionManagerClass:Ljava/lang/Class;
        //  2215: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dimensionManagerClass:Ljava/lang/Class;
        //  2218: aload           31
        //  2220: ifnull          2264
        //  2223: ifnonnull       2258
        //  2226: goto            2233
        //  2229: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2232: athrow         
        //  2233: ldc_w           "world.level.dimension.DimensionManager"
        //  2236: iconst_1       
        //  2237: anewarray       Ljava/lang/Object;
        //  2240: dup_x1         
        //  2241: swap           
        //  2242: iconst_0       
        //  2243: swap           
        //  2244: aastore        
        //  2245: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2248: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dimensionManagerClass:Ljava/lang/Class;
        //  2251: goto            2258
        //  2254: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2257: athrow         
        //  2258: ldc_w           "net.minecraft.util.com.mojang.authlib.GameProfile"
        //  2261: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  2264: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.gameProfileClass:Ljava/lang/Class;
        //  2267: goto            2291
        //  2270: astore          35
        //  2272: ldc_w           "com.mojang.authlib.GameProfile"
        //  2275: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  2278: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.gameProfileClass:Ljava/lang/Class;
        //  2281: goto            2291
        //  2284: astore          36
        //  2286: aload           36
        //  2288: invokevirtual   java/lang/ClassNotFoundException.printStackTrace:()V
        //  2291: ldc_w           "IChatBaseComponent"
        //  2294: iconst_1       
        //  2295: anewarray       Ljava/lang/Object;
        //  2298: dup_x1         
        //  2299: swap           
        //  2300: iconst_0       
        //  2301: swap           
        //  2302: aastore        
        //  2303: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2306: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  2309: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  2312: aload           31
        //  2314: ifnull          2428
        //  2317: ifnonnull       2407
        //  2320: goto            2327
        //  2323: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2326: athrow         
        //  2327: ldc_w           "network.chat.IChatBaseComponent"
        //  2330: iconst_1       
        //  2331: anewarray       Ljava/lang/Object;
        //  2334: dup_x1         
        //  2335: swap           
        //  2336: iconst_0       
        //  2337: swap           
        //  2338: aastore        
        //  2339: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2342: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  2345: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  2348: aload           31
        //  2350: lload_1        
        //  2351: lconst_0       
        //  2352: lcmp           
        //  2353: iflt            2430
        //  2356: ifnull          2428
        //  2359: goto            2366
        //  2362: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2365: athrow         
        //  2366: lload_1        
        //  2367: lconst_0       
        //  2368: lcmp           
        //  2369: ifle            2422
        //  2372: ifnonnull       2407
        //  2375: goto            2382
        //  2378: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2381: athrow         
        //  2382: ldc_w           "network.chat.Component"
        //  2385: iconst_1       
        //  2386: anewarray       Ljava/lang/Object;
        //  2389: dup_x1         
        //  2390: swap           
        //  2391: iconst_0       
        //  2392: swap           
        //  2393: aastore        
        //  2394: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2397: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  2400: goto            2407
        //  2403: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2406: athrow         
        //  2407: ldc_w           "TileEntityCommand"
        //  2410: iconst_1       
        //  2411: anewarray       Ljava/lang/Object;
        //  2414: dup_x1         
        //  2415: swap           
        //  2416: iconst_0       
        //  2417: swap           
        //  2418: aastore        
        //  2419: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2422: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.tileEntityCommandClass:Ljava/lang/Class;
        //  2425: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.tileEntityCommandClass:Ljava/lang/Class;
        //  2428: aload           31
        //  2430: lload_1        
        //  2431: lconst_0       
        //  2432: lcmp           
        //  2433: iflt            2571
        //  2436: ifnull          2569
        //  2439: ifnonnull       2474
        //  2442: goto            2449
        //  2445: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2448: athrow         
        //  2449: ldc_w           "world.level.block.entity.TileEntityCommand"
        //  2452: iconst_1       
        //  2453: anewarray       Ljava/lang/Object;
        //  2456: dup_x1         
        //  2457: swap           
        //  2458: iconst_0       
        //  2459: swap           
        //  2460: aastore        
        //  2461: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2464: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.tileEntityCommandClass:Ljava/lang/Class;
        //  2467: goto            2474
        //  2470: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2473: athrow         
        //  2474: lload           5
        //  2476: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.tileEntityCommandClass:Ljava/lang/Class;
        //  2479: iconst_0       
        //  2480: iconst_3       
        //  2481: anewarray       Ljava/lang/Object;
        //  2484: dup_x1         
        //  2485: swap           
        //  2486: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2489: iconst_2       
        //  2490: swap           
        //  2491: aastore        
        //  2492: dup_x1         
        //  2493: swap           
        //  2494: iconst_1       
        //  2495: swap           
        //  2496: aastore        
        //  2497: dup_x2         
        //  2498: dup_x2         
        //  2499: pop            
        //  2500: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2503: iconst_0       
        //  2504: swap           
        //  2505: aastore        
        //  2506: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2509: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.tileEntityCommandTypeClass:Ljava/lang/Class;
        //  2512: ldc_w           "com.mojang.datafixers.util.Either"
        //  2515: iconst_1       
        //  2516: anewarray       Ljava/lang/Object;
        //  2519: dup_x1         
        //  2520: swap           
        //  2521: iconst_0       
        //  2522: swap           
        //  2523: aastore        
        //  2524: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2527: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherClass:Ljava/lang/Class;
        //  2530: ldc_w           "net.minecraft.core.RegistryMaterials"
        //  2533: iconst_1       
        //  2534: anewarray       Ljava/lang/Object;
        //  2537: dup_x1         
        //  2538: swap           
        //  2539: iconst_0       
        //  2540: swap           
        //  2541: aastore        
        //  2542: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2545: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.registryMaterials:Ljava/lang/Class;
        //  2548: ldc_w           "net.minecraft.core.registries.BuiltInRegistries"
        //  2551: iconst_1       
        //  2552: anewarray       Ljava/lang/Object;
        //  2555: dup_x1         
        //  2556: swap           
        //  2557: iconst_0       
        //  2558: swap           
        //  2559: aastore        
        //  2560: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2563: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.builtInRegistriesClass:Ljava/lang/Class;
        //  2566: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.builtInRegistriesClass:Ljava/lang/Class;
        //  2569: aload           31
        //  2571: ifnull          2788
        //  2574: ifnull          2773
        //  2577: goto            2584
        //  2580: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2583: athrow         
        //  2584: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.builtInRegistriesClass:Ljava/lang/Class;
        //  2587: lload           11
        //  2589: ldc_w           "e"
        //  2592: iconst_3       
        //  2593: anewarray       Ljava/lang/Object;
        //  2596: dup_x1         
        //  2597: swap           
        //  2598: iconst_2       
        //  2599: swap           
        //  2600: aastore        
        //  2601: dup_x2         
        //  2602: dup_x2         
        //  2603: pop            
        //  2604: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2607: iconst_1       
        //  2608: swap           
        //  2609: aastore        
        //  2610: dup_x1         
        //  2611: swap           
        //  2612: iconst_0       
        //  2613: swap           
        //  2614: aastore        
        //  2615: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_I:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //  2618: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectsRegistryField:Ljava/lang/reflect/Field;
        //  2621: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.builtInRegistriesClass:Ljava/lang/Class;
        //  2624: lload           13
        //  2626: iconst_2       
        //  2627: anewarray       Ljava/lang/Object;
        //  2630: dup_x2         
        //  2631: dup_x2         
        //  2632: pop            
        //  2633: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2636: iconst_1       
        //  2637: swap           
        //  2638: aastore        
        //  2639: dup_x1         
        //  2640: swap           
        //  2641: iconst_0       
        //  2642: swap           
        //  2643: aastore        
        //  2644: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)[Ljava/lang/reflect/Field;
        //  2647: astore          35
        //  2649: aload           35
        //  2651: arraylength    
        //  2652: istore          36
        //  2654: iconst_0       
        //  2655: istore          37
        //  2657: iload           37
        //  2659: iload           36
        //  2661: if_icmpge       2773
        //  2664: aload           35
        //  2666: iload           37
        //  2668: aaload         
        //  2669: astore          38
        //  2671: aload           38
        //  2673: invokevirtual   java/lang/reflect/Field.getGenericType:()Ljava/lang/reflect/Type;
        //  2676: astore          39
        //  2678: aload           31
        //  2680: ifnull          2768
        //  2683: aload           39
        //  2685: instanceof      Ljava/lang/reflect/ParameterizedType;
        //  2688: ifeq            2758
        //  2691: goto            2698
        //  2694: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2697: athrow         
        //  2698: aload           39
        //  2700: checkcast       Ljava/lang/reflect/ParameterizedType;
        //  2703: astore          40
        //  2705: aload           31
        //  2707: lload_1        
        //  2708: lconst_0       
        //  2709: lcmp           
        //  2710: ifle            2770
        //  2713: ifnull          2768
        //  2716: aload           40
        //  2718: invokeinterface java/lang/reflect/ParameterizedType.getActualTypeArguments:()[Ljava/lang/reflect/Type;
        //  2723: iconst_0       
        //  2724: aaload         
        //  2725: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  2728: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //  2731: ifeq            2758
        //  2734: goto            2741
        //  2737: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2740: athrow         
        //  2741: aload           38
        //  2743: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectsRegistryField:Ljava/lang/reflect/Field;
        //  2746: aload           31
        //  2748: ifnonnull       2773
        //  2751: goto            2758
        //  2754: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2757: athrow         
        //  2758: iinc            37, 1
        //  2761: goto            2768
        //  2764: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2767: athrow         
        //  2768: aload           31
        //  2770: ifnonnull       2657
        //  2773: ldc_w           "BaseBlockPosition"
        //  2776: iconst_1       
        //  2777: anewarray       Ljava/lang/Object;
        //  2780: dup_x1         
        //  2781: swap           
        //  2782: iconst_0       
        //  2783: swap           
        //  2784: aastore        
        //  2785: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2788: astore          35
        //  2790: aload           35
        //  2792: aload           31
        //  2794: lload_1        
        //  2795: lconst_0       
        //  2796: lcmp           
        //  2797: ifle            2834
        //  2800: ifnull          2832
        //  2803: ifnonnull       2830
        //  2806: goto            2813
        //  2809: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2812: athrow         
        //  2813: ldc_w           "core.BaseBlockPosition"
        //  2816: iconst_1       
        //  2817: anewarray       Ljava/lang/Object;
        //  2820: dup_x1         
        //  2821: swap           
        //  2822: iconst_0       
        //  2823: swap           
        //  2824: aastore        
        //  2825: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2828: astore          35
        //  2830: aload           35
        //  2832: aload           31
        //  2834: lload_1        
        //  2835: lconst_0       
        //  2836: lcmp           
        //  2837: iflt            3018
        //  2840: ifnull          3016
        //  2843: ifnull          2995
        //  2846: goto            2853
        //  2849: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2852: athrow         
        //  2853: aload           35
        //  2855: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  2858: iconst_0       
        //  2859: lload           15
        //  2861: iconst_4       
        //  2862: anewarray       Ljava/lang/Object;
        //  2865: dup_x2         
        //  2866: dup_x2         
        //  2867: pop            
        //  2868: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2871: iconst_3       
        //  2872: swap           
        //  2873: aastore        
        //  2874: dup_x1         
        //  2875: swap           
        //  2876: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2879: iconst_2       
        //  2880: swap           
        //  2881: aastore        
        //  2882: dup_x1         
        //  2883: swap           
        //  2884: iconst_1       
        //  2885: swap           
        //  2886: aastore        
        //  2887: dup_x1         
        //  2888: swap           
        //  2889: iconst_0       
        //  2890: swap           
        //  2891: aastore        
        //  2892: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //  2895: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBaseBlockPosX:Ljava/lang/reflect/Field;
        //  2898: aload           35
        //  2900: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  2903: iconst_1       
        //  2904: lload           15
        //  2906: iconst_4       
        //  2907: anewarray       Ljava/lang/Object;
        //  2910: dup_x2         
        //  2911: dup_x2         
        //  2912: pop            
        //  2913: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2916: iconst_3       
        //  2917: swap           
        //  2918: aastore        
        //  2919: dup_x1         
        //  2920: swap           
        //  2921: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2924: iconst_2       
        //  2925: swap           
        //  2926: aastore        
        //  2927: dup_x1         
        //  2928: swap           
        //  2929: iconst_1       
        //  2930: swap           
        //  2931: aastore        
        //  2932: dup_x1         
        //  2933: swap           
        //  2934: iconst_0       
        //  2935: swap           
        //  2936: aastore        
        //  2937: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //  2940: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBaseBlockPosY:Ljava/lang/reflect/Field;
        //  2943: aload           35
        //  2945: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  2948: iconst_2       
        //  2949: lload           15
        //  2951: iconst_4       
        //  2952: anewarray       Ljava/lang/Object;
        //  2955: dup_x2         
        //  2956: dup_x2         
        //  2957: pop            
        //  2958: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2961: iconst_3       
        //  2962: swap           
        //  2963: aastore        
        //  2964: dup_x1         
        //  2965: swap           
        //  2966: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2969: iconst_2       
        //  2970: swap           
        //  2971: aastore        
        //  2972: dup_x1         
        //  2973: swap           
        //  2974: iconst_1       
        //  2975: swap           
        //  2976: aastore        
        //  2977: dup_x1         
        //  2978: swap           
        //  2979: iconst_0       
        //  2980: swap           
        //  2981: aastore        
        //  2982: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //  2985: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBaseBlockPosZ:Ljava/lang/reflect/Field;
        //  2988: goto            2995
        //  2991: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2994: athrow         
        //  2995: ldc_w           "Vec3D"
        //  2998: iconst_1       
        //  2999: anewarray       Ljava/lang/Object;
        //  3002: dup_x1         
        //  3003: swap           
        //  3004: iconst_0       
        //  3005: swap           
        //  3006: aastore        
        //  3007: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3010: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //  3013: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //  3016: aload           31
        //  3018: ifnull          3053
        //  3021: ifnonnull       3056
        //  3024: goto            3031
        //  3027: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3030: athrow         
        //  3031: ldc_w           "world.phys.Vec3D"
        //  3034: iconst_1       
        //  3035: anewarray       Ljava/lang/Object;
        //  3038: dup_x1         
        //  3039: swap           
        //  3040: iconst_0       
        //  3041: swap           
        //  3042: aastore        
        //  3043: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3046: goto            3053
        //  3049: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3052: athrow         
        //  3053: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //  3056: lload_1        
        //  3057: lconst_0       
        //  3058: lcmp           
        //  3059: ifle            3172
        //  3062: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //  3065: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_7_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //  3068: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //  3071: ifeq            3154
        //  3074: ldc_w           "BlockPosition"
        //  3077: iconst_1       
        //  3078: anewarray       Ljava/lang/Object;
        //  3081: dup_x1         
        //  3082: swap           
        //  3083: iconst_0       
        //  3084: swap           
        //  3085: aastore        
        //  3086: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3089: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  3092: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  3095: aload           31
        //  3097: lload_1        
        //  3098: lconst_0       
        //  3099: lcmp           
        //  3100: ifle            3177
        //  3103: ifnull          3175
        //  3106: goto            3113
        //  3109: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3112: athrow         
        //  3113: lload_1        
        //  3114: lconst_0       
        //  3115: lcmp           
        //  3116: ifle            3169
        //  3119: ifnonnull       3154
        //  3122: goto            3129
        //  3125: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3128: athrow         
        //  3129: ldc_w           "core.BlockPosition"
        //  3132: iconst_1       
        //  3133: anewarray       Ljava/lang/Object;
        //  3136: dup_x1         
        //  3137: swap           
        //  3138: iconst_0       
        //  3139: swap           
        //  3140: aastore        
        //  3141: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3144: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  3147: goto            3154
        //  3150: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3153: athrow         
        //  3154: ldc_w           "SectionPosition"
        //  3157: iconst_1       
        //  3158: anewarray       Ljava/lang/Object;
        //  3161: dup_x1         
        //  3162: swap           
        //  3163: iconst_0       
        //  3164: swap           
        //  3165: aastore        
        //  3166: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3169: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.sectionPositionClass:Ljava/lang/Class;
        //  3172: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.sectionPositionClass:Ljava/lang/Class;
        //  3175: aload           31
        //  3177: ifnull          3212
        //  3180: ifnonnull       3215
        //  3183: goto            3190
        //  3186: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3189: athrow         
        //  3190: ldc_w           "core.SectionPosition"
        //  3193: iconst_1       
        //  3194: anewarray       Ljava/lang/Object;
        //  3197: dup_x1         
        //  3198: swap           
        //  3199: iconst_0       
        //  3200: swap           
        //  3201: aastore        
        //  3202: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3205: goto            3212
        //  3208: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3211: athrow         
        //  3212: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.sectionPositionClass:Ljava/lang/Class;
        //  3215: lload_1        
        //  3216: lconst_0       
        //  3217: lcmp           
        //  3218: ifle            3251
        //  3221: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //  3224: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_14:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //  3227: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //  3230: ifeq            3307
        //  3233: ldc_w           "MovingObjectPositionBlock"
        //  3236: iconst_1       
        //  3237: anewarray       Ljava/lang/Object;
        //  3240: dup_x1         
        //  3241: swap           
        //  3242: iconst_0       
        //  3243: swap           
        //  3244: aastore        
        //  3245: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3248: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //  3251: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //  3254: aload           31
        //  3256: lload_1        
        //  3257: lconst_0       
        //  3258: lcmp           
        //  3259: iflt            3312
        //  3262: ifnull          3310
        //  3265: goto            3272
        //  3268: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3271: athrow         
        //  3272: ifnonnull       3307
        //  3275: goto            3282
        //  3278: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3281: athrow         
        //  3282: ldc_w           "world.phys.MovingObjectPositionBlock"
        //  3285: iconst_1       
        //  3286: anewarray       Ljava/lang/Object;
        //  3289: dup_x1         
        //  3290: swap           
        //  3291: iconst_0       
        //  3292: swap           
        //  3293: aastore        
        //  3294: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3297: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //  3300: goto            3307
        //  3303: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3306: athrow         
        //  3307: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  3310: aload           31
        //  3312: lload_1        
        //  3313: lconst_0       
        //  3314: lcmp           
        //  3315: ifle            3374
        //  3318: ifnull          3372
        //  3321: ifnull          3369
        //  3324: goto            3331
        //  3327: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3330: athrow         
        //  3331: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  3334: iconst_3       
        //  3335: anewarray       Ljava/lang/Class;
        //  3338: dup            
        //  3339: iconst_0       
        //  3340: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  3343: aastore        
        //  3344: dup            
        //  3345: iconst_1       
        //  3346: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  3349: aastore        
        //  3350: dup            
        //  3351: iconst_2       
        //  3352: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  3355: aastore        
        //  3356: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  3359: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosConstructor:Ljava/lang/reflect/Constructor;
        //  3362: goto            3369
        //  3365: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3368: athrow         
        //  3369: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //  3372: aload           31
        //  3374: lload_1        
        //  3375: lconst_0       
        //  3376: lcmp           
        //  3377: ifle            3443
        //  3380: ifnull          3441
        //  3383: ifnull          3438
        //  3386: goto            3393
        //  3389: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3392: athrow         
        //  3393: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //  3396: iconst_3       
        //  3397: anewarray       Ljava/lang/Class;
        //  3400: dup            
        //  3401: iconst_0       
        //  3402: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //  3405: aastore        
        //  3406: dup            
        //  3407: iconst_1       
        //  3408: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //  3411: aastore        
        //  3412: dup            
        //  3413: iconst_2       
        //  3414: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //  3417: aastore        
        //  3418: invokevirtual   java/lang/Class.getDeclaredConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  3421: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DConstructor:Ljava/lang/reflect/Constructor;
        //  3424: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DConstructor:Ljava/lang/reflect/Constructor;
        //  3427: iconst_1       
        //  3428: invokevirtual   java/lang/reflect/Constructor.setAccessible:(Z)V
        //  3431: goto            3438
        //  3434: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3437: athrow         
        //  3438: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  3441: aload           31
        //  3443: lload_1        
        //  3444: lconst_0       
        //  3445: lcmp           
        //  3446: iflt            3502
        //  3449: ifnull          3500
        //  3452: ifnull          3497
        //  3455: goto            3462
        //  3458: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3461: athrow         
        //  3462: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  3465: iconst_1       
        //  3466: anewarray       Ljava/lang/Class;
        //  3469: dup            
        //  3470: iconst_0       
        //  3471: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsEntityClass:Ljava/lang/Class;
        //  3474: aastore        
        //  3475: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  3478: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherConstructor:Ljava/lang/reflect/Constructor;
        //  3481: goto            3497
        //  3484: astore          36
        //  3486: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherClass:Ljava/lang/Class;
        //  3489: invokevirtual   java/lang/Class.getDeclaredConstructors:()[Ljava/lang/reflect/Constructor;
        //  3492: iconst_0       
        //  3493: aaload         
        //  3494: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.dataWatcherConstructor:Ljava/lang/reflect/Constructor;
        //  3497: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  3500: aload           31
        //  3502: lload_1        
        //  3503: lconst_0       
        //  3504: lcmp           
        //  3505: ifle            3526
        //  3508: ifnull          3524
        //  3511: ifnull          3558
        //  3514: goto            3521
        //  3517: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3520: athrow         
        //  3521: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iMaterialClass:Ljava/lang/Class;
        //  3524: aload           31
        //  3526: ifnull          3542
        //  3529: ifnull          3558
        //  3532: goto            3539
        //  3535: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3538: athrow         
        //  3539: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  3542: iconst_1       
        //  3543: anewarray       Ljava/lang/Class;
        //  3546: dup            
        //  3547: iconst_0       
        //  3548: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iMaterialClass:Ljava/lang/Class;
        //  3551: aastore        
        //  3552: invokevirtual   java/lang/Class.getDeclaredConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  3555: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.itemStackConstructor:Ljava/lang/reflect/Constructor;
        //  3558: goto            3568
        //  3561: astore          36
        //  3563: aload           36
        //  3565: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //  3568: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  3571: ldc_w           "getId"
        //  3574: iconst_1       
        //  3575: anewarray       Ljava/lang/Class;
        //  3578: dup            
        //  3579: iconst_0       
        //  3580: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  3583: aastore        
        //  3584: swap           
        //  3585: dup_x2         
        //  3586: pop            
        //  3587: dup2_x1        
        //  3588: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3591: swap           
        //  3592: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3595: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getItemId:Ljava/lang/reflect/Method;
        //  3598: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemClass:Ljava/lang/Class;
        //  3601: ldc_w           "getById"
        //  3604: iconst_1       
        //  3605: anewarray       Ljava/lang/Class;
        //  3608: dup            
        //  3609: iconst_0       
        //  3610: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  3613: aastore        
        //  3614: swap           
        //  3615: dup_x2         
        //  3616: pop            
        //  3617: dup2_x1        
        //  3618: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3621: swap           
        //  3622: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3625: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getItemById:Ljava/lang/reflect/Method;
        //  3628: goto            3633
        //  3631: astore          36
        //  3633: ldc_w           "EnumDirection"
        //  3636: iconst_1       
        //  3637: anewarray       Ljava/lang/Object;
        //  3640: dup_x1         
        //  3641: swap           
        //  3642: iconst_0       
        //  3643: swap           
        //  3644: aastore        
        //  3645: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3648: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //  3651: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //  3654: lload_1        
        //  3655: lconst_0       
        //  3656: lcmp           
        //  3657: ifle            3835
        //  3660: aload           31
        //  3662: ifnull          3835
        //  3665: ifnonnull       3700
        //  3668: goto            3675
        //  3671: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3674: athrow         
        //  3675: ldc_w           "core.EnumDirection"
        //  3678: iconst_1       
        //  3679: anewarray       Ljava/lang/Object;
        //  3682: dup_x1         
        //  3683: swap           
        //  3684: iconst_0       
        //  3685: swap           
        //  3686: aastore        
        //  3687: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3690: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //  3693: goto            3700
        //  3696: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3699: athrow         
        //  3700: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftPlayerClass:Ljava/lang/Class;
        //  3703: ldc_w           "getHandle"
        //  3706: iconst_0       
        //  3707: anewarray       Ljava/lang/Class;
        //  3710: swap           
        //  3711: dup_x2         
        //  3712: pop            
        //  3713: dup2_x1        
        //  3714: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3717: swap           
        //  3718: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3721: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getCraftPlayerHandle:Ljava/lang/reflect/Method;
        //  3724: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftEntityClass:Ljava/lang/Class;
        //  3727: ldc_w           "getHandle"
        //  3730: iconst_0       
        //  3731: anewarray       Ljava/lang/Class;
        //  3734: swap           
        //  3735: dup_x2         
        //  3736: pop            
        //  3737: dup2_x1        
        //  3738: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3741: swap           
        //  3742: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3745: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getCraftEntityHandle:Ljava/lang/reflect/Method;
        //  3748: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftWorldClass:Ljava/lang/Class;
        //  3751: ldc_w           "getHandle"
        //  3754: iconst_0       
        //  3755: anewarray       Ljava/lang/Class;
        //  3758: swap           
        //  3759: dup_x2         
        //  3760: pop            
        //  3761: dup2_x1        
        //  3762: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3765: swap           
        //  3766: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3769: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getCraftWorldHandle:Ljava/lang/reflect/Method;
        //  3772: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftItemStackClass:Ljava/lang/Class;
        //  3775: ldc_w           "asBukkitCopy"
        //  3778: iconst_1       
        //  3779: anewarray       Ljava/lang/Class;
        //  3782: dup            
        //  3783: iconst_0       
        //  3784: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nmsItemStackClass:Ljava/lang/Class;
        //  3787: aastore        
        //  3788: swap           
        //  3789: dup_x2         
        //  3790: pop            
        //  3791: dup2_x1        
        //  3792: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3795: swap           
        //  3796: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3799: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.asBukkitCopy:Ljava/lang/reflect/Method;
        //  3802: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftItemStackClass:Ljava/lang/Class;
        //  3805: ldc_w           "asNMSCopy"
        //  3808: iconst_1       
        //  3809: anewarray       Ljava/lang/Class;
        //  3812: dup            
        //  3813: iconst_0       
        //  3814: ldc_w           Lorg/bukkit/inventory/ItemStack;.class
        //  3817: aastore        
        //  3818: swap           
        //  3819: dup_x2         
        //  3820: pop            
        //  3821: dup2_x1        
        //  3822: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //  3825: swap           
        //  3826: invokevirtual   java/lang/Class.getMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //  3829: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.asNMSCopy:Ljava/lang/reflect/Method;
        //  3832: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  3835: ldc_w           "c"
        //  3838: ldc             Ljava/lang/String;.class
        //  3840: lload           9
        //  3842: iconst_4       
        //  3843: anewarray       Ljava/lang/Object;
        //  3846: dup_x2         
        //  3847: dup_x2         
        //  3848: pop            
        //  3849: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3852: iconst_3       
        //  3853: swap           
        //  3854: aastore        
        //  3855: dup_x1         
        //  3856: swap           
        //  3857: iconst_2       
        //  3858: swap           
        //  3859: aastore        
        //  3860: dup_x1         
        //  3861: swap           
        //  3862: iconst_1       
        //  3863: swap           
        //  3864: aastore        
        //  3865: dup_x1         
        //  3866: swap           
        //  3867: iconst_0       
        //  3868: swap           
        //  3869: aastore        
        //  3870: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  3873: lload_1        
        //  3874: lconst_0       
        //  3875: lcmp           
        //  3876: ifle            3890
        //  3879: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMessageMethod:Ljava/lang/reflect/Method;
        //  3882: aload           31
        //  3884: ifnull          4044
        //  3887: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMessageMethod:Ljava/lang/reflect/Method;
        //  3890: ifnonnull       4026
        //  3893: goto            3900
        //  3896: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3899: athrow         
        //  3900: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  3903: ldc_w           "Plain"
        //  3906: ldc             Ljava/lang/String;.class
        //  3908: lload           9
        //  3910: iconst_4       
        //  3911: anewarray       Ljava/lang/Object;
        //  3914: dup_x2         
        //  3915: dup_x2         
        //  3916: pop            
        //  3917: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3920: iconst_3       
        //  3921: swap           
        //  3922: aastore        
        //  3923: dup_x1         
        //  3924: swap           
        //  3925: iconst_2       
        //  3926: swap           
        //  3927: aastore        
        //  3928: dup_x1         
        //  3929: swap           
        //  3930: iconst_1       
        //  3931: swap           
        //  3932: aastore        
        //  3933: dup_x1         
        //  3934: swap           
        //  3935: iconst_0       
        //  3936: swap           
        //  3937: aastore        
        //  3938: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  3941: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMessageMethod:Ljava/lang/reflect/Method;
        //  3944: aload           31
        //  3946: ifnull          4044
        //  3949: goto            3956
        //  3952: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3955: athrow         
        //  3956: lload_1        
        //  3957: lconst_0       
        //  3958: lcmp           
        //  3959: ifle            4044
        //  3962: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMessageMethod:Ljava/lang/reflect/Method;
        //  3965: ifnonnull       4026
        //  3968: goto            3975
        //  3971: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  3974: athrow         
        //  3975: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  3978: ldc_w           "String"
        //  3981: ldc             Ljava/lang/String;.class
        //  3983: lload           9
        //  3985: iconst_4       
        //  3986: anewarray       Ljava/lang/Object;
        //  3989: dup_x2         
        //  3990: dup_x2         
        //  3991: pop            
        //  3992: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  3995: iconst_3       
        //  3996: swap           
        //  3997: aastore        
        //  3998: dup_x1         
        //  3999: swap           
        //  4000: iconst_2       
        //  4001: swap           
        //  4002: aastore        
        //  4003: dup_x1         
        //  4004: swap           
        //  4005: iconst_1       
        //  4006: swap           
        //  4007: aastore        
        //  4008: dup_x1         
        //  4009: swap           
        //  4010: iconst_0       
        //  4011: swap           
        //  4012: aastore        
        //  4013: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4016: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMessageMethod:Ljava/lang/reflect/Method;
        //  4019: goto            4026
        //  4022: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4025: athrow         
        //  4026: ldc_w           "ChatSerializer"
        //  4029: iconst_1       
        //  4030: anewarray       Ljava/lang/Object;
        //  4033: dup_x1         
        //  4034: swap           
        //  4035: iconst_0       
        //  4036: swap           
        //  4037: aastore        
        //  4038: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_t:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4041: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatSerializerClass:Ljava/lang/Class;
        //  4044: goto            4154
        //  4047: astore          36
        //  4049: lload           27
        //  4051: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  4054: ldc_w           "ChatSerializer"
        //  4057: iconst_3       
        //  4058: anewarray       Ljava/lang/Object;
        //  4061: dup_x1         
        //  4062: swap           
        //  4063: iconst_2       
        //  4064: swap           
        //  4065: aastore        
        //  4066: dup_x1         
        //  4067: swap           
        //  4068: iconst_1       
        //  4069: swap           
        //  4070: aastore        
        //  4071: dup_x2         
        //  4072: dup_x2         
        //  4073: pop            
        //  4074: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4077: iconst_0       
        //  4078: swap           
        //  4079: aastore        
        //  4080: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4083: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatSerializerClass:Ljava/lang/Class;
        //  4086: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatSerializerClass:Ljava/lang/Class;
        //  4089: aload           31
        //  4091: lload_1        
        //  4092: lconst_0       
        //  4093: lcmp           
        //  4094: ifle            4351
        //  4097: ifnull          4349
        //  4100: ifnonnull       4154
        //  4103: goto            4110
        //  4106: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4109: athrow         
        //  4110: lload           27
        //  4112: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.iChatBaseComponentClass:Ljava/lang/Class;
        //  4115: ldc_w           "Serializer"
        //  4118: iconst_3       
        //  4119: anewarray       Ljava/lang/Object;
        //  4122: dup_x1         
        //  4123: swap           
        //  4124: iconst_2       
        //  4125: swap           
        //  4126: aastore        
        //  4127: dup_x1         
        //  4128: swap           
        //  4129: iconst_1       
        //  4130: swap           
        //  4131: aastore        
        //  4132: dup_x2         
        //  4133: dup_x2         
        //  4134: pop            
        //  4135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4138: iconst_0       
        //  4139: swap           
        //  4140: aastore        
        //  4141: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4144: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatSerializerClass:Ljava/lang/Class;
        //  4147: goto            4154
        //  4150: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4153: athrow         
        //  4154: ldc_w           "util.CraftMagicNumbers"
        //  4157: iconst_1       
        //  4158: anewarray       Ljava/lang/Object;
        //  4161: dup_x1         
        //  4162: swap           
        //  4163: iconst_0       
        //  4164: swap           
        //  4165: aastore        
        //  4166: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_S:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4169: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftMagicNumbersClass:Ljava/lang/Class;
        //  4172: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatSerializerClass:Ljava/lang/Class;
        //  4175: iconst_0       
        //  4176: iconst_1       
        //  4177: anewarray       Ljava/lang/Class;
        //  4180: dup            
        //  4181: iconst_0       
        //  4182: ldc             Ljava/lang/String;.class
        //  4184: aastore        
        //  4185: lload           25
        //  4187: dup2_x1        
        //  4188: pop2           
        //  4189: iconst_4       
        //  4190: anewarray       Ljava/lang/Object;
        //  4193: dup_x1         
        //  4194: swap           
        //  4195: iconst_3       
        //  4196: swap           
        //  4197: aastore        
        //  4198: dup_x2         
        //  4199: dup_x2         
        //  4200: pop            
        //  4201: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4204: iconst_2       
        //  4205: swap           
        //  4206: aastore        
        //  4207: dup_x1         
        //  4208: swap           
        //  4209: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  4212: iconst_1       
        //  4213: swap           
        //  4214: aastore        
        //  4215: dup_x1         
        //  4216: swap           
        //  4217: iconst_0       
        //  4218: swap           
        //  4219: aastore        
        //  4220: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4223: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.chatFromStringMethod:Ljava/lang/reflect/Method;
        //  4226: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftMagicNumbersClass:Ljava/lang/Class;
        //  4229: lload           19
        //  4231: ldc_w           "getMaterial"
        //  4234: ldc_w           Lorg/bukkit/Material;.class
        //  4237: iconst_1       
        //  4238: anewarray       Ljava/lang/Class;
        //  4241: dup            
        //  4242: iconst_0       
        //  4243: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //  4246: aastore        
        //  4247: iconst_5       
        //  4248: anewarray       Ljava/lang/Object;
        //  4251: dup_x1         
        //  4252: swap           
        //  4253: iconst_4       
        //  4254: swap           
        //  4255: aastore        
        //  4256: dup_x1         
        //  4257: swap           
        //  4258: iconst_3       
        //  4259: swap           
        //  4260: aastore        
        //  4261: dup_x1         
        //  4262: swap           
        //  4263: iconst_2       
        //  4264: swap           
        //  4265: aastore        
        //  4266: dup_x2         
        //  4267: dup_x2         
        //  4268: pop            
        //  4269: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4272: iconst_1       
        //  4273: swap           
        //  4274: aastore        
        //  4275: dup_x1         
        //  4276: swap           
        //  4277: iconst_0       
        //  4278: swap           
        //  4279: aastore        
        //  4280: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_j:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4283: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMaterialFromNMSBlock:Ljava/lang/reflect/Method;
        //  4286: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftMagicNumbersClass:Ljava/lang/Class;
        //  4289: lload           19
        //  4291: ldc_w           "getBlock"
        //  4294: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockClass:Ljava/lang/Class;
        //  4297: iconst_1       
        //  4298: anewarray       Ljava/lang/Class;
        //  4301: dup            
        //  4302: iconst_0       
        //  4303: ldc_w           Lorg/bukkit/Material;.class
        //  4306: aastore        
        //  4307: iconst_5       
        //  4308: anewarray       Ljava/lang/Object;
        //  4311: dup_x1         
        //  4312: swap           
        //  4313: iconst_4       
        //  4314: swap           
        //  4315: aastore        
        //  4316: dup_x1         
        //  4317: swap           
        //  4318: iconst_3       
        //  4319: swap           
        //  4320: aastore        
        //  4321: dup_x1         
        //  4322: swap           
        //  4323: iconst_2       
        //  4324: swap           
        //  4325: aastore        
        //  4326: dup_x2         
        //  4327: dup_x2         
        //  4328: pop            
        //  4329: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4332: iconst_1       
        //  4333: swap           
        //  4334: aastore        
        //  4335: dup_x1         
        //  4336: swap           
        //  4337: iconst_0       
        //  4338: swap           
        //  4339: aastore        
        //  4340: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_j:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4343: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getNMSBlockFromMaterial:Ljava/lang/reflect/Method;
        //  4346: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //  4349: aload           31
        //  4351: ifnull          4367
        //  4354: ifnull          4382
        //  4357: goto            4364
        //  4360: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4363: athrow         
        //  4364: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //  4367: iconst_1       
        //  4368: anewarray       Ljava/lang/Class;
        //  4371: dup            
        //  4372: iconst_0       
        //  4373: ldc             Ljava/lang/String;.class
        //  4375: aastore        
        //  4376: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //  4379: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyConstructor:Ljava/lang/reflect/Constructor;
        //  4382: goto            4392
        //  4385: astore          36
        //  4387: aload           36
        //  4389: invokevirtual   java/lang/Exception.printStackTrace:()V
        //  4392: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  4395: aload           31
        //  4397: ifnull          4475
        //  4400: ifnull          4527
        //  4403: goto            4410
        //  4406: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4409: athrow         
        //  4410: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  4413: iconst_0       
        //  4414: iconst_1       
        //  4415: anewarray       Ljava/lang/Class;
        //  4418: dup            
        //  4419: iconst_0       
        //  4420: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  4423: aastore        
        //  4424: lload           25
        //  4426: dup2_x1        
        //  4427: pop2           
        //  4428: iconst_4       
        //  4429: anewarray       Ljava/lang/Object;
        //  4432: dup_x1         
        //  4433: swap           
        //  4434: iconst_3       
        //  4435: swap           
        //  4436: aastore        
        //  4437: dup_x2         
        //  4438: dup_x2         
        //  4439: pop            
        //  4440: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4443: iconst_2       
        //  4444: swap           
        //  4445: aastore        
        //  4446: dup_x1         
        //  4447: swap           
        //  4448: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  4451: iconst_1       
        //  4452: swap           
        //  4453: aastore        
        //  4454: dup_x1         
        //  4455: swap           
        //  4456: iconst_0       
        //  4457: swap           
        //  4458: aastore        
        //  4459: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4462: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMobEffectListId:Ljava/lang/reflect/Method;
        //  4465: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mobEffectListClass:Ljava/lang/Class;
        //  4468: goto            4475
        //  4471: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4474: athrow         
        //  4475: iconst_0       
        //  4476: iconst_1       
        //  4477: anewarray       Ljava/lang/Class;
        //  4480: dup            
        //  4481: iconst_0       
        //  4482: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4485: aastore        
        //  4486: lload           25
        //  4488: dup2_x1        
        //  4489: pop2           
        //  4490: iconst_4       
        //  4491: anewarray       Ljava/lang/Object;
        //  4494: dup_x1         
        //  4495: swap           
        //  4496: iconst_3       
        //  4497: swap           
        //  4498: aastore        
        //  4499: dup_x2         
        //  4500: dup_x2         
        //  4501: pop            
        //  4502: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4505: iconst_2       
        //  4506: swap           
        //  4507: aastore        
        //  4508: dup_x1         
        //  4509: swap           
        //  4510: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  4513: iconst_1       
        //  4514: swap           
        //  4515: aastore        
        //  4516: dup_x1         
        //  4517: swap           
        //  4518: iconst_0       
        //  4519: swap           
        //  4520: aastore        
        //  4521: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4524: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getMobEffectListById:Ljava/lang/reflect/Method;
        //  4527: goto            4537
        //  4530: astore          36
        //  4532: aload           36
        //  4534: invokevirtual   java/lang/Exception.printStackTrace:()V
        //  4537: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityPlayerClass:Ljava/lang/Class;
        //  4540: ldc_w           "ping"
        //  4543: dup2           
        //  4544: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //  4547: swap           
        //  4548: pop            
        //  4549: invokevirtual   java/lang/Class.getField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //  4552: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.entityPlayerPingField:Ljava/lang/reflect/Field;
        //  4555: goto            4560
        //  4558: astore          36
        //  4560: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4563: aload           31
        //  4565: lload_1        
        //  4566: lconst_0       
        //  4567: lcmp           
        //  4568: iflt            4959
        //  4571: ifnull          4957
        //  4574: ifnull          4954
        //  4577: goto            4584
        //  4580: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4583: athrow         
        //  4584: lload           23
        //  4586: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4589: ldc_w           "getX"
        //  4592: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4595: iconst_4       
        //  4596: anewarray       Ljava/lang/Object;
        //  4599: dup_x1         
        //  4600: swap           
        //  4601: iconst_3       
        //  4602: swap           
        //  4603: aastore        
        //  4604: dup_x1         
        //  4605: swap           
        //  4606: iconst_2       
        //  4607: swap           
        //  4608: aastore        
        //  4609: dup_x1         
        //  4610: swap           
        //  4611: iconst_1       
        //  4612: swap           
        //  4613: aastore        
        //  4614: dup_x2         
        //  4615: dup_x2         
        //  4616: pop            
        //  4617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4620: iconst_0       
        //  4621: swap           
        //  4622: aastore        
        //  4623: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4626: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosX:Ljava/lang/reflect/Method;
        //  4629: lload           23
        //  4631: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4634: ldc_w           "getY"
        //  4637: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4640: iconst_4       
        //  4641: anewarray       Ljava/lang/Object;
        //  4644: dup_x1         
        //  4645: swap           
        //  4646: iconst_3       
        //  4647: swap           
        //  4648: aastore        
        //  4649: dup_x1         
        //  4650: swap           
        //  4651: iconst_2       
        //  4652: swap           
        //  4653: aastore        
        //  4654: dup_x1         
        //  4655: swap           
        //  4656: iconst_1       
        //  4657: swap           
        //  4658: aastore        
        //  4659: dup_x2         
        //  4660: dup_x2         
        //  4661: pop            
        //  4662: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4665: iconst_0       
        //  4666: swap           
        //  4667: aastore        
        //  4668: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4671: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosY:Ljava/lang/reflect/Method;
        //  4674: lload           23
        //  4676: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4679: ldc_w           "getZ"
        //  4682: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4685: iconst_4       
        //  4686: anewarray       Ljava/lang/Object;
        //  4689: dup_x1         
        //  4690: swap           
        //  4691: iconst_3       
        //  4692: swap           
        //  4693: aastore        
        //  4694: dup_x1         
        //  4695: swap           
        //  4696: iconst_2       
        //  4697: swap           
        //  4698: aastore        
        //  4699: dup_x1         
        //  4700: swap           
        //  4701: iconst_1       
        //  4702: swap           
        //  4703: aastore        
        //  4704: dup_x2         
        //  4705: dup_x2         
        //  4706: pop            
        //  4707: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4710: iconst_0       
        //  4711: swap           
        //  4712: aastore        
        //  4713: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4716: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosZ:Ljava/lang/reflect/Method;
        //  4719: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosX:Ljava/lang/reflect/Method;
        //  4722: aload           31
        //  4724: lload_1        
        //  4725: lconst_0       
        //  4726: lcmp           
        //  4727: iflt            4813
        //  4730: ifnull          4811
        //  4733: goto            4740
        //  4736: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4739: athrow         
        //  4740: ifnonnull       4808
        //  4743: goto            4750
        //  4746: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4749: athrow         
        //  4750: lload           23
        //  4752: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4755: ldc_w           "u"
        //  4758: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4761: iconst_4       
        //  4762: anewarray       Ljava/lang/Object;
        //  4765: dup_x1         
        //  4766: swap           
        //  4767: iconst_3       
        //  4768: swap           
        //  4769: aastore        
        //  4770: dup_x1         
        //  4771: swap           
        //  4772: iconst_2       
        //  4773: swap           
        //  4774: aastore        
        //  4775: dup_x1         
        //  4776: swap           
        //  4777: iconst_1       
        //  4778: swap           
        //  4779: aastore        
        //  4780: dup_x2         
        //  4781: dup_x2         
        //  4782: pop            
        //  4783: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4786: iconst_0       
        //  4787: swap           
        //  4788: aastore        
        //  4789: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4792: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosX:Ljava/lang/reflect/Method;
        //  4795: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosX:Ljava/lang/reflect/Method;
        //  4798: ifnonnull       4808
        //  4801: goto            4808
        //  4804: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4807: athrow         
        //  4808: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosY:Ljava/lang/reflect/Method;
        //  4811: aload           31
        //  4813: lload_1        
        //  4814: lconst_0       
        //  4815: lcmp           
        //  4816: ifle            4889
        //  4819: ifnull          4887
        //  4822: ifnonnull       4884
        //  4825: goto            4832
        //  4828: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4831: athrow         
        //  4832: lload           23
        //  4834: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4837: ldc_w           "v"
        //  4840: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4843: iconst_4       
        //  4844: anewarray       Ljava/lang/Object;
        //  4847: dup_x1         
        //  4848: swap           
        //  4849: iconst_3       
        //  4850: swap           
        //  4851: aastore        
        //  4852: dup_x1         
        //  4853: swap           
        //  4854: iconst_2       
        //  4855: swap           
        //  4856: aastore        
        //  4857: dup_x1         
        //  4858: swap           
        //  4859: iconst_1       
        //  4860: swap           
        //  4861: aastore        
        //  4862: dup_x2         
        //  4863: dup_x2         
        //  4864: pop            
        //  4865: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4868: iconst_0       
        //  4869: swap           
        //  4870: aastore        
        //  4871: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4874: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosY:Ljava/lang/reflect/Method;
        //  4877: goto            4884
        //  4880: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4883: athrow         
        //  4884: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosZ:Ljava/lang/reflect/Method;
        //  4887: aload           31
        //  4889: ifnull          4951
        //  4892: ifnonnull       4954
        //  4895: goto            4902
        //  4898: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4901: athrow         
        //  4902: lload           23
        //  4904: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.blockPosClass:Ljava/lang/Class;
        //  4907: ldc_w           "w"
        //  4910: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  4913: iconst_4       
        //  4914: anewarray       Ljava/lang/Object;
        //  4917: dup_x1         
        //  4918: swap           
        //  4919: iconst_3       
        //  4920: swap           
        //  4921: aastore        
        //  4922: dup_x1         
        //  4923: swap           
        //  4924: iconst_2       
        //  4925: swap           
        //  4926: aastore        
        //  4927: dup_x1         
        //  4928: swap           
        //  4929: iconst_1       
        //  4930: swap           
        //  4931: aastore        
        //  4932: dup_x2         
        //  4933: dup_x2         
        //  4934: pop            
        //  4935: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  4938: iconst_0       
        //  4939: swap           
        //  4940: aastore        
        //  4941: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  4944: goto            4951
        //  4947: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4950: athrow         
        //  4951: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getBlockPosZ:Ljava/lang/reflect/Method;
        //  4954: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherClass:Ljava/lang/Class;
        //  4957: aload           31
        //  4959: lload_1        
        //  4960: lconst_0       
        //  4961: lcmp           
        //  4962: iflt            5080
        //  4965: ifnull          5078
        //  4968: ifnull          5075
        //  4971: goto            4978
        //  4974: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  4977: athrow         
        //  4978: lload           23
        //  4980: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherClass:Ljava/lang/Class;
        //  4983: ldc_w           "left"
        //  4986: ldc_w           Ljava/util/Optional;.class
        //  4989: iconst_4       
        //  4990: anewarray       Ljava/lang/Object;
        //  4993: dup_x1         
        //  4994: swap           
        //  4995: iconst_3       
        //  4996: swap           
        //  4997: aastore        
        //  4998: dup_x1         
        //  4999: swap           
        //  5000: iconst_2       
        //  5001: swap           
        //  5002: aastore        
        //  5003: dup_x1         
        //  5004: swap           
        //  5005: iconst_1       
        //  5006: swap           
        //  5007: aastore        
        //  5008: dup_x2         
        //  5009: dup_x2         
        //  5010: pop            
        //  5011: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5014: iconst_0       
        //  5015: swap           
        //  5016: aastore        
        //  5017: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  5020: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherLeft:Ljava/lang/reflect/Method;
        //  5023: lload           23
        //  5025: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherClass:Ljava/lang/Class;
        //  5028: ldc_w           "right"
        //  5031: ldc_w           Ljava/util/Optional;.class
        //  5034: iconst_4       
        //  5035: anewarray       Ljava/lang/Object;
        //  5038: dup_x1         
        //  5039: swap           
        //  5040: iconst_3       
        //  5041: swap           
        //  5042: aastore        
        //  5043: dup_x1         
        //  5044: swap           
        //  5045: iconst_2       
        //  5046: swap           
        //  5047: aastore        
        //  5048: dup_x1         
        //  5049: swap           
        //  5050: iconst_1       
        //  5051: swap           
        //  5052: aastore        
        //  5053: dup_x2         
        //  5054: dup_x2         
        //  5055: pop            
        //  5056: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5059: iconst_0       
        //  5060: swap           
        //  5061: aastore        
        //  5062: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  5065: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.mojangEitherRight:Ljava/lang/reflect/Method;
        //  5068: goto            5075
        //  5071: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5074: athrow         
        //  5075: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.registryMaterials:Ljava/lang/Class;
        //  5078: aload           31
        //  5080: lload_1        
        //  5081: lconst_0       
        //  5082: lcmp           
        //  5083: iflt            5255
        //  5086: ifnull          5253
        //  5089: ifnull          5232
        //  5092: goto            5099
        //  5095: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5098: athrow         
        //  5099: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.registryMaterials:Ljava/lang/Class;
        //  5102: lload           29
        //  5104: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  5107: iconst_0       
        //  5108: iconst_1       
        //  5109: iconst_5       
        //  5110: anewarray       Ljava/lang/Object;
        //  5113: dup_x1         
        //  5114: swap           
        //  5115: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  5118: iconst_4       
        //  5119: swap           
        //  5120: aastore        
        //  5121: dup_x1         
        //  5122: swap           
        //  5123: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  5126: iconst_3       
        //  5127: swap           
        //  5128: aastore        
        //  5129: dup_x1         
        //  5130: swap           
        //  5131: iconst_2       
        //  5132: swap           
        //  5133: aastore        
        //  5134: dup_x2         
        //  5135: dup_x2         
        //  5136: pop            
        //  5137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5140: iconst_1       
        //  5141: swap           
        //  5142: aastore        
        //  5143: dup_x1         
        //  5144: swap           
        //  5145: iconst_0       
        //  5146: swap           
        //  5147: aastore        
        //  5148: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_n:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  5151: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getRegistryId:Ljava/lang/reflect/Method;
        //  5154: lload           21
        //  5156: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.registryMaterials:Ljava/lang/Class;
        //  5159: ldc_w           Ljava/util/Optional;.class
        //  5162: iconst_1       
        //  5163: iconst_0       
        //  5164: iconst_1       
        //  5165: anewarray       Ljava/lang/Class;
        //  5168: dup            
        //  5169: iconst_0       
        //  5170: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //  5173: aastore        
        //  5174: bipush          6
        //  5176: anewarray       Ljava/lang/Object;
        //  5179: dup_x1         
        //  5180: swap           
        //  5181: iconst_5       
        //  5182: swap           
        //  5183: aastore        
        //  5184: dup_x1         
        //  5185: swap           
        //  5186: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  5189: iconst_4       
        //  5190: swap           
        //  5191: aastore        
        //  5192: dup_x1         
        //  5193: swap           
        //  5194: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  5197: iconst_3       
        //  5198: swap           
        //  5199: aastore        
        //  5200: dup_x1         
        //  5201: swap           
        //  5202: iconst_2       
        //  5203: swap           
        //  5204: aastore        
        //  5205: dup_x1         
        //  5206: swap           
        //  5207: iconst_1       
        //  5208: swap           
        //  5209: aastore        
        //  5210: dup_x2         
        //  5211: dup_x2         
        //  5212: pop            
        //  5213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5216: iconst_0       
        //  5217: swap           
        //  5218: aastore        
        //  5219: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //  5222: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.getRegistryById:Ljava/lang/reflect/Method;
        //  5225: goto            5232
        //  5228: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5231: athrow         
        //  5232: ldc_w           "WorldSettings"
        //  5235: iconst_1       
        //  5236: anewarray       Ljava/lang/Object;
        //  5239: dup_x1         
        //  5240: swap           
        //  5241: iconst_0       
        //  5242: swap           
        //  5243: aastore        
        //  5244: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5247: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldSettingsClass:Ljava/lang/Class;
        //  5250: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldServerClass:Ljava/lang/Class;
        //  5253: aload           31
        //  5255: lload_1        
        //  5256: lconst_0       
        //  5257: lcmp           
        //  5258: ifle            5322
        //  5261: ifnull          5320
        //  5264: ifnonnull       5299
        //  5267: goto            5274
        //  5270: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5273: athrow         
        //  5274: ldc_w           "world.level.WorldSettings"
        //  5277: iconst_1       
        //  5278: anewarray       Ljava/lang/Object;
        //  5281: dup_x1         
        //  5282: swap           
        //  5283: iconst_0       
        //  5284: swap           
        //  5285: aastore        
        //  5286: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5289: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldServerClass:Ljava/lang/Class;
        //  5292: goto            5299
        //  5295: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5298: athrow         
        //  5299: ldc_w           "EnumHand"
        //  5302: iconst_1       
        //  5303: anewarray       Ljava/lang/Object;
        //  5306: dup_x1         
        //  5307: swap           
        //  5308: iconst_0       
        //  5309: swap           
        //  5310: aastore        
        //  5311: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5314: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //  5317: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //  5320: aload           31
        //  5322: lload_1        
        //  5323: lconst_0       
        //  5324: lcmp           
        //  5325: iflt            5389
        //  5328: ifnull          5387
        //  5331: ifnonnull       5366
        //  5334: goto            5341
        //  5337: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5340: athrow         
        //  5341: ldc_w           "world.EnumHand"
        //  5344: iconst_1       
        //  5345: anewarray       Ljava/lang/Object;
        //  5348: dup_x1         
        //  5349: swap           
        //  5350: iconst_0       
        //  5351: swap           
        //  5352: aastore        
        //  5353: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5356: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //  5359: goto            5366
        //  5362: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5365: athrow         
        //  5366: ldc_w           "EnumDifficulty"
        //  5369: iconst_1       
        //  5370: anewarray       Ljava/lang/Object;
        //  5373: dup_x1         
        //  5374: swap           
        //  5375: iconst_0       
        //  5376: swap           
        //  5377: aastore        
        //  5378: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5381: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDifficultyClass:Ljava/lang/Class;
        //  5384: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDifficultyClass:Ljava/lang/Class;
        //  5387: aload           31
        //  5389: lload_1        
        //  5390: lconst_0       
        //  5391: lcmp           
        //  5392: ifle            5456
        //  5395: ifnull          5454
        //  5398: ifnonnull       5433
        //  5401: goto            5408
        //  5404: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5407: athrow         
        //  5408: ldc_w           "world.EnumDifficulty"
        //  5411: iconst_1       
        //  5412: anewarray       Ljava/lang/Object;
        //  5415: dup_x1         
        //  5416: swap           
        //  5417: iconst_0       
        //  5418: swap           
        //  5419: aastore        
        //  5420: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5423: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDifficultyClass:Ljava/lang/Class;
        //  5426: goto            5433
        //  5429: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5432: athrow         
        //  5433: ldc_w           "EnumGamemode"
        //  5436: iconst_1       
        //  5437: anewarray       Ljava/lang/Object;
        //  5440: dup_x1         
        //  5441: swap           
        //  5442: iconst_0       
        //  5443: swap           
        //  5444: aastore        
        //  5445: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5448: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //  5451: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //  5454: aload           31
        //  5456: lload_1        
        //  5457: lconst_0       
        //  5458: lcmp           
        //  5459: ifle            5524
        //  5462: ifnull          5522
        //  5465: ifnonnull       5519
        //  5468: goto            5475
        //  5471: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5474: athrow         
        //  5475: lload           7
        //  5477: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.worldSettingsClass:Ljava/lang/Class;
        //  5480: ldc_w           "EnumGamemode"
        //  5483: iconst_3       
        //  5484: anewarray       Ljava/lang/Object;
        //  5487: dup_x1         
        //  5488: swap           
        //  5489: iconst_2       
        //  5490: swap           
        //  5491: aastore        
        //  5492: dup_x1         
        //  5493: swap           
        //  5494: iconst_1       
        //  5495: swap           
        //  5496: aastore        
        //  5497: dup_x2         
        //  5498: dup_x2         
        //  5499: pop            
        //  5500: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5503: iconst_0       
        //  5504: swap           
        //  5505: aastore        
        //  5506: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5509: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //  5512: goto            5519
        //  5515: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5518: athrow         
        //  5519: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //  5522: aload           31
        //  5524: ifnull          5559
        //  5527: ifnonnull       5562
        //  5530: goto            5537
        //  5533: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5536: athrow         
        //  5537: ldc_w           "world.level.EnumGamemode"
        //  5540: iconst_1       
        //  5541: anewarray       Ljava/lang/Object;
        //  5544: dup_x1         
        //  5545: swap           
        //  5546: iconst_0       
        //  5547: swap           
        //  5548: aastore        
        //  5549: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5552: goto            5559
        //  5555: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  5558: athrow         
        //  5559: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //  5562: return         
        //    StackMapTable: 01 7C FF 00 96 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 01 07 00 73 03 56 07 00 73 03 0C 40 01 07 0E 42 07 00 73 FF 00 32 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 00 73 00 01 07 00 73 03 56 07 00 73 03 43 07 00 73 43 01 02 FA 00 04 FB 00 8A 42 07 00 75 06 65 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 79 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 6F 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 66 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 48 07 00 73 03 62 07 00 73 43 07 01 22 4B 07 00 73 03 54 07 00 73 03 4E 07 01 22 45 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 42 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 55 07 00 75 43 07 00 77 06 54 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 48 07 00 73 03 54 07 00 73 03 45 07 01 22 45 07 00 75 FF 00 0D 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 00 75 00 01 07 00 75 FA 00 06 5F 07 00 73 03 62 07 00 73 43 07 01 22 4B 07 00 73 03 54 07 00 73 03 4E 07 01 22 45 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 F7 00 5E 07 01 22 FF 00 01 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 02 07 01 22 07 00 B2 48 07 00 73 03 FE 00 48 07 02 05 01 01 FF 00 24 00 19 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 02 05 01 01 07 02 07 07 02 0F 00 01 07 00 73 03 FF 00 26 00 1A 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 02 05 01 01 07 02 07 07 02 0F 07 02 0D 00 01 07 00 73 03 4C 07 00 73 FA 00 03 45 07 00 73 03 41 07 00 B2 FF 00 02 00 14 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 00 00 4E 07 01 22 FF 00 14 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 01 07 00 73 03 10 41 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 F7 00 89 07 00 73 03 54 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 48 07 00 73 03 51 07 00 73 43 07 01 22 02 74 07 00 73 43 07 01 22 4B 07 00 73 03 54 07 00 73 03 4E 07 01 22 02 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 48 07 00 73 03 51 07 00 73 43 07 01 22 02 23 50 07 00 73 43 07 01 22 45 07 00 73 03 54 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 61 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 68 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 55 07 00 73 0C 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 48 07 00 73 03 42 07 01 22 0F 42 07 00 77 06 7E 07 00 73 01 65 07 00 73 03 54 07 00 73 03 F7 00 86 07 01 22 76 07 02 92 45 07 00 73 03 73 07 00 73 03 4E 07 00 73 03 6E 07 00 73 03 11 42 07 00 75 FF 00 3A 00 16 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 07 00 75 00 01 07 00 73 03 67 07 00 73 FA 00 03 F7 00 C2 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 48 07 00 73 03 42 07 01 22 0E 42 07 00 73 06 4D 07 00 73 03 7C 07 00 73 43 07 01 22 33 42 07 00 73 06 54 07 00 79 01 53 07 00 73 03 F7 00 97 07 00 73 43 07 02 92 45 07 00 73 03 75 07 00 73 03 42 07 02 92 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 02 92 07 00 B2 4E 07 00 73 03 6F 07 00 73 03 42 07 02 92 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 02 92 07 00 B2 48 07 00 73 03 6C 07 00 73 43 07 02 92 02 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 F7 00 5C 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 F7 00 80 07 00 73 03 54 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 54 07 00 73 03 54 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 4E 07 00 73 03 67 07 00 73 03 42 07 01 22 FF 00 01 00 15 07 00 B1 04 04 04 04 04 04 04 04 04 04 04 04 04 04 04 07 00 B2 00 07 00 B4 07 00 B4 07 01 22 00 02 07 01 22 07 00 B2 48 07 00 73 03 51 07 00 73 43 07 01 22 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  144    174    177    181    Ljava/lang/Exception;
        //  130    147    150    154    Ljava/lang/Exception;
        //  203    218    221    319    Ljava/lang/Exception;
        //  276    304    307    311    Ljava/lang/Exception;
        //  266    296    299    303    Ljava/lang/Exception;
        //  223    269    272    276    Ljava/lang/Exception;
        //  319    458    461    468    Ljava/lang/ClassNotFoundException;
        //  2143   2157   2160   2164   Ljava/lang/Exception;
        //  2105   2133   2136   2140   Ljava/lang/Exception;
        //  2094   2108   2111   2115   Ljava/lang/Exception;
        //  2038   2066   2069   2073   Ljava/lang/Exception;
        //  2027   2041   2044   2048   Ljava/lang/Exception;
        //  1971   1999   2002   2006   Ljava/lang/Exception;
        //  1960   1974   1977   1981   Ljava/lang/Exception;
        //  1904   1932   1935   1939   Ljava/lang/Exception;
        //  1893   1907   1910   1914   Ljava/lang/Exception;
        //  1831   1865   1868   1872   Ljava/lang/Exception;
        //  1792   1840   1843   1847   Ljava/lang/Exception;
        //  1782   1824   1827   1831   Ljava/lang/Exception;
        //  1777   1785   1788   1792   Ljava/lang/Exception;
        //  1721   1749   1752   1756   Ljava/lang/Exception;
        //  1710   1724   1727   1731   Ljava/lang/Exception;
        //  1654   1682   1685   1689   Ljava/lang/Exception;
        //  1643   1657   1660   1664   Ljava/lang/Exception;
        //  1587   1615   1618   1622   Ljava/lang/Exception;
        //  1576   1590   1593   1597   Ljava/lang/Exception;
        //  1520   1548   1551   1555   Ljava/lang/Exception;
        //  1509   1523   1526   1530   Ljava/lang/Exception;
        //  1453   1481   1484   1488   Ljava/lang/Exception;
        //  1442   1456   1459   1463   Ljava/lang/Exception;
        //  1386   1414   1417   1421   Ljava/lang/Exception;
        //  1375   1389   1392   1396   Ljava/lang/Exception;
        //  1319   1347   1350   1354   Ljava/lang/Exception;
        //  1308   1322   1325   1329   Ljava/lang/Exception;
        //  1252   1280   1283   1287   Ljava/lang/Exception;
        //  1241   1255   1258   1262   Ljava/lang/Exception;
        //  1185   1213   1216   1220   Ljava/lang/Exception;
        //  1174   1188   1191   1195   Ljava/lang/Exception;
        //  1118   1146   1149   1153   Ljava/lang/Exception;
        //  1107   1121   1124   1128   Ljava/lang/Exception;
        //  1051   1079   1082   1086   Ljava/lang/Exception;
        //  1040   1054   1057   1061   Ljava/lang/Exception;
        //  966    1012   1015   1019   Ljava/lang/Exception;
        //  955    969    972    976    Ljava/lang/Exception;
        //  899    927    930    934    Ljava/lang/Exception;
        //  888    902    905    909    Ljava/lang/Exception;
        //  832    860    863    867    Ljava/lang/Exception;
        //  821    835    838    842    Ljava/lang/Exception;
        //  765    793    796    800    Ljava/lang/Exception;
        //  754    768    771    775    Ljava/lang/Exception;
        //  671    726    729    733    Ljava/lang/Exception;
        //  660    674    677    681    Ljava/lang/Exception;
        //  567    595    598    602    Ljava/lang/Exception;
        //  556    570    573    577    Ljava/lang/Exception;
        //  500    528    531    535    Ljava/lang/Exception;
        //  468    503    506    510    Ljava/lang/Exception;
        //  2164   2183   2190   2197   Ljava/lang/NoSuchMethodException;
        //  2223   2251   2254   2258   Ljava/lang/Exception;
        //  2218   2226   2229   2233   Ljava/lang/Exception;
        //  2154   2186   2186   2190   Ljava/lang/ClassNotFoundException;
        //  2258   2267   2270   2291   Ljava/lang/ClassNotFoundException;
        //  2272   2281   2284   2291   Ljava/lang/ClassNotFoundException;
        //  3441   3455   3458   3462   Ljava/lang/Exception;
        //  3383   3431   3434   3438   Ljava/lang/Exception;
        //  3372   3386   3389   3393   Ljava/lang/Exception;
        //  3321   3362   3365   3369   Ljava/lang/Exception;
        //  3310   3324   3327   3331   Ljava/lang/Exception;
        //  3272   3300   3303   3307   Ljava/lang/Exception;
        //  3233   3275   3278   3282   Ljava/lang/Exception;
        //  3215   3265   3268   3272   Ljava/lang/Exception;
        //  3180   3205   3208   3212   Ljava/lang/Exception;
        //  3175   3183   3186   3190   Ljava/lang/Exception;
        //  3113   3147   3150   3154   Ljava/lang/Exception;
        //  3074   3122   3125   3129   Ljava/lang/Exception;
        //  3056   3106   3109   3113   Ljava/lang/Exception;
        //  3021   3046   3049   3053   Ljava/lang/Exception;
        //  3016   3024   3027   3031   Ljava/lang/Exception;
        //  2843   2988   2991   2995   Ljava/lang/Exception;
        //  2832   2846   2849   2853   Ljava/lang/Exception;
        //  2790   2806   2809   2813   Ljava/lang/Exception;
        //  2741   2761   2764   2768   Ljava/lang/Exception;
        //  2716   2751   2754   2758   Ljava/lang/Exception;
        //  2705   2734   2737   2741   Ljava/lang/Exception;
        //  2678   2691   2694   2698   Ljava/lang/Exception;
        //  2569   2577   2580   2584   Ljava/lang/Exception;
        //  2439   2467   2470   2474   Ljava/lang/Exception;
        //  2428   2442   2445   2449   Ljava/lang/Exception;
        //  2366   2400   2403   2407   Ljava/lang/Exception;
        //  2327   2375   2378   2382   Ljava/lang/Exception;
        //  2317   2359   2362   2366   Ljava/lang/Exception;
        //  2291   2320   2323   2327   Ljava/lang/Exception;
        //  3462   3481   3484   3497   Ljava/lang/Exception;
        //  3524   3532   3535   3539   Ljava/lang/Exception;
        //  3500   3514   3517   3521   Ljava/lang/Exception;
        //  3307   3558   3561   3568   Ljava/lang/NoSuchMethodException;
        //  3568   3628   3631   3633   Ljava/lang/Exception;
        //  3956   4019   4022   4026   Ljava/lang/Exception;
        //  3900   3968   3971   3975   Ljava/lang/Exception;
        //  3887   3949   3952   3956   Ljava/lang/Exception;
        //  3835   3893   3896   3900   Ljava/lang/Exception;
        //  3665   3693   3696   3700   Ljava/lang/Exception;
        //  3633   3668   3671   3675   Ljava/lang/Exception;
        //  4026   4044   4047   4154   Ljava/lang/ClassNotFoundException;
        //  4349   4357   4360   4364   Ljava/lang/Exception;
        //  4100   4147   4150   4154   Ljava/lang/Exception;
        //  4049   4103   4106   4110   Ljava/lang/Exception;
        //  3700   4382   4385   4392   Ljava/lang/Exception;
        //  4400   4468   4471   4475   Ljava/lang/Exception;
        //  4392   4403   4406   4410   Ljava/lang/Exception;
        //  4392   4527   4530   4537   Ljava/lang/Exception;
        //  4537   4555   4558   4560   Ljava/lang/NoSuchFieldException;
        //  4560   4577   4580   4584   Ljava/lang/Exception;
        //  4574   4733   4736   4740   Ljava/lang/Exception;
        //  4584   4743   4746   4750   Ljava/lang/Exception;
        //  4740   4801   4804   4808   Ljava/lang/Exception;
        //  4811   4825   4828   4832   Ljava/lang/Exception;
        //  4822   4877   4880   4884   Ljava/lang/Exception;
        //  4887   4895   4898   4902   Ljava/lang/Exception;
        //  4892   4944   4947   4951   Ljava/lang/Exception;
        //  4957   4971   4974   4978   Ljava/lang/Exception;
        //  4968   5068   5071   5075   Ljava/lang/Exception;
        //  5078   5092   5095   5099   Ljava/lang/Exception;
        //  5089   5225   5228   5232   Ljava/lang/Exception;
        //  5253   5267   5270   5274   Ljava/lang/Exception;
        //  5264   5292   5295   5299   Ljava/lang/Exception;
        //  5320   5334   5337   5341   Ljava/lang/Exception;
        //  5331   5359   5362   5366   Ljava/lang/Exception;
        //  5387   5401   5404   5408   Ljava/lang/Exception;
        //  5398   5426   5429   5433   Ljava/lang/Exception;
        //  5454   5468   5471   5475   Ljava/lang/Exception;
        //  5465   5512   5515   5519   Ljava/lang/Exception;
        //  5522   5530   5533   5537   Ljava/lang/Exception;
        //  5527   5552   5555   5559   Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0276:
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
    
    public static Object Vulcan_g(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/Server;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          84606107239359
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_E:()[I
        //    37: astore          6
        //    39: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServer:Ljava/lang/Object;
        //    42: aload           6
        //    44: ifnull          210
        //    47: ifnonnull       207
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.craftServerClass:Ljava/lang/Class;
        //    60: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //    63: iconst_0       
        //    64: lload           4
        //    66: iconst_4       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_3       
        //    77: swap           
        //    78: aastore        
        //    79: dup_x1         
        //    80: swap           
        //    81: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    84: iconst_2       
        //    85: swap           
        //    86: aastore        
        //    87: dup_x1         
        //    88: swap           
        //    89: iconst_1       
        //    90: swap           
        //    91: aastore        
        //    92: dup_x1         
        //    93: swap           
        //    94: iconst_0       
        //    95: swap           
        //    96: aastore        
        //    97: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   100: astore          7
        //   102: aload           7
        //   104: aload           6
        //   106: ifnull          194
        //   109: ifnonnull       181
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //   122: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //   125: iconst_0       
        //   126: lload           4
        //   128: iconst_4       
        //   129: anewarray       Ljava/lang/Object;
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   138: iconst_3       
        //   139: swap           
        //   140: aastore        
        //   141: dup_x1         
        //   142: swap           
        //   143: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   146: iconst_2       
        //   147: swap           
        //   148: aastore        
        //   149: dup_x1         
        //   150: swap           
        //   151: iconst_1       
        //   152: swap           
        //   153: aastore        
        //   154: dup_x1         
        //   155: swap           
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   162: aconst_null    
        //   163: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   166: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServer:Ljava/lang/Object;
        //   169: aload           6
        //   171: ifnonnull       197
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: aload           7
        //   183: aload_3        
        //   184: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServer:Ljava/lang/Object;
        //   197: goto            207
        //   200: astore          7
        //   202: aload           7
        //   204: invokevirtual   java/lang/IllegalAccessException.printStackTrace:()V
        //   207: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServer:Ljava/lang/Object;
        //   210: areturn        
        //    StackMapTable: 00 0C FF 00 35 00 05 07 00 B1 04 07 03 11 04 07 00 B2 00 01 07 03 0F 03 FF 00 39 00 06 07 00 B1 04 07 03 11 04 07 00 B2 07 02 07 00 01 07 03 0F 03 79 07 03 0F 03 48 07 03 0F 43 07 00 04 02 FF 00 02 00 05 07 00 B1 04 07 03 11 04 07 00 B2 00 01 07 03 0F 06 42 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  119    187    190    194    Ljava/lang/IllegalAccessException;
        //  109    174    177    181    Ljava/lang/IllegalAccessException;
        //  102    112    115    119    Ljava/lang/IllegalAccessException;
        //  39     50     53     57     Ljava/lang/IllegalAccessException;
        //  57     197    200    207    Ljava/lang/IllegalAccessException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0119:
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
    
    public static Object Vulcan_R(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          84693169588755
        //    23: lxor           
        //    24: lstore_3       
        //    25: dup2           
        //    26: ldc2_w          106474080945009
        //    29: lxor           
        //    30: lstore          5
        //    32: pop2           
        //    33: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_E:()[I
        //    36: astore          7
        //    38: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerConnection:Ljava/lang/Object;
        //    41: aload           7
        //    43: ifnull          149
        //    46: ifnonnull       146
        //    49: goto            56
        //    52: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    55: athrow         
        //    56: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerClass:Ljava/lang/Class;
        //    59: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.serverConnectionClass:Ljava/lang/Class;
        //    62: iconst_0       
        //    63: lload_3        
        //    64: iconst_4       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_3       
        //    75: swap           
        //    76: aastore        
        //    77: dup_x1         
        //    78: swap           
        //    79: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    82: iconst_2       
        //    83: swap           
        //    84: aastore        
        //    85: dup_x1         
        //    86: swap           
        //    87: iconst_1       
        //    88: swap           
        //    89: aastore        
        //    90: dup_x1         
        //    91: swap           
        //    92: iconst_0       
        //    93: swap           
        //    94: aastore        
        //    95: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //    98: invokestatic    org/bukkit/Bukkit.getServer:()Lorg/bukkit/Server;
        //   101: lload           5
        //   103: dup2_x1        
        //   104: pop2           
        //   105: iconst_2       
        //   106: anewarray       Ljava/lang/Object;
        //   109: dup_x1         
        //   110: swap           
        //   111: iconst_1       
        //   112: swap           
        //   113: aastore        
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   120: iconst_0       
        //   121: swap           
        //   122: aastore        
        //   123: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_g:([Ljava/lang/Object;)Ljava/lang/Object;
        //   126: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   129: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerConnection:Ljava/lang/Object;
        //   132: goto            146
        //   135: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   138: athrow         
        //   139: astore          8
        //   141: aload           8
        //   143: invokevirtual   java/lang/IllegalAccessException.printStackTrace:()V
        //   146: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftServerConnection:Ljava/lang/Object;
        //   149: areturn        
        //    StackMapTable: 00 06 FF 00 34 00 05 07 00 B1 04 04 04 07 00 B2 00 01 07 03 0F 03 F7 00 4E 07 03 1C 43 07 03 0F 06 42 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  38     49     52     56     Ljava/lang/IllegalAccessException;
        //  56     132    139    146    Ljava/lang/IllegalAccessException;
        //  46     135    135    139    Ljava/lang/IllegalStateException;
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
    
    public static double[] Vulcan_A(final Object[] array) {
        return new WrappedPacket(new NMSPacket(Vulcan_g(new Object[] { NMSUtils.a ^ (long)array[0] ^ 0x3A66A47E9F28L, Bukkit.getServer() })), NMSUtils.minecraftServerClass).readDoubleArray(0);
    }
    
    public static Class Vulcan_t(final Object[] array) {
        return Class.forName(Vulcan_u.a(ServerVersion.Vulcan_p() + (String)array[0]));
    }
    
    public static Class Vulcan_w(final Object[] array) {
        return Class.forName(Vulcan_u.a("net.minecraft." + (String)array[0]));
    }
    
    public static Class Vulcan_R(final Object[] array) {
        final String str = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a("net.minecraft." + str));
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static Class Vulcan_F(final Object[] array) {
        final String str = (String)array[0];
        try {
            return Class.forName(Vulcan_u.a("net.minecraft." + str));
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static Class Vulcan_N(final Object[] array) {
        return Class.forName(Vulcan_u.a(ServerVersion.Vulcan_p() + (String)array[0]));
    }
    
    public static Class Vulcan_G(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Vulcan_t(new Object[] { s });
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Class Vulcan_o(final Object[] array) {
        final String s = (String)array[0];
        try {
            return Vulcan_t(new Object[] { s });
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Class Vulcan_S(final Object[] array) {
        return Class.forName(Vulcan_u.a(ServerVersion.Vulcan_Q() + (String)array[0]));
    }
    
    public static Class Vulcan_k(final Object[] array) {
        return Class.forName(Vulcan_u.a(NMSUtils.nettyPrefix + (String)array[0]));
    }
    
    @Deprecated
    @Vulcan_Qh
    public static Entity Vulcan_S(long n, @Vulcan_Qh final World world, final int n2) {
        n ^= NMSUtils.a;
        return PacketEvents.Vulcan_g().Vulcan_m().Vulcan_E(world, n2, n ^ 0x3596688275F4L);
    }
    
    public static Entity Vulcan_R(final Object[] array) {
        final Object obj = array[0];
        Object invoke = null;
        try {
            invoke = NMSUtils.getBukkitEntity.invoke(obj, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
        }
        return (Entity)invoke;
    }
    
    public static Object Vulcan_P(final Object[] array) {
        final Object cast = NMSUtils.craftEntityClass.cast(array[0]);
        try {
            return NMSUtils.getCraftEntityHandle.invoke(cast, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_l(final Object[] array) {
        final Object obj = array[0];
        try {
            return NMSUtils.entityBoundingBoxField.get(NMSUtils.nmsEntityClass.cast(obj));
        }
        catch (final IllegalAccessException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_T(final Object[] array) {
        return NMSUtils.craftPlayerClass.cast(array[0]);
    }
    
    public static Object Vulcan_J(final Object[] array) {
        final Object vulcan_T = Vulcan_T(new Object[] { array[0] });
        try {
            return NMSUtils.getCraftPlayerHandle.invoke(vulcan_T, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_k(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lorg/bukkit/entity/Player;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_E:()[I
        //    28: aload_3        
        //    29: iconst_1       
        //    30: anewarray       Ljava/lang/Object;
        //    33: dup_x1         
        //    34: swap           
        //    35: iconst_0       
        //    36: swap           
        //    37: aastore        
        //    38: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Object;
        //    41: astore          5
        //    43: astore          4
        //    45: aload           5
        //    47: aload           4
        //    49: ifnull          64
        //    52: ifnull          70
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    61: athrow         
        //    62: aload           5
        //    64: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    67: goto            71
        //    70: aconst_null    
        //    71: astore          6
        //    73: aload           5
        //    75: ifnull          99
        //    78: aload           6
        //    80: iconst_1       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x1         
        //    85: swap           
        //    86: iconst_0       
        //    87: swap           
        //    88: aastore        
        //    89: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    92: goto            102
        //    95: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: ldc_w           ""
        //   102: astore          7
        //   104: aload           5
        //   106: ifnull          145
        //   109: aload           7
        //   111: ldc_w           "Fake"
        //   114: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   117: aload           4
        //   119: lload_1        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: ifle            167
        //   125: ifnull          159
        //   128: goto            135
        //   131: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   134: athrow         
        //   135: ifeq            151
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: aconst_null    
        //   146: areturn        
        //   147: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   150: athrow         
        //   151: aload           7
        //   153: ldc_w           "EntityPlayer"
        //   156: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   159: lload_1        
        //   160: lconst_0       
        //   161: lcmp           
        //   162: ifle            222
        //   165: aload           4
        //   167: ifnull          222
        //   170: ifne            239
        //   173: goto            180
        //   176: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   179: athrow         
        //   180: aload           6
        //   182: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   185: aload           4
        //   187: ifnull          237
        //   190: goto            197
        //   193: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: iconst_1       
        //   198: anewarray       Ljava/lang/Object;
        //   201: dup_x1         
        //   202: swap           
        //   203: iconst_0       
        //   204: swap           
        //   205: aastore        
        //   206: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   209: ldc_w           "EntityPlayer"
        //   212: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   215: goto            222
        //   218: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   221: athrow         
        //   222: ifeq            239
        //   225: aload           6
        //   227: invokevirtual   java/lang/Class.getSuperclass:()Ljava/lang/Class;
        //   230: goto            237
        //   233: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   236: athrow         
        //   237: astore          6
        //   239: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   242: dup            
        //   243: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   246: dup            
        //   247: aload           5
        //   249: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   252: aload           6
        //   254: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;Ljava/lang/Class;)V
        //   257: astore          8
        //   259: aload           8
        //   261: iconst_0       
        //   262: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.playerConnectionClass:Ljava/lang/Class;
        //   265: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   268: areturn        
        //    StackMapTable: 00 19 FF 00 3A 00 05 07 00 B1 04 07 03 6D 07 00 B2 07 00 04 00 01 07 03 1C 03 41 07 00 04 05 40 07 01 22 FF 00 17 00 06 07 00 B1 04 07 03 6D 07 00 B2 07 00 04 07 01 22 00 01 07 03 1C 03 42 07 00 B4 FF 00 1C 00 07 07 00 B1 04 07 03 6D 07 00 B2 07 00 04 07 01 22 07 00 B4 00 01 07 03 1C 43 01 45 07 03 1C 03 41 07 03 1C 03 47 01 FF 00 07 00 07 07 00 B1 04 07 03 6D 07 00 B2 07 00 04 07 01 22 07 00 B4 00 02 01 07 00 B2 48 07 03 1C 03 4C 07 03 1C 43 07 01 22 54 07 03 1C 43 01 4A 07 03 1C 43 07 01 22 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  45     55     58     62     Ljava/lang/IllegalStateException;
        //  73     95     95     99     Ljava/lang/IllegalStateException;
        //  104    128    131    135    Ljava/lang/IllegalStateException;
        //  109    138    141    145    Ljava/lang/IllegalStateException;
        //  135    147    147    151    Ljava/lang/IllegalStateException;
        //  159    173    176    180    Ljava/lang/IllegalStateException;
        //  170    190    193    197    Ljava/lang/IllegalStateException;
        //  180    215    218    222    Ljava/lang/IllegalStateException;
        //  222    230    233    237    Ljava/lang/IllegalStateException;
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
    
    public static Object Vulcan_D(final Object[] array) {
        return new WrappedPacket(new NMSPacket(Vulcan_J(new Object[] { array[0] })), NMSUtils.entityHumanClass).readObject(0, NMSUtils.gameProfileClass);
    }
    
    public static Object Vulcan_j(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = NMSUtils.a ^ longValue;
        final long l = n ^ 0x331625A881AFL;
        final long i = n ^ 0x474BD31CE614L;
        final int[] vulcan_E = Vulcan_E();
        final Object vulcan_k = Vulcan_k(new Object[] { l, player });
        final int[] array2 = vulcan_E;
        try {
            if (vulcan_k == null) {
                return null;
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        Class server_COMMON_PACKETLISTENER_IMPL_CLASS = null;
        Label_0110: {
            Label_0107: {
                Label_0104: {
                    try {
                        server_COMMON_PACKETLISTENER_IMPL_CLASS = NMSUtils.SERVER_COMMON_PACKETLISTENER_IMPL_CLASS;
                        if (array2 == null) {
                            break Label_0104;
                        }
                        if (server_COMMON_PACKETLISTENER_IMPL_CLASS == null) {
                            break Label_0107;
                        }
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                    final Class clazz = NMSUtils.SERVER_COMMON_PACKETLISTENER_IMPL_CLASS;
                }
                break Label_0110;
            }
            final Class clazz = NMSUtils.playerConnectionClass;
        }
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(vulcan_k), server_COMMON_PACKETLISTENER_IMPL_CLASS);
        try {
            return wrappedPacket.readObject(0, NMSUtils.networkManagerClass);
        }
        catch (final Exception ex3) {
            final WrappedPacket wrappedPacket2 = new WrappedPacket(new NMSPacket(vulcan_k));
            try {
                return wrappedPacket2.readObject(0, NMSUtils.networkManagerClass);
            }
            catch (final Exception ex4) {
                try {
                    return new WrappedPacket(new NMSPacket(wrappedPacket2.Vulcan_c(new Object[] { 0, i, NMSUtils.playerConnectionClass })), NMSUtils.playerConnectionClass).readObject(0, NMSUtils.networkManagerClass);
                }
                catch (final Exception ex5) {
                    ex3.printStackTrace();
                    return null;
                }
            }
        }
    }
    
    public static Object Vulcan_U(final Object[] array) {
        final Object vulcan_j = Vulcan_j(new Object[] { NMSUtils.a ^ (long)array[1] ^ 0x63F1A3DDED4EL, array[0] });
        try {
            if (vulcan_j == null) {
                return null;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return new WrappedPacket(new NMSPacket(vulcan_j), NMSUtils.networkManagerClass).readObject(0, NMSUtils.nettyChannelClass);
    }
    
    public static int Vulcan_J(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = NMSUtils.a ^ (long)array[1];
        final int[] vulcan_E = Vulcan_E();
        Object o = null;
        Label_0079: {
            Label_0048: {
                Field field;
                try {
                    field = (Field)(o = NMSUtils.entityPlayerPingField);
                    if (vulcan_E == null) {
                        break Label_0079;
                    }
                    if (field == null) {
                        break Label_0048;
                    }
                    break Label_0048;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (field == null) {
                        return PlayerAPIModern.Vulcan_M(new Object[] { player });
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            o = Vulcan_J(new Object[] { player });
        }
        final Object obj = o;
        try {
            return NMSUtils.entityPlayerPingField.getInt(obj);
        }
        catch (final IllegalAccessException ex3) {
            ex3.printStackTrace();
            return -1;
        }
    }
    
    public static List Vulcan_d(final Object[] array) {
        final long l = NMSUtils.a ^ (long)array[0] ^ 0x11FB1D810D7FL;
        final int[] vulcan_E = Vulcan_E();
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(Vulcan_R(new Object[] { l })));
        final int[] array2 = vulcan_E;
        int n = 0;
        while (true) {
            try {
                final List list = (List)wrappedPacket.readObject(n, List.class);
                final Iterator iterator = list.iterator();
            Label_0132:
                do {
                    iterator.hasNext();
                    boolean assignable = false;
                    while (assignable) {
                        assignable = iterator.next().getClass().isAssignableFrom(NMSUtils.networkManagerClass);
                        if (array2 != null) {
                            if (assignable) {
                                return list;
                            }
                            continue Label_0132;
                        }
                    }
                    break;
                } while (array2 != null);
            }
            catch (final Exception ex) {
                break;
            }
            ++n;
        }
        return (List)wrappedPacket.readObject(1, List.class);
    }
    
    public static ItemStack Vulcan_k(final Object[] array) {
        final Object o = array[0];
        try {
            return (ItemStack)NMSUtils.asBukkitCopy.invoke(null, o);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_i(final Object[] array) {
        final ItemStack itemStack = (ItemStack)array[0];
        try {
            return NMSUtils.asNMSCopy.invoke(null, itemStack);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_H(final Object[] array) {
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(NMSUtils.craftServerClass.cast(array[0])));
        try {
            return wrappedPacket.readObject(0, NMSUtils.minecraftServerClass);
        }
        catch (final Exception ex) {
            wrappedPacket.readObject(0, NMSUtils.dedicatedServerClass);
            return null;
        }
    }
    
    public static Object Vulcan_N(final Object[] array) {
        final Object cast = NMSUtils.craftWorldClass.cast(array[0]);
        try {
            return NMSUtils.getCraftWorldHandle.invoke(cast, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    @Vulcan_Qh
    public static Object Vulcan_W(final Object[] array) {
        final String s = (String)array[0];
        final long n = NMSUtils.a ^ (long)array[1];
        final int[] vulcan_E = Vulcan_E();
        Label_0052: {
            Label_0046: {
                String s2;
                try {
                    final Object invoke;
                    s2 = (String)(invoke = s);
                    if (vulcan_E == null) {
                        return invoke;
                    }
                    if (s2 == null) {
                        break Label_0046;
                    }
                    break Label_0052;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (s2 == null) {
                        return null;
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            try {
                return NMSUtils.chatFromStringMethod.invoke(null, s);
            }
            catch (final IllegalAccessException | InvocationTargetException ex3) {
                ((Throwable)ex3).printStackTrace();
                return null;
            }
        }
    }
    
    public static Object[] Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] array2 = (String[])array[1];
        final long n = NMSUtils.a ^ longValue;
        final long l = n ^ 0x2D9B9C8830A0L;
        final int[] vulcan_E = Vulcan_E();
        final Object[] array3 = new Object[array2.length];
        int i = 0;
        final int[] array4 = vulcan_E;
        Object[] array5 = null;
    Label_0049:
        while (i < array3.length) {
            try {
                do {
                    if (n > 0L) {
                        array5 = array3;
                        if (array4 == null) {
                            return array5;
                        }
                        array5[i] = Vulcan_W(new Object[] { array2[i], l });
                        ++i;
                    }
                    if (array4 == null) {
                        continue;
                    }
                    continue Label_0049;
                } while (n < 0L);
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            break;
        }
        return array5;
    }
    
    @Vulcan_Qh
    public static String Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final Object obj = array[1];
        final long n = NMSUtils.a ^ longValue;
        final int[] vulcan_E = Vulcan_E();
        Label_0052: {
            Label_0046: {
                Object o;
                try {
                    final Object invoke;
                    o = (invoke = obj);
                    if (vulcan_E == null) {
                        break Label_0052;
                    }
                    if (o == null) {
                        break Label_0046;
                    }
                    break Label_0052;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    if (o == null) {
                        return null;
                    }
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            try {
                final Object invoke = NMSUtils.getMessageMethod.invoke(obj, new Object[0]);
                return invoke.toString();
            }
            catch (final IllegalAccessException | InvocationTargetException ex3) {
                ((Throwable)ex3).printStackTrace();
                return null;
            }
        }
    }
    
    public static String[] Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final Object[] array2 = (Object[])array[1];
        final long n = NMSUtils.a ^ longValue;
        final long l = n ^ 0x512397AD3D94L;
        final int[] vulcan_E = Vulcan_E();
        final String[] array3 = new String[array2.length];
        int i = 0;
        final int[] array4 = vulcan_E;
        String[] array5 = null;
    Label_0049:
        while (i < array3.length) {
            try {
                do {
                    if (n >= 0L) {
                        array5 = array3;
                        if (array4 == null) {
                            return array5;
                        }
                        array5[i] = Vulcan_J(new Object[] { l, array2[i] });
                        ++i;
                    }
                    if (array4 == null) {
                        continue;
                    }
                    continue Label_0049;
                } while (n < 0L);
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            break;
        }
        return array5;
    }
    
    public static String Vulcan_Q(final Object[] array) {
        final String s = (String)array[0];
        final long n = NMSUtils.a ^ (long)array[1];
        final int[] vulcan_E = Vulcan_E();
        Label_0046: {
            String s2;
            try {
                final String string;
                s2 = (string = s);
                if (vulcan_E == null) {
                    return string;
                }
                if (s2 == null) {
                    break Label_0046;
                }
                return "{\"text\": \"" + s + "\"}";
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                if (s2 == null) {
                    return null;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return "{\"text\": \"" + s + "\"}";
    }
    
    public static Object Vulcan_d(final Object[] array) {
        final Vector3i vector3i = (Vector3i)array[0];
        try {
            return NMSUtils.blockPosConstructor.newInstance(vector3i.x, vector3i.y, vector3i.z);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static String Vulcan_W(final Object[] array) {
        return new WrappedPacket(new NMSPacket(array[0])).readString(1);
    }
    
    public static String[] Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          4
        //    29: pop            
        //    30: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.a:J
        //    33: lload_2        
        //    34: lxor           
        //    35: lstore_2       
        //    36: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_E:()[I
        //    39: iconst_2       
        //    40: anewarray       Ljava/lang/String;
        //    43: dup            
        //    44: iconst_0       
        //    45: ldc_w           "minecraft"
        //    48: aastore        
        //    49: dup            
        //    50: iconst_1       
        //    51: aload_1        
        //    52: aastore        
        //    53: astore          6
        //    55: astore          5
        //    57: aload_1        
        //    58: iload           4
        //    60: invokevirtual   java/lang/String.indexOf:(I)I
        //    63: istore          7
        //    65: iload           7
        //    67: aload           5
        //    69: ifnull          115
        //    72: iflt            137
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: aload           6
        //    84: aload           5
        //    86: ifnull          139
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: iconst_1       
        //    97: aload_1        
        //    98: iload           7
        //   100: iconst_1       
        //   101: iadd           
        //   102: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   105: aastore        
        //   106: iload           7
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: iconst_1       
        //   116: if_icmplt       137
        //   119: aload           6
        //   121: iconst_0       
        //   122: aload_1        
        //   123: iconst_0       
        //   124: iload           7
        //   126: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   129: aastore        
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: aload           6
        //   139: areturn        
        //    StackMapTable: 00 09 FF 00 4E 00 07 07 00 B1 07 00 B4 04 01 07 00 B2 07 03 C7 01 00 01 07 03 1C 03 49 07 03 1C 43 07 03 C7 4E 07 03 1C 43 01 51 07 03 1C 03 41 07 03 C7
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  65     75     78     82     Ljava/lang/IllegalStateException;
        //  72     89     92     96     Ljava/lang/IllegalStateException;
        //  82     108    111    115    Ljava/lang/IllegalStateException;
        //  115    130    133    137    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0082:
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
    
    public static Object Vulcan_B(final Object[] array) {
        final String s = (String)array[0];
        try {
            return NMSUtils.minecraftKeyConstructor.newInstance(s);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_a(final Object[] array) {
        final Vector3f vector3f = (Vector3f)array[0];
        return Vulcan_o(new Object[] { vector3f.x, vector3f.y, vector3f.z });
    }
    
    public static Object Vulcan_t(final Object[] array) {
        final Vector3d vector3d = (Vector3d)array[0];
        return Vulcan_o(new Object[] { vector3d.x, vector3d.y, vector3d.z });
    }
    
    public static Object Vulcan_o(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        try {
            return NMSUtils.vec3DConstructor.newInstance(doubleValue, doubleValue2, doubleValue3);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Material Vulcan_D(final Object[] array) {
        final Object o = array[0];
        try {
            return (Material)NMSUtils.getMaterialFromNMSBlock.invoke(null, o);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_X(final Object[] array) {
        final Material material = (Material)array[0];
        try {
            return NMSUtils.getNMSBlockFromMaterial.invoke(null, material);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = NMSUtils.a ^ longValue;
        final int[] vulcan_E = Vulcan_E();
        try {
            try {
                final Object o2;
                final Constructor constructor = (Constructor)(o2 = NMSUtils.dataWatcherConstructor);
                if (vulcan_E == null) {
                    return o2;
                }
                if (constructor.getParameterCount() != 2) {
                    return NMSUtils.dataWatcherConstructor.newInstance(o);
                }
            }
            catch (final InstantiationException ex) {
                throw a(ex);
            }
            return NMSUtils.dataWatcherConstructor.newInstance(o, null);
            return NMSUtils.dataWatcherConstructor.newInstance(o);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex2) {
            ((Throwable)ex2).printStackTrace();
            return null;
        }
    }
    
    public static UUID Vulcan_M(final Object[] array) {
        final long n = NMSUtils.a ^ (long)array[0];
        final long mostSigBits = (NMSUtils.randomThreadLocal.get().nextLong() & 0xFFFFFFFFFFFF0FFFL) | 0x4000L;
        Vulcan_E();
        final long leastSigBits = (NMSUtils.randomThreadLocal.get().nextLong() & 0x3FFFFFFFFFFFFFFFL) | Long.MIN_VALUE;
        UUID uuid;
        try {
            uuid = new UUID(mostSigBits, leastSigBits);
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_v(new int[3]);
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        return uuid;
    }
    
    public static int Vulcan_m(final Object[] array) {
        final long n = NMSUtils.a ^ (long)array[0];
        final long l = n ^ 0x5E16234BE10DL;
        final long i = n ^ 0x77BDB5C5573EL;
        final int[] vulcan_E = Vulcan_E();
        Field field = Reflection.Vulcan_I(new Object[] { NMSUtils.nmsEntityClass, i, "entityCount" });
        final int[] array2 = vulcan_E;
        Label_0135: {
            Field field2;
            try {
                field2 = field;
                if (array2 == null) {
                    break Label_0135;
                }
                if (field2 != null) {
                    break Label_0135;
                }
            }
            catch (final IllegalAccessException ex) {
                throw a(ex);
            }
            field = Reflection.Vulcan_Y(new Object[] { NMSUtils.nmsEntityClass, AtomicInteger.class, 0, l });
            try {
                int equals = 0;
                Label_0186: {
                    Label_0178: {
                        try {
                            final int n2 = equals = (field2.getType().equals(AtomicInteger.class) ? 1 : 0);
                            if (array2 == null) {
                                break Label_0186;
                            }
                            if (n2 == 0) {
                                break Label_0178;
                            }
                        }
                        catch (final IllegalAccessException ex2) {
                            throw a(ex2);
                        }
                        return ((AtomicInteger)field.get(null)).incrementAndGet();
                    }
                    equals = field.getInt(null) + 1;
                }
                final int j = equals;
                field.set(null, j);
                return j;
            }
            catch (final IllegalAccessException ex3) {
                ex3.printStackTrace();
                throw new IllegalStateException("Failed to generate a new unique entity ID!");
            }
        }
    }
    
    public static int Vulcan_n(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = NMSUtils.a ^ longValue;
        final int[] vulcan_E = Vulcan_E();
        try {
            Label_0080: {
                try {
                    final Object o2;
                    final Method method = (Method)(o2 = NMSUtils.getMobEffectListId);
                    if (vulcan_E == null) {
                        return (int)o2;
                    }
                    if (method != null) {
                        break Label_0080;
                    }
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                return (int)NMSUtils.getRegistryId.invoke(NMSUtils.mobEffectsRegistryField.get(null), o);
            }
            Object o2 = NMSUtils.getMobEffectListId.invoke(null, o);
            return (int)o2;
        }
        catch (final IllegalAccessException | InvocationTargetException ex2) {
            ((Throwable)ex2).printStackTrace();
            return -1;
        }
    }
    
    public static Object Vulcan_n(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = NMSUtils.a ^ (long)array[1];
        final int[] vulcan_E = Vulcan_E();
        try {
            try {
                final Object o;
                final Method method = (Method)(o = NMSUtils.getMobEffectListById);
                if (vulcan_E == null) {
                    return o;
                }
                if (method != null) {
                    return NMSUtils.getMobEffectListById.invoke(null, intValue);
                }
            }
            catch (final IllegalAccessException ex) {
                throw a(ex);
            }
            return NMSUtils.getRegistryById.invoke(NMSUtils.mobEffectsRegistryField.get(null), intValue);
            return NMSUtils.getMobEffectListById.invoke(null, intValue);
        }
        catch (final IllegalAccessException | InvocationTargetException ex2) {
            ((Throwable)ex2).printStackTrace();
            return null;
        }
    }
    
    public static int Vulcan_A(final Object[] array) {
        final Object o = array[0];
        try {
            return (int)NMSUtils.getItemId.invoke(null, o);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return -1;
        }
    }
    
    public static Object Vulcan_E(final Object[] array) {
        final int intValue = (int)array[0];
        try {
            return NMSUtils.getItemById.invoke(null, intValue);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Object Vulcan_z(final Object[] array) {
        final Object o = array[0];
        try {
            return NMSUtils.packetDataSerializerConstructor.newInstance(o);
        }
        catch (final InstantiationException | InvocationTargetException | IllegalAccessException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Optional Vulcan_E(final Object[] array) {
        final Object obj = array[0];
        try {
            return (Optional)NMSUtils.mojangEitherLeft.invoke(obj, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    public static Optional Vulcan_V(final Object[] array) {
        final Object obj = array[0];
        try {
            return (Optional)NMSUtils.mojangEitherRight.invoke(obj, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    static {
        a = Vulcan_a.a(-4386837099964263025L, -4142757289978656247L, MethodHandles.lookup().lookupClass()).a(234708198504147L);
        final int[] array = new int[5];
        randomThreadLocal = ThreadLocal.withInitial((Supplier<?>)Random::new);
        Vulcan_v(array);
    }
    
    public static void Vulcan_v(final int[] vulcan_U) {
        NMSUtils.Vulcan_U = vulcan_U;
    }
    
    public static int[] Vulcan_E() {
        return NMSUtils.Vulcan_U;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
