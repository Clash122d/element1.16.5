// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.concurrent.Callable;

public class Metrics$AdvancedBarChart extends Metrics$CustomChart
{
    private final Callable callable;
    
    public Metrics$AdvancedBarChart(final String s, final Callable callable) {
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
        //    14: ldc2_w          23962764324085
        //    17: lxor           
        //    18: lstore          4
        //    20: dup2           
        //    21: ldc2_w          137373533999972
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
        //    50: getfield        io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.callable:Ljava/util/concurrent/Callable;
        //    53: invokeinterface java/util/concurrent/Callable.call:()Ljava/lang/Object;
        //    58: checkcast       Ljava/util/Map;
        //    61: astore          12
        //    63: aload           12
        //    65: aload           10
        //    67: ifnonnull       82
        //    70: ifnull          102
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: aload           12
        //    82: invokeinterface java/util/Map.isEmpty:()Z
        //    87: aload           10
        //    89: ifnonnull       109
        //    92: ifeq            108
        //    95: goto            102
        //    98: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: aconst_null    
        //   103: areturn        
        //   104: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: iconst_1       
        //   109: istore          13
        //   111: aload           12
        //   113: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   118: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   123: astore          14
        //   125: aload           14
        //   127: invokeinterface java/util/Iterator.hasNext:()Z
        //   132: ifeq            262
        //   135: aload           14
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: checkcast       Ljava/util/Map$Entry;
        //   145: astore          15
        //   147: aload           15
        //   149: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   154: checkcast       [I
        //   157: arraylength    
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: ifle            270
        //   164: aload           10
        //   166: ifnonnull       270
        //   169: aload           10
        //   171: ifnonnull       204
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: ifne            203
        //   184: goto            191
        //   187: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   190: athrow         
        //   191: aload           10
        //   193: ifnull          125
        //   196: goto            203
        //   199: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   202: athrow         
        //   203: iconst_0       
        //   204: istore          13
        //   206: aload           11
        //   208: aload           15
        //   210: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   215: checkcast       Ljava/lang/String;
        //   218: aload           15
        //   220: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   225: checkcast       [I
        //   228: lload           4
        //   230: iconst_3       
        //   231: anewarray       Ljava/lang/Object;
        //   234: dup_x2         
        //   235: dup_x2         
        //   236: pop            
        //   237: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   240: iconst_2       
        //   241: swap           
        //   242: aastore        
        //   243: dup_x1         
        //   244: swap           
        //   245: iconst_1       
        //   246: swap           
        //   247: aastore        
        //   248: dup_x1         
        //   249: swap           
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_A:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   256: pop            
        //   257: aload           10
        //   259: ifnull          125
        //   262: lload_2        
        //   263: lconst_0       
        //   264: lcmp           
        //   265: ifle            279
        //   268: iload           13
        //   270: ifeq            279
        //   273: aconst_null    
        //   274: areturn        
        //   275: invokestatic    io/github/repooper/packetevents/bstats/Metrics$AdvancedBarChart.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   278: athrow         
        //   279: new             Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   282: dup            
        //   283: invokespecial   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.<init>:()V
        //   286: ldc             "values"
        //   288: aload           11
        //   290: lload           6
        //   292: iconst_1       
        //   293: anewarray       Ljava/lang/Object;
        //   296: dup_x2         
        //   297: dup_x2         
        //   298: pop            
        //   299: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   302: iconst_0       
        //   303: swap           
        //   304: aastore        
        //   305: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_j:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject;
        //   308: lload           8
        //   310: iconst_3       
        //   311: anewarray       Ljava/lang/Object;
        //   314: dup_x2         
        //   315: dup_x2         
        //   316: pop            
        //   317: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   320: iconst_2       
        //   321: swap           
        //   322: aastore        
        //   323: dup_x1         
        //   324: swap           
        //   325: iconst_1       
        //   326: swap           
        //   327: aastore        
        //   328: dup_x1         
        //   329: swap           
        //   330: iconst_0       
        //   331: swap           
        //   332: aastore        
        //   333: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_w:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder;
        //   336: lload           6
        //   338: iconst_1       
        //   339: anewarray       Ljava/lang/Object;
        //   342: dup_x2         
        //   343: dup_x2         
        //   344: pop            
        //   345: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   348: iconst_0       
        //   349: swap           
        //   350: aastore        
        //   351: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder.Vulcan_j:([Ljava/lang/Object;)Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject;
        //   354: areturn        
        //    StackMapTable: 00 14 FF 00 4C 00 09 07 00 02 07 00 31 04 04 04 04 07 00 33 07 00 24 07 00 2F 00 01 07 00 12 03 41 07 00 2F 4F 07 00 12 03 41 07 00 12 03 40 01 FD 00 0F 01 07 00 47 FF 00 33 00 0C 07 00 02 07 00 31 04 04 04 04 07 00 33 07 00 24 07 00 2F 01 07 00 47 07 00 4F 00 01 07 00 12 43 01 45 07 00 12 03 47 07 00 12 03 40 01 FA 00 39 47 01 44 07 00 12 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  63     73     76     80     Ljava/lang/Exception;
        //  82     95     98     102    Ljava/lang/Exception;
        //  92     104    104    108    Ljava/lang/Exception;
        //  147    174    177    181    Ljava/lang/Exception;
        //  169    184    187    191    Ljava/lang/Exception;
        //  181    196    199    203    Ljava/lang/Exception;
        //  270    275    275    279    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0181:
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
