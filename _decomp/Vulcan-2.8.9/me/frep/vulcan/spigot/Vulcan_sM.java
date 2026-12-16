// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import com.google.common.collect.AbstractIterator;

class Vulcan_sM extends AbstractIterator
{
    private Vulcan__I Vulcan_G;
    private static final String Vulcan_l;
    final Vulcan_Qt Vulcan_K;
    private static final long a;
    
    Vulcan_sM(final Vulcan_Qt vulcan_K) {
        this.Vulcan_K = vulcan_K;
        this.Vulcan_G = null;
    }
    
    protected Vulcan__I Vulcan_G(final Object[] p0) {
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
        //    12: getstatic       me/frep/vulcan/spigot/Vulcan_sM.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //    27: aload           4
        //    29: ifnull          109
        //    32: ifnonnull       105
        //    35: goto            42
        //    38: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: aload_0        
        //    43: new             Lme/frep/vulcan/spigot/Vulcan__I;
        //    46: dup            
        //    47: aload_0        
        //    48: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //    51: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //    54: iconst_0       
        //    55: anewarray       Ljava/lang/Object;
        //    58: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //    61: aload_0        
        //    62: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //    65: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //    75: aload_0        
        //    76: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //    79: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //    82: iconst_0       
        //    83: anewarray       Ljava/lang/Object;
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_m:([Ljava/lang/Object;)I
        //    89: aconst_null    
        //    90: invokespecial   me/frep/vulcan/spigot/Vulcan__I.<init>:(IIILjava/lang/Object;)V
        //    93: putfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //    96: aload_0        
        //    97: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   100: areturn        
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   109: aload_0        
        //   110: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   113: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_e:Lme/frep/vulcan/spigot/Vulcan__u;
        //   116: invokevirtual   me/frep/vulcan/spigot/Vulcan__I.equals:(Ljava/lang/Object;)Z
        //   119: aload           4
        //   121: ifnull          157
        //   124: ifeq            146
        //   127: goto            134
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: aload_0        
        //   135: invokevirtual   me/frep/vulcan/spigot/Vulcan_sM.endOfData:()Ljava/lang/Object;
        //   138: checkcast       Lme/frep/vulcan/spigot/Vulcan__I;
        //   141: areturn        
        //   142: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: aload_0        
        //   147: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan__I.Vulcan_O:([Ljava/lang/Object;)I
        //   157: istore          5
        //   159: aload_0        
        //   160: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan__I.Vulcan_A:([Ljava/lang/Object;)I
        //   170: istore          6
        //   172: aload_0        
        //   173: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan__I.Vulcan_m:([Ljava/lang/Object;)I
        //   183: istore          7
        //   185: iload           5
        //   187: aload_0        
        //   188: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   191: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_e:Lme/frep/vulcan/spigot/Vulcan__u;
        //   194: iconst_0       
        //   195: anewarray       Ljava/lang/Object;
        //   198: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   201: aload           4
        //   203: lload_2        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: iflt            268
        //   209: ifnull          266
        //   212: if_icmpge       243
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: iinc            5, 1
        //   225: lload_2        
        //   226: lconst_0       
        //   227: lcmp           
        //   228: ifle            417
        //   231: aload           4
        //   233: ifnonnull       390
        //   236: goto            243
        //   239: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   242: athrow         
        //   243: iload           6
        //   245: aload_0        
        //   246: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   249: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_e:Lme/frep/vulcan/spigot/Vulcan__u;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: aload           4
        //   268: ifnull          352
        //   271: if_icmpge       311
        //   274: goto            281
        //   277: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: aload_0        
        //   282: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   285: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //   288: iconst_0       
        //   289: anewarray       Ljava/lang/Object;
        //   292: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   295: istore          5
        //   297: iinc            6, 1
        //   300: lload_2        
        //   301: lconst_0       
        //   302: lcmp           
        //   303: iflt            417
        //   306: aload           4
        //   308: ifnonnull       390
        //   311: lload_2        
        //   312: lconst_0       
        //   313: lcmp           
        //   314: ifle            387
        //   317: iload           7
        //   319: aload           4
        //   321: ifnull          385
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: aload_0        
        //   332: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   335: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_e:Lme/frep/vulcan/spigot/Vulcan__u;
        //   338: iconst_0       
        //   339: anewarray       Ljava/lang/Object;
        //   342: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_m:([Ljava/lang/Object;)I
        //   345: goto            352
        //   348: invokestatic    me/frep/vulcan/spigot/Vulcan_sM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   351: athrow         
        //   352: if_icmpge       390
        //   355: aload_0        
        //   356: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   359: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //   362: iconst_0       
        //   363: anewarray       Ljava/lang/Object;
        //   366: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_O:([Ljava/lang/Object;)I
        //   369: istore          5
        //   371: aload_0        
        //   372: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_K:Lme/frep/vulcan/spigot/Vulcan_Qt;
        //   375: getfield        me/frep/vulcan/spigot/Vulcan_Qt.Vulcan_k:Lme/frep/vulcan/spigot/Vulcan__u;
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/Vulcan__u.Vulcan_A:([Ljava/lang/Object;)I
        //   385: istore          6
        //   387: iinc            7, 1
        //   390: aload_0        
        //   391: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   394: iload           5
        //   396: putfield        me/frep/vulcan/spigot/Vulcan__I.Vulcan__:I
        //   399: aload_0        
        //   400: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   403: iload           6
        //   405: putfield        me/frep/vulcan/spigot/Vulcan__I.Vulcan_d:I
        //   408: aload_0        
        //   409: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   412: iload           7
        //   414: putfield        me/frep/vulcan/spigot/Vulcan__I.Vulcan_N:I
        //   417: aload_0        
        //   418: getfield        me/frep/vulcan/spigot/Vulcan_sM.Vulcan_G:Lme/frep/vulcan/spigot/Vulcan__I;
        //   421: areturn        
        //    StackMapTable: 00 1C FF 00 26 00 04 07 00 02 07 00 29 04 07 00 2B 00 01 07 00 19 03 7A 07 00 19 03 43 07 00 30 54 07 00 19 03 47 07 00 19 03 4A 01 FF 00 3C 00 07 07 00 02 07 00 29 04 07 00 2B 01 01 01 00 01 07 00 19 03 50 07 00 19 03 52 07 00 19 FF 00 03 00 07 07 00 02 07 00 29 04 07 00 2B 01 01 01 00 02 01 01 FF 00 01 00 07 07 00 02 07 00 29 04 07 00 2B 01 01 01 00 03 01 01 07 00 2B 48 07 00 19 03 1D 4F 07 00 19 43 01 50 07 00 19 FF 00 03 00 07 07 00 02 07 00 29 04 07 00 2B 01 01 01 00 02 01 01 60 01 01 02 1A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  32     101    101    105    Ljava/lang/RuntimeException;
        //  109    127    130    134    Ljava/lang/RuntimeException;
        //  124    142    142    146    Ljava/lang/RuntimeException;
        //  185    215    218    222    Ljava/lang/RuntimeException;
        //  212    236    239    243    Ljava/lang/RuntimeException;
        //  222    259    262    266    Ljava/lang/RuntimeException;
        //  266    274    277    281    Ljava/lang/RuntimeException;
        //  297    324    327    331    Ljava/lang/RuntimeException;
        //  311    345    348    352    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0222:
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
        return this.Vulcan_G(new Object[] { Vulcan_sM.a ^ 0x5C11AFF79428L ^ 0x7A6A48E156BBL });
    }
    
    static {
        a = Vulcan_a.a(5935681451055806234L, -6871497187597325704L, MethodHandles.lookup().lookupClass()).a(60302148769685L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 24);
        final char[] charArray = "\u00174-\f\u0012H\u0017fKA\f".toCharArray();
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
                        case 0 -> 76;
                        case 1 -> 96;
                        case 2 -> 106;
                        case 3 -> 36;
                        case 4 -> 58;
                        case 5 -> 96;
                        default -> 63;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_l = new String(charArray).intern();
                final String vulcan_l = Vulcan_sM.Vulcan_l;
                return;
            }
            continue;
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
