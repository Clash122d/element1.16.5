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
import me.frep.vulcan.spigot.check.api.CheckInfo;
import java.awt.Color;
import me.frep.vulcan.spigot.check.AbstractCheck;
import com.google.common.io.ByteArrayDataOutput;
import org.bukkit.plugin.Plugin;
import com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;

public class Vulcan_er
{
    private static String Vulcan_u;
    private static final long a;
    private static final String[] b;
    
    public void Vulcan_B(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore          4
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan_er.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          54400937971924
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          96236634999693
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          83837980213544
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          17452704156071
        //    62: lxor           
        //    63: lstore          12
        //    65: dup2           
        //    66: ldc2_w          156922085209
        //    69: lxor           
        //    70: lstore          14
        //    72: pop2           
        //    73: invokestatic    me/frep/vulcan/spigot/Vulcan_er.Vulcan_z:()Ljava/lang/String;
        //    76: astore          16
        //    78: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r0:Ljava/util/Map;
        //    81: aload_2        
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //    89: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    94: checkcast       Ljava/lang/Boolean;
        //    97: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   100: aload           16
        //   102: ifnull          133
        //   105: ifne            116
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: return         
        //   116: invokestatic    java/lang/System.currentTimeMillis:()J
        //   119: aload_3        
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_B:([Ljava/lang/Object;)J
        //   127: lsub           
        //   128: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_y2:I
        //   131: i2l            
        //   132: lcmp           
        //   133: aload           16
        //   135: lload           4
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            228
        //   142: ifnull          226
        //   145: ifge            156
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   154: athrow         
        //   155: return         
        //   156: aload_3        
        //   157: invokestatic    java/lang/System.currentTimeMillis:()J
        //   160: iconst_1       
        //   161: anewarray       Ljava/lang/Object;
        //   164: dup_x2         
        //   165: dup_x2         
        //   166: pop            
        //   167: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   170: iconst_0       
        //   171: swap           
        //   172: aastore        
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_B:([Ljava/lang/Object;)V
        //   176: aload_3        
        //   177: iconst_0       
        //   178: anewarray       Ljava/lang/Object;
        //   181: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   184: new             Ljava/lang/StringBuilder;
        //   187: dup            
        //   188: invokespecial   java/lang/StringBuilder.<init>:()V
        //   191: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   194: astore          20
        //   196: aload           20
        //   198: bipush          34
        //   200: aaload         
        //   201: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   204: aload_2        
        //   205: iconst_0       
        //   206: anewarray       Ljava/lang/Object;
        //   209: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   212: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   215: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   218: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   221: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   226: aload           16
        //   228: lload           4
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            254
        //   235: ifnull          252
        //   238: ifeq            249
        //   241: goto            248
        //   244: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   247: athrow         
        //   248: return         
        //   249: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //   252: aload           16
        //   254: ifnull          326
        //   257: ifeq            323
        //   260: goto            267
        //   263: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   266: athrow         
        //   267: new             Lme/frep/vulcan/api/event/VulcanPunishEvent;
        //   270: dup            
        //   271: aload_3        
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   279: aload_2        
        //   280: invokespecial   me/frep/vulcan/api/event/VulcanPunishEvent.<init>:(Lorg/bukkit/entity/Player;Lme/frep/vulcan/api/check/Check;)V
        //   283: astore          17
        //   285: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   288: aload           17
        //   290: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //   295: aload           17
        //   297: invokevirtual   me/frep/vulcan/api/event/VulcanPunishEvent.isCancelled:()Z
        //   300: aload           16
        //   302: lload           4
        //   304: lconst_0       
        //   305: lcmp           
        //   306: ifle            328
        //   309: ifnull          326
        //   312: ifeq            323
        //   315: goto            322
        //   318: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   321: athrow         
        //   322: return         
        //   323: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qX:Z
        //   326: aload           16
        //   328: ifnull          431
        //   331: ifeq            423
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   340: athrow         
        //   341: aload_2        
        //   342: aload_3        
        //   343: lload           8
        //   345: iconst_3       
        //   346: anewarray       Ljava/lang/Object;
        //   349: dup_x2         
        //   350: dup_x2         
        //   351: pop            
        //   352: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   355: iconst_2       
        //   356: swap           
        //   357: aastore        
        //   358: dup_x1         
        //   359: swap           
        //   360: iconst_1       
        //   361: swap           
        //   362: aastore        
        //   363: dup_x1         
        //   364: swap           
        //   365: iconst_0       
        //   366: swap           
        //   367: aastore        
        //   368: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan__:([Ljava/lang/Object;)V
        //   371: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //   374: aload           16
        //   376: ifnull          431
        //   379: goto            386
        //   382: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   385: athrow         
        //   386: ifeq            423
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   395: athrow         
        //   396: new             Lme/frep/vulcan/api/event/VulcanPunishmentLogCreateEvent;
        //   399: dup            
        //   400: aload_3        
        //   401: iconst_0       
        //   402: anewarray       Ljava/lang/Object;
        //   405: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   408: invokespecial   me/frep/vulcan/api/event/VulcanPunishmentLogCreateEvent.<init>:(Lorg/bukkit/entity/Player;)V
        //   411: astore          17
        //   413: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   416: aload           17
        //   418: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //   423: invokestatic    java/util/concurrent/ThreadLocalRandom.current:()Ljava/util/concurrent/ThreadLocalRandom;
        //   426: ldc             50000
        //   428: invokevirtual   java/util/concurrent/ThreadLocalRandom.nextInt:(I)I
        //   431: istore          17
        //   433: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qf:Z
        //   436: aload           16
        //   438: lload           4
        //   440: lconst_0       
        //   441: lcmp           
        //   442: iflt            597
        //   445: ifnull          595
        //   448: ifeq            537
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   457: athrow         
        //   458: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ih:Ljava/lang/String;
        //   461: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   464: bipush          6
        //   466: aaload         
        //   467: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   470: ifeq            487
        //   473: goto            480
        //   476: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   479: athrow         
        //   480: goto            537
        //   483: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   486: athrow         
        //   487: new             Lme/frep/vulcan/api/event/VulcanDiscordWebhookPunishEvent;
        //   490: dup            
        //   491: aload_3        
        //   492: iconst_0       
        //   493: anewarray       Ljava/lang/Object;
        //   496: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   499: invokespecial   me/frep/vulcan/api/event/VulcanDiscordWebhookPunishEvent.<init>:(Lorg/bukkit/entity/Player;)V
        //   502: astore          18
        //   504: aload           18
        //   506: invokevirtual   me/frep/vulcan/api/event/VulcanDiscordWebhookPunishEvent.isCancelled:()Z
        //   509: ifeq            519
        //   512: goto            537
        //   515: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   518: athrow         
        //   519: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   522: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_G:()Ljava/util/concurrent/ExecutorService;
        //   525: aload_3        
        //   526: aload_2        
        //   527: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/Vulcan_eR;Lme/frep/vulcan/spigot/check/AbstractCheck;)Ljava/lang/Runnable;
        //   532: invokeinterface java/util/concurrent/ExecutorService.execute:(Ljava/lang/Runnable;)V
        //   537: lload           14
        //   539: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   542: astore          20
        //   544: aload           20
        //   546: bipush          16
        //   548: aaload         
        //   549: iconst_0       
        //   550: anewarray       Ljava/lang/Object;
        //   553: invokestatic    me/frep/vulcan/spigot/Vulcan_ef.Vulcan_O:([Ljava/lang/Object;)I
        //   556: iconst_1       
        //   557: iadd           
        //   558: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   561: iconst_3       
        //   562: anewarray       Ljava/lang/Object;
        //   565: dup_x1         
        //   566: swap           
        //   567: iconst_2       
        //   568: swap           
        //   569: aastore        
        //   570: dup_x1         
        //   571: swap           
        //   572: iconst_1       
        //   573: swap           
        //   574: aastore        
        //   575: dup_x2         
        //   576: dup_x2         
        //   577: pop            
        //   578: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   581: iconst_0       
        //   582: swap           
        //   583: aastore        
        //   584: invokestatic    me/frep/vulcan/spigot/Vulcan_ef.Vulcan_t:([Ljava/lang/Object;)V
        //   587: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_b:Ljava/lang/String;
        //   590: ldc             ""
        //   592: invokevirtual   java/lang/String.equalsIgnoreCase:(Ljava/lang/String;)Z
        //   595: aload           16
        //   597: ifnull          1554
        //   600: ifne            1532
        //   603: goto            610
        //   606: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   609: athrow         
        //   610: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   613: lload           4
        //   615: lconst_0       
        //   616: lcmp           
        //   617: iflt            1115
        //   620: aload           16
        //   622: ifnull          1115
        //   625: goto            632
        //   628: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   631: athrow         
        //   632: lload           4
        //   634: lconst_0       
        //   635: lcmp           
        //   636: ifle            1108
        //   639: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_S:()Z
        //   642: ifeq            1105
        //   645: goto            652
        //   648: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   651: athrow         
        //   652: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   655: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //   658: aload_3        
        //   659: iconst_0       
        //   660: anewarray       Ljava/lang/Object;
        //   663: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   666: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_b:Ljava/lang/String;
        //   669: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   672: bipush          40
        //   674: aaload         
        //   675: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yR:Ljava/lang/String;
        //   678: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   681: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   684: bipush          28
        //   686: aaload         
        //   687: iload           17
        //   689: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   692: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   695: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   698: bipush          38
        //   700: aaload         
        //   701: aload_3        
        //   702: iconst_0       
        //   703: anewarray       Ljava/lang/Object;
        //   706: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   709: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   714: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   717: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   720: bipush          39
        //   722: aaload         
        //   723: aload_3        
        //   724: iconst_0       
        //   725: anewarray       Ljava/lang/Object;
        //   728: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   731: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   736: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //   739: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   742: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   745: bipush          46
        //   747: aaload         
        //   748: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qJ:Ljava/lang/String;
        //   751: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   754: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   757: bipush          53
        //   759: aaload         
        //   760: aload_2        
        //   761: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getCategory:()Ljava/lang/String;
        //   764: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   767: lload           10
        //   769: dup2_x1        
        //   770: pop2           
        //   771: iconst_2       
        //   772: anewarray       Ljava/lang/Object;
        //   775: dup_x1         
        //   776: swap           
        //   777: iconst_1       
        //   778: swap           
        //   779: aastore        
        //   780: dup_x2         
        //   781: dup_x2         
        //   782: pop            
        //   783: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   786: iconst_0       
        //   787: swap           
        //   788: aastore        
        //   789: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   792: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   795: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   798: bipush          47
        //   800: aaload         
        //   801: aload_2        
        //   802: lload           12
        //   804: iconst_1       
        //   805: anewarray       Ljava/lang/Object;
        //   808: dup_x2         
        //   809: dup_x2         
        //   810: pop            
        //   811: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   814: iconst_0       
        //   815: swap           
        //   816: aastore        
        //   817: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   820: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //   825: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   828: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   831: bipush          19
        //   833: aaload         
        //   834: aload_2        
        //   835: lload           12
        //   837: iconst_1       
        //   838: anewarray       Ljava/lang/Object;
        //   841: dup_x2         
        //   842: dup_x2         
        //   843: pop            
        //   844: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   847: iconst_0       
        //   848: swap           
        //   849: aastore        
        //   850: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   853: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //   858: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   861: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   864: bipush          32
        //   866: aaload         
        //   867: aload_2        
        //   868: lload           12
        //   870: iconst_1       
        //   871: anewarray       Ljava/lang/Object;
        //   874: dup_x2         
        //   875: dup_x2         
        //   876: pop            
        //   877: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   880: iconst_0       
        //   881: swap           
        //   882: aastore        
        //   883: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   886: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //   891: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   894: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   897: bipush          42
        //   899: aaload         
        //   900: aload_3        
        //   901: iconst_0       
        //   902: anewarray       Ljava/lang/Object;
        //   905: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   908: iconst_0       
        //   909: anewarray       Ljava/lang/Object;
        //   912: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   915: aload           16
        //   917: ifnull          965
        //   920: goto            927
        //   923: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   926: athrow         
        //   927: ifnonnull       950
        //   930: goto            937
        //   933: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   936: athrow         
        //   937: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   940: bipush          55
        //   942: aaload         
        //   943: goto            970
        //   946: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   949: athrow         
        //   950: aload_3        
        //   951: iconst_0       
        //   952: anewarray       Ljava/lang/Object;
        //   955: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   958: iconst_0       
        //   959: anewarray       Ljava/lang/Object;
        //   962: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   965: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   970: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   973: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //   976: bipush          20
        //   978: aaload         
        //   979: aload_3        
        //   980: iconst_0       
        //   981: anewarray       Ljava/lang/Object;
        //   984: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   987: lload           6
        //   989: iconst_2       
        //   990: anewarray       Ljava/lang/Object;
        //   993: dup_x2         
        //   994: dup_x2         
        //   995: pop            
        //   996: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   999: iconst_1       
        //  1000: swap           
        //  1001: aastore        
        //  1002: dup_x1         
        //  1003: swap           
        //  1004: iconst_0       
        //  1005: swap           
        //  1006: aastore        
        //  1007: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1010: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1013: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1016: bipush          44
        //  1018: aaload         
        //  1019: aload_3        
        //  1020: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //  1023: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1026: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1029: bipush          48
        //  1031: aaload         
        //  1032: aload_2        
        //  1033: lload           12
        //  1035: iconst_1       
        //  1036: anewarray       Ljava/lang/Object;
        //  1039: dup_x2         
        //  1040: dup_x2         
        //  1041: pop            
        //  1042: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1045: iconst_0       
        //  1046: swap           
        //  1047: aastore        
        //  1048: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1051: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //  1056: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //  1059: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1062: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1065: bipush          45
        //  1067: aaload         
        //  1068: aload_2        
        //  1069: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  1072: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1075: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1078: invokestatic    me/clip/placeholderapi/PlaceholderAPI.setPlaceholders:(Lorg/bukkit/entity/Player;Ljava/lang/String;)Ljava/lang/String;
        //  1081: iconst_1       
        //  1082: anewarray       Ljava/lang/Object;
        //  1085: dup_x1         
        //  1086: swap           
        //  1087: iconst_0       
        //  1088: swap           
        //  1089: aastore        
        //  1090: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //  1093: aload           16
        //  1095: lload           4
        //  1097: lconst_0       
        //  1098: lcmp           
        //  1099: ifle            1548
        //  1102: ifnonnull       1532
        //  1105: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1108: goto            1115
        //  1111: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1114: athrow         
        //  1115: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_L:()Lme/frep/vulcan/spigot/Vulcan__M;
        //  1118: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_b:Ljava/lang/String;
        //  1121: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1124: bipush          18
        //  1126: aaload         
        //  1127: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yR:Ljava/lang/String;
        //  1130: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1133: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1136: iconst_4       
        //  1137: aaload         
        //  1138: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qJ:Ljava/lang/String;
        //  1141: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1144: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1147: bipush          12
        //  1149: aaload         
        //  1150: iload           17
        //  1152: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1155: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1158: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1161: bipush          54
        //  1163: aaload         
        //  1164: aload_3        
        //  1165: iconst_0       
        //  1166: anewarray       Ljava/lang/Object;
        //  1169: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1172: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1177: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1180: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1183: bipush          56
        //  1185: aaload         
        //  1186: aload_3        
        //  1187: iconst_0       
        //  1188: anewarray       Ljava/lang/Object;
        //  1191: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1194: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //  1199: invokevirtual   java/util/UUID.toString:()Ljava/lang/String;
        //  1202: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1205: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1208: bipush          25
        //  1210: aaload         
        //  1211: aload_2        
        //  1212: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getCategory:()Ljava/lang/String;
        //  1215: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  1218: lload           10
        //  1220: dup2_x1        
        //  1221: pop2           
        //  1222: iconst_2       
        //  1223: anewarray       Ljava/lang/Object;
        //  1226: dup_x1         
        //  1227: swap           
        //  1228: iconst_1       
        //  1229: swap           
        //  1230: aastore        
        //  1231: dup_x2         
        //  1232: dup_x2         
        //  1233: pop            
        //  1234: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1237: iconst_0       
        //  1238: swap           
        //  1239: aastore        
        //  1240: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //  1243: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1246: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1249: bipush          17
        //  1251: aaload         
        //  1252: aload_2        
        //  1253: lload           12
        //  1255: iconst_1       
        //  1256: anewarray       Ljava/lang/Object;
        //  1259: dup_x2         
        //  1260: dup_x2         
        //  1261: pop            
        //  1262: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1265: iconst_0       
        //  1266: swap           
        //  1267: aastore        
        //  1268: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1271: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //  1276: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1279: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1282: bipush          24
        //  1284: aaload         
        //  1285: aload_2        
        //  1286: lload           12
        //  1288: iconst_1       
        //  1289: anewarray       Ljava/lang/Object;
        //  1292: dup_x2         
        //  1293: dup_x2         
        //  1294: pop            
        //  1295: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1298: iconst_0       
        //  1299: swap           
        //  1300: aastore        
        //  1301: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1304: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //  1309: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1312: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1315: bipush          21
        //  1317: aaload         
        //  1318: aload_3        
        //  1319: iconst_0       
        //  1320: anewarray       Ljava/lang/Object;
        //  1323: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  1326: iconst_0       
        //  1327: anewarray       Ljava/lang/Object;
        //  1330: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1333: aload           16
        //  1335: ifnull          1376
        //  1338: ifnonnull       1361
        //  1341: goto            1348
        //  1344: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1347: athrow         
        //  1348: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1351: bipush          11
        //  1353: aaload         
        //  1354: goto            1381
        //  1357: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1360: athrow         
        //  1361: aload_3        
        //  1362: iconst_0       
        //  1363: anewarray       Ljava/lang/Object;
        //  1366: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  1369: iconst_0       
        //  1370: anewarray       Ljava/lang/Object;
        //  1373: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1376: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1381: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1384: getstatic       me/frep/vulcan/spigot/Vulcan_er.b:[Ljava/lang/String;
        //  1387: astore          20
        //  1389: aload           20
        //  1391: bipush          41
        //  1393: aaload         
        //  1394: aload_2        
        //  1395: lload           12
        //  1397: iconst_1       
        //  1398: anewarray       Ljava/lang/Object;
        //  1401: dup_x2         
        //  1402: dup_x2         
        //  1403: pop            
        //  1404: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1407: iconst_0       
        //  1408: swap           
        //  1409: aastore        
        //  1410: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1413: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //  1418: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1421: aload           20
        //  1423: iconst_3       
        //  1424: aaload         
        //  1425: aload_3        
        //  1426: iconst_0       
        //  1427: anewarray       Ljava/lang/Object;
        //  1430: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1433: lload           6
        //  1435: iconst_2       
        //  1436: anewarray       Ljava/lang/Object;
        //  1439: dup_x2         
        //  1440: dup_x2         
        //  1441: pop            
        //  1442: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1445: iconst_1       
        //  1446: swap           
        //  1447: aastore        
        //  1448: dup_x1         
        //  1449: swap           
        //  1450: iconst_0       
        //  1451: swap           
        //  1452: aastore        
        //  1453: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1456: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1459: aload           20
        //  1461: bipush          52
        //  1463: aaload         
        //  1464: aload_3        
        //  1465: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //  1468: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1471: aload           20
        //  1473: bipush          43
        //  1475: aaload         
        //  1476: aload_2        
        //  1477: lload           12
        //  1479: iconst_1       
        //  1480: anewarray       Ljava/lang/Object;
        //  1483: dup_x2         
        //  1484: dup_x2         
        //  1485: pop            
        //  1486: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1489: iconst_0       
        //  1490: swap           
        //  1491: aastore        
        //  1492: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1495: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //  1500: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //  1503: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1506: aload           20
        //  1508: iconst_1       
        //  1509: aaload         
        //  1510: aload_2        
        //  1511: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  1514: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1517: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1520: iconst_1       
        //  1521: anewarray       Ljava/lang/Object;
        //  1524: dup_x1         
        //  1525: swap           
        //  1526: iconst_0       
        //  1527: swap           
        //  1528: aastore        
        //  1529: invokevirtual   me/frep/vulcan/spigot/Vulcan__M.Vulcan_b:([Ljava/lang/Object;)V
        //  1532: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mo:Ljava/util/Map;
        //  1535: aload_2        
        //  1536: iconst_0       
        //  1537: anewarray       Ljava/lang/Object;
        //  1540: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //  1543: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1548: checkcast       Ljava/lang/Boolean;
        //  1551: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //  1554: istore          18
        //  1556: lload           4
        //  1558: lconst_0       
        //  1559: lcmp           
        //  1560: ifle            1585
        //  1563: iload           18
        //  1565: ifeq            1592
        //  1568: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yL:Ljava/util/List;
        //  1571: aload_3        
        //  1572: aload_2        
        //  1573: iload           17
        //  1575: invokedynamic   BootstrapMethod #1, accept:(Lme/frep/vulcan/spigot/Vulcan_eR;Lme/frep/vulcan/spigot/check/AbstractCheck;I)Ljava/util/function/Consumer;
        //  1580: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  1585: goto            1592
        //  1588: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1591: athrow         
        //  1592: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iM:Ljava/util/Map;
        //  1595: aload_2        
        //  1596: iconst_0       
        //  1597: anewarray       Ljava/lang/Object;
        //  1600: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //  1603: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //  1608: checkcast       Ljava/util/List;
        //  1611: astore          19
        //  1613: lload           4
        //  1615: lconst_0       
        //  1616: lcmp           
        //  1617: iflt            1691
        //  1620: aload           19
        //  1622: aload           16
        //  1624: ifnull          1681
        //  1627: invokeinterface java/util/List.isEmpty:()Z
        //  1632: ifne            1673
        //  1635: goto            1642
        //  1638: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1641: athrow         
        //  1642: new             Lme/frep/vulcan/spigot/Vulcan_QV;
        //  1645: dup            
        //  1646: aload_0        
        //  1647: aload           19
        //  1649: aload_3        
        //  1650: iload           17
        //  1652: aload_2        
        //  1653: invokespecial   me/frep/vulcan/spigot/Vulcan_QV.<init>:(Lme/frep/vulcan/spigot/Vulcan_er;Ljava/util/List;Lme/frep/vulcan/spigot/Vulcan_eR;ILme/frep/vulcan/spigot/check/AbstractCheck;)V
        //  1656: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1659: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1662: invokevirtual   me/frep/vulcan/spigot/Vulcan_QV.runTask:(Lorg/bukkit/plugin/Plugin;)Lorg/bukkit/scheduler/BukkitTask;
        //  1665: pop            
        //  1666: goto            1673
        //  1669: invokestatic    me/frep/vulcan/spigot/Vulcan_er.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1672: athrow         
        //  1673: aload_3        
        //  1674: iconst_0       
        //  1675: anewarray       Ljava/lang/Object;
        //  1678: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        //  1681: invokedynamic   BootstrapMethod #2, accept:()Ljava/util/function/Consumer;
        //  1686: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //  1691: return         
        //    StackMapTable: 00 4C FF 00 6F 00 0B 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 00 01 07 00 13 03 00 50 01 51 07 00 13 03 00 F7 00 45 01 FF 00 01 00 0B 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 00 02 01 07 00 47 4F 07 00 13 03 00 42 01 FF 00 01 00 0B 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 00 02 01 07 00 47 48 07 00 13 03 FF 00 32 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 07 00 7B 00 01 07 00 13 03 FA 00 00 42 01 FF 00 01 00 0B 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 00 02 01 07 00 47 48 07 00 13 03 68 07 00 13 43 01 45 07 00 13 03 1A 47 01 FF 00 16 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 01 07 00 13 03 51 07 00 13 03 42 07 00 13 03 FF 00 1B 00 0D 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 07 00 B0 00 01 07 00 13 03 FA 00 11 79 01 FF 00 01 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 02 01 07 00 47 48 07 00 13 03 51 07 00 13 43 07 00 B4 4F 07 00 13 03 F7 01 0E 07 00 13 FF 00 03 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 05 07 01 23 07 00 71 07 00 47 07 00 47 07 00 71 45 07 00 13 FF 00 03 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 04 07 01 23 07 00 71 07 00 47 07 00 47 48 07 00 13 FF 00 03 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 04 07 01 23 07 00 71 07 00 47 07 00 47 FF 00 0E 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 05 07 01 23 07 00 71 07 00 47 07 00 47 07 00 71 FF 00 04 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 05 07 01 23 07 00 71 07 00 47 07 00 47 07 00 47 FB 00 86 42 07 00 B4 42 07 00 13 43 07 00 B4 F7 00 E4 07 00 13 FF 00 03 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 03 07 01 23 07 00 47 07 00 47 48 07 00 13 FF 00 03 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 03 07 01 23 07 00 47 07 00 47 FF 00 0E 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 04 07 01 23 07 00 47 07 00 47 07 00 71 FF 00 04 00 0C 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 00 04 07 01 23 07 00 47 07 00 47 07 00 47 FB 00 96 4F 07 00 04 45 01 FC 00 1E 01 42 07 00 13 03 FF 00 2D 00 0E 07 00 02 07 00 45 07 00 15 07 00 1D 04 04 04 04 04 04 07 00 47 01 01 07 01 56 00 01 07 00 13 03 5A 07 00 13 03 47 07 01 56 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  78     108    111    115    Ljava/lang/RuntimeException;
        //  133    148    151    155    Ljava/lang/RuntimeException;
        //  226    241    244    248    Ljava/lang/RuntimeException;
        //  252    260    263    267    Ljava/lang/RuntimeException;
        //  285    315    318    322    Ljava/lang/RuntimeException;
        //  326    334    337    341    Ljava/lang/RuntimeException;
        //  331    379    382    386    Ljava/lang/RuntimeException;
        //  341    389    392    396    Ljava/lang/RuntimeException;
        //  433    451    454    458    Ljava/lang/RuntimeException;
        //  448    473    476    480    Ljava/lang/RuntimeException;
        //  458    483    483    487    Ljava/lang/RuntimeException;
        //  504    515    515    519    Ljava/lang/RuntimeException;
        //  595    603    606    610    Ljava/lang/RuntimeException;
        //  600    625    628    632    Ljava/lang/RuntimeException;
        //  610    645    648    652    Ljava/lang/RuntimeException;
        //  632    920    923    927    Ljava/lang/RuntimeException;
        //  652    930    933    937    Ljava/lang/RuntimeException;
        //  927    946    946    950    Ljava/lang/RuntimeException;
        //  970    1108   1111   1115   Ljava/lang/RuntimeException;
        //  1115   1341   1344   1348   Ljava/lang/RuntimeException;
        //  1338   1357   1357   1361   Ljava/lang/RuntimeException;
        //  1556   1585   1588   1592   Ljava/lang/RuntimeException;
        //  1613   1635   1638   1642   Ljava/lang/RuntimeException;
        //  1627   1666   1669   1673   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0341:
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
    
    public static String spigot() {
        return Vulcan_er.b[31];
    }
    
    public static String nonce() {
        return Vulcan_er.b[29];
    }
    
    public static String resource() {
        return Vulcan_er.b[10];
    }
    
    private void Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final String s = (String)array[2];
        final long n = Vulcan_er.a ^ longValue;
        try {
            if (!Vulcan__j.Vulcan_MS) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        final ByteArrayDataOutput dataOutput;
        final ByteArrayDataOutput byteArrayDataOutput = dataOutput = ByteStreams.newDataOutput();
        final String[] b = Vulcan_er.b;
        dataOutput.writeUTF(b[30]);
        byteArrayDataOutput.writeUTF(s);
        player.sendPluginMessage((Plugin)Vulcan_ez.INSTANCE.Vulcan_p(), b[36], byteArrayDataOutput.toByteArray());
    }
    
    private static void lambda$handlePunishment$2(final AbstractCheck abstractCheck) {
        abstractCheck.setVl(0);
    }
    
    private static void lambda$handlePunishment$1(final Vulcan_eR vulcan_eR, final AbstractCheck abstractCheck, final int i, final String s) {
        final long n = Vulcan_er.a ^ 0x692BBE298D03L;
        final long l = n ^ 0x7E543F3C3A67L;
        final long j = n ^ 0x36E06AEEB9BL;
        final long n2 = n ^ 0x40F18D922314L;
        final String vulcan_z = Vulcan_z();
        String replaceAll = null;
        String regex = null;
        String name = null;
        Label_0250: {
            Player player2 = null;
            Label_0245: {
                Label_0217: {
                    Player player;
                    try {
                        replaceAll = s.replaceAll(Vulcan_er.b[54], vulcan_eR.Vulcan_h(new Object[0]).getName()).replaceAll(Vulcan_er.b[3], Vulcan_eS.Vulcan_v(new Object[] { vulcan_eR.Vulcan_h(new Object[0]), l })).replaceAll(Vulcan_er.b[52], vulcan_eR.getClientBrand()).replaceAll(Vulcan_er.b[41], abstractCheck.Vulcan__(new Object[] { n2 }).name()).replaceAll(Vulcan_er.b[4], Vulcan__j.Vulcan_qJ).replaceAll(Vulcan_er.b[56], vulcan_eR.Vulcan_h(new Object[0]).getUniqueId().toString());
                        regex = Vulcan_er.b[5];
                        player = (player2 = vulcan_eR.Vulcan_R(new Object[0]).Vulcan_N(new Object[0]));
                        if (vulcan_z == null) {
                            break Label_0245;
                        }
                        if (player == null) {
                            break Label_0217;
                        }
                        break Label_0217;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (player == null) {
                            name = Vulcan_er.b[11];
                            break Label_0250;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                player2 = vulcan_eR.Vulcan_R(new Object[0]).Vulcan_N(new Object[0]);
            }
            name = player2.getName();
        }
        final String replaceAll2 = replaceAll.replaceAll(regex, name);
        final String[] b = Vulcan_er.b;
        Vulcan_sT.Vulcan_f(replaceAll2.replaceAll(b[17], abstractCheck.Vulcan__(new Object[] { n2 }).complexType()).replaceAll(b[25], Vulcan__F.Vulcan_J(new Object[] { j, abstractCheck.getCategory().toLowerCase() })).replaceAll(b[12], Integer.toString(i)).replaceAll(b[24], abstractCheck.Vulcan__(new Object[] { n2 }).description()).replaceAll(b[43], Character.toString(abstractCheck.Vulcan__(new Object[] { n2 }).type())));
    }
    
    private static void lambda$handlePunishment$0(final Vulcan_eR vulcan_eR, final AbstractCheck abstractCheck) {
        final long n = Vulcan_er.a ^ 0x4936A3721E17L;
        final long n2 = n ^ 0x5E492267A973L;
        final long n3 = n ^ 0x7232607293A0L;
        final long l = n ^ 0x23731BF5788FL;
        final long i = n ^ 0x60EC90C9B000L;
        final long j = n ^ 0x6E7FA6302F8L;
        final long k = n ^ 0x5A5EFADE8E77L;
        final Vulcan_sK vulcan_sK = new Vulcan_sK(Vulcan__j.Vulcan_ih);
        vulcan_sK.Vulcan_S(new Object[] { Vulcan__j.Vulcan_rG });
        vulcan_sK.Vulcan_V(new Object[] { Vulcan__j.Vulcan_ia });
        final Vulcan_sf vulcan_sf = new Vulcan_sf();
        final String vulcan_w = Vulcan_Qs.Vulcan_w(new Object[] { vulcan_eR.Vulcan_p(new Object[0]).Vulcan_u(new Object[0]) });
        final String vulcan_w2 = Vulcan_Qs.Vulcan_w(new Object[] { vulcan_eR.Vulcan_p(new Object[0]).Vulcan_l(new Object[0]) });
        final String vulcan_w3 = Vulcan_Qs.Vulcan_w(new Object[] { vulcan_eR.Vulcan_p(new Object[0]).Vulcan_K(new Object[0]) });
        final String name = vulcan_eR.Vulcan_h(new Object[0]).getWorld().getName();
        final String vulcan_z = Vulcan_z();
        vulcan_sf.Vulcan_g(new Object[] { Vulcan__j.Vulcan_o });
        final String s = vulcan_z;
        Label_1658: {
            Label_1612: {
                boolean equals = false;
                Label_1597: {
                    Label_1407: {
                        boolean b7 = false;
                        Label_1392: {
                            Label_1273: {
                                boolean b6 = false;
                                Label_1258: {
                                    Label_1182: {
                                        boolean b5 = false;
                                        Label_1167: {
                                            Label_1118: {
                                                boolean b4 = false;
                                                Label_1103: {
                                                    Label_1055: {
                                                        boolean b3 = false;
                                                        Label_1040: {
                                                            Label_0991: {
                                                                boolean b2 = false;
                                                                Label_0865: {
                                                                    Vulcan_sf vulcan_sf2 = null;
                                                                    String s3 = null;
                                                                    String regex2 = null;
                                                                    Label_0863: {
                                                                        Label_0827: {
                                                                            String s2 = null;
                                                                            String s4 = null;
                                                                            String s5 = null;
                                                                            Label_0766: {
                                                                                String replaceAll = null;
                                                                                String regex = null;
                                                                                Player player2 = null;
                                                                                Label_0761: {
                                                                                    Label_0733: {
                                                                                        Player player;
                                                                                        try {
                                                                                            vulcan_sf.Vulcan_Y(new Object[] { Vulcan__j.Vulcan_r1.replaceAll(Vulcan_er.b[56], vulcan_eR.Vulcan_h(new Object[0]).getUniqueId().toString()).replaceAll(Vulcan_er.b[26], vulcan_eR.Vulcan_h(new Object[0]).getName()) });
                                                                                            vulcan_sf.Vulcan_l(new Object[] { new Color(Vulcan__j.Vulcan_qw, Vulcan__j.Vulcan_rh, Vulcan__j.Vulcan_rQ) });
                                                                                            vulcan_sf2 = vulcan_sf;
                                                                                            replaceAll = Vulcan__j.Vulcan_D.replaceAll(Vulcan_er.b[54], vulcan_eR.Vulcan_h(new Object[0]).getName()).replaceAll(Vulcan_er.b[41], abstractCheck.Vulcan__(new Object[] { i }).name()).replaceAll(Vulcan_er.b[4], Vulcan__j.Vulcan_qJ).replaceAll(Vulcan_er.b[56], vulcan_eR.Vulcan_h(new Object[0]).getUniqueId().toString()).replaceAll(Vulcan_er.b[49], vulcan_w).replaceAll(Vulcan_er.b[50], vulcan_w2).replaceAll(Vulcan_er.b[23], vulcan_w3).replaceAll(Vulcan_er.b[35], name).replaceAll(Vulcan_er.b[1], Integer.toString(Vulcan__j.Vulcan_rA.get(abstractCheck.Vulcan_k(new Object[0])))).replaceAll(Vulcan_er.b[52], vulcan_eR.getClientBrand()).replaceAll(Vulcan_er.b[25], Vulcan__F.Vulcan_J(new Object[] { l, abstractCheck.getCategory().toLowerCase() })).replaceAll(Vulcan_er.b[57], vulcan_eR.Vulcan_h(new Object[0]).getWorld().getName()).replaceAll(Vulcan_er.b[17], abstractCheck.Vulcan__(new Object[] { i }).complexType()).replaceAll(Vulcan_er.b[2], Vulcan_eS.Vulcan_v(new Object[] { vulcan_eR.Vulcan_h(new Object[0]), n2 })).replaceAll(Vulcan_er.b[0], Integer.toString(vulcan_eR.Vulcan_l(new Object[0]).Vulcan_m(new Object[0])));
                                                                                            regex = Vulcan_er.b[9];
                                                                                            player = (player2 = vulcan_eR.Vulcan_R(new Object[0]).Vulcan_N(new Object[0]));
                                                                                            if (s == null) {
                                                                                                break Label_0761;
                                                                                            }
                                                                                            if (player == null) {
                                                                                                break Label_0733;
                                                                                            }
                                                                                            break Label_0733;
                                                                                        }
                                                                                        catch (final Exception ex) {
                                                                                            throw a(ex);
                                                                                        }
                                                                                        try {
                                                                                            if (player == null) {
                                                                                                final String name2 = Vulcan_er.b[11];
                                                                                                break Label_0766;
                                                                                            }
                                                                                        }
                                                                                        catch (final Exception ex2) {
                                                                                            throw a(ex2);
                                                                                        }
                                                                                    }
                                                                                    player2 = vulcan_eR.Vulcan_R(new Object[0]).Vulcan_N(new Object[0]);
                                                                                }
                                                                                final String name2 = player2.getName();
                                                                                try {
                                                                                    s2 = (s3 = replaceAll.replaceAll(regex, name2));
                                                                                    s4 = (regex2 = Vulcan_er.b[24]);
                                                                                    final String replacement;
                                                                                    s5 = (replacement = abstractCheck.getDescription());
                                                                                    if (s == null) {
                                                                                        break Label_0827;
                                                                                    }
                                                                                    s3 = s2.replaceAll(s4, s5);
                                                                                    final String[] array = Vulcan_er.b;
                                                                                    final int n4 = 27;
                                                                                    regex2 = array[n4];
                                                                                    final AbstractCheck abstractCheck2 = abstractCheck;
                                                                                    final long n5 = i;
                                                                                    final int n6 = 1;
                                                                                    final Object[] array2 = new Object[n6];
                                                                                    final Long n7 = n5;
                                                                                    final int n8 = 0;
                                                                                    array2[n8] = n7;
                                                                                    final CheckInfo checkInfo = abstractCheck2.Vulcan__(array2);
                                                                                    final boolean b = checkInfo.experimental();
                                                                                    if (b) {
                                                                                        break Label_0827;
                                                                                    }
                                                                                    break Label_0863;
                                                                                }
                                                                                catch (final Exception ex3) {
                                                                                    throw a(ex3);
                                                                                }
                                                                            }
                                                                            try {
                                                                                s3 = s2.replaceAll(s4, s5);
                                                                                final String[] array = Vulcan_er.b;
                                                                                final int n4 = 27;
                                                                                regex2 = array[n4];
                                                                                final AbstractCheck abstractCheck2 = abstractCheck;
                                                                                final long n5 = i;
                                                                                final int n6 = 1;
                                                                                final Object[] array2 = new Object[n6];
                                                                                final Long n7 = n5;
                                                                                final int n8 = 0;
                                                                                array2[n8] = n7;
                                                                                final CheckInfo checkInfo = abstractCheck2.Vulcan__(array2);
                                                                                final boolean b = checkInfo.experimental();
                                                                                if (!b) {
                                                                                    break Label_0863;
                                                                                }
                                                                                final String replacement = Vulcan_E.Vulcan_F(new Object[] { j, Vulcan__j.Vulcan_yp });
                                                                            }
                                                                            catch (final Exception ex4) {
                                                                                throw a(ex4);
                                                                            }
                                                                        }
                                                                        break Label_0865;
                                                                    }
                                                                    String replacement = "";
                                                                    try {
                                                                        vulcan_sf2.Vulcan_O(new Object[] { s3.replaceAll(regex2, replacement).replaceAll(Vulcan_er.b[43], Character.toString(abstractCheck.Vulcan__(new Object[] { i }).type())).replaceAll(Vulcan_er.b[51], Vulcan_Qs.Vulcan_w(new Object[] { Vulcan_sT.Vulcan_i(new Object[] { n3 }) })).replaceAll(Vulcan_er.b[41], abstractCheck.getName()) });
                                                                        final boolean b8;
                                                                        b2 = (b3 = (b4 = (b5 = (b6 = (b7 = (equals = (b8 = Vulcan__j.Vulcan_if)))))));
                                                                        if (s == null) {
                                                                            break Label_1040;
                                                                        }
                                                                        if (b2) {
                                                                            break Label_0991;
                                                                        }
                                                                        break Label_0991;
                                                                    }
                                                                    catch (final Exception ex5) {
                                                                        throw a(ex5);
                                                                    }
                                                                }
                                                                try {
                                                                    if (b2) {
                                                                        vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[33], abstractCheck.getDescription(), true });
                                                                    }
                                                                }
                                                                catch (final Exception ex6) {
                                                                    throw a(ex6);
                                                                }
                                                            }
                                                            boolean b8;
                                                            b4 = (b3 = (b5 = (b6 = (b7 = (equals = (b8 = Vulcan__j.Vulcan_p))))));
                                                            try {
                                                                if (s == null) {
                                                                    break Label_1103;
                                                                }
                                                                if (b3) {
                                                                    break Label_1055;
                                                                }
                                                                break Label_1055;
                                                            }
                                                            catch (final Exception ex7) {
                                                                throw a(ex7);
                                                            }
                                                        }
                                                        try {
                                                            if (b3) {
                                                                vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[15], Vulcan__j.Vulcan_qJ, true });
                                                            }
                                                        }
                                                        catch (final Exception ex8) {
                                                            throw a(ex8);
                                                        }
                                                    }
                                                    boolean b8;
                                                    b5 = (b4 = (b6 = (b7 = (equals = (b8 = Vulcan__j.Vulcan_qo)))));
                                                    try {
                                                        if (s == null) {
                                                            break Label_1167;
                                                        }
                                                        if (b4) {
                                                            break Label_1118;
                                                        }
                                                        break Label_1118;
                                                    }
                                                    catch (final Exception ex9) {
                                                        throw a(ex9);
                                                    }
                                                }
                                                try {
                                                    if (b4) {
                                                        vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[8], vulcan_eR.getClientBrand(), true });
                                                    }
                                                }
                                                catch (final Exception ex10) {
                                                    throw a(ex10);
                                                }
                                            }
                                            boolean b8;
                                            b6 = (b5 = (b7 = (equals = (b8 = Vulcan__j.Vulcan_re))));
                                            try {
                                                if (s == null) {
                                                    break Label_1258;
                                                }
                                                if (b5) {
                                                    break Label_1182;
                                                }
                                                break Label_1182;
                                            }
                                            catch (final Exception ex11) {
                                                throw a(ex11);
                                            }
                                        }
                                        try {
                                            if (b5) {
                                                vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[13], Vulcan_eS.Vulcan_v(new Object[] { vulcan_eR.Vulcan_h(new Object[0]), n2 }), true });
                                            }
                                        }
                                        catch (final Exception ex12) {
                                            throw a(ex12);
                                        }
                                    }
                                    boolean b8;
                                    b7 = (b6 = (equals = (b8 = Vulcan__j.Vulcan_ib)));
                                    try {
                                        if (s == null) {
                                            break Label_1392;
                                        }
                                        if (b6) {
                                            break Label_1273;
                                        }
                                        break Label_1273;
                                    }
                                    catch (final Exception ex13) {
                                        throw a(ex13);
                                    }
                                }
                                try {
                                    if (b6) {
                                        vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[7], vulcan_eR.Vulcan_l(new Object[0]).Vulcan_m(new Object[0]) + Vulcan_er.b[22] + Vulcan_Qs.Vulcan_w(new Object[] { Vulcan_sT.Vulcan_i(new Object[] { n3 }) }), true });
                                    }
                                }
                                catch (final Exception ex14) {
                                    throw a(ex14);
                                }
                            }
                            boolean b8;
                            equals = (b7 = (b8 = Vulcan__j.Vulcan_in));
                            try {
                                if (s == null) {
                                    break Label_1597;
                                }
                                if (b7) {
                                    break Label_1407;
                                }
                                break Label_1407;
                            }
                            catch (final Exception ex15) {
                                throw a(ex15);
                            }
                        }
                        try {
                            if (b7) {
                                vulcan_sf.Vulcan_q(new Object[] { Vulcan_er.b[14], "(" + vulcan_eR.Vulcan_h(new Object[0]).getWorld().getName() + Vulcan_er.b[58] + vulcan_eR.Vulcan_p(new Object[0]).Vulcan_f(new Object[0]) + Vulcan_er.b[37] + vulcan_eR.Vulcan_p(new Object[0]).Vulcan_E(new Object[0]) + Vulcan_er.b[37] + vulcan_eR.Vulcan_p(new Object[0]).Vulcan_HQ(new Object[0]) + ")", true });
                            }
                        }
                        catch (final Exception ex16) {
                            throw a(ex16);
                        }
                    }
                    vulcan_sK.Vulcan_q(new Object[] { vulcan_sf });
                    boolean b8 = equals = Vulcan__j.Vulcan_rz.equals("");
                    try {
                        if (s == null) {
                            break Label_1658;
                        }
                        if (!equals) {
                            break Label_1612;
                        }
                        break Label_1658;
                    }
                    catch (final Exception ex17) {
                        throw a(ex17);
                    }
                }
                try {
                    if (!equals) {
                        vulcan_sK.Vulcan_R(new Object[] { Vulcan__j.Vulcan_rz.replaceAll(Vulcan_er.b[54], vulcan_eR.Vulcan_h(new Object[0]).getName()) });
                    }
                }
                catch (final Exception ex18) {
                    throw a(ex18);
                }
            }
            try {
                final boolean b8 = Vulcan__j.Vulcan_j;
                Label_1710: {
                    try {
                        if (!b8) {
                            break Label_1710;
                        }
                        final Vulcan_sK vulcan_sK2 = vulcan_sK;
                        final long n9 = k;
                        final int n10 = 1;
                        final Object[] array3 = new Object[n10];
                        final Long n11 = n9;
                        final int n12 = 0;
                        array3[n12] = n11;
                        vulcan_sK2.Vulcan_g(array3);
                        final Vulcan_ez vulcan_ez = Vulcan_ez.INSTANCE;
                        final Vulcan_ez vulcan_ez2 = Vulcan_ez.INSTANCE;
                        final int n13 = vulcan_ez2.Vulcan_h();
                        final int n14 = 1;
                        final int n15 = n13 + n14;
                        vulcan_ez.Vulcan_d(n15);
                        final String s6 = s;
                        if (s6 == null) {
                            break Label_1710;
                        }
                        return;
                    }
                    catch (final Exception ex19) {
                        throw a(ex19);
                    }
                    try {
                        final Vulcan_sK vulcan_sK2 = vulcan_sK;
                        final long n9 = k;
                        final int n10 = 1;
                        final Object[] array3 = new Object[n10];
                        final Long n11 = n9;
                        final int n12 = 0;
                        array3[n12] = n11;
                        vulcan_sK2.Vulcan_g(array3);
                        final Vulcan_ez vulcan_ez = Vulcan_ez.INSTANCE;
                        final Vulcan_ez vulcan_ez2 = Vulcan_ez.INSTANCE;
                        final int n13 = vulcan_ez2.Vulcan_h();
                        final int n14 = 1;
                        final int n15 = n13 + n14;
                        vulcan_ez.Vulcan_d(n15);
                        final String s6 = s;
                        if (s6 == null) {
                            vulcan_sK.Vulcan_g(new Object[] { k });
                        }
                    }
                    catch (final Exception ex20) {
                        throw a(ex20);
                    }
                }
            }
            catch (final Exception ex21) {}
        }
    }
    
    static void Vulcan_N(final Object[] array) {
        ((Vulcan_er)array[1]).Vulcan_J(new Object[] { Vulcan_er.a ^ (long)array[0] ^ 0x32D350F1674AL, array[2], array[3] });
    }
    
    public static void Vulcan_t(final String vulcan_u) {
        Vulcan_er.Vulcan_u = vulcan_u;
    }
    
    public static String Vulcan_z() {
        return Vulcan_er.Vulcan_u;
    }
    
    static {
        a = Vulcan_a.a(6727803634336831942L, -300135594781229784L, MethodHandles.lookup().lookupClass()).a(228825413478072L);
        final String s = "GeIf0b";
        final long n = Vulcan_er.a ^ 0x1424C34113F0L;
        Vulcan_t(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[59];
        int n2 = 0;
        String s2;
        int n3 = (s2 = " ¶\u00ec\u0081\u00f2\rx\u00ee\bL\u0019Qc^YX\u00e0\u0010¶6\u00f9\u00cbx\u00c6\u008c\u00fbb\u00ecS\u00dd\u00ed·\u008da\u0018f\u0089m\u00c7f\u0083R\u001bL\u0080\u00cb(º¦\u00d89\u0014l0\u00cey§\u0096\u0002\u0010\u00e9\u00ed\u00fe\u0003S»\u0011\f\u00d5>5{\u00df\u00adO\u00fb\u0010¦\u009a¬\u0004\u00cd®°\u00d8\u0091K\u00c6)L\u00f1\u0012`\u0010/¿§«§*Pº0\u00d4\u009dªD\u001f¡²\u0010\f\u0092\u00e9\u0091\u008f\u00c2\u0012\u0091¬\u00e4\u00cf¦°#nª\u0010\u00dcU(ka¡f\u0090\u0012,G\u0088G\u001ca\u0092\u0010¦\u009a¬\u0004\u00cd®°\u00d8\u00c5\u00e9\u00cc´\u00e5-@¼\u0018\u00feA\u00d9\u0097\u009a~\u0015U\u001e+\u009c\u000b\u00ce'\u00cc\u00c8\u0007j+j\u00c9\u00ec\u00ce\u0005\b\u00d9\u0015\u00d4e\u00cd¬¡\u00f8\u0010\u00ee\u00c1T\u0015\u00fc\u0083¨¤\u00ce\u000f°\r\u000e´\u00e8\u00f5\u0010a\u00c6\u00dc\u00c8\u008c\u0083#\u00d7\u00c6\u001a\u0013\u00ce\u00f1¶\u0085\u0000\u0010\u0018qV|²\u009a\u0097\u00e2\u009b\u001d\u00e8`|\u0084\u0081\u00d5\u0010(U¸\u001e\u00f7\u0004\u0088\u00ee\u00c4!\f\u00e7¨±¿\u008b\u0010µ\u0094?$g´Ae\u00cf=\u008b}\n\u0012\u0085\u00db\u0010\u00f5k\u0095\u009d¤\u00c5'\u0017«\u008c\f_N\u00fa\u0091Q\u0010$£ª9i\u00cb\u0007°(¡\u00deo«¼U\u009b\u0010\u0087»y\u0005\u00eb§\u00ca¡Gh(\u0014\u001f\u001f\u0018\u0007\u0018f\u0089m\u00c7f\u0083R\u001bL\u0080\u00cb(º¦\u00d89\u0014l0\u00cey§\u0096\u0002\u0010¦\u009a¬\u0004\u00cd®°\u00d8\u0091K\u00c6)L\u00f1\u0012`\b\u00c3*\u00ea¿\u00d7{\u001e¶\b\u00ee\u00f7°mGC\b\f\u0010\u0087»y\u0005\u00eb§\u00ca¡Gh(\u0014\u001f\u001f\u0018\u0007\u0010\u00d7  q\u00c0\u0019\u00ca\u00f1®«\rm\u0014\u008b(\u00e6\b>\u008f\u0090©\u00d9\u00f8\u0085z\b!\u009e]\u0007D\b\u00e1¯\u0010\u00ee\u00c1T\u0015\u00fc\u0083¨¤\u00ce\u000f°\r\u000e´\u00e8\u00f5\u0010O\u0018¾\u00fc\u00e2r\u00f1\u00efx§ª\u009czY\u001cv\u0010µ\u0094?$g´Aek\u0089\u0007N¥\u00daµ\u00e6\u0010\n)\u00ed¡6»\u0093\u00c4+\u00dc\u0006\u00e4b\u00edgK\b\u00fbhP\u0011©\u00c3³º\u0010\u000f\u00ff\u008b\u000f\u008d\u0017b0\u00fd©\u0000<\n\u00f4c¯\u0010®\u00e9U\u00ed«\u0081\u00dd¥rU¬¶\u00ef\u00e2\u0084\u00c5\b\u00cct\u008f\u00d2:\u008e\u00e5\u0013\u00109\u00d2\u00ebª;\u008b=\u00d7=\u0084e´\u00c1[BB\b\u009c\u000eY¹J\u0081z\u009c\u0010D§r\u00d6\u00c9\u0088¥v,»w¤ \u00d4\u00dd«\b\u00d3q·i1) i\u0010$£ª9i\u00cb\u0007°(¡\u00deo«¼U\u009b\b\u00fbhP\u0011©\u00c3³º\u0010¦\u009a¬\u0004\u00cd®°\u00d8\u00c5\u00e9\u00cc´\u00e5-@¼\bK²;y¦\u0086\u0094[\u0010f\u0089m\u00c7f\u0083R\u001bT\u00c50\u0089R\u00e8±\u0016\bL\u0019Qc^YX\u00e0\u0010\u00e9\u00ed\u00fe\u0003S»\u0011\f\u00d5>5{\u00df\u00adO\u00fb\u0010\u00f5k\u0095\u009d¤\u00c5'\u0017«\u008c\f_N\u00fa\u0091Q\bK²;y¦\u0086\u0094[\be\u00cf\u0092\u008b\u0002\u00db¬\u0014\bº¥$\u00e2\u00f2\u00c7@\u00c1\b»\u00d1¶+\u00eds¡5\u0010f\u0089m\u00c7f\u0083R\u001bT\u00c50\u0089R\u00e8±\u0016\u0010\u00d7  q\u00c0\u0019\u00ca\u00f1®«\rm\u0014\u008b(\u00e6\u0010D§r\u00d6\u00c9\u0088¥v,»w¤ \u00d4\u00dd«\b\u00d9\u0015\u00d4e\u00cd¬¡\u00f8\b\u00d3q·i1) i").length();
        int n4 = 8;
        int n5 = -1;
    Label_0149:
        while (true) {
            while (true) {
                ++n5;
                final String s3 = s2;
                final int beginIndex = n5;
                String s4 = s3.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s4.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                continue Label_0149;
                            }
                            n3 = (s2 = "\u00cct\u008f\u00d2:\u008e\u00e5\u0013\b\u009c\u000eY¹J\u0081z\u009c").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                break;
                            }
                            break Label_0149;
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
        b = b2;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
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
