// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;

public class Vulcan__4 implements Comparable
{
    public static final Vulcan__4 Vulcan_U;
    private final int Vulcan_l;
    private final int Vulcan_T;
    private final int Vulcan_g;
    private static final String Vulcan_p;
    private static String Vulcan_M;
    private static final long a;
    
    public Vulcan__4(final int vulcan_l, final int vulcan_T, final int vulcan_g) {
        this.Vulcan_l = vulcan_l;
        this.Vulcan_T = vulcan_T;
        this.Vulcan_g = vulcan_g;
    }
    
    public Vulcan__4(final double d, final double d2, final double d3) {
        final long l = Vulcan__4.a ^ 0x68556DB7DC95L ^ 0x43C5E7469608L;
        this(Vulcan_ej.Vulcan_Q(new Object[] { l, d }), Vulcan_ej.Vulcan_Q(new Object[] { l, d2 }), Vulcan_ej.Vulcan_Q(new Object[] { l, d3 }));
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = Vulcan__4.a ^ 0x53C8CF8B9FBFL;
        final String vulcan_b = Vulcan_b();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = this;
                            o3 = this;
                            if (vulcan_b == null) {
                                break Label_0037;
                            }
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_b == null) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof Vulcan__4;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof Vulcan__4;
                    if (!b) {
                        return false;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final Vulcan__4 vulcan__4 = (Vulcan__4)o2;
        int n3 = 0;
        int n5 = 0;
        Label_0147: {
            Label_0139: {
                int vulcan_A = 0;
                int vulcan_A2 = 0;
                Label_0124: {
                    Label_0099: {
                        int n2;
                        int n4;
                        try {
                            n2 = (vulcan_A = (n3 = this.Vulcan_O(new Object[0])));
                            n4 = (vulcan_A2 = (n5 = vulcan__4.Vulcan_O(new Object[0])));
                            if (vulcan_b == null) {
                                break Label_0124;
                            }
                            if (n2 != n4) {
                                break Label_0099;
                            }
                            break Label_0099;
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                        try {
                            if (n2 != n4) {
                                final int n6 = 0;
                                return n6 != 0;
                            }
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    n3 = (vulcan_A = this.Vulcan_A(new Object[0]));
                    n5 = (vulcan_A2 = vulcan__4.Vulcan_A(new Object[0]));
                    try {
                        if (vulcan_b == null) {
                            break Label_0147;
                        }
                        if (vulcan_A != vulcan_A2) {
                            break Label_0139;
                        }
                        break Label_0147;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (vulcan_A != vulcan_A2) {
                        final int n6 = false ? 1 : 0;
                        return n6 != 0;
                    }
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                final int n6 = n3 = this.Vulcan_m(new Object[0]);
                if (vulcan_b == null) {
                    return n6 != 0;
                }
                n5 = vulcan__4.Vulcan_m(new Object[0]);
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        int n6;
        if (n3 == n5) {
            n6 = 1;
        }
        else {
            n6 = 0;
        }
        return n6 != 0;
    }
    
    @Override
    public int hashCode() {
        return (this.Vulcan_A(new Object[0]) + this.Vulcan_m(new Object[0]) * 31) * 31 + this.Vulcan_O(new Object[0]);
    }
    
    public int Vulcan_G(final Object[] p0) {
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
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan__4;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan__4.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan__4.Vulcan_b:()Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: iconst_0       
        //    32: anewarray       Ljava/lang/Object;
        //    35: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_A:([Ljava/lang/Object;)I
        //    38: aload_2        
        //    39: iconst_0       
        //    40: anewarray       Ljava/lang/Object;
        //    43: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_A:([Ljava/lang/Object;)I
        //    46: aload           5
        //    48: ifnull          165
        //    51: if_icmpne       149
        //    54: goto            61
        //    57: invokestatic    me/frep/vulcan/spigot/Vulcan__4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_0        
        //    62: iconst_0       
        //    63: anewarray       Ljava/lang/Object;
        //    66: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_m:([Ljava/lang/Object;)I
        //    69: lload_3        
        //    70: lconst_0       
        //    71: lcmp           
        //    72: ifle            146
        //    75: aload_2        
        //    76: iconst_0       
        //    77: anewarray       Ljava/lang/Object;
        //    80: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_m:([Ljava/lang/Object;)I
        //    83: aload           5
        //    85: ifnull          145
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/Vulcan__4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: if_icmpne       129
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan__4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_0        
        //   106: iconst_0       
        //   107: anewarray       Ljava/lang/Object;
        //   110: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_O:([Ljava/lang/Object;)I
        //   113: aload_2        
        //   114: iconst_0       
        //   115: anewarray       Ljava/lang/Object;
        //   118: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_O:([Ljava/lang/Object;)I
        //   121: isub           
        //   122: goto            166
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan__4.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: aload_0        
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_m:([Ljava/lang/Object;)I
        //   137: aload_2        
        //   138: iconst_0       
        //   139: anewarray       Ljava/lang/Object;
        //   142: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_m:([Ljava/lang/Object;)I
        //   145: isub           
        //   146: goto            166
        //   149: aload_0        
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_A:([Ljava/lang/Object;)I
        //   157: aload_2        
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan__4.Vulcan_A:([Ljava/lang/Object;)I
        //   165: isub           
        //   166: ireturn        
        //    StackMapTable: 00 0D FF 00 39 00 05 07 00 02 07 00 58 07 00 02 04 07 00 43 00 01 07 00 3B 03 5D 07 00 3B FF 00 03 00 05 07 00 02 07 00 58 07 00 02 04 07 00 43 00 02 01 01 45 07 00 3B 03 53 07 00 3B 03 FF 00 0F 00 05 07 00 02 07 00 58 07 00 02 04 07 00 43 00 02 01 01 40 01 02 FF 00 0F 00 05 07 00 02 07 00 58 07 00 02 04 07 00 43 00 02 01 01 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     54     57     61     Ljava/lang/RuntimeException;
        //  51     88     91     95     Ljava/lang/RuntimeException;
        //  61     98     101    105    Ljava/lang/RuntimeException;
        //  95     125    125    129    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0061:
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
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_l;
    }
    
    public int Vulcan_A(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_g;
    }
    
    public Vulcan__4 Vulcan_j(final Object[] array) {
        final Vulcan__4 vulcan__4 = (Vulcan__4)array[0];
        return new Vulcan__4(this.Vulcan_A(new Object[0]) * vulcan__4.Vulcan_m(new Object[0]) - this.Vulcan_m(new Object[0]) * vulcan__4.Vulcan_A(new Object[0]), this.Vulcan_m(new Object[0]) * vulcan__4.Vulcan_O(new Object[0]) - this.Vulcan_O(new Object[0]) * vulcan__4.Vulcan_m(new Object[0]), this.Vulcan_O(new Object[0]) * vulcan__4.Vulcan_A(new Object[0]) - this.Vulcan_A(new Object[0]) * vulcan__4.Vulcan_O(new Object[0]));
    }
    
    public double Vulcan_k(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final double n = this.Vulcan_O(new Object[0]) - doubleValue;
        final double n2 = this.Vulcan_A(new Object[0]) - doubleValue2;
        final double n3 = this.Vulcan_m(new Object[0]) - doubleValue3;
        return n * n + n2 * n2 + n3 * n3;
    }
    
    public double Vulcan_j(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final double n = this.Vulcan_O(new Object[0]) + 0.5 - doubleValue;
        final double n2 = this.Vulcan_A(new Object[0]) + 0.5 - doubleValue2;
        final double n3 = this.Vulcan_m(new Object[0]) + 0.5 - doubleValue3;
        return n * n + n2 * n2 + n3 * n3;
    }
    
    public double Vulcan_u(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return this.Vulcan_k(new Object[] { vulcan__7.Vulcan_E(new Object[0]), vulcan__7.Vulcan_a(new Object[0]), vulcan__7.Vulcan_g(new Object[0]) });
    }
    
    @Override
    public int compareTo(final Object o) {
        return this.Vulcan_G(new Object[] { Vulcan__4.a ^ 0x31C1EB48CA01L ^ 0x17504E62D8FDL, o });
    }
    
    static {
        a = Vulcan_a.a(-3363400409681234408L, -1893972270530606941L, MethodHandles.lookup().lookupClass()).a(253426448185831L);
        if (Vulcan_b() == null) {
            Vulcan_m("lEkIRb");
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 127);
        final char[] charArray = "]i\f7e\u0013{,\u0016b2".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0168: {
                if (length > 1) {
                    break Label_0168;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 97;
                        case 1 -> 90;
                        case 2 -> 44;
                        case 3 -> 120;
                        case 4 -> 42;
                        case 5 -> 92;
                        default -> 52;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_p = new String(charArray).intern();
                final String vulcan_p = Vulcan__4.Vulcan_p;
                Vulcan_U = new Vulcan__4(0, 0, 0);
                return;
            }
            continue;
        }
    }
    
    public static void Vulcan_m(final String vulcan_M) {
        Vulcan__4.Vulcan_M = vulcan_M;
    }
    
    public static String Vulcan_b() {
        return Vulcan__4.Vulcan_M;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
