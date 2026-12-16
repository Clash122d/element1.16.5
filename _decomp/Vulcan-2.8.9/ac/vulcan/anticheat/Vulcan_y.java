// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.List;

public class Vulcan_y
{
    private static List Vulcan_r;
    private static Set Vulcan_c;
    private static final Map Vulcan_V;
    private static final Map Vulcan_U;
    private static final long a;
    private static final String[] b;
    
    public static Locale Vulcan_q(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_y.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    28: istore          4
        //    30: aload_1        
        //    31: iload           4
        //    33: ifeq            53
        //    36: ifnonnull       52
        //    39: goto            46
        //    42: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    45: athrow         
        //    46: aconst_null    
        //    47: areturn        
        //    48: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    51: athrow         
        //    52: aload_1        
        //    53: invokevirtual   java/lang/String.length:()I
        //    56: istore          5
        //    58: iload           5
        //    60: iload           4
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: ifle            72
        //    68: ifeq            172
        //    71: iconst_2       
        //    72: if_icmpeq       167
        //    75: goto            82
        //    78: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    81: athrow         
        //    82: iload           5
        //    84: iload           4
        //    86: ifeq            172
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    95: athrow         
        //    96: iconst_5       
        //    97: if_icmpeq       167
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   106: athrow         
        //   107: iload           5
        //   109: iload           4
        //   111: ifeq            172
        //   114: goto            121
        //   117: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   120: athrow         
        //   121: bipush          7
        //   123: if_icmpge       167
        //   126: goto            133
        //   129: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   132: athrow         
        //   133: new             Ljava/lang/IllegalArgumentException;
        //   136: dup            
        //   137: new             Ljava/lang/StringBuffer;
        //   140: dup            
        //   141: invokespecial   java/lang/StringBuffer.<init>:()V
        //   144: getstatic       ac/vulcan/anticheat/Vulcan_y.b:[Ljava/lang/String;
        //   147: iconst_0       
        //   148: aaload         
        //   149: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   152: aload_1        
        //   153: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   156: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   159: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   162: athrow         
        //   163: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   166: athrow         
        //   167: aload_1        
        //   168: iconst_0       
        //   169: invokevirtual   java/lang/String.charAt:(I)C
        //   172: istore          6
        //   174: aload_1        
        //   175: iconst_1       
        //   176: invokevirtual   java/lang/String.charAt:(I)C
        //   179: istore          7
        //   181: iload           6
        //   183: bipush          97
        //   185: iload           4
        //   187: lload_2        
        //   188: lconst_0       
        //   189: lcmp           
        //   190: iflt            219
        //   193: ifeq            217
        //   196: if_icmplt       302
        //   199: goto            206
        //   202: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   205: athrow         
        //   206: iload           6
        //   208: bipush          122
        //   210: goto            217
        //   213: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   216: athrow         
        //   217: iload           4
        //   219: lload_2        
        //   220: lconst_0       
        //   221: lcmp           
        //   222: iflt            251
        //   225: ifeq            249
        //   228: if_icmpgt       302
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   237: athrow         
        //   238: iload           7
        //   240: bipush          97
        //   242: goto            249
        //   245: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   248: athrow         
        //   249: iload           4
        //   251: lload_2        
        //   252: lconst_0       
        //   253: lcmp           
        //   254: iflt            283
        //   257: ifeq            281
        //   260: if_icmplt       302
        //   263: goto            270
        //   266: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   269: athrow         
        //   270: iload           7
        //   272: bipush          122
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   280: athrow         
        //   281: iload           4
        //   283: lload_2        
        //   284: lconst_0       
        //   285: lcmp           
        //   286: iflt            347
        //   289: ifeq            339
        //   292: if_icmple       336
        //   295: goto            302
        //   298: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   301: athrow         
        //   302: new             Ljava/lang/IllegalArgumentException;
        //   305: dup            
        //   306: new             Ljava/lang/StringBuffer;
        //   309: dup            
        //   310: invokespecial   java/lang/StringBuffer.<init>:()V
        //   313: getstatic       ac/vulcan/anticheat/Vulcan_y.b:[Ljava/lang/String;
        //   316: iconst_1       
        //   317: aaload         
        //   318: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   321: aload_1        
        //   322: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   325: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   328: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   331: athrow         
        //   332: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   335: athrow         
        //   336: iload           5
        //   338: iconst_2       
        //   339: lload_2        
        //   340: lconst_0       
        //   341: lcmp           
        //   342: ifle            400
        //   345: iload           4
        //   347: ifeq            400
        //   350: if_icmpne       375
        //   353: goto            360
        //   356: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   359: athrow         
        //   360: new             Ljava/util/Locale;
        //   363: dup            
        //   364: aload_1        
        //   365: ldc             ""
        //   367: invokespecial   java/util/Locale.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   370: areturn        
        //   371: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   374: athrow         
        //   375: aload_1        
        //   376: iconst_2       
        //   377: invokevirtual   java/lang/String.charAt:(I)C
        //   380: iload           4
        //   382: lload_2        
        //   383: lconst_0       
        //   384: lcmp           
        //   385: ifle            393
        //   388: ifeq            442
        //   391: bipush          95
        //   393: goto            400
        //   396: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   399: athrow         
        //   400: if_icmpeq       437
        //   403: new             Ljava/lang/IllegalArgumentException;
        //   406: dup            
        //   407: new             Ljava/lang/StringBuffer;
        //   410: dup            
        //   411: invokespecial   java/lang/StringBuffer.<init>:()V
        //   414: getstatic       ac/vulcan/anticheat/Vulcan_y.b:[Ljava/lang/String;
        //   417: iconst_1       
        //   418: aaload         
        //   419: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   422: aload_1        
        //   423: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   426: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   429: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   432: athrow         
        //   433: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   436: athrow         
        //   437: aload_1        
        //   438: iconst_3       
        //   439: invokevirtual   java/lang/String.charAt:(I)C
        //   442: istore          8
        //   444: iload           8
        //   446: iload           4
        //   448: lload_2        
        //   449: lconst_0       
        //   450: lcmp           
        //   451: ifle            459
        //   454: ifeq            499
        //   457: bipush          95
        //   459: if_icmpne       494
        //   462: goto            469
        //   465: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   468: athrow         
        //   469: new             Ljava/util/Locale;
        //   472: dup            
        //   473: aload_1        
        //   474: iconst_0       
        //   475: iconst_2       
        //   476: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   479: ldc             ""
        //   481: aload_1        
        //   482: iconst_4       
        //   483: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   486: invokespecial   java/util/Locale.<init>:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   489: areturn        
        //   490: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   493: athrow         
        //   494: aload_1        
        //   495: iconst_4       
        //   496: invokevirtual   java/lang/String.charAt:(I)C
        //   499: istore          9
        //   501: iload           8
        //   503: bipush          65
        //   505: iload           4
        //   507: lload_2        
        //   508: lconst_0       
        //   509: lcmp           
        //   510: iflt            539
        //   513: ifeq            537
        //   516: if_icmplt       622
        //   519: goto            526
        //   522: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   525: athrow         
        //   526: iload           8
        //   528: bipush          90
        //   530: goto            537
        //   533: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   536: athrow         
        //   537: iload           4
        //   539: lload_2        
        //   540: lconst_0       
        //   541: lcmp           
        //   542: iflt            571
        //   545: ifeq            569
        //   548: if_icmpgt       622
        //   551: goto            558
        //   554: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   557: athrow         
        //   558: iload           9
        //   560: bipush          65
        //   562: goto            569
        //   565: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   568: athrow         
        //   569: iload           4
        //   571: lload_2        
        //   572: lconst_0       
        //   573: lcmp           
        //   574: iflt            603
        //   577: ifeq            601
        //   580: if_icmplt       622
        //   583: goto            590
        //   586: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   589: athrow         
        //   590: iload           9
        //   592: bipush          90
        //   594: goto            601
        //   597: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   600: athrow         
        //   601: iload           4
        //   603: lload_2        
        //   604: lconst_0       
        //   605: lcmp           
        //   606: iflt            667
        //   609: ifeq            659
        //   612: if_icmple       656
        //   615: goto            622
        //   618: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   621: athrow         
        //   622: new             Ljava/lang/IllegalArgumentException;
        //   625: dup            
        //   626: new             Ljava/lang/StringBuffer;
        //   629: dup            
        //   630: invokespecial   java/lang/StringBuffer.<init>:()V
        //   633: getstatic       ac/vulcan/anticheat/Vulcan_y.b:[Ljava/lang/String;
        //   636: iconst_1       
        //   637: aaload         
        //   638: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   641: aload_1        
        //   642: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   645: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   648: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   651: athrow         
        //   652: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   655: athrow         
        //   656: iload           5
        //   658: iconst_5       
        //   659: lload_2        
        //   660: lconst_0       
        //   661: lcmp           
        //   662: iflt            711
        //   665: iload           4
        //   667: ifeq            711
        //   670: if_icmpne       704
        //   673: goto            680
        //   676: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   679: athrow         
        //   680: new             Ljava/util/Locale;
        //   683: dup            
        //   684: aload_1        
        //   685: iconst_0       
        //   686: iconst_2       
        //   687: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   690: aload_1        
        //   691: iconst_3       
        //   692: iconst_5       
        //   693: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   696: invokespecial   java/util/Locale.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   699: areturn        
        //   700: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   703: athrow         
        //   704: aload_1        
        //   705: iconst_5       
        //   706: invokevirtual   java/lang/String.charAt:(I)C
        //   709: bipush          95
        //   711: if_icmpeq       748
        //   714: new             Ljava/lang/IllegalArgumentException;
        //   717: dup            
        //   718: new             Ljava/lang/StringBuffer;
        //   721: dup            
        //   722: invokespecial   java/lang/StringBuffer.<init>:()V
        //   725: getstatic       ac/vulcan/anticheat/Vulcan_y.b:[Ljava/lang/String;
        //   728: iconst_1       
        //   729: aaload         
        //   730: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   733: aload_1        
        //   734: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   737: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   740: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   743: athrow         
        //   744: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   747: athrow         
        //   748: new             Ljava/util/Locale;
        //   751: dup            
        //   752: aload_1        
        //   753: iconst_0       
        //   754: iconst_2       
        //   755: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   758: aload_1        
        //   759: iconst_3       
        //   760: iconst_5       
        //   761: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   764: aload_1        
        //   765: bipush          6
        //   767: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   770: invokespecial   java/util/Locale.<init>:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   773: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  30     39     42     46     Ljava/lang/IllegalArgumentException;
        //  36     48     48     52     Ljava/lang/IllegalArgumentException;
        //  58     75     78     82     Ljava/lang/IllegalArgumentException;
        //  71     89     92     96     Ljava/lang/IllegalArgumentException;
        //  82     100    103    107    Ljava/lang/IllegalArgumentException;
        //  96     114    117    121    Ljava/lang/IllegalArgumentException;
        //  107    126    129    133    Ljava/lang/IllegalArgumentException;
        //  121    163    163    167    Ljava/lang/IllegalArgumentException;
        //  181    199    202    206    Ljava/lang/IllegalArgumentException;
        //  196    210    213    217    Ljava/lang/IllegalArgumentException;
        //  217    231    234    238    Ljava/lang/IllegalArgumentException;
        //  228    242    245    249    Ljava/lang/IllegalArgumentException;
        //  249    263    266    270    Ljava/lang/IllegalArgumentException;
        //  260    274    277    281    Ljava/lang/IllegalArgumentException;
        //  281    295    298    302    Ljava/lang/IllegalArgumentException;
        //  292    332    332    336    Ljava/lang/IllegalArgumentException;
        //  339    353    356    360    Ljava/lang/IllegalArgumentException;
        //  350    371    371    375    Ljava/lang/IllegalArgumentException;
        //  375    393    396    400    Ljava/lang/IllegalArgumentException;
        //  400    433    433    437    Ljava/lang/IllegalArgumentException;
        //  444    462    465    469    Ljava/lang/IllegalArgumentException;
        //  457    490    490    494    Ljava/lang/IllegalArgumentException;
        //  501    519    522    526    Ljava/lang/IllegalArgumentException;
        //  516    530    533    537    Ljava/lang/IllegalArgumentException;
        //  537    551    554    558    Ljava/lang/IllegalArgumentException;
        //  548    562    565    569    Ljava/lang/IllegalArgumentException;
        //  569    583    586    590    Ljava/lang/IllegalArgumentException;
        //  580    594    597    601    Ljava/lang/IllegalArgumentException;
        //  601    615    618    622    Ljava/lang/IllegalArgumentException;
        //  612    652    652    656    Ljava/lang/IllegalArgumentException;
        //  659    673    676    680    Ljava/lang/IllegalArgumentException;
        //  670    700    700    704    Ljava/lang/IllegalArgumentException;
        //  711    744    744    748    Ljava/lang/IllegalArgumentException;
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
    
    public static List Vulcan_h(final Object[] array) {
        final long longValue = (long)array[0];
        final Locale locale = (Locale)array[1];
        return Vulcan_i(new Object[] { new Long(Vulcan_y.a ^ longValue ^ 0x3B18BA5F9827L), locale, locale });
    }
    
    public static List Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final Locale locale = (Locale)array[1];
        final Locale locale2 = (Locale)array[2];
        final long n = Vulcan_y.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final ArrayList list = new ArrayList(4);
        final boolean b = vulcan_t;
        Label_0213: {
            int n3 = 0;
            Label_0193: {
                Label_0165: {
                    int length = 0;
                    Label_0144: {
                        boolean b2 = false;
                        Label_0107: {
                            int n2 = 0;
                            Label_0080: {
                                Locale locale4 = null;
                                Label_0063: {
                                    Locale locale3;
                                    try {
                                        locale3 = (locale4 = locale);
                                        if (!b) {
                                            break Label_0080;
                                        }
                                        if (locale3 != null) {
                                            break Label_0063;
                                        }
                                        return Collections.unmodifiableList((List<?>)list);
                                    }
                                    catch (final IllegalArgumentException ex) {
                                        throw a(ex);
                                    }
                                    try {
                                        if (locale3 == null) {
                                            return Collections.unmodifiableList((List<?>)list);
                                        }
                                        list.add(locale);
                                        locale4 = locale;
                                    }
                                    catch (final IllegalArgumentException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                try {
                                    n2 = (length = (n3 = locale4.getVariant().length()));
                                    b2 = b;
                                    if (n < 0L) {
                                        break Label_0144;
                                    }
                                    if (!b2) {
                                        break Label_0144;
                                    }
                                    if (n2 > 0) {
                                        break Label_0107;
                                    }
                                    break Label_0107;
                                }
                                catch (final IllegalArgumentException ex3) {
                                    throw a(ex3);
                                }
                            }
                            try {
                                if (n2 > 0) {
                                    list.add(new Locale(locale.getLanguage(), locale.getCountry()));
                                }
                            }
                            catch (final IllegalArgumentException ex4) {
                                throw a(ex4);
                            }
                        }
                        n3 = (length = locale.getCountry().length());
                        try {
                            if (n < 0L) {
                                break Label_0213;
                            }
                            if (!b2) {
                                break Label_0213;
                            }
                            if (length > 0) {
                                break Label_0165;
                            }
                            break Label_0193;
                        }
                        catch (final IllegalArgumentException ex5) {
                            throw a(ex5);
                        }
                    }
                    try {
                        if (length > 0) {
                            list.add(new Locale(locale.getLanguage(), ""));
                        }
                    }
                    catch (final IllegalArgumentException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    final List<Object> unmodifiableList;
                    final ArrayList list2 = (ArrayList)(unmodifiableList = list);
                    if (!b) {
                        return unmodifiableList;
                    }
                    n3 = (list2.contains(locale2) ? 1 : 0);
                }
                catch (final IllegalArgumentException ex7) {
                    throw a(ex7);
                }
            }
            try {
                if (n >= 0L) {
                    if (n3 == 0) {
                        list.add(locale2);
                    }
                }
            }
            catch (final IllegalArgumentException ex8) {
                throw a(ex8);
            }
        }
        return Collections.unmodifiableList((List<?>)list);
    }
    
    public static List Vulcan_n(final Object[] array) {
        final long value = Vulcan_y.a ^ (long)array[0] ^ 0x5E4F4820D3ADL;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0049: {
            List list;
            try {
                final List list2;
                list = (list2 = Vulcan_y.Vulcan_r);
                if (vulcan_P) {
                    return list2;
                }
                if (list == null) {
                    break Label_0049;
                }
                return Vulcan_y.Vulcan_r;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (list == null) {
                    Vulcan_R(new Object[] { new Long(value) });
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_y.Vulcan_r;
    }
    
    private static synchronized void Vulcan_R(final Object[] array) {
        final long n = Vulcan_y.a ^ (long)array[0];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        List<Locale> list2 = null;
        Label_0039: {
            List list;
            try {
                list = (list2 = Vulcan_y.Vulcan_r);
                if (!vulcan_t) {
                    break Label_0039;
                }
                if (list == null) {
                    break Label_0039;
                }
                return;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (list != null) {
                    return;
                }
                list2 = Arrays.asList(Locale.getAvailableLocales());
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Vulcan_y.Vulcan_r = Collections.unmodifiableList((List<?>)list2);
    }
    
    public static Set Vulcan_u(final Object[] array) {
        final long value = ((long)(int)array[0] << 48 | (long)(int)array[1] << 48 >>> 16 | (long)(int)array[2] << 32 >>> 32) ^ Vulcan_y.a ^ 0x47919F9CB345L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0094: {
            Set set;
            try {
                final Set set2;
                set = (set2 = Vulcan_y.Vulcan_c);
                if (!vulcan_t) {
                    return set2;
                }
                if (set == null) {
                    break Label_0094;
                }
                return Vulcan_y.Vulcan_c;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (set == null) {
                    Vulcan_C(new Object[] { new Long(value) });
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_y.Vulcan_c;
    }
    
    private static synchronized void Vulcan_C(final Object[] array) {
        final long value = Vulcan_y.a ^ (long)array[0] ^ 0x695D82EDF958L;
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Set<Object> vulcan_c = null;
        Label_0049: {
            Set set;
            try {
                set = (vulcan_c = Vulcan_y.Vulcan_c);
                if (vulcan_P) {
                    break Label_0049;
                }
                if (set == null) {
                    break Label_0049;
                }
                return;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (set != null) {
                    return;
                }
                vulcan_c = Collections.unmodifiableSet((Set<?>)new HashSet<Object>(Vulcan_n(new Object[] { new Long(value) })));
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        Vulcan_y.Vulcan_c = vulcan_c;
    }
    
    public static boolean Vulcan_c(final Object[] array) {
        return Vulcan_n(new Object[] { new Long(Vulcan_y.a ^ (long)array[1] ^ 0x497FA0F3DAA2L) }).contains(array[0]);
    }
    
    public static List Vulcan_W(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_y.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          46497180553777
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_y.Vulcan_V:Ljava/util/Map;
        //    40: aload_3        
        //    41: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    46: checkcast       Ljava/util/List;
        //    49: astore          7
        //    51: istore          6
        //    53: aload           7
        //    55: iload           6
        //    57: ifeq            285
        //    60: ifnonnull       283
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    69: athrow         
        //    70: aload_3        
        //    71: ifnull          266
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    80: athrow         
        //    81: new             Ljava/util/ArrayList;
        //    84: dup            
        //    85: invokespecial   java/util/ArrayList.<init>:()V
        //    88: astore          7
        //    90: lload           4
        //    92: iconst_1       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: new             Ljava/lang/Long;
        //   102: dup_x2         
        //   103: dup_x2         
        //   104: pop            
        //   105: invokespecial   java/lang/Long.<init>:(J)V
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_y.Vulcan_n:([Ljava/lang/Object;)Ljava/util/List;
        //   114: astore          8
        //   116: iconst_0       
        //   117: istore          9
        //   119: iload           9
        //   121: aload           8
        //   123: invokeinterface java/util/List.size:()I
        //   128: if_icmpge       242
        //   131: aload           8
        //   133: iload           9
        //   135: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   140: checkcast       Ljava/util/Locale;
        //   143: astore          10
        //   145: iload           6
        //   147: lload_1        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: iflt            239
        //   153: ifeq            237
        //   156: aload_3        
        //   157: iload           6
        //   159: ifeq            282
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   168: athrow         
        //   169: aload           10
        //   171: invokevirtual   java/util/Locale.getCountry:()Ljava/lang/String;
        //   174: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   177: ifeq            234
        //   180: goto            187
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   186: athrow         
        //   187: aload           10
        //   189: invokevirtual   java/util/Locale.getVariant:()Ljava/lang/String;
        //   192: invokevirtual   java/lang/String.length:()I
        //   195: iload           6
        //   197: ifeq            233
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   206: athrow         
        //   207: ifne            234
        //   210: goto            217
        //   213: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   216: athrow         
        //   217: aload           7
        //   219: aload           10
        //   221: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   226: goto            233
        //   229: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   232: athrow         
        //   233: pop            
        //   234: iinc            9, 1
        //   237: iload           6
        //   239: ifne            119
        //   242: aload           7
        //   244: invokestatic    java/util/Collections.unmodifiableList:(Ljava/util/List;)Ljava/util/List;
        //   247: lload_1        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: iflt            269
        //   253: astore          7
        //   255: lload_1        
        //   256: lconst_0       
        //   257: lcmp           
        //   258: ifle            283
        //   261: iload           6
        //   263: ifne            271
        //   266: getstatic       java/util/Collections.EMPTY_LIST:Ljava/util/List;
        //   269: astore          7
        //   271: getstatic       ac/vulcan/anticheat/Vulcan_y.Vulcan_V:Ljava/util/Map;
        //   274: aload_3        
        //   275: aload           7
        //   277: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   282: pop            
        //   283: aload           7
        //   285: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  53     63     66     70     Ljava/lang/IllegalArgumentException;
        //  60     74     77     81     Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  156    180    183    187    Ljava/lang/IllegalArgumentException;
        //  169    200    203    207    Ljava/lang/IllegalArgumentException;
        //  187    210    213    217    Ljava/lang/IllegalArgumentException;
        //  207    226    229    233    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0169:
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
    
    public static List Vulcan_c(final Object[] p0) {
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
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_y.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: lload_1        
        //    26: dup2           
        //    27: ldc2_w          22832066856703
        //    30: lxor           
        //    31: lstore          4
        //    33: pop2           
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    37: getstatic       ac/vulcan/anticheat/Vulcan_y.Vulcan_U:Ljava/util/Map;
        //    40: aload_3        
        //    41: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    46: checkcast       Ljava/util/List;
        //    49: astore          7
        //    51: istore          6
        //    53: aload           7
        //    55: iload           6
        //    57: ifeq            321
        //    60: ifnonnull       319
        //    63: goto            70
        //    66: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    69: athrow         
        //    70: aload_3        
        //    71: ifnull          302
        //    74: goto            81
        //    77: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    80: athrow         
        //    81: new             Ljava/util/ArrayList;
        //    84: dup            
        //    85: invokespecial   java/util/ArrayList.<init>:()V
        //    88: astore          7
        //    90: lload           4
        //    92: iconst_1       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: new             Ljava/lang/Long;
        //   102: dup_x2         
        //   103: dup_x2         
        //   104: pop            
        //   105: invokespecial   java/lang/Long.<init>:(J)V
        //   108: iconst_0       
        //   109: swap           
        //   110: aastore        
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_y.Vulcan_n:([Ljava/lang/Object;)Ljava/util/List;
        //   114: astore          8
        //   116: iconst_0       
        //   117: istore          9
        //   119: iload           9
        //   121: aload           8
        //   123: invokeinterface java/util/List.size:()I
        //   128: if_icmpge       278
        //   131: aload           8
        //   133: iload           9
        //   135: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   140: checkcast       Ljava/util/Locale;
        //   143: astore          10
        //   145: iload           6
        //   147: lload_1        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: iflt            275
        //   153: ifeq            273
        //   156: aload_3        
        //   157: iload           6
        //   159: ifeq            318
        //   162: goto            169
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   168: athrow         
        //   169: aload           10
        //   171: invokevirtual   java/util/Locale.getLanguage:()Ljava/lang/String;
        //   174: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   177: ifeq            270
        //   180: goto            187
        //   183: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   186: athrow         
        //   187: aload           10
        //   189: invokevirtual   java/util/Locale.getCountry:()Ljava/lang/String;
        //   192: invokevirtual   java/lang/String.length:()I
        //   195: iload           6
        //   197: lload_1        
        //   198: lconst_0       
        //   199: lcmp           
        //   200: iflt            240
        //   203: ifeq            238
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   212: athrow         
        //   213: ifeq            270
        //   216: goto            223
        //   219: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   222: athrow         
        //   223: aload           10
        //   225: invokevirtual   java/util/Locale.getVariant:()Ljava/lang/String;
        //   228: invokevirtual   java/lang/String.length:()I
        //   231: goto            238
        //   234: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   237: athrow         
        //   238: iload           6
        //   240: ifeq            269
        //   243: ifne            270
        //   246: goto            253
        //   249: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   252: athrow         
        //   253: aload           7
        //   255: aload           10
        //   257: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   262: goto            269
        //   265: invokestatic    ac/vulcan/anticheat/Vulcan_y.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   268: athrow         
        //   269: pop            
        //   270: iinc            9, 1
        //   273: iload           6
        //   275: ifne            119
        //   278: aload           7
        //   280: invokestatic    java/util/Collections.unmodifiableList:(Ljava/util/List;)Ljava/util/List;
        //   283: lload_1        
        //   284: lconst_0       
        //   285: lcmp           
        //   286: ifle            305
        //   289: astore          7
        //   291: lload_1        
        //   292: lconst_0       
        //   293: lcmp           
        //   294: iflt            319
        //   297: iload           6
        //   299: ifne            307
        //   302: getstatic       java/util/Collections.EMPTY_LIST:Ljava/util/List;
        //   305: astore          7
        //   307: getstatic       ac/vulcan/anticheat/Vulcan_y.Vulcan_U:Ljava/util/Map;
        //   310: aload_3        
        //   311: aload           7
        //   313: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   318: pop            
        //   319: aload           7
        //   321: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  53     63     66     70     Ljava/lang/IllegalArgumentException;
        //  60     74     77     81     Ljava/lang/IllegalArgumentException;
        //  145    162    165    169    Ljava/lang/IllegalArgumentException;
        //  156    180    183    187    Ljava/lang/IllegalArgumentException;
        //  169    206    209    213    Ljava/lang/IllegalArgumentException;
        //  187    216    219    223    Ljava/lang/IllegalArgumentException;
        //  213    231    234    238    Ljava/lang/IllegalArgumentException;
        //  238    246    249    253    Ljava/lang/IllegalArgumentException;
        //  243    262    265    269    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0169:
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
        a = Vulcan_a.a(-6376727727842050751L, 8810493023924441320L, null).a(273817649015121L);
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "vk\u0005cf:\u0007\u001fi\u001cak?\u0006\u001fc\u001cpg2\u0017\u0005%\u0017vk\u0005cf:\u0007\u001fi\u001cak?\u0006\u001fc\u001cpg2\u0017\u0005%").length();
        int char1 = 23;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 117);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 74;
                            case 1 -> 112;
                            case 2 -> 6;
                            case 3 -> 119;
                            case 4 -> 127;
                            case 5 -> 38;
                            default -> 22;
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
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b2;
        Vulcan_V = Collections.synchronizedMap(new HashMap<Object, Object>());
        Vulcan_U = Collections.synchronizedMap(new HashMap<Object, Object>());
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
