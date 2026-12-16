// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.attributesnapshot;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.ArrayList;
import java.util.Collection;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import java.util.Objects;
import java.util.List;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class AttributeSnapshotWrapper extends WrappedPacket
{
    private static byte constructorMode;
    private static Constructor attributeSnapshotConstructor;
    private static Class attributeSnapshotClass;
    private static Class attributeBaseClass;
    private static Field iRegistryAttributeBaseField;
    private static Method getiRegistryByMinecraftKeyMethod;
    private static Class holderClass;
    private static Method accessHolderValueMethod;
    private static boolean hasHolder;
    private static boolean stringKeyPresent;
    private static final long b;
    
    public AttributeSnapshotWrapper(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public AttributeSnapshotWrapper(final String s, final double d, final List list) {
        final long n = AttributeSnapshotWrapper.b ^ 0x1A9861BC8BDCL ^ 0x262D380AFC8BL;
        super(Objects.requireNonNull(Vulcan_K(new Object[] { (int)(n >>> 32), s, (int)(n << 32 >>> 48), d, list, (int)(char)(n << 48 >>> 48) })).packet);
    }
    
    public static AttributeSnapshotWrapper Vulcan_K(final Object[] p0) {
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
        //    10: istore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          6
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Double;
        //    36: invokevirtual   java/lang/Double.doubleValue:()D
        //    39: dstore_1       
        //    40: dup            
        //    41: iconst_4       
        //    42: aaload         
        //    43: checkcast       Ljava/util/Collection;
        //    46: astore          5
        //    48: dup            
        //    49: iconst_5       
        //    50: aaload         
        //    51: checkcast       Ljava/lang/Integer;
        //    54: invokevirtual   java/lang/Integer.intValue:()I
        //    57: istore          7
        //    59: pop            
        //    60: iload_3        
        //    61: i2l            
        //    62: bipush          32
        //    64: lshl           
        //    65: iload           6
        //    67: i2l            
        //    68: bipush          48
        //    70: lshl           
        //    71: bipush          32
        //    73: lushr          
        //    74: lor            
        //    75: iload           7
        //    77: i2l            
        //    78: bipush          48
        //    80: lshl           
        //    81: bipush          48
        //    83: lushr          
        //    84: lor            
        //    85: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.b:J
        //    88: lxor           
        //    89: lstore          8
        //    91: lload           8
        //    93: dup2           
        //    94: ldc2_w          24576555545060
        //    97: lxor           
        //    98: lstore          10
        //   100: dup2           
        //   101: ldc2_w          79671932397898
        //   104: lxor           
        //   105: lstore          12
        //   107: pop2           
        //   108: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.Vulcan_g:()Ljava/lang/String;
        //   111: aconst_null    
        //   112: astore          15
        //   114: astore          14
        //   116: ldc             "core.Holder"
        //   118: iconst_1       
        //   119: anewarray       Ljava/lang/Object;
        //   122: dup_x1         
        //   123: swap           
        //   124: iconst_0       
        //   125: swap           
        //   126: aastore        
        //   127: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   130: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.holderClass:Ljava/lang/Class;
        //   133: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.holderClass:Ljava/lang/Class;
        //   136: aload           14
        //   138: ifnull          219
        //   141: ifnull          216
        //   144: goto            151
        //   147: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   150: athrow         
        //   151: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES:Ljava/lang/Class;
        //   154: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.holderClass:Ljava/lang/Class;
        //   157: iconst_0       
        //   158: lload           10
        //   160: iconst_4       
        //   161: anewarray       Ljava/lang/Object;
        //   164: dup_x2         
        //   165: dup_x2         
        //   166: pop            
        //   167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   170: iconst_3       
        //   171: swap           
        //   172: aastore        
        //   173: dup_x1         
        //   174: swap           
        //   175: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   178: iconst_2       
        //   179: swap           
        //   180: aastore        
        //   181: dup_x1         
        //   182: swap           
        //   183: iconst_1       
        //   184: swap           
        //   185: aastore        
        //   186: dup_x1         
        //   187: swap           
        //   188: iconst_0       
        //   189: swap           
        //   190: aastore        
        //   191: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //   194: ifnull          212
        //   197: goto            204
        //   200: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   203: athrow         
        //   204: iconst_1       
        //   205: goto            213
        //   208: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   211: athrow         
        //   212: iconst_0       
        //   213: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.hasHolder:Z
        //   216: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   219: aload           14
        //   221: iload           7
        //   223: ifle            268
        //   226: ifnull          266
        //   229: ifnonnull       324
        //   232: goto            239
        //   235: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   238: athrow         
        //   239: ldc             "AttributeSnapshot"
        //   241: iconst_1       
        //   242: anewarray       Ljava/lang/Object;
        //   245: dup_x1         
        //   246: swap           
        //   247: iconst_0       
        //   248: swap           
        //   249: aastore        
        //   250: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   253: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   256: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   259: goto            266
        //   262: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   265: athrow         
        //   266: aload           14
        //   268: ifnull          321
        //   271: ifnonnull       324
        //   274: goto            281
        //   277: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   280: athrow         
        //   281: lload           12
        //   283: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES:Ljava/lang/Class;
        //   286: ldc             "AttributeSnapshot"
        //   288: iconst_3       
        //   289: anewarray       Ljava/lang/Object;
        //   292: dup_x1         
        //   293: swap           
        //   294: iconst_2       
        //   295: swap           
        //   296: aastore        
        //   297: dup_x1         
        //   298: swap           
        //   299: iconst_1       
        //   300: swap           
        //   301: aastore        
        //   302: dup_x2         
        //   303: dup_x2         
        //   304: pop            
        //   305: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   308: iconst_0       
        //   309: swap           
        //   310: aastore        
        //   311: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   314: goto            321
        //   317: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   320: athrow         
        //   321: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   324: iload           7
        //   326: ifle            386
        //   329: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   332: aload           14
        //   334: ifnull          379
        //   337: ifnonnull       625
        //   340: goto            347
        //   343: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   346: athrow         
        //   347: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   350: iconst_4       
        //   351: anewarray       Ljava/lang/Class;
        //   354: dup            
        //   355: iconst_0       
        //   356: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES:Ljava/lang/Class;
        //   359: aastore        
        //   360: dup            
        //   361: iconst_1       
        //   362: ldc             Ljava/lang/String;.class
        //   364: aastore        
        //   365: dup            
        //   366: iconst_2       
        //   367: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   370: aastore        
        //   371: dup            
        //   372: iconst_3       
        //   373: ldc             Ljava/util/Collection;.class
        //   375: aastore        
        //   376: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   379: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   382: iconst_0       
        //   383: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.constructorMode:B
        //   386: goto            625
        //   389: astore          16
        //   391: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   394: iconst_3       
        //   395: anewarray       Ljava/lang/Class;
        //   398: dup            
        //   399: iconst_0       
        //   400: ldc             Ljava/lang/String;.class
        //   402: aastore        
        //   403: dup            
        //   404: iconst_1       
        //   405: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   408: aastore        
        //   409: dup            
        //   410: iconst_2       
        //   411: ldc             Ljava/util/Collection;.class
        //   413: aastore        
        //   414: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   417: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   420: iconst_1       
        //   421: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.constructorMode:B
        //   424: goto            625
        //   427: astore          17
        //   429: iconst_2       
        //   430: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.constructorMode:B
        //   433: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   436: aload           14
        //   438: ifnull          472
        //   441: ifnonnull       475
        //   444: goto            451
        //   447: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   450: athrow         
        //   451: ldc             "AttributeBase"
        //   453: iconst_1       
        //   454: anewarray       Ljava/lang/Object;
        //   457: dup_x1         
        //   458: swap           
        //   459: iconst_0       
        //   460: swap           
        //   461: aastore        
        //   462: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   465: goto            472
        //   468: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   471: athrow         
        //   472: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   475: iload           6
        //   477: ifle            528
        //   480: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   483: aload           14
        //   485: ifnull          525
        //   488: ifnonnull       538
        //   491: goto            498
        //   494: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   497: athrow         
        //   498: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   501: iconst_3       
        //   502: anewarray       Ljava/lang/Class;
        //   505: dup            
        //   506: iconst_0       
        //   507: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   510: aastore        
        //   511: dup            
        //   512: iconst_1       
        //   513: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   516: aastore        
        //   517: dup            
        //   518: iconst_2       
        //   519: ldc             Ljava/util/Collection;.class
        //   521: aastore        
        //   522: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   525: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   528: goto            538
        //   531: astore          18
        //   533: aload           18
        //   535: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   538: ldc             "IRegistry"
        //   540: iconst_1       
        //   541: anewarray       Ljava/lang/Object;
        //   544: dup_x1         
        //   545: swap           
        //   546: iconst_0       
        //   547: swap           
        //   548: aastore        
        //   549: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   552: astore          18
        //   554: aload           18
        //   556: aload           14
        //   558: iload           7
        //   560: iflt            596
        //   563: ifnull          594
        //   566: ifnull          625
        //   569: goto            576
        //   572: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   575: athrow         
        //   576: aload           18
        //   578: ldc             "ATTRIBUTE"
        //   580: dup2           
        //   581: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   584: swap           
        //   585: pop            
        //   586: invokevirtual   java/lang/Class.getField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   589: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.iRegistryAttributeBaseField:Ljava/lang/reflect/Field;
        //   592: aload           18
        //   594: ldc             "get"
        //   596: iconst_1       
        //   597: anewarray       Ljava/lang/Class;
        //   600: dup            
        //   601: iconst_0       
        //   602: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //   605: aastore        
        //   606: swap           
        //   607: dup_x2         
        //   608: pop            
        //   609: dup2_x1        
        //   610: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //   613: swap           
        //   614: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   617: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.getiRegistryByMinecraftKeyMethod:Ljava/lang/reflect/Method;
        //   620: goto            625
        //   623: astore          19
        //   625: new             Ljava/util/ArrayList;
        //   628: dup            
        //   629: aload           5
        //   631: invokeinterface java/util/Collection.size:()I
        //   636: invokespecial   java/util/ArrayList.<init>:(I)V
        //   639: astore          16
        //   641: aload           5
        //   643: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   648: astore          17
        //   650: aload           17
        //   652: invokeinterface java/util/Iterator.hasNext:()Z
        //   657: ifeq            723
        //   660: aload           17
        //   662: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   667: checkcast       Lio/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper;
        //   670: astore          18
        //   672: aload           16
        //   674: aload           18
        //   676: iconst_0       
        //   677: anewarray       Ljava/lang/Object;
        //   680: invokevirtual   io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.Vulcan_J:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   683: iconst_0       
        //   684: anewarray       Ljava/lang/Object;
        //   687: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   690: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   695: pop            
        //   696: aload           14
        //   698: iload           6
        //   700: ifle            815
        //   703: ifnull          788
        //   706: aload           14
        //   708: ifnonnull       650
        //   711: iload           7
        //   713: iflt            696
        //   716: goto            723
        //   719: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   722: athrow         
        //   723: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.constructorMode:B
        //   726: tableswitch {
        //                0: 752
        //                1: 788
        //                2: 820
        //          default: 896
        //        }
        //   752: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   755: iconst_4       
        //   756: anewarray       Ljava/lang/Object;
        //   759: dup            
        //   760: iconst_0       
        //   761: aconst_null    
        //   762: aastore        
        //   763: dup            
        //   764: iconst_1       
        //   765: aload           4
        //   767: aastore        
        //   768: dup            
        //   769: iconst_2       
        //   770: dload_1        
        //   771: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   774: aastore        
        //   775: dup            
        //   776: iconst_3       
        //   777: aload           16
        //   779: aastore        
        //   780: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   783: astore          15
        //   785: goto            898
        //   788: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   791: iconst_3       
        //   792: anewarray       Ljava/lang/Object;
        //   795: dup            
        //   796: iconst_0       
        //   797: aload           4
        //   799: aastore        
        //   800: dup            
        //   801: iconst_1       
        //   802: dload_1        
        //   803: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   806: aastore        
        //   807: dup            
        //   808: iconst_2       
        //   809: aload           16
        //   811: aastore        
        //   812: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   815: astore          15
        //   817: goto            898
        //   820: aload           4
        //   822: iconst_1       
        //   823: anewarray       Ljava/lang/Object;
        //   826: dup_x1         
        //   827: swap           
        //   828: iconst_0       
        //   829: swap           
        //   830: aastore        
        //   831: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/Object;
        //   834: astore          17
        //   836: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.iRegistryAttributeBaseField:Ljava/lang/reflect/Field;
        //   839: aconst_null    
        //   840: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   843: astore          18
        //   845: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.getiRegistryByMinecraftKeyMethod:Ljava/lang/reflect/Method;
        //   848: aload           18
        //   850: iconst_1       
        //   851: anewarray       Ljava/lang/Object;
        //   854: dup            
        //   855: iconst_0       
        //   856: aload           17
        //   858: aastore        
        //   859: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   862: astore          19
        //   864: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   867: iconst_3       
        //   868: anewarray       Ljava/lang/Object;
        //   871: dup            
        //   872: iconst_0       
        //   873: aload           19
        //   875: aastore        
        //   876: dup            
        //   877: iconst_1       
        //   878: dload_1        
        //   879: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   882: aastore        
        //   883: dup            
        //   884: iconst_2       
        //   885: aload           16
        //   887: aastore        
        //   888: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   891: astore          15
        //   893: goto            898
        //   896: aconst_null    
        //   897: areturn        
        //   898: goto            908
        //   901: astore          17
        //   903: aload           17
        //   905: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   908: new             Lio/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper;
        //   911: dup            
        //   912: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   915: dup            
        //   916: aload           15
        //   918: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   921: invokespecial   io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   924: areturn        
        //    StackMapTable: 00 36 FF 00 93 00 0C 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 00 01 07 00 3F 03 70 07 00 3F 03 43 07 00 3F 03 40 01 02 42 07 00 83 4F 07 00 3F 03 56 07 00 3F 43 07 00 83 FF 00 01 00 0C 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 00 02 07 00 83 07 00 4D 48 07 00 3F 03 63 07 00 3F 43 07 00 83 02 52 07 00 3F 03 5F 07 00 98 06 42 07 00 3F FF 00 25 00 0D 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 07 00 3F 00 01 07 00 3F FF 00 13 00 0E 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 07 00 3F 07 00 3F 00 01 07 00 3F 03 50 07 00 3F 43 07 00 83 02 52 07 00 3F 03 5A 07 00 98 02 42 07 00 3F 06 FF 00 21 00 0F 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 07 00 3F 07 00 3F 07 00 83 00 01 07 00 3F 03 51 07 00 83 FF 00 01 00 0F 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 05 07 00 3F 07 00 3F 07 00 83 00 02 07 00 83 07 00 4D 5A 07 00 C2 F8 00 01 FD 00 18 07 00 C4 07 00 D0 FC 00 2D 07 00 59 56 07 00 3F FA 00 03 1C 23 5A 07 00 24 04 FB 00 4B FF 00 01 00 0E 07 00 69 03 01 07 00 4D 07 00 53 01 01 04 04 04 07 00 4D 07 00 24 07 00 C4 07 00 24 00 00 42 07 00 C2 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  324    340    343    347    Ljava/lang/NoSuchMethodException;
        //  271    314    317    321    Ljava/lang/NoSuchMethodException;
        //  266    274    277    281    Ljava/lang/NoSuchMethodException;
        //  229    259    262    266    Ljava/lang/NoSuchMethodException;
        //  219    232    235    239    Ljava/lang/NoSuchMethodException;
        //  151    208    208    212    Ljava/lang/NoSuchMethodException;
        //  141    197    200    204    Ljava/lang/NoSuchMethodException;
        //  116    144    147    151    Ljava/lang/NoSuchMethodException;
        //  347    386    389    625    Ljava/lang/NoSuchMethodException;
        //  391    424    427    625    Ljava/lang/NoSuchMethodException;
        //  475    491    494    498    Ljava/lang/NoSuchMethodException;
        //  441    465    468    472    Ljava/lang/NoSuchMethodException;
        //  429    444    447    451    Ljava/lang/NoSuchMethodException;
        //  498    528    531    538    Ljava/lang/NoSuchMethodException;
        //  554    569    572    576    Ljava/lang/NoSuchMethodException;
        //  576    620    623    625    Ljava/lang/NoSuchFieldException;
        //  576    620    623    625    Ljava/lang/NoSuchMethodException;
        //  672    711    719    723    Ljava/lang/NoSuchMethodException;
        //  723    897    901    908    Ljava/lang/IllegalAccessException;
        //  723    897    901    908    Ljava/lang/InstantiationException;
        //  723    897    901    908    Ljava/lang/reflect/InvocationTargetException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0151:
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
        //    21: ldc2_w          10565188877555
        //    24: lxor           
        //    25: lstore          6
        //    27: pop2           
        //    28: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeModifierWrapper.Vulcan_g:()Ljava/lang/String;
        //    31: astore          8
        //    33: aload_0        
        //    34: getfield        io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    37: iconst_0       
        //    38: anewarray       Ljava/lang/Object;
        //    41: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //    44: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    47: ldc             Ljava/lang/String;.class
        //    49: iconst_0       
        //    50: lload           4
        //    52: iconst_4       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_3       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x1         
        //    66: swap           
        //    67: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    70: iconst_2       
        //    71: swap           
        //    72: aastore        
        //    73: dup_x1         
        //    74: swap           
        //    75: iconst_1       
        //    76: swap           
        //    77: aastore        
        //    78: dup_x1         
        //    79: swap           
        //    80: iconst_0       
        //    81: swap           
        //    82: aastore        
        //    83: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //    86: ifnull          97
        //    89: iconst_1       
        //    90: goto            98
        //    93: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    96: athrow         
        //    97: iconst_0       
        //    98: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.stringKeyPresent:Z
        //   101: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   104: aload           8
        //   106: ifnull          195
        //   109: ifnonnull       192
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: ldc             "AttributeBase"
        //   121: iconst_1       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x1         
        //   126: swap           
        //   127: iconst_0       
        //   128: swap           
        //   129: aastore        
        //   130: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   133: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   136: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   139: aload           8
        //   141: lload_2        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            197
        //   147: ifnull          195
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   156: athrow         
        //   157: ifnonnull       192
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   166: athrow         
        //   167: ldc_w           "world.entity.ai.attributes.AttributeBase"
        //   170: iconst_1       
        //   171: anewarray       Ljava/lang/Object;
        //   174: dup_x1         
        //   175: swap           
        //   176: iconst_0       
        //   177: swap           
        //   178: aastore        
        //   179: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   182: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   191: athrow         
        //   192: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   195: aload           8
        //   197: lload_2        
        //   198: lconst_0       
        //   199: lcmp           
        //   200: ifle            245
        //   203: ifnull          243
        //   206: ifnonnull       301
        //   209: goto            216
        //   212: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   215: athrow         
        //   216: ldc             "AttributeSnapshot"
        //   218: iconst_1       
        //   219: anewarray       Ljava/lang/Object;
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   230: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   233: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   236: goto            243
        //   239: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   242: athrow         
        //   243: aload           8
        //   245: ifnull          298
        //   248: ifnonnull       301
        //   251: goto            258
        //   254: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   257: athrow         
        //   258: lload           6
        //   260: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES:Ljava/lang/Class;
        //   263: ldc             "AttributeSnapshot"
        //   265: iconst_3       
        //   266: anewarray       Ljava/lang/Object;
        //   269: dup_x1         
        //   270: swap           
        //   271: iconst_2       
        //   272: swap           
        //   273: aastore        
        //   274: dup_x1         
        //   275: swap           
        //   276: iconst_1       
        //   277: swap           
        //   278: aastore        
        //   279: dup_x2         
        //   280: dup_x2         
        //   281: pop            
        //   282: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   285: iconst_0       
        //   286: swap           
        //   287: aastore        
        //   288: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   291: goto            298
        //   294: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   301: lload_2        
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            355
        //   307: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   310: aload           8
        //   312: ifnull          352
        //   315: ifnonnull       360
        //   318: goto            325
        //   321: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   324: athrow         
        //   325: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotClass:Ljava/lang/Class;
        //   328: iconst_3       
        //   329: anewarray       Ljava/lang/Class;
        //   332: dup            
        //   333: iconst_0       
        //   334: getstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeBaseClass:Ljava/lang/Class;
        //   337: aastore        
        //   338: dup            
        //   339: iconst_1       
        //   340: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //   343: aastore        
        //   344: dup            
        //   345: iconst_2       
        //   346: ldc             Ljava/util/Collection;.class
        //   348: aastore        
        //   349: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   352: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.attributeSnapshotConstructor:Ljava/lang/reflect/Constructor;
        //   355: goto            360
        //   358: astore          9
        //   360: ldc             "IRegistry"
        //   362: iconst_1       
        //   363: anewarray       Ljava/lang/Object;
        //   366: dup_x1         
        //   367: swap           
        //   368: iconst_0       
        //   369: swap           
        //   370: aastore        
        //   371: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_o:([Ljava/lang/Object;)Ljava/lang/Class;
        //   374: astore          9
        //   376: aload           9
        //   378: aload           8
        //   380: lload_2        
        //   381: lconst_0       
        //   382: lcmp           
        //   383: iflt            420
        //   386: ifnull          418
        //   389: ifnonnull       416
        //   392: goto            399
        //   395: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   398: athrow         
        //   399: ldc_w           "core.IRegistry"
        //   402: iconst_1       
        //   403: anewarray       Ljava/lang/Object;
        //   406: dup_x1         
        //   407: swap           
        //   408: iconst_0       
        //   409: swap           
        //   410: aastore        
        //   411: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_R:([Ljava/lang/Object;)Ljava/lang/Class;
        //   414: astore          9
        //   416: aload           9
        //   418: aload           8
        //   420: lload_2        
        //   421: lconst_0       
        //   422: lcmp           
        //   423: iflt            459
        //   426: ifnull          457
        //   429: ifnull          488
        //   432: goto            439
        //   435: invokestatic    io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   438: athrow         
        //   439: aload           9
        //   441: ldc             "ATTRIBUTE"
        //   443: dup2           
        //   444: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   447: swap           
        //   448: pop            
        //   449: invokevirtual   java/lang/Class.getField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   452: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.iRegistryAttributeBaseField:Ljava/lang/reflect/Field;
        //   455: aload           9
        //   457: ldc             "get"
        //   459: iconst_1       
        //   460: anewarray       Ljava/lang/Class;
        //   463: dup            
        //   464: iconst_0       
        //   465: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //   468: aastore        
        //   469: swap           
        //   470: dup_x2         
        //   471: pop            
        //   472: dup2_x1        
        //   473: invokestatic    me/frep/vulcan/spigot/Vulcan_u.b:(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
        //   476: swap           
        //   477: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   480: putstatic       io/github/repooper/packetevents/utils/attributesnapshot/AttributeSnapshotWrapper.getiRegistryByMinecraftKeyMethod:Ljava/lang/reflect/Method;
        //   483: goto            488
        //   486: astore          10
        //   488: return         
        //    StackMapTable: 00 28 FF 00 5D 00 06 07 00 02 07 00 69 04 04 04 07 00 4D 00 01 07 00 3F 03 40 01 50 07 00 3F 03 61 07 00 3F 43 07 00 83 45 07 00 3F 03 54 07 00 3F 03 42 07 00 83 FF 00 01 00 06 07 00 02 07 00 69 04 04 04 07 00 4D 00 02 07 00 83 07 00 4D 4E 07 00 3F 03 56 07 00 3F 43 07 00 83 FF 00 01 00 06 07 00 02 07 00 69 04 04 04 07 00 4D 00 02 07 00 83 07 00 4D 48 07 00 3F 03 63 07 00 3F 43 07 00 83 02 53 07 00 3F 03 5A 07 00 98 02 42 07 00 3F 01 FF 00 22 00 07 07 00 02 07 00 69 04 04 04 07 00 4D 07 00 83 00 01 07 00 3F 03 10 41 07 00 83 FF 00 01 00 07 07 00 02 07 00 69 04 04 04 07 00 4D 07 00 83 00 02 07 00 83 07 00 4D 4E 07 00 3F 03 51 07 00 83 FF 00 01 00 07 07 00 02 07 00 69 04 04 04 07 00 4D 07 00 83 00 02 07 00 83 07 00 4D 5A 07 00 C2 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  301    318    321    325    Ljava/lang/NoSuchMethodException;
        //  248    291    294    298    Ljava/lang/NoSuchMethodException;
        //  243    251    254    258    Ljava/lang/NoSuchMethodException;
        //  206    236    239    243    Ljava/lang/NoSuchMethodException;
        //  195    209    212    216    Ljava/lang/NoSuchMethodException;
        //  157    185    188    192    Ljava/lang/NoSuchMethodException;
        //  119    160    163    167    Ljava/lang/NoSuchMethodException;
        //  109    150    153    157    Ljava/lang/NoSuchMethodException;
        //  98     112    115    119    Ljava/lang/NoSuchMethodException;
        //  33     93     93     97     Ljava/lang/NoSuchMethodException;
        //  325    355    358    360    Ljava/lang/NoSuchMethodException;
        //  418    432    435    439    Ljava/lang/NoSuchMethodException;
        //  376    392    395    399    Ljava/lang/NoSuchMethodException;
        //  439    483    486    488    Ljava/lang/NoSuchFieldException;
        //  439    483    486    488    Ljava/lang/NoSuchMethodException;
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
    
    public String Vulcan_A(final Object[] array) {
        final long l = AttributeSnapshotWrapper.b ^ (long)array[0] ^ 0x65485F9562F0L;
        final String vulcan_g = AttributeModifierWrapper.Vulcan_g();
        try {
            if (AttributeSnapshotWrapper.stringKeyPresent) {
                return this.readString(0);
            }
        }
        catch (final IllegalAccessException ex) {
            throw a(ex);
        }
        Object object = null;
        if (AttributeSnapshotWrapper.hasHolder) {
            final Object object2 = this.readObject(0, AttributeSnapshotWrapper.holderClass);
            Label_0141: {
                Label_0085: {
                    Method method;
                    try {
                        final Object o;
                        method = (Method)(o = AttributeSnapshotWrapper.accessHolderValueMethod);
                        if (vulcan_g == null) {
                            break Label_0141;
                        }
                        if (method == null) {
                            break Label_0085;
                        }
                        break Label_0141;
                    }
                    catch (final IllegalAccessException ex2) {
                        throw a(ex2);
                    }
                    try {
                        if (method == null) {
                            AttributeSnapshotWrapper.accessHolderValueMethod = Reflection.Vulcan_k(new Object[] { AttributeSnapshotWrapper.holderClass, 0, l, new Class[0] });
                        }
                    }
                    catch (final IllegalAccessException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final Object o = AttributeSnapshotWrapper.accessHolderValueMethod.invoke(object2, new Object[0]);
                    object = o;
                }
                catch (final IllegalAccessException | InvocationTargetException ex4) {
                    ((Throwable)ex4).printStackTrace();
                }
            }
        }
        else {
            object = this.readObject(0, AttributeSnapshotWrapper.attributeBaseClass);
        }
        return new WrappedPacket(new NMSPacket(object), AttributeSnapshotWrapper.attributeBaseClass).readString(0);
    }
    
    public void Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = AttributeSnapshotWrapper.b ^ longValue;
        final long l = n ^ 0x3BFFEB0F6010L;
        final String vulcan_g = AttributeModifierWrapper.Vulcan_g();
        Object vulcan_B = null;
        Label_0094: {
            Label_0081: {
                Label_0057: {
                    try {
                        if (vulcan_g == null) {
                            break Label_0057;
                        }
                        final boolean b = AttributeSnapshotWrapper.stringKeyPresent;
                        if (b) {
                            break Label_0057;
                        }
                        break Label_0081;
                    }
                    catch (final IllegalAccessException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = AttributeSnapshotWrapper.stringKeyPresent;
                        if (!b) {
                            break Label_0081;
                        }
                        this.writeString(0, s);
                    }
                    catch (final IllegalAccessException ex2) {
                        throw a(ex2);
                    }
                }
                final String s2 = (String)(vulcan_B = vulcan_g);
                if (n <= 0L) {
                    break Label_0094;
                }
                if (s2 != null) {
                    return;
                }
            }
            vulcan_B = NMSUtils.Vulcan_B(new Object[] { s });
        }
        final Object o = vulcan_B;
        Object value = null;
        try {
            value = AttributeSnapshotWrapper.iRegistryAttributeBaseField.get(null);
        }
        catch (final IllegalAccessException ex3) {
            ex3.printStackTrace();
        }
        Object invoke = null;
        try {
            invoke = AttributeSnapshotWrapper.getiRegistryByMinecraftKeyMethod.invoke(value, o);
        }
        catch (final IllegalAccessException | InvocationTargetException ex4) {
            ((Throwable)ex4).printStackTrace();
        }
        this.Vulcan_u(new Object[] { AttributeSnapshotWrapper.attributeBaseClass, l, 0, invoke });
    }
    
    public double Vulcan_F(final Object[] array) {
        return this.readDouble(0);
    }
    
    public void Vulcan_h(final Object[] array) {
        this.writeDouble(0, (double)array[0]);
    }
    
    public Collection Vulcan_N(final Object[] array) {
        final long n = AttributeSnapshotWrapper.b ^ (long)array[0];
        final Collection collection = (Collection)this.readObject(0, Collection.class);
        final String vulcan_g = AttributeModifierWrapper.Vulcan_g();
        final ArrayList list = new ArrayList(collection.size());
        final Iterator iterator = collection.iterator();
        final String s = vulcan_g;
    Label_0060:
        while (true) {
            while (iterator.hasNext()) {
                final Object next = iterator.next();
                ArrayList list2 = null;
                Label_0134: {
                    try {
                        do {
                            list2 = list;
                            if (n <= 0L || s == null) {
                                break Label_0134;
                            }
                            list2.add(new AttributeModifierWrapper(new NMSPacket(next)));
                            if (s == null) {
                                continue;
                            }
                            continue Label_0060;
                        } while (n <= 0L);
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    break;
                    try {
                        if (n > 0L) {
                            if (AbstractCheck.Vulcan_U() == 0) {
                                AttributeModifierWrapper.Vulcan_G("aQD67");
                            }
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                return list2;
            }
            continue;
        }
    }
    
    public void Vulcan_x(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final long n = AttributeSnapshotWrapper.b ^ (long)array[1];
        final String vulcan_g = AttributeModifierWrapper.Vulcan_g();
        final ArrayList list = new ArrayList(collection.size());
        final String s = vulcan_g;
    Label_0056:
        for (final AttributeModifierWrapper attributeModifierWrapper : collection) {
            try {
                list.add(attributeModifierWrapper.Vulcan_J(new Object[0]).Vulcan_y(new Object[0]));
                do {
                    final String s2 = s;
                    if (n >= 0L && s2 == null) {
                        return;
                    }
                    if (s2 == null) {
                        continue;
                    }
                    continue Label_0056;
                } while (n <= 0L);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            break;
        }
        this.writeObject(0, list);
    }
    
    public NMSPacket Vulcan_Z(final Object[] array) {
        return this.packet;
    }
    
    static {
        b = Vulcan_a.a(8450826208151687915L, 1184790762411445288L, MethodHandles.lookup().lookupClass()).a(158063987381306L);
        AttributeSnapshotWrapper.hasHolder = false;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
