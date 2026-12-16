// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.modern.early;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.injector.modern.PlayerChannelHandlerModern;
import io.netty.channel.Channel;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.entity.Player;
import io.netty.channel.ChannelHandler;
import org.bukkit.plugin.PluginDescriptionFile;
import io.netty.channel.ChannelInitializer;
import me.frep.vulcan.spigot.Vulcan_u;
import java.util.Iterator;
import java.lang.reflect.Field;
import io.netty.channel.ChannelFuture;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.util.ArrayList;
import java.util.List;
import io.github.repooper.packetevents.injector.EarlyInjector;

public class EarlyChannelInjectorModern implements EarlyInjector
{
    private final List injectedFutures;
    private final List injectedLists;
    private static String[] Vulcan_m;
    private static final long a;
    
    public EarlyChannelInjectorModern() {
        this.injectedFutures = new ArrayList();
        this.injectedLists = new ArrayList();
    }
    
    @Override
    public boolean Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x1D780877C47EL;
        final String[] vulcan_Z = Vulcan_Z();
        try {
            final Object vulcan_R = NMSUtils.Vulcan_R(new Object[] { l });
            Object o = null;
            Label_0065: {
                try {
                    o = vulcan_R;
                    if (vulcan_Z == null) {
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
                String[] array2 = null;
                Label_0247: {
                    Label_0244: {
                        Label_0140: {
                            try {
                                array2 = vulcan_Z;
                                if (longValue <= 0L) {
                                    break Label_0247;
                                }
                                if (array2 == null) {
                                    break Label_0247;
                                }
                                final Object o2 = value;
                                final boolean b2;
                                final boolean b = b2 = (o2 instanceof List);
                                final String[] array3 = vulcan_Z;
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
                                final String[] array3 = vulcan_Z;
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
                                    if (vulcan_Z == null) {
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
                                    if (longValue < 0L) {
                                        break Label_0230;
                                    }
                                    final Object o3 = next;
                                    if (vulcan_Z == null) {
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
        //    14: ldc2_w          39645771150576
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          82331532321728
        //    24: lxor           
        //    25: lstore          6
        //    27: dup2           
        //    28: ldc2_w          64020569007202
        //    31: lxor           
        //    32: lstore          8
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_Z:()[Ljava/lang/String;
        //    38: astore          10
        //    40: lload           6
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
        //    87: iload           15
        //    89: aaload         
        //    90: astore          16
        //    92: aload           16
        //    94: iconst_1       
        //    95: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //    98: aconst_null    
        //    99: astore          17
        //   101: aload           16
        //   103: aload           12
        //   105: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   108: astore          17
        //   110: aload           10
        //   112: lload_2        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: iflt            392
        //   118: ifnull          377
        //   121: goto            135
        //   124: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: astore          18
        //   130: aload           18
        //   132: invokevirtual   java/lang/IllegalAccessException.printStackTrace:()V
        //   135: aload           17
        //   137: instanceof      Ljava/util/List;
        //   140: ifeq            346
        //   143: new             Lio/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern$1;
        //   146: dup            
        //   147: aload_0        
        //   148: aload           17
        //   150: checkcast       Ljava/util/List;
        //   153: invokespecial   io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern$1.<init>:(Lio/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern;Ljava/util/List;)V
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
        //   178: getfield        io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.injectedLists:Ljava/util/List;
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
        //   240: ifle            248
        //   243: ifnull          335
        //   246: aload           22
        //   248: instanceof      Lio/netty/channel/ChannelFuture;
        //   251: aload           10
        //   253: ifnull          80
        //   256: lload_2        
        //   257: lconst_0       
        //   258: lcmp           
        //   259: ifle            140
        //   262: goto            269
        //   265: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   268: athrow         
        //   269: ifeq            332
        //   272: aload_0        
        //   273: aload           22
        //   275: checkcast       Lio/netty/channel/ChannelFuture;
        //   278: lload           4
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
        //   298: invokespecial   io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_P:([Ljava/lang/Object;)V
        //   301: aload           10
        //   303: ifnonnull       216
        //   306: lload_2        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: iflt            235
        //   312: goto            319
        //   315: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   357: ifle            377
        //   360: goto            377
        //   363: astore          12
        //   365: new             Ljava/lang/IllegalStateException;
        //   368: dup            
        //   369: ldc             "PacketEvents failed to inject!"
        //   371: aload           12
        //   373: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   376: athrow         
        //   377: lload           8
        //   379: iconst_1       
        //   380: anewarray       Ljava/lang/Object;
        //   383: dup_x2         
        //   384: dup_x2         
        //   385: pop            
        //   386: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   389: iconst_0       
        //   390: swap           
        //   391: aastore        
        //   392: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_d:([Ljava/lang/Object;)Ljava/util/List;
        //   395: astore          12
        //   397: aload           12
        //   399: dup            
        //   400: astore          13
        //   402: monitorenter   
        //   403: aload           12
        //   405: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   410: astore          14
        //   412: aload           14
        //   414: invokeinterface java/util/Iterator.hasNext:()Z
        //   419: ifeq            739
        //   422: aload           14
        //   424: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   429: astore          15
        //   431: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   434: dup            
        //   435: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   438: dup            
        //   439: aload           15
        //   441: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   444: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.networkManagerClass:Ljava/lang/Class;
        //   447: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;Ljava/lang/Class;)V
        //   450: astore          16
        //   452: aload           16
        //   454: iconst_0       
        //   455: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.nettyChannelClass:Ljava/lang/Class;
        //   458: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   461: checkcast       Lio/netty/channel/Channel;
        //   464: astore          17
        //   466: aload           10
        //   468: ifnull          748
        //   471: aload           17
        //   473: lload_2        
        //   474: lconst_0       
        //   475: lcmp           
        //   476: iflt            503
        //   479: aload           10
        //   481: ifnull          503
        //   484: goto            491
        //   487: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   490: athrow         
        //   491: ifnull          412
        //   494: goto            501
        //   497: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   500: athrow         
        //   501: aload           17
        //   503: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   506: iconst_1       
        //   507: anewarray       Ljava/lang/Object;
        //   510: dup_x1         
        //   511: swap           
        //   512: iconst_0       
        //   513: swap           
        //   514: aastore        
        //   515: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   518: ldc             "FakeChannel"
        //   520: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   523: lload_2        
        //   524: lconst_0       
        //   525: lcmp           
        //   526: iflt            584
        //   529: aload           10
        //   531: ifnull          584
        //   534: ifne            412
        //   537: goto            544
        //   540: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   543: athrow         
        //   544: aload           17
        //   546: lload_2        
        //   547: lconst_0       
        //   548: lcmp           
        //   549: ifle            601
        //   552: aload           10
        //   554: ifnull          601
        //   557: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   560: iconst_1       
        //   561: anewarray       Ljava/lang/Object;
        //   564: dup_x1         
        //   565: swap           
        //   566: iconst_0       
        //   567: swap           
        //   568: aastore        
        //   569: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   572: ldc             "SpoofedChannel"
        //   574: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   577: goto            584
        //   580: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   583: athrow         
        //   584: ifeq            599
        //   587: aload           10
        //   589: ifnonnull       412
        //   592: goto            599
        //   595: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   598: athrow         
        //   599: aload           17
        //   601: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   606: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   609: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   612: invokeinterface io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lio/netty/channel/ChannelHandler;
        //   617: lload_2        
        //   618: lconst_0       
        //   619: lcmp           
        //   620: ifle            696
        //   623: aload           10
        //   625: ifnull          696
        //   628: ifnull          664
        //   631: goto            638
        //   634: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   637: athrow         
        //   638: aload           17
        //   640: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   645: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   648: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   651: invokeinterface io/netty/channel/ChannelPipeline.remove:(Ljava/lang/String;)Lio/netty/channel/ChannelHandler;
        //   656: pop            
        //   657: goto            664
        //   660: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   663: athrow         
        //   664: aload           17
        //   666: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   671: lload_2        
        //   672: lconst_0       
        //   673: lcmp           
        //   674: ifle            733
        //   677: ldc             "packet_handler"
        //   679: aload           10
        //   681: ifnull          715
        //   684: invokeinterface io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lio/netty/channel/ChannelHandler;
        //   689: goto            696
        //   692: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   695: athrow         
        //   696: ifnull          734
        //   699: aload           17
        //   701: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   706: ldc             "packet_handler"
        //   708: goto            715
        //   711: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   714: athrow         
        //   715: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   718: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   721: new             Lio/github/repooper/packetevents/injector/modern/PlayerChannelHandlerModern;
        //   724: dup            
        //   725: invokespecial   io/github/repooper/packetevents/injector/modern/PlayerChannelHandlerModern.<init>:()V
        //   728: invokeinterface io/netty/channel/ChannelPipeline.addBefore:(Ljava/lang/String;Ljava/lang/String;Lio/netty/channel/ChannelHandler;)Lio/netty/channel/ChannelPipeline;
        //   733: pop            
        //   734: aload           10
        //   736: ifnonnull       412
        //   739: aload           13
        //   741: monitorexit    
        //   742: lload_2        
        //   743: lconst_0       
        //   744: lcmp           
        //   745: ifle            748
        //   748: goto            759
        //   751: astore          24
        //   753: aload           13
        //   755: monitorexit    
        //   756: aload           24
        //   758: athrow         
        //   759: return         
        //    StackMapTable: 00 30 FF 00 4E 00 0C 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 00 00 41 01 FF 00 2B 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 00 01 07 00 67 43 07 00 67 06 44 01 FF 00 4B 00 12 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 07 00 72 07 00 77 07 00 72 07 00 57 00 00 FC 00 12 07 00 04 4C 07 00 04 50 07 00 67 43 01 6D 07 00 67 03 FA 00 0C 02 FF 00 02 00 11 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 07 00 47 07 00 04 07 00 72 07 00 77 07 00 72 00 01 07 00 63 F8 00 07 F9 00 07 FF 00 08 00 07 07 00 02 07 00 35 04 04 04 04 07 00 36 00 01 07 00 1D FF 00 0D 00 0C 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 04 07 00 45 01 01 00 00 4E 07 00 35 FF 00 13 00 0B 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 00 00 FF 00 4A 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 07 00 04 07 00 9E 07 00 B3 00 01 07 00 67 43 07 00 B3 45 07 00 67 03 41 07 00 B3 64 07 00 67 03 63 07 00 67 43 01 4A 07 00 67 03 41 07 00 B3 60 07 00 67 03 55 07 00 67 03 5B 07 00 67 43 07 00 DB 4E 07 00 67 FF 00 03 00 0E 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 07 00 57 07 00 04 07 00 9E 07 00 B3 00 02 07 00 D1 07 00 BD 51 07 00 D1 00 F8 00 04 08 FF 00 02 00 0A 07 00 02 07 00 35 04 04 04 04 07 00 36 00 07 00 51 07 00 51 00 01 07 00 63 FC 00 07 07 00 57
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  101    110    128    135    Ljava/lang/IllegalAccessException;
        //  269    306    315    319    Ljava/lang/IllegalAccessException;
        //  235    256    265    269    Ljava/lang/IllegalAccessException;
        //  110    124    124    128    Ljava/lang/IllegalAccessException;
        //  204    335    338    346    Any
        //  338    343    338    346    Any
        //  40     354    363    377    Ljava/lang/Exception;
        //  696    708    711    715    Ljava/lang/IllegalAccessException;
        //  664    689    692    696    Ljava/lang/IllegalAccessException;
        //  628    657    660    664    Ljava/lang/IllegalAccessException;
        //  601    631    634    638    Ljava/lang/IllegalAccessException;
        //  584    592    595    599    Ljava/lang/IllegalAccessException;
        //  544    577    580    584    Ljava/lang/IllegalAccessException;
        //  503    537    540    544    Ljava/lang/IllegalAccessException;
        //  471    494    497    501    Ljava/lang/IllegalAccessException;
        //  466    484    487    491    Ljava/lang/IllegalAccessException;
        //  403    748    751    759    Any
        //  751    756    751    759    Any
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
    
    private void Vulcan_P(final Object[] array) {
        final ChannelFuture channelFuture = (ChannelFuture)array[0];
        final long n = EarlyChannelInjectorModern.a ^ (long)array[1];
        final String[] vulcan_Z = Vulcan_Z();
        final List names = channelFuture.channel().pipeline().names();
        Object first = null;
        Field declaredField = null;
        final String[] array2 = vulcan_Z;
        final Iterator iterator = names.iterator();
        Label_0218: {
            Field field = null;
            ChannelHandler channelHandler = null;
        Label_0082_Outer:
            while (true) {
                Label_0169: {
                    if (!iterator.hasNext()) {
                        break Label_0169;
                    }
                    Object next = iterator.next();
                    while (true) {
                        final ChannelHandler value = channelFuture.channel().pipeline().get((String)next);
                        Label_0164: {
                            try {
                                final Class<? extends ChannelHandler> class1 = value.getClass();
                                declaredField = class1.getDeclaredField(Vulcan_u.c(class1, "childHandler"));
                                declaredField.setAccessible(true);
                                field = declaredField;
                                channelHandler = value;
                                if (n <= 0L) {
                                    break Label_0218;
                                }
                                field.get(channelHandler);
                                first = value;
                                try {
                                    if (array2 != null) {
                                        break Label_0164;
                                    }
                                    break Label_0218;
                                }
                                catch (final Exception ex) {
                                    throw a(ex);
                                }
                            }
                            catch (final Exception ex2) {}
                        }
                        if (array2 != null) {
                            continue Label_0082_Outer;
                        }
                        try {
                            final Object value2;
                            final String s = (String)(next = (value2 = first));
                            if (n <= 0L) {
                                continue;
                            }
                            if (array2 == null) {
                                break Label_0218;
                            }
                            if (s != null) {
                                break Label_0218;
                            }
                        }
                        catch (final Exception ex3) {
                            throw a(ex3);
                        }
                        break;
                    }
                }
                break;
            }
            first = channelFuture.channel().pipeline().first();
            try {
                final Object value2 = field.get(channelHandler);
                final PEChannelInitializerModern value3 = new PEChannelInitializerModern((ChannelInitializer)value2);
                declaredField.setAccessible(true);
                declaredField.set(first, value3);
                this.injectedFutures.add(channelFuture);
            }
            catch (final IllegalAccessException ex4) {
                final ClassLoader classLoader = ((String)first).getClass().getClassLoader();
                if (classLoader.getClass().getName().equals("org.bukkit.plugin.java.PluginClassLoader")) {
                    PluginDescriptionFile pluginDescriptionFile = null;
                    try {
                        pluginDescriptionFile = (PluginDescriptionFile)PluginDescriptionFile.class.getDeclaredField("description").get(classLoader);
                    }
                    catch (final IllegalAccessException | NoSuchFieldException ex5) {
                        ((Throwable)ex5).printStackTrace();
                    }
                    throw new IllegalStateException("PacketEvents failed to inject, because of " + ((String)first).getClass().getName() + ", you might want to try running without " + pluginDescriptionFile.getName() + "?");
                }
                throw new IllegalStateException("PacketEvents failed to find core component 'childHandler', please check your plugins. issue: " + ((String)first).getClass().getName());
            }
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
        //    12: aconst_null    
        //    13: astore          5
        //    15: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_Z:()[Ljava/lang/String;
        //    18: aload_0        
        //    19: getfield        io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.injectedFutures:Ljava/util/List;
        //    22: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    27: astore          6
        //    29: astore          4
        //    31: aload           6
        //    33: invokeinterface java/util/Iterator.hasNext:()Z
        //    38: ifeq            360
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    48: checkcast       Lio/netty/channel/ChannelFuture;
        //    51: astore          7
        //    53: aload           7
        //    55: invokeinterface io/netty/channel/ChannelFuture.channel:()Lio/netty/channel/Channel;
        //    60: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //    65: invokeinterface io/netty/channel/ChannelPipeline.names:()Ljava/util/List;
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
        //   113: invokeinterface io/netty/channel/ChannelFuture.channel:()Lio/netty/channel/Channel;
        //   118: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   123: aload           11
        //   125: invokeinterface io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lio/netty/channel/ChannelHandler;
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
        //   153: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: ifnonnull       191
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   198: checkcast       Lio/netty/channel/ChannelInitializer;
        //   201: astore          13
        //   203: aload           13
        //   205: aload           4
        //   207: ifnull          232
        //   210: instanceof      Lio/github/repooper/packetevents/injector/modern/early/PEChannelInitializerModern;
        //   213: ifeq            234
        //   216: goto            223
        //   219: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   222: athrow         
        //   223: aload           12
        //   225: goto            232
        //   228: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   263: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: aload           7
        //   269: invokeinterface io/netty/channel/ChannelFuture.channel:()Lio/netty/channel/Channel;
        //   274: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   279: invokeinterface io/netty/channel/ChannelPipeline.first:()Lio/netty/channel/ChannelHandler;
        //   284: astore          9
        //   286: aload           5
        //   288: aload           9
        //   290: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   293: checkcast       Lio/netty/channel/ChannelInitializer;
        //   296: astore          10
        //   298: aload           4
        //   300: ifnull          331
        //   303: aload           10
        //   305: instanceof      Lio/github/repooper/packetevents/injector/modern/early/PEChannelInitializerModern;
        //   308: ifeq            350
        //   311: goto            318
        //   314: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   317: athrow         
        //   318: aload           5
        //   320: iconst_1       
        //   321: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   324: goto            331
        //   327: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   330: athrow         
        //   331: aload           5
        //   333: aload           9
        //   335: aload           10
        //   337: checkcast       Lio/github/repooper/packetevents/injector/modern/early/PEChannelInitializerModern;
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   io/github/repooper/packetevents/injector/modern/early/PEChannelInitializerModern.Vulcan_Z:([Ljava/lang/Object;)Lio/netty/channel/ChannelInitializer;
        //   347: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   350: goto            355
        //   353: astore          10
        //   355: aload           4
        //   357: ifnonnull       31
        //   360: aload_0        
        //   361: getfield        io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.injectedFutures:Ljava/util/List;
        //   364: invokeinterface java/util/List.clear:()V
        //   369: aload_0        
        //   370: getfield        io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.injectedLists:Ljava/util/List;
        //   373: lload_2        
        //   374: lconst_0       
        //   375: lcmp           
        //   376: ifle            48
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
        //   485: iflt            556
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
        //   513: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   539: getfield        io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.injectedLists:Ljava/util/List;
        //   542: invokeinterface java/util/List.clear:()V
        //   547: lload_2        
        //   548: lconst_0       
        //   549: lcmp           
        //   550: iflt            553
        //   553: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   556: lload_2        
        //   557: lconst_0       
        //   558: lcmp           
        //   559: ifle            566
        //   562: ifne            579
        //   565: iconst_4       
        //   566: anewarray       Ljava/lang/String;
        //   569: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_H:([Ljava/lang/String;)V
        //   572: goto            579
        //   575: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   578: athrow         
        //   579: return         
        //    StackMapTable: 00 2E FF 00 1F 00 06 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 00 00 50 07 00 04 FF 00 28 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 00 57 00 00 50 07 00 04 FF 00 28 00 0C 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 00 57 07 00 BD 07 00 DB 00 02 07 00 47 07 00 36 45 07 00 1D 43 07 00 47 45 07 00 1D 03 17 46 07 00 04 FF 00 14 00 0D 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 00 57 07 00 BD 07 00 DB 07 01 00 00 01 07 00 1D 03 44 07 00 1D 43 07 00 DB 01 FF 00 02 00 0B 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 00 57 07 00 BD 00 01 07 00 1D FC 00 01 07 00 04 F9 00 04 52 07 00 1D 03 12 46 07 00 04 FF 00 14 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 01 00 00 01 07 00 1D 03 48 07 00 1D 03 12 FF 00 02 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 00 61 07 00 51 07 00 DB 07 00 04 00 01 07 00 1D 01 FF 00 04 00 06 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 00 00 57 07 00 57 01 46 01 FD 00 27 07 01 36 07 00 57 FF 00 4F 00 0A 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 01 36 07 00 57 07 00 47 07 00 04 00 01 07 00 1D 03 F9 00 04 FF 00 08 00 07 07 00 02 07 00 35 04 07 00 36 07 00 47 07 00 57 07 01 36 00 01 07 00 67 FC 00 01 07 00 04 F9 00 04 0E 42 01 49 01 48 07 00 1D 03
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
        //  553    572    575    579    Ljava/lang/Exception;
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
        final String[] vulcan_Z = Vulcan_Z();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final String[] array2 = vulcan_Z;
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
        final long l = n ^ 0x6FA5A70EC282L;
        final long i = n ^ 0x805505A7D1EL;
        final String[] vulcan_Z = Vulcan_Z();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { i, player });
        final String[] array2 = vulcan_Z;
        try {
            if (vulcan_L == null) {
                return false;
            }
        }
        catch (final IllegalStateException ex) {
            throw a(ex);
        }
        final PlayerChannelHandlerModern vulcan_P = this.Vulcan_P(new Object[] { l, vulcan_L });
        Label_0138: {
            PlayerChannelHandlerModern playerChannelHandlerModern;
            try {
                playerChannelHandlerModern = vulcan_P;
                if (longValue < 0L || array2 == null) {
                    break Label_0138;
                }
                if (playerChannelHandlerModern == null) {
                    return false;
                }
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
            try {
                if (playerChannelHandlerModern.player != null) {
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
        //    27: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_Z:()[Ljava/lang/String;
        //    30: aload_2        
        //    31: checkcast       Lio/netty/channel/Channel;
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
        //    57: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //    94: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: aload           7
        //   100: aload           6
        //   102: lload_3        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            153
        //   108: ifnull          151
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   141: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: ifeq            149
        //   148: return         
        //   149: aload           7
        //   151: aload           5
        //   153: invokeinterface io/netty/channel/Channel.write:(Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;
        //   158: pop            
        //   159: return         
        //    StackMapTable: 00 0D FF 00 39 00 07 07 00 02 07 00 35 07 00 04 04 07 00 04 07 00 36 07 00 B3 00 01 07 00 93 03 41 07 00 B3 5E 07 00 93 03 4F 07 00 93 43 07 00 B3 56 07 00 93 43 01 02 00 41 07 00 B3 FF 00 01 00 07 07 00 02 07 00 35 07 00 04 04 07 00 04 07 00 36 07 00 B3 00 02 07 00 B3 07 00 04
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
        //    20: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_Z:()[Ljava/lang/String;
        //    23: aload           4
        //    25: checkcast       Lio/netty/channel/Channel;
        //    28: astore          6
        //    30: astore          5
        //    32: aload           6
        //    34: lload_2        
        //    35: lconst_0       
        //    36: lcmp           
        //    37: ifle            57
        //    40: aload           5
        //    42: ifnull          57
        //    45: ifnull          142
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //    88: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: lload_2        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: iflt            151
        //    98: aload           6
        //   100: aload           5
        //   102: ifnull          150
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   135: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   138: athrow         
        //   139: ifeq            143
        //   142: return         
        //   143: aload           6
        //   145: invokeinterface io/netty/channel/Channel.flush:()Lio/netty/channel/Channel;
        //   150: pop            
        //   151: return         
        //    StackMapTable: 00 0D FF 00 33 00 06 07 00 02 07 00 35 04 07 00 04 07 00 36 07 00 B3 00 01 07 00 93 03 41 07 00 B3 5E 07 00 93 03 4F 07 00 93 43 07 00 B3 56 07 00 93 43 01 02 00 46 07 00 B3 00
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
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore          5
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.Vulcan_Z:()[Ljava/lang/String;
        //    31: aload           4
        //    33: checkcast       Lio/netty/channel/Channel;
        //    36: astore          7
        //    38: astore          6
        //    40: aload           7
        //    42: lload_2        
        //    43: lconst_0       
        //    44: lcmp           
        //    45: ifle            65
        //    48: aload           6
        //    50: ifnull          65
        //    53: ifnull          150
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: aload           7
        //    65: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    68: iconst_1       
        //    69: anewarray       Ljava/lang/Object;
        //    72: dup_x1         
        //    73: swap           
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    80: ldc             "FakeChannel"
        //    82: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    85: aload           6
        //    87: ifnull          147
        //    90: ifne            150
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload           7
        //   102: aload           6
        //   104: lload_2        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: iflt            155
        //   110: ifnull          153
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   143: invokestatic    io/github/repooper/packetevents/injector/modern/early/EarlyChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: ifeq            151
        //   150: return         
        //   151: aload           7
        //   153: aload           5
        //   155: invokeinterface io/netty/channel/Channel.writeAndFlush:(Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;
        //   160: pop            
        //   161: return         
        //    StackMapTable: 00 0D FF 00 3B 00 07 07 00 02 07 00 35 04 07 00 04 07 00 04 07 00 36 07 00 B3 00 01 07 00 93 03 41 07 00 B3 5E 07 00 93 03 4F 07 00 93 43 07 00 B3 56 07 00 93 43 01 02 00 41 07 00 B3 FF 00 01 00 07 07 00 02 07 00 35 04 07 00 04 07 00 04 07 00 36 07 00 B3 00 02 07 00 B3 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  40     56     59     63     Ljava/lang/IllegalStateException;
        //  65     93     96     100    Ljava/lang/IllegalStateException;
        //  90     113    116    120    Ljava/lang/IllegalStateException;
        //  100    140    143    147    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    private PlayerChannelHandlerModern Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = EarlyChannelInjectorModern.a ^ longValue;
        final String[] vulcan_Z = Vulcan_Z();
        final Channel channel = (Channel)o;
        final String[] array2 = vulcan_Z;
        final ChannelHandler value = channel.pipeline().get(PacketEvents.Vulcan_g().Vulcan_W());
        ChannelHandler channelHandler2 = null;
        Label_0076: {
            ChannelHandler channelHandler;
            try {
                channelHandler = (channelHandler2 = value);
                if (array2 == null) {
                    return (PlayerChannelHandlerModern)channelHandler2;
                }
                final boolean b = channelHandler instanceof PlayerChannelHandlerModern;
                if (b) {
                    break Label_0076;
                }
                return null;
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
            try {
                final boolean b = channelHandler instanceof PlayerChannelHandlerModern;
                if (!b) {
                    return null;
                }
                channelHandler2 = value;
            }
            catch (final IllegalStateException ex2) {
                throw a(ex2);
            }
        }
        return (PlayerChannelHandlerModern)channelHandler2;
    }
    
    @Override
    public void Vulcan_v(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        final long l = (long)array[2] ^ 0x24FCF435BF6BL;
        final String[] vulcan_Z = Vulcan_Z();
        final PlayerChannelHandlerModern vulcan_P = this.Vulcan_P(new Object[] { l, o });
        final String[] array2 = vulcan_Z;
        PlayerChannelHandlerModern playerChannelHandlerModern = null;
        Label_0088: {
            try {
                playerChannelHandlerModern = vulcan_P;
                if (array2 == null) {
                    break Label_0088;
                }
                if (playerChannelHandlerModern == null) {
                    return;
                }
            }
            catch (final IllegalStateException ex) {
                throw a(ex);
            }
        }
        playerChannelHandlerModern.player = player;
    }
    
    static void Vulcan_B(final Object[] array) {
        ((EarlyChannelInjectorModern)array[0]).Vulcan_P(new Object[] { array[1], EarlyChannelInjectorModern.a ^ (long)array[2] ^ 0x7DC9DAE08B7EL });
    }
    
    public static void Vulcan_H(final String[] vulcan_m) {
        EarlyChannelInjectorModern.Vulcan_m = vulcan_m;
    }
    
    public static String[] Vulcan_Z() {
        return EarlyChannelInjectorModern.Vulcan_m;
    }
    
    static {
        a = Vulcan_a.a(6237336239793559617L, 6766492746711858979L, MethodHandles.lookup().lookupClass()).a(79981040457414L);
        if (Vulcan_Z() == null) {
            Vulcan_H(new String[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
