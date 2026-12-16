// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Locale;
import java.util.TimeZone;

class Vulcan_f implements Vulcan_t
{
    private final TimeZone Vulcan_R;
    private final boolean Vulcan_y;
    private final Locale Vulcan_Q;
    private final int Vulcan_X;
    private final String Vulcan_a;
    private final String Vulcan_e;
    private static final long a;
    
    Vulcan_f(final TimeZone vulcan_R, final boolean vulcan_y, final Locale vulcan_Q, final int value) {
        final long n = Vulcan_f.a ^ 0x403D075FA532L ^ 0x75033ED245F8L;
        this.Vulcan_R = vulcan_R;
        this.Vulcan_y = vulcan_y;
        this.Vulcan_Q = vulcan_Q;
        this.Vulcan_X = value;
        if (vulcan_y) {
            this.Vulcan_a = Vulcan_sA.Vulcan_l(new Object[] { new Long(n), vulcan_R, new Boolean(false), new Integer(value), vulcan_Q });
            this.Vulcan_e = Vulcan_sA.Vulcan_l(new Object[] { new Long(n), vulcan_R, new Boolean(true), new Integer(value), vulcan_Q });
        }
        else {
            this.Vulcan_a = null;
            this.Vulcan_e = null;
        }
    }
    
    public int Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        int vulcan_X = 0;
        Label_0068: {
            boolean b = false;
            Label_0042: {
                int n;
                try {
                    final int vulcan_y;
                    n = (vulcan_X = (vulcan_y = (this.Vulcan_y ? 1 : 0)));
                    b = vulcan_p;
                    if (longValue < 0L) {
                        break Label_0068;
                    }
                    if (!b) {
                        break Label_0068;
                    }
                    if (n != 0) {
                        break Label_0042;
                    }
                    break Label_0042;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (n != 0) {
                        return Math.max(this.Vulcan_a.length(), this.Vulcan_e.length());
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            int vulcan_y = vulcan_X = this.Vulcan_X;
            try {
                if (!b) {
                    return vulcan_y;
                }
                if (vulcan_X == 0) {
                    return 4;
                }
                return 40;
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        try {
            if (vulcan_X == 0) {
                return 4;
            }
        }
        catch (final RuntimeException ex4) {
            throw a(ex4);
        }
        return 40;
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
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/util/Calendar;
        //    14: astore_2       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: lload           4
        //    29: dup2           
        //    30: ldc2_w          136563719441690
        //    33: lxor           
        //    34: lstore          6
        //    36: pop2           
        //    37: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    40: istore          8
        //    42: aload_0        
        //    43: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_y:Z
        //    46: iload           8
        //    48: ifeq            75
        //    51: ifeq            162
        //    54: goto            61
        //    57: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_0        
        //    62: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_R:Ljava/util/TimeZone;
        //    65: invokevirtual   java/util/TimeZone.useDaylightTime:()Z
        //    68: goto            75
        //    71: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: lload           4
        //    77: lconst_0       
        //    78: lcmp           
        //    79: ifle            110
        //    82: iload           8
        //    84: ifeq            110
        //    87: ifeq            141
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_2        
        //    98: bipush          16
        //   100: invokevirtual   java/util/Calendar.get:(I)I
        //   103: goto            110
        //   106: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: lload           4
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            152
        //   117: ifeq            141
        //   120: aload_3        
        //   121: aload_0        
        //   122: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_e:Ljava/lang/String;
        //   125: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   128: pop            
        //   129: iload           8
        //   131: ifne            389
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aload_3        
        //   142: aload_0        
        //   143: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_a:Ljava/lang/String;
        //   146: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   149: pop            
        //   150: iload           8
        //   152: ifne            389
        //   155: goto            162
        //   158: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload_2        
        //   163: invokevirtual   java/util/Calendar.getTimeZone:()Ljava/util/TimeZone;
        //   166: astore          9
        //   168: aload           9
        //   170: invokevirtual   java/util/TimeZone.useDaylightTime:()Z
        //   173: lload           4
        //   175: lconst_0       
        //   176: lcmp           
        //   177: iflt            208
        //   180: iload           8
        //   182: ifeq            208
        //   185: ifeq            306
        //   188: goto            195
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: aload_2        
        //   196: bipush          16
        //   198: invokevirtual   java/util/Calendar.get:(I)I
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: lload           4
        //   210: lconst_0       
        //   211: lcmp           
        //   212: ifle            296
        //   215: ifeq            306
        //   218: aload_3        
        //   219: lload           6
        //   221: aload           9
        //   223: iconst_1       
        //   224: aload_0        
        //   225: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_X:I
        //   228: aload_0        
        //   229: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_Q:Ljava/util/Locale;
        //   232: iconst_5       
        //   233: anewarray       Ljava/lang/Object;
        //   236: dup_x1         
        //   237: swap           
        //   238: iconst_4       
        //   239: swap           
        //   240: aastore        
        //   241: dup_x1         
        //   242: swap           
        //   243: new             Ljava/lang/Integer;
        //   246: dup_x1         
        //   247: swap           
        //   248: invokespecial   java/lang/Integer.<init>:(I)V
        //   251: iconst_3       
        //   252: swap           
        //   253: aastore        
        //   254: dup_x1         
        //   255: swap           
        //   256: new             Ljava/lang/Boolean;
        //   259: dup_x1         
        //   260: swap           
        //   261: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   264: iconst_2       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x1         
        //   268: swap           
        //   269: iconst_1       
        //   270: swap           
        //   271: aastore        
        //   272: dup_x2         
        //   273: dup_x2         
        //   274: pop            
        //   275: new             Ljava/lang/Long;
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokespecial   java/lang/Long.<init>:(J)V
        //   284: iconst_0       
        //   285: swap           
        //   286: aastore        
        //   287: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/String;
        //   290: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   293: pop            
        //   294: iload           8
        //   296: ifne            389
        //   299: goto            306
        //   302: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   305: athrow         
        //   306: aload_3        
        //   307: lload           6
        //   309: aload           9
        //   311: iconst_0       
        //   312: aload_0        
        //   313: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_X:I
        //   316: aload_0        
        //   317: getfield        ac/vulcan/anticheat/Vulcan_f.Vulcan_Q:Ljava/util/Locale;
        //   320: iconst_5       
        //   321: anewarray       Ljava/lang/Object;
        //   324: dup_x1         
        //   325: swap           
        //   326: iconst_4       
        //   327: swap           
        //   328: aastore        
        //   329: dup_x1         
        //   330: swap           
        //   331: new             Ljava/lang/Integer;
        //   334: dup_x1         
        //   335: swap           
        //   336: invokespecial   java/lang/Integer.<init>:(I)V
        //   339: iconst_3       
        //   340: swap           
        //   341: aastore        
        //   342: dup_x1         
        //   343: swap           
        //   344: new             Ljava/lang/Boolean;
        //   347: dup_x1         
        //   348: swap           
        //   349: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   352: iconst_2       
        //   353: swap           
        //   354: aastore        
        //   355: dup_x1         
        //   356: swap           
        //   357: iconst_1       
        //   358: swap           
        //   359: aastore        
        //   360: dup_x2         
        //   361: dup_x2         
        //   362: pop            
        //   363: new             Ljava/lang/Long;
        //   366: dup_x2         
        //   367: dup_x2         
        //   368: pop            
        //   369: invokespecial   java/lang/Long.<init>:(J)V
        //   372: iconst_0       
        //   373: swap           
        //   374: aastore        
        //   375: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_l:([Ljava/lang/Object;)Ljava/lang/String;
        //   378: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   381: pop            
        //   382: goto            389
        //   385: invokestatic    ac/vulcan/anticheat/Vulcan_f.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  42     54     57     61     Ljava/lang/RuntimeException;
        //  51     68     71     75     Ljava/lang/RuntimeException;
        //  75     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  110    134    137    141    Ljava/lang/RuntimeException;
        //  120    155    158    162    Ljava/lang/RuntimeException;
        //  168    188    191    195    Ljava/lang/RuntimeException;
        //  185    201    204    208    Ljava/lang/RuntimeException;
        //  208    299    302    306    Ljava/lang/RuntimeException;
        //  218    382    385    389    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0296:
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
        a = Vulcan_a.a(8086401477003898048L, 4126787938220537746L, null).a(234281424910851L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
