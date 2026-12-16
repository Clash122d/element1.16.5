// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.useentity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import java.util.Optional;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public final class WrappedPacketInUseEntity extends WrappedPacketEntityAbstraction
{
    private static Class enumEntityUseActionClass;
    private static Class obfuscatedDataInterface;
    private static Class obfuscatedHandContainerClass;
    private static Class obfuscatedTargetAndHandContainerClass;
    private static Method getObfuscatedEntityUseActionMethod;
    private static boolean v_1_7_10;
    private static boolean v_1_9;
    private static boolean v_1_17;
    private static boolean v_1_20_5;
    private WrappedPacketInUseEntity$EntityUseAction action;
    private Object obfuscatedDataObj;
    private static String[] Vulcan_N;
    private static final long c;
    
    public WrappedPacketInUseEntity(final NMSPacket nmsPacket) {
        super(nmsPacket);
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
        //    21: ldc2_w          14527807583746
        //    24: lxor           
        //    25: lstore          6
        //    27: dup2           
        //    28: ldc2_w          75306204159908
        //    31: lxor           
        //    32: lstore          8
        //    34: dup2           
        //    35: ldc2_w          10565188877555
        //    38: lxor           
        //    39: lstore          10
        //    41: pop2           
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    48: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    51: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_7_10:Z
        //    54: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    57: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    60: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    63: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_9:Z
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    69: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    72: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    75: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    78: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //    81: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    84: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_20_5:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    87: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    90: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_20_5:Z
        //    93: astore          15
        //    95: ldc             "EnumEntityUseAction"
        //    97: iconst_1       
        //    98: anewarray       Ljava/lang/Object;
        //   101: dup_x1         
        //   102: swap           
        //   103: iconst_0       
        //   104: swap           
        //   105: aastore        
        //   106: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_N:([Ljava/lang/Object;)Ljava/lang/Class;
        //   109: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   112: goto            636
        //   115: astore          16
        //   117: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //   120: aload           15
        //   122: lload_2        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: iflt            195
        //   128: ifnonnull       187
        //   131: ifeq            593
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   140: athrow         
        //   141: lload           6
        //   143: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   146: ldc             "b"
        //   148: iconst_3       
        //   149: anewarray       Ljava/lang/Object;
        //   152: dup_x1         
        //   153: swap           
        //   154: iconst_2       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_1       
        //   160: swap           
        //   161: aastore        
        //   162: dup_x2         
        //   163: dup_x2         
        //   164: pop            
        //   165: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   168: iconst_0       
        //   169: swap           
        //   170: aastore        
        //   171: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/Class;
        //   174: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   177: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_20_5:Z
        //   180: goto            187
        //   183: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   186: athrow         
        //   187: lload_2        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: iflt            341
        //   193: aload           15
        //   195: ifnonnull       341
        //   198: ifeq            284
        //   201: goto            208
        //   204: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   211: lload_2        
        //   212: lconst_0       
        //   213: lcmp           
        //   214: ifle            317
        //   217: aload           15
        //   219: ifnonnull       317
        //   222: goto            229
        //   225: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   228: athrow         
        //   229: ifnonnull       284
        //   232: goto            239
        //   235: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: lload           8
        //   241: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   244: iconst_3       
        //   245: iconst_3       
        //   246: anewarray       Ljava/lang/Object;
        //   249: dup_x1         
        //   250: swap           
        //   251: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   254: iconst_2       
        //   255: swap           
        //   256: aastore        
        //   257: dup_x1         
        //   258: swap           
        //   259: iconst_1       
        //   260: swap           
        //   261: aastore        
        //   262: dup_x2         
        //   263: dup_x2         
        //   264: pop            
        //   265: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   268: iconst_0       
        //   269: swap           
        //   270: aastore        
        //   271: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Class;
        //   274: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   277: goto            284
        //   280: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   283: athrow         
        //   284: lload           10
        //   286: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   289: ldc             "EnumEntityUseAction"
        //   291: iconst_3       
        //   292: anewarray       Ljava/lang/Object;
        //   295: dup_x1         
        //   296: swap           
        //   297: iconst_2       
        //   298: swap           
        //   299: aastore        
        //   300: dup_x1         
        //   301: swap           
        //   302: iconst_1       
        //   303: swap           
        //   304: aastore        
        //   305: dup_x2         
        //   306: dup_x2         
        //   307: pop            
        //   308: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   311: iconst_0       
        //   312: swap           
        //   313: aastore        
        //   314: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   317: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   320: lload_2        
        //   321: lconst_0       
        //   322: lcmp           
        //   323: iflt            461
        //   326: aload           15
        //   328: ifnonnull       461
        //   331: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_20_5:Z
        //   334: goto            341
        //   337: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   340: athrow         
        //   341: ifeq            389
        //   344: lload           8
        //   346: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   349: iconst_0       
        //   350: iconst_3       
        //   351: anewarray       Ljava/lang/Object;
        //   354: dup_x1         
        //   355: swap           
        //   356: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   359: iconst_2       
        //   360: swap           
        //   361: aastore        
        //   362: dup_x1         
        //   363: swap           
        //   364: iconst_1       
        //   365: swap           
        //   366: aastore        
        //   367: dup_x2         
        //   368: dup_x2         
        //   369: pop            
        //   370: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   373: iconst_0       
        //   374: swap           
        //   375: aastore        
        //   376: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Class;
        //   379: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   382: goto            389
        //   385: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   388: athrow         
        //   389: lload           10
        //   391: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   394: ldc             "d"
        //   396: iconst_3       
        //   397: anewarray       Ljava/lang/Object;
        //   400: dup_x1         
        //   401: swap           
        //   402: iconst_2       
        //   403: swap           
        //   404: aastore        
        //   405: dup_x1         
        //   406: swap           
        //   407: iconst_1       
        //   408: swap           
        //   409: aastore        
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   416: iconst_0       
        //   417: swap           
        //   418: aastore        
        //   419: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   422: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedHandContainerClass:Ljava/lang/Class;
        //   425: lload           10
        //   427: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   430: ldc             "e"
        //   432: iconst_3       
        //   433: anewarray       Ljava/lang/Object;
        //   436: dup_x1         
        //   437: swap           
        //   438: iconst_2       
        //   439: swap           
        //   440: aastore        
        //   441: dup_x1         
        //   442: swap           
        //   443: iconst_1       
        //   444: swap           
        //   445: aastore        
        //   446: dup_x2         
        //   447: dup_x2         
        //   448: pop            
        //   449: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   452: iconst_0       
        //   453: swap           
        //   454: aastore        
        //   455: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   458: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   461: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   464: aload           15
        //   466: ifnonnull       527
        //   469: ifnonnull       524
        //   472: goto            479
        //   475: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   478: athrow         
        //   479: lload           8
        //   481: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   484: iconst_2       
        //   485: iconst_3       
        //   486: anewarray       Ljava/lang/Object;
        //   489: dup_x1         
        //   490: swap           
        //   491: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   494: iconst_2       
        //   495: swap           
        //   496: aastore        
        //   497: dup_x1         
        //   498: swap           
        //   499: iconst_1       
        //   500: swap           
        //   501: aastore        
        //   502: dup_x2         
        //   503: dup_x2         
        //   504: pop            
        //   505: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   508: iconst_0       
        //   509: swap           
        //   510: aastore        
        //   511: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_i:([Ljava/lang/Object;)Ljava/lang/Class;
        //   514: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   517: goto            524
        //   520: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   523: athrow         
        //   524: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   527: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   530: iconst_0       
        //   531: istore          12
        //   533: astore          13
        //   535: astore          14
        //   537: lload           4
        //   539: aload           14
        //   541: aload           13
        //   543: iload           12
        //   545: iconst_4       
        //   546: anewarray       Ljava/lang/Object;
        //   549: dup_x1         
        //   550: swap           
        //   551: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   554: iconst_3       
        //   555: swap           
        //   556: aastore        
        //   557: dup_x1         
        //   558: swap           
        //   559: iconst_2       
        //   560: swap           
        //   561: aastore        
        //   562: dup_x1         
        //   563: swap           
        //   564: iconst_1       
        //   565: swap           
        //   566: aastore        
        //   567: dup_x2         
        //   568: dup_x2         
        //   569: pop            
        //   570: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   573: iconst_0       
        //   574: swap           
        //   575: aastore        
        //   576: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_M:([Ljava/lang/Object;)Ljava/lang/reflect/Method;
        //   579: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.getObfuscatedEntityUseActionMethod:Ljava/lang/reflect/Method;
        //   582: aload           15
        //   584: lload_2        
        //   585: lconst_0       
        //   586: lcmp           
        //   587: ifle            623
        //   590: ifnull          636
        //   593: lload           6
        //   595: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //   598: ldc             "EnumEntityUseAction"
        //   600: iconst_3       
        //   601: anewarray       Ljava/lang/Object;
        //   604: dup_x1         
        //   605: swap           
        //   606: iconst_2       
        //   607: swap           
        //   608: aastore        
        //   609: dup_x1         
        //   610: swap           
        //   611: iconst_1       
        //   612: swap           
        //   613: aastore        
        //   614: dup_x2         
        //   615: dup_x2         
        //   616: pop            
        //   617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_e:([Ljava/lang/Object;)Ljava/lang/Class;
        //   626: putstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   629: goto            636
        //   632: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   635: athrow         
        //   636: return         
        //    StackMapTable: 00 1D FF 00 73 00 0B 07 00 02 07 00 5E 04 04 04 04 04 00 00 00 07 00 5F 00 01 07 00 21 FF 00 15 00 0C 07 00 02 07 00 5E 04 04 04 04 04 00 00 00 07 00 5F 07 00 21 00 01 07 00 21 03 69 07 00 21 43 01 FF 00 07 00 0C 07 00 02 07 00 5E 04 04 04 04 04 00 00 00 07 00 5F 07 00 21 00 02 01 07 00 5F 48 07 00 21 03 50 07 00 21 43 07 00 75 45 07 00 21 03 68 07 00 21 03 60 07 00 75 53 07 00 21 43 01 6B 07 00 21 03 FB 00 47 4D 07 00 21 03 68 07 00 21 03 42 07 00 75 FB 00 41 5D 07 00 5E 48 07 00 21 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  95     112    115    636    Ljava/lang/ClassNotFoundException;
        //  117    134    137    141    Ljava/lang/ClassNotFoundException;
        //  131    180    183    187    Ljava/lang/ClassNotFoundException;
        //  187    201    204    208    Ljava/lang/ClassNotFoundException;
        //  198    222    225    229    Ljava/lang/ClassNotFoundException;
        //  208    232    235    239    Ljava/lang/ClassNotFoundException;
        //  229    277    280    284    Ljava/lang/ClassNotFoundException;
        //  317    334    337    341    Ljava/lang/ClassNotFoundException;
        //  341    382    385    389    Ljava/lang/ClassNotFoundException;
        //  461    472    475    479    Ljava/lang/ClassNotFoundException;
        //  469    517    520    524    Ljava/lang/ClassNotFoundException;
        //  537    629    632    636    Ljava/lang/ClassNotFoundException;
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
    
    public Optional Vulcan_b(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          63965953592471
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    30: astore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_7_10:Z
        //    35: ifne            70
        //    38: aload_0        
        //    39: lload           4
        //    41: iconst_1       
        //    42: anewarray       Ljava/lang/Object;
        //    45: dup_x2         
        //    46: dup_x2         
        //    47: pop            
        //    48: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    51: iconst_0       
        //    52: swap           
        //    53: aastore        
        //    54: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //    57: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //    60: if_acmpeq       78
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    73: areturn        
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: lload_2        
        //    79: lconst_0       
        //    80: lcmp           
        //    81: iflt            90
        //    84: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //    87: ifeq            233
        //    90: aload_0        
        //    91: aload           6
        //    93: lload_2        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: iflt            138
        //    99: ifnonnull       130
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   112: ifnonnull       141
        //   115: goto            122
        //   118: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   121: athrow         
        //   122: aload_0        
        //   123: goto            130
        //   126: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: aload_0        
        //   131: iconst_0       
        //   132: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   135: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   138: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   141: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   144: lload_2        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: ifle            189
        //   150: aload_0        
        //   151: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   154: aload           6
        //   156: ifnonnull       186
        //   159: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   162: ifeq            225
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   175: aload_0        
        //   176: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   179: goto            186
        //   182: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   185: athrow         
        //   186: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   189: astore          8
        //   191: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   194: dup            
        //   195: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   198: dup            
        //   199: aload           8
        //   201: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   204: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   207: astore          9
        //   209: aload           9
        //   211: iconst_0       
        //   212: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //   215: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   218: astore          7
        //   220: aload           6
        //   222: ifnull          243
        //   225: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   228: areturn        
        //   229: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   232: athrow         
        //   233: aload_0        
        //   234: iconst_0       
        //   235: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //   238: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   241: astore          7
        //   243: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   246: dup            
        //   247: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   250: dup            
        //   251: aload           7
        //   253: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   256: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   259: astore          8
        //   261: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   264: dup            
        //   265: aload           8
        //   267: iconst_0       
        //   268: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readDouble:(I)D
        //   271: aload           8
        //   273: iconst_1       
        //   274: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readDouble:(I)D
        //   277: aload           8
        //   279: iconst_2       
        //   280: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readDouble:(I)D
        //   283: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   286: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   289: areturn        
        //    StackMapTable: 00 16 FF 00 42 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 01 07 00 95 03 43 07 00 95 03 0B 4E 07 00 95 43 07 00 02 48 07 00 95 03 43 07 00 95 43 07 00 02 FF 00 07 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 02 07 00 55 02 5A 07 00 95 03 49 07 00 95 FF 00 03 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 75 07 00 55 42 07 00 55 23 43 07 00 95 03 FC 00 09 07 00 55
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     63     66     70     Ljava/lang/RuntimeException;
        //  38     74     74     78     Ljava/lang/RuntimeException;
        //  78     102    105    109    Ljava/lang/RuntimeException;
        //  90     115    118    122    Ljava/lang/RuntimeException;
        //  109    123    126    130    Ljava/lang/RuntimeException;
        //  141    165    168    172    Ljava/lang/RuntimeException;
        //  159    179    182    186    Ljava/lang/RuntimeException;
        //  220    229    229    233    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public void Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.c:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          68910455104080
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          101906613261145
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    45: astore          9
        //    47: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //    50: aload           9
        //    52: ifnonnull       287
        //    55: ifeq            277
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: aload           4
        //    67: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    70: aload           4
        //    72: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    75: aload           4
        //    77: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    80: iconst_3       
        //    81: anewarray       Ljava/lang/Object;
        //    84: dup_x2         
        //    85: dup_x2         
        //    86: pop            
        //    87: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //    90: iconst_2       
        //    91: swap           
        //    92: aastore        
        //    93: dup_x2         
        //    94: dup_x2         
        //    95: pop            
        //    96: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //    99: iconst_1       
        //   100: swap           
        //   101: aastore        
        //   102: dup_x2         
        //   103: dup_x2         
        //   104: pop            
        //   105: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Object;
        //   114: astore          10
        //   116: aload_0        
        //   117: aload           9
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: ifle            157
        //   125: ifnonnull       149
        //   128: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   131: ifnonnull       160
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   140: athrow         
        //   141: aload_0        
        //   142: goto            149
        //   145: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   148: athrow         
        //   149: aload_0        
        //   150: iconst_0       
        //   151: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   154: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   157: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   160: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   163: lload_2        
        //   164: lconst_0       
        //   165: lcmp           
        //   166: iflt            208
        //   169: aload_0        
        //   170: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   173: aload           9
        //   175: ifnonnull       205
        //   178: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   181: ifeq            272
        //   184: goto            191
        //   187: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   190: athrow         
        //   191: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   194: aload_0        
        //   195: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   204: athrow         
        //   205: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   208: astore          11
        //   210: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   213: dup            
        //   214: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   217: dup            
        //   218: aload           11
        //   220: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   223: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   226: astore          12
        //   228: aload           12
        //   230: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //   233: lload           7
        //   235: iconst_0       
        //   236: aload           10
        //   238: iconst_4       
        //   239: anewarray       Ljava/lang/Object;
        //   242: dup_x1         
        //   243: swap           
        //   244: iconst_3       
        //   245: swap           
        //   246: aastore        
        //   247: dup_x1         
        //   248: swap           
        //   249: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   252: iconst_2       
        //   253: swap           
        //   254: aastore        
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_1       
        //   262: swap           
        //   263: aastore        
        //   264: dup_x1         
        //   265: swap           
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_u:([Ljava/lang/Object;)V
        //   272: aload           9
        //   274: ifnull          435
        //   277: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_7_10:Z
        //   280: goto            287
        //   283: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   286: athrow         
        //   287: ifeq            435
        //   290: aload_0        
        //   291: lload           5
        //   293: iconst_1       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   303: iconst_0       
        //   304: swap           
        //   305: aastore        
        //   306: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   309: aload           9
        //   311: ifnonnull       390
        //   314: goto            321
        //   317: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   320: athrow         
        //   321: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   324: if_acmpne       435
        //   327: goto            334
        //   330: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   333: athrow         
        //   334: aload           4
        //   336: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   339: aload           4
        //   341: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   344: aload           4
        //   346: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   349: iconst_3       
        //   350: anewarray       Ljava/lang/Object;
        //   353: dup_x2         
        //   354: dup_x2         
        //   355: pop            
        //   356: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   359: iconst_2       
        //   360: swap           
        //   361: aastore        
        //   362: dup_x2         
        //   363: dup_x2         
        //   364: pop            
        //   365: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   368: iconst_1       
        //   369: swap           
        //   370: aastore        
        //   371: dup_x2         
        //   372: dup_x2         
        //   373: pop            
        //   374: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Object;
        //   383: goto            390
        //   386: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   389: athrow         
        //   390: astore          10
        //   392: aload_0        
        //   393: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.vec3DClass:Ljava/lang/Class;
        //   396: lload           7
        //   398: iconst_0       
        //   399: aload           10
        //   401: iconst_4       
        //   402: anewarray       Ljava/lang/Object;
        //   405: dup_x1         
        //   406: swap           
        //   407: iconst_3       
        //   408: swap           
        //   409: aastore        
        //   410: dup_x1         
        //   411: swap           
        //   412: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   415: iconst_2       
        //   416: swap           
        //   417: aastore        
        //   418: dup_x2         
        //   419: dup_x2         
        //   420: pop            
        //   421: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   424: iconst_1       
        //   425: swap           
        //   426: aastore        
        //   427: dup_x1         
        //   428: swap           
        //   429: iconst_0       
        //   430: swap           
        //   431: aastore        
        //   432: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_u:([Ljava/lang/Object;)V
        //   435: return         
        //    StackMapTable: 00 18 FF 00 3D 00 07 07 00 02 07 00 5E 04 07 00 C3 04 04 07 00 5F 00 01 07 00 95 03 FF 00 47 00 08 07 00 02 07 00 5E 04 07 00 C3 04 04 07 00 5F 07 00 55 00 01 07 00 95 03 43 07 00 95 43 07 00 02 FF 00 07 00 08 07 00 02 07 00 5E 04 07 00 C3 04 04 07 00 5F 07 00 55 00 02 07 00 02 07 00 55 02 5A 07 00 95 03 49 07 00 95 FF 00 03 00 08 07 00 02 07 00 5E 04 07 00 C3 04 04 07 00 5F 07 00 55 00 02 07 00 75 07 00 55 42 07 00 55 3F FA 00 04 45 07 00 95 43 01 5D 07 00 95 43 07 00 9E 48 07 00 95 03 73 07 00 95 43 07 00 55 2C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     58     61     65     Ljava/lang/RuntimeException;
        //  116    134    137    141    Ljava/lang/RuntimeException;
        //  128    142    145    149    Ljava/lang/RuntimeException;
        //  160    184    187    191    Ljava/lang/RuntimeException;
        //  178    198    201    205    Ljava/lang/RuntimeException;
        //  272    280    283    287    Ljava/lang/RuntimeException;
        //  287    314    317    321    Ljava/lang/RuntimeException;
        //  290    327    330    334    Ljava/lang/RuntimeException;
        //  321    383    386    390    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0321:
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
    
    public WrappedPacketInUseEntity$EntityUseAction Vulcan_M(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.action:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //    27: aload           4
        //    29: ifnonnull       178
        //    32: ifnonnull       174
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //    45: ifeq            131
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload_0        
        //    56: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //    59: aload           4
        //    61: ifnonnull       114
        //    64: goto            71
        //    67: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    70: athrow         
        //    71: ifnonnull       100
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: aload_0        
        //    82: aload_0        
        //    83: iconst_0       
        //    84: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //    87: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    90: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.getObfuscatedEntityUseActionMethod:Ljava/lang/reflect/Method;
        //   103: aload_0        
        //   104: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   114: checkcast       Ljava/lang/Enum;
        //   117: astore          5
        //   119: goto            159
        //   122: astore          6
        //   124: aload           6
        //   126: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   129: aconst_null    
        //   130: areturn        
        //   131: aload_0        
        //   132: iconst_0       
        //   133: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.enumEntityUseActionClass:Ljava/lang/Class;
        //   136: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   139: astore          5
        //   141: aload           5
        //   143: ifnonnull       159
        //   146: aload_0        
        //   147: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   150: dup_x1         
        //   151: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.action:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   154: areturn        
        //   155: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   158: athrow         
        //   159: aload_0        
        //   160: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.values:()[Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   163: aload           5
        //   165: invokevirtual   java/lang/Enum.ordinal:()I
        //   168: aaload         
        //   169: dup_x1         
        //   170: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.action:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   173: areturn        
        //   174: aload_0        
        //   175: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.action:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   178: areturn        
        //    StackMapTable: 00 11 FF 00 26 00 04 07 00 02 07 00 5E 04 07 00 5F 00 01 07 00 EC 03 48 07 00 EC 03 4B 07 00 EC 43 07 00 55 45 07 00 EC 03 4E 07 00 EC 03 4D 07 00 55 47 07 00 FA 08 FF 00 17 00 05 07 00 02 07 00 5E 04 07 00 5F 07 00 F8 00 01 07 00 EC 03 FA 00 0E 43 07 00 9E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  71     93     96     100    Ljava/lang/IllegalAccessException;
        //  55     74     77     81     Ljava/lang/IllegalAccessException;
        //  42     64     67     71     Ljava/lang/IllegalAccessException;
        //  32     48     51     55     Ljava/lang/IllegalAccessException;
        //  23     35     38     42     Ljava/lang/IllegalAccessException;
        //  100    119    122    131    Ljava/lang/IllegalAccessException;
        //  100    119    122    131    Ljava/lang/reflect/InvocationTargetException;
        //  141    155    155    159    Ljava/lang/IllegalAccessException;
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
    
    protected void Vulcan_W(final Object[] array) {
        final WrappedPacketInUseEntity$EntityUseAction action = (WrappedPacketInUseEntity$EntityUseAction)array[0];
        final long n = WrappedPacketInUseEntity.c ^ (long)array[1];
        final String[] vulcan_T = Vulcan_T();
        this.action = action;
        final String[] array2 = vulcan_T;
        final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketInUseEntity.enumEntityUseActionClass, action.ordinal() });
        Label_0084: {
            try {
                if (WrappedPacketInUseEntity.v_1_17) {
                    break Label_0084;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            this.writeEnumConstant(0, vulcan_d);
        }
        if (array2 != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public Optional Vulcan_O(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          128731989676642
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    30: astore          6
        //    32: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_9:Z
        //    35: ifeq            408
        //    38: aload_0        
        //    39: lload           4
        //    41: iconst_1       
        //    42: anewarray       Ljava/lang/Object;
        //    45: dup_x2         
        //    46: dup_x2         
        //    47: pop            
        //    48: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    51: iconst_0       
        //    52: swap           
        //    53: aastore        
        //    54: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //    57: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //    60: lload_2        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            117
        //    66: aload           6
        //    68: ifnonnull       117
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: if_acmpeq       120
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: aload_0        
        //    89: lload           4
        //    91: iconst_1       
        //    92: anewarray       Ljava/lang/Object;
        //    95: dup_x2         
        //    96: dup_x2         
        //    97: pop            
        //    98: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   101: iconst_0       
        //   102: swap           
        //   103: aastore        
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   107: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   110: goto            117
        //   113: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   116: athrow         
        //   117: if_acmpne       408
        //   120: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //   123: ifeq            372
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   132: athrow         
        //   133: aload_0        
        //   134: aload           6
        //   136: lload_2        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            181
        //   142: ifnonnull       173
        //   145: goto            152
        //   148: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   151: athrow         
        //   152: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   155: ifnonnull       184
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   164: athrow         
        //   165: aload_0        
        //   166: goto            173
        //   169: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   172: athrow         
        //   173: aload_0        
        //   174: iconst_0       
        //   175: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   178: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   181: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   184: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedHandContainerClass:Ljava/lang/Class;
        //   187: aload_0        
        //   188: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   191: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   194: lload_2        
        //   195: lconst_0       
        //   196: lcmp           
        //   197: iflt            302
        //   200: aload           6
        //   202: ifnonnull       302
        //   205: ifeq            267
        //   208: goto            215
        //   211: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   214: athrow         
        //   215: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedHandContainerClass:Ljava/lang/Class;
        //   218: aload_0        
        //   219: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   222: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   225: astore          8
        //   227: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   230: dup            
        //   231: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   234: dup            
        //   235: aload           8
        //   237: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   240: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   243: astore          9
        //   245: aload           9
        //   247: iconst_0       
        //   248: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //   251: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   254: astore          7
        //   256: lload_2        
        //   257: lconst_0       
        //   258: lcmp           
        //   259: iflt            382
        //   262: aload           6
        //   264: ifnull          382
        //   267: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   270: lload_2        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: iflt            322
        //   276: aload_0        
        //   277: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   280: aload           6
        //   282: ifnonnull       319
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   291: athrow         
        //   292: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   295: goto            302
        //   298: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   301: athrow         
        //   302: ifeq            364
        //   305: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   308: aload_0        
        //   309: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   312: goto            319
        //   315: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   318: athrow         
        //   319: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   322: astore          8
        //   324: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   327: dup            
        //   328: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   331: dup            
        //   332: aload           8
        //   334: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   337: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   340: astore          9
        //   342: aload           9
        //   344: iconst_0       
        //   345: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //   348: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   351: astore          7
        //   353: lload_2        
        //   354: lconst_0       
        //   355: lcmp           
        //   356: iflt            382
        //   359: aload           6
        //   361: ifnull          382
        //   364: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   367: areturn        
        //   368: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   371: athrow         
        //   372: aload_0        
        //   373: iconst_0       
        //   374: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //   377: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   380: astore          7
        //   382: aload           7
        //   384: ifnonnull       395
        //   387: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   390: areturn        
        //   391: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   394: athrow         
        //   395: invokestatic    io/github/repooper/packetevents/utils/player/Hand.values:()[Lio/github/repooper/packetevents/utils/player/Hand;
        //   398: aload           7
        //   400: invokevirtual   java/lang/Enum.ordinal:()I
        //   403: aaload         
        //   404: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   407: areturn        
        //   408: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   411: areturn        
        //    StackMapTable: 00 22 FF 00 4A 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 01 07 00 95 FF 00 03 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 9E 07 00 9E 45 07 00 95 03 58 07 00 95 FF 00 03 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 9E 07 00 9E 02 48 07 00 95 03 4E 07 00 95 43 07 00 02 48 07 00 95 03 43 07 00 95 43 07 00 02 FF 00 07 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 02 07 00 55 02 5A 07 00 95 03 33 54 07 00 95 FF 00 03 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 75 07 00 55 45 07 00 95 43 01 4C 07 00 95 FF 00 03 00 05 07 00 02 07 00 5E 04 04 07 00 5F 00 02 07 00 75 07 00 55 42 07 00 55 29 43 07 00 95 03 FC 00 09 07 00 F8 48 07 00 95 03 FA 00 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     71     74     78     Ljava/lang/RuntimeException;
        //  38     81     84     88     Ljava/lang/RuntimeException;
        //  78     110    113    117    Ljava/lang/RuntimeException;
        //  117    126    129    133    Ljava/lang/RuntimeException;
        //  120    145    148    152    Ljava/lang/RuntimeException;
        //  133    158    161    165    Ljava/lang/RuntimeException;
        //  152    166    169    173    Ljava/lang/RuntimeException;
        //  184    208    211    215    Ljava/lang/RuntimeException;
        //  256    285    288    292    Ljava/lang/RuntimeException;
        //  267    295    298    302    Ljava/lang/RuntimeException;
        //  302    312    315    319    Ljava/lang/RuntimeException;
        //  353    368    368    372    Ljava/lang/RuntimeException;
        //  382    391    391    395    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0078:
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
    
    public void Vulcan_d(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/player/Hand;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          125549635504752
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:()[Ljava/lang/String;
        //    37: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumHandClass:Ljava/lang/Class;
        //    40: aload_2        
        //    41: invokevirtual   io/github/repooper/packetevents/utils/player/Hand.ordinal:()I
        //    44: iconst_2       
        //    45: anewarray       Ljava/lang/Object;
        //    48: dup_x1         
        //    49: swap           
        //    50: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    53: iconst_1       
        //    54: swap           
        //    55: aastore        
        //    56: dup_x1         
        //    57: swap           
        //    58: iconst_0       
        //    59: swap           
        //    60: aastore        
        //    61: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //    64: astore          8
        //    66: astore          7
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_17:Z
        //    71: aload           7
        //    73: ifnonnull       327
        //    76: ifeq            317
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: aload_0        
        //    87: aload           7
        //    89: lload_3        
        //    90: lconst_0       
        //    91: lcmp           
        //    92: iflt            134
        //    95: ifnonnull       126
        //    98: goto            105
        //   101: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   108: ifnonnull       137
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: aload_0        
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: aload_0        
        //   127: iconst_0       
        //   128: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataInterface:Ljava/lang/Class;
        //   131: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   134: putfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   137: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedHandContainerClass:Ljava/lang/Class;
        //   140: aload_0        
        //   141: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   144: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   147: lload_3        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: ifle            252
        //   153: aload           7
        //   155: ifnonnull       252
        //   158: ifeq            217
        //   161: goto            168
        //   164: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   167: athrow         
        //   168: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedHandContainerClass:Ljava/lang/Class;
        //   171: aload_0        
        //   172: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   175: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   178: astore          9
        //   180: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   183: dup            
        //   184: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   187: dup            
        //   188: aload           9
        //   190: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   193: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   196: astore          10
        //   198: aload           10
        //   200: iconst_0       
        //   201: aload           8
        //   203: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeEnumConstant:(ILjava/lang/Enum;)V
        //   206: lload_3        
        //   207: lconst_0       
        //   208: lcmp           
        //   209: ifle            444
        //   212: aload           7
        //   214: ifnull          444
        //   217: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   220: lload_3        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            278
        //   226: aload_0        
        //   227: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   230: aload           7
        //   232: ifnonnull       275
        //   235: goto            242
        //   238: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   241: athrow         
        //   242: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   245: goto            252
        //   248: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   251: athrow         
        //   252: lload_3        
        //   253: lconst_0       
        //   254: lcmp           
        //   255: iflt            447
        //   258: ifeq            444
        //   261: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedTargetAndHandContainerClass:Ljava/lang/Class;
        //   264: aload_0        
        //   265: getfield        io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.obfuscatedDataObj:Ljava/lang/Object;
        //   268: goto            275
        //   271: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   274: athrow         
        //   275: invokevirtual   java/lang/Class.cast:(Ljava/lang/Object;)Ljava/lang/Object;
        //   278: astore          9
        //   280: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   283: dup            
        //   284: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   287: dup            
        //   288: aload           9
        //   290: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   293: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   296: astore          10
        //   298: aload           10
        //   300: iconst_0       
        //   301: aload           8
        //   303: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeEnumConstant:(ILjava/lang/Enum;)V
        //   306: lload_3        
        //   307: lconst_0       
        //   308: lcmp           
        //   309: iflt            444
        //   312: aload           7
        //   314: ifnull          444
        //   317: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.v_1_9:Z
        //   320: goto            327
        //   323: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   326: athrow         
        //   327: lload_3        
        //   328: lconst_0       
        //   329: lcmp           
        //   330: ifle            447
        //   333: ifeq            444
        //   336: aload_0        
        //   337: aload           7
        //   339: ifnonnull       438
        //   342: goto            349
        //   345: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   348: athrow         
        //   349: lload_3        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: iflt            431
        //   355: lload           5
        //   357: iconst_1       
        //   358: anewarray       Ljava/lang/Object;
        //   361: dup_x2         
        //   362: dup_x2         
        //   363: pop            
        //   364: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   367: iconst_0       
        //   368: swap           
        //   369: aastore        
        //   370: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   373: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   376: if_acmpeq       430
        //   379: goto            386
        //   382: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   385: athrow         
        //   386: aload_0        
        //   387: aload           7
        //   389: ifnonnull       438
        //   392: goto            399
        //   395: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   398: athrow         
        //   399: lload           5
        //   401: iconst_1       
        //   402: anewarray       Ljava/lang/Object;
        //   405: dup_x2         
        //   406: dup_x2         
        //   407: pop            
        //   408: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   411: iconst_0       
        //   412: swap           
        //   413: aastore        
        //   414: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   417: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   420: if_acmpne       444
        //   423: goto            430
        //   426: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   429: athrow         
        //   430: aload_0        
        //   431: goto            438
        //   434: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   437: athrow         
        //   438: iconst_0       
        //   439: aload           8
        //   441: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.writeEnumConstant:(ILjava/lang/Enum;)V
        //   444: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   447: lload_3        
        //   448: lconst_0       
        //   449: lcmp           
        //   450: iflt            457
        //   453: ifeq            470
        //   456: iconst_3       
        //   457: anewarray       Ljava/lang/String;
        //   460: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_r:([Ljava/lang/String;)V
        //   463: goto            470
        //   466: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   469: athrow         
        //   470: return         
        //    StackMapTable: 00 27 FF 00 52 00 07 07 00 02 07 00 5E 07 01 2B 04 04 07 00 5F 07 00 F8 00 01 07 00 95 03 4E 07 00 95 43 07 00 02 48 07 00 95 03 43 07 00 95 43 07 00 02 FF 00 07 00 07 07 00 02 07 00 5E 07 01 2B 04 04 07 00 5F 07 00 F8 00 02 07 00 02 07 00 55 02 5A 07 00 95 03 30 54 07 00 95 FF 00 03 00 07 07 00 02 07 00 5E 07 01 2B 04 04 07 00 5F 07 00 F8 00 02 07 00 75 07 00 55 45 07 00 95 43 01 52 07 00 95 FF 00 03 00 07 07 00 02 07 00 5E 07 01 2B 04 04 07 00 5F 07 00 F8 00 02 07 00 75 07 00 55 42 07 00 55 26 45 07 00 95 43 01 51 07 00 95 43 07 00 02 60 07 00 95 03 48 07 00 95 43 07 00 02 5A 07 00 95 03 40 07 00 02 42 07 00 95 43 07 00 02 05 42 01 49 01 48 07 00 95 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     79     82     86     Ljava/lang/RuntimeException;
        //  76     98     101    105    Ljava/lang/RuntimeException;
        //  86     111    114    118    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  137    161    164    168    Ljava/lang/RuntimeException;
        //  198    235    238    242    Ljava/lang/RuntimeException;
        //  217    245    248    252    Ljava/lang/RuntimeException;
        //  252    268    271    275    Ljava/lang/RuntimeException;
        //  298    320    323    327    Ljava/lang/RuntimeException;
        //  327    342    345    349    Ljava/lang/RuntimeException;
        //  336    379    382    386    Ljava/lang/RuntimeException;
        //  349    392    395    399    Ljava/lang/RuntimeException;
        //  386    423    426    430    Ljava/lang/RuntimeException;
        //  399    431    434    438    Ljava/lang/RuntimeException;
        //  444    463    466    470    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0086:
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
    
    public static void Vulcan_r(final String[] vulcan_N) {
        WrappedPacketInUseEntity.Vulcan_N = vulcan_N;
    }
    
    public static String[] Vulcan_T() {
        return WrappedPacketInUseEntity.Vulcan_N;
    }
    
    static {
        c = Vulcan_a.a(4414882360617430712L, 2376143687633594360L, MethodHandles.lookup().lookupClass()).a(209042641921635L);
        if (Vulcan_T() != null) {
            Vulcan_r(new String[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
