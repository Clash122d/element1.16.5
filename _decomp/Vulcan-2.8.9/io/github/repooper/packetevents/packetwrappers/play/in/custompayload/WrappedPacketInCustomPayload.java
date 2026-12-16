// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.custompayload;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.PacketEvents;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInCustomPayload extends WrappedPacket
{
    private static boolean strPresent;
    private static boolean byteArrayPresent;
    private static boolean customPacketPayloadPresent;
    private static Class CUSTOM_PACKET_PAYLOAD;
    private static Class BRAND_PAYLOAD;
    private static Class DISCARDED_PAYLOAD;
    private static Method CUSTOM_PACKET_PAYLOAD_MINECRAFT_KEY;
    private static Method CUSTOM_PACKET_PAYLOAD_PACKETDATASERIALIZER;
    private static byte isVersion_1_17;
    private static boolean isVersion_1_20_5;
    private static boolean isVersion_1_20_6;
    private static int[] Vulcan_M;
    private static final long b;
    
    public WrappedPacketInCustomPayload(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0x57B7DBB2245DL;
        final long i = longValue ^ 0x5B4C258CAA46L;
        final long j = longValue ^ 0x741AF201BDE6L;
        final int[] vulcan_W = Vulcan_W();
        Label_0462: {
            Label_0418: {
                boolean vulcan_i = false;
                Label_0373: {
                    Label_0265: {
                        boolean b = false;
                        Label_0238: {
                            Label_0157: {
                                Label_0094: {
                                    try {
                                        if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD, String.class, 0, l }) != null) {
                                            final boolean customPacketPayloadPresent;
                                            final boolean strPresent;
                                            final boolean byteArrayPresent = strPresent = (customPacketPayloadPresent = true);
                                            break Label_0094;
                                        }
                                    }
                                    catch (final UnsupportedOperationException ex) {
                                        throw a(ex);
                                    }
                                    boolean customPacketPayloadPresent;
                                    boolean strPresent;
                                    boolean byteArrayPresent = strPresent = (customPacketPayloadPresent = false);
                                    try {
                                        if (n > 0L) {
                                            WrappedPacketInCustomPayload.strPresent = strPresent;
                                            if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD, byte[].class, 0, l }) == null) {
                                                break Label_0094;
                                            }
                                            customPacketPayloadPresent = (byteArrayPresent = true);
                                        }
                                        break Label_0157;
                                    }
                                    catch (final UnsupportedOperationException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                boolean byteArrayPresent;
                                boolean customPacketPayloadPresent = byteArrayPresent = false;
                                try {
                                    if (n > 0L) {
                                        WrappedPacketInCustomPayload.byteArrayPresent = byteArrayPresent;
                                        WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD = Reflection.Vulcan_K(new Object[] { "net.minecraft.network.protocol.common.custom.CustomPacketPayload" });
                                        if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD, WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD, 0, l }) == null) {
                                            break Label_0157;
                                        }
                                        customPacketPayloadPresent = true;
                                    }
                                    break Label_0238;
                                }
                                catch (final UnsupportedOperationException ex3) {
                                    throw a(ex3);
                                }
                            }
                            boolean customPacketPayloadPresent = false;
                            try {
                                WrappedPacketInCustomPayload.customPacketPayloadPresent = customPacketPayloadPresent;
                                final boolean b2;
                                b = (b2 = WrappedPacketInCustomPayload.customPacketPayloadPresent);
                                if (n <= 0L || vulcan_W != null) {
                                    break Label_0418;
                                }
                                if (b) {
                                    break Label_0265;
                                }
                                break Label_0373;
                            }
                            catch (final UnsupportedOperationException ex4) {
                                throw a(ex4);
                            }
                        }
                        try {
                            if (b) {
                                WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD_MINECRAFT_KEY = Reflection.Vulcan_M(new Object[] { i, WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD, NMSUtils.minecraftKeyClass, 0 });
                                WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD_PACKETDATASERIALIZER = Reflection.Vulcan_k(new Object[] { WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD, 0, j, { NMSUtils.packetDataSerializerClass } });
                            }
                        }
                        catch (final UnsupportedOperationException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        WrappedPacketInCustomPayload.isVersion_1_20_5 = WrappedPacketInCustomPayload.version.Vulcan_i(ServerVersion.v_1_20_5);
                        vulcan_i = WrappedPacketInCustomPayload.version.Vulcan_i(ServerVersion.v_1_20_6);
                        if (n > 0L) {
                            WrappedPacketInCustomPayload.isVersion_1_20_6 = vulcan_i;
                            if (vulcan_W != null) {
                                break Label_0418;
                            }
                            final boolean b2 = WrappedPacketInCustomPayload.isVersion_1_20_5;
                        }
                    }
                    catch (final UnsupportedOperationException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (!vulcan_i) {
                        break Label_0462;
                    }
                    WrappedPacketInCustomPayload.BRAND_PAYLOAD = NMSUtils.Vulcan_R(new Object[] { "network.protocol.common.custom.BrandPayload" });
                }
                catch (final UnsupportedOperationException ex7) {
                    throw a(ex7);
                }
            }
            WrappedPacketInCustomPayload.DISCARDED_PAYLOAD = NMSUtils.Vulcan_R(new Object[] { "network.protocol.common.custom.DiscardedPayload" });
        }
        if (vulcan_W != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    private Object Vulcan_T(final Object[] array) {
        return this.readObject(0, WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD);
    }
    
    public String Vulcan_A(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          37496708169988
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.Vulcan_W:()[I
        //    30: astore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.customPacketPayloadPresent:Z
        //    35: aload           6
        //    37: ifnonnull       415
        //    40: ifeq            412
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: aload_0        
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.Vulcan_T:([Ljava/lang/Object;)Ljava/lang/Object;
        //    58: astore          7
        //    60: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_20_5:Z
        //    63: lload_2        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            220
        //    69: aload           6
        //    71: ifnonnull       220
        //    74: ifeq            217
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.BRAND_PAYLOAD:Ljava/lang/Class;
        //    87: aload           7
        //    89: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //    92: aload           6
        //    94: ifnonnull       147
        //    97: goto            104
        //   100: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   103: athrow         
        //   104: ifeq            139
        //   107: goto            114
        //   110: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   113: athrow         
        //   114: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   117: dup            
        //   118: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   121: dup            
        //   122: aload           7
        //   124: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   127: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   130: astore          8
        //   132: aload           8
        //   134: iconst_0       
        //   135: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   138: areturn        
        //   139: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.DISCARDED_PAYLOAD:Ljava/lang/Class;
        //   142: aload           7
        //   144: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   147: ifeq            215
        //   150: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   153: dup            
        //   154: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   157: dup            
        //   158: aload           7
        //   160: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   163: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   166: astore          8
        //   168: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_20_6:Z
        //   171: ifeq            208
        //   174: aload           8
        //   176: lload           4
        //   178: iconst_0       
        //   179: iconst_2       
        //   180: anewarray       Ljava/lang/Object;
        //   183: dup_x1         
        //   184: swap           
        //   185: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   188: iconst_1       
        //   189: swap           
        //   190: aastore        
        //   191: dup_x2         
        //   192: dup_x2         
        //   193: pop            
        //   194: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   197: iconst_0       
        //   198: swap           
        //   199: aastore        
        //   200: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/String;
        //   203: areturn        
        //   204: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload           8
        //   210: iconst_0       
        //   211: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   214: areturn        
        //   215: aconst_null    
        //   216: areturn        
        //   217: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_17:B
        //   220: iconst_m1      
        //   221: aload           6
        //   223: ifnonnull       292
        //   226: if_icmpne       276
        //   229: goto            236
        //   232: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   235: athrow         
        //   236: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   239: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   242: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   245: aload           6
        //   247: ifnonnull       268
        //   250: goto            257
        //   253: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   256: athrow         
        //   257: ifeq            271
        //   260: goto            267
        //   263: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: iconst_1       
        //   268: goto            272
        //   271: iconst_0       
        //   272: i2b            
        //   273: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_17:B
        //   276: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_17:B
        //   279: aload           6
        //   281: ifnonnull       296
        //   284: iconst_1       
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: if_icmpne       299
        //   295: iconst_2       
        //   296: goto            300
        //   299: iconst_0       
        //   300: istore          8
        //   302: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.isVersion_1_17:B
        //   305: aload           6
        //   307: ifnonnull       329
        //   310: iconst_1       
        //   311: if_icmpne       332
        //   314: goto            321
        //   317: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   320: athrow         
        //   321: iconst_3       
        //   322: goto            329
        //   325: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   328: athrow         
        //   329: goto            333
        //   332: iconst_1       
        //   333: istore          9
        //   335: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD_MINECRAFT_KEY:Ljava/lang/reflect/Method;
        //   338: aload           7
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   347: astore          10
        //   349: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   352: dup            
        //   353: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   356: dup            
        //   357: aload           10
        //   359: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   362: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   365: astore          11
        //   367: new             Ljava/lang/StringBuilder;
        //   370: dup            
        //   371: invokespecial   java/lang/StringBuilder.<init>:()V
        //   374: aload           11
        //   376: iload           8
        //   378: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   381: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   384: ldc             ":"
        //   386: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   389: aload           11
        //   391: iload           9
        //   393: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readString:(I)Ljava/lang/String;
        //   396: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   399: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   402: areturn        
        //   403: astore          8
        //   405: aload           8
        //   407: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   410: aconst_null    
        //   411: areturn        
        //   412: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.strPresent:Z
        //   415: ifeq            428
        //   418: aload_0        
        //   419: iconst_0       
        //   420: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.readString:(I)Ljava/lang/String;
        //   423: areturn        
        //   424: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   427: athrow         
        //   428: aload_0        
        //   429: lload           4
        //   431: iconst_1       
        //   432: iconst_2       
        //   433: anewarray       Ljava/lang/Object;
        //   436: dup_x1         
        //   437: swap           
        //   438: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   441: iconst_1       
        //   442: swap           
        //   443: aastore        
        //   444: dup_x2         
        //   445: dup_x2         
        //   446: pop            
        //   447: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   450: iconst_0       
        //   451: swap           
        //   452: aastore        
        //   453: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/custompayload/WrappedPacketInCustomPayload.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/String;
        //   456: areturn        
        //    StackMapTable: 00 29 FF 00 2E 00 05 07 00 02 07 00 4A 04 04 07 00 4B 00 01 07 00 A6 03 FF 00 1D 00 06 07 00 02 07 00 4A 04 04 07 00 4B 07 00 39 00 01 07 00 A6 03 4F 07 00 A6 43 01 45 07 00 A6 03 18 47 01 FF 00 38 00 07 07 00 02 07 00 4A 04 04 07 00 4B 07 00 39 07 00 04 00 01 07 00 A6 03 FA 00 06 01 42 01 4B 07 00 A6 03 50 07 00 A6 43 01 45 07 00 A6 03 40 01 02 40 01 03 4B 07 00 A6 FF 00 03 00 06 07 00 02 07 00 4A 04 04 07 00 4B 07 00 39 00 02 01 01 43 01 02 40 01 FF 00 10 00 07 07 00 02 07 00 4A 04 04 07 00 4B 07 00 39 01 00 01 07 00 A6 03 43 07 00 A6 43 01 02 40 01 FF 00 45 00 06 07 00 02 07 00 4A 04 04 07 00 4B 07 00 39 00 01 07 00 DA FA 00 08 42 01 48 07 00 A6 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  310    322    325    329    Ljava/lang/IllegalAccessException;
        //  302    314    317    321    Ljava/lang/IllegalAccessException;
        //  276    285    288    292    Ljava/lang/IllegalAccessException;
        //  236    260    263    267    Ljava/lang/IllegalAccessException;
        //  226    250    253    257    Ljava/lang/IllegalAccessException;
        //  220    229    232    236    Ljava/lang/IllegalAccessException;
        //  168    204    204    208    Ljava/lang/IllegalAccessException;
        //  84     107    110    114    Ljava/lang/IllegalAccessException;
        //  74     97     100    104    Ljava/lang/IllegalAccessException;
        //  60     77     80     84     Ljava/lang/IllegalAccessException;
        //  32     43     46     50     Ljava/lang/IllegalAccessException;
        //  217    402    403    412    Ljava/lang/IllegalAccessException;
        //  217    402    403    412    Ljava/lang/reflect/InvocationTargetException;
        //  415    424    424    428    Ljava/lang/IllegalAccessException;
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
    
    public void Vulcan_K(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = WrappedPacketInCustomPayload.b ^ longValue;
        final long l = n ^ 0x5FB6AB91234L;
        final int[] vulcan_W = Vulcan_W();
        Label_0145: {
            Label_0103: {
                Label_0075: {
                    Label_0058: {
                        boolean b;
                        try {
                            final boolean b2;
                            b = (b2 = WrappedPacketInCustomPayload.customPacketPayloadPresent);
                            if (vulcan_W != null) {
                                break Label_0075;
                            }
                            if (b) {
                                break Label_0058;
                            }
                            break Label_0058;
                        }
                        catch (final UnsupportedOperationException ex) {
                            throw a(ex);
                        }
                        try {
                            if (b) {
                                throw new UnsupportedOperationException("PacketEvents v1.8 is a dying version, setting the channel name is not supported!");
                            }
                        }
                        catch (final UnsupportedOperationException ex2) {
                            throw a(ex2);
                        }
                    }
                    boolean b2 = WrappedPacketInCustomPayload.strPresent;
                    try {
                        if (!b2) {
                            break Label_0103;
                        }
                        final WrappedPacketInCustomPayload wrappedPacketInCustomPayload = this;
                        final int n2 = 0;
                        final String s2 = s;
                        wrappedPacketInCustomPayload.writeString(n2, s2);
                        final long n3 = n;
                        final long n4 = 0L;
                        final long n5 = lcmp(n3, n4);
                        if (n5 < 0) {
                            break Label_0145;
                        }
                        final int[] array2 = vulcan_W;
                        if (array2 != null) {
                            break Label_0103;
                        }
                        break Label_0145;
                    }
                    catch (final UnsupportedOperationException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final WrappedPacketInCustomPayload wrappedPacketInCustomPayload = this;
                    final int n2 = 0;
                    final String s2 = s;
                    wrappedPacketInCustomPayload.writeString(n2, s2);
                    final long n3 = n;
                    final long n4 = 0L;
                    final long n5 = lcmp(n3, n4);
                    if (n5 >= 0) {
                        final int[] array2 = vulcan_W;
                        if (array2 != null) {
                            this.Vulcan_A(new Object[] { 1, l, s });
                        }
                    }
                }
                catch (final UnsupportedOperationException ex4) {
                    throw a(ex4);
                }
            }
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n <= 0L || vulcan_U == 0) {
                    Vulcan_C(new int[vulcan_U]);
                }
            }
            catch (final UnsupportedOperationException ex5) {
                throw a(ex5);
            }
        }
    }
    
    public byte[] Vulcan_I(final Object[] array) {
        final long l = WrappedPacketInCustomPayload.b ^ (long)array[0] ^ 0x3BE85202CA36L;
        final int[] vulcan_W = Vulcan_W();
        Label_0285: {
            boolean customPacketPayloadPresent = false;
            Label_0282: {
                try {
                    customPacketPayloadPresent = WrappedPacketInCustomPayload.customPacketPayloadPresent;
                    if (vulcan_W != null) {
                        break Label_0285;
                    }
                    if (!customPacketPayloadPresent) {
                        break Label_0282;
                    }
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                final Object vulcan_T = this.Vulcan_T(new Object[0]);
                Label_0161: {
                    boolean b2 = false;
                    Label_0078: {
                        boolean b;
                        try {
                            b = (b2 = WrappedPacketInCustomPayload.isVersion_1_20_6);
                            if (vulcan_W != null) {
                                break Label_0078;
                            }
                            if (b) {
                                break Label_0078;
                            }
                            break Label_0161;
                        }
                        catch (final IllegalAccessException ex2) {
                            throw a(ex2);
                        }
                        try {
                            if (!b) {
                                break Label_0161;
                            }
                            b2 = WrappedPacketInCustomPayload.DISCARDED_PAYLOAD.isInstance(vulcan_T);
                        }
                        catch (final IllegalAccessException ex3) {
                            throw a(ex3);
                        }
                    }
                    if (b2) {
                        return PacketEvents.Vulcan_g().Vulcan_v().Vulcan_s(new Object[] { new WrappedPacket(new NMSPacket(vulcan_T)).readObject(0, NMSUtils.byteBufClass), l });
                    }
                    return null;
                }
                final Object vulcan_h = PacketEvents.Vulcan_g().Vulcan_v().Vulcan_h(new Object[0]);
                final Object vulcan_z = NMSUtils.Vulcan_z(new Object[] { vulcan_h });
                try {
                    WrappedPacketInCustomPayload.CUSTOM_PACKET_PAYLOAD_PACKETDATASERIALIZER.invoke(vulcan_T, vulcan_z);
                }
                catch (final IllegalAccessException | InvocationTargetException ex4) {
                    ((Throwable)ex4).printStackTrace();
                }
                final byte[] vulcan_s = PacketEvents.Vulcan_g().Vulcan_v().Vulcan_s(new Object[] { vulcan_h, l });
                PacketEvents.Vulcan_g().Vulcan_v().Vulcan_w(new Object[] { vulcan_h });
                return vulcan_s;
            }
            final boolean byteArrayPresent = WrappedPacketInCustomPayload.byteArrayPresent;
            try {
                if (customPacketPayloadPresent) {
                    return this.readByteArray(0);
                }
            }
            catch (final IllegalAccessException ex5) {
                throw a(ex5);
            }
        }
        return PacketEvents.Vulcan_g().Vulcan_v().Vulcan_s(new Object[] { this.Vulcan_y(new Object[0]), l });
    }
    
    public void Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final long n = WrappedPacketInCustomPayload.b ^ longValue;
        final long l = n ^ 0xEB9FF0417B3L;
        final int[] vulcan_W = Vulcan_W();
        Label_0081: {
            Label_0057: {
                try {
                    if (vulcan_W != null) {
                        break Label_0081;
                    }
                    final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                    if (b) {
                        break Label_0057;
                    }
                    break Label_0081;
                }
                catch (final UnsupportedOperationException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                    if (!b) {
                        break Label_0081;
                    }
                    this.writeByteArray(0, array2);
                }
                catch (final UnsupportedOperationException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n >= 0L) {
                    if (vulcan_W != null) {
                        PacketEvents.Vulcan_g().Vulcan_v().Vulcan_B(new Object[] { this.Vulcan_y(new Object[0]), array2, l });
                    }
                }
            }
            catch (final UnsupportedOperationException ex3) {
                throw a(ex3);
            }
        }
    }
    
    private Object Vulcan_y(final Object[] array) {
        return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.packetDataSerializerClass))).readObject(0, NMSUtils.byteBufClass);
    }
    
    public void Vulcan_d(final Object[] array) {
        final long n = WrappedPacketInCustomPayload.b ^ (long)array[0];
        Label_0038: {
            try {
                if (this.packet == null) {
                    return;
                }
                final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                if (!b) {
                    break Label_0038;
                }
                return;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                if (!b) {
                    PacketEvents.Vulcan_g().Vulcan_v().Vulcan_K(new Object[] { this.Vulcan_y(new Object[0]) });
                }
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
    }
    
    public void Vulcan__(final Object[] array) {
        final long n = WrappedPacketInCustomPayload.b ^ (long)array[0];
        Label_0038: {
            try {
                if (this.packet == null) {
                    return;
                }
                final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                if (!b) {
                    break Label_0038;
                }
                return;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final boolean b = WrappedPacketInCustomPayload.byteArrayPresent;
                if (!b) {
                    PacketEvents.Vulcan_g().Vulcan_v().Vulcan_w(new Object[] { this.Vulcan_y(new Object[0]) });
                }
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
    }
    
    static {
        b = Vulcan_a.a(8922909332597668302L, -1523483595039911880L, MethodHandles.lookup().lookupClass()).a(268719047506034L);
        final int[] array = null;
        WrappedPacketInCustomPayload.isVersion_1_17 = -1;
        Vulcan_C(array);
    }
    
    public static void Vulcan_C(final int[] vulcan_M) {
        WrappedPacketInCustomPayload.Vulcan_M = vulcan_M;
    }
    
    public static int[] Vulcan_W() {
        return WrappedPacketInCustomPayload.Vulcan_M;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
