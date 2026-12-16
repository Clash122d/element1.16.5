// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ListIterator;

public class Vulcan_s8 implements ListIterator, Cloneable
{
    private static final Vulcan_s8 Vulcan_l;
    private static final Vulcan_s8 Vulcan_x;
    private char[] Vulcan_G;
    private String[] Vulcan_m;
    private int Vulcan_B;
    private Vulcan_QN Vulcan_j;
    private Vulcan_QN Vulcan_f;
    private Vulcan_QN Vulcan_X;
    private Vulcan_QN Vulcan_A;
    private boolean Vulcan_V;
    private boolean Vulcan_T;
    private static final long a;
    private static final String[] b;
    
    private static Vulcan_s8 Vulcan_v(final Object[] array) {
        return (Vulcan_s8)Vulcan_s8.Vulcan_l.clone();
    }
    
    public static Vulcan_s8 Vulcan_M(final Object[] array) {
        return Vulcan_v(new Object[0]);
    }
    
    public static Vulcan_s8 Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long value = Vulcan_s8.a ^ longValue ^ 0x415AC46C3ECCL;
        final Vulcan_s8 vulcan_v = Vulcan_v(new Object[0]);
        vulcan_v.Vulcan_J(new Object[] { new Long(value), s });
        return vulcan_v;
    }
    
    public static Vulcan_s8 Vulcan_b(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final Vulcan_s8 vulcan_v = Vulcan_v(new Object[0]);
        vulcan_v.Vulcan_a(new Object[] { array2 });
        return vulcan_v;
    }
    
    private static Vulcan_s8 Vulcan_d(final Object[] array) {
        return (Vulcan_s8)Vulcan_s8.Vulcan_x.clone();
    }
    
    public static Vulcan_s8 Vulcan_I(final Object[] array) {
        return Vulcan_d(new Object[0]);
    }
    
    public static Vulcan_s8 Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long value = Vulcan_s8.a ^ longValue ^ 0x1134F8EBED5FL;
        final Vulcan_s8 vulcan_d = Vulcan_d(new Object[0]);
        vulcan_d.Vulcan_J(new Object[] { new Long(value), s });
        return vulcan_d;
    }
    
    public static Vulcan_s8 Vulcan_N(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final Vulcan_s8 vulcan_d = Vulcan_d(new Object[0]);
        vulcan_d.Vulcan_a(new Object[] { array2 });
        return vulcan_d;
    }
    
    public Vulcan_s8() {
        this.Vulcan_j = Vulcan_QN.Vulcan_v(new Object[0]);
        this.Vulcan_f = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_X = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_A = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_V = false;
        this.Vulcan_T = true;
        this.Vulcan_G = null;
    }
    
    public Vulcan_s8(final String p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          61633574501990
        //     6: lxor           
        //     7: lstore_2       
        //     8: aload_0        
        //     9: invokespecial   java/lang/Object.<init>:()V
        //    12: aload_0        
        //    13: iconst_0       
        //    14: anewarray       Ljava/lang/Object;
        //    17: invokestatic    ac/vulcan/anticheat/Vulcan_QN.Vulcan_v:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //    20: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_j:Lac/vulcan/anticheat/Vulcan_QN;
        //    23: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    26: aload_0        
        //    27: iconst_0       
        //    28: anewarray       Ljava/lang/Object;
        //    31: invokestatic    ac/vulcan/anticheat/Vulcan_QN.Vulcan_x:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //    34: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_f:Lac/vulcan/anticheat/Vulcan_QN;
        //    37: istore          4
        //    39: aload_0        
        //    40: iconst_0       
        //    41: anewarray       Ljava/lang/Object;
        //    44: invokestatic    ac/vulcan/anticheat/Vulcan_QN.Vulcan_x:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //    47: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_X:Lac/vulcan/anticheat/Vulcan_QN;
        //    50: aload_0        
        //    51: iconst_0       
        //    52: anewarray       Ljava/lang/Object;
        //    55: invokestatic    ac/vulcan/anticheat/Vulcan_QN.Vulcan_x:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //    58: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_A:Lac/vulcan/anticheat/Vulcan_QN;
        //    61: aload_0        
        //    62: iconst_0       
        //    63: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_V:Z
        //    66: aload_0        
        //    67: iload           4
        //    69: ifeq            115
        //    72: iconst_1       
        //    73: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_T:Z
        //    76: aload_1        
        //    77: ifnull          107
        //    80: goto            87
        //    83: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: aload_0        
        //    88: aload_1        
        //    89: invokevirtual   java/lang/String.toCharArray:()[C
        //    92: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_G:[C
        //    95: iload           4
        //    97: ifne            119
        //   100: goto            107
        //   103: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: aload_0        
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   114: athrow         
        //   115: aconst_null    
        //   116: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_G:[C
        //   119: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  39     80     83     87     Ljava/util/NoSuchElementException;
        //  72     100    103    107    Ljava/util/NoSuchElementException;
        //  87     108    111    115    Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0087:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public Vulcan_s8(final String s, final char value) {
        final long value2 = Vulcan_s8.a ^ 0x3EB976C64647L ^ 0x4F11DA9BD93BL;
        this(s);
        this.Vulcan_q(new Object[] { new Integer(value), new Long(value2) });
    }
    
    public Vulcan_s8(final String s, final String s2) {
        final long value = Vulcan_s8.a ^ 0x74EBD9342501L ^ 0x5B38087AD40AL;
        this(s);
        this.Vulcan_r(new Object[] { new Long(value), s2 });
    }
    
    public Vulcan_s8(final String s, final Vulcan_QN vulcan_QN) {
        final long value = Vulcan_s8.a ^ 0x6F9A0C8FB048L ^ 0x1A07B28FA321L;
        this(s);
        this.Vulcan_p(new Object[] { vulcan_QN, new Long(value) });
    }
    
    public Vulcan_s8(final String s, final char c, final char value) {
        final long value2 = Vulcan_s8.a ^ 0x150F9D192C87L ^ 0x653F44F894F2L;
        this(s, c);
        this.Vulcan_m(new Object[] { new Long(value2), new Integer(value) });
    }
    
    public Vulcan_s8(final String s, final Vulcan_QN vulcan_QN, final Vulcan_QN vulcan_QN2) {
        final long value = Vulcan_s8.a ^ 0x27767E723DAEL ^ 0x4EF82D7F6E13L;
        this(s, vulcan_QN);
        this.Vulcan_f(new Object[] { new Long(value), vulcan_QN2 });
    }
    
    public Vulcan_s8(final char[] vulcan_G) {
        this.Vulcan_j = Vulcan_QN.Vulcan_v(new Object[0]);
        this.Vulcan_f = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_X = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_A = Vulcan_QN.Vulcan_x(new Object[0]);
        this.Vulcan_V = false;
        this.Vulcan_T = true;
        this.Vulcan_G = vulcan_G;
    }
    
    public Vulcan_s8(final char[] array, final char value) {
        final long value2 = Vulcan_s8.a ^ 0x630354FB1A6BL ^ 0x12ABF8A68517L;
        this(array);
        this.Vulcan_q(new Object[] { new Integer(value), new Long(value2) });
    }
    
    public Vulcan_s8(final char[] array, final String s) {
        final long value = Vulcan_s8.a ^ 0x7EE1AC7AAC0FL ^ 0x51327D345D04L;
        this(array);
        this.Vulcan_r(new Object[] { new Long(value), s });
    }
    
    public Vulcan_s8(final char[] array, final Vulcan_QN vulcan_QN) {
        final long value = Vulcan_s8.a ^ 0xB2A1CBDAE72L ^ 0x7EB7A2BDBD1BL;
        this(array);
        this.Vulcan_p(new Object[] { vulcan_QN, new Long(value) });
    }
    
    public Vulcan_s8(final char[] array, final char c, final char value) {
        final long value2 = Vulcan_s8.a ^ 0x3891582DDFDEL ^ 0x48A181CC67ABL;
        this(array, c);
        this.Vulcan_m(new Object[] { new Long(value2), new Integer(value) });
    }
    
    public Vulcan_s8(final char[] array, final Vulcan_QN vulcan_QN, final Vulcan_QN vulcan_QN2) {
        final long value = Vulcan_s8.a ^ 0x3DDB7E2BA06DL ^ 0x54552D26F3D0L;
        this(array, vulcan_QN);
        this.Vulcan_f(new Object[] { new Long(value), vulcan_QN2 });
    }
    
    public int Vulcan_E(final Object[] array) {
        this.Vulcan_m(new Object[] { new Long(Vulcan_s8.a ^ (long)array[0] ^ 0x745AF09D6FFL) });
        return this.Vulcan_m.length;
    }
    
    public String Vulcan_i(final Object[] array) {
        final long n = Vulcan_s8.a ^ (long)array[0];
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Vulcan_s8 vulcan_s8 = null;
        Label_0042: {
            try {
                vulcan_s8 = this;
                if (vulcan_U != 0) {
                    return vulcan_s8.Vulcan_m[this.Vulcan_B++];
                }
                final boolean b = this.hasNext();
                if (b) {
                    break Label_0042;
                }
                return null;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.hasNext();
                if (!b) {
                    return null;
                }
                vulcan_s8 = this;
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_s8.Vulcan_m[this.Vulcan_B++];
    }
    
    public String Vulcan_L(final Object[] array) {
        final long n = Vulcan_s8.a ^ (long)array[0];
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Vulcan_s8 vulcan_s8 = null;
        Label_0042: {
            try {
                vulcan_s8 = this;
                if (vulcan_Y == 0) {
                    break Label_0042;
                }
                final boolean b = this.hasPrevious();
                if (b) {
                    break Label_0042;
                }
                return null;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.hasPrevious();
                if (!b) {
                    return null;
                }
                vulcan_s8 = this;
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        final String[] vulcan_m = vulcan_s8.Vulcan_m;
        final int vulcan_B = this.Vulcan_B - 1;
        this.Vulcan_B = vulcan_B;
        return vulcan_m[vulcan_B];
    }
    
    public String[] Vulcan_V(final Object[] array) {
        this.Vulcan_m(new Object[] { new Long(Vulcan_s8.a ^ (long)array[0] ^ 0x7384DCE3173AL) });
        return this.Vulcan_m.clone();
    }
    
    public List Vulcan_B(final Object[] array) {
        final long n = Vulcan_s8.a ^ (long)array[0];
        final long value = n ^ 0x1BE9CE2101F5L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        this.Vulcan_m(new Object[] { new Long(value) });
        final int n2 = vulcan_Y;
        final ArrayList list = new ArrayList(this.Vulcan_m.length);
        int i = 0;
        ArrayList list2 = null;
    Label_0074:
        while (i < this.Vulcan_m.length) {
            try {
                do {
                    if (n > 0L) {
                        list2 = list;
                        if (n2 == 0) {
                            return list2;
                        }
                        list2.add(this.Vulcan_m[i]);
                        ++i;
                    }
                    if (n2 == 0) {
                        continue;
                    }
                    continue Label_0074;
                } while (n <= 0L);
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            break;
        }
        return list2;
    }
    
    public Vulcan_s8 Vulcan_Q(final Object[] array) {
        this.Vulcan_B = 0;
        this.Vulcan_m = null;
        return this;
    }
    
    public Vulcan_s8 Vulcan_J(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_s8.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    29: istore          5
        //    31: aload_0        
        //    32: iconst_0       
        //    33: anewarray       Ljava/lang/Object;
        //    36: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_Q:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_s8;
        //    39: iload           5
        //    41: ifeq            92
        //    44: pop            
        //    45: aload           4
        //    47: ifnull          84
        //    50: goto            57
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: aload_0        
        //    58: lload_2        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            97
        //    64: aload           4
        //    66: invokevirtual   java/lang/String.toCharArray:()[C
        //    69: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_G:[C
        //    72: iload           5
        //    74: ifne            96
        //    77: goto            84
        //    80: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: aload_0        
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aconst_null    
        //    93: putfield        ac/vulcan/anticheat/Vulcan_s8.Vulcan_G:[C
        //    96: aload_0        
        //    97: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  31     50     53     57     Ljava/util/NoSuchElementException;
        //  44     77     80     84     Ljava/util/NoSuchElementException;
        //  57     85     88     92     Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0057:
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
    
    public Vulcan_s8 Vulcan_a(final Object[] array) {
        final char[] vulcan_G = (char[])array[0];
        this.Vulcan_Q(new Object[0]);
        this.Vulcan_G = vulcan_G;
        return this;
    }
    
    public boolean hasNext() {
        final long value = Vulcan_s8.a ^ 0x4CC8F01D2B84L ^ 0x70B207622D2L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        this.Vulcan_m(new Object[] { new Long(value) });
        final int n = vulcan_Y;
        int vulcan_B = 0;
        Label_0069: {
            int n2;
            try {
                n2 = (vulcan_B = this.Vulcan_B);
                if (n == 0) {
                    return vulcan_B != 0;
                }
                final Vulcan_s8 vulcan_s8 = this;
                final String[] array = vulcan_s8.Vulcan_m;
                final int n3 = array.length;
                if (n2 < n3) {
                    break Label_0069;
                }
                return false;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_s8 vulcan_s8 = this;
                final String[] array = vulcan_s8.Vulcan_m;
                final int n3 = array.length;
                if (n2 >= n3) {
                    return false;
                }
                vulcan_B = (true ? 1 : 0);
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_B != 0;
        vulcan_B = (false ? 1 : 0);
        return vulcan_B != 0;
    }
    
    public Object next() {
        final long n = Vulcan_s8.a ^ 0x16DB253A4B26L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Vulcan_s8 vulcan_s8 = null;
        Label_0030: {
            try {
                vulcan_s8 = this;
                if (vulcan_Y == 0) {
                    return vulcan_s8.Vulcan_m[this.Vulcan_B++];
                }
                final boolean b = this.hasNext();
                if (b) {
                    break Label_0030;
                }
                throw new NoSuchElementException();
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.hasNext();
                if (!b) {
                    throw new NoSuchElementException();
                }
                vulcan_s8 = this;
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_s8.Vulcan_m[this.Vulcan_B++];
    }
    
    public int nextIndex() {
        return this.Vulcan_B;
    }
    
    public boolean hasPrevious() {
        final long value = Vulcan_s8.a ^ 0x5B97C35847A6L ^ 0x105413334EF0L;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        this.Vulcan_m(new Object[] { new Long(value) });
        final int n = vulcan_U;
        try {
            final int vulcan_B;
            final int n2 = vulcan_B = this.Vulcan_B;
            if (n != 0) {
                return vulcan_B != 0;
            }
            if (n2 <= 0) {
                return false;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        int vulcan_B = true ? 1 : 0;
        return vulcan_B != 0;
        vulcan_B = (false ? 1 : 0);
        return vulcan_B != 0;
    }
    
    public Object previous() {
        final long n = Vulcan_s8.a ^ 0x7F993D4CB6B1L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Vulcan_s8 vulcan_s8 = null;
        Label_0030: {
            try {
                vulcan_s8 = this;
                if (vulcan_Y == 0) {
                    break Label_0030;
                }
                final boolean b = this.hasPrevious();
                if (b) {
                    break Label_0030;
                }
                throw new NoSuchElementException();
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.hasPrevious();
                if (!b) {
                    throw new NoSuchElementException();
                }
                vulcan_s8 = this;
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        final String[] vulcan_m = vulcan_s8.Vulcan_m;
        final int vulcan_B = this.Vulcan_B - 1;
        this.Vulcan_B = vulcan_B;
        return vulcan_m[vulcan_B];
    }
    
    public int previousIndex() {
        return this.Vulcan_B - 1;
    }
    
    public void remove() {
        throw new UnsupportedOperationException(Vulcan_s8.b[3]);
    }
    
    public void set(final Object o) {
        throw new UnsupportedOperationException(Vulcan_s8.b[0]);
    }
    
    public void add(final Object o) {
        throw new UnsupportedOperationException(Vulcan_s8.b[1]);
    }
    
    private void Vulcan_m(final Object[] array) {
        final long n = Vulcan_s8.a ^ (long)array[0];
        final long n2 = n ^ 0x13E0788500FEL;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Vulcan_s8 vulcan_s8 = null;
        Label_0176: {
            Label_0059: {
                Vulcan_s8 vulcan_s9 = null;
                Label_0051: {
                    try {
                        vulcan_s8 = this;
                        vulcan_s9 = this;
                        if (vulcan_Y == 0) {
                            break Label_0059;
                        }
                        final String[] array2 = this.Vulcan_m;
                        if (array2 == null) {
                            break Label_0051;
                        }
                        return;
                    }
                    catch (final NoSuchElementException ex) {
                        throw a(ex);
                    }
                    try {
                        final String[] array2 = this.Vulcan_m;
                        if (array2 != null) {
                            return;
                        }
                        vulcan_s8 = this;
                        vulcan_s9 = this;
                    }
                    catch (final NoSuchElementException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_Y == 0) {
                        break Label_0176;
                    }
                    if (vulcan_s9.Vulcan_G != null) {
                        break Label_0176;
                    }
                }
                catch (final NoSuchElementException ex3) {
                    throw a(ex3);
                }
            }
            final List vulcan_H = this.Vulcan_H(new Object[] { null, new Integer(0), new Long(n2), new Integer(0) });
            try {
                vulcan_s8 = this;
                if (n > 0L) {
                    this.Vulcan_m = vulcan_H.toArray(new String[vulcan_H.size()]);
                    if (vulcan_Y != 0) {
                        return;
                    }
                    vulcan_s8 = this;
                }
            }
            catch (final NoSuchElementException ex4) {
                throw a(ex4);
            }
        }
        final List vulcan_H2 = vulcan_s8.Vulcan_H(new Object[] { this.Vulcan_G, new Integer(0), new Long(n2), new Integer(this.Vulcan_G.length) });
        this.Vulcan_m = vulcan_H2.toArray(new String[vulcan_H2.size()]);
    }
    
    protected List Vulcan_H(final Object[] array) {
        final char[] array2 = (char[])array[0];
        final int intValue = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue2 = (int)array[3];
        final long n = longValue;
        final long value = n ^ 0x5EE97D392EC4L;
        final long value2 = n ^ 0x5E6188969408L;
        final int vulcan_Y = Vulcan__R.Vulcan_Y();
        Label_0080: {
            try {
                if (array2 == null) {
                    break Label_0080;
                }
                final int n2 = intValue2;
                if (n2 == 0) {
                    break Label_0080;
                }
                break Label_0080;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final int n2 = intValue2;
                if (n2 == 0) {
                    return Collections.EMPTY_LIST;
                }
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        final Vulcan__R vulcan__R = new Vulcan__R();
        final ArrayList list = new ArrayList();
        int vulcan_q = intValue;
        while (true) {
            Label_0283: {
                if (vulcan_q >= 0) {
                    int n5 = 0;
                    Label_0278: {
                        int n3 = 0;
                        int n4 = 0;
                        Label_0235: {
                            try {
                                n3 = vulcan_q;
                                n4 = intValue2;
                                if (vulcan_Y == 0) {
                                    break Label_0235;
                                }
                                if (n3 >= n4) {
                                    break Label_0283;
                                }
                            }
                            catch (final NoSuchElementException ex3) {
                                throw a(ex3);
                            }
                            vulcan_q = this.Vulcan_q(new Object[] { new Long(value2), array2, new Integer(vulcan_q), new Integer(intValue2), vulcan__R, list });
                            try {
                                n5 = vulcan_Y;
                                if (longValue < 0L) {
                                    break Label_0278;
                                }
                                if (n5 == 0) {
                                    break Label_0278;
                                }
                            }
                            catch (final NoSuchElementException ex4) {
                                throw a(ex4);
                            }
                        }
                        if (n3 < n4) {
                            continue;
                        }
                        this.Vulcan_l(new Object[] { new Long(value), list, "" });
                    }
                    if (n5 != 0) {
                        continue;
                    }
                }
            }
            if (longValue > 0L) {
                break;
            }
        }
        return list;
    }
    
    private void Vulcan_l(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/List;
        //    17: astore          5
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/String;
        //    25: astore          4
        //    27: pop            
        //    28: getstatic       ac/vulcan/anticheat/Vulcan_s8.a:J
        //    31: lload_2        
        //    32: lxor           
        //    33: lstore_2       
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    37: istore          6
        //    39: aload           4
        //    41: iload           6
        //    43: ifeq            58
        //    46: ifnull          76
        //    49: goto            56
        //    52: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    55: athrow         
        //    56: aload           4
        //    58: invokevirtual   java/lang/String.length:()I
        //    61: iload           6
        //    63: ifeq            148
        //    66: ifne            139
        //    69: goto            76
        //    72: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    75: athrow         
        //    76: aload_0        
        //    77: iconst_0       
        //    78: anewarray       Ljava/lang/Object;
        //    81: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_w:([Ljava/lang/Object;)Z
        //    84: iload           6
        //    86: lload_2        
        //    87: lconst_0       
        //    88: lcmp           
        //    89: ifle            123
        //    92: ifeq            121
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   101: athrow         
        //   102: ifeq            113
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: return         
        //   113: aload_0        
        //   114: iconst_0       
        //   115: anewarray       Ljava/lang/Object;
        //   118: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_b:([Ljava/lang/Object;)Z
        //   121: iload           6
        //   123: ifeq            148
        //   126: ifeq            139
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   135: athrow         
        //   136: aconst_null    
        //   137: astore          4
        //   139: aload           5
        //   141: aload           4
        //   143: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   148: pop            
        //   149: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  39     49     52     56     Ljava/util/NoSuchElementException;
        //  58     69     72     76     Ljava/util/NoSuchElementException;
        //  66     95     98     102    Ljava/util/NoSuchElementException;
        //  76     105    108    112    Ljava/util/NoSuchElementException;
        //  121    129    132    136    Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0076:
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
    
    private int Vulcan_q(final Object[] p0) {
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
        //    10: lstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       [C
        //    18: astore_3       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Integer;
        //    25: invokevirtual   java/lang/Integer.intValue:()I
        //    28: istore          7
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore          8
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Lac/vulcan/anticheat/Vulcan__R;
        //    47: astore          6
        //    49: dup            
        //    50: iconst_5       
        //    51: aaload         
        //    52: checkcast       Ljava/util/List;
        //    55: astore_2       
        //    56: pop            
        //    57: getstatic       ac/vulcan/anticheat/Vulcan_s8.a:J
        //    60: lload           4
        //    62: lxor           
        //    63: lstore          4
        //    65: lload           4
        //    67: dup2           
        //    68: ldc2_w          60551736598704
        //    71: lxor           
        //    72: lstore          9
        //    74: dup2           
        //    75: ldc2_w          86004150166625
        //    78: lxor           
        //    79: lstore          11
        //    81: dup2           
        //    82: ldc2_w          109172621108477
        //    85: lxor           
        //    86: lstore          13
        //    88: pop2           
        //    89: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //    92: istore          15
        //    94: iload           7
        //    96: iload           8
        //    98: if_icmpge       570
        //   101: aload_0        
        //   102: iconst_0       
        //   103: anewarray       Ljava/lang/Object;
        //   106: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_R:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   109: lload           11
        //   111: aload_3        
        //   112: iload           7
        //   114: iload           7
        //   116: iload           8
        //   118: iconst_5       
        //   119: anewarray       Ljava/lang/Object;
        //   122: dup_x1         
        //   123: swap           
        //   124: new             Ljava/lang/Integer;
        //   127: dup_x1         
        //   128: swap           
        //   129: invokespecial   java/lang/Integer.<init>:(I)V
        //   132: iconst_4       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: new             Ljava/lang/Integer;
        //   140: dup_x1         
        //   141: swap           
        //   142: invokespecial   java/lang/Integer.<init>:(I)V
        //   145: iconst_3       
        //   146: swap           
        //   147: aastore        
        //   148: dup_x1         
        //   149: swap           
        //   150: new             Ljava/lang/Integer;
        //   153: dup_x1         
        //   154: swap           
        //   155: invokespecial   java/lang/Integer.<init>:(I)V
        //   158: iconst_2       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x1         
        //   162: swap           
        //   163: iconst_1       
        //   164: swap           
        //   165: aastore        
        //   166: dup_x2         
        //   167: dup_x2         
        //   168: pop            
        //   169: new             Ljava/lang/Long;
        //   172: dup_x2         
        //   173: dup_x2         
        //   174: pop            
        //   175: invokespecial   java/lang/Long.<init>:(J)V
        //   178: iconst_0       
        //   179: swap           
        //   180: aastore        
        //   181: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   184: aload_0        
        //   185: iconst_0       
        //   186: anewarray       Ljava/lang/Object;
        //   189: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_j:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   192: lload           11
        //   194: aload_3        
        //   195: iload           7
        //   197: iload           7
        //   199: iload           8
        //   201: iconst_5       
        //   202: anewarray       Ljava/lang/Object;
        //   205: dup_x1         
        //   206: swap           
        //   207: new             Ljava/lang/Integer;
        //   210: dup_x1         
        //   211: swap           
        //   212: invokespecial   java/lang/Integer.<init>:(I)V
        //   215: iconst_4       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: new             Ljava/lang/Integer;
        //   223: dup_x1         
        //   224: swap           
        //   225: invokespecial   java/lang/Integer.<init>:(I)V
        //   228: iconst_3       
        //   229: swap           
        //   230: aastore        
        //   231: dup_x1         
        //   232: swap           
        //   233: new             Ljava/lang/Integer;
        //   236: dup_x1         
        //   237: swap           
        //   238: invokespecial   java/lang/Integer.<init>:(I)V
        //   241: iconst_2       
        //   242: swap           
        //   243: aastore        
        //   244: dup_x1         
        //   245: swap           
        //   246: iconst_1       
        //   247: swap           
        //   248: aastore        
        //   249: dup_x2         
        //   250: dup_x2         
        //   251: pop            
        //   252: new             Ljava/lang/Long;
        //   255: dup_x2         
        //   256: dup_x2         
        //   257: pop            
        //   258: invokespecial   java/lang/Long.<init>:(J)V
        //   261: iconst_0       
        //   262: swap           
        //   263: aastore        
        //   264: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   267: invokestatic    java/lang/Math.max:(II)I
        //   270: istore          16
        //   272: iload           16
        //   274: iload           15
        //   276: lload           4
        //   278: lconst_0       
        //   279: lcmp           
        //   280: ifle            288
        //   283: ifeq            579
        //   286: iload           15
        //   288: ifeq            579
        //   291: goto            298
        //   294: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   297: athrow         
        //   298: ifeq            570
        //   301: goto            308
        //   304: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   307: athrow         
        //   308: aload_0        
        //   309: iconst_0       
        //   310: anewarray       Ljava/lang/Object;
        //   313: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_K:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   316: lload           11
        //   318: aload_3        
        //   319: iload           7
        //   321: iload           7
        //   323: iload           8
        //   325: iconst_5       
        //   326: anewarray       Ljava/lang/Object;
        //   329: dup_x1         
        //   330: swap           
        //   331: new             Ljava/lang/Integer;
        //   334: dup_x1         
        //   335: swap           
        //   336: invokespecial   java/lang/Integer.<init>:(I)V
        //   339: iconst_4       
        //   340: swap           
        //   341: aastore        
        //   342: dup_x1         
        //   343: swap           
        //   344: new             Ljava/lang/Integer;
        //   347: dup_x1         
        //   348: swap           
        //   349: invokespecial   java/lang/Integer.<init>:(I)V
        //   352: iconst_3       
        //   353: swap           
        //   354: aastore        
        //   355: dup_x1         
        //   356: swap           
        //   357: new             Ljava/lang/Integer;
        //   360: dup_x1         
        //   361: swap           
        //   362: invokespecial   java/lang/Integer.<init>:(I)V
        //   365: iconst_2       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x1         
        //   369: swap           
        //   370: iconst_1       
        //   371: swap           
        //   372: aastore        
        //   373: dup_x2         
        //   374: dup_x2         
        //   375: pop            
        //   376: new             Ljava/lang/Long;
        //   379: dup_x2         
        //   380: dup_x2         
        //   381: pop            
        //   382: invokespecial   java/lang/Long.<init>:(J)V
        //   385: iconst_0       
        //   386: swap           
        //   387: aastore        
        //   388: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   391: iload           15
        //   393: lload           4
        //   395: lconst_0       
        //   396: lcmp           
        //   397: iflt            581
        //   400: ifeq            579
        //   403: goto            410
        //   406: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   409: athrow         
        //   410: ifgt            570
        //   413: goto            420
        //   416: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   419: athrow         
        //   420: aload_0        
        //   421: iconst_0       
        //   422: anewarray       Ljava/lang/Object;
        //   425: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_P:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   428: lload           11
        //   430: aload_3        
        //   431: iload           7
        //   433: iload           7
        //   435: iload           8
        //   437: iconst_5       
        //   438: anewarray       Ljava/lang/Object;
        //   441: dup_x1         
        //   442: swap           
        //   443: new             Ljava/lang/Integer;
        //   446: dup_x1         
        //   447: swap           
        //   448: invokespecial   java/lang/Integer.<init>:(I)V
        //   451: iconst_4       
        //   452: swap           
        //   453: aastore        
        //   454: dup_x1         
        //   455: swap           
        //   456: new             Ljava/lang/Integer;
        //   459: dup_x1         
        //   460: swap           
        //   461: invokespecial   java/lang/Integer.<init>:(I)V
        //   464: iconst_3       
        //   465: swap           
        //   466: aastore        
        //   467: dup_x1         
        //   468: swap           
        //   469: new             Ljava/lang/Integer;
        //   472: dup_x1         
        //   473: swap           
        //   474: invokespecial   java/lang/Integer.<init>:(I)V
        //   477: iconst_2       
        //   478: swap           
        //   479: aastore        
        //   480: dup_x1         
        //   481: swap           
        //   482: iconst_1       
        //   483: swap           
        //   484: aastore        
        //   485: dup_x2         
        //   486: dup_x2         
        //   487: pop            
        //   488: new             Ljava/lang/Long;
        //   491: dup_x2         
        //   492: dup_x2         
        //   493: pop            
        //   494: invokespecial   java/lang/Long.<init>:(J)V
        //   497: iconst_0       
        //   498: swap           
        //   499: aastore        
        //   500: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   503: lload           4
        //   505: lconst_0       
        //   506: lcmp           
        //   507: ifle            567
        //   510: iload           15
        //   512: ifeq            563
        //   515: goto            522
        //   518: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   521: athrow         
        //   522: lload           4
        //   524: lconst_0       
        //   525: lcmp           
        //   526: iflt            556
        //   529: ifle            551
        //   532: goto            539
        //   535: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   538: athrow         
        //   539: iload           15
        //   541: ifne            570
        //   544: goto            551
        //   547: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   550: athrow         
        //   551: iload           7
        //   553: iload           16
        //   555: iadd           
        //   556: goto            563
        //   559: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   562: athrow         
        //   563: istore          7
        //   565: iload           15
        //   567: ifne            94
        //   570: lload           4
        //   572: lconst_0       
        //   573: lcmp           
        //   574: ifle            648
        //   577: iload           7
        //   579: iload           15
        //   581: lload           4
        //   583: lconst_0       
        //   584: lcmp           
        //   585: iflt            593
        //   588: ifeq            731
        //   591: iload           8
        //   593: if_icmplt       648
        //   596: goto            603
        //   599: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   602: athrow         
        //   603: aload_0        
        //   604: lload           9
        //   606: aload_2        
        //   607: ldc_w           ""
        //   610: iconst_3       
        //   611: anewarray       Ljava/lang/Object;
        //   614: dup_x1         
        //   615: swap           
        //   616: iconst_2       
        //   617: swap           
        //   618: aastore        
        //   619: dup_x1         
        //   620: swap           
        //   621: iconst_1       
        //   622: swap           
        //   623: aastore        
        //   624: dup_x2         
        //   625: dup_x2         
        //   626: pop            
        //   627: new             Ljava/lang/Long;
        //   630: dup_x2         
        //   631: dup_x2         
        //   632: pop            
        //   633: invokespecial   java/lang/Long.<init>:(J)V
        //   636: iconst_0       
        //   637: swap           
        //   638: aastore        
        //   639: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_l:([Ljava/lang/Object;)V
        //   642: iconst_m1      
        //   643: ireturn        
        //   644: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   647: athrow         
        //   648: aload_0        
        //   649: iconst_0       
        //   650: anewarray       Ljava/lang/Object;
        //   653: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_K:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   656: lload           11
        //   658: aload_3        
        //   659: iload           7
        //   661: iload           7
        //   663: iload           8
        //   665: iconst_5       
        //   666: anewarray       Ljava/lang/Object;
        //   669: dup_x1         
        //   670: swap           
        //   671: new             Ljava/lang/Integer;
        //   674: dup_x1         
        //   675: swap           
        //   676: invokespecial   java/lang/Integer.<init>:(I)V
        //   679: iconst_4       
        //   680: swap           
        //   681: aastore        
        //   682: dup_x1         
        //   683: swap           
        //   684: new             Ljava/lang/Integer;
        //   687: dup_x1         
        //   688: swap           
        //   689: invokespecial   java/lang/Integer.<init>:(I)V
        //   692: iconst_3       
        //   693: swap           
        //   694: aastore        
        //   695: dup_x1         
        //   696: swap           
        //   697: new             Ljava/lang/Integer;
        //   700: dup_x1         
        //   701: swap           
        //   702: invokespecial   java/lang/Integer.<init>:(I)V
        //   705: iconst_2       
        //   706: swap           
        //   707: aastore        
        //   708: dup_x1         
        //   709: swap           
        //   710: iconst_1       
        //   711: swap           
        //   712: aastore        
        //   713: dup_x2         
        //   714: dup_x2         
        //   715: pop            
        //   716: new             Ljava/lang/Long;
        //   719: dup_x2         
        //   720: dup_x2         
        //   721: pop            
        //   722: invokespecial   java/lang/Long.<init>:(J)V
        //   725: iconst_0       
        //   726: swap           
        //   727: aastore        
        //   728: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   731: istore          16
        //   733: iload           16
        //   735: iload           15
        //   737: ifeq            882
        //   740: ifle            799
        //   743: goto            750
        //   746: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   749: athrow         
        //   750: aload_0        
        //   751: lload           9
        //   753: aload_2        
        //   754: ldc_w           ""
        //   757: iconst_3       
        //   758: anewarray       Ljava/lang/Object;
        //   761: dup_x1         
        //   762: swap           
        //   763: iconst_2       
        //   764: swap           
        //   765: aastore        
        //   766: dup_x1         
        //   767: swap           
        //   768: iconst_1       
        //   769: swap           
        //   770: aastore        
        //   771: dup_x2         
        //   772: dup_x2         
        //   773: pop            
        //   774: new             Ljava/lang/Long;
        //   777: dup_x2         
        //   778: dup_x2         
        //   779: pop            
        //   780: invokespecial   java/lang/Long.<init>:(J)V
        //   783: iconst_0       
        //   784: swap           
        //   785: aastore        
        //   786: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_l:([Ljava/lang/Object;)V
        //   789: iload           7
        //   791: iload           16
        //   793: iadd           
        //   794: ireturn        
        //   795: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   798: athrow         
        //   799: aload_0        
        //   800: iconst_0       
        //   801: anewarray       Ljava/lang/Object;
        //   804: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_P:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   807: lload           11
        //   809: aload_3        
        //   810: iload           7
        //   812: iload           7
        //   814: iload           8
        //   816: iconst_5       
        //   817: anewarray       Ljava/lang/Object;
        //   820: dup_x1         
        //   821: swap           
        //   822: new             Ljava/lang/Integer;
        //   825: dup_x1         
        //   826: swap           
        //   827: invokespecial   java/lang/Integer.<init>:(I)V
        //   830: iconst_4       
        //   831: swap           
        //   832: aastore        
        //   833: dup_x1         
        //   834: swap           
        //   835: new             Ljava/lang/Integer;
        //   838: dup_x1         
        //   839: swap           
        //   840: invokespecial   java/lang/Integer.<init>:(I)V
        //   843: iconst_3       
        //   844: swap           
        //   845: aastore        
        //   846: dup_x1         
        //   847: swap           
        //   848: new             Ljava/lang/Integer;
        //   851: dup_x1         
        //   852: swap           
        //   853: invokespecial   java/lang/Integer.<init>:(I)V
        //   856: iconst_2       
        //   857: swap           
        //   858: aastore        
        //   859: dup_x1         
        //   860: swap           
        //   861: iconst_1       
        //   862: swap           
        //   863: aastore        
        //   864: dup_x2         
        //   865: dup_x2         
        //   866: pop            
        //   867: new             Ljava/lang/Long;
        //   870: dup_x2         
        //   871: dup_x2         
        //   872: pop            
        //   873: invokespecial   java/lang/Long.<init>:(J)V
        //   876: iconst_0       
        //   877: swap           
        //   878: aastore        
        //   879: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   882: istore          17
        //   884: iload           17
        //   886: iload           15
        //   888: ifeq            1121
        //   891: ifle            1016
        //   894: goto            901
        //   897: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   900: athrow         
        //   901: aload_0        
        //   902: lload           13
        //   904: aload_3        
        //   905: iload           7
        //   907: iload           17
        //   909: iadd           
        //   910: iload           8
        //   912: aload           6
        //   914: aload_2        
        //   915: iload           7
        //   917: iload           17
        //   919: bipush          8
        //   921: anewarray       Ljava/lang/Object;
        //   924: dup_x1         
        //   925: swap           
        //   926: new             Ljava/lang/Integer;
        //   929: dup_x1         
        //   930: swap           
        //   931: invokespecial   java/lang/Integer.<init>:(I)V
        //   934: bipush          7
        //   936: swap           
        //   937: aastore        
        //   938: dup_x1         
        //   939: swap           
        //   940: new             Ljava/lang/Integer;
        //   943: dup_x1         
        //   944: swap           
        //   945: invokespecial   java/lang/Integer.<init>:(I)V
        //   948: bipush          6
        //   950: swap           
        //   951: aastore        
        //   952: dup_x1         
        //   953: swap           
        //   954: iconst_5       
        //   955: swap           
        //   956: aastore        
        //   957: dup_x1         
        //   958: swap           
        //   959: iconst_4       
        //   960: swap           
        //   961: aastore        
        //   962: dup_x1         
        //   963: swap           
        //   964: new             Ljava/lang/Integer;
        //   967: dup_x1         
        //   968: swap           
        //   969: invokespecial   java/lang/Integer.<init>:(I)V
        //   972: iconst_3       
        //   973: swap           
        //   974: aastore        
        //   975: dup_x1         
        //   976: swap           
        //   977: new             Ljava/lang/Integer;
        //   980: dup_x1         
        //   981: swap           
        //   982: invokespecial   java/lang/Integer.<init>:(I)V
        //   985: iconst_2       
        //   986: swap           
        //   987: aastore        
        //   988: dup_x1         
        //   989: swap           
        //   990: iconst_1       
        //   991: swap           
        //   992: aastore        
        //   993: dup_x2         
        //   994: dup_x2         
        //   995: pop            
        //   996: new             Ljava/lang/Long;
        //   999: dup_x2         
        //  1000: dup_x2         
        //  1001: pop            
        //  1002: invokespecial   java/lang/Long.<init>:(J)V
        //  1005: iconst_0       
        //  1006: swap           
        //  1007: aastore        
        //  1008: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_c:([Ljava/lang/Object;)I
        //  1011: ireturn        
        //  1012: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1015: athrow         
        //  1016: aload_0        
        //  1017: lload           13
        //  1019: aload_3        
        //  1020: iload           7
        //  1022: iload           8
        //  1024: aload           6
        //  1026: aload_2        
        //  1027: iconst_0       
        //  1028: iconst_0       
        //  1029: bipush          8
        //  1031: anewarray       Ljava/lang/Object;
        //  1034: dup_x1         
        //  1035: swap           
        //  1036: new             Ljava/lang/Integer;
        //  1039: dup_x1         
        //  1040: swap           
        //  1041: invokespecial   java/lang/Integer.<init>:(I)V
        //  1044: bipush          7
        //  1046: swap           
        //  1047: aastore        
        //  1048: dup_x1         
        //  1049: swap           
        //  1050: new             Ljava/lang/Integer;
        //  1053: dup_x1         
        //  1054: swap           
        //  1055: invokespecial   java/lang/Integer.<init>:(I)V
        //  1058: bipush          6
        //  1060: swap           
        //  1061: aastore        
        //  1062: dup_x1         
        //  1063: swap           
        //  1064: iconst_5       
        //  1065: swap           
        //  1066: aastore        
        //  1067: dup_x1         
        //  1068: swap           
        //  1069: iconst_4       
        //  1070: swap           
        //  1071: aastore        
        //  1072: dup_x1         
        //  1073: swap           
        //  1074: new             Ljava/lang/Integer;
        //  1077: dup_x1         
        //  1078: swap           
        //  1079: invokespecial   java/lang/Integer.<init>:(I)V
        //  1082: iconst_3       
        //  1083: swap           
        //  1084: aastore        
        //  1085: dup_x1         
        //  1086: swap           
        //  1087: new             Ljava/lang/Integer;
        //  1090: dup_x1         
        //  1091: swap           
        //  1092: invokespecial   java/lang/Integer.<init>:(I)V
        //  1095: iconst_2       
        //  1096: swap           
        //  1097: aastore        
        //  1098: dup_x1         
        //  1099: swap           
        //  1100: iconst_1       
        //  1101: swap           
        //  1102: aastore        
        //  1103: dup_x2         
        //  1104: dup_x2         
        //  1105: pop            
        //  1106: new             Ljava/lang/Long;
        //  1109: dup_x2         
        //  1110: dup_x2         
        //  1111: pop            
        //  1112: invokespecial   java/lang/Long.<init>:(J)V
        //  1115: iconst_0       
        //  1116: swap           
        //  1117: aastore        
        //  1118: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_c:([Ljava/lang/Object;)I
        //  1121: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  272    291    294    298    Ljava/util/NoSuchElementException;
        //  286    301    304    308    Ljava/util/NoSuchElementException;
        //  298    403    406    410    Ljava/util/NoSuchElementException;
        //  308    413    416    420    Ljava/util/NoSuchElementException;
        //  410    515    518    522    Ljava/util/NoSuchElementException;
        //  420    532    535    539    Ljava/util/NoSuchElementException;
        //  522    544    547    551    Ljava/util/NoSuchElementException;
        //  539    556    559    563    Ljava/util/NoSuchElementException;
        //  579    596    599    603    Ljava/util/NoSuchElementException;
        //  591    644    644    648    Ljava/util/NoSuchElementException;
        //  733    743    746    750    Ljava/util/NoSuchElementException;
        //  740    795    795    799    Ljava/util/NoSuchElementException;
        //  884    894    897    901    Ljava/util/NoSuchElementException;
        //  891    1012   1012   1016   Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0288:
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
    
    private int Vulcan_c(final Object[] p0) {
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
        //    10: lstore          5
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       [C
        //    18: astore          4
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore          7
        //    31: dup            
        //    32: iconst_3       
        //    33: aaload         
        //    34: checkcast       Ljava/lang/Integer;
        //    37: invokevirtual   java/lang/Integer.intValue:()I
        //    40: istore_2       
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Lac/vulcan/anticheat/Vulcan__R;
        //    47: astore          8
        //    49: dup            
        //    50: iconst_5       
        //    51: aaload         
        //    52: checkcast       Ljava/util/List;
        //    55: astore_3       
        //    56: dup            
        //    57: bipush          6
        //    59: aaload         
        //    60: checkcast       Ljava/lang/Integer;
        //    63: invokevirtual   java/lang/Integer.intValue:()I
        //    66: istore          10
        //    68: dup            
        //    69: bipush          7
        //    71: aaload         
        //    72: checkcast       Ljava/lang/Integer;
        //    75: invokevirtual   java/lang/Integer.intValue:()I
        //    78: istore          9
        //    80: pop            
        //    81: getstatic       ac/vulcan/anticheat/Vulcan_s8.a:J
        //    84: lload           5
        //    86: lxor           
        //    87: lstore          5
        //    89: lload           5
        //    91: dup2           
        //    92: ldc2_w          109686198328881
        //    95: lxor           
        //    96: lstore          11
        //    98: dup2           
        //    99: ldc2_w          24068552215029
        //   102: lxor           
        //   103: lstore          13
        //   105: dup2           
        //   106: ldc2_w          29585428355808
        //   109: lxor           
        //   110: lstore          15
        //   112: dup2           
        //   113: ldc2_w          110000314656715
        //   116: lxor           
        //   117: lstore          17
        //   119: dup2           
        //   120: ldc2_w          118458114758608
        //   123: lxor           
        //   124: lstore          19
        //   126: dup2           
        //   127: ldc2_w          7205606301001
        //   130: lxor           
        //   131: lstore          21
        //   133: pop2           
        //   134: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_Y:()I
        //   137: aload           8
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_m:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   146: pop            
        //   147: istore          23
        //   149: iload           7
        //   151: istore          24
        //   153: iload           9
        //   155: iload           23
        //   157: ifeq            171
        //   160: ifle            174
        //   163: goto            170
        //   166: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: iconst_1       
        //   171: goto            175
        //   174: iconst_0       
        //   175: istore          25
        //   177: iconst_0       
        //   178: istore          26
        //   180: iload           24
        //   182: iload_2        
        //   183: if_icmpge       1396
        //   186: iload           25
        //   188: iload           23
        //   190: lload           5
        //   192: lconst_0       
        //   193: lcmp           
        //   194: ifle            202
        //   197: ifeq            1495
        //   200: iload           23
        //   202: ifeq            739
        //   205: goto            212
        //   208: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   211: athrow         
        //   212: ifeq            656
        //   215: goto            222
        //   218: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   221: athrow         
        //   222: aload_0        
        //   223: aload           4
        //   225: iload           24
        //   227: iload_2        
        //   228: iload           10
        //   230: iload           9
        //   232: lload           17
        //   234: bipush          6
        //   236: anewarray       Ljava/lang/Object;
        //   239: dup_x2         
        //   240: dup_x2         
        //   241: pop            
        //   242: new             Ljava/lang/Long;
        //   245: dup_x2         
        //   246: dup_x2         
        //   247: pop            
        //   248: invokespecial   java/lang/Long.<init>:(J)V
        //   251: iconst_5       
        //   252: swap           
        //   253: aastore        
        //   254: dup_x1         
        //   255: swap           
        //   256: new             Ljava/lang/Integer;
        //   259: dup_x1         
        //   260: swap           
        //   261: invokespecial   java/lang/Integer.<init>:(I)V
        //   264: iconst_4       
        //   265: swap           
        //   266: aastore        
        //   267: dup_x1         
        //   268: swap           
        //   269: new             Ljava/lang/Integer;
        //   272: dup_x1         
        //   273: swap           
        //   274: invokespecial   java/lang/Integer.<init>:(I)V
        //   277: iconst_3       
        //   278: swap           
        //   279: aastore        
        //   280: dup_x1         
        //   281: swap           
        //   282: new             Ljava/lang/Integer;
        //   285: dup_x1         
        //   286: swap           
        //   287: invokespecial   java/lang/Integer.<init>:(I)V
        //   290: iconst_2       
        //   291: swap           
        //   292: aastore        
        //   293: dup_x1         
        //   294: swap           
        //   295: new             Ljava/lang/Integer;
        //   298: dup_x1         
        //   299: swap           
        //   300: invokespecial   java/lang/Integer.<init>:(I)V
        //   303: iconst_1       
        //   304: swap           
        //   305: aastore        
        //   306: dup_x1         
        //   307: swap           
        //   308: iconst_0       
        //   309: swap           
        //   310: aastore        
        //   311: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_P:([Ljava/lang/Object;)Z
        //   314: lload           5
        //   316: lconst_0       
        //   317: lcmp           
        //   318: ifle            646
        //   321: iload           23
        //   323: ifeq            642
        //   326: goto            333
        //   329: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   332: athrow         
        //   333: ifeq            585
        //   336: goto            343
        //   339: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   342: athrow         
        //   343: aload_0        
        //   344: aload           4
        //   346: iload           24
        //   348: iload           9
        //   350: iadd           
        //   351: iload_2        
        //   352: iload           10
        //   354: iload           9
        //   356: lload           17
        //   358: bipush          6
        //   360: anewarray       Ljava/lang/Object;
        //   363: dup_x2         
        //   364: dup_x2         
        //   365: pop            
        //   366: new             Ljava/lang/Long;
        //   369: dup_x2         
        //   370: dup_x2         
        //   371: pop            
        //   372: invokespecial   java/lang/Long.<init>:(J)V
        //   375: iconst_5       
        //   376: swap           
        //   377: aastore        
        //   378: dup_x1         
        //   379: swap           
        //   380: new             Ljava/lang/Integer;
        //   383: dup_x1         
        //   384: swap           
        //   385: invokespecial   java/lang/Integer.<init>:(I)V
        //   388: iconst_4       
        //   389: swap           
        //   390: aastore        
        //   391: dup_x1         
        //   392: swap           
        //   393: new             Ljava/lang/Integer;
        //   396: dup_x1         
        //   397: swap           
        //   398: invokespecial   java/lang/Integer.<init>:(I)V
        //   401: iconst_3       
        //   402: swap           
        //   403: aastore        
        //   404: dup_x1         
        //   405: swap           
        //   406: new             Ljava/lang/Integer;
        //   409: dup_x1         
        //   410: swap           
        //   411: invokespecial   java/lang/Integer.<init>:(I)V
        //   414: iconst_2       
        //   415: swap           
        //   416: aastore        
        //   417: dup_x1         
        //   418: swap           
        //   419: new             Ljava/lang/Integer;
        //   422: dup_x1         
        //   423: swap           
        //   424: invokespecial   java/lang/Integer.<init>:(I)V
        //   427: iconst_1       
        //   428: swap           
        //   429: aastore        
        //   430: dup_x1         
        //   431: swap           
        //   432: iconst_0       
        //   433: swap           
        //   434: aastore        
        //   435: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_P:([Ljava/lang/Object;)Z
        //   438: lload           5
        //   440: lconst_0       
        //   441: lcmp           
        //   442: iflt            582
        //   445: iload           23
        //   447: ifeq            571
        //   450: goto            457
        //   453: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   456: athrow         
        //   457: ifeq            563
        //   460: goto            467
        //   463: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   466: athrow         
        //   467: aload           8
        //   469: aload           4
        //   471: iload           24
        //   473: lload           13
        //   475: iload           9
        //   477: iconst_4       
        //   478: anewarray       Ljava/lang/Object;
        //   481: dup_x1         
        //   482: swap           
        //   483: new             Ljava/lang/Integer;
        //   486: dup_x1         
        //   487: swap           
        //   488: invokespecial   java/lang/Integer.<init>:(I)V
        //   491: iconst_3       
        //   492: swap           
        //   493: aastore        
        //   494: dup_x2         
        //   495: dup_x2         
        //   496: pop            
        //   497: new             Ljava/lang/Long;
        //   500: dup_x2         
        //   501: dup_x2         
        //   502: pop            
        //   503: invokespecial   java/lang/Long.<init>:(J)V
        //   506: iconst_2       
        //   507: swap           
        //   508: aastore        
        //   509: dup_x1         
        //   510: swap           
        //   511: new             Ljava/lang/Integer;
        //   514: dup_x1         
        //   515: swap           
        //   516: invokespecial   java/lang/Integer.<init>:(I)V
        //   519: iconst_1       
        //   520: swap           
        //   521: aastore        
        //   522: dup_x1         
        //   523: swap           
        //   524: iconst_0       
        //   525: swap           
        //   526: aastore        
        //   527: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_y:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   530: pop            
        //   531: iload           24
        //   533: iload           9
        //   535: iconst_2       
        //   536: imul           
        //   537: iadd           
        //   538: istore          24
        //   540: aload           8
        //   542: iconst_0       
        //   543: anewarray       Ljava/lang/Object;
        //   546: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_e:([Ljava/lang/Object;)I
        //   549: istore          26
        //   551: iload           23
        //   553: lload           5
        //   555: lconst_0       
        //   556: lcmp           
        //   557: ifle            568
        //   560: ifne            180
        //   563: iconst_0       
        //   564: istore          25
        //   566: iload           24
        //   568: iload           9
        //   570: iadd           
        //   571: istore          24
        //   573: lload           5
        //   575: lconst_0       
        //   576: lcmp           
        //   577: ifle            633
        //   580: iload           23
        //   582: ifne            180
        //   585: aload           8
        //   587: aload           4
        //   589: iload           24
        //   591: iinc            24, 1
        //   594: caload         
        //   595: lload           19
        //   597: iconst_2       
        //   598: anewarray       Ljava/lang/Object;
        //   601: dup_x2         
        //   602: dup_x2         
        //   603: pop            
        //   604: new             Ljava/lang/Long;
        //   607: dup_x2         
        //   608: dup_x2         
        //   609: pop            
        //   610: invokespecial   java/lang/Long.<init>:(J)V
        //   613: iconst_1       
        //   614: swap           
        //   615: aastore        
        //   616: dup_x1         
        //   617: swap           
        //   618: new             Ljava/lang/Integer;
        //   621: dup_x1         
        //   622: swap           
        //   623: invokespecial   java/lang/Integer.<init>:(I)V
        //   626: iconst_0       
        //   627: swap           
        //   628: aastore        
        //   629: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   632: pop            
        //   633: aload           8
        //   635: iconst_0       
        //   636: anewarray       Ljava/lang/Object;
        //   639: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_e:([Ljava/lang/Object;)I
        //   642: istore          26
        //   644: iload           23
        //   646: lload           5
        //   648: lconst_0       
        //   649: lcmp           
        //   650: ifle            182
        //   653: ifne            180
        //   656: aload_0        
        //   657: iconst_0       
        //   658: anewarray       Ljava/lang/Object;
        //   661: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_K:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //   664: lload           15
        //   666: aload           4
        //   668: iload           24
        //   670: iload           7
        //   672: iload_2        
        //   673: iconst_5       
        //   674: anewarray       Ljava/lang/Object;
        //   677: dup_x1         
        //   678: swap           
        //   679: new             Ljava/lang/Integer;
        //   682: dup_x1         
        //   683: swap           
        //   684: invokespecial   java/lang/Integer.<init>:(I)V
        //   687: iconst_4       
        //   688: swap           
        //   689: aastore        
        //   690: dup_x1         
        //   691: swap           
        //   692: new             Ljava/lang/Integer;
        //   695: dup_x1         
        //   696: swap           
        //   697: invokespecial   java/lang/Integer.<init>:(I)V
        //   700: iconst_3       
        //   701: swap           
        //   702: aastore        
        //   703: dup_x1         
        //   704: swap           
        //   705: new             Ljava/lang/Integer;
        //   708: dup_x1         
        //   709: swap           
        //   710: invokespecial   java/lang/Integer.<init>:(I)V
        //   713: iconst_2       
        //   714: swap           
        //   715: aastore        
        //   716: dup_x1         
        //   717: swap           
        //   718: iconst_1       
        //   719: swap           
        //   720: aastore        
        //   721: dup_x2         
        //   722: dup_x2         
        //   723: pop            
        //   724: new             Ljava/lang/Long;
        //   727: dup_x2         
        //   728: dup_x2         
        //   729: pop            
        //   730: invokespecial   java/lang/Long.<init>:(J)V
        //   733: iconst_0       
        //   734: swap           
        //   735: aastore        
        //   736: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //   739: istore          27
        //   741: iload           27
        //   743: iload           23
        //   745: lload           5
        //   747: lconst_0       
        //   748: lcmp           
        //   749: iflt            870
        //   752: ifeq            868
        //   755: ifle            866
        //   758: goto            765
        //   761: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   764: athrow         
        //   765: aload_0        
        //   766: lload           11
        //   768: aload_3        
        //   769: aload           8
        //   771: iconst_0       
        //   772: lload           21
        //   774: iload           26
        //   776: iconst_3       
        //   777: anewarray       Ljava/lang/Object;
        //   780: dup_x1         
        //   781: swap           
        //   782: new             Ljava/lang/Integer;
        //   785: dup_x1         
        //   786: swap           
        //   787: invokespecial   java/lang/Integer.<init>:(I)V
        //   790: iconst_2       
        //   791: swap           
        //   792: aastore        
        //   793: dup_x2         
        //   794: dup_x2         
        //   795: pop            
        //   796: new             Ljava/lang/Long;
        //   799: dup_x2         
        //   800: dup_x2         
        //   801: pop            
        //   802: invokespecial   java/lang/Long.<init>:(J)V
        //   805: iconst_1       
        //   806: swap           
        //   807: aastore        
        //   808: dup_x1         
        //   809: swap           
        //   810: new             Ljava/lang/Integer;
        //   813: dup_x1         
        //   814: swap           
        //   815: invokespecial   java/lang/Integer.<init>:(I)V
        //   818: iconst_0       
        //   819: swap           
        //   820: aastore        
        //   821: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //   824: iconst_3       
        //   825: anewarray       Ljava/lang/Object;
        //   828: dup_x1         
        //   829: swap           
        //   830: iconst_2       
        //   831: swap           
        //   832: aastore        
        //   833: dup_x1         
        //   834: swap           
        //   835: iconst_1       
        //   836: swap           
        //   837: aastore        
        //   838: dup_x2         
        //   839: dup_x2         
        //   840: pop            
        //   841: new             Ljava/lang/Long;
        //   844: dup_x2         
        //   845: dup_x2         
        //   846: pop            
        //   847: invokespecial   java/lang/Long.<init>:(J)V
        //   850: iconst_0       
        //   851: swap           
        //   852: aastore        
        //   853: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_l:([Ljava/lang/Object;)V
        //   856: iload           24
        //   858: iload           27
        //   860: iadd           
        //   861: ireturn        
        //   862: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   865: athrow         
        //   866: iload           9
        //   868: iload           23
        //   870: ifeq            1102
        //   873: ifle            1019
        //   876: goto            883
        //   879: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   882: athrow         
        //   883: aload_0        
        //   884: aload           4
        //   886: iload           24
        //   888: iload_2        
        //   889: iload           10
        //   891: iload           9
        //   893: lload           17
        //   895: bipush          6
        //   897: anewarray       Ljava/lang/Object;
        //   900: dup_x2         
        //   901: dup_x2         
        //   902: pop            
        //   903: new             Ljava/lang/Long;
        //   906: dup_x2         
        //   907: dup_x2         
        //   908: pop            
        //   909: invokespecial   java/lang/Long.<init>:(J)V
        //   912: iconst_5       
        //   913: swap           
        //   914: aastore        
        //   915: dup_x1         
        //   916: swap           
        //   917: new             Ljava/lang/Integer;
        //   920: dup_x1         
        //   921: swap           
        //   922: invokespecial   java/lang/Integer.<init>:(I)V
        //   925: iconst_4       
        //   926: swap           
        //   927: aastore        
        //   928: dup_x1         
        //   929: swap           
        //   930: new             Ljava/lang/Integer;
        //   933: dup_x1         
        //   934: swap           
        //   935: invokespecial   java/lang/Integer.<init>:(I)V
        //   938: iconst_3       
        //   939: swap           
        //   940: aastore        
        //   941: dup_x1         
        //   942: swap           
        //   943: new             Ljava/lang/Integer;
        //   946: dup_x1         
        //   947: swap           
        //   948: invokespecial   java/lang/Integer.<init>:(I)V
        //   951: iconst_2       
        //   952: swap           
        //   953: aastore        
        //   954: dup_x1         
        //   955: swap           
        //   956: new             Ljava/lang/Integer;
        //   959: dup_x1         
        //   960: swap           
        //   961: invokespecial   java/lang/Integer.<init>:(I)V
        //   964: iconst_1       
        //   965: swap           
        //   966: aastore        
        //   967: dup_x1         
        //   968: swap           
        //   969: iconst_0       
        //   970: swap           
        //   971: aastore        
        //   972: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_P:([Ljava/lang/Object;)Z
        //   975: iload           23
        //   977: ifeq            1102
        //   980: goto            987
        //   983: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   986: athrow         
        //   987: ifeq            1019
        //   990: goto            997
        //   993: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   996: athrow         
        //   997: iconst_1       
        //   998: istore          25
        //  1000: iload           24
        //  1002: iload           9
        //  1004: iadd           
        //  1005: istore          24
        //  1007: iload           23
        //  1009: lload           5
        //  1011: lconst_0       
        //  1012: lcmp           
        //  1013: ifle            182
        //  1016: ifne            180
        //  1019: aload_0        
        //  1020: iconst_0       
        //  1021: anewarray       Ljava/lang/Object;
        //  1024: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_R:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //  1027: lload           15
        //  1029: aload           4
        //  1031: iload           24
        //  1033: iload           7
        //  1035: iload_2        
        //  1036: iconst_5       
        //  1037: anewarray       Ljava/lang/Object;
        //  1040: dup_x1         
        //  1041: swap           
        //  1042: new             Ljava/lang/Integer;
        //  1045: dup_x1         
        //  1046: swap           
        //  1047: invokespecial   java/lang/Integer.<init>:(I)V
        //  1050: iconst_4       
        //  1051: swap           
        //  1052: aastore        
        //  1053: dup_x1         
        //  1054: swap           
        //  1055: new             Ljava/lang/Integer;
        //  1058: dup_x1         
        //  1059: swap           
        //  1060: invokespecial   java/lang/Integer.<init>:(I)V
        //  1063: iconst_3       
        //  1064: swap           
        //  1065: aastore        
        //  1066: dup_x1         
        //  1067: swap           
        //  1068: new             Ljava/lang/Integer;
        //  1071: dup_x1         
        //  1072: swap           
        //  1073: invokespecial   java/lang/Integer.<init>:(I)V
        //  1076: iconst_2       
        //  1077: swap           
        //  1078: aastore        
        //  1079: dup_x1         
        //  1080: swap           
        //  1081: iconst_1       
        //  1082: swap           
        //  1083: aastore        
        //  1084: dup_x2         
        //  1085: dup_x2         
        //  1086: pop            
        //  1087: new             Ljava/lang/Long;
        //  1090: dup_x2         
        //  1091: dup_x2         
        //  1092: pop            
        //  1093: invokespecial   java/lang/Long.<init>:(J)V
        //  1096: iconst_0       
        //  1097: swap           
        //  1098: aastore        
        //  1099: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //  1102: istore          28
        //  1104: iload           28
        //  1106: iload           23
        //  1108: ifeq            1223
        //  1111: ifle            1140
        //  1114: goto            1121
        //  1117: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1120: athrow         
        //  1121: iload           24
        //  1123: iload           28
        //  1125: iadd           
        //  1126: istore          24
        //  1128: iload           23
        //  1130: lload           5
        //  1132: lconst_0       
        //  1133: lcmp           
        //  1134: ifle            182
        //  1137: ifne            180
        //  1140: aload_0        
        //  1141: iconst_0       
        //  1142: anewarray       Ljava/lang/Object;
        //  1145: invokevirtual   ac/vulcan/anticheat/Vulcan_s8.Vulcan_j:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QN;
        //  1148: lload           15
        //  1150: aload           4
        //  1152: iload           24
        //  1154: iload           7
        //  1156: iload_2        
        //  1157: iconst_5       
        //  1158: anewarray       Ljava/lang/Object;
        //  1161: dup_x1         
        //  1162: swap           
        //  1163: new             Ljava/lang/Integer;
        //  1166: dup_x1         
        //  1167: swap           
        //  1168: invokespecial   java/lang/Integer.<init>:(I)V
        //  1171: iconst_4       
        //  1172: swap           
        //  1173: aastore        
        //  1174: dup_x1         
        //  1175: swap           
        //  1176: new             Ljava/lang/Integer;
        //  1179: dup_x1         
        //  1180: swap           
        //  1181: invokespecial   java/lang/Integer.<init>:(I)V
        //  1184: iconst_3       
        //  1185: swap           
        //  1186: aastore        
        //  1187: dup_x1         
        //  1188: swap           
        //  1189: new             Ljava/lang/Integer;
        //  1192: dup_x1         
        //  1193: swap           
        //  1194: invokespecial   java/lang/Integer.<init>:(I)V
        //  1197: iconst_2       
        //  1198: swap           
        //  1199: aastore        
        //  1200: dup_x1         
        //  1201: swap           
        //  1202: iconst_1       
        //  1203: swap           
        //  1204: aastore        
        //  1205: dup_x2         
        //  1206: dup_x2         
        //  1207: pop            
        //  1208: new             Ljava/lang/Long;
        //  1211: dup_x2         
        //  1212: dup_x2         
        //  1213: pop            
        //  1214: invokespecial   java/lang/Long.<init>:(J)V
        //  1217: iconst_0       
        //  1218: swap           
        //  1219: aastore        
        //  1220: invokevirtual   ac/vulcan/anticheat/Vulcan_QN.Vulcan_K:([Ljava/lang/Object;)I
        //  1223: istore          29
        //  1225: iload           29
        //  1227: lload           5
        //  1229: lconst_0       
        //  1230: lcmp           
        //  1231: iflt            1393
        //  1234: iload           23
        //  1236: ifeq            1389
        //  1239: ifle            1332
        //  1242: goto            1249
        //  1245: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //  1248: athrow         
        //  1249: aload           8
        //  1251: aload           4
        //  1253: iload           24
        //  1255: lload           13
        //  1257: iload           29
        //  1259: iconst_4       
        //  1260: anewarray       Ljava/lang/Object;
        //  1263: dup_x1         
        //  1264: swap           
        //  1265: new             Ljava/lang/Integer;
        //  1268: dup_x1         
        //  1269: swap           
        //  1270: invokespecial   java/lang/Integer.<init>:(I)V
        //  1273: iconst_3       
        //  1274: swap           
        //  1275: aastore        
        //  1276: dup_x2         
        //  1277: dup_x2         
        //  1278: pop            
        //  1279: new             Ljava/lang/Long;
        //  1282: dup_x2         
        //  1283: dup_x2         
        //  1284: pop            
        //  1285: invokespecial   java/lang/Long.<init>:(J)V
        //  1288: iconst_2       
        //  1289: swap           
        //  1290: aastore        
        //  1291: dup_x1         
        //  1292: swap           
        //  1293: new             Ljava/lang/Integer;
        //  1296: dup_x1         
        //  1297: swap           
        //  1298: invokespecial   java/lang/Integer.<init>:(I)V
        //  1301: iconst_1       
        //  1302: swap           
        //  1303: aastore        
        //  1304: dup_x1         
        //  1305: swap           
        //  1306: iconst_0       
        //  1307: swap           
        //  1308: aastore        
        //  1309: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_y:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1312: pop            
        //  1313: iload           24
        //  1315: iload           29
        //  1317: iadd           
        //  1318: istore          24
        //  1320: lload           5
        //  1322: lconst_0       
        //  1323: lcmp           
        //  1324: iflt            1380
        //  1327: iload           23
        //  1329: ifne            180
        //  1332: aload           8
        //  1334: aload           4
        //  1336: iload           24
        //  1338: iinc            24, 1
        //  1341: caload         
        //  1342: lload           19
        //  1344: iconst_2       
        //  1345: anewarray       Ljava/lang/Object;
        //  1348: dup_x2         
        //  1349: dup_x2         
        //  1350: pop            
        //  1351: new             Ljava/lang/Long;
        //  1354: dup_x2         
        //  1355: dup_x2         
        //  1356: pop            
        //  1357: invokespecial   java/lang/Long.<init>:(J)V
        //  1360: iconst_1       
        //  1361: swap           
        //  1362: aastore        
        //  1363: dup_x1         
        //  1364: swap           
        //  1365: new             Ljava/lang/Integer;
        //  1368: dup_x1         
        //  1369: swap           
        //  1370: invokespecial   java/lang/Integer.<init>:(I)V
        //  1373: iconst_0       
        //  1374: swap           
        //  1375: aastore        
        //  1376: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1379: pop            
        //  1380: aload           8
        //  1382: iconst_0       
        //  1383: anewarray       Ljava/lang/Object;
        //  1386: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_e:([Ljava/lang/Object;)I
        //  1389: istore          26
        //  1391: iload           23
        //  1393: ifne            180
        //  1396: aload_0        
        //  1397: lload           11
        //  1399: aload_3        
        //  1400: aload           8
        //  1402: iconst_0       
        //  1403: lload           21
        //  1405: iload           26
        //  1407: iconst_3       
        //  1408: anewarray       Ljava/lang/Object;
        //  1411: dup_x1         
        //  1412: swap           
        //  1413: new             Ljava/lang/Integer;
        //  1416: dup_x1         
        //  1417: swap           
        //  1418: invokespecial   java/lang/Integer.<init>:(I)V
        //  1421: iconst_2       
        //  1422: swap           
        //  1423: aastore        
        //  1424: dup_x2         
        //  1425: dup_x2         
        //  1426: pop            
        //  1427: new             Ljava/lang/Long;
        //  1430: dup_x2         
        //  1431: dup_x2         
        //  1432: pop            
        //  1433: invokespecial   java/lang/Long.<init>:(J)V
        //  1436: iconst_1       
        //  1437: swap           
        //  1438: aastore        
        //  1439: dup_x1         
        //  1440: swap           
        //  1441: new             Ljava/lang/Integer;
        //  1444: dup_x1         
        //  1445: swap           
        //  1446: invokespecial   java/lang/Integer.<init>:(I)V
        //  1449: iconst_0       
        //  1450: swap           
        //  1451: aastore        
        //  1452: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_k:([Ljava/lang/Object;)Ljava/lang/String;
        //  1455: iconst_3       
        //  1456: anewarray       Ljava/lang/Object;
        //  1459: dup_x1         
        //  1460: swap           
        //  1461: iconst_2       
        //  1462: swap           
        //  1463: aastore        
        //  1464: dup_x1         
        //  1465: swap           
        //  1466: iconst_1       
        //  1467: swap           
        //  1468: aastore        
        //  1469: dup_x2         
        //  1470: dup_x2         
        //  1471: pop            
        //  1472: new             Ljava/lang/Long;
        //  1475: dup_x2         
        //  1476: dup_x2         
        //  1477: pop            
        //  1478: invokespecial   java/lang/Long.<init>:(J)V
        //  1481: iconst_0       
        //  1482: swap           
        //  1483: aastore        
        //  1484: invokespecial   ac/vulcan/anticheat/Vulcan_s8.Vulcan_l:([Ljava/lang/Object;)V
        //  1487: lload           5
        //  1489: lconst_0       
        //  1490: lcmp           
        //  1491: ifle            186
        //  1494: iconst_m1      
        //  1495: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  153    163    166    170    Ljava/util/NoSuchElementException;
        //  186    205    208    212    Ljava/util/NoSuchElementException;
        //  200    215    218    222    Ljava/util/NoSuchElementException;
        //  212    326    329    333    Ljava/util/NoSuchElementException;
        //  222    336    339    343    Ljava/util/NoSuchElementException;
        //  333    450    453    457    Ljava/util/NoSuchElementException;
        //  343    460    463    467    Ljava/util/NoSuchElementException;
        //  741    758    761    765    Ljava/util/NoSuchElementException;
        //  755    862    862    866    Ljava/util/NoSuchElementException;
        //  868    876    879    883    Ljava/util/NoSuchElementException;
        //  873    980    983    987    Ljava/util/NoSuchElementException;
        //  883    990    993    997    Ljava/util/NoSuchElementException;
        //  1104   1114   1117   1121   Ljava/util/NoSuchElementException;
        //  1225   1242   1245   1249   Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0202:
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
    
    private boolean Vulcan_P(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [C
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore          7
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore          5
        //    31: dup            
        //    32: iconst_3       
        //    33: aaload         
        //    34: checkcast       Ljava/lang/Integer;
        //    37: invokevirtual   java/lang/Integer.intValue:()I
        //    40: istore_2       
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Ljava/lang/Integer;
        //    47: invokevirtual   java/lang/Integer.intValue:()I
        //    50: istore          8
        //    52: dup            
        //    53: iconst_5       
        //    54: aaload         
        //    55: checkcast       Ljava/lang/Long;
        //    58: invokevirtual   java/lang/Long.longValue:()J
        //    61: lstore_3       
        //    62: pop            
        //    63: getstatic       ac/vulcan/anticheat/Vulcan_s8.a:J
        //    66: lload_3        
        //    67: lxor           
        //    68: lstore_3       
        //    69: invokestatic    ac/vulcan/anticheat/Vulcan__R.Vulcan_U:()I
        //    72: iconst_0       
        //    73: istore          10
        //    75: istore          9
        //    77: iload           10
        //    79: iload           8
        //    81: if_icmpge       190
        //    84: iload           7
        //    86: iload           10
        //    88: iadd           
        //    89: iload           9
        //    91: lload_3        
        //    92: lconst_0       
        //    93: lcmp           
        //    94: ifle            102
        //    97: ifne            197
        //   100: iload           9
        //   102: ifne            181
        //   105: goto            112
        //   108: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: lload_3        
        //   113: lconst_0       
        //   114: lcmp           
        //   115: ifle            174
        //   118: iload           5
        //   120: if_icmpge       173
        //   123: goto            130
        //   126: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   129: athrow         
        //   130: aload           6
        //   132: iload           7
        //   134: iload           10
        //   136: iadd           
        //   137: caload         
        //   138: iload           9
        //   140: ifne            181
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: lload_3        
        //   151: lconst_0       
        //   152: lcmp           
        //   153: iflt            187
        //   156: aload           6
        //   158: iload_2        
        //   159: iload           10
        //   161: iadd           
        //   162: caload         
        //   163: if_icmpeq       182
        //   166: goto            173
        //   169: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   172: athrow         
        //   173: iconst_0       
        //   174: goto            181
        //   177: invokestatic    ac/vulcan/anticheat/Vulcan_s8.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   180: athrow         
        //   181: ireturn        
        //   182: iinc            10, 1
        //   185: iload           9
        //   187: ifeq            77
        //   190: lload_3        
        //   191: lconst_0       
        //   192: lcmp           
        //   193: iflt            84
        //   196: iconst_1       
        //   197: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  84     105    108    112    Ljava/util/NoSuchElementException;
        //  100    123    126    130    Ljava/util/NoSuchElementException;
        //  112    143    146    150    Ljava/util/NoSuchElementException;
        //  130    166    169    173    Ljava/util/NoSuchElementException;
        //  150    174    177    181    Ljava/util/NoSuchElementException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
    
    public Vulcan_QN Vulcan_K(final Object[] array) {
        return this.Vulcan_j;
    }
    
    public Vulcan_s8 Vulcan_p(final Object[] array) {
        final Vulcan_QN vulcan_j = (Vulcan_QN)array[0];
        final long n = Vulcan_s8.a ^ (long)array[1];
        try {
            if (vulcan_j == null) {
                this.Vulcan_j = Vulcan_QN.Vulcan_x(new Object[0]);
                return this;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        this.Vulcan_j = vulcan_j;
        return this;
    }
    
    public Vulcan_s8 Vulcan_q(final Object[] array) {
        return this.Vulcan_p(new Object[] { Vulcan_QN.Vulcan_u(new Object[] { new Integer((int)array[0]) }), new Long(Vulcan_s8.a ^ (long)array[1] ^ 0x33AFAB321669L) });
    }
    
    public Vulcan_s8 Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_s8.a ^ longValue;
        return this.Vulcan_p(new Object[] { Vulcan_QN.Vulcan_z(new Object[] { new Long(n ^ 0x2316DC85889BL), s }), new Long(n ^ 0x6DD4D621781EL) });
    }
    
    public Vulcan_QN Vulcan_P(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public Vulcan_s8 Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QN vulcan_f = (Vulcan_QN)array[1];
        final long n = Vulcan_s8.a ^ longValue;
        try {
            if (vulcan_f != null) {
                this.Vulcan_f = vulcan_f;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        return this;
    }
    
    public Vulcan_s8 Vulcan_m(final Object[] array) {
        return this.Vulcan_f(new Object[] { new Long(Vulcan_s8.a ^ (long)array[0] ^ 0x2E24338371B4L), Vulcan_QN.Vulcan_u(new Object[] { new Integer((int)array[1]) }) });
    }
    
    public Vulcan_QN Vulcan_R(final Object[] array) {
        return this.Vulcan_X;
    }
    
    public Vulcan_s8 Vulcan_W(final Object[] array) {
        final Vulcan_QN vulcan_X = (Vulcan_QN)array[0];
        final long n = Vulcan_s8.a ^ (long)array[1];
        try {
            if (vulcan_X != null) {
                this.Vulcan_X = vulcan_X;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        return this;
    }
    
    public Vulcan_s8 Vulcan_x(final Object[] array) {
        return this.Vulcan_W(new Object[] { Vulcan_QN.Vulcan_u(new Object[] { new Integer((int)array[0]) }), new Long(Vulcan_s8.a ^ (long)array[1] ^ 0x65F8F2916F70L) });
    }
    
    public Vulcan_QN Vulcan_j(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public Vulcan_s8 Vulcan_A(final Object[] array) {
        final Vulcan_QN vulcan_A = (Vulcan_QN)array[0];
        final long n = Vulcan_s8.a ^ (long)array[1];
        try {
            if (vulcan_A != null) {
                this.Vulcan_A = vulcan_A;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        return this;
    }
    
    public boolean Vulcan_b(final Object[] array) {
        return this.Vulcan_V;
    }
    
    public Vulcan_s8 Vulcan_E(final Object[] array) {
        this.Vulcan_V = (boolean)array[0];
        return this;
    }
    
    public boolean Vulcan_w(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public Vulcan_s8 Vulcan_O(final Object[] array) {
        this.Vulcan_T = (boolean)array[0];
        return this;
    }
    
    public String Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (this.Vulcan_G == null) {
                return null;
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        return new String(this.Vulcan_G);
    }
    
    public Object clone() {
        final long value = Vulcan_s8.a ^ 0x7BCC2BE90FE3L ^ 0x6C8B49F5B31AL;
        try {
            return this.Vulcan_B(new Object[] { new Long(value) });
        }
        catch (final CloneNotSupportedException ex) {
            return null;
        }
    }
    
    Object Vulcan_B(final Object[] array) {
        final long n = Vulcan_s8.a ^ (long)array[0];
        final int vulcan_U = Vulcan__R.Vulcan_U();
        final Vulcan_s8 vulcan_s8 = (Vulcan_s8)super.clone();
        final int n2 = vulcan_U;
        Label_0052: {
            Vulcan_s8 vulcan_s9;
            try {
                final Vulcan_s8 vulcan_s10;
                vulcan_s9 = (vulcan_s10 = vulcan_s8);
                if (n2 != 0) {
                    return vulcan_s10;
                }
                final char[] array2 = vulcan_s9.Vulcan_G;
                if (array2 != null) {
                    break Label_0052;
                }
                break Label_0052;
            }
            catch (final CloneNotSupportedException ex) {
                throw a(ex);
            }
            try {
                final char[] array2 = vulcan_s9.Vulcan_G;
                if (array2 != null) {
                    vulcan_s8.Vulcan_G = vulcan_s8.Vulcan_G.clone();
                }
            }
            catch (final CloneNotSupportedException ex2) {
                throw a(ex2);
            }
        }
        vulcan_s8.Vulcan_Q(new Object[0]);
        return vulcan_s8;
    }
    
    public String toString() {
        final long value = Vulcan_s8.a ^ 0x3488407C7634L ^ 0x5338E759E4EBL;
        try {
            if (this.Vulcan_m == null) {
                return Vulcan_s8.b[4];
            }
        }
        catch (final NoSuchElementException ex) {
            throw a(ex);
        }
        return Vulcan_s8.b[2] + this.Vulcan_B(new Object[] { new Long(value) });
    }
    
    static {
        a = Vulcan_a.a(3582389268204629217L, -4300065186653009010L, null).a(272528006471439L);
        final long n = Vulcan_s8.a ^ 0x3F61DCCE7BB2L;
        final long n2 = n ^ 0x4AFC62CE68DBL;
        final long n3 = n ^ 0x1A824C1B44C0L;
        final long n4 = n ^ 0x56EF8FC3280FL;
        final long n5 = n ^ 0x6C2B1CC5279BL;
        final String[] b2 = new String[5];
        int n6 = 0;
        final String s;
        final int length = (s = "Y\u000bF\u0004V\u0006fYNGB\fS\u007fZ\u0001@X\u001aB\u0014K\nV\u0004V\u0006fYNGB\fS\u007fZ\u0001@X\u001aB\fy\u001a@x\u0010MjD\u0007HI\r").length();
        int char1 = 20;
        int index = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 45);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n10 = 0;
            while (true) {
                Label_0211: {
                    if (length2 > 1) {
                        break Label_0211;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c = charArray[n8];
                        charArray[n9] = (char)(c ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 7;
                            case 1 -> 67;
                            case 2 -> 31;
                            case 3 -> 1;
                            case 4 -> 82;
                            case 5 -> 11;
                            default -> 34;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length2 > n10) {
                    continue;
                }
                break;
            }
            b2[n6++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "\u0012A\u0015\tC\tmI\u0004\u0011\u0015\u0015\u0019+\u0013Q\b\u0016Z\u001e1\u0005@\u001f3P\n2Z\u0007 \u000eM\u0002\u0003G7+\u000fPX\u0012Z\u0007 \u000eM\u0002\u0003QL<\u0005P%").length();
        int char2 = 23;
        int index2 = -1;
        while (true) {
            int n14;
            int n13;
            final int n12 = n13 = (n14 = 103);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n15 = 0;
            while (true) {
                Label_0407: {
                    if (length4 > 1) {
                        break Label_0407;
                    }
                    n14 = (n13 = n15);
                    do {
                        final char c2 = charArray2[n13];
                        charArray2[n14] = (char)(c2 ^ (n12 ^ switch (n15 % 7) {
                            case 0 -> 7;
                            case 1 -> 67;
                            case 2 -> 31;
                            case 3 -> 1;
                            case 4 -> 82;
                            case 5 -> 11;
                            default -> 34;
                        }));
                        ++n15;
                    } while (n12 == 0);
                }
                if (length4 > n15) {
                    continue;
                }
                break;
            }
            b2[n6++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
        (Vulcan_l = new Vulcan_s8()).Vulcan_p(new Object[] { Vulcan_QN.Vulcan_B(new Object[0]), new Long(n2) });
        Vulcan_s8.Vulcan_l.Vulcan_f(new Object[] { new Long(n4), Vulcan_QN.Vulcan_G(new Object[0]) });
        Vulcan_s8.Vulcan_l.Vulcan_W(new Object[] { Vulcan_QN.Vulcan_x(new Object[0]), new Long(n3) });
        Vulcan_s8.Vulcan_l.Vulcan_A(new Object[] { Vulcan_QN.Vulcan_h(new Object[0]), new Long(n5) });
        Vulcan_s8.Vulcan_l.Vulcan_E(new Object[] { new Boolean(false) });
        Vulcan_s8.Vulcan_l.Vulcan_O(new Object[] { new Boolean(false) });
        (Vulcan_x = new Vulcan_s8()).Vulcan_p(new Object[] { Vulcan_QN.Vulcan_k(new Object[0]), new Long(n2) });
        Vulcan_s8.Vulcan_x.Vulcan_f(new Object[] { new Long(n4), Vulcan_QN.Vulcan_G(new Object[0]) });
        Vulcan_s8.Vulcan_x.Vulcan_W(new Object[] { Vulcan_QN.Vulcan_x(new Object[0]), new Long(n3) });
        Vulcan_s8.Vulcan_x.Vulcan_A(new Object[] { Vulcan_QN.Vulcan_h(new Object[0]), new Long(n5) });
        Vulcan_s8.Vulcan_x.Vulcan_E(new Object[] { new Boolean(false) });
        Vulcan_s8.Vulcan_x.Vulcan_O(new Object[] { new Boolean(false) });
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
