// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketTypeClasses$Play$Client
{
    private static String COMMON_PREFIX;
    private static String PREFIX;
    private static String PREFIX_COMMON_STATES;
    public static Class FLYING;
    public static Class POSITION;
    public static Class POSITION_LOOK;
    public static Class LOOK;
    public static Class GROUND;
    public static Class CLIENT_COMMAND;
    public static Class TRANSACTION;
    public static Class BLOCK_DIG;
    public static Class ENTITY_ACTION;
    public static Class USE_ENTITY;
    public static Class WINDOW_CLICK;
    public static Class STEER_VEHICLE;
    public static Class CUSTOM_PAYLOAD;
    public static Class ARM_ANIMATION;
    public static Class BLOCK_PLACE;
    public static Class USE_ITEM;
    public static Class ABILITIES;
    public static Class HELD_ITEM_SLOT;
    public static Class CLOSE_WINDOW;
    public static Class TAB_COMPLETE;
    public static Class CHAT;
    public static Class SET_CREATIVE_SLOT;
    public static Class KEEP_ALIVE;
    public static Class SETTINGS;
    public static Class ENCHANT_ITEM;
    public static Class TELEPORT_ACCEPT;
    public static Class TILE_NBT_QUERY;
    public static Class DIFFICULTY_CHANGE;
    public static Class B_EDIT;
    public static Class ENTITY_NBT_QUERY;
    public static Class JIGSAW_GENERATE;
    public static Class DIFFICULTY_LOCK;
    public static Class VEHICLE_MOVE;
    public static Class BOAT_MOVE;
    public static Class PICK_ITEM;
    public static Class AUTO_RECIPE;
    public static Class RECIPE_DISPLAYED;
    public static Class ITEM_NAME;
    public static Class RESOURCE_PACK_STATUS;
    public static Class ADVANCEMENTS;
    public static Class TR_SEL;
    public static Class BEACON;
    public static Class SET_COMMAND_BLOCK;
    public static Class SET_COMMAND_MINECART;
    public static Class SET_JIGSAW;
    public static Class STRUCT;
    public static Class UPDATE_SIGN;
    public static Class SPECTATE;
    public static Class PONG;
    private static final long a;
    
    public static void Vulcan_p(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          81676337048563
        //    23: lxor           
        //    24: lstore_3       
        //    25: dup2           
        //    26: ldc2_w          125803455120588
        //    29: lxor           
        //    30: lstore          5
        //    32: pop2           
        //    33: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses.Vulcan_p:()Z
        //    36: istore          7
        //    38: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    41: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Object;
        //    48: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    51: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    54: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    57: iload           7
        //    59: ifne            115
        //    62: ifeq            147
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //    71: athrow         
        //    72: ldc             "net.minecraft.network.protocol.game."
        //    74: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX:Ljava/lang/String;
        //    77: iload           7
        //    79: ifne            310
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //    88: athrow         
        //    89: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    92: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //    95: iconst_0       
        //    96: anewarray       Ljava/lang/Object;
        //    99: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   102: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_20_2:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   105: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   108: goto            115
        //   111: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   114: athrow         
        //   115: lload_1        
        //   116: lconst_0       
        //   117: lcmp           
        //   118: ifle            137
        //   121: ifeq            160
        //   124: ldc             "net.minecraft.network.protocol.common."
        //   126: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX_COMMON_STATES:Ljava/lang/String;
        //   129: lload_1        
        //   130: lconst_0       
        //   131: lcmp           
        //   132: iflt            310
        //   135: iload           7
        //   137: ifeq            160
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   146: athrow         
        //   147: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_p:()Ljava/lang/String;
        //   150: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX:Ljava/lang/String;
        //   153: goto            160
        //   156: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   159: athrow         
        //   160: new             Ljava/lang/StringBuilder;
        //   163: dup            
        //   164: invokespecial   java/lang/StringBuilder.<init>:()V
        //   167: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX:Ljava/lang/String;
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: ldc             "PacketPlayIn"
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   181: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   184: new             Ljava/lang/StringBuilder;
        //   187: dup            
        //   188: invokespecial   java/lang/StringBuilder.<init>:()V
        //   191: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   194: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   197: ldc             "Flying"
        //   199: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   202: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   205: iconst_1       
        //   206: anewarray       Ljava/lang/Object;
        //   209: dup_x1         
        //   210: swap           
        //   211: iconst_0       
        //   212: swap           
        //   213: aastore        
        //   214: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   217: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   220: new             Ljava/lang/StringBuilder;
        //   223: dup            
        //   224: invokespecial   java/lang/StringBuilder.<init>:()V
        //   227: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   230: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   233: ldc             "Position"
        //   235: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   238: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //   244: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   247: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION:Ljava/lang/Class;
        //   250: new             Ljava/lang/StringBuilder;
        //   253: dup            
        //   254: invokespecial   java/lang/StringBuilder.<init>:()V
        //   257: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: ldc             "PositionLook"
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   271: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //   274: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   277: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION_LOOK:Ljava/lang/Class;
        //   280: new             Ljava/lang/StringBuilder;
        //   283: dup            
        //   284: invokespecial   java/lang/StringBuilder.<init>:()V
        //   287: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   290: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   293: ldc             "Look"
        //   295: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   298: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   301: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //   304: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   307: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.LOOK:Ljava/lang/Class;
        //   310: goto            423
        //   313: astore          8
        //   315: lload           5
        //   317: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   320: ldc             "PacketPlayInPosition"
        //   322: iconst_3       
        //   323: anewarray       Ljava/lang/Object;
        //   326: dup_x1         
        //   327: swap           
        //   328: iconst_2       
        //   329: swap           
        //   330: aastore        
        //   331: dup_x1         
        //   332: swap           
        //   333: iconst_1       
        //   334: swap           
        //   335: aastore        
        //   336: dup_x2         
        //   337: dup_x2         
        //   338: pop            
        //   339: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   342: iconst_0       
        //   343: swap           
        //   344: aastore        
        //   345: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   348: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION:Ljava/lang/Class;
        //   351: lload           5
        //   353: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   356: ldc             "PacketPlayInPositionLook"
        //   358: iconst_3       
        //   359: anewarray       Ljava/lang/Object;
        //   362: dup_x1         
        //   363: swap           
        //   364: iconst_2       
        //   365: swap           
        //   366: aastore        
        //   367: dup_x1         
        //   368: swap           
        //   369: iconst_1       
        //   370: swap           
        //   371: aastore        
        //   372: dup_x2         
        //   373: dup_x2         
        //   374: pop            
        //   375: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   378: iconst_0       
        //   379: swap           
        //   380: aastore        
        //   381: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   384: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION_LOOK:Ljava/lang/Class;
        //   387: lload           5
        //   389: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   392: ldc             "PacketPlayInLook"
        //   394: iconst_3       
        //   395: anewarray       Ljava/lang/Object;
        //   398: dup_x1         
        //   399: swap           
        //   400: iconst_2       
        //   401: swap           
        //   402: aastore        
        //   403: dup_x1         
        //   404: swap           
        //   405: iconst_1       
        //   406: swap           
        //   407: aastore        
        //   408: dup_x2         
        //   409: dup_x2         
        //   410: pop            
        //   411: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   414: iconst_0       
        //   415: swap           
        //   416: aastore        
        //   417: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   420: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.LOOK:Ljava/lang/Class;
        //   423: lload_1        
        //   424: lconst_0       
        //   425: lcmp           
        //   426: iflt            783
        //   429: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   432: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   435: iconst_0       
        //   436: anewarray       Ljava/lang/Object;
        //   439: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   442: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   445: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   448: ifeq            777
        //   451: lload           5
        //   453: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   456: ldc             "d"
        //   458: iconst_3       
        //   459: anewarray       Ljava/lang/Object;
        //   462: dup_x1         
        //   463: swap           
        //   464: iconst_2       
        //   465: swap           
        //   466: aastore        
        //   467: dup_x1         
        //   468: swap           
        //   469: iconst_1       
        //   470: swap           
        //   471: aastore        
        //   472: dup_x2         
        //   473: dup_x2         
        //   474: pop            
        //   475: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   478: iconst_0       
        //   479: swap           
        //   480: aastore        
        //   481: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //   484: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.GROUND:Ljava/lang/Class;
        //   487: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.GROUND:Ljava/lang/Class;
        //   490: iload           7
        //   492: lload_1        
        //   493: lconst_0       
        //   494: lcmp           
        //   495: iflt            567
        //   498: ifne            565
        //   501: goto            508
        //   504: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   507: athrow         
        //   508: ifnonnull       562
        //   511: goto            518
        //   514: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   517: athrow         
        //   518: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   521: iconst_0       
        //   522: lload_3        
        //   523: iconst_3       
        //   524: anewarray       Ljava/lang/Object;
        //   527: dup_x2         
        //   528: dup_x2         
        //   529: pop            
        //   530: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   533: iconst_2       
        //   534: swap           
        //   535: aastore        
        //   536: dup_x1         
        //   537: swap           
        //   538: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   541: iconst_1       
        //   542: swap           
        //   543: aastore        
        //   544: dup_x1         
        //   545: swap           
        //   546: iconst_0       
        //   547: swap           
        //   548: aastore        
        //   549: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   552: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.GROUND:Ljava/lang/Class;
        //   555: goto            562
        //   558: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   561: athrow         
        //   562: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION:Ljava/lang/Class;
        //   565: iload           7
        //   567: lload_1        
        //   568: lconst_0       
        //   569: lcmp           
        //   570: ifle            635
        //   573: ifne            633
        //   576: ifnonnull       630
        //   579: goto            586
        //   582: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   585: athrow         
        //   586: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   589: iconst_2       
        //   590: lload_3        
        //   591: iconst_3       
        //   592: anewarray       Ljava/lang/Object;
        //   595: dup_x2         
        //   596: dup_x2         
        //   597: pop            
        //   598: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   601: iconst_2       
        //   602: swap           
        //   603: aastore        
        //   604: dup_x1         
        //   605: swap           
        //   606: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   609: iconst_1       
        //   610: swap           
        //   611: aastore        
        //   612: dup_x1         
        //   613: swap           
        //   614: iconst_0       
        //   615: swap           
        //   616: aastore        
        //   617: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   620: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION:Ljava/lang/Class;
        //   623: goto            630
        //   626: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   629: athrow         
        //   630: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION_LOOK:Ljava/lang/Class;
        //   633: iload           7
        //   635: lload_1        
        //   636: lconst_0       
        //   637: lcmp           
        //   638: iflt            703
        //   641: ifne            701
        //   644: ifnonnull       698
        //   647: goto            654
        //   650: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   653: athrow         
        //   654: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   657: iconst_3       
        //   658: lload_3        
        //   659: iconst_3       
        //   660: anewarray       Ljava/lang/Object;
        //   663: dup_x2         
        //   664: dup_x2         
        //   665: pop            
        //   666: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   669: iconst_2       
        //   670: swap           
        //   671: aastore        
        //   672: dup_x1         
        //   673: swap           
        //   674: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   677: iconst_1       
        //   678: swap           
        //   679: aastore        
        //   680: dup_x1         
        //   681: swap           
        //   682: iconst_0       
        //   683: swap           
        //   684: aastore        
        //   685: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   688: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.POSITION_LOOK:Ljava/lang/Class;
        //   691: goto            698
        //   694: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   697: athrow         
        //   698: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.LOOK:Ljava/lang/Class;
        //   701: iload           7
        //   703: lload_1        
        //   704: lconst_0       
        //   705: lcmp           
        //   706: ifle            867
        //   709: ifne            865
        //   712: ifnonnull       790
        //   715: goto            722
        //   718: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   721: athrow         
        //   722: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   725: iconst_1       
        //   726: lload_3        
        //   727: iconst_3       
        //   728: anewarray       Ljava/lang/Object;
        //   731: dup_x2         
        //   732: dup_x2         
        //   733: pop            
        //   734: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   737: iconst_2       
        //   738: swap           
        //   739: aastore        
        //   740: dup_x1         
        //   741: swap           
        //   742: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   745: iconst_1       
        //   746: swap           
        //   747: aastore        
        //   748: dup_x1         
        //   749: swap           
        //   750: iconst_0       
        //   751: swap           
        //   752: aastore        
        //   753: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   756: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.LOOK:Ljava/lang/Class;
        //   759: lload_1        
        //   760: lconst_0       
        //   761: lcmp           
        //   762: ifle            862
        //   765: iload           7
        //   767: ifeq            790
        //   770: goto            777
        //   773: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   776: athrow         
        //   777: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.FLYING:Ljava/lang/Class;
        //   780: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.GROUND:Ljava/lang/Class;
        //   783: goto            790
        //   786: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   789: athrow         
        //   790: new             Ljava/lang/StringBuilder;
        //   793: dup            
        //   794: invokespecial   java/lang/StringBuilder.<init>:()V
        //   797: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   800: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   803: ldc             "Transaction"
        //   805: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   808: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   811: iconst_1       
        //   812: anewarray       Ljava/lang/Object;
        //   815: dup_x1         
        //   816: swap           
        //   817: iconst_0       
        //   818: swap           
        //   819: aastore        
        //   820: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   823: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.TRANSACTION:Ljava/lang/Class;
        //   826: new             Ljava/lang/StringBuilder;
        //   829: dup            
        //   830: invokespecial   java/lang/StringBuilder.<init>:()V
        //   833: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX:Ljava/lang/String;
        //   836: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   839: ldc             "ServerboundPongPacket"
        //   841: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   844: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   847: iconst_1       
        //   848: anewarray       Ljava/lang/Object;
        //   851: dup_x1         
        //   852: swap           
        //   853: iconst_0       
        //   854: swap           
        //   855: aastore        
        //   856: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   859: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PONG:Ljava/lang/Class;
        //   862: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PONG:Ljava/lang/Class;
        //   865: iload           7
        //   867: lload_1        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: iflt            970
        //   873: ifne            968
        //   876: ifnonnull       929
        //   879: goto            886
        //   882: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   885: athrow         
        //   886: new             Ljava/lang/StringBuilder;
        //   889: dup            
        //   890: invokespecial   java/lang/StringBuilder.<init>:()V
        //   893: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX_COMMON_STATES:Ljava/lang/String;
        //   896: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   899: ldc             "ServerboundPongPacket"
        //   901: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   904: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   907: iconst_1       
        //   908: anewarray       Ljava/lang/Object;
        //   911: dup_x1         
        //   912: swap           
        //   913: iconst_0       
        //   914: swap           
        //   915: aastore        
        //   916: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   919: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PONG:Ljava/lang/Class;
        //   922: goto            929
        //   925: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   928: athrow         
        //   929: new             Ljava/lang/StringBuilder;
        //   932: dup            
        //   933: invokespecial   java/lang/StringBuilder.<init>:()V
        //   936: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //   939: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   942: ldc             "Settings"
        //   944: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   947: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   950: iconst_1       
        //   951: anewarray       Ljava/lang/Object;
        //   954: dup_x1         
        //   955: swap           
        //   956: iconst_0       
        //   957: swap           
        //   958: aastore        
        //   959: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   962: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SETTINGS:Ljava/lang/Class;
        //   965: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SETTINGS:Ljava/lang/Class;
        //   968: iload           7
        //   970: lload_1        
        //   971: lconst_0       
        //   972: lcmp           
        //   973: ifle            1283
        //   976: ifne            1281
        //   979: ifnonnull       1032
        //   982: goto            989
        //   985: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //   988: athrow         
        //   989: new             Ljava/lang/StringBuilder;
        //   992: dup            
        //   993: invokespecial   java/lang/StringBuilder.<init>:()V
        //   996: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX_COMMON_STATES:Ljava/lang/String;
        //   999: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1002: ldc             "ServerboundClientInformationPacket"
        //  1004: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1007: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1010: iconst_1       
        //  1011: anewarray       Ljava/lang/Object;
        //  1014: dup_x1         
        //  1015: swap           
        //  1016: iconst_0       
        //  1017: swap           
        //  1018: aastore        
        //  1019: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1022: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SETTINGS:Ljava/lang/Class;
        //  1025: goto            1032
        //  1028: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //  1031: athrow         
        //  1032: new             Ljava/lang/StringBuilder;
        //  1035: dup            
        //  1036: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1039: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1042: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1045: ldc             "EnchantItem"
        //  1047: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1050: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1053: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1056: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1059: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ENCHANT_ITEM:Ljava/lang/Class;
        //  1062: new             Ljava/lang/StringBuilder;
        //  1065: dup            
        //  1066: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1069: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1072: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1075: ldc             "ClientCommand"
        //  1077: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1080: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1083: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1086: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1089: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CLIENT_COMMAND:Ljava/lang/Class;
        //  1092: new             Ljava/lang/StringBuilder;
        //  1095: dup            
        //  1096: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1099: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1102: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1105: ldc             "BlockDig"
        //  1107: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1110: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1113: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1116: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1119: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.BLOCK_DIG:Ljava/lang/Class;
        //  1122: new             Ljava/lang/StringBuilder;
        //  1125: dup            
        //  1126: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1129: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1135: ldc             "EntityAction"
        //  1137: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1140: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1143: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1146: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1149: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ENTITY_ACTION:Ljava/lang/Class;
        //  1152: new             Ljava/lang/StringBuilder;
        //  1155: dup            
        //  1156: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1159: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1165: ldc             "UseEntity"
        //  1167: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1170: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1173: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1176: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1179: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ENTITY:Ljava/lang/Class;
        //  1182: new             Ljava/lang/StringBuilder;
        //  1185: dup            
        //  1186: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1189: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1192: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1195: ldc             "WindowClick"
        //  1197: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1200: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1203: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1206: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1209: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.WINDOW_CLICK:Ljava/lang/Class;
        //  1212: new             Ljava/lang/StringBuilder;
        //  1215: dup            
        //  1216: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1219: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1222: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1225: ldc             "SteerVehicle"
        //  1227: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1230: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1233: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1236: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1239: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.STEER_VEHICLE:Ljava/lang/Class;
        //  1242: new             Ljava/lang/StringBuilder;
        //  1245: dup            
        //  1246: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1249: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1252: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1255: ldc             "CustomPayload"
        //  1257: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1260: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1263: iconst_1       
        //  1264: anewarray       Ljava/lang/Object;
        //  1267: dup_x1         
        //  1268: swap           
        //  1269: iconst_0       
        //  1270: swap           
        //  1271: aastore        
        //  1272: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1275: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1278: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1281: iload           7
        //  1283: lload_1        
        //  1284: lconst_0       
        //  1285: lcmp           
        //  1286: iflt            1604
        //  1289: ifne            1602
        //  1292: ifnonnull       1345
        //  1295: goto            1302
        //  1298: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //  1301: athrow         
        //  1302: new             Ljava/lang/StringBuilder;
        //  1305: dup            
        //  1306: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1309: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  1312: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1315: ldc             "ServerboundCustomPayloadPacket"
        //  1317: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1320: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1323: iconst_1       
        //  1324: anewarray       Ljava/lang/Object;
        //  1327: dup_x1         
        //  1328: swap           
        //  1329: iconst_0       
        //  1330: swap           
        //  1331: aastore        
        //  1332: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1335: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1338: goto            1345
        //  1341: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //  1344: athrow         
        //  1345: new             Ljava/lang/StringBuilder;
        //  1348: dup            
        //  1349: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1352: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1355: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1358: ldc_w           "ArmAnimation"
        //  1361: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1364: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1367: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1370: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1373: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ARM_ANIMATION:Ljava/lang/Class;
        //  1376: new             Ljava/lang/StringBuilder;
        //  1379: dup            
        //  1380: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1383: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1386: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1389: ldc_w           "Abilities"
        //  1392: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1395: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1398: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1401: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1404: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ABILITIES:Ljava/lang/Class;
        //  1407: new             Ljava/lang/StringBuilder;
        //  1410: dup            
        //  1411: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1414: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1417: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1420: ldc_w           "HeldItemSlot"
        //  1423: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1426: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1429: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1432: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1435: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.HELD_ITEM_SLOT:Ljava/lang/Class;
        //  1438: new             Ljava/lang/StringBuilder;
        //  1441: dup            
        //  1442: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1445: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1448: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1451: ldc_w           "CloseWindow"
        //  1454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1457: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1460: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1463: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1466: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CLOSE_WINDOW:Ljava/lang/Class;
        //  1469: new             Ljava/lang/StringBuilder;
        //  1472: dup            
        //  1473: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1476: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1479: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1482: ldc_w           "TabComplete"
        //  1485: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1488: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1491: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1494: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1497: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.TAB_COMPLETE:Ljava/lang/Class;
        //  1500: new             Ljava/lang/StringBuilder;
        //  1503: dup            
        //  1504: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1507: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1510: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1513: ldc_w           "Chat"
        //  1516: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1519: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1522: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1525: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1528: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.CHAT:Ljava/lang/Class;
        //  1531: new             Ljava/lang/StringBuilder;
        //  1534: dup            
        //  1535: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1538: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1541: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1544: ldc_w           "SetCreativeSlot"
        //  1547: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1550: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1553: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1556: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  1559: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SET_CREATIVE_SLOT:Ljava/lang/Class;
        //  1562: new             Ljava/lang/StringBuilder;
        //  1565: dup            
        //  1566: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1569: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1572: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1575: ldc_w           "KeepAlive"
        //  1578: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1581: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1584: iconst_1       
        //  1585: anewarray       Ljava/lang/Object;
        //  1588: dup_x1         
        //  1589: swap           
        //  1590: iconst_0       
        //  1591: swap           
        //  1592: aastore        
        //  1593: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1596: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.KEEP_ALIVE:Ljava/lang/Class;
        //  1599: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.KEEP_ALIVE:Ljava/lang/Class;
        //  1602: iload           7
        //  1604: ifne            2509
        //  1607: ifnonnull       1661
        //  1610: goto            1617
        //  1613: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //  1616: athrow         
        //  1617: new             Ljava/lang/StringBuilder;
        //  1620: dup            
        //  1621: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1624: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  1627: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1630: ldc_w           "ServerboundKeepAlivePacket"
        //  1633: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1636: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1639: iconst_1       
        //  1640: anewarray       Ljava/lang/Object;
        //  1643: dup_x1         
        //  1644: swap           
        //  1645: iconst_0       
        //  1646: swap           
        //  1647: aastore        
        //  1648: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1651: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.KEEP_ALIVE:Ljava/lang/Class;
        //  1654: goto            1661
        //  1657: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.a:(Ljava/lang/ClassNotFoundException;)Ljava/lang/ClassNotFoundException;
        //  1660: athrow         
        //  1661: new             Ljava/lang/StringBuilder;
        //  1664: dup            
        //  1665: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1668: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1671: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1674: ldc_w           "UpdateSign"
        //  1677: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1680: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1683: iconst_1       
        //  1684: anewarray       Ljava/lang/Object;
        //  1687: dup_x1         
        //  1688: swap           
        //  1689: iconst_0       
        //  1690: swap           
        //  1691: aastore        
        //  1692: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1695: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.UPDATE_SIGN:Ljava/lang/Class;
        //  1698: new             Ljava/lang/StringBuilder;
        //  1701: dup            
        //  1702: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1705: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1708: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1711: ldc_w           "TeleportAccept"
        //  1714: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1717: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1720: iconst_1       
        //  1721: anewarray       Ljava/lang/Object;
        //  1724: dup_x1         
        //  1725: swap           
        //  1726: iconst_0       
        //  1727: swap           
        //  1728: aastore        
        //  1729: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1732: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.TELEPORT_ACCEPT:Ljava/lang/Class;
        //  1735: new             Ljava/lang/StringBuilder;
        //  1738: dup            
        //  1739: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1742: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1745: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1748: ldc_w           "TileNBTQuery"
        //  1751: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1754: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1757: iconst_1       
        //  1758: anewarray       Ljava/lang/Object;
        //  1761: dup_x1         
        //  1762: swap           
        //  1763: iconst_0       
        //  1764: swap           
        //  1765: aastore        
        //  1766: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1769: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.TILE_NBT_QUERY:Ljava/lang/Class;
        //  1772: new             Ljava/lang/StringBuilder;
        //  1775: dup            
        //  1776: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1779: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1782: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1785: ldc_w           "DifficultyChange"
        //  1788: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1791: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1794: iconst_1       
        //  1795: anewarray       Ljava/lang/Object;
        //  1798: dup_x1         
        //  1799: swap           
        //  1800: iconst_0       
        //  1801: swap           
        //  1802: aastore        
        //  1803: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1806: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.DIFFICULTY_CHANGE:Ljava/lang/Class;
        //  1809: new             Ljava/lang/StringBuilder;
        //  1812: dup            
        //  1813: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1816: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1819: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1822: ldc_w           "BEdit"
        //  1825: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1828: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1831: iconst_1       
        //  1832: anewarray       Ljava/lang/Object;
        //  1835: dup_x1         
        //  1836: swap           
        //  1837: iconst_0       
        //  1838: swap           
        //  1839: aastore        
        //  1840: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1843: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.B_EDIT:Ljava/lang/Class;
        //  1846: new             Ljava/lang/StringBuilder;
        //  1849: dup            
        //  1850: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1853: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1856: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1859: ldc_w           "EntityNBTQuery"
        //  1862: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1865: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1868: iconst_1       
        //  1869: anewarray       Ljava/lang/Object;
        //  1872: dup_x1         
        //  1873: swap           
        //  1874: iconst_0       
        //  1875: swap           
        //  1876: aastore        
        //  1877: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1880: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ENTITY_NBT_QUERY:Ljava/lang/Class;
        //  1883: new             Ljava/lang/StringBuilder;
        //  1886: dup            
        //  1887: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1890: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1893: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1896: ldc_w           "JigsawGenerate"
        //  1899: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1902: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1905: iconst_1       
        //  1906: anewarray       Ljava/lang/Object;
        //  1909: dup_x1         
        //  1910: swap           
        //  1911: iconst_0       
        //  1912: swap           
        //  1913: aastore        
        //  1914: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1917: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.JIGSAW_GENERATE:Ljava/lang/Class;
        //  1920: new             Ljava/lang/StringBuilder;
        //  1923: dup            
        //  1924: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1927: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1930: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1933: ldc_w           "DifficultyLock"
        //  1936: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1939: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1942: iconst_1       
        //  1943: anewarray       Ljava/lang/Object;
        //  1946: dup_x1         
        //  1947: swap           
        //  1948: iconst_0       
        //  1949: swap           
        //  1950: aastore        
        //  1951: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1954: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.DIFFICULTY_LOCK:Ljava/lang/Class;
        //  1957: new             Ljava/lang/StringBuilder;
        //  1960: dup            
        //  1961: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1964: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  1967: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1970: ldc_w           "VehicleMove"
        //  1973: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1976: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1979: iconst_1       
        //  1980: anewarray       Ljava/lang/Object;
        //  1983: dup_x1         
        //  1984: swap           
        //  1985: iconst_0       
        //  1986: swap           
        //  1987: aastore        
        //  1988: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1991: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.VEHICLE_MOVE:Ljava/lang/Class;
        //  1994: new             Ljava/lang/StringBuilder;
        //  1997: dup            
        //  1998: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2001: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2004: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2007: ldc_w           "BoatMove"
        //  2010: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2013: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2016: iconst_1       
        //  2017: anewarray       Ljava/lang/Object;
        //  2020: dup_x1         
        //  2021: swap           
        //  2022: iconst_0       
        //  2023: swap           
        //  2024: aastore        
        //  2025: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2028: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.BOAT_MOVE:Ljava/lang/Class;
        //  2031: new             Ljava/lang/StringBuilder;
        //  2034: dup            
        //  2035: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2038: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2041: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2044: ldc_w           "PickItem"
        //  2047: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2050: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2053: iconst_1       
        //  2054: anewarray       Ljava/lang/Object;
        //  2057: dup_x1         
        //  2058: swap           
        //  2059: iconst_0       
        //  2060: swap           
        //  2061: aastore        
        //  2062: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2065: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.PICK_ITEM:Ljava/lang/Class;
        //  2068: new             Ljava/lang/StringBuilder;
        //  2071: dup            
        //  2072: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2075: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2078: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2081: ldc_w           "AutoRecipe"
        //  2084: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2087: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2090: iconst_1       
        //  2091: anewarray       Ljava/lang/Object;
        //  2094: dup_x1         
        //  2095: swap           
        //  2096: iconst_0       
        //  2097: swap           
        //  2098: aastore        
        //  2099: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2102: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.AUTO_RECIPE:Ljava/lang/Class;
        //  2105: new             Ljava/lang/StringBuilder;
        //  2108: dup            
        //  2109: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2112: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2115: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2118: ldc_w           "RecipeDisplayed"
        //  2121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2124: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2127: iconst_1       
        //  2128: anewarray       Ljava/lang/Object;
        //  2131: dup_x1         
        //  2132: swap           
        //  2133: iconst_0       
        //  2134: swap           
        //  2135: aastore        
        //  2136: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2139: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.RECIPE_DISPLAYED:Ljava/lang/Class;
        //  2142: new             Ljava/lang/StringBuilder;
        //  2145: dup            
        //  2146: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2149: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2155: ldc_w           "ItemName"
        //  2158: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2161: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2164: iconst_1       
        //  2165: anewarray       Ljava/lang/Object;
        //  2168: dup_x1         
        //  2169: swap           
        //  2170: iconst_0       
        //  2171: swap           
        //  2172: aastore        
        //  2173: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2176: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ITEM_NAME:Ljava/lang/Class;
        //  2179: new             Ljava/lang/StringBuilder;
        //  2182: dup            
        //  2183: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2186: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2189: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2192: ldc_w           "ResourcePackStatus"
        //  2195: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2198: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2201: iconst_1       
        //  2202: anewarray       Ljava/lang/Object;
        //  2205: dup_x1         
        //  2206: swap           
        //  2207: iconst_0       
        //  2208: swap           
        //  2209: aastore        
        //  2210: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2213: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.RESOURCE_PACK_STATUS:Ljava/lang/Class;
        //  2216: new             Ljava/lang/StringBuilder;
        //  2219: dup            
        //  2220: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2223: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2226: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2229: ldc_w           "Advancements"
        //  2232: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2235: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2238: iconst_1       
        //  2239: anewarray       Ljava/lang/Object;
        //  2242: dup_x1         
        //  2243: swap           
        //  2244: iconst_0       
        //  2245: swap           
        //  2246: aastore        
        //  2247: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2250: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.ADVANCEMENTS:Ljava/lang/Class;
        //  2253: new             Ljava/lang/StringBuilder;
        //  2256: dup            
        //  2257: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2260: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2266: ldc_w           "TrSel"
        //  2269: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2272: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2275: iconst_1       
        //  2276: anewarray       Ljava/lang/Object;
        //  2279: dup_x1         
        //  2280: swap           
        //  2281: iconst_0       
        //  2282: swap           
        //  2283: aastore        
        //  2284: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2287: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.TR_SEL:Ljava/lang/Class;
        //  2290: new             Ljava/lang/StringBuilder;
        //  2293: dup            
        //  2294: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2297: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2300: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2303: ldc_w           "Beacon"
        //  2306: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2309: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2312: iconst_1       
        //  2313: anewarray       Ljava/lang/Object;
        //  2316: dup_x1         
        //  2317: swap           
        //  2318: iconst_0       
        //  2319: swap           
        //  2320: aastore        
        //  2321: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2324: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.BEACON:Ljava/lang/Class;
        //  2327: new             Ljava/lang/StringBuilder;
        //  2330: dup            
        //  2331: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2334: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2337: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2340: ldc_w           "SetCommandBlock"
        //  2343: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2346: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2349: iconst_1       
        //  2350: anewarray       Ljava/lang/Object;
        //  2353: dup_x1         
        //  2354: swap           
        //  2355: iconst_0       
        //  2356: swap           
        //  2357: aastore        
        //  2358: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2361: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SET_COMMAND_BLOCK:Ljava/lang/Class;
        //  2364: new             Ljava/lang/StringBuilder;
        //  2367: dup            
        //  2368: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2371: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2374: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2377: ldc_w           "SetCommandMinecart"
        //  2380: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2383: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2386: iconst_1       
        //  2387: anewarray       Ljava/lang/Object;
        //  2390: dup_x1         
        //  2391: swap           
        //  2392: iconst_0       
        //  2393: swap           
        //  2394: aastore        
        //  2395: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2398: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SET_COMMAND_MINECART:Ljava/lang/Class;
        //  2401: new             Ljava/lang/StringBuilder;
        //  2404: dup            
        //  2405: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2408: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2411: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2414: ldc_w           "SetJigsaw"
        //  2417: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2420: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2423: iconst_1       
        //  2424: anewarray       Ljava/lang/Object;
        //  2427: dup_x1         
        //  2428: swap           
        //  2429: iconst_0       
        //  2430: swap           
        //  2431: aastore        
        //  2432: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2435: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SET_JIGSAW:Ljava/lang/Class;
        //  2438: new             Ljava/lang/StringBuilder;
        //  2441: dup            
        //  2442: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2445: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2448: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2451: ldc_w           "Struct"
        //  2454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2457: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2460: iconst_1       
        //  2461: anewarray       Ljava/lang/Object;
        //  2464: dup_x1         
        //  2465: swap           
        //  2466: iconst_0       
        //  2467: swap           
        //  2468: aastore        
        //  2469: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2472: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.STRUCT:Ljava/lang/Class;
        //  2475: new             Ljava/lang/StringBuilder;
        //  2478: dup            
        //  2479: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2482: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2485: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2488: ldc_w           "Spectate"
        //  2491: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2494: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2497: iconst_1       
        //  2498: anewarray       Ljava/lang/Object;
        //  2501: dup_x1         
        //  2502: swap           
        //  2503: iconst_0       
        //  2504: swap           
        //  2505: aastore        
        //  2506: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2509: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.SPECTATE:Ljava/lang/Class;
        //  2512: goto            2522
        //  2515: astore          8
        //  2517: aload           8
        //  2519: invokevirtual   java/lang/Exception.printStackTrace:()V
        //  2522: new             Ljava/lang/StringBuilder;
        //  2525: dup            
        //  2526: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2529: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2532: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2535: ldc_w           "BlockPlace"
        //  2538: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2541: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2544: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  2547: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  2550: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.BLOCK_PLACE:Ljava/lang/Class;
        //  2553: new             Ljava/lang/StringBuilder;
        //  2556: dup            
        //  2557: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2560: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.COMMON_PREFIX:Ljava/lang/String;
        //  2563: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2566: ldc_w           "UseItem"
        //  2569: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2572: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2575: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //  2578: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //  2581: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Client.USE_ITEM:Ljava/lang/Class;
        //  2584: goto            2589
        //  2587: astore          8
        //  2589: return         
        //    StackMapTable: 00 47 FF 00 44 00 05 07 00 74 04 04 04 01 00 01 07 00 45 03 4C 07 00 45 03 55 07 00 45 43 01 55 01 45 07 00 45 03 48 07 00 45 03 FB 00 95 42 07 00 45 FB 00 6D F7 00 50 07 00 45 43 07 00 A6 45 07 00 45 03 67 07 00 45 03 42 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 67 07 00 45 03 42 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 67 07 00 45 03 42 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 72 07 00 45 03 05 42 07 00 45 03 FB 00 47 42 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 66 07 00 45 03 66 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 66 07 00 45 03 F7 00 F8 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 4E 07 00 45 03 66 07 00 45 03 F7 01 00 07 00 A6 FF 00 01 00 05 07 00 74 04 04 04 01 00 02 07 00 A6 01 48 07 00 45 03 67 07 00 45 03 F7 03 4F 07 00 A6 45 07 00 47 06 F7 00 40 07 00 47 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  124    153    156    160    Ljava/lang/ClassNotFoundException;
        //  115    140    143    147    Ljava/lang/ClassNotFoundException;
        //  72     108    111    115    Ljava/lang/ClassNotFoundException;
        //  62     82     85     89     Ljava/lang/ClassNotFoundException;
        //  38     65     68     72     Ljava/lang/ClassNotFoundException;
        //  220    310    313    423    Ljava/lang/ClassNotFoundException;
        //  1607   1654   1657   1661   Ljava/lang/ClassNotFoundException;
        //  1602   1610   1613   1617   Ljava/lang/ClassNotFoundException;
        //  1292   1338   1341   1345   Ljava/lang/ClassNotFoundException;
        //  1281   1295   1298   1302   Ljava/lang/ClassNotFoundException;
        //  979    1025   1028   1032   Ljava/lang/ClassNotFoundException;
        //  968    982    985    989    Ljava/lang/ClassNotFoundException;
        //  876    922    925    929    Ljava/lang/ClassNotFoundException;
        //  865    879    882    886    Ljava/lang/ClassNotFoundException;
        //  722    783    786    790    Ljava/lang/ClassNotFoundException;
        //  712    770    773    777    Ljava/lang/ClassNotFoundException;
        //  701    715    718    722    Ljava/lang/ClassNotFoundException;
        //  644    691    694    698    Ljava/lang/ClassNotFoundException;
        //  633    647    650    654    Ljava/lang/ClassNotFoundException;
        //  576    623    626    630    Ljava/lang/ClassNotFoundException;
        //  565    579    582    586    Ljava/lang/ClassNotFoundException;
        //  508    555    558    562    Ljava/lang/ClassNotFoundException;
        //  451    511    514    518    Ljava/lang/ClassNotFoundException;
        //  423    501    504    508    Ljava/lang/ClassNotFoundException;
        //  1032   2512   2515   2522   Ljava/lang/Exception;
        //  2522   2584   2587   2589   Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0072:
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
        a = Vulcan_a.a(657941278133684526L, -542165028752730640L, MethodHandles.lookup().lookupClass()).a(272683517406598L);
    }
    
    private static ClassNotFoundException a(final ClassNotFoundException ex) {
        return ex;
    }
}
