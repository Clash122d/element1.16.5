// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.HashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.io.ObjectInputStream;
import java.text.ParsePosition;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.util.Date;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.text.DateFormatSymbols;
import java.util.List;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Map;
import java.text.Format;

public class Vulcan_sA extends Format
{
    private static final long serialVersionUID = 1L;
    public static final int Vulcan_n = 0;
    public static final int Vulcan_C = 1;
    public static final int Vulcan_k = 2;
    public static final int Vulcan_l = 3;
    private static String Vulcan_m;
    private static final Map Vulcan_r;
    private static final Map Vulcan_h;
    private static final Map Vulcan_z;
    private static final Map Vulcan_d;
    private static final Map Vulcan_D;
    private final String Vulcan_T;
    private final TimeZone Vulcan_L;
    private final boolean Vulcan_P;
    private final Locale Vulcan_g;
    private final boolean Vulcan_M;
    private transient Vulcan_t[] Vulcan_U;
    private transient int Vulcan_J;
    private static boolean Vulcan_c;
    private static final long a;
    private static final String[] b;
    
    public static Vulcan_sA Vulcan_D(final Object[] array) {
        final long n = Vulcan_sA.a ^ (long)array[0];
        return Vulcan_E(new Object[] { new Long(n ^ 0x5C046D8E3472L), Vulcan_q(new Object[] { new Long(n ^ 0x758AFE7D639BL) }), null, null });
    }
    
    public static Vulcan_sA Vulcan_n(final Object[] array) {
        return Vulcan_E(new Object[] { new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x386AA626AE6CL), array[0], null, null });
    }
    
    public static Vulcan_sA Vulcan_s(final Object[] array) {
        return Vulcan_E(new Object[] { new Long(Vulcan_sA.a ^ (long)array[0] ^ 0x534486105E58L), array[1], array[2], null });
    }
    
    public static Vulcan_sA Vulcan_X(final Object[] array) {
        return Vulcan_E(new Object[] { new Long(Vulcan_sA.a ^ (long)array[0] ^ 0x55AFAFCD54F8L), array[1], null, array[2] });
    }
    
    public static synchronized Vulcan_sA Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final TimeZone timeZone = (TimeZone)array[2];
        final Locale locale = (Locale)array[3];
        final long value = Vulcan_sA.a ^ longValue ^ 0x32D927D01FEFL;
        final Vulcan_sA vulcan_sA = new Vulcan_sA(s, timeZone, locale);
        Vulcan_sA vulcan_sA2 = Vulcan_sA.Vulcan_r.get(vulcan_sA);
        if (vulcan_sA2 == null) {
            vulcan_sA2 = vulcan_sA;
            vulcan_sA2.Vulcan_L(new Object[] { new Long(value) });
            Vulcan_sA.Vulcan_r.put(vulcan_sA2, vulcan_sA2);
        }
        return vulcan_sA2;
    }
    
    public static Vulcan_sA Vulcan_c(final Object[] array) {
        return Vulcan_U(new Object[] { new Integer((int)array[0]), null, null, new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x1C1436C7CFCBL) });
    }
    
    public static Vulcan_sA Vulcan_R(final Object[] array) {
        return Vulcan_U(new Object[] { new Integer((int)array[2]), null, array[3], new Long(((long)(int)array[0] << 48 | (long)(int)array[1] << 48 >>> 16 | (long)(int)array[4] << 32 >>> 32) ^ Vulcan_sA.a ^ 0x7A250E479A06L) });
    }
    
    public static Vulcan_sA Vulcan_b(final Object[] array) {
        return Vulcan_U(new Object[] { new Integer((int)array[0]), array[2], null, new Long(Vulcan_sA.a ^ (long)array[1] ^ 0xE9341F9048AL) });
    }
    
    public static synchronized Vulcan_sA Vulcan_U(final Object[] array) {
        final int intValue = (int)array[0];
        final TimeZone timeZone = (TimeZone)array[1];
        Locale locale = (Locale)array[2];
        final long value = Vulcan_sA.a ^ (long)array[3] ^ 0x463F06FF9DAFL;
        final boolean vulcan_i = Vulcan_i();
        Object o = new Integer(intValue);
        final boolean b = vulcan_i;
        if (timeZone != null) {
            o = new Vulcan_em(o, timeZone);
        }
        Label_0107: {
            Locale locale2 = null;
            Label_0106: {
                try {
                    locale2 = locale;
                    if (b) {
                        break Label_0106;
                    }
                    if (locale2 != null) {
                        break Label_0107;
                    }
                }
                catch (final ClassCastException ex) {
                    throw a(ex);
                }
                Locale.getDefault();
            }
            locale = locale2;
        }
        final Vulcan_em vulcan_em = new Vulcan_em(o, locale);
        Vulcan_sA vulcan_E = Vulcan_sA.Vulcan_h.get(vulcan_em);
        Vulcan_sA vulcan_sA = null;
        Label_0263: {
            try {
                vulcan_sA = vulcan_E;
                if (b) {
                    return vulcan_sA;
                }
                if (vulcan_sA != null) {
                    break Label_0263;
                }
            }
            catch (final ClassCastException ex2) {
                throw a(ex2);
            }
            try {
                vulcan_E = Vulcan_E(new Object[] { new Long(value), ((SimpleDateFormat)DateFormat.getDateInstance(intValue, locale)).toPattern(), timeZone, locale });
                Vulcan_sA.Vulcan_h.put(vulcan_em, vulcan_E);
            }
            catch (final ClassCastException ex3) {
                throw new IllegalArgumentException(Vulcan_sA.b[2] + locale);
            }
        }
        return vulcan_sA;
    }
    
    public static Vulcan_sA Vulcan_G(final Object[] array) {
        return Vulcan_J(new Object[] { new Integer((int)array[0]), null, new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x5B6585654798L), null });
    }
    
    public static Vulcan_sA Vulcan_O(final Object[] array) {
        return Vulcan_J(new Object[] { new Integer((int)array[1]), null, new Long(Vulcan_sA.a ^ (long)array[0] ^ 0x31D605CE42F5L), array[2] });
    }
    
    public static Vulcan_sA Vulcan_k(final Object[] array) {
        return Vulcan_J(new Object[] { new Integer((int)array[1]), array[2], new Long(Vulcan_sA.a ^ (long)array[0] ^ 0x4A903BC3734L), null });
    }
    
    public static synchronized Vulcan_sA Vulcan_J(final Object[] p0) {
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
        //    15: checkcast       Ljava/util/TimeZone;
        //    18: astore_1       
        //    19: dup            
        //    20: iconst_2       
        //    21: aaload         
        //    22: checkcast       Ljava/lang/Long;
        //    25: invokevirtual   java/lang/Long.longValue:()J
        //    28: lstore_2       
        //    29: dup            
        //    30: iconst_3       
        //    31: aaload         
        //    32: checkcast       Ljava/util/Locale;
        //    35: astore          5
        //    37: pop            
        //    38: getstatic       ac/vulcan/anticheat/Vulcan_sA.a:J
        //    41: lload_2        
        //    42: lxor           
        //    43: lstore_2       
        //    44: lload_2        
        //    45: dup2           
        //    46: ldc2_w          102952793458734
        //    49: lxor           
        //    50: lstore          6
        //    52: pop2           
        //    53: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    56: new             Ljava/lang/Integer;
        //    59: dup            
        //    60: iload           4
        //    62: invokespecial   java/lang/Integer.<init>:(I)V
        //    65: astore          9
        //    67: istore          8
        //    69: aload_1        
        //    70: ifnull          85
        //    73: new             Lac/vulcan/anticheat/Vulcan_em;
        //    76: dup            
        //    77: aload           9
        //    79: aload_1        
        //    80: invokespecial   ac/vulcan/anticheat/Vulcan_em.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //    83: astore          9
        //    85: aload           5
        //    87: iload           8
        //    89: ifne            125
        //    92: ifnull          115
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   101: athrow         
        //   102: new             Lac/vulcan/anticheat/Vulcan_em;
        //   105: dup            
        //   106: aload           9
        //   108: aload           5
        //   110: invokespecial   ac/vulcan/anticheat/Vulcan_em.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   113: astore          9
        //   115: getstatic       ac/vulcan/anticheat/Vulcan_sA.Vulcan_z:Ljava/util/Map;
        //   118: aload           9
        //   120: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   125: checkcast       Lac/vulcan/anticheat/Vulcan_sA;
        //   128: astore          10
        //   130: aload           10
        //   132: iload           8
        //   134: ifne            293
        //   137: ifnonnull       291
        //   140: goto            147
        //   143: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   146: athrow         
        //   147: aload           5
        //   149: iload           8
        //   151: ifne            174
        //   154: goto            161
        //   157: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   160: athrow         
        //   161: ifnonnull       176
        //   164: goto            171
        //   167: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   170: athrow         
        //   171: invokestatic    java/util/Locale.getDefault:()Ljava/util/Locale;
        //   174: astore          5
        //   176: iload           4
        //   178: aload           5
        //   180: invokestatic    java/text/DateFormat.getTimeInstance:(ILjava/util/Locale;)Ljava/text/DateFormat;
        //   183: checkcast       Ljava/text/SimpleDateFormat;
        //   186: astore          11
        //   188: aload           11
        //   190: invokevirtual   java/text/SimpleDateFormat.toPattern:()Ljava/lang/String;
        //   193: astore          12
        //   195: lload           6
        //   197: aload           12
        //   199: aload_1        
        //   200: aload           5
        //   202: iconst_4       
        //   203: anewarray       Ljava/lang/Object;
        //   206: dup_x1         
        //   207: swap           
        //   208: iconst_3       
        //   209: swap           
        //   210: aastore        
        //   211: dup_x1         
        //   212: swap           
        //   213: iconst_2       
        //   214: swap           
        //   215: aastore        
        //   216: dup_x1         
        //   217: swap           
        //   218: iconst_1       
        //   219: swap           
        //   220: aastore        
        //   221: dup_x2         
        //   222: dup_x2         
        //   223: pop            
        //   224: new             Ljava/lang/Long;
        //   227: dup_x2         
        //   228: dup_x2         
        //   229: pop            
        //   230: invokespecial   java/lang/Long.<init>:(J)V
        //   233: iconst_0       
        //   234: swap           
        //   235: aastore        
        //   236: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_E:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan_sA;
        //   239: astore          10
        //   241: getstatic       ac/vulcan/anticheat/Vulcan_sA.Vulcan_z:Ljava/util/Map;
        //   244: aload           9
        //   246: aload           10
        //   248: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   253: pop            
        //   254: goto            291
        //   257: astore          11
        //   259: new             Ljava/lang/IllegalArgumentException;
        //   262: dup            
        //   263: new             Ljava/lang/StringBuffer;
        //   266: dup            
        //   267: invokespecial   java/lang/StringBuffer.<init>:()V
        //   270: getstatic       ac/vulcan/anticheat/Vulcan_sA.b:[Ljava/lang/String;
        //   273: bipush          6
        //   275: aaload         
        //   276: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/String;)Ljava/lang/StringBuffer;
        //   279: aload           5
        //   281: invokevirtual   java/lang/StringBuffer.append:(Ljava/lang/Object;)Ljava/lang/StringBuffer;
        //   284: invokevirtual   java/lang/StringBuffer.toString:()Ljava/lang/String;
        //   287: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   290: athrow         
        //   291: aload           10
        //   293: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                          
        //  -----  -----  -----  -----  ------------------------------
        //  147    164    167    171    Ljava/lang/ClassCastException;
        //  137    154    157    161    Ljava/lang/ClassCastException;
        //  130    140    143    147    Ljava/lang/ClassCastException;
        //  85     95     98     102    Ljava/lang/ClassCastException;
        //  176    254    257    291    Ljava/lang/ClassCastException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0147:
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
    
    public static Vulcan_sA Vulcan_m(final Object[] array) {
        return Vulcan_y(new Object[] { new Integer((int)array[0]), new Integer((int)array[2]), null, new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x1489FC1E25FEL), null });
    }
    
    public static Vulcan_sA Vulcan_o(final Object[] array) {
        return Vulcan_y(new Object[] { new Integer((int)array[1]), new Integer((int)array[2]), null, new Long(Vulcan_sA.a ^ (long)array[0] ^ 0x4E9265FAA519L), array[3] });
    }
    
    public static Vulcan_sA Vulcan_a(final Object[] array) {
        return Vulcan_y(new Object[] { new Integer((int)array[0]), new Integer((int)array[2]), array[3], new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x16588F245A47L), null });
    }
    
    public static synchronized Vulcan_sA Vulcan_y(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final TimeZone timeZone = (TimeZone)array[2];
        final long longValue = (long)array[3];
        Locale default1 = (Locale)array[4];
        final long value = Vulcan_sA.a ^ longValue ^ 0x4E2A583B4DACL;
        final boolean vulcan_p = Vulcan_p();
        Vulcan_em vulcan_em = new Vulcan_em(new Integer(intValue), new Integer(intValue2));
        final boolean b = vulcan_p;
        if (timeZone != null) {
            vulcan_em = new Vulcan_em(vulcan_em, timeZone);
        }
        Object value2 = null;
        Label_0157: {
            Label_0134: {
                try {
                    final Locale locale = (Locale)(value2 = default1);
                    if (!b) {
                        break Label_0157;
                    }
                    if (locale != null) {
                        break Label_0134;
                    }
                }
                catch (final ClassCastException ex) {
                    throw a(ex);
                }
                default1 = Locale.getDefault();
            }
            vulcan_em = new Vulcan_em(vulcan_em, default1);
            value2 = Vulcan_sA.Vulcan_d.get(vulcan_em);
        }
        Vulcan_sA vulcan_E = (Vulcan_sA)value2;
        Vulcan_sA vulcan_sA = null;
        Label_0293: {
            try {
                vulcan_sA = vulcan_E;
                if (!b) {
                    return vulcan_sA;
                }
                if (vulcan_sA != null) {
                    break Label_0293;
                }
            }
            catch (final ClassCastException ex2) {
                throw a(ex2);
            }
            try {
                vulcan_E = Vulcan_E(new Object[] { new Long(value), ((SimpleDateFormat)DateFormat.getDateTimeInstance(intValue, intValue2, default1)).toPattern(), timeZone, default1 });
                Vulcan_sA.Vulcan_d.put(vulcan_em, vulcan_E);
            }
            catch (final ClassCastException ex3) {
                throw new IllegalArgumentException(Vulcan_sA.b[4] + default1);
            }
        }
        return vulcan_sA;
    }
    
    static synchronized String Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final TimeZone timeZone = (TimeZone)array[1];
        final boolean booleanValue = (boolean)array[2];
        final int intValue = (int)array[3];
        final Locale locale = (Locale)array[4];
        final long n = Vulcan_sA.a ^ longValue;
        final Vulcan_s4 vulcan_s4 = new Vulcan_s4(timeZone, booleanValue, intValue, locale);
        String displayName = Vulcan_sA.Vulcan_D.get(vulcan_s4);
        if (displayName == null) {
            displayName = timeZone.getDisplayName(booleanValue, intValue, locale);
            Vulcan_sA.Vulcan_D.put(vulcan_s4, displayName);
        }
        return displayName;
    }
    
    private static synchronized String Vulcan_q(final Object[] array) {
        final long n = Vulcan_sA.a ^ (long)array[0];
        final boolean vulcan_i = Vulcan_i();
        Label_0039: {
            String s;
            try {
                final String s2;
                s = (s2 = Vulcan_sA.Vulcan_m);
                if (vulcan_i) {
                    return s2;
                }
                if (s == null) {
                    break Label_0039;
                }
                return Vulcan_sA.Vulcan_m;
            }
            catch (final ClassCastException ex) {
                throw a(ex);
            }
            try {
                if (s == null) {
                    Vulcan_sA.Vulcan_m = new SimpleDateFormat().toPattern();
                }
            }
            catch (final ClassCastException ex2) {
                throw a(ex2);
            }
        }
        return Vulcan_sA.Vulcan_m;
    }
    
    protected Vulcan_sA(final String vulcan_T, TimeZone default1, Locale default2) {
        final long n = Vulcan_sA.a ^ 0x165DC424ECF4L;
        if (vulcan_T == null) {
            throw new IllegalArgumentException(Vulcan_sA.b[0]);
        }
        boolean vulcan_P = false;
        Label_0049: {
            try {
                this.Vulcan_T = vulcan_T;
                if (default1 != null) {
                    vulcan_P = true;
                    break Label_0049;
                }
            }
            catch (final ClassCastException ex) {
                throw a(ex);
            }
            vulcan_P = false;
        }
        this.Vulcan_P = vulcan_P;
        if (default1 == null) {
            default1 = TimeZone.getDefault();
        }
        boolean vulcan_M = false;
        Label_0079: {
            try {
                this.Vulcan_L = default1;
                if (default2 != null) {
                    vulcan_M = true;
                    break Label_0079;
                }
            }
            catch (final ClassCastException ex2) {
                throw a(ex2);
            }
            vulcan_M = false;
        }
        this.Vulcan_M = vulcan_M;
        if (default2 == null) {
            default2 = Locale.getDefault();
        }
        this.Vulcan_g = default2;
    }
    
    protected void Vulcan_L(final Object[] array) {
        final long n2;
        final long n = n2 = (Vulcan_sA.a ^ (long)array[0]);
        final long value = n2 ^ 0x7F1FB2EAA035L;
        final List vulcan_j = this.Vulcan_j(new Object[] { new Long(n2 ^ 0x32E13E7119D6L) });
        this.Vulcan_U = vulcan_j.toArray(new Vulcan_t[vulcan_j.size()]);
        int vulcan_J = 0;
        int length = this.Vulcan_U.length;
        while (--length >= 0) {
            vulcan_J += this.Vulcan_U[length].Vulcan_A(new Object[] { new Long(value) });
            if (n <= 0L) {
                return;
            }
            if (n < 0L) {
                break;
            }
        }
        this.Vulcan_J = vulcan_J;
    }
    
    protected List Vulcan_j(final Object[] array) {
        final long n2;
        final long n = n2 = (Vulcan_sA.a ^ (long)array[0]);
        final long value = n2 ^ 0x24A19AC271B1L;
        final long value2 = n2 ^ 0x542463D14E0FL;
        final DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.Vulcan_g);
        final ArrayList list = new ArrayList();
        final String[] eras = dateFormatSymbols.getEras();
        final String[] months = dateFormatSymbols.getMonths();
        final String[] shortMonths = dateFormatSymbols.getShortMonths();
        final String[] weekdays = dateFormatSymbols.getWeekdays();
        final String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        final String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        final int length = this.Vulcan_T.length();
        final int[] array2 = { 0 };
        int i = 0;
        while (i < length) {
            array2[0] = i;
            final String vulcan_S = this.Vulcan_S(new Object[] { this.Vulcan_T, array2, new Long(value2) });
            i = array2[0];
            final int length2 = vulcan_S.length();
            int n3 = 0;
            Label_0208: {
                try {
                    n3 = length2;
                    if (n <= 0L) {
                        break Label_0208;
                    }
                    if (n3 == 0) {
                        break;
                    }
                }
                catch (final ClassCastException ex) {
                    throw a(ex);
                }
                vulcan_S.charAt(0);
            }
            Object o = null;
            switch (n3) {
                case 71: {
                    o = new Vulcan__L(0, eras);
                    if (n < 0L)
                    break;
                }
                case 121: {
                    if (length2 >= 4) {
                        o = this.Vulcan_a(new Object[] { new Integer(1), new Integer(length2), new Long(value) });
                        if (n >= 0L) {
                            break;
                        }
                    }
                    o = Vulcan_ew.Vulcan_w;
                    if (n < 0L)
                    break;
                }
                case 77: {
                    int n5;
                    final int n4 = n5 = length2;
                    int n7;
                    final int n6 = n7 = 4;
                    if (n >= 0L) {
                        if (n4 >= n6) {
                            o = new Vulcan__L(2, months);
                            if (n >= 0L) {
                                break;
                            }
                        }
                        final int n8;
                        n5 = (n8 = length2);
                        final int n9;
                        n7 = (n9 = 3);
                    }
                    if (n >= 0L) {
                        if (n4 == n6) {
                            o = new Vulcan__L(2, shortMonths);
                            if (n > 0L) {
                                break;
                            }
                        }
                        n5 = length2;
                        n7 = 2;
                    }
                    if (n5 == n7) {
                        o = Vulcan__3.Vulcan_r;
                        if (n > 0L) {
                            break;
                        }
                    }
                    o = Vulcan__y.Vulcan_a;
                    if (n <= 0L)
                    break;
                }
                case 100: {
                    o = this.Vulcan_a(new Object[] { new Integer(5), new Integer(length2), new Long(value) });
                    if (n <= 0L)
                    break;
                }
                case 104: {
                    o = new Vulcan_sC(this.Vulcan_a(new Object[] { new Integer(10), new Integer(length2), new Long(value) }));
                    if (n < 0L)
                    break;
                }
                case 72: {
                    o = this.Vulcan_a(new Object[] { new Integer(11), new Integer(length2), new Long(value) });
                    if (n <= 0L)
                    break;
                }
                case 109: {
                    o = this.Vulcan_a(new Object[] { new Integer(12), new Integer(length2), new Long(value) });
                    if (n <= 0L)
                    break;
                }
                case 115: {
                    o = this.Vulcan_a(new Object[] { new Integer(13), new Integer(length2), new Long(value) });
                    if (n <= 0L)
                    break;
                }
                case 83: {
                    o = this.Vulcan_a(new Object[] { new Integer(14), new Integer(length2), new Long(value) });
                    if (n < 0L)
                    break;
                }
                case 69: {
                    int n10 = 0;
                    String[] array3 = null;
                    Label_1156: {
                        try {
                            n10 = 7;
                            if (length2 < 4) {
                                array3 = shortWeekdays;
                                break Label_1156;
                            }
                        }
                        catch (final ClassCastException ex2) {
                            throw a(ex2);
                        }
                        array3 = weekdays;
                    }
                    o = new Vulcan__L(n10, array3);
                    if (n < 0L)
                    break;
                }
                case 68: {
                    o = this.Vulcan_a(new Object[] { new Integer(6), new Integer(length2), new Long(value) });
                    if (n < 0L)
                    break;
                }
                case 70: {
                    o = this.Vulcan_a(new Object[] { new Integer(8), new Integer(length2), new Long(value) });
                    if (n <= 0L)
                    break;
                }
                case 119: {
                    o = this.Vulcan_a(new Object[] { new Integer(3), new Integer(length2), new Long(value) });
                    if (n < 0L)
                    break;
                }
                case 87: {
                    o = this.Vulcan_a(new Object[] { new Integer(4), new Integer(length2), new Long(value) });
                    if (n < 0L)
                    break;
                }
                case 97: {
                    o = new Vulcan__L(9, amPmStrings);
                    if (n <= 0L)
                    break;
                }
                case 107: {
                    o = new Vulcan_el(this.Vulcan_a(new Object[] { new Integer(11), new Integer(length2), new Long(value) }));
                    if (n < 0L)
                    break;
                }
                case 75: {
                    o = this.Vulcan_a(new Object[] { new Integer(10), new Integer(length2), new Long(value) });
                    if (n < 0L)
                    break;
                }
                case 122: {
                    if (length2 >= 4) {
                        o = new Vulcan_f(this.Vulcan_L, this.Vulcan_P, this.Vulcan_g, 1);
                        if (n > 0L) {
                            break;
                        }
                    }
                    o = new Vulcan_f(this.Vulcan_L, this.Vulcan_P, this.Vulcan_g, 0);
                    if (n <= 0L)
                    break;
                }
                case 90: {
                    if (length2 == 1) {
                        o = ac.vulcan.anticheat.Vulcan_l.Vulcan_O;
                        if (n >= 0L) {
                            break;
                        }
                    }
                    o = ac.vulcan.anticheat.Vulcan_l.Vulcan_M;
                    if (n <= 0L)
                    break;
                }
                case 39: {
                    final String substring = vulcan_S.substring(1);
                    if (substring.length() == 1) {
                        o = new Vulcan_sJ(substring.charAt(0));
                        if (n > 0L) {
                            break;
                        }
                    }
                    o = new Vulcan__o(substring);
                    if (n < 0L) {
                        throw new IllegalArgumentException(Vulcan_sA.b[3] + vulcan_S);
                    }
                    break;
                }
            }
            list.add(o);
            ++i;
            if (n < 0L) {
                break;
            }
        }
        return list;
    }
    
    protected String Vulcan_S(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       [I
        //    14: astore_3       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: pop            
        //    27: getstatic       ac/vulcan/anticheat/Vulcan_sA.a:J
        //    30: lload           4
        //    32: lxor           
        //    33: lstore          4
        //    35: lload           4
        //    37: dup2           
        //    38: ldc2_w          101619844928093
        //    41: lxor           
        //    42: lstore          6
        //    44: pop2           
        //    45: new             Lac/vulcan/anticheat/Vulcan__R;
        //    48: dup            
        //    49: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:()V
        //    52: astore          8
        //    54: aload_3        
        //    55: iconst_0       
        //    56: iaload         
        //    57: istore          9
        //    59: aload_2        
        //    60: invokevirtual   java/lang/String.length:()I
        //    63: istore          10
        //    65: aload_2        
        //    66: iload           9
        //    68: invokevirtual   java/lang/String.charAt:(I)C
        //    71: istore          11
        //    73: iload           11
        //    75: bipush          65
        //    77: if_icmplt       94
        //    80: iload           11
        //    82: bipush          90
        //    84: if_icmple       136
        //    87: goto            94
        //    90: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //    93: athrow         
        //    94: iload           11
        //    96: lload           4
        //    98: lconst_0       
        //    99: lcmp           
        //   100: ifle            320
        //   103: bipush          97
        //   105: if_icmplt       277
        //   108: goto            115
        //   111: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   114: athrow         
        //   115: iload           11
        //   117: lload           4
        //   119: lconst_0       
        //   120: lcmp           
        //   121: ifle            320
        //   124: bipush          122
        //   126: if_icmpgt       277
        //   129: goto            136
        //   132: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   135: athrow         
        //   136: aload           8
        //   138: iload           11
        //   140: lload           6
        //   142: iconst_2       
        //   143: anewarray       Ljava/lang/Object;
        //   146: dup_x2         
        //   147: dup_x2         
        //   148: pop            
        //   149: new             Ljava/lang/Long;
        //   152: dup_x2         
        //   153: dup_x2         
        //   154: pop            
        //   155: invokespecial   java/lang/Long.<init>:(J)V
        //   158: iconst_1       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x1         
        //   162: swap           
        //   163: new             Ljava/lang/Integer;
        //   166: dup_x1         
        //   167: swap           
        //   168: invokespecial   java/lang/Integer.<init>:(I)V
        //   171: iconst_0       
        //   172: swap           
        //   173: aastore        
        //   174: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   177: pop            
        //   178: goto            185
        //   181: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   184: athrow         
        //   185: iload           9
        //   187: iconst_1       
        //   188: iadd           
        //   189: iload           10
        //   191: if_icmpge       634
        //   194: aload_2        
        //   195: iload           9
        //   197: iconst_1       
        //   198: iadd           
        //   199: invokevirtual   java/lang/String.charAt:(I)C
        //   202: istore          12
        //   204: lload           4
        //   206: lconst_0       
        //   207: lcmp           
        //   208: ifle            639
        //   211: lload           4
        //   213: lconst_0       
        //   214: lcmp           
        //   215: iflt            639
        //   218: iload           12
        //   220: iload           11
        //   222: if_icmpne       634
        //   225: aload           8
        //   227: iload           11
        //   229: lload           6
        //   231: iconst_2       
        //   232: anewarray       Ljava/lang/Object;
        //   235: dup_x2         
        //   236: dup_x2         
        //   237: pop            
        //   238: new             Ljava/lang/Long;
        //   241: dup_x2         
        //   242: dup_x2         
        //   243: pop            
        //   244: invokespecial   java/lang/Long.<init>:(J)V
        //   247: iconst_1       
        //   248: swap           
        //   249: aastore        
        //   250: dup_x1         
        //   251: swap           
        //   252: new             Ljava/lang/Integer;
        //   255: dup_x1         
        //   256: swap           
        //   257: invokespecial   java/lang/Integer.<init>:(I)V
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   266: pop            
        //   267: iinc            9, 1
        //   270: goto            185
        //   273: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   276: athrow         
        //   277: aload           8
        //   279: bipush          39
        //   281: lload           6
        //   283: iconst_2       
        //   284: anewarray       Ljava/lang/Object;
        //   287: dup_x2         
        //   288: dup_x2         
        //   289: pop            
        //   290: new             Ljava/lang/Long;
        //   293: dup_x2         
        //   294: dup_x2         
        //   295: pop            
        //   296: invokespecial   java/lang/Long.<init>:(J)V
        //   299: iconst_1       
        //   300: swap           
        //   301: aastore        
        //   302: dup_x1         
        //   303: swap           
        //   304: new             Ljava/lang/Integer;
        //   307: dup_x1         
        //   308: swap           
        //   309: invokespecial   java/lang/Integer.<init>:(I)V
        //   312: iconst_0       
        //   313: swap           
        //   314: aastore        
        //   315: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   318: pop            
        //   319: iconst_0       
        //   320: istore          12
        //   322: iload           9
        //   324: iload           10
        //   326: if_icmpge       634
        //   329: aload_2        
        //   330: iload           9
        //   332: invokevirtual   java/lang/String.charAt:(I)C
        //   335: istore          11
        //   337: lload           4
        //   339: lconst_0       
        //   340: lcmp           
        //   341: ifle            639
        //   344: iload           11
        //   346: lload           4
        //   348: lconst_0       
        //   349: lcmp           
        //   350: iflt            492
        //   353: bipush          39
        //   355: if_icmpne       490
        //   358: iload           9
        //   360: iconst_1       
        //   361: iadd           
        //   362: lload           4
        //   364: lconst_0       
        //   365: lcmp           
        //   366: iflt            462
        //   369: iload           10
        //   371: if_icmpge       460
        //   374: goto            381
        //   377: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   380: athrow         
        //   381: aload_2        
        //   382: iload           9
        //   384: iconst_1       
        //   385: iadd           
        //   386: invokevirtual   java/lang/String.charAt:(I)C
        //   389: lload           4
        //   391: lconst_0       
        //   392: lcmp           
        //   393: ifle            462
        //   396: bipush          39
        //   398: if_icmpne       460
        //   401: goto            408
        //   404: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   407: athrow         
        //   408: iinc            9, 1
        //   411: aload           8
        //   413: iload           11
        //   415: lload           6
        //   417: iconst_2       
        //   418: anewarray       Ljava/lang/Object;
        //   421: dup_x2         
        //   422: dup_x2         
        //   423: pop            
        //   424: new             Ljava/lang/Long;
        //   427: dup_x2         
        //   428: dup_x2         
        //   429: pop            
        //   430: invokespecial   java/lang/Long.<init>:(J)V
        //   433: iconst_1       
        //   434: swap           
        //   435: aastore        
        //   436: dup_x1         
        //   437: swap           
        //   438: new             Ljava/lang/Integer;
        //   441: dup_x1         
        //   442: swap           
        //   443: invokespecial   java/lang/Integer.<init>:(I)V
        //   446: iconst_0       
        //   447: swap           
        //   448: aastore        
        //   449: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   452: pop            
        //   453: goto            624
        //   456: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   459: athrow         
        //   460: iload           12
        //   462: lload           4
        //   464: lconst_0       
        //   465: lcmp           
        //   466: iflt            473
        //   469: ifne            480
        //   472: iconst_1       
        //   473: goto            481
        //   476: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   479: athrow         
        //   480: iconst_0       
        //   481: istore          12
        //   483: lload           4
        //   485: lconst_0       
        //   486: lcmp           
        //   487: ifgt            624
        //   490: iload           12
        //   492: lload           4
        //   494: lconst_0       
        //   495: lcmp           
        //   496: ifle            504
        //   499: ifne            582
        //   502: iload           11
        //   504: bipush          65
        //   506: lload           4
        //   508: lconst_0       
        //   509: lcmp           
        //   510: ifle            548
        //   513: if_icmplt       544
        //   516: goto            523
        //   519: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   522: athrow         
        //   523: lload           4
        //   525: lconst_0       
        //   526: lcmp           
        //   527: iflt            575
        //   530: iload           11
        //   532: bipush          90
        //   534: if_icmple       572
        //   537: goto            544
        //   540: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   543: athrow         
        //   544: iload           11
        //   546: bipush          97
        //   548: if_icmplt       582
        //   551: goto            558
        //   554: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   557: athrow         
        //   558: iload           11
        //   560: bipush          122
        //   562: if_icmpgt       582
        //   565: goto            572
        //   568: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   571: athrow         
        //   572: iinc            9, -1
        //   575: goto            634
        //   578: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   581: athrow         
        //   582: aload           8
        //   584: iload           11
        //   586: lload           6
        //   588: iconst_2       
        //   589: anewarray       Ljava/lang/Object;
        //   592: dup_x2         
        //   593: dup_x2         
        //   594: pop            
        //   595: new             Ljava/lang/Long;
        //   598: dup_x2         
        //   599: dup_x2         
        //   600: pop            
        //   601: invokespecial   java/lang/Long.<init>:(J)V
        //   604: iconst_1       
        //   605: swap           
        //   606: aastore        
        //   607: dup_x1         
        //   608: swap           
        //   609: new             Ljava/lang/Integer;
        //   612: dup_x1         
        //   613: swap           
        //   614: invokespecial   java/lang/Integer.<init>:(I)V
        //   617: iconst_0       
        //   618: swap           
        //   619: aastore        
        //   620: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_X:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   623: pop            
        //   624: iinc            9, 1
        //   627: lload           4
        //   629: lconst_0       
        //   630: lcmp           
        //   631: ifgt            322
        //   634: aload_3        
        //   635: iconst_0       
        //   636: iload           9
        //   638: iastore        
        //   639: aload           8
        //   641: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //   644: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                          
        //  -----  -----  -----  -----  ------------------------------
        //  73     87     90     94     Ljava/lang/ClassCastException;
        //  80     108    111    115    Ljava/lang/ClassCastException;
        //  94     129    132    136    Ljava/lang/ClassCastException;
        //  115    178    181    185    Ljava/lang/ClassCastException;
        //  204    273    273    277    Ljava/lang/ClassCastException;
        //  337    374    377    381    Ljava/lang/ClassCastException;
        //  358    401    404    408    Ljava/lang/ClassCastException;
        //  381    456    456    460    Ljava/lang/ClassCastException;
        //  460    476    476    480    Ljava/lang/ClassCastException;
        //  490    516    519    523    Ljava/lang/ClassCastException;
        //  502    537    540    544    Ljava/lang/ClassCastException;
        //  523    551    554    558    Ljava/lang/ClassCastException;
        //  544    565    568    572    Ljava/lang/ClassCastException;
        //  558    578    578    582    Ljava/lang/ClassCastException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    protected Vulcan__5 Vulcan_a(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long n = Vulcan_sA.a ^ (long)array[2];
        try {
            switch (intValue2) {
                case 1: {
                    return new Vulcan_es(intValue);
                }
                case 2: {
                    break;
                }
                default: {
                    return new Vulcan_eu(intValue, intValue2);
                }
            }
        }
        catch (final ClassCastException ex) {
            throw a(ex);
        }
        return new Vulcan__q(intValue);
    }
    
    public StringBuffer format(final Object o, final StringBuffer sb, final FieldPosition fieldPosition) {
        final long n = Vulcan_sA.a ^ 0x5C58E115D5CBL;
        final long value = n ^ 0x5397A8D2969DL;
        final long value2 = n ^ 0x50897232A764L;
        final long value3 = n ^ 0x2DC0FAB48A35L;
        final boolean vulcan_p = Vulcan_p();
        Label_0170: {
            Label_0121: {
                boolean b2 = false;
                Label_0106: {
                    Label_0057: {
                        boolean b;
                        try {
                            final boolean b3;
                            b = (b2 = (b3 = (o instanceof Date)));
                            if (!vulcan_p) {
                                break Label_0106;
                            }
                            if (b) {
                                break Label_0057;
                            }
                            break Label_0057;
                        }
                        catch (final ClassCastException ex) {
                            throw a(ex);
                        }
                        try {
                            if (b) {
                                return this.Vulcan_s(new Object[] { new Long(value2), o, sb });
                            }
                        }
                        catch (final ClassCastException ex2) {
                            throw a(ex2);
                        }
                    }
                    boolean b3 = b2 = (o instanceof Calendar);
                    try {
                        if (!vulcan_p) {
                            break Label_0170;
                        }
                        if (b2) {
                            break Label_0121;
                        }
                        break Label_0121;
                    }
                    catch (final ClassCastException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (b2) {
                        return this.Vulcan_j(new Object[] { o, new Long(value), sb });
                    }
                }
                catch (final ClassCastException ex4) {
                    throw a(ex4);
                }
            }
            boolean b3 = o instanceof Long;
            try {
                if (b3) {
                    return this.Vulcan_O(new Object[] { new Long((long)o), new Long(value3), sb });
                }
            }
            catch (final ClassCastException ex5) {
                throw a(ex5);
            }
        }
        StringBuffer append;
        try {
            append = new StringBuffer().append(Vulcan_sA.b[1]);
            if (o == null) {
                final String name = Vulcan_sA.b[7];
                throw new IllegalArgumentException(append.append(name).toString());
            }
        }
        catch (final ClassCastException ex6) {
            throw a(ex6);
        }
        final String name = o.getClass().getName();
        throw new IllegalArgumentException(append.append(name).toString());
    }
    
    public String Vulcan_f(final Object[] array) {
        return this.Vulcan_c(new Object[] { new Date((long)array[0]), new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x10E947FEFF54L) });
    }
    
    public String Vulcan_c(final Object[] array) {
        final Date time = (Date)array[0];
        final long value = Vulcan_sA.a ^ (long)array[1] ^ 0x7DA3B67343FEL;
        final GregorianCalendar gregorianCalendar = new GregorianCalendar(this.Vulcan_L, this.Vulcan_g);
        gregorianCalendar.setTime(time);
        return this.Vulcan_m(new Object[] { gregorianCalendar, new StringBuffer(this.Vulcan_J), new Long(value) }).toString();
    }
    
    public String Vulcan_A(final Object[] array) {
        return this.Vulcan_j(new Object[] { array[0], new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x741EDA5A0844L), new StringBuffer(this.Vulcan_J) }).toString();
    }
    
    public StringBuffer Vulcan_O(final Object[] array) {
        return this.Vulcan_s(new Object[] { new Long(Vulcan_sA.a ^ (long)array[1] ^ 0x3A295E9A2853L), new Date((long)array[0]), array[2] });
    }
    
    public StringBuffer Vulcan_s(final Object[] array) {
        final long longValue = (long)array[0];
        final Date time = (Date)array[1];
        final StringBuffer sb = (StringBuffer)array[2];
        final long value = Vulcan_sA.a ^ longValue ^ 0x68A071C42A59L;
        final GregorianCalendar gregorianCalendar = new GregorianCalendar(this.Vulcan_L);
        gregorianCalendar.setTime(time);
        return this.Vulcan_m(new Object[] { gregorianCalendar, sb, new Long(value) });
    }
    
    public StringBuffer Vulcan_j(final Object[] array) {
        Calendar calendar = (Calendar)array[0];
        final long longValue = (long)array[1];
        final StringBuffer sb = (StringBuffer)array[2];
        final long n = Vulcan_sA.a ^ longValue ^ 0x6BBEAB241BA0L;
        final boolean vulcan_i = Vulcan_i();
        Label_0087: {
            try {
                final Vulcan_sA vulcan_sA = this;
                if (vulcan_i) {
                    return vulcan_sA.Vulcan_m(new Object[] { calendar, sb, new Long(n) });
                }
                if (!this.Vulcan_P) {
                    break Label_0087;
                }
            }
            catch (final ClassCastException ex) {
                throw a(ex);
            }
            calendar.getTime();
            calendar = (Calendar)calendar.clone();
            calendar.setTimeZone(this.Vulcan_L);
        }
        final Vulcan_sA vulcan_sA = this;
        return vulcan_sA.Vulcan_m(new Object[] { calendar, sb, new Long(n) });
    }
    
    protected StringBuffer Vulcan_m(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final StringBuffer sb = (StringBuffer)array[1];
        final long n = Vulcan_sA.a ^ (long)array[2];
        final long value = n ^ 0x4E9D61EFBE93L;
        final Vulcan_t[] vulcan_U = this.Vulcan_U;
        final int length = this.Vulcan_U.length;
        final boolean vulcan_p = Vulcan_p();
        int n2 = 0;
        final boolean b = vulcan_p;
    Label_0119_Outer:
        while (true) {
            while (true) {
                Label_0124: {
                    if (n2 >= length) {
                        break Label_0124;
                    }
                    vulcan_U[n2].Vulcan_T(new Object[] { sb, calendar, new Long(value) });
                    ++n2;
                    if (b) {
                        continue Label_0119_Outer;
                    }
                }
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return sb;
    }
    
    public Object parseObject(final String s, final ParsePosition parsePosition) {
        parsePosition.setIndex(0);
        parsePosition.setErrorIndex(0);
        return null;
    }
    
    public String Vulcan_P(final Object[] array) {
        return this.Vulcan_T;
    }
    
    public TimeZone Vulcan_t(final Object[] array) {
        return this.Vulcan_L;
    }
    
    public boolean Vulcan_x(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public Locale Vulcan_L(final Object[] array) {
        return this.Vulcan_g;
    }
    
    public int Vulcan_h(final Object[] array) {
        return this.Vulcan_J;
    }
    
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          43861597002253
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_i:()Z
        //    11: istore          4
        //    13: aload_1        
        //    14: iload           4
        //    16: ifne            39
        //    19: instanceof      Lac/vulcan/anticheat/Vulcan_sA;
        //    22: ifne            38
        //    25: goto            32
        //    28: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //    31: athrow         
        //    32: iconst_0       
        //    33: ireturn        
        //    34: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //    37: athrow         
        //    38: aload_1        
        //    39: checkcast       Lac/vulcan/anticheat/Vulcan_sA;
        //    42: astore          5
        //    44: aload_0        
        //    45: iload           4
        //    47: ifne            103
        //    50: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_T:Ljava/lang/String;
        //    53: aload           5
        //    55: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_T:Ljava/lang/String;
        //    58: if_acmpeq       102
        //    61: goto            68
        //    64: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //    67: athrow         
        //    68: aload_0        
        //    69: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_T:Ljava/lang/String;
        //    72: aload           5
        //    74: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_T:Ljava/lang/String;
        //    77: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    80: iload           4
        //    82: ifne            280
        //    85: goto            92
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //    91: athrow         
        //    92: ifeq            279
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iload           4
        //   105: ifne            161
        //   108: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_L:Ljava/util/TimeZone;
        //   111: aload           5
        //   113: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_L:Ljava/util/TimeZone;
        //   116: if_acmpeq       160
        //   119: goto            126
        //   122: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   125: athrow         
        //   126: aload_0        
        //   127: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_L:Ljava/util/TimeZone;
        //   130: aload           5
        //   132: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_L:Ljava/util/TimeZone;
        //   135: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   138: iload           4
        //   140: ifne            280
        //   143: goto            150
        //   146: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   149: athrow         
        //   150: ifeq            279
        //   153: goto            160
        //   156: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   159: athrow         
        //   160: aload_0        
        //   161: iload           4
        //   163: ifne            219
        //   166: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_g:Ljava/util/Locale;
        //   169: aload           5
        //   171: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_g:Ljava/util/Locale;
        //   174: if_acmpeq       218
        //   177: goto            184
        //   180: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   183: athrow         
        //   184: aload_0        
        //   185: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_g:Ljava/util/Locale;
        //   188: aload           5
        //   190: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_g:Ljava/util/Locale;
        //   193: invokevirtual   java/util/Locale.equals:(Ljava/lang/Object;)Z
        //   196: iload           4
        //   198: ifne            280
        //   201: goto            208
        //   204: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   207: athrow         
        //   208: ifeq            279
        //   211: goto            218
        //   214: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   217: athrow         
        //   218: aload_0        
        //   219: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_P:Z
        //   222: iload           4
        //   224: ifne            280
        //   227: aload           5
        //   229: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_P:Z
        //   232: if_icmpne       279
        //   235: goto            242
        //   238: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   241: athrow         
        //   242: aload_0        
        //   243: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_M:Z
        //   246: iload           4
        //   248: ifne            280
        //   251: goto            258
        //   254: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   257: athrow         
        //   258: aload           5
        //   260: getfield        ac/vulcan/anticheat/Vulcan_sA.Vulcan_M:Z
        //   263: if_icmpne       279
        //   266: goto            273
        //   269: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   272: athrow         
        //   273: iconst_1       
        //   274: ireturn        
        //   275: invokestatic    ac/vulcan/anticheat/Vulcan_sA.a:(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException;
        //   278: athrow         
        //   279: iconst_0       
        //   280: ireturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                          
        //  -----  -----  -----  -----  ------------------------------
        //  13     25     28     32     Ljava/lang/ClassCastException;
        //  19     34     34     38     Ljava/lang/ClassCastException;
        //  44     61     64     68     Ljava/lang/ClassCastException;
        //  50     85     88     92     Ljava/lang/ClassCastException;
        //  68     95     98     102    Ljava/lang/ClassCastException;
        //  103    119    122    126    Ljava/lang/ClassCastException;
        //  108    143    146    150    Ljava/lang/ClassCastException;
        //  126    153    156    160    Ljava/lang/ClassCastException;
        //  161    177    180    184    Ljava/lang/ClassCastException;
        //  166    201    204    208    Ljava/lang/ClassCastException;
        //  184    211    214    218    Ljava/lang/ClassCastException;
        //  219    235    238    242    Ljava/lang/ClassCastException;
        //  227    251    254    258    Ljava/lang/ClassCastException;
        //  242    266    269    273    Ljava/lang/ClassCastException;
        //  258    275    275    279    Ljava/lang/ClassCastException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0068:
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
    
    public int hashCode() {
        final long n = Vulcan_sA.a ^ 0x3445624B98C0L;
        final boolean vulcan_i = Vulcan_i();
        final int n2 = 0 + this.Vulcan_T.hashCode();
        final boolean b = vulcan_i;
        final int n3 = n2 + this.Vulcan_L.hashCode();
        int n4 = 0;
        int vulcan_P = 0;
        Label_0063: {
            Label_0060: {
                try {
                    n4 = n3;
                    vulcan_P = (this.Vulcan_P ? 1 : 0);
                    if (b) {
                        break Label_0060;
                    }
                    if (vulcan_P == 0) {
                        break Label_0063;
                    }
                }
                catch (final ClassCastException ex) {
                    throw a(ex);
                }
            }
            break Label_0063;
        }
        final int n5 = n4 + vulcan_P + this.Vulcan_g.hashCode();
        int n6 = 0;
        int vulcan_M = 0;
        Label_0103: {
            try {
                n6 = n5;
                vulcan_M = (this.Vulcan_M ? 1 : 0);
                if (b) {
                    return n6 + vulcan_M;
                }
                if (vulcan_M == 0) {
                    break Label_0103;
                }
            }
            catch (final ClassCastException ex2) {
                throw a(ex2);
            }
            return n6 + vulcan_M;
        }
        return n6 + vulcan_M;
    }
    
    public String toString() {
        return Vulcan_sA.b[5] + this.Vulcan_T + "]";
    }
    
    private void readObject(final ObjectInputStream objectInputStream, long n) {
        n ^= Vulcan_sA.a;
        final long value = n ^ 0xBF2E01C8456L;
        objectInputStream.defaultReadObject();
        this.Vulcan_L(new Object[] { new Long(value) });
    }
    
    static {
        a = Vulcan_a.a(1593239789341824924L, -3874088441948541424L, null).a(67467496927200L);
        final boolean b2 = false;
        final String[] b3 = new String[8];
        Vulcan_d(b2);
        int n = 0;
        final String s;
        final int length = (s = "?\r7\u001bp5[\u001f\u0000 U 9Z\u0018\u0011rUo \u000f\t\u0000rUu8C\u000f>\u000b9Uo#AK\u0006>Zs'\u0015K\u001c%\nr_a JK\u00153Ot1]\u0005E4TrtC\u0004\u00063Wen\u000f\u001b\"\t>^g5CK\u00153Ot1]\u0005E1Tm$@\u0005\u0000<O:t!%\nr_a JK\u0011;Vet_\n\u0011&^r:\u000f\r\n \u001bl;L\n\t7\u0001 \u000f-\u0004!OD5[\u000e#=Im5[0").length();
        int char1 = 28;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 34);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0180: {
                    if (length2 > 1) {
                        break Label_0180;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 73;
                            case 1 -> 71;
                            case 2 -> 112;
                            case 3 -> 25;
                            case 4 -> 34;
                            case 5 -> 118;
                            default -> 13;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            b3[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "Dk\u0013>\u0000A+*tR.\u0015P<d$U5\u0013\u0015\"egR6\u0004\u000fn\u00066jF6\r\u000b").length();
        int char2 = 28;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 67);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0376: {
                    if (length4 > 1) {
                        break Label_0376;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 73;
                            case 1 -> 71;
                            case 2 -> 112;
                            case 3 -> 25;
                            case 4 -> 34;
                            case 5 -> 118;
                            default -> 13;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            b3[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b3;
        Vulcan_r = new HashMap(7);
        Vulcan_h = new HashMap(7);
        Vulcan_z = new HashMap(7);
        Vulcan_d = new HashMap(7);
        Vulcan_D = new HashMap(7);
    }
    
    public static void Vulcan_d(final boolean vulcan_c) {
        Vulcan_sA.Vulcan_c = vulcan_c;
    }
    
    public static boolean Vulcan_i() {
        return Vulcan_sA.Vulcan_c;
    }
    
    public static boolean Vulcan_p() {
        final boolean vulcan_i = Vulcan_i();
        try {
            if (!vulcan_i) {
                return true;
            }
        }
        catch (final ClassCastException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static ClassCastException a(final ClassCastException ex) {
        return ex;
    }
}
