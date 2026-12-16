// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.reflect.InvocationTargetException;
import me.frep.vulcan.spigot.Vulcan_u;

public abstract class Vulcan_sw extends Vulcan_sQ
{
    private static final long serialVersionUID = -7129650521543789085L;
    private final int Vulcan_i;
    private static final long b;
    private static final String[] d;
    
    protected Vulcan_sw(final String s, final int vulcan_i) {
        super(s);
        this.Vulcan_i = vulcan_i;
    }
    
    protected static Vulcan_sQ Vulcan_h(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Class;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: dup            
        //    19: iconst_2       
        //    20: aaload         
        //    21: checkcast       Ljava/lang/Integer;
        //    24: invokevirtual   java/lang/Integer.intValue:()I
        //    27: istore          4
        //    29: pop            
        //    30: getstatic       ac/vulcan/anticheat/Vulcan_sw.b:J
        //    33: lload_1        
        //    34: lxor           
        //    35: lstore_1       
        //    36: lload_1        
        //    37: dup2           
        //    38: ldc2_w          13678215229119
        //    41: lxor           
        //    42: lstore          5
        //    44: pop2           
        //    45: invokestatic    ac/vulcan/anticheat/Vulcan_sQ.Vulcan_a:()Z
        //    48: istore          7
        //    50: aload_3        
        //    51: iload           7
        //    53: ifne            84
        //    56: ifnonnull       83
        //    59: goto            66
        //    62: invokestatic    ac/vulcan/anticheat/Vulcan_sw.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    65: athrow         
        //    66: new             Ljava/lang/IllegalArgumentException;
        //    69: dup            
        //    70: getstatic       ac/vulcan/anticheat/Vulcan_sw.d:[Ljava/lang/String;
        //    73: iconst_0       
        //    74: aaload         
        //    75: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    78: athrow         
        //    79: invokestatic    ac/vulcan/anticheat/Vulcan_sw.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //    82: athrow         
        //    83: aload_3        
        //    84: lload           5
        //    86: iconst_2       
        //    87: anewarray       Ljava/lang/Object;
        //    90: dup_x2         
        //    91: dup_x2         
        //    92: pop            
        //    93: new             Ljava/lang/Long;
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: invokespecial   java/lang/Long.<init>:(J)V
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x1         
        //   106: swap           
        //   107: iconst_0       
        //   108: swap           
        //   109: aastore        
        //   110: invokestatic    ac/vulcan/anticheat/Vulcan_sQ.Vulcan_o:([Ljava/lang/Object;)Ljava/util/List;
        //   113: astore          8
        //   115: aload           8
        //   117: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   122: astore          9
        //   124: aload           9
        //   126: invokeinterface java/util/Iterator.hasNext:()Z
        //   131: ifeq            199
        //   134: aload           9
        //   136: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   141: checkcast       Lac/vulcan/anticheat/Vulcan_sw;
        //   144: astore          10
        //   146: aload           10
        //   148: iload           7
        //   150: lload_1        
        //   151: lconst_0       
        //   152: lcmp           
        //   153: ifle            160
        //   156: ifne            193
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   ac/vulcan/anticheat/Vulcan_sw.Vulcan_u:([Ljava/lang/Object;)I
        //   166: lload_1        
        //   167: lconst_0       
        //   168: lcmp           
        //   169: ifle            196
        //   172: iload           4
        //   174: if_icmpne       194
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_sw.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   183: athrow         
        //   184: aload           10
        //   186: goto            193
        //   189: invokestatic    ac/vulcan/anticheat/Vulcan_sw.a:(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
        //   192: athrow         
        //   193: areturn        
        //   194: iload           7
        //   196: ifeq            124
        //   199: aconst_null    
        //   200: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  50     59     62     66     Ljava/lang/IllegalArgumentException;
        //  56     79     79     83     Ljava/lang/IllegalArgumentException;
        //  146    177    180    184    Ljava/lang/IllegalArgumentException;
        //  159    186    189    193    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0160:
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
    
    public final int Vulcan_u(final Object[] array) {
        return this.Vulcan_i;
    }
    
    public int compareTo(final Object o) {
        final long n = Vulcan_sw.b ^ 0x11CFAB35F1AAL ^ 0x5E4E6F95083BL;
        final boolean vulcan_Y = Vulcan_sQ.Vulcan_Y();
        int equals = 0;
        Label_0107: {
            boolean b = false;
            Label_0079: {
                Class<?> clazz2 = null;
                Label_0068: {
                    Class<?> clazz = null;
                    Label_0046: {
                        Label_0045: {
                            try {
                                final Object o2 = o;
                                if (!vulcan_Y) {
                                    break Label_0046;
                                }
                                final Vulcan_sw vulcan_sw = this;
                                if (o == vulcan_sw) {
                                    return 0;
                                }
                                break Label_0045;
                            }
                            catch (final IllegalArgumentException ex) {
                                throw a(ex);
                            }
                            try {
                                final Vulcan_sw vulcan_sw = this;
                                if (o == vulcan_sw) {
                                    return 0;
                                }
                            }
                            catch (final IllegalArgumentException ex2) {
                                throw a(ex2);
                            }
                        }
                        final Object o2 = o;
                        try {
                            clazz = (clazz2 = o2.getClass());
                            if (!vulcan_Y) {
                                break Label_0079;
                            }
                            final Vulcan_sw vulcan_sw2 = this;
                            final Class<? extends Vulcan_sw> clazz3 = vulcan_sw2.getClass();
                            if (clazz != clazz3) {
                                break Label_0068;
                            }
                            return this.Vulcan_i - ((Vulcan_sw)o).Vulcan_i;
                        }
                        catch (final IllegalArgumentException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        final Vulcan_sw vulcan_sw2 = this;
                        final Class<? extends Vulcan_sw> clazz3 = vulcan_sw2.getClass();
                        if (clazz == clazz3) {
                            return this.Vulcan_i - ((Vulcan_sw)o).Vulcan_i;
                        }
                        clazz2 = o.getClass();
                    }
                    catch (final IllegalArgumentException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    b = ((equals = (clazz2.getName().equals(this.getClass().getName()) ? 1 : 0)) != 0);
                    if (!vulcan_Y) {
                        return equals;
                    }
                    if (b) {
                        break Label_0107;
                    }
                    throw new ClassCastException(Vulcan_sw.d[3] + Vulcan_H.Vulcan_m(new Object[] { new Long(n), o.getClass() }) + "'");
                }
                catch (final IllegalArgumentException ex5) {
                    throw a(ex5);
                }
            }
            try {
                if (!b) {
                    throw new ClassCastException(Vulcan_sw.d[3] + Vulcan_H.Vulcan_m(new Object[] { new Long(n), o.getClass() }) + "'");
                }
                equals = this.Vulcan_i - this.Vulcan_L(new Object[] { o });
            }
            catch (final IllegalArgumentException ex6) {
                throw a(ex6);
            }
        }
        return equals;
    }
    
    private int Vulcan_L(final Object[] array) {
        final Object obj = array[0];
        try {
            final Class<?> class1 = obj.getClass();
            final String s = Vulcan_sw.d[1];
            final Class[] parameterTypes = null;
            return (int)class1.getMethod(Vulcan_u.b(s, class1, parameterTypes), (Class[])parameterTypes).invoke(obj, (Object[])null);
        }
        catch (final NoSuchMethodException ex) {}
        catch (final IllegalAccessException ex2) {}
        catch (final InvocationTargetException ex3) {}
        throw new IllegalStateException(Vulcan_sw.d[2]);
    }
    
    public String toString() {
        final long value = Vulcan_sw.b ^ 0x177401A6600DL ^ 0x58F5C506999CL;
        final boolean vulcan_a = Vulcan_sQ.Vulcan_a();
        String vulcan_q = null;
        Label_0136: {
            try {
                vulcan_q = this.Vulcan_q;
                if (vulcan_a) {
                    return vulcan_q;
                }
                if (vulcan_q != null) {
                    break Label_0136;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            this.Vulcan_q = Vulcan_H.Vulcan_m(new Object[] { new Long(value), this.Vulcan_B(new Object[0]) }) + "[" + this.Vulcan_Y(new Object[0]) + "=" + this.Vulcan_u(new Object[0]) + "]";
        }
        final String vulcan_q2 = this.Vulcan_q;
        return vulcan_q;
    }
    
    static {
        b = Vulcan_a.a(-6835641878383474561L, -5209181098199909992L, null).a(124847039794220L);
        final String[] d2 = new String[4];
        int n = 0;
        final String s;
        final int length = (s = ";\r0g'\u000fi\u0002E\u0016+\u0003\u0012oO\b 4\u0016Ar\u0000\u0011u%\u0007Ar\u001a\t9\b\b\u0000!\u0011\u0003\ri\n").length();
        int char1 = 31;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 121);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 22;
                            case 1 -> 28;
                            case 2 -> 44;
                            case 3 -> 62;
                            case 4 -> 27;
                            case 5 -> 24;
                            default -> 101;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "k]ld\u0012B$P@is\u0012_#K\u0015mvBA)Q\u0016{\\cqWC)QA%r\\D!\u001fVivABl\u0018").length();
        int char2 = 22;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 41);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0368: {
                    if (length4 > 1) {
                        break Label_0368;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 22;
                            case 1 -> 28;
                            case 2 -> 44;
                            case 3 -> 62;
                            case 4 -> 27;
                            case 5 -> 24;
                            default -> 101;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            d2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        d = d2;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
