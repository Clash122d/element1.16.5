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

public final class Vulcan_ex
{
    private static final long a;
    private static final String[] b;
    
    public static void Vulcan_m(final Object[] array) {
        final long n = Vulcan_ex.a ^ (long)array[0];
        Vulcan__j.Vulcan_MP.clear();
        Vulcan__j.Vulcan_rl.clear();
        Vulcan__j.Vulcan_rA.clear();
        Vulcan__j.Vulcan_yt.clear();
        Vulcan__j.Vulcan_C.clear();
        Vulcan__j.Vulcan_iM.clear();
        Vulcan__j.Vulcan_r0.clear();
        Vulcan__j.Vulcan_Mo.clear();
        Vulcan__j.Vulcan_iO.clear();
        Vulcan__j.Vulcan_rF.clear();
        Vulcan__j.Vulcan_q4.clear();
        Vulcan__j.Vulcan_qn.clear();
        Vulcan__j.Vulcan_Ms.clear();
        Vulcan__j.Vulcan_c.clear();
        Vulcan__j.Vulcan_rS.clear();
        Vulcan_sT.Vulcan_j();
        Vulcan__j.Vulcan_yy.clear();
        Vulcan__j.Vulcan_iW.clear();
        Vulcan__j.Vulcan_q7.clear();
        Vulcan__j.Vulcan_h.clear();
        Vulcan__j.Vulcan_M.clear();
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_sT.Vulcan_Y(new String[5]);
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
    }
    
    public static void Vulcan_a(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_ex.a:J
        //    15: lload_1        
        //    16: lxor           
        //    17: lstore_1       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    21: getstatic       me/frep/vulcan/spigot/check/manager/CheckManager.Vulcan_F:[Ljava/lang/Class;
        //    24: astore          4
        //    26: aload           4
        //    28: arraylength    
        //    29: istore          5
        //    31: iconst_0       
        //    32: istore          6
        //    34: astore_3       
        //    35: iload           6
        //    37: iload           5
        //    39: if_icmpge       1888
        //    42: aload           4
        //    44: iload           6
        //    46: aaload         
        //    47: astore          7
        //    49: aload           7
        //    51: ldc             Lme/frep/vulcan/spigot/check/api/CheckInfo;.class
        //    53: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //    56: checkcast       Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //    59: astore          8
        //    61: ldc             ""
        //    63: astore          9
        //    65: aload           7
        //    67: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //    70: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //    73: bipush          19
        //    75: aaload         
        //    76: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    79: aload_3        
        //    80: lload_1        
        //    81: lconst_0       
        //    82: lcmp           
        //    83: iflt            143
        //    86: ifnull          142
        //    89: ifeq            121
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //    98: athrow         
        //    99: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   102: astore          38
        //   104: aload           38
        //   106: bipush          21
        //   108: aaload         
        //   109: lload_1        
        //   110: lconst_0       
        //   111: lcmp           
        //   112: iflt            236
        //   115: astore          9
        //   117: aload_3        
        //   118: ifnonnull       229
        //   121: aload           7
        //   123: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   126: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   129: bipush          14
        //   131: aaload         
        //   132: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   135: goto            142
        //   138: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   141: athrow         
        //   142: aload_3        
        //   143: ifnull          215
        //   146: ifeq            177
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   155: athrow         
        //   156: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   159: astore          38
        //   161: aload           38
        //   163: iconst_3       
        //   164: aaload         
        //   165: lload_1        
        //   166: lconst_0       
        //   167: lcmp           
        //   168: ifle            236
        //   171: astore          9
        //   173: aload_3        
        //   174: ifnonnull       229
        //   177: aload           7
        //   179: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   182: lload_1        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            246
        //   188: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   191: bipush          17
        //   193: aaload         
        //   194: aload_3        
        //   195: ifnull          238
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   204: athrow         
        //   205: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   208: goto            215
        //   211: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //   214: athrow         
        //   215: ifeq            229
        //   218: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   221: astore          38
        //   223: aload           38
        //   225: iconst_5       
        //   226: aaload         
        //   227: astore          9
        //   229: aload           8
        //   231: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //   236: ldc             " "
        //   238: ldc             ""
        //   240: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   243: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   246: astore          10
        //   248: aload           8
        //   250: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //   255: invokestatic    java/lang/Character.toLowerCase:(C)C
        //   258: istore          11
        //   260: new             Ljava/lang/StringBuilder;
        //   263: dup            
        //   264: invokespecial   java/lang/StringBuilder.<init>:()V
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan_ex.b:[Ljava/lang/String;
        //   270: astore          38
        //   272: aload           38
        //   274: bipush          15
        //   276: aaload         
        //   277: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   280: aload           9
        //   282: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   285: ldc             "."
        //   287: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   290: aload           10
        //   292: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   295: ldc             "."
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: iload           11
        //   302: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   305: ldc             "."
        //   307: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   310: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   313: astore          12
        //   315: new             Ljava/lang/StringBuilder;
        //   318: dup            
        //   319: invokespecial   java/lang/StringBuilder.<init>:()V
        //   322: aload           12
        //   324: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   327: aload           38
        //   329: iconst_1       
        //   330: aaload         
        //   331: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   334: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   337: iconst_1       
        //   338: anewarray       Ljava/lang/Object;
        //   341: dup_x1         
        //   342: swap           
        //   343: iconst_0       
        //   344: swap           
        //   345: aastore        
        //   346: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //   349: istore          13
        //   351: new             Ljava/lang/StringBuilder;
        //   354: dup            
        //   355: invokespecial   java/lang/StringBuilder.<init>:()V
        //   358: aload           12
        //   360: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   363: aload           38
        //   365: bipush          28
        //   367: aaload         
        //   368: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   371: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   374: iconst_1       
        //   375: anewarray       Ljava/lang/Object;
        //   378: dup_x1         
        //   379: swap           
        //   380: iconst_0       
        //   381: swap           
        //   382: aastore        
        //   383: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   386: istore          14
        //   388: new             Ljava/lang/StringBuilder;
        //   391: dup            
        //   392: invokespecial   java/lang/StringBuilder.<init>:()V
        //   395: aload           12
        //   397: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   400: aload           38
        //   402: bipush          11
        //   404: aaload         
        //   405: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   408: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   411: iconst_1       
        //   412: anewarray       Ljava/lang/Object;
        //   415: dup_x1         
        //   416: swap           
        //   417: iconst_0       
        //   418: swap           
        //   419: aastore        
        //   420: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   423: istore          15
        //   425: new             Ljava/lang/StringBuilder;
        //   428: dup            
        //   429: invokespecial   java/lang/StringBuilder.<init>:()V
        //   432: aload           12
        //   434: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   437: aload           38
        //   439: iconst_0       
        //   440: aaload         
        //   441: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   444: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   447: iconst_1       
        //   448: anewarray       Ljava/lang/Object;
        //   451: dup_x1         
        //   452: swap           
        //   453: iconst_0       
        //   454: swap           
        //   455: aastore        
        //   456: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   459: istore          16
        //   461: new             Ljava/lang/StringBuilder;
        //   464: dup            
        //   465: invokespecial   java/lang/StringBuilder.<init>:()V
        //   468: aload           12
        //   470: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   473: aload           38
        //   475: bipush          12
        //   477: aaload         
        //   478: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   481: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   484: iconst_1       
        //   485: anewarray       Ljava/lang/Object;
        //   488: dup_x1         
        //   489: swap           
        //   490: iconst_0       
        //   491: swap           
        //   492: aastore        
        //   493: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   496: istore          17
        //   498: new             Ljava/lang/StringBuilder;
        //   501: dup            
        //   502: invokespecial   java/lang/StringBuilder.<init>:()V
        //   505: aload           12
        //   507: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   510: aload           38
        //   512: bipush          7
        //   514: aaload         
        //   515: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   518: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   521: iconst_1       
        //   522: anewarray       Ljava/lang/Object;
        //   525: dup_x1         
        //   526: swap           
        //   527: iconst_0       
        //   528: swap           
        //   529: aastore        
        //   530: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_Q:([Ljava/lang/Object;)D
        //   533: dstore          18
        //   535: new             Ljava/lang/StringBuilder;
        //   538: dup            
        //   539: invokespecial   java/lang/StringBuilder.<init>:()V
        //   542: aload           12
        //   544: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   547: aload           38
        //   549: bipush          8
        //   551: aaload         
        //   552: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   555: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   558: iconst_1       
        //   559: anewarray       Ljava/lang/Object;
        //   562: dup_x1         
        //   563: swap           
        //   564: iconst_0       
        //   565: swap           
        //   566: aastore        
        //   567: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)Ljava/util/List;
        //   570: astore          20
        //   572: new             Ljava/lang/StringBuilder;
        //   575: dup            
        //   576: invokespecial   java/lang/StringBuilder.<init>:()V
        //   579: aload           12
        //   581: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   584: aload           38
        //   586: iconst_4       
        //   587: aaload         
        //   588: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   591: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   594: iconst_1       
        //   595: anewarray       Ljava/lang/Object;
        //   598: dup_x1         
        //   599: swap           
        //   600: iconst_0       
        //   601: swap           
        //   602: aastore        
        //   603: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //   606: istore          21
        //   608: new             Ljava/lang/StringBuilder;
        //   611: dup            
        //   612: invokespecial   java/lang/StringBuilder.<init>:()V
        //   615: aload           12
        //   617: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   620: aload           38
        //   622: bipush          13
        //   624: aaload         
        //   625: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   628: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   631: iconst_1       
        //   632: anewarray       Ljava/lang/Object;
        //   635: dup_x1         
        //   636: swap           
        //   637: iconst_0       
        //   638: swap           
        //   639: aastore        
        //   640: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //   643: istore          22
        //   645: new             Ljava/lang/StringBuilder;
        //   648: dup            
        //   649: invokespecial   java/lang/StringBuilder.<init>:()V
        //   652: aload           12
        //   654: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   657: aload           38
        //   659: bipush          16
        //   661: aaload         
        //   662: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   665: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   668: iconst_1       
        //   669: anewarray       Ljava/lang/Object;
        //   672: dup_x1         
        //   673: swap           
        //   674: iconst_0       
        //   675: swap           
        //   676: aastore        
        //   677: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //   680: istore          23
        //   682: new             Ljava/lang/StringBuilder;
        //   685: dup            
        //   686: invokespecial   java/lang/StringBuilder.<init>:()V
        //   689: aload           12
        //   691: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   694: aload           38
        //   696: iconst_2       
        //   697: aaload         
        //   698: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   701: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   704: iconst_1       
        //   705: anewarray       Ljava/lang/Object;
        //   708: dup_x1         
        //   709: swap           
        //   710: iconst_0       
        //   711: swap           
        //   712: aastore        
        //   713: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   716: istore          24
        //   718: new             Ljava/lang/StringBuilder;
        //   721: dup            
        //   722: invokespecial   java/lang/StringBuilder.<init>:()V
        //   725: aload           12
        //   727: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   730: aload           38
        //   732: bipush          25
        //   734: aaload         
        //   735: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   738: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   741: iconst_1       
        //   742: anewarray       Ljava/lang/Object;
        //   745: dup_x1         
        //   746: swap           
        //   747: iconst_0       
        //   748: swap           
        //   749: aastore        
        //   750: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //   753: istore          25
        //   755: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rl:Ljava/util/Map;
        //   758: aload           7
        //   760: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   763: iload           13
        //   765: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   768: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   773: pop            
        //   774: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rA:Ljava/util/Map;
        //   777: aload           7
        //   779: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   782: iload           14
        //   784: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   787: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   792: pop            
        //   793: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_C:Ljava/util/Map;
        //   796: aload           7
        //   798: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   801: iload           15
        //   803: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   806: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   811: pop            
        //   812: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yt:Ljava/util/Map;
        //   815: aload           7
        //   817: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   820: iload           16
        //   822: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   825: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   830: pop            
        //   831: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qm:Ljava/util/Map;
        //   834: aload           7
        //   836: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   839: iload           17
        //   841: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   844: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   849: pop            
        //   850: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_m:Ljava/util/Map;
        //   853: aload           7
        //   855: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   858: dload           18
        //   860: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   863: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   868: pop            
        //   869: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iM:Ljava/util/Map;
        //   872: aload           7
        //   874: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   877: aload           20
        //   879: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   884: pop            
        //   885: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_r0:Ljava/util/Map;
        //   888: aload           7
        //   890: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   893: iload           21
        //   895: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   898: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   903: pop            
        //   904: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mo:Ljava/util/Map;
        //   907: aload           7
        //   909: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   912: iload           22
        //   914: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   917: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   922: pop            
        //   923: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iO:Ljava/util/Map;
        //   926: aload           7
        //   928: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   931: iload           23
        //   933: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   936: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   941: pop            
        //   942: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_h:Ljava/util/Map;
        //   945: aload           7
        //   947: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   950: iload           24
        //   952: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   955: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   960: pop            
        //   961: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M:Ljava/util/Map;
        //   964: aload           7
        //   966: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   969: iload           25
        //   971: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   974: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   979: pop            
        //   980: new             Ljava/lang/StringBuilder;
        //   983: dup            
        //   984: invokespecial   java/lang/StringBuilder.<init>:()V
        //   987: aload           12
        //   989: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   992: aload           38
        //   994: bipush          23
        //   996: aaload         
        //   997: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1000: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1003: iconst_1       
        //  1004: anewarray       Ljava/lang/Object;
        //  1007: dup_x1         
        //  1008: swap           
        //  1009: iconst_0       
        //  1010: swap           
        //  1011: aastore        
        //  1012: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //  1015: istore          26
        //  1017: new             Ljava/lang/StringBuilder;
        //  1020: dup            
        //  1021: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1024: aload           12
        //  1026: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1029: aload           38
        //  1031: bipush          18
        //  1033: aaload         
        //  1034: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1037: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1040: iconst_1       
        //  1041: anewarray       Ljava/lang/Object;
        //  1044: dup_x1         
        //  1045: swap           
        //  1046: iconst_0       
        //  1047: swap           
        //  1048: aastore        
        //  1049: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_Q:([Ljava/lang/Object;)D
        //  1052: dstore          27
        //  1054: new             Ljava/lang/StringBuilder;
        //  1057: dup            
        //  1058: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1061: aload           12
        //  1063: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1066: aload           38
        //  1068: bipush          26
        //  1070: aaload         
        //  1071: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1074: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1077: iconst_1       
        //  1078: anewarray       Ljava/lang/Object;
        //  1081: dup_x1         
        //  1082: swap           
        //  1083: iconst_0       
        //  1084: swap           
        //  1085: aastore        
        //  1086: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_Q:([Ljava/lang/Object;)D
        //  1089: dstore          29
        //  1091: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rF:Ljava/util/Map;
        //  1094: aload           7
        //  1096: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1099: iload           26
        //  1101: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1104: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1109: pop            
        //  1110: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qn:Ljava/util/Map;
        //  1113: aload           7
        //  1115: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1118: dload           27
        //  1120: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1123: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1128: pop            
        //  1129: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q4:Ljava/util/Map;
        //  1132: aload           7
        //  1134: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1137: dload           29
        //  1139: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1142: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1147: pop            
        //  1148: new             Ljava/lang/StringBuilder;
        //  1151: dup            
        //  1152: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1155: aload           12
        //  1157: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1160: aload           38
        //  1162: bipush          10
        //  1164: aaload         
        //  1165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1168: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1171: iconst_1       
        //  1172: anewarray       Ljava/lang/Object;
        //  1175: dup_x1         
        //  1176: swap           
        //  1177: iconst_0       
        //  1178: swap           
        //  1179: aastore        
        //  1180: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //  1183: istore          31
        //  1185: new             Ljava/lang/StringBuilder;
        //  1188: dup            
        //  1189: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1192: aload           12
        //  1194: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1197: aload           38
        //  1199: bipush          6
        //  1201: aaload         
        //  1202: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1205: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1208: iconst_1       
        //  1209: anewarray       Ljava/lang/Object;
        //  1212: dup_x1         
        //  1213: swap           
        //  1214: iconst_0       
        //  1215: swap           
        //  1216: aastore        
        //  1217: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //  1220: istore          32
        //  1222: new             Ljava/lang/StringBuilder;
        //  1225: dup            
        //  1226: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1229: aload           12
        //  1231: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1234: aload           38
        //  1236: bipush          27
        //  1238: aaload         
        //  1239: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1242: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1245: iconst_1       
        //  1246: anewarray       Ljava/lang/Object;
        //  1249: dup_x1         
        //  1250: swap           
        //  1251: iconst_0       
        //  1252: swap           
        //  1253: aastore        
        //  1254: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //  1257: istore          33
        //  1259: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Ms:Ljava/util/Map;
        //  1262: aload           7
        //  1264: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1267: iload           31
        //  1269: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1272: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1277: pop            
        //  1278: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_c:Ljava/util/Map;
        //  1281: aload           7
        //  1283: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1286: iload           32
        //  1288: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1291: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1296: pop            
        //  1297: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rS:Ljava/util/Map;
        //  1300: aload           7
        //  1302: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1305: iload           33
        //  1307: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1310: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1315: pop            
        //  1316: new             Ljava/lang/StringBuilder;
        //  1319: dup            
        //  1320: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1323: aload           12
        //  1325: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1328: aload           38
        //  1330: bipush          20
        //  1332: aaload         
        //  1333: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1336: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1339: iconst_1       
        //  1340: anewarray       Ljava/lang/Object;
        //  1343: dup_x1         
        //  1344: swap           
        //  1345: iconst_0       
        //  1346: swap           
        //  1347: aastore        
        //  1348: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_v:([Ljava/lang/Object;)Z
        //  1351: istore          34
        //  1353: new             Ljava/lang/StringBuilder;
        //  1356: dup            
        //  1357: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1360: aload           12
        //  1362: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1365: aload           38
        //  1367: bipush          9
        //  1369: aaload         
        //  1370: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1373: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1376: iconst_1       
        //  1377: anewarray       Ljava/lang/Object;
        //  1380: dup_x1         
        //  1381: swap           
        //  1382: iconst_0       
        //  1383: swap           
        //  1384: aastore        
        //  1385: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //  1388: istore          35
        //  1390: new             Ljava/lang/StringBuilder;
        //  1393: dup            
        //  1394: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1397: aload           12
        //  1399: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1402: aload           38
        //  1404: bipush          24
        //  1406: aaload         
        //  1407: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1410: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1413: iconst_1       
        //  1414: anewarray       Ljava/lang/Object;
        //  1417: dup_x1         
        //  1418: swap           
        //  1419: iconst_0       
        //  1420: swap           
        //  1421: aastore        
        //  1422: invokestatic    me/frep/vulcan/spigot/Vulcan__j.Vulcan_s:([Ljava/lang/Object;)I
        //  1425: istore          36
        //  1427: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yy:Ljava/util/Map;
        //  1430: aload           7
        //  1432: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1435: iload           34
        //  1437: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1440: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1445: pop            
        //  1446: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iW:Ljava/util/Map;
        //  1449: aload           7
        //  1451: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1454: iload           35
        //  1456: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1459: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1464: pop            
        //  1465: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q7:Ljava/util/Map;
        //  1468: aload           7
        //  1470: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1473: iload           36
        //  1475: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1478: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1483: pop            
        //  1484: aload_3        
        //  1485: lload_1        
        //  1486: lconst_0       
        //  1487: lcmp           
        //  1488: ifle            1885
        //  1491: ifnull          1884
        //  1494: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //  1497: ifeq            1881
        //  1500: goto            1507
        //  1503: invokestatic    me/frep/vulcan/spigot/Vulcan_ex.a:(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;
        //  1506: athrow         
        //  1507: new             Lme/frep/vulcan/spigot/check/data/CheckData;
        //  1510: dup            
        //  1511: aload           7
        //  1513: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1516: invokespecial   me/frep/vulcan/spigot/check/data/CheckData.<init>:(Ljava/lang/String;)V
        //  1519: astore          37
        //  1521: aload           37
        //  1523: iload           13
        //  1525: iconst_1       
        //  1526: anewarray       Ljava/lang/Object;
        //  1529: dup_x1         
        //  1530: swap           
        //  1531: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1534: iconst_0       
        //  1535: swap           
        //  1536: aastore        
        //  1537: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan__:([Ljava/lang/Object;)V
        //  1540: aload           37
        //  1542: iload           21
        //  1544: iconst_1       
        //  1545: anewarray       Ljava/lang/Object;
        //  1548: dup_x1         
        //  1549: swap           
        //  1550: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1553: iconst_0       
        //  1554: swap           
        //  1555: aastore        
        //  1556: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_H:([Ljava/lang/Object;)V
        //  1559: aload           37
        //  1561: iload           22
        //  1563: iconst_1       
        //  1564: anewarray       Ljava/lang/Object;
        //  1567: dup_x1         
        //  1568: swap           
        //  1569: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1572: iconst_0       
        //  1573: swap           
        //  1574: aastore        
        //  1575: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_o:([Ljava/lang/Object;)V
        //  1578: aload           37
        //  1580: iload           31
        //  1582: iconst_1       
        //  1583: anewarray       Ljava/lang/Object;
        //  1586: dup_x1         
        //  1587: swap           
        //  1588: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1591: iconst_0       
        //  1592: swap           
        //  1593: aastore        
        //  1594: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_v:([Ljava/lang/Object;)V
        //  1597: aload           37
        //  1599: iload           34
        //  1601: iconst_1       
        //  1602: anewarray       Ljava/lang/Object;
        //  1605: dup_x1         
        //  1606: swap           
        //  1607: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1610: iconst_0       
        //  1611: swap           
        //  1612: aastore        
        //  1613: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_q:([Ljava/lang/Object;)V
        //  1616: aload           37
        //  1618: iload           14
        //  1620: iconst_1       
        //  1621: anewarray       Ljava/lang/Object;
        //  1624: dup_x1         
        //  1625: swap           
        //  1626: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1629: iconst_0       
        //  1630: swap           
        //  1631: aastore        
        //  1632: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_P:([Ljava/lang/Object;)V
        //  1635: aload           37
        //  1637: iload           16
        //  1639: iconst_1       
        //  1640: anewarray       Ljava/lang/Object;
        //  1643: dup_x1         
        //  1644: swap           
        //  1645: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1648: iconst_0       
        //  1649: swap           
        //  1650: aastore        
        //  1651: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_M:([Ljava/lang/Object;)V
        //  1654: aload           37
        //  1656: iload           15
        //  1658: iconst_1       
        //  1659: anewarray       Ljava/lang/Object;
        //  1662: dup_x1         
        //  1663: swap           
        //  1664: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1667: iconst_0       
        //  1668: swap           
        //  1669: aastore        
        //  1670: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_d:([Ljava/lang/Object;)V
        //  1673: aload           37
        //  1675: iload           17
        //  1677: iconst_1       
        //  1678: anewarray       Ljava/lang/Object;
        //  1681: dup_x1         
        //  1682: swap           
        //  1683: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1686: iconst_0       
        //  1687: swap           
        //  1688: aastore        
        //  1689: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_S:([Ljava/lang/Object;)V
        //  1692: aload           37
        //  1694: iload           36
        //  1696: iconst_1       
        //  1697: anewarray       Ljava/lang/Object;
        //  1700: dup_x1         
        //  1701: swap           
        //  1702: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1705: iconst_0       
        //  1706: swap           
        //  1707: aastore        
        //  1708: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_F:([Ljava/lang/Object;)V
        //  1711: aload           37
        //  1713: iload           35
        //  1715: iconst_1       
        //  1716: anewarray       Ljava/lang/Object;
        //  1719: dup_x1         
        //  1720: swap           
        //  1721: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1724: iconst_0       
        //  1725: swap           
        //  1726: aastore        
        //  1727: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_O:([Ljava/lang/Object;)V
        //  1730: aload           37
        //  1732: iload           32
        //  1734: iconst_1       
        //  1735: anewarray       Ljava/lang/Object;
        //  1738: dup_x1         
        //  1739: swap           
        //  1740: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1743: iconst_0       
        //  1744: swap           
        //  1745: aastore        
        //  1746: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_u:([Ljava/lang/Object;)V
        //  1749: aload           37
        //  1751: iload           33
        //  1753: iconst_1       
        //  1754: anewarray       Ljava/lang/Object;
        //  1757: dup_x1         
        //  1758: swap           
        //  1759: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1762: iconst_0       
        //  1763: swap           
        //  1764: aastore        
        //  1765: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_A:([Ljava/lang/Object;)V
        //  1768: aload           37
        //  1770: dload           18
        //  1772: iconst_1       
        //  1773: anewarray       Ljava/lang/Object;
        //  1776: dup_x2         
        //  1777: dup_x2         
        //  1778: pop            
        //  1779: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1782: iconst_0       
        //  1783: swap           
        //  1784: aastore        
        //  1785: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_I:([Ljava/lang/Object;)V
        //  1788: aload           37
        //  1790: iload           26
        //  1792: i2d            
        //  1793: iconst_1       
        //  1794: anewarray       Ljava/lang/Object;
        //  1797: dup_x2         
        //  1798: dup_x2         
        //  1799: pop            
        //  1800: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1803: iconst_0       
        //  1804: swap           
        //  1805: aastore        
        //  1806: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_r:([Ljava/lang/Object;)V
        //  1809: aload           37
        //  1811: dload           29
        //  1813: iconst_1       
        //  1814: anewarray       Ljava/lang/Object;
        //  1817: dup_x2         
        //  1818: dup_x2         
        //  1819: pop            
        //  1820: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1823: iconst_0       
        //  1824: swap           
        //  1825: aastore        
        //  1826: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_L:([Ljava/lang/Object;)V
        //  1829: aload           37
        //  1831: dload           27
        //  1833: iconst_1       
        //  1834: anewarray       Ljava/lang/Object;
        //  1837: dup_x2         
        //  1838: dup_x2         
        //  1839: pop            
        //  1840: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //  1843: iconst_0       
        //  1844: swap           
        //  1845: aastore        
        //  1846: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_l:([Ljava/lang/Object;)V
        //  1849: aload           37
        //  1851: aload           20
        //  1853: iconst_1       
        //  1854: anewarray       Ljava/lang/Object;
        //  1857: dup_x1         
        //  1858: swap           
        //  1859: iconst_0       
        //  1860: swap           
        //  1861: aastore        
        //  1862: invokevirtual   me/frep/vulcan/spigot/check/data/CheckData.Vulcan_T:([Ljava/lang/Object;)V
        //  1865: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MP:Ljava/util/Map;
        //  1868: aload           7
        //  1870: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //  1873: aload           37
        //  1875: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1880: pop            
        //  1881: iinc            6, 1
        //  1884: aload_3        
        //  1885: ifnonnull       35
        //  1888: return         
        //    StackMapTable: 00 18 FF 00 23 00 06 07 00 6E 04 07 00 6F 07 00 7A 01 01 00 00 FF 00 3B 00 09 07 00 6E 04 07 00 6F 07 00 7A 01 01 07 00 7E 07 00 7C 07 00 68 00 01 07 00 0D 03 15 50 07 00 0D 43 01 FF 00 00 00 09 07 00 6E 04 07 00 6F 07 00 7A 01 01 07 00 7E 07 00 7C 07 00 68 00 02 01 07 00 6F 48 07 00 0D 03 14 57 07 00 0D FF 00 03 00 09 07 00 6E 04 07 00 6F 07 00 7A 01 01 07 00 7E 07 00 7C 07 00 68 00 02 07 00 68 07 00 68 45 07 00 0D 43 01 0D 46 07 00 68 FF 00 01 00 09 07 00 6E 04 07 00 6F 07 00 7A 01 01 07 00 7E 07 00 7C 07 00 68 00 02 07 00 68 07 00 68 47 07 00 68 FF 04 E8 00 23 07 00 6E 04 07 00 6F 07 00 7A 01 01 07 00 7E 07 00 7C 07 00 68 07 00 68 01 07 00 68 01 01 01 01 01 03 07 00 E5 01 01 01 01 01 01 03 03 01 01 01 01 01 01 00 07 00 6F 00 01 07 00 0D 03 FB 01 75 02 40 07 00 6F FF 00 02 00 06 07 00 6E 04 07 00 6F 07 00 7A 01 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  65     92     95     99     Ljava/lang/UnsupportedOperationException;
        //  117    135    138    142    Ljava/lang/UnsupportedOperationException;
        //  142    149    152    156    Ljava/lang/UnsupportedOperationException;
        //  173    198    201    205    Ljava/lang/UnsupportedOperationException;
        //  177    208    211    215    Ljava/lang/UnsupportedOperationException;
        //  1427   1500   1503   1507   Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0177:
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
    
    private Vulcan_ex() {
        throw new UnsupportedOperationException(Vulcan_ex.b[22]);
    }
    
    static {
        a = Vulcan_a.a(-1161377388462333574L, -6259642987392008926L, MethodHandles.lookup().lookupClass()).a(102101035027713L);
        final long n = Vulcan_ex.a ^ 0x61910A4F0A87L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[29];
        int n2 = 0;
        String s;
        int n3 = (s = "1\u008cA\u00e2\u00f4¤\u00de\u00e6\u008f3\u00ed¼¼8 ~\bL·\u0085!\r¹\u00dd \u0018\u0090\"\u00e4\u00d1\u00e2m\u00f4\u00d0±vzL\u00ef\u0017p¢T¡z\u00caE\u00f0\fP\u0010<\u00dd\u0090\u00d8\u0017\u0088\u00cf~\u0092©\u00c5(*\u00c7a\u00c4\u0010\u0015g\u00ef\u009er'\u00c2\u00ad\tny4\u00c3\u00d8C\u00cb\b+]\u009e\u00cd\t\u00e7i\u00de(\u00db\u00d3»\u00e5\u0016\u00d9\u00d8iO¿4¯r\u00c5»\u00ad\u0098<§\u00cc\u00de\u000b$(JY\u0086\u00edNK`h\u009e\u0098{stH\u00e3¥\u0010\u0014»\u00fdO\u0095Cx\u009d¶7\\\u00f3,%¬\u00f0\u0018\u001a\u00917u\u008e@\b\u00c7¨\u0019(6D2\u0006\u0006\"\u0088\\¼\u00c6 \u0084\u00110\t\u009b\u00e8\u00e7\u00c1\u00d8!©¸wy\u00f0!k«\u0080\u00cf¬R\u0004\u00f4\u0091\u00ce\u0080Q\t>F\u00fb2\u00de¿\u0092¨gWP4µAS¸\u001b\b\u009a\u00e1³\"\u0018\u00db\u00d3»\u00e5\u0016\u00d9\u00d8i\u00cd¼-5\u0088\u00caE\u008b\u000e\u00d6)J\u0014\u0003\u0085\u0019\u0018,\u0095a\u00cffdz¼\u008eb#\u00f7\u00e2#J\u008a\u00d1)\u00e6d\u0004\u0090\u0093u\u00101¡ Hº\u0087\u00e1\u00152\u001a4\u0089\u0088\u00d54\u0087\u0018\u001fa'\u0090>\u0011\u009e¨<\u0099²ºX\u0002A²\u009cOz(¿y\u00ca\u009a\u0010<\u00dd\u0090\u00d8\u0017\u0088\u00cf~\u0092©\u00c5(*\u00c7a\u00c4\b.}\u0019\u00eaS\u0013X>\b6\u00f3\u0084}!\u00f2+\u00ee\b+]\u009e\u00cd\t\u00e7i\u00de\u0010Bt]\u0090\u0014\u0013¼-3»\u001d\u0099\u0097\u00c6\u00cfA\b<\u0086Gd\u009d\u00ff\u008b\u0099\u0018\t\u009b\u00e8\u00e7\u00c1\u00d8!©¸wy\u00f0!k«\u0080v|\u0095U\u00c1NW-\b<\u0086Gd\u009d\u00ff\u008b\u00998B·\u008c\u00f2\u00c4\u00d5\u00f9I\u0018\u00caH\"\u00e79*\u0099¥\u0015!w\u00c9l\u0086\u0083«\u000f\u007f¤Vk\u00f7\u00c9\u00e3\u00f9Mc5\u0084\u009e\u00ff\u00da\u009c+\u00cc}j\u009f\u00d8\u00f7XdxIYµ\u00f3\u0010Bt]\u0090\u0014\u0013¼-\u0083BK\u00f1*i²\u00e8 \t\u009b\u00e8\u00e7\u00c1\u00d8!©¸wy\u00f0!k«\u0080\u000f\u0094E\u00c8\u00d4ZK\u0096\u00fcGh\u0091\u00c45Zz\u0018¾\u00fe.\u00d3*\u0005l\u00e3\u0018V\u0002\u00c0EI\u00c3\u00c5\u0090\u0096\u0080¿\u00ff\u001b\u00d6k\u0010'\u0016:\u009da\u00c8\u00e5o\f\u009b¡Oo¼³¹").length();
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
                            n3 = (s = "\u00db\u00d3»\u00e5\u0016\u00d9\u00d8iCa1\u0004\u0012Xµ¹\u00e9¦\u00f3\u001e\u009b \u00d9&?\u00e3qx_T\u00df\u008e\u0010\u00fe°s\u0097\u00f5\u001f\u0012v\u0087\u009f¥P±8\u0000°").length();
                            n4 = 32;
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
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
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
