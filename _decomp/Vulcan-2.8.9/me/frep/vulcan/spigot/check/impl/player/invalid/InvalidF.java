// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'F', complexType = "Spoofed Y", description = "Impossible Y-axis change.")
public class InvalidF extends AbstractCheck
{
    private static final String b;
    
    public InvalidF(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          73208193498323
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       117
        //    80: ifeq            364
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: aload           13
        //    93: ifnonnull       121
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_i:([Ljava/lang/Object;)Z
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: ifne            364
        //   120: aload_0        
        //   121: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   124: iconst_0       
        //   125: anewarray       Ljava/lang/Object;
        //   128: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   131: iconst_0       
        //   132: anewarray       Ljava/lang/Object;
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   138: dstore          14
        //   140: aload_0        
        //   141: iconst_4       
        //   142: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   145: dup            
        //   146: iconst_0       
        //   147: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   150: aastore        
        //   151: dup            
        //   152: iconst_1       
        //   153: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   156: aastore        
        //   157: dup            
        //   158: iconst_2       
        //   159: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   162: aastore        
        //   163: dup            
        //   164: iconst_3       
        //   165: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   168: aastore        
        //   169: lload           9
        //   171: iconst_2       
        //   172: anewarray       Ljava/lang/Object;
        //   175: dup_x2         
        //   176: dup_x2         
        //   177: pop            
        //   178: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   181: iconst_1       
        //   182: swap           
        //   183: aastore        
        //   184: dup_x1         
        //   185: swap           
        //   186: iconst_0       
        //   187: swap           
        //   188: aastore        
        //   189: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_H:([Ljava/lang/Object;)Z
        //   192: istore          16
        //   194: dload           14
        //   196: invokestatic    java/lang/Math.abs:(D)D
        //   199: ldc2_w          100.0
        //   202: dcmpl          
        //   203: aload           13
        //   205: lload_2        
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            228
        //   211: ifnonnull       226
        //   214: ifle            349
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: iload           16
        //   226: aload           13
        //   228: ifnonnull       290
        //   231: ifne            349
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: aload_0        
        //   242: aload           13
        //   244: lload_2        
        //   245: lconst_0       
        //   246: lcmp           
        //   247: iflt            335
        //   250: ifnonnull       294
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: lload           11
        //   262: iconst_1       
        //   263: anewarray       Ljava/lang/Object;
        //   266: dup_x2         
        //   267: dup_x2         
        //   268: pop            
        //   269: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   272: iconst_0       
        //   273: swap           
        //   274: aastore        
        //   275: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_p:([Ljava/lang/Object;)D
        //   278: aload_0        
        //   279: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_A:D
        //   282: dcmpl          
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: ifle            364
        //   293: aload_0        
        //   294: new             Ljava/lang/StringBuilder;
        //   297: dup            
        //   298: invokespecial   java/lang/StringBuilder.<init>:()V
        //   301: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.b:Ljava/lang/String;
        //   304: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   307: dload           14
        //   309: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   312: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   315: lload           5
        //   317: iconst_2       
        //   318: anewarray       Ljava/lang/Object;
        //   321: dup_x2         
        //   322: dup_x2         
        //   323: pop            
        //   324: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   327: iconst_1       
        //   328: swap           
        //   329: aastore        
        //   330: dup_x1         
        //   331: swap           
        //   332: iconst_0       
        //   333: swap           
        //   334: aastore        
        //   335: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_s:([Ljava/lang/Object;)V
        //   338: lload_2        
        //   339: lconst_0       
        //   340: lcmp           
        //   341: iflt            357
        //   344: aload           13
        //   346: ifnull          364
        //   349: aload_0        
        //   350: iconst_0       
        //   351: anewarray       Ljava/lang/Object;
        //   354: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.Vulcan_f:([Ljava/lang/Object;)V
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: return         
        //    StackMapTable: 00 17 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 62 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     110    113    117    Ljava/lang/RuntimeException;
        //  194    217    220    224    Ljava/lang/RuntimeException;
        //  226    234    237    241    Ljava/lang/RuntimeException;
        //  231    253    256    260    Ljava/lang/RuntimeException;
        //  241    283    286    290    Ljava/lang/RuntimeException;
        //  294    357    360    364    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
        final int n = n2 = (n3 = 77);
        final char[] charArray = "EVM{AF\n".toCharArray();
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
                        case 0 -> 108;
                        case 1 -> 126;
                        case 2 -> 108;
                        case 3 -> 66;
                        case 4 -> 109;
                        case 5 -> 82;
                        default -> 122;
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
