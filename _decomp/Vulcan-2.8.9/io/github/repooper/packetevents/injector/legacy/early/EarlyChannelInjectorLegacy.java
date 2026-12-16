// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.legacy.early;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.injector.legacy.PlayerChannelHandlerLegacy;
import net.minecraft.util.io.netty.channel.Channel;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.entity.Player;
import net.minecraft.util.io.netty.channel.ChannelHandler;
import org.bukkit.plugin.PluginDescriptionFile;
import net.minecraft.util.io.netty.channel.ChannelInitializer;
import me.frep.vulcan.spigot.Vulcan_u;
import java.util.Iterator;
import java.lang.reflect.Field;
import net.minecraft.util.io.netty.channel.ChannelFuture;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.util.ArrayList;
import java.util.List;
import io.github.repooper.packetevents.injector.EarlyInjector;

public class EarlyChannelInjectorLegacy implements EarlyInjector
{
    private final List injectedFutures;
    private final List injectedLists;
    private static int[] Vulcan_A;
    private static final long a;
    
    public EarlyChannelInjectorLegacy() {
        this.injectedFutures = new ArrayList();
        this.injectedLists = new ArrayList();
    }
    
    @Override
    public boolean Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x1D780877C47EL;
        final int[] vulcan_Y = Vulcan_Y();
        try {
            final Object vulcan_R = NMSUtils.Vulcan_R(new Object[] { l });
            Object o = null;
            Label_0065: {
                try {
                    o = vulcan_R;
                    if (vulcan_Y == null) {
                        break Label_0065;
                    }
                    if (o != null) {
                        break Label_0065;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                return false;
            }
            final Field[] declaredFields = o.getClass().getDeclaredFields();
            final int length = declaredFields.length;
            int i = 0;
            while (i < length) {
                final Field field = declaredFields[i];
                field.setAccessible(true);
                final Object value = field.get(vulcan_R);
                int[] array2 = null;
                Label_0247: {
                    Label_0244: {
                        Label_0140: {
                            try {
                                array2 = vulcan_Y;
                                if (longValue <= 0L) {
                                    break Label_0247;
                                }
                                if (array2 == null) {
                                    break Label_0247;
                                }
                                final Object o2 = value;
                                final boolean b2;
                                final boolean b = b2 = (o2 instanceof List);
                                final int[] array3 = vulcan_Y;
                                if (array3 != null) {
                                    break Label_0140;
                                }
                                return b;
                            }
                            catch (final Exception ex2) {
                                throw a(ex2);
                            }
                            try {
                                final Object o2 = value;
                                final boolean b2;
                                final boolean b = b2 = (o2 instanceof List);
                                final int[] array3 = vulcan_Y;
                                if (array3 == null) {
                                    return b;
                                }
                                if (!b2) {
                                    break Label_0244;
                                }
                            }
                            catch (final Exception ex3) {
                                throw a(ex3);
                            }
                        }
                        synchronized (value) {
                            final Iterator iterator = ((List)value).iterator();
                            Label_0230: {
                                try {
                                    final Iterator iterator2 = iterator;
                                    if (vulcan_Y == null) {
                                        break Label_0230;
                                    }
                                    if (!iterator2.hasNext()) {
                                        break Label_0230;
                                    }
                                }
                                catch (final Exception ex4) {
                                    throw a(ex4);
                                }
                                final Object next = iterator.next();
                                try {
                                    if (longValue <= 0L) {
                                        break Label_0230;
                                    }
                                    final Object o3 = next;
                                    if (vulcan_Y == null) {
                                        break Label_0230;
                                    }
                                    if (!(o3 instanceof ChannelFuture)) {
                                        break Label_0230;
                                    }
                                }
                                catch (final Exception ex5) {
                                    throw a(ex5);
                                }
                                return true;
                            }
                        }
                    }
                    ++i;
                }
                if (array2 == null) {
                    break;
                }
            }
        }
        catch (final Exception ex6) {}
        return false;
    }
    
    @Override
    public void Vulcan_u(final Object[] p0) {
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
        //    14: ldc2_w          82331532321728
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          54766785666406
        //    24: lxor           
        //    25: lstore          6
        //    27: dup2           
        //    28: ldc2_w          64020569007202
        //    31: lxor           
        //    32: lstore          8
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    38: astore          10
        //    40: lload           4
        //    42: iconst_1       
        //    43: anewarray       Ljava/lang/Object;
        //    46: dup_x2         
        //    47: dup_x2         
        //    48: pop            
        //    49: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    52: iconst_0       
        //    53: swap           
        //    54: aastore        
        //    55: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Object;
        //    58: astore          12
        //    60: aload           12
        //    62: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    65: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //    68: astore          13
        //    70: aload           13
        //    72: arraylength    
        //    73: istore          14
        //    75: iconst_0       
        //    76: istore          15
        //    78: iload           15
        //    80: iload           14
        //    82: if_icmpge       354
        //    85: aload           13
        //    87: lload_2        
        //    88: lconst_0       
        //    89: lcmp           
        //    90: ifle            401
        //    93: iload           15
        //    95: aaload         
        //    96: astore          16
        //    98: aload           16
        //   100: iconst_1       
        //   101: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   104: aconst_null    
        //   105: astore          17
        //   107: aload           16
        //   109: aload           12
        //   111: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   114: astore          17
        //   116: aload           10
        //   118: ifnull          386
        //   121: goto            135
        //   124: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: astore          18
        //   130: aload           18
        //   132: invokevirtual   java/lang/IllegalAccessException.printStackTrace:()V
        //   135: aload           17
        //   137: instanceof      Ljava/util/List;
        //   140: ifeq            346
        //   143: new             Lio/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy$1;
        //   146: dup            
        //   147: aload_0        
        //   148: aload           17
        //   150: checkcast       Ljava/util/List;
        //   153: invokespecial   io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy$1.<init>:(Lio/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy;Ljava/util/List;)V
        //   156: astore          18
        //   158: new             Ljava/util/HashMap;
        //   161: dup            
        //   162: invokespecial   java/util/HashMap.<init>:()V
        //   165: astore          19
        //   167: aload           19
        //   169: aload           16
        //   171: aload           12
        //   173: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   176: pop            
        //   177: aload_0        
        //   178: getfield        io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.injectedLists:Ljava/util/List;
        //   181: aload           19
        //   183: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   188: pop            
        //   189: aload           16
        //   191: aload           12
        //   193: aload           18
        //   195: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   198: aload           18
        //   200: dup            
        //   201: astore          20
        //   203: monitorenter   
        //   204: aload           17
        //   206: checkcast       Ljava/util/List;
        //   209: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   214: astore          21
        //   216: aload           21
        //   218: invokeinterface java/util/Iterator.hasNext:()Z
        //   223: ifeq            332
        //   226: aload           21
        //   228: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   233: astore          22
        //   235: aload           10
        //   237: lload_2        
        //   238: lconst_0       
        //   239: lcmp           
        //   240: iflt            248
        //   243: ifnull          335
        //   246: aload           22
        //   248: instanceof      Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   251: aload           10
        //   253: ifnull          80
        //   256: lload_2        
        //   257: lconst_0       
        //   258: lcmp           
        //   259: iflt            140
        //   262: goto            269
        //   265: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   268: athrow         
        //   269: ifeq            332
        //   272: aload_0        
        //   273: aload           22
        //   275: checkcast       Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   278: lload           6
        //   280: iconst_2       
        //   281: anewarray       Ljava/lang/Object;
        //   284: dup_x2         
        //   285: dup_x2         
        //   286: pop            
        //   287: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   290: iconst_1       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokespecial   io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_G:([Ljava/lang/Object;)V
        //   301: aload           10
        //   303: ifnonnull       216
        //   306: lload_2        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: ifle            235
        //   312: goto            319
        //   315: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   318: athrow         
        //   319: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   322: istore          11
        //   324: iinc            11, 1
        //   327: iload           11
        //   329: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   332: aload           20
        //   334: monitorexit    
        //   335: goto            346
        //   338: astore          23
        //   340: aload           20
        //   342: monitorexit    
        //   343: aload           23
        //   345: athrow         
        //   346: iinc            15, 1
        //   349: aload           10
        //   351: ifnonnull       78
        //   354: lload_2        
        //   355: lconst_0       
        //   356: lcmp           
        //   357: iflt            386
        //   360: goto            386
        //   363: astore          12
        //   365: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   368: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   371: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   376: ldc             "PacketEvents failed to inject!"
        //   378: invokevirtual   java/util/logging/Logger.severe:(Ljava/lang/String;)V
        //   381: aload           12
        //   383: invokevirtual   java/lang/Exception.printStackTrace:()V
        //   386: lload           8
        //   388: iconst_1       
        //   389: anewarray       Ljava/lang/Object;
        //   392: dup_x2         
        //   393: dup_x2         
        //   394: pop            
        //   395: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   398: iconst_0       
        //   399: swap           
        //   400: aastore        
        //   401: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_d:([Ljava/lang/Object;)Ljava/util/List;
        //   404: astore          12
        //   406: aload           12
        //   408: dup            
        //   409: astore          13
        //   411: monitorenter   
        //   412: aload           12
        //   414: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   419: astore          14
        //   421: aload           14
        //   423: invokeinterface java/util/Iterator.hasNext:()Z
        //   428: ifeq            748
        //   431: aload           14
        //   433: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   438: astore          15
        //   440: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   443: dup            
        //   444: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   447: dup            
        //   448: aload           15
        //   450: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   453: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //   456: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;Ljava/lang/Class;)V
        //   459: astore          16
        //   461: aload           16
        //   463: iconst_0       
        //   464: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyChannelClass:Ljava/lang/Class;
        //   467: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   470: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //   473: astore          17
        //   475: aload           10
        //   477: ifnull          757
        //   480: aload           17
        //   482: lload_2        
        //   483: lconst_0       
        //   484: lcmp           
        //   485: ifle            512
        //   488: aload           10
        //   490: ifnull          512
        //   493: goto            500
        //   496: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   499: athrow         
        //   500: ifnull          421
        //   503: goto            510
        //   506: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   509: athrow         
        //   510: aload           17
        //   512: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   515: iconst_1       
        //   516: anewarray       Ljava/lang/Object;
        //   519: dup_x1         
        //   520: swap           
        //   521: iconst_0       
        //   522: swap           
        //   523: aastore        
        //   524: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   527: ldc             "FakeChannel"
        //   529: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   532: lload_2        
        //   533: lconst_0       
        //   534: lcmp           
        //   535: iflt            593
        //   538: aload           10
        //   540: ifnull          593
        //   543: ifne            421
        //   546: goto            553
        //   549: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   552: athrow         
        //   553: aload           17
        //   555: lload_2        
        //   556: lconst_0       
        //   557: lcmp           
        //   558: ifle            610
        //   561: aload           10
        //   563: ifnull          610
        //   566: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   569: iconst_1       
        //   570: anewarray       Ljava/lang/Object;
        //   573: dup_x1         
        //   574: swap           
        //   575: iconst_0       
        //   576: swap           
        //   577: aastore        
        //   578: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   581: ldc             "SpoofedChannel"
        //   583: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   586: goto            593
        //   589: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   592: athrow         
        //   593: ifeq            608
        //   596: aload           10
        //   598: ifnonnull       421
        //   601: goto            608
        //   604: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   607: athrow         
        //   608: aload           17
        //   610: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   615: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   618: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   621: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   626: lload_2        
        //   627: lconst_0       
        //   628: lcmp           
        //   629: iflt            705
        //   632: aload           10
        //   634: ifnull          705
        //   637: ifnull          673
        //   640: goto            647
        //   643: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   646: athrow         
        //   647: aload           17
        //   649: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   654: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   657: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   660: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.remove:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   665: pop            
        //   666: goto            673
        //   669: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   672: athrow         
        //   673: aload           17
        //   675: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   680: lload_2        
        //   681: lconst_0       
        //   682: lcmp           
        //   683: ifle            742
        //   686: ldc             "packet_handler"
        //   688: aload           10
        //   690: ifnull          724
        //   693: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   698: goto            705
        //   701: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   704: athrow         
        //   705: ifnull          743
        //   708: aload           17
        //   710: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   715: ldc             "packet_handler"
        //   717: goto            724
        //   720: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   723: athrow         
        //   724: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   727: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   730: new             Lio/github/repooper/packetevents/injector/legacy/PlayerChannelHandlerLegacy;
        //   733: dup            
        //   734: invokespecial   io/github/repooper/packetevents/injector/legacy/PlayerChannelHandlerLegacy.<init>:()V
        //   737: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.addBefore:(Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/util/io/netty/channel/ChannelHandler;)Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   742: pop            
        //   743: aload           10
        //   745: ifnonnull       421
        //   748: aload           13
        //   750: monitorexit    
        //   751: lload_2        
        //   752: lconst_0       
        //   753: lcmp           
        //   754: ifle            757
        //   757: goto            768
        //   760: astore          24
        //   762: aload           13
        //   764: monitorexit    
        //   765: aload           24
        //   767: athrow         
        //   768: return         
        //    StackMapTable: 00 30 FF 00 4E 00 0C 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 00 00 41 01 FF 00 2B 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 00 01 07 00 67 43 07 00 67 06 44 01 FF 00 4B 00 12 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 07 00 72 07 00 77 07 00 72 07 00 57 00 00 FC 00 12 07 00 04 4C 07 00 04 50 07 00 67 43 01 6D 07 00 67 03 FA 00 0C 02 FF 00 02 00 11 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 07 00 72 07 00 77 07 00 72 00 01 07 00 63 F8 00 07 F9 00 07 FF 00 08 00 07 07 00 02 07 00 35 04 04 04 04 07 00 36 00 01 07 00 1D FD 00 16 00 07 00 04 4E 07 00 35 FF 00 13 00 0B 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 00 00 FF 00 4A 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 07 00 04 07 00 B0 07 00 C5 00 01 07 00 67 43 07 00 C5 45 07 00 67 03 41 07 00 C5 64 07 00 67 03 63 07 00 67 43 01 4A 07 00 67 03 41 07 00 C5 60 07 00 67 03 55 07 00 67 03 5B 07 00 67 43 07 00 E7 4E 07 00 67 FF 00 03 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 07 00 04 07 00 B0 07 00 C5 00 02 07 00 DD 07 00 CF 51 07 00 DD 00 F8 00 04 08 FF 00 02 00 0A 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 00 01 07 00 63 FC 00 07 07 00 57
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  107    116    128    135    Ljava/lang/IllegalAccessException;
        //  269    306    315    319    Ljava/lang/IllegalAccessException;
        //  235    256    265    269    Ljava/lang/IllegalAccessException;
        //  116    124    124    128    Ljava/lang/IllegalAccessException;
        //  204    335    338    346    Any
        //  338    343    338    346    Any
        //  40     354    363    386    Ljava/lang/Exception;
        //  705    717    720    724    Ljava/lang/IllegalAccessException;
        //  673    698    701    705    Ljava/lang/IllegalAccessException;
        //  637    666    669    673    Ljava/lang/IllegalAccessException;
        //  610    640    643    647    Ljava/lang/IllegalAccessException;
        //  593    601    604    608    Ljava/lang/IllegalAccessException;
        //  553    586    589    593    Ljava/lang/IllegalAccessException;
        //  512    546    549    553    Ljava/lang/IllegalAccessException;
        //  480    503    506    510    Ljava/lang/IllegalAccessException;
        //  475    493    496    500    Ljava/lang/IllegalAccessException;
        //  412    757    760    768    Any
        //  760    765    760    768    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0140 (coming from #0345).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    private void Vulcan_G(final Object[] array) {
        final ChannelFuture channelFuture = (ChannelFuture)array[0];
        final long n = EarlyChannelInjectorLegacy.a ^ (long)array[1];
        final List names = channelFuture.channel().pipeline().names();
        final int[] vulcan_Y = Vulcan_Y();
        ChannelHandler channelHandler = null;
        Field declaredField = null;
        final Iterator iterator = names.iterator();
        final int[] array2 = vulcan_Y;
    Label_0080_Outer:
        while (true) {
            ChannelHandler first = null;
            Label_0183: {
                ChannelHandler channelHandler2 = null;
                Label_0160: {
                    if (!iterator.hasNext()) {
                        break Label_0160;
                    }
                    Object next = iterator.next();
                    while (true) {
                        final ChannelHandler value = channelFuture.channel().pipeline().get((String)next);
                        Label_0155: {
                            try {
                                final Class<? extends ChannelHandler> class1 = value.getClass();
                                declaredField = class1.getDeclaredField(Vulcan_u.c(class1, "childHandler"));
                                declaredField.setAccessible(true);
                                declaredField.get(value);
                                channelHandler = value;
                                try {
                                    if (array2 != null) {
                                        break Label_0155;
                                    }
                                    break;
                                }
                                catch (final Exception ex) {
                                    throw a(ex);
                                }
                            }
                            catch (final Exception ex2) {}
                        }
                        if (array2 != null) {
                            continue Label_0080_Outer;
                        }
                        try {
                            channelHandler2 = (ChannelHandler)(next = (first = channelHandler));
                            if (n <= 0L) {
                                continue;
                            }
                            if (array2 == null) {
                                break Label_0183;
                            }
                            if (channelHandler2 == null) {
                                break Label_0183;
                            }
                            break;
                        }
                        catch (final Exception ex3) {
                            throw a(ex3);
                        }
                        break;
                    }
                }
                try {
                    if (channelHandler2 != null) {
                        break;
                    }
                    first = channelFuture.channel().pipeline().first();
                }
                catch (final Exception ex4) {
                    throw a(ex4);
                }
            }
            channelHandler = first;
            break;
        }
        try {
            final PEChannelInitializerLegacy value2 = new PEChannelInitializerLegacy((ChannelInitializer)declaredField.get(channelHandler));
            declaredField.setAccessible(true);
            declaredField.set(channelHandler, value2);
            this.injectedFutures.add(channelFuture);
        }
        catch (final IllegalAccessException ex5) {
            final ClassLoader classLoader = ((String)channelHandler).getClass().getClassLoader();
            if (classLoader.getClass().getName().equals("org.bukkit.plugin.java.PluginClassLoader")) {
                PluginDescriptionFile pluginDescriptionFile = null;
                try {
                    pluginDescriptionFile = (PluginDescriptionFile)PluginDescriptionFile.class.getDeclaredField("description").get(classLoader);
                }
                catch (final IllegalAccessException | NoSuchFieldException ex6) {
                    ((Throwable)ex6).printStackTrace();
                }
                throw new IllegalStateException("PacketEvents failed to inject, because of " + ((String)channelHandler).getClass().getName() + ", you might want to try running without " + pluginDescriptionFile.getName() + "?");
            }
            throw new IllegalStateException("PacketEvents failed to find core component 'childHandler', please check your plugins. issue: " + ((String)channelHandler).getClass().getName());
        }
    }
    
    @Override
    public void Vulcan_E(final Object[] p0) {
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
        //    12: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    15: aconst_null    
        //    16: astore          5
        //    18: astore          4
        //    20: aload_0        
        //    21: getfield        io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.injectedFutures:Ljava/util/List;
        //    24: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    29: astore          6
        //    31: aload           6
        //    33: invokeinterface java/util/Iterator.hasNext:()Z
        //    38: ifeq            360
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    48: checkcast       Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //    51: astore          7
        //    53: aload           7
        //    55: invokeinterface net/minecraft/util/io/netty/channel/ChannelFuture.channel:()Lnet/minecraft/util/io/netty/channel/Channel;
        //    60: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //    65: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.names:()Ljava/util/List;
        //    70: astore          8
        //    72: aconst_null    
        //    73: astore          9
        //    75: aload           8
        //    77: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    82: aload           4
        //    84: ifnull          384
        //    87: astore          10
        //    89: aload           10
        //    91: invokeinterface java/util/Iterator.hasNext:()Z
        //    96: ifeq            244
        //    99: aload           10
        //   101: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   106: checkcast       Ljava/lang/String;
        //   109: astore          11
        //   111: aload           7
        //   113: invokeinterface net/minecraft/util/io/netty/channel/ChannelFuture.channel:()Lnet/minecraft/util/io/netty/channel/Channel;
        //   118: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   123: aload           11
        //   125: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   130: astore          12
        //   132: aload           5
        //   134: aload           4
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            147
        //   142: ifnull          293
        //   145: aload           4
        //   147: ifnull          198
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: ifnonnull       191
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: aload           12
        //   169: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   172: ldc             "childHandler"
        //   174: dup2           
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   178: swap           
        //   179: pop            
        //   180: invokevirtual   java/lang/Class.getDeclaredField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   183: astore          5
        //   185: aload           5
        //   187: iconst_1       
        //   188: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   191: aload           5
        //   193: aload           12
        //   195: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   198: checkcast       Lnet/minecraft/util/io/netty/channel/ChannelInitializer;
        //   201: astore          13
        //   203: aload           13
        //   205: aload           4
        //   207: ifnull          232
        //   210: instanceof      Lio/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy;
        //   213: ifeq            234
        //   216: goto            223
        //   219: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   222: athrow         
        //   223: aload           12
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   231: athrow         
        //   232: astore          9
        //   234: goto            239
        //   237: astore          12
        //   239: aload           4
        //   241: ifnonnull       89
        //   244: aload           9
        //   246: lload_2        
        //   247: lconst_0       
        //   248: lcmp           
        //   249: ifle            106
        //   252: aload           4
        //   254: ifnull          293
        //   257: ifnonnull       286
        //   260: goto            267
        //   263: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: aload           7
        //   269: invokeinterface net/minecraft/util/io/netty/channel/ChannelFuture.channel:()Lnet/minecraft/util/io/netty/channel/Channel;
        //   274: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   279: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.first:()Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   284: astore          9
        //   286: aload           5
        //   288: aload           9
        //   290: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   293: checkcast       Lnet/minecraft/util/io/netty/channel/ChannelInitializer;
        //   296: astore          10
        //   298: aload           4
        //   300: ifnull          331
        //   303: aload           10
        //   305: instanceof      Lio/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy;
        //   308: ifeq            350
        //   311: goto            318
        //   314: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   317: athrow         
        //   318: aload           5
        //   320: iconst_1       
        //   321: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   324: goto            331
        //   327: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   330: athrow         
        //   331: aload           5
        //   333: aload           9
        //   335: aload           10
        //   337: checkcast       Lio/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy;
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.Vulcan_U:([Ljava/lang/Object;)Lnet/minecraft/util/io/netty/channel/ChannelInitializer;
        //   347: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   350: goto            355
        //   353: astore          10
        //   355: aload           4
        //   357: ifnonnull       31
        //   360: aload_0        
        //   361: getfield        io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.injectedFutures:Ljava/util/List;
        //   364: invokeinterface java/util/List.clear:()V
        //   369: aload_0        
        //   370: getfield        io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.injectedLists:Ljava/util/List;
        //   373: lload_2        
        //   374: lconst_0       
        //   375: lcmp           
        //   376: iflt            48
        //   379: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   384: astore          6
        //   386: aload           6
        //   388: invokeinterface java/util/Iterator.hasNext:()Z
        //   393: ifeq            538
        //   396: aload           6
        //   398: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   403: checkcast       Ljava/util/Map;
        //   406: astore          7
        //   408: lload_2        
        //   409: lconst_0       
        //   410: lcmp           
        //   411: ifle            553
        //   414: aload           4
        //   416: ifnull          553
        //   419: aload           7
        //   421: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   426: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   431: astore          8
        //   433: aload           8
        //   435: invokeinterface java/util/Iterator.hasNext:()Z
        //   440: ifeq            522
        //   443: aload           8
        //   445: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   450: checkcast       Ljava/lang/reflect/Field;
        //   453: astore          9
        //   455: aload           9
        //   457: iconst_1       
        //   458: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   461: aload           7
        //   463: aload           9
        //   465: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   470: astore          10
        //   472: aload           10
        //   474: instanceof      Lio/github/repooper/packetevents/utils/list/ListWrapper;
        //   477: aload           4
        //   479: ifnull          393
        //   482: lload_2        
        //   483: lconst_0       
        //   484: lcmp           
        //   485: ifle            556
        //   488: ifeq            517
        //   491: aload           9
        //   493: aload           10
        //   495: aload           10
        //   497: checkcast       Lio/github/repooper/packetevents/utils/list/ListWrapper;
        //   500: iconst_0       
        //   501: anewarray       Ljava/lang/Object;
        //   504: invokevirtual   io/github/repooper/packetevents/utils/list/ListWrapper.Vulcan_r:([Ljava/lang/Object;)Ljava/util/List;
        //   507: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   510: goto            517
        //   513: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   516: athrow         
        //   517: aload           4
        //   519: ifnonnull       433
        //   522: lload_2        
        //   523: lconst_0       
        //   524: lcmp           
        //   525: iflt            553
        //   528: goto            533
        //   531: astore          8
        //   533: aload           4
        //   535: ifnonnull       386
        //   538: aload_0        
        //   539: getfield        io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.injectedLists:Ljava/util/List;
        //   542: invokeinterface java/util/List.clear:()V
        //   547: lload_2        
        //   548: lconst_0       
        //   549: lcmp           
        //   550: ifle            553
        //   553: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   556: lload_2        
        //   557: lconst_0       
        //   558: lcmp           
        //   559: ifle            566
        //   562: ifeq            578
        //   565: iconst_5       
        //   566: newarray        I
        //   568: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_b:([I)V
        //   571: goto            578
        //   574: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   577: athrow         
        //   578: return         
        //    StackMapTable: 00 2E FF 00 1F 00 06 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 00 00 50 07 00 04 FF 00 28 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 00 57 00 00 50 07 00 04 FF 00 28 00 0C 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 00 57 07 00 CF 07 00 E7 00 02 07 00 47 07 00 36 45 07 00 1D 43 07 00 47 45 07 00 1D 03 17 46 07 00 04 FF 00 14 00 0D 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 00 57 07 00 CF 07 00 E7 07 01 0C 00 01 07 00 1D 03 44 07 00 1D 43 07 00 E7 01 FF 00 02 00 0B 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 00 57 07 00 CF 00 01 07 00 1D FC 00 01 07 00 04 F9 00 04 52 07 00 1D 03 12 46 07 00 04 FF 00 14 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 01 0C 00 01 07 00 1D 03 48 07 00 1D 03 12 FF 00 02 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 E7 07 00 04 00 01 07 00 1D 01 FF 00 04 00 06 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 00 00 57 07 00 57 01 46 01 FD 00 27 07 01 43 07 00 57 FF 00 4F 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 01 43 07 00 57 07 00 47 07 00 04 00 01 07 00 1D 03 F9 00 04 FF 00 08 00 07 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 01 43 00 01 07 00 67 FC 00 01 07 00 04 F9 00 04 0E 42 01 49 01 47 07 00 1D 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  210    225    228    232    Ljava/lang/Exception;
        //  203    216    219    223    Ljava/lang/Exception;
        //  145    160    163    167    Ljava/lang/Exception;
        //  132    150    153    157    Ljava/lang/Exception;
        //  111    234    237    239    Ljava/lang/Exception;
        //  303    324    327    331    Ljava/lang/Exception;
        //  298    311    314    318    Ljava/lang/Exception;
        //  244    260    263    267    Ljava/lang/Exception;
        //  286    350    353    355    Ljava/lang/Exception;
        //  482    510    513    517    Ljava/lang/Exception;
        //  408    522    531    533    Ljava/lang/IllegalAccessException;
        //  553    571    574    578    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0147:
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
    public void Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = longValue;
        final long l = n ^ 0x16C59897F29BL;
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { n ^ 0x55999BF6F26CL, player });
        try {
            if (vulcan_L != null) {
                this.Vulcan_v(new Object[] { player, vulcan_L, l });
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
    }
    
    @Override
    public void Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long l = longValue ^ 0x2BF8A84797FDL;
        final int[] vulcan_Y = Vulcan_Y();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final int[] array2 = vulcan_Y;
        Label_0086: {
            try {
                final Object o;
                final Channel channel = (Channel)(o = vulcan_L);
                if (array2 == null) {
                    break Label_0086;
                }
                if (channel == null) {
                    return;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final Object o = vulcan_L;
                ((Channel)o).pipeline().remove(PacketEvents.Vulcan_g().Vulcan_W());
            }
            catch (final Exception ex2) {}
        }
    }
    
    @Override
    public boolean Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = longValue;
        final long l = n ^ 0xCE84B6D09CAL;
        final long i = n ^ 0x805505A7D1EL;
        final int[] vulcan_Y = Vulcan_Y();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { i, player });
        final int[] array2 = vulcan_Y;
        try {
            if (vulcan_L == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final PlayerChannelHandlerLegacy vulcan_a = this.Vulcan_a(new Object[] { vulcan_L, l });
        Label_0136: {
            PlayerChannelHandlerLegacy playerChannelHandlerLegacy;
            try {
                playerChannelHandlerLegacy = vulcan_a;
                if (longValue < 0L || array2 == null) {
                    break Label_0136;
                }
                if (playerChannelHandlerLegacy == null) {
                    return false;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
            try {
                if (playerChannelHandlerLegacy.player != null) {
                    return true;
                }
            }
            catch (final IllegalStateException ex3) {
                throw a(ex3);
            }
        }
        return false;
    }
    
    @Override
    public void Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Object;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    30: aload_2        
        //    31: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    34: astore          7
        //    36: astore          6
        //    38: aload           7
        //    40: lload_3        
        //    41: lconst_0       
        //    42: lcmp           
        //    43: iflt            63
        //    46: aload           6
        //    48: ifnull          63
        //    51: ifnull          148
        //    54: goto            61
        //    57: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    60: athrow         
        //    61: aload           7
        //    63: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x1         
        //    71: swap           
        //    72: iconst_0       
        //    73: swap           
        //    74: aastore        
        //    75: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    78: ldc             "FakeChannel"
        //    80: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    83: aload           6
        //    85: ifnull          145
        //    88: ifne            148
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: aload           7
        //   100: aload           6
        //   102: lload_3        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            153
        //   108: ifnull          151
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   121: iconst_1       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x1         
        //   126: swap           
        //   127: iconst_0       
        //   128: swap           
        //   129: aastore        
        //   130: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   133: ldc             "SpoofedChannel"
        //   135: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: ifeq            149
        //   148: return         
        //   149: aload           7
        //   151: aload           5
        //   153: invokeinterface net/minecraft/util/io/netty/channel/Channel.write:(Ljava/lang/Object;)Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   158: pop            
        //   159: return         
        //    StackMapTable: 00 0D FF 00 39 00 07 07 00 02 07 00 35 07 00 04 04 07 00 04 07 00 36 07 00 C5 00 01 07 01 25 03 41 07 00 C5 5E 07 01 25 03 4F 07 01 25 43 07 00 C5 56 07 01 25 43 01 02 00 41 07 00 C5 FF 00 01 00 07 07 00 02 07 00 35 07 00 04 04 07 00 04 07 00 36 07 00 C5 00 02 07 00 C5 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     54     57     61     Ljava/lang/IllegalStateException;
        //  63     91     94     98     Ljava/lang/IllegalStateException;
        //  88     111    114    118    Ljava/lang/IllegalStateException;
        //  98     138    141    145    Ljava/lang/IllegalStateException;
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
    
    @Override
    public void Vulcan_T(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore          4
        //    19: pop            
        //    20: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    23: aload           4
        //    25: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    28: astore          6
        //    30: astore          5
        //    32: aload           6
        //    34: lload_2        
        //    35: lconst_0       
        //    36: lcmp           
        //    37: iflt            57
        //    40: aload           5
        //    42: ifnull          57
        //    45: ifnull          142
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload           6
        //    57: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    60: iconst_1       
        //    61: anewarray       Ljava/lang/Object;
        //    64: dup_x1         
        //    65: swap           
        //    66: iconst_0       
        //    67: swap           
        //    68: aastore        
        //    69: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    72: ldc             "FakeChannel"
        //    74: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    77: aload           5
        //    79: ifnull          139
        //    82: ifne            142
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: lload_2        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: ifle            151
        //    98: aload           6
        //   100: aload           5
        //   102: ifnull          150
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   115: iconst_1       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_0       
        //   122: swap           
        //   123: aastore        
        //   124: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   127: ldc             "SpoofedChannel"
        //   129: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   138: athrow         
        //   139: ifeq            143
        //   142: return         
        //   143: aload           6
        //   145: invokeinterface net/minecraft/util/io/netty/channel/Channel.flush:()Lnet/minecraft/util/io/netty/channel/Channel;
        //   150: pop            
        //   151: return         
        //    StackMapTable: 00 0D FF 00 33 00 06 07 00 02 07 00 35 04 07 00 04 07 00 36 07 00 C5 00 01 07 01 25 03 41 07 00 C5 5E 07 01 25 03 4F 07 01 25 43 07 00 C5 56 07 01 25 43 01 02 00 46 07 00 C5 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  32     48     51     55     Ljava/lang/IllegalStateException;
        //  57     85     88     92     Ljava/lang/IllegalStateException;
        //  82     105    108    112    Ljava/lang/IllegalStateException;
        //  92     132    135    139    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0092:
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
    public void Vulcan_t(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Object;
        //    14: astore_3       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    30: aload_2        
        //    31: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    34: astore          7
        //    36: astore          6
        //    38: aload           7
        //    40: lload           4
        //    42: lconst_0       
        //    43: lcmp           
        //    44: iflt            64
        //    47: aload           6
        //    49: ifnull          64
        //    52: ifnull          150
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    61: athrow         
        //    62: aload           7
        //    64: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    67: iconst_1       
        //    68: anewarray       Ljava/lang/Object;
        //    71: dup_x1         
        //    72: swap           
        //    73: iconst_0       
        //    74: swap           
        //    75: aastore        
        //    76: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    79: ldc             "FakeChannel"
        //    81: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    84: aload           6
        //    86: ifnull          147
        //    89: ifne            150
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload           7
        //   101: aload           6
        //   103: lload           4
        //   105: lconst_0       
        //   106: lcmp           
        //   107: ifle            154
        //   110: ifnull          153
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   123: iconst_1       
        //   124: anewarray       Ljava/lang/Object;
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   135: ldc             "SpoofedChannel"
        //   137: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: ifeq            151
        //   150: return         
        //   151: aload           7
        //   153: aload_3        
        //   154: invokeinterface net/minecraft/util/io/netty/channel/Channel.writeAndFlush:(Ljava/lang/Object;)Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   159: pop            
        //   160: return         
        //    StackMapTable: 00 0D FF 00 3A 00 07 07 00 02 07 00 35 07 00 04 07 00 04 04 07 00 36 07 00 C5 00 01 07 01 25 03 41 07 00 C5 5E 07 01 25 03 50 07 01 25 43 07 00 C5 56 07 01 25 43 01 02 00 41 07 00 C5 FF 00 00 00 07 07 00 02 07 00 35 07 00 04 07 00 04 04 07 00 36 07 00 C5 00 02 07 00 C5 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  38     55     58     62     Ljava/lang/IllegalStateException;
        //  64     92     95     99     Ljava/lang/IllegalStateException;
        //  89     113    116    120    Ljava/lang/IllegalStateException;
        //  99     140    143    147    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0099:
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
    
    private PlayerChannelHandlerLegacy Vulcan_a(final Object[] array) {
        final Object o = array[0];
        final long n = EarlyChannelInjectorLegacy.a ^ (long)array[1];
        final int[] vulcan_Y = Vulcan_Y();
        final Channel channel = (Channel)o;
        final int[] array2 = vulcan_Y;
        final ChannelHandler value = channel.pipeline().get(PacketEvents.Vulcan_g().Vulcan_W());
        ChannelHandler channelHandler2 = null;
        Label_0076: {
            ChannelHandler channelHandler;
            try {
                channelHandler = (channelHandler2 = value);
                if (array2 == null) {
                    return (PlayerChannelHandlerLegacy)channelHandler2;
                }
                final boolean b = channelHandler instanceof PlayerChannelHandlerLegacy;
                if (b) {
                    break Label_0076;
                }
                return null;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final boolean b = channelHandler instanceof PlayerChannelHandlerLegacy;
                if (!b) {
                    return null;
                }
                channelHandler2 = value;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return (PlayerChannelHandlerLegacy)channelHandler2;
    }
    
    @Override
    public void Vulcan_v(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        final long l = (long)array[2] ^ 0x47B118567423L;
        final int[] vulcan_Y = Vulcan_Y();
        final PlayerChannelHandlerLegacy vulcan_a = this.Vulcan_a(new Object[] { o, l });
        final int[] array2 = vulcan_Y;
        PlayerChannelHandlerLegacy playerChannelHandlerLegacy = null;
        Label_0088: {
            try {
                playerChannelHandlerLegacy = vulcan_a;
                if (array2 == null) {
                    break Label_0088;
                }
                if (playerChannelHandlerLegacy == null) {
                    return;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
        }
        playerChannelHandlerLegacy.player = player;
    }
    
    static void Vulcan_x(final Object[] array) {
        ((EarlyChannelInjectorLegacy)array[0]).Vulcan_G(new Object[] { array[1], EarlyChannelInjectorLegacy.a ^ (long)array[2] ^ 0x55B928FB7CD9L });
    }
    
    public static void Vulcan_b(final int[] vulcan_A) {
        EarlyChannelInjectorLegacy.Vulcan_A = vulcan_A;
    }
    
    public static int[] Vulcan_Y() {
        return EarlyChannelInjectorLegacy.Vulcan_A;
    }
    
    static {
        a = Vulcan_a.a(6073108023733062651L, -5153261453252181748L, MethodHandles.lookup().lookupClass()).a(235535409979474L);
        if (Vulcan_Y() == null) {
            Vulcan_b(new int[5]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
