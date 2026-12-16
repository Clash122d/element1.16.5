// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketTypeClasses$Play$Server
{
    private static String COMMON_PREFIX;
    private static String PREFIX;
    private static String PREFIX_COMMON_STATES;
    public static Class SPAWN_ENTITY;
    public static Class SPAWN_ENTITY_EXPERIENCE_ORB;
    public static Class SPAWN_ENTITY_WEATHER;
    public static Class SPAWN_ENTITY_LIVING;
    public static Class SPAWN_ENTITY_PAINTING;
    public static Class SPAWN_ENTITY_SPAWN;
    public static Class ANIMATION;
    public static Class STATISTIC;
    public static Class BLOCK_BREAK;
    public static Class BLOCK_BREAK_ANIMATION;
    public static Class TILE_ENTITY_DATA;
    public static Class BLOCK_ACTION;
    public static Class BLOCK_CHANGE;
    public static Class BOSS;
    public static Class SERVER_DIFFICULTY;
    public static Class CHAT;
    public static Class MULTI_BLOCK_CHANGE;
    public static Class TAB_COMPLETE;
    public static Class COMMANDS;
    public static Class TRANSACTION;
    public static Class CLOSE_WINDOW;
    public static Class WINDOW_ITEMS;
    public static Class WINDOW_DATA;
    public static Class SET_SLOT;
    public static Class SET_COOLDOWN;
    public static Class CUSTOM_PAYLOAD;
    public static Class CUSTOM_SOUND_EFFECT;
    public static Class KICK_DISCONNECT;
    public static Class ENTITY_STATUS;
    public static Class EXPLOSION;
    public static Class UNLOAD_CHUNK;
    public static Class GAME_STATE_CHANGE;
    public static Class OPEN_WINDOW_HORSE;
    public static Class KEEP_ALIVE;
    public static Class MAP_CHUNK;
    public static Class WORLD_EVENT;
    public static Class WORLD_PARTICLES;
    public static Class LIGHT_UPDATE;
    public static Class LOGIN;
    public static Class MAP;
    public static Class OPEN_WINDOW_MERCHANT;
    public static Class REL_ENTITY_MOVE;
    public static Class REL_ENTITY_MOVE_LOOK;
    public static Class ENTITY_LOOK;
    public static Class ENTITY;
    public static Class VEHICLE_MOVE;
    public static Class OPEN_BOOK;
    public static Class OPEN_WINDOW;
    public static Class OPEN_SIGN_EDITOR;
    public static Class AUTO_RECIPE;
    public static Class ABILITIES;
    public static Class COMBAT_EVENT;
    public static Class PLAYER_INFO;
    public static Class LOOK_AT;
    public static Class POSITION;
    public static Class RECIPES;
    public static Class ENTITY_DESTROY;
    public static Class REMOVE_ENTITY_EFFECT;
    public static Class RESOURCE_PACK_SEND;
    public static Class RESPAWN;
    public static Class ENTITY_HEAD_ROTATION;
    public static Class SELECT_ADVANCEMENT_TAB;
    public static Class WORLD_BORDER;
    public static Class CAMERA;
    public static Class HELD_ITEM_SLOT;
    public static Class VIEW_CENTRE;
    public static Class VIEW_DISTANCE;
    public static Class SCOREBOARD_DISPLAY_OBJECTIVE;
    public static Class ENTITY_METADATA;
    public static Class ATTACH_ENTITY;
    public static Class ENTITY_VELOCITY;
    public static Class ENTITY_EQUIPMENT;
    public static Class EXPERIENCE;
    public static Class UPDATE_HEALTH;
    public static Class SCOREBOARD_OBJECTIVE;
    public static Class MOUNT;
    public static Class SCOREBOARD_TEAM;
    public static Class SCOREBOARD_SCORE;
    public static Class SPAWN_POSITION;
    public static Class UPDATE_TIME;
    public static Class TITLE;
    public static Class ENTITY_SOUND;
    public static Class NAMED_SOUND_EFFECT;
    public static Class STOP_SOUND;
    public static Class PLAYER_LIST_HEADER_FOOTER;
    public static Class NBT_QUERY;
    public static Class COLLECT;
    public static Class ENTITY_TELEPORT;
    public static Class ADVANCEMENTS;
    public static Class UPDATE_ATTRIBUTES;
    public static Class ENTITY_EFFECT;
    public static Class RECIPE_UPDATE;
    public static Class TAGS;
    public static Class MAP_CHUNK_BULK;
    public static Class NAMED_ENTITY_SPAWN;
    public static Class PING;
    public static Class ADD_VIBRATION_SIGNAL;
    public static Class CLEAR_TITLES;
    public static Class INITIALIZE_BORDER;
    public static Class PLAYER_COMBAT_END;
    public static Class PLAYER_COMBAT_ENTER;
    public static Class PLAYER_COMBAT_KILL;
    public static Class SET_ACTIONBAR_TEXT;
    public static Class SET_BORDER_CENTER;
    public static Class SET_BORDER_LERP_SIZE;
    public static Class SET_BORDER_SIZE;
    public static Class SET_BORDER_WARNING_DELAY;
    public static Class SET_BORDER_WARNING_DISTANCE;
    public static Class SET_SUBTITLE_TEXT;
    public static Class SET_TITLES_ANIMATION;
    public static Class SET_TITLE_TEXT;
    public static Class SYSTEM_CHAT;
    private static boolean Vulcan_Q;
    private static final long a;
    
    public static void Vulcan_H(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: lload_1        
        //    19: dup2           
        //    20: ldc2_w          78504705011487
        //    23: lxor           
        //    24: lstore_3       
        //    25: dup2           
        //    26: ldc2_w          139931817164832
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
        //    59: ifne            121
        //    62: ifeq            166
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: ldc             "net.minecraft.network.protocol.game."
        //    74: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //    77: lload_1        
        //    78: lconst_0       
        //    79: lcmp           
        //    80: iflt            781
        //    83: iload           7
        //    85: ifne            781
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    98: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   108: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_20_2:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   111: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   114: goto            121
        //   117: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: lload_1        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: iflt            143
        //   127: ifeq            172
        //   130: ldc             "net.minecraft.network.protocol.common."
        //   132: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX_COMMON_STATES:Ljava/lang/String;
        //   135: lload_1        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: iflt            781
        //   141: iload           7
        //   143: ifeq            172
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   152: athrow         
        //   153: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   156: istore          8
        //   158: iinc            8, 1
        //   161: iload           8
        //   163: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   166: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_p:()Ljava/lang/String;
        //   169: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //   172: new             Ljava/lang/StringBuilder;
        //   175: dup            
        //   176: invokespecial   java/lang/StringBuilder.<init>:()V
        //   179: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //   182: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   185: ldc             "PacketPlayOut"
        //   187: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   190: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   193: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   196: new             Ljava/lang/StringBuilder;
        //   199: dup            
        //   200: invokespecial   java/lang/StringBuilder.<init>:()V
        //   203: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   206: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   209: ldc             "SpawnEntity"
        //   211: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   214: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   217: iconst_1       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x1         
        //   222: swap           
        //   223: iconst_0       
        //   224: swap           
        //   225: aastore        
        //   226: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   229: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY:Ljava/lang/Class;
        //   232: new             Ljava/lang/StringBuilder;
        //   235: dup            
        //   236: invokespecial   java/lang/StringBuilder.<init>:()V
        //   239: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   245: ldc             "SpawnEntityExperienceOrb"
        //   247: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   250: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   253: iconst_1       
        //   254: anewarray       Ljava/lang/Object;
        //   257: dup_x1         
        //   258: swap           
        //   259: iconst_0       
        //   260: swap           
        //   261: aastore        
        //   262: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   265: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY_EXPERIENCE_ORB:Ljava/lang/Class;
        //   268: new             Ljava/lang/StringBuilder;
        //   271: dup            
        //   272: invokespecial   java/lang/StringBuilder.<init>:()V
        //   275: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   278: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   281: ldc             "SpawnEntityWeather"
        //   283: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   286: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   289: iconst_1       
        //   290: anewarray       Ljava/lang/Object;
        //   293: dup_x1         
        //   294: swap           
        //   295: iconst_0       
        //   296: swap           
        //   297: aastore        
        //   298: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   301: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY_WEATHER:Ljava/lang/Class;
        //   304: new             Ljava/lang/StringBuilder;
        //   307: dup            
        //   308: invokespecial   java/lang/StringBuilder.<init>:()V
        //   311: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   314: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   317: ldc             "SpawnEntityLiving"
        //   319: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   322: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   325: iconst_1       
        //   326: anewarray       Ljava/lang/Object;
        //   329: dup_x1         
        //   330: swap           
        //   331: iconst_0       
        //   332: swap           
        //   333: aastore        
        //   334: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   337: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY_LIVING:Ljava/lang/Class;
        //   340: new             Ljava/lang/StringBuilder;
        //   343: dup            
        //   344: invokespecial   java/lang/StringBuilder.<init>:()V
        //   347: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   350: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   353: ldc             "SpawnEntityPainting"
        //   355: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   358: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   361: iconst_1       
        //   362: anewarray       Ljava/lang/Object;
        //   365: dup_x1         
        //   366: swap           
        //   367: iconst_0       
        //   368: swap           
        //   369: aastore        
        //   370: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   373: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY_PAINTING:Ljava/lang/Class;
        //   376: new             Ljava/lang/StringBuilder;
        //   379: dup            
        //   380: invokespecial   java/lang/StringBuilder.<init>:()V
        //   383: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   386: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   389: ldc             "SpawnEntitySpawn"
        //   391: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   394: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   397: iconst_1       
        //   398: anewarray       Ljava/lang/Object;
        //   401: dup_x1         
        //   402: swap           
        //   403: iconst_0       
        //   404: swap           
        //   405: aastore        
        //   406: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   409: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_ENTITY_SPAWN:Ljava/lang/Class;
        //   412: new             Ljava/lang/StringBuilder;
        //   415: dup            
        //   416: invokespecial   java/lang/StringBuilder.<init>:()V
        //   419: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   422: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   425: ldc             "Animation"
        //   427: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   430: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   433: iconst_1       
        //   434: anewarray       Ljava/lang/Object;
        //   437: dup_x1         
        //   438: swap           
        //   439: iconst_0       
        //   440: swap           
        //   441: aastore        
        //   442: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   445: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ANIMATION:Ljava/lang/Class;
        //   448: new             Ljava/lang/StringBuilder;
        //   451: dup            
        //   452: invokespecial   java/lang/StringBuilder.<init>:()V
        //   455: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   458: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   461: ldc_w           "Statistic"
        //   464: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   467: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   470: iconst_1       
        //   471: anewarray       Ljava/lang/Object;
        //   474: dup_x1         
        //   475: swap           
        //   476: iconst_0       
        //   477: swap           
        //   478: aastore        
        //   479: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   482: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.STATISTIC:Ljava/lang/Class;
        //   485: new             Ljava/lang/StringBuilder;
        //   488: dup            
        //   489: invokespecial   java/lang/StringBuilder.<init>:()V
        //   492: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   495: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   498: ldc_w           "BlockBreak"
        //   501: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   504: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   507: iconst_1       
        //   508: anewarray       Ljava/lang/Object;
        //   511: dup_x1         
        //   512: swap           
        //   513: iconst_0       
        //   514: swap           
        //   515: aastore        
        //   516: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   519: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_BREAK:Ljava/lang/Class;
        //   522: new             Ljava/lang/StringBuilder;
        //   525: dup            
        //   526: invokespecial   java/lang/StringBuilder.<init>:()V
        //   529: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   532: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   535: ldc_w           "BlockBreakAnimation"
        //   538: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   541: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   544: iconst_1       
        //   545: anewarray       Ljava/lang/Object;
        //   548: dup_x1         
        //   549: swap           
        //   550: iconst_0       
        //   551: swap           
        //   552: aastore        
        //   553: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   556: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_BREAK_ANIMATION:Ljava/lang/Class;
        //   559: new             Ljava/lang/StringBuilder;
        //   562: dup            
        //   563: invokespecial   java/lang/StringBuilder.<init>:()V
        //   566: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   569: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   572: ldc_w           "TileEntityData"
        //   575: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   578: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   581: iconst_1       
        //   582: anewarray       Ljava/lang/Object;
        //   585: dup_x1         
        //   586: swap           
        //   587: iconst_0       
        //   588: swap           
        //   589: aastore        
        //   590: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   593: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.TILE_ENTITY_DATA:Ljava/lang/Class;
        //   596: new             Ljava/lang/StringBuilder;
        //   599: dup            
        //   600: invokespecial   java/lang/StringBuilder.<init>:()V
        //   603: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   606: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   609: ldc_w           "BlockAction"
        //   612: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   615: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   618: iconst_1       
        //   619: anewarray       Ljava/lang/Object;
        //   622: dup_x1         
        //   623: swap           
        //   624: iconst_0       
        //   625: swap           
        //   626: aastore        
        //   627: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   630: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_ACTION:Ljava/lang/Class;
        //   633: new             Ljava/lang/StringBuilder;
        //   636: dup            
        //   637: invokespecial   java/lang/StringBuilder.<init>:()V
        //   640: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   643: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   646: ldc_w           "BlockChange"
        //   649: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   652: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   655: iconst_1       
        //   656: anewarray       Ljava/lang/Object;
        //   659: dup_x1         
        //   660: swap           
        //   661: iconst_0       
        //   662: swap           
        //   663: aastore        
        //   664: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   667: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BLOCK_CHANGE:Ljava/lang/Class;
        //   670: new             Ljava/lang/StringBuilder;
        //   673: dup            
        //   674: invokespecial   java/lang/StringBuilder.<init>:()V
        //   677: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   680: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   683: ldc_w           "Boss"
        //   686: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   689: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   692: iconst_1       
        //   693: anewarray       Ljava/lang/Object;
        //   696: dup_x1         
        //   697: swap           
        //   698: iconst_0       
        //   699: swap           
        //   700: aastore        
        //   701: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   704: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.BOSS:Ljava/lang/Class;
        //   707: new             Ljava/lang/StringBuilder;
        //   710: dup            
        //   711: invokespecial   java/lang/StringBuilder.<init>:()V
        //   714: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   717: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   720: ldc_w           "ServerDifficulty"
        //   723: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   726: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   729: iconst_1       
        //   730: anewarray       Ljava/lang/Object;
        //   733: dup_x1         
        //   734: swap           
        //   735: iconst_0       
        //   736: swap           
        //   737: aastore        
        //   738: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   741: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SERVER_DIFFICULTY:Ljava/lang/Class;
        //   744: new             Ljava/lang/StringBuilder;
        //   747: dup            
        //   748: invokespecial   java/lang/StringBuilder.<init>:()V
        //   751: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   754: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   757: ldc_w           "Chat"
        //   760: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   763: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   766: iconst_1       
        //   767: anewarray       Ljava/lang/Object;
        //   770: dup_x1         
        //   771: swap           
        //   772: iconst_0       
        //   773: swap           
        //   774: aastore        
        //   775: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   778: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CHAT:Ljava/lang/Class;
        //   781: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CHAT:Ljava/lang/Class;
        //   784: iload           7
        //   786: lload_1        
        //   787: lconst_0       
        //   788: lcmp           
        //   789: ifle            1224
        //   792: ifne            1222
        //   795: ifnonnull       849
        //   798: goto            805
        //   801: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   804: athrow         
        //   805: new             Ljava/lang/StringBuilder;
        //   808: dup            
        //   809: invokespecial   java/lang/StringBuilder.<init>:()V
        //   812: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //   815: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   818: ldc_w           "ClientboundPlayerChatPacket"
        //   821: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   824: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   827: iconst_1       
        //   828: anewarray       Ljava/lang/Object;
        //   831: dup_x1         
        //   832: swap           
        //   833: iconst_0       
        //   834: swap           
        //   835: aastore        
        //   836: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   839: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CHAT:Ljava/lang/Class;
        //   842: goto            849
        //   845: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   848: athrow         
        //   849: new             Ljava/lang/StringBuilder;
        //   852: dup            
        //   853: invokespecial   java/lang/StringBuilder.<init>:()V
        //   856: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   859: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   862: ldc_w           "MultiBlockChange"
        //   865: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   868: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   871: iconst_1       
        //   872: anewarray       Ljava/lang/Object;
        //   875: dup_x1         
        //   876: swap           
        //   877: iconst_0       
        //   878: swap           
        //   879: aastore        
        //   880: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   883: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MULTI_BLOCK_CHANGE:Ljava/lang/Class;
        //   886: new             Ljava/lang/StringBuilder;
        //   889: dup            
        //   890: invokespecial   java/lang/StringBuilder.<init>:()V
        //   893: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   896: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   899: ldc_w           "TabComplete"
        //   902: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   905: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   908: iconst_1       
        //   909: anewarray       Ljava/lang/Object;
        //   912: dup_x1         
        //   913: swap           
        //   914: iconst_0       
        //   915: swap           
        //   916: aastore        
        //   917: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   920: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.TAB_COMPLETE:Ljava/lang/Class;
        //   923: new             Ljava/lang/StringBuilder;
        //   926: dup            
        //   927: invokespecial   java/lang/StringBuilder.<init>:()V
        //   930: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   933: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   936: ldc_w           "Commands"
        //   939: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   942: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   945: iconst_1       
        //   946: anewarray       Ljava/lang/Object;
        //   949: dup_x1         
        //   950: swap           
        //   951: iconst_0       
        //   952: swap           
        //   953: aastore        
        //   954: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   957: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMANDS:Ljava/lang/Class;
        //   960: new             Ljava/lang/StringBuilder;
        //   963: dup            
        //   964: invokespecial   java/lang/StringBuilder.<init>:()V
        //   967: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //   970: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   973: ldc_w           "Transaction"
        //   976: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   979: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   982: iconst_1       
        //   983: anewarray       Ljava/lang/Object;
        //   986: dup_x1         
        //   987: swap           
        //   988: iconst_0       
        //   989: swap           
        //   990: aastore        
        //   991: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   994: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.TRANSACTION:Ljava/lang/Class;
        //   997: new             Ljava/lang/StringBuilder;
        //  1000: dup            
        //  1001: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1004: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1007: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1010: ldc_w           "CloseWindow"
        //  1013: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1016: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1019: iconst_1       
        //  1020: anewarray       Ljava/lang/Object;
        //  1023: dup_x1         
        //  1024: swap           
        //  1025: iconst_0       
        //  1026: swap           
        //  1027: aastore        
        //  1028: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1031: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CLOSE_WINDOW:Ljava/lang/Class;
        //  1034: new             Ljava/lang/StringBuilder;
        //  1037: dup            
        //  1038: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1041: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1044: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1047: ldc_w           "WindowItems"
        //  1050: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1053: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1056: iconst_1       
        //  1057: anewarray       Ljava/lang/Object;
        //  1060: dup_x1         
        //  1061: swap           
        //  1062: iconst_0       
        //  1063: swap           
        //  1064: aastore        
        //  1065: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1068: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WINDOW_ITEMS:Ljava/lang/Class;
        //  1071: new             Ljava/lang/StringBuilder;
        //  1074: dup            
        //  1075: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1078: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1081: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1084: ldc_w           "WindowData"
        //  1087: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1090: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1093: iconst_1       
        //  1094: anewarray       Ljava/lang/Object;
        //  1097: dup_x1         
        //  1098: swap           
        //  1099: iconst_0       
        //  1100: swap           
        //  1101: aastore        
        //  1102: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1105: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WINDOW_DATA:Ljava/lang/Class;
        //  1108: new             Ljava/lang/StringBuilder;
        //  1111: dup            
        //  1112: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1115: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1118: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1121: ldc_w           "SetSlot"
        //  1124: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1127: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1130: iconst_1       
        //  1131: anewarray       Ljava/lang/Object;
        //  1134: dup_x1         
        //  1135: swap           
        //  1136: iconst_0       
        //  1137: swap           
        //  1138: aastore        
        //  1139: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1142: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_SLOT:Ljava/lang/Class;
        //  1145: new             Ljava/lang/StringBuilder;
        //  1148: dup            
        //  1149: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1152: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1155: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1158: ldc_w           "SetCooldown"
        //  1161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1164: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1167: iconst_1       
        //  1168: anewarray       Ljava/lang/Object;
        //  1171: dup_x1         
        //  1172: swap           
        //  1173: iconst_0       
        //  1174: swap           
        //  1175: aastore        
        //  1176: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1179: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_COOLDOWN:Ljava/lang/Class;
        //  1182: new             Ljava/lang/StringBuilder;
        //  1185: dup            
        //  1186: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1189: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1192: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1195: ldc_w           "CustomPayload"
        //  1198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1201: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1204: iconst_1       
        //  1205: anewarray       Ljava/lang/Object;
        //  1208: dup_x1         
        //  1209: swap           
        //  1210: iconst_0       
        //  1211: swap           
        //  1212: aastore        
        //  1213: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1216: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1219: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1222: iload           7
        //  1224: lload_1        
        //  1225: lconst_0       
        //  1226: lcmp           
        //  1227: iflt            1366
        //  1230: ifne            1364
        //  1233: ifnonnull       1287
        //  1236: goto            1243
        //  1239: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1242: athrow         
        //  1243: new             Ljava/lang/StringBuilder;
        //  1246: dup            
        //  1247: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1250: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  1253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1256: ldc_w           "ClientboundCustomPayloadPacket"
        //  1259: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1262: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1265: iconst_1       
        //  1266: anewarray       Ljava/lang/Object;
        //  1269: dup_x1         
        //  1270: swap           
        //  1271: iconst_0       
        //  1272: swap           
        //  1273: aastore        
        //  1274: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1277: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //  1280: goto            1287
        //  1283: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1286: athrow         
        //  1287: new             Ljava/lang/StringBuilder;
        //  1290: dup            
        //  1291: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1294: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1300: ldc_w           "CustomSoundEffect"
        //  1303: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1306: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1309: iconst_1       
        //  1310: anewarray       Ljava/lang/Object;
        //  1313: dup_x1         
        //  1314: swap           
        //  1315: iconst_0       
        //  1316: swap           
        //  1317: aastore        
        //  1318: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1321: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CUSTOM_SOUND_EFFECT:Ljava/lang/Class;
        //  1324: new             Ljava/lang/StringBuilder;
        //  1327: dup            
        //  1328: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1331: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1334: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1337: ldc_w           "KickDisconnect"
        //  1340: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1343: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1346: iconst_1       
        //  1347: anewarray       Ljava/lang/Object;
        //  1350: dup_x1         
        //  1351: swap           
        //  1352: iconst_0       
        //  1353: swap           
        //  1354: aastore        
        //  1355: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1358: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KICK_DISCONNECT:Ljava/lang/Class;
        //  1361: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KICK_DISCONNECT:Ljava/lang/Class;
        //  1364: iload           7
        //  1366: lload_1        
        //  1367: lconst_0       
        //  1368: lcmp           
        //  1369: iflt            1656
        //  1372: ifne            1654
        //  1375: ifnonnull       1429
        //  1378: goto            1385
        //  1381: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1384: athrow         
        //  1385: new             Ljava/lang/StringBuilder;
        //  1388: dup            
        //  1389: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1392: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  1395: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1398: ldc_w           "ClientboundDisconnectPacket"
        //  1401: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1404: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1407: iconst_1       
        //  1408: anewarray       Ljava/lang/Object;
        //  1411: dup_x1         
        //  1412: swap           
        //  1413: iconst_0       
        //  1414: swap           
        //  1415: aastore        
        //  1416: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1419: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KICK_DISCONNECT:Ljava/lang/Class;
        //  1422: goto            1429
        //  1425: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1428: athrow         
        //  1429: new             Ljava/lang/StringBuilder;
        //  1432: dup            
        //  1433: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1436: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1439: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1442: ldc_w           "EntityStatus"
        //  1445: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1448: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1451: iconst_1       
        //  1452: anewarray       Ljava/lang/Object;
        //  1455: dup_x1         
        //  1456: swap           
        //  1457: iconst_0       
        //  1458: swap           
        //  1459: aastore        
        //  1460: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1463: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_STATUS:Ljava/lang/Class;
        //  1466: new             Ljava/lang/StringBuilder;
        //  1469: dup            
        //  1470: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1473: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1476: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1479: ldc_w           "Explosion"
        //  1482: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1485: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1488: iconst_1       
        //  1489: anewarray       Ljava/lang/Object;
        //  1492: dup_x1         
        //  1493: swap           
        //  1494: iconst_0       
        //  1495: swap           
        //  1496: aastore        
        //  1497: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1500: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.EXPLOSION:Ljava/lang/Class;
        //  1503: new             Ljava/lang/StringBuilder;
        //  1506: dup            
        //  1507: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1510: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1513: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1516: ldc_w           "UnloadChunk"
        //  1519: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1522: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1525: iconst_1       
        //  1526: anewarray       Ljava/lang/Object;
        //  1529: dup_x1         
        //  1530: swap           
        //  1531: iconst_0       
        //  1532: swap           
        //  1533: aastore        
        //  1534: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1537: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UNLOAD_CHUNK:Ljava/lang/Class;
        //  1540: new             Ljava/lang/StringBuilder;
        //  1543: dup            
        //  1544: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1547: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1550: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1553: ldc_w           "GameStateChange"
        //  1556: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1559: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1562: iconst_1       
        //  1563: anewarray       Ljava/lang/Object;
        //  1566: dup_x1         
        //  1567: swap           
        //  1568: iconst_0       
        //  1569: swap           
        //  1570: aastore        
        //  1571: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1574: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.GAME_STATE_CHANGE:Ljava/lang/Class;
        //  1577: new             Ljava/lang/StringBuilder;
        //  1580: dup            
        //  1581: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1584: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1590: ldc_w           "OpenWindowHorse"
        //  1593: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1596: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1599: iconst_1       
        //  1600: anewarray       Ljava/lang/Object;
        //  1603: dup_x1         
        //  1604: swap           
        //  1605: iconst_0       
        //  1606: swap           
        //  1607: aastore        
        //  1608: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1611: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.OPEN_WINDOW_HORSE:Ljava/lang/Class;
        //  1614: new             Ljava/lang/StringBuilder;
        //  1617: dup            
        //  1618: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1621: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1624: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1627: ldc_w           "KeepAlive"
        //  1630: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1633: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1636: iconst_1       
        //  1637: anewarray       Ljava/lang/Object;
        //  1640: dup_x1         
        //  1641: swap           
        //  1642: iconst_0       
        //  1643: swap           
        //  1644: aastore        
        //  1645: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1648: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KEEP_ALIVE:Ljava/lang/Class;
        //  1651: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KEEP_ALIVE:Ljava/lang/Class;
        //  1654: iload           7
        //  1656: lload_1        
        //  1657: lconst_0       
        //  1658: lcmp           
        //  1659: ifle            2131
        //  1662: ifne            2129
        //  1665: ifnonnull       1719
        //  1668: goto            1675
        //  1671: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1674: athrow         
        //  1675: new             Ljava/lang/StringBuilder;
        //  1678: dup            
        //  1679: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1682: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  1685: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1688: ldc_w           "ClientboundKeepAlivePacket"
        //  1691: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1694: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1697: iconst_1       
        //  1698: anewarray       Ljava/lang/Object;
        //  1701: dup_x1         
        //  1702: swap           
        //  1703: iconst_0       
        //  1704: swap           
        //  1705: aastore        
        //  1706: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1709: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KEEP_ALIVE:Ljava/lang/Class;
        //  1712: goto            1719
        //  1715: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1718: athrow         
        //  1719: new             Ljava/lang/StringBuilder;
        //  1722: dup            
        //  1723: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1726: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1729: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1732: ldc_w           "MapChunk"
        //  1735: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1738: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1741: iconst_1       
        //  1742: anewarray       Ljava/lang/Object;
        //  1745: dup_x1         
        //  1746: swap           
        //  1747: iconst_0       
        //  1748: swap           
        //  1749: aastore        
        //  1750: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1753: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP_CHUNK:Ljava/lang/Class;
        //  1756: new             Ljava/lang/StringBuilder;
        //  1759: dup            
        //  1760: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1763: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1766: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1769: ldc_w           "WorldEvent"
        //  1772: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1775: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1778: iconst_1       
        //  1779: anewarray       Ljava/lang/Object;
        //  1782: dup_x1         
        //  1783: swap           
        //  1784: iconst_0       
        //  1785: swap           
        //  1786: aastore        
        //  1787: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1790: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WORLD_EVENT:Ljava/lang/Class;
        //  1793: new             Ljava/lang/StringBuilder;
        //  1796: dup            
        //  1797: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1800: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1803: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1806: ldc_w           "WorldParticles"
        //  1809: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1812: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1815: iconst_1       
        //  1816: anewarray       Ljava/lang/Object;
        //  1819: dup_x1         
        //  1820: swap           
        //  1821: iconst_0       
        //  1822: swap           
        //  1823: aastore        
        //  1824: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1827: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WORLD_PARTICLES:Ljava/lang/Class;
        //  1830: new             Ljava/lang/StringBuilder;
        //  1833: dup            
        //  1834: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1837: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1840: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1843: ldc_w           "LightUpdate"
        //  1846: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1849: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1852: iconst_1       
        //  1853: anewarray       Ljava/lang/Object;
        //  1856: dup_x1         
        //  1857: swap           
        //  1858: iconst_0       
        //  1859: swap           
        //  1860: aastore        
        //  1861: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1864: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.LIGHT_UPDATE:Ljava/lang/Class;
        //  1867: new             Ljava/lang/StringBuilder;
        //  1870: dup            
        //  1871: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1874: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1877: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1880: ldc_w           "Login"
        //  1883: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1886: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1889: iconst_1       
        //  1890: anewarray       Ljava/lang/Object;
        //  1893: dup_x1         
        //  1894: swap           
        //  1895: iconst_0       
        //  1896: swap           
        //  1897: aastore        
        //  1898: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1901: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.LOGIN:Ljava/lang/Class;
        //  1904: new             Ljava/lang/StringBuilder;
        //  1907: dup            
        //  1908: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1911: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1914: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1917: ldc_w           "Map"
        //  1920: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1923: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1926: iconst_1       
        //  1927: anewarray       Ljava/lang/Object;
        //  1930: dup_x1         
        //  1931: swap           
        //  1932: iconst_0       
        //  1933: swap           
        //  1934: aastore        
        //  1935: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1938: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP:Ljava/lang/Class;
        //  1941: new             Ljava/lang/StringBuilder;
        //  1944: dup            
        //  1945: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1948: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1951: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1954: ldc_w           "OpenWindowMerchant"
        //  1957: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1960: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1963: iconst_1       
        //  1964: anewarray       Ljava/lang/Object;
        //  1967: dup_x1         
        //  1968: swap           
        //  1969: iconst_0       
        //  1970: swap           
        //  1971: aastore        
        //  1972: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  1975: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.OPEN_WINDOW_MERCHANT:Ljava/lang/Class;
        //  1978: new             Ljava/lang/StringBuilder;
        //  1981: dup            
        //  1982: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1985: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  1988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1991: ldc_w           "Entity"
        //  1994: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1997: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2000: iconst_1       
        //  2001: anewarray       Ljava/lang/Object;
        //  2004: dup_x1         
        //  2005: swap           
        //  2006: iconst_0       
        //  2007: swap           
        //  2008: aastore        
        //  2009: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2012: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2015: lload           5
        //  2017: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2020: ldc_w           "PacketPlayOutRelEntityMove"
        //  2023: iconst_3       
        //  2024: anewarray       Ljava/lang/Object;
        //  2027: dup_x1         
        //  2028: swap           
        //  2029: iconst_2       
        //  2030: swap           
        //  2031: aastore        
        //  2032: dup_x1         
        //  2033: swap           
        //  2034: iconst_1       
        //  2035: swap           
        //  2036: aastore        
        //  2037: dup_x2         
        //  2038: dup_x2         
        //  2039: pop            
        //  2040: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2043: iconst_0       
        //  2044: swap           
        //  2045: aastore        
        //  2046: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2049: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE:Ljava/lang/Class;
        //  2052: lload           5
        //  2054: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2057: ldc_w           "PacketPlayOutRelEntityMoveLook"
        //  2060: iconst_3       
        //  2061: anewarray       Ljava/lang/Object;
        //  2064: dup_x1         
        //  2065: swap           
        //  2066: iconst_2       
        //  2067: swap           
        //  2068: aastore        
        //  2069: dup_x1         
        //  2070: swap           
        //  2071: iconst_1       
        //  2072: swap           
        //  2073: aastore        
        //  2074: dup_x2         
        //  2075: dup_x2         
        //  2076: pop            
        //  2077: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2080: iconst_0       
        //  2081: swap           
        //  2082: aastore        
        //  2083: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2086: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK:Ljava/lang/Class;
        //  2089: lload           5
        //  2091: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2094: ldc_w           "PacketPlayOutEntityLook"
        //  2097: iconst_3       
        //  2098: anewarray       Ljava/lang/Object;
        //  2101: dup_x1         
        //  2102: swap           
        //  2103: iconst_2       
        //  2104: swap           
        //  2105: aastore        
        //  2106: dup_x1         
        //  2107: swap           
        //  2108: iconst_1       
        //  2109: swap           
        //  2110: aastore        
        //  2111: dup_x2         
        //  2112: dup_x2         
        //  2113: pop            
        //  2114: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2117: iconst_0       
        //  2118: swap           
        //  2119: aastore        
        //  2120: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2123: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_LOOK:Ljava/lang/Class;
        //  2126: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE:Ljava/lang/Class;
        //  2129: iload           7
        //  2131: ifne            4356
        //  2134: ifnonnull       2466
        //  2137: goto            2144
        //  2140: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2143: athrow         
        //  2144: new             Ljava/lang/StringBuilder;
        //  2147: dup            
        //  2148: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2151: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2154: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2157: ldc_w           "RelEntityMove"
        //  2160: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2163: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2166: iconst_1       
        //  2167: anewarray       Ljava/lang/Object;
        //  2170: dup_x1         
        //  2171: swap           
        //  2172: iconst_0       
        //  2173: swap           
        //  2174: aastore        
        //  2175: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2178: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE:Ljava/lang/Class;
        //  2181: new             Ljava/lang/StringBuilder;
        //  2184: dup            
        //  2185: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2188: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2194: ldc_w           "RelEntityMoveLook"
        //  2197: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2200: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2203: iconst_1       
        //  2204: anewarray       Ljava/lang/Object;
        //  2207: dup_x1         
        //  2208: swap           
        //  2209: iconst_0       
        //  2210: swap           
        //  2211: aastore        
        //  2212: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2215: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK:Ljava/lang/Class;
        //  2218: new             Ljava/lang/StringBuilder;
        //  2221: dup            
        //  2222: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2225: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2228: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2231: ldc_w           "RelEntityLook"
        //  2234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2237: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2240: iconst_1       
        //  2241: anewarray       Ljava/lang/Object;
        //  2244: dup_x1         
        //  2245: swap           
        //  2246: iconst_0       
        //  2247: swap           
        //  2248: aastore        
        //  2249: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2252: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_LOOK:Ljava/lang/Class;
        //  2255: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE:Ljava/lang/Class;
        //  2258: iload           7
        //  2260: lload_1        
        //  2261: lconst_0       
        //  2262: lcmp           
        //  2263: ifle            2335
        //  2266: ifne            2333
        //  2269: goto            2276
        //  2272: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2275: athrow         
        //  2276: ifnonnull       2330
        //  2279: goto            2286
        //  2282: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2285: athrow         
        //  2286: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2289: iconst_1       
        //  2290: lload_3        
        //  2291: iconst_3       
        //  2292: anewarray       Ljava/lang/Object;
        //  2295: dup_x2         
        //  2296: dup_x2         
        //  2297: pop            
        //  2298: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2301: iconst_2       
        //  2302: swap           
        //  2303: aastore        
        //  2304: dup_x1         
        //  2305: swap           
        //  2306: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2309: iconst_1       
        //  2310: swap           
        //  2311: aastore        
        //  2312: dup_x1         
        //  2313: swap           
        //  2314: iconst_0       
        //  2315: swap           
        //  2316: aastore        
        //  2317: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2320: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE:Ljava/lang/Class;
        //  2323: goto            2330
        //  2326: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2329: athrow         
        //  2330: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK:Ljava/lang/Class;
        //  2333: iload           7
        //  2335: lload_1        
        //  2336: lconst_0       
        //  2337: lcmp           
        //  2338: iflt            2403
        //  2341: ifne            2401
        //  2344: ifnonnull       2398
        //  2347: goto            2354
        //  2350: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2353: athrow         
        //  2354: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2357: iconst_2       
        //  2358: lload_3        
        //  2359: iconst_3       
        //  2360: anewarray       Ljava/lang/Object;
        //  2363: dup_x2         
        //  2364: dup_x2         
        //  2365: pop            
        //  2366: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2369: iconst_2       
        //  2370: swap           
        //  2371: aastore        
        //  2372: dup_x1         
        //  2373: swap           
        //  2374: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2377: iconst_1       
        //  2378: swap           
        //  2379: aastore        
        //  2380: dup_x1         
        //  2381: swap           
        //  2382: iconst_0       
        //  2383: swap           
        //  2384: aastore        
        //  2385: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2388: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REL_ENTITY_MOVE_LOOK:Ljava/lang/Class;
        //  2391: goto            2398
        //  2394: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2397: athrow         
        //  2398: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_LOOK:Ljava/lang/Class;
        //  2401: iload           7
        //  2403: lload_1        
        //  2404: lconst_0       
        //  2405: lcmp           
        //  2406: iflt            4358
        //  2409: ifne            4356
        //  2412: ifnonnull       2466
        //  2415: goto            2422
        //  2418: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2421: athrow         
        //  2422: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY:Ljava/lang/Class;
        //  2425: iconst_0       
        //  2426: lload_3        
        //  2427: iconst_3       
        //  2428: anewarray       Ljava/lang/Object;
        //  2431: dup_x2         
        //  2432: dup_x2         
        //  2433: pop            
        //  2434: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2437: iconst_2       
        //  2438: swap           
        //  2439: aastore        
        //  2440: dup_x1         
        //  2441: swap           
        //  2442: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  2445: iconst_1       
        //  2446: swap           
        //  2447: aastore        
        //  2448: dup_x1         
        //  2449: swap           
        //  2450: iconst_0       
        //  2451: swap           
        //  2452: aastore        
        //  2453: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2456: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_LOOK:Ljava/lang/Class;
        //  2459: goto            2466
        //  2462: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2465: athrow         
        //  2466: new             Ljava/lang/StringBuilder;
        //  2469: dup            
        //  2470: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2473: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2476: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2479: ldc_w           "VehicleMove"
        //  2482: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2485: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2488: iconst_1       
        //  2489: anewarray       Ljava/lang/Object;
        //  2492: dup_x1         
        //  2493: swap           
        //  2494: iconst_0       
        //  2495: swap           
        //  2496: aastore        
        //  2497: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2500: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.VEHICLE_MOVE:Ljava/lang/Class;
        //  2503: new             Ljava/lang/StringBuilder;
        //  2506: dup            
        //  2507: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2510: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2513: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2516: ldc_w           "OpenBook"
        //  2519: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2522: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2525: iconst_1       
        //  2526: anewarray       Ljava/lang/Object;
        //  2529: dup_x1         
        //  2530: swap           
        //  2531: iconst_0       
        //  2532: swap           
        //  2533: aastore        
        //  2534: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2537: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.OPEN_BOOK:Ljava/lang/Class;
        //  2540: new             Ljava/lang/StringBuilder;
        //  2543: dup            
        //  2544: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2547: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2550: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2553: ldc_w           "OpenWindow"
        //  2556: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2559: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2562: iconst_1       
        //  2563: anewarray       Ljava/lang/Object;
        //  2566: dup_x1         
        //  2567: swap           
        //  2568: iconst_0       
        //  2569: swap           
        //  2570: aastore        
        //  2571: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2574: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.OPEN_WINDOW:Ljava/lang/Class;
        //  2577: new             Ljava/lang/StringBuilder;
        //  2580: dup            
        //  2581: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2584: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2590: ldc_w           "OpenSignEditor"
        //  2593: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2596: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2599: iconst_1       
        //  2600: anewarray       Ljava/lang/Object;
        //  2603: dup_x1         
        //  2604: swap           
        //  2605: iconst_0       
        //  2606: swap           
        //  2607: aastore        
        //  2608: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2611: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.OPEN_SIGN_EDITOR:Ljava/lang/Class;
        //  2614: new             Ljava/lang/StringBuilder;
        //  2617: dup            
        //  2618: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2621: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2624: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2627: ldc_w           "AutoRecipe"
        //  2630: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2633: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2636: iconst_1       
        //  2637: anewarray       Ljava/lang/Object;
        //  2640: dup_x1         
        //  2641: swap           
        //  2642: iconst_0       
        //  2643: swap           
        //  2644: aastore        
        //  2645: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2648: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.AUTO_RECIPE:Ljava/lang/Class;
        //  2651: new             Ljava/lang/StringBuilder;
        //  2654: dup            
        //  2655: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2658: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2661: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2664: ldc_w           "Abilities"
        //  2667: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2670: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2673: iconst_1       
        //  2674: anewarray       Ljava/lang/Object;
        //  2677: dup_x1         
        //  2678: swap           
        //  2679: iconst_0       
        //  2680: swap           
        //  2681: aastore        
        //  2682: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2685: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ABILITIES:Ljava/lang/Class;
        //  2688: new             Ljava/lang/StringBuilder;
        //  2691: dup            
        //  2692: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2695: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2698: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2701: ldc_w           "CombatEvent"
        //  2704: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2707: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2710: iconst_1       
        //  2711: anewarray       Ljava/lang/Object;
        //  2714: dup_x1         
        //  2715: swap           
        //  2716: iconst_0       
        //  2717: swap           
        //  2718: aastore        
        //  2719: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2722: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMBAT_EVENT:Ljava/lang/Class;
        //  2725: new             Ljava/lang/StringBuilder;
        //  2728: dup            
        //  2729: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2732: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2735: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2738: ldc_w           "PlayerInfo"
        //  2741: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2744: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2747: iconst_1       
        //  2748: anewarray       Ljava/lang/Object;
        //  2751: dup_x1         
        //  2752: swap           
        //  2753: iconst_0       
        //  2754: swap           
        //  2755: aastore        
        //  2756: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2759: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PLAYER_INFO:Ljava/lang/Class;
        //  2762: new             Ljava/lang/StringBuilder;
        //  2765: dup            
        //  2766: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2769: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2772: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2775: ldc_w           "LookAt"
        //  2778: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2781: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2784: iconst_1       
        //  2785: anewarray       Ljava/lang/Object;
        //  2788: dup_x1         
        //  2789: swap           
        //  2790: iconst_0       
        //  2791: swap           
        //  2792: aastore        
        //  2793: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2796: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.LOOK_AT:Ljava/lang/Class;
        //  2799: new             Ljava/lang/StringBuilder;
        //  2802: dup            
        //  2803: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2806: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2809: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2812: ldc_w           "Position"
        //  2815: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2818: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2821: iconst_1       
        //  2822: anewarray       Ljava/lang/Object;
        //  2825: dup_x1         
        //  2826: swap           
        //  2827: iconst_0       
        //  2828: swap           
        //  2829: aastore        
        //  2830: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2833: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.POSITION:Ljava/lang/Class;
        //  2836: new             Ljava/lang/StringBuilder;
        //  2839: dup            
        //  2840: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2843: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2846: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2849: ldc_w           "Recipes"
        //  2852: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2855: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2858: iconst_1       
        //  2859: anewarray       Ljava/lang/Object;
        //  2862: dup_x1         
        //  2863: swap           
        //  2864: iconst_0       
        //  2865: swap           
        //  2866: aastore        
        //  2867: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2870: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.RECIPES:Ljava/lang/Class;
        //  2873: new             Ljava/lang/StringBuilder;
        //  2876: dup            
        //  2877: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2880: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2883: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2886: ldc_w           "EntityDestroy"
        //  2889: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2892: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2895: iconst_1       
        //  2896: anewarray       Ljava/lang/Object;
        //  2899: dup_x1         
        //  2900: swap           
        //  2901: iconst_0       
        //  2902: swap           
        //  2903: aastore        
        //  2904: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2907: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_DESTROY:Ljava/lang/Class;
        //  2910: new             Ljava/lang/StringBuilder;
        //  2913: dup            
        //  2914: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2917: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2920: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2923: ldc_w           "RemoveEntityEffect"
        //  2926: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2929: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2932: iconst_1       
        //  2933: anewarray       Ljava/lang/Object;
        //  2936: dup_x1         
        //  2937: swap           
        //  2938: iconst_0       
        //  2939: swap           
        //  2940: aastore        
        //  2941: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2944: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.REMOVE_ENTITY_EFFECT:Ljava/lang/Class;
        //  2947: new             Ljava/lang/StringBuilder;
        //  2950: dup            
        //  2951: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2954: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2957: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2960: ldc_w           "ResourcePackSend"
        //  2963: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2966: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2969: iconst_1       
        //  2970: anewarray       Ljava/lang/Object;
        //  2973: dup_x1         
        //  2974: swap           
        //  2975: iconst_0       
        //  2976: swap           
        //  2977: aastore        
        //  2978: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  2981: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.RESOURCE_PACK_SEND:Ljava/lang/Class;
        //  2984: new             Ljava/lang/StringBuilder;
        //  2987: dup            
        //  2988: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2991: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  2994: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2997: ldc_w           "Respawn"
        //  3000: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3003: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3006: iconst_1       
        //  3007: anewarray       Ljava/lang/Object;
        //  3010: dup_x1         
        //  3011: swap           
        //  3012: iconst_0       
        //  3013: swap           
        //  3014: aastore        
        //  3015: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3018: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.RESPAWN:Ljava/lang/Class;
        //  3021: new             Ljava/lang/StringBuilder;
        //  3024: dup            
        //  3025: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3028: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3031: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3034: ldc_w           "EntityHeadRotation"
        //  3037: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3040: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3043: iconst_1       
        //  3044: anewarray       Ljava/lang/Object;
        //  3047: dup_x1         
        //  3048: swap           
        //  3049: iconst_0       
        //  3050: swap           
        //  3051: aastore        
        //  3052: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3055: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_HEAD_ROTATION:Ljava/lang/Class;
        //  3058: new             Ljava/lang/StringBuilder;
        //  3061: dup            
        //  3062: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3065: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3068: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3071: ldc_w           "SelectAdvancementTab"
        //  3074: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3077: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3080: iconst_1       
        //  3081: anewarray       Ljava/lang/Object;
        //  3084: dup_x1         
        //  3085: swap           
        //  3086: iconst_0       
        //  3087: swap           
        //  3088: aastore        
        //  3089: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3092: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SELECT_ADVANCEMENT_TAB:Ljava/lang/Class;
        //  3095: new             Ljava/lang/StringBuilder;
        //  3098: dup            
        //  3099: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3102: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3105: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3108: ldc_w           "WorldBorder"
        //  3111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3114: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3117: iconst_1       
        //  3118: anewarray       Ljava/lang/Object;
        //  3121: dup_x1         
        //  3122: swap           
        //  3123: iconst_0       
        //  3124: swap           
        //  3125: aastore        
        //  3126: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3129: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.WORLD_BORDER:Ljava/lang/Class;
        //  3132: new             Ljava/lang/StringBuilder;
        //  3135: dup            
        //  3136: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3139: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3142: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3145: ldc_w           "Camera"
        //  3148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3151: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3154: iconst_1       
        //  3155: anewarray       Ljava/lang/Object;
        //  3158: dup_x1         
        //  3159: swap           
        //  3160: iconst_0       
        //  3161: swap           
        //  3162: aastore        
        //  3163: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3166: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CAMERA:Ljava/lang/Class;
        //  3169: new             Ljava/lang/StringBuilder;
        //  3172: dup            
        //  3173: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3176: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3179: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3182: ldc_w           "HeldItemSlot"
        //  3185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3191: iconst_1       
        //  3192: anewarray       Ljava/lang/Object;
        //  3195: dup_x1         
        //  3196: swap           
        //  3197: iconst_0       
        //  3198: swap           
        //  3199: aastore        
        //  3200: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3203: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.HELD_ITEM_SLOT:Ljava/lang/Class;
        //  3206: new             Ljava/lang/StringBuilder;
        //  3209: dup            
        //  3210: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3213: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3216: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3219: ldc_w           "ViewCentre"
        //  3222: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3225: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3228: iconst_1       
        //  3229: anewarray       Ljava/lang/Object;
        //  3232: dup_x1         
        //  3233: swap           
        //  3234: iconst_0       
        //  3235: swap           
        //  3236: aastore        
        //  3237: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3240: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.VIEW_CENTRE:Ljava/lang/Class;
        //  3243: new             Ljava/lang/StringBuilder;
        //  3246: dup            
        //  3247: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3250: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3256: ldc_w           "ViewDistance"
        //  3259: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3262: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3265: iconst_1       
        //  3266: anewarray       Ljava/lang/Object;
        //  3269: dup_x1         
        //  3270: swap           
        //  3271: iconst_0       
        //  3272: swap           
        //  3273: aastore        
        //  3274: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3277: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.VIEW_DISTANCE:Ljava/lang/Class;
        //  3280: new             Ljava/lang/StringBuilder;
        //  3283: dup            
        //  3284: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3287: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3290: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3293: ldc_w           "ScoreboardDisplayObjective"
        //  3296: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3299: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3302: iconst_1       
        //  3303: anewarray       Ljava/lang/Object;
        //  3306: dup_x1         
        //  3307: swap           
        //  3308: iconst_0       
        //  3309: swap           
        //  3310: aastore        
        //  3311: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3314: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SCOREBOARD_DISPLAY_OBJECTIVE:Ljava/lang/Class;
        //  3317: new             Ljava/lang/StringBuilder;
        //  3320: dup            
        //  3321: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3324: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3327: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3330: ldc_w           "EntityMetadata"
        //  3333: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3336: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3339: iconst_1       
        //  3340: anewarray       Ljava/lang/Object;
        //  3343: dup_x1         
        //  3344: swap           
        //  3345: iconst_0       
        //  3346: swap           
        //  3347: aastore        
        //  3348: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3351: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_METADATA:Ljava/lang/Class;
        //  3354: new             Ljava/lang/StringBuilder;
        //  3357: dup            
        //  3358: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3361: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3364: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3367: ldc_w           "AttachEntity"
        //  3370: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3373: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3376: iconst_1       
        //  3377: anewarray       Ljava/lang/Object;
        //  3380: dup_x1         
        //  3381: swap           
        //  3382: iconst_0       
        //  3383: swap           
        //  3384: aastore        
        //  3385: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3388: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ATTACH_ENTITY:Ljava/lang/Class;
        //  3391: new             Ljava/lang/StringBuilder;
        //  3394: dup            
        //  3395: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3398: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3401: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3404: ldc_w           "EntityVelocity"
        //  3407: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3410: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3413: iconst_1       
        //  3414: anewarray       Ljava/lang/Object;
        //  3417: dup_x1         
        //  3418: swap           
        //  3419: iconst_0       
        //  3420: swap           
        //  3421: aastore        
        //  3422: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3425: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_VELOCITY:Ljava/lang/Class;
        //  3428: new             Ljava/lang/StringBuilder;
        //  3431: dup            
        //  3432: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3435: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3438: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3441: ldc_w           "EntityEquipment"
        //  3444: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3447: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3450: iconst_1       
        //  3451: anewarray       Ljava/lang/Object;
        //  3454: dup_x1         
        //  3455: swap           
        //  3456: iconst_0       
        //  3457: swap           
        //  3458: aastore        
        //  3459: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3462: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_EQUIPMENT:Ljava/lang/Class;
        //  3465: new             Ljava/lang/StringBuilder;
        //  3468: dup            
        //  3469: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3472: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3475: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3478: ldc_w           "Experience"
        //  3481: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3484: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3487: iconst_1       
        //  3488: anewarray       Ljava/lang/Object;
        //  3491: dup_x1         
        //  3492: swap           
        //  3493: iconst_0       
        //  3494: swap           
        //  3495: aastore        
        //  3496: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3499: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.EXPERIENCE:Ljava/lang/Class;
        //  3502: new             Ljava/lang/StringBuilder;
        //  3505: dup            
        //  3506: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3509: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3512: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3515: ldc_w           "UpdateHealth"
        //  3518: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3521: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3524: iconst_1       
        //  3525: anewarray       Ljava/lang/Object;
        //  3528: dup_x1         
        //  3529: swap           
        //  3530: iconst_0       
        //  3531: swap           
        //  3532: aastore        
        //  3533: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3536: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_HEALTH:Ljava/lang/Class;
        //  3539: new             Ljava/lang/StringBuilder;
        //  3542: dup            
        //  3543: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3546: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3549: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3552: ldc_w           "ScoreboardObjective"
        //  3555: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3558: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3561: iconst_1       
        //  3562: anewarray       Ljava/lang/Object;
        //  3565: dup_x1         
        //  3566: swap           
        //  3567: iconst_0       
        //  3568: swap           
        //  3569: aastore        
        //  3570: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3573: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SCOREBOARD_OBJECTIVE:Ljava/lang/Class;
        //  3576: new             Ljava/lang/StringBuilder;
        //  3579: dup            
        //  3580: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3583: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3586: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3589: ldc_w           "Mount"
        //  3592: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3595: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3598: iconst_1       
        //  3599: anewarray       Ljava/lang/Object;
        //  3602: dup_x1         
        //  3603: swap           
        //  3604: iconst_0       
        //  3605: swap           
        //  3606: aastore        
        //  3607: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3610: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MOUNT:Ljava/lang/Class;
        //  3613: new             Ljava/lang/StringBuilder;
        //  3616: dup            
        //  3617: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3620: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3623: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3626: ldc_w           "ScoreboardTeam"
        //  3629: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3632: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3635: iconst_1       
        //  3636: anewarray       Ljava/lang/Object;
        //  3639: dup_x1         
        //  3640: swap           
        //  3641: iconst_0       
        //  3642: swap           
        //  3643: aastore        
        //  3644: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3647: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SCOREBOARD_TEAM:Ljava/lang/Class;
        //  3650: new             Ljava/lang/StringBuilder;
        //  3653: dup            
        //  3654: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3657: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3660: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3663: ldc_w           "ScoreboardScore"
        //  3666: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3669: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3672: iconst_1       
        //  3673: anewarray       Ljava/lang/Object;
        //  3676: dup_x1         
        //  3677: swap           
        //  3678: iconst_0       
        //  3679: swap           
        //  3680: aastore        
        //  3681: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3684: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SCOREBOARD_SCORE:Ljava/lang/Class;
        //  3687: new             Ljava/lang/StringBuilder;
        //  3690: dup            
        //  3691: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3694: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3697: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3700: ldc_w           "SpawnPosition"
        //  3703: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3706: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3709: iconst_1       
        //  3710: anewarray       Ljava/lang/Object;
        //  3713: dup_x1         
        //  3714: swap           
        //  3715: iconst_0       
        //  3716: swap           
        //  3717: aastore        
        //  3718: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3721: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SPAWN_POSITION:Ljava/lang/Class;
        //  3724: new             Ljava/lang/StringBuilder;
        //  3727: dup            
        //  3728: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3731: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3734: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3737: ldc_w           "UpdateTime"
        //  3740: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3743: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3746: iconst_1       
        //  3747: anewarray       Ljava/lang/Object;
        //  3750: dup_x1         
        //  3751: swap           
        //  3752: iconst_0       
        //  3753: swap           
        //  3754: aastore        
        //  3755: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3758: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_TIME:Ljava/lang/Class;
        //  3761: new             Ljava/lang/StringBuilder;
        //  3764: dup            
        //  3765: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3768: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3771: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3774: ldc_w           "Title"
        //  3777: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3780: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3783: iconst_1       
        //  3784: anewarray       Ljava/lang/Object;
        //  3787: dup_x1         
        //  3788: swap           
        //  3789: iconst_0       
        //  3790: swap           
        //  3791: aastore        
        //  3792: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3795: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.TITLE:Ljava/lang/Class;
        //  3798: new             Ljava/lang/StringBuilder;
        //  3801: dup            
        //  3802: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3805: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3808: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3811: ldc_w           "EntitySound"
        //  3814: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3817: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3820: iconst_1       
        //  3821: anewarray       Ljava/lang/Object;
        //  3824: dup_x1         
        //  3825: swap           
        //  3826: iconst_0       
        //  3827: swap           
        //  3828: aastore        
        //  3829: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3832: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_SOUND:Ljava/lang/Class;
        //  3835: new             Ljava/lang/StringBuilder;
        //  3838: dup            
        //  3839: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3842: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3845: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3848: ldc_w           "NamedSoundEffect"
        //  3851: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3854: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3857: iconst_1       
        //  3858: anewarray       Ljava/lang/Object;
        //  3861: dup_x1         
        //  3862: swap           
        //  3863: iconst_0       
        //  3864: swap           
        //  3865: aastore        
        //  3866: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3869: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.NAMED_SOUND_EFFECT:Ljava/lang/Class;
        //  3872: new             Ljava/lang/StringBuilder;
        //  3875: dup            
        //  3876: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3879: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3882: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3885: ldc_w           "StopSound"
        //  3888: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3891: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3894: iconst_1       
        //  3895: anewarray       Ljava/lang/Object;
        //  3898: dup_x1         
        //  3899: swap           
        //  3900: iconst_0       
        //  3901: swap           
        //  3902: aastore        
        //  3903: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3906: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.STOP_SOUND:Ljava/lang/Class;
        //  3909: new             Ljava/lang/StringBuilder;
        //  3912: dup            
        //  3913: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3916: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3919: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3922: ldc_w           "PlayerListHeaderFooter"
        //  3925: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3928: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3931: iconst_1       
        //  3932: anewarray       Ljava/lang/Object;
        //  3935: dup_x1         
        //  3936: swap           
        //  3937: iconst_0       
        //  3938: swap           
        //  3939: aastore        
        //  3940: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3943: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PLAYER_LIST_HEADER_FOOTER:Ljava/lang/Class;
        //  3946: new             Ljava/lang/StringBuilder;
        //  3949: dup            
        //  3950: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3953: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3956: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3959: ldc_w           "NBTQuery"
        //  3962: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3965: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  3968: iconst_1       
        //  3969: anewarray       Ljava/lang/Object;
        //  3972: dup_x1         
        //  3973: swap           
        //  3974: iconst_0       
        //  3975: swap           
        //  3976: aastore        
        //  3977: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  3980: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.NBT_QUERY:Ljava/lang/Class;
        //  3983: new             Ljava/lang/StringBuilder;
        //  3986: dup            
        //  3987: invokespecial   java/lang/StringBuilder.<init>:()V
        //  3990: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  3993: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  3996: ldc_w           "Collect"
        //  3999: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4002: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4005: iconst_1       
        //  4006: anewarray       Ljava/lang/Object;
        //  4009: dup_x1         
        //  4010: swap           
        //  4011: iconst_0       
        //  4012: swap           
        //  4013: aastore        
        //  4014: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4017: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COLLECT:Ljava/lang/Class;
        //  4020: new             Ljava/lang/StringBuilder;
        //  4023: dup            
        //  4024: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4027: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4030: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4033: ldc_w           "EntityTeleport"
        //  4036: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4039: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4042: iconst_1       
        //  4043: anewarray       Ljava/lang/Object;
        //  4046: dup_x1         
        //  4047: swap           
        //  4048: iconst_0       
        //  4049: swap           
        //  4050: aastore        
        //  4051: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4054: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_TELEPORT:Ljava/lang/Class;
        //  4057: new             Ljava/lang/StringBuilder;
        //  4060: dup            
        //  4061: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4064: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4067: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4070: ldc_w           "Advancements"
        //  4073: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4076: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4079: iconst_1       
        //  4080: anewarray       Ljava/lang/Object;
        //  4083: dup_x1         
        //  4084: swap           
        //  4085: iconst_0       
        //  4086: swap           
        //  4087: aastore        
        //  4088: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4091: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ADVANCEMENTS:Ljava/lang/Class;
        //  4094: new             Ljava/lang/StringBuilder;
        //  4097: dup            
        //  4098: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4101: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4104: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4107: ldc_w           "UpdateAttributes"
        //  4110: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4113: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4116: iconst_1       
        //  4117: anewarray       Ljava/lang/Object;
        //  4120: dup_x1         
        //  4121: swap           
        //  4122: iconst_0       
        //  4123: swap           
        //  4124: aastore        
        //  4125: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4128: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES:Ljava/lang/Class;
        //  4131: new             Ljava/lang/StringBuilder;
        //  4134: dup            
        //  4135: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4138: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4141: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4144: ldc_w           "EntityEffect"
        //  4147: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4150: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4153: iconst_1       
        //  4154: anewarray       Ljava/lang/Object;
        //  4157: dup_x1         
        //  4158: swap           
        //  4159: iconst_0       
        //  4160: swap           
        //  4161: aastore        
        //  4162: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4165: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ENTITY_EFFECT:Ljava/lang/Class;
        //  4168: new             Ljava/lang/StringBuilder;
        //  4171: dup            
        //  4172: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4175: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4178: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4181: ldc_w           "RecipeUpdate"
        //  4184: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4187: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4190: iconst_1       
        //  4191: anewarray       Ljava/lang/Object;
        //  4194: dup_x1         
        //  4195: swap           
        //  4196: iconst_0       
        //  4197: swap           
        //  4198: aastore        
        //  4199: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4202: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.RECIPE_UPDATE:Ljava/lang/Class;
        //  4205: new             Ljava/lang/StringBuilder;
        //  4208: dup            
        //  4209: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4212: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4215: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4218: ldc_w           "Tags"
        //  4221: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4224: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4227: iconst_1       
        //  4228: anewarray       Ljava/lang/Object;
        //  4231: dup_x1         
        //  4232: swap           
        //  4233: iconst_0       
        //  4234: swap           
        //  4235: aastore        
        //  4236: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4239: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.TAGS:Ljava/lang/Class;
        //  4242: new             Ljava/lang/StringBuilder;
        //  4245: dup            
        //  4246: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4249: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4252: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4255: ldc_w           "MapChunkBulk"
        //  4258: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4261: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4264: iconst_1       
        //  4265: anewarray       Ljava/lang/Object;
        //  4268: dup_x1         
        //  4269: swap           
        //  4270: iconst_0       
        //  4271: swap           
        //  4272: aastore        
        //  4273: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4276: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP_CHUNK_BULK:Ljava/lang/Class;
        //  4279: new             Ljava/lang/StringBuilder;
        //  4282: dup            
        //  4283: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4286: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.COMMON_PREFIX:Ljava/lang/String;
        //  4289: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4292: ldc_w           "NamedEntitySpawn"
        //  4295: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4298: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4301: iconst_1       
        //  4302: anewarray       Ljava/lang/Object;
        //  4305: dup_x1         
        //  4306: swap           
        //  4307: iconst_0       
        //  4308: swap           
        //  4309: aastore        
        //  4310: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4313: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.NAMED_ENTITY_SPAWN:Ljava/lang/Class;
        //  4316: new             Ljava/lang/StringBuilder;
        //  4319: dup            
        //  4320: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4323: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4326: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4329: ldc_w           "ClientboundPingPacket"
        //  4332: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4335: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4338: iconst_1       
        //  4339: anewarray       Ljava/lang/Object;
        //  4342: dup_x1         
        //  4343: swap           
        //  4344: iconst_0       
        //  4345: swap           
        //  4346: aastore        
        //  4347: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4350: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PING:Ljava/lang/Class;
        //  4353: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PING:Ljava/lang/Class;
        //  4356: iload           7
        //  4358: lload_1        
        //  4359: lconst_0       
        //  4360: lcmp           
        //  4361: iflt            5018
        //  4364: ifne            5016
        //  4367: ifnonnull       4421
        //  4370: goto            4377
        //  4373: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4376: athrow         
        //  4377: new             Ljava/lang/StringBuilder;
        //  4380: dup            
        //  4381: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4384: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX_COMMON_STATES:Ljava/lang/String;
        //  4387: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4390: ldc_w           "ClientboundPingPacket"
        //  4393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4396: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4399: iconst_1       
        //  4400: anewarray       Ljava/lang/Object;
        //  4403: dup_x1         
        //  4404: swap           
        //  4405: iconst_0       
        //  4406: swap           
        //  4407: aastore        
        //  4408: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4411: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PING:Ljava/lang/Class;
        //  4414: goto            4421
        //  4417: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4420: athrow         
        //  4421: new             Ljava/lang/StringBuilder;
        //  4424: dup            
        //  4425: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4428: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4431: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4434: ldc_w           "ClientboundAddVibrationSignalPacket"
        //  4437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4440: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4443: iconst_1       
        //  4444: anewarray       Ljava/lang/Object;
        //  4447: dup_x1         
        //  4448: swap           
        //  4449: iconst_0       
        //  4450: swap           
        //  4451: aastore        
        //  4452: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4455: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.ADD_VIBRATION_SIGNAL:Ljava/lang/Class;
        //  4458: new             Ljava/lang/StringBuilder;
        //  4461: dup            
        //  4462: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4465: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4468: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4471: ldc_w           "ClientboundClearTitlesPacket"
        //  4474: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4477: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4480: iconst_1       
        //  4481: anewarray       Ljava/lang/Object;
        //  4484: dup_x1         
        //  4485: swap           
        //  4486: iconst_0       
        //  4487: swap           
        //  4488: aastore        
        //  4489: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4492: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CLEAR_TITLES:Ljava/lang/Class;
        //  4495: new             Ljava/lang/StringBuilder;
        //  4498: dup            
        //  4499: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4502: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4505: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4508: ldc_w           "ClientboundInitializeBorderPacket"
        //  4511: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4514: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4517: iconst_1       
        //  4518: anewarray       Ljava/lang/Object;
        //  4521: dup_x1         
        //  4522: swap           
        //  4523: iconst_0       
        //  4524: swap           
        //  4525: aastore        
        //  4526: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4529: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.INITIALIZE_BORDER:Ljava/lang/Class;
        //  4532: new             Ljava/lang/StringBuilder;
        //  4535: dup            
        //  4536: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4539: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4542: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4545: ldc_w           "ClientboundPlayerCombatEndPacket"
        //  4548: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4551: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4554: iconst_1       
        //  4555: anewarray       Ljava/lang/Object;
        //  4558: dup_x1         
        //  4559: swap           
        //  4560: iconst_0       
        //  4561: swap           
        //  4562: aastore        
        //  4563: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4566: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PLAYER_COMBAT_END:Ljava/lang/Class;
        //  4569: new             Ljava/lang/StringBuilder;
        //  4572: dup            
        //  4573: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4576: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4579: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4582: ldc_w           "ClientboundPlayerCombatEnterPacket"
        //  4585: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4588: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4591: iconst_1       
        //  4592: anewarray       Ljava/lang/Object;
        //  4595: dup_x1         
        //  4596: swap           
        //  4597: iconst_0       
        //  4598: swap           
        //  4599: aastore        
        //  4600: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4603: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PLAYER_COMBAT_ENTER:Ljava/lang/Class;
        //  4606: new             Ljava/lang/StringBuilder;
        //  4609: dup            
        //  4610: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4613: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4616: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4619: ldc_w           "ClientboundPlayerCombatKillPacket"
        //  4622: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4625: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4628: iconst_1       
        //  4629: anewarray       Ljava/lang/Object;
        //  4632: dup_x1         
        //  4633: swap           
        //  4634: iconst_0       
        //  4635: swap           
        //  4636: aastore        
        //  4637: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4640: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PLAYER_COMBAT_KILL:Ljava/lang/Class;
        //  4643: new             Ljava/lang/StringBuilder;
        //  4646: dup            
        //  4647: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4650: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4653: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4656: ldc_w           "ClientboundSetActionBarTextPacket"
        //  4659: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4662: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4665: iconst_1       
        //  4666: anewarray       Ljava/lang/Object;
        //  4669: dup_x1         
        //  4670: swap           
        //  4671: iconst_0       
        //  4672: swap           
        //  4673: aastore        
        //  4674: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4677: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_ACTIONBAR_TEXT:Ljava/lang/Class;
        //  4680: new             Ljava/lang/StringBuilder;
        //  4683: dup            
        //  4684: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4687: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4690: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4693: ldc_w           "ClientboundSetBorderCenterPacket"
        //  4696: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4699: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4702: iconst_1       
        //  4703: anewarray       Ljava/lang/Object;
        //  4706: dup_x1         
        //  4707: swap           
        //  4708: iconst_0       
        //  4709: swap           
        //  4710: aastore        
        //  4711: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4714: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_BORDER_CENTER:Ljava/lang/Class;
        //  4717: new             Ljava/lang/StringBuilder;
        //  4720: dup            
        //  4721: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4724: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4727: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4730: ldc_w           "ClientboundSetBorderLerpSizePacket"
        //  4733: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4736: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4739: iconst_1       
        //  4740: anewarray       Ljava/lang/Object;
        //  4743: dup_x1         
        //  4744: swap           
        //  4745: iconst_0       
        //  4746: swap           
        //  4747: aastore        
        //  4748: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4751: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_BORDER_LERP_SIZE:Ljava/lang/Class;
        //  4754: new             Ljava/lang/StringBuilder;
        //  4757: dup            
        //  4758: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4761: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4764: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4767: ldc_w           "ClientboundSetBorderSizePacket"
        //  4770: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4773: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4776: iconst_1       
        //  4777: anewarray       Ljava/lang/Object;
        //  4780: dup_x1         
        //  4781: swap           
        //  4782: iconst_0       
        //  4783: swap           
        //  4784: aastore        
        //  4785: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4788: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_BORDER_SIZE:Ljava/lang/Class;
        //  4791: new             Ljava/lang/StringBuilder;
        //  4794: dup            
        //  4795: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4798: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4801: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4804: ldc_w           "ClientboundSetBorderWarningDelayPacket"
        //  4807: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4810: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4813: iconst_1       
        //  4814: anewarray       Ljava/lang/Object;
        //  4817: dup_x1         
        //  4818: swap           
        //  4819: iconst_0       
        //  4820: swap           
        //  4821: aastore        
        //  4822: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4825: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_BORDER_WARNING_DELAY:Ljava/lang/Class;
        //  4828: new             Ljava/lang/StringBuilder;
        //  4831: dup            
        //  4832: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4835: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4838: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4841: ldc_w           "ClientboundSetBorderWarningDistancePacket"
        //  4844: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4847: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4850: iconst_1       
        //  4851: anewarray       Ljava/lang/Object;
        //  4854: dup_x1         
        //  4855: swap           
        //  4856: iconst_0       
        //  4857: swap           
        //  4858: aastore        
        //  4859: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4862: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_BORDER_WARNING_DISTANCE:Ljava/lang/Class;
        //  4865: new             Ljava/lang/StringBuilder;
        //  4868: dup            
        //  4869: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4872: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4875: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4878: ldc_w           "ClientboundSetSubtitleTextPacket"
        //  4881: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4884: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4887: iconst_1       
        //  4888: anewarray       Ljava/lang/Object;
        //  4891: dup_x1         
        //  4892: swap           
        //  4893: iconst_0       
        //  4894: swap           
        //  4895: aastore        
        //  4896: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4899: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_SUBTITLE_TEXT:Ljava/lang/Class;
        //  4902: new             Ljava/lang/StringBuilder;
        //  4905: dup            
        //  4906: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4909: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4912: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4915: ldc_w           "ClientboundSetTitlesAnimationPacket"
        //  4918: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4921: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4924: iconst_1       
        //  4925: anewarray       Ljava/lang/Object;
        //  4928: dup_x1         
        //  4929: swap           
        //  4930: iconst_0       
        //  4931: swap           
        //  4932: aastore        
        //  4933: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4936: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_TITLES_ANIMATION:Ljava/lang/Class;
        //  4939: new             Ljava/lang/StringBuilder;
        //  4942: dup            
        //  4943: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4946: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4949: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4952: ldc_w           "ClientboundSetTitleTextPacket"
        //  4955: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4958: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4961: iconst_1       
        //  4962: anewarray       Ljava/lang/Object;
        //  4965: dup_x1         
        //  4966: swap           
        //  4967: iconst_0       
        //  4968: swap           
        //  4969: aastore        
        //  4970: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  4973: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SET_TITLE_TEXT:Ljava/lang/Class;
        //  4976: new             Ljava/lang/StringBuilder;
        //  4979: dup            
        //  4980: invokespecial   java/lang/StringBuilder.<init>:()V
        //  4983: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.PREFIX:Ljava/lang/String;
        //  4986: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4989: ldc_w           "ClientboundSystemChatPacket"
        //  4992: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  4995: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  4998: iconst_1       
        //  4999: anewarray       Ljava/lang/Object;
        //  5002: dup_x1         
        //  5003: swap           
        //  5004: iconst_0       
        //  5005: swap           
        //  5006: aastore        
        //  5007: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5010: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.SYSTEM_CHAT:Ljava/lang/Class;
        //  5013: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP_CHUNK:Ljava/lang/Class;
        //  5016: iload           7
        //  5018: ifne            5053
        //  5021: ifnonnull       5056
        //  5024: goto            5031
        //  5027: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5030: athrow         
        //  5031: ldc_w           "net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket"
        //  5034: iconst_1       
        //  5035: anewarray       Ljava/lang/Object;
        //  5038: dup_x1         
        //  5039: swap           
        //  5040: iconst_0       
        //  5041: swap           
        //  5042: aastore        
        //  5043: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //  5046: goto            5053
        //  5049: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5052: athrow         
        //  5053: putstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP_CHUNK:Ljava/lang/Class;
        //  5056: return         
        //    StackMapTable: 00 45 FF 00 44 00 05 07 00 B4 04 04 04 01 00 01 07 00 86 03 52 07 00 86 03 55 07 00 86 43 01 55 01 45 07 00 86 03 0C 05 FB 02 60 53 07 00 86 03 67 07 00 86 03 F7 01 74 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 F7 00 4C 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 F7 00 E0 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 F7 01 99 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 48 07 00 86 03 F7 00 7F 07 00 86 43 07 01 4F 45 07 00 86 03 67 07 00 86 03 42 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 42 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 F7 07 61 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 4E 07 00 86 03 67 07 00 86 03 F7 02 52 07 01 4F FF 00 01 00 05 07 00 B4 04 04 04 01 00 02 07 01 4F 01 48 07 00 86 03 51 07 00 86 43 07 01 4F 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  38     65     68     72     Ljava/lang/RuntimeException;
        //  62     88     91     95     Ljava/lang/RuntimeException;
        //  72     114    117    121    Ljava/lang/RuntimeException;
        //  121    146    149    153    Ljava/lang/RuntimeException;
        //  781    798    801    805    Ljava/lang/RuntimeException;
        //  795    842    845    849    Ljava/lang/RuntimeException;
        //  1222   1236   1239   1243   Ljava/lang/RuntimeException;
        //  1233   1280   1283   1287   Ljava/lang/RuntimeException;
        //  1364   1378   1381   1385   Ljava/lang/RuntimeException;
        //  1375   1422   1425   1429   Ljava/lang/RuntimeException;
        //  1654   1668   1671   1675   Ljava/lang/RuntimeException;
        //  1665   1712   1715   1719   Ljava/lang/RuntimeException;
        //  2129   2137   2140   2144   Ljava/lang/RuntimeException;
        //  2134   2269   2272   2276   Ljava/lang/RuntimeException;
        //  2144   2279   2282   2286   Ljava/lang/RuntimeException;
        //  2276   2323   2326   2330   Ljava/lang/RuntimeException;
        //  2333   2347   2350   2354   Ljava/lang/RuntimeException;
        //  2344   2391   2394   2398   Ljava/lang/RuntimeException;
        //  2401   2415   2418   2422   Ljava/lang/RuntimeException;
        //  2412   2459   2462   2466   Ljava/lang/RuntimeException;
        //  4356   4370   4373   4377   Ljava/lang/RuntimeException;
        //  4367   4414   4417   4421   Ljava/lang/RuntimeException;
        //  5016   5024   5027   5031   Ljava/lang/RuntimeException;
        //  5021   5046   5049   5053   Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_X(final boolean vulcan_Q) {
        PacketTypeClasses$Play$Server.Vulcan_Q = vulcan_Q;
    }
    
    public static boolean Vulcan_h() {
        return PacketTypeClasses$Play$Server.Vulcan_Q;
    }
    
    public static boolean Vulcan_D() {
        final boolean vulcan_h = Vulcan_h();
        try {
            if (!vulcan_h) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-5333479788399837970L, -1972593510624246679L, MethodHandles.lookup().lookupClass()).a(59988619905370L);
        if (!Vulcan_D()) {
            Vulcan_X(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
