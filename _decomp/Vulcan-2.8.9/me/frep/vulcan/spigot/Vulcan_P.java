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
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class Vulcan_P extends Vulcan_j implements CommandExecutor
{
    private static final long b;
    private static final String[] d;
    
    public boolean onCommand(final CommandSender p0, final Command p1, final String p2, final String[] p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          72133952080645
        //     6: lxor           
        //     7: lstore          5
        //     9: lload           5
        //    11: dup2           
        //    12: ldc2_w          27987593175708
        //    15: lxor           
        //    16: lstore          7
        //    18: dup2           
        //    19: ldc2_w          87502174128629
        //    22: lxor           
        //    23: lstore          9
        //    25: pop2           
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    29: astore          11
        //    31: aload_1        
        //    32: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //    35: bipush          23
        //    37: aaload         
        //    38: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //    43: aload           11
        //    45: ifnull          100
        //    48: ifne            97
        //    51: goto            58
        //    54: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: aload_1        
        //    60: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //    63: lload           9
        //    65: iconst_3       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x2         
        //    70: dup_x2         
        //    71: pop            
        //    72: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    75: iconst_2       
        //    76: swap           
        //    77: aastore        
        //    78: dup_x1         
        //    79: swap           
        //    80: iconst_1       
        //    81: swap           
        //    82: aastore        
        //    83: dup_x1         
        //    84: swap           
        //    85: iconst_0       
        //    86: swap           
        //    87: aastore        
        //    88: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //    91: iconst_1       
        //    92: ireturn        
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           4
        //    99: arraylength    
        //   100: aload           11
        //   102: ifnull          171
        //   105: ifne            154
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: aload_0        
        //   116: aload_1        
        //   117: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qr:Ljava/lang/String;
        //   120: lload           9
        //   122: iconst_3       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_2       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_1       
        //   138: swap           
        //   139: aastore        
        //   140: dup_x1         
        //   141: swap           
        //   142: iconst_0       
        //   143: swap           
        //   144: aastore        
        //   145: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //   148: iconst_1       
        //   149: ireturn        
        //   150: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload           4
        //   156: iconst_0       
        //   157: aaload         
        //   158: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   161: astore          18
        //   163: aload           18
        //   165: bipush          24
        //   167: aaload         
        //   168: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   171: aload           11
        //   173: ifnull          291
        //   176: ifeq            274
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   185: athrow         
        //   186: lload           7
        //   188: iconst_1       
        //   189: anewarray       Ljava/lang/Object;
        //   192: dup_x2         
        //   193: dup_x2         
        //   194: pop            
        //   195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   198: iconst_0       
        //   199: swap           
        //   200: aastore        
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_Qn.Vulcan_c:([Ljava/lang/Object;)I
        //   204: aload           11
        //   206: ifnull          273
        //   209: goto            216
        //   212: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: ifne            265
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: aload_0        
        //   227: aload_1        
        //   228: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yV:Ljava/lang/String;
        //   231: lload           9
        //   233: iconst_3       
        //   234: anewarray       Ljava/lang/Object;
        //   237: dup_x2         
        //   238: dup_x2         
        //   239: pop            
        //   240: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   243: iconst_2       
        //   244: swap           
        //   245: aastore        
        //   246: dup_x1         
        //   247: swap           
        //   248: iconst_1       
        //   249: swap           
        //   250: aastore        
        //   251: dup_x1         
        //   252: swap           
        //   253: iconst_0       
        //   254: swap           
        //   255: aastore        
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //   259: iconst_1       
        //   260: ireturn        
        //   261: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokestatic    me/frep/vulcan/spigot/Vulcan_Qn.Vulcan_M:([Ljava/lang/Object;)V
        //   272: iconst_1       
        //   273: ireturn        
        //   274: aload           4
        //   276: iconst_0       
        //   277: aaload         
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   281: astore          18
        //   283: aload           18
        //   285: bipush          21
        //   287: aaload         
        //   288: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   291: aload           11
        //   293: ifnull          924
        //   296: ifeq            904
        //   299: goto            306
        //   302: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   305: athrow         
        //   306: aload           4
        //   308: aload           11
        //   310: ifnull          373
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: arraylength    
        //   321: iconst_2       
        //   322: if_icmpge       371
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: aload_0        
        //   333: aload_1        
        //   334: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qr:Ljava/lang/String;
        //   337: lload           9
        //   339: iconst_3       
        //   340: anewarray       Ljava/lang/Object;
        //   343: dup_x2         
        //   344: dup_x2         
        //   345: pop            
        //   346: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   349: iconst_2       
        //   350: swap           
        //   351: aastore        
        //   352: dup_x1         
        //   353: swap           
        //   354: iconst_1       
        //   355: swap           
        //   356: aastore        
        //   357: dup_x1         
        //   358: swap           
        //   359: iconst_0       
        //   360: swap           
        //   361: aastore        
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //   365: iconst_1       
        //   366: ireturn        
        //   367: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: aload           4
        //   373: iconst_1       
        //   374: aaload         
        //   375: invokestatic    org/bukkit/Bukkit.getOfflinePlayer:(Ljava/lang/String;)Lorg/bukkit/OfflinePlayer;
        //   378: astore          12
        //   380: new             Lme/frep/vulcan/spigot/Vulcan_sG;
        //   383: dup            
        //   384: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   387: astore          18
        //   389: aload           18
        //   391: bipush          19
        //   393: aaload         
        //   394: invokespecial   me/frep/vulcan/spigot/Vulcan_sG.<init>:(Ljava/lang/String;)V
        //   397: astore          13
        //   399: new             Ljava/lang/StringBuilder;
        //   402: dup            
        //   403: invokespecial   java/lang/StringBuilder.<init>:()V
        //   406: astore          14
        //   408: iconst_2       
        //   409: istore          16
        //   411: iload           16
        //   413: aload           4
        //   415: arraylength    
        //   416: if_icmpge       455
        //   419: aload           14
        //   421: aload           4
        //   423: iload           16
        //   425: aaload         
        //   426: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   429: ldc             " "
        //   431: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   434: aload           11
        //   436: ifnull          457
        //   439: pop            
        //   440: iinc            16, 1
        //   443: aload           11
        //   445: ifnonnull       411
        //   448: goto            455
        //   451: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   454: athrow         
        //   455: aload           14
        //   457: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   460: astore          15
        //   462: aload           15
        //   464: aload           11
        //   466: ifnull          523
        //   469: invokevirtual   java/lang/String.isEmpty:()Z
        //   472: ifne            511
        //   475: goto            482
        //   478: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   481: athrow         
        //   482: aload           15
        //   484: aload           11
        //   486: ifnull          542
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: ldc             " "
        //   498: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   501: ifeq            530
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   514: iconst_5       
        //   515: aaload         
        //   516: goto            523
        //   519: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   522: athrow         
        //   523: astore          15
        //   525: aload           11
        //   527: ifnonnull       544
        //   530: aload           14
        //   532: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: astore          15
        //   544: aload           15
        //   546: invokevirtual   java/lang/String.length:()I
        //   549: istore          16
        //   551: aload           15
        //   553: iconst_0       
        //   554: iload           16
        //   556: iconst_1       
        //   557: isub           
        //   558: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   561: astore          15
        //   563: aload           13
        //   565: iconst_0       
        //   566: anewarray       Ljava/lang/Object;
        //   569: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   572: new             Ljava/lang/StringBuilder;
        //   575: dup            
        //   576: invokespecial   java/lang/StringBuilder.<init>:()V
        //   579: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   582: astore          18
        //   584: aload           18
        //   586: bipush          20
        //   588: aaload         
        //   589: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   592: aload           12
        //   594: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   599: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   602: aload           18
        //   604: bipush          15
        //   606: aaload         
        //   607: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   610: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   613: aload           12
        //   615: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   620: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   623: aload           13
        //   625: iconst_0       
        //   626: anewarray       Ljava/lang/Object;
        //   629: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   632: new             Ljava/lang/StringBuilder;
        //   635: dup            
        //   636: invokespecial   java/lang/StringBuilder.<init>:()V
        //   639: aload           18
        //   641: bipush          7
        //   643: aaload         
        //   644: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   647: aload           12
        //   649: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   654: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   657: aload           18
        //   659: bipush          10
        //   661: aaload         
        //   662: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   665: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   668: aload           12
        //   670: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   675: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //   678: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   681: aload           13
        //   683: iconst_0       
        //   684: anewarray       Ljava/lang/Object;
        //   687: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   690: new             Ljava/lang/StringBuilder;
        //   693: dup            
        //   694: invokespecial   java/lang/StringBuilder.<init>:()V
        //   697: aload           18
        //   699: bipush          7
        //   701: aaload         
        //   702: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   705: aload           12
        //   707: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   712: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   715: aload           18
        //   717: bipush          22
        //   719: aaload         
        //   720: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   723: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   726: invokestatic    java/util/Calendar.getInstance:()Ljava/util/Calendar;
        //   729: invokevirtual   java/util/Calendar.getTime:()Ljava/util/Date;
        //   732: invokevirtual   java/util/Date.toString:()Ljava/lang/String;
        //   735: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   738: aload           13
        //   740: iconst_0       
        //   741: anewarray       Ljava/lang/Object;
        //   744: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   747: new             Ljava/lang/StringBuilder;
        //   750: dup            
        //   751: invokespecial   java/lang/StringBuilder.<init>:()V
        //   754: aload           18
        //   756: bipush          7
        //   758: aaload         
        //   759: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   762: aload           12
        //   764: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   769: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   772: aload           18
        //   774: bipush          25
        //   776: aaload         
        //   777: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   780: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   783: aload           15
        //   785: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   788: aload           13
        //   790: iconst_0       
        //   791: anewarray       Ljava/lang/Object;
        //   794: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   797: new             Ljava/lang/StringBuilder;
        //   800: dup            
        //   801: invokespecial   java/lang/StringBuilder.<init>:()V
        //   804: aload           18
        //   806: bipush          7
        //   808: aaload         
        //   809: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   812: aload           12
        //   814: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //   819: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   822: aload           18
        //   824: bipush          11
        //   826: aaload         
        //   827: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   830: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   833: aload_1        
        //   834: invokeinterface org/bukkit/command/CommandSender.getName:()Ljava/lang/String;
        //   839: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   842: aload           13
        //   844: iconst_0       
        //   845: anewarray       Ljava/lang/Object;
        //   848: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_h:([Ljava/lang/Object;)V
        //   851: aload           4
        //   853: iconst_1       
        //   854: aaload         
        //   855: astore          17
        //   857: aload_0        
        //   858: aload_1        
        //   859: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qG:Ljava/lang/String;
        //   862: aload           18
        //   864: iconst_0       
        //   865: aaload         
        //   866: aload           17
        //   868: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   871: lload           9
        //   873: iconst_3       
        //   874: anewarray       Ljava/lang/Object;
        //   877: dup_x2         
        //   878: dup_x2         
        //   879: pop            
        //   880: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   883: iconst_2       
        //   884: swap           
        //   885: aastore        
        //   886: dup_x1         
        //   887: swap           
        //   888: iconst_1       
        //   889: swap           
        //   890: aastore        
        //   891: dup_x1         
        //   892: swap           
        //   893: iconst_0       
        //   894: swap           
        //   895: aastore        
        //   896: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //   899: aload           11
        //   901: ifnonnull       2194
        //   904: aload           4
        //   906: iconst_0       
        //   907: aaload         
        //   908: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   911: bipush          17
        //   913: aaload         
        //   914: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   917: goto            924
        //   920: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   923: athrow         
        //   924: aload           11
        //   926: ifnull          1455
        //   929: ifeq            1435
        //   932: goto            939
        //   935: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   938: athrow         
        //   939: new             Lme/frep/vulcan/spigot/Vulcan_sG;
        //   942: dup            
        //   943: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   946: astore          18
        //   948: aload           18
        //   950: iconst_4       
        //   951: aaload         
        //   952: invokespecial   me/frep/vulcan/spigot/Vulcan_sG.<init>:(Ljava/lang/String;)V
        //   955: astore          12
        //   957: aload           11
        //   959: ifnull          1061
        //   962: aload           12
        //   964: iconst_0       
        //   965: anewarray       Ljava/lang/Object;
        //   968: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   971: ifnull          1021
        //   974: goto            981
        //   977: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   980: athrow         
        //   981: aload           12
        //   983: iconst_0       
        //   984: anewarray       Ljava/lang/Object;
        //   987: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //   990: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //   993: bipush          12
        //   995: aaload         
        //   996: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //   999: aload           11
        //  1001: ifnull          1084
        //  1004: goto            1011
        //  1007: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1010: athrow         
        //  1011: ifnonnull       1063
        //  1014: goto            1021
        //  1017: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1020: athrow         
        //  1021: aload_0        
        //  1022: aload_1        
        //  1023: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yV:Ljava/lang/String;
        //  1026: lload           9
        //  1028: iconst_3       
        //  1029: anewarray       Ljava/lang/Object;
        //  1032: dup_x2         
        //  1033: dup_x2         
        //  1034: pop            
        //  1035: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1038: iconst_2       
        //  1039: swap           
        //  1040: aastore        
        //  1041: dup_x1         
        //  1042: swap           
        //  1043: iconst_1       
        //  1044: swap           
        //  1045: aastore        
        //  1046: dup_x1         
        //  1047: swap           
        //  1048: iconst_0       
        //  1049: swap           
        //  1050: aastore        
        //  1051: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1054: goto            1061
        //  1057: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1060: athrow         
        //  1061: iconst_1       
        //  1062: ireturn        
        //  1063: aload           12
        //  1065: iconst_0       
        //  1066: anewarray       Ljava/lang/Object;
        //  1069: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1072: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1075: astore          18
        //  1077: aload           18
        //  1079: iconst_1       
        //  1080: aaload         
        //  1081: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //  1084: iconst_0       
        //  1085: invokeinterface org/bukkit/configuration/ConfigurationSection.getKeys:(Z)Ljava/util/Set;
        //  1090: astore          13
        //  1092: aload           13
        //  1094: invokeinterface java/util/Set.isEmpty:()Z
        //  1099: aload           11
        //  1101: ifnull          1155
        //  1104: ifeq            1156
        //  1107: goto            1114
        //  1110: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1113: athrow         
        //  1114: aload_0        
        //  1115: aload_1        
        //  1116: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yV:Ljava/lang/String;
        //  1119: lload           9
        //  1121: iconst_3       
        //  1122: anewarray       Ljava/lang/Object;
        //  1125: dup_x2         
        //  1126: dup_x2         
        //  1127: pop            
        //  1128: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1131: iconst_2       
        //  1132: swap           
        //  1133: aastore        
        //  1134: dup_x1         
        //  1135: swap           
        //  1136: iconst_1       
        //  1137: swap           
        //  1138: aastore        
        //  1139: dup_x1         
        //  1140: swap           
        //  1141: iconst_0       
        //  1142: swap           
        //  1143: aastore        
        //  1144: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1147: iconst_1       
        //  1148: goto            1155
        //  1151: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1154: athrow         
        //  1155: ireturn        
        //  1156: new             Ljava/util/ArrayList;
        //  1159: dup            
        //  1160: invokespecial   java/util/ArrayList.<init>:()V
        //  1163: astore          14
        //  1165: aload           13
        //  1167: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //  1172: astore          15
        //  1174: aload           15
        //  1176: invokeinterface java/util/Iterator.hasNext:()Z
        //  1181: ifeq            1273
        //  1184: aload           15
        //  1186: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1191: checkcast       Ljava/lang/String;
        //  1194: astore          16
        //  1196: aload           12
        //  1198: iconst_0       
        //  1199: anewarray       Ljava/lang/Object;
        //  1202: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1205: new             Ljava/lang/StringBuilder;
        //  1208: dup            
        //  1209: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1212: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1215: astore          18
        //  1217: aload           18
        //  1219: bipush          7
        //  1221: aaload         
        //  1222: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1225: aload           16
        //  1227: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1230: aload           18
        //  1232: bipush          8
        //  1234: aaload         
        //  1235: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1238: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1241: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getString:(Ljava/lang/String;)Ljava/lang/String;
        //  1244: astore          17
        //  1246: aload           14
        //  1248: aload           17
        //  1250: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //  1255: pop            
        //  1256: aload           11
        //  1258: ifnull          1306
        //  1261: aload           11
        //  1263: ifnonnull       1174
        //  1266: goto            1273
        //  1269: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1272: athrow         
        //  1273: aload_0        
        //  1274: aload_1        
        //  1275: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_L:Ljava/lang/String;
        //  1278: lload           9
        //  1280: iconst_3       
        //  1281: anewarray       Ljava/lang/Object;
        //  1284: dup_x2         
        //  1285: dup_x2         
        //  1286: pop            
        //  1287: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1290: iconst_2       
        //  1291: swap           
        //  1292: aastore        
        //  1293: dup_x1         
        //  1294: swap           
        //  1295: iconst_1       
        //  1296: swap           
        //  1297: aastore        
        //  1298: dup_x1         
        //  1299: swap           
        //  1300: iconst_0       
        //  1301: swap           
        //  1302: aastore        
        //  1303: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1306: aload           14
        //  1308: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  1313: astore          15
        //  1315: aload           15
        //  1317: invokeinterface java/util/Iterator.hasNext:()Z
        //  1322: ifeq            1397
        //  1325: aload           15
        //  1327: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1332: checkcast       Ljava/lang/String;
        //  1335: astore          16
        //  1337: aload_0        
        //  1338: aload_1        
        //  1339: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ir:Ljava/lang/String;
        //  1342: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1345: iconst_2       
        //  1346: aaload         
        //  1347: aload           16
        //  1349: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1352: lload           9
        //  1354: iconst_3       
        //  1355: anewarray       Ljava/lang/Object;
        //  1358: dup_x2         
        //  1359: dup_x2         
        //  1360: pop            
        //  1361: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1364: iconst_2       
        //  1365: swap           
        //  1366: aastore        
        //  1367: dup_x1         
        //  1368: swap           
        //  1369: iconst_1       
        //  1370: swap           
        //  1371: aastore        
        //  1372: dup_x1         
        //  1373: swap           
        //  1374: iconst_0       
        //  1375: swap           
        //  1376: aastore        
        //  1377: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1380: aload           11
        //  1382: ifnull          1430
        //  1385: aload           11
        //  1387: ifnonnull       1315
        //  1390: goto            1397
        //  1393: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1396: athrow         
        //  1397: aload_0        
        //  1398: aload_1        
        //  1399: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_L:Ljava/lang/String;
        //  1402: lload           9
        //  1404: iconst_3       
        //  1405: anewarray       Ljava/lang/Object;
        //  1408: dup_x2         
        //  1409: dup_x2         
        //  1410: pop            
        //  1411: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1414: iconst_2       
        //  1415: swap           
        //  1416: aastore        
        //  1417: dup_x1         
        //  1418: swap           
        //  1419: iconst_1       
        //  1420: swap           
        //  1421: aastore        
        //  1422: dup_x1         
        //  1423: swap           
        //  1424: iconst_0       
        //  1425: swap           
        //  1426: aastore        
        //  1427: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1430: aload           11
        //  1432: ifnonnull       2194
        //  1435: aload           4
        //  1437: iconst_0       
        //  1438: aaload         
        //  1439: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1442: bipush          13
        //  1444: aaload         
        //  1445: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //  1448: goto            1455
        //  1451: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1454: athrow         
        //  1455: aload           11
        //  1457: ifnull          2193
        //  1460: ifeq            2152
        //  1463: goto            1470
        //  1466: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1469: athrow         
        //  1470: aload           4
        //  1472: aload           11
        //  1474: ifnull          1537
        //  1477: goto            1484
        //  1480: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1483: athrow         
        //  1484: arraylength    
        //  1485: iconst_1       
        //  1486: if_icmpne       1535
        //  1489: goto            1496
        //  1492: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1495: athrow         
        //  1496: aload_0        
        //  1497: aload_1        
        //  1498: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mr:Ljava/lang/String;
        //  1501: lload           9
        //  1503: iconst_3       
        //  1504: anewarray       Ljava/lang/Object;
        //  1507: dup_x2         
        //  1508: dup_x2         
        //  1509: pop            
        //  1510: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1513: iconst_2       
        //  1514: swap           
        //  1515: aastore        
        //  1516: dup_x1         
        //  1517: swap           
        //  1518: iconst_1       
        //  1519: swap           
        //  1520: aastore        
        //  1521: dup_x1         
        //  1522: swap           
        //  1523: iconst_0       
        //  1524: swap           
        //  1525: aastore        
        //  1526: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1529: iconst_1       
        //  1530: ireturn        
        //  1531: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1534: athrow         
        //  1535: aload           4
        //  1537: iconst_1       
        //  1538: aaload         
        //  1539: astore          12
        //  1541: aload           12
        //  1543: invokestatic    org/bukkit/Bukkit.getOfflinePlayer:(Ljava/lang/String;)Lorg/bukkit/OfflinePlayer;
        //  1546: astore          13
        //  1548: aload           13
        //  1550: invokeinterface org/bukkit/OfflinePlayer.getUniqueId:()Ljava/util/UUID;
        //  1555: astore          14
        //  1557: new             Lme/frep/vulcan/spigot/Vulcan_sG;
        //  1560: dup            
        //  1561: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1564: astore          18
        //  1566: aload           18
        //  1568: iconst_4       
        //  1569: aaload         
        //  1570: invokespecial   me/frep/vulcan/spigot/Vulcan_sG.<init>:(Ljava/lang/String;)V
        //  1573: astore          15
        //  1575: aload           11
        //  1577: ifnull          1678
        //  1580: aload           15
        //  1582: iconst_0       
        //  1583: anewarray       Ljava/lang/Object;
        //  1586: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1589: ifnull          1638
        //  1592: goto            1599
        //  1595: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1598: athrow         
        //  1599: aload           15
        //  1601: iconst_0       
        //  1602: anewarray       Ljava/lang/Object;
        //  1605: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1608: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1611: iconst_1       
        //  1612: aaload         
        //  1613: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //  1616: aload           11
        //  1618: ifnull          1701
        //  1621: goto            1628
        //  1624: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1627: athrow         
        //  1628: ifnonnull       1680
        //  1631: goto            1638
        //  1634: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1637: athrow         
        //  1638: aload_0        
        //  1639: aload_1        
        //  1640: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yV:Ljava/lang/String;
        //  1643: lload           9
        //  1645: iconst_3       
        //  1646: anewarray       Ljava/lang/Object;
        //  1649: dup_x2         
        //  1650: dup_x2         
        //  1651: pop            
        //  1652: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1655: iconst_2       
        //  1656: swap           
        //  1657: aastore        
        //  1658: dup_x1         
        //  1659: swap           
        //  1660: iconst_1       
        //  1661: swap           
        //  1662: aastore        
        //  1663: dup_x1         
        //  1664: swap           
        //  1665: iconst_0       
        //  1666: swap           
        //  1667: aastore        
        //  1668: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  1671: goto            1678
        //  1674: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1677: athrow         
        //  1678: iconst_1       
        //  1679: ireturn        
        //  1680: aload           15
        //  1682: iconst_0       
        //  1683: anewarray       Ljava/lang/Object;
        //  1686: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1689: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1692: astore          18
        //  1694: aload           18
        //  1696: iconst_1       
        //  1697: aaload         
        //  1698: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //  1701: iconst_0       
        //  1702: invokeinterface org/bukkit/configuration/ConfigurationSection.getKeys:(Z)Ljava/util/Set;
        //  1707: astore          16
        //  1709: aload           14
        //  1711: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //  1714: astore          17
        //  1716: aload           16
        //  1718: aload           17
        //  1720: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //  1725: aload           11
        //  1727: ifnull          2146
        //  1730: ifeq            2105
        //  1733: goto            1740
        //  1736: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1739: athrow         
        //  1740: aload           15
        //  1742: iconst_0       
        //  1743: anewarray       Ljava/lang/Object;
        //  1746: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1749: new             Ljava/lang/StringBuilder;
        //  1752: dup            
        //  1753: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1756: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1759: bipush          7
        //  1761: aaload         
        //  1762: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1765: aload           17
        //  1767: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1770: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1773: bipush          8
        //  1775: aaload         
        //  1776: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1779: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1782: aconst_null    
        //  1783: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  1786: aload           15
        //  1788: iconst_0       
        //  1789: anewarray       Ljava/lang/Object;
        //  1792: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1795: new             Ljava/lang/StringBuilder;
        //  1798: dup            
        //  1799: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1802: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1805: bipush          7
        //  1807: aaload         
        //  1808: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1811: aload           17
        //  1813: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1816: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1819: bipush          9
        //  1821: aaload         
        //  1822: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1825: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1828: aconst_null    
        //  1829: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  1832: aload           15
        //  1834: iconst_0       
        //  1835: anewarray       Ljava/lang/Object;
        //  1838: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1841: new             Ljava/lang/StringBuilder;
        //  1844: dup            
        //  1845: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1848: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1851: bipush          7
        //  1853: aaload         
        //  1854: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1857: aload           17
        //  1859: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1862: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1865: bipush          6
        //  1867: aaload         
        //  1868: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1871: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1874: aconst_null    
        //  1875: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  1878: aload           15
        //  1880: iconst_0       
        //  1881: anewarray       Ljava/lang/Object;
        //  1884: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1887: new             Ljava/lang/StringBuilder;
        //  1890: dup            
        //  1891: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1894: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1897: bipush          7
        //  1899: aaload         
        //  1900: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1903: aload           17
        //  1905: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1908: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1911: iconst_3       
        //  1912: aaload         
        //  1913: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1916: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1919: aconst_null    
        //  1920: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  1923: aload           15
        //  1925: iconst_0       
        //  1926: anewarray       Ljava/lang/Object;
        //  1929: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1932: new             Ljava/lang/StringBuilder;
        //  1935: dup            
        //  1936: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1939: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1942: bipush          7
        //  1944: aaload         
        //  1945: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1948: aload           17
        //  1950: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1953: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1956: bipush          14
        //  1958: aaload         
        //  1959: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1962: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1965: aconst_null    
        //  1966: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  1969: aload           15
        //  1971: iconst_0       
        //  1972: anewarray       Ljava/lang/Object;
        //  1975: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  1978: new             Ljava/lang/StringBuilder;
        //  1981: dup            
        //  1982: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1985: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  1988: bipush          7
        //  1990: aaload         
        //  1991: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1994: aload           17
        //  1996: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1999: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  2002: bipush          16
        //  2004: aaload         
        //  2005: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2008: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2011: aconst_null    
        //  2012: invokevirtual   org/bukkit/configuration/file/FileConfiguration.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  2015: aload           15
        //  2017: iconst_0       
        //  2018: anewarray       Ljava/lang/Object;
        //  2021: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_E:([Ljava/lang/Object;)Lorg/bukkit/configuration/file/FileConfiguration;
        //  2024: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  2027: iconst_1       
        //  2028: aaload         
        //  2029: invokevirtual   org/bukkit/configuration/file/FileConfiguration.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //  2032: aload           17
        //  2034: aconst_null    
        //  2035: invokeinterface org/bukkit/configuration/ConfigurationSection.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //  2040: aload           15
        //  2042: iconst_0       
        //  2043: anewarray       Ljava/lang/Object;
        //  2046: invokevirtual   me/frep/vulcan/spigot/Vulcan_sG.Vulcan_h:([Ljava/lang/Object;)V
        //  2049: aload_0        
        //  2050: aload_1        
        //  2051: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rm:Ljava/lang/String;
        //  2054: getstatic       me/frep/vulcan/spigot/Vulcan_P.d:[Ljava/lang/String;
        //  2057: bipush          18
        //  2059: aaload         
        //  2060: aload           12
        //  2062: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  2065: lload           9
        //  2067: iconst_3       
        //  2068: anewarray       Ljava/lang/Object;
        //  2071: dup_x2         
        //  2072: dup_x2         
        //  2073: pop            
        //  2074: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2077: iconst_2       
        //  2078: swap           
        //  2079: aastore        
        //  2080: dup_x1         
        //  2081: swap           
        //  2082: iconst_1       
        //  2083: swap           
        //  2084: aastore        
        //  2085: dup_x1         
        //  2086: swap           
        //  2087: iconst_0       
        //  2088: swap           
        //  2089: aastore        
        //  2090: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  2093: aload           11
        //  2095: ifnonnull       2147
        //  2098: goto            2105
        //  2101: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2104: athrow         
        //  2105: aload_0        
        //  2106: aload_1        
        //  2107: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MO:Ljava/lang/String;
        //  2110: lload           9
        //  2112: iconst_3       
        //  2113: anewarray       Ljava/lang/Object;
        //  2116: dup_x2         
        //  2117: dup_x2         
        //  2118: pop            
        //  2119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2122: iconst_2       
        //  2123: swap           
        //  2124: aastore        
        //  2125: dup_x1         
        //  2126: swap           
        //  2127: iconst_1       
        //  2128: swap           
        //  2129: aastore        
        //  2130: dup_x1         
        //  2131: swap           
        //  2132: iconst_0       
        //  2133: swap           
        //  2134: aastore        
        //  2135: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  2138: iconst_1       
        //  2139: goto            2146
        //  2142: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2145: athrow         
        //  2146: ireturn        
        //  2147: aload           11
        //  2149: ifnonnull       2194
        //  2152: aload_0        
        //  2153: aload_1        
        //  2154: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qr:Ljava/lang/String;
        //  2157: lload           9
        //  2159: iconst_3       
        //  2160: anewarray       Ljava/lang/Object;
        //  2163: dup_x2         
        //  2164: dup_x2         
        //  2165: pop            
        //  2166: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2169: iconst_2       
        //  2170: swap           
        //  2171: aastore        
        //  2172: dup_x1         
        //  2173: swap           
        //  2174: iconst_1       
        //  2175: swap           
        //  2176: aastore        
        //  2177: dup_x1         
        //  2178: swap           
        //  2179: iconst_0       
        //  2180: swap           
        //  2181: aastore        
        //  2182: invokevirtual   me/frep/vulcan/spigot/Vulcan_P.Vulcan_W:([Ljava/lang/Object;)V
        //  2185: iconst_1       
        //  2186: goto            2193
        //  2189: invokestatic    me/frep/vulcan/spigot/Vulcan_P.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2192: athrow         
        //  2193: ireturn        
        //  2194: iconst_1       
        //  2195: ireturn        
        //    StackMapTable: 00 6B FF 00 36 00 09 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 00 01 07 00 13 03 62 07 00 13 03 42 01 4A 07 00 13 03 62 07 00 13 03 50 01 4A 07 00 13 03 59 07 00 13 43 01 45 07 00 13 03 62 07 00 13 03 47 01 00 50 01 4A 07 00 13 03 49 07 00 13 43 07 00 2E 47 07 00 13 03 62 07 00 13 03 41 07 00 2E FF 00 25 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 66 07 00 5E 07 00 63 00 01 00 07 00 2E 00 00 67 07 00 13 03 41 07 00 63 FF 00 14 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 66 07 00 5E 07 00 63 07 00 2D 01 00 07 00 2E 00 01 07 00 13 03 49 07 00 13 43 07 00 2D 4A 07 00 13 03 47 07 00 13 43 07 00 2D 06 47 07 00 13 43 07 00 2D 01 FF 01 67 00 09 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 00 00 4F 07 00 13 43 01 4A 07 00 13 03 FF 00 25 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 00 00 00 00 00 07 00 2E 00 01 07 00 13 03 59 07 00 13 43 07 00 B4 45 07 00 13 03 63 07 00 13 03 01 54 07 00 B4 FF 00 19 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 00 00 00 00 07 00 2E 00 01 07 00 13 03 64 07 00 13 43 01 00 FF 00 11 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 07 00 BD 07 00 C4 00 00 07 00 2E 00 00 FF 00 5E 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 07 00 BD 07 00 C4 07 00 2D 07 00 2D 07 00 2E 00 01 07 00 13 FF 00 03 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 07 00 BD 07 00 C4 00 00 07 00 2E 00 00 20 08 FF 00 4D 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 07 00 BD 07 00 C4 07 00 2D 00 07 00 2E 00 01 07 00 13 FF 00 03 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 5E 07 00 BA 07 00 BD 07 00 C4 00 00 07 00 2E 00 00 20 FF 00 04 00 09 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 00 00 4F 07 00 13 43 01 4A 07 00 13 03 49 07 00 13 43 07 00 2E 47 07 00 13 03 62 07 00 13 03 41 07 00 2E FF 00 39 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 2D 07 00 66 07 00 95 07 00 5E 00 00 07 00 2E 00 01 07 00 13 03 58 07 00 13 43 07 00 B4 45 07 00 13 03 63 07 00 13 03 01 54 07 00 B4 FF 00 22 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 2D 07 00 66 07 00 95 07 00 5E 07 00 BA 07 00 2D 07 00 2E 00 01 07 00 13 03 F7 01 68 07 00 13 03 64 07 00 13 43 01 00 FF 00 04 00 09 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 00 00 64 07 00 13 43 01 FF 00 00 00 10 07 00 02 07 00 25 07 00 2B 07 00 2D 07 00 2E 04 04 04 07 00 2D 07 00 3A 07 00 3A 07 00 EA 07 00 3A 00 00 07 00 2E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  31     51     54     58     Ljava/lang/RuntimeException;
        //  48     93     93     97     Ljava/lang/RuntimeException;
        //  100    108    111    115    Ljava/lang/RuntimeException;
        //  105    150    150    154    Ljava/lang/RuntimeException;
        //  171    179    182    186    Ljava/lang/RuntimeException;
        //  176    209    212    216    Ljava/lang/RuntimeException;
        //  186    219    222    226    Ljava/lang/RuntimeException;
        //  216    261    261    265    Ljava/lang/RuntimeException;
        //  291    299    302    306    Ljava/lang/RuntimeException;
        //  296    313    316    320    Ljava/lang/RuntimeException;
        //  306    325    328    332    Ljava/lang/RuntimeException;
        //  320    367    367    371    Ljava/lang/RuntimeException;
        //  419    448    451    455    Ljava/lang/RuntimeException;
        //  462    475    478    482    Ljava/lang/RuntimeException;
        //  469    489    492    496    Ljava/lang/RuntimeException;
        //  482    504    507    511    Ljava/lang/RuntimeException;
        //  496    516    519    523    Ljava/lang/RuntimeException;
        //  525    535    538    542    Ljava/lang/RuntimeException;
        //  857    917    920    924    Ljava/lang/RuntimeException;
        //  924    932    935    939    Ljava/lang/RuntimeException;
        //  957    974    977    981    Ljava/lang/RuntimeException;
        //  962    1004   1007   1011   Ljava/lang/RuntimeException;
        //  981    1014   1017   1021   Ljava/lang/RuntimeException;
        //  1011   1054   1057   1061   Ljava/lang/RuntimeException;
        //  1092   1107   1110   1114   Ljava/lang/RuntimeException;
        //  1104   1148   1151   1155   Ljava/lang/RuntimeException;
        //  1246   1266   1269   1273   Ljava/lang/RuntimeException;
        //  1337   1390   1393   1397   Ljava/lang/RuntimeException;
        //  1430   1448   1451   1455   Ljava/lang/RuntimeException;
        //  1455   1463   1466   1470   Ljava/lang/RuntimeException;
        //  1460   1477   1480   1484   Ljava/lang/RuntimeException;
        //  1470   1489   1492   1496   Ljava/lang/RuntimeException;
        //  1484   1531   1531   1535   Ljava/lang/RuntimeException;
        //  1575   1592   1595   1599   Ljava/lang/RuntimeException;
        //  1580   1621   1624   1628   Ljava/lang/RuntimeException;
        //  1599   1631   1634   1638   Ljava/lang/RuntimeException;
        //  1628   1671   1674   1678   Ljava/lang/RuntimeException;
        //  1716   1733   1736   1740   Ljava/lang/RuntimeException;
        //  1730   2098   2101   2105   Ljava/lang/RuntimeException;
        //  1740   2139   2142   2146   Ljava/lang/RuntimeException;
        //  2147   2186   2189   2193   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0186:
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
        b = Vulcan_a.a(6304287811972835374L, 5180213935626933785L, MethodHandles.lookup().lookupClass()).a(192279203071129L);
        final long n = Vulcan_P.b ^ 0x570429CE753CL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[26];
        int n2 = 0;
        String s;
        int n3 = (s = "¡\u00cb¿\u00ce=³4Q\u00ca\u0001\u00f6\u00dfTt\u009a\u0082\u0010ZOa\u007f\u0095¡J\"\u00e8]Z\u0018\u0010W¬\u0086\b\u0004j\u009d\u0006d\r\u00d8\u00cd\u0010\u0082\u00f0\ta\u0096\u00f4\u00c4\u0005h\u00c82\u00ca\u00d3)°\u0002\u0010\u008f\u00fc+P=0+'\u00dbU©\u0000\u0086¶4\u00cb\u0018n\u00c5\u00f0\u009c\u009a\u00d7;µ¥!Oa\u001d\u0091\u007f\u00c7l\u009e\u00f7²¯m¦\u00ed\bw°4k_\u009e&\u00e0\u0010ZOa\u007f\u0095¡J\"\u0091\u00fc¥;\u009a\u00cco\u00fb\b\u001c\u0083¾V\u00ef\u0084u\u00f7\b¯\u001dI\u00d9\u00dbF)\u00f3\b¯\u001dI\u00d9\u00dbF)\u00f3\u0010\u0082\u00f0\ta\u0096\u00f4\u00c4\u0005h\u00c82\u00ca\u00d3)°\u0002\u0010ZOa\u007f\u0095¡J\"\u00e8]Z\u0018\u0010W¬\u0086\b\u00eb\u00ff\u0016[\u00fa½§^\u0010U\u0096\u009f}%¥¶\u00cb\u00cd\u000351?\u00c1¹\u0006\b\u001c\u0083¾V\u00ef\u0084u\u00f7\b\u0003P \u001b\u0098\u0093r£\b\u00d1.³9\u00fdv\u0092,\u0010¡\u00cb¿\u00ce=³4Q\u00ca\u0001\u00f6\u00dfTt\u009a\u0082\u0010\u008f\u00fc+P=0+'\u00dbU©\u0000\u0086¶4\u00cb\u0010ZOa\u007f\u0095¡J\"\u0091\u00fc¥;\u009a\u00cco\u00fb\b\u00fb\u0015B8#³\u0000f\b\u0003P \u001b\u0098\u0093r£\u0010d£¡~!H\u0002GT4\u000fUB{\u00ec+").length();
        int n4 = 16;
        int n5 = -1;
    Label_0143:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = b(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "\u00e8e\u0099\u00ed\u00e9·&V\bw°4k_\u009e&\u00e0").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0143;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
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
