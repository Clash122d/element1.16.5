// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import com.google.common.collect.AbstractIterator;

class Vulcan_Qp extends AbstractIterator
{
    private Vulcan__u Vulcan_G;
    private static final String Vulcan_X;
    final Vulcan_eU Vulcan_L;
    private static final long a;
    
    Vulcan_Qp(final Vulcan_eU vulcan_L) {
        this.Vulcan_L = vulcan_L;
        this.Vulcan_G = null;
    }
    
    protected Vulcan__u Vulcan_y(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_Qp.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //    27: aload           4
        //    29: ifnull          66
        //    32: ifnonnull       62
        //    35: goto            42
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: aload_0        
        //    43: aload_0        
        //    44: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //    47: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_y:Lme/frep/vulcan/spigot/Vulcan__u;
        //    50: putfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //    53: aload_0        
        //    54: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //    57: areturn        
        //    58: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: aload_0        
        //    63: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //    66: aload_0        
        //    67: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //    70: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_Y:Lme/frep/vulcan/spigot/Vulcan__u;
        //    73: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.equals:(Ljava/lang/Object;)Z
        //    76: aload           4
        //    78: ifnull          114
        //    81: ifeq            103
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload_0        
        //    92: invokevirtual   me/frep/vulcan/spigot/Vulcan_Qp.endOfData:()Ljava/lang/Object;
        //    95: checkcast       Lme/frep/vulcan/spigot/Vulcan__u;
        //    98: areturn        
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload_0        
        //   104: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //   107: iconst_0       
        //   108: anewarray       Ljava/lang/Object;
        //   111: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   114: istore          5
        //   116: aload_0        
        //   117: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //   127: istore          6
        //   129: aload_0        
        //   130: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_m:([Ljava/lang/Object;)I
        //   140: istore          7
        //   142: iload           5
        //   144: aload_0        
        //   145: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   148: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_Y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   158: aload           4
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: iflt            225
        //   166: ifnull          223
        //   169: if_icmpge       200
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: iinc            5, 1
        //   182: lload_2        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: iflt            364
        //   188: aload           4
        //   190: ifnonnull       347
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iload           6
        //   202: aload_0        
        //   203: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   206: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_Y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   209: iconst_0       
        //   210: anewarray       Ljava/lang/Object;
        //   213: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload           4
        //   225: ifnull          309
        //   228: if_icmpge       268
        //   231: goto            238
        //   234: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: aload_0        
        //   239: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   242: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   252: istore          5
        //   254: iinc            6, 1
        //   257: lload_2        
        //   258: lconst_0       
        //   259: lcmp           
        //   260: iflt            364
        //   263: aload           4
        //   265: ifnonnull       347
        //   268: lload_2        
        //   269: lconst_0       
        //   270: lcmp           
        //   271: iflt            344
        //   274: iload           7
        //   276: aload           4
        //   278: ifnull          342
        //   281: goto            288
        //   284: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   287: athrow         
        //   288: aload_0        
        //   289: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   292: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_Y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   295: iconst_0       
        //   296: anewarray       Ljava/lang/Object;
        //   299: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_m:([Ljava/lang/Object;)I
        //   302: goto            309
        //   305: invokestatic    me/frep/vulcan/spigot/Vulcan_Qp.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   308: athrow         
        //   309: if_icmpge       347
        //   312: aload_0        
        //   313: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   316: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   319: iconst_0       
        //   320: anewarray       Ljava/lang/Object;
        //   323: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   326: istore          5
        //   328: aload_0        
        //   329: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_L:Lme/frep/vulcan/spigot/Vulcan_eU;
        //   332: getfield        me/frep/vulcan/spigot/Vulcan_eU.Vulcan_y:Lme/frep/vulcan/spigot/Vulcan__u;
        //   335: iconst_0       
        //   336: anewarray       Ljava/lang/Object;
        //   339: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //   342: istore          6
        //   344: iinc            7, 1
        //   347: aload_0        
        //   348: new             Lme/frep/vulcan/spigot/Vulcan__u;
        //   351: dup            
        //   352: iload           5
        //   354: iload           6
        //   356: iload           7
        //   358: invokespecial   me/frep/vulcan/spigot/Vulcan__u.<init>:(III)V
        //   361: putfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //   364: aload_0        
        //   365: getfield        me/frep/vulcan/spigot/Vulcan_Qp.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__u;
        //   368: areturn        
        //    StackMapTable: 00 1C FF 00 26 00 04 07 00 02 07 00 2A 04 07 00 2C 00 01 07 00 1A 03 4F 07 00 1A 03 43 07 00 35 54 07 00 1A 03 47 07 00 1A 03 4A 01 FF 00 3C 00 07 07 00 02 07 00 2A 04 07 00 2C 01 01 01 00 01 07 00 1A 03 50 07 00 1A 03 52 07 00 1A FF 00 03 00 07 07 00 02 07 00 2A 04 07 00 2C 01 01 01 00 02 01 01 FF 00 01 00 07 07 00 02 07 00 2A 04 07 00 2C 01 01 01 00 03 01 01 07 00 2C 48 07 00 1A 03 1D 4F 07 00 1A 43 01 50 07 00 1A FF 00 03 00 07 07 00 02 07 00 2A 04 07 00 2C 01 01 01 00 02 01 01 60 01 01 02 10
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  32     58     58     62     Ljava/lang/RuntimeException;
        //  66     84     87     91     Ljava/lang/RuntimeException;
        //  81     99     99     103    Ljava/lang/RuntimeException;
        //  142    172    175    179    Ljava/lang/RuntimeException;
        //  169    193    196    200    Ljava/lang/RuntimeException;
        //  179    216    219    223    Ljava/lang/RuntimeException;
        //  223    231    234    238    Ljava/lang/RuntimeException;
        //  254    281    284    288    Ljava/lang/RuntimeException;
        //  268    302    305    309    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0179:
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
    
    protected Object computeNext() {
        return this.Vulcan_y(new Object[] { Vulcan_Qp.a ^ 0x2A9E3669FAE1L ^ 0x22D9B10B133AL });
    }
    
    static {
        a = Vulcan_a.a(-8852439367867731140L, 8716327889260011689L, MethodHandles.lookup().lookupClass()).a(130395502467807L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 83);
        final char[] charArray = "#5n>j\u0018\u0012RJ\u0002<".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0160: {
                if (length > 1) {
                    break Label_0160;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 51;
                        case 1 -> 42;
                        case 2 -> 98;
                        case 3 -> 93;
                        case 4 -> 9;
                        case 5 -> 123;
                        default -> 113;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_X = new String(charArray).intern();
                final String vulcan_X = Vulcan_Qp.Vulcan_X;
                return;
            }
            continue;
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
