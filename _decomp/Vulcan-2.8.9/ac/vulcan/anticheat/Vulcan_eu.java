// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Calendar;

class Vulcan_eu implements Vulcan__5
{
    private final int Vulcan_X;
    private final int Vulcan_u;
    private static final long a;
    private static final String b;
    
    Vulcan_eu(final int vulcan_X, final int vulcan_u) {
        final long n = Vulcan_eu.a ^ 0x56B0F39396E9L;
        if (vulcan_u < 3) {
            throw new IllegalArgumentException();
        }
        this.Vulcan_X = vulcan_X;
        this.Vulcan_u = vulcan_u;
    }
    
    public int Vulcan_A(final Object[] array) {
        ((Long)array[0]).longValue();
        return 4;
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D(new Object[] { array[0], new Integer(((Calendar)array[1]).get(this.Vulcan_X)), new Long((long)array[2] ^ 0x4DE23447804BL) });
    }
    
    public final void Vulcan_D(final Object[] p0) {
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
        //    11: checkcast       Ljava/lang/Integer;
        //    14: invokevirtual   java/lang/Integer.intValue:()I
        //    17: istore_2       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Long;
        //    24: invokevirtual   java/lang/Long.longValue:()J
        //    27: lstore          4
        //    29: pop            
        //    30: lload           4
        //    32: dup2           
        //    33: ldc2_w          118403360407081
        //    36: lxor           
        //    37: lstore          6
        //    39: pop2           
        //    40: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    43: istore          12
        //    45: iload_2        
        //    46: bipush          100
        //    48: iload           12
        //    50: ifne            165
        //    53: if_icmpge       154
        //    56: goto            63
        //    59: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    62: athrow         
        //    63: aload_0        
        //    64: getfield        ac/vulcan/anticheat/Vulcan_eu.Vulcan_u:I
        //    67: istore          13
        //    69: iinc            13, -1
        //    72: iload           13
        //    74: iconst_2       
        //    75: if_icmplt       116
        //    78: aload_3        
        //    79: bipush          48
        //    81: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //    84: pop            
        //    85: iload           12
        //    87: lload           4
        //    89: lconst_0       
        //    90: lcmp           
        //    91: ifle            144
        //    94: ifne            142
        //    97: iload           12
        //    99: ifeq            69
        //   102: lload           4
        //   104: lconst_0       
        //   105: lcmp           
        //   106: ifle            85
        //   109: goto            116
        //   112: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   115: athrow         
        //   116: aload_3        
        //   117: iload_2        
        //   118: bipush          10
        //   120: idiv           
        //   121: bipush          48
        //   123: iadd           
        //   124: i2c            
        //   125: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   128: pop            
        //   129: aload_3        
        //   130: iload_2        
        //   131: bipush          10
        //   133: irem           
        //   134: bipush          48
        //   136: iadd           
        //   137: i2c            
        //   138: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   141: pop            
        //   142: iload           12
        //   144: lload           4
        //   146: lconst_0       
        //   147: lcmp           
        //   148: iflt            155
        //   151: ifeq            370
        //   154: iload_2        
        //   155: sipush          1000
        //   158: goto            165
        //   161: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   164: athrow         
        //   165: iload           12
        //   167: ifne            216
        //   170: if_icmpge       195
        //   173: goto            180
        //   176: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   179: athrow         
        //   180: iconst_3       
        //   181: istore          13
        //   183: iload           12
        //   185: lload           4
        //   187: lconst_0       
        //   188: lcmp           
        //   189: iflt            311
        //   192: ifeq            307
        //   195: iload_2        
        //   196: iload           12
        //   198: ifne            220
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   207: athrow         
        //   208: iconst_m1      
        //   209: goto            216
        //   212: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   215: athrow         
        //   216: if_icmple       223
        //   219: iconst_1       
        //   220: goto            224
        //   223: iconst_0       
        //   224: getstatic       ac/vulcan/anticheat/Vulcan_eu.b:Ljava/lang/String;
        //   227: iload_2        
        //   228: i2l            
        //   229: lstore          8
        //   231: astore          10
        //   233: istore          11
        //   235: lload           6
        //   237: iload           11
        //   239: aload           10
        //   241: lload           8
        //   243: iconst_4       
        //   244: anewarray       Ljava/lang/Object;
        //   247: dup_x2         
        //   248: dup_x2         
        //   249: pop            
        //   250: new             Ljava/lang/Long;
        //   253: dup_x2         
        //   254: dup_x2         
        //   255: pop            
        //   256: invokespecial   java/lang/Long.<init>:(J)V
        //   259: iconst_3       
        //   260: swap           
        //   261: aastore        
        //   262: dup_x1         
        //   263: swap           
        //   264: iconst_2       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x1         
        //   268: swap           
        //   269: new             Ljava/lang/Boolean;
        //   272: dup_x1         
        //   273: swap           
        //   274: invokespecial   java/lang/Boolean.<init>:(Z)V
        //   277: iconst_1       
        //   278: swap           
        //   279: aastore        
        //   280: dup_x2         
        //   281: dup_x2         
        //   282: pop            
        //   283: new             Ljava/lang/Long;
        //   286: dup_x2         
        //   287: dup_x2         
        //   288: pop            
        //   289: invokespecial   java/lang/Long.<init>:(J)V
        //   292: iconst_0       
        //   293: swap           
        //   294: aastore        
        //   295: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_j:([Ljava/lang/Object;)V
        //   298: iload_2        
        //   299: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   302: invokevirtual   java/lang/String.length:()I
        //   305: istore          13
        //   307: aload_0        
        //   308: getfield        ac/vulcan/anticheat/Vulcan_eu.Vulcan_u:I
        //   311: istore          14
        //   313: iinc            14, -1
        //   316: iload           14
        //   318: iload           13
        //   320: if_icmplt       361
        //   323: aload_3        
        //   324: bipush          48
        //   326: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   329: pop            
        //   330: iload           12
        //   332: lload           4
        //   334: lconst_0       
        //   335: lcmp           
        //   336: iflt            344
        //   339: ifne            370
        //   342: iload           12
        //   344: ifeq            313
        //   347: lload           4
        //   349: lconst_0       
        //   350: lcmp           
        //   351: ifle            330
        //   354: goto            361
        //   357: invokestatic    ac/vulcan/anticheat/Vulcan_eu.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   360: athrow         
        //   361: aload_3        
        //   362: iload_2        
        //   363: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   366: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   369: pop            
        //   370: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  45     56     59     63     Ljava/lang/IllegalArgumentException;
        //  78     102    112    116    Ljava/lang/IllegalArgumentException;
        //  142    158    161    165    Ljava/lang/IllegalArgumentException;
        //  165    173    176    180    Ljava/lang/IllegalArgumentException;
        //  183    201    204    208    Ljava/lang/IllegalArgumentException;
        //  195    209    212    216    Ljava/lang/IllegalArgumentException;
        //  323    347    357    361    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0195:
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
        a = Vulcan_a.a(-3604191230095360964L, 2650625479547839430L, null).a(18103084913643L);
        int n3;
        int n2;
        final int n = n2 = (n3 = 7);
        final char[] charArray = "\u000b \u0005\\(}> e\u0014\\0a-6e\u0011U3a$!e\fR(4* e\u0012R/g!')\u0007".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0140: {
                if (length > 1) {
                    break Label_0140;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 66;
                        case 1 -> 66;
                        case 2 -> 101;
                        case 3 -> 58;
                        case 4 -> 91;
                        case 5 -> 19;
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
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
