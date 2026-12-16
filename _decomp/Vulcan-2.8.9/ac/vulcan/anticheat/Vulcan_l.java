// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

class Vulcan_l implements Vulcan_t
{
    static final Vulcan_l Vulcan_M;
    static final Vulcan_l Vulcan_O;
    final boolean Vulcan_h;
    
    Vulcan_l(final boolean vulcan_h) {
        this.Vulcan_h = vulcan_h;
    }
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 5;
    }
    
    public void Vulcan_T(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/StringBuffer;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/util/Calendar;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    30: aload           5
        //    32: bipush          15
        //    34: invokevirtual   java/util/Calendar.get:(I)I
        //    37: aload           5
        //    39: bipush          16
        //    41: invokevirtual   java/util/Calendar.get:(I)I
        //    44: iadd           
        //    45: istore          7
        //    47: istore          6
        //    49: iload           7
        //    51: lload_3        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: iflt            93
        //    57: iload           6
        //    59: ifeq            89
        //    62: ifge            102
        //    65: goto            72
        //    68: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_2        
        //    73: bipush          45
        //    75: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //    78: pop            
        //    79: iload           7
        //    81: ineg           
        //    82: goto            89
        //    85: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: istore          7
        //    91: iload           6
        //    93: lload_3        
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifle            121
        //    99: ifne            116
        //   102: aload_2        
        //   103: bipush          43
        //   105: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   108: pop            
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: iload           7
        //   118: ldc             3600000
        //   120: idiv           
        //   121: istore          8
        //   123: aload_2        
        //   124: iload           8
        //   126: bipush          10
        //   128: idiv           
        //   129: bipush          48
        //   131: iadd           
        //   132: i2c            
        //   133: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   136: pop            
        //   137: aload_2        
        //   138: iload           8
        //   140: bipush          10
        //   142: irem           
        //   143: bipush          48
        //   145: iadd           
        //   146: i2c            
        //   147: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   150: pop            
        //   151: aload_0        
        //   152: getfield        ac/vulcan/anticheat/Vulcan_l.Vulcan_h:Z
        //   155: iload           6
        //   157: ifeq            195
        //   160: ifeq            184
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: aload_2        
        //   171: bipush          58
        //   173: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   176: pop            
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iload           7
        //   186: ldc             60000
        //   188: idiv           
        //   189: bipush          60
        //   191: iload           8
        //   193: imul           
        //   194: isub           
        //   195: istore          9
        //   197: aload_2        
        //   198: iload           9
        //   200: bipush          10
        //   202: idiv           
        //   203: bipush          48
        //   205: iadd           
        //   206: i2c            
        //   207: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   210: pop            
        //   211: aload_2        
        //   212: iload           9
        //   214: bipush          10
        //   216: irem           
        //   217: bipush          48
        //   219: iadd           
        //   220: i2c            
        //   221: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   224: pop            
        //   225: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   228: lload_3        
        //   229: lconst_0       
        //   230: lcmp           
        //   231: ifle            239
        //   234: ifne            261
        //   237: iload           6
        //   239: ifeq            257
        //   242: goto            249
        //   245: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   248: athrow         
        //   249: iconst_0       
        //   250: goto            258
        //   253: invokestatic    ac/vulcan/anticheat/Vulcan_l.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: iconst_1       
        //   258: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_d:(Z)V
        //   261: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  49     65     68     72     Ljava/lang/RuntimeException;
        //  62     82     85     89     Ljava/lang/RuntimeException;
        //  91     109    112    116    Ljava/lang/RuntimeException;
        //  123    163    166    170    Ljava/lang/RuntimeException;
        //  160    177    180    184    Ljava/lang/RuntimeException;
        //  197    242    245    249    Ljava/lang/RuntimeException;
        //  237    253    253    257    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0239:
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
        Vulcan_M = new Vulcan_l(true);
        Vulcan_O = new Vulcan_l(false);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
