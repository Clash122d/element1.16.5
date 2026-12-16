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
import org.bukkit.entity.Player;

public class Vulcan_eD
{
    private static final long a;
    private static final String[] b;
    
    public void Vulcan_o(final Object[] p0) {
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
        //    10: lstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    18: astore_2       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       [B
        //    25: astore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan_eD.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          28664394936479
        //    41: lxor           
        //    42: lstore          6
        //    44: dup2           
        //    45: ldc2_w          80342515141797
        //    48: lxor           
        //    49: lstore          8
        //    51: dup2           
        //    52: ldc2_w          57346579602777
        //    55: lxor           
        //    56: lstore          10
        //    58: dup2           
        //    59: ldc2_w          19503095736110
        //    62: lxor           
        //    63: lstore          12
        //    65: pop2           
        //    66: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.Vulcan_T:()I
        //    69: istore          14
        //    71: aload_2        
        //    72: iconst_0       
        //    73: anewarray       Ljava/lang/Object;
        //    76: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_V:([Ljava/lang/Object;)Z
        //    79: iload           14
        //    81: ifeq            113
        //    84: ifne            140
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: invokestatic    java/lang/System.currentTimeMillis:()J
        //    97: aload_2        
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getLastClientBrandAlert:()J
        //   101: lsub           
        //   102: ldc2_w          10000
        //   105: lcmp           
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   112: athrow         
        //   113: iload           14
        //   115: ifeq            137
        //   118: iflt            140
        //   121: goto            128
        //   124: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   127: athrow         
        //   128: aload_3        
        //   129: arraylength    
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: ifgt            141
        //   140: return         
        //   141: new             Ljava/lang/String;
        //   144: dup            
        //   145: aload_3        
        //   146: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //   149: astore          19
        //   151: aload           19
        //   153: bipush          7
        //   155: aaload         
        //   156: invokespecial   java/lang/String.<init>:([BLjava/lang/String;)V
        //   159: iconst_1       
        //   160: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   163: lload           10
        //   165: dup2_x1        
        //   166: pop2           
        //   167: iconst_2       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup_x1         
        //   172: swap           
        //   173: iconst_1       
        //   174: swap           
        //   175: aastore        
        //   176: dup_x2         
        //   177: dup_x2         
        //   178: pop            
        //   179: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   182: iconst_0       
        //   183: swap           
        //   184: aastore        
        //   185: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   188: aload           19
        //   190: bipush          6
        //   192: aaload         
        //   193: ldc             ""
        //   195: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   198: astore          15
        //   200: iload           14
        //   202: lload           4
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            219
        //   209: ifeq            293
        //   212: aload           15
        //   214: ldc             "%"
        //   216: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   219: ifne            265
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   228: athrow         
        //   229: aload           15
        //   231: ldc             "$"
        //   233: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   236: iload           14
        //   238: lload           4
        //   240: lconst_0       
        //   241: lcmp           
        //   242: ifle            334
        //   245: ifeq            332
        //   248: goto            255
        //   251: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   254: athrow         
        //   255: ifeq            294
        //   258: goto            265
        //   261: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   271: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   274: aload_2        
        //   275: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/Vulcan_eR;)Ljava/lang/Runnable;
        //   280: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   285: pop            
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   292: athrow         
        //   293: return         
        //   294: aload_2        
        //   295: aload           15
        //   297: iconst_1       
        //   298: anewarray       Ljava/lang/Object;
        //   301: dup_x1         
        //   302: swap           
        //   303: iconst_0       
        //   304: swap           
        //   305: aastore        
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_f:([Ljava/lang/Object;)V
        //   309: aload_2        
        //   310: iconst_0       
        //   311: anewarray       Ljava/lang/Object;
        //   314: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //   320: astore          19
        //   322: aload           19
        //   324: bipush          9
        //   326: aaload         
        //   327: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   332: iload           14
        //   334: lload           4
        //   336: lconst_0       
        //   337: lcmp           
        //   338: iflt            541
        //   341: ifeq            539
        //   344: ifne            527
        //   347: goto            354
        //   350: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   353: athrow         
        //   354: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_J:Ljava/util/List;
        //   357: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   362: astore          16
        //   364: aload           16
        //   366: invokeinterface java/util/Iterator.hasNext:()Z
        //   371: ifeq            527
        //   374: aload           16
        //   376: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   381: checkcast       Ljava/lang/String;
        //   384: astore          17
        //   386: iload           14
        //   388: lload           4
        //   390: lconst_0       
        //   391: lcmp           
        //   392: iflt            411
        //   395: ifeq            499
        //   398: aload           15
        //   400: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   403: aload           17
        //   405: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   408: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   411: iload           14
        //   413: ifeq            539
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   422: athrow         
        //   423: lload           4
        //   425: lconst_0       
        //   426: lcmp           
        //   427: ifle            524
        //   430: ifeq            522
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   439: athrow         
        //   440: aload_2        
        //   441: iconst_0       
        //   442: anewarray       Ljava/lang/Object;
        //   445: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   448: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yO:Ljava/lang/String;
        //   451: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //   454: bipush          10
        //   456: aaload         
        //   457: aload           15
        //   459: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   462: lload           12
        //   464: dup2_x1        
        //   465: pop2           
        //   466: iconst_2       
        //   467: anewarray       Ljava/lang/Object;
        //   470: dup_x1         
        //   471: swap           
        //   472: iconst_1       
        //   473: swap           
        //   474: aastore        
        //   475: dup_x2         
        //   476: dup_x2         
        //   477: pop            
        //   478: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   481: iconst_0       
        //   482: swap           
        //   483: aastore        
        //   484: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   487: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   498: athrow         
        //   499: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   502: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   505: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   508: aload_2        
        //   509: aload           15
        //   511: invokedynamic   BootstrapMethod #1, run:(Lme/frep/vulcan/spigot/Vulcan_eR;Ljava/lang/String;)Ljava/lang/Runnable;
        //   516: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   521: pop            
        //   522: iload           14
        //   524: ifne            364
        //   527: aload           15
        //   529: lload           4
        //   531: lconst_0       
        //   532: lcmp           
        //   533: ifle            565
        //   536: invokevirtual   java/lang/String.length:()I
        //   539: iload           14
        //   541: lload           4
        //   543: lconst_0       
        //   544: lcmp           
        //   545: ifle            579
        //   548: ifeq            577
        //   551: bipush          55
        //   553: if_icmpgt       599
        //   556: goto            563
        //   559: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   562: athrow         
        //   563: aload           15
        //   565: ldc             "\n"
        //   567: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   570: goto            577
        //   573: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   576: athrow         
        //   577: iload           14
        //   579: lload           4
        //   581: lconst_0       
        //   582: lcmp           
        //   583: ifle            672
        //   586: ifeq            670
        //   589: ifeq            667
        //   592: goto            599
        //   595: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   598: athrow         
        //   599: aload_2        
        //   600: iconst_0       
        //   601: anewarray       Ljava/lang/Object;
        //   604: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   607: lload           12
        //   609: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //   612: astore          19
        //   614: aload           19
        //   616: bipush          8
        //   618: aaload         
        //   619: iconst_2       
        //   620: anewarray       Ljava/lang/Object;
        //   623: dup_x1         
        //   624: swap           
        //   625: iconst_1       
        //   626: swap           
        //   627: aastore        
        //   628: dup_x2         
        //   629: dup_x2         
        //   630: pop            
        //   631: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   634: iconst_0       
        //   635: swap           
        //   636: aastore        
        //   637: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   640: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   645: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   648: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   651: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   654: aload_2        
        //   655: invokedynamic   BootstrapMethod #2, run:(Lme/frep/vulcan/spigot/Vulcan_eR;)Ljava/lang/Runnable;
        //   660: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   665: pop            
        //   666: return         
        //   667: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_z:Z
        //   670: iload           14
        //   672: ifeq            899
        //   675: ifeq            896
        //   678: goto            685
        //   681: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   684: athrow         
        //   685: aload_2        
        //   686: iconst_0       
        //   687: anewarray       Ljava/lang/Object;
        //   690: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   693: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //   696: bipush          11
        //   698: aaload         
        //   699: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   704: iload           14
        //   706: ifeq            734
        //   709: goto            716
        //   712: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   715: athrow         
        //   716: ifeq            733
        //   719: goto            726
        //   722: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   725: athrow         
        //   726: lload           4
        //   728: lconst_0       
        //   729: lcmp           
        //   730: ifge            896
        //   733: iconst_0       
        //   734: istore          16
        //   736: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rw:Ljava/util/List;
        //   739: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   744: astore          17
        //   746: aload           17
        //   748: invokeinterface java/util/Iterator.hasNext:()Z
        //   753: ifeq            849
        //   756: aload           17
        //   758: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   763: checkcast       Ljava/lang/String;
        //   766: astore          18
        //   768: aload           15
        //   770: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   773: aload           18
        //   775: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   778: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   781: iload           14
        //   783: lload           4
        //   785: lconst_0       
        //   786: lcmp           
        //   787: ifle            853
        //   790: ifeq            851
        //   793: iload           14
        //   795: ifeq            816
        //   798: goto            805
        //   801: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   804: athrow         
        //   805: ifeq            830
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   814: athrow         
        //   815: iconst_1       
        //   816: istore          16
        //   818: iload           14
        //   820: lload           4
        //   822: lconst_0       
        //   823: lcmp           
        //   824: iflt            832
        //   827: ifne            849
        //   830: iload           14
        //   832: ifne            746
        //   835: lload           4
        //   837: lconst_0       
        //   838: lcmp           
        //   839: iflt            768
        //   842: goto            849
        //   845: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   848: athrow         
        //   849: iload           16
        //   851: iload           14
        //   853: ifeq            899
        //   856: ifne            896
        //   859: goto            866
        //   862: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   865: athrow         
        //   866: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   869: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   872: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   875: aload_2        
        //   876: aload           15
        //   878: invokedynamic   BootstrapMethod #3, run:(Lme/frep/vulcan/spigot/Vulcan_eR;Ljava/lang/String;)Ljava/lang/Runnable;
        //   883: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   888: pop            
        //   889: goto            896
        //   892: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   895: athrow         
        //   896: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ra:Z
        //   899: ifeq            1421
        //   902: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MG:Ljava/util/List;
        //   905: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   910: astore          16
        //   912: aload           16
        //   914: invokeinterface java/util/Iterator.hasNext:()Z
        //   919: ifeq            1007
        //   922: aload           16
        //   924: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   929: checkcast       Ljava/lang/String;
        //   932: astore          17
        //   934: aload           15
        //   936: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   939: aload           17
        //   941: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   944: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   947: iload           14
        //   949: lload           4
        //   951: lconst_0       
        //   952: lcmp           
        //   953: iflt            1021
        //   956: ifeq            1019
        //   959: ifeq            988
        //   962: goto            969
        //   965: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   968: athrow         
        //   969: lload           4
        //   971: lconst_0       
        //   972: lcmp           
        //   973: ifle            1438
        //   976: iload           14
        //   978: ifne            1421
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   987: athrow         
        //   988: iload           14
        //   990: ifne            912
        //   993: lload           4
        //   995: lconst_0       
        //   996: lcmp           
        //   997: iflt            934
        //  1000: goto            1007
        //  1003: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1006: athrow         
        //  1007: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1010: aload_2        
        //  1011: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getLastClientBrandAlert:()J
        //  1014: lsub           
        //  1015: ldc2_w          10000
        //  1018: lcmp           
        //  1019: iload           14
        //  1021: lload           4
        //  1023: lconst_0       
        //  1024: lcmp           
        //  1025: iflt            1053
        //  1028: ifeq            1051
        //  1031: ifge            1048
        //  1034: goto            1041
        //  1037: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1040: athrow         
        //  1041: lload           4
        //  1043: lconst_0       
        //  1044: lcmp           
        //  1045: ifgt            1421
        //  1048: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qY:Z
        //  1051: iload           14
        //  1053: lload           4
        //  1055: lconst_0       
        //  1056: lcmp           
        //  1057: ifle            1227
        //  1060: ifeq            1225
        //  1063: ifeq            1202
        //  1066: goto            1073
        //  1069: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1072: athrow         
        //  1073: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r8:Ljava/lang/String;
        //  1076: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //  1079: iconst_1       
        //  1080: aaload         
        //  1081: aload_2        
        //  1082: iconst_0       
        //  1083: anewarray       Ljava/lang/Object;
        //  1086: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1089: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1094: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1097: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //  1100: iconst_3       
        //  1101: aaload         
        //  1102: aload_2        
        //  1103: iconst_0       
        //  1104: anewarray       Ljava/lang/Object;
        //  1107: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1110: lload           8
        //  1112: iconst_2       
        //  1113: anewarray       Ljava/lang/Object;
        //  1116: dup_x2         
        //  1117: dup_x2         
        //  1118: pop            
        //  1119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1122: iconst_1       
        //  1123: swap           
        //  1124: aastore        
        //  1125: dup_x1         
        //  1126: swap           
        //  1127: iconst_0       
        //  1128: swap           
        //  1129: aastore        
        //  1130: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1133: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1136: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //  1139: bipush          10
        //  1141: aaload         
        //  1142: aload           15
        //  1144: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1147: lload           12
        //  1149: dup2_x1        
        //  1150: pop2           
        //  1151: iconst_2       
        //  1152: anewarray       Ljava/lang/Object;
        //  1155: dup_x1         
        //  1156: swap           
        //  1157: iconst_1       
        //  1158: swap           
        //  1159: aastore        
        //  1160: dup_x2         
        //  1161: dup_x2         
        //  1162: pop            
        //  1163: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1166: iconst_0       
        //  1167: swap           
        //  1168: aastore        
        //  1169: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  1172: lload           6
        //  1174: iconst_2       
        //  1175: anewarray       Ljava/lang/Object;
        //  1178: dup_x2         
        //  1179: dup_x2         
        //  1180: pop            
        //  1181: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1184: iconst_1       
        //  1185: swap           
        //  1186: aastore        
        //  1187: dup_x1         
        //  1188: swap           
        //  1189: iconst_0       
        //  1190: swap           
        //  1191: aastore        
        //  1192: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_R:([Ljava/lang/Object;)V
        //  1195: goto            1202
        //  1198: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1201: athrow         
        //  1202: aload_2        
        //  1203: iconst_0       
        //  1204: anewarray       Ljava/lang/Object;
        //  1207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1210: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //  1213: astore          19
        //  1215: aload           19
        //  1217: bipush          12
        //  1219: aaload         
        //  1220: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //  1225: iload           14
        //  1227: ifeq            1253
        //  1230: ifeq            1247
        //  1233: goto            1240
        //  1236: invokestatic    me/frep/vulcan/spigot/Vulcan_eD.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1239: athrow         
        //  1240: lload           4
        //  1242: lconst_0       
        //  1243: lcmp           
        //  1244: ifgt            1421
        //  1247: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1250: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_S:()Z
        //  1253: ifeq            1380
        //  1256: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rB:Ljava/lang/String;
        //  1259: getstatic       me/frep/vulcan/spigot/Vulcan_eD.b:[Ljava/lang/String;
        //  1262: astore          19
        //  1264: aload           19
        //  1266: iconst_1       
        //  1267: aaload         
        //  1268: aload_2        
        //  1269: iconst_0       
        //  1270: anewarray       Ljava/lang/Object;
        //  1273: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1276: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1281: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1284: aload           19
        //  1286: iconst_3       
        //  1287: aaload         
        //  1288: aload_2        
        //  1289: iconst_0       
        //  1290: anewarray       Ljava/lang/Object;
        //  1293: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1296: lload           8
        //  1298: iconst_2       
        //  1299: anewarray       Ljava/lang/Object;
        //  1302: dup_x2         
        //  1303: dup_x2         
        //  1304: pop            
        //  1305: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1308: iconst_1       
        //  1309: swap           
        //  1310: aastore        
        //  1311: dup_x1         
        //  1312: swap           
        //  1313: iconst_0       
        //  1314: swap           
        //  1315: aastore        
        //  1316: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1319: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1322: aload           19
        //  1324: bipush          10
        //  1326: aaload         
        //  1327: aload_2        
        //  1328: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //  1331: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1334: astore          16
        //  1336: aload_2        
        //  1337: iconst_0       
        //  1338: anewarray       Ljava/lang/Object;
        //  1341: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1344: aload           16
        //  1346: invokestatic    me/clip/placeholderapi/PlaceholderAPI.setPlaceholders:(Lorg/bukkit/entity/Player;Ljava/lang/String;)Ljava/lang/String;
        //  1349: astore          16
        //  1351: aload           16
        //  1353: astore          17
        //  1355: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1358: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1361: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1364: aload           17
        //  1366: invokedynamic   BootstrapMethod #4, run:(Ljava/lang/String;)Ljava/lang/Runnable;
        //  1371: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1376: pop            
        //  1377: goto            1401
        //  1380: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //  1383: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1386: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1389: aload_2        
        //  1390: invokedynamic   BootstrapMethod #5, run:(Lme/frep/vulcan/spigot/Vulcan_eR;)Ljava/lang/Runnable;
        //  1395: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //  1400: pop            
        //  1401: aload_2        
        //  1402: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1405: iconst_1       
        //  1406: anewarray       Ljava/lang/Object;
        //  1409: dup_x2         
        //  1410: dup_x2         
        //  1411: pop            
        //  1412: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1415: iconst_0       
        //  1416: swap           
        //  1417: aastore        
        //  1418: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)V
        //  1421: aload_2        
        //  1422: iconst_1       
        //  1423: iconst_1       
        //  1424: anewarray       Ljava/lang/Object;
        //  1427: dup_x1         
        //  1428: swap           
        //  1429: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1432: iconst_0       
        //  1433: swap           
        //  1434: aastore        
        //  1435: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_K:([Ljava/lang/Object;)V
        //  1438: goto            1448
        //  1441: astore          15
        //  1443: aload           15
        //  1445: invokevirtual   java/lang/Exception.printStackTrace:()V
        //  1448: return         
        //    StackMapTable: 00 69 FF 00 5A 00 0A 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 00 01 07 00 11 03 4E 07 00 11 43 01 4A 07 00 11 03 44 07 00 11 43 01 02 00 FF 00 4D 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 01 01 45 07 00 11 03 55 07 00 11 43 01 45 07 00 11 03 57 07 00 11 03 00 65 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 02 01 01 4F 07 00 11 03 FF 00 09 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 00 FF 00 2E 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 07 00 40 00 07 00 60 00 01 01 47 07 00 11 43 01 4C 07 00 11 03 76 07 00 11 03 16 41 01 FF 00 02 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 00 4B 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 02 01 01 51 07 00 11 03 41 07 00 40 47 07 00 11 43 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 02 01 01 4F 07 00 11 03 FB 00 43 42 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 02 01 01 48 07 00 11 03 5A 07 00 11 43 01 45 07 00 11 03 06 40 01 FF 00 0B 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 01 07 00 A3 00 07 00 60 00 00 FF 00 15 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 01 07 00 A3 07 00 40 07 00 60 00 00 60 07 00 11 43 01 45 07 00 11 03 40 01 0D 41 01 4C 07 00 11 FF 00 03 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 01 07 00 A3 00 07 00 60 00 00 41 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 01 07 00 A3 00 07 00 60 00 02 01 01 48 07 00 11 03 59 07 00 11 FF 00 03 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 00 42 01 FF 00 0C 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 00 FF 00 15 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 07 00 40 00 07 00 60 00 00 5E 07 00 11 03 4E 07 00 11 03 4E 07 00 11 FF 00 03 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 00 4B 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 02 01 01 4F 07 00 11 03 06 42 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 02 01 01 4F 07 00 11 03 F7 00 7C 07 00 11 03 56 01 FF 00 01 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 A3 00 00 07 00 60 00 02 01 01 48 07 00 11 03 06 45 01 FB 00 7E FF 00 14 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 07 00 04 00 00 07 00 60 00 00 FF 00 13 00 0F 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 07 00 40 00 00 00 07 00 60 00 00 10 FF 00 02 00 0A 07 00 02 07 00 31 07 00 19 07 00 1B 04 04 04 04 04 01 00 01 07 00 11 FC 00 06 07 01 22
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  255    286    289    293    Ljava/lang/Exception;
        //  229    258    261    265    Ljava/lang/Exception;
        //  212    248    251    255    Ljava/lang/Exception;
        //  200    222    225    229    Ljava/lang/Exception;
        //  118    130    133    137    Ljava/lang/Exception;
        //  113    121    124    128    Ljava/lang/Exception;
        //  84     106    109    113    Ljava/lang/Exception;
        //  71     87     90     94     Ljava/lang/Exception;
        //  141    293    1441   1448   Ljava/lang/Exception;
        //  577    592    595    599    Ljava/lang/Exception;
        //  551    570    573    577    Ljava/lang/Exception;
        //  539    556    559    563    Ljava/lang/Exception;
        //  423    492    495    499    Ljava/lang/Exception;
        //  398    433    436    440    Ljava/lang/Exception;
        //  386    416    419    423    Ljava/lang/Exception;
        //  332    347    350    354    Ljava/lang/Exception;
        //  294    666    1441   1448   Ljava/lang/Exception;
        //  1225   1233   1236   1240   Ljava/lang/Exception;
        //  1063   1195   1198   1202   Ljava/lang/Exception;
        //  1051   1066   1069   1073   Ljava/lang/Exception;
        //  1019   1034   1037   1041   Ljava/lang/Exception;
        //  969    993    1003   1007   Ljava/lang/Exception;
        //  959    981    984    988    Ljava/lang/Exception;
        //  934    962    965    969    Ljava/lang/Exception;
        //  856    889    892    896    Ljava/lang/Exception;
        //  851    859    862    866    Ljava/lang/Exception;
        //  818    835    845    849    Ljava/lang/Exception;
        //  793    808    811    815    Ljava/lang/Exception;
        //  768    798    801    805    Ljava/lang/Exception;
        //  685    719    722    726    Ljava/lang/Exception;
        //  675    709    712    716    Ljava/lang/Exception;
        //  670    678    681    685    Ljava/lang/Exception;
        //  667    1438   1441   1448   Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0219:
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
    
    private static void lambda$handle$5(final Vulcan_eR vulcan_eR) {
        final long l = Vulcan_eD.a ^ 0x32BDA0502670L ^ 0x1D6FC260ED3CL;
        final Vulcan__M vulcan_L = Vulcan_ez.INSTANCE.Vulcan_L();
        final String vulcan_rB = Vulcan__j.Vulcan_rB;
        final String[] b = Vulcan_eD.b;
        vulcan_L.Vulcan_b(new Object[] { vulcan_rB.replaceAll(b[13], vulcan_eR.Vulcan_h(new Object[0]).getName()).replaceAll(b[5], Vulcan_eS.Vulcan_v(new Object[] { vulcan_eR.Vulcan_h(new Object[0]), l })).replaceAll(b[0], vulcan_eR.getClientBrand()) });
    }
    
    private static void lambda$handle$4(final String s) {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_b(new Object[] { s });
    }
    
    private static void lambda$handle$3(final Vulcan_eR vulcan_eR, final String s) {
        final long n = Vulcan_eD.a ^ 0x756C3AF19F9DL ^ 0x21080C5FF5AL;
        final Player vulcan_h = vulcan_eR.Vulcan_h(new Object[0]);
        final String vulcan_yO = Vulcan__j.Vulcan_yO;
        final String[] b = Vulcan_eD.b;
        vulcan_h.sendMessage(Vulcan_E.Vulcan_F(new Object[] { n, vulcan_yO.replaceAll(b[10], s) }));
        vulcan_eR.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { n, Vulcan__j.Vulcan_yO.replaceAll(b[10], s) }));
    }
    
    private static void lambda$handle$2(final Vulcan_eR vulcan_eR) {
        vulcan_eR.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_eD.a ^ 0x210014753C37L ^ 0x567CAE415CF0L, Vulcan_eD.b[2] }));
    }
    
    private static void lambda$handle$1(final Vulcan_eR vulcan_eR, final String replacement) {
        vulcan_eR.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_eD.a ^ 0x7044429A0E12L ^ 0x738F8AE6ED5L, Vulcan__j.Vulcan_yO.replaceAll(Vulcan_eD.b[10], replacement) }));
    }
    
    private static void lambda$handle$0(final Vulcan_eR vulcan_eR) {
        vulcan_eR.Vulcan_h(new Object[0]).kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_eD.a ^ 0x5AA1A3A52E6AL ^ 0x2DDD19914EADL, Vulcan_eD.b[4] }));
    }
    
    static {
        a = Vulcan_a.a(-629143090336915492L, 5879348705349504927L, MethodHandles.lookup().lookupClass()).a(242552697065659L);
        final long n = Vulcan_eD.a ^ 0x7FF76CA29190L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[14];
        int n2 = 0;
        String s;
        int n3 = (s = "\u0094\u00e3\u00fe\u001e\u00f5\u00e4~\u008b\u00e5Y{\u008es2\u00c1\u00e5\u0010.%V\u00ff=gx\u008cF\u0014¶{µGft\u0018=x\u0004C\u00f4¨\u0015\u00ca©\u001cT\u00edC\u00d8[F\u00ebq»\u0000EI\u008fX\u0018\u0094\u00e3\u00fe\u001e\u00f5\u00e4~\u008b \u00872n4¿3\u0099V\u00e4\u0090\u0010£¤7\u0014 =x\u0004C\u00f4¨\u0015\u00ca©\u001cT\u00edC\u00d8[F\u00daZ\u0013\u000fr.\u00e3\u00c0\u009c\u00cc|\u00d3¤\u000bk»\u0018\u0094\u00e3\u00fe\u001e\u00f5\u00e4~\u008b \u00872n4¿3\u0099V\u00e4\u0090\u0010£¤7\u0014\u0010\u00f4/\u00d2¾\u00e83HV\u00ee\u00dd|\u00c0\u000e>z3\b²\u009f\u0082 4\nd\u00cd\u0018=x\u0004C\u00f4¨\u0015\u00ca©\u001cT\u00edC\u00d8[F\u00ebq»\u0000EI\u008fX(\u00d6\u0004\u0089V¶\u00ad³\u00df¢\u00ed0ª,]\u0082\u00d7.\u00ce\u00dc\u00ec\u0018\u0095W¡\u001eJ\u0091\u0017&s\u00cc\u0000T\u0086\u00d2H5O\u001a~\u0010\u0094\u00e3\u00fe\u001e\u00f5\u00e4~\u008b\u00e5Y{\u008es2\u00c1\u00e5(\u00d6\u0004\u0089V¶\u00ad³\u00df¢\u00ed0ª,]\u0082\u00d7.\u00ce\u00dc\u00ec\u0018\u0095W¡\u0080m\u00c6\u00fa\n¢®\u0092«5\u0096\u00efz\u0002®\u00f3").length();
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
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "\u00d6\u0004\u0089V¶\u00ad³\u00df¢\u00ed0ª,]\u0082\u00d7.\u00ce\u00dc\u00ec\u0018\u0095W¡\u008b\u00e6J¡®7\u0080\u0005+}Wª\u00df·\u0089\u009a\u0010.%V\u00ff=gx\u008cF\u0014¶{µGft").length();
                            n4 = 40;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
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
