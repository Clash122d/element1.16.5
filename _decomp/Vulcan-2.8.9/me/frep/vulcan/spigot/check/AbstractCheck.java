// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Objects;
import me.frep.vulcan.spigot.Vulcan_sT;
import java.lang.annotation.Annotation;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.Vulcan_ez;
import me.frep.vulcan.spigot.Vulcan_sS;
import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.api.check.Check;

public abstract class AbstractCheck implements Check
{
    protected final Vulcan_eR Vulcan_B;
    private int Vulcan_m;
    private double Vulcan_V;
    public final String Vulcan_e;
    public final double Vulcan_A;
    public final double Vulcan_b;
    public final double Vulcan_L;
    private static int Vulcan_u;
    private static final long a;
    private static final String[] c;
    
    public AbstractCheck(final Vulcan_eR vulcan_B) {
        final long n = AbstractCheck.a ^ 0x4E02B88149C0L;
        this.Vulcan_e = this.getClass().getSimpleName();
        this.Vulcan_A = Vulcan__j.Vulcan_rF.get(this.Vulcan_e);
        final int[] vulcan_p = Vulcan_sS.Vulcan_p();
        this.Vulcan_b = Vulcan__j.Vulcan_q4.get(this.Vulcan_e);
        this.Vulcan_L = Vulcan__j.Vulcan_qn.get(this.Vulcan_e);
        this.Vulcan_B = vulcan_B;
        if (vulcan_p == null) {
            int vulcan_K = Vulcan_K();
            Vulcan_y(++vulcan_K);
        }
    }
    
    public abstract void Vulcan_Z(final Object[] p0);
    
    public void Vulcan_s(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          35937737184047
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          85666052668797
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          55970046244792
        //    45: lxor           
        //    46: lstore          9
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    52: astore          11
        //    54: aload           11
        //    56: ifnull          459
        //    59: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iO:Ljava/util/Map;
        //    62: aload_0        
        //    63: iconst_0       
        //    64: anewarray       Ljava/lang/Object;
        //    67: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //    70: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: checkcast       Ljava/lang/Boolean;
        //    78: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    81: ifeq            381
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload_0        
        //    92: aload           11
        //    94: ifnull          420
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: lload_2        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: ifle            401
        //   110: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //   113: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M:Ljava/util/Map;
        //   116: aload_0        
        //   117: iconst_0       
        //   118: anewarray       Ljava/lang/Object;
        //   121: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   124: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   129: checkcast       Ljava/lang/Integer;
        //   132: invokevirtual   java/lang/Integer.intValue:()I
        //   135: if_icmple       381
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   144: athrow         
        //   145: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //   148: lload_2        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: ifle            342
        //   154: aload           11
        //   156: ifnull          342
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: ifeq            268
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: new             Lme/frep/vulcan/api/event/VulcanSetbackEvent;
        //   179: dup            
        //   180: aload_0        
        //   181: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   184: iconst_0       
        //   185: anewarray       Ljava/lang/Object;
        //   188: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   191: aload_0        
        //   192: invokespecial   me/frep/vulcan/api/event/VulcanSetbackEvent.<init>:(Lorg/bukkit/entity/Player;Lme/frep/vulcan/api/check/Check;)V
        //   195: astore          12
        //   197: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   200: aload           12
        //   202: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //   207: lload_2        
        //   208: lconst_0       
        //   209: lcmp           
        //   210: ifle            257
        //   213: aload           12
        //   215: invokevirtual   me/frep/vulcan/api/event/VulcanSetbackEvent.isCancelled:()Z
        //   218: ifne            257
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   232: lload           7
        //   234: iconst_1       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   244: iconst_0       
        //   245: swap           
        //   246: aastore        
        //   247: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)V
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: lload_2        
        //   258: lconst_0       
        //   259: lcmp           
        //   260: ifle            419
        //   263: aload           11
        //   265: ifnonnull       381
        //   268: lload_2        
        //   269: lconst_0       
        //   270: lcmp           
        //   271: iflt            459
        //   274: aload_0        
        //   275: aload           11
        //   277: ifnull          420
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   290: iconst_0       
        //   291: anewarray       Ljava/lang/Object;
        //   294: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   297: new             Ljava/lang/StringBuilder;
        //   300: dup            
        //   301: invokespecial   java/lang/StringBuilder.<init>:()V
        //   304: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //   307: bipush          6
        //   309: aaload         
        //   310: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   313: aload_0        
        //   314: iconst_0       
        //   315: anewarray       Ljava/lang/Object;
        //   318: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   321: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   324: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   327: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   330: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: ifne            381
        //   345: aload_0        
        //   346: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   349: iconst_0       
        //   350: anewarray       Ljava/lang/Object;
        //   353: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   356: lload           7
        //   358: iconst_1       
        //   359: anewarray       Ljava/lang/Object;
        //   362: dup_x2         
        //   363: dup_x2         
        //   364: pop            
        //   365: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   368: iconst_0       
        //   369: swap           
        //   370: aastore        
        //   371: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)V
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: aload_0        
        //   382: lload           5
        //   384: iconst_1       
        //   385: anewarray       Ljava/lang/Object;
        //   388: dup_x2         
        //   389: dup_x2         
        //   390: pop            
        //   391: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   394: iconst_0       
        //   395: swap           
        //   396: aastore        
        //   397: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_w:([Ljava/lang/Object;)V
        //   400: aload_0        
        //   401: lload           9
        //   403: iconst_1       
        //   404: anewarray       Ljava/lang/Object;
        //   407: dup_x2         
        //   408: dup_x2         
        //   409: pop            
        //   410: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   413: iconst_0       
        //   414: swap           
        //   415: aastore        
        //   416: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:([Ljava/lang/Object;)V
        //   419: aload_0        
        //   420: aload_0        
        //   421: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_L:D
        //   424: iconst_1       
        //   425: anewarray       Ljava/lang/Object;
        //   428: dup_x2         
        //   429: dup_x2         
        //   430: pop            
        //   431: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   434: iconst_0       
        //   435: swap           
        //   436: aastore        
        //   437: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_D:([Ljava/lang/Object;)V
        //   440: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   443: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_U:()Ljava/util/concurrent/ExecutorService;
        //   446: aload_0        
        //   447: aload           4
        //   449: invokedynamic   BootstrapMethod #0, run:(Lme/frep/vulcan/spigot/check/AbstractCheck;Ljava/lang/Object;)Ljava/lang/Runnable;
        //   454: invokeinterface java/util/concurrent/ExecutorService.execute:(Ljava/lang/Runnable;)V
        //   459: return         
        //    StackMapTable: 00 17 FF 00 57 00 08 07 00 02 07 00 83 04 07 00 04 04 04 04 07 00 63 00 01 07 00 68 03 48 07 00 68 43 07 00 02 64 07 00 68 03 50 07 00 68 43 01 45 07 00 68 03 FF 00 4C 00 09 07 00 02 07 00 83 04 07 00 04 04 04 04 07 00 63 07 00 93 00 01 07 00 68 03 FA 00 0A 4E 07 00 68 43 07 00 02 72 07 00 68 43 01 62 07 00 68 03 53 07 00 02 11 40 07 00 02 26
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     84     87     91     Ljava/lang/RuntimeException;
        //  59     97     100    104    Ljava/lang/RuntimeException;
        //  91     138    141    145    Ljava/lang/RuntimeException;
        //  104    159    162    166    Ljava/lang/RuntimeException;
        //  145    169    172    176    Ljava/lang/RuntimeException;
        //  197    250    253    257    Ljava/lang/RuntimeException;
        //  257    280    283    287    Ljava/lang/RuntimeException;
        //  268    335    338    342    Ljava/lang/RuntimeException;
        //  342    374    377    381    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0091:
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
    
    public void Vulcan_x(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          81624005619167
        //    23: lxor           
        //    24: lstore          4
        //    26: dup2           
        //    27: ldc2_w          43406406468493
        //    30: lxor           
        //    31: lstore          6
        //    33: dup2           
        //    34: ldc2_w          97257175796040
        //    37: lxor           
        //    38: lstore          8
        //    40: pop2           
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    44: astore          10
        //    46: aload           10
        //    48: ifnull          448
        //    51: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iO:Ljava/util/Map;
        //    54: aload_0        
        //    55: iconst_0       
        //    56: anewarray       Ljava/lang/Object;
        //    59: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //    62: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    67: checkcast       Ljava/lang/Boolean;
        //    70: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    73: ifeq            372
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload_0        
        //    84: aload           10
        //    86: ifnull          411
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: iflt            392
        //   102: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.getVl:()I
        //   105: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M:Ljava/util/Map;
        //   108: aload_0        
        //   109: iconst_0       
        //   110: anewarray       Ljava/lang/Object;
        //   113: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   116: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   121: checkcast       Ljava/lang/Integer;
        //   124: invokevirtual   java/lang/Integer.intValue:()I
        //   127: if_icmple       372
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rb:Z
        //   140: lload_2        
        //   141: lconst_0       
        //   142: lcmp           
        //   143: ifle            333
        //   146: aload           10
        //   148: ifnull          333
        //   151: goto            158
        //   154: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: ifeq            260
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: new             Lme/frep/vulcan/api/event/VulcanSetbackEvent;
        //   171: dup            
        //   172: aload_0        
        //   173: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   183: aload_0        
        //   184: invokespecial   me/frep/vulcan/api/event/VulcanSetbackEvent.<init>:(Lorg/bukkit/entity/Player;Lme/frep/vulcan/api/check/Check;)V
        //   187: astore          11
        //   189: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   192: aload           11
        //   194: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //   199: lload_2        
        //   200: lconst_0       
        //   201: lcmp           
        //   202: iflt            249
        //   205: aload           11
        //   207: invokevirtual   me/frep/vulcan/api/event/VulcanSetbackEvent.isCancelled:()Z
        //   210: ifne            249
        //   213: aload_0        
        //   214: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   224: lload           6
        //   226: iconst_1       
        //   227: anewarray       Ljava/lang/Object;
        //   230: dup_x2         
        //   231: dup_x2         
        //   232: pop            
        //   233: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   236: iconst_0       
        //   237: swap           
        //   238: aastore        
        //   239: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)V
        //   242: goto            249
        //   245: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: lload_2        
        //   250: lconst_0       
        //   251: lcmp           
        //   252: ifle            410
        //   255: aload           10
        //   257: ifnonnull       372
        //   260: lload_2        
        //   261: lconst_0       
        //   262: lcmp           
        //   263: ifle            448
        //   266: aload_0        
        //   267: aload           10
        //   269: ifnull          411
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   282: iconst_0       
        //   283: anewarray       Ljava/lang/Object;
        //   286: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   289: new             Ljava/lang/StringBuilder;
        //   292: dup            
        //   293: invokespecial   java/lang/StringBuilder.<init>:()V
        //   296: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //   299: iconst_4       
        //   300: aaload         
        //   301: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   304: aload_0        
        //   305: iconst_0       
        //   306: anewarray       Ljava/lang/Object;
        //   309: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   312: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   315: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   318: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   321: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   326: goto            333
        //   329: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: ifne            372
        //   336: aload_0        
        //   337: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   340: iconst_0       
        //   341: anewarray       Ljava/lang/Object;
        //   344: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   347: lload           6
        //   349: iconst_1       
        //   350: anewarray       Ljava/lang/Object;
        //   353: dup_x2         
        //   354: dup_x2         
        //   355: pop            
        //   356: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   359: iconst_0       
        //   360: swap           
        //   361: aastore        
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)V
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: aload_0        
        //   373: lload           4
        //   375: iconst_1       
        //   376: anewarray       Ljava/lang/Object;
        //   379: dup_x2         
        //   380: dup_x2         
        //   381: pop            
        //   382: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   385: iconst_0       
        //   386: swap           
        //   387: aastore        
        //   388: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_w:([Ljava/lang/Object;)V
        //   391: aload_0        
        //   392: lload           8
        //   394: iconst_1       
        //   395: anewarray       Ljava/lang/Object;
        //   398: dup_x2         
        //   399: dup_x2         
        //   400: pop            
        //   401: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   404: iconst_0       
        //   405: swap           
        //   406: aastore        
        //   407: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:([Ljava/lang/Object;)V
        //   410: aload_0        
        //   411: aload_0        
        //   412: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_L:D
        //   415: iconst_1       
        //   416: anewarray       Ljava/lang/Object;
        //   419: dup_x2         
        //   420: dup_x2         
        //   421: pop            
        //   422: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   425: iconst_0       
        //   426: swap           
        //   427: aastore        
        //   428: invokevirtual   me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_D:([Ljava/lang/Object;)V
        //   431: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   434: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_U:()Ljava/util/concurrent/ExecutorService;
        //   437: aload_0        
        //   438: invokedynamic   BootstrapMethod #1, run:(Lme/frep/vulcan/spigot/check/AbstractCheck;)Ljava/lang/Runnable;
        //   443: invokeinterface java/util/concurrent/ExecutorService.execute:(Ljava/lang/Runnable;)V
        //   448: return         
        //    StackMapTable: 00 17 FF 00 4F 00 07 07 00 02 07 00 83 04 04 04 04 07 00 63 00 01 07 00 68 03 48 07 00 68 43 07 00 02 64 07 00 68 03 50 07 00 68 43 01 45 07 00 68 03 FF 00 4C 00 08 07 00 02 07 00 83 04 04 04 04 07 00 63 07 00 93 00 01 07 00 68 03 FA 00 0A 4E 07 00 68 43 07 00 02 71 07 00 68 43 01 62 07 00 68 03 53 07 00 02 11 40 07 00 02 24
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     76     79     83     Ljava/lang/RuntimeException;
        //  51     89     92     96     Ljava/lang/RuntimeException;
        //  83     130    133    137    Ljava/lang/RuntimeException;
        //  96     151    154    158    Ljava/lang/RuntimeException;
        //  137    161    164    168    Ljava/lang/RuntimeException;
        //  189    242    245    249    Ljava/lang/RuntimeException;
        //  249    272    275    279    Ljava/lang/RuntimeException;
        //  260    326    329    333    Ljava/lang/RuntimeException;
        //  333    365    368    372    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0083:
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
    
    public void Vulcan_j(final Object[] array) {
        Vulcan_ez.INSTANCE.Vulcan_U().execute(this::lambda$punish$2);
    }
    
    protected boolean Vulcan_H(final Object[] array) {
        return this.Vulcan_B.Vulcan_H(new Object[0]).Vulcan_s(new Object[] { AbstractCheck.a ^ (long)array[1] ^ 0x4D64F1E08383L, array[0] });
    }
    
    public int Vulcan_A(final Object[] array) {
        return Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    public double Vulcan_p(final Object[] array) {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_n(new Object[] { this, AbstractCheck.a ^ (long)array[0] ^ 0x7ACE189C3444L, this.Vulcan_B });
        return this.Vulcan_V = Math.min(10000.0, this.Vulcan_V + 1.0);
    }
    
    public double Vulcan_d(final Object[] array) {
        return this.Vulcan_V = Math.max(0.0, this.Vulcan_V - (double)array[0]);
    }
    
    public double Vulcan_V(final Object[] array) {
        return this.Vulcan_V = Math.min(10000.0, this.Vulcan_V + (double)array[0]);
    }
    
    public void Vulcan_u(final Object[] array) {
        this.Vulcan_V = 0.0;
    }
    
    public void Vulcan_D(final Object[] array) {
        this.Vulcan_V *= (double)array[0];
    }
    
    public void Vulcan_f(final Object[] array) {
        this.Vulcan_d(new Object[] { this.Vulcan_b });
    }
    
    public int Vulcan_j(final Object[] array) {
        return this.Vulcan_B.Vulcan_R(new Object[0]).Vulcan_S(new Object[0]);
    }
    
    public boolean Vulcan_l(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: pop            
        //    23: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.a:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    32: astore          5
        //    34: aload_0        
        //    35: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    38: iconst_0       
        //    39: anewarray       Ljava/lang/Object;
        //    42: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //    45: iconst_0       
        //    46: anewarray       Ljava/lang/Object;
        //    49: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_S:([Ljava/lang/Object;)I
        //    52: iload           4
        //    54: aload           5
        //    56: ifnull          111
        //    59: if_icmpge       118
        //    62: goto            69
        //    65: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    68: athrow         
        //    69: aload_0        
        //    70: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    73: iconst_0       
        //    74: anewarray       Ljava/lang/Object;
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //    80: iconst_0       
        //    81: anewarray       Ljava/lang/Object;
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_Z:([Ljava/lang/Object;)I
        //    87: aload           5
        //    89: ifnull          115
        //    92: goto            99
        //    95: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: iload           4
        //   101: bipush          6
        //   103: imul           
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: if_icmpge       118
        //   114: iconst_1       
        //   115: goto            119
        //   118: iconst_0       
        //   119: ireturn        
        //    StackMapTable: 00 09 FF 00 41 00 05 07 00 02 07 00 83 04 01 07 00 63 00 01 07 00 68 03 59 07 00 68 43 01 47 07 00 68 FF 00 03 00 05 07 00 02 07 00 83 04 01 07 00 63 00 02 01 01 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     62     65     69     Ljava/lang/RuntimeException;
        //  59     92     95     99     Ljava/lang/RuntimeException;
        //  69     104    107    111    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0069:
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
    
    public CheckInfo Vulcan__(final Object[] array) {
        final long l = AbstractCheck.a ^ (long)array[0] ^ 0x600E35EECC0FL;
        final int[] vulcan_p = Vulcan_sS.Vulcan_p();
        Label_0057: {
            try {
                if (vulcan_p == null) {
                    return null;
                }
                final AbstractCheck abstractCheck = this;
                final Class<? extends AbstractCheck> clazz = abstractCheck.getClass();
                final Class<CheckInfo> clazz2 = CheckInfo.class;
                final boolean b = clazz.isAnnotationPresent(clazz2);
                if (b) {
                    break Label_0057;
                }
                break Label_0057;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final AbstractCheck abstractCheck = this;
                final Class<? extends AbstractCheck> clazz = abstractCheck.getClass();
                final Class<CheckInfo> clazz2 = CheckInfo.class;
                final boolean b = clazz.isAnnotationPresent(clazz2);
                if (b) {
                    return this.getClass().getAnnotation(CheckInfo.class);
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        Vulcan_sT.Vulcan_h(new Object[] { l, AbstractCheck.c[3] + this.Vulcan_e + "." });
        return null;
    }
    
    public void Vulcan_J(final Object[] array) {
        Vulcan_sT.Vulcan_x(new Object[] { array[1], AbstractCheck.a ^ (long)array[0] ^ 0x704AE3F481B0L });
    }
    
    @Override
    public String getCategory() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          85983397787154
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    11: ldc_w           ""
        //    14: astore          4
        //    16: astore_3       
        //    17: aload_0        
        //    18: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    21: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //    24: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //    27: iconst_0       
        //    28: aaload         
        //    29: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    32: aload_3        
        //    33: ifnull          84
        //    36: ifeq            62
        //    39: goto            46
        //    42: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    45: athrow         
        //    46: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //    49: astore          5
        //    51: aload           5
        //    53: bipush          8
        //    55: aaload         
        //    56: astore          4
        //    58: aload_3        
        //    59: ifnonnull       157
        //    62: aload_0        
        //    63: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    66: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //    69: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //    72: iconst_1       
        //    73: aaload         
        //    74: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    77: goto            84
        //    80: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    83: athrow         
        //    84: aload_3        
        //    85: ifnull          147
        //    88: ifeq            114
        //    91: goto            98
        //    94: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //   101: astore          5
        //   103: aload           5
        //   105: bipush          7
        //   107: aaload         
        //   108: astore          4
        //   110: aload_3        
        //   111: ifnonnull       157
        //   114: aload_0        
        //   115: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   118: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   121: aload_3        
        //   122: ifnull          159
        //   125: goto            132
        //   128: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //   135: iconst_5       
        //   136: aaload         
        //   137: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifeq            157
        //   150: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.c:[Ljava/lang/String;
        //   153: iconst_2       
        //   154: aaload         
        //   155: astore          4
        //   157: aload           4
        //   159: areturn        
        //    StackMapTable: 00 0E FF 00 2A 00 04 07 00 02 04 07 00 63 07 00 BF 00 01 07 00 68 03 0F 51 07 00 68 43 01 49 07 00 68 03 0F 4D 07 00 68 43 07 00 BF 4A 07 00 68 43 01 09 41 07 00 BF
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  17     39     42     46     Ljava/lang/RuntimeException;
        //  58     77     80     84     Ljava/lang/RuntimeException;
        //  84     91     94     98     Ljava/lang/RuntimeException;
        //  110    125    128    132    Ljava/lang/RuntimeException;
        //  114    140    143    147    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0114:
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
    
    public boolean Vulcan_i(final Object[] array) {
        return this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_e(new Object[0]);
    }
    
    public boolean Vulcan_n(final Object[] array) {
        return this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_Z(new Object[0]);
    }
    
    @Override
    public String getName() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x2B6C00D50D2EL ^ 0x49FF42F35A1EL }).name().toLowerCase().replaceAll(" ", "");
    }
    
    @Override
    public char getType() {
        return Character.toLowerCase(this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x66814FEF956CL ^ 0x4120DC9C25CL }).type());
    }
    
    @Override
    public String toString() {
        return super.toString();
    }
    
    @Override
    public int getVl() {
        return this.Vulcan_m;
    }
    
    @Override
    public int getMaxVl() {
        return Vulcan__j.Vulcan_rA.get(this.Vulcan_e);
    }
    
    @Override
    public int getMinimumVlToNotify() {
        return Vulcan__j.Vulcan_C.get(this.Vulcan_e);
    }
    
    @Override
    public double getMaxBuffer() {
        return this.Vulcan_A;
    }
    
    @Override
    public String getDescription() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x7CD60900C21FL ^ 0x1E454B26952FL }).description();
    }
    
    @Override
    public String getComplexType() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x121C9D81056L ^ 0x63B28BFE4766L }).complexType();
    }
    
    @Override
    public double getBufferDecay() {
        return this.Vulcan_b;
    }
    
    @Override
    public int getAlertInterval() {
        return Vulcan__j.Vulcan_yt.get(this.Vulcan_e);
    }
    
    @Override
    public double getBufferMultiple() {
        return this.Vulcan_L;
    }
    
    @Override
    public boolean isExperimental() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x898B751E4AFL ^ 0x6A0BF577B39FL }).experimental();
    }
    
    @Override
    public boolean isPunishable() {
        return Vulcan__j.Vulcan_r0.get(this.Vulcan_e);
    }
    
    @Override
    public String getDisplayName() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x3401CAB415F7L ^ 0x5692889242C7L }).name();
    }
    
    @Override
    public char getDisplayType() {
        return this.Vulcan__(new Object[] { AbstractCheck.a ^ 0x3FE503222E2BL ^ 0x5D764104791BL }).type();
    }
    
    public void Vulcan_w(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          104738681589088
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    30: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Ms:Ljava/util/Map;
        //    33: aload_0        
        //    34: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    37: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    42: checkcast       Ljava/lang/Boolean;
        //    45: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    48: istore          7
        //    50: astore          6
        //    52: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_c:Ljava/util/Map;
        //    55: aload_0        
        //    56: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    59: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    64: checkcast       Ljava/lang/Integer;
        //    67: invokevirtual   java/lang/Integer.intValue:()I
        //    70: istore          8
        //    72: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rS:Ljava/util/Map;
        //    75: aload_0        
        //    76: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    79: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    84: checkcast       Ljava/lang/Integer;
        //    87: invokevirtual   java/lang/Integer.intValue:()I
        //    90: istore          9
        //    92: iload           7
        //    94: aload           6
        //    96: ifnull          120
        //    99: ifeq            213
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload_0        
        //   110: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_m:I
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: iload           8
        //   122: lload_2        
        //   123: lconst_0       
        //   124: lcmp           
        //   125: ifle            168
        //   128: aload           6
        //   130: ifnull          168
        //   133: if_icmplt       213
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: aload_0        
        //   144: aload           6
        //   146: ifnull          180
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_m:I
        //   159: iload           9
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: irem           
        //   169: ifne            213
        //   172: aload_0        
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   190: lload           4
        //   192: iconst_2       
        //   193: anewarray       Ljava/lang/Object;
        //   196: dup_x2         
        //   197: dup_x2         
        //   198: pop            
        //   199: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   202: iconst_1       
        //   203: swap           
        //   204: aastore        
        //   205: dup_x1         
        //   206: swap           
        //   207: iconst_0       
        //   208: swap           
        //   209: aastore        
        //   210: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_j:([Ljava/lang/Object;)V
        //   213: return         
        //    StackMapTable: 00 0D FF 00 69 00 08 07 00 02 07 00 83 04 04 07 00 63 01 01 01 00 01 07 00 68 03 46 07 00 68 43 01 52 07 00 68 03 48 07 00 68 43 07 00 02 47 07 00 68 FF 00 03 00 08 07 00 02 07 00 83 04 04 07 00 63 01 01 01 00 02 01 01 47 07 00 68 43 07 00 02 20
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  92     102    105    109    Ljava/lang/RuntimeException;
        //  99     113    116    120    Ljava/lang/RuntimeException;
        //  120    136    139    143    Ljava/lang/RuntimeException;
        //  133    149    152    156    Ljava/lang/RuntimeException;
        //  143    161    164    168    Ljava/lang/RuntimeException;
        //  168    173    176    180    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0143:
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
    
    public void Vulcan_e(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/check/AbstractCheck.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_p:()[I
        //    21: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_yy:Ljava/util/Map;
        //    24: aload_0        
        //    25: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    28: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: checkcast       Ljava/lang/Boolean;
        //    36: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    39: istore          5
        //    41: astore          4
        //    43: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iW:Ljava/util/Map;
        //    46: aload_0        
        //    47: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    50: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    55: checkcast       Ljava/lang/Integer;
        //    58: invokevirtual   java/lang/Integer.intValue:()I
        //    61: istore          6
        //    63: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q7:Ljava/util/Map;
        //    66: aload_0        
        //    67: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_e:Ljava/lang/String;
        //    70: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: checkcast       Ljava/lang/Integer;
        //    78: invokevirtual   java/lang/Integer.intValue:()I
        //    81: istore          7
        //    83: iload           5
        //    85: aload           4
        //    87: ifnull          111
        //    90: ifeq            199
        //    93: goto            100
        //    96: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_m:I
        //   104: goto            111
        //   107: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   110: athrow         
        //   111: iload           6
        //   113: lload_2        
        //   114: lconst_0       
        //   115: lcmp           
        //   116: iflt            159
        //   119: aload           4
        //   121: ifnull          159
        //   124: if_icmplt       199
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: aload           4
        //   137: ifnull          177
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_m:I
        //   150: iload           7
        //   152: goto            159
        //   155: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   158: athrow         
        //   159: irem           
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            202
        //   166: ifne            199
        //   169: aload_0        
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: getfield        me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   187: iconst_1       
        //   188: anewarray       Ljava/lang/Object;
        //   191: dup_x1         
        //   192: swap           
        //   193: iconst_0       
        //   194: swap           
        //   195: aastore        
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_F:([Ljava/lang/Object;)V
        //   199: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   202: lload_2        
        //   203: lconst_0       
        //   204: lcmp           
        //   205: ifle            212
        //   208: ifne            224
        //   211: iconst_1       
        //   212: newarray        I
        //   214: invokestatic    me/frep/vulcan/spigot/Vulcan_sS.Vulcan_D:([I)V
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: return         
        //    StackMapTable: 00 11 FF 00 60 00 07 07 00 02 07 00 83 04 07 00 63 01 01 01 00 01 07 00 68 03 46 07 00 68 43 01 52 07 00 68 03 48 07 00 68 43 07 00 02 47 07 00 68 FF 00 03 00 07 07 00 02 07 00 83 04 07 00 63 01 01 01 00 02 01 01 4D 07 00 68 43 07 00 02 15 42 01 49 01 47 07 00 68 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  83     93     96     100    Ljava/lang/RuntimeException;
        //  90     104    107    111    Ljava/lang/RuntimeException;
        //  111    127    130    134    Ljava/lang/RuntimeException;
        //  124    140    143    147    Ljava/lang/RuntimeException;
        //  134    152    155    159    Ljava/lang/RuntimeException;
        //  159    170    173    177    Ljava/lang/RuntimeException;
        //  199    217    220    224    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0134:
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
    
    public boolean Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final int intValue2 = (int)array[2];
        final long n = AbstractCheck.a ^ longValue;
        final int[] vulcan_p = Vulcan_sS.Vulcan_p();
        int n3 = 0;
        Label_0077: {
            int n2;
            try {
                n2 = (n3 = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - intValue);
                if (vulcan_p == null) {
                    return n3 != 0;
                }
                final int n4 = intValue2;
                if (n2 > n4) {
                    break Label_0077;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final int n4 = intValue2;
                if (n2 <= n4) {
                    return false;
                }
                n3 = 1;
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        return n3 != 0;
        n3 = 0;
        return n3 != 0;
    }
    
    public Vulcan_eR Vulcan_I(final Object[] array) {
        return this.Vulcan_B;
    }
    
    @Override
    public double getBuffer() {
        return this.Vulcan_V;
    }
    
    public String Vulcan_k(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public double Vulcan_q(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public double Vulcan_T(final Object[] array) {
        return this.Vulcan_b;
    }
    
    public double Vulcan_k(final Object[] array) {
        return this.Vulcan_L;
    }
    
    @Override
    public void setVl(final int vulcan_m) {
        this.Vulcan_m = vulcan_m;
    }
    
    @Override
    public void setBuffer(final double vulcan_V) {
        this.Vulcan_V = vulcan_V;
    }
    
    private void lambda$punish$2() {
        Vulcan_ez.INSTANCE.Vulcan_E().Vulcan_B(new Object[] { this, AbstractCheck.a ^ 0x7A4D69423627L ^ 0x1A1780F29EF0L, this.Vulcan_B });
    }
    
    private void lambda$fail$1() {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_z(new Object[] { AbstractCheck.a ^ 0x40BF826618BFL ^ 0x3E3317E7E86DL, this, this.Vulcan_B, "" });
    }
    
    private void lambda$fail$0(final Object o) {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_z(new Object[] { AbstractCheck.a ^ 0x4A343B7F2535L ^ 0x34B8AEFED5E7L, this, this.Vulcan_B, Objects.toString(o) });
    }
    
    public static void Vulcan_y(final int vulcan_u) {
        AbstractCheck.Vulcan_u = vulcan_u;
    }
    
    public static int Vulcan_U() {
        return AbstractCheck.Vulcan_u;
    }
    
    public static int Vulcan_K() {
        final int vulcan_U = Vulcan_U();
        try {
            if (vulcan_U == 0) {
                return 58;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-8219006056950220952L, 8102724349145429748L, MethodHandles.lookup().lookupClass()).a(245254513174607L);
        final int n = 107;
        final long n2 = AbstractCheck.a ^ 0x2DD98467DF4CL;
        Vulcan_y(n);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n2 << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] c2 = new String[9];
        int n3 = 0;
        String s;
        int n4 = (s = "\u0098;\u00f7\b\u0018\u009ek\u0013\u0010¦_e\u00c9\u000f\"\u00c7\u0010J\u008e\u001d²,¯\u0088\u00e5\bN¬X\u0090!\u000ek=8\u00eeµ\u00d9U¥\u00d8\u00e9\u00fc¾6\u0001\u00f4O\f\u0092\b\u00eeH('\u00ef¼k\u00f5ªV\u0002O\u00c2¢Za\u0080¡[\u00d8\u00ce\u009cI'[\u00e0\u0082<\u00c9wz\u0004\u0000\u0006\u0098\u00fe²3¸\u000e\u0018GA+\u00e0\u00ce\u00f0Z\u0087\u00cai\u00e3+O\u00f3|\u00fc¡¾sm\u0098\n~w\bN¬X\u0090!\u000ek=\u0018GA+\u00e0\u00ce\u00f0Z\u0087\u00cai\u00e3+O\u00f3|\u00fc¡¾sm\u0098\n~w").length();
        int n5 = 8;
        int n6 = -1;
    Label_0148:
        while (true) {
            while (true) {
                ++n6;
                final String s2 = s;
                final int beginIndex = n6;
                String s3 = s2.substring(beginIndex, beginIndex + n5);
                int n7 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n7) {
                        default: {
                            c2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                continue Label_0148;
                            }
                            n4 = (s = "¦_e\u00c9\u000f\"\u00c7\u0010J\u008e\u001d²,¯\u0088\u00e5\b\u0098;\u00f7\b\u0018\u009ek\u0013").length();
                            n5 = 16;
                            n6 = -1;
                            break;
                        }
                        case 0: {
                            c2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                break;
                            }
                            break Label_0148;
                        }
                    }
                    ++n6;
                    final String s4 = s;
                    final int beginIndex2 = n6;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n5);
                    n7 = 0;
                }
            }
            break;
        }
        c = c2;
    }
    
    private static RuntimeException b(final RuntimeException ex) {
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
