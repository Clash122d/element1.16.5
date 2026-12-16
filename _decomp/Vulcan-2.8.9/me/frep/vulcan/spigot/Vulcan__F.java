// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.ArrayList;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.List;

public final class Vulcan__F
{
    public static List Vulcan_a;
    private static final long a;
    private static final String[] b;
    
    public static final String Vulcan_J(final Object[] p0) {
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
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan__F.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    28: astore          4
        //    30: aload_3        
        //    31: aload           4
        //    33: ifnull          80
        //    36: ifnull          72
        //    39: goto            46
        //    42: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    45: athrow         
        //    46: aload_3        
        //    47: aload           4
        //    49: ifnull          111
        //    52: goto            59
        //    55: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    58: athrow         
        //    59: invokevirtual   java/lang/String.length:()I
        //    62: ifne            81
        //    65: goto            72
        //    68: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_3        
        //    73: goto            80
        //    76: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: areturn        
        //    81: new             Ljava/lang/StringBuilder;
        //    84: dup            
        //    85: invokespecial   java/lang/StringBuilder.<init>:()V
        //    88: aload_3        
        //    89: iconst_0       
        //    90: iconst_1       
        //    91: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //    94: invokevirtual   java/lang/String.toUpperCase:()Ljava/lang/String;
        //    97: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   100: aload_3        
        //   101: iconst_1       
        //   102: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   105: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   108: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   111: areturn        
        //    StackMapTable: 00 0A FF 00 2A 00 04 07 00 21 04 07 00 17 07 00 22 00 01 07 00 0F 03 48 07 00 0F 43 07 00 17 48 07 00 0F 03 43 07 00 0F 43 07 00 17 00 5D 07 00 17
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  30     39     42     46     Ljava/lang/UnsupportedOperationException;
        //  36     52     55     59     Ljava/lang/UnsupportedOperationException;
        //  46     65     68     72     Ljava/lang/UnsupportedOperationException;
        //  59     73     76     80     Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0046:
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
    
    public static void Vulcan_e(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //     7: astore_1       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/String;
        //    22: astore          4
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore_2       
        //    34: pop            
        //    35: getstatic       me/frep/vulcan/spigot/Vulcan__F.a:J
        //    38: lload_2        
        //    39: lxor           
        //    40: lstore_2       
        //    41: lload_2        
        //    42: dup2           
        //    43: ldc2_w          70352130393184
        //    46: lxor           
        //    47: lstore          6
        //    49: dup2           
        //    50: ldc2_w          21472213532339
        //    53: lxor           
        //    54: lstore          8
        //    56: dup2           
        //    57: ldc2_w          1484231269651
        //    60: lxor           
        //    61: lstore          10
        //    63: dup2           
        //    64: ldc2_w          36558168073830
        //    67: lxor           
        //    68: dup2           
        //    69: bipush          32
        //    71: lushr          
        //    72: l2i            
        //    73: istore          12
        //    75: dup2           
        //    76: bipush          32
        //    78: lshl           
        //    79: bipush          56
        //    81: lushr          
        //    82: l2i            
        //    83: istore          13
        //    85: dup2           
        //    86: bipush          40
        //    88: lshl           
        //    89: bipush          40
        //    91: lushr          
        //    92: l2i            
        //    93: istore          14
        //    95: pop2           
        //    96: dup2           
        //    97: ldc2_w          113606074658795
        //   100: lxor           
        //   101: lstore          15
        //   103: pop2           
        //   104: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //   107: astore          17
        //   109: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   112: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   115: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //   118: astore          18
        //   120: invokestatic    java/util/Calendar.getInstance:()Ljava/util/Calendar;
        //   123: astore          19
        //   125: new             Ljava/text/SimpleDateFormat;
        //   128: dup            
        //   129: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   132: astore          35
        //   134: aload           35
        //   136: bipush          77
        //   138: aaload         
        //   139: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   142: astore          20
        //   144: aload           18
        //   146: aload           17
        //   148: ifnull          203
        //   151: invokevirtual   java/io/File.exists:()Z
        //   154: ifne            177
        //   157: goto            164
        //   160: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   163: athrow         
        //   164: aload           18
        //   166: invokevirtual   java/io/File.mkdir:()Z
        //   169: pop            
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   176: athrow         
        //   177: new             Ljava/io/File;
        //   180: dup            
        //   181: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   187: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //   190: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   193: astore          35
        //   195: aload           35
        //   197: bipush          84
        //   199: aaload         
        //   200: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //   203: astore          21
        //   205: aload           21
        //   207: invokevirtual   java/io/File.exists:()Z
        //   210: aload           17
        //   212: ifnull          237
        //   215: ifne            238
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   224: athrow         
        //   225: aload           21
        //   227: invokevirtual   java/io/File.createNewFile:()Z
        //   230: goto            237
        //   233: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   236: athrow         
        //   237: pop            
        //   238: new             Ljava/io/FileWriter;
        //   241: dup            
        //   242: aload           21
        //   244: iconst_1       
        //   245: invokespecial   java/io/FileWriter.<init>:(Ljava/io/File;Z)V
        //   248: astore          22
        //   250: new             Ljava/io/PrintWriter;
        //   253: dup            
        //   254: aload           22
        //   256: invokespecial   java/io/PrintWriter.<init>:(Ljava/io/Writer;)V
        //   259: astore          23
        //   261: aload           5
        //   263: iconst_0       
        //   264: anewarray       Ljava/lang/Object;
        //   267: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   270: iconst_0       
        //   271: anewarray       Ljava/lang/Object;
        //   274: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        //   277: iconst_1       
        //   278: anewarray       Ljava/lang/Object;
        //   281: dup_x2         
        //   282: dup_x2         
        //   283: pop            
        //   284: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   287: iconst_0       
        //   288: swap           
        //   289: aastore        
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_w:([Ljava/lang/Object;)Ljava/lang/String;
        //   293: astore          24
        //   295: new             Ljava/text/SimpleDateFormat;
        //   298: dup            
        //   299: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   302: astore          35
        //   304: aload           35
        //   306: bipush          91
        //   308: aaload         
        //   309: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   312: astore          25
        //   314: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rA:Ljava/util/Map;
        //   317: aload_1        
        //   318: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   321: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   324: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   329: checkcast       Ljava/lang/Integer;
        //   332: invokevirtual   java/lang/Integer.intValue:()I
        //   335: istore          26
        //   337: aload           23
        //   339: new             Ljava/lang/StringBuilder;
        //   342: dup            
        //   343: invokespecial   java/lang/StringBuilder.<init>:()V
        //   346: ldc             "["
        //   348: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   351: aload           25
        //   353: new             Ljava/util/Date;
        //   356: dup            
        //   357: invokespecial   java/util/Date.<init>:()V
        //   360: invokevirtual   java/text/DateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   363: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   366: aload           35
        //   368: iconst_2       
        //   369: aaload         
        //   370: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   373: aload           20
        //   375: aload           19
        //   377: invokevirtual   java/util/Calendar.getTime:()Ljava/util/Date;
        //   380: invokevirtual   java/text/SimpleDateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   383: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   386: aload           35
        //   388: bipush          24
        //   390: aaload         
        //   391: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   394: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mc:Ljava/lang/String;
        //   397: aload           35
        //   399: bipush          46
        //   401: aaload         
        //   402: aload           5
        //   404: iconst_0       
        //   405: anewarray       Ljava/lang/Object;
        //   408: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   411: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   416: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   419: aload           35
        //   421: bipush          38
        //   423: aaload         
        //   424: iload           26
        //   426: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   429: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   432: aload           35
        //   434: bipush          88
        //   436: aaload         
        //   437: aload           24
        //   439: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   442: aload           35
        //   444: bipush          52
        //   446: aaload         
        //   447: aload_1        
        //   448: lload           10
        //   450: iconst_1       
        //   451: anewarray       Ljava/lang/Object;
        //   454: dup_x2         
        //   455: dup_x2         
        //   456: pop            
        //   457: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   460: iconst_0       
        //   461: swap           
        //   462: aastore        
        //   463: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   466: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.name:()Ljava/lang/String;
        //   471: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   474: aload           35
        //   476: bipush          26
        //   478: aaload         
        //   479: aload           5
        //   481: iconst_0       
        //   482: anewarray       Ljava/lang/Object;
        //   485: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   488: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   493: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //   498: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   501: aload           35
        //   503: bipush          35
        //   505: aaload         
        //   506: aload           5
        //   508: iconst_0       
        //   509: anewarray       Ljava/lang/Object;
        //   512: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   515: iconst_0       
        //   516: anewarray       Ljava/lang/Object;
        //   519: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   522: invokestatic    java/lang/Double.toString:(D)Ljava/lang/String;
        //   525: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   528: aload           35
        //   530: bipush          54
        //   532: aaload         
        //   533: aload           5
        //   535: iconst_0       
        //   536: anewarray       Ljava/lang/Object;
        //   539: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   549: invokestatic    java/lang/Double.toString:(D)Ljava/lang/String;
        //   552: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   555: aload           35
        //   557: bipush          58
        //   559: aaload         
        //   560: aload           5
        //   562: iconst_0       
        //   563: anewarray       Ljava/lang/Object;
        //   566: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   569: iconst_0       
        //   570: anewarray       Ljava/lang/Object;
        //   573: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   576: invokestatic    java/lang/Double.toString:(D)Ljava/lang/String;
        //   579: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   582: aload           35
        //   584: bipush          87
        //   586: aaload         
        //   587: aload           5
        //   589: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   592: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   595: aload           35
        //   597: bipush          22
        //   599: aaload         
        //   600: aload_1        
        //   601: lload           10
        //   603: iconst_1       
        //   604: anewarray       Ljava/lang/Object;
        //   607: dup_x2         
        //   608: dup_x2         
        //   609: pop            
        //   610: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   613: iconst_0       
        //   614: swap           
        //   615: aastore        
        //   616: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   619: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.complexType:()Ljava/lang/String;
        //   624: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   627: aload           35
        //   629: bipush          80
        //   631: aaload         
        //   632: new             Ljava/text/DecimalFormat;
        //   635: dup            
        //   636: aload           35
        //   638: bipush          36
        //   640: aaload         
        //   641: invokespecial   java/text/DecimalFormat.<init>:(Ljava/lang/String;)V
        //   644: lload           8
        //   646: iconst_1       
        //   647: anewarray       Ljava/lang/Object;
        //   650: dup_x2         
        //   651: dup_x2         
        //   652: pop            
        //   653: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //   662: invokevirtual   java/text/DecimalFormat.format:(D)Ljava/lang/String;
        //   665: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   668: aload           35
        //   670: bipush          18
        //   672: aaload         
        //   673: aload           5
        //   675: iconst_0       
        //   676: anewarray       Ljava/lang/Object;
        //   679: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   682: iload           12
        //   684: swap           
        //   685: iload           13
        //   687: i2b            
        //   688: swap           
        //   689: iload           14
        //   691: swap           
        //   692: iconst_4       
        //   693: anewarray       Ljava/lang/Object;
        //   696: dup_x1         
        //   697: swap           
        //   698: iconst_3       
        //   699: swap           
        //   700: aastore        
        //   701: dup_x1         
        //   702: swap           
        //   703: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   706: iconst_2       
        //   707: swap           
        //   708: aastore        
        //   709: dup_x1         
        //   710: swap           
        //   711: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   714: iconst_1       
        //   715: swap           
        //   716: aastore        
        //   717: dup_x1         
        //   718: swap           
        //   719: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   722: iconst_0       
        //   723: swap           
        //   724: aastore        
        //   725: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_L:([Ljava/lang/Object;)I
        //   728: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   731: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   734: aload           35
        //   736: bipush          49
        //   738: aaload         
        //   739: aload_1        
        //   740: lload           10
        //   742: iconst_1       
        //   743: anewarray       Ljava/lang/Object;
        //   746: dup_x2         
        //   747: dup_x2         
        //   748: pop            
        //   749: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   752: iconst_0       
        //   753: swap           
        //   754: aastore        
        //   755: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   758: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //   763: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   766: aload           35
        //   768: bipush          82
        //   770: aaload         
        //   771: lload_2        
        //   772: lconst_0       
        //   773: lcmp           
        //   774: ifle            822
        //   777: aload           5
        //   779: iconst_0       
        //   780: anewarray       Ljava/lang/Object;
        //   783: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   786: lload           6
        //   788: iconst_2       
        //   789: anewarray       Ljava/lang/Object;
        //   792: dup_x2         
        //   793: dup_x2         
        //   794: pop            
        //   795: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   798: iconst_1       
        //   799: swap           
        //   800: aastore        
        //   801: dup_x1         
        //   802: swap           
        //   803: iconst_0       
        //   804: swap           
        //   805: aastore        
        //   806: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //   809: aload           17
        //   811: ifnull          889
        //   814: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   817: aload           35
        //   819: bipush          85
        //   821: aaload         
        //   822: aload_1        
        //   823: lload           10
        //   825: iconst_1       
        //   826: anewarray       Ljava/lang/Object;
        //   829: dup_x2         
        //   830: dup_x2         
        //   831: pop            
        //   832: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   835: iconst_0       
        //   836: swap           
        //   837: aastore        
        //   838: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   841: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.experimental:()Z
        //   846: ifeq            892
        //   849: goto            856
        //   852: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   855: athrow         
        //   856: lload           15
        //   858: ldc_w           "*"
        //   861: iconst_2       
        //   862: anewarray       Ljava/lang/Object;
        //   865: dup_x1         
        //   866: swap           
        //   867: iconst_1       
        //   868: swap           
        //   869: aastore        
        //   870: dup_x2         
        //   871: dup_x2         
        //   872: pop            
        //   873: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   876: iconst_0       
        //   877: swap           
        //   878: aastore        
        //   879: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   882: goto            889
        //   885: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   888: athrow         
        //   889: goto            895
        //   892: ldc_w           ""
        //   895: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   898: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   901: astore          35
        //   903: aload           35
        //   905: bipush          47
        //   907: aaload         
        //   908: aload_1        
        //   909: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //   912: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   915: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   918: aload           35
        //   920: bipush          40
        //   922: aaload         
        //   923: aload_1        
        //   924: lload           10
        //   926: iconst_1       
        //   927: anewarray       Ljava/lang/Object;
        //   930: dup_x2         
        //   931: dup_x2         
        //   932: pop            
        //   933: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   936: iconst_0       
        //   937: swap           
        //   938: aastore        
        //   939: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //   942: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.type:()C
        //   947: invokestatic    java/lang/Character.toString:(C)Ljava/lang/String;
        //   950: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   953: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   956: ldc_w           " "
        //   959: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   962: aload           4
        //   964: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   967: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   970: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   973: aload           21
        //   975: invokevirtual   java/io/File.length:()J
        //   978: ldc2_w          1000
        //   981: ldiv           
        //   982: lstore          27
        //   984: aload           17
        //   986: ifnull          1315
        //   989: lload           27
        //   991: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qp:I
        //   994: i2l            
        //   995: lcmp           
        //   996: ifle            1305
        //   999: goto            1006
        //  1002: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1005: athrow         
        //  1006: new             Ljava/io/FileInputStream;
        //  1009: dup            
        //  1010: new             Ljava/lang/StringBuilder;
        //  1013: dup            
        //  1014: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1017: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1020: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1023: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //  1026: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1029: getstatic       java/io/File.separator:Ljava/lang/String;
        //  1032: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1035: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1038: astore          35
        //  1040: aload           35
        //  1042: bipush          48
        //  1044: aaload         
        //  1045: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1048: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1051: invokespecial   java/io/FileInputStream.<init>:(Ljava/lang/String;)V
        //  1054: astore          29
        //  1056: new             Ljava/io/File;
        //  1059: dup            
        //  1060: new             Ljava/lang/StringBuilder;
        //  1063: dup            
        //  1064: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1067: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //  1070: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //  1073: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //  1076: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1079: getstatic       java/io/File.separator:Ljava/lang/String;
        //  1082: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1085: aload           35
        //  1087: bipush          19
        //  1089: aaload         
        //  1090: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1093: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1096: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //  1099: astore          30
        //  1101: aload           30
        //  1103: invokevirtual   java/io/File.exists:()Z
        //  1106: aload           17
        //  1108: ifnull          1133
        //  1111: ifne            1134
        //  1114: goto            1121
        //  1117: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1120: athrow         
        //  1121: aload           30
        //  1123: invokevirtual   java/io/File.mkdir:()Z
        //  1126: goto            1133
        //  1129: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1132: athrow         
        //  1133: pop            
        //  1134: new             Ljava/text/SimpleDateFormat;
        //  1137: dup            
        //  1138: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1141: astore          35
        //  1143: aload           35
        //  1145: bipush          21
        //  1147: aaload         
        //  1148: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //  1151: astore          31
        //  1153: new             Ljava/util/zip/ZipOutputStream;
        //  1156: dup            
        //  1157: new             Ljava/io/FileOutputStream;
        //  1160: dup            
        //  1161: new             Ljava/lang/StringBuilder;
        //  1164: dup            
        //  1165: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1168: aload           30
        //  1170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1173: getstatic       java/io/File.separator:Ljava/lang/String;
        //  1176: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1179: aload           31
        //  1181: new             Ljava/util/Date;
        //  1184: dup            
        //  1185: invokespecial   java/util/Date.<init>:()V
        //  1188: invokevirtual   java/text/DateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //  1191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1194: aload           35
        //  1196: bipush          89
        //  1198: aaload         
        //  1199: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1202: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1205: invokespecial   java/io/FileOutputStream.<init>:(Ljava/lang/String;)V
        //  1208: invokespecial   java/util/zip/ZipOutputStream.<init>:(Ljava/io/OutputStream;)V
        //  1211: astore          32
        //  1213: aload           32
        //  1215: new             Ljava/util/zip/ZipEntry;
        //  1218: dup            
        //  1219: aload           35
        //  1221: bipush          48
        //  1223: aaload         
        //  1224: invokespecial   java/util/zip/ZipEntry.<init>:(Ljava/lang/String;)V
        //  1227: invokevirtual   java/util/zip/ZipOutputStream.putNextEntry:(Ljava/util/zip/ZipEntry;)V
        //  1230: sipush          1024
        //  1233: newarray        B
        //  1235: astore          33
        //  1237: aload           29
        //  1239: aload           33
        //  1241: invokevirtual   java/io/FileInputStream.read:([B)I
        //  1244: dup            
        //  1245: istore          34
        //  1247: ifle            1289
        //  1250: aload           32
        //  1252: aload           33
        //  1254: iconst_0       
        //  1255: iload           34
        //  1257: invokevirtual   java/util/zip/ZipOutputStream.write:([BII)V
        //  1260: aload           17
        //  1262: lload_2        
        //  1263: lconst_0       
        //  1264: lcmp           
        //  1265: ifle            1273
        //  1268: ifnull          1299
        //  1271: aload           17
        //  1273: ifnonnull       1237
        //  1276: lload_2        
        //  1277: lconst_0       
        //  1278: lcmp           
        //  1279: ifle            1260
        //  1282: goto            1289
        //  1285: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1288: athrow         
        //  1289: aload           32
        //  1291: invokevirtual   java/util/zip/ZipOutputStream.close:()V
        //  1294: aload           29
        //  1296: invokevirtual   java/io/FileInputStream.close:()V
        //  1299: aload           21
        //  1301: invokevirtual   java/io/File.delete:()Z
        //  1304: pop            
        //  1305: aload           23
        //  1307: invokevirtual   java/io/PrintWriter.flush:()V
        //  1310: aload           23
        //  1312: invokevirtual   java/io/PrintWriter.close:()V
        //  1315: goto            1325
        //  1318: astore          18
        //  1320: aload           18
        //  1322: invokevirtual   java/io/IOException.printStackTrace:()V
        //  1325: return         
        //    StackMapTable: 00 22 FF 00 A0 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 22 00 01 07 00 45 03 48 07 00 45 03 59 07 00 72 FF 00 11 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 22 00 01 07 00 45 03 47 07 00 45 43 01 00 FF 02 47 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 00 00 00 00 00 00 00 00 07 00 22 00 04 07 00 86 07 00 2B 07 00 17 07 00 17 5D 07 00 45 FF 00 03 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 00 00 00 00 00 00 00 00 07 00 22 00 04 07 00 86 07 00 2B 07 00 17 07 00 17 5C 07 00 45 FF 00 03 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 00 00 00 00 00 00 00 00 07 00 22 00 05 07 00 86 07 00 2B 07 00 17 07 00 17 07 00 17 FF 00 02 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 00 00 00 00 00 00 00 00 07 00 22 00 04 07 00 86 07 00 2B 07 00 17 07 00 17 FF 00 02 00 1F 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 00 00 00 00 00 00 00 00 07 00 22 00 05 07 00 86 07 00 2B 07 00 17 07 00 17 07 00 17 FF 00 6A 00 1E 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 04 00 00 00 00 00 00 07 00 22 00 01 07 00 45 03 FF 00 6E 00 1E 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 04 07 01 42 07 00 72 00 00 00 00 07 00 22 00 01 07 00 45 03 47 07 00 45 43 01 00 FF 00 66 00 1E 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 04 07 01 42 07 00 72 07 00 6B 07 01 4C 07 01 5B 00 07 00 22 00 00 FF 00 16 00 1E 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 04 07 01 42 07 00 72 07 00 6B 07 01 4C 07 01 5B 01 07 00 22 00 00 4C 07 00 22 4B 07 00 45 03 09 FF 00 05 00 1E 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 07 00 72 07 00 65 07 00 6B 07 00 72 07 00 81 07 00 86 07 00 17 07 00 6B 01 04 00 00 00 00 00 00 07 00 22 00 00 09 FF 00 02 00 0D 07 00 21 07 00 47 04 07 00 17 07 00 49 04 04 04 01 01 01 04 07 00 22 00 01 07 00 45 FC 00 06 07 01 73
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  1250   1276   1285   1289   Ljava/io/IOException;
        //  1111   1126   1129   1133   Ljava/io/IOException;
        //  1101   1114   1117   1121   Ljava/io/IOException;
        //  984    999    1002   1006   Ljava/io/IOException;
        //  814    882    885    889    Ljava/io/IOException;
        //  337    849    852    856    Ljava/io/IOException;
        //  215    230    233    237    Ljava/io/IOException;
        //  205    218    221    225    Ljava/io/IOException;
        //  151    170    173    177    Ljava/io/IOException;
        //  144    157    160    164    Ljava/io/IOException;
        //  109    1315   1318   1325   Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0822:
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
    
    public static void Vulcan__(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //    14: astore          4
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_1       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan__F.a:J
        //    30: lload_1        
        //    31: lxor           
        //    32: lstore_1       
        //    33: lload_1        
        //    34: dup2           
        //    35: ldc2_w          74863696448682
        //    38: lxor           
        //    39: lstore          5
        //    41: dup2           
        //    42: ldc2_w          114820885886585
        //    45: lxor           
        //    46: lstore          7
        //    48: dup2           
        //    49: ldc2_w          62863986810198
        //    52: lxor           
        //    53: lstore          9
        //    55: dup2           
        //    56: ldc2_w          134909799077337
        //    59: lxor           
        //    60: lstore          11
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_j:()[Ljava/lang/String;
        //    66: astore          13
        //    68: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    71: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //    74: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //    77: astore          14
        //    79: aload           14
        //    81: aload           13
        //    83: ifnull          138
        //    86: invokevirtual   java/io/File.exists:()Z
        //    89: ifne            112
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: aload           14
        //   101: invokevirtual   java/io/File.mkdir:()Z
        //   104: pop            
        //   105: goto            112
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: new             Ljava/io/File;
        //   115: dup            
        //   116: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   122: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //   125: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   128: astore          23
        //   130: aload           23
        //   132: bipush          59
        //   134: aaload         
        //   135: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //   138: astore          15
        //   140: aload           15
        //   142: invokevirtual   java/io/File.exists:()Z
        //   145: aload           13
        //   147: ifnull          172
        //   150: ifne            173
        //   153: goto            160
        //   156: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   159: athrow         
        //   160: aload           15
        //   162: invokevirtual   java/io/File.createNewFile:()Z
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: pop            
        //   173: new             Ljava/io/FileWriter;
        //   176: dup            
        //   177: aload           15
        //   179: iconst_1       
        //   180: invokespecial   java/io/FileWriter.<init>:(Ljava/io/File;Z)V
        //   183: astore          16
        //   185: new             Ljava/io/PrintWriter;
        //   188: dup            
        //   189: aload           16
        //   191: invokespecial   java/io/PrintWriter.<init>:(Ljava/io/Writer;)V
        //   194: astore          17
        //   196: invokestatic    java/util/Calendar.getInstance:()Ljava/util/Calendar;
        //   199: astore          18
        //   201: new             Ljava/text/SimpleDateFormat;
        //   204: dup            
        //   205: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //   208: astore          23
        //   210: aload           23
        //   212: bipush          78
        //   214: aaload         
        //   215: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   218: astore          19
        //   220: new             Ljava/text/SimpleDateFormat;
        //   223: dup            
        //   224: aload           23
        //   226: bipush          27
        //   228: aaload         
        //   229: invokespecial   java/text/SimpleDateFormat.<init>:(Ljava/lang/String;)V
        //   232: astore          20
        //   234: aload           17
        //   236: new             Ljava/lang/StringBuilder;
        //   239: dup            
        //   240: invokespecial   java/lang/StringBuilder.<init>:()V
        //   243: aload           23
        //   245: bipush          90
        //   247: aaload         
        //   248: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   251: aload           4
        //   253: iconst_0       
        //   254: anewarray       Ljava/lang/Object;
        //   257: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   260: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: aload           23
        //   270: bipush          9
        //   272: aaload         
        //   273: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   276: aload_3        
        //   277: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getDisplayName:()Ljava/lang/String;
        //   280: lload           9
        //   282: dup2_x1        
        //   283: pop2           
        //   284: iconst_2       
        //   285: anewarray       Ljava/lang/Object;
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_1       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x2         
        //   294: dup_x2         
        //   295: pop            
        //   296: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   299: iconst_0       
        //   300: swap           
        //   301: aastore        
        //   302: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //   305: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   308: aload           23
        //   310: bipush          29
        //   312: aaload         
        //   313: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   316: aload_3        
        //   317: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getDisplayType:()C
        //   320: invokestatic    java/lang/Character.toUpperCase:(C)C
        //   323: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   326: aload           23
        //   328: bipush          93
        //   330: aaload         
        //   331: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   334: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   337: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   340: aload           17
        //   342: ldc_w           ""
        //   345: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   348: aload           17
        //   350: aload           23
        //   352: bipush          74
        //   354: aaload         
        //   355: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   358: aload           17
        //   360: new             Ljava/lang/StringBuilder;
        //   363: dup            
        //   364: invokespecial   java/lang/StringBuilder.<init>:()V
        //   367: aload           23
        //   369: bipush          20
        //   371: aaload         
        //   372: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   375: aload           20
        //   377: new             Ljava/util/Date;
        //   380: dup            
        //   381: invokespecial   java/util/Date.<init>:()V
        //   384: invokevirtual   java/text/DateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   387: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   390: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   393: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   396: aload           17
        //   398: new             Ljava/lang/StringBuilder;
        //   401: dup            
        //   402: invokespecial   java/lang/StringBuilder.<init>:()V
        //   405: aload           23
        //   407: bipush          81
        //   409: aaload         
        //   410: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   413: aload           19
        //   415: aload           18
        //   417: invokevirtual   java/util/Calendar.getTime:()Ljava/util/Date;
        //   420: invokevirtual   java/text/SimpleDateFormat.format:(Ljava/util/Date;)Ljava/lang/String;
        //   423: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   426: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   429: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   432: aload           17
        //   434: ldc_w           ""
        //   437: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   440: aload           17
        //   442: aload           23
        //   444: bipush          51
        //   446: aaload         
        //   447: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   450: aload           17
        //   452: new             Ljava/lang/StringBuilder;
        //   455: dup            
        //   456: invokespecial   java/lang/StringBuilder.<init>:()V
        //   459: aload           23
        //   461: bipush          70
        //   463: aaload         
        //   464: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   467: aload           4
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   476: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
        //   481: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //   486: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   489: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   492: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   495: aload           17
        //   497: new             Ljava/lang/StringBuilder;
        //   500: dup            
        //   501: invokespecial   java/lang/StringBuilder.<init>:()V
        //   504: aload           23
        //   506: bipush          13
        //   508: aaload         
        //   509: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   512: aload           4
        //   514: iconst_0       
        //   515: anewarray       Ljava/lang/Object;
        //   518: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   521: iconst_0       
        //   522: anewarray       Ljava/lang/Object;
        //   525: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   528: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   531: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   534: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   537: aload           17
        //   539: new             Ljava/lang/StringBuilder;
        //   542: dup            
        //   543: invokespecial   java/lang/StringBuilder.<init>:()V
        //   546: aload           23
        //   548: bipush          15
        //   550: aaload         
        //   551: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   554: aload           4
        //   556: iconst_0       
        //   557: anewarray       Ljava/lang/Object;
        //   560: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   563: iconst_0       
        //   564: anewarray       Ljava/lang/Object;
        //   567: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   570: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   573: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   576: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   579: aload           17
        //   581: new             Ljava/lang/StringBuilder;
        //   584: dup            
        //   585: invokespecial   java/lang/StringBuilder.<init>:()V
        //   588: aload           23
        //   590: bipush          60
        //   592: aaload         
        //   593: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   596: aload           4
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   605: iconst_0       
        //   606: anewarray       Ljava/lang/Object;
        //   609: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   612: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   615: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   618: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   621: aload           17
        //   623: ldc_w           ""
        //   626: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   629: aload           17
        //   631: aload           23
        //   633: bipush          43
        //   635: aaload         
        //   636: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   639: aload           17
        //   641: new             Ljava/lang/StringBuilder;
        //   644: dup            
        //   645: invokespecial   java/lang/StringBuilder.<init>:()V
        //   648: aload           23
        //   650: bipush          14
        //   652: aaload         
        //   653: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   656: aload           4
        //   658: iconst_0       
        //   659: anewarray       Ljava/lang/Object;
        //   662: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   665: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   670: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   673: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   676: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   679: aload           17
        //   681: new             Ljava/lang/StringBuilder;
        //   684: dup            
        //   685: invokespecial   java/lang/StringBuilder.<init>:()V
        //   688: aload           23
        //   690: iconst_1       
        //   691: aaload         
        //   692: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   695: aload           4
        //   697: iconst_0       
        //   698: anewarray       Ljava/lang/Object;
        //   701: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   704: iconst_0       
        //   705: anewarray       Ljava/lang/Object;
        //   708: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_m:([Ljava/lang/Object;)I
        //   711: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   714: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   717: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   720: aload           17
        //   722: new             Ljava/lang/StringBuilder;
        //   725: dup            
        //   726: invokespecial   java/lang/StringBuilder.<init>:()V
        //   729: aload           23
        //   731: bipush          28
        //   733: aaload         
        //   734: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   737: aload           4
        //   739: iconst_0       
        //   740: anewarray       Ljava/lang/Object;
        //   743: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   746: iconst_0       
        //   747: anewarray       Ljava/lang/Object;
        //   750: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_H:([Ljava/lang/Object;)J
        //   753: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   756: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   759: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   762: aload           17
        //   764: new             Ljava/lang/StringBuilder;
        //   767: dup            
        //   768: invokespecial   java/lang/StringBuilder.<init>:()V
        //   771: aload           23
        //   773: bipush          92
        //   775: aaload         
        //   776: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   779: new             Ljava/text/DecimalFormat;
        //   782: dup            
        //   783: aload           23
        //   785: bipush          55
        //   787: aaload         
        //   788: invokespecial   java/text/DecimalFormat.<init>:(Ljava/lang/String;)V
        //   791: lload           7
        //   793: iconst_1       
        //   794: anewarray       Ljava/lang/Object;
        //   797: dup_x2         
        //   798: dup_x2         
        //   799: pop            
        //   800: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   803: iconst_0       
        //   804: swap           
        //   805: aastore        
        //   806: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //   809: invokevirtual   java/text/DecimalFormat.format:(D)Ljava/lang/String;
        //   812: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   815: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   818: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   821: aload           17
        //   823: new             Ljava/lang/StringBuilder;
        //   826: dup            
        //   827: invokespecial   java/lang/StringBuilder.<init>:()V
        //   830: aload           23
        //   832: bipush          33
        //   834: aaload         
        //   835: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   838: aload           4
        //   840: iconst_0       
        //   841: anewarray       Ljava/lang/Object;
        //   844: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   847: iconst_0       
        //   848: anewarray       Ljava/lang/Object;
        //   851: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_v:([Ljava/lang/Object;)I
        //   854: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   857: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   860: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   863: aload           17
        //   865: new             Ljava/lang/StringBuilder;
        //   868: dup            
        //   869: invokespecial   java/lang/StringBuilder.<init>:()V
        //   872: aload           23
        //   874: bipush          56
        //   876: aaload         
        //   877: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   880: aload           4
        //   882: iconst_0       
        //   883: anewarray       Ljava/lang/Object;
        //   886: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   889: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //   894: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   897: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   900: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   903: aload           17
        //   905: new             Ljava/lang/StringBuilder;
        //   908: dup            
        //   909: invokespecial   java/lang/StringBuilder.<init>:()V
        //   912: aload           23
        //   914: bipush          63
        //   916: aaload         
        //   917: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   920: aload           4
        //   922: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getClientBrand:()Ljava/lang/String;
        //   925: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   928: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   931: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   934: aload           17
        //   936: new             Ljava/lang/StringBuilder;
        //   939: dup            
        //   940: invokespecial   java/lang/StringBuilder.<init>:()V
        //   943: aload           23
        //   945: bipush          67
        //   947: aaload         
        //   948: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   951: aload           4
        //   953: iconst_0       
        //   954: anewarray       Ljava/lang/Object;
        //   957: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   960: invokeinterface org/bukkit/entity/Player.getVehicle:()Lorg/bukkit/entity/Entity;
        //   965: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   968: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   971: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //   974: aload           17
        //   976: new             Ljava/lang/StringBuilder;
        //   979: dup            
        //   980: invokespecial   java/lang/StringBuilder.<init>:()V
        //   983: aload           23
        //   985: bipush          75
        //   987: aaload         
        //   988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   991: aload           4
        //   993: iconst_0       
        //   994: anewarray       Ljava/lang/Object;
        //   997: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1000: lload           5
        //  1002: iconst_2       
        //  1003: anewarray       Ljava/lang/Object;
        //  1006: dup_x2         
        //  1007: dup_x2         
        //  1008: pop            
        //  1009: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1012: iconst_1       
        //  1013: swap           
        //  1014: aastore        
        //  1015: dup_x1         
        //  1016: swap           
        //  1017: iconst_0       
        //  1018: swap           
        //  1019: aastore        
        //  1020: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/String;
        //  1023: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1026: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1029: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1032: aload           17
        //  1034: new             Ljava/lang/StringBuilder;
        //  1037: dup            
        //  1038: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1041: aload           23
        //  1043: bipush          25
        //  1045: aaload         
        //  1046: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1049: aload           4
        //  1051: iconst_0       
        //  1052: anewarray       Ljava/lang/Object;
        //  1055: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1058: iconst_0       
        //  1059: anewarray       Ljava/lang/Object;
        //  1062: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //  1065: i2d            
        //  1066: ldc2_w          20.0
        //  1069: ddiv           
        //  1070: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1073: aload           23
        //  1075: bipush          23
        //  1077: aaload         
        //  1078: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1081: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1084: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1087: aload           17
        //  1089: ldc_w           ""
        //  1092: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1095: aload           17
        //  1097: new             Ljava/lang/StringBuilder;
        //  1100: dup            
        //  1101: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1104: aload           23
        //  1106: bipush          53
        //  1108: aaload         
        //  1109: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1112: aload           4
        //  1114: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getTotalViolations:()I
        //  1117: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1120: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1123: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1126: aload           17
        //  1128: new             Ljava/lang/StringBuilder;
        //  1131: dup            
        //  1132: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1135: aload           23
        //  1137: bipush          68
        //  1139: aaload         
        //  1140: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1143: aload           4
        //  1145: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getCombatViolations:()I
        //  1148: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1151: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1154: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1157: aload           17
        //  1159: new             Ljava/lang/StringBuilder;
        //  1162: dup            
        //  1163: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1166: aload           23
        //  1168: bipush          57
        //  1170: aaload         
        //  1171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1174: aload           4
        //  1176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getMovementViolations:()I
        //  1179: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1182: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1185: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1188: aload           17
        //  1190: new             Ljava/lang/StringBuilder;
        //  1193: dup            
        //  1194: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1197: aload           23
        //  1199: bipush          72
        //  1201: aaload         
        //  1202: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1205: aload           4
        //  1207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getPlayerViolations:()I
        //  1210: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1213: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1216: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1219: aload           17
        //  1221: ldc_w           ""
        //  1224: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1227: aload           17
        //  1229: aload           23
        //  1231: bipush          64
        //  1233: aaload         
        //  1234: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1237: aload           17
        //  1239: new             Ljava/lang/StringBuilder;
        //  1242: dup            
        //  1243: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1246: aload           23
        //  1248: bipush          71
        //  1250: aaload         
        //  1251: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1254: aload           4
        //  1256: iconst_0       
        //  1257: anewarray       Ljava/lang/Object;
        //  1260: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1263: iconst_0       
        //  1264: anewarray       Ljava/lang/Object;
        //  1267: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //  1270: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1273: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1276: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1279: aload           17
        //  1281: new             Ljava/lang/StringBuilder;
        //  1284: dup            
        //  1285: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1288: aload           23
        //  1290: bipush          8
        //  1292: aaload         
        //  1293: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1296: aload           4
        //  1298: iconst_0       
        //  1299: anewarray       Ljava/lang/Object;
        //  1302: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1305: iconst_0       
        //  1306: anewarray       Ljava/lang/Object;
        //  1309: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)I
        //  1312: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1315: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1318: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1321: aload           17
        //  1323: new             Ljava/lang/StringBuilder;
        //  1326: dup            
        //  1327: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1330: aload           23
        //  1332: bipush          66
        //  1334: aaload         
        //  1335: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1338: aload           4
        //  1340: iconst_0       
        //  1341: anewarray       Ljava/lang/Object;
        //  1344: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //  1347: iconst_0       
        //  1348: anewarray       Ljava/lang/Object;
        //  1351: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_b:([Ljava/lang/Object;)J
        //  1354: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1357: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1360: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1363: aload           17
        //  1365: new             Ljava/lang/StringBuilder;
        //  1368: dup            
        //  1369: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1372: aload           23
        //  1374: iconst_3       
        //  1375: aaload         
        //  1376: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1379: aload           4
        //  1381: iconst_0       
        //  1382: anewarray       Ljava/lang/Object;
        //  1385: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //  1388: iconst_0       
        //  1389: anewarray       Ljava/lang/Object;
        //  1392: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //  1395: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1398: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1401: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1404: aload           17
        //  1406: new             Ljava/lang/StringBuilder;
        //  1409: dup            
        //  1410: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1413: aload           23
        //  1415: bipush          37
        //  1417: aaload         
        //  1418: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1421: aload           4
        //  1423: iconst_0       
        //  1424: anewarray       Ljava/lang/Object;
        //  1427: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1430: iconst_0       
        //  1431: anewarray       Ljava/lang/Object;
        //  1434: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_HG:([Ljava/lang/Object;)I
        //  1437: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1440: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1443: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1446: aload           17
        //  1448: new             Ljava/lang/StringBuilder;
        //  1451: dup            
        //  1452: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1455: aload           23
        //  1457: bipush          34
        //  1459: aaload         
        //  1460: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1463: aload           4
        //  1465: iconst_0       
        //  1466: anewarray       Ljava/lang/Object;
        //  1469: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1472: iconst_0       
        //  1473: anewarray       Ljava/lang/Object;
        //  1476: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_T:([Ljava/lang/Object;)I
        //  1479: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1482: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1485: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1488: aload           17
        //  1490: new             Ljava/lang/StringBuilder;
        //  1493: dup            
        //  1494: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1497: aload           23
        //  1499: bipush          62
        //  1501: aaload         
        //  1502: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1505: aload           4
        //  1507: iconst_0       
        //  1508: anewarray       Ljava/lang/Object;
        //  1511: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1514: iconst_0       
        //  1515: anewarray       Ljava/lang/Object;
        //  1518: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)I
        //  1521: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1524: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1527: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1530: aload           17
        //  1532: new             Ljava/lang/StringBuilder;
        //  1535: dup            
        //  1536: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1539: aload           23
        //  1541: bipush          69
        //  1543: aaload         
        //  1544: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1547: aload           4
        //  1549: iconst_0       
        //  1550: anewarray       Ljava/lang/Object;
        //  1553: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1556: iconst_0       
        //  1557: anewarray       Ljava/lang/Object;
        //  1560: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan__:([Ljava/lang/Object;)I
        //  1563: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1566: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1569: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1572: aload           17
        //  1574: new             Ljava/lang/StringBuilder;
        //  1577: dup            
        //  1578: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1581: aload           23
        //  1583: bipush          30
        //  1585: aaload         
        //  1586: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1589: aload           4
        //  1591: iconst_0       
        //  1592: anewarray       Ljava/lang/Object;
        //  1595: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan__:([Ljava/lang/Object;)I
        //  1598: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1601: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1604: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1607: lload_1        
        //  1608: lconst_0       
        //  1609: lcmp           
        //  1610: ifle            1665
        //  1613: aload           17
        //  1615: new             Ljava/lang/StringBuilder;
        //  1618: dup            
        //  1619: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1622: aload           23
        //  1624: bipush          79
        //  1626: aaload         
        //  1627: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1630: invokestatic    java/lang/System.currentTimeMillis:()J
        //  1633: aload           4
        //  1635: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.getJoinTime:()J
        //  1638: lsub           
        //  1639: ldc2_w          1000
        //  1642: ldiv           
        //  1643: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1646: aload           23
        //  1648: bipush          76
        //  1650: aaload         
        //  1651: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1654: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1657: aload           13
        //  1659: ifnull          1841
        //  1662: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1665: iconst_0       
        //  1666: anewarray       Ljava/lang/Object;
        //  1669: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //  1672: ifeq            1791
        //  1675: goto            1682
        //  1678: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1681: athrow         
        //  1682: aload           17
        //  1684: new             Ljava/lang/StringBuilder;
        //  1687: dup            
        //  1688: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1691: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1694: bipush          16
        //  1696: aaload         
        //  1697: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1700: aload           4
        //  1702: iconst_0       
        //  1703: anewarray       Ljava/lang/Object;
        //  1706: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1709: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //  1714: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand:()Lorg/bukkit/inventory/ItemStack;
        //  1719: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1722: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1725: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1728: aload           17
        //  1730: new             Ljava/lang/StringBuilder;
        //  1733: dup            
        //  1734: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1737: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1740: iconst_4       
        //  1741: aaload         
        //  1742: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1745: aload           4
        //  1747: iconst_0       
        //  1748: anewarray       Ljava/lang/Object;
        //  1751: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1754: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //  1759: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand:()Lorg/bukkit/inventory/ItemStack;
        //  1764: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1767: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1770: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1773: lload_1        
        //  1774: lconst_0       
        //  1775: lcmp           
        //  1776: iflt            1867
        //  1779: aload           13
        //  1781: ifnonnull       1844
        //  1784: goto            1791
        //  1787: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1790: athrow         
        //  1791: aload           17
        //  1793: new             Ljava/lang/StringBuilder;
        //  1796: dup            
        //  1797: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1800: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1803: bipush          61
        //  1805: aaload         
        //  1806: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1809: aload           4
        //  1811: iconst_0       
        //  1812: anewarray       Ljava/lang/Object;
        //  1815: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  1818: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //  1823: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInHand:()Lorg/bukkit/inventory/ItemStack;
        //  1828: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1831: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1834: goto            1841
        //  1837: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1840: athrow         
        //  1841: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1844: aload           17
        //  1846: ldc_w           ""
        //  1849: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1852: aload           17
        //  1854: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1857: astore          23
        //  1859: aload           23
        //  1861: bipush          45
        //  1863: aaload         
        //  1864: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  1867: aload           4
        //  1869: iconst_0       
        //  1870: anewarray       Ljava/lang/Object;
        //  1873: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_x:([Ljava/lang/Object;)Ljava/util/List;
        //  1876: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //  1881: astore          21
        //  1883: aload           21
        //  1885: invokeinterface java/util/Iterator.hasNext:()Z
        //  1890: ifeq            2080
        //  1893: aload           21
        //  1895: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1900: checkcast       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //  1903: astore          22
        //  1905: aload           22
        //  1907: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  1910: lload_1        
        //  1911: lconst_0       
        //  1912: lcmp           
        //  1913: ifle            2101
        //  1916: aload           13
        //  1918: ifnull          2101
        //  1921: ifle            2075
        //  1924: goto            1931
        //  1927: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1930: athrow         
        //  1931: aload           17
        //  1933: new             Ljava/lang/StringBuilder;
        //  1936: dup            
        //  1937: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1940: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1943: bipush          50
        //  1945: aaload         
        //  1946: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1949: aload           22
        //  1951: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getDisplayName:()Ljava/lang/String;
        //  1954: lload           9
        //  1956: dup2_x1        
        //  1957: pop2           
        //  1958: iconst_2       
        //  1959: anewarray       Ljava/lang/Object;
        //  1962: dup_x1         
        //  1963: swap           
        //  1964: iconst_1       
        //  1965: swap           
        //  1966: aastore        
        //  1967: dup_x2         
        //  1968: dup_x2         
        //  1969: pop            
        //  1970: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1973: iconst_0       
        //  1974: swap           
        //  1975: aastore        
        //  1976: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //  1979: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1982: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  1985: bipush          44
        //  1987: aaload         
        //  1988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1991: aload           22
        //  1993: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getType:()C
        //  1996: invokestatic    java/lang/Character.toUpperCase:(C)C
        //  1999: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  2002: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2005: bipush          31
        //  2007: aaload         
        //  2008: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2011: aload           22
        //  2013: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //  2016: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2019: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2022: bipush          7
        //  2024: aaload         
        //  2025: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2028: aload           22
        //  2030: lload           11
        //  2032: iconst_1       
        //  2033: anewarray       Ljava/lang/Object;
        //  2036: dup_x2         
        //  2037: dup_x2         
        //  2038: pop            
        //  2039: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2042: iconst_0       
        //  2043: swap           
        //  2044: aastore        
        //  2045: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan__:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/check/api/CheckInfo;
        //  2048: invokeinterface me/frep/vulcan/spigot/check/api/CheckInfo.description:()Ljava/lang/String;
        //  2053: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2056: ldc_w           ")"
        //  2059: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2062: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2065: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2068: goto            2075
        //  2071: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2074: athrow         
        //  2075: aload           13
        //  2077: ifnonnull       1883
        //  2080: aload           17
        //  2082: ldc_w           ""
        //  2085: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2088: iconst_0       
        //  2089: anewarray       Ljava/lang/Object;
        //  2092: lload_1        
        //  2093: lconst_0       
        //  2094: lcmp           
        //  2095: iflt            1900
        //  2098: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //  2101: ifeq            2196
        //  2104: aload           4
        //  2106: iconst_0       
        //  2107: anewarray       Ljava/lang/Object;
        //  2110: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2113: iconst_0       
        //  2114: anewarray       Ljava/lang/Object;
        //  2117: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //  2120: aload           13
        //  2122: ifnull          2306
        //  2125: goto            2132
        //  2128: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2131: athrow         
        //  2132: ifnull          2290
        //  2135: goto            2142
        //  2138: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2141: athrow         
        //  2142: aload           17
        //  2144: new             Ljava/lang/StringBuilder;
        //  2147: dup            
        //  2148: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2151: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2154: iconst_5       
        //  2155: aaload         
        //  2156: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2159: aload           4
        //  2161: iconst_0       
        //  2162: anewarray       Ljava/lang/Object;
        //  2165: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2168: iconst_0       
        //  2169: anewarray       Ljava/lang/Object;
        //  2172: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y:([Ljava/lang/Object;)Ljava/util/List;
        //  2175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2181: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2184: aload           13
        //  2186: ifnonnull       2290
        //  2189: goto            2196
        //  2192: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2195: athrow         
        //  2196: aload           4
        //  2198: iconst_0       
        //  2199: anewarray       Ljava/lang/Object;
        //  2202: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2205: iconst_0       
        //  2206: anewarray       Ljava/lang/Object;
        //  2209: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //  2212: lload_1        
        //  2213: lconst_0       
        //  2214: lcmp           
        //  2215: iflt            2306
        //  2218: aload           13
        //  2220: ifnull          2306
        //  2223: goto            2230
        //  2226: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2229: athrow         
        //  2230: ifnull          2290
        //  2233: goto            2240
        //  2236: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2239: athrow         
        //  2240: aload           17
        //  2242: new             Ljava/lang/StringBuilder;
        //  2245: dup            
        //  2246: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2249: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2252: bipush          39
        //  2254: aaload         
        //  2255: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2258: aload           4
        //  2260: iconst_0       
        //  2261: anewarray       Ljava/lang/Object;
        //  2264: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2267: iconst_0       
        //  2268: anewarray       Ljava/lang/Object;
        //  2271: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)Ljava/util/List;
        //  2274: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2277: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2280: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2283: goto            2290
        //  2286: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2289: athrow         
        //  2290: aload           4
        //  2292: iconst_0       
        //  2293: anewarray       Ljava/lang/Object;
        //  2296: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2299: iconst_0       
        //  2300: anewarray       Ljava/lang/Object;
        //  2303: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //  2306: ifnull          2359
        //  2309: aload           17
        //  2311: new             Ljava/lang/StringBuilder;
        //  2314: dup            
        //  2315: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2318: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2321: bipush          12
        //  2323: aaload         
        //  2324: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2327: aload           4
        //  2329: iconst_0       
        //  2330: anewarray       Ljava/lang/Object;
        //  2333: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2336: iconst_0       
        //  2337: anewarray       Ljava/lang/Object;
        //  2340: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)Ljava/util/List;
        //  2343: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2346: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2349: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2352: goto            2359
        //  2355: invokestatic    me/frep/vulcan/spigot/Vulcan__F.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  2358: athrow         
        //  2359: aload           17
        //  2361: new             Ljava/lang/StringBuilder;
        //  2364: dup            
        //  2365: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2368: getstatic       me/frep/vulcan/spigot/Vulcan__F.b:[Ljava/lang/String;
        //  2371: astore          23
        //  2373: aload           23
        //  2375: bipush          6
        //  2377: aaload         
        //  2378: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2381: aload           4
        //  2383: iconst_0       
        //  2384: anewarray       Ljava/lang/Object;
        //  2387: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //  2390: invokeinterface org/bukkit/entity/Player.getActivePotionEffects:()Ljava/util/Collection;
        //  2395: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  2398: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2401: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2404: aload           17
        //  2406: aload           23
        //  2408: bipush          10
        //  2410: aaload         
        //  2411: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2414: aload           17
        //  2416: ldc_w           ""
        //  2419: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2422: aload           17
        //  2424: ldc_w           ""
        //  2427: invokevirtual   java/io/PrintWriter.println:(Ljava/lang/String;)V
        //  2430: aload           17
        //  2432: invokevirtual   java/io/PrintWriter.flush:()V
        //  2435: aload           17
        //  2437: invokevirtual   java/io/PrintWriter.close:()V
        //  2440: goto            2450
        //  2443: astore          14
        //  2445: aload           14
        //  2447: invokevirtual   java/io/IOException.printStackTrace:()V
        //  2450: return         
        //    StackMapTable: 00 2C FF 00 5F 00 0A 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 00 01 07 00 45 03 48 07 00 45 03 59 07 00 72 FF 00 11 00 0B 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 00 01 07 00 45 03 47 07 00 45 43 01 00 FF 05 D3 00 13 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 07 00 81 07 00 86 07 00 65 07 00 6B 07 00 6B 00 00 07 00 22 00 00 4C 07 00 45 03 F7 00 68 07 00 45 03 6D 07 00 45 FF 00 03 00 13 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 07 00 81 07 00 86 07 00 65 07 00 6B 07 00 6B 00 00 07 00 22 00 02 07 00 86 07 00 17 02 16 FF 00 0F 00 13 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 07 00 81 07 00 86 07 00 65 07 00 6B 07 00 6B 07 02 05 00 07 00 22 00 00 50 07 00 04 FF 00 1A 00 13 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 07 00 81 07 00 86 07 00 65 07 00 6B 07 00 6B 07 02 05 07 00 47 07 00 22 00 01 07 00 45 03 F7 00 8B 07 00 45 03 FF 00 04 00 13 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 07 00 72 07 00 72 07 00 81 07 00 86 07 00 65 07 00 6B 07 00 6B 07 02 05 00 07 00 22 00 00 54 01 5A 07 00 45 43 07 01 FF 45 07 00 45 03 71 07 00 45 03 5D 07 00 45 43 07 01 FF 45 07 00 45 03 6D 07 00 45 03 4F 07 01 FF 70 07 00 45 03 FF 00 53 00 09 07 00 21 04 07 00 47 07 00 49 04 04 04 04 07 00 22 00 01 07 00 45 FC 00 06 07 01 73
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  2306   2352   2355   2359   Ljava/io/IOException;
        //  2230   2283   2286   2290   Ljava/io/IOException;
        //  2196   2233   2236   2240   Ljava/io/IOException;
        //  2142   2223   2226   2230   Ljava/io/IOException;
        //  2132   2189   2192   2196   Ljava/io/IOException;
        //  2104   2135   2138   2142   Ljava/io/IOException;
        //  2101   2125   2128   2132   Ljava/io/IOException;
        //  1921   2068   2071   2075   Ljava/io/IOException;
        //  1905   1924   1927   1931   Ljava/io/IOException;
        //  1682   1834   1837   1841   Ljava/io/IOException;
        //  1662   1784   1787   1791   Ljava/io/IOException;
        //  234    1675   1678   1682   Ljava/io/IOException;
        //  150    165    168    172    Ljava/io/IOException;
        //  140    153    156    160    Ljava/io/IOException;
        //  86     105    108    112    Ljava/io/IOException;
        //  79     92     95     99     Ljava/io/IOException;
        //  68     2440   2443   2450   Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_1665:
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
    
    public static String Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final String spec = (String)array[1];
        final long n = Vulcan__F.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        try {
            final HttpURLConnection httpURLConnection2;
            final HttpURLConnection httpURLConnection = httpURLConnection2 = (HttpURLConnection)new URL(spec).openConnection();
            final String[] b = Vulcan__F.b;
            httpURLConnection2.setRequestMethod(b[11]);
            httpURLConnection.setRequestProperty(b[83], b[65]);
            httpURLConnection.setRequestProperty(b[32], b[73]);
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            final StringBuilder sb = new StringBuilder();
            String line;
        Label_0125:
            while ((line = bufferedReader.readLine()) != null) {
                try {
                    do {
                        if (n >= 0L) {
                            final StringBuilder append = sb.append(line).append("\n");
                            if (vulcan_j == null) {
                                return append.toString();
                            }
                        }
                        if (vulcan_j == null) {
                            continue;
                        }
                        continue Label_0125;
                    } while (n < 0L);
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                break;
            }
            final StringBuilder append = sb;
            return append.toString();
        }
        catch (final Exception ex2) {
            return "";
        }
    }
    
    private Vulcan__F() {
        throw new UnsupportedOperationException(Vulcan__F.b[0]);
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(-5127661533402075657L, 6864732393757402849L, MethodHandles.lookup().lookupClass()).a(273764269145381L);
        final long n = Vulcan__F.a ^ 0x3797308479DFL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[94];
        int n2 = 0;
        String s;
        int n3 = (s = "C\u00faa1\u00e2\u00ce=M\u0090@»\u00c5\u00e8\u00e5\u0002\u00e7³C\u00fc\u0000\u00f62±\u00f2\u0018\u00d0¶t\u007f\u00c0§\u00d4\u00ce\u00e1µPª©B\u00cd`\u00e8\u0012\u0017\u00ff\u00ad$j~\u009f\u00d3\u00dc_\u00ca\u00dc\u00d9\u0018\u00f9\u00dfª\u0001\u00ef<\u00e3\u0003\u0085m\u0089\u00d4-(u»d\u00d3\u0084\u0019`\u00d6\u00e2\u0011\b\u00e7\u00d3\u00cf\u0018g`/U ¡-\u00c4\u008a\u00fe\u009d\u00e2\u000f\u0006½Uµ\u00ec®\u00cb\u00fa[`\u0093\u00d5\u0085\u009a\u009c\u00d60\u0012\u0086\u0091¤j\u00e3} ¦\u00f6\u00e5\"Z\u00ed\u00da>\u009a\u001e\r\u009b\nh\u00eb\u008c\u00fdx\u0006\fAZJ^¤\u00e3\u00f3\u00f0cº\b1\u0010¬\u00e0\u0097\u007fh¥\u00e5\u0012Y\u00f8\u0099\u00c2\u008d \u00e8\n\u0018\u00cb¬\u00f2\u00db/O¢\u009b\u00cf^\u00f5*·\u00db\u0081+Id^\u00ff\u0085\u00842\u00ad\bzE\u0004\u00ad\u0004\u00c6\u0095\u000f ¡-\u00c4\u008a\u00fe\u009d\u00e2\u000f?D\u00fe=\u0010mZ¤-\u0096\u00d6¹c?=:J\u0091\u0095\u0002\u00e3\u00ff\u0095+\u0018\u00fd\u00c2)Xh.}\u00e8\u009f\u001d\u00edD\u001eu\u00fe?\u00e3\u00dc¡\u00dd\u008a£\u00d8\u009bP°\u00ea»\u0097\t\u00e4\u001551\u00db\u00e3\u008f\u00c5\u001fL\u0086»\u0002\u00d8X\u00d5\u001e&¹w0X§¯\u00cbkGl\u00c3\r\u00c3\u008c\\\u0093\u009fD\u001eiN\u00edª¶.g\u0080\u00c9\u00d2¥5\u00c5\u00c8\u00da\u00c6\u0018\u0086¼\u00d6\u000eH³\u00da2\u00c5F\u001d\u009e\u001eh\u00c0\u00cey\u0090\u0087\u00f4\u0010\b\u00d2\bS\bt&\u00dc,\u0018\u00ce+4\u00c5\u0089\u000bµ¿\u0094O!9)ºu\u00dd\u00d1¸\u000b\b\u0012x\u0012\u00db\b\tK&\u000f·\u00e4\"a\u0010 \u008e\u008c¾\u0086§\u0089OV\u00c7\u008068\u0006\u00cb7\b\u00f1m\u00c8\u00cd\u008a\u00d6\u0094\u008a ¦\u00f6\u00e5\"Z\u00ed\u00da>\u009a\u001e\r\u009b\nh\u00eb\u008c\u00e0\u00c5´p\u008c\u0099'~\u00f7\u00e2\u00f0i\u00ca\u000f´\u0011\b¬\u0002¥4b\u00c9\u00cfp\bc\u00c3\u009cW\u000e\u008a¹\u008b\b7\u00fd\u00cfZ\u00fa\u009a³¾\u0010\u00d4º\u0005\u00d9´<eV\u007fJ\u00f8»¤±¼¾\u0018|\u0002\u008aVl\u0097\u008a\u00ccL.V\u0015/\u0093@3\u009d)\u0018·\u0004\u0097\u00f8¢\u0010\u00cb\u00df¥\u00d4b\u00eb¨\u00ea\u00da\u001dD\u0018/\u00c7\u00e3\n\u0010\u009f\u00f1@±%3\u00fc\u00c9\u009c\u009a\u000b¦}1U,\bK\u0084\u008f7¥K\u0005\u0082\u0018&\u00cc\u001eU^\u0014c\u00c5\u00c1D\u00fc\u000f\u00d7\u0084d\u008f\u00ddeV\u0089\u0088!\u00d80\b*\u0002\u0016\u009c\u0096t8]\u0010\u00ec\u0084vc\u0019¾²\u0005\u009a.\u00e8\u00c4')9\u0097\u0018¢\u0091@\u0001\u00fe\u001e\u00fc\u000e\u00fc\u009aD\u0018\u00f6V<\u00f5\u008a\u00fd\b/\u00f7\u00c7\u00edw\b\u00c74&X\u0097\u0011\u00e2\u000e \u0089}\u009d\u001a\u0014\u00dbc\u0001\u0094\u00c5\u00f0\u0006\u00f96\u0012\u0000Pª\u00f0_\u0084©\u0014W\u00faeP\u00e7\u00ca-\u00cdS\bXw¨PG\u00d1]\u0089\b{\u0014*\u00d9ªz\u00d6\u00d4\u0018K\u0016b\u009aE¨s\u0001¸´\u001bh\u00f0\u009b\u00e9°\\\"}\u00c3¢\u00e3\u00d2\b\u0018b&\u00d3L\r\u0090]\u00fd\u00c39,\u001f\u0005B2]L\u0081\u0091\u00eb\u0000B\u00ad\u00db\b\u00cdj\u001c\u0094\u009fz¿N\bV£\u00d7\u00ad\u00da\u00fd*\u001f ¡-\u00c4\u008a\u00fe\u009d\u00e2\u000f@\u0018\u00fc£\u00eaE\u0082<\u00da\u00cby\"§(\u0000ª\u000e[\u000e\u00e3\u0000n\u0011«\u0010\u00fa\u009a\u00e9\u00ce·.\u0082\u00c53\u00ebu\u00fe9o\u0096\u0095\u0010¬\u00e0\u0097\u007fh¥\u00e5\u0012Y\u00f8\u0099\u00c2\u008d \u00e8\n\b\u00ef\u00d5¼\u008c{8Y\u00eb\b\u009b\u0099&\u0017N;\u00f6\u0016\b\u0091¥\u0005\u00d6y{\u00c5±\u0010º{\u0001>\u00d3i\u00d3\u009f£\u009e²a\u00e8V°\u0089\b\u00c74&X\u0097\u0011\u00e2\u000e\u0010\u00d3\u00ed6W~\u001f\u0011\u00e5]\u00993º¬\u00e6\u00c2\u009d\u0010\u007fq\u008b¨h)\u0088\u0098Xr\u008d,r \u008e\u00fa\bp+H\u001d\\\u0016\u00cbt\u0010\u009aG\u00cb\u00e3\u00d8¨Q\u0086\u00fd.9¥¥\u00ad\u0097\u001c\u0010\u00e9\u00dc\u008b&#,¹\u00cf\u00d7\u00d1¤\u00cc\u00f7?\u0015\u00e6\b[\u00eb|\u00c7\u008f\u0093K5\u0010\u000fe\u00e9?\u0014 k\u0097H\u0016Y\u0017\t@\u001c\u00d8\b\u00f3\u00fb\u0003\u00d9\u00deq*\u00c5\u0018R[3t5 \u0088}~\u00cc\u0082y\u00c9s\u001c)\u0000i·\u009eP]©\u008b\b\u00ed\u00d4\u001a\u00f8\u008aº\u0005¸\bV£\u00d7\u00ad\u00da\u00fd*\u001f\u0010\r¹\u009f³°\u00df¦a1+\u001f\u0006\u00d7\u00c7/\u0082 4?\u00d6P<G\u009ch\u000f¢P\u0087#\u0090\u00ad\u00e7\u00d8&\u0088Z\u00c2\u00f9\u00d8^\u00c3\u00937^W\u000e2\u00ef\b\n\u0002\u00e1/\u0098\u0004\u0003\u00ed\u00105\u0017N\u009c\u00db\u00f8\u001c«\u00e4<µ|t\u00f6\u001b\u0082\b\u00ce-\u00cb\u00f8¥\u00fc\u00f1\u0019\u0018¦\u00f6\u00e5\"Z\u00ed\u00da>@\u00e9#BD\u001f\u00d1\u0099\u0090\u0003>¢½\u001b§\u0081 ¡-\u00c4\u008a\u00fe\u009d\u00e2\u000f\u008f\u00ec\u0096ZJ\u00c8_\u00dd\u00d0\u0095®\u00d6*\u0000\u00d1F·P\u009b\u00c1\u009c\u008d\u0005°\u0018´/\u0096I\u009a\u00f2¸\u00ef\u001e\u0094e\u00e6F$\u00f0l\u0012\u009d\u00e2\u00f6·\u00dc\u0014\t\u0018\u00e6\u00c6\u00ea\u00e9 W\u0091o\u00e0\u008a{½\u00c2\u009c®[\u0006\u00cf\u0012\u00d2\u008b\u008dSu ±°O\u0086´3L¡f\u0089=\u00c9G\u0087aX¹\u00e6\u000eª\u0086qgj*\u00e6A\u0011\u001fkª\u0014\u0018\u0082@k;\u001a\u00dd\u00ca\t_¤\u0004.C\u00963³E\u00ef\u00e5f@\u008b]\u00f8\u0010\u0085\u00e4¹\u0082\u00db\u008d«\u0015º\u00f1\u00cc\u00c8\u00f4;\u0090Y\u0018¤\u00f8\u001a¢\u00ce\u00e0\u00fb\u0091)\u0083\u0089b\u00e9\u00ca\u0014\u00c5\u0016\u00ea\u00d5\u008f\u001e\u00e7\u009b>\u0018¡-\u00c4\u008a\u00fe\u009d\u00e2\u000fx\u00e5¡\u00c5\u007fn0\u0088\u0000\u00e3\n7G4YI\u0010xU\u00d1\u00d6\b\u00d7¤({o\u00fe\u00e3·\u0013r2 ¡-\u00c4\u008a\u00fe\u009d\u00e2\u000fr\\\u00cb \u00eb\u00c1\r\u00fc\u0016\u0095\u0019M+º\u00da\u0002\u00d3\u009a\f\u00adJ\u00cb\u0080-\u0018!wF\u009d@X\u00ddfh\u00d8¶\u00c9\u00e03c9\u00fa\u00e0\u00d9º,\u00dfe\u00fb\b\u00c5\u0087l1&A\u00f7*\u0010|J\u00f4\u00ec\u00fc\u001b\n\u0004\u00d3\u00e2\u0096\u0016&¦\u00d6\u001b\u0010\u00faª\t\u00e3¬\u0005±T\f¾\u00c4\u001e\u0091°\u0003/\u0010\u009f\u00f1@±%3\u00fc\u00c9\u009c\u009a\u000b¦}1U,\u0010\n`nC´¡K\u000e\u0094\u009b\u00c6E}\u00cb\u000e·\u0010\n`nC´¡K\u000e\u0094\u009b\u00c6E}\u00cb\u000e·\u0010\u00d3>\u00d1 \u00e8i\u00cd£*\u008f=?\u00f4H\u00ffE\b\u0087\u00d4\u00fa~@<G\u0083\u0010¸BM\u0093\u00f0\u00f9¬\u0017¤\u00f1tºa¿8y\u0010\u008b!\u0084\u0081!\u00ea\u0082d\u00e7w\u00e2H7\u00ed²´\u0010\u00e9\u001eu'\u008d/¼\u0094yi\u0092§P\u00ef§\u00e8\u0010\u009aG\u00cb\u00e3\u00d8¨Q\u0086\u00fd.9¥¥\u00ad\u0097\u001c\b\u00e3n9\t{\u0097\u001cm\b=\u00db:6\u0003+/©\u00106\u00c7\u00d0\u0083\u00ea\u00c7\u00da\u0087P¼0\u0093=\u00e19\u00ea\b\u0091\u00c9\f\u00f3\u00f0V¥\u001a\bB9\u00017\u00ec¤x\u00c4\u0018°\u00ea»\u0097\t\u00e4\u00155\u0007¶X\u009d\u00cb\u00fb\u009cl\u00d1^\u00c03\u00f9j\u0019L\u0010\u00ec\u0084vc\u0019¾²\u0005\u009a.\u00e8\u00c4')9\u0097").length();
        int n4 = 56;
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
                            n3 = (s = "\u00f7\u0095\u0096\u00d6Fr*5\\\u0091\u009b®\u00d6\u0000\u00e7¡\u00184z¸\u00e6IP\u00fdma\u00c3ose¤\u00fe\u00e9+¸*\u0002P»\u008e;").length();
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
        Vulcan__F.Vulcan_a = new ArrayList();
        final List vulcan_a = Vulcan__F.Vulcan_a;
        final String[] b3 = Vulcan__F.b;
        vulcan_a.add(b3[86]);
        Vulcan__F.Vulcan_a.add(b3[41]);
        Vulcan__F.Vulcan_a.add(b3[42]);
        Vulcan__F.Vulcan_a.add(b3[17]);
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
