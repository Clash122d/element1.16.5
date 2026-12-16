// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.step;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Step", type = 'A', complexType = "Vanilla", description = "Invalid Step height.")
public class StepA extends AbstractCheck
{
    private static final String b;
    
    public StepA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          73208193498323
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepC.Vulcan_d:()Z
        //    45: istore          11
        //    47: aload_2        
        //    48: lload           7
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    66: iload           11
        //    68: ifne            108
        //    71: ifeq            412
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: iload           11
        //    84: ifne            112
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: iconst_0       
        //    95: anewarray       Ljava/lang/Object;
        //    98: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepA.Vulcan_i:([Ljava/lang/Object;)Z
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: ifne            412
        //   111: aload_0        
        //   112: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   115: iconst_0       
        //   116: anewarray       Ljava/lang/Object;
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   129: dstore          12
        //   131: aload_0        
        //   132: getfield        me/frep/vulcan/spigot/check/impl/movement/step/StepA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   135: iconst_0       
        //   136: anewarray       Ljava/lang/Object;
        //   139: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   149: istore          14
        //   151: aload_0        
        //   152: bipush          14
        //   154: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   157: dup            
        //   158: iconst_0       
        //   159: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   162: aastore        
        //   163: dup            
        //   164: iconst_1       
        //   165: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   168: aastore        
        //   169: dup            
        //   170: iconst_2       
        //   171: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   174: aastore        
        //   175: dup            
        //   176: iconst_3       
        //   177: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   180: aastore        
        //   181: dup            
        //   182: iconst_4       
        //   183: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   186: aastore        
        //   187: dup            
        //   188: iconst_5       
        //   189: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   192: aastore        
        //   193: dup            
        //   194: bipush          6
        //   196: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   199: aastore        
        //   200: dup            
        //   201: bipush          7
        //   203: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   206: aastore        
        //   207: dup            
        //   208: bipush          8
        //   210: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   213: aastore        
        //   214: dup            
        //   215: bipush          9
        //   217: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   220: aastore        
        //   221: dup            
        //   222: bipush          10
        //   224: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   227: aastore        
        //   228: dup            
        //   229: bipush          11
        //   231: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   234: aastore        
        //   235: dup            
        //   236: bipush          12
        //   238: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   241: aastore        
        //   242: dup            
        //   243: bipush          13
        //   245: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   248: aastore        
        //   249: lload           9
        //   251: iconst_2       
        //   252: anewarray       Ljava/lang/Object;
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   261: iconst_1       
        //   262: swap           
        //   263: aastore        
        //   264: dup_x1         
        //   265: swap           
        //   266: iconst_0       
        //   267: swap           
        //   268: aastore        
        //   269: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepA.Vulcan_H:([Ljava/lang/Object;)Z
        //   272: istore          15
        //   274: iload           14
        //   276: iload           11
        //   278: lload_3        
        //   279: lconst_0       
        //   280: lcmp           
        //   281: ifle            312
        //   284: ifne            310
        //   287: ifeq            329
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: dload           12
        //   299: ldc2_w          0.6000000238418579
        //   302: dcmpl          
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   309: athrow         
        //   310: iload           11
        //   312: ifne            326
        //   315: ifle            329
        //   318: goto            325
        //   321: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   324: athrow         
        //   325: iconst_1       
        //   326: goto            330
        //   329: iconst_0       
        //   330: istore          16
        //   332: iload           16
        //   334: lload_3        
        //   335: lconst_0       
        //   336: lcmp           
        //   337: iflt            357
        //   340: iload           11
        //   342: ifne            357
        //   345: ifeq            412
        //   348: goto            355
        //   351: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: iload           15
        //   357: ifne            412
        //   360: aload_0        
        //   361: new             Ljava/lang/StringBuilder;
        //   364: dup            
        //   365: invokespecial   java/lang/StringBuilder.<init>:()V
        //   368: getstatic       me/frep/vulcan/spigot/check/impl/movement/step/StepA.b:Ljava/lang/String;
        //   371: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   374: dload           12
        //   376: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   379: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   382: lload           5
        //   384: iconst_2       
        //   385: anewarray       Ljava/lang/Object;
        //   388: dup_x2         
        //   389: dup_x2         
        //   390: pop            
        //   391: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   394: iconst_1       
        //   395: swap           
        //   396: aastore        
        //   397: dup_x1         
        //   398: swap           
        //   399: iconst_0       
        //   400: swap           
        //   401: aastore        
        //   402: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/step/StepA.Vulcan_s:([Ljava/lang/Object;)V
        //   405: goto            412
        //   408: invokestatic    me/frep/vulcan/spigot/check/impl/movement/step/StepA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: return         
        //    StackMapTable: 00 16 FF 00 4D 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 B4 00 0B 07 00 02 07 00 38 07 00 20 04 04 04 04 01 03 01 01 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 38 07 00 20 04 04 04 04 01 03 01 01 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0C 07 00 02 07 00 38 07 00 20 04 04 04 04 01 03 01 01 01 00 01 07 00 18 03 41 01 72 07 00 18 FF 00 03 00 08 07 00 02 07 00 38 07 00 20 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     87     90     94     Ljava/lang/RuntimeException;
        //  81     101    104    108    Ljava/lang/RuntimeException;
        //  274    290    293    297    Ljava/lang/RuntimeException;
        //  287    303    306    310    Ljava/lang/RuntimeException;
        //  310    318    321    325    Ljava/lang/RuntimeException;
        //  332    348    351    355    Ljava/lang/RuntimeException;
        //  357    405    408    412    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0081:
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 6);
        final char[] charArray = "\u0013\u0004Ln!W ".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 113;
                        case 1 -> 103;
                        case 2 -> 38;
                        case 3 -> 28;
                        case 4 -> 70;
                        case 5 -> 8;
                        default -> 27;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
