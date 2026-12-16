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
import org.bukkit.scheduler.BukkitTask;

public class Vulcan___ implements Runnable
{
    private int Vulcan_L;
    private static BukkitTask Vulcan_Q;
    static final boolean Vulcan_b;
    private static String Vulcan_Z;
    private static final long a;
    private static final String[] b;
    
    public void Vulcan_o(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: iload_2        
        //    23: i2l            
        //    24: bipush          32
        //    26: lshl           
        //    27: lload_3        
        //    28: bipush          32
        //    30: lshl           
        //    31: bipush          32
        //    33: lushr          
        //    34: lor            
        //    35: getstatic       me/frep/vulcan/spigot/Vulcan___.a:J
        //    38: lxor           
        //    39: lstore          5
        //    41: invokestatic    me/frep/vulcan/spigot/Vulcan___.Vulcan_l:()Ljava/lang/String;
        //    44: astore          7
        //    46: aload           7
        //    48: ifnull          132
        //    51: getstatic       me/frep/vulcan/spigot/Vulcan___.Vulcan_b:Z
        //    54: ifne            112
        //    57: goto            64
        //    60: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: lload_3        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: iflt            132
        //    70: getstatic       me/frep/vulcan/spigot/Vulcan___.Vulcan_Q:Lorg/bukkit/scheduler/BukkitTask;
        //    73: aload           7
        //    75: ifnull          129
        //    78: goto            85
        //    81: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: ifnull          112
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: new             Ljava/lang/AssertionError;
        //    98: dup            
        //    99: getstatic       me/frep/vulcan/spigot/Vulcan___.b:[Ljava/lang/String;
        //   102: iconst_2       
        //   103: aaload         
        //   104: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   107: athrow         
        //   108: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   111: athrow         
        //   112: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   115: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   118: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   121: aload_0        
        //   122: lconst_0       
        //   123: lconst_1       
        //   124: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskTimerAsynchronously:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;JJ)Lorg/bukkit/scheduler/BukkitTask;
        //   129: putstatic       me/frep/vulcan/spigot/Vulcan___.Vulcan_Q:Lorg/bukkit/scheduler/BukkitTask;
        //   132: lload_3        
        //   133: lconst_0       
        //   134: lcmp           
        //   135: ifle            149
        //   138: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   141: ifne            156
        //   144: ldc             "NFWlkb"
        //   146: invokestatic    me/frep/vulcan/spigot/Vulcan___.Vulcan_b:(Ljava/lang/String;)V
        //   149: goto            156
        //   152: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   155: athrow         
        //   156: return         
        //    StackMapTable: 00 0D FF 00 3C 00 06 07 00 02 07 00 31 01 04 04 07 00 33 00 01 07 00 1B 03 50 07 00 1B 43 07 00 3A 45 07 00 1B 03 4C 07 00 1B 03 50 07 00 3A 02 10 42 07 00 1B 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  46     57     60     64     Ljava/lang/RuntimeException;
        //  51     78     81     85     Ljava/lang/RuntimeException;
        //  64     88     91     95     Ljava/lang/RuntimeException;
        //  85     108    108    112    Ljava/lang/RuntimeException;
        //  132    149    152    156    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0064:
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
    
    public void Vulcan_g(final Object[] array) {
        final long n = Vulcan___.a ^ (long)array[0];
        final String vulcan_l = Vulcan_l();
        BukkitTask vulcan_Q = null;
        Label_0045: {
            Label_0042: {
                try {
                    vulcan_Q = Vulcan___.Vulcan_Q;
                    if (vulcan_l == null) {
                        break Label_0045;
                    }
                    if (vulcan_Q != null) {
                        break Label_0042;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                return;
            }
            final BukkitTask vulcan_Q2 = Vulcan___.Vulcan_Q;
        }
        vulcan_Q.cancel();
        Vulcan___.Vulcan_Q = null;
    }
    
    @Override
    public void run() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          59168171551378
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          127430230794069
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          110697501475858
        //    19: lxor           
        //    20: lstore          5
        //    22: dup2           
        //    23: ldc2_w          78655119421110
        //    26: lxor           
        //    27: lstore          7
        //    29: pop2           
        //    30: invokestatic    me/frep/vulcan/spigot/Vulcan___.Vulcan_l:()Ljava/lang/String;
        //    33: aload_0        
        //    34: dup            
        //    35: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //    38: iconst_1       
        //    39: iadd           
        //    40: putfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //    43: astore          9
        //    45: aload_0        
        //    46: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //    49: iconst_5       
        //    50: irem           
        //    51: aload           9
        //    53: ifnull          276
        //    56: ifne            273
        //    59: goto            66
        //    62: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    65: athrow         
        //    66: iconst_0       
        //    67: anewarray       Ljava/lang/Object;
        //    70: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_G:([Ljava/lang/Object;)Z
        //    73: ifeq            187
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_w:([Ljava/lang/Object;)Ljava/util/Collection;
        //    96: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   101: astore          11
        //   103: aload           11
        //   105: invokeinterface java/util/Iterator.hasNext:()Z
        //   110: ifeq            182
        //   113: aload           11
        //   115: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   120: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //   123: astore          12
        //   125: aload           12
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   134: lload           7
        //   136: iconst_1       
        //   137: anewarray       Ljava/lang/Object;
        //   140: dup_x2         
        //   141: dup_x2         
        //   142: pop            
        //   143: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   146: iconst_0       
        //   147: swap           
        //   148: aastore        
        //   149: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_h:([Ljava/lang/Object;)V
        //   152: aload           9
        //   154: ifnull          273
        //   157: aload           9
        //   159: ifnonnull       103
        //   162: goto            169
        //   165: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   168: athrow         
        //   169: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   172: istore          10
        //   174: iinc            10, 1
        //   177: iload           10
        //   179: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   182: aload           9
        //   184: ifnonnull       273
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   190: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_J:()Lme/frep/vulcan/spigot/Vulcan_Y;
        //   193: iconst_0       
        //   194: anewarray       Ljava/lang/Object;
        //   197: invokevirtual   me/frep/vulcan/spigot/Vulcan_Y.Vulcan_w:([Ljava/lang/Object;)Ljava/util/Collection;
        //   200: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   205: astore          11
        //   207: aload           11
        //   209: invokeinterface java/util/Iterator.hasNext:()Z
        //   214: ifeq            273
        //   217: aload           11
        //   219: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   224: checkcast       Lme/frep/vulcan/spigot/Vulcan_eR;
        //   227: astore          12
        //   229: aload           12
        //   231: iconst_0       
        //   232: anewarray       Ljava/lang/Object;
        //   235: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_l:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QY;
        //   238: lload           5
        //   240: iconst_1       
        //   241: anewarray       Ljava/lang/Object;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokevirtual   me/frep/vulcan/spigot/Vulcan_QY.Vulcan_d:([Ljava/lang/Object;)V
        //   256: aload           9
        //   258: ifnull          341
        //   261: aload           9
        //   263: ifnonnull       207
        //   266: goto            273
        //   269: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   272: athrow         
        //   273: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_iL:Z
        //   276: aload           9
        //   278: ifnull          344
        //   281: ifeq            341
        //   284: goto            291
        //   287: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   290: athrow         
        //   291: aload_0        
        //   292: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //   295: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qe:I
        //   298: irem           
        //   299: aload           9
        //   301: ifnull          344
        //   304: goto            311
        //   307: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   310: athrow         
        //   311: ifne            341
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qg:Ljava/util/List;
        //   324: invokedynamic   BootstrapMethod #0, accept:()Ljava/util/function/Consumer;
        //   329: invokeinterface java/util/List.forEach:(Ljava/util/function/Consumer;)V
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_Mg:Z
        //   344: aload           9
        //   346: ifnull          407
        //   349: ifeq            403
        //   352: goto            359
        //   355: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   358: athrow         
        //   359: aload_0        
        //   360: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //   363: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_rP:I
        //   366: irem           
        //   367: aload           9
        //   369: ifnull          407
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: ifne            403
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: iconst_0       
        //   390: anewarray       Ljava/lang/Object;
        //   393: invokestatic    me/frep/vulcan/spigot/Vulcan_Qn.Vulcan_M:([Ljava/lang/Object;)V
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: aload_0        
        //   404: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //   407: aload           9
        //   409: ifnull          542
        //   412: sipush          4000
        //   415: if_icmple       539
        //   418: goto            425
        //   421: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   424: athrow         
        //   425: aload_0        
        //   426: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //   429: sipush          500
        //   432: irem           
        //   433: aload           9
        //   435: ifnull          542
        //   438: goto            445
        //   441: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   444: athrow         
        //   445: ifne            539
        //   448: goto            455
        //   451: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   454: athrow         
        //   455: lload_3        
        //   456: iconst_1       
        //   457: anewarray       Ljava/lang/Object;
        //   460: dup_x2         
        //   461: dup_x2         
        //   462: pop            
        //   463: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   466: iconst_0       
        //   467: swap           
        //   468: aastore        
        //   469: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)D
        //   472: dconst_1       
        //   473: dcmpg          
        //   474: aload           9
        //   476: ifnull          542
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: ifge            539
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_M5:Z
        //   499: aload           9
        //   501: ifnull          542
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: ifeq            539
        //   514: goto            521
        //   517: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   524: getstatic       me/frep/vulcan/spigot/Vulcan___.b:[Ljava/lang/String;
        //   527: iconst_1       
        //   528: aaload         
        //   529: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(Ljava/lang/String;)V
        //   532: goto            539
        //   535: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_j:Z
        //   542: aload           9
        //   544: ifnull          572
        //   547: ifeq            589
        //   550: goto            557
        //   553: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   556: athrow         
        //   557: aload_0        
        //   558: getfield        me/frep/vulcan/spigot/Vulcan___.Vulcan_L:I
        //   561: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_ro:I
        //   564: irem           
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: ifne            589
        //   575: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   578: iconst_0       
        //   579: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_d:(I)V
        //   582: goto            589
        //   585: invokestatic    me/frep/vulcan/spigot/Vulcan___.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: return         
        //    StackMapTable: 00 36 FF 00 3E 00 06 07 00 02 04 04 04 04 07 00 33 00 01 07 00 1B 03 4C 07 00 1B 03 FD 00 13 00 07 00 88 FF 00 3D 00 09 07 00 02 04 04 04 04 07 00 33 00 07 00 88 07 00 92 00 01 07 00 1B 03 FA 00 0C F9 00 04 FD 00 13 00 07 00 88 FF 00 3D 00 09 07 00 02 04 04 04 04 07 00 33 00 07 00 88 07 00 92 00 01 07 00 1B F8 00 03 42 01 4A 07 00 1B 03 4F 07 00 1B 43 01 45 07 00 1B 03 4F 07 00 1B 03 42 01 4A 07 00 1B 03 4F 07 00 1B 43 01 45 07 00 1B 03 49 07 00 1B 03 43 01 4D 07 00 1B 03 4F 07 00 1B 43 01 45 07 00 1B 03 5A 07 00 1B 43 01 45 07 00 1B 03 4A 07 00 1B 43 01 45 07 00 1B 03 4D 07 00 1B 03 42 01 4A 07 00 1B 03 4A 07 00 1B 43 01 4C 07 00 1B 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  45     59     62     66     Ljava/lang/RuntimeException;
        //  56     76     79     83     Ljava/lang/RuntimeException;
        //  125    162    165    169    Ljava/lang/RuntimeException;
        //  229    266    269    273    Ljava/lang/RuntimeException;
        //  276    284    287    291    Ljava/lang/RuntimeException;
        //  281    304    307    311    Ljava/lang/RuntimeException;
        //  291    314    317    321    Ljava/lang/RuntimeException;
        //  311    334    337    341    Ljava/lang/RuntimeException;
        //  344    352    355    359    Ljava/lang/RuntimeException;
        //  349    372    375    379    Ljava/lang/RuntimeException;
        //  359    382    385    389    Ljava/lang/RuntimeException;
        //  379    396    399    403    Ljava/lang/RuntimeException;
        //  407    418    421    425    Ljava/lang/RuntimeException;
        //  412    438    441    445    Ljava/lang/RuntimeException;
        //  425    448    451    455    Ljava/lang/RuntimeException;
        //  445    479    482    486    Ljava/lang/RuntimeException;
        //  455    489    492    496    Ljava/lang/RuntimeException;
        //  486    504    507    511    Ljava/lang/RuntimeException;
        //  496    514    517    521    Ljava/lang/RuntimeException;
        //  511    532    535    539    Ljava/lang/RuntimeException;
        //  542    550    553    557    Ljava/lang/RuntimeException;
        //  547    565    568    572    Ljava/lang/RuntimeException;
        //  572    582    585    589    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0291:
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
    
    public int Vulcan_b(final Object[] array) {
        return this.Vulcan_L;
    }
    
    private static void lambda$run$0(final String s) {
        Vulcan_sT.Vulcan_f(s.replaceAll(Vulcan___.b[0], Integer.toString(Vulcan_ef.Vulcan_O(new Object[0]))));
    }
    
    static {
        a = Vulcan_a.a(7123730922381734974L, -834754224355004258L, MethodHandles.lookup().lookupClass()).a(258385620778069L);
        final String s = "z6YOCc";
        final long n = Vulcan___.a ^ 0x557158415F46L;
        Vulcan_b(s);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[3];
        int n2 = 0;
        final String s2;
        final int length = (s2 = "\u0082\u0088\u000e\u009eQs=R\u00c8\u00cbN¿\u00c8\u0017\u0010J\u00c0KJ\u0011:%2&\u00f2\u00ec\u0099.\u0012ole\u00d1\u00c7\u00eb\u0090\u00e4\u0081\u00ef\u00d2\u0014\u0015+L\u00c8nM\u00dd`\u001f\u0094\u00c2A\u00ce\u008f¥C\u00f1C\u0081(\u00d6\n\u00e0»\u00e6n¾\u0086\u00f9\u00d9\u00e2\u00e6n\u0001\u00e5\u00da\u00f6\u00ddMW\u0006\u001a)\u009b\u0002\u0097tx\u0085\u00df\u00ca²\t©R)\u00daJX&\u0013l\u00c1:~°\u00fa¯\u00e47<X\u000e\u00dfO\u00c04&\u00dfx$ \\&\u00c6\u0003\u00f4\u001c>\u0090\u0007!\u00c2´\u00ddxº\u00173q*]\u00f1\u00f7°q\u00c6?\u00c0´ao\u0001\u00c7\u0001.\u00dbK\u0004|\u00f8w\u009e\u00dcOy\u0081h\u00ef²V-T8_\u00d4\u0016°B\u0017\u00ff¤\u00ca\u00d46\u0089\u00f1©\u00d7º&\u0094\u00ffb\u00f4\u0092\u00df\u00944·\u008a:G\u00d0\u00e0\u00cee\u0082(\u0081\u008aE\u0011·=\u0019£\"G\t©~\u00f0a\u0091½\u00eb¶\u00dcHu\u0019\u0091\u0016\u0083y\u00e51¦\u0089\u0013x3Gp\u0013\u00d2v\u00cf").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s3 = s2;
            final int beginIndex = index;
            b2[n2++] = a(instance.doFinal(s3.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s2.charAt(index);
        }
        b = b2;
        boolean vulcan_b = false;
        Label_0253: {
            try {
                if (!Vulcan___.class.desiredAssertionStatus()) {
                    vulcan_b = true;
                    break Label_0253;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_b = false;
        }
        Vulcan_b = vulcan_b;
    }
    
    public static void Vulcan_b(final String vulcan_Z) {
        Vulcan___.Vulcan_Z = vulcan_Z;
    }
    
    public static String Vulcan_l() {
        return Vulcan___.Vulcan_Z;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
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
