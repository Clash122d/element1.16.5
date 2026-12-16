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
import java.util.function.Consumer;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.List;
import org.bukkit.scheduler.BukkitRunnable;

class Vulcan_QV extends BukkitRunnable
{
    final List Vulcan_B;
    final Vulcan_eR Vulcan_T;
    final int Vulcan_D;
    final AbstractCheck Vulcan_q;
    final Vulcan_er Vulcan_w;
    private static final long a;
    private static final String[] b;
    
    Vulcan_QV(final Vulcan_er vulcan_w, final List vulcan_B, final Vulcan_eR vulcan_T, final int vulcan_D, final AbstractCheck vulcan_q) {
        final long n = Vulcan_QV.a ^ 0xE06E5B0C200L;
        final String vulcan_z = Vulcan_er.Vulcan_z();
        this.Vulcan_w = vulcan_w;
        final String s = vulcan_z;
        this.Vulcan_B = vulcan_B;
        this.Vulcan_T = vulcan_T;
        this.Vulcan_D = vulcan_D;
        this.Vulcan_q = vulcan_q;
        if (s == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public void run() {
        final long n = Vulcan_QV.a ^ 0x40E3DCFE2174L;
        Vulcan_er.Vulcan_z();
        this.Vulcan_B.forEach(this::lambda$run$0);
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_er.Vulcan_t("ceyKMb");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    private void lambda$run$0(final Vulcan_eR p0, final int p1, final AbstractCheck p2, final String p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          47973946081477
        //     6: lxor           
        //     7: lstore          5
        //     9: lload           5
        //    11: dup2           
        //    12: ldc2_w          5066054220216
        //    15: lxor           
        //    16: lstore          7
        //    18: dup2           
        //    19: ldc2_w          44945931600747
        //    22: lxor           
        //    23: lstore          9
        //    25: dup2           
        //    26: ldc2_w          53664545329134
        //    29: lxor           
        //    30: lstore          11
        //    32: dup2           
        //    33: ldc2_w          133735379789892
        //    36: lxor           
        //    37: lstore          13
        //    39: dup2           
        //    40: ldc2_w          63026688992872
        //    43: lxor           
        //    44: lstore          15
        //    46: dup2           
        //    47: ldc2_w          64038951362763
        //    50: lxor           
        //    51: lstore          17
        //    53: dup2           
        //    54: ldc2_w          101384050971187
        //    57: lxor           
        //    58: lstore          19
        //    60: pop2           
        //    61: invokestatic    me/frep/vulcan/spigot/Vulcan_er.Vulcan_z:()Ljava/lang/String;
        //    64: astore          24
        //    66: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    69: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_S:()Z
        //    72: aload           24
        //    74: ifnull          123
        //    77: ifeq            108
        //    80: goto            87
        //    83: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: aload_1        
        //    88: iconst_0       
        //    89: anewarray       Ljava/lang/Object;
        //    92: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //    95: aload           4
        //    97: invokestatic    me/clip/placeholderapi/PlaceholderAPI.setPlaceholders:(Lorg/bukkit/entity/Player;Ljava/lang/String;)Ljava/lang/String;
        //   100: pop            
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: aload           4
        //   110: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   113: astore          25
        //   115: aload           25
        //   117: bipush          9
        //   119: aaload         
        //   120: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   123: aload           24
        //   125: ifnull          155
        //   128: ifne            170
        //   131: goto            138
        //   134: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload           4
        //   140: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   143: iconst_3       
        //   144: aaload         
        //   145: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload           24
        //   157: ifnull          815
        //   160: ifeq            802
        //   163: goto            170
        //   166: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: aload_0        
        //   171: getfield        me/frep/vulcan/spigot/Vulcan_QV.Vulcan_w:Lme/frep/vulcan/spigot/Vulcan_er;
        //   174: aload_1        
        //   175: iconst_0       
        //   176: anewarray       Ljava/lang/Object;
        //   179: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   182: new             Ljava/lang/StringBuilder;
        //   185: dup            
        //   186: invokespecial   java/lang/StringBuilder.<init>:()V
        //   189: aload           4
        //   191: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   194: bipush          25
        //   196: aaload         
        //   197: ldc             ""
        //   199: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   202: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   205: bipush          16
        //   207: aaload         
        //   208: ldc             ""
        //   210: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   213: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   216: bipush          13
        //   218: aaload         
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qJ:Ljava/lang/String;
        //   222: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   225: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   228: bipush          30
        //   230: aaload         
        //   231: aload_1        
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   239: iconst_0       
        //   240: anewarray       Ljava/lang/Object;
        //   243: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_m:([Ljava/lang/Object;)I
        //   246: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   249: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   255: bipush          28
        //   257: aaload         
        //   258: lload           9
        //   260: iconst_1       
        //   261: anewarray       Ljava/lang/Object;
        //   264: dup_x2         
        //   265: dup_x2         
        //   266: pop            
        //   267: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   270: iconst_0       
        //   271: swap           
        //   272: aastore        
        //   273: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //   276: iconst_1       
        //   277: anewarray       Ljava/lang/Object;
        //   280: dup_x2         
        //   281: dup_x2         
        //   282: pop            
        //   283: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   286: iconst_0       
        //   287: swap           
        //   288: aastore        
        //   289: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        //   292: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   295: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   298: bipush          12
        //   300: aaload         
        //   301: aload_1        
        //   302: iconst_0       
        //   303: anewarray       Ljava/lang/Object;
        //   306: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   309: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   314: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   320: bipush          19
        //   322: aaload         
        //   323: aload_1        
        //   324: iconst_0       
        //   325: anewarray       Ljava/lang/Object;
        //   328: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   331: lload           7
        //   333: iconst_2       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x2         
        //   338: dup_x2         
        //   339: pop            
        //   340: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   343: iconst_1       
        //   344: swap           
        //   345: aastore        
        //   346: dup_x1         
        //   347: swap           
        //   348: iconst_0       
        //   349: swap           
        //   350: aastore        
        //   351: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //   354: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   360: bipush          22
        //   362: aaload         
        //   363: aload_1        
        //   364: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   367: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   370: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   373: bipush          21
        //   375: aaload         
        //   376: aload_1        
        //   377: iconst_0       
        //   378: anewarray       Ljava/lang/Object;
        //   381: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   384: iconst_0       
        //   385: anewarray       Ljava/lang/Object;
        //   388: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   391: aload           24
        //   393: ifnull          441
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: ifnonnull       426
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   416: bipush          15
        //   418: aaload         
        //   419: goto            446
        //   422: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: aload_1        
        //   427: iconst_0       
        //   428: anewarray       Ljava/lang/Object;
        //   431: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   434: iconst_0       
        //   435: anewarray       Ljava/lang/Object;
        //   438: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   441: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   446: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   449: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   452: astore          25
        //   454: aload           25
        //   456: bipush          23
        //   458: aaload         
        //   459: iload_2        
        //   460: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   463: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   466: aload           25
        //   468: bipush          27
        //   470: aaload         
        //   471: aload_3        
        //   472: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getCategory:()Ljava/lang/String;
        //   475: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   478: lload           13
        //   480: dup2_x1        
        //   481: pop2           
        //   482: iconst_2       
        //   483: anewarray       Ljava/lang/Object;
        //   486: dup_x1         
        //   487: swap           
        //   488: iconst_1       
        //   489: swap           
        //   490: aastore        
        //   491: dup_x2         
        //   492: dup_x2         
        //   493: pop            
        //   494: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   497: iconst_0       
        //   498: swap           
        //   499: aastore        
        //   500: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   503: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   506: aload           25
        //   508: bipush          32
        //   510: aaload         
        //   511: aload_3        
        //   512: lload           17
        //   514: iconst_1       
        //   515: anewarray       Ljava/lang/Object;
        //   518: dup_x2         
        //   519: dup_x2         
        //   520: pop            
        //   521: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   524: iconst_0       
        //   525: swap           
        //   526: aastore        
        //   527: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   530: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //   535: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   538: aload           25
        //   540: bipush          26
        //   542: aaload         
        //   543: aload_3        
        //   544: lload           17
        //   546: iconst_1       
        //   547: anewarray       Ljava/lang/Object;
        //   550: dup_x2         
        //   551: dup_x2         
        //   552: pop            
        //   553: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   556: iconst_0       
        //   557: swap           
        //   558: aastore        
        //   559: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   562: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //   567: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   570: aload           25
        //   572: bipush          11
        //   574: aaload         
        //   575: aload_3        
        //   576: lload           17
        //   578: iconst_1       
        //   579: anewarray       Ljava/lang/Object;
        //   582: dup_x2         
        //   583: dup_x2         
        //   584: pop            
        //   585: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   588: iconst_0       
        //   589: swap           
        //   590: aastore        
        //   591: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   594: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //   599: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   602: aload           25
        //   604: bipush          33
        //   606: aaload         
        //   607: aload_3        
        //   608: lload           17
        //   610: iconst_1       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x2         
        //   615: dup_x2         
        //   616: pop            
        //   617: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   620: iconst_0       
        //   621: swap           
        //   622: aastore        
        //   623: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   626: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //   631: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //   634: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   637: lload           19
        //   639: dup2_x1        
        //   640: pop2           
        //   641: iconst_2       
        //   642: anewarray       Ljava/lang/Object;
        //   645: dup_x1         
        //   646: swap           
        //   647: iconst_1       
        //   648: swap           
        //   649: aastore        
        //   650: dup_x2         
        //   651: dup_x2         
        //   652: pop            
        //   653: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   662: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   665: aload           25
        //   667: bipush          31
        //   669: aaload         
        //   670: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   673: aload_3        
        //   674: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getDisplayName:()Ljava/lang/String;
        //   677: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   680: aload           25
        //   682: bipush          18
        //   684: aaload         
        //   685: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   688: aload_3        
        //   689: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getDisplayType:()C
        //   692: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   695: aload           25
        //   697: bipush          18
        //   699: aaload         
        //   700: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   703: aload_3        
        //   704: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //   707: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   710: aload           25
        //   712: bipush          18
        //   714: aaload         
        //   715: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   718: aload_1        
        //   719: iconst_0       
        //   720: anewarray       Ljava/lang/Object;
        //   723: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   726: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   731: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   734: aload           25
        //   736: bipush          18
        //   738: aaload         
        //   739: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   742: aload_3        
        //   743: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getMaxVl:()I
        //   746: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   749: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   752: astore          21
        //   754: astore          22
        //   756: astore          23
        //   758: lload           11
        //   760: aload           23
        //   762: aload           22
        //   764: aload           21
        //   766: iconst_4       
        //   767: anewarray       Ljava/lang/Object;
        //   770: dup_x1         
        //   771: swap           
        //   772: iconst_3       
        //   773: swap           
        //   774: aastore        
        //   775: dup_x1         
        //   776: swap           
        //   777: iconst_2       
        //   778: swap           
        //   779: aastore        
        //   780: dup_x1         
        //   781: swap           
        //   782: iconst_1       
        //   783: swap           
        //   784: aastore        
        //   785: dup_x2         
        //   786: dup_x2         
        //   787: pop            
        //   788: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   791: iconst_0       
        //   792: swap           
        //   793: aastore        
        //   794: invokestatic    me/frep/vulcan/spigot/Vulcan_er.Vulcan_N:([Ljava/lang/Object;)V
        //   797: aload           24
        //   799: ifnonnull       1773
        //   802: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   805: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_S:()Z
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: ifeq            1304
        //   818: aload_1        
        //   819: iconst_0       
        //   820: anewarray       Ljava/lang/Object;
        //   823: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   826: aload           4
        //   828: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   831: iconst_2       
        //   832: aaload         
        //   833: aload_1        
        //   834: iconst_0       
        //   835: anewarray       Ljava/lang/Object;
        //   838: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   841: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   846: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   849: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   852: bipush          7
        //   854: aaload         
        //   855: aload_1        
        //   856: iconst_0       
        //   857: anewarray       Ljava/lang/Object;
        //   860: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   863: lload           7
        //   865: iconst_2       
        //   866: anewarray       Ljava/lang/Object;
        //   869: dup_x2         
        //   870: dup_x2         
        //   871: pop            
        //   872: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   875: iconst_1       
        //   876: swap           
        //   877: aastore        
        //   878: dup_x1         
        //   879: swap           
        //   880: iconst_0       
        //   881: swap           
        //   882: aastore        
        //   883: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //   886: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   889: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   892: bipush          14
        //   894: aaload         
        //   895: aload_1        
        //   896: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   899: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   902: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   905: bipush          29
        //   907: aaload         
        //   908: aload_1        
        //   909: iconst_0       
        //   910: anewarray       Ljava/lang/Object;
        //   913: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   916: iconst_0       
        //   917: anewarray       Ljava/lang/Object;
        //   920: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_m:([Ljava/lang/Object;)I
        //   923: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   926: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   929: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   932: iconst_1       
        //   933: aaload         
        //   934: lload           9
        //   936: iconst_1       
        //   937: anewarray       Ljava/lang/Object;
        //   940: dup_x2         
        //   941: dup_x2         
        //   942: pop            
        //   943: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   946: iconst_0       
        //   947: swap           
        //   948: aastore        
        //   949: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //   952: iconst_1       
        //   953: anewarray       Ljava/lang/Object;
        //   956: dup_x2         
        //   957: dup_x2         
        //   958: pop            
        //   959: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   962: iconst_0       
        //   963: swap           
        //   964: aastore        
        //   965: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        //   968: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   971: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   974: bipush          8
        //   976: aaload         
        //   977: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qJ:Ljava/lang/String;
        //   980: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   983: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //   986: iconst_0       
        //   987: aaload         
        //   988: aload_1        
        //   989: iconst_0       
        //   990: anewarray       Ljava/lang/Object;
        //   993: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   996: iconst_0       
        //   997: anewarray       Ljava/lang/Object;
        //  1000: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1003: aload           24
        //  1005: ifnull          1053
        //  1008: goto            1015
        //  1011: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1014: athrow         
        //  1015: ifnonnull       1038
        //  1018: goto            1025
        //  1021: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1024: athrow         
        //  1025: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1028: bipush          6
        //  1030: aaload         
        //  1031: goto            1058
        //  1034: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1037: athrow         
        //  1038: aload_1        
        //  1039: iconst_0       
        //  1040: anewarray       Ljava/lang/Object;
        //  1043: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  1046: iconst_0       
        //  1047: anewarray       Ljava/lang/Object;
        //  1050: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1053: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1058: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1061: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1064: iconst_4       
        //  1065: aaload         
        //  1066: iload_2        
        //  1067: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1070: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1073: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1076: iconst_5       
        //  1077: aaload         
        //  1078: aload_3        
        //  1079: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getCategory:()Ljava/lang/String;
        //  1082: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  1085: lload           13
        //  1087: dup2_x1        
        //  1088: pop2           
        //  1089: iconst_2       
        //  1090: anewarray       Ljava/lang/Object;
        //  1093: dup_x1         
        //  1094: swap           
        //  1095: iconst_1       
        //  1096: swap           
        //  1097: aastore        
        //  1098: dup_x2         
        //  1099: dup_x2         
        //  1100: pop            
        //  1101: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1104: iconst_0       
        //  1105: swap           
        //  1106: aastore        
        //  1107: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //  1110: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1113: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1116: bipush          20
        //  1118: aaload         
        //  1119: aload_3        
        //  1120: lload           17
        //  1122: iconst_1       
        //  1123: anewarray       Ljava/lang/Object;
        //  1126: dup_x2         
        //  1127: dup_x2         
        //  1128: pop            
        //  1129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1132: iconst_0       
        //  1133: swap           
        //  1134: aastore        
        //  1135: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1138: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //  1143: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1146: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1149: bipush          24
        //  1151: aaload         
        //  1152: aload_3        
        //  1153: lload           17
        //  1155: iconst_1       
        //  1156: anewarray       Ljava/lang/Object;
        //  1159: dup_x2         
        //  1160: dup_x2         
        //  1161: pop            
        //  1162: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1165: iconst_0       
        //  1166: swap           
        //  1167: aastore        
        //  1168: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1171: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //  1176: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1179: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1182: bipush          17
        //  1184: aaload         
        //  1185: aload_3        
        //  1186: lload           17
        //  1188: iconst_1       
        //  1189: anewarray       Ljava/lang/Object;
        //  1192: dup_x2         
        //  1193: dup_x2         
        //  1194: pop            
        //  1195: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1198: iconst_0       
        //  1199: swap           
        //  1200: aastore        
        //  1201: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1204: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //  1209: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1212: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1215: bipush          10
        //  1217: aaload         
        //  1218: aload_3        
        //  1219: lload           17
        //  1221: iconst_1       
        //  1222: anewarray       Ljava/lang/Object;
        //  1225: dup_x2         
        //  1226: dup_x2         
        //  1227: pop            
        //  1228: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1231: iconst_0       
        //  1232: swap           
        //  1233: aastore        
        //  1234: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1237: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //  1242: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //  1245: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1248: invokestatic    me/clip/placeholderapi/PlaceholderAPI.setPlaceholders:(Lorg/bukkit/entity/Player;Ljava/lang/String;)Ljava/lang/String;
        //  1251: lload           19
        //  1253: dup2_x1        
        //  1254: pop2           
        //  1255: iconst_2       
        //  1256: anewarray       Ljava/lang/Object;
        //  1259: dup_x1         
        //  1260: swap           
        //  1261: iconst_1       
        //  1262: swap           
        //  1263: aastore        
        //  1264: dup_x2         
        //  1265: dup_x2         
        //  1266: pop            
        //  1267: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1270: iconst_0       
        //  1271: swap           
        //  1272: aastore        
        //  1273: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  1276: lload           15
        //  1278: iconst_2       
        //  1279: anewarray       Ljava/lang/Object;
        //  1282: dup_x2         
        //  1283: dup_x2         
        //  1284: pop            
        //  1285: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1288: iconst_1       
        //  1289: swap           
        //  1290: aastore        
        //  1291: dup_x1         
        //  1292: swap           
        //  1293: iconst_0       
        //  1294: swap           
        //  1295: aastore        
        //  1296: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_v:([Ljava/lang/Object;)V
        //  1299: aload           24
        //  1301: ifnonnull       1773
        //  1304: aload           4
        //  1306: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1309: iconst_2       
        //  1310: aaload         
        //  1311: aload_1        
        //  1312: iconst_0       
        //  1313: anewarray       Ljava/lang/Object;
        //  1316: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1319: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1324: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1327: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1330: bipush          7
        //  1332: aaload         
        //  1333: aload_1        
        //  1334: iconst_0       
        //  1335: anewarray       Ljava/lang/Object;
        //  1338: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1341: lload           7
        //  1343: iconst_2       
        //  1344: anewarray       Ljava/lang/Object;
        //  1347: dup_x2         
        //  1348: dup_x2         
        //  1349: pop            
        //  1350: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1353: iconst_1       
        //  1354: swap           
        //  1355: aastore        
        //  1356: dup_x1         
        //  1357: swap           
        //  1358: iconst_0       
        //  1359: swap           
        //  1360: aastore        
        //  1361: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1364: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1367: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1370: bipush          14
        //  1372: aaload         
        //  1373: aload_1        
        //  1374: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //  1377: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1380: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1383: bipush          8
        //  1385: aaload         
        //  1386: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qJ:Ljava/lang/String;
        //  1389: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1392: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1395: bipush          29
        //  1397: aaload         
        //  1398: aload_1        
        //  1399: iconst_0       
        //  1400: anewarray       Ljava/lang/Object;
        //  1403: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1406: iconst_0       
        //  1407: anewarray       Ljava/lang/Object;
        //  1410: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_m:([Ljava/lang/Object;)I
        //  1413: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1416: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1419: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1422: iconst_1       
        //  1423: aaload         
        //  1424: lload           9
        //  1426: iconst_1       
        //  1427: anewarray       Ljava/lang/Object;
        //  1430: dup_x2         
        //  1431: dup_x2         
        //  1432: pop            
        //  1433: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1436: iconst_0       
        //  1437: swap           
        //  1438: aastore        
        //  1439: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //  1442: iconst_1       
        //  1443: anewarray       Ljava/lang/Object;
        //  1446: dup_x2         
        //  1447: dup_x2         
        //  1448: pop            
        //  1449: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1452: iconst_0       
        //  1453: swap           
        //  1454: aastore        
        //  1455: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        //  1458: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1461: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1464: iconst_0       
        //  1465: aaload         
        //  1466: aload_1        
        //  1467: iconst_0       
        //  1468: anewarray       Ljava/lang/Object;
        //  1471: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  1474: iconst_0       
        //  1475: anewarray       Ljava/lang/Object;
        //  1478: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1481: aload           24
        //  1483: ifnull          1531
        //  1486: goto            1493
        //  1489: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1492: athrow         
        //  1493: ifnonnull       1516
        //  1496: goto            1503
        //  1499: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1502: athrow         
        //  1503: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1506: bipush          6
        //  1508: aaload         
        //  1509: goto            1536
        //  1512: invokestatic    me/frep/vulcan/spigot/Vulcan_QV.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1515: athrow         
        //  1516: aload_1        
        //  1517: iconst_0       
        //  1518: anewarray       Ljava/lang/Object;
        //  1521: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //  1524: iconst_0       
        //  1525: anewarray       Ljava/lang/Object;
        //  1528: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_N:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1531: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //  1536: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1539: getstatic       me/frep/vulcan/spigot/Vulcan_QV.b:[Ljava/lang/String;
        //  1542: astore          25
        //  1544: aload           25
        //  1546: iconst_4       
        //  1547: aaload         
        //  1548: iload_2        
        //  1549: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1552: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1555: aload           25
        //  1557: iconst_5       
        //  1558: aaload         
        //  1559: aload_3        
        //  1560: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getCategory:()Ljava/lang/String;
        //  1563: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //  1566: lload           13
        //  1568: dup2_x1        
        //  1569: pop2           
        //  1570: iconst_2       
        //  1571: anewarray       Ljava/lang/Object;
        //  1574: dup_x1         
        //  1575: swap           
        //  1576: iconst_1       
        //  1577: swap           
        //  1578: aastore        
        //  1579: dup_x2         
        //  1580: dup_x2         
        //  1581: pop            
        //  1582: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1585: iconst_0       
        //  1586: swap           
        //  1587: aastore        
        //  1588: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //  1591: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1594: aload           25
        //  1596: bipush          20
        //  1598: aaload         
        //  1599: aload_3        
        //  1600: lload           17
        //  1602: iconst_1       
        //  1603: anewarray       Ljava/lang/Object;
        //  1606: dup_x2         
        //  1607: dup_x2         
        //  1608: pop            
        //  1609: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1612: iconst_0       
        //  1613: swap           
        //  1614: aastore        
        //  1615: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1618: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //  1623: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1626: aload           25
        //  1628: bipush          24
        //  1630: aaload         
        //  1631: aload_3        
        //  1632: lload           17
        //  1634: iconst_1       
        //  1635: anewarray       Ljava/lang/Object;
        //  1638: dup_x2         
        //  1639: dup_x2         
        //  1640: pop            
        //  1641: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1644: iconst_0       
        //  1645: swap           
        //  1646: aastore        
        //  1647: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1650: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //  1655: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1658: aload           25
        //  1660: bipush          17
        //  1662: aaload         
        //  1663: aload_3        
        //  1664: lload           17
        //  1666: iconst_1       
        //  1667: anewarray       Ljava/lang/Object;
        //  1670: dup_x2         
        //  1671: dup_x2         
        //  1672: pop            
        //  1673: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1676: iconst_0       
        //  1677: swap           
        //  1678: aastore        
        //  1679: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1682: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //  1687: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1690: aload           25
        //  1692: bipush          10
        //  1694: aaload         
        //  1695: aload_3        
        //  1696: lload           17
        //  1698: iconst_1       
        //  1699: anewarray       Ljava/lang/Object;
        //  1702: dup_x2         
        //  1703: dup_x2         
        //  1704: pop            
        //  1705: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1708: iconst_0       
        //  1709: swap           
        //  1710: aastore        
        //  1711: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  1714: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //  1719: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //  1722: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //  1725: lload           19
        //  1727: dup2_x1        
        //  1728: pop2           
        //  1729: iconst_2       
        //  1730: anewarray       Ljava/lang/Object;
        //  1733: dup_x1         
        //  1734: swap           
        //  1735: iconst_1       
        //  1736: swap           
        //  1737: aastore        
        //  1738: dup_x2         
        //  1739: dup_x2         
        //  1740: pop            
        //  1741: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1744: iconst_0       
        //  1745: swap           
        //  1746: aastore        
        //  1747: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //  1750: lload           15
        //  1752: iconst_2       
        //  1753: anewarray       Ljava/lang/Object;
        //  1756: dup_x2         
        //  1757: dup_x2         
        //  1758: pop            
        //  1759: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1762: iconst_1       
        //  1763: swap           
        //  1764: aastore        
        //  1765: dup_x1         
        //  1766: swap           
        //  1767: iconst_0       
        //  1768: swap           
        //  1769: aastore        
        //  1770: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_v:([Ljava/lang/Object;)V
        //  1773: return         
        //    StackMapTable: 00 28 FF 00 53 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 01 07 00 3F 03 50 07 00 3F 03 4E 01 4A 07 00 3F 03 4C 07 00 3F 43 01 4A 07 00 3F 03 F7 00 E4 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 06 07 00 1B 07 00 C7 07 00 92 07 00 3C 07 00 3C 07 00 C7 45 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 05 07 00 1B 07 00 C7 07 00 92 07 00 3C 07 00 3C 48 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 05 07 00 1B 07 00 C7 07 00 92 07 00 3C 07 00 3C FF 00 0E 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 06 07 00 1B 07 00 C7 07 00 92 07 00 3C 07 00 3C 07 00 C7 FF 00 04 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 06 07 00 1B 07 00 C7 07 00 92 07 00 3C 07 00 3C 07 00 3C FB 01 63 48 07 00 3F 43 01 F7 00 C3 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 04 07 00 C7 07 00 3C 07 00 3C 07 00 C7 45 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 03 07 00 C7 07 00 3C 07 00 3C 48 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 03 07 00 C7 07 00 3C 07 00 3C FF 00 0E 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 04 07 00 C7 07 00 3C 07 00 3C 07 00 C7 FF 00 04 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 04 07 00 C7 07 00 3C 07 00 3C 07 00 3C FB 00 F5 F7 00 B8 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 03 07 00 3C 07 00 3C 07 00 C7 45 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 02 07 00 3C 07 00 3C 48 07 00 3F FF 00 03 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 02 07 00 3C 07 00 3C FF 00 0E 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 03 07 00 3C 07 00 3C 07 00 C7 FF 00 04 00 11 07 00 02 07 00 3A 01 07 00 2E 07 00 3C 04 04 04 04 04 04 04 04 00 00 00 07 00 3C 00 03 07 00 3C 07 00 3C 07 00 3C FB 00 EC
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  66     80     83     87     Ljava/lang/RuntimeException;
        //  77     101    104    108    Ljava/lang/RuntimeException;
        //  123    131    134    138    Ljava/lang/RuntimeException;
        //  128    148    151    155    Ljava/lang/RuntimeException;
        //  155    163    166    170    Ljava/lang/RuntimeException;
        //  160    396    399    403    Ljava/lang/RuntimeException;
        //  170    406    409    413    Ljava/lang/RuntimeException;
        //  403    422    422    426    Ljava/lang/RuntimeException;
        //  758    808    811    815    Ljava/lang/RuntimeException;
        //  815    1008   1011   1015   Ljava/lang/RuntimeException;
        //  818    1018   1021   1025   Ljava/lang/RuntimeException;
        //  1015   1034   1034   1038   Ljava/lang/RuntimeException;
        //  1058   1486   1489   1493   Ljava/lang/RuntimeException;
        //  1304   1496   1499   1503   Ljava/lang/RuntimeException;
        //  1493   1512   1512   1516   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0170:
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
        a = Vulcan_a.a(-718047239152002874L, 2414393488331413923L, MethodHandles.lookup().lookupClass()).a(106754857386161L);
        final long n = Vulcan_QV.a ^ 0x14BB440D3F24L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[34];
        int n2 = 0;
        String s;
        int n3 = (s = "C\u00ea\u00df\u00f4\u00df\u001c\u009d\u00d0\u00f6\u00cco\u00cfm\u0015¨\u00c4\bI\u00ca\u0099\u0091\u001c\u00f11\u0098\u0010\u008c\u008c¡\u001e\u001b\u00cc]-jR\u0007¢?<\u00ee\u0010\bpO\u001f¯O½d¹\u0010\u0015\u0003^\u00dc\u000f\u009eN¬\u0004p\u00e9\u0007#WµZ\u0010G\u00d1´Bm¦\u00f1x9°¿\u00e5\u008a?\u0005(\bh[\u00cbR\u0094!\u000b>\u0018^^\u009f !·\u0087Qwº-F\u00f9\u00ca0\u00c9¾²¸\u00ef\u0080`\u0099\u0013\u0010S\u00d6\u00da\u0095!lK³\u00d1kk\u00f3?\u00f0>~\b\u0082\"\u0094[\u00f7N\u00de\u0018\b\u00e7\u0098z HXO\u00dd\bLQ\u00f9Yw\u00c6K?\u0010\u008c\u008c¡\u001e\u001b\u00cc]-jR\u0007¢?<\u00ee\u0010\u0010S\u00d6\u00da\u0095!lK³\u00d1kk\u00f3?\u00f0>~\u0010^^\u009f !·\u0087Q{1--A|G\u00cf\bh[\u00cbR\u0094!\u000b>\bpO\u001f¯O½d¹\bLQ\u00f9Yw\u00c6K?\u0010\u0097T\u00d4-7c\u0081|\u0014aN&!«\u00f1\u00f1\u0018^^\u009f !·\u0087Qwº-F\u00f9\u00ca0\u00c9¾²¸\u00ef\u0080`\u0099\u0013\u0010\u000b\u000eB²\u00c7¹«\u0005>\u009a\u008db\u0096#6e\u0010C\u00ea\u00df\u00f4\u00df\u001c\u009d\u00d0\u00f6\u00cco\u00cfm\u0015¨\u00c4\u0010^^\u009f !·\u0087Q{1--A|G\u00cf\u0010\u0015\u0003^\u00dc\u000f\u009eN¬\u0004p\u00e9\u0007#WµZ\u0010\u001d\u000b\u0001\u00e7\u0099\u00ce? »¤,\u00da\u008f)+\u00c8\b\u0082\"\u0094[\u00f7N\u00de\u0018\u0010\u001d\u000b\u0001\u00e7\u0099\u00ce? »¤,\u00da\u008f)+\u00c8\u0010G\u00d1´Bm¦\u00f1x9°¿\u00e5\u008a?\u0005(\bI\u00ca\u0099\u0091\u001c\u00f11\u0098\b\u008c\u00ef\u0085\u0013\u007f\u0086DQ\b\u008c\u00ef\u0085\u0013\u007f\u0086DQ\u0010\u0097T\u00d4-7c\u0081|\u0014aN&!«\u00f1\u00f1").length();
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
                            n3 = (s = "\u000b\u000eB²\u00c7¹«\u0005>\u009a\u008db\u0096#6e\b\u00e7\u0098z HXO\u00dd").length();
                            n4 = 16;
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
    
    private static RuntimeException a(final RuntimeException ex) {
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
