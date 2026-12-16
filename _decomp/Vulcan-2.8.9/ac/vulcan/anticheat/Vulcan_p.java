// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.io.Serializable;

public class Vulcan_p implements Serializable
{
    private static final long serialVersionUID = 5947847346149275958L;
    public static final Vulcan_p Vulcan_T;
    public static final Vulcan_p Vulcan_X;
    public static final Vulcan_p Vulcan_a;
    public static final Vulcan_p Vulcan_o;
    public static final Vulcan_p Vulcan_k;
    protected static final Map Vulcan_V;
    private final Set Vulcan_W;
    private static final long a;
    
    public static Vulcan_p Vulcan_Q(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_p.a ^ (long)array[1];
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        final Object value = Vulcan_p.Vulcan_V.get(s);
        final boolean b = vulcan_t;
        try {
            final Object o2;
            final Object o = o2 = value;
            if (!b) {
                return (Vulcan_p)o2;
            }
            if (o == null) {
                return new Vulcan_p(s);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Object o2 = value;
        return (Vulcan_p)o2;
    }
    
    public static Vulcan_p Vulcan_b(final Object[] array) {
        final String[] array2 = (String[])array[0];
        final long n = Vulcan_p.a ^ (long)array[1];
        try {
            if (array2 == null) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return new Vulcan_p(array2);
    }
    
    protected Vulcan_p(final String s) {
        final long value = Vulcan_p.a ^ 0x6982C235F682L ^ 0x635F94991BF8L;
        this.Vulcan_W = Collections.synchronizedSet(new HashSet<Object>());
        this.Vulcan_M(new Object[] { new Long(value), s });
    }
    
    protected Vulcan_p(final String[] array) {
        final long value = Vulcan_p.a ^ 0x59144CBFF0C8L ^ 0x53C91A131DB2L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        this.Vulcan_W = Collections.synchronizedSet(new HashSet<Object>());
        final boolean b = vulcan_t;
        final int length = array.length;
        int i = 0;
        while (i < length) {
            this.Vulcan_M(new Object[] { new Long(value), array[i] });
            ++i;
            if (!b) {
                break;
            }
        }
    }
    
    protected void Vulcan_M(final Object[] p0) {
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
        //    20: getstatic       ac/vulcan/anticheat/Vulcan_p.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: aload           4
        //    28: ifnonnull       36
        //    31: return         
        //    32: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    35: athrow         
        //    36: aload           4
        //    38: invokevirtual   java/lang/String.length:()I
        //    41: istore          5
        //    43: iconst_0       
        //    44: istore          6
        //    46: iload           6
        //    48: iload           5
        //    50: if_icmpge       435
        //    53: iload           5
        //    55: iload           6
        //    57: isub           
        //    58: istore          7
        //    60: iload           7
        //    62: iconst_4       
        //    63: lload_2        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            198
        //    69: if_icmplt       195
        //    72: aload           4
        //    74: iload           6
        //    76: invokevirtual   java/lang/String.charAt:(I)C
        //    79: bipush          94
        //    81: lload_2        
        //    82: lconst_0       
        //    83: lcmp           
        //    84: iflt            198
        //    87: if_icmpne       195
        //    90: goto            97
        //    93: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload           4
        //    99: iload           6
        //   101: iconst_2       
        //   102: iadd           
        //   103: invokevirtual   java/lang/String.charAt:(I)C
        //   106: bipush          45
        //   108: lload_2        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            198
        //   114: if_icmpne       195
        //   117: goto            124
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: getfield        ac/vulcan/anticheat/Vulcan_p.Vulcan_W:Ljava/util/Set;
        //   128: aload           4
        //   130: iload           6
        //   132: iconst_1       
        //   133: iadd           
        //   134: invokevirtual   java/lang/String.charAt:(I)C
        //   137: aload           4
        //   139: iload           6
        //   141: iconst_3       
        //   142: iadd           
        //   143: invokevirtual   java/lang/String.charAt:(I)C
        //   146: iconst_2       
        //   147: anewarray       Ljava/lang/Object;
        //   150: dup_x1         
        //   151: swap           
        //   152: new             Ljava/lang/Integer;
        //   155: dup_x1         
        //   156: swap           
        //   157: invokespecial   java/lang/Integer.<init>:(I)V
        //   160: iconst_1       
        //   161: swap           
        //   162: aastore        
        //   163: dup_x1         
        //   164: swap           
        //   165: new             Ljava/lang/Integer;
        //   168: dup_x1         
        //   169: swap           
        //   170: invokespecial   java/lang/Integer.<init>:(I)V
        //   173: iconst_0       
        //   174: swap           
        //   175: aastore        
        //   176: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_F:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QX;
        //   179: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   184: pop            
        //   185: iinc            6, 4
        //   188: goto            429
        //   191: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   194: athrow         
        //   195: iload           7
        //   197: iconst_3       
        //   198: lload_2        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: ifle            312
        //   204: if_icmplt       303
        //   207: aload           4
        //   209: iload           6
        //   211: iconst_1       
        //   212: iadd           
        //   213: invokevirtual   java/lang/String.charAt:(I)C
        //   216: bipush          45
        //   218: lload_2        
        //   219: lconst_0       
        //   220: lcmp           
        //   221: ifle            312
        //   224: if_icmpne       303
        //   227: goto            234
        //   230: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: aload_0        
        //   235: getfield        ac/vulcan/anticheat/Vulcan_p.Vulcan_W:Ljava/util/Set;
        //   238: aload           4
        //   240: iload           6
        //   242: invokevirtual   java/lang/String.charAt:(I)C
        //   245: aload           4
        //   247: iload           6
        //   249: iconst_2       
        //   250: iadd           
        //   251: invokevirtual   java/lang/String.charAt:(I)C
        //   254: iconst_2       
        //   255: anewarray       Ljava/lang/Object;
        //   258: dup_x1         
        //   259: swap           
        //   260: new             Ljava/lang/Integer;
        //   263: dup_x1         
        //   264: swap           
        //   265: invokespecial   java/lang/Integer.<init>:(I)V
        //   268: iconst_1       
        //   269: swap           
        //   270: aastore        
        //   271: dup_x1         
        //   272: swap           
        //   273: new             Ljava/lang/Integer;
        //   276: dup_x1         
        //   277: swap           
        //   278: invokespecial   java/lang/Integer.<init>:(I)V
        //   281: iconst_0       
        //   282: swap           
        //   283: aastore        
        //   284: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_s:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QX;
        //   287: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   292: pop            
        //   293: iinc            6, 3
        //   296: goto            429
        //   299: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: iload           7
        //   305: lload_2        
        //   306: lconst_0       
        //   307: lcmp           
        //   308: ifle            425
        //   311: iconst_2       
        //   312: if_icmplt       389
        //   315: aload           4
        //   317: iload           6
        //   319: invokevirtual   java/lang/String.charAt:(I)C
        //   322: lload_2        
        //   323: lconst_0       
        //   324: lcmp           
        //   325: ifle            425
        //   328: bipush          94
        //   330: if_icmpne       389
        //   333: goto            340
        //   336: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: aload_0        
        //   341: getfield        ac/vulcan/anticheat/Vulcan_p.Vulcan_W:Ljava/util/Set;
        //   344: aload           4
        //   346: iload           6
        //   348: iconst_1       
        //   349: iadd           
        //   350: invokevirtual   java/lang/String.charAt:(I)C
        //   353: iconst_1       
        //   354: anewarray       Ljava/lang/Object;
        //   357: dup_x1         
        //   358: swap           
        //   359: new             Ljava/lang/Integer;
        //   362: dup_x1         
        //   363: swap           
        //   364: invokespecial   java/lang/Integer.<init>:(I)V
        //   367: iconst_0       
        //   368: swap           
        //   369: aastore        
        //   370: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_O:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QX;
        //   373: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   378: pop            
        //   379: iinc            6, 2
        //   382: goto            429
        //   385: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: aload_0        
        //   390: getfield        ac/vulcan/anticheat/Vulcan_p.Vulcan_W:Ljava/util/Set;
        //   393: aload           4
        //   395: iload           6
        //   397: invokevirtual   java/lang/String.charAt:(I)C
        //   400: iconst_1       
        //   401: anewarray       Ljava/lang/Object;
        //   404: dup_x1         
        //   405: swap           
        //   406: new             Ljava/lang/Integer;
        //   409: dup_x1         
        //   410: swap           
        //   411: invokespecial   java/lang/Integer.<init>:(I)V
        //   414: iconst_0       
        //   415: swap           
        //   416: aastore        
        //   417: invokestatic    ac/vulcan/anticheat/Vulcan_QX.Vulcan_N:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_QX;
        //   420: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   425: pop            
        //   426: iinc            6, 1
        //   429: lload_2        
        //   430: lconst_0       
        //   431: lcmp           
        //   432: ifgt            46
        //   435: return         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  26     32     32     36     Ljava/lang/RuntimeException;
        //  60     90     93     97     Ljava/lang/RuntimeException;
        //  72     117    120    124    Ljava/lang/RuntimeException;
        //  97     191    191    195    Ljava/lang/RuntimeException;
        //  195    227    230    234    Ljava/lang/RuntimeException;
        //  207    299    299    303    Ljava/lang/RuntimeException;
        //  303    333    336    340    Ljava/lang/RuntimeException;
        //  315    385    385    389    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
    
    public Vulcan_QX[] Vulcan_n(final Object[] array) {
        return this.Vulcan_W.toArray(new Vulcan_QX[this.Vulcan_W.size()]);
    }
    
    public boolean Vulcan_z(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       ac/vulcan/anticheat/Vulcan_p.a:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: lload_2        
        //    30: dup2           
        //    31: ldc2_w          112618466266943
        //    34: lxor           
        //    35: lstore          5
        //    37: pop2           
        //    38: invokestatic    ac/vulcan/anticheat/Vulcan_B.Vulcan_t:()Z
        //    41: aload_0        
        //    42: getfield        ac/vulcan/anticheat/Vulcan_p.Vulcan_W:Ljava/util/Set;
        //    45: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    50: astore          8
        //    52: istore          7
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            157
        //    64: aload           8
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: checkcast       Lac/vulcan/anticheat/Vulcan_QX;
        //    74: astore          9
        //    76: aload           9
        //    78: lload           5
        //    80: iload           4
        //    82: iconst_2       
        //    83: anewarray       Ljava/lang/Object;
        //    86: dup_x1         
        //    87: swap           
        //    88: new             Ljava/lang/Integer;
        //    91: dup_x1         
        //    92: swap           
        //    93: invokespecial   java/lang/Integer.<init>:(I)V
        //    96: iconst_1       
        //    97: swap           
        //    98: aastore        
        //    99: dup_x2         
        //   100: dup_x2         
        //   101: pop            
        //   102: new             Ljava/lang/Long;
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokespecial   java/lang/Long.<init>:(J)V
        //   111: iconst_0       
        //   112: swap           
        //   113: aastore        
        //   114: invokevirtual   ac/vulcan/anticheat/Vulcan_QX.Vulcan_f:([Ljava/lang/Object;)Z
        //   117: iload           7
        //   119: lload_2        
        //   120: lconst_0       
        //   121: lcmp           
        //   122: ifle            130
        //   125: ifeq            158
        //   128: iload           7
        //   130: ifeq            151
        //   133: goto            140
        //   136: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: ifeq            152
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_p.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_1       
        //   151: ireturn        
        //   152: iload           7
        //   154: ifne            54
        //   157: iconst_0       
        //   158: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  76     133    136    140    Ljava/lang/RuntimeException;
        //  128    143    146    150    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0130:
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
    
    public boolean equals(final Object o) {
        final long n = Vulcan_p.a ^ 0x305A5615830FL;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Label_0061: {
            Object o3 = null;
            Label_0037: {
                Label_0036: {
                    try {
                        final Object o2 = o;
                        o3 = o;
                        if (!vulcan_t) {
                            break Label_0037;
                        }
                        final Vulcan_p vulcan_p = this;
                        if (o == vulcan_p) {
                            return true;
                        }
                        break Label_0036;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final Vulcan_p vulcan_p = this;
                        if (o == vulcan_p) {
                            return true;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final Object o2 = o;
                o3 = o;
                try {
                    if (!vulcan_t) {
                        return this.Vulcan_W.equals(((Vulcan_p)o2).Vulcan_W);
                    }
                    final boolean b = o3 instanceof Vulcan_p;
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
                final boolean b = o3 instanceof Vulcan_p;
                if (!b) {
                    return false;
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        final Object o2 = o;
        return this.Vulcan_W.equals(((Vulcan_p)o2).Vulcan_W);
    }
    
    public int hashCode() {
        return 89 + this.Vulcan_W.hashCode();
    }
    
    public String toString() {
        return this.Vulcan_W.toString();
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(-8629113280970801727L, -272409236185999355L, null).a(121583354713914L);
        final String[] array = new String[9];
        int n = 0;
        final String s;
        final int length = (s = "\u0011D\u0014\u0003@DW\u0003`Dw\u0006@DW|N[\u0006@DW|N[\u0006`Dw\\N{\u0003\u0011D\u0014").length();
        int char1 = 3;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 8);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0171: {
                    if (length2 > 1) {
                        break Label_0171;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 41;
                            case 1 -> 97;
                            case 2 -> 37;
                            case 3 -> 53;
                            case 4 -> 107;
                            case 5 -> 9;
                            default -> 4;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            array[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "mIz\u0003MIZ").length();
        int char2 = 3;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 5);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0367: {
                    if (length4 > 1) {
                        break Label_0367;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 41;
                            case 1 -> 97;
                            case 2 -> 37;
                            case 3 -> 53;
                            case 4 -> 107;
                            case 5 -> 9;
                            default -> 4;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            array[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        final String[] array2 = array;
        Vulcan_T = new Vulcan_p((String)null);
        Vulcan_X = new Vulcan_p(array2[4]);
        Vulcan_a = new Vulcan_p(array2[8]);
        Vulcan_o = new Vulcan_p(array2[7]);
        Vulcan_k = new Vulcan_p(array2[6]);
        (Vulcan_V = Collections.synchronizedMap(new HashMap<Object, Object>())).put(null, Vulcan_p.Vulcan_T);
        Vulcan_p.Vulcan_V.put("", Vulcan_p.Vulcan_T);
        Vulcan_p.Vulcan_V.put(array2[3], Vulcan_p.Vulcan_X);
        Vulcan_p.Vulcan_V.put(array2[5], Vulcan_p.Vulcan_X);
        Vulcan_p.Vulcan_V.put(array2[1], Vulcan_p.Vulcan_a);
        Vulcan_p.Vulcan_V.put(array2[2], Vulcan_p.Vulcan_o);
        Vulcan_p.Vulcan_V.put(array2[0], Vulcan_p.Vulcan_k);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
