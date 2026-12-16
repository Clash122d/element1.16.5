// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'B', complexType = "Modulo", description = "Invalid yaw change.")
public class AimB extends AbstractCheck
{
    private static final String b;
    
    public AimB(final Vulcan_eR vulcan_eR) {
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          22394429842471
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          127598532482992
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
        //    46: istore          11
        //    48: aload           4
        //    50: lload           7
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    68: iload           11
        //    70: ifeq            110
        //    73: ifeq            375
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload_0        
        //    84: iload           11
        //    86: ifeq            122
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_j:([Ljava/lang/Object;)I
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_3       
        //   111: if_icmpge       375
        //   114: aload_0        
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   139: fstore          12
        //   141: fload           12
        //   143: fconst_0       
        //   144: fcmpl          
        //   145: iload           11
        //   147: lload_2        
        //   148: lconst_0       
        //   149: lcmp           
        //   150: ifle            184
        //   153: ifeq            182
        //   156: ifle            232
        //   159: goto            166
        //   162: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   165: athrow         
        //   166: fload           12
        //   168: f2d            
        //   169: ldc2_w          0.25
        //   172: drem           
        //   173: dconst_0       
        //   174: dcmpl          
        //   175: goto            182
        //   178: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: iload           11
        //   184: ifeq            229
        //   187: ifeq            228
        //   190: goto            197
        //   193: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   196: athrow         
        //   197: fload           12
        //   199: f2d            
        //   200: ldc2_w          0.1
        //   203: drem           
        //   204: dconst_0       
        //   205: dcmpl          
        //   206: iload           11
        //   208: ifeq            229
        //   211: goto            218
        //   214: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   217: athrow         
        //   218: ifne            232
        //   221: goto            228
        //   224: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   227: athrow         
        //   228: iconst_1       
        //   229: goto            233
        //   232: iconst_0       
        //   233: istore          13
        //   235: iload           13
        //   237: iload           11
        //   239: ifeq            301
        //   242: ifeq            360
        //   245: goto            252
        //   248: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: aload_0        
        //   253: lload_2        
        //   254: lconst_0       
        //   255: lcmp           
        //   256: iflt            305
        //   259: iload           11
        //   261: ifeq            305
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: lload           9
        //   273: iconst_1       
        //   274: anewarray       Ljava/lang/Object;
        //   277: dup_x2         
        //   278: dup_x2         
        //   279: pop            
        //   280: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   283: iconst_0       
        //   284: swap           
        //   285: aastore        
        //   286: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_p:([Ljava/lang/Object;)D
        //   289: aload_0        
        //   290: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_A:D
        //   293: dcmpl          
        //   294: goto            301
        //   297: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: ifle            375
        //   304: aload_0        
        //   305: new             Ljava/lang/StringBuilder;
        //   308: dup            
        //   309: invokespecial   java/lang/StringBuilder.<init>:()V
        //   312: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimB.b:Ljava/lang/String;
        //   315: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   318: fload           12
        //   320: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   323: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   326: lload           5
        //   328: iconst_2       
        //   329: anewarray       Ljava/lang/Object;
        //   332: dup_x2         
        //   333: dup_x2         
        //   334: pop            
        //   335: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   338: iconst_1       
        //   339: swap           
        //   340: aastore        
        //   341: dup_x1         
        //   342: swap           
        //   343: iconst_0       
        //   344: swap           
        //   345: aastore        
        //   346: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_s:([Ljava/lang/Object;)V
        //   349: lload_2        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: ifle            368
        //   355: iload           11
        //   357: ifne            375
        //   360: aload_0        
        //   361: iconst_0       
        //   362: anewarray       Ljava/lang/Object;
        //   365: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimB.Vulcan_f:([Ljava/lang/Object;)V
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: return         
        //    StackMapTable: 00 21 FF 00 4F 00 08 07 00 02 07 00 38 04 07 00 20 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 47 07 00 18 43 07 00 02 FF 00 27 00 09 07 00 02 07 00 38 04 07 00 20 04 04 04 01 02 00 01 07 00 18 03 4B 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 38 04 07 00 20 04 04 04 01 02 00 02 01 01 48 07 00 18 03 50 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 0E 00 0A 07 00 02 07 00 38 04 07 00 20 04 04 04 01 02 01 00 01 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 36 07 42 07 00 18 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     76     79     83     Ljava/lang/RuntimeException;
        //  73     89     92     96     Ljava/lang/RuntimeException;
        //  83     103    106    110    Ljava/lang/RuntimeException;
        //  110    115    118    122    Ljava/lang/RuntimeException;
        //  141    159    162    166    Ljava/lang/RuntimeException;
        //  156    175    178    182    Ljava/lang/RuntimeException;
        //  182    190    193    197    Ljava/lang/RuntimeException;
        //  187    211    214    218    Ljava/lang/RuntimeException;
        //  197    221    224    228    Ljava/lang/RuntimeException;
        //  235    245    248    252    Ljava/lang/RuntimeException;
        //  242    264    267    271    Ljava/lang/RuntimeException;
        //  252    294    297    301    Ljava/lang/RuntimeException;
        //  305    368    371    375    Ljava/lang/RuntimeException;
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 74);
        final char[] charArray = "t8Tx\fa}g`".toCharArray();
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
                        case 0 -> 90;
                        case 1 -> 23;
                        case 2 -> 114;
                        case 3 -> 70;
                        case 4 -> 39;
                        case 5 -> 114;
                        default -> 86;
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
