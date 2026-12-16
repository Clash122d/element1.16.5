// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.TimeZone;

public class Vulcan_QU
{
    public static final String Vulcan_O;
    static final Object Vulcan_P;
    static final Object Vulcan_j;
    static final Object Vulcan_B;
    static final Object Vulcan_z;
    static final Object Vulcan_L;
    static final Object Vulcan_q;
    static final Object Vulcan_R;
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_f(final Object[] array) {
        return Vulcan_x(new Object[] { new Long((long)array[0]), new Long(Vulcan_QU.a ^ (long)array[1] ^ 0x4509F3155E41L), Vulcan_QU.b[7] });
    }
    
    public static String Vulcan_k(final Object[] array) {
        return Vulcan_C(new Object[] { new Long((long)array[0]), Vulcan_QU.b[18], new Boolean(false), new Long(Vulcan_QU.a ^ (long)array[1] ^ 0x3468E6FF8B9FL) });
    }
    
    public static String Vulcan_x(final Object[] array) {
        return Vulcan_C(new Object[] { new Long((long)array[0]), array[2], new Boolean(true), new Long(Vulcan_QU.a ^ (long)array[1] ^ 0x2CB4FDBFD225L) });
    }
    
    public static String Vulcan_C(final Object[] array) {
        long longValue = (long)array[0];
        final String s = (String)array[1];
        final boolean booleanValue = (boolean)array[2];
        final long n2;
        final long n = n2 = (Vulcan_QU.a ^ (long)array[3]);
        final long value = n2 ^ 0x24A9DB28B594L;
        final long value2 = n2 ^ 0x765B9DE4F16EL;
        final long n3 = n2 ^ 0x6DED07BF1731L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        final Vulcan_eE[] vulcan_p = Vulcan_p(new Object[] { new Long(value), s });
        int n4 = 0;
        int n5 = 0;
        final int n6 = vulcan_i ? 1 : 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        Vulcan_eE[] array2 = null;
        Label_0495: {
            boolean b4 = false;
            Label_0426: {
                Label_0393: {
                    int n12 = 0;
                    Label_0354: {
                        Label_0314: {
                            int n10 = 0;
                            Label_0275: {
                                Label_0235: {
                                    Label_0196: {
                                        try {
                                            final boolean vulcan_A;
                                            final boolean b3;
                                            final boolean b2;
                                            final boolean b = b2 = (b3 = (vulcan_A = (b4 = Vulcan_eE.Vulcan_A(new Object[] { new Long(value2), vulcan_p, Vulcan_QU.Vulcan_B }))));
                                            if (n6 != 0) {
                                                break Label_0235;
                                            }
                                            if (!b) {
                                                break Label_0196;
                                            }
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        n4 = (int)(longValue / 86400000L);
                                        longValue -= n4 * 86400000L;
                                    }
                                    boolean vulcan_A;
                                    boolean b2;
                                    boolean b3 = b2 = (vulcan_A = (b4 = Vulcan_eE.Vulcan_A(new Object[] { new Long(value2), vulcan_p, Vulcan_QU.Vulcan_z })));
                                    try {
                                        final int n11;
                                        n10 = (n11 = n6);
                                        if (n < 0L) {
                                            break Label_0314;
                                        }
                                        if (n10 != 0) {
                                            break Label_0314;
                                        }
                                        if (!b2) {
                                            break Label_0275;
                                        }
                                    }
                                    catch (final RuntimeException ex2) {
                                        throw a(ex2);
                                    }
                                }
                                n5 = (int)(longValue / 3600000L);
                                longValue -= n5 * 3600000L;
                            }
                            boolean b3;
                            boolean vulcan_A = b3 = (b4 = Vulcan_eE.Vulcan_A(new Object[] { new Long(value2), vulcan_p, Vulcan_QU.Vulcan_L }));
                            try {
                                n12 = n6;
                                if (n < 0L) {
                                    break Label_0393;
                                }
                                if (n10 != 0) {
                                    break Label_0393;
                                }
                                if (!b3) {
                                    break Label_0354;
                                }
                            }
                            catch (final RuntimeException ex3) {
                                throw a(ex3);
                            }
                        }
                        n7 = (int)(longValue / 60000L);
                        longValue -= n7 * 60000L;
                    }
                    boolean vulcan_A;
                    b4 = (vulcan_A = Vulcan_eE.Vulcan_A(new Object[] { new Long(value2), vulcan_p, Vulcan_QU.Vulcan_q }));
                    try {
                        if (n12 != 0) {
                            break Label_0426;
                        }
                        if (!vulcan_A) {
                            break Label_0426;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                n8 = (int)(longValue / 1000L);
                longValue -= n8 * 1000L;
                try {
                    array2 = vulcan_p;
                    final int n14;
                    final int n13 = n14 = n6;
                    if (n < 0L) {
                        return Vulcan_T(new Object[] { array2, new Integer(n14), new Integer(0), new Integer(n4), new Integer(n5), new Integer(n7), new Long(n3), new Integer(n8), new Integer(n9), new Boolean(booleanValue) });
                    }
                    if (n13 != 0) {
                        break Label_0495;
                    }
                    b4 = Vulcan_eE.Vulcan_A(new Object[] { new Long(value2), array2, Vulcan_QU.Vulcan_R });
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            if (b4) {
                n9 = (int)longValue;
            }
        }
        int n14 = 0;
        return Vulcan_T(new Object[] { array2, new Integer(n14), new Integer(0), new Integer(n4), new Integer(n5), new Integer(n7), new Long(n3), new Integer(n8), new Integer(n9), new Boolean(booleanValue) });
    }
    
    public static String Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final boolean booleanValue2 = (boolean)array[2];
        final long n2;
        final long n = n2 = (Vulcan_QU.a ^ (long)array[3]);
        final long value = n2 ^ 0x4796925E0E0AL;
        final long value2 = n2 ^ 0x3FE43BBB4556L;
        final boolean vulcan_i = Vulcan_sA.Vulcan_i();
        String s = Vulcan_x(new Object[] { new Long(longValue), new Long(value), Vulcan_QU.b[17] });
        final boolean b = vulcan_i;
        int length3 = 0;
        Label_0517: {
            try {
                final int length;
                final int n3 = length = (booleanValue ? 1 : 0);
                if (b) {
                    break Label_0517;
                }
                if (n3 == 0) {
                    break Label_0517;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            s = " " + s;
            final String vulcan_J = Vulcan_eo.Vulcan_J(new Object[] { s, new Long(value2), Vulcan_QU.b[19], "" });
            Label_0494: {
                int n4 = 0;
                boolean b2 = false;
                Label_0489: {
                    try {
                        final int length;
                        n4 = (length = vulcan_J.length());
                        int length2;
                        final int n5 = length2 = (b ? 1 : 0);
                        if (n > 0L) {
                            if (n5 != 0) {
                                break Label_0494;
                            }
                            length2 = s.length();
                        }
                        if (n4 == length2) {
                            break Label_0489;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    s = vulcan_J;
                    final String vulcan_J2 = Vulcan_eo.Vulcan_J(new Object[] { s, new Long(value2), Vulcan_QU.b[3], "" });
                    try {
                        length3 = vulcan_J2.length();
                        int length4;
                        final int n6 = length4 = (b ? 1 : 0);
                        if (n > 0L) {
                            if (n6 != 0) {
                                break Label_0494;
                            }
                            length4 = s.length();
                        }
                        if (length3 == length4) {
                            break Label_0489;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    final String s2 = s = Vulcan_eo.Vulcan_J(new Object[] { vulcan_J2, new Long(value2), Vulcan_QU.b[0], "" });
                    try {
                        final int length5 = s2.length();
                        b2 = b;
                        if (n < 0L) {
                            break Label_0494;
                        }
                        if (b2) {
                            break Label_0494;
                        }
                        if (length5 == s.length()) {
                            break Label_0489;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                    s = Vulcan_eo.Vulcan_J(new Object[] { s2, new Long(value2), Vulcan_QU.b[2], "" });
                }
                s.length();
                try {
                    if (b2) {
                        break Label_0517;
                    }
                    if (n4 == 0) {
                        break Label_0517;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            s = s.substring(1);
        }
        String s3 = null;
        Label_0823: {
            if (length3 != 0) {
                final String vulcan_J3 = Vulcan_eo.Vulcan_J(new Object[] { s, new Long(value2), Vulcan_QU.b[5], "" });
                try {
                    s3 = vulcan_J3;
                    if (b) {
                        return s3;
                    }
                    if (s3.length() == s.length()) {
                        break Label_0823;
                    }
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
                s = vulcan_J3;
                final String vulcan_J4 = Vulcan_eo.Vulcan_J(new Object[] { s, new Long(value2), Vulcan_QU.b[16], "" });
                try {
                    final String s4 = vulcan_J4;
                    if (b) {
                        return s3;
                    }
                    if (s4.length() == s.length()) {
                        break Label_0823;
                    }
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
                s = vulcan_J4;
                final String vulcan_J5 = Vulcan_eo.Vulcan_J(new Object[] { s, new Long(value2), Vulcan_QU.b[1], "" });
                try {
                    final String s5 = vulcan_J5;
                    if (b) {
                        return s3;
                    }
                    if (s5.length() == s.length()) {
                        break Label_0823;
                    }
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
                s = Vulcan_eo.Vulcan_J(new Object[] { vulcan_J5, new Long(value2), Vulcan_QU.b[10], "" });
            }
        }
        final String string = " " + s;
        final long value3 = value2;
        final String[] b3 = Vulcan_QU.b;
        Vulcan_eo.Vulcan_J(new Object[] { Vulcan_eo.Vulcan_J(new Object[] { Vulcan_eo.Vulcan_J(new Object[] { Vulcan_eo.Vulcan_J(new Object[] { string, new Long(value3), b3[4], b3[15] }), new Long(value2), b3[12], b3[14] }), new Long(value2), b3[11], b3[6] }), new Long(value2), b3[13], b3[8] }).trim();
        return s3;
    }
    
    public static String Vulcan_Z(final Object[] array) {
        return Vulcan_c(new Object[] { new Long((long)array[0]), new Long((long)array[1]), Vulcan_QU.b[9], new Boolean(false), new Long(Vulcan_QU.a ^ (long)array[2] ^ 0x76C286B83A0DL), TimeZone.getDefault() });
    }
    
    public static String Vulcan_u(final Object[] array) {
        return Vulcan_c(new Object[] { new Long((long)array[0]), new Long((long)array[1]), array[3], new Boolean(true), new Long(Vulcan_QU.a ^ (long)array[2] ^ 0x7374F319182AL), TimeZone.getDefault() });
    }
    
    public static String Vulcan_c(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/String;
        //    28: astore          6
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Boolean;
        //    36: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    39: istore_1       
        //    40: dup            
        //    41: iconst_4       
        //    42: aaload         
        //    43: checkcast       Ljava/lang/Long;
        //    46: invokevirtual   java/lang/Long.longValue:()J
        //    49: lstore          7
        //    51: dup            
        //    52: iconst_5       
        //    53: aaload         
        //    54: checkcast       Ljava/util/TimeZone;
        //    57: astore          9
        //    59: pop            
        //    60: getstatic       ac/vulcan/anticheat/Vulcan_QU.a:J
        //    63: lload           7
        //    65: lxor           
        //    66: lstore          7
        //    68: lload           7
        //    70: dup2           
        //    71: ldc2_w          102898411190969
        //    74: lxor           
        //    75: lstore          10
        //    77: dup2           
        //    78: ldc2_w          16937773137475
        //    81: lxor           
        //    82: lstore          12
        //    84: dup2           
        //    85: ldc2_w          22888881625116
        //    88: lxor           
        //    89: lstore          14
        //    91: pop2           
        //    92: lload           10
        //    94: aload           6
        //    96: iconst_2       
        //    97: anewarray       Ljava/lang/Object;
        //   100: dup_x1         
        //   101: swap           
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: new             Ljava/lang/Long;
        //   111: dup_x2         
        //   112: dup_x2         
        //   113: pop            
        //   114: invokespecial   java/lang/Long.<init>:(J)V
        //   117: iconst_0       
        //   118: swap           
        //   119: aastore        
        //   120: invokestatic    ac/vulcan/anticheat/Vulcan_QU.Vulcan_p:([Ljava/lang/Object;)[Lac/vulcan/anticheat/Vulcan_eE;
        //   123: astore          18
        //   125: aload           9
        //   127: invokestatic    java/util/Calendar.getInstance:(Ljava/util/TimeZone;)Ljava/util/Calendar;
        //   130: astore          19
        //   132: aload           19
        //   134: new             Ljava/util/Date;
        //   137: dup            
        //   138: lload_2        
        //   139: invokespecial   java/util/Date.<init>:(J)V
        //   142: invokevirtual   java/util/Calendar.setTime:(Ljava/util/Date;)V
        //   145: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //   148: aload           9
        //   150: invokestatic    java/util/Calendar.getInstance:(Ljava/util/TimeZone;)Ljava/util/Calendar;
        //   153: astore          20
        //   155: aload           20
        //   157: new             Ljava/util/Date;
        //   160: dup            
        //   161: lload           4
        //   163: invokespecial   java/util/Date.<init>:(J)V
        //   166: invokevirtual   java/util/Calendar.setTime:(Ljava/util/Date;)V
        //   169: aload           20
        //   171: bipush          14
        //   173: invokevirtual   java/util/Calendar.get:(I)I
        //   176: aload           19
        //   178: bipush          14
        //   180: invokevirtual   java/util/Calendar.get:(I)I
        //   183: isub           
        //   184: istore          21
        //   186: aload           20
        //   188: bipush          13
        //   190: invokevirtual   java/util/Calendar.get:(I)I
        //   193: aload           19
        //   195: bipush          13
        //   197: invokevirtual   java/util/Calendar.get:(I)I
        //   200: isub           
        //   201: istore          22
        //   203: istore          16
        //   205: aload           20
        //   207: bipush          12
        //   209: invokevirtual   java/util/Calendar.get:(I)I
        //   212: aload           19
        //   214: bipush          12
        //   216: invokevirtual   java/util/Calendar.get:(I)I
        //   219: isub           
        //   220: istore          23
        //   222: aload           20
        //   224: bipush          11
        //   226: invokevirtual   java/util/Calendar.get:(I)I
        //   229: aload           19
        //   231: bipush          11
        //   233: invokevirtual   java/util/Calendar.get:(I)I
        //   236: isub           
        //   237: istore          24
        //   239: aload           20
        //   241: iconst_5       
        //   242: invokevirtual   java/util/Calendar.get:(I)I
        //   245: aload           19
        //   247: iconst_5       
        //   248: invokevirtual   java/util/Calendar.get:(I)I
        //   251: isub           
        //   252: istore          25
        //   254: aload           20
        //   256: iconst_2       
        //   257: invokevirtual   java/util/Calendar.get:(I)I
        //   260: aload           19
        //   262: iconst_2       
        //   263: invokevirtual   java/util/Calendar.get:(I)I
        //   266: isub           
        //   267: istore          26
        //   269: aload           20
        //   271: iconst_1       
        //   272: invokevirtual   java/util/Calendar.get:(I)I
        //   275: aload           19
        //   277: iconst_1       
        //   278: invokevirtual   java/util/Calendar.get:(I)I
        //   281: isub           
        //   282: istore          27
        //   284: iload           21
        //   286: ifge            342
        //   289: iinc_w          21, 1000
        //   295: iinc            22, -1
        //   298: iload           16
        //   300: lload           7
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            386
        //   307: ifeq            384
        //   310: iload           16
        //   312: ifne            284
        //   315: lload           7
        //   317: lconst_0       
        //   318: lcmp           
        //   319: ifle            298
        //   322: goto            329
        //   325: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   332: istore          17
        //   334: iinc            17, 1
        //   337: iload           17
        //   339: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   342: iload           22
        //   344: ifge            384
        //   347: iinc            22, 60
        //   350: iinc            23, -1
        //   353: iload           16
        //   355: lload           7
        //   357: lconst_0       
        //   358: lcmp           
        //   359: ifle            442
        //   362: ifeq            440
        //   365: iload           16
        //   367: ifne            342
        //   370: lload           7
        //   372: lconst_0       
        //   373: lcmp           
        //   374: ifle            353
        //   377: goto            384
        //   380: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   383: athrow         
        //   384: iload           23
        //   386: lload           7
        //   388: lconst_0       
        //   389: lcmp           
        //   390: ifle            404
        //   393: ifge            440
        //   396: iinc            23, 60
        //   399: iinc            24, -1
        //   402: iload           16
        //   404: lload           7
        //   406: lconst_0       
        //   407: lcmp           
        //   408: ifle            528
        //   411: ifeq            489
        //   414: goto            421
        //   417: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   420: athrow         
        //   421: iload           16
        //   423: ifne            384
        //   426: lload           7
        //   428: lconst_0       
        //   429: lcmp           
        //   430: iflt            384
        //   433: goto            440
        //   436: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: iload           24
        //   442: lload           7
        //   444: lconst_0       
        //   445: lcmp           
        //   446: ifle            460
        //   449: ifge            489
        //   452: iinc            24, 24
        //   455: iinc            25, -1
        //   458: iload           16
        //   460: ifeq            797
        //   463: goto            470
        //   466: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   469: athrow         
        //   470: iload           16
        //   472: ifne            440
        //   475: lload           7
        //   477: lconst_0       
        //   478: lcmp           
        //   479: ifle            440
        //   482: goto            489
        //   485: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: lload           12
        //   491: aload           18
        //   493: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_j:Ljava/lang/Object;
        //   496: iconst_3       
        //   497: anewarray       Ljava/lang/Object;
        //   500: dup_x1         
        //   501: swap           
        //   502: iconst_2       
        //   503: swap           
        //   504: aastore        
        //   505: dup_x1         
        //   506: swap           
        //   507: iconst_1       
        //   508: swap           
        //   509: aastore        
        //   510: dup_x2         
        //   511: dup_x2         
        //   512: pop            
        //   513: new             Ljava/lang/Long;
        //   516: dup_x2         
        //   517: dup_x2         
        //   518: pop            
        //   519: invokespecial   java/lang/Long.<init>:(J)V
        //   522: iconst_0       
        //   523: swap           
        //   524: aastore        
        //   525: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //   528: iload           16
        //   530: lload           7
        //   532: lconst_0       
        //   533: lcmp           
        //   534: ifle            838
        //   537: ifeq            836
        //   540: ifeq            797
        //   543: goto            550
        //   546: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   549: athrow         
        //   550: iload           25
        //   552: ifge            614
        //   555: goto            562
        //   558: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   561: athrow         
        //   562: iload           25
        //   564: aload           19
        //   566: iconst_5       
        //   567: invokevirtual   java/util/Calendar.getActualMaximum:(I)I
        //   570: iadd           
        //   571: istore          25
        //   573: iinc            26, -1
        //   576: aload           19
        //   578: iconst_2       
        //   579: iconst_1       
        //   580: invokevirtual   java/util/Calendar.add:(II)V
        //   583: iload           16
        //   585: lload           7
        //   587: lconst_0       
        //   588: lcmp           
        //   589: iflt            695
        //   592: ifeq            656
        //   595: iload           16
        //   597: ifne            550
        //   600: lload           7
        //   602: lconst_0       
        //   603: lcmp           
        //   604: ifle            583
        //   607: goto            614
        //   610: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   613: athrow         
        //   614: iload           26
        //   616: ifge            656
        //   619: iinc            26, 12
        //   622: iinc            27, -1
        //   625: iload           16
        //   627: lload           7
        //   629: lconst_0       
        //   630: lcmp           
        //   631: ifle            639
        //   634: ifeq            1211
        //   637: iload           16
        //   639: ifne            614
        //   642: lload           7
        //   644: lconst_0       
        //   645: lcmp           
        //   646: ifle            625
        //   649: goto            656
        //   652: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   655: athrow         
        //   656: lload           12
        //   658: aload           18
        //   660: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_P:Ljava/lang/Object;
        //   663: iconst_3       
        //   664: anewarray       Ljava/lang/Object;
        //   667: dup_x1         
        //   668: swap           
        //   669: iconst_2       
        //   670: swap           
        //   671: aastore        
        //   672: dup_x1         
        //   673: swap           
        //   674: iconst_1       
        //   675: swap           
        //   676: aastore        
        //   677: dup_x2         
        //   678: dup_x2         
        //   679: pop            
        //   680: new             Ljava/lang/Long;
        //   683: dup_x2         
        //   684: dup_x2         
        //   685: pop            
        //   686: invokespecial   java/lang/Long.<init>:(J)V
        //   689: iconst_0       
        //   690: swap           
        //   691: aastore        
        //   692: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //   695: iload           16
        //   697: ifeq            1250
        //   700: ifne            1211
        //   703: goto            710
        //   706: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   709: athrow         
        //   710: iload           27
        //   712: iload           16
        //   714: lload           7
        //   716: lconst_0       
        //   717: lcmp           
        //   718: ifle            1252
        //   721: ifeq            1250
        //   724: goto            731
        //   727: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   730: athrow         
        //   731: ifeq            1211
        //   734: goto            741
        //   737: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   740: athrow         
        //   741: iload           27
        //   743: ifeq            1211
        //   746: goto            753
        //   749: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   752: athrow         
        //   753: iload           26
        //   755: bipush          12
        //   757: iload           27
        //   759: imul           
        //   760: iadd           
        //   761: istore          26
        //   763: iconst_0       
        //   764: istore          27
        //   766: iload           16
        //   768: lload           7
        //   770: lconst_0       
        //   771: lcmp           
        //   772: ifle            780
        //   775: ifeq            1285
        //   778: iload           16
        //   780: ifne            741
        //   783: lload           7
        //   785: lconst_0       
        //   786: lcmp           
        //   787: iflt            766
        //   790: goto            797
        //   793: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   796: athrow         
        //   797: lload           12
        //   799: aload           18
        //   801: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_P:Ljava/lang/Object;
        //   804: iconst_3       
        //   805: anewarray       Ljava/lang/Object;
        //   808: dup_x1         
        //   809: swap           
        //   810: iconst_2       
        //   811: swap           
        //   812: aastore        
        //   813: dup_x1         
        //   814: swap           
        //   815: iconst_1       
        //   816: swap           
        //   817: aastore        
        //   818: dup_x2         
        //   819: dup_x2         
        //   820: pop            
        //   821: new             Ljava/lang/Long;
        //   824: dup_x2         
        //   825: dup_x2         
        //   826: pop            
        //   827: invokespecial   java/lang/Long.<init>:(J)V
        //   830: iconst_0       
        //   831: swap           
        //   832: aastore        
        //   833: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //   836: iload           16
        //   838: lload           7
        //   840: lconst_0       
        //   841: lcmp           
        //   842: iflt            1085
        //   845: ifeq            1079
        //   848: ifne            1073
        //   851: goto            858
        //   854: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   857: athrow         
        //   858: aload           20
        //   860: iconst_1       
        //   861: invokevirtual   java/util/Calendar.get:(I)I
        //   864: istore          28
        //   866: iload           26
        //   868: iload           16
        //   870: lload           7
        //   872: lconst_0       
        //   873: lcmp           
        //   874: ifle            901
        //   877: ifeq            899
        //   880: ifge            893
        //   883: goto            890
        //   886: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   889: athrow         
        //   890: iinc            28, -1
        //   893: aload           19
        //   895: iconst_1       
        //   896: invokevirtual   java/util/Calendar.get:(I)I
        //   899: iload           28
        //   901: lload           7
        //   903: lconst_0       
        //   904: lcmp           
        //   905: iflt            938
        //   908: if_icmpeq       1063
        //   911: iload           25
        //   913: aload           19
        //   915: bipush          6
        //   917: invokevirtual   java/util/Calendar.getActualMaximum:(I)I
        //   920: aload           19
        //   922: bipush          6
        //   924: invokevirtual   java/util/Calendar.get:(I)I
        //   927: isub           
        //   928: iadd           
        //   929: istore          25
        //   931: aload           19
        //   933: instanceof      Ljava/util/GregorianCalendar;
        //   936: iload           16
        //   938: lload           7
        //   940: lconst_0       
        //   941: lcmp           
        //   942: iflt            950
        //   945: ifeq            1071
        //   948: iload           16
        //   950: ifeq            1056
        //   953: goto            960
        //   956: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   959: athrow         
        //   960: lload           7
        //   962: lconst_0       
        //   963: lcmp           
        //   964: iflt            1048
        //   967: ifeq            1039
        //   970: goto            977
        //   973: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   976: athrow         
        //   977: aload           19
        //   979: iconst_2       
        //   980: invokevirtual   java/util/Calendar.get:(I)I
        //   983: iconst_1       
        //   984: iload           16
        //   986: ifeq            1055
        //   989: goto            996
        //   992: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   995: athrow         
        //   996: if_icmpne       1039
        //   999: goto            1006
        //  1002: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1005: athrow         
        //  1006: aload           19
        //  1008: iconst_5       
        //  1009: invokevirtual   java/util/Calendar.get:(I)I
        //  1012: bipush          29
        //  1014: iload           16
        //  1016: ifeq            1055
        //  1019: goto            1026
        //  1022: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1025: athrow         
        //  1026: if_icmpne       1039
        //  1029: goto            1036
        //  1032: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1035: athrow         
        //  1036: iinc            25, 1
        //  1039: aload           19
        //  1041: iconst_1       
        //  1042: iconst_1       
        //  1043: invokevirtual   java/util/Calendar.add:(II)V
        //  1046: iload           25
        //  1048: aload           19
        //  1050: bipush          6
        //  1052: invokevirtual   java/util/Calendar.get:(I)I
        //  1055: iadd           
        //  1056: istore          25
        //  1058: iload           16
        //  1060: ifne            893
        //  1063: lload           7
        //  1065: lconst_0       
        //  1066: lcmp           
        //  1067: iflt            931
        //  1070: iconst_0       
        //  1071: istore          27
        //  1073: aload           19
        //  1075: iconst_2       
        //  1076: invokevirtual   java/util/Calendar.get:(I)I
        //  1079: aload           20
        //  1081: iconst_2       
        //  1082: invokevirtual   java/util/Calendar.get:(I)I
        //  1085: lload           7
        //  1087: lconst_0       
        //  1088: lcmp           
        //  1089: iflt            1103
        //  1092: if_icmpeq       1144
        //  1095: iload           25
        //  1097: aload           19
        //  1099: iconst_5       
        //  1100: invokevirtual   java/util/Calendar.getActualMaximum:(I)I
        //  1103: iadd           
        //  1104: istore          25
        //  1106: aload           19
        //  1108: iconst_2       
        //  1109: iconst_1       
        //  1110: invokevirtual   java/util/Calendar.add:(II)V
        //  1113: iload           16
        //  1115: lload           7
        //  1117: lconst_0       
        //  1118: lcmp           
        //  1119: ifle            1149
        //  1122: ifeq            1147
        //  1125: iload           16
        //  1127: ifne            1073
        //  1130: lload           7
        //  1132: lconst_0       
        //  1133: lcmp           
        //  1134: iflt            1144
        //  1137: goto            1144
        //  1140: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1143: athrow         
        //  1144: iconst_0       
        //  1145: istore          26
        //  1147: iload           25
        //  1149: lload           7
        //  1151: lconst_0       
        //  1152: lcmp           
        //  1153: ifle            1182
        //  1156: ifge            1211
        //  1159: iload           25
        //  1161: aload           19
        //  1163: iconst_5       
        //  1164: invokevirtual   java/util/Calendar.getActualMaximum:(I)I
        //  1167: iadd           
        //  1168: istore          25
        //  1170: iinc            26, -1
        //  1173: aload           19
        //  1175: iconst_2       
        //  1176: iconst_1       
        //  1177: invokevirtual   java/util/Calendar.add:(II)V
        //  1180: iload           16
        //  1182: lload           7
        //  1184: lconst_0       
        //  1185: lcmp           
        //  1186: ifle            1194
        //  1189: ifeq            1285
        //  1192: iload           16
        //  1194: ifne            1147
        //  1197: lload           7
        //  1199: lconst_0       
        //  1200: lcmp           
        //  1201: ifle            1211
        //  1204: goto            1211
        //  1207: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1210: athrow         
        //  1211: lload           12
        //  1213: aload           18
        //  1215: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_B:Ljava/lang/Object;
        //  1218: iconst_3       
        //  1219: anewarray       Ljava/lang/Object;
        //  1222: dup_x1         
        //  1223: swap           
        //  1224: iconst_2       
        //  1225: swap           
        //  1226: aastore        
        //  1227: dup_x1         
        //  1228: swap           
        //  1229: iconst_1       
        //  1230: swap           
        //  1231: aastore        
        //  1232: dup_x2         
        //  1233: dup_x2         
        //  1234: pop            
        //  1235: new             Ljava/lang/Long;
        //  1238: dup_x2         
        //  1239: dup_x2         
        //  1240: pop            
        //  1241: invokespecial   java/lang/Long.<init>:(J)V
        //  1244: iconst_0       
        //  1245: swap           
        //  1246: aastore        
        //  1247: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //  1250: iload           16
        //  1252: lload           7
        //  1254: lconst_0       
        //  1255: lcmp           
        //  1256: ifle            1326
        //  1259: ifeq            1324
        //  1262: ifne            1285
        //  1265: goto            1272
        //  1268: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1271: athrow         
        //  1272: iload           24
        //  1274: bipush          24
        //  1276: iload           25
        //  1278: imul           
        //  1279: iadd           
        //  1280: istore          24
        //  1282: iconst_0       
        //  1283: istore          25
        //  1285: lload           12
        //  1287: aload           18
        //  1289: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_z:Ljava/lang/Object;
        //  1292: iconst_3       
        //  1293: anewarray       Ljava/lang/Object;
        //  1296: dup_x1         
        //  1297: swap           
        //  1298: iconst_2       
        //  1299: swap           
        //  1300: aastore        
        //  1301: dup_x1         
        //  1302: swap           
        //  1303: iconst_1       
        //  1304: swap           
        //  1305: aastore        
        //  1306: dup_x2         
        //  1307: dup_x2         
        //  1308: pop            
        //  1309: new             Ljava/lang/Long;
        //  1312: dup_x2         
        //  1313: dup_x2         
        //  1314: pop            
        //  1315: invokespecial   java/lang/Long.<init>:(J)V
        //  1318: iconst_0       
        //  1319: swap           
        //  1320: aastore        
        //  1321: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //  1324: iload           16
        //  1326: lload           7
        //  1328: lconst_0       
        //  1329: lcmp           
        //  1330: iflt            1400
        //  1333: ifeq            1398
        //  1336: ifne            1359
        //  1339: goto            1346
        //  1342: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1345: athrow         
        //  1346: iload           23
        //  1348: bipush          60
        //  1350: iload           24
        //  1352: imul           
        //  1353: iadd           
        //  1354: istore          23
        //  1356: iconst_0       
        //  1357: istore          24
        //  1359: lload           12
        //  1361: aload           18
        //  1363: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_L:Ljava/lang/Object;
        //  1366: iconst_3       
        //  1367: anewarray       Ljava/lang/Object;
        //  1370: dup_x1         
        //  1371: swap           
        //  1372: iconst_2       
        //  1373: swap           
        //  1374: aastore        
        //  1375: dup_x1         
        //  1376: swap           
        //  1377: iconst_1       
        //  1378: swap           
        //  1379: aastore        
        //  1380: dup_x2         
        //  1381: dup_x2         
        //  1382: pop            
        //  1383: new             Ljava/lang/Long;
        //  1386: dup_x2         
        //  1387: dup_x2         
        //  1388: pop            
        //  1389: invokespecial   java/lang/Long.<init>:(J)V
        //  1392: iconst_0       
        //  1393: swap           
        //  1394: aastore        
        //  1395: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //  1398: iload           16
        //  1400: ifeq            1486
        //  1403: ifne            1426
        //  1406: goto            1413
        //  1409: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1412: athrow         
        //  1413: iload           22
        //  1415: bipush          60
        //  1417: iload           23
        //  1419: imul           
        //  1420: iadd           
        //  1421: istore          22
        //  1423: iconst_0       
        //  1424: istore          23
        //  1426: aload           18
        //  1428: iload           16
        //  1430: lload           7
        //  1432: lconst_0       
        //  1433: lcmp           
        //  1434: iflt            1507
        //  1437: ifeq            1505
        //  1440: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_q:Ljava/lang/Object;
        //  1443: lload           12
        //  1445: dup2_x2        
        //  1446: pop2           
        //  1447: iconst_3       
        //  1448: anewarray       Ljava/lang/Object;
        //  1451: dup_x1         
        //  1452: swap           
        //  1453: iconst_2       
        //  1454: swap           
        //  1455: aastore        
        //  1456: dup_x1         
        //  1457: swap           
        //  1458: iconst_1       
        //  1459: swap           
        //  1460: aastore        
        //  1461: dup_x2         
        //  1462: dup_x2         
        //  1463: pop            
        //  1464: new             Ljava/lang/Long;
        //  1467: dup_x2         
        //  1468: dup_x2         
        //  1469: pop            
        //  1470: invokespecial   java/lang/Long.<init>:(J)V
        //  1473: iconst_0       
        //  1474: swap           
        //  1475: aastore        
        //  1476: invokestatic    ac/vulcan/anticheat/Vulcan_eE.Vulcan_A:([Ljava/lang/Object;)Z
        //  1479: goto            1486
        //  1482: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1485: athrow         
        //  1486: ifne            1503
        //  1489: iload           21
        //  1491: sipush          1000
        //  1494: iload           22
        //  1496: imul           
        //  1497: iadd           
        //  1498: istore          21
        //  1500: iconst_0       
        //  1501: istore          22
        //  1503: aload           18
        //  1505: iload           27
        //  1507: iload           26
        //  1509: iload           25
        //  1511: iload           24
        //  1513: iload           23
        //  1515: lload           14
        //  1517: iload           22
        //  1519: iload           21
        //  1521: iload_1        
        //  1522: bipush          10
        //  1524: anewarray       Ljava/lang/Object;
        //  1527: dup_x1         
        //  1528: swap           
        //  1529: new             Ljava/lang/Boolean;
        //  1532: dup_x1         
        //  1533: swap           
        //  1534: invokespecial   java/lang/Boolean.<init>:(Z)V
        //  1537: bipush          9
        //  1539: swap           
        //  1540: aastore        
        //  1541: dup_x1         
        //  1542: swap           
        //  1543: new             Ljava/lang/Integer;
        //  1546: dup_x1         
        //  1547: swap           
        //  1548: invokespecial   java/lang/Integer.<init>:(I)V
        //  1551: bipush          8
        //  1553: swap           
        //  1554: aastore        
        //  1555: dup_x1         
        //  1556: swap           
        //  1557: new             Ljava/lang/Integer;
        //  1560: dup_x1         
        //  1561: swap           
        //  1562: invokespecial   java/lang/Integer.<init>:(I)V
        //  1565: bipush          7
        //  1567: swap           
        //  1568: aastore        
        //  1569: dup_x2         
        //  1570: dup_x2         
        //  1571: pop            
        //  1572: new             Ljava/lang/Long;
        //  1575: dup_x2         
        //  1576: dup_x2         
        //  1577: pop            
        //  1578: invokespecial   java/lang/Long.<init>:(J)V
        //  1581: bipush          6
        //  1583: swap           
        //  1584: aastore        
        //  1585: dup_x1         
        //  1586: swap           
        //  1587: new             Ljava/lang/Integer;
        //  1590: dup_x1         
        //  1591: swap           
        //  1592: invokespecial   java/lang/Integer.<init>:(I)V
        //  1595: iconst_5       
        //  1596: swap           
        //  1597: aastore        
        //  1598: dup_x1         
        //  1599: swap           
        //  1600: new             Ljava/lang/Integer;
        //  1603: dup_x1         
        //  1604: swap           
        //  1605: invokespecial   java/lang/Integer.<init>:(I)V
        //  1608: iconst_4       
        //  1609: swap           
        //  1610: aastore        
        //  1611: dup_x1         
        //  1612: swap           
        //  1613: new             Ljava/lang/Integer;
        //  1616: dup_x1         
        //  1617: swap           
        //  1618: invokespecial   java/lang/Integer.<init>:(I)V
        //  1621: iconst_3       
        //  1622: swap           
        //  1623: aastore        
        //  1624: dup_x1         
        //  1625: swap           
        //  1626: new             Ljava/lang/Integer;
        //  1629: dup_x1         
        //  1630: swap           
        //  1631: invokespecial   java/lang/Integer.<init>:(I)V
        //  1634: iconst_2       
        //  1635: swap           
        //  1636: aastore        
        //  1637: dup_x1         
        //  1638: swap           
        //  1639: new             Ljava/lang/Integer;
        //  1642: dup_x1         
        //  1643: swap           
        //  1644: invokespecial   java/lang/Integer.<init>:(I)V
        //  1647: iconst_1       
        //  1648: swap           
        //  1649: aastore        
        //  1650: dup_x1         
        //  1651: swap           
        //  1652: iconst_0       
        //  1653: swap           
        //  1654: aastore        
        //  1655: invokestatic    ac/vulcan/anticheat/Vulcan_QU.Vulcan_T:([Ljava/lang/Object;)Ljava/lang/String;
        //  1658: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  289    315    325    329    Ljava/lang/RuntimeException;
        //  347    370    380    384    Ljava/lang/RuntimeException;
        //  384    414    417    421    Ljava/lang/RuntimeException;
        //  396    426    436    440    Ljava/lang/RuntimeException;
        //  440    463    466    470    Ljava/lang/RuntimeException;
        //  452    475    485    489    Ljava/lang/RuntimeException;
        //  489    543    546    550    Ljava/lang/RuntimeException;
        //  540    555    558    562    Ljava/lang/RuntimeException;
        //  573    600    610    614    Ljava/lang/RuntimeException;
        //  619    642    652    656    Ljava/lang/RuntimeException;
        //  656    703    706    710    Ljava/lang/RuntimeException;
        //  700    724    727    731    Ljava/lang/RuntimeException;
        //  710    734    737    741    Ljava/lang/RuntimeException;
        //  731    746    749    753    Ljava/lang/RuntimeException;
        //  766    783    793    797    Ljava/lang/RuntimeException;
        //  836    851    854    858    Ljava/lang/RuntimeException;
        //  866    883    886    890    Ljava/lang/RuntimeException;
        //  931    953    956    960    Ljava/lang/RuntimeException;
        //  948    970    973    977    Ljava/lang/RuntimeException;
        //  960    989    992    996    Ljava/lang/RuntimeException;
        //  977    999    1002   1006   Ljava/lang/RuntimeException;
        //  996    1019   1022   1026   Ljava/lang/RuntimeException;
        //  1006   1029   1032   1036   Ljava/lang/RuntimeException;
        //  1106   1130   1140   1144   Ljava/lang/RuntimeException;
        //  1170   1197   1207   1211   Ljava/lang/RuntimeException;
        //  1250   1265   1268   1272   Ljava/lang/RuntimeException;
        //  1324   1339   1342   1346   Ljava/lang/RuntimeException;
        //  1398   1406   1409   1413   Ljava/lang/RuntimeException;
        //  1426   1479   1482   1486   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0404:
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
    
    static String Vulcan_T(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [Lac/vulcan/anticheat/Vulcan_eE;
        //     7: astore          7
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Integer;
        //    15: invokevirtual   java/lang/Integer.intValue:()I
        //    18: istore          8
        //    20: dup            
        //    21: iconst_2       
        //    22: aaload         
        //    23: checkcast       Ljava/lang/Integer;
        //    26: invokevirtual   java/lang/Integer.intValue:()I
        //    29: istore_1       
        //    30: dup            
        //    31: iconst_3       
        //    32: aaload         
        //    33: checkcast       Ljava/lang/Integer;
        //    36: invokevirtual   java/lang/Integer.intValue:()I
        //    39: istore          11
        //    41: dup            
        //    42: iconst_4       
        //    43: aaload         
        //    44: checkcast       Ljava/lang/Integer;
        //    47: invokevirtual   java/lang/Integer.intValue:()I
        //    50: istore          10
        //    52: dup            
        //    53: iconst_5       
        //    54: aaload         
        //    55: checkcast       Ljava/lang/Integer;
        //    58: invokevirtual   java/lang/Integer.intValue:()I
        //    61: istore          9
        //    63: dup            
        //    64: bipush          6
        //    66: aaload         
        //    67: checkcast       Ljava/lang/Long;
        //    70: invokevirtual   java/lang/Long.longValue:()J
        //    73: lstore          5
        //    75: dup            
        //    76: bipush          7
        //    78: aaload         
        //    79: checkcast       Ljava/lang/Integer;
        //    82: invokevirtual   java/lang/Integer.intValue:()I
        //    85: istore_3       
        //    86: dup            
        //    87: bipush          8
        //    89: aaload         
        //    90: checkcast       Ljava/lang/Integer;
        //    93: invokevirtual   java/lang/Integer.intValue:()I
        //    96: istore          4
        //    98: dup            
        //    99: bipush          9
        //   101: aaload         
        //   102: checkcast       Ljava/lang/Boolean;
        //   105: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   108: istore_2       
        //   109: pop            
        //   110: getstatic       ac/vulcan/anticheat/Vulcan_QU.a:J
        //   113: lload           5
        //   115: lxor           
        //   116: lstore          5
        //   118: lload           5
        //   120: dup2           
        //   121: ldc2_w          132965943579124
        //   124: lxor           
        //   125: lstore          12
        //   127: dup2           
        //   128: ldc2_w          15084329812016
        //   131: lxor           
        //   132: lstore          14
        //   134: pop2           
        //   135: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //   138: new             Lac/vulcan/anticheat/Vulcan__R;
        //   141: dup            
        //   142: invokespecial   ac/vulcan/anticheat/Vulcan__R.<init>:()V
        //   145: astore          17
        //   147: istore          16
        //   149: iconst_0       
        //   150: istore          18
        //   152: aload           7
        //   154: arraylength    
        //   155: istore          19
        //   157: iconst_0       
        //   158: istore          20
        //   160: iload           20
        //   162: iload           19
        //   164: if_icmpge       1718
        //   167: aload           7
        //   169: iload           20
        //   171: aaload         
        //   172: astore          21
        //   174: aload           21
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   ac/vulcan/anticheat/Vulcan_eE.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/Object;
        //   183: astore          22
        //   185: aload           21
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   ac/vulcan/anticheat/Vulcan_eE.Vulcan_e:([Ljava/lang/Object;)I
        //   194: istore          23
        //   196: aload           22
        //   198: lload           5
        //   200: lconst_0       
        //   201: lcmp           
        //   202: ifle            290
        //   205: iload           16
        //   207: ifeq            290
        //   210: instanceof      Ljava/lang/StringBuffer;
        //   213: ifeq            281
        //   216: goto            223
        //   219: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: aload           17
        //   225: aload           22
        //   227: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   230: lload           12
        //   232: dup2_x1        
        //   233: pop2           
        //   234: iconst_2       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x1         
        //   239: swap           
        //   240: iconst_1       
        //   241: swap           
        //   242: aastore        
        //   243: dup_x2         
        //   244: dup_x2         
        //   245: pop            
        //   246: new             Ljava/lang/Long;
        //   249: dup_x2         
        //   250: dup_x2         
        //   251: pop            
        //   252: invokespecial   java/lang/Long.<init>:(J)V
        //   255: iconst_0       
        //   256: swap           
        //   257: aastore        
        //   258: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   261: pop            
        //   262: iload           16
        //   264: lload           5
        //   266: lconst_0       
        //   267: lcmp           
        //   268: ifle            1715
        //   271: ifne            1710
        //   274: goto            281
        //   277: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   280: athrow         
        //   281: aload           22
        //   283: goto            290
        //   286: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_P:Ljava/lang/Object;
        //   293: iload           16
        //   295: lload           5
        //   297: lconst_0       
        //   298: lcmp           
        //   299: iflt            477
        //   302: ifeq            475
        //   305: if_acmpne       463
        //   308: goto            315
        //   311: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: aload           17
        //   317: iload_2        
        //   318: iload           16
        //   320: ifeq            413
        //   323: goto            330
        //   326: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: ifeq            411
        //   333: goto            340
        //   336: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: iload           8
        //   342: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   345: iload           23
        //   347: lload           14
        //   349: bipush          48
        //   351: iconst_4       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x1         
        //   356: swap           
        //   357: new             Ljava/lang/Integer;
        //   360: dup_x1         
        //   361: swap           
        //   362: invokespecial   java/lang/Integer.<init>:(I)V
        //   365: iconst_3       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x2         
        //   369: dup_x2         
        //   370: pop            
        //   371: new             Ljava/lang/Long;
        //   374: dup_x2         
        //   375: dup_x2         
        //   376: pop            
        //   377: invokespecial   java/lang/Long.<init>:(J)V
        //   380: iconst_2       
        //   381: swap           
        //   382: aastore        
        //   383: dup_x1         
        //   384: swap           
        //   385: new             Ljava/lang/Integer;
        //   388: dup_x1         
        //   389: swap           
        //   390: invokespecial   java/lang/Integer.<init>:(I)V
        //   393: iconst_1       
        //   394: swap           
        //   395: aastore        
        //   396: dup_x1         
        //   397: swap           
        //   398: iconst_0       
        //   399: swap           
        //   400: aastore        
        //   401: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   404: goto            416
        //   407: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: iload           8
        //   413: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   416: lload           12
        //   418: dup2_x1        
        //   419: pop2           
        //   420: iconst_2       
        //   421: anewarray       Ljava/lang/Object;
        //   424: dup_x1         
        //   425: swap           
        //   426: iconst_1       
        //   427: swap           
        //   428: aastore        
        //   429: dup_x2         
        //   430: dup_x2         
        //   431: pop            
        //   432: new             Ljava/lang/Long;
        //   435: dup_x2         
        //   436: dup_x2         
        //   437: pop            
        //   438: invokespecial   java/lang/Long.<init>:(J)V
        //   441: iconst_0       
        //   442: swap           
        //   443: aastore        
        //   444: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   447: pop            
        //   448: iconst_0       
        //   449: istore          18
        //   451: iload           16
        //   453: lload           5
        //   455: lconst_0       
        //   456: lcmp           
        //   457: ifle            1715
        //   460: ifne            1710
        //   463: aload           22
        //   465: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_j:Ljava/lang/Object;
        //   468: goto            475
        //   471: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   474: athrow         
        //   475: iload           16
        //   477: lload           5
        //   479: lconst_0       
        //   480: lcmp           
        //   481: iflt            657
        //   484: ifeq            655
        //   487: if_acmpne       643
        //   490: goto            497
        //   493: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: aload           17
        //   499: iload_2        
        //   500: iload           16
        //   502: ifeq            593
        //   505: goto            512
        //   508: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   511: athrow         
        //   512: ifeq            592
        //   515: goto            522
        //   518: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: iload_1        
        //   523: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   526: iload           23
        //   528: lload           14
        //   530: bipush          48
        //   532: iconst_4       
        //   533: anewarray       Ljava/lang/Object;
        //   536: dup_x1         
        //   537: swap           
        //   538: new             Ljava/lang/Integer;
        //   541: dup_x1         
        //   542: swap           
        //   543: invokespecial   java/lang/Integer.<init>:(I)V
        //   546: iconst_3       
        //   547: swap           
        //   548: aastore        
        //   549: dup_x2         
        //   550: dup_x2         
        //   551: pop            
        //   552: new             Ljava/lang/Long;
        //   555: dup_x2         
        //   556: dup_x2         
        //   557: pop            
        //   558: invokespecial   java/lang/Long.<init>:(J)V
        //   561: iconst_2       
        //   562: swap           
        //   563: aastore        
        //   564: dup_x1         
        //   565: swap           
        //   566: new             Ljava/lang/Integer;
        //   569: dup_x1         
        //   570: swap           
        //   571: invokespecial   java/lang/Integer.<init>:(I)V
        //   574: iconst_1       
        //   575: swap           
        //   576: aastore        
        //   577: dup_x1         
        //   578: swap           
        //   579: iconst_0       
        //   580: swap           
        //   581: aastore        
        //   582: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   585: goto            596
        //   588: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   591: athrow         
        //   592: iload_1        
        //   593: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   596: lload           12
        //   598: dup2_x1        
        //   599: pop2           
        //   600: iconst_2       
        //   601: anewarray       Ljava/lang/Object;
        //   604: dup_x1         
        //   605: swap           
        //   606: iconst_1       
        //   607: swap           
        //   608: aastore        
        //   609: dup_x2         
        //   610: dup_x2         
        //   611: pop            
        //   612: new             Ljava/lang/Long;
        //   615: dup_x2         
        //   616: dup_x2         
        //   617: pop            
        //   618: invokespecial   java/lang/Long.<init>:(J)V
        //   621: iconst_0       
        //   622: swap           
        //   623: aastore        
        //   624: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   627: pop            
        //   628: iconst_0       
        //   629: istore          18
        //   631: iload           16
        //   633: lload           5
        //   635: lconst_0       
        //   636: lcmp           
        //   637: iflt            1715
        //   640: ifne            1710
        //   643: aload           22
        //   645: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_B:Ljava/lang/Object;
        //   648: goto            655
        //   651: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: iload           16
        //   657: lload           5
        //   659: lconst_0       
        //   660: lcmp           
        //   661: iflt            839
        //   664: ifeq            837
        //   667: if_acmpne       825
        //   670: goto            677
        //   673: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   676: athrow         
        //   677: aload           17
        //   679: iload_2        
        //   680: iload           16
        //   682: ifeq            775
        //   685: goto            692
        //   688: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   691: athrow         
        //   692: ifeq            773
        //   695: goto            702
        //   698: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   701: athrow         
        //   702: iload           11
        //   704: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   707: iload           23
        //   709: lload           14
        //   711: bipush          48
        //   713: iconst_4       
        //   714: anewarray       Ljava/lang/Object;
        //   717: dup_x1         
        //   718: swap           
        //   719: new             Ljava/lang/Integer;
        //   722: dup_x1         
        //   723: swap           
        //   724: invokespecial   java/lang/Integer.<init>:(I)V
        //   727: iconst_3       
        //   728: swap           
        //   729: aastore        
        //   730: dup_x2         
        //   731: dup_x2         
        //   732: pop            
        //   733: new             Ljava/lang/Long;
        //   736: dup_x2         
        //   737: dup_x2         
        //   738: pop            
        //   739: invokespecial   java/lang/Long.<init>:(J)V
        //   742: iconst_2       
        //   743: swap           
        //   744: aastore        
        //   745: dup_x1         
        //   746: swap           
        //   747: new             Ljava/lang/Integer;
        //   750: dup_x1         
        //   751: swap           
        //   752: invokespecial   java/lang/Integer.<init>:(I)V
        //   755: iconst_1       
        //   756: swap           
        //   757: aastore        
        //   758: dup_x1         
        //   759: swap           
        //   760: iconst_0       
        //   761: swap           
        //   762: aastore        
        //   763: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   766: goto            778
        //   769: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   772: athrow         
        //   773: iload           11
        //   775: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   778: lload           12
        //   780: dup2_x1        
        //   781: pop2           
        //   782: iconst_2       
        //   783: anewarray       Ljava/lang/Object;
        //   786: dup_x1         
        //   787: swap           
        //   788: iconst_1       
        //   789: swap           
        //   790: aastore        
        //   791: dup_x2         
        //   792: dup_x2         
        //   793: pop            
        //   794: new             Ljava/lang/Long;
        //   797: dup_x2         
        //   798: dup_x2         
        //   799: pop            
        //   800: invokespecial   java/lang/Long.<init>:(J)V
        //   803: iconst_0       
        //   804: swap           
        //   805: aastore        
        //   806: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   809: pop            
        //   810: iconst_0       
        //   811: istore          18
        //   813: iload           16
        //   815: lload           5
        //   817: lconst_0       
        //   818: lcmp           
        //   819: iflt            1715
        //   822: ifne            1710
        //   825: aload           22
        //   827: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_z:Ljava/lang/Object;
        //   830: goto            837
        //   833: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   836: athrow         
        //   837: iload           16
        //   839: lload           5
        //   841: lconst_0       
        //   842: lcmp           
        //   843: iflt            1021
        //   846: ifeq            1019
        //   849: if_acmpne       1007
        //   852: goto            859
        //   855: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   858: athrow         
        //   859: aload           17
        //   861: iload_2        
        //   862: iload           16
        //   864: ifeq            957
        //   867: goto            874
        //   870: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   873: athrow         
        //   874: ifeq            955
        //   877: goto            884
        //   880: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   883: athrow         
        //   884: iload           10
        //   886: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   889: iload           23
        //   891: lload           14
        //   893: bipush          48
        //   895: iconst_4       
        //   896: anewarray       Ljava/lang/Object;
        //   899: dup_x1         
        //   900: swap           
        //   901: new             Ljava/lang/Integer;
        //   904: dup_x1         
        //   905: swap           
        //   906: invokespecial   java/lang/Integer.<init>:(I)V
        //   909: iconst_3       
        //   910: swap           
        //   911: aastore        
        //   912: dup_x2         
        //   913: dup_x2         
        //   914: pop            
        //   915: new             Ljava/lang/Long;
        //   918: dup_x2         
        //   919: dup_x2         
        //   920: pop            
        //   921: invokespecial   java/lang/Long.<init>:(J)V
        //   924: iconst_2       
        //   925: swap           
        //   926: aastore        
        //   927: dup_x1         
        //   928: swap           
        //   929: new             Ljava/lang/Integer;
        //   932: dup_x1         
        //   933: swap           
        //   934: invokespecial   java/lang/Integer.<init>:(I)V
        //   937: iconst_1       
        //   938: swap           
        //   939: aastore        
        //   940: dup_x1         
        //   941: swap           
        //   942: iconst_0       
        //   943: swap           
        //   944: aastore        
        //   945: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //   948: goto            960
        //   951: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   954: athrow         
        //   955: iload           10
        //   957: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //   960: lload           12
        //   962: dup2_x1        
        //   963: pop2           
        //   964: iconst_2       
        //   965: anewarray       Ljava/lang/Object;
        //   968: dup_x1         
        //   969: swap           
        //   970: iconst_1       
        //   971: swap           
        //   972: aastore        
        //   973: dup_x2         
        //   974: dup_x2         
        //   975: pop            
        //   976: new             Ljava/lang/Long;
        //   979: dup_x2         
        //   980: dup_x2         
        //   981: pop            
        //   982: invokespecial   java/lang/Long.<init>:(J)V
        //   985: iconst_0       
        //   986: swap           
        //   987: aastore        
        //   988: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //   991: pop            
        //   992: iconst_0       
        //   993: istore          18
        //   995: iload           16
        //   997: lload           5
        //   999: lconst_0       
        //  1000: lcmp           
        //  1001: iflt            1715
        //  1004: ifne            1710
        //  1007: aload           22
        //  1009: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_L:Ljava/lang/Object;
        //  1012: goto            1019
        //  1015: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1018: athrow         
        //  1019: iload           16
        //  1021: lload           5
        //  1023: lconst_0       
        //  1024: lcmp           
        //  1025: ifle            1210
        //  1028: ifeq            1201
        //  1031: if_acmpne       1189
        //  1034: goto            1041
        //  1037: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1040: athrow         
        //  1041: aload           17
        //  1043: iload_2        
        //  1044: iload           16
        //  1046: ifeq            1139
        //  1049: goto            1056
        //  1052: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1055: athrow         
        //  1056: ifeq            1137
        //  1059: goto            1066
        //  1062: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1065: athrow         
        //  1066: iload           9
        //  1068: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1071: iload           23
        //  1073: lload           14
        //  1075: bipush          48
        //  1077: iconst_4       
        //  1078: anewarray       Ljava/lang/Object;
        //  1081: dup_x1         
        //  1082: swap           
        //  1083: new             Ljava/lang/Integer;
        //  1086: dup_x1         
        //  1087: swap           
        //  1088: invokespecial   java/lang/Integer.<init>:(I)V
        //  1091: iconst_3       
        //  1092: swap           
        //  1093: aastore        
        //  1094: dup_x2         
        //  1095: dup_x2         
        //  1096: pop            
        //  1097: new             Ljava/lang/Long;
        //  1100: dup_x2         
        //  1101: dup_x2         
        //  1102: pop            
        //  1103: invokespecial   java/lang/Long.<init>:(J)V
        //  1106: iconst_2       
        //  1107: swap           
        //  1108: aastore        
        //  1109: dup_x1         
        //  1110: swap           
        //  1111: new             Ljava/lang/Integer;
        //  1114: dup_x1         
        //  1115: swap           
        //  1116: invokespecial   java/lang/Integer.<init>:(I)V
        //  1119: iconst_1       
        //  1120: swap           
        //  1121: aastore        
        //  1122: dup_x1         
        //  1123: swap           
        //  1124: iconst_0       
        //  1125: swap           
        //  1126: aastore        
        //  1127: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //  1130: goto            1142
        //  1133: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1136: athrow         
        //  1137: iload           9
        //  1139: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1142: lload           12
        //  1144: dup2_x1        
        //  1145: pop2           
        //  1146: iconst_2       
        //  1147: anewarray       Ljava/lang/Object;
        //  1150: dup_x1         
        //  1151: swap           
        //  1152: iconst_1       
        //  1153: swap           
        //  1154: aastore        
        //  1155: dup_x2         
        //  1156: dup_x2         
        //  1157: pop            
        //  1158: new             Ljava/lang/Long;
        //  1161: dup_x2         
        //  1162: dup_x2         
        //  1163: pop            
        //  1164: invokespecial   java/lang/Long.<init>:(J)V
        //  1167: iconst_0       
        //  1168: swap           
        //  1169: aastore        
        //  1170: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1173: pop            
        //  1174: iconst_0       
        //  1175: istore          18
        //  1177: iload           16
        //  1179: lload           5
        //  1181: lconst_0       
        //  1182: lcmp           
        //  1183: iflt            1715
        //  1186: ifne            1710
        //  1189: aload           22
        //  1191: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_q:Ljava/lang/Object;
        //  1194: goto            1201
        //  1197: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1200: athrow         
        //  1201: lload           5
        //  1203: lconst_0       
        //  1204: lcmp           
        //  1205: ifle            1381
        //  1208: iload           16
        //  1210: ifeq            1381
        //  1213: if_acmpne       1369
        //  1216: goto            1223
        //  1219: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1222: athrow         
        //  1223: aload           17
        //  1225: iload_2        
        //  1226: iload           16
        //  1228: ifeq            1319
        //  1231: goto            1238
        //  1234: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1237: athrow         
        //  1238: ifeq            1318
        //  1241: goto            1248
        //  1244: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1247: athrow         
        //  1248: iload_3        
        //  1249: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1252: iload           23
        //  1254: lload           14
        //  1256: bipush          48
        //  1258: iconst_4       
        //  1259: anewarray       Ljava/lang/Object;
        //  1262: dup_x1         
        //  1263: swap           
        //  1264: new             Ljava/lang/Integer;
        //  1267: dup_x1         
        //  1268: swap           
        //  1269: invokespecial   java/lang/Integer.<init>:(I)V
        //  1272: iconst_3       
        //  1273: swap           
        //  1274: aastore        
        //  1275: dup_x2         
        //  1276: dup_x2         
        //  1277: pop            
        //  1278: new             Ljava/lang/Long;
        //  1281: dup_x2         
        //  1282: dup_x2         
        //  1283: pop            
        //  1284: invokespecial   java/lang/Long.<init>:(J)V
        //  1287: iconst_2       
        //  1288: swap           
        //  1289: aastore        
        //  1290: dup_x1         
        //  1291: swap           
        //  1292: new             Ljava/lang/Integer;
        //  1295: dup_x1         
        //  1296: swap           
        //  1297: invokespecial   java/lang/Integer.<init>:(I)V
        //  1300: iconst_1       
        //  1301: swap           
        //  1302: aastore        
        //  1303: dup_x1         
        //  1304: swap           
        //  1305: iconst_0       
        //  1306: swap           
        //  1307: aastore        
        //  1308: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //  1311: goto            1322
        //  1314: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1317: athrow         
        //  1318: iload_3        
        //  1319: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1322: lload           12
        //  1324: dup2_x1        
        //  1325: pop2           
        //  1326: iconst_2       
        //  1327: anewarray       Ljava/lang/Object;
        //  1330: dup_x1         
        //  1331: swap           
        //  1332: iconst_1       
        //  1333: swap           
        //  1334: aastore        
        //  1335: dup_x2         
        //  1336: dup_x2         
        //  1337: pop            
        //  1338: new             Ljava/lang/Long;
        //  1341: dup_x2         
        //  1342: dup_x2         
        //  1343: pop            
        //  1344: invokespecial   java/lang/Long.<init>:(J)V
        //  1347: iconst_0       
        //  1348: swap           
        //  1349: aastore        
        //  1350: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1353: pop            
        //  1354: iconst_1       
        //  1355: istore          18
        //  1357: iload           16
        //  1359: lload           5
        //  1361: lconst_0       
        //  1362: lcmp           
        //  1363: ifle            1715
        //  1366: ifne            1710
        //  1369: aload           22
        //  1371: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_R:Ljava/lang/Object;
        //  1374: goto            1381
        //  1377: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1380: athrow         
        //  1381: if_acmpne       1710
        //  1384: iload           18
        //  1386: iload           16
        //  1388: lload           5
        //  1390: lconst_0       
        //  1391: lcmp           
        //  1392: ifle            1431
        //  1395: ifeq            1429
        //  1398: goto            1405
        //  1401: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1404: athrow         
        //  1405: ifeq            1574
        //  1408: goto            1415
        //  1411: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1414: athrow         
        //  1415: iinc_w          4, 1000
        //  1421: iload_2        
        //  1422: goto            1429
        //  1425: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1428: athrow         
        //  1429: iload           16
        //  1431: ifeq            1517
        //  1434: ifeq            1515
        //  1437: goto            1444
        //  1440: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1443: athrow         
        //  1444: iload           4
        //  1446: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1449: iload           23
        //  1451: lload           14
        //  1453: bipush          48
        //  1455: iconst_4       
        //  1456: anewarray       Ljava/lang/Object;
        //  1459: dup_x1         
        //  1460: swap           
        //  1461: new             Ljava/lang/Integer;
        //  1464: dup_x1         
        //  1465: swap           
        //  1466: invokespecial   java/lang/Integer.<init>:(I)V
        //  1469: iconst_3       
        //  1470: swap           
        //  1471: aastore        
        //  1472: dup_x2         
        //  1473: dup_x2         
        //  1474: pop            
        //  1475: new             Ljava/lang/Long;
        //  1478: dup_x2         
        //  1479: dup_x2         
        //  1480: pop            
        //  1481: invokespecial   java/lang/Long.<init>:(J)V
        //  1484: iconst_2       
        //  1485: swap           
        //  1486: aastore        
        //  1487: dup_x1         
        //  1488: swap           
        //  1489: new             Ljava/lang/Integer;
        //  1492: dup_x1         
        //  1493: swap           
        //  1494: invokespecial   java/lang/Integer.<init>:(I)V
        //  1497: iconst_1       
        //  1498: swap           
        //  1499: aastore        
        //  1500: dup_x1         
        //  1501: swap           
        //  1502: iconst_0       
        //  1503: swap           
        //  1504: aastore        
        //  1505: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //  1508: goto            1520
        //  1511: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1514: athrow         
        //  1515: iload           4
        //  1517: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1520: astore          24
        //  1522: aload           17
        //  1524: aload           24
        //  1526: iconst_1       
        //  1527: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //  1530: lload           12
        //  1532: dup2_x1        
        //  1533: pop2           
        //  1534: iconst_2       
        //  1535: anewarray       Ljava/lang/Object;
        //  1538: dup_x1         
        //  1539: swap           
        //  1540: iconst_1       
        //  1541: swap           
        //  1542: aastore        
        //  1543: dup_x2         
        //  1544: dup_x2         
        //  1545: pop            
        //  1546: new             Ljava/lang/Long;
        //  1549: dup_x2         
        //  1550: dup_x2         
        //  1551: pop            
        //  1552: invokespecial   java/lang/Long.<init>:(J)V
        //  1555: iconst_0       
        //  1556: swap           
        //  1557: aastore        
        //  1558: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1561: pop            
        //  1562: iload           16
        //  1564: lload           5
        //  1566: lconst_0       
        //  1567: lcmp           
        //  1568: ifle            1708
        //  1571: ifne            1707
        //  1574: aload           17
        //  1576: iload_2        
        //  1577: iload           16
        //  1579: ifeq            1672
        //  1582: goto            1589
        //  1585: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1588: athrow         
        //  1589: ifeq            1670
        //  1592: goto            1599
        //  1595: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1598: athrow         
        //  1599: iload           4
        //  1601: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1604: iload           23
        //  1606: lload           14
        //  1608: bipush          48
        //  1610: iconst_4       
        //  1611: anewarray       Ljava/lang/Object;
        //  1614: dup_x1         
        //  1615: swap           
        //  1616: new             Ljava/lang/Integer;
        //  1619: dup_x1         
        //  1620: swap           
        //  1621: invokespecial   java/lang/Integer.<init>:(I)V
        //  1624: iconst_3       
        //  1625: swap           
        //  1626: aastore        
        //  1627: dup_x2         
        //  1628: dup_x2         
        //  1629: pop            
        //  1630: new             Ljava/lang/Long;
        //  1633: dup_x2         
        //  1634: dup_x2         
        //  1635: pop            
        //  1636: invokespecial   java/lang/Long.<init>:(J)V
        //  1639: iconst_2       
        //  1640: swap           
        //  1641: aastore        
        //  1642: dup_x1         
        //  1643: swap           
        //  1644: new             Ljava/lang/Integer;
        //  1647: dup_x1         
        //  1648: swap           
        //  1649: invokespecial   java/lang/Integer.<init>:(I)V
        //  1652: iconst_1       
        //  1653: swap           
        //  1654: aastore        
        //  1655: dup_x1         
        //  1656: swap           
        //  1657: iconst_0       
        //  1658: swap           
        //  1659: aastore        
        //  1660: invokestatic    ac/vulcan/anticheat/Vulcan_eo.Vulcan_u1:([Ljava/lang/Object;)Ljava/lang/String;
        //  1663: goto            1675
        //  1666: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1669: athrow         
        //  1670: iload           4
        //  1672: invokestatic    java/lang/Integer.toString:(I)Ljava/lang/String;
        //  1675: lload           12
        //  1677: dup2_x1        
        //  1678: pop2           
        //  1679: iconst_2       
        //  1680: anewarray       Ljava/lang/Object;
        //  1683: dup_x1         
        //  1684: swap           
        //  1685: iconst_1       
        //  1686: swap           
        //  1687: aastore        
        //  1688: dup_x2         
        //  1689: dup_x2         
        //  1690: pop            
        //  1691: new             Ljava/lang/Long;
        //  1694: dup_x2         
        //  1695: dup_x2         
        //  1696: pop            
        //  1697: invokespecial   java/lang/Long.<init>:(J)V
        //  1700: iconst_0       
        //  1701: swap           
        //  1702: aastore        
        //  1703: invokevirtual   ac/vulcan/anticheat/Vulcan__R.Vulcan_J:([Ljava/lang/Object;)Lac/vulcan/anticheat/Vulcan__R;
        //  1706: pop            
        //  1707: iconst_0       
        //  1708: istore          18
        //  1710: iinc            20, 1
        //  1713: iload           16
        //  1715: ifne            160
        //  1718: aload           17
        //  1720: invokevirtual   ac/vulcan/anticheat/Vulcan__R.toString:()Ljava/lang/String;
        //  1723: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  196    216    219    223    Ljava/lang/RuntimeException;
        //  210    274    277    281    Ljava/lang/RuntimeException;
        //  223    283    286    290    Ljava/lang/RuntimeException;
        //  290    308    311    315    Ljava/lang/RuntimeException;
        //  305    323    326    330    Ljava/lang/RuntimeException;
        //  315    333    336    340    Ljava/lang/RuntimeException;
        //  330    407    407    411    Ljava/lang/RuntimeException;
        //  451    468    471    475    Ljava/lang/RuntimeException;
        //  475    490    493    497    Ljava/lang/RuntimeException;
        //  487    505    508    512    Ljava/lang/RuntimeException;
        //  497    515    518    522    Ljava/lang/RuntimeException;
        //  512    588    588    592    Ljava/lang/RuntimeException;
        //  631    648    651    655    Ljava/lang/RuntimeException;
        //  655    670    673    677    Ljava/lang/RuntimeException;
        //  667    685    688    692    Ljava/lang/RuntimeException;
        //  677    695    698    702    Ljava/lang/RuntimeException;
        //  692    769    769    773    Ljava/lang/RuntimeException;
        //  813    830    833    837    Ljava/lang/RuntimeException;
        //  837    852    855    859    Ljava/lang/RuntimeException;
        //  849    867    870    874    Ljava/lang/RuntimeException;
        //  859    877    880    884    Ljava/lang/RuntimeException;
        //  874    951    951    955    Ljava/lang/RuntimeException;
        //  995    1012   1015   1019   Ljava/lang/RuntimeException;
        //  1019   1034   1037   1041   Ljava/lang/RuntimeException;
        //  1031   1049   1052   1056   Ljava/lang/RuntimeException;
        //  1041   1059   1062   1066   Ljava/lang/RuntimeException;
        //  1056   1133   1133   1137   Ljava/lang/RuntimeException;
        //  1177   1194   1197   1201   Ljava/lang/RuntimeException;
        //  1201   1216   1219   1223   Ljava/lang/RuntimeException;
        //  1213   1231   1234   1238   Ljava/lang/RuntimeException;
        //  1223   1241   1244   1248   Ljava/lang/RuntimeException;
        //  1238   1314   1314   1318   Ljava/lang/RuntimeException;
        //  1357   1374   1377   1381   Ljava/lang/RuntimeException;
        //  1381   1398   1401   1405   Ljava/lang/RuntimeException;
        //  1384   1408   1411   1415   Ljava/lang/RuntimeException;
        //  1405   1422   1425   1429   Ljava/lang/RuntimeException;
        //  1429   1437   1440   1444   Ljava/lang/RuntimeException;
        //  1434   1511   1511   1515   Ljava/lang/RuntimeException;
        //  1522   1582   1585   1589   Ljava/lang/RuntimeException;
        //  1574   1592   1595   1599   Ljava/lang/RuntimeException;
        //  1589   1666   1666   1670   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0223:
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
    
    static Vulcan_eE[] Vulcan_p(final Object[] p0) {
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
        //    10: lstore_1       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_3       
        //    18: pop            
        //    19: getstatic       ac/vulcan/anticheat/Vulcan_QU.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    ac/vulcan/anticheat/Vulcan_sA.Vulcan_p:()Z
        //    28: aload_3        
        //    29: invokevirtual   java/lang/String.toCharArray:()[C
        //    32: astore          5
        //    34: istore          4
        //    36: new             Ljava/util/ArrayList;
        //    39: dup            
        //    40: aload           5
        //    42: arraylength    
        //    43: invokespecial   java/util/ArrayList.<init>:(I)V
        //    46: astore          6
        //    48: iconst_0       
        //    49: istore          7
        //    51: aconst_null    
        //    52: astore          8
        //    54: aconst_null    
        //    55: astore          9
        //    57: aload           5
        //    59: arraylength    
        //    60: istore          10
        //    62: iconst_0       
        //    63: istore          11
        //    65: iload           11
        //    67: iload           10
        //    69: if_icmpge       547
        //    72: aload           5
        //    74: iload           11
        //    76: caload         
        //    77: istore          12
        //    79: iload           7
        //    81: iload           4
        //    83: lload_1        
        //    84: lconst_0       
        //    85: lcmp           
        //    86: iflt            112
        //    89: ifeq            104
        //    92: ifeq            141
        //    95: goto            102
        //    98: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: iload           12
        //   104: lload_1        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: ifle            125
        //   110: bipush          39
        //   112: if_icmpeq       141
        //   115: aload           8
        //   117: iload           12
        //   119: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   122: pop            
        //   123: iload           4
        //   125: lload_1        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            544
        //   131: ifne            539
        //   134: goto            141
        //   137: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: aconst_null    
        //   142: astore          13
        //   144: iload           12
        //   146: iload           4
        //   148: lload_1        
        //   149: lconst_0       
        //   150: lcmp           
        //   151: iflt            246
        //   154: ifeq            238
        //   157: lookupswitch {
        //               39: 236
        //               72: 324
        //               77: 308
        //               83: 348
        //              100: 316
        //              109: 332
        //              115: 340
        //              121: 300
        //          default: 356
        //        }
        //   232: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: iload           7
        //   238: lload_1        
        //   239: lconst_0       
        //   240: lcmp           
        //   241: iflt            297
        //   244: iload           4
        //   246: ifeq            293
        //   249: ifeq            268
        //   252: goto            259
        //   255: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: aconst_null    
        //   260: astore          8
        //   262: iconst_0       
        //   263: istore          7
        //   265: goto            405
        //   268: new             Ljava/lang/StringBuffer;
        //   271: dup            
        //   272: invokespecial   java/lang/StringBuffer.<init>:()V
        //   275: astore          8
        //   277: aload           6
        //   279: new             Lac/vulcan/anticheat/Vulcan_eE;
        //   282: dup            
        //   283: aload           8
        //   285: invokespecial   ac/vulcan/anticheat/Vulcan_eE.<init>:(Ljava/lang/Object;)V
        //   288: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   291: pop            
        //   292: iconst_1       
        //   293: istore          7
        //   295: iload           4
        //   297: ifne            405
        //   300: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_P:Ljava/lang/Object;
        //   303: astore          13
        //   305: goto            405
        //   308: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_j:Ljava/lang/Object;
        //   311: astore          13
        //   313: goto            405
        //   316: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_B:Ljava/lang/Object;
        //   319: astore          13
        //   321: goto            405
        //   324: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_z:Ljava/lang/Object;
        //   327: astore          13
        //   329: goto            405
        //   332: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_L:Ljava/lang/Object;
        //   335: astore          13
        //   337: goto            405
        //   340: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_q:Ljava/lang/Object;
        //   343: astore          13
        //   345: goto            405
        //   348: getstatic       ac/vulcan/anticheat/Vulcan_QU.Vulcan_R:Ljava/lang/Object;
        //   351: astore          13
        //   353: goto            405
        //   356: aload           8
        //   358: iload           4
        //   360: ifeq            404
        //   363: ifnonnull       397
        //   366: goto            373
        //   369: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: new             Ljava/lang/StringBuffer;
        //   376: dup            
        //   377: invokespecial   java/lang/StringBuffer.<init>:()V
        //   380: astore          8
        //   382: aload           6
        //   384: new             Lac/vulcan/anticheat/Vulcan_eE;
        //   387: dup            
        //   388: aload           8
        //   390: invokespecial   ac/vulcan/anticheat/Vulcan_eE.<init>:(Ljava/lang/Object;)V
        //   393: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   396: pop            
        //   397: aload           8
        //   399: iload           12
        //   401: invokevirtual   java/lang/StringBuffer.append:(C)Ljava/lang/StringBuffer;
        //   404: pop            
        //   405: lload_1        
        //   406: lconst_0       
        //   407: lcmp           
        //   408: iflt            542
        //   411: aload           13
        //   413: ifnull          539
        //   416: aload           9
        //   418: iload           4
        //   420: ifeq            522
        //   423: goto            430
        //   426: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   429: athrow         
        //   430: lload_1        
        //   431: lconst_0       
        //   432: lcmp           
        //   433: ifle            515
        //   436: ifnull          506
        //   439: goto            446
        //   442: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: aload           9
        //   448: iload           4
        //   450: ifeq            522
        //   453: goto            460
        //   456: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   459: athrow         
        //   460: lload_1        
        //   461: lconst_0       
        //   462: lcmp           
        //   463: iflt            515
        //   466: iconst_0       
        //   467: anewarray       Ljava/lang/Object;
        //   470: invokevirtual   ac/vulcan/anticheat/Vulcan_eE.Vulcan_B:([Ljava/lang/Object;)Ljava/lang/Object;
        //   473: aload           13
        //   475: if_acmpne       506
        //   478: goto            485
        //   481: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   484: athrow         
        //   485: aload           9
        //   487: iconst_0       
        //   488: anewarray       Ljava/lang/Object;
        //   491: invokevirtual   ac/vulcan/anticheat/Vulcan_eE.Vulcan_a:([Ljava/lang/Object;)V
        //   494: iload           4
        //   496: ifne            536
        //   499: goto            506
        //   502: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: new             Lac/vulcan/anticheat/Vulcan_eE;
        //   509: dup            
        //   510: aload           13
        //   512: invokespecial   ac/vulcan/anticheat/Vulcan_eE.<init>:(Ljava/lang/Object;)V
        //   515: goto            522
        //   518: invokestatic    ac/vulcan/anticheat/Vulcan_QU.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: astore          14
        //   524: aload           6
        //   526: aload           14
        //   528: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   531: pop            
        //   532: aload           14
        //   534: astore          9
        //   536: aconst_null    
        //   537: astore          8
        //   539: iinc            11, 1
        //   542: iload           4
        //   544: ifne            65
        //   547: aload           6
        //   549: aload           6
        //   551: invokevirtual   java/util/ArrayList.size:()I
        //   554: anewarray       Lac/vulcan/anticheat/Vulcan_eE;
        //   557: invokevirtual   java/util/ArrayList.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   560: checkcast       [Lac/vulcan/anticheat/Vulcan_eE;
        //   563: checkcast       [Lac/vulcan/anticheat/Vulcan_eE;
        //   566: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  79     95     98     102    Ljava/lang/RuntimeException;
        //  104    134    137    141    Ljava/lang/RuntimeException;
        //  144    232    232    236    Ljava/lang/RuntimeException;
        //  238    252    255    259    Ljava/lang/RuntimeException;
        //  356    366    369    373    Ljava/lang/RuntimeException;
        //  405    423    426    430    Ljava/lang/RuntimeException;
        //  416    439    442    446    Ljava/lang/RuntimeException;
        //  430    453    456    460    Ljava/lang/RuntimeException;
        //  446    478    481    485    Ljava/lang/RuntimeException;
        //  460    499    502    506    Ljava/lang/RuntimeException;
        //  485    515    518    522    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0430:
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
        a = Vulcan_a.a(2767043688667645429L, 2260284170225546390L, null).a(87730623357546L);
        final String[] b2 = new String[20];
        int n = 0;
        final String s;
        final int length = (s = "\\#.TL[?\bv}\b\\#.QJ@8\u000f\n\\#.J@V%\u0012w}\b\\#.QJ@8\u000f\n\\\".J@V%\u0012w}\n\\#.J@V%\u0012w}\u0007\\\".QJ@8\u000b4)cT\u001fF9R@]j\u0006\\\".]DL![C)@\\L3[J)t\u0002xm\u00184Jm\u0002}m44c\u001eh\u00129R@)j\u0002\u0007\\#.]DL9\b\\\".QJ@8\u000f\n\\\".TL[?\bv}\u0007\\\".]DL9\t\\\".TL[?\bv\t\\\".J@V%\u0012w\n\\#.TL[?\bv}*\u00184.]DL9\\4F\u001e\u0005]%\ta}\u0019\u0002Xm\\~gWPA/\u000f3)J\u0002\u00159\u0019paWAFm").length();
        int char1 = 10;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 78);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0175: {
                    if (length2 > 1) {
                        break Label_0175;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 50;
                            case 1 -> 93;
                            case 2 -> 64;
                            case 3 -> 119;
                            case 4 -> 107;
                            case 5 -> 123;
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
            b2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "*2X1-=B*;X\u0005s\t\u001ciE;\u001cs\f\u001cEE\u0012o\u0019cH#1X\u001bs\u0007-R_,5=H").length();
        int char2 = 33;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 63);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0371: {
                    if (length4 > 1) {
                        break Label_0371;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 50;
                            case 1 -> 93;
                            case 2 -> 64;
                            case 3 -> 119;
                            case 4 -> 107;
                            case 5 -> 123;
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
            b2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
        Vulcan_O = Vulcan_QU.b[9];
        Vulcan_P = "y";
        Vulcan_j = "M";
        Vulcan_B = "d";
        Vulcan_z = "H";
        Vulcan_L = "m";
        Vulcan_q = "s";
        Vulcan_R = "S";
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
