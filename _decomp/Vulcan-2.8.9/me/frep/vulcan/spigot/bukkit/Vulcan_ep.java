// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_ep extends Vulcan_eK
{
    private final Callable Vulcan_B;
    private static final String c;
    
    public Vulcan_ep(final String s, final Callable vulcan_B) {
        super(s);
        this.Vulcan_B = vulcan_B;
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
        //    22: astore          6
        //    24: astore          4
        //    26: new             Lcom/google/gson/JsonObject;
        //    29: dup            
        //    30: invokespecial   com/google/gson/JsonObject.<init>:()V
        //    33: astore          7
        //    35: aload_0        
        //    36: getfield        me/frep/vulcan/spigot/bukkit/Vulcan_ep.Vulcan_B:Ljava/util/concurrent/Callable;
        //    39: invokeinterface java/util/concurrent/Callable.call:()Ljava/lang/Object;
        //    44: checkcast       Ljava/util/Map;
        //    47: astore          8
        //    49: aload           8
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: ifle            74
        //    57: aload           4
        //    59: ifnonnull       74
        //    62: ifnull          94
        //    65: goto            72
        //    68: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload           8
        //    74: invokeinterface java/util/Map.isEmpty:()Z
        //    79: aload           4
        //    81: ifnonnull       101
        //    84: ifeq            100
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aconst_null    
        //    95: areturn        
        //    96: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: iconst_1       
        //   101: istore          9
        //   103: aload           8
        //   105: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   110: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   115: astore          10
        //   117: aload           10
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            243
        //   127: aload           10
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: checkcast       Ljava/util/Map$Entry;
        //   137: astore          11
        //   139: aload           11
        //   141: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   146: checkcast       Ljava/lang/Integer;
        //   149: invokevirtual   java/lang/Integer.intValue:()I
        //   152: lload_2        
        //   153: lconst_0       
        //   154: lcmp           
        //   155: ifle            251
        //   158: aload           4
        //   160: ifnonnull       251
        //   163: aload           4
        //   165: ifnonnull       211
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   174: athrow         
        //   175: ifne            210
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   184: athrow         
        //   185: aload           4
        //   187: ifnull          117
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   200: istore          5
        //   202: iinc            5, 1
        //   205: iload           5
        //   207: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   210: iconst_0       
        //   211: istore          9
        //   213: aload           7
        //   215: aload           11
        //   217: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   222: checkcast       Ljava/lang/String;
        //   225: aload           11
        //   227: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   232: checkcast       Ljava/lang/Number;
        //   235: invokevirtual   com/google/gson/JsonObject.addProperty:(Ljava/lang/String;Ljava/lang/Number;)V
        //   238: aload           4
        //   240: ifnull          117
        //   243: lload_2        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            270
        //   249: iload           9
        //   251: ifeq            260
        //   254: aconst_null    
        //   255: areturn        
        //   256: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_ep.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   259: athrow         
        //   260: aload           6
        //   262: getstatic       me/frep/vulcan/spigot/bukkit/Vulcan_ep.c:Ljava/lang/String;
        //   265: aload           7
        //   267: invokevirtual   com/google/gson/JsonObject.add:(Ljava/lang/String;Lcom/google/gson/JsonElement;)V
        //   270: aload           6
        //   272: areturn        
        //    StackMapTable: 00 16 FF 00 44 00 08 07 00 02 07 00 2D 04 07 00 2F 00 07 00 20 07 00 20 07 00 2B 00 01 07 00 14 03 41 07 00 2B 4F 07 00 14 03 41 07 00 14 03 40 01 FD 00 0F 01 07 00 43 FF 00 35 00 0B 07 00 02 07 00 2D 04 07 00 2F 00 07 00 20 07 00 20 07 00 2B 01 07 00 43 07 00 4B 00 01 07 00 14 43 01 45 07 00 14 03 47 07 00 14 03 0C 40 01 FA 00 1F 47 01 44 07 00 14 03 09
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
        //  251    256    256    260    Ljava/lang/Exception;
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
        final int n = n2 = (n3 = 101);
        final char[] charArray = "1X`\u001a\u001ci".toCharArray();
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
                        case 0 -> 34;
                        case 1 -> 92;
                        case 2 -> 105;
                        case 3 -> 10;
                        case 4 -> 28;
                        case 5 -> 127;
                        default -> 93;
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
