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
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import org.bukkit.command.CommandExecutor;

public class Vulcan_w extends Vulcan_j implements CommandExecutor
{
    private final ExecutorService Vulcan_V;
    private static final long b;
    private static final String[] d;
    
    public Vulcan_w() {
        this.Vulcan_V = Executors.newSingleThreadExecutor();
    }
    
    public boolean onCommand(final CommandSender p0, final Command p1, final String p2, final String[] p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          10588401360129
        //     6: lxor           
        //     7: lstore          5
        //     9: lload           5
        //    11: dup2           
        //    12: ldc2_w          122892585493610
        //    15: lxor           
        //    16: lstore          7
        //    18: pop2           
        //    19: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    22: astore          9
        //    24: aload_1        
        //    25: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //    28: bipush          12
        //    30: aaload         
        //    31: invokeinterface org/bukkit/command/CommandSender.hasPermission:(Ljava/lang/String;)Z
        //    36: aload           9
        //    38: ifnull          93
        //    41: ifne            90
        //    44: goto            51
        //    47: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: aload_0        
        //    52: aload_1        
        //    53: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rY:Ljava/lang/String;
        //    56: lload           7
        //    58: iconst_3       
        //    59: anewarray       Ljava/lang/Object;
        //    62: dup_x2         
        //    63: dup_x2         
        //    64: pop            
        //    65: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    68: iconst_2       
        //    69: swap           
        //    70: aastore        
        //    71: dup_x1         
        //    72: swap           
        //    73: iconst_1       
        //    74: swap           
        //    75: aastore        
        //    76: dup_x1         
        //    77: swap           
        //    78: iconst_0       
        //    79: swap           
        //    80: aastore        
        //    81: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //    84: iconst_1       
        //    85: ireturn        
        //    86: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    89: athrow         
        //    90: aload           4
        //    92: arraylength    
        //    93: aload           9
        //    95: ifnull          348
        //    98: iconst_2       
        //    99: if_icmpeq       329
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: aload           4
        //   111: arraylength    
        //   112: aload           9
        //   114: ifnull          328
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   123: athrow         
        //   124: lookupswitch {
        //                0: 156
        //                1: 201
        //          default: 327
        //        }
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   155: athrow         
        //   156: aload_0        
        //   157: aload_1        
        //   158: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MY:Ljava/lang/String;
        //   161: lload           7
        //   163: iconst_3       
        //   164: anewarray       Ljava/lang/Object;
        //   167: dup_x2         
        //   168: dup_x2         
        //   169: pop            
        //   170: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   173: iconst_2       
        //   174: swap           
        //   175: aastore        
        //   176: dup_x1         
        //   177: swap           
        //   178: iconst_1       
        //   179: swap           
        //   180: aastore        
        //   181: dup_x1         
        //   182: swap           
        //   183: iconst_0       
        //   184: swap           
        //   185: aastore        
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   189: aload           9
        //   191: ifnonnull       327
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   200: athrow         
        //   201: aload_1        
        //   202: aload           9
        //   204: ifnull          235
        //   207: goto            214
        //   210: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   213: athrow         
        //   214: instanceof      Lorg/bukkit/entity/Player;
        //   217: ifeq            287
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   226: athrow         
        //   227: aload_1        
        //   228: goto            235
        //   231: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   234: athrow         
        //   235: checkcast       Lorg/bukkit/entity/Player;
        //   238: astore          10
        //   240: aload           10
        //   242: new             Ljava/lang/StringBuilder;
        //   245: dup            
        //   246: invokespecial   java/lang/StringBuilder.<init>:()V
        //   249: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   252: bipush          11
        //   254: aaload         
        //   255: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   258: aload           4
        //   260: iconst_0       
        //   261: aaload         
        //   262: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   265: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   268: iconst_4       
        //   269: aaload         
        //   270: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   273: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   276: invokeinterface org/bukkit/entity/Player.performCommand:(Ljava/lang/String;)Z
        //   281: pop            
        //   282: aload           9
        //   284: ifnonnull       327
        //   287: aload_0        
        //   288: aload_1        
        //   289: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_MY:Ljava/lang/String;
        //   292: lload           7
        //   294: iconst_3       
        //   295: anewarray       Ljava/lang/Object;
        //   298: dup_x2         
        //   299: dup_x2         
        //   300: pop            
        //   301: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   304: iconst_2       
        //   305: swap           
        //   306: aastore        
        //   307: dup_x1         
        //   308: swap           
        //   309: iconst_1       
        //   310: swap           
        //   311: aastore        
        //   312: dup_x1         
        //   313: swap           
        //   314: iconst_0       
        //   315: swap           
        //   316: aastore        
        //   317: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   320: goto            327
        //   323: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   326: athrow         
        //   327: iconst_1       
        //   328: ireturn        
        //   329: aload_0        
        //   330: getfield        me/frep/vulcan/spigot/Vulcan_w.Vulcan_V:Ljava/util/concurrent/ExecutorService;
        //   333: aload_0        
        //   334: aload           4
        //   336: aload_1        
        //   337: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/Vulcan_w;[Ljava/lang/String;Lorg/bukkit/command/CommandSender;)Ljava/lang/Runnable;
        //   342: invokeinterface java/util/concurrent/ExecutorService.execute:(Ljava/lang/Runnable;)V
        //   347: iconst_1       
        //   348: ireturn        
        //    StackMapTable: 00 19 FF 00 2F 00 08 07 00 02 07 00 2C 07 00 32 07 00 34 07 00 35 04 04 07 00 34 00 01 07 00 1D 03 62 07 00 1D 03 42 01 4B 07 00 1D 03 4A 07 00 1D 43 01 5B 07 00 1D 03 68 07 00 1D 03 48 07 00 1D 43 07 00 2C 48 07 00 1D 03 43 07 00 1D 43 07 00 2C 33 63 07 00 1D 03 40 01 00 52 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  24     44     47     51     Ljava/lang/RuntimeException;
        //  41     86     86     90     Ljava/lang/RuntimeException;
        //  93     102    105    109    Ljava/lang/RuntimeException;
        //  98     117    120    124    Ljava/lang/RuntimeException;
        //  109    152    152    156    Ljava/lang/RuntimeException;
        //  124    194    197    201    Ljava/lang/RuntimeException;
        //  156    207    210    214    Ljava/lang/RuntimeException;
        //  201    220    223    227    Ljava/lang/RuntimeException;
        //  214    228    231    235    Ljava/lang/RuntimeException;
        //  240    320    323    327    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0109:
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
    
    public static String spigot() {
        return Vulcan_w.d[1];
    }
    
    public static String nonce() {
        return Vulcan_w.d[6];
    }
    
    public static String resource() {
        return Vulcan_w.d[2];
    }
    
    private void lambda$onCommand$0(final String[] p0, final CommandSender p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          75761181044489
        //     6: lxor           
        //     7: lstore_3       
        //     8: lload_3        
        //     9: dup2           
        //    10: ldc2_w          37949849278050
        //    13: lxor           
        //    14: lstore          5
        //    16: dup2           
        //    17: ldc2_w          88350189957104
        //    20: lxor           
        //    21: lstore          7
        //    23: pop2           
        //    24: invokestatic    me/frep/vulcan/spigot/Vulcan_n.Vulcan_V:()Ljava/lang/String;
        //    27: aload_1        
        //    28: iconst_0       
        //    29: aaload         
        //    30: astore          10
        //    32: aload_1        
        //    33: iconst_1       
        //    34: aaload         
        //    35: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //    38: istore          11
        //    40: new             Ljava/lang/StringBuilder;
        //    43: dup            
        //    44: invokespecial   java/lang/StringBuilder.<init>:()V
        //    47: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    50: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //    53: invokevirtual   me/frep/vulcan/spigot/VulcanPlugin.getDataFolder:()Ljava/io/File;
        //    56: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    59: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //    62: astore          19
        //    64: aload           19
        //    66: bipush          13
        //    68: aaload         
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    75: astore          12
        //    77: new             Ljava/io/File;
        //    80: dup            
        //    81: aload           12
        //    83: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //    86: astore          13
        //    88: astore          9
        //    90: aload           9
        //    92: ifnull          150
        //    95: aload           13
        //    97: invokevirtual   java/io/File.exists:()Z
        //   100: ifne            151
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: aload_0        
        //   111: aload_2        
        //   112: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iJ:Ljava/lang/String;
        //   115: lload           5
        //   117: iconst_3       
        //   118: anewarray       Ljava/lang/Object;
        //   121: dup_x2         
        //   122: dup_x2         
        //   123: pop            
        //   124: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   127: iconst_2       
        //   128: swap           
        //   129: aastore        
        //   130: dup_x1         
        //   131: swap           
        //   132: iconst_1       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_0       
        //   138: swap           
        //   139: aastore        
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: return         
        //   151: new             Ljava/util/ArrayList;
        //   154: dup            
        //   155: invokespecial   java/util/ArrayList.<init>:()V
        //   158: astore          14
        //   160: new             Ljava/util/Scanner;
        //   163: dup            
        //   164: aload           13
        //   166: invokespecial   java/util/Scanner.<init>:(Ljava/io/File;)V
        //   169: astore          15
        //   171: aload           15
        //   173: invokevirtual   java/util/Scanner.hasNext:()Z
        //   176: ifeq            248
        //   179: aload           15
        //   181: invokevirtual   java/util/Scanner.nextLine:()Ljava/lang/String;
        //   184: astore          16
        //   186: aload           16
        //   188: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   191: aload           10
        //   193: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   196: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   199: aload           9
        //   201: ifnull          260
        //   204: aload           9
        //   206: ifnull          242
        //   209: goto            216
        //   212: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   215: athrow         
        //   216: ifeq            243
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   225: athrow         
        //   226: aload           14
        //   228: aload           16
        //   230: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   235: goto            242
        //   238: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   241: athrow         
        //   242: pop            
        //   243: aload           9
        //   245: ifnonnull       171
        //   248: aload           14
        //   250: invokestatic    java/util/Collections.reverse:(Ljava/util/List;)V
        //   253: aload           14
        //   255: invokeinterface java/util/List.isEmpty:()Z
        //   260: aload           9
        //   262: ifnull          354
        //   265: ifeq            331
        //   268: goto            275
        //   271: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   274: athrow         
        //   275: aload_0        
        //   276: aload_2        
        //   277: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rn:Ljava/lang/String;
        //   280: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   283: bipush          8
        //   285: aaload         
        //   286: aload           10
        //   288: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   291: lload           5
        //   293: iconst_3       
        //   294: anewarray       Ljava/lang/Object;
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   303: iconst_2       
        //   304: swap           
        //   305: aastore        
        //   306: dup_x1         
        //   307: swap           
        //   308: iconst_1       
        //   309: swap           
        //   310: aastore        
        //   311: dup_x1         
        //   312: swap           
        //   313: iconst_0       
        //   314: swap           
        //   315: aastore        
        //   316: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   319: aload           9
        //   321: ifnonnull       770
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   330: athrow         
        //   331: aload           14
        //   333: invokeinterface java/util/List.size:()I
        //   338: i2d            
        //   339: ldc2_w          10.0
        //   342: ddiv           
        //   343: invokestatic    java/lang/Math.ceil:(D)D
        //   346: d2i            
        //   347: goto            354
        //   350: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   353: athrow         
        //   354: istore          16
        //   356: iload           11
        //   358: aload           9
        //   360: ifnull          513
        //   363: iload           16
        //   365: if_icmple       439
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   374: athrow         
        //   375: aload_0        
        //   376: aload_2        
        //   377: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ME:Ljava/lang/String;
        //   380: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   383: iconst_0       
        //   384: aaload         
        //   385: iload           11
        //   387: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   390: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   393: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   396: bipush          7
        //   398: aaload         
        //   399: aload           10
        //   401: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   404: lload           5
        //   406: iconst_3       
        //   407: anewarray       Ljava/lang/Object;
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   416: iconst_2       
        //   417: swap           
        //   418: aastore        
        //   419: dup_x1         
        //   420: swap           
        //   421: iconst_1       
        //   422: swap           
        //   423: aastore        
        //   424: dup_x1         
        //   425: swap           
        //   426: iconst_0       
        //   427: swap           
        //   428: aastore        
        //   429: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   432: goto            439
        //   435: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   438: athrow         
        //   439: aload_0        
        //   440: aload_2        
        //   441: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yN:Ljava/lang/String;
        //   444: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   447: astore          19
        //   449: aload           19
        //   451: bipush          7
        //   453: aaload         
        //   454: aload           10
        //   456: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   459: aload           19
        //   461: bipush          9
        //   463: aaload         
        //   464: iload           11
        //   466: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   469: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   472: aload           19
        //   474: iconst_3       
        //   475: aaload         
        //   476: iload           16
        //   478: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   481: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   484: lload           5
        //   486: iconst_3       
        //   487: anewarray       Ljava/lang/Object;
        //   490: dup_x2         
        //   491: dup_x2         
        //   492: pop            
        //   493: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   496: iconst_2       
        //   497: swap           
        //   498: aastore        
        //   499: dup_x1         
        //   500: swap           
        //   501: iconst_1       
        //   502: swap           
        //   503: aastore        
        //   504: dup_x1         
        //   505: swap           
        //   506: iconst_0       
        //   507: swap           
        //   508: aastore        
        //   509: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   512: iconst_0       
        //   513: istore          17
        //   515: iload           11
        //   517: iconst_1       
        //   518: isub           
        //   519: bipush          10
        //   521: imul           
        //   522: istore          18
        //   524: iload           18
        //   526: iload           11
        //   528: bipush          10
        //   530: imul           
        //   531: if_icmpge       697
        //   534: aload           9
        //   536: ifnull          770
        //   539: iload           18
        //   541: aload           9
        //   543: ifnull          579
        //   546: goto            553
        //   549: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   552: athrow         
        //   553: aload           14
        //   555: invokeinterface java/util/List.size:()I
        //   560: if_icmpge       689
        //   563: goto            570
        //   566: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   569: athrow         
        //   570: iload           17
        //   572: goto            579
        //   575: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   578: athrow         
        //   579: ifle            624
        //   582: aload_2        
        //   583: lload           7
        //   585: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   588: bipush          10
        //   590: aaload         
        //   591: iconst_2       
        //   592: anewarray       Ljava/lang/Object;
        //   595: dup_x1         
        //   596: swap           
        //   597: iconst_1       
        //   598: swap           
        //   599: aastore        
        //   600: dup_x2         
        //   601: dup_x2         
        //   602: pop            
        //   603: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   606: iconst_0       
        //   607: swap           
        //   608: aastore        
        //   609: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   612: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Ljava/lang/String;)V
        //   617: goto            624
        //   620: invokestatic    me/frep/vulcan/spigot/Vulcan_w.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   623: athrow         
        //   624: aload_2        
        //   625: new             Ljava/lang/StringBuilder;
        //   628: dup            
        //   629: invokespecial   java/lang/StringBuilder.<init>:()V
        //   632: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qc:Ljava/lang/String;
        //   635: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   638: aload           14
        //   640: iload           18
        //   642: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   647: checkcast       Ljava/lang/String;
        //   650: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   653: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   656: lload           7
        //   658: dup2_x1        
        //   659: pop2           
        //   660: iconst_2       
        //   661: anewarray       Ljava/lang/Object;
        //   664: dup_x1         
        //   665: swap           
        //   666: iconst_1       
        //   667: swap           
        //   668: aastore        
        //   669: dup_x2         
        //   670: dup_x2         
        //   671: pop            
        //   672: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   675: iconst_0       
        //   676: swap           
        //   677: aastore        
        //   678: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   681: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Ljava/lang/String;)V
        //   686: iinc            17, 1
        //   689: iinc            18, 1
        //   692: aload           9
        //   694: ifnonnull       524
        //   697: aload_0        
        //   698: aload_2        
        //   699: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yN:Ljava/lang/String;
        //   702: getstatic       me/frep/vulcan/spigot/Vulcan_w.d:[Ljava/lang/String;
        //   705: astore          19
        //   707: aload           19
        //   709: bipush          7
        //   711: aaload         
        //   712: aload           10
        //   714: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   717: aload           19
        //   719: bipush          9
        //   721: aaload         
        //   722: iload           11
        //   724: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   727: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   730: aload           19
        //   732: iconst_5       
        //   733: aaload         
        //   734: iload           16
        //   736: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   739: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   742: lload           5
        //   744: iconst_3       
        //   745: anewarray       Ljava/lang/Object;
        //   748: dup_x2         
        //   749: dup_x2         
        //   750: pop            
        //   751: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   754: iconst_2       
        //   755: swap           
        //   756: aastore        
        //   757: dup_x1         
        //   758: swap           
        //   759: iconst_1       
        //   760: swap           
        //   761: aastore        
        //   762: dup_x1         
        //   763: swap           
        //   764: iconst_0       
        //   765: swap           
        //   766: aastore        
        //   767: invokevirtual   me/frep/vulcan/spigot/Vulcan_w.Vulcan_W:([Ljava/lang/Object;)V
        //   770: goto            780
        //   773: astore          14
        //   775: aload           14
        //   777: invokevirtual   java/io/FileNotFoundException.printStackTrace:()V
        //   780: return         
        //    StackMapTable: 00 28 FF 00 6A 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 00 00 00 00 00 07 00 35 00 01 07 00 79 03 63 07 00 79 03 00 FF 00 13 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 00 00 00 07 00 35 00 00 FF 00 28 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 07 00 34 00 00 07 00 35 00 01 07 00 79 43 01 45 07 00 79 03 4B 07 00 79 43 01 00 FF 00 04 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 00 00 00 07 00 35 00 00 4B 01 4A 07 00 79 03 73 07 00 79 03 52 07 00 79 43 01 FF 00 10 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 01 00 00 07 00 35 00 01 07 00 79 03 7B 07 00 79 03 F7 00 49 01 FF 00 0A 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 01 01 01 07 00 35 00 00 58 07 00 79 43 01 4C 07 00 79 03 44 07 00 79 43 01 68 07 00 79 03 FB 00 40 07 FF 00 48 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 A6 07 00 A9 00 00 00 07 00 35 00 00 FF 00 02 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 00 00 00 00 00 07 00 35 00 01 07 00 79 FF 00 06 00 11 07 00 02 07 00 35 07 00 2C 04 04 04 07 00 34 07 00 34 01 07 00 34 07 00 9A 07 00 F9 00 00 00 00 07 00 35 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                           
        //  -----  -----  -----  -----  -------------------------------
        //  579    617    620    624    Ljava/io/FileNotFoundException;
        //  553    572    575    579    Ljava/io/FileNotFoundException;
        //  539    563    566    570    Ljava/io/FileNotFoundException;
        //  534    546    549    553    Ljava/io/FileNotFoundException;
        //  363    432    435    439    Ljava/io/FileNotFoundException;
        //  356    368    371    375    Ljava/io/FileNotFoundException;
        //  275    347    350    354    Ljava/io/FileNotFoundException;
        //  265    324    327    331    Ljava/io/FileNotFoundException;
        //  260    268    271    275    Ljava/io/FileNotFoundException;
        //  216    235    238    242    Ljava/io/FileNotFoundException;
        //  204    219    222    226    Ljava/io/FileNotFoundException;
        //  186    209    212    216    Ljava/io/FileNotFoundException;
        //  95     143    146    150    Ljava/io/FileNotFoundException;
        //  90     103    106    110    Ljava/io/FileNotFoundException;
        //  151    770    773    780    Ljava/io/FileNotFoundException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0216:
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
        b = Vulcan_a.a(-9027621788513003258L, 7341625896363168725L, MethodHandles.lookup().lookupClass()).a(186291537909301L);
        final long n = Vulcan_w.b ^ 0x6DEEFE672731L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[14];
        int n2 = 0;
        String s;
        int n3 = (s = "§\u0099|.e\u00efµ\u0082\u0010©\\\u0007\u0080\u00d2\u00dd\u00d8(K\u0010\u00ffQp¶\u00fb\f\u0018!f\u0087\u00e2\u00d3$,\u001d\u00ea?&,\u0091b\u00f9\u0080\u0095\u00d2\u0019\u00f5\u00d8\u001c\u0098@\u0010¦\u008c!-a\u0094\u00da-\u00f2w\u00f4\u0089n\u00f7z\u0086\bI\"C\u009e\u0014\u0094\u00ce?\u0010¦\u008c!-a\u0094\u00da-\u00f2w\u00f4\u0089n\u00f7z\u0086\u0010\u00d7\u0099Hh\u0082\u008aw\u0003}\u00e5o\u0080\n\u00d9R°\u0010\u00d2\u00e8£\u0015\u00c2\u0098\u00c4\u0099\\\u00c7\u0082Y\u0093\u00c3\u009a¸\u0010\u00d2\u00e8£\u0015\u00c2\u0098\u00c4\u0099\\\u00c7\u0082Y\u0093\u00c3\u009a¸\b§\u0099|.e\u00efµ\u0082\bZ¦[n\u00d7Gl\u00cb\bM\u00d7\u00c6\u00ff\u00cb\u00ceMh").length();
        int n4 = 8;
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
                    final String intern = b(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            d2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0143;
                            }
                            n3 = (s = "\u00fc½\u00fb~4'\u0094.\b¾\u0012\u008e\u008c\u00f2i\u0093\u0010t\u00ed&m«g<oq\u00d7\u00fdy\u00c6\u00f0wQ").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            d2[n2++] = intern;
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
        d = d2;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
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
