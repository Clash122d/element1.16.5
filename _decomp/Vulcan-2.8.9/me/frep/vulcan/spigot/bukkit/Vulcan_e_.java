// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_e_ extends Vulcan_eK
{
    private final Callable Vulcan_U;
    private static final String c;
    
    public Vulcan_e_(final String s, final Callable vulcan_U) {
        super(s);
        this.Vulcan_U = vulcan_U;
    }
    
    @Override
    protected JsonObject Vulcan_G(final Object[] p0) {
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
        //    12: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_eK.Vulcan__:()[I
        //    15: new             Lcom/google/gson/JsonObject;
        //    18: dup            
        //    19: invokespecial   com/google/gson/JsonObject.<init>:()V
        //    22: astore          5
        //    24: new             Lcom/google/gson/JsonObject;
        //    27: dup            
        //    28: invokespecial   com/google/gson/JsonObject.<init>:()V
        //    31: astore          6
        //    33: astore          4
        //    35: aload_0        
        //    36: getfield        me/frep/vulcan/spigot/bukkit/Vulcan_e_.Vulcan_U:Ljava/util/concurrent/Callable;
        //    39: invokeinterface java/util/concurrent/Callable.call:()Ljava/lang/Object;
        //    44: checkcast       Ljava/util/Map;
        //    47: astore          7
        //    49: aload           7
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: ifle            74
        //    57: aload           4
        //    59: ifnonnull       74
        //    62: ifnull          94
        //    65: goto            72
        //    68: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload           7
        //    74: invokeinterface java/util/Map.isEmpty:()Z
        //    79: aload           4
        //    81: ifnonnull       101
        //    84: ifeq            100
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aconst_null    
        //    95: areturn        
        //    96: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: iconst_1       
        //   101: istore          8
        //   103: aload           7
        //   105: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   110: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   115: astore          9
        //   117: aload           9
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            230
        //   127: aload           9
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: checkcast       Ljava/util/Map$Entry;
        //   137: astore          10
        //   139: aload           10
        //   141: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   146: checkcast       Ljava/lang/Integer;
        //   149: invokevirtual   java/lang/Integer.intValue:()I
        //   152: lload_2        
        //   153: lconst_0       
        //   154: lcmp           
        //   155: iflt            238
        //   158: aload           4
        //   160: ifnonnull       238
        //   163: aload           4
        //   165: ifnonnull       198
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   174: athrow         
        //   175: ifne            197
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   184: athrow         
        //   185: aload           4
        //   187: ifnull          117
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: iconst_0       
        //   198: istore          8
        //   200: aload           6
        //   202: aload           10
        //   204: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   209: checkcast       Ljava/lang/String;
        //   212: aload           10
        //   214: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   219: checkcast       Ljava/lang/Number;
        //   222: invokevirtual   com/google/gson/JsonObject.addProperty:(Ljava/lang/String;Ljava/lang/Number;)V
        //   225: aload           4
        //   227: ifnull          117
        //   230: lload_2        
        //   231: lconst_0       
        //   232: lcmp           
        //   233: ifle            257
        //   236: iload           8
        //   238: ifeq            247
        //   241: aconst_null    
        //   242: areturn        
        //   243: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e_.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: aload           5
        //   249: getstatic       me/frep/vulcan/spigot/bukkit/Vulcan_e_.c:Ljava/lang/String;
        //   252: aload           6
        //   254: invokevirtual   com/google/gson/JsonObject.add:(Ljava/lang/String;Lcom/google/gson/JsonElement;)V
        //   257: aload           5
        //   259: areturn        
        //    StackMapTable: 00 15 FF 00 44 00 07 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 00 01 07 00 14 03 41 07 00 2B 4F 07 00 14 03 41 07 00 14 03 40 01 FD 00 0F 01 07 00 43 FF 00 35 00 0A 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 01 07 00 43 07 00 4B 00 01 07 00 14 43 01 45 07 00 14 03 47 07 00 14 03 40 01 FA 00 1F 47 01 44 07 00 14 03 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  49     65     68     72     Ljava/lang/Exception;
        //  74     87     90     94     Ljava/lang/Exception;
        //  84     96     96     100    Ljava/lang/Exception;
        //  139    168    171    175    Ljava/lang/Exception;
        //  163    178    181    185    Ljava/lang/Exception;
        //  175    190    193    197    Ljava/lang/Exception;
        //  238    243    243    247    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0175:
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
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 102);
        final char[] charArray = "41x\u001a$L".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c2 = charArray[n2];
                    charArray[n3] = (char)(c2 ^ (n ^ switch (n4 % 7) {
                        case 0 -> 36;
                        case 1 -> 54;
                        case 2 -> 114;
                        case 3 -> 9;
                        case 4 -> 39;
                        case 5 -> 89;
                        default -> 77;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                c = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
