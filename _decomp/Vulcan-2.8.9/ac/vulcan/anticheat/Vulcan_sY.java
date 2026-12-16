// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.Serializable;

public final class Vulcan_sY extends Vulcan_si implements Serializable
{
    private static final long serialVersionUID = 71849363892710L;
    private final Number Vulcan_Y;
    private final Number Vulcan_e;
    private transient int Vulcan_k;
    private transient String Vulcan_l;
    private static final long a;
    private static final String[] d;
    
    public Vulcan_sY(final Number p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          59842453634373
        //     6: lxor           
        //     7: lstore_2       
        //     8: aload_0        
        //     9: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    12: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    15: aload_0        
        //    16: iconst_0       
        //    17: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_k:I
        //    20: astore          4
        //    22: aload_0        
        //    23: aconst_null    
        //    24: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_l:Ljava/lang/String;
        //    27: aload_1        
        //    28: aload           4
        //    30: ifnonnull       62
        //    33: ifnonnull       61
        //    36: goto            43
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    42: athrow         
        //    43: new             Ljava/lang/IllegalArgumentException;
        //    46: dup            
        //    47: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //    50: bipush          6
        //    52: aaload         
        //    53: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    56: athrow         
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    60: athrow         
        //    61: aload_1        
        //    62: instanceof      Ljava/lang/Comparable;
        //    65: aload           4
        //    67: ifnonnull       102
        //    70: ifne            98
        //    73: goto            80
        //    76: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    79: athrow         
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //    87: bipush          8
        //    89: aaload         
        //    90: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    93: athrow         
        //    94: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    97: athrow         
        //    98: aload_1        
        //    99: instanceof      Ljava/lang/Double;
        //   102: aload           4
        //   104: ifnonnull       167
        //   107: ifeq            163
        //   110: goto            117
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   116: athrow         
        //   117: aload_1        
        //   118: checkcast       Ljava/lang/Double;
        //   121: invokevirtual   java/lang/Double.isNaN:()Z
        //   124: aload           4
        //   126: ifnonnull       167
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   135: athrow         
        //   136: ifeq            163
        //   139: goto            146
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   145: athrow         
        //   146: new             Ljava/lang/IllegalArgumentException;
        //   149: dup            
        //   150: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   153: iconst_5       
        //   154: aaload         
        //   155: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   158: athrow         
        //   159: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   162: athrow         
        //   163: aload_1        
        //   164: instanceof      Ljava/lang/Float;
        //   167: aload           4
        //   169: ifnonnull       196
        //   172: ifeq            216
        //   175: goto            182
        //   178: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   181: athrow         
        //   182: aload_1        
        //   183: checkcast       Ljava/lang/Float;
        //   186: invokevirtual   java/lang/Float.isNaN:()Z
        //   189: goto            196
        //   192: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   195: athrow         
        //   196: ifeq            216
        //   199: new             Ljava/lang/IllegalArgumentException;
        //   202: dup            
        //   203: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   206: iconst_3       
        //   207: aaload         
        //   208: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   211: athrow         
        //   212: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   215: athrow         
        //   216: aload_0        
        //   217: aload_1        
        //   218: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_Y:Ljava/lang/Number;
        //   221: aload_0        
        //   222: aload_1        
        //   223: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_e:Ljava/lang/Number;
        //   226: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  22     36     39     43     Ljava/lang/IllegalArgumentException;
        //  33     57     57     61     Ljava/lang/IllegalArgumentException;
        //  62     73     76     80     Ljava/lang/IllegalArgumentException;
        //  70     94     94     98     Ljava/lang/IllegalArgumentException;
        //  102    110    113    117    Ljava/lang/IllegalArgumentException;
        //  107    129    132    136    Ljava/lang/IllegalArgumentException;
        //  117    139    142    146    Ljava/lang/IllegalArgumentException;
        //  136    159    159    163    Ljava/lang/IllegalArgumentException;
        //  167    175    178    182    Ljava/lang/IllegalArgumentException;
        //  172    189    192    196    Ljava/lang/IllegalArgumentException;
        //  196    212    212    216    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0117:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public Vulcan_sY(final Number p0, final Number p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          117832471770559
        //     6: lxor           
        //     7: lstore_3       
        //     8: aload_0        
        //     9: invokespecial   ac/vulcan/anticheat/Vulcan_si.<init>:()V
        //    12: invokestatic    ac/vulcan/anticheat/Vulcan_si.Vulcan_t:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    15: aload_0        
        //    16: iconst_0       
        //    17: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_k:I
        //    20: astore          5
        //    22: aload_0        
        //    23: aconst_null    
        //    24: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_l:Ljava/lang/String;
        //    27: aload_1        
        //    28: aload           5
        //    30: ifnonnull       44
        //    33: ifnull          59
        //    36: goto            43
        //    39: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    42: athrow         
        //    43: aload_2        
        //    44: aload           5
        //    46: ifnonnull       77
        //    49: ifnonnull       76
        //    52: goto            59
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    58: athrow         
        //    59: new             Ljava/lang/IllegalArgumentException;
        //    62: dup            
        //    63: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //    66: iconst_2       
        //    67: aaload         
        //    68: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    71: athrow         
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    75: athrow         
        //    76: aload_1        
        //    77: aload           5
        //    79: ifnonnull       118
        //    82: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    85: aload_2        
        //    86: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    89: if_acmpeq       117
        //    92: goto            99
        //    95: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    98: athrow         
        //    99: new             Ljava/lang/IllegalArgumentException;
        //   102: dup            
        //   103: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   106: bipush          7
        //   108: aaload         
        //   109: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   112: athrow         
        //   113: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   116: athrow         
        //   117: aload_1        
        //   118: instanceof      Ljava/lang/Comparable;
        //   121: aload           5
        //   123: ifnonnull       157
        //   126: ifne            153
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   135: athrow         
        //   136: new             Ljava/lang/IllegalArgumentException;
        //   139: dup            
        //   140: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   143: iconst_4       
        //   144: aaload         
        //   145: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   148: athrow         
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   152: athrow         
        //   153: aload_1        
        //   154: instanceof      Ljava/lang/Double;
        //   157: aload           5
        //   159: ifnonnull       251
        //   162: ifeq            247
        //   165: goto            172
        //   168: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   171: athrow         
        //   172: aload_1        
        //   173: checkcast       Ljava/lang/Double;
        //   176: invokevirtual   java/lang/Double.isNaN:()Z
        //   179: aload           5
        //   181: ifnonnull       215
        //   184: goto            191
        //   187: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   190: athrow         
        //   191: ifne            230
        //   194: goto            201
        //   197: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   200: athrow         
        //   201: aload_2        
        //   202: checkcast       Ljava/lang/Double;
        //   205: invokevirtual   java/lang/Double.isNaN:()Z
        //   208: goto            215
        //   211: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   214: athrow         
        //   215: aload           5
        //   217: ifnonnull       351
        //   220: ifeq            341
        //   223: goto            230
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   229: athrow         
        //   230: new             Ljava/lang/IllegalArgumentException;
        //   233: dup            
        //   234: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   237: iconst_3       
        //   238: aaload         
        //   239: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   242: athrow         
        //   243: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   246: athrow         
        //   247: aload_1        
        //   248: instanceof      Ljava/lang/Float;
        //   251: aload           5
        //   253: ifnonnull       351
        //   256: ifeq            341
        //   259: goto            266
        //   262: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   265: athrow         
        //   266: aload_1        
        //   267: checkcast       Ljava/lang/Float;
        //   270: invokevirtual   java/lang/Float.isNaN:()Z
        //   273: aload           5
        //   275: ifnonnull       309
        //   278: goto            285
        //   281: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   284: athrow         
        //   285: ifne            324
        //   288: goto            295
        //   291: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   294: athrow         
        //   295: aload_2        
        //   296: checkcast       Ljava/lang/Float;
        //   299: invokevirtual   java/lang/Float.isNaN:()Z
        //   302: goto            309
        //   305: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   308: athrow         
        //   309: aload           5
        //   311: ifnonnull       351
        //   314: ifeq            341
        //   317: goto            324
        //   320: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   323: athrow         
        //   324: new             Ljava/lang/IllegalArgumentException;
        //   327: dup            
        //   328: getstatic       ac/vulcan/anticheat/Vulcan_sY.d:[Ljava/lang/String;
        //   331: iconst_3       
        //   332: aaload         
        //   333: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   336: athrow         
        //   337: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   340: athrow         
        //   341: aload_1        
        //   342: checkcast       Ljava/lang/Comparable;
        //   345: aload_2        
        //   346: invokeinterface java/lang/Comparable.compareTo:(Ljava/lang/Object;)I
        //   351: istore          6
        //   353: iload           6
        //   355: aload           5
        //   357: ifnonnull       401
        //   360: ifne            392
        //   363: goto            370
        //   366: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   369: athrow         
        //   370: aload_0        
        //   371: aload_1        
        //   372: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_Y:Ljava/lang/Number;
        //   375: aload_0        
        //   376: aload_1        
        //   377: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_e:Ljava/lang/Number;
        //   380: aload           5
        //   382: ifnull          443
        //   385: goto            392
        //   388: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   391: athrow         
        //   392: iload           6
        //   394: goto            401
        //   397: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   400: athrow         
        //   401: ifle            426
        //   404: aload_0        
        //   405: aload_2        
        //   406: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_Y:Ljava/lang/Number;
        //   409: aload_0        
        //   410: aload_1        
        //   411: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_e:Ljava/lang/Number;
        //   414: aload           5
        //   416: ifnull          443
        //   419: goto            426
        //   422: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   425: athrow         
        //   426: aload_0        
        //   427: aload_1        
        //   428: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_Y:Ljava/lang/Number;
        //   431: aload_0        
        //   432: aload_2        
        //   433: putfield        ac/vulcan/anticheat/Vulcan_sY.Vulcan_e:Ljava/lang/Number;
        //   436: goto            443
        //   439: invokestatic    ac/vulcan/anticheat/Vulcan_sY.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   442: athrow         
        //   443: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  22     36     39     43     Ljava/lang/IllegalArgumentException;
        //  44     52     55     59     Ljava/lang/IllegalArgumentException;
        //  49     72     72     76     Ljava/lang/IllegalArgumentException;
        //  77     92     95     99     Ljava/lang/IllegalArgumentException;
        //  82     113    113    117    Ljava/lang/IllegalArgumentException;
        //  118    129    132    136    Ljava/lang/IllegalArgumentException;
        //  126    149    149    153    Ljava/lang/IllegalArgumentException;
        //  157    165    168    172    Ljava/lang/IllegalArgumentException;
        //  162    184    187    191    Ljava/lang/IllegalArgumentException;
        //  172    194    197    201    Ljava/lang/IllegalArgumentException;
        //  191    208    211    215    Ljava/lang/IllegalArgumentException;
        //  215    223    226    230    Ljava/lang/IllegalArgumentException;
        //  220    243    243    247    Ljava/lang/IllegalArgumentException;
        //  251    259    262    266    Ljava/lang/IllegalArgumentException;
        //  256    278    281    285    Ljava/lang/IllegalArgumentException;
        //  266    288    291    295    Ljava/lang/IllegalArgumentException;
        //  285    302    305    309    Ljava/lang/IllegalArgumentException;
        //  309    317    320    324    Ljava/lang/IllegalArgumentException;
        //  314    337    337    341    Ljava/lang/IllegalArgumentException;
        //  353    363    366    370    Ljava/lang/IllegalArgumentException;
        //  360    385    388    392    Ljava/lang/IllegalArgumentException;
        //  370    394    397    401    Ljava/lang/IllegalArgumentException;
        //  401    419    422    426    Ljava/lang/IllegalArgumentException;
        //  404    436    439    443    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public Number Vulcan_l(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_Y;
    }
    
    public Number Vulcan_d(final Object[] array) {
        ((Long)array[0]).longValue();
        return this.Vulcan_e;
    }
    
    public boolean Vulcan_D(final Object[] array) {
        final Number n = (Number)array[0];
        final long longValue = (long)array[1];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Number vulcan_Y = null;
        Label_0102: {
            Label_0081: {
                Object o = null;
                Label_0056: {
                    AbstractCheck[] array2 = null;
                    Label_0054: {
                        Number n2;
                        try {
                            n2 = (Number)(o = (vulcan_Y = n));
                            array2 = vulcan_t;
                            if (longValue < 0L) {
                                break Label_0056;
                            }
                            if (array2 != null) {
                                break Label_0056;
                            }
                            if (n2 == null) {
                                return false;
                            }
                            break Label_0054;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 == null) {
                                return false;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    vulcan_Y = (Number)(o = n);
                    try {
                        if (array2 != null) {
                            break Label_0102;
                        }
                        final Class<? extends Comparable> clazz = ((Comparable<Number>)o).getClass();
                        final Vulcan_sY vulcan_sY = this;
                        final Number n3 = vulcan_sY.Vulcan_Y;
                        final Class<? extends Number> clazz2 = n3.getClass();
                        if (clazz != clazz2) {
                            break Label_0081;
                        }
                        break Label_0081;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final Class<? extends Comparable> clazz = ((Comparable<Number>)o).getClass();
                    final Vulcan_sY vulcan_sY = this;
                    final Number n3 = vulcan_sY.Vulcan_Y;
                    final Class<? extends Number> clazz2 = n3.getClass();
                    if (clazz != clazz2) {
                        throw new IllegalArgumentException(Vulcan_sY.d[0]);
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            vulcan_Y = this.Vulcan_Y;
        }
        final int compareTo = ((Comparable<Number>)vulcan_Y).compareTo(n);
        final int compareTo2 = ((Comparable)this.Vulcan_e).compareTo(n);
        Label_0155: {
            int n4;
            AbstractCheck[] array3;
            try {
                final int n5;
                n4 = (n5 = compareTo);
                array3 = vulcan_t;
                if (longValue < 0L) {
                    break Label_0155;
                }
                if (array3 != null) {
                    break Label_0155;
                }
                if (n4 > 0) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex5) {
                throw a(ex5);
            }
            final int n6;
            int n5 = n6 = compareTo2;
            try {
                if (array3 != null) {
                    return n5 != 0;
                }
                if (n4 < 0) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex6) {
                throw a(ex6);
            }
        }
        int n5 = true ? 1 : 0;
        return n5 != 0;
        n5 = (false ? 1 : 0);
        return n5 != 0;
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_sY.a ^ 0x460C94F8CC5EL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = o;
                            o3 = o;
                            if (vulcan_t != null) {
                                break Label_0037;
                            }
                            final Vulcan_sY vulcan_sY = this;
                            if (o == vulcan_sY) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            final Vulcan_sY vulcan_sY = this;
                            if (o == vulcan_sY) {
                                return true;
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_t != null) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof Vulcan_sY;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof Vulcan_sY;
                    if (!b) {
                        return false;
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final Vulcan_sY vulcan_sY2 = (Vulcan_sY)o2;
        Label_0113: {
            boolean equals2 = false;
            boolean equals = false;
            Label_0094: {
                boolean b2;
                try {
                    b2 = (equals = (equals2 = this.Vulcan_Y.equals(vulcan_sY2.Vulcan_Y)));
                    if (vulcan_t != null) {
                        break Label_0113;
                    }
                    if (b2) {
                        break Label_0094;
                    }
                    return false;
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    equals2 = (equals = this.Vulcan_e.equals(vulcan_sY2.Vulcan_e));
                }
                catch (final IllegalArgumentException ex6) {
                    throw a(ex6);
                }
            }
            try {
                if (vulcan_t != null) {
                    return equals2;
                }
                if (!equals) {
                    return false;
                }
            }
            catch (final IllegalArgumentException ex7) {
                throw a(ex7);
            }
        }
        return true;
        equals2 = false;
        return equals2;
    }
    
    public int hashCode() {
        final long n = Vulcan_sY.a ^ 0x2087D383230BL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        Label_0030: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = this.Vulcan_k);
                if (vulcan_t != null) {
                    return n3;
                }
                if (n2 == 0) {
                    break Label_0030;
                }
                return this.Vulcan_k;
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    this.Vulcan_k = 17;
                    this.Vulcan_k = 37 * this.Vulcan_k + this.getClass().hashCode();
                    this.Vulcan_k = 37 * this.Vulcan_k + this.Vulcan_Y.hashCode();
                    this.Vulcan_k = 37 * this.Vulcan_k + this.Vulcan_e.hashCode();
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        return this.Vulcan_k;
    }
    
    public String toString() {
        final long n = Vulcan_sY.a ^ 0x775076DD0140L;
        final long value = n ^ 0x784349A50D2FL;
        final long n2 = n ^ 0x79CDC1D135F3L;
        final long n3 = n ^ 0x463E1A047B33L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        String vulcan_l = null;
        Label_0266: {
            try {
                vulcan_l = this.Vulcan_l;
                if (vulcan_t != null) {
                    return vulcan_l;
                }
                if (vulcan_l != null) {
                    break Label_0266;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final Vulcan__R vulcan__R = new Vulcan__R(32);
            vulcan__R.Vulcan_J(new Object[] { new Long(value), Vulcan_sY.d[1] });
            vulcan__R.Vulcan_Q(new Object[] { this.Vulcan_Y, new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(44), new Long(n3) });
            vulcan__R.Vulcan_Q(new Object[] { this.Vulcan_e, new Long(n2) });
            vulcan__R.Vulcan_X(new Object[] { new Integer(93), new Long(n3) });
            this.Vulcan_l = vulcan__R.toString();
        }
        final String vulcan_l2 = this.Vulcan_l;
        return vulcan_l;
    }
    
    static {
        a = Vulcan_a.a(-8222874763923466291L, -8976327495845168000L, null).a(9427260994073L);
        final String[] d2 = new String[9];
        int n = 0;
        final String s;
        final int length = (s = "LCT\u001df\u001c\u000ezNC\u001de\u001c\u0010l\u000bSX(\u0006\u00058_YX(\u001a\u0002uN\u0011Iq\u0019\u00068JB\u001d|\u0001\u00068YPSo\fCv^\\_m\u001b\u0010\u0006JJ_Zm2\u001cLCT\u001df\u001c\u000ezNCN(\u0004\u0016k_\u0011Sg\u001dCzN\u0011S}\u0005\u000f\u001aLCT\u001df\u001c\u000ezNC\u001de\u001c\u0010l\u000b_R|I\u0001}\u000b\u007f\\F%LCT\u001df\u001c\u000ezNCN(\u0004\u0016k_\u0011Te\u0019\u000f}FTS|I wFA\\z\b\u0001tN\u001aLCT\u001df\u001c\u000ezNC\u001de\u001c\u0010l\u000b_R|I\u0001}\u000b\u007f\\F\u001bLCT\u001df\u001c\u000ezNC\u001de\u001c\u0010l\u000b_R|I\u0001}\u000b_Hd\u0005").length();
        int char1 = 56;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 26);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0171: {
                    if (length2 > 1) {
                        break Label_0171;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 2;
                            case 1 -> 49;
                            case 2 -> 43;
                            case 3 -> 39;
                            case 4 -> 18;
                            case 5 -> 115;
                            default -> 121;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "JER\u001b`\u001a\b|HEH.\u0002\u0010mY\u0017YkO\nx\rCSkO\u0016\u007f@R\u001bz\u0016\u0015{$JER\u001b`\u001a\b|HE\u001bc\u001a\u0016j\r^V~\u0003\u0000sHYO.,\ns]VIo\r\t{").length();
        int char2 = 36;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 28);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0367: {
                    if (length4 > 1) {
                        break Label_0367;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 2;
                            case 1 -> 49;
                            case 2 -> 43;
                            case 3 -> 39;
                            case 4 -> 18;
                            case 5 -> 115;
                            default -> 121;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        d = d2;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
