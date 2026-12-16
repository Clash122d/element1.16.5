// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.NoSuchElementException;
import java.util.Iterator;

class Vulcan_Qk implements Iterator
{
    private char Vulcan_b;
    private final Vulcan_QX Vulcan_D;
    private boolean Vulcan_f;
    private static final long a;
    
    private Vulcan_Qk(final Vulcan_QX p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          22436300228977
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    11: aload_0        
        //    12: invokespecial   java/lang/Object.<init>:()V
        //    15: istore          4
        //    17: aload_0        
        //    18: aload_1        
        //    19: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //    22: aload_0        
        //    23: iconst_1       
        //    24: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_f:Z
        //    27: aload_0        
        //    28: iload           4
        //    30: ifeq            213
        //    33: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //    36: iconst_1       
        //    37: anewarray       Ljava/lang/Object;
        //    40: dup_x1         
        //    41: swap           
        //    42: iconst_0       
        //    43: swap           
        //    44: aastore        
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_E:([Ljava/lang/Object;)Z
        //    48: ifeq            205
        //    51: goto            58
        //    54: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    57: athrow         
        //    58: aload_0        
        //    59: iload           4
        //    61: ifeq            196
        //    64: goto            71
        //    67: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    70: athrow         
        //    71: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //    74: iconst_1       
        //    75: anewarray       Ljava/lang/Object;
        //    78: dup_x1         
        //    79: swap           
        //    80: iconst_0       
        //    81: swap           
        //    82: aastore        
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_w:([Ljava/lang/Object;)C
        //    86: ifne            188
        //    89: goto            96
        //    92: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    95: athrow         
        //    96: aload_0        
        //    97: iload           4
        //    99: ifeq            161
        //   102: goto            109
        //   105: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   108: athrow         
        //   109: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   112: iconst_1       
        //   113: anewarray       Ljava/lang/Object;
        //   116: dup_x1         
        //   117: swap           
        //   118: iconst_0       
        //   119: swap           
        //   120: aastore        
        //   121: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_q:([Ljava/lang/Object;)C
        //   124: ldc             65535
        //   126: if_icmpne       153
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   135: athrow         
        //   136: aload_0        
        //   137: iconst_0       
        //   138: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_f:Z
        //   141: iload           4
        //   143: ifne            232
        //   146: goto            153
        //   149: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   152: athrow         
        //   153: aload_0        
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   160: athrow         
        //   161: aload_0        
        //   162: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   165: iconst_1       
        //   166: anewarray       Ljava/lang/Object;
        //   169: dup_x1         
        //   170: swap           
        //   171: iconst_0       
        //   172: swap           
        //   173: aastore        
        //   174: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_q:([Ljava/lang/Object;)C
        //   177: iconst_1       
        //   178: iadd           
        //   179: i2c            
        //   180: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   183: iload           4
        //   185: ifne            232
        //   188: aload_0        
        //   189: goto            196
        //   192: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   195: athrow         
        //   196: iconst_0       
        //   197: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   200: iload           4
        //   202: ifne            232
        //   205: aload_0        
        //   206: goto            213
        //   209: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   212: athrow         
        //   213: aload_0        
        //   214: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   217: iconst_1       
        //   218: anewarray       Ljava/lang/Object;
        //   221: dup_x1         
        //   222: swap           
        //   223: iconst_0       
        //   224: swap           
        //   225: aastore        
        //   226: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_w:([Ljava/lang/Object;)C
        //   229: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   232: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  17     51     54     58     Ljava/util/NoSuchElementException;
        //  33     64     67     71     Ljava/util/NoSuchElementException;
        //  58     89     92     96     Ljava/util/NoSuchElementException;
        //  71     102    105    109    Ljava/util/NoSuchElementException;
        //  96     129    132    136    Ljava/util/NoSuchElementException;
        //  109    146    149    153    Ljava/util/NoSuchElementException;
        //  136    154    157    161    Ljava/util/NoSuchElementException;
        //  161    189    192    196    Ljava/util/NoSuchElementException;
        //  196    206    209    213    Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    private void Vulcan_V(final Object[] p0) {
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
        //    11: pop            
        //    12: getstatic       ac/vulcan/anticheat/Vulcan_Qk.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_P:()Z
        //    21: istore          4
        //    23: aload_0        
        //    24: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //    27: iconst_1       
        //    28: anewarray       Ljava/lang/Object;
        //    31: dup_x1         
        //    32: swap           
        //    33: iconst_0       
        //    34: swap           
        //    35: aastore        
        //    36: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_E:([Ljava/lang/Object;)Z
        //    39: iload           4
        //    41: ifne            323
        //    44: ifeq            294
        //    47: goto            54
        //    50: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    53: athrow         
        //    54: aload_0        
        //    55: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //    58: ldc             65535
        //    60: lload_2        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            152
        //    66: iload           4
        //    68: ifne            152
        //    71: goto            78
        //    74: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    77: athrow         
        //    78: if_icmpne       105
        //    81: goto            88
        //    84: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_f:Z
        //    93: iload           4
        //    95: ifeq            383
        //    98: goto            105
        //   101: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   104: athrow         
        //   105: aload_0        
        //   106: iload           4
        //   108: lload_2        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            280
        //   114: ifne            273
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   123: athrow         
        //   124: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   127: iconst_1       
        //   128: iadd           
        //   129: aload_0        
        //   130: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   133: iconst_1       
        //   134: anewarray       Ljava/lang/Object;
        //   137: dup_x1         
        //   138: swap           
        //   139: iconst_0       
        //   140: swap           
        //   141: aastore        
        //   142: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_w:([Ljava/lang/Object;)C
        //   145: goto            152
        //   148: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   151: athrow         
        //   152: if_icmpne       265
        //   155: aload_0        
        //   156: iload           4
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            257
        //   164: ifne            232
        //   167: goto            174
        //   170: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   173: athrow         
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: iflt            225
        //   180: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   183: iconst_1       
        //   184: anewarray       Ljava/lang/Object;
        //   187: dup_x1         
        //   188: swap           
        //   189: iconst_0       
        //   190: swap           
        //   191: aastore        
        //   192: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_q:([Ljava/lang/Object;)C
        //   195: ldc             65535
        //   197: if_icmpne       224
        //   200: goto            207
        //   203: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   206: athrow         
        //   207: aload_0        
        //   208: iconst_0       
        //   209: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_f:Z
        //   212: iload           4
        //   214: ifeq            383
        //   217: goto            224
        //   220: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   223: athrow         
        //   224: aload_0        
        //   225: goto            232
        //   228: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   231: athrow         
        //   232: lload_2        
        //   233: lconst_0       
        //   234: lcmp           
        //   235: ifle            266
        //   238: aload_0        
        //   239: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   242: iconst_1       
        //   243: anewarray       Ljava/lang/Object;
        //   246: dup_x1         
        //   247: swap           
        //   248: iconst_0       
        //   249: swap           
        //   250: aastore        
        //   251: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_q:([Ljava/lang/Object;)C
        //   254: iconst_1       
        //   255: iadd           
        //   256: i2c            
        //   257: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   260: iload           4
        //   262: ifeq            383
        //   265: aload_0        
        //   266: goto            273
        //   269: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   272: athrow         
        //   273: aload_0        
        //   274: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   277: iconst_1       
        //   278: iadd           
        //   279: i2c            
        //   280: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   283: lload_2        
        //   284: lconst_0       
        //   285: lcmp           
        //   286: ifle            294
        //   289: iload           4
        //   291: ifeq            383
        //   294: aload_0        
        //   295: iload           4
        //   297: lload_2        
        //   298: lconst_0       
        //   299: lcmp           
        //   300: ifle            380
        //   303: ifne            379
        //   306: goto            313
        //   309: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   312: athrow         
        //   313: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   316: goto            323
        //   319: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   322: athrow         
        //   323: lload_2        
        //   324: lconst_0       
        //   325: lcmp           
        //   326: iflt            361
        //   329: aload_0        
        //   330: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_D:Lac/vulcan/anticheat/Vulcan_QX;
        //   333: iconst_1       
        //   334: anewarray       Ljava/lang/Object;
        //   337: dup_x1         
        //   338: swap           
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_q:([Ljava/lang/Object;)C
        //   345: if_icmpge       371
        //   348: aload_0        
        //   349: aload_0        
        //   350: getfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   353: iconst_1       
        //   354: iadd           
        //   355: i2c            
        //   356: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_b:C
        //   359: iload           4
        //   361: ifeq            383
        //   364: goto            371
        //   367: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   370: athrow         
        //   371: aload_0        
        //   372: goto            379
        //   375: invokestatic    ac/vulcan/anticheat/Vulcan_Qk.a:(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
        //   378: athrow         
        //   379: iconst_0       
        //   380: putfield        ac/vulcan/anticheat/Vulcan_Qk.Vulcan_f:Z
        //   383: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  23     47     50     54     Ljava/util/NoSuchElementException;
        //  44     71     74     78     Ljava/util/NoSuchElementException;
        //  54     81     84     88     Ljava/util/NoSuchElementException;
        //  78     98     101    105    Ljava/util/NoSuchElementException;
        //  88     117    120    124    Ljava/util/NoSuchElementException;
        //  105    145    148    152    Ljava/util/NoSuchElementException;
        //  152    167    170    174    Ljava/util/NoSuchElementException;
        //  155    200    203    207    Ljava/util/NoSuchElementException;
        //  174    217    220    224    Ljava/util/NoSuchElementException;
        //  207    225    228    232    Ljava/util/NoSuchElementException;
        //  232    266    269    273    Ljava/util/NoSuchElementException;
        //  273    306    309    313    Ljava/util/NoSuchElementException;
        //  294    316    319    323    Ljava/util/NoSuchElementException;
        //  323    364    367    371    Ljava/util/NoSuchElementException;
        //  348    372    375    379    Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0054:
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
    
    public boolean hasNext() {
        return this.Vulcan_f;
    }
    
    public Object next() {
        final long value = Vulcan_Qk.a ^ 0x20BBE8C3CCC5L ^ 0x383E127D0AD6L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        char c = '\0';
        Label_0056: {
            Label_0040: {
                boolean b;
                try {
                    b = ((c = (char)(this.Vulcan_f ? 1 : 0)) != '\0');
                    if (!vulcan_t) {
                        break Label_0056;
                    }
                    if (!b) {
                        break Label_0040;
                    }
                    break Label_0040;
                }
                catch (final NoSuchElementException ex) {
                    throw a(ex);
                }
                try {
                    if (!b) {
                        throw new NoSuchElementException();
                    }
                }
                catch (final NoSuchElementException ex2) {
                    throw a(ex2);
                }
            }
            c = this.Vulcan_b;
        }
        final char value2 = c;
        this.Vulcan_V(new Object[] { new Long(value) });
        return new Character(value2);
    }
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    Vulcan_Qk(final Vulcan_QX vulcan_QX, final Vulcan_su vulcan_su) {
        this(vulcan_QX);
    }
    
    static {
        a = Vulcan_a.a(-7491963803630544351L, 7232673350134611901L, null).a(107824372593523L);
    }
    
    private static NoSuchElementException a(final NoSuchElementException ex) {
        return ex;
    }
}
