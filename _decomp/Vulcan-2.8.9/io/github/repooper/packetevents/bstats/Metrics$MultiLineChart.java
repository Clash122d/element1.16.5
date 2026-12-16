// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.concurrent.Callable;

public class Metrics$MultiLineChart extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$MultiLineChart(final String s, final Callable callable) {
        super(s);
        this.callable = callable;
    }
    
    @Override
    protected Metrics$JsonObjectBuilder$JsonObject Vulcan_s(final Object[] p0) {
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          137373533999972
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          25043289548858
        //    24: lxor           
        //    25: lstore          6
        //    27: dup2           
        //    28: ldc2_w          124890624874534
        //    31: lxor           
        //    32: lstore          8
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    38: new             Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //    41: dup            
        //    42: invokespecial   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.<init>:()V
        //    45: astore          11
        //    47: astore          10
        //    49: aload_0        
        //    50: getfield        io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.callable:Ljava/util/concurrent/Callable;
        //    53: invokeinterface java/util/concurrent/Callable.call:()Ljava/lang/Object;
        //    58: checkcast       Ljava/util/Map;
        //    61: astore          12
        //    63: aload           12
        //    65: aload           10
        //    67: ifnonnull       82
        //    70: ifnull          102
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: aload           12
        //    82: invokeinterface java/util/Map.isEmpty:()Z
        //    87: aload           10
        //    89: ifnonnull       109
        //    92: ifeq            108
        //    95: goto            102
        //    98: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aconst_null    
        //   103: areturn        
        //   104: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: iconst_1       
        //   109: istore          13
        //   111: aload           12
        //   113: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   118: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   123: astore          14
        //   125: aload           14
        //   127: invokeinterface java/util/Iterator.hasNext:()Z
        //   132: ifeq            270
        //   135: aload           14
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: checkcast       Ljava/util/Map$Entry;
        //   145: astore          15
        //   147: aload           15
        //   149: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   154: checkcast       Ljava/lang/Integer;
        //   157: invokevirtual   java/lang/Integer.intValue:()I
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            278
        //   166: aload           10
        //   168: ifnonnull       278
        //   171: aload           10
        //   173: ifnonnull       206
        //   176: goto            183
        //   179: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   182: athrow         
        //   183: ifne            205
        //   186: goto            193
        //   189: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   192: athrow         
        //   193: aload           10
        //   195: ifnull          125
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   204: athrow         
        //   205: iconst_0       
        //   206: istore          13
        //   208: aload           11
        //   210: aload           15
        //   212: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   217: checkcast       Ljava/lang/String;
        //   220: aload           15
        //   222: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   227: checkcast       Ljava/lang/Integer;
        //   230: invokevirtual   java/lang/Integer.intValue:()I
        //   233: lload           6
        //   235: iconst_3       
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x2         
        //   240: dup_x2         
        //   241: pop            
        //   242: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   245: iconst_2       
        //   246: swap           
        //   247: aastore        
        //   248: dup_x1         
        //   249: swap           
        //   250: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   253: iconst_1       
        //   254: swap           
        //   255: aastore        
        //   256: dup_x1         
        //   257: swap           
        //   258: iconst_0       
        //   259: swap           
        //   260: aastore        
        //   261: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_N:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   264: pop            
        //   265: aload           10
        //   267: ifnull          125
        //   270: lload_2        
        //   271: lconst_0       
        //   272: lcmp           
        //   273: iflt            287
        //   276: iload           13
        //   278: ifeq            287
        //   281: aconst_null    
        //   282: areturn        
        //   283: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MultiLineChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   286: athrow         
        //   287: new             Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   290: dup            
        //   291: invokespecial   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.<init>:()V
        //   294: ldc             "values"
        //   296: aload           11
        //   298: lload           4
        //   300: iconst_1       
        //   301: anewarray       Ljava/lang/Object;
        //   304: dup_x2         
        //   305: dup_x2         
        //   306: pop            
        //   307: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   310: iconst_0       
        //   311: swap           
        //   312: aastore        
        //   313: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_j:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject;
        //   316: lload           8
        //   318: iconst_3       
        //   319: anewarray       Ljava/lang/Object;
        //   322: dup_x2         
        //   323: dup_x2         
        //   324: pop            
        //   325: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   328: iconst_2       
        //   329: swap           
        //   330: aastore        
        //   331: dup_x1         
        //   332: swap           
        //   333: iconst_1       
        //   334: swap           
        //   335: aastore        
        //   336: dup_x1         
        //   337: swap           
        //   338: iconst_0       
        //   339: swap           
        //   340: aastore        
        //   341: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_w:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   344: lload           4
        //   346: iconst_1       
        //   347: anewarray       Ljava/lang/Object;
        //   350: dup_x2         
        //   351: dup_x2         
        //   352: pop            
        //   353: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   356: iconst_0       
        //   357: swap           
        //   358: aastore        
        //   359: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_j:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject;
        //   362: areturn        
        //    StackMapTable: 00 14 FF 00 4C 00 09 07 00 02 07 00 31 04 04 04 04 07 00 33 07 00 24 07 00 2F 00 01 07 00 12 03 41 07 00 2F 4F 07 00 12 03 41 07 00 12 03 40 01 FD 00 0F 01 07 00 47 FF 00 35 00 0C 07 00 02 07 00 31 04 04 04 04 07 00 33 07 00 24 07 00 2F 01 07 00 47 07 00 4F 00 01 07 00 12 43 01 45 07 00 12 03 47 07 00 12 03 40 01 FA 00 3F 47 01 44 07 00 12 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  63     73     76     80     Ljava/lang/Exception;
        //  82     95     98     102    Ljava/lang/Exception;
        //  92     104    104    108    Ljava/lang/Exception;
        //  147    176    179    183    Ljava/lang/Exception;
        //  171    186    189    193    Ljava/lang/Exception;
        //  183    198    201    205    Ljava/lang/Exception;
        //  278    283    283    287    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0183:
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
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
