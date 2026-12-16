// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'M', complexType = "Post BlockPlace", description = "Post BlockPlace packets.")
public class BadPacketsM extends AbstractCheck
{
    private long Vulcan_T;
    private boolean Vulcan_l;
    private static final long b;
    private static final String[] d;
    
    public BadPacketsM(final Vulcan_eR vulcan_eR) {
        final long n = BadPacketsM.b ^ 0x4B4E7C927274L;
        super(vulcan_eR);
        BadPacketsZ.Vulcan_m();
        this.Vulcan_T = 0L;
        try {
            this.Vulcan_l = false;
            if (AbstractCheck.Vulcan_K() != 0) {
                BadPacketsZ.Vulcan_T("fOIpSb");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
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
        //    22: ldc2_w          121101361525539
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          38415638806639
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          99927444616179
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnonnull       663
        //    87: ifeq            636
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: invokestatic    java/lang/System.currentTimeMillis:()J
        //   100: aload_0        
        //   101: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_T:J
        //   104: lsub           
        //   105: lstore          16
        //   107: aload_0        
        //   108: iconst_5       
        //   109: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   112: dup            
        //   113: iconst_0       
        //   114: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   117: aastore        
        //   118: dup            
        //   119: iconst_1       
        //   120: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   123: aastore        
        //   124: dup            
        //   125: iconst_2       
        //   126: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   129: aastore        
        //   130: dup            
        //   131: iconst_3       
        //   132: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   135: aastore        
        //   136: dup            
        //   137: iconst_4       
        //   138: getstatic       me/frep/vulcan/spigot/Vulcan_D.EMPTIED_BUCKET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   141: aastore        
        //   142: lload           11
        //   144: iconst_2       
        //   145: anewarray       Ljava/lang/Object;
        //   148: dup_x2         
        //   149: dup_x2         
        //   150: pop            
        //   151: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   154: iconst_1       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_0       
        //   160: swap           
        //   161: aastore        
        //   162: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_H:([Ljava/lang/Object;)Z
        //   165: istore          18
        //   167: aload_0        
        //   168: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_te:([Ljava/lang/Object;)I
        //   185: aload           15
        //   187: ifnonnull       347
        //   190: bipush          50
        //   192: if_icmplt       346
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: aload_0        
        //   203: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   206: iconst_0       
        //   207: anewarray       Ljava/lang/Object;
        //   210: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   213: invokeinterface org/bukkit/entity/Player.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //   218: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   221: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   224: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.d:[Ljava/lang/String;
        //   227: iconst_0       
        //   228: aaload         
        //   229: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   232: aload           15
        //   234: ifnonnull       347
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: ifne            346
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: iconst_0       
        //   255: anewarray       Ljava/lang/Object;
        //   258: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   261: aload           15
        //   263: lload_2        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: iflt            333
        //   269: ifnonnull       331
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: ifeq            350
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   288: athrow         
        //   289: aload_0        
        //   290: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   300: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   305: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //   310: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   313: invokevirtual   org/bukkit/Material.toString:()Ljava/lang/String;
        //   316: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.d:[Ljava/lang/String;
        //   319: iconst_2       
        //   320: aaload         
        //   321: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: aload           15
        //   333: ifnonnull       347
        //   336: ifeq            350
        //   339: goto            346
        //   342: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: iconst_1       
        //   347: goto            351
        //   350: iconst_0       
        //   351: istore          19
        //   353: aload_0        
        //   354: lload_2        
        //   355: lconst_0       
        //   356: lcmp           
        //   357: iflt            625
        //   360: aload           15
        //   362: ifnonnull       625
        //   365: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_l:Z
        //   368: ifeq            624
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: iload           18
        //   380: aload           15
        //   382: lload_2        
        //   383: lconst_0       
        //   384: lcmp           
        //   385: iflt            412
        //   388: ifnonnull       410
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: ifne            624
        //   401: goto            408
        //   404: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: iload           19
        //   410: aload           15
        //   412: lload_2        
        //   413: lconst_0       
        //   414: lcmp           
        //   415: iflt            446
        //   418: ifnonnull       444
        //   421: ifne            624
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: lload           16
        //   433: ldc2_w          40
        //   436: lcmp           
        //   437: goto            444
        //   440: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   443: athrow         
        //   444: aload           15
        //   446: lload_2        
        //   447: lconst_0       
        //   448: lcmp           
        //   449: iflt            486
        //   452: ifnonnull       478
        //   455: ifle            604
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: lload           16
        //   467: ldc2_w          100
        //   470: lcmp           
        //   471: goto            478
        //   474: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   477: athrow         
        //   478: lload_2        
        //   479: lconst_0       
        //   480: lcmp           
        //   481: iflt            542
        //   484: aload           15
        //   486: ifnonnull       542
        //   489: ifge            604
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   498: athrow         
        //   499: aload_0        
        //   500: aload           15
        //   502: ifnonnull       620
        //   505: goto            512
        //   508: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   511: athrow         
        //   512: lload           13
        //   514: iconst_1       
        //   515: anewarray       Ljava/lang/Object;
        //   518: dup_x2         
        //   519: dup_x2         
        //   520: pop            
        //   521: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   524: iconst_0       
        //   525: swap           
        //   526: aastore        
        //   527: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_p:([Ljava/lang/Object;)D
        //   530: aload_0        
        //   531: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_A:D
        //   534: dcmpl          
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: ifle            619
        //   545: aload_0        
        //   546: new             Ljava/lang/StringBuilder;
        //   549: dup            
        //   550: invokespecial   java/lang/StringBuilder.<init>:()V
        //   553: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.d:[Ljava/lang/String;
        //   556: iconst_1       
        //   557: aaload         
        //   558: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   561: lload           16
        //   563: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   566: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   569: lload           9
        //   571: iconst_2       
        //   572: anewarray       Ljava/lang/Object;
        //   575: dup_x2         
        //   576: dup_x2         
        //   577: pop            
        //   578: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   581: iconst_1       
        //   582: swap           
        //   583: aastore        
        //   584: dup_x1         
        //   585: swap           
        //   586: iconst_0       
        //   587: swap           
        //   588: aastore        
        //   589: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_s:([Ljava/lang/Object;)V
        //   592: aload           15
        //   594: ifnull          619
        //   597: goto            604
        //   600: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   603: athrow         
        //   604: aload_0        
        //   605: iconst_0       
        //   606: anewarray       Ljava/lang/Object;
        //   609: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_f:([Ljava/lang/Object;)V
        //   612: goto            619
        //   615: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   618: athrow         
        //   619: aload_0        
        //   620: iconst_0       
        //   621: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_l:Z
        //   624: aload_0        
        //   625: invokestatic    java/lang/System.currentTimeMillis:()J
        //   628: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_T:J
        //   631: aload           15
        //   633: ifnull          703
        //   636: aload           4
        //   638: lload           5
        //   640: iconst_1       
        //   641: anewarray       Ljava/lang/Object;
        //   644: dup_x2         
        //   645: dup_x2         
        //   646: pop            
        //   647: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   650: iconst_0       
        //   651: swap           
        //   652: aastore        
        //   653: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_x:([Ljava/lang/Object;)Z
        //   656: goto            663
        //   659: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   662: athrow         
        //   663: ifeq            703
        //   666: invokestatic    java/lang/System.currentTimeMillis:()J
        //   669: aload_0        
        //   670: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_T:J
        //   673: lsub           
        //   674: lstore          16
        //   676: lload_2        
        //   677: lconst_0       
        //   678: lcmp           
        //   679: iflt            696
        //   682: lload           16
        //   684: ldc2_w          5
        //   687: lcmp           
        //   688: ifge            703
        //   691: aload_0        
        //   692: iconst_1       
        //   693: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.Vulcan_l:Z
        //   696: goto            703
        //   699: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   702: athrow         
        //   703: return         
        //    StackMapTable: 00 39 FF 00 5D 00 0A 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 00 01 07 00 19 03 FF 00 64 00 0C 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 00 01 07 00 19 03 65 07 00 19 43 01 45 07 00 19 03 54 07 00 19 43 01 45 07 00 19 03 65 07 00 19 43 01 FF 00 01 00 0C 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 00 02 01 07 00 36 48 07 00 19 03 40 01 02 40 01 FF 00 16 00 0D 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 01 00 01 07 00 19 03 4F 07 00 19 43 01 45 07 00 19 03 41 01 FF 00 01 00 0D 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 01 00 02 01 07 00 36 4E 07 00 19 03 48 07 00 19 43 01 FF 00 01 00 0D 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 01 00 02 01 07 00 36 4E 07 00 19 03 48 07 00 19 43 01 FF 00 07 00 0D 07 00 02 07 00 5A 04 07 00 44 04 04 04 04 04 07 00 36 04 01 01 00 02 01 07 00 36 48 07 00 19 03 48 07 00 19 43 07 00 02 59 07 00 19 43 01 79 07 00 19 03 4A 07 00 19 03 40 07 00 02 03 40 07 00 02 F8 00 0A 56 07 00 19 43 01 FC 00 20 04 42 07 00 19 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  167    195    198    202    Ljava/lang/RuntimeException;
        //  190    237    240    244    Ljava/lang/RuntimeException;
        //  202    247    250    254    Ljava/lang/RuntimeException;
        //  244    272    275    279    Ljava/lang/RuntimeException;
        //  254    282    285    289    Ljava/lang/RuntimeException;
        //  279    324    327    331    Ljava/lang/RuntimeException;
        //  331    339    342    346    Ljava/lang/RuntimeException;
        //  353    371    374    378    Ljava/lang/RuntimeException;
        //  365    391    394    398    Ljava/lang/RuntimeException;
        //  378    401    404    408    Ljava/lang/RuntimeException;
        //  410    424    427    431    Ljava/lang/RuntimeException;
        //  421    437    440    444    Ljava/lang/RuntimeException;
        //  444    458    461    465    Ljava/lang/RuntimeException;
        //  455    471    474    478    Ljava/lang/RuntimeException;
        //  478    492    495    499    Ljava/lang/RuntimeException;
        //  489    505    508    512    Ljava/lang/RuntimeException;
        //  499    535    538    542    Ljava/lang/RuntimeException;
        //  542    597    600    604    Ljava/lang/RuntimeException;
        //  545    612    615    619    Ljava/lang/RuntimeException;
        //  625    656    659    663    Ljava/lang/RuntimeException;
        //  676    696    699    703    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0202:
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
        b = Vulcan_a.a(8317018471603270098L, 3621517044521744293L, MethodHandles.lookup().lookupClass()).a(129453665120545L);
        final long n = BadPacketsM.b ^ 0x727CC1C599DFL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[3];
        int n2 = 0;
        final String s;
        final int length = (s = "Y\u001f]\u00cb!\u0007\u00831\b~\u00c6\u0019\u0015}\u00db\u00edJ\bY\u001f]\u00cb!\u0007\u00831").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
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
