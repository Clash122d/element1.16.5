// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_e1 extends Vulcan_eK
{
    private final Callable Vulcan_c;
    private static final String c;
    
    public Vulcan_e1(final String s, final Callable vulcan_c) {
        super(s);
        this.Vulcan_c = vulcan_c;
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
        //    24: astore          4
        //    26: new             Lcom/google/gson/JsonObject;
        //    29: dup            
        //    30: invokespecial   com/google/gson/JsonObject.<init>:()V
        //    33: astore          6
        //    35: aload_0        
        //    36: getfield        me/frep/vulcan/spigot/bukkit/Vulcan_e1.Vulcan_c:Ljava/util/concurrent/Callable;
        //    39: invokeinterface java/util/concurrent/Callable.call:()Ljava/lang/Object;
        //    44: checkcast       Ljava/util/Map;
        //    47: astore          7
        //    49: aload           7
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: iflt            74
        //    57: aload           4
        //    59: ifnonnull       74
        //    62: ifnull          94
        //    65: goto            72
        //    68: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload           7
        //    74: invokeinterface java/util/Map.isEmpty:()Z
        //    79: aload           4
        //    81: ifnonnull       101
        //    84: ifeq            100
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aconst_null    
        //    95: areturn        
        //    96: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: iconst_1       
        //   101: istore          8
        //   103: aload           7
        //   105: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   110: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   115: astore          9
        //   117: aload           9
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            312
        //   127: aload           9
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: checkcast       Ljava/util/Map$Entry;
        //   137: astore          10
        //   139: aload           10
        //   141: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   146: checkcast       [I
        //   149: arraylength    
        //   150: lload_2        
        //   151: lconst_0       
        //   152: lcmp           
        //   153: iflt            320
        //   156: aload           4
        //   158: ifnonnull       320
        //   161: aload           4
        //   163: ifnonnull       196
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   172: athrow         
        //   173: ifne            195
        //   176: goto            183
        //   179: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   182: athrow         
        //   183: aload           4
        //   185: ifnull          117
        //   188: goto            195
        //   191: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   194: athrow         
        //   195: iconst_0       
        //   196: istore          8
        //   198: new             Lcom/google/gson/JsonArray;
        //   201: dup            
        //   202: invokespecial   com/google/gson/JsonArray.<init>:()V
        //   205: astore          11
        //   207: aload           10
        //   209: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   214: checkcast       [I
        //   217: astore          12
        //   219: aload           12
        //   221: arraylength    
        //   222: istore          13
        //   224: iconst_0       
        //   225: istore          14
        //   227: iload           14
        //   229: iload           13
        //   231: if_icmpge       290
        //   234: aload           12
        //   236: iload           14
        //   238: iaload         
        //   239: istore          15
        //   241: aload           11
        //   243: new             Lcom/google/gson/JsonPrimitive;
        //   246: dup            
        //   247: iload           15
        //   249: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   252: invokespecial   com/google/gson/JsonPrimitive.<init>:(Ljava/lang/Number;)V
        //   255: invokevirtual   com/google/gson/JsonArray.add:(Lcom/google/gson/JsonElement;)V
        //   258: iinc            14, 1
        //   261: aload           4
        //   263: lload_2        
        //   264: lconst_0       
        //   265: lcmp           
        //   266: iflt            309
        //   269: ifnonnull       307
        //   272: aload           4
        //   274: ifnull          227
        //   277: lload_2        
        //   278: lconst_0       
        //   279: lcmp           
        //   280: ifle            261
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   289: athrow         
        //   290: aload           6
        //   292: aload           10
        //   294: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   299: checkcast       Ljava/lang/String;
        //   302: aload           11
        //   304: invokevirtual   com/google/gson/JsonObject.add:(Ljava/lang/String;Lcom/google/gson/JsonElement;)V
        //   307: aload           4
        //   309: ifnull          117
        //   312: lload_2        
        //   313: lconst_0       
        //   314: lcmp           
        //   315: iflt            339
        //   318: iload           8
        //   320: ifeq            329
        //   323: aconst_null    
        //   324: areturn        
        //   325: invokestatic    me/frep/vulcan/spigot/bukkit/Vulcan_e1.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   328: athrow         
        //   329: aload           5
        //   331: getstatic       me/frep/vulcan/spigot/bukkit/Vulcan_e1.c:Ljava/lang/String;
        //   334: aload           6
        //   336: invokevirtual   com/google/gson/JsonObject.add:(Ljava/lang/String;Lcom/google/gson/JsonElement;)V
        //   339: aload           5
        //   341: areturn        
        //    StackMapTable: 00 1B FF 00 44 00 07 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 00 01 07 00 14 03 41 07 00 2B 4F 07 00 14 03 41 07 00 14 03 40 01 FD 00 0F 01 07 00 43 FF 00 33 00 0A 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 01 07 00 43 07 00 4B 00 01 07 00 14 43 01 45 07 00 14 03 47 07 00 14 03 40 01 FF 00 1E 00 0E 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 01 07 00 43 07 00 4B 07 00 50 07 00 2F 01 01 00 00 FC 00 21 01 58 07 00 14 FA 00 03 10 41 07 00 2F FF 00 02 00 09 07 00 02 07 00 2D 04 07 00 2F 07 00 20 07 00 20 07 00 2B 01 07 00 43 00 00 47 01 44 07 00 14 03 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  49     65     68     72     Ljava/lang/Exception;
        //  74     87     90     94     Ljava/lang/Exception;
        //  84     96     96     100    Ljava/lang/Exception;
        //  139    166    169    173    Ljava/lang/Exception;
        //  161    176    179    183    Ljava/lang/Exception;
        //  173    188    191    195    Ljava/lang/Exception;
        //  241    277    286    290    Ljava/lang/Exception;
        //  320    325    325    329    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0173:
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
        final int n = n2 = (n3 = 71);
        final char[] charArray = "J\r\u0015%\u0012q".toCharArray();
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
                        case 0 -> 123;
                        case 1 -> 43;
                        case 2 -> 62;
                        case 3 -> 23;
                        case 4 -> 48;
                        case 5 -> 69;
                        default -> 12;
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
