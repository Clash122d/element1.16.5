// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.hitbox;

import me.frep.vulcan.spigot.Vulcan_eR;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Hitbox", type = 'B', complexType = "Simple", description = "Attacked while not looking at target.")
public class HitboxB extends AbstractCheck
{
    private boolean Vulcan_g;
    private Player Vulcan_I;
    private static String Vulcan_j;
    private static final String[] b;
    
    public HitboxB(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          87751047727932
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          96400449165107
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          99927444616179
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          46507136319829
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          55288311003438
        //    60: lxor           
        //    61: lstore          15
        //    63: dup2           
        //    64: ldc2_w          101805075176407
        //    67: lxor           
        //    68: lstore          17
        //    70: dup2           
        //    71: ldc2_w          127598532482992
        //    74: lxor           
        //    75: lstore          19
        //    77: pop2           
        //    78: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_g:()Ljava/lang/String;
        //    81: astore          21
        //    83: aload           4
        //    85: lload           13
        //    87: iconst_1       
        //    88: anewarray       Ljava/lang/Object;
        //    91: dup_x2         
        //    92: dup_x2         
        //    93: pop            
        //    94: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    97: iconst_0       
        //    98: swap           
        //    99: aastore        
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //   103: aload           21
        //   105: ifnull          283
        //   108: ifeq            256
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   129: astore          22
        //   131: aload           22
        //   133: lload_2        
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifle            184
        //   139: aload           21
        //   141: ifnull          184
        //   144: lload           5
        //   146: iconst_1       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x2         
        //   151: dup_x2         
        //   152: pop            
        //   153: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   162: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   165: if_acmpne       208
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: aload           22
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: lload           15
        //   186: iconst_1       
        //   187: anewarray       Ljava/lang/Object;
        //   190: dup_x2         
        //   191: dup_x2         
        //   192: pop            
        //   193: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   196: iconst_0       
        //   197: swap           
        //   198: aastore        
        //   199: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   202: instanceof      Lorg/bukkit/entity/Player;
        //   205: ifne            213
        //   208: return         
        //   209: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   212: athrow         
        //   213: aload_0        
        //   214: aload           22
        //   216: lload           15
        //   218: iconst_1       
        //   219: anewarray       Ljava/lang/Object;
        //   222: dup_x2         
        //   223: dup_x2         
        //   224: pop            
        //   225: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   228: iconst_0       
        //   229: swap           
        //   230: aastore        
        //   231: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_T:([Ljava/lang/Object;)Lorg/bukkit/entity/Entity;
        //   234: checkcast       Lorg/bukkit/entity/Player;
        //   237: putfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_I:Lorg/bukkit/entity/Player;
        //   240: aload_0        
        //   241: iconst_1       
        //   242: putfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_g:Z
        //   245: lload_2        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            1047
        //   251: aload           21
        //   253: ifnonnull       1047
        //   256: aload           4
        //   258: lload           7
        //   260: iconst_1       
        //   261: anewarray       Ljava/lang/Object;
        //   264: dup_x2         
        //   265: dup_x2         
        //   266: pop            
        //   267: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: lload_2        
        //   284: lconst_0       
        //   285: lcmp           
        //   286: iflt            327
        //   289: aload           21
        //   291: ifnull          327
        //   294: ifeq            1047
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: aload_0        
        //   305: aload           21
        //   307: ifnull          1043
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_g:Z
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: ifeq            1042
        //   330: aload_0        
        //   331: aload           21
        //   333: ifnull          1043
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_I:Lorg/bukkit/entity/Player;
        //   346: ifnull          1042
        //   349: goto            356
        //   352: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   359: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   362: aload_0        
        //   363: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_I:Lorg/bukkit/entity/Player;
        //   366: iconst_1       
        //   367: anewarray       Ljava/lang/Object;
        //   370: dup_x1         
        //   371: swap           
        //   372: iconst_0       
        //   373: swap           
        //   374: aastore        
        //   375: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_x:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_eR;
        //   378: astore          22
        //   380: aload           22
        //   382: aload           21
        //   384: ifnull          400
        //   387: ifnonnull       398
        //   390: goto            397
        //   393: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   396: athrow         
        //   397: return         
        //   398: aload           22
        //   400: iconst_0       
        //   401: anewarray       Ljava/lang/Object;
        //   404: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   407: iconst_0       
        //   408: anewarray       Ljava/lang/Object;
        //   411: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   414: aload_0        
        //   415: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   418: iconst_0       
        //   419: anewarray       Ljava/lang/Object;
        //   422: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   425: iconst_0       
        //   426: anewarray       Ljava/lang/Object;
        //   429: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   432: dsub           
        //   433: dstore          23
        //   435: aload           22
        //   437: iconst_0       
        //   438: anewarray       Ljava/lang/Object;
        //   441: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   444: iconst_0       
        //   445: anewarray       Ljava/lang/Object;
        //   448: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   451: aload_0        
        //   452: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   455: iconst_0       
        //   456: anewarray       Ljava/lang/Object;
        //   459: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   469: dsub           
        //   470: dstore          25
        //   472: aload_0        
        //   473: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   476: iconst_0       
        //   477: anewarray       Ljava/lang/Object;
        //   480: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   483: iconst_0       
        //   484: anewarray       Ljava/lang/Object;
        //   487: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   490: fstore          27
        //   492: fload           27
        //   494: ldc             3.1415927
        //   496: fmul           
        //   497: ldc             180.0
        //   499: fdiv           
        //   500: f2d            
        //   501: invokestatic    java/lang/Math.sin:(D)D
        //   504: dneg           
        //   505: dconst_1       
        //   506: dmul           
        //   507: ldc2_w          0.5
        //   510: dmul           
        //   511: dstore          28
        //   513: fload           27
        //   515: ldc             3.1415927
        //   517: fmul           
        //   518: ldc             180.0
        //   520: fdiv           
        //   521: f2d            
        //   522: invokestatic    java/lang/Math.cos:(D)D
        //   525: dconst_1       
        //   526: dmul           
        //   527: ldc2_w          0.5
        //   530: dmul           
        //   531: dstore          30
        //   533: new             Lorg/bukkit/util/Vector;
        //   536: dup            
        //   537: dload           28
        //   539: dconst_0       
        //   540: dload           30
        //   542: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   545: astore          32
        //   547: new             Lorg/bukkit/util/Vector;
        //   550: dup            
        //   551: dload           23
        //   553: dconst_0       
        //   554: dload           25
        //   556: invokespecial   org/bukkit/util/Vector.<init>:(DDD)V
        //   559: astore          33
        //   561: aload_0        
        //   562: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   565: iconst_0       
        //   566: anewarray       Ljava/lang/Object;
        //   569: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   572: iconst_0       
        //   573: anewarray       Ljava/lang/Object;
        //   576: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_u:([Ljava/lang/Object;)D
        //   579: dstore          34
        //   581: aload           33
        //   583: aload           32
        //   585: invokevirtual   org/bukkit/util/Vector.angle:(Lorg/bukkit/util/Vector;)F
        //   588: f2d            
        //   589: invokestatic    java/lang/Math.toDegrees:(D)D
        //   592: dstore          36
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rZ:D
        //   597: dstore          38
        //   599: aload           22
        //   601: iconst_0       
        //   602: anewarray       Ljava/lang/Object;
        //   605: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_H:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_g;
        //   608: iconst_2       
        //   609: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   612: dup            
        //   613: iconst_0       
        //   614: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   617: aastore        
        //   618: dup            
        //   619: iconst_1       
        //   620: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   623: aastore        
        //   624: lload           9
        //   626: dup2_x1        
        //   627: pop2           
        //   628: iconst_2       
        //   629: anewarray       Ljava/lang/Object;
        //   632: dup_x1         
        //   633: swap           
        //   634: iconst_1       
        //   635: swap           
        //   636: aastore        
        //   637: dup_x2         
        //   638: dup_x2         
        //   639: pop            
        //   640: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   643: iconst_0       
        //   644: swap           
        //   645: aastore        
        //   646: invokevirtual   me/frep/vulcan/spigot/Vulcan_g.Vulcan_s:([Ljava/lang/Object;)Z
        //   649: istore          40
        //   651: aload_0        
        //   652: iconst_3       
        //   653: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   656: dup            
        //   657: iconst_0       
        //   658: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   661: aastore        
        //   662: dup            
        //   663: iconst_1       
        //   664: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   667: aastore        
        //   668: dup            
        //   669: iconst_2       
        //   670: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   673: aastore        
        //   674: lload           17
        //   676: iconst_2       
        //   677: anewarray       Ljava/lang/Object;
        //   680: dup_x2         
        //   681: dup_x2         
        //   682: pop            
        //   683: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   686: iconst_1       
        //   687: swap           
        //   688: aastore        
        //   689: dup_x1         
        //   690: swap           
        //   691: iconst_0       
        //   692: swap           
        //   693: aastore        
        //   694: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_H:([Ljava/lang/Object;)Z
        //   697: istore          41
        //   699: dload           34
        //   701: iconst_0       
        //   702: anewarray       Ljava/lang/Object;
        //   705: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   708: ifeq            721
        //   711: ldc2_w          0.3
        //   714: goto            724
        //   717: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   720: athrow         
        //   721: ldc2_w          0.8
        //   724: dcmpl          
        //   725: aload           21
        //   727: ifnull          741
        //   730: ifle            744
        //   733: goto            740
        //   736: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   739: athrow         
        //   740: iconst_1       
        //   741: goto            745
        //   744: iconst_0       
        //   745: istore          42
        //   747: dload           34
        //   749: dconst_1       
        //   750: dcmpg          
        //   751: aload           21
        //   753: lload_2        
        //   754: lconst_0       
        //   755: lcmp           
        //   756: iflt            787
        //   759: ifnull          785
        //   762: ifge            780
        //   765: goto            772
        //   768: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   771: athrow         
        //   772: dload           38
        //   774: ldc2_w          0.45
        //   777: dadd           
        //   778: dstore          38
        //   780: dload           36
        //   782: dload           38
        //   784: dcmpl          
        //   785: aload           21
        //   787: lload_2        
        //   788: lconst_0       
        //   789: lcmp           
        //   790: ifle            810
        //   793: ifnull          808
        //   796: ifle            1027
        //   799: goto            806
        //   802: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   805: athrow         
        //   806: iload           42
        //   808: aload           21
        //   810: lload_2        
        //   811: lconst_0       
        //   812: lcmp           
        //   813: iflt            844
        //   816: ifnull          842
        //   819: ifeq            1027
        //   822: goto            829
        //   825: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   828: athrow         
        //   829: dload           34
        //   831: ldc2_w          10.0
        //   834: dcmpg          
        //   835: goto            842
        //   838: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   841: athrow         
        //   842: aload           21
        //   844: lload_2        
        //   845: lconst_0       
        //   846: lcmp           
        //   847: ifle            867
        //   850: ifnull          865
        //   853: ifge            1027
        //   856: goto            863
        //   859: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   862: athrow         
        //   863: iload           41
        //   865: aload           21
        //   867: lload_2        
        //   868: lconst_0       
        //   869: lcmp           
        //   870: ifle            896
        //   873: ifnull          888
        //   876: ifne            1027
        //   879: goto            886
        //   882: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   885: athrow         
        //   886: iload           40
        //   888: lload_2        
        //   889: lconst_0       
        //   890: lcmp           
        //   891: ifle            952
        //   894: aload           21
        //   896: ifnull          952
        //   899: ifne            1027
        //   902: goto            909
        //   905: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   908: athrow         
        //   909: aload_0        
        //   910: aload           21
        //   912: ifnull          1043
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: lload           19
        //   924: iconst_1       
        //   925: anewarray       Ljava/lang/Object;
        //   928: dup_x2         
        //   929: dup_x2         
        //   930: pop            
        //   931: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   934: iconst_0       
        //   935: swap           
        //   936: aastore        
        //   937: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_p:([Ljava/lang/Object;)D
        //   940: aload_0        
        //   941: getfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_A:D
        //   944: dcmpl          
        //   945: goto            952
        //   948: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   951: athrow         
        //   952: ifle            1042
        //   955: aload_0        
        //   956: new             Ljava/lang/StringBuilder;
        //   959: dup            
        //   960: invokespecial   java/lang/StringBuilder.<init>:()V
        //   963: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.b:[Ljava/lang/String;
        //   966: iconst_0       
        //   967: aaload         
        //   968: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   971: dload           36
        //   973: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   976: getstatic       me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.b:[Ljava/lang/String;
        //   979: iconst_1       
        //   980: aaload         
        //   981: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   984: dload           34
        //   986: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   989: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   992: lload           11
        //   994: iconst_2       
        //   995: anewarray       Ljava/lang/Object;
        //   998: dup_x2         
        //   999: dup_x2         
        //  1000: pop            
        //  1001: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1004: iconst_1       
        //  1005: swap           
        //  1006: aastore        
        //  1007: dup_x1         
        //  1008: swap           
        //  1009: iconst_0       
        //  1010: swap           
        //  1011: aastore        
        //  1012: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_s:([Ljava/lang/Object;)V
        //  1015: aload           21
        //  1017: ifnonnull       1042
        //  1020: goto            1027
        //  1023: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1026: athrow         
        //  1027: aload_0        
        //  1028: iconst_0       
        //  1029: anewarray       Ljava/lang/Object;
        //  1032: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_f:([Ljava/lang/Object;)V
        //  1035: goto            1042
        //  1038: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1041: athrow         
        //  1042: aload_0        
        //  1043: iconst_0       
        //  1044: putfield        me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_g:Z
        //  1047: lload_2        
        //  1048: lconst_0       
        //  1049: lcmp           
        //  1050: ifle            1065
        //  1053: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //  1056: ifeq            1072
        //  1059: ldc_w           "ofnvUc"
        //  1062: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.Vulcan_M:(Ljava/lang/String;)V
        //  1065: goto            1072
        //  1068: invokestatic    me/frep/vulcan/spigot/check/impl/combat/hitbox/HitboxB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1071: athrow         
        //  1072: return         
        //    StackMapTable: 00 47 FF 00 72 00 0D 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 00 01 07 00 1E 03 FF 00 34 00 0E 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 57 00 01 07 00 1E 03 44 07 00 1E 43 07 00 57 17 40 07 00 1E 03 FA 00 2A 56 07 00 1E 43 01 50 07 00 1E 03 48 07 00 1E 43 07 00 02 45 07 00 1E 43 01 4B 07 00 1E 43 07 00 02 48 07 00 1E 03 FF 00 24 00 0E 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 00 01 07 00 1E 03 00 41 07 00 51 FF 01 3C 00 1A 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 00 01 07 00 1E 43 03 FF 00 02 00 1A 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 00 02 03 03 4B 07 00 1E 03 40 01 02 40 01 FF 00 16 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 01 07 00 1E 03 07 44 01 FF 00 01 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 02 01 07 00 47 4E 07 00 1E 03 41 01 FF 00 01 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 02 01 07 00 47 4E 07 00 1E 03 48 07 00 1E 43 01 FF 00 01 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 02 01 07 00 47 4E 07 00 1E 03 41 01 FF 00 01 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 02 01 07 00 47 4E 07 00 1E 03 41 01 FF 00 07 00 1B 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 07 00 51 03 03 02 03 03 07 00 A3 07 00 A3 03 03 03 01 01 01 00 02 01 07 00 47 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 F7 00 46 07 00 1E 03 4A 07 00 1E FF 00 03 00 0D 07 00 02 07 00 45 04 07 00 26 04 04 04 04 04 04 04 04 07 00 47 00 00 40 07 00 02 03 11 42 07 00 1E 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  83     111    114    118    Ljava/lang/RuntimeException;
        //  131    168    171    175    Ljava/lang/RuntimeException;
        //  144    177    180    184    Ljava/lang/RuntimeException;
        //  184    209    209    213    Ljava/lang/RuntimeException;
        //  213    276    279    283    Ljava/lang/RuntimeException;
        //  283    297    300    304    Ljava/lang/RuntimeException;
        //  294    310    313    317    Ljava/lang/RuntimeException;
        //  304    320    323    327    Ljava/lang/RuntimeException;
        //  327    336    339    343    Ljava/lang/RuntimeException;
        //  330    349    352    356    Ljava/lang/RuntimeException;
        //  380    390    393    397    Ljava/lang/RuntimeException;
        //  699    717    717    721    Ljava/lang/RuntimeException;
        //  724    733    736    740    Ljava/lang/RuntimeException;
        //  747    765    768    772    Ljava/lang/RuntimeException;
        //  785    799    802    806    Ljava/lang/RuntimeException;
        //  808    822    825    829    Ljava/lang/RuntimeException;
        //  819    835    838    842    Ljava/lang/RuntimeException;
        //  842    856    859    863    Ljava/lang/RuntimeException;
        //  865    879    882    886    Ljava/lang/RuntimeException;
        //  888    902    905    909    Ljava/lang/RuntimeException;
        //  899    915    918    922    Ljava/lang/RuntimeException;
        //  909    945    948    952    Ljava/lang/RuntimeException;
        //  952    1020   1023   1027   Ljava/lang/RuntimeException;
        //  955    1035   1038   1042   Ljava/lang/RuntimeException;
        //  1047   1065   1068   1072   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0304:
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
    
    public static void Vulcan_M(final String vulcan_j) {
        HitboxB.Vulcan_j = vulcan_j;
    }
    
    public static String Vulcan_g() {
        return HitboxB.Vulcan_j;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "b/v\u0018\u000b-\n#%x\u0007\u001aq\\`$,").length();
        final String s2 = "rq70vb";
        int char1 = 6;
        Vulcan_M(s2);
        int index = -1;
        Label_0029: {
            break Label_0029;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 18);
                ++index;
                final String s3 = s;
                final int beginIndex = index;
                final char[] charArray = s3.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0198: {
                        if (length2 > 1) {
                            break Label_0198;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 17;
                                case 1 -> 83;
                                case 2 -> 3;
                                case 3 -> 102;
                                case 4 -> 124;
                                case 5 -> 2;
                                default -> 32;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                b2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
