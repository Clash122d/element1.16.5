// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.api.check.Check;
import java.util.List;
import com.google.common.io.ByteArrayDataOutput;
import org.bukkit.plugin.Plugin;
import com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class Vulcan_n extends Vulcan_j implements CommandExecutor
{
    private static String Vulcan_X;
    private static final long b;
    private static final String[] d;
    
    public boolean onCommand(final CommandSender p0, final Command p1, final String p2, final String[] p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          28830784177327
        //     6: lxor           
        //     7: lstore          5
        //     9: lload           5
        //    11: dup2           
        //    12: ldc2_w          91740671016487
        //    15: lxor           
        //    16: lstore          7
        //    18: dup2           
        //    19: ldc2_w          52719568920809
        //    22: lxor           
        //    23: lstore          9
        //    25: dup2           
        //    26: ldc2_w          3891126639162
        //    29: lxor           
        //    30: lstore          11
        //    32: dup2           
        //    33: ldc2_w          20047701065529
        //    36: lxor           
        //    37: lstore          13
        //    39: dup2           
        //    40: ldc2_w          6069356081904
        //    43: lxor           
        //    44: lstore          15
        //    46: dup2           
        //    47: ldc2_w          19065519454618
        //    50: lxor           
        //    51: lstore          17
        //    53: dup2           
        //    54: ldc2_w          75362833959682
        //    57: lxor           
        //    58: lstore          19
        //    60: dup2           
        //    61: ldc2_w          94762592451410
        //    64: lxor           
        //    65: lstore          21
        //    67: dup2           
        //    68: ldc2_w          131238684330850
        //    71: lxor           
        //    72: lstore          23
        //    74: dup2           
        //    75: ldc2_w          79150903254498
        //    78: lxor           
        //    79: lstore          25
        //    81: pop2           
        //    82: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    85: astore          27
        //    87: aload           4
        //    89: arraylength    
        //    90: aload           27
        //    92: ifnull          231
        //    95: ifne            214
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_1        
        //   106: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //   109: bipush          114
        //   111: aaload         
        //   112: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //   117: aload           27
        //   119: ifnull          213
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: ifeq            179
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rV:Ljava/util/List;
        //   142: aload_0        
        //   143: aload_1        
        //   144: invokedynamic   BootstrapMethod #0, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;)Ljava/util/function/Consumer;
        //   149: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //   154: aload           27
        //   156: ifnonnull       14825
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   169: istore          28
        //   171: iinc            28, 1
        //   174: iload           28
        //   176: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   179: aload_0        
        //   180: aload_1        
        //   181: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //   184: lload           15
        //   186: iconst_3       
        //   187: anewarray       Ljava/lang/Object;
        //   190: dup_x2         
        //   191: dup_x2         
        //   192: pop            
        //   193: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   196: iconst_2       
        //   197: swap           
        //   198: aastore        
        //   199: dup_x1         
        //   200: swap           
        //   201: iconst_1       
        //   202: swap           
        //   203: aastore        
        //   204: dup_x1         
        //   205: swap           
        //   206: iconst_0       
        //   207: swap           
        //   208: aastore        
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //   212: iconst_1       
        //   213: ireturn        
        //   214: aload           4
        //   216: iconst_0       
        //   217: aaload         
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //   221: astore          121
        //   223: aload           121
        //   225: bipush          24
        //   227: aaload         
        //   228: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   231: aload           27
        //   233: ifnull          366
        //   236: ifeq            349
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: aload_1        
        //   247: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //   250: bipush          62
        //   252: aaload         
        //   253: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //   258: aload           27
        //   260: ifnull          348
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: ifeq            307
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rV:Ljava/util/List;
        //   283: aload_0        
        //   284: aload_1        
        //   285: invokedynamic   BootstrapMethod #1, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;)Ljava/util/function/Consumer;
        //   290: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //   295: aload           27
        //   297: ifnonnull       14825
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: aload_0        
        //   308: aload_1        
        //   309: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //   312: lload           15
        //   314: iconst_3       
        //   315: anewarray       Ljava/lang/Object;
        //   318: dup_x2         
        //   319: dup_x2         
        //   320: pop            
        //   321: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   324: iconst_2       
        //   325: swap           
        //   326: aastore        
        //   327: dup_x1         
        //   328: swap           
        //   329: iconst_1       
        //   330: swap           
        //   331: aastore        
        //   332: dup_x1         
        //   333: swap           
        //   334: iconst_0       
        //   335: swap           
        //   336: aastore        
        //   337: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //   340: iconst_1       
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: ireturn        
        //   349: aload           4
        //   351: iconst_0       
        //   352: aaload         
        //   353: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //   356: astore          121
        //   358: aload           121
        //   360: bipush          60
        //   362: aaload         
        //   363: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   366: aload           27
        //   368: ifnull          5065
        //   371: ifeq            5048
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: aload_1        
        //   382: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //   385: bipush          56
        //   387: aaload         
        //   388: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //   393: aload           27
        //   395: ifnull          5047
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: ifeq            5006
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: new             Ljava/util/HashMap;
        //   418: dup            
        //   419: invokespecial   java/util/HashMap.<init>:()V
        //   422: astore          29
        //   424: new             Ljava/util/HashMap;
        //   427: dup            
        //   428: invokespecial   java/util/HashMap.<init>:()V
        //   431: astore          30
        //   433: new             Ljava/util/HashMap;
        //   436: dup            
        //   437: invokespecial   java/util/HashMap.<init>:()V
        //   440: astore          31
        //   442: new             Ljava/util/HashMap;
        //   445: dup            
        //   446: invokespecial   java/util/HashMap.<init>:()V
        //   449: astore          32
        //   451: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   454: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   457: iconst_0       
        //   458: anewarray       Ljava/lang/Object;
        //   461: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_w:([Ljava/lang/Object;)Ljava/util/Collection;
        //   464: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   469: astore          33
        //   471: aload           33
        //   473: invokeinterface java/util/Iterator.hasNext:()Z
        //   478: ifeq            630
        //   481: aload           33
        //   483: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   488: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //   491: astore          34
        //   493: aload           29
        //   495: aload           34
        //   497: iconst_0       
        //   498: anewarray       Ljava/lang/Object;
        //   501: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   504: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   509: aload           34
        //   511: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        //   514: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   517: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   522: pop            
        //   523: aload           30
        //   525: aload           34
        //   527: iconst_0       
        //   528: anewarray       Ljava/lang/Object;
        //   531: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   534: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   539: aload           34
        //   541: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        //   544: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   547: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   552: pop            
        //   553: aload           31
        //   555: aload           34
        //   557: iconst_0       
        //   558: anewarray       Ljava/lang/Object;
        //   561: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   564: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   569: aload           34
        //   571: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getMovementViolations:()I
        //   574: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   577: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   582: pop            
        //   583: aload           32
        //   585: aload           34
        //   587: iconst_0       
        //   588: anewarray       Ljava/lang/Object;
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   594: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   599: aload           34
        //   601: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getPlayerViolations:()I
        //   604: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   607: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   612: pop            
        //   613: aload           27
        //   615: ifnull          14825
        //   618: aload           27
        //   620: ifnonnull       471
        //   623: goto            630
        //   626: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: aload           29
        //   632: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   637: invokeinterface java/util/Set.stream:()Ljava/util/stream/Stream;
        //   642: invokestatic    java/util/Map$Entry.comparingByValue:()Ljava/util/Comparator;
        //   645: invokestatic    java/util/Collections.reverseOrder:(Ljava/util/Comparator;)Ljava/util/Comparator;
        //   648: invokeinterface java/util/stream/Stream.sorted:(Ljava/util/Comparator;)Ljava/util/stream/Stream;
        //   653: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/Function;
        //   658: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/Function;
        //   663: invokedynamic   BootstrapMethod #4, apply:()Ljava/util/function/BinaryOperator;
        //   668: invokedynamic   BootstrapMethod #5, get:()Ljava/util/function/Supplier;
        //   673: invokestatic    java/util/stream/Collectors.toMap:(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Ljava/util/stream/Collector;
        //   676: invokeinterface java/util/stream/Stream.collect:(Ljava/util/stream/Collector;)Ljava/lang/Object;
        //   681: checkcast       Ljava/util/Map;
        //   684: astore          33
        //   686: aload           30
        //   688: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   693: invokeinterface java/util/Set.stream:()Ljava/util/stream/Stream;
        //   698: invokestatic    java/util/Map$Entry.comparingByValue:()Ljava/util/Comparator;
        //   701: invokestatic    java/util/Collections.reverseOrder:(Ljava/util/Comparator;)Ljava/util/Comparator;
        //   704: invokeinterface java/util/stream/Stream.sorted:(Ljava/util/Comparator;)Ljava/util/stream/Stream;
        //   709: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/Function;
        //   714: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/Function;
        //   719: invokedynamic   BootstrapMethod #6, apply:()Ljava/util/function/BinaryOperator;
        //   724: invokedynamic   BootstrapMethod #5, get:()Ljava/util/function/Supplier;
        //   729: invokestatic    java/util/stream/Collectors.toMap:(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Ljava/util/stream/Collector;
        //   732: invokeinterface java/util/stream/Stream.collect:(Ljava/util/stream/Collector;)Ljava/lang/Object;
        //   737: checkcast       Ljava/util/Map;
        //   740: astore          34
        //   742: aload           31
        //   744: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   749: invokeinterface java/util/Set.stream:()Ljava/util/stream/Stream;
        //   754: invokestatic    java/util/Map$Entry.comparingByValue:()Ljava/util/Comparator;
        //   757: invokestatic    java/util/Collections.reverseOrder:(Ljava/util/Comparator;)Ljava/util/Comparator;
        //   760: invokeinterface java/util/stream/Stream.sorted:(Ljava/util/Comparator;)Ljava/util/stream/Stream;
        //   765: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/Function;
        //   770: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/Function;
        //   775: invokedynamic   BootstrapMethod #7, apply:()Ljava/util/function/BinaryOperator;
        //   780: invokedynamic   BootstrapMethod #5, get:()Ljava/util/function/Supplier;
        //   785: invokestatic    java/util/stream/Collectors.toMap:(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Ljava/util/stream/Collector;
        //   788: invokeinterface java/util/stream/Stream.collect:(Ljava/util/stream/Collector;)Ljava/lang/Object;
        //   793: checkcast       Ljava/util/Map;
        //   796: astore          35
        //   798: aload           32
        //   800: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   805: invokeinterface java/util/Set.stream:()Ljava/util/stream/Stream;
        //   810: invokestatic    java/util/Map$Entry.comparingByValue:()Ljava/util/Comparator;
        //   813: invokestatic    java/util/Collections.reverseOrder:(Ljava/util/Comparator;)Ljava/util/Comparator;
        //   816: invokeinterface java/util/stream/Stream.sorted:(Ljava/util/Comparator;)Ljava/util/stream/Stream;
        //   821: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/Function;
        //   826: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/Function;
        //   831: invokedynamic   BootstrapMethod #8, apply:()Ljava/util/function/BinaryOperator;
        //   836: invokedynamic   BootstrapMethod #5, get:()Ljava/util/function/Supplier;
        //   841: invokestatic    java/util/stream/Collectors.toMap:(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Ljava/util/stream/Collector;
        //   844: invokeinterface java/util/stream/Stream.collect:(Ljava/util/stream/Collector;)Ljava/lang/Object;
        //   849: checkcast       Ljava/util/Map;
        //   852: astore          36
        //   854: aload           33
        //   856: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   861: invokeinterface java/util/Set.toArray:()[Ljava/lang/Object;
        //   866: astore          37
        //   868: aload           34
        //   870: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   875: invokeinterface java/util/Set.toArray:()[Ljava/lang/Object;
        //   880: astore          38
        //   882: aload           35
        //   884: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   889: invokeinterface java/util/Set.toArray:()[Ljava/lang/Object;
        //   894: astore          39
        //   896: aload           36
        //   898: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        //   903: invokeinterface java/util/Set.toArray:()[Ljava/lang/Object;
        //   908: astore          40
        //   910: aconst_null    
        //   911: astore          41
        //   913: aload           37
        //   915: aload           27
        //   917: ifnull          942
        //   920: arraylength    
        //   921: ifle            1002
        //   924: goto            931
        //   927: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   930: athrow         
        //   931: aload           37
        //   933: iconst_0       
        //   934: aaload         
        //   935: goto            942
        //   938: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   941: athrow         
        //   942: aload           27
        //   944: ifnull          968
        //   947: ifnull          1002
        //   950: goto            957
        //   953: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   956: athrow         
        //   957: aload           37
        //   959: iconst_0       
        //   960: aaload         
        //   961: goto            968
        //   964: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   967: athrow         
        //   968: aload           27
        //   970: ifnull          997
        //   973: instanceof      Ljava/util/UUID;
        //   976: ifeq            1002
        //   979: goto            986
        //   982: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   985: athrow         
        //   986: aload           37
        //   988: iconst_0       
        //   989: aaload         
        //   990: goto            997
        //   993: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   996: athrow         
        //   997: checkcast       Ljava/util/UUID;
        //  1000: astore          41
        //  1002: aconst_null    
        //  1003: astore          42
        //  1005: aload           37
        //  1007: aload           27
        //  1009: ifnull          1035
        //  1012: arraylength    
        //  1013: iconst_1       
        //  1014: if_icmple       1095
        //  1017: goto            1024
        //  1020: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1023: athrow         
        //  1024: aload           37
        //  1026: iconst_1       
        //  1027: aaload         
        //  1028: goto            1035
        //  1031: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1034: athrow         
        //  1035: aload           27
        //  1037: ifnull          1061
        //  1040: ifnull          1095
        //  1043: goto            1050
        //  1046: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1049: athrow         
        //  1050: aload           37
        //  1052: iconst_1       
        //  1053: aaload         
        //  1054: goto            1061
        //  1057: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1060: athrow         
        //  1061: aload           27
        //  1063: ifnull          1090
        //  1066: instanceof      Ljava/util/UUID;
        //  1069: ifeq            1095
        //  1072: goto            1079
        //  1075: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1078: athrow         
        //  1079: aload           37
        //  1081: iconst_1       
        //  1082: aaload         
        //  1083: goto            1090
        //  1086: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1089: athrow         
        //  1090: checkcast       Ljava/util/UUID;
        //  1093: astore          42
        //  1095: aconst_null    
        //  1096: astore          43
        //  1098: aload           37
        //  1100: aload           27
        //  1102: ifnull          1128
        //  1105: arraylength    
        //  1106: iconst_2       
        //  1107: if_icmple       1188
        //  1110: goto            1117
        //  1113: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1116: athrow         
        //  1117: aload           37
        //  1119: iconst_2       
        //  1120: aaload         
        //  1121: goto            1128
        //  1124: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1127: athrow         
        //  1128: aload           27
        //  1130: ifnull          1154
        //  1133: ifnull          1188
        //  1136: goto            1143
        //  1139: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1142: athrow         
        //  1143: aload           37
        //  1145: iconst_2       
        //  1146: aaload         
        //  1147: goto            1154
        //  1150: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1153: athrow         
        //  1154: aload           27
        //  1156: ifnull          1183
        //  1159: instanceof      Ljava/util/UUID;
        //  1162: ifeq            1188
        //  1165: goto            1172
        //  1168: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1171: athrow         
        //  1172: aload           37
        //  1174: iconst_2       
        //  1175: aaload         
        //  1176: goto            1183
        //  1179: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1182: athrow         
        //  1183: checkcast       Ljava/util/UUID;
        //  1186: astore          43
        //  1188: aconst_null    
        //  1189: astore          44
        //  1191: aload           37
        //  1193: aload           27
        //  1195: ifnull          1221
        //  1198: arraylength    
        //  1199: iconst_3       
        //  1200: if_icmple       1281
        //  1203: goto            1210
        //  1206: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1209: athrow         
        //  1210: aload           37
        //  1212: iconst_3       
        //  1213: aaload         
        //  1214: goto            1221
        //  1217: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1220: athrow         
        //  1221: aload           27
        //  1223: ifnull          1247
        //  1226: ifnull          1281
        //  1229: goto            1236
        //  1232: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1235: athrow         
        //  1236: aload           37
        //  1238: iconst_3       
        //  1239: aaload         
        //  1240: goto            1247
        //  1243: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1246: athrow         
        //  1247: aload           27
        //  1249: ifnull          1276
        //  1252: instanceof      Ljava/util/UUID;
        //  1255: ifeq            1281
        //  1258: goto            1265
        //  1261: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1264: athrow         
        //  1265: aload           37
        //  1267: iconst_3       
        //  1268: aaload         
        //  1269: goto            1276
        //  1272: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1275: athrow         
        //  1276: checkcast       Ljava/util/UUID;
        //  1279: astore          44
        //  1281: aconst_null    
        //  1282: astore          45
        //  1284: aload           37
        //  1286: aload           27
        //  1288: ifnull          1314
        //  1291: arraylength    
        //  1292: iconst_4       
        //  1293: if_icmple       1374
        //  1296: goto            1303
        //  1299: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1302: athrow         
        //  1303: aload           37
        //  1305: iconst_4       
        //  1306: aaload         
        //  1307: goto            1314
        //  1310: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1313: athrow         
        //  1314: aload           27
        //  1316: ifnull          1340
        //  1319: ifnull          1374
        //  1322: goto            1329
        //  1325: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1328: athrow         
        //  1329: aload           37
        //  1331: iconst_4       
        //  1332: aaload         
        //  1333: goto            1340
        //  1336: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1339: athrow         
        //  1340: aload           27
        //  1342: ifnull          1369
        //  1345: instanceof      Ljava/util/UUID;
        //  1348: ifeq            1374
        //  1351: goto            1358
        //  1354: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1357: athrow         
        //  1358: aload           37
        //  1360: iconst_4       
        //  1361: aaload         
        //  1362: goto            1369
        //  1365: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1368: athrow         
        //  1369: checkcast       Ljava/util/UUID;
        //  1372: astore          45
        //  1374: aconst_null    
        //  1375: astore          46
        //  1377: aload           41
        //  1379: aload           27
        //  1381: ifnull          1396
        //  1384: ifnull          1401
        //  1387: goto            1394
        //  1390: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1393: athrow         
        //  1394: aload           41
        //  1396: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1399: astore          46
        //  1401: aconst_null    
        //  1402: astore          47
        //  1404: aload           42
        //  1406: aload           27
        //  1408: ifnull          1423
        //  1411: ifnull          1428
        //  1414: goto            1421
        //  1417: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1420: athrow         
        //  1421: aload           42
        //  1423: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1426: astore          47
        //  1428: aconst_null    
        //  1429: astore          48
        //  1431: aload           43
        //  1433: aload           27
        //  1435: ifnull          1450
        //  1438: ifnull          1455
        //  1441: goto            1448
        //  1444: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1447: athrow         
        //  1448: aload           43
        //  1450: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1453: astore          48
        //  1455: aconst_null    
        //  1456: astore          49
        //  1458: aload           44
        //  1460: aload           27
        //  1462: ifnull          1477
        //  1465: ifnull          1482
        //  1468: goto            1475
        //  1471: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1474: athrow         
        //  1475: aload           44
        //  1477: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1480: astore          49
        //  1482: aconst_null    
        //  1483: astore          50
        //  1485: aload           45
        //  1487: aload           27
        //  1489: ifnull          1504
        //  1492: ifnull          1509
        //  1495: goto            1502
        //  1498: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1501: athrow         
        //  1502: aload           45
        //  1504: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1507: astore          50
        //  1509: aconst_null    
        //  1510: astore          51
        //  1512: aload           38
        //  1514: aload           27
        //  1516: ifnull          1541
        //  1519: arraylength    
        //  1520: ifle            1601
        //  1523: goto            1530
        //  1526: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1529: athrow         
        //  1530: aload           38
        //  1532: iconst_0       
        //  1533: aaload         
        //  1534: goto            1541
        //  1537: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1540: athrow         
        //  1541: aload           27
        //  1543: ifnull          1567
        //  1546: ifnull          1601
        //  1549: goto            1556
        //  1552: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1555: athrow         
        //  1556: aload           38
        //  1558: iconst_0       
        //  1559: aaload         
        //  1560: goto            1567
        //  1563: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1566: athrow         
        //  1567: aload           27
        //  1569: ifnull          1596
        //  1572: instanceof      Ljava/util/UUID;
        //  1575: ifeq            1601
        //  1578: goto            1585
        //  1581: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1584: athrow         
        //  1585: aload           38
        //  1587: iconst_0       
        //  1588: aaload         
        //  1589: goto            1596
        //  1592: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1595: athrow         
        //  1596: checkcast       Ljava/util/UUID;
        //  1599: astore          51
        //  1601: aconst_null    
        //  1602: astore          52
        //  1604: aload           38
        //  1606: aload           27
        //  1608: ifnull          1634
        //  1611: arraylength    
        //  1612: iconst_1       
        //  1613: if_icmple       1694
        //  1616: goto            1623
        //  1619: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1622: athrow         
        //  1623: aload           38
        //  1625: iconst_1       
        //  1626: aaload         
        //  1627: goto            1634
        //  1630: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1633: athrow         
        //  1634: aload           27
        //  1636: ifnull          1660
        //  1639: ifnull          1694
        //  1642: goto            1649
        //  1645: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1648: athrow         
        //  1649: aload           38
        //  1651: iconst_1       
        //  1652: aaload         
        //  1653: goto            1660
        //  1656: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1659: athrow         
        //  1660: aload           27
        //  1662: ifnull          1689
        //  1665: instanceof      Ljava/util/UUID;
        //  1668: ifeq            1694
        //  1671: goto            1678
        //  1674: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1677: athrow         
        //  1678: aload           38
        //  1680: iconst_1       
        //  1681: aaload         
        //  1682: goto            1689
        //  1685: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1688: athrow         
        //  1689: checkcast       Ljava/util/UUID;
        //  1692: astore          52
        //  1694: aconst_null    
        //  1695: astore          53
        //  1697: aload           38
        //  1699: aload           27
        //  1701: ifnull          1727
        //  1704: arraylength    
        //  1705: iconst_2       
        //  1706: if_icmple       1787
        //  1709: goto            1716
        //  1712: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1715: athrow         
        //  1716: aload           38
        //  1718: iconst_2       
        //  1719: aaload         
        //  1720: goto            1727
        //  1723: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1726: athrow         
        //  1727: aload           27
        //  1729: ifnull          1753
        //  1732: ifnull          1787
        //  1735: goto            1742
        //  1738: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1741: athrow         
        //  1742: aload           38
        //  1744: iconst_2       
        //  1745: aaload         
        //  1746: goto            1753
        //  1749: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1752: athrow         
        //  1753: aload           27
        //  1755: ifnull          1782
        //  1758: instanceof      Ljava/util/UUID;
        //  1761: ifeq            1787
        //  1764: goto            1771
        //  1767: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1770: athrow         
        //  1771: aload           38
        //  1773: iconst_2       
        //  1774: aaload         
        //  1775: goto            1782
        //  1778: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1781: athrow         
        //  1782: checkcast       Ljava/util/UUID;
        //  1785: astore          53
        //  1787: aconst_null    
        //  1788: astore          54
        //  1790: aload           38
        //  1792: aload           27
        //  1794: ifnull          1820
        //  1797: arraylength    
        //  1798: iconst_3       
        //  1799: if_icmple       1880
        //  1802: goto            1809
        //  1805: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1808: athrow         
        //  1809: aload           38
        //  1811: iconst_3       
        //  1812: aaload         
        //  1813: goto            1820
        //  1816: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1819: athrow         
        //  1820: aload           27
        //  1822: ifnull          1846
        //  1825: ifnull          1880
        //  1828: goto            1835
        //  1831: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1834: athrow         
        //  1835: aload           38
        //  1837: iconst_3       
        //  1838: aaload         
        //  1839: goto            1846
        //  1842: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1845: athrow         
        //  1846: aload           27
        //  1848: ifnull          1875
        //  1851: instanceof      Ljava/util/UUID;
        //  1854: ifeq            1880
        //  1857: goto            1864
        //  1860: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1863: athrow         
        //  1864: aload           38
        //  1866: iconst_3       
        //  1867: aaload         
        //  1868: goto            1875
        //  1871: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1874: athrow         
        //  1875: checkcast       Ljava/util/UUID;
        //  1878: astore          54
        //  1880: aconst_null    
        //  1881: astore          55
        //  1883: aload           38
        //  1885: aload           27
        //  1887: ifnull          1913
        //  1890: arraylength    
        //  1891: iconst_4       
        //  1892: if_icmple       1973
        //  1895: goto            1902
        //  1898: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1901: athrow         
        //  1902: aload           38
        //  1904: iconst_4       
        //  1905: aaload         
        //  1906: goto            1913
        //  1909: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1912: athrow         
        //  1913: aload           27
        //  1915: ifnull          1939
        //  1918: ifnull          1973
        //  1921: goto            1928
        //  1924: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1927: athrow         
        //  1928: aload           38
        //  1930: iconst_4       
        //  1931: aaload         
        //  1932: goto            1939
        //  1935: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1938: athrow         
        //  1939: aload           27
        //  1941: ifnull          1968
        //  1944: instanceof      Ljava/util/UUID;
        //  1947: ifeq            1973
        //  1950: goto            1957
        //  1953: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1956: athrow         
        //  1957: aload           38
        //  1959: iconst_4       
        //  1960: aaload         
        //  1961: goto            1968
        //  1964: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1967: athrow         
        //  1968: checkcast       Ljava/util/UUID;
        //  1971: astore          55
        //  1973: aconst_null    
        //  1974: astore          56
        //  1976: aload           51
        //  1978: aload           27
        //  1980: ifnull          1995
        //  1983: ifnull          2000
        //  1986: goto            1993
        //  1989: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1992: athrow         
        //  1993: aload           51
        //  1995: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  1998: astore          56
        //  2000: aconst_null    
        //  2001: astore          57
        //  2003: aload           52
        //  2005: aload           27
        //  2007: ifnull          2022
        //  2010: ifnull          2027
        //  2013: goto            2020
        //  2016: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2019: athrow         
        //  2020: aload           52
        //  2022: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2025: astore          57
        //  2027: aconst_null    
        //  2028: astore          58
        //  2030: aload           53
        //  2032: aload           27
        //  2034: ifnull          2049
        //  2037: ifnull          2054
        //  2040: goto            2047
        //  2043: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2046: athrow         
        //  2047: aload           53
        //  2049: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2052: astore          58
        //  2054: aconst_null    
        //  2055: astore          59
        //  2057: aload           54
        //  2059: aload           27
        //  2061: ifnull          2076
        //  2064: ifnull          2081
        //  2067: goto            2074
        //  2070: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2073: athrow         
        //  2074: aload           54
        //  2076: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2079: astore          59
        //  2081: aconst_null    
        //  2082: astore          60
        //  2084: aload           55
        //  2086: aload           27
        //  2088: ifnull          2103
        //  2091: ifnull          2108
        //  2094: goto            2101
        //  2097: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2100: athrow         
        //  2101: aload           55
        //  2103: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2106: astore          60
        //  2108: aconst_null    
        //  2109: astore          61
        //  2111: aload           39
        //  2113: aload           27
        //  2115: ifnull          2140
        //  2118: arraylength    
        //  2119: ifle            2200
        //  2122: goto            2129
        //  2125: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2128: athrow         
        //  2129: aload           39
        //  2131: iconst_0       
        //  2132: aaload         
        //  2133: goto            2140
        //  2136: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2139: athrow         
        //  2140: aload           27
        //  2142: ifnull          2166
        //  2145: ifnull          2200
        //  2148: goto            2155
        //  2151: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2154: athrow         
        //  2155: aload           39
        //  2157: iconst_0       
        //  2158: aaload         
        //  2159: goto            2166
        //  2162: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2165: athrow         
        //  2166: aload           27
        //  2168: ifnull          2195
        //  2171: instanceof      Ljava/util/UUID;
        //  2174: ifeq            2200
        //  2177: goto            2184
        //  2180: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2183: athrow         
        //  2184: aload           39
        //  2186: iconst_0       
        //  2187: aaload         
        //  2188: goto            2195
        //  2191: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2194: athrow         
        //  2195: checkcast       Ljava/util/UUID;
        //  2198: astore          61
        //  2200: aconst_null    
        //  2201: astore          62
        //  2203: aload           39
        //  2205: aload           27
        //  2207: ifnull          2233
        //  2210: arraylength    
        //  2211: iconst_1       
        //  2212: if_icmple       2293
        //  2215: goto            2222
        //  2218: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2221: athrow         
        //  2222: aload           39
        //  2224: iconst_1       
        //  2225: aaload         
        //  2226: goto            2233
        //  2229: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2232: athrow         
        //  2233: aload           27
        //  2235: ifnull          2259
        //  2238: ifnull          2293
        //  2241: goto            2248
        //  2244: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2247: athrow         
        //  2248: aload           39
        //  2250: iconst_1       
        //  2251: aaload         
        //  2252: goto            2259
        //  2255: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2258: athrow         
        //  2259: aload           27
        //  2261: ifnull          2288
        //  2264: instanceof      Ljava/util/UUID;
        //  2267: ifeq            2293
        //  2270: goto            2277
        //  2273: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2276: athrow         
        //  2277: aload           39
        //  2279: iconst_1       
        //  2280: aaload         
        //  2281: goto            2288
        //  2284: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2287: athrow         
        //  2288: checkcast       Ljava/util/UUID;
        //  2291: astore          62
        //  2293: aconst_null    
        //  2294: astore          63
        //  2296: aload           39
        //  2298: aload           27
        //  2300: ifnull          2326
        //  2303: arraylength    
        //  2304: iconst_2       
        //  2305: if_icmple       2386
        //  2308: goto            2315
        //  2311: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2314: athrow         
        //  2315: aload           39
        //  2317: iconst_2       
        //  2318: aaload         
        //  2319: goto            2326
        //  2322: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2325: athrow         
        //  2326: aload           27
        //  2328: ifnull          2352
        //  2331: ifnull          2386
        //  2334: goto            2341
        //  2337: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2340: athrow         
        //  2341: aload           39
        //  2343: iconst_2       
        //  2344: aaload         
        //  2345: goto            2352
        //  2348: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2351: athrow         
        //  2352: aload           27
        //  2354: ifnull          2381
        //  2357: instanceof      Ljava/util/UUID;
        //  2360: ifeq            2386
        //  2363: goto            2370
        //  2366: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2369: athrow         
        //  2370: aload           39
        //  2372: iconst_2       
        //  2373: aaload         
        //  2374: goto            2381
        //  2377: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2380: athrow         
        //  2381: checkcast       Ljava/util/UUID;
        //  2384: astore          63
        //  2386: aconst_null    
        //  2387: astore          64
        //  2389: aload           39
        //  2391: aload           27
        //  2393: ifnull          2419
        //  2396: arraylength    
        //  2397: iconst_3       
        //  2398: if_icmple       2479
        //  2401: goto            2408
        //  2404: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2407: athrow         
        //  2408: aload           39
        //  2410: iconst_3       
        //  2411: aaload         
        //  2412: goto            2419
        //  2415: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2418: athrow         
        //  2419: aload           27
        //  2421: ifnull          2445
        //  2424: ifnull          2479
        //  2427: goto            2434
        //  2430: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2433: athrow         
        //  2434: aload           39
        //  2436: iconst_3       
        //  2437: aaload         
        //  2438: goto            2445
        //  2441: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2444: athrow         
        //  2445: aload           27
        //  2447: ifnull          2474
        //  2450: instanceof      Ljava/util/UUID;
        //  2453: ifeq            2479
        //  2456: goto            2463
        //  2459: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2462: athrow         
        //  2463: aload           39
        //  2465: iconst_3       
        //  2466: aaload         
        //  2467: goto            2474
        //  2470: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2473: athrow         
        //  2474: checkcast       Ljava/util/UUID;
        //  2477: astore          64
        //  2479: aconst_null    
        //  2480: astore          65
        //  2482: aload           39
        //  2484: aload           27
        //  2486: ifnull          2512
        //  2489: arraylength    
        //  2490: iconst_4       
        //  2491: if_icmple       2572
        //  2494: goto            2501
        //  2497: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2500: athrow         
        //  2501: aload           39
        //  2503: iconst_4       
        //  2504: aaload         
        //  2505: goto            2512
        //  2508: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2511: athrow         
        //  2512: aload           27
        //  2514: ifnull          2538
        //  2517: ifnull          2572
        //  2520: goto            2527
        //  2523: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2526: athrow         
        //  2527: aload           39
        //  2529: iconst_4       
        //  2530: aaload         
        //  2531: goto            2538
        //  2534: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2537: athrow         
        //  2538: aload           27
        //  2540: ifnull          2567
        //  2543: instanceof      Ljava/util/UUID;
        //  2546: ifeq            2572
        //  2549: goto            2556
        //  2552: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2555: athrow         
        //  2556: aload           39
        //  2558: iconst_4       
        //  2559: aaload         
        //  2560: goto            2567
        //  2563: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2566: athrow         
        //  2567: checkcast       Ljava/util/UUID;
        //  2570: astore          65
        //  2572: aconst_null    
        //  2573: astore          66
        //  2575: aload           61
        //  2577: aload           27
        //  2579: ifnull          2594
        //  2582: ifnull          2599
        //  2585: goto            2592
        //  2588: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2591: athrow         
        //  2592: aload           61
        //  2594: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2597: astore          66
        //  2599: aconst_null    
        //  2600: astore          67
        //  2602: aload           62
        //  2604: aload           27
        //  2606: ifnull          2621
        //  2609: ifnull          2626
        //  2612: goto            2619
        //  2615: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2618: athrow         
        //  2619: aload           62
        //  2621: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2624: astore          67
        //  2626: aconst_null    
        //  2627: astore          68
        //  2629: aload           63
        //  2631: aload           27
        //  2633: ifnull          2648
        //  2636: ifnull          2653
        //  2639: goto            2646
        //  2642: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2645: athrow         
        //  2646: aload           63
        //  2648: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2651: astore          68
        //  2653: aconst_null    
        //  2654: astore          69
        //  2656: aload           64
        //  2658: aload           27
        //  2660: ifnull          2675
        //  2663: ifnull          2680
        //  2666: goto            2673
        //  2669: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2672: athrow         
        //  2673: aload           64
        //  2675: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2678: astore          69
        //  2680: aconst_null    
        //  2681: astore          70
        //  2683: aload           65
        //  2685: aload           27
        //  2687: ifnull          2702
        //  2690: ifnull          2707
        //  2693: goto            2700
        //  2696: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2699: athrow         
        //  2700: aload           65
        //  2702: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  2705: astore          70
        //  2707: aconst_null    
        //  2708: astore          71
        //  2710: aload           40
        //  2712: aload           27
        //  2714: ifnull          2739
        //  2717: arraylength    
        //  2718: ifle            2799
        //  2721: goto            2728
        //  2724: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2727: athrow         
        //  2728: aload           40
        //  2730: iconst_0       
        //  2731: aaload         
        //  2732: goto            2739
        //  2735: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2738: athrow         
        //  2739: aload           27
        //  2741: ifnull          2765
        //  2744: ifnull          2799
        //  2747: goto            2754
        //  2750: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2753: athrow         
        //  2754: aload           40
        //  2756: iconst_0       
        //  2757: aaload         
        //  2758: goto            2765
        //  2761: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2764: athrow         
        //  2765: aload           27
        //  2767: ifnull          2794
        //  2770: instanceof      Ljava/util/UUID;
        //  2773: ifeq            2799
        //  2776: goto            2783
        //  2779: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2782: athrow         
        //  2783: aload           40
        //  2785: iconst_0       
        //  2786: aaload         
        //  2787: goto            2794
        //  2790: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2793: athrow         
        //  2794: checkcast       Ljava/util/UUID;
        //  2797: astore          71
        //  2799: aconst_null    
        //  2800: astore          72
        //  2802: aload           40
        //  2804: aload           27
        //  2806: ifnull          2832
        //  2809: arraylength    
        //  2810: iconst_1       
        //  2811: if_icmple       2892
        //  2814: goto            2821
        //  2817: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2820: athrow         
        //  2821: aload           40
        //  2823: iconst_1       
        //  2824: aaload         
        //  2825: goto            2832
        //  2828: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2831: athrow         
        //  2832: aload           27
        //  2834: ifnull          2858
        //  2837: ifnull          2892
        //  2840: goto            2847
        //  2843: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2846: athrow         
        //  2847: aload           40
        //  2849: iconst_1       
        //  2850: aaload         
        //  2851: goto            2858
        //  2854: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2857: athrow         
        //  2858: aload           27
        //  2860: ifnull          2887
        //  2863: instanceof      Ljava/util/UUID;
        //  2866: ifeq            2892
        //  2869: goto            2876
        //  2872: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2875: athrow         
        //  2876: aload           40
        //  2878: iconst_1       
        //  2879: aaload         
        //  2880: goto            2887
        //  2883: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2886: athrow         
        //  2887: checkcast       Ljava/util/UUID;
        //  2890: astore          72
        //  2892: aconst_null    
        //  2893: astore          73
        //  2895: aload           40
        //  2897: aload           27
        //  2899: ifnull          2925
        //  2902: arraylength    
        //  2903: iconst_2       
        //  2904: if_icmple       2985
        //  2907: goto            2914
        //  2910: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2913: athrow         
        //  2914: aload           40
        //  2916: iconst_2       
        //  2917: aaload         
        //  2918: goto            2925
        //  2921: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2924: athrow         
        //  2925: aload           27
        //  2927: ifnull          2951
        //  2930: ifnull          2985
        //  2933: goto            2940
        //  2936: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2939: athrow         
        //  2940: aload           40
        //  2942: iconst_2       
        //  2943: aaload         
        //  2944: goto            2951
        //  2947: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2950: athrow         
        //  2951: aload           27
        //  2953: ifnull          2980
        //  2956: instanceof      Ljava/util/UUID;
        //  2959: ifeq            2985
        //  2962: goto            2969
        //  2965: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2968: athrow         
        //  2969: aload           40
        //  2971: iconst_2       
        //  2972: aaload         
        //  2973: goto            2980
        //  2976: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2979: athrow         
        //  2980: checkcast       Ljava/util/UUID;
        //  2983: astore          73
        //  2985: aconst_null    
        //  2986: astore          74
        //  2988: aload           40
        //  2990: aload           27
        //  2992: ifnull          3018
        //  2995: arraylength    
        //  2996: iconst_3       
        //  2997: if_icmple       3078
        //  3000: goto            3007
        //  3003: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3006: athrow         
        //  3007: aload           40
        //  3009: iconst_3       
        //  3010: aaload         
        //  3011: goto            3018
        //  3014: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3017: athrow         
        //  3018: aload           27
        //  3020: ifnull          3044
        //  3023: ifnull          3078
        //  3026: goto            3033
        //  3029: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3032: athrow         
        //  3033: aload           40
        //  3035: iconst_3       
        //  3036: aaload         
        //  3037: goto            3044
        //  3040: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3043: athrow         
        //  3044: aload           27
        //  3046: ifnull          3073
        //  3049: instanceof      Ljava/util/UUID;
        //  3052: ifeq            3078
        //  3055: goto            3062
        //  3058: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3061: athrow         
        //  3062: aload           40
        //  3064: iconst_3       
        //  3065: aaload         
        //  3066: goto            3073
        //  3069: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3072: athrow         
        //  3073: checkcast       Ljava/util/UUID;
        //  3076: astore          74
        //  3078: aconst_null    
        //  3079: astore          75
        //  3081: aload           40
        //  3083: aload           27
        //  3085: ifnull          3111
        //  3088: arraylength    
        //  3089: iconst_4       
        //  3090: if_icmple       3171
        //  3093: goto            3100
        //  3096: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3099: athrow         
        //  3100: aload           40
        //  3102: iconst_4       
        //  3103: aaload         
        //  3104: goto            3111
        //  3107: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3110: athrow         
        //  3111: aload           27
        //  3113: ifnull          3137
        //  3116: ifnull          3171
        //  3119: goto            3126
        //  3122: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3125: athrow         
        //  3126: aload           40
        //  3128: iconst_4       
        //  3129: aaload         
        //  3130: goto            3137
        //  3133: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3136: athrow         
        //  3137: aload           27
        //  3139: ifnull          3166
        //  3142: instanceof      Ljava/util/UUID;
        //  3145: ifeq            3171
        //  3148: goto            3155
        //  3151: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3154: athrow         
        //  3155: aload           40
        //  3157: iconst_4       
        //  3158: aaload         
        //  3159: goto            3166
        //  3162: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3165: athrow         
        //  3166: checkcast       Ljava/util/UUID;
        //  3169: astore          75
        //  3171: aconst_null    
        //  3172: astore          76
        //  3174: aload           71
        //  3176: aload           27
        //  3178: ifnull          3193
        //  3181: ifnull          3198
        //  3184: goto            3191
        //  3187: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3190: athrow         
        //  3191: aload           71
        //  3193: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  3196: astore          76
        //  3198: aconst_null    
        //  3199: astore          77
        //  3201: aload           72
        //  3203: aload           27
        //  3205: ifnull          3220
        //  3208: ifnull          3225
        //  3211: goto            3218
        //  3214: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3217: athrow         
        //  3218: aload           72
        //  3220: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  3223: astore          77
        //  3225: aconst_null    
        //  3226: astore          78
        //  3228: aload           73
        //  3230: aload           27
        //  3232: ifnull          3247
        //  3235: ifnull          3252
        //  3238: goto            3245
        //  3241: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3244: athrow         
        //  3245: aload           73
        //  3247: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  3250: astore          78
        //  3252: aconst_null    
        //  3253: astore          79
        //  3255: aload           74
        //  3257: aload           27
        //  3259: ifnull          3274
        //  3262: ifnull          3279
        //  3265: goto            3272
        //  3268: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3271: athrow         
        //  3272: aload           74
        //  3274: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  3277: astore          79
        //  3279: aconst_null    
        //  3280: astore          80
        //  3282: aload           75
        //  3284: aload           27
        //  3286: ifnull          3301
        //  3289: ifnull          3306
        //  3292: goto            3299
        //  3295: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3298: athrow         
        //  3299: aload           75
        //  3301: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/util/UUID;)Lorg/bukkit/entity/Player;
        //  3304: astore          80
        //  3306: aload           46
        //  3308: aload           27
        //  3310: ifnull          3335
        //  3313: ifnonnull       3333
        //  3316: goto            3323
        //  3319: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3322: athrow         
        //  3323: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3326: goto            3340
        //  3329: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3332: athrow         
        //  3333: aload           46
        //  3335: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3340: astore          81
        //  3342: aload           47
        //  3344: aload           27
        //  3346: ifnull          3371
        //  3349: ifnonnull       3369
        //  3352: goto            3359
        //  3355: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3358: athrow         
        //  3359: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3362: goto            3376
        //  3365: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3368: athrow         
        //  3369: aload           47
        //  3371: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3376: astore          82
        //  3378: aload           48
        //  3380: aload           27
        //  3382: ifnull          3407
        //  3385: ifnonnull       3405
        //  3388: goto            3395
        //  3391: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3394: athrow         
        //  3395: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3398: goto            3412
        //  3401: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3404: athrow         
        //  3405: aload           48
        //  3407: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3412: astore          83
        //  3414: aload           49
        //  3416: aload           27
        //  3418: ifnull          3443
        //  3421: ifnonnull       3441
        //  3424: goto            3431
        //  3427: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3430: athrow         
        //  3431: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3434: goto            3448
        //  3437: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3440: athrow         
        //  3441: aload           49
        //  3443: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3448: astore          84
        //  3450: aload           50
        //  3452: aload           27
        //  3454: ifnull          3479
        //  3457: ifnonnull       3477
        //  3460: goto            3467
        //  3463: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3466: athrow         
        //  3467: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3470: goto            3484
        //  3473: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3476: athrow         
        //  3477: aload           50
        //  3479: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3484: astore          85
        //  3486: aload           41
        //  3488: aload           27
        //  3490: ifnull          3522
        //  3493: ifnonnull       3513
        //  3496: goto            3503
        //  3499: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3502: athrow         
        //  3503: ldc_w           "0"
        //  3506: goto            3528
        //  3509: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3512: athrow         
        //  3513: aload           33
        //  3515: aload           41
        //  3517: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3522: checkcast       Ljava/lang/Integer;
        //  3525: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3528: astore          86
        //  3530: aload           42
        //  3532: aload           27
        //  3534: ifnull          3566
        //  3537: ifnonnull       3557
        //  3540: goto            3547
        //  3543: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3546: athrow         
        //  3547: ldc_w           "0"
        //  3550: goto            3572
        //  3553: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3556: athrow         
        //  3557: aload           33
        //  3559: aload           42
        //  3561: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3566: checkcast       Ljava/lang/Integer;
        //  3569: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3572: astore          87
        //  3574: aload           43
        //  3576: aload           27
        //  3578: ifnull          3610
        //  3581: ifnonnull       3601
        //  3584: goto            3591
        //  3587: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3590: athrow         
        //  3591: ldc_w           "0"
        //  3594: goto            3616
        //  3597: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3600: athrow         
        //  3601: aload           33
        //  3603: aload           43
        //  3605: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3610: checkcast       Ljava/lang/Integer;
        //  3613: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3616: astore          88
        //  3618: aload           44
        //  3620: aload           27
        //  3622: ifnull          3654
        //  3625: ifnonnull       3645
        //  3628: goto            3635
        //  3631: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3634: athrow         
        //  3635: ldc_w           "0"
        //  3638: goto            3660
        //  3641: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3644: athrow         
        //  3645: aload           33
        //  3647: aload           44
        //  3649: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3654: checkcast       Ljava/lang/Integer;
        //  3657: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3660: astore          89
        //  3662: aload           45
        //  3664: aload           27
        //  3666: ifnull          3698
        //  3669: ifnonnull       3689
        //  3672: goto            3679
        //  3675: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3678: athrow         
        //  3679: ldc_w           "0"
        //  3682: goto            3704
        //  3685: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3688: athrow         
        //  3689: aload           33
        //  3691: aload           45
        //  3693: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3698: checkcast       Ljava/lang/Integer;
        //  3701: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3704: astore          90
        //  3706: aload           56
        //  3708: aload           27
        //  3710: ifnull          3735
        //  3713: ifnonnull       3733
        //  3716: goto            3723
        //  3719: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3722: athrow         
        //  3723: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3726: goto            3740
        //  3729: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3732: athrow         
        //  3733: aload           56
        //  3735: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3740: astore          91
        //  3742: aload           57
        //  3744: aload           27
        //  3746: ifnull          3771
        //  3749: ifnonnull       3769
        //  3752: goto            3759
        //  3755: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3758: athrow         
        //  3759: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3762: goto            3776
        //  3765: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3768: athrow         
        //  3769: aload           57
        //  3771: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3776: astore          92
        //  3778: aload           58
        //  3780: aload           27
        //  3782: ifnull          3807
        //  3785: ifnonnull       3805
        //  3788: goto            3795
        //  3791: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3794: athrow         
        //  3795: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3798: goto            3812
        //  3801: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3804: athrow         
        //  3805: aload           58
        //  3807: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3812: astore          93
        //  3814: aload           59
        //  3816: aload           27
        //  3818: ifnull          3843
        //  3821: ifnonnull       3841
        //  3824: goto            3831
        //  3827: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3830: athrow         
        //  3831: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3834: goto            3848
        //  3837: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3840: athrow         
        //  3841: aload           59
        //  3843: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3848: astore          94
        //  3850: aload           60
        //  3852: aload           27
        //  3854: ifnull          3879
        //  3857: ifnonnull       3877
        //  3860: goto            3867
        //  3863: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3866: athrow         
        //  3867: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  3870: goto            3884
        //  3873: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3876: athrow         
        //  3877: aload           60
        //  3879: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  3884: astore          95
        //  3886: aload           51
        //  3888: aload           27
        //  3890: ifnull          3922
        //  3893: ifnonnull       3913
        //  3896: goto            3903
        //  3899: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3902: athrow         
        //  3903: ldc_w           "0"
        //  3906: goto            3928
        //  3909: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3912: athrow         
        //  3913: aload           34
        //  3915: aload           51
        //  3917: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3922: checkcast       Ljava/lang/Integer;
        //  3925: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3928: astore          96
        //  3930: aload           52
        //  3932: aload           27
        //  3934: ifnull          3966
        //  3937: ifnonnull       3957
        //  3940: goto            3947
        //  3943: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3946: athrow         
        //  3947: ldc_w           "0"
        //  3950: goto            3972
        //  3953: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3956: athrow         
        //  3957: aload           34
        //  3959: aload           52
        //  3961: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  3966: checkcast       Ljava/lang/Integer;
        //  3969: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  3972: astore          97
        //  3974: aload           53
        //  3976: aload           27
        //  3978: ifnull          4010
        //  3981: ifnonnull       4001
        //  3984: goto            3991
        //  3987: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  3990: athrow         
        //  3991: ldc_w           "0"
        //  3994: goto            4016
        //  3997: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4000: athrow         
        //  4001: aload           34
        //  4003: aload           53
        //  4005: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4010: checkcast       Ljava/lang/Integer;
        //  4013: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4016: astore          98
        //  4018: aload           54
        //  4020: aload           27
        //  4022: ifnull          4054
        //  4025: ifnonnull       4045
        //  4028: goto            4035
        //  4031: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4034: athrow         
        //  4035: ldc_w           "0"
        //  4038: goto            4060
        //  4041: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4044: athrow         
        //  4045: aload           34
        //  4047: aload           54
        //  4049: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4054: checkcast       Ljava/lang/Integer;
        //  4057: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4060: astore          99
        //  4062: aload           55
        //  4064: aload           27
        //  4066: ifnull          4098
        //  4069: ifnonnull       4089
        //  4072: goto            4079
        //  4075: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4078: athrow         
        //  4079: ldc_w           "0"
        //  4082: goto            4104
        //  4085: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4088: athrow         
        //  4089: aload           34
        //  4091: aload           55
        //  4093: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4098: checkcast       Ljava/lang/Integer;
        //  4101: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4104: astore          100
        //  4106: aload           66
        //  4108: aload           27
        //  4110: ifnull          4135
        //  4113: ifnonnull       4133
        //  4116: goto            4123
        //  4119: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4122: athrow         
        //  4123: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4126: goto            4140
        //  4129: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4132: athrow         
        //  4133: aload           66
        //  4135: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4140: astore          101
        //  4142: aload           67
        //  4144: aload           27
        //  4146: ifnull          4171
        //  4149: ifnonnull       4169
        //  4152: goto            4159
        //  4155: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4158: athrow         
        //  4159: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4162: goto            4176
        //  4165: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4168: athrow         
        //  4169: aload           67
        //  4171: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4176: astore          102
        //  4178: aload           68
        //  4180: aload           27
        //  4182: ifnull          4207
        //  4185: ifnonnull       4205
        //  4188: goto            4195
        //  4191: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4194: athrow         
        //  4195: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4198: goto            4212
        //  4201: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4204: athrow         
        //  4205: aload           68
        //  4207: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4212: astore          103
        //  4214: aload           69
        //  4216: aload           27
        //  4218: ifnull          4243
        //  4221: ifnonnull       4241
        //  4224: goto            4231
        //  4227: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4230: athrow         
        //  4231: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4234: goto            4248
        //  4237: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4240: athrow         
        //  4241: aload           69
        //  4243: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4248: astore          104
        //  4250: aload           70
        //  4252: aload           27
        //  4254: ifnull          4279
        //  4257: ifnonnull       4277
        //  4260: goto            4267
        //  4263: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4266: athrow         
        //  4267: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4270: goto            4284
        //  4273: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4276: athrow         
        //  4277: aload           70
        //  4279: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4284: astore          105
        //  4286: aload           61
        //  4288: aload           27
        //  4290: ifnull          4322
        //  4293: ifnonnull       4313
        //  4296: goto            4303
        //  4299: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4302: athrow         
        //  4303: ldc_w           "0"
        //  4306: goto            4328
        //  4309: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4312: athrow         
        //  4313: aload           35
        //  4315: aload           61
        //  4317: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4322: checkcast       Ljava/lang/Integer;
        //  4325: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4328: astore          106
        //  4330: aload           62
        //  4332: aload           27
        //  4334: ifnull          4366
        //  4337: ifnonnull       4357
        //  4340: goto            4347
        //  4343: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4346: athrow         
        //  4347: ldc_w           "0"
        //  4350: goto            4372
        //  4353: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4356: athrow         
        //  4357: aload           35
        //  4359: aload           62
        //  4361: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4366: checkcast       Ljava/lang/Integer;
        //  4369: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4372: astore          107
        //  4374: aload           63
        //  4376: aload           27
        //  4378: ifnull          4410
        //  4381: ifnonnull       4401
        //  4384: goto            4391
        //  4387: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4390: athrow         
        //  4391: ldc_w           "0"
        //  4394: goto            4416
        //  4397: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4400: athrow         
        //  4401: aload           35
        //  4403: aload           63
        //  4405: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4410: checkcast       Ljava/lang/Integer;
        //  4413: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4416: astore          108
        //  4418: aload           64
        //  4420: aload           27
        //  4422: ifnull          4454
        //  4425: ifnonnull       4445
        //  4428: goto            4435
        //  4431: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4434: athrow         
        //  4435: ldc_w           "0"
        //  4438: goto            4460
        //  4441: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4444: athrow         
        //  4445: aload           35
        //  4447: aload           64
        //  4449: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4454: checkcast       Ljava/lang/Integer;
        //  4457: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4460: astore          109
        //  4462: aload           65
        //  4464: aload           27
        //  4466: ifnull          4498
        //  4469: ifnonnull       4489
        //  4472: goto            4479
        //  4475: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4478: athrow         
        //  4479: ldc_w           "0"
        //  4482: goto            4504
        //  4485: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4488: athrow         
        //  4489: aload           35
        //  4491: aload           65
        //  4493: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4498: checkcast       Ljava/lang/Integer;
        //  4501: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4504: astore          110
        //  4506: aload           76
        //  4508: aload           27
        //  4510: ifnull          4535
        //  4513: ifnonnull       4533
        //  4516: goto            4523
        //  4519: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4522: athrow         
        //  4523: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4526: goto            4540
        //  4529: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4532: athrow         
        //  4533: aload           76
        //  4535: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4540: astore          111
        //  4542: aload           77
        //  4544: aload           27
        //  4546: ifnull          4571
        //  4549: ifnonnull       4569
        //  4552: goto            4559
        //  4555: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4558: athrow         
        //  4559: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4562: goto            4576
        //  4565: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4568: athrow         
        //  4569: aload           77
        //  4571: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4576: astore          112
        //  4578: aload           78
        //  4580: aload           27
        //  4582: ifnull          4607
        //  4585: ifnonnull       4605
        //  4588: goto            4595
        //  4591: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4594: athrow         
        //  4595: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4598: goto            4612
        //  4601: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4604: athrow         
        //  4605: aload           78
        //  4607: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4612: astore          113
        //  4614: aload           79
        //  4616: aload           27
        //  4618: ifnull          4643
        //  4621: ifnonnull       4641
        //  4624: goto            4631
        //  4627: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4630: athrow         
        //  4631: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4634: goto            4648
        //  4637: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4640: athrow         
        //  4641: aload           79
        //  4643: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4648: astore          114
        //  4650: aload           80
        //  4652: aload           27
        //  4654: ifnull          4679
        //  4657: ifnonnull       4677
        //  4660: goto            4667
        //  4663: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4666: athrow         
        //  4667: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rc:Ljava/lang/String;
        //  4670: goto            4684
        //  4673: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4676: athrow         
        //  4677: aload           80
        //  4679: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  4684: astore          115
        //  4686: aload           71
        //  4688: aload           27
        //  4690: ifnull          4722
        //  4693: ifnonnull       4713
        //  4696: goto            4703
        //  4699: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4702: athrow         
        //  4703: ldc_w           "0"
        //  4706: goto            4728
        //  4709: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4712: athrow         
        //  4713: aload           36
        //  4715: aload           71
        //  4717: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4722: checkcast       Ljava/lang/Integer;
        //  4725: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4728: astore          116
        //  4730: aload           72
        //  4732: aload           27
        //  4734: ifnull          4766
        //  4737: ifnonnull       4757
        //  4740: goto            4747
        //  4743: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4746: athrow         
        //  4747: ldc_w           "0"
        //  4750: goto            4772
        //  4753: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4756: athrow         
        //  4757: aload           36
        //  4759: aload           72
        //  4761: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4766: checkcast       Ljava/lang/Integer;
        //  4769: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4772: astore          117
        //  4774: aload           73
        //  4776: aload           27
        //  4778: ifnull          4810
        //  4781: ifnonnull       4801
        //  4784: goto            4791
        //  4787: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4790: athrow         
        //  4791: ldc_w           "0"
        //  4794: goto            4816
        //  4797: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4800: athrow         
        //  4801: aload           36
        //  4803: aload           73
        //  4805: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4810: checkcast       Ljava/lang/Integer;
        //  4813: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4816: astore          118
        //  4818: aload           74
        //  4820: aload           27
        //  4822: ifnull          4854
        //  4825: ifnonnull       4845
        //  4828: goto            4835
        //  4831: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4834: athrow         
        //  4835: ldc_w           "0"
        //  4838: goto            4860
        //  4841: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4844: athrow         
        //  4845: aload           36
        //  4847: aload           74
        //  4849: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4854: checkcast       Ljava/lang/Integer;
        //  4857: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4860: astore          119
        //  4862: aload           75
        //  4864: aload           27
        //  4866: ifnull          4898
        //  4869: ifnonnull       4889
        //  4872: goto            4879
        //  4875: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4878: athrow         
        //  4879: ldc_w           "0"
        //  4882: goto            4904
        //  4885: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  4888: athrow         
        //  4889: aload           36
        //  4891: aload           75
        //  4893: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  4898: checkcast       Ljava/lang/Integer;
        //  4901: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //  4904: astore          120
        //  4906: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Y:Ljava/util/List;
        //  4909: aload_0        
        //  4910: aload_1        
        //  4911: aload           81
        //  4913: aload           82
        //  4915: aload           83
        //  4917: aload           84
        //  4919: aload           85
        //  4921: aload           86
        //  4923: aload           87
        //  4925: aload           88
        //  4927: aload           89
        //  4929: aload           90
        //  4931: aload           91
        //  4933: aload           92
        //  4935: aload           93
        //  4937: aload           94
        //  4939: aload           95
        //  4941: aload           96
        //  4943: aload           97
        //  4945: aload           98
        //  4947: aload           99
        //  4949: aload           100
        //  4951: aload           101
        //  4953: aload           102
        //  4955: aload           103
        //  4957: aload           104
        //  4959: aload           105
        //  4961: aload           106
        //  4963: aload           107
        //  4965: aload           108
        //  4967: aload           109
        //  4969: aload           110
        //  4971: aload           111
        //  4973: aload           112
        //  4975: aload           113
        //  4977: aload           114
        //  4979: aload           115
        //  4981: aload           116
        //  4983: aload           117
        //  4985: aload           118
        //  4987: aload           119
        //  4989: aload           120
        //  4991: invokedynamic   BootstrapMethod #9, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/function/Consumer;
        //  4996: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  5001: aload           27
        //  5003: ifnonnull       14825
        //  5006: aload_0        
        //  5007: aload_1        
        //  5008: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  5011: lload           15
        //  5013: iconst_3       
        //  5014: anewarray       Ljava/lang/Object;
        //  5017: dup_x2         
        //  5018: dup_x2         
        //  5019: pop            
        //  5020: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5023: iconst_2       
        //  5024: swap           
        //  5025: aastore        
        //  5026: dup_x1         
        //  5027: swap           
        //  5028: iconst_1       
        //  5029: swap           
        //  5030: aastore        
        //  5031: dup_x1         
        //  5032: swap           
        //  5033: iconst_0       
        //  5034: swap           
        //  5035: aastore        
        //  5036: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5039: iconst_1       
        //  5040: goto            5047
        //  5043: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5046: athrow         
        //  5047: ireturn        
        //  5048: aload           4
        //  5050: iconst_0       
        //  5051: aaload         
        //  5052: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5055: astore          121
        //  5057: aload           121
        //  5059: bipush          101
        //  5061: aaload         
        //  5062: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  5065: aload           27
        //  5067: ifnull          5710
        //  5070: ifeq            5693
        //  5073: goto            5080
        //  5076: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5079: athrow         
        //  5080: aload_1        
        //  5081: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5084: sipush          153
        //  5087: aaload         
        //  5088: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  5093: aload           27
        //  5095: ifnull          5692
        //  5098: goto            5105
        //  5101: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5104: athrow         
        //  5105: ifeq            5651
        //  5108: goto            5115
        //  5111: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5114: athrow         
        //  5115: aload           4
        //  5117: aload           27
        //  5119: ifnull          5199
        //  5122: goto            5129
        //  5125: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5128: athrow         
        //  5129: arraylength    
        //  5130: iconst_1       
        //  5131: if_icmpne       5190
        //  5134: goto            5141
        //  5137: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5140: athrow         
        //  5141: aload_0        
        //  5142: aload_1        
        //  5143: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5146: sipush          141
        //  5149: aaload         
        //  5150: lload           15
        //  5152: iconst_3       
        //  5153: anewarray       Ljava/lang/Object;
        //  5156: dup_x2         
        //  5157: dup_x2         
        //  5158: pop            
        //  5159: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5162: iconst_2       
        //  5163: swap           
        //  5164: aastore        
        //  5165: dup_x1         
        //  5166: swap           
        //  5167: iconst_1       
        //  5168: swap           
        //  5169: aastore        
        //  5170: dup_x1         
        //  5171: swap           
        //  5172: iconst_0       
        //  5173: swap           
        //  5174: aastore        
        //  5175: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5178: aload           27
        //  5180: ifnonnull       14825
        //  5183: goto            5190
        //  5186: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5189: athrow         
        //  5190: aload           4
        //  5192: goto            5199
        //  5195: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5198: athrow         
        //  5199: iconst_1       
        //  5200: aaload         
        //  5201: astore          29
        //  5203: aload           29
        //  5205: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  5208: astore          30
        //  5210: aload           27
        //  5212: ifnull          5267
        //  5215: aload           30
        //  5217: ifnonnull       5269
        //  5220: goto            5227
        //  5223: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5226: athrow         
        //  5227: aload_0        
        //  5228: aload_1        
        //  5229: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  5232: lload           15
        //  5234: iconst_3       
        //  5235: anewarray       Ljava/lang/Object;
        //  5238: dup_x2         
        //  5239: dup_x2         
        //  5240: pop            
        //  5241: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5244: iconst_2       
        //  5245: swap           
        //  5246: aastore        
        //  5247: dup_x1         
        //  5248: swap           
        //  5249: iconst_1       
        //  5250: swap           
        //  5251: aastore        
        //  5252: dup_x1         
        //  5253: swap           
        //  5254: iconst_0       
        //  5255: swap           
        //  5256: aastore        
        //  5257: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5260: goto            5267
        //  5263: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5266: athrow         
        //  5267: iconst_1       
        //  5268: ireturn        
        //  5269: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  5272: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //  5275: aload           30
        //  5277: iconst_1       
        //  5278: anewarray       Ljava/lang/Object;
        //  5281: dup_x1         
        //  5282: swap           
        //  5283: iconst_0       
        //  5284: swap           
        //  5285: aastore        
        //  5286: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //  5289: astore          31
        //  5291: aload           27
        //  5293: ifnull          5644
        //  5296: aload           31
        //  5298: ifnull          5604
        //  5301: goto            5308
        //  5304: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5307: athrow         
        //  5308: new             Ljava/util/ArrayList;
        //  5311: dup            
        //  5312: invokespecial   java/util/ArrayList.<init>:()V
        //  5315: astore          32
        //  5317: invokestatic    me/frep/vulcan/spigot/Vulcan_D.values:()[Lme/frep/vulcan/spigot/Vulcan_D;
        //  5320: astore          33
        //  5322: aload           33
        //  5324: arraylength    
        //  5325: istore          34
        //  5327: iconst_0       
        //  5328: istore          35
        //  5330: iload           35
        //  5332: iload           34
        //  5334: if_icmpge       5433
        //  5337: aload           33
        //  5339: iload           35
        //  5341: aaload         
        //  5342: astore          36
        //  5344: aload           27
        //  5346: ifnull          5428
        //  5349: aload           31
        //  5351: iconst_0       
        //  5352: anewarray       Ljava/lang/Object;
        //  5355: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //  5358: lload           21
        //  5360: aload           36
        //  5362: iconst_2       
        //  5363: anewarray       Ljava/lang/Object;
        //  5366: dup_x1         
        //  5367: swap           
        //  5368: iconst_1       
        //  5369: swap           
        //  5370: aastore        
        //  5371: dup_x2         
        //  5372: dup_x2         
        //  5373: pop            
        //  5374: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5377: iconst_0       
        //  5378: swap           
        //  5379: aastore        
        //  5380: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_w:([Ljava/lang/Object;)Z
        //  5383: aload           27
        //  5385: ifnull          14826
        //  5388: goto            5395
        //  5391: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5394: athrow         
        //  5395: ifeq            5425
        //  5398: goto            5405
        //  5401: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5404: athrow         
        //  5405: aload           32
        //  5407: aload           36
        //  5409: invokevirtual   me/frep/vulcan/spigot/Vulcan_D.toString:()Ljava/lang/String;
        //  5412: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  5417: pop            
        //  5418: goto            5425
        //  5421: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5424: athrow         
        //  5425: iinc            35, 1
        //  5428: aload           27
        //  5430: ifnonnull       5330
        //  5433: aload_0        
        //  5434: aload_1        
        //  5435: lload           7
        //  5437: iconst_2       
        //  5438: anewarray       Ljava/lang/Object;
        //  5441: dup_x2         
        //  5442: dup_x2         
        //  5443: pop            
        //  5444: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5447: iconst_1       
        //  5448: swap           
        //  5449: aastore        
        //  5450: dup_x1         
        //  5451: swap           
        //  5452: iconst_0       
        //  5453: swap           
        //  5454: aastore        
        //  5455: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        //  5458: aload_0        
        //  5459: aload_1        
        //  5460: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5463: bipush          126
        //  5465: aaload         
        //  5466: lload           15
        //  5468: iconst_3       
        //  5469: anewarray       Ljava/lang/Object;
        //  5472: dup_x2         
        //  5473: dup_x2         
        //  5474: pop            
        //  5475: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5478: iconst_2       
        //  5479: swap           
        //  5480: aastore        
        //  5481: dup_x1         
        //  5482: swap           
        //  5483: iconst_1       
        //  5484: swap           
        //  5485: aastore        
        //  5486: dup_x1         
        //  5487: swap           
        //  5488: iconst_0       
        //  5489: swap           
        //  5490: aastore        
        //  5491: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5494: aload           32
        //  5496: aload_0        
        //  5497: aload_1        
        //  5498: invokedynamic   BootstrapMethod #10, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;)Ljava/util/function/Consumer;
        //  5503: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  5508: aload_0        
        //  5509: aload_1        
        //  5510: new             Ljava/lang/StringBuilder;
        //  5513: dup            
        //  5514: invokespecial   java/lang/StringBuilder.<init>:()V
        //  5517: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5520: bipush          18
        //  5522: aaload         
        //  5523: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  5526: aload           30
        //  5528: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5531: sipush          168
        //  5534: aaload         
        //  5535: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //  5540: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  5543: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  5546: lload           15
        //  5548: iconst_3       
        //  5549: anewarray       Ljava/lang/Object;
        //  5552: dup_x2         
        //  5553: dup_x2         
        //  5554: pop            
        //  5555: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5558: iconst_2       
        //  5559: swap           
        //  5560: aastore        
        //  5561: dup_x1         
        //  5562: swap           
        //  5563: iconst_1       
        //  5564: swap           
        //  5565: aastore        
        //  5566: dup_x1         
        //  5567: swap           
        //  5568: iconst_0       
        //  5569: swap           
        //  5570: aastore        
        //  5571: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5574: aload_0        
        //  5575: aload_1        
        //  5576: lload           7
        //  5578: iconst_2       
        //  5579: anewarray       Ljava/lang/Object;
        //  5582: dup_x2         
        //  5583: dup_x2         
        //  5584: pop            
        //  5585: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5588: iconst_1       
        //  5589: swap           
        //  5590: aastore        
        //  5591: dup_x1         
        //  5592: swap           
        //  5593: iconst_0       
        //  5594: swap           
        //  5595: aastore        
        //  5596: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        //  5599: aload           27
        //  5601: ifnonnull       5646
        //  5604: aload_0        
        //  5605: aload_1        
        //  5606: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  5609: lload           15
        //  5611: iconst_3       
        //  5612: anewarray       Ljava/lang/Object;
        //  5615: dup_x2         
        //  5616: dup_x2         
        //  5617: pop            
        //  5618: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5621: iconst_2       
        //  5622: swap           
        //  5623: aastore        
        //  5624: dup_x1         
        //  5625: swap           
        //  5626: iconst_1       
        //  5627: swap           
        //  5628: aastore        
        //  5629: dup_x1         
        //  5630: swap           
        //  5631: iconst_0       
        //  5632: swap           
        //  5633: aastore        
        //  5634: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5637: goto            5644
        //  5640: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5643: athrow         
        //  5644: iconst_1       
        //  5645: ireturn        
        //  5646: aload           27
        //  5648: ifnonnull       14825
        //  5651: aload_0        
        //  5652: aload_1        
        //  5653: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  5656: lload           15
        //  5658: iconst_3       
        //  5659: anewarray       Ljava/lang/Object;
        //  5662: dup_x2         
        //  5663: dup_x2         
        //  5664: pop            
        //  5665: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5668: iconst_2       
        //  5669: swap           
        //  5670: aastore        
        //  5671: dup_x1         
        //  5672: swap           
        //  5673: iconst_1       
        //  5674: swap           
        //  5675: aastore        
        //  5676: dup_x1         
        //  5677: swap           
        //  5678: iconst_0       
        //  5679: swap           
        //  5680: aastore        
        //  5681: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5684: iconst_1       
        //  5685: goto            5692
        //  5688: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5691: athrow         
        //  5692: ireturn        
        //  5693: aload           4
        //  5695: iconst_0       
        //  5696: aaload         
        //  5697: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5700: astore          121
        //  5702: aload           121
        //  5704: bipush          54
        //  5706: aaload         
        //  5707: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  5710: aload           27
        //  5712: ifnull          5870
        //  5715: ifeq            5853
        //  5718: goto            5725
        //  5721: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5724: athrow         
        //  5725: aload_1        
        //  5726: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5729: sipush          138
        //  5732: aaload         
        //  5733: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  5738: aload           27
        //  5740: ifnull          5852
        //  5743: goto            5750
        //  5746: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5749: athrow         
        //  5750: ifeq            5811
        //  5753: goto            5760
        //  5756: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5759: athrow         
        //  5760: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  5763: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_n:()V
        //  5766: aload_0        
        //  5767: aload_1        
        //  5768: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MD:Ljava/lang/String;
        //  5771: lload           15
        //  5773: iconst_3       
        //  5774: anewarray       Ljava/lang/Object;
        //  5777: dup_x2         
        //  5778: dup_x2         
        //  5779: pop            
        //  5780: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5783: iconst_2       
        //  5784: swap           
        //  5785: aastore        
        //  5786: dup_x1         
        //  5787: swap           
        //  5788: iconst_1       
        //  5789: swap           
        //  5790: aastore        
        //  5791: dup_x1         
        //  5792: swap           
        //  5793: iconst_0       
        //  5794: swap           
        //  5795: aastore        
        //  5796: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5799: aload           27
        //  5801: ifnonnull       14825
        //  5804: goto            5811
        //  5807: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5810: athrow         
        //  5811: aload_0        
        //  5812: aload_1        
        //  5813: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  5816: lload           15
        //  5818: iconst_3       
        //  5819: anewarray       Ljava/lang/Object;
        //  5822: dup_x2         
        //  5823: dup_x2         
        //  5824: pop            
        //  5825: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5828: iconst_2       
        //  5829: swap           
        //  5830: aastore        
        //  5831: dup_x1         
        //  5832: swap           
        //  5833: iconst_1       
        //  5834: swap           
        //  5835: aastore        
        //  5836: dup_x1         
        //  5837: swap           
        //  5838: iconst_0       
        //  5839: swap           
        //  5840: aastore        
        //  5841: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5844: iconst_1       
        //  5845: goto            5852
        //  5848: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5851: athrow         
        //  5852: ireturn        
        //  5853: aload           4
        //  5855: iconst_0       
        //  5856: aaload         
        //  5857: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5860: astore          121
        //  5862: aload           121
        //  5864: bipush          15
        //  5866: aaload         
        //  5867: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  5870: aload           27
        //  5872: ifnull          6252
        //  5875: ifeq            6234
        //  5878: goto            5885
        //  5881: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5884: athrow         
        //  5885: aload_1        
        //  5886: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  5889: bipush          28
        //  5891: aaload         
        //  5892: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  5897: aload           27
        //  5899: ifnull          6233
        //  5902: goto            5909
        //  5905: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5908: athrow         
        //  5909: ifeq            6192
        //  5912: goto            5919
        //  5915: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5918: athrow         
        //  5919: aload           4
        //  5921: aload           27
        //  5923: ifnull          5986
        //  5926: goto            5933
        //  5929: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5932: athrow         
        //  5933: arraylength    
        //  5934: iconst_1       
        //  5935: if_icmpne       5984
        //  5938: goto            5945
        //  5941: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5944: athrow         
        //  5945: aload_0        
        //  5946: aload_1        
        //  5947: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_My:Ljava/lang/String;
        //  5950: lload           15
        //  5952: iconst_3       
        //  5953: anewarray       Ljava/lang/Object;
        //  5956: dup_x2         
        //  5957: dup_x2         
        //  5958: pop            
        //  5959: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  5962: iconst_2       
        //  5963: swap           
        //  5964: aastore        
        //  5965: dup_x1         
        //  5966: swap           
        //  5967: iconst_1       
        //  5968: swap           
        //  5969: aastore        
        //  5970: dup_x1         
        //  5971: swap           
        //  5972: iconst_0       
        //  5973: swap           
        //  5974: aastore        
        //  5975: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  5978: iconst_1       
        //  5979: ireturn        
        //  5980: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  5983: athrow         
        //  5984: aload           4
        //  5986: iconst_1       
        //  5987: aaload         
        //  5988: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  5991: astore          29
        //  5993: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_F:[Ljava/lang/Class;
        //  5996: astore          30
        //  5998: aload           30
        //  6000: arraylength    
        //  6001: istore          31
        //  6003: iconst_0       
        //  6004: istore          32
        //  6006: iload           32
        //  6008: iload           31
        //  6010: if_icmpge       6187
        //  6013: aload           30
        //  6015: iload           32
        //  6017: aaload         
        //  6018: astore          33
        //  6020: aload           33
        //  6022: ldc_w           Lme/frep/vulcan/spigot/check/api/CheckInfo;.class
        //  6025: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //  6028: checkcast       Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  6031: astore          34
        //  6033: new             Ljava/lang/StringBuilder;
        //  6036: dup            
        //  6037: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6040: aload           34
        //  6042: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //  6047: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6050: aload           34
        //  6052: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //  6057: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  6060: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6063: ldc_w           " "
        //  6066: ldc_w           ""
        //  6069: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //  6072: astore          35
        //  6074: aload           27
        //  6076: ifnull          6182
        //  6079: aload           29
        //  6081: aload           35
        //  6083: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  6086: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  6089: aload           27
        //  6091: ifnull          14826
        //  6094: goto            6101
        //  6097: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6100: athrow         
        //  6101: ifeq            6179
        //  6104: goto            6111
        //  6107: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6110: athrow         
        //  6111: aload_0        
        //  6112: aload_1        
        //  6113: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y0:Ljava/lang/String;
        //  6116: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6119: sipush          148
        //  6122: aaload         
        //  6123: aload           35
        //  6125: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  6128: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6131: bipush          108
        //  6133: aaload         
        //  6134: aload           34
        //  6136: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //  6141: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  6144: lload           15
        //  6146: iconst_3       
        //  6147: anewarray       Ljava/lang/Object;
        //  6150: dup_x2         
        //  6151: dup_x2         
        //  6152: pop            
        //  6153: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6156: iconst_2       
        //  6157: swap           
        //  6158: aastore        
        //  6159: dup_x1         
        //  6160: swap           
        //  6161: iconst_1       
        //  6162: swap           
        //  6163: aastore        
        //  6164: dup_x1         
        //  6165: swap           
        //  6166: iconst_0       
        //  6167: swap           
        //  6168: aastore        
        //  6169: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6172: goto            6179
        //  6175: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6178: athrow         
        //  6179: iinc            32, 1
        //  6182: aload           27
        //  6184: ifnonnull       6006
        //  6187: aload           27
        //  6189: ifnonnull       14825
        //  6192: aload_0        
        //  6193: aload_1        
        //  6194: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  6197: lload           15
        //  6199: iconst_3       
        //  6200: anewarray       Ljava/lang/Object;
        //  6203: dup_x2         
        //  6204: dup_x2         
        //  6205: pop            
        //  6206: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6209: iconst_2       
        //  6210: swap           
        //  6211: aastore        
        //  6212: dup_x1         
        //  6213: swap           
        //  6214: iconst_1       
        //  6215: swap           
        //  6216: aastore        
        //  6217: dup_x1         
        //  6218: swap           
        //  6219: iconst_0       
        //  6220: swap           
        //  6221: aastore        
        //  6222: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6225: iconst_1       
        //  6226: goto            6233
        //  6229: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6232: athrow         
        //  6233: ireturn        
        //  6234: aload           4
        //  6236: iconst_0       
        //  6237: aaload         
        //  6238: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6241: astore          121
        //  6243: aload           121
        //  6245: sipush          170
        //  6248: aaload         
        //  6249: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  6252: aload           27
        //  6254: ifnull          6876
        //  6257: ifeq            6859
        //  6260: goto            6267
        //  6263: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6266: athrow         
        //  6267: aload_1        
        //  6268: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6271: bipush          102
        //  6273: aaload         
        //  6274: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  6279: aload           27
        //  6281: ifnull          6858
        //  6284: goto            6291
        //  6287: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6290: athrow         
        //  6291: ifeq            6824
        //  6294: goto            6301
        //  6297: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6300: athrow         
        //  6301: aload_1        
        //  6302: instanceof      Lorg/bukkit/entity/Player;
        //  6305: aload           27
        //  6307: ifnull          6823
        //  6310: goto            6317
        //  6313: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6316: athrow         
        //  6317: ifeq            6789
        //  6320: goto            6327
        //  6323: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6326: athrow         
        //  6327: aload_1        
        //  6328: checkcast       Lorg/bukkit/entity/Player;
        //  6331: astore          29
        //  6333: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  6336: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //  6339: aload           29
        //  6341: iconst_1       
        //  6342: anewarray       Ljava/lang/Object;
        //  6345: dup_x1         
        //  6346: swap           
        //  6347: iconst_0       
        //  6348: swap           
        //  6349: aastore        
        //  6350: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //  6353: astore          30
        //  6355: aload           27
        //  6357: ifnull          6412
        //  6360: aload           30
        //  6362: ifnonnull       6414
        //  6365: goto            6372
        //  6368: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6371: athrow         
        //  6372: aload_0        
        //  6373: aload_1        
        //  6374: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  6377: lload           15
        //  6379: iconst_3       
        //  6380: anewarray       Ljava/lang/Object;
        //  6383: dup_x2         
        //  6384: dup_x2         
        //  6385: pop            
        //  6386: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6389: iconst_2       
        //  6390: swap           
        //  6391: aastore        
        //  6392: dup_x1         
        //  6393: swap           
        //  6394: iconst_1       
        //  6395: swap           
        //  6396: aastore        
        //  6397: dup_x1         
        //  6398: swap           
        //  6399: iconst_0       
        //  6400: swap           
        //  6401: aastore        
        //  6402: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6405: goto            6412
        //  6408: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6411: athrow         
        //  6412: iconst_1       
        //  6413: ireturn        
        //  6414: aload_1        
        //  6415: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6418: bipush          104
        //  6420: aaload         
        //  6421: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  6426: aload           27
        //  6428: ifnull          6604
        //  6431: ifeq            6605
        //  6434: goto            6441
        //  6437: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6440: athrow         
        //  6441: aload_0        
        //  6442: aload_1        
        //  6443: lload           7
        //  6445: iconst_2       
        //  6446: anewarray       Ljava/lang/Object;
        //  6449: dup_x2         
        //  6450: dup_x2         
        //  6451: pop            
        //  6452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6455: iconst_1       
        //  6456: swap           
        //  6457: aastore        
        //  6458: dup_x1         
        //  6459: swap           
        //  6460: iconst_0       
        //  6461: swap           
        //  6462: aastore        
        //  6463: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        //  6466: aload_0        
        //  6467: aload_1        
        //  6468: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6471: sipush          136
        //  6474: aaload         
        //  6475: lload           15
        //  6477: iconst_3       
        //  6478: anewarray       Ljava/lang/Object;
        //  6481: dup_x2         
        //  6482: dup_x2         
        //  6483: pop            
        //  6484: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6487: iconst_2       
        //  6488: swap           
        //  6489: aastore        
        //  6490: dup_x1         
        //  6491: swap           
        //  6492: iconst_1       
        //  6493: swap           
        //  6494: aastore        
        //  6495: dup_x1         
        //  6496: swap           
        //  6497: iconst_0       
        //  6498: swap           
        //  6499: aastore        
        //  6500: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6503: aload_0        
        //  6504: aload_1        
        //  6505: new             Ljava/lang/StringBuilder;
        //  6508: dup            
        //  6509: invokespecial   java/lang/StringBuilder.<init>:()V
        //  6512: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6515: bipush          109
        //  6517: aaload         
        //  6518: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6521: aload_1        
        //  6522: invokeinterface org/bukkit/command/CommandSender.getName:()Ljava/lang/String;
        //  6527: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6530: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6533: sipush          162
        //  6536: aaload         
        //  6537: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  6540: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  6543: lload           15
        //  6545: iconst_3       
        //  6546: anewarray       Ljava/lang/Object;
        //  6549: dup_x2         
        //  6550: dup_x2         
        //  6551: pop            
        //  6552: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6555: iconst_2       
        //  6556: swap           
        //  6557: aastore        
        //  6558: dup_x1         
        //  6559: swap           
        //  6560: iconst_1       
        //  6561: swap           
        //  6562: aastore        
        //  6563: dup_x1         
        //  6564: swap           
        //  6565: iconst_0       
        //  6566: swap           
        //  6567: aastore        
        //  6568: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6571: aload_0        
        //  6572: aload_1        
        //  6573: lload           7
        //  6575: iconst_2       
        //  6576: anewarray       Ljava/lang/Object;
        //  6579: dup_x2         
        //  6580: dup_x2         
        //  6581: pop            
        //  6582: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6585: iconst_1       
        //  6586: swap           
        //  6587: aastore        
        //  6588: dup_x1         
        //  6589: swap           
        //  6590: iconst_0       
        //  6591: swap           
        //  6592: aastore        
        //  6593: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        //  6596: iconst_1       
        //  6597: goto            6604
        //  6600: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6603: athrow         
        //  6604: ireturn        
        //  6605: aload           30
        //  6607: iconst_0       
        //  6608: anewarray       Ljava/lang/Object;
        //  6611: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        //  6614: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  6619: astore          31
        //  6621: aload           31
        //  6623: invokeinterface java/util/Iterator.hasNext:()Z
        //  6628: ifeq            6754
        //  6631: aload           31
        //  6633: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  6638: checkcast       Lme/frep/vulcan/api/check/Check;
        //  6641: astore          32
        //  6643: aload           32
        //  6645: invokeinterface me/frep/vulcan/api/check/Check.getDisplayName:()Ljava/lang/String;
        //  6650: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  6653: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6656: bipush          6
        //  6658: aaload         
        //  6659: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  6662: aload           27
        //  6664: ifnull          6788
        //  6667: aload           27
        //  6669: ifnull          6715
        //  6672: goto            6679
        //  6675: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6678: athrow         
        //  6679: ifeq            6749
        //  6682: goto            6689
        //  6685: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6688: athrow         
        //  6689: aload           32
        //  6691: invokeinterface me/frep/vulcan/api/check/Check.getDisplayType:()C
        //  6696: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //  6699: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  6702: ldc_w           "a"
        //  6705: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //  6708: goto            6715
        //  6711: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6714: athrow         
        //  6715: ifeq            6749
        //  6718: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  6721: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  6724: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  6727: aload           32
        //  6729: aload           30
        //  6731: invokedynamic   BootstrapMethod #11, run:(Lme/frep/vulcan/api/check/Check;Lme/frep/vulcan/spigot/Vulcan_eR;)Ljava/lang/Runnable;
        //  6736: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskAsynchronously:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  6741: pop            
        //  6742: goto            6749
        //  6745: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6748: athrow         
        //  6749: aload           27
        //  6751: ifnonnull       6621
        //  6754: aload_0        
        //  6755: aload_1        
        //  6756: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y6:Ljava/lang/String;
        //  6759: lload           15
        //  6761: iconst_3       
        //  6762: anewarray       Ljava/lang/Object;
        //  6765: dup_x2         
        //  6766: dup_x2         
        //  6767: pop            
        //  6768: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6771: iconst_2       
        //  6772: swap           
        //  6773: aastore        
        //  6774: dup_x1         
        //  6775: swap           
        //  6776: iconst_1       
        //  6777: swap           
        //  6778: aastore        
        //  6779: dup_x1         
        //  6780: swap           
        //  6781: iconst_0       
        //  6782: swap           
        //  6783: aastore        
        //  6784: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6787: iconst_1       
        //  6788: ireturn        
        //  6789: aload_0        
        //  6790: aload_1        
        //  6791: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qO:Ljava/lang/String;
        //  6794: lload           15
        //  6796: iconst_3       
        //  6797: anewarray       Ljava/lang/Object;
        //  6800: dup_x2         
        //  6801: dup_x2         
        //  6802: pop            
        //  6803: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6806: iconst_2       
        //  6807: swap           
        //  6808: aastore        
        //  6809: dup_x1         
        //  6810: swap           
        //  6811: iconst_1       
        //  6812: swap           
        //  6813: aastore        
        //  6814: dup_x1         
        //  6815: swap           
        //  6816: iconst_0       
        //  6817: swap           
        //  6818: aastore        
        //  6819: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6822: iconst_1       
        //  6823: ireturn        
        //  6824: aload_0        
        //  6825: aload_1        
        //  6826: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  6829: lload           15
        //  6831: iconst_3       
        //  6832: anewarray       Ljava/lang/Object;
        //  6835: dup_x2         
        //  6836: dup_x2         
        //  6837: pop            
        //  6838: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6841: iconst_2       
        //  6842: swap           
        //  6843: aastore        
        //  6844: dup_x1         
        //  6845: swap           
        //  6846: iconst_1       
        //  6847: swap           
        //  6848: aastore        
        //  6849: dup_x1         
        //  6850: swap           
        //  6851: iconst_0       
        //  6852: swap           
        //  6853: aastore        
        //  6854: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  6857: iconst_1       
        //  6858: ireturn        
        //  6859: aload           4
        //  6861: iconst_0       
        //  6862: aaload         
        //  6863: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6866: astore          121
        //  6868: aload           121
        //  6870: bipush          9
        //  6872: aaload         
        //  6873: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  6876: aload           27
        //  6878: ifnull          7235
        //  6881: ifeq            7218
        //  6884: goto            6891
        //  6887: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6890: athrow         
        //  6891: aload_1        
        //  6892: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6895: iconst_3       
        //  6896: aaload         
        //  6897: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  6902: aload           27
        //  6904: ifnull          7217
        //  6907: goto            6914
        //  6910: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6913: athrow         
        //  6914: ifeq            7183
        //  6917: goto            6924
        //  6920: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6923: athrow         
        //  6924: aload_1        
        //  6925: instanceof      Lorg/bukkit/entity/Player;
        //  6928: aload           27
        //  6930: ifnull          7182
        //  6933: goto            6940
        //  6936: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6939: athrow         
        //  6940: ifeq            7141
        //  6943: goto            6950
        //  6946: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6949: athrow         
        //  6950: aload           4
        //  6952: aload           27
        //  6954: ifnull          7033
        //  6957: goto            6964
        //  6960: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6963: athrow         
        //  6964: arraylength    
        //  6965: iconst_1       
        //  6966: if_icmpne       7024
        //  6969: goto            6976
        //  6972: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  6975: athrow         
        //  6976: aload_0        
        //  6977: aload_1        
        //  6978: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  6981: bipush          16
        //  6983: aaload         
        //  6984: lload           15
        //  6986: iconst_3       
        //  6987: anewarray       Ljava/lang/Object;
        //  6990: dup_x2         
        //  6991: dup_x2         
        //  6992: pop            
        //  6993: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  6996: iconst_2       
        //  6997: swap           
        //  6998: aastore        
        //  6999: dup_x1         
        //  7000: swap           
        //  7001: iconst_1       
        //  7002: swap           
        //  7003: aastore        
        //  7004: dup_x1         
        //  7005: swap           
        //  7006: iconst_0       
        //  7007: swap           
        //  7008: aastore        
        //  7009: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7012: aload           27
        //  7014: ifnonnull       14825
        //  7017: goto            7024
        //  7020: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7023: athrow         
        //  7024: aload           4
        //  7026: goto            7033
        //  7029: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7032: athrow         
        //  7033: iconst_1       
        //  7034: aaload         
        //  7035: astore          29
        //  7037: aload           29
        //  7039: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  7042: astore          30
        //  7044: aload           30
        //  7046: aload           27
        //  7048: ifnull          7117
        //  7051: ifnonnull       7106
        //  7054: goto            7061
        //  7057: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7060: athrow         
        //  7061: aload_0        
        //  7062: aload_1        
        //  7063: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  7066: lload           15
        //  7068: iconst_3       
        //  7069: anewarray       Ljava/lang/Object;
        //  7072: dup_x2         
        //  7073: dup_x2         
        //  7074: pop            
        //  7075: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7078: iconst_2       
        //  7079: swap           
        //  7080: aastore        
        //  7081: dup_x1         
        //  7082: swap           
        //  7083: iconst_1       
        //  7084: swap           
        //  7085: aastore        
        //  7086: dup_x1         
        //  7087: swap           
        //  7088: iconst_0       
        //  7089: swap           
        //  7090: aastore        
        //  7091: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7094: aload           27
        //  7096: ifnonnull       7136
        //  7099: goto            7106
        //  7102: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7105: athrow         
        //  7106: aload_1        
        //  7107: checkcast       Lorg/bukkit/entity/Player;
        //  7110: goto            7117
        //  7113: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7116: athrow         
        //  7117: astore          31
        //  7119: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yq:Ljava/util/List;
        //  7122: aload           31
        //  7124: aload           30
        //  7126: invokedynamic   BootstrapMethod #12, accept:(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/Player;)Ljava/util/function/Consumer;
        //  7131: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  7136: aload           27
        //  7138: ifnonnull       14825
        //  7141: aload_0        
        //  7142: aload_1        
        //  7143: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qO:Ljava/lang/String;
        //  7146: lload           15
        //  7148: iconst_3       
        //  7149: anewarray       Ljava/lang/Object;
        //  7152: dup_x2         
        //  7153: dup_x2         
        //  7154: pop            
        //  7155: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7158: iconst_2       
        //  7159: swap           
        //  7160: aastore        
        //  7161: dup_x1         
        //  7162: swap           
        //  7163: iconst_1       
        //  7164: swap           
        //  7165: aastore        
        //  7166: dup_x1         
        //  7167: swap           
        //  7168: iconst_0       
        //  7169: swap           
        //  7170: aastore        
        //  7171: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7174: iconst_1       
        //  7175: goto            7182
        //  7178: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7181: athrow         
        //  7182: ireturn        
        //  7183: aload_0        
        //  7184: aload_1        
        //  7185: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  7188: lload           15
        //  7190: iconst_3       
        //  7191: anewarray       Ljava/lang/Object;
        //  7194: dup_x2         
        //  7195: dup_x2         
        //  7196: pop            
        //  7197: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7200: iconst_2       
        //  7201: swap           
        //  7202: aastore        
        //  7203: dup_x1         
        //  7204: swap           
        //  7205: iconst_1       
        //  7206: swap           
        //  7207: aastore        
        //  7208: dup_x1         
        //  7209: swap           
        //  7210: iconst_0       
        //  7211: swap           
        //  7212: aastore        
        //  7213: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7216: iconst_1       
        //  7217: ireturn        
        //  7218: aload           4
        //  7220: iconst_0       
        //  7221: aaload         
        //  7222: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7225: astore          121
        //  7227: aload           121
        //  7229: bipush          43
        //  7231: aaload         
        //  7232: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  7235: aload           27
        //  7237: ifnull          7619
        //  7240: ifeq            7602
        //  7243: goto            7250
        //  7246: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7249: athrow         
        //  7250: aload_1        
        //  7251: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7254: bipush          119
        //  7256: aaload         
        //  7257: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  7262: aload           27
        //  7264: ifnull          7601
        //  7267: goto            7274
        //  7270: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7273: athrow         
        //  7274: ifeq            7560
        //  7277: goto            7284
        //  7280: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7283: athrow         
        //  7284: aload           4
        //  7286: aload           27
        //  7288: ifnull          7364
        //  7291: goto            7298
        //  7294: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7297: athrow         
        //  7298: arraylength    
        //  7299: iconst_1       
        //  7300: if_icmpne       7355
        //  7303: goto            7310
        //  7306: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7309: athrow         
        //  7310: aload_0        
        //  7311: aload_1        
        //  7312: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iB:Ljava/lang/String;
        //  7315: lload           15
        //  7317: iconst_3       
        //  7318: anewarray       Ljava/lang/Object;
        //  7321: dup_x2         
        //  7322: dup_x2         
        //  7323: pop            
        //  7324: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7327: iconst_2       
        //  7328: swap           
        //  7329: aastore        
        //  7330: dup_x1         
        //  7331: swap           
        //  7332: iconst_1       
        //  7333: swap           
        //  7334: aastore        
        //  7335: dup_x1         
        //  7336: swap           
        //  7337: iconst_0       
        //  7338: swap           
        //  7339: aastore        
        //  7340: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7343: aload           27
        //  7345: ifnonnull       14825
        //  7348: goto            7355
        //  7351: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7354: athrow         
        //  7355: aload           4
        //  7357: goto            7364
        //  7360: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7363: athrow         
        //  7364: iconst_1       
        //  7365: aaload         
        //  7366: astore          29
        //  7368: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //  7371: aload           29
        //  7373: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //  7378: aload           27
        //  7380: ifnull          7554
        //  7383: ifeq            7513
        //  7386: goto            7393
        //  7389: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7392: athrow         
        //  7393: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //  7396: aload           29
        //  7398: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  7403: checkcast       Ljava/lang/Boolean;
        //  7406: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //  7409: aload           27
        //  7411: ifnull          7554
        //  7414: goto            7421
        //  7417: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7420: athrow         
        //  7421: ifeq            7513
        //  7424: goto            7431
        //  7427: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7430: athrow         
        //  7431: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //  7434: aload           29
        //  7436: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //  7441: pop            
        //  7442: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //  7445: aload           29
        //  7447: iconst_0       
        //  7448: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  7451: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  7456: pop            
        //  7457: aload_0        
        //  7458: aload_1        
        //  7459: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qQ:Ljava/lang/String;
        //  7462: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7465: bipush          68
        //  7467: aaload         
        //  7468: aload           29
        //  7470: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  7473: lload           15
        //  7475: iconst_3       
        //  7476: anewarray       Ljava/lang/Object;
        //  7479: dup_x2         
        //  7480: dup_x2         
        //  7481: pop            
        //  7482: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7485: iconst_2       
        //  7486: swap           
        //  7487: aastore        
        //  7488: dup_x1         
        //  7489: swap           
        //  7490: iconst_1       
        //  7491: swap           
        //  7492: aastore        
        //  7493: dup_x1         
        //  7494: swap           
        //  7495: iconst_0       
        //  7496: swap           
        //  7497: aastore        
        //  7498: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7501: aload           27
        //  7503: ifnonnull       7555
        //  7506: goto            7513
        //  7509: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7512: athrow         
        //  7513: aload_0        
        //  7514: aload_1        
        //  7515: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M1:Ljava/lang/String;
        //  7518: lload           15
        //  7520: iconst_3       
        //  7521: anewarray       Ljava/lang/Object;
        //  7524: dup_x2         
        //  7525: dup_x2         
        //  7526: pop            
        //  7527: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7530: iconst_2       
        //  7531: swap           
        //  7532: aastore        
        //  7533: dup_x1         
        //  7534: swap           
        //  7535: iconst_1       
        //  7536: swap           
        //  7537: aastore        
        //  7538: dup_x1         
        //  7539: swap           
        //  7540: iconst_0       
        //  7541: swap           
        //  7542: aastore        
        //  7543: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7546: iconst_1       
        //  7547: goto            7554
        //  7550: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7553: athrow         
        //  7554: ireturn        
        //  7555: aload           27
        //  7557: ifnonnull       14825
        //  7560: aload_0        
        //  7561: aload_1        
        //  7562: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  7565: lload           15
        //  7567: iconst_3       
        //  7568: anewarray       Ljava/lang/Object;
        //  7571: dup_x2         
        //  7572: dup_x2         
        //  7573: pop            
        //  7574: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7577: iconst_2       
        //  7578: swap           
        //  7579: aastore        
        //  7580: dup_x1         
        //  7581: swap           
        //  7582: iconst_1       
        //  7583: swap           
        //  7584: aastore        
        //  7585: dup_x1         
        //  7586: swap           
        //  7587: iconst_0       
        //  7588: swap           
        //  7589: aastore        
        //  7590: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7593: iconst_1       
        //  7594: goto            7601
        //  7597: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7600: athrow         
        //  7601: ireturn        
        //  7602: aload           4
        //  7604: iconst_0       
        //  7605: aaload         
        //  7606: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7609: astore          121
        //  7611: aload           121
        //  7613: bipush          89
        //  7615: aaload         
        //  7616: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  7619: aload           27
        //  7621: ifnull          8306
        //  7624: ifeq            8290
        //  7627: goto            7634
        //  7630: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7633: athrow         
        //  7634: aload_1        
        //  7635: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7638: bipush          96
        //  7640: aaload         
        //  7641: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  7646: aload           27
        //  7648: ifnull          8289
        //  7651: goto            7658
        //  7654: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7657: athrow         
        //  7658: ifeq            8248
        //  7661: goto            7668
        //  7664: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7667: athrow         
        //  7668: aload           4
        //  7670: aload           27
        //  7672: ifnull          7735
        //  7675: goto            7682
        //  7678: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7681: athrow         
        //  7682: arraylength    
        //  7683: iconst_1       
        //  7684: if_icmpne       7733
        //  7687: goto            7694
        //  7690: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7693: athrow         
        //  7694: aload_0        
        //  7695: aload_1        
        //  7696: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_W:Ljava/lang/String;
        //  7699: lload           15
        //  7701: iconst_3       
        //  7702: anewarray       Ljava/lang/Object;
        //  7705: dup_x2         
        //  7706: dup_x2         
        //  7707: pop            
        //  7708: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7711: iconst_2       
        //  7712: swap           
        //  7713: aastore        
        //  7714: dup_x1         
        //  7715: swap           
        //  7716: iconst_1       
        //  7717: swap           
        //  7718: aastore        
        //  7719: dup_x1         
        //  7720: swap           
        //  7721: iconst_0       
        //  7722: swap           
        //  7723: aastore        
        //  7724: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7727: iconst_1       
        //  7728: ireturn        
        //  7729: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7732: athrow         
        //  7733: aload           4
        //  7735: iconst_1       
        //  7736: aaload         
        //  7737: astore          29
        //  7739: aload           29
        //  7741: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  7744: astore          30
        //  7746: aload           27
        //  7748: ifnull          7803
        //  7751: aload           30
        //  7753: ifnonnull       7805
        //  7756: goto            7763
        //  7759: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7762: athrow         
        //  7763: aload_0        
        //  7764: aload_1        
        //  7765: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  7768: lload           15
        //  7770: iconst_3       
        //  7771: anewarray       Ljava/lang/Object;
        //  7774: dup_x2         
        //  7775: dup_x2         
        //  7776: pop            
        //  7777: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7780: iconst_2       
        //  7781: swap           
        //  7782: aastore        
        //  7783: dup_x1         
        //  7784: swap           
        //  7785: iconst_1       
        //  7786: swap           
        //  7787: aastore        
        //  7788: dup_x1         
        //  7789: swap           
        //  7790: iconst_0       
        //  7791: swap           
        //  7792: aastore        
        //  7793: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7796: goto            7803
        //  7799: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7802: athrow         
        //  7803: iconst_1       
        //  7804: ireturn        
        //  7805: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  7808: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //  7811: aload           30
        //  7813: iconst_1       
        //  7814: anewarray       Ljava/lang/Object;
        //  7817: dup_x1         
        //  7818: swap           
        //  7819: iconst_0       
        //  7820: swap           
        //  7821: aastore        
        //  7822: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //  7825: astore          31
        //  7827: aload           31
        //  7829: aload           27
        //  7831: ifnull          7885
        //  7834: ifnonnull       7883
        //  7837: goto            7844
        //  7840: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7843: athrow         
        //  7844: aload_0        
        //  7845: aload_1        
        //  7846: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  7849: lload           15
        //  7851: iconst_3       
        //  7852: anewarray       Ljava/lang/Object;
        //  7855: dup_x2         
        //  7856: dup_x2         
        //  7857: pop            
        //  7858: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7861: iconst_2       
        //  7862: swap           
        //  7863: aastore        
        //  7864: dup_x1         
        //  7865: swap           
        //  7866: iconst_1       
        //  7867: swap           
        //  7868: aastore        
        //  7869: dup_x1         
        //  7870: swap           
        //  7871: iconst_0       
        //  7872: swap           
        //  7873: aastore        
        //  7874: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7877: iconst_1       
        //  7878: ireturn        
        //  7879: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7882: athrow         
        //  7883: aload           31
        //  7885: iconst_0       
        //  7886: anewarray       Ljava/lang/Object;
        //  7889: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  7892: iconst_0       
        //  7893: anewarray       Ljava/lang/Object;
        //  7896: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yf:([Ljava/lang/Object;)Z
        //  7899: istore          32
        //  7901: aload           27
        //  7903: ifnull          8163
        //  7906: iload           32
        //  7908: ifeq            8082
        //  7911: goto            7918
        //  7914: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  7917: athrow         
        //  7918: aload           31
        //  7920: iconst_0       
        //  7921: anewarray       Ljava/lang/Object;
        //  7924: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  7927: iconst_0       
        //  7928: iconst_1       
        //  7929: anewarray       Ljava/lang/Object;
        //  7932: dup_x1         
        //  7933: swap           
        //  7934: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  7937: iconst_0       
        //  7938: swap           
        //  7939: aastore        
        //  7940: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Rv:([Ljava/lang/Object;)V
        //  7943: aload_0        
        //  7944: aload_1        
        //  7945: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r9:Ljava/lang/String;
        //  7948: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  7951: bipush          122
        //  7953: aaload         
        //  7954: aload           30
        //  7956: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  7961: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  7964: lload           15
        //  7966: iconst_3       
        //  7967: anewarray       Ljava/lang/Object;
        //  7970: dup_x2         
        //  7971: dup_x2         
        //  7972: pop            
        //  7973: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  7976: iconst_2       
        //  7977: swap           
        //  7978: aastore        
        //  7979: dup_x1         
        //  7980: swap           
        //  7981: iconst_1       
        //  7982: swap           
        //  7983: aastore        
        //  7984: dup_x1         
        //  7985: swap           
        //  7986: iconst_0       
        //  7987: swap           
        //  7988: aastore        
        //  7989: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  7992: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  7995: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //  7998: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ii:Ljava/lang/String;
        //  8001: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8004: bipush          122
        //  8006: aaload         
        //  8007: aload           30
        //  8009: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  8014: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8017: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8020: sipush          129
        //  8023: aaload         
        //  8024: aload_1        
        //  8025: invokeinterface org/bukkit/command/CommandSender.getName:()Ljava/lang/String;
        //  8030: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8033: lload           23
        //  8035: dup2_x1        
        //  8036: pop2           
        //  8037: iconst_2       
        //  8038: anewarray       Ljava/lang/Object;
        //  8041: dup_x1         
        //  8042: swap           
        //  8043: iconst_1       
        //  8044: swap           
        //  8045: aastore        
        //  8046: dup_x2         
        //  8047: dup_x2         
        //  8048: pop            
        //  8049: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8052: iconst_0       
        //  8053: swap           
        //  8054: aastore        
        //  8055: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  8058: iconst_1       
        //  8059: anewarray       Ljava/lang/Object;
        //  8062: dup_x1         
        //  8063: swap           
        //  8064: iconst_0       
        //  8065: swap           
        //  8066: aastore        
        //  8067: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //  8070: aload           27
        //  8072: ifnonnull       8243
        //  8075: goto            8082
        //  8078: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8081: athrow         
        //  8082: aload           31
        //  8084: iconst_0       
        //  8085: anewarray       Ljava/lang/Object;
        //  8088: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  8091: iconst_1       
        //  8092: iconst_1       
        //  8093: anewarray       Ljava/lang/Object;
        //  8096: dup_x1         
        //  8097: swap           
        //  8098: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  8101: iconst_0       
        //  8102: swap           
        //  8103: aastore        
        //  8104: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Rv:([Ljava/lang/Object;)V
        //  8107: aload_0        
        //  8108: aload_1        
        //  8109: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mj:Ljava/lang/String;
        //  8112: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8115: bipush          122
        //  8117: aaload         
        //  8118: aload           30
        //  8120: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  8125: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8128: lload           15
        //  8130: iconst_3       
        //  8131: anewarray       Ljava/lang/Object;
        //  8134: dup_x2         
        //  8135: dup_x2         
        //  8136: pop            
        //  8137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8140: iconst_2       
        //  8141: swap           
        //  8142: aastore        
        //  8143: dup_x1         
        //  8144: swap           
        //  8145: iconst_1       
        //  8146: swap           
        //  8147: aastore        
        //  8148: dup_x1         
        //  8149: swap           
        //  8150: iconst_0       
        //  8151: swap           
        //  8152: aastore        
        //  8153: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8156: goto            8163
        //  8159: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8162: athrow         
        //  8163: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  8166: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //  8169: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan__:Ljava/lang/String;
        //  8172: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8175: astore          121
        //  8177: aload           121
        //  8179: bipush          122
        //  8181: aaload         
        //  8182: aload           30
        //  8184: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  8189: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8192: aload           121
        //  8194: bipush          51
        //  8196: aaload         
        //  8197: aload_1        
        //  8198: invokeinterface org/bukkit/command/CommandSender.getName:()Ljava/lang/String;
        //  8203: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8206: lload           23
        //  8208: dup2_x1        
        //  8209: pop2           
        //  8210: iconst_2       
        //  8211: anewarray       Ljava/lang/Object;
        //  8214: dup_x1         
        //  8215: swap           
        //  8216: iconst_1       
        //  8217: swap           
        //  8218: aastore        
        //  8219: dup_x2         
        //  8220: dup_x2         
        //  8221: pop            
        //  8222: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8225: iconst_0       
        //  8226: swap           
        //  8227: aastore        
        //  8228: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  8231: iconst_1       
        //  8232: anewarray       Ljava/lang/Object;
        //  8235: dup_x1         
        //  8236: swap           
        //  8237: iconst_0       
        //  8238: swap           
        //  8239: aastore        
        //  8240: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //  8243: aload           27
        //  8245: ifnonnull       14825
        //  8248: aload_0        
        //  8249: aload_1        
        //  8250: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  8253: lload           15
        //  8255: iconst_3       
        //  8256: anewarray       Ljava/lang/Object;
        //  8259: dup_x2         
        //  8260: dup_x2         
        //  8261: pop            
        //  8262: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8265: iconst_2       
        //  8266: swap           
        //  8267: aastore        
        //  8268: dup_x1         
        //  8269: swap           
        //  8270: iconst_1       
        //  8271: swap           
        //  8272: aastore        
        //  8273: dup_x1         
        //  8274: swap           
        //  8275: iconst_0       
        //  8276: swap           
        //  8277: aastore        
        //  8278: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8281: iconst_1       
        //  8282: goto            8289
        //  8285: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8288: athrow         
        //  8289: ireturn        
        //  8290: aload           4
        //  8292: iconst_0       
        //  8293: aaload         
        //  8294: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8297: astore          121
        //  8299: aload           121
        //  8301: iconst_1       
        //  8302: aaload         
        //  8303: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  8306: aload           27
        //  8308: ifnull          8854
        //  8311: ifeq            8837
        //  8314: goto            8321
        //  8317: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8320: athrow         
        //  8321: aload_1        
        //  8322: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8325: bipush          80
        //  8327: aaload         
        //  8328: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  8333: aload           27
        //  8335: ifnull          8836
        //  8338: goto            8345
        //  8341: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8344: athrow         
        //  8345: ifeq            8795
        //  8348: goto            8355
        //  8351: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8354: athrow         
        //  8355: aload           4
        //  8357: aload           27
        //  8359: ifnull          8435
        //  8362: goto            8369
        //  8365: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8368: athrow         
        //  8369: arraylength    
        //  8370: iconst_1       
        //  8371: if_icmpne       8426
        //  8374: goto            8381
        //  8377: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8380: athrow         
        //  8381: aload_0        
        //  8382: aload_1        
        //  8383: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y8:Ljava/lang/String;
        //  8386: lload           15
        //  8388: iconst_3       
        //  8389: anewarray       Ljava/lang/Object;
        //  8392: dup_x2         
        //  8393: dup_x2         
        //  8394: pop            
        //  8395: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8398: iconst_2       
        //  8399: swap           
        //  8400: aastore        
        //  8401: dup_x1         
        //  8402: swap           
        //  8403: iconst_1       
        //  8404: swap           
        //  8405: aastore        
        //  8406: dup_x1         
        //  8407: swap           
        //  8408: iconst_0       
        //  8409: swap           
        //  8410: aastore        
        //  8411: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8414: aload           27
        //  8416: ifnonnull       14825
        //  8419: goto            8426
        //  8422: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8425: athrow         
        //  8426: aload           4
        //  8428: goto            8435
        //  8431: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8434: athrow         
        //  8435: iconst_1       
        //  8436: aaload         
        //  8437: astore          29
        //  8439: aload           29
        //  8441: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  8444: astore          30
        //  8446: aload           27
        //  8448: ifnull          8503
        //  8451: aload           30
        //  8453: ifnonnull       8505
        //  8456: goto            8463
        //  8459: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8462: athrow         
        //  8463: aload_0        
        //  8464: aload_1        
        //  8465: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  8468: lload           15
        //  8470: iconst_3       
        //  8471: anewarray       Ljava/lang/Object;
        //  8474: dup_x2         
        //  8475: dup_x2         
        //  8476: pop            
        //  8477: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8480: iconst_2       
        //  8481: swap           
        //  8482: aastore        
        //  8483: dup_x1         
        //  8484: swap           
        //  8485: iconst_1       
        //  8486: swap           
        //  8487: aastore        
        //  8488: dup_x1         
        //  8489: swap           
        //  8490: iconst_0       
        //  8491: swap           
        //  8492: aastore        
        //  8493: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8496: goto            8503
        //  8499: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8502: athrow         
        //  8503: iconst_1       
        //  8504: ireturn        
        //  8505: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iP:Ljava/util/List;
        //  8508: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  8513: astore          31
        //  8515: aload           31
        //  8517: invokeinterface java/util/Iterator.hasNext:()Z
        //  8522: ifeq            8775
        //  8525: aload           31
        //  8527: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  8532: checkcast       Ljava/lang/String;
        //  8535: astore          32
        //  8537: aload           27
        //  8539: ifnull          8697
        //  8542: aload           32
        //  8544: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8547: bipush          55
        //  8549: aaload         
        //  8550: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //  8553: aload           27
        //  8555: ifnull          14826
        //  8558: goto            8565
        //  8561: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8564: athrow         
        //  8565: ifne            8608
        //  8568: goto            8575
        //  8571: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8574: athrow         
        //  8575: aload           32
        //  8577: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8580: bipush          35
        //  8582: aaload         
        //  8583: aload           27
        //  8585: ifnull          8717
        //  8588: goto            8595
        //  8591: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8594: athrow         
        //  8595: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //  8598: ifeq            8702
        //  8601: goto            8608
        //  8604: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8607: athrow         
        //  8608: aload_0        
        //  8609: aload           30
        //  8611: aload           32
        //  8613: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8616: bipush          57
        //  8618: aaload         
        //  8619: ldc_w           ""
        //  8622: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8625: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8628: bipush          13
        //  8630: aaload         
        //  8631: ldc_w           ""
        //  8634: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8637: lload           23
        //  8639: dup2_x1        
        //  8640: pop2           
        //  8641: iconst_2       
        //  8642: anewarray       Ljava/lang/Object;
        //  8645: dup_x1         
        //  8646: swap           
        //  8647: iconst_1       
        //  8648: swap           
        //  8649: aastore        
        //  8650: dup_x2         
        //  8651: dup_x2         
        //  8652: pop            
        //  8653: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8656: iconst_0       
        //  8657: swap           
        //  8658: aastore        
        //  8659: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  8662: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8665: bipush          122
        //  8667: aaload         
        //  8668: aload           29
        //  8670: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8673: iconst_2       
        //  8674: anewarray       Ljava/lang/Object;
        //  8677: dup_x1         
        //  8678: swap           
        //  8679: iconst_1       
        //  8680: swap           
        //  8681: aastore        
        //  8682: dup_x1         
        //  8683: swap           
        //  8684: iconst_0       
        //  8685: swap           
        //  8686: aastore        
        //  8687: invokespecial   me/frep/vulcan/spigot/Vulcan_n.Vulcan_d:([Ljava/lang/Object;)V
        //  8690: goto            8697
        //  8693: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8696: athrow         
        //  8697: aload           27
        //  8699: ifnonnull       8770
        //  8702: aload           32
        //  8704: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8707: bipush          122
        //  8709: aaload         
        //  8710: goto            8717
        //  8713: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8716: athrow         
        //  8717: aload           29
        //  8719: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  8722: lload           23
        //  8724: dup2_x1        
        //  8725: pop2           
        //  8726: iconst_2       
        //  8727: anewarray       Ljava/lang/Object;
        //  8730: dup_x1         
        //  8731: swap           
        //  8732: iconst_1       
        //  8733: swap           
        //  8734: aastore        
        //  8735: dup_x2         
        //  8736: dup_x2         
        //  8737: pop            
        //  8738: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8741: iconst_0       
        //  8742: swap           
        //  8743: aastore        
        //  8744: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  8747: lload           13
        //  8749: iconst_2       
        //  8750: anewarray       Ljava/lang/Object;
        //  8753: dup_x2         
        //  8754: dup_x2         
        //  8755: pop            
        //  8756: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8759: iconst_1       
        //  8760: swap           
        //  8761: aastore        
        //  8762: dup_x1         
        //  8763: swap           
        //  8764: iconst_0       
        //  8765: swap           
        //  8766: aastore        
        //  8767: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_v:([Ljava/lang/Object;)V
        //  8770: aload           27
        //  8772: ifnonnull       8515
        //  8775: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_K:Ljava/util/List;
        //  8778: aload           29
        //  8780: invokedynamic   BootstrapMethod #13, accept:(Ljava/lang/String;)Ljava/util/function/Consumer;
        //  8785: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  8790: aload           27
        //  8792: ifnonnull       14825
        //  8795: aload_0        
        //  8796: aload_1        
        //  8797: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //  8800: lload           15
        //  8802: iconst_3       
        //  8803: anewarray       Ljava/lang/Object;
        //  8806: dup_x2         
        //  8807: dup_x2         
        //  8808: pop            
        //  8809: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8812: iconst_2       
        //  8813: swap           
        //  8814: aastore        
        //  8815: dup_x1         
        //  8816: swap           
        //  8817: iconst_1       
        //  8818: swap           
        //  8819: aastore        
        //  8820: dup_x1         
        //  8821: swap           
        //  8822: iconst_0       
        //  8823: swap           
        //  8824: aastore        
        //  8825: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8828: iconst_1       
        //  8829: goto            8836
        //  8832: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8835: athrow         
        //  8836: ireturn        
        //  8837: aload           4
        //  8839: iconst_0       
        //  8840: aaload         
        //  8841: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8844: astore          121
        //  8846: aload           121
        //  8848: bipush          52
        //  8850: aaload         
        //  8851: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  8854: aload           27
        //  8856: ifnull          9160
        //  8859: ifeq            9140
        //  8862: goto            8869
        //  8865: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8868: athrow         
        //  8869: aload_1        
        //  8870: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  8873: sipush          145
        //  8876: aaload         
        //  8877: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  8882: aload           27
        //  8884: ifnull          14826
        //  8887: goto            8894
        //  8890: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8893: athrow         
        //  8894: ifeq            14825
        //  8897: goto            8904
        //  8900: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8903: athrow         
        //  8904: aload           4
        //  8906: aload           27
        //  8908: ifnull          8984
        //  8911: goto            8918
        //  8914: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8917: athrow         
        //  8918: arraylength    
        //  8919: iconst_1       
        //  8920: if_icmpne       8975
        //  8923: goto            8930
        //  8926: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8929: athrow         
        //  8930: aload_0        
        //  8931: aload_1        
        //  8932: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_N:Ljava/lang/String;
        //  8935: lload           15
        //  8937: iconst_3       
        //  8938: anewarray       Ljava/lang/Object;
        //  8941: dup_x2         
        //  8942: dup_x2         
        //  8943: pop            
        //  8944: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  8947: iconst_2       
        //  8948: swap           
        //  8949: aastore        
        //  8950: dup_x1         
        //  8951: swap           
        //  8952: iconst_1       
        //  8953: swap           
        //  8954: aastore        
        //  8955: dup_x1         
        //  8956: swap           
        //  8957: iconst_0       
        //  8958: swap           
        //  8959: aastore        
        //  8960: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  8963: aload           27
        //  8965: ifnonnull       14825
        //  8968: goto            8975
        //  8971: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8974: athrow         
        //  8975: aload           4
        //  8977: goto            8984
        //  8980: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  8983: athrow         
        //  8984: iconst_1       
        //  8985: aaload         
        //  8986: astore          29
        //  8988: aload           29
        //  8990: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  8993: astore          30
        //  8995: aload           27
        //  8997: ifnull          9133
        //  9000: aload           30
        //  9002: ifnull          9093
        //  9005: goto            9012
        //  9008: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9011: athrow         
        //  9012: aload           30
        //  9014: lload           19
        //  9016: iconst_2       
        //  9017: anewarray       Ljava/lang/Object;
        //  9020: dup_x2         
        //  9021: dup_x2         
        //  9022: pop            
        //  9023: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9026: iconst_1       
        //  9027: swap           
        //  9028: aastore        
        //  9029: dup_x1         
        //  9030: swap           
        //  9031: iconst_0       
        //  9032: swap           
        //  9033: aastore        
        //  9034: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_j:([Ljava/lang/Object;)V
        //  9037: aload_0        
        //  9038: aload_1        
        //  9039: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_P:Ljava/lang/String;
        //  9042: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9045: bipush          122
        //  9047: aaload         
        //  9048: aload           29
        //  9050: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  9053: lload           15
        //  9055: iconst_3       
        //  9056: anewarray       Ljava/lang/Object;
        //  9059: dup_x2         
        //  9060: dup_x2         
        //  9061: pop            
        //  9062: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9065: iconst_2       
        //  9066: swap           
        //  9067: aastore        
        //  9068: dup_x1         
        //  9069: swap           
        //  9070: iconst_1       
        //  9071: swap           
        //  9072: aastore        
        //  9073: dup_x1         
        //  9074: swap           
        //  9075: iconst_0       
        //  9076: swap           
        //  9077: aastore        
        //  9078: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9081: aload           27
        //  9083: ifnonnull       9135
        //  9086: goto            9093
        //  9089: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9092: athrow         
        //  9093: aload_0        
        //  9094: aload_1        
        //  9095: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  9098: lload           15
        //  9100: iconst_3       
        //  9101: anewarray       Ljava/lang/Object;
        //  9104: dup_x2         
        //  9105: dup_x2         
        //  9106: pop            
        //  9107: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9110: iconst_2       
        //  9111: swap           
        //  9112: aastore        
        //  9113: dup_x1         
        //  9114: swap           
        //  9115: iconst_1       
        //  9116: swap           
        //  9117: aastore        
        //  9118: dup_x1         
        //  9119: swap           
        //  9120: iconst_0       
        //  9121: swap           
        //  9122: aastore        
        //  9123: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9126: goto            9133
        //  9129: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9132: athrow         
        //  9133: iconst_1       
        //  9134: ireturn        
        //  9135: aload           27
        //  9137: ifnonnull       14825
        //  9140: aload           4
        //  9142: iconst_0       
        //  9143: aaload         
        //  9144: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9147: bipush          11
        //  9149: aaload         
        //  9150: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  9153: goto            9160
        //  9156: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9159: athrow         
        //  9160: aload           27
        //  9162: ifnull          9481
        //  9165: ifeq            9461
        //  9168: goto            9175
        //  9171: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9174: athrow         
        //  9175: aload_1        
        //  9176: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9179: sipush          131
        //  9182: aaload         
        //  9183: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  9188: aload           27
        //  9190: ifnull          14826
        //  9193: goto            9200
        //  9196: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9199: athrow         
        //  9200: ifeq            14825
        //  9203: goto            9210
        //  9206: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9209: athrow         
        //  9210: aload           4
        //  9212: aload           27
        //  9214: ifnull          9290
        //  9217: goto            9224
        //  9220: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9223: athrow         
        //  9224: arraylength    
        //  9225: iconst_1       
        //  9226: if_icmpne       9281
        //  9229: goto            9236
        //  9232: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9235: athrow         
        //  9236: aload_0        
        //  9237: aload_1        
        //  9238: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_O:Ljava/lang/String;
        //  9241: lload           15
        //  9243: iconst_3       
        //  9244: anewarray       Ljava/lang/Object;
        //  9247: dup_x2         
        //  9248: dup_x2         
        //  9249: pop            
        //  9250: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9253: iconst_2       
        //  9254: swap           
        //  9255: aastore        
        //  9256: dup_x1         
        //  9257: swap           
        //  9258: iconst_1       
        //  9259: swap           
        //  9260: aastore        
        //  9261: dup_x1         
        //  9262: swap           
        //  9263: iconst_0       
        //  9264: swap           
        //  9265: aastore        
        //  9266: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9269: aload           27
        //  9271: ifnonnull       14825
        //  9274: goto            9281
        //  9277: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9280: athrow         
        //  9281: aload           4
        //  9283: goto            9290
        //  9286: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9289: athrow         
        //  9290: iconst_1       
        //  9291: aaload         
        //  9292: astore          29
        //  9294: aload           29
        //  9296: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  9299: astore          30
        //  9301: aload           27
        //  9303: ifnull          9454
        //  9306: aload           30
        //  9308: ifnull          9414
        //  9311: goto            9318
        //  9314: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9317: athrow         
        //  9318: aload           30
        //  9320: iconst_1       
        //  9321: anewarray       Ljava/lang/Object;
        //  9324: dup_x1         
        //  9325: swap           
        //  9326: iconst_0       
        //  9327: swap           
        //  9328: aastore        
        //  9329: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_F:([Ljava/lang/Object;)V
        //  9332: aload           27
        //  9334: ifnull          9409
        //  9337: goto            9344
        //  9340: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9343: athrow         
        //  9344: aload_1        
        //  9345: instanceof      Lorg/bukkit/entity/Player;
        //  9348: ifeq            9456
        //  9351: goto            9358
        //  9354: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9357: athrow         
        //  9358: aload_0        
        //  9359: aload_1        
        //  9360: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i2:Ljava/lang/String;
        //  9363: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9366: bipush          122
        //  9368: aaload         
        //  9369: aload           29
        //  9371: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  9374: lload           15
        //  9376: iconst_3       
        //  9377: anewarray       Ljava/lang/Object;
        //  9380: dup_x2         
        //  9381: dup_x2         
        //  9382: pop            
        //  9383: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9386: iconst_2       
        //  9387: swap           
        //  9388: aastore        
        //  9389: dup_x1         
        //  9390: swap           
        //  9391: iconst_1       
        //  9392: swap           
        //  9393: aastore        
        //  9394: dup_x1         
        //  9395: swap           
        //  9396: iconst_0       
        //  9397: swap           
        //  9398: aastore        
        //  9399: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9402: goto            9409
        //  9405: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9408: athrow         
        //  9409: aload           27
        //  9411: ifnonnull       9456
        //  9414: aload_0        
        //  9415: aload_1        
        //  9416: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  9419: lload           15
        //  9421: iconst_3       
        //  9422: anewarray       Ljava/lang/Object;
        //  9425: dup_x2         
        //  9426: dup_x2         
        //  9427: pop            
        //  9428: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9431: iconst_2       
        //  9432: swap           
        //  9433: aastore        
        //  9434: dup_x1         
        //  9435: swap           
        //  9436: iconst_1       
        //  9437: swap           
        //  9438: aastore        
        //  9439: dup_x1         
        //  9440: swap           
        //  9441: iconst_0       
        //  9442: swap           
        //  9443: aastore        
        //  9444: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9447: goto            9454
        //  9450: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9453: athrow         
        //  9454: iconst_1       
        //  9455: ireturn        
        //  9456: aload           27
        //  9458: ifnonnull       14825
        //  9461: aload           4
        //  9463: iconst_0       
        //  9464: aaload         
        //  9465: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9468: bipush          121
        //  9470: aaload         
        //  9471: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  9474: goto            9481
        //  9477: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9480: athrow         
        //  9481: aload           27
        //  9483: ifnull          10212
        //  9486: ifeq            10195
        //  9489: goto            9496
        //  9492: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9495: athrow         
        //  9496: aload_1        
        //  9497: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9500: bipush          100
        //  9502: aaload         
        //  9503: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //  9508: aload           27
        //  9510: ifnull          10194
        //  9513: goto            9520
        //  9516: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9519: athrow         
        //  9520: ifeq            10153
        //  9523: goto            9530
        //  9526: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9529: athrow         
        //  9530: aload           4
        //  9532: aload           27
        //  9534: ifnull          9610
        //  9537: goto            9544
        //  9540: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9543: athrow         
        //  9544: arraylength    
        //  9545: iconst_1       
        //  9546: if_icmpne       9601
        //  9549: goto            9556
        //  9552: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9555: athrow         
        //  9556: aload_0        
        //  9557: aload_1        
        //  9558: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r3:Ljava/lang/String;
        //  9561: lload           15
        //  9563: iconst_3       
        //  9564: anewarray       Ljava/lang/Object;
        //  9567: dup_x2         
        //  9568: dup_x2         
        //  9569: pop            
        //  9570: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9573: iconst_2       
        //  9574: swap           
        //  9575: aastore        
        //  9576: dup_x1         
        //  9577: swap           
        //  9578: iconst_1       
        //  9579: swap           
        //  9580: aastore        
        //  9581: dup_x1         
        //  9582: swap           
        //  9583: iconst_0       
        //  9584: swap           
        //  9585: aastore        
        //  9586: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9589: aload           27
        //  9591: ifnonnull       14825
        //  9594: goto            9601
        //  9597: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9600: athrow         
        //  9601: aload           4
        //  9603: goto            9610
        //  9606: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9609: athrow         
        //  9610: iconst_1       
        //  9611: aaload         
        //  9612: astore          29
        //  9614: aload           29
        //  9616: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        //  9619: astore          30
        //  9621: aload           27
        //  9623: ifnull          10146
        //  9626: aload           30
        //  9628: ifnull          10106
        //  9631: goto            9638
        //  9634: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9637: athrow         
        //  9638: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  9641: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //  9644: aload           30
        //  9646: iconst_1       
        //  9647: anewarray       Ljava/lang/Object;
        //  9650: dup_x1         
        //  9651: swap           
        //  9652: iconst_0       
        //  9653: swap           
        //  9654: aastore        
        //  9655: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //  9658: astore          31
        //  9660: aload           27
        //  9662: ifnull          10099
        //  9665: aload           31
        //  9667: ifnull          10059
        //  9670: goto            9677
        //  9673: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9676: athrow         
        //  9677: aload           31
        //  9679: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        //  9682: istore          32
        //  9684: aload           27
        //  9686: ifnull          9844
        //  9689: iload           32
        //  9691: iconst_1       
        //  9692: if_icmpge       9741
        //  9695: goto            9702
        //  9698: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9701: athrow         
        //  9702: aload_0        
        //  9703: aload_1        
        //  9704: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y_:Ljava/lang/String;
        //  9707: lload           15
        //  9709: iconst_3       
        //  9710: anewarray       Ljava/lang/Object;
        //  9713: dup_x2         
        //  9714: dup_x2         
        //  9715: pop            
        //  9716: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9719: iconst_2       
        //  9720: swap           
        //  9721: aastore        
        //  9722: dup_x1         
        //  9723: swap           
        //  9724: iconst_1       
        //  9725: swap           
        //  9726: aastore        
        //  9727: dup_x1         
        //  9728: swap           
        //  9729: iconst_0       
        //  9730: swap           
        //  9731: aastore        
        //  9732: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9735: iconst_1       
        //  9736: ireturn        
        //  9737: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9740: athrow         
        //  9741: aload_0        
        //  9742: aload_1        
        //  9743: lload           7
        //  9745: iconst_2       
        //  9746: anewarray       Ljava/lang/Object;
        //  9749: dup_x2         
        //  9750: dup_x2         
        //  9751: pop            
        //  9752: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9755: iconst_1       
        //  9756: swap           
        //  9757: aastore        
        //  9758: dup_x1         
        //  9759: swap           
        //  9760: iconst_0       
        //  9761: swap           
        //  9762: aastore        
        //  9763: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        //  9766: aload_0        
        //  9767: aload_1        
        //  9768: new             Ljava/lang/StringBuilder;
        //  9771: dup            
        //  9772: invokespecial   java/lang/StringBuilder.<init>:()V
        //  9775: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9778: astore          121
        //  9780: aload           121
        //  9782: bipush          34
        //  9784: aaload         
        //  9785: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9788: aload           29
        //  9790: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9793: aload           121
        //  9795: iconst_0       
        //  9796: aaload         
        //  9797: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9800: iload           32
        //  9802: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  9805: aload           121
        //  9807: bipush          125
        //  9809: aaload         
        //  9810: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9813: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  9816: lload           15
        //  9818: iconst_3       
        //  9819: anewarray       Ljava/lang/Object;
        //  9822: dup_x2         
        //  9823: dup_x2         
        //  9824: pop            
        //  9825: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9828: iconst_2       
        //  9829: swap           
        //  9830: aastore        
        //  9831: dup_x1         
        //  9832: swap           
        //  9833: iconst_1       
        //  9834: swap           
        //  9835: aastore        
        //  9836: dup_x1         
        //  9837: swap           
        //  9838: iconst_0       
        //  9839: swap           
        //  9840: aastore        
        //  9841: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        //  9844: aload           31
        //  9846: iconst_0       
        //  9847: anewarray       Ljava/lang/Object;
        //  9850: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        //  9853: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  9858: astore          33
        //  9860: aload           33
        //  9862: invokeinterface java/util/Iterator.hasNext:()Z
        //  9867: ifeq            10029
        //  9870: aload           33
        //  9872: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  9877: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //  9880: astore          34
        //  9882: aload           34
        //  9884: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  9887: aload           27
        //  9889: ifnull          14826
        //  9892: ifle            10024
        //  9895: goto            9902
        //  9898: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  9901: athrow         
        //  9902: aload_0        
        //  9903: aload_1        
        //  9904: new             Ljava/lang/StringBuilder;
        //  9907: dup            
        //  9908: invokespecial   java/lang/StringBuilder.<init>:()V
        //  9911: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9914: bipush          91
        //  9916: aaload         
        //  9917: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9920: aload           34
        //  9922: lload           17
        //  9924: iconst_1       
        //  9925: anewarray       Ljava/lang/Object;
        //  9928: dup_x2         
        //  9929: dup_x2         
        //  9930: pop            
        //  9931: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  9934: iconst_0       
        //  9935: swap           
        //  9936: aastore        
        //  9937: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  9940: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //  9945: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9948: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9951: bipush          42
        //  9953: aaload         
        //  9954: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9957: aload           34
        //  9959: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getType:()C
        //  9962: invokestatic    java/lang/Character.toUpperCase:(C)C
        //  9965: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  9968: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        //  9971: sipush          154
        //  9974: aaload         
        //  9975: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  9978: aload           34
        //  9980: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  9983: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  9986: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  9989: lload           15
        //  9991: iconst_3       
        //  9992: anewarray       Ljava/lang/Object;
        //  9995: dup_x2         
        //  9996: dup_x2         
        //  9997: pop            
        //  9998: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10001: iconst_2       
        // 10002: swap           
        // 10003: aastore        
        // 10004: dup_x1         
        // 10005: swap           
        // 10006: iconst_1       
        // 10007: swap           
        // 10008: aastore        
        // 10009: dup_x1         
        // 10010: swap           
        // 10011: iconst_0       
        // 10012: swap           
        // 10013: aastore        
        // 10014: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10017: goto            10024
        // 10020: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10023: athrow         
        // 10024: aload           27
        // 10026: ifnonnull       9860
        // 10029: aload_0        
        // 10030: aload_1        
        // 10031: lload           7
        // 10033: iconst_2       
        // 10034: anewarray       Ljava/lang/Object;
        // 10037: dup_x2         
        // 10038: dup_x2         
        // 10039: pop            
        // 10040: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10043: iconst_1       
        // 10044: swap           
        // 10045: aastore        
        // 10046: dup_x1         
        // 10047: swap           
        // 10048: iconst_0       
        // 10049: swap           
        // 10050: aastore        
        // 10051: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 10054: aload           27
        // 10056: ifnonnull       10101
        // 10059: aload_0        
        // 10060: aload_1        
        // 10061: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 10064: lload           15
        // 10066: iconst_3       
        // 10067: anewarray       Ljava/lang/Object;
        // 10070: dup_x2         
        // 10071: dup_x2         
        // 10072: pop            
        // 10073: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10076: iconst_2       
        // 10077: swap           
        // 10078: aastore        
        // 10079: dup_x1         
        // 10080: swap           
        // 10081: iconst_1       
        // 10082: swap           
        // 10083: aastore        
        // 10084: dup_x1         
        // 10085: swap           
        // 10086: iconst_0       
        // 10087: swap           
        // 10088: aastore        
        // 10089: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10092: goto            10099
        // 10095: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10098: athrow         
        // 10099: iconst_1       
        // 10100: ireturn        
        // 10101: aload           27
        // 10103: ifnonnull       10148
        // 10106: aload_0        
        // 10107: aload_1        
        // 10108: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 10111: lload           15
        // 10113: iconst_3       
        // 10114: anewarray       Ljava/lang/Object;
        // 10117: dup_x2         
        // 10118: dup_x2         
        // 10119: pop            
        // 10120: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10123: iconst_2       
        // 10124: swap           
        // 10125: aastore        
        // 10126: dup_x1         
        // 10127: swap           
        // 10128: iconst_1       
        // 10129: swap           
        // 10130: aastore        
        // 10131: dup_x1         
        // 10132: swap           
        // 10133: iconst_0       
        // 10134: swap           
        // 10135: aastore        
        // 10136: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10139: goto            10146
        // 10142: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10145: athrow         
        // 10146: iconst_1       
        // 10147: ireturn        
        // 10148: aload           27
        // 10150: ifnonnull       14825
        // 10153: aload_0        
        // 10154: aload_1        
        // 10155: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 10158: lload           15
        // 10160: iconst_3       
        // 10161: anewarray       Ljava/lang/Object;
        // 10164: dup_x2         
        // 10165: dup_x2         
        // 10166: pop            
        // 10167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10170: iconst_2       
        // 10171: swap           
        // 10172: aastore        
        // 10173: dup_x1         
        // 10174: swap           
        // 10175: iconst_1       
        // 10176: swap           
        // 10177: aastore        
        // 10178: dup_x1         
        // 10179: swap           
        // 10180: iconst_0       
        // 10181: swap           
        // 10182: aastore        
        // 10183: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10186: iconst_1       
        // 10187: goto            10194
        // 10190: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10193: athrow         
        // 10194: ireturn        
        // 10195: aload           4
        // 10197: iconst_0       
        // 10198: aaload         
        // 10199: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10202: astore          121
        // 10204: aload           121
        // 10206: bipush          85
        // 10208: aaload         
        // 10209: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 10212: aload           27
        // 10214: ifnull          10658
        // 10217: ifeq            10641
        // 10220: goto            10227
        // 10223: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10226: athrow         
        // 10227: aload_1        
        // 10228: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10231: sipush          147
        // 10234: aaload         
        // 10235: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 10240: aload           27
        // 10242: ifnull          10640
        // 10245: goto            10252
        // 10248: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10251: athrow         
        // 10252: ifeq            10599
        // 10255: goto            10262
        // 10258: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10261: athrow         
        // 10262: aload           4
        // 10264: aload           27
        // 10266: ifnull          10342
        // 10269: goto            10276
        // 10272: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10275: athrow         
        // 10276: arraylength    
        // 10277: iconst_1       
        // 10278: if_icmpne       10333
        // 10281: goto            10288
        // 10284: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10287: athrow         
        // 10288: aload_0        
        // 10289: aload_1        
        // 10290: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r6:Ljava/lang/String;
        // 10293: lload           15
        // 10295: iconst_3       
        // 10296: anewarray       Ljava/lang/Object;
        // 10299: dup_x2         
        // 10300: dup_x2         
        // 10301: pop            
        // 10302: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10305: iconst_2       
        // 10306: swap           
        // 10307: aastore        
        // 10308: dup_x1         
        // 10309: swap           
        // 10310: iconst_1       
        // 10311: swap           
        // 10312: aastore        
        // 10313: dup_x1         
        // 10314: swap           
        // 10315: iconst_0       
        // 10316: swap           
        // 10317: aastore        
        // 10318: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10321: aload           27
        // 10323: ifnonnull       14825
        // 10326: goto            10333
        // 10329: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10332: athrow         
        // 10333: aload           4
        // 10335: goto            10342
        // 10338: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10341: athrow         
        // 10342: iconst_1       
        // 10343: aaload         
        // 10344: astore          29
        // 10346: aload           29
        // 10348: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        // 10351: astore          30
        // 10353: aload           27
        // 10355: ifnull          10592
        // 10358: aload           30
        // 10360: ifnull          10552
        // 10363: goto            10370
        // 10366: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10369: athrow         
        // 10370: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 10373: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        // 10376: aload           30
        // 10378: iconst_1       
        // 10379: anewarray       Ljava/lang/Object;
        // 10382: dup_x1         
        // 10383: swap           
        // 10384: iconst_0       
        // 10385: swap           
        // 10386: aastore        
        // 10387: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        // 10390: astore          31
        // 10392: aload           27
        // 10394: ifnull          10545
        // 10397: aload           31
        // 10399: ifnull          10505
        // 10402: goto            10409
        // 10405: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10408: athrow         
        // 10409: new             Ljava/text/DecimalFormat;
        // 10412: dup            
        // 10413: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10416: astore          121
        // 10418: aload           121
        // 10420: bipush          103
        // 10422: aaload         
        // 10423: invokespecial   java/text/DecimalFormat.<init>:(Ljava/lang/String;)V
        // 10426: aload           31
        // 10428: iconst_0       
        // 10429: anewarray       Ljava/lang/Object;
        // 10432: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        // 10435: iconst_0       
        // 10436: anewarray       Ljava/lang/Object;
        // 10439: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        // 10442: invokevirtual   java/text/DecimalFormat.format:(D)Ljava/lang/String;
        // 10445: astore          32
        // 10447: aload_0        
        // 10448: aload_1        
        // 10449: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qu:Ljava/lang/String;
        // 10452: aload           121
        // 10454: bipush          20
        // 10456: aaload         
        // 10457: aload           32
        // 10459: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 10462: aload           121
        // 10464: bipush          122
        // 10466: aaload         
        // 10467: aload           29
        // 10469: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        // 10472: lload           15
        // 10474: iconst_3       
        // 10475: anewarray       Ljava/lang/Object;
        // 10478: dup_x2         
        // 10479: dup_x2         
        // 10480: pop            
        // 10481: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10484: iconst_2       
        // 10485: swap           
        // 10486: aastore        
        // 10487: dup_x1         
        // 10488: swap           
        // 10489: iconst_1       
        // 10490: swap           
        // 10491: aastore        
        // 10492: dup_x1         
        // 10493: swap           
        // 10494: iconst_0       
        // 10495: swap           
        // 10496: aastore        
        // 10497: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10500: aload           27
        // 10502: ifnonnull       10547
        // 10505: aload_0        
        // 10506: aload_1        
        // 10507: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 10510: lload           15
        // 10512: iconst_3       
        // 10513: anewarray       Ljava/lang/Object;
        // 10516: dup_x2         
        // 10517: dup_x2         
        // 10518: pop            
        // 10519: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10522: iconst_2       
        // 10523: swap           
        // 10524: aastore        
        // 10525: dup_x1         
        // 10526: swap           
        // 10527: iconst_1       
        // 10528: swap           
        // 10529: aastore        
        // 10530: dup_x1         
        // 10531: swap           
        // 10532: iconst_0       
        // 10533: swap           
        // 10534: aastore        
        // 10535: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10538: goto            10545
        // 10541: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10544: athrow         
        // 10545: iconst_1       
        // 10546: ireturn        
        // 10547: aload           27
        // 10549: ifnonnull       10594
        // 10552: aload_0        
        // 10553: aload_1        
        // 10554: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 10557: lload           15
        // 10559: iconst_3       
        // 10560: anewarray       Ljava/lang/Object;
        // 10563: dup_x2         
        // 10564: dup_x2         
        // 10565: pop            
        // 10566: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10569: iconst_2       
        // 10570: swap           
        // 10571: aastore        
        // 10572: dup_x1         
        // 10573: swap           
        // 10574: iconst_1       
        // 10575: swap           
        // 10576: aastore        
        // 10577: dup_x1         
        // 10578: swap           
        // 10579: iconst_0       
        // 10580: swap           
        // 10581: aastore        
        // 10582: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10585: goto            10592
        // 10588: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10591: athrow         
        // 10592: iconst_1       
        // 10593: ireturn        
        // 10594: aload           27
        // 10596: ifnonnull       14825
        // 10599: aload_0        
        // 10600: aload_1        
        // 10601: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 10604: lload           15
        // 10606: iconst_3       
        // 10607: anewarray       Ljava/lang/Object;
        // 10610: dup_x2         
        // 10611: dup_x2         
        // 10612: pop            
        // 10613: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10616: iconst_2       
        // 10617: swap           
        // 10618: aastore        
        // 10619: dup_x1         
        // 10620: swap           
        // 10621: iconst_1       
        // 10622: swap           
        // 10623: aastore        
        // 10624: dup_x1         
        // 10625: swap           
        // 10626: iconst_0       
        // 10627: swap           
        // 10628: aastore        
        // 10629: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10632: iconst_1       
        // 10633: goto            10640
        // 10636: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10639: athrow         
        // 10640: ireturn        
        // 10641: aload           4
        // 10643: iconst_0       
        // 10644: aaload         
        // 10645: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10648: astore          121
        // 10650: aload           121
        // 10652: bipush          66
        // 10654: aaload         
        // 10655: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 10658: aload           27
        // 10660: ifnull          10728
        // 10663: ifne            10708
        // 10666: goto            10673
        // 10669: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10672: athrow         
        // 10673: aload           4
        // 10675: iconst_0       
        // 10676: aaload         
        // 10677: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10680: bipush          81
        // 10682: aaload         
        // 10683: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 10686: aload           27
        // 10688: ifnull          11067
        // 10691: goto            10698
        // 10694: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10697: athrow         
        // 10698: ifeq            11050
        // 10701: goto            10708
        // 10704: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10707: athrow         
        // 10708: aload_1        
        // 10709: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10712: sipush          146
        // 10715: aaload         
        // 10716: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 10721: goto            10728
        // 10724: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10727: athrow         
        // 10728: aload           27
        // 10730: ifnull          10799
        // 10733: ifne            10777
        // 10736: goto            10743
        // 10739: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10742: athrow         
        // 10743: aload_1        
        // 10744: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10747: bipush          49
        // 10749: aaload         
        // 10750: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 10755: aload           27
        // 10757: ifnull          11049
        // 10760: goto            10767
        // 10763: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10766: athrow         
        // 10767: ifeq            11008
        // 10770: goto            10777
        // 10773: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10776: athrow         
        // 10777: aload           4
        // 10779: aload           27
        // 10781: ifnull          10857
        // 10784: goto            10791
        // 10787: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10790: athrow         
        // 10791: arraylength    
        // 10792: goto            10799
        // 10795: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10798: athrow         
        // 10799: iconst_1       
        // 10800: if_icmpne       10848
        // 10803: aload_0        
        // 10804: aload_1        
        // 10805: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ys:Ljava/lang/String;
        // 10808: lload           15
        // 10810: iconst_3       
        // 10811: anewarray       Ljava/lang/Object;
        // 10814: dup_x2         
        // 10815: dup_x2         
        // 10816: pop            
        // 10817: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10820: iconst_2       
        // 10821: swap           
        // 10822: aastore        
        // 10823: dup_x1         
        // 10824: swap           
        // 10825: iconst_1       
        // 10826: swap           
        // 10827: aastore        
        // 10828: dup_x1         
        // 10829: swap           
        // 10830: iconst_0       
        // 10831: swap           
        // 10832: aastore        
        // 10833: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10836: aload           27
        // 10838: ifnonnull       14825
        // 10841: goto            10848
        // 10844: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10847: athrow         
        // 10848: aload           4
        // 10850: goto            10857
        // 10853: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10856: athrow         
        // 10857: iconst_1       
        // 10858: aaload         
        // 10859: astore          29
        // 10861: aload           29
        // 10863: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        // 10866: astore          30
        // 10868: aload           27
        // 10870: ifnull          11001
        // 10873: aload           30
        // 10875: ifnull          10961
        // 10878: goto            10885
        // 10881: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 10884: athrow         
        // 10885: new             Lorg/bukkit/util/Vector;
        // 10888: dup            
        // 10889: ldc2_w          0.75
        // 10892: ldc2_w          0.5
        // 10895: ldc2_w          0.75
        // 10898: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        // 10901: astore          31
        // 10903: aload           30
        // 10905: aload           31
        // 10907: invokeinterface org/bukkit/entity/Player.setVelocity:(Lorg/bukkit/util/Vector;)V
        // 10912: aload_0        
        // 10913: aload_1        
        // 10914: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yd:Ljava/lang/String;
        // 10917: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 10920: bipush          122
        // 10922: aaload         
        // 10923: aload           29
        // 10925: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 10928: lload           15
        // 10930: iconst_3       
        // 10931: anewarray       Ljava/lang/Object;
        // 10934: dup_x2         
        // 10935: dup_x2         
        // 10936: pop            
        // 10937: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10940: iconst_2       
        // 10941: swap           
        // 10942: aastore        
        // 10943: dup_x1         
        // 10944: swap           
        // 10945: iconst_1       
        // 10946: swap           
        // 10947: aastore        
        // 10948: dup_x1         
        // 10949: swap           
        // 10950: iconst_0       
        // 10951: swap           
        // 10952: aastore        
        // 10953: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10956: aload           27
        // 10958: ifnonnull       11003
        // 10961: aload_0        
        // 10962: aload_1        
        // 10963: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 10966: lload           15
        // 10968: iconst_3       
        // 10969: anewarray       Ljava/lang/Object;
        // 10972: dup_x2         
        // 10973: dup_x2         
        // 10974: pop            
        // 10975: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 10978: iconst_2       
        // 10979: swap           
        // 10980: aastore        
        // 10981: dup_x1         
        // 10982: swap           
        // 10983: iconst_1       
        // 10984: swap           
        // 10985: aastore        
        // 10986: dup_x1         
        // 10987: swap           
        // 10988: iconst_0       
        // 10989: swap           
        // 10990: aastore        
        // 10991: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 10994: goto            11001
        // 10997: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11000: athrow         
        // 11001: iconst_1       
        // 11002: ireturn        
        // 11003: aload           27
        // 11005: ifnonnull       14825
        // 11008: aload_0        
        // 11009: aload_1        
        // 11010: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 11013: lload           15
        // 11015: iconst_3       
        // 11016: anewarray       Ljava/lang/Object;
        // 11019: dup_x2         
        // 11020: dup_x2         
        // 11021: pop            
        // 11022: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11025: iconst_2       
        // 11026: swap           
        // 11027: aastore        
        // 11028: dup_x1         
        // 11029: swap           
        // 11030: iconst_1       
        // 11031: swap           
        // 11032: aastore        
        // 11033: dup_x1         
        // 11034: swap           
        // 11035: iconst_0       
        // 11036: swap           
        // 11037: aastore        
        // 11038: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11041: iconst_1       
        // 11042: goto            11049
        // 11045: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11048: athrow         
        // 11049: ireturn        
        // 11050: aload           4
        // 11052: iconst_0       
        // 11053: aaload         
        // 11054: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11057: astore          121
        // 11059: aload           121
        // 11061: bipush          32
        // 11063: aaload         
        // 11064: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 11067: aload           27
        // 11069: ifnull          11462
        // 11072: ifeq            11445
        // 11075: goto            11082
        // 11078: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11081: athrow         
        // 11082: aload_1        
        // 11083: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11086: sipush          163
        // 11089: aaload         
        // 11090: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 11095: aload           27
        // 11097: ifnull          11444
        // 11100: goto            11107
        // 11103: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11106: athrow         
        // 11107: ifeq            11403
        // 11110: goto            11117
        // 11113: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11116: athrow         
        // 11117: aload_0        
        // 11118: aload_1        
        // 11119: lload           7
        // 11121: iconst_2       
        // 11122: anewarray       Ljava/lang/Object;
        // 11125: dup_x2         
        // 11126: dup_x2         
        // 11127: pop            
        // 11128: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11131: iconst_1       
        // 11132: swap           
        // 11133: aastore        
        // 11134: dup_x1         
        // 11135: swap           
        // 11136: iconst_0       
        // 11137: swap           
        // 11138: aastore        
        // 11139: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 11142: aload_0        
        // 11143: aload_1        
        // 11144: new             Ljava/lang/StringBuilder;
        // 11147: dup            
        // 11148: invokespecial   java/lang/StringBuilder.<init>:()V
        // 11151: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11154: astore          121
        // 11156: aload           121
        // 11158: bipush          92
        // 11160: aaload         
        // 11161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 11164: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        // 11167: invokeinterface java/util/Map.size:()I
        // 11172: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        // 11175: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 11178: lload           15
        // 11180: iconst_3       
        // 11181: anewarray       Ljava/lang/Object;
        // 11184: dup_x2         
        // 11185: dup_x2         
        // 11186: pop            
        // 11187: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11190: iconst_2       
        // 11191: swap           
        // 11192: aastore        
        // 11193: dup_x1         
        // 11194: swap           
        // 11195: iconst_1       
        // 11196: swap           
        // 11197: aastore        
        // 11198: dup_x1         
        // 11199: swap           
        // 11200: iconst_0       
        // 11201: swap           
        // 11202: aastore        
        // 11203: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11206: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        // 11209: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
        // 11214: astore          29
        // 11216: new             Ljava/util/ArrayList;
        // 11219: dup            
        // 11220: invokespecial   java/util/ArrayList.<init>:()V
        // 11223: astore          30
        // 11225: aload           29
        // 11227: aload           30
        // 11229: invokedynamic   BootstrapMethod #14, accept:(Ljava/util/List;)Ljava/util/function/Consumer;
        // 11234: invokeinterface java/util/Set.forEach:(Ljava/util/function/Consumer;)V
        // 11239: aload           30
        // 11241: invokestatic    java/util/Collections.sort:(Ljava/util/List;)V
        // 11244: aload           30
        // 11246: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        // 11251: astore          31
        // 11253: aload           31
        // 11255: invokeinterface java/util/Iterator.hasNext:()Z
        // 11260: ifeq            11373
        // 11263: aload           31
        // 11265: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        // 11270: checkcast       Ljava/lang/String;
        // 11273: astore          32
        // 11275: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        // 11278: aload           32
        // 11280: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        // 11285: checkcast       Ljava/lang/Boolean;
        // 11288: invokevirtual   java/lang/Boolean.booleanValue:()Z
        // 11291: aload           27
        // 11293: ifnull          14826
        // 11296: ifeq            11368
        // 11299: goto            11306
        // 11302: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11305: athrow         
        // 11306: aload_0        
        // 11307: aload_1        
        // 11308: new             Ljava/lang/StringBuilder;
        // 11311: dup            
        // 11312: invokespecial   java/lang/StringBuilder.<init>:()V
        // 11315: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11318: sipush          171
        // 11321: aaload         
        // 11322: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 11325: aload           32
        // 11327: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 11330: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 11333: lload           15
        // 11335: iconst_3       
        // 11336: anewarray       Ljava/lang/Object;
        // 11339: dup_x2         
        // 11340: dup_x2         
        // 11341: pop            
        // 11342: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11345: iconst_2       
        // 11346: swap           
        // 11347: aastore        
        // 11348: dup_x1         
        // 11349: swap           
        // 11350: iconst_1       
        // 11351: swap           
        // 11352: aastore        
        // 11353: dup_x1         
        // 11354: swap           
        // 11355: iconst_0       
        // 11356: swap           
        // 11357: aastore        
        // 11358: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11361: goto            11368
        // 11364: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11367: athrow         
        // 11368: aload           27
        // 11370: ifnonnull       11253
        // 11373: aload_0        
        // 11374: aload_1        
        // 11375: lload           7
        // 11377: iconst_2       
        // 11378: anewarray       Ljava/lang/Object;
        // 11381: dup_x2         
        // 11382: dup_x2         
        // 11383: pop            
        // 11384: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11387: iconst_1       
        // 11388: swap           
        // 11389: aastore        
        // 11390: dup_x1         
        // 11391: swap           
        // 11392: iconst_0       
        // 11393: swap           
        // 11394: aastore        
        // 11395: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 11398: aload           27
        // 11400: ifnonnull       14825
        // 11403: aload_0        
        // 11404: aload_1        
        // 11405: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 11408: lload           15
        // 11410: iconst_3       
        // 11411: anewarray       Ljava/lang/Object;
        // 11414: dup_x2         
        // 11415: dup_x2         
        // 11416: pop            
        // 11417: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11420: iconst_2       
        // 11421: swap           
        // 11422: aastore        
        // 11423: dup_x1         
        // 11424: swap           
        // 11425: iconst_1       
        // 11426: swap           
        // 11427: aastore        
        // 11428: dup_x1         
        // 11429: swap           
        // 11430: iconst_0       
        // 11431: swap           
        // 11432: aastore        
        // 11433: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11436: iconst_1       
        // 11437: goto            11444
        // 11440: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11443: athrow         
        // 11444: ireturn        
        // 11445: aload           4
        // 11447: iconst_0       
        // 11448: aaload         
        // 11449: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11452: astore          121
        // 11454: aload           121
        // 11456: bipush          70
        // 11458: aaload         
        // 11459: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 11462: aload           27
        // 11464: ifnull          12046
        // 11467: ifeq            12029
        // 11470: goto            11477
        // 11473: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11476: athrow         
        // 11477: aload_1        
        // 11478: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11481: bipush          120
        // 11483: aaload         
        // 11484: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 11489: aload           27
        // 11491: ifnull          12028
        // 11494: goto            11501
        // 11497: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11500: athrow         
        // 11501: ifeq            11987
        // 11504: goto            11511
        // 11507: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11510: athrow         
        // 11511: aload           4
        // 11513: aload           27
        // 11515: ifnull          11576
        // 11518: goto            11525
        // 11521: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11524: athrow         
        // 11525: arraylength    
        // 11526: iconst_1       
        // 11527: if_icmpne       11567
        // 11530: goto            11537
        // 11533: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11536: athrow         
        // 11537: lload           25
        // 11539: iconst_1       
        // 11540: anewarray       Ljava/lang/Object;
        // 11543: dup_x2         
        // 11544: dup_x2         
        // 11545: pop            
        // 11546: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11549: iconst_0       
        // 11550: swap           
        // 11551: aastore        
        // 11552: invokestatic    me/frep/vulcan/spigot/Vulcan__J.Vulcan_a:([Ljava/lang/Object;)V
        // 11555: aload           27
        // 11557: ifnonnull       14825
        // 11560: goto            11567
        // 11563: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11566: athrow         
        // 11567: aload           4
        // 11569: goto            11576
        // 11572: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11575: athrow         
        // 11576: iconst_1       
        // 11577: aaload         
        // 11578: astore          29
        // 11580: aload           29
        // 11582: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        // 11585: astore          30
        // 11587: aload           27
        // 11589: ifnull          11980
        // 11592: aload           30
        // 11594: ifnull          11940
        // 11597: goto            11604
        // 11600: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11603: athrow         
        // 11604: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 11607: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        // 11610: aload           30
        // 11612: iconst_1       
        // 11613: anewarray       Ljava/lang/Object;
        // 11616: dup_x1         
        // 11617: swap           
        // 11618: iconst_0       
        // 11619: swap           
        // 11620: aastore        
        // 11621: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        // 11624: astore          31
        // 11626: aload           27
        // 11628: ifnull          11933
        // 11631: aload           31
        // 11633: ifnull          11893
        // 11636: goto            11643
        // 11639: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11642: athrow         
        // 11643: aload           31
        // 11645: iconst_0       
        // 11646: anewarray       Ljava/lang/Object;
        // 11649: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        // 11652: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        // 11657: astore          32
        // 11659: aload           32
        // 11661: invokeinterface java/util/Iterator.hasNext:()Z
        // 11666: ifeq            11714
        // 11669: aload           32
        // 11671: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        // 11676: checkcast       Lme/frep/vulcan/api/check/Check;
        // 11679: astore          33
        // 11681: aload           33
        // 11683: iconst_0       
        // 11684: invokeinterface me/frep/vulcan/api/check/Check.setVl:(I)V
        // 11689: aload           33
        // 11691: dconst_0       
        // 11692: invokeinterface me/frep/vulcan/api/check/Check.setBuffer:(D)V
        // 11697: aload           27
        // 11699: ifnull          11888
        // 11702: aload           27
        // 11704: ifnonnull       11659
        // 11707: goto            11714
        // 11710: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11713: athrow         
        // 11714: aload           31
        // 11716: iconst_0       
        // 11717: iconst_1       
        // 11718: anewarray       Ljava/lang/Object;
        // 11721: dup_x1         
        // 11722: swap           
        // 11723: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11726: iconst_0       
        // 11727: swap           
        // 11728: aastore        
        // 11729: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_o:([Ljava/lang/Object;)V
        // 11732: aload           31
        // 11734: iconst_0       
        // 11735: iconst_1       
        // 11736: anewarray       Ljava/lang/Object;
        // 11739: dup_x1         
        // 11740: swap           
        // 11741: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11744: iconst_0       
        // 11745: swap           
        // 11746: aastore        
        // 11747: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)V
        // 11750: aload           31
        // 11752: iconst_0       
        // 11753: iconst_1       
        // 11754: anewarray       Ljava/lang/Object;
        // 11757: dup_x1         
        // 11758: swap           
        // 11759: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11762: iconst_0       
        // 11763: swap           
        // 11764: aastore        
        // 11765: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_T:([Ljava/lang/Object;)V
        // 11768: aload           31
        // 11770: iconst_0       
        // 11771: iconst_1       
        // 11772: anewarray       Ljava/lang/Object;
        // 11775: dup_x1         
        // 11776: swap           
        // 11777: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11780: iconst_0       
        // 11781: swap           
        // 11782: aastore        
        // 11783: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_V:([Ljava/lang/Object;)V
        // 11786: aload           31
        // 11788: iconst_0       
        // 11789: iconst_1       
        // 11790: anewarray       Ljava/lang/Object;
        // 11793: dup_x1         
        // 11794: swap           
        // 11795: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11798: iconst_0       
        // 11799: swap           
        // 11800: aastore        
        // 11801: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_n:([Ljava/lang/Object;)V
        // 11804: aload           31
        // 11806: iconst_0       
        // 11807: iconst_1       
        // 11808: anewarray       Ljava/lang/Object;
        // 11811: dup_x1         
        // 11812: swap           
        // 11813: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11816: iconst_0       
        // 11817: swap           
        // 11818: aastore        
        // 11819: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_W:([Ljava/lang/Object;)V
        // 11822: aload           31
        // 11824: iconst_0       
        // 11825: iconst_1       
        // 11826: anewarray       Ljava/lang/Object;
        // 11829: dup_x1         
        // 11830: swap           
        // 11831: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        // 11834: iconst_0       
        // 11835: swap           
        // 11836: aastore        
        // 11837: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_e:([Ljava/lang/Object;)V
        // 11840: aload_0        
        // 11841: aload_1        
        // 11842: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iZ:Ljava/lang/String;
        // 11845: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 11848: astore          121
        // 11850: aload           121
        // 11852: bipush          122
        // 11854: aaload         
        // 11855: aload           29
        // 11857: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 11860: lload           15
        // 11862: iconst_3       
        // 11863: anewarray       Ljava/lang/Object;
        // 11866: dup_x2         
        // 11867: dup_x2         
        // 11868: pop            
        // 11869: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11872: iconst_2       
        // 11873: swap           
        // 11874: aastore        
        // 11875: dup_x1         
        // 11876: swap           
        // 11877: iconst_1       
        // 11878: swap           
        // 11879: aastore        
        // 11880: dup_x1         
        // 11881: swap           
        // 11882: iconst_0       
        // 11883: swap           
        // 11884: aastore        
        // 11885: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11888: aload           27
        // 11890: ifnonnull       11935
        // 11893: aload_0        
        // 11894: aload_1        
        // 11895: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 11898: lload           15
        // 11900: iconst_3       
        // 11901: anewarray       Ljava/lang/Object;
        // 11904: dup_x2         
        // 11905: dup_x2         
        // 11906: pop            
        // 11907: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11910: iconst_2       
        // 11911: swap           
        // 11912: aastore        
        // 11913: dup_x1         
        // 11914: swap           
        // 11915: iconst_1       
        // 11916: swap           
        // 11917: aastore        
        // 11918: dup_x1         
        // 11919: swap           
        // 11920: iconst_0       
        // 11921: swap           
        // 11922: aastore        
        // 11923: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11926: goto            11933
        // 11929: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11932: athrow         
        // 11933: iconst_1       
        // 11934: ireturn        
        // 11935: aload           27
        // 11937: ifnonnull       11982
        // 11940: aload_0        
        // 11941: aload_1        
        // 11942: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 11945: lload           15
        // 11947: iconst_3       
        // 11948: anewarray       Ljava/lang/Object;
        // 11951: dup_x2         
        // 11952: dup_x2         
        // 11953: pop            
        // 11954: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 11957: iconst_2       
        // 11958: swap           
        // 11959: aastore        
        // 11960: dup_x1         
        // 11961: swap           
        // 11962: iconst_1       
        // 11963: swap           
        // 11964: aastore        
        // 11965: dup_x1         
        // 11966: swap           
        // 11967: iconst_0       
        // 11968: swap           
        // 11969: aastore        
        // 11970: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 11973: goto            11980
        // 11976: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 11979: athrow         
        // 11980: iconst_1       
        // 11981: ireturn        
        // 11982: aload           27
        // 11984: ifnonnull       14825
        // 11987: aload_0        
        // 11988: aload_1        
        // 11989: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 11992: lload           15
        // 11994: iconst_3       
        // 11995: anewarray       Ljava/lang/Object;
        // 11998: dup_x2         
        // 11999: dup_x2         
        // 12000: pop            
        // 12001: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12004: iconst_2       
        // 12005: swap           
        // 12006: aastore        
        // 12007: dup_x1         
        // 12008: swap           
        // 12009: iconst_1       
        // 12010: swap           
        // 12011: aastore        
        // 12012: dup_x1         
        // 12013: swap           
        // 12014: iconst_0       
        // 12015: swap           
        // 12016: aastore        
        // 12017: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12020: iconst_1       
        // 12021: goto            12028
        // 12024: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12027: athrow         
        // 12028: ireturn        
        // 12029: aload           4
        // 12031: iconst_0       
        // 12032: aaload         
        // 12033: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12036: astore          121
        // 12038: aload           121
        // 12040: bipush          71
        // 12042: aaload         
        // 12043: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 12046: aload           27
        // 12048: ifnull          12515
        // 12051: ifeq            12495
        // 12054: goto            12061
        // 12057: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12060: athrow         
        // 12061: aload_1        
        // 12062: checkcast       Lorg/bukkit/entity/Player;
        // 12065: astore          29
        // 12067: aload           29
        // 12069: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        // 12074: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12077: sipush          160
        // 12080: aaload         
        // 12081: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 12084: aload           27
        // 12086: ifnull          12164
        // 12089: ifne            12137
        // 12092: goto            12099
        // 12095: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12098: athrow         
        // 12099: aload           29
        // 12101: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        // 12106: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12109: bipush          90
        // 12111: aaload         
        // 12112: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        // 12115: aload           27
        // 12117: ifnull          12164
        // 12120: goto            12127
        // 12123: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12126: athrow         
        // 12127: ifeq            12446
        // 12130: goto            12137
        // 12133: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12136: athrow         
        // 12137: aload           29
        // 12139: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        // 12144: invokevirtual   java/net/InetSocketAddress.toString:()Ljava/lang/String;
        // 12147: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12150: sipush          164
        // 12153: aaload         
        // 12154: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        // 12157: goto            12164
        // 12160: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12163: athrow         
        // 12164: ifeq            12446
        // 12167: aload_0        
        // 12168: aload_1        
        // 12169: lload           7
        // 12171: iconst_2       
        // 12172: anewarray       Ljava/lang/Object;
        // 12175: dup_x2         
        // 12176: dup_x2         
        // 12177: pop            
        // 12178: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12181: iconst_1       
        // 12182: swap           
        // 12183: aastore        
        // 12184: dup_x1         
        // 12185: swap           
        // 12186: iconst_0       
        // 12187: swap           
        // 12188: aastore        
        // 12189: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 12192: aload_0        
        // 12193: aload_1        
        // 12194: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12197: bipush          25
        // 12199: aaload         
        // 12200: lload           15
        // 12202: iconst_3       
        // 12203: anewarray       Ljava/lang/Object;
        // 12206: dup_x2         
        // 12207: dup_x2         
        // 12208: pop            
        // 12209: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12212: iconst_2       
        // 12213: swap           
        // 12214: aastore        
        // 12215: dup_x1         
        // 12216: swap           
        // 12217: iconst_1       
        // 12218: swap           
        // 12219: aastore        
        // 12220: dup_x1         
        // 12221: swap           
        // 12222: iconst_0       
        // 12223: swap           
        // 12224: aastore        
        // 12225: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12228: aload_0        
        // 12229: aload_1        
        // 12230: new             Ljava/lang/StringBuilder;
        // 12233: dup            
        // 12234: invokespecial   java/lang/StringBuilder.<init>:()V
        // 12237: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12240: sipush          150
        // 12243: aaload         
        // 12244: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12247: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 12250: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_O:()Ljava/lang/String;
        // 12253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12256: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 12259: lload           15
        // 12261: iconst_3       
        // 12262: anewarray       Ljava/lang/Object;
        // 12265: dup_x2         
        // 12266: dup_x2         
        // 12267: pop            
        // 12268: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12271: iconst_2       
        // 12272: swap           
        // 12273: aastore        
        // 12274: dup_x1         
        // 12275: swap           
        // 12276: iconst_1       
        // 12277: swap           
        // 12278: aastore        
        // 12279: dup_x1         
        // 12280: swap           
        // 12281: iconst_0       
        // 12282: swap           
        // 12283: aastore        
        // 12284: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12287: aload_0        
        // 12288: aload_1        
        // 12289: new             Ljava/lang/StringBuilder;
        // 12292: dup            
        // 12293: invokespecial   java/lang/StringBuilder.<init>:()V
        // 12296: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12299: bipush          44
        // 12301: aaload         
        // 12302: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12305: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 12308: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_P:()Ljava/lang/String;
        // 12311: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12314: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 12317: lload           15
        // 12319: iconst_3       
        // 12320: anewarray       Ljava/lang/Object;
        // 12323: dup_x2         
        // 12324: dup_x2         
        // 12325: pop            
        // 12326: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12329: iconst_2       
        // 12330: swap           
        // 12331: aastore        
        // 12332: dup_x1         
        // 12333: swap           
        // 12334: iconst_1       
        // 12335: swap           
        // 12336: aastore        
        // 12337: dup_x1         
        // 12338: swap           
        // 12339: iconst_0       
        // 12340: swap           
        // 12341: aastore        
        // 12342: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12345: aload_0        
        // 12346: aload_1        
        // 12347: new             Ljava/lang/StringBuilder;
        // 12350: dup            
        // 12351: invokespecial   java/lang/StringBuilder.<init>:()V
        // 12354: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12357: bipush          115
        // 12359: aaload         
        // 12360: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12363: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 12366: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_O:()Ljava/lang/String;
        // 12369: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12372: ldc_w           "/"
        // 12375: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 12378: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 12381: lload           15
        // 12383: iconst_3       
        // 12384: anewarray       Ljava/lang/Object;
        // 12387: dup_x2         
        // 12388: dup_x2         
        // 12389: pop            
        // 12390: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12393: iconst_2       
        // 12394: swap           
        // 12395: aastore        
        // 12396: dup_x1         
        // 12397: swap           
        // 12398: iconst_1       
        // 12399: swap           
        // 12400: aastore        
        // 12401: dup_x1         
        // 12402: swap           
        // 12403: iconst_0       
        // 12404: swap           
        // 12405: aastore        
        // 12406: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12409: aload_0        
        // 12410: aload_1        
        // 12411: lload           7
        // 12413: iconst_2       
        // 12414: anewarray       Ljava/lang/Object;
        // 12417: dup_x2         
        // 12418: dup_x2         
        // 12419: pop            
        // 12420: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12423: iconst_1       
        // 12424: swap           
        // 12425: aastore        
        // 12426: dup_x1         
        // 12427: swap           
        // 12428: iconst_0       
        // 12429: swap           
        // 12430: aastore        
        // 12431: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 12434: aload           27
        // 12436: ifnonnull       12490
        // 12439: goto            12446
        // 12442: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12445: athrow         
        // 12446: aload_0        
        // 12447: aload_1        
        // 12448: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12451: sipush          128
        // 12454: aaload         
        // 12455: lload           15
        // 12457: iconst_3       
        // 12458: anewarray       Ljava/lang/Object;
        // 12461: dup_x2         
        // 12462: dup_x2         
        // 12463: pop            
        // 12464: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12467: iconst_2       
        // 12468: swap           
        // 12469: aastore        
        // 12470: dup_x1         
        // 12471: swap           
        // 12472: iconst_1       
        // 12473: swap           
        // 12474: aastore        
        // 12475: dup_x1         
        // 12476: swap           
        // 12477: iconst_0       
        // 12478: swap           
        // 12479: aastore        
        // 12480: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12483: goto            12490
        // 12486: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12489: athrow         
        // 12490: aload           27
        // 12492: ifnonnull       14825
        // 12495: aload           4
        // 12497: iconst_0       
        // 12498: aaload         
        // 12499: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12502: bipush          113
        // 12504: aaload         
        // 12505: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 12508: goto            12515
        // 12511: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12514: athrow         
        // 12515: aload           27
        // 12517: ifnull          13002
        // 12520: ifeq            12985
        // 12523: goto            12530
        // 12526: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12529: athrow         
        // 12530: aload_1        
        // 12531: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12534: bipush          31
        // 12536: aaload         
        // 12537: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 12542: aload           27
        // 12544: ifnull          12984
        // 12547: goto            12554
        // 12550: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12553: athrow         
        // 12554: ifeq            12943
        // 12557: goto            12564
        // 12560: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12563: athrow         
        // 12564: aload           4
        // 12566: aload           27
        // 12568: ifnull          12644
        // 12571: goto            12578
        // 12574: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12577: athrow         
        // 12578: arraylength    
        // 12579: iconst_1       
        // 12580: if_icmpne       12635
        // 12583: goto            12590
        // 12586: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12589: athrow         
        // 12590: aload_0        
        // 12591: aload_1        
        // 12592: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_i5:Ljava/lang/String;
        // 12595: lload           15
        // 12597: iconst_3       
        // 12598: anewarray       Ljava/lang/Object;
        // 12601: dup_x2         
        // 12602: dup_x2         
        // 12603: pop            
        // 12604: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12607: iconst_2       
        // 12608: swap           
        // 12609: aastore        
        // 12610: dup_x1         
        // 12611: swap           
        // 12612: iconst_1       
        // 12613: swap           
        // 12614: aastore        
        // 12615: dup_x1         
        // 12616: swap           
        // 12617: iconst_0       
        // 12618: swap           
        // 12619: aastore        
        // 12620: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12623: aload           27
        // 12625: ifnonnull       14825
        // 12628: goto            12635
        // 12631: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12634: athrow         
        // 12635: aload           4
        // 12637: goto            12644
        // 12640: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12643: athrow         
        // 12644: iconst_1       
        // 12645: aaload         
        // 12646: astore          29
        // 12648: aload           29
        // 12650: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        // 12653: astore          30
        // 12655: aload           27
        // 12657: ifnull          12936
        // 12660: aload           30
        // 12662: ifnull          12896
        // 12665: goto            12672
        // 12668: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12671: athrow         
        // 12672: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 12675: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        // 12678: aload           30
        // 12680: iconst_1       
        // 12681: anewarray       Ljava/lang/Object;
        // 12684: dup_x1         
        // 12685: swap           
        // 12686: iconst_0       
        // 12687: swap           
        // 12688: aastore        
        // 12689: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        // 12692: astore          31
        // 12694: aload           27
        // 12696: ifnull          12889
        // 12699: aload           31
        // 12701: ifnull          12849
        // 12704: goto            12711
        // 12707: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12710: athrow         
        // 12711: invokestatic    java/lang/System.currentTimeMillis:()J
        // 12714: lstore          32
        // 12716: aload           31
        // 12718: iconst_0       
        // 12719: anewarray       Ljava/lang/Object;
        // 12722: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        // 12725: iconst_0       
        // 12726: anewarray       Ljava/lang/Object;
        // 12729: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_H:([Ljava/lang/Object;)J
        // 12732: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        // 12735: astore          34
        // 12737: aload           31
        // 12739: iconst_0       
        // 12740: anewarray       Ljava/lang/Object;
        // 12743: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        // 12746: iconst_0       
        // 12747: anewarray       Ljava/lang/Object;
        // 12750: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_m:([Ljava/lang/Object;)I
        // 12753: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 12756: astore          35
        // 12758: lload           32
        // 12760: aload           31
        // 12762: iconst_0       
        // 12763: anewarray       Ljava/lang/Object;
        // 12766: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        // 12769: iconst_0       
        // 12770: anewarray       Ljava/lang/Object;
        // 12773: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_n:([Ljava/lang/Object;)J
        // 12776: lsub           
        // 12777: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        // 12780: astore          36
        // 12782: aload           31
        // 12784: iconst_0       
        // 12785: anewarray       Ljava/lang/Object;
        // 12788: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        // 12791: iconst_0       
        // 12792: anewarray       Ljava/lang/Object;
        // 12795: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        // 12798: invokestatic    java/lang/Long.toString:(J)Ljava/lang/String;
        // 12801: astore          37
        // 12803: aload           31
        // 12805: iconst_0       
        // 12806: anewarray       Ljava/lang/Object;
        // 12809: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan__:([Ljava/lang/Object;)I
        // 12812: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 12815: astore          38
        // 12817: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iC:Ljava/util/List;
        // 12820: aload_0        
        // 12821: aload_1        
        // 12822: aload           30
        // 12824: aload           34
        // 12826: aload           35
        // 12828: aload           38
        // 12830: aload           36
        // 12832: aload           37
        // 12834: invokedynamic   BootstrapMethod #15, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;Lorg/bukkit/entity/Player;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/function/Consumer;
        // 12839: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        // 12844: aload           27
        // 12846: ifnonnull       12891
        // 12849: aload_0        
        // 12850: aload_1        
        // 12851: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 12854: lload           15
        // 12856: iconst_3       
        // 12857: anewarray       Ljava/lang/Object;
        // 12860: dup_x2         
        // 12861: dup_x2         
        // 12862: pop            
        // 12863: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12866: iconst_2       
        // 12867: swap           
        // 12868: aastore        
        // 12869: dup_x1         
        // 12870: swap           
        // 12871: iconst_1       
        // 12872: swap           
        // 12873: aastore        
        // 12874: dup_x1         
        // 12875: swap           
        // 12876: iconst_0       
        // 12877: swap           
        // 12878: aastore        
        // 12879: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12882: goto            12889
        // 12885: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12888: athrow         
        // 12889: iconst_1       
        // 12890: ireturn        
        // 12891: aload           27
        // 12893: ifnonnull       12938
        // 12896: aload_0        
        // 12897: aload_1        
        // 12898: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 12901: lload           15
        // 12903: iconst_3       
        // 12904: anewarray       Ljava/lang/Object;
        // 12907: dup_x2         
        // 12908: dup_x2         
        // 12909: pop            
        // 12910: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12913: iconst_2       
        // 12914: swap           
        // 12915: aastore        
        // 12916: dup_x1         
        // 12917: swap           
        // 12918: iconst_1       
        // 12919: swap           
        // 12920: aastore        
        // 12921: dup_x1         
        // 12922: swap           
        // 12923: iconst_0       
        // 12924: swap           
        // 12925: aastore        
        // 12926: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12929: goto            12936
        // 12932: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12935: athrow         
        // 12936: iconst_1       
        // 12937: ireturn        
        // 12938: aload           27
        // 12940: ifnonnull       14825
        // 12943: aload_0        
        // 12944: aload_1        
        // 12945: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 12948: lload           15
        // 12950: iconst_3       
        // 12951: anewarray       Ljava/lang/Object;
        // 12954: dup_x2         
        // 12955: dup_x2         
        // 12956: pop            
        // 12957: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 12960: iconst_2       
        // 12961: swap           
        // 12962: aastore        
        // 12963: dup_x1         
        // 12964: swap           
        // 12965: iconst_1       
        // 12966: swap           
        // 12967: aastore        
        // 12968: dup_x1         
        // 12969: swap           
        // 12970: iconst_0       
        // 12971: swap           
        // 12972: aastore        
        // 12973: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 12976: iconst_1       
        // 12977: goto            12984
        // 12980: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 12983: athrow         
        // 12984: ireturn        
        // 12985: aload           4
        // 12987: iconst_0       
        // 12988: aaload         
        // 12989: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 12992: astore          121
        // 12994: aload           121
        // 12996: bipush          59
        // 12998: aaload         
        // 12999: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 13002: aload           27
        // 13004: ifnull          13756
        // 13007: ifeq            13739
        // 13010: goto            13017
        // 13013: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13016: athrow         
        // 13017: aload_1        
        // 13018: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13021: bipush          19
        // 13023: aaload         
        // 13024: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 13029: aload           27
        // 13031: ifnull          13738
        // 13034: goto            13041
        // 13037: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13040: athrow         
        // 13041: ifeq            13697
        // 13044: goto            13051
        // 13047: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13050: athrow         
        // 13051: aload_0        
        // 13052: aload_1        
        // 13053: lload           7
        // 13055: iconst_2       
        // 13056: anewarray       Ljava/lang/Object;
        // 13059: dup_x2         
        // 13060: dup_x2         
        // 13061: pop            
        // 13062: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13065: iconst_1       
        // 13066: swap           
        // 13067: aastore        
        // 13068: dup_x1         
        // 13069: swap           
        // 13070: iconst_0       
        // 13071: swap           
        // 13072: aastore        
        // 13073: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 13076: aload_0        
        // 13077: aload_1        
        // 13078: new             Ljava/lang/StringBuilder;
        // 13081: dup            
        // 13082: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13085: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13088: bipush          95
        // 13090: aaload         
        // 13091: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13094: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13097: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        // 13100: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDescription:()Lorg/bukkit/plugin/PluginDescriptionFile;
        // 13103: invokevirtual   org/bukkit/plugin/PluginDescriptionFile.getVersion:()Ljava/lang/String;
        // 13106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13109: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13112: lload           15
        // 13114: iconst_3       
        // 13115: anewarray       Ljava/lang/Object;
        // 13118: dup_x2         
        // 13119: dup_x2         
        // 13120: pop            
        // 13121: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13124: iconst_2       
        // 13125: swap           
        // 13126: aastore        
        // 13127: dup_x1         
        // 13128: swap           
        // 13129: iconst_1       
        // 13130: swap           
        // 13131: aastore        
        // 13132: dup_x1         
        // 13133: swap           
        // 13134: iconst_0       
        // 13135: swap           
        // 13136: aastore        
        // 13137: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13140: aload_0        
        // 13141: aload_1        
        // 13142: new             Ljava/lang/StringBuilder;
        // 13145: dup            
        // 13146: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13149: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13152: bipush          69
        // 13154: aaload         
        // 13155: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13158: iconst_0       
        // 13159: anewarray       Ljava/lang/Object;
        // 13162: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_f:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        // 13165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 13168: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13171: lload           15
        // 13173: iconst_3       
        // 13174: anewarray       Ljava/lang/Object;
        // 13177: dup_x2         
        // 13178: dup_x2         
        // 13179: pop            
        // 13180: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13183: iconst_2       
        // 13184: swap           
        // 13185: aastore        
        // 13186: dup_x1         
        // 13187: swap           
        // 13188: iconst_1       
        // 13189: swap           
        // 13190: aastore        
        // 13191: dup_x1         
        // 13192: swap           
        // 13193: iconst_0       
        // 13194: swap           
        // 13195: aastore        
        // 13196: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13199: aload_0        
        // 13200: aload_1        
        // 13201: new             Ljava/lang/StringBuilder;
        // 13204: dup            
        // 13205: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13208: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13211: bipush          127
        // 13213: aaload         
        // 13214: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13217: invokestatic    org/bukkit/Bukkit.getVersion:()Ljava/lang/String;
        // 13220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13223: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13226: lload           15
        // 13228: iconst_3       
        // 13229: anewarray       Ljava/lang/Object;
        // 13232: dup_x2         
        // 13233: dup_x2         
        // 13234: pop            
        // 13235: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13238: iconst_2       
        // 13239: swap           
        // 13240: aastore        
        // 13241: dup_x1         
        // 13242: swap           
        // 13243: iconst_1       
        // 13244: swap           
        // 13245: aastore        
        // 13246: dup_x1         
        // 13247: swap           
        // 13248: iconst_0       
        // 13249: swap           
        // 13250: aastore        
        // 13251: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13254: aload_0        
        // 13255: aload_1        
        // 13256: new             Ljava/lang/StringBuilder;
        // 13259: dup            
        // 13260: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13263: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13266: sipush          157
        // 13269: aaload         
        // 13270: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13273: lload           11
        // 13275: iconst_1       
        // 13276: anewarray       Ljava/lang/Object;
        // 13279: dup_x2         
        // 13280: dup_x2         
        // 13281: pop            
        // 13282: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13285: iconst_0       
        // 13286: swap           
        // 13287: aastore        
        // 13288: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        // 13291: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        // 13294: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13297: lload           15
        // 13299: iconst_3       
        // 13300: anewarray       Ljava/lang/Object;
        // 13303: dup_x2         
        // 13304: dup_x2         
        // 13305: pop            
        // 13306: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13309: iconst_2       
        // 13310: swap           
        // 13311: aastore        
        // 13312: dup_x1         
        // 13313: swap           
        // 13314: iconst_1       
        // 13315: swap           
        // 13316: aastore        
        // 13317: dup_x1         
        // 13318: swap           
        // 13319: iconst_0       
        // 13320: swap           
        // 13321: aastore        
        // 13322: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13325: aload_0        
        // 13326: aload_1        
        // 13327: new             Ljava/lang/StringBuilder;
        // 13330: dup            
        // 13331: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13334: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13337: sipush          151
        // 13340: aaload         
        // 13341: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13344: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13347: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_O:()Ljava/lang/String;
        // 13350: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13353: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13356: lload           15
        // 13358: iconst_3       
        // 13359: anewarray       Ljava/lang/Object;
        // 13362: dup_x2         
        // 13363: dup_x2         
        // 13364: pop            
        // 13365: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13368: iconst_2       
        // 13369: swap           
        // 13370: aastore        
        // 13371: dup_x1         
        // 13372: swap           
        // 13373: iconst_1       
        // 13374: swap           
        // 13375: aastore        
        // 13376: dup_x1         
        // 13377: swap           
        // 13378: iconst_0       
        // 13379: swap           
        // 13380: aastore        
        // 13381: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13384: aload_0        
        // 13385: aload_1        
        // 13386: new             Ljava/lang/StringBuilder;
        // 13389: dup            
        // 13390: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13393: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13396: bipush          75
        // 13398: aaload         
        // 13399: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13402: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13405: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_P:()Ljava/lang/String;
        // 13408: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13411: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13414: lload           15
        // 13416: iconst_3       
        // 13417: anewarray       Ljava/lang/Object;
        // 13420: dup_x2         
        // 13421: dup_x2         
        // 13422: pop            
        // 13423: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13426: iconst_2       
        // 13427: swap           
        // 13428: aastore        
        // 13429: dup_x1         
        // 13430: swap           
        // 13431: iconst_1       
        // 13432: swap           
        // 13433: aastore        
        // 13434: dup_x1         
        // 13435: swap           
        // 13436: iconst_0       
        // 13437: swap           
        // 13438: aastore        
        // 13439: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13442: aload_0        
        // 13443: aload_1        
        // 13444: ldc_w           ""
        // 13447: lload           15
        // 13449: iconst_3       
        // 13450: anewarray       Ljava/lang/Object;
        // 13453: dup_x2         
        // 13454: dup_x2         
        // 13455: pop            
        // 13456: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13459: iconst_2       
        // 13460: swap           
        // 13461: aastore        
        // 13462: dup_x1         
        // 13463: swap           
        // 13464: iconst_1       
        // 13465: swap           
        // 13466: aastore        
        // 13467: dup_x1         
        // 13468: swap           
        // 13469: iconst_0       
        // 13470: swap           
        // 13471: aastore        
        // 13472: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13475: aload_0        
        // 13476: aload_1        
        // 13477: new             Ljava/lang/StringBuilder;
        // 13480: dup            
        // 13481: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13484: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13487: sipush          158
        // 13490: aaload         
        // 13491: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13494: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13497: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Ljava/util/concurrent/ExecutorService;
        // 13500: checkcast       Ljava/util/concurrent/ThreadPoolExecutor;
        // 13503: invokevirtual   java/util/concurrent/ThreadPoolExecutor.getQueue:()Ljava/util/concurrent/BlockingQueue;
        // 13506: invokeinterface java/util/concurrent/BlockingQueue.size:()I
        // 13511: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        // 13514: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13517: lload           15
        // 13519: iconst_3       
        // 13520: anewarray       Ljava/lang/Object;
        // 13523: dup_x2         
        // 13524: dup_x2         
        // 13525: pop            
        // 13526: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13529: iconst_2       
        // 13530: swap           
        // 13531: aastore        
        // 13532: dup_x1         
        // 13533: swap           
        // 13534: iconst_1       
        // 13535: swap           
        // 13536: aastore        
        // 13537: dup_x1         
        // 13538: swap           
        // 13539: iconst_0       
        // 13540: swap           
        // 13541: aastore        
        // 13542: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13545: aload_0        
        // 13546: aload_1        
        // 13547: new             Ljava/lang/StringBuilder;
        // 13550: dup            
        // 13551: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13554: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13557: iconst_5       
        // 13558: aaload         
        // 13559: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13562: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13565: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_j:()I
        // 13568: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        // 13571: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13574: lload           15
        // 13576: iconst_3       
        // 13577: anewarray       Ljava/lang/Object;
        // 13580: dup_x2         
        // 13581: dup_x2         
        // 13582: pop            
        // 13583: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13586: iconst_2       
        // 13587: swap           
        // 13588: aastore        
        // 13589: dup_x1         
        // 13590: swap           
        // 13591: iconst_1       
        // 13592: swap           
        // 13593: aastore        
        // 13594: dup_x1         
        // 13595: swap           
        // 13596: iconst_0       
        // 13597: swap           
        // 13598: aastore        
        // 13599: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13602: aload_0        
        // 13603: aload_1        
        // 13604: new             Ljava/lang/StringBuilder;
        // 13607: dup            
        // 13608: invokespecial   java/lang/StringBuilder.<init>:()V
        // 13611: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13614: bipush          105
        // 13616: aaload         
        // 13617: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13620: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13623: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_B:()I
        // 13626: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        // 13629: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        // 13632: lload           15
        // 13634: iconst_3       
        // 13635: anewarray       Ljava/lang/Object;
        // 13638: dup_x2         
        // 13639: dup_x2         
        // 13640: pop            
        // 13641: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13644: iconst_2       
        // 13645: swap           
        // 13646: aastore        
        // 13647: dup_x1         
        // 13648: swap           
        // 13649: iconst_1       
        // 13650: swap           
        // 13651: aastore        
        // 13652: dup_x1         
        // 13653: swap           
        // 13654: iconst_0       
        // 13655: swap           
        // 13656: aastore        
        // 13657: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13660: aload_0        
        // 13661: aload_1        
        // 13662: lload           7
        // 13664: iconst_2       
        // 13665: anewarray       Ljava/lang/Object;
        // 13668: dup_x2         
        // 13669: dup_x2         
        // 13670: pop            
        // 13671: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13674: iconst_1       
        // 13675: swap           
        // 13676: aastore        
        // 13677: dup_x1         
        // 13678: swap           
        // 13679: iconst_0       
        // 13680: swap           
        // 13681: aastore        
        // 13682: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_C:([Ljava/lang/Object;)V
        // 13685: aload           27
        // 13687: ifnonnull       14825
        // 13690: goto            13697
        // 13693: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13696: athrow         
        // 13697: aload_0        
        // 13698: aload_1        
        // 13699: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 13702: lload           15
        // 13704: iconst_3       
        // 13705: anewarray       Ljava/lang/Object;
        // 13708: dup_x2         
        // 13709: dup_x2         
        // 13710: pop            
        // 13711: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13714: iconst_2       
        // 13715: swap           
        // 13716: aastore        
        // 13717: dup_x1         
        // 13718: swap           
        // 13719: iconst_1       
        // 13720: swap           
        // 13721: aastore        
        // 13722: dup_x1         
        // 13723: swap           
        // 13724: iconst_0       
        // 13725: swap           
        // 13726: aastore        
        // 13727: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13730: iconst_1       
        // 13731: goto            13738
        // 13734: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13737: athrow         
        // 13738: ireturn        
        // 13739: aload           4
        // 13741: iconst_0       
        // 13742: aaload         
        // 13743: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13746: astore          121
        // 13748: aload           121
        // 13750: bipush          88
        // 13752: aaload         
        // 13753: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        // 13756: aload           27
        // 13758: ifnull          14824
        // 13761: ifeq            14790
        // 13764: goto            13771
        // 13767: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13770: athrow         
        // 13771: aload_1        
        // 13772: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13775: bipush          72
        // 13777: aaload         
        // 13778: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        // 13783: aload           27
        // 13785: ifnull          14789
        // 13788: goto            13795
        // 13791: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13794: athrow         
        // 13795: ifeq            14748
        // 13798: goto            13805
        // 13801: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13804: athrow         
        // 13805: aload           4
        // 13807: aload           27
        // 13809: ifnull          13885
        // 13812: goto            13819
        // 13815: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13818: athrow         
        // 13819: arraylength    
        // 13820: iconst_1       
        // 13821: if_icmpne       13876
        // 13824: goto            13831
        // 13827: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13830: athrow         
        // 13831: aload_0        
        // 13832: aload_1        
        // 13833: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iX:Ljava/lang/String;
        // 13836: lload           15
        // 13838: iconst_3       
        // 13839: anewarray       Ljava/lang/Object;
        // 13842: dup_x2         
        // 13843: dup_x2         
        // 13844: pop            
        // 13845: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 13848: iconst_2       
        // 13849: swap           
        // 13850: aastore        
        // 13851: dup_x1         
        // 13852: swap           
        // 13853: iconst_1       
        // 13854: swap           
        // 13855: aastore        
        // 13856: dup_x1         
        // 13857: swap           
        // 13858: iconst_0       
        // 13859: swap           
        // 13860: aastore        
        // 13861: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 13864: aload           27
        // 13866: ifnonnull       14825
        // 13869: goto            13876
        // 13872: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13875: athrow         
        // 13876: aload           4
        // 13878: goto            13885
        // 13881: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13884: athrow         
        // 13885: iconst_1       
        // 13886: aaload         
        // 13887: astore          29
        // 13889: aload           29
        // 13891: invokestatic    org/bukkit/Bukkit.getPlayer:(Ljava/lang/String;)Lorg/bukkit/entity/Player;
        // 13894: astore          30
        // 13896: aload           27
        // 13898: ifnull          14741
        // 13901: aload           30
        // 13903: ifnull          14701
        // 13906: goto            13913
        // 13909: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13912: athrow         
        // 13913: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        // 13916: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        // 13919: aload           30
        // 13921: iconst_1       
        // 13922: anewarray       Ljava/lang/Object;
        // 13925: dup_x1         
        // 13926: swap           
        // 13927: iconst_0       
        // 13928: swap           
        // 13929: aastore        
        // 13930: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        // 13933: astore          31
        // 13935: aload           31
        // 13937: ifnull          14696
        // 13940: iconst_0       
        // 13941: anewarray       Ljava/lang/Object;
        // 13944: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        // 13947: ifeq            14330
        // 13950: goto            13957
        // 13953: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13956: athrow         
        // 13957: aload           31
        // 13959: aload           27
        // 13961: ifnull          14000
        // 13964: goto            13971
        // 13967: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13970: athrow         
        // 13971: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        // 13974: ifnonnull       13998
        // 13977: goto            13984
        // 13980: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13983: athrow         
        // 13984: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 13987: sipush          167
        // 13990: aaload         
        // 13991: goto            14003
        // 13994: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 13997: athrow         
        // 13998: aload           31
        // 14000: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        // 14003: astore          32
        // 14005: aload           31
        // 14007: iconst_0       
        // 14008: anewarray       Ljava/lang/Object;
        // 14011: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        // 14014: iconst_0       
        // 14015: anewarray       Ljava/lang/Object;
        // 14018: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        // 14021: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14024: astore          33
        // 14026: aload           31
        // 14028: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        // 14031: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14034: astore          34
        // 14036: aload           31
        // 14038: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        // 14041: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14044: astore          35
        // 14046: aload           31
        // 14048: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getMovementViolations:()I
        // 14051: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14054: astore          36
        // 14056: aload           31
        // 14058: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getPlayerViolations:()I
        // 14061: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14064: astore          37
        // 14066: aload           31
        // 14068: iconst_0       
        // 14069: anewarray       Ljava/lang/Object;
        // 14072: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        // 14075: lload           9
        // 14077: iconst_2       
        // 14078: anewarray       Ljava/lang/Object;
        // 14081: dup_x2         
        // 14082: dup_x2         
        // 14083: pop            
        // 14084: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 14087: iconst_1       
        // 14088: swap           
        // 14089: aastore        
        // 14090: dup_x1         
        // 14091: swap           
        // 14092: iconst_0       
        // 14093: swap           
        // 14094: aastore        
        // 14095: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        // 14098: astore          38
        // 14100: aload           31
        // 14102: iconst_0       
        // 14103: anewarray       Ljava/lang/Object;
        // 14106: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        // 14109: iconst_0       
        // 14110: anewarray       Ljava/lang/Object;
        // 14113: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        // 14116: iconst_1       
        // 14117: anewarray       Ljava/lang/Object;
        // 14120: dup_x2         
        // 14121: dup_x2         
        // 14122: pop            
        // 14123: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        // 14126: iconst_0       
        // 14127: swap           
        // 14128: aastore        
        // 14129: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        // 14132: astore          39
        // 14134: aload           31
        // 14136: iconst_0       
        // 14137: anewarray       Ljava/lang/Object;
        // 14140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        // 14143: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        // 14148: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        // 14151: astore          40
        // 14153: aload           31
        // 14155: iconst_0       
        // 14156: anewarray       Ljava/lang/Object;
        // 14159: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14162: iconst_0       
        // 14163: anewarray       Ljava/lang/Object;
        // 14166: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        // 14169: aload           27
        // 14171: ifnull          14214
        // 14174: ifnonnull       14198
        // 14177: goto            14184
        // 14180: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14183: athrow         
        // 14184: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 14187: sipush          130
        // 14190: aaload         
        // 14191: goto            14217
        // 14194: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14197: athrow         
        // 14198: aload           31
        // 14200: iconst_0       
        // 14201: anewarray       Ljava/lang/Object;
        // 14204: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14207: iconst_0       
        // 14208: anewarray       Ljava/lang/Object;
        // 14211: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        // 14214: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        // 14217: astore          41
        // 14219: aload           31
        // 14221: iconst_0       
        // 14222: anewarray       Ljava/lang/Object;
        // 14225: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14228: iconst_0       
        // 14229: anewarray       Ljava/lang/Object;
        // 14232: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        // 14235: aload           27
        // 14237: ifnull          14279
        // 14240: ifnonnull       14263
        // 14243: goto            14250
        // 14246: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14249: athrow         
        // 14250: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 14253: bipush          77
        // 14255: aaload         
        // 14256: goto            14282
        // 14259: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14262: athrow         
        // 14263: aload           31
        // 14265: iconst_0       
        // 14266: anewarray       Ljava/lang/Object;
        // 14269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14272: iconst_0       
        // 14273: anewarray       Ljava/lang/Object;
        // 14276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        // 14279: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        // 14282: astore          42
        // 14284: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yg:Ljava/util/List;
        // 14287: aload_0        
        // 14288: aload_1        
        // 14289: aload           29
        // 14291: aload           32
        // 14293: aload           39
        // 14295: aload           40
        // 14297: aload           31
        // 14299: aload           41
        // 14301: aload           42
        // 14303: aload           38
        // 14305: aload           34
        // 14307: aload           35
        // 14309: aload           36
        // 14311: aload           37
        // 14313: aload           33
        // 14315: invokedynamic   BootstrapMethod #16, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lme/frep/vulcan/spigot/Vulcan_eR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/function/Consumer;
        // 14320: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        // 14325: aload           27
        // 14327: ifnonnull       14696
        // 14330: aload           31
        // 14332: aload           27
        // 14334: ifnull          14372
        // 14337: goto            14344
        // 14340: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14343: athrow         
        // 14344: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        // 14347: ifnonnull       14370
        // 14350: goto            14357
        // 14353: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14356: athrow         
        // 14357: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 14360: bipush          116
        // 14362: aaload         
        // 14363: goto            14375
        // 14366: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14369: athrow         
        // 14370: aload           31
        // 14372: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        // 14375: astore          32
        // 14377: aload           31
        // 14379: iconst_0       
        // 14380: anewarray       Ljava/lang/Object;
        // 14383: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        // 14386: iconst_0       
        // 14387: anewarray       Ljava/lang/Object;
        // 14390: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        // 14393: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14396: astore          33
        // 14398: aload           31
        // 14400: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        // 14403: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14406: astore          34
        // 14408: aload           31
        // 14410: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        // 14413: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14416: astore          35
        // 14418: aload           31
        // 14420: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getMovementViolations:()I
        // 14423: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14426: astore          36
        // 14428: aload           31
        // 14430: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getPlayerViolations:()I
        // 14433: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        // 14436: astore          37
        // 14438: aload           31
        // 14440: iconst_0       
        // 14441: anewarray       Ljava/lang/Object;
        // 14444: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        // 14447: lload           9
        // 14449: iconst_2       
        // 14450: anewarray       Ljava/lang/Object;
        // 14453: dup_x2         
        // 14454: dup_x2         
        // 14455: pop            
        // 14456: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 14459: iconst_1       
        // 14460: swap           
        // 14461: aastore        
        // 14462: dup_x1         
        // 14463: swap           
        // 14464: iconst_0       
        // 14465: swap           
        // 14466: aastore        
        // 14467: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        // 14470: astore          38
        // 14472: aload           31
        // 14474: iconst_0       
        // 14475: anewarray       Ljava/lang/Object;
        // 14478: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        // 14481: iconst_0       
        // 14482: anewarray       Ljava/lang/Object;
        // 14485: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        // 14488: iconst_1       
        // 14489: anewarray       Ljava/lang/Object;
        // 14492: dup_x2         
        // 14493: dup_x2         
        // 14494: pop            
        // 14495: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        // 14498: iconst_0       
        // 14499: swap           
        // 14500: aastore        
        // 14501: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        // 14504: astore          39
        // 14506: aload           31
        // 14508: iconst_0       
        // 14509: anewarray       Ljava/lang/Object;
        // 14512: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        // 14515: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        // 14520: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        // 14523: astore          40
        // 14525: aload           31
        // 14527: iconst_0       
        // 14528: anewarray       Ljava/lang/Object;
        // 14531: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14534: iconst_0       
        // 14535: anewarray       Ljava/lang/Object;
        // 14538: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        // 14541: aload           27
        // 14543: ifnull          14585
        // 14546: ifnonnull       14569
        // 14549: goto            14556
        // 14552: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14555: athrow         
        // 14556: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 14559: bipush          77
        // 14561: aaload         
        // 14562: goto            14588
        // 14565: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14568: athrow         
        // 14569: aload           31
        // 14571: iconst_0       
        // 14572: anewarray       Ljava/lang/Object;
        // 14575: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14578: iconst_0       
        // 14579: anewarray       Ljava/lang/Object;
        // 14582: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        // 14585: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        // 14588: astore          41
        // 14590: aload           31
        // 14592: iconst_0       
        // 14593: anewarray       Ljava/lang/Object;
        // 14596: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14599: iconst_0       
        // 14600: anewarray       Ljava/lang/Object;
        // 14603: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        // 14606: aload           27
        // 14608: ifnull          14650
        // 14611: ifnonnull       14634
        // 14614: goto            14621
        // 14617: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14620: athrow         
        // 14621: getstatic       me/frep/vulcan/spigot/Vulcan_n.d:[Ljava/lang/String;
        // 14624: bipush          77
        // 14626: aaload         
        // 14627: goto            14653
        // 14630: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14633: athrow         
        // 14634: aload           31
        // 14636: iconst_0       
        // 14637: anewarray       Ljava/lang/Object;
        // 14640: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        // 14643: iconst_0       
        // 14644: anewarray       Ljava/lang/Object;
        // 14647: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        // 14650: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        // 14653: astore          42
        // 14655: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yg:Ljava/util/List;
        // 14658: aload_0        
        // 14659: aload_1        
        // 14660: aload           29
        // 14662: aload           32
        // 14664: aload           39
        // 14666: aload           40
        // 14668: aload           31
        // 14670: aload           41
        // 14672: aload           42
        // 14674: aload           38
        // 14676: aload           34
        // 14678: aload           35
        // 14680: aload           36
        // 14682: aload           37
        // 14684: aload           33
        // 14686: invokedynamic   BootstrapMethod #17, accept:(Lme/frep/vulcan/spigot/Vulcan_n;Lorg/bukkit/command/CommandSender;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lme/frep/vulcan/spigot/Vulcan_eR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/function/Consumer;
        // 14691: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        // 14696: aload           27
        // 14698: ifnonnull       14743
        // 14701: aload_0        
        // 14702: aload_1        
        // 14703: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        // 14706: lload           15
        // 14708: iconst_3       
        // 14709: anewarray       Ljava/lang/Object;
        // 14712: dup_x2         
        // 14713: dup_x2         
        // 14714: pop            
        // 14715: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 14718: iconst_2       
        // 14719: swap           
        // 14720: aastore        
        // 14721: dup_x1         
        // 14722: swap           
        // 14723: iconst_1       
        // 14724: swap           
        // 14725: aastore        
        // 14726: dup_x1         
        // 14727: swap           
        // 14728: iconst_0       
        // 14729: swap           
        // 14730: aastore        
        // 14731: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 14734: goto            14741
        // 14737: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14740: athrow         
        // 14741: iconst_1       
        // 14742: ireturn        
        // 14743: aload           27
        // 14745: ifnonnull       14825
        // 14748: aload_0        
        // 14749: aload_1        
        // 14750: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        // 14753: lload           15
        // 14755: iconst_3       
        // 14756: anewarray       Ljava/lang/Object;
        // 14759: dup_x2         
        // 14760: dup_x2         
        // 14761: pop            
        // 14762: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 14765: iconst_2       
        // 14766: swap           
        // 14767: aastore        
        // 14768: dup_x1         
        // 14769: swap           
        // 14770: iconst_1       
        // 14771: swap           
        // 14772: aastore        
        // 14773: dup_x1         
        // 14774: swap           
        // 14775: iconst_0       
        // 14776: swap           
        // 14777: aastore        
        // 14778: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 14781: iconst_1       
        // 14782: goto            14789
        // 14785: invokestatic    me/frep/vulcan/spigot/Vulcan_n.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        // 14788: athrow         
        // 14789: ireturn        
        // 14790: aload_0        
        // 14791: aload_1        
        // 14792: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M2:Ljava/lang/String;
        // 14795: lload           15
        // 14797: iconst_3       
        // 14798: anewarray       Ljava/lang/Object;
        // 14801: dup_x2         
        // 14802: dup_x2         
        // 14803: pop            
        // 14804: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        // 14807: iconst_2       
        // 14808: swap           
        // 14809: aastore        
        // 14810: dup_x1         
        // 14811: swap           
        // 14812: iconst_1       
        // 14813: swap           
        // 14814: aastore        
        // 14815: dup_x1         
        // 14816: swap           
        // 14817: iconst_0       
        // 14818: swap           
        // 14819: aastore        
        // 14820: invokevirtual   me/frep/vulcan/spigot/Vulcan_n.Vulcan_W:([Ljava/lang/Object;)V
        // 14823: iconst_1       
        // 14824: ireturn        
        // 14825: iconst_1       
        // 14826: ireturn        
        //    StackMapTable: 04 BC FF 00 65 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 01 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 56 07 00 15 03 0C 61 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 56 07 00 15 03 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 FF 00 37 00 17 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 9E 00 00 FF 00 9A 00 18 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 9E 07 00 A8 00 01 07 00 15 FA 00 03 FF 01 28 00 1F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 1F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 00 00 FF 00 11 00 20 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 20 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 00 00 FF 00 11 00 21 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 21 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 22 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 22 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 23 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 23 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 0F 00 24 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 24 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 00 00 FF 00 0F 00 25 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 25 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 00 00 FF 00 0F 00 26 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 26 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 27 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 27 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 28 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 28 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 10 00 29 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 29 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 00 00 FF 00 11 00 2A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 2A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 00 00 FF 00 11 00 2B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 2B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 2C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 2C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 2D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 2D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 0F 00 2E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 2E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 00 00 FF 00 0F 00 2F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 2F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 00 00 FF 00 0F 00 30 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 30 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 31 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 31 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 32 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 32 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 10 00 33 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 33 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 00 00 FF 00 11 00 34 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 34 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 00 00 FF 00 11 00 35 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 35 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 36 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 36 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 37 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 37 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 0F 00 38 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 38 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 00 00 FF 00 0F 00 39 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 39 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 00 00 FF 00 0F 00 3A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 3A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 3B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 3B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 3C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 3C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 10 00 3D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 3D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 00 00 FF 00 11 00 3E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 3E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 00 00 FF 00 11 00 3F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 3F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 40 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 40 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 11 00 41 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 46 07 00 15 43 07 00 71 4A 07 00 15 03 46 07 00 15 43 07 00 71 4D 07 00 15 03 46 07 00 15 43 07 00 71 FF 00 04 00 41 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 00 00 FF 00 0F 00 42 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 42 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 00 00 FF 00 0F 00 43 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 43 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 00 00 FF 00 0F 00 44 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 44 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 45 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 45 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 FF 00 0F 00 46 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 05 00 01 07 00 15 03 41 07 01 31 FF 00 04 00 46 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 00 00 4C 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 47 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 48 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 49 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 4A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 4B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 4C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 4D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 4E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 4F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 50 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 51 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 52 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 53 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 54 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 55 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 56 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 57 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 58 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 59 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 5A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 5B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 5C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 5D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 5E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 5F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 60 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 61 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 62 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 63 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 64 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 65 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 66 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 67 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 68 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 41 07 00 AE 44 07 00 37 FF 00 0E 00 69 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 6A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 6B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 6C 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 0E 00 6D 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 85 07 00 85 07 00 85 07 00 85 07 00 BC 07 00 BC 07 00 BC 07 00 BC 07 01 2F 07 01 2F 07 01 2F 07 01 2F 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 01 31 07 01 31 07 01 31 07 01 31 07 01 31 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 AE 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 45 07 00 15 03 48 07 00 71 45 07 00 37 FF 00 65 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 6C 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 63 07 00 15 03 01 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 FF 00 15 00 19 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 01 5B 07 01 64 01 01 00 00 FF 00 3C 00 1A 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 01 5B 07 01 64 01 01 07 01 5E 00 01 07 00 15 43 01 45 07 00 15 03 4F 07 00 15 03 02 FA 00 04 FF 00 AA 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 00 63 07 00 15 03 FF 00 01 00 19 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 01 5B 07 01 64 01 01 00 00 FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 6E 07 00 15 03 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 62 07 00 15 03 41 07 00 38 FF 00 13 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 01 99 01 01 00 00 FF 00 5A 00 19 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 01 99 01 01 07 01 9D 07 01 9B 07 00 37 00 01 07 00 15 43 01 45 07 00 15 03 F7 00 3F 07 00 15 03 02 F8 00 04 FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 51 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 4B 07 00 15 43 01 45 07 00 15 03 FF 00 28 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 AE 07 00 A8 00 01 07 00 15 03 63 07 00 15 03 01 56 07 00 15 03 F7 00 9E 07 00 15 43 01 00 FC 00 0F 07 00 9E FF 00 35 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 AE 07 00 A8 07 00 9E 07 01 C4 00 01 07 00 15 43 01 45 07 00 15 03 55 07 00 15 43 01 5D 07 00 15 03 FA 00 04 61 01 FF 00 00 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 61 01 00 61 01 00 50 01 4A 07 00 15 03 52 07 00 15 43 01 45 07 00 15 03 4B 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 6B 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 68 07 00 15 03 46 07 00 15 43 07 00 AE 12 F8 00 04 64 07 00 15 43 01 00 61 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 18 00 13 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 00 01 07 00 15 03 57 07 00 15 43 01 45 07 00 15 03 F7 00 4D 07 00 15 03 64 07 00 15 43 01 00 F9 00 04 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 62 07 00 15 03 41 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 63 07 00 15 03 01 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 62 07 00 15 03 41 07 00 A8 FF 00 1C 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 01 00 01 07 00 15 03 F7 00 9F 07 00 15 03 F7 00 4C 07 00 15 03 FB 00 4F FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 4F 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 63 07 00 15 03 01 FC 00 09 07 00 9E FF 00 2D 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 9E 07 00 37 00 01 07 00 15 43 01 45 07 00 15 03 4F 07 00 15 FF 00 03 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 9E 07 00 37 00 02 07 00 37 07 00 37 48 07 00 15 03 F7 00 54 07 00 15 03 04 4A 07 00 15 FF 00 03 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 9E 07 00 37 00 02 07 00 37 07 00 37 34 FA 00 04 FF 00 13 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 F7 00 4C 07 00 15 03 63 07 00 15 03 01 F8 00 04 4F 07 00 15 43 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 55 07 00 15 03 49 07 00 15 03 6E 07 00 15 03 04 63 07 00 15 03 01 F8 00 04 4F 07 00 15 43 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 FF 00 14 00 16 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 01 00 01 07 00 15 03 62 07 00 15 03 FB 00 66 FC 00 0F 07 00 9E FF 00 25 00 18 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 01 07 00 9E 07 00 64 00 01 07 00 15 03 F7 00 75 07 00 15 03 FA 00 04 F9 00 1D 63 07 00 15 03 FD 00 01 01 07 00 9E F8 00 04 63 07 00 15 03 FE 00 01 07 00 A8 01 07 00 9E FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 FB 00 5F 63 07 00 15 03 FF 00 01 00 6F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 38 00 00 FF 00 04 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 00 63 07 00 15 03 FF 00 01 00 6F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 38 00 00 FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 4F 07 00 15 43 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 43 07 00 15 43 01 6C 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FB 00 4B 63 07 00 15 03 FC 00 01 07 02 9F FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 54 07 00 15 43 01 45 07 00 15 03 FF 00 87 00 6F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 CF 07 01 5B 07 00 9E 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 38 00 00 FF 00 30 00 6F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 CF 07 01 5B 07 00 9E 07 00 37 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 38 00 01 07 00 15 03 79 07 00 15 03 FF 00 04 00 6F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 CF 07 01 5B 07 00 9E 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 38 00 00 FF 00 1D 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 59 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 FC 00 0F 07 00 9E FF 00 32 00 17 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 9E 07 01 C4 00 01 07 00 15 FA 00 03 FB 00 AD FA 00 04 63 07 00 15 03 FC 00 01 07 00 9E F9 00 04 63 07 00 15 03 FD 00 01 07 00 A8 07 00 9E FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 FF 00 21 00 13 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 AE 00 01 07 00 15 03 57 07 00 15 43 01 45 07 00 15 03 56 07 00 15 43 01 F7 01 15 07 00 15 03 67 07 00 15 03 F9 00 04 4F 07 00 15 43 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FF 00 22 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 FB 00 89 63 07 00 15 03 FF 00 01 00 1B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 04 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 00 FF 00 04 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 00 63 07 00 15 03 FF 00 01 00 1B 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 04 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 00 FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 F7 02 81 07 00 15 03 64 07 00 15 43 01 00 50 01 4A 07 00 15 03 53 07 00 15 43 01 45 07 00 15 03 49 07 00 15 43 07 00 38 47 07 00 15 03 68 07 00 15 03 44 07 00 15 43 07 00 38 FF 00 17 00 14 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 00 01 07 00 15 03 FF 00 27 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 01 07 00 15 03 49 07 00 15 43 07 00 A8 48 07 00 15 03 49 07 00 15 03 41 07 00 A8 42 07 00 37 FF 00 B0 00 1E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 49 07 00 15 03 4F 07 00 5E 42 07 00 37 FF 00 1C 00 1F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 48 07 00 15 03 4F 07 00 5E 42 07 00 37 FF 00 2F 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 00 49 07 00 15 43 07 00 A8 48 07 00 15 03 48 07 00 15 03 41 07 00 A8 42 07 00 37 FF 00 B0 00 1E 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 48 07 00 15 03 4F 07 00 5E 42 07 00 37 FF 00 1C 00 1F 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 07 00 37 00 01 07 00 15 03 48 07 00 15 03 4F 07 00 5E 42 07 00 37 FF 00 2A 00 15 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 07 00 37 07 00 AE 07 00 A8 00 00 FA 00 04 63 07 00 15 03 FC 00 01 07 00 A8 FF 00 04 00 11 07 00 02 07 00 33 07 00 35 07 00 37 07 00 38 04 04 04 04 04 04 04 04 04 04 04 07 00 37 00 00 64 07 00 15 43 01 00 61 01 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  87     98     101    105    Ljava/lang/RuntimeException;
        //  95     122    125    129    Ljava/lang/RuntimeException;
        //  105    132    135    139    Ljava/lang/RuntimeException;
        //  129    159    162    166    Ljava/lang/RuntimeException;
        //  231    239    242    246    Ljava/lang/RuntimeException;
        //  236    263    266    270    Ljava/lang/RuntimeException;
        //  246    273    276    280    Ljava/lang/RuntimeException;
        //  270    300    303    307    Ljava/lang/RuntimeException;
        //  280    341    344    348    Ljava/lang/RuntimeException;
        //  366    374    377    381    Ljava/lang/RuntimeException;
        //  371    398    401    405    Ljava/lang/RuntimeException;
        //  381    408    411    415    Ljava/lang/RuntimeException;
        //  493    623    626    630    Ljava/lang/RuntimeException;
        //  913    924    927    931    Ljava/lang/RuntimeException;
        //  920    935    938    942    Ljava/lang/RuntimeException;
        //  942    950    953    957    Ljava/lang/RuntimeException;
        //  947    961    964    968    Ljava/lang/RuntimeException;
        //  968    979    982    986    Ljava/lang/RuntimeException;
        //  973    990    993    997    Ljava/lang/RuntimeException;
        //  1005   1017   1020   1024   Ljava/lang/RuntimeException;
        //  1012   1028   1031   1035   Ljava/lang/RuntimeException;
        //  1035   1043   1046   1050   Ljava/lang/RuntimeException;
        //  1040   1054   1057   1061   Ljava/lang/RuntimeException;
        //  1061   1072   1075   1079   Ljava/lang/RuntimeException;
        //  1066   1083   1086   1090   Ljava/lang/RuntimeException;
        //  1098   1110   1113   1117   Ljava/lang/RuntimeException;
        //  1105   1121   1124   1128   Ljava/lang/RuntimeException;
        //  1128   1136   1139   1143   Ljava/lang/RuntimeException;
        //  1133   1147   1150   1154   Ljava/lang/RuntimeException;
        //  1154   1165   1168   1172   Ljava/lang/RuntimeException;
        //  1159   1176   1179   1183   Ljava/lang/RuntimeException;
        //  1191   1203   1206   1210   Ljava/lang/RuntimeException;
        //  1198   1214   1217   1221   Ljava/lang/RuntimeException;
        //  1221   1229   1232   1236   Ljava/lang/RuntimeException;
        //  1226   1240   1243   1247   Ljava/lang/RuntimeException;
        //  1247   1258   1261   1265   Ljava/lang/RuntimeException;
        //  1252   1269   1272   1276   Ljava/lang/RuntimeException;
        //  1284   1296   1299   1303   Ljava/lang/RuntimeException;
        //  1291   1307   1310   1314   Ljava/lang/RuntimeException;
        //  1314   1322   1325   1329   Ljava/lang/RuntimeException;
        //  1319   1333   1336   1340   Ljava/lang/RuntimeException;
        //  1340   1351   1354   1358   Ljava/lang/RuntimeException;
        //  1345   1362   1365   1369   Ljava/lang/RuntimeException;
        //  1377   1387   1390   1394   Ljava/lang/RuntimeException;
        //  1404   1414   1417   1421   Ljava/lang/RuntimeException;
        //  1431   1441   1444   1448   Ljava/lang/RuntimeException;
        //  1458   1468   1471   1475   Ljava/lang/RuntimeException;
        //  1485   1495   1498   1502   Ljava/lang/RuntimeException;
        //  1512   1523   1526   1530   Ljava/lang/RuntimeException;
        //  1519   1534   1537   1541   Ljava/lang/RuntimeException;
        //  1541   1549   1552   1556   Ljava/lang/RuntimeException;
        //  1546   1560   1563   1567   Ljava/lang/RuntimeException;
        //  1567   1578   1581   1585   Ljava/lang/RuntimeException;
        //  1572   1589   1592   1596   Ljava/lang/RuntimeException;
        //  1604   1616   1619   1623   Ljava/lang/RuntimeException;
        //  1611   1627   1630   1634   Ljava/lang/RuntimeException;
        //  1634   1642   1645   1649   Ljava/lang/RuntimeException;
        //  1639   1653   1656   1660   Ljava/lang/RuntimeException;
        //  1660   1671   1674   1678   Ljava/lang/RuntimeException;
        //  1665   1682   1685   1689   Ljava/lang/RuntimeException;
        //  1697   1709   1712   1716   Ljava/lang/RuntimeException;
        //  1704   1720   1723   1727   Ljava/lang/RuntimeException;
        //  1727   1735   1738   1742   Ljava/lang/RuntimeException;
        //  1732   1746   1749   1753   Ljava/lang/RuntimeException;
        //  1753   1764   1767   1771   Ljava/lang/RuntimeException;
        //  1758   1775   1778   1782   Ljava/lang/RuntimeException;
        //  1790   1802   1805   1809   Ljava/lang/RuntimeException;
        //  1797   1813   1816   1820   Ljava/lang/RuntimeException;
        //  1820   1828   1831   1835   Ljava/lang/RuntimeException;
        //  1825   1839   1842   1846   Ljava/lang/RuntimeException;
        //  1846   1857   1860   1864   Ljava/lang/RuntimeException;
        //  1851   1868   1871   1875   Ljava/lang/RuntimeException;
        //  1883   1895   1898   1902   Ljava/lang/RuntimeException;
        //  1890   1906   1909   1913   Ljava/lang/RuntimeException;
        //  1913   1921   1924   1928   Ljava/lang/RuntimeException;
        //  1918   1932   1935   1939   Ljava/lang/RuntimeException;
        //  1939   1950   1953   1957   Ljava/lang/RuntimeException;
        //  1944   1961   1964   1968   Ljava/lang/RuntimeException;
        //  1976   1986   1989   1993   Ljava/lang/RuntimeException;
        //  2003   2013   2016   2020   Ljava/lang/RuntimeException;
        //  2030   2040   2043   2047   Ljava/lang/RuntimeException;
        //  2057   2067   2070   2074   Ljava/lang/RuntimeException;
        //  2084   2094   2097   2101   Ljava/lang/RuntimeException;
        //  2111   2122   2125   2129   Ljava/lang/RuntimeException;
        //  2118   2133   2136   2140   Ljava/lang/RuntimeException;
        //  2140   2148   2151   2155   Ljava/lang/RuntimeException;
        //  2145   2159   2162   2166   Ljava/lang/RuntimeException;
        //  2166   2177   2180   2184   Ljava/lang/RuntimeException;
        //  2171   2188   2191   2195   Ljava/lang/RuntimeException;
        //  2203   2215   2218   2222   Ljava/lang/RuntimeException;
        //  2210   2226   2229   2233   Ljava/lang/RuntimeException;
        //  2233   2241   2244   2248   Ljava/lang/RuntimeException;
        //  2238   2252   2255   2259   Ljava/lang/RuntimeException;
        //  2259   2270   2273   2277   Ljava/lang/RuntimeException;
        //  2264   2281   2284   2288   Ljava/lang/RuntimeException;
        //  2296   2308   2311   2315   Ljava/lang/RuntimeException;
        //  2303   2319   2322   2326   Ljava/lang/RuntimeException;
        //  2326   2334   2337   2341   Ljava/lang/RuntimeException;
        //  2331   2345   2348   2352   Ljava/lang/RuntimeException;
        //  2352   2363   2366   2370   Ljava/lang/RuntimeException;
        //  2357   2374   2377   2381   Ljava/lang/RuntimeException;
        //  2389   2401   2404   2408   Ljava/lang/RuntimeException;
        //  2396   2412   2415   2419   Ljava/lang/RuntimeException;
        //  2419   2427   2430   2434   Ljava/lang/RuntimeException;
        //  2424   2438   2441   2445   Ljava/lang/RuntimeException;
        //  2445   2456   2459   2463   Ljava/lang/RuntimeException;
        //  2450   2467   2470   2474   Ljava/lang/RuntimeException;
        //  2482   2494   2497   2501   Ljava/lang/RuntimeException;
        //  2489   2505   2508   2512   Ljava/lang/RuntimeException;
        //  2512   2520   2523   2527   Ljava/lang/RuntimeException;
        //  2517   2531   2534   2538   Ljava/lang/RuntimeException;
        //  2538   2549   2552   2556   Ljava/lang/RuntimeException;
        //  2543   2560   2563   2567   Ljava/lang/RuntimeException;
        //  2575   2585   2588   2592   Ljava/lang/RuntimeException;
        //  2602   2612   2615   2619   Ljava/lang/RuntimeException;
        //  2629   2639   2642   2646   Ljava/lang/RuntimeException;
        //  2656   2666   2669   2673   Ljava/lang/RuntimeException;
        //  2683   2693   2696   2700   Ljava/lang/RuntimeException;
        //  2710   2721   2724   2728   Ljava/lang/RuntimeException;
        //  2717   2732   2735   2739   Ljava/lang/RuntimeException;
        //  2739   2747   2750   2754   Ljava/lang/RuntimeException;
        //  2744   2758   2761   2765   Ljava/lang/RuntimeException;
        //  2765   2776   2779   2783   Ljava/lang/RuntimeException;
        //  2770   2787   2790   2794   Ljava/lang/RuntimeException;
        //  2802   2814   2817   2821   Ljava/lang/RuntimeException;
        //  2809   2825   2828   2832   Ljava/lang/RuntimeException;
        //  2832   2840   2843   2847   Ljava/lang/RuntimeException;
        //  2837   2851   2854   2858   Ljava/lang/RuntimeException;
        //  2858   2869   2872   2876   Ljava/lang/RuntimeException;
        //  2863   2880   2883   2887   Ljava/lang/RuntimeException;
        //  2895   2907   2910   2914   Ljava/lang/RuntimeException;
        //  2902   2918   2921   2925   Ljava/lang/RuntimeException;
        //  2925   2933   2936   2940   Ljava/lang/RuntimeException;
        //  2930   2944   2947   2951   Ljava/lang/RuntimeException;
        //  2951   2962   2965   2969   Ljava/lang/RuntimeException;
        //  2956   2973   2976   2980   Ljava/lang/RuntimeException;
        //  2988   3000   3003   3007   Ljava/lang/RuntimeException;
        //  2995   3011   3014   3018   Ljava/lang/RuntimeException;
        //  3018   3026   3029   3033   Ljava/lang/RuntimeException;
        //  3023   3037   3040   3044   Ljava/lang/RuntimeException;
        //  3044   3055   3058   3062   Ljava/lang/RuntimeException;
        //  3049   3066   3069   3073   Ljava/lang/RuntimeException;
        //  3081   3093   3096   3100   Ljava/lang/RuntimeException;
        //  3088   3104   3107   3111   Ljava/lang/RuntimeException;
        //  3111   3119   3122   3126   Ljava/lang/RuntimeException;
        //  3116   3130   3133   3137   Ljava/lang/RuntimeException;
        //  3137   3148   3151   3155   Ljava/lang/RuntimeException;
        //  3142   3159   3162   3166   Ljava/lang/RuntimeException;
        //  3174   3184   3187   3191   Ljava/lang/RuntimeException;
        //  3201   3211   3214   3218   Ljava/lang/RuntimeException;
        //  3228   3238   3241   3245   Ljava/lang/RuntimeException;
        //  3255   3265   3268   3272   Ljava/lang/RuntimeException;
        //  3282   3292   3295   3299   Ljava/lang/RuntimeException;
        //  3306   3316   3319   3323   Ljava/lang/RuntimeException;
        //  3313   3329   3329   3333   Ljava/lang/RuntimeException;
        //  3342   3352   3355   3359   Ljava/lang/RuntimeException;
        //  3349   3365   3365   3369   Ljava/lang/RuntimeException;
        //  3378   3388   3391   3395   Ljava/lang/RuntimeException;
        //  3385   3401   3401   3405   Ljava/lang/RuntimeException;
        //  3414   3424   3427   3431   Ljava/lang/RuntimeException;
        //  3421   3437   3437   3441   Ljava/lang/RuntimeException;
        //  3450   3460   3463   3467   Ljava/lang/RuntimeException;
        //  3457   3473   3473   3477   Ljava/lang/RuntimeException;
        //  3486   3496   3499   3503   Ljava/lang/RuntimeException;
        //  3493   3509   3509   3513   Ljava/lang/RuntimeException;
        //  3530   3540   3543   3547   Ljava/lang/RuntimeException;
        //  3537   3553   3553   3557   Ljava/lang/RuntimeException;
        //  3574   3584   3587   3591   Ljava/lang/RuntimeException;
        //  3581   3597   3597   3601   Ljava/lang/RuntimeException;
        //  3618   3628   3631   3635   Ljava/lang/RuntimeException;
        //  3625   3641   3641   3645   Ljava/lang/RuntimeException;
        //  3662   3672   3675   3679   Ljava/lang/RuntimeException;
        //  3669   3685   3685   3689   Ljava/lang/RuntimeException;
        //  3706   3716   3719   3723   Ljava/lang/RuntimeException;
        //  3713   3729   3729   3733   Ljava/lang/RuntimeException;
        //  3742   3752   3755   3759   Ljava/lang/RuntimeException;
        //  3749   3765   3765   3769   Ljava/lang/RuntimeException;
        //  3778   3788   3791   3795   Ljava/lang/RuntimeException;
        //  3785   3801   3801   3805   Ljava/lang/RuntimeException;
        //  3814   3824   3827   3831   Ljava/lang/RuntimeException;
        //  3821   3837   3837   3841   Ljava/lang/RuntimeException;
        //  3850   3860   3863   3867   Ljava/lang/RuntimeException;
        //  3857   3873   3873   3877   Ljava/lang/RuntimeException;
        //  3886   3896   3899   3903   Ljava/lang/RuntimeException;
        //  3893   3909   3909   3913   Ljava/lang/RuntimeException;
        //  3930   3940   3943   3947   Ljava/lang/RuntimeException;
        //  3937   3953   3953   3957   Ljava/lang/RuntimeException;
        //  3974   3984   3987   3991   Ljava/lang/RuntimeException;
        //  3981   3997   3997   4001   Ljava/lang/RuntimeException;
        //  4018   4028   4031   4035   Ljava/lang/RuntimeException;
        //  4025   4041   4041   4045   Ljava/lang/RuntimeException;
        //  4062   4072   4075   4079   Ljava/lang/RuntimeException;
        //  4069   4085   4085   4089   Ljava/lang/RuntimeException;
        //  4106   4116   4119   4123   Ljava/lang/RuntimeException;
        //  4113   4129   4129   4133   Ljava/lang/RuntimeException;
        //  4142   4152   4155   4159   Ljava/lang/RuntimeException;
        //  4149   4165   4165   4169   Ljava/lang/RuntimeException;
        //  4178   4188   4191   4195   Ljava/lang/RuntimeException;
        //  4185   4201   4201   4205   Ljava/lang/RuntimeException;
        //  4214   4224   4227   4231   Ljava/lang/RuntimeException;
        //  4221   4237   4237   4241   Ljava/lang/RuntimeException;
        //  4250   4260   4263   4267   Ljava/lang/RuntimeException;
        //  4257   4273   4273   4277   Ljava/lang/RuntimeException;
        //  4286   4296   4299   4303   Ljava/lang/RuntimeException;
        //  4293   4309   4309   4313   Ljava/lang/RuntimeException;
        //  4330   4340   4343   4347   Ljava/lang/RuntimeException;
        //  4337   4353   4353   4357   Ljava/lang/RuntimeException;
        //  4374   4384   4387   4391   Ljava/lang/RuntimeException;
        //  4381   4397   4397   4401   Ljava/lang/RuntimeException;
        //  4418   4428   4431   4435   Ljava/lang/RuntimeException;
        //  4425   4441   4441   4445   Ljava/lang/RuntimeException;
        //  4462   4472   4475   4479   Ljava/lang/RuntimeException;
        //  4469   4485   4485   4489   Ljava/lang/RuntimeException;
        //  4506   4516   4519   4523   Ljava/lang/RuntimeException;
        //  4513   4529   4529   4533   Ljava/lang/RuntimeException;
        //  4542   4552   4555   4559   Ljava/lang/RuntimeException;
        //  4549   4565   4565   4569   Ljava/lang/RuntimeException;
        //  4578   4588   4591   4595   Ljava/lang/RuntimeException;
        //  4585   4601   4601   4605   Ljava/lang/RuntimeException;
        //  4614   4624   4627   4631   Ljava/lang/RuntimeException;
        //  4621   4637   4637   4641   Ljava/lang/RuntimeException;
        //  4650   4660   4663   4667   Ljava/lang/RuntimeException;
        //  4657   4673   4673   4677   Ljava/lang/RuntimeException;
        //  4686   4696   4699   4703   Ljava/lang/RuntimeException;
        //  4693   4709   4709   4713   Ljava/lang/RuntimeException;
        //  4730   4740   4743   4747   Ljava/lang/RuntimeException;
        //  4737   4753   4753   4757   Ljava/lang/RuntimeException;
        //  4774   4784   4787   4791   Ljava/lang/RuntimeException;
        //  4781   4797   4797   4801   Ljava/lang/RuntimeException;
        //  4818   4828   4831   4835   Ljava/lang/RuntimeException;
        //  4825   4841   4841   4845   Ljava/lang/RuntimeException;
        //  4862   4872   4875   4879   Ljava/lang/RuntimeException;
        //  4869   4885   4885   4889   Ljava/lang/RuntimeException;
        //  4906   5040   5043   5047   Ljava/lang/RuntimeException;
        //  5065   5073   5076   5080   Ljava/lang/RuntimeException;
        //  5070   5098   5101   5105   Ljava/lang/RuntimeException;
        //  5080   5108   5111   5115   Ljava/lang/RuntimeException;
        //  5105   5122   5125   5129   Ljava/lang/RuntimeException;
        //  5115   5134   5137   5141   Ljava/lang/RuntimeException;
        //  5129   5183   5186   5190   Ljava/lang/RuntimeException;
        //  5141   5192   5195   5199   Ljava/lang/RuntimeException;
        //  5210   5220   5223   5227   Ljava/lang/RuntimeException;
        //  5215   5260   5263   5267   Ljava/lang/RuntimeException;
        //  5291   5301   5304   5308   Ljava/lang/RuntimeException;
        //  5344   5388   5391   5395   Ljava/lang/RuntimeException;
        //  5349   5398   5401   5405   Ljava/lang/RuntimeException;
        //  5395   5418   5421   5425   Ljava/lang/RuntimeException;
        //  5433   5637   5640   5644   Ljava/lang/RuntimeException;
        //  5646   5685   5688   5692   Ljava/lang/RuntimeException;
        //  5710   5718   5721   5725   Ljava/lang/RuntimeException;
        //  5715   5743   5746   5750   Ljava/lang/RuntimeException;
        //  5725   5753   5756   5760   Ljava/lang/RuntimeException;
        //  5750   5804   5807   5811   Ljava/lang/RuntimeException;
        //  5760   5845   5848   5852   Ljava/lang/RuntimeException;
        //  5870   5878   5881   5885   Ljava/lang/RuntimeException;
        //  5875   5902   5905   5909   Ljava/lang/RuntimeException;
        //  5885   5912   5915   5919   Ljava/lang/RuntimeException;
        //  5909   5926   5929   5933   Ljava/lang/RuntimeException;
        //  5919   5938   5941   5945   Ljava/lang/RuntimeException;
        //  5933   5980   5980   5984   Ljava/lang/RuntimeException;
        //  6074   6094   6097   6101   Ljava/lang/RuntimeException;
        //  6079   6104   6107   6111   Ljava/lang/RuntimeException;
        //  6101   6172   6175   6179   Ljava/lang/RuntimeException;
        //  6187   6226   6229   6233   Ljava/lang/RuntimeException;
        //  6252   6260   6263   6267   Ljava/lang/RuntimeException;
        //  6257   6284   6287   6291   Ljava/lang/RuntimeException;
        //  6267   6294   6297   6301   Ljava/lang/RuntimeException;
        //  6291   6310   6313   6317   Ljava/lang/RuntimeException;
        //  6301   6320   6323   6327   Ljava/lang/RuntimeException;
        //  6355   6365   6368   6372   Ljava/lang/RuntimeException;
        //  6360   6405   6408   6412   Ljava/lang/RuntimeException;
        //  6414   6434   6437   6441   Ljava/lang/RuntimeException;
        //  6431   6597   6600   6604   Ljava/lang/RuntimeException;
        //  6643   6672   6675   6679   Ljava/lang/RuntimeException;
        //  6667   6682   6685   6689   Ljava/lang/RuntimeException;
        //  6679   6708   6711   6715   Ljava/lang/RuntimeException;
        //  6715   6742   6745   6749   Ljava/lang/RuntimeException;
        //  6876   6884   6887   6891   Ljava/lang/RuntimeException;
        //  6881   6907   6910   6914   Ljava/lang/RuntimeException;
        //  6891   6917   6920   6924   Ljava/lang/RuntimeException;
        //  6914   6933   6936   6940   Ljava/lang/RuntimeException;
        //  6924   6943   6946   6950   Ljava/lang/RuntimeException;
        //  6940   6957   6960   6964   Ljava/lang/RuntimeException;
        //  6950   6969   6972   6976   Ljava/lang/RuntimeException;
        //  6964   7017   7020   7024   Ljava/lang/RuntimeException;
        //  6976   7026   7029   7033   Ljava/lang/RuntimeException;
        //  7044   7054   7057   7061   Ljava/lang/RuntimeException;
        //  7051   7099   7102   7106   Ljava/lang/RuntimeException;
        //  7061   7110   7113   7117   Ljava/lang/RuntimeException;
        //  7136   7175   7178   7182   Ljava/lang/RuntimeException;
        //  7235   7243   7246   7250   Ljava/lang/RuntimeException;
        //  7240   7267   7270   7274   Ljava/lang/RuntimeException;
        //  7250   7277   7280   7284   Ljava/lang/RuntimeException;
        //  7274   7291   7294   7298   Ljava/lang/RuntimeException;
        //  7284   7303   7306   7310   Ljava/lang/RuntimeException;
        //  7298   7348   7351   7355   Ljava/lang/RuntimeException;
        //  7310   7357   7360   7364   Ljava/lang/RuntimeException;
        //  7368   7386   7389   7393   Ljava/lang/RuntimeException;
        //  7383   7414   7417   7421   Ljava/lang/RuntimeException;
        //  7393   7424   7427   7431   Ljava/lang/RuntimeException;
        //  7421   7506   7509   7513   Ljava/lang/RuntimeException;
        //  7431   7547   7550   7554   Ljava/lang/RuntimeException;
        //  7555   7594   7597   7601   Ljava/lang/RuntimeException;
        //  7619   7627   7630   7634   Ljava/lang/RuntimeException;
        //  7624   7651   7654   7658   Ljava/lang/RuntimeException;
        //  7634   7661   7664   7668   Ljava/lang/RuntimeException;
        //  7658   7675   7678   7682   Ljava/lang/RuntimeException;
        //  7668   7687   7690   7694   Ljava/lang/RuntimeException;
        //  7682   7729   7729   7733   Ljava/lang/RuntimeException;
        //  7746   7756   7759   7763   Ljava/lang/RuntimeException;
        //  7751   7796   7799   7803   Ljava/lang/RuntimeException;
        //  7827   7837   7840   7844   Ljava/lang/RuntimeException;
        //  7834   7879   7879   7883   Ljava/lang/RuntimeException;
        //  7901   7911   7914   7918   Ljava/lang/RuntimeException;
        //  7906   8075   8078   8082   Ljava/lang/RuntimeException;
        //  7918   8156   8159   8163   Ljava/lang/RuntimeException;
        //  8243   8282   8285   8289   Ljava/lang/RuntimeException;
        //  8306   8314   8317   8321   Ljava/lang/RuntimeException;
        //  8311   8338   8341   8345   Ljava/lang/RuntimeException;
        //  8321   8348   8351   8355   Ljava/lang/RuntimeException;
        //  8345   8362   8365   8369   Ljava/lang/RuntimeException;
        //  8355   8374   8377   8381   Ljava/lang/RuntimeException;
        //  8369   8419   8422   8426   Ljava/lang/RuntimeException;
        //  8381   8428   8431   8435   Ljava/lang/RuntimeException;
        //  8446   8456   8459   8463   Ljava/lang/RuntimeException;
        //  8451   8496   8499   8503   Ljava/lang/RuntimeException;
        //  8537   8558   8561   8565   Ljava/lang/RuntimeException;
        //  8542   8568   8571   8575   Ljava/lang/RuntimeException;
        //  8565   8588   8591   8595   Ljava/lang/RuntimeException;
        //  8575   8601   8604   8608   Ljava/lang/RuntimeException;
        //  8595   8690   8693   8697   Ljava/lang/RuntimeException;
        //  8697   8710   8713   8717   Ljava/lang/RuntimeException;
        //  8775   8829   8832   8836   Ljava/lang/RuntimeException;
        //  8854   8862   8865   8869   Ljava/lang/RuntimeException;
        //  8859   8887   8890   8894   Ljava/lang/RuntimeException;
        //  8869   8897   8900   8904   Ljava/lang/RuntimeException;
        //  8894   8911   8914   8918   Ljava/lang/RuntimeException;
        //  8904   8923   8926   8930   Ljava/lang/RuntimeException;
        //  8918   8968   8971   8975   Ljava/lang/RuntimeException;
        //  8930   8977   8980   8984   Ljava/lang/RuntimeException;
        //  8995   9005   9008   9012   Ljava/lang/RuntimeException;
        //  9000   9086   9089   9093   Ljava/lang/RuntimeException;
        //  9012   9126   9129   9133   Ljava/lang/RuntimeException;
        //  9135   9153   9156   9160   Ljava/lang/RuntimeException;
        //  9160   9168   9171   9175   Ljava/lang/RuntimeException;
        //  9165   9193   9196   9200   Ljava/lang/RuntimeException;
        //  9175   9203   9206   9210   Ljava/lang/RuntimeException;
        //  9200   9217   9220   9224   Ljava/lang/RuntimeException;
        //  9210   9229   9232   9236   Ljava/lang/RuntimeException;
        //  9224   9274   9277   9281   Ljava/lang/RuntimeException;
        //  9236   9283   9286   9290   Ljava/lang/RuntimeException;
        //  9301   9311   9314   9318   Ljava/lang/RuntimeException;
        //  9306   9337   9340   9344   Ljava/lang/RuntimeException;
        //  9318   9351   9354   9358   Ljava/lang/RuntimeException;
        //  9344   9402   9405   9409   Ljava/lang/RuntimeException;
        //  9409   9447   9450   9454   Ljava/lang/RuntimeException;
        //  9456   9474   9477   9481   Ljava/lang/RuntimeException;
        //  9481   9489   9492   9496   Ljava/lang/RuntimeException;
        //  9486   9513   9516   9520   Ljava/lang/RuntimeException;
        //  9496   9523   9526   9530   Ljava/lang/RuntimeException;
        //  9520   9537   9540   9544   Ljava/lang/RuntimeException;
        //  9530   9549   9552   9556   Ljava/lang/RuntimeException;
        //  9544   9594   9597   9601   Ljava/lang/RuntimeException;
        //  9556   9603   9606   9610   Ljava/lang/RuntimeException;
        //  9621   9631   9634   9638   Ljava/lang/RuntimeException;
        //  9660   9670   9673   9677   Ljava/lang/RuntimeException;
        //  9684   9695   9698   9702   Ljava/lang/RuntimeException;
        //  9689   9737   9737   9741   Ljava/lang/RuntimeException;
        //  9882   9895   9898   9902   Ljava/lang/RuntimeException;
        //  9892   10017  10020  10024  Ljava/lang/RuntimeException;
        //  10029  10092  10095  10099  Ljava/lang/RuntimeException;
        //  10101  10139  10142  10146  Ljava/lang/RuntimeException;
        //  10148  10187  10190  10194  Ljava/lang/RuntimeException;
        //  10212  10220  10223  10227  Ljava/lang/RuntimeException;
        //  10217  10245  10248  10252  Ljava/lang/RuntimeException;
        //  10227  10255  10258  10262  Ljava/lang/RuntimeException;
        //  10252  10269  10272  10276  Ljava/lang/RuntimeException;
        //  10262  10281  10284  10288  Ljava/lang/RuntimeException;
        //  10276  10326  10329  10333  Ljava/lang/RuntimeException;
        //  10288  10335  10338  10342  Ljava/lang/RuntimeException;
        //  10353  10363  10366  10370  Ljava/lang/RuntimeException;
        //  10392  10402  10405  10409  Ljava/lang/RuntimeException;
        //  10447  10538  10541  10545  Ljava/lang/RuntimeException;
        //  10547  10585  10588  10592  Ljava/lang/RuntimeException;
        //  10594  10633  10636  10640  Ljava/lang/RuntimeException;
        //  10658  10666  10669  10673  Ljava/lang/RuntimeException;
        //  10663  10691  10694  10698  Ljava/lang/RuntimeException;
        //  10673  10701  10704  10708  Ljava/lang/RuntimeException;
        //  10698  10721  10724  10728  Ljava/lang/RuntimeException;
        //  10728  10736  10739  10743  Ljava/lang/RuntimeException;
        //  10733  10760  10763  10767  Ljava/lang/RuntimeException;
        //  10743  10770  10773  10777  Ljava/lang/RuntimeException;
        //  10767  10784  10787  10791  Ljava/lang/RuntimeException;
        //  10777  10792  10795  10799  Ljava/lang/RuntimeException;
        //  10799  10841  10844  10848  Ljava/lang/RuntimeException;
        //  10803  10850  10853  10857  Ljava/lang/RuntimeException;
        //  10868  10878  10881  10885  Ljava/lang/RuntimeException;
        //  10903  10994  10997  11001  Ljava/lang/RuntimeException;
        //  11003  11042  11045  11049  Ljava/lang/RuntimeException;
        //  11067  11075  11078  11082  Ljava/lang/RuntimeException;
        //  11072  11100  11103  11107  Ljava/lang/RuntimeException;
        //  11082  11110  11113  11117  Ljava/lang/RuntimeException;
        //  11275  11299  11302  11306  Ljava/lang/RuntimeException;
        //  11296  11361  11364  11368  Ljava/lang/RuntimeException;
        //  11373  11437  11440  11444  Ljava/lang/RuntimeException;
        //  11462  11470  11473  11477  Ljava/lang/RuntimeException;
        //  11467  11494  11497  11501  Ljava/lang/RuntimeException;
        //  11477  11504  11507  11511  Ljava/lang/RuntimeException;
        //  11501  11518  11521  11525  Ljava/lang/RuntimeException;
        //  11511  11530  11533  11537  Ljava/lang/RuntimeException;
        //  11525  11560  11563  11567  Ljava/lang/RuntimeException;
        //  11537  11569  11572  11576  Ljava/lang/RuntimeException;
        //  11587  11597  11600  11604  Ljava/lang/RuntimeException;
        //  11626  11636  11639  11643  Ljava/lang/RuntimeException;
        //  11681  11707  11710  11714  Ljava/lang/RuntimeException;
        //  11888  11926  11929  11933  Ljava/lang/RuntimeException;
        //  11935  11973  11976  11980  Ljava/lang/RuntimeException;
        //  11982  12021  12024  12028  Ljava/lang/RuntimeException;
        //  12046  12054  12057  12061  Ljava/lang/RuntimeException;
        //  12067  12092  12095  12099  Ljava/lang/RuntimeException;
        //  12089  12120  12123  12127  Ljava/lang/RuntimeException;
        //  12099  12130  12133  12137  Ljava/lang/RuntimeException;
        //  12127  12157  12160  12164  Ljava/lang/RuntimeException;
        //  12164  12439  12442  12446  Ljava/lang/RuntimeException;
        //  12167  12483  12486  12490  Ljava/lang/RuntimeException;
        //  12490  12508  12511  12515  Ljava/lang/RuntimeException;
        //  12515  12523  12526  12530  Ljava/lang/RuntimeException;
        //  12520  12547  12550  12554  Ljava/lang/RuntimeException;
        //  12530  12557  12560  12564  Ljava/lang/RuntimeException;
        //  12554  12571  12574  12578  Ljava/lang/RuntimeException;
        //  12564  12583  12586  12590  Ljava/lang/RuntimeException;
        //  12578  12628  12631  12635  Ljava/lang/RuntimeException;
        //  12590  12637  12640  12644  Ljava/lang/RuntimeException;
        //  12655  12665  12668  12672  Ljava/lang/RuntimeException;
        //  12694  12704  12707  12711  Ljava/lang/RuntimeException;
        //  12817  12882  12885  12889  Ljava/lang/RuntimeException;
        //  12891  12929  12932  12936  Ljava/lang/RuntimeException;
        //  12938  12977  12980  12984  Ljava/lang/RuntimeException;
        //  13002  13010  13013  13017  Ljava/lang/RuntimeException;
        //  13007  13034  13037  13041  Ljava/lang/RuntimeException;
        //  13017  13044  13047  13051  Ljava/lang/RuntimeException;
        //  13041  13690  13693  13697  Ljava/lang/RuntimeException;
        //  13051  13731  13734  13738  Ljava/lang/RuntimeException;
        //  13756  13764  13767  13771  Ljava/lang/RuntimeException;
        //  13761  13788  13791  13795  Ljava/lang/RuntimeException;
        //  13771  13798  13801  13805  Ljava/lang/RuntimeException;
        //  13795  13812  13815  13819  Ljava/lang/RuntimeException;
        //  13805  13824  13827  13831  Ljava/lang/RuntimeException;
        //  13819  13869  13872  13876  Ljava/lang/RuntimeException;
        //  13831  13878  13881  13885  Ljava/lang/RuntimeException;
        //  13896  13906  13909  13913  Ljava/lang/RuntimeException;
        //  13935  13950  13953  13957  Ljava/lang/RuntimeException;
        //  13940  13964  13967  13971  Ljava/lang/RuntimeException;
        //  13957  13977  13980  13984  Ljava/lang/RuntimeException;
        //  13971  13994  13994  13998  Ljava/lang/RuntimeException;
        //  14153  14177  14180  14184  Ljava/lang/RuntimeException;
        //  14174  14194  14194  14198  Ljava/lang/RuntimeException;
        //  14219  14243  14246  14250  Ljava/lang/RuntimeException;
        //  14240  14259  14259  14263  Ljava/lang/RuntimeException;
        //  14284  14337  14340  14344  Ljava/lang/RuntimeException;
        //  14330  14350  14353  14357  Ljava/lang/RuntimeException;
        //  14344  14366  14366  14370  Ljava/lang/RuntimeException;
        //  14525  14549  14552  14556  Ljava/lang/RuntimeException;
        //  14546  14565  14565  14569  Ljava/lang/RuntimeException;
        //  14590  14614  14617  14621  Ljava/lang/RuntimeException;
        //  14611  14630  14630  14634  Ljava/lang/RuntimeException;
        //  14696  14734  14737  14741  Ljava/lang/RuntimeException;
        //  14743  14782  14785  14789  Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0105:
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
    
    private void Vulcan_d(final Object[] array) {
        final Player player = (Player)array[0];
        final String s = (String)array[1];
        final ByteArrayDataOutput dataOutput;
        final ByteArrayDataOutput byteArrayDataOutput = dataOutput = ByteStreams.newDataOutput();
        final String[] d = Vulcan_n.d;
        dataOutput.writeUTF(d[27]);
        byteArrayDataOutput.writeUTF(s);
        player.sendPluginMessage((Plugin)Vulcan_ez.INSTANCE.Vulcan_p(), d[61], byteArrayDataOutput.toByteArray());
    }
    
    private void lambda$onCommand$14(final CommandSender commandSender, final String replacement, final String replacement2, final String replacement3, final String replacement4, final Vulcan_eR vulcan_eR, final String replacement5, final String replacement6, final String replacement7, final String replacement8, final String replacement9, final String replacement10, final String replacement11, final String replacement12, final String s) {
        final long l = Vulcan_n.b ^ 0x4786682C057BL ^ 0x583BF95A7324L;
        final String[] d = Vulcan_n.d;
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(d[122], replacement).replaceAll(d[50], replacement2).replaceAll(d[98], replacement3).replaceAll(d[165], replacement4).replaceAll(d[67], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_f(new Object[0]))).replaceAll(d[178], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_E(new Object[0]))).replaceAll(d[124], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HQ(new Object[0]))).replaceAll(d[166], vulcan_eR.Vulcan_h(new Object[0]).getWorld().getName()).replaceAll(d[142], vulcan_eR.Vulcan_h(new Object[0]).getActivePotionEffects().toString()).replaceAll(d[58], replacement5).replaceAll(d[137], replacement6).replaceAll(d[48], replacement7).replaceAll(d[21], replacement8).replaceAll(d[37], replacement9).replaceAll(d[30], replacement10).replaceAll(d[93], replacement11).replaceAll(d[143], replacement12), l });
    }
    
    private void lambda$onCommand$13(final CommandSender commandSender, final String replacement, final String replacement2, final String replacement3, final String replacement4, final Vulcan_eR vulcan_eR, final String replacement5, final String replacement6, final String replacement7, final String replacement8, final String replacement9, final String replacement10, final String replacement11, final String replacement12, final String s) {
        final long l = Vulcan_n.b ^ 0x5DE233D40788L ^ 0x425FA2A271D7L;
        final String[] d = Vulcan_n.d;
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(d[122], replacement).replaceAll(d[79], replacement2).replaceAll(d[98], replacement3).replaceAll(d[176], replacement4).replaceAll(d[107], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_f(new Object[0]))).replaceAll(d[29], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_E(new Object[0]))).replaceAll(d[144], Integer.toString(vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HQ(new Object[0]))).replaceAll(d[161], vulcan_eR.Vulcan_h(new Object[0]).getWorld().getName()).replaceAll(d[159], vulcan_eR.Vulcan_h(new Object[0]).getActivePotionEffects().toString()).replaceAll(d[86], replacement5).replaceAll(d[73], replacement6).replaceAll(d[10], replacement7).replaceAll(d[41], replacement8).replaceAll(d[14], replacement9).replaceAll(d[169], replacement10).replaceAll(d[63], replacement11).replaceAll(d[87], replacement12), l });
    }
    
    private void lambda$onCommand$12(final CommandSender commandSender, final Player player, final String replacement, final String replacement2, final String replacement3, final String replacement4, final String replacement5, final String s) {
        final long l = Vulcan_n.b ^ 0x1811072AAB69L ^ 0x7AC965CDD36L;
        final String[] d = Vulcan_n.d;
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(d[122], player.getName()).replaceAll(d[4], replacement).replaceAll(d[47], replacement2).replaceAll(d[112], replacement3).replaceAll(d[99], replacement4).replaceAll(d[132], replacement5), l });
    }
    
    private static void lambda$onCommand$11(final List list, final String s) {
        list.add(s);
    }
    
    private static void lambda$onCommand$10(final String replacement, final String s) {
        Vulcan_sT.Vulcan_f(s.replaceAll(Vulcan_n.d[174], replacement));
    }
    
    private static void lambda$onCommand$9(final Player player, final Player player2, final String s) {
        player.performCommand(s.replaceAll(Vulcan_n.d[122], player2.getName()));
    }
    
    private static void lambda$onCommand$8(final Check check, final Vulcan_eR vulcan_eR) {
        final long n = Vulcan_n.b ^ 0xC9A8EF8D093L ^ 0x1BEAE07A8A44L;
        final Vulcan__M vulcan_L = Vulcan_ez.INSTANCE.Vulcan_L();
        final long l = n;
        final AbstractCheck abstractCheck = (AbstractCheck)check;
        final String[] d = Vulcan_n.d;
        vulcan_L.Vulcan_z(new Object[] { l, abstractCheck, vulcan_eR, d[53] });
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_z(new Object[] { n, check, vulcan_eR, d[78] });
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_z(new Object[] { n, check, vulcan_eR, d[78] });
    }
    
    private void lambda$onCommand$7(final CommandSender commandSender, final String str) {
        this.Vulcan_W(new Object[] { commandSender, Vulcan_n.d[175] + str, Vulcan_n.b ^ 0x729A7BABEC6DL ^ 0x6D27EADD9A32L });
    }
    
    private void lambda$onCommand$6(final CommandSender commandSender, final String replacement, final String replacement2, final String replacement3, final String replacement4, final String replacement5, final String replacement6, final String replacement7, final String replacement8, final String replacement9, final String replacement10, final String replacement11, final String replacement12, final String replacement13, final String replacement14, final String replacement15, final String replacement16, final String replacement17, final String replacement18, final String replacement19, final String replacement20, final String replacement21, final String replacement22, final String replacement23, final String replacement24, final String replacement25, final String replacement26, final String replacement27, final String replacement28, final String replacement29, final String replacement30, final String replacement31, final String replacement32, final String replacement33, final String replacement34, final String replacement35, final String replacement36, final String replacement37, final String replacement38, final String replacement39, final String replacement40, final String s) {
        final long l = Vulcan_n.b ^ 0xF67229E09C9L ^ 0x10DAB3E87F96L;
        final String[] d = Vulcan_n.d;
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(d[17], replacement).replaceAll(d[65], replacement2).replaceAll(d[172], replacement3).replaceAll(d[123], replacement4).replaceAll(d[134], replacement5).replaceAll(d[135], replacement6).replaceAll(d[94], replacement7).replaceAll(d[7], replacement8).replaceAll(d[36], replacement9).replaceAll(d[40], replacement10).replaceAll(d[74], replacement11).replaceAll(d[111], replacement12).replaceAll(d[97], replacement13).replaceAll(d[38], replacement14).replaceAll(d[177], replacement15).replaceAll(d[82], replacement16).replaceAll(d[106], replacement17).replaceAll(d[39], replacement18).replaceAll(d[26], replacement19).replaceAll(d[117], replacement20).replaceAll(d[46], replacement21).replaceAll(d[156], replacement22).replaceAll(d[149], replacement23).replaceAll(d[83], replacement24).replaceAll(d[110], replacement25).replaceAll(d[118], replacement26).replaceAll(d[76], replacement27).replaceAll(d[155], replacement28).replaceAll(d[22], replacement29).replaceAll(d[140], replacement30).replaceAll(d[139], replacement31).replaceAll(d[2], replacement32).replaceAll(d[12], replacement33).replaceAll(d[152], replacement34).replaceAll(d[64], replacement35).replaceAll(d[173], replacement36).replaceAll(d[45], replacement37).replaceAll(d[84], replacement38).replaceAll(d[23], replacement39).replaceAll(d[8], replacement40), l });
    }
    
    private static Integer lambda$onCommand$5(final Integer n, final Integer n2) {
        return n;
    }
    
    private static Integer lambda$onCommand$4(final Integer n, final Integer n2) {
        return n;
    }
    
    private static Integer lambda$onCommand$3(final Integer n, final Integer n2) {
        return n;
    }
    
    private static Integer lambda$onCommand$2(final Integer n, final Integer n2) {
        return n;
    }
    
    private void lambda$onCommand$1(final CommandSender commandSender, final String s) {
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(Vulcan_n.d[133], Vulcan_ez.INSTANCE.Vulcan_p().getDescription().getVersion()), Vulcan_n.b ^ 0xBF7DD4B26A2L ^ 0x144A4C3D50FDL });
    }
    
    private void lambda$onCommand$0(final CommandSender commandSender, final String s) {
        this.Vulcan_W(new Object[] { commandSender, s.replaceAll(Vulcan_n.d[33], Vulcan_ez.INSTANCE.Vulcan_p().getDescription().getVersion()), Vulcan_n.b ^ 0x313C21210DEBL ^ 0x2E81B0577BB4L });
    }
    
    public static void Vulcan_o(final String vulcan_X) {
        Vulcan_n.Vulcan_X = vulcan_X;
    }
    
    public static String Vulcan_V() {
        return Vulcan_n.Vulcan_X;
    }
    
    static {
        b = Vulcan_a.a(-6970270227744430453L, -4580235962803367555L, MethodHandles.lookup().lookupClass()).a(130390137351159L);
        final String s = "OKW2c";
        final long n = Vulcan_n.b ^ 0x4174B80A9433L;
        Vulcan_o(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[179];
        int n2 = 0;
        String s2;
        int n3 = (s2 = "°\u0091\u00e5\u00cb!\u00d1¾º\b\u009cdsGº\u001d\u00889\u0010\u008cE\u00943\u001d4\u00d4iE\u0084S\u008e\u00d0¦\u0000²\u0018\u0011.\b\u000b\u00fc\u001cu\u001d\u00e8\u009aa\u00e3¸¼\u00e6;½I·%½}\u008bK\u0018\u009ff\u00c2\u0096\u0090E\u00f0\u00df®\u008ch¾\u0085\u0000±vM9\u001f\u0019L\u00f4k\u000e\u0010\u009e'\u00e0\u00c1A\u0019IH«A\u000f\u00c2\u001b·F\\\b\u00dfH\u009d[\u00fb\u00f3\u0082\u000f\u0018\u00cd\u00e3\u00c7\u0004¨'p\u00d0RS\u009f\u00cc\u000f\u00f6zHI\u007f¨¬B\u009eJv\u0018\u008cE\u00943\u001d4\u00d4i\u00ef\u0095\u008c¶\u00fa}¦¾yE¢\u0017\u0010\u00d95\u0019\u00101\u0084Z\u0010\u00fd\u0015_Z\u00d4\u00e4\u00e6W\u00c7\u00cbC\u000f\u0018Z_ \u0084\u00f6°W\u001b\u00fb«V\\j:\u0003¡\u008aT$\u001f¤\u0080´\t\b\u00e6¾\u007fµs\u00f7\u00ed\u00de\u0010\u008cE\u00943\u001d4\u00d4i\u0016*\u00d8º_\u00ef\u0087O\b¹@?\u000eW\u0013j\"\u0018\u009c\u0007\u00cd\u00fd{Q\u0086BF(\u00f2|(\u00ec\u00d4\u0016\u0097¿\u00e0\u0087«¶\r¶\u0010 \u0019¬\u009be¨\u00fe\u00d1\u00d5Td\u00fb\u00ccI®¿\u0018\u00e9ST\u00f0\u00d8 ®F\u007f\u00e7o\u0098\u00dd\u000eb\u00ed\u00df D»\u008dx\u0098¼\u00102\u00c7\u00c6^Rw\u0001\n\u0016\n\f\u00f4§!6\u008d\u0018\u00e2q\u00ad\u00d1\u0089=\u00cf\u00adb\u00fa¬\u0087\u000bL$y\u00c4s\u00e9\u00ea\\/(\u0019\u0010z¢}\u0011}\u0016\b\u0083^r\u00df\u001a\u0099\u00d4\u00fb\u0095\bIQ(¡¢I\u0003\u0092\u0018´\";[ #4=\u001f{\u00d1\u00f9R¢-\u00fc\u00d7Dt\u00e6(\u0096\u00cf+\u0018\u00f3n\u008ehv\u00c36\u00c8\u001c¾\u0099a¼-d±O(\u001dyF\u00d0&\u009a\u0018\u008cE\u00943\u001d4\u00d4i{\u008a\u00c9\u0007\u00f1\u001f²\u000e\u0013Y)]\u00ef\u008c4\u0092\b'B^]\f\u0016\u0003\u0005 H\u000eZR\u00d70@p \u00f9n\u0095B\u00f9@W!5\u009eA\u00d8\u00c2\u009e\u0005\u0016³µ\u008cld\u00ed@\u0018\u009c\u0007\u00cd\u00fd{Q\u0086B\n\u00ca\u00c5f?²\u00ad\u0017\u0081%'¾\u001d6\u00f9P\u0010K¤\u0001\u00cf·'oA\u0090\u00fc\u00ed\u0084[mµ?\u0018z¢}\u0011}\u0016\b\u0083\u0096\u0019¨V\u00d11\u00c7\u00842\\\rT¿)¤\u00c9\b\u0019Q\u001eZ\u00f6\u00c1D\u00ed\u0018\u00f3n\u008ehv\u00c36\u00c8\u00e5!8\u0012U\u00d1\u0015\u00da\u0014\u001c\u0015\u00c0i\u00e0\u00fbZ\u0018\u0011.\b\u000b\u00fc\u001cu\u001d\u0082\u00e1\u00cc\u000b²\u008fNt\u0016Q\u0090!\u00d8¢½&\b?[\u00e2_\u0090±m´\u0010b\u008e\u00eaH¯\u00f7>\u00ee{%\u00c1\\{§¤\u00e4 \u00ce^|\u0010NI\u009a\u0099\u00c2\u0086d\u00c2\u00ec\u0011\u00d6\u00e6\u0011Q\u00f7£U¡\u00e9\u009e\u000fN\u0013v\u0083\u00d0bo\b\u00c7«\u00ad\u0084\u00e4®D>\u0018L@i¤[2\u00dbD\u00dcGw\u00f2\u0094s\u00ca/7\u00e4cZ[[\u00ad\u0003\u0018\u009c\u0007\u00cd\u00fd{Q\u0086BF(\u00f2|(\u00ec\u00d4\u0016\u0097¿\u00e0\u0087«¶\r¶\u0010\u009c\u0007\u00cd\u00fd{Q\u0086BEJ^,\u00f7 |#\u0018\u009c\u0007\u00cd\u00fd{Q\u0086BD\u00f3Na=\u00f8\u00ad\u0095\u009c\u0086>\r\u0015%[s\u0018\u0010\u0097\u0098C\u007fgU}9\u0005\u00cb¨}\u008d»\u00e4K\u00cd\u007fVG(\u00c4!\u0018´\";[ #4=\u001f{\u00d1\u00f9R¢-\u00fc\u00d7Dt\u00e6(\u0096\u00cf+\u0010;@\u00e37\u0019\u00c2\u00fb·G\u00e7E\u00cfe\u008b\u00e3\u00fe\u0010§\u00e9*\u00cf\t ¼IF8+T\u00ed\u00d5\u00d1i\u0018\u00ffn.2\u0002\u00dcN\u0001\u00d9,uz¯»¿l\u009d_Ifq¿\u008c\u009d\u0018\u008cE\u00943\u001d4\u00d4i\u00d6\u00d5\u00cf\u0016'\u0080'm\u0087\u00c8\u009a\u008a\"2\u0010\u001e\u0018\u00f3n\u008ehv\u00c36\u00c8T\u00e5D\u001b\u00fd\u00ec2+C\u0010\u0001¤N\u008c\u00d29\u0018\u00d8@6T½\u001592\u00eatj\u00c1\u00d6\u008f\u0087\u001b\u0099\u001d>V~\u0001«\u0090\u0018Z_ \u0084\u00f6°W\u001b\u00fb«V\\j:\u0003¡\u008aT$\u001f¤\u0080´\t\u0018\u0081\u00c6\u0099\u00d6\u00d2v\u0004 \u00f5\u0091\u0012\b\u00d9}\u0014¦\u0092\u00adR\u00c0\u001bS¦\u00f1\u0010Z_ \u0084\u00f6°W\u001bv\u0002\u0010)c^.%\b\u00ea\u00eaM\u00f1~Z|\u0014\bº\u00eaU*U\u00df'\u00c1\u0010Y\u00fe:\u008c\u0011iµ\u00d1\u0000F¾\u009a§OU\u00f1\bI\u001dº\u00f2\u00f7\u000e\u00faL\b\u001f\u00ef\u00eb_\u001c\u0001¬\u00fa\u0010<¤OL\u00e8d\u00der£u\u0016\u0087\u007f\u00f9\u001cq\b\u001f\u00ef\u00eb_\u001c\u0001¬\u00fa\u0010\u001d\u00d5\u00e2\u00e7i\u0081¸<\u00c0\n¼\u00e70.9a\bC\"\u00e1xN\nuH\b\u0080F\u00e2\u0015\u00ef\u0083\u0085\u0086\u0010¡¬\u00c7¼i\u0082+D\u00959\u00cd\u0015\u0002·\u0089\f\u0010ZQ\u00c8\r\u0004\u0089\u00f0I\u0098¬\u00ca\u00dapZ\u00eb¤\u0018\u008cE\u00943\u001d4\u00d4i\u00d6v\u00ef\u00fd};0¡\u00e2±\u00dd»®¸\u00c4¤\u0010\u008cE\u00943\u001d4\u00d4i\u0003\u0085<\u00fbdZW\u0016\u00100w¼M&u¶C~:¤m6¼L\u00f3\b\"w\u0004\u00d2;µ\u00c86\b\u0097©\u008e\u00d1f\u00e6°O\b«j¹\u00d2\u009an¬\u00db\u0018°¶\u001d¸\u0081\u00e0µ\u00f8\u00ea \u00e4\u0085F[c\u00dcr\u00fe\u00fb\u0010\"\u0001\u0098\u0015\bRc\u0096\u0006¡2\u0018\u00fb\b\u0084\u00d9@\u0017\u0086f%µ\u0010x\u0087\u00fbl\u00ec«\u008a´\u00c4¼\u0086\n\u00dc\u008f\u0011)\u0018\u001d\u00d5\u00e2\u00e7i\u0081¸<¼\u0092?o$\u00c8·U\u00e5\u0002&»µ¬\u00c8Z\u0010\u009c\u0007\u00cd\u00fd{Q\u0086B\u00c4\u00e8\u009a\u001e\u00f5\u008c5w\u0010\u008a^\u0007I\u00d6\u009a*¦\u0014:\u00e2\u0087Z\u00ec\u0087\u00f4\u0018\u00f3n\u008ehv\u00c36\u00c8\u000f4\u001fm\u00f1\u00ad\u00d1'#-\u009e\u009c\u00d0aM|\b\u009c84`\u00e3µ\u00e4J\u0010Y\u00fe:\u008c\u0011iµ\u00d1\u0000F¾\u009a§OU\u00f1\u0010Z_ \u0084\u00f6°W\u001bv\u0002\u0010)c^.%\u0010+\u00d6\u0089c\u00d4\u0018:\u001fd9!1G.\u00d5\u0096\u0010\u00d3\u00f3;c\u00cea\u001a®X\u0000\u0096F\u000f¡\r\u00f5\u0018\u009c\u0007\u00cd\u00fd{Q\u0086BD2»\u00f3·W\u0004\u00cc\u0007\"R\u0092\u0086\u00fb\u000f\"\u0018\u00f3n\u008ehv\u00c36\u00c8\u00d0\u00cby\u007f\u0000£,±\u0003\fz\u001c\u00e9\u00ee»¢\u0018\u008cE\u00943\u001d4\u00d4i\u00f2\u0006\u0089\u00f7\u0003\u00c3|\u00f9\u00ed\u00e2k¼\u000b\u009fxD\bm\u0013}\u00f1\u00eef¨h\u0010\u001d\u00d5\u00e2\u00e7i\u0081¸<\u00c0\n¼\u00e70.9a\u0010\u009c\u0016\u001c\u00f8\u0084\u00cd!\u00ad_ª\u00ee\u00c37\u00c1\u009f\u009e\b\u00f7[¼W\u00fe\u0014\u0092\u0010\ba\u00ff\u00c4\u000fe\u00c9}\u008f\b\u00c1e\u00e7:\u001d\u0090\u0099|\b\u00ecq\u00d8@\u00cc?\"5 \u00ce^|\u0010NI\u009a\u0099\u00e3X\u00ef¹·\u00df\u001f:f\u009fd\u0010\u0012&I|Ka\r\u00c4\u001d\fu\u00dd\u0018\u008cE\u00943\u001d4\u00d4i\u00d6v\u00ef\u00fd};0¡\u00e2±\u00dd»®¸\u00c4¤\u00180w¼M&u¶C\u00c1T\u00e5©\u0090¸\u00f4\u00c0\u007f\u00d0}e\u00fd\u0007·\u00e5\u0018\t\u001eF\u009fr µ\u00cc\u00c9\u009d\u009f\u00ca5\u0018\u008b\u00e6}hO\u001d\u008c\u008f³\u00e8\u0010[\u0004\u0090(\u00d0\u009a\u0084%3\u00ee\u0080\u001f^W\u00eb\u00de\u0010\u009c\u0007\u00cd\u00fd{Q\u0086B\u000b\u00d4,\u00d4\u00d7\u00f2³\r\bIQ(¡¢I\u0003\u0092 Ve2\u0015\u00d8\u00ea\nV\u00cb\u0095H\u00de\u00d4\u0003¶\u000e¬§\u00d9h\u007f\u001a\u00e9´\u0092;\u00f5\u001b¿(F\u009c\u0018\u0095G?#\u001d5\u001e\u0099\u00da¤\u00d2\u001bS\u0083\u00ee\u0082a®\u0097\u00f7\u00c6\u00e9\u008fG\b{6|1~y\u0080J\u0018<¤OL\u00e8d\u00derB/¤\u009cc\u00d7n\rH\u009c>_\u00f5\\2\u0087\b\u00df¯\u00d1\u00df\u00fc\u00fe{\u00db\u0018+\u00d6\u0089c\u00d4\u0018:\u001f\u008a\u00cd*\bu\t\u0019\u000e·ZT\u00e3wB¨y\u0010\u00d6\u00e3'=\u00f6\u00c2\u00ee¸\u00f0\u0085T&\u00eb§¥\u0012\u0018\u009c\u0007\u00cd\u00fd{Q\u0086B\u0003\b½\u00f9©\u001b\u00d1\u00ed\u0090\u00d0\u00f6\u008e\u00ec\u00e9\u00dbk\b\u0097©\u008e\u00d1f\u00e6°O\u0010\b)t\u0016'4\u0012\u0015L\u0005\u001e\u0097\u001b\u000e9\u00d1\u0018\u00ec0}H\u00f6³\u00c1\u00f2\u00f1\u00de\u001c\u00f9I\u0085\u0087\u00d5\u007fª\u0095\u00c6©W\u00f2^\u0018\u00f3n\u008ehv\u00c36\u00c8\u00e8l\u000f\u0005½±\u0014Iy\u0007®\u000b¦\u00f8 ;\u0010\u009c\u0007\u00cd\u00fd{Q\u0086B¶_(Ao^\u00d86\u0018\u00ff\u00cb&J\u00cf2Xg\u0011¹,³\u00ad8¡\u009e\u0094\u00e5:\u00d3\u0005\u008cO8\u0010¾eoµ\u00fd\u009c\u0011½^D\u0003\u009e\u001b¦%\u007f\u0010ZQ\u00c8\r\u0004\u0089\u00f0I\u0098¬\u00ca\u00dapZ\u00eb¤@\u0007,\u0091\u00e1{\u001d½&\u0012\u001d\u00c1\r\u0089`K5\u00cd2\u00edF\u0015\u00caa@\u008a\u001d0£\u00da4C\u00df\u00d9|\u00ff|¬8e\u00c7´\u008b\n-\u00f3\u001d\u00eaZk\u0000\u0015\u00ea\u00fd\u00e2^w\u0007\u00fb(¸\u00e7y\u00d8h\u0010\u00d1\u000f\u0086\u00de\u0016\u008e%[\u00e1\u00cf\u00c3\u00fb´\u00f5W \u0018\u009c\u0007\u00cd\u00fd{Q\u0086B\u00f74º8\b¤\u00e7B\u00de\u00d7\u0098O¤L\u00dcY\u0018\u00f3n\u008ehv\u00c36\u00c8=~\u00c3r®#G\u001a\u00dbD\u00ecv\u0000\u00cd\u008d0\u0018z¢}\u0011}\u0016\b\u0083\u00f5»`\u00e4\u0010\u0015j\u00e9\u00c1\u00ed»\u00ff\u00e6F\u001cI\u0010\u00f5T°½\u00de\u001c©\u009d¼\u0086\u0087·\u0095½(\u001c\u0010ª\u009e\u0095/ª\u0093\u0086«2\u0091f9\u0082\u001f¿2\u0010\u00ddª\u0081\u00fe'\u00f6¯\u008c\u00c8\u00d2®\u008e¾\u00c0\u00e1\u00c9\u0010L@i¤[2\u00dbD,\u00edHi\u00d7\u00e5 ]\b¸_\u0003\u008ejTrc\b\r¨S³\u00c4\u0096¹\u00eb\u0010\u00e3(\u0016\u00f8]\u009f\u0002¹\u0000\u008f·¯\u008eJ¥\u00c3\u0018°¶\u001d¸\u0081\u00e0µ\u00f8m\u009f\u00f3\u0013\u008c\u0090\u00dc§W\u0081ª\u0011 \u0097\u00dfJ\u0018\u00f7tED\u009a\u0012\u0088W\u0017\u00f8\u0091¹\u00ccc\u00ebC\u008dF\u0013\u00cdb1\u00e0\u00c6\b\u00ea\u00eaM\u00f1~Z|\u0014\b\u009c84`\u00e3µ\u00e4J\u0010\u00f5T°½\u00de\u001c©\u009dvY©\u008fO\u0089\u00c9\u00ed\u0010\u0012\u00e5%\u00ed\u0001\u008b\u000fUS8KqB\u0086*a\u0010b\u008e\u00eaH¯\u00f7>\u00ee{%\u00c1\\{§¤\u00e4\u0010\u0010\u0097\u0098C\u007fgU}6\")\u00f3Gz?3\u00182\u00c7\u00c6^Rw\u0001\nVGQ0l²± _\t\u008d\u00ed[\u0082\u00da\u00e2\u00c0gIZ\r\u001e¶\u00cd\u00e9L\u00c8\u001a\u00f5&\u0080\u0088B\u00d3\u008a\u00f6\u00c61F^J\u00cdJ¨\u0014\u007fQ\u0092\u0095*:B\u00e0w\u00d4q©¥¥\u00fc%º.3y\u00d3J\u008aRº\u0087\u00e3L¨VA\u00f3\r\u00e1E-\u00e5£¼\u0088\u008a\u0082(\u008b\u0017YE\u009e\u00f5d\u00e0¾©\u0017\u00d7xv\u008a\u009e\u00fdmQ\u009a\u00ff1\u00e3\u001f0\u00caJ\u0006)\u008c\u00f3²¦\u00cc\u0010cp\u00f1\u00ce\u000bz!§M\u00cd\u00cd\u00e5\u001b\u0091\u00ce@\u00c0\u00e5M\u00ec*@]\u00d9\u00eb\u00ca\u001c°\u000bn_\u00df\u0084\u00d8\u00d6nª\u00fd\u0091\u0001Z)\u0019\u00e9k°le¦6xUD\u00e0\u00f7e\u0011\u0014\u00f6\u00d0\u009eI\u00dbs\u0011\u0091¦C2©\u0095V&\u001d\u00e1^Y\u00e2\u00f5\u008a\u0082¢\u0097]^¹\u0018\u001d\u00d5\u00e2\u00e7i\u0081¸<¼\u0092?o$\u00c8·U\u00e5\u0002&»µ¬\u00c8Z\u0010\u00f5T°½\u00de\u001c©\u009dw\u00e5\u00c2\u00fb\u00eb\u00d0º%\u0010\u008cE\u00943\u001d4\u00d4i=\t\u00045¾¯\u0083m\u0018\u00f3n\u008ehv\u00c36\u00c8*_^\u00d5d0\u0096³K\u00cb¶¤\u00fc6¥R \u00d0\u0087Rrhof\u0090\u00ea\u00c7T$¶Hi\u00da \u008f\u0085,\u00ffc\u00fd\u00f9\u009c\u00eeXI\u009c\u00c5\u00f8&\u0018\u00f5\u00f82\u009d(\u0017¾\u001cX7\u00fb\u00cd_§¾\u0090\u0014¢\u0099\u00c54!\u00f8\u001e\u0010\u009c\u0016\u001c\u00f8\u0084\u00cd!\u00ad_ª\u00ee\u00c37\u00c1\u009f\u009e\b¸_\u0003\u008ejTrc\u00101\u000b\u00c4\u00c1\u00c3\u00c9;±@{²\u0096\"\u00c8\u00dd:\u0010\u0081\u00c6\u0099\u00d6\u00d2v\u0004 RK7N\u008c\u007f\u008d\u001b\u0010\u0011.\b\u000b\u00fc\u001cu\u001d¥\u00f3\\\u00desKR\u0094\b«j¹\u00d2\u009an¬\u00db\u0018\u00f3n\u008ehv\u00c36\u00c8\u001f,I\r\u00e0±/¦\u009e\u00d3\u00cc\u0017I\u00cd&p\u0010\rJ\u0097\u00e65\u00d4\u00caW\u00d7'\t\u008d\bE3\u00d7\u0010ku\u0084¶©ª\u001e\u00c1a~s\u0086\u00fc\u00da\u0096\u00d4\u0010\u008cE\u00943\u001d4\u00d4i\u0083®\u00f5\u001c¤\u0089g\u00ee\u0010\u0018o\u0016\u00d6\f\u001d/}\n%\u00e5\u00d5\u0080\u0084Y\u00eb\u0010{¡¾\u00df\u008b\u00c1\u0099\u009b£¸\u00f4]\u00c7X\u00f3e\u0018\u00f3n\u008ehv\u00c36\u00c8\u00e6\u00c0\u000f\f\u00df\u0018\nJ\u00d0\u0017,ppk5\u00cc\u0018\u00f3n\u008ehv\u00c36\u00c8\u00c0\u00f7n\u0002¿\u00e4N'd\u00ca\u00c2´\u0000\u0082\u009f\u00d3\u0010)F\u00c0\u00ffR\u001c\u009d\t\u0012\u00c3\u0018\u00f9\u0000\u0094*\u00dd\u00105t\u0085\u00e7\u00f2\u008e\u00e5\u00d9\u0099\u00ce\u00f0\u0081\u008a\u00da¡\u00d8\u0018\u00f5\u00f82\u009d(\u0017¾\u001cX7\u00fb\u00cd_§¾\u0090\u0014¢\u0099\u00c54!\u00f8\u001e\bYk\u00f2\u009fhµ\tn\b\u00e9\u00fc\u0094o\u00fb\u00e6\u00c7\u00d9(*\u0012±$\u00d5\u00d9®a2\u008bJ\u00c5\u001b\u009a\u000b\u00c2\u00c9¯N\u009a<\u00df\u00f3hx\u00d7d\u00ed\u00d9V_O\u009aP`\u0007\u00f1\b~\u0018\u0010\u0011.\b\u000b\u00fc\u001cu\u001d\u00e3\"V\"9\u0010D\u00c2\u0010S\u0081\u00db\u00e2\u00d6AC\u007fc \u0084%\u00e4\u00f2C\u0087\b\u00ce\u0088\u0099\u009a\u0092\u008c«\u00e9\b\u00e9\u00fc\u0094o\u00fb\u00e6\u00c7\u00d9\u0010\u00d1\u000f\u0086\u00de\u0016\u008e%[\u00e1\u00cf\u00c3\u00fb´\u00f5W \u0018+\u00d6\u0089c\u00d4\u0018:\u001f\u008a\u00cd*\bu\t\u0019\u000e·ZT\u00e3wB¨y\u0018\u00f3n\u008ehv\u00c36\u00c8\u00e5!8\u0012U\u00d1\u0015\u00da\u0014\u001c\u0015\u00c0i\u00e0\u00fbZ\u0010\u0011x\u0003\u0000\r.,W\u00df\f\u0019\u00e6\u00804\u000e²\b°\u00ec~L\u00c4²b\u0013\u0010\u00cd\u00e3\u00c7\u0004¨'p\u00d0\u0089T(\u0014\r\u000e¶\u0080\u0018\u008cE\u00943\u001d4\u00d4i\u0087°r\u00d3;¾3!\u008a \u009b9\u008d\"\u00df\u00d2\u0010\u00ddª\u0081\u00fe'\u00f6¯\u008c\u00c8\u00d2®\u008e¾\u00c0\u00e1\u00c9\b°\u00ec~L\u00c4²b\u0013\b\u00ce\u0088\u0099\u009a\u0092\u008c«\u00e9").length();
        int n4 = 8;
        int n5 = -1;
    Label_0150:
        while (true) {
            while (true) {
                ++n5;
                final String s3 = s2;
                final int beginIndex = n5;
                String s4 = s3.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = b(instance.doFinal(s4.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                continue Label_0150;
                            }
                            n3 = (s2 = "\u009c\u0007\u00cd\u00fd{Q\u0086B\u00d7\u00d3\u00f5\u0002,[1\u0007\b\u0019Q\u001eZ\u00f6\u00c1D\u00ed").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                break;
                            }
                            break Label_0150;
                        }
                    }
                    ++n5;
                    final String s5 = s2;
                    final int beginIndex2 = n5;
                    s4 = s5.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
