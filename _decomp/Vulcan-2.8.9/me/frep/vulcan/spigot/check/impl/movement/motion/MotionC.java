// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.motion;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Motion", type = 'C', complexType = "Jump", description = "Invalid jump motion.")
public class MotionC extends AbstractCheck
{
    private static final String b;
    
    public MotionC(final Vulcan_eR vulcan_eR) {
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
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionH.Vulcan_a:()[Ljava/lang/String;
        //    52: astore          13
        //    54: aload_2        
        //    55: lload           7
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    73: ifeq            490
        //    76: aload_0        
        //    77: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    80: iconst_0       
        //    81: anewarray       Ljava/lang/Object;
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //    94: invokestatic    java/lang/Math.abs:(D)D
        //    97: dstore          14
        //    99: dload           14
        //   101: ldc2_w          0.41999998688697815
        //   104: dsub           
        //   105: invokestatic    java/lang/Math.abs:(D)D
        //   108: dstore          16
        //   110: aload_0        
        //   111: bipush          14
        //   113: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   116: dup            
        //   117: iconst_0       
        //   118: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   121: aastore        
        //   122: dup            
        //   123: iconst_1       
        //   124: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   127: aastore        
        //   128: dup            
        //   129: iconst_2       
        //   130: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   133: aastore        
        //   134: dup            
        //   135: iconst_3       
        //   136: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   139: aastore        
        //   140: dup            
        //   141: iconst_4       
        //   142: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   145: aastore        
        //   146: dup            
        //   147: iconst_5       
        //   148: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   151: aastore        
        //   152: dup            
        //   153: bipush          6
        //   155: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   158: aastore        
        //   159: dup            
        //   160: bipush          7
        //   162: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   165: aastore        
        //   166: dup            
        //   167: bipush          8
        //   169: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   172: aastore        
        //   173: dup            
        //   174: bipush          9
        //   176: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   179: aastore        
        //   180: dup            
        //   181: bipush          10
        //   183: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   186: aastore        
        //   187: dup            
        //   188: bipush          11
        //   190: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   193: aastore        
        //   194: dup            
        //   195: bipush          12
        //   197: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   200: aastore        
        //   201: dup            
        //   202: bipush          13
        //   204: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   207: aastore        
        //   208: lload           9
        //   210: iconst_2       
        //   211: anewarray       Ljava/lang/Object;
        //   214: dup_x2         
        //   215: dup_x2         
        //   216: pop            
        //   217: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   220: iconst_1       
        //   221: swap           
        //   222: aastore        
        //   223: dup_x1         
        //   224: swap           
        //   225: iconst_0       
        //   226: swap           
        //   227: aastore        
        //   228: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_H:([Ljava/lang/Object;)Z
        //   231: istore          18
        //   233: dload           16
        //   235: ldc2_w          1.0E-5
        //   238: dcmpg          
        //   239: aload           13
        //   241: lload_3        
        //   242: lconst_0       
        //   243: lcmp           
        //   244: iflt            273
        //   247: ifnonnull       271
        //   250: ifge            324
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: dload           16
        //   262: dconst_0       
        //   263: dcmpl          
        //   264: goto            271
        //   267: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   270: athrow         
        //   271: aload           13
        //   273: lload_3        
        //   274: lconst_0       
        //   275: lcmp           
        //   276: iflt            307
        //   279: ifnonnull       305
        //   282: ifle            324
        //   285: goto            292
        //   288: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: dload           14
        //   294: ldc2_w          0.1
        //   297: dcmpl          
        //   298: goto            305
        //   301: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   304: athrow         
        //   305: aload           13
        //   307: ifnonnull       321
        //   310: ifle            324
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: iconst_1       
        //   321: goto            325
        //   324: iconst_0       
        //   325: istore          19
        //   327: iload           19
        //   329: aload           13
        //   331: lload_3        
        //   332: lconst_0       
        //   333: lcmp           
        //   334: ifle            354
        //   337: ifnonnull       352
        //   340: ifeq            475
        //   343: goto            350
        //   346: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   349: athrow         
        //   350: iload           18
        //   352: aload           13
        //   354: ifnonnull       416
        //   357: ifne            475
        //   360: goto            367
        //   363: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   366: athrow         
        //   367: aload_0        
        //   368: aload           13
        //   370: lload_3        
        //   371: lconst_0       
        //   372: lcmp           
        //   373: iflt            461
        //   376: ifnonnull       420
        //   379: goto            386
        //   382: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   385: athrow         
        //   386: lload           11
        //   388: iconst_1       
        //   389: anewarray       Ljava/lang/Object;
        //   392: dup_x2         
        //   393: dup_x2         
        //   394: pop            
        //   395: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   398: iconst_0       
        //   399: swap           
        //   400: aastore        
        //   401: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_p:([Ljava/lang/Object;)D
        //   404: aload_0        
        //   405: getfield        me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_A:D
        //   408: dcmpl          
        //   409: goto            416
        //   412: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   415: athrow         
        //   416: ifle            490
        //   419: aload_0        
        //   420: new             Ljava/lang/StringBuilder;
        //   423: dup            
        //   424: invokespecial   java/lang/StringBuilder.<init>:()V
        //   427: getstatic       me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.b:Ljava/lang/String;
        //   430: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   433: dload           14
        //   435: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   438: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   441: lload           5
        //   443: iconst_2       
        //   444: anewarray       Ljava/lang/Object;
        //   447: dup_x2         
        //   448: dup_x2         
        //   449: pop            
        //   450: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   453: iconst_1       
        //   454: swap           
        //   455: aastore        
        //   456: dup_x1         
        //   457: swap           
        //   458: iconst_0       
        //   459: swap           
        //   460: aastore        
        //   461: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_s:([Ljava/lang/Object;)V
        //   464: lload_3        
        //   465: lconst_0       
        //   466: lcmp           
        //   467: ifle            483
        //   470: aload           13
        //   472: ifnull          490
        //   475: aload_0        
        //   476: iconst_0       
        //   477: anewarray       Ljava/lang/Object;
        //   480: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.Vulcan_f:([Ljava/lang/Object;)V
        //   483: goto            490
        //   486: invokestatic    me/frep/vulcan/spigot/check/impl/movement/motion/MotionC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   489: athrow         
        //   490: return         
        //    StackMapTable: 00 1F FF 01 00 00 0C 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 00 01 07 00 18 03 46 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 00 02 01 07 00 86 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0C 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 00 02 01 07 00 86 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0D 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 01 00 02 01 07 00 86 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0D 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 03 03 01 01 00 02 07 00 02 07 00 84 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 84 07 00 20 04 04 04 04 04 07 00 86 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  233    253    256    260    Ljava/lang/RuntimeException;
        //  250    264    267    271    Ljava/lang/RuntimeException;
        //  271    285    288    292    Ljava/lang/RuntimeException;
        //  282    298    301    305    Ljava/lang/RuntimeException;
        //  305    313    316    320    Ljava/lang/RuntimeException;
        //  327    343    346    350    Ljava/lang/RuntimeException;
        //  352    360    363    367    Ljava/lang/RuntimeException;
        //  357    379    382    386    Ljava/lang/RuntimeException;
        //  367    409    412    416    Ljava/lang/RuntimeException;
        //  420    483    486    490    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0367:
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
        final int n = n2 = (n3 = 8);
        final char[] charArray = "X+),8,z".toCharArray();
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
                        case 0 -> 52;
                        case 1 -> 70;
                        case 2 -> 77;
                        case 3 -> 80;
                        case 4 -> 81;
                        case 5 -> 125;
                        default -> 79;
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
